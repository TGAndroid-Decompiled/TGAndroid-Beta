package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.text.SpannableStringBuilder;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.tgnet.tl.TL_keyboard;
public final class mq0 extends FrameLayout {
    public final nta a;
    public final ImageView b;
    public final TL_keyboard.KeyboardButton c;
    public boolean d;
    public boolean e;
    public boolean f;
    public boolean h;
    public final oq0 n;

    public mq0(oq0 oq0Var, Context context, TL_keyboard.KeyboardButton keyboardButton) {
        super(context);
        this.n = oq0Var;
        this.c = keyboardButton;
        nta ntaVar = new nta(context);
        this.a = ntaVar;
        ntaVar.r = false;
        ntaVar.setTextSize(1, 14.0f);
        ntaVar.setTypeface(hl.o());
        lq7.i(ntaVar);
        addView(ntaVar, rwe.e(-2, -2, 17));
        lq7.i(ntaVar);
        setTag(keyboardButton);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        TL_keyboard.KeyboardButtonStyle keyboardButtonStyle = keyboardButton.style;
        if (keyboardButtonStyle != null && keyboardButtonStyle.icon != 0) {
            spannableStringBuilder.append((CharSequence) "* ");
            spannableStringBuilder.setSpan(new hm(keyboardButton.style.icon, ntaVar.getPaint().getFontMetricsInt()), 0, 1, 33);
        }
        spannableStringBuilder.append(bw3.m(keyboardButton.text, ntaVar.getPaint().getFontMetricsInt(), false, null, 0));
        ImageView imageView = new ImageView(getContext());
        this.b = imageView;
        vsb.s(imageView, xrb.Pf, oq0Var.a, PorterDuff.Mode.SRC_ATOP);
        if (blb.b(keyboardButton)) {
            imageView.setImageResource(2131230902);
            imageView.setVisibility(0);
        } else {
            imageView.setVisibility(8);
        }
        addView(imageView, rwe.d(12, 12.0f, 53, 0.0f, 8.0f, 8.0f, 0.0f));
        ntaVar.setText(spannableStringBuilder);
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
        int M = hl.M(21.0f);
        int M2 = hl.M(11.0f);
        int i7 = xrb.Qf;
        trb trbVar = this.n.a;
        int v0 = xrb.v0(i7, trbVar);
        int v02 = xrb.v0(xrb.Rf, trbVar);
        int v03 = xrb.v0(xrb.Pf, trbVar);
        TL_keyboard.KeyboardButtonStyle keyboardButtonStyle = this.c.style;
        if (keyboardButtonStyle != null) {
            if (keyboardButtonStyle.bg_primary) {
                p1 = xrb.p1(0.8f, xrb.v0(xrb.Ul, trbVar));
                k = fn2.k(xrb.v0(xrb.i6, trbVar), p1);
            } else if (keyboardButtonStyle.bg_danger) {
                p1 = xrb.p1(0.8f, xrb.v0(xrb.Vl, trbVar));
                k = fn2.k(xrb.v0(xrb.i6, trbVar), p1);
            } else if (keyboardButtonStyle.bg_success) {
                p1 = xrb.p1(0.8f, xrb.v0(xrb.Wl, trbVar));
                k = fn2.k(xrb.v0(xrb.i6, trbVar), p1);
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
            setBackground(xrb.i0(i3, i4, i5, i6, i, i2, i2));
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
        setBackground(xrb.i0(i3, i4, i5, i6, i, i2, i2));
    }
}
