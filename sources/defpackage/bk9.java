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
public final class bk9 extends gj9 implements tue, zse, qj9, js3 {
    public final RadialProgress2 H;
    public final ImageReceiver I;
    public final gk4 J;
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
    public jm9 W;
    public z77 a0;
    public TLRPC.Document b0;
    public int c0;
    public boolean d0;
    public int e0;
    public final int n;
    public final wue r;
    public final Paint s;
    public final Paint w;
    public final TextPaint x;
    public final TextPaint y;

    public bk9(int i, wue wueVar, Context context) {
        super(context);
        this.s = new Paint(1);
        this.w = new Paint(1);
        this.x = new TextPaint(1);
        this.y = new TextPaint(1);
        int M = pm.M(10.0f);
        this.L = M;
        int M2 = pm.M(44.0f);
        this.M = M2;
        this.N = pm.M(16.0f);
        this.O = pm.M(16.0f);
        this.c0 = -1;
        this.e0 = bwe.b;
        this.n = i;
        this.r = wueVar;
        setWillNotDraw(false);
        setMinimumHeight(pm.M(66.0f));
        this.K = ls3.q(i).k();
        RadialProgress2 radialProgress2 = new RadialProgress2(this, wueVar);
        this.H = radialProgress2;
        radialProgress2.setCircleRadius(pm.M(24.0f));
        int i2 = this.N;
        radialProgress2.o(i2, M, i2 + M2, M2 + M);
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.I = imageReceiver;
        imageReceiver.C1 = true;
        imageReceiver.o0(pm.M(6.0f));
        gk4 gk4Var = new gk4(context, wueVar, new g88(this, (byte) 15));
        this.J = gk4Var;
        addView((gk9) gk4Var.c, g2i.e(-2, -2, 51));
        updateColors();
    }

    @Override
    public final void G(boolean z) {
        n(true);
    }

    @Override
    public final void S(String str) {
        this.H.n(true, 1.0f);
        n(true);
    }

    @Override
    public final boolean a(int i, int i2) {
        return this.J.E(i, i2);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(ave.fg));
    }

    @Override
    public final void b() {
        this.J.L();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        this.J.n(canvas);
    }

    @Override
    public final void draw(Canvas canvas) {
        int i;
        int i2 = this.e0;
        int i3 = bwe.b;
        if (i2 != i3) {
            this.e0 = i3;
            try {
                RadialProgress2 radialProgress2 = this.H;
                wue wueVar = this.r;
                if (radialProgress2 != null && (i = this.c0) >= 0) {
                    radialProgress2.d = ave.u0(i, wueVar);
                }
                if (this.d0 && (getBackground() instanceof wk9)) {
                    ((wk9) getBackground()).a(ave.u0(ave.X5, wueVar));
                }
            } catch (Exception e) {
                qe4.g(e, true);
            }
        }
        super.draw(canvas);
    }

    @Override
    public final void e(int i) {
        int i2;
        int M = pm.M(16.0f);
        if (this.Q) {
            i = 0;
        }
        int i3 = M + i;
        this.O = i3;
        if (this.P) {
            i3 += pm.M(21.0f);
        }
        this.N = i3;
        if (this.P) {
            i2 = pm.M(31.0f);
        } else {
            i2 = this.L;
        }
        int i4 = this.N;
        int i5 = this.M;
        this.H.o(i4, i2, i4 + i5, i5 + i2);
        requestLayout();
    }

    @Override
    public final void f(ArrayList arrayList) {
        this.J.s(arrayList);
    }

    @Override
    public gk9 getCaptionEditText() {
        return (gk9) this.J.c;
    }

    @Override
    public int getObserverTag() {
        return this.K;
    }

    @Override
    public hm0 getRow() {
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
        z77 z77Var;
        String str3;
        f47 f47Var;
        hm0 hm0Var = this.a;
        tq5 tq5Var = null;
        if (hm0Var != null && (f47Var = hm0Var.g) != null) {
            str = f47Var.e;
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
        boolean k3 = z77.k3(document);
        if (!z && !k3) {
            z2 = false;
        } else {
            z2 = true;
        }
        this.P = z2;
        int M = pm.M(16.0f);
        if (this.Q) {
            i = 0;
        } else {
            i = this.c;
        }
        int i3 = M + i;
        this.O = i3;
        if (this.P) {
            i3 += pm.M(21.0f);
        }
        this.N = i3;
        if (this.P) {
            i2 = pm.M(31.0f);
        } else {
            i2 = this.L;
        }
        int i4 = this.N;
        int i5 = this.M;
        this.H.o(i4, i2, i4 + i5, i5 + i2);
        ImageReceiver imageReceiver = this.I;
        if (z) {
            imageReceiver.g0(this.O, pm.M(10.0f), pm.M(86.0f), pm.M(86.0f));
            imageReceiver.b0(tq5.g(str), "86_86", null, null, document, 1);
        } else if (k3) {
            TLRPC.PhotoSize y = le4.y(document.thumbs, 320, false, null, true);
            jm9 jm9Var = this.W;
            if (jm9Var == null) {
                z77Var = null;
            } else {
                z77Var = jm9Var.a.t3;
            }
            imageReceiver.g0(this.O, pm.M(10.0f), pm.M(86.0f), pm.M(86.0f));
            if (y != null) {
                tq5Var = tq5.d(y, document);
            }
            tq5 tq5Var2 = tq5Var;
            BitmapDrawable i6 = sq5.i(document.thumbs);
            if (z77Var == null) {
                z77Var = this.a0;
            }
            imageReceiver.b0(tq5Var2, "86_86", i6, null, z77Var, 1);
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
        f47 f47Var;
        hm0 hm0Var = this.a;
        if (hm0Var != null && (f47Var = hm0Var.g) != null) {
            return f47Var.h;
        }
        return null;
    }

    public final boolean k() {
        f47 f47Var;
        hm0 hm0Var = this.a;
        if (hm0Var != null && (f47Var = hm0Var.g) != null && f47Var.a()) {
            return true;
        }
        return false;
    }

    public final void l() {
        int i;
        float f;
        int i2;
        int i3;
        f47 f47Var;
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
        int M = pm.M(f) + i;
        int M2 = pm.M(40.0f);
        if (getMeasuredWidth() > 0) {
            i2 = getMeasuredWidth();
        } else {
            i2 = pm.q.x;
        }
        int M3 = (i2 - M) - pm.M(16.0f);
        if (this.Q) {
            i3 = this.c;
        } else {
            i3 = 0;
        }
        int max = Math.max(M2, M3 - i3);
        TextPaint textPaint = this.x;
        textPaint.setTextSize(pm.M(15.0f));
        textPaint.setTypeface(pm.o());
        TextPaint textPaint2 = this.y;
        textPaint2.setTextSize(pm.M(13.0f));
        String D = le4.D(j);
        if (TextUtils.isEmpty(D) && (f47Var = this.a.g) != null && !TextUtils.isEmpty(f47Var.e)) {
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
            f47 f47Var2 = this.a.g;
            if (f47Var2 != null && !TextUtils.isEmpty(f47Var2.e)) {
                j2 = new File(this.a.g.e).length();
            } else {
                j2 = 0;
            }
        }
        this.V = new StaticLayout(pm.j0(j2, false, false), textPaint2, max, alignment, 1.0f, 0.0f, false);
    }

    public final void n(boolean r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bk9.n(boolean):void");
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.R = true;
        this.H.l(this);
        this.I.H();
        n(false);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.R = false;
        this.I.J();
        ls3.q(this.n).v(this);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        int i;
        float f;
        int height;
        ate textSelectionHelper;
        int i2;
        float f2;
        if (j() != null) {
            boolean z = this.P;
            wue wueVar = this.r;
            if (z && !this.I.g(canvas)) {
                int u0 = ave.u0(ave.re, wueVar);
                Paint paint = this.w;
                paint.setColor(u0);
                canvas.drawRoundRect(this.O, pm.M(10.0f), pm.M(86.0f) + this.O, pm.M(96.0f), pm.M(6.0f), pm.M(6.0f), paint);
            }
            this.H.draw(canvas);
            if (this.P) {
                i = this.O;
                f = 97.0f;
            } else {
                i = this.N;
                f = 54.0f;
            }
            int M = pm.M(f) + i;
            this.x.setColor(ave.u0(ave.oe, wueVar));
            int M2 = pm.M(12.0f);
            if (this.U != null) {
                canvas.save();
                canvas.translate(M, M2);
                this.U.draw(canvas);
                canvas.restore();
            }
            this.y.setColor(ave.u0(ave.Yd, wueVar));
            StaticLayout staticLayout = this.U;
            int i3 = 0;
            if (staticLayout == null) {
                height = 0;
            } else {
                height = staticLayout.getHeight();
            }
            int M3 = pm.M(2.0f) + M2 + height;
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
                    float M4 = pm.M(8.0f) + i2;
                    float M5 = pm.M(2.0f);
                    int width = getWidth();
                    if (this.Q) {
                        i3 = this.c;
                    }
                    float M6 = (width - i3) - pm.M(8.0f);
                    if (this.P) {
                        f2 = 104.0f;
                    } else {
                        f2 = 64.0f;
                    }
                    canvas.drawRoundRect(M4, M5, M6, pm.M(f2), pm.M(8.0f), pm.M(8.0f), this.s);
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
        this.J.F(i6, i5, i7, pm.M(f));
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
        int G = this.J.G(i4, i3, size);
        if (this.P) {
            f = 106.0f;
        } else {
            f = 66.0f;
        }
        setMeasuredDimension(size, pm.M(f) + G);
    }

    @Override
    public final boolean onTouchEvent(android.view.MotionEvent r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bk9.onTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override
    public final void updateColors() {
        this.s.setColor(ave.u0(ave.fg, this.r));
        gk4 gk4Var = this.J;
        if (gk4Var != null) {
            gk4Var.d();
        }
    }

    @Override
    public final void m(long j, long j2) {
    }
}
