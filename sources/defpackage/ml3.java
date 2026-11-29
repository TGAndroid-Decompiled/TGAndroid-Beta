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
public class ml3 extends t99 implements tg3 {
    public boolean E;
    public boolean F;
    public final int G;
    public boolean H;
    public boolean I;
    public long J;
    public boolean K;
    public xk3 L;
    public ej3 M;
    public Drawable P;
    public final jl3 Q;
    public boolean R;
    public final bl3 S;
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
        boolean z = f21.a;
    }

    public ml3(bl3 bl3Var, Context context, int i, int i2, boolean z, ArrayList arrayList, int i3, TLRPC.RequestPeerType requestPeerType) {
        boolean z2;
        this.c = context;
        this.S = bl3Var;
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
        this.W = bl3Var.a3;
        if (i2 == 0) {
            ?? obj = new Object();
            obj.a = new HashSet();
            obj.b = new HashSet();
            obj.c = new HashSet();
            obj.d = new ArrayList();
            obj.e = new kd(obj, (byte) 29);
            this.Q = obj;
        }
        this.U = requestPeerType;
    }

    public static void E(View view, Drawable drawable) {
        if (drawable != null) {
            try {
                asb.x(view, drawable, brb.b7, null, PorterDuff.Mode.MULTIPLY);
            } catch (Exception e) {
                fd4.g(e, true);
                return;
            }
        }
        int i = brb.a7;
        lb3 lb3Var = new lb3((byte) 19);
        lb3 lb3Var2 = new lb3((byte) 20);
        int P = asb.P(i, -1, 0, 0.0f, null);
        lb3Var2.a(P, view);
        urb w = asb.w(101, view);
        w.c(i, -1, 0, 0.0f, null);
        w.n = lb3Var;
        w.o = lb3Var2;
        w.m = false;
        w.g = P;
    }

    @Override
    public final boolean D(xa9 xa9Var) {
        int i = xa9Var.f;
        if (i != 1 && i != 5 && i != 3 && i != 8 && i != 7 && i != 10 && i != 11 && i != 13 && i != 15 && i != 16 && i != 18 && i != 19 && i != 20) {
            return true;
        }
        return false;
    }

    public final int F() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ml3.F():int");
    }

    public final int G(long j) {
        for (int i = 0; i < this.N.size(); i++) {
            if (((kl3) this.N.get(i)).c != null && ((kl3) this.N.get(i)).c.id == j) {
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
            i = ht2.k(2, i, ye7.t1(this.G).s);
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

    public final ee7 I() {
        int i = this.h;
        if (i != 7 && i != 8) {
            return null;
        }
        return ye7.t1(this.G).N[this.h - 7];
    }

    public final Object J(int i) {
        if (i >= 0 && i < this.N.size()) {
            kl3 kl3Var = (kl3) this.N.get(i);
            String str = kl3Var.l;
            TLRPC.TL_contact tL_contact = kl3Var.e;
            if (str != null) {
                return str;
            }
            TLRPC.Chat chat = kl3Var.m;
            if (chat != null) {
                return chat;
            }
            TLRPC.User user = kl3Var.n;
            if (user != null) {
                return user;
            }
            TLRPC.Dialog dialog = kl3Var.c;
            if (dialog != null) {
                return dialog;
            }
            if (tL_contact != null) {
                return ye7.t1(this.G).Y1(Long.valueOf(tL_contact.user_id));
            }
            TLRPC.RecentMeUrl recentMeUrl = kl3Var.d;
            if (recentMeUrl != null) {
                return recentMeUrl;
            }
            return null;
        }
        return null;
    }

    public final void N(u99 u99Var, boolean z) {
        this.K = z;
        for (int i = 0; i < u99Var.getChildCount(); i++) {
            if (u99Var.getChildAt(i) instanceof xg3) {
                ((xg3) u99Var.getChildAt(i)).f = z;
            }
        }
        for (int i2 = 0; i2 < u99Var.getCachedChildCount(); i2++) {
            if (u99Var.Q(i2) instanceof xg3) {
                ((xg3) u99Var.Q(i2)).f = z;
            }
        }
        for (int i3 = 0; i3 < u99Var.getHiddenChildCount(); i3++) {
            if (u99Var.X(i3) instanceof xg3) {
                ((xg3) u99Var.X(i3)).f = z;
            }
        }
        for (int i4 = 0; i4 < u99Var.getAttachedScrapChildCount(); i4++) {
            if (u99Var.P(i4) instanceof xg3) {
                ((xg3) u99Var.P(i4)).f = z;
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
                    Collections.sort(this.d, new sv2(ye7.t1(i), currentTime, (byte) 1));
                    if (z) {
                        f();
                    }
                } catch (Exception e) {
                    fd4.g(e, true);
                }
            }
        }
    }

    public final void Q() {
        boolean z;
        if (this.r == 0 && this.h == 0 && !this.x && !ye7.t1(this.G).s.isEmpty()) {
            z = true;
        } else {
            z = false;
        }
        this.E = z;
    }

    public final void R() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ml3.R():void");
    }

    public final void S(aj3 aj3Var) {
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
        l62 l62Var = new l62(this, arrayList2, (byte) 1);
        arrayList3.size();
        ho2 a = l08.a(l62Var, true);
        this.a0 = false;
        if (aj3Var != null) {
            aj3Var.run();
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
        return ((kl3) this.N.get(i)).k;
    }

    @Override
    public final int d(int i) {
        return ((kl3) this.N.get(i)).a;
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
    public final void k(xg3 xg3Var) {
        int i = this.G;
        ye7.t1(i);
        if (ye7.t1(i).P1().J(xg3Var.getDialogId())) {
            bl3 bl3Var = this.S;
            bl3Var.getOrCreateStoryViewer().getClass();
            bl3Var.getOrCreateStoryViewer().H(bl3Var.getParentActivity(), xg3Var.getDialogId(), i9b.a((u99) xg3Var.getParent()));
        }
    }

    @Override
    public final boolean m() {
        return this.y.isEmpty();
    }

    @Override
    public final void r() {
        boolean z;
        z8b P1 = ye7.t1(this.G).P1();
        ArrayList arrayList = P1.h;
        if (arrayList.isEmpty()) {
            return;
        }
        if (P1.D(0, fh3.n(((TL_stories.PeerStories) arrayList.get(0)).peer)) != 0) {
            z = true;
        } else {
            z = false;
        }
        ArrayList arrayList2 = new ArrayList();
        for (int i = 0; i < arrayList.size(); i++) {
            long n = fh3.n(((TL_stories.PeerStories) arrayList.get(i)).peer);
            if (!z || P1.D(0, n) != 0) {
                arrayList2.add(Long.valueOf(n));
            }
        }
        this.S.getOrCreateStoryViewer().K(this.c, null, arrayList2, 0, null, null, new i9b(this.L, true), false);
    }

    @Override
    public final void t(defpackage.xa9 r29, int r30) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ml3.t(xa9, int):void");
    }

    @Override
    public final void u(xg3 xg3Var) {
        this.S.c5(xg3Var);
    }

    @Override
    public final xa9 x(ViewGroup viewGroup, int i) {
        int i2;
        wqb wqbVar;
        ?? r2;
        int i3;
        xg3 xg3Var;
        int i4;
        int i5 = 7;
        bl3 bl3Var = this.S;
        long j = this.W;
        Context context = this.c;
        switch (i) {
            case 0:
            case 21:
                int i6 = this.h;
                if (i6 != 2 && i6 != 15) {
                    i2 = 15;
                    wqbVar = null;
                    xg3 xg3Var2 = new xg3(bl3Var, this.c, false, this.G, null);
                    if (O()) {
                        gl3 gl3Var = new gl3(this, (byte) 0);
                        xg3Var2.K1 = true;
                        xg3Var2.L1 = gl3Var;
                    }
                    xg3Var2.setArchivedPullAnimation(this.M);
                    xg3Var2.setPreloader(this.Q);
                    xg3Var2.setDialogCellDelegate(this);
                    xg3Var2.setIsTransitionSupport(this.T);
                    if (i == 21) {
                        xg3Var2.H = new gha(xg3Var2.getContext(), xg3Var2, false, 2131231212, xg3Var2.K4);
                        xg3Var2.G = true;
                    }
                    if (j != 0) {
                        xg3Var2.P0 = true;
                    }
                    r2 = xg3Var2;
                } else {
                    i2 = 15;
                    wqbVar = null;
                    r2 = new rx8(context, null);
                }
                if (this.h == i2) {
                    asb.h(brb.d6, wqbVar, r2);
                    break;
                }
                break;
            case 1:
            case 13:
                r2 = new xl4(context, null);
                r2.setIsSingleCell(true);
                if (i == 13) {
                    i5 = 18;
                }
                r2.setViewType(i5);
                if (i5 == 18) {
                    r2.setIgnoreHeightCheck(true);
                }
                if (i == 13) {
                    r2.setItemsCount((int) ((hm.q.y * 0.5f) / hm.L(64.0f)));
                    break;
                }
                break;
            case 2:
                ?? fh5Var = new fh5(context);
                fh5Var.setText(nd6.M0(2131746055, null));
                TextView textView = new TextView(context);
                ht2.t(textView, 1, 15.0f);
                um8.x(textView, brb.L6, null, null, 2131746054);
                int i7 = 3;
                if (nd6.a0) {
                    i3 = 3;
                } else {
                    i3 = 5;
                }
                textView.setGravity(i3 | 16);
                if (!nd6.a0) {
                    i7 = 5;
                }
                fh5Var.addView(textView, dve.d(-1, -1.0f, i7 | 48, 17.0f, 15.0f, 17.0f, 0.0f));
                textView.setOnClickListener(new jg3(this, (byte) 2));
                xg3Var = fh5Var;
                r2 = xg3Var;
                break;
            case 3:
                r2 = new b6(context, (byte) 11);
                asb.h(brb.a7, null, r2);
                View view = new View(context);
                asb.Z(view, context, 2131231233, brb.b7);
                r2.addView(view, dve.c(-1.0f, -1));
                break;
            case 4:
                r2 = new jg0(context);
                ImageReceiver imageReceiver = new ImageReceiver(r2);
                r2.h = imageReceiver;
                r2.n = new rc0((wqb) null);
                r2.x = hm.L(40.0f);
                r2.G = hm.L(10.0f);
                r2.I = aec.t0;
                brb.S(context);
                imageReceiver.q0(hm.L(26.0f));
                break;
            case 5:
                r2 = new zl3(context);
                break;
            case 6:
                r2 = new xdc(context, 8, 0, false);
                break;
            case 7:
                r2 = new fh5(context);
                if (!bl3Var.O0) {
                    r2.setPadding(0, 0, 0, hm.L(12.0f));
                    break;
                }
                break;
            case 8:
                r2 = new kfa(context, (mk9) null);
                Drawable W0 = brb.W0(context, 2131231233, brb.b7);
                go2 go2Var = new go2(new ColorDrawable(brb.w0(null, brb.a7, false)), W0);
                go2Var.x = true;
                r2.setBackgroundDrawable(go2Var);
                E(r2, W0);
                break;
            case 9:
            case 12:
            default:
                r2 = new tnb(context);
                if (this.h == 15) {
                    asb.h(brb.d6, null, r2);
                    break;
                }
                break;
            case 10:
                r2 = new ll3(this, context);
                break;
            case 11:
                r2 = new il3(this, context);
                Drawable W02 = brb.W0(context, 2131231233, brb.b7);
                go2 go2Var2 = new go2(new ColorDrawable(brb.w0(null, brb.a7, false)), W02);
                go2Var2.x = true;
                r2.setBackgroundDrawable(go2Var2);
                E(r2, W02);
                break;
            case 14:
                r2 = new fh5(this.c, brb.f7, 16, 0, false, null);
                r2.setHeight(32);
                r2.setClickable(false);
                break;
            case 15:
                r2 = new LinearLayout(context);
                r2.b = new ArrayList();
                r2.setOrientation(1);
                asb.h(brb.a7, null, r2);
                break;
            case 16:
                r2 = new hl3(this, context);
                break;
            case 17:
                r2 = new am3(context);
                break;
            case 18:
                r2 = new w72(context, (byte) 7);
                break;
            case 19:
                r2 = new ll3(this, context);
                r2.addView(new ys(this.c, this.G, null, new fl3(this, (byte) 1), null), dve.d(-1, -1.0f, 17, 0.0f, -40.0f, 0.0f, 0.0f));
                break;
            case 20:
                r2 = new h75(context, null);
                break;
            case 22:
                r2 = new fh5(context);
                break;
            case 23:
                xg3 xg3Var3 = new xg3(bl3Var, this.c, false, this.G, null);
                xg3Var = xg3Var3;
                if (j != 0) {
                    xg3Var3.P0 = true;
                    xg3Var3.Q0 = true;
                    xg3Var = xg3Var3;
                }
                r2 = xg3Var;
                break;
        }
        if (i != 5 && i != 19) {
            i4 = -2;
        } else {
            i4 = -1;
        }
        r2.setLayoutParams(new ja9(-1, i4));
        return new xa9(r2);
    }

    @Override
    public final void y(xa9 xa9Var) {
        View view = xa9Var.a;
        if (view instanceof xg3) {
            xg3 xg3Var = (xg3) view;
            xg3Var.c0(this.I, false);
            xg3Var.e0(this.y.contains(Long.valueOf(xg3Var.getDialogId())), false);
        }
    }

    public void K() {
    }

    public void L() {
    }

    public void M(TLRPC.User user) {
    }

    public void o(xg3 xg3Var) {
    }

    public void v(xg3 xg3Var) {
    }
}
