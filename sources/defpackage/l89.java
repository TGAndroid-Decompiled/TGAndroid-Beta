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
public final class l89 {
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
    public i89 P;
    public boolean Q;
    public c39 R;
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
    public final jf0 w;
    public a77 x;
    public trb y;
    public Integer z;
    public static final Paint S = new Paint(1);
    public static final Paint T = new Paint(1);
    public static final Paint U = new Paint(1);
    public static final TextPaint V = new TextPaint(1);
    public static final h89 X = new Object();
    public static int Y = 1;
    public static final xo7 Z = new xo7((byte) 14);
    public final ArrayList s = new ArrayList();
    public final ArrayList t = new ArrayList();
    public final HashMap u = new HashMap();
    public final HashMap v = new HashMap();
    public final HashMap E = new HashMap();
    public final ArrayList K = new ArrayList();
    public final RectF L = new RectF();
    public final Rect M = new Rect();
    public final int l = wec.t0;

    public l89(jf0 jf0Var) {
        this.w = jf0Var;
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
        rectF2.set(f2, rectF.top, hl.M(12.0f) + f2, rectF.top + hl.M(12.0f));
        path.arcTo(rectF2, -90.0f, -90.0f, false);
        rectF2.set(rectF.left, rectF.bottom - hl.M(12.0f), rectF.left + hl.M(12.0f), rectF.bottom);
        path.arcTo(rectF2, -180.0f, -90.0f, false);
        if (rectF.height() > hl.M(26.0f)) {
            f = 1.4f;
        } else {
            f = 0.0f;
        }
        float O = rectF.right - hl.O(9.09f);
        float O2 = O - hl.O(0.056f);
        float O3 = hl.O(1.22f) + O;
        float O4 = hl.O(3.07f) + O;
        float O5 = hl.O(2.406f) + O;
        float O6 = hl.O(8.27f + f) + O;
        float O7 = hl.O(8.923f + f) + O;
        float O8 = hl.O(1.753f) + rectF.top;
        float O9 = rectF.bottom - hl.O(1.753f);
        float O10 = hl.O(0.663f) + rectF.top;
        float O11 = rectF.bottom - hl.O(0.663f);
        float f3 = 10.263f + f;
        float O12 = hl.O(f3) + rectF.top;
        float O13 = rectF.bottom - hl.O(f3);
        float f4 = f + 11.333f;
        float O14 = hl.O(f4) + rectF.top;
        float O15 = rectF.bottom - hl.O(f4);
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

    public static void n(trb trbVar) {
        S.setColor(xrb.v0(xrb.Ze, trbVar));
        int v0 = xrb.v0(xrb.Ji, trbVar);
        TextPaint textPaint = V;
        textPaint.setColor(v0);
        jl9.o(textPaint, hl.M(12.0f));
        U.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
    }

    public final boolean a() {
        ArrayList arrayList;
        ic0 ic0Var;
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
            ((i89) arrayList.get(i2)).b();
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
            i89 i89Var = (i89) arrayList2.get(i3);
            String str = i89Var.n;
            oy2 oy2Var = i89Var.E;
            i89 i89Var2 = (i89) hashMap.get(str);
            if (i89Var2 != null) {
                hashMap.remove(i89Var.n);
                int i4 = i89Var.w;
                int i5 = i89Var2.w;
                if (i4 == i5 && i89Var.x == i89Var2.x && i89Var.z == i89Var2.z && i89Var.v == i89Var2.v && i89Var.o == i89Var2.o && i89Var.S == null && i89Var2.S == null) {
                    i89Var.b = (byte) 0;
                    i3++;
                } else {
                    i89Var.c = i5;
                    i89Var.d = i89Var2.x;
                    i89Var.e = i89Var2.z;
                    i89Var.h = i89Var2.M;
                    i89Var.f = i89Var2.N;
                    i89Var.g = i89Var2.O;
                    i89Var.b = (byte) 3;
                    int i6 = i89Var.v;
                    int i7 = i89Var2.v;
                    if (i6 != i7 && oy2Var != null) {
                        oy2Var.c(i7, false);
                        oy2Var.c(i89Var.v, true);
                    }
                    if (i89Var.S == null) {
                        if (i89Var2.S != null) {
                            i89Var.o(new ArrayList());
                        }
                    }
                    if (i89Var2.S == null) {
                        i89Var2.o(new ArrayList());
                    }
                    ArrayList arrayList3 = i89Var2.T;
                    ArrayList arrayList4 = i89Var.T;
                    if (arrayList3 != null && arrayList4 != null && arrayList3.size() == arrayList4.size()) {
                        for (int i8 = 0; i8 < arrayList3.size(); i8++) {
                            TLObject tLObject = (TLObject) arrayList3.get(i8);
                            TLObject tLObject2 = (TLObject) arrayList4.get(i8);
                            if (tLObject != null && tLObject2 != null && j(tLObject) == j(tLObject2)) {
                            }
                        }
                    }
                    ic0 ic0Var2 = i89Var.S;
                    if (ic0Var2 != null && (ic0Var = i89Var2.S) != null) {
                        ValueAnimator valueAnimator = ic0Var.f;
                        if (valueAnimator != null) {
                            valueAnimator.cancel();
                            if (ic0Var2.w) {
                                ic0Var2.w = false;
                                ic0Var2.k();
                            }
                        }
                        TLObject[] tLObjectArr = new TLObject[3];
                        int i9 = 0;
                        while (true) {
                            i = this.l;
                            if (i9 >= 3) {
                                break;
                            }
                            tLObjectArr[i9] = ic0Var2.b[i9].h;
                            ic0Var2.j(i9, i, ic0Var.b[i9].h);
                            i9++;
                        }
                        ic0Var2.a(false, true);
                        for (int i10 = 0; i10 < 3; i10++) {
                            ic0Var2.j(i10, i, tLObjectArr[i10]);
                        }
                        ic0Var2.d = true;
                        ic0Var2.a(true, false);
                    }
                }
            } else {
                i89Var.b = (byte) 1;
            }
            z = true;
            i3++;
        }
        if (!hashMap.isEmpty()) {
            arrayList.addAll(hashMap.values());
            for (int i11 = 0; i11 < arrayList.size(); i11++) {
                ((i89) arrayList.get(i11)).k = ((i89) arrayList.get(i11)).m;
                ((i89) arrayList.get(i11)).a();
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

    public final void b(k89 k89Var) {
        int i = 0;
        if (k89Var.g == 0) {
            HashMap hashMap = this.E;
            if (hashMap.get(k89Var) == null) {
                ImageReceiver imageReceiver = new ImageReceiver(null);
                imageReceiver.p0(this.w);
                int i2 = W;
                W = i2 + 1;
                imageReceiver.w1 = Integer.toString(i2);
                TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) qu6.d0(this.l).r.get(k89Var.f);
                if (tL_availableReaction != null) {
                    imageReceiver.d0(mp5.b(tL_availableReaction.center_icon), "40_40_nolimit", null, "tgs", tL_availableReaction, 1);
                }
                imageReceiver.M(0);
                imageReceiver.I();
                hashMap.put(k89Var, imageReceiver);
                return;
            }
        }
        if (!this.J || k89Var.g == 0) {
            return;
        }
        while (true) {
            ArrayList arrayList = this.s;
            if (i < arrayList.size()) {
                if (k89Var.f(((i89) arrayList.get(i)).q)) {
                    ((i89) arrayList.get(i)).p();
                    return;
                }
                i++;
            } else {
                return;
            }
        }
    }

    public final boolean c(MotionEvent motionEvent) {
        a77 a77Var;
        TLRPC.Message message;
        int i = 0;
        if (this.p || (a77Var = this.x) == null || (message = a77Var.k) == null || message.reactions == null) {
            return false;
        }
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        jf0 jf0Var = this.w;
        float paddingTop = y - jf0Var.getPaddingTop();
        if (jf0Var instanceof fl1) {
            x -= ((fl1) jf0Var).k0 / 2.0f;
        }
        float f = x - this.b;
        float f2 = paddingTop - this.c;
        if (motionEvent.getAction() == 0) {
            ArrayList arrayList = this.s;
            int size = arrayList.size();
            while (true) {
                if (i >= size) {
                    break;
                } else if (f > ((i89) arrayList.get(i)).w && f < ((i89) arrayList.get(i)).w + ((i89) arrayList.get(i)).z && f2 > ((i89) arrayList.get(i)).x && f2 < ((i89) arrayList.get(i)).x + ((i89) arrayList.get(i)).A) {
                    this.N = motionEvent.getX();
                    this.O = paddingTop;
                    this.P = (i89) arrayList.get(i);
                    c39 c39Var = this.R;
                    if (c39Var != null) {
                        hl.r(c39Var);
                        this.R = null;
                    }
                    this.P.X.c(true);
                    c39 c39Var2 = new c39(this, this.P, (byte) 12);
                    this.R = c39Var2;
                    hl.e3(c39Var2, ViewConfiguration.getLongPressTimeout());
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
                i89 i89Var = this.P;
                if (i89Var != null) {
                    i89Var.X.c(false);
                }
                this.P = null;
                c39 c39Var3 = this.R;
                if (c39Var3 != null) {
                    hl.r(c39Var3);
                    this.R = null;
                }
            }
        } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            c39 c39Var4 = this.R;
            if (c39Var4 != null) {
                hl.r(c39Var4);
                this.R = null;
            }
            if (this.Q && this.P != null && motionEvent.getAction() == 1) {
                ((sm5) jf0Var).c(this.P.a, false, motionEvent.getX(), paddingTop);
            }
            this.Q = false;
            i89 i89Var2 = this.P;
            if (i89Var2 != null) {
                i89Var2.X.c(false);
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
                i89 i89Var = (i89) arrayList2.get(i2);
                if (this.z == null && num == null && this.A < 0.5f) {
                    i89Var.c();
                }
                if (!Integer.valueOf(i89Var.q.hashCode()).equals(this.z) && (num == null || i89Var.q.hashCode() == num.intValue())) {
                    canvas2.save();
                    float f10 = i89Var.w;
                    float f11 = i89Var.x;
                    int i3 = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
                    if (i3 != 0 && i89Var.b == 3) {
                        float f12 = 1.0f - f;
                        f10 = (f10 * f) + (i89Var.c * f12);
                        f11 = (f11 * f) + (i89Var.d * f12);
                    }
                    if (i3 != 0 && i89Var.b == 1) {
                        float f13 = (f * 0.5f) + 0.5f;
                        canvas2.scale(f13, f13, (i89Var.z / 2.0f) + f8 + f10, (i89Var.A / 2.0f) + f9 + f11);
                        f2 = f;
                    } else {
                        f2 = 1.0f;
                    }
                    float f14 = f10 + f8;
                    float f15 = f11 + f9;
                    if (i89Var.b == 3) {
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
                    i89Var.d(canvas2, f14, f15, f4, f3, z, this.B, this.A);
                    canvas2.restore();
                }
                i2++;
            }
            while (i < arrayList.size()) {
                i89 i89Var2 = (i89) arrayList.get(i);
                float f16 = 1.0f - f;
                float f17 = (f16 * 0.5f) + 0.5f;
                canvas2.save();
                canvas2.scale(f17, f17, (i89Var2.z / 2.0f) + i89Var2.w + f8, (i89Var2.A / 2.0f) + i89Var2.x + f9);
                ((i89) arrayList.get(i)).d(canvas2, i89Var2.w + f8, i89Var2.x + f9, 1.0f, f16, false, this.B, this.A);
                canvas.restore();
                i++;
                canvas2 = canvas;
            }
        }
    }

    public final void e(Canvas canvas, float f) {
        i89 i89Var;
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
                i89 i89Var2 = (i89) arrayList2.get(i);
                if (!i89Var2.l) {
                    f2 = f5;
                } else {
                    canvas.save();
                    float f7 = i89Var2.w;
                    float f8 = i89Var2.x;
                    int i2 = (f > f5 ? 1 : (f == f5 ? 0 : -1));
                    if (i2 != 0) {
                        f2 = f5;
                        if (i89Var2.b == 3) {
                            float f9 = f2 - f;
                            f7 = (f7 * f) + (i89Var2.c * f9);
                            f8 = (f8 * f) + (i89Var2.d * f9);
                        }
                    } else {
                        f2 = f5;
                    }
                    if (i2 != 0 && i89Var2.b == 1) {
                        float f10 = (f * 0.5f) + 0.5f;
                        canvas.scale(f10, f10, (i89Var2.z / 2.0f) + f3 + f7, (i89Var2.A / 2.0f) + f4 + f8);
                    }
                    if (!z3 && !i89Var2.f(canvas, f7 + f3, f8 + f4)) {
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
                if (((i89) arrayList.get(i3)).l) {
                    float f12 = ((f11 - f) * 0.5f) + 0.5f;
                    canvas.save();
                    canvas.scale(f12, f12, (i89Var.z / 2.0f) + i89Var.w + f3, (i89Var.A / 2.0f) + i89Var.x + f4);
                    if (!z3 && !((i89) arrayList.get(i3)).f(canvas, i89Var.w + f3, i89Var.x + f4)) {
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

    public final void f(qt1 qt1Var, Canvas canvas, int i, Integer num) {
        int i2;
        if (!this.p || !this.t.isEmpty()) {
            int i3 = 0;
            while (true) {
                ArrayList arrayList = this.s;
                if (i3 < arrayList.size()) {
                    i89 i89Var = (i89) arrayList.get(i3);
                    if (num != null && i89Var.q.hashCode() == num.intValue()) {
                        RectF rectF = hl.P;
                        rectF.set(i89Var.s);
                        float M = hl.M(140.0f);
                        float M2 = hl.M(14.0f);
                        jf0 jf0Var = this.w;
                        if (jf0Var instanceof fc2) {
                            i2 = ((fc2) jf0Var).getParentWidth();
                        } else {
                            i2 = hl.q.x;
                        }
                        float i4 = Utilities.i(rectF.left - hl.M(12.0f), (i2 - M) - hl.M(24.0f), hl.M(24.0f));
                        float f = rectF.top - M2;
                        float f2 = i;
                        float f3 = f + f2;
                        RectF rectF2 = this.L;
                        rectF2.set(i4, (f - M) + f2, M + i4, f3);
                        float interpolation = v43.h.getInterpolation(this.A);
                        hl.W1(interpolation, rectF, rectF2, rectF2);
                        int i5 = i89Var.U;
                        k89 k89Var = i89Var.r;
                        View view = i89Var.V;
                        if (i89Var.e0 == null && i89Var.f0 == null) {
                            if (view != null && (view.getParent() instanceof View)) {
                                view = (View) view.getParent();
                            }
                            if (i89Var.q != null && !k89Var.a) {
                                if (k89Var.f != null) {
                                    TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) qu6.d0(i5).r.get(k89Var.f);
                                    if (tL_availableReaction != null && tL_availableReaction.activate_animation != null) {
                                        dkb f4 = yp3.f(tL_availableReaction.static_icon, xrb.a7, 1.0f, null);
                                        ImageReceiver imageReceiver = new ImageReceiver(view);
                                        i89Var.e0 = imageReceiver;
                                        imageReceiver.m0(7);
                                        i89Var.e0.I();
                                        i89Var.e0.q0(hl.M(14.0f));
                                        ImageReceiver imageReceiver2 = i89Var.e0;
                                        imageReceiver2.v0 = true;
                                        imageReceiver2.u0 = true;
                                        imageReceiver2.M(1);
                                        ImageReceiver imageReceiver3 = i89Var.e0;
                                        imageReceiver3.x0 = true;
                                        imageReceiver3.d0(mp5.b(tL_availableReaction.activate_animation), "140_140", f4, null, tL_availableReaction, 1);
                                    }
                                } else if (k89Var.g != 0) {
                                    wl wlVar = new wl(24, i5, k89Var.g);
                                    i89Var.f0 = wlVar;
                                    wlVar.b(view);
                                }
                            }
                        }
                        this.M.set((int) rectF2.left, (int) rectF2.top, (int) rectF2.right, (int) rectF2.bottom);
                        if (interpolation > 0.0f) {
                            ImageReceiver imageReceiver4 = i89Var.e0;
                            if (imageReceiver4 != null) {
                                imageReceiver4.k0(rectF2);
                                i89Var.e0.setAlpha(interpolation);
                                i89Var.e0.h(canvas, null);
                            } else {
                                wl wlVar2 = i89Var.f0;
                                if (wlVar2 != null) {
                                    wlVar2.setBounds((int) rectF2.left, (int) rectF2.top, (int) rectF2.right, (int) rectF2.bottom);
                                    i89Var.f0.setAlpha((int) (interpolation * 255.0f));
                                    i89Var.f0.draw(canvas);
                                }
                            }
                            qt1Var.invalidate();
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

    public final i89 k(k89 k89Var) {
        String l;
        if (k89Var.a) {
            l = "stars";
        } else {
            String str = k89Var.f;
            if (str != null) {
                l = str;
            } else {
                l = Long.toString(k89Var.g);
            }
        }
        return l(l);
    }

    public final i89 l(String str) {
        return (i89) this.u.get(str);
    }

    public final boolean m() {
        if (this.I) {
            if ((!this.p || !this.t.isEmpty()) && oa6.e(8200) && oa6.e(131072)) {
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
            i89 i89Var = (i89) arrayList.get(i4);
            i89Var.getClass();
            hn hnVar = i89Var.F;
            oy2 oy2Var = i89Var.E;
            if (i89Var.R) {
                i89Var.z = hl.M(42.0f);
                i89Var.A = hl.M(26.0f);
                if (i89Var.t) {
                    i89Var.z = (int) (hnVar.d + hl.M(8.0f) + i89Var.z);
                } else if (oy2Var != null && i89Var.v > 1) {
                    i89Var.z = jl9.v(8.0f, (int) Math.ceil(oy2Var.m), i89Var.z);
                }
            } else {
                int M2 = hl.M(20.0f) + hl.M(8.0f);
                if (i89Var.C != null) {
                    f2 = 6.0f;
                } else {
                    f2 = 4.0f;
                }
                i89Var.z = hl.M(f2) + M2;
                if (i89Var.S != null && i89Var.T.size() > 0) {
                    i89Var.T.size();
                    if (i89Var.T.size() > 1) {
                        i3 = i89Var.T.size() - 1;
                    } else {
                        i3 = 0;
                    }
                    i89Var.z = (int) ((hl.M(20.0f) * i3 * 0.8f) + hl.M(20.0f) + hl.M(2.0f) + hl.M(1.0f) + i89Var.z);
                    i89Var.S.o = hl.M(26.0f);
                } else if (i89Var.t) {
                    i89Var.z = (int) (hnVar.d + hl.M(8.0f) + i89Var.z);
                } else {
                    int ceil = (int) Math.ceil(oy2Var.m);
                    int i9 = i89Var.z;
                    if (ceil > 0) {
                        i89Var.z = jl9.v(8.0f, (int) Math.ceil(oy2Var.m), i9);
                    } else {
                        i89Var.z = i9 - hl.M(1.0f);
                    }
                }
                i89Var.A = hl.M(26.0f);
            }
            if (i89Var.z + i5 > i) {
                arrayList2.add(Integer.valueOf(i5));
                i7 = jl9.v(4.0f, i89Var.A, i7);
                i8++;
                i5 = 0;
            }
            i89Var.w = i5;
            i89Var.x = i7;
            i89Var.y = i8;
            i5 = jl9.v(4.0f, i89Var.z, i5);
            if (i5 > i6) {
                i6 = i5;
            }
            i4++;
        }
        arrayList2.add(Integer.valueOf(i5));
        if (i2 == 5 && !arrayList.isEmpty()) {
            int i10 = ((i89) arrayList.get(0)).x;
            int i11 = 0;
            for (int i12 = 0; i12 < arrayList.size(); i12++) {
                if (((i89) arrayList.get(i12)).x != i10) {
                    int i13 = i12 - 1;
                    int i14 = i - (((i89) arrayList.get(i13)).w + ((i89) arrayList.get(i13)).z);
                    while (i11 < i12) {
                        ((i89) arrayList.get(i11)).w += i14;
                        i11++;
                    }
                    i11 = i12;
                }
            }
            int size = arrayList.size() - 1;
            int i15 = i - (((i89) arrayList.get(size)).w + ((i89) arrayList.get(size)).z);
            while (i11 <= size) {
                ((i89) arrayList.get(i11)).w += i15;
                i11++;
            }
        } else if (i2 == 1 && !arrayList.isEmpty()) {
            for (int i16 = 0; i16 < arrayList.size(); i16++) {
                i89 i89Var2 = (i89) arrayList.get(i16);
                int i17 = i89Var2.y;
                if (i17 >= 0 && i17 < arrayList2.size()) {
                    f = ((Integer) arrayList2.get(i89Var2.y)).intValue();
                } else {
                    f = 0.0f;
                }
                i89Var2.w = (int) dp1.z(i, f, 2.0f, i89Var2.w);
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
            M = hl.M(26.0f);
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
            ((i89) arrayList.get(i)).b();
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
                hashMap.put(((i89) arrayList.get(i)).n, (i89) arrayList.get(i));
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

    public final void r(defpackage.a77 r22, boolean r23, defpackage.trb r24) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.l89.r(a77, boolean, trb):void");
    }
}
