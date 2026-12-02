package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.text.Spannable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.util.Pair;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Collections;
import org.telegram.tgnet.TLRPC;
public final class id6 extends FrameLayout implements by5 {
    public final lva E;
    public final TextView F;
    public final TextView G;
    public final mo2[] H;
    public final mo2[] I;
    public int J;
    public ValueAnimator K;
    public nd6 L;
    public final Paint M;
    public boolean a;
    public boolean b;
    public final int c;
    public final boolean d;
    public Drawable e;
    public float f;
    public final ed6 h;
    public final LinearLayout n;
    public final lva r;
    public final lva s;
    public CharSequence w;
    public final af0 x;
    public final oc0 y;

    public id6(int i, Context context, boolean z) {
        super(context);
        this.a = false;
        this.b = true;
        this.f = 0.5f;
        this.H = new mo2[1];
        this.I = new mo2[1];
        this.M = new Paint(1);
        this.c = i;
        this.d = z;
        ed6 ed6Var = new ed6(this, context);
        this.h = ed6Var;
        ed6Var.setOrientation(0);
        addView(ed6Var, tye.d(-2, -2.0f, 51, 0.0f, 0.5f, 0.0f, 0.5f));
        this.y = new oc0((stb) null);
        af0 af0Var = new af0(context);
        this.x = af0Var;
        af0Var.setRoundRadius(ol.M(11.0f));
        ed6Var.addView(af0Var, tye.q(22, 22, 0.0f, 51, 3, 2, 3, 2));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        ed6Var.addView(linearLayout, tye.q(-2, -2, 1.0f, 51, 4, 3, 7, 3));
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.n = linearLayout2;
        linearLayout2.setOrientation(0);
        linearLayout2.setVisibility(8);
        linearLayout.addView(linearLayout2, tye.o(-2, -2));
        lva lvaVar = new lva(context);
        this.r = lvaVar;
        lvaVar.setTextColor(-1);
        lvaVar.setTextSize(1, 14.0f);
        lvaVar.setGravity(3);
        lvaVar.setTypeface(ol.o());
        linearLayout2.addView(lvaVar, tye.q(-2, -2, 1.0f, 51, 0, 0, 16, 0));
        lva lvaVar2 = new lva(context);
        this.s = lvaVar2;
        lvaVar2.setTextColor(xtb.p1(0.55f, -1));
        lvaVar2.setTextSize(1, 12.0f);
        lvaVar2.setGravity(5);
        linearLayout2.addView(lvaVar2, tye.q(-2, -2, 0.0f, 53, 0, 0, 0, 0));
        lva lvaVar3 = new lva(context);
        this.E = lvaVar3;
        lvaVar3.setTextColor(-1);
        lvaVar3.setTextSize(1, 14.0f);
        lvaVar3.setShadowLayer(ol.M(2.5f), 0.0f, ol.M(1.5f), xtb.p1(0.6f, -16777216));
        es7.i(lvaVar3);
        linearLayout.addView(lvaVar3, tye.o(-2, -2));
        TextView textView = new TextView(context);
        this.F = textView;
        textView.setTextColor(-1);
        textView.setTextSize(1, 11.0f);
        textView.setPadding(ol.M(4.66f), 0, ol.M(4.66f), 0);
        textView.setVisibility(8);
        ed6Var.addView(textView, tye.q(-2, 16, 0.0f, 21, -3, 0, 6, 0));
        TextView textView2 = new TextView(context);
        this.G = textView2;
        textView2.setTextColor(-1);
        textView2.setAlpha(0.65f);
        textView2.setTextSize(1, 11.0f);
        textView2.setVisibility(8);
        ed6Var.addView(textView2, tye.q(-2, -2, 0.0f, 85, 0, 3, 10, 0));
    }

    public final void a() {
        ValueAnimator valueAnimator = this.K;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.K = null;
            Drawable drawable = this.e;
            if (drawable != null) {
                drawable.setAlpha((int) (this.f * 255.0f));
                this.h.invalidate();
            }
        }
        nd6 nd6Var = this.L;
        if (nd6Var != null && this.e != null) {
            this.J = nd6Var.a;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.K = ofFloat;
            ofFloat.addUpdateListener(new yh4(this, (byte) 25));
            this.K.addListener(new ae5(this, (byte) 13));
            this.K.setDuration(350L);
            this.K.setInterpolator(j63.h);
            this.K.start();
        }
    }

    @Override
    public final void e(RectF rectF) {
        rectF.set(0.0f, 0.0f, getWidth(), getHeight());
    }

    @Override
    public final void f(Canvas canvas, float f) {
        ed6 ed6Var = this.h;
        if (ed6Var.getBackground() == null) {
            int p1 = xtb.p1(f * 0.5f, -16777216);
            Paint paint = this.M;
            paint.setColor(p1);
            RectF rectF = ol.P;
            rectF.set(ed6Var.getX(), ed6Var.getY(), ed6Var.getX() + ed6Var.getWidth(), ed6Var.getY() + ed6Var.getHeight());
            canvas.drawRoundRect(rectF, ol.M(13.0f), ol.M(13.0f), paint);
        }
        draw(canvas);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        setPivotX(0.0f);
        setPivotY(getMeasuredHeight());
    }

    public void set(nd6 nd6Var) {
        ValueAnimator valueAnimator;
        String str;
        boolean z;
        int i;
        boolean z2;
        String str2;
        int i2;
        boolean z3;
        int i3;
        CharSequence subSequence;
        int i4;
        this.L = nd6Var;
        ed6 ed6Var = this.h;
        if ((nd6Var == null || this.J != nd6Var.a) && (valueAnimator = this.K) != null) {
            valueAnimator.cancel();
            this.K = null;
            Drawable drawable = this.e;
            if (drawable != null) {
                drawable.setAlpha((int) (this.f * 255.0f));
                ed6Var.invalidate();
            }
        }
        int i5 = (nd6Var.c > 0L ? 1 : (nd6Var.c == 0L ? 0 : -1));
        af0 af0Var = this.x;
        oc0 oc0Var = this.y;
        int i6 = this.c;
        if (i5 >= 0) {
            TLRPC.User X1 = zg7.s1(i6).X1(Long.valueOf(nd6Var.c));
            oc0Var.q(X1);
            af0Var.g(X1, oc0Var);
            str = mhc.l(X1);
        } else {
            TLRPC.Chat M0 = zg7.s1(i6).M0(Long.valueOf(-nd6Var.c));
            oc0Var.p(M0);
            af0Var.g(M0, oc0Var);
            if (M0 == null) {
                str = "";
            } else {
                str = M0.title;
            }
        }
        int b = yj5.b(i6, (int) nd6Var.g, 3);
        int b2 = yj5.b(i6, (int) nd6Var.g, 4);
        int b3 = yj5.b(i6, (int) nd6Var.g, 5);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        boolean z4 = nd6Var.b;
        String str3 = " ";
        boolean z5 = this.d;
        float f = 1.0f;
        lva lvaVar = this.E;
        if (z4 && nd6Var.g <= 0) {
            z = z5;
        } else {
            if (nd6Var.h > 0) {
                spannableStringBuilder.append((CharSequence) ("#" + nd6Var.h));
                z = z5;
                mo2 mo2Var = new mo2(0, new ff1(getContext(), nd6Var.h));
                mo2Var.s = ol.M(1.0f);
                spannableStringBuilder.setSpan(mo2Var, 0, spannableStringBuilder.length(), 33);
                spannableStringBuilder.append((CharSequence) "\u2009");
            } else {
                z = z5;
            }
            spannableStringBuilder.append(TextUtils.ellipsize(str, lvaVar.getPaint(), ol.M(100.0f), TextUtils.TruncateAt.END));
            if (z) {
                i = 33;
                spannableStringBuilder.setSpan(new gd6(), 0, spannableStringBuilder.length(), 33);
            } else {
                i = 33;
            }
            spannableStringBuilder.setSpan(new zdc(ol.o()), 0, spannableStringBuilder.length(), i);
            spannableStringBuilder.append((CharSequence) " ");
        }
        int b4 = yj5.b(i6, (int) nd6Var.g, 1);
        int b5 = yj5.b(i6, (int) nd6Var.g, 2);
        TLRPC.TL_textWithEntities tL_textWithEntities = nd6Var.f;
        if (tL_textWithEntities != null) {
            CharSequence j0 = t87.j0(tL_textWithEntities, false, false, lvaVar.getPaint());
            this.w = j0;
            Typeface typeface = ol.a;
            if (j0 == null) {
                z2 = true;
                str2 = " ";
                subSequence = null;
            } else {
                int length = j0.length();
                z2 = true;
                int i7 = 0;
                while (true) {
                    if (i7 < length) {
                        char charAt = j0.charAt(i7);
                        if (!Character.isWhitespace(charAt)) {
                            i3 = length;
                            if (charAt != 10240 && charAt != 12644 && charAt != 65440) {
                                break;
                            }
                        } else {
                            i3 = length;
                        }
                        i7++;
                        length = i3;
                    } else {
                        i3 = length;
                        break;
                    }
                }
                int i8 = i3;
                while (true) {
                    if (i7 < i8) {
                        char charAt2 = j0.charAt(i8 - 1);
                        if (!Character.isWhitespace(charAt2)) {
                            str2 = str3;
                            if (charAt2 != 10240 && charAt2 != 12644 && charAt2 != 65440) {
                                break;
                            }
                        } else {
                            str2 = str3;
                        }
                        i8--;
                        str3 = str2;
                    } else {
                        str2 = str3;
                        break;
                    }
                }
                if (i7 <= 0 && i8 >= j0.length()) {
                    subSequence = j0;
                } else {
                    subSequence = j0.subSequence(i7, i8);
                }
            }
            this.w = subSequence;
            if (subSequence.length() > b4 && !nd6Var.b) {
                i4 = 0;
                this.w = this.w.subSequence(0, b4);
            } else {
                i4 = 0;
            }
            CharSequence charSequence = this.w;
            if (charSequence instanceof Spannable) {
                Spannable spannable = (Spannable) charSequence;
                om[] omVarArr = (om[]) spannable.getSpans(i4, charSequence.length(), om.class);
                px3[] px3VarArr = (px3[]) spannable.getSpans(i4, this.w.length(), px3.class);
                if (omVarArr.length + px3VarArr.length > b5 && !nd6Var.b) {
                    ArrayList arrayList = new ArrayList();
                    int i9 = 0;
                    while (i9 < omVarArr.length) {
                        om[] omVarArr2 = omVarArr;
                        int i10 = i9;
                        arrayList.add(new Pair(Integer.valueOf(spannable.getSpanStart(omVarArr2[i9])), Integer.valueOf(spannable.getSpanEnd(omVarArr2[i10]))));
                        i9 = i10 + 1;
                        omVarArr = omVarArr2;
                    }
                    int i11 = 0;
                    while (i11 < px3VarArr.length) {
                        int i12 = i11;
                        arrayList.add(new Pair(Integer.valueOf(spannable.getSpanStart(px3VarArr[i11])), Integer.valueOf(spannable.getSpanEnd(px3VarArr[i12]))));
                        i11 = i12 + 1;
                    }
                    Collections.sort(arrayList, new dd6((byte) 0));
                    if (!(this.w instanceof SpannableStringBuilder)) {
                        this.w = new SpannableStringBuilder(this.w);
                    }
                    for (int size = arrayList.size() - 1; size >= b5; size--) {
                        Pair pair = (Pair) arrayList.get(size);
                        ((SpannableStringBuilder) this.w).replace(((Integer) pair.first).intValue(), ((Integer) pair.second).intValue(), (CharSequence) "");
                    }
                }
            }
            if (!nd6Var.b) {
                this.w = ol.K2(this.w);
            }
            spannableStringBuilder.append(this.w);
        } else {
            z2 = true;
            str2 = " ";
            this.w = "";
        }
        lvaVar.setText(sx3.m(spannableStringBuilder, lvaVar.getPaint().getFontMetricsInt(), false, null, 0));
        this.e = null;
        if (nd6Var.b && nd6Var.g <= 0) {
            i2 = 0;
        } else {
            i2 = 8;
        }
        this.n.setVisibility(i2);
        long j = nd6Var.g;
        int i13 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        TextView textView = this.G;
        TextView textView2 = this.F;
        if (i13 > 0) {
            if (j >= 250) {
                z3 = z2;
            } else {
                z3 = false;
            }
            this.a = z3;
            ed6Var.setWillNotDraw(!z3);
            ed6Var.invalidate();
            lvaVar.setShadowLayer(0.0f, 0.0f, 0.0f, 0);
            int M = ol.M(13.0f);
            int i14 = xtb.a;
            GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.RIGHT_LEFT, new int[]{b, b2});
            gradientDrawable.setShape(0);
            gradientDrawable.setCornerRadius(M);
            this.e = gradientDrawable;
            ed6Var.setBackground(gradientDrawable);
            Drawable drawable2 = this.e;
            if (!z) {
                f = 0.65f;
            }
            float f2 = f;
            this.f = f2;
            drawable2.setAlpha((int) (f2 * 255.0f));
            if (!nd6Var.e) {
                textView.setVisibility(0);
                textView.setText(f5b.Y0(false, "⭐️ ".concat(pf6.E(nd6Var.g, ',')), 0.75f, this.I, 0.0f, 1.0f));
                textView2.setVisibility(8);
                textView2.setText("");
            } else {
                textView.setVisibility(8);
                textView.setText("");
                textView2.setVisibility(0);
                textView2.setBackground(xtb.b0(ol.M(13.0f), xtb.p1(0.25f, b3)));
                textView2.setText(f5b.Y0(false, "⭐️ ".concat(pf6.E(nd6Var.g, ',')), 0.75f, this.H, ol.M(0.66f), 1.0f));
                mo2 mo2Var2 = this.H[0];
                if (mo2Var2 != null) {
                    mo2Var2.a = this.b;
                }
            }
        } else if (nd6Var.b) {
            this.a = false;
            ed6Var.setWillNotDraw(z2);
            ShapeDrawable b0 = xtb.b0(ol.M(13.0f), -16777216);
            this.e = b0;
            ed6Var.setBackground(b0);
            Drawable drawable3 = this.e;
            this.f = 0.5f;
            drawable3.setAlpha(127);
            lvaVar.setShadowLayer(0.0f, 0.0f, 0.0f, 0);
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
            spannableStringBuilder2.append((CharSequence) uh3.k(i6, nd6Var.c));
            spannableStringBuilder2.append((CharSequence) str2);
            int length2 = spannableStringBuilder2.length();
            spannableStringBuilder2.append((CharSequence) pf6.M0(2131748568, null));
            spannableStringBuilder2.setSpan(new fd6((byte) 0), length2, spannableStringBuilder2.length(), 33);
            this.r.setText(spannableStringBuilder2);
            this.s.setText(pf6.M0(2131748571, null));
            textView.setVisibility(8);
            textView2.setVisibility(8);
        } else {
            this.a = false;
            ed6Var.setWillNotDraw(true);
            lvaVar.setShadowLayer(ol.M(2.5f), 0.0f, ol.M(1.5f), xtb.p1(0.6f, -16777216));
            this.e = null;
            ed6Var.setBackground(null);
            textView.setVisibility(8);
            textView2.setVisibility(8);
        }
        ed6Var.invalidate();
    }

    public void setDrawStar(boolean z) {
        this.b = z;
        mo2 mo2Var = this.H[0];
        if (mo2Var != null && mo2Var.a != z) {
            mo2Var.a = z;
            this.F.invalidate();
        }
    }

    @Override
    public void setScrimHidden(boolean z) {
        jg4.a(this, z);
    }
}
