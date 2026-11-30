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
public final class qb6 extends FrameLayout implements iw5 {
    public final nta E;
    public final TextView F;
    public final TextView G;
    public final gn2[] H;
    public final gn2[] I;
    public int J;
    public ValueAnimator K;
    public vb6 L;
    public final Paint M;
    public boolean a;
    public boolean b;
    public final int c;
    public final boolean d;
    public Drawable e;
    public float f;
    public final mb6 h;
    public final LinearLayout n;
    public final nta r;
    public final nta s;
    public CharSequence w;
    public final de0 x;
    public final rb0 y;

    public qb6(int i, Context context, boolean z) {
        super(context);
        this.a = false;
        this.b = true;
        this.f = 0.5f;
        this.H = new gn2[1];
        this.I = new gn2[1];
        this.M = new Paint(1);
        this.c = i;
        this.d = z;
        mb6 mb6Var = new mb6(this, context);
        this.h = mb6Var;
        mb6Var.setOrientation(0);
        addView(mb6Var, rwe.d(-2, -2.0f, 51, 0.0f, 0.5f, 0.0f, 0.5f));
        this.y = new rb0((trb) null);
        de0 de0Var = new de0(context);
        this.x = de0Var;
        de0Var.setRoundRadius(hl.M(11.0f));
        mb6Var.addView(de0Var, rwe.q(22, 22, 0.0f, 51, 3, 2, 3, 2));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        mb6Var.addView(linearLayout, rwe.q(-2, -2, 1.0f, 51, 4, 3, 7, 3));
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.n = linearLayout2;
        linearLayout2.setOrientation(0);
        linearLayout2.setVisibility(8);
        linearLayout.addView(linearLayout2, rwe.o(-2, -2));
        nta ntaVar = new nta(context);
        this.r = ntaVar;
        ntaVar.setTextColor(-1);
        ntaVar.setTextSize(1, 14.0f);
        ntaVar.setGravity(3);
        ntaVar.setTypeface(hl.o());
        linearLayout2.addView(ntaVar, rwe.q(-2, -2, 1.0f, 51, 0, 0, 16, 0));
        nta ntaVar2 = new nta(context);
        this.s = ntaVar2;
        ntaVar2.setTextColor(xrb.p1(0.55f, -1));
        ntaVar2.setTextSize(1, 12.0f);
        ntaVar2.setGravity(5);
        linearLayout2.addView(ntaVar2, rwe.q(-2, -2, 0.0f, 53, 0, 0, 0, 0));
        nta ntaVar3 = new nta(context);
        this.E = ntaVar3;
        ntaVar3.setTextColor(-1);
        ntaVar3.setTextSize(1, 14.0f);
        ntaVar3.setShadowLayer(hl.M(2.5f), 0.0f, hl.M(1.5f), xrb.p1(0.6f, -16777216));
        lq7.i(ntaVar3);
        linearLayout.addView(ntaVar3, rwe.o(-2, -2));
        TextView textView = new TextView(context);
        this.F = textView;
        textView.setTextColor(-1);
        textView.setTextSize(1, 11.0f);
        textView.setPadding(hl.M(4.66f), 0, hl.M(4.66f), 0);
        textView.setVisibility(8);
        mb6Var.addView(textView, rwe.q(-2, 16, 0.0f, 21, -3, 0, 6, 0));
        TextView textView2 = new TextView(context);
        this.G = textView2;
        textView2.setTextColor(-1);
        textView2.setAlpha(0.65f);
        textView2.setTextSize(1, 11.0f);
        textView2.setVisibility(8);
        mb6Var.addView(textView2, rwe.q(-2, -2, 0.0f, 85, 0, 3, 10, 0));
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
        vb6 vb6Var = this.L;
        if (vb6Var != null && this.e != null) {
            this.J = vb6Var.a;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.K = ofFloat;
            ofFloat.addUpdateListener(new gi4(this, (byte) 22));
            this.K.addListener(new cf5(this, (byte) 11));
            this.K.setDuration(350L);
            this.K.setInterpolator(v43.h);
            this.K.start();
        }
    }

    @Override
    public final void e(RectF rectF) {
        rectF.set(0.0f, 0.0f, getWidth(), getHeight());
    }

    @Override
    public final void f(Canvas canvas, float f) {
        mb6 mb6Var = this.h;
        if (mb6Var.getBackground() == null) {
            int p1 = xrb.p1(f * 0.5f, -16777216);
            Paint paint = this.M;
            paint.setColor(p1);
            RectF rectF = hl.P;
            rectF.set(mb6Var.getX(), mb6Var.getY(), mb6Var.getX() + mb6Var.getWidth(), mb6Var.getY() + mb6Var.getHeight());
            canvas.drawRoundRect(rectF, hl.M(13.0f), hl.M(13.0f), paint);
        }
        draw(canvas);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        setPivotX(0.0f);
        setPivotY(getMeasuredHeight());
    }

    public void set(vb6 vb6Var) {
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
        this.L = vb6Var;
        mb6 mb6Var = this.h;
        if ((vb6Var == null || this.J != vb6Var.a) && (valueAnimator = this.K) != null) {
            valueAnimator.cancel();
            this.K = null;
            Drawable drawable = this.e;
            if (drawable != null) {
                drawable.setAlpha((int) (this.f * 255.0f));
                mb6Var.invalidate();
            }
        }
        int i5 = (vb6Var.c > 0L ? 1 : (vb6Var.c == 0L ? 0 : -1));
        de0 de0Var = this.x;
        rb0 rb0Var = this.y;
        int i6 = this.c;
        if (i5 >= 0) {
            TLRPC.User X1 = ef7.s1(i6).X1(Long.valueOf(vb6Var.c));
            rb0Var.q(X1);
            de0Var.g(X1, rb0Var);
            str = jfc.l(X1);
        } else {
            TLRPC.Chat M0 = ef7.s1(i6).M0(Long.valueOf(-vb6Var.c));
            rb0Var.p(M0);
            de0Var.g(M0, rb0Var);
            if (M0 == null) {
                str = "";
            } else {
                str = M0.title;
            }
        }
        int b = gi5.b(i6, (int) vb6Var.g, 3);
        int b2 = gi5.b(i6, (int) vb6Var.g, 4);
        int b3 = gi5.b(i6, (int) vb6Var.g, 5);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        boolean z4 = vb6Var.b;
        String str3 = " ";
        boolean z5 = this.d;
        float f = 1.0f;
        nta ntaVar = this.E;
        if (z4 && vb6Var.g <= 0) {
            z = z5;
        } else {
            if (vb6Var.h > 0) {
                spannableStringBuilder.append((CharSequence) ("#" + vb6Var.h));
                z = z5;
                gn2 gn2Var = new gn2(0, new ge1(getContext(), vb6Var.h));
                gn2Var.s = hl.M(1.0f);
                spannableStringBuilder.setSpan(gn2Var, 0, spannableStringBuilder.length(), 33);
                spannableStringBuilder.append((CharSequence) "\u2009");
            } else {
                z = z5;
            }
            spannableStringBuilder.append(TextUtils.ellipsize(str, ntaVar.getPaint(), hl.M(100.0f), TextUtils.TruncateAt.END));
            if (z) {
                i = 33;
                spannableStringBuilder.setSpan(new ob6(), 0, spannableStringBuilder.length(), 33);
            } else {
                i = 33;
            }
            spannableStringBuilder.setSpan(new xbc(hl.o()), 0, spannableStringBuilder.length(), i);
            spannableStringBuilder.append((CharSequence) " ");
        }
        int b4 = gi5.b(i6, (int) vb6Var.g, 1);
        int b5 = gi5.b(i6, (int) vb6Var.g, 2);
        TLRPC.TL_textWithEntities tL_textWithEntities = vb6Var.f;
        if (tL_textWithEntities != null) {
            CharSequence j0 = a77.j0(tL_textWithEntities, false, false, ntaVar.getPaint());
            this.w = j0;
            Typeface typeface = hl.a;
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
            if (subSequence.length() > b4 && !vb6Var.b) {
                i4 = 0;
                this.w = this.w.subSequence(0, b4);
            } else {
                i4 = 0;
            }
            CharSequence charSequence = this.w;
            if (charSequence instanceof Spannable) {
                Spannable spannable = (Spannable) charSequence;
                hm[] hmVarArr = (hm[]) spannable.getSpans(i4, charSequence.length(), hm.class);
                yv3[] yv3VarArr = (yv3[]) spannable.getSpans(i4, this.w.length(), yv3.class);
                if (hmVarArr.length + yv3VarArr.length > b5 && !vb6Var.b) {
                    ArrayList arrayList = new ArrayList();
                    int i9 = 0;
                    while (i9 < hmVarArr.length) {
                        hm[] hmVarArr2 = hmVarArr;
                        int i10 = i9;
                        arrayList.add(new Pair(Integer.valueOf(spannable.getSpanStart(hmVarArr2[i9])), Integer.valueOf(spannable.getSpanEnd(hmVarArr2[i10]))));
                        i9 = i10 + 1;
                        hmVarArr = hmVarArr2;
                    }
                    int i11 = 0;
                    while (i11 < yv3VarArr.length) {
                        int i12 = i11;
                        arrayList.add(new Pair(Integer.valueOf(spannable.getSpanStart(yv3VarArr[i11])), Integer.valueOf(spannable.getSpanEnd(yv3VarArr[i12]))));
                        i11 = i12 + 1;
                    }
                    Collections.sort(arrayList, new lb6((byte) 0));
                    if (!(this.w instanceof SpannableStringBuilder)) {
                        this.w = new SpannableStringBuilder(this.w);
                    }
                    for (int size = arrayList.size() - 1; size >= b5; size--) {
                        Pair pair = (Pair) arrayList.get(size);
                        ((SpannableStringBuilder) this.w).replace(((Integer) pair.first).intValue(), ((Integer) pair.second).intValue(), (CharSequence) "");
                    }
                }
            }
            if (!vb6Var.b) {
                this.w = hl.K2(this.w);
            }
            spannableStringBuilder.append(this.w);
        } else {
            z2 = true;
            str2 = " ";
            this.w = "";
        }
        ntaVar.setText(bw3.m(spannableStringBuilder, ntaVar.getPaint().getFontMetricsInt(), false, null, 0));
        this.e = null;
        if (vb6Var.b && vb6Var.g <= 0) {
            i2 = 0;
        } else {
            i2 = 8;
        }
        this.n.setVisibility(i2);
        long j = vb6Var.g;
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
            mb6Var.setWillNotDraw(!z3);
            mb6Var.invalidate();
            ntaVar.setShadowLayer(0.0f, 0.0f, 0.0f, 0);
            int M = hl.M(13.0f);
            int i14 = xrb.a;
            GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.RIGHT_LEFT, new int[]{b, b2});
            gradientDrawable.setShape(0);
            gradientDrawable.setCornerRadius(M);
            this.e = gradientDrawable;
            mb6Var.setBackground(gradientDrawable);
            Drawable drawable2 = this.e;
            if (!z) {
                f = 0.65f;
            }
            float f2 = f;
            this.f = f2;
            drawable2.setAlpha((int) (f2 * 255.0f));
            if (!vb6Var.e) {
                textView.setVisibility(0);
                textView.setText(h3b.X0(false, "⭐️ ".concat(xd6.E(vb6Var.g, ',')), 0.75f, this.I, 0.0f, 1.0f));
                textView2.setVisibility(8);
                textView2.setText("");
            } else {
                textView.setVisibility(8);
                textView.setText("");
                textView2.setVisibility(0);
                textView2.setBackground(xrb.b0(hl.M(13.0f), xrb.p1(0.25f, b3)));
                textView2.setText(h3b.X0(false, "⭐️ ".concat(xd6.E(vb6Var.g, ',')), 0.75f, this.H, hl.M(0.66f), 1.0f));
                gn2 gn2Var2 = this.H[0];
                if (gn2Var2 != null) {
                    gn2Var2.a = this.b;
                }
            }
        } else if (vb6Var.b) {
            this.a = false;
            mb6Var.setWillNotDraw(z2);
            ShapeDrawable b0 = xrb.b0(hl.M(13.0f), -16777216);
            this.e = b0;
            mb6Var.setBackground(b0);
            Drawable drawable3 = this.e;
            this.f = 0.5f;
            drawable3.setAlpha(127);
            ntaVar.setShadowLayer(0.0f, 0.0f, 0.0f, 0);
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
            spannableStringBuilder2.append((CharSequence) ig3.k(i6, vb6Var.c));
            spannableStringBuilder2.append((CharSequence) str2);
            int length2 = spannableStringBuilder2.length();
            spannableStringBuilder2.append((CharSequence) xd6.M0(2131748571, null));
            spannableStringBuilder2.setSpan(new nb6((byte) 0), length2, spannableStringBuilder2.length(), 33);
            this.r.setText(spannableStringBuilder2);
            this.s.setText(xd6.M0(2131748574, null));
            textView.setVisibility(8);
            textView2.setVisibility(8);
        } else {
            this.a = false;
            mb6Var.setWillNotDraw(true);
            ntaVar.setShadowLayer(hl.M(2.5f), 0.0f, hl.M(1.5f), xrb.p1(0.6f, -16777216));
            this.e = null;
            mb6Var.setBackground(null);
            textView.setVisibility(8);
            textView2.setVisibility(8);
        }
        mb6Var.invalidate();
    }

    public void setDrawStar(boolean z) {
        this.b = z;
        gn2 gn2Var = this.H[0];
        if (gn2Var != null && gn2Var.a != z) {
            gn2Var.a = z;
            this.F.invalidate();
        }
    }

    @Override
    public void setScrimHidden(boolean z) {
        se4.a(this, z);
    }
}
