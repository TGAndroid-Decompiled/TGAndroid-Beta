package defpackage;

import android.view.View;
import org.telegram.messenger.ImageReceiver;
public final class m2b extends j2b {
    public final boolean c;
    public final ImageReceiver d;

    public m2b(View view, tpc tpcVar) {
        this.a = tpcVar.name;
        this.b = pzh.a(tpcVar);
        this.c = true;
        ImageReceiver imageReceiver = new ImageReceiver(view);
        this.d = imageReceiver;
        s7b.m1(imageReceiver, tpcVar.document, 160);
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

    public m2b(cg0 cg0Var, tpc tpcVar) {
        this.a = tpcVar.name;
        this.b = pzh.a(tpcVar);
        this.c = false;
        this.d = cg0Var.getImageReceiver();
    }
}
