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
public final class oc6 extends FrameLayout implements hx5 {
    public final rua E;
    public final TextView F;
    public final TextView G;
    public final zn2[] H;
    public final zn2[] I;
    public int J;
    public ValueAnimator K;
    public tc6 L;
    public final Paint M;
    public boolean a;
    public boolean b;
    public final int c;
    public final boolean d;
    public Drawable e;
    public float f;
    public final kc6 h;
    public final LinearLayout n;
    public final rua r;
    public final rua s;
    public CharSequence w;
    public final ne0 x;
    public final bc0 y;

    public oc6(int i, Context context, boolean z) {
        super(context);
        this.a = false;
        this.b = true;
        this.f = 0.5f;
        this.H = new zn2[1];
        this.I = new zn2[1];
        this.M = new Paint(1);
        this.c = i;
        this.d = z;
        kc6 kc6Var = new kc6(this, context);
        this.h = kc6Var;
        kc6Var.setOrientation(0);
        addView(kc6Var, uxe.d(-2, -2.0f, 51, 0.0f, 0.5f, 0.0f, 0.5f));
        this.y = new bc0((ysb) null);
        ne0 ne0Var = new ne0(context);
        this.x = ne0Var;
        ne0Var.setRoundRadius(gl.M(11.0f));
        kc6Var.addView(ne0Var, uxe.q(22, 22, 0.0f, 51, 3, 2, 3, 2));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        kc6Var.addView(linearLayout, uxe.q(-2, -2, 1.0f, 51, 4, 3, 7, 3));
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.n = linearLayout2;
        linearLayout2.setOrientation(0);
        linearLayout2.setVisibility(8);
        linearLayout.addView(linearLayout2, uxe.o(-2, -2));
        rua ruaVar = new rua(context);
        this.r = ruaVar;
        ruaVar.setTextColor(-1);
        ruaVar.setTextSize(1, 14.0f);
        ruaVar.setGravity(3);
        ruaVar.setTypeface(gl.o());
        linearLayout2.addView(ruaVar, uxe.q(-2, -2, 1.0f, 51, 0, 0, 16, 0));
        rua ruaVar2 = new rua(context);
        this.s = ruaVar2;
        ruaVar2.setTextColor(ctb.p1(0.55f, -1));
        ruaVar2.setTextSize(1, 12.0f);
        ruaVar2.setGravity(5);
        linearLayout2.addView(ruaVar2, uxe.q(-2, -2, 0.0f, 53, 0, 0, 0, 0));
        rua ruaVar3 = new rua(context);
        this.E = ruaVar3;
        ruaVar3.setTextColor(-1);
        ruaVar3.setTextSize(1, 14.0f);
        ruaVar3.setShadowLayer(gl.M(2.5f), 0.0f, gl.M(1.5f), ctb.p1(0.6f, -16777216));
        nr7.i(ruaVar3);
        linearLayout.addView(ruaVar3, uxe.o(-2, -2));
        TextView textView = new TextView(context);
        this.F = textView;
        textView.setTextColor(-1);
        textView.setTextSize(1, 11.0f);
        textView.setPadding(gl.M(4.66f), 0, gl.M(4.66f), 0);
        textView.setVisibility(8);
        kc6Var.addView(textView, uxe.q(-2, 16, 0.0f, 21, -3, 0, 6, 0));
        TextView textView2 = new TextView(context);
        this.G = textView2;
        textView2.setTextColor(-1);
        textView2.setAlpha(0.65f);
        textView2.setTextSize(1, 11.0f);
        textView2.setVisibility(8);
        kc6Var.addView(textView2, uxe.q(-2, -2, 0.0f, 85, 0, 3, 10, 0));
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
        tc6 tc6Var = this.L;
        if (tc6Var != null && this.e != null) {
            this.J = tc6Var.a;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.K = ofFloat;
            ofFloat.addUpdateListener(new dh4(this, (byte) 25));
            this.K.addListener(new gd5(this, (byte) 13));
            this.K.setDuration(350L);
            this.K.setInterpolator(q53.h);
            this.K.start();
        }
    }

    @Override
    public final void e(RectF rectF) {
        rectF.set(0.0f, 0.0f, getWidth(), getHeight());
    }

    @Override
    public final void f(Canvas canvas, float f) {
        kc6 kc6Var = this.h;
        if (kc6Var.getBackground() == null) {
            int p1 = ctb.p1(f * 0.5f, -16777216);
            Paint paint = this.M;
            paint.setColor(p1);
            RectF rectF = gl.P;
            rectF.set(kc6Var.getX(), kc6Var.getY(), kc6Var.getX() + kc6Var.getWidth(), kc6Var.getY() + kc6Var.getHeight());
            canvas.drawRoundRect(rectF, gl.M(13.0f), gl.M(13.0f), paint);
        }
        draw(canvas);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        setPivotX(0.0f);
        setPivotY(getMeasuredHeight());
    }

    public void set(tc6 tc6Var) {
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
        this.L = tc6Var;
        kc6 kc6Var = this.h;
        if ((tc6Var == null || this.J != tc6Var.a) && (valueAnimator = this.K) != null) {
            valueAnimator.cancel();
            this.K = null;
            Drawable drawable = this.e;
            if (drawable != null) {
                drawable.setAlpha((int) (this.f * 255.0f));
                kc6Var.invalidate();
            }
        }
        int i5 = (tc6Var.c > 0L ? 1 : (tc6Var.c == 0L ? 0 : -1));
        ne0 ne0Var = this.x;
        bc0 bc0Var = this.y;
        int i6 = this.c;
        if (i5 >= 0) {
            TLRPC.User X1 = fg7.s1(i6).X1(Long.valueOf(tc6Var.c));
            bc0Var.q(X1);
            ne0Var.g(X1, bc0Var);
            str = ogc.l(X1);
        } else {
            TLRPC.Chat M0 = fg7.s1(i6).M0(Long.valueOf(-tc6Var.c));
            bc0Var.p(M0);
            ne0Var.g(M0, bc0Var);
            if (M0 == null) {
                str = "";
            } else {
                str = M0.title;
            }
        }
        int b = ej5.b(i6, (int) tc6Var.g, 3);
        int b2 = ej5.b(i6, (int) tc6Var.g, 4);
        int b3 = ej5.b(i6, (int) tc6Var.g, 5);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        boolean z4 = tc6Var.b;
        String str3 = " ";
        boolean z5 = this.d;
        float f = 1.0f;
        rua ruaVar = this.E;
        if (z4 && tc6Var.g <= 0) {
            z = z5;
        } else {
            if (tc6Var.h > 0) {
                spannableStringBuilder.append((CharSequence) ("#" + tc6Var.h));
                z = z5;
                zn2 zn2Var = new zn2(0, new se1(getContext(), tc6Var.h));
                zn2Var.s = gl.M(1.0f);
                spannableStringBuilder.setSpan(zn2Var, 0, spannableStringBuilder.length(), 33);
                spannableStringBuilder.append((CharSequence) "\u2009");
            } else {
                z = z5;
            }
            spannableStringBuilder.append(TextUtils.ellipsize(str, ruaVar.getPaint(), gl.M(100.0f), TextUtils.TruncateAt.END));
            if (z) {
                i = 33;
                spannableStringBuilder.setSpan(new mc6(), 0, spannableStringBuilder.length(), 33);
            } else {
                i = 33;
            }
            spannableStringBuilder.setSpan(new cdc(gl.o()), 0, spannableStringBuilder.length(), i);
            spannableStringBuilder.append((CharSequence) " ");
        }
        int b4 = ej5.b(i6, (int) tc6Var.g, 1);
        int b5 = ej5.b(i6, (int) tc6Var.g, 2);
        TLRPC.TL_textWithEntities tL_textWithEntities = tc6Var.f;
        if (tL_textWithEntities != null) {
            CharSequence j0 = a87.j0(tL_textWithEntities, false, false, ruaVar.getPaint());
            this.w = j0;
            Typeface typeface = gl.a;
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
            if (subSequence.length() > b4 && !tc6Var.b) {
                i4 = 0;
                this.w = this.w.subSequence(0, b4);
            } else {
                i4 = 0;
            }
            CharSequence charSequence = this.w;
            if (charSequence instanceof Spannable) {
                Spannable spannable = (Spannable) charSequence;
                gm[] gmVarArr = (gm[]) spannable.getSpans(i4, charSequence.length(), gm.class);
                ww3[] ww3VarArr = (ww3[]) spannable.getSpans(i4, this.w.length(), ww3.class);
                if (gmVarArr.length + ww3VarArr.length > b5 && !tc6Var.b) {
                    ArrayList arrayList = new ArrayList();
                    int i9 = 0;
                    while (i9 < gmVarArr.length) {
                        gm[] gmVarArr2 = gmVarArr;
                        int i10 = i9;
                        arrayList.add(new Pair(Integer.valueOf(spannable.getSpanStart(gmVarArr2[i9])), Integer.valueOf(spannable.getSpanEnd(gmVarArr2[i10]))));
                        i9 = i10 + 1;
                        gmVarArr = gmVarArr2;
                    }
                    int i11 = 0;
                    while (i11 < ww3VarArr.length) {
                        int i12 = i11;
                        arrayList.add(new Pair(Integer.valueOf(spannable.getSpanStart(ww3VarArr[i11])), Integer.valueOf(spannable.getSpanEnd(ww3VarArr[i12]))));
                        i11 = i12 + 1;
                    }
                    Collections.sort(arrayList, new jc6((byte) 0));
                    if (!(this.w instanceof SpannableStringBuilder)) {
                        this.w = new SpannableStringBuilder(this.w);
                    }
                    for (int size = arrayList.size() - 1; size >= b5; size--) {
                        Pair pair = (Pair) arrayList.get(size);
                        ((SpannableStringBuilder) this.w).replace(((Integer) pair.first).intValue(), ((Integer) pair.second).intValue(), (CharSequence) "");
                    }
                }
            }
            if (!tc6Var.b) {
                this.w = gl.K2(this.w);
            }
            spannableStringBuilder.append(this.w);
        } else {
            z2 = true;
            str2 = " ";
            this.w = "";
        }
        ruaVar.setText(zw3.m(spannableStringBuilder, ruaVar.getPaint().getFontMetricsInt(), false, null, 0));
        this.e = null;
        if (tc6Var.b && tc6Var.g <= 0) {
            i2 = 0;
        } else {
            i2 = 8;
        }
        this.n.setVisibility(i2);
        long j = tc6Var.g;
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
            kc6Var.setWillNotDraw(!z3);
            kc6Var.invalidate();
            ruaVar.setShadowLayer(0.0f, 0.0f, 0.0f, 0);
            int M = gl.M(13.0f);
            int i14 = ctb.a;
            GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.RIGHT_LEFT, new int[]{b, b2});
            gradientDrawable.setShape(0);
            gradientDrawable.setCornerRadius(M);
            this.e = gradientDrawable;
            kc6Var.setBackground(gradientDrawable);
            Drawable drawable2 = this.e;
            if (!z) {
                f = 0.65f;
            }
            float f2 = f;
            this.f = f2;
            drawable2.setAlpha((int) (f2 * 255.0f));
            if (!tc6Var.e) {
                textView.setVisibility(0);
                textView.setText(l4b.X0(false, "⭐️ ".concat(ve6.E(tc6Var.g, ',')), 0.75f, this.I, 0.0f, 1.0f));
                textView2.setVisibility(8);
                textView2.setText("");
            } else {
                textView.setVisibility(8);
                textView.setText("");
                textView2.setVisibility(0);
                textView2.setBackground(ctb.b0(gl.M(13.0f), ctb.p1(0.25f, b3)));
                textView2.setText(l4b.X0(false, "⭐️ ".concat(ve6.E(tc6Var.g, ',')), 0.75f, this.H, gl.M(0.66f), 1.0f));
                zn2 zn2Var2 = this.H[0];
                if (zn2Var2 != null) {
                    zn2Var2.a = this.b;
                }
            }
        } else if (tc6Var.b) {
            this.a = false;
            kc6Var.setWillNotDraw(z2);
            ShapeDrawable b0 = ctb.b0(gl.M(13.0f), -16777216);
            this.e = b0;
            kc6Var.setBackground(b0);
            Drawable drawable3 = this.e;
            this.f = 0.5f;
            drawable3.setAlpha(127);
            ruaVar.setShadowLayer(0.0f, 0.0f, 0.0f, 0);
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
            spannableStringBuilder2.append((CharSequence) bh3.k(i6, tc6Var.c));
            spannableStringBuilder2.append((CharSequence) str2);
            int length2 = spannableStringBuilder2.length();
            spannableStringBuilder2.append((CharSequence) ve6.M0(2131748571, null));
            spannableStringBuilder2.setSpan(new lc6((byte) 0), length2, spannableStringBuilder2.length(), 33);
            this.r.setText(spannableStringBuilder2);
            this.s.setText(ve6.M0(2131748574, null));
            textView.setVisibility(8);
            textView2.setVisibility(8);
        } else {
            this.a = false;
            kc6Var.setWillNotDraw(true);
            ruaVar.setShadowLayer(gl.M(2.5f), 0.0f, gl.M(1.5f), ctb.p1(0.6f, -16777216));
            this.e = null;
            kc6Var.setBackground(null);
            textView.setVisibility(8);
            textView2.setVisibility(8);
        }
        kc6Var.invalidate();
    }

    public void setDrawStar(boolean z) {
        this.b = z;
        zn2 zn2Var = this.H[0];
        if (zn2Var != null && zn2Var.a != z) {
            zn2Var.a = z;
            this.F.invalidate();
        }
    }

    @Override
    public void setScrimHidden(boolean z) {
        of4.a(this, z);
    }
}
