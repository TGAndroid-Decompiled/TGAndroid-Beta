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
public final class nvb implements r28, vi0 {
    public static boolean A1;
    public static TL_stories.StoryItem C1;
    public static boolean D1;
    public static boolean G1;
    public boolean A0;
    public final ArrayList B0;
    public iz C0;
    public mvb D0;
    public cn6 E0;
    public fvb F0;
    public SurfaceView G0;
    public dn6 H0;
    public boolean I;
    public Uri I0;
    public ValueAnimator J;
    public u50 J0;
    public ValueAnimator K;
    public boolean K0;
    public ValueAnimator L;
    public boolean L0;
    public long M;
    public final rp M0;
    public int N;
    public boolean N0;
    public float O;
    public boolean O0;
    public float P;
    public final ArrayList P0;
    public zob Q;
    public boolean Q0;
    public float R;
    public nob R0;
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
    public final tl8 e1;
    public final e f;
    public float f0;
    public boolean f1;
    public boolean g0;
    public qpb g1;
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
    public tsb q1;
    public WindowManager.LayoutParams r;
    public dvb r0;
    public tl8 r1;
    public bvb s;
    public boolean s1;
    public int t0;
    public float t1;
    public boolean u0;
    public boolean u1;
    public float v0;
    public boolean v1;
    public cvb w;
    public final kvb w0;
    public long w1;
    public tla x;
    public jvb x0;
    public ev9 x1;
    public boolean y;
    public Dialog y0;
    public ValueAnimator y1;
    public vi0 z0;
    public boolean z1;
    public static final ArrayList B1 = new ArrayList();
    public static float E1 = 1.0f;
    public static boolean F1 = true;
    public static final LongSparseArray H1 = new LongSparseArray();
    public boolean a = xwa.W;
    public boolean b = true;
    public boolean c = false;
    public boolean d = false;
    public boolean e = true;
    public final ab3 H = new ab3();
    public final RectF X = new RectF();
    public final float[] s0 = new float[2];

    public nvb(e eVar) {
        ?? obj = new Object();
        obj.k = 1.0f;
        this.w0 = obj;
        this.B0 = new ArrayList();
        this.K0 = true;
        this.M0 = new rp((int[]) null);
        this.P0 = new ArrayList();
        this.c1 = false;
        this.e1 = new tl8(this, (byte) 4);
        this.h1 = new LongSparseIntArray();
        new Paint(1);
        this.f = eVar;
    }

    public static boolean B(qh7 qh7Var) {
        if (C1 != null) {
            if ((qh7Var.D == 23 || qh7Var.l5()) && !D1 && C1.messageId == qh7Var.i1() && C1.messageType != 3) {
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nvb.C():void");
    }

    public final void D(boolean z) {
        int i;
        Activity X = cn.X(this.f.getContext());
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

    public final void E(int i, Context context, TL_stories.StoryItem storyItem, cpb cpbVar) {
        if (storyItem != null) {
            this.h = i;
            if (storyItem.dialogId <= 0 || cq7.w1(i).b2(Long.valueOf(storyItem.dialogId)) != null) {
                if (storyItem.dialogId < 0 && cq7.w1(this.h).O0(Long.valueOf(-storyItem.dialogId)) == null) {
                    return;
                }
                ArrayList arrayList = new ArrayList();
                arrayList.add(Long.valueOf(storyItem.dialogId));
                F(i, context, storyItem, arrayList, 0, null, null, cpbVar, false);
            }
        }
    }

    public final void F(int i, Context context, TL_stories.StoryItem storyItem, ArrayList arrayList, int i2, nob nobVar, TL_stories.PeerStories peerStories, jvb jvbVar, boolean z) {
        boolean z2;
        boolean z3;
        int i3;
        boolean z4;
        boolean z5;
        OnBackInvokedDispatcher findOnBackInvokedDispatcher;
        boolean G12 = cn.G1(context);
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
        mvb mvbVar = this.D0;
        if (mvbVar != null) {
            mvbVar.setSpeed(1.0f);
        }
        boolean z6 = false;
        if (!cn.S1() && !this.u1) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.b = z2;
        if (xwa.W && z2) {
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
        if (storyItem != null && nobVar == null && peerStories == null) {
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
        this.R0 = nobVar;
        this.T0 = peerStories;
        this.x0 = jvbVar;
        this.U0 = z;
        this.h = i;
        this.a0 = 0.0f;
        this.b0 = 0.0f;
        dvb dvbVar = this.r0;
        if (dvbVar != null) {
            dvbVar.setHorizontalProgressToDismiss(0.0f);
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
        cn.r(this.e1);
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        this.r = layoutParams;
        layoutParams.height = -1;
        layoutParams.format = -3;
        layoutParams.width = -1;
        layoutParams.gravity = 51;
        layoutParams.type = 99;
        layoutParams.softInputMode = 16;
        cn.m(layoutParams);
        this.r.flags = -2147417728;
        this.K0 = false;
        this.f1 = false;
        e R = LaunchActivity.R();
        if (this.s == null) {
            this.m0 = new GestureDetector(new xub(this));
            this.s = new bvb(this, context, R);
        }
        if (this.w == null) {
            this.w = new cvb(this, context);
            dvb dvbVar2 = new dvb(this, this.h, context, this, this.H);
            this.r0 = dvbVar2;
            dvbVar2.setDelegate(new evb(this, nobVar, arrayList, context));
            this.w.addView(this.r0, eff.e(-1, -1, 1));
            this.C0 = new iz(context);
            if (this.a) {
                SurfaceView surfaceView = new SurfaceView(context);
                this.G0 = surfaceView;
                surfaceView.setZOrderMediaOverlay(false);
                this.G0.setZOrderOnTop(false);
                this.C0.addView(this.G0);
            } else {
                fvb fvbVar = new fvb(this, context);
                this.F0 = fvbVar;
                this.C0.addView(fvbVar);
            }
            dn6 dn6Var = new dn6(context, this.h);
            this.H0 = dn6Var;
            dn6Var.setVisibility(8);
            this.C0.addView(this.H0);
            ?? view = new View(context);
            Paint paint = new Paint(1);
            view.a = paint;
            view.c = new l2b((Object) view, (byte) 6);
            view.d = new io((View) view);
            view.e = new io((View) view);
            paint.setColor(-1);
            this.g1 = view;
            this.w.addView((View) view, eff.d(-1, -1.0f, 0, 4.0f, 0.0f, 4.0f, 0.0f));
        }
        dn6 dn6Var2 = this.H0;
        if (dn6Var2 != null) {
            dn6Var2.setAccount(this.h);
        }
        cn.F2(this.C0);
        this.s.addView(this.C0);
        SurfaceView surfaceView2 = this.G0;
        if (surfaceView2 != null) {
            surfaceView2.setVisibility(4);
        }
        cn.F2(this.w);
        this.s.addView(this.w);
        this.s.setClipChildren(false);
        if (this.Q0) {
            W();
        }
        dvb dvbVar3 = this.r0;
        if (nobVar != null) {
            dvbVar3.D(this.h, nobVar.d, nobVar.h());
        } else {
            int i4 = this.h;
            dvbVar3.E0 = arrayList;
            dvbVar3.C0 = i4;
            dvbVar3.setAdapter(null);
            dvbVar3.setAdapter(dvbVar3.D0);
            dvbVar3.setCurrentItem(i2);
            dvbVar3.G0 = true;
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
        cvb cvbVar = this.w;
        cka ckaVar = new cka(this, (byte) 27);
        WeakHashMap weakHashMap = b3d.a;
        t2d.i(cvbVar, ckaVar);
        boolean z7 = this.b;
        bvb bvbVar = this.s;
        if (z7) {
            cn.F2(bvbVar);
            this.s.setTag(2131296649, new Object());
            R.getLayoutContainer().addView(this.s);
            if (!this.c) {
                cn.Z2(R.getParentActivity(), R.getClassGuid());
            }
        } else {
            bvbVar.setFocusable(false);
            this.w.setFocusable(false);
            this.w.setSystemUiVisibility(1792);
            cn.w3(this.n, this.s, this.r);
            this.n.addView(this.s, this.r);
            if (Build.VERSION.SDK_INT >= 33 && (findOnBackInvokedDispatcher = this.s.findOnBackInvokedDispatcher()) != null) {
                findOnBackInvokedDispatcher.registerOnBackInvokedCallback(0, new vq(this, (byte) 4));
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
            cn.x1(R.getFragmentView());
        }
    }

    public final void G(Context context, int i, nob nobVar, cpb cpbVar) {
        this.h = yuc.w0;
        ArrayList arrayList = new ArrayList();
        arrayList.add(Long.valueOf(nobVar.d));
        this.S0 = i;
        K(context, null, arrayList, 0, nobVar, null, cpbVar, false);
    }

    public final void H(Context context, long j, jvb jvbVar) {
        ArrayList<TL_stories.StoryItem> arrayList;
        this.h = yuc.w0;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(Long.valueOf(j));
        uob S1 = cq7.w1(this.h).S1();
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
                if (lpb.w(i, arrayList.get(i2))) {
                    x.stories.remove(i2);
                    i2--;
                }
                i2++;
            }
            if (arrayList.isEmpty() && !S1.K(j)) {
                S1.g.remove(x);
                S1.h.remove(x);
                v28.f(i).k(v28.E5, new Object[0]);
            }
        }
        K(context, null, arrayList2, 0, null, null, jvbVar, false);
    }

    public final void I(Context context, TL_stories.PeerStories peerStories, dv8 dv8Var) {
        ArrayList<TL_stories.StoryItem> arrayList;
        if (peerStories != null && (arrayList = peerStories.stories) != null && !arrayList.isEmpty()) {
            this.h = yuc.w0;
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(Long.valueOf(im3.n(peerStories.peer)));
            K(context, peerStories.stories.get(0), arrayList2, 0, null, peerStories, dv8Var, false);
            return;
        }
        this.B0.clear();
    }

    public final void J(Context context, TL_stories.StoryItem storyItem, cpb cpbVar) {
        E(yuc.w0, context, storyItem, cpbVar);
    }

    public final void K(Context context, TL_stories.StoryItem storyItem, ArrayList arrayList, int i, nob nobVar, TL_stories.PeerStories peerStories, jvb jvbVar, boolean z) {
        F(yuc.w0, context, storyItem, arrayList, i, nobVar, peerStories, jvbVar, z);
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
        mvb mvbVar = this.D0;
        if (mvbVar != null) {
            mvbVar.release(null);
            this.D0 = null;
        }
        dn6 dn6Var = this.H0;
        if (dn6Var != null) {
            dn6Var.e(0L, null);
        }
        cn6 cn6Var = this.E0;
        if (cn6Var != null && !gn6.b(cn6Var)) {
            cn6 cn6Var2 = this.E0;
            if (cn6Var2.n) {
                cn6Var2.d();
            } else {
                cn6Var2.h();
            }
        }
        this.E0 = null;
        gn6 gn6Var = gn6.H;
        if (gn6Var != null && gn6Var.c == this) {
            gn6Var.c = null;
            en6 en6Var = gn6Var.w;
            LaunchActivity launchActivity = gn6Var.x;
            if (launchActivity != null) {
                if (launchActivity != null) {
                    launchActivity.d1.remove(en6Var);
                }
                gn6Var.x = null;
            }
            lu8 lu8Var = gn6Var.a;
            if (lu8Var != null && lu8Var.f()) {
                lu8 lu8Var2 = gn6Var.a;
                if (lu8Var2.c == 0) {
                    gn6Var.a = null;
                    gn6Var.d(null);
                    lu8Var2.h();
                }
            }
        }
        int i = 0;
        while (true) {
            arrayList = this.P0;
            if (i >= arrayList.size()) {
                break;
            }
            ((mvb) arrayList.get(i)).release(null);
            i++;
        }
        arrayList.clear();
        jv6 jv6Var = cq7.w1(this.h).S1().m;
        for (int i2 = 0; i2 < jv6Var.m(); i2++) {
            ((a5d) jv6Var.n(i2)).b(false);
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
            l2b l2bVar = this.g1.c;
            cn.r(l2bVar);
            l2bVar.run();
        }
        U();
    }

    public final void P(boolean z) {
        jm8 currentPeerView;
        jm8 currentPeerView2;
        im8 im8Var;
        mvb mvbVar;
        u50 u50Var;
        if (this.d1 != z) {
            this.d1 = z;
            if (z && !this.i1 && (currentPeerView2 = this.r0.getCurrentPeerView()) != null && (im8Var = currentPeerView2.s1) != null && !im8Var.f && im8Var.b == null) {
                if (!this.o0 && !this.n0 && (u50Var = this.J0) != null && ((mvb) u50Var.c) != null) {
                    currentPeerView2.G0.invalidate();
                    sz0.IMPACT_LIGHT.a();
                }
                u50 u50Var2 = this.J0;
                if (u50Var2 != null && (mvbVar = (mvb) u50Var2.c) != null && !this.o0) {
                    mvbVar.setSeeking(true);
                }
                this.o0 = true;
            }
            U();
            dvb dvbVar = this.r0;
            if (dvbVar != null && (currentPeerView = dvbVar.getCurrentPeerView()) != null) {
                currentPeerView.setLongpressed(this.d1);
            }
        }
    }

    public final void Q(boolean z) {
        LaunchActivity launchActivity = LaunchActivity.N1;
        if (this.b && launchActivity != null) {
            if (z) {
                this.A0 = cn.Q0(launchActivity.getWindow());
            }
            if (this.A0) {
                cn.l3(launchActivity, !z);
            }
        }
    }

    public final void R() {
        ac acVar;
        r04 editField;
        jm8 currentPeerView = this.r0.getCurrentPeerView();
        if (currentPeerView != null && currentPeerView.F1 != null && (((acVar = currentPeerView.F2) == null || acVar.getVisibility() != 0) && (editField = currentPeerView.F1.getEditField()) != null)) {
            editField.requestFocus();
            cn.I3(editField);
            cn.h3(new tl8(this, (byte) 6), 200L);
            return;
        }
        i();
    }

    public final void S() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nvb.S():void");
    }

    public final void T() {
        boolean z = G1;
        G1 = !z;
        mvb mvbVar = this.D0;
        int i = 0;
        if (mvbVar != null) {
            mvbVar.setAudioEnabled(z, false);
        }
        while (true) {
            ArrayList arrayList = this.P0;
            if (i >= arrayList.size()) {
                break;
            }
            ((mvb) arrayList.get(i)).setAudioEnabled(!G1, true);
            i++;
        }
        jm8 currentPeerView = this.r0.getCurrentPeerView();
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
        mvb mvbVar = this.D0;
        if (mvbVar != null) {
            if (A) {
                mvbVar.pause();
            } else {
                mvbVar.play(E1);
            }
        }
        this.r0.H0 = (this.y || this.K0 || this.L0 || this.d1 || this.i1 || this.i0 != 0.0f || this.m1) ? false : false;
    }

    public final void V() {
        float l = Utilities.l(Math.abs(Math.max(this.b0, this.a0) / cn.M(80.0f)));
        if (this.Z != l) {
            this.Z = l;
            l();
            jm8 currentPeerView = this.r0.getCurrentPeerView();
            if (currentPeerView != null && currentPeerView.b2) {
                currentPeerView.invalidate();
            }
            cn6 cn6Var = this.E0;
            if (cn6Var != null) {
                cn6Var.F((1.0f - this.Z) * this.Y);
            }
        }
        bvb bvbVar = this.s;
        if (bvbVar != null) {
            bvbVar.invalidate();
        }
    }

    public final void W() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nvb.W():void");
    }

    @Override
    public final void a(boolean z) {
        o(true);
    }

    public final void c(boolean z) {
        boolean z2;
        boolean z3 = e41.a;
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
            dn6 dn6Var = this.H0;
            if (dn6Var != null) {
                dn6Var.setSecure(!z2);
            }
            if (this.b) {
                e eVar = this.f;
                if (eVar.getParentActivity() != null) {
                    if (z2) {
                        eVar.getParentActivity().getWindow().clearFlags(8192);
                        cn.j2();
                        return;
                    }
                    eVar.getParentActivity().getWindow().addFlags(8192);
                    cn.j2();
                    return;
                }
                return;
            }
            WindowManager.LayoutParams layoutParams = this.r;
            if (z2) {
                layoutParams.flags &= -8193;
                cn.j2();
            } else {
                layoutParams.flags |= 8192;
                cn.j2();
            }
            try {
                this.n.updateViewLayout(this.s, this.r);
            } catch (Exception e) {
                rk4.g(e, true);
            }
        }
    }

    @Override
    public final View mo25d() {
        return this.s;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        ArrayList arrayList;
        int i3 = 0;
        if (i == v28.G5) {
            if (this.R0 == ((nob) objArr[0])) {
                w();
                dvb dvbVar = this.r0;
                nob nobVar = this.R0;
                dvbVar.D(this.h, nobVar.d, nobVar.h());
                tla tlaVar = this.x;
                if (tlaVar != null) {
                    TL_stories.StoryItem selectedStory = tlaVar.getSelectedStory();
                    ArrayList arrayList2 = new ArrayList();
                    int i4 = 0;
                    while (i3 < this.R0.i.size()) {
                        if (selectedStory != null && selectedStory.id == ((qh7) this.R0.i.get(i3)).l.id) {
                            i4 = i3;
                        }
                        arrayList2.add(((qh7) this.R0.i.get(i3)).l);
                        i3++;
                    }
                    this.x.b(i4, this.R0.d, arrayList2);
                }
            }
        } else if (i == v28.E5) {
            jvb jvbVar = this.x0;
            if (jvbVar instanceof cpb) {
                cpb cpbVar = (cpb) jvbVar;
                if (cpbVar.r && !cpbVar.n) {
                    uob S1 = cq7.w1(this.h).S1();
                    if (cpbVar.f) {
                        arrayList = S1.h;
                    } else {
                        arrayList = S1.g;
                    }
                    ArrayList<Long> dialogIds = this.r0.getDialogIds();
                    boolean z = false;
                    for (int i5 = 0; i5 < arrayList.size(); i5++) {
                        long n = im3.n(((TL_stories.PeerStories) arrayList.get(i5)).peer);
                        if ((!cpbVar.h || S1.K(n)) && !dialogIds.contains(Long.valueOf(n))) {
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
            tla tlaVar2 = this.x;
            if (tlaVar2 != null) {
                ArrayList arrayList3 = tlaVar2.h.K;
                while (i3 < arrayList3.size()) {
                    ((ska) arrayList3.get(i3)).b();
                    i3++;
                }
            }
        } else {
            int i6 = v28.e1;
            if (i != i6 && i != v28.f1) {
                if (i == v28.F5) {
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
                mvb mvbVar = this.D0;
                if (mvbVar != null) {
                    this.w1 = mvbVar.currentPosition;
                    this.D0.release(null);
                    this.D0 = null;
                    return;
                }
                this.w1 = 0L;
            } else if (!this.v1 && w() != null) {
                w().W0(false);
            }
        }
    }

    @Override
    public final void dismiss() {
        o(true);
    }

    @Override
    public final int e(int i) {
        return mr2.f((((1.0f - this.Z) * 0.5f) + 0.5f) * this.Y, i, -16777216);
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
            tla tlaVar = this.x;
            if (tlaVar != null) {
                tlaVar.setKeyboardHeight(i);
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
            ofFloat.addUpdateListener(new vub(this, (byte) 2));
            this.L.addListener(new wub(this, (byte) 1));
            this.L.setDuration(250L);
            this.L.setInterpolator(kb.w);
            this.L.start();
        }
    }

    @Override
    public final b61 j() {
        return null;
    }

    public final void k(boolean z) {
        if (this.y1 == null) {
            if (this.t0 != 0) {
                cn.x1(this.x);
                return;
            }
            float f = 0.0f;
            if (!this.g0 && this.i0 == 0.0f) {
                return;
            }
            this.M0.d();
            if (!z) {
                float f2 = this.i0;
                tla tlaVar = this.x;
                float f3 = tlaVar.c;
                if (f2 == f3) {
                    float f4 = f3 - 1.0f;
                    this.i0 = f4;
                    tlaVar.setOffset(f4);
                }
            }
            float f5 = this.i0;
            if (z) {
                f = this.x.c;
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(f5, f);
            this.y1 = ofFloat;
            ofFloat.addUpdateListener(new vub(this, (byte) 3));
            this.y1.addListener(new kta((byte) 5, this, z));
            ValueAnimator valueAnimator = this.y1;
            if (z) {
                valueAnimator.setDuration(350L);
                this.y1.setInterpolator(k93.h);
            } else {
                valueAnimator.setDuration(350L);
                this.y1.setInterpolator(k93.f);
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
            tla tlaVar = new tla(this, this.w.getContext());
            this.x = tlaVar;
            this.w.addView(tlaVar, 0);
        }
        jm8 currentPeerView = this.r0.getCurrentPeerView();
        if (currentPeerView != null) {
            if (this.R0 != null) {
                ArrayList arrayList = new ArrayList();
                for (int i = 0; i < this.R0.i.size(); i++) {
                    arrayList.add(((qh7) this.R0.i.get(i)).l);
                }
                this.x.b(currentPeerView.getListPosition(), this.R0.d, arrayList);
                return;
            }
            this.x.b(currentPeerView.getSelectedPosition(), currentPeerView.getCurrentPeer(), currentPeerView.getStoryItems());
        }
    }

    public final void o(boolean z) {
        cn.x1(this.s);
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
        ofFloat.addUpdateListener(new vub(this, (byte) 0));
        if (!z) {
            this.S = 0.0f;
            this.R = 0.0f;
            kvb kvbVar = this.w0;
            ImageReceiver imageReceiver = kvbVar.b;
            if (imageReceiver != null) {
                imageReceiver.u0(true, true);
            }
            ImageReceiver imageReceiver2 = kvbVar.c;
            if (imageReceiver2 != null) {
                imageReceiver2.u0(true, true);
            }
            kvbVar.c = null;
            kvbVar.b = null;
        } else {
            C();
        }
        cn.h3(new tl8(this, (byte) 2), 16L);
        if (this.f1) {
            this.f1 = false;
        }
    }

    @Override
    public final void p() {
        jm8 currentPeerView;
        boolean z = false;
        if (this.i0 != 0.0f) {
            tla tlaVar = this.x;
            if (tlaVar.y > 0) {
                cn.x1(tlaVar);
                return;
            }
            mla currentPage = tlaVar.getCurrentPage();
            if (currentPage != null) {
                uka ukaVar = currentPage.r;
                dla dlaVar = currentPage.f;
                if (dlaVar != null && dlaVar.a) {
                    dlaVar.a();
                    return;
                } else if (Math.abs(currentPage.c.getTranslationY() - ukaVar.getPaddingTop()) > cn.M(2.0f)) {
                    ukaVar.dispatchTouchEvent(cn.S());
                    ukaVar.E0(0);
                    return;
                }
            }
            k(false);
            return;
        }
        dvb dvbVar = this.r0;
        if (dvbVar != null && (currentPeerView = dvbVar.getCurrentPeerView()) != null) {
            z = currentPeerView.c0();
        }
        if (z) {
            return;
        }
        o(true);
    }

    public final void q() {
        jm8 jm8Var;
        dvb dvbVar = this.r0;
        if (dvbVar != null) {
            ArrayList arrayList = dvbVar.T0;
            for (int i = 0; i < dvbVar.getChildCount(); i++) {
                View childAt = dvbVar.getChildAt(i);
                if ((childAt instanceof opb) && (jm8Var = ((opb) childAt).a) != null && !jm8Var.y3) {
                    jm8Var.y3 = true;
                    dl8 dl8Var = jm8Var.F1;
                    if (dl8Var != null) {
                        dl8Var.m1();
                    }
                }
            }
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                jm8 jm8Var2 = (jm8) arrayList.get(i2);
                if (!jm8Var2.y3) {
                    jm8Var2.y3 = true;
                    dl8 dl8Var2 = jm8Var2.F1;
                    if (dl8Var2 != null) {
                        dl8Var2.m1();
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
        jm8 currentPeerView = this.r0.getCurrentPeerView();
        if (currentPeerView != null) {
            im8 im8Var = currentPeerView.s1;
            if (!im8Var.h() && im8Var.e) {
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
            dialog.setOnDismissListener(new fq8(this, (byte) 11));
            dialog.show();
            U();
            return true;
        } catch (Throwable th) {
            rk4.g(th, true);
            this.y0 = null;
            return false;
        }
    }

    public final void u(Runnable runnable) {
        if (runnable != null) {
            this.B0.add(runnable);
        }
    }

    public final boolean v(bvb bvbVar, float f, float f2, boolean z) {
        dl8 dl8Var;
        dl8 dl8Var2;
        if (bvbVar != null) {
            if (!this.a1) {
                if (this.x == null || this.i0 == 0.0f) {
                    jm8 currentPeerView = this.r0.getCurrentPeerView();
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
                    if (currentPeerView != null && (dl8Var2 = currentPeerView.F1) != null && dl8Var2.getVisibility() == 0) {
                        if (f2 > currentPeerView.F1.getY() + currentPeerView.getY() + this.r0.getY() + this.w.getY()) {
                            return true;
                        }
                    }
                    if ((currentPeerView != null && (dl8Var = currentPeerView.F1) != null && dl8Var.c1()) || this.x1 != null) {
                        return true;
                    }
                    return cn.Z(bvbVar, f, f2, currentPeerView);
                }
                return true;
            }
            return true;
        }
        return false;
    }

    public final jm8 w() {
        dvb dvbVar = this.r0;
        if (dvbVar == null) {
            return null;
        }
        return dvbVar.getCurrentPeerView();
    }

    @Override
    public final boolean x() {
        if (this.b && this.s != null) {
            return true;
        }
        return false;
    }

    public final void z() {
        if (this.q0) {
            cn.x1(this.s);
            this.K0 = true;
            this.N0 = false;
            this.Y = 0.0f;
            this.Z = 0.0f;
            U();
            this.S = 0.0f;
            this.R = 0.0f;
            kvb kvbVar = this.w0;
            ImageReceiver imageReceiver = kvbVar.b;
            if (imageReceiver != null) {
                imageReceiver.u0(true, true);
            }
            ImageReceiver imageReceiver2 = kvbVar.c;
            if (imageReceiver2 != null) {
                imageReceiver2.u0(true, true);
            }
            kvbVar.c = null;
            kvbVar.b = null;
            cvb cvbVar = this.w;
            if (cvbVar != null) {
                cvbVar.a(true);
            }
            this.M0.e();
            u50 u50Var = this.J0;
            if (u50Var != null) {
                u50Var.m();
            }
            M();
            if (this.b) {
                cn.F2(this.s);
            } else {
                this.n.removeView(this.s);
            }
            this.s = null;
            q();
            this.q0 = false;
            this.d = false;
            l();
            tl8 tl8Var = this.r1;
            if (tl8Var != null) {
                tl8Var.run();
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
