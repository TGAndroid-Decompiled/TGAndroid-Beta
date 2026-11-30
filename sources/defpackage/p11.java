package defpackage;

import android.app.Dialog;
import android.content.Context;
import android.os.Build;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import java.util.WeakHashMap;
public final class p11 extends Dialog {
    public final o11 a;
    public final WindowManager.LayoutParams b;

    public p11(Context context, oy oyVar) {
        super(context);
        gl.T(getWindow());
        o11 o11Var = new o11(this, context);
        this.a = o11Var;
        setContentView(o11Var, new ViewGroup.LayoutParams(-1, -1));
        tg0 tg0Var = new tg0(this, (byte) 17);
        WeakHashMap weakHashMap = zjc.a;
        rjc.i(o11Var, tg0Var);
        int i = Build.VERSION.SDK_INT;
        if (i >= 30) {
            o11Var.setSystemUiVisibility(1792);
        } else {
            o11Var.setSystemUiVisibility(1280);
        }
        o11Var.setTag(2131296353, new s10(oyVar, (byte) 2));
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
            gl.j3(this, gl.B(pqb.w0(null, pqb.a7, false)) > 0.721f);
        } catch (Exception unused) {
        }
    }

    public static o11 a(Context context) {
        return new p11(context, null).a;
    }

    @Override
    public final void show() {
        if (!gl.L1(getContext())) {
            return;
        }
        super.show();
    }
}
