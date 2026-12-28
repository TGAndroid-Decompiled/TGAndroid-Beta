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
public final class dg6 extends FrameLayout implements f16 {
    public final vxa H;
    public final TextView I;
    public final TextView J;
    public final so2[] K;
    public final so2[] L;
    public int M;
    public ValueAnimator N;
    public ig6 O;
    public final Paint P;
    public boolean a;
    public boolean b;
    public final int c;
    public final boolean d;
    public Drawable e;
    public float f;
    public final zf6 h;
    public final LinearLayout n;
    public final vxa r;
    public final vxa s;
    public CharSequence w;
    public final cg0 x;
    public final sd0 y;

    public dg6(int i, Context context, boolean z) {
        super(context);
        this.a = false;
        this.b = true;
        this.f = 0.5f;
        this.K = new so2[1];
        this.L = new so2[1];
        this.P = new Paint(1);
        this.c = i;
        this.d = z;
        zf6 zf6Var = new zf6(this, context);
        this.h = zf6Var;
        zf6Var.setOrientation(0);
        addView(zf6Var, nqh.d(-2, -2.0f, 51, 0.0f, 0.5f, 0.0f, 0.5f));
        this.y = new sd0((wie) null);
        cg0 cg0Var = new cg0(context);
        this.x = cg0Var;
        cg0Var.setRoundRadius(nm.M(11.0f));
        zf6Var.addView(cg0Var, nqh.q(22, 22, 0.0f, 51, 3, 2, 3, 2));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        zf6Var.addView(linearLayout, nqh.q(-2, -2, 1.0f, 51, 4, 3, 7, 3));
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.n = linearLayout2;
        linearLayout2.setOrientation(0);
        linearLayout2.setVisibility(8);
        linearLayout.addView(linearLayout2, nqh.o(-2, -2));
        vxa vxaVar = new vxa(context);
        this.r = vxaVar;
        vxaVar.setTextColor(-1);
        vxaVar.setTextSize(1, 14.0f);
        vxaVar.setGravity(3);
        vxaVar.setTypeface(nm.o());
        linearLayout2.addView(vxaVar, nqh.q(-2, -2, 1.0f, 51, 0, 0, 16, 0));
        vxa vxaVar2 = new vxa(context);
        this.s = vxaVar2;
        vxaVar2.setTextColor(aje.q1(0.55f, -1));
        vxaVar2.setTextSize(1, 12.0f);
        vxaVar2.setGravity(5);
        linearLayout2.addView(vxaVar2, nqh.q(-2, -2, 0.0f, 53, 0, 0, 0, 0));
        vxa vxaVar3 = new vxa(context);
        this.H = vxaVar3;
        vxaVar3.setTextColor(-1);
        vxaVar3.setTextSize(1, 14.0f);
        vxaVar3.setShadowLayer(nm.M(2.5f), 0.0f, nm.M(1.5f), aje.q1(0.6f, -16777216));
        yv7.i(vxaVar3);
        linearLayout.addView(vxaVar3, nqh.o(-2, -2));
        TextView textView = new TextView(context);
        this.I = textView;
        textView.setTextColor(-1);
        textView.setTextSize(1, 11.0f);
        textView.setPadding(nm.M(4.66f), 0, nm.M(4.66f), 0);
        textView.setVisibility(8);
        zf6Var.addView(textView, nqh.q(-2, 16, 0.0f, 21, -3, 0, 6, 0));
        TextView textView2 = new TextView(context);
        this.J = textView2;
        textView2.setTextColor(-1);
        textView2.setAlpha(0.65f);
        textView2.setTextSize(1, 11.0f);
        textView2.setVisibility(8);
        zf6Var.addView(textView2, nqh.q(-2, -2, 0.0f, 85, 0, 3, 10, 0));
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
        ig6 ig6Var = this.O;
        if (ig6Var != null && this.e != null) {
            this.M = ig6Var.a;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.N = ofFloat;
            ofFloat.addUpdateListener(new ja6(this, (byte) 4));
            this.N.addListener(new ti4(this, (byte) 23));
            this.N.setDuration(350L);
            this.N.setInterpolator(h63.h);
            this.N.start();
        }
    }

    @Override
    public final void d(RectF rectF) {
        rectF.set(0.0f, 0.0f, getWidth(), getHeight());
    }

    @Override
    public final void e(Canvas canvas, float f) {
        zf6 zf6Var = this.h;
        if (zf6Var.getBackground() == null) {
            int q1 = aje.q1(f * 0.5f, -16777216);
            Paint paint = this.P;
            paint.setColor(q1);
            RectF rectF = nm.P;
            rectF.set(zf6Var.getX(), zf6Var.getY(), zf6Var.getX() + zf6Var.getWidth(), zf6Var.getY() + zf6Var.getHeight());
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

    public void set(ig6 ig6Var) {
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
        this.O = ig6Var;
        zf6 zf6Var = this.h;
        if ((ig6Var == null || this.M != ig6Var.a) && (valueAnimator = this.N) != null) {
            valueAnimator.cancel();
            this.N = null;
            Drawable drawable = this.e;
            if (drawable != null) {
                drawable.setAlpha((int) (this.f * 255.0f));
                zf6Var.invalidate();
            }
        }
        int i5 = (ig6Var.c > 0L ? 1 : (ig6Var.c == 0L ? 0 : -1));
        cg0 cg0Var = this.x;
        sd0 sd0Var = this.y;
        int i6 = this.c;
        if (i5 >= 0) {
            qzc b2 = gj7.w1(i6).b2(Long.valueOf(ig6Var.c));
            sd0Var.p(b2);
            cg0Var.g(b2, sd0Var);
            str = n6f.l(b2);
        } else {
            tub O0 = gj7.w1(i6).O0(Long.valueOf(-ig6Var.c));
            sd0Var.o(O0);
            cg0Var.g(O0, sd0Var);
            if (O0 == null) {
                str = "";
            } else {
                str = O0.title;
            }
        }
        int b = rm5.b(i6, (int) ig6Var.g, 3);
        int b3 = rm5.b(i6, (int) ig6Var.g, 4);
        int b4 = rm5.b(i6, (int) ig6Var.g, 5);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        boolean z3 = ig6Var.b;
        String str3 = " ";
        boolean z4 = this.d;
        float f = 1.0f;
        vxa vxaVar = this.H;
        if (z3 && ig6Var.g <= 0) {
            z = z4;
        } else {
            if (ig6Var.h > 0) {
                spannableStringBuilder.append((CharSequence) ("#" + ig6Var.h));
                z = z4;
                so2 so2Var = new so2(0, new tf1(getContext(), ig6Var.h));
                so2Var.s = nm.M(1.0f);
                spannableStringBuilder.setSpan(so2Var, 0, spannableStringBuilder.length(), 33);
                spannableStringBuilder.append((CharSequence) "\u2009");
            } else {
                z = z4;
            }
            spannableStringBuilder.append(TextUtils.ellipsize(str, vxaVar.getPaint(), nm.M(100.0f), TextUtils.TruncateAt.END));
            if (z) {
                i = 33;
                spannableStringBuilder.setSpan(new bg6(), 0, spannableStringBuilder.length(), 33);
            } else {
                i = 33;
            }
            spannableStringBuilder.setSpan(new a3f(nm.o()), 0, spannableStringBuilder.length(), i);
            spannableStringBuilder.append((CharSequence) " ");
        }
        int b5 = rm5.b(i6, (int) ig6Var.g, 1);
        int b6 = rm5.b(i6, (int) ig6Var.g, 2);
        TLRPC.TL_textWithEntities tL_textWithEntities = ig6Var.f;
        if (tL_textWithEntities == null) {
            str2 = " ";
            this.w = "";
        } else {
            CharSequence k0 = xa7.k0(tL_textWithEntities, false, false, vxaVar.getPaint());
            this.w = k0;
            Typeface typeface = nm.a;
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
            if (subSequence.length() > b5 && !ig6Var.b) {
                i4 = 0;
                this.w = this.w.subSequence(0, b5);
            } else {
                i4 = 0;
            }
            CharSequence charSequence = this.w;
            if (charSequence instanceof Spannable) {
                Spannable spannable = (Spannable) charSequence;
                nn[] nnVarArr = (nn[]) spannable.getSpans(i4, charSequence.length(), nn.class);
                kz3[] kz3VarArr = (kz3[]) spannable.getSpans(i4, this.w.length(), kz3.class);
                if (nnVarArr.length + kz3VarArr.length > b6 && !ig6Var.b) {
                    ArrayList arrayList = new ArrayList();
                    int i9 = 0;
                    while (i9 < nnVarArr.length) {
                        nn[] nnVarArr2 = nnVarArr;
                        int i10 = i9;
                        arrayList.add(new Pair(Integer.valueOf(spannable.getSpanStart(nnVarArr2[i9])), Integer.valueOf(spannable.getSpanEnd(nnVarArr2[i10]))));
                        i9 = i10 + 1;
                        nnVarArr = nnVarArr2;
                    }
                    int i11 = 0;
                    while (i11 < kz3VarArr.length) {
                        int i12 = i11;
                        arrayList.add(new Pair(Integer.valueOf(spannable.getSpanStart(kz3VarArr[i11])), Integer.valueOf(spannable.getSpanEnd(kz3VarArr[i12]))));
                        i11 = i12 + 1;
                    }
                    Collections.sort(arrayList, new uf6((byte) 2));
                    if (!(this.w instanceof SpannableStringBuilder)) {
                        this.w = new SpannableStringBuilder(this.w);
                    }
                    for (int size = arrayList.size() - 1; size >= b6; size--) {
                        Pair pair = (Pair) arrayList.get(size);
                        ((SpannableStringBuilder) this.w).replace(((Integer) pair.first).intValue(), ((Integer) pair.second).intValue(), (CharSequence) "");
                    }
                }
            }
            if (!ig6Var.b) {
                this.w = nm.O2(this.w);
            }
            spannableStringBuilder.append(this.w);
        }
        vxaVar.setText(nz3.m(spannableStringBuilder, vxaVar.getPaint().getFontMetricsInt(), false, null, 0));
        this.e = null;
        if (ig6Var.b && ig6Var.g <= 0) {
            i2 = 0;
        } else {
            i2 = 8;
        }
        this.n.setVisibility(i2);
        long j = ig6Var.g;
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
            zf6Var.setWillNotDraw(!z2);
            zf6Var.invalidate();
            vxaVar.setShadowLayer(0.0f, 0.0f, 0.0f, 0);
            int M = nm.M(13.0f);
            int i14 = aje.a;
            GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.RIGHT_LEFT, new int[]{b, b3});
            gradientDrawable.setShape(0);
            gradientDrawable.setCornerRadius(M);
            this.e = gradientDrawable;
            zf6Var.setBackground(gradientDrawable);
            Drawable drawable2 = this.e;
            if (!z) {
                f = 0.65f;
            }
            float f2 = f;
            this.f = f2;
            drawable2.setAlpha((int) (f2 * 255.0f));
            if (!ig6Var.e) {
                textView.setVisibility(0);
                textView.setText(s7b.g1(false, "⭐️ ".concat(ki6.E(ig6Var.g, ',')), 0.75f, this.L, 0.0f, 0.0f, 1.0f));
                textView2.setVisibility(8);
                textView2.setText("");
            } else {
                textView.setVisibility(8);
                textView.setText("");
                textView2.setVisibility(0);
                textView2.setBackground(aje.Z(nm.M(13.0f), aje.q1(0.25f, b4)));
                textView2.setText(s7b.g1(false, "⭐️ ".concat(ki6.E(ig6Var.g, ',')), 0.75f, this.K, 0.0f, nm.M(0.66f), 1.0f));
                so2 so2Var2 = this.K[0];
                if (so2Var2 != null) {
                    so2Var2.a = this.b;
                }
            }
        } else if (ig6Var.b) {
            this.a = false;
            zf6Var.setWillNotDraw(true);
            ShapeDrawable Z = aje.Z(nm.M(13.0f), -16777216);
            this.e = Z;
            zf6Var.setBackground(Z);
            Drawable drawable3 = this.e;
            this.f = 0.5f;
            drawable3.setAlpha(127);
            vxaVar.setShadowLayer(0.0f, 0.0f, 0.0f, 0);
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
            spannableStringBuilder2.append((CharSequence) fj3.k(i6, ig6Var.c));
            spannableStringBuilder2.append((CharSequence) str2);
            int length2 = spannableStringBuilder2.length();
            spannableStringBuilder2.append((CharSequence) ki6.M0(2131748464, null));
            spannableStringBuilder2.setSpan(new ag6((byte) 0), length2, spannableStringBuilder2.length(), 33);
            this.r.setText(spannableStringBuilder2);
            this.s.setText(ki6.M0(2131748467, null));
            textView.setVisibility(8);
            textView2.setVisibility(8);
        } else {
            this.a = false;
            zf6Var.setWillNotDraw(true);
            vxaVar.setShadowLayer(nm.M(2.5f), 0.0f, nm.M(1.5f), aje.q1(0.6f, -16777216));
            this.e = null;
            zf6Var.setBackground(null);
            textView.setVisibility(8);
            textView2.setVisibility(8);
        }
        zf6Var.invalidate();
    }

    public void setDrawStar(boolean z) {
        this.b = z;
        so2 so2Var = this.K[0];
        if (so2Var != null && so2Var.a != z) {
            so2Var.a = z;
            this.I.invalidate();
        }
    }

    @Override
    public void setScrimHidden(boolean z) {
        rh4.b(this, z);
    }
}
