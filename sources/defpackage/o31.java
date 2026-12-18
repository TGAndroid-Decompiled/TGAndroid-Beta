package defpackage;

import android.content.Context;
import android.view.View;
import android.view.WindowManager;
import android.widget.FrameLayout;
public final class o31 extends FrameLayout {
    public final p31 a;

    public o31(p31 p31Var, Context context) {
        super(context);
        this.a = p31Var;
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
        p31 p31Var = this.a;
        super.removeView(view);
        try {
            p31Var.dismiss();
        } catch (Exception unused) {
        }
        w41.h(p31Var.a);
    }

    public void setTouchable(boolean z) {
        p31 p31Var = this.a;
        WindowManager.LayoutParams layoutParams = p31Var.b;
        if (layoutParams == null) {
            return;
        }
        int i = layoutParams.flags;
        if (!z) {
            layoutParams.flags = i | 16;
        } else {
            layoutParams.flags = i & (-17);
        }
        p31Var.getWindow().setAttributes(layoutParams);
    }
}
