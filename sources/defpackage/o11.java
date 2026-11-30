package defpackage;

import android.content.Context;
import android.view.View;
import android.view.WindowManager;
import android.widget.FrameLayout;
public final class o11 extends FrameLayout {
    public final p11 a;

    public o11(p11 p11Var, Context context) {
        super(context);
        this.a = p11Var;
    }

    @Override
    public final void addView(View view) {
        super.addView(view);
        this.a.show();
    }

    public WindowManager.LayoutParams getLayout() {
        return this.a.b;
    }

    @Override
    public final void removeView(View view) {
        p11 p11Var = this.a;
        super.removeView(view);
        try {
            p11Var.dismiss();
        } catch (Exception unused) {
        }
        w21.h(p11Var.a);
    }

    public void setTouchable(boolean z) {
        p11 p11Var = this.a;
        WindowManager.LayoutParams layoutParams = p11Var.b;
        if (layoutParams == null) {
            return;
        }
        int i = layoutParams.flags;
        if (!z) {
            layoutParams.flags = i | 16;
        } else {
            layoutParams.flags = i & (-17);
        }
        p11Var.getWindow().setAttributes(layoutParams);
    }
}
