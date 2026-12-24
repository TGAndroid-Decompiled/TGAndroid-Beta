package defpackage;

import android.app.Dialog;
import android.content.Context;
import android.os.Build;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import java.util.WeakHashMap;
public final class u21 extends Dialog {
    public final t21 a;
    public final WindowManager.LayoutParams b;

    public u21(Context context, a00 a00Var) {
        super(context);
        bm.T(getWindow());
        t21 t21Var = new t21(this, context);
        this.a = t21Var;
        setContentView(t21Var, new ViewGroup.LayoutParams(-1, -1));
        mh0 mh0Var = new mh0(this, (byte) 18);
        WeakHashMap weakHashMap = cvc.a;
        uuc.i(t21Var, mh0Var);
        int i = Build.VERSION.SDK_INT;
        if (i >= 30) {
            t21Var.setSystemUiVisibility(1792);
        } else {
            t21Var.setSystemUiVisibility(1280);
        }
        t21Var.setTag(2131296353, new dz(a00Var, (byte) 4));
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
            bm.m3(this, bm.B(p0c.v0(null, p0c.U6, false)) > 0.721f);
        } catch (Exception unused) {
        }
    }

    public static t21 a(Context context) {
        return new u21(context, null).a;
    }

    @Override
    public final void show() {
        if (!bm.O1(getContext())) {
            return;
        }
        super.show();
    }
}
