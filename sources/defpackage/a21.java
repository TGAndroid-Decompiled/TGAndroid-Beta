package defpackage;

import android.app.Dialog;
import android.content.Context;
import android.os.Build;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import java.util.WeakHashMap;
public final class a21 extends Dialog {
    public final z11 a;
    public final WindowManager.LayoutParams b;

    public a21(Context context, az azVar) {
        super(context);
        gl.T(getWindow());
        z11 z11Var = new z11(this, context);
        this.a = z11Var;
        setContentView(z11Var, new ViewGroup.LayoutParams(-1, -1));
        ng0 ng0Var = new ng0(this, (byte) 18);
        WeakHashMap weakHashMap = pmc.a;
        hmc.i(z11Var, ng0Var);
        int i = Build.VERSION.SDK_INT;
        if (i >= 30) {
            z11Var.setSystemUiVisibility(1792);
        } else {
            z11Var.setSystemUiVisibility(1280);
        }
        z11Var.setTag(2131296353, new fy(azVar, (byte) 3));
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
            gl.j3(this, gl.B(etb.w0(null, etb.a7, false)) > 0.721f);
        } catch (Exception unused) {
        }
    }

    public static z11 a(Context context) {
        return new a21(context, null).a;
    }

    @Override
    public final void show() {
        if (!gl.L1(getContext())) {
            return;
        }
        super.show();
    }
}
