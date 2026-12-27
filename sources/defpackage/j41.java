package defpackage;

import android.app.Dialog;
import android.content.Context;
import android.os.Build;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import java.util.WeakHashMap;
public final class j41 extends Dialog {
    public final i41 a;
    public final WindowManager.LayoutParams b;

    public j41(Context context, d10 d10Var) {
        super(context);
        an.T(getWindow());
        i41 i41Var = new i41(this, context);
        this.a = i41Var;
        setContentView(i41Var, new ViewGroup.LayoutParams(-1, -1));
        tg0 tg0Var = new tg0(this, (byte) 20);
        WeakHashMap weakHashMap = sne.a;
        kne.i(i41Var, tg0Var);
        int i = Build.VERSION.SDK_INT;
        if (i >= 30) {
            i41Var.setSystemUiVisibility(1792);
        } else {
            i41Var.setSystemUiVisibility(1280);
        }
        i41Var.setTag(2131296353, new i00(d10Var, (byte) 4));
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
            an.n3(this, an.B(ord.v0(null, ord.U6, false)) > 0.721f);
        } catch (Exception unused) {
        }
    }

    public static i41 a(Context context) {
        return new j41(context, null).a;
    }

    @Override
    public final void show() {
        if (!an.O1(getContext())) {
            return;
        }
        super.show();
    }
}
