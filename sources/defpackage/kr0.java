package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.text.SpannableStringBuilder;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.tgnet.tl.TL_keyboard;
public final class kr0 extends FrameLayout {
    public final ywa a;
    public final ImageView b;
    public final TL_keyboard.KeyboardButton c;
    public boolean d;
    public boolean e;
    public boolean f;
    public boolean h;
    public final mr0 n;

    public kr0(mr0 mr0Var, Context context, TL_keyboard.KeyboardButton keyboardButton) {
        super(context);
        this.n = mr0Var;
        this.c = keyboardButton;
        ywa ywaVar = new ywa(context);
        this.a = ywaVar;
        ywaVar.r = false;
        ywaVar.setTextSize(1, 14.0f);
        ywaVar.setTypeface(pl.o());
        rt7.i(ywaVar);
        addView(ywaVar, j0f.e(-2, -2, 17));
        rt7.i(ywaVar);
        setTag(keyboardButton);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        TL_keyboard.KeyboardButtonStyle keyboardButtonStyle = keyboardButton.style;
        if (keyboardButtonStyle != null && keyboardButtonStyle.icon != 0) {
            spannableStringBuilder.append((CharSequence) "* ");
            spannableStringBuilder.setSpan(new pm(keyboardButton.style.icon, ywaVar.getPaint().getFontMetricsInt()), 0, 1, 33);
        }
        spannableStringBuilder.append(ux3.m(keyboardButton.text, ywaVar.getPaint().getFontMetricsInt(), false, null, 0));
        ImageView imageView = new ImageView(getContext());
        this.b = imageView;
        jwb.s(imageView, lvb.Pf, mr0Var.a, PorterDuff.Mode.SRC_ATOP);
        if (nob.b(keyboardButton)) {
            imageView.setImageResource(2131230902);
            imageView.setVisibility(0);
        } else {
            imageView.setVisibility(8);
        }
        addView(imageView, j0f.d(12, 12.0f, 53, 0.0f, 8.0f, 8.0f, 0.0f));
        ywaVar.setText(spannableStringBuilder);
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
        int M = pl.M(21.0f);
        int M2 = pl.M(11.0f);
        int i7 = lvb.Qf;
        hvb hvbVar = this.n.a;
        int v0 = lvb.v0(i7, hvbVar);
        int v02 = lvb.v0(lvb.Rf, hvbVar);
        int v03 = lvb.v0(lvb.Pf, hvbVar);
        TL_keyboard.KeyboardButtonStyle keyboardButtonStyle = this.c.style;
        if (keyboardButtonStyle != null) {
            if (keyboardButtonStyle.bg_primary) {
                p1 = lvb.p1(0.8f, lvb.v0(lvb.Ul, hvbVar));
                k = mo2.k(lvb.v0(lvb.i6, hvbVar), p1);
            } else if (keyboardButtonStyle.bg_danger) {
                p1 = lvb.p1(0.8f, lvb.v0(lvb.Vl, hvbVar));
                k = mo2.k(lvb.v0(lvb.i6, hvbVar), p1);
            } else if (keyboardButtonStyle.bg_success) {
                p1 = lvb.p1(0.8f, lvb.v0(lvb.Wl, hvbVar));
                k = mo2.k(lvb.v0(lvb.i6, hvbVar), p1);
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
            setBackground(lvb.i0(i3, i4, i5, i6, i, i2, i2));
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
        setBackground(lvb.i0(i3, i4, i5, i6, i, i2, i2));
    }
}
