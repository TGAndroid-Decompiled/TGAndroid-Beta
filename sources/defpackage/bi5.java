package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.MotionEvent;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class bi5 extends ujc {
    public final ai5 J1;
    public int K1;
    public final TLRPC.Chat L1;
    public final TLRPC.ChatFull M1;
    public final ArrayList N1;
    public final ArrayList O1;
    public boolean P1;
    public final qm6 Q1;
    public final qm6 R1;
    public boolean S1;
    public boolean T1;
    public final qm6 U1;
    public final HashSet V1;
    public xa5 W1;
    public boolean X1;
    public int Y1;
    public int Z1;
    public int a2;
    public int b2;
    public int c2;
    public int d2;
    public int e2;
    public int f2;
    public int g2;
    public int h2;

    public bi5(Context context, int i, TLRPC.Chat chat, TLRPC.ChatFull chatFull, qm6 qm6Var, HashSet hashSet) {
        super(i, null, context);
        this.N1 = new ArrayList();
        this.O1 = new ArrayList();
        this.Q1 = new qm6();
        this.R1 = new qm6();
        this.o0 = (byte) 75;
        this.L1 = chat;
        this.M1 = chatFull;
        this.U1 = qm6Var;
        this.V1 = hashSet;
        this.j1.setOnItemClickListener(new hk4(this, (byte) 5));
        ai5 ai5Var = new ai5(this, context);
        this.J1 = ai5Var;
        this.k1 = ai5Var;
        j3a j3aVar = this.j1;
        xh5 xh5Var = new xh5(this, context);
        this.l1 = xh5Var;
        j3aVar.setAdapter(xh5Var);
        if (!this.S1) {
            this.P1 = false;
            I0();
        }
        J0();
        C0(0.0f);
    }

    @Override
    public final void B0(String str) {
        ai5 ai5Var = this.J1;
        u2a u2aVar = ai5Var.d;
        bi5 bi5Var = ai5Var.x;
        yh5 yh5Var = ai5Var.e;
        if (yh5Var != null) {
            ul.r(yh5Var);
            ai5Var.e = null;
        }
        u2aVar.f(null, null);
        TLRPC.Chat chat = bi5Var.L1;
        j3a j3aVar = bi5Var.j1;
        u2aVar.g(null, true, false, true, false, chat.id, false, 2, -1);
        if (!TextUtils.isEmpty(str)) {
            bi5Var.p1.e(true, true);
            j3aVar.X1 = false;
            j3aVar.Y1 = false;
            ai5Var.f();
            j3aVar.X1 = true;
            j3aVar.Y1 = false;
            ai5Var.h = true;
            int i = ai5Var.n + 1;
            ai5Var.n = i;
            yh5 yh5Var2 = new yh5(ai5Var, str, i, (byte) 0);
            ai5Var.e = yh5Var2;
            ul.f3(yh5Var2, 300L);
            ie9 adapter = j3aVar.getAdapter();
            be9 be9Var = bi5Var.k1;
            if (adapter != be9Var) {
                j3aVar.setAdapter(be9Var);
                return;
            }
            return;
        }
        ai5Var.n = -1;
    }

    @Override
    public final void F0() {
        this.y1 = svb.Eh;
        this.z1 = svb.Tg;
        this.A1 = svb.Ug;
        this.B1 = svb.ih;
        this.C1 = svb.ch;
        this.D1 = svb.dh;
        this.E1 = svb.ah;
        this.F1 = svb.gh;
        this.G1 = svb.bh;
    }

    public final void H0() {
        if (!this.X1) {
            return;
        }
        ArrayList arrayList = nx2.r(this.a).f0;
        ArrayList arrayList2 = this.O1;
        arrayList2.addAll(arrayList);
        long j = uic.h(this.a).n;
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            TLObject tLObject = (TLObject) arrayList2.get(i);
            if (tLObject instanceof TLRPC.TL_contact) {
                long j2 = ((TLRPC.TL_contact) tLObject).user_id;
                if (j2 == j || this.U1.h(j2) >= 0 || this.V1.contains(Long.valueOf(j2))) {
                    arrayList2.remove(i);
                    i--;
                    size--;
                }
            }
            i++;
        }
        Collections.sort(arrayList2, new ow2(qh7.s1(this.a), ConnectionsManager.getInstance(this.a).getCurrentTime(), (byte) 2));
    }

    public final void I0() {
        qm6 qm6Var;
        TLRPC.Chat chat = this.L1;
        boolean T = se2.T(chat);
        TLRPC.ChatFull chatFull = this.M1;
        if (!T) {
            this.S1 = false;
            ArrayList arrayList = this.N1;
            arrayList.clear();
            this.O1.clear();
            qm6 qm6Var2 = this.Q1;
            qm6Var2.b();
            this.R1.b();
            if (chatFull != null) {
                long j = uic.h(this.a).n;
                int size = chatFull.participants.participants.size();
                for (int i = 0; i < size; i++) {
                    TLRPC.ChatParticipant chatParticipant = chatFull.participants.participants.get(i);
                    long j2 = chatParticipant.user_id;
                    if (j2 != j && ((qm6Var = this.U1) == null || qm6Var.h(j2) < 0)) {
                        TLRPC.User X1 = qh7.s1(this.a).X1(Long.valueOf(chatParticipant.user_id));
                        if (!ijc.z(X1) && !X1.bot) {
                            arrayList.add(chatParticipant);
                            qm6Var2.k(chatParticipant.user_id, chatParticipant);
                        }
                    }
                }
                if (arrayList.isEmpty()) {
                    this.X1 = true;
                    H0();
                }
            }
            J0();
            be9 be9Var = this.l1;
            if (be9Var != null) {
                be9Var.f();
                return;
            }
            return;
        }
        this.S1 = true;
        pab pabVar = this.p1;
        if (pabVar != null) {
            pabVar.e(true, false);
        }
        be9 be9Var2 = this.l1;
        if (be9Var2 != null) {
            be9Var2.f();
        }
        TLRPC.TL_channels_getParticipants tL_channels_getParticipants = new TLRPC.TL_channels_getParticipants();
        tL_channels_getParticipants.channel = qh7.i1(chat);
        if (chatFull != null && chatFull.participants_count <= 200) {
            tL_channels_getParticipants.filter = new TLRPC.TL_channelParticipantsRecent();
        } else if (!this.P1) {
            this.K1 = 2;
            tL_channels_getParticipants.filter = new TLRPC.TL_channelParticipantsContacts();
            this.P1 = true;
            I0();
        } else {
            tL_channels_getParticipants.filter = new TLRPC.TL_channelParticipantsRecent();
        }
        tL_channels_getParticipants.filter.q = "";
        tL_channels_getParticipants.offset = 0;
        tL_channels_getParticipants.limit = 200;
        ConnectionsManager.getInstance(this.a).sendRequest(tL_channels_getParticipants, new vy3(this, tL_channels_getParticipants, (byte) 11));
    }

    public final void J0() {
        this.Y1 = -1;
        this.a2 = -1;
        this.b2 = -1;
        this.c2 = -1;
        this.d2 = -1;
        this.e2 = -1;
        this.f2 = -1;
        this.Z1 = -1;
        boolean z = true;
        this.h2 = 1;
        TLRPC.Chat chat = this.L1;
        if (se2.t0(chat) || se2.y(3, chat)) {
            int i = this.h2;
            this.h2 = i + 1;
            this.Y1 = i;
        }
        if (!this.S1 || this.T1) {
            ArrayList arrayList = this.O1;
            if (!arrayList.isEmpty()) {
                int i2 = this.h2;
                int i3 = i2 + 1;
                this.h2 = i3;
                this.c2 = i2;
                this.d2 = i3;
                int size = arrayList.size() + i3;
                this.h2 = size;
                this.e2 = size;
            } else {
                z = false;
            }
            ArrayList arrayList2 = this.N1;
            if (!arrayList2.isEmpty()) {
                if (z) {
                    int i4 = this.h2;
                    this.h2 = i4 + 1;
                    this.f2 = i4;
                }
                int i5 = this.h2;
                this.a2 = i5;
                int size2 = arrayList2.size() + i5;
                this.h2 = size2;
                this.b2 = size2;
            }
        }
        if (this.S1) {
            int i6 = this.h2;
            this.h2 = i6 + 1;
            this.g2 = i6;
        }
        int i7 = this.h2;
        this.h2 = i7 + 1;
        this.Z1 = i7;
    }

    @Override
    public final void z0(MotionEvent motionEvent, n7 n7Var) {
        td5 td5Var = this.W1.a;
        if (!td5Var.m2) {
            if (motionEvent.getX() > n7Var.getLeft() && motionEvent.getX() < n7Var.getRight() && motionEvent.getY() > n7Var.getTop() && motionEvent.getY() < n7Var.getBottom()) {
                td5Var.f1(td5Var.u3, null, n7Var, true);
            } else {
                td5Var.f1(td5Var.u3, null, n7Var, false);
            }
        }
    }
}
