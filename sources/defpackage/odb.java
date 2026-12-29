package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
public final class odb extends FrameLayout {
    public final TextView a;
    public final TextView b;
    public final TextView c;
    public final ImageView d;
    public boolean e;
    public CharSequence f;
    public int h;
    public int n;
    public CharSequence r;
    public int s;
    public final ule w;

    public odb(Context context, boolean z, boolean z2, ule uleVar, boolean z3) {
        super(context);
        wme M;
        float f;
        float f2;
        ViewGroup.LayoutParams d;
        wme M2;
        int q1;
        int i;
        wme K;
        wme K2;
        wme M3;
        ViewGroup.LayoutParams d2;
        wme M4;
        float f3;
        ViewGroup.LayoutParams d3;
        float f4;
        float f5;
        float f6;
        this.w = uleVar;
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(17);
        TextView textView = new TextView(context);
        this.a = textView;
        if (z3) {
            M = ane.g(yle.Fl, 153);
        } else {
            M = ane.M(yle.Ff);
        }
        ane.Y(textView, M, uleVar);
        textView.setTextSize(1, 15.0f);
        textView.setTypeface(nm.o());
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        textView.setSingleLine(true);
        if (z) {
            textView.setGravity(17);
            textView.setTextAlignment(4);
        }
        if (z2) {
            if (z) {
                f5 = 5.0f;
            } else {
                f5 = 15.0f;
            }
            if (z) {
                f6 = 15.0f;
            } else {
                f6 = 25.0f;
            }
            d = euh.i(-2.0f, -2.0f, 8388659, f5, 5.0f, f6, 0.0f);
        } else {
            if (z) {
                f = 5.0f;
            } else {
                f = 15.0f;
            }
            if (z) {
                f2 = 15.0f;
            } else {
                f2 = 25.0f;
            }
            d = euh.d(-2, -2.0f, 51, f, 5.0f, f2, 0.0f);
        }
        addView(linearLayout, d);
        TextView l = y69.l(linearLayout, textView, euh.p(-2, -2, 1.0f, 16), context);
        this.c = l;
        if (z3) {
            M2 = ane.g(yle.Fl, 153);
        } else {
            M2 = ane.M(yle.Ff);
        }
        ane.Y(l, M2, uleVar);
        l.setTextSize(1, 11.0f);
        l.setTypeface(nm.o());
        l.setEllipsize(truncateAt);
        l.setPadding(nm.M(6.0f), 0, nm.M(6.33f), 0);
        int M5 = nm.M(9.0f);
        if (z3) {
            int i2 = yle.Fl;
            i = so2.p(yle.u0(i2, uleVar), 12);
            q1 = so2.p(yle.u0(i2, uleVar), 20);
        } else {
            int i3 = yle.Ff;
            int q12 = yle.q1(0.1f, yle.u0(i3, uleVar));
            q1 = yle.q1(0.24f, yle.u0(i3, uleVar));
            i = q12;
        }
        qw9 h0 = yle.h0(M5, M5, M5, M5, i, q1, q1);
        if (z3) {
            int i4 = yle.Fl;
            K = ane.g(i4, 12);
            K2 = ane.g(i4, 20);
        } else {
            int i5 = yle.Ff;
            K = ane.K(0.1f, i5);
            K2 = ane.K(0.24f, i5);
        }
        l.setBackground(h0);
        ane.j(l, h0, K, K2, uleVar);
        l.setGravity(17);
        l.setSingleLine(true);
        u0i.a(l);
        linearLayout.addView(l, euh.q(-2, -2, 0.0f, 16, 5, 1, 0, 0));
        l.setVisibility(8);
        TextView textView2 = new TextView(context);
        this.b = textView2;
        if (z3) {
            M3 = ane.g(yle.Fl, 153);
        } else {
            M3 = ane.M(yle.Ff);
        }
        ane.Y(textView2, M3, uleVar);
        textView2.setTextSize(1, 12.0f);
        textView2.setEllipsize(truncateAt);
        textView2.setSingleLine(true);
        textView2.setVisibility(4);
        if (z2) {
            d2 = euh.i(-2.0f, -2.0f, 8388661, 12.0f, 6.0f, 17.0f, 0.0f);
        } else {
            d2 = euh.d(-2, -2.0f, 53, 12.0f, 6.0f, 17.0f, 0.0f);
        }
        addView(textView2, d2);
        ImageView imageView = new ImageView(context);
        this.d = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        if (z3) {
            M4 = ane.g(yle.Fl, 153);
        } else {
            M4 = ane.M(yle.Hf);
        }
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        int i6 = M4.a;
        int i7 = M4.b;
        byte b = M4.c;
        float f7 = M4.d;
        int P = ane.P(i6, i7, b, f7, uleVar);
        PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(P, mode);
        imageView.setColorFilter(porterDuffColorFilter);
        ane.N(imageView, 5, i6, i7, b, f7, uleVar, P, porterDuffColorFilter).h = mode;
        int i8 = yle.c6;
        qw9 d0 = yle.d0(yle.u0(i8, uleVar), 3, -1);
        wme M6 = ane.M(i8);
        imageView.setBackground(d0);
        ane.j(imageView, d0, null, M6, uleVar);
        if (z2) {
            if (z) {
                f4 = 0.0f;
            } else {
                f4 = 10.0f;
            }
            d3 = euh.i(24.0f, 24.0f, 8388661, 0.0f, 0.0f, f4, 0.0f);
        } else {
            if (z) {
                f3 = 0.0f;
            } else {
                f3 = 10.0f;
            }
            d3 = euh.d(24, 24.0f, 53, 0.0f, 0.0f, f3, 0.0f);
        }
        imageView.setTranslationY(nm.M(4.0f));
        addView(imageView, d3);
    }

    public final void a(int i, CharSequence charSequence) {
        b(charSequence, i, null, 0, 0);
    }

    public final void b(CharSequence charSequence, int i, String str, int i2, int i3) {
        this.f = charSequence;
        this.h = i2;
        this.n = i3;
        TextView textView = this.a;
        ImageView imageView = this.d;
        if (charSequence == null) {
            this.e = true;
            textView.setText("");
            imageView.setVisibility(4);
        } else {
            this.e = false;
            if (i3 != 0) {
                d();
            } else {
                textView.setText(oz3.m(charSequence, textView.getPaint().getFontMetricsInt(), false, null, 0));
            }
            if (i != 0) {
                imageView.setImageResource(i);
                imageView.setContentDescription(str);
                imageView.setVisibility(0);
            } else {
                imageView.setVisibility(4);
            }
        }
        this.c.setVisibility(8);
    }

    public final void c(int i, CharSequence charSequence) {
        int i2;
        this.r = charSequence;
        this.s = i;
        if (charSequence != null) {
            i2 = 0;
        } else {
            i2 = 8;
        }
        this.b.setVisibility(i2);
        e();
    }

    public final void d() {
        if (this.f != null && this.n > 0) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(this.f);
            try {
                bt4 bt4Var = new bt4(yle.Gf, this.w);
                int i = this.h;
                spannableStringBuilder.setSpan(bt4Var, i, this.n + i, 33);
            } catch (Exception unused) {
            }
            TextView textView = this.a;
            textView.setText(oz3.m(spannableStringBuilder, textView.getPaint().getFontMetricsInt(), false, null, 0));
        }
    }

    public final void e() {
        ule uleVar = this.w;
        if (this.r != null) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(this.r);
            try {
                spannableStringBuilder.setSpan(new ndb(yle.Gf, uleVar), 0, this.s, 33);
                spannableStringBuilder.setSpan(new ndb(yle.Ff, uleVar), this.s, this.r.length(), 33);
            } catch (Exception unused) {
            }
            this.b.setText(spannableStringBuilder);
        }
    }

    public TextView getTextView() {
        return this.a;
    }

    @Override
    public final void invalidate() {
        this.a.invalidate();
        super.invalidate();
    }

    @Override
    public final void measureChildWithMargins(View view, int i, int i2, int i3, int i4) {
        if (view == this.b) {
            i2 = y69.v(16.0f, this.a.getMeasuredWidth(), i2);
        }
        super.measureChildWithMargins(view, i, i2, i3, i4);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        if (this.e) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), 1073741825);
        } else {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(nm.M(27.0f), 1073741824));
        }
    }

    public void setEdit(View.OnClickListener onClickListener) {
        TextView textView = this.c;
        textView.setVisibility(0);
        textView.setText(fj6.M0(2131751180, null));
        textView.setOnClickListener(onClickListener);
    }

    public void setHeaderOnClick(View.OnClickListener onClickListener) {
        this.a.setOnClickListener(onClickListener);
    }

    public void setOnIconClickListener(View.OnClickListener onClickListener) {
        this.d.setOnClickListener(onClickListener);
    }

    public void setTitleColor(int i) {
        this.a.setTextColor(i);
    }
}
