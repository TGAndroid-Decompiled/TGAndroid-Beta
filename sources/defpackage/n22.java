package defpackage;

import android.content.Context;
import android.widget.TextView;
public final class n22 extends o22 {
    public byte b;
    public final x22 c;

    public n22(x22 x22Var, Context context) {
        super(context);
        this.c = x22Var;
        setWillNotDraw(false);
        setFocusable(true);
        stb stbVar = x22Var.a;
        f35 f35Var = new f35(context);
        f35Var.d = stbVar;
        f35Var.R = true;
        f35Var.U = true;
        TextView textView = f35Var.a;
        textView.setTextSize(1, 11.0f);
        textView.setPadding(pl.M(8.0f), 0, pl.M(8.0f), 0);
        f35Var.b(false);
        f35Var.b.setLayoutParams(sye.d(24, 24.0f, 49, 0.0f, 4.0f, 0.0f, 0.0f));
        f35Var.x = wtb.v0(wtb.Tl, stbVar);
        f35Var.s = wtb.v0(wtb.Rl, stbVar);
        f35Var.w = wtb.v0(wtb.Sl, stbVar);
        f35Var.a();
        this.a = f35Var;
        addView(f35Var, sye.c(-1.0f, -1));
    }

    public final void a(int i, String str, e35 e35Var) {
        this.a.setText(str);
        this.a.setTabAnimation(e35Var);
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
