package defpackage;

import android.content.Context;
import android.view.View;
import android.view.WindowManager;
import android.widget.FrameLayout;
public final class h31 extends FrameLayout {
    public final i31 a;

    public h31(i31 i31Var, Context context) {
        super(context);
        this.a = i31Var;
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
        i31 i31Var = this.a;
        super.removeView(view);
        try {
            i31Var.dismiss();
        } catch (Exception unused) {
        }
        o41.h(i31Var.a);
    }

    public void setTouchable(boolean z) {
        i31 i31Var = this.a;
        WindowManager.LayoutParams layoutParams = i31Var.b;
        if (layoutParams == null) {
            return;
        }
        int i = layoutParams.flags;
        if (!z) {
            layoutParams.flags = i | 16;
        } else {
            layoutParams.flags = i & (-17);
        }
        i31Var.getWindow().setAttributes(layoutParams);
    }
}
