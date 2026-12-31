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
public final class tc6 extends FrameLayout implements vx5 {
    public final ysa H;
    public final TextView I;
    public final TextView J;
    public final fn2[] K;
    public final fn2[] L;
    public int M;
    public ValueAnimator N;
    public yc6 O;
    public final Paint P;
    public boolean a;
    public boolean b;
    public final int c;
    public final boolean d;
    public Drawable e;
    public float f;
    public final pc6 h;
    public final LinearLayout n;
    public final ysa r;
    public final ysa s;
    public CharSequence w;
    public final wf0 x;
    public final nd0 y;

    public tc6(int i, Context context, boolean z) {
        super(context);
        this.a = false;
        this.b = true;
        this.f = 0.5f;
        this.K = new fn2[1];
        this.L = new fn2[1];
        this.P = new Paint(1);
        this.c = i;
        this.d = z;
        pc6 pc6Var = new pc6(this, context);
        this.h = pc6Var;
        pc6Var.setOrientation(0);
        addView(pc6Var, g2i.d(-2, -2.0f, 51, 0.0f, 0.5f, 0.0f, 0.5f));
        this.y = new nd0((wue) null);
        wf0 wf0Var = new wf0(context);
        this.x = wf0Var;
        wf0Var.setRoundRadius(pm.M(11.0f));
        pc6Var.addView(wf0Var, g2i.q(22, 22, 0.0f, 51, 3, 2, 3, 2));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        pc6Var.addView(linearLayout, g2i.q(-2, -2, 1.0f, 51, 4, 3, 7, 3));
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.n = linearLayout2;
        linearLayout2.setOrientation(0);
        linearLayout2.setVisibility(8);
        linearLayout.addView(linearLayout2, g2i.o(-2, -2));
        ysa ysaVar = new ysa(context);
        this.r = ysaVar;
        ysaVar.setTextColor(-1);
        ysaVar.setTextSize(1, 14.0f);
        ysaVar.setGravity(3);
        ysaVar.setTypeface(pm.o());
        linearLayout2.addView(ysaVar, g2i.q(-2, -2, 1.0f, 51, 0, 0, 16, 0));
        ysa ysaVar2 = new ysa(context);
        this.s = ysaVar2;
        ysaVar2.setTextColor(ave.q1(0.55f, -1));
        ysaVar2.setTextSize(1, 12.0f);
        ysaVar2.setGravity(5);
        linearLayout2.addView(ysaVar2, g2i.q(-2, -2, 0.0f, 53, 0, 0, 0, 0));
        ysa ysaVar3 = new ysa(context);
        this.H = ysaVar3;
        ysaVar3.setTextColor(-1);
        ysaVar3.setTextSize(1, 14.0f);
        ysaVar3.setShadowLayer(pm.M(2.5f), 0.0f, pm.M(1.5f), ave.q1(0.6f, -16777216));
        ws7.i(ysaVar3);
        linearLayout.addView(ysaVar3, g2i.o(-2, -2));
        TextView textView = new TextView(context);
        this.I = textView;
        textView.setTextColor(-1);
        textView.setTextSize(1, 11.0f);
        textView.setPadding(pm.M(4.66f), 0, pm.M(4.66f), 0);
        textView.setVisibility(8);
        pc6Var.addView(textView, g2i.q(-2, 16, 0.0f, 21, -3, 0, 6, 0));
        TextView textView2 = new TextView(context);
        this.J = textView2;
        textView2.setTextColor(-1);
        textView2.setAlpha(0.65f);
        textView2.setTextSize(1, 11.0f);
        textView2.setVisibility(8);
        pc6Var.addView(textView2, g2i.q(-2, -2, 0.0f, 85, 0, 3, 10, 0));
    }

    public final void a() {
        ValueAnimator valueAnimator = this.N;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.N = null;
            Drawable drawable = this.e;
            if (drawable != null) {
                drawable.setAlpha((int) (this.f * 255.0f));
                this.h.invalidate();
            }
        }
        yc6 yc6Var = this.O;
        if (yc6Var != null && this.e != null) {
            this.M = yc6Var.a;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.N = ofFloat;
            ofFloat.addUpdateListener(new c76(this, (byte) 4));
            this.N.addListener(new qg4(this, (byte) 23));
            this.N.setDuration(350L);
            this.N.setInterpolator(t43.h);
            this.N.start();
        }
    }

    @Override
    public final void c(RectF rectF) {
        rectF.set(0.0f, 0.0f, getWidth(), getHeight());
    }

    @Override
    public final void d(Canvas canvas, float f) {
        pc6 pc6Var = this.h;
        if (pc6Var.getBackground() == null) {
            int q1 = ave.q1(f * 0.5f, -16777216);
            Paint paint = this.P;
            paint.setColor(q1);
            RectF rectF = pm.P;
            rectF.set(pc6Var.getX(), pc6Var.getY(), pc6Var.getX() + pc6Var.getWidth(), pc6Var.getY() + pc6Var.getHeight());
            canvas.drawRoundRect(rectF, pm.M(13.0f), pm.M(13.0f), paint);
        }
        draw(canvas);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        setPivotX(0.0f);
        setPivotY(getMeasuredHeight());
    }

    public void set(yc6 yc6Var) {
        ValueAnimator valueAnimator;
        String str;
        boolean z;
        int i;
        int i2;
        CharSequence charSequence;
        boolean z2;
        int i3;
        int i4;
        boolean z3;
        float f;
        int i5;
        CharSequence subSequence;
        int i6;
        this.O = yc6Var;
        pc6 pc6Var = this.h;
        if ((yc6Var == null || this.M != yc6Var.a) && (valueAnimator = this.N) != null) {
            valueAnimator.cancel();
            this.N = null;
            Drawable drawable = this.e;
            if (drawable != null) {
                drawable.setAlpha((int) (this.f * 255.0f));
                pc6Var.invalidate();
            }
        }
        int i7 = (yc6Var.c > 0L ? 1 : (yc6Var.c == 0L ? 0 : -1));
        wf0 wf0Var = this.x;
        nd0 nd0Var = this.y;
        int i8 = this.c;
        if (i7 >= 0) {
            s8d b2 = gg7.w1(i8).b2(Long.valueOf(yc6Var.c));
            nd0Var.p(b2);
            wf0Var.g(b2, nd0Var);
            str = iif.l(b2);
        } else {
            iqb O0 = gg7.w1(i8).O0(Long.valueOf(-yc6Var.c));
            nd0Var.o(O0);
            wf0Var.g(O0, nd0Var);
            if (O0 == null) {
                str = "";
            } else {
                str = O0.title;
            }
        }
        int b = pj5.b(i8, (int) yc6Var.g, 3);
        int b3 = pj5.b(i8, (int) yc6Var.g, 4);
        int b4 = pj5.b(i8, (int) yc6Var.g, 5);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        boolean z4 = yc6Var.b;
        boolean z5 = this.d;
        ysa ysaVar = this.H;
        if (z4 && yc6Var.g <= 0) {
            z = z5;
        } else {
            if (yc6Var.h > 0) {
                spannableStringBuilder.append((CharSequence) ("#" + yc6Var.h));
                z = z5;
                fn2 fn2Var = new fn2(0, new ff1(getContext(), yc6Var.h));
                fn2Var.s = pm.M(1.0f);
                spannableStringBuilder.setSpan(fn2Var, 0, spannableStringBuilder.length(), 33);
                spannableStringBuilder.append((CharSequence) "\u2009");
            } else {
                z = z5;
            }
            spannableStringBuilder.append(TextUtils.ellipsize(str, ysaVar.getPaint(), pm.M(100.0f), TextUtils.TruncateAt.END));
            if (z) {
                i = 0;
                i2 = 33;
                spannableStringBuilder.setSpan(new rc6(), 0, spannableStringBuilder.length(), 33);
            } else {
                i = 0;
                i2 = 33;
            }
            spannableStringBuilder.setSpan(new xef(pm.o()), i, spannableStringBuilder.length(), i2);
            spannableStringBuilder.append((CharSequence) " ");
        }
        int b5 = pj5.b(i8, (int) yc6Var.g, 1);
        int b6 = pj5.b(i8, (int) yc6Var.g, 2);
        TLRPC.TL_textWithEntities tL_textWithEntities = yc6Var.f;
        if (tL_textWithEntities == null) {
            charSequence = " ";
            z2 = true;
            i3 = i8;
            this.w = "";
        } else {
            z2 = true;
            CharSequence k0 = z77.k0(tL_textWithEntities, false, false, ysaVar.getPaint());
            this.w = k0;
            Typeface typeface = pm.a;
            if (k0 == null) {
                charSequence = " ";
                i3 = i8;
                subSequence = null;
            } else {
                int length = k0.length();
                charSequence = " ";
                int i9 = 0;
                while (true) {
                    if (i9 < length) {
                        char charAt = k0.charAt(i9);
                        if (!Character.isWhitespace(charAt)) {
                            i5 = length;
                            if (charAt != 10240 && charAt != 12644 && charAt != 65440) {
                                break;
                            }
                        } else {
                            i5 = length;
                        }
                        i9++;
                        length = i5;
                    } else {
                        i5 = length;
                        break;
                    }
                }
                int i10 = i5;
                while (true) {
                    if (i9 < i10) {
                        char charAt2 = k0.charAt(i10 - 1);
                        if (!Character.isWhitespace(charAt2)) {
                            i3 = i8;
                            if (charAt2 != 10240 && charAt2 != 12644 && charAt2 != 65440) {
                                break;
                            }
                        } else {
                            i3 = i8;
                        }
                        i10--;
                        i8 = i3;
                    } else {
                        i3 = i8;
                        break;
                    }
                }
                if (i9 <= 0 && i10 >= k0.length()) {
                    subSequence = k0;
                } else {
                    subSequence = k0.subSequence(i9, i10);
                }
            }
            this.w = subSequence;
            if (subSequence.length() > b5 && !yc6Var.b) {
                i6 = 0;
                this.w = this.w.subSequence(0, b5);
            } else {
                i6 = 0;
            }
            CharSequence charSequence2 = this.w;
            if (charSequence2 instanceof Spannable) {
                Spannable spannable = (Spannable) charSequence2;
                pn[] pnVarArr = (pn[]) spannable.getSpans(i6, charSequence2.length(), pn.class);
                tx3[] tx3VarArr = (tx3[]) spannable.getSpans(i6, this.w.length(), tx3.class);
                if (pnVarArr.length + tx3VarArr.length > b6 && !yc6Var.b) {
                    ArrayList arrayList = new ArrayList();
                    int i11 = 0;
                    while (i11 < pnVarArr.length) {
                        pn[] pnVarArr2 = pnVarArr;
                        int i12 = i11;
                        arrayList.add(new Pair(Integer.valueOf(spannable.getSpanStart(pnVarArr2[i11])), Integer.valueOf(spannable.getSpanEnd(pnVarArr2[i12]))));
                        i11 = i12 + 1;
                        pnVarArr = pnVarArr2;
                    }
                    int i13 = 0;
                    while (i13 < tx3VarArr.length) {
                        int i14 = i13;
                        arrayList.add(new Pair(Integer.valueOf(spannable.getSpanStart(tx3VarArr[i13])), Integer.valueOf(spannable.getSpanEnd(tx3VarArr[i14]))));
                        i13 = i14 + 1;
                    }
                    Collections.sort(arrayList, new ic6((byte) 3));
                    if (!(this.w instanceof SpannableStringBuilder)) {
                        this.w = new SpannableStringBuilder(this.w);
                    }
                    for (int size = arrayList.size() - 1; size >= b6; size--) {
                        Pair pair = (Pair) arrayList.get(size);
                        ((SpannableStringBuilder) this.w).replace(((Integer) pair.first).intValue(), ((Integer) pair.second).intValue(), (CharSequence) "");
                    }
                }
            }
            if (!yc6Var.b) {
                this.w = pm.O2(this.w);
            }
            spannableStringBuilder.append(this.w);
        }
        ysaVar.setText(wx3.m(spannableStringBuilder, ysaVar.getPaint().getFontMetricsInt(), false, null, 0));
        this.e = null;
        if (yc6Var.b && yc6Var.g <= 0) {
            i4 = 0;
        } else {
            i4 = 8;
        }
        this.n.setVisibility(i4);
        long j = yc6Var.g;
        int i15 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        TextView textView = this.J;
        TextView textView2 = this.I;
        if (i15 > 0) {
            if (j >= 250) {
                z3 = z2;
            } else {
                z3 = false;
            }
            this.a = z3;
            pc6Var.setWillNotDraw(!z3);
            pc6Var.invalidate();
            ysaVar.setShadowLayer(0.0f, 0.0f, 0.0f, 0);
            int M = pm.M(13.0f);
            int i16 = ave.a;
            GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.RIGHT_LEFT, new int[]{b, b3});
            gradientDrawable.setShape(0);
            gradientDrawable.setCornerRadius(M);
            this.e = gradientDrawable;
            pc6Var.setBackground(gradientDrawable);
            Drawable drawable2 = this.e;
            if (!z) {
                f = 0.65f;
            } else {
                f = 1.0f;
            }
            this.f = f;
            drawable2.setAlpha((int) (f * 255.0f));
            if (!yc6Var.e) {
                textView.setVisibility(0);
                textView.setText(n2b.g1(false, "⭐️ ".concat(rf6.E(yc6Var.g, ',')), 0.75f, this.L, 0.0f, 0.0f, 1.0f));
                textView2.setVisibility(8);
                textView2.setText("");
            } else {
                textView.setVisibility(8);
                textView.setText("");
                textView2.setVisibility(0);
                textView2.setBackground(ave.Z(pm.M(13.0f), ave.q1(0.25f, b4)));
                textView2.setText(n2b.g1(false, "⭐️ ".concat(rf6.E(yc6Var.g, ',')), 0.75f, this.K, 0.0f, pm.M(0.66f), 1.0f));
                fn2 fn2Var2 = this.K[0];
                if (fn2Var2 != null) {
                    fn2Var2.a = this.b;
                }
            }
        } else if (yc6Var.b) {
            this.a = false;
            pc6Var.setWillNotDraw(z2);
            ShapeDrawable Z = ave.Z(pm.M(13.0f), -16777216);
            this.e = Z;
            pc6Var.setBackground(Z);
            Drawable drawable3 = this.e;
            this.f = 0.5f;
            drawable3.setAlpha(127);
            ysaVar.setShadowLayer(0.0f, 0.0f, 0.0f, 0);
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
            spannableStringBuilder2.append((CharSequence) nth.k(i3, yc6Var.c));
            spannableStringBuilder2.append(charSequence);
            int length2 = spannableStringBuilder2.length();
            spannableStringBuilder2.append((CharSequence) rf6.M0(2131748461, null));
            spannableStringBuilder2.setSpan(new qc6((byte) 0), length2, spannableStringBuilder2.length(), 33);
            this.r.setText(spannableStringBuilder2);
            this.s.setText(rf6.M0(2131748464, null));
            textView.setVisibility(8);
            textView2.setVisibility(8);
        } else {
            this.a = false;
            pc6Var.setWillNotDraw(true);
            ysaVar.setShadowLayer(pm.M(2.5f), 0.0f, pm.M(1.5f), ave.q1(0.6f, -16777216));
            this.e = null;
            pc6Var.setBackground(null);
            textView.setVisibility(8);
            textView2.setVisibility(8);
        }
        pc6Var.invalidate();
    }

    public void setDrawStar(boolean z) {
        this.b = z;
        fn2 fn2Var = this.K[0];
        if (fn2Var != null && fn2Var.a != z) {
            fn2Var.a = z;
            this.I.invalidate();
        }
    }

    @Override
    public void setScrimHidden(boolean z) {
        of4.a(this, z);
    }
}
