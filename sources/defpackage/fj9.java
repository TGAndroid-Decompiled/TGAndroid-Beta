package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.io.File;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.RadialProgress2;
public final class fj9 extends gj9 implements tue, zse, qj9, ss7, js3 {
    public final int H;
    public int I;
    public final int J;
    public final int K;
    public boolean L;
    public int M;
    public int N;
    public int O;
    public StaticLayout P;
    public StaticLayout Q;
    public String R;
    public im9 S;
    public z77 T;
    public TLRPC.Document U;
    public byte V;
    public boolean W;
    public boolean a0;
    public final gk4 b0;
    public boolean c0;
    public final int n;
    public final wue r;
    public final Paint s;
    public final TextPaint w;
    public final RadialProgress2 x;
    public final r2a y;

    public fj9(int i, wue wueVar, Context context) {
        super(context);
        this.s = new Paint(1);
        this.w = new TextPaint(1);
        this.I = pm.M(16.0f);
        int M = pm.M(10.0f);
        this.J = M;
        int M2 = pm.M(44.0f);
        this.K = M2;
        this.n = i;
        this.r = wueVar;
        setWillNotDraw(false);
        this.H = ls3.q(i).k();
        RadialProgress2 radialProgress2 = new RadialProgress2(this, wueVar);
        this.x = radialProgress2;
        radialProgress2.setCircleRadius(pm.M(24.0f));
        int i2 = this.I;
        radialProgress2.o(i2, M, i2 + M2, M2 + M);
        r2a r2aVar = new r2a(this);
        this.y = r2aVar;
        r2aVar.h = new fx6(this, (byte) 20);
        setMinimumHeight(pm.M(66.0f));
        gk4 gk4Var = new gk4(context, wueVar, new m59(this, (byte) 4));
        this.b0 = gk4Var;
        addView((gk9) gk4Var.c, g2i.e(-2, -2, 51));
        updateColors();
    }

    private TLRPC.Document getDisplayDocument() {
        f47 f47Var;
        hm0 hm0Var = this.a;
        if (hm0Var != null && (f47Var = hm0Var.g) != null) {
            TLRPC.Document document = f47Var.h;
            if (document != null) {
                return document;
            }
            return f47Var.i;
        }
        return null;
    }

    private int getIconForCurrentState() {
        if (!l()) {
            byte b = this.V;
            if (b == 1) {
                return 1;
            }
            if (b == 2) {
                return 2;
            }
            if (b != 3) {
                return 0;
            }
        }
        return 3;
    }

    @Override
    public final void G(boolean z) {
        o(true);
    }

    @Override
    public final void S(String str) {
        this.x.n(true, 1.0f);
        o(true);
    }

    @Override
    public final boolean a(int i, int i2) {
        return this.b0.E(i, i2);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(ave.fg));
    }

    @Override
    public final void b() {
        this.b0.L();
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        z77 z77Var;
        z77 z77Var2 = this.T;
        if (z77Var2 != null && i2 == this.n) {
            if (i != ws7.j2 && i != ws7.h2 && i != ws7.i2) {
                if (i == ws7.g2 && z77Var2.j1() == ((Integer) objArr[0]).intValue() && (z77Var = MediaController.x().y0) != null) {
                    z77 z77Var3 = this.T;
                    z77Var3.b0 = z77Var.b0;
                    z77Var3.i0 = z77Var.i0;
                    z77Var3.j0 = z77Var.j0;
                    p();
                    return;
                }
                return;
            }
            o(true);
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        this.b0.n(canvas);
    }

    @Override
    public final void e(int i) {
        int M = pm.M(16.0f);
        if (this.L) {
            i = 0;
        }
        int i2 = M + i;
        this.I = i2;
        int i3 = this.K;
        int i4 = this.J;
        this.x.o(i2, i4, i2 + i3, i3 + i4);
        requestLayout();
        invalidate();
    }

    @Override
    public final void f(ArrayList arrayList) {
        this.b0.s(arrayList);
    }

    @Override
    public gk9 getCaptionEditText() {
        return (gk9) this.b0.c;
    }

    @Override
    public int getObserverTag() {
        return this.H;
    }

    @Override
    public hm0 getRow() {
        return this.a;
    }

    public final TLRPC.TL_documentAttributeAudio h() {
        TLRPC.Document displayDocument = getDisplayDocument();
        if (displayDocument == null) {
            return null;
        }
        for (int i = 0; i < displayDocument.attributes.size(); i++) {
            if (displayDocument.attributes.get(i) instanceof TLRPC.TL_documentAttributeAudio) {
                return (TLRPC.TL_documentAttributeAudio) displayDocument.attributes.get(i);
            }
        }
        return null;
    }

    @Override
    public final void i(long j, long j2) {
        float f;
        if (j2 <= 0) {
            f = 0.0f;
        } else {
            f = ((float) j) / ((float) j2);
        }
        this.x.n(true, Math.min(1.0f, f));
        if (this.V != 3) {
            o(true);
        }
    }

    public final void j(hm0 hm0Var, im9 im9Var) {
        f47 f47Var;
        this.a = hm0Var;
        this.S = im9Var;
        if (hm0Var != null && hm0Var.g == null) {
            hm0Var.g = new f47();
        }
        this.L = rf6.a0;
        c(hm0Var);
        this.b0.f();
        TLRPC.Document displayDocument = getDisplayDocument();
        if (displayDocument != this.U) {
            this.U = displayDocument;
            this.T = null;
            this.R = null;
            this.Q = null;
        }
        if (k() && this.T == null && displayDocument != null) {
            fac facVar = new fac();
            facVar.out = true;
            facVar.id = -Long.valueOf(displayDocument.id).hashCode();
            facVar.peer_id = new TLObject();
            ?? tLObject = new TLObject();
            facVar.from_id = tLObject;
            bnc bncVar = facVar.peer_id;
            int i = this.n;
            long e = zhf.h(i).e();
            bncVar.user_id = e;
            tLObject.user_id = e;
            facVar.date = (int) (System.currentTimeMillis() / 1000);
            facVar.message = "";
            mfc mfcVar = new mfc();
            facVar.media = mfcVar;
            mfcVar.flags |= 3;
            mfcVar.document = displayDocument;
            facVar.flags |= 768;
            hm0 hm0Var2 = this.a;
            if (hm0Var2 != null && (f47Var = hm0Var2.g) != null && !TextUtils.isEmpty(f47Var.e)) {
                facVar.attachPath = this.a.g.e;
            }
            this.T = new z77(i, facVar, false, true);
        }
        n();
        if (this.a0) {
            o(false);
        }
        requestLayout();
        invalidate();
    }

    public final boolean k() {
        f47 f47Var;
        hm0 hm0Var = this.a;
        if (hm0Var != null && (f47Var = hm0Var.g) != null && f47Var.b()) {
            return true;
        }
        return false;
    }

    public final boolean l() {
        f47 f47Var;
        hm0 hm0Var = this.a;
        if (hm0Var != null && (f47Var = hm0Var.g) != null && f47Var.a()) {
            return true;
        }
        return false;
    }

    public final void n() {
        int i;
        int i2;
        String str;
        String str2;
        SpannableStringBuilder spannableStringBuilder;
        int M = pm.M(50.0f) + this.I;
        int i3 = this.K;
        this.M = M + i3;
        if (getMeasuredWidth() > 0) {
            i = getMeasuredWidth();
        } else {
            i = pm.q.x;
        }
        if (this.L) {
            i2 = this.c;
        } else {
            i2 = 0;
        }
        this.O = Math.max(0, ((i - this.M) - pm.M(16.0f)) - i2);
        z77 z77Var = this.T;
        if (z77Var != null) {
            str = z77Var.B1(false);
        } else if (h() != null) {
            str = h().performer;
        } else {
            str = null;
        }
        z77 z77Var2 = this.T;
        if (z77Var2 != null) {
            str2 = z77Var2.D1(false);
        } else if (h() != null) {
            str2 = h().title;
        } else {
            str2 = null;
        }
        boolean isEmpty = TextUtils.isEmpty(str2);
        int i4 = this.J;
        if (isEmpty && TextUtils.isEmpty(str)) {
            this.P = null;
            this.N = ((i3 - pm.M(30.0f)) / 2) + i4;
        } else {
            if (!TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str)) {
                spannableStringBuilder = new SpannableStringBuilder(of4.s(str, " - ", str2));
            } else if (!TextUtils.isEmpty(str2)) {
                spannableStringBuilder = new SpannableStringBuilder(str2);
            } else {
                spannableStringBuilder = new SpannableStringBuilder(str);
            }
            if (!TextUtils.isEmpty(str)) {
                spannableStringBuilder.setSpan(new xef(pm.o()), 0, str.length(), 18);
            }
            TextPaint textPaint = this.w;
            textPaint.setTextSize(pm.M(16.0f));
            this.P = new StaticLayout(TextUtils.ellipsize(spannableStringBuilder, textPaint, this.O, TextUtils.TruncateAt.END), textPaint, pm.M(50.0f) + this.O, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
            this.N = pm.M(11.0f) + ((i3 - pm.M(30.0f)) / 2) + i4;
        }
        this.y.h(this.O, pm.M(30.0f));
    }

    public final void o(boolean z) {
        TLRPC.Document document;
        boolean z2;
        File M;
        boolean z3;
        f47 f47Var;
        int i = ave.Te;
        int i2 = ave.Ue;
        int i3 = ave.fd;
        int i4 = ave.gd;
        RadialProgress2 radialProgress2 = this.x;
        radialProgress2.f(i, i2, i3, i4);
        radialProgress2.d = ave.u0(ave.me, this.r);
        byte b = 1;
        this.c0 = true;
        boolean l = l();
        int i5 = this.n;
        if (l) {
            ls3.q(i5).v(this);
            radialProgress2.n(z, this.a.g.f);
            radialProgress2.setIcon(3, false, z);
            p();
            return;
        }
        if (k()) {
            document = this.a.g.h;
        } else {
            document = null;
        }
        String t = le4.t(null, document);
        hm0 hm0Var = this.a;
        if (hm0Var != null && (f47Var = hm0Var.g) != null && !TextUtils.isEmpty(f47Var.e) && new File(this.a.g.e).exists()) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (document == null) {
            M = null;
        } else {
            le4.I(i5);
            M = le4.M(document, null, true, true);
        }
        if (!z2 && (M == null || !M.exists())) {
            z3 = false;
        } else {
            z3 = true;
        }
        if (TextUtils.isEmpty(t)) {
            radialProgress2.setIcon(4, false, false);
            return;
        }
        if (z3) {
            ls3.q(i5).v(this);
            if (!MediaController.x().H(this.T) || MediaController.x().G()) {
                b = 0;
            }
            this.V = b;
            radialProgress2.setIcon(getIconForCurrentState(), false, z);
        } else {
            ls3.q(i5).a(t, null, this);
            boolean V = le4.I(i5).V(t);
            float f = 0.0f;
            if (!V) {
                this.V = (byte) 2;
                radialProgress2.n(z, 0.0f);
                radialProgress2.setIcon(getIconForCurrentState(), false, z);
            } else {
                this.V = (byte) 3;
                Float s = sq5.z().s(t);
                if (s != null) {
                    f = s.floatValue();
                }
                radialProgress2.n(z, f);
                radialProgress2.setIcon(getIconForCurrentState(), true, z);
            }
        }
        p();
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.a0 = true;
        this.x.l(this);
        this.y.s = this;
        o(false);
        int i = this.n;
        ws7.f(i).b(this, ws7.j2);
        ws7.f(i).b(this, ws7.h2);
        ws7.f(i).b(this, ws7.i2);
        ws7.f(i).b(this, ws7.g2);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.a0 = false;
        int i = this.n;
        ls3.q(i).v(this);
        ws7.f(i).n(this, ws7.j2);
        ws7.f(i).n(this, ws7.h2);
        ws7.f(i).n(this, ws7.i2);
        ws7.f(i).n(this, ws7.g2);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        ate textSelectionHelper;
        int i;
        if (getDisplayDocument() != null) {
            this.x.draw(canvas);
            int i2 = ave.fe;
            wue wueVar = this.r;
            int u0 = ave.u0(i2, wueVar);
            int u02 = ave.u0(ave.ge, wueVar);
            int i3 = ave.ie;
            int u03 = ave.u0(i3, wueVar);
            int u04 = ave.u0(i3, wueVar);
            int u05 = ave.u0(ave.he, wueVar);
            r2a r2aVar = this.y;
            r2aVar.f(u0, u02, u03, u04, u05);
            if (!l()) {
                canvas.save();
                canvas.translate(this.M, this.N);
                r2aVar.b(canvas);
                canvas.restore();
            }
            int u06 = ave.u0(ave.Yd, wueVar);
            TextPaint textPaint = this.w;
            textPaint.setColor(u06);
            if (this.Q != null) {
                canvas.save();
                canvas.translate(pm.M(54.0f) + this.I, pm.M(6.0f) + this.N);
                this.Q.draw(canvas);
                canvas.restore();
            }
            if (this.P != null) {
                textPaint.setColor(ave.u0(ave.A6, wueVar));
                canvas.save();
                canvas.translate(pm.M(54.0f) + this.I, this.N - pm.M(16.0f));
                this.P.draw(canvas);
                canvas.restore();
            }
            im9 im9Var = this.S;
            if (im9Var != null && (textSelectionHelper = im9Var.a.getTextSelectionHelper()) != null && textSelectionHelper.w() && (getParent() instanceof RecyclerView)) {
                ((RecyclerView) getParent()).getClass();
                int U = RecyclerView.U(this);
                if (U >= 0 && U > textSelectionHelper.p0 && U <= textSelectionHelper.s0) {
                    int i4 = 0;
                    if (this.L) {
                        i = 0;
                    } else {
                        i = this.c;
                    }
                    float M = pm.M(8.0f) + i;
                    float M2 = pm.M(2.0f);
                    int width = getWidth();
                    if (this.L) {
                        i4 = this.c;
                    }
                    canvas.drawRoundRect(M, M2, (width - i4) - pm.M(8.0f), pm.M(64.0f), pm.M(8.0f), pm.M(8.0f), this.s);
                }
            }
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        boolean z2 = this.L;
        int i5 = this.c;
        int i6 = 0;
        if (!z2) {
            i6 = i5;
            i5 = 0;
        }
        this.b0.F(i6, i5, i3 - i, pm.M(66.0f));
        n();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        boolean z = this.L;
        int i3 = this.c;
        int i4 = 0;
        if (!z) {
            i4 = i3;
            i3 = 0;
        }
        setMeasuredDimension(size, pm.M(66.0f) + this.b0.G(i4, i3, size));
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        TLRPC.Document document;
        int actionMasked = motionEvent.getActionMasked();
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        if (!l()) {
            if (this.y.e(x - this.M, y - this.N, actionMasked)) {
                if (actionMasked == 0) {
                    getParent().requestDisallowInterceptTouchEvent(true);
                }
                invalidate();
                return true;
            }
        }
        if (actionMasked == 0) {
            int i = this.I;
            if (x >= i) {
                int i2 = this.K;
                if (x <= i + i2) {
                    int i3 = this.J;
                    if (y >= i3 && y <= i3 + i2) {
                        this.W = true;
                        invalidate();
                        return true;
                    }
                }
            }
        } else if (actionMasked == 1) {
            if (this.W) {
                this.W = false;
                playSoundEffect(0);
                if (l()) {
                    im9 im9Var = this.S;
                    if (im9Var != null) {
                        hm0 hm0Var = this.a;
                        om9 om9Var = im9Var.a;
                        ArrayList arrayList = om9Var.w3;
                        rn9 rn9Var = (rn9) om9Var.k4.remove(hm0Var.g);
                        if (rn9Var != null) {
                            rn9Var.b();
                        }
                        int indexOf = arrayList.indexOf(hm0Var);
                        if (indexOf >= 0) {
                            dl9 dl9Var = om9Var.U3;
                            if (dl9Var != null) {
                                dl9Var.d();
                            }
                            arrayList.remove(indexOf);
                            om9Var.j3.O(true);
                            dl9 dl9Var2 = om9Var.U3;
                            if (dl9Var2 != null) {
                                dl9Var2.h();
                            }
                        }
                        om9Var.s3.onContentChanged();
                    }
                } else if (this.T != null) {
                    if (k()) {
                        document = this.a.g.h;
                    } else {
                        document = null;
                    }
                    byte b = this.V;
                    RadialProgress2 radialProgress2 = this.x;
                    if (b == 0) {
                        ArrayList arrayList2 = new ArrayList();
                        arrayList2.add(this.T);
                        if (MediaController.x().m0(arrayList2, this.T, 0L, false, null, 0L)) {
                            this.V = (byte) 1;
                            radialProgress2.setIcon(getIconForCurrentState(), false, true);
                            invalidate();
                        }
                    } else if (b == 1) {
                        if (MediaController.x().P(this.T, true)) {
                            this.V = (byte) 0;
                            radialProgress2.setIcon(getIconForCurrentState(), false, true);
                            invalidate();
                        }
                    } else {
                        int i4 = this.n;
                        if (b == 2) {
                            radialProgress2.n(false, 0.0f);
                            le4.I(i4).a0(document, this.T, 1, 1);
                            this.V = (byte) 3;
                            radialProgress2.setIcon(getIconForCurrentState(), true, true);
                            invalidate();
                        } else if (b == 3) {
                            le4.I(i4).g(document);
                            this.V = (byte) 2;
                            radialProgress2.setIcon(getIconForCurrentState(), false, true);
                            invalidate();
                        }
                    }
                }
                invalidate();
                return true;
            }
        } else if (actionMasked == 3) {
            this.W = false;
        }
        if (this.W || super.onTouchEvent(motionEvent)) {
            return true;
        }
        return false;
    }

    public final void p() {
        double d;
        int i;
        z77 z77Var;
        if (!l() && (z77Var = this.T) != null) {
            r2a r2aVar = this.y;
            if (!r2aVar.e) {
                r2aVar.g(z77Var.b0);
            }
        }
        if (l()) {
            if (h() != null) {
                d = h().duration;
                i = (int) d;
            }
            i = 0;
        } else if (this.T != null && MediaController.x().H(this.T)) {
            i = this.T.i0;
        } else {
            TLRPC.TL_documentAttributeAudio h = h();
            if (h != null) {
                d = h.duration;
                i = (int) d;
            }
            i = 0;
        }
        String h0 = pm.h0(i, false, false);
        String str = this.R;
        if (str == null || !str.equals(h0)) {
            this.R = h0;
            TextPaint textPaint = this.w;
            textPaint.setTextSize(pm.M(16.0f));
            this.Q = new StaticLayout(h0, textPaint, (int) Math.ceil(textPaint.measureText(h0)), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
        }
        invalidate();
    }

    @Override
    public final void updateColors() {
        RadialProgress2 radialProgress2;
        int i = ave.fg;
        wue wueVar = this.r;
        this.s.setColor(ave.u0(i, wueVar));
        gk4 gk4Var = this.b0;
        if (gk4Var != null) {
            gk4Var.d();
        }
        try {
            if (this.c0 && (radialProgress2 = this.x) != null) {
                radialProgress2.d = ave.u0(ave.me, wueVar);
            }
            if (getBackground() instanceof wk9) {
                ((wk9) getBackground()).a(ave.u0(ave.X5, wueVar));
            }
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    @Override
    public final void m(long j, long j2) {
    }
}
