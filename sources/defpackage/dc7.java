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
public class dc7 extends Dialog implements nu7 {
    public boolean A0;
    public td2 B0;
    public ysb C0;
    public Paint D0;
    public float E;
    public final sb7 F;
    public final yb7 G;
    public final sb7 H;
    public long I;
    public nm J;
    public final zb7 K;
    public final cn2 L;
    public final j97 M;
    public final ArrayList N;
    public int O;
    public final vn6 P;
    public td2 Q;
    public int R;
    public az1 S;
    public final Paint T;
    public c U;
    public qx1 V;
    public i02 W;
    public ub7 X;
    public int Y;
    public ViewGroup Z;
    public final Context a;
    public final tb7 a0;
    public final ewb b;
    public boolean b0;
    public final int c;
    public float c0;
    public xv5 d;
    public FrameLayout d0;
    public Bitmap e;
    public vb7 e0;
    public BitmapShader f;
    public boolean f0;
    public boolean g0;
    public Paint h;
    public boolean h0;
    public final pxa i0;
    public final r45 j0;
    public final tm0 k0;
    public RectF l0;
    public hl4 m0;
    public Matrix n;
    public ny n0;
    public final int[] o0;
    public boolean p0;
    public boolean q0;
    public boolean r;
    public final int[] r0;
    public boolean s;
    public final float[] s0;
    public boolean t0;
    public boolean u0;
    public td2 v0;
    public boolean w;
    public float w0;
    public boolean x;
    public float x0;
    public boolean y;
    public final Rect y0;
    public ValueAnimator z0;

    public dc7(Context context, ewb ewbVar) {
        super(context, 2131755352);
        int i = djc.t0;
        this.c = i;
        this.d = xv5.e;
        this.N = new ArrayList();
        this.P = new vn6();
        this.T = new Paint(1);
        this.o0 = new int[2];
        this.r0 = new int[2];
        this.s0 = new float[4];
        this.u0 = false;
        this.y0 = new Rect();
        this.a = context;
        this.b = ewbVar;
        am.T(getWindow());
        sb7 sb7Var = new sb7(this, context, (byte) 1);
        this.F = sb7Var;
        this.i0 = pxa.d(1, sb7Var, sb7Var);
        sb7Var.setOnClickListener(new View.OnClickListener(this) {
            public final dc7 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                dc7 dc7Var = this.b;
                switch (b) {
                    case 0:
                        dc7Var.onBackPressed();
                        return;
                    default:
                        dc7Var.onBackPressed();
                        return;
                }
            }
        });
        sb7Var.getViewTreeObserver().addOnGlobalFocusChangeListener(new k92(this, (byte) 1));
        r45 r45Var = new r45();
        this.j0 = r45Var;
        tm0 tm0Var = new tm0(r45Var, r45Var, r45Var);
        this.k0 = tm0Var;
        tm0Var.h = new frc(sb7Var);
        tm0Var.i = sb7Var;
        yb7 yb7Var = new yb7(this, context, ewbVar);
        this.G = yb7Var;
        yb7Var.setClipToPadding(false);
        sb7Var.addView(yb7Var, b1f.e(-1, -1, 119));
        av4 av4Var = new av4(this);
        WeakHashMap weakHashMap = qpc.a;
        ipc.i(sb7Var, av4Var);
        zb7 zb7Var = new zb7(this, context, ewbVar);
        this.K = zb7Var;
        zb7Var.setOnClickListener(new View.OnClickListener(this) {
            public final dc7 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                dc7 dc7Var = this.b;
                switch (b) {
                    case 0:
                        dc7Var.onBackPressed();
                        return;
                    default:
                        dc7Var.onBackPressed();
                        return;
                }
            }
        });
        zb7Var.setOnItemClickListener(new lk4(this, (byte) 13));
        zb7Var.setOnScrollListener(new pq2(this, (byte) 28));
        zb7Var.setItemAnimator(new xc2(null, zb7Var, ewbVar));
        j97 j97Var = new j97(this, (byte) 2);
        this.M = j97Var;
        j97Var.O = new js1(this, (byte) 10);
        zb7Var.setLayoutManager(j97Var);
        zb7Var.i(new ks1((byte) 10));
        cn2 cn2Var = new cn2(this, context, ewbVar, (byte) 1);
        this.L = cn2Var;
        zb7Var.setAdapter(cn2Var);
        zb7Var.setVerticalScrollBarEnabled(false);
        zb7Var.setOverScrollMode(2);
        yb7Var.addView(zb7Var, b1f.c(-2.0f, -1));
        sb7 sb7Var2 = new sb7(this, context, (byte) 0);
        this.H = sb7Var2;
        sb7Var.addView(sb7Var2, b1f.c(-1.0f, -1));
        this.a0 = new tb7(this, sb7Var2, i);
    }

    public final void a(e eVar) {
        h73 h73Var;
        if (this.e0 == null && eVar != null) {
            int i = this.c;
            li7.s1(i).E0();
            FrameLayout frameLayout = new FrameLayout(this.a);
            this.d0 = frameLayout;
            frameLayout.setClipChildren(false);
            this.d0.setClipToPadding(false);
            this.d0.setPadding(0, 0, 0, am.M(24.0f));
            ?? ec9Var = new ec9(5, this.c, this.b, getContext(), null);
            this.e0 = ec9Var;
            ec9Var.setClipChildren(false);
            this.e0.setClipToPadding(false);
            this.e0.setPadding(am.M(4.0f), am.M(22.0f), am.M(4.0f), am.M(22.0f));
            this.e0.setDelegate(new wb7(this, eVar));
            this.e0.setTop(false);
            this.e0.setClipChildren(false);
            this.e0.setClipToPadding(false);
            this.e0.setVisibility(0);
            this.e0.setHint(jh6.M0(2131754436, null));
            this.e0.setBubbleOffset(am.M(-25.0f));
            this.e0.setMiniBubblesOffset(am.M(2.0f));
            this.G.addView(this.d0, b1f.d(-2, 300.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
            this.d0.addView(this.e0, b1f.d(-1, 116.0f, 83, 0.0f, 0.0f, 0.0f, 0.0f));
            this.e0.setScaleY(0.4f);
            this.e0.setScaleX(0.4f);
            this.e0.setAlpha(0.0f);
            TLRPC.messages_AvailableEffects messages_availableeffects = li7.s1(i).b5;
            if (messages_availableeffects != null && !messages_availableeffects.effects.isEmpty()) {
                u();
            } else {
                ru7.f(i).b(this, ru7.x3);
            }
            vb7 vb7Var = this.e0;
            if (vb7Var != null && !vb7Var.h1) {
                vb7Var.h1 = true;
                vb7Var.i1 = true;
                l73 l73Var = vb7Var.y0;
                if (l73Var != null && (h73Var = l73Var.m) != null && !h73Var.M1) {
                    h73Var.M1 = true;
                    h73Var.N1 = true;
                    b8a b8aVar = h73Var.i0;
                    if (b8aVar != null) {
                        b8aVar.invalidate();
                    }
                    r7a r7aVar = h73Var.j0;
                    if (r7aVar != null) {
                        r7aVar.invalidate();
                    }
                }
            }
            new f36(this.F, false, new fm3(this, (byte) 29));
        }
    }

    public final void b(int[] iArr) {
        ny nyVar = this.n0;
        if (nyVar != null) {
            int[] iArr2 = (int[]) nyVar.c;
            uvc uvcVar = (uvc) nyVar.d;
            if (!nyVar.b || (!uvcVar.H3 && uvcVar.isAttachedToWindow() && !uvcVar.l0.isEmpty())) {
                int[] iArr3 = uvcVar.I3;
                RectF rectF = uvcVar.l0;
                uvcVar.getLocationOnScreen(iArr3);
                iArr2[0] = (int) (rectF.centerX() + iArr3[0]);
                iArr2[1] = (int) (rectF.centerY() + iArr3[1]);
                nyVar.b = true;
            }
            int i = iArr2[0];
            int[] iArr4 = this.o0;
            iArr4[0] = i;
            iArr4[1] = iArr2[1];
            iArr[0] = am.M(22.0f) + ((i - this.W.l()) - am.M(6.0f));
            iArr[1] = am.M(22.0f) + (iArr4[1] - this.W.getHeight());
            return;
        }
        this.W.getLocationOnScreen(iArr);
        iArr[0] = j10.A(6.0f, this.W.getWidth() - this.W.l(), iArr[0]);
    }

    public final void c(Runnable runnable, boolean z) {
        boolean z2;
        vb7 vb7Var;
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
        if (!z && (vb7Var = this.e0) != null && this.f0) {
            vb7Var.b();
            if (this.e0.getReactionsWindow() != null && this.e0.getReactionsWindow().a != null) {
                this.e0.getReactionsWindow().a.animate().alpha(0.0f).setDuration(180L).start();
            }
            this.e0.animate().alpha(0.01f).translationY(-am.M(12.0f)).scaleX(0.6f).scaleY(0.6f).setDuration(180L).start();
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
        this.z0.setInterpolator(r63.h);
        this.z0.setDuration(350L);
        this.z0.start();
    }

    public final void d(ca7 ca7Var) {
        x97 j = j(ca7Var);
        if (j != null) {
            j.a();
            ArrayList arrayList = j.d;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                e((ca7) obj);
            }
            return;
        }
        e(ca7Var);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        TLRPC.messages_AvailableEffects messages_availableeffects;
        if (i == ru7.x3 && (messages_availableeffects = li7.s1(this.c).b5) != null && !messages_availableeffects.effects.isEmpty()) {
            u();
        }
    }

    @Override
    public final void dismiss() {
        if (this.u0) {
            return;
        }
        this.u0 = true;
        ub7 ub7Var = this.X;
        if (ub7Var != null) {
            ub7Var.invalidate();
        }
        i02 i02Var = this.W;
        if (i02Var != null) {
            i02Var.invalidate();
        }
        c(new ob7(this, (byte) 2), false);
        this.F.invalidate();
        ru7.f(this.c).n(this, ru7.x3);
    }

    public final void e(ca7 ca7Var) {
        td2 td2Var;
        zb7 zb7Var = this.K;
        if (zb7Var == null) {
            return;
        }
        int i = 0;
        int i2 = 0;
        while (true) {
            if (i2 < zb7Var.getChildCount()) {
                View childAt = zb7Var.getChildAt(i2);
                if (childAt instanceof td2) {
                    td2Var = (td2) childAt;
                    if (td2Var.getMessageObject() == ca7Var) {
                        break;
                    }
                }
                i2++;
            } else {
                td2Var = null;
                break;
            }
        }
        td2 td2Var2 = td2Var;
        int i3 = -1;
        while (true) {
            ArrayList arrayList = this.N;
            if (i >= arrayList.size()) {
                break;
            }
            if (arrayList.get(i) == ca7Var) {
                i3 = (arrayList.size() - 1) - i;
            }
            i++;
        }
        if (td2Var2 == null) {
            zb7Var.getAdapter().g(i3);
            return;
        }
        ca7Var.M1 = true;
        td2Var2.A3(ca7Var, td2Var2.getCurrentMessagesGroup(), td2Var2.M2(), td2Var2.N2(), td2Var2.D2(), false);
        zb7Var.getAdapter().g(i3);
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
        pxa.f(false);
        pxa pxaVar = this.i0;
        if (pxaVar != null) {
            pxaVar.b(this.F);
        }
        super.dismiss();
        ru7.f(this.c).n(this, ru7.x3);
    }

    public final void h(float f, float f2, float f3, float f4, Canvas canvas) {
        if (this.C0 != null && this.D0 != null) {
            float f5 = (f + f3) / 2.0f;
            float f6 = (f2 + f4) / 2.0f;
            float M = am.M(28.0f) + this.C0.c;
            RectF rectF = am.P;
            float f7 = M / 2.0f;
            float f8 = f5 - f7;
            float M2 = am.M(32.0f) / 2.0f;
            rectF.set(f8, f6 - M2, f5 + f7, f6 + M2);
            canvas.save();
            canvas.drawRoundRect(rectF, M2, M2, this.D0);
            this.C0.c(f8 + am.M(14.0f), f6, 1.0f, -1, canvas);
            canvas.restore();
        }
    }

    public final long i() {
        ca7 messageObject;
        if (!this.q0 && this.e0 != null) {
            if (this.l0 != null) {
                this.q0 = true;
                return this.I;
            }
            td2 td2Var = this.Q;
            if (td2Var != null && (messageObject = td2Var.getMessageObject()) != null) {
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

    public final x97 j(ca7 ca7Var) {
        if (ca7Var.d1() != 0) {
            x97 x97Var = (x97) this.P.f(ca7Var.d1());
            if (x97Var == null || (x97Var.d.size() > 1 && x97Var.d(ca7Var) != null)) {
                return x97Var;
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
        j97 j97Var;
        int i;
        zb7 zb7Var = this.K;
        if (zb7Var != null && zb7Var.getAdapter() != null && (j97Var = this.M) != null) {
            int b = zb7Var.getAdapter().b();
            if (z) {
                if (b > 10) {
                    i = b % 10;
                } else {
                    i = 0;
                }
            } else {
                i = b - 1;
            }
            j97Var.h1(i, am.M(12.0f), z);
            this.A0 = z;
        }
    }

    public final void o(boolean z, float f) {
        ny nyVar = this.n0;
        if (nyVar != null) {
            uvc uvcVar = (uvc) nyVar.d;
            uvcVar.H3 = z;
            uvcVar.invalidate();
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
            am.w1(getCurrentFocus());
            this.b0 = false;
            return;
        }
        vb7 vb7Var = this.e0;
        if (vb7Var != null && vb7Var.getReactionsWindow() != null) {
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
        sb7 sb7Var = this.F;
        setContentView(sb7Var, layoutParams);
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.width = -1;
        attributes.height = -1;
        attributes.gravity = 119;
        attributes.dimAmount = 0.0f;
        attributes.softInputMode = 16;
        attributes.flags = (attributes.flags & (-3)) | (-1945959040);
        window.setAttributes(attributes);
        sb7Var.setSystemUiVisibility(256);
        am.m3(sb7Var, !jwb.I.o());
    }

    public final void p(long j) {
        int i;
        ca7 ca7Var;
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
            ca7Var = (ca7) arrayList.get(i);
        } else {
            ca7Var = null;
        }
        if (ca7Var != null) {
            TLRPC.Message message = ca7Var.k;
            message.flags2 |= 4;
            message.effect = j;
        }
        if (this.e0 != null && (Z0 = li7.s1(this.c).Z0(j)) != null) {
            this.e0.setSelectedReactionAnimated(sc9.e(Z0));
        }
    }

    public final void q(uz5 uz5Var) {
        int i = jwb.E8;
        ewb ewbVar = this.b;
        uz5Var.W(jwb.r1(0.06f, jwb.w0(i, ewbVar)));
        uz5Var.T(this.k0, o2e.k(ewbVar), false);
        ViewGroup viewGroup = uz5Var.H;
        this.Z = viewGroup;
        this.G.addView(viewGroup, b1f.c(-2.0f, -2));
    }

    public final void r(ArrayList arrayList) {
        vn6 vn6Var;
        td2 td2Var;
        int i;
        int i2;
        td2 td2Var2;
        ArrayList arrayList2;
        x97 x97Var;
        int i3 = 0;
        int i4 = 0;
        while (true) {
            int size = arrayList.size();
            vn6Var = this.P;
            if (i4 >= size) {
                break;
            }
            ca7 ca7Var = (ca7) arrayList.get(i4);
            if (ca7Var.A2()) {
                x97 x97Var2 = (x97) vn6Var.f(ca7Var.e1());
                if (x97Var2 == null) {
                    x97Var2 = new x97();
                    x97Var2.n = false;
                    long d1 = ca7Var.d1();
                    x97Var2.a = d1;
                    vn6Var.k(d1, x97Var2);
                }
                ArrayList arrayList3 = x97Var2.d;
                if (x97Var2.d(ca7Var) == null) {
                    int i5 = 0;
                    while (true) {
                        if (i5 < arrayList3.size()) {
                            if (((ca7) arrayList3.get(i5)).f1() != ca7Var.f1()) {
                                i5++;
                            }
                        } else {
                            arrayList3.add(ca7Var);
                            break;
                        }
                    }
                }
            } else if (ca7Var.e1() != 0) {
                ca7Var.k.grouped_id = 0L;
                ca7Var.e = 0L;
            }
            i4++;
        }
        for (int i6 = 0; i6 < vn6Var.m(); i6++) {
            ((x97) vn6Var.n(i6)).a();
        }
        ArrayList arrayList4 = this.N;
        arrayList4.addAll(arrayList);
        int i7 = 0;
        while (i7 < arrayList4.size()) {
            int i8 = this.O;
            ca7 ca7Var2 = (ca7) arrayList4.get(i7);
            if (getContext() == null) {
                i = i7;
                i2 = 0;
            } else {
                td2 td2Var3 = this.B0;
                if (td2Var3 == null) {
                    td2 td2Var4 = new td2(getContext(), this.c, true, null, this.b);
                    this.B0 = td2Var4;
                    td2Var = td2Var4;
                } else {
                    td2Var = td2Var3;
                }
                td2Var.h6 = false;
                td2Var.j6 = false;
                td2Var.k6 = false;
                td2Var.l6 = false;
                td2Var.m6 = false;
                x97 x97Var3 = (x97) vn6Var.f(ca7Var2.d1());
                gm gmVar = td2Var.T0;
                gmVar.p0 = true;
                ImageReceiver imageReceiver = td2Var.C7;
                imageReceiver.p0 = true;
                ImageReceiver imageReceiver2 = td2Var.V7;
                imageReceiver2.p0 = true;
                ImageReceiver imageReceiver3 = td2Var.H7;
                imageReceiver3.p0 = true;
                if (x97Var3 != null) {
                    ArrayList arrayList5 = x97Var3.d;
                    if (arrayList5.size() != 1) {
                        if (arrayList5.size() != x97Var3.f.size()) {
                            x97Var3.a();
                        }
                        td2Var.Gd = 0;
                        int i9 = 0;
                        i2 = 0;
                        while (i9 < arrayList5.size()) {
                            ca7 ca7Var3 = (ca7) arrayList5.get(i9);
                            u97 d = x97Var3.d(ca7Var3);
                            if (d != null && (d.l & 4) != 0) {
                                td2 td2Var5 = td2Var;
                                arrayList2 = arrayList5;
                                x97Var = x97Var3;
                                td2Var5.z3(ca7Var3, x97Var, false, false, false, false);
                                td2Var2 = td2Var5;
                                i2 += td2Var2.d7;
                            } else {
                                x97 x97Var4 = x97Var3;
                                td2Var2 = td2Var;
                                arrayList2 = arrayList5;
                                x97Var = x97Var4;
                            }
                            i9++;
                            x97 x97Var5 = x97Var;
                            arrayList5 = arrayList2;
                            td2Var = td2Var2;
                            x97Var3 = x97Var5;
                        }
                        i = i7;
                    }
                }
                i = i7;
                td2Var.z3(ca7Var2, x97Var3, false, false, false, false);
                gmVar.p0 = false;
                imageReceiver.p0 = false;
                imageReceiver2.p0 = false;
                imageReceiver3.p0 = false;
                td2Var.U3();
                i2 = td2Var.d7;
            }
            this.O = Math.max(i8, i2);
            i7 = i + 1;
        }
        zb7 zb7Var = this.K;
        zb7Var.getAdapter().f();
        int b = zb7Var.getAdapter().b();
        if (b > 10) {
            i3 = b % 10;
        }
        this.M.h1(i3, am.M(12.0f), true);
    }

    public final i02 s(i02 i02Var, boolean z, View.OnClickListener onClickListener) {
        this.W = i02Var;
        ub7 ub7Var = new ub7(this, getContext(), i02Var.d, this.b, i02Var, z);
        this.X = ub7Var;
        ub7Var.setScaleX(this.W.getScaleX());
        this.X.setScaleY(this.W.getScaleY());
        i02 i02Var2 = this.W;
        ub7 ub7Var2 = this.X;
        ub7Var2.H = i02Var2.H;
        ub7Var2.t0 = i02Var2.t0;
        ub7Var2.f0.t(i02Var2.f0.i, false, true);
        ub7Var2.g0 = i02Var2.g0;
        ub7Var2.setEmoji(i02Var2.n.f[0]);
        ub7Var2.i(i02Var2.x, i02Var2.w, true);
        ub7Var2.S.e(true, i02Var2.S.c);
        ub7Var2.F.e(true, i02Var2.F.c);
        int i = i02Var2.L;
        int i2 = i02Var2.M;
        ub7Var2.L = i;
        ub7Var2.M = i2;
        float f = i02Var2.P;
        float f2 = i02Var2.Q;
        ub7Var2.P = f;
        ub7Var2.Q = f2;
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
        if (!am.N1(getContext())) {
            return;
        }
        pxa.f(true);
        super.show();
        final float alpha = this.W.getAlpha();
        o(true, alpha);
        a2a.d(new qkc() {
            @Override
            public final void a(Object obj, Object obj2) {
                dc7 dc7Var = dc7.this;
                dc7Var.o(false, alpha);
                dc7Var.e = (Bitmap) obj;
                Paint paint = new Paint(1);
                dc7Var.h = paint;
                Bitmap bitmap = dc7Var.e;
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                BitmapShader bitmapShader = new BitmapShader(bitmap, tileMode, tileMode);
                dc7Var.f = bitmapShader;
                paint.setShader(bitmapShader);
                dc7Var.n = new Matrix();
                r45 r45Var = dc7Var.j0;
                r45Var.b((Bitmap) obj2);
                em0.d(r45Var, dc7Var.F);
                ViewGroup viewGroup = dc7Var.Z;
                if (viewGroup != null) {
                    viewGroup.invalidate();
                }
            }
        });
        sb7 sb7Var = this.H;
        if (sb7Var != null) {
            sb7Var.bringToFront();
        }
        c(null, true);
    }

    public final void t(long j) {
        TLRPC.Message message;
        TLRPC.MessageMedia messageMedia;
        boolean z;
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        ysb ysbVar = null;
        if (i > 0) {
            ysbVar = new ysb(t7b.c1(false, jh6.H(',', "UnlockPaidContent", (int) j), 0.7f, null), 14.0f, am.o());
        }
        this.C0 = ysbVar;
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
                ca7 ca7Var = (ca7) arrayList.get(i2);
                if (ca7Var != null && (message = ca7Var.k) != null && (messageMedia = message.media) != null) {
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
        this.e0.animate().scaleY(1.0f).scaleX(1.0f).alpha(1.0f).setDuration(420L).setInterpolator(r63.h).start();
        this.e0.p(false);
    }

    public void m(long j) {
    }
}
