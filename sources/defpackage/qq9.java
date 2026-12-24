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
public final class qq9 extends sp9 implements h0c, pyb, cq9, mt3 {
    public final RadialProgress2 E;
    public final ImageReceiver F;
    public final bq9 G;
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
    public ct9 T;
    public fc7 U;
    public TLRPC.Document V;
    public int W;
    public boolean a0;
    public int b0;
    public final int n;
    public final k0c r;
    public final Paint s;
    public final Paint w;
    public final TextPaint x;
    public final TextPaint y;

    public qq9(int i, k0c k0cVar, Context context) {
        super(context);
        this.s = new Paint(1);
        this.w = new Paint(1);
        this.x = new TextPaint(1);
        this.y = new TextPaint(1);
        int M = bm.M(10.0f);
        this.I = M;
        int M2 = bm.M(44.0f);
        this.J = M2;
        this.K = bm.M(16.0f);
        this.L = bm.M(16.0f);
        this.W = -1;
        this.b0 = r1c.b;
        this.n = i;
        this.r = k0cVar;
        setWillNotDraw(false);
        setMinimumHeight(bm.M(66.0f));
        this.H = ot3.q(i).k();
        RadialProgress2 radialProgress2 = new RadialProgress2(this, k0cVar);
        this.E = radialProgress2;
        radialProgress2.setCircleRadius(bm.M(24.0f));
        int i2 = this.K;
        radialProgress2.o(i2, M, i2 + M2, M2 + M);
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.F = imageReceiver;
        imageReceiver.z1 = true;
        imageReceiver.o0(bm.M(6.0f));
        bq9 bq9Var = new bq9(context, k0cVar, new oq9(this, (byte) 0));
        this.G = bq9Var;
        addView(bq9Var.a, o6f.e(-2, -2, 51));
        updateColors();
    }

    @Override
    public final void C(boolean z) {
        n(true);
    }

    @Override
    public final void N(String str) {
        this.E.n(true, 1.0f);
        n(true);
    }

    @Override
    public final boolean a(int i, int i2) {
        return this.G.f(i, i2);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(p0c.fg));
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
        int i3 = r1c.b;
        if (i2 != i3) {
            this.b0 = i3;
            try {
                RadialProgress2 radialProgress2 = this.E;
                k0c k0cVar = this.r;
                if (radialProgress2 != null && (i = this.W) >= 0) {
                    radialProgress2.d = p0c.u0(i, k0cVar);
                }
                if (this.a0 && (getBackground() instanceof pr9)) {
                    ((pr9) getBackground()).a(p0c.u0(p0c.X5, k0cVar));
                }
            } catch (Exception e) {
                zf4.g(e, true);
            }
        }
        super.draw(canvas);
    }

    @Override
    public final void e(int i) {
        int i2;
        int M = bm.M(16.0f);
        if (this.N) {
            i = 0;
        }
        int i3 = M + i;
        this.L = i3;
        if (this.M) {
            i3 += bm.M(21.0f);
        }
        this.K = i3;
        if (this.M) {
            i2 = bm.M(31.0f);
        } else {
            i2 = this.I;
        }
        int i4 = this.K;
        int i5 = this.J;
        this.E.o(i4, i2, i4 + i5, i5 + i2);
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
        fc7 fc7Var;
        String str3;
        a87 a87Var;
        vl0 vl0Var = this.a;
        gu5 gu5Var = null;
        if (vl0Var != null && (a87Var = vl0Var.g) != null) {
            str = a87Var.e;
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
        boolean g3 = fc7.g3(document);
        if (!z && !g3) {
            z2 = false;
        } else {
            z2 = true;
        }
        this.M = z2;
        int M = bm.M(16.0f);
        if (this.N) {
            i = 0;
        } else {
            i = this.c;
        }
        int i3 = M + i;
        this.L = i3;
        if (this.M) {
            i3 += bm.M(21.0f);
        }
        this.K = i3;
        if (this.M) {
            i2 = bm.M(31.0f);
        } else {
            i2 = this.I;
        }
        int i4 = this.K;
        int i5 = this.J;
        this.E.o(i4, i2, i4 + i5, i5 + i2);
        ImageReceiver imageReceiver = this.F;
        if (z) {
            imageReceiver.g0(this.L, bm.M(10.0f), bm.M(86.0f), bm.M(86.0f));
            imageReceiver.b0(gu5.g(str), "86_86", null, null, document, 1);
        } else if (g3) {
            TLRPC.PhotoSize y = uf4.y(document.thumbs, 320, false, null, true);
            ct9 ct9Var = this.T;
            if (ct9Var == null) {
                fc7Var = null;
            } else {
                fc7Var = ct9Var.a.q3;
            }
            imageReceiver.g0(this.L, bm.M(10.0f), bm.M(86.0f), bm.M(86.0f));
            if (y != null) {
                gu5Var = gu5.c(y, document);
            }
            gu5 gu5Var2 = gu5Var;
            BitmapDrawable i6 = fu5.i(document.thumbs);
            if (fc7Var == null) {
                fc7Var = this.U;
            }
            imageReceiver.b0(gu5Var2, "86_86", i6, null, fc7Var, 1);
        } else {
            imageReceiver.f();
        }
    }

    @Override
    public wq9 getCaptionEditText() {
        return this.G.a;
    }

    @Override
    public int getObserverTag() {
        return this.H;
    }

    @Override
    public vl0 getRow() {
        return this.a;
    }

    @Override
    public final void h(long j, long j2) {
        float min;
        if (j2 <= 0) {
            min = 0.0f;
        } else {
            min = Math.min(1.0f, ((float) j) / ((float) j2));
        }
        this.E.n(true, min);
    }

    public final TLRPC.Document i() {
        a87 a87Var;
        vl0 vl0Var = this.a;
        if (vl0Var != null && (a87Var = vl0Var.g) != null) {
            return a87Var.h;
        }
        return null;
    }

    @Override
    public final void j(ArrayList arrayList) {
        this.G.e(arrayList);
    }

    public final boolean k() {
        a87 a87Var;
        vl0 vl0Var = this.a;
        if (vl0Var != null && (a87Var = vl0Var.g) != null && a87Var.a()) {
            return true;
        }
        return false;
    }

    public final void l() {
        int i;
        float f;
        int i2;
        int i3;
        a87 a87Var;
        TLRPC.Document i4 = i();
        if (i4 == null) {
            return;
        }
        if (this.M) {
            i = this.L;
            f = 97.0f;
        } else {
            i = this.K;
            f = 54.0f;
        }
        int M = bm.M(f) + i;
        int M2 = bm.M(40.0f);
        if (getMeasuredWidth() > 0) {
            i2 = getMeasuredWidth();
        } else {
            i2 = bm.q.x;
        }
        int M3 = (i2 - M) - bm.M(16.0f);
        if (this.N) {
            i3 = this.c;
        } else {
            i3 = 0;
        }
        int max = Math.max(M2, M3 - i3);
        TextPaint textPaint = this.x;
        textPaint.setTextSize(bm.M(15.0f));
        textPaint.setTypeface(bm.o());
        TextPaint textPaint2 = this.y;
        textPaint2.setTextSize(bm.M(13.0f));
        String D = uf4.D(i4);
        if (TextUtils.isEmpty(D) && (a87Var = this.a.g) != null && !TextUtils.isEmpty(a87Var.e)) {
            D = new File(this.a.g.e).getName();
        }
        if (D == null) {
            D = "";
        }
        CharSequence ellipsize = TextUtils.ellipsize(D, textPaint, max, TextUtils.TruncateAt.END);
        Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
        this.R = new StaticLayout(ellipsize, textPaint, max, alignment, 1.0f, 0.0f, false);
        long j = i4.size;
        if (j <= 0) {
            a87 a87Var2 = this.a.g;
            if (a87Var2 != null && !TextUtils.isEmpty(a87Var2.e)) {
                j = new File(this.a.g.e).length();
            } else {
                j = 0;
            }
        }
        this.S = new StaticLayout(bm.j0(j, false, false), textPaint2, max, alignment, 1.0f, 0.0f, false);
    }

    public final void n(boolean r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qq9.n(boolean):void");
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.O = true;
        this.E.l(this);
        this.F.H();
        n(false);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.O = false;
        this.F.J();
        ot3.q(this.n).v(this);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        int i;
        float f;
        int height;
        qyb textSelectionHelper;
        int i2;
        float f2;
        if (i() != null) {
            boolean z = this.M;
            k0c k0cVar = this.r;
            if (z && !this.F.g(canvas)) {
                int u0 = p0c.u0(p0c.re, k0cVar);
                Paint paint = this.w;
                paint.setColor(u0);
                canvas.drawRoundRect(this.L, bm.M(10.0f), bm.M(86.0f) + this.L, bm.M(96.0f), bm.M(6.0f), bm.M(6.0f), paint);
            }
            this.E.draw(canvas);
            if (this.M) {
                i = this.L;
                f = 97.0f;
            } else {
                i = this.K;
                f = 54.0f;
            }
            int M = bm.M(f) + i;
            this.x.setColor(p0c.u0(p0c.oe, k0cVar));
            int M2 = bm.M(12.0f);
            if (this.R != null) {
                canvas.save();
                canvas.translate(M, M2);
                this.R.draw(canvas);
                canvas.restore();
            }
            this.y.setColor(p0c.u0(p0c.Yd, k0cVar));
            StaticLayout staticLayout = this.R;
            int i3 = 0;
            if (staticLayout == null) {
                height = 0;
            } else {
                height = staticLayout.getHeight();
            }
            int M3 = bm.M(2.0f) + M2 + height;
            if (this.S != null) {
                canvas.save();
                canvas.translate(M, M3);
                this.S.draw(canvas);
                canvas.restore();
            }
            if (this.T != null && (getParent() instanceof RecyclerView) && (textSelectionHelper = this.T.a.getTextSelectionHelper()) != null && textSelectionHelper.w()) {
                ((RecyclerView) getParent()).getClass();
                int U = RecyclerView.U(this);
                if (U > textSelectionHelper.p0 && U <= textSelectionHelper.s0) {
                    if (this.N) {
                        i2 = 0;
                    } else {
                        i2 = this.c;
                    }
                    float M4 = bm.M(8.0f) + i2;
                    float M5 = bm.M(2.0f);
                    int width = getWidth();
                    if (this.N) {
                        i3 = this.c;
                    }
                    float M6 = (width - i3) - bm.M(8.0f);
                    if (this.M) {
                        f2 = 104.0f;
                    } else {
                        f2 = 64.0f;
                    }
                    canvas.drawRoundRect(M4, M5, M6, bm.M(f2), bm.M(8.0f), bm.M(8.0f), this.s);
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
        this.G.g(i6, i5, i7, bm.M(f));
        l();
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
        setMeasuredDimension(size, bm.M(f) + h);
    }

    @Override
    public final boolean onTouchEvent(android.view.MotionEvent r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qq9.onTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override
    public final void updateColors() {
        this.s.setColor(p0c.u0(p0c.fg, this.r));
        bq9 bq9Var = this.G;
        if (bq9Var != null) {
            bq9Var.a();
        }
    }

    @Override
    public final void m(long j, long j2) {
    }
}
