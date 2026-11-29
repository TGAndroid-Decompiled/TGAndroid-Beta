package defpackage;

import android.animation.ValueAnimator;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.media.AudioManager;
import android.net.Uri;
import android.os.Build;
import android.text.Editable;
import android.util.LongSparseArray;
import android.view.GestureDetector;
import android.view.KeyEvent;
import android.view.SurfaceView;
import android.view.View;
import android.view.Window;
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
public final class lfb implements kp7, bh0 {
    public static boolean A1;
    public static boolean D1;
    public static boolean x1;
    public static TL_stories.StoryItem z1;
    public kfb A0;
    public wb6 B0;
    public dfb C0;
    public SurfaceView D0;
    public xb6 E0;
    public boolean F;
    public Uri F0;
    public ValueAnimator G;
    public c40 G0;
    public ValueAnimator H;
    public boolean H0;
    public ValueAnimator I;
    public boolean I0;
    public long J;
    public final qo J0;
    public int K;
    public boolean K0;
    public float L;
    public boolean L0;
    public float M;
    public final ArrayList M0;
    public f9b N;
    public boolean N0;
    public float O;
    public s8b O0;
    public float P;
    public int P0;
    public float Q;
    public TL_stories.PeerStories Q0;
    public float R;
    public boolean R0;
    public float S;
    public boolean S0;
    public float T;
    public TL_stories.StoryItem T0;
    public int U0;
    public float V;
    public boolean V0;
    public float W;
    public int[] W0;
    public float X;
    public boolean X0;
    public float Y;
    public boolean Y0;
    public float Z;
    public boolean Z0;
    public float a0;
    public boolean a1;
    public boolean b0;
    public final g88 b1;
    public float c0;
    public boolean c1;
    public boolean d0;
    public v9b d1;
    public float e0;
    public final LongSparseIntArray e1;
    public final e f;
    public float f0;
    public boolean f1;
    public boolean g0;
    public boolean g1;
    public int h;
    public boolean h0;
    public boolean h1;
    public boolean i0;
    public boolean i1;
    public GestureDetector j0;
    public boolean j1;
    public boolean k0;
    public boolean k1;
    public boolean l0;
    public boolean l1;
    public boolean m0;
    public boolean m1;
    public WindowManager n;
    public boolean n0;
    public bab n1;
    public bfb o0;
    public g88 o1;
    public boolean p1;
    public int q0;
    public float q1;
    public WindowManager.LayoutParams r;
    public boolean r0;
    public boolean r1;
    public zeb s;
    public float s0;
    public boolean s1;
    public final ifb t0;
    public long t1;
    public hfb u0;
    public d9b u1;
    public Dialog v0;
    public ValueAnimator v1;
    public afb w;
    public bh0 w0;
    public boolean w1;
    public y6a x;
    public boolean x0;
    public boolean y;
    public final ArrayList y0;
    public jy z0;
    public static final ArrayList y1 = new ArrayList();
    public static float B1 = 1.0f;
    public static boolean C1 = true;
    public static final LongSparseArray E1 = new LongSparseArray();
    public boolean a = rha.Y;
    public boolean b = true;
    public boolean c = false;
    public boolean d = false;
    public boolean e = true;
    public final f73 E = new f73();
    public final RectF U = new RectF();
    public final float[] p0 = new float[2];

    public lfb(e eVar) {
        ?? obj = new Object();
        obj.k = 1.0f;
        this.t0 = obj;
        this.y0 = new ArrayList();
        this.H0 = true;
        this.J0 = new qo((int[]) null);
        this.M0 = new ArrayList();
        this.Z0 = false;
        this.b1 = new g88(this, (byte) 4);
        this.e1 = new LongSparseIntArray();
        new Paint(1);
        this.f = eVar;
    }

    public static boolean B(s67 s67Var) {
        if (z1 != null) {
            if ((s67Var.D == 23 || s67Var.Y4()) && !A1 && z1.messageId == s67Var.e1() && z1.messageType != 3) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static void N(long j, TL_stories.StoryItem storyItem, Editable editable) {
        if (j != 0 && storyItem != null) {
            E1.put(j + (j >> 16) + (storyItem.id << 16), editable);
        }
    }

    public static CharSequence x(long j, TL_stories.StoryItem storyItem) {
        if (j == 0 || storyItem == null) {
            return "";
        }
        return (CharSequence) E1.get(j + (j >> 16) + (storyItem.id << 16), "");
    }

    public final boolean A() {
        e eVar;
        if (!this.X0 && !this.Z0 && !this.Y0 && !this.L0 && !this.r0 && !this.y && this.v0 == null && this.w0 == null && !this.H0 && !this.I0 && this.V == 1.0f && this.f0 == 0.0f && !this.i1) {
            if ((!this.l1 || !this.a) && !this.k1 && !this.j1 && !this.p1 && this.W == 0.0f && this.u1 == null) {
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lfb.C():void");
    }

    public final void D(boolean z) {
        int i;
        Activity W = hm.W(this.f.getContext());
        if (W != null) {
            if (z) {
                i = 1;
            } else {
                i = -1;
            }
            try {
                W.setRequestedOrientation(i);
            } catch (Exception unused) {
            }
            if (z) {
                W.getWindow().addFlags(128);
            } else {
                W.getWindow().clearFlags(128);
            }
        }
    }

    public final void E(int i, Context context, TL_stories.StoryItem storyItem, i9b i9bVar) {
        if (storyItem != null) {
            this.h = i;
            if (storyItem.dialogId <= 0 || ye7.t1(i).Y1(Long.valueOf(storyItem.dialogId)) != null) {
                if (storyItem.dialogId < 0 && ye7.t1(this.h).N0(Long.valueOf(-storyItem.dialogId)) == null) {
                    return;
                }
                ArrayList arrayList = new ArrayList();
                arrayList.add(Long.valueOf(storyItem.dialogId));
                F(i, context, storyItem, arrayList, 0, null, null, i9bVar, false);
            }
        }
    }

    public final void F(int i, Context context, TL_stories.StoryItem storyItem, ArrayList arrayList, int i2, s8b s8bVar, TL_stories.PeerStories peerStories, hfb hfbVar, boolean z) {
        boolean z2;
        boolean z3;
        int i3;
        boolean z4;
        boolean z5;
        OnBackInvokedDispatcher findOnBackInvokedDispatcher;
        boolean C12 = hm.C1(context);
        ArrayList arrayList2 = this.y0;
        if (!C12) {
            arrayList2.clear();
            return;
        }
        ValueAnimator valueAnimator = this.G;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.G = null;
        }
        if (this.n0) {
            arrayList2.clear();
            return;
        }
        B1 = 1.0f;
        kfb kfbVar = this.A0;
        if (kfbVar != null) {
            kfbVar.setSpeed(1.0f);
        }
        boolean z6 = false;
        if (!hm.O1() && !this.r1) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.b = z2;
        if (rha.Y && z2) {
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
        this.U0 = i3;
        if (storyItem != null && s8bVar == null && peerStories == null) {
            z4 = true;
        } else {
            z4 = false;
        }
        this.N0 = z4;
        this.S0 = false;
        if (storyItem != null) {
            this.T0 = storyItem;
            z1 = storyItem;
        }
        this.O0 = s8bVar;
        this.Q0 = peerStories;
        this.u0 = hfbVar;
        this.R0 = z;
        this.h = i;
        this.X = 0.0f;
        this.Y = 0.0f;
        bfb bfbVar = this.o0;
        if (bfbVar != null) {
            bfbVar.setHorizontalProgressToDismiss(0.0f);
            this.o0.G0 = 0;
        }
        this.e0 = 0.0f;
        this.a0 = 0.0f;
        this.m0 = false;
        this.W = 0.0f;
        this.n0 = true;
        this.a1 = false;
        this.Z0 = false;
        this.e1.clear();
        hm.r(this.b1);
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        this.r = layoutParams;
        layoutParams.height = -1;
        layoutParams.format = -3;
        layoutParams.width = -1;
        layoutParams.gravity = 51;
        layoutParams.type = 99;
        layoutParams.softInputMode = 16;
        hm.m(layoutParams);
        this.r.flags = -2147417728;
        this.H0 = false;
        this.c1 = false;
        e Q = LaunchActivity.Q();
        if (this.s == null) {
            this.j0 = new GestureDetector(new veb(this));
            this.s = new zeb(this, context, Q);
        }
        if (this.w == null) {
            this.w = new afb(this, context);
            bfb bfbVar2 = new bfb(this, this.h, context, this, this.E);
            this.o0 = bfbVar2;
            bfbVar2.setDelegate(new cfb(this, s8bVar, arrayList, context));
            this.w.addView(this.o0, dve.e(-1, -1, 1));
            this.z0 = new jy(context);
            if (this.a) {
                SurfaceView surfaceView = new SurfaceView(context);
                this.D0 = surfaceView;
                surfaceView.setZOrderMediaOverlay(false);
                this.D0.setZOrderOnTop(false);
                this.z0.addView(this.D0);
            } else {
                dfb dfbVar = new dfb(this, context);
                this.C0 = dfbVar;
                this.z0.addView(dfbVar);
            }
            xb6 xb6Var = new xb6(context, this.h);
            this.E0 = xb6Var;
            xb6Var.setVisibility(8);
            this.z0.addView(this.E0);
            ?? view = new View(context);
            Paint paint = new Paint(1);
            view.a = paint;
            view.c = new mpa((Object) view, (byte) 6);
            view.d = new mn((View) view);
            view.e = new mn((View) view);
            paint.setColor(-1);
            this.d1 = view;
            this.w.addView((View) view, dve.d(-1, -1.0f, 0, 4.0f, 0.0f, 4.0f, 0.0f));
        }
        xb6 xb6Var2 = this.E0;
        if (xb6Var2 != null) {
            xb6Var2.setAccount(this.h);
        }
        hm.B2(this.z0);
        this.s.addView(this.z0);
        SurfaceView surfaceView2 = this.D0;
        if (surfaceView2 != null) {
            surfaceView2.setVisibility(4);
        }
        hm.B2(this.w);
        this.s.addView(this.w);
        this.s.setClipChildren(false);
        if (this.N0) {
            W();
        }
        bfb bfbVar3 = this.o0;
        if (s8bVar != null) {
            bfbVar3.D(this.h, s8bVar.d, s8bVar.h());
        } else {
            int i4 = this.h;
            bfbVar3.B0 = arrayList;
            bfbVar3.z0 = i4;
            bfbVar3.setAdapter(null);
            bfbVar3.setAdapter(bfbVar3.A0);
            bfbVar3.setCurrentItem(i2);
            bfbVar3.D0 = true;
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
        afb afbVar = this.w;
        eha ehaVar = new eha(this, (byte) 24);
        WeakHashMap weakHashMap = lkc.a;
        dkc.i(afbVar, ehaVar);
        boolean z7 = this.b;
        zeb zebVar = this.s;
        if (z7) {
            hm.B2(zebVar);
            this.s.setTag(2131296649, new Object());
            Q.getLayoutContainer().addView(this.s);
            if (!this.c) {
                hm.V2(Q.getParentActivity(), Q.getClassGuid());
            }
        } else {
            zebVar.setFocusable(false);
            this.w.setFocusable(false);
            this.w.setSystemUiVisibility(1792);
            hm.s3(this.n, this.s, this.r);
            this.n.addView(this.s, this.r);
            if (Build.VERSION.SDK_INT >= 33 && (findOnBackInvokedDispatcher = this.s.findOnBackInvokedDispatcher()) != null) {
                findOnBackInvokedDispatcher.registerOnBackInvokedCallback(0, new up(this, (byte) 4));
            }
        }
        this.s.requestLayout();
        A1 = true;
        W();
        this.V = 0.0f;
        l();
        x1 = true;
        if (C1) {
            C1 = false;
            if (((AudioManager) this.s.getContext().getSystemService("audio")).getRingerMode() != 2) {
                z6 = true;
            }
            D1 = z6;
        }
        if (this.b) {
            D(true);
        }
        if (!this.b) {
            y1.add(this);
        }
        if (Q != null) {
            hm.t1(Q.getFragmentView());
        }
    }

    public final void G(Context context, int i, s8b s8bVar, i9b i9bVar) {
        this.h = aec.t0;
        ArrayList arrayList = new ArrayList();
        arrayList.add(Long.valueOf(s8bVar.d));
        this.P0 = i;
        K(context, null, arrayList, 0, s8bVar, null, i9bVar, false);
    }

    public final void H(Context context, long j, hfb hfbVar) {
        ArrayList<TL_stories.StoryItem> arrayList;
        this.h = aec.t0;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(Long.valueOf(j));
        z8b P1 = ye7.t1(this.h).P1();
        int i = P1.a;
        TL_stories.PeerStories x = P1.x(j);
        if (x != null) {
            int i2 = 0;
            while (true) {
                int size = x.stories.size();
                arrayList = x.stories;
                if (i2 >= size) {
                    break;
                }
                if (q9b.w(i, arrayList.get(i2))) {
                    x.stories.remove(i2);
                    i2--;
                }
                i2++;
            }
            if (arrayList.isEmpty() && !P1.K(j)) {
                P1.g.remove(x);
                P1.h.remove(x);
                op7.f(i).k(op7.y5, new Object[0]);
            }
        }
        K(context, null, arrayList2, 0, null, null, hfbVar, false);
    }

    public final void I(Context context, TL_stories.PeerStories peerStories, dr8 dr8Var) {
        ArrayList<TL_stories.StoryItem> arrayList;
        if (peerStories != null && (arrayList = peerStories.stories) != null && !arrayList.isEmpty()) {
            this.h = aec.t0;
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(Long.valueOf(fh3.n(peerStories.peer)));
            K(context, peerStories.stories.get(0), arrayList2, 0, null, peerStories, dr8Var, false);
            return;
        }
        this.y0.clear();
    }

    public final void J(Context context, TL_stories.StoryItem storyItem, i9b i9bVar) {
        E(aec.t0, context, storyItem, i9bVar);
    }

    public final void K(Context context, TL_stories.StoryItem storyItem, ArrayList arrayList, int i, s8b s8bVar, TL_stories.PeerStories peerStories, hfb hfbVar, boolean z) {
        F(aec.t0, context, storyItem, arrayList, i, s8bVar, peerStories, hfbVar, z);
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
        this.F0 = null;
        O(false);
        c(true);
        kfb kfbVar = this.A0;
        if (kfbVar != null) {
            kfbVar.release(null);
            this.A0 = null;
        }
        xb6 xb6Var = this.E0;
        if (xb6Var != null) {
            xb6Var.e(0L, null);
        }
        wb6 wb6Var = this.B0;
        if (wb6Var != null && !ac6.a(wb6Var)) {
            wb6 wb6Var2 = this.B0;
            if (wb6Var2.n) {
                wb6Var2.d();
            } else {
                wb6Var2.h();
            }
        }
        this.B0 = null;
        ac6 ac6Var = ac6.E;
        if (ac6Var != null && ac6Var.c == this) {
            ac6Var.c = null;
            yb6 yb6Var = ac6Var.w;
            LaunchActivity launchActivity = ac6Var.x;
            if (launchActivity != null) {
                if (launchActivity != null) {
                    launchActivity.a1.remove(yb6Var);
                }
                ac6Var.x = null;
            }
            xg8 xg8Var = ac6Var.a;
            if (xg8Var != null && xg8Var.f()) {
                xg8 xg8Var2 = ac6Var.a;
                if (xg8Var2.c == 0) {
                    ac6Var.a = null;
                    ac6Var.c(null);
                    xg8Var2.h();
                }
            }
        }
        int i = 0;
        while (true) {
            arrayList = this.M0;
            if (i >= arrayList.size()) {
                break;
            }
            ((kfb) arrayList.get(i)).release(null);
            i++;
        }
        arrayList.clear();
        zj6 zj6Var = ye7.t1(this.h).P1().m;
        for (int i2 = 0; i2 < zj6Var.m(); i2++) {
            ((jmc) zj6Var.n(i2)).b(false);
        }
        if (this.b) {
            D(false);
        }
        e eVar = this.f;
        if (eVar != null) {
            eVar.removeSheet(this);
        }
        y1.remove(this);
        this.y0.clear();
        this.f0 = 0.0f;
        z1 = null;
    }

    public final void O(boolean z) {
        this.r0 = z;
        if (z) {
            mpa mpaVar = this.d1.c;
            hm.r(mpaVar);
            mpaVar.run();
        }
        U();
    }

    public final void P(boolean z) {
        x88 currentPeerView;
        x88 currentPeerView2;
        w88 w88Var;
        kfb kfbVar;
        c40 c40Var;
        if (this.a1 != z) {
            this.a1 = z;
            if (z && !this.f1 && (currentPeerView2 = this.o0.getCurrentPeerView()) != null && (w88Var = currentPeerView2.E1) != null && !w88Var.f && w88Var.b == null) {
                if (!this.l0 && !this.k0 && (c40Var = this.G0) != null && ((kfb) c40Var.c) != null) {
                    currentPeerView2.S0.invalidate();
                    xx0.IMPACT_LIGHT.a();
                }
                c40 c40Var2 = this.G0;
                if (c40Var2 != null && (kfbVar = (kfb) c40Var2.c) != null && !this.l0) {
                    kfbVar.setSeeking(true);
                }
                this.l0 = true;
            }
            U();
            bfb bfbVar = this.o0;
            if (bfbVar != null && (currentPeerView = bfbVar.getCurrentPeerView()) != null) {
                currentPeerView.setLongpressed(this.a1);
            }
        }
    }

    public final void Q(boolean z) {
        boolean z2;
        LaunchActivity launchActivity = LaunchActivity.H1;
        if (this.b && launchActivity != null) {
            if (z) {
                Window window = launchActivity.getWindow();
                Typeface typeface = hm.a;
                if (Build.VERSION.SDK_INT >= 26) {
                    z2 = nwd.a(window.getDecorView().getSystemUiVisibility(), 16);
                } else {
                    z2 = false;
                }
                this.x0 = z2;
            }
            if (this.x0) {
                hm.h3(launchActivity, !z);
            }
        }
    }

    public final void R() {
        xb xbVar;
        gv3 editField;
        x88 currentPeerView = this.o0.getCurrentPeerView();
        if (currentPeerView != null && currentPeerView.R1 != null && (((xbVar = currentPeerView.R2) == null || xbVar.getVisibility() != 0) && (editField = currentPeerView.R1.getEditField()) != null)) {
            editField.requestFocus();
            hm.E3(editField);
            hm.d3(new g88(this, (byte) 6), 200L);
            return;
        }
        h();
    }

    public final void S() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lfb.S():void");
    }

    public final void T() {
        boolean z = D1;
        D1 = !z;
        kfb kfbVar = this.A0;
        int i = 0;
        if (kfbVar != null) {
            kfbVar.setAudioEnabled(z, false);
        }
        while (true) {
            ArrayList arrayList = this.M0;
            if (i >= arrayList.size()) {
                break;
            }
            ((kfb) arrayList.get(i)).setAudioEnabled(!D1, true);
            i++;
        }
        x88 currentPeerView = this.o0.getCurrentPeerView();
        if (currentPeerView != null) {
            currentPeerView.n1.a(D1, true);
        }
        if (!D1) {
            this.d1.b();
        }
    }

    public final void U() {
        if (this.o0 == null) {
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
        if (o.u().W) {
            A = true;
        }
        this.o0.setPaused(A);
        kfb kfbVar = this.A0;
        if (kfbVar != null) {
            if (A) {
                kfbVar.pause();
            } else {
                kfbVar.play(B1);
            }
        }
        this.o0.E0 = (this.y || this.H0 || this.I0 || this.a1 || this.f1 || this.f0 != 0.0f || this.j1) ? false : false;
    }

    public final void V() {
        float l = Utilities.l(Math.abs(Math.max(this.Y, this.X) / hm.L(80.0f)));
        if (this.W != l) {
            this.W = l;
            l();
            x88 currentPeerView = this.o0.getCurrentPeerView();
            if (currentPeerView != null && currentPeerView.n2) {
                currentPeerView.invalidate();
            }
            wb6 wb6Var = this.B0;
            if (wb6Var != null) {
                wb6Var.F((1.0f - this.W) * this.V);
            }
        }
        zeb zebVar = this.s;
        if (zebVar != null) {
            zebVar.invalidate();
        }
    }

    public final void W() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lfb.W():void");
    }

    @Override
    public final void a(boolean z) {
        o(true);
    }

    public final void c(boolean z) {
        boolean z2;
        boolean z3 = f21.a;
        if (this.n0 && !z) {
            z2 = false;
        } else {
            z2 = true;
        }
        if (this.e != z2) {
            this.e = z2;
            SurfaceView surfaceView = this.D0;
            if (surfaceView != null) {
                surfaceView.setSecure(!z2);
            }
            xb6 xb6Var = this.E0;
            if (xb6Var != null) {
                xb6Var.setSecure(!z2);
            }
            if (this.b) {
                e eVar = this.f;
                if (eVar.getParentActivity() != null) {
                    if (z2) {
                        eVar.getParentActivity().getWindow().clearFlags(8192);
                        hm.f2();
                        return;
                    }
                    eVar.getParentActivity().getWindow().addFlags(8192);
                    hm.f2();
                    return;
                }
                return;
            }
            WindowManager.LayoutParams layoutParams = this.r;
            if (z2) {
                layoutParams.flags &= -8193;
                hm.f2();
            } else {
                layoutParams.flags |= 8192;
                hm.f2();
            }
            try {
                this.n.updateViewLayout(this.s, this.r);
            } catch (Exception e) {
                fd4.g(e, true);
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
        if (i == op7.A5) {
            if (this.O0 == ((s8b) objArr[0])) {
                w();
                bfb bfbVar = this.o0;
                s8b s8bVar = this.O0;
                bfbVar.D(this.h, s8bVar.d, s8bVar.h());
                y6a y6aVar = this.x;
                if (y6aVar != null) {
                    TL_stories.StoryItem selectedStory = y6aVar.getSelectedStory();
                    ArrayList arrayList2 = new ArrayList();
                    int i4 = 0;
                    while (i3 < this.O0.i.size()) {
                        if (selectedStory != null && selectedStory.id == ((s67) this.O0.i.get(i3)).l.id) {
                            i4 = i3;
                        }
                        arrayList2.add(((s67) this.O0.i.get(i3)).l);
                        i3++;
                    }
                    this.x.b(i4, this.O0.d, arrayList2);
                }
            }
        } else if (i == op7.y5) {
            hfb hfbVar = this.u0;
            if (hfbVar instanceof i9b) {
                i9b i9bVar = (i9b) hfbVar;
                if (i9bVar.r && !i9bVar.n) {
                    z8b P1 = ye7.t1(this.h).P1();
                    if (i9bVar.f) {
                        arrayList = P1.h;
                    } else {
                        arrayList = P1.g;
                    }
                    ArrayList<Long> dialogIds = this.o0.getDialogIds();
                    boolean z = false;
                    for (int i5 = 0; i5 < arrayList.size(); i5++) {
                        long n = fh3.n(((TL_stories.PeerStories) arrayList.get(i5)).peer);
                        if ((!i9bVar.h || P1.K(n)) && !dialogIds.contains(Long.valueOf(n))) {
                            dialogIds.add(Long.valueOf(n));
                            z = true;
                        }
                    }
                    if (z) {
                        this.o0.getAdapter().g();
                    }
                } else {
                    return;
                }
            }
            y6a y6aVar2 = this.x;
            if (y6aVar2 != null) {
                ArrayList arrayList3 = y6aVar2.h.H;
                while (i3 < arrayList3.size()) {
                    ((y5a) arrayList3.get(i3)).b();
                    i3++;
                }
            }
        } else {
            int i6 = op7.c1;
            if (i != i6 && i != op7.d1) {
                if (i == op7.z5) {
                    long longValue = ((Long) objArr[0]).longValue();
                    int intValue = ((Integer) objArr[1]).intValue();
                    TL_stories.StoryItem storyItem = this.T0;
                    if (storyItem != null && storyItem.dialogId == longValue && storyItem.id == intValue) {
                        this.S0 = true;
                        return;
                    }
                    return;
                }
                return;
            }
            U();
            if (i == i6) {
                kfb kfbVar = this.A0;
                if (kfbVar != null) {
                    this.t1 = kfbVar.currentPosition;
                    this.A0.release(null);
                    this.A0 = null;
                    return;
                }
                this.t1 = 0L;
            } else if (!this.s1 && w() != null) {
                w().c1(false);
            }
        }
    }

    @Override
    public final void dismiss() {
        o(true);
    }

    @Override
    public final int e(int i) {
        return co2.f((((1.0f - this.W) * 0.5f) + 0.5f) * this.V, i, -16777216);
    }

    @Override
    public final boolean f() {
        return false;
    }

    @Override
    public final void g(int i) {
        if (this.q0 != i) {
            this.q0 = i;
            this.o0.setKeyboardHeight(i);
            this.o0.requestLayout();
            y6a y6aVar = this.x;
            if (y6aVar != null) {
                y6aVar.setKeyboardHeight(i);
            }
        }
    }

    public final void h() {
        if (this.I == null) {
            this.k0 = false;
            this.m0 = false;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.a0, 0.0f);
            this.I = ofFloat;
            ofFloat.addUpdateListener(new teb(this, (byte) 2));
            this.I.addListener(new ueb(this, (byte) 1));
            this.I.setDuration(250L);
            this.I.setInterpolator(hb.w);
            this.I.start();
        }
    }

    @Override
    public final boolean i() {
        return this.K0;
    }

    @Override
    public final d41 j() {
        return null;
    }

    public final void k(boolean z) {
        if (this.v1 == null) {
            if (this.q0 != 0) {
                hm.t1(this.x);
                return;
            }
            float f = 0.0f;
            if (!this.d0 && this.f0 == 0.0f) {
                return;
            }
            this.J0.d();
            if (!z) {
                float f2 = this.f0;
                y6a y6aVar = this.x;
                float f3 = y6aVar.c;
                if (f2 == f3) {
                    float f4 = f3 - 1.0f;
                    this.f0 = f4;
                    y6aVar.setOffset(f4);
                }
            }
            float f5 = this.f0;
            if (z) {
                f = this.x.c;
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(f5, f);
            this.v1 = ofFloat;
            ofFloat.addUpdateListener(new teb(this, (byte) 3));
            this.v1.addListener(new b4a((byte) 6, this, z));
            ValueAnimator valueAnimator = this.v1;
            if (z) {
                valueAnimator.setDuration(350L);
                this.v1.setInterpolator(r53.h);
            } else {
                valueAnimator.setDuration(350L);
                this.v1.setInterpolator(r53.f);
            }
            this.v1.start();
        }
    }

    public final void l() {
        LaunchActivity launchActivity;
        if (this.b && (launchActivity = LaunchActivity.H1) != null) {
            launchActivity.H(true, true, true);
        }
    }

    public final void m() {
        if (this.x == null) {
            y6a y6aVar = new y6a(this, this.w.getContext());
            this.x = y6aVar;
            this.w.addView(y6aVar, 0);
        }
        x88 currentPeerView = this.o0.getCurrentPeerView();
        if (currentPeerView != null) {
            if (this.O0 != null) {
                ArrayList arrayList = new ArrayList();
                for (int i = 0; i < this.O0.i.size(); i++) {
                    arrayList.add(((s67) this.O0.i.get(i)).l);
                }
                this.x.b(currentPeerView.getListPosition(), this.O0.d, arrayList);
                return;
            }
            this.x.b(currentPeerView.getSelectedPosition(), currentPeerView.getCurrentPeer(), currentPeerView.getStoryItems());
        }
    }

    public final void o(boolean z) {
        hm.t1(this.s);
        this.H0 = true;
        this.h1 = true;
        U();
        Q(false);
        W();
        this.J0.d();
        this.c0 = this.X;
        this.F = false;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.V, 0.0f);
        this.G = ofFloat;
        ofFloat.addUpdateListener(new teb(this, (byte) 0));
        if (!z) {
            this.P = 0.0f;
            this.O = 0.0f;
            ifb ifbVar = this.t0;
            ImageReceiver imageReceiver = ifbVar.b;
            if (imageReceiver != null) {
                imageReceiver.v0(true, true);
            }
            ImageReceiver imageReceiver2 = ifbVar.c;
            if (imageReceiver2 != null) {
                imageReceiver2.v0(true, true);
            }
            ifbVar.c = null;
            ifbVar.b = null;
        } else {
            C();
        }
        hm.d3(new g88(this, (byte) 2), 16L);
        if (this.c1) {
            this.c1 = false;
        }
    }

    @Override
    public final void p() {
        x88 currentPeerView;
        boolean z = false;
        if (this.f0 != 0.0f) {
            y6a y6aVar = this.x;
            if (y6aVar.y > 0) {
                hm.t1(y6aVar);
                return;
            }
            r6a currentPage = y6aVar.getCurrentPage();
            if (currentPage != null) {
                a6a a6aVar = currentPage.r;
                i6a i6aVar = currentPage.f;
                if (i6aVar != null && i6aVar.a) {
                    i6aVar.a();
                    return;
                } else if (Math.abs(currentPage.c.getTranslationY() - a6aVar.getPaddingTop()) > hm.L(2.0f)) {
                    a6aVar.dispatchTouchEvent(hm.R());
                    a6aVar.A0(0);
                    return;
                }
            }
            k(false);
            return;
        }
        bfb bfbVar = this.o0;
        if (bfbVar != null && (currentPeerView = bfbVar.getCurrentPeerView()) != null) {
            z = currentPeerView.i0();
        }
        if (z) {
            return;
        }
        o(true);
    }

    public final void q() {
        x88 x88Var;
        bfb bfbVar = this.o0;
        if (bfbVar != null) {
            ArrayList arrayList = bfbVar.Q0;
            for (int i = 0; i < bfbVar.getChildCount(); i++) {
                View childAt = bfbVar.getChildAt(i);
                if ((childAt instanceof t9b) && (x88Var = ((t9b) childAt).a) != null && !x88Var.K3) {
                    x88Var.K3 = true;
                    p78 p78Var = x88Var.R1;
                    if (p78Var != null) {
                        p78Var.i1();
                    }
                }
            }
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                x88 x88Var2 = (x88) arrayList.get(i2);
                if (!x88Var2.K3) {
                    x88Var2.K3 = true;
                    p78 p78Var2 = x88Var2.R1;
                    if (p78Var2 != null) {
                        p78Var2.i1();
                    }
                }
            }
        }
    }

    public final void r(KeyEvent keyEvent) {
        if (D1) {
            T();
            return;
        }
        x88 currentPeerView = this.o0.getCurrentPeerView();
        if (currentPeerView != null) {
            w88 w88Var = currentPeerView.E1;
            if (!w88Var.h() && w88Var.e) {
                currentPeerView.X0(true);
                return;
            }
        }
        this.d1.onKeyDown(keyEvent.getKeyCode(), keyEvent);
    }

    @Override
    public final boolean s() {
        return !this.H0;
    }

    @Override
    public final boolean t(Dialog dialog) {
        try {
            this.v0 = dialog;
            dialog.setOnDismissListener(new pn8(this, (byte) 10));
            dialog.show();
            U();
            return true;
        } catch (Throwable th) {
            fd4.g(th, true);
            this.v0 = null;
            return false;
        }
    }

    public final void u(Runnable runnable) {
        if (runnable != null) {
            this.y0.add(runnable);
        }
    }

    public final boolean v(zeb zebVar, float f, float f2, boolean z) {
        p78 p78Var;
        p78 p78Var2;
        if (zebVar != null) {
            if (!this.X0) {
                if (this.x == null || this.f0 == 0.0f) {
                    x88 currentPeerView = this.o0.getCurrentPeerView();
                    if (currentPeerView != null) {
                        if (!currentPeerView.y0(currentPeerView, ((f - this.w.getX()) - this.o0.getX()) - currentPeerView.getX(), ((f2 - this.w.getY()) - this.o0.getY()) - currentPeerView.getY(), z)) {
                            if (currentPeerView.l2) {
                                return false;
                            }
                        } else {
                            return true;
                        }
                    }
                    if (z) {
                        return false;
                    }
                    if (currentPeerView != null && (p78Var2 = currentPeerView.R1) != null && p78Var2.getVisibility() == 0) {
                        if (f2 > currentPeerView.R1.getY() + currentPeerView.getY() + this.o0.getY() + this.w.getY()) {
                            return true;
                        }
                    }
                    if ((currentPeerView != null && (p78Var = currentPeerView.R1) != null && p78Var.Y0()) || this.u1 != null) {
                        return true;
                    }
                    return hm.Y(zebVar, f, f2, currentPeerView);
                }
                return true;
            }
            return true;
        }
        return false;
    }

    public final x88 w() {
        bfb bfbVar = this.o0;
        if (bfbVar == null) {
            return null;
        }
        return bfbVar.getCurrentPeerView();
    }

    @Override
    public final boolean y() {
        if (this.b && this.s != null) {
            return true;
        }
        return false;
    }

    public final void z() {
        if (this.n0) {
            hm.t1(this.s);
            this.H0 = true;
            this.K0 = false;
            this.V = 0.0f;
            this.W = 0.0f;
            U();
            this.P = 0.0f;
            this.O = 0.0f;
            ifb ifbVar = this.t0;
            ImageReceiver imageReceiver = ifbVar.b;
            if (imageReceiver != null) {
                imageReceiver.v0(true, true);
            }
            ImageReceiver imageReceiver2 = ifbVar.c;
            if (imageReceiver2 != null) {
                imageReceiver2.v0(true, true);
            }
            ifbVar.c = null;
            ifbVar.b = null;
            afb afbVar = this.w;
            if (afbVar != null) {
                afbVar.a(true);
            }
            this.J0.e();
            c40 c40Var = this.G0;
            if (c40Var != null) {
                c40Var.m();
            }
            M();
            if (this.b) {
                hm.B2(this.s);
            } else {
                this.n.removeView(this.s);
            }
            this.s = null;
            q();
            this.n0 = false;
            this.d = false;
            l();
            g88 g88Var = this.o1;
            if (g88Var != null) {
                g88Var.run();
                this.o1 = null;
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
