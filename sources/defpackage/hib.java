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
public final class hib implements as7, yg0 {
    public static boolean A1;
    public static boolean D1;
    public static boolean x1;
    public static TL_stories.StoryItem z1;
    public gib A0;
    public yd6 B0;
    public zhb C0;
    public SurfaceView D0;
    public zd6 E0;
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
    public ccb N;
    public boolean N0;
    public float O;
    public qbb O0;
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
    public final wa8 b1;
    public float c0;
    public boolean c1;
    public boolean d0;
    public tcb d1;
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
    public jcb n1;
    public xhb o0;
    public wa8 o1;
    public boolean p1;
    public int q0;
    public float q1;
    public WindowManager.LayoutParams r;
    public boolean r0;
    public boolean r1;
    public vhb s;
    public float s0;
    public boolean s1;
    public final eib t0;
    public long t1;
    public dib u0;
    public ck9 u1;
    public Dialog v0;
    public ValueAnimator v1;
    public whb w;
    public yg0 w0;
    public boolean w1;
    public r9a x;
    public boolean x0;
    public boolean y;
    public final ArrayList y0;
    public vx z0;
    public static final ArrayList y1 = new ArrayList();
    public static float B1 = 1.0f;
    public static boolean C1 = true;
    public static final LongSparseArray E1 = new LongSparseArray();
    public boolean a = mka.X;
    public boolean b = true;
    public boolean c = false;
    public boolean d = false;
    public boolean e = true;
    public final x73 E = new x73();
    public final RectF U = new RectF();
    public final float[] p0 = new float[2];

    public hib(e eVar) {
        ?? obj = new Object();
        obj.k = 1.0f;
        this.t0 = obj;
        this.y0 = new ArrayList();
        this.H0 = true;
        this.J0 = new co((int[]) null);
        this.M0 = new ArrayList();
        this.Z0 = false;
        this.b1 = new wa8(this, (byte) 4);
        this.e1 = new LongSparseIntArray();
        new Paint(1);
        this.f = eVar;
    }

    public static boolean B(u87 u87Var) {
        if (z1 != null) {
            if ((u87Var.D == 23 || u87Var.Z4()) && !A1 && z1.messageId == u87Var.f1() && z1.messageType != 3) {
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hib.C():void");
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

    public final void E(int i, Context context, TL_stories.StoryItem storyItem, fcb fcbVar) {
        if (storyItem != null) {
            this.h = i;
            if (storyItem.dialogId <= 0 || ah7.s1(i).X1(Long.valueOf(storyItem.dialogId)) != null) {
                if (storyItem.dialogId < 0 && ah7.s1(this.h).M0(Long.valueOf(-storyItem.dialogId)) == null) {
                    return;
                }
                ArrayList arrayList = new ArrayList();
                arrayList.add(Long.valueOf(storyItem.dialogId));
                F(i, context, storyItem, arrayList, 0, null, null, fcbVar, false);
            }
        }
    }

    public final void F(int i, Context context, TL_stories.StoryItem storyItem, ArrayList arrayList, int i2, qbb qbbVar, TL_stories.PeerStories peerStories, dib dibVar, boolean z) {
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
        gib gibVar = this.A0;
        if (gibVar != null) {
            gibVar.setSpeed(1.0f);
        }
        boolean z6 = false;
        if (!pl.Q1() && !this.r1) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.b = z2;
        if (mka.X && z2) {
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
        if (storyItem != null && qbbVar == null && peerStories == null) {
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
        this.O0 = qbbVar;
        this.Q0 = peerStories;
        this.u0 = dibVar;
        this.R0 = z;
        this.h = i;
        this.X = 0.0f;
        this.Y = 0.0f;
        xhb xhbVar = this.o0;
        if (xhbVar != null) {
            xhbVar.setHorizontalProgressToDismiss(0.0f);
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
            this.j0 = new GestureDetector(new rhb(this));
            this.s = new vhb(this, context, Q);
        }
        if (this.w == null) {
            this.w = new whb(this, context);
            xhb xhbVar2 = new xhb(this, this.h, context, this, this.E);
            this.o0 = xhbVar2;
            xhbVar2.setDelegate(new yhb(this, qbbVar, arrayList, context));
            this.w.addView(this.o0, sye.e(-1, -1, 1));
            this.z0 = new vx(context);
            if (this.a) {
                SurfaceView surfaceView = new SurfaceView(context);
                this.D0 = surfaceView;
                surfaceView.setZOrderMediaOverlay(false);
                this.D0.setZOrderOnTop(false);
                this.z0.addView(this.D0);
            } else {
                zhb zhbVar = new zhb(this, context);
                this.C0 = zhbVar;
                this.z0.addView(zhbVar);
            }
            zd6 zd6Var = new zd6(context, this.h);
            this.E0 = zd6Var;
            zd6Var.setVisibility(8);
            this.z0.addView(this.E0);
            ?? view = new View(context);
            Paint paint = new Paint(1);
            view.a = paint;
            view.c = new ppa((Object) view, (byte) 8);
            view.d = new um((View) view);
            view.e = new um((View) view);
            paint.setColor(-1);
            this.d1 = view;
            this.w.addView((View) view, sye.d(-1, -1.0f, 0, 4.0f, 0.0f, 4.0f, 0.0f));
        }
        zd6 zd6Var2 = this.E0;
        if (zd6Var2 != null) {
            zd6Var2.setAccount(this.h);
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
        xhb xhbVar3 = this.o0;
        if (qbbVar != null) {
            xhbVar3.D(this.h, qbbVar.d, qbbVar.h());
        } else {
            int i4 = this.h;
            xhbVar3.B0 = arrayList;
            xhbVar3.z0 = i4;
            xhbVar3.setAdapter(null);
            xhbVar3.setAdapter(xhbVar3.A0);
            xhbVar3.setCurrentItem(i2);
            xhbVar3.D0 = true;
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
        whb whbVar = this.w;
        xoa xoaVar = new xoa(this, (byte) 21);
        WeakHashMap weakHashMap = knc.a;
        cnc.i(whbVar, xoaVar);
        boolean z7 = this.b;
        vhb vhbVar = this.s;
        if (z7) {
            pl.D2(vhbVar);
            this.s.setTag(2131296649, new Object());
            Q.getLayoutContainer().addView(this.s);
            if (!this.c) {
                pl.X2(Q.getParentActivity(), Q.getClassGuid());
            }
        } else {
            vhbVar.setFocusable(false);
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

    public final void G(Context context, int i, qbb qbbVar, fcb fcbVar) {
        this.h = ygc.t0;
        ArrayList arrayList = new ArrayList();
        arrayList.add(Long.valueOf(qbbVar.d));
        this.P0 = i;
        K(context, null, arrayList, 0, qbbVar, null, fcbVar, false);
    }

    public final void H(Context context, long j, dib dibVar) {
        ArrayList<TL_stories.StoryItem> arrayList;
        this.h = ygc.t0;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(Long.valueOf(j));
        xbb O1 = ah7.s1(this.h).O1();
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
                if (ocb.w(i, arrayList.get(i2))) {
                    x.stories.remove(i2);
                    i2--;
                }
                i2++;
            }
            if (arrayList.isEmpty() && !O1.K(j)) {
                O1.g.remove(x);
                O1.h.remove(x);
                es7.f(i).k(es7.y5, new Object[0]);
            }
        }
        K(context, null, arrayList2, 0, null, null, dibVar, false);
    }

    public final void I(Context context, TL_stories.PeerStories peerStories, yt8 yt8Var) {
        ArrayList<TL_stories.StoryItem> arrayList;
        if (peerStories != null && (arrayList = peerStories.stories) != null && !arrayList.isEmpty()) {
            this.h = ygc.t0;
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(Long.valueOf(vh3.n(peerStories.peer)));
            K(context, peerStories.stories.get(0), arrayList2, 0, null, peerStories, yt8Var, false);
            return;
        }
        this.y0.clear();
    }

    public final void J(Context context, TL_stories.StoryItem storyItem, fcb fcbVar) {
        E(ygc.t0, context, storyItem, fcbVar);
    }

    public final void K(Context context, TL_stories.StoryItem storyItem, ArrayList arrayList, int i, qbb qbbVar, TL_stories.PeerStories peerStories, dib dibVar, boolean z) {
        F(ygc.t0, context, storyItem, arrayList, i, qbbVar, peerStories, dibVar, z);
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
        gib gibVar = this.A0;
        if (gibVar != null) {
            gibVar.release(null);
            this.A0 = null;
        }
        zd6 zd6Var = this.E0;
        if (zd6Var != null) {
            zd6Var.e(0L, null);
        }
        yd6 yd6Var = this.B0;
        if (yd6Var != null && !ce6.a(yd6Var)) {
            yd6 yd6Var2 = this.B0;
            if (yd6Var2.n) {
                yd6Var2.d();
            } else {
                yd6Var2.h();
            }
        }
        this.B0 = null;
        ce6 ce6Var = ce6.E;
        if (ce6Var != null && ce6Var.c == this) {
            ce6Var.c = null;
            ae6 ae6Var = ce6Var.w;
            LaunchActivity launchActivity = ce6Var.x;
            if (launchActivity != null) {
                if (launchActivity != null) {
                    launchActivity.a1.remove(ae6Var);
                }
                ce6Var.x = null;
            }
            sj8 sj8Var = ce6Var.a;
            if (sj8Var != null && sj8Var.f()) {
                sj8 sj8Var2 = ce6Var.a;
                if (sj8Var2.c == 0) {
                    ce6Var.a = null;
                    ce6Var.c(null);
                    sj8Var2.h();
                }
            }
        }
        int i = 0;
        while (true) {
            arrayList = this.M0;
            if (i >= arrayList.size()) {
                break;
            }
            ((gib) arrayList.get(i)).release(null);
            i++;
        }
        arrayList.clear();
        bm6 bm6Var = ah7.s1(this.h).O1().m;
        for (int i2 = 0; i2 < bm6Var.m(); i2++) {
            ((jpc) bm6Var.n(i2)).b(false);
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
            ppa ppaVar = this.d1.c;
            pl.r(ppaVar);
            ppaVar.run();
        }
        U();
    }

    public final void P(boolean z) {
        ob8 currentPeerView;
        ob8 currentPeerView2;
        nb8 nb8Var;
        gib gibVar;
        a40 a40Var;
        if (this.a1 != z) {
            this.a1 = z;
            if (z && !this.f1 && (currentPeerView2 = this.o0.getCurrentPeerView()) != null && (nb8Var = currentPeerView2.I1) != null && !nb8Var.f && nb8Var.b == null) {
                if (!this.l0 && !this.k0 && (a40Var = this.G0) != null && ((gib) a40Var.c) != null) {
                    currentPeerView2.W0.invalidate();
                    wx0.IMPACT_LIGHT.a();
                }
                a40 a40Var2 = this.G0;
                if (a40Var2 != null && (gibVar = (gib) a40Var2.c) != null && !this.l0) {
                    gibVar.setSeeking(true);
                }
                this.l0 = true;
            }
            U();
            xhb xhbVar = this.o0;
            if (xhbVar != null && (currentPeerView = xhbVar.getCurrentPeerView()) != null) {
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
                    z2 = a0e.a(window.getDecorView().getSystemUiVisibility(), 16);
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
        aw3 editField;
        ob8 currentPeerView = this.o0.getCurrentPeerView();
        if (currentPeerView != null && currentPeerView.V1 != null && (((xbVar = currentPeerView.V2) == null || xbVar.getVisibility() != 0) && (editField = currentPeerView.V1.getEditField()) != null)) {
            editField.requestFocus();
            pl.G3(editField);
            pl.f3(new wa8(this, (byte) 6), 200L);
            return;
        }
        h();
    }

    public final void S() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hib.S():void");
    }

    public final void T() {
        boolean z = D1;
        D1 = !z;
        gib gibVar = this.A0;
        int i = 0;
        if (gibVar != null) {
            gibVar.setAudioEnabled(z, false);
        }
        while (true) {
            ArrayList arrayList = this.M0;
            if (i >= arrayList.size()) {
                break;
            }
            ((gib) arrayList.get(i)).setAudioEnabled(!D1, true);
            i++;
        }
        ob8 currentPeerView = this.o0.getCurrentPeerView();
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
        gib gibVar = this.A0;
        if (gibVar != null) {
            if (A) {
                gibVar.pause();
            } else {
                gibVar.play(B1);
            }
        }
        this.o0.E0 = (this.y || this.H0 || this.I0 || this.a1 || this.f1 || this.f0 != 0.0f || this.j1) ? false : false;
    }

    public final void V() {
        float l = Utilities.l(Math.abs(Math.max(this.Y, this.X) / pl.M(80.0f)));
        if (this.W != l) {
            this.W = l;
            l();
            ob8 currentPeerView = this.o0.getCurrentPeerView();
            if (currentPeerView != null && currentPeerView.r2) {
                currentPeerView.invalidate();
            }
            yd6 yd6Var = this.B0;
            if (yd6Var != null) {
                yd6Var.F((1.0f - this.W) * this.V);
            }
        }
        vhb vhbVar = this.s;
        if (vhbVar != null) {
            vhbVar.invalidate();
        }
    }

    public final void W() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hib.W():void");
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
            zd6 zd6Var = this.E0;
            if (zd6Var != null) {
                zd6Var.setSecure(!z2);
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
                ve4.g(e, true);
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
        if (i == es7.A5) {
            if (this.O0 == ((qbb) objArr[0])) {
                x();
                xhb xhbVar = this.o0;
                qbb qbbVar = this.O0;
                xhbVar.D(this.h, qbbVar.d, qbbVar.h());
                r9a r9aVar = this.x;
                if (r9aVar != null) {
                    TL_stories.StoryItem selectedStory = r9aVar.getSelectedStory();
                    ArrayList arrayList2 = new ArrayList();
                    int i4 = 0;
                    while (i3 < this.O0.i.size()) {
                        if (selectedStory != null && selectedStory.id == ((u87) this.O0.i.get(i3)).l.id) {
                            i4 = i3;
                        }
                        arrayList2.add(((u87) this.O0.i.get(i3)).l);
                        i3++;
                    }
                    this.x.b(i4, this.O0.d, arrayList2);
                }
            }
        } else if (i == es7.y5) {
            dib dibVar = this.u0;
            if (dibVar instanceof fcb) {
                fcb fcbVar = (fcb) dibVar;
                if (fcbVar.r && !fcbVar.n) {
                    xbb O1 = ah7.s1(this.h).O1();
                    if (fcbVar.f) {
                        arrayList = O1.h;
                    } else {
                        arrayList = O1.g;
                    }
                    ArrayList<Long> dialogIds = this.o0.getDialogIds();
                    boolean z = false;
                    for (int i5 = 0; i5 < arrayList.size(); i5++) {
                        long n = vh3.n(((TL_stories.PeerStories) arrayList.get(i5)).peer);
                        if ((!fcbVar.h || O1.K(n)) && !dialogIds.contains(Long.valueOf(n))) {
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
            r9a r9aVar2 = this.x;
            if (r9aVar2 != null) {
                ArrayList arrayList3 = r9aVar2.h.H;
                while (i3 < arrayList3.size()) {
                    ((r8a) arrayList3.get(i3)).b();
                    i3++;
                }
            }
        } else {
            int i6 = es7.c1;
            if (i != i6 && i != es7.d1) {
                if (i == es7.z5) {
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
                gib gibVar = this.A0;
                if (gibVar != null) {
                    this.t1 = gibVar.currentPosition;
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
            r9a r9aVar = this.x;
            if (r9aVar != null) {
                r9aVar.setKeyboardHeight(i);
            }
        }
    }

    public final void h() {
        if (this.I == null) {
            this.k0 = false;
            this.m0 = false;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.a0, 0.0f);
            this.I = ofFloat;
            ofFloat.addUpdateListener(new phb(this, (byte) 2));
            this.I.addListener(new qhb(this, (byte) 1));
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
                r9a r9aVar = this.x;
                float f3 = r9aVar.c;
                if (f2 == f3) {
                    float f4 = f3 - 1.0f;
                    this.f0 = f4;
                    r9aVar.setOffset(f4);
                }
            }
            float f5 = this.f0;
            if (z) {
                f = this.x.c;
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(f5, f);
            this.v1 = ofFloat;
            ofFloat.addUpdateListener(new phb(this, (byte) 3));
            this.v1.addListener(new t6a((byte) 6, this, z));
            ValueAnimator valueAnimator = this.v1;
            if (z) {
                valueAnimator.setDuration(350L);
                this.v1.setInterpolator(k63.h);
            } else {
                valueAnimator.setDuration(350L);
                this.v1.setInterpolator(k63.f);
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
            r9a r9aVar = new r9a(this, this.w.getContext());
            this.x = r9aVar;
            this.w.addView(r9aVar, 0);
        }
        ob8 currentPeerView = this.o0.getCurrentPeerView();
        if (currentPeerView != null) {
            if (this.O0 != null) {
                ArrayList arrayList = new ArrayList();
                for (int i = 0; i < this.O0.i.size(); i++) {
                    arrayList.add(((u87) this.O0.i.get(i)).l);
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
        ofFloat.addUpdateListener(new phb(this, (byte) 0));
        if (!z) {
            this.P = 0.0f;
            this.O = 0.0f;
            eib eibVar = this.t0;
            ImageReceiver imageReceiver = eibVar.b;
            if (imageReceiver != null) {
                imageReceiver.v0(true, true);
            }
            ImageReceiver imageReceiver2 = eibVar.c;
            if (imageReceiver2 != null) {
                imageReceiver2.v0(true, true);
            }
            eibVar.c = null;
            eibVar.b = null;
        } else {
            C();
        }
        pl.f3(new wa8(this, (byte) 2), 16L);
        if (this.c1) {
            this.c1 = false;
        }
    }

    @Override
    public final void p() {
        ob8 currentPeerView;
        boolean z = false;
        if (this.f0 != 0.0f) {
            r9a r9aVar = this.x;
            if (r9aVar.y > 0) {
                pl.v1(r9aVar);
                return;
            }
            k9a currentPage = r9aVar.getCurrentPage();
            if (currentPage != null) {
                t8a t8aVar = currentPage.r;
                b9a b9aVar = currentPage.f;
                if (b9aVar != null && b9aVar.a) {
                    b9aVar.a();
                    return;
                } else if (Math.abs(currentPage.c.getTranslationY() - t8aVar.getPaddingTop()) > pl.M(2.0f)) {
                    t8aVar.dispatchTouchEvent(pl.S());
                    t8aVar.C0(0);
                    return;
                }
            }
            k(false);
            return;
        }
        xhb xhbVar = this.o0;
        if (xhbVar != null && (currentPeerView = xhbVar.getCurrentPeerView()) != null) {
            z = currentPeerView.k0();
        }
        if (z) {
            return;
        }
        o(true);
    }

    public final void q() {
        ob8 ob8Var;
        xhb xhbVar = this.o0;
        if (xhbVar != null) {
            ArrayList arrayList = xhbVar.Q0;
            for (int i = 0; i < xhbVar.getChildCount(); i++) {
                View childAt = xhbVar.getChildAt(i);
                if ((childAt instanceof rcb) && (ob8Var = ((rcb) childAt).a) != null && !ob8Var.O3) {
                    ob8Var.O3 = true;
                    ga8 ga8Var = ob8Var.V1;
                    if (ga8Var != null) {
                        ga8Var.f1();
                    }
                }
            }
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                ob8 ob8Var2 = (ob8) arrayList.get(i2);
                if (!ob8Var2.O3) {
                    ob8Var2.O3 = true;
                    ga8 ga8Var2 = ob8Var2.V1;
                    if (ga8Var2 != null) {
                        ga8Var2.f1();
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
        ob8 currentPeerView = this.o0.getCurrentPeerView();
        if (currentPeerView != null) {
            nb8 nb8Var = currentPeerView.I1;
            if (!nb8Var.h() && nb8Var.e) {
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
            dialog.setOnDismissListener(new jf8(this, (byte) 11));
            dialog.show();
            U();
            return true;
        } catch (Throwable th) {
            ve4.g(th, true);
            this.v0 = null;
            return false;
        }
    }

    public final void u(Runnable runnable) {
        if (runnable != null) {
            this.y0.add(runnable);
        }
    }

    public final boolean v(vhb vhbVar, float f, float f2, boolean z) {
        ga8 ga8Var;
        ga8 ga8Var2;
        if (vhbVar != null) {
            if (!this.X0) {
                if (this.x == null || this.f0 == 0.0f) {
                    ob8 currentPeerView = this.o0.getCurrentPeerView();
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
                    if (currentPeerView != null && (ga8Var2 = currentPeerView.V1) != null && ga8Var2.getVisibility() == 0) {
                        if (f2 > currentPeerView.V1.getY() + currentPeerView.getY() + this.o0.getY() + this.w.getY()) {
                            return true;
                        }
                    }
                    if ((currentPeerView != null && (ga8Var = currentPeerView.V1) != null && ga8Var.W0()) || this.u1 != null) {
                        return true;
                    }
                    return pl.Z(vhbVar, f, f2, currentPeerView);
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

    public final ob8 x() {
        xhb xhbVar = this.o0;
        if (xhbVar == null) {
            return null;
        }
        return xhbVar.getCurrentPeerView();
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
            eib eibVar = this.t0;
            ImageReceiver imageReceiver = eibVar.b;
            if (imageReceiver != null) {
                imageReceiver.v0(true, true);
            }
            ImageReceiver imageReceiver2 = eibVar.c;
            if (imageReceiver2 != null) {
                imageReceiver2.v0(true, true);
            }
            eibVar.c = null;
            eibVar.b = null;
            whb whbVar = this.w;
            if (whbVar != null) {
                whbVar.a(true);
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
            wa8 wa8Var = this.o1;
            if (wa8Var != null) {
                wa8Var.run();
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
