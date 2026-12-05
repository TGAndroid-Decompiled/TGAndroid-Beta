package defpackage;

import android.app.Dialog;
import android.graphics.Paint;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowInsets;
import android.view.WindowManager;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class ry0 extends Dialog {
    public final cz0 a;
    public final qy0 b;
    public final py0 c;
    public final Paint d;
    public boolean e;

    public ry0(cz0 cz0Var) {
        super(cz0Var.mo10d().getContext(), 2131755352);
        Paint paint = new Paint(1);
        this.d = paint;
        this.a = cz0Var;
        dz0 mo10d = cz0Var.mo10d();
        py0 py0Var = new py0(this, getContext());
        this.c = py0Var;
        paint.setColor(lvb.w0(null, lvb.a7, false));
        qy0 qy0Var = new qy0(mo10d);
        this.b = qy0Var;
        setContentView(qy0Var, new ViewGroup.LayoutParams(-1, -1));
        qy0Var.addView(py0Var, j0f.e(-1, -2, 80));
        qy0Var.setClipToPadding(false);
    }

    public static void a(cz0 cz0Var) {
        e S = LaunchActivity.S();
        if (S != null) {
            if (pl.Q1() || cz0Var.i() || pl.u1(S)) {
                ry0 ry0Var = new ry0(cz0Var);
                if (cz0Var.k(ry0Var)) {
                    qy0 qy0Var = ry0Var.b;
                    View view = (View) qy0Var.a;
                    pl.D2(view);
                    qy0Var.addView(view, j0f.e(-1, -1, 119));
                }
            }
        }
    }

    public static WindowInsets c(View view, WindowInsets windowInsets) {
        WindowInsets windowInsets2;
        view.setPadding(0, 0, 0, windowInsets.getSystemWindowInsetBottom());
        if (Build.VERSION.SDK_INT >= 30) {
            windowInsets2 = WindowInsets.CONSUMED;
            return windowInsets2;
        }
        return windowInsets.consumeSystemWindowInsets();
    }

    public final void b() {
        this.a.k(null);
        if (!this.e) {
            return;
        }
        this.e = false;
        try {
            super.dismiss();
        } catch (Exception e) {
            ef4.g(e, true);
        }
    }

    @Override
    public final void dismiss() {
        this.a.a(false);
    }

    @Override
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Window window = getWindow();
        if (Build.VERSION.SDK_INT >= 30) {
            window.addFlags(-2147483392);
        } else {
            window.addFlags(-2147417856);
        }
        window.setWindowAnimations(2131755178);
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.width = -1;
        attributes.gravity = 51;
        attributes.dimAmount = 0.0f;
        attributes.flags &= -3;
        attributes.softInputMode = 16;
        attributes.height = -1;
        pl.m(attributes);
        window.setAttributes(attributes);
        window.setStatusBarColor(0);
        qy0 qy0Var = this.b;
        qy0Var.setFitsSystemWindows(true);
        qy0Var.setSystemUiVisibility(1792);
        qy0Var.setPadding(0, 0, 0, 0);
        qy0Var.setOnApplyWindowInsetsListener(new gt((byte) 1));
    }
}
