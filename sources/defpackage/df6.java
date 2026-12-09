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
public final class df6 extends FrameLayout implements vz5 {
    public final dya E;
    public final TextView F;
    public final TextView G;
    public final wo2[] H;
    public final wo2[] I;
    public int J;
    public ValueAnimator K;
    public if6 L;
    public final Paint M;
    public boolean a;
    public boolean b;
    public final int c;
    public final boolean d;
    public Drawable e;
    public float f;
    public final ze6 h;
    public final LinearLayout n;
    public final dya r;
    public final dya s;
    public CharSequence w;
    public final lf0 x;
    public final zc0 y;

    public df6(int i, Context context, boolean z) {
        super(context);
        this.a = false;
        this.b = true;
        this.f = 0.5f;
        this.H = new wo2[1];
        this.I = new wo2[1];
        this.M = new Paint(1);
        this.c = i;
        this.d = z;
        ze6 ze6Var = new ze6(this, context);
        this.h = ze6Var;
        ze6Var.setOrientation(0);
        addView(ze6Var, k1f.d(-2, -2.0f, 51, 0.0f, 0.5f, 0.0f, 0.5f));
        this.y = new zc0((iwb) null);
        lf0 lf0Var = new lf0(context);
        this.x = lf0Var;
        lf0Var.setRoundRadius(bm.M(11.0f));
        ze6Var.addView(lf0Var, k1f.q(22, 22, 0.0f, 51, 3, 2, 3, 2));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        ze6Var.addView(linearLayout, k1f.q(-2, -2, 1.0f, 51, 4, 3, 7, 3));
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.n = linearLayout2;
        linearLayout2.setOrientation(0);
        linearLayout2.setVisibility(8);
        linearLayout.addView(linearLayout2, k1f.o(-2, -2));
        dya dyaVar = new dya(context);
        this.r = dyaVar;
        dyaVar.setTextColor(-1);
        dyaVar.setTextSize(1, 14.0f);
        dyaVar.setGravity(3);
        dyaVar.setTypeface(bm.o());
        linearLayout2.addView(dyaVar, k1f.q(-2, -2, 1.0f, 51, 0, 0, 16, 0));
        dya dyaVar2 = new dya(context);
        this.s = dyaVar2;
        dyaVar2.setTextColor(nwb.r1(0.55f, -1));
        dyaVar2.setTextSize(1, 12.0f);
        dyaVar2.setGravity(5);
        linearLayout2.addView(dyaVar2, k1f.q(-2, -2, 0.0f, 53, 0, 0, 0, 0));
        dya dyaVar3 = new dya(context);
        this.E = dyaVar3;
        dyaVar3.setTextColor(-1);
        dyaVar3.setTextSize(1, 14.0f);
        dyaVar3.setShadowLayer(bm.M(2.5f), 0.0f, bm.M(1.5f), nwb.r1(0.6f, -16777216));
        dv7.i(dyaVar3);
        linearLayout.addView(dyaVar3, k1f.o(-2, -2));
        TextView textView = new TextView(context);
        this.F = textView;
        textView.setTextColor(-1);
        textView.setTextSize(1, 11.0f);
        textView.setPadding(bm.M(4.66f), 0, bm.M(4.66f), 0);
        textView.setVisibility(8);
        ze6Var.addView(textView, k1f.q(-2, 16, 0.0f, 21, -3, 0, 6, 0));
        TextView textView2 = new TextView(context);
        this.G = textView2;
        textView2.setTextColor(-1);
        textView2.setAlpha(0.65f);
        textView2.setTextSize(1, 11.0f);
        textView2.setVisibility(8);
        ze6Var.addView(textView2, k1f.q(-2, -2, 0.0f, 85, 0, 3, 10, 0));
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
        if6 if6Var = this.L;
        if (if6Var != null && this.e != null) {
            this.J = if6Var.a;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.K = ofFloat;
            ofFloat.addUpdateListener(new oe6(this, (byte) 3));
            this.K.addListener(new cx4(this, (byte) 19));
            this.K.setDuration(350L);
            this.K.setInterpolator(t63.h);
            this.K.start();
        }
    }

    @Override
    public final void d(RectF rectF) {
        rectF.set(0.0f, 0.0f, getWidth(), getHeight());
    }

    @Override
    public final void e(Canvas canvas, float f) {
        ze6 ze6Var = this.h;
        if (ze6Var.getBackground() == null) {
            int r1 = nwb.r1(f * 0.5f, -16777216);
            Paint paint = this.M;
            paint.setColor(r1);
            RectF rectF = bm.P;
            rectF.set(ze6Var.getX(), ze6Var.getY(), ze6Var.getX() + ze6Var.getWidth(), ze6Var.getY() + ze6Var.getHeight());
            canvas.drawRoundRect(rectF, bm.M(13.0f), bm.M(13.0f), paint);
        }
        draw(canvas);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        setPivotX(0.0f);
        setPivotY(getMeasuredHeight());
    }

    public void set(if6 if6Var) {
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
        this.L = if6Var;
        ze6 ze6Var = this.h;
        if ((if6Var == null || this.J != if6Var.a) && (valueAnimator = this.K) != null) {
            valueAnimator.cancel();
            this.K = null;
            Drawable drawable = this.e;
            if (drawable != null) {
                drawable.setAlpha((int) (this.f * 255.0f));
                ze6Var.invalidate();
            }
        }
        int i5 = (if6Var.c > 0L ? 1 : (if6Var.c == 0L ? 0 : -1));
        lf0 lf0Var = this.x;
        zc0 zc0Var = this.y;
        int i6 = this.c;
        if (i5 >= 0) {
            TLRPC.User X1 = xi7.s1(i6).X1(Long.valueOf(if6Var.c));
            zc0Var.q(X1);
            lf0Var.g(X1, zc0Var);
            str = bkc.l(X1);
        } else {
            TLRPC.Chat M0 = xi7.s1(i6).M0(Long.valueOf(-if6Var.c));
            zc0Var.p(M0);
            lf0Var.g(M0, zc0Var);
            if (M0 == null) {
                str = "";
            } else {
                str = M0.title;
            }
        }
        int b = rl5.b(i6, (int) if6Var.g, 3);
        int b2 = rl5.b(i6, (int) if6Var.g, 4);
        int b3 = rl5.b(i6, (int) if6Var.g, 5);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        boolean z3 = if6Var.b;
        String str3 = " ";
        boolean z4 = this.d;
        float f = 1.0f;
        dya dyaVar = this.E;
        if (z3 && if6Var.g <= 0) {
            z = z4;
        } else {
            if (if6Var.h > 0) {
                spannableStringBuilder.append((CharSequence) ("#" + if6Var.h));
                z = z4;
                wo2 wo2Var = new wo2(0, new pf1(getContext(), if6Var.h));
                wo2Var.s = bm.M(1.0f);
                spannableStringBuilder.setSpan(wo2Var, 0, spannableStringBuilder.length(), 33);
                spannableStringBuilder.append((CharSequence) "\u2009");
            } else {
                z = z4;
            }
            spannableStringBuilder.append(TextUtils.ellipsize(str, dyaVar.getPaint(), bm.M(100.0f), TextUtils.TruncateAt.END));
            if (z) {
                i = 33;
                spannableStringBuilder.setSpan(new bf6(), 0, spannableStringBuilder.length(), 33);
            } else {
                i = 33;
            }
            spannableStringBuilder.setSpan(new pgc(bm.o()), 0, spannableStringBuilder.length(), i);
            spannableStringBuilder.append((CharSequence) " ");
        }
        int b4 = rl5.b(i6, (int) if6Var.g, 1);
        int b5 = rl5.b(i6, (int) if6Var.g, 2);
        TLRPC.TL_textWithEntities tL_textWithEntities = if6Var.f;
        if (tL_textWithEntities == null) {
            str2 = " ";
            this.w = "";
        } else {
            CharSequence j0 = pa7.j0(tL_textWithEntities, false, false, dyaVar.getPaint());
            this.w = j0;
            Typeface typeface = bm.a;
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
            if (subSequence.length() > b4 && !if6Var.b) {
                i4 = 0;
                this.w = this.w.subSequence(0, b4);
            } else {
                i4 = 0;
            }
            CharSequence charSequence = this.w;
            if (charSequence instanceof Spannable) {
                Spannable spannable = (Spannable) charSequence;
                bn[] bnVarArr = (bn[]) spannable.getSpans(i4, charSequence.length(), bn.class);
                ay3[] ay3VarArr = (ay3[]) spannable.getSpans(i4, this.w.length(), ay3.class);
                if (bnVarArr.length + ay3VarArr.length > b5 && !if6Var.b) {
                    ArrayList arrayList = new ArrayList();
                    int i9 = 0;
                    while (i9 < bnVarArr.length) {
                        bn[] bnVarArr2 = bnVarArr;
                        int i10 = i9;
                        arrayList.add(new Pair(Integer.valueOf(spannable.getSpanStart(bnVarArr2[i9])), Integer.valueOf(spannable.getSpanEnd(bnVarArr2[i10]))));
                        i9 = i10 + 1;
                        bnVarArr = bnVarArr2;
                    }
                    int i11 = 0;
                    while (i11 < ay3VarArr.length) {
                        int i12 = i11;
                        arrayList.add(new Pair(Integer.valueOf(spannable.getSpanStart(ay3VarArr[i11])), Integer.valueOf(spannable.getSpanEnd(ay3VarArr[i12]))));
                        i11 = i12 + 1;
                    }
                    Collections.sort(arrayList, new we6((byte) 1));
                    if (!(this.w instanceof SpannableStringBuilder)) {
                        this.w = new SpannableStringBuilder(this.w);
                    }
                    for (int size = arrayList.size() - 1; size >= b5; size--) {
                        Pair pair = (Pair) arrayList.get(size);
                        ((SpannableStringBuilder) this.w).replace(((Integer) pair.first).intValue(), ((Integer) pair.second).intValue(), (CharSequence) "");
                    }
                }
            }
            if (!if6Var.b) {
                this.w = bm.M2(this.w);
            }
            spannableStringBuilder.append(this.w);
        }
        dyaVar.setText(dy3.m(spannableStringBuilder, dyaVar.getPaint().getFontMetricsInt(), false, null, 0));
        this.e = null;
        if (if6Var.b && if6Var.g <= 0) {
            i2 = 0;
        } else {
            i2 = 8;
        }
        this.n.setVisibility(i2);
        long j = if6Var.g;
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
            ze6Var.setWillNotDraw(!z2);
            ze6Var.invalidate();
            dyaVar.setShadowLayer(0.0f, 0.0f, 0.0f, 0);
            int M = bm.M(13.0f);
            int i14 = nwb.a;
            GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.RIGHT_LEFT, new int[]{b, b2});
            gradientDrawable.setShape(0);
            gradientDrawable.setCornerRadius(M);
            this.e = gradientDrawable;
            ze6Var.setBackground(gradientDrawable);
            Drawable drawable2 = this.e;
            if (!z) {
                f = 0.65f;
            }
            float f2 = f;
            this.f = f2;
            drawable2.setAlpha((int) (f2 * 255.0f));
            if (!if6Var.e) {
                textView.setVisibility(0);
                textView.setText(y7b.Y0(false, "⭐️ ".concat(kh6.E(if6Var.g, ',')), 0.75f, this.I, 0.0f, 1.0f));
                textView2.setVisibility(8);
                textView2.setText("");
            } else {
                textView.setVisibility(8);
                textView.setText("");
                textView2.setVisibility(0);
                textView2.setBackground(nwb.b0(bm.M(13.0f), nwb.r1(0.25f, b3)));
                textView2.setText(y7b.Y0(false, "⭐️ ".concat(kh6.E(if6Var.g, ',')), 0.75f, this.H, bm.M(0.66f), 1.0f));
                wo2 wo2Var2 = this.H[0];
                if (wo2Var2 != null) {
                    wo2Var2.a = this.b;
                }
            }
        } else if (if6Var.b) {
            this.a = false;
            ze6Var.setWillNotDraw(true);
            ShapeDrawable b0 = nwb.b0(bm.M(13.0f), -16777216);
            this.e = b0;
            ze6Var.setBackground(b0);
            Drawable drawable3 = this.e;
            this.f = 0.5f;
            drawable3.setAlpha(127);
            dyaVar.setShadowLayer(0.0f, 0.0f, 0.0f, 0);
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
            spannableStringBuilder2.append((CharSequence) gi3.k(i6, if6Var.c));
            spannableStringBuilder2.append((CharSequence) str2);
            int length2 = spannableStringBuilder2.length();
            spannableStringBuilder2.append((CharSequence) kh6.M0(2131748560, null));
            spannableStringBuilder2.setSpan(new af6((byte) 0), length2, spannableStringBuilder2.length(), 33);
            this.r.setText(spannableStringBuilder2);
            this.s.setText(kh6.M0(2131748563, null));
            textView.setVisibility(8);
            textView2.setVisibility(8);
        } else {
            this.a = false;
            ze6Var.setWillNotDraw(true);
            dyaVar.setShadowLayer(bm.M(2.5f), 0.0f, bm.M(1.5f), nwb.r1(0.6f, -16777216));
            this.e = null;
            ze6Var.setBackground(null);
            textView.setVisibility(8);
            textView2.setVisibility(8);
        }
        ze6Var.invalidate();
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
        bh4.a(this, z);
    }
}
