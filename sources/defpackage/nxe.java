package defpackage;

import android.animation.ValueAnimator;
import android.app.ActivityManager;
import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
public final class nxe extends FrameLayout {
    public final TextView a;
    public final TextView b;
    public final FrameLayout c;
    public final FrameLayout d;
    public final FrameLayout e;
    public hz2 f;
    public boolean h;
    public boolean n;
    public ValueAnimator r;

    public nxe(Context context, String str) {
        super(context);
        float f;
        char c;
        ActivityManager activityManager;
        addView(new exe(context, str), tzg.e(-1, -1, 17));
        FrameLayout frameLayout = new FrameLayout(context);
        this.c = frameLayout;
        frameLayout.setBackground(ord.Z(an.M(20.0f), -1));
        frameLayout.setCameraDistance(an.M(8000.0f));
        addView(frameLayout, tzg.d(212, 244.0f, 49, 0.0f, 22.0f, 0.0f, 0.0f));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.d = frameLayout2;
        frameLayout.addView(frameLayout2, tzg.c(-1.0f, -1));
        FrameLayout frameLayout3 = new FrameLayout(context);
        frameLayout2.addView(frameLayout3, tzg.d(164, 164.0f, 49, 0.0f, 24.0f, 0.0f, 0.0f));
        fg9 c2 = gg9.c("ton://transfer/".concat(str), 768, nb4.H, 1.0f, new ColorDrawable(0));
        frameLayout3.addView(new dd(context, c2), tzg.c(-1.0f, -1));
        if (c2 == null) {
            f = 0.0f;
        } else {
            f = c2.k / c2.b;
        }
        if (f > 0.0f) {
            if (pxa.o() != 0 && !il6.f() && (activityManager = (ActivityManager) context.getSystemService("activity")) != null && activityManager.getDeviceConfigurationInfo().reqGlEsVersion >= 196608) {
                int round = Math.round(f * 164.0f * 1.35f);
                frameLayout3.addView(new h0f(context), tzg.e(round, round, 17));
            } else {
                ImageView imageView = new ImageView(context);
                imageView.setScaleType(ImageView.ScaleType.FIT_XY);
                imageView.setImageResource(2131231971);
                int round2 = Math.round(f * 164.0f);
                frameLayout3.addView(imageView, tzg.e(round2, round2, 17));
            }
        }
        TextView textView = new TextView(context);
        this.a = textView;
        textView.setText(qo6.M0(2131742595, null));
        textView.setTextColor(-15556886);
        textView.setTextSize(1, 14.0f);
        textView.setGravity(17);
        textView.setCompoundDrawablePadding(an.M(4.0f));
        textView.setTypeface(an.r1("fonts/rmedium.ttf"));
        textView.setPadding(an.M(10.0f), 0, an.M(12.0f), 0);
        int M = an.M(18.0f);
        textView.setBackground(ord.h0(M, M, M, M, -984578, -1903620, -1903620));
        Drawable e = w50.e(context, 2131232854);
        e.setColorFilter(new PorterDuffColorFilter(-15556886, PorterDuff.Mode.SRC_IN));
        e.setBounds(0, 0, an.M(14.0f), an.M(14.0f));
        textView.setCompoundDrawables(e, null, null, null);
        m6h.a(textView);
        frameLayout2.addView(textView, tzg.d(-2, 28.0f, 49, 0.0f, 202.0f, 0.0f, 0.0f));
        FrameLayout frameLayout4 = new FrameLayout(context);
        this.e = frameLayout4;
        frameLayout4.setVisibility(4);
        frameLayout4.setRotationY(180.0f);
        frameLayout.addView(frameLayout4, tzg.c(-1.0f, -1));
        TextView textView2 = new TextView(context);
        String replace = str.replace(" ", "");
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        int i = 0;
        int i2 = 0;
        while (i < replace.length()) {
            if (i2 > 0) {
                if (i2 % 3 == 0) {
                    c = '\n';
                } else {
                    c = ' ';
                }
                spannableStringBuilder.append(c);
            }
            int length = spannableStringBuilder.length();
            int i3 = i + 4;
            spannableStringBuilder.append((CharSequence) replace, i, Math.min(i3, replace.length()));
            if ((i2 & 1) != 0) {
                spannableStringBuilder.setSpan(new ForegroundColorSpan(-7434605), length, spannableStringBuilder.length(), 33);
            }
            i2++;
            i = i3;
        }
        textView2.setText(spannableStringBuilder);
        textView2.setTextColor(-16777216);
        textView2.setTextSize(1, 18.0f);
        textView2.setTypeface(pxe.A0(context));
        textView2.setGravity(17);
        textView2.setIncludeFontPadding(false);
        textView2.setMaxLines(4);
        textView2.setLineSpacing(0.0f, 1.0f);
        TextView m = g19.m(this.e, textView2, tzg.d(-1, 112.0f, 55, 8.0f, 32.0f, 8.0f, 0.0f), context);
        m.setText(qo6.M0(2131742644, null));
        m.setTextColor(-15556886);
        m.setTextSize(1, 14.0f);
        m.setTypeface(an.r1("fonts/rmedium.ttf"));
        m.setGravity(17);
        m.setCompoundDrawablePadding(an.M(3.0f));
        Drawable mutate = context.getResources().getDrawable(2131232413).mutate();
        mutate.setColorFilter(new PorterDuffColorFilter(-15556886, PorterDuff.Mode.SRC_IN));
        mutate.setBounds(0, 0, an.M(16.0f), an.M(16.0f));
        m.setCompoundDrawables(mutate, null, null, null);
        TextView m2 = g19.m(this.e, m, tzg.d(-2, 28.0f, 49, 0.0f, 149.0f, 0.0f, 0.0f), context);
        this.b = m2;
        m2.setText(qo6.M0(2131742435, null));
        m2.setTextColor(-15556886);
        m2.setTextSize(1, 14.0f);
        m2.setTypeface(an.r1("fonts/rmedium.ttf"));
        m2.setGravity(17);
        m2.setPadding(an.M(12.0f), 0, an.M(12.0f), 0);
        int M2 = an.M(18.0f);
        m2.setBackground(ord.h0(M2, M2, M2, M2, -984578, -1903620, -1903620));
        m6h.a(m2);
        this.e.addView(m2, tzg.d(-2, 28.0f, 49, 0.0f, 202.0f, 0.0f, 0.0f));
        View.OnClickListener onClickListener = new View.OnClickListener(this) {
            public final nxe b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                nxe nxeVar = this.b;
                switch (b) {
                    case 0:
                        if (!nxeVar.h && !nxeVar.n) {
                            hz2 hz2Var = nxeVar.f;
                            if (hz2Var != null) {
                                hz2Var.run();
                            }
                            nxeVar.a(true);
                            return;
                        }
                        return;
                    default:
                        nxeVar.a(false);
                        return;
                }
            }
        };
        frameLayout3.setOnClickListener(onClickListener);
        this.a.setOnClickListener(onClickListener);
        m2.setOnClickListener(new View.OnClickListener(this) {
            public final nxe b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                nxe nxeVar = this.b;
                switch (b) {
                    case 0:
                        if (!nxeVar.h && !nxeVar.n) {
                            hz2 hz2Var = nxeVar.f;
                            if (hz2Var != null) {
                                hz2Var.run();
                            }
                            nxeVar.a(true);
                            return;
                        }
                        return;
                    default:
                        nxeVar.a(false);
                        return;
                }
            }
        });
    }

    public final void a(boolean z) {
        float f;
        if (this.h != z && !this.n) {
            this.n = true;
            this.h = z;
            FrameLayout frameLayout = this.c;
            frameLayout.setLayerType(2, null);
            float rotationY = frameLayout.getRotationY();
            if (z) {
                f = 180.0f;
            } else {
                f = 0.0f;
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(rotationY, f);
            this.r = ofFloat;
            ofFloat.setDuration(420L);
            this.r.setInterpolator(d93.h);
            this.r.addUpdateListener(new yrb(this, (byte) 27));
            this.r.addListener(new dqe(this, (byte) 8));
            this.r.start();
        }
    }
}
