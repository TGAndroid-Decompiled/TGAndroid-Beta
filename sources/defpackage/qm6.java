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
public final class qm6 extends FrameLayout implements f76 {
    public final e9b H;
    public final TextView I;
    public final TextView J;
    public final pr2[] K;
    public final pr2[] L;
    public int M;
    public ValueAnimator N;
    public vm6 O;
    public final Paint P;
    public boolean a;
    public boolean b;
    public final int c;
    public final boolean d;
    public Drawable e;
    public float f;
    public final mm6 h;
    public final LinearLayout n;
    public final e9b r;
    public final e9b s;
    public CharSequence w;
    public final yg0 x;
    public final le0 y;

    public qm6(int i, Context context, boolean z) {
        super(context);
        this.a = false;
        this.b = true;
        this.f = 0.5f;
        this.K = new pr2[1];
        this.L = new pr2[1];
        this.P = new Paint(1);
        this.c = i;
        this.d = z;
        mm6 mm6Var = new mm6(this, context);
        this.h = mm6Var;
        mm6Var.setOrientation(0);
        addView(mm6Var, mgf.d(-2, -2.0f, 51, 0.0f, 0.5f, 0.0f, 0.5f));
        this.y = new le0((h8c) null);
        yg0 yg0Var = new yg0(context);
        this.x = yg0Var;
        yg0Var.setRoundRadius(cn.M(11.0f));
        mm6Var.addView(yg0Var, mgf.q(22, 22, 0.0f, 51, 3, 2, 3, 2));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        mm6Var.addView(linearLayout, mgf.q(-2, -2, 1.0f, 51, 4, 3, 7, 3));
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.n = linearLayout2;
        linearLayout2.setOrientation(0);
        linearLayout2.setVisibility(8);
        linearLayout.addView(linearLayout2, mgf.o(-2, -2));
        e9b e9bVar = new e9b(context);
        this.r = e9bVar;
        e9bVar.setTextColor(-1);
        e9bVar.setTextSize(1, 14.0f);
        e9bVar.setGravity(3);
        e9bVar.setTypeface(cn.o());
        linearLayout2.addView(e9bVar, mgf.q(-2, -2, 1.0f, 51, 0, 0, 16, 0));
        e9b e9bVar2 = new e9b(context);
        this.s = e9bVar2;
        e9bVar2.setTextColor(l8c.q1(0.55f, -1));
        e9bVar2.setTextSize(1, 12.0f);
        e9bVar2.setGravity(5);
        linearLayout2.addView(e9bVar2, mgf.q(-2, -2, 0.0f, 53, 0, 0, 0, 0));
        e9b e9bVar3 = new e9b(context);
        this.H = e9bVar3;
        e9bVar3.setTextColor(-1);
        e9bVar3.setTextSize(1, 14.0f);
        e9bVar3.setShadowLayer(cn.M(2.5f), 0.0f, cn.M(1.5f), l8c.q1(0.6f, -16777216));
        j38.i(e9bVar3);
        linearLayout.addView(e9bVar3, mgf.o(-2, -2));
        TextView textView = new TextView(context);
        this.I = textView;
        textView.setTextColor(-1);
        textView.setTextSize(1, 11.0f);
        textView.setPadding(cn.M(4.66f), 0, cn.M(4.66f), 0);
        textView.setVisibility(8);
        mm6Var.addView(textView, mgf.q(-2, 16, 0.0f, 21, -3, 0, 6, 0));
        TextView textView2 = new TextView(context);
        this.J = textView2;
        textView2.setTextColor(-1);
        textView2.setAlpha(0.65f);
        textView2.setTextSize(1, 11.0f);
        textView2.setVisibility(8);
        mm6Var.addView(textView2, mgf.q(-2, -2, 0.0f, 85, 0, 3, 10, 0));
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
        vm6 vm6Var = this.O;
        if (vm6Var != null && this.e != null) {
            this.M = vm6Var.a;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.N = ofFloat;
            ofFloat.addUpdateListener(new bm6(this, (byte) 3));
            this.N.addListener(new so4(this, (byte) 22));
            this.N.setDuration(350L);
            this.N.setInterpolator(m93.h);
            this.N.start();
        }
    }

    @Override
    public final void d(RectF rectF) {
        rectF.set(0.0f, 0.0f, getWidth(), getHeight());
    }

    @Override
    public final void e(Canvas canvas, float f) {
        mm6 mm6Var = this.h;
        if (mm6Var.getBackground() == null) {
            int q1 = l8c.q1(f * 0.5f, -16777216);
            Paint paint = this.P;
            paint.setColor(q1);
            RectF rectF = cn.P;
            rectF.set(mm6Var.getX(), mm6Var.getY(), mm6Var.getX() + mm6Var.getWidth(), mm6Var.getY() + mm6Var.getHeight());
            canvas.drawRoundRect(rectF, cn.M(13.0f), cn.M(13.0f), paint);
        }
        draw(canvas);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        setPivotX(0.0f);
        setPivotY(getMeasuredHeight());
    }

    public void set(vm6 vm6Var) {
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
        this.O = vm6Var;
        mm6 mm6Var = this.h;
        if ((vm6Var == null || this.M != vm6Var.a) && (valueAnimator = this.N) != null) {
            valueAnimator.cancel();
            this.N = null;
            Drawable drawable = this.e;
            if (drawable != null) {
                drawable.setAlpha((int) (this.f * 255.0f));
                mm6Var.invalidate();
            }
        }
        int i5 = (vm6Var.c > 0L ? 1 : (vm6Var.c == 0L ? 0 : -1));
        yg0 yg0Var = this.x;
        le0 le0Var = this.y;
        int i6 = this.c;
        if (i5 >= 0) {
            TLRPC.User a2 = pq7.v1(i6).a2(Long.valueOf(vm6Var.c));
            le0Var.q(a2);
            yg0Var.g(a2, le0Var);
            str = uwc.l(a2);
        } else {
            TLRPC.Chat N0 = pq7.v1(i6).N0(Long.valueOf(-vm6Var.c));
            le0Var.p(N0);
            yg0Var.g(N0, le0Var);
            if (N0 == null) {
                str = "";
            } else {
                str = N0.title;
            }
        }
        int b = ps5.b(i6, (int) vm6Var.g, 3);
        int b2 = ps5.b(i6, (int) vm6Var.g, 4);
        int b3 = ps5.b(i6, (int) vm6Var.g, 5);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        boolean z3 = vm6Var.b;
        String str3 = " ";
        boolean z4 = this.d;
        float f = 1.0f;
        e9b e9bVar = this.H;
        if (z3 && vm6Var.g <= 0) {
            z = z4;
        } else {
            if (vm6Var.h > 0) {
                spannableStringBuilder.append((CharSequence) ("#" + vm6Var.h));
                z = z4;
                pr2 pr2Var = new pr2(0, new ih1(getContext(), vm6Var.h));
                pr2Var.s = cn.M(1.0f);
                spannableStringBuilder.setSpan(pr2Var, 0, spannableStringBuilder.length(), 33);
                spannableStringBuilder.append((CharSequence) "\u2009");
            } else {
                z = z4;
            }
            spannableStringBuilder.append(TextUtils.ellipsize(str, e9bVar.getPaint(), cn.M(100.0f), TextUtils.TruncateAt.END));
            if (z) {
                i = 33;
                spannableStringBuilder.setSpan(new om6(), 0, spannableStringBuilder.length(), 33);
            } else {
                i = 33;
            }
            spannableStringBuilder.setSpan(new etc(cn.o()), 0, spannableStringBuilder.length(), i);
            spannableStringBuilder.append((CharSequence) " ");
        }
        int b4 = ps5.b(i6, (int) vm6Var.g, 1);
        int b5 = ps5.b(i6, (int) vm6Var.g, 2);
        TLRPC.TL_textWithEntities tL_textWithEntities = vm6Var.f;
        if (tL_textWithEntities == null) {
            str2 = " ";
            this.w = "";
        } else {
            CharSequence k0 = fi7.k0(tL_textWithEntities, false, false, e9bVar.getPaint());
            this.w = k0;
            Typeface typeface = cn.a;
            if (k0 == null) {
                str2 = " ";
                subSequence = null;
            } else {
                int length = k0.length();
                int i7 = 0;
                while (true) {
                    if (i7 < length) {
                        char charAt = k0.charAt(i7);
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
                        char charAt2 = k0.charAt(i8 - 1);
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
                if (i7 <= 0 && i8 >= k0.length()) {
                    subSequence = k0;
                } else {
                    subSequence = k0.subSequence(i7, i8);
                }
            }
            this.w = subSequence;
            if (subSequence.length() > b4 && !vm6Var.b) {
                i4 = 0;
                this.w = this.w.subSequence(0, b4);
            } else {
                i4 = 0;
            }
            CharSequence charSequence = this.w;
            if (charSequence instanceof Spannable) {
                Spannable spannable = (Spannable) charSequence;
                co[] coVarArr = (co[]) spannable.getSpans(i4, charSequence.length(), co.class);
                r24[] r24VarArr = (r24[]) spannable.getSpans(i4, this.w.length(), r24.class);
                if (coVarArr.length + r24VarArr.length > b5 && !vm6Var.b) {
                    ArrayList arrayList = new ArrayList();
                    int i9 = 0;
                    while (i9 < coVarArr.length) {
                        co[] coVarArr2 = coVarArr;
                        int i10 = i9;
                        arrayList.add(new Pair(Integer.valueOf(spannable.getSpanStart(coVarArr2[i9])), Integer.valueOf(spannable.getSpanEnd(coVarArr2[i10]))));
                        i9 = i10 + 1;
                        coVarArr = coVarArr2;
                    }
                    int i11 = 0;
                    while (i11 < r24VarArr.length) {
                        int i12 = i11;
                        arrayList.add(new Pair(Integer.valueOf(spannable.getSpanStart(r24VarArr[i11])), Integer.valueOf(spannable.getSpanEnd(r24VarArr[i12]))));
                        i11 = i12 + 1;
                    }
                    Collections.sort(arrayList, new jm6((byte) 1));
                    if (!(this.w instanceof SpannableStringBuilder)) {
                        this.w = new SpannableStringBuilder(this.w);
                    }
                    for (int size = arrayList.size() - 1; size >= b5; size--) {
                        Pair pair = (Pair) arrayList.get(size);
                        ((SpannableStringBuilder) this.w).replace(((Integer) pair.first).intValue(), ((Integer) pair.second).intValue(), (CharSequence) "");
                    }
                }
            }
            if (!vm6Var.b) {
                this.w = cn.N2(this.w);
            }
            spannableStringBuilder.append(this.w);
        }
        e9bVar.setText(u24.m(spannableStringBuilder, e9bVar.getPaint().getFontMetricsInt(), false, null, 0));
        this.e = null;
        if (vm6Var.b && vm6Var.g <= 0) {
            i2 = 0;
        } else {
            i2 = 8;
        }
        this.n.setVisibility(i2);
        long j = vm6Var.g;
        int i13 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        TextView textView = this.J;
        TextView textView2 = this.I;
        if (i13 > 0) {
            if (j >= 250) {
                z2 = true;
            } else {
                z2 = false;
            }
            this.a = z2;
            mm6Var.setWillNotDraw(!z2);
            mm6Var.invalidate();
            e9bVar.setShadowLayer(0.0f, 0.0f, 0.0f, 0);
            int M = cn.M(13.0f);
            int i14 = l8c.a;
            GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.RIGHT_LEFT, new int[]{b, b2});
            gradientDrawable.setShape(0);
            gradientDrawable.setCornerRadius(M);
            this.e = gradientDrawable;
            mm6Var.setBackground(gradientDrawable);
            Drawable drawable2 = this.e;
            if (!z) {
                f = 0.65f;
            }
            float f2 = f;
            this.f = f2;
            drawable2.setAlpha((int) (f2 * 255.0f));
            if (!vm6Var.e) {
                textView.setVisibility(0);
                textView.setText(djb.g1(false, "⭐️ ".concat(xo6.E(vm6Var.g, ',')), 0.75f, this.L, 0.0f, 0.0f, 1.0f));
                textView2.setVisibility(8);
                textView2.setText("");
            } else {
                textView.setVisibility(8);
                textView.setText("");
                textView2.setVisibility(0);
                textView2.setBackground(l8c.Z(cn.M(13.0f), l8c.q1(0.25f, b3)));
                textView2.setText(djb.g1(false, "⭐️ ".concat(xo6.E(vm6Var.g, ',')), 0.75f, this.K, 0.0f, cn.M(0.66f), 1.0f));
                pr2 pr2Var2 = this.K[0];
                if (pr2Var2 != null) {
                    pr2Var2.a = this.b;
                }
            }
        } else if (vm6Var.b) {
            this.a = false;
            mm6Var.setWillNotDraw(true);
            ShapeDrawable Z = l8c.Z(cn.M(13.0f), -16777216);
            this.e = Z;
            mm6Var.setBackground(Z);
            Drawable drawable3 = this.e;
            this.f = 0.5f;
            drawable3.setAlpha(127);
            e9bVar.setShadowLayer(0.0f, 0.0f, 0.0f, 0);
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
            spannableStringBuilder2.append((CharSequence) km3.k(i6, vm6Var.c));
            spannableStringBuilder2.append((CharSequence) str2);
            int length2 = spannableStringBuilder2.length();
            spannableStringBuilder2.append((CharSequence) xo6.M0(2131748461, null));
            spannableStringBuilder2.setSpan(new nm6((byte) 0), length2, spannableStringBuilder2.length(), 33);
            this.r.setText(spannableStringBuilder2);
            this.s.setText(xo6.M0(2131748464, null));
            textView.setVisibility(8);
            textView2.setVisibility(8);
        } else {
            this.a = false;
            mm6Var.setWillNotDraw(true);
            e9bVar.setShadowLayer(cn.M(2.5f), 0.0f, cn.M(1.5f), l8c.q1(0.6f, -16777216));
            this.e = null;
            mm6Var.setBackground(null);
            textView.setVisibility(8);
            textView2.setVisibility(8);
        }
        mm6Var.invalidate();
    }

    public void setDrawStar(boolean z) {
        this.b = z;
        pr2 pr2Var = this.K[0];
        if (pr2Var != null && pr2Var.a != z) {
            pr2Var.a = z;
            this.I.invalidate();
        }
    }

    @Override
    public void setScrimHidden(boolean z) {
        rl4.b(this, z);
    }
}
