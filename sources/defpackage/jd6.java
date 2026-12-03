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
public final class jd6 extends FrameLayout implements cy5 {
    public final lva E;
    public final TextView F;
    public final TextView G;
    public final no2[] H;
    public final no2[] I;
    public int J;
    public ValueAnimator K;
    public od6 L;
    public final Paint M;
    public boolean a;
    public boolean b;
    public final int c;
    public final boolean d;
    public Drawable e;
    public float f;
    public final fd6 h;
    public final LinearLayout n;
    public final lva r;
    public final lva s;
    public CharSequence w;
    public final bf0 x;
    public final pc0 y;

    public jd6(int i, Context context, boolean z) {
        super(context);
        this.a = false;
        this.b = true;
        this.f = 0.5f;
        this.H = new no2[1];
        this.I = new no2[1];
        this.M = new Paint(1);
        this.c = i;
        this.d = z;
        fd6 fd6Var = new fd6(this, context);
        this.h = fd6Var;
        fd6Var.setOrientation(0);
        addView(fd6Var, sye.d(-2, -2.0f, 51, 0.0f, 0.5f, 0.0f, 0.5f));
        this.y = new pc0((stb) null);
        bf0 bf0Var = new bf0(context);
        this.x = bf0Var;
        bf0Var.setRoundRadius(pl.M(11.0f));
        fd6Var.addView(bf0Var, sye.q(22, 22, 0.0f, 51, 3, 2, 3, 2));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        fd6Var.addView(linearLayout, sye.q(-2, -2, 1.0f, 51, 4, 3, 7, 3));
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.n = linearLayout2;
        linearLayout2.setOrientation(0);
        linearLayout2.setVisibility(8);
        linearLayout.addView(linearLayout2, sye.o(-2, -2));
        lva lvaVar = new lva(context);
        this.r = lvaVar;
        lvaVar.setTextColor(-1);
        lvaVar.setTextSize(1, 14.0f);
        lvaVar.setGravity(3);
        lvaVar.setTypeface(pl.o());
        linearLayout2.addView(lvaVar, sye.q(-2, -2, 1.0f, 51, 0, 0, 16, 0));
        lva lvaVar2 = new lva(context);
        this.s = lvaVar2;
        lvaVar2.setTextColor(wtb.p1(0.55f, -1));
        lvaVar2.setTextSize(1, 12.0f);
        lvaVar2.setGravity(5);
        linearLayout2.addView(lvaVar2, sye.q(-2, -2, 0.0f, 53, 0, 0, 0, 0));
        lva lvaVar3 = new lva(context);
        this.E = lvaVar3;
        lvaVar3.setTextColor(-1);
        lvaVar3.setTextSize(1, 14.0f);
        lvaVar3.setShadowLayer(pl.M(2.5f), 0.0f, pl.M(1.5f), wtb.p1(0.6f, -16777216));
        es7.i(lvaVar3);
        linearLayout.addView(lvaVar3, sye.o(-2, -2));
        TextView textView = new TextView(context);
        this.F = textView;
        textView.setTextColor(-1);
        textView.setTextSize(1, 11.0f);
        textView.setPadding(pl.M(4.66f), 0, pl.M(4.66f), 0);
        textView.setVisibility(8);
        fd6Var.addView(textView, sye.q(-2, 16, 0.0f, 21, -3, 0, 6, 0));
        TextView textView2 = new TextView(context);
        this.G = textView2;
        textView2.setTextColor(-1);
        textView2.setAlpha(0.65f);
        textView2.setTextSize(1, 11.0f);
        textView2.setVisibility(8);
        fd6Var.addView(textView2, sye.q(-2, -2, 0.0f, 85, 0, 3, 10, 0));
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
        od6 od6Var = this.L;
        if (od6Var != null && this.e != null) {
            this.J = od6Var.a;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.K = ofFloat;
            ofFloat.addUpdateListener(new yh4(this, (byte) 25));
            this.K.addListener(new be5(this, (byte) 13));
            this.K.setDuration(350L);
            this.K.setInterpolator(k63.h);
            this.K.start();
        }
    }

    @Override
    public final void e(RectF rectF) {
        rectF.set(0.0f, 0.0f, getWidth(), getHeight());
    }

    @Override
    public final void f(Canvas canvas, float f) {
        fd6 fd6Var = this.h;
        if (fd6Var.getBackground() == null) {
            int p1 = wtb.p1(f * 0.5f, -16777216);
            Paint paint = this.M;
            paint.setColor(p1);
            RectF rectF = pl.P;
            rectF.set(fd6Var.getX(), fd6Var.getY(), fd6Var.getX() + fd6Var.getWidth(), fd6Var.getY() + fd6Var.getHeight());
            canvas.drawRoundRect(rectF, pl.M(13.0f), pl.M(13.0f), paint);
        }
        draw(canvas);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        setPivotX(0.0f);
        setPivotY(getMeasuredHeight());
    }

    public void set(od6 od6Var) {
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
        this.L = od6Var;
        fd6 fd6Var = this.h;
        if ((od6Var == null || this.J != od6Var.a) && (valueAnimator = this.K) != null) {
            valueAnimator.cancel();
            this.K = null;
            Drawable drawable = this.e;
            if (drawable != null) {
                drawable.setAlpha((int) (this.f * 255.0f));
                fd6Var.invalidate();
            }
        }
        int i5 = (od6Var.c > 0L ? 1 : (od6Var.c == 0L ? 0 : -1));
        bf0 bf0Var = this.x;
        pc0 pc0Var = this.y;
        int i6 = this.c;
        if (i5 >= 0) {
            TLRPC.User X1 = ah7.s1(i6).X1(Long.valueOf(od6Var.c));
            pc0Var.q(X1);
            bf0Var.g(X1, pc0Var);
            str = mhc.l(X1);
        } else {
            TLRPC.Chat M0 = ah7.s1(i6).M0(Long.valueOf(-od6Var.c));
            pc0Var.p(M0);
            bf0Var.g(M0, pc0Var);
            if (M0 == null) {
                str = "";
            } else {
                str = M0.title;
            }
        }
        int b = zj5.b(i6, (int) od6Var.g, 3);
        int b2 = zj5.b(i6, (int) od6Var.g, 4);
        int b3 = zj5.b(i6, (int) od6Var.g, 5);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        boolean z4 = od6Var.b;
        String str3 = " ";
        boolean z5 = this.d;
        float f = 1.0f;
        lva lvaVar = this.E;
        if (z4 && od6Var.g <= 0) {
            z = z5;
        } else {
            if (od6Var.h > 0) {
                spannableStringBuilder.append((CharSequence) ("#" + od6Var.h));
                z = z5;
                no2 no2Var = new no2(0, new gf1(getContext(), od6Var.h));
                no2Var.s = pl.M(1.0f);
                spannableStringBuilder.setSpan(no2Var, 0, spannableStringBuilder.length(), 33);
                spannableStringBuilder.append((CharSequence) "\u2009");
            } else {
                z = z5;
            }
            spannableStringBuilder.append(TextUtils.ellipsize(str, lvaVar.getPaint(), pl.M(100.0f), TextUtils.TruncateAt.END));
            if (z) {
                i = 33;
                spannableStringBuilder.setSpan(new hd6(), 0, spannableStringBuilder.length(), 33);
            } else {
                i = 33;
            }
            spannableStringBuilder.setSpan(new zdc(pl.o()), 0, spannableStringBuilder.length(), i);
            spannableStringBuilder.append((CharSequence) " ");
        }
        int b4 = zj5.b(i6, (int) od6Var.g, 1);
        int b5 = zj5.b(i6, (int) od6Var.g, 2);
        TLRPC.TL_textWithEntities tL_textWithEntities = od6Var.f;
        if (tL_textWithEntities != null) {
            CharSequence j0 = u87.j0(tL_textWithEntities, false, false, lvaVar.getPaint());
            this.w = j0;
            Typeface typeface = pl.a;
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
            if (subSequence.length() > b4 && !od6Var.b) {
                i4 = 0;
                this.w = this.w.subSequence(0, b4);
            } else {
                i4 = 0;
            }
            CharSequence charSequence = this.w;
            if (charSequence instanceof Spannable) {
                Spannable spannable = (Spannable) charSequence;
                pm[] pmVarArr = (pm[]) spannable.getSpans(i4, charSequence.length(), pm.class);
                qx3[] qx3VarArr = (qx3[]) spannable.getSpans(i4, this.w.length(), qx3.class);
                if (pmVarArr.length + qx3VarArr.length > b5 && !od6Var.b) {
                    ArrayList arrayList = new ArrayList();
                    int i9 = 0;
                    while (i9 < pmVarArr.length) {
                        pm[] pmVarArr2 = pmVarArr;
                        int i10 = i9;
                        arrayList.add(new Pair(Integer.valueOf(spannable.getSpanStart(pmVarArr2[i9])), Integer.valueOf(spannable.getSpanEnd(pmVarArr2[i10]))));
                        i9 = i10 + 1;
                        pmVarArr = pmVarArr2;
                    }
                    int i11 = 0;
                    while (i11 < qx3VarArr.length) {
                        int i12 = i11;
                        arrayList.add(new Pair(Integer.valueOf(spannable.getSpanStart(qx3VarArr[i11])), Integer.valueOf(spannable.getSpanEnd(qx3VarArr[i12]))));
                        i11 = i12 + 1;
                    }
                    Collections.sort(arrayList, new ed6((byte) 0));
                    if (!(this.w instanceof SpannableStringBuilder)) {
                        this.w = new SpannableStringBuilder(this.w);
                    }
                    for (int size = arrayList.size() - 1; size >= b5; size--) {
                        Pair pair = (Pair) arrayList.get(size);
                        ((SpannableStringBuilder) this.w).replace(((Integer) pair.first).intValue(), ((Integer) pair.second).intValue(), (CharSequence) "");
                    }
                }
            }
            if (!od6Var.b) {
                this.w = pl.L2(this.w);
            }
            spannableStringBuilder.append(this.w);
        } else {
            z2 = true;
            str2 = " ";
            this.w = "";
        }
        lvaVar.setText(tx3.m(spannableStringBuilder, lvaVar.getPaint().getFontMetricsInt(), false, null, 0));
        this.e = null;
        if (od6Var.b && od6Var.g <= 0) {
            i2 = 0;
        } else {
            i2 = 8;
        }
        this.n.setVisibility(i2);
        long j = od6Var.g;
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
            fd6Var.setWillNotDraw(!z3);
            fd6Var.invalidate();
            lvaVar.setShadowLayer(0.0f, 0.0f, 0.0f, 0);
            int M = pl.M(13.0f);
            int i14 = wtb.a;
            GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.RIGHT_LEFT, new int[]{b, b2});
            gradientDrawable.setShape(0);
            gradientDrawable.setCornerRadius(M);
            this.e = gradientDrawable;
            fd6Var.setBackground(gradientDrawable);
            Drawable drawable2 = this.e;
            if (!z) {
                f = 0.65f;
            }
            float f2 = f;
            this.f = f2;
            drawable2.setAlpha((int) (f2 * 255.0f));
            if (!od6Var.e) {
                textView.setVisibility(0);
                textView.setText(f5b.Y0(false, "⭐️ ".concat(qf6.E(od6Var.g, ',')), 0.75f, this.I, 0.0f, 1.0f));
                textView2.setVisibility(8);
                textView2.setText("");
            } else {
                textView.setVisibility(8);
                textView.setText("");
                textView2.setVisibility(0);
                textView2.setBackground(wtb.b0(pl.M(13.0f), wtb.p1(0.25f, b3)));
                textView2.setText(f5b.Y0(false, "⭐️ ".concat(qf6.E(od6Var.g, ',')), 0.75f, this.H, pl.M(0.66f), 1.0f));
                no2 no2Var2 = this.H[0];
                if (no2Var2 != null) {
                    no2Var2.a = this.b;
                }
            }
        } else if (od6Var.b) {
            this.a = false;
            fd6Var.setWillNotDraw(z2);
            ShapeDrawable b0 = wtb.b0(pl.M(13.0f), -16777216);
            this.e = b0;
            fd6Var.setBackground(b0);
            Drawable drawable3 = this.e;
            this.f = 0.5f;
            drawable3.setAlpha(127);
            lvaVar.setShadowLayer(0.0f, 0.0f, 0.0f, 0);
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
            spannableStringBuilder2.append((CharSequence) vh3.k(i6, od6Var.c));
            spannableStringBuilder2.append((CharSequence) str2);
            int length2 = spannableStringBuilder2.length();
            spannableStringBuilder2.append((CharSequence) qf6.M0(2131748568, null));
            spannableStringBuilder2.setSpan(new gd6((byte) 0), length2, spannableStringBuilder2.length(), 33);
            this.r.setText(spannableStringBuilder2);
            this.s.setText(qf6.M0(2131748571, null));
            textView.setVisibility(8);
            textView2.setVisibility(8);
        } else {
            this.a = false;
            fd6Var.setWillNotDraw(true);
            lvaVar.setShadowLayer(pl.M(2.5f), 0.0f, pl.M(1.5f), wtb.p1(0.6f, -16777216));
            this.e = null;
            fd6Var.setBackground(null);
            textView.setVisibility(8);
            textView2.setVisibility(8);
        }
        fd6Var.invalidate();
    }

    public void setDrawStar(boolean z) {
        this.b = z;
        no2 no2Var = this.H[0];
        if (no2Var != null && no2Var.a != z) {
            no2Var.a = z;
            this.F.invalidate();
        }
    }

    @Override
    public void setScrimHidden(boolean z) {
        en4.a(this, z);
    }
}
