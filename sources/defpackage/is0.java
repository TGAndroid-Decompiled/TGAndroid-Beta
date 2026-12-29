package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.text.SpannableStringBuilder;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.tgnet.tl.TL_keyboard;
public final class is0 extends FrameLayout {
    public final qza a;
    public final ImageView b;
    public final TL_keyboard.KeyboardButton c;
    public boolean d;
    public boolean e;
    public boolean f;
    public boolean h;
    public final ks0 n;

    public is0(ks0 ks0Var, Context context, TL_keyboard.KeyboardButton keyboardButton) {
        super(context);
        this.n = ks0Var;
        this.c = keyboardButton;
        qza qzaVar = new qza(context);
        this.a = qzaVar;
        qzaVar.r = false;
        qzaVar.setTextSize(1, 14.0f);
        qzaVar.setTypeface(nm.o());
        ex7.i(qzaVar);
        addView(qzaVar, euh.e(-2, -2, 17));
        ex7.i(qzaVar);
        setTag(keyboardButton);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        cdc cdcVar = keyboardButton.style;
        if (cdcVar != null && cdcVar.icon != 0) {
            spannableStringBuilder.append((CharSequence) "* ");
            spannableStringBuilder.setSpan(new nn(keyboardButton.style.icon, qzaVar.getPaint().getFontMetricsInt()), 0, 1, 33);
        }
        spannableStringBuilder.append(oz3.m(keyboardButton.text, qzaVar.getPaint().getFontMetricsInt(), false, null, 0));
        ImageView imageView = new ImageView(getContext());
        this.b = imageView;
        ane.s(imageView, yle.Jf, ks0Var.a, PorterDuff.Mode.SRC_ATOP);
        if (hmd.b(keyboardButton)) {
            imageView.setImageResource(2131230903);
            imageView.setVisibility(0);
        } else {
            imageView.setVisibility(8);
        }
        addView(imageView, euh.d(12, 12.0f, 53, 0.0f, 8.0f, 8.0f, 0.0f));
        qzaVar.setText(spannableStringBuilder);
    }

    public final void a() {
        int i;
        int i2;
        boolean z;
        int i3;
        boolean z2;
        int i4;
        int i5;
        int i6;
        int q1;
        int l;
        int M = nm.M(21.0f);
        int M2 = nm.M(11.0f);
        int i7 = yle.Kf;
        ule uleVar = this.n.a;
        int u0 = yle.u0(i7, uleVar);
        int u02 = yle.u0(yle.Lf, uleVar);
        int u03 = yle.u0(yle.Jf, uleVar);
        cdc cdcVar = this.c.style;
        if (cdcVar != null) {
            if (cdcVar.bg_primary) {
                q1 = yle.q1(0.8f, yle.u0(yle.Ml, uleVar));
                l = so2.l(yle.u0(yle.c6, uleVar), q1);
            } else if (cdcVar.bg_danger) {
                q1 = yle.q1(0.8f, yle.u0(yle.Nl, uleVar));
                l = so2.l(yle.u0(yle.c6, uleVar), q1);
            } else if (cdcVar.bg_success) {
                q1 = yle.q1(0.8f, yle.u0(yle.Ol, uleVar));
                l = so2.l(yle.u0(yle.c6, uleVar), q1);
            }
            i = q1;
            i2 = l;
            u03 = -1;
            this.b.setColorFilter(u03);
            this.a.setTextColor(u03);
            z = this.d;
            if (!z && this.e) {
                i3 = M;
            } else {
                i3 = M2;
            }
            z2 = this.f;
            if (!z2 && this.e) {
                i4 = M;
            } else {
                i4 = M2;
            }
            if (!z2 && this.h) {
                i5 = M;
            } else {
                i5 = M2;
            }
            if (!z && this.h) {
                i6 = M;
            } else {
                i6 = M2;
            }
            setBackground(yle.h0(i3, i4, i5, i6, i, i2, i2));
        }
        i = u0;
        i2 = u02;
        this.b.setColorFilter(u03);
        this.a.setTextColor(u03);
        z = this.d;
        if (!z) {
        }
        i3 = M2;
        z2 = this.f;
        if (!z2) {
        }
        i4 = M2;
        if (!z2) {
        }
        i5 = M2;
        if (!z) {
        }
        i6 = M2;
        setBackground(yle.h0(i3, i4, i5, i6, i, i2, i2));
    }
}
