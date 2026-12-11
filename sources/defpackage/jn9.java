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
public final class jn9 extends mm9 implements bwb, kub, wm9, ss3 {
    public final RadialProgress2 E;
    public final ImageReceiver F;
    public final vm9 G;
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
    public xp9 T;
    public ca7 U;
    public TLRPC.Document V;
    public int W;
    public boolean a0;
    public int b0;
    public final int n;
    public final ewb r;
    public final Paint s;
    public final Paint w;
    public final TextPaint x;
    public final TextPaint y;

    public jn9(int i, ewb ewbVar, Context context) {
        super(context);
        this.s = new Paint(1);
        this.w = new Paint(1);
        this.x = new TextPaint(1);
        this.y = new TextPaint(1);
        int M = am.M(10.0f);
        this.I = M;
        int M2 = am.M(44.0f);
        this.J = M2;
        this.K = am.M(16.0f);
        this.L = am.M(16.0f);
        this.W = -1;
        this.b0 = hxb.b;
        this.n = i;
        this.r = ewbVar;
        setWillNotDraw(false);
        setMinimumHeight(am.M(66.0f));
        this.H = us3.q(i).k();
        RadialProgress2 radialProgress2 = new RadialProgress2(this, ewbVar);
        this.E = radialProgress2;
        radialProgress2.setCircleRadius(am.M(24.0f));
        int i2 = this.K;
        radialProgress2.p(i2, M, i2 + M2, M2 + M);
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.F = imageReceiver;
        imageReceiver.A1 = true;
        imageReceiver.q0(am.M(6.0f));
        vm9 vm9Var = new vm9(context, ewbVar, new fu8(this, (byte) 7));
        this.G = vm9Var;
        addView(vm9Var.a, b1f.e(-2, -2, 51));
        updateColors();
    }

    @Override
    public final void C(boolean z) {
        n(true);
    }

    @Override
    public final void O(String str) {
        this.E.o(true, 1.0f);
        n(true);
    }

    @Override
    public final boolean a(int i, int i2) {
        return this.G.f(i, i2);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(jwb.lg));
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
        int i3 = hxb.b;
        if (i2 != i3) {
            this.b0 = i3;
            try {
                RadialProgress2 radialProgress2 = this.E;
                ewb ewbVar = this.r;
                if (radialProgress2 != null && (i = this.W) >= 0) {
                    radialProgress2.d = jwb.w0(i, ewbVar);
                }
                if (this.a0 && (getBackground() instanceof ho9)) {
                    ((ho9) getBackground()).a(jwb.w0(jwb.d6, ewbVar));
                }
            } catch (Exception e) {
                lf4.g(e, true);
            }
        }
        super.draw(canvas);
    }

    @Override
    public final void e(int i) {
        int i2;
        int M = am.M(16.0f);
        if (this.N) {
            i = 0;
        }
        int i3 = M + i;
        this.L = i3;
        if (this.M) {
            i3 += am.M(21.0f);
        }
        this.K = i3;
        if (this.M) {
            i2 = am.M(31.0f);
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
        ca7 ca7Var;
        String str3;
        w57 w57Var;
        wl0 wl0Var = this.a;
        vs5 vs5Var = null;
        if (wl0Var != null && (w57Var = wl0Var.g) != null) {
            str = w57Var.e;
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
        boolean X2 = ca7.X2(document);
        if (!z && !X2) {
            z2 = false;
        } else {
            z2 = true;
        }
        this.M = z2;
        int M = am.M(16.0f);
        if (this.N) {
            i = 0;
        } else {
            i = this.c;
        }
        int i3 = M + i;
        this.L = i3;
        if (this.M) {
            i3 += am.M(21.0f);
        }
        this.K = i3;
        if (this.M) {
            i2 = am.M(31.0f);
        } else {
            i2 = this.I;
        }
        int i4 = this.K;
        int i5 = this.J;
        this.E.p(i4, i2, i4 + i5, i5 + i2);
        ImageReceiver imageReceiver = this.F;
        if (z) {
            imageReceiver.i0(this.L, am.M(10.0f), am.M(86.0f), am.M(86.0f));
            imageReceiver.d0(vs5.g(str), "86_86", null, null, document, 1);
        } else if (X2) {
            TLRPC.PhotoSize x = gf4.x(document.thumbs, 320, false, null, true);
            xp9 xp9Var = this.T;
            if (xp9Var == null) {
                ca7Var = null;
            } else {
                ca7Var = xp9Var.a.r3;
            }
            imageReceiver.i0(this.L, am.M(10.0f), am.M(86.0f), am.M(86.0f));
            if (x != null) {
                vs5Var = vs5.c(x, document);
            }
            vs5 vs5Var2 = vs5Var;
            BitmapDrawable i6 = us5.i(document.thumbs);
            if (ca7Var == null) {
                ca7Var = this.U;
            }
            imageReceiver.d0(vs5Var2, "86_86", i6, null, ca7Var, 1);
        } else {
            imageReceiver.f();
        }
    }

    @Override
    public pn9 getCaptionEditText() {
        return this.G.a;
    }

    @Override
    public int getObserverTag() {
        return this.H;
    }

    @Override
    public wl0 getRow() {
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
        this.E.o(true, min);
    }

    public final TLRPC.Document i() {
        w57 w57Var;
        wl0 wl0Var = this.a;
        if (wl0Var != null && (w57Var = wl0Var.g) != null) {
            return w57Var.h;
        }
        return null;
    }

    @Override
    public final void j(ArrayList arrayList) {
        this.G.e(arrayList);
    }

    public final boolean k() {
        w57 w57Var;
        wl0 wl0Var = this.a;
        if (wl0Var != null && (w57Var = wl0Var.g) != null && w57Var.a()) {
            return true;
        }
        return false;
    }

    public final void l() {
        int i;
        float f;
        int i2;
        int i3;
        w57 w57Var;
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
        int M = am.M(f) + i;
        int M2 = am.M(40.0f);
        if (getMeasuredWidth() > 0) {
            i2 = getMeasuredWidth();
        } else {
            i2 = am.q.x;
        }
        int M3 = (i2 - M) - am.M(16.0f);
        if (this.N) {
            i3 = this.c;
        } else {
            i3 = 0;
        }
        int max = Math.max(M2, M3 - i3);
        TextPaint textPaint = this.x;
        textPaint.setTextSize(am.M(15.0f));
        textPaint.setTypeface(am.o());
        TextPaint textPaint2 = this.y;
        textPaint2.setTextSize(am.M(13.0f));
        String C = gf4.C(i4);
        if (TextUtils.isEmpty(C) && (w57Var = this.a.g) != null && !TextUtils.isEmpty(w57Var.e)) {
            C = new File(this.a.g.e).getName();
        }
        if (C == null) {
            C = "";
        }
        CharSequence ellipsize = TextUtils.ellipsize(C, textPaint, max, TextUtils.TruncateAt.END);
        Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
        this.R = new StaticLayout(ellipsize, textPaint, max, alignment, 1.0f, 0.0f, false);
        long j = i4.size;
        if (j <= 0) {
            w57 w57Var2 = this.a.g;
            if (w57Var2 != null && !TextUtils.isEmpty(w57Var2.e)) {
                j = new File(this.a.g.e).length();
            } else {
                j = 0;
            }
        }
        this.S = new StaticLayout(am.j0(j, false, false), textPaint2, max, alignment, 1.0f, 0.0f, false);
    }

    public final void n(boolean r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jn9.n(boolean):void");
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
        us3.q(this.n).v(this);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        int i;
        float f;
        int height;
        lub textSelectionHelper;
        int i2;
        float f2;
        if (i() != null) {
            boolean z = this.M;
            ewb ewbVar = this.r;
            if (z && !this.F.h(canvas, null)) {
                int w0 = jwb.w0(jwb.xe, ewbVar);
                Paint paint = this.w;
                paint.setColor(w0);
                canvas.drawRoundRect(this.L, am.M(10.0f), am.M(86.0f) + this.L, am.M(96.0f), am.M(6.0f), am.M(6.0f), paint);
            }
            this.E.draw(canvas);
            if (this.M) {
                i = this.L;
                f = 97.0f;
            } else {
                i = this.K;
                f = 54.0f;
            }
            int M = am.M(f) + i;
            this.x.setColor(jwb.w0(jwb.ue, ewbVar));
            int M2 = am.M(12.0f);
            if (this.R != null) {
                canvas.save();
                canvas.translate(M, M2);
                this.R.draw(canvas);
                canvas.restore();
            }
            this.y.setColor(jwb.w0(jwb.ee, ewbVar));
            StaticLayout staticLayout = this.R;
            int i3 = 0;
            if (staticLayout == null) {
                height = 0;
            } else {
                height = staticLayout.getHeight();
            }
            int M3 = am.M(2.0f) + M2 + height;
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
                    float M4 = am.M(8.0f) + i2;
                    float M5 = am.M(2.0f);
                    int width = getWidth();
                    if (this.N) {
                        i3 = this.c;
                    }
                    float M6 = (width - i3) - am.M(8.0f);
                    if (this.M) {
                        f2 = 104.0f;
                    } else {
                        f2 = 64.0f;
                    }
                    canvas.drawRoundRect(M4, M5, M6, am.M(f2), am.M(8.0f), am.M(8.0f), this.s);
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
        this.G.g(i6, i5, i7, am.M(f));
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
        setMeasuredDimension(size, am.M(f) + h);
    }

    @Override
    public final boolean onTouchEvent(android.view.MotionEvent r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jn9.onTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override
    public final void updateColors() {
        this.s.setColor(jwb.w0(jwb.lg, this.r));
        vm9 vm9Var = this.G;
        if (vm9Var != null) {
            vm9Var.a();
        }
    }

    @Override
    public final void m(long j, long j2) {
    }
}
