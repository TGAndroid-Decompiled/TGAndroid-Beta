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
public class mp3 extends an9 implements uk3 {
    public boolean H;
    public boolean I;
    public final int J;
    public boolean K;
    public boolean L;
    public long M;
    public boolean N;
    public xo3 O;
    public fn3 P;
    public Drawable S;
    public final jp3 T;
    public boolean U;
    public final bp3 V;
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
        boolean z = g31.a;
    }

    public mp3(bp3 bp3Var, Context context, int i, int i2, boolean z, ArrayList arrayList, int i3, TLRPC.RequestPeerType requestPeerType) {
        boolean z2;
        this.c = context;
        this.V = bp3Var;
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
        this.Z = bp3Var.d3;
        if (i2 == 0) {
            ?? obj = new Object();
            obj.a = new HashSet();
            obj.b = new HashSet();
            obj.c = new HashSet();
            obj.d = new ArrayList();
            obj.e = new vc(obj, (byte) 29);
            this.T = obj;
        }
        this.X = requestPeerType;
    }

    public static void E(View view, Drawable drawable) {
        if (drawable != null) {
            try {
                m7c.x(view, drawable, j6c.V6, null, PorterDuff.Mode.MULTIPLY);
            } catch (Exception e) {
                pj4.g(e, true);
                return;
            }
        }
        int i = j6c.U6;
        ie3 ie3Var = new ie3((byte) 24);
        ie3 ie3Var2 = new ie3((byte) 25);
        int P = m7c.P(i, -1, 0, 0.0f, null);
        ie3Var2.d(P, view);
        g7c w = m7c.w(101, view);
        w.c(i, -1, 0, 0.0f, null);
        w.n = ie3Var;
        w.o = ie3Var2;
        w.m = false;
        w.g = P;
    }

    @Override
    public final boolean D(co9 co9Var) {
        int i = co9Var.f;
        if (i != 1 && i != 5 && i != 3 && i != 8 && i != 7 && i != 10 && i != 11 && i != 13 && i != 15 && i != 16 && i != 18 && i != 19 && i != 20) {
            return true;
        }
        return false;
    }

    public final int F() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mp3.F():int");
    }

    public final int G(long j) {
        for (int i = 0; i < this.Q.size(); i++) {
            if (((kp3) this.Q.get(i)).c != null && ((kp3) this.Q.get(i)).c.id == j) {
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
            i = xv2.l(2, i, ep7.s1(this.J).s);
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

    public final ko7 I() {
        int i = this.h;
        if (i != 7 && i != 8) {
            return null;
        }
        return ep7.s1(this.J).Q[this.h - 7];
    }

    public final Object J(int i) {
        if (i >= 0 && i < this.Q.size()) {
            kp3 kp3Var = (kp3) this.Q.get(i);
            String str = kp3Var.l;
            TLRPC.TL_contact tL_contact = kp3Var.e;
            if (str != null) {
                return str;
            }
            TLRPC.Chat chat = kp3Var.m;
            if (chat != null) {
                return chat;
            }
            TLRPC.User user = kp3Var.n;
            if (user != null) {
                return user;
            }
            TLRPC.Dialog dialog = kp3Var.c;
            if (dialog != null) {
                return dialog;
            }
            if (tL_contact != null) {
                return ep7.s1(this.J).X1(Long.valueOf(tL_contact.user_id));
            }
            TLRPC.RecentMeUrl recentMeUrl = kp3Var.d;
            if (recentMeUrl != null) {
                return recentMeUrl;
            }
            return null;
        }
        return null;
    }

    public final void N(bn9 bn9Var, boolean z) {
        this.N = z;
        for (int i = 0; i < bn9Var.getChildCount(); i++) {
            if (bn9Var.getChildAt(i) instanceof yk3) {
                ((yk3) bn9Var.getChildAt(i)).e = z;
            }
        }
        for (int i2 = 0; i2 < bn9Var.getCachedChildCount(); i2++) {
            if (bn9Var.S(i2) instanceof yk3) {
                ((yk3) bn9Var.S(i2)).e = z;
            }
        }
        for (int i3 = 0; i3 < bn9Var.getHiddenChildCount(); i3++) {
            if (bn9Var.Z(i3) instanceof yk3) {
                ((yk3) bn9Var.Z(i3)).e = z;
            }
        }
        for (int i4 = 0; i4 < bn9Var.getAttachedScrapChildCount(); i4++) {
            if (bn9Var.R(i4) instanceof yk3) {
                ((yk3) bn9Var.R(i4)).e = z;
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
                    Collections.sort(this.d, new iy2(ep7.s1(i), currentTime, (byte) 1));
                    if (z) {
                        f();
                    }
                } catch (Exception e) {
                    pj4.g(e, true);
                }
            }
        }
    }

    public final void Q() {
        boolean z;
        if (this.r == 0 && this.h == 0 && !this.x && !ep7.s1(this.J).s.isEmpty()) {
            z = true;
        } else {
            z = false;
        }
        this.H = z;
    }

    public final void R() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mp3.R():void");
    }

    public final void S(bn3 bn3Var) {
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
        c82 c82Var = new c82(this, arrayList2, (byte) 1);
        arrayList3.size();
        qq2 a = h18.a(c82Var, true);
        this.d0 = false;
        if (bn3Var != null) {
            bn3Var.run();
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
        return ((kp3) this.Q.get(i)).k;
    }

    @Override
    public final int d(int i) {
        return ((kp3) this.Q.get(i)).a;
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
    public final void k(yk3 yk3Var) {
        int i = this.J;
        ep7.s1(i);
        if (ep7.s1(i).O1().J(yk3Var.getDialogId())) {
            bp3 bp3Var = this.V;
            bp3Var.getOrCreateStoryViewer().getClass();
            bp3Var.getOrCreateStoryViewer().H(bp3Var.getParentActivity(), yk3Var.getDialogId(), dob.a((bn9) yk3Var.getParent()));
        }
    }

    @Override
    public final boolean l() {
        return this.y.isEmpty();
    }

    @Override
    public final void r() {
        boolean z;
        vnb O1 = ep7.s1(this.J).O1();
        ArrayList arrayList = O1.h;
        if (arrayList.isEmpty()) {
            return;
        }
        if (O1.D(0, gl3.n(((TL_stories.PeerStories) arrayList.get(0)).peer)) != 0) {
            z = true;
        } else {
            z = false;
        }
        ArrayList arrayList2 = new ArrayList();
        for (int i = 0; i < arrayList.size(); i++) {
            long n = gl3.n(((TL_stories.PeerStories) arrayList.get(i)).peer);
            if (!z || O1.D(0, n) != 0) {
                arrayList2.add(Long.valueOf(n));
            }
        }
        this.V.getOrCreateStoryViewer().K(this.c, null, arrayList2, 0, null, null, new dob(this.O, true), false);
    }

    @Override
    public final void t(defpackage.co9 r29, int r30) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mp3.t(co9, int):void");
    }

    @Override
    public final void u(yk3 yk3Var) {
        this.V.k5(yk3Var);
    }

    @Override
    public final co9 x(ViewGroup viewGroup, int i) {
        int i2;
        f6c f6cVar;
        ?? r2;
        int i3;
        yk3 yk3Var;
        int i4;
        int i5 = 7;
        bp3 bp3Var = this.V;
        long j = this.Z;
        Context context = this.c;
        switch (i) {
            case 0:
            case 21:
                int i6 = this.h;
                if (i6 != 2 && i6 != 15) {
                    i2 = 15;
                    f6cVar = null;
                    yk3 yk3Var2 = new yk3(bp3Var, this.c, false, this.J, null);
                    if (O()) {
                        gp3 gp3Var = new gp3(this, (byte) 0);
                        yk3Var2.M1 = true;
                        yk3Var2.N1 = gp3Var;
                    }
                    yk3Var2.setArchivedPullAnimation(this.P);
                    yk3Var2.setPreloader(this.T);
                    yk3Var2.setDialogCellDelegate(this);
                    yk3Var2.setIsTransitionSupport(this.W);
                    if (i == 21) {
                        yk3Var2.J = new wva(yk3Var2.getContext(), yk3Var2, false, 2131231216, yk3Var2.M4);
                        yk3Var2.I = true;
                    }
                    if (j != 0) {
                        yk3Var2.R0 = true;
                    }
                    r2 = yk3Var2;
                } else {
                    i2 = 15;
                    f6cVar = null;
                    r2 = new cb9(context, null);
                }
                if (this.h == i2) {
                    m7c.h(j6c.X5, f6cVar, r2);
                    break;
                }
                break;
            case 1:
            case 13:
                r2 = new js4(context, null);
                r2.setIsSingleCell(true);
                if (i == 13) {
                    i5 = 18;
                }
                r2.setViewType(i5);
                if (i5 == 18) {
                    r2.setIgnoreHeightCheck(true);
                }
                if (i == 13) {
                    r2.setItemsCount((int) ((cm.q.y * 0.5f) / cm.M(64.0f)));
                    break;
                }
                break;
            case 2:
                ?? qq5Var = new qq5(context);
                qq5Var.setText(on6.M0(2131745966, null));
                TextView textView = new TextView(context);
                xv2.t(textView, 1, 15.0f);
                wz8.y(textView, j6c.F6, null, null, 2131745965);
                int i7 = 3;
                if (on6.a0) {
                    i3 = 3;
                } else {
                    i3 = 5;
                }
                textView.setGravity(i3 | 16);
                if (!on6.a0) {
                    i7 = 5;
                }
                qq5Var.addView(textView, zdf.d(-1, -1.0f, i7 | 48, 17.0f, 15.0f, 17.0f, 0.0f));
                textView.setOnClickListener(new kk3(this, (byte) 2));
                yk3Var = qq5Var;
                r2 = yk3Var;
                break;
            case 3:
                r2 = new b6(context, (byte) 11);
                m7c.h(j6c.U6, null, r2);
                View view = new View(context);
                m7c.Z(view, context, 2131231237, j6c.V6);
                r2.addView(view, zdf.c(-1.0f, -1));
                break;
            case 4:
                r2 = new ch0(context);
                ImageReceiver imageReceiver = new ImageReceiver(r2);
                r2.f = imageReceiver;
                r2.h = new ld0((f6c) null);
                r2.w = cm.M(40.0f);
                r2.I = cm.M(10.0f);
                r2.K = ztc.w0;
                j6c.P(context);
                imageReceiver.p0(cm.M(26.0f));
                break;
            case 5:
                r2 = new zp3(context);
                break;
            case 6:
                r2 = new wtc(context, 8, 0, false);
                break;
            case 7:
                r2 = new qq5(context);
                if (!bp3Var.R0) {
                    r2.setPadding(0, 0, 0, cm.M(12.0f));
                    break;
                }
                break;
            case 8:
                r2 = new aua(context, (le9) null);
                Drawable W0 = j6c.W0(context, 2131231237, j6c.V6);
                pq2 pq2Var = new pq2(new ColorDrawable(j6c.v0(null, j6c.U6, false)), W0);
                pq2Var.x = true;
                r2.setBackgroundDrawable(pq2Var);
                E(r2, W0);
                break;
            case 9:
            case 12:
            default:
                r2 = new b3c(context);
                if (this.h == 15) {
                    m7c.h(j6c.X5, null, r2);
                    break;
                }
                break;
            case 10:
                r2 = new lp3(this, context);
                break;
            case 11:
                r2 = new ip3(this, context);
                Drawable W02 = j6c.W0(context, 2131231237, j6c.V6);
                pq2 pq2Var2 = new pq2(new ColorDrawable(j6c.v0(null, j6c.U6, false)), W02);
                pq2Var2.x = true;
                r2.setBackgroundDrawable(pq2Var2);
                E(r2, W02);
                break;
            case 14:
                r2 = new qq5(this.c, j6c.Z6, 16, 0, false, null);
                r2.setHeight(32);
                r2.setClickable(false);
                break;
            case 15:
                r2 = new LinearLayout(context);
                r2.b = new ArrayList();
                r2.setOrientation(1);
                m7c.h(j6c.U6, null, r2);
                break;
            case 16:
                r2 = new hp3(this, context);
                break;
            case 17:
                r2 = new aq3(context);
                break;
            case 18:
                r2 = new q92(context, (byte) 7);
                break;
            case 19:
                r2 = new lp3(this, context);
                r2.addView(new ys(this.c, this.J, null, new fp3(this, (byte) 1), null), zdf.d(-1, -1.0f, 17, 0.0f, -40.0f, 0.0f, 0.0f));
                break;
            case 20:
                r2 = new og5(context, null);
                break;
            case 22:
                r2 = new qq5(context);
                break;
            case 23:
                yk3 yk3Var3 = new yk3(bp3Var, this.c, false, this.J, null);
                yk3Var = yk3Var3;
                if (j != 0) {
                    yk3Var3.R0 = true;
                    yk3Var3.S0 = true;
                    yk3Var = yk3Var3;
                }
                r2 = yk3Var;
                break;
        }
        if (i != 5 && i != 19) {
            i4 = -2;
        } else {
            i4 = -1;
        }
        r2.setLayoutParams(new on9(-1, i4));
        return new co9(r2);
    }

    @Override
    public final void y(co9 co9Var) {
        View view = co9Var.a;
        if (view instanceof yk3) {
            yk3 yk3Var = (yk3) view;
            yk3Var.Z(this.L, false);
            yk3Var.b0(this.y.contains(Long.valueOf(yk3Var.getDialogId())), false);
        }
    }

    public void K() {
    }

    public void L() {
    }

    public void M(TLRPC.User user) {
    }

    public void o(yk3 yk3Var) {
    }

    public void v(yk3 yk3Var) {
    }
}
