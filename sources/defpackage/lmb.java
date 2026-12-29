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
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.l;
public final class lmb implements ax7, zh0 {
    public static boolean A1;
    public static TL_stories.StoryItem C1;
    public static boolean D1;
    public static boolean G1;
    public boolean A0;
    public final ArrayList B0;
    public ry C0;
    public kmb D0;
    public wg6 E0;
    public dmb F0;
    public SurfaceView G0;
    public xg6 H0;
    public boolean I;
    public Uri I0;
    public ValueAnimator J;
    public d50 J0;
    public ValueAnimator K;
    public boolean K0;
    public ValueAnimator L;
    public boolean L0;
    public long M;
    public final cp M0;
    public int N;
    public boolean N0;
    public float O;
    public boolean O0;
    public float P;
    public final ArrayList P0;
    public cgb Q;
    public boolean Q0;
    public float R;
    public pfb R0;
    public float S;
    public int S0;
    public float T;
    public flc T0;
    public float U;
    public boolean U0;
    public float V;
    public boolean V0;
    public float W;
    public TL_stories.StoryItem W0;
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
    public final dg8 e1;
    public final e f;
    public float f0;
    public boolean f1;
    public boolean g0;
    public rgb g1;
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
    public vib q1;
    public WindowManager.LayoutParams r;
    public bmb r0;
    public dg8 r1;
    public zlb s;
    public boolean s1;
    public int t0;
    public float t1;
    public boolean u0;
    public boolean u1;
    public float v0;
    public boolean v1;
    public amb w;
    public final imb w0;
    public long w1;
    public dea x;
    public hmb x0;
    public mo9 x1;
    public boolean y;
    public Dialog y0;
    public ValueAnimator y1;
    public zh0 z0;
    public boolean z1;
    public static final ArrayList B1 = new ArrayList();
    public static float E1 = 1.0f;
    public static boolean F1 = true;
    public static final LongSparseArray H1 = new LongSparseArray();
    public boolean a = apa.W;
    public boolean b = true;
    public boolean c = false;
    public boolean d = false;
    public boolean e = true;
    public final y73 H = new y73();
    public final RectF X = new RectF();
    public final float[] s0 = new float[2];

    public lmb(e eVar) {
        ?? obj = new Object();
        obj.k = 1.0f;
        this.w0 = obj;
        this.B0 = new ArrayList();
        this.K0 = true;
        this.M0 = new cp((int[]) null);
        this.P0 = new ArrayList();
        this.c1 = false;
        this.e1 = new dg8(this, (byte) 4);
        this.h1 = new LongSparseIntArray();
        new Paint(1);
        this.f = eVar;
    }

    public static boolean B(dc7 dc7Var) {
        if (C1 != null) {
            if ((dc7Var.D == 23 || dc7Var.n5()) && !D1 && C1.messageId == dc7Var.j1() && C1.messageType != 3) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static void N(long j, TL_stories.StoryItem storyItem, Editable editable) {
        if (j != 0 && storyItem != null) {
            H1.put(j + (j >> 16) + (storyItem.id << 16), editable);
        }
    }

    public static CharSequence y(long j, TL_stories.StoryItem storyItem) {
        if (j == 0 || storyItem == null) {
            return "";
        }
        return (CharSequence) H1.get(j + (j >> 16) + (storyItem.id << 16), "");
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lmb.C():void");
    }

    public final void D(boolean z) {
        int i;
        Activity X = nm.X(this.f.getContext());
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

    public final void E(int i, Context context, TL_stories.StoryItem storyItem, fgb fgbVar) {
        if (storyItem != null) {
            this.h = i;
            if (storyItem.dialogId <= 0 || mk7.w1(i).b2(Long.valueOf(storyItem.dialogId)) != null) {
                if (storyItem.dialogId < 0 && mk7.w1(this.h).O0(Long.valueOf(-storyItem.dialogId)) == null) {
                    return;
                }
                ArrayList arrayList = new ArrayList();
                arrayList.add(Long.valueOf(storyItem.dialogId));
                F(i, context, storyItem, arrayList, 0, null, null, fgbVar, false);
            }
        }
    }

    public final void F(int i, Context context, TL_stories.StoryItem storyItem, ArrayList arrayList, int i2, pfb pfbVar, flc flcVar, hmb hmbVar, boolean z) {
        boolean z2;
        boolean z3;
        int i3;
        boolean z4;
        boolean z5;
        OnBackInvokedDispatcher findOnBackInvokedDispatcher;
        boolean G12 = nm.G1(context);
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
        kmb kmbVar = this.D0;
        if (kmbVar != null) {
            kmbVar.setSpeed(1.0f);
        }
        boolean z6 = false;
        if (!nm.S1() && !this.u1) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.b = z2;
        if (apa.W && z2) {
            z3 = true;
        } else {
            z3 = false;
        }
        this.a = z3;
        if (storyItem == null) {
            i3 = 0;
        } else {
            i3 = storyItem.messageId;
        }
        this.X0 = i3;
        if (storyItem != null && pfbVar == null && flcVar == null) {
            z4 = true;
        } else {
            z4 = false;
        }
        this.Q0 = z4;
        this.V0 = false;
        if (storyItem != null) {
            this.W0 = storyItem;
            C1 = storyItem;
        }
        this.R0 = pfbVar;
        this.T0 = flcVar;
        this.x0 = hmbVar;
        this.U0 = z;
        this.h = i;
        this.a0 = 0.0f;
        this.b0 = 0.0f;
        bmb bmbVar = this.r0;
        if (bmbVar != null) {
            bmbVar.setHorizontalProgressToDismiss(0.0f);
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
        nm.r(this.e1);
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        this.r = layoutParams;
        layoutParams.height = -1;
        layoutParams.format = -3;
        layoutParams.width = -1;
        layoutParams.gravity = 51;
        layoutParams.type = 99;
        layoutParams.softInputMode = 16;
        nm.m(layoutParams);
        this.r.flags = -2147417728;
        this.K0 = false;
        this.f1 = false;
        e R = LaunchActivity.R();
        if (this.s == null) {
            this.m0 = new GestureDetector(new vlb(this));
            this.s = new zlb(this, context, R);
        }
        if (this.w == null) {
            this.w = new amb(this, context);
            bmb bmbVar2 = new bmb(this, this.h, context, this, this.H);
            this.r0 = bmbVar2;
            bmbVar2.setDelegate(new cmb(this, pfbVar, arrayList, context));
            this.w.addView(this.r0, euh.e(-1, -1, 1));
            this.C0 = new ry(context);
            if (this.a) {
                SurfaceView surfaceView = new SurfaceView(context);
                this.G0 = surfaceView;
                surfaceView.setZOrderMediaOverlay(false);
                this.G0.setZOrderOnTop(false);
                this.C0.addView(this.G0);
            } else {
                dmb dmbVar = new dmb(this, context);
                this.F0 = dmbVar;
                this.C0.addView(dmbVar);
            }
            xg6 xg6Var = new xg6(context, this.h);
            this.H0 = xg6Var;
            xg6Var.setVisibility(8);
            this.C0.addView(this.H0);
            ?? view = new View(context);
            Paint paint = new Paint(1);
            view.a = paint;
            view.c = new oca((Object) view, (byte) 10);
            view.d = new sn((View) view);
            view.e = new sn((View) view);
            paint.setColor(-1);
            this.g1 = view;
            this.w.addView((View) view, euh.d(-1, -1.0f, 0, 4.0f, 0.0f, 4.0f, 0.0f));
        }
        xg6 xg6Var2 = this.H0;
        if (xg6Var2 != null) {
            xg6Var2.setAccount(this.h);
        }
        nm.F2(this.C0);
        this.s.addView(this.C0);
        SurfaceView surfaceView2 = this.G0;
        if (surfaceView2 != null) {
            surfaceView2.setVisibility(4);
        }
        nm.F2(this.w);
        this.s.addView(this.w);
        this.s.setClipChildren(false);
        if (this.Q0) {
            W();
        }
        bmb bmbVar3 = this.r0;
        if (pfbVar != null) {
            bmbVar3.D(this.h, pfbVar.d, pfbVar.h());
        } else {
            int i4 = this.h;
            bmbVar3.E0 = arrayList;
            bmbVar3.C0 = i4;
            bmbVar3.setAdapter(null);
            bmbVar3.setAdapter(bmbVar3.D0);
            bmbVar3.setCurrentItem(i2);
            bmbVar3.G0 = true;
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
        amb ambVar = this.w;
        tlb tlbVar = new tlb(this, (byte) 0);
        WeakHashMap weakHashMap = cif.a;
        uhf.i(ambVar, tlbVar);
        boolean z7 = this.b;
        zlb zlbVar = this.s;
        if (z7) {
            nm.F2(zlbVar);
            this.s.setTag(2131296649, new Object());
            R.getLayoutContainer().addView(this.s);
            if (!this.c) {
                nm.a3(R.getParentActivity(), R.getClassGuid());
            }
        } else {
            zlbVar.setFocusable(false);
            this.w.setFocusable(false);
            this.w.setSystemUiVisibility(1792);
            nm.x3(this.n, this.s, this.r);
            this.n.addView(this.s, this.r);
            if (Build.VERSION.SDK_INT >= 33 && (findOnBackInvokedDispatcher = this.s.findOnBackInvokedDispatcher()) != null) {
                findOnBackInvokedDispatcher.registerOnBackInvokedCallback(0, new gq(this, (byte) 4));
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
            nm.x1(R.getFragmentView());
        }
    }

    public final void G(Context context, int i, pfb pfbVar, fgb fgbVar) {
        this.h = t9f.w0;
        ArrayList arrayList = new ArrayList();
        arrayList.add(Long.valueOf(pfbVar.d));
        this.S0 = i;
        K(context, null, arrayList, 0, pfbVar, null, fgbVar, false);
    }

    public final void H(Context context, long j, hmb hmbVar) {
        ArrayList<TL_stories.StoryItem> arrayList;
        this.h = t9f.w0;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(Long.valueOf(j));
        xfb S1 = mk7.w1(this.h).S1();
        int i = S1.a;
        flc x = S1.x(j);
        if (x != null) {
            int i2 = 0;
            while (true) {
                int size = x.stories.size();
                arrayList = x.stories;
                if (i2 >= size) {
                    break;
                }
                if (mgb.w(i, arrayList.get(i2))) {
                    x.stories.remove(i2);
                    i2--;
                }
                i2++;
            }
            if (arrayList.isEmpty() && !S1.K(j)) {
                S1.g.remove(x);
                S1.h.remove(x);
                ex7.f(i).k(ex7.E5, new Object[0]);
            }
        }
        K(context, null, arrayList2, 0, null, null, hmbVar, false);
    }

    public final void I(Context context, flc flcVar, v87 v87Var) {
        ArrayList<TL_stories.StoryItem> arrayList;
        if (flcVar != null && (arrayList = flcVar.stories) != null && !arrayList.isEmpty()) {
            this.h = t9f.w0;
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(Long.valueOf(gj3.n(flcVar.peer)));
            K(context, flcVar.stories.get(0), arrayList2, 0, null, flcVar, v87Var, false);
            return;
        }
        this.B0.clear();
    }

    public final void J(Context context, TL_stories.StoryItem storyItem, fgb fgbVar) {
        E(t9f.w0, context, storyItem, fgbVar);
    }

    public final void K(Context context, TL_stories.StoryItem storyItem, ArrayList arrayList, int i, pfb pfbVar, flc flcVar, hmb hmbVar, boolean z) {
        F(t9f.w0, context, storyItem, arrayList, i, pfbVar, flcVar, hmbVar, z);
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
        kmb kmbVar = this.D0;
        if (kmbVar != null) {
            kmbVar.release(null);
            this.D0 = null;
        }
        xg6 xg6Var = this.H0;
        if (xg6Var != null) {
            xg6Var.e(0L, null);
        }
        wg6 wg6Var = this.E0;
        if (wg6Var != null && !ah6.a(wg6Var)) {
            wg6 wg6Var2 = this.E0;
            if (wg6Var2.n) {
                wg6Var2.d();
            } else {
                wg6Var2.h();
            }
        }
        this.E0 = null;
        ah6 ah6Var = ah6.H;
        if (ah6Var != null && ah6Var.c == this) {
            ah6Var.c = null;
            yg6 yg6Var = ah6Var.w;
            LaunchActivity launchActivity = ah6Var.x;
            if (launchActivity != null) {
                if (launchActivity != null) {
                    launchActivity.d1.remove(yg6Var);
                }
                ah6Var.x = null;
            }
            po8 po8Var = ah6Var.a;
            if (po8Var != null && po8Var.f()) {
                po8 po8Var2 = ah6Var.a;
                if (po8Var2.c == 0) {
                    ah6Var.a = null;
                    ah6Var.c(null);
                    po8Var2.h();
                }
            }
        }
        int i = 0;
        while (true) {
            arrayList = this.P0;
            if (i >= arrayList.size()) {
                break;
            }
            ((kmb) arrayList.get(i)).release(null);
            i++;
        }
        arrayList.clear();
        sp6 sp6Var = mk7.w1(this.h).S1().m;
        for (int i2 = 0; i2 < sp6Var.m(); i2++) {
            ((ckf) sp6Var.n(i2)).b(false);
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
            oca ocaVar = this.g1.c;
            nm.r(ocaVar);
            ocaVar.run();
        }
        U();
    }

    public final void P(boolean z) {
        tg8 currentPeerView;
        tg8 currentPeerView2;
        sg8 sg8Var;
        kmb kmbVar;
        d50 d50Var;
        if (this.d1 != z) {
            this.d1 = z;
            if (z && !this.i1 && (currentPeerView2 = this.r0.getCurrentPeerView()) != null && (sg8Var = currentPeerView2.s1) != null && !sg8Var.f && sg8Var.b == null) {
                if (!this.o0 && !this.n0 && (d50Var = this.J0) != null && ((kmb) d50Var.c) != null) {
                    currentPeerView2.G0.invalidate();
                    oy0.IMPACT_LIGHT.a();
                }
                d50 d50Var2 = this.J0;
                if (d50Var2 != null && (kmbVar = (kmb) d50Var2.c) != null && !this.o0) {
                    kmbVar.setSeeking(true);
                }
                this.o0 = true;
            }
            U();
            bmb bmbVar = this.r0;
            if (bmbVar != null && (currentPeerView = bmbVar.getCurrentPeerView()) != null) {
                currentPeerView.setLongpressed(this.d1);
            }
        }
    }

    public final void Q(boolean z) {
        LaunchActivity launchActivity = LaunchActivity.N1;
        if (this.b && launchActivity != null) {
            if (z) {
                this.A0 = nm.Q0(launchActivity.getWindow());
            }
            if (this.A0) {
                nm.m3(launchActivity, !z);
            }
        }
    }

    public final void R() {
        r87 r87Var;
        ox3 editField;
        tg8 currentPeerView = this.r0.getCurrentPeerView();
        if (currentPeerView != null && currentPeerView.F1 != null && (((r87Var = currentPeerView.F2) == null || r87Var.getVisibility() != 0) && (editField = currentPeerView.F1.getEditField()) != null)) {
            editField.requestFocus();
            nm.J3(editField);
            nm.i3(new dg8(this, (byte) 6), 200L);
            return;
        }
        j();
    }

    public final void S() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lmb.S():void");
    }

    public final void T() {
        boolean z = G1;
        G1 = !z;
        kmb kmbVar = this.D0;
        int i = 0;
        if (kmbVar != null) {
            kmbVar.setAudioEnabled(z, false);
        }
        while (true) {
            ArrayList arrayList = this.P0;
            if (i >= arrayList.size()) {
                break;
            }
            ((kmb) arrayList.get(i)).setAudioEnabled(!G1, true);
            i++;
        }
        tg8 currentPeerView = this.r0.getCurrentPeerView();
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
        kmb kmbVar = this.D0;
        if (kmbVar != null) {
            if (A) {
                kmbVar.pause();
            } else {
                kmbVar.play(E1);
            }
        }
        this.r0.H0 = (this.y || this.K0 || this.L0 || this.d1 || this.i1 || this.i0 != 0.0f || this.m1) ? false : false;
    }

    public final void V() {
        float l = Utilities.l(Math.abs(Math.max(this.b0, this.a0) / nm.M(80.0f)));
        if (this.Z != l) {
            this.Z = l;
            l();
            tg8 currentPeerView = this.r0.getCurrentPeerView();
            if (currentPeerView != null && currentPeerView.b2) {
                currentPeerView.invalidate();
            }
            wg6 wg6Var = this.E0;
            if (wg6Var != null) {
                wg6Var.F((1.0f - this.Z) * this.Y);
            }
        }
        zlb zlbVar = this.s;
        if (zlbVar != null) {
            zlbVar.invalidate();
        }
    }

    public final void W() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lmb.W():void");
    }

    @Override
    public final void a(boolean z) {
        o(true);
    }

    public final void c(boolean z) {
        boolean z2;
        boolean z3 = z21.a;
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
            xg6 xg6Var = this.H0;
            if (xg6Var != null) {
                xg6Var.setSecure(!z2);
            }
            if (this.b) {
                e eVar = this.f;
                if (eVar.getParentActivity() != null) {
                    if (z2) {
                        eVar.getParentActivity().getWindow().clearFlags(8192);
                        nm.j2();
                        return;
                    }
                    eVar.getParentActivity().getWindow().addFlags(8192);
                    nm.j2();
                    return;
                }
                return;
            }
            WindowManager.LayoutParams layoutParams = this.r;
            if (z2) {
                layoutParams.flags &= -8193;
                nm.j2();
            } else {
                layoutParams.flags |= 8192;
                nm.j2();
            }
            try {
                this.n.updateViewLayout(this.s, this.r);
            } catch (Exception e) {
                ug4.g(e, true);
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
        if (i == ex7.G5) {
            if (this.R0 == ((pfb) objArr[0])) {
                x();
                bmb bmbVar = this.r0;
                pfb pfbVar = this.R0;
                bmbVar.D(this.h, pfbVar.d, pfbVar.h());
                dea deaVar = this.x;
                if (deaVar != null) {
                    TL_stories.StoryItem selectedStory = deaVar.getSelectedStory();
                    ArrayList arrayList2 = new ArrayList();
                    int i4 = 0;
                    while (i3 < this.R0.i.size()) {
                        if (selectedStory != null && selectedStory.id == ((dc7) this.R0.i.get(i3)).l.id) {
                            i4 = i3;
                        }
                        arrayList2.add(((dc7) this.R0.i.get(i3)).l);
                        i3++;
                    }
                    this.x.b(i4, this.R0.d, arrayList2);
                }
            }
        } else if (i == ex7.E5) {
            hmb hmbVar = this.x0;
            if (hmbVar instanceof fgb) {
                fgb fgbVar = (fgb) hmbVar;
                if (fgbVar.r && !fgbVar.n) {
                    xfb S1 = mk7.w1(this.h).S1();
                    if (fgbVar.f) {
                        arrayList = S1.h;
                    } else {
                        arrayList = S1.g;
                    }
                    ArrayList<Long> dialogIds = this.r0.getDialogIds();
                    boolean z = false;
                    for (int i5 = 0; i5 < arrayList.size(); i5++) {
                        long n = gj3.n(((flc) arrayList.get(i5)).peer);
                        if ((!fgbVar.h || S1.K(n)) && !dialogIds.contains(Long.valueOf(n))) {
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
            dea deaVar2 = this.x;
            if (deaVar2 != null) {
                ArrayList arrayList3 = deaVar2.h.K;
                while (i3 < arrayList3.size()) {
                    ((dda) arrayList3.get(i3)).b();
                    i3++;
                }
            }
        } else {
            int i6 = ex7.e1;
            if (i != i6 && i != ex7.f1) {
                if (i == ex7.F5) {
                    long longValue = ((Long) objArr[0]).longValue();
                    int intValue = ((Integer) objArr[1]).intValue();
                    TL_stories.StoryItem storyItem = this.W0;
                    if (storyItem != null && storyItem.dialogId == longValue && storyItem.id == intValue) {
                        this.V0 = true;
                        return;
                    }
                    return;
                }
                return;
            }
            U();
            if (i == i6) {
                kmb kmbVar = this.D0;
                if (kmbVar != null) {
                    this.w1 = kmbVar.currentPosition;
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
        return so2.f((((1.0f - this.Z) * 0.5f) + 0.5f) * this.Y, i, -16777216);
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
            dea deaVar = this.x;
            if (deaVar != null) {
                deaVar.setKeyboardHeight(i);
            }
        }
    }

    @Override
    public final boolean h() {
        return this.N0;
    }

    @Override
    public final v41 i() {
        return null;
    }

    public final void j() {
        if (this.L == null) {
            this.n0 = false;
            this.p0 = false;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.d0, 0.0f);
            this.L = ofFloat;
            ofFloat.addUpdateListener(new slb(this, (byte) 2));
            this.L.addListener(new ulb(this, (byte) 1));
            this.L.setDuration(250L);
            this.L.setInterpolator(ib.w);
            this.L.start();
        }
    }

    public final void k(boolean z) {
        if (this.y1 == null) {
            if (this.t0 != 0) {
                nm.x1(this.x);
                return;
            }
            float f = 0.0f;
            if (!this.g0 && this.i0 == 0.0f) {
                return;
            }
            this.M0.d();
            if (!z) {
                float f2 = this.i0;
                dea deaVar = this.x;
                float f3 = deaVar.c;
                if (f2 == f3) {
                    float f4 = f3 - 1.0f;
                    this.i0 = f4;
                    deaVar.setOffset(f4);
                }
            }
            float f5 = this.i0;
            if (z) {
                f = this.x.c;
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(f5, f);
            this.y1 = ofFloat;
            ofFloat.addUpdateListener(new slb(this, (byte) 3));
            this.y1.addListener(new uqa(this, z, (byte) 4));
            ValueAnimator valueAnimator = this.y1;
            if (z) {
                valueAnimator.setDuration(350L);
                this.y1.setInterpolator(i63.h);
            } else {
                valueAnimator.setDuration(350L);
                this.y1.setInterpolator(i63.f);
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

    public final void n() {
        if (this.x == null) {
            dea deaVar = new dea(this, this.w.getContext());
            this.x = deaVar;
            this.w.addView(deaVar, 0);
        }
        tg8 currentPeerView = this.r0.getCurrentPeerView();
        if (currentPeerView != null) {
            if (this.R0 != null) {
                ArrayList arrayList = new ArrayList();
                for (int i = 0; i < this.R0.i.size(); i++) {
                    arrayList.add(((dc7) this.R0.i.get(i)).l);
                }
                this.x.b(currentPeerView.getListPosition(), this.R0.d, arrayList);
                return;
            }
            this.x.b(currentPeerView.getSelectedPosition(), currentPeerView.getCurrentPeer(), currentPeerView.getStoryItems());
        }
    }

    public final void o(boolean z) {
        nm.x1(this.s);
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
        ofFloat.addUpdateListener(new slb(this, (byte) 0));
        if (!z) {
            this.S = 0.0f;
            this.R = 0.0f;
            imb imbVar = this.w0;
            ImageReceiver imageReceiver = imbVar.b;
            if (imageReceiver != null) {
                imageReceiver.t0(true, true);
            }
            ImageReceiver imageReceiver2 = imbVar.c;
            if (imageReceiver2 != null) {
                imageReceiver2.t0(true, true);
            }
            imbVar.c = null;
            imbVar.b = null;
        } else {
            C();
        }
        nm.i3(new dg8(this, (byte) 2), 16L);
        if (this.f1) {
            this.f1 = false;
        }
    }

    @Override
    public final void p() {
        tg8 currentPeerView;
        boolean z = false;
        if (this.i0 != 0.0f) {
            dea deaVar = this.x;
            if (deaVar.y > 0) {
                nm.x1(deaVar);
                return;
            }
            wda currentPage = deaVar.getCurrentPage();
            if (currentPage != null) {
                fda fdaVar = currentPage.r;
                nda ndaVar = currentPage.f;
                if (ndaVar != null && ndaVar.a) {
                    ndaVar.a();
                    return;
                } else if (Math.abs(currentPage.c.getTranslationY() - fdaVar.getPaddingTop()) > nm.M(2.0f)) {
                    fdaVar.dispatchTouchEvent(nm.S());
                    fdaVar.E0(0);
                    return;
                }
            }
            k(false);
            return;
        }
        bmb bmbVar = this.r0;
        if (bmbVar != null && (currentPeerView = bmbVar.getCurrentPeerView()) != null) {
            z = currentPeerView.c0();
        }
        if (z) {
            return;
        }
        o(true);
    }

    public final void q() {
        tg8 tg8Var;
        bmb bmbVar = this.r0;
        if (bmbVar != null) {
            ArrayList arrayList = bmbVar.T0;
            for (int i = 0; i < bmbVar.getChildCount(); i++) {
                View childAt = bmbVar.getChildAt(i);
                if ((childAt instanceof pgb) && (tg8Var = ((pgb) childAt).a) != null && !tg8Var.y3) {
                    tg8Var.y3 = true;
                    nf8 nf8Var = tg8Var.F1;
                    if (nf8Var != null) {
                        nf8Var.m1();
                    }
                }
            }
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                tg8 tg8Var2 = (tg8) arrayList.get(i2);
                if (!tg8Var2.y3) {
                    tg8Var2.y3 = true;
                    nf8 nf8Var2 = tg8Var2.F1;
                    if (nf8Var2 != null) {
                        nf8Var2.m1();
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
        tg8 currentPeerView = this.r0.getCurrentPeerView();
        if (currentPeerView != null) {
            sg8 sg8Var = currentPeerView.s1;
            if (!sg8Var.h() && sg8Var.e) {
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
            dialog.setOnDismissListener(new jk8(this, (byte) 11));
            dialog.show();
            U();
            return true;
        } catch (Throwable th) {
            ug4.g(th, true);
            this.y0 = null;
            return false;
        }
    }

    public final void u(Runnable runnable) {
        if (runnable != null) {
            this.B0.add(runnable);
        }
    }

    public final boolean v(zlb zlbVar, float f, float f2, boolean z) {
        nf8 nf8Var;
        nf8 nf8Var2;
        if (zlbVar != null) {
            if (!this.a1) {
                if (this.x == null || this.i0 == 0.0f) {
                    tg8 currentPeerView = this.r0.getCurrentPeerView();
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
                    if (currentPeerView != null && (nf8Var2 = currentPeerView.F1) != null && nf8Var2.getVisibility() == 0) {
                        if (f2 > currentPeerView.F1.getY() + currentPeerView.getY() + this.r0.getY() + this.w.getY()) {
                            return true;
                        }
                    }
                    if ((currentPeerView != null && (nf8Var = currentPeerView.F1) != null && nf8Var.c1()) || this.x1 != null) {
                        return true;
                    }
                    return nm.Z(zlbVar, f, f2, currentPeerView);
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

    public final tg8 x() {
        bmb bmbVar = this.r0;
        if (bmbVar == null) {
            return null;
        }
        return bmbVar.getCurrentPeerView();
    }

    public final void z() {
        if (this.q0) {
            nm.x1(this.s);
            this.K0 = true;
            this.N0 = false;
            this.Y = 0.0f;
            this.Z = 0.0f;
            U();
            this.S = 0.0f;
            this.R = 0.0f;
            imb imbVar = this.w0;
            ImageReceiver imageReceiver = imbVar.b;
            if (imageReceiver != null) {
                imageReceiver.t0(true, true);
            }
            ImageReceiver imageReceiver2 = imbVar.c;
            if (imageReceiver2 != null) {
                imageReceiver2.t0(true, true);
            }
            imbVar.c = null;
            imbVar.b = null;
            amb ambVar = this.w;
            if (ambVar != null) {
                ambVar.a(true);
            }
            this.M0.e();
            d50 d50Var = this.J0;
            if (d50Var != null) {
                d50Var.m();
            }
            M();
            if (this.b) {
                nm.F2(this.s);
            } else {
                this.n.removeView(this.s);
            }
            this.s = null;
            q();
            this.q0 = false;
            this.d = false;
            l();
            dg8 dg8Var = this.r1;
            if (dg8Var != null) {
                dg8Var.run();
                this.r1 = null;
            }
        }
    }

    @Override
    public final void b(boolean z) {
    }

    @Override
    public final void m(Runnable runnable) {
    }
}
