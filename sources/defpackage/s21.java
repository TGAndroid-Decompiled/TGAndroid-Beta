package defpackage;

import android.app.Dialog;
import android.content.Context;
import android.os.Build;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import java.util.WeakHashMap;
public final class s21 extends Dialog {
    public final r21 a;
    public final WindowManager.LayoutParams b;

    public s21(Context context, tz tzVar) {
        super(context);
        ul.T(getWindow());
        r21 r21Var = new r21(this, context);
        this.a = r21Var;
        setContentView(r21Var, new ViewGroup.LayoutParams(-1, -1));
        wh0 wh0Var = new wh0(this, (byte) 17);
        WeakHashMap weakHashMap = gpc.a;
        yoc.i(r21Var, wh0Var);
        int i = Build.VERSION.SDK_INT;
        if (i >= 30) {
            r21Var.setSystemUiVisibility(1792);
        } else {
            r21Var.setSystemUiVisibility(1280);
        }
        r21Var.setTag(2131296353, new yy(tzVar, (byte) 3));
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
            ul.k3(this, ul.B(svb.x0(null, svb.a7, false)) > 0.721f);
        } catch (Exception unused) {
        }
    }

    public static r21 a(Context context) {
        return new s21(context, null).a;
    }

    @Override
    public final void show() {
        if (!ul.M1(getContext())) {
            return;
        }
        super.show();
    }
}
