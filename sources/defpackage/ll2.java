package defpackage;

import android.app.Activity;
import android.content.Context;
import android.graphics.Point;
import android.view.KeyEvent;
import android.view.ViewGroup;
import java.util.ArrayList;
public final class ll2 extends r99 {
    public final byte c;
    public final Context d;
    public final Object e;
    public final KeyEvent.Callback f;

    public ll2(KeyEvent.Callback callback, Context context, Object obj, byte b) {
        this.c = b;
        this.f = callback;
        this.d = context;
        this.e = obj;
    }

    @Override
    public final int b() {
        switch (this.c) {
            case 0:
                return jl2.a().size();
            default:
                return ((x77) this.f).N.size();
        }
    }

    @Override
    public final void t(na9 na9Var, int i) {
        byte b = this.c;
        boolean z = true;
        KeyEvent.Callback callback = this.f;
        int i2 = 0;
        switch (b) {
            case 0:
                ml2 ml2Var = (ml2) na9Var.a;
                jl2 jl2Var = (jl2) jl2.a().get(i);
                if (i != ml2Var.s) {
                    z = false;
                }
                ml2Var.setDrawable(new kl2(jl2Var, false));
                ml2Var.b(jl2Var.equals(((nl2) callback).b), z);
                ml2Var.s = i;
                return;
            default:
                x77 x77Var = (x77) callback;
                ArrayList arrayList = x77Var.N;
                y57 y57Var = (y57) arrayList.get((b() - 1) - i);
                ec2 ec2Var = (ec2) na9Var.a;
                t57 j = x77Var.j(y57Var);
                if (j == null) {
                    z = false;
                }
                ec2Var.setInvalidatesParent(z);
                ec2Var.z3(y57Var, j, false, false, false, false);
                if (!x77Var.P.i() && arrayList.size() >= 10) {
                    i2 = arrayList.size() % 10;
                }
                if (i == i2 && !y57Var.m5()) {
                    x77Var.Q = ec2Var;
                    Point point = gl.q;
                    ec2Var.B3(point.x, point.y);
                    x77Var.R = y57Var.e1();
                    return;
                }
                return;
        }
    }

    @Override
    public final na9 x(ViewGroup viewGroup, int i) {
        byte b = this.c;
        Context context = this.d;
        switch (b) {
            case 0:
                ewb ewbVar = new ewb((Activity) context);
                ewbVar.setLayoutParams(new z99(gl.M(46.0f), gl.M(56.0f)));
                ewbVar.setBackground(pqb.f0(553648127, 1, -1));
                return new na9(ewbVar);
            default:
                x77 x77Var = (x77) this.f;
                w77 w77Var = new w77(x77Var, context, x77Var.c, (kqb) this.e);
                w77Var.setDelegate(new og5((byte) 22));
                return new na9(w77Var);
        }
    }

    @Override
    public final void y(na9 na9Var) {
        switch (this.c) {
            case 0:
                ml2 ml2Var = (ml2) na9Var.a;
                ((nl4) this.e).a(ml2Var);
                int i = ml2Var.s;
                if (i >= 0 && i < jl2.a().size()) {
                    jl2 jl2Var = (jl2) jl2.a().get(ml2Var.s);
                    ml2Var.setDrawable(new kl2(jl2Var, false));
                    ml2Var.b(jl2Var.equals(((nl2) this.f).b), false);
                    return;
                }
                return;
            default:
                return;
        }
    }

    @Override
    public final void z(na9 na9Var) {
        switch (this.c) {
            case 0:
                ((nl4) this.e).d.remove((ml2) na9Var.a);
                return;
            default:
                return;
        }
    }
}
