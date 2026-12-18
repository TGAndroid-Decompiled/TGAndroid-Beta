package defpackage;

import android.app.Dialog;
import android.content.Context;
import android.os.Build;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import java.util.WeakHashMap;
public final class p31 extends Dialog {
    public final o31 a;
    public final WindowManager.LayoutParams b;

    public p31(Context context, f00 f00Var) {
        super(context);
        cm.T(getWindow());
        o31 o31Var = new o31(this, context);
        this.a = o31Var;
        setContentView(o31Var, new ViewGroup.LayoutParams(-1, -1));
        xh0 xh0Var = new xh0(this, (byte) 18);
        WeakHashMap weakHashMap = c2d.a;
        u1d.i(o31Var, xh0Var);
        int i = Build.VERSION.SDK_INT;
        if (i >= 30) {
            o31Var.setSystemUiVisibility(1792);
        } else {
            o31Var.setSystemUiVisibility(1280);
        }
        o31Var.setTag(2131296353, new iz(f00Var, (byte) 3));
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
            cm.l3(this, cm.B(j6c.v0(null, j6c.U6, false)) > 0.721f);
        } catch (Exception unused) {
        }
    }

    public static o31 a(Context context) {
        return new p31(context, null).a;
    }

    @Override
    public final void show() {
        if (!cm.N1(getContext())) {
            return;
        }
        super.show();
    }
}
