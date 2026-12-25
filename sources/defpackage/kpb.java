package defpackage;

import android.view.View;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tlgen.TLMethod_stories_getPeerStories;
public final class kpb {
    public int a;
    public View b;

    public kpb() {
        ConnectionsManager.generateClassGuid();
    }

    public final void a(long j, View view, ipb ipbVar) {
        int i = yuc.w0;
        this.a = i;
        this.b = view;
        cq7 w1 = cq7.w1(i);
        w1.S1().g0(j, true);
        view.invalidate();
        TLMethod_stories_getPeerStories tLMethod_stories_getPeerStories = new TLMethod_stories_getPeerStories();
        tLMethod_stories_getPeerStories.peer = cq7.w1(this.a).n1(j);
        ConnectionsManager.getInstance(this.a).sendRequest(tLMethod_stories_getPeerStories, new ow2(this, j, view, ipbVar, w1, (byte) 3));
    }
}
