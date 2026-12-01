package defpackage;

import android.view.View;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_stories;
public final class ubb {
    public int a;
    public View b;

    public ubb() {
        ConnectionsManager.generateClassGuid();
    }

    public final void a(long j, View view, sbb sbbVar) {
        int i = dgc.t0;
        this.a = i;
        this.b = view;
        fg7 s1 = fg7.s1(i);
        s1.O1().g0(j, true);
        view.invalidate();
        TL_stories.TL_stories_getPeerStories tL_stories_getPeerStories = new TL_stories.TL_stories_getPeerStories();
        tL_stories_getPeerStories.peer = fg7.s1(this.a).j1(j);
        ConnectionsManager.getInstance(this.a).sendRequest(tL_stories_getPeerStories, new us2(this, j, view, sbbVar, s1, (byte) 3));
    }
}
