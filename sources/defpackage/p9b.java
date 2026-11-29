package defpackage;

import android.view.View;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_stories;
public final class p9b {
    public int a;
    public View b;

    public p9b() {
        ConnectionsManager.generateClassGuid();
    }

    public final void a(long j, View view, n9b n9bVar) {
        int i = aec.t0;
        this.a = i;
        this.b = view;
        ye7 t1 = ye7.t1(i);
        t1.P1().g0(j, true);
        view.invalidate();
        TL_stories.TL_stories_getPeerStories tL_stories_getPeerStories = new TL_stories.TL_stories_getPeerStories();
        tL_stories_getPeerStories.peer = ye7.t1(this.a).k1(j);
        ConnectionsManager.getInstance(this.a).sendRequest(tL_stories_getPeerStories, new xs2(this, j, view, n9bVar, t1, (byte) 3));
    }
}
