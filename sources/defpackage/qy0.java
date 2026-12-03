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
public final class qy0 extends Dialog {
    public final bz0 a;
    public final py0 b;
    public final oy0 c;
    public final Paint d;
    public boolean e;

    public qy0(bz0 bz0Var) {
        super(bz0Var.mo9d().getContext(), 2131755352);
        Paint paint = new Paint(1);
        this.d = paint;
        this.a = bz0Var;
        cz0 mo9d = bz0Var.mo9d();
        oy0 oy0Var = new oy0(this, getContext());
        this.c = oy0Var;
        paint.setColor(wtb.w0(null, wtb.a7, false));
        py0 py0Var = new py0(mo9d);
        this.b = py0Var;
        setContentView(py0Var, new ViewGroup.LayoutParams(-1, -1));
        py0Var.addView(oy0Var, sye.e(-1, -2, 80));
        py0Var.setClipToPadding(false);
    }

    public static void a(bz0 bz0Var) {
        e S = LaunchActivity.S();
        if (S != null) {
            if (ol.P1() || bz0Var.h() || ol.t1(S)) {
                qy0 qy0Var = new qy0(bz0Var);
                if (bz0Var.k(qy0Var)) {
                    py0 py0Var = qy0Var.b;
                    View view = (View) py0Var.a;
                    ol.C2(view);
                    py0Var.addView(view, sye.e(-1, -1, 119));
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
            ue4.g(e, true);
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
        ol.m(attributes);
        window.setAttributes(attributes);
        window.setStatusBarColor(0);
        py0 py0Var = this.b;
        py0Var.setFitsSystemWindows(true);
        py0Var.setSystemUiVisibility(1792);
        py0Var.setPadding(0, 0, 0, 0);
        py0Var.setOnApplyWindowInsetsListener(new ft((byte) 1));
    }
}
