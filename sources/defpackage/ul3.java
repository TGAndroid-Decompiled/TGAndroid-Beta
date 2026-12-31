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
public class ul3 extends qb9 implements dh3 {
    public boolean H;
    public boolean I;
    public final int J;
    public boolean K;
    public boolean L;
    public long M;
    public boolean N;
    public fl3 O;
    public qj3 P;
    public Drawable S;
    public final rl3 T;
    public boolean U;
    public final jl3 V;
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
        boolean z = n21.a;
    }

    public ul3(jl3 jl3Var, Context context, int i, int i2, boolean z, ArrayList arrayList, int i3, TLRPC.RequestPeerType requestPeerType) {
        boolean z2;
        this.c = context;
        this.V = jl3Var;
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
        this.Z = jl3Var.d3;
        if (i2 == 0) {
            ?? obj = new Object();
            obj.a = new HashSet();
            obj.b = new HashSet();
            obj.c = new HashSet();
            obj.d = new ArrayList();
            obj.e = new ud(obj, (byte) 28);
            this.T = obj;
        }
        this.X = requestPeerType;
    }

    public static void E(View view, Drawable drawable) {
        if (drawable != null) {
            try {
                bwe.x(view, drawable, ave.V6, null, PorterDuff.Mode.MULTIPLY);
            } catch (Exception e) {
                qe4.g(e, true);
                return;
            }
        }
        int i = ave.U6;
        ta3 ta3Var = new ta3((byte) 25);
        ta3 ta3Var2 = new ta3((byte) 24);
        int P = bwe.P(i, -1, 0, 0.0f, null);
        ta3Var2.b(P, view);
        vve w = bwe.w(101, view);
        w.c(i, -1, 0, 0.0f, null);
        w.n = ta3Var;
        w.o = ta3Var2;
        w.m = false;
        w.g = P;
    }

    @Override
    public final boolean D(rc9 rc9Var) {
        int i = rc9Var.f;
        if (i != 1 && i != 5 && i != 3 && i != 8 && i != 7 && i != 10 && i != 11 && i != 13 && i != 15 && i != 16 && i != 18 && i != 19 && i != 20) {
            return true;
        }
        return false;
    }

    public final int F() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ul3.F():int");
    }

    public final int G(long j) {
        for (int i = 0; i < this.Q.size(); i++) {
            if (((sl3) this.Q.get(i)).c != null && ((sl3) this.Q.get(i)).c.id == j) {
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
            i = os2.l(2, i, gg7.w1(this.J).s);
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

    public final mf7 I() {
        int i = this.h;
        if (i != 7 && i != 8) {
            return null;
        }
        return gg7.w1(this.J).Q[this.h - 7];
    }

    public final Object J(int i) {
        if (i >= 0 && i < this.Q.size()) {
            sl3 sl3Var = (sl3) this.Q.get(i);
            String str = sl3Var.l;
            jub jubVar = sl3Var.e;
            if (str != null) {
                return str;
            }
            iqb iqbVar = sl3Var.m;
            if (iqbVar != null) {
                return iqbVar;
            }
            s8d s8dVar = sl3Var.n;
            if (s8dVar != null) {
                return s8dVar;
            }
            qub qubVar = sl3Var.c;
            if (qubVar != null) {
                return qubVar;
            }
            if (jubVar != null) {
                return gg7.w1(this.J).b2(Long.valueOf(jubVar.user_id));
            }
            arc arcVar = sl3Var.d;
            if (arcVar != null) {
                return arcVar;
            }
            return null;
        }
        return null;
    }

    public final void N(rb9 rb9Var, boolean z) {
        this.N = z;
        for (int i = 0; i < rb9Var.getChildCount(); i++) {
            if (rb9Var.getChildAt(i) instanceof hh3) {
                ((hh3) rb9Var.getChildAt(i)).e = z;
            }
        }
        for (int i2 = 0; i2 < rb9Var.getCachedChildCount(); i2++) {
            if (rb9Var.S(i2) instanceof hh3) {
                ((hh3) rb9Var.S(i2)).e = z;
            }
        }
        for (int i3 = 0; i3 < rb9Var.getHiddenChildCount(); i3++) {
            if (rb9Var.Z(i3) instanceof hh3) {
                ((hh3) rb9Var.Z(i3)).e = z;
            }
        }
        for (int i4 = 0; i4 < rb9Var.getAttachedScrapChildCount(); i4++) {
            if (rb9Var.R(i4) instanceof hh3) {
                ((hh3) rb9Var.R(i4)).e = z;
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
                    Collections.sort(this.d, new wu2(gg7.w1(i), currentTime, (byte) 1));
                    if (z) {
                        f();
                    }
                } catch (Exception e) {
                    qe4.g(e, true);
                }
            }
        }
    }

    public final void Q() {
        boolean z;
        if (this.r == 0 && this.h == 0 && !this.x && !gg7.w1(this.J).s.isEmpty()) {
            z = true;
        } else {
            z = false;
        }
        this.H = z;
    }

    public final void R() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ul3.R():void");
    }

    public final void S(lj3 lj3Var) {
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
        p52 p52Var = new p52(this, arrayList2, (byte) 1);
        arrayList3.size();
        jn2 a = f48.a(p52Var, true);
        this.d0 = false;
        if (lj3Var != null) {
            lj3Var.run();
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
        return ((sl3) this.Q.get(i)).k;
    }

    @Override
    public final int d(int i) {
        return ((sl3) this.Q.get(i)).a;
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
    public final void k(hh3 hh3Var) {
        int i = this.J;
        gg7.w1(i);
        if (gg7.w1(i).S1().J(hh3Var.getDialogId())) {
            jl3 jl3Var = this.V;
            jl3Var.getOrCreateStoryViewer().getClass();
            jl3Var.getOrCreateStoryViewer().H(jl3Var.getParentActivity(), hh3Var.getDialogId(), b9b.a((rb9) hh3Var.getParent()));
        }
    }

    @Override
    public final boolean l() {
        return this.y.isEmpty();
    }

    @Override
    public final void r() {
        boolean z;
        t8b S1 = gg7.w1(this.J).S1();
        ArrayList arrayList = S1.h;
        if (arrayList.isEmpty()) {
            return;
        }
        if (S1.D(0, nth.n(((qnc) arrayList.get(0)).peer)) != 0) {
            z = true;
        } else {
            z = false;
        }
        ArrayList arrayList2 = new ArrayList();
        for (int i = 0; i < arrayList.size(); i++) {
            long n = nth.n(((qnc) arrayList.get(i)).peer);
            if (!z || S1.D(0, n) != 0) {
                arrayList2.add(Long.valueOf(n));
            }
        }
        this.V.getOrCreateStoryViewer().K(this.c, null, arrayList2, 0, null, null, new b9b(this.O, true), false);
    }

    @Override
    public final void t(defpackage.rc9 r29, int r30) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ul3.t(rc9, int):void");
    }

    @Override
    public final void u(hh3 hh3Var) {
        this.V.l5(hh3Var);
    }

    @Override
    public final rc9 x(ViewGroup viewGroup, int i) {
        wue wueVar;
        View view;
        ?? zm4Var;
        int i2;
        int i3;
        hh3 hh3Var;
        int i4;
        int i5 = 7;
        jl3 jl3Var = this.V;
        long j = this.Z;
        Context context = this.c;
        switch (i) {
            case 0:
            case 21:
                int i6 = this.h;
                if (i6 != 2 && i6 != 15) {
                    wueVar = null;
                    ?? hh3Var2 = new hh3(jl3Var, this.c, false, this.J, null);
                    if (O()) {
                        ol3 ol3Var = new ol3(this, (byte) 0);
                        hh3Var2.M1 = true;
                        hh3Var2.N1 = ol3Var;
                    }
                    hh3Var2.setArchivedPullAnimation(this.P);
                    hh3Var2.setPreloader(this.T);
                    hh3Var2.setDialogCellDelegate(this);
                    hh3Var2.setIsTransitionSupport(this.W);
                    if (i == 21) {
                        hh3Var2.J = new dia(hh3Var2.getContext(), hh3Var2, false, 2131231217, hh3Var2.N4);
                        hh3Var2.I = true;
                    }
                    if (j != 0) {
                        hh3Var2.R0 = true;
                    }
                    view = hh3Var2;
                } else {
                    wueVar = null;
                    view = new f09(context, null);
                }
                hh3Var = view;
                if (this.h == 15) {
                    bwe.h(ave.X5, wueVar, view);
                    hh3Var = view;
                    break;
                }
                break;
            case 1:
            case 13:
                zm4Var = new zm4(context, null);
                zm4Var.setIsSingleCell(true);
                if (i == 13) {
                    i5 = 18;
                }
                zm4Var.setViewType(i5);
                if (i5 == 18) {
                    zm4Var.setIgnoreHeightCheck(true);
                }
                if (i == 13) {
                    zm4Var.setItemsCount((int) ((pm.q.y * 0.5f) / pm.M(64.0f)));
                }
                hh3Var = zm4Var;
                break;
            case 2:
                ?? xi5Var = new xi5(context);
                xi5Var.setText(rf6.M0(2131745891, null));
                TextView textView = new TextView(context);
                os2.t(textView, 1, 15.0f);
                qp8.y(textView, ave.F6, null, null, 2131745890);
                if (rf6.a0) {
                    i2 = 3;
                } else {
                    i2 = 5;
                }
                textView.setGravity(i2 | 16);
                if (rf6.a0) {
                    i3 = 3;
                } else {
                    i3 = 5;
                }
                xi5Var.addView(textView, g2i.d(-1, -1.0f, i3 | 48, 17.0f, 15.0f, 17.0f, 0.0f));
                textView.setOnClickListener(new dg3(this, (byte) 3));
                hh3Var = xi5Var;
                break;
            case 3:
                ViewGroup c6Var = new c6(context, (byte) 13);
                bwe.h(ave.U6, null, c6Var);
                View view2 = new View(context);
                bwe.Z(view2, context, 2131231238, ave.V6);
                c6Var.addView(view2, g2i.c(-1.0f, -1));
                hh3Var = c6Var;
                break;
            case 4:
                ?? bh0Var = new bh0(context);
                ImageReceiver imageReceiver = new ImageReceiver(bh0Var);
                bh0Var.f = imageReceiver;
                bh0Var.h = new nd0((wue) null);
                bh0Var.w = pm.M(40.0f);
                bh0Var.I = pm.M(10.0f);
                bh0Var.K = zhf.w0;
                ave.Q(context);
                imageReceiver.o0(pm.M(26.0f));
                hh3Var = bh0Var;
                break;
            case 5:
                hh3Var = new gm3(context);
                break;
            case 6:
                hh3Var = new whf(context, 8, 0, false);
                break;
            case 7:
                View xi5Var2 = new xi5(context);
                hh3Var = xi5Var2;
                if (!jl3Var.R0) {
                    xi5Var2.setPadding(0, 0, 0, pm.M(12.0f));
                    hh3Var = xi5Var2;
                    break;
                }
                break;
            case 8:
                View igaVar = new iga(context, (dd8) null);
                Drawable Y0 = ave.Y0(context, 2131231238, ave.V6);
                in2 in2Var = new in2(new ColorDrawable(ave.v0(null, ave.U6, false)), Y0);
                in2Var.x = true;
                igaVar.setBackgroundDrawable(in2Var);
                E(igaVar, Y0);
                hh3Var = igaVar;
                break;
            case 9:
            case 12:
            default:
                View rreVar = new rre(context);
                hh3Var = rreVar;
                if (this.h == 15) {
                    bwe.h(ave.X5, null, rreVar);
                    hh3Var = rreVar;
                    break;
                }
                break;
            case 10:
                hh3Var = new tl3(this, context);
                break;
            case 11:
                View ql3Var = new ql3(this, context);
                Drawable Y02 = ave.Y0(context, 2131231238, ave.V6);
                in2 in2Var2 = new in2(new ColorDrawable(ave.v0(null, ave.U6, false)), Y02);
                in2Var2.x = true;
                ql3Var.setBackgroundDrawable(in2Var2);
                E(ql3Var, Y02);
                hh3Var = ql3Var;
                break;
            case 14:
                xi5 xi5Var3 = new xi5(this.c, ave.Z6, 16, 0, false, null);
                xi5Var3.setHeight(32);
                xi5Var3.setClickable(false);
                hh3Var = xi5Var3;
                break;
            case 15:
                ?? linearLayout = new LinearLayout(context);
                linearLayout.b = new ArrayList();
                linearLayout.setOrientation(1);
                bwe.h(ave.U6, null, linearLayout);
                hh3Var = linearLayout;
                break;
            case 16:
                hh3Var = new pl3(this, context);
                break;
            case 17:
                hh3Var = new hm3(context);
                break;
            case 18:
                zm4Var = new b72(context, (byte) 7);
                hh3Var = zm4Var;
                break;
            case 19:
                ViewGroup tl3Var = new tl3(this, context);
                tl3Var.addView(new mt(this.c, this.J, null, new nl3(this, (byte) 1), null), g2i.d(-1, -1.0f, 17, 0.0f, -40.0f, 0.0f, 0.0f));
                hh3Var = tl3Var;
                break;
            case 20:
                hh3Var = new qa5(context, null);
                break;
            case 22:
                hh3Var = new xi5(context);
                break;
            case 23:
                hh3 hh3Var3 = new hh3(jl3Var, this.c, false, this.J, null);
                if (j != 0) {
                    hh3Var3.R0 = true;
                    hh3Var3.S0 = true;
                }
                hh3Var = hh3Var3;
                break;
        }
        if (i != 5 && i != 19) {
            i4 = -2;
        } else {
            i4 = -1;
        }
        hh3Var.setLayoutParams(new dc9(-1, i4));
        return new rc9(hh3Var);
    }

    @Override
    public final void y(rc9 rc9Var) {
        View view = rc9Var.a;
        if (view instanceof hh3) {
            hh3 hh3Var = (hh3) view;
            hh3Var.Y(this.L, false);
            hh3Var.a0(this.y.contains(Long.valueOf(hh3Var.getDialogId())), false);
        }
    }

    public void K() {
    }

    public void L() {
    }

    public void M(s8d s8dVar) {
    }

    public void o(hh3 hh3Var) {
    }

    public void v(hh3 hh3Var) {
    }
}
