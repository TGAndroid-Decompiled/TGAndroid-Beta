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
public final class up5 extends xge {
    public final tp5 M1;
    public int N1;
    public final TLRPC.Chat O1;
    public final TLRPC.ChatFull P1;
    public final ArrayList Q1;
    public final ArrayList R1;
    public boolean S1;
    public final fv6 T1;
    public final fv6 U1;
    public boolean V1;
    public boolean W1;
    public final fv6 X1;
    public final HashSet Y1;
    public ti5 Z1;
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

    public up5(Context context, int i, TLRPC.Chat chat, TLRPC.ChatFull chatFull, fv6 fv6Var, HashSet hashSet) {
        super(i, null, context);
        this.Q1 = new ArrayList();
        this.R1 = new ArrayList();
        this.T1 = new fv6();
        this.U1 = new fv6();
        this.r0 = (byte) 75;
        this.O1 = chat;
        this.P1 = chatFull;
        this.X1 = fv6Var;
        this.Y1 = hashSet;
        this.m1.setOnItemClickListener(new uo4(this, (byte) 7));
        tp5 tp5Var = new tp5(this, context);
        this.M1 = tp5Var;
        this.n1 = tp5Var;
        tda tdaVar = this.m1;
        qp5 qp5Var = new qp5(this, context);
        this.o1 = qp5Var;
        tdaVar.setAdapter(qp5Var);
        if (!this.V1) {
            this.S1 = false;
            J0();
        }
        K0();
        D0(0.0f);
    }

    @Override
    public final void A0(MotionEvent motionEvent, n7 n7Var) {
        pl5 pl5Var = this.Z1.a;
        if (!pl5Var.p2) {
            if (motionEvent.getX() > n7Var.getLeft() && motionEvent.getX() < n7Var.getRight() && motionEvent.getY() > n7Var.getTop() && motionEvent.getY() < n7Var.getBottom()) {
                pl5Var.g1(pl5Var.x3, null, n7Var, true);
            } else {
                pl5Var.g1(pl5Var.x3, null, n7Var, false);
            }
        }
    }

    @Override
    public final void C0(String str) {
        tp5 tp5Var = this.M1;
        oda odaVar = tp5Var.d;
        up5 up5Var = tp5Var.x;
        rp5 rp5Var = tp5Var.e;
        if (rp5Var != null) {
            an.r(rp5Var);
            tp5Var.e = null;
        }
        odaVar.f(null, null);
        TLRPC.Chat chat = up5Var.O1;
        tda tdaVar = up5Var.m1;
        odaVar.g(null, true, false, true, false, chat.id, false, 2, -1);
        if (!TextUtils.isEmpty(str)) {
            up5Var.s1.e(true, true);
            tdaVar.a2 = false;
            tdaVar.b2 = false;
            tp5Var.f();
            tdaVar.a2 = true;
            tdaVar.b2 = false;
            tp5Var.h = true;
            int i = tp5Var.n + 1;
            tp5Var.n = i;
            rp5 rp5Var2 = new rp5(tp5Var, str, i, (byte) 0);
            tp5Var.e = rp5Var2;
            an.i3(rp5Var2, 300L);
            to9 adapter = tdaVar.getAdapter();
            no9 no9Var = up5Var.n1;
            if (adapter != no9Var) {
                tdaVar.setAdapter(no9Var);
                return;
            }
            return;
        }
        tp5Var.n = -1;
    }

    @Override
    public final void G0() {
        this.B1 = ord.yh;
        this.C1 = ord.Ng;
        this.D1 = ord.Og;
        this.E1 = ord.ch;
        this.F1 = ord.Wg;
        this.G1 = ord.Xg;
        this.H1 = ord.Ug;
        this.I1 = ord.ah;
        this.J1 = ord.Vg;
    }

    public final void I0() {
        if (!this.a2) {
            return;
        }
        ArrayList arrayList = b03.r(this.a).i0;
        ArrayList arrayList2 = this.R1;
        arrayList2.addAll(arrayList);
        long j = mfe.h(this.a).n;
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            TLObject tLObject = (TLObject) arrayList2.get(i);
            if (tLObject instanceof TLRPC.TL_contact) {
                long j2 = ((TLRPC.TL_contact) tLObject).user_id;
                if (j2 == j || this.X1.h(j2) >= 0 || this.Y1.contains(Long.valueOf(j2))) {
                    arrayList2.remove(i);
                    i--;
                    size--;
                }
            }
            i++;
        }
        Collections.sort(arrayList2, new dz2(kq7.w1(this.a), ConnectionsManager.getInstance(this.a).getCurrentTime(), (byte) 2));
    }

    public final void J0() {
        fv6 fv6Var;
        TLRPC.Chat chat = this.O1;
        boolean T = yg2.T(chat);
        TLRPC.ChatFull chatFull = this.P1;
        if (!T) {
            this.V1 = false;
            ArrayList arrayList = this.Q1;
            arrayList.clear();
            this.R1.clear();
            fv6 fv6Var2 = this.T1;
            fv6Var2.b();
            this.U1.b();
            if (chatFull != null) {
                long j = mfe.h(this.a).n;
                int size = chatFull.participants.participants.size();
                for (int i = 0; i < size; i++) {
                    TLRPC.ChatParticipant chatParticipant = chatFull.participants.participants.get(i);
                    long j2 = chatParticipant.user_id;
                    if (j2 != j && ((fv6Var = this.X1) == null || fv6Var.h(j2) < 0)) {
                        TLRPC.User b2 = kq7.w1(this.a).b2(Long.valueOf(chatParticipant.user_id));
                        if (!zfe.z(b2) && !b2.bot) {
                            arrayList.add(chatParticipant);
                            fv6Var2.k(chatParticipant.user_id, chatParticipant);
                        }
                    }
                }
                if (arrayList.isEmpty()) {
                    this.a2 = true;
                    I0();
                }
            }
            K0();
            no9 no9Var = this.o1;
            if (no9Var != null) {
                no9Var.f();
                return;
            }
            return;
        }
        this.V1 = true;
        hmb hmbVar = this.s1;
        if (hmbVar != null) {
            hmbVar.e(true, false);
        }
        no9 no9Var2 = this.o1;
        if (no9Var2 != null) {
            no9Var2.f();
        }
        ?? tLMethod = new TLMethod();
        tLMethod.channel = kq7.k1(chat);
        if (chatFull != null && chatFull.participants_count <= 200) {
            tLMethod.filter = new TLRPC.TL_channelParticipantsRecent();
        } else if (!this.S1) {
            this.N1 = 2;
            tLMethod.filter = new TLRPC.TL_channelParticipantsContacts();
            this.S1 = true;
            J0();
        } else {
            tLMethod.filter = new TLRPC.TL_channelParticipantsRecent();
        }
        tLMethod.filter.q = "";
        tLMethod.offset = 0;
        tLMethod.limit = 200;
        ConnectionsManager.getInstance(this.a).sendRequest(tLMethod, new l34(this, tLMethod, (byte) 12));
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
        TLRPC.Chat chat = this.O1;
        if (yg2.t0(chat) || yg2.y(3, chat)) {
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
