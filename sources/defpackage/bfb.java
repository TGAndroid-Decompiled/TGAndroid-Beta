package defpackage;

import android.view.View;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_stories;
public final class bfb {
    public int a;
    public View b;

    public bfb() {
        ConnectionsManager.generateClassGuid();
    }

    public final void a(long j, View view, zeb zebVar) {
        int i = djc.t0;
        this.a = i;
        this.b = view;
        li7 s1 = li7.s1(i);
        s1.O1().g0(j, true);
        view.invalidate();
        TL_stories.TL_stories_getPeerStories tL_stories_getPeerStories = new TL_stories.TL_stories_getPeerStories();
        tL_stories_getPeerStories.peer = li7.s1(this.a).j1(j);
        ConnectionsManager.getInstance(this.a).sendRequest(tL_stories_getPeerStories, new vt2(this, j, view, zebVar, s1, (byte) 3));
    }
}
