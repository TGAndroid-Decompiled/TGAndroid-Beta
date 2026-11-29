package defpackage;

import android.content.Context;
import android.view.View;
import android.view.WindowManager;
import android.widget.FrameLayout;
public final class n21 extends FrameLayout {
    public final o21 a;

    public n21(o21 o21Var, Context context) {
        super(context);
        this.a = o21Var;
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
        o21 o21Var = this.a;
        super.removeView(view);
        try {
            o21Var.dismiss();
        } catch (Exception unused) {
        }
        v31.h(o21Var.a);
    }

    public void setTouchable(boolean z) {
        o21 o21Var = this.a;
        WindowManager.LayoutParams layoutParams = o21Var.b;
        if (layoutParams == null) {
            return;
        }
        int i = layoutParams.flags;
        if (!z) {
            layoutParams.flags = i | 16;
        } else {
            layoutParams.flags = i & (-17);
        }
        o21Var.getWindow().setAttributes(layoutParams);
    }
}
