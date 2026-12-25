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
import org.telegram.tgnet.TLRPC;
public final class ql9 {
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
    public final oqa K;
    public float O;
    public float P;
    public nl9 Q;
    public boolean R;
    public jg9 S;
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
    public final di0 w;
    public qh7 x;
    public z6c y;
    public Integer z;
    public static final Paint T = new Paint(1);
    public static final Paint U = new Paint(1);
    public static final Paint V = new Paint(1);
    public static final TextPaint W = new TextPaint(1);
    public static final ml9 Y = new Object();
    public static int Z = 1;
    public static final iv7 a0 = new iv7((byte) 19);
    public final ArrayList s = new ArrayList();
    public final ArrayList t = new ArrayList();
    public final HashMap u = new HashMap();
    public final HashMap v = new HashMap();
    public final HashMap E = new HashMap();
    public final ArrayList L = new ArrayList();
    public final RectF M = new RectF();
    public final Rect N = new Rect();
    public final int l = yuc.w0;

    public ql9(di0 di0Var, oqa oqaVar) {
        this.w = di0Var;
        this.K = oqaVar;
        n(this.y);
        this.q = ViewConfiguration.get(a.b).getScaledTouchSlop();
    }

    public static boolean g(TLRPC.Reaction reaction, TLRPC.Reaction reaction2) {
        if ((reaction instanceof TLRPC.TL_reactionEmoji) && (reaction2 instanceof TLRPC.TL_reactionEmoji)) {
            return TextUtils.equals(((TLRPC.TL_reactionEmoji) reaction).emoticon, ((TLRPC.TL_reactionEmoji) reaction2).emoticon);
        }
        if (!(reaction instanceof TLRPC.TL_reactionCustomEmoji) || !(reaction2 instanceof TLRPC.TL_reactionCustomEmoji) || ((TLRPC.TL_reactionCustomEmoji) reaction).document_id != ((TLRPC.TL_reactionCustomEmoji) reaction2).document_id) {
            return false;
        }
        return true;
    }

    public static void h(RectF rectF, RectF rectF2, Path path) {
        float f;
        path.rewind();
        float f2 = rectF.left;
        rectF2.set(f2, rectF.top, cn.M(12.0f) + f2, rectF.top + cn.M(12.0f));
        path.arcTo(rectF2, -90.0f, -90.0f, false);
        rectF2.set(rectF.left, rectF.bottom - cn.M(12.0f), rectF.left + cn.M(12.0f), rectF.bottom);
        path.arcTo(rectF2, -180.0f, -90.0f, false);
        if (rectF.height() > cn.M(26.0f)) {
            f = 1.4f;
        } else {
            f = 0.0f;
        }
        float O = rectF.right - cn.O(9.09f);
        float O2 = O - cn.O(0.056f);
        float O3 = cn.O(1.22f) + O;
        float O4 = cn.O(3.07f) + O;
        float O5 = cn.O(2.406f) + O;
        float O6 = cn.O(8.27f + f) + O;
        float O7 = cn.O(8.923f + f) + O;
        float O8 = cn.O(1.753f) + rectF.top;
        float O9 = rectF.bottom - cn.O(1.753f);
        float O10 = cn.O(0.663f) + rectF.top;
        float O11 = rectF.bottom - cn.O(0.663f);
        float f3 = 10.263f + f;
        float O12 = cn.O(f3) + rectF.top;
        float O13 = rectF.bottom - cn.O(f3);
        float f4 = f + 11.333f;
        float O14 = cn.O(f4) + rectF.top;
        float O15 = rectF.bottom - cn.O(f4);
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
        if (tLObject instanceof TLRPC.User) {
            return ((TLRPC.User) tLObject).id;
        }
        if (tLObject instanceof TLRPC.Chat) {
            return ((TLRPC.Chat) tLObject).id;
        }
        return 0L;
    }

    public static void n(z6c z6cVar) {
        T.setColor(d7c.u0(d7c.Te, z6cVar));
        int u0 = d7c.u0(d7c.Bi, z6cVar);
        TextPaint textPaint = W;
        textPaint.setColor(u0);
        hd9.o(textPaint, cn.M(12.0f));
        V.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
    }

    public final boolean a() {
        ArrayList arrayList;
        cf0 cf0Var;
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
            ((nl9) arrayList.get(i2)).b();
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
            nl9 nl9Var = (nl9) arrayList2.get(i3);
            String str = nl9Var.n;
            z23 z23Var = nl9Var.E;
            nl9 nl9Var2 = (nl9) hashMap.get(str);
            if (nl9Var2 != null) {
                hashMap.remove(nl9Var.n);
                int i4 = nl9Var.w;
                int i5 = nl9Var2.w;
                if (i4 == i5 && nl9Var.x == nl9Var2.x && nl9Var.z == nl9Var2.z && nl9Var.v == nl9Var2.v && nl9Var.o == nl9Var2.o && nl9Var.S == null && nl9Var2.S == null) {
                    nl9Var.b = (byte) 0;
                    i3++;
                } else {
                    nl9Var.c = i5;
                    nl9Var.d = nl9Var2.x;
                    nl9Var.e = nl9Var2.z;
                    nl9Var.h = nl9Var2.M;
                    nl9Var.f = nl9Var2.N;
                    nl9Var.g = nl9Var2.O;
                    nl9Var.b = (byte) 3;
                    int i6 = nl9Var.v;
                    int i7 = nl9Var2.v;
                    if (i6 != i7 && z23Var != null) {
                        z23Var.c(i7, false);
                        z23Var.c(nl9Var.v, true);
                    }
                    if (nl9Var.S == null) {
                        if (nl9Var2.S != null) {
                            nl9Var.p(new ArrayList());
                        }
                    }
                    if (nl9Var2.S == null) {
                        nl9Var2.p(new ArrayList());
                    }
                    ArrayList arrayList3 = nl9Var2.T;
                    ArrayList arrayList4 = nl9Var.T;
                    if (arrayList3 != null && arrayList4 != null && arrayList3.size() == arrayList4.size()) {
                        for (int i8 = 0; i8 < arrayList3.size(); i8++) {
                            TLObject tLObject = (TLObject) arrayList3.get(i8);
                            TLObject tLObject2 = (TLObject) arrayList4.get(i8);
                            if (tLObject != null && tLObject2 != null && j(tLObject) == j(tLObject2)) {
                            }
                        }
                    }
                    cf0 cf0Var2 = nl9Var.S;
                    if (cf0Var2 != null && (cf0Var = nl9Var2.S) != null) {
                        ValueAnimator valueAnimator = cf0Var.f;
                        if (valueAnimator != null) {
                            valueAnimator.cancel();
                            if (cf0Var2.w) {
                                cf0Var2.w = false;
                                cf0Var2.k();
                            }
                        }
                        TLObject[] tLObjectArr = new TLObject[3];
                        int i9 = 0;
                        while (true) {
                            i = this.l;
                            if (i9 >= 3) {
                                break;
                            }
                            tLObjectArr[i9] = cf0Var2.b[i9].h;
                            cf0Var2.j(i9, i, cf0Var.b[i9].h);
                            i9++;
                        }
                        cf0Var2.a(false, true);
                        for (int i10 = 0; i10 < 3; i10++) {
                            cf0Var2.j(i10, i, tLObjectArr[i10]);
                        }
                        cf0Var2.d = true;
                        cf0Var2.a(true, false);
                    }
                }
            } else {
                nl9Var.b = (byte) 1;
            }
            z = true;
            i3++;
        }
        if (!hashMap.isEmpty()) {
            arrayList.addAll(hashMap.values());
            for (int i11 = 0; i11 < arrayList.size(); i11++) {
                ((nl9) arrayList.get(i11)).k = ((nl9) arrayList.get(i11)).m;
                ((nl9) arrayList.get(i11)).a();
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

    public final void b(pl9 pl9Var) {
        int i = 0;
        if (pl9Var.g == 0) {
            HashMap hashMap = this.E;
            if (hashMap.get(pl9Var) == null) {
                ImageReceiver imageReceiver = new ImageReceiver(null);
                imageReceiver.o0(this.w);
                int i2 = X;
                X = i2 + 1;
                imageReceiver.y1 = Integer.toString(i2);
                TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) i57.e0(this.l).r.get(pl9Var.f);
                if (tL_availableReaction != null) {
                    imageReceiver.c0(tz5.b(tL_availableReaction.center_icon), "40_40_nolimit", null, "tgs", tL_availableReaction, 1);
                }
                imageReceiver.L(0);
                imageReceiver.H();
                hashMap.put(pl9Var, imageReceiver);
                return;
            }
        }
        if (!this.J || pl9Var.g == 0) {
            return;
        }
        while (true) {
            ArrayList arrayList = this.s;
            if (i < arrayList.size()) {
                if (pl9Var.f(((nl9) arrayList.get(i)).q)) {
                    ((nl9) arrayList.get(i)).q();
                    return;
                }
                i++;
            } else {
                return;
            }
        }
    }

    public final boolean c(MotionEvent motionEvent) {
        qh7 qh7Var;
        TLRPC.Message message;
        int i = 0;
        if (this.p || (qh7Var = this.x) == null || (message = qh7Var.k) == null || message.reactions == null) {
            return false;
        }
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        di0 di0Var = this.w;
        float paddingTop = y - di0Var.getPaddingTop();
        if (di0Var instanceof do1) {
            x -= ((do1) di0Var).M / 2.0f;
        }
        float f = x - this.b;
        float f2 = paddingTop - this.c;
        if (motionEvent.getAction() == 0) {
            ArrayList arrayList = this.s;
            int size = arrayList.size();
            while (true) {
                if (i >= size) {
                    break;
                } else if (f > ((nl9) arrayList.get(i)).w && f < ((nl9) arrayList.get(i)).w + ((nl9) arrayList.get(i)).z && f2 > ((nl9) arrayList.get(i)).x && f2 < ((nl9) arrayList.get(i)).x + ((nl9) arrayList.get(i)).A) {
                    this.O = motionEvent.getX();
                    this.P = paddingTop;
                    this.Q = (nl9) arrayList.get(i);
                    jg9 jg9Var = this.S;
                    if (jg9Var != null) {
                        cn.r(jg9Var);
                        this.S = null;
                    }
                    this.Q.X.c(true);
                    jg9 jg9Var2 = new jg9(this, this.Q, (byte) 11);
                    this.S = jg9Var2;
                    cn.h3(jg9Var2, ViewConfiguration.getLongPressTimeout());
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
                nl9 nl9Var = this.Q;
                if (nl9Var != null) {
                    nl9Var.X.c(false);
                }
                this.Q = null;
                jg9 jg9Var3 = this.S;
                if (jg9Var3 != null) {
                    cn.r(jg9Var3);
                    this.S = null;
                }
            }
        } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            jg9 jg9Var4 = this.S;
            if (jg9Var4 != null) {
                cn.r(jg9Var4);
                this.S = null;
            }
            if (this.R && this.Q != null && motionEvent.getAction() == 1) {
                ((ww5) di0Var).c(this.Q.a, false, motionEvent.getX(), paddingTop);
            }
            this.R = false;
            nl9 nl9Var2 = this.Q;
            if (nl9Var2 != null) {
                nl9Var2.X.c(false);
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
                nl9 nl9Var = (nl9) arrayList2.get(i2);
                if (this.z == null && num == null && this.A < 0.5f) {
                    nl9Var.c();
                }
                if (!Integer.valueOf(nl9Var.q.hashCode()).equals(this.z) && (num == null || nl9Var.q.hashCode() == num.intValue())) {
                    canvas2.save();
                    float f10 = nl9Var.w;
                    float f11 = nl9Var.x;
                    int i3 = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
                    if (i3 != 0 && nl9Var.b == 3) {
                        float f12 = 1.0f - f;
                        f10 = (f10 * f) + (nl9Var.c * f12);
                        f11 = (f11 * f) + (nl9Var.d * f12);
                    }
                    if (i3 != 0 && nl9Var.b == 1) {
                        float f13 = (f * 0.5f) + 0.5f;
                        canvas2.scale(f13, f13, (nl9Var.z / 2.0f) + f8 + f10, (nl9Var.A / 2.0f) + f9 + f11);
                        f2 = f;
                    } else {
                        f2 = 1.0f;
                    }
                    float f14 = f10 + f8;
                    float f15 = f11 + f9;
                    if (nl9Var.b == 3) {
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
                    nl9Var.d(canvas2, f14, f15, f4, f3, z, this.B, this.A);
                    canvas2.restore();
                }
                i2++;
            }
            while (i < arrayList.size()) {
                nl9 nl9Var2 = (nl9) arrayList.get(i);
                float f16 = 1.0f - f;
                float f17 = (f16 * 0.5f) + 0.5f;
                canvas2.save();
                canvas2.scale(f17, f17, (nl9Var2.z / 2.0f) + nl9Var2.w + f8, (nl9Var2.A / 2.0f) + nl9Var2.x + f9);
                ((nl9) arrayList.get(i)).d(canvas2, nl9Var2.w + f8, nl9Var2.x + f9, 1.0f, f16, false, this.B, this.A);
                canvas.restore();
                i++;
                canvas2 = canvas;
            }
        }
    }

    public final void e(Canvas canvas, float f) {
        nl9 nl9Var;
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
                nl9 nl9Var2 = (nl9) arrayList2.get(i);
                if (!nl9Var2.l) {
                    f2 = f5;
                } else {
                    canvas.save();
                    float f7 = nl9Var2.w;
                    float f8 = nl9Var2.x;
                    int i2 = (f > f5 ? 1 : (f == f5 ? 0 : -1));
                    if (i2 != 0) {
                        f2 = f5;
                        if (nl9Var2.b == 3) {
                            float f9 = f2 - f;
                            f7 = (f7 * f) + (nl9Var2.c * f9);
                            f8 = (f8 * f) + (nl9Var2.d * f9);
                        }
                    } else {
                        f2 = f5;
                    }
                    if (i2 != 0 && nl9Var2.b == 1) {
                        float f10 = (f * 0.5f) + 0.5f;
                        canvas.scale(f10, f10, (nl9Var2.z / 2.0f) + f3 + f7, (nl9Var2.A / 2.0f) + f4 + f8);
                    }
                    if (!z3 && !nl9Var2.f(canvas, f7 + f3, f8 + f4)) {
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
                if (((nl9) arrayList.get(i3)).l) {
                    float f12 = ((f11 - f) * 0.5f) + 0.5f;
                    canvas.save();
                    canvas.scale(f12, f12, (nl9Var.z / 2.0f) + nl9Var.w + f3, (nl9Var.A / 2.0f) + nl9Var.x + f4);
                    if (!z3 && !((nl9) arrayList.get(i3)).f(canvas, nl9Var.w + f3, nl9Var.x + f4)) {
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

    public final void f(jw1 jw1Var, Canvas canvas, int i, Integer num) {
        int i2;
        if (!this.p || !this.t.isEmpty()) {
            int i3 = 0;
            while (true) {
                ArrayList arrayList = this.s;
                if (i3 < arrayList.size()) {
                    nl9 nl9Var = (nl9) arrayList.get(i3);
                    if (num != null && nl9Var.q.hashCode() == num.intValue()) {
                        RectF rectF = cn.P;
                        rectF.set(nl9Var.s);
                        float M = cn.M(140.0f);
                        float M2 = cn.M(14.0f);
                        di0 di0Var = this.w;
                        if (di0Var instanceof dg2) {
                            i2 = ((dg2) di0Var).getParentWidth();
                        } else {
                            i2 = cn.q.x;
                        }
                        float i4 = Utilities.i(rectF.left - cn.M(12.0f), (i2 - M) - cn.M(24.0f), cn.M(24.0f));
                        float f = rectF.top - M2;
                        float f2 = i;
                        float f3 = f + f2;
                        RectF rectF2 = this.M;
                        rectF2.set(i4, (f - M) + f2, M + i4, f3);
                        float interpolation = k93.h.getInterpolation(this.A);
                        cn.Z1(interpolation, rectF, rectF2, rectF2);
                        int i5 = nl9Var.U;
                        pl9 pl9Var = nl9Var.r;
                        View view = nl9Var.V;
                        if (nl9Var.e0 == null && nl9Var.f0 == null) {
                            if (view != null && (view.getParent() instanceof View)) {
                                view = (View) view.getParent();
                            }
                            if (nl9Var.q != null && !pl9Var.a) {
                                if (pl9Var.f != null) {
                                    TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) i57.e0(i5).r.get(pl9Var.f);
                                    if (tL_availableReaction != null && tL_availableReaction.activate_animation != null) {
                                        jzb f4 = fw3.f(tL_availableReaction.static_icon, d7c.U6, 1.0f, null);
                                        ImageReceiver imageReceiver = new ImageReceiver(view);
                                        nl9Var.e0 = imageReceiver;
                                        imageReceiver.l0(7);
                                        nl9Var.e0.H();
                                        nl9Var.e0.p0(cn.M(14.0f));
                                        ImageReceiver imageReceiver2 = nl9Var.e0;
                                        imageReceiver2.y0 = true;
                                        imageReceiver2.x0 = true;
                                        imageReceiver2.L(1);
                                        ImageReceiver imageReceiver3 = nl9Var.e0;
                                        imageReceiver3.A0 = true;
                                        imageReceiver3.c0(tz5.b(tL_availableReaction.activate_animation), "140_140", f4, null, tL_availableReaction, 1);
                                    }
                                } else if (pl9Var.g != 0) {
                                    rn rnVar = new rn(24, i5, pl9Var.g);
                                    nl9Var.f0 = rnVar;
                                    rnVar.b(view);
                                }
                            }
                        }
                        this.N.set((int) rectF2.left, (int) rectF2.top, (int) rectF2.right, (int) rectF2.bottom);
                        if (interpolation > 0.0f) {
                            ImageReceiver imageReceiver4 = nl9Var.e0;
                            if (imageReceiver4 != null) {
                                imageReceiver4.j0(rectF2);
                                nl9Var.e0.setAlpha(interpolation);
                                nl9Var.e0.g(canvas);
                            } else {
                                rn rnVar2 = nl9Var.f0;
                                if (rnVar2 != null) {
                                    rnVar2.setBounds((int) rectF2.left, (int) rectF2.top, (int) rectF2.right, (int) rectF2.bottom);
                                    nl9Var.f0.setAlpha((int) (interpolation * 255.0f));
                                    nl9Var.f0.draw(canvas);
                                }
                            }
                            jw1Var.invalidate();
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

    public final nl9 k(pl9 pl9Var) {
        String l;
        if (pl9Var.a) {
            l = "stars";
        } else {
            String str = pl9Var.f;
            if (str != null) {
                l = str;
            } else {
                l = Long.toString(pl9Var.g);
            }
        }
        return l(l);
    }

    public final nl9 l(String str) {
        return (nl9) this.u.get(str);
    }

    public final boolean m() {
        if (this.I) {
            if ((!this.p || !this.t.isEmpty()) && ml6.e(8200) && ml6.e(131072)) {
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
        di0 di0Var = this.w;
        boolean z2 = di0Var instanceof dg2;
        float f6 = 26.0f;
        if (z2) {
            M = ((dg2) di0Var).getReactionHeight();
        } else {
            M = cn.M(26.0f);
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
            nl9 nl9Var = (nl9) arrayList.get(i8);
            nl9Var.getClass();
            jp jpVar = nl9Var.F;
            z23 z23Var = nl9Var.E;
            di0 di0Var2 = di0Var;
            if (nl9Var.R) {
                nl9Var.z = cn.M(42.0f);
                nl9Var.A = cn.M(f);
                if (nl9Var.t) {
                    nl9Var.z = (int) (jpVar.d + cn.M(8.0f) + nl9Var.z);
                } else if (z23Var != null && nl9Var.v > 1) {
                    z = z2;
                    nl9Var.z = hd9.v(8.0f, (int) Math.ceil(z23Var.l), nl9Var.z);
                    i4 = i8;
                    i5 = i9;
                }
                z = z2;
                i4 = i8;
                i5 = i9;
            } else {
                z = z2;
                int M2 = cn.M(20.0f) + cn.M(8.0f);
                if (nl9Var.C != null) {
                    f3 = 6.0f;
                } else {
                    f3 = 4.0f;
                }
                nl9Var.z = cn.M(f3) + M2;
                if (nl9Var.S != null && nl9Var.T.size() > 0) {
                    nl9Var.T.size();
                    if (nl9Var.T.size() > 1) {
                        i6 = nl9Var.T.size() - 1;
                    } else {
                        i6 = 0;
                    }
                    int M3 = cn.M(2.0f);
                    nl9Var.z = (int) ((i6 * cn.M(20.0f) * 0.8f) + cn.M(20.0f) + M3 + cn.M(1.0f) + nl9Var.z);
                    nl9Var.S.o = M;
                } else if (nl9Var.t) {
                    nl9Var.z = (int) (jpVar.d + cn.M(8.0f) + nl9Var.z);
                } else {
                    int ceil = (int) Math.ceil(z23Var.l);
                    int i13 = nl9Var.z;
                    if (ceil > 0) {
                        i4 = i8;
                        i5 = i9;
                        int ceil2 = (int) Math.ceil(z23Var.l);
                        if (z && ((dg2) di0Var2).C2()) {
                            f4 = 9.0f;
                        } else {
                            f4 = 8.0f;
                        }
                        nl9Var.z = hd9.v(f4, ceil2, i13);
                    } else {
                        i4 = i8;
                        i5 = i9;
                        nl9Var.z = i13 - cn.M(1.0f);
                    }
                    nl9Var.A = M;
                    z23Var.d(M, cn.M(100.0f));
                }
                i4 = i8;
                i5 = i9;
                nl9Var.A = M;
                z23Var.d(M, cn.M(100.0f));
            }
            if (i5 + nl9Var.z > i) {
                arrayList2.add(Integer.valueOf(i5));
                f5 = 4.0f;
                i11 = hd9.v(4.0f, nl9Var.A, i11);
                i12++;
                i7 = 0;
            } else {
                f5 = 4.0f;
                i7 = i5;
            }
            nl9Var.w = i7;
            nl9Var.x = i11;
            nl9Var.y = i12;
            i9 = hd9.v(f5, nl9Var.z, i7);
            if (i9 > i10) {
                i10 = i9;
            }
            i8 = i4 + 1;
            f6 = f;
            di0Var = di0Var2;
            z2 = z;
        }
        int i14 = i9;
        arrayList2.add(Integer.valueOf(i14));
        if (i2 == 5 && !arrayList.isEmpty()) {
            int i15 = ((nl9) arrayList.get(0)).x;
            int i16 = 0;
            for (int i17 = 0; i17 < arrayList.size(); i17++) {
                if (((nl9) arrayList.get(i17)).x != i15) {
                    int i18 = i17 - 1;
                    int i19 = i - (((nl9) arrayList.get(i18)).w + ((nl9) arrayList.get(i18)).z);
                    while (i16 < i17) {
                        ((nl9) arrayList.get(i16)).w += i19;
                        i16++;
                    }
                    i16 = i17;
                }
            }
            int size = arrayList.size() - 1;
            int i20 = i - (((nl9) arrayList.get(size)).w + ((nl9) arrayList.get(size)).z);
            while (i16 <= size) {
                ((nl9) arrayList.get(i16)).w += i20;
                i16++;
            }
        } else if (i2 == 1 && !arrayList.isEmpty()) {
            for (int i21 = 0; i21 < arrayList.size(); i21++) {
                nl9 nl9Var2 = (nl9) arrayList.get(i21);
                int i22 = nl9Var2.y;
                if (i22 >= 0 && i22 < arrayList2.size()) {
                    f2 = ((Integer) arrayList2.get(nl9Var2.y)).intValue();
                } else {
                    f2 = 0.0f;
                }
                nl9Var2.w = (int) bs1.x(i, f2, 2.0f, nl9Var2.w);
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
        } else if (((nl9) arrayList.get(0)).R) {
            i3 = cn.M(f);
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
            ((nl9) arrayList.get(i)).b();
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
                hashMap.put(((nl9) arrayList.get(i)).n, (nl9) arrayList.get(i));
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

    public final void r(defpackage.qh7 r22, boolean r23, defpackage.z6c r24) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ql9.r(qh7, boolean, z6c):void");
    }
}
