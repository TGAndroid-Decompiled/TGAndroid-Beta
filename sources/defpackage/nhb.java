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
public final class nhb implements jr7, kg0 {
    public static boolean A1;
    public static boolean D1;
    public static boolean x1;
    public static TL_stories.StoryItem z1;
    public mhb A0;
    public dd6 B0;
    public fhb C0;
    public SurfaceView D0;
    public ed6 E0;
    public boolean F;
    public Uri F0;
    public ValueAnimator G;
    public m30 G0;
    public ValueAnimator H;
    public boolean H0;
    public ValueAnimator I;
    public boolean I0;
    public long J;
    public final on J0;
    public int K;
    public boolean K0;
    public float L;
    public boolean L0;
    public float M;
    public final ArrayList M0;
    public ibb N;
    public boolean N0;
    public float O;
    public wab O0;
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
    public final fa8 b1;
    public float c0;
    public boolean c1;
    public boolean d0;
    public zbb d1;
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
    public ubb n1;
    public dhb o0;
    public fa8 o1;
    public boolean p1;
    public int q0;
    public float q1;
    public WindowManager.LayoutParams r;
    public boolean r0;
    public boolean r1;
    public bhb s;
    public float s0;
    public boolean s1;
    public final khb t0;
    public long t1;
    public jhb u0;
    public mj9 u1;
    public Dialog v0;
    public ValueAnimator v1;
    public chb w;
    public kg0 w0;
    public boolean w1;
    public b9a x;
    public boolean x0;
    public boolean y;
    public final ArrayList y0;
    public hx z0;
    public static final ArrayList y1 = new ArrayList();
    public static float B1 = 1.0f;
    public static boolean C1 = true;
    public static final LongSparseArray E1 = new LongSparseArray();
    public boolean a = vja.Y;
    public boolean b = true;
    public boolean c = false;
    public boolean d = false;
    public boolean e = true;
    public final d73 E = new d73();
    public final RectF U = new RectF();
    public final float[] p0 = new float[2];

    public nhb(e eVar) {
        ?? obj = new Object();
        obj.k = 1.0f;
        this.t0 = obj;
        this.y0 = new ArrayList();
        this.H0 = true;
        this.J0 = new on((int[]) null);
        this.M0 = new ArrayList();
        this.Z0 = false;
        this.b1 = new fa8(this, (byte) 4);
        this.e1 = new LongSparseIntArray();
        new Paint(1);
        this.f = eVar;
    }

    public static boolean B(a87 a87Var) {
        if (z1 != null) {
            if ((a87Var.D == 23 || a87Var.Y4()) && !A1 && z1.messageId == a87Var.e1() && z1.messageType != 3) {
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nhb.C():void");
    }

    public final void D(boolean z) {
        int i;
        Activity X = gl.X(this.f.getContext());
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

    public final void E(int i, Context context, TL_stories.StoryItem storyItem, lbb lbbVar) {
        if (storyItem != null) {
            this.h = i;
            if (storyItem.dialogId <= 0 || fg7.s1(i).X1(Long.valueOf(storyItem.dialogId)) != null) {
                if (storyItem.dialogId < 0 && fg7.s1(this.h).M0(Long.valueOf(-storyItem.dialogId)) == null) {
                    return;
                }
                ArrayList arrayList = new ArrayList();
                arrayList.add(Long.valueOf(storyItem.dialogId));
                F(i, context, storyItem, arrayList, 0, null, null, lbbVar, false);
            }
        }
    }

    public final void F(int i, Context context, TL_stories.StoryItem storyItem, ArrayList arrayList, int i2, wab wabVar, TL_stories.PeerStories peerStories, jhb jhbVar, boolean z) {
        boolean z2;
        boolean z3;
        int i3;
        boolean z4;
        boolean z5;
        OnBackInvokedDispatcher findOnBackInvokedDispatcher;
        boolean D12 = gl.D1(context);
        ArrayList arrayList2 = this.y0;
        if (!D12) {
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
        mhb mhbVar = this.A0;
        if (mhbVar != null) {
            mhbVar.setSpeed(1.0f);
        }
        boolean z6 = false;
        if (!gl.P1() && !this.r1) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.b = z2;
        if (vja.Y && z2) {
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
        if (storyItem != null && wabVar == null && peerStories == null) {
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
        this.O0 = wabVar;
        this.Q0 = peerStories;
        this.u0 = jhbVar;
        this.R0 = z;
        this.h = i;
        this.X = 0.0f;
        this.Y = 0.0f;
        dhb dhbVar = this.o0;
        if (dhbVar != null) {
            dhbVar.setHorizontalProgressToDismiss(0.0f);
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
        gl.r(this.b1);
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        this.r = layoutParams;
        layoutParams.height = -1;
        layoutParams.format = -3;
        layoutParams.width = -1;
        layoutParams.gravity = 51;
        layoutParams.type = 99;
        layoutParams.softInputMode = 16;
        gl.m(layoutParams);
        this.r.flags = -2147417728;
        this.H0 = false;
        this.c1 = false;
        e Q = LaunchActivity.Q();
        if (this.s == null) {
            this.j0 = new GestureDetector(new xgb(this));
            this.s = new bhb(this, context, Q);
        }
        if (this.w == null) {
            this.w = new chb(this, context);
            dhb dhbVar2 = new dhb(this, this.h, context, this, this.E);
            this.o0 = dhbVar2;
            dhbVar2.setDelegate(new ehb(this, wabVar, arrayList, context));
            this.w.addView(this.o0, uxe.e(-1, -1, 1));
            this.z0 = new hx(context);
            if (this.a) {
                SurfaceView surfaceView = new SurfaceView(context);
                this.D0 = surfaceView;
                surfaceView.setZOrderMediaOverlay(false);
                this.D0.setZOrderOnTop(false);
                this.z0.addView(this.D0);
            } else {
                fhb fhbVar = new fhb(this, context);
                this.C0 = fhbVar;
                this.z0.addView(fhbVar);
            }
            ed6 ed6Var = new ed6(context, this.h);
            this.E0 = ed6Var;
            ed6Var.setVisibility(8);
            this.z0.addView(this.E0);
            ?? view = new View(context);
            Paint paint = new Paint(1);
            view.a = paint;
            view.c = new zoa((Object) view, (byte) 8);
            view.d = new lm((View) view);
            view.e = new lm((View) view);
            paint.setColor(-1);
            this.d1 = view;
            this.w.addView((View) view, uxe.d(-1, -1.0f, 0, 4.0f, 0.0f, 4.0f, 0.0f));
        }
        ed6 ed6Var2 = this.E0;
        if (ed6Var2 != null) {
            ed6Var2.setAccount(this.h);
        }
        gl.C2(this.z0);
        this.s.addView(this.z0);
        SurfaceView surfaceView2 = this.D0;
        if (surfaceView2 != null) {
            surfaceView2.setVisibility(4);
        }
        gl.C2(this.w);
        this.s.addView(this.w);
        this.s.setClipChildren(false);
        if (this.N0) {
            W();
        }
        dhb dhbVar3 = this.o0;
        if (wabVar != null) {
            dhbVar3.D(this.h, wabVar.d, wabVar.h());
        } else {
            int i4 = this.h;
            dhbVar3.B0 = arrayList;
            dhbVar3.z0 = i4;
            dhbVar3.setAdapter(null);
            dhbVar3.setAdapter(dhbVar3.A0);
            dhbVar3.setCurrentItem(i2);
            dhbVar3.D0 = true;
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
        chb chbVar = this.w;
        cla claVar = new cla(this, (byte) 22);
        WeakHashMap weakHashMap = lmc.a;
        dmc.i(chbVar, claVar);
        boolean z7 = this.b;
        bhb bhbVar = this.s;
        if (z7) {
            gl.C2(bhbVar);
            this.s.setTag(2131296649, new Object());
            Q.getLayoutContainer().addView(this.s);
            if (!this.c) {
                gl.W2(Q.getParentActivity(), Q.getClassGuid());
            }
        } else {
            bhbVar.setFocusable(false);
            this.w.setFocusable(false);
            this.w.setSystemUiVisibility(1792);
            gl.t3(this.n, this.s, this.r);
            this.n.addView(this.s, this.r);
            if (Build.VERSION.SDK_INT >= 33 && (findOnBackInvokedDispatcher = this.s.findOnBackInvokedDispatcher()) != null) {
                findOnBackInvokedDispatcher.registerOnBackInvokedCallback(0, new to(this, (byte) 4));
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
            gl.u1(Q.getFragmentView());
        }
    }

    public final void G(Context context, int i, wab wabVar, lbb lbbVar) {
        this.h = bgc.t0;
        ArrayList arrayList = new ArrayList();
        arrayList.add(Long.valueOf(wabVar.d));
        this.P0 = i;
        K(context, null, arrayList, 0, wabVar, null, lbbVar, false);
    }

    public final void H(Context context, long j, jhb jhbVar) {
        ArrayList<TL_stories.StoryItem> arrayList;
        this.h = bgc.t0;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(Long.valueOf(j));
        dbb O1 = fg7.s1(this.h).O1();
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
                if (tbb.w(i, arrayList.get(i2))) {
                    x.stories.remove(i2);
                    i2--;
                }
                i2++;
            }
            if (arrayList.isEmpty() && !O1.K(j)) {
                O1.g.remove(x);
                O1.h.remove(x);
                nr7.f(i).k(nr7.y5, new Object[0]);
            }
        }
        K(context, null, arrayList2, 0, null, null, jhbVar, false);
    }

    public final void I(Context context, TL_stories.PeerStories peerStories, mi4 mi4Var) {
        ArrayList<TL_stories.StoryItem> arrayList;
        if (peerStories != null && (arrayList = peerStories.stories) != null && !arrayList.isEmpty()) {
            this.h = bgc.t0;
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(Long.valueOf(bh3.n(peerStories.peer)));
            K(context, peerStories.stories.get(0), arrayList2, 0, null, peerStories, mi4Var, false);
            return;
        }
        this.y0.clear();
    }

    public final void J(Context context, TL_stories.StoryItem storyItem, lbb lbbVar) {
        E(bgc.t0, context, storyItem, lbbVar);
    }

    public final void K(Context context, TL_stories.StoryItem storyItem, ArrayList arrayList, int i, wab wabVar, TL_stories.PeerStories peerStories, jhb jhbVar, boolean z) {
        F(bgc.t0, context, storyItem, arrayList, i, wabVar, peerStories, jhbVar, z);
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
        mhb mhbVar = this.A0;
        if (mhbVar != null) {
            mhbVar.release(null);
            this.A0 = null;
        }
        ed6 ed6Var = this.E0;
        if (ed6Var != null) {
            ed6Var.e(0L, null);
        }
        dd6 dd6Var = this.B0;
        if (dd6Var != null && !hd6.a(dd6Var)) {
            dd6 dd6Var2 = this.B0;
            if (dd6Var2.n) {
                dd6Var2.d();
            } else {
                dd6Var2.h();
            }
        }
        this.B0 = null;
        hd6 hd6Var = hd6.E;
        if (hd6Var != null && hd6Var.c == this) {
            hd6Var.c = null;
            fd6 fd6Var = hd6Var.w;
            LaunchActivity launchActivity = hd6Var.x;
            if (launchActivity != null) {
                if (launchActivity != null) {
                    launchActivity.a1.remove(fd6Var);
                }
                hd6Var.x = null;
            }
            aj8 aj8Var = hd6Var.a;
            if (aj8Var != null && aj8Var.f()) {
                aj8 aj8Var2 = hd6Var.a;
                if (aj8Var2.c == 0) {
                    hd6Var.a = null;
                    hd6Var.c(null);
                    aj8Var2.h();
                }
            }
        }
        int i = 0;
        while (true) {
            arrayList = this.M0;
            if (i >= arrayList.size()) {
                break;
            }
            ((mhb) arrayList.get(i)).release(null);
            i++;
        }
        arrayList.clear();
        gl6 gl6Var = fg7.s1(this.h).O1().m;
        for (int i2 = 0; i2 < gl6Var.m(); i2++) {
            ((koc) gl6Var.n(i2)).b(false);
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
            zoa zoaVar = this.d1.c;
            gl.r(zoaVar);
            zoaVar.run();
        }
        U();
    }

    public final void P(boolean z) {
        xa8 currentPeerView;
        xa8 currentPeerView2;
        wa8 wa8Var;
        mhb mhbVar;
        m30 m30Var;
        if (this.a1 != z) {
            this.a1 = z;
            if (z && !this.f1 && (currentPeerView2 = this.o0.getCurrentPeerView()) != null && (wa8Var = currentPeerView2.E1) != null && !wa8Var.f && wa8Var.b == null) {
                if (!this.l0 && !this.k0 && (m30Var = this.G0) != null && ((mhb) m30Var.c) != null) {
                    currentPeerView2.S0.invalidate();
                    jx0.IMPACT_LIGHT.a();
                }
                m30 m30Var2 = this.G0;
                if (m30Var2 != null && (mhbVar = (mhb) m30Var2.c) != null && !this.l0) {
                    mhbVar.setSeeking(true);
                }
                this.l0 = true;
            }
            U();
            dhb dhbVar = this.o0;
            if (dhbVar != null && (currentPeerView = dhbVar.getCurrentPeerView()) != null) {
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
                Typeface typeface = gl.a;
                if (Build.VERSION.SDK_INT >= 26) {
                    z2 = azd.a(window.getDecorView().getSystemUiVisibility(), 16);
                } else {
                    z2 = false;
                }
                this.x0 = z2;
            }
            if (this.x0) {
                gl.i3(launchActivity, !z);
            }
        }
    }

    public final void R() {
        wb wbVar;
        gv3 editField;
        xa8 currentPeerView = this.o0.getCurrentPeerView();
        if (currentPeerView != null && currentPeerView.R1 != null && (((wbVar = currentPeerView.R2) == null || wbVar.getVisibility() != 0) && (editField = currentPeerView.R1.getEditField()) != null)) {
            editField.requestFocus();
            gl.F3(editField);
            gl.e3(new fa8(this, (byte) 6), 200L);
            return;
        }
        h();
    }

    public final void S() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nhb.S():void");
    }

    public final void T() {
        boolean z = D1;
        D1 = !z;
        mhb mhbVar = this.A0;
        int i = 0;
        if (mhbVar != null) {
            mhbVar.setAudioEnabled(z, false);
        }
        while (true) {
            ArrayList arrayList = this.M0;
            if (i >= arrayList.size()) {
                break;
            }
            ((mhb) arrayList.get(i)).setAudioEnabled(!D1, true);
            i++;
        }
        xa8 currentPeerView = this.o0.getCurrentPeerView();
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
        mhb mhbVar = this.A0;
        if (mhbVar != null) {
            if (A) {
                mhbVar.pause();
            } else {
                mhbVar.play(B1);
            }
        }
        this.o0.E0 = (this.y || this.H0 || this.I0 || this.a1 || this.f1 || this.f0 != 0.0f || this.j1) ? false : false;
    }

    public final void V() {
        float l = Utilities.l(Math.abs(Math.max(this.Y, this.X) / gl.M(80.0f)));
        if (this.W != l) {
            this.W = l;
            l();
            xa8 currentPeerView = this.o0.getCurrentPeerView();
            if (currentPeerView != null && currentPeerView.n2) {
                currentPeerView.invalidate();
            }
            dd6 dd6Var = this.B0;
            if (dd6Var != null) {
                dd6Var.F((1.0f - this.W) * this.V);
            }
        }
        bhb bhbVar = this.s;
        if (bhbVar != null) {
            bhbVar.invalidate();
        }
    }

    public final void W() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nhb.W():void");
    }

    @Override
    public final void a(boolean z) {
        o(true);
    }

    public final void c(boolean z) {
        boolean z2;
        boolean z3 = r11.a;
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
            ed6 ed6Var = this.E0;
            if (ed6Var != null) {
                ed6Var.setSecure(!z2);
            }
            if (this.b) {
                e eVar = this.f;
                if (eVar.getParentActivity() != null) {
                    if (z2) {
                        eVar.getParentActivity().getWindow().clearFlags(8192);
                        gl.g2();
                        return;
                    }
                    eVar.getParentActivity().getWindow().addFlags(8192);
                    gl.g2();
                    return;
                }
                return;
            }
            WindowManager.LayoutParams layoutParams = this.r;
            if (z2) {
                layoutParams.flags &= -8193;
                gl.g2();
            } else {
                layoutParams.flags |= 8192;
                gl.g2();
            }
            try {
                this.n.updateViewLayout(this.s, this.r);
            } catch (Exception e) {
                ae4.g(e, true);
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
        if (i == nr7.A5) {
            if (this.O0 == ((wab) objArr[0])) {
                w();
                dhb dhbVar = this.o0;
                wab wabVar = this.O0;
                dhbVar.D(this.h, wabVar.d, wabVar.h());
                b9a b9aVar = this.x;
                if (b9aVar != null) {
                    TL_stories.StoryItem selectedStory = b9aVar.getSelectedStory();
                    ArrayList arrayList2 = new ArrayList();
                    int i4 = 0;
                    while (i3 < this.O0.i.size()) {
                        if (selectedStory != null && selectedStory.id == ((a87) this.O0.i.get(i3)).l.id) {
                            i4 = i3;
                        }
                        arrayList2.add(((a87) this.O0.i.get(i3)).l);
                        i3++;
                    }
                    this.x.b(i4, this.O0.d, arrayList2);
                }
            }
        } else if (i == nr7.y5) {
            jhb jhbVar = this.u0;
            if (jhbVar instanceof lbb) {
                lbb lbbVar = (lbb) jhbVar;
                if (lbbVar.r && !lbbVar.n) {
                    dbb O1 = fg7.s1(this.h).O1();
                    if (lbbVar.f) {
                        arrayList = O1.h;
                    } else {
                        arrayList = O1.g;
                    }
                    ArrayList<Long> dialogIds = this.o0.getDialogIds();
                    boolean z = false;
                    for (int i5 = 0; i5 < arrayList.size(); i5++) {
                        long n = bh3.n(((TL_stories.PeerStories) arrayList.get(i5)).peer);
                        if ((!lbbVar.h || O1.K(n)) && !dialogIds.contains(Long.valueOf(n))) {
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
            b9a b9aVar2 = this.x;
            if (b9aVar2 != null) {
                ArrayList arrayList3 = b9aVar2.h.H;
                while (i3 < arrayList3.size()) {
                    ((b8a) arrayList3.get(i3)).b();
                    i3++;
                }
            }
        } else {
            int i6 = nr7.c1;
            if (i != i6 && i != nr7.d1) {
                if (i == nr7.z5) {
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
                mhb mhbVar = this.A0;
                if (mhbVar != null) {
                    this.t1 = mhbVar.currentPosition;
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
        return yn2.f((((1.0f - this.W) * 0.5f) + 0.5f) * this.V, i, -16777216);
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
            b9a b9aVar = this.x;
            if (b9aVar != null) {
                b9aVar.setKeyboardHeight(i);
            }
        }
    }

    public final void h() {
        if (this.I == null) {
            this.k0 = false;
            this.m0 = false;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.a0, 0.0f);
            this.I = ofFloat;
            ofFloat.addUpdateListener(new vgb(this, (byte) 2));
            this.I.addListener(new wgb(this, (byte) 1));
            this.I.setDuration(250L);
            this.I.setInterpolator(gb.w);
            this.I.start();
        }
    }

    @Override
    public final boolean i() {
        return this.K0;
    }

    @Override
    public final p31 j() {
        return null;
    }

    public final void k(boolean z) {
        if (this.v1 == null) {
            if (this.q0 != 0) {
                gl.u1(this.x);
                return;
            }
            float f = 0.0f;
            if (!this.d0 && this.f0 == 0.0f) {
                return;
            }
            this.J0.d();
            if (!z) {
                float f2 = this.f0;
                b9a b9aVar = this.x;
                float f3 = b9aVar.c;
                if (f2 == f3) {
                    float f4 = f3 - 1.0f;
                    this.f0 = f4;
                    b9aVar.setOffset(f4);
                }
            }
            float f5 = this.f0;
            if (z) {
                f = this.x.c;
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(f5, f);
            this.v1 = ofFloat;
            ofFloat.addUpdateListener(new vgb(this, (byte) 3));
            this.v1.addListener(new c6a((byte) 6, this, z));
            ValueAnimator valueAnimator = this.v1;
            if (z) {
                valueAnimator.setDuration(350L);
                this.v1.setInterpolator(q53.h);
            } else {
                valueAnimator.setDuration(350L);
                this.v1.setInterpolator(q53.f);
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
            b9a b9aVar = new b9a(this, this.w.getContext());
            this.x = b9aVar;
            this.w.addView(b9aVar, 0);
        }
        xa8 currentPeerView = this.o0.getCurrentPeerView();
        if (currentPeerView != null) {
            if (this.O0 != null) {
                ArrayList arrayList = new ArrayList();
                for (int i = 0; i < this.O0.i.size(); i++) {
                    arrayList.add(((a87) this.O0.i.get(i)).l);
                }
                this.x.b(currentPeerView.getListPosition(), this.O0.d, arrayList);
                return;
            }
            this.x.b(currentPeerView.getSelectedPosition(), currentPeerView.getCurrentPeer(), currentPeerView.getStoryItems());
        }
    }

    public final void o(boolean z) {
        gl.u1(this.s);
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
        ofFloat.addUpdateListener(new vgb(this, (byte) 0));
        if (!z) {
            this.P = 0.0f;
            this.O = 0.0f;
            khb khbVar = this.t0;
            ImageReceiver imageReceiver = khbVar.b;
            if (imageReceiver != null) {
                imageReceiver.v0(true, true);
            }
            ImageReceiver imageReceiver2 = khbVar.c;
            if (imageReceiver2 != null) {
                imageReceiver2.v0(true, true);
            }
            khbVar.c = null;
            khbVar.b = null;
        } else {
            C();
        }
        gl.e3(new fa8(this, (byte) 2), 16L);
        if (this.c1) {
            this.c1 = false;
        }
    }

    @Override
    public final void p() {
        xa8 currentPeerView;
        boolean z = false;
        if (this.f0 != 0.0f) {
            b9a b9aVar = this.x;
            if (b9aVar.y > 0) {
                gl.u1(b9aVar);
                return;
            }
            u8a currentPage = b9aVar.getCurrentPage();
            if (currentPage != null) {
                d8a d8aVar = currentPage.r;
                l8a l8aVar = currentPage.f;
                if (l8aVar != null && l8aVar.a) {
                    l8aVar.a();
                    return;
                } else if (Math.abs(currentPage.c.getTranslationY() - d8aVar.getPaddingTop()) > gl.M(2.0f)) {
                    d8aVar.dispatchTouchEvent(gl.S());
                    d8aVar.C0(0);
                    return;
                }
            }
            k(false);
            return;
        }
        dhb dhbVar = this.o0;
        if (dhbVar != null && (currentPeerView = dhbVar.getCurrentPeerView()) != null) {
            z = currentPeerView.i0();
        }
        if (z) {
            return;
        }
        o(true);
    }

    public final void q() {
        xa8 xa8Var;
        dhb dhbVar = this.o0;
        if (dhbVar != null) {
            ArrayList arrayList = dhbVar.Q0;
            for (int i = 0; i < dhbVar.getChildCount(); i++) {
                View childAt = dhbVar.getChildAt(i);
                if ((childAt instanceof xbb) && (xa8Var = ((xbb) childAt).a) != null && !xa8Var.K3) {
                    xa8Var.K3 = true;
                    p98 p98Var = xa8Var.R1;
                    if (p98Var != null) {
                        p98Var.g1();
                    }
                }
            }
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                xa8 xa8Var2 = (xa8) arrayList.get(i2);
                if (!xa8Var2.K3) {
                    xa8Var2.K3 = true;
                    p98 p98Var2 = xa8Var2.R1;
                    if (p98Var2 != null) {
                        p98Var2.g1();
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
        xa8 currentPeerView = this.o0.getCurrentPeerView();
        if (currentPeerView != null) {
            wa8 wa8Var = currentPeerView.E1;
            if (!wa8Var.h() && wa8Var.e) {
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
            dialog.setOnDismissListener(new se8(this, (byte) 11));
            dialog.show();
            U();
            return true;
        } catch (Throwable th) {
            ae4.g(th, true);
            this.v0 = null;
            return false;
        }
    }

    public final void u(Runnable runnable) {
        if (runnable != null) {
            this.y0.add(runnable);
        }
    }

    public final boolean v(bhb bhbVar, float f, float f2, boolean z) {
        p98 p98Var;
        p98 p98Var2;
        if (bhbVar != null) {
            if (!this.X0) {
                if (this.x == null || this.f0 == 0.0f) {
                    xa8 currentPeerView = this.o0.getCurrentPeerView();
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
                    if (currentPeerView != null && (p98Var2 = currentPeerView.R1) != null && p98Var2.getVisibility() == 0) {
                        if (f2 > currentPeerView.R1.getY() + currentPeerView.getY() + this.o0.getY() + this.w.getY()) {
                            return true;
                        }
                    }
                    if ((currentPeerView != null && (p98Var = currentPeerView.R1) != null && p98Var.X0()) || this.u1 != null) {
                        return true;
                    }
                    return gl.Z(bhbVar, f, f2, currentPeerView);
                }
                return true;
            }
            return true;
        }
        return false;
    }

    public final xa8 w() {
        dhb dhbVar = this.o0;
        if (dhbVar == null) {
            return null;
        }
        return dhbVar.getCurrentPeerView();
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
            gl.u1(this.s);
            this.H0 = true;
            this.K0 = false;
            this.V = 0.0f;
            this.W = 0.0f;
            U();
            this.P = 0.0f;
            this.O = 0.0f;
            khb khbVar = this.t0;
            ImageReceiver imageReceiver = khbVar.b;
            if (imageReceiver != null) {
                imageReceiver.v0(true, true);
            }
            ImageReceiver imageReceiver2 = khbVar.c;
            if (imageReceiver2 != null) {
                imageReceiver2.v0(true, true);
            }
            khbVar.c = null;
            khbVar.b = null;
            chb chbVar = this.w;
            if (chbVar != null) {
                chbVar.a(true);
            }
            this.J0.e();
            m30 m30Var = this.G0;
            if (m30Var != null) {
                m30Var.m();
            }
            M();
            if (this.b) {
                gl.C2(this.s);
            } else {
                this.n.removeView(this.s);
            }
            this.s = null;
            q();
            this.n0 = false;
            this.d = false;
            l();
            fa8 fa8Var = this.o1;
            if (fa8Var != null) {
                fa8Var.run();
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
