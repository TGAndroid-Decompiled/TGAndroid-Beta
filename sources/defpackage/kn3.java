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
public class kn3 extends jf9 implements ti3 {
    public boolean H;
    public boolean I;
    public final int J;
    public boolean K;
    public boolean L;
    public long M;
    public boolean N;
    public vm3 O;
    public fl3 P;
    public Drawable S;
    public final hn3 T;
    public boolean U;
    public final zm3 V;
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
        boolean z = y21.a;
    }

    public kn3(zm3 zm3Var, Context context, int i, int i2, boolean z, ArrayList arrayList, int i3, TLRPC.RequestPeerType requestPeerType) {
        boolean z2;
        this.c = context;
        this.V = zm3Var;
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
        this.Z = zm3Var.d3;
        if (i2 == 0) {
            ?? obj = new Object();
            obj.a = new HashSet();
            obj.b = new HashSet();
            obj.c = new HashSet();
            obj.d = new ArrayList();
            obj.e = new sd(obj, (byte) 28);
            this.T = obj;
        }
        this.X = requestPeerType;
    }

    public static void E(View view, Drawable drawable) {
        if (drawable != null) {
            try {
                cke.x(view, drawable, aje.V6, null, PorterDuff.Mode.MULTIPLY);
            } catch (Exception e) {
                tg4.g(e, true);
                return;
            }
        }
        int i = aje.U6;
        hc3 hc3Var = new hc3((byte) 25);
        hc3 hc3Var2 = new hc3((byte) 24);
        int P = cke.P(i, -1, 0, 0.0f, null);
        hc3Var2.b(P, view);
        wje w = cke.w(101, view);
        w.c(i, -1, 0, 0.0f, null);
        w.n = hc3Var;
        w.o = hc3Var2;
        w.m = false;
        w.g = P;
    }

    @Override
    public final boolean D(kg9 kg9Var) {
        int i = kg9Var.f;
        if (i != 1 && i != 5 && i != 3 && i != 8 && i != 7 && i != 10 && i != 11 && i != 13 && i != 15 && i != 16 && i != 18 && i != 19 && i != 20) {
            return true;
        }
        return false;
    }

    public final int F() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kn3.F():int");
    }

    public final int G(long j) {
        for (int i = 0; i < this.Q.size(); i++) {
            if (((in3) this.Q.get(i)).c != null && ((in3) this.Q.get(i)).c.id == j) {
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
            i = du2.l(2, i, gj7.w1(this.J).s);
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

    public final ni7 I() {
        int i = this.h;
        if (i != 7 && i != 8) {
            return null;
        }
        return gj7.w1(this.J).Q[this.h - 7];
    }

    public final Object J(int i) {
        if (i >= 0 && i < this.Q.size()) {
            in3 in3Var = (in3) this.Q.get(i);
            String str = in3Var.l;
            rxb rxbVar = in3Var.e;
            if (str != null) {
                return str;
            }
            tub tubVar = in3Var.m;
            if (tubVar != null) {
                return tubVar;
            }
            qzc qzcVar = in3Var.n;
            if (qzcVar != null) {
                return qzcVar;
            }
            yxb yxbVar = in3Var.c;
            if (yxbVar != null) {
                return yxbVar;
            }
            if (rxbVar != null) {
                return gj7.w1(this.J).b2(Long.valueOf(rxbVar.user_id));
            }
            flc flcVar = in3Var.d;
            if (flcVar != null) {
                return flcVar;
            }
            return null;
        }
        return null;
    }

    public final void N(kf9 kf9Var, boolean z) {
        this.N = z;
        for (int i = 0; i < kf9Var.getChildCount(); i++) {
            if (kf9Var.getChildAt(i) instanceof xi3) {
                ((xi3) kf9Var.getChildAt(i)).e = z;
            }
        }
        for (int i2 = 0; i2 < kf9Var.getCachedChildCount(); i2++) {
            if (kf9Var.S(i2) instanceof xi3) {
                ((xi3) kf9Var.S(i2)).e = z;
            }
        }
        for (int i3 = 0; i3 < kf9Var.getHiddenChildCount(); i3++) {
            if (kf9Var.Z(i3) instanceof xi3) {
                ((xi3) kf9Var.Z(i3)).e = z;
            }
        }
        for (int i4 = 0; i4 < kf9Var.getAttachedScrapChildCount(); i4++) {
            if (kf9Var.R(i4) instanceof xi3) {
                ((xi3) kf9Var.R(i4)).e = z;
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
                    Collections.sort(this.d, new kw2(gj7.w1(i), currentTime, (byte) 1));
                    if (z) {
                        f();
                    }
                } catch (Exception e) {
                    tg4.g(e, true);
                }
            }
        }
    }

    public final void Q() {
        boolean z;
        if (this.r == 0 && this.h == 0 && !this.x && !gj7.w1(this.J).s.isEmpty()) {
            z = true;
        } else {
            z = false;
        }
        this.H = z;
    }

    public final void R() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kn3.R():void");
    }

    public final void S(bl3 bl3Var) {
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
        s62 s62Var = new s62(this, arrayList2, (byte) 1);
        arrayList3.size();
        wo2 b = s2f.b(s62Var, true);
        this.d0 = false;
        if (bl3Var != null) {
            bl3Var.run();
        }
        this.Q = arrayList2;
        b.c(this);
    }

    @Override
    public final int b() {
        int size = this.Q.size();
        this.w = size;
        return size;
    }

    @Override
    public final long c(int i) {
        return ((in3) this.Q.get(i)).k;
    }

    @Override
    public final int d(int i) {
        return ((in3) this.Q.get(i)).a;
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
    public final void k(xi3 xi3Var) {
        int i = this.J;
        gj7.w1(i);
        if (gj7.w1(i).S1().J(xi3Var.getDialogId())) {
            zm3 zm3Var = this.V;
            zm3Var.getOrCreateStoryViewer().getClass();
            zm3Var.getOrCreateStoryViewer().H(zm3Var.getParentActivity(), xi3Var.getDialogId(), leb.a((kf9) xi3Var.getParent()));
        }
    }

    @Override
    public final boolean l() {
        return this.y.isEmpty();
    }

    @Override
    public final void r() {
        boolean z;
        deb S1 = gj7.w1(this.J).S1();
        ArrayList arrayList = S1.h;
        if (arrayList.isEmpty()) {
            return;
        }
        if (S1.D(0, fj3.n(((nic) arrayList.get(0)).peer)) != 0) {
            z = true;
        } else {
            z = false;
        }
        ArrayList arrayList2 = new ArrayList();
        for (int i = 0; i < arrayList.size(); i++) {
            long n = fj3.n(((nic) arrayList.get(i)).peer);
            if (!z || S1.D(0, n) != 0) {
                arrayList2.add(Long.valueOf(n));
            }
        }
        this.V.getOrCreateStoryViewer().K(this.c, null, arrayList2, 0, null, null, new leb(this.O, true), false);
    }

    @Override
    public final void t(defpackage.kg9 r29, int r30) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kn3.t(kg9, int):void");
    }

    @Override
    public final void u(xi3 xi3Var) {
        this.V.k5(xi3Var);
    }

    @Override
    public final kg9 x(ViewGroup viewGroup, int i) {
        wie wieVar;
        View view;
        ?? kp4Var;
        int i2;
        int i3;
        xi3 xi3Var;
        int i4;
        int i5 = 7;
        zm3 zm3Var = this.V;
        long j = this.Z;
        Context context = this.c;
        switch (i) {
            case 0:
            case 21:
                int i6 = this.h;
                if (i6 != 2 && i6 != 15) {
                    wieVar = null;
                    ?? xi3Var2 = new xi3(zm3Var, this.c, false, this.J, null);
                    if (O()) {
                        en3 en3Var = new en3(this, (byte) 0);
                        xi3Var2.M1 = true;
                        xi3Var2.N1 = en3Var;
                    }
                    xi3Var2.setArchivedPullAnimation(this.P);
                    xi3Var2.setPreloader(this.T);
                    xi3Var2.setDialogCellDelegate(this);
                    xi3Var2.setIsTransitionSupport(this.W);
                    if (i == 21) {
                        xi3Var2.J = new tma(xi3Var2.getContext(), xi3Var2, false, 2131231217, xi3Var2.N4);
                        xi3Var2.I = true;
                    }
                    if (j != 0) {
                        xi3Var2.R0 = true;
                    }
                    view = xi3Var2;
                } else {
                    wieVar = null;
                    view = new t39(context, null);
                }
                xi3Var = view;
                if (this.h == 15) {
                    cke.h(aje.X5, wieVar, view);
                    xi3Var = view;
                    break;
                }
                break;
            case 1:
            case 13:
                kp4Var = new kp4(context, null);
                kp4Var.setIsSingleCell(true);
                if (i == 13) {
                    i5 = 18;
                }
                kp4Var.setViewType(i5);
                if (i5 == 18) {
                    kp4Var.setIgnoreHeightCheck(true);
                }
                if (i == 13) {
                    kp4Var.setItemsCount((int) ((nm.q.y * 0.5f) / nm.M(64.0f)));
                }
                xi3Var = kp4Var;
                break;
            case 2:
                ?? zl5Var = new zl5(context);
                zl5Var.setText(ki6.M0(2131745924, null));
                TextView textView = new TextView(context);
                du2.t(textView, 1, 15.0f);
                vs8.y(textView, aje.F6, null, null, 2131745923);
                if (ki6.a0) {
                    i2 = 3;
                } else {
                    i2 = 5;
                }
                textView.setGravity(i2 | 16);
                if (ki6.a0) {
                    i3 = 3;
                } else {
                    i3 = 5;
                }
                zl5Var.addView(textView, nqh.d(-1, -1.0f, i3 | 48, 17.0f, 15.0f, 17.0f, 0.0f));
                textView.setOnClickListener(new th3(this, (byte) 3));
                xi3Var = zl5Var;
                break;
            case 3:
                ViewGroup a6Var = new a6(context, (byte) 13);
                cke.h(aje.U6, null, a6Var);
                View view2 = new View(context);
                cke.Z(view2, context, 2131231238, aje.V6);
                a6Var.addView(view2, nqh.c(-1.0f, -1));
                xi3Var = a6Var;
                break;
            case 4:
                ?? hh0Var = new hh0(context);
                ImageReceiver imageReceiver = new ImageReceiver(hh0Var);
                hh0Var.f = imageReceiver;
                hh0Var.h = new sd0((wie) null);
                hh0Var.w = nm.M(40.0f);
                hh0Var.I = nm.M(10.0f);
                hh0Var.K = b6f.w0;
                aje.Q(context);
                imageReceiver.o0(nm.M(26.0f));
                xi3Var = hh0Var;
                break;
            case 5:
                xi3Var = new xn3(context);
                break;
            case 6:
                xi3Var = new y5f(context, 8, 0, false);
                break;
            case 7:
                View zl5Var2 = new zl5(context);
                xi3Var = zl5Var2;
                if (!zm3Var.R0) {
                    zl5Var2.setPadding(0, 0, 0, nm.M(12.0f));
                    xi3Var = zl5Var2;
                    break;
                }
                break;
            case 8:
                View ykaVar = new yka(context, (g59) null);
                Drawable Y0 = aje.Y0(context, 2131231238, aje.V6);
                vo2 vo2Var = new vo2(new ColorDrawable(aje.v0(null, aje.U6, false)), Y0);
                vo2Var.x = true;
                ykaVar.setBackgroundDrawable(vo2Var);
                E(ykaVar, Y0);
                xi3Var = ykaVar;
                break;
            case 9:
            case 12:
            default:
                View tfeVar = new tfe(context);
                xi3Var = tfeVar;
                if (this.h == 15) {
                    cke.h(aje.X5, null, tfeVar);
                    xi3Var = tfeVar;
                    break;
                }
                break;
            case 10:
                xi3Var = new jn3(this, context);
                break;
            case 11:
                View gn3Var = new gn3(this, context);
                Drawable Y02 = aje.Y0(context, 2131231238, aje.V6);
                vo2 vo2Var2 = new vo2(new ColorDrawable(aje.v0(null, aje.U6, false)), Y02);
                vo2Var2.x = true;
                gn3Var.setBackgroundDrawable(vo2Var2);
                E(gn3Var, Y02);
                xi3Var = gn3Var;
                break;
            case 14:
                zl5 zl5Var3 = new zl5(this.c, aje.Z6, 16, 0, false, null);
                zl5Var3.setHeight(32);
                zl5Var3.setClickable(false);
                xi3Var = zl5Var3;
                break;
            case 15:
                ?? linearLayout = new LinearLayout(context);
                linearLayout.b = new ArrayList();
                linearLayout.setOrientation(1);
                cke.h(aje.U6, null, linearLayout);
                xi3Var = linearLayout;
                break;
            case 16:
                xi3Var = new fn3(this, context);
                break;
            case 17:
                xi3Var = new yn3(context);
                break;
            case 18:
                kp4Var = new g82(context, (byte) 7);
                xi3Var = kp4Var;
                break;
            case 19:
                ViewGroup jn3Var = new jn3(this, context);
                jn3Var.addView(new kt(this.c, this.J, null, new dn3(this, (byte) 1), null), nqh.d(-1, -1.0f, 17, 0.0f, -40.0f, 0.0f, 0.0f));
                xi3Var = jn3Var;
                break;
            case 20:
                xi3Var = new id5(context, null);
                break;
            case 22:
                xi3Var = new zl5(context);
                break;
            case 23:
                xi3 xi3Var3 = new xi3(zm3Var, this.c, false, this.J, null);
                if (j != 0) {
                    xi3Var3.R0 = true;
                    xi3Var3.S0 = true;
                }
                xi3Var = xi3Var3;
                break;
        }
        if (i != 5 && i != 19) {
            i4 = -2;
        } else {
            i4 = -1;
        }
        xi3Var.setLayoutParams(new wf9(-1, i4));
        return new kg9(xi3Var);
    }

    @Override
    public final void y(kg9 kg9Var) {
        View view = kg9Var.a;
        if (view instanceof xi3) {
            xi3 xi3Var = (xi3) view;
            xi3Var.Z(this.L, false);
            xi3Var.c0(this.y.contains(Long.valueOf(xi3Var.getDialogId())), false);
        }
    }

    public void K() {
    }

    public void L() {
    }

    public void M(qzc qzcVar) {
    }

    public void o(xi3 xi3Var) {
    }

    public void v(xi3 xi3Var) {
    }
}
