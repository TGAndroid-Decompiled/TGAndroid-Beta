package defpackage;

import android.content.Context;
import android.view.View;
import android.view.WindowManager;
import android.widget.FrameLayout;
public final class o41 extends FrameLayout {
    public final p41 a;

    public o41(p41 p41Var, Context context) {
        super(context);
        this.a = p41Var;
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
        p41 p41Var = this.a;
        super.removeView(view);
        try {
            p41Var.dismiss();
        } catch (Exception unused) {
        }
        w51.h(p41Var.a);
    }

    public void setTouchable(boolean z) {
        p41 p41Var = this.a;
        WindowManager.LayoutParams layoutParams = p41Var.b;
        if (layoutParams == null) {
            return;
        }
        int i = layoutParams.flags;
        if (!z) {
            layoutParams.flags = i | 16;
        } else {
            layoutParams.flags = i & (-17);
        }
        p41Var.getWindow().setAttributes(layoutParams);
    }
}
