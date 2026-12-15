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
public final class bg6 extends FrameLayout implements s06 {
    public final lza E;
    public final TextView F;
    public final TextView G;
    public final ip2[] H;
    public final ip2[] I;
    public int J;
    public ValueAnimator K;
    public gg6 L;
    public final Paint M;
    public boolean a;
    public boolean b;
    public final int c;
    public final boolean d;
    public Drawable e;
    public float f;
    public final xf6 h;
    public final LinearLayout n;
    public final lza r;
    public final lza s;
    public CharSequence w;
    public final mf0 x;
    public final ad0 y;

    public bg6(int i, Context context, boolean z) {
        super(context);
        this.a = false;
        this.b = true;
        this.f = 0.5f;
        this.H = new ip2[1];
        this.I = new ip2[1];
        this.M = new Paint(1);
        this.c = i;
        this.d = z;
        xf6 xf6Var = new xf6(this, context);
        this.h = xf6Var;
        xf6Var.setOrientation(0);
        addView(xf6Var, j3f.d(-2, -2.0f, 51, 0.0f, 0.5f, 0.0f, 0.5f));
        this.y = new ad0((ayb) null);
        mf0 mf0Var = new mf0(context);
        this.x = mf0Var;
        mf0Var.setRoundRadius(bm.M(11.0f));
        xf6Var.addView(mf0Var, j3f.q(22, 22, 0.0f, 51, 3, 2, 3, 2));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        xf6Var.addView(linearLayout, j3f.q(-2, -2, 1.0f, 51, 4, 3, 7, 3));
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.n = linearLayout2;
        linearLayout2.setOrientation(0);
        linearLayout2.setVisibility(8);
        linearLayout.addView(linearLayout2, j3f.o(-2, -2));
        lza lzaVar = new lza(context);
        this.r = lzaVar;
        lzaVar.setTextColor(-1);
        lzaVar.setTextSize(1, 14.0f);
        lzaVar.setGravity(3);
        lzaVar.setTypeface(bm.o());
        linearLayout2.addView(lzaVar, j3f.q(-2, -2, 1.0f, 51, 0, 0, 16, 0));
        lza lzaVar2 = new lza(context);
        this.s = lzaVar2;
        lzaVar2.setTextColor(eyb.p1(0.55f, -1));
        lzaVar2.setTextSize(1, 12.0f);
        lzaVar2.setGravity(5);
        linearLayout2.addView(lzaVar2, j3f.q(-2, -2, 0.0f, 53, 0, 0, 0, 0));
        lza lzaVar3 = new lza(context);
        this.E = lzaVar3;
        lzaVar3.setTextColor(-1);
        lzaVar3.setTextSize(1, 14.0f);
        lzaVar3.setShadowLayer(bm.M(2.5f), 0.0f, bm.M(1.5f), eyb.p1(0.6f, -16777216));
        sv7.i(lzaVar3);
        linearLayout.addView(lzaVar3, j3f.o(-2, -2));
        TextView textView = new TextView(context);
        this.F = textView;
        textView.setTextColor(-1);
        textView.setTextSize(1, 11.0f);
        textView.setPadding(bm.M(4.66f), 0, bm.M(4.66f), 0);
        textView.setVisibility(8);
        xf6Var.addView(textView, j3f.q(-2, 16, 0.0f, 21, -3, 0, 6, 0));
        TextView textView2 = new TextView(context);
        this.G = textView2;
        textView2.setTextColor(-1);
        textView2.setAlpha(0.65f);
        textView2.setTextSize(1, 11.0f);
        textView2.setVisibility(8);
        xf6Var.addView(textView2, j3f.q(-2, -2, 0.0f, 85, 0, 3, 10, 0));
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
        gg6 gg6Var = this.L;
        if (gg6Var != null && this.e != null) {
            this.J = gg6Var.a;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.K = ofFloat;
            ofFloat.addUpdateListener(new tf6(this, (byte) 1));
            this.K.addListener(new qx4(this, (byte) 20));
            this.K.setDuration(350L);
            this.K.setInterpolator(f73.h);
            this.K.start();
        }
    }

    @Override
    public final void d(RectF rectF) {
        rectF.set(0.0f, 0.0f, getWidth(), getHeight());
    }

    @Override
    public final void e(Canvas canvas, float f) {
        xf6 xf6Var = this.h;
        if (xf6Var.getBackground() == null) {
            int p1 = eyb.p1(f * 0.5f, -16777216);
            Paint paint = this.M;
            paint.setColor(p1);
            RectF rectF = bm.P;
            rectF.set(xf6Var.getX(), xf6Var.getY(), xf6Var.getX() + xf6Var.getWidth(), xf6Var.getY() + xf6Var.getHeight());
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

    public void set(gg6 gg6Var) {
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
        this.L = gg6Var;
        xf6 xf6Var = this.h;
        if ((gg6Var == null || this.J != gg6Var.a) && (valueAnimator = this.K) != null) {
            valueAnimator.cancel();
            this.K = null;
            Drawable drawable = this.e;
            if (drawable != null) {
                drawable.setAlpha((int) (this.f * 255.0f));
                xf6Var.invalidate();
            }
        }
        int i5 = (gg6Var.c > 0L ? 1 : (gg6Var.c == 0L ? 0 : -1));
        mf0 mf0Var = this.x;
        ad0 ad0Var = this.y;
        int i6 = this.c;
        if (i5 >= 0) {
            TLRPC.User X1 = mj7.s1(i6).X1(Long.valueOf(gg6Var.c));
            ad0Var.q(X1);
            mf0Var.g(X1, ad0Var);
            str = tlc.l(X1);
        } else {
            TLRPC.Chat M0 = mj7.s1(i6).M0(Long.valueOf(-gg6Var.c));
            ad0Var.p(M0);
            mf0Var.g(M0, ad0Var);
            if (M0 == null) {
                str = "";
            } else {
                str = M0.title;
            }
        }
        int b = om5.b(i6, (int) gg6Var.g, 3);
        int b2 = om5.b(i6, (int) gg6Var.g, 4);
        int b3 = om5.b(i6, (int) gg6Var.g, 5);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        boolean z3 = gg6Var.b;
        String str3 = " ";
        boolean z4 = this.d;
        float f = 1.0f;
        lza lzaVar = this.E;
        if (z3 && gg6Var.g <= 0) {
            z = z4;
        } else {
            if (gg6Var.h > 0) {
                spannableStringBuilder.append((CharSequence) ("#" + gg6Var.h));
                z = z4;
                ip2 ip2Var = new ip2(0, new sf1(getContext(), gg6Var.h));
                ip2Var.s = bm.M(1.0f);
                spannableStringBuilder.setSpan(ip2Var, 0, spannableStringBuilder.length(), 33);
                spannableStringBuilder.append((CharSequence) "\u2009");
            } else {
                z = z4;
            }
            spannableStringBuilder.append(TextUtils.ellipsize(str, lzaVar.getPaint(), bm.M(100.0f), TextUtils.TruncateAt.END));
            if (z) {
                i = 33;
                spannableStringBuilder.setSpan(new zf6(), 0, spannableStringBuilder.length(), 33);
            } else {
                i = 33;
            }
            spannableStringBuilder.setSpan(new fic(bm.o()), 0, spannableStringBuilder.length(), i);
            spannableStringBuilder.append((CharSequence) " ");
        }
        int b4 = om5.b(i6, (int) gg6Var.g, 1);
        int b5 = om5.b(i6, (int) gg6Var.g, 2);
        TLRPC.TL_textWithEntities tL_textWithEntities = gg6Var.f;
        if (tL_textWithEntities == null) {
            str2 = " ";
            this.w = "";
        } else {
            CharSequence j0 = bb7.j0(tL_textWithEntities, false, false, lzaVar.getPaint());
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
            if (subSequence.length() > b4 && !gg6Var.b) {
                i4 = 0;
                this.w = this.w.subSequence(0, b4);
            } else {
                i4 = 0;
            }
            CharSequence charSequence = this.w;
            if (charSequence instanceof Spannable) {
                Spannable spannable = (Spannable) charSequence;
                bn[] bnVarArr = (bn[]) spannable.getSpans(i4, charSequence.length(), bn.class);
                oy3[] oy3VarArr = (oy3[]) spannable.getSpans(i4, this.w.length(), oy3.class);
                if (bnVarArr.length + oy3VarArr.length > b5 && !gg6Var.b) {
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
                    while (i11 < oy3VarArr.length) {
                        int i12 = i11;
                        arrayList.add(new Pair(Integer.valueOf(spannable.getSpanStart(oy3VarArr[i11])), Integer.valueOf(spannable.getSpanEnd(oy3VarArr[i12]))));
                        i11 = i12 + 1;
                    }
                    Collections.sort(arrayList, new uf6((byte) 1));
                    if (!(this.w instanceof SpannableStringBuilder)) {
                        this.w = new SpannableStringBuilder(this.w);
                    }
                    for (int size = arrayList.size() - 1; size >= b5; size--) {
                        Pair pair = (Pair) arrayList.get(size);
                        ((SpannableStringBuilder) this.w).replace(((Integer) pair.first).intValue(), ((Integer) pair.second).intValue(), (CharSequence) "");
                    }
                }
            }
            if (!gg6Var.b) {
                this.w = bm.M2(this.w);
            }
            spannableStringBuilder.append(this.w);
        }
        lzaVar.setText(ry3.m(spannableStringBuilder, lzaVar.getPaint().getFontMetricsInt(), false, null, 0));
        this.e = null;
        if (gg6Var.b && gg6Var.g <= 0) {
            i2 = 0;
        } else {
            i2 = 8;
        }
        this.n.setVisibility(i2);
        long j = gg6Var.g;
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
            xf6Var.setWillNotDraw(!z2);
            xf6Var.invalidate();
            lzaVar.setShadowLayer(0.0f, 0.0f, 0.0f, 0);
            int M = bm.M(13.0f);
            int i14 = eyb.a;
            GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.RIGHT_LEFT, new int[]{b, b2});
            gradientDrawable.setShape(0);
            gradientDrawable.setCornerRadius(M);
            this.e = gradientDrawable;
            xf6Var.setBackground(gradientDrawable);
            Drawable drawable2 = this.e;
            if (!z) {
                f = 0.65f;
            }
            float f2 = f;
            this.f = f2;
            drawable2.setAlpha((int) (f2 * 255.0f));
            if (!gg6Var.e) {
                textView.setVisibility(0);
                textView.setText(k9b.Z0(false, "⭐️ ".concat(ii6.E(gg6Var.g, ',')), 0.75f, this.I, 0.0f, 1.0f));
                textView2.setVisibility(8);
                textView2.setText("");
            } else {
                textView.setVisibility(8);
                textView.setText("");
                textView2.setVisibility(0);
                textView2.setBackground(eyb.Y(bm.M(13.0f), eyb.p1(0.25f, b3)));
                textView2.setText(k9b.Z0(false, "⭐️ ".concat(ii6.E(gg6Var.g, ',')), 0.75f, this.H, bm.M(0.66f), 1.0f));
                ip2 ip2Var2 = this.H[0];
                if (ip2Var2 != null) {
                    ip2Var2.a = this.b;
                }
            }
        } else if (gg6Var.b) {
            this.a = false;
            xf6Var.setWillNotDraw(true);
            ShapeDrawable Y = eyb.Y(bm.M(13.0f), -16777216);
            this.e = Y;
            xf6Var.setBackground(Y);
            Drawable drawable3 = this.e;
            this.f = 0.5f;
            drawable3.setAlpha(127);
            lzaVar.setShadowLayer(0.0f, 0.0f, 0.0f, 0);
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
            spannableStringBuilder2.append((CharSequence) si3.k(i6, gg6Var.c));
            spannableStringBuilder2.append((CharSequence) str2);
            int length2 = spannableStringBuilder2.length();
            spannableStringBuilder2.append((CharSequence) ii6.M0(2131748543, null));
            spannableStringBuilder2.setSpan(new yf6((byte) 0), length2, spannableStringBuilder2.length(), 33);
            this.r.setText(spannableStringBuilder2);
            this.s.setText(ii6.M0(2131748546, null));
            textView.setVisibility(8);
            textView2.setVisibility(8);
        } else {
            this.a = false;
            xf6Var.setWillNotDraw(true);
            lzaVar.setShadowLayer(bm.M(2.5f), 0.0f, bm.M(1.5f), eyb.p1(0.6f, -16777216));
            this.e = null;
            xf6Var.setBackground(null);
            textView.setVisibility(8);
            textView2.setVisibility(8);
        }
        xf6Var.invalidate();
    }

    public void setDrawStar(boolean z) {
        this.b = z;
        ip2 ip2Var = this.H[0];
        if (ip2Var != null && ip2Var.a != z) {
            ip2Var.a = z;
            this.F.invalidate();
        }
    }

    @Override
    public void setScrimHidden(boolean z) {
        jo4.a(this, z);
    }
}
