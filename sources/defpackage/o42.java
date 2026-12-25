package defpackage;

import android.content.Context;
import android.widget.TextView;
public final class o42 extends p42 {
    public byte b;
    public final y42 c;

    public o42(y42 y42Var, Context context) {
        super(context);
        this.c = y42Var;
        setWillNotDraw(false);
        setFocusable(true);
        z6c z6cVar = y42Var.a;
        mb5 mb5Var = new mb5(context);
        mb5Var.d = z6cVar;
        mb5Var.U = true;
        mb5Var.a0 = true;
        TextView textView = mb5Var.a;
        textView.setTextSize(1, 11.0f);
        textView.setPadding(cn.M(8.0f), 0, cn.M(8.0f), 0);
        mb5Var.b(false);
        mb5Var.b.setLayoutParams(eff.d(24, 24.0f, 49, 0.0f, 4.0f, 0.0f, 0.0f));
        mb5Var.x = d7c.u0(d7c.Ll, z6cVar);
        mb5Var.s = d7c.u0(d7c.Jl, z6cVar);
        mb5Var.w = d7c.u0(d7c.Kl, z6cVar);
        mb5Var.a();
        this.a = mb5Var;
        addView(mb5Var, eff.c(-1.0f, -1));
    }

    public final void a(int i, String str, lb5 lb5Var) {
        this.a.setText(str);
        this.a.setTabAnimation(lb5Var);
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
