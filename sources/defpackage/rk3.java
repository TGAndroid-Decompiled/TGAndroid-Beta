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
import org.telegram.tgnet.tl.TL_stories;
public class rk3 extends qa9 implements wf3 {
    public boolean E;
    public boolean F;
    public final int G;
    public boolean H;
    public boolean I;
    public long J;
    public boolean K;
    public ck3 L;
    public ji3 M;
    public Drawable P;
    public final ok3 Q;
    public boolean R;
    public final gk3 S;
    public boolean T;
    public final TLRPC.RequestPeerType U;
    public boolean V;
    public final long W;
    public boolean a0;
    public final Context c;
    public ArrayList d;
    public boolean e;
    public int f;
    public int h;
    public boolean n;
    public final int r;
    public long s;
    public int w;
    public final boolean x;
    public final ArrayList y;
    public ArrayList N = new ArrayList();
    public ArrayList O = new ArrayList();
    public int X = 10;
    public final LongSparseIntArray Y = new LongSparseIntArray();
    public final HashMap Z = new HashMap();
    public int b0 = -1;

    static {
        boolean z = g11.a;
    }

    public rk3(gk3 gk3Var, Context context, int i, int i2, boolean z, ArrayList arrayList, int i3, TLRPC.RequestPeerType requestPeerType) {
        boolean z2;
        this.c = context;
        this.S = gk3Var;
        this.h = i;
        this.r = i2;
        this.x = z;
        if (i2 == 0 && i == 0 && !z) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.E = z2;
        this.y = arrayList;
        this.G = i3;
        this.W = gk3Var.a3;
        if (i2 == 0) {
            ?? obj = new Object();
            obj.a = new HashSet();
            obj.b = new HashSet();
            obj.c = new HashSet();
            obj.d = new ArrayList();
            obj.e = new kc(obj, (byte) 29);
            this.Q = obj;
        }
        this.U = requestPeerType;
    }

    public static void E(View view, Drawable drawable) {
        if (drawable != null) {
            try {
                vsb.x(view, drawable, xrb.b7, null, PorterDuff.Mode.MULTIPLY);
            } catch (Exception e) {
                ed4.g(e, true);
                return;
            }
        }
        int i = xrb.a7;
        pa3 pa3Var = new pa3((byte) 19);
        pa3 pa3Var2 = new pa3((byte) 20);
        int P = vsb.P(i, -1, 0, 0.0f, null);
        pa3Var2.a(P, view);
        psb w = vsb.w(101, view);
        w.c(i, -1, 0, 0.0f, null);
        w.n = pa3Var;
        w.o = pa3Var2;
        w.m = false;
        w.g = P;
    }

    @Override
    public final boolean D(ub9 ub9Var) {
        int i = ub9Var.f;
        if (i != 1 && i != 5 && i != 3 && i != 8 && i != 7 && i != 10 && i != 11 && i != 13 && i != 15 && i != 16 && i != 18 && i != 19 && i != 20) {
            return true;
        }
        return false;
    }

    public final int F() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rk3.F():int");
    }

    public final int G(long j) {
        for (int i = 0; i < this.N.size(); i++) {
            if (((pk3) this.N.get(i)).c != null && ((pk3) this.N.get(i)).c.id == j) {
                return i;
            }
        }
        return -1;
    }

    public final int H(int i) {
        if (this.F) {
            i--;
        }
        if (this.E) {
            i = ls2.k(2, i, ef7.s1(this.G).s);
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

    public final ke7 I() {
        int i = this.h;
        if (i != 7 && i != 8) {
            return null;
        }
        return ef7.s1(this.G).N[this.h - 7];
    }

    public final Object J(int i) {
        if (i >= 0 && i < this.N.size()) {
            pk3 pk3Var = (pk3) this.N.get(i);
            String str = pk3Var.l;
            TLRPC.TL_contact tL_contact = pk3Var.e;
            if (str != null) {
                return str;
            }
            TLRPC.Chat chat = pk3Var.m;
            if (chat != null) {
                return chat;
            }
            TLRPC.User user = pk3Var.n;
            if (user != null) {
                return user;
            }
            TLRPC.Dialog dialog = pk3Var.c;
            if (dialog != null) {
                return dialog;
            }
            if (tL_contact != null) {
                return ef7.s1(this.G).X1(Long.valueOf(tL_contact.user_id));
            }
            TLRPC.RecentMeUrl recentMeUrl = pk3Var.d;
            if (recentMeUrl != null) {
                return recentMeUrl;
            }
            return null;
        }
        return null;
    }

    public final void N(ra9 ra9Var, boolean z) {
        this.K = z;
        for (int i = 0; i < ra9Var.getChildCount(); i++) {
            if (ra9Var.getChildAt(i) instanceof ag3) {
                ((ag3) ra9Var.getChildAt(i)).f = z;
            }
        }
        for (int i2 = 0; i2 < ra9Var.getCachedChildCount(); i2++) {
            if (ra9Var.Q(i2) instanceof ag3) {
                ((ag3) ra9Var.Q(i2)).f = z;
            }
        }
        for (int i3 = 0; i3 < ra9Var.getHiddenChildCount(); i3++) {
            if (ra9Var.X(i3) instanceof ag3) {
                ((ag3) ra9Var.X(i3)).f = z;
            }
        }
        for (int i4 = 0; i4 < ra9Var.getAttachedScrapChildCount(); i4++) {
            if (ra9Var.P(i4) instanceof ag3) {
                ((ag3) ra9Var.P(i4)).f = z;
            }
        }
    }

    public boolean O() {
        return false;
    }

    public final void P(boolean z) {
        int i = this.G;
        if (this.d != null) {
            if (!z || SystemClock.elapsedRealtime() - this.J >= 2000) {
                this.J = SystemClock.elapsedRealtime();
                try {
                    int currentTime = ConnectionsManager.getInstance(i).getCurrentTime();
                    Collections.sort(this.d, new xu2(ef7.s1(i), currentTime, (byte) 1));
                    if (z) {
                        f();
                    }
                } catch (Exception e) {
                    ed4.g(e, true);
                }
            }
        }
    }

    public final void Q() {
        boolean z;
        if (this.r == 0 && this.h == 0 && !this.x && !ef7.s1(this.G).s.isEmpty()) {
            z = true;
        } else {
            z = false;
        }
        this.E = z;
    }

    public final void R() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rk3.R():void");
    }

    public final void S(fi3 fi3Var) {
        if (this.a0) {
            return;
        }
        this.a0 = true;
        ArrayList arrayList = new ArrayList();
        this.O = arrayList;
        arrayList.addAll(this.N);
        R();
        ArrayList arrayList2 = new ArrayList(this.N);
        ArrayList arrayList3 = this.O;
        this.N = arrayList3;
        p52 p52Var = new p52(this, arrayList2, (byte) 1);
        arrayList3.size();
        kn2 a = g18.a(p52Var, true);
        this.a0 = false;
        if (fi3Var != null) {
            fi3Var.run();
        }
        this.N = arrayList2;
        a.c(this);
    }

    @Override
    public final int b() {
        int size = this.N.size();
        this.w = size;
        return size;
    }

    @Override
    public final long c(int i) {
        return ((pk3) this.N.get(i)).k;
    }

    @Override
    public final int d(int i) {
        return ((pk3) this.N.get(i)).a;
    }

    @Override
    public void f() {
        if (this.a0) {
            this.N = new ArrayList();
        }
        this.a0 = false;
        R();
        super.f();
    }

    @Override
    public final void k(ag3 ag3Var) {
        int i = this.G;
        ef7.s1(i);
        if (ef7.s1(i).O1().J(ag3Var.getDialogId())) {
            gk3 gk3Var = this.S;
            gk3Var.getOrCreateStoryViewer().getClass();
            gk3Var.getOrCreateStoryViewer().H(gk3Var.getParentActivity(), ag3Var.getDialogId(), hab.a((ra9) ag3Var.getParent()));
        }
    }

    @Override
    public final boolean m() {
        return this.y.isEmpty();
    }

    @Override
    public final void r() {
        boolean z;
        z9b O1 = ef7.s1(this.G).O1();
        ArrayList arrayList = O1.h;
        if (arrayList.isEmpty()) {
            return;
        }
        if (O1.D(0, ig3.n(((TL_stories.PeerStories) arrayList.get(0)).peer)) != 0) {
            z = true;
        } else {
            z = false;
        }
        ArrayList arrayList2 = new ArrayList();
        for (int i = 0; i < arrayList.size(); i++) {
            long n = ig3.n(((TL_stories.PeerStories) arrayList.get(i)).peer);
            if (!z || O1.D(0, n) != 0) {
                arrayList2.add(Long.valueOf(n));
            }
        }
        this.S.getOrCreateStoryViewer().K(this.c, null, arrayList2, 0, null, null, new hab(this.L, true), false);
    }

    @Override
    public final void t(defpackage.ub9 r29, int r30) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rk3.t(ub9, int):void");
    }

    @Override
    public final void u(ag3 ag3Var) {
        this.S.b5(ag3Var);
    }

    @Override
    public final ub9 x(ViewGroup viewGroup, int i) {
        trb trbVar;
        View view;
        ?? ul4Var;
        int i2;
        ag3 ag3Var;
        int i3;
        int i4 = 7;
        gk3 gk3Var = this.S;
        long j = this.W;
        Context context = this.c;
        switch (i) {
            case 0:
            case 21:
                int i5 = this.h;
                if (i5 != 2 && i5 != 15) {
                    trbVar = null;
                    ?? ag3Var2 = new ag3(gk3Var, this.c, false, this.G, null);
                    if (O()) {
                        lk3 lk3Var = new lk3(this, (byte) 0);
                        ag3Var2.K1 = true;
                        ag3Var2.L1 = lk3Var;
                    }
                    ag3Var2.setArchivedPullAnimation(this.M);
                    ag3Var2.setPreloader(this.Q);
                    ag3Var2.setDialogCellDelegate(this);
                    ag3Var2.setIsTransitionSupport(this.T);
                    if (i == 21) {
                        ag3Var2.H = new fia(ag3Var2.getContext(), ag3Var2, false, 2131231214, ag3Var2.K4);
                        ag3Var2.G = true;
                    }
                    if (j != 0) {
                        ag3Var2.P0 = true;
                    }
                    view = ag3Var2;
                } else {
                    trbVar = null;
                    view = new qy8(context, null);
                }
                ag3Var = view;
                if (this.h == 15) {
                    vsb.h(xrb.d6, trbVar, view);
                    ag3Var = view;
                    break;
                }
                break;
            case 1:
            case 13:
                ul4Var = new ul4(context, null);
                ul4Var.setIsSingleCell(true);
                if (i == 13) {
                    i4 = 18;
                }
                ul4Var.setViewType(i4);
                if (i4 == 18) {
                    ul4Var.setIgnoreHeightCheck(true);
                }
                if (i == 13) {
                    ul4Var.setItemsCount((int) ((hl.q.y * 0.5f) / hl.M(64.0f)));
                }
                ag3Var = ul4Var;
                break;
            case 2:
                ?? oh5Var = new oh5(context);
                oh5Var.setText(xd6.M0(2131746079, null));
                TextView textView = new TextView(context);
                ls2.s(textView, 1, 15.0f);
                tn8.x(textView, xrb.L6, null, null, 2131746078);
                int i6 = 3;
                if (xd6.a0) {
                    i2 = 3;
                } else {
                    i2 = 5;
                }
                textView.setGravity(i2 | 16);
                if (!xd6.a0) {
                    i6 = 5;
                }
                oh5Var.addView(textView, rwe.d(-1, -1.0f, i6 | 48, 17.0f, 15.0f, 17.0f, 0.0f));
                textView.setOnClickListener(new yh3(this, (byte) 1));
                ag3Var = oh5Var;
                break;
            case 3:
                ViewGroup b6Var = new b6(context, (byte) 11);
                vsb.h(xrb.a7, null, b6Var);
                View view2 = new View(context);
                vsb.Z(view2, context, 2131231235, xrb.b7);
                b6Var.addView(view2, rwe.c(-1.0f, -1));
                ag3Var = b6Var;
                break;
            case 4:
                ?? jf0Var = new jf0(context);
                ImageReceiver imageReceiver = new ImageReceiver(jf0Var);
                jf0Var.h = imageReceiver;
                jf0Var.n = new rb0((trb) null);
                jf0Var.x = hl.M(40.0f);
                jf0Var.G = hl.M(10.0f);
                jf0Var.I = wec.t0;
                xrb.S(context);
                imageReceiver.q0(hl.M(26.0f));
                ag3Var = jf0Var;
                break;
            case 5:
                ag3Var = new el3(context);
                break;
            case 6:
                ag3Var = new tec(context, 8, 0, false);
                break;
            case 7:
                View oh5Var2 = new oh5(context);
                ag3Var = oh5Var2;
                if (!gk3Var.O0) {
                    oh5Var2.setPadding(0, 0, 0, hl.M(12.0f));
                    ag3Var = oh5Var2;
                    break;
                }
                break;
            case 8:
                View kgaVar = new kga(context, (jl9) null);
                Drawable W0 = xrb.W0(context, 2131231235, xrb.b7);
                jn2 jn2Var = new jn2(new ColorDrawable(xrb.w0(null, xrb.a7, false)), W0);
                jn2Var.x = true;
                kgaVar.setBackgroundDrawable(jn2Var);
                E(kgaVar, W0);
                ag3Var = kgaVar;
                break;
            case 9:
            case 12:
            default:
                View pobVar = new pob(context);
                ag3Var = pobVar;
                if (this.h == 15) {
                    vsb.h(xrb.d6, null, pobVar);
                    ag3Var = pobVar;
                    break;
                }
                break;
            case 10:
                ag3Var = new qk3(this, context);
                break;
            case 11:
                View nk3Var = new nk3(this, context);
                Drawable W02 = xrb.W0(context, 2131231235, xrb.b7);
                jn2 jn2Var2 = new jn2(new ColorDrawable(xrb.w0(null, xrb.a7, false)), W02);
                jn2Var2.x = true;
                nk3Var.setBackgroundDrawable(jn2Var2);
                E(nk3Var, W02);
                ag3Var = nk3Var;
                break;
            case 14:
                oh5 oh5Var3 = new oh5(this.c, xrb.f7, 16, 0, false, null);
                oh5Var3.setHeight(32);
                oh5Var3.setClickable(false);
                ag3Var = oh5Var3;
                break;
            case 15:
                ?? linearLayout = new LinearLayout(context);
                linearLayout.b = new ArrayList();
                linearLayout.setOrientation(1);
                vsb.h(xrb.a7, null, linearLayout);
                ag3Var = linearLayout;
                break;
            case 16:
                ag3Var = new mk3(this, context);
                break;
            case 17:
                ag3Var = new fl3(context);
                break;
            case 18:
                ul4Var = new a72(context, (byte) 7);
                ag3Var = ul4Var;
                break;
            case 19:
                ViewGroup qk3Var = new qk3(this, context);
                qk3Var.addView(new yr(this.c, this.G, null, new kk3(this, (byte) 1), null), rwe.d(-1, -1.0f, 17, 0.0f, -40.0f, 0.0f, 0.0f));
                ag3Var = qk3Var;
                break;
            case 20:
                ag3Var = new p75(context, null);
                break;
            case 22:
                ag3Var = new oh5(context);
                break;
            case 23:
                ag3 ag3Var3 = new ag3(gk3Var, this.c, false, this.G, null);
                if (j != 0) {
                    ag3Var3.P0 = true;
                    ag3Var3.Q0 = true;
                }
                ag3Var = ag3Var3;
                break;
        }
        if (i != 5 && i != 19) {
            i3 = -2;
        } else {
            i3 = -1;
        }
        ag3Var.setLayoutParams(new gb9(-1, i3));
        return new ub9(ag3Var);
    }

    @Override
    public final void y(ub9 ub9Var) {
        View view = ub9Var.a;
        if (view instanceof ag3) {
            ag3 ag3Var = (ag3) view;
            ag3Var.c0(this.I, false);
            ag3Var.e0(this.y.contains(Long.valueOf(ag3Var.getDialogId())), false);
        }
    }

    public void K() {
    }

    public void L() {
    }

    public void M(TLRPC.User user) {
    }

    public void o(ag3 ag3Var) {
    }

    public void v(ag3 ag3Var) {
    }
}
