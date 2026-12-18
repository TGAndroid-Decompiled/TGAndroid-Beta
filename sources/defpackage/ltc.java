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
public final class ltc extends jz0 {
    public final Drawable k1;
    public final ktc l1;
    public AnimatorSet m1;
    public final View n1;
    public final LinearLayout o1;
    public int p1;
    public final int[] q1;

    public ltc(Context context, hj0 hj0Var) {
        super(context, false);
        this.q1 = new int[2];
        setCanceledOnTouchOutside(false);
        this.w0 = false;
        this.x0 = false;
        Drawable e = y40.e(context, 2131232759);
        this.k1 = e;
        e.setColorFilter(new PorterDuffColorFilter(j6c.v0(null, j6c.b5, false), PorterDuff.Mode.MULTIPLY));
        ylb ylbVar = new ylb((byte) 8, context, this);
        ylbVar.setWillNotDraw(false);
        this.b = ylbVar;
        ktc ktcVar = new ktc(this, context);
        this.l1 = ktcVar;
        ktcVar.setFillViewport(true);
        ktcVar.setWillNotDraw(false);
        ktcVar.setClipToPadding(false);
        ktcVar.setVerticalScrollBarEnabled(false);
        ylbVar.addView(ktcVar, zdf.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 130.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        this.o1 = linearLayout;
        linearLayout.setOrientation(1);
        ktcVar.addView(linearLayout, zdf.x(-1, -2, 51));
        TextView textView = new TextView(context);
        wz8.w(textView, 1, 20.0f);
        int i = j6c.d5;
        textView.setTextColor(j6c.v0(null, i, false));
        textView.setSingleLine(true);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setText(on6.M0(2131754214, null));
        linearLayout.addView(textView, zdf.t(-2, -2, 49, 23, 16, 23, 0));
        TextView textView2 = new TextView(getContext());
        textView2.setTextColor(j6c.v0(null, j6c.l5, false));
        textView2.setTextSize(1, 14.0f);
        textView2.setMovementMethod(new yl((byte) 0));
        int i2 = j6c.e5;
        textView2.setLinkTextColor(j6c.v0(null, i2, false));
        textView2.setText(on6.a0(null, null, 2131754227, hj0Var.b, Integer.valueOf(hj0Var.a)));
        textView2.setGravity(49);
        linearLayout.addView(textView2, zdf.t(-2, -2, 49, 23, 0, 23, 5));
        String str = hj0Var.c;
        if (!TextUtils.isEmpty(str)) {
            TextView textView3 = new TextView(getContext());
            textView3.setTextColor(j6c.v0(null, i, false));
            textView3.setTextSize(1, 14.0f);
            textView3.setMovementMethod(new yl((byte) 0));
            textView3.setLinkTextColor(j6c.v0(null, i2, false));
            textView3.setText(m14.m(str, textView3.getPaint().getFontMetricsInt(), false, null, 0));
            v18.i(textView3);
            textView3.setGravity(51);
            linearLayout.addView(textView3, zdf.t(-2, -2, 51, 23, 15, 23, 0));
        }
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, cm.h1(), 83);
        layoutParams.bottomMargin = cm.M(130.0f);
        View view = new View(context);
        this.n1 = view;
        view.setBackgroundColor(j6c.v0(null, j6c.P5, false));
        view.setAlpha(0.0f);
        view.setTag(1);
        ylbVar.addView(view, layoutParams);
        f71 f71Var = new f71(null, context, true);
        File g = a.a.g();
        if (g != null) {
            f71Var.i(on6.a0(null, null, 2131754210, new Object[0]), false, true);
            f71Var.setOnClickListener(new n0c(this, g, (byte) 11));
        } else {
            f71Var.i(on6.a0(null, null, 2131754212, new Object[0]), false, true);
            f71Var.setOnClickListener(new View.OnClickListener(this) {
                public final ltc b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view2) {
                    byte b = r2;
                    ltc ltcVar = this.b;
                    switch (b) {
                        case 0:
                            ((ApplicationLoaderImpl) a.a).getClass();
                            kj0.e().b(false);
                            ltcVar.dismiss();
                            return;
                        default:
                            ltcVar.dismiss();
                            return;
                    }
                }
            });
        }
        ylbVar.addView(f71Var, zdf.d(-1, 48.0f, 87, 20.0f, 0.0f, 20.0f, 60.0f));
        f71 f71Var2 = new f71(null, context, false);
        f71Var2.i(on6.M0(2131754209, null), false, true);
        f71Var2.setOnClickListener(new View.OnClickListener(this) {
            public final ltc b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                ltc ltcVar = this.b;
                switch (b) {
                    case 0:
                        ((ApplicationLoaderImpl) a.a).getClass();
                        kj0.e().b(false);
                        ltcVar.dismiss();
                        return;
                    default:
                        ltcVar.dismiss();
                        return;
                }
            }
        });
        ylbVar.addView(f71Var2, zdf.d(-1, 48.0f, 87, 20.0f, 4.0f, 20.0f, 8.0f));
    }

    public final void x0(boolean z) {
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
        this.m1.addListener(new tsa((byte) 11, this, z));
        this.m1.start();
    }

    public final void y0() {
        LinearLayout linearLayout = this.o1;
        View childAt = linearLayout.getChildAt(0);
        int[] iArr = this.q1;
        childAt.getLocationInWindow(iArr);
        int max = Math.max(iArr[1] - cm.M(24.0f), 0);
        if (linearLayout.getMeasuredHeight() + iArr[1] <= this.b.getTranslationY() + (this.c.getMeasuredHeight() - cm.M(113.0f))) {
            x0(false);
        } else {
            x0(true);
        }
        if (this.p1 != max) {
            this.p1 = max;
            this.l1.invalidate();
        }
    }

    @Override
    public final boolean z() {
        return false;
    }
}
