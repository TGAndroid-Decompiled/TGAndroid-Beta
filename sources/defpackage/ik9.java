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
public final class ik9 extends kk9 implements ptb, yrb, uk9, as7, ks3 {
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
    public sn9 P;
    public t87 Q;
    public TLRPC.Document R;
    public byte S;
    public boolean T;
    public boolean U;
    public final tk9 V;
    public boolean W;
    public final int n;
    public final stb r;
    public final Paint s;
    public final TextPaint w;
    public final RadialProgress2 x;
    public final c4a y;

    public ik9(int i, stb stbVar, Context context) {
        super(context);
        this.s = new Paint(1);
        this.w = new TextPaint(1);
        this.F = ol.M(16.0f);
        int M = ol.M(10.0f);
        this.G = M;
        int M2 = ol.M(44.0f);
        this.H = M2;
        this.n = i;
        this.r = stbVar;
        setWillNotDraw(false);
        this.E = ms3.q(i).k();
        RadialProgress2 radialProgress2 = new RadialProgress2(this, stbVar);
        this.x = radialProgress2;
        radialProgress2.setCircleRadius(ol.M(24.0f));
        int i2 = this.F;
        radialProgress2.p(i2, M, i2 + M2, M2 + M);
        c4a c4aVar = new c4a(this);
        this.y = c4aVar;
        c4aVar.h = new yt8(this, (byte) 7);
        setMinimumHeight(ol.M(66.0f));
        tk9 tk9Var = new tk9(context, stbVar, new gw8(this, (byte) 6));
        this.V = tk9Var;
        addView(tk9Var.a, tye.e(-2, -2, 51));
        updateColors();
    }

    private TLRPC.Document getDisplayDocument() {
        n47 n47Var;
        jl0 jl0Var = this.a;
        if (jl0Var != null && (n47Var = jl0Var.g) != null) {
            TLRPC.Document document = n47Var.h;
            if (document != null) {
                return document;
            }
            return n47Var.i;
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
        hashSet.add(Integer.valueOf(xtb.lg));
    }

    @Override
    public final void b() {
        this.V.i();
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        t87 t87Var;
        t87 t87Var2 = this.Q;
        if (t87Var2 != null && i2 == this.n) {
            if (i != es7.h2 && i != es7.f2 && i != es7.g2) {
                if (i == es7.e2 && t87Var2.e1() == ((Integer) objArr[0]).intValue() && (t87Var = MediaController.y().v0) != null) {
                    t87 t87Var3 = this.Q;
                    t87Var3.b0 = t87Var.b0;
                    t87Var3.i0 = t87Var.i0;
                    t87Var3.j0 = t87Var.j0;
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
        int M = ol.M(16.0f);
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
    public nl9 getCaptionEditText() {
        return this.V.a;
    }

    @Override
    public int getObserverTag() {
        return this.E;
    }

    @Override
    public jl0 getRow() {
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

    public final void i(jl0 jl0Var, sn9 sn9Var) {
        n47 n47Var;
        this.a = jl0Var;
        this.P = sn9Var;
        if (jl0Var != null && jl0Var.g == null) {
            jl0Var.g = new n47();
        }
        this.I = pf6.a0;
        c(jl0Var);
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
            long e = ygc.h(i).e();
            peer.user_id = e;
            tL_peerUser.user_id = e;
            tL_message.date = (int) (System.currentTimeMillis() / 1000);
            tL_message.message = "";
            TLRPC.TL_messageMediaDocument tL_messageMediaDocument = new TLRPC.TL_messageMediaDocument();
            tL_message.media = tL_messageMediaDocument;
            tL_messageMediaDocument.flags |= 3;
            tL_messageMediaDocument.document = displayDocument;
            tL_message.flags |= 768;
            jl0 jl0Var2 = this.a;
            if (jl0Var2 != null && (n47Var = jl0Var2.g) != null && !TextUtils.isEmpty(n47Var.e)) {
                tL_message.attachPath = this.a.g.e;
            }
            this.Q = new t87(i, tL_message, false, true);
        }
        n();
        if (this.U) {
            o(false);
        }
        requestLayout();
        invalidate();
    }

    public final boolean j() {
        n47 n47Var;
        jl0 jl0Var = this.a;
        if (jl0Var != null && (n47Var = jl0Var.g) != null && n47Var.b()) {
            return true;
        }
        return false;
    }

    @Override
    public final void k(ArrayList arrayList) {
        this.V.e(arrayList);
    }

    public final boolean l() {
        n47 n47Var;
        jl0 jl0Var = this.a;
        if (jl0Var != null && (n47Var = jl0Var.g) != null && n47Var.a()) {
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
        int M = ol.M(50.0f) + this.F;
        int i3 = this.H;
        this.J = M + i3;
        if (getMeasuredWidth() > 0) {
            i = getMeasuredWidth();
        } else {
            i = ol.q.x;
        }
        if (this.I) {
            i2 = this.c;
        } else {
            i2 = 0;
        }
        this.L = Math.max(0, ((i - this.J) - ol.M(16.0f)) - i2);
        t87 t87Var = this.Q;
        if (t87Var != null) {
            str = t87Var.w1(false);
        } else if (g() != null) {
            str = g().performer;
        } else {
            str = null;
        }
        t87 t87Var2 = this.Q;
        if (t87Var2 != null) {
            str2 = t87Var2.y1(false);
        } else if (g() != null) {
            str2 = g().title;
        } else {
            str2 = null;
        }
        boolean isEmpty = TextUtils.isEmpty(str2);
        int i4 = this.G;
        if (isEmpty && TextUtils.isEmpty(str)) {
            this.M = null;
            this.K = ((i3 - ol.M(30.0f)) / 2) + i4;
        } else {
            if (!TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str)) {
                spannableStringBuilder = new SpannableStringBuilder(jg4.p(str, " - ", str2));
            } else if (!TextUtils.isEmpty(str2)) {
                spannableStringBuilder = new SpannableStringBuilder(str2);
            } else {
                spannableStringBuilder = new SpannableStringBuilder(str);
            }
            if (!TextUtils.isEmpty(str)) {
                spannableStringBuilder.setSpan(new zdc(ol.o()), 0, str.length(), 18);
            }
            TextPaint textPaint = this.w;
            textPaint.setTextSize(ol.M(16.0f));
            this.M = new StaticLayout(TextUtils.ellipsize(spannableStringBuilder, textPaint, this.L, TextUtils.TruncateAt.END), textPaint, ol.M(50.0f) + this.L, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
            this.K = ol.M(11.0f) + ((i3 - ol.M(30.0f)) / 2) + i4;
        }
        this.y.h(this.L, ol.M(30.0f));
    }

    public final void o(boolean z) {
        TLRPC.Document document;
        boolean z2;
        File L;
        boolean z3;
        n47 n47Var;
        int i = xtb.Ze;
        int i2 = xtb.af;
        int i3 = xtb.ld;
        int i4 = xtb.md;
        RadialProgress2 radialProgress2 = this.x;
        radialProgress2.g(i, i2, i3, i4);
        radialProgress2.d = xtb.v0(xtb.se, this.r);
        byte b = 1;
        this.W = true;
        boolean l = l();
        int i5 = this.n;
        if (l) {
            ms3.q(i5).v(this);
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
        String s = qe4.s(null, document);
        jl0 jl0Var = this.a;
        if (jl0Var != null && (n47Var = jl0Var.g) != null && !TextUtils.isEmpty(n47Var.e) && new File(this.a.g.e).exists()) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (document == null) {
            L = null;
        } else {
            qe4.H(i5);
            L = qe4.L(document, null, true, true);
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
            ms3.q(i5).v(this);
            if (!MediaController.y().G(this.Q) || MediaController.y().F()) {
                b = 0;
            }
            this.S = b;
            radialProgress2.setIcon(getIconForCurrentState(), false, z);
        } else {
            ms3.q(i5).a(s, null, this);
            boolean U = qe4.H(i5).U(s);
            float f = 0.0f;
            if (!U) {
                this.S = (byte) 2;
                radialProgress2.o(z, 0.0f);
                radialProgress2.setIcon(getIconForCurrentState(), false, z);
            } else {
                this.S = (byte) 3;
                Float s2 = cr5.z().s(s);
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
        es7.f(i).b(this, es7.h2);
        es7.f(i).b(this, es7.f2);
        es7.f(i).b(this, es7.g2);
        es7.f(i).b(this, es7.e2);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.U = false;
        int i = this.n;
        ms3.q(i).v(this);
        es7.f(i).n(this, es7.h2);
        es7.f(i).n(this, es7.f2);
        es7.f(i).n(this, es7.g2);
        es7.f(i).n(this, es7.e2);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        zrb textSelectionHelper;
        int i;
        if (getDisplayDocument() != null) {
            this.x.draw(canvas);
            int i2 = xtb.le;
            stb stbVar = this.r;
            int v0 = xtb.v0(i2, stbVar);
            int v02 = xtb.v0(xtb.me, stbVar);
            int i3 = xtb.oe;
            int v03 = xtb.v0(i3, stbVar);
            int v04 = xtb.v0(i3, stbVar);
            int v05 = xtb.v0(xtb.ne, stbVar);
            c4a c4aVar = this.y;
            c4aVar.f(v0, v02, v03, v04, v05);
            if (!l()) {
                canvas.save();
                canvas.translate(this.J, this.K);
                c4aVar.b(canvas);
                canvas.restore();
            }
            int v06 = xtb.v0(xtb.ee, stbVar);
            TextPaint textPaint = this.w;
            textPaint.setColor(v06);
            if (this.N != null) {
                canvas.save();
                canvas.translate(ol.M(54.0f) + this.F, ol.M(6.0f) + this.K);
                this.N.draw(canvas);
                canvas.restore();
            }
            if (this.M != null) {
                textPaint.setColor(xtb.v0(xtb.G6, stbVar));
                canvas.save();
                canvas.translate(ol.M(54.0f) + this.F, this.K - ol.M(16.0f));
                this.M.draw(canvas);
                canvas.restore();
            }
            sn9 sn9Var = this.P;
            if (sn9Var != null && (textSelectionHelper = sn9Var.a.getTextSelectionHelper()) != null && textSelectionHelper.w() && (getParent() instanceof RecyclerView)) {
                ((RecyclerView) getParent()).getClass();
                int S = RecyclerView.S(this);
                if (S >= 0 && S > textSelectionHelper.p0 && S <= textSelectionHelper.s0) {
                    int i4 = 0;
                    if (this.I) {
                        i = 0;
                    } else {
                        i = this.c;
                    }
                    float M = ol.M(8.0f) + i;
                    float M2 = ol.M(2.0f);
                    int width = getWidth();
                    if (this.I) {
                        i4 = this.c;
                    }
                    canvas.drawRoundRect(M, M2, (width - i4) - ol.M(8.0f), ol.M(64.0f), ol.M(8.0f), ol.M(8.0f), this.s);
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
        this.V.g(i6, i5, i3 - i, ol.M(66.0f));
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
        setMeasuredDimension(size, ol.M(66.0f) + this.V.h(i4, i3, size));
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
                    sn9 sn9Var = this.P;
                    if (sn9Var != null) {
                        jl0 jl0Var = this.a;
                        yn9 yn9Var = sn9Var.a;
                        ArrayList arrayList = yn9Var.t3;
                        cp9 cp9Var = (cp9) yn9Var.h4.remove(jl0Var.g);
                        if (cp9Var != null) {
                            cp9Var.b();
                        }
                        int indexOf = arrayList.indexOf(jl0Var);
                        if (indexOf >= 0) {
                            lm9 lm9Var = yn9Var.R3;
                            if (lm9Var != null) {
                                lm9Var.d();
                            }
                            arrayList.remove(indexOf);
                            yn9Var.g3.O(true);
                            lm9 lm9Var2 = yn9Var.R3;
                            if (lm9Var2 != null) {
                                lm9Var2.h();
                            }
                        }
                        yn9Var.p3.onContentChanged();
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
                        if (MediaController.y().p0(arrayList2, this.Q, 0L, false, null, 0L)) {
                            this.S = (byte) 1;
                            radialProgress2.setIcon(getIconForCurrentState(), false, true);
                            invalidate();
                        }
                    } else if (b == 1) {
                        if (MediaController.y().T(this.Q, true)) {
                            this.S = (byte) 0;
                            radialProgress2.setIcon(getIconForCurrentState(), false, true);
                            invalidate();
                        }
                    } else {
                        int i4 = this.n;
                        if (b == 2) {
                            radialProgress2.o(false, 0.0f);
                            qe4.H(i4).Z(document, this.Q, 1, 1);
                            this.S = (byte) 3;
                            radialProgress2.setIcon(getIconForCurrentState(), true, true);
                            invalidate();
                        } else if (b == 3) {
                            qe4.H(i4).g(document);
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
        t87 t87Var;
        if (!l() && (t87Var = this.Q) != null) {
            c4a c4aVar = this.y;
            if (!c4aVar.e) {
                c4aVar.g(t87Var.b0);
            }
        }
        if (l()) {
            if (g() != null) {
                d = g().duration;
                i = (int) d;
            }
            i = 0;
        } else if (this.Q != null && MediaController.y().G(this.Q)) {
            i = this.Q.i0;
        } else {
            TLRPC.TL_documentAttributeAudio g = g();
            if (g != null) {
                d = g.duration;
                i = (int) d;
            }
            i = 0;
        }
        String h0 = ol.h0(i, false, false);
        String str = this.O;
        if (str == null || !str.equals(h0)) {
            this.O = h0;
            TextPaint textPaint = this.w;
            textPaint.setTextSize(ol.M(16.0f));
            this.N = new StaticLayout(h0, textPaint, (int) Math.ceil(textPaint.measureText(h0)), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
        }
        invalidate();
    }

    @Override
    public final void updateColors() {
        RadialProgress2 radialProgress2;
        int i = xtb.lg;
        stb stbVar = this.r;
        this.s.setColor(xtb.v0(i, stbVar));
        tk9 tk9Var = this.V;
        if (tk9Var != null) {
            tk9Var.a();
        }
        try {
            if (this.W && (radialProgress2 = this.x) != null) {
                radialProgress2.d = xtb.v0(xtb.se, stbVar);
            }
            if (getBackground() instanceof em9) {
                ((em9) getBackground()).a(xtb.v0(xtb.d6, stbVar));
            }
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }

    @Override
    public final void m(long j, long j2) {
    }
}
