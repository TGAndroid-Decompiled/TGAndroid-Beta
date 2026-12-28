package defpackage;

import android.app.Dialog;
import android.content.Context;
import android.os.Build;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import java.util.WeakHashMap;
public final class h31 extends Dialog {
    public final g31 a;
    public final WindowManager.LayoutParams b;

    public h31(Context context, o00 o00Var) {
        super(context);
        nm.T(getWindow());
        g31 g31Var = new g31(this, context);
        this.a = g31Var;
        setContentView(g31Var, new ViewGroup.LayoutParams(-1, -1));
        ag0 ag0Var = new ag0(this, (byte) 20);
        WeakHashMap weakHashMap = fef.a;
        xdf.i(g31Var, ag0Var);
        int i = Build.VERSION.SDK_INT;
        if (i >= 30) {
            g31Var.setSystemUiVisibility(1792);
        } else {
            g31Var.setSystemUiVisibility(1280);
        }
        g31Var.setTag(2131296353, new tz(o00Var, (byte) 4));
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
            nm.n3(this, nm.B(aje.v0(null, aje.U6, false)) > 0.721f);
        } catch (Exception unused) {
        }
    }

    public static g31 a(Context context) {
        return new h31(context, null).a;
    }

    @Override
    public final void show() {
        if (!nm.O1(getContext())) {
            return;
        }
        super.show();
    }
}
