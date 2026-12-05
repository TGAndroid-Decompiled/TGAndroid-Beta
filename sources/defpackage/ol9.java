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
public final class ol9 extends ql9 implements evb, ltb, am9, nt7, ms3 {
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
    public xo9 P;
    public e97 Q;
    public TLRPC.Document R;
    public byte S;
    public boolean T;
    public boolean U;
    public final zl9 V;
    public boolean W;
    public final int n;
    public final hvb r;
    public final Paint s;
    public final TextPaint w;
    public final RadialProgress2 x;
    public final k5a y;

    public ol9(int i, hvb hvbVar, Context context) {
        super(context);
        this.s = new Paint(1);
        this.w = new TextPaint(1);
        this.F = pl.M(16.0f);
        int M = pl.M(10.0f);
        this.G = M;
        int M2 = pl.M(44.0f);
        this.H = M2;
        this.n = i;
        this.r = hvbVar;
        setWillNotDraw(false);
        this.E = os3.q(i).k();
        RadialProgress2 radialProgress2 = new RadialProgress2(this, hvbVar);
        this.x = radialProgress2;
        radialProgress2.setCircleRadius(pl.M(24.0f));
        int i2 = this.F;
        radialProgress2.p(i2, M, i2 + M2, M2 + M);
        k5a k5aVar = new k5a(this);
        this.y = k5aVar;
        k5aVar.h = new vp8(this, (byte) 8);
        setMinimumHeight(pl.M(66.0f));
        zl9 zl9Var = new zl9(context, hvbVar, new e59(this, (byte) 5));
        this.V = zl9Var;
        addView(zl9Var.a, j0f.e(-2, -2, 51));
        updateColors();
    }

    private TLRPC.Document getDisplayDocument() {
        y47 y47Var;
        kl0 kl0Var = this.a;
        if (kl0Var != null && (y47Var = kl0Var.g) != null) {
            TLRPC.Document document = y47Var.h;
            if (document != null) {
                return document;
            }
            return y47Var.i;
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
        this.x.o(true, 1.0f);
        o(true);
    }

    @Override
    public final boolean a(int i, int i2) {
        return this.V.f(i, i2);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(lvb.lg));
    }

    @Override
    public final void b() {
        this.V.i();
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        e97 e97Var;
        e97 e97Var2 = this.Q;
        if (e97Var2 != null && i2 == this.n) {
            if (i != rt7.j2 && i != rt7.h2 && i != rt7.i2) {
                if (i == rt7.g2 && e97Var2.f1() == ((Integer) objArr[0]).intValue() && (e97Var = MediaController.z().v0) != null) {
                    e97 e97Var3 = this.Q;
                    e97Var3.b0 = e97Var.b0;
                    e97Var3.i0 = e97Var.i0;
                    e97Var3.j0 = e97Var.j0;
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
        int M = pl.M(16.0f);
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
    public tm9 getCaptionEditText() {
        return this.V.a;
    }

    @Override
    public int getObserverTag() {
        return this.E;
    }

    @Override
    public kl0 getRow() {
        return this.a;
    }

    public final void h(kl0 kl0Var, xo9 xo9Var) {
        y47 y47Var;
        this.a = kl0Var;
        this.P = xo9Var;
        if (kl0Var != null && kl0Var.g == null) {
            kl0Var.g = new y47();
        }
        this.I = ag6.a0;
        c(kl0Var);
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
            long e = nic.h(i).e();
            peer.user_id = e;
            tL_peerUser.user_id = e;
            tL_message.date = (int) (System.currentTimeMillis() / 1000);
            tL_message.message = "";
            TLRPC.TL_messageMediaDocument tL_messageMediaDocument = new TLRPC.TL_messageMediaDocument();
            tL_message.media = tL_messageMediaDocument;
            tL_messageMediaDocument.flags |= 3;
            tL_messageMediaDocument.document = displayDocument;
            tL_message.flags |= 768;
            kl0 kl0Var2 = this.a;
            if (kl0Var2 != null && (y47Var = kl0Var2.g) != null && !TextUtils.isEmpty(y47Var.e)) {
                tL_message.attachPath = this.a.g.e;
            }
            this.Q = new e97(i, tL_message, false, true);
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
        y47 y47Var;
        kl0 kl0Var = this.a;
        if (kl0Var != null && (y47Var = kl0Var.g) != null && y47Var.b()) {
            return true;
        }
        return false;
    }

    @Override
    public final void k(ArrayList arrayList) {
        this.V.e(arrayList);
    }

    public final boolean l() {
        y47 y47Var;
        kl0 kl0Var = this.a;
        if (kl0Var != null && (y47Var = kl0Var.g) != null && y47Var.a()) {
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
        int M = pl.M(50.0f) + this.F;
        int i3 = this.H;
        this.J = M + i3;
        if (getMeasuredWidth() > 0) {
            i = getMeasuredWidth();
        } else {
            i = pl.q.x;
        }
        if (this.I) {
            i2 = this.c;
        } else {
            i2 = 0;
        }
        this.L = Math.max(0, ((i - this.J) - pl.M(16.0f)) - i2);
        e97 e97Var = this.Q;
        if (e97Var != null) {
            str = e97Var.x1(false);
        } else if (g() != null) {
            str = g().performer;
        } else {
            str = null;
        }
        e97 e97Var2 = this.Q;
        if (e97Var2 != null) {
            str2 = e97Var2.z1(false);
        } else if (g() != null) {
            str2 = g().title;
        } else {
            str2 = null;
        }
        boolean isEmpty = TextUtils.isEmpty(str2);
        int i4 = this.G;
        if (isEmpty && TextUtils.isEmpty(str)) {
            this.M = null;
            this.K = ((i3 - pl.M(30.0f)) / 2) + i4;
        } else {
            if (!TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str)) {
                spannableStringBuilder = new SpannableStringBuilder(tg4.q(str, " - ", str2));
            } else if (!TextUtils.isEmpty(str2)) {
                spannableStringBuilder = new SpannableStringBuilder(str2);
            } else {
                spannableStringBuilder = new SpannableStringBuilder(str);
            }
            if (!TextUtils.isEmpty(str)) {
                spannableStringBuilder.setSpan(new ofc(pl.o()), 0, str.length(), 18);
            }
            TextPaint textPaint = this.w;
            textPaint.setTextSize(pl.M(16.0f));
            this.M = new StaticLayout(TextUtils.ellipsize(spannableStringBuilder, textPaint, this.L, TextUtils.TruncateAt.END), textPaint, pl.M(50.0f) + this.L, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
            this.K = pl.M(11.0f) + ((i3 - pl.M(30.0f)) / 2) + i4;
        }
        this.y.h(this.L, pl.M(30.0f));
    }

    public final void o(boolean z) {
        TLRPC.Document document;
        boolean z2;
        File L;
        boolean z3;
        y47 y47Var;
        int i = lvb.Ze;
        int i2 = lvb.af;
        int i3 = lvb.ld;
        int i4 = lvb.md;
        RadialProgress2 radialProgress2 = this.x;
        radialProgress2.g(i, i2, i3, i4);
        radialProgress2.d = lvb.v0(lvb.se, this.r);
        byte b = 1;
        this.W = true;
        boolean l = l();
        int i5 = this.n;
        if (l) {
            os3.q(i5).v(this);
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
        String s = ze4.s(null, document);
        kl0 kl0Var = this.a;
        if (kl0Var != null && (y47Var = kl0Var.g) != null && !TextUtils.isEmpty(y47Var.e) && new File(this.a.g.e).exists()) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (document == null) {
            L = null;
        } else {
            ze4.H(i5);
            L = ze4.L(document, null, true, true);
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
            os3.q(i5).v(this);
            if (!MediaController.z().H(this.Q) || MediaController.z().G()) {
                b = 0;
            }
            this.S = b;
            radialProgress2.setIcon(getIconForCurrentState(), false, z);
        } else {
            os3.q(i5).a(s, null, this);
            boolean U = ze4.H(i5).U(s);
            float f = 0.0f;
            if (!U) {
                this.S = (byte) 2;
                radialProgress2.o(z, 0.0f);
                radialProgress2.setIcon(getIconForCurrentState(), false, z);
            } else {
                this.S = (byte) 3;
                Float s2 = kr5.z().s(s);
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
        rt7.f(i).b(this, rt7.j2);
        rt7.f(i).b(this, rt7.h2);
        rt7.f(i).b(this, rt7.i2);
        rt7.f(i).b(this, rt7.g2);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.U = false;
        int i = this.n;
        os3.q(i).v(this);
        rt7.f(i).n(this, rt7.j2);
        rt7.f(i).n(this, rt7.h2);
        rt7.f(i).n(this, rt7.i2);
        rt7.f(i).n(this, rt7.g2);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        mtb textSelectionHelper;
        int i;
        if (getDisplayDocument() != null) {
            this.x.draw(canvas);
            int i2 = lvb.le;
            hvb hvbVar = this.r;
            int v0 = lvb.v0(i2, hvbVar);
            int v02 = lvb.v0(lvb.me, hvbVar);
            int i3 = lvb.oe;
            int v03 = lvb.v0(i3, hvbVar);
            int v04 = lvb.v0(i3, hvbVar);
            int v05 = lvb.v0(lvb.ne, hvbVar);
            k5a k5aVar = this.y;
            k5aVar.f(v0, v02, v03, v04, v05);
            if (!l()) {
                canvas.save();
                canvas.translate(this.J, this.K);
                k5aVar.b(canvas);
                canvas.restore();
            }
            int v06 = lvb.v0(lvb.ee, hvbVar);
            TextPaint textPaint = this.w;
            textPaint.setColor(v06);
            if (this.N != null) {
                canvas.save();
                canvas.translate(pl.M(54.0f) + this.F, pl.M(6.0f) + this.K);
                this.N.draw(canvas);
                canvas.restore();
            }
            if (this.M != null) {
                textPaint.setColor(lvb.v0(lvb.G6, hvbVar));
                canvas.save();
                canvas.translate(pl.M(54.0f) + this.F, this.K - pl.M(16.0f));
                this.M.draw(canvas);
                canvas.restore();
            }
            xo9 xo9Var = this.P;
            if (xo9Var != null && (textSelectionHelper = xo9Var.a.getTextSelectionHelper()) != null && textSelectionHelper.w() && (getParent() instanceof RecyclerView)) {
                ((RecyclerView) getParent()).getClass();
                int S = RecyclerView.S(this);
                if (S >= 0 && S > textSelectionHelper.p0 && S <= textSelectionHelper.s0) {
                    int i4 = 0;
                    if (this.I) {
                        i = 0;
                    } else {
                        i = this.c;
                    }
                    float M = pl.M(8.0f) + i;
                    float M2 = pl.M(2.0f);
                    int width = getWidth();
                    if (this.I) {
                        i4 = this.c;
                    }
                    canvas.drawRoundRect(M, M2, (width - i4) - pl.M(8.0f), pl.M(64.0f), pl.M(8.0f), pl.M(8.0f), this.s);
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
        this.V.g(i6, i5, i3 - i, pl.M(66.0f));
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
        setMeasuredDimension(size, pl.M(66.0f) + this.V.h(i4, i3, size));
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
                    xo9 xo9Var = this.P;
                    if (xo9Var != null) {
                        kl0 kl0Var = this.a;
                        dp9 dp9Var = xo9Var.a;
                        ArrayList arrayList = dp9Var.t3;
                        gq9 gq9Var = (gq9) dp9Var.h4.remove(kl0Var.g);
                        if (gq9Var != null) {
                            gq9Var.b();
                        }
                        int indexOf = arrayList.indexOf(kl0Var);
                        if (indexOf >= 0) {
                            rn9 rn9Var = dp9Var.R3;
                            if (rn9Var != null) {
                                rn9Var.d();
                            }
                            arrayList.remove(indexOf);
                            dp9Var.g3.O(true);
                            rn9 rn9Var2 = dp9Var.R3;
                            if (rn9Var2 != null) {
                                rn9Var2.h();
                            }
                        }
                        dp9Var.p3.onContentChanged();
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
                            ze4.H(i4).Z(document, this.Q, 1, 1);
                            this.S = (byte) 3;
                            radialProgress2.setIcon(getIconForCurrentState(), true, true);
                            invalidate();
                        } else if (b == 3) {
                            ze4.H(i4).g(document);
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
        e97 e97Var;
        if (!l() && (e97Var = this.Q) != null) {
            k5a k5aVar = this.y;
            if (!k5aVar.e) {
                k5aVar.g(e97Var.b0);
            }
        }
        if (l()) {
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
        String h0 = pl.h0(i, false, false);
        String str = this.O;
        if (str == null || !str.equals(h0)) {
            this.O = h0;
            TextPaint textPaint = this.w;
            textPaint.setTextSize(pl.M(16.0f));
            this.N = new StaticLayout(h0, textPaint, (int) Math.ceil(textPaint.measureText(h0)), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
        }
        invalidate();
    }

    @Override
    public final void updateColors() {
        RadialProgress2 radialProgress2;
        int i = lvb.lg;
        hvb hvbVar = this.r;
        this.s.setColor(lvb.v0(i, hvbVar));
        zl9 zl9Var = this.V;
        if (zl9Var != null) {
            zl9Var.a();
        }
        try {
            if (this.W && (radialProgress2 = this.x) != null) {
                radialProgress2.d = lvb.v0(lvb.se, hvbVar);
            }
            if (getBackground() instanceof kn9) {
                ((kn9) getBackground()).a(lvb.v0(lvb.d6, hvbVar));
            }
        } catch (Exception e) {
            ef4.g(e, true);
        }
    }

    @Override
    public final void m(long j, long j2) {
    }
}
