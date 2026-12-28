package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.text.SpannableStringBuilder;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.tgnet.tl.TL_keyboard;
public final class is0 extends FrameLayout {
    public final vxa a;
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
        vxa vxaVar = new vxa(context);
        this.a = vxaVar;
        vxaVar.r = false;
        vxaVar.setTextSize(1, 14.0f);
        vxaVar.setTypeface(nm.o());
        yv7.i(vxaVar);
        addView(vxaVar, nqh.e(-2, -2, 17));
        yv7.i(vxaVar);
        setTag(keyboardButton);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        lac lacVar = keyboardButton.style;
        if (lacVar != null && lacVar.icon != 0) {
            spannableStringBuilder.append((CharSequence) "* ");
            spannableStringBuilder.setSpan(new nn(keyboardButton.style.icon, vxaVar.getPaint().getFontMetricsInt()), 0, 1, 33);
        }
        spannableStringBuilder.append(nz3.m(keyboardButton.text, vxaVar.getPaint().getFontMetricsInt(), false, null, 0));
        ImageView imageView = new ImageView(getContext());
        this.b = imageView;
        cke.s(imageView, aje.Jf, ks0Var.a, PorterDuff.Mode.SRC_ATOP);
        if (njd.b(keyboardButton)) {
            imageView.setImageResource(2131230903);
            imageView.setVisibility(0);
        } else {
            imageView.setVisibility(8);
        }
        addView(imageView, nqh.d(12, 12.0f, 53, 0.0f, 8.0f, 8.0f, 0.0f));
        vxaVar.setText(spannableStringBuilder);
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
        int i7 = aje.Kf;
        wie wieVar = this.n.a;
        int u0 = aje.u0(i7, wieVar);
        int u02 = aje.u0(aje.Lf, wieVar);
        int u03 = aje.u0(aje.Jf, wieVar);
        lac lacVar = this.c.style;
        if (lacVar != null) {
            if (lacVar.bg_primary) {
                q1 = aje.q1(0.8f, aje.u0(aje.Ml, wieVar));
                l = ro2.l(aje.u0(aje.c6, wieVar), q1);
            } else if (lacVar.bg_danger) {
                q1 = aje.q1(0.8f, aje.u0(aje.Nl, wieVar));
                l = ro2.l(aje.u0(aje.c6, wieVar), q1);
            } else if (lacVar.bg_success) {
                q1 = aje.q1(0.8f, aje.u0(aje.Ol, wieVar));
                l = ro2.l(aje.u0(aje.c6, wieVar), q1);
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
            setBackground(aje.h0(i3, i4, i5, i6, i, i2, i2));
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
        setBackground(aje.h0(i3, i4, i5, i6, i, i2, i2));
    }
}
