package defpackage;

import android.view.View;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tlgen.TLMethod_stories_getPeerStories;
public final class nib {
    public int a;
    public View b;

    public nib() {
        ConnectionsManager.generateClassGuid();
    }

    public final void a(long j, View view, lib libVar) {
        int i = znc.t0;
        this.a = i;
        this.b = view;
        pk7 u1 = pk7.u1(i);
        u1.Q1().g0(j, true);
        view.invalidate();
        TLMethod_stories_getPeerStories tLMethod_stories_getPeerStories = new TLMethod_stories_getPeerStories();
        tLMethod_stories_getPeerStories.peer = pk7.u1(this.a).l1(j);
        ConnectionsManager.getInstance(this.a).sendRequest(tLMethod_stories_getPeerStories, new fu2(this, j, view, libVar, u1, (byte) 3));
    }
}
