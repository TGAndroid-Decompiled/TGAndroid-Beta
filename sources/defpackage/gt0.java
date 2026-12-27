package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.text.SpannableStringBuilder;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.tgnet.tl.TL_keyboard;
public final class gt0 extends FrameLayout {
    public final x8b a;
    public final ImageView b;
    public final TL_keyboard.KeyboardButton c;
    public boolean d;
    public boolean e;
    public boolean f;
    public boolean h;
    public final it0 n;

    public gt0(it0 it0Var, Context context, TL_keyboard.KeyboardButton keyboardButton) {
        super(context);
        this.n = it0Var;
        this.c = keyboardButton;
        x8b x8bVar = new x8b(context);
        this.a = x8bVar;
        x8bVar.r = false;
        x8bVar.setTextSize(1, 14.0f);
        x8bVar.setTypeface(an.o());
        e38.i(x8bVar);
        addView(x8bVar, tzg.e(-2, -2, 17));
        e38.i(x8bVar);
        setTag(keyboardButton);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        t5c t5cVar = keyboardButton.style;
        if (t5cVar != null && t5cVar.icon != 0) {
            spannableStringBuilder.append((CharSequence) "* ");
            spannableStringBuilder.setSpan(new ao(keyboardButton.style.icon, x8bVar.getPaint().getFontMetricsInt()), 0, 1, 33);
        }
        spannableStringBuilder.append(p24.m(keyboardButton.text, x8bVar.getPaint().getFontMetricsInt(), false, null, 0));
        ImageView imageView = new ImageView(getContext());
        this.b = imageView;
        qsd.s(imageView, ord.Jf, it0Var.a, PorterDuff.Mode.SRC_ATOP);
        if (erc.b(keyboardButton)) {
            imageView.setImageResource(2131230903);
            imageView.setVisibility(0);
        } else {
            imageView.setVisibility(8);
        }
        addView(imageView, tzg.d(12, 12.0f, 53, 0.0f, 8.0f, 8.0f, 0.0f));
        x8bVar.setText(spannableStringBuilder);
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
        int M = an.M(21.0f);
        int M2 = an.M(11.0f);
        int i7 = ord.Kf;
        krd krdVar = this.n.a;
        int u0 = ord.u0(i7, krdVar);
        int u02 = ord.u0(ord.Lf, krdVar);
        int u03 = ord.u0(ord.Jf, krdVar);
        t5c t5cVar = this.c.style;
        if (t5cVar != null) {
            if (t5cVar.bg_primary) {
                q1 = ord.q1(0.8f, ord.u0(ord.Ml, krdVar));
                l = gr2.l(ord.u0(ord.c6, krdVar), q1);
            } else if (t5cVar.bg_danger) {
                q1 = ord.q1(0.8f, ord.u0(ord.Nl, krdVar));
                l = gr2.l(ord.u0(ord.c6, krdVar), q1);
            } else if (t5cVar.bg_success) {
                q1 = ord.q1(0.8f, ord.u0(ord.Ol, krdVar));
                l = gr2.l(ord.u0(ord.c6, krdVar), q1);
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
            setBackground(ord.h0(i3, i4, i5, i6, i, i2, i2));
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
        setBackground(ord.h0(i3, i4, i5, i6, i, i2, i2));
    }
}
