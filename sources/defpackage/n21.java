package defpackage;

import android.app.Dialog;
import android.content.Context;
import android.os.Build;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import java.util.WeakHashMap;
public final class n21 extends Dialog {
    public final m21 a;
    public final WindowManager.LayoutParams b;

    public n21(Context context, oz ozVar) {
        super(context);
        pl.T(getWindow());
        m21 m21Var = new m21(this, context);
        this.a = m21Var;
        setContentView(m21Var, new ViewGroup.LayoutParams(-1, -1));
        bh0 bh0Var = new bh0(this, (byte) 18);
        WeakHashMap weakHashMap = knc.a;
        cnc.i(m21Var, bh0Var);
        int i = Build.VERSION.SDK_INT;
        if (i >= 30) {
            m21Var.setSystemUiVisibility(1792);
        } else {
            m21Var.setSystemUiVisibility(1280);
        }
        m21Var.setTag(2131296353, new ty(ozVar, (byte) 3));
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
            pl.k3(this, pl.B(wtb.w0(null, wtb.a7, false)) > 0.721f);
        } catch (Exception unused) {
        }
    }

    public static m21 a(Context context) {
        return new n21(context, null).a;
    }

    @Override
    public final void show() {
        if (!pl.M1(getContext())) {
            return;
        }
        super.show();
    }
}
