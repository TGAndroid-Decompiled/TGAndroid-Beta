package defpackage;

import android.animation.ValueAnimator;
import android.app.Dialog;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.WeakHashMap;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.e;
public class qj7 extends Dialog implements r28 {
    public float A0;
    public final Rect B0;
    public ValueAnimator C0;
    public boolean D0;
    public dg2 E0;
    public t3c F0;
    public Paint G0;
    public float H;
    public final fj7 I;
    public final lj7 J;
    public final fj7 K;
    public long L;
    public pn M;
    public final mj7 N;
    public final rp2 O;
    public final xg7 P;
    public final ArrayList Q;
    public int R;
    public final jv6 S;
    public dg2 T;
    public int U;
    public u02 V;
    public final Paint W;
    public c X;
    public kz1 Y;
    public e22 Z;
    public final Context a;
    public hj7 a0;
    public final z6c b;
    public int b0;
    public final int c;
    public ViewGroup c0;
    public x26 d;
    public final gj7 d0;
    public Bitmap e;
    public boolean e0;
    public BitmapShader f;
    public float f0;
    public FrameLayout g0;
    public Paint h;
    public ij7 h0;
    public boolean i0;
    public boolean j0;
    public boolean k0;
    public final y7b l0;
    public final eb5 m0;
    public Matrix n;
    public final jo0 n0;
    public RectF o0;
    public tq4 p0;
    public tz q0;
    public boolean r;
    public final int[] r0;
    public boolean s;
    public boolean s0;
    public boolean t0;
    public final int[] u0;
    public final float[] v0;
    public boolean w;
    public boolean w0;
    public boolean x;
    public boolean x0;
    public boolean y;
    public dg2 y0;
    public float z0;

    public qj7(Context context, z6c z6cVar) {
        super(context, 2131755352);
        int i = yuc.w0;
        this.c = i;
        this.d = x26.e;
        this.Q = new ArrayList();
        this.S = new jv6();
        this.W = new Paint(1);
        this.r0 = new int[2];
        this.u0 = new int[2];
        this.v0 = new float[4];
        this.x0 = false;
        this.B0 = new Rect();
        this.a = context;
        this.b = z6cVar;
        cn.T(getWindow());
        fj7 fj7Var = new fj7(this, context, (byte) 1);
        this.I = fj7Var;
        this.l0 = y7b.d(1, fj7Var, fj7Var);
        fj7Var.setOnClickListener(new View.OnClickListener(this) {
            public final qj7 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                qj7 qj7Var = this.b;
                switch (b) {
                    case 0:
                        qj7Var.onBackPressed();
                        return;
                    default:
                        qj7Var.onBackPressed();
                        return;
                }
            }
        });
        fj7Var.getViewTreeObserver().addOnGlobalFocusChangeListener(new ib2(this, (byte) 1));
        eb5 eb5Var = new eb5();
        this.m0 = eb5Var;
        jo0 jo0Var = new jo0(eb5Var, eb5Var, eb5Var);
        this.n0 = jo0Var;
        jo0Var.h = new r4d(fj7Var);
        jo0Var.i = fj7Var;
        lj7 lj7Var = new lj7(this, context, z6cVar);
        this.J = lj7Var;
        lj7Var.setClipToPadding(false);
        fj7Var.addView(lj7Var, eff.e(-1, -1, 119));
        mo4 mo4Var = new mo4(this, (byte) 19);
        WeakHashMap weakHashMap = b3d.a;
        t2d.i(fj7Var, mo4Var);
        mj7 mj7Var = new mj7(this, context, z6cVar);
        this.N = mj7Var;
        mj7Var.setOnClickListener(new View.OnClickListener(this) {
            public final qj7 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                qj7 qj7Var = this.b;
                switch (b) {
                    case 0:
                        qj7Var.onBackPressed();
                        return;
                    default:
                        qj7Var.onBackPressed();
                        return;
                }
            }
        });
        mj7Var.setOnItemClickListener(new cp4(this, (byte) 14));
        mj7Var.setOnScrollListener(new zs2(this, (byte) 29));
        mj7Var.setItemAnimator(new ff2(null, mj7Var, z6cVar));
        xg7 xg7Var = new xg7(this, (byte) 2);
        this.P = xg7Var;
        xg7Var.O = new vt0(this, (byte) 11);
        mj7Var.setLayoutManager(xg7Var);
        mj7Var.i(new wm3((byte) 9));
        rp2 rp2Var = new rp2(this, context, z6cVar, (byte) 1);
        this.O = rp2Var;
        mj7Var.setAdapter(rp2Var);
        mj7Var.setVerticalScrollBarEnabled(false);
        mj7Var.setOverScrollMode(2);
        lj7Var.addView(mj7Var, eff.c(-2.0f, -1));
        fj7 fj7Var2 = new fj7(this, context, (byte) 0);
        this.K = fj7Var2;
        fj7Var.addView(fj7Var2, eff.c(-1.0f, -1));
        this.d0 = new gj7(this, fj7Var2, i);
    }

    public final void a(e eVar) {
        aa3 aa3Var;
        if (this.h0 == null && eVar != null) {
            int i = this.c;
            cq7.w1(i).G0();
            FrameLayout frameLayout = new FrameLayout(this.a);
            this.g0 = frameLayout;
            frameLayout.setClipChildren(false);
            this.g0.setClipToPadding(false);
            this.g0.setPadding(0, 0, 0, cn.M(24.0f));
            ?? bl9Var = new bl9(5, this.c, this.b, getContext(), null);
            this.h0 = bl9Var;
            bl9Var.setClipChildren(false);
            this.h0.setClipToPadding(false);
            this.h0.setPadding(cn.M(4.0f), cn.M(22.0f), cn.M(4.0f), cn.M(22.0f));
            this.h0.setDelegate(new jj7(this, eVar));
            this.h0.setTop(false);
            this.h0.setClipChildren(false);
            this.h0.setClipToPadding(false);
            this.h0.setVisibility(0);
            this.h0.setHint(uo6.M0(2131754436, null));
            this.h0.setBubbleOffset(cn.M(-25.0f));
            this.h0.setMiniBubblesOffset(cn.M(2.0f));
            this.J.addView(this.g0, eff.d(-2, 300.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
            this.g0.addView(this.h0, eff.d(-1, 116.0f, 83, 0.0f, 0.0f, 0.0f, 0.0f));
            this.h0.setScaleY(0.4f);
            this.h0.setScaleX(0.4f);
            this.h0.setAlpha(0.0f);
            TLRPC.messages_AvailableEffects messages_availableeffects = cq7.w1(i).f5;
            if (messages_availableeffects != null && !messages_availableeffects.effects.isEmpty()) {
                u();
            } else {
                v28.f(i).b(this, v28.A3);
            }
            ij7 ij7Var = this.h0;
            if (ij7Var != null && !ij7Var.k1) {
                ij7Var.k1 = true;
                ij7Var.l1 = true;
                ea3 ea3Var = ij7Var.B0;
                if (ea3Var != null && (aa3Var = ea3Var.m) != null && !aa3Var.P1) {
                    aa3Var.P1 = true;
                    aa3Var.Q1 = true;
                    uha uhaVar = aa3Var.l0;
                    if (uhaVar != null) {
                        uhaVar.invalidate();
                    }
                    kha khaVar = aa3Var.m0;
                    if (khaVar != null) {
                        khaVar.invalidate();
                    }
                }
            }
            new pa6(this.I, false, new bi7(this, (byte) 1));
        }
    }

    public final void b(int[] iArr) {
        tz tzVar = this.q0;
        if (tzVar != null) {
            int[] iArr2 = (int[]) tzVar.c;
            j9d j9dVar = (j9d) tzVar.d;
            if (!tzVar.b || (!j9dVar.O3 && j9dVar.isAttachedToWindow() && !j9dVar.V1.isEmpty())) {
                int[] iArr3 = j9dVar.P3;
                RectF rectF = j9dVar.V1;
                j9dVar.getLocationOnScreen(iArr3);
                iArr2[0] = (int) (rectF.centerX() + iArr3[0]);
                iArr2[1] = (int) (rectF.centerY() + iArr3[1]);
                tzVar.b = true;
            }
            int i = iArr2[0];
            int[] iArr4 = this.r0;
            iArr4[0] = i;
            iArr4[1] = iArr2[1];
            iArr[0] = cn.M(22.0f) + ((i - this.Z.l()) - cn.M(6.0f));
            iArr[1] = cn.M(22.0f) + (iArr4[1] - this.Z.getHeight());
            return;
        }
        this.Z.getLocationOnScreen(iArr);
        iArr[0] = bs1.h(6.0f, this.Z.getWidth() - this.Z.l(), iArr[0]);
    }

    public final void c(Runnable runnable, boolean z) {
        boolean z2;
        ij7 ij7Var;
        ViewGroup viewGroup;
        ValueAnimator valueAnimator = this.C0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        if (z && (viewGroup = this.c0) != null && (viewGroup instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout)) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2) {
            o8.i((ActionBarPopupWindow$ActionBarPopupWindowLayout) this.c0);
        }
        float f = 0.0f;
        if (!z && (ij7Var = this.h0) != null && this.i0) {
            ij7Var.b();
            if (this.h0.getReactionsWindow() != null && this.h0.getReactionsWindow().a != null) {
                this.h0.getReactionsWindow().a.animate().alpha(0.0f).setDuration(180L).start();
            }
            this.h0.animate().alpha(0.01f).translationY(-cn.M(12.0f)).scaleX(0.6f).scaleY(0.6f).setDuration(180L).start();
        }
        this.w = true;
        this.s = !z;
        this.N.invalidate();
        this.x = true;
        this.y = true;
        float f2 = this.H;
        if (z) {
            f = 1.0f;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
        this.C0 = ofFloat;
        ofFloat.addUpdateListener(new v40((byte) 6, this, z2));
        this.C0.addListener(new x5(this, z, z2, runnable));
        this.C0.setInterpolator(k93.h);
        this.C0.setDuration(350L);
        this.C0.start();
    }

    public final void d(qh7 qh7Var) {
        lh7 j = j(qh7Var);
        if (j != null) {
            j.a();
            ArrayList arrayList = j.d;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                e((qh7) obj);
            }
            return;
        }
        e(qh7Var);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        TLRPC.messages_AvailableEffects messages_availableeffects;
        if (i == v28.A3 && (messages_availableeffects = cq7.w1(this.c).f5) != null && !messages_availableeffects.effects.isEmpty()) {
            u();
        }
    }

    @Override
    public final void dismiss() {
        if (this.x0) {
            return;
        }
        this.x0 = true;
        hj7 hj7Var = this.a0;
        if (hj7Var != null) {
            hj7Var.invalidate();
        }
        e22 e22Var = this.Z;
        if (e22Var != null) {
            e22Var.invalidate();
        }
        c(new bj7(this, (byte) 2), false);
        this.I.invalidate();
        v28.f(this.c).n(this, v28.A3);
    }

    public final void e(qh7 qh7Var) {
        dg2 dg2Var;
        mj7 mj7Var = this.N;
        if (mj7Var == null) {
            return;
        }
        int i = 0;
        int i2 = 0;
        while (true) {
            if (i2 < mj7Var.getChildCount()) {
                View childAt = mj7Var.getChildAt(i2);
                if (childAt instanceof dg2) {
                    dg2Var = (dg2) childAt;
                    if (dg2Var.getMessageObject() == qh7Var) {
                        break;
                    }
                }
                i2++;
            } else {
                dg2Var = null;
                break;
            }
        }
        dg2 dg2Var2 = dg2Var;
        int i3 = -1;
        while (true) {
            ArrayList arrayList = this.Q;
            if (i >= arrayList.size()) {
                break;
            }
            if (arrayList.get(i) == qh7Var) {
                i3 = (arrayList.size() - 1) - i;
            }
            i++;
        }
        if (dg2Var2 == null) {
            mj7Var.getAdapter().g(i3);
            return;
        }
        qh7Var.M1 = true;
        dg2Var2.L3(qh7Var, dg2Var2.getCurrentMessagesGroup(), dg2Var2.U2(), dg2Var2.V2(), dg2Var2.L2());
        mj7Var.getAdapter().g(i3);
    }

    public final void f(boolean z) {
        this.r = z;
        dismiss();
    }

    public final void g() {
        if (this.x0) {
            return;
        }
        this.x0 = true;
        y7b.f(false);
        y7b y7bVar = this.l0;
        if (y7bVar != null) {
            y7bVar.b(this.I);
        }
        super.dismiss();
        v28.f(this.c).n(this, v28.A3);
    }

    public final void h(float f, float f2, float f3, float f4, Canvas canvas) {
        if (this.F0 != null && this.G0 != null) {
            float f5 = (f + f3) / 2.0f;
            float f6 = (f2 + f4) / 2.0f;
            float M = cn.M(28.0f) + this.F0.c;
            RectF rectF = cn.P;
            float f7 = M / 2.0f;
            float f8 = f5 - f7;
            float M2 = cn.M(32.0f) / 2.0f;
            rectF.set(f8, f6 - M2, f5 + f7, f6 + M2);
            canvas.save();
            canvas.drawRoundRect(rectF, M2, M2, this.G0);
            this.F0.c(f8 + cn.M(14.0f), f6, 1.0f, -1, canvas);
            canvas.restore();
        }
    }

    public final long i() {
        qh7 messageObject;
        if (!this.t0 && this.h0 != null) {
            if (this.o0 != null) {
                this.t0 = true;
                return this.L;
            }
            dg2 dg2Var = this.T;
            if (dg2Var != null && (messageObject = dg2Var.getMessageObject()) != null) {
                TLRPC.Message message = messageObject.k;
                if ((message.flags2 & 4) != 0) {
                    this.t0 = true;
                    return message.effect;
                }
                return 0L;
            }
            return 0L;
        }
        return 0L;
    }

    @Override
    public final boolean isShowing() {
        return !this.x0;
    }

    public final lh7 j(qh7 qh7Var) {
        if (qh7Var.g1() != 0) {
            lh7 lh7Var = (lh7) this.S.f(qh7Var.g1());
            if (lh7Var == null || (lh7Var.d.size() > 1 && lh7Var.e(qh7Var) != null)) {
                return lh7Var;
            }
            return null;
        }
        return null;
    }

    public final void k() {
        super.dismiss();
    }

    public final void l() {
        super.dismiss();
    }

    public final void n(boolean z) {
        xg7 xg7Var;
        int i;
        mj7 mj7Var = this.N;
        if (mj7Var != null && mj7Var.getAdapter() != null && (xg7Var = this.P) != null) {
            int b = mj7Var.getAdapter().b();
            if (z) {
                if (b > 10) {
                    i = b % 10;
                } else {
                    i = 0;
                }
            } else {
                i = b - 1;
            }
            xg7Var.h1(i, cn.M(12.0f), z);
            this.D0 = z;
        }
    }

    public final void o(boolean z, float f) {
        tz tzVar = this.q0;
        if (tzVar != null) {
            j9d j9dVar = (j9d) tzVar.d;
            j9dVar.O3 = z;
            j9dVar.invalidate();
            return;
        }
        e22 e22Var = this.Z;
        if (e22Var != null) {
            if (z) {
                f = 0.0f;
            }
            e22Var.setAlpha(f);
        }
    }

    @Override
    public final void onBackPressed() {
        if (this.e0) {
            cn.x1(getCurrentFocus());
            this.e0 = false;
            return;
        }
        ij7 ij7Var = this.h0;
        if (ij7Var != null && ij7Var.getReactionsWindow() != null) {
            if (!this.h0.getReactionsWindow().D) {
                this.h0.getReactionsWindow().d();
                return;
            }
            return;
        }
        this.t0 = true;
        super.onBackPressed();
    }

    @Override
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Window window = getWindow();
        window.setWindowAnimations(2131755178);
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
        fj7 fj7Var = this.I;
        setContentView(fj7Var, layoutParams);
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.width = -1;
        attributes.height = -1;
        attributes.gravity = 119;
        attributes.dimAmount = 0.0f;
        attributes.softInputMode = 16;
        attributes.flags = (attributes.flags & (-3)) | (-1945959040);
        window.setAttributes(attributes);
        fj7Var.setSystemUiVisibility(256);
        cn.n3(fj7Var, !d7c.I.o());
    }

    public final void p(long j) {
        int i;
        qh7 qh7Var;
        TLRPC.TL_availableEffect b1;
        this.L = j;
        boolean i2 = this.S.i();
        ArrayList arrayList = this.Q;
        if (!i2 && arrayList.size() >= 10) {
            i = arrayList.size() % 10;
        } else {
            i = 0;
        }
        if (i >= 0 && i < arrayList.size()) {
            qh7Var = (qh7) arrayList.get(i);
        } else {
            qh7Var = null;
        }
        if (qh7Var != null) {
            TLRPC.Message message = qh7Var.k;
            message.flags2 |= 4;
            message.effect = j;
        }
        if (this.h0 != null && (b1 = cq7.w1(this.c).b1(j)) != null) {
            this.h0.setSelectedReactionAnimated(pl9.e(b1));
        }
    }

    public final void q(d76 d76Var) {
        int i = d7c.y8;
        z6c z6cVar = this.b;
        d76Var.W(d7c.q1(0.06f, d7c.u0(i, z6cVar)));
        d76Var.T(this.n0, che.k(z6cVar), false);
        ViewGroup viewGroup = d76Var.H;
        this.c0 = viewGroup;
        this.J.addView(viewGroup, eff.c(-2.0f, -2));
    }

    public final void r(ArrayList arrayList) {
        jv6 jv6Var;
        dg2 dg2Var;
        int i;
        int i2;
        dg2 dg2Var2;
        ArrayList arrayList2;
        lh7 lh7Var;
        int i3 = 0;
        int i4 = 0;
        while (true) {
            int size = arrayList.size();
            jv6Var = this.S;
            if (i4 >= size) {
                break;
            }
            qh7 qh7Var = (qh7) arrayList.get(i4);
            if (qh7Var.J2()) {
                lh7 lh7Var2 = (lh7) jv6Var.f(qh7Var.h1());
                if (lh7Var2 == null) {
                    lh7Var2 = new lh7();
                    lh7Var2.n = false;
                    long g1 = qh7Var.g1();
                    lh7Var2.a = g1;
                    jv6Var.k(g1, lh7Var2);
                }
                ArrayList arrayList3 = lh7Var2.d;
                if (lh7Var2.e(qh7Var) == null) {
                    int i5 = 0;
                    while (true) {
                        if (i5 < arrayList3.size()) {
                            if (((qh7) arrayList3.get(i5)).i1() != qh7Var.i1()) {
                                i5++;
                            }
                        } else {
                            arrayList3.add(qh7Var);
                            break;
                        }
                    }
                }
            } else if (qh7Var.h1() != 0) {
                qh7Var.k.grouped_id = 0L;
                qh7Var.e = 0L;
            }
            i4++;
        }
        for (int i6 = 0; i6 < jv6Var.m(); i6++) {
            ((lh7) jv6Var.n(i6)).a();
        }
        ArrayList arrayList4 = this.Q;
        arrayList4.addAll(arrayList);
        int i7 = 0;
        while (i7 < arrayList4.size()) {
            int i8 = this.R;
            qh7 qh7Var2 = (qh7) arrayList4.get(i7);
            if (getContext() == null) {
                i = i7;
                i2 = 0;
            } else {
                dg2 dg2Var3 = this.E0;
                if (dg2Var3 == null) {
                    dg2 dg2Var4 = new dg2(getContext(), this.c, true, null, this.b);
                    this.E0 = dg2Var4;
                    dg2Var = dg2Var4;
                } else {
                    dg2Var = dg2Var3;
                }
                dg2Var.l6 = false;
                dg2Var.n6 = false;
                dg2Var.o6 = false;
                dg2Var.p6 = false;
                dg2Var.q6 = false;
                lh7 lh7Var3 = (lh7) jv6Var.f(qh7Var2.g1());
                rf2 rf2Var = dg2Var.X0;
                rf2Var.s0 = true;
                rf2 rf2Var2 = dg2Var.I7;
                rf2Var2.s0 = true;
                ImageReceiver imageReceiver = dg2Var.b8;
                imageReceiver.s0 = true;
                ImageReceiver imageReceiver2 = dg2Var.N7;
                imageReceiver2.s0 = true;
                if (lh7Var3 != null) {
                    ArrayList arrayList5 = lh7Var3.d;
                    if (arrayList5.size() != 1) {
                        if (arrayList5.size() != lh7Var3.f.size()) {
                            lh7Var3.a();
                        }
                        dg2Var.ie = 0;
                        int i9 = 0;
                        i2 = 0;
                        while (i9 < arrayList5.size()) {
                            qh7 qh7Var3 = (qh7) arrayList5.get(i9);
                            ih7 e = lh7Var3.e(qh7Var3);
                            if (e != null && (e.l & 4) != 0) {
                                dg2 dg2Var5 = dg2Var;
                                arrayList2 = arrayList5;
                                lh7Var = lh7Var3;
                                dg2Var5.K3(qh7Var3, lh7Var, false, false, false, false);
                                dg2Var2 = dg2Var5;
                                i2 += dg2Var2.j7;
                            } else {
                                lh7 lh7Var4 = lh7Var3;
                                dg2Var2 = dg2Var;
                                arrayList2 = arrayList5;
                                lh7Var = lh7Var4;
                            }
                            i9++;
                            lh7 lh7Var5 = lh7Var;
                            arrayList5 = arrayList2;
                            dg2Var = dg2Var2;
                            lh7Var3 = lh7Var5;
                        }
                        i = i7;
                    }
                }
                i = i7;
                dg2Var.K3(qh7Var2, lh7Var3, false, false, false, false);
                rf2Var.s0 = false;
                rf2Var2.s0 = false;
                imageReceiver.s0 = false;
                imageReceiver2.s0 = false;
                dg2Var.i4();
                i2 = dg2Var.j7;
            }
            this.R = Math.max(i8, i2);
            i7 = i + 1;
        }
        mj7 mj7Var = this.N;
        mj7Var.getAdapter().f();
        int b = mj7Var.getAdapter().b();
        if (b > 10) {
            i3 = b % 10;
        }
        this.P.h1(i3, cn.M(12.0f), true);
    }

    public final e22 s(e22 e22Var, boolean z, View.OnClickListener onClickListener) {
        this.Z = e22Var;
        hj7 hj7Var = new hj7(this, getContext(), e22Var.d, this.b, e22Var, z);
        this.a0 = hj7Var;
        hj7Var.setScaleX(this.Z.getScaleX());
        this.a0.setScaleY(this.Z.getScaleY());
        e22 e22Var2 = this.Z;
        hj7 hj7Var2 = this.a0;
        hj7Var2.K = e22Var2.K;
        hj7Var2.w0 = e22Var2.w0;
        hj7Var2.i0.t(e22Var2.i0.i, false, true);
        hj7Var2.j0 = e22Var2.j0;
        hj7Var2.setEmoji(e22Var2.n.f[0]);
        hj7Var2.i(e22Var2.x, e22Var2.w, true);
        hj7Var2.V.f(true, e22Var2.V.c);
        hj7Var2.I.f(true, e22Var2.I.c);
        int i = e22Var2.O;
        int i2 = e22Var2.P;
        hj7Var2.O = i;
        hj7Var2.P = i2;
        float f = e22Var2.S;
        float f2 = e22Var2.T;
        hj7Var2.S = f;
        hj7Var2.T = f2;
        this.a0.V.f(true, e22Var.V.c);
        this.a0.setOnClickListener(onClickListener);
        this.J.addView(this.a0, new ViewGroup.LayoutParams(e22Var.getWidth(), e22Var.getHeight()));
        e22 e22Var3 = this.Z;
        e22Var.getHeight();
        this.b0 = e22Var3.m();
        b(this.u0);
        return this.a0;
    }

    @Override
    public final void show() {
        if (!cn.O1(getContext())) {
            return;
        }
        y7b.f(true);
        super.show();
        final float alpha = this.Z.getAlpha();
        o(true, alpha);
        qba.d(new vwc() {
            @Override
            public final void a(Object obj, Object obj2) {
                qj7 qj7Var = qj7.this;
                qj7Var.o(false, alpha);
                qj7Var.e = (Bitmap) obj;
                Paint paint = new Paint(1);
                qj7Var.h = paint;
                Bitmap bitmap = qj7Var.e;
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                BitmapShader bitmapShader = new BitmapShader(bitmap, tileMode, tileMode);
                qj7Var.f = bitmapShader;
                paint.setShader(bitmapShader);
                qj7Var.n = new Matrix();
                eb5 eb5Var = qj7Var.m0;
                eb5Var.b((Bitmap) obj2);
                un0.d(eb5Var, qj7Var.I);
                ViewGroup viewGroup = qj7Var.c0;
                if (viewGroup != null) {
                    viewGroup.invalidate();
                }
            }
        });
        fj7 fj7Var = this.K;
        if (fj7Var != null) {
            fj7Var.bringToFront();
        }
        c(null, true);
    }

    public final void t(long j) {
        TLRPC.Message message;
        TLRPC.MessageMedia messageMedia;
        boolean z;
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        t3c t3cVar = null;
        if (i > 0) {
            t3cVar = new t3c(eib.j1(false, uo6.H(',', "UnlockPaidContent", (int) j), 0.7f, null), 14.0f, cn.o());
        }
        this.F0 = t3cVar;
        if (this.G0 == null) {
            Paint paint = new Paint(1);
            this.G0 = paint;
            paint.setColor(1073741824);
        }
        this.N.invalidate();
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.Q;
            if (i2 < arrayList.size()) {
                qh7 qh7Var = (qh7) arrayList.get(i2);
                if (qh7Var != null && (message = qh7Var.k) != null && (messageMedia = message.media) != null) {
                    if (i > 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    messageMedia.spoiler = z;
                }
                i2++;
            } else {
                this.O.f();
                return;
            }
        }
    }

    public final void u() {
        if (this.i0) {
            return;
        }
        this.j0 = false;
        this.i0 = true;
        this.h0.m(null, null, true);
        this.h0.animate().scaleY(1.0f).scaleX(1.0f).alpha(1.0f).setDuration(420L).setInterpolator(k93.h).start();
        this.h0.p(false);
    }

    public void m(long j) {
    }
}
