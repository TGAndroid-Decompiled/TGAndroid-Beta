package defpackage;

import android.content.Context;
import android.view.View;
import android.view.WindowManager;
import android.widget.FrameLayout;
public final class t21 extends FrameLayout {
    public final u21 a;

    public t21(u21 u21Var, Context context) {
        super(context);
        this.a = u21Var;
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
        u21 u21Var = this.a;
        super.removeView(view);
        try {
            u21Var.dismiss();
        } catch (Exception unused) {
        }
        b41.h(u21Var.a);
    }

    public void setTouchable(boolean z) {
        u21 u21Var = this.a;
        WindowManager.LayoutParams layoutParams = u21Var.b;
        if (layoutParams == null) {
            return;
        }
        int i = layoutParams.flags;
        if (!z) {
            layoutParams.flags = i | 16;
        } else {
            layoutParams.flags = i & (-17);
        }
        u21Var.getWindow().setAttributes(layoutParams);
    }
}
