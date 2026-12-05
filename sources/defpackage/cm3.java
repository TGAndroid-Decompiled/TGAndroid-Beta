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
public class cm3 extends sd9 implements ih3 {
    public boolean E;
    public boolean F;
    public final int G;
    public boolean H;
    public boolean I;
    public long J;
    public boolean K;
    public nl3 L;
    public vj3 M;
    public Drawable P;
    public final zl3 Q;
    public boolean R;
    public final rl3 S;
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
        boolean z = e21.a;
    }

    public cm3(rl3 rl3Var, Context context, int i, int i2, boolean z, ArrayList arrayList, int i3, TLRPC.RequestPeerType requestPeerType) {
        boolean z2;
        this.c = context;
        this.S = rl3Var;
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
        this.W = rl3Var.a3;
        if (i2 == 0) {
            ?? obj = new Object();
            obj.a = new HashSet();
            obj.b = new HashSet();
            obj.c = new HashSet();
            obj.d = new ArrayList();
            obj.e = new sc(obj, (byte) 29);
            this.Q = obj;
        }
        this.U = requestPeerType;
    }

    public static void E(View view, Drawable drawable) {
        if (drawable != null) {
            try {
                jwb.x(view, drawable, lvb.b7, null, PorterDuff.Mode.MULTIPLY);
            } catch (Exception e) {
                ef4.g(e, true);
                return;
            }
        }
        int i = lvb.a7;
        cc3 cc3Var = new cc3((byte) 19);
        cc3 cc3Var2 = new cc3((byte) 20);
        int P = jwb.P(i, -1, 0, 0.0f, null);
        cc3Var2.e(P, view);
        dwb w = jwb.w(101, view);
        w.c(i, -1, 0, 0.0f, null);
        w.n = cc3Var;
        w.o = cc3Var2;
        w.m = false;
        w.g = P;
    }

    @Override
    public final boolean D(ue9 ue9Var) {
        int i = ue9Var.f;
        if (i != 1 && i != 5 && i != 3 && i != 8 && i != 7 && i != 10 && i != 11 && i != 13 && i != 15 && i != 16 && i != 18 && i != 19 && i != 20) {
            return true;
        }
        return false;
    }

    public final int F() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cm3.F():int");
    }

    public final int G(long j) {
        for (int i = 0; i < this.N.size(); i++) {
            if (((am3) this.N.get(i)).c != null && ((am3) this.N.get(i)).c.id == j) {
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
            i = zt2.k(2, i, kh7.s1(this.G).s);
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

    public final qg7 I() {
        int i = this.h;
        if (i != 7 && i != 8) {
            return null;
        }
        return kh7.s1(this.G).N[this.h - 7];
    }

    public final Object J(int i) {
        if (i >= 0 && i < this.N.size()) {
            am3 am3Var = (am3) this.N.get(i);
            String str = am3Var.l;
            TLRPC.TL_contact tL_contact = am3Var.e;
            if (str != null) {
                return str;
            }
            TLRPC.Chat chat = am3Var.m;
            if (chat != null) {
                return chat;
            }
            TLRPC.User user = am3Var.n;
            if (user != null) {
                return user;
            }
            TLRPC.Dialog dialog = am3Var.c;
            if (dialog != null) {
                return dialog;
            }
            if (tL_contact != null) {
                return kh7.s1(this.G).X1(Long.valueOf(tL_contact.user_id));
            }
            TLRPC.RecentMeUrl recentMeUrl = am3Var.d;
            if (recentMeUrl != null) {
                return recentMeUrl;
            }
            return null;
        }
        return null;
    }

    public final void N(td9 td9Var, boolean z) {
        this.K = z;
        for (int i = 0; i < td9Var.getChildCount(); i++) {
            if (td9Var.getChildAt(i) instanceof mh3) {
                ((mh3) td9Var.getChildAt(i)).f = z;
            }
        }
        for (int i2 = 0; i2 < td9Var.getCachedChildCount(); i2++) {
            if (td9Var.Q(i2) instanceof mh3) {
                ((mh3) td9Var.Q(i2)).f = z;
            }
        }
        for (int i3 = 0; i3 < td9Var.getHiddenChildCount(); i3++) {
            if (td9Var.X(i3) instanceof mh3) {
                ((mh3) td9Var.X(i3)).f = z;
            }
        }
        for (int i4 = 0; i4 < td9Var.getAttachedScrapChildCount(); i4++) {
            if (td9Var.P(i4) instanceof mh3) {
                ((mh3) td9Var.P(i4)).f = z;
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
                    Collections.sort(this.d, new jw2(kh7.s1(i), currentTime, (byte) 1));
                    if (z) {
                        f();
                    }
                } catch (Exception e) {
                    ef4.g(e, true);
                }
            }
        }
    }

    public final void Q() {
        boolean z;
        if (this.r == 0 && this.h == 0 && !this.x && !kh7.s1(this.G).s.isEmpty()) {
            z = true;
        } else {
            z = false;
        }
        this.E = z;
    }

    public final void R() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cm3.R():void");
    }

    public final void S(rj3 rj3Var) {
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
        u62 u62Var = new u62(this, arrayList2, (byte) 1);
        arrayList3.size();
        ro2 a = j48.a(u62Var, true);
        this.a0 = false;
        if (rj3Var != null) {
            rj3Var.run();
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
        return ((am3) this.N.get(i)).k;
    }

    @Override
    public final int d(int i) {
        return ((am3) this.N.get(i)).a;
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
    public final void k(mh3 mh3Var) {
        int i = this.G;
        kh7.s1(i);
        if (kh7.s1(i).O1().J(mh3Var.getDialogId())) {
            rl3 rl3Var = this.S;
            rl3Var.getOrCreateStoryViewer().getClass();
            rl3Var.getOrCreateStoryViewer().H(rl3Var.getParentActivity(), mh3Var.getDialogId(), udb.a((td9) mh3Var.getParent()));
        }
    }

    @Override
    public final boolean l() {
        return this.y.isEmpty();
    }

    @Override
    public final void r() {
        boolean z;
        mdb O1 = kh7.s1(this.G).O1();
        ArrayList arrayList = O1.h;
        if (arrayList.isEmpty()) {
            return;
        }
        if (O1.D(0, uh3.n(((TL_stories.PeerStories) arrayList.get(0)).peer)) != 0) {
            z = true;
        } else {
            z = false;
        }
        ArrayList arrayList2 = new ArrayList();
        for (int i = 0; i < arrayList.size(); i++) {
            long n = uh3.n(((TL_stories.PeerStories) arrayList.get(i)).peer);
            if (!z || O1.D(0, n) != 0) {
                arrayList2.add(Long.valueOf(n));
            }
        }
        this.S.getOrCreateStoryViewer().K(this.c, null, arrayList2, 0, null, null, new udb(this.L, true), false);
    }

    @Override
    public final void t(defpackage.ue9 r29, int r30) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cm3.t(ue9, int):void");
    }

    @Override
    public final void u(mh3 mh3Var) {
        this.S.c5(mh3Var);
    }

    @Override
    public final ue9 x(ViewGroup viewGroup, int i) {
        hvb hvbVar;
        View view;
        ?? vn4Var;
        int i2;
        mh3 mh3Var;
        int i3;
        int i4 = 7;
        rl3 rl3Var = this.S;
        long j = this.W;
        Context context = this.c;
        switch (i) {
            case 0:
            case 21:
                int i5 = this.h;
                if (i5 != 2 && i5 != 15) {
                    hvbVar = null;
                    ?? mh3Var2 = new mh3(rl3Var, this.c, false, this.G, null);
                    if (O()) {
                        wl3 wl3Var = new wl3(this, (byte) 0);
                        mh3Var2.K1 = true;
                        mh3Var2.L1 = wl3Var;
                    }
                    mh3Var2.setArchivedPullAnimation(this.M);
                    mh3Var2.setPreloader(this.Q);
                    mh3Var2.setDialogCellDelegate(this);
                    mh3Var2.setIsTransitionSupport(this.T);
                    if (i == 21) {
                        mh3Var2.H = new hla(mh3Var2.getContext(), mh3Var2, false, 2131231214, mh3Var2.K4);
                        mh3Var2.G = true;
                    }
                    if (j != 0) {
                        mh3Var2.P0 = true;
                    }
                    view = mh3Var2;
                } else {
                    hvbVar = null;
                    view = new t19(context, null);
                }
                mh3Var = view;
                if (this.h == 15) {
                    jwb.h(lvb.d6, hvbVar, view);
                    mh3Var = view;
                    break;
                }
                break;
            case 1:
            case 13:
                vn4Var = new vn4(context, null);
                vn4Var.setIsSingleCell(true);
                if (i == 13) {
                    i4 = 18;
                }
                vn4Var.setViewType(i4);
                if (i4 == 18) {
                    vn4Var.setIgnoreHeightCheck(true);
                }
                if (i == 13) {
                    vn4Var.setItemsCount((int) ((pl.q.y * 0.5f) / pl.M(64.0f)));
                }
                mh3Var = vn4Var;
                break;
            case 2:
                ?? pj5Var = new pj5(context);
                pj5Var.setText(ag6.M0(2131746034, null));
                TextView textView = new TextView(context);
                zt2.s(textView, 1, 15.0f);
                xq8.x(textView, lvb.L6, null, null, 2131746033);
                int i6 = 3;
                if (ag6.a0) {
                    i2 = 3;
                } else {
                    i2 = 5;
                }
                textView.setGravity(i2 | 16);
                if (!ag6.a0) {
                    i6 = 5;
                }
                pj5Var.addView(textView, j0f.d(-1, -1.0f, i6 | 48, 17.0f, 15.0f, 17.0f, 0.0f));
                textView.setOnClickListener(new kj3(this, (byte) 1));
                mh3Var = pj5Var;
                break;
            case 3:
                ViewGroup b6Var = new b6(context, (byte) 11);
                jwb.h(lvb.a7, null, b6Var);
                View view2 = new View(context);
                jwb.Z(view2, context, 2131231235, lvb.b7);
                b6Var.addView(view2, j0f.c(-1.0f, -1));
                mh3Var = b6Var;
                break;
            case 4:
                ?? hg0Var = new hg0(context);
                ImageReceiver imageReceiver = new ImageReceiver(hg0Var);
                hg0Var.h = imageReceiver;
                hg0Var.n = new pc0((hvb) null);
                hg0Var.x = pl.M(40.0f);
                hg0Var.G = pl.M(10.0f);
                hg0Var.I = nic.t0;
                lvb.S(context);
                imageReceiver.q0(pl.M(26.0f));
                mh3Var = hg0Var;
                break;
            case 5:
                mh3Var = new pm3(context);
                break;
            case 6:
                mh3Var = new kic(context, 8, 0, false);
                break;
            case 7:
                View pj5Var2 = new pj5(context);
                mh3Var = pj5Var2;
                if (!rl3Var.O0) {
                    pj5Var2.setPadding(0, 0, 0, pl.M(12.0f));
                    mh3Var = pj5Var2;
                    break;
                }
                break;
            case 8:
                View mjaVar = new mja(context, (io9) null);
                Drawable W0 = lvb.W0(context, 2131231235, lvb.b7);
                qo2 qo2Var = new qo2(new ColorDrawable(lvb.w0(null, lvb.a7, false)), W0);
                qo2Var.x = true;
                mjaVar.setBackgroundDrawable(qo2Var);
                E(mjaVar, W0);
                mh3Var = mjaVar;
                break;
            case 9:
            case 12:
            default:
                View dsbVar = new dsb(context);
                mh3Var = dsbVar;
                if (this.h == 15) {
                    jwb.h(lvb.d6, null, dsbVar);
                    mh3Var = dsbVar;
                    break;
                }
                break;
            case 10:
                mh3Var = new bm3(this, context);
                break;
            case 11:
                View yl3Var = new yl3(this, context);
                Drawable W02 = lvb.W0(context, 2131231235, lvb.b7);
                qo2 qo2Var2 = new qo2(new ColorDrawable(lvb.w0(null, lvb.a7, false)), W02);
                qo2Var2.x = true;
                yl3Var.setBackgroundDrawable(qo2Var2);
                E(yl3Var, W02);
                mh3Var = yl3Var;
                break;
            case 14:
                pj5 pj5Var3 = new pj5(this.c, lvb.f7, 16, 0, false, null);
                pj5Var3.setHeight(32);
                pj5Var3.setClickable(false);
                mh3Var = pj5Var3;
                break;
            case 15:
                ?? linearLayout = new LinearLayout(context);
                linearLayout.b = new ArrayList();
                linearLayout.setOrientation(1);
                jwb.h(lvb.a7, null, linearLayout);
                mh3Var = linearLayout;
                break;
            case 16:
                mh3Var = new xl3(this, context);
                break;
            case 17:
                mh3Var = new qm3(context);
                break;
            case 18:
                vn4Var = new h82(context, (byte) 7);
                mh3Var = vn4Var;
                break;
            case 19:
                ViewGroup bm3Var = new bm3(this, context);
                bm3Var.addView(new ls(this.c, this.G, null, new vl3(this, (byte) 1), null), j0f.d(-1, -1.0f, 17, 0.0f, -40.0f, 0.0f, 0.0f));
                mh3Var = bm3Var;
                break;
            case 20:
                mh3Var = new q95(context, null);
                break;
            case 22:
                mh3Var = new pj5(context);
                break;
            case 23:
                mh3 mh3Var3 = new mh3(rl3Var, this.c, false, this.G, null);
                if (j != 0) {
                    mh3Var3.P0 = true;
                    mh3Var3.Q0 = true;
                }
                mh3Var = mh3Var3;
                break;
        }
        if (i != 5 && i != 19) {
            i3 = -2;
        } else {
            i3 = -1;
        }
        mh3Var.setLayoutParams(new ge9(-1, i3));
        return new ue9(mh3Var);
    }

    @Override
    public final void y(ue9 ue9Var) {
        View view = ue9Var.a;
        if (view instanceof mh3) {
            mh3 mh3Var = (mh3) view;
            mh3Var.a0(this.I, false);
            mh3Var.d0(this.y.contains(Long.valueOf(mh3Var.getDialogId())), false);
        }
    }

    public void K() {
    }

    public void L() {
    }

    public void M(TLRPC.User user) {
    }

    @Override
    public void o(mh3 mh3Var) {
    }

    @Override
    public void v(mh3 mh3Var) {
    }
}
