package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.text.SpannableStringBuilder;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.tgnet.tl.TL_keyboard;
public final class vr0 extends FrameLayout {
    public final hza a;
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
        hza hzaVar = new hza(context);
        this.a = hzaVar;
        hzaVar.r = false;
        hzaVar.setTextSize(1, 14.0f);
        hzaVar.setTypeface(bm.o());
        ov7.i(hzaVar);
        addView(hzaVar, x2f.e(-2, -2, 17));
        ov7.i(hzaVar);
        setTag(keyboardButton);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        TL_keyboard.KeyboardButtonStyle keyboardButtonStyle = keyboardButton.style;
        if (keyboardButtonStyle != null && keyboardButtonStyle.icon != 0) {
            spannableStringBuilder.append((CharSequence) "* ");
            spannableStringBuilder.setSpan(new bn(keyboardButton.style.icon, hzaVar.getPaint().getFontMetricsInt()), 0, 1, 33);
        }
        spannableStringBuilder.append(oy3.m(keyboardButton.text, hzaVar.getPaint().getFontMetricsInt(), false, null, 0));
        ImageView imageView = new ImageView(getContext());
        this.b = imageView;
        xyb.s(imageView, vxb.Jf, xr0Var.a, PorterDuff.Mode.SRC_ATOP);
        if (yqb.b(keyboardButton)) {
            imageView.setImageResource(2131230902);
            imageView.setVisibility(0);
        } else {
            imageView.setVisibility(8);
        }
        addView(imageView, x2f.d(12, 12.0f, 53, 0.0f, 8.0f, 8.0f, 0.0f));
        hzaVar.setText(spannableStringBuilder);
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
        int i7 = vxb.Kf;
        rxb rxbVar = this.n.a;
        int u0 = vxb.u0(i7, rxbVar);
        int u02 = vxb.u0(vxb.Lf, rxbVar);
        int u03 = vxb.u0(vxb.Jf, rxbVar);
        TL_keyboard.KeyboardButtonStyle keyboardButtonStyle = this.c.style;
        if (keyboardButtonStyle != null) {
            if (keyboardButtonStyle.bg_primary) {
                p1 = vxb.p1(0.8f, vxb.u0(vxb.Ml, rxbVar));
                k = hp2.k(vxb.u0(vxb.c6, rxbVar), p1);
            } else if (keyboardButtonStyle.bg_danger) {
                p1 = vxb.p1(0.8f, vxb.u0(vxb.Nl, rxbVar));
                k = hp2.k(vxb.u0(vxb.c6, rxbVar), p1);
            } else if (keyboardButtonStyle.bg_success) {
                p1 = vxb.p1(0.8f, vxb.u0(vxb.Ol, rxbVar));
                k = hp2.k(vxb.u0(vxb.c6, rxbVar), p1);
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
            setBackground(vxb.g0(i3, i4, i5, i6, i, i2, i2));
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
        setBackground(vxb.g0(i3, i4, i5, i6, i, i2, i2));
    }
}
