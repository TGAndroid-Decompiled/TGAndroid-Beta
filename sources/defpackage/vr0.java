package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.text.SpannableStringBuilder;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.tgnet.tl.TL_keyboard;
public final class vr0 extends FrameLayout {
    public final xxa a;
    public final ImageView b;
    public final TL_keyboard.KeyboardButton c;
    public boolean d;
    public boolean e;
    public boolean f;
    public boolean h;
    public final xr0 n;

    public vr0(xr0 xr0Var, Context context, TL_keyboard.KeyboardButton keyboardButton) {
        super(context);
        this.n = xr0Var;
        this.c = keyboardButton;
        xxa xxaVar = new xxa(context);
        this.a = xxaVar;
        xxaVar.r = false;
        xxaVar.setTextSize(1, 14.0f);
        xxaVar.setTypeface(am.o());
        ru7.i(xxaVar);
        addView(xxaVar, b1f.e(-2, -2, 17));
        ru7.i(xxaVar);
        setTag(keyboardButton);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        TL_keyboard.KeyboardButtonStyle keyboardButtonStyle = keyboardButton.style;
        if (keyboardButtonStyle != null && keyboardButtonStyle.icon != 0) {
            spannableStringBuilder.append((CharSequence) "* ");
            spannableStringBuilder.setSpan(new an(keyboardButton.style.icon, xxaVar.getPaint().getFontMetricsInt()), 0, 1, 33);
        }
        spannableStringBuilder.append(ay3.m(keyboardButton.text, xxaVar.getPaint().getFontMetricsInt(), false, null, 0));
        ImageView imageView = new ImageView(getContext());
        this.b = imageView;
        hxb.s(imageView, jwb.Pf, xr0Var.a, PorterDuff.Mode.SRC_ATOP);
        if (npb.b(keyboardButton)) {
            imageView.setImageResource(2131230902);
            imageView.setVisibility(0);
        } else {
            imageView.setVisibility(8);
        }
        addView(imageView, b1f.d(12, 12.0f, 53, 0.0f, 8.0f, 8.0f, 0.0f));
        xxaVar.setText(spannableStringBuilder);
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
        int r1;
        int k;
        int M = am.M(21.0f);
        int M2 = am.M(11.0f);
        int i7 = jwb.Qf;
        ewb ewbVar = this.n.a;
        int w0 = jwb.w0(i7, ewbVar);
        int w02 = jwb.w0(jwb.Rf, ewbVar);
        int w03 = jwb.w0(jwb.Pf, ewbVar);
        TL_keyboard.KeyboardButtonStyle keyboardButtonStyle = this.c.style;
        if (keyboardButtonStyle != null) {
            if (keyboardButtonStyle.bg_primary) {
                r1 = jwb.r1(0.8f, jwb.w0(jwb.Sl, ewbVar));
                k = vo2.k(jwb.w0(jwb.i6, ewbVar), r1);
            } else if (keyboardButtonStyle.bg_danger) {
                r1 = jwb.r1(0.8f, jwb.w0(jwb.Tl, ewbVar));
                k = vo2.k(jwb.w0(jwb.i6, ewbVar), r1);
            } else if (keyboardButtonStyle.bg_success) {
                r1 = jwb.r1(0.8f, jwb.w0(jwb.Ul, ewbVar));
                k = vo2.k(jwb.w0(jwb.i6, ewbVar), r1);
            }
            i = r1;
            i2 = k;
            w03 = -1;
            this.b.setColorFilter(w03);
            this.a.setTextColor(w03);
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
            setBackground(jwb.i0(i3, i4, i5, i6, i, i2, i2));
        }
        i = w0;
        i2 = w02;
        this.b.setColorFilter(w03);
        this.a.setTextColor(w03);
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
        setBackground(jwb.i0(i3, i4, i5, i6, i, i2, i2));
    }
}
