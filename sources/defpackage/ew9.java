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
public final class ew9 extends fw9 implements hrd, ppd, pw9, a38, ax3 {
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
    public oz9 S;
    public vh7 T;
    public TLRPC.Document U;
    public byte V;
    public boolean W;
    public boolean a0;
    public final ow9 b0;
    public boolean c0;
    public final int n;
    public final krd r;
    public final Paint s;
    public final TextPaint w;
    public final RadialProgress2 x;
    public final sga y;

    public ew9(int i, krd krdVar, Context context) {
        super(context);
        this.s = new Paint(1);
        this.w = new TextPaint(1);
        this.I = an.M(16.0f);
        int M = an.M(10.0f);
        this.J = M;
        int M2 = an.M(44.0f);
        this.K = M2;
        this.n = i;
        this.r = krdVar;
        setWillNotDraw(false);
        this.H = cx3.q(i).k();
        RadialProgress2 radialProgress2 = new RadialProgress2(this, krdVar);
        this.x = radialProgress2;
        radialProgress2.setCircleRadius(an.M(24.0f));
        int i2 = this.I;
        radialProgress2.o(i2, M, i2 + M2, M2 + M);
        sga sgaVar = new sga(this);
        this.y = sgaVar;
        sgaVar.h = new c89(this, (byte) 6);
        setMinimumHeight(an.M(66.0f));
        ow9 ow9Var = new ow9(context, krdVar, new kc5(this, (byte) 26));
        this.b0 = ow9Var;
        addView(ow9Var.a, tzg.e(-2, -2, 51));
        updateColors();
    }

    private TLRPC.Document getDisplayDocument() {
        sd7 sd7Var;
        jn0 jn0Var = this.a;
        if (jn0Var != null && (sd7Var = jn0Var.g) != null) {
            TLRPC.Document document = sd7Var.h;
            if (document != null) {
                return document;
            }
            return sd7Var.i;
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
    public final void F(boolean z) {
        o(true);
    }

    @Override
    public final void S(String str) {
        this.x.n(true, 1.0f);
        o(true);
    }

    @Override
    public final boolean a(int i, int i2) {
        return this.b0.f(i, i2);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(ord.fg));
    }

    @Override
    public final void b() {
        this.b0.i();
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        vh7 vh7Var;
        vh7 vh7Var2 = this.T;
        if (vh7Var2 != null && i2 == this.n) {
            if (i != e38.j2 && i != e38.h2 && i != e38.i2) {
                if (i == e38.g2 && vh7Var2.i1() == ((Integer) objArr[0]).intValue() && (vh7Var = MediaController.x().y0) != null) {
                    vh7 vh7Var3 = this.T;
                    vh7Var3.b0 = vh7Var.b0;
                    vh7Var3.i0 = vh7Var.i0;
                    vh7Var3.j0 = vh7Var.j0;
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
        this.b0.c(canvas);
    }

    @Override
    public final void e(int i) {
        int M = an.M(16.0f);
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
    public final void g(ArrayList arrayList) {
        this.b0.e(arrayList);
    }

    @Override
    public ix9 getCaptionEditText() {
        return this.b0.a;
    }

    @Override
    public int getObserverTag() {
        return this.H;
    }

    @Override
    public jn0 getRow() {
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

    public final void j(jn0 jn0Var, oz9 oz9Var) {
        sd7 sd7Var;
        this.a = jn0Var;
        this.S = oz9Var;
        if (jn0Var != null && jn0Var.g == null) {
            jn0Var.g = new sd7();
        }
        this.L = qo6.a0;
        c(jn0Var);
        this.b0.b();
        TLRPC.Document displayDocument = getDisplayDocument();
        if (displayDocument != this.U) {
            this.U = displayDocument;
            this.T = null;
            this.R = null;
            this.Q = null;
        }
        if (k() && this.T == null && displayDocument != null) {
            TLRPC.TL_message tL_message = new TLRPC.TL_message();
            tL_message.out = true;
            tL_message.id = -Long.valueOf(displayDocument.id).hashCode();
            tL_message.peer_id = new TLRPC.TL_peerUser();
            TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
            tL_message.from_id = tL_peerUser;
            TLRPC.Peer peer = tL_message.peer_id;
            int i = this.n;
            long e = mfe.h(i).e();
            peer.user_id = e;
            tL_peerUser.user_id = e;
            tL_message.date = (int) (System.currentTimeMillis() / 1000);
            tL_message.message = "";
            TLRPC.TL_messageMediaDocument tL_messageMediaDocument = new TLRPC.TL_messageMediaDocument();
            tL_message.media = tL_messageMediaDocument;
            tL_messageMediaDocument.flags |= 3;
            tL_messageMediaDocument.document = displayDocument;
            tL_message.flags |= 768;
            jn0 jn0Var2 = this.a;
            if (jn0Var2 != null && (sd7Var = jn0Var2.g) != null && !TextUtils.isEmpty(sd7Var.e)) {
                tL_message.attachPath = this.a.g.e;
            }
            this.T = new vh7(i, tL_message, false, true);
        }
        m();
        if (this.a0) {
            o(false);
        }
        requestLayout();
        invalidate();
    }

    public final boolean k() {
        sd7 sd7Var;
        jn0 jn0Var = this.a;
        if (jn0Var != null && (sd7Var = jn0Var.g) != null && sd7Var.b()) {
            return true;
        }
        return false;
    }

    public final boolean l() {
        sd7 sd7Var;
        jn0 jn0Var = this.a;
        if (jn0Var != null && (sd7Var = jn0Var.g) != null && sd7Var.a()) {
            return true;
        }
        return false;
    }

    public final void m() {
        int i;
        int i2;
        String str;
        String str2;
        SpannableStringBuilder spannableStringBuilder;
        int M = an.M(50.0f) + this.I;
        int i3 = this.K;
        this.M = M + i3;
        if (getMeasuredWidth() > 0) {
            i = getMeasuredWidth();
        } else {
            i = an.q.x;
        }
        if (this.L) {
            i2 = this.c;
        } else {
            i2 = 0;
        }
        this.O = Math.max(0, ((i - this.M) - an.M(16.0f)) - i2);
        vh7 vh7Var = this.T;
        if (vh7Var != null) {
            str = vh7Var.A1(false);
        } else if (h() != null) {
            str = h().performer;
        } else {
            str = null;
        }
        vh7 vh7Var2 = this.T;
        if (vh7Var2 != null) {
            str2 = vh7Var2.C1(false);
        } else if (h() != null) {
            str2 = h().title;
        } else {
            str2 = null;
        }
        boolean isEmpty = TextUtils.isEmpty(str2);
        int i4 = this.J;
        if (isEmpty && TextUtils.isEmpty(str)) {
            this.P = null;
            this.N = ((i3 - an.M(30.0f)) / 2) + i4;
        } else {
            if (!TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str)) {
                spannableStringBuilder = new SpannableStringBuilder(kl4.r(str, " - ", str2));
            } else if (!TextUtils.isEmpty(str2)) {
                spannableStringBuilder = new SpannableStringBuilder(str2);
            } else {
                spannableStringBuilder = new SpannableStringBuilder(str);
            }
            if (!TextUtils.isEmpty(str)) {
                spannableStringBuilder.setSpan(new ice(an.o()), 0, str.length(), 18);
            }
            TextPaint textPaint = this.w;
            textPaint.setTextSize(an.M(16.0f));
            this.P = new StaticLayout(TextUtils.ellipsize(spannableStringBuilder, textPaint, this.O, TextUtils.TruncateAt.END), textPaint, an.M(50.0f) + this.O, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
            this.N = an.M(11.0f) + ((i3 - an.M(30.0f)) / 2) + i4;
        }
        this.y.h(this.O, an.M(30.0f));
    }

    public final void o(boolean z) {
        TLRPC.Document document;
        boolean z2;
        File M;
        boolean z3;
        sd7 sd7Var;
        int i = ord.Te;
        int i2 = ord.Ue;
        int i3 = ord.fd;
        int i4 = ord.gd;
        RadialProgress2 radialProgress2 = this.x;
        radialProgress2.f(i, i2, i3, i4);
        radialProgress2.d = ord.u0(ord.me, this.r);
        byte b = 1;
        this.c0 = true;
        boolean l = l();
        int i5 = this.n;
        if (l) {
            cx3.q(i5).v(this);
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
        String t = hk4.t(null, document);
        jn0 jn0Var = this.a;
        if (jn0Var != null && (sd7Var = jn0Var.g) != null && !TextUtils.isEmpty(sd7Var.e) && new File(this.a.g.e).exists()) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (document == null) {
            M = null;
        } else {
            hk4.I(i5);
            M = hk4.M(document, null, true, true);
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
            cx3.q(i5).v(this);
            if (!MediaController.x().H(this.T) || MediaController.x().G()) {
                b = 0;
            }
            this.V = b;
            radialProgress2.setIcon(getIconForCurrentState(), false, z);
        } else {
            cx3.q(i5).a(t, null, this);
            boolean V = hk4.I(i5).V(t);
            float f = 0.0f;
            if (!V) {
                this.V = (byte) 2;
                radialProgress2.n(z, 0.0f);
                radialProgress2.setIcon(getIconForCurrentState(), false, z);
            } else {
                this.V = (byte) 3;
                Float s = nz5.z().s(t);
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
        e38.f(i).b(this, e38.j2);
        e38.f(i).b(this, e38.h2);
        e38.f(i).b(this, e38.i2);
        e38.f(i).b(this, e38.g2);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.a0 = false;
        int i = this.n;
        cx3.q(i).v(this);
        e38.f(i).n(this, e38.j2);
        e38.f(i).n(this, e38.h2);
        e38.f(i).n(this, e38.i2);
        e38.f(i).n(this, e38.g2);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        qpd textSelectionHelper;
        int i;
        if (getDisplayDocument() != null) {
            this.x.draw(canvas);
            int i2 = ord.fe;
            krd krdVar = this.r;
            int u0 = ord.u0(i2, krdVar);
            int u02 = ord.u0(ord.ge, krdVar);
            int i3 = ord.ie;
            int u03 = ord.u0(i3, krdVar);
            int u04 = ord.u0(i3, krdVar);
            int u05 = ord.u0(ord.he, krdVar);
            sga sgaVar = this.y;
            sgaVar.f(u0, u02, u03, u04, u05);
            if (!l()) {
                canvas.save();
                canvas.translate(this.M, this.N);
                sgaVar.b(canvas);
                canvas.restore();
            }
            int u06 = ord.u0(ord.Yd, krdVar);
            TextPaint textPaint = this.w;
            textPaint.setColor(u06);
            if (this.Q != null) {
                canvas.save();
                canvas.translate(an.M(54.0f) + this.I, an.M(6.0f) + this.N);
                this.Q.draw(canvas);
                canvas.restore();
            }
            if (this.P != null) {
                textPaint.setColor(ord.u0(ord.A6, krdVar));
                canvas.save();
                canvas.translate(an.M(54.0f) + this.I, this.N - an.M(16.0f));
                this.P.draw(canvas);
                canvas.restore();
            }
            oz9 oz9Var = this.S;
            if (oz9Var != null && (textSelectionHelper = oz9Var.a.getTextSelectionHelper()) != null && textSelectionHelper.w() && (getParent() instanceof RecyclerView)) {
                ((RecyclerView) getParent()).getClass();
                int U = RecyclerView.U(this);
                if (U >= 0 && U > textSelectionHelper.p0 && U <= textSelectionHelper.s0) {
                    int i4 = 0;
                    if (this.L) {
                        i = 0;
                    } else {
                        i = this.c;
                    }
                    float M = an.M(8.0f) + i;
                    float M2 = an.M(2.0f);
                    int width = getWidth();
                    if (this.L) {
                        i4 = this.c;
                    }
                    canvas.drawRoundRect(M, M2, (width - i4) - an.M(8.0f), an.M(64.0f), an.M(8.0f), an.M(8.0f), this.s);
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
        this.b0.g(i6, i5, i3 - i, an.M(66.0f));
        m();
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
        setMeasuredDimension(size, an.M(66.0f) + this.b0.h(i4, i3, size));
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
                    oz9 oz9Var = this.S;
                    if (oz9Var != null) {
                        jn0 jn0Var = this.a;
                        uz9 uz9Var = oz9Var.a;
                        ArrayList arrayList = uz9Var.w3;
                        x0a x0aVar = (x0a) uz9Var.k4.remove(jn0Var.g);
                        if (x0aVar != null) {
                            x0aVar.b();
                        }
                        int indexOf = arrayList.indexOf(jn0Var);
                        if (indexOf >= 0) {
                            iy9 iy9Var = uz9Var.U3;
                            if (iy9Var != null) {
                                iy9Var.d();
                            }
                            arrayList.remove(indexOf);
                            uz9Var.j3.O(true);
                            iy9 iy9Var2 = uz9Var.U3;
                            if (iy9Var2 != null) {
                                iy9Var2.h();
                            }
                        }
                        uz9Var.s3.onContentChanged();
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
                            hk4.I(i4).a0(document, this.T, 1, 1);
                            this.V = (byte) 3;
                            radialProgress2.setIcon(getIconForCurrentState(), true, true);
                            invalidate();
                        } else if (b == 3) {
                            hk4.I(i4).g(document);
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
        vh7 vh7Var;
        if (!l() && (vh7Var = this.T) != null) {
            sga sgaVar = this.y;
            if (!sgaVar.e) {
                sgaVar.g(vh7Var.b0);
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
        String h0 = an.h0(i, false, false);
        String str = this.R;
        if (str == null || !str.equals(h0)) {
            this.R = h0;
            TextPaint textPaint = this.w;
            textPaint.setTextSize(an.M(16.0f));
            this.Q = new StaticLayout(h0, textPaint, (int) Math.ceil(textPaint.measureText(h0)), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
        }
        invalidate();
    }

    @Override
    public final void updateColors() {
        RadialProgress2 radialProgress2;
        int i = ord.fg;
        krd krdVar = this.r;
        this.s.setColor(ord.u0(i, krdVar));
        ow9 ow9Var = this.b0;
        if (ow9Var != null) {
            ow9Var.a();
        }
        try {
            if (this.c0 && (radialProgress2 = this.x) != null) {
                radialProgress2.d = ord.u0(ord.me, krdVar);
            }
            if (getBackground() instanceof by9) {
                ((by9) getBackground()).a(ord.u0(ord.X5, krdVar));
            }
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }

    @Override
    public final void n(long j, long j2) {
    }
}
