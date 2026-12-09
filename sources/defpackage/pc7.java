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
public class pc7 extends Dialog implements zu7 {
    public boolean A0;
    public vd2 B0;
    public dtb C0;
    public Paint D0;
    public float E;
    public final ec7 F;
    public final kc7 G;
    public final ec7 H;
    public long I;
    public om J;
    public final lc7 K;
    public final cn2 L;
    public final w97 M;
    public final ArrayList N;
    public int O;
    public final wn6 P;
    public vd2 Q;
    public int R;
    public ez1 S;
    public final Paint T;
    public c U;
    public ux1 V;
    public l02 W;
    public gc7 X;
    public int Y;
    public ViewGroup Z;
    public final Context a;
    public final fc7 a0;
    public final iwb b;
    public boolean b0;
    public final int c;
    public float c0;
    public yv5 d;
    public FrameLayout d0;
    public Bitmap e;
    public hc7 e0;
    public BitmapShader f;
    public boolean f0;
    public boolean g0;
    public Paint h;
    public boolean h0;
    public final vxa i0;
    public final r45 j0;
    public final sm0 k0;
    public RectF l0;
    public hl4 m0;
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
    public vd2 v0;
    public boolean w;
    public float w0;
    public boolean x;
    public float x0;
    public boolean y;
    public final Rect y0;
    public ValueAnimator z0;

    public pc7(Context context, iwb iwbVar) {
        super(context, 2131755352);
        int i = njc.t0;
        this.c = i;
        this.d = yv5.e;
        this.N = new ArrayList();
        this.P = new wn6();
        this.T = new Paint(1);
        this.o0 = new int[2];
        this.r0 = new int[2];
        this.s0 = new float[4];
        this.u0 = false;
        this.y0 = new Rect();
        this.a = context;
        this.b = iwbVar;
        bm.T(getWindow());
        ec7 ec7Var = new ec7(this, context, (byte) 1);
        this.F = ec7Var;
        this.i0 = vxa.d(1, ec7Var, ec7Var);
        ec7Var.setOnClickListener(new View.OnClickListener(this) {
            public final pc7 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                pc7 pc7Var = this.b;
                switch (b) {
                    case 0:
                        pc7Var.onBackPressed();
                        return;
                    default:
                        pc7Var.onBackPressed();
                        return;
                }
            }
        });
        ec7Var.getViewTreeObserver().addOnGlobalFocusChangeListener(new m92(this, (byte) 1));
        r45 r45Var = new r45();
        this.j0 = r45Var;
        sm0 sm0Var = new sm0(r45Var, r45Var, r45Var);
        this.k0 = sm0Var;
        sm0Var.h = new prc(ec7Var);
        sm0Var.i = ec7Var;
        kc7 kc7Var = new kc7(this, context, iwbVar);
        this.G = kc7Var;
        kc7Var.setClipToPadding(false);
        ec7Var.addView(kc7Var, k1f.e(-1, -1, 119));
        cv4 cv4Var = new cv4(this);
        WeakHashMap weakHashMap = aqc.a;
        spc.i(ec7Var, cv4Var);
        lc7 lc7Var = new lc7(this, context, iwbVar);
        this.K = lc7Var;
        lc7Var.setOnClickListener(new View.OnClickListener(this) {
            public final pc7 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                pc7 pc7Var = this.b;
                switch (b) {
                    case 0:
                        pc7Var.onBackPressed();
                        return;
                    default:
                        pc7Var.onBackPressed();
                        return;
                }
            }
        });
        lc7Var.setOnItemClickListener(new lk4(this, (byte) 13));
        lc7Var.setOnScrollListener(new qq2(this, (byte) 28));
        lc7Var.setItemAnimator(new zc2(null, lc7Var, iwbVar));
        w97 w97Var = new w97(this, (byte) 2);
        this.M = w97Var;
        w97Var.O = new ls1(this, (byte) 10);
        lc7Var.setLayoutManager(w97Var);
        lc7Var.i(new ms1((byte) 10));
        cn2 cn2Var = new cn2(this, context, iwbVar, (byte) 1);
        this.L = cn2Var;
        lc7Var.setAdapter(cn2Var);
        lc7Var.setVerticalScrollBarEnabled(false);
        lc7Var.setOverScrollMode(2);
        kc7Var.addView(lc7Var, k1f.c(-2.0f, -1));
        ec7 ec7Var2 = new ec7(this, context, (byte) 0);
        this.H = ec7Var2;
        ec7Var.addView(ec7Var2, k1f.c(-1.0f, -1));
        this.a0 = new fc7(this, ec7Var2, i);
    }

    public final void a(e eVar) {
        j73 j73Var;
        if (this.e0 == null && eVar != null) {
            int i = this.c;
            xi7.s1(i).E0();
            FrameLayout frameLayout = new FrameLayout(this.a);
            this.d0 = frameLayout;
            frameLayout.setClipChildren(false);
            this.d0.setClipToPadding(false);
            this.d0.setPadding(0, 0, 0, bm.M(24.0f));
            ?? nc9Var = new nc9(5, this.c, this.b, getContext(), null);
            this.e0 = nc9Var;
            nc9Var.setClipChildren(false);
            this.e0.setClipToPadding(false);
            this.e0.setPadding(bm.M(4.0f), bm.M(22.0f), bm.M(4.0f), bm.M(22.0f));
            this.e0.setDelegate(new ic7(this, eVar));
            this.e0.setTop(false);
            this.e0.setClipChildren(false);
            this.e0.setClipToPadding(false);
            this.e0.setVisibility(0);
            this.e0.setHint(kh6.M0(2131754436, null));
            this.e0.setBubbleOffset(bm.M(-25.0f));
            this.e0.setMiniBubblesOffset(bm.M(2.0f));
            this.G.addView(this.d0, k1f.d(-2, 300.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
            this.d0.addView(this.e0, k1f.d(-1, 116.0f, 83, 0.0f, 0.0f, 0.0f, 0.0f));
            this.e0.setScaleY(0.4f);
            this.e0.setScaleX(0.4f);
            this.e0.setAlpha(0.0f);
            TLRPC.messages_AvailableEffects messages_availableeffects = xi7.s1(i).b5;
            if (messages_availableeffects != null && !messages_availableeffects.effects.isEmpty()) {
                u();
            } else {
                dv7.f(i).b(this, dv7.x3);
            }
            hc7 hc7Var = this.e0;
            if (hc7Var != null && !hc7Var.h1) {
                hc7Var.h1 = true;
                hc7Var.i1 = true;
                n73 n73Var = hc7Var.y0;
                if (n73Var != null && (j73Var = n73Var.m) != null && !j73Var.M1) {
                    j73Var.M1 = true;
                    j73Var.N1 = true;
                    i8a i8aVar = j73Var.i0;
                    if (i8aVar != null) {
                        i8aVar.invalidate();
                    }
                    y7a y7aVar = j73Var.j0;
                    if (y7aVar != null) {
                        y7aVar.invalidate();
                    }
                }
            }
            new h36(this.F, false, new gm3(this, (byte) 29));
        }
    }

    public final void b(int[] iArr) {
        oy oyVar = this.n0;
        if (oyVar != null) {
            int[] iArr2 = (int[]) oyVar.c;
            dwc dwcVar = (dwc) oyVar.d;
            if (!oyVar.b || (!dwcVar.H3 && dwcVar.isAttachedToWindow() && !dwcVar.l0.isEmpty())) {
                int[] iArr3 = dwcVar.I3;
                RectF rectF = dwcVar.l0;
                dwcVar.getLocationOnScreen(iArr3);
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
        iArr[0] = k10.A(6.0f, this.W.getWidth() - this.W.l(), iArr[0]);
    }

    public final void c(Runnable runnable, boolean z) {
        boolean z2;
        hc7 hc7Var;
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
        if (!z && (hc7Var = this.e0) != null && this.f0) {
            hc7Var.b();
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
        ofFloat.addUpdateListener(new l30((byte) 6, this, z2));
        this.z0.addListener(new x5(this, z, z2, runnable));
        this.z0.setInterpolator(t63.h);
        this.z0.setDuration(350L);
        this.z0.start();
    }

    public final void d(pa7 pa7Var) {
        ka7 j = j(pa7Var);
        if (j != null) {
            j.a();
            ArrayList arrayList = j.d;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                e((pa7) obj);
            }
            return;
        }
        e(pa7Var);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        TLRPC.messages_AvailableEffects messages_availableeffects;
        if (i == dv7.x3 && (messages_availableeffects = xi7.s1(this.c).b5) != null && !messages_availableeffects.effects.isEmpty()) {
            u();
        }
    }

    @Override
    public final void dismiss() {
        if (this.u0) {
            return;
        }
        this.u0 = true;
        gc7 gc7Var = this.X;
        if (gc7Var != null) {
            gc7Var.invalidate();
        }
        l02 l02Var = this.W;
        if (l02Var != null) {
            l02Var.invalidate();
        }
        c(new ac7(this, (byte) 2), false);
        this.F.invalidate();
        dv7.f(this.c).n(this, dv7.x3);
    }

    public final void e(pa7 pa7Var) {
        vd2 vd2Var;
        lc7 lc7Var = this.K;
        if (lc7Var == null) {
            return;
        }
        int i = 0;
        int i2 = 0;
        while (true) {
            if (i2 < lc7Var.getChildCount()) {
                View childAt = lc7Var.getChildAt(i2);
                if (childAt instanceof vd2) {
                    vd2Var = (vd2) childAt;
                    if (vd2Var.getMessageObject() == pa7Var) {
                        break;
                    }
                }
                i2++;
            } else {
                vd2Var = null;
                break;
            }
        }
        vd2 vd2Var2 = vd2Var;
        int i3 = -1;
        while (true) {
            ArrayList arrayList = this.N;
            if (i >= arrayList.size()) {
                break;
            }
            if (arrayList.get(i) == pa7Var) {
                i3 = (arrayList.size() - 1) - i;
            }
            i++;
        }
        if (vd2Var2 == null) {
            lc7Var.getAdapter().g(i3);
            return;
        }
        pa7Var.M1 = true;
        vd2Var2.w3(pa7Var, vd2Var2.getCurrentMessagesGroup(), vd2Var2.I2(), vd2Var2.J2(), vd2Var2.A2(), false);
        lc7Var.getAdapter().g(i3);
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
        vxa.f(false);
        vxa vxaVar = this.i0;
        if (vxaVar != null) {
            vxaVar.b(this.F);
        }
        super.dismiss();
        dv7.f(this.c).n(this, dv7.x3);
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
        pa7 messageObject;
        if (!this.q0 && this.e0 != null) {
            if (this.l0 != null) {
                this.q0 = true;
                return this.I;
            }
            vd2 vd2Var = this.Q;
            if (vd2Var != null && (messageObject = vd2Var.getMessageObject()) != null) {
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

    public final ka7 j(pa7 pa7Var) {
        if (pa7Var.d1() != 0) {
            ka7 ka7Var = (ka7) this.P.f(pa7Var.d1());
            if (ka7Var == null || (ka7Var.d.size() > 1 && ka7Var.d(pa7Var) != null)) {
                return ka7Var;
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
        w97 w97Var;
        int i;
        lc7 lc7Var = this.K;
        if (lc7Var != null && lc7Var.getAdapter() != null && (w97Var = this.M) != null) {
            int b = lc7Var.getAdapter().b();
            if (z) {
                if (b > 10) {
                    i = b % 10;
                } else {
                    i = 0;
                }
            } else {
                i = b - 1;
            }
            w97Var.h1(i, bm.M(12.0f), z);
            this.A0 = z;
        }
    }

    public final void o(boolean z, float f) {
        oy oyVar = this.n0;
        if (oyVar != null) {
            dwc dwcVar = (dwc) oyVar.d;
            dwcVar.H3 = z;
            dwcVar.invalidate();
            return;
        }
        l02 l02Var = this.W;
        if (l02Var != null) {
            if (z) {
                f = 0.0f;
            }
            l02Var.setAlpha(f);
        }
    }

    @Override
    public final void onBackPressed() {
        if (this.b0) {
            bm.w1(getCurrentFocus());
            this.b0 = false;
            return;
        }
        hc7 hc7Var = this.e0;
        if (hc7Var != null && hc7Var.getReactionsWindow() != null) {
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
        ec7 ec7Var = this.F;
        setContentView(ec7Var, layoutParams);
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.width = -1;
        attributes.height = -1;
        attributes.gravity = 119;
        attributes.dimAmount = 0.0f;
        attributes.softInputMode = 16;
        attributes.flags = (attributes.flags & (-3)) | (-1945959040);
        window.setAttributes(attributes);
        ec7Var.setSystemUiVisibility(256);
        bm.m3(ec7Var, !nwb.I.o());
    }

    public final void p(long j) {
        int i;
        pa7 pa7Var;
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
            pa7Var = (pa7) arrayList.get(i);
        } else {
            pa7Var = null;
        }
        if (pa7Var != null) {
            TLRPC.Message message = pa7Var.k;
            message.flags2 |= 4;
            message.effect = j;
        }
        if (this.e0 != null && (Z0 = xi7.s1(this.c).Z0(j)) != null) {
            this.e0.setSelectedReactionAnimated(bd9.e(Z0));
        }
    }

    public final void q(wz5 wz5Var) {
        int i = nwb.E8;
        iwb iwbVar = this.b;
        wz5Var.W(nwb.r1(0.06f, nwb.w0(i, iwbVar)));
        wz5Var.T(this.k0, v2e.k(iwbVar), false);
        ViewGroup viewGroup = wz5Var.H;
        this.Z = viewGroup;
        this.G.addView(viewGroup, k1f.c(-2.0f, -2));
    }

    public final void r(ArrayList arrayList) {
        wn6 wn6Var;
        vd2 vd2Var;
        int i;
        int i2;
        vd2 vd2Var2;
        ArrayList arrayList2;
        ka7 ka7Var;
        int i3 = 0;
        int i4 = 0;
        while (true) {
            int size = arrayList.size();
            wn6Var = this.P;
            if (i4 >= size) {
                break;
            }
            pa7 pa7Var = (pa7) arrayList.get(i4);
            if (pa7Var.A2()) {
                ka7 ka7Var2 = (ka7) wn6Var.f(pa7Var.e1());
                if (ka7Var2 == null) {
                    ka7Var2 = new ka7();
                    ka7Var2.n = false;
                    long d1 = pa7Var.d1();
                    ka7Var2.a = d1;
                    wn6Var.k(d1, ka7Var2);
                }
                ArrayList arrayList3 = ka7Var2.d;
                if (ka7Var2.d(pa7Var) == null) {
                    int i5 = 0;
                    while (true) {
                        if (i5 < arrayList3.size()) {
                            if (((pa7) arrayList3.get(i5)).f1() != pa7Var.f1()) {
                                i5++;
                            }
                        } else {
                            arrayList3.add(pa7Var);
                            break;
                        }
                    }
                }
            } else if (pa7Var.e1() != 0) {
                pa7Var.k.grouped_id = 0L;
                pa7Var.e = 0L;
            }
            i4++;
        }
        for (int i6 = 0; i6 < wn6Var.m(); i6++) {
            ((ka7) wn6Var.n(i6)).a();
        }
        ArrayList arrayList4 = this.N;
        arrayList4.addAll(arrayList);
        int i7 = 0;
        while (i7 < arrayList4.size()) {
            int i8 = this.O;
            pa7 pa7Var2 = (pa7) arrayList4.get(i7);
            if (getContext() == null) {
                i = i7;
                i2 = 0;
            } else {
                vd2 vd2Var3 = this.B0;
                if (vd2Var3 == null) {
                    vd2 vd2Var4 = new vd2(getContext(), this.c, true, null, this.b);
                    this.B0 = vd2Var4;
                    vd2Var = vd2Var4;
                } else {
                    vd2Var = vd2Var3;
                }
                vd2Var.h6 = false;
                vd2Var.j6 = false;
                vd2Var.k6 = false;
                vd2Var.l6 = false;
                vd2Var.m6 = false;
                ka7 ka7Var3 = (ka7) wn6Var.f(pa7Var2.d1());
                hm hmVar = vd2Var.T0;
                hmVar.p0 = true;
                ImageReceiver imageReceiver = vd2Var.C7;
                imageReceiver.p0 = true;
                ImageReceiver imageReceiver2 = vd2Var.V7;
                imageReceiver2.p0 = true;
                ImageReceiver imageReceiver3 = vd2Var.H7;
                imageReceiver3.p0 = true;
                if (ka7Var3 != null) {
                    ArrayList arrayList5 = ka7Var3.d;
                    if (arrayList5.size() != 1) {
                        if (arrayList5.size() != ka7Var3.f.size()) {
                            ka7Var3.a();
                        }
                        vd2Var.vd = 0;
                        int i9 = 0;
                        i2 = 0;
                        while (i9 < arrayList5.size()) {
                            pa7 pa7Var3 = (pa7) arrayList5.get(i9);
                            ha7 d = ka7Var3.d(pa7Var3);
                            if (d != null && (d.l & 4) != 0) {
                                vd2 vd2Var5 = vd2Var;
                                arrayList2 = arrayList5;
                                ka7Var = ka7Var3;
                                vd2Var5.v3(pa7Var3, ka7Var, false, false, false, false);
                                vd2Var2 = vd2Var5;
                                i2 += vd2Var2.d7;
                            } else {
                                ka7 ka7Var4 = ka7Var3;
                                vd2Var2 = vd2Var;
                                arrayList2 = arrayList5;
                                ka7Var = ka7Var4;
                            }
                            i9++;
                            ka7 ka7Var5 = ka7Var;
                            arrayList5 = arrayList2;
                            vd2Var = vd2Var2;
                            ka7Var3 = ka7Var5;
                        }
                        i = i7;
                    }
                }
                i = i7;
                vd2Var.v3(pa7Var2, ka7Var3, false, false, false, false);
                hmVar.p0 = false;
                imageReceiver.p0 = false;
                imageReceiver2.p0 = false;
                imageReceiver3.p0 = false;
                vd2Var.Q3();
                i2 = vd2Var.d7;
            }
            this.O = Math.max(i8, i2);
            i7 = i + 1;
        }
        lc7 lc7Var = this.K;
        lc7Var.getAdapter().f();
        int b = lc7Var.getAdapter().b();
        if (b > 10) {
            i3 = b % 10;
        }
        this.M.h1(i3, bm.M(12.0f), true);
    }

    public final l02 s(l02 l02Var, boolean z, View.OnClickListener onClickListener) {
        this.W = l02Var;
        gc7 gc7Var = new gc7(this, getContext(), l02Var.d, this.b, l02Var, z);
        this.X = gc7Var;
        gc7Var.setScaleX(this.W.getScaleX());
        this.X.setScaleY(this.W.getScaleY());
        l02 l02Var2 = this.W;
        gc7 gc7Var2 = this.X;
        gc7Var2.H = l02Var2.H;
        gc7Var2.t0 = l02Var2.t0;
        gc7Var2.f0.t(l02Var2.f0.i, false, true);
        gc7Var2.g0 = l02Var2.g0;
        gc7Var2.setEmoji(l02Var2.n.f[0]);
        gc7Var2.i(l02Var2.x, l02Var2.w, true);
        gc7Var2.S.e(true, l02Var2.S.c);
        gc7Var2.F.e(true, l02Var2.F.c);
        int i = l02Var2.L;
        int i2 = l02Var2.M;
        gc7Var2.L = i;
        gc7Var2.M = i2;
        float f = l02Var2.P;
        float f2 = l02Var2.Q;
        gc7Var2.P = f;
        gc7Var2.Q = f2;
        this.X.S.e(true, l02Var.S.c);
        this.X.setOnClickListener(onClickListener);
        this.G.addView(this.X, new ViewGroup.LayoutParams(l02Var.getWidth(), l02Var.getHeight()));
        l02 l02Var3 = this.W;
        l02Var.getHeight();
        this.Y = l02Var3.m();
        b(this.r0);
        return this.X;
    }

    @Override
    public final void show() {
        if (!bm.N1(getContext())) {
            return;
        }
        vxa.f(true);
        super.show();
        final float alpha = this.W.getAlpha();
        o(true, alpha);
        j2a.d(new zkc() {
            @Override
            public final void a(Object obj, Object obj2) {
                pc7 pc7Var = pc7.this;
                pc7Var.o(false, alpha);
                pc7Var.e = (Bitmap) obj;
                Paint paint = new Paint(1);
                pc7Var.h = paint;
                Bitmap bitmap = pc7Var.e;
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                BitmapShader bitmapShader = new BitmapShader(bitmap, tileMode, tileMode);
                pc7Var.f = bitmapShader;
                paint.setShader(bitmapShader);
                pc7Var.n = new Matrix();
                r45 r45Var = pc7Var.j0;
                r45Var.b((Bitmap) obj2);
                dm0.d(r45Var, pc7Var.F);
                ViewGroup viewGroup = pc7Var.Z;
                if (viewGroup != null) {
                    viewGroup.invalidate();
                }
            }
        });
        ec7 ec7Var = this.H;
        if (ec7Var != null) {
            ec7Var.bringToFront();
        }
        c(null, true);
    }

    public final void t(long j) {
        TLRPC.Message message;
        TLRPC.MessageMedia messageMedia;
        boolean z;
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        dtb dtbVar = null;
        if (i > 0) {
            dtbVar = new dtb(y7b.b1(false, kh6.H(',', "UnlockPaidContent", (int) j), 0.7f, null), 14.0f, bm.o());
        }
        this.C0 = dtbVar;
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
                pa7 pa7Var = (pa7) arrayList.get(i2);
                if (pa7Var != null && (message = pa7Var.k) != null && (messageMedia = message.media) != null) {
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
        this.e0.animate().scaleY(1.0f).scaleX(1.0f).alpha(1.0f).setDuration(420L).setInterpolator(t63.h).start();
        this.e0.p(false);
    }

    public void m(long j) {
    }
}
