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
public class rq3 extends to9 implements yl3 {
    public boolean H;
    public boolean I;
    public final int J;
    public boolean K;
    public boolean L;
    public long M;
    public boolean N;
    public cq3 O;
    public ko3 P;
    public Drawable S;
    public final oq3 T;
    public boolean U;
    public final gq3 V;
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
        boolean z = g41.a;
    }

    public rq3(gq3 gq3Var, Context context, int i, int i2, boolean z, ArrayList arrayList, int i3, TLRPC.RequestPeerType requestPeerType) {
        boolean z2;
        this.c = context;
        this.V = gq3Var;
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
        this.Z = gq3Var.d3;
        if (i2 == 0) {
            ?? obj = new Object();
            obj.a = new HashSet();
            obj.b = new HashSet();
            obj.c = new HashSet();
            obj.d = new ArrayList();
            obj.e = new wd(obj, (byte) 29);
            this.T = obj;
        }
        this.X = requestPeerType;
    }

    public static void E(View view, Drawable drawable) {
        if (drawable != null) {
            try {
                n9c.x(view, drawable, l8c.V6, null, PorterDuff.Mode.MULTIPLY);
            } catch (Exception e) {
                tk4.g(e, true);
                return;
            }
        }
        int i = l8c.U6;
        mf3 mf3Var = new mf3((byte) 24);
        mf3 mf3Var2 = new mf3((byte) 25);
        int P = n9c.P(i, -1, 0, 0.0f, null);
        mf3Var2.d(P, view);
        h9c w = n9c.w(101, view);
        w.c(i, -1, 0, 0.0f, null);
        w.n = mf3Var;
        w.o = mf3Var2;
        w.m = false;
        w.g = P;
    }

    @Override
    public final boolean D(vp9 vp9Var) {
        int i = vp9Var.f;
        if (i != 1 && i != 5 && i != 3 && i != 8 && i != 7 && i != 10 && i != 11 && i != 13 && i != 15 && i != 16 && i != 18 && i != 19 && i != 20) {
            return true;
        }
        return false;
    }

    public final int F() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rq3.F():int");
    }

    public final int G(long j) {
        for (int i = 0; i < this.Q.size(); i++) {
            if (((pq3) this.Q.get(i)).c != null && ((pq3) this.Q.get(i)).c.id == j) {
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
            i = ax2.l(2, i, pq7.v1(this.J).s);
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

    public final vp7 I() {
        int i = this.h;
        if (i != 7 && i != 8) {
            return null;
        }
        return pq7.v1(this.J).Q[this.h - 7];
    }

    public final Object J(int i) {
        if (i >= 0 && i < this.Q.size()) {
            pq3 pq3Var = (pq3) this.Q.get(i);
            String str = pq3Var.l;
            TLRPC.TL_contact tL_contact = pq3Var.e;
            if (str != null) {
                return str;
            }
            TLRPC.Chat chat = pq3Var.m;
            if (chat != null) {
                return chat;
            }
            TLRPC.User user = pq3Var.n;
            if (user != null) {
                return user;
            }
            TLRPC.Dialog dialog = pq3Var.c;
            if (dialog != null) {
                return dialog;
            }
            if (tL_contact != null) {
                return pq7.v1(this.J).a2(Long.valueOf(tL_contact.user_id));
            }
            TLRPC.RecentMeUrl recentMeUrl = pq3Var.d;
            if (recentMeUrl != null) {
                return recentMeUrl;
            }
            return null;
        }
        return null;
    }

    public final void N(uo9 uo9Var, boolean z) {
        this.N = z;
        for (int i = 0; i < uo9Var.getChildCount(); i++) {
            if (uo9Var.getChildAt(i) instanceof cm3) {
                ((cm3) uo9Var.getChildAt(i)).e = z;
            }
        }
        for (int i2 = 0; i2 < uo9Var.getCachedChildCount(); i2++) {
            if (uo9Var.S(i2) instanceof cm3) {
                ((cm3) uo9Var.S(i2)).e = z;
            }
        }
        for (int i3 = 0; i3 < uo9Var.getHiddenChildCount(); i3++) {
            if (uo9Var.Z(i3) instanceof cm3) {
                ((cm3) uo9Var.Z(i3)).e = z;
            }
        }
        for (int i4 = 0; i4 < uo9Var.getAttachedScrapChildCount(); i4++) {
            if (uo9Var.R(i4) instanceof cm3) {
                ((cm3) uo9Var.R(i4)).e = z;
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
                    Collections.sort(this.d, new lz2(pq7.v1(i), currentTime, (byte) 1));
                    if (z) {
                        f();
                    }
                } catch (Exception e) {
                    tk4.g(e, true);
                }
            }
        }
    }

    public final void Q() {
        boolean z;
        if (this.r == 0 && this.h == 0 && !this.x && !pq7.v1(this.J).s.isEmpty()) {
            z = true;
        } else {
            z = false;
        }
        this.H = z;
    }

    public final void R() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rq3.R():void");
    }

    public final void S(go3 go3Var) {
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
        z82 z82Var = new z82(this, arrayList2, (byte) 1);
        arrayList3.size();
        tr2 a = v28.a(z82Var, true);
        this.d0 = false;
        if (go3Var != null) {
            go3Var.run();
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
        return ((pq3) this.Q.get(i)).k;
    }

    @Override
    public final int d(int i) {
        return ((pq3) this.Q.get(i)).a;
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
    public final void k(cm3 cm3Var) {
        int i = this.J;
        pq7.v1(i);
        if (pq7.v1(i).R1().J(cm3Var.getDialogId())) {
            gq3 gq3Var = this.V;
            gq3Var.getOrCreateStoryViewer().getClass();
            gq3Var.getOrCreateStoryViewer().H(gq3Var.getParentActivity(), cm3Var.getDialogId(), cqb.a((uo9) cm3Var.getParent()));
        }
    }

    @Override
    public final boolean l() {
        return this.y.isEmpty();
    }

    @Override
    public final void r() {
        boolean z;
        upb R1 = pq7.v1(this.J).R1();
        ArrayList arrayList = R1.h;
        if (arrayList.isEmpty()) {
            return;
        }
        if (R1.D(0, km3.n(((TL_stories.PeerStories) arrayList.get(0)).peer)) != 0) {
            z = true;
        } else {
            z = false;
        }
        ArrayList arrayList2 = new ArrayList();
        for (int i = 0; i < arrayList.size(); i++) {
            long n = km3.n(((TL_stories.PeerStories) arrayList.get(i)).peer);
            if (!z || R1.D(0, n) != 0) {
                arrayList2.add(Long.valueOf(n));
            }
        }
        this.V.getOrCreateStoryViewer().K(this.c, null, arrayList2, 0, null, null, new cqb(this.O, true), false);
    }

    @Override
    public final void t(defpackage.vp9 r29, int r30) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rq3.t(vp9, int):void");
    }

    @Override
    public final void u(cm3 cm3Var) {
        this.V.k5(cm3Var);
    }

    @Override
    public final vp9 x(ViewGroup viewGroup, int i) {
        h8c h8cVar;
        View view;
        ?? pt4Var;
        int i2;
        int i3;
        cm3 cm3Var;
        int i4;
        int i5 = 7;
        gq3 gq3Var = this.V;
        long j = this.Z;
        Context context = this.c;
        switch (i) {
            case 0:
            case 21:
                int i6 = this.h;
                if (i6 != 2 && i6 != 15) {
                    h8cVar = null;
                    ?? cm3Var2 = new cm3(gq3Var, this.c, false, this.J, null);
                    if (O()) {
                        lq3 lq3Var = new lq3(this, (byte) 0);
                        cm3Var2.M1 = true;
                        cm3Var2.N1 = lq3Var;
                    }
                    cm3Var2.setArchivedPullAnimation(this.P);
                    cm3Var2.setPreloader(this.T);
                    cm3Var2.setDialogCellDelegate(this);
                    cm3Var2.setIsTransitionSupport(this.W);
                    if (i == 21) {
                        cm3Var2.J = new lxa(cm3Var2.getContext(), cm3Var2, false, 2131231217, cm3Var2.M4);
                        cm3Var2.I = true;
                    }
                    if (j != 0) {
                        cm3Var2.R0 = true;
                    }
                    view = cm3Var2;
                } else {
                    h8cVar = null;
                    view = new tc9(context, null);
                }
                cm3Var = view;
                if (this.h == 15) {
                    n9c.h(l8c.X5, h8cVar, view);
                    cm3Var = view;
                    break;
                }
                break;
            case 1:
            case 13:
                pt4Var = new pt4(context, null);
                pt4Var.setIsSingleCell(true);
                if (i == 13) {
                    i5 = 18;
                }
                pt4Var.setViewType(i5);
                if (i5 == 18) {
                    pt4Var.setIgnoreHeightCheck(true);
                }
                if (i == 13) {
                    pt4Var.setItemsCount((int) ((cn.q.y * 0.5f) / cn.M(64.0f)));
                }
                cm3Var = pt4Var;
                break;
            case 2:
                ?? xr5Var = new xr5(context);
                xr5Var.setText(xo6.M0(2131745921, null));
                TextView textView = new TextView(context);
                ax2.t(textView, 1, 15.0f);
                j19.y(textView, l8c.F6, null, null, 2131745920);
                if (xo6.a0) {
                    i2 = 3;
                } else {
                    i2 = 5;
                }
                textView.setGravity(i2 | 16);
                if (xo6.a0) {
                    i3 = 3;
                } else {
                    i3 = 5;
                }
                xr5Var.addView(textView, mgf.d(-1, -1.0f, i3 | 48, 17.0f, 15.0f, 17.0f, 0.0f));
                textView.setOnClickListener(new xk3(this, (byte) 3));
                cm3Var = xr5Var;
                break;
            case 3:
                ViewGroup b6Var = new b6(context, (byte) 11);
                n9c.h(l8c.U6, null, b6Var);
                View view2 = new View(context);
                n9c.Z(view2, context, 2131231238, l8c.V6);
                b6Var.addView(view2, mgf.c(-1.0f, -1));
                cm3Var = b6Var;
                break;
            case 4:
                ?? di0Var = new di0(context);
                ImageReceiver imageReceiver = new ImageReceiver(di0Var);
                di0Var.f = imageReceiver;
                di0Var.h = new le0((h8c) null);
                di0Var.w = cn.M(40.0f);
                di0Var.I = cn.M(10.0f);
                di0Var.K = hwc.w0;
                l8c.Q(context);
                imageReceiver.p0(cn.M(26.0f));
                cm3Var = di0Var;
                break;
            case 5:
                cm3Var = new er3(context);
                break;
            case 6:
                cm3Var = new ewc(context, 8, 0, false);
                break;
            case 7:
                View xr5Var2 = new xr5(context);
                cm3Var = xr5Var2;
                if (!gq3Var.R0) {
                    xr5Var2.setPadding(0, 0, 0, cn.M(12.0f));
                    cm3Var = xr5Var2;
                    break;
                }
                break;
            case 8:
                View qvaVar = new qva(context, (dg9) null);
                Drawable Y0 = l8c.Y0(context, 2131231238, l8c.V6);
                sr2 sr2Var = new sr2(new ColorDrawable(l8c.v0(null, l8c.U6, false)), Y0);
                sr2Var.x = true;
                qvaVar.setBackgroundDrawable(sr2Var);
                E(qvaVar, Y0);
                cm3Var = qvaVar;
                break;
            case 9:
            case 12:
            default:
                View c5cVar = new c5c(context);
                cm3Var = c5cVar;
                if (this.h == 15) {
                    n9c.h(l8c.X5, null, c5cVar);
                    cm3Var = c5cVar;
                    break;
                }
                break;
            case 10:
                cm3Var = new qq3(this, context);
                break;
            case 11:
                View nq3Var = new nq3(this, context);
                Drawable Y02 = l8c.Y0(context, 2131231238, l8c.V6);
                sr2 sr2Var2 = new sr2(new ColorDrawable(l8c.v0(null, l8c.U6, false)), Y02);
                sr2Var2.x = true;
                nq3Var.setBackgroundDrawable(sr2Var2);
                E(nq3Var, Y02);
                cm3Var = nq3Var;
                break;
            case 14:
                xr5 xr5Var3 = new xr5(this.c, l8c.Z6, 16, 0, false, null);
                xr5Var3.setHeight(32);
                xr5Var3.setClickable(false);
                cm3Var = xr5Var3;
                break;
            case 15:
                ?? linearLayout = new LinearLayout(context);
                linearLayout.b = new ArrayList();
                linearLayout.setOrientation(1);
                n9c.h(l8c.U6, null, linearLayout);
                cm3Var = linearLayout;
                break;
            case 16:
                cm3Var = new mq3(this, context);
                break;
            case 17:
                cm3Var = new fr3(context);
                break;
            case 18:
                pt4Var = new na2(context, (byte) 7);
                cm3Var = pt4Var;
                break;
            case 19:
                ViewGroup qq3Var = new qq3(this, context);
                qq3Var.addView(new zt(this.c, this.J, null, new kq3(this, (byte) 1), null), mgf.d(-1, -1.0f, 17, 0.0f, -40.0f, 0.0f, 0.0f));
                cm3Var = qq3Var;
                break;
            case 20:
                cm3Var = new vh5(context, null);
                break;
            case 22:
                cm3Var = new xr5(context);
                break;
            case 23:
                cm3 cm3Var3 = new cm3(gq3Var, this.c, false, this.J, null);
                if (j != 0) {
                    cm3Var3.R0 = true;
                    cm3Var3.S0 = true;
                }
                cm3Var = cm3Var3;
                break;
        }
        if (i != 5 && i != 19) {
            i4 = -2;
        } else {
            i4 = -1;
        }
        cm3Var.setLayoutParams(new hp9(-1, i4));
        return new vp9(cm3Var);
    }

    @Override
    public final void y(vp9 vp9Var) {
        View view = vp9Var.a;
        if (view instanceof cm3) {
            cm3 cm3Var = (cm3) view;
            cm3Var.X(this.L, false);
            cm3Var.a0(this.y.contains(Long.valueOf(cm3Var.getDialogId())), false);
        }
    }

    public void K() {
    }

    public void L() {
    }

    public void M(TLRPC.User user) {
    }

    public void o(cm3 cm3Var) {
    }

    public void v(cm3 cm3Var) {
    }
}
