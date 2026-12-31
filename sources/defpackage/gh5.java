package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.MotionEvent;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
public final class gh5 extends fjf {
    public final fh5 M1;
    public int N1;
    public final iqb O1;
    public final lqb P1;
    public final ArrayList Q1;
    public final ArrayList R1;
    public boolean S1;
    public final bm6 T1;
    public final bm6 U1;
    public boolean V1;
    public boolean W1;
    public final bm6 X1;
    public final HashSet Y1;
    public wb5 Z1;
    public boolean a2;
    public int b2;
    public int c2;
    public int d2;
    public int e2;
    public int f2;
    public int g2;
    public int h2;
    public int i2;
    public int j2;
    public int k2;

    public gh5(Context context, int i, iqb iqbVar, lqb lqbVar, bm6 bm6Var, HashSet hashSet) {
        super(i, null, context);
        this.Q1 = new ArrayList();
        this.R1 = new ArrayList();
        this.T1 = new bm6();
        this.U1 = new bm6();
        this.r0 = (byte) 75;
        this.O1 = iqbVar;
        this.P1 = lqbVar;
        this.X1 = bm6Var;
        this.Y1 = hashSet;
        this.m1.setOnItemClickListener(new si4(this, (byte) 7));
        fh5 fh5Var = new fh5(this, context);
        this.M1 = fh5Var;
        this.n1 = fh5Var;
        u98 u98Var = this.m1;
        dh5 dh5Var = new dh5(this, context);
        this.o1 = dh5Var;
        u98Var.setAdapter(dh5Var);
        if (!this.V1) {
            this.S1 = false;
            J0();
        }
        K0();
        C0(0.0f);
    }

    @Override
    public final void B0(String str) {
        fh5 fh5Var = this.M1;
        sz9 sz9Var = fh5Var.d;
        gh5 gh5Var = fh5Var.x;
        eh5 eh5Var = fh5Var.e;
        if (eh5Var != null) {
            pm.r(eh5Var);
            fh5Var.e = null;
        }
        sz9Var.f(null, null);
        iqb iqbVar = gh5Var.O1;
        u98 u98Var = gh5Var.m1;
        sz9Var.g(null, true, false, true, false, iqbVar.id, false, 2, -1);
        if (!TextUtils.isEmpty(str)) {
            gh5Var.s1.e(true, true);
            u98Var.a2 = false;
            u98Var.b2 = false;
            fh5Var.f();
            u98Var.a2 = true;
            u98Var.b2 = false;
            fh5Var.h = true;
            int i = fh5Var.n + 1;
            fh5Var.n = i;
            eh5 eh5Var2 = new eh5(fh5Var, str, i, (byte) 0);
            fh5Var.e = eh5Var2;
            pm.i3(eh5Var2, 300L);
            vb9 adapter = u98Var.getAdapter();
            qb9 qb9Var = gh5Var.n1;
            if (adapter != qb9Var) {
                u98Var.setAdapter(qb9Var);
                return;
            }
            return;
        }
        fh5Var.n = -1;
    }

    @Override
    public final void F0() {
        this.B1 = ave.yh;
        this.C1 = ave.Ng;
        this.D1 = ave.Og;
        this.E1 = ave.ch;
        this.F1 = ave.Wg;
        this.G1 = ave.Xg;
        this.H1 = ave.Ug;
        this.I1 = ave.ah;
        this.J1 = ave.Vg;
    }

    public final void I0() {
        if (!this.a2) {
            return;
        }
        ArrayList arrayList = uv2.r(this.a).i0;
        ArrayList arrayList2 = this.R1;
        arrayList2.addAll(arrayList);
        long j = zhf.h(this.a).n;
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            TLObject tLObject = (TLObject) arrayList2.get(i);
            if (tLObject instanceof jub) {
                long j2 = ((jub) tLObject).user_id;
                if (j2 == j || this.X1.h(j2) >= 0 || this.Y1.contains(Long.valueOf(j2))) {
                    arrayList2.remove(i);
                    i--;
                    size--;
                }
            }
            i++;
        }
        Collections.sort(arrayList2, new wu2(gg7.w1(this.a), ConnectionsManager.getInstance(this.a).getCurrentTime(), (byte) 2));
    }

    public final void J0() {
        bm6 bm6Var;
        iqb iqbVar = this.O1;
        boolean T = gd2.T(iqbVar);
        lqb lqbVar = this.P1;
        if (!T) {
            this.V1 = false;
            ArrayList arrayList = this.Q1;
            arrayList.clear();
            this.R1.clear();
            bm6 bm6Var2 = this.T1;
            bm6Var2.b();
            this.U1.b();
            if (lqbVar != null) {
                long j = zhf.h(this.a).n;
                int size = lqbVar.participants.participants.size();
                for (int i = 0; i < size; i++) {
                    ksb ksbVar = lqbVar.participants.participants.get(i);
                    long j2 = ksbVar.user_id;
                    if (j2 != j && ((bm6Var = this.X1) == null || bm6Var.h(j2) < 0)) {
                        s8d b2 = gg7.w1(this.a).b2(Long.valueOf(ksbVar.user_id));
                        if (!iif.z(b2) && !b2.bot) {
                            arrayList.add(ksbVar);
                            bm6Var2.k(ksbVar.user_id, ksbVar);
                        }
                    }
                }
                if (arrayList.isEmpty()) {
                    this.a2 = true;
                    I0();
                }
            }
            K0();
            qb9 qb9Var = this.o1;
            if (qb9Var != null) {
                qb9Var.f();
                return;
            }
            return;
        }
        this.V1 = true;
        r5b r5bVar = this.s1;
        if (r5bVar != null) {
            r5bVar.e(true, false);
        }
        qb9 qb9Var2 = this.o1;
        if (qb9Var2 != null) {
            qb9Var2.f();
        }
        ?? tLMethod = new TLMethod();
        tLMethod.channel = gg7.k1(iqbVar);
        if (lqbVar != null && lqbVar.participants_count <= 200) {
            tLMethod.filter = new dqb((byte) 3);
        } else if (!this.S1) {
            this.N1 = 2;
            tLMethod.filter = new TLObject();
            this.S1 = true;
            J0();
        } else {
            tLMethod.filter = new dqb((byte) 3);
        }
        tLMethod.filter.q = "";
        tLMethod.offset = 0;
        tLMethod.limit = 200;
        ConnectionsManager.getInstance(this.a).sendRequest(tLMethod, new sy3(this, tLMethod, (byte) 12));
    }

    public final void K0() {
        this.b2 = -1;
        this.d2 = -1;
        this.e2 = -1;
        this.f2 = -1;
        this.g2 = -1;
        this.h2 = -1;
        this.i2 = -1;
        this.c2 = -1;
        boolean z = true;
        this.k2 = 1;
        iqb iqbVar = this.O1;
        if (gd2.t0(iqbVar) || gd2.y(3, iqbVar)) {
            int i = this.k2;
            this.k2 = i + 1;
            this.b2 = i;
        }
        if (!this.V1 || this.W1) {
            ArrayList arrayList = this.R1;
            if (!arrayList.isEmpty()) {
                int i2 = this.k2;
                int i3 = i2 + 1;
                this.k2 = i3;
                this.f2 = i2;
                this.g2 = i3;
                int size = arrayList.size() + i3;
                this.k2 = size;
                this.h2 = size;
            } else {
                z = false;
            }
            ArrayList arrayList2 = this.Q1;
            if (!arrayList2.isEmpty()) {
                if (z) {
                    int i4 = this.k2;
                    this.k2 = i4 + 1;
                    this.i2 = i4;
                }
                int i5 = this.k2;
                this.d2 = i5;
                int size2 = arrayList2.size() + i5;
                this.k2 = size2;
                this.e2 = size2;
            }
        }
        if (this.V1) {
            int i6 = this.k2;
            this.k2 = i6 + 1;
            this.j2 = i6;
        }
        int i7 = this.k2;
        this.k2 = i7 + 1;
        this.c2 = i7;
    }

    @Override
    public final void z0(MotionEvent motionEvent, n7 n7Var) {
        rd5 rd5Var = this.Z1.a;
        if (!rd5Var.p2) {
            if (motionEvent.getX() > n7Var.getLeft() && motionEvent.getX() < n7Var.getRight() && motionEvent.getY() > n7Var.getTop() && motionEvent.getY() < n7Var.getBottom()) {
                rd5Var.g1(rd5Var.x3, null, n7Var, true);
            } else {
                rd5Var.g1(rd5Var.x3, null, n7Var, false);
            }
        }
    }
}
