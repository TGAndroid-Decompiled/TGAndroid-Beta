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
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.RadialProgress2;
public final class ih9 extends jh9 implements hqb, pob, th9, ap7, tq3 {
    public final int E;
    public int F;
    public final int G;
    public final int H;
    public boolean I;
    public int J;
    public int K;
    public int L;
    public StaticLayout M;
    public StaticLayout N;
    public String O;
    public rk9 P;
    public y57 Q;
    public TLRPC.Document R;
    public byte S;
    public boolean T;
    public boolean U;
    public final sh9 V;
    public boolean W;
    public final int n;
    public final kqb r;
    public final Paint s;
    public final TextPaint w;
    public final RadialProgress2 x;
    public final c1a y;

    public ih9(int i, kqb kqbVar, Context context) {
        super(context);
        this.s = new Paint(1);
        this.w = new TextPaint(1);
        this.F = gl.M(16.0f);
        int M = gl.M(10.0f);
        this.G = M;
        int M2 = gl.M(44.0f);
        this.H = M2;
        this.n = i;
        this.r = kqbVar;
        setWillNotDraw(false);
        this.E = vq3.q(i).k();
        RadialProgress2 radialProgress2 = new RadialProgress2(this, kqbVar);
        this.x = radialProgress2;
        radialProgress2.setCircleRadius(gl.M(24.0f));
        int i2 = this.F;
        radialProgress2.p(i2, M, i2 + M2, M2 + M);
        c1a c1aVar = new c1a(this);
        this.y = c1aVar;
        c1aVar.h = new gh9(this, (byte) 0);
        setMinimumHeight(gl.M(66.0f));
        sh9 sh9Var = new sh9(context, kqbVar, new r29(this, (byte) 4));
        this.V = sh9Var;
        addView(sh9Var.a, que.e(-2, -2, 51));
        updateColors();
    }

    private TLRPC.Document getDisplayDocument() {
        t17 t17Var;
        mk0 mk0Var = this.a;
        if (mk0Var != null && (t17Var = mk0Var.g) != null) {
            TLRPC.Document document = t17Var.h;
            if (document != null) {
                return document;
            }
            return t17Var.i;
        }
        return null;
    }

    private int getIconForCurrentState() {
        if (!m()) {
            byte b = this.S;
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
    public final void B(boolean z) {
        o(true);
    }

    @Override
    public final void M(String str) {
        this.x.o(true, 1.0f);
        o(true);
    }

    @Override
    public final boolean a(int i, int i2) {
        return this.V.f(i, i2);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(pqb.lg));
    }

    @Override
    public final void b() {
        this.V.i();
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        y57 y57Var;
        y57 y57Var2 = this.Q;
        if (y57Var2 != null && i2 == this.n) {
            if (i != ep7.h2 && i != ep7.f2 && i != ep7.g2) {
                if (i == ep7.e2 && y57Var2.e1() == ((Integer) objArr[0]).intValue() && (y57Var = MediaController.z().v0) != null) {
                    y57 y57Var3 = this.Q;
                    y57Var3.b0 = y57Var.b0;
                    y57Var3.i0 = y57Var.i0;
                    y57Var3.j0 = y57Var.j0;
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
        this.V.c(canvas);
    }

    @Override
    public final void e(int i) {
        int M = gl.M(16.0f);
        if (this.I) {
            i = 0;
        }
        int i2 = M + i;
        this.F = i2;
        int i3 = this.H;
        int i4 = this.G;
        this.x.p(i2, i4, i2 + i3, i3 + i4);
        requestLayout();
        invalidate();
    }

    public final TLRPC.TL_documentAttributeAudio g() {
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
    public mi9 getCaptionEditText() {
        return this.V.a;
    }

    @Override
    public int getObserverTag() {
        return this.E;
    }

    @Override
    public mk0 getRow() {
        return this.a;
    }

    public final void h(mk0 mk0Var, rk9 rk9Var) {
        t17 t17Var;
        this.a = mk0Var;
        this.P = rk9Var;
        if (mk0Var != null && mk0Var.g == null) {
            mk0Var.g = new t17();
        }
        this.I = sc6.a0;
        c(mk0Var);
        this.V.b();
        TLRPC.Document displayDocument = getDisplayDocument();
        if (displayDocument != this.R) {
            this.R = displayDocument;
            this.Q = null;
            this.O = null;
            this.N = null;
        }
        if (j() && this.Q == null && displayDocument != null) {
            TLRPC.TL_message tL_message = new TLRPC.TL_message();
            tL_message.out = true;
            tL_message.id = -Long.valueOf(displayDocument.id).hashCode();
            tL_message.peer_id = new TLRPC.TL_peerUser();
            TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
            tL_message.from_id = tL_peerUser;
            TLRPC.Peer peer = tL_message.peer_id;
            int i = this.n;
            long e = pdc.h(i).e();
            peer.user_id = e;
            tL_peerUser.user_id = e;
            tL_message.date = (int) (System.currentTimeMillis() / 1000);
            tL_message.message = "";
            TLRPC.TL_messageMediaDocument tL_messageMediaDocument = new TLRPC.TL_messageMediaDocument();
            tL_message.media = tL_messageMediaDocument;
            tL_messageMediaDocument.flags |= 3;
            tL_messageMediaDocument.document = displayDocument;
            tL_message.flags |= 768;
            mk0 mk0Var2 = this.a;
            if (mk0Var2 != null && (t17Var = mk0Var2.g) != null && !TextUtils.isEmpty(t17Var.e)) {
                tL_message.attachPath = this.a.g.e;
            }
            this.Q = new y57(i, tL_message, false, true);
        }
        n();
        if (this.U) {
            o(false);
        }
        requestLayout();
        invalidate();
    }

    @Override
    public final void i(long j, long j2) {
        float f;
        if (j2 <= 0) {
            f = 0.0f;
        } else {
            f = ((float) j) / ((float) j2);
        }
        this.x.o(true, Math.min(1.0f, f));
        if (this.S != 3) {
            o(true);
        }
    }

    public final boolean j() {
        t17 t17Var;
        mk0 mk0Var = this.a;
        if (mk0Var != null && (t17Var = mk0Var.g) != null && t17Var.b()) {
            return true;
        }
        return false;
    }

    @Override
    public final void k(ArrayList arrayList) {
        this.V.e(arrayList);
    }

    public final boolean m() {
        t17 t17Var;
        mk0 mk0Var = this.a;
        if (mk0Var != null && (t17Var = mk0Var.g) != null && t17Var.a()) {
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
        int M = gl.M(50.0f) + this.F;
        int i3 = this.H;
        this.J = M + i3;
        if (getMeasuredWidth() > 0) {
            i = getMeasuredWidth();
        } else {
            i = gl.q.x;
        }
        if (this.I) {
            i2 = this.c;
        } else {
            i2 = 0;
        }
        this.L = Math.max(0, ((i - this.J) - gl.M(16.0f)) - i2);
        y57 y57Var = this.Q;
        if (y57Var != null) {
            str = y57Var.w1(false);
        } else if (g() != null) {
            str = g().performer;
        } else {
            str = null;
        }
        y57 y57Var2 = this.Q;
        if (y57Var2 != null) {
            str2 = y57Var2.y1(false);
        } else if (g() != null) {
            str2 = g().title;
        } else {
            str2 = null;
        }
        boolean isEmpty = TextUtils.isEmpty(str2);
        int i4 = this.G;
        if (isEmpty && TextUtils.isEmpty(str)) {
            this.M = null;
            this.K = ((i3 - gl.M(30.0f)) / 2) + i4;
        } else {
            if (!TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str)) {
                spannableStringBuilder = new SpannableStringBuilder(me4.p(str, " - ", str2));
            } else if (!TextUtils.isEmpty(str2)) {
                spannableStringBuilder = new SpannableStringBuilder(str2);
            } else {
                spannableStringBuilder = new SpannableStringBuilder(str);
            }
            if (!TextUtils.isEmpty(str)) {
                spannableStringBuilder.setSpan(new qac(gl.o()), 0, str.length(), 18);
            }
            TextPaint textPaint = this.w;
            textPaint.setTextSize(gl.M(16.0f));
            this.M = new StaticLayout(TextUtils.ellipsize(spannableStringBuilder, textPaint, this.L, TextUtils.TruncateAt.END), textPaint, gl.M(50.0f) + this.L, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
            this.K = gl.M(11.0f) + ((i3 - gl.M(30.0f)) / 2) + i4;
        }
        this.y.h(this.L, gl.M(30.0f));
    }

    public final void o(boolean z) {
        TLRPC.Document document;
        boolean z2;
        File K;
        boolean z3;
        t17 t17Var;
        int i = pqb.Ze;
        int i2 = pqb.af;
        int i3 = pqb.ld;
        int i4 = pqb.md;
        RadialProgress2 radialProgress2 = this.x;
        radialProgress2.g(i, i2, i3, i4);
        radialProgress2.d = pqb.v0(pqb.se, this.r);
        byte b = 1;
        this.W = true;
        boolean m = m();
        int i5 = this.n;
        if (m) {
            vq3.q(i5).v(this);
            radialProgress2.o(z, this.a.g.f);
            radialProgress2.setIcon(3, false, z);
            p();
            return;
        }
        if (j()) {
            document = this.a.g.h;
        } else {
            document = null;
        }
        String s = tc4.s(null, document);
        mk0 mk0Var = this.a;
        if (mk0Var != null && (t17Var = mk0Var.g) != null && !TextUtils.isEmpty(t17Var.e) && new File(this.a.g.e).exists()) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (document == null) {
            K = null;
        } else {
            tc4.H(i5);
            K = tc4.K(document, null, true, true);
        }
        if (!z2 && (K == null || !K.exists())) {
            z3 = false;
        } else {
            z3 = true;
        }
        if (TextUtils.isEmpty(s)) {
            radialProgress2.setIcon(4, false, false);
            return;
        }
        if (z3) {
            vq3.q(i5).v(this);
            if (!MediaController.z().H(this.Q) || MediaController.z().G()) {
                b = 0;
            }
            this.S = b;
            radialProgress2.setIcon(getIconForCurrentState(), false, z);
        } else {
            vq3.q(i5).a(s, null, this);
            boolean T = tc4.H(i5).T(s);
            float f = 0.0f;
            if (!T) {
                this.S = (byte) 2;
                radialProgress2.o(z, 0.0f);
                radialProgress2.setIcon(getIconForCurrentState(), false, z);
            } else {
                this.S = (byte) 3;
                Float s2 = ho5.z().s(s);
                if (s2 != null) {
                    f = s2.floatValue();
                }
                radialProgress2.o(z, f);
                radialProgress2.setIcon(getIconForCurrentState(), true, z);
            }
        }
        p();
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.U = true;
        this.x.m(this);
        this.y.s = this;
        o(false);
        int i = this.n;
        ep7.f(i).b(this, ep7.h2);
        ep7.f(i).b(this, ep7.f2);
        ep7.f(i).b(this, ep7.g2);
        ep7.f(i).b(this, ep7.e2);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.U = false;
        int i = this.n;
        vq3.q(i).v(this);
        ep7.f(i).n(this, ep7.h2);
        ep7.f(i).n(this, ep7.f2);
        ep7.f(i).n(this, ep7.g2);
        ep7.f(i).n(this, ep7.e2);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        qob textSelectionHelper;
        int i;
        if (getDisplayDocument() != null) {
            this.x.draw(canvas);
            int i2 = pqb.le;
            kqb kqbVar = this.r;
            int v0 = pqb.v0(i2, kqbVar);
            int v02 = pqb.v0(pqb.me, kqbVar);
            int i3 = pqb.oe;
            int v03 = pqb.v0(i3, kqbVar);
            int v04 = pqb.v0(i3, kqbVar);
            int v05 = pqb.v0(pqb.ne, kqbVar);
            c1a c1aVar = this.y;
            c1aVar.f(v0, v02, v03, v04, v05);
            if (!m()) {
                canvas.save();
                canvas.translate(this.J, this.K);
                c1aVar.b(canvas);
                canvas.restore();
            }
            int v06 = pqb.v0(pqb.ee, kqbVar);
            TextPaint textPaint = this.w;
            textPaint.setColor(v06);
            if (this.N != null) {
                canvas.save();
                canvas.translate(gl.M(54.0f) + this.F, gl.M(6.0f) + this.K);
                this.N.draw(canvas);
                canvas.restore();
            }
            if (this.M != null) {
                textPaint.setColor(pqb.v0(pqb.G6, kqbVar));
                canvas.save();
                canvas.translate(gl.M(54.0f) + this.F, this.K - gl.M(16.0f));
                this.M.draw(canvas);
                canvas.restore();
            }
            rk9 rk9Var = this.P;
            if (rk9Var != null && (textSelectionHelper = rk9Var.a.getTextSelectionHelper()) != null && textSelectionHelper.w() && (getParent() instanceof RecyclerView)) {
                ((RecyclerView) getParent()).getClass();
                int S = RecyclerView.S(this);
                if (S >= 0 && S > textSelectionHelper.p0 && S <= textSelectionHelper.s0) {
                    int i4 = 0;
                    if (this.I) {
                        i = 0;
                    } else {
                        i = this.c;
                    }
                    float M = gl.M(8.0f) + i;
                    float M2 = gl.M(2.0f);
                    int width = getWidth();
                    if (this.I) {
                        i4 = this.c;
                    }
                    canvas.drawRoundRect(M, M2, (width - i4) - gl.M(8.0f), gl.M(64.0f), gl.M(8.0f), gl.M(8.0f), this.s);
                }
            }
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        boolean z2 = this.I;
        int i5 = this.c;
        int i6 = 0;
        if (!z2) {
            i6 = i5;
            i5 = 0;
        }
        this.V.g(i6, i5, i3 - i, gl.M(66.0f));
        n();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        boolean z = this.I;
        int i3 = this.c;
        int i4 = 0;
        if (!z) {
            i4 = i3;
            i3 = 0;
        }
        setMeasuredDimension(size, gl.M(66.0f) + this.V.h(i4, i3, size));
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        TLRPC.Document document;
        int actionMasked = motionEvent.getActionMasked();
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        if (!m()) {
            if (this.y.e(x - this.J, y - this.K, actionMasked)) {
                if (actionMasked == 0) {
                    getParent().requestDisallowInterceptTouchEvent(true);
                }
                invalidate();
                return true;
            }
        }
        if (actionMasked == 0) {
            int i = this.F;
            if (x >= i) {
                int i2 = this.H;
                if (x <= i + i2) {
                    int i3 = this.G;
                    if (y >= i3 && y <= i3 + i2) {
                        this.T = true;
                        invalidate();
                        return true;
                    }
                }
            }
        } else if (actionMasked == 1) {
            if (this.T) {
                this.T = false;
                playSoundEffect(0);
                if (m()) {
                    rk9 rk9Var = this.P;
                    if (rk9Var != null) {
                        mk0 mk0Var = this.a;
                        xk9 xk9Var = rk9Var.a;
                        ArrayList arrayList = xk9Var.t3;
                        am9 am9Var = (am9) xk9Var.h4.remove(mk0Var.g);
                        if (am9Var != null) {
                            am9Var.b();
                        }
                        int indexOf = arrayList.indexOf(mk0Var);
                        if (indexOf >= 0) {
                            kj9 kj9Var = xk9Var.R3;
                            if (kj9Var != null) {
                                kj9Var.d();
                            }
                            arrayList.remove(indexOf);
                            xk9Var.g3.O(true);
                            kj9 kj9Var2 = xk9Var.R3;
                            if (kj9Var2 != null) {
                                kj9Var2.h();
                            }
                        }
                        xk9Var.p3.onContentChanged();
                    }
                } else if (this.Q != null) {
                    if (j()) {
                        document = this.a.g.h;
                    } else {
                        document = null;
                    }
                    byte b = this.S;
                    RadialProgress2 radialProgress2 = this.x;
                    if (b == 0) {
                        ArrayList arrayList2 = new ArrayList();
                        arrayList2.add(this.Q);
                        if (MediaController.z().r0(arrayList2, this.Q, 0L, false, null, 0L)) {
                            this.S = (byte) 1;
                            radialProgress2.setIcon(getIconForCurrentState(), false, true);
                            invalidate();
                        }
                    } else if (b == 1) {
                        if (MediaController.z().V(this.Q, true)) {
                            this.S = (byte) 0;
                            radialProgress2.setIcon(getIconForCurrentState(), false, true);
                            invalidate();
                        }
                    } else {
                        int i4 = this.n;
                        if (b == 2) {
                            radialProgress2.o(false, 0.0f);
                            tc4.H(i4).Y(document, this.Q, 1, 1);
                            this.S = (byte) 3;
                            radialProgress2.setIcon(getIconForCurrentState(), true, true);
                            invalidate();
                        } else if (b == 3) {
                            tc4.H(i4).g(document);
                            this.S = (byte) 2;
                            radialProgress2.setIcon(getIconForCurrentState(), false, true);
                            invalidate();
                        }
                    }
                }
                invalidate();
                return true;
            }
        } else if (actionMasked == 3) {
            this.T = false;
        }
        if (this.T || super.onTouchEvent(motionEvent)) {
            return true;
        }
        return false;
    }

    public final void p() {
        double d;
        int i;
        y57 y57Var;
        if (!m() && (y57Var = this.Q) != null) {
            c1a c1aVar = this.y;
            if (!c1aVar.e) {
                c1aVar.g(y57Var.b0);
            }
        }
        if (m()) {
            if (g() != null) {
                d = g().duration;
                i = (int) d;
            }
            i = 0;
        } else if (this.Q != null && MediaController.z().H(this.Q)) {
            i = this.Q.i0;
        } else {
            TLRPC.TL_documentAttributeAudio g = g();
            if (g != null) {
                d = g.duration;
                i = (int) d;
            }
            i = 0;
        }
        String h0 = gl.h0(i, false, false);
        String str = this.O;
        if (str == null || !str.equals(h0)) {
            this.O = h0;
            TextPaint textPaint = this.w;
            textPaint.setTextSize(gl.M(16.0f));
            this.N = new StaticLayout(h0, textPaint, (int) Math.ceil(textPaint.measureText(h0)), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
        }
        invalidate();
    }

    @Override
    public final void updateColors() {
        RadialProgress2 radialProgress2;
        int i = pqb.lg;
        kqb kqbVar = this.r;
        this.s.setColor(pqb.v0(i, kqbVar));
        sh9 sh9Var = this.V;
        if (sh9Var != null) {
            sh9Var.a();
        }
        try {
            if (this.W && (radialProgress2 = this.x) != null) {
                radialProgress2.d = pqb.v0(pqb.se, kqbVar);
            }
            if (getBackground() instanceof dj9) {
                ((dj9) getBackground()).a(pqb.v0(pqb.d6, kqbVar));
            }
        } catch (Exception e) {
            yc4.g(e, true);
        }
    }

    @Override
    public final void l(long j, long j2) {
    }
}
