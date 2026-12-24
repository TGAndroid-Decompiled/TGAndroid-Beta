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
public final class o01 extends Dialog {
    public final a11 a;
    public final n01 b;
    public final m01 c;
    public final Paint d;
    public boolean e;

    public o01(a11 a11Var) {
        super(a11Var.mo23d().getContext(), 2131755352);
        Paint paint = new Paint(1);
        this.d = paint;
        this.a = a11Var;
        b11 mo23d = a11Var.mo23d();
        m01 m01Var = new m01(this, getContext());
        this.c = m01Var;
        paint.setColor(l8c.v0(null, l8c.U6, false));
        n01 n01Var = new n01(mo23d);
        this.b = n01Var;
        setContentView(n01Var, new ViewGroup.LayoutParams(-1, -1));
        n01Var.addView(m01Var, mgf.e(-1, -2, 80));
        n01Var.setClipToPadding(false);
    }

    public static void a(a11 a11Var) {
        e T = LaunchActivity.T();
        if (T != null) {
            if (cn.S1() || a11Var.i() || cn.w1(T)) {
                o01 o01Var = new o01(a11Var);
                if (a11Var.k(o01Var)) {
                    n01 n01Var = o01Var.b;
                    View view = (View) n01Var.a;
                    cn.F2(view);
                    n01Var.addView(view, mgf.e(-1, -1, 119));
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
            tk4.g(e, true);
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
        n01 n01Var = this.b;
        n01Var.setFitsSystemWindows(true);
        n01Var.setSystemUiVisibility(1792);
        n01Var.setPadding(0, 0, 0, 0);
        n01Var.setOnApplyWindowInsetsListener(new vu((byte) 1));
    }
}
