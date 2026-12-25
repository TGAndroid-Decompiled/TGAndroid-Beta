package defpackage;

import android.app.Dialog;
import android.content.Context;
import android.os.Build;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import java.util.WeakHashMap;
public final class n41 extends Dialog {
    public final m41 a;
    public final WindowManager.LayoutParams b;

    public n41(Context context, f10 f10Var) {
        super(context);
        cn.T(getWindow());
        m41 m41Var = new m41(this, context);
        this.a = m41Var;
        setContentView(m41Var, new ViewGroup.LayoutParams(-1, -1));
        wg0 wg0Var = new wg0(this, (byte) 20);
        WeakHashMap weakHashMap = b3d.a;
        t2d.i(m41Var, wg0Var);
        int i = Build.VERSION.SDK_INT;
        if (i >= 30) {
            m41Var.setSystemUiVisibility(1792);
        } else {
            m41Var.setSystemUiVisibility(1280);
        }
        m41Var.setTag(2131296353, new k00(f10Var, (byte) 4));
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
            cn.m3(this, cn.B(d7c.v0(null, d7c.U6, false)) > 0.721f);
        } catch (Exception unused) {
        }
    }

    public static m41 a(Context context) {
        return new n41(context, null).a;
    }

    @Override
    public final void show() {
        if (!cn.O1(getContext())) {
            return;
        }
        super.show();
    }
}
