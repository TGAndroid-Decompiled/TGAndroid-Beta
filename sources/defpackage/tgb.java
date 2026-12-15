package defpackage;

import android.view.View;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_stories;
public final class tgb {
    public int a;
    public View b;

    public tgb() {
        ConnectionsManager.generateClassGuid();
    }

    public final void a(long j, View view, rgb rgbVar) {
        int i = ilc.t0;
        this.a = i;
        this.b = view;
        oj7 s1 = oj7.s1(i);
        s1.O1().g0(j, true);
        view.invalidate();
        TL_stories.TL_stories_getPeerStories tL_stories_getPeerStories = new TL_stories.TL_stories_getPeerStories();
        tL_stories_getPeerStories.peer = oj7.s1(this.a).j1(j);
        ConnectionsManager.getInstance(this.a).sendRequest(tL_stories_getPeerStories, new hu2(this, j, view, rgbVar, s1, (byte) 3));
    }
}
