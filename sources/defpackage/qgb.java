package defpackage;

import android.view.View;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_stories;
public final class qgb {
    public int a;
    public View b;

    public qgb() {
        ConnectionsManager.generateClassGuid();
    }

    public final void a(long j, View view, ogb ogbVar) {
        int i = dlc.t0;
        this.a = i;
        this.b = view;
        lj7 s1 = lj7.s1(i);
        s1.O1().g0(j, true);
        view.invalidate();
        TL_stories.TL_stories_getPeerStories tL_stories_getPeerStories = new TL_stories.TL_stories_getPeerStories();
        tL_stories_getPeerStories.peer = lj7.s1(this.a).j1(j);
        ConnectionsManager.getInstance(this.a).sendRequest(tL_stories_getPeerStories, new hu2(this, j, view, ogbVar, s1, (byte) 3));
    }
}
