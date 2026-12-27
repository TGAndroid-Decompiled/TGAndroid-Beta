package defpackage;

import android.content.Context;
import android.view.View;
import android.view.WindowManager;
import android.widget.FrameLayout;
public final class i41 extends FrameLayout {
    public final j41 a;

    public i41(j41 j41Var, Context context) {
        super(context);
        this.a = j41Var;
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
        j41 j41Var = this.a;
        super.removeView(view);
        try {
            j41Var.dismiss();
        } catch (Exception unused) {
        }
        q51.h(j41Var.a);
    }

    public void setTouchable(boolean z) {
        j41 j41Var = this.a;
        WindowManager.LayoutParams layoutParams = j41Var.b;
        if (layoutParams == null) {
            return;
        }
        int i = layoutParams.flags;
        if (!z) {
            layoutParams.flags = i | 16;
        } else {
            layoutParams.flags = i & (-17);
        }
        j41Var.getWindow().setAttributes(layoutParams);
    }
}
