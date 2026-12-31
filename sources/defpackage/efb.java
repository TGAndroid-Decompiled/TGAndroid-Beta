package defpackage;

import android.animation.ValueAnimator;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.graphics.Paint;
import android.graphics.RectF;
import android.media.AudioManager;
import android.net.Uri;
import android.os.Build;
import android.text.Editable;
import android.util.LongSparseArray;
import android.view.GestureDetector;
import android.view.KeyEvent;
import android.view.SurfaceView;
import android.view.View;
import android.view.WindowManager;
import android.window.OnBackInvokedDispatcher;
import java.util.ArrayList;
import java.util.WeakHashMap;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.l;
public final class efb implements ss7, th0 {
    public static boolean A1;
    public static e0d C1;
    public static boolean D1;
    public static boolean G1;
    public boolean A0;
    public final ArrayList B0;
    public ny C0;
    public dfb D0;
    public id6 E0;
    public iu5 F0;
    public SurfaceView G0;
    public jd6 H0;
    public boolean I;
    public Uri I0;
    public ValueAnimator J;
    public y40 J0;
    public ValueAnimator K;
    public boolean K0;
    public ValueAnimator L;
    public boolean L0;
    public long M;
    public final ep M0;
    public int N;
    public boolean N0;
    public float O;
    public boolean O0;
    public float P;
    public final ArrayList P0;
    public y8b Q;
    public boolean Q0;
    public float R;
    public l8b R0;
    public float S;
    public int S0;
    public float T;
    public qnc T0;
    public float U;
    public boolean U0;
    public float V;
    public boolean V0;
    public float W;
    public e0d W0;
    public int X0;
    public float Y;
    public boolean Y0;
    public float Z;
    public int[] Z0;
    public float a0;
    public boolean a1;
    public float b0;
    public boolean b1;
    public float c0;
    public boolean c1;
    public float d0;
    public boolean d1;
    public boolean e0;
    public final hb8 e1;
    public final e f;
    public float f0;
    public boolean f1;
    public boolean g0;
    public n9b g1;
    public int h;
    public float h0;
    public final LongSparseIntArray h1;
    public float i0;
    public boolean i1;
    public boolean j0;
    public boolean j1;
    public boolean k0;
    public boolean k1;
    public boolean l0;
    public boolean l1;
    public GestureDetector m0;
    public boolean m1;
    public WindowManager n;
    public boolean n0;
    public boolean n1;
    public boolean o0;
    public boolean o1;
    public boolean p0;
    public boolean p1;
    public boolean q0;
    public ocb q1;
    public WindowManager.LayoutParams r;
    public veb r0;
    public hb8 r1;
    public teb s;
    public boolean s1;
    public int t0;
    public float t1;
    public boolean u0;
    public boolean u1;
    public float v0;
    public boolean v1;
    public ueb w;
    public final bfb w0;
    public long w1;
    public b8a x;
    public afb x0;
    public zi9 x1;
    public boolean y;
    public Dialog y0;
    public ValueAnimator y1;
    public th0 z0;
    public boolean z1;
    public static final ArrayList B1 = new ArrayList();
    public static float E1 = 1.0f;
    public static boolean F1 = true;
    public static final LongSparseArray H1 = new LongSparseArray();
    public boolean a = oia.W;
    public boolean b = true;
    public boolean c = false;
    public boolean d = false;
    public boolean e = true;
    public final j63 H = new j63();
    public final RectF X = new RectF();
    public final float[] s0 = new float[2];

    public efb(e eVar) {
        ?? obj = new Object();
        obj.k = 1.0f;
        this.w0 = obj;
        this.B0 = new ArrayList();
        this.K0 = true;
        this.M0 = new ep((int[]) null);
        this.P0 = new ArrayList();
        this.c1 = false;
        this.e1 = new hb8(this, (byte) 4);
        this.h1 = new LongSparseIntArray();
        new Paint(1);
        this.f = eVar;
    }

    public static boolean B(z77 z77Var) {
        if (C1 != null) {
            if ((z77Var.D == 23 || z77Var.n5()) && !D1 && C1.messageId == z77Var.j1() && C1.messageType != 3) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static void N(long j, e0d e0dVar, Editable editable) {
        if (j != 0 && e0dVar != null) {
            H1.put(j + (j >> 16) + (e0dVar.id << 16), editable);
        }
    }

    public static CharSequence y(long j, e0d e0dVar) {
        if (j == 0 || e0dVar == null) {
            return "";
        }
        return (CharSequence) H1.get(j + (j >> 16) + (e0dVar.id << 16), "");
    }

    public final boolean A() {
        e eVar;
        if (!this.a1 && !this.c1 && !this.b1 && !this.O0 && !this.u0 && !this.y && this.y0 == null && this.z0 == null && !this.K0 && !this.L0 && this.Y == 1.0f && this.i0 == 0.0f && !this.l1) {
            if ((!this.o1 || !this.a) && !this.n1 && !this.m1 && !this.s1 && this.Z == 0.0f && this.x1 == null) {
                if (!this.b || (eVar = this.f) == null || eVar.getLastStoryViewer() == this) {
                    return false;
                }
                return true;
            }
            return true;
        }
        return true;
    }

    public final void C() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.efb.C():void");
    }

    public final void D(boolean z) {
        int i;
        Activity X = pm.X(this.f.getContext());
        if (X != null) {
            if (z) {
                i = 1;
            } else {
                i = -1;
            }
            try {
                X.setRequestedOrientation(i);
            } catch (Exception unused) {
            }
            if (z) {
                X.getWindow().addFlags(128);
            } else {
                X.getWindow().clearFlags(128);
            }
        }
    }

    public final void E(int i, Context context, e0d e0dVar, b9b b9bVar) {
        if (e0dVar != null) {
            this.h = i;
            if (e0dVar.dialogId <= 0 || gg7.w1(i).b2(Long.valueOf(e0dVar.dialogId)) != null) {
                if (e0dVar.dialogId < 0 && gg7.w1(this.h).O0(Long.valueOf(-e0dVar.dialogId)) == null) {
                    return;
                }
                ArrayList arrayList = new ArrayList();
                arrayList.add(Long.valueOf(e0dVar.dialogId));
                F(i, context, e0dVar, arrayList, 0, null, null, b9bVar, false);
            }
        }
    }

    public final void F(int i, Context context, e0d e0dVar, ArrayList arrayList, int i2, l8b l8bVar, qnc qncVar, afb afbVar, boolean z) {
        boolean z2;
        boolean z3;
        int i3;
        boolean z4;
        boolean z5;
        OnBackInvokedDispatcher findOnBackInvokedDispatcher;
        boolean G12 = pm.G1(context);
        ArrayList arrayList2 = this.B0;
        if (!G12) {
            arrayList2.clear();
            return;
        }
        ValueAnimator valueAnimator = this.J;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.J = null;
        }
        if (this.q0) {
            arrayList2.clear();
            return;
        }
        E1 = 1.0f;
        dfb dfbVar = this.D0;
        if (dfbVar != null) {
            dfbVar.setSpeed(1.0f);
        }
        boolean z6 = false;
        if (!pm.S1() && !this.u1) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.b = z2;
        if (oia.W && z2) {
            z3 = true;
        } else {
            z3 = false;
        }
        this.a = z3;
        if (e0dVar == null) {
            i3 = 0;
        } else {
            i3 = e0dVar.messageId;
        }
        this.X0 = i3;
        if (e0dVar != null && l8bVar == null && qncVar == null) {
            z4 = true;
        } else {
            z4 = false;
        }
        this.Q0 = z4;
        this.V0 = false;
        if (e0dVar != null) {
            this.W0 = e0dVar;
            C1 = e0dVar;
        }
        this.R0 = l8bVar;
        this.T0 = qncVar;
        this.x0 = afbVar;
        this.U0 = z;
        this.h = i;
        this.a0 = 0.0f;
        this.b0 = 0.0f;
        veb vebVar = this.r0;
        if (vebVar != null) {
            vebVar.setHorizontalProgressToDismiss(0.0f);
            this.r0.J0 = 0;
        }
        this.h0 = 0.0f;
        this.d0 = 0.0f;
        this.p0 = false;
        this.Z = 0.0f;
        this.q0 = true;
        this.d1 = false;
        this.c1 = false;
        this.h1.clear();
        pm.r(this.e1);
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        this.r = layoutParams;
        layoutParams.height = -1;
        layoutParams.format = -3;
        layoutParams.width = -1;
        layoutParams.gravity = 51;
        layoutParams.type = 99;
        layoutParams.softInputMode = 16;
        pm.m(layoutParams);
        this.r.flags = -2147417728;
        this.K0 = false;
        this.f1 = false;
        e R = LaunchActivity.R();
        if (this.s == null) {
            this.m0 = new GestureDetector(new c7a(this, (byte) 1));
            this.s = new teb(this, context, R);
        }
        if (this.w == null) {
            this.w = new ueb(this, context);
            veb vebVar2 = new veb(this, this.h, context, this, this.H);
            this.r0 = vebVar2;
            vebVar2.setDelegate(new web(this, l8bVar, arrayList, context));
            this.w.addView(this.r0, g2i.e(-1, -1, 1));
            this.C0 = new ny(context);
            if (this.a) {
                SurfaceView surfaceView = new SurfaceView(context);
                this.G0 = surfaceView;
                surfaceView.setZOrderMediaOverlay(false);
                this.G0.setZOrderOnTop(false);
                this.C0.addView(this.G0);
            } else {
                iu5 iu5Var = new iu5((byte) 3, context, this);
                this.F0 = iu5Var;
                this.C0.addView(iu5Var);
            }
            jd6 jd6Var = new jd6(context, this.h);
            this.H0 = jd6Var;
            jd6Var.setVisibility(8);
            this.C0.addView(this.H0);
            ?? view = new View(context);
            Paint paint = new Paint(1);
            view.a = paint;
            view.c = new o6a(view, (byte) 10);
            view.d = new un((View) view);
            view.e = new un((View) view);
            paint.setColor(-1);
            this.g1 = view;
            this.w.addView((View) view, g2i.d(-1, -1.0f, 0, 4.0f, 0.0f, 4.0f, 0.0f));
        }
        jd6 jd6Var2 = this.H0;
        if (jd6Var2 != null) {
            jd6Var2.setAccount(this.h);
        }
        pm.F2(this.C0);
        this.s.addView(this.C0);
        SurfaceView surfaceView2 = this.G0;
        if (surfaceView2 != null) {
            surfaceView2.setVisibility(4);
        }
        pm.F2(this.w);
        this.s.addView(this.w);
        this.s.setClipChildren(false);
        if (this.Q0) {
            W();
        }
        veb vebVar3 = this.r0;
        if (l8bVar != null) {
            vebVar3.D(this.h, l8bVar.d, l8bVar.h());
        } else {
            int i4 = this.h;
            vebVar3.E0 = arrayList;
            vebVar3.C0 = i4;
            vebVar3.setAdapter(null);
            vebVar3.setAdapter(vebVar3.D0);
            vebVar3.setCurrentItem(i2);
            vebVar3.G0 = true;
        }
        this.n = (WindowManager) context.getSystemService("window");
        if (R == null || R.getLayoutContainer() == null || R.isSupportEdgeToEdge()) {
            this.b = false;
        }
        if (this.b && R != null && R.isSupportEdgeToEdge()) {
            z5 = true;
        } else {
            z5 = false;
        }
        this.c = z5;
        ueb uebVar = this.w;
        i9b i9bVar = new i9b(this, (byte) 3);
        WeakHashMap weakHashMap = fqf.a;
        xpf.i(uebVar, i9bVar);
        boolean z7 = this.b;
        teb tebVar = this.s;
        if (z7) {
            pm.F2(tebVar);
            this.s.setTag(2131296649, new Object());
            R.getLayoutContainer().addView(this.s);
            if (!this.c) {
                pm.a3(R.getParentActivity(), R.getClassGuid());
            }
        } else {
            tebVar.setFocusable(false);
            this.w.setFocusable(false);
            this.w.setSystemUiVisibility(1792);
            pm.x3(this.n, this.s, this.r);
            this.n.addView(this.s, this.r);
            if (Build.VERSION.SDK_INT >= 33 && (findOnBackInvokedDispatcher = this.s.findOnBackInvokedDispatcher()) != null) {
                findOnBackInvokedDispatcher.registerOnBackInvokedCallback(0, new iq(this, (byte) 4));
            }
        }
        this.s.requestLayout();
        D1 = true;
        W();
        this.Y = 0.0f;
        l();
        A1 = true;
        if (F1) {
            F1 = false;
            if (((AudioManager) this.s.getContext().getSystemService("audio")).getRingerMode() != 2) {
                z6 = true;
            }
            G1 = z6;
        }
        if (this.b) {
            D(true);
        }
        if (!this.b) {
            B1.add(this);
        }
        if (R != null) {
            pm.x1(R.getFragmentView());
        }
    }

    public final void G(Context context, int i, l8b l8bVar, b9b b9bVar) {
        this.h = zhf.w0;
        ArrayList arrayList = new ArrayList();
        arrayList.add(Long.valueOf(l8bVar.d));
        this.S0 = i;
        K(context, null, arrayList, 0, l8bVar, null, b9bVar, false);
    }

    public final void H(Context context, long j, afb afbVar) {
        ArrayList<e0d> arrayList;
        this.h = zhf.w0;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(Long.valueOf(j));
        t8b S1 = gg7.w1(this.h).S1();
        int i = S1.a;
        qnc x = S1.x(j);
        if (x != null) {
            int i2 = 0;
            while (true) {
                int size = x.stories.size();
                arrayList = x.stories;
                if (i2 >= size) {
                    break;
                }
                if (h9b.w(i, arrayList.get(i2))) {
                    x.stories.remove(i2);
                    i2--;
                }
                i2++;
            }
            if (arrayList.isEmpty() && !S1.K(j)) {
                S1.g.remove(x);
                S1.h.remove(x);
                ws7.f(i).k(ws7.E5, new Object[0]);
            }
        }
        K(context, null, arrayList2, 0, null, null, afbVar, false);
    }

    public final void I(Context context, qnc qncVar, g88 g88Var) {
        ArrayList<e0d> arrayList;
        if (qncVar != null && (arrayList = qncVar.stories) != null && !arrayList.isEmpty()) {
            this.h = zhf.w0;
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(Long.valueOf(nth.n(qncVar.peer)));
            K(context, qncVar.stories.get(0), arrayList2, 0, null, qncVar, g88Var, false);
            return;
        }
        this.B0.clear();
    }

    public final void J(Context context, e0d e0dVar, b9b b9bVar) {
        E(zhf.w0, context, e0dVar, b9bVar);
    }

    public final void K(Context context, e0d e0dVar, ArrayList arrayList, int i, l8b l8bVar, qnc qncVar, afb afbVar, boolean z) {
        F(zhf.w0, context, e0dVar, arrayList, i, l8bVar, qncVar, afbVar, z);
    }

    public final void L(e eVar) {
        e R = LaunchActivity.R();
        if (R == null) {
            return;
        }
        if (this.b) {
            R.presentFragment(eVar);
            return;
        }
        R.presentFragment(eVar);
        o(false);
    }

    public final void M() {
        ArrayList arrayList;
        this.I0 = null;
        O(false);
        c(true);
        dfb dfbVar = this.D0;
        if (dfbVar != null) {
            dfbVar.release(null);
            this.D0 = null;
        }
        jd6 jd6Var = this.H0;
        if (jd6Var != null) {
            jd6Var.e(0L, null);
        }
        id6 id6Var = this.E0;
        if (id6Var != null && !md6.a(id6Var)) {
            id6 id6Var2 = this.E0;
            if (id6Var2.n) {
                id6Var2.d();
            } else {
                id6Var2.h();
            }
        }
        this.E0 = null;
        md6 md6Var = md6.H;
        if (md6Var != null && md6Var.c == this) {
            md6Var.c = null;
            kd6 kd6Var = md6Var.w;
            LaunchActivity launchActivity = md6Var.x;
            if (launchActivity != null) {
                if (launchActivity != null) {
                    launchActivity.d1.remove(kd6Var);
                }
                md6Var.x = null;
            }
            vj8 vj8Var = md6Var.a;
            if (vj8Var != null && vj8Var.f()) {
                vj8 vj8Var2 = md6Var.a;
                if (vj8Var2.c == 0) {
                    md6Var.a = null;
                    md6Var.b(null);
                    vj8Var2.h();
                }
            }
        }
        int i = 0;
        while (true) {
            arrayList = this.P0;
            if (i >= arrayList.size()) {
                break;
            }
            ((dfb) arrayList.get(i)).release(null);
            i++;
        }
        arrayList.clear();
        bm6 bm6Var = gg7.w1(this.h).S1().m;
        for (int i2 = 0; i2 < bm6Var.m(); i2++) {
            ((gsf) bm6Var.n(i2)).b(false);
        }
        if (this.b) {
            D(false);
        }
        e eVar = this.f;
        if (eVar != null) {
            eVar.removeSheet(this);
        }
        B1.remove(this);
        this.B0.clear();
        this.i0 = 0.0f;
        C1 = null;
    }

    public final void O(boolean z) {
        this.u0 = z;
        if (z) {
            o6a o6aVar = this.g1.c;
            pm.r(o6aVar);
            o6aVar.run();
        }
        U();
    }

    public final void P(boolean z) {
        xb8 currentPeerView;
        xb8 currentPeerView2;
        wb8 wb8Var;
        dfb dfbVar;
        y40 y40Var;
        if (this.d1 != z) {
            this.d1 = z;
            if (z && !this.i1 && (currentPeerView2 = this.r0.getCurrentPeerView()) != null && (wb8Var = currentPeerView2.s1) != null && !wb8Var.f && wb8Var.b == null) {
                if (!this.o0 && !this.n0 && (y40Var = this.J0) != null && ((dfb) y40Var.c) != null) {
                    currentPeerView2.G0.invalidate();
                    dy0.IMPACT_LIGHT.a();
                }
                y40 y40Var2 = this.J0;
                if (y40Var2 != null && (dfbVar = (dfb) y40Var2.c) != null && !this.o0) {
                    dfbVar.setSeeking(true);
                }
                this.o0 = true;
            }
            U();
            veb vebVar = this.r0;
            if (vebVar != null && (currentPeerView = vebVar.getCurrentPeerView()) != null) {
                currentPeerView.setLongpressed(this.d1);
            }
        }
    }

    public final void Q(boolean z) {
        LaunchActivity launchActivity = LaunchActivity.N1;
        if (this.b && launchActivity != null) {
            if (z) {
                this.A0 = pm.Q0(launchActivity.getWindow());
            }
            if (this.A0) {
                pm.m3(launchActivity, !z);
            }
        }
    }

    public final void R() {
        s47 s47Var;
        xv3 editField;
        xb8 currentPeerView = this.r0.getCurrentPeerView();
        if (currentPeerView != null && currentPeerView.F1 != null && (((s47Var = currentPeerView.F2) == null || s47Var.getVisibility() != 0) && (editField = currentPeerView.F1.getEditField()) != null)) {
            editField.requestFocus();
            pm.J3(editField);
            pm.i3(new hb8(this, (byte) 6), 200L);
            return;
        }
        i();
    }

    public final void S() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.efb.S():void");
    }

    public final void T() {
        boolean z = G1;
        G1 = !z;
        dfb dfbVar = this.D0;
        int i = 0;
        if (dfbVar != null) {
            dfbVar.setAudioEnabled(z, false);
        }
        while (true) {
            ArrayList arrayList = this.P0;
            if (i >= arrayList.size()) {
                break;
            }
            ((dfb) arrayList.get(i)).setAudioEnabled(!G1, true);
            i++;
        }
        xb8 currentPeerView = this.r0.getCurrentPeerView();
        if (currentPeerView != null) {
            currentPeerView.b1.a(G1, true);
        }
        if (!G1) {
            this.g1.b();
        }
    }

    public final void U() {
        if (this.r0 == null) {
            return;
        }
        boolean A = A();
        boolean z = true;
        if (this.b) {
            e eVar = this.f;
            if (eVar.isPaused() || !eVar.isLastFragment()) {
                A = true;
            }
        }
        if (l.u().Z) {
            A = true;
        }
        this.r0.setPaused(A);
        dfb dfbVar = this.D0;
        if (dfbVar != null) {
            if (A) {
                dfbVar.pause();
            } else {
                dfbVar.play(E1);
            }
        }
        this.r0.H0 = (this.y || this.K0 || this.L0 || this.d1 || this.i1 || this.i0 != 0.0f || this.m1) ? false : false;
    }

    public final void V() {
        float l = Utilities.l(Math.abs(Math.max(this.b0, this.a0) / pm.M(80.0f)));
        if (this.Z != l) {
            this.Z = l;
            l();
            xb8 currentPeerView = this.r0.getCurrentPeerView();
            if (currentPeerView != null && currentPeerView.b2) {
                currentPeerView.invalidate();
            }
            id6 id6Var = this.E0;
            if (id6Var != null) {
                id6Var.F((1.0f - this.Z) * this.Y);
            }
        }
        teb tebVar = this.s;
        if (tebVar != null) {
            tebVar.invalidate();
        }
    }

    public final void W() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.efb.W():void");
    }

    @Override
    public final void a(boolean z) {
        o(true);
    }

    public final void c(boolean z) {
        boolean z2;
        boolean z3 = n21.a;
        if (this.q0 && !z) {
            z2 = false;
        } else {
            z2 = true;
        }
        if (this.e != z2) {
            this.e = z2;
            SurfaceView surfaceView = this.G0;
            if (surfaceView != null) {
                surfaceView.setSecure(!z2);
            }
            jd6 jd6Var = this.H0;
            if (jd6Var != null) {
                jd6Var.setSecure(!z2);
            }
            if (this.b) {
                e eVar = this.f;
                if (eVar.getParentActivity() != null) {
                    if (z2) {
                        eVar.getParentActivity().getWindow().clearFlags(8192);
                        pm.j2();
                        return;
                    }
                    eVar.getParentActivity().getWindow().addFlags(8192);
                    pm.j2();
                    return;
                }
                return;
            }
            WindowManager.LayoutParams layoutParams = this.r;
            if (z2) {
                layoutParams.flags &= -8193;
                pm.j2();
            } else {
                layoutParams.flags |= 8192;
                pm.j2();
            }
            try {
                this.n.updateViewLayout(this.s, this.r);
            } catch (Exception e) {
                qe4.g(e, true);
            }
        }
    }

    @Override
    public final View d() {
        return this.s;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        ArrayList arrayList;
        int i3 = 0;
        if (i == ws7.G5) {
            if (this.R0 == ((l8b) objArr[0])) {
                x();
                veb vebVar = this.r0;
                l8b l8bVar = this.R0;
                vebVar.D(this.h, l8bVar.d, l8bVar.h());
                b8a b8aVar = this.x;
                if (b8aVar != null) {
                    e0d selectedStory = b8aVar.getSelectedStory();
                    ArrayList arrayList2 = new ArrayList();
                    int i4 = 0;
                    while (i3 < this.R0.i.size()) {
                        if (selectedStory != null && selectedStory.id == ((z77) this.R0.i.get(i3)).l.id) {
                            i4 = i3;
                        }
                        arrayList2.add(((z77) this.R0.i.get(i3)).l);
                        i3++;
                    }
                    this.x.b(i4, this.R0.d, arrayList2);
                }
            }
        } else if (i == ws7.E5) {
            afb afbVar = this.x0;
            if (afbVar instanceof b9b) {
                b9b b9bVar = (b9b) afbVar;
                if (b9bVar.r && !b9bVar.n) {
                    t8b S1 = gg7.w1(this.h).S1();
                    if (b9bVar.f) {
                        arrayList = S1.h;
                    } else {
                        arrayList = S1.g;
                    }
                    ArrayList<Long> dialogIds = this.r0.getDialogIds();
                    boolean z = false;
                    for (int i5 = 0; i5 < arrayList.size(); i5++) {
                        long n = nth.n(((qnc) arrayList.get(i5)).peer);
                        if ((!b9bVar.h || S1.K(n)) && !dialogIds.contains(Long.valueOf(n))) {
                            dialogIds.add(Long.valueOf(n));
                            z = true;
                        }
                    }
                    if (z) {
                        this.r0.getAdapter().g();
                    }
                } else {
                    return;
                }
            }
            b8a b8aVar2 = this.x;
            if (b8aVar2 != null) {
                ArrayList arrayList3 = b8aVar2.h.K;
                while (i3 < arrayList3.size()) {
                    ((d7a) arrayList3.get(i3)).b();
                    i3++;
                }
            }
        } else {
            int i6 = ws7.e1;
            if (i != i6 && i != ws7.f1) {
                if (i == ws7.F5) {
                    long longValue = ((Long) objArr[0]).longValue();
                    int intValue = ((Integer) objArr[1]).intValue();
                    e0d e0dVar = this.W0;
                    if (e0dVar != null && e0dVar.dialogId == longValue && e0dVar.id == intValue) {
                        this.V0 = true;
                        return;
                    }
                    return;
                }
                return;
            }
            U();
            if (i == i6) {
                dfb dfbVar = this.D0;
                if (dfbVar != null) {
                    this.w1 = dfbVar.currentPosition;
                    this.D0.release(null);
                    this.D0 = null;
                    return;
                }
                this.w1 = 0L;
            } else if (!this.v1 && x() != null) {
                x().W0(false);
            }
        }
    }

    @Override
    public final void dismiss() {
        o(true);
    }

    @Override
    public final int e(int i) {
        return en2.f((((1.0f - this.Z) * 0.5f) + 0.5f) * this.Y, i, -16777216);
    }

    @Override
    public final boolean f() {
        return false;
    }

    @Override
    public final void g(int i) {
        if (this.t0 != i) {
            this.t0 = i;
            this.r0.setKeyboardHeight(i);
            this.r0.requestLayout();
            b8a b8aVar = this.x;
            if (b8aVar != null) {
                b8aVar.setKeyboardHeight(i);
            }
        }
    }

    @Override
    public final boolean h() {
        return this.N0;
    }

    public final void i() {
        if (this.L == null) {
            this.n0 = false;
            this.p0 = false;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.d0, 0.0f);
            this.L = ofFloat;
            ofFloat.addUpdateListener(new oeb(this, (byte) 2));
            this.L.addListener(new peb(this, (byte) 1));
            this.L.setDuration(250L);
            this.L.setInterpolator(kb.w);
            this.L.start();
        }
    }

    @Override
    public final j41 j() {
        return null;
    }

    public final void k(boolean z) {
        if (this.y1 == null) {
            if (this.t0 != 0) {
                pm.x1(this.x);
                return;
            }
            float f = 0.0f;
            if (!this.g0 && this.i0 == 0.0f) {
                return;
            }
            this.M0.d();
            if (!z) {
                float f2 = this.i0;
                b8a b8aVar = this.x;
                float f3 = b8aVar.c;
                if (f2 == f3) {
                    float f4 = f3 - 1.0f;
                    this.i0 = f4;
                    b8aVar.setOffset(f4);
                }
            }
            float f5 = this.i0;
            if (z) {
                f = this.x.c;
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(f5, f);
            this.y1 = ofFloat;
            ofFloat.addUpdateListener(new oeb(this, (byte) 3));
            this.y1.addListener(new gka(this, z, (byte) 4));
            ValueAnimator valueAnimator = this.y1;
            if (z) {
                valueAnimator.setDuration(350L);
                this.y1.setInterpolator(t43.h);
            } else {
                valueAnimator.setDuration(350L);
                this.y1.setInterpolator(t43.f);
            }
            this.y1.start();
        }
    }

    public final void l() {
        LaunchActivity launchActivity;
        if (this.b && (launchActivity = LaunchActivity.N1) != null) {
            launchActivity.H(true, true, true);
        }
    }

    public final void m() {
        if (this.x == null) {
            b8a b8aVar = new b8a(this, this.w.getContext());
            this.x = b8aVar;
            this.w.addView(b8aVar, 0);
        }
        xb8 currentPeerView = this.r0.getCurrentPeerView();
        if (currentPeerView != null) {
            if (this.R0 != null) {
                ArrayList arrayList = new ArrayList();
                for (int i = 0; i < this.R0.i.size(); i++) {
                    arrayList.add(((z77) this.R0.i.get(i)).l);
                }
                this.x.b(currentPeerView.getListPosition(), this.R0.d, arrayList);
                return;
            }
            this.x.b(currentPeerView.getSelectedPosition(), currentPeerView.getCurrentPeer(), currentPeerView.getStoryItems());
        }
    }

    public final void o(boolean z) {
        pm.x1(this.s);
        this.K0 = true;
        this.k1 = true;
        U();
        Q(false);
        W();
        this.M0.d();
        this.f0 = this.a0;
        this.I = false;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.Y, 0.0f);
        this.J = ofFloat;
        ofFloat.addUpdateListener(new oeb(this, (byte) 0));
        if (!z) {
            this.S = 0.0f;
            this.R = 0.0f;
            bfb bfbVar = this.w0;
            ImageReceiver imageReceiver = bfbVar.b;
            if (imageReceiver != null) {
                imageReceiver.t0(true, true);
            }
            ImageReceiver imageReceiver2 = bfbVar.c;
            if (imageReceiver2 != null) {
                imageReceiver2.t0(true, true);
            }
            bfbVar.c = null;
            bfbVar.b = null;
        } else {
            C();
        }
        pm.i3(new hb8(this, (byte) 2), 16L);
        if (this.f1) {
            this.f1 = false;
        }
    }

    @Override
    public final void p() {
        xb8 currentPeerView;
        boolean z = false;
        if (this.i0 != 0.0f) {
            b8a b8aVar = this.x;
            if (b8aVar.y > 0) {
                pm.x1(b8aVar);
                return;
            }
            u7a currentPage = b8aVar.getCurrentPage();
            if (currentPage != null) {
                f7a f7aVar = currentPage.r;
                m7a m7aVar = currentPage.f;
                if (m7aVar != null && m7aVar.a) {
                    m7aVar.a();
                    return;
                } else if (Math.abs(currentPage.c.getTranslationY() - f7aVar.getPaddingTop()) > pm.M(2.0f)) {
                    f7aVar.dispatchTouchEvent(pm.S());
                    f7aVar.E0(0);
                    return;
                }
            }
            k(false);
            return;
        }
        veb vebVar = this.r0;
        if (vebVar != null && (currentPeerView = vebVar.getCurrentPeerView()) != null) {
            z = currentPeerView.c0();
        }
        if (z) {
            return;
        }
        o(true);
    }

    public final void q() {
        xb8 xb8Var;
        veb vebVar = this.r0;
        if (vebVar != null) {
            ArrayList arrayList = vebVar.T0;
            for (int i = 0; i < vebVar.getChildCount(); i++) {
                View childAt = vebVar.getChildAt(i);
                if ((childAt instanceof l9b) && (xb8Var = ((l9b) childAt).a) != null && !xb8Var.y3) {
                    xb8Var.y3 = true;
                    wa8 wa8Var = xb8Var.F1;
                    if (wa8Var != null) {
                        wa8Var.n1();
                    }
                }
            }
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                xb8 xb8Var2 = (xb8) arrayList.get(i2);
                if (!xb8Var2.y3) {
                    xb8Var2.y3 = true;
                    wa8 wa8Var2 = xb8Var2.F1;
                    if (wa8Var2 != null) {
                        wa8Var2.n1();
                    }
                }
            }
        }
    }

    public final void r(KeyEvent keyEvent) {
        if (G1) {
            T();
            return;
        }
        xb8 currentPeerView = this.r0.getCurrentPeerView();
        if (currentPeerView != null) {
            wb8 wb8Var = currentPeerView.s1;
            if (!wb8Var.h() && wb8Var.e) {
                currentPeerView.R0(true);
                return;
            }
        }
        this.g1.onKeyDown(keyEvent.getKeyCode(), keyEvent);
    }

    @Override
    public final boolean s() {
        return !this.K0;
    }

    @Override
    public final boolean t(Dialog dialog) {
        try {
            this.y0 = dialog;
            dialog.setOnDismissListener(new of8(this, (byte) 11));
            dialog.show();
            U();
            return true;
        } catch (Throwable th) {
            qe4.g(th, true);
            this.y0 = null;
            return false;
        }
    }

    public final void u(Runnable runnable) {
        if (runnable != null) {
            this.B0.add(runnable);
        }
    }

    public final boolean v(teb tebVar, float f, float f2, boolean z) {
        wa8 wa8Var;
        wa8 wa8Var2;
        if (tebVar != null) {
            if (!this.a1) {
                if (this.x == null || this.i0 == 0.0f) {
                    xb8 currentPeerView = this.r0.getCurrentPeerView();
                    if (currentPeerView != null) {
                        if (!currentPeerView.s0(currentPeerView, ((f - this.w.getX()) - this.r0.getX()) - currentPeerView.getX(), ((f2 - this.w.getY()) - this.r0.getY()) - currentPeerView.getY(), z)) {
                            if (currentPeerView.Z1) {
                                return false;
                            }
                        } else {
                            return true;
                        }
                    }
                    if (z) {
                        return false;
                    }
                    if (currentPeerView != null && (wa8Var2 = currentPeerView.F1) != null && wa8Var2.getVisibility() == 0) {
                        if (f2 > currentPeerView.F1.getY() + currentPeerView.getY() + this.r0.getY() + this.w.getY()) {
                            return true;
                        }
                    }
                    if ((currentPeerView != null && (wa8Var = currentPeerView.F1) != null && wa8Var.d1()) || this.x1 != null) {
                        return true;
                    }
                    return pm.Z(tebVar, f, f2, currentPeerView);
                }
                return true;
            }
            return true;
        }
        return false;
    }

    @Override
    public final boolean w() {
        if (this.b && this.s != null) {
            return true;
        }
        return false;
    }

    public final xb8 x() {
        veb vebVar = this.r0;
        if (vebVar == null) {
            return null;
        }
        return vebVar.getCurrentPeerView();
    }

    public final void z() {
        if (this.q0) {
            pm.x1(this.s);
            this.K0 = true;
            this.N0 = false;
            this.Y = 0.0f;
            this.Z = 0.0f;
            U();
            this.S = 0.0f;
            this.R = 0.0f;
            bfb bfbVar = this.w0;
            ImageReceiver imageReceiver = bfbVar.b;
            if (imageReceiver != null) {
                imageReceiver.t0(true, true);
            }
            ImageReceiver imageReceiver2 = bfbVar.c;
            if (imageReceiver2 != null) {
                imageReceiver2.t0(true, true);
            }
            bfbVar.c = null;
            bfbVar.b = null;
            ueb uebVar = this.w;
            if (uebVar != null) {
                uebVar.a(true);
            }
            this.M0.e();
            y40 y40Var = this.J0;
            if (y40Var != null) {
                y40Var.m();
            }
            M();
            if (this.b) {
                pm.F2(this.s);
            } else {
                this.n.removeView(this.s);
            }
            this.s = null;
            q();
            this.q0 = false;
            this.d = false;
            l();
            hb8 hb8Var = this.r1;
            if (hb8Var != null) {
                hb8Var.run();
                this.r1 = null;
            }
        }
    }

    @Override
    public final void b(boolean z) {
    }

    @Override
    public final void n(Runnable runnable) {
    }
}
