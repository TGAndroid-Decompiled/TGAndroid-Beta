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
public final class uzf extends FrameLayout {
    public final TextView a;
    public final TextView b;
    public final FrameLayout c;
    public final FrameLayout d;
    public final FrameLayout e;
    public av2 f;
    public boolean h;
    public boolean n;
    public ValueAnimator r;

    public uzf(Context context, String str) {
        super(context);
        float f;
        char c;
        ActivityManager activityManager;
        addView(new lzf(context, str), g2i.e(-1, -1, 17));
        FrameLayout frameLayout = new FrameLayout(context);
        this.c = frameLayout;
        frameLayout.setBackground(ave.Z(pm.M(20.0f), -1));
        frameLayout.setCameraDistance(pm.M(8000.0f));
        addView(frameLayout, g2i.d(212, 244.0f, 49, 0.0f, 22.0f, 0.0f, 0.0f));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.d = frameLayout2;
        frameLayout.addView(frameLayout2, g2i.c(-1.0f, -1));
        FrameLayout frameLayout3 = new FrameLayout(context);
        frameLayout2.addView(frameLayout3, g2i.d(164, 164.0f, 49, 0.0f, 24.0f, 0.0f, 0.0f));
        q39 c2 = r39.c("ton://transfer/".concat(str), 768, x54.H, 1.0f, new ColorDrawable(0));
        frameLayout3.addView(new bd(context, c2), g2i.c(-1.0f, -1));
        if (c2 == null) {
            f = 0.0f;
        } else {
            f = c2.k / c2.b;
        }
        if (f > 0.0f) {
            if (oia.o() != 0 && !a3i.f() && (activityManager = (ActivityManager) context.getSystemService("activity")) != null && activityManager.getDeviceConfigurationInfo().reqGlEsVersion >= 196608) {
                int round = Math.round(f * 164.0f * 1.35f);
                frameLayout3.addView(new l2g(context), g2i.e(round, round, 17));
            } else {
                ImageView imageView = new ImageView(context);
                imageView.setScaleType(ImageView.ScaleType.FIT_XY);
                imageView.setImageResource(2131231971);
                int round2 = Math.round(f * 164.0f);
                frameLayout3.addView(imageView, g2i.e(round2, round2, 17));
            }
        }
        TextView textView = new TextView(context);
        this.a = textView;
        textView.setText(rf6.M0(2131742558, null));
        textView.setTextColor(-15556886);
        textView.setTextSize(1, 14.0f);
        textView.setGravity(17);
        textView.setCompoundDrawablePadding(pm.M(4.0f));
        textView.setTypeface(pm.r1("fonts/rmedium.ttf"));
        textView.setPadding(pm.M(10.0f), 0, pm.M(12.0f), 0);
        int M = pm.M(18.0f);
        textView.setBackground(ave.h0(M, M, M, M, -984578, -1903620, -1903620));
        Drawable e = c50.e(context, 2131232854);
        e.setColorFilter(new PorterDuffColorFilter(-15556886, PorterDuff.Mode.SRC_IN));
        e.setBounds(0, 0, pm.M(14.0f), pm.M(14.0f));
        textView.setCompoundDrawables(e, null, null, null);
        u8i.a(textView);
        frameLayout2.addView(textView, g2i.d(-2, 28.0f, 49, 0.0f, 202.0f, 0.0f, 0.0f));
        FrameLayout frameLayout4 = new FrameLayout(context);
        this.e = frameLayout4;
        frameLayout4.setVisibility(4);
        frameLayout4.setRotationY(180.0f);
        frameLayout.addView(frameLayout4, g2i.c(-1.0f, -1));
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
        textView2.setTypeface(wzf.z0(context));
        textView2.setGravity(17);
        textView2.setIncludeFontPadding(false);
        textView2.setMaxLines(4);
        textView2.setLineSpacing(0.0f, 1.0f);
        TextView m = qp8.m(this.e, textView2, g2i.d(-1, 112.0f, 55, 8.0f, 32.0f, 8.0f, 0.0f), context);
        m.setText(rf6.M0(2131742607, null));
        m.setTextColor(-15556886);
        m.setTextSize(1, 14.0f);
        m.setTypeface(pm.r1("fonts/rmedium.ttf"));
        m.setGravity(17);
        m.setCompoundDrawablePadding(pm.M(3.0f));
        Drawable mutate = context.getResources().getDrawable(2131232413).mutate();
        mutate.setColorFilter(new PorterDuffColorFilter(-15556886, PorterDuff.Mode.SRC_IN));
        mutate.setBounds(0, 0, pm.M(16.0f), pm.M(16.0f));
        m.setCompoundDrawables(mutate, null, null, null);
        TextView m2 = qp8.m(this.e, m, g2i.d(-2, 28.0f, 49, 0.0f, 149.0f, 0.0f, 0.0f), context);
        this.b = m2;
        m2.setText(rf6.M0(2131742398, null));
        m2.setTextColor(-15556886);
        m2.setTextSize(1, 14.0f);
        m2.setTypeface(pm.r1("fonts/rmedium.ttf"));
        m2.setGravity(17);
        m2.setPadding(pm.M(12.0f), 0, pm.M(12.0f), 0);
        int M2 = pm.M(18.0f);
        m2.setBackground(ave.h0(M2, M2, M2, M2, -984578, -1903620, -1903620));
        u8i.a(m2);
        this.e.addView(m2, g2i.d(-2, 28.0f, 49, 0.0f, 202.0f, 0.0f, 0.0f));
        View.OnClickListener onClickListener = new View.OnClickListener(this) {
            public final uzf b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                uzf uzfVar = this.b;
                switch (b) {
                    case 0:
                        if (!uzfVar.h && !uzfVar.n) {
                            av2 av2Var = uzfVar.f;
                            if (av2Var != null) {
                                av2Var.run();
                            }
                            uzfVar.a(true);
                            return;
                        }
                        return;
                    default:
                        uzfVar.a(false);
                        return;
                }
            }
        };
        frameLayout3.setOnClickListener(onClickListener);
        this.a.setOnClickListener(onClickListener);
        m2.setOnClickListener(new View.OnClickListener(this) {
            public final uzf b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                uzf uzfVar = this.b;
                switch (b) {
                    case 0:
                        if (!uzfVar.h && !uzfVar.n) {
                            av2 av2Var = uzfVar.f;
                            if (av2Var != null) {
                                av2Var.run();
                            }
                            uzfVar.a(true);
                            return;
                        }
                        return;
                    default:
                        uzfVar.a(false);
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
            this.r.setInterpolator(t43.h);
            this.r.addUpdateListener(new fbb(this, (byte) 27));
            this.r.addListener(new jsf(this, (byte) 10));
            this.r.start();
        }
    }
}
