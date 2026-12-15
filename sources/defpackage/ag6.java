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
public final class ag6 extends FrameLayout implements r06 {
    public final kza E;
    public final TextView F;
    public final TextView G;
    public final ip2[] H;
    public final ip2[] I;
    public int J;
    public ValueAnimator K;
    public fg6 L;
    public final Paint M;
    public boolean a;
    public boolean b;
    public final int c;
    public final boolean d;
    public Drawable e;
    public float f;
    public final wf6 h;
    public final LinearLayout n;
    public final kza r;
    public final kza s;
    public CharSequence w;
    public final mf0 x;
    public final ad0 y;

    public ag6(int i, Context context, boolean z) {
        super(context);
        this.a = false;
        this.b = true;
        this.f = 0.5f;
        this.H = new ip2[1];
        this.I = new ip2[1];
        this.M = new Paint(1);
        this.c = i;
        this.d = z;
        wf6 wf6Var = new wf6(this, context);
        this.h = wf6Var;
        wf6Var.setOrientation(0);
        addView(wf6Var, h3f.d(-2, -2.0f, 51, 0.0f, 0.5f, 0.0f, 0.5f));
        this.y = new ad0((yxb) null);
        mf0 mf0Var = new mf0(context);
        this.x = mf0Var;
        mf0Var.setRoundRadius(bm.M(11.0f));
        wf6Var.addView(mf0Var, h3f.q(22, 22, 0.0f, 51, 3, 2, 3, 2));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        wf6Var.addView(linearLayout, h3f.q(-2, -2, 1.0f, 51, 4, 3, 7, 3));
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.n = linearLayout2;
        linearLayout2.setOrientation(0);
        linearLayout2.setVisibility(8);
        linearLayout.addView(linearLayout2, h3f.o(-2, -2));
        kza kzaVar = new kza(context);
        this.r = kzaVar;
        kzaVar.setTextColor(-1);
        kzaVar.setTextSize(1, 14.0f);
        kzaVar.setGravity(3);
        kzaVar.setTypeface(bm.o());
        linearLayout2.addView(kzaVar, h3f.q(-2, -2, 1.0f, 51, 0, 0, 16, 0));
        kza kzaVar2 = new kza(context);
        this.s = kzaVar2;
        kzaVar2.setTextColor(cyb.p1(0.55f, -1));
        kzaVar2.setTextSize(1, 12.0f);
        kzaVar2.setGravity(5);
        linearLayout2.addView(kzaVar2, h3f.q(-2, -2, 0.0f, 53, 0, 0, 0, 0));
        kza kzaVar3 = new kza(context);
        this.E = kzaVar3;
        kzaVar3.setTextColor(-1);
        kzaVar3.setTextSize(1, 14.0f);
        kzaVar3.setShadowLayer(bm.M(2.5f), 0.0f, bm.M(1.5f), cyb.p1(0.6f, -16777216));
        rv7.i(kzaVar3);
        linearLayout.addView(kzaVar3, h3f.o(-2, -2));
        TextView textView = new TextView(context);
        this.F = textView;
        textView.setTextColor(-1);
        textView.setTextSize(1, 11.0f);
        textView.setPadding(bm.M(4.66f), 0, bm.M(4.66f), 0);
        textView.setVisibility(8);
        wf6Var.addView(textView, h3f.q(-2, 16, 0.0f, 21, -3, 0, 6, 0));
        TextView textView2 = new TextView(context);
        this.G = textView2;
        textView2.setTextColor(-1);
        textView2.setAlpha(0.65f);
        textView2.setTextSize(1, 11.0f);
        textView2.setVisibility(8);
        wf6Var.addView(textView2, h3f.q(-2, -2, 0.0f, 85, 0, 3, 10, 0));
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
        fg6 fg6Var = this.L;
        if (fg6Var != null && this.e != null) {
            this.J = fg6Var.a;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.K = ofFloat;
            ofFloat.addUpdateListener(new sf6(this, (byte) 1));
            this.K.addListener(new px4(this, (byte) 20));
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
        wf6 wf6Var = this.h;
        if (wf6Var.getBackground() == null) {
            int p1 = cyb.p1(f * 0.5f, -16777216);
            Paint paint = this.M;
            paint.setColor(p1);
            RectF rectF = bm.P;
            rectF.set(wf6Var.getX(), wf6Var.getY(), wf6Var.getX() + wf6Var.getWidth(), wf6Var.getY() + wf6Var.getHeight());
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

    public void set(fg6 fg6Var) {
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
        this.L = fg6Var;
        wf6 wf6Var = this.h;
        if ((fg6Var == null || this.J != fg6Var.a) && (valueAnimator = this.K) != null) {
            valueAnimator.cancel();
            this.K = null;
            Drawable drawable = this.e;
            if (drawable != null) {
                drawable.setAlpha((int) (this.f * 255.0f));
                wf6Var.invalidate();
            }
        }
        int i5 = (fg6Var.c > 0L ? 1 : (fg6Var.c == 0L ? 0 : -1));
        mf0 mf0Var = this.x;
        ad0 ad0Var = this.y;
        int i6 = this.c;
        if (i5 >= 0) {
            TLRPC.User X1 = lj7.s1(i6).X1(Long.valueOf(fg6Var.c));
            ad0Var.q(X1);
            mf0Var.g(X1, ad0Var);
            str = rlc.l(X1);
        } else {
            TLRPC.Chat M0 = lj7.s1(i6).M0(Long.valueOf(-fg6Var.c));
            ad0Var.p(M0);
            mf0Var.g(M0, ad0Var);
            if (M0 == null) {
                str = "";
            } else {
                str = M0.title;
            }
        }
        int b = nm5.b(i6, (int) fg6Var.g, 3);
        int b2 = nm5.b(i6, (int) fg6Var.g, 4);
        int b3 = nm5.b(i6, (int) fg6Var.g, 5);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        boolean z3 = fg6Var.b;
        String str3 = " ";
        boolean z4 = this.d;
        float f = 1.0f;
        kza kzaVar = this.E;
        if (z3 && fg6Var.g <= 0) {
            z = z4;
        } else {
            if (fg6Var.h > 0) {
                spannableStringBuilder.append((CharSequence) ("#" + fg6Var.h));
                z = z4;
                ip2 ip2Var = new ip2(0, new sf1(getContext(), fg6Var.h));
                ip2Var.s = bm.M(1.0f);
                spannableStringBuilder.setSpan(ip2Var, 0, spannableStringBuilder.length(), 33);
                spannableStringBuilder.append((CharSequence) "\u2009");
            } else {
                z = z4;
            }
            spannableStringBuilder.append(TextUtils.ellipsize(str, kzaVar.getPaint(), bm.M(100.0f), TextUtils.TruncateAt.END));
            if (z) {
                i = 33;
                spannableStringBuilder.setSpan(new yf6(), 0, spannableStringBuilder.length(), 33);
            } else {
                i = 33;
            }
            spannableStringBuilder.setSpan(new dic(bm.o()), 0, spannableStringBuilder.length(), i);
            spannableStringBuilder.append((CharSequence) " ");
        }
        int b4 = nm5.b(i6, (int) fg6Var.g, 1);
        int b5 = nm5.b(i6, (int) fg6Var.g, 2);
        TLRPC.TL_textWithEntities tL_textWithEntities = fg6Var.f;
        if (tL_textWithEntities == null) {
            str2 = " ";
            this.w = "";
        } else {
            CharSequence j0 = ab7.j0(tL_textWithEntities, false, false, kzaVar.getPaint());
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
            if (subSequence.length() > b4 && !fg6Var.b) {
                i4 = 0;
                this.w = this.w.subSequence(0, b4);
            } else {
                i4 = 0;
            }
            CharSequence charSequence = this.w;
            if (charSequence instanceof Spannable) {
                Spannable spannable = (Spannable) charSequence;
                bn[] bnVarArr = (bn[]) spannable.getSpans(i4, charSequence.length(), bn.class);
                ny3[] ny3VarArr = (ny3[]) spannable.getSpans(i4, this.w.length(), ny3.class);
                if (bnVarArr.length + ny3VarArr.length > b5 && !fg6Var.b) {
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
                    while (i11 < ny3VarArr.length) {
                        int i12 = i11;
                        arrayList.add(new Pair(Integer.valueOf(spannable.getSpanStart(ny3VarArr[i11])), Integer.valueOf(spannable.getSpanEnd(ny3VarArr[i12]))));
                        i11 = i12 + 1;
                    }
                    Collections.sort(arrayList, new tf6((byte) 1));
                    if (!(this.w instanceof SpannableStringBuilder)) {
                        this.w = new SpannableStringBuilder(this.w);
                    }
                    for (int size = arrayList.size() - 1; size >= b5; size--) {
                        Pair pair = (Pair) arrayList.get(size);
                        ((SpannableStringBuilder) this.w).replace(((Integer) pair.first).intValue(), ((Integer) pair.second).intValue(), (CharSequence) "");
                    }
                }
            }
            if (!fg6Var.b) {
                this.w = bm.M2(this.w);
            }
            spannableStringBuilder.append(this.w);
        }
        kzaVar.setText(qy3.m(spannableStringBuilder, kzaVar.getPaint().getFontMetricsInt(), false, null, 0));
        this.e = null;
        if (fg6Var.b && fg6Var.g <= 0) {
            i2 = 0;
        } else {
            i2 = 8;
        }
        this.n.setVisibility(i2);
        long j = fg6Var.g;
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
            wf6Var.setWillNotDraw(!z2);
            wf6Var.invalidate();
            kzaVar.setShadowLayer(0.0f, 0.0f, 0.0f, 0);
            int M = bm.M(13.0f);
            int i14 = cyb.a;
            GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.RIGHT_LEFT, new int[]{b, b2});
            gradientDrawable.setShape(0);
            gradientDrawable.setCornerRadius(M);
            this.e = gradientDrawable;
            wf6Var.setBackground(gradientDrawable);
            Drawable drawable2 = this.e;
            if (!z) {
                f = 0.65f;
            }
            float f2 = f;
            this.f = f2;
            drawable2.setAlpha((int) (f2 * 255.0f));
            if (!fg6Var.e) {
                textView.setVisibility(0);
                textView.setText(j9b.Z0(false, "⭐️ ".concat(hi6.E(fg6Var.g, ',')), 0.75f, this.I, 0.0f, 1.0f));
                textView2.setVisibility(8);
                textView2.setText("");
            } else {
                textView.setVisibility(8);
                textView.setText("");
                textView2.setVisibility(0);
                textView2.setBackground(cyb.Y(bm.M(13.0f), cyb.p1(0.25f, b3)));
                textView2.setText(j9b.Z0(false, "⭐️ ".concat(hi6.E(fg6Var.g, ',')), 0.75f, this.H, bm.M(0.66f), 1.0f));
                ip2 ip2Var2 = this.H[0];
                if (ip2Var2 != null) {
                    ip2Var2.a = this.b;
                }
            }
        } else if (fg6Var.b) {
            this.a = false;
            wf6Var.setWillNotDraw(true);
            ShapeDrawable Y = cyb.Y(bm.M(13.0f), -16777216);
            this.e = Y;
            wf6Var.setBackground(Y);
            Drawable drawable3 = this.e;
            this.f = 0.5f;
            drawable3.setAlpha(127);
            kzaVar.setShadowLayer(0.0f, 0.0f, 0.0f, 0);
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
            spannableStringBuilder2.append((CharSequence) si3.k(i6, fg6Var.c));
            spannableStringBuilder2.append((CharSequence) str2);
            int length2 = spannableStringBuilder2.length();
            spannableStringBuilder2.append((CharSequence) hi6.M0(2131748543, null));
            spannableStringBuilder2.setSpan(new xf6((byte) 0), length2, spannableStringBuilder2.length(), 33);
            this.r.setText(spannableStringBuilder2);
            this.s.setText(hi6.M0(2131748546, null));
            textView.setVisibility(8);
            textView2.setVisibility(8);
        } else {
            this.a = false;
            wf6Var.setWillNotDraw(true);
            kzaVar.setShadowLayer(bm.M(2.5f), 0.0f, bm.M(1.5f), cyb.p1(0.6f, -16777216));
            this.e = null;
            wf6Var.setBackground(null);
            textView.setVisibility(8);
            textView2.setVisibility(8);
        }
        wf6Var.invalidate();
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
        io4.a(this, z);
    }
}
