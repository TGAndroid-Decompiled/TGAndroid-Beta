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
public final class jx9 extends mw9 implements e8c, l6c, ww9, gx3 {
    public final RadialProgress2 H;
    public final ImageReceiver I;
    public final vw9 J;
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
    public wz9 W;
    public fi7 a0;
    public TLRPC.Document b0;
    public int c0;
    public boolean d0;
    public int e0;
    public final int n;
    public final h8c r;
    public final Paint s;
    public final Paint w;
    public final TextPaint x;
    public final TextPaint y;

    public jx9(int i, h8c h8cVar, Context context) {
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
        this.e0 = n9c.b;
        this.n = i;
        this.r = h8cVar;
        setWillNotDraw(false);
        setMinimumHeight(cn.M(66.0f));
        this.K = ix3.q(i).k();
        RadialProgress2 radialProgress2 = new RadialProgress2(this, h8cVar);
        this.H = radialProgress2;
        radialProgress2.setCircleRadius(cn.M(24.0f));
        int i2 = this.N;
        radialProgress2.o(i2, M, i2 + M2, M2 + M);
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.I = imageReceiver;
        imageReceiver.C1 = true;
        imageReceiver.p0(cn.M(6.0f));
        vw9 vw9Var = new vw9(context, h8cVar, new r39(this, (byte) 7));
        this.J = vw9Var;
        addView(vw9Var.a, mgf.e(-2, -2, 51));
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
        hashSet.add(Integer.valueOf(l8c.fg));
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
        int i3 = n9c.b;
        if (i2 != i3) {
            this.e0 = i3;
            try {
                RadialProgress2 radialProgress2 = this.H;
                h8c h8cVar = this.r;
                if (radialProgress2 != null && (i = this.c0) >= 0) {
                    radialProgress2.d = l8c.u0(i, h8cVar);
                }
                if (this.d0 && (getBackground() instanceof iy9)) {
                    ((iy9) getBackground()).a(l8c.u0(l8c.X5, h8cVar));
                }
            } catch (Exception e) {
                tk4.g(e, true);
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
    public px9 getCaptionEditText() {
        return this.J.a;
    }

    @Override
    public int getObserverTag() {
        return this.K;
    }

    @Override
    public nn0 getRow() {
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
        fi7 fi7Var;
        String str3;
        ae7 ae7Var;
        nn0 nn0Var = this.a;
        xz5 xz5Var = null;
        if (nn0Var != null && (ae7Var = nn0Var.g) != null) {
            str = ae7Var.e;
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
        boolean i3 = fi7.i3(document);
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
            imageReceiver.c0(xz5.g(str), "86_86", null, null, document, 1);
        } else if (i3) {
            TLRPC.PhotoSize y = ok4.y(document.thumbs, 320, false, null, true);
            wz9 wz9Var = this.W;
            if (wz9Var == null) {
                fi7Var = null;
            } else {
                fi7Var = wz9Var.a.t3;
            }
            imageReceiver.h0(this.O, cn.M(10.0f), cn.M(86.0f), cn.M(86.0f));
            if (y != null) {
                xz5Var = xz5.c(y, document);
            }
            xz5 xz5Var2 = xz5Var;
            BitmapDrawable i7 = wz5.i(document.thumbs);
            if (fi7Var == null) {
                fi7Var = this.a0;
            }
            imageReceiver.c0(xz5Var2, "86_86", i7, null, fi7Var, 1);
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
        ae7 ae7Var;
        nn0 nn0Var = this.a;
        if (nn0Var != null && (ae7Var = nn0Var.g) != null) {
            return ae7Var.h;
        }
        return null;
    }

    public final boolean k() {
        ae7 ae7Var;
        nn0 nn0Var = this.a;
        if (nn0Var != null && (ae7Var = nn0Var.g) != null && ae7Var.a()) {
            return true;
        }
        return false;
    }

    public final void l() {
        int i;
        float f;
        int i2;
        int i3;
        ae7 ae7Var;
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
        String D = ok4.D(j);
        if (TextUtils.isEmpty(D) && (ae7Var = this.a.g) != null && !TextUtils.isEmpty(ae7Var.e)) {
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
            ae7 ae7Var2 = this.a.g;
            if (ae7Var2 != null && !TextUtils.isEmpty(ae7Var2.e)) {
                j2 = new File(this.a.g.e).length();
            } else {
                j2 = 0;
            }
        }
        this.V = new StaticLayout(cn.j0(j2, false, false), textPaint2, max, alignment, 1.0f, 0.0f, false);
    }

    public final void m(boolean r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jx9.m(boolean):void");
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
        ix3.q(this.n).v(this);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        int i;
        float f;
        int height;
        m6c textSelectionHelper;
        int i2;
        float f2;
        if (j() != null) {
            boolean z = this.P;
            h8c h8cVar = this.r;
            if (z && !this.I.g(canvas)) {
                int u0 = l8c.u0(l8c.re, h8cVar);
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
            this.x.setColor(l8c.u0(l8c.oe, h8cVar));
            int M2 = cn.M(12.0f);
            if (this.U != null) {
                canvas.save();
                canvas.translate(M, M2);
                this.U.draw(canvas);
                canvas.restore();
            }
            this.y.setColor(l8c.u0(l8c.Yd, h8cVar));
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jx9.onTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override
    public final void updateColors() {
        this.s.setColor(l8c.u0(l8c.fg, this.r));
        vw9 vw9Var = this.J;
        if (vw9Var != null) {
            vw9Var.a();
        }
    }

    @Override
    public final void n(long j, long j2) {
    }
}
