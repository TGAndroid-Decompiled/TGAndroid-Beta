package defpackage;

import android.view.View;
public final class ti1 extends i5h {
    public vh7 a;
    public int b = 0;
    public boolean c = true;
    public int d = 0;
    public int e;
    public final ui1 f;

    public ti1(ui1 ui1Var) {
        this.f = ui1Var;
    }

    @Override
    public final void a() {
        vh7 vh7Var = this.a;
        ui1 ui1Var = this.f;
        if (vh7Var != null) {
            int indexOf = ui1Var.t0.indexOf(vh7Var) + ui1Var.I.f;
            if (indexOf >= 0) {
                ui1Var.y.h1(indexOf, this.e, false);
            }
        } else {
            ui1Var.y.h1(this.b, this.d, this.c);
        }
        this.a = null;
        ui1Var.Z = true;
        ui1Var.q1();
        an.h3(new lu0(this, (byte) 28));
    }

    @Override
    public final void c() {
        ui1 ui1Var = this.f;
        ui1Var.O0 = ui1Var.getNotificationCenter().p(ui1.V0, ui1Var.O0, true);
    }

    @Override
    public final void d(View view) {
        if (view instanceof wf2) {
            this.f.h.add((wf2) view);
        }
    }
}
