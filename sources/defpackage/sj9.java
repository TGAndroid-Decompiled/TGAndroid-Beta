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
public final class sj9 extends uj9 implements xsb, frb, ek9, kr7, qr3 {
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
    public cn9 P;
    public z77 Q;
    public TLRPC.Document R;
    public byte S;
    public boolean T;
    public boolean U;
    public final dk9 V;
    public boolean W;
    public final int n;
    public final atb r;
    public final Paint s;
    public final TextPaint w;
    public final RadialProgress2 x;
    public final m3a y;

    public sj9(int i, atb atbVar, Context context) {
        super(context);
        this.s = new Paint(1);
        this.w = new TextPaint(1);
        this.F = gl.M(16.0f);
        int M = gl.M(10.0f);
        this.G = M;
        int M2 = gl.M(44.0f);
        this.H = M2;
        this.n = i;
        this.r = atbVar;
        setWillNotDraw(false);
        this.E = sr3.q(i).k();
        RadialProgress2 radialProgress2 = new RadialProgress2(this, atbVar);
        this.x = radialProgress2;
        radialProgress2.setCircleRadius(gl.M(24.0f));
        int i2 = this.F;
        radialProgress2.p(i2, M, i2 + M2, M2 + M);
        m3a m3aVar = new m3a(this);
        this.y = m3aVar;
        m3aVar.h = new jc9(this, (byte) 2);
        setMinimumHeight(gl.M(66.0f));
        dk9 dk9Var = new dk9(context, atbVar, new bc9(this, (byte) 3));
        this.V = dk9Var;
        addView(dk9Var.a, vxe.e(-2, -2, 51));
        updateColors();
    }

    private TLRPC.Document getDisplayDocument() {
        t37 t37Var;
        xk0 xk0Var = this.a;
        if (xk0Var != null && (t37Var = xk0Var.g) != null) {
            TLRPC.Document document = t37Var.h;
            if (document != null) {
                return document;
            }
            return t37Var.i;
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
    public final void O(String str) {
        this.x.o(true, 1.0f);
        o(true);
    }

    @Override
    public final boolean a(int i, int i2) {
        return this.V.f(i, i2);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(etb.lg));
    }

    @Override
    public final void b() {
        this.V.i();
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        z77 z77Var;
        z77 z77Var2 = this.Q;
        if (z77Var2 != null && i2 == this.n) {
            if (i != or7.h2 && i != or7.f2 && i != or7.g2) {
                if (i == or7.e2 && z77Var2.e1() == ((Integer) objArr[0]).intValue() && (z77Var = MediaController.z().v0) != null) {
                    z77 z77Var3 = this.Q;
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
    public xk9 getCaptionEditText() {
        return this.V.a;
    }

    @Override
    public int getObserverTag() {
        return this.E;
    }

    @Override
    public xk0 getRow() {
        return this.a;
    }

    @Override
    public final void h(long j, long j2) {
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

    public final void i(xk0 xk0Var, cn9 cn9Var) {
        t37 t37Var;
        this.a = xk0Var;
        this.P = cn9Var;
        if (xk0Var != null && xk0Var.g == null) {
            xk0Var.g = new t37();
        }
        this.I = ue6.a0;
        c(xk0Var);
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
            long e = dgc.h(i).e();
            peer.user_id = e;
            tL_peerUser.user_id = e;
            tL_message.date = (int) (System.currentTimeMillis() / 1000);
            tL_message.message = "";
            TLRPC.TL_messageMediaDocument tL_messageMediaDocument = new TLRPC.TL_messageMediaDocument();
            tL_message.media = tL_messageMediaDocument;
            tL_messageMediaDocument.flags |= 3;
            tL_messageMediaDocument.document = displayDocument;
            tL_message.flags |= 768;
            xk0 xk0Var2 = this.a;
            if (xk0Var2 != null && (t37Var = xk0Var2.g) != null && !TextUtils.isEmpty(t37Var.e)) {
                tL_message.attachPath = this.a.g.e;
            }
            this.Q = new z77(i, tL_message, false, true);
        }
        n();
        if (this.U) {
            o(false);
        }
        requestLayout();
        invalidate();
    }

    public final boolean j() {
        t37 t37Var;
        xk0 xk0Var = this.a;
        if (xk0Var != null && (t37Var = xk0Var.g) != null && t37Var.b()) {
            return true;
        }
        return false;
    }

    @Override
    public final void k(ArrayList arrayList) {
        this.V.e(arrayList);
    }

    public final boolean m() {
        t37 t37Var;
        xk0 xk0Var = this.a;
        if (xk0Var != null && (t37Var = xk0Var.g) != null && t37Var.a()) {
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
        z77 z77Var = this.Q;
        if (z77Var != null) {
            str = z77Var.w1(false);
        } else if (g() != null) {
            str = g().performer;
        } else {
            str = null;
        }
        z77 z77Var2 = this.Q;
        if (z77Var2 != null) {
            str2 = z77Var2.y1(false);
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
                spannableStringBuilder = new SpannableStringBuilder(nf4.q(str, " - ", str2));
            } else if (!TextUtils.isEmpty(str2)) {
                spannableStringBuilder = new SpannableStringBuilder(str2);
            } else {
                spannableStringBuilder = new SpannableStringBuilder(str);
            }
            if (!TextUtils.isEmpty(str)) {
                spannableStringBuilder.setSpan(new edc(gl.o()), 0, str.length(), 18);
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
        File L;
        boolean z3;
        t37 t37Var;
        int i = etb.Ze;
        int i2 = etb.af;
        int i3 = etb.ld;
        int i4 = etb.md;
        RadialProgress2 radialProgress2 = this.x;
        radialProgress2.g(i, i2, i3, i4);
        radialProgress2.d = etb.v0(etb.se, this.r);
        byte b = 1;
        this.W = true;
        boolean m = m();
        int i5 = this.n;
        if (m) {
            sr3.q(i5).v(this);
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
        String s = ud4.s(null, document);
        xk0 xk0Var = this.a;
        if (xk0Var != null && (t37Var = xk0Var.g) != null && !TextUtils.isEmpty(t37Var.e) && new File(this.a.g.e).exists()) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (document == null) {
            L = null;
        } else {
            ud4.H(i5);
            L = ud4.L(document, null, true, true);
        }
        if (!z2 && (L == null || !L.exists())) {
            z3 = false;
        } else {
            z3 = true;
        }
        if (TextUtils.isEmpty(s)) {
            radialProgress2.setIcon(4, false, false);
            return;
        }
        if (z3) {
            sr3.q(i5).v(this);
            if (!MediaController.z().H(this.Q) || MediaController.z().G()) {
                b = 0;
            }
            this.S = b;
            radialProgress2.setIcon(getIconForCurrentState(), false, z);
        } else {
            sr3.q(i5).a(s, null, this);
            boolean U = ud4.H(i5).U(s);
            float f = 0.0f;
            if (!U) {
                this.S = (byte) 2;
                radialProgress2.o(z, 0.0f);
                radialProgress2.setIcon(getIconForCurrentState(), false, z);
            } else {
                this.S = (byte) 3;
                Float s2 = hq5.z().s(s);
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
        or7.f(i).b(this, or7.h2);
        or7.f(i).b(this, or7.f2);
        or7.f(i).b(this, or7.g2);
        or7.f(i).b(this, or7.e2);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.U = false;
        int i = this.n;
        sr3.q(i).v(this);
        or7.f(i).n(this, or7.h2);
        or7.f(i).n(this, or7.f2);
        or7.f(i).n(this, or7.g2);
        or7.f(i).n(this, or7.e2);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        grb textSelectionHelper;
        int i;
        if (getDisplayDocument() != null) {
            this.x.draw(canvas);
            int i2 = etb.le;
            atb atbVar = this.r;
            int v0 = etb.v0(i2, atbVar);
            int v02 = etb.v0(etb.me, atbVar);
            int i3 = etb.oe;
            int v03 = etb.v0(i3, atbVar);
            int v04 = etb.v0(i3, atbVar);
            int v05 = etb.v0(etb.ne, atbVar);
            m3a m3aVar = this.y;
            m3aVar.f(v0, v02, v03, v04, v05);
            if (!m()) {
                canvas.save();
                canvas.translate(this.J, this.K);
                m3aVar.b(canvas);
                canvas.restore();
            }
            int v06 = etb.v0(etb.ee, atbVar);
            TextPaint textPaint = this.w;
            textPaint.setColor(v06);
            if (this.N != null) {
                canvas.save();
                canvas.translate(gl.M(54.0f) + this.F, gl.M(6.0f) + this.K);
                this.N.draw(canvas);
                canvas.restore();
            }
            if (this.M != null) {
                textPaint.setColor(etb.v0(etb.G6, atbVar));
                canvas.save();
                canvas.translate(gl.M(54.0f) + this.F, this.K - gl.M(16.0f));
                this.M.draw(canvas);
                canvas.restore();
            }
            cn9 cn9Var = this.P;
            if (cn9Var != null && (textSelectionHelper = cn9Var.a.getTextSelectionHelper()) != null && textSelectionHelper.w() && (getParent() instanceof RecyclerView)) {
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
                    cn9 cn9Var = this.P;
                    if (cn9Var != null) {
                        xk0 xk0Var = this.a;
                        in9 in9Var = cn9Var.a;
                        ArrayList arrayList = in9Var.t3;
                        mo9 mo9Var = (mo9) in9Var.h4.remove(xk0Var.g);
                        if (mo9Var != null) {
                            mo9Var.b();
                        }
                        int indexOf = arrayList.indexOf(xk0Var);
                        if (indexOf >= 0) {
                            vl9 vl9Var = in9Var.R3;
                            if (vl9Var != null) {
                                vl9Var.d();
                            }
                            arrayList.remove(indexOf);
                            in9Var.g3.O(true);
                            vl9 vl9Var2 = in9Var.R3;
                            if (vl9Var2 != null) {
                                vl9Var2.h();
                            }
                        }
                        in9Var.p3.onContentChanged();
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
                        if (MediaController.z().q0(arrayList2, this.Q, 0L, false, null, 0L)) {
                            this.S = (byte) 1;
                            radialProgress2.setIcon(getIconForCurrentState(), false, true);
                            invalidate();
                        }
                    } else if (b == 1) {
                        if (MediaController.z().U(this.Q, true)) {
                            this.S = (byte) 0;
                            radialProgress2.setIcon(getIconForCurrentState(), false, true);
                            invalidate();
                        }
                    } else {
                        int i4 = this.n;
                        if (b == 2) {
                            radialProgress2.o(false, 0.0f);
                            ud4.H(i4).Z(document, this.Q, 1, 1);
                            this.S = (byte) 3;
                            radialProgress2.setIcon(getIconForCurrentState(), true, true);
                            invalidate();
                        } else if (b == 3) {
                            ud4.H(i4).g(document);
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
        z77 z77Var;
        if (!m() && (z77Var = this.Q) != null) {
            m3a m3aVar = this.y;
            if (!m3aVar.e) {
                m3aVar.g(z77Var.b0);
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
        int i = etb.lg;
        atb atbVar = this.r;
        this.s.setColor(etb.v0(i, atbVar));
        dk9 dk9Var = this.V;
        if (dk9Var != null) {
            dk9Var.a();
        }
        try {
            if (this.W && (radialProgress2 = this.x) != null) {
                radialProgress2.d = etb.v0(etb.se, atbVar);
            }
            if (getBackground() instanceof ol9) {
                ((ol9) getBackground()).a(etb.v0(etb.d6, atbVar));
            }
        } catch (Exception e) {
            zd4.g(e, true);
        }
    }

    @Override
    public final void l(long j, long j2) {
    }
}
