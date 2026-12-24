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
public final class pg6 extends FrameLayout implements f16 {
    public final j1b E;
    public final TextView F;
    public final TextView G;
    public final gp2[] H;
    public final gp2[] I;
    public int J;
    public ValueAnimator K;
    public ug6 L;
    public final Paint M;
    public boolean a;
    public boolean b;
    public final int c;
    public final boolean d;
    public Drawable e;
    public float f;
    public final lg6 h;
    public final LinearLayout n;
    public final j1b r;
    public final j1b s;
    public CharSequence w;
    public final mf0 x;
    public final ad0 y;

    public pg6(int i, Context context, boolean z) {
        super(context);
        this.a = false;
        this.b = true;
        this.f = 0.5f;
        this.H = new gp2[1];
        this.I = new gp2[1];
        this.M = new Paint(1);
        this.c = i;
        this.d = z;
        lg6 lg6Var = new lg6(this, context);
        this.h = lg6Var;
        lg6Var.setOrientation(0);
        addView(lg6Var, o6f.d(-2, -2.0f, 51, 0.0f, 0.5f, 0.0f, 0.5f));
        this.y = new ad0((k0c) null);
        mf0 mf0Var = new mf0(context);
        this.x = mf0Var;
        mf0Var.setRoundRadius(bm.M(11.0f));
        lg6Var.addView(mf0Var, o6f.q(22, 22, 0.0f, 51, 3, 2, 3, 2));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        lg6Var.addView(linearLayout, o6f.q(-2, -2, 1.0f, 51, 4, 3, 7, 3));
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.n = linearLayout2;
        linearLayout2.setOrientation(0);
        linearLayout2.setVisibility(8);
        linearLayout.addView(linearLayout2, o6f.o(-2, -2));
        j1b j1bVar = new j1b(context);
        this.r = j1bVar;
        j1bVar.setTextColor(-1);
        j1bVar.setTextSize(1, 14.0f);
        j1bVar.setGravity(3);
        j1bVar.setTypeface(bm.o());
        linearLayout2.addView(j1bVar, o6f.q(-2, -2, 1.0f, 51, 0, 0, 16, 0));
        j1b j1bVar2 = new j1b(context);
        this.s = j1bVar2;
        j1bVar2.setTextColor(p0c.p1(0.55f, -1));
        j1bVar2.setTextSize(1, 12.0f);
        j1bVar2.setGravity(5);
        linearLayout2.addView(j1bVar2, o6f.q(-2, -2, 0.0f, 53, 0, 0, 0, 0));
        j1b j1bVar3 = new j1b(context);
        this.E = j1bVar3;
        j1bVar3.setTextColor(-1);
        j1bVar3.setTextSize(1, 14.0f);
        j1bVar3.setShadowLayer(bm.M(2.5f), 0.0f, bm.M(1.5f), p0c.p1(0.6f, -16777216));
        xw7.i(j1bVar3);
        linearLayout.addView(j1bVar3, o6f.o(-2, -2));
        TextView textView = new TextView(context);
        this.F = textView;
        textView.setTextColor(-1);
        textView.setTextSize(1, 11.0f);
        textView.setPadding(bm.M(4.66f), 0, bm.M(4.66f), 0);
        textView.setVisibility(8);
        lg6Var.addView(textView, o6f.q(-2, 16, 0.0f, 21, -3, 0, 6, 0));
        TextView textView2 = new TextView(context);
        this.G = textView2;
        textView2.setTextColor(-1);
        textView2.setAlpha(0.65f);
        textView2.setTextSize(1, 11.0f);
        textView2.setVisibility(8);
        lg6Var.addView(textView2, o6f.q(-2, -2, 0.0f, 85, 0, 3, 10, 0));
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
        ug6 ug6Var = this.L;
        if (ug6Var != null && this.e != null) {
            this.J = ug6Var.a;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.K = ofFloat;
            ofFloat.addUpdateListener(new hg6(this, (byte) 1));
            this.K.addListener(new xx4(this, (byte) 20));
            this.K.setDuration(350L);
            this.K.setInterpolator(a73.h);
            this.K.start();
        }
    }

    @Override
    public final void e(RectF rectF) {
        rectF.set(0.0f, 0.0f, getWidth(), getHeight());
    }

    @Override
    public final void f(Canvas canvas, float f) {
        lg6 lg6Var = this.h;
        if (lg6Var.getBackground() == null) {
            int p1 = p0c.p1(f * 0.5f, -16777216);
            Paint paint = this.M;
            paint.setColor(p1);
            RectF rectF = bm.P;
            rectF.set(lg6Var.getX(), lg6Var.getY(), lg6Var.getX() + lg6Var.getWidth(), lg6Var.getY() + lg6Var.getHeight());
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

    public void set(ug6 ug6Var) {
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
        this.L = ug6Var;
        lg6 lg6Var = this.h;
        if ((ug6Var == null || this.J != ug6Var.a) && (valueAnimator = this.K) != null) {
            valueAnimator.cancel();
            this.K = null;
            Drawable drawable = this.e;
            if (drawable != null) {
                drawable.setAlpha((int) (this.f * 255.0f));
                lg6Var.invalidate();
            }
        }
        int i5 = (ug6Var.c > 0L ? 1 : (ug6Var.c == 0L ? 0 : -1));
        mf0 mf0Var = this.x;
        ad0 ad0Var = this.y;
        int i6 = this.c;
        if (i5 >= 0) {
            TLRPC.User Z1 = pk7.u1(i6).Z1(Long.valueOf(ug6Var.c));
            ad0Var.q(Z1);
            mf0Var.g(Z1, ad0Var);
            str = moc.l(Z1);
        } else {
            TLRPC.Chat M0 = pk7.u1(i6).M0(Long.valueOf(-ug6Var.c));
            ad0Var.p(M0);
            mf0Var.g(M0, ad0Var);
            if (M0 == null) {
                str = "";
            } else {
                str = M0.title;
            }
        }
        int b = bn5.b(i6, (int) ug6Var.g, 3);
        int b2 = bn5.b(i6, (int) ug6Var.g, 4);
        int b3 = bn5.b(i6, (int) ug6Var.g, 5);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        boolean z3 = ug6Var.b;
        String str3 = " ";
        boolean z4 = this.d;
        float f = 1.0f;
        j1b j1bVar = this.E;
        if (z3 && ug6Var.g <= 0) {
            z = z4;
        } else {
            if (ug6Var.h > 0) {
                spannableStringBuilder.append((CharSequence) ("#" + ug6Var.h));
                z = z4;
                gp2 gp2Var = new gp2(0, new pf1(getContext(), ug6Var.h));
                gp2Var.s = bm.M(1.0f);
                spannableStringBuilder.setSpan(gp2Var, 0, spannableStringBuilder.length(), 33);
                spannableStringBuilder.append((CharSequence) "\u2009");
            } else {
                z = z4;
            }
            spannableStringBuilder.append(TextUtils.ellipsize(str, j1bVar.getPaint(), bm.M(100.0f), TextUtils.TruncateAt.END));
            if (z) {
                i = 33;
                spannableStringBuilder.setSpan(new ng6(), 0, spannableStringBuilder.length(), 33);
            } else {
                i = 33;
            }
            spannableStringBuilder.setSpan(new vkc(bm.o()), 0, spannableStringBuilder.length(), i);
            spannableStringBuilder.append((CharSequence) " ");
        }
        int b4 = bn5.b(i6, (int) ug6Var.g, 1);
        int b5 = bn5.b(i6, (int) ug6Var.g, 2);
        TLRPC.TL_textWithEntities tL_textWithEntities = ug6Var.f;
        if (tL_textWithEntities == null) {
            str2 = " ";
            this.w = "";
        } else {
            CharSequence k0 = fc7.k0(tL_textWithEntities, false, false, j1bVar.getPaint());
            this.w = k0;
            Typeface typeface = bm.a;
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
            if (subSequence.length() > b4 && !ug6Var.b) {
                i4 = 0;
                this.w = this.w.subSequence(0, b4);
            } else {
                i4 = 0;
            }
            CharSequence charSequence = this.w;
            if (charSequence instanceof Spannable) {
                Spannable spannable = (Spannable) charSequence;
                bn[] bnVarArr = (bn[]) spannable.getSpans(i4, charSequence.length(), bn.class);
                py3[] py3VarArr = (py3[]) spannable.getSpans(i4, this.w.length(), py3.class);
                if (bnVarArr.length + py3VarArr.length > b5 && !ug6Var.b) {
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
                    while (i11 < py3VarArr.length) {
                        int i12 = i11;
                        arrayList.add(new Pair(Integer.valueOf(spannable.getSpanStart(py3VarArr[i11])), Integer.valueOf(spannable.getSpanEnd(py3VarArr[i12]))));
                        i11 = i12 + 1;
                    }
                    Collections.sort(arrayList, new ig6((byte) 1));
                    if (!(this.w instanceof SpannableStringBuilder)) {
                        this.w = new SpannableStringBuilder(this.w);
                    }
                    for (int size = arrayList.size() - 1; size >= b5; size--) {
                        Pair pair = (Pair) arrayList.get(size);
                        ((SpannableStringBuilder) this.w).replace(((Integer) pair.first).intValue(), ((Integer) pair.second).intValue(), (CharSequence) "");
                    }
                }
            }
            if (!ug6Var.b) {
                this.w = bm.N2(this.w);
            }
            spannableStringBuilder.append(this.w);
        }
        j1bVar.setText(sy3.m(spannableStringBuilder, j1bVar.getPaint().getFontMetricsInt(), false, null, 0));
        this.e = null;
        if (ug6Var.b && ug6Var.g <= 0) {
            i2 = 0;
        } else {
            i2 = 8;
        }
        this.n.setVisibility(i2);
        long j = ug6Var.g;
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
            lg6Var.setWillNotDraw(!z2);
            lg6Var.invalidate();
            j1bVar.setShadowLayer(0.0f, 0.0f, 0.0f, 0);
            int M = bm.M(13.0f);
            int i14 = p0c.a;
            GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.RIGHT_LEFT, new int[]{b, b2});
            gradientDrawable.setShape(0);
            gradientDrawable.setCornerRadius(M);
            this.e = gradientDrawable;
            lg6Var.setBackground(gradientDrawable);
            Drawable drawable2 = this.e;
            if (!z) {
                f = 0.65f;
            }
            float f2 = f;
            this.f = f2;
            drawable2.setAlpha((int) (f2 * 255.0f));
            if (!ug6Var.e) {
                textView.setVisibility(0);
                textView.setText(fbb.Z0(false, "⭐️ ".concat(wi6.E(ug6Var.g, ',')), 0.75f, this.I, 0.0f, 0.0f, 1.0f));
                textView2.setVisibility(8);
                textView2.setText("");
            } else {
                textView.setVisibility(8);
                textView.setText("");
                textView2.setVisibility(0);
                textView2.setBackground(p0c.Z(bm.M(13.0f), p0c.p1(0.25f, b3)));
                textView2.setText(fbb.Z0(false, "⭐️ ".concat(wi6.E(ug6Var.g, ',')), 0.75f, this.H, 0.0f, bm.M(0.66f), 1.0f));
                gp2 gp2Var2 = this.H[0];
                if (gp2Var2 != null) {
                    gp2Var2.a = this.b;
                }
            }
        } else if (ug6Var.b) {
            this.a = false;
            lg6Var.setWillNotDraw(true);
            ShapeDrawable Z = p0c.Z(bm.M(13.0f), -16777216);
            this.e = Z;
            lg6Var.setBackground(Z);
            Drawable drawable3 = this.e;
            this.f = 0.5f;
            drawable3.setAlpha(127);
            j1bVar.setShadowLayer(0.0f, 0.0f, 0.0f, 0);
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
            spannableStringBuilder2.append((CharSequence) qi3.k(i6, ug6Var.c));
            spannableStringBuilder2.append((CharSequence) str2);
            int length2 = spannableStringBuilder2.length();
            spannableStringBuilder2.append((CharSequence) wi6.M0(2131748494, null));
            spannableStringBuilder2.setSpan(new mg6((byte) 0), length2, spannableStringBuilder2.length(), 33);
            this.r.setText(spannableStringBuilder2);
            this.s.setText(wi6.M0(2131748497, null));
            textView.setVisibility(8);
            textView2.setVisibility(8);
        } else {
            this.a = false;
            lg6Var.setWillNotDraw(true);
            j1bVar.setShadowLayer(bm.M(2.5f), 0.0f, bm.M(1.5f), p0c.p1(0.6f, -16777216));
            this.e = null;
            lg6Var.setBackground(null);
            textView.setVisibility(8);
            textView2.setVisibility(8);
        }
        lg6Var.invalidate();
    }

    public void setDrawStar(boolean z) {
        this.b = z;
        gp2 gp2Var = this.H[0];
        if (gp2Var != null && gp2Var.a != z) {
            gp2Var.a = z;
            this.F.invalidate();
        }
    }

    @Override
    public void setScrimHidden(boolean z) {
        ho4.a(this, z);
    }
}
