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
public class im3 extends be9 implements oh3 {
    public boolean E;
    public boolean F;
    public final int G;
    public boolean H;
    public boolean I;
    public long J;
    public boolean K;
    public tl3 L;
    public bk3 M;
    public Drawable P;
    public final fm3 Q;
    public boolean R;
    public final xl3 S;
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
        boolean z = j21.a;
    }

    public im3(xl3 xl3Var, Context context, int i, int i2, boolean z, ArrayList arrayList, int i3, TLRPC.RequestPeerType requestPeerType) {
        boolean z2;
        this.c = context;
        this.S = xl3Var;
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
        this.W = xl3Var.a3;
        if (i2 == 0) {
            ?? obj = new Object();
            obj.a = new HashSet();
            obj.b = new HashSet();
            obj.c = new HashSet();
            obj.d = new ArrayList();
            obj.e = new uc(obj, (byte) 29);
            this.Q = obj;
        }
        this.U = requestPeerType;
    }

    public static void E(View view, Drawable drawable) {
        if (drawable != null) {
            try {
                qwb.x(view, drawable, svb.b7, null, PorterDuff.Mode.MULTIPLY);
            } catch (Exception e) {
                if4.g(e, true);
                return;
            }
        }
        int i = svb.a7;
        hc3 hc3Var = new hc3((byte) 19);
        hc3 hc3Var2 = new hc3((byte) 20);
        int P = qwb.P(i, -1, 0, 0.0f, null);
        hc3Var2.e(P, view);
        kwb w = qwb.w(101, view);
        w.c(i, -1, 0, 0.0f, null);
        w.n = hc3Var;
        w.o = hc3Var2;
        w.m = false;
        w.g = P;
    }

    @Override
    public final boolean D(ef9 ef9Var) {
        int i = ef9Var.f;
        if (i != 1 && i != 5 && i != 3 && i != 8 && i != 7 && i != 10 && i != 11 && i != 13 && i != 15 && i != 16 && i != 18 && i != 19 && i != 20) {
            return true;
        }
        return false;
    }

    public final int F() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.im3.F():int");
    }

    public final int G(long j) {
        for (int i = 0; i < this.N.size(); i++) {
            if (((gm3) this.N.get(i)).c != null && ((gm3) this.N.get(i)).c.id == j) {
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
            i = gu2.j(2, i, qh7.s1(this.G).s);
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

    public final wg7 I() {
        int i = this.h;
        if (i != 7 && i != 8) {
            return null;
        }
        return qh7.s1(this.G).N[this.h - 7];
    }

    public final Object J(int i) {
        if (i >= 0 && i < this.N.size()) {
            gm3 gm3Var = (gm3) this.N.get(i);
            String str = gm3Var.l;
            TLRPC.TL_contact tL_contact = gm3Var.e;
            if (str != null) {
                return str;
            }
            TLRPC.Chat chat = gm3Var.m;
            if (chat != null) {
                return chat;
            }
            TLRPC.User user = gm3Var.n;
            if (user != null) {
                return user;
            }
            TLRPC.Dialog dialog = gm3Var.c;
            if (dialog != null) {
                return dialog;
            }
            if (tL_contact != null) {
                return qh7.s1(this.G).X1(Long.valueOf(tL_contact.user_id));
            }
            TLRPC.RecentMeUrl recentMeUrl = gm3Var.d;
            if (recentMeUrl != null) {
                return recentMeUrl;
            }
            return null;
        }
        return null;
    }

    public final void N(ce9 ce9Var, boolean z) {
        this.K = z;
        for (int i = 0; i < ce9Var.getChildCount(); i++) {
            if (ce9Var.getChildAt(i) instanceof sh3) {
                ((sh3) ce9Var.getChildAt(i)).e = z;
            }
        }
        for (int i2 = 0; i2 < ce9Var.getCachedChildCount(); i2++) {
            if (ce9Var.Q(i2) instanceof sh3) {
                ((sh3) ce9Var.Q(i2)).e = z;
            }
        }
        for (int i3 = 0; i3 < ce9Var.getHiddenChildCount(); i3++) {
            if (ce9Var.X(i3) instanceof sh3) {
                ((sh3) ce9Var.X(i3)).e = z;
            }
        }
        for (int i4 = 0; i4 < ce9Var.getAttachedScrapChildCount(); i4++) {
            if (ce9Var.P(i4) instanceof sh3) {
                ((sh3) ce9Var.P(i4)).e = z;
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
                    Collections.sort(this.d, new ow2(qh7.s1(i), currentTime, (byte) 1));
                    if (z) {
                        f();
                    }
                } catch (Exception e) {
                    if4.g(e, true);
                }
            }
        }
    }

    public final void Q() {
        boolean z;
        if (this.r == 0 && this.h == 0 && !this.x && !qh7.s1(this.G).s.isEmpty()) {
            z = true;
        } else {
            z = false;
        }
        this.E = z;
    }

    public final void R() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.im3.R():void");
    }

    public final void S(xj3 xj3Var) {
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
        z62 z62Var = new z62(this, arrayList2, (byte) 1);
        arrayList3.size();
        vo2 a = p48.a(z62Var, true);
        this.a0 = false;
        if (xj3Var != null) {
            xj3Var.run();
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
        return ((gm3) this.N.get(i)).k;
    }

    @Override
    public final int d(int i) {
        return ((gm3) this.N.get(i)).a;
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
    public final void k(sh3 sh3Var) {
        int i = this.G;
        qh7.s1(i);
        if (qh7.s1(i).O1().J(sh3Var.getDialogId())) {
            xl3 xl3Var = this.S;
            xl3Var.getOrCreateStoryViewer().getClass();
            xl3Var.getOrCreateStoryViewer().H(xl3Var.getParentActivity(), sh3Var.getDialogId(), deb.a((ce9) sh3Var.getParent()));
        }
    }

    @Override
    public final boolean l() {
        return this.y.isEmpty();
    }

    @Override
    public final void s() {
        boolean z;
        vdb O1 = qh7.s1(this.G).O1();
        ArrayList arrayList = O1.h;
        if (arrayList.isEmpty()) {
            return;
        }
        if (O1.D(0, ai3.n(((TL_stories.PeerStories) arrayList.get(0)).peer)) != 0) {
            z = true;
        } else {
            z = false;
        }
        ArrayList arrayList2 = new ArrayList();
        for (int i = 0; i < arrayList.size(); i++) {
            long n = ai3.n(((TL_stories.PeerStories) arrayList.get(i)).peer);
            if (!z || O1.D(0, n) != 0) {
                arrayList2.add(Long.valueOf(n));
            }
        }
        this.S.getOrCreateStoryViewer().K(this.c, null, arrayList2, 0, null, null, new deb(this.L, true), false);
    }

    @Override
    public final void t(defpackage.ef9 r29, int r30) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.im3.t(ef9, int):void");
    }

    @Override
    public final void v(sh3 sh3Var) {
        this.S.c5(sh3Var);
    }

    @Override
    public final ef9 x(ViewGroup viewGroup, int i) {
        nvb nvbVar;
        View view;
        ?? wn4Var;
        int i2;
        sh3 sh3Var;
        int i3;
        int i4 = 7;
        xl3 xl3Var = this.S;
        long j = this.W;
        Context context = this.c;
        switch (i) {
            case 0:
            case 21:
                int i5 = this.h;
                if (i5 != 2 && i5 != 15) {
                    nvbVar = null;
                    ?? sh3Var2 = new sh3(xl3Var, this.c, false, this.G, null);
                    if (O()) {
                        cm3 cm3Var = new cm3(this, (byte) 0);
                        sh3Var2.J1 = true;
                        sh3Var2.K1 = cm3Var;
                    }
                    sh3Var2.setArchivedPullAnimation(this.M);
                    sh3Var2.setPreloader(this.Q);
                    sh3Var2.setDialogCellDelegate(this);
                    sh3Var2.setIsTransitionSupport(this.T);
                    if (i == 21) {
                        sh3Var2.G = new sla(sh3Var2.getContext(), sh3Var2, false, 2131231214, sh3Var2.J4);
                        sh3Var2.F = true;
                    }
                    if (j != 0) {
                        sh3Var2.O0 = true;
                    }
                    view = sh3Var2;
                } else {
                    nvbVar = null;
                    view = new c29(context, null);
                }
                sh3Var = view;
                if (this.h == 15) {
                    qwb.h(svb.d6, nvbVar, view);
                    sh3Var = view;
                    break;
                }
                break;
            case 1:
            case 13:
                wn4Var = new wn4(context, null);
                wn4Var.setIsSingleCell(true);
                if (i == 13) {
                    i4 = 18;
                }
                wn4Var.setViewType(i4);
                if (i4 == 18) {
                    wn4Var.setIgnoreHeightCheck(true);
                }
                if (i == 13) {
                    wn4Var.setItemsCount((int) ((ul.q.y * 0.5f) / ul.M(64.0f)));
                }
                sh3Var = wn4Var;
                break;
            case 2:
                ?? vj5Var = new vj5(context);
                vj5Var.setText(fg6.M0(2131746035, null));
                TextView textView = new TextView(context);
                gu2.s(textView, 1, 15.0f);
                er8.x(textView, svb.L6, null, null, 2131746034);
                int i6 = 3;
                if (fg6.a0) {
                    i2 = 3;
                } else {
                    i2 = 5;
                }
                textView.setGravity(i2 | 16);
                if (!fg6.a0) {
                    i6 = 5;
                }
                vj5Var.addView(textView, n0f.d(-1, -1.0f, i6 | 48, 17.0f, 15.0f, 17.0f, 0.0f));
                textView.setOnClickListener(new qj3(this, (byte) 1));
                sh3Var = vj5Var;
                break;
            case 3:
                ViewGroup b6Var = new b6(context, (byte) 11);
                qwb.h(svb.a7, null, b6Var);
                View view2 = new View(context);
                qwb.Z(view2, context, 2131231235, svb.b7);
                b6Var.addView(view2, n0f.c(-1.0f, -1));
                sh3Var = b6Var;
                break;
            case 4:
                ?? mg0Var = new mg0(context);
                ImageReceiver imageReceiver = new ImageReceiver(mg0Var);
                mg0Var.f = imageReceiver;
                mg0Var.h = new uc0((nvb) null);
                mg0Var.w = ul.M(40.0f);
                mg0Var.F = ul.M(10.0f);
                mg0Var.H = uic.t0;
                svb.S(context);
                imageReceiver.q0(ul.M(26.0f));
                sh3Var = mg0Var;
                break;
            case 5:
                sh3Var = new vm3(context);
                break;
            case 6:
                sh3Var = new ric(context, 8, 0, false);
                break;
            case 7:
                View vj5Var2 = new vj5(context);
                sh3Var = vj5Var2;
                if (!xl3Var.O0) {
                    vj5Var2.setPadding(0, 0, 0, ul.M(12.0f));
                    sh3Var = vj5Var2;
                    break;
                }
                break;
            case 8:
                View xjaVar = new xja(context, (to9) null);
                Drawable X0 = svb.X0(context, 2131231235, svb.b7);
                uo2 uo2Var = new uo2(new ColorDrawable(svb.x0(null, svb.a7, false)), X0);
                uo2Var.x = true;
                xjaVar.setBackgroundDrawable(uo2Var);
                E(xjaVar, X0);
                sh3Var = xjaVar;
                break;
            case 9:
            case 12:
            default:
                View ksbVar = new ksb(context);
                sh3Var = ksbVar;
                if (this.h == 15) {
                    qwb.h(svb.d6, null, ksbVar);
                    sh3Var = ksbVar;
                    break;
                }
                break;
            case 10:
                sh3Var = new hm3(this, context);
                break;
            case 11:
                View em3Var = new em3(this, context);
                Drawable X02 = svb.X0(context, 2131231235, svb.b7);
                uo2 uo2Var2 = new uo2(new ColorDrawable(svb.x0(null, svb.a7, false)), X02);
                uo2Var2.x = true;
                em3Var.setBackgroundDrawable(uo2Var2);
                E(em3Var, X02);
                sh3Var = em3Var;
                break;
            case 14:
                vj5 vj5Var3 = new vj5(this.c, svb.f7, 16, 0, false, null);
                vj5Var3.setHeight(32);
                vj5Var3.setClickable(false);
                sh3Var = vj5Var3;
                break;
            case 15:
                ?? linearLayout = new LinearLayout(context);
                linearLayout.b = new ArrayList();
                linearLayout.setOrientation(1);
                qwb.h(svb.a7, null, linearLayout);
                sh3Var = linearLayout;
                break;
            case 16:
                sh3Var = new dm3(this, context);
                break;
            case 17:
                sh3Var = new wm3(context);
                break;
            case 18:
                wn4Var = new m82(context, (byte) 7);
                sh3Var = wn4Var;
                break;
            case 19:
                ViewGroup hm3Var = new hm3(this, context);
                hm3Var.addView(new qs(this.c, this.G, null, new bm3(this, (byte) 1), null), n0f.d(-1, -1.0f, 17, 0.0f, -40.0f, 0.0f, 0.0f));
                sh3Var = hm3Var;
                break;
            case 20:
                sh3Var = new w95(context, null);
                break;
            case 22:
                sh3Var = new vj5(context);
                break;
            case 23:
                sh3 sh3Var3 = new sh3(xl3Var, this.c, false, this.G, null);
                if (j != 0) {
                    sh3Var3.O0 = true;
                    sh3Var3.P0 = true;
                }
                sh3Var = sh3Var3;
                break;
        }
        if (i != 5 && i != 19) {
            i3 = -2;
        } else {
            i3 = -1;
        }
        sh3Var.setLayoutParams(new qe9(-1, i3));
        return new ef9(sh3Var);
    }

    @Override
    public final void y(ef9 ef9Var) {
        View view = ef9Var.a;
        if (view instanceof sh3) {
            sh3 sh3Var = (sh3) view;
            sh3Var.b0(this.I, false);
            sh3Var.d0(this.y.contains(Long.valueOf(sh3Var.getDialogId())), false);
        }
    }

    public void K() {
    }

    public void L() {
    }

    public void M(TLRPC.User user) {
    }

    public void o(sh3 sh3Var) {
    }

    public void w(sh3 sh3Var) {
    }
}
