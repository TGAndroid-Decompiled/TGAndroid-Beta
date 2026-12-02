package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.text.SpannableStringBuilder;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.tgnet.tl.TL_keyboard;
public final class jr0 extends FrameLayout {
    public final lva a;
    public final ImageView b;
    public final TL_keyboard.KeyboardButton c;
    public boolean d;
    public boolean e;
    public boolean f;
    public boolean h;
    public final lr0 n;

    public jr0(lr0 lr0Var, Context context, TL_keyboard.KeyboardButton keyboardButton) {
        super(context);
        this.n = lr0Var;
        this.c = keyboardButton;
        lva lvaVar = new lva(context);
        this.a = lvaVar;
        lvaVar.r = false;
        lvaVar.setTextSize(1, 14.0f);
        lvaVar.setTypeface(ol.o());
        es7.i(lvaVar);
        addView(lvaVar, tye.e(-2, -2, 17));
        es7.i(lvaVar);
        setTag(keyboardButton);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        TL_keyboard.KeyboardButtonStyle keyboardButtonStyle = keyboardButton.style;
        if (keyboardButtonStyle != null && keyboardButtonStyle.icon != 0) {
            spannableStringBuilder.append((CharSequence) "* ");
            spannableStringBuilder.setSpan(new om(keyboardButton.style.icon, lvaVar.getPaint().getFontMetricsInt()), 0, 1, 33);
        }
        spannableStringBuilder.append(sx3.m(keyboardButton.text, lvaVar.getPaint().getFontMetricsInt(), false, null, 0));
        ImageView imageView = new ImageView(getContext());
        this.b = imageView;
        vub.s(imageView, xtb.Pf, lr0Var.a, PorterDuff.Mode.SRC_ATOP);
        if (anb.b(keyboardButton)) {
            imageView.setImageResource(2131230902);
            imageView.setVisibility(0);
        } else {
            imageView.setVisibility(8);
        }
        addView(imageView, tye.d(12, 12.0f, 53, 0.0f, 8.0f, 8.0f, 0.0f));
        lvaVar.setText(spannableStringBuilder);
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
        int M = ol.M(21.0f);
        int M2 = ol.M(11.0f);
        int i7 = xtb.Qf;
        stb stbVar = this.n.a;
        int v0 = xtb.v0(i7, stbVar);
        int v02 = xtb.v0(xtb.Rf, stbVar);
        int v03 = xtb.v0(xtb.Pf, stbVar);
        TL_keyboard.KeyboardButtonStyle keyboardButtonStyle = this.c.style;
        if (keyboardButtonStyle != null) {
            if (keyboardButtonStyle.bg_primary) {
                p1 = xtb.p1(0.8f, xtb.v0(xtb.Ul, stbVar));
                k = lo2.k(xtb.v0(xtb.i6, stbVar), p1);
            } else if (keyboardButtonStyle.bg_danger) {
                p1 = xtb.p1(0.8f, xtb.v0(xtb.Vl, stbVar));
                k = lo2.k(xtb.v0(xtb.i6, stbVar), p1);
            } else if (keyboardButtonStyle.bg_success) {
                p1 = xtb.p1(0.8f, xtb.v0(xtb.Wl, stbVar));
                k = lo2.k(xtb.v0(xtb.i6, stbVar), p1);
            }
            i = p1;
            i2 = k;
            v03 = -1;
            this.b.setColorFilter(v03);
            this.a.setTextColor(v03);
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
            setBackground(xtb.i0(i3, i4, i5, i6, i, i2, i2));
        }
        i = v0;
        i2 = v02;
        this.b.setColorFilter(v03);
        this.a.setTextColor(v03);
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
        setBackground(xtb.i0(i3, i4, i5, i6, i, i2, i2));
    }
}
