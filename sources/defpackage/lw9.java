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
public final class lw9 extends mw9 implements e8c, l6c, ww9, f38, gx3 {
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
    public vz9 S;
    public fi7 T;
    public TLRPC.Document U;
    public byte V;
    public boolean W;
    public boolean a0;
    public final vw9 b0;
    public boolean c0;
    public final int n;
    public final h8c r;
    public final Paint s;
    public final TextPaint w;
    public final RadialProgress2 x;
    public final zga y;

    public lw9(int i, h8c h8cVar, Context context) {
        super(context);
        this.s = new Paint(1);
        this.w = new TextPaint(1);
        this.I = cn.M(16.0f);
        int M = cn.M(10.0f);
        this.J = M;
        int M2 = cn.M(44.0f);
        this.K = M2;
        this.n = i;
        this.r = h8cVar;
        setWillNotDraw(false);
        this.H = ix3.q(i).k();
        RadialProgress2 radialProgress2 = new RadialProgress2(this, h8cVar);
        this.x = radialProgress2;
        radialProgress2.setCircleRadius(cn.M(24.0f));
        int i2 = this.I;
        radialProgress2.o(i2, M, i2 + M2, M2 + M);
        zga zgaVar = new zga(this);
        this.y = zgaVar;
        zgaVar.h = new dw8(this, (byte) 9);
        setMinimumHeight(cn.M(66.0f));
        vw9 vw9Var = new vw9(context, h8cVar, new eg9(this, (byte) 5));
        this.b0 = vw9Var;
        addView(vw9Var.a, mgf.e(-2, -2, 51));
        updateColors();
    }

    private TLRPC.Document getDisplayDocument() {
        ae7 ae7Var;
        nn0 nn0Var = this.a;
        if (nn0Var != null && (ae7Var = nn0Var.g) != null) {
            TLRPC.Document document = ae7Var.h;
            if (document != null) {
                return document;
            }
            return ae7Var.i;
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
        return this.b0.f(i, i2);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(l8c.fg));
    }

    @Override
    public final void b() {
        this.b0.i();
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        fi7 fi7Var;
        fi7 fi7Var2 = this.T;
        if (fi7Var2 != null && i2 == this.n) {
            if (i != j38.j2 && i != j38.h2 && i != j38.i2) {
                if (i == j38.g2 && fi7Var2.i1() == ((Integer) objArr[0]).intValue() && (fi7Var = MediaController.x().y0) != null) {
                    fi7 fi7Var3 = this.T;
                    fi7Var3.b0 = fi7Var.b0;
                    fi7Var3.i0 = fi7Var.i0;
                    fi7Var3.j0 = fi7Var.j0;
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
        int M = cn.M(16.0f);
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
    public px9 getCaptionEditText() {
        return this.b0.a;
    }

    @Override
    public int getObserverTag() {
        return this.H;
    }

    @Override
    public nn0 getRow() {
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

    public final void j(nn0 nn0Var, vz9 vz9Var) {
        ae7 ae7Var;
        this.a = nn0Var;
        this.S = vz9Var;
        if (nn0Var != null && nn0Var.g == null) {
            nn0Var.g = new ae7();
        }
        this.L = xo6.a0;
        c(nn0Var);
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
            long e = hwc.h(i).e();
            peer.user_id = e;
            tL_peerUser.user_id = e;
            tL_message.date = (int) (System.currentTimeMillis() / 1000);
            tL_message.message = "";
            TLRPC.TL_messageMediaDocument tL_messageMediaDocument = new TLRPC.TL_messageMediaDocument();
            tL_message.media = tL_messageMediaDocument;
            tL_messageMediaDocument.flags |= 3;
            tL_messageMediaDocument.document = displayDocument;
            tL_message.flags |= 768;
            nn0 nn0Var2 = this.a;
            if (nn0Var2 != null && (ae7Var = nn0Var2.g) != null && !TextUtils.isEmpty(ae7Var.e)) {
                tL_message.attachPath = this.a.g.e;
            }
            this.T = new fi7(i, tL_message, false, true);
        }
        m();
        if (this.a0) {
            o(false);
        }
        requestLayout();
        invalidate();
    }

    public final boolean k() {
        ae7 ae7Var;
        nn0 nn0Var = this.a;
        if (nn0Var != null && (ae7Var = nn0Var.g) != null && ae7Var.b()) {
            return true;
        }
        return false;
    }

    public final boolean l() {
        ae7 ae7Var;
        nn0 nn0Var = this.a;
        if (nn0Var != null && (ae7Var = nn0Var.g) != null && ae7Var.a()) {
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
        int M = cn.M(50.0f) + this.I;
        int i3 = this.K;
        this.M = M + i3;
        if (getMeasuredWidth() > 0) {
            i = getMeasuredWidth();
        } else {
            i = cn.q.x;
        }
        if (this.L) {
            i2 = this.c;
        } else {
            i2 = 0;
        }
        this.O = Math.max(0, ((i - this.M) - cn.M(16.0f)) - i2);
        fi7 fi7Var = this.T;
        if (fi7Var != null) {
            str = fi7Var.A1(false);
        } else if (h() != null) {
            str = h().performer;
        } else {
            str = null;
        }
        fi7 fi7Var2 = this.T;
        if (fi7Var2 != null) {
            str2 = fi7Var2.C1(false);
        } else if (h() != null) {
            str2 = h().title;
        } else {
            str2 = null;
        }
        boolean isEmpty = TextUtils.isEmpty(str2);
        int i4 = this.J;
        if (isEmpty && TextUtils.isEmpty(str)) {
            this.P = null;
            this.N = ((i3 - cn.M(30.0f)) / 2) + i4;
        } else {
            if (!TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str)) {
                spannableStringBuilder = new SpannableStringBuilder(rl4.r(str, " - ", str2));
            } else if (!TextUtils.isEmpty(str2)) {
                spannableStringBuilder = new SpannableStringBuilder(str2);
            } else {
                spannableStringBuilder = new SpannableStringBuilder(str);
            }
            if (!TextUtils.isEmpty(str)) {
                spannableStringBuilder.setSpan(new etc(cn.o()), 0, str.length(), 18);
            }
            TextPaint textPaint = this.w;
            textPaint.setTextSize(cn.M(16.0f));
            this.P = new StaticLayout(TextUtils.ellipsize(spannableStringBuilder, textPaint, this.O, TextUtils.TruncateAt.END), textPaint, cn.M(50.0f) + this.O, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
            this.N = cn.M(11.0f) + ((i3 - cn.M(30.0f)) / 2) + i4;
        }
        this.y.h(this.O, cn.M(30.0f));
    }

    public final void o(boolean z) {
        TLRPC.Document document;
        boolean z2;
        File M;
        boolean z3;
        ae7 ae7Var;
        int i = l8c.Te;
        int i2 = l8c.Ue;
        int i3 = l8c.fd;
        int i4 = l8c.gd;
        RadialProgress2 radialProgress2 = this.x;
        radialProgress2.f(i, i2, i3, i4);
        radialProgress2.d = l8c.u0(l8c.me, this.r);
        byte b = 1;
        this.c0 = true;
        boolean l = l();
        int i5 = this.n;
        if (l) {
            ix3.q(i5).v(this);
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
        String t = ok4.t(null, document);
        nn0 nn0Var = this.a;
        if (nn0Var != null && (ae7Var = nn0Var.g) != null && !TextUtils.isEmpty(ae7Var.e) && new File(this.a.g.e).exists()) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (document == null) {
            M = null;
        } else {
            ok4.I(i5);
            M = ok4.M(document, null, true, true);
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
            ix3.q(i5).v(this);
            if (!MediaController.x().H(this.T) || MediaController.x().G()) {
                b = 0;
            }
            this.V = b;
            radialProgress2.setIcon(getIconForCurrentState(), false, z);
        } else {
            ix3.q(i5).a(t, null, this);
            boolean V = ok4.I(i5).V(t);
            float f = 0.0f;
            if (!V) {
                this.V = (byte) 2;
                radialProgress2.n(z, 0.0f);
                radialProgress2.setIcon(getIconForCurrentState(), false, z);
            } else {
                this.V = (byte) 3;
                Float s = wz5.z().s(t);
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
        j38.f(i).b(this, j38.j2);
        j38.f(i).b(this, j38.h2);
        j38.f(i).b(this, j38.i2);
        j38.f(i).b(this, j38.g2);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.a0 = false;
        int i = this.n;
        ix3.q(i).v(this);
        j38.f(i).n(this, j38.j2);
        j38.f(i).n(this, j38.h2);
        j38.f(i).n(this, j38.i2);
        j38.f(i).n(this, j38.g2);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        m6c textSelectionHelper;
        int i;
        if (getDisplayDocument() != null) {
            this.x.draw(canvas);
            int i2 = l8c.fe;
            h8c h8cVar = this.r;
            int u0 = l8c.u0(i2, h8cVar);
            int u02 = l8c.u0(l8c.ge, h8cVar);
            int i3 = l8c.ie;
            int u03 = l8c.u0(i3, h8cVar);
            int u04 = l8c.u0(i3, h8cVar);
            int u05 = l8c.u0(l8c.he, h8cVar);
            zga zgaVar = this.y;
            zgaVar.f(u0, u02, u03, u04, u05);
            if (!l()) {
                canvas.save();
                canvas.translate(this.M, this.N);
                zgaVar.b(canvas);
                canvas.restore();
            }
            int u06 = l8c.u0(l8c.Yd, h8cVar);
            TextPaint textPaint = this.w;
            textPaint.setColor(u06);
            if (this.Q != null) {
                canvas.save();
                canvas.translate(cn.M(54.0f) + this.I, cn.M(6.0f) + this.N);
                this.Q.draw(canvas);
                canvas.restore();
            }
            if (this.P != null) {
                textPaint.setColor(l8c.u0(l8c.A6, h8cVar));
                canvas.save();
                canvas.translate(cn.M(54.0f) + this.I, this.N - cn.M(16.0f));
                this.P.draw(canvas);
                canvas.restore();
            }
            vz9 vz9Var = this.S;
            if (vz9Var != null && (textSelectionHelper = vz9Var.a.getTextSelectionHelper()) != null && textSelectionHelper.w() && (getParent() instanceof RecyclerView)) {
                ((RecyclerView) getParent()).getClass();
                int U = RecyclerView.U(this);
                if (U >= 0 && U > textSelectionHelper.p0 && U <= textSelectionHelper.s0) {
                    int i4 = 0;
                    if (this.L) {
                        i = 0;
                    } else {
                        i = this.c;
                    }
                    float M = cn.M(8.0f) + i;
                    float M2 = cn.M(2.0f);
                    int width = getWidth();
                    if (this.L) {
                        i4 = this.c;
                    }
                    canvas.drawRoundRect(M, M2, (width - i4) - cn.M(8.0f), cn.M(64.0f), cn.M(8.0f), cn.M(8.0f), this.s);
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
        this.b0.g(i6, i5, i3 - i, cn.M(66.0f));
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
        setMeasuredDimension(size, cn.M(66.0f) + this.b0.h(i4, i3, size));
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
                    vz9 vz9Var = this.S;
                    if (vz9Var != null) {
                        nn0 nn0Var = this.a;
                        b0a b0aVar = vz9Var.a;
                        ArrayList arrayList = b0aVar.w3;
                        e1a e1aVar = (e1a) b0aVar.k4.remove(nn0Var.g);
                        if (e1aVar != null) {
                            e1aVar.b();
                        }
                        int indexOf = arrayList.indexOf(nn0Var);
                        if (indexOf >= 0) {
                            py9 py9Var = b0aVar.U3;
                            if (py9Var != null) {
                                py9Var.d();
                            }
                            arrayList.remove(indexOf);
                            b0aVar.j3.O(true);
                            py9 py9Var2 = b0aVar.U3;
                            if (py9Var2 != null) {
                                py9Var2.h();
                            }
                        }
                        b0aVar.s3.onContentChanged();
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
                            ok4.I(i4).a0(document, this.T, 1, 1);
                            this.V = (byte) 3;
                            radialProgress2.setIcon(getIconForCurrentState(), true, true);
                            invalidate();
                        } else if (b == 3) {
                            ok4.I(i4).g(document);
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
        fi7 fi7Var;
        if (!l() && (fi7Var = this.T) != null) {
            zga zgaVar = this.y;
            if (!zgaVar.e) {
                zgaVar.g(fi7Var.b0);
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
        String h0 = cn.h0(i, false, false);
        String str = this.R;
        if (str == null || !str.equals(h0)) {
            this.R = h0;
            TextPaint textPaint = this.w;
            textPaint.setTextSize(cn.M(16.0f));
            this.Q = new StaticLayout(h0, textPaint, (int) Math.ceil(textPaint.measureText(h0)), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
        }
        invalidate();
    }

    @Override
    public final void updateColors() {
        RadialProgress2 radialProgress2;
        int i = l8c.fg;
        h8c h8cVar = this.r;
        this.s.setColor(l8c.u0(i, h8cVar));
        vw9 vw9Var = this.b0;
        if (vw9Var != null) {
            vw9Var.a();
        }
        try {
            if (this.c0 && (radialProgress2 = this.x) != null) {
                radialProgress2.d = l8c.u0(l8c.me, h8cVar);
            }
            if (getBackground() instanceof iy9) {
                ((iy9) getBackground()).a(l8c.u0(l8c.X5, h8cVar));
            }
        } catch (Exception e) {
            tk4.g(e, true);
        }
    }

    @Override
    public final void n(long j, long j2) {
    }
}
