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
public final class gk5 extends k7f {
    public final fk5 M1;
    public int N1;
    public final tub O1;
    public final vub P1;
    public final ArrayList Q1;
    public final ArrayList R1;
    public boolean S1;
    public final xo6 T1;
    public final xo6 U1;
    public boolean V1;
    public boolean W1;
    public final xo6 X1;
    public final HashSet Y1;
    public oe5 Z1;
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

    public gk5(Context context, int i, tub tubVar, vub vubVar, xo6 xo6Var, HashSet hashSet) {
        super(i, null, context);
        this.Q1 = new ArrayList();
        this.R1 = new ArrayList();
        this.T1 = new xo6();
        this.U1 = new xo6();
        this.r0 = (byte) 75;
        this.O1 = tubVar;
        this.P1 = vubVar;
        this.X1 = xo6Var;
        this.Y1 = hashSet;
        this.m1.setOnItemClickListener(new dl4(this, (byte) 7));
        fk5 fk5Var = new fk5(this, context);
        this.M1 = fk5Var;
        this.n1 = fk5Var;
        sc8 sc8Var = this.m1;
        dk5 dk5Var = new dk5(this, context);
        this.o1 = dk5Var;
        sc8Var.setAdapter(dk5Var);
        if (!this.V1) {
            this.S1 = false;
            J0();
        }
        K0();
        D0(0.0f);
    }

    @Override
    public final void A0(MotionEvent motionEvent, l7 l7Var) {
        mg5 mg5Var = this.Z1.a;
        if (!mg5Var.p2) {
            if (motionEvent.getX() > l7Var.getLeft() && motionEvent.getX() < l7Var.getRight() && motionEvent.getY() > l7Var.getTop() && motionEvent.getY() < l7Var.getBottom()) {
                mg5Var.g1(mg5Var.x3, null, l7Var, true);
            } else {
                mg5Var.g1(mg5Var.x3, null, l7Var, false);
            }
        }
    }

    @Override
    public final void C0(String str) {
        fk5 fk5Var = this.M1;
        v3a v3aVar = fk5Var.d;
        gk5 gk5Var = fk5Var.x;
        ek5 ek5Var = fk5Var.e;
        if (ek5Var != null) {
            nm.r(ek5Var);
            fk5Var.e = null;
        }
        v3aVar.f(null, null);
        tub tubVar = gk5Var.O1;
        sc8 sc8Var = gk5Var.m1;
        v3aVar.g(null, true, false, true, false, tubVar.id, false, 2, -1);
        if (!TextUtils.isEmpty(str)) {
            gk5Var.s1.e(true, true);
            sc8Var.a2 = false;
            sc8Var.b2 = false;
            fk5Var.f();
            sc8Var.a2 = true;
            sc8Var.b2 = false;
            fk5Var.h = true;
            int i = fk5Var.n + 1;
            fk5Var.n = i;
            ek5 ek5Var2 = new ek5(fk5Var, str, i, (byte) 0);
            fk5Var.e = ek5Var2;
            nm.i3(ek5Var2, 300L);
            of9 adapter = sc8Var.getAdapter();
            jf9 jf9Var = gk5Var.n1;
            if (adapter != jf9Var) {
                sc8Var.setAdapter(jf9Var);
                return;
            }
            return;
        }
        fk5Var.n = -1;
    }

    @Override
    public final void G0() {
        this.B1 = aje.yh;
        this.C1 = aje.Ng;
        this.D1 = aje.Og;
        this.E1 = aje.ch;
        this.F1 = aje.Wg;
        this.G1 = aje.Xg;
        this.H1 = aje.Ug;
        this.I1 = aje.ah;
        this.J1 = aje.Vg;
    }

    public final void I0() {
        if (!this.a2) {
            return;
        }
        ArrayList arrayList = hx2.r(this.a).i0;
        ArrayList arrayList2 = this.R1;
        arrayList2.addAll(arrayList);
        long j = b6f.h(this.a).n;
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            TLObject tLObject = (TLObject) arrayList2.get(i);
            if (tLObject instanceof rxb) {
                long j2 = ((rxb) tLObject).user_id;
                if (j2 == j || this.X1.h(j2) >= 0 || this.Y1.contains(Long.valueOf(j2))) {
                    arrayList2.remove(i);
                    i--;
                    size--;
                }
            }
            i++;
        }
        Collections.sort(arrayList2, new kw2(gj7.w1(this.a), ConnectionsManager.getInstance(this.a).getCurrentTime(), (byte) 2));
    }

    public final void J0() {
        xo6 xo6Var;
        tub tubVar = this.O1;
        boolean T = pe2.T(tubVar);
        vub vubVar = this.P1;
        if (!T) {
            this.V1 = false;
            ArrayList arrayList = this.Q1;
            arrayList.clear();
            this.R1.clear();
            xo6 xo6Var2 = this.T1;
            xo6Var2.b();
            this.U1.b();
            if (vubVar != null) {
                long j = b6f.h(this.a).n;
                int size = vubVar.participants.participants.size();
                for (int i = 0; i < size; i++) {
                    TLRPC.ChatParticipant chatParticipant = vubVar.participants.participants.get(i);
                    long j2 = chatParticipant.user_id;
                    if (j2 != j && ((xo6Var = this.X1) == null || xo6Var.h(j2) < 0)) {
                        qzc b2 = gj7.w1(this.a).b2(Long.valueOf(chatParticipant.user_id));
                        if (!n6f.z(b2) && !b2.bot) {
                            arrayList.add(chatParticipant);
                            xo6Var2.k(chatParticipant.user_id, chatParticipant);
                        }
                    }
                }
                if (arrayList.isEmpty()) {
                    this.a2 = true;
                    I0();
                }
            }
            K0();
            jf9 jf9Var = this.o1;
            if (jf9Var != null) {
                jf9Var.f();
                return;
            }
            return;
        }
        this.V1 = true;
        zab zabVar = this.s1;
        if (zabVar != null) {
            zabVar.e(true, false);
        }
        jf9 jf9Var2 = this.o1;
        if (jf9Var2 != null) {
            jf9Var2.f();
        }
        ?? tLMethod = new TLMethod();
        tLMethod.channel = gj7.k1(tubVar);
        if (vubVar != null && vubVar.participants_count <= 200) {
            tLMethod.filter = new oub((byte) 3);
        } else if (!this.S1) {
            this.N1 = 2;
            tLMethod.filter = new TLObject();
            this.S1 = true;
            J0();
        } else {
            tLMethod.filter = new oub((byte) 3);
        }
        tLMethod.filter.q = "";
        tLMethod.offset = 0;
        tLMethod.limit = 200;
        ConnectionsManager.getInstance(this.a).sendRequest(tLMethod, new i04(this, tLMethod, (byte) 12));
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
        tub tubVar = this.O1;
        if (pe2.t0(tubVar) || pe2.y(3, tubVar)) {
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
