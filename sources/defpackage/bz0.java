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
public final class bz0 extends Dialog {
    public final mz0 a;
    public final az0 b;
    public final zy0 c;
    public final Paint d;
    public boolean e;

    public bz0(mz0 mz0Var) {
        super(mz0Var.mo22d().getContext(), 2131755352);
        Paint paint = new Paint(1);
        this.d = paint;
        this.a = mz0Var;
        nz0 mo22d = mz0Var.mo22d();
        zy0 zy0Var = new zy0(this, getContext());
        this.c = zy0Var;
        paint.setColor(vxb.v0(null, vxb.U6, false));
        az0 az0Var = new az0(mo22d);
        this.b = az0Var;
        setContentView(az0Var, new ViewGroup.LayoutParams(-1, -1));
        az0Var.addView(zy0Var, x2f.e(-1, -2, 80));
        az0Var.setClipToPadding(false);
    }

    public static void a(mz0 mz0Var) {
        e S = LaunchActivity.S();
        if (S != null) {
            if (bm.R1() || mz0Var.i() || bm.v1(S)) {
                bz0 bz0Var = new bz0(mz0Var);
                if (mz0Var.k(bz0Var)) {
                    az0 az0Var = bz0Var.b;
                    View view = (View) az0Var.a;
                    bm.E2(view);
                    az0Var.addView(view, x2f.e(-1, -1, 119));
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
            zf4.g(e, true);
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
        bm.m(attributes);
        window.setAttributes(attributes);
        window.setStatusBarColor(0);
        az0 az0Var = this.b;
        az0Var.setFitsSystemWindows(true);
        az0Var.setSystemUiVisibility(1792);
        az0Var.setPadding(0, 0, 0, 0);
        az0Var.setOnApplyWindowInsetsListener(new tt((byte) 1));
    }
}
