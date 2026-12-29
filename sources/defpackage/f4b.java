package defpackage;

import android.view.View;
import org.telegram.messenger.ImageReceiver;
public final class f4b extends c4b {
    public final boolean c;
    public final ImageReceiver d;

    public f4b(View view, lsc lscVar) {
        this.a = lscVar.name;
        this.b = h3i.a(lscVar);
        this.c = true;
        ImageReceiver imageReceiver = new ImageReceiver(view);
        this.d = imageReceiver;
        l9b.m1(imageReceiver, lscVar.document, 160);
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

    public f4b(cg0 cg0Var, lsc lscVar) {
        this.a = lscVar.name;
        this.b = h3i.a(lscVar);
        this.c = false;
        this.d = cg0Var.getImageReceiver();
    }
}
