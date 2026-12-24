package defpackage;

import android.view.View;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tlgen.TLMethod_stories_getPeerStories;
public final class jqb {
    public int a;
    public View b;

    public jqb() {
        ConnectionsManager.generateClassGuid();
    }

    public final void a(long j, View view, hqb hqbVar) {
        int i = hwc.w0;
        this.a = i;
        this.b = view;
        pq7 v1 = pq7.v1(i);
        v1.R1().g0(j, true);
        view.invalidate();
        TLMethod_stories_getPeerStories tLMethod_stories_getPeerStories = new TLMethod_stories_getPeerStories();
        tLMethod_stories_getPeerStories.peer = pq7.v1(this.a).m1(j);
        ConnectionsManager.getInstance(this.a).sendRequest(tLMethod_stories_getPeerStories, new qw2(this, j, view, hqbVar, v1, (byte) 3));
    }
}
