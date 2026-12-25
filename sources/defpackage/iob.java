package defpackage;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.List;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.tlgen.TLMethod_stories_searchPosts;
public final class iob extends nob {
    public final String C;
    public final String D;
    public final TL_stories.MediaArea E;
    public final ArrayList F;
    public boolean G;
    public String H;
    public int I;
    public int J;

    public iob(int i, String str, String str2) {
        super(i, 0L, 3, -1, null);
        this.F = new ArrayList();
        this.H = "";
        this.C = str2;
        this.D = str;
        this.E = null;
    }

    @Override
    public final qh7 f(int i) {
        if (i >= 0) {
            ArrayList arrayList = this.i;
            if (i < arrayList.size()) {
                return (qh7) arrayList.get(i);
            }
            return null;
        }
        return null;
    }

    @Override
    public final int g() {
        return this.J;
    }

    @Override
    public final ArrayList h() {
        return this.F;
    }

    @Override
    public final int i() {
        return this.i.size();
    }

    @Override
    public final boolean k() {
        return this.G;
    }

    @Override
    public final boolean l() {
        return false;
    }

    @Override
    public final boolean q(int i, List list, boolean z) {
        if (this.G || this.H == null) {
            return false;
        }
        TLMethod_stories_searchPosts tLMethod_stories_searchPosts = new TLMethod_stories_searchPosts();
        tLMethod_stories_searchPosts.offset = this.H;
        tLMethod_stories_searchPosts.limit = i;
        String str = this.C;
        if (str != null) {
            tLMethod_stories_searchPosts.hashtag = str;
        }
        TL_stories.MediaArea mediaArea = this.E;
        if (mediaArea != null) {
            tLMethod_stories_searchPosts.area = mediaArea;
        }
        this.G = true;
        String str2 = this.D;
        boolean isEmpty = TextUtils.isEmpty(str2);
        TLObject tLObject = null;
        int i2 = this.c;
        if (!isEmpty) {
            TLObject g2 = cq7.w1(i2).g2(str2);
            if (g2 == null) {
                cq7.w1(i2).e2().a(str2, null, new q62(this, z, i, list));
                return true;
            }
            tLObject = g2;
        }
        if (tLObject != null) {
            tLMethod_stories_searchPosts.peer = cq7.o1(tLObject);
        }
        this.I = ConnectionsManager.getInstance(i2).sendRequest(tLMethod_stories_searchPosts, new aja(this, (byte) 9));
        return true;
    }

    @Override
    public final boolean r(int i) {
        return false;
    }

    public iob(int i, TL_stories.MediaArea mediaArea) {
        super(i, 0L, 3, -1, null);
        this.F = new ArrayList();
        this.H = "";
        this.C = null;
        this.D = null;
        this.E = mediaArea;
    }

    @Override
    public final void j() {
    }

    @Override
    public final void s() {
    }

    @Override
    public final void x() {
    }
}
