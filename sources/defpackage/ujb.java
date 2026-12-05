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
public final class ujb implements nt7, yg0 {
    public static boolean A1;
    public static boolean D1;
    public static boolean x1;
    public static TL_stories.StoryItem z1;
    public tjb A0;
    public ie6 B0;
    public mjb C0;
    public SurfaceView D0;
    public je6 E0;
    public boolean F;
    public Uri F0;
    public ValueAnimator G;
    public a40 G0;
    public ValueAnimator H;
    public boolean H0;
    public ValueAnimator I;
    public boolean I0;
    public long J;
    public final co J0;
    public int K;
    public boolean K0;
    public float L;
    public boolean L0;
    public float M;
    public final ArrayList M0;
    public rdb N;
    public boolean N0;
    public float O;
    public fdb O0;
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
    public final gc8 b1;
    public float c0;
    public boolean c1;
    public boolean d0;
    public ieb d1;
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
    public icb n1;
    public kjb o0;
    public gc8 o1;
    public boolean p1;
    public int q0;
    public float q1;
    public WindowManager.LayoutParams r;
    public boolean r0;
    public boolean r1;
    public ijb s;
    public float s0;
    public boolean s1;
    public final rjb t0;
    public long t1;
    public qjb u0;
    public il9 u1;
    public Dialog v0;
    public ValueAnimator v1;
    public jjb w;
    public yg0 w0;
    public boolean w1;
    public zaa x;
    public boolean x0;
    public boolean y;
    public final ArrayList y0;
    public vx z0;
    public static final ArrayList y1 = new ArrayList();
    public static float B1 = 1.0f;
    public static boolean C1 = true;
    public static final LongSparseArray E1 = new LongSparseArray();
    public boolean a = tla.X;
    public boolean b = true;
    public boolean c = false;
    public boolean d = false;
    public boolean e = true;
    public final w73 E = new w73();
    public final RectF U = new RectF();
    public final float[] p0 = new float[2];

    public ujb(e eVar) {
        ?? obj = new Object();
        obj.k = 1.0f;
        this.t0 = obj;
        this.y0 = new ArrayList();
        this.H0 = true;
        this.J0 = new co((int[]) null);
        this.M0 = new ArrayList();
        this.Z0 = false;
        this.b1 = new gc8(this, (byte) 4);
        this.e1 = new LongSparseIntArray();
        new Paint(1);
        this.f = eVar;
    }

    public static boolean B(e97 e97Var) {
        if (z1 != null) {
            if ((e97Var.D == 23 || e97Var.Z4()) && !A1 && z1.messageId == e97Var.f1() && z1.messageType != 3) {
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

    public static CharSequence y(long j, TL_stories.StoryItem storyItem) {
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ujb.C():void");
    }

    public final void D(boolean z) {
        int i;
        Activity X = pl.X(this.f.getContext());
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

    public final void E(int i, Context context, TL_stories.StoryItem storyItem, udb udbVar) {
        if (storyItem != null) {
            this.h = i;
            if (storyItem.dialogId <= 0 || kh7.s1(i).X1(Long.valueOf(storyItem.dialogId)) != null) {
                if (storyItem.dialogId < 0 && kh7.s1(this.h).M0(Long.valueOf(-storyItem.dialogId)) == null) {
                    return;
                }
                ArrayList arrayList = new ArrayList();
                arrayList.add(Long.valueOf(storyItem.dialogId));
                F(i, context, storyItem, arrayList, 0, null, null, udbVar, false);
            }
        }
    }

    public final void F(int i, Context context, TL_stories.StoryItem storyItem, ArrayList arrayList, int i2, fdb fdbVar, TL_stories.PeerStories peerStories, qjb qjbVar, boolean z) {
        boolean z2;
        boolean z3;
        int i3;
        boolean z4;
        boolean z5;
        OnBackInvokedDispatcher findOnBackInvokedDispatcher;
        boolean E12 = pl.E1(context);
        ArrayList arrayList2 = this.y0;
        if (!E12) {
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
        tjb tjbVar = this.A0;
        if (tjbVar != null) {
            tjbVar.setSpeed(1.0f);
        }
        boolean z6 = false;
        if (!pl.Q1() && !this.r1) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.b = z2;
        if (tla.X && z2) {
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
        if (storyItem != null && fdbVar == null && peerStories == null) {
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
        this.O0 = fdbVar;
        this.Q0 = peerStories;
        this.u0 = qjbVar;
        this.R0 = z;
        this.h = i;
        this.X = 0.0f;
        this.Y = 0.0f;
        kjb kjbVar = this.o0;
        if (kjbVar != null) {
            kjbVar.setHorizontalProgressToDismiss(0.0f);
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
        pl.r(this.b1);
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        this.r = layoutParams;
        layoutParams.height = -1;
        layoutParams.format = -3;
        layoutParams.width = -1;
        layoutParams.gravity = 51;
        layoutParams.type = 99;
        layoutParams.softInputMode = 16;
        pl.m(layoutParams);
        this.r.flags = -2147417728;
        this.H0 = false;
        this.c1 = false;
        e Q = LaunchActivity.Q();
        if (this.s == null) {
            this.j0 = new GestureDetector(new ejb(this));
            this.s = new ijb(this, context, Q);
        }
        if (this.w == null) {
            this.w = new jjb(this, context);
            kjb kjbVar2 = new kjb(this, this.h, context, this, this.E);
            this.o0 = kjbVar2;
            kjbVar2.setDelegate(new ljb(this, fdbVar, arrayList, context));
            this.w.addView(this.o0, j0f.e(-1, -1, 1));
            this.z0 = new vx(context);
            if (this.a) {
                SurfaceView surfaceView = new SurfaceView(context);
                this.D0 = surfaceView;
                surfaceView.setZOrderMediaOverlay(false);
                this.D0.setZOrderOnTop(false);
                this.z0.addView(this.D0);
            } else {
                mjb mjbVar = new mjb(this, context);
                this.C0 = mjbVar;
                this.z0.addView(mjbVar);
            }
            je6 je6Var = new je6(context, this.h);
            this.E0 = je6Var;
            je6Var.setVisibility(8);
            this.z0.addView(this.E0);
            ?? view = new View(context);
            Paint paint = new Paint(1);
            view.a = paint;
            view.c = new wqa((Object) view, (byte) 8);
            view.d = new um((View) view);
            view.e = new um((View) view);
            paint.setColor(-1);
            this.d1 = view;
            this.w.addView((View) view, j0f.d(-1, -1.0f, 0, 4.0f, 0.0f, 4.0f, 0.0f));
        }
        je6 je6Var2 = this.E0;
        if (je6Var2 != null) {
            je6Var2.setAccount(this.h);
        }
        pl.D2(this.z0);
        this.s.addView(this.z0);
        SurfaceView surfaceView2 = this.D0;
        if (surfaceView2 != null) {
            surfaceView2.setVisibility(4);
        }
        pl.D2(this.w);
        this.s.addView(this.w);
        this.s.setClipChildren(false);
        if (this.N0) {
            W();
        }
        kjb kjbVar3 = this.o0;
        if (fdbVar != null) {
            kjbVar3.D(this.h, fdbVar.d, fdbVar.h());
        } else {
            int i4 = this.h;
            kjbVar3.B0 = arrayList;
            kjbVar3.z0 = i4;
            kjbVar3.setAdapter(null);
            kjbVar3.setAdapter(kjbVar3.A0);
            kjbVar3.setCurrentItem(i2);
            kjbVar3.D0 = true;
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
        jjb jjbVar = this.w;
        eqa eqaVar = new eqa(this, (byte) 21);
        WeakHashMap weakHashMap = zoc.a;
        roc.i(jjbVar, eqaVar);
        boolean z7 = this.b;
        ijb ijbVar = this.s;
        if (z7) {
            pl.D2(ijbVar);
            this.s.setTag(2131296649, new Object());
            Q.getLayoutContainer().addView(this.s);
            if (!this.c) {
                pl.X2(Q.getParentActivity(), Q.getClassGuid());
            }
        } else {
            ijbVar.setFocusable(false);
            this.w.setFocusable(false);
            this.w.setSystemUiVisibility(1792);
            pl.u3(this.n, this.s, this.r);
            this.n.addView(this.s, this.r);
            if (Build.VERSION.SDK_INT >= 33 && (findOnBackInvokedDispatcher = this.s.findOnBackInvokedDispatcher()) != null) {
                findOnBackInvokedDispatcher.registerOnBackInvokedCallback(0, new hp(this, (byte) 4));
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
            pl.v1(Q.getFragmentView());
        }
    }

    public final void G(Context context, int i, fdb fdbVar, udb udbVar) {
        this.h = nic.t0;
        ArrayList arrayList = new ArrayList();
        arrayList.add(Long.valueOf(fdbVar.d));
        this.P0 = i;
        K(context, null, arrayList, 0, fdbVar, null, udbVar, false);
    }

    public final void H(Context context, long j, qjb qjbVar) {
        ArrayList<TL_stories.StoryItem> arrayList;
        this.h = nic.t0;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(Long.valueOf(j));
        mdb O1 = kh7.s1(this.h).O1();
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
                if (deb.w(i, arrayList.get(i2))) {
                    x.stories.remove(i2);
                    i2--;
                }
                i2++;
            }
            if (arrayList.isEmpty() && !O1.K(j)) {
                O1.g.remove(x);
                O1.h.remove(x);
                rt7.f(i).k(rt7.A5, new Object[0]);
            }
        }
        K(context, null, arrayList2, 0, null, null, qjbVar, false);
    }

    public final void I(Context context, TL_stories.PeerStories peerStories, vp8 vp8Var) {
        ArrayList<TL_stories.StoryItem> arrayList;
        if (peerStories != null && (arrayList = peerStories.stories) != null && !arrayList.isEmpty()) {
            this.h = nic.t0;
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(Long.valueOf(uh3.n(peerStories.peer)));
            K(context, peerStories.stories.get(0), arrayList2, 0, null, peerStories, vp8Var, false);
            return;
        }
        this.y0.clear();
    }

    public final void J(Context context, TL_stories.StoryItem storyItem, udb udbVar) {
        E(nic.t0, context, storyItem, udbVar);
    }

    public final void K(Context context, TL_stories.StoryItem storyItem, ArrayList arrayList, int i, fdb fdbVar, TL_stories.PeerStories peerStories, qjb qjbVar, boolean z) {
        F(nic.t0, context, storyItem, arrayList, i, fdbVar, peerStories, qjbVar, z);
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
        tjb tjbVar = this.A0;
        if (tjbVar != null) {
            tjbVar.release(null);
            this.A0 = null;
        }
        je6 je6Var = this.E0;
        if (je6Var != null) {
            je6Var.e(0L, null);
        }
        ie6 ie6Var = this.B0;
        if (ie6Var != null && !me6.a(ie6Var)) {
            ie6 ie6Var2 = this.B0;
            if (ie6Var2.n) {
                ie6Var2.d();
            } else {
                ie6Var2.h();
            }
        }
        this.B0 = null;
        me6 me6Var = me6.E;
        if (me6Var != null && me6Var.c == this) {
            me6Var.c = null;
            ke6 ke6Var = me6Var.w;
            LaunchActivity launchActivity = me6Var.x;
            if (launchActivity != null) {
                if (launchActivity != null) {
                    launchActivity.a1.remove(ke6Var);
                }
                me6Var.x = null;
            }
            zk8 zk8Var = me6Var.a;
            if (zk8Var != null && zk8Var.f()) {
                zk8 zk8Var2 = me6Var.a;
                if (zk8Var2.c == 0) {
                    me6Var.a = null;
                    me6Var.c(null);
                    zk8Var2.h();
                }
            }
        }
        int i = 0;
        while (true) {
            arrayList = this.M0;
            if (i >= arrayList.size()) {
                break;
            }
            ((tjb) arrayList.get(i)).release(null);
            i++;
        }
        arrayList.clear();
        lm6 lm6Var = kh7.s1(this.h).O1().m;
        for (int i2 = 0; i2 < lm6Var.m(); i2++) {
            ((yqc) lm6Var.n(i2)).b(false);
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
            wqa wqaVar = this.d1.c;
            pl.r(wqaVar);
            wqaVar.run();
        }
        U();
    }

    public final void P(boolean z) {
        wc8 currentPeerView;
        wc8 currentPeerView2;
        vc8 vc8Var;
        tjb tjbVar;
        a40 a40Var;
        if (this.a1 != z) {
            this.a1 = z;
            if (z && !this.f1 && (currentPeerView2 = this.o0.getCurrentPeerView()) != null && (vc8Var = currentPeerView2.I1) != null && !vc8Var.f && vc8Var.b == null) {
                if (!this.l0 && !this.k0 && (a40Var = this.G0) != null && ((tjb) a40Var.c) != null) {
                    currentPeerView2.W0.invalidate();
                    wx0.IMPACT_LIGHT.a();
                }
                a40 a40Var2 = this.G0;
                if (a40Var2 != null && (tjbVar = (tjb) a40Var2.c) != null && !this.l0) {
                    tjbVar.setSeeking(true);
                }
                this.l0 = true;
            }
            U();
            kjb kjbVar = this.o0;
            if (kjbVar != null && (currentPeerView = kjbVar.getCurrentPeerView()) != null) {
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
                Typeface typeface = pl.a;
                if (Build.VERSION.SDK_INT >= 26) {
                    z2 = q1e.a(window.getDecorView().getSystemUiVisibility(), 16);
                } else {
                    z2 = false;
                }
                this.x0 = z2;
            }
            if (this.x0) {
                pl.j3(launchActivity, !z);
            }
        }
    }

    public final void R() {
        xb xbVar;
        bw3 editField;
        wc8 currentPeerView = this.o0.getCurrentPeerView();
        if (currentPeerView != null && currentPeerView.V1 != null && (((xbVar = currentPeerView.V2) == null || xbVar.getVisibility() != 0) && (editField = currentPeerView.V1.getEditField()) != null)) {
            editField.requestFocus();
            pl.G3(editField);
            pl.f3(new gc8(this, (byte) 6), 200L);
            return;
        }
        i();
    }

    public final void S() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ujb.S():void");
    }

    public final void T() {
        boolean z = D1;
        D1 = !z;
        tjb tjbVar = this.A0;
        int i = 0;
        if (tjbVar != null) {
            tjbVar.setAudioEnabled(z, false);
        }
        while (true) {
            ArrayList arrayList = this.M0;
            if (i >= arrayList.size()) {
                break;
            }
            ((tjb) arrayList.get(i)).setAudioEnabled(!D1, true);
            i++;
        }
        wc8 currentPeerView = this.o0.getCurrentPeerView();
        if (currentPeerView != null) {
            currentPeerView.r1.a(D1, true);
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
        tjb tjbVar = this.A0;
        if (tjbVar != null) {
            if (A) {
                tjbVar.pause();
            } else {
                tjbVar.play(B1);
            }
        }
        this.o0.E0 = (this.y || this.H0 || this.I0 || this.a1 || this.f1 || this.f0 != 0.0f || this.j1) ? false : false;
    }

    public final void V() {
        float l = Utilities.l(Math.abs(Math.max(this.Y, this.X) / pl.M(80.0f)));
        if (this.W != l) {
            this.W = l;
            l();
            wc8 currentPeerView = this.o0.getCurrentPeerView();
            if (currentPeerView != null && currentPeerView.r2) {
                currentPeerView.invalidate();
            }
            ie6 ie6Var = this.B0;
            if (ie6Var != null) {
                ie6Var.F((1.0f - this.W) * this.V);
            }
        }
        ijb ijbVar = this.s;
        if (ijbVar != null) {
            ijbVar.invalidate();
        }
    }

    public final void W() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ujb.W():void");
    }

    @Override
    public final void a(boolean z) {
        o(true);
    }

    public final void c(boolean z) {
        boolean z2;
        boolean z3 = e21.a;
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
            je6 je6Var = this.E0;
            if (je6Var != null) {
                je6Var.setSecure(!z2);
            }
            if (this.b) {
                e eVar = this.f;
                if (eVar.getParentActivity() != null) {
                    if (z2) {
                        eVar.getParentActivity().getWindow().clearFlags(8192);
                        pl.h2();
                        return;
                    }
                    eVar.getParentActivity().getWindow().addFlags(8192);
                    pl.h2();
                    return;
                }
                return;
            }
            WindowManager.LayoutParams layoutParams = this.r;
            if (z2) {
                layoutParams.flags &= -8193;
                pl.h2();
            } else {
                layoutParams.flags |= 8192;
                pl.h2();
            }
            try {
                this.n.updateViewLayout(this.s, this.r);
            } catch (Exception e) {
                ef4.g(e, true);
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
        if (i == rt7.C5) {
            if (this.O0 == ((fdb) objArr[0])) {
                x();
                kjb kjbVar = this.o0;
                fdb fdbVar = this.O0;
                kjbVar.D(this.h, fdbVar.d, fdbVar.h());
                zaa zaaVar = this.x;
                if (zaaVar != null) {
                    TL_stories.StoryItem selectedStory = zaaVar.getSelectedStory();
                    ArrayList arrayList2 = new ArrayList();
                    int i4 = 0;
                    while (i3 < this.O0.i.size()) {
                        if (selectedStory != null && selectedStory.id == ((e97) this.O0.i.get(i3)).l.id) {
                            i4 = i3;
                        }
                        arrayList2.add(((e97) this.O0.i.get(i3)).l);
                        i3++;
                    }
                    this.x.b(i4, this.O0.d, arrayList2);
                }
            }
        } else if (i == rt7.A5) {
            qjb qjbVar = this.u0;
            if (qjbVar instanceof udb) {
                udb udbVar = (udb) qjbVar;
                if (udbVar.r && !udbVar.n) {
                    mdb O1 = kh7.s1(this.h).O1();
                    if (udbVar.f) {
                        arrayList = O1.h;
                    } else {
                        arrayList = O1.g;
                    }
                    ArrayList<Long> dialogIds = this.o0.getDialogIds();
                    boolean z = false;
                    for (int i5 = 0; i5 < arrayList.size(); i5++) {
                        long n = uh3.n(((TL_stories.PeerStories) arrayList.get(i5)).peer);
                        if ((!udbVar.h || O1.K(n)) && !dialogIds.contains(Long.valueOf(n))) {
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
            zaa zaaVar2 = this.x;
            if (zaaVar2 != null) {
                ArrayList arrayList3 = zaaVar2.h.H;
                while (i3 < arrayList3.size()) {
                    ((y9a) arrayList3.get(i3)).b();
                    i3++;
                }
            }
        } else {
            int i6 = rt7.e1;
            if (i != i6 && i != rt7.f1) {
                if (i == rt7.B5) {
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
                tjb tjbVar = this.A0;
                if (tjbVar != null) {
                    this.t1 = tjbVar.currentPosition;
                    this.A0.release(null);
                    this.A0 = null;
                    return;
                }
                this.t1 = 0L;
            } else if (!this.s1 && x() != null) {
                x().e1(false);
            }
        }
    }

    @Override
    public final void dismiss() {
        o(true);
    }

    @Override
    public final int e(int i) {
        return mo2.f((((1.0f - this.W) * 0.5f) + 0.5f) * this.V, i, -16777216);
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
            zaa zaaVar = this.x;
            if (zaaVar != null) {
                zaaVar.setKeyboardHeight(i);
            }
        }
    }

    @Override
    public final boolean h() {
        return this.K0;
    }

    public final void i() {
        if (this.I == null) {
            this.k0 = false;
            this.m0 = false;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.a0, 0.0f);
            this.I = ofFloat;
            ofFloat.addUpdateListener(new cjb(this, (byte) 2));
            this.I.addListener(new djb(this, (byte) 1));
            this.I.setDuration(250L);
            this.I.setInterpolator(hb.w);
            this.I.start();
        }
    }

    @Override
    public final c41 j() {
        return null;
    }

    public final void k(boolean z) {
        if (this.v1 == null) {
            if (this.q0 != 0) {
                pl.v1(this.x);
                return;
            }
            float f = 0.0f;
            if (!this.d0 && this.f0 == 0.0f) {
                return;
            }
            this.J0.d();
            if (!z) {
                float f2 = this.f0;
                zaa zaaVar = this.x;
                float f3 = zaaVar.c;
                if (f2 == f3) {
                    float f4 = f3 - 1.0f;
                    this.f0 = f4;
                    zaaVar.setOffset(f4);
                }
            }
            float f5 = this.f0;
            if (z) {
                f = this.x.c;
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(f5, f);
            this.v1 = ofFloat;
            ofFloat.addUpdateListener(new cjb(this, (byte) 3));
            this.v1.addListener(new b8a((byte) 6, this, z));
            ValueAnimator valueAnimator = this.v1;
            if (z) {
                valueAnimator.setDuration(350L);
                this.v1.setInterpolator(j63.h);
            } else {
                valueAnimator.setDuration(350L);
                this.v1.setInterpolator(j63.f);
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
            zaa zaaVar = new zaa(this, this.w.getContext());
            this.x = zaaVar;
            this.w.addView(zaaVar, 0);
        }
        wc8 currentPeerView = this.o0.getCurrentPeerView();
        if (currentPeerView != null) {
            if (this.O0 != null) {
                ArrayList arrayList = new ArrayList();
                for (int i = 0; i < this.O0.i.size(); i++) {
                    arrayList.add(((e97) this.O0.i.get(i)).l);
                }
                this.x.b(currentPeerView.getListPosition(), this.O0.d, arrayList);
                return;
            }
            this.x.b(currentPeerView.getSelectedPosition(), currentPeerView.getCurrentPeer(), currentPeerView.getStoryItems());
        }
    }

    public final void o(boolean z) {
        pl.v1(this.s);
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
        ofFloat.addUpdateListener(new cjb(this, (byte) 0));
        if (!z) {
            this.P = 0.0f;
            this.O = 0.0f;
            rjb rjbVar = this.t0;
            ImageReceiver imageReceiver = rjbVar.b;
            if (imageReceiver != null) {
                imageReceiver.v0(true, true);
            }
            ImageReceiver imageReceiver2 = rjbVar.c;
            if (imageReceiver2 != null) {
                imageReceiver2.v0(true, true);
            }
            rjbVar.c = null;
            rjbVar.b = null;
        } else {
            C();
        }
        pl.f3(new gc8(this, (byte) 2), 16L);
        if (this.c1) {
            this.c1 = false;
        }
    }

    @Override
    public final void p() {
        wc8 currentPeerView;
        boolean z = false;
        if (this.f0 != 0.0f) {
            zaa zaaVar = this.x;
            if (zaaVar.y > 0) {
                pl.v1(zaaVar);
                return;
            }
            raa currentPage = zaaVar.getCurrentPage();
            if (currentPage != null) {
                aaa aaaVar = currentPage.r;
                iaa iaaVar = currentPage.f;
                if (iaaVar != null && iaaVar.a) {
                    iaaVar.a();
                    return;
                } else if (Math.abs(currentPage.c.getTranslationY() - aaaVar.getPaddingTop()) > pl.M(2.0f)) {
                    aaaVar.dispatchTouchEvent(pl.S());
                    aaaVar.C0(0);
                    return;
                }
            }
            k(false);
            return;
        }
        kjb kjbVar = this.o0;
        if (kjbVar != null && (currentPeerView = kjbVar.getCurrentPeerView()) != null) {
            z = currentPeerView.k0();
        }
        if (z) {
            return;
        }
        o(true);
    }

    public final void q() {
        wc8 wc8Var;
        kjb kjbVar = this.o0;
        if (kjbVar != null) {
            ArrayList arrayList = kjbVar.Q0;
            for (int i = 0; i < kjbVar.getChildCount(); i++) {
                View childAt = kjbVar.getChildAt(i);
                if ((childAt instanceof geb) && (wc8Var = ((geb) childAt).a) != null && !wc8Var.O3) {
                    wc8Var.O3 = true;
                    pb8 pb8Var = wc8Var.V1;
                    if (pb8Var != null) {
                        pb8Var.f1();
                    }
                }
            }
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                wc8 wc8Var2 = (wc8) arrayList.get(i2);
                if (!wc8Var2.O3) {
                    wc8Var2.O3 = true;
                    pb8 pb8Var2 = wc8Var2.V1;
                    if (pb8Var2 != null) {
                        pb8Var2.f1();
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
        wc8 currentPeerView = this.o0.getCurrentPeerView();
        if (currentPeerView != null) {
            vc8 vc8Var = currentPeerView.I1;
            if (!vc8Var.h() && vc8Var.e) {
                currentPeerView.Z0(true);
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
            dialog.setOnDismissListener(new rg8(this, (byte) 11));
            dialog.show();
            U();
            return true;
        } catch (Throwable th) {
            ef4.g(th, true);
            this.v0 = null;
            return false;
        }
    }

    public final void u(Runnable runnable) {
        if (runnable != null) {
            this.y0.add(runnable);
        }
    }

    public final boolean v(ijb ijbVar, float f, float f2, boolean z) {
        pb8 pb8Var;
        pb8 pb8Var2;
        if (ijbVar != null) {
            if (!this.X0) {
                if (this.x == null || this.f0 == 0.0f) {
                    wc8 currentPeerView = this.o0.getCurrentPeerView();
                    if (currentPeerView != null) {
                        if (!currentPeerView.A0(currentPeerView, ((f - this.w.getX()) - this.o0.getX()) - currentPeerView.getX(), ((f2 - this.w.getY()) - this.o0.getY()) - currentPeerView.getY(), z)) {
                            if (currentPeerView.p2) {
                                return false;
                            }
                        } else {
                            return true;
                        }
                    }
                    if (z) {
                        return false;
                    }
                    if (currentPeerView != null && (pb8Var2 = currentPeerView.V1) != null && pb8Var2.getVisibility() == 0) {
                        if (f2 > currentPeerView.V1.getY() + currentPeerView.getY() + this.o0.getY() + this.w.getY()) {
                            return true;
                        }
                    }
                    if ((currentPeerView != null && (pb8Var = currentPeerView.V1) != null && pb8Var.W0()) || this.u1 != null) {
                        return true;
                    }
                    return pl.Z(ijbVar, f, f2, currentPeerView);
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

    public final wc8 x() {
        kjb kjbVar = this.o0;
        if (kjbVar == null) {
            return null;
        }
        return kjbVar.getCurrentPeerView();
    }

    public final void z() {
        if (this.n0) {
            pl.v1(this.s);
            this.H0 = true;
            this.K0 = false;
            this.V = 0.0f;
            this.W = 0.0f;
            U();
            this.P = 0.0f;
            this.O = 0.0f;
            rjb rjbVar = this.t0;
            ImageReceiver imageReceiver = rjbVar.b;
            if (imageReceiver != null) {
                imageReceiver.v0(true, true);
            }
            ImageReceiver imageReceiver2 = rjbVar.c;
            if (imageReceiver2 != null) {
                imageReceiver2.v0(true, true);
            }
            rjbVar.c = null;
            rjbVar.b = null;
            jjb jjbVar = this.w;
            if (jjbVar != null) {
                jjbVar.a(true);
            }
            this.J0.e();
            a40 a40Var = this.G0;
            if (a40Var != null) {
                a40Var.m();
            }
            M();
            if (this.b) {
                pl.D2(this.s);
            } else {
                this.n.removeView(this.s);
            }
            this.s = null;
            q();
            this.n0 = false;
            this.d = false;
            l();
            gc8 gc8Var = this.o1;
            if (gc8Var != null) {
                gc8Var.run();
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
