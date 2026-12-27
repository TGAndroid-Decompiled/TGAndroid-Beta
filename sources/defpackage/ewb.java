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
import org.telegram.ui.o;
public final class ewb implements a38, si0 {
    public static boolean A1;
    public static TL_stories.StoryItem C1;
    public static boolean D1;
    public static boolean G1;
    public boolean A0;
    public final ArrayList B0;
    public gz C0;
    public dwb D0;
    public ym6 E0;
    public wvb F0;
    public SurfaceView G0;
    public zm6 H0;
    public boolean I;
    public Uri I0;
    public ValueAnimator J;
    public s50 J0;
    public ValueAnimator K;
    public boolean K0;
    public ValueAnimator L;
    public boolean L0;
    public long M;
    public final pp M0;
    public int N;
    public boolean N0;
    public float O;
    public boolean O0;
    public float P;
    public final ArrayList P0;
    public spb Q;
    public boolean Q0;
    public float R;
    public fpb R0;
    public float S;
    public int S0;
    public float T;
    public TL_stories.PeerStories T0;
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
    public final pm8 e1;
    public final e f;
    public float f0;
    public boolean f1;
    public boolean g0;
    public iqb g1;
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
    public oub q1;
    public WindowManager.LayoutParams r;
    public uvb r0;
    public pm8 r1;
    public svb s;
    public boolean s1;
    public int t0;
    public float t1;
    public boolean u0;
    public boolean u1;
    public float v0;
    public boolean v1;
    public tvb w;
    public final bwb w0;
    public long w1;
    public lma x;
    public awb x0;
    public zv9 x1;
    public boolean y;
    public Dialog y0;
    public ValueAnimator y1;
    public si0 z0;
    public boolean z1;
    public static final ArrayList B1 = new ArrayList();
    public static float E1 = 1.0f;
    public static boolean F1 = true;
    public static final LongSparseArray H1 = new LongSparseArray();
    public boolean a = pxa.W;
    public boolean b = true;
    public boolean c = false;
    public boolean d = false;
    public boolean e = true;
    public final ua3 H = new ua3();
    public final RectF X = new RectF();
    public final float[] s0 = new float[2];

    public ewb(e eVar) {
        ?? obj = new Object();
        obj.k = 1.0f;
        this.w0 = obj;
        this.B0 = new ArrayList();
        this.K0 = true;
        this.M0 = new pp((int[]) null);
        this.P0 = new ArrayList();
        this.c1 = false;
        this.e1 = new pm8(this, (byte) 4);
        this.h1 = new LongSparseIntArray();
        new Paint(1);
        this.f = eVar;
    }

    public static boolean B(vh7 vh7Var) {
        if (C1 != null) {
            if ((vh7Var.D == 23 || vh7Var.l5()) && !D1 && C1.messageId == vh7Var.i1() && C1.messageType != 3) {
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ewb.C():void");
    }

    public final void D(boolean z) {
        int i;
        Activity X = an.X(this.f.getContext());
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

    public final void E(int i, Context context, TL_stories.StoryItem storyItem, vpb vpbVar) {
        if (storyItem != null) {
            this.h = i;
            if (storyItem.dialogId <= 0 || kq7.w1(i).b2(Long.valueOf(storyItem.dialogId)) != null) {
                if (storyItem.dialogId < 0 && kq7.w1(this.h).O0(Long.valueOf(-storyItem.dialogId)) == null) {
                    return;
                }
                ArrayList arrayList = new ArrayList();
                arrayList.add(Long.valueOf(storyItem.dialogId));
                F(i, context, storyItem, arrayList, 0, null, null, vpbVar, false);
            }
        }
    }

    public final void F(int i, Context context, TL_stories.StoryItem storyItem, ArrayList arrayList, int i2, fpb fpbVar, TL_stories.PeerStories peerStories, awb awbVar, boolean z) {
        boolean z2;
        boolean z3;
        int i3;
        boolean z4;
        boolean z5;
        OnBackInvokedDispatcher findOnBackInvokedDispatcher;
        boolean G12 = an.G1(context);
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
        dwb dwbVar = this.D0;
        if (dwbVar != null) {
            dwbVar.setSpeed(1.0f);
        }
        boolean z6 = false;
        if (!an.S1() && !this.u1) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.b = z2;
        if (pxa.W && z2) {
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
        if (storyItem != null && fpbVar == null && peerStories == null) {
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
        this.R0 = fpbVar;
        this.T0 = peerStories;
        this.x0 = awbVar;
        this.U0 = z;
        this.h = i;
        this.a0 = 0.0f;
        this.b0 = 0.0f;
        uvb uvbVar = this.r0;
        if (uvbVar != null) {
            uvbVar.setHorizontalProgressToDismiss(0.0f);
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
        an.r(this.e1);
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        this.r = layoutParams;
        layoutParams.height = -1;
        layoutParams.format = -3;
        layoutParams.width = -1;
        layoutParams.gravity = 51;
        layoutParams.type = 99;
        layoutParams.softInputMode = 16;
        an.m(layoutParams);
        this.r.flags = -2147417728;
        this.K0 = false;
        this.f1 = false;
        e R = LaunchActivity.R();
        if (this.s == null) {
            this.m0 = new GestureDetector(new ovb(this));
            this.s = new svb(this, context, R);
        }
        if (this.w == null) {
            this.w = new tvb(this, context);
            uvb uvbVar2 = new uvb(this, this.h, context, this, this.H);
            this.r0 = uvbVar2;
            uvbVar2.setDelegate(new vvb(this, fpbVar, arrayList, context));
            this.w.addView(this.r0, tzg.e(-1, -1, 1));
            this.C0 = new gz(context);
            if (this.a) {
                SurfaceView surfaceView = new SurfaceView(context);
                this.G0 = surfaceView;
                surfaceView.setZOrderMediaOverlay(false);
                this.G0.setZOrderOnTop(false);
                this.C0.addView(this.G0);
            } else {
                wvb wvbVar = new wvb(this, context);
                this.F0 = wvbVar;
                this.C0.addView(wvbVar);
            }
            zm6 zm6Var = new zm6(context, this.h);
            this.H0 = zm6Var;
            zm6Var.setVisibility(8);
            this.C0.addView(this.H0);
            ?? view = new View(context);
            Paint paint = new Paint(1);
            view.a = paint;
            view.c = new d3b((Object) view, (byte) 6);
            view.d = new go((View) view);
            view.e = new go((View) view);
            paint.setColor(-1);
            this.g1 = view;
            this.w.addView((View) view, tzg.d(-1, -1.0f, 0, 4.0f, 0.0f, 4.0f, 0.0f));
        }
        zm6 zm6Var2 = this.H0;
        if (zm6Var2 != null) {
            zm6Var2.setAccount(this.h);
        }
        an.F2(this.C0);
        this.s.addView(this.C0);
        SurfaceView surfaceView2 = this.G0;
        if (surfaceView2 != null) {
            surfaceView2.setVisibility(4);
        }
        an.F2(this.w);
        this.s.addView(this.w);
        this.s.setClipChildren(false);
        if (this.Q0) {
            W();
        }
        uvb uvbVar3 = this.r0;
        if (fpbVar != null) {
            uvbVar3.D(this.h, fpbVar.d, fpbVar.h());
        } else {
            int i4 = this.h;
            uvbVar3.E0 = arrayList;
            uvbVar3.C0 = i4;
            uvbVar3.setAdapter(null);
            uvbVar3.setAdapter(uvbVar3.D0);
            uvbVar3.setCurrentItem(i2);
            uvbVar3.G0 = true;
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
        tvb tvbVar = this.w;
        qha qhaVar = new qha(this, (byte) 29);
        WeakHashMap weakHashMap = sne.a;
        kne.i(tvbVar, qhaVar);
        boolean z7 = this.b;
        svb svbVar = this.s;
        if (z7) {
            an.F2(svbVar);
            this.s.setTag(2131296649, new Object());
            R.getLayoutContainer().addView(this.s);
            if (!this.c) {
                an.a3(R.getParentActivity(), R.getClassGuid());
            }
        } else {
            svbVar.setFocusable(false);
            this.w.setFocusable(false);
            this.w.setSystemUiVisibility(1792);
            an.x3(this.n, this.s, this.r);
            this.n.addView(this.s, this.r);
            if (Build.VERSION.SDK_INT >= 33 && (findOnBackInvokedDispatcher = this.s.findOnBackInvokedDispatcher()) != null) {
                findOnBackInvokedDispatcher.registerOnBackInvokedCallback(0, new tq(this, (byte) 4));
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
            an.x1(R.getFragmentView());
        }
    }

    public final void G(Context context, int i, fpb fpbVar, vpb vpbVar) {
        this.h = mfe.w0;
        ArrayList arrayList = new ArrayList();
        arrayList.add(Long.valueOf(fpbVar.d));
        this.S0 = i;
        K(context, null, arrayList, 0, fpbVar, null, vpbVar, false);
    }

    public final void H(Context context, long j, awb awbVar) {
        ArrayList<TL_stories.StoryItem> arrayList;
        this.h = mfe.w0;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(Long.valueOf(j));
        npb S1 = kq7.w1(this.h).S1();
        int i = S1.a;
        TL_stories.PeerStories x = S1.x(j);
        if (x != null) {
            int i2 = 0;
            while (true) {
                int size = x.stories.size();
                arrayList = x.stories;
                if (i2 >= size) {
                    break;
                }
                if (dqb.w(i, arrayList.get(i2))) {
                    x.stories.remove(i2);
                    i2--;
                }
                i2++;
            }
            if (arrayList.isEmpty() && !S1.K(j)) {
                S1.g.remove(x);
                S1.h.remove(x);
                e38.f(i).k(e38.E5, new Object[0]);
            }
        }
        K(context, null, arrayList2, 0, null, null, awbVar, false);
    }

    public final void I(Context context, TL_stories.PeerStories peerStories, c89 c89Var) {
        ArrayList<TL_stories.StoryItem> arrayList;
        if (peerStories != null && (arrayList = peerStories.stories) != null && !arrayList.isEmpty()) {
            this.h = mfe.w0;
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(Long.valueOf(dm3.n(peerStories.peer)));
            K(context, peerStories.stories.get(0), arrayList2, 0, null, peerStories, c89Var, false);
            return;
        }
        this.B0.clear();
    }

    public final void J(Context context, TL_stories.StoryItem storyItem, vpb vpbVar) {
        E(mfe.w0, context, storyItem, vpbVar);
    }

    public final void K(Context context, TL_stories.StoryItem storyItem, ArrayList arrayList, int i, fpb fpbVar, TL_stories.PeerStories peerStories, awb awbVar, boolean z) {
        F(mfe.w0, context, storyItem, arrayList, i, fpbVar, peerStories, awbVar, z);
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
        dwb dwbVar = this.D0;
        if (dwbVar != null) {
            dwbVar.release(null);
            this.D0 = null;
        }
        zm6 zm6Var = this.H0;
        if (zm6Var != null) {
            zm6Var.e(0L, null);
        }
        ym6 ym6Var = this.E0;
        if (ym6Var != null && !cn6.a(ym6Var)) {
            ym6 ym6Var2 = this.E0;
            if (ym6Var2.n) {
                ym6Var2.d();
            } else {
                ym6Var2.h();
            }
        }
        this.E0 = null;
        cn6 cn6Var = cn6.H;
        if (cn6Var != null && cn6Var.c == this) {
            cn6Var.c = null;
            an6 an6Var = cn6Var.w;
            LaunchActivity launchActivity = cn6Var.x;
            if (launchActivity != null) {
                if (launchActivity != null) {
                    launchActivity.d1.remove(an6Var);
                }
                cn6Var.x = null;
            }
            hv8 hv8Var = cn6Var.a;
            if (hv8Var != null && hv8Var.f()) {
                hv8 hv8Var2 = cn6Var.a;
                if (hv8Var2.c == 0) {
                    cn6Var.a = null;
                    cn6Var.d(null);
                    hv8Var2.h();
                }
            }
        }
        int i = 0;
        while (true) {
            arrayList = this.P0;
            if (i >= arrayList.size()) {
                break;
            }
            ((dwb) arrayList.get(i)).release(null);
            i++;
        }
        arrayList.clear();
        fv6 fv6Var = kq7.w1(this.h).S1().m;
        for (int i2 = 0; i2 < fv6Var.m(); i2++) {
            ((rpe) fv6Var.n(i2)).b(false);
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
            d3b d3bVar = this.g1.c;
            an.r(d3bVar);
            d3bVar.run();
        }
        U();
    }

    public final void P(boolean z) {
        fn8 currentPeerView;
        fn8 currentPeerView2;
        en8 en8Var;
        dwb dwbVar;
        s50 s50Var;
        if (this.d1 != z) {
            this.d1 = z;
            if (z && !this.i1 && (currentPeerView2 = this.r0.getCurrentPeerView()) != null && (en8Var = currentPeerView2.s1) != null && !en8Var.f && en8Var.b == null) {
                if (!this.o0 && !this.n0 && (s50Var = this.J0) != null && ((dwb) s50Var.c) != null) {
                    currentPeerView2.G0.invalidate();
                    oz0.IMPACT_LIGHT.a();
                }
                s50 s50Var2 = this.J0;
                if (s50Var2 != null && (dwbVar = (dwb) s50Var2.c) != null && !this.o0) {
                    dwbVar.setSeeking(true);
                }
                this.o0 = true;
            }
            U();
            uvb uvbVar = this.r0;
            if (uvbVar != null && (currentPeerView = uvbVar.getCurrentPeerView()) != null) {
                currentPeerView.setLongpressed(this.d1);
            }
        }
    }

    public final void Q(boolean z) {
        LaunchActivity launchActivity = LaunchActivity.N1;
        if (this.b && launchActivity != null) {
            if (z) {
                this.A0 = an.Q0(launchActivity.getWindow());
            }
            if (this.A0) {
                an.m3(launchActivity, !z);
            }
        }
    }

    public final void R() {
        ac acVar;
        o04 editField;
        fn8 currentPeerView = this.r0.getCurrentPeerView();
        if (currentPeerView != null && currentPeerView.F1 != null && (((acVar = currentPeerView.F2) == null || acVar.getVisibility() != 0) && (editField = currentPeerView.F1.getEditField()) != null)) {
            editField.requestFocus();
            an.J3(editField);
            an.i3(new pm8(this, (byte) 6), 200L);
            return;
        }
        i();
    }

    public final void S() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ewb.S():void");
    }

    public final void T() {
        boolean z = G1;
        G1 = !z;
        dwb dwbVar = this.D0;
        int i = 0;
        if (dwbVar != null) {
            dwbVar.setAudioEnabled(z, false);
        }
        while (true) {
            ArrayList arrayList = this.P0;
            if (i >= arrayList.size()) {
                break;
            }
            ((dwb) arrayList.get(i)).setAudioEnabled(!G1, true);
            i++;
        }
        fn8 currentPeerView = this.r0.getCurrentPeerView();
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
        if (o.u().Z) {
            A = true;
        }
        this.r0.setPaused(A);
        dwb dwbVar = this.D0;
        if (dwbVar != null) {
            if (A) {
                dwbVar.pause();
            } else {
                dwbVar.play(E1);
            }
        }
        this.r0.H0 = (this.y || this.K0 || this.L0 || this.d1 || this.i1 || this.i0 != 0.0f || this.m1) ? false : false;
    }

    public final void V() {
        float l = Utilities.l(Math.abs(Math.max(this.b0, this.a0) / an.M(80.0f)));
        if (this.Z != l) {
            this.Z = l;
            l();
            fn8 currentPeerView = this.r0.getCurrentPeerView();
            if (currentPeerView != null && currentPeerView.b2) {
                currentPeerView.invalidate();
            }
            ym6 ym6Var = this.E0;
            if (ym6Var != null) {
                ym6Var.F((1.0f - this.Z) * this.Y);
            }
        }
        svb svbVar = this.s;
        if (svbVar != null) {
            svbVar.invalidate();
        }
    }

    public final void W() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ewb.W():void");
    }

    @Override
    public final void a(boolean z) {
        o(true);
    }

    public final void c(boolean z) {
        boolean z2;
        boolean z3 = a41.a;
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
            zm6 zm6Var = this.H0;
            if (zm6Var != null) {
                zm6Var.setSecure(!z2);
            }
            if (this.b) {
                e eVar = this.f;
                if (eVar.getParentActivity() != null) {
                    if (z2) {
                        eVar.getParentActivity().getWindow().clearFlags(8192);
                        an.j2();
                        return;
                    }
                    eVar.getParentActivity().getWindow().addFlags(8192);
                    an.j2();
                    return;
                }
                return;
            }
            WindowManager.LayoutParams layoutParams = this.r;
            if (z2) {
                layoutParams.flags &= -8193;
                an.j2();
            } else {
                layoutParams.flags |= 8192;
                an.j2();
            }
            try {
                this.n.updateViewLayout(this.s, this.r);
            } catch (Exception e) {
                mk4.g(e, true);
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
        if (i == e38.G5) {
            if (this.R0 == ((fpb) objArr[0])) {
                x();
                uvb uvbVar = this.r0;
                fpb fpbVar = this.R0;
                uvbVar.D(this.h, fpbVar.d, fpbVar.h());
                lma lmaVar = this.x;
                if (lmaVar != null) {
                    TL_stories.StoryItem selectedStory = lmaVar.getSelectedStory();
                    ArrayList arrayList2 = new ArrayList();
                    int i4 = 0;
                    while (i3 < this.R0.i.size()) {
                        if (selectedStory != null && selectedStory.id == ((vh7) this.R0.i.get(i3)).l.id) {
                            i4 = i3;
                        }
                        arrayList2.add(((vh7) this.R0.i.get(i3)).l);
                        i3++;
                    }
                    this.x.b(i4, this.R0.d, arrayList2);
                }
            }
        } else if (i == e38.E5) {
            awb awbVar = this.x0;
            if (awbVar instanceof vpb) {
                vpb vpbVar = (vpb) awbVar;
                if (vpbVar.r && !vpbVar.n) {
                    npb S1 = kq7.w1(this.h).S1();
                    if (vpbVar.f) {
                        arrayList = S1.h;
                    } else {
                        arrayList = S1.g;
                    }
                    ArrayList<Long> dialogIds = this.r0.getDialogIds();
                    boolean z = false;
                    for (int i5 = 0; i5 < arrayList.size(); i5++) {
                        long n = dm3.n(((TL_stories.PeerStories) arrayList.get(i5)).peer);
                        if ((!vpbVar.h || S1.K(n)) && !dialogIds.contains(Long.valueOf(n))) {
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
            lma lmaVar2 = this.x;
            if (lmaVar2 != null) {
                ArrayList arrayList3 = lmaVar2.h.K;
                while (i3 < arrayList3.size()) {
                    ((lla) arrayList3.get(i3)).b();
                    i3++;
                }
            }
        } else {
            int i6 = e38.e1;
            if (i != i6 && i != e38.f1) {
                if (i == e38.F5) {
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
                dwb dwbVar = this.D0;
                if (dwbVar != null) {
                    this.w1 = dwbVar.currentPosition;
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
        return gr2.f((((1.0f - this.Z) * 0.5f) + 0.5f) * this.Y, i, -16777216);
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
            lma lmaVar = this.x;
            if (lmaVar != null) {
                lmaVar.setKeyboardHeight(i);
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
            ofFloat.addUpdateListener(new mvb(this, (byte) 2));
            this.L.addListener(new nvb(this, (byte) 1));
            this.L.setDuration(250L);
            this.L.setInterpolator(kb.w);
            this.L.start();
        }
    }

    @Override
    public final x51 j() {
        return null;
    }

    public final void k(boolean z) {
        if (this.y1 == null) {
            if (this.t0 != 0) {
                an.x1(this.x);
                return;
            }
            float f = 0.0f;
            if (!this.g0 && this.i0 == 0.0f) {
                return;
            }
            this.M0.d();
            if (!z) {
                float f2 = this.i0;
                lma lmaVar = this.x;
                float f3 = lmaVar.c;
                if (f2 == f3) {
                    float f4 = f3 - 1.0f;
                    this.i0 = f4;
                    lmaVar.setOffset(f4);
                }
            }
            float f5 = this.i0;
            if (z) {
                f = this.x.c;
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(f5, f);
            this.y1 = ofFloat;
            ofFloat.addUpdateListener(new mvb(this, (byte) 3));
            this.y1.addListener(new sza((byte) 4, this, z));
            ValueAnimator valueAnimator = this.y1;
            if (z) {
                valueAnimator.setDuration(350L);
                this.y1.setInterpolator(d93.h);
            } else {
                valueAnimator.setDuration(350L);
                this.y1.setInterpolator(d93.f);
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
            lma lmaVar = new lma(this, this.w.getContext());
            this.x = lmaVar;
            this.w.addView(lmaVar, 0);
        }
        fn8 currentPeerView = this.r0.getCurrentPeerView();
        if (currentPeerView != null) {
            if (this.R0 != null) {
                ArrayList arrayList = new ArrayList();
                for (int i = 0; i < this.R0.i.size(); i++) {
                    arrayList.add(((vh7) this.R0.i.get(i)).l);
                }
                this.x.b(currentPeerView.getListPosition(), this.R0.d, arrayList);
                return;
            }
            this.x.b(currentPeerView.getSelectedPosition(), currentPeerView.getCurrentPeer(), currentPeerView.getStoryItems());
        }
    }

    public final void o(boolean z) {
        an.x1(this.s);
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
        ofFloat.addUpdateListener(new mvb(this, (byte) 0));
        if (!z) {
            this.S = 0.0f;
            this.R = 0.0f;
            bwb bwbVar = this.w0;
            ImageReceiver imageReceiver = bwbVar.b;
            if (imageReceiver != null) {
                imageReceiver.u0(true, true);
            }
            ImageReceiver imageReceiver2 = bwbVar.c;
            if (imageReceiver2 != null) {
                imageReceiver2.u0(true, true);
            }
            bwbVar.c = null;
            bwbVar.b = null;
        } else {
            C();
        }
        an.i3(new pm8(this, (byte) 2), 16L);
        if (this.f1) {
            this.f1 = false;
        }
    }

    @Override
    public final void p() {
        fn8 currentPeerView;
        boolean z = false;
        if (this.i0 != 0.0f) {
            lma lmaVar = this.x;
            if (lmaVar.y > 0) {
                an.x1(lmaVar);
                return;
            }
            ema currentPage = lmaVar.getCurrentPage();
            if (currentPage != null) {
                nla nlaVar = currentPage.r;
                vla vlaVar = currentPage.f;
                if (vlaVar != null && vlaVar.a) {
                    vlaVar.a();
                    return;
                } else if (Math.abs(currentPage.c.getTranslationY() - nlaVar.getPaddingTop()) > an.M(2.0f)) {
                    nlaVar.dispatchTouchEvent(an.S());
                    nlaVar.E0(0);
                    return;
                }
            }
            k(false);
            return;
        }
        uvb uvbVar = this.r0;
        if (uvbVar != null && (currentPeerView = uvbVar.getCurrentPeerView()) != null) {
            z = currentPeerView.c0();
        }
        if (z) {
            return;
        }
        o(true);
    }

    public final void q() {
        fn8 fn8Var;
        uvb uvbVar = this.r0;
        if (uvbVar != null) {
            ArrayList arrayList = uvbVar.T0;
            for (int i = 0; i < uvbVar.getChildCount(); i++) {
                View childAt = uvbVar.getChildAt(i);
                if ((childAt instanceof gqb) && (fn8Var = ((gqb) childAt).a) != null && !fn8Var.y3) {
                    fn8Var.y3 = true;
                    yl8 yl8Var = fn8Var.F1;
                    if (yl8Var != null) {
                        yl8Var.m1();
                    }
                }
            }
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                fn8 fn8Var2 = (fn8) arrayList.get(i2);
                if (!fn8Var2.y3) {
                    fn8Var2.y3 = true;
                    yl8 yl8Var2 = fn8Var2.F1;
                    if (yl8Var2 != null) {
                        yl8Var2.m1();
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
        fn8 currentPeerView = this.r0.getCurrentPeerView();
        if (currentPeerView != null) {
            en8 en8Var = currentPeerView.s1;
            if (!en8Var.h() && en8Var.e) {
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
            dialog.setOnDismissListener(new ar8(this, (byte) 11));
            dialog.show();
            U();
            return true;
        } catch (Throwable th) {
            mk4.g(th, true);
            this.y0 = null;
            return false;
        }
    }

    public final void u(Runnable runnable) {
        if (runnable != null) {
            this.B0.add(runnable);
        }
    }

    public final boolean v(svb svbVar, float f, float f2, boolean z) {
        yl8 yl8Var;
        yl8 yl8Var2;
        if (svbVar != null) {
            if (!this.a1) {
                if (this.x == null || this.i0 == 0.0f) {
                    fn8 currentPeerView = this.r0.getCurrentPeerView();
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
                    if (currentPeerView != null && (yl8Var2 = currentPeerView.F1) != null && yl8Var2.getVisibility() == 0) {
                        if (f2 > currentPeerView.F1.getY() + currentPeerView.getY() + this.r0.getY() + this.w.getY()) {
                            return true;
                        }
                    }
                    if ((currentPeerView != null && (yl8Var = currentPeerView.F1) != null && yl8Var.c1()) || this.x1 != null) {
                        return true;
                    }
                    return an.Z(svbVar, f, f2, currentPeerView);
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

    public final fn8 x() {
        uvb uvbVar = this.r0;
        if (uvbVar == null) {
            return null;
        }
        return uvbVar.getCurrentPeerView();
    }

    public final void z() {
        if (this.q0) {
            an.x1(this.s);
            this.K0 = true;
            this.N0 = false;
            this.Y = 0.0f;
            this.Z = 0.0f;
            U();
            this.S = 0.0f;
            this.R = 0.0f;
            bwb bwbVar = this.w0;
            ImageReceiver imageReceiver = bwbVar.b;
            if (imageReceiver != null) {
                imageReceiver.u0(true, true);
            }
            ImageReceiver imageReceiver2 = bwbVar.c;
            if (imageReceiver2 != null) {
                imageReceiver2.u0(true, true);
            }
            bwbVar.c = null;
            bwbVar.b = null;
            tvb tvbVar = this.w;
            if (tvbVar != null) {
                tvbVar.a(true);
            }
            this.M0.e();
            s50 s50Var = this.J0;
            if (s50Var != null) {
                s50Var.m();
            }
            M();
            if (this.b) {
                an.F2(this.s);
            } else {
                this.n.removeView(this.s);
            }
            this.s = null;
            q();
            this.q0 = false;
            this.d = false;
            l();
            pm8 pm8Var = this.r1;
            if (pm8Var != null) {
                pm8Var.run();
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
