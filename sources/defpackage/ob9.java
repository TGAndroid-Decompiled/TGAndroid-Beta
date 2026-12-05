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
public final class ob9 {
    public static int W;
    public float A;
    public boolean B;
    public int C;
    public boolean D;
    public int F;
    public int G;
    public boolean H;
    public boolean I;
    public boolean J;
    public float N;
    public float O;
    public lb9 P;
    public boolean Q;
    public qy8 R;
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
    public final hg0 w;
    public e97 x;
    public hvb y;
    public Integer z;
    public static final Paint S = new Paint(1);
    public static final Paint T = new Paint(1);
    public static final Paint U = new Paint(1);
    public static final TextPaint V = new TextPaint(1);
    public static final kb9 X = new Object();
    public static int Y = 1;
    public static final cr7 Z = new cr7((byte) 14);
    public final ArrayList s = new ArrayList();
    public final ArrayList t = new ArrayList();
    public final HashMap u = new HashMap();
    public final HashMap v = new HashMap();
    public final HashMap E = new HashMap();
    public final ArrayList K = new ArrayList();
    public final RectF L = new RectF();
    public final Rect M = new Rect();
    public final int l = nic.t0;

    public ob9(hg0 hg0Var) {
        this.w = hg0Var;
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
        rectF2.set(f2, rectF.top, pl.M(12.0f) + f2, rectF.top + pl.M(12.0f));
        path.arcTo(rectF2, -90.0f, -90.0f, false);
        rectF2.set(rectF.left, rectF.bottom - pl.M(12.0f), rectF.left + pl.M(12.0f), rectF.bottom);
        path.arcTo(rectF2, -180.0f, -90.0f, false);
        if (rectF.height() > pl.M(26.0f)) {
            f = 1.4f;
        } else {
            f = 0.0f;
        }
        float O = rectF.right - pl.O(9.09f);
        float O2 = O - pl.O(0.056f);
        float O3 = pl.O(1.22f) + O;
        float O4 = pl.O(3.07f) + O;
        float O5 = pl.O(2.406f) + O;
        float O6 = pl.O(8.27f + f) + O;
        float O7 = pl.O(8.923f + f) + O;
        float O8 = pl.O(1.753f) + rectF.top;
        float O9 = rectF.bottom - pl.O(1.753f);
        float O10 = pl.O(0.663f) + rectF.top;
        float O11 = rectF.bottom - pl.O(0.663f);
        float f3 = 10.263f + f;
        float O12 = pl.O(f3) + rectF.top;
        float O13 = rectF.bottom - pl.O(f3);
        float f4 = f + 11.333f;
        float O14 = pl.O(f4) + rectF.top;
        float O15 = rectF.bottom - pl.O(f4);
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

    public static void n(hvb hvbVar) {
        S.setColor(lvb.v0(lvb.Ze, hvbVar));
        int v0 = lvb.v0(lvb.Ji, hvbVar);
        TextPaint textPaint = V;
        textPaint.setColor(v0);
        io9.o(textPaint, pl.M(12.0f));
        U.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
    }

    public final boolean a() {
        ArrayList arrayList;
        gd0 gd0Var;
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
            ((lb9) arrayList.get(i2)).b();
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
            lb9 lb9Var = (lb9) arrayList2.get(i3);
            String str = lb9Var.n;
            a03 a03Var = lb9Var.E;
            lb9 lb9Var2 = (lb9) hashMap.get(str);
            if (lb9Var2 != null) {
                hashMap.remove(lb9Var.n);
                int i4 = lb9Var.w;
                int i5 = lb9Var2.w;
                if (i4 == i5 && lb9Var.x == lb9Var2.x && lb9Var.z == lb9Var2.z && lb9Var.v == lb9Var2.v && lb9Var.o == lb9Var2.o && lb9Var.S == null && lb9Var2.S == null) {
                    lb9Var.b = (byte) 0;
                    i3++;
                } else {
                    lb9Var.c = i5;
                    lb9Var.d = lb9Var2.x;
                    lb9Var.e = lb9Var2.z;
                    lb9Var.h = lb9Var2.M;
                    lb9Var.f = lb9Var2.N;
                    lb9Var.g = lb9Var2.O;
                    lb9Var.b = (byte) 3;
                    int i6 = lb9Var.v;
                    int i7 = lb9Var2.v;
                    if (i6 != i7 && a03Var != null) {
                        a03Var.c(i7, false);
                        a03Var.c(lb9Var.v, true);
                    }
                    if (lb9Var.S == null) {
                        if (lb9Var2.S != null) {
                            lb9Var.o(new ArrayList());
                        }
                    }
                    if (lb9Var2.S == null) {
                        lb9Var2.o(new ArrayList());
                    }
                    ArrayList arrayList3 = lb9Var2.T;
                    ArrayList arrayList4 = lb9Var.T;
                    if (arrayList3 != null && arrayList4 != null && arrayList3.size() == arrayList4.size()) {
                        for (int i8 = 0; i8 < arrayList3.size(); i8++) {
                            TLObject tLObject = (TLObject) arrayList3.get(i8);
                            TLObject tLObject2 = (TLObject) arrayList4.get(i8);
                            if (tLObject != null && tLObject2 != null && j(tLObject) == j(tLObject2)) {
                            }
                        }
                    }
                    gd0 gd0Var2 = lb9Var.S;
                    if (gd0Var2 != null && (gd0Var = lb9Var2.S) != null) {
                        ValueAnimator valueAnimator = gd0Var.f;
                        if (valueAnimator != null) {
                            valueAnimator.cancel();
                            if (gd0Var2.w) {
                                gd0Var2.w = false;
                                gd0Var2.k();
                            }
                        }
                        TLObject[] tLObjectArr = new TLObject[3];
                        int i9 = 0;
                        while (true) {
                            i = this.l;
                            if (i9 >= 3) {
                                break;
                            }
                            tLObjectArr[i9] = gd0Var2.b[i9].h;
                            gd0Var2.j(i9, i, gd0Var.b[i9].h);
                            i9++;
                        }
                        gd0Var2.a(false, true);
                        for (int i10 = 0; i10 < 3; i10++) {
                            gd0Var2.j(i10, i, tLObjectArr[i10]);
                        }
                        gd0Var2.d = true;
                        gd0Var2.a(true, false);
                    }
                }
            } else {
                lb9Var.b = (byte) 1;
            }
            z = true;
            i3++;
        }
        if (!hashMap.isEmpty()) {
            arrayList.addAll(hashMap.values());
            for (int i11 = 0; i11 < arrayList.size(); i11++) {
                ((lb9) arrayList.get(i11)).k = ((lb9) arrayList.get(i11)).m;
                ((lb9) arrayList.get(i11)).a();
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

    public final void b(nb9 nb9Var) {
        int i = 0;
        if (nb9Var.g == 0) {
            HashMap hashMap = this.E;
            if (hashMap.get(nb9Var) == null) {
                ImageReceiver imageReceiver = new ImageReceiver(null);
                imageReceiver.p0(this.w);
                int i2 = W;
                W = i2 + 1;
                imageReceiver.w1 = Integer.toString(i2);
                TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) sw6.d0(this.l).r.get(nb9Var.f);
                if (tL_availableReaction != null) {
                    imageReceiver.d0(lr5.b(tL_availableReaction.center_icon), "40_40_nolimit", null, "tgs", tL_availableReaction, 1);
                }
                imageReceiver.M(0);
                imageReceiver.I();
                hashMap.put(nb9Var, imageReceiver);
                return;
            }
        }
        if (!this.J || nb9Var.g == 0) {
            return;
        }
        while (true) {
            ArrayList arrayList = this.s;
            if (i < arrayList.size()) {
                if (nb9Var.f(((lb9) arrayList.get(i)).q)) {
                    ((lb9) arrayList.get(i)).p();
                    return;
                }
                i++;
            } else {
                return;
            }
        }
    }

    public final boolean c(MotionEvent motionEvent) {
        e97 e97Var;
        TLRPC.Message message;
        int i = 0;
        if (this.p || (e97Var = this.x) == null || (message = e97Var.k) == null || message.reactions == null) {
            return false;
        }
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        hg0 hg0Var = this.w;
        float paddingTop = y - hg0Var.getPaddingTop();
        if (hg0Var instanceof em1) {
            x -= ((em1) hg0Var).k0 / 2.0f;
        }
        float f = x - this.b;
        float f2 = paddingTop - this.c;
        if (motionEvent.getAction() == 0) {
            ArrayList arrayList = this.s;
            int size = arrayList.size();
            while (true) {
                if (i >= size) {
                    break;
                } else if (f > ((lb9) arrayList.get(i)).w && f < ((lb9) arrayList.get(i)).w + ((lb9) arrayList.get(i)).z && f2 > ((lb9) arrayList.get(i)).x && f2 < ((lb9) arrayList.get(i)).x + ((lb9) arrayList.get(i)).A) {
                    this.N = motionEvent.getX();
                    this.O = paddingTop;
                    this.P = (lb9) arrayList.get(i);
                    qy8 qy8Var = this.R;
                    if (qy8Var != null) {
                        pl.r(qy8Var);
                        this.R = null;
                    }
                    this.P.X.c(true);
                    qy8 qy8Var2 = new qy8(this, this.P, (byte) 23);
                    this.R = qy8Var2;
                    pl.f3(qy8Var2, ViewConfiguration.getLongPressTimeout());
                    this.Q = true;
                } else {
                    i++;
                }
            }
        } else if (motionEvent.getAction() == 2) {
            boolean z = this.Q;
            float f3 = this.q;
            if ((z && Math.abs(motionEvent.getX() - this.N) > f3) || Math.abs(paddingTop - this.O) > f3) {
                this.Q = false;
                lb9 lb9Var = this.P;
                if (lb9Var != null) {
                    lb9Var.X.c(false);
                }
                this.P = null;
                qy8 qy8Var3 = this.R;
                if (qy8Var3 != null) {
                    pl.r(qy8Var3);
                    this.R = null;
                }
            }
        } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            qy8 qy8Var4 = this.R;
            if (qy8Var4 != null) {
                pl.r(qy8Var4);
                this.R = null;
            }
            if (this.Q && this.P != null && motionEvent.getAction() == 1) {
                ((so5) hg0Var).c(this.P.a, false, motionEvent.getX(), paddingTop);
            }
            this.Q = false;
            lb9 lb9Var2 = this.P;
            if (lb9Var2 != null) {
                lb9Var2.X.c(false);
            }
            this.P = null;
        }
        return this.Q;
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
                lb9 lb9Var = (lb9) arrayList2.get(i2);
                if (this.z == null && num == null && this.A < 0.5f) {
                    lb9Var.c();
                }
                if (!Integer.valueOf(lb9Var.q.hashCode()).equals(this.z) && (num == null || lb9Var.q.hashCode() == num.intValue())) {
                    canvas2.save();
                    float f10 = lb9Var.w;
                    float f11 = lb9Var.x;
                    int i3 = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
                    if (i3 != 0 && lb9Var.b == 3) {
                        float f12 = 1.0f - f;
                        f10 = (f10 * f) + (lb9Var.c * f12);
                        f11 = (f11 * f) + (lb9Var.d * f12);
                    }
                    if (i3 != 0 && lb9Var.b == 1) {
                        float f13 = (f * 0.5f) + 0.5f;
                        canvas2.scale(f13, f13, (lb9Var.z / 2.0f) + f8 + f10, (lb9Var.A / 2.0f) + f9 + f11);
                        f2 = f;
                    } else {
                        f2 = 1.0f;
                    }
                    float f14 = f10 + f8;
                    float f15 = f11 + f9;
                    if (lb9Var.b == 3) {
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
                    lb9Var.d(canvas2, f14, f15, f4, f3, z, this.B, this.A);
                    canvas2.restore();
                }
                i2++;
            }
            while (i < arrayList.size()) {
                lb9 lb9Var2 = (lb9) arrayList.get(i);
                float f16 = 1.0f - f;
                float f17 = (f16 * 0.5f) + 0.5f;
                canvas2.save();
                canvas2.scale(f17, f17, (lb9Var2.z / 2.0f) + lb9Var2.w + f8, (lb9Var2.A / 2.0f) + lb9Var2.x + f9);
                ((lb9) arrayList.get(i)).d(canvas2, lb9Var2.w + f8, lb9Var2.x + f9, 1.0f, f16, false, this.B, this.A);
                canvas.restore();
                i++;
                canvas2 = canvas;
            }
        }
    }

    public final void e(Canvas canvas, float f) {
        lb9 lb9Var;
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
                lb9 lb9Var2 = (lb9) arrayList2.get(i);
                if (!lb9Var2.l) {
                    f2 = f5;
                } else {
                    canvas.save();
                    float f7 = lb9Var2.w;
                    float f8 = lb9Var2.x;
                    int i2 = (f > f5 ? 1 : (f == f5 ? 0 : -1));
                    if (i2 != 0) {
                        f2 = f5;
                        if (lb9Var2.b == 3) {
                            float f9 = f2 - f;
                            f7 = (f7 * f) + (lb9Var2.c * f9);
                            f8 = (f8 * f) + (lb9Var2.d * f9);
                        }
                    } else {
                        f2 = f5;
                    }
                    if (i2 != 0 && lb9Var2.b == 1) {
                        float f10 = (f * 0.5f) + 0.5f;
                        canvas.scale(f10, f10, (lb9Var2.z / 2.0f) + f3 + f7, (lb9Var2.A / 2.0f) + f4 + f8);
                    }
                    if (!z3 && !lb9Var2.f(canvas, f7 + f3, f8 + f4)) {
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
                if (((lb9) arrayList.get(i3)).l) {
                    float f12 = ((f11 - f) * 0.5f) + 0.5f;
                    canvas.save();
                    canvas.scale(f12, f12, (lb9Var.z / 2.0f) + lb9Var.w + f3, (lb9Var.A / 2.0f) + lb9Var.x + f4);
                    if (!z3 && !((lb9) arrayList.get(i3)).f(canvas, lb9Var.w + f3, lb9Var.x + f4)) {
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

    public final void f(pu1 pu1Var, Canvas canvas, int i, Integer num) {
        int i2;
        if (!this.p || !this.t.isEmpty()) {
            int i3 = 0;
            while (true) {
                ArrayList arrayList = this.s;
                if (i3 < arrayList.size()) {
                    lb9 lb9Var = (lb9) arrayList.get(i3);
                    if (num != null && lb9Var.q.hashCode() == num.intValue()) {
                        RectF rectF = pl.P;
                        rectF.set(lb9Var.s);
                        float M = pl.M(140.0f);
                        float M2 = pl.M(14.0f);
                        hg0 hg0Var = this.w;
                        if (hg0Var instanceof ld2) {
                            i2 = ((ld2) hg0Var).getParentWidth();
                        } else {
                            i2 = pl.q.x;
                        }
                        float i4 = Utilities.i(rectF.left - pl.M(12.0f), (i2 - M) - pl.M(24.0f), pl.M(24.0f));
                        float f = rectF.top - M2;
                        float f2 = i;
                        float f3 = f + f2;
                        RectF rectF2 = this.L;
                        rectF2.set(i4, (f - M) + f2, M + i4, f3);
                        float interpolation = j63.h.getInterpolation(this.A);
                        pl.X1(interpolation, rectF, rectF2, rectF2);
                        int i5 = lb9Var.U;
                        nb9 nb9Var = lb9Var.r;
                        View view = lb9Var.V;
                        if (lb9Var.e0 == null && lb9Var.f0 == null) {
                            if (view != null && (view.getParent() instanceof View)) {
                                view = (View) view.getParent();
                            }
                            if (lb9Var.q != null && !nb9Var.a) {
                                if (nb9Var.f != null) {
                                    TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) sw6.d0(i5).r.get(nb9Var.f);
                                    if (tL_availableReaction != null && tL_availableReaction.activate_animation != null) {
                                        pnb f4 = nr3.f(tL_availableReaction.static_icon, lvb.a7, 1.0f, null);
                                        ImageReceiver imageReceiver = new ImageReceiver(view);
                                        lb9Var.e0 = imageReceiver;
                                        imageReceiver.m0(7);
                                        lb9Var.e0.I();
                                        lb9Var.e0.q0(pl.M(14.0f));
                                        ImageReceiver imageReceiver2 = lb9Var.e0;
                                        imageReceiver2.v0 = true;
                                        imageReceiver2.u0 = true;
                                        imageReceiver2.M(1);
                                        ImageReceiver imageReceiver3 = lb9Var.e0;
                                        imageReceiver3.x0 = true;
                                        imageReceiver3.d0(lr5.b(tL_availableReaction.activate_animation), "140_140", f4, null, tL_availableReaction, 1);
                                    }
                                } else if (nb9Var.g != 0) {
                                    em emVar = new em(24, i5, nb9Var.g);
                                    lb9Var.f0 = emVar;
                                    emVar.b(view);
                                }
                            }
                        }
                        this.M.set((int) rectF2.left, (int) rectF2.top, (int) rectF2.right, (int) rectF2.bottom);
                        if (interpolation > 0.0f) {
                            ImageReceiver imageReceiver4 = lb9Var.e0;
                            if (imageReceiver4 != null) {
                                imageReceiver4.k0(rectF2);
                                lb9Var.e0.setAlpha(interpolation);
                                lb9Var.e0.h(canvas, null);
                            } else {
                                em emVar2 = lb9Var.f0;
                                if (emVar2 != null) {
                                    emVar2.setBounds((int) rectF2.left, (int) rectF2.top, (int) rectF2.right, (int) rectF2.bottom);
                                    lb9Var.f0.setAlpha((int) (interpolation * 255.0f));
                                    lb9Var.f0.draw(canvas);
                                }
                            }
                            pu1Var.invalidate();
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

    public final lb9 k(nb9 nb9Var) {
        String l;
        if (nb9Var.a) {
            l = "stars";
        } else {
            String str = nb9Var.f;
            if (str != null) {
                l = str;
            } else {
                l = Long.toString(nb9Var.g);
            }
        }
        return l(l);
    }

    public final lb9 l(String str) {
        return (lb9) this.u.get(str);
    }

    public final boolean m() {
        if (this.I) {
            if ((!this.p || !this.t.isEmpty()) && rc6.e(8200) && rc6.e(131072)) {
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
        ArrayList arrayList2 = this.K;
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
            lb9 lb9Var = (lb9) arrayList.get(i4);
            lb9Var.getClass();
            un unVar = lb9Var.F;
            a03 a03Var = lb9Var.E;
            if (lb9Var.R) {
                lb9Var.z = pl.M(42.0f);
                lb9Var.A = pl.M(26.0f);
                if (lb9Var.t) {
                    lb9Var.z = (int) (unVar.d + pl.M(8.0f) + lb9Var.z);
                } else if (a03Var != null && lb9Var.v > 1) {
                    lb9Var.z = io9.v(8.0f, (int) Math.ceil(a03Var.m), lb9Var.z);
                }
            } else {
                int M2 = pl.M(20.0f) + pl.M(8.0f);
                if (lb9Var.C != null) {
                    f2 = 6.0f;
                } else {
                    f2 = 4.0f;
                }
                lb9Var.z = pl.M(f2) + M2;
                if (lb9Var.S != null && lb9Var.T.size() > 0) {
                    lb9Var.T.size();
                    if (lb9Var.T.size() > 1) {
                        i3 = lb9Var.T.size() - 1;
                    } else {
                        i3 = 0;
                    }
                    lb9Var.z = (int) ((pl.M(20.0f) * i3 * 0.8f) + pl.M(20.0f) + pl.M(2.0f) + pl.M(1.0f) + lb9Var.z);
                    lb9Var.S.o = pl.M(26.0f);
                } else if (lb9Var.t) {
                    lb9Var.z = (int) (unVar.d + pl.M(8.0f) + lb9Var.z);
                } else {
                    int ceil = (int) Math.ceil(a03Var.m);
                    int i9 = lb9Var.z;
                    if (ceil > 0) {
                        lb9Var.z = io9.v(8.0f, (int) Math.ceil(a03Var.m), i9);
                    } else {
                        lb9Var.z = i9 - pl.M(1.0f);
                    }
                }
                lb9Var.A = pl.M(26.0f);
            }
            if (lb9Var.z + i5 > i) {
                arrayList2.add(Integer.valueOf(i5));
                i7 = io9.v(4.0f, lb9Var.A, i7);
                i8++;
                i5 = 0;
            }
            lb9Var.w = i5;
            lb9Var.x = i7;
            lb9Var.y = i8;
            i5 = io9.v(4.0f, lb9Var.z, i5);
            if (i5 > i6) {
                i6 = i5;
            }
            i4++;
        }
        arrayList2.add(Integer.valueOf(i5));
        if (i2 == 5 && !arrayList.isEmpty()) {
            int i10 = ((lb9) arrayList.get(0)).x;
            int i11 = 0;
            for (int i12 = 0; i12 < arrayList.size(); i12++) {
                if (((lb9) arrayList.get(i12)).x != i10) {
                    int i13 = i12 - 1;
                    int i14 = i - (((lb9) arrayList.get(i13)).w + ((lb9) arrayList.get(i13)).z);
                    while (i11 < i12) {
                        ((lb9) arrayList.get(i11)).w += i14;
                        i11++;
                    }
                    i11 = i12;
                }
            }
            int size = arrayList.size() - 1;
            int i15 = i - (((lb9) arrayList.get(size)).w + ((lb9) arrayList.get(size)).z);
            while (i11 <= size) {
                ((lb9) arrayList.get(i11)).w += i15;
                i11++;
            }
        } else if (i2 == 1 && !arrayList.isEmpty()) {
            for (int i16 = 0; i16 < arrayList.size(); i16++) {
                lb9 lb9Var2 = (lb9) arrayList.get(i16);
                int i17 = lb9Var2.y;
                if (i17 >= 0 && i17 < arrayList2.size()) {
                    f = ((Integer) arrayList2.get(lb9Var2.y)).intValue();
                } else {
                    f = 0.0f;
                }
                lb9Var2.w = (int) cq1.y(i, f, 2.0f, lb9Var2.w);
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
            M = pl.M(26.0f);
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
            ((lb9) arrayList.get(i)).b();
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
                hashMap.put(((lb9) arrayList.get(i)).n, (lb9) arrayList.get(i));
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

    public final void r(defpackage.e97 r22, boolean r23, defpackage.hvb r24) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ob9.r(e97, boolean, hvb):void");
    }
}
