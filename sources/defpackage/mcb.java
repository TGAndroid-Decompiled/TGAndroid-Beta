package defpackage;

import android.view.View;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_stories;
public final class mcb {
    public int a;
    public View b;

    public mcb() {
        ConnectionsManager.generateClassGuid();
    }

    public final void a(long j, View view, kcb kcbVar) {
        int i = ygc.t0;
        this.a = i;
        this.b = view;
        zg7 s1 = zg7.s1(i);
        s1.O1().g0(j, true);
        view.invalidate();
        TL_stories.TL_stories_getPeerStories tL_stories_getPeerStories = new TL_stories.TL_stories_getPeerStories();
        tL_stories_getPeerStories.peer = zg7.s1(this.a).j1(j);
        ConnectionsManager.getInstance(this.a).sendRequest(tL_stories_getPeerStories, new mt2(this, j, view, kcbVar, s1, (byte) 3));
    }
}
