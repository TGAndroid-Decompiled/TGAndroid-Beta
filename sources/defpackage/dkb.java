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
public final class dkb implements ut7, dh0 {
    public static boolean A1;
    public static boolean D1;
    public static boolean x1;
    public static TL_stories.StoryItem z1;
    public ckb A0;
    public ne6 B0;
    public vjb C0;
    public SurfaceView D0;
    public oe6 E0;
    public boolean F;
    public Uri F0;
    public ValueAnimator G;
    public f40 G0;
    public ValueAnimator H;
    public boolean H0;
    public ValueAnimator I;
    public boolean I0;
    public long J;
    public final io J0;
    public int K;
    public boolean K0;
    public float L;
    public boolean L0;
    public float M;
    public final ArrayList M0;
    public aeb N;
    public boolean N0;
    public float O;
    public odb O0;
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
    public final nc8 b1;
    public float c0;
    public boolean c1;
    public boolean d0;
    public reb d1;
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
    public rcb n1;
    public tjb o0;
    public nc8 o1;
    public boolean p1;
    public int q0;
    public float q1;
    public WindowManager.LayoutParams r;
    public boolean r0;
    public boolean r1;
    public rjb s;
    public float s0;
    public boolean s1;
    public final akb t0;
    public long t1;
    public zjb u0;
    public tl9 u1;
    public Dialog v0;
    public ValueAnimator v1;
    public sjb w;
    public dh0 w0;
    public boolean w1;
    public kba x;
    public boolean x0;
    public boolean y;
    public final ArrayList y0;
    public ay z0;
    public static final ArrayList y1 = new ArrayList();
    public static float B1 = 1.0f;
    public static boolean C1 = true;
    public static final LongSparseArray E1 = new LongSparseArray();
    public boolean a = fma.X;
    public boolean b = true;
    public boolean c = false;
    public boolean d = false;
    public boolean e = true;
    public final b83 E = new b83();
    public final RectF U = new RectF();
    public final float[] p0 = new float[2];

    public dkb(e eVar) {
        ?? obj = new Object();
        obj.k = 1.0f;
        this.t0 = obj;
        this.y0 = new ArrayList();
        this.H0 = true;
        this.J0 = new io((int[]) null);
        this.M0 = new ArrayList();
        this.Z0 = false;
        this.b1 = new nc8(this, (byte) 4);
        this.e1 = new LongSparseIntArray();
        new Paint(1);
        this.f = eVar;
    }

    public static boolean B(k97 k97Var) {
        if (z1 != null) {
            if ((k97Var.D == 23 || k97Var.Z4()) && !A1 && z1.messageId == k97Var.f1() && z1.messageType != 3) {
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dkb.C():void");
    }

    public final void D(boolean z) {
        int i;
        Activity X = ul.X(this.f.getContext());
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

    public final void E(int i, Context context, TL_stories.StoryItem storyItem, deb debVar) {
        if (storyItem != null) {
            this.h = i;
            if (storyItem.dialogId <= 0 || qh7.s1(i).X1(Long.valueOf(storyItem.dialogId)) != null) {
                if (storyItem.dialogId < 0 && qh7.s1(this.h).M0(Long.valueOf(-storyItem.dialogId)) == null) {
                    return;
                }
                ArrayList arrayList = new ArrayList();
                arrayList.add(Long.valueOf(storyItem.dialogId));
                F(i, context, storyItem, arrayList, 0, null, null, debVar, false);
            }
        }
    }

    public final void F(int i, Context context, TL_stories.StoryItem storyItem, ArrayList arrayList, int i2, odb odbVar, TL_stories.PeerStories peerStories, zjb zjbVar, boolean z) {
        boolean z2;
        boolean z3;
        int i3;
        boolean z4;
        boolean z5;
        OnBackInvokedDispatcher findOnBackInvokedDispatcher;
        boolean E12 = ul.E1(context);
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
        ckb ckbVar = this.A0;
        if (ckbVar != null) {
            ckbVar.setSpeed(1.0f);
        }
        boolean z6 = false;
        if (!ul.Q1() && !this.r1) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.b = z2;
        if (fma.X && z2) {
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
        if (storyItem != null && odbVar == null && peerStories == null) {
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
        this.O0 = odbVar;
        this.Q0 = peerStories;
        this.u0 = zjbVar;
        this.R0 = z;
        this.h = i;
        this.X = 0.0f;
        this.Y = 0.0f;
        tjb tjbVar = this.o0;
        if (tjbVar != null) {
            tjbVar.setHorizontalProgressToDismiss(0.0f);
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
        ul.r(this.b1);
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        this.r = layoutParams;
        layoutParams.height = -1;
        layoutParams.format = -3;
        layoutParams.width = -1;
        layoutParams.gravity = 51;
        layoutParams.type = 99;
        layoutParams.softInputMode = 16;
        ul.m(layoutParams);
        this.r.flags = -2147417728;
        this.H0 = false;
        this.c1 = false;
        e Q = LaunchActivity.Q();
        if (this.s == null) {
            this.j0 = new GestureDetector(new njb(this));
            this.s = new rjb(this, context, Q);
        }
        if (this.w == null) {
            this.w = new sjb(this, context);
            tjb tjbVar2 = new tjb(this, this.h, context, this, this.E);
            this.o0 = tjbVar2;
            tjbVar2.setDelegate(new ujb(this, odbVar, arrayList, context));
            this.w.addView(this.o0, n0f.e(-1, -1, 1));
            this.z0 = new ay(context);
            if (this.a) {
                SurfaceView surfaceView = new SurfaceView(context);
                this.D0 = surfaceView;
                surfaceView.setZOrderMediaOverlay(false);
                this.D0.setZOrderOnTop(false);
                this.z0.addView(this.D0);
            } else {
                vjb vjbVar = new vjb(this, context);
                this.C0 = vjbVar;
                this.z0.addView(vjbVar);
            }
            oe6 oe6Var = new oe6(context, this.h);
            this.E0 = oe6Var;
            oe6Var.setVisibility(8);
            this.z0.addView(this.E0);
            ?? view = new View(context);
            Paint paint = new Paint(1);
            view.a = paint;
            view.c = new jra((Object) view, (byte) 7);
            view.d = new zm((View) view);
            view.e = new zm((View) view);
            paint.setColor(-1);
            this.d1 = view;
            this.w.addView((View) view, n0f.d(-1, -1.0f, 0, 4.0f, 0.0f, 4.0f, 0.0f));
        }
        oe6 oe6Var2 = this.E0;
        if (oe6Var2 != null) {
            oe6Var2.setAccount(this.h);
        }
        ul.D2(this.z0);
        this.s.addView(this.z0);
        SurfaceView surfaceView2 = this.D0;
        if (surfaceView2 != null) {
            surfaceView2.setVisibility(4);
        }
        ul.D2(this.w);
        this.s.addView(this.w);
        this.s.setClipChildren(false);
        if (this.N0) {
            W();
        }
        tjb tjbVar3 = this.o0;
        if (odbVar != null) {
            tjbVar3.D(this.h, odbVar.d, odbVar.h());
        } else {
            int i4 = this.h;
            tjbVar3.B0 = arrayList;
            tjbVar3.z0 = i4;
            tjbVar3.setAdapter(null);
            tjbVar3.setAdapter(tjbVar3.A0);
            tjbVar3.setCurrentItem(i2);
            tjbVar3.D0 = true;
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
        sjb sjbVar = this.w;
        rqa rqaVar = new rqa(this, (byte) 21);
        WeakHashMap weakHashMap = gpc.a;
        yoc.i(sjbVar, rqaVar);
        boolean z7 = this.b;
        rjb rjbVar = this.s;
        if (z7) {
            ul.D2(rjbVar);
            this.s.setTag(2131296649, new Object());
            Q.getLayoutContainer().addView(this.s);
            if (!this.c) {
                ul.X2(Q.getParentActivity(), Q.getClassGuid());
            }
        } else {
            rjbVar.setFocusable(false);
            this.w.setFocusable(false);
            this.w.setSystemUiVisibility(1792);
            ul.u3(this.n, this.s, this.r);
            this.n.addView(this.s, this.r);
            if (Build.VERSION.SDK_INT >= 33 && (findOnBackInvokedDispatcher = this.s.findOnBackInvokedDispatcher()) != null) {
                findOnBackInvokedDispatcher.registerOnBackInvokedCallback(0, new mp(this, (byte) 4));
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
            ul.v1(Q.getFragmentView());
        }
    }

    public final void G(Context context, int i, odb odbVar, deb debVar) {
        this.h = uic.t0;
        ArrayList arrayList = new ArrayList();
        arrayList.add(Long.valueOf(odbVar.d));
        this.P0 = i;
        K(context, null, arrayList, 0, odbVar, null, debVar, false);
    }

    public final void H(Context context, long j, zjb zjbVar) {
        ArrayList<TL_stories.StoryItem> arrayList;
        this.h = uic.t0;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(Long.valueOf(j));
        vdb O1 = qh7.s1(this.h).O1();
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
                if (meb.w(i, arrayList.get(i2))) {
                    x.stories.remove(i2);
                    i2--;
                }
                i2++;
            }
            if (arrayList.isEmpty() && !O1.K(j)) {
                O1.g.remove(x);
                O1.h.remove(x);
                yt7.f(i).k(yt7.A5, new Object[0]);
            }
        }
        K(context, null, arrayList2, 0, null, null, zjbVar, false);
    }

    public final void I(Context context, TL_stories.PeerStories peerStories, cp8 cp8Var) {
        ArrayList<TL_stories.StoryItem> arrayList;
        if (peerStories != null && (arrayList = peerStories.stories) != null && !arrayList.isEmpty()) {
            this.h = uic.t0;
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(Long.valueOf(ai3.n(peerStories.peer)));
            K(context, peerStories.stories.get(0), arrayList2, 0, null, peerStories, cp8Var, false);
            return;
        }
        this.y0.clear();
    }

    public final void J(Context context, TL_stories.StoryItem storyItem, deb debVar) {
        E(uic.t0, context, storyItem, debVar);
    }

    public final void K(Context context, TL_stories.StoryItem storyItem, ArrayList arrayList, int i, odb odbVar, TL_stories.PeerStories peerStories, zjb zjbVar, boolean z) {
        F(uic.t0, context, storyItem, arrayList, i, odbVar, peerStories, zjbVar, z);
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
        ckb ckbVar = this.A0;
        if (ckbVar != null) {
            ckbVar.release(null);
            this.A0 = null;
        }
        oe6 oe6Var = this.E0;
        if (oe6Var != null) {
            oe6Var.e(0L, null);
        }
        ne6 ne6Var = this.B0;
        if (ne6Var != null && !re6.a(ne6Var)) {
            ne6 ne6Var2 = this.B0;
            if (ne6Var2.n) {
                ne6Var2.d();
            } else {
                ne6Var2.h();
            }
        }
        this.B0 = null;
        re6 re6Var = re6.E;
        if (re6Var != null && re6Var.c == this) {
            re6Var.c = null;
            pe6 pe6Var = re6Var.w;
            LaunchActivity launchActivity = re6Var.x;
            if (launchActivity != null) {
                if (launchActivity != null) {
                    launchActivity.a1.remove(pe6Var);
                }
                re6Var.x = null;
            }
            gl8 gl8Var = re6Var.a;
            if (gl8Var != null && gl8Var.f()) {
                gl8 gl8Var2 = re6Var.a;
                if (gl8Var2.c == 0) {
                    re6Var.a = null;
                    re6Var.c(null);
                    gl8Var2.h();
                }
            }
        }
        int i = 0;
        while (true) {
            arrayList = this.M0;
            if (i >= arrayList.size()) {
                break;
            }
            ((ckb) arrayList.get(i)).release(null);
            i++;
        }
        arrayList.clear();
        qm6 qm6Var = qh7.s1(this.h).O1().m;
        for (int i2 = 0; i2 < qm6Var.m(); i2++) {
            ((frc) qm6Var.n(i2)).b(false);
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
            jra jraVar = this.d1.c;
            ul.r(jraVar);
            jraVar.run();
        }
        U();
    }

    public final void P(boolean z) {
        dd8 currentPeerView;
        dd8 currentPeerView2;
        cd8 cd8Var;
        ckb ckbVar;
        f40 f40Var;
        if (this.a1 != z) {
            this.a1 = z;
            if (z && !this.f1 && (currentPeerView2 = this.o0.getCurrentPeerView()) != null && (cd8Var = currentPeerView2.o1) != null && !cd8Var.f && cd8Var.b == null) {
                if (!this.l0 && !this.k0 && (f40Var = this.G0) != null && ((ckb) f40Var.c) != null) {
                    currentPeerView2.C0.invalidate();
                    by0.IMPACT_LIGHT.a();
                }
                f40 f40Var2 = this.G0;
                if (f40Var2 != null && (ckbVar = (ckb) f40Var2.c) != null && !this.l0) {
                    ckbVar.setSeeking(true);
                }
                this.l0 = true;
            }
            U();
            tjb tjbVar = this.o0;
            if (tjbVar != null && (currentPeerView = tjbVar.getCurrentPeerView()) != null) {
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
                Typeface typeface = ul.a;
                if (Build.VERSION.SDK_INT >= 26) {
                    z2 = v1e.a(window.getDecorView().getSystemUiVisibility(), 16);
                } else {
                    z2 = false;
                }
                this.x0 = z2;
            }
            if (this.x0) {
                ul.j3(launchActivity, !z);
            }
        }
    }

    public final void R() {
        zb zbVar;
        fw3 editField;
        dd8 currentPeerView = this.o0.getCurrentPeerView();
        if (currentPeerView != null && currentPeerView.B1 != null && (((zbVar = currentPeerView.B2) == null || zbVar.getVisibility() != 0) && (editField = currentPeerView.B1.getEditField()) != null)) {
            editField.requestFocus();
            ul.G3(editField);
            ul.f3(new nc8(this, (byte) 6), 200L);
            return;
        }
        h();
    }

    public final void S() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dkb.S():void");
    }

    public final void T() {
        boolean z = D1;
        D1 = !z;
        ckb ckbVar = this.A0;
        int i = 0;
        if (ckbVar != null) {
            ckbVar.setAudioEnabled(z, false);
        }
        while (true) {
            ArrayList arrayList = this.M0;
            if (i >= arrayList.size()) {
                break;
            }
            ((ckb) arrayList.get(i)).setAudioEnabled(!D1, true);
            i++;
        }
        dd8 currentPeerView = this.o0.getCurrentPeerView();
        if (currentPeerView != null) {
            currentPeerView.X0.a(D1, true);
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
        ckb ckbVar = this.A0;
        if (ckbVar != null) {
            if (A) {
                ckbVar.pause();
            } else {
                ckbVar.play(B1);
            }
        }
        this.o0.E0 = (this.y || this.H0 || this.I0 || this.a1 || this.f1 || this.f0 != 0.0f || this.j1) ? false : false;
    }

    public final void V() {
        float l = Utilities.l(Math.abs(Math.max(this.Y, this.X) / ul.M(80.0f)));
        if (this.W != l) {
            this.W = l;
            l();
            dd8 currentPeerView = this.o0.getCurrentPeerView();
            if (currentPeerView != null && currentPeerView.X1) {
                currentPeerView.invalidate();
            }
            ne6 ne6Var = this.B0;
            if (ne6Var != null) {
                ne6Var.F((1.0f - this.W) * this.V);
            }
        }
        rjb rjbVar = this.s;
        if (rjbVar != null) {
            rjbVar.invalidate();
        }
    }

    public final void W() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dkb.W():void");
    }

    @Override
    public final void a(boolean z) {
        o(true);
    }

    public final void c(boolean z) {
        boolean z2;
        boolean z3 = j21.a;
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
            oe6 oe6Var = this.E0;
            if (oe6Var != null) {
                oe6Var.setSecure(!z2);
            }
            if (this.b) {
                e eVar = this.f;
                if (eVar.getParentActivity() != null) {
                    if (z2) {
                        eVar.getParentActivity().getWindow().clearFlags(8192);
                        ul.h2();
                        return;
                    }
                    eVar.getParentActivity().getWindow().addFlags(8192);
                    ul.h2();
                    return;
                }
                return;
            }
            WindowManager.LayoutParams layoutParams = this.r;
            if (z2) {
                layoutParams.flags &= -8193;
                ul.h2();
            } else {
                layoutParams.flags |= 8192;
                ul.h2();
            }
            try {
                this.n.updateViewLayout(this.s, this.r);
            } catch (Exception e) {
                if4.g(e, true);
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
        if (i == yt7.C5) {
            if (this.O0 == ((odb) objArr[0])) {
                w();
                tjb tjbVar = this.o0;
                odb odbVar = this.O0;
                tjbVar.D(this.h, odbVar.d, odbVar.h());
                kba kbaVar = this.x;
                if (kbaVar != null) {
                    TL_stories.StoryItem selectedStory = kbaVar.getSelectedStory();
                    ArrayList arrayList2 = new ArrayList();
                    int i4 = 0;
                    while (i3 < this.O0.i.size()) {
                        if (selectedStory != null && selectedStory.id == ((k97) this.O0.i.get(i3)).l.id) {
                            i4 = i3;
                        }
                        arrayList2.add(((k97) this.O0.i.get(i3)).l);
                        i3++;
                    }
                    this.x.b(i4, this.O0.d, arrayList2);
                }
            }
        } else if (i == yt7.A5) {
            zjb zjbVar = this.u0;
            if (zjbVar instanceof deb) {
                deb debVar = (deb) zjbVar;
                if (debVar.r && !debVar.n) {
                    vdb O1 = qh7.s1(this.h).O1();
                    if (debVar.f) {
                        arrayList = O1.h;
                    } else {
                        arrayList = O1.g;
                    }
                    ArrayList<Long> dialogIds = this.o0.getDialogIds();
                    boolean z = false;
                    for (int i5 = 0; i5 < arrayList.size(); i5++) {
                        long n = ai3.n(((TL_stories.PeerStories) arrayList.get(i5)).peer);
                        if ((!debVar.h || O1.K(n)) && !dialogIds.contains(Long.valueOf(n))) {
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
            kba kbaVar2 = this.x;
            if (kbaVar2 != null) {
                ArrayList arrayList3 = kbaVar2.h.H;
                while (i3 < arrayList3.size()) {
                    ((jaa) arrayList3.get(i3)).b();
                    i3++;
                }
            }
        } else {
            int i6 = yt7.e1;
            if (i != i6 && i != yt7.f1) {
                if (i == yt7.B5) {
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
                ckb ckbVar = this.A0;
                if (ckbVar != null) {
                    this.t1 = ckbVar.currentPosition;
                    this.A0.release(null);
                    this.A0 = null;
                    return;
                }
                this.t1 = 0L;
            } else if (!this.s1 && w() != null) {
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
        return qo2.f((((1.0f - this.W) * 0.5f) + 0.5f) * this.V, i, -16777216);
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
            kba kbaVar = this.x;
            if (kbaVar != null) {
                kbaVar.setKeyboardHeight(i);
            }
        }
    }

    public final void h() {
        if (this.I == null) {
            this.k0 = false;
            this.m0 = false;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.a0, 0.0f);
            this.I = ofFloat;
            ofFloat.addUpdateListener(new ljb(this, (byte) 2));
            this.I.addListener(new mjb(this, (byte) 1));
            this.I.setDuration(250L);
            this.I.setInterpolator(jb.w);
            this.I.start();
        }
    }

    @Override
    public final boolean i() {
        return this.K0;
    }

    @Override
    public final h41 j() {
        return null;
    }

    public final void k(boolean z) {
        if (this.v1 == null) {
            if (this.q0 != 0) {
                ul.v1(this.x);
                return;
            }
            float f = 0.0f;
            if (!this.d0 && this.f0 == 0.0f) {
                return;
            }
            this.J0.d();
            if (!z) {
                float f2 = this.f0;
                kba kbaVar = this.x;
                float f3 = kbaVar.c;
                if (f2 == f3) {
                    float f4 = f3 - 1.0f;
                    this.f0 = f4;
                    kbaVar.setOffset(f4);
                }
            }
            float f5 = this.f0;
            if (z) {
                f = this.x.c;
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(f5, f);
            this.v1 = ofFloat;
            ofFloat.addUpdateListener(new ljb(this, (byte) 3));
            this.v1.addListener(new m8a((byte) 6, this, z));
            ValueAnimator valueAnimator = this.v1;
            if (z) {
                valueAnimator.setDuration(350L);
                this.v1.setInterpolator(n63.h);
            } else {
                valueAnimator.setDuration(350L);
                this.v1.setInterpolator(n63.f);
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
            kba kbaVar = new kba(this, this.w.getContext());
            this.x = kbaVar;
            this.w.addView(kbaVar, 0);
        }
        dd8 currentPeerView = this.o0.getCurrentPeerView();
        if (currentPeerView != null) {
            if (this.O0 != null) {
                ArrayList arrayList = new ArrayList();
                for (int i = 0; i < this.O0.i.size(); i++) {
                    arrayList.add(((k97) this.O0.i.get(i)).l);
                }
                this.x.b(currentPeerView.getListPosition(), this.O0.d, arrayList);
                return;
            }
            this.x.b(currentPeerView.getSelectedPosition(), currentPeerView.getCurrentPeer(), currentPeerView.getStoryItems());
        }
    }

    public final void o(boolean z) {
        ul.v1(this.s);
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
        ofFloat.addUpdateListener(new ljb(this, (byte) 0));
        if (!z) {
            this.P = 0.0f;
            this.O = 0.0f;
            akb akbVar = this.t0;
            ImageReceiver imageReceiver = akbVar.b;
            if (imageReceiver != null) {
                imageReceiver.v0(true, true);
            }
            ImageReceiver imageReceiver2 = akbVar.c;
            if (imageReceiver2 != null) {
                imageReceiver2.v0(true, true);
            }
            akbVar.c = null;
            akbVar.b = null;
        } else {
            C();
        }
        ul.f3(new nc8(this, (byte) 2), 16L);
        if (this.c1) {
            this.c1 = false;
        }
    }

    @Override
    public final void p() {
        dd8 currentPeerView;
        boolean z = false;
        if (this.f0 != 0.0f) {
            kba kbaVar = this.x;
            if (kbaVar.y > 0) {
                ul.v1(kbaVar);
                return;
            }
            cba currentPage = kbaVar.getCurrentPage();
            if (currentPage != null) {
                laa laaVar = currentPage.r;
                taa taaVar = currentPage.f;
                if (taaVar != null && taaVar.a) {
                    taaVar.a();
                    return;
                } else if (Math.abs(currentPage.c.getTranslationY() - laaVar.getPaddingTop()) > ul.M(2.0f)) {
                    laaVar.dispatchTouchEvent(ul.S());
                    laaVar.C0(0);
                    return;
                }
            }
            k(false);
            return;
        }
        tjb tjbVar = this.o0;
        if (tjbVar != null && (currentPeerView = tjbVar.getCurrentPeerView()) != null) {
            z = currentPeerView.c0();
        }
        if (z) {
            return;
        }
        o(true);
    }

    public final void q() {
        dd8 dd8Var;
        tjb tjbVar = this.o0;
        if (tjbVar != null) {
            ArrayList arrayList = tjbVar.Q0;
            for (int i = 0; i < tjbVar.getChildCount(); i++) {
                View childAt = tjbVar.getChildAt(i);
                if ((childAt instanceof peb) && (dd8Var = ((peb) childAt).a) != null && !dd8Var.u3) {
                    dd8Var.u3 = true;
                    wb8 wb8Var = dd8Var.B1;
                    if (wb8Var != null) {
                        wb8Var.f1();
                    }
                }
            }
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                dd8 dd8Var2 = (dd8) arrayList.get(i2);
                if (!dd8Var2.u3) {
                    dd8Var2.u3 = true;
                    wb8 wb8Var2 = dd8Var2.B1;
                    if (wb8Var2 != null) {
                        wb8Var2.f1();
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
        dd8 currentPeerView = this.o0.getCurrentPeerView();
        if (currentPeerView != null) {
            cd8 cd8Var = currentPeerView.o1;
            if (!cd8Var.h() && cd8Var.e) {
                currentPeerView.R0(true);
                return;
            }
        }
        this.d1.onKeyDown(keyEvent.getKeyCode(), keyEvent);
    }

    public final void s(Runnable runnable) {
        if (runnable != null) {
            this.y0.add(runnable);
        }
    }

    @Override
    public final boolean t() {
        return !this.H0;
    }

    @Override
    public final boolean u(Dialog dialog) {
        try {
            this.v0 = dialog;
            dialog.setOnDismissListener(new yg8(this, (byte) 11));
            dialog.show();
            U();
            return true;
        } catch (Throwable th) {
            if4.g(th, true);
            this.v0 = null;
            return false;
        }
    }

    public final boolean v(rjb rjbVar, float f, float f2, boolean z) {
        wb8 wb8Var;
        wb8 wb8Var2;
        if (rjbVar != null) {
            if (!this.X0) {
                if (this.x == null || this.f0 == 0.0f) {
                    dd8 currentPeerView = this.o0.getCurrentPeerView();
                    if (currentPeerView != null) {
                        if (!currentPeerView.s0(currentPeerView, ((f - this.w.getX()) - this.o0.getX()) - currentPeerView.getX(), ((f2 - this.w.getY()) - this.o0.getY()) - currentPeerView.getY(), z)) {
                            if (currentPeerView.V1) {
                                return false;
                            }
                        } else {
                            return true;
                        }
                    }
                    if (z) {
                        return false;
                    }
                    if (currentPeerView != null && (wb8Var2 = currentPeerView.B1) != null && wb8Var2.getVisibility() == 0) {
                        if (f2 > currentPeerView.B1.getY() + currentPeerView.getY() + this.o0.getY() + this.w.getY()) {
                            return true;
                        }
                    }
                    if ((currentPeerView != null && (wb8Var = currentPeerView.B1) != null && wb8Var.W0()) || this.u1 != null) {
                        return true;
                    }
                    return ul.Z(rjbVar, f, f2, currentPeerView);
                }
                return true;
            }
            return true;
        }
        return false;
    }

    public final dd8 w() {
        tjb tjbVar = this.o0;
        if (tjbVar == null) {
            return null;
        }
        return tjbVar.getCurrentPeerView();
    }

    @Override
    public final boolean x() {
        if (this.b && this.s != null) {
            return true;
        }
        return false;
    }

    public final void z() {
        if (this.n0) {
            ul.v1(this.s);
            this.H0 = true;
            this.K0 = false;
            this.V = 0.0f;
            this.W = 0.0f;
            U();
            this.P = 0.0f;
            this.O = 0.0f;
            akb akbVar = this.t0;
            ImageReceiver imageReceiver = akbVar.b;
            if (imageReceiver != null) {
                imageReceiver.v0(true, true);
            }
            ImageReceiver imageReceiver2 = akbVar.c;
            if (imageReceiver2 != null) {
                imageReceiver2.v0(true, true);
            }
            akbVar.c = null;
            akbVar.b = null;
            sjb sjbVar = this.w;
            if (sjbVar != null) {
                sjbVar.a(true);
            }
            this.J0.e();
            f40 f40Var = this.G0;
            if (f40Var != null) {
                f40Var.m();
            }
            M();
            if (this.b) {
                ul.D2(this.s);
            } else {
                this.n.removeView(this.s);
            }
            this.s = null;
            q();
            this.n0 = false;
            this.d = false;
            l();
            nc8 nc8Var = this.o1;
            if (nc8Var != null) {
                nc8Var.run();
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
