package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.BitmapDrawable;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.io.File;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.RadialProgress2;
public final class cx9 extends fw9 implements hrd, ppd, pw9, ax3 {
    public final RadialProgress2 H;
    public final ImageReceiver I;
    public final ow9 J;
    public final int K;
    public final int L;
    public final int M;
    public int N;
    public int O;
    public boolean P;
    public boolean Q;
    public boolean R;
    public boolean S;
    public byte T;
    public StaticLayout U;
    public StaticLayout V;
    public pz9 W;
    public vh7 a0;
    public TLRPC.Document b0;
    public int c0;
    public boolean d0;
    public int e0;
    public final int n;
    public final krd r;
    public final Paint s;
    public final Paint w;
    public final TextPaint x;
    public final TextPaint y;

    public cx9(int i, krd krdVar, Context context) {
        super(context);
        this.s = new Paint(1);
        this.w = new Paint(1);
        this.x = new TextPaint(1);
        this.y = new TextPaint(1);
        int M = an.M(10.0f);
        this.L = M;
        int M2 = an.M(44.0f);
        this.M = M2;
        this.N = an.M(16.0f);
        this.O = an.M(16.0f);
        this.c0 = -1;
        this.e0 = qsd.b;
        this.n = i;
        this.r = krdVar;
        setWillNotDraw(false);
        setMinimumHeight(an.M(66.0f));
        this.K = cx3.q(i).k();
        RadialProgress2 radialProgress2 = new RadialProgress2(this, krdVar);
        this.H = radialProgress2;
        radialProgress2.setCircleRadius(an.M(24.0f));
        int i2 = this.N;
        radialProgress2.o(i2, M, i2 + M2, M2 + M);
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.I = imageReceiver;
        imageReceiver.C1 = true;
        imageReceiver.p0(an.M(6.0f));
        ow9 ow9Var = new ow9(context, krdVar, new zl8(this, (byte) 13));
        this.J = ow9Var;
        addView(ow9Var.a, tzg.e(-2, -2, 51));
        updateColors();
    }

    @Override
    public final void F(boolean z) {
        m(true);
    }

    @Override
    public final void S(String str) {
        this.H.n(true, 1.0f);
        m(true);
    }

    @Override
    public final boolean a(int i, int i2) {
        return this.J.f(i, i2);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(ord.fg));
    }

    @Override
    public final void b() {
        this.J.i();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        this.J.c(canvas);
    }

    @Override
    public final void draw(Canvas canvas) {
        int i;
        int i2 = this.e0;
        int i3 = qsd.b;
        if (i2 != i3) {
            this.e0 = i3;
            try {
                RadialProgress2 radialProgress2 = this.H;
                krd krdVar = this.r;
                if (radialProgress2 != null && (i = this.c0) >= 0) {
                    radialProgress2.d = ord.u0(i, krdVar);
                }
                if (this.d0 && (getBackground() instanceof by9)) {
                    ((by9) getBackground()).a(ord.u0(ord.X5, krdVar));
                }
            } catch (Exception e) {
                mk4.g(e, true);
            }
        }
        super.draw(canvas);
    }

    @Override
    public final void e(int i) {
        int i2;
        int M = an.M(16.0f);
        if (this.Q) {
            i = 0;
        }
        int i3 = M + i;
        this.O = i3;
        if (this.P) {
            i3 += an.M(21.0f);
        }
        this.N = i3;
        if (this.P) {
            i2 = an.M(31.0f);
        } else {
            i2 = this.L;
        }
        int i4 = this.N;
        int i5 = this.M;
        this.H.o(i4, i2, i4 + i5, i5 + i2);
        requestLayout();
    }

    @Override
    public final void g(ArrayList arrayList) {
        this.J.e(arrayList);
    }

    @Override
    public ix9 getCaptionEditText() {
        return this.J.a;
    }

    @Override
    public int getObserverTag() {
        return this.K;
    }

    @Override
    public jn0 getRow() {
        return this.a;
    }

    public final void h(TLRPC.Document document) {
        String str;
        File file;
        String str2;
        boolean z;
        boolean z2;
        int i;
        int i2;
        vh7 vh7Var;
        String str3;
        sd7 sd7Var;
        jn0 jn0Var = this.a;
        oz5 oz5Var = null;
        if (jn0Var != null && (sd7Var = jn0Var.g) != null) {
            str = sd7Var.e;
        } else {
            str = null;
        }
        if (TextUtils.isEmpty(str)) {
            file = null;
        } else {
            file = new File(str);
        }
        if (document != null && (str3 = document.mime_type) != null) {
            str2 = str3.toLowerCase();
        } else {
            str2 = "";
        }
        if (k() && file != null && file.exists() && (str2.startsWith("image/") || str2.equals("video/mp4"))) {
            z = true;
        } else {
            z = false;
        }
        boolean i3 = vh7.i3(document);
        if (!z && !i3) {
            z2 = false;
        } else {
            z2 = true;
        }
        this.P = z2;
        int M = an.M(16.0f);
        if (this.Q) {
            i = 0;
        } else {
            i = this.c;
        }
        int i4 = M + i;
        this.O = i4;
        if (this.P) {
            i4 += an.M(21.0f);
        }
        this.N = i4;
        if (this.P) {
            i2 = an.M(31.0f);
        } else {
            i2 = this.L;
        }
        int i5 = this.N;
        int i6 = this.M;
        this.H.o(i5, i2, i5 + i6, i6 + i2);
        ImageReceiver imageReceiver = this.I;
        if (z) {
            imageReceiver.h0(this.O, an.M(10.0f), an.M(86.0f), an.M(86.0f));
            imageReceiver.c0(oz5.g(str), "86_86", null, null, document, 1);
        } else if (i3) {
            TLRPC.PhotoSize y = hk4.y(document.thumbs, 320, false, null, true);
            pz9 pz9Var = this.W;
            if (pz9Var == null) {
                vh7Var = null;
            } else {
                vh7Var = pz9Var.a.t3;
            }
            imageReceiver.h0(this.O, an.M(10.0f), an.M(86.0f), an.M(86.0f));
            if (y != null) {
                oz5Var = oz5.c(y, document);
            }
            oz5 oz5Var2 = oz5Var;
            BitmapDrawable i7 = nz5.i(document.thumbs);
            if (vh7Var == null) {
                vh7Var = this.a0;
            }
            imageReceiver.c0(oz5Var2, "86_86", i7, null, vh7Var, 1);
        } else {
            imageReceiver.f();
        }
    }

    @Override
    public final void i(long j, long j2) {
        float min;
        if (j2 <= 0) {
            min = 0.0f;
        } else {
            min = Math.min(1.0f, ((float) j) / ((float) j2));
        }
        this.H.n(true, min);
    }

    public final TLRPC.Document j() {
        sd7 sd7Var;
        jn0 jn0Var = this.a;
        if (jn0Var != null && (sd7Var = jn0Var.g) != null) {
            return sd7Var.h;
        }
        return null;
    }

    public final boolean k() {
        sd7 sd7Var;
        jn0 jn0Var = this.a;
        if (jn0Var != null && (sd7Var = jn0Var.g) != null && sd7Var.a()) {
            return true;
        }
        return false;
    }

    public final void l() {
        int i;
        float f;
        int i2;
        int i3;
        sd7 sd7Var;
        TLRPC.Document j = j();
        if (j == null) {
            return;
        }
        if (this.P) {
            i = this.O;
            f = 97.0f;
        } else {
            i = this.N;
            f = 54.0f;
        }
        int M = an.M(f) + i;
        int M2 = an.M(40.0f);
        if (getMeasuredWidth() > 0) {
            i2 = getMeasuredWidth();
        } else {
            i2 = an.q.x;
        }
        int M3 = (i2 - M) - an.M(16.0f);
        if (this.Q) {
            i3 = this.c;
        } else {
            i3 = 0;
        }
        int max = Math.max(M2, M3 - i3);
        TextPaint textPaint = this.x;
        textPaint.setTextSize(an.M(15.0f));
        textPaint.setTypeface(an.o());
        TextPaint textPaint2 = this.y;
        textPaint2.setTextSize(an.M(13.0f));
        String D = hk4.D(j);
        if (TextUtils.isEmpty(D) && (sd7Var = this.a.g) != null && !TextUtils.isEmpty(sd7Var.e)) {
            D = new File(this.a.g.e).getName();
        }
        if (D == null) {
            D = "";
        }
        CharSequence ellipsize = TextUtils.ellipsize(D, textPaint, max, TextUtils.TruncateAt.END);
        Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
        this.U = new StaticLayout(ellipsize, textPaint, max, alignment, 1.0f, 0.0f, false);
        long j2 = j.size;
        if (j2 <= 0) {
            sd7 sd7Var2 = this.a.g;
            if (sd7Var2 != null && !TextUtils.isEmpty(sd7Var2.e)) {
                j2 = new File(this.a.g.e).length();
            } else {
                j2 = 0;
            }
        }
        this.V = new StaticLayout(an.j0(j2, false, false), textPaint2, max, alignment, 1.0f, 0.0f, false);
    }

    public final void m(boolean r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cx9.m(boolean):void");
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.R = true;
        this.H.l(this);
        this.I.H();
        m(false);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.R = false;
        this.I.J();
        cx3.q(this.n).v(this);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        int i;
        float f;
        int height;
        qpd textSelectionHelper;
        int i2;
        float f2;
        if (j() != null) {
            boolean z = this.P;
            krd krdVar = this.r;
            if (z && !this.I.g(canvas)) {
                int u0 = ord.u0(ord.re, krdVar);
                Paint paint = this.w;
                paint.setColor(u0);
                canvas.drawRoundRect(this.O, an.M(10.0f), an.M(86.0f) + this.O, an.M(96.0f), an.M(6.0f), an.M(6.0f), paint);
            }
            this.H.draw(canvas);
            if (this.P) {
                i = this.O;
                f = 97.0f;
            } else {
                i = this.N;
                f = 54.0f;
            }
            int M = an.M(f) + i;
            this.x.setColor(ord.u0(ord.oe, krdVar));
            int M2 = an.M(12.0f);
            if (this.U != null) {
                canvas.save();
                canvas.translate(M, M2);
                this.U.draw(canvas);
                canvas.restore();
            }
            this.y.setColor(ord.u0(ord.Yd, krdVar));
            StaticLayout staticLayout = this.U;
            int i3 = 0;
            if (staticLayout == null) {
                height = 0;
            } else {
                height = staticLayout.getHeight();
            }
            int M3 = an.M(2.0f) + M2 + height;
            if (this.V != null) {
                canvas.save();
                canvas.translate(M, M3);
                this.V.draw(canvas);
                canvas.restore();
            }
            if (this.W != null && (getParent() instanceof RecyclerView) && (textSelectionHelper = this.W.a.getTextSelectionHelper()) != null && textSelectionHelper.w()) {
                ((RecyclerView) getParent()).getClass();
                int U = RecyclerView.U(this);
                if (U > textSelectionHelper.p0 && U <= textSelectionHelper.s0) {
                    if (this.Q) {
                        i2 = 0;
                    } else {
                        i2 = this.c;
                    }
                    float M4 = an.M(8.0f) + i2;
                    float M5 = an.M(2.0f);
                    int width = getWidth();
                    if (this.Q) {
                        i3 = this.c;
                    }
                    float M6 = (width - i3) - an.M(8.0f);
                    if (this.P) {
                        f2 = 104.0f;
                    } else {
                        f2 = 64.0f;
                    }
                    canvas.drawRoundRect(M4, M5, M6, an.M(f2), an.M(8.0f), an.M(8.0f), this.s);
                }
            }
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        float f;
        boolean z2 = this.Q;
        int i5 = this.c;
        int i6 = 0;
        if (!z2) {
            i6 = i5;
            i5 = 0;
        }
        int i7 = i3 - i;
        if (this.P) {
            f = 106.0f;
        } else {
            f = 66.0f;
        }
        this.J.g(i6, i5, i7, an.M(f));
        l();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        float f;
        int size = View.MeasureSpec.getSize(i);
        boolean z = this.Q;
        int i3 = this.c;
        int i4 = 0;
        if (!z) {
            i4 = i3;
            i3 = 0;
        }
        int h = this.J.h(i4, i3, size);
        if (this.P) {
            f = 106.0f;
        } else {
            f = 66.0f;
        }
        setMeasuredDimension(size, an.M(f) + h);
    }

    @Override
    public final boolean onTouchEvent(android.view.MotionEvent r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cx9.onTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override
    public final void updateColors() {
        this.s.setColor(ord.u0(ord.fg, this.r));
        ow9 ow9Var = this.J;
        if (ow9Var != null) {
            ow9Var.a();
        }
    }

    @Override
    public final void n(long j, long j2) {
    }
}
