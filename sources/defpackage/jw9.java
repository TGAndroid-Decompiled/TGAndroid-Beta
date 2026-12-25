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
public final class jw9 extends lv9 implements w6c, e5c, wv9, ex3 {
    public final RadialProgress2 H;
    public final ImageReceiver I;
    public final vv9 J;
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
    public vy9 W;
    public qh7 a0;
    public TLRPC.Document b0;
    public int c0;
    public boolean d0;
    public int e0;
    public final int n;
    public final z6c r;
    public final Paint s;
    public final Paint w;
    public final TextPaint x;
    public final TextPaint y;

    public jw9(int i, z6c z6cVar, Context context) {
        super(context);
        this.s = new Paint(1);
        this.w = new Paint(1);
        this.x = new TextPaint(1);
        this.y = new TextPaint(1);
        int M = cn.M(10.0f);
        this.L = M;
        int M2 = cn.M(44.0f);
        this.M = M2;
        this.N = cn.M(16.0f);
        this.O = cn.M(16.0f);
        this.c0 = -1;
        this.e0 = f8c.b;
        this.n = i;
        this.r = z6cVar;
        setWillNotDraw(false);
        setMinimumHeight(cn.M(66.0f));
        this.K = gx3.q(i).k();
        RadialProgress2 radialProgress2 = new RadialProgress2(this, z6cVar);
        this.H = radialProgress2;
        radialProgress2.setCircleRadius(cn.M(24.0f));
        int i2 = this.N;
        radialProgress2.o(i2, M, i2 + M2, M2 + M);
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.I = imageReceiver;
        imageReceiver.C1 = true;
        imageReceiver.p0(cn.M(6.0f));
        vv9 vv9Var = new vv9(context, z6cVar, new r29(this, (byte) 7));
        this.J = vv9Var;
        addView(vv9Var.a, eff.e(-2, -2, 51));
        updateColors();
    }

    @Override
    public final void G(boolean z) {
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
        hashSet.add(Integer.valueOf(d7c.fg));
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
        int i3 = f8c.b;
        if (i2 != i3) {
            this.e0 = i3;
            try {
                RadialProgress2 radialProgress2 = this.H;
                z6c z6cVar = this.r;
                if (radialProgress2 != null && (i = this.c0) >= 0) {
                    radialProgress2.d = d7c.u0(i, z6cVar);
                }
                if (this.d0 && (getBackground() instanceof hx9)) {
                    ((hx9) getBackground()).a(d7c.u0(d7c.X5, z6cVar));
                }
            } catch (Exception e) {
                rk4.g(e, true);
            }
        }
        super.draw(canvas);
    }

    @Override
    public final void e(int i) {
        int i2;
        int M = cn.M(16.0f);
        if (this.Q) {
            i = 0;
        }
        int i3 = M + i;
        this.O = i3;
        if (this.P) {
            i3 += cn.M(21.0f);
        }
        this.N = i3;
        if (this.P) {
            i2 = cn.M(31.0f);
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
    public pw9 getCaptionEditText() {
        return this.J.a;
    }

    @Override
    public int getObserverTag() {
        return this.K;
    }

    @Override
    public mn0 getRow() {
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
        qh7 qh7Var;
        String str3;
        ld7 ld7Var;
        mn0 mn0Var = this.a;
        tz5 tz5Var = null;
        if (mn0Var != null && (ld7Var = mn0Var.g) != null) {
            str = ld7Var.e;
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
        boolean i3 = qh7.i3(document);
        if (!z && !i3) {
            z2 = false;
        } else {
            z2 = true;
        }
        this.P = z2;
        int M = cn.M(16.0f);
        if (this.Q) {
            i = 0;
        } else {
            i = this.c;
        }
        int i4 = M + i;
        this.O = i4;
        if (this.P) {
            i4 += cn.M(21.0f);
        }
        this.N = i4;
        if (this.P) {
            i2 = cn.M(31.0f);
        } else {
            i2 = this.L;
        }
        int i5 = this.N;
        int i6 = this.M;
        this.H.o(i5, i2, i5 + i6, i6 + i2);
        ImageReceiver imageReceiver = this.I;
        if (z) {
            imageReceiver.h0(this.O, cn.M(10.0f), cn.M(86.0f), cn.M(86.0f));
            imageReceiver.c0(tz5.g(str), "86_86", null, null, document, 1);
        } else if (i3) {
            TLRPC.PhotoSize y = mk4.y(document.thumbs, 320, false, null, true);
            vy9 vy9Var = this.W;
            if (vy9Var == null) {
                qh7Var = null;
            } else {
                qh7Var = vy9Var.a.t3;
            }
            imageReceiver.h0(this.O, cn.M(10.0f), cn.M(86.0f), cn.M(86.0f));
            if (y != null) {
                tz5Var = tz5.c(y, document);
            }
            tz5 tz5Var2 = tz5Var;
            BitmapDrawable i7 = sz5.i(document.thumbs);
            if (qh7Var == null) {
                qh7Var = this.a0;
            }
            imageReceiver.c0(tz5Var2, "86_86", i7, null, qh7Var, 1);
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
        ld7 ld7Var;
        mn0 mn0Var = this.a;
        if (mn0Var != null && (ld7Var = mn0Var.g) != null) {
            return ld7Var.h;
        }
        return null;
    }

    public final boolean k() {
        ld7 ld7Var;
        mn0 mn0Var = this.a;
        if (mn0Var != null && (ld7Var = mn0Var.g) != null && ld7Var.a()) {
            return true;
        }
        return false;
    }

    public final void l() {
        int i;
        float f;
        int i2;
        int i3;
        ld7 ld7Var;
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
        int M = cn.M(f) + i;
        int M2 = cn.M(40.0f);
        if (getMeasuredWidth() > 0) {
            i2 = getMeasuredWidth();
        } else {
            i2 = cn.q.x;
        }
        int M3 = (i2 - M) - cn.M(16.0f);
        if (this.Q) {
            i3 = this.c;
        } else {
            i3 = 0;
        }
        int max = Math.max(M2, M3 - i3);
        TextPaint textPaint = this.x;
        textPaint.setTextSize(cn.M(15.0f));
        textPaint.setTypeface(cn.o());
        TextPaint textPaint2 = this.y;
        textPaint2.setTextSize(cn.M(13.0f));
        String D = mk4.D(j);
        if (TextUtils.isEmpty(D) && (ld7Var = this.a.g) != null && !TextUtils.isEmpty(ld7Var.e)) {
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
            ld7 ld7Var2 = this.a.g;
            if (ld7Var2 != null && !TextUtils.isEmpty(ld7Var2.e)) {
                j2 = new File(this.a.g.e).length();
            } else {
                j2 = 0;
            }
        }
        this.V = new StaticLayout(cn.j0(j2, false, false), textPaint2, max, alignment, 1.0f, 0.0f, false);
    }

    public final void m(boolean r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jw9.m(boolean):void");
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
        gx3.q(this.n).v(this);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        int i;
        float f;
        int height;
        f5c textSelectionHelper;
        int i2;
        float f2;
        if (j() != null) {
            boolean z = this.P;
            z6c z6cVar = this.r;
            if (z && !this.I.g(canvas)) {
                int u0 = d7c.u0(d7c.re, z6cVar);
                Paint paint = this.w;
                paint.setColor(u0);
                canvas.drawRoundRect(this.O, cn.M(10.0f), cn.M(86.0f) + this.O, cn.M(96.0f), cn.M(6.0f), cn.M(6.0f), paint);
            }
            this.H.draw(canvas);
            if (this.P) {
                i = this.O;
                f = 97.0f;
            } else {
                i = this.N;
                f = 54.0f;
            }
            int M = cn.M(f) + i;
            this.x.setColor(d7c.u0(d7c.oe, z6cVar));
            int M2 = cn.M(12.0f);
            if (this.U != null) {
                canvas.save();
                canvas.translate(M, M2);
                this.U.draw(canvas);
                canvas.restore();
            }
            this.y.setColor(d7c.u0(d7c.Yd, z6cVar));
            StaticLayout staticLayout = this.U;
            int i3 = 0;
            if (staticLayout == null) {
                height = 0;
            } else {
                height = staticLayout.getHeight();
            }
            int M3 = cn.M(2.0f) + M2 + height;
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
                    float M4 = cn.M(8.0f) + i2;
                    float M5 = cn.M(2.0f);
                    int width = getWidth();
                    if (this.Q) {
                        i3 = this.c;
                    }
                    float M6 = (width - i3) - cn.M(8.0f);
                    if (this.P) {
                        f2 = 104.0f;
                    } else {
                        f2 = 64.0f;
                    }
                    canvas.drawRoundRect(M4, M5, M6, cn.M(f2), cn.M(8.0f), cn.M(8.0f), this.s);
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
        this.J.g(i6, i5, i7, cn.M(f));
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
        setMeasuredDimension(size, cn.M(f) + h);
    }

    @Override
    public final boolean onTouchEvent(android.view.MotionEvent r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jw9.onTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override
    public final void updateColors() {
        this.s.setColor(d7c.u0(d7c.fg, this.r));
        vv9 vv9Var = this.J;
        if (vv9Var != null) {
            vv9Var.a();
        }
    }

    @Override
    public final void n(long j, long j2) {
    }
}
