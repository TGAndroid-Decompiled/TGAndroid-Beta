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
public class dm3 extends lc9 implements jh3 {
    public boolean E;
    public boolean F;
    public final int G;
    public boolean H;
    public boolean I;
    public long J;
    public boolean K;
    public ol3 L;
    public wj3 M;
    public Drawable P;
    public final am3 Q;
    public boolean R;
    public final sl3 S;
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

    public dm3(sl3 sl3Var, Context context, int i, int i2, boolean z, ArrayList arrayList, int i3, TLRPC.RequestPeerType requestPeerType) {
        boolean z2;
        this.c = context;
        this.S = sl3Var;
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
        this.W = sl3Var.a3;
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
                uub.x(view, drawable, wtb.b7, null, PorterDuff.Mode.MULTIPLY);
            } catch (Exception e) {
                ve4.g(e, true);
                return;
            }
        }
        int i = wtb.a7;
        dc3 dc3Var = new dc3((byte) 19);
        dc3 dc3Var2 = new dc3((byte) 20);
        int P = uub.P(i, -1, 0, 0.0f, null);
        dc3Var2.a(P, view);
        oub w = uub.w(101, view);
        w.c(i, -1, 0, 0.0f, null);
        w.n = dc3Var;
        w.o = dc3Var2;
        w.m = false;
        w.g = P;
    }

    @Override
    public final boolean D(pd9 pd9Var) {
        int i = pd9Var.f;
        if (i != 1 && i != 5 && i != 3 && i != 8 && i != 7 && i != 10 && i != 11 && i != 13 && i != 15 && i != 16 && i != 18 && i != 19 && i != 20) {
            return true;
        }
        return false;
    }

    public final int F() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dm3.F():int");
    }

    public final int G(long j) {
        for (int i = 0; i < this.N.size(); i++) {
            if (((bm3) this.N.get(i)).c != null && ((bm3) this.N.get(i)).c.id == j) {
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
            i = zt2.j(2, i, ah7.s1(this.G).s);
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

    public final gg7 I() {
        int i = this.h;
        if (i != 7 && i != 8) {
            return null;
        }
        return ah7.s1(this.G).N[this.h - 7];
    }

    public final Object J(int i) {
        if (i >= 0 && i < this.N.size()) {
            bm3 bm3Var = (bm3) this.N.get(i);
            String str = bm3Var.l;
            TLRPC.TL_contact tL_contact = bm3Var.e;
            if (str != null) {
                return str;
            }
            TLRPC.Chat chat = bm3Var.m;
            if (chat != null) {
                return chat;
            }
            TLRPC.User user = bm3Var.n;
            if (user != null) {
                return user;
            }
            TLRPC.Dialog dialog = bm3Var.c;
            if (dialog != null) {
                return dialog;
            }
            if (tL_contact != null) {
                return ah7.s1(this.G).X1(Long.valueOf(tL_contact.user_id));
            }
            TLRPC.RecentMeUrl recentMeUrl = bm3Var.d;
            if (recentMeUrl != null) {
                return recentMeUrl;
            }
            return null;
        }
        return null;
    }

    public final void N(mc9 mc9Var, boolean z) {
        this.K = z;
        for (int i = 0; i < mc9Var.getChildCount(); i++) {
            if (mc9Var.getChildAt(i) instanceof nh3) {
                ((nh3) mc9Var.getChildAt(i)).f = z;
            }
        }
        for (int i2 = 0; i2 < mc9Var.getCachedChildCount(); i2++) {
            if (mc9Var.Q(i2) instanceof nh3) {
                ((nh3) mc9Var.Q(i2)).f = z;
            }
        }
        for (int i3 = 0; i3 < mc9Var.getHiddenChildCount(); i3++) {
            if (mc9Var.X(i3) instanceof nh3) {
                ((nh3) mc9Var.X(i3)).f = z;
            }
        }
        for (int i4 = 0; i4 < mc9Var.getAttachedScrapChildCount(); i4++) {
            if (mc9Var.P(i4) instanceof nh3) {
                ((nh3) mc9Var.P(i4)).f = z;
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
                    Collections.sort(this.d, new kw2(ah7.s1(i), currentTime, (byte) 1));
                    if (z) {
                        f();
                    }
                } catch (Exception e) {
                    ve4.g(e, true);
                }
            }
        }
    }

    public final void Q() {
        boolean z;
        if (this.r == 0 && this.h == 0 && !this.x && !ah7.s1(this.G).s.isEmpty()) {
            z = true;
        } else {
            z = false;
        }
        this.E = z;
    }

    public final void R() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dm3.R():void");
    }

    public final void S(sj3 sj3Var) {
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
        v62 v62Var = new v62(this, arrayList2, (byte) 1);
        arrayList3.size();
        ro2 a = b38.a(v62Var, true);
        this.a0 = false;
        if (sj3Var != null) {
            sj3Var.run();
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
        return ((bm3) this.N.get(i)).k;
    }

    @Override
    public final int d(int i) {
        return ((bm3) this.N.get(i)).a;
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
    public final void k(nh3 nh3Var) {
        int i = this.G;
        ah7.s1(i);
        if (ah7.s1(i).O1().J(nh3Var.getDialogId())) {
            sl3 sl3Var = this.S;
            sl3Var.getOrCreateStoryViewer().getClass();
            sl3Var.getOrCreateStoryViewer().H(sl3Var.getParentActivity(), nh3Var.getDialogId(), fcb.a((mc9) nh3Var.getParent()));
        }
    }

    @Override
    public final boolean l() {
        return this.y.isEmpty();
    }

    @Override
    public final void r() {
        boolean z;
        xbb O1 = ah7.s1(this.G).O1();
        ArrayList arrayList = O1.h;
        if (arrayList.isEmpty()) {
            return;
        }
        if (O1.D(0, vh3.n(((TL_stories.PeerStories) arrayList.get(0)).peer)) != 0) {
            z = true;
        } else {
            z = false;
        }
        ArrayList arrayList2 = new ArrayList();
        for (int i = 0; i < arrayList.size(); i++) {
            long n = vh3.n(((TL_stories.PeerStories) arrayList.get(i)).peer);
            if (!z || O1.D(0, n) != 0) {
                arrayList2.add(Long.valueOf(n));
            }
        }
        this.S.getOrCreateStoryViewer().K(this.c, null, arrayList2, 0, null, null, new fcb(this.L, true), false);
    }

    @Override
    public final void t(defpackage.pd9 r29, int r30) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dm3.t(pd9, int):void");
    }

    @Override
    public final void u(nh3 nh3Var) {
        this.S.c5(nh3Var);
    }

    @Override
    public final pd9 x(ViewGroup viewGroup, int i) {
        stb stbVar;
        View view;
        ?? mn4Var;
        int i2;
        nh3 nh3Var;
        int i3;
        int i4 = 7;
        sl3 sl3Var = this.S;
        long j = this.W;
        Context context = this.c;
        switch (i) {
            case 0:
            case 21:
                int i5 = this.h;
                if (i5 != 2 && i5 != 15) {
                    stbVar = null;
                    ?? nh3Var2 = new nh3(sl3Var, this.c, false, this.G, null);
                    if (O()) {
                        xl3 xl3Var = new xl3(this, (byte) 0);
                        nh3Var2.K1 = true;
                        nh3Var2.L1 = xl3Var;
                    }
                    nh3Var2.setArchivedPullAnimation(this.M);
                    nh3Var2.setPreloader(this.Q);
                    nh3Var2.setDialogCellDelegate(this);
                    nh3Var2.setIsTransitionSupport(this.T);
                    if (i == 21) {
                        nh3Var2.H = new bka(nh3Var2.getContext(), nh3Var2, false, 2131231214, nh3Var2.K4);
                        nh3Var2.G = true;
                    }
                    if (j != 0) {
                        nh3Var2.P0 = true;
                    }
                    view = nh3Var2;
                } else {
                    stbVar = null;
                    view = new m09(context, null);
                }
                nh3Var = view;
                if (this.h == 15) {
                    uub.h(wtb.d6, stbVar, view);
                    nh3Var = view;
                    break;
                }
                break;
            case 1:
            case 13:
                mn4Var = new mn4(context, null);
                mn4Var.setIsSingleCell(true);
                if (i == 13) {
                    i4 = 18;
                }
                mn4Var.setViewType(i4);
                if (i4 == 18) {
                    mn4Var.setIgnoreHeightCheck(true);
                }
                if (i == 13) {
                    mn4Var.setItemsCount((int) ((pl.q.y * 0.5f) / pl.M(64.0f)));
                }
                nh3Var = mn4Var;
                break;
            case 2:
                ?? hj5Var = new hj5(context);
                hj5Var.setText(qf6.M0(2131746074, null));
                TextView textView = new TextView(context);
                zt2.s(textView, 1, 15.0f);
                op8.x(textView, wtb.L6, null, null, 2131746073);
                int i6 = 3;
                if (qf6.a0) {
                    i2 = 3;
                } else {
                    i2 = 5;
                }
                textView.setGravity(i2 | 16);
                if (!qf6.a0) {
                    i6 = 5;
                }
                hj5Var.addView(textView, sye.d(-1, -1.0f, i6 | 48, 17.0f, 15.0f, 17.0f, 0.0f));
                textView.setOnClickListener(new lj3(this, (byte) 1));
                nh3Var = hj5Var;
                break;
            case 3:
                ViewGroup b6Var = new b6(context, (byte) 11);
                uub.h(wtb.a7, null, b6Var);
                View view2 = new View(context);
                uub.Z(view2, context, 2131231235, wtb.b7);
                b6Var.addView(view2, sye.c(-1.0f, -1));
                nh3Var = b6Var;
                break;
            case 4:
                ?? hg0Var = new hg0(context);
                ImageReceiver imageReceiver = new ImageReceiver(hg0Var);
                hg0Var.h = imageReceiver;
                hg0Var.n = new pc0((stb) null);
                hg0Var.x = pl.M(40.0f);
                hg0Var.G = pl.M(10.0f);
                hg0Var.I = ygc.t0;
                wtb.S(context);
                imageReceiver.q0(pl.M(26.0f));
                nh3Var = hg0Var;
                break;
            case 5:
                nh3Var = new qm3(context);
                break;
            case 6:
                nh3Var = new vgc(context, 8, 0, false);
                break;
            case 7:
                View hj5Var2 = new hj5(context);
                nh3Var = hj5Var2;
                if (!sl3Var.O0) {
                    hj5Var2.setPadding(0, 0, 0, pl.M(12.0f));
                    nh3Var = hj5Var2;
                    break;
                }
                break;
            case 8:
                View fiaVar = new fia(context, (ep9) null);
                Drawable W0 = wtb.W0(context, 2131231235, wtb.b7);
                qo2 qo2Var = new qo2(new ColorDrawable(wtb.w0(null, wtb.a7, false)), W0);
                qo2Var.x = true;
                fiaVar.setBackgroundDrawable(qo2Var);
                E(fiaVar, W0);
                nh3Var = fiaVar;
                break;
            case 9:
            case 12:
            default:
                View qqbVar = new qqb(context);
                nh3Var = qqbVar;
                if (this.h == 15) {
                    uub.h(wtb.d6, null, qqbVar);
                    nh3Var = qqbVar;
                    break;
                }
                break;
            case 10:
                nh3Var = new cm3(this, context);
                break;
            case 11:
                View zl3Var = new zl3(this, context);
                Drawable W02 = wtb.W0(context, 2131231235, wtb.b7);
                qo2 qo2Var2 = new qo2(new ColorDrawable(wtb.w0(null, wtb.a7, false)), W02);
                qo2Var2.x = true;
                zl3Var.setBackgroundDrawable(qo2Var2);
                E(zl3Var, W02);
                nh3Var = zl3Var;
                break;
            case 14:
                hj5 hj5Var3 = new hj5(this.c, wtb.f7, 16, 0, false, null);
                hj5Var3.setHeight(32);
                hj5Var3.setClickable(false);
                nh3Var = hj5Var3;
                break;
            case 15:
                ?? linearLayout = new LinearLayout(context);
                linearLayout.b = new ArrayList();
                linearLayout.setOrientation(1);
                uub.h(wtb.a7, null, linearLayout);
                nh3Var = linearLayout;
                break;
            case 16:
                nh3Var = new yl3(this, context);
                break;
            case 17:
                nh3Var = new rm3(context);
                break;
            case 18:
                mn4Var = new i82(context, (byte) 7);
                nh3Var = mn4Var;
                break;
            case 19:
                ViewGroup cm3Var = new cm3(this, context);
                cm3Var.addView(new ls(this.c, this.G, null, new wl3(this, (byte) 1), null), sye.d(-1, -1.0f, 17, 0.0f, -40.0f, 0.0f, 0.0f));
                nh3Var = cm3Var;
                break;
            case 20:
                nh3Var = new i95(context, null);
                break;
            case 22:
                nh3Var = new hj5(context);
                break;
            case 23:
                nh3 nh3Var3 = new nh3(sl3Var, this.c, false, this.G, null);
                if (j != 0) {
                    nh3Var3.P0 = true;
                    nh3Var3.Q0 = true;
                }
                nh3Var = nh3Var3;
                break;
        }
        if (i != 5 && i != 19) {
            i3 = -2;
        } else {
            i3 = -1;
        }
        nh3Var.setLayoutParams(new bd9(-1, i3));
        return new pd9(nh3Var);
    }

    @Override
    public final void y(pd9 pd9Var) {
        View view = pd9Var.a;
        if (view instanceof nh3) {
            nh3 nh3Var = (nh3) view;
            nh3Var.c0(this.I, false);
            nh3Var.e0(this.y.contains(Long.valueOf(nh3Var.getDialogId())), false);
        }
    }

    public void K() {
    }

    public void L() {
    }

    public void M(TLRPC.User user) {
    }

    @Override
    public void o(nh3 nh3Var) {
    }

    @Override
    public void v(nh3 nh3Var) {
    }
}
