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
public final class n01 extends Dialog {
    public final z01 a;
    public final m01 b;
    public final l01 c;
    public final Paint d;
    public boolean e;

    public n01(z01 z01Var) {
        super(z01Var.d().getContext(), 2131755352);
        Paint paint = new Paint(1);
        this.d = paint;
        this.a = z01Var;
        a11 d = z01Var.d();
        l01 l01Var = new l01(this, getContext());
        this.c = l01Var;
        paint.setColor(d7c.v0(null, d7c.U6, false));
        m01 m01Var = new m01(d);
        this.b = m01Var;
        setContentView(m01Var, new ViewGroup.LayoutParams(-1, -1));
        m01Var.addView(l01Var, eff.e(-1, -2, 80));
        m01Var.setClipToPadding(false);
    }

    public static void a(z01 z01Var) {
        e T = LaunchActivity.T();
        if (T != null) {
            if (cn.S1() || z01Var.i() || cn.w1(T)) {
                n01 n01Var = new n01(z01Var);
                if (z01Var.k(n01Var)) {
                    m01 m01Var = n01Var.b;
                    View view = (View) m01Var.a;
                    cn.F2(view);
                    m01Var.addView(view, eff.e(-1, -1, 119));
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
            rk4.g(e, true);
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
        cn.m(attributes);
        window.setAttributes(attributes);
        window.setStatusBarColor(0);
        m01 m01Var = this.b;
        m01Var.setFitsSystemWindows(true);
        m01Var.setSystemUiVisibility(1792);
        m01Var.setPadding(0, 0, 0, 0);
        m01Var.setOnApplyWindowInsetsListener(new vu((byte) 1));
    }
}
