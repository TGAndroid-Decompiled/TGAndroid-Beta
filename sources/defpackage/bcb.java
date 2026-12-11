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
public final class bcb extends FrameLayout {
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
    public final ewb w;

    public bcb(Context context, boolean z, boolean z2, ewb ewbVar, boolean z3) {
        super(context);
        dxb M;
        float f;
        float f2;
        ViewGroup.LayoutParams d;
        dxb M2;
        int r1;
        int i;
        dxb K;
        dxb K2;
        dxb M3;
        ViewGroup.LayoutParams d2;
        dxb M4;
        float f3;
        ViewGroup.LayoutParams d3;
        float f4;
        float f5;
        float f6;
        this.w = ewbVar;
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(17);
        TextView textView = new TextView(context);
        this.a = textView;
        if (z3) {
            M = hxb.g(jwb.Ll, 153);
        } else {
            M = hxb.M(jwb.Lf);
        }
        hxb.Y(textView, M, ewbVar);
        textView.setTextSize(1, 15.0f);
        textView.setTypeface(am.o());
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
            d = b1f.i(-2.0f, -2.0f, 8388659, f5, 5.0f, f6, 0.0f);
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
            d = b1f.d(-2, -2.0f, 51, f, 5.0f, f2, 0.0f);
        }
        addView(linearLayout, d);
        TextView m = zr8.m(linearLayout, textView, b1f.p(-2, -2, 1.0f, 16), context);
        this.c = m;
        if (z3) {
            M2 = hxb.g(jwb.Ll, 153);
        } else {
            M2 = hxb.M(jwb.Lf);
        }
        hxb.Y(m, M2, ewbVar);
        m.setTextSize(1, 11.0f);
        m.setTypeface(am.o());
        m.setEllipsize(truncateAt);
        m.setPadding(am.M(6.0f), 0, am.M(6.33f), 0);
        int M5 = am.M(9.0f);
        if (z3) {
            int i2 = jwb.Ll;
            i = vo2.o(jwb.w0(i2, ewbVar), 12);
            r1 = vo2.o(jwb.w0(i2, ewbVar), 20);
        } else {
            int i3 = jwb.Lf;
            int r12 = jwb.r1(0.1f, jwb.w0(i3, ewbVar));
            r1 = jwb.r1(0.24f, jwb.w0(i3, ewbVar));
            i = r12;
        }
        pg0 i0 = jwb.i0(M5, M5, M5, M5, i, r1, r1);
        if (z3) {
            int i4 = jwb.Ll;
            K = hxb.g(i4, 12);
            K2 = hxb.g(i4, 20);
        } else {
            int i5 = jwb.Lf;
            K = hxb.K(0.1f, i5);
            K2 = hxb.K(0.24f, i5);
        }
        m.setBackground(i0);
        hxb.j(m, i0, K, K2, ewbVar);
        m.setGravity(17);
        m.setSingleLine(true);
        n7f.a(m);
        linearLayout.addView(m, b1f.q(-2, -2, 0.0f, 16, 5, 1, 0, 0));
        m.setVisibility(8);
        TextView textView2 = new TextView(context);
        this.b = textView2;
        if (z3) {
            M3 = hxb.g(jwb.Ll, 153);
        } else {
            M3 = hxb.M(jwb.Lf);
        }
        hxb.Y(textView2, M3, ewbVar);
        textView2.setTextSize(1, 12.0f);
        textView2.setEllipsize(truncateAt);
        textView2.setSingleLine(true);
        textView2.setVisibility(4);
        if (z2) {
            d2 = b1f.i(-2.0f, -2.0f, 8388661, 12.0f, 6.0f, 17.0f, 0.0f);
        } else {
            d2 = b1f.d(-2, -2.0f, 53, 12.0f, 6.0f, 17.0f, 0.0f);
        }
        addView(textView2, d2);
        ImageView imageView = new ImageView(context);
        this.d = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        if (z3) {
            M4 = hxb.g(jwb.Ll, 153);
        } else {
            M4 = hxb.M(jwb.Nf);
        }
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        int i6 = M4.a;
        int i7 = M4.b;
        byte b = M4.c;
        float f7 = M4.d;
        int P = hxb.P(i6, i7, b, f7, ewbVar);
        PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(P, mode);
        imageView.setColorFilter(porterDuffColorFilter);
        hxb.N(imageView, 5, i6, i7, b, f7, ewbVar, P, porterDuffColorFilter).h = mode;
        int i8 = jwb.i6;
        pg0 f0 = jwb.f0(jwb.w0(i8, ewbVar), 3, -1);
        dxb M6 = hxb.M(i8);
        imageView.setBackground(f0);
        hxb.j(imageView, f0, null, M6, ewbVar);
        if (z2) {
            if (z) {
                f4 = 0.0f;
            } else {
                f4 = 10.0f;
            }
            d3 = b1f.i(24.0f, 24.0f, 8388661, 0.0f, 0.0f, f4, 0.0f);
        } else {
            if (z) {
                f3 = 0.0f;
            } else {
                f3 = 10.0f;
            }
            d3 = b1f.d(24, 24.0f, 53, 0.0f, 0.0f, f3, 0.0f);
        }
        imageView.setTranslationY(am.M(4.0f));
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
                textView.setText(ay3.m(charSequence, textView.getPaint().getFontMetricsInt(), false, null, 0));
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
                pr4 pr4Var = new pr4(jwb.Mf, this.w);
                int i = this.h;
                spannableStringBuilder.setSpan(pr4Var, i, this.n + i, 33);
            } catch (Exception unused) {
            }
            TextView textView = this.a;
            textView.setText(ay3.m(spannableStringBuilder, textView.getPaint().getFontMetricsInt(), false, null, 0));
        }
    }

    public final void e() {
        ewb ewbVar = this.w;
        if (this.r != null) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(this.r);
            try {
                spannableStringBuilder.setSpan(new acb(jwb.Mf, ewbVar), 0, this.s, 33);
                spannableStringBuilder.setSpan(new acb(jwb.Lf, ewbVar), this.s, this.r.length(), 33);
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
            i2 = gp9.w(16.0f, this.a.getMeasuredWidth(), i2);
        }
        super.measureChildWithMargins(view, i, i2, i3, i4);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        if (this.e) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), 1073741825);
        } else {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(am.M(27.0f), 1073741824));
        }
    }

    public void setEdit(View.OnClickListener onClickListener) {
        TextView textView = this.c;
        textView.setVisibility(0);
        textView.setText(jh6.M0(2131751216, null));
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
