package defpackage;

import android.content.Context;
import android.view.View;
import android.view.WindowManager;
import android.widget.FrameLayout;
public final class m41 extends FrameLayout {
    public final n41 a;

    public m41(n41 n41Var, Context context) {
        super(context);
        this.a = n41Var;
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
        n41 n41Var = this.a;
        super.removeView(view);
        try {
            n41Var.dismiss();
        } catch (Exception unused) {
        }
        u51.h(n41Var.a);
    }

    public void setTouchable(boolean z) {
        n41 n41Var = this.a;
        WindowManager.LayoutParams layoutParams = n41Var.b;
        if (layoutParams == null) {
            return;
        }
        int i = layoutParams.flags;
        if (!z) {
            layoutParams.flags = i | 16;
        } else {
            layoutParams.flags = i & (-17);
        }
        n41Var.getWindow().setAttributes(layoutParams);
    }
}
