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
        stb stbVar = w22Var.a;
        e35 e35Var = new e35(context);
        e35Var.d = stbVar;
        e35Var.R = true;
        e35Var.U = true;
        TextView textView = e35Var.a;
        textView.setTextSize(1, 11.0f);
        textView.setPadding(ol.M(8.0f), 0, ol.M(8.0f), 0);
        e35Var.b(false);
        e35Var.b.setLayoutParams(tye.d(24, 24.0f, 49, 0.0f, 4.0f, 0.0f, 0.0f));
        e35Var.x = xtb.v0(xtb.Tl, stbVar);
        e35Var.s = xtb.v0(xtb.Rl, stbVar);
        e35Var.w = xtb.v0(xtb.Sl, stbVar);
        e35Var.a();
        this.a = e35Var;
        addView(e35Var, tye.c(-1.0f, -1));
    }

    public final void a(int i, String str, d35 d35Var) {
        this.a.setText(str);
        this.a.setTabAnimation(d35Var);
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
