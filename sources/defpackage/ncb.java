package defpackage;

import android.view.View;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_stories;
public final class ncb {
    public int a;
    public View b;

    public ncb() {
        ConnectionsManager.generateClassGuid();
    }

    public final void a(long j, View view, lcb lcbVar) {
        int i = ygc.t0;
        this.a = i;
        this.b = view;
        ah7 s1 = ah7.s1(i);
        s1.O1().g0(j, true);
        view.invalidate();
        TL_stories.TL_stories_getPeerStories tL_stories_getPeerStories = new TL_stories.TL_stories_getPeerStories();
        tL_stories_getPeerStories.peer = ah7.s1(this.a).j1(j);
        ConnectionsManager.getInstance(this.a).sendRequest(tL_stories_getPeerStories, new nt2(this, j, view, lcbVar, s1, (byte) 3));
    }
}
