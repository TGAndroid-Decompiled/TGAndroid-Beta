package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.text.SpannableStringBuilder;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.tgnet.tl.TL_keyboard;
public final class kt0 extends FrameLayout {
    public final f8b a;
    public final ImageView b;
    public final TL_keyboard.KeyboardButton c;
    public boolean d;
    public boolean e;
    public boolean f;
    public boolean h;
    public final mt0 n;

    public kt0(mt0 mt0Var, Context context, TL_keyboard.KeyboardButton keyboardButton) {
        super(context);
        this.n = mt0Var;
        this.c = keyboardButton;
        f8b f8bVar = new f8b(context);
        this.a = f8bVar;
        f8bVar.r = false;
        f8bVar.setTextSize(1, 14.0f);
        f8bVar.setTypeface(cn.o());
        v28.i(f8bVar);
        addView(f8bVar, eff.e(-2, -2, 17));
        v28.i(f8bVar);
        setTag(keyboardButton);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        TL_keyboard.KeyboardButtonStyle keyboardButtonStyle = keyboardButton.style;
        if (keyboardButtonStyle != null && keyboardButtonStyle.icon != 0) {
            spannableStringBuilder.append((CharSequence) "* ");
            spannableStringBuilder.setSpan(new co(keyboardButton.style.icon, f8bVar.getPaint().getFontMetricsInt()), 0, 1, 33);
        }
        spannableStringBuilder.append(s24.m(keyboardButton.text, f8bVar.getPaint().getFontMetricsInt(), false, null, 0));
        ImageView imageView = new ImageView(getContext());
        this.b = imageView;
        f8c.s(imageView, d7c.Jf, mt0Var.a, PorterDuff.Mode.SRC_ATOP);
        if (i0c.b(keyboardButton)) {
            imageView.setImageResource(2131230903);
            imageView.setVisibility(0);
        } else {
            imageView.setVisibility(8);
        }
        addView(imageView, eff.d(12, 12.0f, 53, 0.0f, 8.0f, 8.0f, 0.0f));
        f8bVar.setText(spannableStringBuilder);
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
        int M = cn.M(21.0f);
        int M2 = cn.M(11.0f);
        int i7 = d7c.Kf;
        z6c z6cVar = this.n.a;
        int u0 = d7c.u0(i7, z6cVar);
        int u02 = d7c.u0(d7c.Lf, z6cVar);
        int u03 = d7c.u0(d7c.Jf, z6cVar);
        TL_keyboard.KeyboardButtonStyle keyboardButtonStyle = this.c.style;
        if (keyboardButtonStyle != null) {
            if (keyboardButtonStyle.bg_primary) {
                q1 = d7c.q1(0.8f, d7c.u0(d7c.Ml, z6cVar));
                l = mr2.l(d7c.u0(d7c.c6, z6cVar), q1);
            } else if (keyboardButtonStyle.bg_danger) {
                q1 = d7c.q1(0.8f, d7c.u0(d7c.Nl, z6cVar));
                l = mr2.l(d7c.u0(d7c.c6, z6cVar), q1);
            } else if (keyboardButtonStyle.bg_success) {
                q1 = d7c.q1(0.8f, d7c.u0(d7c.Ol, z6cVar));
                l = mr2.l(d7c.u0(d7c.c6, z6cVar), q1);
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
            setBackground(d7c.h0(i3, i4, i5, i6, i, i2, i2));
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
        setBackground(d7c.h0(i3, i4, i5, i6, i, i2, i2));
    }
}
