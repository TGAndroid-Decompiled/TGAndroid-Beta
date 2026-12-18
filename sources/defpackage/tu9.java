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
public final class tu9 extends uu9 implements c6c, j4c, ev9, r18, zv3 {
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
    public ey9 S;
    public ug7 T;
    public TLRPC.Document U;
    public byte V;
    public boolean W;
    public boolean a0;
    public final dv9 b0;
    public boolean c0;
    public final int n;
    public final f6c r;
    public final Paint s;
    public final TextPaint w;
    public final RadialProgress2 x;
    public final jfa y;

    public tu9(int i, f6c f6cVar, Context context) {
        super(context);
        this.s = new Paint(1);
        this.w = new TextPaint(1);
        this.I = cm.M(16.0f);
        int M = cm.M(10.0f);
        this.J = M;
        int M2 = cm.M(44.0f);
        this.K = M2;
        this.n = i;
        this.r = f6cVar;
        setWillNotDraw(false);
        this.H = bw3.q(i).k();
        RadialProgress2 radialProgress2 = new RadialProgress2(this, f6cVar);
        this.x = radialProgress2;
        radialProgress2.setCircleRadius(cm.M(24.0f));
        int i2 = this.I;
        radialProgress2.o(i2, M, i2 + M2, M2 + M);
        jfa jfaVar = new jfa(this);
        this.y = jfaVar;
        jfaVar.h = new it8(this, (byte) 8);
        setMinimumHeight(cm.M(66.0f));
        dv9 dv9Var = new dv9(context, f6cVar, new kf8(this, (byte) 15));
        this.b0 = dv9Var;
        addView(dv9Var.a, zdf.e(-2, -2, 51));
        updateColors();
    }

    private TLRPC.Document getDisplayDocument() {
        nc7 nc7Var;
        mm0 mm0Var = this.a;
        if (mm0Var != null && (nc7Var = mm0Var.g) != null) {
            TLRPC.Document document = nc7Var.h;
            if (document != null) {
                return document;
            }
            return nc7Var.i;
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
        hashSet.add(Integer.valueOf(j6c.fg));
    }

    @Override
    public final void b() {
        this.b0.i();
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        ug7 ug7Var;
        ug7 ug7Var2 = this.T;
        if (ug7Var2 != null && i2 == this.n) {
            if (i != v18.j2 && i != v18.h2 && i != v18.i2) {
                if (i == v18.g2 && ug7Var2.f1() == ((Integer) objArr[0]).intValue() && (ug7Var = MediaController.x().y0) != null) {
                    ug7 ug7Var3 = this.T;
                    ug7Var3.b0 = ug7Var.b0;
                    ug7Var3.i0 = ug7Var.i0;
                    ug7Var3.j0 = ug7Var.j0;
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
        int M = cm.M(16.0f);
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
    public yv9 getCaptionEditText() {
        return this.b0.a;
    }

    @Override
    public int getObserverTag() {
        return this.H;
    }

    @Override
    public mm0 getRow() {
        return this.a;
    }

    public final void h(mm0 mm0Var, ey9 ey9Var) {
        nc7 nc7Var;
        this.a = mm0Var;
        this.S = ey9Var;
        if (mm0Var != null && mm0Var.g == null) {
            mm0Var.g = new nc7();
        }
        this.L = on6.a0;
        c(mm0Var);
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
            long e = ztc.h(i).e();
            peer.user_id = e;
            tL_peerUser.user_id = e;
            tL_message.date = (int) (System.currentTimeMillis() / 1000);
            tL_message.message = "";
            TLRPC.TL_messageMediaDocument tL_messageMediaDocument = new TLRPC.TL_messageMediaDocument();
            tL_message.media = tL_messageMediaDocument;
            tL_messageMediaDocument.flags |= 3;
            tL_messageMediaDocument.document = displayDocument;
            tL_message.flags |= 768;
            mm0 mm0Var2 = this.a;
            if (mm0Var2 != null && (nc7Var = mm0Var2.g) != null && !TextUtils.isEmpty(nc7Var.e)) {
                tL_message.attachPath = this.a.g.e;
            }
            this.T = new ug7(i, tL_message, false, true);
        }
        m();
        if (this.a0) {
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
        if (this.V != 3) {
            o(true);
        }
    }

    @Override
    public final void j(ArrayList arrayList) {
        this.b0.e(arrayList);
    }

    public final boolean k() {
        nc7 nc7Var;
        mm0 mm0Var = this.a;
        if (mm0Var != null && (nc7Var = mm0Var.g) != null && nc7Var.b()) {
            return true;
        }
        return false;
    }

    public final boolean l() {
        nc7 nc7Var;
        mm0 mm0Var = this.a;
        if (mm0Var != null && (nc7Var = mm0Var.g) != null && nc7Var.a()) {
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
        int M = cm.M(50.0f) + this.I;
        int i3 = this.K;
        this.M = M + i3;
        if (getMeasuredWidth() > 0) {
            i = getMeasuredWidth();
        } else {
            i = cm.q.x;
        }
        if (this.L) {
            i2 = this.c;
        } else {
            i2 = 0;
        }
        this.O = Math.max(0, ((i - this.M) - cm.M(16.0f)) - i2);
        ug7 ug7Var = this.T;
        if (ug7Var != null) {
            str = ug7Var.x1(false);
        } else if (g() != null) {
            str = g().performer;
        } else {
            str = null;
        }
        ug7 ug7Var2 = this.T;
        if (ug7Var2 != null) {
            str2 = ug7Var2.z1(false);
        } else if (g() != null) {
            str2 = g().title;
        } else {
            str2 = null;
        }
        boolean isEmpty = TextUtils.isEmpty(str2);
        int i4 = this.J;
        if (isEmpty && TextUtils.isEmpty(str)) {
            this.P = null;
            this.N = ((i3 - cm.M(30.0f)) / 2) + i4;
        } else {
            if (!TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str)) {
                spannableStringBuilder = new SpannableStringBuilder(nk4.r(str, " - ", str2));
            } else if (!TextUtils.isEmpty(str2)) {
                spannableStringBuilder = new SpannableStringBuilder(str2);
            } else {
                spannableStringBuilder = new SpannableStringBuilder(str);
            }
            if (!TextUtils.isEmpty(str)) {
                spannableStringBuilder.setSpan(new wqc(cm.o()), 0, str.length(), 18);
            }
            TextPaint textPaint = this.w;
            textPaint.setTextSize(cm.M(16.0f));
            this.P = new StaticLayout(TextUtils.ellipsize(spannableStringBuilder, textPaint, this.O, TextUtils.TruncateAt.END), textPaint, cm.M(50.0f) + this.O, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
            this.N = cm.M(11.0f) + ((i3 - cm.M(30.0f)) / 2) + i4;
        }
        this.y.h(this.O, cm.M(30.0f));
    }

    public final void o(boolean z) {
        TLRPC.Document document;
        boolean z2;
        File L;
        boolean z3;
        nc7 nc7Var;
        int i = j6c.Te;
        int i2 = j6c.Ue;
        int i3 = j6c.fd;
        int i4 = j6c.gd;
        RadialProgress2 radialProgress2 = this.x;
        radialProgress2.f(i, i2, i3, i4);
        radialProgress2.d = j6c.u0(j6c.me, this.r);
        byte b = 1;
        this.c0 = true;
        boolean l = l();
        int i5 = this.n;
        if (l) {
            bw3.q(i5).v(this);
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
        String s = kj4.s(null, document);
        mm0 mm0Var = this.a;
        if (mm0Var != null && (nc7Var = mm0Var.g) != null && !TextUtils.isEmpty(nc7Var.e) && new File(this.a.g.e).exists()) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (document == null) {
            L = null;
        } else {
            kj4.H(i5);
            L = kj4.L(document, null, true, true);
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
            bw3.q(i5).v(this);
            if (!MediaController.x().H(this.T) || MediaController.x().G()) {
                b = 0;
            }
            this.V = b;
            radialProgress2.setIcon(getIconForCurrentState(), false, z);
        } else {
            bw3.q(i5).a(s, null, this);
            boolean U = kj4.H(i5).U(s);
            float f = 0.0f;
            if (!U) {
                this.V = (byte) 2;
                radialProgress2.n(z, 0.0f);
                radialProgress2.setIcon(getIconForCurrentState(), false, z);
            } else {
                this.V = (byte) 3;
                Float s2 = py5.z().s(s);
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
        this.a0 = true;
        this.x.l(this);
        this.y.s = this;
        o(false);
        int i = this.n;
        v18.f(i).b(this, v18.j2);
        v18.f(i).b(this, v18.h2);
        v18.f(i).b(this, v18.i2);
        v18.f(i).b(this, v18.g2);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.a0 = false;
        int i = this.n;
        bw3.q(i).v(this);
        v18.f(i).n(this, v18.j2);
        v18.f(i).n(this, v18.h2);
        v18.f(i).n(this, v18.i2);
        v18.f(i).n(this, v18.g2);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        k4c textSelectionHelper;
        int i;
        if (getDisplayDocument() != null) {
            this.x.draw(canvas);
            int i2 = j6c.fe;
            f6c f6cVar = this.r;
            int u0 = j6c.u0(i2, f6cVar);
            int u02 = j6c.u0(j6c.ge, f6cVar);
            int i3 = j6c.ie;
            int u03 = j6c.u0(i3, f6cVar);
            int u04 = j6c.u0(i3, f6cVar);
            int u05 = j6c.u0(j6c.he, f6cVar);
            jfa jfaVar = this.y;
            jfaVar.f(u0, u02, u03, u04, u05);
            if (!l()) {
                canvas.save();
                canvas.translate(this.M, this.N);
                jfaVar.b(canvas);
                canvas.restore();
            }
            int u06 = j6c.u0(j6c.Yd, f6cVar);
            TextPaint textPaint = this.w;
            textPaint.setColor(u06);
            if (this.Q != null) {
                canvas.save();
                canvas.translate(cm.M(54.0f) + this.I, cm.M(6.0f) + this.N);
                this.Q.draw(canvas);
                canvas.restore();
            }
            if (this.P != null) {
                textPaint.setColor(j6c.u0(j6c.A6, f6cVar));
                canvas.save();
                canvas.translate(cm.M(54.0f) + this.I, this.N - cm.M(16.0f));
                this.P.draw(canvas);
                canvas.restore();
            }
            ey9 ey9Var = this.S;
            if (ey9Var != null && (textSelectionHelper = ey9Var.a.getTextSelectionHelper()) != null && textSelectionHelper.w() && (getParent() instanceof RecyclerView)) {
                ((RecyclerView) getParent()).getClass();
                int U = RecyclerView.U(this);
                if (U >= 0 && U > textSelectionHelper.p0 && U <= textSelectionHelper.s0) {
                    int i4 = 0;
                    if (this.L) {
                        i = 0;
                    } else {
                        i = this.c;
                    }
                    float M = cm.M(8.0f) + i;
                    float M2 = cm.M(2.0f);
                    int width = getWidth();
                    if (this.L) {
                        i4 = this.c;
                    }
                    canvas.drawRoundRect(M, M2, (width - i4) - cm.M(8.0f), cm.M(64.0f), cm.M(8.0f), cm.M(8.0f), this.s);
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
        this.b0.g(i6, i5, i3 - i, cm.M(66.0f));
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
        setMeasuredDimension(size, cm.M(66.0f) + this.b0.h(i4, i3, size));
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
                    ey9 ey9Var = this.S;
                    if (ey9Var != null) {
                        mm0 mm0Var = this.a;
                        ky9 ky9Var = ey9Var.a;
                        ArrayList arrayList = ky9Var.x3;
                        nz9 nz9Var = (nz9) ky9Var.l4.remove(mm0Var.g);
                        if (nz9Var != null) {
                            nz9Var.b();
                        }
                        int indexOf = arrayList.indexOf(mm0Var);
                        if (indexOf >= 0) {
                            xw9 xw9Var = ky9Var.V3;
                            if (xw9Var != null) {
                                xw9Var.d();
                            }
                            arrayList.remove(indexOf);
                            ky9Var.k3.O(true);
                            xw9 xw9Var2 = ky9Var.V3;
                            if (xw9Var2 != null) {
                                xw9Var2.h();
                            }
                        }
                        ky9Var.t3.onContentChanged();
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
                            kj4.H(i4).Z(document, this.T, 1, 1);
                            this.V = (byte) 3;
                            radialProgress2.setIcon(getIconForCurrentState(), true, true);
                            invalidate();
                        } else if (b == 3) {
                            kj4.H(i4).g(document);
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
        ug7 ug7Var;
        if (!l() && (ug7Var = this.T) != null) {
            jfa jfaVar = this.y;
            if (!jfaVar.e) {
                jfaVar.g(ug7Var.b0);
            }
        }
        if (l()) {
            if (g() != null) {
                d = g().duration;
                i = (int) d;
            }
            i = 0;
        } else if (this.T != null && MediaController.x().H(this.T)) {
            i = this.T.i0;
        } else {
            TLRPC.TL_documentAttributeAudio g = g();
            if (g != null) {
                d = g.duration;
                i = (int) d;
            }
            i = 0;
        }
        String h0 = cm.h0(i, false, false);
        String str = this.R;
        if (str == null || !str.equals(h0)) {
            this.R = h0;
            TextPaint textPaint = this.w;
            textPaint.setTextSize(cm.M(16.0f));
            this.Q = new StaticLayout(h0, textPaint, (int) Math.ceil(textPaint.measureText(h0)), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
        }
        invalidate();
    }

    @Override
    public final void updateColors() {
        RadialProgress2 radialProgress2;
        int i = j6c.fg;
        f6c f6cVar = this.r;
        this.s.setColor(j6c.u0(i, f6cVar));
        dv9 dv9Var = this.b0;
        if (dv9Var != null) {
            dv9Var.a();
        }
        try {
            if (this.c0 && (radialProgress2 = this.x) != null) {
                radialProgress2.d = j6c.u0(j6c.me, f6cVar);
            }
            if (getBackground() instanceof qw9) {
                ((qw9) getBackground()).a(j6c.u0(j6c.X5, f6cVar));
            }
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }

    @Override
    public final void n(long j, long j2) {
    }
}
