package defpackage;

import android.content.Context;
import android.view.View;
import android.view.WindowManager;
import android.widget.FrameLayout;
public final class r21 extends FrameLayout {
    public final s21 a;

    public r21(s21 s21Var, Context context) {
        super(context);
        this.a = s21Var;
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
        s21 s21Var = this.a;
        super.removeView(view);
        try {
            s21Var.dismiss();
        } catch (Exception unused) {
        }
        z31.h(s21Var.a);
    }

    public void setTouchable(boolean z) {
        s21 s21Var = this.a;
        WindowManager.LayoutParams layoutParams = s21Var.b;
        if (layoutParams == null) {
            return;
        }
        int i = layoutParams.flags;
        if (!z) {
            layoutParams.flags = i | 16;
        } else {
            layoutParams.flags = i & (-17);
        }
        s21Var.getWindow().setAttributes(layoutParams);
    }
}
