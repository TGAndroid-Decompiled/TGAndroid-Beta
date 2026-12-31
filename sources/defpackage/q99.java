package defpackage;

import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.tgnet.TLObject;
public final class q99 {
    public static int X;
    public float A;
    public boolean B;
    public int C;
    public boolean D;
    public int F;
    public int G;
    public boolean H;
    public boolean I;
    public boolean J;
    public final qca K;
    public float O;
    public float P;
    public n99 Q;
    public boolean R;
    public e49 S;
    public float a;
    public int b;
    public int c;
    public float d;
    public float e;
    public float f;
    public float g;
    public boolean h;
    public boolean i;
    public boolean j;
    public int k;
    public int m;
    public int n;
    public int o;
    public boolean p;
    public final float q;
    public int r;
    public final bh0 w;
    public z77 x;
    public wue y;
    public Integer z;
    public static final Paint T = new Paint(1);
    public static final Paint U = new Paint(1);
    public static final Paint V = new Paint(1);
    public static final TextPaint W = new TextPaint(1);
    public static final m99 Y = new Object();
    public static int Z = 1;
    public static final eh7 a0 = new eh7((byte) 23);
    public final ArrayList s = new ArrayList();
    public final ArrayList t = new ArrayList();
    public final HashMap u = new HashMap();
    public final HashMap v = new HashMap();
    public final HashMap E = new HashMap();
    public final ArrayList L = new ArrayList();
    public final RectF M = new RectF();
    public final Rect N = new Rect();
    public final int l = zhf.w0;

    public q99(bh0 bh0Var, qca qcaVar) {
        this.w = bh0Var;
        this.K = qcaVar;
        n(this.y);
        this.q = ViewConfiguration.get(a.b).getScaledTouchSlop();
    }

    public static boolean g(qqc qqcVar, qqc qqcVar2) {
        if ((qqcVar instanceof vqc) && (qqcVar2 instanceof vqc)) {
            return TextUtils.equals(((vqc) qqcVar).emoticon, ((vqc) qqcVar2).emoticon);
        }
        if (!(qqcVar instanceof uqc) || !(qqcVar2 instanceof uqc) || ((uqc) qqcVar).document_id != ((uqc) qqcVar2).document_id) {
            return false;
        }
        return true;
    }

    public static void h(RectF rectF, RectF rectF2, Path path) {
        float f;
        path.rewind();
        float f2 = rectF.left;
        rectF2.set(f2, rectF.top, pm.M(12.0f) + f2, rectF.top + pm.M(12.0f));
        path.arcTo(rectF2, -90.0f, -90.0f, false);
        rectF2.set(rectF.left, rectF.bottom - pm.M(12.0f), rectF.left + pm.M(12.0f), rectF.bottom);
        path.arcTo(rectF2, -180.0f, -90.0f, false);
        if (rectF.height() > pm.M(26.0f)) {
            f = 1.4f;
        } else {
            f = 0.0f;
        }
        float O = rectF.right - pm.O(9.09f);
        float O2 = O - pm.O(0.056f);
        float O3 = pm.O(1.22f) + O;
        float O4 = pm.O(3.07f) + O;
        float O5 = pm.O(2.406f) + O;
        float O6 = pm.O(8.27f + f) + O;
        float O7 = pm.O(8.923f + f) + O;
        float O8 = pm.O(1.753f) + rectF.top;
        float O9 = rectF.bottom - pm.O(1.753f);
        float O10 = pm.O(0.663f) + rectF.top;
        float O11 = rectF.bottom - pm.O(0.663f);
        float f3 = 10.263f + f;
        float O12 = pm.O(f3) + rectF.top;
        float O13 = rectF.bottom - pm.O(f3);
        float f4 = f + 11.333f;
        float O14 = pm.O(f4) + rectF.top;
        float O15 = rectF.bottom - pm.O(f4);
        path.lineTo(O2, rectF.bottom);
        path.cubicTo(O3, rectF.bottom, O5, O11, O4, O9);
        path.lineTo(O6, O13);
        path.cubicTo(O7, O15, O7, O14, O6, O12);
        path.lineTo(O4, O8);
        float f5 = rectF.top;
        path.cubicTo(O5, O10, O3, f5, O2, f5);
        path.close();
    }

    public static long j(TLObject tLObject) {
        if (tLObject instanceof s8d) {
            return ((s8d) tLObject).id;
        }
        if (tLObject instanceof iqb) {
            return ((iqb) tLObject).id;
        }
        return 0L;
    }

    public static void n(wue wueVar) {
        T.setColor(ave.u0(ave.Te, wueVar));
        int u0 = ave.u0(ave.Bi, wueVar);
        TextPaint textPaint = W;
        textPaint.setColor(u0);
        dd8.n(textPaint, pm.M(12.0f));
        V.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
    }

    public final boolean a() {
        ArrayList arrayList;
        ce0 ce0Var;
        int i;
        if (this.x == null) {
            return false;
        }
        HashMap hashMap = this.v;
        hashMap.clear();
        int i2 = 0;
        while (true) {
            arrayList = this.t;
            if (i2 >= arrayList.size()) {
                break;
            }
            ((n99) arrayList.get(i2)).b();
            i2++;
        }
        arrayList.clear();
        hashMap.putAll(this.u);
        int i3 = 0;
        boolean z = false;
        while (true) {
            ArrayList arrayList2 = this.s;
            if (i3 >= arrayList2.size()) {
                break;
            }
            n99 n99Var = (n99) arrayList2.get(i3);
            String str = n99Var.n;
            ly2 ly2Var = n99Var.E;
            n99 n99Var2 = (n99) hashMap.get(str);
            if (n99Var2 != null) {
                hashMap.remove(n99Var.n);
                int i4 = n99Var.w;
                int i5 = n99Var2.w;
                if (i4 == i5 && n99Var.x == n99Var2.x && n99Var.z == n99Var2.z && n99Var.v == n99Var2.v && n99Var.o == n99Var2.o && n99Var.S == null && n99Var2.S == null) {
                    n99Var.b = (byte) 0;
                    i3++;
                } else {
                    n99Var.c = i5;
                    n99Var.d = n99Var2.x;
                    n99Var.e = n99Var2.z;
                    n99Var.h = n99Var2.M;
                    n99Var.f = n99Var2.N;
                    n99Var.g = n99Var2.O;
                    n99Var.b = (byte) 3;
                    int i6 = n99Var.v;
                    int i7 = n99Var2.v;
                    if (i6 != i7 && ly2Var != null) {
                        ly2Var.c(i7, false);
                        ly2Var.c(n99Var.v, true);
                    }
                    if (n99Var.S == null) {
                        if (n99Var2.S != null) {
                            n99Var.p(new ArrayList());
                        }
                    }
                    if (n99Var2.S == null) {
                        n99Var2.p(new ArrayList());
                    }
                    ArrayList arrayList3 = n99Var2.T;
                    ArrayList arrayList4 = n99Var.T;
                    if (arrayList3 != null && arrayList4 != null && arrayList3.size() == arrayList4.size()) {
                        for (int i8 = 0; i8 < arrayList3.size(); i8++) {
                            TLObject tLObject = (TLObject) arrayList3.get(i8);
                            TLObject tLObject2 = (TLObject) arrayList4.get(i8);
                            if (tLObject != null && tLObject2 != null && j(tLObject) == j(tLObject2)) {
                            }
                        }
                    }
                    ce0 ce0Var2 = n99Var.S;
                    if (ce0Var2 != null && (ce0Var = n99Var2.S) != null) {
                        ValueAnimator valueAnimator = ce0Var.f;
                        if (valueAnimator != null) {
                            valueAnimator.cancel();
                            if (ce0Var2.w) {
                                ce0Var2.w = false;
                                ce0Var2.k();
                            }
                        }
                        TLObject[] tLObjectArr = new TLObject[3];
                        int i9 = 0;
                        while (true) {
                            i = this.l;
                            if (i9 >= 3) {
                                break;
                            }
                            tLObjectArr[i9] = ce0Var2.b[i9].h;
                            ce0Var2.j(i9, i, ce0Var.b[i9].h);
                            i9++;
                        }
                        ce0Var2.a(false, true);
                        for (int i10 = 0; i10 < 3; i10++) {
                            ce0Var2.j(i10, i, tLObjectArr[i10]);
                        }
                        ce0Var2.d = true;
                        ce0Var2.a(true, false);
                    }
                }
            } else {
                n99Var.b = (byte) 1;
            }
            z = true;
            i3++;
        }
        if (!hashMap.isEmpty()) {
            arrayList.addAll(hashMap.values());
            for (int i11 = 0; i11 < arrayList.size(); i11++) {
                ((n99) arrayList.get(i11)).k = ((n99) arrayList.get(i11)).m;
                ((n99) arrayList.get(i11)).a();
            }
            z = true;
        }
        if (this.h) {
            float f = this.f;
            if (f != this.b || this.g != this.c) {
                this.i = true;
                this.d = f;
                this.e = this.g;
                z = true;
            }
        }
        if (this.C != this.o) {
            z = true;
        }
        int i12 = this.F;
        if (i12 != this.n) {
            this.j = true;
            this.G = i12;
            return true;
        }
        return z;
    }

    public final void b(p99 p99Var) {
        int i = 0;
        if (p99Var.g == 0) {
            HashMap hashMap = this.E;
            if (hashMap.get(p99Var) == null) {
                ImageReceiver imageReceiver = new ImageReceiver(null);
                imageReceiver.n0(this.w);
                int i2 = X;
                X = i2 + 1;
                imageReceiver.y1 = Integer.toString(i2);
                blb blbVar = (blb) cw6.e0(this.l).r.get(p99Var.f);
                if (blbVar != null) {
                    imageReceiver.b0(tq5.c(blbVar.center_icon), "40_40_nolimit", null, "tgs", blbVar, 1);
                }
                imageReceiver.L(0);
                imageReceiver.H();
                hashMap.put(p99Var, imageReceiver);
                return;
            }
        }
        if (!this.J || p99Var.g == 0) {
            return;
        }
        while (true) {
            ArrayList arrayList = this.s;
            if (i < arrayList.size()) {
                if (p99Var.f(((n99) arrayList.get(i)).q)) {
                    ((n99) arrayList.get(i)).q();
                    return;
                }
                i++;
            } else {
                return;
            }
        }
    }

    public final boolean c(MotionEvent motionEvent) {
        z77 z77Var;
        fac facVar;
        int i = 0;
        if (this.p || (z77Var = this.x) == null || (facVar = z77Var.k) == null || facVar.reactions == null) {
            return false;
        }
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        bh0 bh0Var = this.w;
        float paddingTop = y - bh0Var.getPaddingTop();
        if (bh0Var instanceof wl1) {
            x -= ((wl1) bh0Var).M / 2.0f;
        }
        float f = x - this.b;
        float f2 = paddingTop - this.c;
        if (motionEvent.getAction() == 0) {
            ArrayList arrayList = this.s;
            int size = arrayList.size();
            while (true) {
                if (i >= size) {
                    break;
                } else if (f > ((n99) arrayList.get(i)).w && f < ((n99) arrayList.get(i)).w + ((n99) arrayList.get(i)).z && f2 > ((n99) arrayList.get(i)).x && f2 < ((n99) arrayList.get(i)).x + ((n99) arrayList.get(i)).A) {
                    this.O = motionEvent.getX();
                    this.P = paddingTop;
                    this.Q = (n99) arrayList.get(i);
                    e49 e49Var = this.S;
                    if (e49Var != null) {
                        pm.r(e49Var);
                        this.S = null;
                    }
                    this.Q.X.c(true);
                    e49 e49Var2 = new e49(this, this.Q, (byte) 16);
                    this.S = e49Var2;
                    pm.i3(e49Var2, ViewConfiguration.getLongPressTimeout());
                    this.R = true;
                } else {
                    i++;
                }
            }
        } else if (motionEvent.getAction() == 2) {
            boolean z = this.R;
            float f3 = this.q;
            if ((z && Math.abs(motionEvent.getX() - this.O) > f3) || Math.abs(paddingTop - this.P) > f3) {
                this.R = false;
                n99 n99Var = this.Q;
                if (n99Var != null) {
                    n99Var.X.c(false);
                }
                this.Q = null;
                e49 e49Var3 = this.S;
                if (e49Var3 != null) {
                    pm.r(e49Var3);
                    this.S = null;
                }
            }
        } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            e49 e49Var4 = this.S;
            if (e49Var4 != null) {
                pm.r(e49Var4);
                this.S = null;
            }
            if (this.R && this.Q != null && motionEvent.getAction() == 1) {
                ((yn5) bh0Var).l(this.Q.a, false, motionEvent.getX(), paddingTop);
            }
            this.R = false;
            n99 n99Var2 = this.Q;
            if (n99Var2 != null) {
                n99Var2.X.c(false);
            }
            this.Q = null;
        }
        return this.R;
    }

    public final void d(Canvas canvas, float f, Integer num) {
        float f2;
        float f3;
        float f4;
        boolean z;
        Canvas canvas2 = canvas;
        boolean z2 = this.p;
        ArrayList arrayList = this.t;
        if (!z2 || !arrayList.isEmpty()) {
            float f5 = this.b;
            float f6 = this.c;
            if (this.p) {
                f5 = this.f;
                f6 = this.g;
            } else if (this.i) {
                float f7 = 1.0f - f;
                f5 = (f5 * f) + (this.d * f7);
                f6 = (f6 * f) + (this.e * f7);
            }
            float f8 = f5;
            float f9 = f6;
            int i = 0;
            int i2 = 0;
            while (true) {
                ArrayList arrayList2 = this.s;
                if (i2 >= arrayList2.size()) {
                    break;
                }
                n99 n99Var = (n99) arrayList2.get(i2);
                if (this.z == null && num == null && this.A < 0.5f) {
                    n99Var.c();
                }
                if (!Integer.valueOf(n99Var.q.hashCode()).equals(this.z) && (num == null || n99Var.q.hashCode() == num.intValue())) {
                    canvas2.save();
                    float f10 = n99Var.w;
                    float f11 = n99Var.x;
                    int i3 = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
                    if (i3 != 0 && n99Var.b == 3) {
                        float f12 = 1.0f - f;
                        f10 = (f10 * f) + (n99Var.c * f12);
                        f11 = (f11 * f) + (n99Var.d * f12);
                    }
                    if (i3 != 0 && n99Var.b == 1) {
                        float f13 = (f * 0.5f) + 0.5f;
                        canvas2.scale(f13, f13, (n99Var.z / 2.0f) + f8 + f10, (n99Var.A / 2.0f) + f9 + f11);
                        f2 = f;
                    } else {
                        f2 = 1.0f;
                    }
                    float f14 = f10 + f8;
                    float f15 = f11 + f9;
                    if (n99Var.b == 3) {
                        f3 = f2;
                        f4 = f;
                    } else {
                        f3 = f2;
                        f4 = 1.0f;
                    }
                    if (num != null) {
                        z = true;
                    } else {
                        z = false;
                    }
                    n99Var.d(canvas2, f14, f15, f4, f3, z, this.B, this.A);
                    canvas2.restore();
                }
                i2++;
            }
            while (i < arrayList.size()) {
                n99 n99Var2 = (n99) arrayList.get(i);
                float f16 = 1.0f - f;
                float f17 = (f16 * 0.5f) + 0.5f;
                canvas2.save();
                canvas2.scale(f17, f17, (n99Var2.z / 2.0f) + n99Var2.w + f8, (n99Var2.A / 2.0f) + n99Var2.x + f9);
                ((n99) arrayList.get(i)).d(canvas2, n99Var2.w + f8, n99Var2.x + f9, 1.0f, f16, false, this.B, this.A);
                canvas.restore();
                i++;
                canvas2 = canvas;
            }
        }
    }

    public final void e(Canvas canvas, float f) {
        n99 n99Var;
        boolean z;
        float f2;
        boolean z2 = this.p;
        ArrayList arrayList = this.t;
        if (!z2 || !arrayList.isEmpty()) {
            float f3 = this.b;
            float f4 = this.c;
            float f5 = 1.0f;
            if (this.p) {
                f3 = this.f;
                f4 = this.g;
            } else if (this.i) {
                float f6 = 1.0f - f;
                f3 = (f3 * f) + (this.d * f6);
                f4 = (f4 * f) + (this.e * f6);
            }
            int i = 0;
            boolean z3 = false;
            while (true) {
                ArrayList arrayList2 = this.s;
                if (i >= arrayList2.size()) {
                    break;
                }
                n99 n99Var2 = (n99) arrayList2.get(i);
                if (!n99Var2.l) {
                    f2 = f5;
                } else {
                    canvas.save();
                    float f7 = n99Var2.w;
                    float f8 = n99Var2.x;
                    int i2 = (f > f5 ? 1 : (f == f5 ? 0 : -1));
                    if (i2 != 0) {
                        f2 = f5;
                        if (n99Var2.b == 3) {
                            float f9 = f2 - f;
                            f7 = (f7 * f) + (n99Var2.c * f9);
                            f8 = (f8 * f) + (n99Var2.d * f9);
                        }
                    } else {
                        f2 = f5;
                    }
                    if (i2 != 0 && n99Var2.b == 1) {
                        float f10 = (f * 0.5f) + 0.5f;
                        canvas.scale(f10, f10, (n99Var2.z / 2.0f) + f3 + f7, (n99Var2.A / 2.0f) + f4 + f8);
                    }
                    if (!z3 && !n99Var2.f(canvas, f7 + f3, f8 + f4)) {
                        z3 = false;
                    } else {
                        z3 = true;
                    }
                    canvas.restore();
                }
                i++;
                f5 = f2;
            }
            float f11 = f5;
            for (int i3 = 0; i3 < arrayList.size(); i3++) {
                if (((n99) arrayList.get(i3)).l) {
                    float f12 = ((f11 - f) * 0.5f) + 0.5f;
                    canvas.save();
                    canvas.scale(f12, f12, (n99Var.z / 2.0f) + n99Var.w + f3, (n99Var.A / 2.0f) + n99Var.x + f4);
                    if (!z3 && !((n99) arrayList.get(i3)).f(canvas, n99Var.w + f3, n99Var.x + f4)) {
                        z = false;
                    } else {
                        z = true;
                    }
                    canvas.restore();
                    z3 = z;
                }
            }
        }
    }

    public final void f(st1 st1Var, Canvas canvas, int i, Integer num) {
        int i2;
        if (!this.p || !this.t.isEmpty()) {
            int i3 = 0;
            while (true) {
                ArrayList arrayList = this.s;
                if (i3 < arrayList.size()) {
                    n99 n99Var = (n99) arrayList.get(i3);
                    if (num != null && n99Var.q.hashCode() == num.intValue()) {
                        RectF rectF = pm.P;
                        rectF.set(n99Var.s);
                        float M = pm.M(140.0f);
                        float M2 = pm.M(14.0f);
                        bh0 bh0Var = this.w;
                        if (bh0Var instanceof hc2) {
                            i2 = ((hc2) bh0Var).getParentWidth();
                        } else {
                            i2 = pm.q.x;
                        }
                        float i4 = Utilities.i(rectF.left - pm.M(12.0f), (i2 - M) - pm.M(24.0f), pm.M(24.0f));
                        float f = rectF.top - M2;
                        float f2 = i;
                        float f3 = f + f2;
                        RectF rectF2 = this.M;
                        rectF2.set(i4, (f - M) + f2, M + i4, f3);
                        float interpolation = t43.h.getInterpolation(this.A);
                        pm.Z1(interpolation, rectF, rectF2, rectF2);
                        int i5 = n99Var.U;
                        p99 p99Var = n99Var.r;
                        View view = n99Var.V;
                        if (n99Var.e0 == null && n99Var.f0 == null) {
                            if (view != null && (view.getParent() instanceof View)) {
                                view = (View) view.getParent();
                            }
                            if (n99Var.q != null && !p99Var.a) {
                                if (p99Var.f != null) {
                                    blb blbVar = (blb) cw6.e0(i5).r.get(p99Var.f);
                                    if (blbVar != null && blbVar.activate_animation != null) {
                                        ijb f4 = lr3.f(blbVar.static_icon, ave.U6, 1.0f, null);
                                        ImageReceiver imageReceiver = new ImageReceiver(view);
                                        n99Var.e0 = imageReceiver;
                                        imageReceiver.k0(7);
                                        n99Var.e0.H();
                                        n99Var.e0.o0(pm.M(14.0f));
                                        ImageReceiver imageReceiver2 = n99Var.e0;
                                        imageReceiver2.y0 = true;
                                        imageReceiver2.x0 = true;
                                        imageReceiver2.L(1);
                                        ImageReceiver imageReceiver3 = n99Var.e0;
                                        imageReceiver3.A0 = true;
                                        imageReceiver3.b0(tq5.c(blbVar.activate_animation), "140_140", f4, null, blbVar, 1);
                                    }
                                } else if (p99Var.g != 0) {
                                    en enVar = new en(24, i5, p99Var.g);
                                    n99Var.f0 = enVar;
                                    enVar.b(view);
                                }
                            }
                        }
                        this.N.set((int) rectF2.left, (int) rectF2.top, (int) rectF2.right, (int) rectF2.bottom);
                        if (interpolation > 0.0f) {
                            ImageReceiver imageReceiver4 = n99Var.e0;
                            if (imageReceiver4 != null) {
                                imageReceiver4.i0(rectF2);
                                n99Var.e0.setAlpha(interpolation);
                                n99Var.e0.g(canvas);
                            } else {
                                en enVar2 = n99Var.f0;
                                if (enVar2 != null) {
                                    enVar2.setBounds((int) rectF2.left, (int) rectF2.top, (int) rectF2.right, (int) rectF2.bottom);
                                    n99Var.f0.setAlpha((int) (interpolation * 255.0f));
                                    n99Var.f0.draw(canvas);
                                }
                            }
                            st1Var.invalidate();
                        }
                    }
                    i3++;
                } else {
                    return;
                }
            }
        }
    }

    public final float i(float f) {
        if (this.j) {
            float f2 = 1.0f - f;
            return (this.n * f) + (f2 * this.G);
        }
        return this.n;
    }

    public final n99 k(p99 p99Var) {
        String l;
        if (p99Var.a) {
            l = "stars";
        } else {
            String str = p99Var.f;
            if (str != null) {
                l = str;
            } else {
                l = Long.toString(p99Var.g);
            }
        }
        return l(l);
    }

    public final n99 l(String str) {
        return (n99) this.u.get(str);
    }

    public final boolean m() {
        if (this.I) {
            if ((!this.p || !this.t.isEmpty()) && a3i.e(8200) && a3i.e(131072)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void o(int i, int i2) {
        int M;
        ArrayList arrayList;
        float f;
        float f2;
        int i3;
        boolean z;
        float f3;
        int i4;
        int i5;
        float f4;
        int i6;
        float f5;
        int i7;
        this.m = 0;
        this.o = 0;
        this.k = 0;
        this.n = 0;
        if (this.p) {
            return;
        }
        ArrayList arrayList2 = this.L;
        arrayList2.clear();
        bh0 bh0Var = this.w;
        boolean z2 = bh0Var instanceof hc2;
        float f6 = 26.0f;
        if (z2) {
            M = ((hc2) bh0Var).getReactionHeight();
        } else {
            M = pm.M(26.0f);
        }
        int i8 = 0;
        int i9 = 0;
        int i10 = 0;
        int i11 = 0;
        int i12 = 0;
        while (true) {
            arrayList = this.s;
            f = f6;
            if (i8 >= arrayList.size()) {
                break;
            }
            n99 n99Var = (n99) arrayList.get(i8);
            n99Var.getClass();
            wo woVar = n99Var.F;
            ly2 ly2Var = n99Var.E;
            bh0 bh0Var2 = bh0Var;
            if (n99Var.R) {
                n99Var.z = pm.M(42.0f);
                n99Var.A = pm.M(f);
                if (n99Var.t) {
                    n99Var.z = (int) (woVar.d + pm.M(8.0f) + n99Var.z);
                } else if (ly2Var != null && n99Var.v > 1) {
                    z = z2;
                    n99Var.z = dd8.v(8.0f, (int) Math.ceil(ly2Var.l), n99Var.z);
                    i4 = i8;
                    i5 = i9;
                }
                z = z2;
                i4 = i8;
                i5 = i9;
            } else {
                z = z2;
                int M2 = pm.M(20.0f) + pm.M(8.0f);
                if (n99Var.C != null) {
                    f3 = 6.0f;
                } else {
                    f3 = 4.0f;
                }
                n99Var.z = pm.M(f3) + M2;
                if (n99Var.S != null && n99Var.T.size() > 0) {
                    n99Var.T.size();
                    if (n99Var.T.size() > 1) {
                        i6 = n99Var.T.size() - 1;
                    } else {
                        i6 = 0;
                    }
                    int M3 = pm.M(2.0f);
                    n99Var.z = (int) ((i6 * pm.M(20.0f) * 0.8f) + pm.M(20.0f) + M3 + pm.M(1.0f) + n99Var.z);
                    n99Var.S.o = M;
                } else if (n99Var.t) {
                    n99Var.z = (int) (woVar.d + pm.M(8.0f) + n99Var.z);
                } else {
                    int ceil = (int) Math.ceil(ly2Var.l);
                    int i13 = n99Var.z;
                    if (ceil > 0) {
                        i4 = i8;
                        i5 = i9;
                        int ceil2 = (int) Math.ceil(ly2Var.l);
                        if (z && ((hc2) bh0Var2).F2()) {
                            f4 = 9.0f;
                        } else {
                            f4 = 8.0f;
                        }
                        n99Var.z = dd8.v(f4, ceil2, i13);
                    } else {
                        i4 = i8;
                        i5 = i9;
                        n99Var.z = i13 - pm.M(1.0f);
                    }
                    n99Var.A = M;
                    ly2Var.d(M, pm.M(100.0f));
                }
                i4 = i8;
                i5 = i9;
                n99Var.A = M;
                ly2Var.d(M, pm.M(100.0f));
            }
            if (i5 + n99Var.z > i) {
                arrayList2.add(Integer.valueOf(i5));
                f5 = 4.0f;
                i11 = dd8.v(4.0f, n99Var.A, i11);
                i12++;
                i7 = 0;
            } else {
                f5 = 4.0f;
                i7 = i5;
            }
            n99Var.w = i7;
            n99Var.x = i11;
            n99Var.y = i12;
            i9 = dd8.v(f5, n99Var.z, i7);
            if (i9 > i10) {
                i10 = i9;
            }
            i8 = i4 + 1;
            f6 = f;
            bh0Var = bh0Var2;
            z2 = z;
        }
        int i14 = i9;
        arrayList2.add(Integer.valueOf(i14));
        if (i2 == 5 && !arrayList.isEmpty()) {
            int i15 = ((n99) arrayList.get(0)).x;
            int i16 = 0;
            for (int i17 = 0; i17 < arrayList.size(); i17++) {
                if (((n99) arrayList.get(i17)).x != i15) {
                    int i18 = i17 - 1;
                    int i19 = i - (((n99) arrayList.get(i18)).w + ((n99) arrayList.get(i18)).z);
                    while (i16 < i17) {
                        ((n99) arrayList.get(i16)).w += i19;
                        i16++;
                    }
                    i16 = i17;
                }
            }
            int size = arrayList.size() - 1;
            int i20 = i - (((n99) arrayList.get(size)).w + ((n99) arrayList.get(size)).z);
            while (i16 <= size) {
                ((n99) arrayList.get(i16)).w += i20;
                i16++;
            }
        } else if (i2 == 1 && !arrayList.isEmpty()) {
            for (int i21 = 0; i21 < arrayList.size(); i21++) {
                n99 n99Var2 = (n99) arrayList.get(i21);
                int i22 = n99Var2.y;
                if (i22 >= 0 && i22 < arrayList2.size()) {
                    f2 = ((Integer) arrayList2.get(n99Var2.y)).intValue();
                } else {
                    f2 = 0.0f;
                }
                n99Var2.w = (int) vp1.x(i, f2, 2.0f, n99Var2.w);
            }
        }
        this.r = i14;
        if (i2 != 5 && i2 != 1) {
            this.o = i10;
        } else {
            this.o = i;
        }
        if (arrayList.size() == 0) {
            i3 = 0;
        } else if (((n99) arrayList.get(0)).R) {
            i3 = pm.M(f);
        } else {
            i3 = M;
        }
        this.m = i11 + i3;
        this.a = 0.0f;
    }

    public final void p() {
        int i = 0;
        this.D = false;
        while (true) {
            ArrayList arrayList = this.s;
            if (i >= arrayList.size()) {
                break;
            }
            ((n99) arrayList.get(i)).b();
            i++;
        }
        HashMap hashMap = this.E;
        if (!hashMap.isEmpty()) {
            for (ImageReceiver imageReceiver : hashMap.values()) {
                imageReceiver.J();
            }
        }
        hashMap.clear();
    }

    public final void q() {
        HashMap hashMap = this.u;
        hashMap.clear();
        int i = 0;
        while (true) {
            ArrayList arrayList = this.s;
            if (i < arrayList.size()) {
                hashMap.put(((n99) arrayList.get(i)).n, (n99) arrayList.get(i));
                i++;
            } else {
                this.h = !this.p;
                this.f = this.b;
                this.g = this.c;
                this.C = this.o;
                this.F = this.n;
                return;
            }
        }
    }

    public final void r(defpackage.z77 r21, boolean r22, defpackage.wue r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.q99.r(z77, boolean, wue):void");
    }
}
