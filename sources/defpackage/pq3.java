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
public class pq3 extends tn9 implements wl3 {
    public boolean H;
    public boolean I;
    public final int J;
    public boolean K;
    public boolean L;
    public long M;
    public boolean N;
    public aq3 O;
    public io3 P;
    public Drawable S;
    public final mq3 T;
    public boolean U;
    public final eq3 V;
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
        boolean z = e41.a;
    }

    public pq3(eq3 eq3Var, Context context, int i, int i2, boolean z, ArrayList arrayList, int i3, TLRPC.RequestPeerType requestPeerType) {
        boolean z2;
        this.c = context;
        this.V = eq3Var;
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
        this.Z = eq3Var.d3;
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
                f8c.x(view, drawable, d7c.V6, null, PorterDuff.Mode.MULTIPLY);
            } catch (Exception e) {
                rk4.g(e, true);
                return;
            }
        }
        int i = d7c.U6;
        kf3 kf3Var = new kf3((byte) 24);
        kf3 kf3Var2 = new kf3((byte) 25);
        int P = f8c.P(i, -1, 0, 0.0f, null);
        kf3Var2.a(P, view);
        z7c w = f8c.w(101, view);
        w.c(i, -1, 0, 0.0f, null);
        w.n = kf3Var;
        w.o = kf3Var2;
        w.m = false;
        w.g = P;
    }

    @Override
    public final boolean D(vo9 vo9Var) {
        int i = vo9Var.f;
        if (i != 1 && i != 5 && i != 3 && i != 8 && i != 7 && i != 10 && i != 11 && i != 13 && i != 15 && i != 16 && i != 18 && i != 19 && i != 20) {
            return true;
        }
        return false;
    }

    public final int F() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pq3.F():int");
    }

    public final int G(long j) {
        for (int i = 0; i < this.Q.size(); i++) {
            if (((nq3) this.Q.get(i)).c != null && ((nq3) this.Q.get(i)).c.id == j) {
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
            i = yw2.l(2, i, cq7.w1(this.J).s);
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

    public final ip7 I() {
        int i = this.h;
        if (i != 7 && i != 8) {
            return null;
        }
        return cq7.w1(this.J).Q[this.h - 7];
    }

    public final Object J(int i) {
        if (i >= 0 && i < this.Q.size()) {
            nq3 nq3Var = (nq3) this.Q.get(i);
            String str = nq3Var.l;
            TLRPC.TL_contact tL_contact = nq3Var.e;
            if (str != null) {
                return str;
            }
            TLRPC.Chat chat = nq3Var.m;
            if (chat != null) {
                return chat;
            }
            TLRPC.User user = nq3Var.n;
            if (user != null) {
                return user;
            }
            TLRPC.Dialog dialog = nq3Var.c;
            if (dialog != null) {
                return dialog;
            }
            if (tL_contact != null) {
                return cq7.w1(this.J).b2(Long.valueOf(tL_contact.user_id));
            }
            TLRPC.RecentMeUrl recentMeUrl = nq3Var.d;
            if (recentMeUrl != null) {
                return recentMeUrl;
            }
            return null;
        }
        return null;
    }

    public final void N(un9 un9Var, boolean z) {
        this.N = z;
        for (int i = 0; i < un9Var.getChildCount(); i++) {
            if (un9Var.getChildAt(i) instanceof am3) {
                ((am3) un9Var.getChildAt(i)).e = z;
            }
        }
        for (int i2 = 0; i2 < un9Var.getCachedChildCount(); i2++) {
            if (un9Var.S(i2) instanceof am3) {
                ((am3) un9Var.S(i2)).e = z;
            }
        }
        for (int i3 = 0; i3 < un9Var.getHiddenChildCount(); i3++) {
            if (un9Var.Z(i3) instanceof am3) {
                ((am3) un9Var.Z(i3)).e = z;
            }
        }
        for (int i4 = 0; i4 < un9Var.getAttachedScrapChildCount(); i4++) {
            if (un9Var.R(i4) instanceof am3) {
                ((am3) un9Var.R(i4)).e = z;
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
                    Collections.sort(this.d, new jz2(cq7.w1(i), currentTime, (byte) 1));
                    if (z) {
                        f();
                    }
                } catch (Exception e) {
                    rk4.g(e, true);
                }
            }
        }
    }

    public final void Q() {
        boolean z;
        if (this.r == 0 && this.h == 0 && !this.x && !cq7.w1(this.J).s.isEmpty()) {
            z = true;
        } else {
            z = false;
        }
        this.H = z;
    }

    public final void R() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pq3.R():void");
    }

    public final void S(eo3 eo3Var) {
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
        x82 x82Var = new x82(this, arrayList2, (byte) 1);
        arrayList3.size();
        rr2 a = wd8.a(x82Var, true);
        this.d0 = false;
        if (eo3Var != null) {
            eo3Var.run();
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
        return ((nq3) this.Q.get(i)).k;
    }

    @Override
    public final int d(int i) {
        return ((nq3) this.Q.get(i)).a;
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
    public final void k(am3 am3Var) {
        int i = this.J;
        cq7.w1(i);
        if (cq7.w1(i).S1().J(am3Var.getDialogId())) {
            eq3 eq3Var = this.V;
            eq3Var.getOrCreateStoryViewer().getClass();
            eq3Var.getOrCreateStoryViewer().H(eq3Var.getParentActivity(), am3Var.getDialogId(), cpb.a((un9) am3Var.getParent()));
        }
    }

    @Override
    public final boolean l() {
        return this.y.isEmpty();
    }

    @Override
    public final void r() {
        boolean z;
        uob S1 = cq7.w1(this.J).S1();
        ArrayList arrayList = S1.h;
        if (arrayList.isEmpty()) {
            return;
        }
        if (S1.D(0, im3.n(((TL_stories.PeerStories) arrayList.get(0)).peer)) != 0) {
            z = true;
        } else {
            z = false;
        }
        ArrayList arrayList2 = new ArrayList();
        for (int i = 0; i < arrayList.size(); i++) {
            long n = im3.n(((TL_stories.PeerStories) arrayList.get(i)).peer);
            if (!z || S1.D(0, n) != 0) {
                arrayList2.add(Long.valueOf(n));
            }
        }
        this.V.getOrCreateStoryViewer().K(this.c, null, arrayList2, 0, null, null, new cpb(this.O, true), false);
    }

    @Override
    public final void t(defpackage.vo9 r29, int r30) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pq3.t(vo9, int):void");
    }

    @Override
    public final void u(am3 am3Var) {
        this.V.k5(am3Var);
    }

    @Override
    public final vo9 x(ViewGroup viewGroup, int i) {
        z6c z6cVar;
        View view;
        ?? nt4Var;
        int i2;
        int i3;
        am3 am3Var;
        int i4;
        int i5 = 7;
        eq3 eq3Var = this.V;
        long j = this.Z;
        Context context = this.c;
        switch (i) {
            case 0:
            case 21:
                int i6 = this.h;
                if (i6 != 2 && i6 != 15) {
                    z6cVar = null;
                    ?? am3Var2 = new am3(eq3Var, this.c, false, this.J, null);
                    if (O()) {
                        jq3 jq3Var = new jq3(this, (byte) 0);
                        am3Var2.M1 = true;
                        am3Var2.N1 = jq3Var;
                    }
                    am3Var2.setArchivedPullAnimation(this.P);
                    am3Var2.setPreloader(this.T);
                    am3Var2.setDialogCellDelegate(this);
                    am3Var2.setIsTransitionSupport(this.W);
                    if (i == 21) {
                        am3Var2.J = new lwa(am3Var2.getContext(), am3Var2, false, 2131231217, am3Var2.M4);
                        am3Var2.I = true;
                    }
                    if (j != 0) {
                        am3Var2.R0 = true;
                    }
                    view = am3Var2;
                } else {
                    z6cVar = null;
                    view = new ub9(context, null);
                }
                am3Var = view;
                if (this.h == 15) {
                    f8c.h(d7c.X5, z6cVar, view);
                    am3Var = view;
                    break;
                }
                break;
            case 1:
            case 13:
                nt4Var = new nt4(context, null);
                nt4Var.setIsSingleCell(true);
                if (i == 13) {
                    i5 = 18;
                }
                nt4Var.setViewType(i5);
                if (i5 == 18) {
                    nt4Var.setIgnoreHeightCheck(true);
                }
                if (i == 13) {
                    nt4Var.setItemsCount((int) ((cn.q.y * 0.5f) / cn.M(64.0f)));
                }
                am3Var = nt4Var;
                break;
            case 2:
                ?? tr5Var = new tr5(context);
                tr5Var.setText(uo6.M0(2131745924, null));
                TextView textView = new TextView(context);
                yw2.t(textView, 1, 15.0f);
                k09.y(textView, d7c.F6, null, null, 2131745923);
                if (uo6.a0) {
                    i2 = 3;
                } else {
                    i2 = 5;
                }
                textView.setGravity(i2 | 16);
                if (uo6.a0) {
                    i3 = 3;
                } else {
                    i3 = 5;
                }
                tr5Var.addView(textView, eff.d(-1, -1.0f, i3 | 48, 17.0f, 15.0f, 17.0f, 0.0f));
                textView.setOnClickListener(new vk3(this, (byte) 3));
                am3Var = tr5Var;
                break;
            case 3:
                ViewGroup b6Var = new b6(context, (byte) 11);
                f8c.h(d7c.U6, null, b6Var);
                View view2 = new View(context);
                f8c.Z(view2, context, 2131231238, d7c.V6);
                b6Var.addView(view2, eff.c(-1.0f, -1));
                am3Var = b6Var;
                break;
            case 4:
                ?? di0Var = new di0(context);
                ImageReceiver imageReceiver = new ImageReceiver(di0Var);
                di0Var.f = imageReceiver;
                di0Var.h = new le0((z6c) null);
                di0Var.w = cn.M(40.0f);
                di0Var.I = cn.M(10.0f);
                di0Var.K = yuc.w0;
                d7c.Q(context);
                imageReceiver.p0(cn.M(26.0f));
                am3Var = di0Var;
                break;
            case 5:
                am3Var = new cr3(context);
                break;
            case 6:
                am3Var = new vuc(context, 8, 0, false);
                break;
            case 7:
                View tr5Var2 = new tr5(context);
                am3Var = tr5Var2;
                if (!eq3Var.R0) {
                    tr5Var2.setPadding(0, 0, 0, cn.M(12.0f));
                    am3Var = tr5Var2;
                    break;
                }
                break;
            case 8:
                View quaVar = new qua(context, (hd9) null);
                Drawable Y0 = d7c.Y0(context, 2131231238, d7c.V6);
                qr2 qr2Var = new qr2(new ColorDrawable(d7c.v0(null, d7c.U6, false)), Y0);
                qr2Var.x = true;
                quaVar.setBackgroundDrawable(qr2Var);
                E(quaVar, Y0);
                am3Var = quaVar;
                break;
            case 9:
            case 12:
            default:
                View w3cVar = new w3c(context);
                am3Var = w3cVar;
                if (this.h == 15) {
                    f8c.h(d7c.X5, null, w3cVar);
                    am3Var = w3cVar;
                    break;
                }
                break;
            case 10:
                am3Var = new oq3(this, context);
                break;
            case 11:
                View lq3Var = new lq3(this, context);
                Drawable Y02 = d7c.Y0(context, 2131231238, d7c.V6);
                qr2 qr2Var2 = new qr2(new ColorDrawable(d7c.v0(null, d7c.U6, false)), Y02);
                qr2Var2.x = true;
                lq3Var.setBackgroundDrawable(qr2Var2);
                E(lq3Var, Y02);
                am3Var = lq3Var;
                break;
            case 14:
                tr5 tr5Var3 = new tr5(this.c, d7c.Z6, 16, 0, false, null);
                tr5Var3.setHeight(32);
                tr5Var3.setClickable(false);
                am3Var = tr5Var3;
                break;
            case 15:
                ?? linearLayout = new LinearLayout(context);
                linearLayout.b = new ArrayList();
                linearLayout.setOrientation(1);
                f8c.h(d7c.U6, null, linearLayout);
                am3Var = linearLayout;
                break;
            case 16:
                am3Var = new kq3(this, context);
                break;
            case 17:
                am3Var = new dr3(context);
                break;
            case 18:
                nt4Var = new la2(context, (byte) 7);
                am3Var = nt4Var;
                break;
            case 19:
                ViewGroup oq3Var = new oq3(this, context);
                oq3Var.addView(new zt(this.c, this.J, null, new iq3(this, (byte) 1), null), eff.d(-1, -1.0f, 17, 0.0f, -40.0f, 0.0f, 0.0f));
                am3Var = oq3Var;
                break;
            case 20:
                am3Var = new rh5(context, null);
                break;
            case 22:
                am3Var = new tr5(context);
                break;
            case 23:
                am3 am3Var3 = new am3(eq3Var, this.c, false, this.J, null);
                if (j != 0) {
                    am3Var3.R0 = true;
                    am3Var3.S0 = true;
                }
                am3Var = am3Var3;
                break;
        }
        if (i != 5 && i != 19) {
            i4 = -2;
        } else {
            i4 = -1;
        }
        am3Var.setLayoutParams(new ho9(-1, i4));
        return new vo9(am3Var);
    }

    @Override
    public final void y(vo9 vo9Var) {
        View view = vo9Var.a;
        if (view instanceof am3) {
            am3 am3Var = (am3) view;
            am3Var.X(this.L, false);
            am3Var.a0(this.y.contains(Long.valueOf(am3Var.getDialogId())), false);
        }
    }

    public void K() {
    }

    public void L() {
    }

    public void M(TLRPC.User user) {
    }

    public void o(am3 am3Var) {
    }

    public void v(am3 am3Var) {
    }
}
