package defpackage;

import android.content.Context;
import android.widget.TextView;
public final class m22 extends n22 {
    public byte b;
    public final w22 c;

    public m22(w22 w22Var, Context context) {
        super(context);
        this.c = w22Var;
        setWillNotDraw(false);
        setFocusable(true);
        ule uleVar = w22Var.a;
        h75 h75Var = new h75(context);
        h75Var.d = uleVar;
        h75Var.U = true;
        h75Var.a0 = true;
        TextView textView = h75Var.a;
        textView.setTextSize(1, 11.0f);
        textView.setPadding(nm.M(8.0f), 0, nm.M(8.0f), 0);
        h75Var.b(false);
        h75Var.b.setLayoutParams(euh.d(24, 24.0f, 49, 0.0f, 4.0f, 0.0f, 0.0f));
        h75Var.x = yle.u0(yle.Ll, uleVar);
        h75Var.s = yle.u0(yle.Jl, uleVar);
        h75Var.w = yle.u0(yle.Kl, uleVar);
        h75Var.a();
        this.a = h75Var;
        addView(h75Var, euh.c(-1.0f, -1));
    }

    public final void a(int i, String str, g75 g75Var) {
        this.a.setText(str);
        this.a.setTabAnimation(g75Var);
        this.b = i;
    }

    public final void b(boolean z) {
        boolean z2;
        if (this.b == this.c.i2) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.a.f(z2, z);
    }

    @Override
    public final boolean hasOverlappingRendering() {
        return false;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        b(false);
    }
}
