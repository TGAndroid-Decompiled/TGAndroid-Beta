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
public class pk3 extends k99 implements tf3 {
    public boolean E;
    public boolean F;
    public final int G;
    public boolean H;
    public boolean I;
    public long J;
    public boolean K;
    public zj3 L;
    public gi3 M;
    public Drawable P;
    public final mk3 Q;
    public boolean R;
    public final dk3 S;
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

    public pk3(dk3 dk3Var, Context context, int i, int i2, boolean z, ArrayList arrayList, int i3, TLRPC.RequestPeerType requestPeerType) {
        boolean z2;
        this.c = context;
        this.S = dk3Var;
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
        this.W = dk3Var.a3;
        if (i2 == 0) {
            ?? obj = new Object();
            obj.a = new HashSet();
            obj.b = new HashSet();
            obj.c = new HashSet();
            obj.d = new ArrayList();
            obj.e = new jc(obj, (byte) 29);
            this.Q = obj;
        }
        this.U = requestPeerType;
    }

    public static void E(View view, Drawable drawable) {
        if (drawable != null) {
            try {
                nrb.x(view, drawable, pqb.b7, null, PorterDuff.Mode.MULTIPLY);
            } catch (Exception e) {
                yc4.g(e, true);
                return;
            }
        }
        int i = pqb.a7;
        ma3 ma3Var = new ma3((byte) 17);
        ma3 ma3Var2 = new ma3((byte) 18);
        int P = nrb.P(i, -1, 0, 0.0f, null);
        ma3Var2.d(P, view);
        hrb w = nrb.w(101, view);
        w.c(i, -1, 0, 0.0f, null);
        w.n = ma3Var;
        w.o = ma3Var2;
        w.m = false;
        w.g = P;
    }

    @Override
    public final boolean D(na9 na9Var) {
        int i = na9Var.f;
        if (i != 1 && i != 5 && i != 3 && i != 8 && i != 7 && i != 10 && i != 11 && i != 13 && i != 15 && i != 16 && i != 18 && i != 19 && i != 20) {
            return true;
        }
        return false;
    }

    public final int F() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pk3.F():int");
    }

    public final int G(long j) {
        for (int i = 0; i < this.N.size(); i++) {
            if (((nk3) this.N.get(i)).c != null && ((nk3) this.N.get(i)).c.id == j) {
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
            i = ks2.k(2, i, ce7.s1(this.G).s);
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

    public final id7 I() {
        int i = this.h;
        if (i != 7 && i != 8) {
            return null;
        }
        return ce7.s1(this.G).N[this.h - 7];
    }

    public final Object J(int i) {
        if (i >= 0 && i < this.N.size()) {
            nk3 nk3Var = (nk3) this.N.get(i);
            String str = nk3Var.l;
            TLRPC.TL_contact tL_contact = nk3Var.e;
            if (str != null) {
                return str;
            }
            TLRPC.Chat chat = nk3Var.m;
            if (chat != null) {
                return chat;
            }
            TLRPC.User user = nk3Var.n;
            if (user != null) {
                return user;
            }
            TLRPC.Dialog dialog = nk3Var.c;
            if (dialog != null) {
                return dialog;
            }
            if (tL_contact != null) {
                return ce7.s1(this.G).X1(Long.valueOf(tL_contact.user_id));
            }
            TLRPC.RecentMeUrl recentMeUrl = nk3Var.d;
            if (recentMeUrl != null) {
                return recentMeUrl;
            }
            return null;
        }
        return null;
    }

    public final void N(l99 l99Var, boolean z) {
        this.K = z;
        for (int i = 0; i < l99Var.getChildCount(); i++) {
            if (l99Var.getChildAt(i) instanceof xf3) {
                ((xf3) l99Var.getChildAt(i)).f = z;
            }
        }
        for (int i2 = 0; i2 < l99Var.getCachedChildCount(); i2++) {
            if (l99Var.Q(i2) instanceof xf3) {
                ((xf3) l99Var.Q(i2)).f = z;
            }
        }
        for (int i3 = 0; i3 < l99Var.getHiddenChildCount(); i3++) {
            if (l99Var.X(i3) instanceof xf3) {
                ((xf3) l99Var.X(i3)).f = z;
            }
        }
        for (int i4 = 0; i4 < l99Var.getAttachedScrapChildCount(); i4++) {
            if (l99Var.P(i4) instanceof xf3) {
                ((xf3) l99Var.P(i4)).f = z;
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
                    Collections.sort(this.d, new vu2(ce7.s1(i), currentTime, (byte) 1));
                    if (z) {
                        f();
                    }
                } catch (Exception e) {
                    yc4.g(e, true);
                }
            }
        }
    }

    public final void Q() {
        boolean z;
        if (this.r == 0 && this.h == 0 && !this.x && !ce7.s1(this.G).s.isEmpty()) {
            z = true;
        } else {
            z = false;
        }
        this.E = z;
    }

    public final void R() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pk3.R():void");
    }

    public final void S(ci3 ci3Var) {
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
        jk3 jk3Var = new jk3(this, arrayList2, (byte) 0);
        arrayList3.size();
        jn2 a = zz7.a(jk3Var, true);
        this.a0 = false;
        if (ci3Var != null) {
            ci3Var.run();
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
        return ((nk3) this.N.get(i)).k;
    }

    @Override
    public final int d(int i) {
        return ((nk3) this.N.get(i)).a;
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
    public final void k(xf3 xf3Var) {
        int i = this.G;
        ce7.s1(i);
        if (ce7.s1(i).O1().J(xf3Var.getDialogId())) {
            dk3 dk3Var = this.S;
            dk3Var.getOrCreateStoryViewer().getClass();
            dk3Var.getOrCreateStoryViewer().H(dk3Var.getParentActivity(), xf3Var.getDialogId(), a9b.a((l99) xf3Var.getParent()));
        }
    }

    @Override
    public final boolean m() {
        return this.y.isEmpty();
    }

    @Override
    public final void r() {
        boolean z;
        s8b O1 = ce7.s1(this.G).O1();
        ArrayList arrayList = O1.h;
        if (arrayList.isEmpty()) {
            return;
        }
        if (O1.D(0, fg3.n(((TL_stories.PeerStories) arrayList.get(0)).peer)) != 0) {
            z = true;
        } else {
            z = false;
        }
        ArrayList arrayList2 = new ArrayList();
        for (int i = 0; i < arrayList.size(); i++) {
            long n = fg3.n(((TL_stories.PeerStories) arrayList.get(i)).peer);
            if (!z || O1.D(0, n) != 0) {
                arrayList2.add(Long.valueOf(n));
            }
        }
        this.S.getOrCreateStoryViewer().K(this.c, null, arrayList2, 0, null, null, new a9b(this.L, true), false);
    }

    @Override
    public final void t(defpackage.na9 r29, int r30) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pk3.t(na9, int):void");
    }

    @Override
    public final void v(xf3 xf3Var) {
        this.S.b5(xf3Var);
    }

    @Override
    public final na9 x(ViewGroup viewGroup, int i) {
        kqb kqbVar;
        View view;
        ?? pl4Var;
        int i2;
        xf3 xf3Var;
        int i3;
        int i4 = 7;
        dk3 dk3Var = this.S;
        long j = this.W;
        Context context = this.c;
        switch (i) {
            case 0:
            case 21:
                int i5 = this.h;
                if (i5 != 2 && i5 != 15) {
                    kqbVar = null;
                    ?? xf3Var2 = new xf3(dk3Var, this.c, false, this.G, null);
                    if (O()) {
                        ik3 ik3Var = new ik3(this, (byte) 0);
                        xf3Var2.K1 = true;
                        xf3Var2.L1 = ik3Var;
                    }
                    xf3Var2.setArchivedPullAnimation(this.M);
                    xf3Var2.setPreloader(this.Q);
                    xf3Var2.setDialogCellDelegate(this);
                    xf3Var2.setIsTransitionSupport(this.T);
                    if (i == 21) {
                        xf3Var2.H = new zga(xf3Var2.getContext(), xf3Var2, false, 2131231214, xf3Var2.K4);
                        xf3Var2.G = true;
                    }
                    if (j != 0) {
                        xf3Var2.P0 = true;
                    }
                    view = xf3Var2;
                } else {
                    kqbVar = null;
                    view = new hx8(context, null);
                }
                xf3Var = view;
                if (this.h == 15) {
                    nrb.h(pqb.d6, kqbVar, view);
                    xf3Var = view;
                    break;
                }
                break;
            case 1:
            case 13:
                pl4Var = new pl4(context, null);
                pl4Var.setIsSingleCell(true);
                if (i == 13) {
                    i4 = 18;
                }
                pl4Var.setViewType(i4);
                if (i4 == 18) {
                    pl4Var.setIgnoreHeightCheck(true);
                }
                if (i == 13) {
                    pl4Var.setItemsCount((int) ((gl.q.y * 0.5f) / gl.M(64.0f)));
                }
                xf3Var = pl4Var;
                break;
            case 2:
                ?? kg5Var = new kg5(context);
                kg5Var.setText(sc6.M0(2131746079, null));
                TextView textView = new TextView(context);
                ks2.t(textView, 1, 15.0f);
                km8.x(textView, pqb.L6, null, null, 2131746078);
                int i6 = 3;
                if (sc6.a0) {
                    i2 = 3;
                } else {
                    i2 = 5;
                }
                textView.setGravity(i2 | 16);
                if (!sc6.a0) {
                    i6 = 5;
                }
                kg5Var.addView(textView, que.d(-1, -1.0f, i6 | 48, 17.0f, 15.0f, 17.0f, 0.0f));
                textView.setOnClickListener(new vh3(this, (byte) 1));
                xf3Var = kg5Var;
                break;
            case 3:
                ViewGroup b6Var = new b6(context, (byte) 11);
                nrb.h(pqb.a7, null, b6Var);
                View view2 = new View(context);
                nrb.Z(view2, context, 2131231235, pqb.b7);
                b6Var.addView(view2, que.c(-1.0f, -1));
                xf3Var = b6Var;
                break;
            case 4:
                ?? jf0Var = new jf0(context);
                ImageReceiver imageReceiver = new ImageReceiver(jf0Var);
                jf0Var.h = imageReceiver;
                jf0Var.n = new rb0((kqb) null);
                jf0Var.x = gl.M(40.0f);
                jf0Var.G = gl.M(10.0f);
                jf0Var.I = pdc.t0;
                pqb.S(context);
                imageReceiver.q0(gl.M(26.0f));
                xf3Var = jf0Var;
                break;
            case 5:
                xf3Var = new cl3(context);
                break;
            case 6:
                xf3Var = new mdc(context, 8, 0, false);
                break;
            case 7:
                View kg5Var2 = new kg5(context);
                xf3Var = kg5Var2;
                if (!dk3Var.O0) {
                    kg5Var2.setPadding(0, 0, 0, gl.M(12.0f));
                    xf3Var = kg5Var2;
                    break;
                }
                break;
            case 8:
                View efaVar = new efa(context, (ck9) null);
                Drawable W0 = pqb.W0(context, 2131231235, pqb.b7);
                in2 in2Var = new in2(new ColorDrawable(pqb.w0(null, pqb.a7, false)), W0);
                in2Var.x = true;
                efaVar.setBackgroundDrawable(in2Var);
                E(efaVar, W0);
                xf3Var = efaVar;
                break;
            case 9:
            case 12:
            default:
                View hnbVar = new hnb(context);
                xf3Var = hnbVar;
                if (this.h == 15) {
                    nrb.h(pqb.d6, null, hnbVar);
                    xf3Var = hnbVar;
                    break;
                }
                break;
            case 10:
                xf3Var = new ok3(this, context);
                break;
            case 11:
                View lk3Var = new lk3(this, context);
                Drawable W02 = pqb.W0(context, 2131231235, pqb.b7);
                in2 in2Var2 = new in2(new ColorDrawable(pqb.w0(null, pqb.a7, false)), W02);
                in2Var2.x = true;
                lk3Var.setBackgroundDrawable(in2Var2);
                E(lk3Var, W02);
                xf3Var = lk3Var;
                break;
            case 14:
                kg5 kg5Var3 = new kg5(this.c, pqb.f7, 16, 0, false, null);
                kg5Var3.setHeight(32);
                kg5Var3.setClickable(false);
                xf3Var = kg5Var3;
                break;
            case 15:
                ?? linearLayout = new LinearLayout(context);
                linearLayout.b = new ArrayList();
                linearLayout.setOrientation(1);
                nrb.h(pqb.a7, null, linearLayout);
                xf3Var = linearLayout;
                break;
            case 16:
                xf3Var = new kk3(this, context);
                break;
            case 17:
                xf3Var = new dl3(context);
                break;
            case 18:
                pl4Var = new z62(context, (byte) 7);
                xf3Var = pl4Var;
                break;
            case 19:
                ViewGroup ok3Var = new ok3(this, context);
                ok3Var.addView(new yr(this.c, this.G, null, new hk3(this, (byte) 1), null), que.d(-1, -1.0f, 17, 0.0f, -40.0f, 0.0f, 0.0f));
                xf3Var = ok3Var;
                break;
            case 20:
                xf3Var = new m65(context, null);
                break;
            case 22:
                xf3Var = new kg5(context);
                break;
            case 23:
                xf3 xf3Var3 = new xf3(dk3Var, this.c, false, this.G, null);
                if (j != 0) {
                    xf3Var3.P0 = true;
                    xf3Var3.Q0 = true;
                }
                xf3Var = xf3Var3;
                break;
        }
        if (i != 5 && i != 19) {
            i3 = -2;
        } else {
            i3 = -1;
        }
        xf3Var.setLayoutParams(new z99(-1, i3));
        return new na9(xf3Var);
    }

    @Override
    public final void y(na9 na9Var) {
        View view = na9Var.a;
        if (view instanceof xf3) {
            xf3 xf3Var = (xf3) view;
            xf3Var.b0(this.I, false);
            xf3Var.d0(this.y.contains(Long.valueOf(xf3Var.getDialogId())), false);
        }
    }

    public void K() {
    }

    public void L() {
    }

    public void M(TLRPC.User user) {
    }

    public void o(xf3 xf3Var) {
    }

    public void w(xf3 xf3Var) {
    }
}
