package defpackage;

import android.view.View;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_stories;
public final class ceb {
    public int a;
    public View b;

    public ceb() {
        ConnectionsManager.generateClassGuid();
    }

    public final void a(long j, View view, aeb aebVar) {
        int i = nic.t0;
        this.a = i;
        this.b = view;
        kh7 s1 = kh7.s1(i);
        s1.O1().g0(j, true);
        view.invalidate();
        TL_stories.TL_stories_getPeerStories tL_stories_getPeerStories = new TL_stories.TL_stories_getPeerStories();
        tL_stories_getPeerStories.peer = kh7.s1(this.a).j1(j);
        ConnectionsManager.getInstance(this.a).sendRequest(tL_stories_getPeerStories, new nt2(this, j, view, aebVar, s1, (byte) 3));
    }
}
