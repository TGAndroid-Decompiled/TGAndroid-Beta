package defpackage;

import android.view.View;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_stories;
public final class ngb {
    public int a;
    public View b;

    public ngb() {
        ConnectionsManager.generateClassGuid();
    }

    public final void a(long j, View view, lgb lgbVar) {
        int i = wkc.t0;
        this.a = i;
        this.b = view;
        ij7 s1 = ij7.s1(i);
        s1.O1().g0(j, true);
        view.invalidate();
        TL_stories.TL_stories_getPeerStories tL_stories_getPeerStories = new TL_stories.TL_stories_getPeerStories();
        tL_stories_getPeerStories.peer = ij7.s1(this.a).j1(j);
        ConnectionsManager.getInstance(this.a).sendRequest(tL_stories_getPeerStories, new hu2(this, j, view, lgbVar, s1, (byte) 3));
    }
}
