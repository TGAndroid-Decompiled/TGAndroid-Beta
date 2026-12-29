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
import org.telegram.tgnet.TLRPC;
public final class ik5 extends cbf {
    public final hk5 M1;
    public int N1;
    public final bxb O1;
    public final dxb P1;
    public final ArrayList Q1;
    public final ArrayList R1;
    public boolean S1;
    public final sp6 T1;
    public final sp6 U1;
    public boolean V1;
    public boolean W1;
    public final sp6 X1;
    public final HashSet Y1;
    public qe5 Z1;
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

    public ik5(Context context, int i, bxb bxbVar, dxb dxbVar, sp6 sp6Var, HashSet hashSet) {
        super(i, null, context);
        this.Q1 = new ArrayList();
        this.R1 = new ArrayList();
        this.T1 = new sp6();
        this.U1 = new sp6();
        this.r0 = (byte) 75;
        this.O1 = bxbVar;
        this.P1 = dxbVar;
        this.X1 = sp6Var;
        this.Y1 = hashSet;
        this.m1.setOnItemClickListener(new el4(this, (byte) 7));
        hk5 hk5Var = new hk5(this, context);
        this.M1 = hk5Var;
        this.n1 = hk5Var;
        le8 le8Var = this.m1;
        fk5 fk5Var = new fk5(this, context);
        this.o1 = fk5Var;
        le8Var.setAdapter(fk5Var);
        if (!this.V1) {
            this.S1 = false;
            J0();
        }
        K0();
        D0(0.0f);
    }

    @Override
    public final void A0(MotionEvent motionEvent, l7 l7Var) {
        og5 og5Var = this.Z1.a;
        if (!og5Var.p2) {
            if (motionEvent.getX() > l7Var.getLeft() && motionEvent.getX() < l7Var.getRight() && motionEvent.getY() > l7Var.getTop() && motionEvent.getY() < l7Var.getBottom()) {
                og5Var.g1(og5Var.x3, null, l7Var, true);
            } else {
                og5Var.g1(og5Var.x3, null, l7Var, false);
            }
        }
    }

    @Override
    public final void C0(String str) {
        hk5 hk5Var = this.M1;
        q5a q5aVar = hk5Var.d;
        ik5 ik5Var = hk5Var.x;
        gk5 gk5Var = hk5Var.e;
        if (gk5Var != null) {
            nm.r(gk5Var);
            hk5Var.e = null;
        }
        q5aVar.f(null, null);
        bxb bxbVar = ik5Var.O1;
        le8 le8Var = ik5Var.m1;
        q5aVar.g(null, true, false, true, false, bxbVar.id, false, 2, -1);
        if (!TextUtils.isEmpty(str)) {
            ik5Var.s1.e(true, true);
            le8Var.a2 = false;
            le8Var.b2 = false;
            hk5Var.f();
            le8Var.a2 = true;
            le8Var.b2 = false;
            hk5Var.h = true;
            int i = hk5Var.n + 1;
            hk5Var.n = i;
            gk5 gk5Var2 = new gk5(hk5Var, str, i, (byte) 0);
            hk5Var.e = gk5Var2;
            nm.i3(gk5Var2, 300L);
            gh9 adapter = le8Var.getAdapter();
            bh9 bh9Var = ik5Var.n1;
            if (adapter != bh9Var) {
                le8Var.setAdapter(bh9Var);
                return;
            }
            return;
        }
        hk5Var.n = -1;
    }

    @Override
    public final void G0() {
        this.B1 = yle.yh;
        this.C1 = yle.Ng;
        this.D1 = yle.Og;
        this.E1 = yle.ch;
        this.F1 = yle.Wg;
        this.G1 = yle.Xg;
        this.H1 = yle.Ug;
        this.I1 = yle.ah;
        this.J1 = yle.Vg;
    }

    public final void I0() {
        if (!this.a2) {
            return;
        }
        ArrayList arrayList = jx2.r(this.a).i0;
        ArrayList arrayList2 = this.R1;
        arrayList2.addAll(arrayList);
        long j = t9f.h(this.a).n;
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            TLObject tLObject = (TLObject) arrayList2.get(i);
            if (tLObject instanceof zzb) {
                long j2 = ((zzb) tLObject).user_id;
                if (j2 == j || this.X1.h(j2) >= 0 || this.Y1.contains(Long.valueOf(j2))) {
                    arrayList2.remove(i);
                    i--;
                    size--;
                }
            }
            i++;
        }
        Collections.sort(arrayList2, new lw2(mk7.w1(this.a), ConnectionsManager.getInstance(this.a).getCurrentTime(), (byte) 2));
    }

    public final void J0() {
        sp6 sp6Var;
        bxb bxbVar = this.O1;
        boolean T = qe2.T(bxbVar);
        dxb dxbVar = this.P1;
        if (!T) {
            this.V1 = false;
            ArrayList arrayList = this.Q1;
            arrayList.clear();
            this.R1.clear();
            sp6 sp6Var2 = this.T1;
            sp6Var2.b();
            this.U1.b();
            if (dxbVar != null) {
                long j = t9f.h(this.a).n;
                int size = dxbVar.participants.participants.size();
                for (int i = 0; i < size; i++) {
                    TLRPC.ChatParticipant chatParticipant = dxbVar.participants.participants.get(i);
                    long j2 = chatParticipant.user_id;
                    if (j2 != j && ((sp6Var = this.X1) == null || sp6Var.h(j2) < 0)) {
                        k2d b2 = mk7.w1(this.a).b2(Long.valueOf(chatParticipant.user_id));
                        if (!faf.z(b2) && !b2.bot) {
                            arrayList.add(chatParticipant);
                            sp6Var2.k(chatParticipant.user_id, chatParticipant);
                        }
                    }
                }
                if (arrayList.isEmpty()) {
                    this.a2 = true;
                    I0();
                }
            }
            K0();
            bh9 bh9Var = this.o1;
            if (bh9Var != null) {
                bh9Var.f();
                return;
            }
            return;
        }
        this.V1 = true;
        scb scbVar = this.s1;
        if (scbVar != null) {
            scbVar.e(true, false);
        }
        bh9 bh9Var2 = this.o1;
        if (bh9Var2 != null) {
            bh9Var2.f();
        }
        ?? tLMethod = new TLMethod();
        tLMethod.channel = mk7.k1(bxbVar);
        if (dxbVar != null && dxbVar.participants_count <= 200) {
            tLMethod.filter = new wwb((byte) 3);
        } else if (!this.S1) {
            this.N1 = 2;
            tLMethod.filter = new TLObject();
            this.S1 = true;
            J0();
        } else {
            tLMethod.filter = new wwb((byte) 3);
        }
        tLMethod.filter.q = "";
        tLMethod.offset = 0;
        tLMethod.limit = 200;
        ConnectionsManager.getInstance(this.a).sendRequest(tLMethod, new j04(this, tLMethod, (byte) 12));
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
        bxb bxbVar = this.O1;
        if (qe2.t0(bxbVar) || qe2.y(3, bxbVar)) {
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
}
