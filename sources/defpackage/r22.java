package defpackage;

import android.content.Context;
import android.widget.TextView;
public final class r22 extends s22 {
    public byte b;
    public final b32 c;

    public r22(b32 b32Var, Context context) {
        super(context);
        this.c = b32Var;
        setWillNotDraw(false);
        setFocusable(true);
        rxb rxbVar = b32Var.a;
        n55 n55Var = new n55(context);
        n55Var.d = rxbVar;
        n55Var.R = true;
        n55Var.U = true;
        TextView textView = n55Var.a;
        textView.setTextSize(1, 11.0f);
        textView.setPadding(bm.M(8.0f), 0, bm.M(8.0f), 0);
        n55Var.b(false);
        n55Var.b.setLayoutParams(x2f.d(24, 24.0f, 49, 0.0f, 4.0f, 0.0f, 0.0f));
        n55Var.x = vxb.u0(vxb.Ll, rxbVar);
        n55Var.s = vxb.u0(vxb.Jl, rxbVar);
        n55Var.w = vxb.u0(vxb.Kl, rxbVar);
        n55Var.a();
        this.a = n55Var;
        addView(n55Var, x2f.c(-1.0f, -1));
    }

    public final void a(int i, String str, m55 m55Var) {
        this.a.setText(str);
        this.a.setTabAnimation(m55Var);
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
