package defpackage;

import android.view.View;
import org.telegram.messenger.ImageReceiver;
public final class jxa extends gxa {
    public final boolean c;
    public final ImageReceiver d;

    public jxa(View view, vwc vwcVar) {
        this.a = vwcVar.name;
        this.b = xbi.a(vwcVar);
        this.c = true;
        ImageReceiver imageReceiver = new ImageReceiver(view);
        this.d = imageReceiver;
        n2b.n1(imageReceiver, vwcVar.document, 160);
    }

    @Override
    public final void a() {
        if (this.c) {
            this.d.J();
        }
    }

    @Override
    public final boolean b() {
        if (this.d.x() != null) {
            return true;
        }
        return false;
    }

    public jxa(wf0 wf0Var, vwc vwcVar) {
        this.a = vwcVar.name;
        this.b = xbi.a(vwcVar);
        this.c = false;
        this.d = wf0Var.getImageReceiver();
    }
}
