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
public class cm3 extends lc9 implements ih3 {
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
        boolean z = d21.a;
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
            obj.e = new rc(obj, (byte) 29);
            this.Q = obj;
        }
        this.U = requestPeerType;
    }

    public static void E(View view, Drawable drawable) {
        if (drawable != null) {
            try {
                vub.x(view, drawable, xtb.b7, null, PorterDuff.Mode.MULTIPLY);
            } catch (Exception e) {
                ve4.g(e, true);
                return;
            }
        }
        int i = xtb.a7;
        cc3 cc3Var = new cc3((byte) 19);
        cc3 cc3Var2 = new cc3((byte) 20);
        int P = vub.P(i, -1, 0, 0.0f, null);
        cc3Var2.a(P, view);
        pub w = vub.w(101, view);
        w.c(i, -1, 0, 0.0f, null);
        w.n = cc3Var;
        w.o = cc3Var2;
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
            i = wt2.k(2, i, zg7.s1(this.G).s);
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

    public final fg7 I() {
        int i = this.h;
        if (i != 7 && i != 8) {
            return null;
        }
        return zg7.s1(this.G).N[this.h - 7];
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
                return zg7.s1(this.G).X1(Long.valueOf(tL_contact.user_id));
            }
            TLRPC.RecentMeUrl recentMeUrl = am3Var.d;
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
            if (mc9Var.getChildAt(i) instanceof mh3) {
                ((mh3) mc9Var.getChildAt(i)).f = z;
            }
        }
        for (int i2 = 0; i2 < mc9Var.getCachedChildCount(); i2++) {
            if (mc9Var.Q(i2) instanceof mh3) {
                ((mh3) mc9Var.Q(i2)).f = z;
            }
        }
        for (int i3 = 0; i3 < mc9Var.getHiddenChildCount(); i3++) {
            if (mc9Var.X(i3) instanceof mh3) {
                ((mh3) mc9Var.X(i3)).f = z;
            }
        }
        for (int i4 = 0; i4 < mc9Var.getAttachedScrapChildCount(); i4++) {
            if (mc9Var.P(i4) instanceof mh3) {
                ((mh3) mc9Var.P(i4)).f = z;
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
                    Collections.sort(this.d, new jw2(zg7.s1(i), currentTime, (byte) 1));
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
        if (this.r == 0 && this.h == 0 && !this.x && !zg7.s1(this.G).s.isEmpty()) {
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
        qo2 a = b38.a(u62Var, true);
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
        zg7.s1(i);
        if (zg7.s1(i).O1().J(mh3Var.getDialogId())) {
            rl3 rl3Var = this.S;
            rl3Var.getOrCreateStoryViewer().getClass();
            rl3Var.getOrCreateStoryViewer().H(rl3Var.getParentActivity(), mh3Var.getDialogId(), fcb.a((mc9) mh3Var.getParent()));
        }
    }

    @Override
    public final boolean l() {
        return this.y.isEmpty();
    }

    @Override
    public final void r() {
        boolean z;
        xbb O1 = zg7.s1(this.G).O1();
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
        this.S.getOrCreateStoryViewer().K(this.c, null, arrayList2, 0, null, null, new fcb(this.L, true), false);
    }

    @Override
    public final void t(defpackage.pd9 r29, int r30) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cm3.t(pd9, int):void");
    }

    @Override
    public final void u(mh3 mh3Var) {
        this.S.c5(mh3Var);
    }

    @Override
    public final pd9 x(ViewGroup viewGroup, int i) {
        stb stbVar;
        View view;
        ?? ln4Var;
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
                    stbVar = null;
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
                        mh3Var2.H = new bka(mh3Var2.getContext(), mh3Var2, false, 2131231214, mh3Var2.K4);
                        mh3Var2.G = true;
                    }
                    if (j != 0) {
                        mh3Var2.P0 = true;
                    }
                    view = mh3Var2;
                } else {
                    stbVar = null;
                    view = new l09(context, null);
                }
                mh3Var = view;
                if (this.h == 15) {
                    vub.h(xtb.d6, stbVar, view);
                    mh3Var = view;
                    break;
                }
                break;
            case 1:
            case 13:
                ln4Var = new ln4(context, null);
                ln4Var.setIsSingleCell(true);
                if (i == 13) {
                    i4 = 18;
                }
                ln4Var.setViewType(i4);
                if (i4 == 18) {
                    ln4Var.setIgnoreHeightCheck(true);
                }
                if (i == 13) {
                    ln4Var.setItemsCount((int) ((ol.q.y * 0.5f) / ol.M(64.0f)));
                }
                mh3Var = ln4Var;
                break;
            case 2:
                ?? gj5Var = new gj5(context);
                gj5Var.setText(pf6.M0(2131746074, null));
                TextView textView = new TextView(context);
                wt2.t(textView, 1, 15.0f);
                op8.x(textView, xtb.L6, null, null, 2131746073);
                int i6 = 3;
                if (pf6.a0) {
                    i2 = 3;
                } else {
                    i2 = 5;
                }
                textView.setGravity(i2 | 16);
                if (!pf6.a0) {
                    i6 = 5;
                }
                gj5Var.addView(textView, tye.d(-1, -1.0f, i6 | 48, 17.0f, 15.0f, 17.0f, 0.0f));
                textView.setOnClickListener(new kj3(this, (byte) 1));
                mh3Var = gj5Var;
                break;
            case 3:
                ViewGroup b6Var = new b6(context, (byte) 11);
                vub.h(xtb.a7, null, b6Var);
                View view2 = new View(context);
                vub.Z(view2, context, 2131231235, xtb.b7);
                b6Var.addView(view2, tye.c(-1.0f, -1));
                mh3Var = b6Var;
                break;
            case 4:
                ?? gg0Var = new gg0(context);
                ImageReceiver imageReceiver = new ImageReceiver(gg0Var);
                gg0Var.h = imageReceiver;
                gg0Var.n = new oc0((stb) null);
                gg0Var.x = ol.M(40.0f);
                gg0Var.G = ol.M(10.0f);
                gg0Var.I = ygc.t0;
                xtb.S(context);
                imageReceiver.q0(ol.M(26.0f));
                mh3Var = gg0Var;
                break;
            case 5:
                mh3Var = new pm3(context);
                break;
            case 6:
                mh3Var = new vgc(context, 8, 0, false);
                break;
            case 7:
                View gj5Var2 = new gj5(context);
                mh3Var = gj5Var2;
                if (!rl3Var.O0) {
                    gj5Var2.setPadding(0, 0, 0, ol.M(12.0f));
                    mh3Var = gj5Var2;
                    break;
                }
                break;
            case 8:
                View fiaVar = new fia(context, (dn9) null);
                Drawable W0 = xtb.W0(context, 2131231235, xtb.b7);
                po2 po2Var = new po2(new ColorDrawable(xtb.w0(null, xtb.a7, false)), W0);
                po2Var.x = true;
                fiaVar.setBackgroundDrawable(po2Var);
                E(fiaVar, W0);
                mh3Var = fiaVar;
                break;
            case 9:
            case 12:
            default:
                View qqbVar = new qqb(context);
                mh3Var = qqbVar;
                if (this.h == 15) {
                    vub.h(xtb.d6, null, qqbVar);
                    mh3Var = qqbVar;
                    break;
                }
                break;
            case 10:
                mh3Var = new bm3(this, context);
                break;
            case 11:
                View yl3Var = new yl3(this, context);
                Drawable W02 = xtb.W0(context, 2131231235, xtb.b7);
                po2 po2Var2 = new po2(new ColorDrawable(xtb.w0(null, xtb.a7, false)), W02);
                po2Var2.x = true;
                yl3Var.setBackgroundDrawable(po2Var2);
                E(yl3Var, W02);
                mh3Var = yl3Var;
                break;
            case 14:
                gj5 gj5Var3 = new gj5(this.c, xtb.f7, 16, 0, false, null);
                gj5Var3.setHeight(32);
                gj5Var3.setClickable(false);
                mh3Var = gj5Var3;
                break;
            case 15:
                ?? linearLayout = new LinearLayout(context);
                linearLayout.b = new ArrayList();
                linearLayout.setOrientation(1);
                vub.h(xtb.a7, null, linearLayout);
                mh3Var = linearLayout;
                break;
            case 16:
                mh3Var = new xl3(this, context);
                break;
            case 17:
                mh3Var = new qm3(context);
                break;
            case 18:
                ln4Var = new h82(context, (byte) 7);
                mh3Var = ln4Var;
                break;
            case 19:
                ViewGroup bm3Var = new bm3(this, context);
                bm3Var.addView(new ks(this.c, this.G, null, new vl3(this, (byte) 1), null), tye.d(-1, -1.0f, 17, 0.0f, -40.0f, 0.0f, 0.0f));
                mh3Var = bm3Var;
                break;
            case 20:
                mh3Var = new h95(context, null);
                break;
            case 22:
                mh3Var = new gj5(context);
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
        mh3Var.setLayoutParams(new bd9(-1, i3));
        return new pd9(mh3Var);
    }

    @Override
    public final void y(pd9 pd9Var) {
        View view = pd9Var.a;
        if (view instanceof mh3) {
            mh3 mh3Var = (mh3) view;
            mh3Var.c0(this.I, false);
            mh3Var.e0(this.y.contains(Long.valueOf(mh3Var.getDialogId())), false);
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
