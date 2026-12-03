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
        rtb rtbVar = w22Var.a;
        d35 d35Var = new d35(context);
        d35Var.d = rtbVar;
        d35Var.R = true;
        d35Var.U = true;
        TextView textView = d35Var.a;
        textView.setTextSize(1, 11.0f);
        textView.setPadding(ol.M(8.0f), 0, ol.M(8.0f), 0);
        d35Var.b(false);
        d35Var.b.setLayoutParams(sye.d(24, 24.0f, 49, 0.0f, 4.0f, 0.0f, 0.0f));
        d35Var.x = wtb.v0(wtb.Tl, rtbVar);
        d35Var.s = wtb.v0(wtb.Rl, rtbVar);
        d35Var.w = wtb.v0(wtb.Sl, rtbVar);
        d35Var.a();
        this.a = d35Var;
        addView(d35Var, sye.c(-1.0f, -1));
    }

    public final void a(int i, String str, c35 c35Var) {
        this.a.setText(str);
        this.a.setTabAnimation(c35Var);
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
