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
public final class urf extends FrameLayout {
    public final TextView a;
    public final TextView b;
    public final FrameLayout c;
    public final FrameLayout d;
    public final FrameLayout e;
    public ow2 f;
    public boolean h;
    public boolean n;
    public ValueAnimator r;

    public urf(Context context, String str) {
        super(context);
        float f;
        char c;
        ActivityManager activityManager;
        addView(new lrf(context, str), euh.e(-1, -1, 17));
        FrameLayout frameLayout = new FrameLayout(context);
        this.c = frameLayout;
        frameLayout.setBackground(yle.Z(nm.M(20.0f), -1));
        frameLayout.setCameraDistance(nm.M(8000.0f));
        addView(frameLayout, euh.d(212, 244.0f, 49, 0.0f, 22.0f, 0.0f, 0.0f));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.d = frameLayout2;
        frameLayout.addView(frameLayout2, euh.c(-1.0f, -1));
        FrameLayout frameLayout3 = new FrameLayout(context);
        frameLayout2.addView(frameLayout3, euh.d(164, 164.0f, 49, 0.0f, 24.0f, 0.0f, 0.0f));
        z89 c2 = a99.c("ton://transfer/".concat(str), 768, y74.H, 1.0f, new ColorDrawable(0));
        frameLayout3.addView(new zc(context, c2), euh.c(-1.0f, -1));
        if (c2 == null) {
            f = 0.0f;
        } else {
            f = c2.k / c2.b;
        }
        if (f > 0.0f) {
            if (apa.o() != 0 && !tuh.f() && (activityManager = (ActivityManager) context.getSystemService("activity")) != null && activityManager.getDeviceConfigurationInfo().reqGlEsVersion >= 196608) {
                int round = Math.round(f * 164.0f * 1.35f);
                frameLayout3.addView(new nuf(context), euh.e(round, round, 17));
            } else {
                ImageView imageView = new ImageView(context);
                imageView.setScaleType(ImageView.ScaleType.FIT_XY);
                imageView.setImageResource(2131231971);
                int round2 = Math.round(f * 164.0f);
                frameLayout3.addView(imageView, euh.e(round2, round2, 17));
            }
        }
        TextView textView = new TextView(context);
        this.a = textView;
        textView.setText(fj6.M0(2131742560, null));
        textView.setTextColor(-15556886);
        textView.setTextSize(1, 14.0f);
        textView.setGravity(17);
        textView.setCompoundDrawablePadding(nm.M(4.0f));
        textView.setTypeface(nm.r1("fonts/rmedium.ttf"));
        textView.setPadding(nm.M(10.0f), 0, nm.M(12.0f), 0);
        int M = nm.M(18.0f);
        textView.setBackground(yle.h0(M, M, M, M, -984578, -1903620, -1903620));
        Drawable e = h50.e(context, 2131232854);
        e.setColorFilter(new PorterDuffColorFilter(-15556886, PorterDuff.Mode.SRC_IN));
        e.setBounds(0, 0, nm.M(14.0f), nm.M(14.0f));
        textView.setCompoundDrawables(e, null, null, null);
        u0i.a(textView);
        frameLayout2.addView(textView, euh.d(-2, 28.0f, 49, 0.0f, 202.0f, 0.0f, 0.0f));
        FrameLayout frameLayout4 = new FrameLayout(context);
        this.e = frameLayout4;
        frameLayout4.setVisibility(4);
        frameLayout4.setRotationY(180.0f);
        frameLayout.addView(frameLayout4, euh.c(-1.0f, -1));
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
        textView2.setTypeface(wrf.A0(context));
        textView2.setGravity(17);
        textView2.setIncludeFontPadding(false);
        textView2.setMaxLines(4);
        textView2.setLineSpacing(0.0f, 1.0f);
        TextView m = nu8.m(this.e, textView2, euh.d(-1, 112.0f, 55, 8.0f, 32.0f, 8.0f, 0.0f), context);
        m.setText(fj6.M0(2131742609, null));
        m.setTextColor(-15556886);
        m.setTextSize(1, 14.0f);
        m.setTypeface(nm.r1("fonts/rmedium.ttf"));
        m.setGravity(17);
        m.setCompoundDrawablePadding(nm.M(3.0f));
        Drawable mutate = context.getResources().getDrawable(2131232413).mutate();
        mutate.setColorFilter(new PorterDuffColorFilter(-15556886, PorterDuff.Mode.SRC_IN));
        mutate.setBounds(0, 0, nm.M(16.0f), nm.M(16.0f));
        m.setCompoundDrawables(mutate, null, null, null);
        TextView m2 = nu8.m(this.e, m, euh.d(-2, 28.0f, 49, 0.0f, 149.0f, 0.0f, 0.0f), context);
        this.b = m2;
        m2.setText(fj6.M0(2131742400, null));
        m2.setTextColor(-15556886);
        m2.setTextSize(1, 14.0f);
        m2.setTypeface(nm.r1("fonts/rmedium.ttf"));
        m2.setGravity(17);
        m2.setPadding(nm.M(12.0f), 0, nm.M(12.0f), 0);
        int M2 = nm.M(18.0f);
        m2.setBackground(yle.h0(M2, M2, M2, M2, -984578, -1903620, -1903620));
        u0i.a(m2);
        this.e.addView(m2, euh.d(-2, 28.0f, 49, 0.0f, 202.0f, 0.0f, 0.0f));
        View.OnClickListener onClickListener = new View.OnClickListener(this) {
            public final urf b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                urf urfVar = this.b;
                switch (b) {
                    case 0:
                        if (!urfVar.h && !urfVar.n) {
                            ow2 ow2Var = urfVar.f;
                            if (ow2Var != null) {
                                ow2Var.run();
                            }
                            urfVar.a(true);
                            return;
                        }
                        return;
                    default:
                        urfVar.a(false);
                        return;
                }
            }
        };
        frameLayout3.setOnClickListener(onClickListener);
        this.a.setOnClickListener(onClickListener);
        m2.setOnClickListener(new View.OnClickListener(this) {
            public final urf b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                urf urfVar = this.b;
                switch (b) {
                    case 0:
                        if (!urfVar.h && !urfVar.n) {
                            ow2 ow2Var = urfVar.f;
                            if (ow2Var != null) {
                                ow2Var.run();
                            }
                            urfVar.a(true);
                            return;
                        }
                        return;
                    default:
                        urfVar.a(false);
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
            this.r.setInterpolator(i63.h);
            this.r.addUpdateListener(new jib(this, (byte) 27));
            this.r.addListener(new fkf(this, (byte) 10));
            this.r.start();
        }
    }
}
