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
public final class pz0 extends Dialog {
    public final a01 a;
    public final oz0 b;
    public final nz0 c;
    public final Paint d;
    public boolean e;

    public pz0(a01 a01Var) {
        super(a01Var.mo22d().getContext(), 2131755352);
        Paint paint = new Paint(1);
        this.d = paint;
        this.a = a01Var;
        b01 mo22d = a01Var.mo22d();
        nz0 nz0Var = new nz0(this, getContext());
        this.c = nz0Var;
        paint.setColor(j6c.v0(null, j6c.U6, false));
        oz0 oz0Var = new oz0(mo22d);
        this.b = oz0Var;
        setContentView(oz0Var, new ViewGroup.LayoutParams(-1, -1));
        oz0Var.addView(nz0Var, zdf.e(-1, -2, 80));
        oz0Var.setClipToPadding(false);
    }

    public static void a(a01 a01Var) {
        e S = LaunchActivity.S();
        if (S != null) {
            if (cm.R1() || a01Var.i() || cm.v1(S)) {
                pz0 pz0Var = new pz0(a01Var);
                if (a01Var.k(pz0Var)) {
                    oz0 oz0Var = pz0Var.b;
                    View view = (View) oz0Var.a;
                    cm.E2(view);
                    oz0Var.addView(view, zdf.e(-1, -1, 119));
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
            pj4.g(e, true);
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
        cm.m(attributes);
        window.setAttributes(attributes);
        window.setStatusBarColor(0);
        oz0 oz0Var = this.b;
        oz0Var.setFitsSystemWindows(true);
        oz0Var.setSystemUiVisibility(1792);
        oz0Var.setPadding(0, 0, 0, 0);
        oz0Var.setOnApplyWindowInsetsListener(new vt((byte) 1));
    }
}
