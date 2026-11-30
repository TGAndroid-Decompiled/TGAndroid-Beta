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
public final class oi9 extends qi9 implements qrb, xpb, aj9, hq7, wq3 {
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
    public yl9 P;
    public a77 Q;
    public TLRPC.Document R;
    public byte S;
    public boolean T;
    public boolean U;
    public final zi9 V;
    public boolean W;
    public final int n;
    public final trb r;
    public final Paint s;
    public final TextPaint w;
    public final RadialProgress2 x;
    public final j2a y;

    public oi9(int i, trb trbVar, Context context) {
        super(context);
        this.s = new Paint(1);
        this.w = new TextPaint(1);
        this.F = hl.M(16.0f);
        int M = hl.M(10.0f);
        this.G = M;
        int M2 = hl.M(44.0f);
        this.H = M2;
        this.n = i;
        this.r = trbVar;
        setWillNotDraw(false);
        this.E = yq3.q(i).k();
        RadialProgress2 radialProgress2 = new RadialProgress2(this, trbVar);
        this.x = radialProgress2;
        radialProgress2.setCircleRadius(hl.M(24.0f));
        int i2 = this.F;
        radialProgress2.p(i2, M, i2 + M2, M2 + M);
        j2a j2aVar = new j2a(this);
        this.y = j2aVar;
        j2aVar.h = new es8(this, (byte) 7);
        setMinimumHeight(hl.M(66.0f));
        zi9 zi9Var = new zi9(context, trbVar, new eb9(this, (byte) 2));
        this.V = zi9Var;
        addView(zi9Var.a, rwe.e(-2, -2, 51));
        updateColors();
    }

    private TLRPC.Document getDisplayDocument() {
        v27 v27Var;
        mk0 mk0Var = this.a;
        if (mk0Var != null && (v27Var = mk0Var.g) != null) {
            TLRPC.Document document = v27Var.h;
            if (document != null) {
                return document;
            }
            return v27Var.i;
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
    public final void A(boolean z) {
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
        hashSet.add(Integer.valueOf(xrb.lg));
    }

    @Override
    public final void b() {
        this.V.i();
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        a77 a77Var;
        a77 a77Var2 = this.Q;
        if (a77Var2 != null && i2 == this.n) {
            if (i != lq7.h2 && i != lq7.f2 && i != lq7.g2) {
                if (i == lq7.e2 && a77Var2.e1() == ((Integer) objArr[0]).intValue() && (a77Var = MediaController.z().v0) != null) {
                    a77 a77Var3 = this.Q;
                    a77Var3.b0 = a77Var.b0;
                    a77Var3.i0 = a77Var.i0;
                    a77Var3.j0 = a77Var.j0;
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
        int M = hl.M(16.0f);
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
    public tj9 getCaptionEditText() {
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

    public final void i(mk0 mk0Var, yl9 yl9Var) {
        v27 v27Var;
        this.a = mk0Var;
        this.P = yl9Var;
        if (mk0Var != null && mk0Var.g == null) {
            mk0Var.g = new v27();
        }
        this.I = xd6.a0;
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
            long e = wec.h(i).e();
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
            if (mk0Var2 != null && (v27Var = mk0Var2.g) != null && !TextUtils.isEmpty(v27Var.e)) {
                tL_message.attachPath = this.a.g.e;
            }
            this.Q = new a77(i, tL_message, false, true);
        }
        n();
        if (this.U) {
            o(false);
        }
        requestLayout();
        invalidate();
    }

    public final boolean j() {
        v27 v27Var;
        mk0 mk0Var = this.a;
        if (mk0Var != null && (v27Var = mk0Var.g) != null && v27Var.b()) {
            return true;
        }
        return false;
    }

    @Override
    public final void k(ArrayList arrayList) {
        this.V.e(arrayList);
    }

    public final boolean m() {
        v27 v27Var;
        mk0 mk0Var = this.a;
        if (mk0Var != null && (v27Var = mk0Var.g) != null && v27Var.a()) {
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
        int M = hl.M(50.0f) + this.F;
        int i3 = this.H;
        this.J = M + i3;
        if (getMeasuredWidth() > 0) {
            i = getMeasuredWidth();
        } else {
            i = hl.q.x;
        }
        if (this.I) {
            i2 = this.c;
        } else {
            i2 = 0;
        }
        this.L = Math.max(0, ((i - this.J) - hl.M(16.0f)) - i2);
        a77 a77Var = this.Q;
        if (a77Var != null) {
            str = a77Var.w1(false);
        } else if (g() != null) {
            str = g().performer;
        } else {
            str = null;
        }
        a77 a77Var2 = this.Q;
        if (a77Var2 != null) {
            str2 = a77Var2.y1(false);
        } else if (g() != null) {
            str2 = g().title;
        } else {
            str2 = null;
        }
        boolean isEmpty = TextUtils.isEmpty(str2);
        int i4 = this.G;
        if (isEmpty && TextUtils.isEmpty(str)) {
            this.M = null;
            this.K = ((i3 - hl.M(30.0f)) / 2) + i4;
        } else {
            if (!TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str)) {
                spannableStringBuilder = new SpannableStringBuilder(se4.q(str, " - ", str2));
            } else if (!TextUtils.isEmpty(str2)) {
                spannableStringBuilder = new SpannableStringBuilder(str2);
            } else {
                spannableStringBuilder = new SpannableStringBuilder(str);
            }
            if (!TextUtils.isEmpty(str)) {
                spannableStringBuilder.setSpan(new xbc(hl.o()), 0, str.length(), 18);
            }
            TextPaint textPaint = this.w;
            textPaint.setTextSize(hl.M(16.0f));
            this.M = new StaticLayout(TextUtils.ellipsize(spannableStringBuilder, textPaint, this.L, TextUtils.TruncateAt.END), textPaint, hl.M(50.0f) + this.L, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
            this.K = hl.M(11.0f) + ((i3 - hl.M(30.0f)) / 2) + i4;
        }
        this.y.h(this.L, hl.M(30.0f));
    }

    public final void o(boolean z) {
        TLRPC.Document document;
        boolean z2;
        File K;
        boolean z3;
        v27 v27Var;
        int i = xrb.Ze;
        int i2 = xrb.af;
        int i3 = xrb.ld;
        int i4 = xrb.md;
        RadialProgress2 radialProgress2 = this.x;
        radialProgress2.g(i, i2, i3, i4);
        radialProgress2.d = xrb.v0(xrb.se, this.r);
        byte b = 1;
        this.W = true;
        boolean m = m();
        int i5 = this.n;
        if (m) {
            yq3.q(i5).v(this);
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
        String s = zc4.s(null, document);
        mk0 mk0Var = this.a;
        if (mk0Var != null && (v27Var = mk0Var.g) != null && !TextUtils.isEmpty(v27Var.e) && new File(this.a.g.e).exists()) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (document == null) {
            K = null;
        } else {
            zc4.H(i5);
            K = zc4.K(document, null, true, true);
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
            yq3.q(i5).v(this);
            if (!MediaController.z().H(this.Q) || MediaController.z().G()) {
                b = 0;
            }
            this.S = b;
            radialProgress2.setIcon(getIconForCurrentState(), false, z);
        } else {
            yq3.q(i5).a(s, null, this);
            boolean T = zc4.H(i5).T(s);
            float f = 0.0f;
            if (!T) {
                this.S = (byte) 2;
                radialProgress2.o(z, 0.0f);
                radialProgress2.setIcon(getIconForCurrentState(), false, z);
            } else {
                this.S = (byte) 3;
                Float s2 = lp5.z().s(s);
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
        lq7.f(i).b(this, lq7.h2);
        lq7.f(i).b(this, lq7.f2);
        lq7.f(i).b(this, lq7.g2);
        lq7.f(i).b(this, lq7.e2);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.U = false;
        int i = this.n;
        yq3.q(i).v(this);
        lq7.f(i).n(this, lq7.h2);
        lq7.f(i).n(this, lq7.f2);
        lq7.f(i).n(this, lq7.g2);
        lq7.f(i).n(this, lq7.e2);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        ypb textSelectionHelper;
        int i;
        if (getDisplayDocument() != null) {
            this.x.draw(canvas);
            int i2 = xrb.le;
            trb trbVar = this.r;
            int v0 = xrb.v0(i2, trbVar);
            int v02 = xrb.v0(xrb.me, trbVar);
            int i3 = xrb.oe;
            int v03 = xrb.v0(i3, trbVar);
            int v04 = xrb.v0(i3, trbVar);
            int v05 = xrb.v0(xrb.ne, trbVar);
            j2a j2aVar = this.y;
            j2aVar.f(v0, v02, v03, v04, v05);
            if (!m()) {
                canvas.save();
                canvas.translate(this.J, this.K);
                j2aVar.b(canvas);
                canvas.restore();
            }
            int v06 = xrb.v0(xrb.ee, trbVar);
            TextPaint textPaint = this.w;
            textPaint.setColor(v06);
            if (this.N != null) {
                canvas.save();
                canvas.translate(hl.M(54.0f) + this.F, hl.M(6.0f) + this.K);
                this.N.draw(canvas);
                canvas.restore();
            }
            if (this.M != null) {
                textPaint.setColor(xrb.v0(xrb.G6, trbVar));
                canvas.save();
                canvas.translate(hl.M(54.0f) + this.F, this.K - hl.M(16.0f));
                this.M.draw(canvas);
                canvas.restore();
            }
            yl9 yl9Var = this.P;
            if (yl9Var != null && (textSelectionHelper = yl9Var.a.getTextSelectionHelper()) != null && textSelectionHelper.w() && (getParent() instanceof RecyclerView)) {
                ((RecyclerView) getParent()).getClass();
                int S = RecyclerView.S(this);
                if (S >= 0 && S > textSelectionHelper.p0 && S <= textSelectionHelper.s0) {
                    int i4 = 0;
                    if (this.I) {
                        i = 0;
                    } else {
                        i = this.c;
                    }
                    float M = hl.M(8.0f) + i;
                    float M2 = hl.M(2.0f);
                    int width = getWidth();
                    if (this.I) {
                        i4 = this.c;
                    }
                    canvas.drawRoundRect(M, M2, (width - i4) - hl.M(8.0f), hl.M(64.0f), hl.M(8.0f), hl.M(8.0f), this.s);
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
        this.V.g(i6, i5, i3 - i, hl.M(66.0f));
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
        setMeasuredDimension(size, hl.M(66.0f) + this.V.h(i4, i3, size));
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
                    yl9 yl9Var = this.P;
                    if (yl9Var != null) {
                        mk0 mk0Var = this.a;
                        em9 em9Var = yl9Var.a;
                        ArrayList arrayList = em9Var.t3;
                        hn9 hn9Var = (hn9) em9Var.h4.remove(mk0Var.g);
                        if (hn9Var != null) {
                            hn9Var.b();
                        }
                        int indexOf = arrayList.indexOf(mk0Var);
                        if (indexOf >= 0) {
                            rk9 rk9Var = em9Var.R3;
                            if (rk9Var != null) {
                                rk9Var.d();
                            }
                            arrayList.remove(indexOf);
                            em9Var.g3.O(true);
                            rk9 rk9Var2 = em9Var.R3;
                            if (rk9Var2 != null) {
                                rk9Var2.h();
                            }
                        }
                        em9Var.p3.onContentChanged();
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
                            zc4.H(i4).Y(document, this.Q, 1, 1);
                            this.S = (byte) 3;
                            radialProgress2.setIcon(getIconForCurrentState(), true, true);
                            invalidate();
                        } else if (b == 3) {
                            zc4.H(i4).g(document);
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
        a77 a77Var;
        if (!m() && (a77Var = this.Q) != null) {
            j2a j2aVar = this.y;
            if (!j2aVar.e) {
                j2aVar.g(a77Var.b0);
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
        String h0 = hl.h0(i, false, false);
        String str = this.O;
        if (str == null || !str.equals(h0)) {
            this.O = h0;
            TextPaint textPaint = this.w;
            textPaint.setTextSize(hl.M(16.0f));
            this.N = new StaticLayout(h0, textPaint, (int) Math.ceil(textPaint.measureText(h0)), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
        }
        invalidate();
    }

    @Override
    public final void updateColors() {
        RadialProgress2 radialProgress2;
        int i = xrb.lg;
        trb trbVar = this.r;
        this.s.setColor(xrb.v0(i, trbVar));
        zi9 zi9Var = this.V;
        if (zi9Var != null) {
            zi9Var.a();
        }
        try {
            if (this.W && (radialProgress2 = this.x) != null) {
                radialProgress2.d = xrb.v0(xrb.se, trbVar);
            }
            if (getBackground() instanceof kk9) {
                ((kk9) getBackground()).a(xrb.v0(xrb.d6, trbVar));
            }
        } catch (Exception e) {
            ed4.g(e, true);
        }
    }

    @Override
    public final void l(long j, long j2) {
    }
}
