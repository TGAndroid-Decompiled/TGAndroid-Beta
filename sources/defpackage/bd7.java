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
public class bd7 extends Dialog implements nv7 {
    public boolean A0;
    public yd2 B0;
    public tub C0;
    public Paint D0;
    public float E;
    public final qc7 F;
    public final wc7 G;
    public final qc7 H;
    public long I;
    public om J;
    public final xc7 K;
    public final on2 L;
    public final ha7 M;
    public final ArrayList N;
    public int O;
    public final to6 P;
    public yd2 Q;
    public int R;
    public az1 S;
    public final Paint T;
    public c U;
    public rx1 V;
    public i02 W;
    public sc7 X;
    public int Y;
    public ViewGroup Z;
    public final Context a;
    public final rc7 a0;
    public final yxb b;
    public boolean b0;
    public final int c;
    public float c0;
    public uw5 d;
    public FrameLayout d0;
    public Bitmap e;
    public tc7 e0;
    public BitmapShader f;
    public boolean f0;
    public boolean g0;
    public Paint h;
    public boolean h0;
    public final bza i0;
    public final h55 j0;
    public final tm0 k0;
    public RectF l0;
    public vl4 m0;
    public Matrix n;
    public oy n0;
    public final int[] o0;
    public boolean p0;
    public boolean q0;
    public boolean r;
    public final int[] r0;
    public boolean s;
    public final float[] s0;
    public boolean t0;
    public boolean u0;
    public yd2 v0;
    public boolean w;
    public float w0;
    public boolean x;
    public float x0;
    public boolean y;
    public final Rect y0;
    public ValueAnimator z0;

    public bd7(Context context, yxb yxbVar) {
        super(context, 2131755352);
        int i = dlc.t0;
        this.c = i;
        this.d = uw5.e;
        this.N = new ArrayList();
        this.P = new to6();
        this.T = new Paint(1);
        this.o0 = new int[2];
        this.r0 = new int[2];
        this.s0 = new float[4];
        this.u0 = false;
        this.y0 = new Rect();
        this.a = context;
        this.b = yxbVar;
        bm.T(getWindow());
        qc7 qc7Var = new qc7(this, context, (byte) 1);
        this.F = qc7Var;
        this.i0 = bza.d(1, qc7Var, qc7Var);
        qc7Var.setOnClickListener(new View.OnClickListener(this) {
            public final bd7 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                bd7 bd7Var = this.b;
                switch (b) {
                    case 0:
                        bd7Var.onBackPressed();
                        return;
                    default:
                        bd7Var.onBackPressed();
                        return;
                }
            }
        });
        qc7Var.getViewTreeObserver().addOnGlobalFocusChangeListener(new k92(this, (byte) 1));
        h55 h55Var = new h55();
        this.j0 = h55Var;
        tm0 tm0Var = new tm0(h55Var, h55Var, h55Var);
        this.k0 = tm0Var;
        tm0Var.h = new gtc(qc7Var);
        tm0Var.i = qc7Var;
        wc7 wc7Var = new wc7(this, context, yxbVar);
        this.G = wc7Var;
        wc7Var.setClipToPadding(false);
        qc7Var.addView(wc7Var, h3f.e(-1, -1, 119));
        v64 v64Var = new v64(this);
        WeakHashMap weakHashMap = rrc.a;
        jrc.i(qc7Var, v64Var);
        xc7 xc7Var = new xc7(this, context, yxbVar);
        this.K = xc7Var;
        xc7Var.setOnClickListener(new View.OnClickListener(this) {
            public final bd7 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                bd7 bd7Var = this.b;
                switch (b) {
                    case 0:
                        bd7Var.onBackPressed();
                        return;
                    default:
                        bd7Var.onBackPressed();
                        return;
                }
            }
        });
        xc7Var.setOnItemClickListener(new zk4(this, (byte) 13));
        xc7Var.setOnScrollListener(new br2(this, (byte) 28));
        xc7Var.setItemAnimator(new cd2(null, xc7Var, yxbVar));
        ha7 ha7Var = new ha7(this, (byte) 2);
        this.M = ha7Var;
        ha7Var.O = new is1(this, (byte) 10);
        xc7Var.setLayoutManager(ha7Var);
        xc7Var.i(new js1((byte) 10));
        on2 on2Var = new on2(this, context, yxbVar, (byte) 1);
        this.L = on2Var;
        xc7Var.setAdapter(on2Var);
        xc7Var.setVerticalScrollBarEnabled(false);
        xc7Var.setOverScrollMode(2);
        wc7Var.addView(xc7Var, h3f.c(-2.0f, -1));
        qc7 qc7Var2 = new qc7(this, context, (byte) 0);
        this.H = qc7Var2;
        qc7Var.addView(qc7Var2, h3f.c(-1.0f, -1));
        this.a0 = new rc7(this, qc7Var2, i);
    }

    public final void a(e eVar) {
        v73 v73Var;
        if (this.e0 == null && eVar != null) {
            int i = this.c;
            lj7.s1(i).E0();
            FrameLayout frameLayout = new FrameLayout(this.a);
            this.d0 = frameLayout;
            frameLayout.setClipChildren(false);
            this.d0.setClipToPadding(false);
            this.d0.setPadding(0, 0, 0, bm.M(24.0f));
            ?? jd9Var = new jd9(5, this.c, this.b, getContext(), null);
            this.e0 = jd9Var;
            jd9Var.setClipChildren(false);
            this.e0.setClipToPadding(false);
            this.e0.setPadding(bm.M(4.0f), bm.M(22.0f), bm.M(4.0f), bm.M(22.0f));
            this.e0.setDelegate(new uc7(this, eVar));
            this.e0.setTop(false);
            this.e0.setClipChildren(false);
            this.e0.setClipToPadding(false);
            this.e0.setVisibility(0);
            this.e0.setHint(hi6.M0(2131754436, null));
            this.e0.setBubbleOffset(bm.M(-25.0f));
            this.e0.setMiniBubblesOffset(bm.M(2.0f));
            this.G.addView(this.d0, h3f.d(-2, 300.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
            this.d0.addView(this.e0, h3f.d(-1, 116.0f, 83, 0.0f, 0.0f, 0.0f, 0.0f));
            this.e0.setScaleY(0.4f);
            this.e0.setScaleX(0.4f);
            this.e0.setAlpha(0.0f);
            TLRPC.messages_AvailableEffects messages_availableeffects = lj7.s1(i).b5;
            if (messages_availableeffects != null && !messages_availableeffects.effects.isEmpty()) {
                u();
            } else {
                rv7.f(i).b(this, rv7.x3);
            }
            tc7 tc7Var = this.e0;
            if (tc7Var != null && !tc7Var.h1) {
                tc7Var.h1 = true;
                tc7Var.i1 = true;
                z73 z73Var = tc7Var.y0;
                if (z73Var != null && (v73Var = z73Var.m) != null && !v73Var.M1) {
                    v73Var.M1 = true;
                    v73Var.N1 = true;
                    i9a i9aVar = v73Var.i0;
                    if (i9aVar != null) {
                        i9aVar.invalidate();
                    }
                    y8a y8aVar = v73Var.j0;
                    if (y8aVar != null) {
                        y8aVar.invalidate();
                    }
                }
            }
            new d46(this.F, false, new lb7(this, (byte) 1));
        }
    }

    public final void b(int[] iArr) {
        oy oyVar = this.n0;
        if (oyVar != null) {
            int[] iArr2 = (int[]) oyVar.c;
            vxc vxcVar = (vxc) oyVar.d;
            if (!oyVar.b || (!vxcVar.L3 && vxcVar.isAttachedToWindow() && !vxcVar.S1.isEmpty())) {
                int[] iArr3 = vxcVar.M3;
                RectF rectF = vxcVar.S1;
                vxcVar.getLocationOnScreen(iArr3);
                iArr2[0] = (int) (rectF.centerX() + iArr3[0]);
                iArr2[1] = (int) (rectF.centerY() + iArr3[1]);
                oyVar.b = true;
            }
            int i = iArr2[0];
            int[] iArr4 = this.o0;
            iArr4[0] = i;
            iArr4[1] = iArr2[1];
            iArr[0] = bm.M(22.0f) + ((i - this.W.l()) - bm.M(6.0f));
            iArr[1] = bm.M(22.0f) + (iArr4[1] - this.W.getHeight());
            return;
        }
        this.W.getLocationOnScreen(iArr);
        iArr[0] = ds1.k(6.0f, this.W.getWidth() - this.W.l(), iArr[0]);
    }

    public final void c(Runnable runnable, boolean z) {
        boolean z2;
        tc7 tc7Var;
        ViewGroup viewGroup;
        ValueAnimator valueAnimator = this.z0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        if (z && (viewGroup = this.Z) != null && (viewGroup instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout)) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2) {
            o8.i((ActionBarPopupWindow$ActionBarPopupWindowLayout) this.Z);
        }
        float f = 0.0f;
        if (!z && (tc7Var = this.e0) != null && this.f0) {
            tc7Var.b();
            if (this.e0.getReactionsWindow() != null && this.e0.getReactionsWindow().a != null) {
                this.e0.getReactionsWindow().a.animate().alpha(0.0f).setDuration(180L).start();
            }
            this.e0.animate().alpha(0.01f).translationY(-bm.M(12.0f)).scaleX(0.6f).scaleY(0.6f).setDuration(180L).start();
        }
        this.w = true;
        this.s = !z;
        this.K.invalidate();
        this.x = true;
        this.y = true;
        float f2 = this.E;
        if (z) {
            f = 1.0f;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
        this.z0 = ofFloat;
        ofFloat.addUpdateListener(new k30((byte) 6, this, z2));
        this.z0.addListener(new x5(this, z, z2, runnable));
        this.z0.setInterpolator(f73.h);
        this.z0.setDuration(350L);
        this.z0.start();
    }

    public final void d(ab7 ab7Var) {
        va7 j = j(ab7Var);
        if (j != null) {
            j.a();
            ArrayList arrayList = j.d;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                e((ab7) obj);
            }
            return;
        }
        e(ab7Var);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        TLRPC.messages_AvailableEffects messages_availableeffects;
        if (i == rv7.x3 && (messages_availableeffects = lj7.s1(this.c).b5) != null && !messages_availableeffects.effects.isEmpty()) {
            u();
        }
    }

    @Override
    public final void dismiss() {
        if (this.u0) {
            return;
        }
        this.u0 = true;
        sc7 sc7Var = this.X;
        if (sc7Var != null) {
            sc7Var.invalidate();
        }
        i02 i02Var = this.W;
        if (i02Var != null) {
            i02Var.invalidate();
        }
        c(new mc7(this, (byte) 2), false);
        this.F.invalidate();
        rv7.f(this.c).n(this, rv7.x3);
    }

    public final void e(ab7 ab7Var) {
        yd2 yd2Var;
        xc7 xc7Var = this.K;
        if (xc7Var == null) {
            return;
        }
        int i = 0;
        int i2 = 0;
        while (true) {
            if (i2 < xc7Var.getChildCount()) {
                View childAt = xc7Var.getChildAt(i2);
                if (childAt instanceof yd2) {
                    yd2Var = (yd2) childAt;
                    if (yd2Var.getMessageObject() == ab7Var) {
                        break;
                    }
                }
                i2++;
            } else {
                yd2Var = null;
                break;
            }
        }
        yd2 yd2Var2 = yd2Var;
        int i3 = -1;
        while (true) {
            ArrayList arrayList = this.N;
            if (i >= arrayList.size()) {
                break;
            }
            if (arrayList.get(i) == ab7Var) {
                i3 = (arrayList.size() - 1) - i;
            }
            i++;
        }
        if (yd2Var2 == null) {
            xc7Var.getAdapter().g(i3);
            return;
        }
        ab7Var.M1 = true;
        yd2Var2.B3(ab7Var, yd2Var2.getCurrentMessagesGroup(), yd2Var2.L2(), yd2Var2.M2(), yd2Var2.C2(), false);
        xc7Var.getAdapter().g(i3);
    }

    public final void f(boolean z) {
        this.r = z;
        dismiss();
    }

    public final void g() {
        if (this.u0) {
            return;
        }
        this.u0 = true;
        bza.f(false);
        bza bzaVar = this.i0;
        if (bzaVar != null) {
            bzaVar.b(this.F);
        }
        super.dismiss();
        rv7.f(this.c).n(this, rv7.x3);
    }

    public final void h(float f, float f2, float f3, float f4, Canvas canvas) {
        if (this.C0 != null && this.D0 != null) {
            float f5 = (f + f3) / 2.0f;
            float f6 = (f2 + f4) / 2.0f;
            float M = bm.M(28.0f) + this.C0.c;
            RectF rectF = bm.P;
            float f7 = M / 2.0f;
            float f8 = f5 - f7;
            float M2 = bm.M(32.0f) / 2.0f;
            rectF.set(f8, f6 - M2, f5 + f7, f6 + M2);
            canvas.save();
            canvas.drawRoundRect(rectF, M2, M2, this.D0);
            this.C0.c(f8 + bm.M(14.0f), f6, 1.0f, -1, canvas);
            canvas.restore();
        }
    }

    public final long i() {
        ab7 messageObject;
        if (!this.q0 && this.e0 != null) {
            if (this.l0 != null) {
                this.q0 = true;
                return this.I;
            }
            yd2 yd2Var = this.Q;
            if (yd2Var != null && (messageObject = yd2Var.getMessageObject()) != null) {
                TLRPC.Message message = messageObject.k;
                if ((message.flags2 & 4) != 0) {
                    this.q0 = true;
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
        return !this.u0;
    }

    public final va7 j(ab7 ab7Var) {
        if (ab7Var.d1() != 0) {
            va7 va7Var = (va7) this.P.f(ab7Var.d1());
            if (va7Var == null || (va7Var.d.size() > 1 && va7Var.d(ab7Var) != null)) {
                return va7Var;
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
        ha7 ha7Var;
        int i;
        xc7 xc7Var = this.K;
        if (xc7Var != null && xc7Var.getAdapter() != null && (ha7Var = this.M) != null) {
            int b = xc7Var.getAdapter().b();
            if (z) {
                if (b > 10) {
                    i = b % 10;
                } else {
                    i = 0;
                }
            } else {
                i = b - 1;
            }
            ha7Var.h1(i, bm.M(12.0f), z);
            this.A0 = z;
        }
    }

    public final void o(boolean z, float f) {
        oy oyVar = this.n0;
        if (oyVar != null) {
            vxc vxcVar = (vxc) oyVar.d;
            vxcVar.L3 = z;
            vxcVar.invalidate();
            return;
        }
        i02 i02Var = this.W;
        if (i02Var != null) {
            if (z) {
                f = 0.0f;
            }
            i02Var.setAlpha(f);
        }
    }

    @Override
    public final void onBackPressed() {
        if (this.b0) {
            bm.w1(getCurrentFocus());
            this.b0 = false;
            return;
        }
        tc7 tc7Var = this.e0;
        if (tc7Var != null && tc7Var.getReactionsWindow() != null) {
            if (!this.e0.getReactionsWindow().D) {
                this.e0.getReactionsWindow().d();
                return;
            }
            return;
        }
        this.q0 = true;
        super.onBackPressed();
    }

    @Override
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Window window = getWindow();
        window.setWindowAnimations(2131755178);
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
        qc7 qc7Var = this.F;
        setContentView(qc7Var, layoutParams);
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.width = -1;
        attributes.height = -1;
        attributes.gravity = 119;
        attributes.dimAmount = 0.0f;
        attributes.softInputMode = 16;
        attributes.flags = (attributes.flags & (-3)) | (-1945959040);
        window.setAttributes(attributes);
        qc7Var.setSystemUiVisibility(256);
        bm.m3(qc7Var, !cyb.I.o());
    }

    public final void p(long j) {
        int i;
        ab7 ab7Var;
        TLRPC.TL_availableEffect Z0;
        this.I = j;
        boolean i2 = this.P.i();
        ArrayList arrayList = this.N;
        if (!i2 && arrayList.size() >= 10) {
            i = arrayList.size() % 10;
        } else {
            i = 0;
        }
        if (i >= 0 && i < arrayList.size()) {
            ab7Var = (ab7) arrayList.get(i);
        } else {
            ab7Var = null;
        }
        if (ab7Var != null) {
            TLRPC.Message message = ab7Var.k;
            message.flags2 |= 4;
            message.effect = j;
        }
        if (this.e0 != null && (Z0 = lj7.s1(this.c).Z0(j)) != null) {
            this.e0.setSelectedReactionAnimated(xd9.e(Z0));
        }
    }

    public final void q(s06 s06Var) {
        int i = cyb.y8;
        yxb yxbVar = this.b;
        s06Var.W(cyb.p1(0.06f, cyb.u0(i, yxbVar)));
        s06Var.T(this.k0, q4e.k(yxbVar), false);
        ViewGroup viewGroup = s06Var.H;
        this.Z = viewGroup;
        this.G.addView(viewGroup, h3f.c(-2.0f, -2));
    }

    public final void r(ArrayList arrayList) {
        to6 to6Var;
        yd2 yd2Var;
        int i;
        int i2;
        yd2 yd2Var2;
        ArrayList arrayList2;
        va7 va7Var;
        int i3 = 0;
        int i4 = 0;
        while (true) {
            int size = arrayList.size();
            to6Var = this.P;
            if (i4 >= size) {
                break;
            }
            ab7 ab7Var = (ab7) arrayList.get(i4);
            if (ab7Var.B2()) {
                va7 va7Var2 = (va7) to6Var.f(ab7Var.e1());
                if (va7Var2 == null) {
                    va7Var2 = new va7();
                    va7Var2.n = false;
                    long d1 = ab7Var.d1();
                    va7Var2.a = d1;
                    to6Var.k(d1, va7Var2);
                }
                ArrayList arrayList3 = va7Var2.d;
                if (va7Var2.d(ab7Var) == null) {
                    int i5 = 0;
                    while (true) {
                        if (i5 < arrayList3.size()) {
                            if (((ab7) arrayList3.get(i5)).f1() != ab7Var.f1()) {
                                i5++;
                            }
                        } else {
                            arrayList3.add(ab7Var);
                            break;
                        }
                    }
                }
            } else if (ab7Var.e1() != 0) {
                ab7Var.k.grouped_id = 0L;
                ab7Var.e = 0L;
            }
            i4++;
        }
        for (int i6 = 0; i6 < to6Var.m(); i6++) {
            ((va7) to6Var.n(i6)).a();
        }
        ArrayList arrayList4 = this.N;
        arrayList4.addAll(arrayList);
        int i7 = 0;
        while (i7 < arrayList4.size()) {
            int i8 = this.O;
            ab7 ab7Var2 = (ab7) arrayList4.get(i7);
            if (getContext() == null) {
                i = i7;
                i2 = 0;
            } else {
                yd2 yd2Var3 = this.B0;
                if (yd2Var3 == null) {
                    yd2 yd2Var4 = new yd2(getContext(), this.c, true, null, this.b);
                    this.B0 = yd2Var4;
                    yd2Var = yd2Var4;
                } else {
                    yd2Var = yd2Var3;
                }
                yd2Var.i6 = false;
                yd2Var.k6 = false;
                yd2Var.l6 = false;
                yd2Var.m6 = false;
                yd2Var.n6 = false;
                va7 va7Var3 = (va7) to6Var.f(ab7Var2.d1());
                hm hmVar = yd2Var.U0;
                hmVar.p0 = true;
                ImageReceiver imageReceiver = yd2Var.F7;
                imageReceiver.p0 = true;
                ImageReceiver imageReceiver2 = yd2Var.Y7;
                imageReceiver2.p0 = true;
                ImageReceiver imageReceiver3 = yd2Var.K7;
                imageReceiver3.p0 = true;
                if (va7Var3 != null) {
                    ArrayList arrayList5 = va7Var3.d;
                    if (arrayList5.size() != 1) {
                        if (arrayList5.size() != va7Var3.f.size()) {
                            va7Var3.a();
                        }
                        yd2Var.Rd = 0;
                        int i9 = 0;
                        i2 = 0;
                        while (i9 < arrayList5.size()) {
                            ab7 ab7Var3 = (ab7) arrayList5.get(i9);
                            sa7 d = va7Var3.d(ab7Var3);
                            if (d != null && (d.l & 4) != 0) {
                                yd2 yd2Var5 = yd2Var;
                                arrayList2 = arrayList5;
                                va7Var = va7Var3;
                                yd2Var5.A3(ab7Var3, va7Var, false, false, false, false);
                                yd2Var2 = yd2Var5;
                                i2 += yd2Var2.g7;
                            } else {
                                va7 va7Var4 = va7Var3;
                                yd2Var2 = yd2Var;
                                arrayList2 = arrayList5;
                                va7Var = va7Var4;
                            }
                            i9++;
                            va7 va7Var5 = va7Var;
                            arrayList5 = arrayList2;
                            yd2Var = yd2Var2;
                            va7Var3 = va7Var5;
                        }
                        i = i7;
                    }
                }
                i = i7;
                yd2Var.A3(ab7Var2, va7Var3, false, false, false, false);
                hmVar.p0 = false;
                imageReceiver.p0 = false;
                imageReceiver2.p0 = false;
                imageReceiver3.p0 = false;
                yd2Var.X3();
                i2 = yd2Var.g7;
            }
            this.O = Math.max(i8, i2);
            i7 = i + 1;
        }
        xc7 xc7Var = this.K;
        xc7Var.getAdapter().f();
        int b = xc7Var.getAdapter().b();
        if (b > 10) {
            i3 = b % 10;
        }
        this.M.h1(i3, bm.M(12.0f), true);
    }

    public final i02 s(i02 i02Var, boolean z, View.OnClickListener onClickListener) {
        this.W = i02Var;
        sc7 sc7Var = new sc7(this, getContext(), i02Var.d, this.b, i02Var, z);
        this.X = sc7Var;
        sc7Var.setScaleX(this.W.getScaleX());
        this.X.setScaleY(this.W.getScaleY());
        i02 i02Var2 = this.W;
        sc7 sc7Var2 = this.X;
        sc7Var2.H = i02Var2.H;
        sc7Var2.t0 = i02Var2.t0;
        sc7Var2.f0.t(i02Var2.f0.i, false, true);
        sc7Var2.g0 = i02Var2.g0;
        sc7Var2.setEmoji(i02Var2.n.f[0]);
        sc7Var2.i(i02Var2.x, i02Var2.w, true);
        sc7Var2.S.e(true, i02Var2.S.c);
        sc7Var2.F.e(true, i02Var2.F.c);
        int i = i02Var2.L;
        int i2 = i02Var2.M;
        sc7Var2.L = i;
        sc7Var2.M = i2;
        float f = i02Var2.P;
        float f2 = i02Var2.Q;
        sc7Var2.P = f;
        sc7Var2.Q = f2;
        this.X.S.e(true, i02Var.S.c);
        this.X.setOnClickListener(onClickListener);
        this.G.addView(this.X, new ViewGroup.LayoutParams(i02Var.getWidth(), i02Var.getHeight()));
        i02 i02Var3 = this.W;
        i02Var.getHeight();
        this.Y = i02Var3.m();
        b(this.r0);
        return this.X;
    }

    @Override
    public final void show() {
        if (!bm.N1(getContext())) {
            return;
        }
        bza.f(true);
        super.show();
        final float alpha = this.W.getAlpha();
        o(true, alpha);
        j3a.d(new qmc() {
            @Override
            public final void a(Object obj, Object obj2) {
                bd7 bd7Var = bd7.this;
                bd7Var.o(false, alpha);
                bd7Var.e = (Bitmap) obj;
                Paint paint = new Paint(1);
                bd7Var.h = paint;
                Bitmap bitmap = bd7Var.e;
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                BitmapShader bitmapShader = new BitmapShader(bitmap, tileMode, tileMode);
                bd7Var.f = bitmapShader;
                paint.setShader(bitmapShader);
                bd7Var.n = new Matrix();
                h55 h55Var = bd7Var.j0;
                h55Var.c((Bitmap) obj2);
                em0.d(h55Var, bd7Var.F);
                ViewGroup viewGroup = bd7Var.Z;
                if (viewGroup != null) {
                    viewGroup.invalidate();
                }
            }
        });
        qc7 qc7Var = this.H;
        if (qc7Var != null) {
            qc7Var.bringToFront();
        }
        c(null, true);
    }

    public final void t(long j) {
        TLRPC.Message message;
        TLRPC.MessageMedia messageMedia;
        boolean z;
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        tub tubVar = null;
        if (i > 0) {
            tubVar = new tub(j9b.c1(false, hi6.H(',', "UnlockPaidContent", (int) j), 0.7f, null), 14.0f, bm.o());
        }
        this.C0 = tubVar;
        if (this.D0 == null) {
            Paint paint = new Paint(1);
            this.D0 = paint;
            paint.setColor(1073741824);
        }
        this.K.invalidate();
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.N;
            if (i2 < arrayList.size()) {
                ab7 ab7Var = (ab7) arrayList.get(i2);
                if (ab7Var != null && (message = ab7Var.k) != null && (messageMedia = message.media) != null) {
                    if (i > 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    messageMedia.spoiler = z;
                }
                i2++;
            } else {
                this.L.f();
                return;
            }
        }
    }

    public final void u() {
        if (this.f0) {
            return;
        }
        this.g0 = false;
        this.f0 = true;
        this.e0.m(null, null, true);
        this.e0.animate().scaleY(1.0f).scaleX(1.0f).alpha(1.0f).setDuration(420L).setInterpolator(f73.h).start();
        this.e0.p(false);
    }

    public void m(long j) {
    }
}
