package defpackage;

import android.content.Context;
import android.widget.TextView;
public final class k22 extends l22 {
    public byte b;
    public final u22 c;

    public k22(u22 u22Var, Context context) {
        super(context);
        this.c = u22Var;
        setWillNotDraw(false);
        setFocusable(true);
        k0c k0cVar = u22Var.a;
        b65 b65Var = new b65(context);
        b65Var.d = k0cVar;
        b65Var.R = true;
        b65Var.U = true;
        TextView textView = b65Var.a;
        textView.setTextSize(1, 11.0f);
        textView.setPadding(bm.M(8.0f), 0, bm.M(8.0f), 0);
        b65Var.b(false);
        b65Var.b.setLayoutParams(o6f.d(24, 24.0f, 49, 0.0f, 4.0f, 0.0f, 0.0f));
        b65Var.x = p0c.u0(p0c.Ll, k0cVar);
        b65Var.s = p0c.u0(p0c.Jl, k0cVar);
        b65Var.w = p0c.u0(p0c.Kl, k0cVar);
        b65Var.a();
        this.a = b65Var;
        addView(b65Var, o6f.c(-1.0f, -1));
    }

    public final void a(int i, String str, a65 a65Var) {
        this.a.setText(str);
        this.a.setTabAnimation(a65Var);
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
