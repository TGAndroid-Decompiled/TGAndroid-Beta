package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.Property;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.io.File;
import org.telegram.messenger.ApplicationLoaderImpl;
import org.telegram.messenger.a;
public final class ldc extends my0 {
    public final Drawable l1;
    public final kdc m1;
    public AnimatorSet n1;
    public final View o1;
    public final LinearLayout p1;
    public int q1;
    public final int[] r1;

    public ldc(Context context, mi0 mi0Var) {
        super(context, false);
        this.r1 = new int[2];
        setCanceledOnTouchOutside(false);
        this.v0 = false;
        this.w0 = false;
        Drawable e = b10.e(context, 2131232745);
        this.l1 = e;
        e.setColorFilter(new PorterDuffColorFilter(brb.w0(null, brb.h5, false), PorterDuff.Mode.MULTIPLY));
        ebb ebbVar = new ebb((byte) 7, context, this);
        ebbVar.setWillNotDraw(false);
        this.b = ebbVar;
        kdc kdcVar = new kdc(this, context);
        this.m1 = kdcVar;
        kdcVar.setFillViewport(true);
        kdcVar.setWillNotDraw(false);
        kdcVar.setClipToPadding(false);
        kdcVar.setVerticalScrollBarEnabled(false);
        ebbVar.addView(kdcVar, dve.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 130.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        this.p1 = linearLayout;
        linearLayout.setOrientation(1);
        kdcVar.addView(linearLayout, dve.x(-1, -2, 51));
        TextView textView = new TextView(context);
        um8.v(textView, 1, 20.0f);
        int i = brb.j5;
        textView.setTextColor(brb.w0(null, i, false));
        textView.setSingleLine(true);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setText(nd6.M0(2131754190, null));
        linearLayout.addView(textView, dve.t(-2, -2, 49, 23, 16, 23, 0));
        TextView textView2 = new TextView(getContext());
        textView2.setTextColor(brb.w0(null, brb.r5, false));
        textView2.setTextSize(1, 14.0f);
        textView2.setMovementMethod(new dm((byte) 0));
        int i2 = brb.k5;
        textView2.setLinkTextColor(brb.w0(null, i2, false));
        textView2.setText(nd6.a0(null, null, 2131754203, mi0Var.b, Integer.valueOf(mi0Var.a)));
        textView2.setGravity(49);
        linearLayout.addView(textView2, dve.t(-2, -2, 49, 23, 0, 23, 5));
        String str = mi0Var.c;
        if (!TextUtils.isEmpty(str)) {
            TextView textView3 = new TextView(getContext());
            textView3.setTextColor(brb.w0(null, i, false));
            textView3.setTextSize(1, 14.0f);
            textView3.setMovementMethod(new dm((byte) 0));
            textView3.setLinkTextColor(brb.w0(null, i2, false));
            textView3.setText(uw3.m(str, textView3.getPaint().getFontMetricsInt(), false, null, 0));
            op7.i(textView3);
            textView3.setGravity(51);
            linearLayout.addView(textView3, dve.t(-2, -2, 51, 23, 15, 23, 0));
        }
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, hm.e1(), 83);
        layoutParams.bottomMargin = hm.L(130.0f);
        View view = new View(context);
        this.o1 = view;
        view.setBackgroundColor(brb.w0(null, brb.V5, false));
        view.setAlpha(0.0f);
        view.setTag(1);
        ebbVar.addView(view, layoutParams);
        c61 c61Var = new c61(null, context, true);
        File g = a.a.g();
        if (g != null) {
            c61Var.i(nd6.a0(null, null, 2131754186, new Object[0]), false, true);
            c61Var.setOnClickListener(new jmb(this, g, (byte) 8));
        } else {
            c61Var.i(nd6.a0(null, null, 2131754188, new Object[0]), false, true);
            c61Var.setOnClickListener(new View.OnClickListener(this) {
                public final ldc b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view2) {
                    byte b = r2;
                    ldc ldcVar = this.b;
                    switch (b) {
                        case 0:
                            ((ApplicationLoaderImpl) a.a).getClass();
                            pi0.e().b(false);
                            ldcVar.dismiss();
                            return;
                        default:
                            ldcVar.dismiss();
                            return;
                    }
                }
            });
        }
        ebbVar.addView(c61Var, dve.d(-1, 48.0f, 87, 20.0f, 0.0f, 20.0f, 60.0f));
        c61 c61Var2 = new c61(null, context, false);
        c61Var2.i(nd6.M0(2131754185, null), false, true);
        c61Var2.setOnClickListener(new View.OnClickListener(this) {
            public final ldc b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                ldc ldcVar = this.b;
                switch (b) {
                    case 0:
                        ((ApplicationLoaderImpl) a.a).getClass();
                        pi0.e().b(false);
                        ldcVar.dismiss();
                        return;
                    default:
                        ldcVar.dismiss();
                        return;
                }
            }
        });
        ebbVar.addView(c61Var2, dve.d(-1, 48.0f, 87, 20.0f, 4.0f, 20.0f, 8.0f));
    }

    @Override
    public final boolean D() {
        return false;
    }

    public final void E0(boolean z) {
        Integer num;
        float f;
        View view = this.o1;
        Object tag = view.getTag();
        if (z) {
            if (tag != null) {
                num = null;
            } else {
                return;
            }
        } else if (tag == null) {
            num = 1;
        } else {
            return;
        }
        view.setTag(num);
        if (z) {
            view.setVisibility(0);
        }
        AnimatorSet animatorSet = this.n1;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.n1 = animatorSet2;
        Property property = View.ALPHA;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        animatorSet2.playTogether(ObjectAnimator.ofFloat(view, property, f));
        this.n1.setDuration(150L);
        this.n1.addListener(new b4a((byte) 13, this, z));
        this.n1.start();
    }

    public final void F0() {
        LinearLayout linearLayout = this.p1;
        View childAt = linearLayout.getChildAt(0);
        int[] iArr = this.r1;
        childAt.getLocationInWindow(iArr);
        int max = Math.max(iArr[1] - hm.L(24.0f), 0);
        if (linearLayout.getMeasuredHeight() + iArr[1] <= this.b.getTranslationY() + (this.c.getMeasuredHeight() - hm.L(113.0f))) {
            E0(false);
        } else {
            E0(true);
        }
        if (this.q1 != max) {
            this.q1 = max;
            this.m1.invalidate();
        }
    }
}
