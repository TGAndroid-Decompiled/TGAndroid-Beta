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
public final class iz0 extends Dialog {
    public final uz0 a;
    public final hz0 b;
    public final gz0 c;
    public final Paint d;
    public boolean e;

    public iz0(uz0 uz0Var) {
        super(uz0Var.mo4d().getContext(), 2131755352);
        Paint paint = new Paint(1);
        this.d = paint;
        this.a = uz0Var;
        vz0 mo4d = uz0Var.mo4d();
        gz0 gz0Var = new gz0(this, getContext());
        this.c = gz0Var;
        paint.setColor(aje.v0(null, aje.U6, false));
        hz0 hz0Var = new hz0(mo4d);
        this.b = hz0Var;
        setContentView(hz0Var, new ViewGroup.LayoutParams(-1, -1));
        hz0Var.addView(gz0Var, nqh.e(-1, -2, 80));
        hz0Var.setClipToPadding(false);
    }

    public static void a(uz0 uz0Var) {
        e T = LaunchActivity.T();
        if (T != null) {
            if (nm.S1() || uz0Var.j() || nm.w1(T)) {
                iz0 iz0Var = new iz0(uz0Var);
                if (uz0Var.k(iz0Var)) {
                    hz0 hz0Var = iz0Var.b;
                    View view = (View) hz0Var.a;
                    nm.F2(view);
                    hz0Var.addView(view, nqh.e(-1, -1, 119));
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
            tg4.g(e, true);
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
        nm.m(attributes);
        window.setAttributes(attributes);
        window.setStatusBarColor(0);
        hz0 hz0Var = this.b;
        hz0Var.setFitsSystemWindows(true);
        hz0Var.setSystemUiVisibility(1792);
        hz0Var.setPadding(0, 0, 0, 0);
        hz0Var.setOnApplyWindowInsetsListener(new fu((byte) 1));
    }
}
