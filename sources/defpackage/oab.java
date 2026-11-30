package defpackage;

import android.view.View;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_stories;
public final class oab {
    public int a;
    public View b;

    public oab() {
        ConnectionsManager.generateClassGuid();
    }

    public final void a(long j, View view, mab mabVar) {
        int i = wec.t0;
        this.a = i;
        this.b = view;
        ef7 s1 = ef7.s1(i);
        s1.O1().g0(j, true);
        view.invalidate();
        TL_stories.TL_stories_getPeerStories tL_stories_getPeerStories = new TL_stories.TL_stories_getPeerStories();
        tL_stories_getPeerStories.peer = ef7.s1(this.a).j1(j);
        ConnectionsManager.getInstance(this.a).sendRequest(tL_stories_getPeerStories, new bs2(this, j, view, mabVar, s1, (byte) 3));
    }
}
