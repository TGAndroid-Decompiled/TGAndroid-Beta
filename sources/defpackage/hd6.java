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
public final class hd6 extends FrameLayout implements ay5 {
    public final kva E;
    public final TextView F;
    public final TextView G;
    public final mo2[] H;
    public final mo2[] I;
    public int J;
    public ValueAnimator K;
    public md6 L;
    public final Paint M;
    public boolean a;
    public boolean b;
    public final int c;
    public final boolean d;
    public Drawable e;
    public float f;
    public final dd6 h;
    public final LinearLayout n;
    public final kva r;
    public final kva s;
    public CharSequence w;
    public final af0 x;
    public final oc0 y;

    public hd6(int i, Context context, boolean z) {
        super(context);
        this.a = false;
        this.b = true;
        this.f = 0.5f;
        this.H = new mo2[1];
        this.I = new mo2[1];
        this.M = new Paint(1);
        this.c = i;
        this.d = z;
        dd6 dd6Var = new dd6(this, context);
        this.h = dd6Var;
        dd6Var.setOrientation(0);
        addView(dd6Var, sye.d(-2, -2.0f, 51, 0.0f, 0.5f, 0.0f, 0.5f));
        this.y = new oc0((rtb) null);
        af0 af0Var = new af0(context);
        this.x = af0Var;
        af0Var.setRoundRadius(ol.M(11.0f));
        dd6Var.addView(af0Var, sye.q(22, 22, 0.0f, 51, 3, 2, 3, 2));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        dd6Var.addView(linearLayout, sye.q(-2, -2, 1.0f, 51, 4, 3, 7, 3));
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.n = linearLayout2;
        linearLayout2.setOrientation(0);
        linearLayout2.setVisibility(8);
        linearLayout.addView(linearLayout2, sye.o(-2, -2));
        kva kvaVar = new kva(context);
        this.r = kvaVar;
        kvaVar.setTextColor(-1);
        kvaVar.setTextSize(1, 14.0f);
        kvaVar.setGravity(3);
        kvaVar.setTypeface(ol.o());
        linearLayout2.addView(kvaVar, sye.q(-2, -2, 1.0f, 51, 0, 0, 16, 0));
        kva kvaVar2 = new kva(context);
        this.s = kvaVar2;
        kvaVar2.setTextColor(wtb.p1(0.55f, -1));
        kvaVar2.setTextSize(1, 12.0f);
        kvaVar2.setGravity(5);
        linearLayout2.addView(kvaVar2, sye.q(-2, -2, 0.0f, 53, 0, 0, 0, 0));
        kva kvaVar3 = new kva(context);
        this.E = kvaVar3;
        kvaVar3.setTextColor(-1);
        kvaVar3.setTextSize(1, 14.0f);
        kvaVar3.setShadowLayer(ol.M(2.5f), 0.0f, ol.M(1.5f), wtb.p1(0.6f, -16777216));
        ds7.i(kvaVar3);
        linearLayout.addView(kvaVar3, sye.o(-2, -2));
        TextView textView = new TextView(context);
        this.F = textView;
        textView.setTextColor(-1);
        textView.setTextSize(1, 11.0f);
        textView.setPadding(ol.M(4.66f), 0, ol.M(4.66f), 0);
        textView.setVisibility(8);
        dd6Var.addView(textView, sye.q(-2, 16, 0.0f, 21, -3, 0, 6, 0));
        TextView textView2 = new TextView(context);
        this.G = textView2;
        textView2.setTextColor(-1);
        textView2.setAlpha(0.65f);
        textView2.setTextSize(1, 11.0f);
        textView2.setVisibility(8);
        dd6Var.addView(textView2, sye.q(-2, -2, 0.0f, 85, 0, 3, 10, 0));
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
        md6 md6Var = this.L;
        if (md6Var != null && this.e != null) {
            this.J = md6Var.a;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.K = ofFloat;
            ofFloat.addUpdateListener(new xh4(this, (byte) 25));
            this.K.addListener(new zd5(this, (byte) 13));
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
        dd6 dd6Var = this.h;
        if (dd6Var.getBackground() == null) {
            int p1 = wtb.p1(f * 0.5f, -16777216);
            Paint paint = this.M;
            paint.setColor(p1);
            RectF rectF = ol.P;
            rectF.set(dd6Var.getX(), dd6Var.getY(), dd6Var.getX() + dd6Var.getWidth(), dd6Var.getY() + dd6Var.getHeight());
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

    public void set(md6 md6Var) {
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
        this.L = md6Var;
        dd6 dd6Var = this.h;
        if ((md6Var == null || this.J != md6Var.a) && (valueAnimator = this.K) != null) {
            valueAnimator.cancel();
            this.K = null;
            Drawable drawable = this.e;
            if (drawable != null) {
                drawable.setAlpha((int) (this.f * 255.0f));
                dd6Var.invalidate();
            }
        }
        int i5 = (md6Var.c > 0L ? 1 : (md6Var.c == 0L ? 0 : -1));
        af0 af0Var = this.x;
        oc0 oc0Var = this.y;
        int i6 = this.c;
        if (i5 >= 0) {
            TLRPC.User X1 = yg7.s1(i6).X1(Long.valueOf(md6Var.c));
            oc0Var.q(X1);
            af0Var.g(X1, oc0Var);
            str = lhc.l(X1);
        } else {
            TLRPC.Chat M0 = yg7.s1(i6).M0(Long.valueOf(-md6Var.c));
            oc0Var.p(M0);
            af0Var.g(M0, oc0Var);
            if (M0 == null) {
                str = "";
            } else {
                str = M0.title;
            }
        }
        int b = xj5.b(i6, (int) md6Var.g, 3);
        int b2 = xj5.b(i6, (int) md6Var.g, 4);
        int b3 = xj5.b(i6, (int) md6Var.g, 5);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        boolean z4 = md6Var.b;
        String str3 = " ";
        boolean z5 = this.d;
        float f = 1.0f;
        kva kvaVar = this.E;
        if (z4 && md6Var.g <= 0) {
            z = z5;
        } else {
            if (md6Var.h > 0) {
                spannableStringBuilder.append((CharSequence) ("#" + md6Var.h));
                z = z5;
                mo2 mo2Var = new mo2(0, new ff1(getContext(), md6Var.h));
                mo2Var.s = ol.M(1.0f);
                spannableStringBuilder.setSpan(mo2Var, 0, spannableStringBuilder.length(), 33);
                spannableStringBuilder.append((CharSequence) "\u2009");
            } else {
                z = z5;
            }
            spannableStringBuilder.append(TextUtils.ellipsize(str, kvaVar.getPaint(), ol.M(100.0f), TextUtils.TruncateAt.END));
            if (z) {
                i = 33;
                spannableStringBuilder.setSpan(new fd6(), 0, spannableStringBuilder.length(), 33);
            } else {
                i = 33;
            }
            spannableStringBuilder.setSpan(new ydc(ol.o()), 0, spannableStringBuilder.length(), i);
            spannableStringBuilder.append((CharSequence) " ");
        }
        int b4 = xj5.b(i6, (int) md6Var.g, 1);
        int b5 = xj5.b(i6, (int) md6Var.g, 2);
        TLRPC.TL_textWithEntities tL_textWithEntities = md6Var.f;
        if (tL_textWithEntities != null) {
            CharSequence j0 = s87.j0(tL_textWithEntities, false, false, kvaVar.getPaint());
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
            if (subSequence.length() > b4 && !md6Var.b) {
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
                if (omVarArr.length + px3VarArr.length > b5 && !md6Var.b) {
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
                    Collections.sort(arrayList, new cd6((byte) 0));
                    if (!(this.w instanceof SpannableStringBuilder)) {
                        this.w = new SpannableStringBuilder(this.w);
                    }
                    for (int size = arrayList.size() - 1; size >= b5; size--) {
                        Pair pair = (Pair) arrayList.get(size);
                        ((SpannableStringBuilder) this.w).replace(((Integer) pair.first).intValue(), ((Integer) pair.second).intValue(), (CharSequence) "");
                    }
                }
            }
            if (!md6Var.b) {
                this.w = ol.K2(this.w);
            }
            spannableStringBuilder.append(this.w);
        } else {
            z2 = true;
            str2 = " ";
            this.w = "";
        }
        kvaVar.setText(sx3.m(spannableStringBuilder, kvaVar.getPaint().getFontMetricsInt(), false, null, 0));
        this.e = null;
        if (md6Var.b && md6Var.g <= 0) {
            i2 = 0;
        } else {
            i2 = 8;
        }
        this.n.setVisibility(i2);
        long j = md6Var.g;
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
            dd6Var.setWillNotDraw(!z3);
            dd6Var.invalidate();
            kvaVar.setShadowLayer(0.0f, 0.0f, 0.0f, 0);
            int M = ol.M(13.0f);
            int i14 = wtb.a;
            GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.RIGHT_LEFT, new int[]{b, b2});
            gradientDrawable.setShape(0);
            gradientDrawable.setCornerRadius(M);
            this.e = gradientDrawable;
            dd6Var.setBackground(gradientDrawable);
            Drawable drawable2 = this.e;
            if (!z) {
                f = 0.65f;
            }
            float f2 = f;
            this.f = f2;
            drawable2.setAlpha((int) (f2 * 255.0f));
            if (!md6Var.e) {
                textView.setVisibility(0);
                textView.setText(e5b.Y0(false, "⭐️ ".concat(of6.E(md6Var.g, ',')), 0.75f, this.I, 0.0f, 1.0f));
                textView2.setVisibility(8);
                textView2.setText("");
            } else {
                textView.setVisibility(8);
                textView.setText("");
                textView2.setVisibility(0);
                textView2.setBackground(wtb.b0(ol.M(13.0f), wtb.p1(0.25f, b3)));
                textView2.setText(e5b.Y0(false, "⭐️ ".concat(of6.E(md6Var.g, ',')), 0.75f, this.H, ol.M(0.66f), 1.0f));
                mo2 mo2Var2 = this.H[0];
                if (mo2Var2 != null) {
                    mo2Var2.a = this.b;
                }
            }
        } else if (md6Var.b) {
            this.a = false;
            dd6Var.setWillNotDraw(z2);
            ShapeDrawable b0 = wtb.b0(ol.M(13.0f), -16777216);
            this.e = b0;
            dd6Var.setBackground(b0);
            Drawable drawable3 = this.e;
            this.f = 0.5f;
            drawable3.setAlpha(127);
            kvaVar.setShadowLayer(0.0f, 0.0f, 0.0f, 0);
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
            spannableStringBuilder2.append((CharSequence) uh3.k(i6, md6Var.c));
            spannableStringBuilder2.append((CharSequence) str2);
            int length2 = spannableStringBuilder2.length();
            spannableStringBuilder2.append((CharSequence) of6.M0(2131748568, null));
            spannableStringBuilder2.setSpan(new ed6((byte) 0), length2, spannableStringBuilder2.length(), 33);
            this.r.setText(spannableStringBuilder2);
            this.s.setText(of6.M0(2131748571, null));
            textView.setVisibility(8);
            textView2.setVisibility(8);
        } else {
            this.a = false;
            dd6Var.setWillNotDraw(true);
            kvaVar.setShadowLayer(ol.M(2.5f), 0.0f, ol.M(1.5f), wtb.p1(0.6f, -16777216));
            this.e = null;
            dd6Var.setBackground(null);
            textView.setVisibility(8);
            textView2.setVisibility(8);
        }
        dd6Var.invalidate();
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
        ig4.a(this, z);
    }
}
