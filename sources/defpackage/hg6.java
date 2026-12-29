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
public final class hg6 extends FrameLayout implements g16 {
    public final qza H;
    public final TextView I;
    public final TextView J;
    public final to2[] K;
    public final to2[] L;
    public int M;
    public ValueAnimator N;
    public mg6 O;
    public final Paint P;
    public boolean a;
    public boolean b;
    public final int c;
    public final boolean d;
    public Drawable e;
    public float f;
    public final dg6 h;
    public final LinearLayout n;
    public final qza r;
    public final qza s;
    public CharSequence w;
    public final cg0 x;
    public final sd0 y;

    public hg6(int i, Context context, boolean z) {
        super(context);
        this.a = false;
        this.b = true;
        this.f = 0.5f;
        this.K = new to2[1];
        this.L = new to2[1];
        this.P = new Paint(1);
        this.c = i;
        this.d = z;
        dg6 dg6Var = new dg6(this, context);
        this.h = dg6Var;
        dg6Var.setOrientation(0);
        addView(dg6Var, euh.d(-2, -2.0f, 51, 0.0f, 0.5f, 0.0f, 0.5f));
        this.y = new sd0((ule) null);
        cg0 cg0Var = new cg0(context);
        this.x = cg0Var;
        cg0Var.setRoundRadius(nm.M(11.0f));
        dg6Var.addView(cg0Var, euh.q(22, 22, 0.0f, 51, 3, 2, 3, 2));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        dg6Var.addView(linearLayout, euh.q(-2, -2, 1.0f, 51, 4, 3, 7, 3));
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.n = linearLayout2;
        linearLayout2.setOrientation(0);
        linearLayout2.setVisibility(8);
        linearLayout.addView(linearLayout2, euh.o(-2, -2));
        qza qzaVar = new qza(context);
        this.r = qzaVar;
        qzaVar.setTextColor(-1);
        qzaVar.setTextSize(1, 14.0f);
        qzaVar.setGravity(3);
        qzaVar.setTypeface(nm.o());
        linearLayout2.addView(qzaVar, euh.q(-2, -2, 1.0f, 51, 0, 0, 16, 0));
        qza qzaVar2 = new qza(context);
        this.s = qzaVar2;
        qzaVar2.setTextColor(yle.q1(0.55f, -1));
        qzaVar2.setTextSize(1, 12.0f);
        qzaVar2.setGravity(5);
        linearLayout2.addView(qzaVar2, euh.q(-2, -2, 0.0f, 53, 0, 0, 0, 0));
        qza qzaVar3 = new qza(context);
        this.H = qzaVar3;
        qzaVar3.setTextColor(-1);
        qzaVar3.setTextSize(1, 14.0f);
        qzaVar3.setShadowLayer(nm.M(2.5f), 0.0f, nm.M(1.5f), yle.q1(0.6f, -16777216));
        ex7.i(qzaVar3);
        linearLayout.addView(qzaVar3, euh.o(-2, -2));
        TextView textView = new TextView(context);
        this.I = textView;
        textView.setTextColor(-1);
        textView.setTextSize(1, 11.0f);
        textView.setPadding(nm.M(4.66f), 0, nm.M(4.66f), 0);
        textView.setVisibility(8);
        dg6Var.addView(textView, euh.q(-2, 16, 0.0f, 21, -3, 0, 6, 0));
        TextView textView2 = new TextView(context);
        this.J = textView2;
        textView2.setTextColor(-1);
        textView2.setAlpha(0.65f);
        textView2.setTextSize(1, 11.0f);
        textView2.setVisibility(8);
        dg6Var.addView(textView2, euh.q(-2, -2, 0.0f, 85, 0, 3, 10, 0));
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
        mg6 mg6Var = this.O;
        if (mg6Var != null && this.e != null) {
            this.M = mg6Var.a;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.N = ofFloat;
            ofFloat.addUpdateListener(new na6(this, (byte) 4));
            this.N.addListener(new ui4(this, (byte) 23));
            this.N.setDuration(350L);
            this.N.setInterpolator(i63.h);
            this.N.start();
        }
    }

    @Override
    public final void d(RectF rectF) {
        rectF.set(0.0f, 0.0f, getWidth(), getHeight());
    }

    @Override
    public final void e(Canvas canvas, float f) {
        dg6 dg6Var = this.h;
        if (dg6Var.getBackground() == null) {
            int q1 = yle.q1(f * 0.5f, -16777216);
            Paint paint = this.P;
            paint.setColor(q1);
            RectF rectF = nm.P;
            rectF.set(dg6Var.getX(), dg6Var.getY(), dg6Var.getX() + dg6Var.getWidth(), dg6Var.getY() + dg6Var.getHeight());
            canvas.drawRoundRect(rectF, nm.M(13.0f), nm.M(13.0f), paint);
        }
        draw(canvas);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        setPivotX(0.0f);
        setPivotY(getMeasuredHeight());
    }

    public void set(mg6 mg6Var) {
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
        this.O = mg6Var;
        dg6 dg6Var = this.h;
        if ((mg6Var == null || this.M != mg6Var.a) && (valueAnimator = this.N) != null) {
            valueAnimator.cancel();
            this.N = null;
            Drawable drawable = this.e;
            if (drawable != null) {
                drawable.setAlpha((int) (this.f * 255.0f));
                dg6Var.invalidate();
            }
        }
        int i7 = (mg6Var.c > 0L ? 1 : (mg6Var.c == 0L ? 0 : -1));
        cg0 cg0Var = this.x;
        sd0 sd0Var = this.y;
        int i8 = this.c;
        if (i7 >= 0) {
            k2d b2 = mk7.w1(i8).b2(Long.valueOf(mg6Var.c));
            sd0Var.p(b2);
            cg0Var.g(b2, sd0Var);
            str = faf.l(b2);
        } else {
            bxb O0 = mk7.w1(i8).O0(Long.valueOf(-mg6Var.c));
            sd0Var.o(O0);
            cg0Var.g(O0, sd0Var);
            if (O0 == null) {
                str = "";
            } else {
                str = O0.title;
            }
        }
        int b = tm5.b(i8, (int) mg6Var.g, 3);
        int b3 = tm5.b(i8, (int) mg6Var.g, 4);
        int b4 = tm5.b(i8, (int) mg6Var.g, 5);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        boolean z4 = mg6Var.b;
        boolean z5 = this.d;
        qza qzaVar = this.H;
        if (z4 && mg6Var.g <= 0) {
            z = z5;
        } else {
            if (mg6Var.h > 0) {
                spannableStringBuilder.append((CharSequence) ("#" + mg6Var.h));
                z = z5;
                to2 to2Var = new to2(0, new uf1(getContext(), mg6Var.h));
                to2Var.s = nm.M(1.0f);
                spannableStringBuilder.setSpan(to2Var, 0, spannableStringBuilder.length(), 33);
                spannableStringBuilder.append((CharSequence) "\u2009");
            } else {
                z = z5;
            }
            spannableStringBuilder.append(TextUtils.ellipsize(str, qzaVar.getPaint(), nm.M(100.0f), TextUtils.TruncateAt.END));
            if (z) {
                i = 0;
                i2 = 33;
                spannableStringBuilder.setSpan(new fg6(), 0, spannableStringBuilder.length(), 33);
            } else {
                i = 0;
                i2 = 33;
            }
            spannableStringBuilder.setSpan(new s6f(nm.o()), i, spannableStringBuilder.length(), i2);
            spannableStringBuilder.append((CharSequence) " ");
        }
        int b5 = tm5.b(i8, (int) mg6Var.g, 1);
        int b6 = tm5.b(i8, (int) mg6Var.g, 2);
        TLRPC.TL_textWithEntities tL_textWithEntities = mg6Var.f;
        if (tL_textWithEntities == null) {
            charSequence = " ";
            z2 = true;
            i3 = i8;
            this.w = "";
        } else {
            z2 = true;
            CharSequence k0 = dc7.k0(tL_textWithEntities, false, false, qzaVar.getPaint());
            this.w = k0;
            Typeface typeface = nm.a;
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
            if (subSequence.length() > b5 && !mg6Var.b) {
                i6 = 0;
                this.w = this.w.subSequence(0, b5);
            } else {
                i6 = 0;
            }
            CharSequence charSequence2 = this.w;
            if (charSequence2 instanceof Spannable) {
                Spannable spannable = (Spannable) charSequence2;
                nn[] nnVarArr = (nn[]) spannable.getSpans(i6, charSequence2.length(), nn.class);
                lz3[] lz3VarArr = (lz3[]) spannable.getSpans(i6, this.w.length(), lz3.class);
                if (nnVarArr.length + lz3VarArr.length > b6 && !mg6Var.b) {
                    ArrayList arrayList = new ArrayList();
                    int i11 = 0;
                    while (i11 < nnVarArr.length) {
                        nn[] nnVarArr2 = nnVarArr;
                        int i12 = i11;
                        arrayList.add(new Pair(Integer.valueOf(spannable.getSpanStart(nnVarArr2[i11])), Integer.valueOf(spannable.getSpanEnd(nnVarArr2[i12]))));
                        i11 = i12 + 1;
                        nnVarArr = nnVarArr2;
                    }
                    int i13 = 0;
                    while (i13 < lz3VarArr.length) {
                        int i14 = i13;
                        arrayList.add(new Pair(Integer.valueOf(spannable.getSpanStart(lz3VarArr[i13])), Integer.valueOf(spannable.getSpanEnd(lz3VarArr[i14]))));
                        i13 = i14 + 1;
                    }
                    Collections.sort(arrayList, new wf6((byte) 3));
                    if (!(this.w instanceof SpannableStringBuilder)) {
                        this.w = new SpannableStringBuilder(this.w);
                    }
                    for (int size = arrayList.size() - 1; size >= b6; size--) {
                        Pair pair = (Pair) arrayList.get(size);
                        ((SpannableStringBuilder) this.w).replace(((Integer) pair.first).intValue(), ((Integer) pair.second).intValue(), (CharSequence) "");
                    }
                }
            }
            if (!mg6Var.b) {
                this.w = nm.O2(this.w);
            }
            spannableStringBuilder.append(this.w);
        }
        qzaVar.setText(oz3.m(spannableStringBuilder, qzaVar.getPaint().getFontMetricsInt(), false, null, 0));
        this.e = null;
        if (mg6Var.b && mg6Var.g <= 0) {
            i4 = 0;
        } else {
            i4 = 8;
        }
        this.n.setVisibility(i4);
        long j = mg6Var.g;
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
            dg6Var.setWillNotDraw(!z3);
            dg6Var.invalidate();
            qzaVar.setShadowLayer(0.0f, 0.0f, 0.0f, 0);
            int M = nm.M(13.0f);
            int i16 = yle.a;
            GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.RIGHT_LEFT, new int[]{b, b3});
            gradientDrawable.setShape(0);
            gradientDrawable.setCornerRadius(M);
            this.e = gradientDrawable;
            dg6Var.setBackground(gradientDrawable);
            Drawable drawable2 = this.e;
            if (!z) {
                f = 0.65f;
            } else {
                f = 1.0f;
            }
            this.f = f;
            drawable2.setAlpha((int) (f * 255.0f));
            if (!mg6Var.e) {
                textView.setVisibility(0);
                textView.setText(l9b.g1(false, "⭐️ ".concat(fj6.E(mg6Var.g, ',')), 0.75f, this.L, 0.0f, 0.0f, 1.0f));
                textView2.setVisibility(8);
                textView2.setText("");
            } else {
                textView.setVisibility(8);
                textView.setText("");
                textView2.setVisibility(0);
                textView2.setBackground(yle.Z(nm.M(13.0f), yle.q1(0.25f, b4)));
                textView2.setText(l9b.g1(false, "⭐️ ".concat(fj6.E(mg6Var.g, ',')), 0.75f, this.K, 0.0f, nm.M(0.66f), 1.0f));
                to2 to2Var2 = this.K[0];
                if (to2Var2 != null) {
                    to2Var2.a = this.b;
                }
            }
        } else if (mg6Var.b) {
            this.a = false;
            dg6Var.setWillNotDraw(z2);
            ShapeDrawable Z = yle.Z(nm.M(13.0f), -16777216);
            this.e = Z;
            dg6Var.setBackground(Z);
            Drawable drawable3 = this.e;
            this.f = 0.5f;
            drawable3.setAlpha(127);
            qzaVar.setShadowLayer(0.0f, 0.0f, 0.0f, 0);
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
            spannableStringBuilder2.append((CharSequence) gj3.k(i3, mg6Var.c));
            spannableStringBuilder2.append(charSequence);
            int length2 = spannableStringBuilder2.length();
            spannableStringBuilder2.append((CharSequence) fj6.M0(2131748461, null));
            spannableStringBuilder2.setSpan(new eg6((byte) 0), length2, spannableStringBuilder2.length(), 33);
            this.r.setText(spannableStringBuilder2);
            this.s.setText(fj6.M0(2131748464, null));
            textView.setVisibility(8);
            textView2.setVisibility(8);
        } else {
            this.a = false;
            dg6Var.setWillNotDraw(true);
            qzaVar.setShadowLayer(nm.M(2.5f), 0.0f, nm.M(1.5f), yle.q1(0.6f, -16777216));
            this.e = null;
            dg6Var.setBackground(null);
            textView.setVisibility(8);
            textView2.setVisibility(8);
        }
        dg6Var.invalidate();
    }

    public void setDrawStar(boolean z) {
        this.b = z;
        to2 to2Var = this.K[0];
        if (to2Var != null && to2Var.a != z) {
            to2Var.a = z;
            this.I.invalidate();
        }
    }

    @Override
    public void setScrimHidden(boolean z) {
        sh4.b(this, z);
    }
}
