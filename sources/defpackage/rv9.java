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
public final class rv9 extends uu9 implements c6c, j4c, ev9, zv3 {
    public final RadialProgress2 H;
    public final ImageReceiver I;
    public final dv9 J;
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
    public fy9 W;
    public ug7 a0;
    public TLRPC.Document b0;
    public int c0;
    public boolean d0;
    public int e0;
    public final int n;
    public final f6c r;
    public final Paint s;
    public final Paint w;
    public final TextPaint x;
    public final TextPaint y;

    public rv9(int i, f6c f6cVar, Context context) {
        super(context);
        this.s = new Paint(1);
        this.w = new Paint(1);
        this.x = new TextPaint(1);
        this.y = new TextPaint(1);
        int M = cm.M(10.0f);
        this.L = M;
        int M2 = cm.M(44.0f);
        this.M = M2;
        this.N = cm.M(16.0f);
        this.O = cm.M(16.0f);
        this.c0 = -1;
        this.e0 = m7c.b;
        this.n = i;
        this.r = f6cVar;
        setWillNotDraw(false);
        setMinimumHeight(cm.M(66.0f));
        this.K = bw3.q(i).k();
        RadialProgress2 radialProgress2 = new RadialProgress2(this, f6cVar);
        this.H = radialProgress2;
        radialProgress2.setCircleRadius(cm.M(24.0f));
        int i2 = this.N;
        radialProgress2.o(i2, M, i2 + M2, M2 + M);
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.I = imageReceiver;
        imageReceiver.C1 = true;
        imageReceiver.p0(cm.M(6.0f));
        dv9 dv9Var = new dv9(context, f6cVar, new d99(this, (byte) 5));
        this.J = dv9Var;
        addView(dv9Var.a, zdf.e(-2, -2, 51));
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
        hashSet.add(Integer.valueOf(j6c.fg));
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
        int i3 = m7c.b;
        if (i2 != i3) {
            this.e0 = i3;
            try {
                RadialProgress2 radialProgress2 = this.H;
                f6c f6cVar = this.r;
                if (radialProgress2 != null && (i = this.c0) >= 0) {
                    radialProgress2.d = j6c.u0(i, f6cVar);
                }
                if (this.d0 && (getBackground() instanceof qw9)) {
                    ((qw9) getBackground()).a(j6c.u0(j6c.X5, f6cVar));
                }
            } catch (Exception e) {
                pj4.g(e, true);
            }
        }
        super.draw(canvas);
    }

    @Override
    public final void e(int i) {
        int i2;
        int M = cm.M(16.0f);
        if (this.Q) {
            i = 0;
        }
        int i3 = M + i;
        this.O = i3;
        if (this.P) {
            i3 += cm.M(21.0f);
        }
        this.N = i3;
        if (this.P) {
            i2 = cm.M(31.0f);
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
        ug7 ug7Var;
        String str3;
        nc7 nc7Var;
        mm0 mm0Var = this.a;
        qy5 qy5Var = null;
        if (mm0Var != null && (nc7Var = mm0Var.g) != null) {
            str = nc7Var.e;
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
        boolean b3 = ug7.b3(document);
        if (!z && !b3) {
            z2 = false;
        } else {
            z2 = true;
        }
        this.P = z2;
        int M = cm.M(16.0f);
        if (this.Q) {
            i = 0;
        } else {
            i = this.c;
        }
        int i3 = M + i;
        this.O = i3;
        if (this.P) {
            i3 += cm.M(21.0f);
        }
        this.N = i3;
        if (this.P) {
            i2 = cm.M(31.0f);
        } else {
            i2 = this.L;
        }
        int i4 = this.N;
        int i5 = this.M;
        this.H.o(i4, i2, i4 + i5, i5 + i2);
        ImageReceiver imageReceiver = this.I;
        if (z) {
            imageReceiver.h0(this.O, cm.M(10.0f), cm.M(86.0f), cm.M(86.0f));
            imageReceiver.c0(qy5.g(str), "86_86", null, null, document, 1);
        } else if (b3) {
            TLRPC.PhotoSize x = kj4.x(document.thumbs, 320, false, null, true);
            fy9 fy9Var = this.W;
            if (fy9Var == null) {
                ug7Var = null;
            } else {
                ug7Var = fy9Var.a.u3;
            }
            imageReceiver.h0(this.O, cm.M(10.0f), cm.M(86.0f), cm.M(86.0f));
            if (x != null) {
                qy5Var = qy5.c(x, document);
            }
            qy5 qy5Var2 = qy5Var;
            BitmapDrawable i6 = py5.i(document.thumbs);
            if (ug7Var == null) {
                ug7Var = this.a0;
            }
            imageReceiver.c0(qy5Var2, "86_86", i6, null, ug7Var, 1);
        } else {
            imageReceiver.f();
        }
    }

    @Override
    public yv9 getCaptionEditText() {
        return this.J.a;
    }

    @Override
    public int getObserverTag() {
        return this.K;
    }

    @Override
    public mm0 getRow() {
        return this.a;
    }

    public final TLRPC.Document h() {
        nc7 nc7Var;
        mm0 mm0Var = this.a;
        if (mm0Var != null && (nc7Var = mm0Var.g) != null) {
            return nc7Var.h;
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
        this.H.n(true, min);
    }

    @Override
    public final void j(ArrayList arrayList) {
        this.J.e(arrayList);
    }

    public final boolean k() {
        nc7 nc7Var;
        mm0 mm0Var = this.a;
        if (mm0Var != null && (nc7Var = mm0Var.g) != null && nc7Var.a()) {
            return true;
        }
        return false;
    }

    public final void l() {
        int i;
        float f;
        int i2;
        int i3;
        nc7 nc7Var;
        TLRPC.Document h = h();
        if (h == null) {
            return;
        }
        if (this.P) {
            i = this.O;
            f = 97.0f;
        } else {
            i = this.N;
            f = 54.0f;
        }
        int M = cm.M(f) + i;
        int M2 = cm.M(40.0f);
        if (getMeasuredWidth() > 0) {
            i2 = getMeasuredWidth();
        } else {
            i2 = cm.q.x;
        }
        int M3 = (i2 - M) - cm.M(16.0f);
        if (this.Q) {
            i3 = this.c;
        } else {
            i3 = 0;
        }
        int max = Math.max(M2, M3 - i3);
        TextPaint textPaint = this.x;
        textPaint.setTextSize(cm.M(15.0f));
        textPaint.setTypeface(cm.o());
        TextPaint textPaint2 = this.y;
        textPaint2.setTextSize(cm.M(13.0f));
        String C = kj4.C(h);
        if (TextUtils.isEmpty(C) && (nc7Var = this.a.g) != null && !TextUtils.isEmpty(nc7Var.e)) {
            C = new File(this.a.g.e).getName();
        }
        if (C == null) {
            C = "";
        }
        CharSequence ellipsize = TextUtils.ellipsize(C, textPaint, max, TextUtils.TruncateAt.END);
        Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
        this.U = new StaticLayout(ellipsize, textPaint, max, alignment, 1.0f, 0.0f, false);
        long j = h.size;
        if (j <= 0) {
            nc7 nc7Var2 = this.a.g;
            if (nc7Var2 != null && !TextUtils.isEmpty(nc7Var2.e)) {
                j = new File(this.a.g.e).length();
            } else {
                j = 0;
            }
        }
        this.V = new StaticLayout(cm.j0(j, false, false), textPaint2, max, alignment, 1.0f, 0.0f, false);
    }

    public final void m(boolean r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rv9.m(boolean):void");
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
        bw3.q(this.n).v(this);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        int i;
        float f;
        int height;
        k4c textSelectionHelper;
        int i2;
        float f2;
        if (h() != null) {
            boolean z = this.P;
            f6c f6cVar = this.r;
            if (z && !this.I.g(canvas)) {
                int u0 = j6c.u0(j6c.re, f6cVar);
                Paint paint = this.w;
                paint.setColor(u0);
                canvas.drawRoundRect(this.O, cm.M(10.0f), cm.M(86.0f) + this.O, cm.M(96.0f), cm.M(6.0f), cm.M(6.0f), paint);
            }
            this.H.draw(canvas);
            if (this.P) {
                i = this.O;
                f = 97.0f;
            } else {
                i = this.N;
                f = 54.0f;
            }
            int M = cm.M(f) + i;
            this.x.setColor(j6c.u0(j6c.oe, f6cVar));
            int M2 = cm.M(12.0f);
            if (this.U != null) {
                canvas.save();
                canvas.translate(M, M2);
                this.U.draw(canvas);
                canvas.restore();
            }
            this.y.setColor(j6c.u0(j6c.Yd, f6cVar));
            StaticLayout staticLayout = this.U;
            int i3 = 0;
            if (staticLayout == null) {
                height = 0;
            } else {
                height = staticLayout.getHeight();
            }
            int M3 = cm.M(2.0f) + M2 + height;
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
                    float M4 = cm.M(8.0f) + i2;
                    float M5 = cm.M(2.0f);
                    int width = getWidth();
                    if (this.Q) {
                        i3 = this.c;
                    }
                    float M6 = (width - i3) - cm.M(8.0f);
                    if (this.P) {
                        f2 = 104.0f;
                    } else {
                        f2 = 64.0f;
                    }
                    canvas.drawRoundRect(M4, M5, M6, cm.M(f2), cm.M(8.0f), cm.M(8.0f), this.s);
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
        this.J.g(i6, i5, i7, cm.M(f));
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
        setMeasuredDimension(size, cm.M(f) + h);
    }

    @Override
    public final boolean onTouchEvent(android.view.MotionEvent r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rv9.onTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override
    public final void updateColors() {
        this.s.setColor(j6c.u0(j6c.fg, this.r));
        dv9 dv9Var = this.J;
        if (dv9Var != null) {
            dv9Var.a();
        }
    }

    @Override
    public final void n(long j, long j2) {
    }
}
