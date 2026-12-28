package defpackage;

import android.content.Context;
import android.view.View;
import android.view.WindowManager;
import android.widget.FrameLayout;
public final class g31 extends FrameLayout {
    public final h31 a;

    public g31(h31 h31Var, Context context) {
        super(context);
        this.a = h31Var;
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
        h31 h31Var = this.a;
        super.removeView(view);
        try {
            h31Var.dismiss();
        } catch (Exception unused) {
        }
        n41.h(h31Var.a);
    }

    public void setTouchable(boolean z) {
        h31 h31Var = this.a;
        WindowManager.LayoutParams layoutParams = h31Var.b;
        if (layoutParams == null) {
            return;
        }
        int i = layoutParams.flags;
        if (!z) {
            layoutParams.flags = i | 16;
        } else {
            layoutParams.flags = i & (-17);
        }
        h31Var.getWindow().setAttributes(layoutParams);
    }
}
