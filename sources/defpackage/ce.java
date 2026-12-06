package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.TypedArray;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.FrameLayout;
import java.util.WeakHashMap;
public final class ce extends wd {
    public static final int[] D1 = {16842932, 16842933};
    public boolean A1;
    public short B1;
    public final c1 C1;
    public int t1;
    public int u1;
    public FrameLayout v1;
    public ViewGroup w1;
    public View x1;
    public DialogInterface.OnShowListener y1;
    public DialogInterface.OnDismissListener z1;

    public ce(int i, nvb nvbVar, Context context) {
        super(i, nvbVar, context);
        this.A1 = false;
        this.B1 = (short) 0;
        this.C1 = new c1(this, (byte) 9);
    }

    public static Activity v(Context context) {
        if (context instanceof Activity) {
            return (Activity) context;
        }
        if (context instanceof ContextThemeWrapper) {
            return v(((ContextThemeWrapper) context).getBaseContext());
        }
        return null;
    }

    @Override
    public final void dismiss() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ce.dismiss():void");
    }

    @Override
    public final boolean isShowing() {
        if (w().indexOfChild(this.v1) != -1 && !this.A1) {
            return true;
        }
        return false;
    }

    @Override
    public final void setOnDismissListener(DialogInterface.OnDismissListener onDismissListener) {
        this.z1 = onDismissListener;
    }

    @Override
    public final void setOnShowListener(DialogInterface.OnShowListener onShowListener) {
        this.y1 = onShowListener;
    }

    @Override
    public final void show() {
        TypedValue typedValue = new TypedValue();
        getContext().getTheme().resolveAttribute(16842926, typedValue, true);
        TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(typedValue.resourceId, D1);
        this.t1 = obtainStyledAttributes.getResourceId(0, -1);
        this.u1 = obtainStyledAttributes.getResourceId(1, -1);
        obtainStyledAttributes.recycle();
        this.k0 = true;
        ViewGroup i = i(false);
        this.w1 = i;
        i.setClickable(true);
        WindowManager.LayoutParams attributes = getWindow().getAttributes();
        FrameLayout frameLayout = new FrameLayout(getContext());
        frameLayout.setOnClickListener(new k1(this, (byte) 7));
        View view = new View(getContext());
        this.x1 = view;
        view.setBackgroundColor(svb.r1(attributes.dimAmount, -16777216));
        frameLayout.addView(this.x1, new FrameLayout.LayoutParams(-1, -1));
        FrameLayout frameLayout2 = new FrameLayout(getContext());
        frameLayout2.addView(this.w1, new FrameLayout.LayoutParams(-1, -2, 17));
        frameLayout.addView(frameLayout2, new FrameLayout.LayoutParams(attributes.width, -2, 17));
        this.v1 = frameLayout;
        w().addView(this.v1);
        FrameLayout frameLayout3 = this.v1;
        WeakHashMap weakHashMap = gpc.a;
        woc.c(frameLayout3);
        yoc.i(this.v1, new yd(frameLayout2, (byte) 0));
        this.v1.setVisibility(4);
        long j = this.B1;
        int i2 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        c1 c1Var = this.C1;
        if (i2 == 0) {
            c1Var.run();
        } else {
            ul.f3(c1Var, j);
        }
    }

    @Override
    public final void t(long j) {
        if (isShowing()) {
            return;
        }
        this.B1 = (int) j;
        show();
    }

    public final ViewGroup w() {
        return (ViewGroup) v(getContext()).getWindow().getDecorView();
    }
}
