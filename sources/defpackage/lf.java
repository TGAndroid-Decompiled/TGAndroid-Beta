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
public final class lf extends ef {
    public static final int[] y1 = {16842932, 16842933};
    public int o1;
    public int p1;
    public FrameLayout q1;
    public View r1;
    public View s1;
    public DialogInterface.OnShowListener t1;
    public DialogInterface.OnDismissListener u1;
    public boolean v1;
    public short w1;
    public final b1 x1;

    public lf(int i, h8c h8cVar, Context context) {
        super(i, h8cVar, context);
        this.v1 = false;
        this.w1 = (short) 0;
        this.x1 = new b1(this, (byte) 13);
    }

    public static Activity t(Context context) {
        if (context instanceof Activity) {
            return (Activity) context;
        }
        if (context instanceof ContextThemeWrapper) {
            return t(((ContextThemeWrapper) context).getBaseContext());
        }
        return null;
    }

    @Override
    public final void dismiss() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lf.dismiss():void");
    }

    @Override
    public final boolean isShowing() {
        if (u().indexOfChild(this.q1) != -1 && !this.v1) {
            return true;
        }
        return false;
    }

    @Override
    public final void r(long j) {
        if (isShowing()) {
            return;
        }
        this.w1 = (int) j;
        show();
    }

    @Override
    public final void setOnDismissListener(DialogInterface.OnDismissListener onDismissListener) {
        this.u1 = onDismissListener;
    }

    @Override
    public final void setOnShowListener(DialogInterface.OnShowListener onShowListener) {
        this.t1 = onShowListener;
    }

    @Override
    public final void show() {
        TypedValue typedValue = new TypedValue();
        getContext().getTheme().resolveAttribute(16842926, typedValue, true);
        TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(typedValue.resourceId, y1);
        this.o1 = obtainStyledAttributes.getResourceId(0, -1);
        this.p1 = obtainStyledAttributes.getResourceId(1, -1);
        obtainStyledAttributes.recycle();
        this.n0 = true;
        View g = g(false);
        this.r1 = g;
        g.setClickable(true);
        WindowManager.LayoutParams attributes = getWindow().getAttributes();
        FrameLayout frameLayout = new FrameLayout(getContext());
        frameLayout.setOnClickListener(new j1(this, (byte) 9));
        View view = new View(getContext());
        this.s1 = view;
        view.setBackgroundColor(l8c.q1(attributes.dimAmount, -16777216));
        frameLayout.addView(this.s1, new FrameLayout.LayoutParams(-1, -1));
        FrameLayout frameLayout2 = new FrameLayout(getContext());
        frameLayout2.addView(this.r1, new FrameLayout.LayoutParams(-1, -2, 17));
        frameLayout.addView(frameLayout2, new FrameLayout.LayoutParams(attributes.width, -2, 17));
        this.q1 = frameLayout;
        u().addView(this.q1);
        FrameLayout frameLayout3 = this.q1;
        WeakHashMap weakHashMap = m4d.a;
        c4d.c(frameLayout3);
        e4d.i(this.q1, new gf(frameLayout2, (byte) 0));
        this.q1.setVisibility(4);
        long j = this.w1;
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        b1 b1Var = this.x1;
        if (i == 0) {
            b1Var.run();
        } else {
            cn.h3(b1Var, j);
        }
    }

    public final ViewGroup u() {
        return (ViewGroup) t(getContext()).getWindow().getDecorView();
    }
}
