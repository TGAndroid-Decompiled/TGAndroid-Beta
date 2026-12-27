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
public class kq3 extends no9 implements rl3 {
    public boolean H;
    public boolean I;
    public final int J;
    public boolean K;
    public boolean L;
    public long M;
    public boolean N;
    public vp3 O;
    public do3 P;
    public Drawable S;
    public final hq3 T;
    public boolean U;
    public final zp3 V;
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
        boolean z = a41.a;
    }

    public kq3(zp3 zp3Var, Context context, int i, int i2, boolean z, ArrayList arrayList, int i3, TLRPC.RequestPeerType requestPeerType) {
        boolean z2;
        this.c = context;
        this.V = zp3Var;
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
        this.Z = zp3Var.d3;
        if (i2 == 0) {
            ?? obj = new Object();
            obj.a = new HashSet();
            obj.b = new HashSet();
            obj.c = new HashSet();
            obj.d = new ArrayList();
            obj.e = new wd(obj, (byte) 28);
            this.T = obj;
        }
        this.X = requestPeerType;
    }

    public static void E(View view, Drawable drawable) {
        if (drawable != null) {
            try {
                qsd.x(view, drawable, ord.V6, null, PorterDuff.Mode.MULTIPLY);
            } catch (Exception e) {
                mk4.g(e, true);
                return;
            }
        }
        int i = ord.U6;
        ef3 ef3Var = new ef3((byte) 24);
        ef3 ef3Var2 = new ef3((byte) 25);
        int P = qsd.P(i, -1, 0, 0.0f, null);
        ef3Var2.d(P, view);
        ksd w = qsd.w(101, view);
        w.c(i, -1, 0, 0.0f, null);
        w.n = ef3Var;
        w.o = ef3Var2;
        w.m = false;
        w.g = P;
    }

    @Override
    public final boolean D(pp9 pp9Var) {
        int i = pp9Var.f;
        if (i != 1 && i != 5 && i != 3 && i != 8 && i != 7 && i != 10 && i != 11 && i != 13 && i != 15 && i != 16 && i != 18 && i != 19 && i != 20) {
            return true;
        }
        return false;
    }

    public final int F() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kq3.F():int");
    }

    public final int G(long j) {
        for (int i = 0; i < this.Q.size(); i++) {
            if (((iq3) this.Q.get(i)).c != null && ((iq3) this.Q.get(i)).c.id == j) {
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
            i = sw2.l(2, i, kq7.w1(this.J).s);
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

    public final qp7 I() {
        int i = this.h;
        if (i != 7 && i != 8) {
            return null;
        }
        return kq7.w1(this.J).Q[this.h - 7];
    }

    public final Object J(int i) {
        if (i >= 0 && i < this.Q.size()) {
            iq3 iq3Var = (iq3) this.Q.get(i);
            String str = iq3Var.l;
            TLRPC.TL_contact tL_contact = iq3Var.e;
            if (str != null) {
                return str;
            }
            TLRPC.Chat chat = iq3Var.m;
            if (chat != null) {
                return chat;
            }
            TLRPC.User user = iq3Var.n;
            if (user != null) {
                return user;
            }
            TLRPC.Dialog dialog = iq3Var.c;
            if (dialog != null) {
                return dialog;
            }
            if (tL_contact != null) {
                return kq7.w1(this.J).b2(Long.valueOf(tL_contact.user_id));
            }
            TLRPC.RecentMeUrl recentMeUrl = iq3Var.d;
            if (recentMeUrl != null) {
                return recentMeUrl;
            }
            return null;
        }
        return null;
    }

    public final void N(oo9 oo9Var, boolean z) {
        this.N = z;
        for (int i = 0; i < oo9Var.getChildCount(); i++) {
            if (oo9Var.getChildAt(i) instanceof vl3) {
                ((vl3) oo9Var.getChildAt(i)).e = z;
            }
        }
        for (int i2 = 0; i2 < oo9Var.getCachedChildCount(); i2++) {
            if (oo9Var.S(i2) instanceof vl3) {
                ((vl3) oo9Var.S(i2)).e = z;
            }
        }
        for (int i3 = 0; i3 < oo9Var.getHiddenChildCount(); i3++) {
            if (oo9Var.Z(i3) instanceof vl3) {
                ((vl3) oo9Var.Z(i3)).e = z;
            }
        }
        for (int i4 = 0; i4 < oo9Var.getAttachedScrapChildCount(); i4++) {
            if (oo9Var.R(i4) instanceof vl3) {
                ((vl3) oo9Var.R(i4)).e = z;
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
                    Collections.sort(this.d, new dz2(kq7.w1(i), currentTime, (byte) 1));
                    if (z) {
                        f();
                    }
                } catch (Exception e) {
                    mk4.g(e, true);
                }
            }
        }
    }

    public final void Q() {
        boolean z;
        if (this.r == 0 && this.h == 0 && !this.x && !kq7.w1(this.J).s.isEmpty()) {
            z = true;
        } else {
            z = false;
        }
        this.H = z;
    }

    public final void R() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kq3.R():void");
    }

    public final void S(zn3 zn3Var) {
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
        s82 s82Var = new s82(this, arrayList2, (byte) 1);
        arrayList3.size();
        lr2 a = re8.a(s82Var, true);
        this.d0 = false;
        if (zn3Var != null) {
            zn3Var.run();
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
        return ((iq3) this.Q.get(i)).k;
    }

    @Override
    public final int d(int i) {
        return ((iq3) this.Q.get(i)).a;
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
    public final void k(vl3 vl3Var) {
        int i = this.J;
        kq7.w1(i);
        if (kq7.w1(i).S1().J(vl3Var.getDialogId())) {
            zp3 zp3Var = this.V;
            zp3Var.getOrCreateStoryViewer().getClass();
            zp3Var.getOrCreateStoryViewer().H(zp3Var.getParentActivity(), vl3Var.getDialogId(), vpb.a((oo9) vl3Var.getParent()));
        }
    }

    @Override
    public final boolean l() {
        return this.y.isEmpty();
    }

    @Override
    public final void r() {
        boolean z;
        npb S1 = kq7.w1(this.J).S1();
        ArrayList arrayList = S1.h;
        if (arrayList.isEmpty()) {
            return;
        }
        if (S1.D(0, dm3.n(((TL_stories.PeerStories) arrayList.get(0)).peer)) != 0) {
            z = true;
        } else {
            z = false;
        }
        ArrayList arrayList2 = new ArrayList();
        for (int i = 0; i < arrayList.size(); i++) {
            long n = dm3.n(((TL_stories.PeerStories) arrayList.get(i)).peer);
            if (!z || S1.D(0, n) != 0) {
                arrayList2.add(Long.valueOf(n));
            }
        }
        this.V.getOrCreateStoryViewer().K(this.c, null, arrayList2, 0, null, null, new vpb(this.O, true), false);
    }

    @Override
    public final void t(defpackage.pp9 r29, int r30) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kq3.t(pp9, int):void");
    }

    @Override
    public final void u(vl3 vl3Var) {
        this.V.k5(vl3Var);
    }

    @Override
    public final pp9 x(ViewGroup viewGroup, int i) {
        krd krdVar;
        View view;
        ?? it4Var;
        int i2;
        int i3;
        vl3 vl3Var;
        int i4;
        int i5 = 7;
        zp3 zp3Var = this.V;
        long j = this.Z;
        Context context = this.c;
        switch (i) {
            case 0:
            case 21:
                int i6 = this.h;
                if (i6 != 2 && i6 != 15) {
                    krdVar = null;
                    ?? vl3Var2 = new vl3(zp3Var, this.c, false, this.J, null);
                    if (O()) {
                        eq3 eq3Var = new eq3(this, (byte) 0);
                        vl3Var2.M1 = true;
                        vl3Var2.N1 = eq3Var;
                    }
                    vl3Var2.setArchivedPullAnimation(this.P);
                    vl3Var2.setPreloader(this.T);
                    vl3Var2.setDialogCellDelegate(this);
                    vl3Var2.setIsTransitionSupport(this.W);
                    if (i == 21) {
                        vl3Var2.J = new dxa(vl3Var2.getContext(), vl3Var2, false, 2131231217, vl3Var2.N4);
                        vl3Var2.I = true;
                    }
                    if (j != 0) {
                        vl3Var2.R0 = true;
                    }
                    view = vl3Var2;
                } else {
                    krdVar = null;
                    view = new pc9(context, null);
                }
                vl3Var = view;
                if (this.h == 15) {
                    qsd.h(ord.X5, krdVar, view);
                    vl3Var = view;
                    break;
                }
                break;
            case 1:
            case 13:
                it4Var = new it4(context, null);
                it4Var.setIsSingleCell(true);
                if (i == 13) {
                    i5 = 18;
                }
                it4Var.setViewType(i5);
                if (i5 == 18) {
                    it4Var.setIgnoreHeightCheck(true);
                }
                if (i == 13) {
                    it4Var.setItemsCount((int) ((an.q.y * 0.5f) / an.M(64.0f)));
                }
                vl3Var = it4Var;
                break;
            case 2:
                ?? or5Var = new or5(context);
                or5Var.setText(qo6.M0(2131745924, null));
                TextView textView = new TextView(context);
                sw2.t(textView, 1, 15.0f);
                g19.y(textView, ord.F6, null, null, 2131745923);
                if (qo6.a0) {
                    i2 = 3;
                } else {
                    i2 = 5;
                }
                textView.setGravity(i2 | 16);
                if (qo6.a0) {
                    i3 = 3;
                } else {
                    i3 = 5;
                }
                or5Var.addView(textView, tzg.d(-1, -1.0f, i3 | 48, 17.0f, 15.0f, 17.0f, 0.0f));
                textView.setOnClickListener(new pk3(this, (byte) 3));
                vl3Var = or5Var;
                break;
            case 3:
                ViewGroup b6Var = new b6(context, (byte) 12);
                qsd.h(ord.U6, null, b6Var);
                View view2 = new View(context);
                qsd.Z(view2, context, 2131231238, ord.V6);
                b6Var.addView(view2, tzg.c(-1.0f, -1));
                vl3Var = b6Var;
                break;
            case 4:
                ?? ai0Var = new ai0(context);
                ImageReceiver imageReceiver = new ImageReceiver(ai0Var);
                ai0Var.f = imageReceiver;
                ai0Var.h = new je0((krd) null);
                ai0Var.w = an.M(40.0f);
                ai0Var.I = an.M(10.0f);
                ai0Var.K = mfe.w0;
                ord.Q(context);
                imageReceiver.p0(an.M(26.0f));
                vl3Var = ai0Var;
                break;
            case 5:
                vl3Var = new xq3(context);
                break;
            case 6:
                vl3Var = new jfe(context, 8, 0, false);
                break;
            case 7:
                View or5Var2 = new or5(context);
                vl3Var = or5Var2;
                if (!zp3Var.R0) {
                    or5Var2.setPadding(0, 0, 0, an.M(12.0f));
                    vl3Var = or5Var2;
                    break;
                }
                break;
            case 8:
                View ivaVar = new iva(context, (de9) null);
                Drawable Y0 = ord.Y0(context, 2131231238, ord.V6);
                kr2 kr2Var = new kr2(new ColorDrawable(ord.v0(null, ord.U6, false)), Y0);
                kr2Var.x = true;
                ivaVar.setBackgroundDrawable(kr2Var);
                E(ivaVar, Y0);
                vl3Var = ivaVar;
                break;
            case 9:
            case 12:
            default:
                View hodVar = new hod(context);
                vl3Var = hodVar;
                if (this.h == 15) {
                    qsd.h(ord.X5, null, hodVar);
                    vl3Var = hodVar;
                    break;
                }
                break;
            case 10:
                vl3Var = new jq3(this, context);
                break;
            case 11:
                View gq3Var = new gq3(this, context);
                Drawable Y02 = ord.Y0(context, 2131231238, ord.V6);
                kr2 kr2Var2 = new kr2(new ColorDrawable(ord.v0(null, ord.U6, false)), Y02);
                kr2Var2.x = true;
                gq3Var.setBackgroundDrawable(kr2Var2);
                E(gq3Var, Y02);
                vl3Var = gq3Var;
                break;
            case 14:
                or5 or5Var3 = new or5(this.c, ord.Z6, 16, 0, false, null);
                or5Var3.setHeight(32);
                or5Var3.setClickable(false);
                vl3Var = or5Var3;
                break;
            case 15:
                ?? linearLayout = new LinearLayout(context);
                linearLayout.b = new ArrayList();
                linearLayout.setOrientation(1);
                qsd.h(ord.U6, null, linearLayout);
                vl3Var = linearLayout;
                break;
            case 16:
                vl3Var = new fq3(this, context);
                break;
            case 17:
                vl3Var = new yq3(context);
                break;
            case 18:
                it4Var = new ga2(context, (byte) 7);
                vl3Var = it4Var;
                break;
            case 19:
                ViewGroup jq3Var = new jq3(this, context);
                jq3Var.addView(new xt(this.c, this.J, null, new dq3(this, (byte) 1), null), tzg.d(-1, -1.0f, 17, 0.0f, -40.0f, 0.0f, 0.0f));
                vl3Var = jq3Var;
                break;
            case 20:
                vl3Var = new mh5(context, null);
                break;
            case 22:
                vl3Var = new or5(context);
                break;
            case 23:
                vl3 vl3Var3 = new vl3(zp3Var, this.c, false, this.J, null);
                if (j != 0) {
                    vl3Var3.R0 = true;
                    vl3Var3.S0 = true;
                }
                vl3Var = vl3Var3;
                break;
        }
        if (i != 5 && i != 19) {
            i4 = -2;
        } else {
            i4 = -1;
        }
        vl3Var.setLayoutParams(new bp9(-1, i4));
        return new pp9(vl3Var);
    }

    @Override
    public final void y(pp9 pp9Var) {
        View view = pp9Var.a;
        if (view instanceof vl3) {
            vl3 vl3Var = (vl3) view;
            vl3Var.X(this.L, false);
            vl3Var.a0(this.y.contains(Long.valueOf(vl3Var.getDialogId())), false);
        }
    }

    public void K() {
    }

    public void L() {
    }

    public void M(TLRPC.User user) {
    }

    public void o(vl3 vl3Var) {
    }

    public void v(vl3 vl3Var) {
    }
}
