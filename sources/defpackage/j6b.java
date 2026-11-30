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
public final class j6b extends FrameLayout {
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
    public final kqb w;

    public j6b(Context context, boolean z, boolean z2, kqb kqbVar, boolean z3) {
        super(context);
        jrb M;
        float f;
        float f2;
        ViewGroup.LayoutParams d;
        jrb M2;
        int p1;
        int i;
        jrb K;
        jrb K2;
        jrb M3;
        ViewGroup.LayoutParams d2;
        jrb M4;
        float f3;
        ViewGroup.LayoutParams d3;
        float f4;
        float f5;
        float f6;
        this.w = kqbVar;
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(17);
        TextView textView = new TextView(context);
        this.a = textView;
        if (z3) {
            M = nrb.g(pqb.Nl, 153);
        } else {
            M = nrb.M(pqb.Lf);
        }
        nrb.Y(textView, M, kqbVar);
        textView.setTextSize(1, 15.0f);
        textView.setTypeface(gl.o());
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
            d = que.i(-2.0f, -2.0f, 8388659, f5, 5.0f, f6, 0.0f);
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
            d = que.d(-2, -2.0f, 51, f, 5.0f, f2, 0.0f);
        }
        addView(linearLayout, d);
        TextView m = km8.m(linearLayout, textView, que.p(-2, -2, 1.0f, 16), context);
        this.c = m;
        if (z3) {
            M2 = nrb.g(pqb.Nl, 153);
        } else {
            M2 = nrb.M(pqb.Lf);
        }
        nrb.Y(m, M2, kqbVar);
        m.setTextSize(1, 11.0f);
        m.setTypeface(gl.o());
        m.setEllipsize(truncateAt);
        m.setPadding(gl.M(6.0f), 0, gl.M(6.33f), 0);
        int M5 = gl.M(9.0f);
        if (z3) {
            int i2 = pqb.Nl;
            i = en2.o(pqb.v0(i2, kqbVar), 12);
            p1 = en2.o(pqb.v0(i2, kqbVar), 20);
        } else {
            int i3 = pqb.Lf;
            int p12 = pqb.p1(0.1f, pqb.v0(i3, kqbVar));
            p1 = pqb.p1(0.24f, pqb.v0(i3, kqbVar));
            i = p12;
        }
        hf0 i0 = pqb.i0(M5, M5, M5, M5, i, p1, p1);
        if (z3) {
            int i4 = pqb.Nl;
            K = nrb.g(i4, 12);
            K2 = nrb.g(i4, 20);
        } else {
            int i5 = pqb.Lf;
            K = nrb.K(0.1f, i5);
            K2 = nrb.K(0.24f, i5);
        }
        m.setBackground(i0);
        nrb.j(m, i0, K, K2, kqbVar);
        m.setGravity(17);
        m.setSingleLine(true);
        g1f.a(m);
        linearLayout.addView(m, que.q(-2, -2, 0.0f, 16, 5, 1, 0, 0));
        m.setVisibility(8);
        TextView textView2 = new TextView(context);
        this.b = textView2;
        if (z3) {
            M3 = nrb.g(pqb.Nl, 153);
        } else {
            M3 = nrb.M(pqb.Lf);
        }
        nrb.Y(textView2, M3, kqbVar);
        textView2.setTextSize(1, 12.0f);
        textView2.setEllipsize(truncateAt);
        textView2.setSingleLine(true);
        textView2.setVisibility(4);
        if (z2) {
            d2 = que.i(-2.0f, -2.0f, 8388661, 12.0f, 6.0f, 17.0f, 0.0f);
        } else {
            d2 = que.d(-2, -2.0f, 53, 12.0f, 6.0f, 17.0f, 0.0f);
        }
        addView(textView2, d2);
        ImageView imageView = new ImageView(context);
        this.d = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        if (z3) {
            M4 = nrb.g(pqb.Nl, 153);
        } else {
            M4 = nrb.M(pqb.Nf);
        }
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        int i6 = M4.a;
        int i7 = M4.b;
        byte b = M4.c;
        float f7 = M4.d;
        int P = nrb.P(i6, i7, b, f7, kqbVar);
        PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(P, mode);
        imageView.setColorFilter(porterDuffColorFilter);
        nrb.N(imageView, 5, i6, i7, b, f7, kqbVar, P, porterDuffColorFilter).h = mode;
        int i8 = pqb.i6;
        hf0 f0 = pqb.f0(pqb.v0(i8, kqbVar), 3, -1);
        jrb M6 = nrb.M(i8);
        imageView.setBackground(f0);
        nrb.j(imageView, f0, null, M6, kqbVar);
        if (z2) {
            if (z) {
                f4 = 0.0f;
            } else {
                f4 = 10.0f;
            }
            d3 = que.i(24.0f, 24.0f, 8388661, 0.0f, 0.0f, f4, 0.0f);
        } else {
            if (z) {
                f3 = 0.0f;
            } else {
                f3 = 10.0f;
            }
            d3 = que.d(24, 24.0f, 53, 0.0f, 0.0f, f3, 0.0f);
        }
        imageView.setTranslationY(gl.M(4.0f));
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
                textView.setText(yv3.m(charSequence, textView.getPaint().getFontMetricsInt(), false, null, 0));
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
                fp4 fp4Var = new fp4(pqb.Mf, this.w);
                int i = this.h;
                spannableStringBuilder.setSpan(fp4Var, i, this.n + i, 33);
            } catch (Exception unused) {
            }
            TextView textView = this.a;
            textView.setText(yv3.m(spannableStringBuilder, textView.getPaint().getFontMetricsInt(), false, null, 0));
        }
    }

    public final void e() {
        kqb kqbVar = this.w;
        if (this.r != null) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(this.r);
            try {
                spannableStringBuilder.setSpan(new i6b(pqb.Mf, kqbVar), 0, this.s, 33);
                spannableStringBuilder.setSpan(new i6b(pqb.Lf, kqbVar), this.s, this.r.length(), 33);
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
            i2 = ck9.w(16.0f, this.a.getMeasuredWidth(), i2);
        }
        super.measureChildWithMargins(view, i, i2, i3, i4);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        if (this.e) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), 1073741825);
        } else {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(gl.M(27.0f), 1073741824));
        }
    }

    public void setEdit(View.OnClickListener onClickListener) {
        TextView textView = this.c;
        textView.setVisibility(0);
        textView.setText(sc6.M0(2131751214, null));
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
