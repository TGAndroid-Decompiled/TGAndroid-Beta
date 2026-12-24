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
public final class tvc extends i01 {
    public final Drawable k1;
    public final svc l1;
    public AnimatorSet m1;
    public final View n1;
    public final LinearLayout o1;
    public int p1;
    public final int[] q1;

    public tvc(Context context, hk0 hk0Var) {
        super(context, false);
        this.q1 = new int[2];
        setCanceledOnTouchOutside(false);
        this.w0 = false;
        this.x0 = false;
        Drawable e = y50.e(context, 2131232760);
        this.k1 = e;
        e.setColorFilter(new PorterDuffColorFilter(l8c.v0(null, l8c.b5, false), PorterDuff.Mode.MULTIPLY));
        gsb gsbVar = new gsb((byte) 7, context, this);
        gsbVar.setWillNotDraw(false);
        this.b = gsbVar;
        svc svcVar = new svc(this, context);
        this.l1 = svcVar;
        svcVar.setFillViewport(true);
        svcVar.setWillNotDraw(false);
        svcVar.setClipToPadding(false);
        svcVar.setVerticalScrollBarEnabled(false);
        gsbVar.addView(svcVar, mgf.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 130.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        this.o1 = linearLayout;
        linearLayout.setOrientation(1);
        svcVar.addView(linearLayout, mgf.x(-1, -2, 51));
        TextView textView = new TextView(context);
        j19.w(textView, 1, 20.0f);
        int i = l8c.d5;
        textView.setTextColor(l8c.v0(null, i, false));
        textView.setSingleLine(true);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setText(xo6.M0(2131754182, null));
        linearLayout.addView(textView, mgf.t(-2, -2, 49, 23, 16, 23, 0));
        TextView textView2 = new TextView(getContext());
        textView2.setTextColor(l8c.v0(null, l8c.l5, false));
        textView2.setTextSize(1, 14.0f);
        textView2.setMovementMethod(new ym((byte) 0));
        int i2 = l8c.e5;
        textView2.setLinkTextColor(l8c.v0(null, i2, false));
        textView2.setText(xo6.a0(null, null, 2131754195, hk0Var.b, Integer.valueOf(hk0Var.a)));
        textView2.setGravity(49);
        linearLayout.addView(textView2, mgf.t(-2, -2, 49, 23, 0, 23, 5));
        String str = hk0Var.c;
        if (!TextUtils.isEmpty(str)) {
            TextView textView3 = new TextView(getContext());
            textView3.setTextColor(l8c.v0(null, i, false));
            textView3.setTextSize(1, 14.0f);
            textView3.setMovementMethod(new ym((byte) 0));
            textView3.setLinkTextColor(l8c.v0(null, i2, false));
            textView3.setText(u24.m(str, textView3.getPaint().getFontMetricsInt(), false, null, 0));
            j38.i(textView3);
            textView3.setGravity(51);
            linearLayout.addView(textView3, mgf.t(-2, -2, 51, 23, 15, 23, 0));
        }
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, cn.i1(), 83);
        layoutParams.bottomMargin = cn.M(130.0f);
        View view = new View(context);
        this.n1 = view;
        view.setBackgroundColor(l8c.v0(null, l8c.P5, false));
        view.setAlpha(0.0f);
        view.setTag(1);
        gsbVar.addView(view, layoutParams);
        f81 f81Var = new f81(null, context, true);
        File g = a.a.g();
        if (g != null) {
            f81Var.i(xo6.a0(null, null, 2131754178, new Object[0]), false, true);
            f81Var.setOnClickListener(new o2c(this, g, (byte) 11));
        } else {
            f81Var.i(xo6.a0(null, null, 2131754180, new Object[0]), false, true);
            f81Var.setOnClickListener(new View.OnClickListener(this) {
                public final tvc b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view2) {
                    byte b = r2;
                    tvc tvcVar = this.b;
                    switch (b) {
                        case 0:
                            ((ApplicationLoaderImpl) a.a).getClass();
                            kk0.e().b(false);
                            tvcVar.dismiss();
                            return;
                        default:
                            tvcVar.dismiss();
                            return;
                    }
                }
            });
        }
        gsbVar.addView(f81Var, mgf.d(-1, 48.0f, 87, 20.0f, 0.0f, 20.0f, 60.0f));
        f81 f81Var2 = new f81(null, context, false);
        f81Var2.i(xo6.M0(2131754177, null), false, true);
        f81Var2.setOnClickListener(new View.OnClickListener(this) {
            public final tvc b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                tvc tvcVar = this.b;
                switch (b) {
                    case 0:
                        ((ApplicationLoaderImpl) a.a).getClass();
                        kk0.e().b(false);
                        tvcVar.dismiss();
                        return;
                    default:
                        tvcVar.dismiss();
                        return;
                }
            }
        });
        gsbVar.addView(f81Var2, mgf.d(-1, 48.0f, 87, 20.0f, 4.0f, 20.0f, 8.0f));
    }

    @Override
    public final boolean A() {
        return false;
    }

    public final void A0() {
        LinearLayout linearLayout = this.o1;
        View childAt = linearLayout.getChildAt(0);
        int[] iArr = this.q1;
        childAt.getLocationInWindow(iArr);
        int max = Math.max(iArr[1] - cn.M(24.0f), 0);
        if (linearLayout.getMeasuredHeight() + iArr[1] <= this.b.getTranslationY() + (this.c.getMeasuredHeight() - cn.M(113.0f))) {
            z0(false);
        } else {
            z0(true);
        }
        if (this.p1 != max) {
            this.p1 = max;
            this.l1.invalidate();
        }
    }

    public final void z0(boolean z) {
        Integer num;
        float f;
        View view = this.n1;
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
        AnimatorSet animatorSet = this.m1;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.m1 = animatorSet2;
        Property property = View.ALPHA;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        animatorSet2.playTogether(ObjectAnimator.ofFloat(view, property, f));
        this.m1.setDuration(150L);
        this.m1.addListener(new kua((byte) 11, this, z));
        this.m1.start();
    }
}
