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
        hvb hvbVar = w22Var.a;
        n35 n35Var = new n35(context);
        n35Var.d = hvbVar;
        n35Var.R = true;
        n35Var.U = true;
        TextView textView = n35Var.a;
        textView.setTextSize(1, 11.0f);
        textView.setPadding(pl.M(8.0f), 0, pl.M(8.0f), 0);
        n35Var.b(false);
        n35Var.b.setLayoutParams(j0f.d(24, 24.0f, 49, 0.0f, 4.0f, 0.0f, 0.0f));
        n35Var.x = lvb.v0(lvb.Tl, hvbVar);
        n35Var.s = lvb.v0(lvb.Rl, hvbVar);
        n35Var.w = lvb.v0(lvb.Sl, hvbVar);
        n35Var.a();
        this.a = n35Var;
        addView(n35Var, j0f.c(-1.0f, -1));
    }

    public final void a(int i, String str, m35 m35Var) {
        this.a.setText(str);
        this.a.setTabAnimation(m35Var);
        this.b = i;
    }

    public final void b(boolean z) {
        boolean z2;
        if (this.b == this.c.f2) {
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
