package defpackage;

import android.app.Dialog;
import android.content.Context;
import android.os.Build;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import java.util.WeakHashMap;
public final class p41 extends Dialog {
    public final o41 a;
    public final WindowManager.LayoutParams b;

    public p41(Context context, f10 f10Var) {
        super(context);
        cn.T(getWindow());
        o41 o41Var = new o41(this, context);
        this.a = o41Var;
        setContentView(o41Var, new ViewGroup.LayoutParams(-1, -1));
        wg0 wg0Var = new wg0(this, (byte) 20);
        WeakHashMap weakHashMap = m4d.a;
        e4d.i(o41Var, wg0Var);
        int i = Build.VERSION.SDK_INT;
        if (i >= 30) {
            o41Var.setSystemUiVisibility(1792);
        } else {
            o41Var.setSystemUiVisibility(1280);
        }
        o41Var.setTag(2131296353, new k00(f10Var, (byte) 4));
        try {
            Window window = getWindow();
            window.setWindowAnimations(2131755178);
            window.setBackgroundDrawable(null);
            WindowManager.LayoutParams attributes = window.getAttributes();
            this.b = attributes;
            attributes.width = -1;
            attributes.height = -1;
            attributes.gravity = 51;
            attributes.dimAmount = 0.0f;
            attributes.format = -3;
            attributes.flags = ((attributes.flags & (-3)) | (-1946091240)) & (-1025);
            if (i >= 28) {
                attributes.layoutInDisplayCutoutMode = 1;
            }
            window.setAttributes(attributes);
            cn.m3(this, cn.B(l8c.v0(null, l8c.U6, false)) > 0.721f);
        } catch (Exception unused) {
        }
    }

    public static o41 a(Context context) {
        return new p41(context, null).a;
    }

    @Override
    public final void show() {
        if (!cn.O1(getContext())) {
            return;
        }
        super.show();
    }
}
