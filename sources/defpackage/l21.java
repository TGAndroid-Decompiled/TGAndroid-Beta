package defpackage;

import android.content.Context;
import android.view.View;
import android.view.WindowManager;
import android.widget.FrameLayout;
public final class l21 extends FrameLayout {
    public final m21 a;

    public l21(m21 m21Var, Context context) {
        super(context);
        this.a = m21Var;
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
        m21 m21Var = this.a;
        super.removeView(view);
        try {
            m21Var.dismiss();
        } catch (Exception unused) {
        }
        t31.h(m21Var.a);
    }

    public void setTouchable(boolean z) {
        m21 m21Var = this.a;
        WindowManager.LayoutParams layoutParams = m21Var.b;
        if (layoutParams == null) {
            return;
        }
        int i = layoutParams.flags;
        if (!z) {
            layoutParams.flags = i | 16;
        } else {
            layoutParams.flags = i & (-17);
        }
        m21Var.getWindow().setAttributes(layoutParams);
    }
}
