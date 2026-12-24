package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.tlgen.TLMethod_stories_getStoriesViews;
public class l6d {
    public static long g;
    public final upb a;
    public final int b;
    public final long c;
    public int d;
    public boolean e;
    public final bpc f = new bpc(this, (byte) 23);

    public l6d(int i, long j, upb upbVar) {
        this.b = i;
        this.a = upbVar;
        this.c = j;
    }

    public void a(ArrayList arrayList) {
        TL_stories.PeerStories x = this.a.x(this.c);
        if (x != null && x.stories != null) {
            int i = 0;
            while (i < x.stories.size()) {
                i = yz6.e(x.stories.get(i).id, i, 1, arrayList);
            }
        }
    }

    public final void b(boolean z) {
        if (this.e == z) {
            return;
        }
        if (z) {
            this.e = true;
            c();
            return;
        }
        this.e = false;
        cn.r(this.f);
        ConnectionsManager.getInstance(this.b).cancelRequest(this.d, false);
        this.d = 0;
    }

    public final void c() {
        if (!this.e) {
            return;
        }
        long currentTimeMillis = 10000 - (System.currentTimeMillis() - g);
        if (currentTimeMillis > 0) {
            bpc bpcVar = this.f;
            cn.r(bpcVar);
            cn.h3(bpcVar, currentTimeMillis);
            return;
        }
        if (this.d == 0) {
            TLMethod_stories_getStoriesViews tLMethod_stories_getStoriesViews = new TLMethod_stories_getStoriesViews();
            a(tLMethod_stories_getStoriesViews.id);
            if (!tLMethod_stories_getStoriesViews.id.isEmpty()) {
                int i = this.b;
                tLMethod_stories_getStoriesViews.peer = pq7.v1(i).m1(this.c);
                this.d = ConnectionsManager.getInstance(i).sendRequest(tLMethod_stories_getStoriesViews, new f4b(this, tLMethod_stories_getStoriesViews, (byte) 27));
                return;
            }
        }
        this.d = 0;
        this.e = false;
    }

    public boolean d(ArrayList arrayList, TL_stories.TL_stories_storyViews tL_stories_storyViews) {
        if (tL_stories_storyViews != null && tL_stories_storyViews.views != null) {
            long j = this.c;
            upb upbVar = this.a;
            TL_stories.PeerStories x = upbVar.x(j);
            if (x != null && !x.stories.isEmpty()) {
                for (int i = 0; i < tL_stories_storyViews.views.size(); i++) {
                    for (int i2 = 0; i2 < x.stories.size(); i2++) {
                        if (x.stories.get(i2).id == ((Integer) arrayList.get(i)).intValue()) {
                            x.stories.get(i2).views = tL_stories_storyViews.views.get(i);
                        }
                    }
                }
                fqb fqbVar = upbVar.k;
                fqbVar.b.a.b(new eqb(fqbVar, x, (byte) 0));
                return true;
            }
        }
        return false;
    }
}
