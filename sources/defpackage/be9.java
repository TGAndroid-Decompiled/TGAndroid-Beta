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
public final class be9 {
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
    public final aia K;
    public float O;
    public float P;
    public yd9 Q;
    public boolean R;
    public zz8 S;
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
    public final rg0 w;
    public db7 x;
    public cyb y;
    public Integer z;
    public static final Paint T = new Paint(1);
    public static final Paint U = new Paint(1);
    public static final Paint V = new Paint(1);
    public static final TextPaint W = new TextPaint(1);
    public static final xd9 Y = new Object();
    public static int Z = 1;
    public static final qs7 a0 = new qs7((byte) 16);
    public final ArrayList s = new ArrayList();
    public final ArrayList t = new ArrayList();
    public final HashMap u = new HashMap();
    public final HashMap v = new HashMap();
    public final HashMap E = new HashMap();
    public final ArrayList L = new ArrayList();
    public final RectF M = new RectF();
    public final Rect N = new Rect();
    public final int l = ilc.t0;

    public be9(rg0 rg0Var, aia aiaVar) {
        this.w = rg0Var;
        this.K = aiaVar;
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
        rectF2.set(f2, rectF.top, bm.M(12.0f) + f2, rectF.top + bm.M(12.0f));
        path.arcTo(rectF2, -90.0f, -90.0f, false);
        rectF2.set(rectF.left, rectF.bottom - bm.M(12.0f), rectF.left + bm.M(12.0f), rectF.bottom);
        path.arcTo(rectF2, -180.0f, -90.0f, false);
        if (rectF.height() > bm.M(26.0f)) {
            f = 1.4f;
        } else {
            f = 0.0f;
        }
        float O = rectF.right - bm.O(9.09f);
        float O2 = O - bm.O(0.056f);
        float O3 = bm.O(1.22f) + O;
        float O4 = bm.O(3.07f) + O;
        float O5 = bm.O(2.406f) + O;
        float O6 = bm.O(8.27f + f) + O;
        float O7 = bm.O(8.923f + f) + O;
        float O8 = bm.O(1.753f) + rectF.top;
        float O9 = rectF.bottom - bm.O(1.753f);
        float O10 = bm.O(0.663f) + rectF.top;
        float O11 = rectF.bottom - bm.O(0.663f);
        float f3 = 10.263f + f;
        float O12 = bm.O(f3) + rectF.top;
        float O13 = rectF.bottom - bm.O(f3);
        float f4 = f + 11.333f;
        float O14 = bm.O(f4) + rectF.top;
        float O15 = rectF.bottom - bm.O(f4);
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

    public static void n(cyb cybVar) {
        T.setColor(gyb.u0(gyb.Te, cybVar));
        int u0 = gyb.u0(gyb.Bi, cybVar);
        TextPaint textPaint = W;
        textPaint.setColor(u0);
        ss9.o(textPaint, bm.M(12.0f));
        V.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
    }

    public final boolean a() {
        ArrayList arrayList;
        rd0 rd0Var;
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
            ((yd9) arrayList.get(i2)).b();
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
            yd9 yd9Var = (yd9) arrayList2.get(i3);
            String str = yd9Var.n;
            u03 u03Var = yd9Var.E;
            yd9 yd9Var2 = (yd9) hashMap.get(str);
            if (yd9Var2 != null) {
                hashMap.remove(yd9Var.n);
                int i4 = yd9Var.w;
                int i5 = yd9Var2.w;
                if (i4 == i5 && yd9Var.x == yd9Var2.x && yd9Var.z == yd9Var2.z && yd9Var.v == yd9Var2.v && yd9Var.o == yd9Var2.o && yd9Var.S == null && yd9Var2.S == null) {
                    yd9Var.b = (byte) 0;
                    i3++;
                } else {
                    yd9Var.c = i5;
                    yd9Var.d = yd9Var2.x;
                    yd9Var.e = yd9Var2.z;
                    yd9Var.h = yd9Var2.M;
                    yd9Var.f = yd9Var2.N;
                    yd9Var.g = yd9Var2.O;
                    yd9Var.b = (byte) 3;
                    int i6 = yd9Var.v;
                    int i7 = yd9Var2.v;
                    if (i6 != i7 && u03Var != null) {
                        u03Var.c(i7, false);
                        u03Var.c(yd9Var.v, true);
                    }
                    if (yd9Var.S == null) {
                        if (yd9Var2.S != null) {
                            yd9Var.p(new ArrayList());
                        }
                    }
                    if (yd9Var2.S == null) {
                        yd9Var2.p(new ArrayList());
                    }
                    ArrayList arrayList3 = yd9Var2.T;
                    ArrayList arrayList4 = yd9Var.T;
                    if (arrayList3 != null && arrayList4 != null && arrayList3.size() == arrayList4.size()) {
                        for (int i8 = 0; i8 < arrayList3.size(); i8++) {
                            TLObject tLObject = (TLObject) arrayList3.get(i8);
                            TLObject tLObject2 = (TLObject) arrayList4.get(i8);
                            if (tLObject != null && tLObject2 != null && j(tLObject) == j(tLObject2)) {
                            }
                        }
                    }
                    rd0 rd0Var2 = yd9Var.S;
                    if (rd0Var2 != null && (rd0Var = yd9Var2.S) != null) {
                        ValueAnimator valueAnimator = rd0Var.f;
                        if (valueAnimator != null) {
                            valueAnimator.cancel();
                            if (rd0Var2.w) {
                                rd0Var2.w = false;
                                rd0Var2.k();
                            }
                        }
                        TLObject[] tLObjectArr = new TLObject[3];
                        int i9 = 0;
                        while (true) {
                            i = this.l;
                            if (i9 >= 3) {
                                break;
                            }
                            tLObjectArr[i9] = rd0Var2.b[i9].h;
                            rd0Var2.j(i9, i, rd0Var.b[i9].h);
                            i9++;
                        }
                        rd0Var2.a(false, true);
                        for (int i10 = 0; i10 < 3; i10++) {
                            rd0Var2.j(i10, i, tLObjectArr[i10]);
                        }
                        rd0Var2.d = true;
                        rd0Var2.a(true, false);
                    }
                }
            } else {
                yd9Var.b = (byte) 1;
            }
            z = true;
            i3++;
        }
        if (!hashMap.isEmpty()) {
            arrayList.addAll(hashMap.values());
            for (int i11 = 0; i11 < arrayList.size(); i11++) {
                ((yd9) arrayList.get(i11)).k = ((yd9) arrayList.get(i11)).m;
                ((yd9) arrayList.get(i11)).a();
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

    public final void b(ae9 ae9Var) {
        int i = 0;
        if (ae9Var.g == 0) {
            HashMap hashMap = this.E;
            if (hashMap.get(ae9Var) == null) {
                ImageReceiver imageReceiver = new ImageReceiver(null);
                imageReceiver.p0(this.w);
                int i2 = X;
                X = i2 + 1;
                imageReceiver.w1 = Integer.toString(i2);
                TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) sy6.d0(this.l).r.get(ae9Var.f);
                if (tL_availableReaction != null) {
                    imageReceiver.d0(vt5.b(tL_availableReaction.center_icon), "40_40_nolimit", null, "tgs", tL_availableReaction, 1);
                }
                imageReceiver.M(0);
                imageReceiver.I();
                hashMap.put(ae9Var, imageReceiver);
                return;
            }
        }
        if (!this.J || ae9Var.g == 0) {
            return;
        }
        while (true) {
            ArrayList arrayList = this.s;
            if (i < arrayList.size()) {
                if (ae9Var.f(((yd9) arrayList.get(i)).q)) {
                    ((yd9) arrayList.get(i)).q();
                    return;
                }
                i++;
            } else {
                return;
            }
        }
    }

    public final boolean c(MotionEvent motionEvent) {
        db7 db7Var;
        TLRPC.Message message;
        int i = 0;
        if (this.p || (db7Var = this.x) == null || (message = db7Var.k) == null || message.reactions == null) {
            return false;
        }
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        rg0 rg0Var = this.w;
        float paddingTop = y - rg0Var.getPaddingTop();
        if (rg0Var instanceof lm1) {
            x -= ((lm1) rg0Var).J / 2.0f;
        }
        float f = x - this.b;
        float f2 = paddingTop - this.c;
        if (motionEvent.getAction() == 0) {
            ArrayList arrayList = this.s;
            int size = arrayList.size();
            while (true) {
                if (i >= size) {
                    break;
                } else if (f > ((yd9) arrayList.get(i)).w && f < ((yd9) arrayList.get(i)).w + ((yd9) arrayList.get(i)).z && f2 > ((yd9) arrayList.get(i)).x && f2 < ((yd9) arrayList.get(i)).x + ((yd9) arrayList.get(i)).A) {
                    this.O = motionEvent.getX();
                    this.P = paddingTop;
                    this.Q = (yd9) arrayList.get(i);
                    zz8 zz8Var = this.S;
                    if (zz8Var != null) {
                        bm.r(zz8Var);
                        this.S = null;
                    }
                    this.Q.X.c(true);
                    zz8 zz8Var2 = new zz8(this, this.Q, (byte) 27);
                    this.S = zz8Var2;
                    bm.g3(zz8Var2, ViewConfiguration.getLongPressTimeout());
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
                yd9 yd9Var = this.Q;
                if (yd9Var != null) {
                    yd9Var.X.c(false);
                }
                this.Q = null;
                zz8 zz8Var3 = this.S;
                if (zz8Var3 != null) {
                    bm.r(zz8Var3);
                    this.S = null;
                }
            }
        } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            zz8 zz8Var4 = this.S;
            if (zz8Var4 != null) {
                bm.r(zz8Var4);
                this.S = null;
            }
            if (this.R && this.Q != null && motionEvent.getAction() == 1) {
                ((br5) rg0Var).c(this.Q.a, false, motionEvent.getX(), paddingTop);
            }
            this.R = false;
            yd9 yd9Var2 = this.Q;
            if (yd9Var2 != null) {
                yd9Var2.X.c(false);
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
                yd9 yd9Var = (yd9) arrayList2.get(i2);
                if (this.z == null && num == null && this.A < 0.5f) {
                    yd9Var.c();
                }
                if (!Integer.valueOf(yd9Var.q.hashCode()).equals(this.z) && (num == null || yd9Var.q.hashCode() == num.intValue())) {
                    canvas2.save();
                    float f10 = yd9Var.w;
                    float f11 = yd9Var.x;
                    int i3 = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
                    if (i3 != 0 && yd9Var.b == 3) {
                        float f12 = 1.0f - f;
                        f10 = (f10 * f) + (yd9Var.c * f12);
                        f11 = (f11 * f) + (yd9Var.d * f12);
                    }
                    if (i3 != 0 && yd9Var.b == 1) {
                        float f13 = (f * 0.5f) + 0.5f;
                        canvas2.scale(f13, f13, (yd9Var.z / 2.0f) + f8 + f10, (yd9Var.A / 2.0f) + f9 + f11);
                        f2 = f;
                    } else {
                        f2 = 1.0f;
                    }
                    float f14 = f10 + f8;
                    float f15 = f11 + f9;
                    if (yd9Var.b == 3) {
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
                    yd9Var.d(canvas2, f14, f15, f4, f3, z, this.B, this.A);
                    canvas2.restore();
                }
                i2++;
            }
            while (i < arrayList.size()) {
                yd9 yd9Var2 = (yd9) arrayList.get(i);
                float f16 = 1.0f - f;
                float f17 = (f16 * 0.5f) + 0.5f;
                canvas2.save();
                canvas2.scale(f17, f17, (yd9Var2.z / 2.0f) + yd9Var2.w + f8, (yd9Var2.A / 2.0f) + yd9Var2.x + f9);
                ((yd9) arrayList.get(i)).d(canvas2, yd9Var2.w + f8, yd9Var2.x + f9, 1.0f, f16, false, this.B, this.A);
                canvas.restore();
                i++;
                canvas2 = canvas;
            }
        }
    }

    public final void e(Canvas canvas, float f) {
        yd9 yd9Var;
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
                yd9 yd9Var2 = (yd9) arrayList2.get(i);
                if (!yd9Var2.l) {
                    f2 = f5;
                } else {
                    canvas.save();
                    float f7 = yd9Var2.w;
                    float f8 = yd9Var2.x;
                    int i2 = (f > f5 ? 1 : (f == f5 ? 0 : -1));
                    if (i2 != 0) {
                        f2 = f5;
                        if (yd9Var2.b == 3) {
                            float f9 = f2 - f;
                            f7 = (f7 * f) + (yd9Var2.c * f9);
                            f8 = (f8 * f) + (yd9Var2.d * f9);
                        }
                    } else {
                        f2 = f5;
                    }
                    if (i2 != 0 && yd9Var2.b == 1) {
                        float f10 = (f * 0.5f) + 0.5f;
                        canvas.scale(f10, f10, (yd9Var2.z / 2.0f) + f3 + f7, (yd9Var2.A / 2.0f) + f4 + f8);
                    }
                    if (!z3 && !yd9Var2.f(canvas, f7 + f3, f8 + f4)) {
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
                if (((yd9) arrayList.get(i3)).l) {
                    float f12 = ((f11 - f) * 0.5f) + 0.5f;
                    canvas.save();
                    canvas.scale(f12, f12, (yd9Var.z / 2.0f) + yd9Var.w + f3, (yd9Var.A / 2.0f) + yd9Var.x + f4);
                    if (!z3 && !((yd9) arrayList.get(i3)).f(canvas, yd9Var.w + f3, yd9Var.x + f4)) {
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

    public final void f(uu1 uu1Var, Canvas canvas, int i, Integer num) {
        int i2;
        if (!this.p || !this.t.isEmpty()) {
            int i3 = 0;
            while (true) {
                ArrayList arrayList = this.s;
                if (i3 < arrayList.size()) {
                    yd9 yd9Var = (yd9) arrayList.get(i3);
                    if (num != null && yd9Var.q.hashCode() == num.intValue()) {
                        RectF rectF = bm.P;
                        rectF.set(yd9Var.s);
                        float M = bm.M(140.0f);
                        float M2 = bm.M(14.0f);
                        rg0 rg0Var = this.w;
                        if (rg0Var instanceof yd2) {
                            i2 = ((yd2) rg0Var).getParentWidth();
                        } else {
                            i2 = bm.q.x;
                        }
                        float i4 = Utilities.i(rectF.left - bm.M(12.0f), (i2 - M) - bm.M(24.0f), bm.M(24.0f));
                        float f = rectF.top - M2;
                        float f2 = i;
                        float f3 = f + f2;
                        RectF rectF2 = this.M;
                        rectF2.set(i4, (f - M) + f2, M + i4, f3);
                        float interpolation = f73.h.getInterpolation(this.A);
                        bm.Y1(interpolation, rectF, rectF2, rectF2);
                        int i5 = yd9Var.U;
                        ae9 ae9Var = yd9Var.r;
                        View view = yd9Var.V;
                        if (yd9Var.e0 == null && yd9Var.f0 == null) {
                            if (view != null && (view.getParent() instanceof View)) {
                                view = (View) view.getParent();
                            }
                            if (yd9Var.q != null && !ae9Var.a) {
                                if (ae9Var.f != null) {
                                    TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) sy6.d0(i5).r.get(ae9Var.f);
                                    if (tL_availableReaction != null && tL_availableReaction.activate_animation != null) {
                                        nqb f4 = ls3.f(tL_availableReaction.static_icon, gyb.U6, 1.0f, null);
                                        ImageReceiver imageReceiver = new ImageReceiver(view);
                                        yd9Var.e0 = imageReceiver;
                                        imageReceiver.m0(7);
                                        yd9Var.e0.I();
                                        yd9Var.e0.q0(bm.M(14.0f));
                                        ImageReceiver imageReceiver2 = yd9Var.e0;
                                        imageReceiver2.v0 = true;
                                        imageReceiver2.u0 = true;
                                        imageReceiver2.M(1);
                                        ImageReceiver imageReceiver3 = yd9Var.e0;
                                        imageReceiver3.x0 = true;
                                        imageReceiver3.d0(vt5.b(tL_availableReaction.activate_animation), "140_140", f4, null, tL_availableReaction, 1);
                                    }
                                } else if (ae9Var.g != 0) {
                                    qm qmVar = new qm(24, i5, ae9Var.g);
                                    yd9Var.f0 = qmVar;
                                    qmVar.b(view);
                                }
                            }
                        }
                        this.N.set((int) rectF2.left, (int) rectF2.top, (int) rectF2.right, (int) rectF2.bottom);
                        if (interpolation > 0.0f) {
                            ImageReceiver imageReceiver4 = yd9Var.e0;
                            if (imageReceiver4 != null) {
                                imageReceiver4.k0(rectF2);
                                yd9Var.e0.setAlpha(interpolation);
                                yd9Var.e0.h(canvas, null);
                            } else {
                                qm qmVar2 = yd9Var.f0;
                                if (qmVar2 != null) {
                                    qmVar2.setBounds((int) rectF2.left, (int) rectF2.top, (int) rectF2.right, (int) rectF2.bottom);
                                    yd9Var.f0.setAlpha((int) (interpolation * 255.0f));
                                    yd9Var.f0.draw(canvas);
                                }
                            }
                            uu1Var.invalidate();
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

    public final yd9 k(ae9 ae9Var) {
        String l;
        if (ae9Var.a) {
            l = "stars";
        } else {
            String str = ae9Var.f;
            if (str != null) {
                l = str;
            } else {
                l = Long.toString(ae9Var.g);
            }
        }
        return l(l);
    }

    public final yd9 l(String str) {
        return (yd9) this.u.get(str);
    }

    public final boolean m() {
        if (this.I) {
            if ((!this.p || !this.t.isEmpty()) && bf6.e(8200) && bf6.e(131072)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void o(int i, int i2) {
        ArrayList arrayList;
        float f;
        int M;
        float f2;
        int i3;
        this.m = 0;
        this.o = 0;
        this.k = 0;
        this.n = 0;
        if (this.p) {
            return;
        }
        ArrayList arrayList2 = this.L;
        arrayList2.clear();
        int i4 = 0;
        int i5 = 0;
        int i6 = 0;
        int i7 = 0;
        int i8 = 0;
        while (true) {
            arrayList = this.s;
            if (i4 >= arrayList.size()) {
                break;
            }
            yd9 yd9Var = (yd9) arrayList.get(i4);
            yd9Var.getClass();
            io ioVar = yd9Var.F;
            u03 u03Var = yd9Var.E;
            if (yd9Var.R) {
                yd9Var.z = bm.M(42.0f);
                yd9Var.A = bm.M(26.0f);
                if (yd9Var.t) {
                    yd9Var.z = (int) (ioVar.d + bm.M(8.0f) + yd9Var.z);
                } else if (u03Var != null && yd9Var.v > 1) {
                    yd9Var.z = ss9.v(8.0f, (int) Math.ceil(u03Var.l), yd9Var.z);
                }
            } else {
                int M2 = bm.M(20.0f) + bm.M(8.0f);
                if (yd9Var.C != null) {
                    f2 = 6.0f;
                } else {
                    f2 = 4.0f;
                }
                yd9Var.z = bm.M(f2) + M2;
                if (yd9Var.S != null && yd9Var.T.size() > 0) {
                    yd9Var.T.size();
                    if (yd9Var.T.size() > 1) {
                        i3 = yd9Var.T.size() - 1;
                    } else {
                        i3 = 0;
                    }
                    yd9Var.z = (int) ((bm.M(20.0f) * i3 * 0.8f) + bm.M(20.0f) + bm.M(2.0f) + bm.M(1.0f) + yd9Var.z);
                    yd9Var.S.o = bm.M(26.0f);
                } else if (yd9Var.t) {
                    yd9Var.z = (int) (ioVar.d + bm.M(8.0f) + yd9Var.z);
                } else {
                    int ceil = (int) Math.ceil(u03Var.l);
                    int i9 = yd9Var.z;
                    if (ceil > 0) {
                        yd9Var.z = ss9.v(8.0f, (int) Math.ceil(u03Var.l), i9);
                    } else {
                        yd9Var.z = i9 - bm.M(1.0f);
                    }
                }
                yd9Var.A = bm.M(26.0f);
            }
            if (yd9Var.z + i5 > i) {
                arrayList2.add(Integer.valueOf(i5));
                i7 = ss9.v(4.0f, yd9Var.A, i7);
                i8++;
                i5 = 0;
            }
            yd9Var.w = i5;
            yd9Var.x = i7;
            yd9Var.y = i8;
            i5 = ss9.v(4.0f, yd9Var.z, i5);
            if (i5 > i6) {
                i6 = i5;
            }
            i4++;
        }
        arrayList2.add(Integer.valueOf(i5));
        if (i2 == 5 && !arrayList.isEmpty()) {
            int i10 = ((yd9) arrayList.get(0)).x;
            int i11 = 0;
            for (int i12 = 0; i12 < arrayList.size(); i12++) {
                if (((yd9) arrayList.get(i12)).x != i10) {
                    int i13 = i12 - 1;
                    int i14 = i - (((yd9) arrayList.get(i13)).w + ((yd9) arrayList.get(i13)).z);
                    while (i11 < i12) {
                        ((yd9) arrayList.get(i11)).w += i14;
                        i11++;
                    }
                    i11 = i12;
                }
            }
            int size = arrayList.size() - 1;
            int i15 = i - (((yd9) arrayList.get(size)).w + ((yd9) arrayList.get(size)).z);
            while (i11 <= size) {
                ((yd9) arrayList.get(i11)).w += i15;
                i11++;
            }
        } else if (i2 == 1 && !arrayList.isEmpty()) {
            for (int i16 = 0; i16 < arrayList.size(); i16++) {
                yd9 yd9Var2 = (yd9) arrayList.get(i16);
                int i17 = yd9Var2.y;
                if (i17 >= 0 && i17 < arrayList2.size()) {
                    f = ((Integer) arrayList2.get(yd9Var2.y)).intValue();
                } else {
                    f = 0.0f;
                }
                yd9Var2.w = (int) ds1.y(i, f, 2.0f, yd9Var2.w);
            }
        }
        this.r = i5;
        if (i2 != 5 && i2 != 1) {
            this.o = i6;
        } else {
            this.o = i;
        }
        if (arrayList.size() == 0) {
            M = 0;
        } else {
            M = bm.M(26.0f);
        }
        this.m = i7 + M;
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
            ((yd9) arrayList.get(i)).b();
            i++;
        }
        HashMap hashMap = this.E;
        if (!hashMap.isEmpty()) {
            for (ImageReceiver imageReceiver : hashMap.values()) {
                imageReceiver.K();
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
                hashMap.put(((yd9) arrayList.get(i)).n, (yd9) arrayList.get(i));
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

    public final void r(defpackage.db7 r22, boolean r23, defpackage.cyb r24) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.be9.r(db7, boolean, cyb):void");
    }
}
