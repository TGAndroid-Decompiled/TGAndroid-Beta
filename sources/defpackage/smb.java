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
public final class smb implements qv7, jh0 {
    public static boolean A1;
    public static boolean D1;
    public static boolean x1;
    public static TL_stories.StoryItem z1;
    public rmb A0;
    public sg6 B0;
    public kmb C0;
    public SurfaceView D0;
    public tg6 E0;
    public boolean F;
    public Uri F0;
    public ValueAnimator G;
    public k40 G0;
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
    public jgb N;
    public boolean N0;
    public float O;
    public xfb O0;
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
    public final qe8 b1;
    public float c0;
    public boolean c1;
    public boolean d0;
    public zgb d1;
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
    public g8b n1;
    public imb o0;
    public qe8 o1;
    public boolean p1;
    public int q0;
    public float q1;
    public WindowManager.LayoutParams r;
    public boolean r0;
    public boolean r1;
    public gmb s;
    public float s0;
    public boolean s1;
    public final pmb t0;
    public long t1;
    public omb u0;
    public pn9 u1;
    public Dialog v0;
    public ValueAnimator v1;
    public hmb w;
    public jh0 w0;
    public boolean w1;
    public hda x;
    public boolean x0;
    public boolean y;
    public final ArrayList y0;
    public gy z0;
    public static final ArrayList y1 = new ArrayList();
    public static float B1 = 1.0f;
    public static boolean C1 = true;
    public static final LongSparseArray E1 = new LongSparseArray();
    public boolean a = joa.X;
    public boolean b = true;
    public boolean c = false;
    public boolean d = false;
    public boolean e = true;
    public final s83 E = new s83();
    public final RectF U = new RectF();
    public final float[] p0 = new float[2];

    public smb(e eVar) {
        ?? obj = new Object();
        obj.k = 1.0f;
        this.t0 = obj;
        this.y0 = new ArrayList();
        this.H0 = true;
        this.J0 = new qo((int[]) null);
        this.M0 = new ArrayList();
        this.Z0 = false;
        this.b1 = new qe8(this, (byte) 4);
        this.e1 = new LongSparseIntArray();
        new Paint(1);
        this.f = eVar;
    }

    public static boolean B(db7 db7Var) {
        if (z1 != null) {
            if ((db7Var.D == 23 || db7Var.b5()) && !A1 && z1.messageId == db7Var.f1() && z1.messageType != 3) {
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.smb.C():void");
    }

    public final void D(boolean z) {
        int i;
        Activity X = bm.X(this.f.getContext());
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

    public final void E(int i, Context context, TL_stories.StoryItem storyItem, mgb mgbVar) {
        if (storyItem != null) {
            this.h = i;
            if (storyItem.dialogId <= 0 || oj7.s1(i).X1(Long.valueOf(storyItem.dialogId)) != null) {
                if (storyItem.dialogId < 0 && oj7.s1(this.h).M0(Long.valueOf(-storyItem.dialogId)) == null) {
                    return;
                }
                ArrayList arrayList = new ArrayList();
                arrayList.add(Long.valueOf(storyItem.dialogId));
                F(i, context, storyItem, arrayList, 0, null, null, mgbVar, false);
            }
        }
    }

    public final void F(int i, Context context, TL_stories.StoryItem storyItem, ArrayList arrayList, int i2, xfb xfbVar, TL_stories.PeerStories peerStories, omb ombVar, boolean z) {
        boolean z2;
        boolean z3;
        int i3;
        boolean z4;
        boolean z5;
        OnBackInvokedDispatcher findOnBackInvokedDispatcher;
        boolean F1 = bm.F1(context);
        ArrayList arrayList2 = this.y0;
        if (!F1) {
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
        rmb rmbVar = this.A0;
        if (rmbVar != null) {
            rmbVar.setSpeed(1.0f);
        }
        boolean z6 = false;
        if (!bm.R1() && !this.r1) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.b = z2;
        if (joa.X && z2) {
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
        if (storyItem != null && xfbVar == null && peerStories == null) {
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
        this.O0 = xfbVar;
        this.Q0 = peerStories;
        this.u0 = ombVar;
        this.R0 = z;
        this.h = i;
        this.X = 0.0f;
        this.Y = 0.0f;
        imb imbVar = this.o0;
        if (imbVar != null) {
            imbVar.setHorizontalProgressToDismiss(0.0f);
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
        bm.r(this.b1);
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        this.r = layoutParams;
        layoutParams.height = -1;
        layoutParams.format = -3;
        layoutParams.width = -1;
        layoutParams.gravity = 51;
        layoutParams.type = 99;
        layoutParams.softInputMode = 16;
        bm.m(layoutParams);
        this.r.flags = -2147417728;
        this.H0 = false;
        this.c1 = false;
        e Q = LaunchActivity.Q();
        if (this.s == null) {
            this.j0 = new GestureDetector(new cmb(this));
            this.s = new gmb(this, context, Q);
        }
        if (this.w == null) {
            this.w = new hmb(this, context);
            imb imbVar2 = new imb(this, this.h, context, this, this.E);
            this.o0 = imbVar2;
            imbVar2.setDelegate(new jmb(this, xfbVar, arrayList, context));
            this.w.addView(this.o0, l3f.e(-1, -1, 1));
            this.z0 = new gy(context);
            if (this.a) {
                SurfaceView surfaceView = new SurfaceView(context);
                this.D0 = surfaceView;
                surfaceView.setZOrderMediaOverlay(false);
                this.D0.setZOrderOnTop(false);
                this.z0.addView(this.D0);
            } else {
                kmb kmbVar = new kmb(this, context);
                this.C0 = kmbVar;
                this.z0.addView(kmbVar);
            }
            tg6 tg6Var = new tg6(context, this.h);
            this.E0 = tg6Var;
            tg6Var.setVisibility(8);
            this.z0.addView(this.E0);
            ?? view = new View(context);
            Paint paint = new Paint(1);
            view.a = paint;
            view.c = new dua((Object) view, (byte) 6);
            view.d = new gn((View) view);
            view.e = new gn((View) view);
            paint.setColor(-1);
            this.d1 = view;
            this.w.addView((View) view, l3f.d(-1, -1.0f, 0, 4.0f, 0.0f, 4.0f, 0.0f));
        }
        tg6 tg6Var2 = this.E0;
        if (tg6Var2 != null) {
            tg6Var2.setAccount(this.h);
        }
        bm.E2(this.z0);
        this.s.addView(this.z0);
        SurfaceView surfaceView2 = this.D0;
        if (surfaceView2 != null) {
            surfaceView2.setVisibility(4);
        }
        bm.E2(this.w);
        this.s.addView(this.w);
        this.s.setClipChildren(false);
        if (this.N0) {
            W();
        }
        imb imbVar3 = this.o0;
        if (xfbVar != null) {
            imbVar3.D(this.h, xfbVar.d, xfbVar.h());
        } else {
            int i4 = this.h;
            imbVar3.B0 = arrayList;
            imbVar3.z0 = i4;
            imbVar3.setAdapter(null);
            imbVar3.setAdapter(imbVar3.A0);
            imbVar3.setCurrentItem(i2);
            imbVar3.D0 = true;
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
        hmb hmbVar = this.w;
        ppa ppaVar = new ppa(this, (byte) 22);
        WeakHashMap weakHashMap = vrc.a;
        nrc.i(hmbVar, ppaVar);
        boolean z7 = this.b;
        gmb gmbVar = this.s;
        if (z7) {
            bm.E2(gmbVar);
            this.s.setTag(2131296649, new Object());
            Q.getLayoutContainer().addView(this.s);
            if (!this.c) {
                bm.Y2(Q.getParentActivity(), Q.getClassGuid());
            }
        } else {
            gmbVar.setFocusable(false);
            this.w.setFocusable(false);
            this.w.setSystemUiVisibility(1792);
            bm.v3(this.n, this.s, this.r);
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
            bm.w1(Q.getFragmentView());
        }
    }

    public final void G(Context context, int i, xfb xfbVar, mgb mgbVar) {
        this.h = ilc.t0;
        ArrayList arrayList = new ArrayList();
        arrayList.add(Long.valueOf(xfbVar.d));
        this.P0 = i;
        K(context, null, arrayList, 0, xfbVar, null, mgbVar, false);
    }

    public final void H(Context context, long j, omb ombVar) {
        ArrayList<TL_stories.StoryItem> arrayList;
        this.h = ilc.t0;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(Long.valueOf(j));
        egb O1 = oj7.s1(this.h).O1();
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
                if (ugb.w(i, arrayList.get(i2))) {
                    x.stories.remove(i2);
                    i2--;
                }
                i2++;
            }
            if (arrayList.isEmpty() && !O1.K(j)) {
                O1.g.remove(x);
                O1.h.remove(x);
                uv7.f(i).k(uv7.A5, new Object[0]);
            }
        }
        K(context, null, arrayList2, 0, null, null, ombVar, false);
    }

    public final void I(Context context, TL_stories.PeerStories peerStories, lv8 lv8Var) {
        ArrayList<TL_stories.StoryItem> arrayList;
        if (peerStories != null && (arrayList = peerStories.stories) != null && !arrayList.isEmpty()) {
            this.h = ilc.t0;
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(Long.valueOf(si3.n(peerStories.peer)));
            K(context, peerStories.stories.get(0), arrayList2, 0, null, peerStories, lv8Var, false);
            return;
        }
        this.y0.clear();
    }

    public final void J(Context context, TL_stories.StoryItem storyItem, mgb mgbVar) {
        E(ilc.t0, context, storyItem, mgbVar);
    }

    public final void K(Context context, TL_stories.StoryItem storyItem, ArrayList arrayList, int i, xfb xfbVar, TL_stories.PeerStories peerStories, omb ombVar, boolean z) {
        F(ilc.t0, context, storyItem, arrayList, i, xfbVar, peerStories, ombVar, z);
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
        rmb rmbVar = this.A0;
        if (rmbVar != null) {
            rmbVar.release(null);
            this.A0 = null;
        }
        tg6 tg6Var = this.E0;
        if (tg6Var != null) {
            tg6Var.e(0L, null);
        }
        sg6 sg6Var = this.B0;
        if (sg6Var != null && !wg6.a(sg6Var)) {
            sg6 sg6Var2 = this.B0;
            if (sg6Var2.n) {
                sg6Var2.d();
            } else {
                sg6Var2.h();
            }
        }
        this.B0 = null;
        wg6 wg6Var = wg6.E;
        if (wg6Var != null && wg6Var.c == this) {
            wg6Var.c = null;
            ug6 ug6Var = wg6Var.w;
            LaunchActivity launchActivity = wg6Var.x;
            if (launchActivity != null) {
                if (launchActivity != null) {
                    launchActivity.a1.remove(ug6Var);
                }
                wg6Var.x = null;
            }
            jn8 jn8Var = wg6Var.a;
            if (jn8Var != null && jn8Var.f()) {
                jn8 jn8Var2 = wg6Var.a;
                if (jn8Var2.c == 0) {
                    wg6Var.a = null;
                    wg6Var.b(null);
                    jn8Var2.h();
                }
            }
        }
        int i = 0;
        while (true) {
            arrayList = this.M0;
            if (i >= arrayList.size()) {
                break;
            }
            ((rmb) arrayList.get(i)).release(null);
            i++;
        }
        arrayList.clear();
        wo6 wo6Var = oj7.s1(this.h).O1().m;
        for (int i2 = 0; i2 < wo6Var.m(); i2++) {
            ((ttc) wo6Var.n(i2)).b(false);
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
            dua duaVar = this.d1.c;
            bm.r(duaVar);
            duaVar.run();
        }
        U();
    }

    public final void P(boolean z) {
        hf8 currentPeerView;
        hf8 currentPeerView2;
        gf8 gf8Var;
        rmb rmbVar;
        k40 k40Var;
        if (this.a1 != z) {
            this.a1 = z;
            if (z && !this.f1 && (currentPeerView2 = this.o0.getCurrentPeerView()) != null && (gf8Var = currentPeerView2.p1) != null && !gf8Var.f && gf8Var.b == null) {
                if (!this.l0 && !this.k0 && (k40Var = this.G0) != null && ((rmb) k40Var.c) != null) {
                    currentPeerView2.D0.invalidate();
                    gy0.IMPACT_LIGHT.a();
                }
                k40 k40Var2 = this.G0;
                if (k40Var2 != null && (rmbVar = (rmb) k40Var2.c) != null && !this.l0) {
                    rmbVar.setSeeking(true);
                }
                this.l0 = true;
            }
            U();
            imb imbVar = this.o0;
            if (imbVar != null && (currentPeerView = imbVar.getCurrentPeerView()) != null) {
                currentPeerView.setLongpressed(this.a1);
            }
        }
    }

    public final void Q(boolean z) {
        LaunchActivity launchActivity = LaunchActivity.I1;
        if (this.b && launchActivity != null) {
            if (z) {
                this.x0 = bm.P0(launchActivity.getWindow());
            }
            if (this.x0) {
                bm.k3(launchActivity, !z);
            }
        }
    }

    public final void R() {
        ac acVar;
        yw3 editField;
        hf8 currentPeerView = this.o0.getCurrentPeerView();
        if (currentPeerView != null && currentPeerView.C1 != null && (((acVar = currentPeerView.C2) == null || acVar.getVisibility() != 0) && (editField = currentPeerView.C1.getEditField()) != null)) {
            editField.requestFocus();
            bm.H3(editField);
            bm.g3(new qe8(this, (byte) 6), 200L);
            return;
        }
        i();
    }

    public final void S() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.smb.S():void");
    }

    public final void T() {
        boolean z = D1;
        D1 = !z;
        rmb rmbVar = this.A0;
        int i = 0;
        if (rmbVar != null) {
            rmbVar.setAudioEnabled(z, false);
        }
        while (true) {
            ArrayList arrayList = this.M0;
            if (i >= arrayList.size()) {
                break;
            }
            ((rmb) arrayList.get(i)).setAudioEnabled(!D1, true);
            i++;
        }
        hf8 currentPeerView = this.o0.getCurrentPeerView();
        if (currentPeerView != null) {
            currentPeerView.Y0.a(D1, true);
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
        rmb rmbVar = this.A0;
        if (rmbVar != null) {
            if (A) {
                rmbVar.pause();
            } else {
                rmbVar.play(B1);
            }
        }
        this.o0.E0 = (this.y || this.H0 || this.I0 || this.a1 || this.f1 || this.f0 != 0.0f || this.j1) ? false : false;
    }

    public final void V() {
        float l = Utilities.l(Math.abs(Math.max(this.Y, this.X) / bm.M(80.0f)));
        if (this.W != l) {
            this.W = l;
            l();
            hf8 currentPeerView = this.o0.getCurrentPeerView();
            if (currentPeerView != null && currentPeerView.Y1) {
                currentPeerView.invalidate();
            }
            sg6 sg6Var = this.B0;
            if (sg6Var != null) {
                sg6Var.F((1.0f - this.W) * this.V);
            }
        }
        gmb gmbVar = this.s;
        if (gmbVar != null) {
            gmbVar.invalidate();
        }
    }

    public final void W() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.smb.W():void");
    }

    @Override
    public final void a(boolean z) {
        o(true);
    }

    public final void c(boolean z) {
        boolean z2;
        boolean z3 = o21.a;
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
            tg6 tg6Var = this.E0;
            if (tg6Var != null) {
                tg6Var.setSecure(!z2);
            }
            if (this.b) {
                e eVar = this.f;
                if (eVar.getParentActivity() != null) {
                    if (z2) {
                        eVar.getParentActivity().getWindow().clearFlags(8192);
                        bm.i2();
                        return;
                    }
                    eVar.getParentActivity().getWindow().addFlags(8192);
                    bm.i2();
                    return;
                }
                return;
            }
            WindowManager.LayoutParams layoutParams = this.r;
            if (z2) {
                layoutParams.flags &= -8193;
                bm.i2();
            } else {
                layoutParams.flags |= 8192;
                bm.i2();
            }
            try {
                this.n.updateViewLayout(this.s, this.r);
            } catch (Exception e) {
                cg4.g(e, true);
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
        if (i == uv7.C5) {
            if (this.O0 == ((xfb) objArr[0])) {
                w();
                imb imbVar = this.o0;
                xfb xfbVar = this.O0;
                imbVar.D(this.h, xfbVar.d, xfbVar.h());
                hda hdaVar = this.x;
                if (hdaVar != null) {
                    TL_stories.StoryItem selectedStory = hdaVar.getSelectedStory();
                    ArrayList arrayList2 = new ArrayList();
                    int i4 = 0;
                    while (i3 < this.O0.i.size()) {
                        if (selectedStory != null && selectedStory.id == ((db7) this.O0.i.get(i3)).l.id) {
                            i4 = i3;
                        }
                        arrayList2.add(((db7) this.O0.i.get(i3)).l);
                        i3++;
                    }
                    this.x.b(i4, this.O0.d, arrayList2);
                }
            }
        } else if (i == uv7.A5) {
            omb ombVar = this.u0;
            if (ombVar instanceof mgb) {
                mgb mgbVar = (mgb) ombVar;
                if (mgbVar.r && !mgbVar.n) {
                    egb O1 = oj7.s1(this.h).O1();
                    if (mgbVar.f) {
                        arrayList = O1.h;
                    } else {
                        arrayList = O1.g;
                    }
                    ArrayList<Long> dialogIds = this.o0.getDialogIds();
                    boolean z = false;
                    for (int i5 = 0; i5 < arrayList.size(); i5++) {
                        long n = si3.n(((TL_stories.PeerStories) arrayList.get(i5)).peer);
                        if ((!mgbVar.h || O1.K(n)) && !dialogIds.contains(Long.valueOf(n))) {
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
            hda hdaVar2 = this.x;
            if (hdaVar2 != null) {
                ArrayList arrayList3 = hdaVar2.h.H;
                while (i3 < arrayList3.size()) {
                    ((hca) arrayList3.get(i3)).b();
                    i3++;
                }
            }
        } else {
            int i6 = uv7.e1;
            if (i != i6 && i != uv7.f1) {
                if (i == uv7.B5) {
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
                rmb rmbVar = this.A0;
                if (rmbVar != null) {
                    this.t1 = rmbVar.currentPosition;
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
        return hp2.f((((1.0f - this.W) * 0.5f) + 0.5f) * this.V, i, -16777216);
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
            hda hdaVar = this.x;
            if (hdaVar != null) {
                hdaVar.setKeyboardHeight(i);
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
            ofFloat.addUpdateListener(new amb(this, (byte) 2));
            this.I.addListener(new bmb(this, (byte) 1));
            this.I.setDuration(250L);
            this.I.setInterpolator(kb.w);
            this.I.start();
        }
    }

    @Override
    public final m41 j() {
        return null;
    }

    public final void k(boolean z) {
        if (this.v1 == null) {
            if (this.q0 != 0) {
                bm.w1(this.x);
                return;
            }
            float f = 0.0f;
            if (!this.d0 && this.f0 == 0.0f) {
                return;
            }
            this.J0.d();
            if (!z) {
                float f2 = this.f0;
                hda hdaVar = this.x;
                float f3 = hdaVar.c;
                if (f2 == f3) {
                    float f4 = f3 - 1.0f;
                    this.f0 = f4;
                    hdaVar.setOffset(f4);
                }
            }
            float f5 = this.f0;
            if (z) {
                f = this.x.c;
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(f5, f);
            this.v1 = ofFloat;
            ofFloat.addUpdateListener(new amb(this, (byte) 3));
            this.v1.addListener(new kaa((byte) 6, this, z));
            ValueAnimator valueAnimator = this.v1;
            if (z) {
                valueAnimator.setDuration(350L);
                this.v1.setInterpolator(f73.h);
            } else {
                valueAnimator.setDuration(350L);
                this.v1.setInterpolator(f73.f);
            }
            this.v1.start();
        }
    }

    public final void l() {
        LaunchActivity launchActivity;
        if (this.b && (launchActivity = LaunchActivity.I1) != null) {
            launchActivity.H(true, true, true);
        }
    }

    public final void m() {
        if (this.x == null) {
            hda hdaVar = new hda(this, this.w.getContext());
            this.x = hdaVar;
            this.w.addView(hdaVar, 0);
        }
        hf8 currentPeerView = this.o0.getCurrentPeerView();
        if (currentPeerView != null) {
            if (this.O0 != null) {
                ArrayList arrayList = new ArrayList();
                for (int i = 0; i < this.O0.i.size(); i++) {
                    arrayList.add(((db7) this.O0.i.get(i)).l);
                }
                this.x.b(currentPeerView.getListPosition(), this.O0.d, arrayList);
                return;
            }
            this.x.b(currentPeerView.getSelectedPosition(), currentPeerView.getCurrentPeer(), currentPeerView.getStoryItems());
        }
    }

    public final void o(boolean z) {
        bm.w1(this.s);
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
        ofFloat.addUpdateListener(new amb(this, (byte) 0));
        if (!z) {
            this.P = 0.0f;
            this.O = 0.0f;
            pmb pmbVar = this.t0;
            ImageReceiver imageReceiver = pmbVar.b;
            if (imageReceiver != null) {
                imageReceiver.v0(true, true);
            }
            ImageReceiver imageReceiver2 = pmbVar.c;
            if (imageReceiver2 != null) {
                imageReceiver2.v0(true, true);
            }
            pmbVar.c = null;
            pmbVar.b = null;
        } else {
            C();
        }
        bm.g3(new qe8(this, (byte) 2), 16L);
        if (this.c1) {
            this.c1 = false;
        }
    }

    @Override
    public final void p() {
        hf8 currentPeerView;
        boolean z = false;
        if (this.f0 != 0.0f) {
            hda hdaVar = this.x;
            if (hdaVar.y > 0) {
                bm.w1(hdaVar);
                return;
            }
            ada currentPage = hdaVar.getCurrentPage();
            if (currentPage != null) {
                jca jcaVar = currentPage.r;
                rca rcaVar = currentPage.f;
                if (rcaVar != null && rcaVar.a) {
                    rcaVar.a();
                    return;
                } else if (Math.abs(currentPage.c.getTranslationY() - jcaVar.getPaddingTop()) > bm.M(2.0f)) {
                    jcaVar.dispatchTouchEvent(bm.S());
                    jcaVar.D0(0);
                    return;
                }
            }
            k(false);
            return;
        }
        imb imbVar = this.o0;
        if (imbVar != null && (currentPeerView = imbVar.getCurrentPeerView()) != null) {
            z = currentPeerView.c0();
        }
        if (z) {
            return;
        }
        o(true);
    }

    public final void q() {
        hf8 hf8Var;
        imb imbVar = this.o0;
        if (imbVar != null) {
            ArrayList arrayList = imbVar.Q0;
            for (int i = 0; i < imbVar.getChildCount(); i++) {
                View childAt = imbVar.getChildAt(i);
                if ((childAt instanceof xgb) && (hf8Var = ((xgb) childAt).a) != null && !hf8Var.v3) {
                    hf8Var.v3 = true;
                    ae8 ae8Var = hf8Var.C1;
                    if (ae8Var != null) {
                        ae8Var.f1();
                    }
                }
            }
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                hf8 hf8Var2 = (hf8) arrayList.get(i2);
                if (!hf8Var2.v3) {
                    hf8Var2.v3 = true;
                    ae8 ae8Var2 = hf8Var2.C1;
                    if (ae8Var2 != null) {
                        ae8Var2.f1();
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
        hf8 currentPeerView = this.o0.getCurrentPeerView();
        if (currentPeerView != null) {
            gf8 gf8Var = currentPeerView.p1;
            if (!gf8Var.h() && gf8Var.e) {
                currentPeerView.R0(true);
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
            dialog.setOnDismissListener(new bj8(this, (byte) 11));
            dialog.show();
            U();
            return true;
        } catch (Throwable th) {
            cg4.g(th, true);
            this.v0 = null;
            return false;
        }
    }

    public final void u(Runnable runnable) {
        if (runnable != null) {
            this.y0.add(runnable);
        }
    }

    public final boolean v(gmb gmbVar, float f, float f2, boolean z) {
        ae8 ae8Var;
        ae8 ae8Var2;
        if (gmbVar != null) {
            if (!this.X0) {
                if (this.x == null || this.f0 == 0.0f) {
                    hf8 currentPeerView = this.o0.getCurrentPeerView();
                    if (currentPeerView != null) {
                        if (!currentPeerView.s0(currentPeerView, ((f - this.w.getX()) - this.o0.getX()) - currentPeerView.getX(), ((f2 - this.w.getY()) - this.o0.getY()) - currentPeerView.getY(), z)) {
                            if (currentPeerView.W1) {
                                return false;
                            }
                        } else {
                            return true;
                        }
                    }
                    if (z) {
                        return false;
                    }
                    if (currentPeerView != null && (ae8Var2 = currentPeerView.C1) != null && ae8Var2.getVisibility() == 0) {
                        if (f2 > currentPeerView.C1.getY() + currentPeerView.getY() + this.o0.getY() + this.w.getY()) {
                            return true;
                        }
                    }
                    if ((currentPeerView != null && (ae8Var = currentPeerView.C1) != null && ae8Var.W0()) || this.u1 != null) {
                        return true;
                    }
                    return bm.Z(gmbVar, f, f2, currentPeerView);
                }
                return true;
            }
            return true;
        }
        return false;
    }

    public final hf8 w() {
        imb imbVar = this.o0;
        if (imbVar == null) {
            return null;
        }
        return imbVar.getCurrentPeerView();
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
            bm.w1(this.s);
            this.H0 = true;
            this.K0 = false;
            this.V = 0.0f;
            this.W = 0.0f;
            U();
            this.P = 0.0f;
            this.O = 0.0f;
            pmb pmbVar = this.t0;
            ImageReceiver imageReceiver = pmbVar.b;
            if (imageReceiver != null) {
                imageReceiver.v0(true, true);
            }
            ImageReceiver imageReceiver2 = pmbVar.c;
            if (imageReceiver2 != null) {
                imageReceiver2.v0(true, true);
            }
            pmbVar.c = null;
            pmbVar.b = null;
            hmb hmbVar = this.w;
            if (hmbVar != null) {
                hmbVar.a(true);
            }
            this.J0.e();
            k40 k40Var = this.G0;
            if (k40Var != null) {
                k40Var.m();
            }
            M();
            if (this.b) {
                bm.E2(this.s);
            } else {
                this.n.removeView(this.s);
            }
            this.s = null;
            q();
            this.n0 = false;
            this.d = false;
            l();
            qe8 qe8Var = this.o1;
            if (qe8Var != null) {
                qe8Var.run();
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
