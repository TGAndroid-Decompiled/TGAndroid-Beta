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
public final class cf6 extends FrameLayout implements tz5 {
    public final xxa E;
    public final TextView F;
    public final TextView G;
    public final wo2[] H;
    public final wo2[] I;
    public int J;
    public ValueAnimator K;
    public hf6 L;
    public final Paint M;
    public boolean a;
    public boolean b;
    public final int c;
    public final boolean d;
    public Drawable e;
    public float f;
    public final ye6 h;
    public final LinearLayout n;
    public final xxa r;
    public final xxa s;
    public CharSequence w;
    public final lf0 x;
    public final zc0 y;

    public cf6(int i, Context context, boolean z) {
        super(context);
        this.a = false;
        this.b = true;
        this.f = 0.5f;
        this.H = new wo2[1];
        this.I = new wo2[1];
        this.M = new Paint(1);
        this.c = i;
        this.d = z;
        ye6 ye6Var = new ye6(this, context);
        this.h = ye6Var;
        ye6Var.setOrientation(0);
        addView(ye6Var, b1f.d(-2, -2.0f, 51, 0.0f, 0.5f, 0.0f, 0.5f));
        this.y = new zc0((ewb) null);
        lf0 lf0Var = new lf0(context);
        this.x = lf0Var;
        lf0Var.setRoundRadius(am.M(11.0f));
        ye6Var.addView(lf0Var, b1f.q(22, 22, 0.0f, 51, 3, 2, 3, 2));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        ye6Var.addView(linearLayout, b1f.q(-2, -2, 1.0f, 51, 4, 3, 7, 3));
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.n = linearLayout2;
        linearLayout2.setOrientation(0);
        linearLayout2.setVisibility(8);
        linearLayout.addView(linearLayout2, b1f.o(-2, -2));
        xxa xxaVar = new xxa(context);
        this.r = xxaVar;
        xxaVar.setTextColor(-1);
        xxaVar.setTextSize(1, 14.0f);
        xxaVar.setGravity(3);
        xxaVar.setTypeface(am.o());
        linearLayout2.addView(xxaVar, b1f.q(-2, -2, 1.0f, 51, 0, 0, 16, 0));
        xxa xxaVar2 = new xxa(context);
        this.s = xxaVar2;
        xxaVar2.setTextColor(jwb.r1(0.55f, -1));
        xxaVar2.setTextSize(1, 12.0f);
        xxaVar2.setGravity(5);
        linearLayout2.addView(xxaVar2, b1f.q(-2, -2, 0.0f, 53, 0, 0, 0, 0));
        xxa xxaVar3 = new xxa(context);
        this.E = xxaVar3;
        xxaVar3.setTextColor(-1);
        xxaVar3.setTextSize(1, 14.0f);
        xxaVar3.setShadowLayer(am.M(2.5f), 0.0f, am.M(1.5f), jwb.r1(0.6f, -16777216));
        ru7.i(xxaVar3);
        linearLayout.addView(xxaVar3, b1f.o(-2, -2));
        TextView textView = new TextView(context);
        this.F = textView;
        textView.setTextColor(-1);
        textView.setTextSize(1, 11.0f);
        textView.setPadding(am.M(4.66f), 0, am.M(4.66f), 0);
        textView.setVisibility(8);
        ye6Var.addView(textView, b1f.q(-2, 16, 0.0f, 21, -3, 0, 6, 0));
        TextView textView2 = new TextView(context);
        this.G = textView2;
        textView2.setTextColor(-1);
        textView2.setAlpha(0.65f);
        textView2.setTextSize(1, 11.0f);
        textView2.setVisibility(8);
        ye6Var.addView(textView2, b1f.q(-2, -2, 0.0f, 85, 0, 3, 10, 0));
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
        hf6 hf6Var = this.L;
        if (hf6Var != null && this.e != null) {
            this.J = hf6Var.a;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.K = ofFloat;
            ofFloat.addUpdateListener(new ue6(this, (byte) 1));
            this.K.addListener(new ax4(this, (byte) 19));
            this.K.setDuration(350L);
            this.K.setInterpolator(r63.h);
            this.K.start();
        }
    }

    @Override
    public final void d(RectF rectF) {
        rectF.set(0.0f, 0.0f, getWidth(), getHeight());
    }

    @Override
    public final void e(Canvas canvas, float f) {
        ye6 ye6Var = this.h;
        if (ye6Var.getBackground() == null) {
            int r1 = jwb.r1(f * 0.5f, -16777216);
            Paint paint = this.M;
            paint.setColor(r1);
            RectF rectF = am.P;
            rectF.set(ye6Var.getX(), ye6Var.getY(), ye6Var.getX() + ye6Var.getWidth(), ye6Var.getY() + ye6Var.getHeight());
            canvas.drawRoundRect(rectF, am.M(13.0f), am.M(13.0f), paint);
        }
        draw(canvas);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        setPivotX(0.0f);
        setPivotY(getMeasuredHeight());
    }

    public void set(hf6 hf6Var) {
        ValueAnimator valueAnimator;
        String str;
        boolean z;
        int i;
        String str2;
        int i2;
        boolean z2;
        int i3;
        CharSequence subSequence;
        int i4;
        this.L = hf6Var;
        ye6 ye6Var = this.h;
        if ((hf6Var == null || this.J != hf6Var.a) && (valueAnimator = this.K) != null) {
            valueAnimator.cancel();
            this.K = null;
            Drawable drawable = this.e;
            if (drawable != null) {
                drawable.setAlpha((int) (this.f * 255.0f));
                ye6Var.invalidate();
            }
        }
        int i5 = (hf6Var.c > 0L ? 1 : (hf6Var.c == 0L ? 0 : -1));
        lf0 lf0Var = this.x;
        zc0 zc0Var = this.y;
        int i6 = this.c;
        if (i5 >= 0) {
            TLRPC.User X1 = li7.s1(i6).X1(Long.valueOf(hf6Var.c));
            zc0Var.q(X1);
            lf0Var.g(X1, zc0Var);
            str = rjc.l(X1);
        } else {
            TLRPC.Chat M0 = li7.s1(i6).M0(Long.valueOf(-hf6Var.c));
            zc0Var.p(M0);
            lf0Var.g(M0, zc0Var);
            if (M0 == null) {
                str = "";
            } else {
                str = M0.title;
            }
        }
        int b = ql5.b(i6, (int) hf6Var.g, 3);
        int b2 = ql5.b(i6, (int) hf6Var.g, 4);
        int b3 = ql5.b(i6, (int) hf6Var.g, 5);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        boolean z3 = hf6Var.b;
        String str3 = " ";
        boolean z4 = this.d;
        float f = 1.0f;
        xxa xxaVar = this.E;
        if (z3 && hf6Var.g <= 0) {
            z = z4;
        } else {
            if (hf6Var.h > 0) {
                spannableStringBuilder.append((CharSequence) ("#" + hf6Var.h));
                z = z4;
                wo2 wo2Var = new wo2(0, new of1(getContext(), hf6Var.h));
                wo2Var.s = am.M(1.0f);
                spannableStringBuilder.setSpan(wo2Var, 0, spannableStringBuilder.length(), 33);
                spannableStringBuilder.append((CharSequence) "\u2009");
            } else {
                z = z4;
            }
            spannableStringBuilder.append(TextUtils.ellipsize(str, xxaVar.getPaint(), am.M(100.0f), TextUtils.TruncateAt.END));
            if (z) {
                i = 33;
                spannableStringBuilder.setSpan(new af6(), 0, spannableStringBuilder.length(), 33);
            } else {
                i = 33;
            }
            spannableStringBuilder.setSpan(new dgc(am.o()), 0, spannableStringBuilder.length(), i);
            spannableStringBuilder.append((CharSequence) " ");
        }
        int b4 = ql5.b(i6, (int) hf6Var.g, 1);
        int b5 = ql5.b(i6, (int) hf6Var.g, 2);
        TLRPC.TL_textWithEntities tL_textWithEntities = hf6Var.f;
        if (tL_textWithEntities == null) {
            str2 = " ";
            this.w = "";
        } else {
            CharSequence j0 = ca7.j0(tL_textWithEntities, false, false, xxaVar.getPaint());
            this.w = j0;
            Typeface typeface = am.a;
            if (j0 == null) {
                str2 = " ";
                subSequence = null;
            } else {
                int length = j0.length();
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
            if (subSequence.length() > b4 && !hf6Var.b) {
                i4 = 0;
                this.w = this.w.subSequence(0, b4);
            } else {
                i4 = 0;
            }
            CharSequence charSequence = this.w;
            if (charSequence instanceof Spannable) {
                Spannable spannable = (Spannable) charSequence;
                an[] anVarArr = (an[]) spannable.getSpans(i4, charSequence.length(), an.class);
                xx3[] xx3VarArr = (xx3[]) spannable.getSpans(i4, this.w.length(), xx3.class);
                if (anVarArr.length + xx3VarArr.length > b5 && !hf6Var.b) {
                    ArrayList arrayList = new ArrayList();
                    int i9 = 0;
                    while (i9 < anVarArr.length) {
                        an[] anVarArr2 = anVarArr;
                        int i10 = i9;
                        arrayList.add(new Pair(Integer.valueOf(spannable.getSpanStart(anVarArr2[i9])), Integer.valueOf(spannable.getSpanEnd(anVarArr2[i10]))));
                        i9 = i10 + 1;
                        anVarArr = anVarArr2;
                    }
                    int i11 = 0;
                    while (i11 < xx3VarArr.length) {
                        int i12 = i11;
                        arrayList.add(new Pair(Integer.valueOf(spannable.getSpanStart(xx3VarArr[i11])), Integer.valueOf(spannable.getSpanEnd(xx3VarArr[i12]))));
                        i11 = i12 + 1;
                    }
                    Collections.sort(arrayList, new ve6((byte) 1));
                    if (!(this.w instanceof SpannableStringBuilder)) {
                        this.w = new SpannableStringBuilder(this.w);
                    }
                    for (int size = arrayList.size() - 1; size >= b5; size--) {
                        Pair pair = (Pair) arrayList.get(size);
                        ((SpannableStringBuilder) this.w).replace(((Integer) pair.first).intValue(), ((Integer) pair.second).intValue(), (CharSequence) "");
                    }
                }
            }
            if (!hf6Var.b) {
                this.w = am.M2(this.w);
            }
            spannableStringBuilder.append(this.w);
        }
        xxaVar.setText(ay3.m(spannableStringBuilder, xxaVar.getPaint().getFontMetricsInt(), false, null, 0));
        this.e = null;
        if (hf6Var.b && hf6Var.g <= 0) {
            i2 = 0;
        } else {
            i2 = 8;
        }
        this.n.setVisibility(i2);
        long j = hf6Var.g;
        int i13 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        TextView textView = this.G;
        TextView textView2 = this.F;
        if (i13 > 0) {
            if (j >= 250) {
                z2 = true;
            } else {
                z2 = false;
            }
            this.a = z2;
            ye6Var.setWillNotDraw(!z2);
            ye6Var.invalidate();
            xxaVar.setShadowLayer(0.0f, 0.0f, 0.0f, 0);
            int M = am.M(13.0f);
            int i14 = jwb.a;
            GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.RIGHT_LEFT, new int[]{b, b2});
            gradientDrawable.setShape(0);
            gradientDrawable.setCornerRadius(M);
            this.e = gradientDrawable;
            ye6Var.setBackground(gradientDrawable);
            Drawable drawable2 = this.e;
            if (!z) {
                f = 0.65f;
            }
            float f2 = f;
            this.f = f2;
            drawable2.setAlpha((int) (f2 * 255.0f));
            if (!hf6Var.e) {
                textView.setVisibility(0);
                textView.setText(t7b.Z0(false, "⭐️ ".concat(jh6.E(hf6Var.g, ',')), 0.75f, this.I, 0.0f, 1.0f));
                textView2.setVisibility(8);
                textView2.setText("");
            } else {
                textView.setVisibility(8);
                textView.setText("");
                textView2.setVisibility(0);
                textView2.setBackground(jwb.b0(am.M(13.0f), jwb.r1(0.25f, b3)));
                textView2.setText(t7b.Z0(false, "⭐️ ".concat(jh6.E(hf6Var.g, ',')), 0.75f, this.H, am.M(0.66f), 1.0f));
                wo2 wo2Var2 = this.H[0];
                if (wo2Var2 != null) {
                    wo2Var2.a = this.b;
                }
            }
        } else if (hf6Var.b) {
            this.a = false;
            ye6Var.setWillNotDraw(true);
            ShapeDrawable b0 = jwb.b0(am.M(13.0f), -16777216);
            this.e = b0;
            ye6Var.setBackground(b0);
            Drawable drawable3 = this.e;
            this.f = 0.5f;
            drawable3.setAlpha(127);
            xxaVar.setShadowLayer(0.0f, 0.0f, 0.0f, 0);
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
            spannableStringBuilder2.append((CharSequence) fi3.k(i6, hf6Var.c));
            spannableStringBuilder2.append((CharSequence) str2);
            int length2 = spannableStringBuilder2.length();
            spannableStringBuilder2.append((CharSequence) jh6.M0(2131748552, null));
            spannableStringBuilder2.setSpan(new ze6((byte) 0), length2, spannableStringBuilder2.length(), 33);
            this.r.setText(spannableStringBuilder2);
            this.s.setText(jh6.M0(2131748555, null));
            textView.setVisibility(8);
            textView2.setVisibility(8);
        } else {
            this.a = false;
            ye6Var.setWillNotDraw(true);
            xxaVar.setShadowLayer(am.M(2.5f), 0.0f, am.M(1.5f), jwb.r1(0.6f, -16777216));
            this.e = null;
            ye6Var.setBackground(null);
            textView.setVisibility(8);
            textView2.setVisibility(8);
        }
        ye6Var.invalidate();
    }

    public void setDrawStar(boolean z) {
        this.b = z;
        wo2 wo2Var = this.H[0];
        if (wo2Var != null && wo2Var.a != z) {
            wo2Var.a = z;
            this.F.invalidate();
        }
    }

    @Override
    public void setScrimHidden(boolean z) {
        ah4.a(this, z);
    }
}
