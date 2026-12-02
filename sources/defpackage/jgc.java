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
public final class jgc extends ky0 {
    public final Drawable h1;
    public final igc i1;
    public AnimatorSet j1;
    public final View k1;
    public final LinearLayout l1;
    public int m1;
    public final int[] n1;

    public jgc(Context context, ji0 ji0Var) {
        super(context, false);
        this.n1 = new int[2];
        setCanceledOnTouchOutside(false);
        this.t0 = false;
        this.u0 = false;
        Drawable e = z00.e(context, 2131232748);
        this.h1 = e;
        e.setColorFilter(new PorterDuffColorFilter(xtb.w0(null, xtb.h5, false), PorterDuff.Mode.MULTIPLY));
        beb bebVar = new beb((byte) 7, context, this);
        bebVar.setWillNotDraw(false);
        this.b = bebVar;
        igc igcVar = new igc(this, context);
        this.i1 = igcVar;
        igcVar.setFillViewport(true);
        igcVar.setWillNotDraw(false);
        igcVar.setClipToPadding(false);
        igcVar.setVerticalScrollBarEnabled(false);
        bebVar.addView(igcVar, tye.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 130.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        this.l1 = linearLayout;
        linearLayout.setOrientation(1);
        igcVar.addView(linearLayout, tye.x(-1, -2, 51));
        TextView textView = new TextView(context);
        op8.v(textView, 1, 20.0f);
        int i = xtb.j5;
        textView.setTextColor(xtb.w0(null, i, false));
        textView.setSingleLine(true);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setText(pf6.M0(2131754214, null));
        linearLayout.addView(textView, tye.t(-2, -2, 49, 23, 16, 23, 0));
        TextView textView2 = new TextView(getContext());
        textView2.setTextColor(xtb.w0(null, xtb.r5, false));
        textView2.setTextSize(1, 14.0f);
        textView2.setMovementMethod(new kl((byte) 0));
        int i2 = xtb.k5;
        textView2.setLinkTextColor(xtb.w0(null, i2, false));
        textView2.setText(pf6.a0(null, null, 2131754227, ji0Var.b, Integer.valueOf(ji0Var.a)));
        textView2.setGravity(49);
        linearLayout.addView(textView2, tye.t(-2, -2, 49, 23, 0, 23, 5));
        String str = ji0Var.c;
        if (!TextUtils.isEmpty(str)) {
            TextView textView3 = new TextView(getContext());
            textView3.setTextColor(xtb.w0(null, i, false));
            textView3.setTextSize(1, 14.0f);
            textView3.setMovementMethod(new kl((byte) 0));
            textView3.setLinkTextColor(xtb.w0(null, i2, false));
            textView3.setText(sx3.m(str, textView3.getPaint().getFontMetricsInt(), false, null, 0));
            es7.i(textView3);
            textView3.setGravity(51);
            linearLayout.addView(textView3, tye.t(-2, -2, 51, 23, 15, 23, 0));
        }
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, ol.f1(), 83);
        layoutParams.bottomMargin = ol.M(130.0f);
        View view = new View(context);
        this.k1 = view;
        view.setBackgroundColor(xtb.w0(null, xtb.V5, false));
        view.setAlpha(0.0f);
        view.setTag(1);
        bebVar.addView(view, layoutParams);
        a61 a61Var = new a61(null, context, true);
        File g = a.a.g();
        if (g != null) {
            a61Var.i(pf6.a0(null, null, 2131754210, new Object[0]), false, true);
            a61Var.setOnClickListener(new aob(this, g, (byte) 10));
        } else {
            a61Var.i(pf6.a0(null, null, 2131754212, new Object[0]), false, true);
            a61Var.setOnClickListener(new View.OnClickListener(this) {
                public final jgc b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view2) {
                    byte b = r2;
                    jgc jgcVar = this.b;
                    switch (b) {
                        case 0:
                            ((ApplicationLoaderImpl) a.a).getClass();
                            mi0.e().b(false);
                            jgcVar.dismiss();
                            return;
                        default:
                            jgcVar.dismiss();
                            return;
                    }
                }
            });
        }
        bebVar.addView(a61Var, tye.d(-1, 48.0f, 87, 20.0f, 0.0f, 20.0f, 60.0f));
        a61 a61Var2 = new a61(null, context, false);
        a61Var2.i(pf6.M0(2131754209, null), false, true);
        a61Var2.setOnClickListener(new View.OnClickListener(this) {
            public final jgc b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                jgc jgcVar = this.b;
                switch (b) {
                    case 0:
                        ((ApplicationLoaderImpl) a.a).getClass();
                        mi0.e().b(false);
                        jgcVar.dismiss();
                        return;
                    default:
                        jgcVar.dismiss();
                        return;
                }
            }
        });
        bebVar.addView(a61Var2, tye.d(-1, 48.0f, 87, 20.0f, 4.0f, 20.0f, 8.0f));
    }

    public final void y0(boolean z) {
        Integer num;
        float f;
        View view = this.k1;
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
        AnimatorSet animatorSet = this.j1;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.j1 = animatorSet2;
        Property property = View.ALPHA;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        animatorSet2.playTogether(ObjectAnimator.ofFloat(view, property, f));
        this.j1.setDuration(150L);
        this.j1.addListener(new t6a((byte) 13, this, z));
        this.j1.start();
    }

    @Override
    public final boolean z() {
        return false;
    }

    public final void z0() {
        LinearLayout linearLayout = this.l1;
        View childAt = linearLayout.getChildAt(0);
        int[] iArr = this.n1;
        childAt.getLocationInWindow(iArr);
        int max = Math.max(iArr[1] - ol.M(24.0f), 0);
        if (linearLayout.getMeasuredHeight() + iArr[1] <= this.b.getTranslationY() + (this.c.getMeasuredHeight() - ol.M(113.0f))) {
            y0(false);
        } else {
            y0(true);
        }
        if (this.m1 != max) {
            this.m1 = max;
            this.i1.invalidate();
        }
    }
}
