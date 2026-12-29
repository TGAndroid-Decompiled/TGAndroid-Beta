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
public final class qp9 extends to9 implements rle, xje, dp9, zt3 {
    public final RadialProgress2 H;
    public final ImageReceiver I;
    public final cp9 J;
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
    public as9 W;
    public dc7 a0;
    public TLRPC.Document b0;
    public int c0;
    public boolean d0;
    public int e0;
    public final int n;
    public final ule r;
    public final Paint s;
    public final Paint w;
    public final TextPaint x;
    public final TextPaint y;

    public qp9(int i, ule uleVar, Context context) {
        super(context);
        this.s = new Paint(1);
        this.w = new Paint(1);
        this.x = new TextPaint(1);
        this.y = new TextPaint(1);
        int M = nm.M(10.0f);
        this.L = M;
        int M2 = nm.M(44.0f);
        this.M = M2;
        this.N = nm.M(16.0f);
        this.O = nm.M(16.0f);
        this.c0 = -1;
        this.e0 = ane.b;
        this.n = i;
        this.r = uleVar;
        setWillNotDraw(false);
        setMinimumHeight(nm.M(66.0f));
        this.K = bu3.q(i).k();
        RadialProgress2 radialProgress2 = new RadialProgress2(this, uleVar);
        this.H = radialProgress2;
        radialProgress2.setCircleRadius(nm.M(24.0f));
        int i2 = this.N;
        radialProgress2.o(i2, M, i2 + M2, M2 + M);
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.I = imageReceiver;
        imageReceiver.C1 = true;
        imageReceiver.o0(nm.M(6.0f));
        cp9 cp9Var = new cp9(context, uleVar, new hj8(this, (byte) 9));
        this.J = cp9Var;
        addView(cp9Var.a, euh.e(-2, -2, 51));
        updateColors();
    }

    @Override
    public final void H(boolean z) {
        m(true);
    }

    @Override
    public final void T(String str) {
        this.H.n(true, 1.0f);
        m(true);
    }

    @Override
    public final boolean a(int i, int i2) {
        return this.J.f(i, i2);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(yle.fg));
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
        int i3 = ane.b;
        if (i2 != i3) {
            this.e0 = i3;
            try {
                RadialProgress2 radialProgress2 = this.H;
                ule uleVar = this.r;
                if (radialProgress2 != null && (i = this.c0) >= 0) {
                    radialProgress2.d = yle.u0(i, uleVar);
                }
                if (this.d0 && (getBackground() instanceof nq9)) {
                    ((nq9) getBackground()).a(yle.u0(yle.X5, uleVar));
                }
            } catch (Exception e) {
                ug4.g(e, true);
            }
        }
        super.draw(canvas);
    }

    @Override
    public final void e(int i) {
        int i2;
        int M = nm.M(16.0f);
        if (this.Q) {
            i = 0;
        }
        int i3 = M + i;
        this.O = i3;
        if (this.P) {
            i3 += nm.M(21.0f);
        }
        this.N = i3;
        if (this.P) {
            i2 = nm.M(31.0f);
        } else {
            i2 = this.L;
        }
        int i4 = this.N;
        int i5 = this.M;
        this.H.o(i4, i2, i4 + i5, i5 + i2);
        requestLayout();
    }

    public final void g(TLRPC.Document document) {
        String str;
        File file;
        String str2;
        boolean z;
        boolean z2;
        int i;
        int i2;
        dc7 dc7Var;
        String str3;
        c87 c87Var;
        nm0 nm0Var = this.a;
        au5 au5Var = null;
        if (nm0Var != null && (c87Var = nm0Var.g) != null) {
            str = c87Var.e;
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
        boolean k3 = dc7.k3(document);
        if (!z && !k3) {
            z2 = false;
        } else {
            z2 = true;
        }
        this.P = z2;
        int M = nm.M(16.0f);
        if (this.Q) {
            i = 0;
        } else {
            i = this.c;
        }
        int i3 = M + i;
        this.O = i3;
        if (this.P) {
            i3 += nm.M(21.0f);
        }
        this.N = i3;
        if (this.P) {
            i2 = nm.M(31.0f);
        } else {
            i2 = this.L;
        }
        int i4 = this.N;
        int i5 = this.M;
        this.H.o(i4, i2, i4 + i5, i5 + i2);
        ImageReceiver imageReceiver = this.I;
        if (z) {
            imageReceiver.g0(this.O, nm.M(10.0f), nm.M(86.0f), nm.M(86.0f));
            imageReceiver.b0(au5.g(str), "86_86", null, null, document, 1);
        } else if (k3) {
            TLRPC.PhotoSize y = pg4.y(document.thumbs, 320, false, null, true);
            as9 as9Var = this.W;
            if (as9Var == null) {
                dc7Var = null;
            } else {
                dc7Var = as9Var.a.t3;
            }
            imageReceiver.g0(this.O, nm.M(10.0f), nm.M(86.0f), nm.M(86.0f));
            if (y != null) {
                au5Var = au5.c(y, document);
            }
            au5 au5Var2 = au5Var;
            BitmapDrawable i6 = zt5.i(document.thumbs);
            if (dc7Var == null) {
                dc7Var = this.a0;
            }
            imageReceiver.b0(au5Var2, "86_86", i6, null, dc7Var, 1);
        } else {
            imageReceiver.f();
        }
    }

    @Override
    public wp9 getCaptionEditText() {
        return this.J.a;
    }

    @Override
    public int getObserverTag() {
        return this.K;
    }

    @Override
    public nm0 getRow() {
        return this.a;
    }

    @Override
    public final void h(ArrayList arrayList) {
        this.J.e(arrayList);
    }

    public final TLRPC.Document i() {
        c87 c87Var;
        nm0 nm0Var = this.a;
        if (nm0Var != null && (c87Var = nm0Var.g) != null) {
            return c87Var.h;
        }
        return null;
    }

    @Override
    public final void j(long j, long j2) {
        float min;
        if (j2 <= 0) {
            min = 0.0f;
        } else {
            min = Math.min(1.0f, ((float) j) / ((float) j2));
        }
        this.H.n(true, min);
    }

    public final boolean k() {
        c87 c87Var;
        nm0 nm0Var = this.a;
        if (nm0Var != null && (c87Var = nm0Var.g) != null && c87Var.a()) {
            return true;
        }
        return false;
    }

    public final void l() {
        int i;
        float f;
        int i2;
        int i3;
        c87 c87Var;
        TLRPC.Document i4 = i();
        if (i4 == null) {
            return;
        }
        if (this.P) {
            i = this.O;
            f = 97.0f;
        } else {
            i = this.N;
            f = 54.0f;
        }
        int M = nm.M(f) + i;
        int M2 = nm.M(40.0f);
        if (getMeasuredWidth() > 0) {
            i2 = getMeasuredWidth();
        } else {
            i2 = nm.q.x;
        }
        int M3 = (i2 - M) - nm.M(16.0f);
        if (this.Q) {
            i3 = this.c;
        } else {
            i3 = 0;
        }
        int max = Math.max(M2, M3 - i3);
        TextPaint textPaint = this.x;
        textPaint.setTextSize(nm.M(15.0f));
        textPaint.setTypeface(nm.o());
        TextPaint textPaint2 = this.y;
        textPaint2.setTextSize(nm.M(13.0f));
        String D = pg4.D(i4);
        if (TextUtils.isEmpty(D) && (c87Var = this.a.g) != null && !TextUtils.isEmpty(c87Var.e)) {
            D = new File(this.a.g.e).getName();
        }
        if (D == null) {
            D = "";
        }
        CharSequence ellipsize = TextUtils.ellipsize(D, textPaint, max, TextUtils.TruncateAt.END);
        Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
        this.U = new StaticLayout(ellipsize, textPaint, max, alignment, 1.0f, 0.0f, false);
        long j = i4.size;
        if (j <= 0) {
            c87 c87Var2 = this.a.g;
            if (c87Var2 != null && !TextUtils.isEmpty(c87Var2.e)) {
                j = new File(this.a.g.e).length();
            } else {
                j = 0;
            }
        }
        this.V = new StaticLayout(nm.j0(j, false, false), textPaint2, max, alignment, 1.0f, 0.0f, false);
    }

    public final void m(boolean r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qp9.m(boolean):void");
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
        bu3.q(this.n).v(this);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        int i;
        float f;
        int height;
        yje textSelectionHelper;
        int i2;
        float f2;
        if (i() != null) {
            boolean z = this.P;
            ule uleVar = this.r;
            if (z && !this.I.g(canvas)) {
                int u0 = yle.u0(yle.re, uleVar);
                Paint paint = this.w;
                paint.setColor(u0);
                canvas.drawRoundRect(this.O, nm.M(10.0f), nm.M(86.0f) + this.O, nm.M(96.0f), nm.M(6.0f), nm.M(6.0f), paint);
            }
            this.H.draw(canvas);
            if (this.P) {
                i = this.O;
                f = 97.0f;
            } else {
                i = this.N;
                f = 54.0f;
            }
            int M = nm.M(f) + i;
            this.x.setColor(yle.u0(yle.oe, uleVar));
            int M2 = nm.M(12.0f);
            if (this.U != null) {
                canvas.save();
                canvas.translate(M, M2);
                this.U.draw(canvas);
                canvas.restore();
            }
            this.y.setColor(yle.u0(yle.Yd, uleVar));
            StaticLayout staticLayout = this.U;
            int i3 = 0;
            if (staticLayout == null) {
                height = 0;
            } else {
                height = staticLayout.getHeight();
            }
            int M3 = nm.M(2.0f) + M2 + height;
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
                    float M4 = nm.M(8.0f) + i2;
                    float M5 = nm.M(2.0f);
                    int width = getWidth();
                    if (this.Q) {
                        i3 = this.c;
                    }
                    float M6 = (width - i3) - nm.M(8.0f);
                    if (this.P) {
                        f2 = 104.0f;
                    } else {
                        f2 = 64.0f;
                    }
                    canvas.drawRoundRect(M4, M5, M6, nm.M(f2), nm.M(8.0f), nm.M(8.0f), this.s);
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
        this.J.g(i6, i5, i7, nm.M(f));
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
        setMeasuredDimension(size, nm.M(f) + h);
    }

    @Override
    public final boolean onTouchEvent(android.view.MotionEvent r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qp9.onTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override
    public final void updateColors() {
        this.s.setColor(yle.u0(yle.fg, this.r));
        cp9 cp9Var = this.J;
        if (cp9Var != null) {
            cp9Var.a();
        }
    }

    @Override
    public final void n(long j, long j2) {
    }
}
