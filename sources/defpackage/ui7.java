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
public class ui7 extends Dialog implements r18 {
    public float A0;
    public final Rect B0;
    public ValueAnimator C0;
    public boolean D0;
    public bf2 E0;
    public y2c F0;
    public Paint G0;
    public float H;
    public final ji7 I;
    public final pi7 J;
    public final ji7 K;
    public long L;
    public pm M;
    public final qi7 N;
    public final ro2 O;
    public final ag7 P;
    public final ArrayList Q;
    public int R;
    public final cu6 S;
    public bf2 T;
    public int U;
    public yz1 V;
    public final Paint W;
    public c X;
    public my1 Y;
    public j12 Z;
    public final Context a;
    public li7 a0;
    public final f6c b;
    public int b0;
    public final int c;
    public ViewGroup c0;
    public u16 d;
    public final ki7 d0;
    public Bitmap e;
    public boolean e0;
    public BitmapShader f;
    public float f0;
    public FrameLayout g0;
    public Paint h;
    public mi7 h0;
    public boolean i0;
    public boolean j0;
    public boolean k0;
    public final a7b l0;
    public final x95 m0;
    public Matrix n;
    public final jn0 n0;
    public RectF o0;
    public pp4 p0;
    public ty q0;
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
    public bf2 y0;
    public float z0;

    public ui7(Context context, f6c f6cVar) {
        super(context, 2131755352);
        int i = ztc.w0;
        this.c = i;
        this.d = u16.e;
        this.Q = new ArrayList();
        this.S = new cu6();
        this.W = new Paint(1);
        this.r0 = new int[2];
        this.u0 = new int[2];
        this.v0 = new float[4];
        this.x0 = false;
        this.B0 = new Rect();
        this.a = context;
        this.b = f6cVar;
        cm.T(getWindow());
        ji7 ji7Var = new ji7(this, context, (byte) 1);
        this.I = ji7Var;
        this.l0 = a7b.d(1, ji7Var, ji7Var);
        ji7Var.setOnClickListener(new View.OnClickListener(this) {
            public final ui7 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                ui7 ui7Var = this.b;
                switch (b) {
                    case 0:
                        ui7Var.onBackPressed();
                        return;
                    default:
                        ui7Var.onBackPressed();
                        return;
                }
            }
        });
        ji7Var.getViewTreeObserver().addOnGlobalFocusChangeListener(new na2(this, (byte) 1));
        x95 x95Var = new x95();
        this.m0 = x95Var;
        jn0 jn0Var = new jn0(x95Var, x95Var, x95Var);
        this.n0 = jn0Var;
        jn0Var.h = new s3d(ji7Var);
        jn0Var.i = ji7Var;
        pi7 pi7Var = new pi7(this, context, f6cVar);
        this.J = pi7Var;
        pi7Var.setClipToPadding(false);
        ji7Var.addView(pi7Var, zdf.e(-1, -1, 119));
        kn4 kn4Var = new kn4(this);
        WeakHashMap weakHashMap = c2d.a;
        u1d.i(ji7Var, kn4Var);
        qi7 qi7Var = new qi7(this, context, f6cVar);
        this.N = qi7Var;
        qi7Var.setOnClickListener(new View.OnClickListener(this) {
            public final ui7 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                ui7 ui7Var = this.b;
                switch (b) {
                    case 0:
                        ui7Var.onBackPressed();
                        return;
                    default:
                        ui7Var.onBackPressed();
                        return;
                }
            }
        });
        qi7Var.setOnItemClickListener(new qo4(this, (byte) 13));
        qi7Var.setOnScrollListener(new gs2(this, (byte) 28));
        qi7Var.setItemAnimator(new fe2(null, qi7Var, f6cVar));
        ag7 ag7Var = new ag7(this, (byte) 2);
        this.P = ag7Var;
        ag7Var.O = new ws0(this, (byte) 11);
        qi7Var.setLayoutManager(ag7Var);
        qi7Var.i(new bt1((byte) 10));
        ro2 ro2Var = new ro2(this, context, f6cVar, (byte) 1);
        this.O = ro2Var;
        qi7Var.setAdapter(ro2Var);
        qi7Var.setVerticalScrollBarEnabled(false);
        qi7Var.setOverScrollMode(2);
        pi7Var.addView(qi7Var, zdf.c(-2.0f, -1));
        ji7 ji7Var2 = new ji7(this, context, (byte) 0);
        this.K = ji7Var2;
        ji7Var.addView(ji7Var2, zdf.c(-1.0f, -1));
        this.d0 = new ki7(this, ji7Var2, i);
    }

    public final void a(e eVar) {
        y83 y83Var;
        if (this.h0 == null && eVar != null) {
            int i = this.c;
            ep7.s1(i).E0();
            FrameLayout frameLayout = new FrameLayout(this.a);
            this.g0 = frameLayout;
            frameLayout.setClipChildren(false);
            this.g0.setClipToPadding(false);
            this.g0.setPadding(0, 0, 0, cm.M(24.0f));
            ?? hk9Var = new hk9(5, this.c, this.b, getContext(), null);
            this.h0 = hk9Var;
            hk9Var.setClipChildren(false);
            this.h0.setClipToPadding(false);
            this.h0.setPadding(cm.M(4.0f), cm.M(22.0f), cm.M(4.0f), cm.M(22.0f));
            this.h0.setDelegate(new ni7(this, eVar));
            this.h0.setTop(false);
            this.h0.setClipChildren(false);
            this.h0.setClipToPadding(false);
            this.h0.setVisibility(0);
            this.h0.setHint(on6.M0(2131754436, null));
            this.h0.setBubbleOffset(cm.M(-25.0f));
            this.h0.setMiniBubblesOffset(cm.M(2.0f));
            this.J.addView(this.g0, zdf.d(-2, 300.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
            this.g0.addView(this.h0, zdf.d(-1, 116.0f, 83, 0.0f, 0.0f, 0.0f, 0.0f));
            this.h0.setScaleY(0.4f);
            this.h0.setScaleX(0.4f);
            this.h0.setAlpha(0.0f);
            TLRPC.messages_AvailableEffects messages_availableeffects = ep7.s1(i).e5;
            if (messages_availableeffects != null && !messages_availableeffects.effects.isEmpty()) {
                u();
            } else {
                v18.f(i).b(this, v18.x3);
            }
            mi7 mi7Var = this.h0;
            if (mi7Var != null && !mi7Var.k1) {
                mi7Var.k1 = true;
                mi7Var.l1 = true;
                c93 c93Var = mi7Var.B0;
                if (c93Var != null && (y83Var = c93Var.m) != null && !y83Var.P1) {
                    y83Var.P1 = true;
                    y83Var.Q1 = true;
                    fha fhaVar = y83Var.l0;
                    if (fhaVar != null) {
                        fhaVar.invalidate();
                    }
                    vga vgaVar = y83Var.m0;
                    if (vgaVar != null) {
                        vgaVar.invalidate();
                    }
                }
            }
            new k96(this.I, false, new hi7(this, (byte) 0));
        }
    }

    public final void b(int[] iArr) {
        ty tyVar = this.q0;
        if (tyVar != null) {
            int[] iArr2 = (int[]) tyVar.c;
            j8d j8dVar = (j8d) tyVar.d;
            if (!tyVar.b || (!j8dVar.O3 && j8dVar.isAttachedToWindow() && !j8dVar.V1.isEmpty())) {
                int[] iArr3 = j8dVar.P3;
                RectF rectF = j8dVar.V1;
                j8dVar.getLocationOnScreen(iArr3);
                iArr2[0] = (int) (rectF.centerX() + iArr3[0]);
                iArr2[1] = (int) (rectF.centerY() + iArr3[1]);
                tyVar.b = true;
            }
            int i = iArr2[0];
            int[] iArr4 = this.r0;
            iArr4[0] = i;
            iArr4[1] = iArr2[1];
            iArr[0] = cm.M(22.0f) + ((i - this.Z.l()) - cm.M(6.0f));
            iArr[1] = cm.M(22.0f) + (iArr4[1] - this.Z.getHeight());
            return;
        }
        this.Z.getLocationOnScreen(iArr);
        iArr[0] = fr1.h(6.0f, this.Z.getWidth() - this.Z.l(), iArr[0]);
    }

    public final void c(Runnable runnable, boolean z) {
        boolean z2;
        mi7 mi7Var;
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
        if (!z && (mi7Var = this.h0) != null && this.i0) {
            mi7Var.b();
            if (this.h0.getReactionsWindow() != null && this.h0.getReactionsWindow().a != null) {
                this.h0.getReactionsWindow().a.animate().alpha(0.0f).setDuration(180L).start();
            }
            this.h0.animate().alpha(0.01f).translationY(-cm.M(12.0f)).scaleX(0.6f).scaleY(0.6f).setDuration(180L).start();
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
        ofFloat.addUpdateListener(new u30((byte) 6, this, z2));
        this.C0.addListener(new x5(this, z, z2, runnable));
        this.C0.setInterpolator(i83.h);
        this.C0.setDuration(350L);
        this.C0.start();
    }

    public final void d(ug7 ug7Var) {
        pg7 j = j(ug7Var);
        if (j != null) {
            j.a();
            ArrayList arrayList = j.d;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                e((ug7) obj);
            }
            return;
        }
        e(ug7Var);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        TLRPC.messages_AvailableEffects messages_availableeffects;
        if (i == v18.x3 && (messages_availableeffects = ep7.s1(this.c).e5) != null && !messages_availableeffects.effects.isEmpty()) {
            u();
        }
    }

    @Override
    public final void dismiss() {
        if (this.x0) {
            return;
        }
        this.x0 = true;
        li7 li7Var = this.a0;
        if (li7Var != null) {
            li7Var.invalidate();
        }
        j12 j12Var = this.Z;
        if (j12Var != null) {
            j12Var.invalidate();
        }
        c(new ei7(this, (byte) 2), false);
        this.I.invalidate();
        v18.f(this.c).n(this, v18.x3);
    }

    public final void e(ug7 ug7Var) {
        bf2 bf2Var;
        qi7 qi7Var = this.N;
        if (qi7Var == null) {
            return;
        }
        int i = 0;
        int i2 = 0;
        while (true) {
            if (i2 < qi7Var.getChildCount()) {
                View childAt = qi7Var.getChildAt(i2);
                if (childAt instanceof bf2) {
                    bf2Var = (bf2) childAt;
                    if (bf2Var.getMessageObject() == ug7Var) {
                        break;
                    }
                }
                i2++;
            } else {
                bf2Var = null;
                break;
            }
        }
        bf2 bf2Var2 = bf2Var;
        int i3 = -1;
        while (true) {
            ArrayList arrayList = this.Q;
            if (i >= arrayList.size()) {
                break;
            }
            if (arrayList.get(i) == ug7Var) {
                i3 = (arrayList.size() - 1) - i;
            }
            i++;
        }
        if (bf2Var2 == null) {
            qi7Var.getAdapter().g(i3);
            return;
        }
        ug7Var.M1 = true;
        bf2Var2.D3(ug7Var, bf2Var2.getCurrentMessagesGroup(), bf2Var2.M2(), bf2Var2.N2(), bf2Var2.D2(), false);
        qi7Var.getAdapter().g(i3);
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
        a7b.f(false);
        a7b a7bVar = this.l0;
        if (a7bVar != null) {
            a7bVar.b(this.I);
        }
        super.dismiss();
        v18.f(this.c).n(this, v18.x3);
    }

    public final void h(float f, float f2, float f3, float f4, Canvas canvas) {
        if (this.F0 != null && this.G0 != null) {
            float f5 = (f + f3) / 2.0f;
            float f6 = (f2 + f4) / 2.0f;
            float M = cm.M(28.0f) + this.F0.c;
            RectF rectF = cm.P;
            float f7 = M / 2.0f;
            float f8 = f5 - f7;
            float M2 = cm.M(32.0f) / 2.0f;
            rectF.set(f8, f6 - M2, f5 + f7, f6 + M2);
            canvas.save();
            canvas.drawRoundRect(rectF, M2, M2, this.G0);
            this.F0.c(f8 + cm.M(14.0f), f6, 1.0f, -1, canvas);
            canvas.restore();
        }
    }

    public final long i() {
        ug7 messageObject;
        if (!this.t0 && this.h0 != null) {
            if (this.o0 != null) {
                this.t0 = true;
                return this.L;
            }
            bf2 bf2Var = this.T;
            if (bf2Var != null && (messageObject = bf2Var.getMessageObject()) != null) {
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

    public final pg7 j(ug7 ug7Var) {
        if (ug7Var.d1() != 0) {
            pg7 pg7Var = (pg7) this.S.f(ug7Var.d1());
            if (pg7Var == null || (pg7Var.d.size() > 1 && pg7Var.d(ug7Var) != null)) {
                return pg7Var;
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
        ag7 ag7Var;
        int i;
        qi7 qi7Var = this.N;
        if (qi7Var != null && qi7Var.getAdapter() != null && (ag7Var = this.P) != null) {
            int b = qi7Var.getAdapter().b();
            if (z) {
                if (b > 10) {
                    i = b % 10;
                } else {
                    i = 0;
                }
            } else {
                i = b - 1;
            }
            ag7Var.h1(i, cm.M(12.0f), z);
            this.D0 = z;
        }
    }

    public final void o(boolean z, float f) {
        ty tyVar = this.q0;
        if (tyVar != null) {
            j8d j8dVar = (j8d) tyVar.d;
            j8dVar.O3 = z;
            j8dVar.invalidate();
            return;
        }
        j12 j12Var = this.Z;
        if (j12Var != null) {
            if (z) {
                f = 0.0f;
            }
            j12Var.setAlpha(f);
        }
    }

    @Override
    public final void onBackPressed() {
        if (this.e0) {
            cm.w1(getCurrentFocus());
            this.e0 = false;
            return;
        }
        mi7 mi7Var = this.h0;
        if (mi7Var != null && mi7Var.getReactionsWindow() != null) {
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
        ji7 ji7Var = this.I;
        setContentView(ji7Var, layoutParams);
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.width = -1;
        attributes.height = -1;
        attributes.gravity = 119;
        attributes.dimAmount = 0.0f;
        attributes.softInputMode = 16;
        attributes.flags = (attributes.flags & (-3)) | (-1945959040);
        window.setAttributes(attributes);
        ji7Var.setSystemUiVisibility(256);
        cm.m3(ji7Var, !j6c.I.o());
    }

    public final void p(long j) {
        int i;
        ug7 ug7Var;
        TLRPC.TL_availableEffect Z0;
        this.L = j;
        boolean i2 = this.S.i();
        ArrayList arrayList = this.Q;
        if (!i2 && arrayList.size() >= 10) {
            i = arrayList.size() % 10;
        } else {
            i = 0;
        }
        if (i >= 0 && i < arrayList.size()) {
            ug7Var = (ug7) arrayList.get(i);
        } else {
            ug7Var = null;
        }
        if (ug7Var != null) {
            TLRPC.Message message = ug7Var.k;
            message.flags2 |= 4;
            message.effect = j;
        }
        if (this.h0 != null && (Z0 = ep7.s1(this.c).Z0(j)) != null) {
            this.h0.setSelectedReactionAnimated(vk9.e(Z0));
        }
    }

    public final void q(y56 y56Var) {
        int i = j6c.y8;
        f6c f6cVar = this.b;
        y56Var.W(j6c.p1(0.06f, j6c.u0(i, f6cVar)));
        y56Var.T(this.n0, pfe.k(f6cVar), false);
        ViewGroup viewGroup = y56Var.H;
        this.c0 = viewGroup;
        this.J.addView(viewGroup, zdf.c(-2.0f, -2));
    }

    public final void r(ArrayList arrayList) {
        cu6 cu6Var;
        bf2 bf2Var;
        int i;
        int i2;
        bf2 bf2Var2;
        ArrayList arrayList2;
        pg7 pg7Var;
        int i3 = 0;
        int i4 = 0;
        while (true) {
            int size = arrayList.size();
            cu6Var = this.S;
            if (i4 >= size) {
                break;
            }
            ug7 ug7Var = (ug7) arrayList.get(i4);
            if (ug7Var.E2()) {
                pg7 pg7Var2 = (pg7) cu6Var.f(ug7Var.e1());
                if (pg7Var2 == null) {
                    pg7Var2 = new pg7();
                    pg7Var2.n = false;
                    long d1 = ug7Var.d1();
                    pg7Var2.a = d1;
                    cu6Var.k(d1, pg7Var2);
                }
                ArrayList arrayList3 = pg7Var2.d;
                if (pg7Var2.d(ug7Var) == null) {
                    int i5 = 0;
                    while (true) {
                        if (i5 < arrayList3.size()) {
                            if (((ug7) arrayList3.get(i5)).f1() != ug7Var.f1()) {
                                i5++;
                            }
                        } else {
                            arrayList3.add(ug7Var);
                            break;
                        }
                    }
                }
            } else if (ug7Var.e1() != 0) {
                ug7Var.k.grouped_id = 0L;
                ug7Var.e = 0L;
            }
            i4++;
        }
        for (int i6 = 0; i6 < cu6Var.m(); i6++) {
            ((pg7) cu6Var.n(i6)).a();
        }
        ArrayList arrayList4 = this.Q;
        arrayList4.addAll(arrayList);
        int i7 = 0;
        while (i7 < arrayList4.size()) {
            int i8 = this.R;
            ug7 ug7Var2 = (ug7) arrayList4.get(i7);
            if (getContext() == null) {
                i = i7;
                i2 = 0;
            } else {
                bf2 bf2Var3 = this.E0;
                if (bf2Var3 == null) {
                    bf2 bf2Var4 = new bf2(getContext(), this.c, true, null, this.b);
                    this.E0 = bf2Var4;
                    bf2Var = bf2Var4;
                } else {
                    bf2Var = bf2Var3;
                }
                bf2Var.l6 = false;
                bf2Var.n6 = false;
                bf2Var.o6 = false;
                bf2Var.p6 = false;
                bf2Var.q6 = false;
                pg7 pg7Var3 = (pg7) cu6Var.f(ug7Var2.d1());
                im imVar = bf2Var.X0;
                imVar.s0 = true;
                ImageReceiver imageReceiver = bf2Var.I7;
                imageReceiver.s0 = true;
                ImageReceiver imageReceiver2 = bf2Var.b8;
                imageReceiver2.s0 = true;
                ImageReceiver imageReceiver3 = bf2Var.N7;
                imageReceiver3.s0 = true;
                if (pg7Var3 != null) {
                    ArrayList arrayList5 = pg7Var3.d;
                    if (arrayList5.size() != 1) {
                        if (arrayList5.size() != pg7Var3.f.size()) {
                            pg7Var3.a();
                        }
                        bf2Var.Yd = 0;
                        int i9 = 0;
                        i2 = 0;
                        while (i9 < arrayList5.size()) {
                            ug7 ug7Var3 = (ug7) arrayList5.get(i9);
                            mg7 d = pg7Var3.d(ug7Var3);
                            if (d != null && (d.l & 4) != 0) {
                                bf2 bf2Var5 = bf2Var;
                                arrayList2 = arrayList5;
                                pg7Var = pg7Var3;
                                bf2Var5.C3(ug7Var3, pg7Var, false, false, false, false);
                                bf2Var2 = bf2Var5;
                                i2 += bf2Var2.j7;
                            } else {
                                pg7 pg7Var4 = pg7Var3;
                                bf2Var2 = bf2Var;
                                arrayList2 = arrayList5;
                                pg7Var = pg7Var4;
                            }
                            i9++;
                            pg7 pg7Var5 = pg7Var;
                            arrayList5 = arrayList2;
                            bf2Var = bf2Var2;
                            pg7Var3 = pg7Var5;
                        }
                        i = i7;
                    }
                }
                i = i7;
                bf2Var.C3(ug7Var2, pg7Var3, false, false, false, false);
                imVar.s0 = false;
                imageReceiver.s0 = false;
                imageReceiver2.s0 = false;
                imageReceiver3.s0 = false;
                bf2Var.Z3();
                i2 = bf2Var.j7;
            }
            this.R = Math.max(i8, i2);
            i7 = i + 1;
        }
        qi7 qi7Var = this.N;
        qi7Var.getAdapter().f();
        int b = qi7Var.getAdapter().b();
        if (b > 10) {
            i3 = b % 10;
        }
        this.P.h1(i3, cm.M(12.0f), true);
    }

    public final j12 s(j12 j12Var, boolean z, View.OnClickListener onClickListener) {
        this.Z = j12Var;
        li7 li7Var = new li7(this, getContext(), j12Var.d, this.b, j12Var, z);
        this.a0 = li7Var;
        li7Var.setScaleX(this.Z.getScaleX());
        this.a0.setScaleY(this.Z.getScaleY());
        j12 j12Var2 = this.Z;
        li7 li7Var2 = this.a0;
        li7Var2.K = j12Var2.K;
        li7Var2.w0 = j12Var2.w0;
        li7Var2.i0.t(j12Var2.i0.i, false, true);
        li7Var2.j0 = j12Var2.j0;
        li7Var2.setEmoji(j12Var2.n.f[0]);
        li7Var2.i(j12Var2.x, j12Var2.w, true);
        li7Var2.V.e(true, j12Var2.V.c);
        li7Var2.I.e(true, j12Var2.I.c);
        int i = j12Var2.O;
        int i2 = j12Var2.P;
        li7Var2.O = i;
        li7Var2.P = i2;
        float f = j12Var2.S;
        float f2 = j12Var2.T;
        li7Var2.S = f;
        li7Var2.T = f2;
        this.a0.V.e(true, j12Var.V.c);
        this.a0.setOnClickListener(onClickListener);
        this.J.addView(this.a0, new ViewGroup.LayoutParams(j12Var.getWidth(), j12Var.getHeight()));
        j12 j12Var3 = this.Z;
        j12Var.getHeight();
        this.b0 = j12Var3.m();
        b(this.u0);
        return this.a0;
    }

    @Override
    public final void show() {
        if (!cm.N1(getContext())) {
            return;
        }
        a7b.f(true);
        super.show();
        final float alpha = this.Z.getAlpha();
        o(true, alpha);
        cba.d(new rvc() {
            @Override
            public final void a(Object obj, Object obj2) {
                ui7 ui7Var = ui7.this;
                ui7Var.o(false, alpha);
                ui7Var.e = (Bitmap) obj;
                Paint paint = new Paint(1);
                ui7Var.h = paint;
                Bitmap bitmap = ui7Var.e;
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                BitmapShader bitmapShader = new BitmapShader(bitmap, tileMode, tileMode);
                ui7Var.f = bitmapShader;
                paint.setShader(bitmapShader);
                ui7Var.n = new Matrix();
                x95 x95Var = ui7Var.m0;
                x95Var.c((Bitmap) obj2);
                um0.d(x95Var, ui7Var.I);
                ViewGroup viewGroup = ui7Var.c0;
                if (viewGroup != null) {
                    viewGroup.invalidate();
                }
            }
        });
        ji7 ji7Var = this.K;
        if (ji7Var != null) {
            ji7Var.bringToFront();
        }
        c(null, true);
    }

    public final void t(long j) {
        TLRPC.Message message;
        TLRPC.MessageMedia messageMedia;
        boolean z;
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        y2c y2cVar = null;
        if (i > 0) {
            y2cVar = new y2c(fhb.j1(false, on6.H(',', "UnlockPaidContent", (int) j), 0.7f, null), 14.0f, cm.o());
        }
        this.F0 = y2cVar;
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
                ug7 ug7Var = (ug7) arrayList.get(i2);
                if (ug7Var != null && (message = ug7Var.k) != null && (messageMedia = message.media) != null) {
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
        this.h0.animate().scaleY(1.0f).scaleX(1.0f).alpha(1.0f).setDuration(420L).setInterpolator(i83.h).start();
        this.h0.p(false);
    }

    public void m(long j) {
    }
}
