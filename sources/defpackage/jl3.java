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
public class jl3 extends tb9 implements pg3 {
    public boolean E;
    public boolean F;
    public final int G;
    public boolean H;
    public boolean I;
    public long J;
    public boolean K;
    public uk3 L;
    public cj3 M;
    public Drawable P;
    public final gl3 Q;
    public boolean R;
    public final yk3 S;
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
        boolean z = r11.a;
    }

    public jl3(yk3 yk3Var, Context context, int i, int i2, boolean z, ArrayList arrayList, int i3, TLRPC.RequestPeerType requestPeerType) {
        boolean z2;
        this.c = context;
        this.S = yk3Var;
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
        this.W = yk3Var.a3;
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
                cub.x(view, drawable, etb.b7, null, PorterDuff.Mode.MULTIPLY);
            } catch (Exception e) {
                zd4.g(e, true);
                return;
            }
        }
        int i = etb.a7;
        jb3 jb3Var = new jb3((byte) 19);
        jb3 jb3Var2 = new jb3((byte) 20);
        int P = cub.P(i, -1, 0, 0.0f, null);
        jb3Var2.a(P, view);
        wtb w = cub.w(101, view);
        w.c(i, -1, 0, 0.0f, null);
        w.n = jb3Var;
        w.o = jb3Var2;
        w.m = false;
        w.g = P;
    }

    @Override
    public final boolean D(zc9 zc9Var) {
        int i = zc9Var.f;
        if (i != 1 && i != 5 && i != 3 && i != 8 && i != 7 && i != 10 && i != 11 && i != 13 && i != 15 && i != 16 && i != 18 && i != 19 && i != 20) {
            return true;
        }
        return false;
    }

    public final int F() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jl3.F():int");
    }

    public final int G(long j) {
        for (int i = 0; i < this.N.size(); i++) {
            if (((hl3) this.N.get(i)).c != null && ((hl3) this.N.get(i)).c.id == j) {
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
            i = et2.k(2, i, fg7.s1(this.G).s);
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

    public final lf7 I() {
        int i = this.h;
        if (i != 7 && i != 8) {
            return null;
        }
        return fg7.s1(this.G).N[this.h - 7];
    }

    public final Object J(int i) {
        if (i >= 0 && i < this.N.size()) {
            hl3 hl3Var = (hl3) this.N.get(i);
            String str = hl3Var.l;
            TLRPC.TL_contact tL_contact = hl3Var.e;
            if (str != null) {
                return str;
            }
            TLRPC.Chat chat = hl3Var.m;
            if (chat != null) {
                return chat;
            }
            TLRPC.User user = hl3Var.n;
            if (user != null) {
                return user;
            }
            TLRPC.Dialog dialog = hl3Var.c;
            if (dialog != null) {
                return dialog;
            }
            if (tL_contact != null) {
                return fg7.s1(this.G).X1(Long.valueOf(tL_contact.user_id));
            }
            TLRPC.RecentMeUrl recentMeUrl = hl3Var.d;
            if (recentMeUrl != null) {
                return recentMeUrl;
            }
            return null;
        }
        return null;
    }

    public final void N(ub9 ub9Var, boolean z) {
        this.K = z;
        for (int i = 0; i < ub9Var.getChildCount(); i++) {
            if (ub9Var.getChildAt(i) instanceof tg3) {
                ((tg3) ub9Var.getChildAt(i)).f = z;
            }
        }
        for (int i2 = 0; i2 < ub9Var.getCachedChildCount(); i2++) {
            if (ub9Var.Q(i2) instanceof tg3) {
                ((tg3) ub9Var.Q(i2)).f = z;
            }
        }
        for (int i3 = 0; i3 < ub9Var.getHiddenChildCount(); i3++) {
            if (ub9Var.X(i3) instanceof tg3) {
                ((tg3) ub9Var.X(i3)).f = z;
            }
        }
        for (int i4 = 0; i4 < ub9Var.getAttachedScrapChildCount(); i4++) {
            if (ub9Var.P(i4) instanceof tg3) {
                ((tg3) ub9Var.P(i4)).f = z;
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
                    Collections.sort(this.d, new qv2(fg7.s1(i), currentTime, (byte) 1));
                    if (z) {
                        f();
                    }
                } catch (Exception e) {
                    zd4.g(e, true);
                }
            }
        }
    }

    public final void Q() {
        boolean z;
        if (this.r == 0 && this.h == 0 && !this.x && !fg7.s1(this.G).s.isEmpty()) {
            z = true;
        } else {
            z = false;
        }
        this.E = z;
    }

    public final void R() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jl3.R():void");
    }

    public final void S(yi3 yi3Var) {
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
        h62 h62Var = new h62(this, arrayList2, (byte) 1);
        arrayList3.size();
        do2 a = l28.a(h62Var, true);
        this.a0 = false;
        if (yi3Var != null) {
            yi3Var.run();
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
        return ((hl3) this.N.get(i)).k;
    }

    @Override
    public final int d(int i) {
        return ((hl3) this.N.get(i)).a;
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
    public final void k(tg3 tg3Var) {
        int i = this.G;
        fg7.s1(i);
        if (fg7.s1(i).O1().J(tg3Var.getDialogId())) {
            yk3 yk3Var = this.S;
            yk3Var.getOrCreateStoryViewer().getClass();
            yk3Var.getOrCreateStoryViewer().H(yk3Var.getParentActivity(), tg3Var.getDialogId(), mbb.a((ub9) tg3Var.getParent()));
        }
    }

    @Override
    public final boolean m() {
        return this.y.isEmpty();
    }

    @Override
    public final void r() {
        boolean z;
        ebb O1 = fg7.s1(this.G).O1();
        ArrayList arrayList = O1.h;
        if (arrayList.isEmpty()) {
            return;
        }
        if (O1.D(0, bh3.n(((TL_stories.PeerStories) arrayList.get(0)).peer)) != 0) {
            z = true;
        } else {
            z = false;
        }
        ArrayList arrayList2 = new ArrayList();
        for (int i = 0; i < arrayList.size(); i++) {
            long n = bh3.n(((TL_stories.PeerStories) arrayList.get(i)).peer);
            if (!z || O1.D(0, n) != 0) {
                arrayList2.add(Long.valueOf(n));
            }
        }
        this.S.getOrCreateStoryViewer().K(this.c, null, arrayList2, 0, null, null, new mbb(this.L, true), false);
    }

    @Override
    public final void t(defpackage.zc9 r29, int r30) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jl3.t(zc9, int):void");
    }

    @Override
    public final void u(tg3 tg3Var) {
        this.S.c5(tg3Var);
    }

    @Override
    public final zc9 x(ViewGroup viewGroup, int i) {
        atb atbVar;
        View view;
        ?? rm4Var;
        int i2;
        tg3 tg3Var;
        int i3;
        int i4 = 7;
        yk3 yk3Var = this.S;
        long j = this.W;
        Context context = this.c;
        switch (i) {
            case 0:
            case 21:
                int i5 = this.h;
                if (i5 != 2 && i5 != 15) {
                    atbVar = null;
                    ?? tg3Var2 = new tg3(yk3Var, this.c, false, this.G, null);
                    if (O()) {
                        dl3 dl3Var = new dl3(this, (byte) 0);
                        tg3Var2.K1 = true;
                        tg3Var2.L1 = dl3Var;
                    }
                    tg3Var2.setArchivedPullAnimation(this.M);
                    tg3Var2.setPreloader(this.Q);
                    tg3Var2.setDialogCellDelegate(this);
                    tg3Var2.setIsTransitionSupport(this.T);
                    if (i == 21) {
                        tg3Var2.H = new lja(tg3Var2.getContext(), tg3Var2, false, 2131231214, tg3Var2.K4);
                        tg3Var2.G = true;
                    }
                    if (j != 0) {
                        tg3Var2.P0 = true;
                    }
                    view = tg3Var2;
                } else {
                    atbVar = null;
                    view = new uz8(context, null);
                }
                tg3Var = view;
                if (this.h == 15) {
                    cub.h(etb.d6, atbVar, view);
                    tg3Var = view;
                    break;
                }
                break;
            case 1:
            case 13:
                rm4Var = new rm4(context, null);
                rm4Var.setIsSingleCell(true);
                if (i == 13) {
                    i4 = 18;
                }
                rm4Var.setViewType(i4);
                if (i4 == 18) {
                    rm4Var.setIgnoreHeightCheck(true);
                }
                if (i == 13) {
                    rm4Var.setItemsCount((int) ((gl.q.y * 0.5f) / gl.M(64.0f)));
                }
                tg3Var = rm4Var;
                break;
            case 2:
                ?? li5Var = new li5(context);
                li5Var.setText(ue6.M0(2131746074, null));
                TextView textView = new TextView(context);
                et2.s(textView, 1, 15.0f);
                zo8.x(textView, etb.L6, null, null, 2131746073);
                int i6 = 3;
                if (ue6.a0) {
                    i2 = 3;
                } else {
                    i2 = 5;
                }
                textView.setGravity(i2 | 16);
                if (!ue6.a0) {
                    i6 = 5;
                }
                li5Var.addView(textView, vxe.d(-1, -1.0f, i6 | 48, 17.0f, 15.0f, 17.0f, 0.0f));
                textView.setOnClickListener(new ri3(this, (byte) 1));
                tg3Var = li5Var;
                break;
            case 3:
                ViewGroup b6Var = new b6(context, (byte) 11);
                cub.h(etb.a7, null, b6Var);
                View view2 = new View(context);
                cub.Z(view2, context, 2131231235, etb.b7);
                b6Var.addView(view2, vxe.c(-1.0f, -1));
                tg3Var = b6Var;
                break;
            case 4:
                ?? tf0Var = new tf0(context);
                ImageReceiver imageReceiver = new ImageReceiver(tf0Var);
                tf0Var.h = imageReceiver;
                tf0Var.n = new bc0((atb) null);
                tf0Var.x = gl.M(40.0f);
                tf0Var.G = gl.M(10.0f);
                tf0Var.I = dgc.t0;
                etb.S(context);
                imageReceiver.q0(gl.M(26.0f));
                tg3Var = tf0Var;
                break;
            case 5:
                tg3Var = new wl3(context);
                break;
            case 6:
                tg3Var = new agc(context, 8, 0, false);
                break;
            case 7:
                View li5Var2 = new li5(context);
                tg3Var = li5Var2;
                if (!yk3Var.O0) {
                    li5Var2.setPadding(0, 0, 0, gl.M(12.0f));
                    tg3Var = li5Var2;
                    break;
                }
                break;
            case 8:
                View phaVar = new pha(context, (nm9) null);
                Drawable W0 = etb.W0(context, 2131231235, etb.b7);
                co2 co2Var = new co2(new ColorDrawable(etb.w0(null, etb.a7, false)), W0);
                co2Var.x = true;
                phaVar.setBackgroundDrawable(co2Var);
                E(phaVar, W0);
                tg3Var = phaVar;
                break;
            case 9:
            case 12:
            default:
                View xpbVar = new xpb(context);
                tg3Var = xpbVar;
                if (this.h == 15) {
                    cub.h(etb.d6, null, xpbVar);
                    tg3Var = xpbVar;
                    break;
                }
                break;
            case 10:
                tg3Var = new il3(this, context);
                break;
            case 11:
                View fl3Var = new fl3(this, context);
                Drawable W02 = etb.W0(context, 2131231235, etb.b7);
                co2 co2Var2 = new co2(new ColorDrawable(etb.w0(null, etb.a7, false)), W02);
                co2Var2.x = true;
                fl3Var.setBackgroundDrawable(co2Var2);
                E(fl3Var, W02);
                tg3Var = fl3Var;
                break;
            case 14:
                li5 li5Var3 = new li5(this.c, etb.f7, 16, 0, false, null);
                li5Var3.setHeight(32);
                li5Var3.setClickable(false);
                tg3Var = li5Var3;
                break;
            case 15:
                ?? linearLayout = new LinearLayout(context);
                linearLayout.b = new ArrayList();
                linearLayout.setOrientation(1);
                cub.h(etb.a7, null, linearLayout);
                tg3Var = linearLayout;
                break;
            case 16:
                tg3Var = new el3(this, context);
                break;
            case 17:
                tg3Var = new xl3(context);
                break;
            case 18:
                rm4Var = new u72(context, (byte) 7);
                tg3Var = rm4Var;
                break;
            case 19:
                ViewGroup il3Var = new il3(this, context);
                il3Var.addView(new xr(this.c, this.G, null, new cl3(this, (byte) 1), null), vxe.d(-1, -1.0f, 17, 0.0f, -40.0f, 0.0f, 0.0f));
                tg3Var = il3Var;
                break;
            case 20:
                tg3Var = new m85(context, null);
                break;
            case 22:
                tg3Var = new li5(context);
                break;
            case 23:
                tg3 tg3Var3 = new tg3(yk3Var, this.c, false, this.G, null);
                if (j != 0) {
                    tg3Var3.P0 = true;
                    tg3Var3.Q0 = true;
                }
                tg3Var = tg3Var3;
                break;
        }
        if (i != 5 && i != 19) {
            i3 = -2;
        } else {
            i3 = -1;
        }
        tg3Var.setLayoutParams(new lc9(-1, i3));
        return new zc9(tg3Var);
    }

    @Override
    public final void y(zc9 zc9Var) {
        View view = zc9Var.a;
        if (view instanceof tg3) {
            tg3 tg3Var = (tg3) view;
            tg3Var.a0(this.I, false);
            tg3Var.d0(this.y.contains(Long.valueOf(tg3Var.getDialogId())), false);
        }
    }

    public void K() {
    }

    public void L() {
    }

    public void M(TLRPC.User user) {
    }

    public void o(tg3 tg3Var) {
    }

    public void w(tg3 tg3Var) {
    }
}
