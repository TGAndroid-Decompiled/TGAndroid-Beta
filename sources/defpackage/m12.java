package defpackage;

import android.content.Context;
import android.widget.TextView;
public final class m12 extends n12 {
    public byte b;
    public final s12 c;

    public m12(s12 s12Var, Context context) {
        super(context);
        this.c = s12Var;
        setWillNotDraw(false);
        setFocusable(true);
        int i = s12.G4;
        kqb kqbVar = s12Var.J0;
        r05 r05Var = new r05(context);
        r05Var.d = kqbVar;
        r05Var.R = true;
        TextView textView = r05Var.a;
        textView.setTextSize(1, 11.0f);
        textView.setPadding(gl.M(8.0f), 0, gl.M(8.0f), 0);
        r05Var.b(false);
        r05Var.b.setLayoutParams(que.d(24, 24.0f, 49, 0.0f, 4.0f, 0.0f, 0.0f));
        r05Var.x = pqb.v0(pqb.Tl, kqbVar);
        r05Var.s = pqb.v0(pqb.Rl, kqbVar);
        r05Var.w = pqb.v0(pqb.Sl, kqbVar);
        r05Var.a();
        this.a = r05Var;
        addView(r05Var, que.c(-1.0f, -1));
    }

    public final void a(int i, String str, q05 q05Var) {
        this.a.setText(str);
        this.a.setTabAnimation(q05Var);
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
