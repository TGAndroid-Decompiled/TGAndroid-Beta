package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.text.SpannableStringBuilder;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.tgnet.tl.TL_keyboard;
public final class ls0 extends FrameLayout {
    public final h7b a;
    public final ImageView b;
    public final TL_keyboard.KeyboardButton c;
    public boolean d;
    public boolean e;
    public boolean f;
    public boolean h;
    public final ns0 n;

    public ls0(ns0 ns0Var, Context context, TL_keyboard.KeyboardButton keyboardButton) {
        super(context);
        this.n = ns0Var;
        this.c = keyboardButton;
        h7b h7bVar = new h7b(context);
        this.a = h7bVar;
        h7bVar.r = false;
        h7bVar.setTextSize(1, 14.0f);
        h7bVar.setTypeface(cm.o());
        v18.i(h7bVar);
        addView(h7bVar, zdf.e(-2, -2, 17));
        v18.i(h7bVar);
        setTag(keyboardButton);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        TL_keyboard.KeyboardButtonStyle keyboardButtonStyle = keyboardButton.style;
        if (keyboardButtonStyle != null && keyboardButtonStyle.icon != 0) {
            spannableStringBuilder.append((CharSequence) "* ");
            spannableStringBuilder.setSpan(new cn(keyboardButton.style.icon, h7bVar.getPaint().getFontMetricsInt()), 0, 1, 33);
        }
        spannableStringBuilder.append(m14.m(keyboardButton.text, h7bVar.getPaint().getFontMetricsInt(), false, null, 0));
        ImageView imageView = new ImageView(getContext());
        this.b = imageView;
        m7c.s(imageView, j6c.Jf, ns0Var.a, PorterDuff.Mode.SRC_ATOP);
        if (nzb.b(keyboardButton)) {
            imageView.setImageResource(2131230902);
            imageView.setVisibility(0);
        } else {
            imageView.setVisibility(8);
        }
        addView(imageView, zdf.d(12, 12.0f, 53, 0.0f, 8.0f, 8.0f, 0.0f));
        h7bVar.setText(spannableStringBuilder);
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
        int M = cm.M(21.0f);
        int M2 = cm.M(11.0f);
        int i7 = j6c.Kf;
        f6c f6cVar = this.n.a;
        int u0 = j6c.u0(i7, f6cVar);
        int u02 = j6c.u0(j6c.Lf, f6cVar);
        int u03 = j6c.u0(j6c.Jf, f6cVar);
        TL_keyboard.KeyboardButtonStyle keyboardButtonStyle = this.c.style;
        if (keyboardButtonStyle != null) {
            if (keyboardButtonStyle.bg_primary) {
                p1 = j6c.p1(0.8f, j6c.u0(j6c.Ml, f6cVar));
                k = lq2.k(j6c.u0(j6c.c6, f6cVar), p1);
            } else if (keyboardButtonStyle.bg_danger) {
                p1 = j6c.p1(0.8f, j6c.u0(j6c.Nl, f6cVar));
                k = lq2.k(j6c.u0(j6c.c6, f6cVar), p1);
            } else if (keyboardButtonStyle.bg_success) {
                p1 = j6c.p1(0.8f, j6c.u0(j6c.Ol, f6cVar));
                k = lq2.k(j6c.u0(j6c.c6, f6cVar), p1);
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
            setBackground(j6c.g0(i3, i4, i5, i6, i, i2, i2));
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
        setBackground(j6c.g0(i3, i4, i5, i6, i, i2, i2));
    }
}
