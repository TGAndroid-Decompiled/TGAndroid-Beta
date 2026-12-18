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
public final class kub implements r18, uh0 {
    public static boolean A1;
    public static TL_stories.StoryItem C1;
    public static boolean D1;
    public static boolean G1;
    public boolean A0;
    public final ArrayList B0;
    public iy C0;
    public jub D0;
    public wl6 E0;
    public cub F0;
    public SurfaceView G0;
    public xl6 H0;
    public boolean I;
    public Uri I0;
    public ValueAnimator J;
    public u40 J0;
    public ValueAnimator K;
    public boolean K0;
    public ValueAnimator L;
    public boolean L0;
    public long M;
    public final ro M0;
    public int N;
    public boolean N0;
    public float O;
    public boolean O0;
    public float P;
    public final ArrayList P0;
    public aob Q;
    public boolean Q0;
    public float R;
    public onb R0;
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
    public final hl8 e1;
    public final e f;
    public float f0;
    public boolean f1;
    public boolean g0;
    public rob g1;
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
    public stb q1;
    public WindowManager.LayoutParams r;
    public aub r0;
    public hl8 r1;
    public ytb s;
    public boolean s1;
    public int t0;
    public float t1;
    public boolean u0;
    public boolean u1;
    public float v0;
    public boolean v1;
    public ztb w;
    public final hub w0;
    public long w1;
    public bla x;
    public gub x0;
    public nu9 x1;
    public boolean y;
    public Dialog y0;
    public ValueAnimator y1;
    public uh0 z0;
    public boolean z1;
    public static final ArrayList B1 = new ArrayList();
    public static float E1 = 1.0f;
    public static boolean F1 = true;
    public static final LongSparseArray H1 = new LongSparseArray();
    public boolean a = hwa.X;
    public boolean b = true;
    public boolean c = false;
    public boolean d = false;
    public boolean e = true;
    public final y93 H = new y93();
    public final RectF X = new RectF();
    public final float[] s0 = new float[2];

    public kub(e eVar) {
        ?? obj = new Object();
        obj.k = 1.0f;
        this.w0 = obj;
        this.B0 = new ArrayList();
        this.K0 = true;
        this.M0 = new ro((int[]) null);
        this.P0 = new ArrayList();
        this.c1 = false;
        this.e1 = new hl8(this, (byte) 4);
        this.h1 = new LongSparseIntArray();
        new Paint(1);
        this.f = eVar;
    }

    public static boolean B(ug7 ug7Var) {
        if (C1 != null) {
            if ((ug7Var.D == 23 || ug7Var.e5()) && !D1 && C1.messageId == ug7Var.f1() && C1.messageType != 3) {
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kub.C():void");
    }

    public final void D(boolean z) {
        int i;
        Activity X = cm.X(this.f.getContext());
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

    public final void E(int i, Context context, TL_stories.StoryItem storyItem, dob dobVar) {
        if (storyItem != null) {
            this.h = i;
            if (storyItem.dialogId <= 0 || ep7.s1(i).X1(Long.valueOf(storyItem.dialogId)) != null) {
                if (storyItem.dialogId < 0 && ep7.s1(this.h).M0(Long.valueOf(-storyItem.dialogId)) == null) {
                    return;
                }
                ArrayList arrayList = new ArrayList();
                arrayList.add(Long.valueOf(storyItem.dialogId));
                F(i, context, storyItem, arrayList, 0, null, null, dobVar, false);
            }
        }
    }

    public final void F(int i, Context context, TL_stories.StoryItem storyItem, ArrayList arrayList, int i2, onb onbVar, TL_stories.PeerStories peerStories, gub gubVar, boolean z) {
        boolean z2;
        boolean z3;
        int i3;
        boolean z4;
        boolean z5;
        OnBackInvokedDispatcher findOnBackInvokedDispatcher;
        boolean F12 = cm.F1(context);
        ArrayList arrayList2 = this.B0;
        if (!F12) {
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
        jub jubVar = this.D0;
        if (jubVar != null) {
            jubVar.setSpeed(1.0f);
        }
        boolean z6 = false;
        if (!cm.R1() && !this.u1) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.b = z2;
        if (hwa.X && z2) {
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
        if (storyItem != null && onbVar == null && peerStories == null) {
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
        this.R0 = onbVar;
        this.T0 = peerStories;
        this.x0 = gubVar;
        this.U0 = z;
        this.h = i;
        this.a0 = 0.0f;
        this.b0 = 0.0f;
        aub aubVar = this.r0;
        if (aubVar != null) {
            aubVar.setHorizontalProgressToDismiss(0.0f);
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
        cm.r(this.e1);
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        this.r = layoutParams;
        layoutParams.height = -1;
        layoutParams.format = -3;
        layoutParams.width = -1;
        layoutParams.gravity = 51;
        layoutParams.type = 99;
        layoutParams.softInputMode = 16;
        cm.m(layoutParams);
        this.r.flags = -2147417728;
        this.K0 = false;
        this.f1 = false;
        e Q = LaunchActivity.Q();
        if (this.s == null) {
            this.m0 = new GestureDetector(new utb(this));
            this.s = new ytb(this, context, Q);
        }
        if (this.w == null) {
            this.w = new ztb(this, context);
            aub aubVar2 = new aub(this, this.h, context, this, this.H);
            this.r0 = aubVar2;
            aubVar2.setDelegate(new bub(this, onbVar, arrayList, context));
            this.w.addView(this.r0, zdf.e(-1, -1, 1));
            this.C0 = new iy(context);
            if (this.a) {
                SurfaceView surfaceView = new SurfaceView(context);
                this.G0 = surfaceView;
                surfaceView.setZOrderMediaOverlay(false);
                this.G0.setZOrderOnTop(false);
                this.C0.addView(this.G0);
            } else {
                cub cubVar = new cub(this, context);
                this.F0 = cubVar;
                this.C0.addView(cubVar);
            }
            xl6 xl6Var = new xl6(context, this.h);
            this.H0 = xl6Var;
            xl6Var.setVisibility(8);
            this.C0.addView(this.H0);
            ?? view = new View(context);
            Paint paint = new Paint(1);
            view.a = paint;
            view.c = new x1b((Object) view, (byte) 6);
            view.d = new hn((View) view);
            view.e = new hn((View) view);
            paint.setColor(-1);
            this.g1 = view;
            this.w.addView((View) view, zdf.d(-1, -1.0f, 0, 4.0f, 0.0f, 4.0f, 0.0f));
        }
        xl6 xl6Var2 = this.H0;
        if (xl6Var2 != null) {
            xl6Var2.setAccount(this.h);
        }
        cm.E2(this.C0);
        this.s.addView(this.C0);
        SurfaceView surfaceView2 = this.G0;
        if (surfaceView2 != null) {
            surfaceView2.setVisibility(4);
        }
        cm.E2(this.w);
        this.s.addView(this.w);
        this.s.setClipChildren(false);
        if (this.Q0) {
            W();
        }
        aub aubVar3 = this.r0;
        if (onbVar != null) {
            aubVar3.D(this.h, onbVar.d, onbVar.h());
        } else {
            int i4 = this.h;
            aubVar3.E0 = arrayList;
            aubVar3.C0 = i4;
            aubVar3.setAdapter(null);
            aubVar3.setAdapter(aubVar3.D0);
            aubVar3.setCurrentItem(i2);
            aubVar3.G0 = true;
        }
        this.n = (WindowManager) context.getSystemService("window");
        if (Q == null || Q.getLayoutContainer() == null || Q.isSupportEdgeToEdge()) {
            this.b = false;
        }
        if (this.b && Q != null && Q.isSupportEdgeToEdge()) {
            z5 = true;
        } else {
            z5 = false;
        }
        this.c = z5;
        ztb ztbVar = this.w;
        uva uvaVar = new uva(this, (byte) 24);
        WeakHashMap weakHashMap = c2d.a;
        u1d.i(ztbVar, uvaVar);
        boolean z7 = this.b;
        ytb ytbVar = this.s;
        if (z7) {
            cm.E2(ytbVar);
            this.s.setTag(2131296649, new Object());
            Q.getLayoutContainer().addView(this.s);
            if (!this.c) {
                cm.Y2(Q.getParentActivity(), Q.getClassGuid());
            }
        } else {
            ytbVar.setFocusable(false);
            this.w.setFocusable(false);
            this.w.setSystemUiVisibility(1792);
            cm.v3(this.n, this.s, this.r);
            this.n.addView(this.s, this.r);
            if (Build.VERSION.SDK_INT >= 33 && (findOnBackInvokedDispatcher = this.s.findOnBackInvokedDispatcher()) != null) {
                findOnBackInvokedDispatcher.registerOnBackInvokedCallback(0, new vp(this, (byte) 4));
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
        if (Q != null) {
            cm.w1(Q.getFragmentView());
        }
    }

    public final void G(Context context, int i, onb onbVar, dob dobVar) {
        this.h = ztc.w0;
        ArrayList arrayList = new ArrayList();
        arrayList.add(Long.valueOf(onbVar.d));
        this.S0 = i;
        K(context, null, arrayList, 0, onbVar, null, dobVar, false);
    }

    public final void H(Context context, long j, gub gubVar) {
        ArrayList<TL_stories.StoryItem> arrayList;
        this.h = ztc.w0;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(Long.valueOf(j));
        vnb O1 = ep7.s1(this.h).O1();
        int i = O1.a;
        TL_stories.PeerStories x = O1.x(j);
        if (x != null) {
            int i2 = 0;
            while (true) {
                int size = x.stories.size();
                arrayList = x.stories;
                if (i2 >= size) {
                    break;
                }
                if (mob.w(i, arrayList.get(i2))) {
                    x.stories.remove(i2);
                    i2--;
                }
                i2++;
            }
            if (arrayList.isEmpty() && !O1.K(j)) {
                O1.g.remove(x);
                O1.h.remove(x);
                v18.f(i).k(v18.A5, new Object[0]);
            }
        }
        K(context, null, arrayList2, 0, null, null, gubVar, false);
    }

    public final void I(Context context, TL_stories.PeerStories peerStories, it8 it8Var) {
        ArrayList<TL_stories.StoryItem> arrayList;
        if (peerStories != null && (arrayList = peerStories.stories) != null && !arrayList.isEmpty()) {
            this.h = ztc.w0;
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(Long.valueOf(gl3.n(peerStories.peer)));
            K(context, peerStories.stories.get(0), arrayList2, 0, null, peerStories, it8Var, false);
            return;
        }
        this.B0.clear();
    }

    public final void J(Context context, TL_stories.StoryItem storyItem, dob dobVar) {
        E(ztc.w0, context, storyItem, dobVar);
    }

    public final void K(Context context, TL_stories.StoryItem storyItem, ArrayList arrayList, int i, onb onbVar, TL_stories.PeerStories peerStories, gub gubVar, boolean z) {
        F(ztc.w0, context, storyItem, arrayList, i, onbVar, peerStories, gubVar, z);
    }

    public final void L(e eVar) {
        e Q = LaunchActivity.Q();
        if (Q == null) {
            return;
        }
        if (this.b) {
            Q.presentFragment(eVar);
            return;
        }
        Q.presentFragment(eVar);
        o(false);
    }

    public final void M() {
        ArrayList arrayList;
        this.I0 = null;
        O(false);
        c(true);
        jub jubVar = this.D0;
        if (jubVar != null) {
            jubVar.release(null);
            this.D0 = null;
        }
        xl6 xl6Var = this.H0;
        if (xl6Var != null) {
            xl6Var.e(0L, null);
        }
        wl6 wl6Var = this.E0;
        if (wl6Var != null && !am6.b(wl6Var)) {
            wl6 wl6Var2 = this.E0;
            if (wl6Var2.n) {
                wl6Var2.d();
            } else {
                wl6Var2.h();
            }
        }
        this.E0 = null;
        am6 am6Var = am6.H;
        if (am6Var != null && am6Var.c == this) {
            am6Var.c = null;
            yl6 yl6Var = am6Var.w;
            LaunchActivity launchActivity = am6Var.x;
            if (launchActivity != null) {
                if (launchActivity != null) {
                    launchActivity.d1.remove(yl6Var);
                }
                am6Var.x = null;
            }
            zt8 zt8Var = am6Var.a;
            if (zt8Var != null && zt8Var.f()) {
                zt8 zt8Var2 = am6Var.a;
                if (zt8Var2.c == 0) {
                    am6Var.a = null;
                    am6Var.d(null);
                    zt8Var2.h();
                }
            }
        }
        int i = 0;
        while (true) {
            arrayList = this.P0;
            if (i >= arrayList.size()) {
                break;
            }
            ((jub) arrayList.get(i)).release(null);
            i++;
        }
        arrayList.clear();
        cu6 cu6Var = ep7.s1(this.h).O1().m;
        for (int i2 = 0; i2 < cu6Var.m(); i2++) {
            ((b4d) cu6Var.n(i2)).b(false);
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
            x1b x1bVar = this.g1.c;
            cm.r(x1bVar);
            x1bVar.run();
        }
        U();
    }

    public final void P(boolean z) {
        xl8 currentPeerView;
        xl8 currentPeerView2;
        wl8 wl8Var;
        jub jubVar;
        u40 u40Var;
        if (this.d1 != z) {
            this.d1 = z;
            if (z && !this.i1 && (currentPeerView2 = this.r0.getCurrentPeerView()) != null && (wl8Var = currentPeerView2.s1) != null && !wl8Var.f && wl8Var.b == null) {
                if (!this.o0 && !this.n0 && (u40Var = this.J0) != null && ((jub) u40Var.c) != null) {
                    currentPeerView2.G0.invalidate();
                    uy0.IMPACT_LIGHT.a();
                }
                u40 u40Var2 = this.J0;
                if (u40Var2 != null && (jubVar = (jub) u40Var2.c) != null && !this.o0) {
                    jubVar.setSeeking(true);
                }
                this.o0 = true;
            }
            U();
            aub aubVar = this.r0;
            if (aubVar != null && (currentPeerView = aubVar.getCurrentPeerView()) != null) {
                currentPeerView.setLongpressed(this.d1);
            }
        }
    }

    public final void Q(boolean z) {
        LaunchActivity launchActivity = LaunchActivity.L1;
        if (this.b && launchActivity != null) {
            if (z) {
                this.A0 = cm.P0(launchActivity.getWindow());
            }
            if (this.A0) {
                cm.k3(launchActivity, !z);
            }
        }
    }

    public final void R() {
        ac acVar;
        lz3 editField;
        xl8 currentPeerView = this.r0.getCurrentPeerView();
        if (currentPeerView != null && currentPeerView.F1 != null && (((acVar = currentPeerView.F2) == null || acVar.getVisibility() != 0) && (editField = currentPeerView.F1.getEditField()) != null)) {
            editField.requestFocus();
            cm.H3(editField);
            cm.g3(new hl8(this, (byte) 6), 200L);
            return;
        }
        i();
    }

    public final void S() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kub.S():void");
    }

    public final void T() {
        boolean z = G1;
        G1 = !z;
        jub jubVar = this.D0;
        int i = 0;
        if (jubVar != null) {
            jubVar.setAudioEnabled(z, false);
        }
        while (true) {
            ArrayList arrayList = this.P0;
            if (i >= arrayList.size()) {
                break;
            }
            ((jub) arrayList.get(i)).setAudioEnabled(!G1, true);
            i++;
        }
        xl8 currentPeerView = this.r0.getCurrentPeerView();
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
        jub jubVar = this.D0;
        if (jubVar != null) {
            if (A) {
                jubVar.pause();
            } else {
                jubVar.play(E1);
            }
        }
        this.r0.H0 = (this.y || this.K0 || this.L0 || this.d1 || this.i1 || this.i0 != 0.0f || this.m1) ? false : false;
    }

    public final void V() {
        float l = Utilities.l(Math.abs(Math.max(this.b0, this.a0) / cm.M(80.0f)));
        if (this.Z != l) {
            this.Z = l;
            l();
            xl8 currentPeerView = this.r0.getCurrentPeerView();
            if (currentPeerView != null && currentPeerView.b2) {
                currentPeerView.invalidate();
            }
            wl6 wl6Var = this.E0;
            if (wl6Var != null) {
                wl6Var.F((1.0f - this.Z) * this.Y);
            }
        }
        ytb ytbVar = this.s;
        if (ytbVar != null) {
            ytbVar.invalidate();
        }
    }

    public final void W() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kub.W():void");
    }

    @Override
    public final void a(boolean z) {
        o(true);
    }

    public final void c(boolean z) {
        boolean z2;
        boolean z3 = g31.a;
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
            xl6 xl6Var = this.H0;
            if (xl6Var != null) {
                xl6Var.setSecure(!z2);
            }
            if (this.b) {
                e eVar = this.f;
                if (eVar.getParentActivity() != null) {
                    if (z2) {
                        eVar.getParentActivity().getWindow().clearFlags(8192);
                        cm.i2();
                        return;
                    }
                    eVar.getParentActivity().getWindow().addFlags(8192);
                    cm.i2();
                    return;
                }
                return;
            }
            WindowManager.LayoutParams layoutParams = this.r;
            if (z2) {
                layoutParams.flags &= -8193;
                cm.i2();
            } else {
                layoutParams.flags |= 8192;
                cm.i2();
            }
            try {
                this.n.updateViewLayout(this.s, this.r);
            } catch (Exception e) {
                pj4.g(e, true);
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
        if (i == v18.C5) {
            if (this.R0 == ((onb) objArr[0])) {
                x();
                aub aubVar = this.r0;
                onb onbVar = this.R0;
                aubVar.D(this.h, onbVar.d, onbVar.h());
                bla blaVar = this.x;
                if (blaVar != null) {
                    TL_stories.StoryItem selectedStory = blaVar.getSelectedStory();
                    ArrayList arrayList2 = new ArrayList();
                    int i4 = 0;
                    while (i3 < this.R0.i.size()) {
                        if (selectedStory != null && selectedStory.id == ((ug7) this.R0.i.get(i3)).l.id) {
                            i4 = i3;
                        }
                        arrayList2.add(((ug7) this.R0.i.get(i3)).l);
                        i3++;
                    }
                    this.x.b(i4, this.R0.d, arrayList2);
                }
            }
        } else if (i == v18.A5) {
            gub gubVar = this.x0;
            if (gubVar instanceof dob) {
                dob dobVar = (dob) gubVar;
                if (dobVar.r && !dobVar.n) {
                    vnb O1 = ep7.s1(this.h).O1();
                    if (dobVar.f) {
                        arrayList = O1.h;
                    } else {
                        arrayList = O1.g;
                    }
                    ArrayList<Long> dialogIds = this.r0.getDialogIds();
                    boolean z = false;
                    for (int i5 = 0; i5 < arrayList.size(); i5++) {
                        long n = gl3.n(((TL_stories.PeerStories) arrayList.get(i5)).peer);
                        if ((!dobVar.h || O1.K(n)) && !dialogIds.contains(Long.valueOf(n))) {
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
            bla blaVar2 = this.x;
            if (blaVar2 != null) {
                ArrayList arrayList3 = blaVar2.h.K;
                while (i3 < arrayList3.size()) {
                    ((aka) arrayList3.get(i3)).b();
                    i3++;
                }
            }
        } else {
            int i6 = v18.e1;
            if (i != i6 && i != v18.f1) {
                if (i == v18.B5) {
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
                jub jubVar = this.D0;
                if (jubVar != null) {
                    this.w1 = jubVar.currentPosition;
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
        return lq2.f((((1.0f - this.Z) * 0.5f) + 0.5f) * this.Y, i, -16777216);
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
            bla blaVar = this.x;
            if (blaVar != null) {
                blaVar.setKeyboardHeight(i);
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
            ofFloat.addUpdateListener(new rtb(this, (byte) 2));
            this.L.addListener(new ttb(this, (byte) 1));
            this.L.setDuration(250L);
            this.L.setInterpolator(kb.w);
            this.L.start();
        }
    }

    @Override
    public final d51 j() {
        return null;
    }

    public final void k(boolean z) {
        if (this.y1 == null) {
            if (this.t0 != 0) {
                cm.w1(this.x);
                return;
            }
            float f = 0.0f;
            if (!this.g0 && this.i0 == 0.0f) {
                return;
            }
            this.M0.d();
            if (!z) {
                float f2 = this.i0;
                bla blaVar = this.x;
                float f3 = blaVar.c;
                if (f2 == f3) {
                    float f4 = f3 - 1.0f;
                    this.i0 = f4;
                    blaVar.setOffset(f4);
                }
            }
            float f5 = this.i0;
            if (z) {
                f = this.x.c;
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(f5, f);
            this.y1 = ofFloat;
            ofFloat.addUpdateListener(new rtb(this, (byte) 3));
            this.y1.addListener(new tsa((byte) 5, this, z));
            ValueAnimator valueAnimator = this.y1;
            if (z) {
                valueAnimator.setDuration(350L);
                this.y1.setInterpolator(i83.h);
            } else {
                valueAnimator.setDuration(350L);
                this.y1.setInterpolator(i83.f);
            }
            this.y1.start();
        }
    }

    public final void l() {
        LaunchActivity launchActivity;
        if (this.b && (launchActivity = LaunchActivity.L1) != null) {
            launchActivity.G(true, true, true);
        }
    }

    public final void n() {
        if (this.x == null) {
            bla blaVar = new bla(this, this.w.getContext());
            this.x = blaVar;
            this.w.addView(blaVar, 0);
        }
        xl8 currentPeerView = this.r0.getCurrentPeerView();
        if (currentPeerView != null) {
            if (this.R0 != null) {
                ArrayList arrayList = new ArrayList();
                for (int i = 0; i < this.R0.i.size(); i++) {
                    arrayList.add(((ug7) this.R0.i.get(i)).l);
                }
                this.x.b(currentPeerView.getListPosition(), this.R0.d, arrayList);
                return;
            }
            this.x.b(currentPeerView.getSelectedPosition(), currentPeerView.getCurrentPeer(), currentPeerView.getStoryItems());
        }
    }

    public final void o(boolean z) {
        cm.w1(this.s);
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
        ofFloat.addUpdateListener(new rtb(this, (byte) 0));
        if (!z) {
            this.S = 0.0f;
            this.R = 0.0f;
            hub hubVar = this.w0;
            ImageReceiver imageReceiver = hubVar.b;
            if (imageReceiver != null) {
                imageReceiver.u0(true, true);
            }
            ImageReceiver imageReceiver2 = hubVar.c;
            if (imageReceiver2 != null) {
                imageReceiver2.u0(true, true);
            }
            hubVar.c = null;
            hubVar.b = null;
        } else {
            C();
        }
        cm.g3(new hl8(this, (byte) 2), 16L);
        if (this.f1) {
            this.f1 = false;
        }
    }

    @Override
    public final void p() {
        xl8 currentPeerView;
        boolean z = false;
        if (this.i0 != 0.0f) {
            bla blaVar = this.x;
            if (blaVar.y > 0) {
                cm.w1(blaVar);
                return;
            }
            uka currentPage = blaVar.getCurrentPage();
            if (currentPage != null) {
                cka ckaVar = currentPage.r;
                lka lkaVar = currentPage.f;
                if (lkaVar != null && lkaVar.a) {
                    lkaVar.a();
                    return;
                } else if (Math.abs(currentPage.c.getTranslationY() - ckaVar.getPaddingTop()) > cm.M(2.0f)) {
                    ckaVar.dispatchTouchEvent(cm.S());
                    ckaVar.E0(0);
                    return;
                }
            }
            k(false);
            return;
        }
        aub aubVar = this.r0;
        if (aubVar != null && (currentPeerView = aubVar.getCurrentPeerView()) != null) {
            z = currentPeerView.c0();
        }
        if (z) {
            return;
        }
        o(true);
    }

    public final void q() {
        xl8 xl8Var;
        aub aubVar = this.r0;
        if (aubVar != null) {
            ArrayList arrayList = aubVar.T0;
            for (int i = 0; i < aubVar.getChildCount(); i++) {
                View childAt = aubVar.getChildAt(i);
                if ((childAt instanceof pob) && (xl8Var = ((pob) childAt).a) != null && !xl8Var.y3) {
                    xl8Var.y3 = true;
                    rk8 rk8Var = xl8Var.F1;
                    if (rk8Var != null) {
                        rk8Var.i1();
                    }
                }
            }
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                xl8 xl8Var2 = (xl8) arrayList.get(i2);
                if (!xl8Var2.y3) {
                    xl8Var2.y3 = true;
                    rk8 rk8Var2 = xl8Var2.F1;
                    if (rk8Var2 != null) {
                        rk8Var2.i1();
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
        xl8 currentPeerView = this.r0.getCurrentPeerView();
        if (currentPeerView != null) {
            wl8 wl8Var = currentPeerView.s1;
            if (!wl8Var.h() && wl8Var.e) {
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
            dialog.setOnDismissListener(new rp8(this, (byte) 11));
            dialog.show();
            U();
            return true;
        } catch (Throwable th) {
            pj4.g(th, true);
            this.y0 = null;
            return false;
        }
    }

    public final void u(Runnable runnable) {
        if (runnable != null) {
            this.B0.add(runnable);
        }
    }

    public final boolean v(ytb ytbVar, float f, float f2, boolean z) {
        rk8 rk8Var;
        rk8 rk8Var2;
        if (ytbVar != null) {
            if (!this.a1) {
                if (this.x == null || this.i0 == 0.0f) {
                    xl8 currentPeerView = this.r0.getCurrentPeerView();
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
                    if (currentPeerView != null && (rk8Var2 = currentPeerView.F1) != null && rk8Var2.getVisibility() == 0) {
                        if (f2 > currentPeerView.F1.getY() + currentPeerView.getY() + this.r0.getY() + this.w.getY()) {
                            return true;
                        }
                    }
                    if ((currentPeerView != null && (rk8Var = currentPeerView.F1) != null && rk8Var.Z0()) || this.x1 != null) {
                        return true;
                    }
                    return cm.Z(ytbVar, f, f2, currentPeerView);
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

    public final xl8 x() {
        aub aubVar = this.r0;
        if (aubVar == null) {
            return null;
        }
        return aubVar.getCurrentPeerView();
    }

    public final void z() {
        if (this.q0) {
            cm.w1(this.s);
            this.K0 = true;
            this.N0 = false;
            this.Y = 0.0f;
            this.Z = 0.0f;
            U();
            this.S = 0.0f;
            this.R = 0.0f;
            hub hubVar = this.w0;
            ImageReceiver imageReceiver = hubVar.b;
            if (imageReceiver != null) {
                imageReceiver.u0(true, true);
            }
            ImageReceiver imageReceiver2 = hubVar.c;
            if (imageReceiver2 != null) {
                imageReceiver2.u0(true, true);
            }
            hubVar.c = null;
            hubVar.b = null;
            ztb ztbVar = this.w;
            if (ztbVar != null) {
                ztbVar.a(true);
            }
            this.M0.e();
            u40 u40Var = this.J0;
            if (u40Var != null) {
                u40Var.m();
            }
            M();
            if (this.b) {
                cm.E2(this.s);
            } else {
                this.n.removeView(this.s);
            }
            this.s = null;
            q();
            this.q0 = false;
            this.d = false;
            l();
            hl8 hl8Var = this.r1;
            if (hl8Var != null) {
                hl8Var.run();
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
