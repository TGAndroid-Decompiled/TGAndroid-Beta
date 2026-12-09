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
public class mm3 extends gf9 implements uh3 {
    public boolean E;
    public boolean F;
    public final int G;
    public boolean H;
    public boolean I;
    public long J;
    public boolean K;
    public xl3 L;
    public fk3 M;
    public Drawable P;
    public final jm3 Q;
    public boolean R;
    public final bm3 S;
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
        boolean z = o21.a;
    }

    public mm3(bm3 bm3Var, Context context, int i, int i2, boolean z, ArrayList arrayList, int i3, TLRPC.RequestPeerType requestPeerType) {
        boolean z2;
        this.c = context;
        this.S = bm3Var;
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
        this.W = bm3Var.a3;
        if (i2 == 0) {
            ?? obj = new Object();
            obj.a = new HashSet();
            obj.b = new HashSet();
            obj.c = new HashSet();
            obj.d = new ArrayList();
            obj.e = new vc(obj, (byte) 29);
            this.Q = obj;
        }
        this.U = requestPeerType;
    }

    public static void E(View view, Drawable drawable) {
        if (drawable != null) {
            try {
                lxb.x(view, drawable, nwb.b7, null, PorterDuff.Mode.MULTIPLY);
            } catch (Exception e) {
                mf4.g(e, true);
                return;
            }
        }
        int i = nwb.a7;
        mc3 mc3Var = new mc3((byte) 19);
        mc3 mc3Var2 = new mc3((byte) 20);
        int P = lxb.P(i, -1, 0, 0.0f, null);
        mc3Var2.c(P, view);
        fxb w = lxb.w(101, view);
        w.c(i, -1, 0, 0.0f, null);
        w.n = mc3Var;
        w.o = mc3Var2;
        w.m = false;
        w.g = P;
    }

    @Override
    public final boolean D(ig9 ig9Var) {
        int i = ig9Var.f;
        if (i != 1 && i != 5 && i != 3 && i != 8 && i != 7 && i != 10 && i != 11 && i != 13 && i != 15 && i != 16 && i != 18 && i != 19 && i != 20) {
            return true;
        }
        return false;
    }

    public final int F() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mm3.F():int");
    }

    public final int G(long j) {
        for (int i = 0; i < this.N.size(); i++) {
            if (((km3) this.N.get(i)).c != null && ((km3) this.N.get(i)).c.id == j) {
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
            i = lu2.j(2, i, xi7.s1(this.G).s);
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

    public final di7 I() {
        int i = this.h;
        if (i != 7 && i != 8) {
            return null;
        }
        return xi7.s1(this.G).N[this.h - 7];
    }

    public final Object J(int i) {
        if (i >= 0 && i < this.N.size()) {
            km3 km3Var = (km3) this.N.get(i);
            String str = km3Var.l;
            TLRPC.TL_contact tL_contact = km3Var.e;
            if (str != null) {
                return str;
            }
            TLRPC.Chat chat = km3Var.m;
            if (chat != null) {
                return chat;
            }
            TLRPC.User user = km3Var.n;
            if (user != null) {
                return user;
            }
            TLRPC.Dialog dialog = km3Var.c;
            if (dialog != null) {
                return dialog;
            }
            if (tL_contact != null) {
                return xi7.s1(this.G).X1(Long.valueOf(tL_contact.user_id));
            }
            TLRPC.RecentMeUrl recentMeUrl = km3Var.d;
            if (recentMeUrl != null) {
                return recentMeUrl;
            }
            return null;
        }
        return null;
    }

    public final void N(hf9 hf9Var, boolean z) {
        this.K = z;
        for (int i = 0; i < hf9Var.getChildCount(); i++) {
            if (hf9Var.getChildAt(i) instanceof yh3) {
                ((yh3) hf9Var.getChildAt(i)).e = z;
            }
        }
        for (int i2 = 0; i2 < hf9Var.getCachedChildCount(); i2++) {
            if (hf9Var.Q(i2) instanceof yh3) {
                ((yh3) hf9Var.Q(i2)).e = z;
            }
        }
        for (int i3 = 0; i3 < hf9Var.getHiddenChildCount(); i3++) {
            if (hf9Var.X(i3) instanceof yh3) {
                ((yh3) hf9Var.X(i3)).e = z;
            }
        }
        for (int i4 = 0; i4 < hf9Var.getAttachedScrapChildCount(); i4++) {
            if (hf9Var.P(i4) instanceof yh3) {
                ((yh3) hf9Var.P(i4)).e = z;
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
                    Collections.sort(this.d, new tw2(xi7.s1(i), currentTime, (byte) 1));
                    if (z) {
                        f();
                    }
                } catch (Exception e) {
                    mf4.g(e, true);
                }
            }
        }
    }

    public final void Q() {
        boolean z;
        if (this.r == 0 && this.h == 0 && !this.x && !xi7.s1(this.G).s.isEmpty()) {
            z = true;
        } else {
            z = false;
        }
        this.E = z;
    }

    public final void R() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mm3.R():void");
    }

    public final void S(bk3 bk3Var) {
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
        d72 d72Var = new d72(this, arrayList2, (byte) 1);
        arrayList3.size();
        ap2 a = x58.a(d72Var, true);
        this.a0 = false;
        if (bk3Var != null) {
            bk3Var.run();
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
        return ((km3) this.N.get(i)).k;
    }

    @Override
    public final int d(int i) {
        return ((km3) this.N.get(i)).a;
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
    public final void k(yh3 yh3Var) {
        int i = this.G;
        xi7.s1(i);
        if (xi7.s1(i).O1().J(yh3Var.getDialogId())) {
            bm3 bm3Var = this.S;
            bm3Var.getOrCreateStoryViewer().getClass();
            bm3Var.getOrCreateStoryViewer().H(bm3Var.getParentActivity(), yh3Var.getDialogId(), zeb.a((hf9) yh3Var.getParent()));
        }
    }

    @Override
    public final boolean l() {
        return this.y.isEmpty();
    }

    @Override
    public final void r() {
        boolean z;
        reb O1 = xi7.s1(this.G).O1();
        ArrayList arrayList = O1.h;
        if (arrayList.isEmpty()) {
            return;
        }
        if (O1.D(0, gi3.n(((TL_stories.PeerStories) arrayList.get(0)).peer)) != 0) {
            z = true;
        } else {
            z = false;
        }
        ArrayList arrayList2 = new ArrayList();
        for (int i = 0; i < arrayList.size(); i++) {
            long n = gi3.n(((TL_stories.PeerStories) arrayList.get(i)).peer);
            if (!z || O1.D(0, n) != 0) {
                arrayList2.add(Long.valueOf(n));
            }
        }
        this.S.getOrCreateStoryViewer().K(this.c, null, arrayList2, 0, null, null, new zeb(this.L, true), false);
    }

    @Override
    public final void t(defpackage.ig9 r29, int r30) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mm3.t(ig9, int):void");
    }

    @Override
    public final void v(yh3 yh3Var) {
        this.S.c5(yh3Var);
    }

    @Override
    public final ig9 x(ViewGroup viewGroup, int i) {
        int i2;
        iwb iwbVar;
        ?? r2;
        int i3;
        yh3 yh3Var;
        int i4;
        int i5 = 7;
        bm3 bm3Var = this.S;
        long j = this.W;
        Context context = this.c;
        switch (i) {
            case 0:
            case 21:
                int i6 = this.h;
                if (i6 != 2 && i6 != 15) {
                    i2 = 15;
                    iwbVar = null;
                    yh3 yh3Var2 = new yh3(bm3Var, this.c, false, this.G, null);
                    if (O()) {
                        gm3 gm3Var = new gm3(this, (byte) 0);
                        yh3Var2.J1 = true;
                        yh3Var2.K1 = gm3Var;
                    }
                    yh3Var2.setArchivedPullAnimation(this.M);
                    yh3Var2.setPreloader(this.Q);
                    yh3Var2.setDialogCellDelegate(this);
                    yh3Var2.setIsTransitionSupport(this.T);
                    if (i == 21) {
                        yh3Var2.G = new pma(yh3Var2.getContext(), yh3Var2, false, 2131231214, yh3Var2.J4);
                        yh3Var2.F = true;
                    }
                    if (j != 0) {
                        yh3Var2.O0 = true;
                    }
                    r2 = yh3Var2;
                } else {
                    i2 = 15;
                    iwbVar = null;
                    r2 = new m39(context, null);
                }
                if (this.h == i2) {
                    lxb.h(nwb.d6, iwbVar, r2);
                    break;
                }
                break;
            case 1:
            case 13:
                r2 = new bo4(context, null);
                r2.setIsSingleCell(true);
                if (i == 13) {
                    i5 = 18;
                }
                r2.setViewType(i5);
                if (i5 == 18) {
                    r2.setIgnoreHeightCheck(true);
                }
                if (i == 13) {
                    r2.setItemsCount((int) ((bm.q.y * 0.5f) / bm.M(64.0f)));
                    break;
                }
                break;
            case 2:
                ?? zk5Var = new zk5(context);
                zk5Var.setText(kh6.M0(2131746026, null));
                TextView textView = new TextView(context);
                lu2.s(textView, 1, 15.0f);
                js8.x(textView, nwb.L6, null, null, 2131746025);
                int i7 = 3;
                if (kh6.a0) {
                    i3 = 3;
                } else {
                    i3 = 5;
                }
                textView.setGravity(i3 | 16);
                if (!kh6.a0) {
                    i7 = 5;
                }
                zk5Var.addView(textView, k1f.d(-1, -1.0f, i7 | 48, 17.0f, 15.0f, 17.0f, 0.0f));
                textView.setOnClickListener(new kh3(this, (byte) 2));
                yh3Var = zk5Var;
                r2 = yh3Var;
                break;
            case 3:
                r2 = new b6(context, (byte) 11);
                lxb.h(nwb.a7, null, r2);
                View view = new View(context);
                lxb.Z(view, context, 2131231235, nwb.b7);
                r2.addView(view, k1f.c(-1.0f, -1));
                break;
            case 4:
                r2 = new rg0(context);
                ImageReceiver imageReceiver = new ImageReceiver(r2);
                r2.f = imageReceiver;
                r2.h = new zc0((iwb) null);
                r2.w = bm.M(40.0f);
                r2.F = bm.M(10.0f);
                r2.H = njc.t0;
                nwb.S(context);
                imageReceiver.q0(bm.M(26.0f));
                break;
            case 5:
                r2 = new zm3(context);
                break;
            case 6:
                r2 = new kjc(context, 8, 0, false);
                break;
            case 7:
                r2 = new zk5(context);
                if (!bm3Var.O0) {
                    r2.setPadding(0, 0, 0, bm.M(12.0f));
                    break;
                }
                break;
            case 8:
                r2 = new ska(context, (op9) null);
                Drawable X0 = nwb.X0(context, 2131231235, nwb.b7);
                zo2 zo2Var = new zo2(new ColorDrawable(nwb.x0(null, nwb.a7, false)), X0);
                zo2Var.x = true;
                r2.setBackgroundDrawable(zo2Var);
                E(r2, X0);
                break;
            case 9:
            case 12:
            default:
                r2 = new gtb(context);
                if (this.h == 15) {
                    lxb.h(nwb.d6, null, r2);
                    break;
                }
                break;
            case 10:
                r2 = new lm3(this, context);
                break;
            case 11:
                r2 = new im3(this, context);
                Drawable X02 = nwb.X0(context, 2131231235, nwb.b7);
                zo2 zo2Var2 = new zo2(new ColorDrawable(nwb.x0(null, nwb.a7, false)), X02);
                zo2Var2.x = true;
                r2.setBackgroundDrawable(zo2Var2);
                E(r2, X02);
                break;
            case 14:
                r2 = new zk5(this.c, nwb.f7, 16, 0, false, null);
                r2.setHeight(32);
                r2.setClickable(false);
                break;
            case 15:
                r2 = new LinearLayout(context);
                r2.b = new ArrayList();
                r2.setOrientation(1);
                lxb.h(nwb.a7, null, r2);
                break;
            case 16:
                r2 = new hm3(this, context);
                break;
            case 17:
                r2 = new an3(context);
                break;
            case 18:
                r2 = new q82(context, (byte) 7);
                break;
            case 19:
                r2 = new lm3(this, context);
                r2.addView(new ws(this.c, this.G, null, new fm3(this, (byte) 1), null), k1f.d(-1, -1.0f, 17, 0.0f, -40.0f, 0.0f, 0.0f));
                break;
            case 20:
                r2 = new bb5(context, null);
                break;
            case 22:
                r2 = new zk5(context);
                break;
            case 23:
                yh3 yh3Var3 = new yh3(bm3Var, this.c, false, this.G, null);
                yh3Var = yh3Var3;
                if (j != 0) {
                    yh3Var3.O0 = true;
                    yh3Var3.P0 = true;
                    yh3Var = yh3Var3;
                }
                r2 = yh3Var;
                break;
        }
        if (i != 5 && i != 19) {
            i4 = -2;
        } else {
            i4 = -1;
        }
        r2.setLayoutParams(new uf9(-1, i4));
        return new ig9(r2);
    }

    @Override
    public final void y(ig9 ig9Var) {
        View view = ig9Var.a;
        if (view instanceof yh3) {
            yh3 yh3Var = (yh3) view;
            yh3Var.Z(this.I, false);
            yh3Var.c0(this.y.contains(Long.valueOf(yh3Var.getDialogId())), false);
        }
    }

    public void K() {
    }

    public void L() {
    }

    public void M(TLRPC.User user) {
    }

    public void o(yh3 yh3Var) {
    }

    public void w(yh3 yh3Var) {
    }
}
