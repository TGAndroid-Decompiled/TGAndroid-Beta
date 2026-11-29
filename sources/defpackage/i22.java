package defpackage;

import android.content.Context;
import android.widget.TextView;
public final class i22 extends j22 {
    public byte b;
    public final o22 c;

    public i22(o22 o22Var, Context context) {
        super(context);
        this.c = o22Var;
        setWillNotDraw(false);
        setFocusable(true);
        int i = o22.G4;
        wqb wqbVar = o22Var.J0;
        n15 n15Var = new n15(context);
        n15Var.d = wqbVar;
        n15Var.R = true;
        TextView textView = n15Var.a;
        textView.setTextSize(1, 11.0f);
        textView.setPadding(hm.L(8.0f), 0, hm.L(8.0f), 0);
        n15Var.b(false);
        n15Var.b.setLayoutParams(dve.d(24, 24.0f, 49, 0.0f, 4.0f, 0.0f, 0.0f));
        n15Var.x = brb.v0(brb.Tl, wqbVar);
        n15Var.s = brb.v0(brb.Rl, wqbVar);
        n15Var.w = brb.v0(brb.Sl, wqbVar);
        n15Var.a();
        this.a = n15Var;
        addView(n15Var, dve.c(-1.0f, -1));
    }

    public final void a(int i, String str, m15 m15Var) {
        this.a.setText(str);
        this.a.setTabAnimation(m15Var);
        this.b = i;
    }

    @Override
    public final boolean hasOverlappingRendering() {
        return false;
    }

    @Override
    public final void onAttachedToWindow() {
        boolean z;
        super.onAttachedToWindow();
        if (this.b == this.c.T2) {
            z = true;
        } else {
            z = false;
        }
        this.a.f(z, false);
    }
}
