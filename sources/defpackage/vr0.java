package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.text.SpannableStringBuilder;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.tgnet.tl.TL_keyboard;
public final class vr0 extends FrameLayout {
    public final nza a;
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
        nza nzaVar = new nza(context);
        this.a = nzaVar;
        nzaVar.r = false;
        nzaVar.setTextSize(1, 14.0f);
        nzaVar.setTypeface(bm.o());
        uv7.i(nzaVar);
        addView(nzaVar, l3f.e(-2, -2, 17));
        uv7.i(nzaVar);
        setTag(keyboardButton);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        TL_keyboard.KeyboardButtonStyle keyboardButtonStyle = keyboardButton.style;
        if (keyboardButtonStyle != null && keyboardButtonStyle.icon != 0) {
            spannableStringBuilder.append((CharSequence) "* ");
            spannableStringBuilder.setSpan(new bn(keyboardButton.style.icon, nzaVar.getPaint().getFontMetricsInt()), 0, 1, 33);
        }
        spannableStringBuilder.append(ry3.m(keyboardButton.text, nzaVar.getPaint().getFontMetricsInt(), false, null, 0));
        ImageView imageView = new ImageView(getContext());
        this.b = imageView;
        izb.s(imageView, gyb.Jf, xr0Var.a, PorterDuff.Mode.SRC_ATOP);
        if (lrb.b(keyboardButton)) {
            imageView.setImageResource(2131230902);
            imageView.setVisibility(0);
        } else {
            imageView.setVisibility(8);
        }
        addView(imageView, l3f.d(12, 12.0f, 53, 0.0f, 8.0f, 8.0f, 0.0f));
        nzaVar.setText(spannableStringBuilder);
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
        int p1;
        int k;
        int M = bm.M(21.0f);
        int M2 = bm.M(11.0f);
        int i7 = gyb.Kf;
        cyb cybVar = this.n.a;
        int u0 = gyb.u0(i7, cybVar);
        int u02 = gyb.u0(gyb.Lf, cybVar);
        int u03 = gyb.u0(gyb.Jf, cybVar);
        TL_keyboard.KeyboardButtonStyle keyboardButtonStyle = this.c.style;
        if (keyboardButtonStyle != null) {
            if (keyboardButtonStyle.bg_primary) {
                p1 = gyb.p1(0.8f, gyb.u0(gyb.Ml, cybVar));
                k = hp2.k(gyb.u0(gyb.c6, cybVar), p1);
            } else if (keyboardButtonStyle.bg_danger) {
                p1 = gyb.p1(0.8f, gyb.u0(gyb.Nl, cybVar));
                k = hp2.k(gyb.u0(gyb.c6, cybVar), p1);
            } else if (keyboardButtonStyle.bg_success) {
                p1 = gyb.p1(0.8f, gyb.u0(gyb.Ol, cybVar));
                k = hp2.k(gyb.u0(gyb.c6, cybVar), p1);
            }
            i = p1;
            i2 = k;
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
            setBackground(gyb.g0(i3, i4, i5, i6, i, i2, i2));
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
        setBackground(gyb.g0(i3, i4, i5, i6, i, i2, i2));
    }
}
