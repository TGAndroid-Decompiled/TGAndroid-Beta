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
public final class ey0 extends Dialog {
    public final py0 a;
    public final dy0 b;
    public final cy0 c;
    public final Paint d;
    public boolean e;

    public ey0(py0 py0Var) {
        super(py0Var.mo24d().getContext(), 2131755352);
        Paint paint = new Paint(1);
        this.d = paint;
        this.a = py0Var;
        qy0 mo24d = py0Var.mo24d();
        cy0 cy0Var = new cy0(this, getContext());
        this.c = cy0Var;
        paint.setColor(zsb.w0(null, zsb.a7, false));
        dy0 dy0Var = new dy0(mo24d);
        this.b = dy0Var;
        setContentView(dy0Var, new ViewGroup.LayoutParams(-1, -1));
        dy0Var.addView(cy0Var, rxe.e(-1, -2, 80));
        dy0Var.setClipToPadding(false);
    }

    public static void a(py0 py0Var) {
        e S = LaunchActivity.S();
        if (S != null) {
            if (gl.P1() || py0Var.h() || gl.t1(S)) {
                ey0 ey0Var = new ey0(py0Var);
                if (py0Var.k(ey0Var)) {
                    dy0 dy0Var = ey0Var.b;
                    View view = (View) dy0Var.a;
                    gl.C2(view);
                    dy0Var.addView(view, rxe.e(-1, -1, 119));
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
            zd4.g(e, true);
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
        gl.m(attributes);
        window.setAttributes(attributes);
        window.setStatusBarColor(0);
        dy0 dy0Var = this.b;
        dy0Var.setFitsSystemWindows(true);
        dy0Var.setSystemUiVisibility(1792);
        dy0Var.setPadding(0, 0, 0, 0);
        dy0Var.setOnApplyWindowInsetsListener(new ss((byte) 1));
    }
}
