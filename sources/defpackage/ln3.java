package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
public class ln3 extends bh9 implements ui3 {
    public boolean H;
    public boolean I;
    public final int J;
    public boolean K;
    public boolean L;
    public long M;
    public boolean N;
    public wm3 O;
    public gl3 P;
    public Drawable S;
    public final in3 T;
    public boolean U;
    public final an3 V;
    public boolean W;
    public final TLRPC.RequestPeerType X;
    public boolean Y;
    public final long Z;
    public final Context c;
    public ArrayList d;
    public boolean d0;
    public boolean e;
    public int f;
    public int h;
    public boolean n;
    public final int r;
    public long s;
    public int w;
    public final boolean x;
    public final ArrayList y;
    public ArrayList Q = new ArrayList();
    public ArrayList R = new ArrayList();
    public int a0 = 10;
    public final LongSparseIntArray b0 = new LongSparseIntArray();
    public final HashMap c0 = new HashMap();
    public int e0 = -1;

    static {
        boolean z = z21.a;
    }

    public ln3(an3 an3Var, Context context, int i, int i2, boolean z, ArrayList arrayList, int i3, TLRPC.RequestPeerType requestPeerType) {
        boolean z2;
        this.c = context;
        this.V = an3Var;
        this.h = i;
        this.r = i2;
        this.x = z;
        if (i2 == 0 && i == 0 && !z) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.H = z2;
        this.y = arrayList;
        this.J = i3;
        this.Z = an3Var.d3;
        if (i2 == 0) {
            ?? obj = new Object();
            obj.a = new HashSet();
            obj.b = new HashSet();
            obj.c = new HashSet();
            obj.d = new ArrayList();
            obj.e = new sd(obj, (byte) 28);
            this.T = obj;
        }
        this.X = requestPeerType;
    }

    public static void E(View view, Drawable drawable) {
        if (drawable != null) {
            try {
                ane.x(view, drawable, yle.V6, null, PorterDuff.Mode.MULTIPLY);
            } catch (Exception e) {
                ug4.g(e, true);
                return;
            }
        }
        int i = yle.U6;
        ic3 ic3Var = new ic3((byte) 25);
        ic3 ic3Var2 = new ic3((byte) 24);
        int P = ane.P(i, -1, 0, 0.0f, null);
        ic3Var2.a(P, view);
        ume w = ane.w(101, view);
        w.c(i, -1, 0, 0.0f, null);
        w.n = ic3Var;
        w.o = ic3Var2;
        w.m = false;
        w.g = P;
    }

    @Override
    public final boolean D(ci9 ci9Var) {
        int i = ci9Var.f;
        if (i != 1 && i != 5 && i != 3 && i != 8 && i != 7 && i != 10 && i != 11 && i != 13 && i != 15 && i != 16 && i != 18 && i != 19 && i != 20) {
            return true;
        }
        return false;
    }

    public final int F() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ln3.F():int");
    }

    public final int G(long j) {
        for (int i = 0; i < this.Q.size(); i++) {
            if (((jn3) this.Q.get(i)).c != null && ((jn3) this.Q.get(i)).c.id == j) {
                return i;
            }
        }
        return -1;
    }

    public final int H(int i) {
        if (this.I) {
            i--;
        }
        if (this.H) {
            i = eu2.l(2, i, mk7.w1(this.J).s);
        }
        if (this.n && this.h == 3) {
            i--;
        }
        int i2 = this.h;
        if (i2 != 11 && i2 != 13) {
            if (i2 == 12) {
                return i - 1;
            }
            return i;
        }
        return i - 2;
    }

    public final sj7 I() {
        int i = this.h;
        if (i != 7 && i != 8) {
            return null;
        }
        return mk7.w1(this.J).Q[this.h - 7];
    }

    public final Object J(int i) {
        if (i >= 0 && i < this.Q.size()) {
            jn3 jn3Var = (jn3) this.Q.get(i);
            String str = jn3Var.l;
            zzb zzbVar = jn3Var.e;
            if (str != null) {
                return str;
            }
            bxb bxbVar = jn3Var.m;
            if (bxbVar != null) {
                return bxbVar;
            }
            k2d k2dVar = jn3Var.n;
            if (k2dVar != null) {
                return k2dVar;
            }
            g0c g0cVar = jn3Var.c;
            if (g0cVar != null) {
                return g0cVar;
            }
            if (zzbVar != null) {
                return mk7.w1(this.J).b2(Long.valueOf(zzbVar.user_id));
            }
            xnc xncVar = jn3Var.d;
            if (xncVar != null) {
                return xncVar;
            }
            return null;
        }
        return null;
    }

    public final void N(ch9 ch9Var, boolean z) {
        this.N = z;
        for (int i = 0; i < ch9Var.getChildCount(); i++) {
            if (ch9Var.getChildAt(i) instanceof yi3) {
                ((yi3) ch9Var.getChildAt(i)).e = z;
            }
        }
        for (int i2 = 0; i2 < ch9Var.getCachedChildCount(); i2++) {
            if (ch9Var.S(i2) instanceof yi3) {
                ((yi3) ch9Var.S(i2)).e = z;
            }
        }
        for (int i3 = 0; i3 < ch9Var.getHiddenChildCount(); i3++) {
            if (ch9Var.Z(i3) instanceof yi3) {
                ((yi3) ch9Var.Z(i3)).e = z;
            }
        }
        for (int i4 = 0; i4 < ch9Var.getAttachedScrapChildCount(); i4++) {
            if (ch9Var.R(i4) instanceof yi3) {
                ((yi3) ch9Var.R(i4)).e = z;
            }
        }
    }

    public boolean O() {
        return false;
    }

    public final void P(boolean z) {
        int i = this.J;
        if (this.d != null) {
            if (!z || SystemClock.elapsedRealtime() - this.M >= 2000) {
                this.M = SystemClock.elapsedRealtime();
                try {
                    int currentTime = ConnectionsManager.getInstance(i).getCurrentTime();
                    Collections.sort(this.d, new lw2(mk7.w1(i), currentTime, (byte) 1));
                    if (z) {
                        f();
                    }
                } catch (Exception e) {
                    ug4.g(e, true);
                }
            }
        }
    }

    public final void Q() {
        boolean z;
        if (this.r == 0 && this.h == 0 && !this.x && !mk7.w1(this.J).s.isEmpty()) {
            z = true;
        } else {
            z = false;
        }
        this.H = z;
    }

    public final void R() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ln3.R():void");
    }

    public final void S(cl3 cl3Var) {
        if (this.d0) {
            return;
        }
        this.d0 = true;
        ArrayList arrayList = new ArrayList();
        this.R = arrayList;
        arrayList.addAll(this.Q);
        R();
        ArrayList arrayList2 = new ArrayList(this.Q);
        ArrayList arrayList3 = this.R;
        this.Q = arrayList3;
        t62 t62Var = new t62(this, arrayList2, (byte) 1);
        arrayList3.size();
        xo2 a = p88.a(t62Var, true);
        this.d0 = false;
        if (cl3Var != null) {
            cl3Var.run();
        }
        this.Q = arrayList2;
        a.c(this);
    }

    @Override
    public final int b() {
        int size = this.Q.size();
        this.w = size;
        return size;
    }

    @Override
    public final long c(int i) {
        return ((jn3) this.Q.get(i)).k;
    }

    @Override
    public final int d(int i) {
        return ((jn3) this.Q.get(i)).a;
    }

    @Override
    public void f() {
        if (this.d0) {
            this.Q = new ArrayList();
        }
        this.d0 = false;
        R();
        super.f();
    }

    @Override
    public final void k(yi3 yi3Var) {
        int i = this.J;
        mk7.w1(i);
        if (mk7.w1(i).S1().J(yi3Var.getDialogId())) {
            an3 an3Var = this.V;
            an3Var.getOrCreateStoryViewer().getClass();
            an3Var.getOrCreateStoryViewer().H(an3Var.getParentActivity(), yi3Var.getDialogId(), fgb.a((ch9) yi3Var.getParent()));
        }
    }

    @Override
    public final boolean l() {
        return this.y.isEmpty();
    }

    @Override
    public final void r() {
        boolean z;
        xfb S1 = mk7.w1(this.J).S1();
        ArrayList arrayList = S1.h;
        if (arrayList.isEmpty()) {
            return;
        }
        if (S1.D(0, gj3.n(((flc) arrayList.get(0)).peer)) != 0) {
            z = true;
        } else {
            z = false;
        }
        ArrayList arrayList2 = new ArrayList();
        for (int i = 0; i < arrayList.size(); i++) {
            long n = gj3.n(((flc) arrayList.get(i)).peer);
            if (!z || S1.D(0, n) != 0) {
                arrayList2.add(Long.valueOf(n));
            }
        }
        this.V.getOrCreateStoryViewer().K(this.c, null, arrayList2, 0, null, null, new fgb(this.O, true), false);
    }

    @Override
    public final void t(defpackage.ci9 r29, int r30) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ln3.t(ci9, int):void");
    }

    @Override
    public final void u(yi3 yi3Var) {
        this.V.k5(yi3Var);
    }

    @Override
    public final ci9 x(ViewGroup viewGroup, int i) {
        ule uleVar;
        View view;
        ?? lp4Var;
        int i2;
        int i3;
        yi3 yi3Var;
        int i4;
        int i5 = 7;
        an3 an3Var = this.V;
        long j = this.Z;
        Context context = this.c;
        switch (i) {
            case 0:
            case 21:
                int i6 = this.h;
                if (i6 != 2 && i6 != 15) {
                    uleVar = null;
                    ?? yi3Var2 = new yi3(an3Var, this.c, false, this.J, null);
                    if (O()) {
                        fn3 fn3Var = new fn3(this, (byte) 0);
                        yi3Var2.M1 = true;
                        yi3Var2.N1 = fn3Var;
                    }
                    yi3Var2.setArchivedPullAnimation(this.P);
                    yi3Var2.setPreloader(this.T);
                    yi3Var2.setDialogCellDelegate(this);
                    yi3Var2.setIsTransitionSupport(this.W);
                    if (i == 21) {
                        yi3Var2.J = new poa(yi3Var2.getContext(), yi3Var2, false, 2131231217, yi3Var2.N4);
                        yi3Var2.I = true;
                    }
                    if (j != 0) {
                        yi3Var2.R0 = true;
                    }
                    view = yi3Var2;
                } else {
                    uleVar = null;
                    view = new l59(context, null);
                }
                yi3Var = view;
                if (this.h == 15) {
                    ane.h(yle.X5, uleVar, view);
                    yi3Var = view;
                    break;
                }
                break;
            case 1:
            case 13:
                lp4Var = new lp4(context, null);
                lp4Var.setIsSingleCell(true);
                if (i == 13) {
                    i5 = 18;
                }
                lp4Var.setViewType(i5);
                if (i5 == 18) {
                    lp4Var.setIgnoreHeightCheck(true);
                }
                if (i == 13) {
                    lp4Var.setItemsCount((int) ((nm.q.y * 0.5f) / nm.M(64.0f)));
                }
                yi3Var = lp4Var;
                break;
            case 2:
                ?? bm5Var = new bm5(context);
                bm5Var.setText(fj6.M0(2131745891, null));
                TextView textView = new TextView(context);
                eu2.t(textView, 1, 15.0f);
                nu8.y(textView, yle.F6, null, null, 2131745890);
                if (fj6.a0) {
                    i2 = 3;
                } else {
                    i2 = 5;
                }
                textView.setGravity(i2 | 16);
                if (fj6.a0) {
                    i3 = 3;
                } else {
                    i3 = 5;
                }
                bm5Var.addView(textView, euh.d(-1, -1.0f, i3 | 48, 17.0f, 15.0f, 17.0f, 0.0f));
                textView.setOnClickListener(new uh3(this, (byte) 3));
                yi3Var = bm5Var;
                break;
            case 3:
                ViewGroup a6Var = new a6(context, (byte) 13);
                ane.h(yle.U6, null, a6Var);
                View view2 = new View(context);
                ane.Z(view2, context, 2131231238, yle.V6);
                a6Var.addView(view2, euh.c(-1.0f, -1));
                yi3Var = a6Var;
                break;
            case 4:
                ?? hh0Var = new hh0(context);
                ImageReceiver imageReceiver = new ImageReceiver(hh0Var);
                hh0Var.f = imageReceiver;
                hh0Var.h = new sd0((ule) null);
                hh0Var.w = nm.M(40.0f);
                hh0Var.I = nm.M(10.0f);
                hh0Var.K = t9f.w0;
                yle.Q(context);
                imageReceiver.o0(nm.M(26.0f));
                yi3Var = hh0Var;
                break;
            case 5:
                yi3Var = new yn3(context);
                break;
            case 6:
                yi3Var = new q9f(context, 8, 0, false);
                break;
            case 7:
                View bm5Var2 = new bm5(context);
                yi3Var = bm5Var2;
                if (!an3Var.R0) {
                    bm5Var2.setPadding(0, 0, 0, nm.M(12.0f));
                    yi3Var = bm5Var2;
                    break;
                }
                break;
            case 8:
                View tmaVar = new tma(context, (y69) null);
                Drawable Y0 = yle.Y0(context, 2131231238, yle.V6);
                wo2 wo2Var = new wo2(new ColorDrawable(yle.v0(null, yle.U6, false)), Y0);
                wo2Var.x = true;
                tmaVar.setBackgroundDrawable(wo2Var);
                E(tmaVar, Y0);
                yi3Var = tmaVar;
                break;
            case 9:
            case 12:
            default:
                View pieVar = new pie(context);
                yi3Var = pieVar;
                if (this.h == 15) {
                    ane.h(yle.X5, null, pieVar);
                    yi3Var = pieVar;
                    break;
                }
                break;
            case 10:
                yi3Var = new kn3(this, context);
                break;
            case 11:
                View hn3Var = new hn3(this, context);
                Drawable Y02 = yle.Y0(context, 2131231238, yle.V6);
                wo2 wo2Var2 = new wo2(new ColorDrawable(yle.v0(null, yle.U6, false)), Y02);
                wo2Var2.x = true;
                hn3Var.setBackgroundDrawable(wo2Var2);
                E(hn3Var, Y02);
                yi3Var = hn3Var;
                break;
            case 14:
                bm5 bm5Var3 = new bm5(this.c, yle.Z6, 16, 0, false, null);
                bm5Var3.setHeight(32);
                bm5Var3.setClickable(false);
                yi3Var = bm5Var3;
                break;
            case 15:
                ?? linearLayout = new LinearLayout(context);
                linearLayout.b = new ArrayList();
                linearLayout.setOrientation(1);
                ane.h(yle.U6, null, linearLayout);
                yi3Var = linearLayout;
                break;
            case 16:
                yi3Var = new gn3(this, context);
                break;
            case 17:
                yi3Var = new zn3(context);
                break;
            case 18:
                lp4Var = new h82(context, (byte) 7);
                yi3Var = lp4Var;
                break;
            case 19:
                ViewGroup kn3Var = new kn3(this, context);
                kn3Var.addView(new kt(this.c, this.J, null, new en3(this, (byte) 1), null), euh.d(-1, -1.0f, 17, 0.0f, -40.0f, 0.0f, 0.0f));
                yi3Var = kn3Var;
                break;
            case 20:
                yi3Var = new kd5(context, null);
                break;
            case 22:
                yi3Var = new bm5(context);
                break;
            case 23:
                yi3 yi3Var3 = new yi3(an3Var, this.c, false, this.J, null);
                if (j != 0) {
                    yi3Var3.R0 = true;
                    yi3Var3.S0 = true;
                }
                yi3Var = yi3Var3;
                break;
        }
        if (i != 5 && i != 19) {
            i4 = -2;
        } else {
            i4 = -1;
        }
        yi3Var.setLayoutParams(new oh9(-1, i4));
        return new ci9(yi3Var);
    }

    @Override
    public final void y(ci9 ci9Var) {
        View view = ci9Var.a;
        if (view instanceof yi3) {
            yi3 yi3Var = (yi3) view;
            yi3Var.a0(this.L, false);
            yi3Var.c0(this.y.contains(Long.valueOf(yi3Var.getDialogId())), false);
        }
    }

    public void K() {
    }

    public void L() {
    }

    public void M(k2d k2dVar) {
    }

    public void o(yi3 yi3Var) {
    }

    public void v(yi3 yi3Var) {
    }
}
