package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.os.Build;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.math.BigDecimal;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.ArrayList;
import java.util.Locale;
import org.telegram.ui.Wallet.c;
public class f5d extends FrameLayout implements tw7 {
    public static Typeface l0;
    public static Typeface m0;
    public final y4d E;
    public final FrameLayout F;
    public View.OnClickListener G;
    public final jy0 H;
    public final g19 I;
    public final Paint J;
    public float K;
    public final gn L;
    public final View M;
    public final LinearLayout N;
    public final b5d O;
    public final b5d P;
    public final zwa Q;
    public final FrameLayout.LayoutParams R;
    public String S;
    public int T;
    public final byte U;
    public float V;
    public float W;
    public boolean a;
    public int a0;
    public float b;
    public c b0;
    public final Matrix c;
    public float[] c0;
    public final Matrix d;
    public int d0;
    public final Matrix e;
    public int e0;
    public final RectF f;
    public float f0;
    public float g0;
    public float h;
    public final gn h0;
    public final gn i0;
    public o5d j0;
    public boolean k0;
    public boolean n;
    public float r;
    public float s;
    public final Matrix w;
    public final Matrix x;
    public final Matrix y;

    public f5d(Context context, int i, int i2) {
        super(context);
        this.b = 1.0f;
        this.c = new Matrix();
        this.d = new Matrix();
        this.e = new Matrix();
        this.f = new RectF();
        this.s = 1.0f;
        this.w = new Matrix();
        this.x = new Matrix();
        this.y = new Matrix();
        this.J = new Paint(193);
        Runnable runnable = new Runnable(this) {
            public final f5d b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                f5d f5dVar = this.b;
                switch (b) {
                    case 0:
                        f5dVar.I.invalidate();
                        return;
                    case 1:
                        f5dVar.O.invalidate();
                        f5dVar.P.invalidate();
                        return;
                    default:
                        f5dVar.H.invalidate();
                        return;
                }
            }
        };
        a73 a73Var = a73.h;
        this.L = new gn(runnable, 240L, a73Var, 0);
        this.a0 = znc.t0;
        this.h0 = new gn(new Runnable(this) {
            public final f5d b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                f5d f5dVar = this.b;
                switch (b) {
                    case 0:
                        f5dVar.I.invalidate();
                        return;
                    case 1:
                        f5dVar.O.invalidate();
                        f5dVar.P.invalidate();
                        return;
                    default:
                        f5dVar.H.invalidate();
                        return;
                }
            }
        }, 240L, a73Var, 0);
        this.i0 = new gn(new Runnable(this) {
            public final f5d b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                f5d f5dVar = this.b;
                switch (b) {
                    case 0:
                        f5dVar.I.invalidate();
                        return;
                    case 1:
                        f5dVar.O.invalidate();
                        f5dVar.P.invalidate();
                        return;
                    default:
                        f5dVar.H.invalidate();
                        return;
                }
            }
        }, 240L, a73Var, 0);
        this.T = i;
        this.U = i2;
        setClipChildren(false);
        setClipToPadding(false);
        setPadding(bm.M(12.0f), bm.M(12.0f), bm.M(12.0f), bm.M(12.0f));
        y4d y4dVar = new y4d(getContext(), this.T, i2);
        this.E = y4dVar;
        this.F = y4dVar.getFrontFace();
        float[] fArr = this.c0;
        if (fArr != null) {
            setStickerStyle(fArr);
        }
        setAdditionalTilt(this.r);
        setUseGyroscope(this.s);
        this.E.setOnClickListener(this.G);
        addView(this.E, 0, n6f.c(-2.0f, -1));
        jy0 jy0Var = new jy0((byte) 10, context, this);
        this.H = jy0Var;
        Typeface typeface = m0;
        if (typeface == null) {
            if (Build.VERSION.SDK_INT >= 26) {
                al.e();
                typeface = new Typeface.Builder(context.getAssets(), "fonts/rmono_var.ttf").setFontVariationSettings("'wght' 500").setWeight(500).build();
                m0 = typeface;
            } else {
                typeface = bm.r1("fonts/rmono.ttf");
                m0 = typeface;
            }
        }
        jy0Var.setTypeface(typeface);
        jy0Var.setTextColor(-1);
        jy0Var.setTextSize(1, 13.0f);
        jy0Var.setEllipsize(TextUtils.TruncateAt.END);
        jy0Var.setMaxLines(1);
        jy0Var.setSingleLine();
        this.F.addView(jy0Var, n6f.d(-1, -2.0f, 83, 24.0f, 0.0f, 64.0f, 17.2f));
        g19 g19Var = new g19((byte) 17, context, this);
        this.I = g19Var;
        this.F.addView(g19Var, n6f.c(-1.0f, -1));
        View view = new View(context);
        this.M = view;
        this.F.addView(view, n6f.d(1, 1.0f, 19, 24.0f, 0.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        this.N = linearLayout;
        linearLayout.setOrientation(1);
        linearLayout.setClipChildren(false);
        linearLayout.setClipToPadding(false);
        FrameLayout.LayoutParams d = n6f.d(-1, -2.0f, 51, 24.0f, 71.0f, 24.0f, 0.0f);
        this.R = d;
        this.F.addView(linearLayout, d);
        b5d b5dVar = new b5d(this, context, (byte) 0);
        this.O = b5dVar;
        b5dVar.getDrawable().N = bm.M(4096.0f);
        b5dVar.c.m(0.35f, 320L, 3.5f, a73Var);
        b5dVar.setScaleProperty(0.6f);
        b5dVar.setTypeface(bm.r1("fonts/gram.ttf"));
        b5dVar.setTextSize(bm.M(23.0f));
        b5dVar.setTextColor(-1);
        b5dVar.setIgnoreRTL(true);
        linearLayout.addView(b5dVar, n6f.o(-1, 28));
        b5d b5dVar2 = new b5d(this, context, (byte) 1);
        this.P = b5dVar2;
        b5dVar2.c.m(0.35f, 320L, 3.5f, a73Var);
        b5dVar2.setScaleProperty(0.6f);
        b5dVar2.setTypeface(bm.r1("fonts/gram.ttf"));
        b5dVar2.setTextSize(bm.M(14.0f));
        b5dVar2.setTextColor(-7868417);
        b5dVar2.setLayoutDirection(0);
        b5dVar2.setTextDirection(3);
        b5dVar2.setGravity(19);
        b5dVar2.setIgnoreRTL(true);
        linearLayout.addView(b5dVar2, n6f.k(0.0f, 2.0f, 0.0f, 0.0f, -1, 16));
        zwa zwaVar = new zwa(this, context);
        this.Q = zwaVar;
        zwaVar.setVisibility(8);
        this.F.addView(zwaVar, n6f.d(-2, 18.0f, 51, 20.0f, 16.0f, 0.0f, 0.0f));
    }

    public static String d(String str) {
        StringBuilder sb = new StringBuilder((str.length() / 4) + str.length());
        for (int i = 0; i < str.length(); i++) {
            if (i > 0 && i % 4 == 0) {
                sb.append(' ');
            }
            sb.append(str.charAt(i));
        }
        return sb.toString();
    }

    public static SpannableStringBuilder e(long j) {
        return c.w(new DecimalFormat("#,##0.#########", new DecimalFormatSymbols(Locale.US)).format(new BigDecimal(c.v(j, false))), 0.8f);
    }

    public static String f(String str) {
        char c;
        String[] split = str.split(" ");
        if (split.length < 2) {
            return str;
        }
        int length = split.length / 2;
        StringBuilder sb = new StringBuilder(str.length() + 1);
        for (int i = 0; i < split.length; i++) {
            if (i > 0) {
                if (i == length) {
                    c = '\n';
                } else {
                    c = ' ';
                }
                sb.append(c);
            }
            sb.append(split[i]);
        }
        return sb.toString();
    }

    public static void l(View view, Matrix matrix) {
        if (view.getParent() instanceof View) {
            View view2 = (View) view.getParent();
            l(view2, matrix);
            matrix.preTranslate(view.getLeft() - view2.getScrollX(), view.getTop() - view2.getScrollY());
            matrix.preConcat(view.getMatrix());
            return;
        }
        matrix.reset();
    }

    public final float a() {
        float c = this.O.getDrawable().c();
        float max = Math.max(0.0f, (((((336.0f - this.U) - 48.0f) * this.F.getWidth()) / 336.0f) - this.R.leftMargin) - bm.M(8.0f));
        if (c <= 0.0f) {
            return 1.0f;
        }
        return Math.min(1.0f, max / c);
    }

    public final void b(final Canvas canvas, float f) {
        float f2;
        float height = getFrontFace().getHeight();
        float width = getFrontFace().getWidth() / 1640.0f;
        Context context = getContext();
        Typeface typeface = l0;
        if (typeface == null) {
            if (Build.VERSION.SDK_INT >= 26) {
                al.e();
                typeface = new Typeface.Builder(context.getAssets(), "fonts/rmono_var.ttf").setFontVariationSettings("'wght' 400").setWeight(400).build();
                l0 = typeface;
            } else {
                typeface = bm.r1("fonts/rmono.ttf");
                l0 = typeface;
            }
        }
        Paint paint = this.J;
        paint.setTypeface(typeface);
        paint.setTextSize(47.345238f * width);
        paint.setTextAlign(Paint.Align.CENTER);
        float[] fArr = this.c0;
        int b = m6d.b(0, fArr);
        int b2 = m6d.b(1, fArr);
        if (fArr != null && fArr.length >= 18) {
            f2 = fArr[8];
        } else {
            f2 = 0.0f;
        }
        paint.setColor(fp2.f(f2, b, b2));
        Paint.FontMetrics fontMetrics = paint.getFontMetrics();
        final float f3 = (-(fontMetrics.ascent + fontMetrics.descent)) * 0.5f;
        final float f4 = width * 27.333332f;
        final String[] split = f(this.S).split("\\n");
        canvas.save();
        canvas.translate(width * 1527.738f, 0.5002976f * height);
        canvas.rotate(90.0f);
        c(f, new ztb(this, (byte) 24), new Runnable() {
            @Override
            public final void run() {
                f5d f5dVar = f5d.this;
                f5dVar.getClass();
                String[] strArr = split;
                String str = strArr[0];
                float f5 = f4;
                float f6 = f3;
                Paint paint2 = f5dVar.J;
                Canvas canvas2 = canvas;
                canvas2.drawText(str, 0.0f, (-f5) + f6, paint2);
                if (strArr.length > 1) {
                    canvas2.drawText(strArr[1], 0.0f, f5 + f6, paint2);
                }
            }
        });
        canvas.restore();
    }

    public final void c(float f, e5d e5dVar, Runnable runnable) {
        float f2;
        if (f > 0.0f) {
            f2 = bm.M(5.0f);
        } else {
            f2 = 0.0f;
        }
        e5dVar.c(f2, bm.M(1.0f), Color.argb((int) (89.0f * f), 0, 0, 0));
        runnable.run();
        if (f <= 0.0f) {
            return;
        }
        e5dVar.c(bm.O(1.5f), 0.0f, Color.argb((int) (f * 140.0f), 0, 0, 0));
        this.k0 = true;
        runnable.run();
        this.k0 = false;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == xw7.h4) {
            Object obj = objArr[0];
            c cVar = this.b0;
            if (obj == cVar) {
                m(cVar);
            }
        }
    }

    public final boolean g(View view, Matrix matrix) {
        if (isAttachedToWindow() && view.isAttachedToWindow() && getRootView() == view.getRootView()) {
            FrameLayout frameLayout = this.F;
            View view2 = (View) frameLayout.getParent();
            y4d y4dVar = this.E;
            Matrix matrix2 = this.w;
            matrix2.set((Matrix) y4dVar.e.d);
            x4d x4dVar = y4dVar.f;
            matrix2.preTranslate(x4dVar.getLeft(), x4dVar.getTop());
            l((View) view2.getParent(), matrix);
            matrix.preConcat(matrix2);
            matrix.preTranslate(frameLayout.getLeft() - view2.getScrollX(), frameLayout.getTop() - view2.getScrollY());
            matrix.preConcat(frameLayout.getMatrix());
            Matrix matrix3 = this.x;
            l(view, matrix3);
            Matrix matrix4 = this.y;
            if (matrix3.invert(matrix4)) {
                matrix.postConcat(matrix4);
                return true;
            }
            return false;
        }
        return false;
    }

    public View getBalanceAnchor() {
        return this.M;
    }

    public LinearLayout getBalanceLayout() {
        return this.N;
    }

    public jo getBalanceView() {
        return this.O;
    }

    public TextView getCardHolderView() {
        return this.H;
    }

    public float getCardRotationX() {
        return this.E.getCardRotationX();
    }

    public float getCardRotationY() {
        return this.E.getCardRotationY();
    }

    public FrameLayout getFrontFace() {
        return this.F;
    }

    public int getStickerLayerIndex() {
        int indexOfChild = this.F.indexOfChild(this.H);
        int indexOfChild2 = this.F.indexOfChild(this.N);
        if (indexOfChild < 0) {
            if (indexOfChild2 < 0) {
                return this.F.getChildCount();
            }
            return indexOfChild2;
        } else if (indexOfChild2 < 0) {
            return indexOfChild;
        } else {
            return Math.min(indexOfChild, indexOfChild2);
        }
    }

    public ArrayList<RectF> getStickerObstacles() {
        b5d b5dVar;
        RectF rectF;
        zwa zwaVar;
        RectF rectF2;
        ArrayList<RectF> arrayList = new ArrayList<>();
        FrameLayout frameLayout = this.F;
        float width = frameLayout.getWidth() / 336.0f;
        float a = a();
        b5d b5dVar2 = this.O;
        float c = this.P.getDrawable().c();
        FrameLayout.LayoutParams layoutParams = this.R;
        float f = layoutParams.leftMargin;
        float f2 = layoutParams.topMargin;
        float bottom = ((b5dVar2.getBottom() + b5dVar2.getTop()) / 2.0f) + f2;
        float height = (b5dVar2.getHeight() * a) / 2.0f;
        arrayList.add(new RectF(f, bottom - height, (b5dVar2.getDrawable().c() * a) + f, bottom + height));
        jy0 jy0Var = this.H;
        arrayList.add(new RectF(jy0Var.getLeft(), jy0Var.getTop(), jy0Var.getLeft() + Math.min(jy0Var.getWidth(), jy0Var.getPaint().measureText(jy0Var.getText().toString())), jy0Var.getBottom()));
        arrayList.add(new RectF(frameLayout.getWidth() - (34.0f * width), 18.0f * width, frameLayout.getWidth() - (12.0f * width), width * 187.0f));
        Path path = new Path();
        h(frameLayout.getWidth(), frameLayout.getHeight(), path);
        RectF rectF3 = new RectF();
        path.computeBounds(rectF3, true);
        arrayList.add(rectF3);
        arrayList.add(new RectF(f, b5dVar.getTop() + f2, c + f, f2 + b5dVar.getBottom()));
        if (this.a) {
            rectF = new RectF(this.f);
        } else {
            rectF = new RectF();
        }
        arrayList.add(rectF);
        if (this.Q.getVisibility() == 0) {
            rectF2 = new RectF(zwaVar.getLeft(), zwaVar.getTop(), zwaVar.getRight(), zwaVar.getBottom());
        } else {
            rectF2 = new RectF();
        }
        arrayList.add(rectF2);
        return arrayList;
    }

    public float[] getStickerStyle() {
        return this.c0;
    }

    public jo getUsdBalanceView() {
        return this.P;
    }

    public final void h(float f, float f2, Path path) {
        path.rewind();
        float f3 = 336 - this.U;
        path.addRoundRect(((f3 - 48.0f) * f) / 336.0f, 0.36097562f * f2, (f3 * f) / 336.0f, 0.5365854f * f2, (f * 8.0f) / 336.0f, 0.03902439f * f2, Path.Direction.CW);
    }

    public final void i(float f, float f2) {
        if (this.V == f && this.W == f2) {
            return;
        }
        this.V = f;
        if (f == 0.0f) {
            this.n = false;
        }
        this.W = f2;
        this.O.invalidate();
        this.P.invalidate();
    }

    public final void j(int i, long j) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        SpannableString spannableString = new SpannableString("GRAM");
        boolean z = false;
        spannableString.setSpan(new d5d(this), 0, spannableString.length(), 33);
        spannableStringBuilder.append((CharSequence) spannableString).append((CharSequence) " ");
        spannableStringBuilder.append((CharSequence) e(j));
        spannableStringBuilder.append((CharSequence) " ");
        int length = spannableStringBuilder.length();
        spannableStringBuilder.append((CharSequence) wi6.M0(2131749205, null));
        spannableStringBuilder.setSpan(new tl(this, (byte) 4), length, spannableStringBuilder.length(), 33);
        this.O.setText(spannableStringBuilder);
        long round = Math.round((j / 1.0E9d) * pk7.u1(i).n4.k.i * 100.0d);
        b5d b5dVar = this.P;
        mj0.h();
        if (round % 100 == 0) {
            z = true;
        }
        b5dVar.setText(mj0.f("USD", 2, round, z));
    }

    public final void k(long j, long j2) {
        String str;
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        zwa zwaVar = this.Q;
        if (i <= 0) {
            zwaVar.setVisibility(8);
            return;
        }
        Object[] objArr = {x8d.d(j)};
        dxb dxbVar = null;
        String a0 = wi6.a0(null, null, 2131742408, objArr);
        if (j2 > 0) {
            str = wi6.a0(null, null, 2131742648, x8d.e(j2, true));
        } else {
            str = null;
        }
        zwaVar.getClass();
        zwaVar.e = new dxb(a0, 11.5f, bm.o());
        if (str != null) {
            dxbVar = new dxb(str, 11.5f, null);
        }
        zwaVar.f = dxbVar;
        if (str != null) {
            a0 = ((Object) a0) + " " + ((Object) str);
        }
        zwaVar.setContentDescription(a0);
        zwaVar.requestLayout();
        zwaVar.invalidate();
        zwaVar.setVisibility(0);
    }

    public final void m(c cVar) {
        if (cVar != null) {
            int i = cVar.a;
            setCardHolder(moc.r(znc.h(i).f()).toUpperCase());
            if (cVar.A() != null) {
                setCardNumber(d(cVar.A().toUpperCase()));
            }
            if (cVar.R()) {
                j(i, cVar.C());
            }
        }
    }

    public final void n() {
        float f;
        int i;
        double d;
        int f2;
        float f3;
        float f4;
        float f5;
        float f6;
        if (this.j0 != null) {
            float[] fArr = this.c0;
            char c = '\t';
            int i2 = 2;
            char c2 = 1;
            float f7 = 0.0f;
            if (fArr == null) {
                fArr = new float[]{0.0f, 1.0f, 1.0f, 0.0f, 1.0f, 1.0f, 0.5f, 0.5f, 1.0f, 1.0f};
            }
            float[] fArr2 = m6d.c;
            float[] fArr3 = new float[42];
            int i3 = 0;
            while (true) {
                char c3 = c;
                if (i3 >= i2) {
                    break;
                }
                int i4 = i3 << 2;
                int i5 = i4 + 10;
                char c4 = c2;
                if (fArr.length >= 18 && fArr[i5] >= f7) {
                    fArr3[i3 + 28] = 0.6f;
                    int i6 = (int) fArr[i5];
                    int i7 = i3 * 3;
                    int i8 = i7 + 30;
                    float f8 = ((i6 >> 16) & 255) / 255.0f;
                    f3 = f7;
                    float f9 = ((i6 >> 8) & 255) / 255.0f;
                    float f10 = (i6 & 255) / 255.0f;
                    float min = Math.min(f8, Math.min(f9, f10));
                    float max = Math.max(f8, Math.max(f9, f10)) - min;
                    float f11 = (fArr2[i2] * 0.0722f) + (fArr2[c4] * 0.7152f) + (fArr2[0] * 0.2126f);
                    float min2 = Math.min(1.0f, max / 0.15f);
                    int i9 = (max > f3 ? 1 : (max == f3 ? 0 : -1));
                    if (i9 > 0) {
                        f4 = (f8 - min) / max;
                    } else {
                        f4 = f3;
                    }
                    fArr3[i8] = ho4.z(f4, f11, min2, f11);
                    int i10 = i7 + 31;
                    if (i9 > 0) {
                        f5 = (f9 - min) / max;
                    } else {
                        f5 = f3;
                    }
                    fArr3[i10] = ho4.z(f5, f11, min2, f11);
                    int i11 = i7 + 32;
                    if (i9 > 0) {
                        f6 = (f10 - min) / max;
                    } else {
                        f6 = f3;
                    }
                    fArr3[i11] = ho4.z(f6, f11, min2, f11);
                    int i12 = (int) fArr[i5];
                    int i13 = (int) fArr[i4 + 11];
                    int o = m6d.o(-16216082, i12, i13);
                    int o2 = m6d.o(-15291399, i12, i13);
                    for (int i14 = 0; i14 < 3; i14++) {
                        int i15 = 16 - (i14 << 3);
                        float i16 = m6d.i(o, i15) * 0.73f;
                        float i17 = m6d.i(o2, i15) * 0.73f;
                        int i18 = i3 * 12;
                        fArr3[i18 + i14] = (i16 + i17) / 2.0f;
                        fArr3[i18 + 3 + i14] = i16;
                        fArr3[i18 + 6 + i14] = i17;
                        fArr3[i18 + 9 + i14] = i16;
                    }
                } else {
                    f3 = f7;
                    System.arraycopy(m6d.b, 0, fArr3, i3 * 12, 12);
                    fArr3[i3 + 28] = 1.0f;
                    System.arraycopy(fArr2, 0, fArr3, (i3 * 3) + 30, 3);
                }
                i3++;
                c = c3;
                c2 = c4;
                f7 = f3;
                i2 = 2;
            }
            char c5 = c2;
            float f12 = f7;
            int i19 = 0;
            for (int i20 = i2; i19 < i20; i20 = 2) {
                int i21 = i19 << 2;
                int i22 = i21 + 10;
                if (fArr.length >= 18 && fArr[i22] >= f12) {
                    f2 = fp2.f(0.2f, ((int) fArr[i21 + 12]) | (-16777216), ((int) fArr[i21 + 11]) | (-16777216));
                } else {
                    f2 = fp2.f(0.2f, -16611884, -16748084);
                }
                int i23 = i19 * 3;
                fArr3[i23 + 36] = ((f2 >> 16) & 255) / 255.0f;
                fArr3[i23 + 37] = ((f2 >> 8) & 255) / 255.0f;
                fArr3[i23 + 38] = (f2 & 255) / 255.0f;
                i19++;
            }
            System.arraycopy(fArr, 6, fArr3, 24, 4);
            float[] fArr4 = this.c0;
            if (fArr4 != null && fArr4.length > 8) {
                f = Math.max(f12, Math.min(1.0f, fArr4[8]));
            } else {
                f = 1.0f;
            }
            o5d o5dVar = this.j0;
            float V1 = bm.V1(fArr3[30], fArr3[33], f);
            float V12 = bm.V1(fArr3[31], fArr3[34], f);
            float V13 = bm.V1(fArr3[32], fArr3[35], f);
            float[] fArr5 = o5d.j;
            float[] a = o5d.a(V1, V12, V13);
            float f13 = a[0];
            float f14 = a[c5];
            float f15 = a[2];
            if (f13 == o5dVar.e && f14 == o5dVar.f && f15 == o5dVar.g) {
                return;
            }
            o5dVar.e = f13;
            o5dVar.f = f14;
            o5dVar.g = f15;
            float[] fArr6 = o5d.k;
            if (fArr6 == null) {
                fArr6 = o5d.a(0.0f, 0.47809f, 1.0f);
                o5d.k = fArr6;
            }
            float f16 = fArr6[0];
            float f17 = fArr6[c5];
            double d2 = (f16 - f17) / 1.4142135623730951d;
            double d3 = ((f16 + f17) - (fArr6[2] * 2.0f)) / 2.449489742783178d;
            double d4 = (f13 - f14) / 1.4142135623730951d;
            double d5 = ((f13 + f14) - (f15 * 2.0f)) / 2.449489742783178d;
            int i24 = 0;
            double IEEEremainder = Math.IEEEremainder(Math.atan2(d5, d4) - Math.atan2(d3, d2), 6.283185307179586d);
            double min3 = ((Math.min(1.0d, Math.abs(IEEEremainder) / 1.0471975511965976d) * (-0.30000001192092896d)) + 1.0d) * (Math.hypot(d4, d5) / Math.hypot(d2, d3));
            double cos = Math.cos(IEEEremainder);
            double sin = Math.sin(IEEEremainder) / 1.7320508075688772d;
            double d6 = ((cos - (cos * 0.3333333333333333d)) * min3) + 0.3333333333333333d;
            double d7 = 0.3333333333333333d - ((cos * min3) * 0.3333333333333333d);
            float[] fArr7 = new float[20];
            int i25 = 0;
            while (true) {
                i = 3;
                if (i25 >= 3) {
                    break;
                }
                int i26 = i24;
                while (i26 < i) {
                    if (i25 == i26) {
                        d = d6;
                    } else {
                        d = d7;
                    }
                    if (i26 == (i25 + 1) % 3) {
                        d -= min3 * sin;
                    } else if (i26 == (i25 + 2) % 3) {
                        d = (min3 * sin) + d;
                    }
                    int i27 = i24;
                    double d8 = sin;
                    fArr7[(i25 * 5) + i26] = (float) d;
                    i26++;
                    i24 = i27;
                    sin = d8;
                    i = 3;
                }
                i25++;
            }
            int i28 = i24;
            int i29 = i28;
            while (i29 < i) {
                float f18 = (fArr5[2] * fArr7[i29 + 10]) + (fArr5[c5] * fArr7[i29 + 5]) + (fArr5[i28] * fArr7[i29]);
                for (int i30 = i28; i30 < 3; i30++) {
                    int i31 = (i30 * 5) + i29;
                    fArr7[i31] = (fArr5[i29] - f18) + fArr7[i31];
                }
                i29++;
                i = 3;
            }
            fArr7[18] = 1.0f;
            o5dVar.d.setColorFilter(new ColorMatrixColorFilter(fArr7));
            o5dVar.invalidateSelf();
        }
    }

    @Override
    public final void onAttachedToWindow() {
        View view;
        super.onAttachedToWindow();
        if (getParent() instanceof View) {
            view = (View) getParent();
        } else {
            view = null;
        }
        if (view != null) {
            view.setTranslationZ(bm.M(16.0f));
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                viewGroup.setClipChildren(false);
                viewGroup.setClipToPadding(false);
            }
        }
        if (this.b0 != null) {
            xw7.f(this.a0).b(this, xw7.h4);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        View view;
        if (getParent() instanceof View) {
            view = (View) getParent();
        } else {
            view = null;
        }
        if (view != null) {
            view.setTranslationZ(0.0f);
        }
        super.onDetachedFromWindow();
        if (this.b0 != null) {
            xw7.f(this.a0).n(this, xw7.h4);
        }
    }

    public void setAdditionalTilt(float f) {
        this.r = f;
        this.E.setAdditionalTilt(f);
    }

    public void setCardHolder(CharSequence charSequence) {
        this.H.setText(charSequence);
    }

    public void setCardIcon(int i) {
        this.T = i;
        this.E.setCardIcon(i);
    }

    public void setCardNumber(String str) {
        if (str != null && !str.equals(this.S)) {
            this.S = str;
            this.E.setHasCardNumber(true);
            this.I.invalidate();
        }
    }

    public void setCardOnClickListener(View.OnClickListener onClickListener) {
        this.G = onClickListener;
        this.E.setOnClickListener(onClickListener);
    }

    public void setDiamondOnCard(boolean z) {
        this.a = z;
        this.O.invalidate();
    }

    public void setOnFrontContentPresented(Runnable runnable) {
        if (runnable != null) {
            runnable.run();
        }
    }

    public void setStickerImpact(float f) {
        this.E.setScaleX(f);
        this.E.setScaleY(f);
    }

    public void setStickerStyle(float[] fArr) {
        this.c0 = fArr;
        n();
        this.O.invalidate();
        this.I.invalidate();
        this.E.setStickerStyle(fArr);
        this.P.setTextColor(fp2.f(fArr[8], m6d.q(-7868417, 0, fArr), m6d.q(-7868417, 3, fArr)));
        this.H.invalidate();
        this.Q.invalidate();
    }

    public void setUseGyroscope(float f) {
        this.s = f;
        this.E.setUseGyroscope(f);
    }

    public f5d(Context context) {
        this(context, 2131232850, 46);
    }
}
