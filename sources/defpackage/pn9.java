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
public final class pn9 extends rn9 implements oxb, xvb, bo9, kv7, gt3 {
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
    public ar9 P;
    public xa7 Q;
    public TLRPC.Document R;
    public byte S;
    public boolean T;
    public boolean U;
    public final ao9 V;
    public boolean W;
    public final int n;
    public final rxb r;
    public final Paint s;
    public final TextPaint w;
    public final RadialProgress2 x;
    public final m7a y;

    public pn9(int i, rxb rxbVar, Context context) {
        super(context);
        this.s = new Paint(1);
        this.w = new TextPaint(1);
        this.F = bm.M(16.0f);
        int M = bm.M(10.0f);
        this.G = M;
        int M2 = bm.M(44.0f);
        this.H = M2;
        this.n = i;
        this.r = rxbVar;
        setWillNotDraw(false);
        this.E = it3.q(i).k();
        RadialProgress2 radialProgress2 = new RadialProgress2(this, rxbVar);
        this.x = radialProgress2;
        radialProgress2.setCircleRadius(bm.M(24.0f));
        int i2 = this.F;
        radialProgress2.o(i2, M, i2 + M2, M2 + M);
        m7a m7aVar = new m7a(this);
        this.y = m7aVar;
        m7aVar.h = new fv8(this, (byte) 6);
        setMinimumHeight(bm.M(66.0f));
        ao9 ao9Var = new ao9(context, rxbVar, new hx8(this, (byte) 8));
        this.V = ao9Var;
        addView(ao9Var.a, x2f.e(-2, -2, 51));
        updateColors();
    }

    private TLRPC.Document getDisplayDocument() {
        r67 r67Var;
        wl0 wl0Var = this.a;
        if (wl0Var != null && (r67Var = wl0Var.g) != null) {
            TLRPC.Document document = r67Var.h;
            if (document != null) {
                return document;
            }
            return r67Var.i;
        }
        return null;
    }

    private int getIconForCurrentState() {
        if (!l()) {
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
    public final void C(boolean z) {
        o(true);
    }

    @Override
    public final void O(String str) {
        this.x.n(true, 1.0f);
        o(true);
    }

    @Override
    public final boolean a(int i, int i2) {
        return this.V.f(i, i2);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(vxb.fg));
    }

    @Override
    public final void b() {
        this.V.i();
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        xa7 xa7Var;
        xa7 xa7Var2 = this.Q;
        if (xa7Var2 != null && i2 == this.n) {
            if (i != ov7.j2 && i != ov7.h2 && i != ov7.i2) {
                if (i == ov7.g2 && xa7Var2.f1() == ((Integer) objArr[0]).intValue() && (xa7Var = MediaController.y().v0) != null) {
                    xa7 xa7Var3 = this.Q;
                    xa7Var3.b0 = xa7Var.b0;
                    xa7Var3.i0 = xa7Var.i0;
                    xa7Var3.j0 = xa7Var.j0;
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
        int M = bm.M(16.0f);
        if (this.I) {
            i = 0;
        }
        int i2 = M + i;
        this.F = i2;
        int i3 = this.H;
        int i4 = this.G;
        this.x.o(i2, i4, i2 + i3, i3 + i4);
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
    public vo9 getCaptionEditText() {
        return this.V.a;
    }

    @Override
    public int getObserverTag() {
        return this.E;
    }

    @Override
    public wl0 getRow() {
        return this.a;
    }

    public final void h(wl0 wl0Var, ar9 ar9Var) {
        r67 r67Var;
        this.a = wl0Var;
        this.P = ar9Var;
        if (wl0Var != null && wl0Var.g == null) {
            wl0Var.g = new r67();
        }
        this.I = fi6.a0;
        c(wl0Var);
        this.V.b();
        TLRPC.Document displayDocument = getDisplayDocument();
        if (displayDocument != this.R) {
            this.R = displayDocument;
            this.Q = null;
            this.O = null;
            this.N = null;
        }
        if (k() && this.Q == null && displayDocument != null) {
            TLRPC.TL_message tL_message = new TLRPC.TL_message();
            tL_message.out = true;
            tL_message.id = -Long.valueOf(displayDocument.id).hashCode();
            tL_message.peer_id = new TLRPC.TL_peerUser();
            TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
            tL_message.from_id = tL_peerUser;
            TLRPC.Peer peer = tL_message.peer_id;
            int i = this.n;
            long e = wkc.h(i).e();
            peer.user_id = e;
            tL_peerUser.user_id = e;
            tL_message.date = (int) (System.currentTimeMillis() / 1000);
            tL_message.message = "";
            TLRPC.TL_messageMediaDocument tL_messageMediaDocument = new TLRPC.TL_messageMediaDocument();
            tL_message.media = tL_messageMediaDocument;
            tL_messageMediaDocument.flags |= 3;
            tL_messageMediaDocument.document = displayDocument;
            tL_message.flags |= 768;
            wl0 wl0Var2 = this.a;
            if (wl0Var2 != null && (r67Var = wl0Var2.g) != null && !TextUtils.isEmpty(r67Var.e)) {
                tL_message.attachPath = this.a.g.e;
            }
            this.Q = new xa7(i, tL_message, false, true);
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
        this.x.n(true, Math.min(1.0f, f));
        if (this.S != 3) {
            o(true);
        }
    }

    @Override
    public final void j(ArrayList arrayList) {
        this.V.e(arrayList);
    }

    public final boolean k() {
        r67 r67Var;
        wl0 wl0Var = this.a;
        if (wl0Var != null && (r67Var = wl0Var.g) != null && r67Var.b()) {
            return true;
        }
        return false;
    }

    public final boolean l() {
        r67 r67Var;
        wl0 wl0Var = this.a;
        if (wl0Var != null && (r67Var = wl0Var.g) != null && r67Var.a()) {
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
        int M = bm.M(50.0f) + this.F;
        int i3 = this.H;
        this.J = M + i3;
        if (getMeasuredWidth() > 0) {
            i = getMeasuredWidth();
        } else {
            i = bm.q.x;
        }
        if (this.I) {
            i2 = this.c;
        } else {
            i2 = 0;
        }
        this.L = Math.max(0, ((i - this.J) - bm.M(16.0f)) - i2);
        xa7 xa7Var = this.Q;
        if (xa7Var != null) {
            str = xa7Var.x1(false);
        } else if (g() != null) {
            str = g().performer;
        } else {
            str = null;
        }
        xa7 xa7Var2 = this.Q;
        if (xa7Var2 != null) {
            str2 = xa7Var2.z1(false);
        } else if (g() != null) {
            str2 = g().title;
        } else {
            str2 = null;
        }
        boolean isEmpty = TextUtils.isEmpty(str2);
        int i4 = this.G;
        if (isEmpty && TextUtils.isEmpty(str)) {
            this.M = null;
            this.K = ((i3 - bm.M(30.0f)) / 2) + i4;
        } else {
            if (!TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str)) {
                spannableStringBuilder = new SpannableStringBuilder(go4.p(str, " - ", str2));
            } else if (!TextUtils.isEmpty(str2)) {
                spannableStringBuilder = new SpannableStringBuilder(str2);
            } else {
                spannableStringBuilder = new SpannableStringBuilder(str);
            }
            if (!TextUtils.isEmpty(str)) {
                spannableStringBuilder.setSpan(new whc(bm.o()), 0, str.length(), 18);
            }
            TextPaint textPaint = this.w;
            textPaint.setTextSize(bm.M(16.0f));
            this.M = new StaticLayout(TextUtils.ellipsize(spannableStringBuilder, textPaint, this.L, TextUtils.TruncateAt.END), textPaint, bm.M(50.0f) + this.L, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
            this.K = bm.M(11.0f) + ((i3 - bm.M(30.0f)) / 2) + i4;
        }
        this.y.h(this.L, bm.M(30.0f));
    }

    public final void o(boolean z) {
        TLRPC.Document document;
        boolean z2;
        File L;
        boolean z3;
        r67 r67Var;
        int i = vxb.Te;
        int i2 = vxb.Ue;
        int i3 = vxb.fd;
        int i4 = vxb.gd;
        RadialProgress2 radialProgress2 = this.x;
        radialProgress2.f(i, i2, i3, i4);
        radialProgress2.d = vxb.u0(vxb.me, this.r);
        byte b = 1;
        this.W = true;
        boolean l = l();
        int i5 = this.n;
        if (l) {
            it3.q(i5).v(this);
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
        String s = uf4.s(null, document);
        wl0 wl0Var = this.a;
        if (wl0Var != null && (r67Var = wl0Var.g) != null && !TextUtils.isEmpty(r67Var.e) && new File(this.a.g.e).exists()) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (document == null) {
            L = null;
        } else {
            uf4.H(i5);
            L = uf4.L(document, null, true, true);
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
            it3.q(i5).v(this);
            if (!MediaController.y().H(this.Q) || MediaController.y().G()) {
                b = 0;
            }
            this.S = b;
            radialProgress2.setIcon(getIconForCurrentState(), false, z);
        } else {
            it3.q(i5).a(s, null, this);
            boolean U = uf4.H(i5).U(s);
            float f = 0.0f;
            if (!U) {
                this.S = (byte) 2;
                radialProgress2.n(z, 0.0f);
                radialProgress2.setIcon(getIconForCurrentState(), false, z);
            } else {
                this.S = (byte) 3;
                Float s2 = pt5.z().s(s);
                if (s2 != null) {
                    f = s2.floatValue();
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
        this.U = true;
        this.x.l(this);
        this.y.s = this;
        o(false);
        int i = this.n;
        ov7.f(i).b(this, ov7.j2);
        ov7.f(i).b(this, ov7.h2);
        ov7.f(i).b(this, ov7.i2);
        ov7.f(i).b(this, ov7.g2);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.U = false;
        int i = this.n;
        it3.q(i).v(this);
        ov7.f(i).n(this, ov7.j2);
        ov7.f(i).n(this, ov7.h2);
        ov7.f(i).n(this, ov7.i2);
        ov7.f(i).n(this, ov7.g2);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        yvb textSelectionHelper;
        int i;
        if (getDisplayDocument() != null) {
            this.x.draw(canvas);
            int i2 = vxb.fe;
            rxb rxbVar = this.r;
            int u0 = vxb.u0(i2, rxbVar);
            int u02 = vxb.u0(vxb.ge, rxbVar);
            int i3 = vxb.ie;
            int u03 = vxb.u0(i3, rxbVar);
            int u04 = vxb.u0(i3, rxbVar);
            int u05 = vxb.u0(vxb.he, rxbVar);
            m7a m7aVar = this.y;
            m7aVar.f(u0, u02, u03, u04, u05);
            if (!l()) {
                canvas.save();
                canvas.translate(this.J, this.K);
                m7aVar.b(canvas);
                canvas.restore();
            }
            int u06 = vxb.u0(vxb.Yd, rxbVar);
            TextPaint textPaint = this.w;
            textPaint.setColor(u06);
            if (this.N != null) {
                canvas.save();
                canvas.translate(bm.M(54.0f) + this.F, bm.M(6.0f) + this.K);
                this.N.draw(canvas);
                canvas.restore();
            }
            if (this.M != null) {
                textPaint.setColor(vxb.u0(vxb.A6, rxbVar));
                canvas.save();
                canvas.translate(bm.M(54.0f) + this.F, this.K - bm.M(16.0f));
                this.M.draw(canvas);
                canvas.restore();
            }
            ar9 ar9Var = this.P;
            if (ar9Var != null && (textSelectionHelper = ar9Var.a.getTextSelectionHelper()) != null && textSelectionHelper.w() && (getParent() instanceof RecyclerView)) {
                ((RecyclerView) getParent()).getClass();
                int T = RecyclerView.T(this);
                if (T >= 0 && T > textSelectionHelper.p0 && T <= textSelectionHelper.s0) {
                    int i4 = 0;
                    if (this.I) {
                        i = 0;
                    } else {
                        i = this.c;
                    }
                    float M = bm.M(8.0f) + i;
                    float M2 = bm.M(2.0f);
                    int width = getWidth();
                    if (this.I) {
                        i4 = this.c;
                    }
                    canvas.drawRoundRect(M, M2, (width - i4) - bm.M(8.0f), bm.M(64.0f), bm.M(8.0f), bm.M(8.0f), this.s);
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
        this.V.g(i6, i5, i3 - i, bm.M(66.0f));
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
        setMeasuredDimension(size, bm.M(66.0f) + this.V.h(i4, i3, size));
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        TLRPC.Document document;
        int actionMasked = motionEvent.getActionMasked();
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        if (!l()) {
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
                if (l()) {
                    ar9 ar9Var = this.P;
                    if (ar9Var != null) {
                        wl0 wl0Var = this.a;
                        gr9 gr9Var = ar9Var.a;
                        ArrayList arrayList = gr9Var.u3;
                        js9 js9Var = (js9) gr9Var.i4.remove(wl0Var.g);
                        if (js9Var != null) {
                            js9Var.b();
                        }
                        int indexOf = arrayList.indexOf(wl0Var);
                        if (indexOf >= 0) {
                            tp9 tp9Var = gr9Var.S3;
                            if (tp9Var != null) {
                                tp9Var.d();
                            }
                            arrayList.remove(indexOf);
                            gr9Var.h3.O(true);
                            tp9 tp9Var2 = gr9Var.S3;
                            if (tp9Var2 != null) {
                                tp9Var2.h();
                            }
                        }
                        gr9Var.q3.onContentChanged();
                    }
                } else if (this.Q != null) {
                    if (k()) {
                        document = this.a.g.h;
                    } else {
                        document = null;
                    }
                    byte b = this.S;
                    RadialProgress2 radialProgress2 = this.x;
                    if (b == 0) {
                        ArrayList arrayList2 = new ArrayList();
                        arrayList2.add(this.Q);
                        if (MediaController.y().m0(arrayList2, this.Q, 0L, false, null, 0L)) {
                            this.S = (byte) 1;
                            radialProgress2.setIcon(getIconForCurrentState(), false, true);
                            invalidate();
                        }
                    } else if (b == 1) {
                        if (MediaController.y().P(this.Q, true)) {
                            this.S = (byte) 0;
                            radialProgress2.setIcon(getIconForCurrentState(), false, true);
                            invalidate();
                        }
                    } else {
                        int i4 = this.n;
                        if (b == 2) {
                            radialProgress2.n(false, 0.0f);
                            uf4.H(i4).Z(document, this.Q, 1, 1);
                            this.S = (byte) 3;
                            radialProgress2.setIcon(getIconForCurrentState(), true, true);
                            invalidate();
                        } else if (b == 3) {
                            uf4.H(i4).g(document);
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
        xa7 xa7Var;
        if (!l() && (xa7Var = this.Q) != null) {
            m7a m7aVar = this.y;
            if (!m7aVar.e) {
                m7aVar.g(xa7Var.b0);
            }
        }
        if (l()) {
            if (g() != null) {
                d = g().duration;
                i = (int) d;
            }
            i = 0;
        } else if (this.Q != null && MediaController.y().H(this.Q)) {
            i = this.Q.i0;
        } else {
            TLRPC.TL_documentAttributeAudio g = g();
            if (g != null) {
                d = g.duration;
                i = (int) d;
            }
            i = 0;
        }
        String h0 = bm.h0(i, false, false);
        String str = this.O;
        if (str == null || !str.equals(h0)) {
            this.O = h0;
            TextPaint textPaint = this.w;
            textPaint.setTextSize(bm.M(16.0f));
            this.N = new StaticLayout(h0, textPaint, (int) Math.ceil(textPaint.measureText(h0)), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
        }
        invalidate();
    }

    @Override
    public final void updateColors() {
        RadialProgress2 radialProgress2;
        int i = vxb.fg;
        rxb rxbVar = this.r;
        this.s.setColor(vxb.u0(i, rxbVar));
        ao9 ao9Var = this.V;
        if (ao9Var != null) {
            ao9Var.a();
        }
        try {
            if (this.W && (radialProgress2 = this.x) != null) {
                radialProgress2.d = vxb.u0(vxb.me, rxbVar);
            }
            if (getBackground() instanceof mp9) {
                ((mp9) getBackground()).a(vxb.u0(vxb.X5, rxbVar));
            }
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    @Override
    public final void m(long j, long j2) {
    }
}
