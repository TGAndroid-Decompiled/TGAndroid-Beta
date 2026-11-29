package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.text.SpannableStringBuilder;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.tgnet.tl.TL_keyboard;
public final class mr0 extends FrameLayout {
    public final osa a;
    public final ImageView b;
    public final TL_keyboard.KeyboardButton c;
    public boolean d;
    public boolean e;
    public boolean f;
    public boolean h;
    public final or0 n;

    public mr0(or0 or0Var, Context context, TL_keyboard.KeyboardButton keyboardButton) {
        super(context);
        this.n = or0Var;
        this.c = keyboardButton;
        osa osaVar = new osa(context);
        this.a = osaVar;
        osaVar.r = false;
        osaVar.setTextSize(1, 14.0f);
        osaVar.setTypeface(hm.o());
        op7.i(osaVar);
        addView(osaVar, dve.e(-2, -2, 17));
        op7.i(osaVar);
        setTag(keyboardButton);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        TL_keyboard.KeyboardButtonStyle keyboardButtonStyle = keyboardButton.style;
        if (keyboardButtonStyle != null && keyboardButtonStyle.icon != 0) {
            spannableStringBuilder.append((CharSequence) "* ");
            spannableStringBuilder.setSpan(new hn(keyboardButton.style.icon, osaVar.getPaint().getFontMetricsInt()), 0, 1, 33);
        }
        spannableStringBuilder.append(uw3.m(keyboardButton.text, osaVar.getPaint().getFontMetricsInt(), false, null, 0));
        ImageView imageView = new ImageView(getContext());
        this.b = imageView;
        asb.s(imageView, brb.Pf, or0Var.a, PorterDuff.Mode.SRC_ATOP);
        if (ekb.b(keyboardButton)) {
            imageView.setImageResource(2131230900);
            imageView.setVisibility(0);
        } else {
            imageView.setVisibility(8);
        }
        addView(imageView, dve.d(12, 12.0f, 53, 0.0f, 8.0f, 8.0f, 0.0f));
        osaVar.setText(spannableStringBuilder);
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
        int l;
        int L = hm.L(21.0f);
        int L2 = hm.L(11.0f);
        int i7 = brb.Qf;
        wqb wqbVar = this.n.a;
        int v0 = brb.v0(i7, wqbVar);
        int v02 = brb.v0(brb.Rf, wqbVar);
        int v03 = brb.v0(brb.Pf, wqbVar);
        TL_keyboard.KeyboardButtonStyle keyboardButtonStyle = this.c.style;
        if (keyboardButtonStyle != null) {
            if (keyboardButtonStyle.bg_primary) {
                p1 = brb.p1(0.8f, brb.v0(brb.Ul, wqbVar));
                l = co2.l(brb.v0(brb.i6, wqbVar), p1);
            } else if (keyboardButtonStyle.bg_danger) {
                p1 = brb.p1(0.8f, brb.v0(brb.Vl, wqbVar));
                l = co2.l(brb.v0(brb.i6, wqbVar), p1);
            } else if (keyboardButtonStyle.bg_success) {
                p1 = brb.p1(0.8f, brb.v0(brb.Wl, wqbVar));
                l = co2.l(brb.v0(brb.i6, wqbVar), p1);
            }
            i = p1;
            i2 = l;
            v03 = -1;
            this.b.setColorFilter(v03);
            this.a.setTextColor(v03);
            z = this.d;
            if (!z && this.e) {
                i3 = L;
            } else {
                i3 = L2;
            }
            z2 = this.f;
            if (!z2 && this.e) {
                i4 = L;
            } else {
                i4 = L2;
            }
            if (!z2 && this.h) {
                i5 = L;
            } else {
                i5 = L2;
            }
            if (!z && this.h) {
                i6 = L;
            } else {
                i6 = L2;
            }
            setBackground(brb.i0(i3, i4, i5, i6, i, i2, i2));
        }
        i = v0;
        i2 = v02;
        this.b.setColorFilter(v03);
        this.a.setTextColor(v03);
        z = this.d;
        if (!z) {
        }
        i3 = L2;
        z2 = this.f;
        if (!z2) {
        }
        i4 = L2;
        if (!z2) {
        }
        i5 = L2;
        if (!z) {
        }
        i6 = L2;
        setBackground(brb.i0(i3, i4, i5, i6, i, i2, i2));
    }
}
