package defpackage;

import android.content.Context;
import android.view.View;
import android.view.WindowManager;
import android.widget.FrameLayout;
public final class v21 extends FrameLayout {
    public final w21 a;

    public v21(w21 w21Var, Context context) {
        super(context);
        this.a = w21Var;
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
        w21 w21Var = this.a;
        super.removeView(view);
        try {
            w21Var.dismiss();
        } catch (Exception unused) {
        }
        c41.h(w21Var.a);
    }

    public void setTouchable(boolean z) {
        w21 w21Var = this.a;
        WindowManager.LayoutParams layoutParams = w21Var.b;
        if (layoutParams == null) {
            return;
        }
        int i = layoutParams.flags;
        if (!z) {
            layoutParams.flags = i | 16;
        } else {
            layoutParams.flags = i & (-17);
        }
        w21Var.getWindow().setAttributes(layoutParams);
    }
}
