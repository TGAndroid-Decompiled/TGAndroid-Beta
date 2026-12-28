package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.HashSet;
public final class tj9 extends FrameLayout implements tie {
    public int a;
    public r6d b;
    public qlc c;
    public plc d;
    public final FrameLayout e;
    public final t4f f;
    public final fq0 h;
    public yf1 n;
    public FrameLayout r;
    public v61 s;
    public final uj9 w;

    public tj9(uj9 uj9Var, Context context) {
        super(context);
        this.w = uj9Var;
        FrameLayout frameLayout = new FrameLayout(context);
        this.e = frameLayout;
        frameLayout.setPadding(0, nm.m, 0, 0);
        frameLayout.setClipToPadding(true);
        addView(frameLayout, nqh.e(-1, -1, 119));
        int i = uj9.u1;
        fq0 fq0Var = new fq0(context, uj9Var.K0);
        TextView textView = (TextView) fq0Var.b;
        this.h = fq0Var;
        fq0Var.e = new sj9(this, (byte) 0);
        if (uj9Var.n1) {
            textView.setText(ki6.M0(2131745796, null));
        } else if (uj9Var.o1) {
            textView.setText(ki6.M0(2131745757, null));
        } else {
            textView.setText(ki6.M0(2131745805, null));
        }
        ((ff0) fq0Var.d).a(aje.u0(aje.A6, uj9Var.K0));
        cke.h(aje.b5, uj9Var.K0, fq0Var);
        addView(fq0Var, nqh.e(-1, -2, 55));
        t4f t4fVar = new t4f(context, uj9Var.a, 0, true, new xq8(this, (byte) 9), new tb9(this, (byte) 3), null, uj9Var.K0);
        this.f = t4fVar;
        t4fVar.setClipToPadding(false);
        t4fVar.i3.j1(true);
        t4fVar.setOnScrollListener(new rc7(this, (byte) 15));
        frameLayout.addView(t4fVar, nqh.c(-1.0f, -1));
    }

    public final void a(int i) {
        boolean z;
        this.a = i;
        if (i != 0) {
            z = true;
        } else {
            z = false;
        }
        this.h.a(z);
        t4f t4fVar = this.f;
        if (t4fVar != null) {
            t4fVar.j3.O(true);
        }
    }

    public final void b(plc plcVar) {
        this.b = null;
        this.c = null;
        this.d = plcVar;
        this.f.j3.O(false);
        if (this.n != null) {
            nm.i3(new sj9(this, (byte) 1), 120L);
        }
    }

    @Override
    public final void updateColors() {
        ff0 ff0Var;
        try {
            fq0 fq0Var = this.h;
            if (fq0Var != null && (ff0Var = (ff0) fq0Var.d) != null) {
                int i = aje.A6;
                uj9 uj9Var = this.w;
                int i2 = uj9.u1;
                ff0Var.a(aje.u0(i, uj9Var.K0));
            }
        } catch (Exception e) {
            tg4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
