package defpackage;

import android.content.Context;
import android.widget.TextView;
public final class v22 extends w22 {
    public byte b;
    public final f32 c;

    public v22(f32 f32Var, Context context) {
        super(context);
        this.c = f32Var;
        setWillNotDraw(false);
        setFocusable(true);
        iwb iwbVar = f32Var.a;
        y45 y45Var = new y45(context);
        y45Var.d = iwbVar;
        y45Var.R = true;
        y45Var.U = true;
        TextView textView = y45Var.a;
        textView.setTextSize(1, 11.0f);
        textView.setPadding(bm.M(8.0f), 0, bm.M(8.0f), 0);
        y45Var.b(false);
        y45Var.b.setLayoutParams(k1f.d(24, 24.0f, 49, 0.0f, 4.0f, 0.0f, 0.0f));
        y45Var.x = nwb.w0(nwb.Rl, iwbVar);
        y45Var.s = nwb.w0(nwb.Pl, iwbVar);
        y45Var.w = nwb.w0(nwb.Ql, iwbVar);
        y45Var.a();
        this.a = y45Var;
        addView(y45Var, k1f.c(-1.0f, -1));
    }

    public final void a(int i, String str, x45 x45Var) {
        this.a.setText(str);
        this.a.setTabAnimation(x45Var);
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
