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
public final class gi9 extends jh9 implements hqb, pob, th9, tq3 {
    public final RadialProgress2 E;
    public final ImageReceiver F;
    public final sh9 G;
    public final int H;
    public final int I;
    public final int J;
    public int K;
    public int L;
    public boolean M;
    public boolean N;
    public boolean O;
    public boolean P;
    public byte Q;
    public StaticLayout R;
    public StaticLayout S;
    public sk9 T;
    public y57 U;
    public TLRPC.Document V;
    public int W;
    public boolean a0;
    public int b0;
    public final int n;
    public final kqb r;
    public final Paint s;
    public final Paint w;
    public final TextPaint x;
    public final TextPaint y;

    public gi9(int i, kqb kqbVar, Context context) {
        super(context);
        this.s = new Paint(1);
        this.w = new Paint(1);
        this.x = new TextPaint(1);
        this.y = new TextPaint(1);
        int M = gl.M(10.0f);
        this.I = M;
        int M2 = gl.M(44.0f);
        this.J = M2;
        this.K = gl.M(16.0f);
        this.L = gl.M(16.0f);
        this.W = -1;
        this.b0 = nrb.b;
        this.n = i;
        this.r = kqbVar;
        setWillNotDraw(false);
        setMinimumHeight(gl.M(66.0f));
        this.H = vq3.q(i).k();
        RadialProgress2 radialProgress2 = new RadialProgress2(this, kqbVar);
        this.E = radialProgress2;
        radialProgress2.setCircleRadius(gl.M(24.0f));
        int i2 = this.K;
        radialProgress2.p(i2, M, i2 + M2, M2 + M);
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.F = imageReceiver;
        imageReceiver.A1 = true;
        imageReceiver.q0(gl.M(6.0f));
        sh9 sh9Var = new sh9(context, kqbVar, new t29(this, (byte) 3));
        this.G = sh9Var;
        addView(sh9Var.a, que.e(-2, -2, 51));
        updateColors();
    }

    @Override
    public final void B(boolean z) {
        n(true);
    }

    @Override
    public final void M(String str) {
        this.E.o(true, 1.0f);
        n(true);
    }

    @Override
    public final boolean a(int i, int i2) {
        return this.G.f(i, i2);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(pqb.lg));
    }

    @Override
    public final void b() {
        this.G.i();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        this.G.c(canvas);
    }

    @Override
    public final void draw(Canvas canvas) {
        int i;
        int i2 = this.b0;
        int i3 = nrb.b;
        if (i2 != i3) {
            this.b0 = i3;
            try {
                RadialProgress2 radialProgress2 = this.E;
                kqb kqbVar = this.r;
                if (radialProgress2 != null && (i = this.W) >= 0) {
                    radialProgress2.d = pqb.v0(i, kqbVar);
                }
                if (this.a0 && (getBackground() instanceof dj9)) {
                    ((dj9) getBackground()).a(pqb.v0(pqb.d6, kqbVar));
                }
            } catch (Exception e) {
                yc4.g(e, true);
            }
        }
        super.draw(canvas);
    }

    @Override
    public final void e(int i) {
        int i2;
        int M = gl.M(16.0f);
        if (this.N) {
            i = 0;
        }
        int i3 = M + i;
        this.L = i3;
        if (this.M) {
            i3 += gl.M(21.0f);
        }
        this.K = i3;
        if (this.M) {
            i2 = gl.M(31.0f);
        } else {
            i2 = this.I;
        }
        int i4 = this.K;
        int i5 = this.J;
        this.E.p(i4, i2, i4 + i5, i5 + i2);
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
        y57 y57Var;
        String str3;
        t17 t17Var;
        mk0 mk0Var = this.a;
        io5 io5Var = null;
        if (mk0Var != null && (t17Var = mk0Var.g) != null) {
            str = t17Var.e;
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
        if (j() && file != null && file.exists() && (str2.startsWith("image/") || str2.equals("video/mp4"))) {
            z = true;
        } else {
            z = false;
        }
        boolean W2 = y57.W2(document);
        if (!z && !W2) {
            z2 = false;
        } else {
            z2 = true;
        }
        this.M = z2;
        int M = gl.M(16.0f);
        if (this.N) {
            i = 0;
        } else {
            i = this.c;
        }
        int i3 = M + i;
        this.L = i3;
        if (this.M) {
            i3 += gl.M(21.0f);
        }
        this.K = i3;
        if (this.M) {
            i2 = gl.M(31.0f);
        } else {
            i2 = this.I;
        }
        int i4 = this.K;
        int i5 = this.J;
        this.E.p(i4, i2, i4 + i5, i5 + i2);
        ImageReceiver imageReceiver = this.F;
        if (z) {
            imageReceiver.i0(this.L, gl.M(10.0f), gl.M(86.0f), gl.M(86.0f));
            imageReceiver.d0(io5.g(str), "86_86", null, null, document, 1);
        } else if (W2) {
            TLRPC.PhotoSize x = tc4.x(document.thumbs, 320, false, null, true);
            sk9 sk9Var = this.T;
            if (sk9Var == null) {
                y57Var = null;
            } else {
                y57Var = sk9Var.a.q3;
            }
            imageReceiver.i0(this.L, gl.M(10.0f), gl.M(86.0f), gl.M(86.0f));
            if (x != null) {
                io5Var = io5.c(x, document);
            }
            io5 io5Var2 = io5Var;
            BitmapDrawable i6 = ho5.i(document.thumbs);
            if (y57Var == null) {
                y57Var = this.U;
            }
            imageReceiver.d0(io5Var2, "86_86", i6, null, y57Var, 1);
        } else {
            imageReceiver.f();
        }
    }

    @Override
    public mi9 getCaptionEditText() {
        return this.G.a;
    }

    @Override
    public int getObserverTag() {
        return this.H;
    }

    @Override
    public mk0 getRow() {
        return this.a;
    }

    public final TLRPC.Document h() {
        t17 t17Var;
        mk0 mk0Var = this.a;
        if (mk0Var != null && (t17Var = mk0Var.g) != null) {
            return t17Var.h;
        }
        return null;
    }

    @Override
    public final void i(long j, long j2) {
        float min;
        if (j2 <= 0) {
            min = 0.0f;
        } else {
            min = Math.min(1.0f, ((float) j) / ((float) j2));
        }
        this.E.o(true, min);
    }

    public final boolean j() {
        t17 t17Var;
        mk0 mk0Var = this.a;
        if (mk0Var != null && (t17Var = mk0Var.g) != null && t17Var.a()) {
            return true;
        }
        return false;
    }

    @Override
    public final void k(ArrayList arrayList) {
        this.G.e(arrayList);
    }

    public final void m() {
        int i;
        float f;
        int i2;
        int i3;
        t17 t17Var;
        TLRPC.Document h = h();
        if (h == null) {
            return;
        }
        if (this.M) {
            i = this.L;
            f = 97.0f;
        } else {
            i = this.K;
            f = 54.0f;
        }
        int M = gl.M(f) + i;
        int M2 = gl.M(40.0f);
        if (getMeasuredWidth() > 0) {
            i2 = getMeasuredWidth();
        } else {
            i2 = gl.q.x;
        }
        int M3 = (i2 - M) - gl.M(16.0f);
        if (this.N) {
            i3 = this.c;
        } else {
            i3 = 0;
        }
        int max = Math.max(M2, M3 - i3);
        TextPaint textPaint = this.x;
        textPaint.setTextSize(gl.M(15.0f));
        textPaint.setTypeface(gl.o());
        TextPaint textPaint2 = this.y;
        textPaint2.setTextSize(gl.M(13.0f));
        String C = tc4.C(h);
        if (TextUtils.isEmpty(C) && (t17Var = this.a.g) != null && !TextUtils.isEmpty(t17Var.e)) {
            C = new File(this.a.g.e).getName();
        }
        if (C == null) {
            C = "";
        }
        CharSequence ellipsize = TextUtils.ellipsize(C, textPaint, max, TextUtils.TruncateAt.END);
        Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
        this.R = new StaticLayout(ellipsize, textPaint, max, alignment, 1.0f, 0.0f, false);
        long j = h.size;
        if (j <= 0) {
            t17 t17Var2 = this.a.g;
            if (t17Var2 != null && !TextUtils.isEmpty(t17Var2.e)) {
                j = new File(this.a.g.e).length();
            } else {
                j = 0;
            }
        }
        this.S = new StaticLayout(gl.j0(j, false, false), textPaint2, max, alignment, 1.0f, 0.0f, false);
    }

    public final void n(boolean r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gi9.n(boolean):void");
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.O = true;
        this.E.m(this);
        this.F.I();
        n(false);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.O = false;
        this.F.K();
        vq3.q(this.n).v(this);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        int i;
        float f;
        int height;
        qob textSelectionHelper;
        int i2;
        float f2;
        if (h() != null) {
            boolean z = this.M;
            kqb kqbVar = this.r;
            if (z && !this.F.h(canvas, null)) {
                int v0 = pqb.v0(pqb.xe, kqbVar);
                Paint paint = this.w;
                paint.setColor(v0);
                canvas.drawRoundRect(this.L, gl.M(10.0f), gl.M(86.0f) + this.L, gl.M(96.0f), gl.M(6.0f), gl.M(6.0f), paint);
            }
            this.E.draw(canvas);
            if (this.M) {
                i = this.L;
                f = 97.0f;
            } else {
                i = this.K;
                f = 54.0f;
            }
            int M = gl.M(f) + i;
            this.x.setColor(pqb.v0(pqb.ue, kqbVar));
            int M2 = gl.M(12.0f);
            if (this.R != null) {
                canvas.save();
                canvas.translate(M, M2);
                this.R.draw(canvas);
                canvas.restore();
            }
            this.y.setColor(pqb.v0(pqb.ee, kqbVar));
            StaticLayout staticLayout = this.R;
            int i3 = 0;
            if (staticLayout == null) {
                height = 0;
            } else {
                height = staticLayout.getHeight();
            }
            int M3 = gl.M(2.0f) + M2 + height;
            if (this.S != null) {
                canvas.save();
                canvas.translate(M, M3);
                this.S.draw(canvas);
                canvas.restore();
            }
            if (this.T != null && (getParent() instanceof RecyclerView) && (textSelectionHelper = this.T.a.getTextSelectionHelper()) != null && textSelectionHelper.w()) {
                ((RecyclerView) getParent()).getClass();
                int S = RecyclerView.S(this);
                if (S > textSelectionHelper.p0 && S <= textSelectionHelper.s0) {
                    if (this.N) {
                        i2 = 0;
                    } else {
                        i2 = this.c;
                    }
                    float M4 = gl.M(8.0f) + i2;
                    float M5 = gl.M(2.0f);
                    int width = getWidth();
                    if (this.N) {
                        i3 = this.c;
                    }
                    float M6 = (width - i3) - gl.M(8.0f);
                    if (this.M) {
                        f2 = 104.0f;
                    } else {
                        f2 = 64.0f;
                    }
                    canvas.drawRoundRect(M4, M5, M6, gl.M(f2), gl.M(8.0f), gl.M(8.0f), this.s);
                }
            }
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        float f;
        boolean z2 = this.N;
        int i5 = this.c;
        int i6 = 0;
        if (!z2) {
            i6 = i5;
            i5 = 0;
        }
        int i7 = i3 - i;
        if (this.M) {
            f = 106.0f;
        } else {
            f = 66.0f;
        }
        this.G.g(i6, i5, i7, gl.M(f));
        m();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        float f;
        int size = View.MeasureSpec.getSize(i);
        boolean z = this.N;
        int i3 = this.c;
        int i4 = 0;
        if (!z) {
            i4 = i3;
            i3 = 0;
        }
        int h = this.G.h(i4, i3, size);
        if (this.M) {
            f = 106.0f;
        } else {
            f = 66.0f;
        }
        setMeasuredDimension(size, gl.M(f) + h);
    }

    @Override
    public final boolean onTouchEvent(android.view.MotionEvent r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gi9.onTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override
    public final void updateColors() {
        this.s.setColor(pqb.v0(pqb.lg, this.r));
        sh9 sh9Var = this.G;
        if (sh9Var != null) {
            sh9Var.a();
        }
    }

    @Override
    public final void l(long j, long j2) {
    }
}
