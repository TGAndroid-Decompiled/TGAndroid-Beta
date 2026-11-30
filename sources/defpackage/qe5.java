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
public final class qe5 extends oec {
    public final pe5 N1;
    public int O1;
    public final TLRPC.Chat P1;
    public final TLRPC.ChatFull Q1;
    public final ArrayList R1;
    public final ArrayList S1;
    public boolean T1;
    public final ej6 U1;
    public final ej6 V1;
    public boolean W1;
    public boolean X1;
    public final ej6 Y1;
    public final HashSet Z1;
    public m75 a2;
    public boolean b2;
    public int c2;
    public int d2;
    public int e2;
    public int f2;
    public int g2;
    public int h2;
    public int i2;
    public int j2;
    public int k2;
    public int l2;

    public qe5(Context context, int i, TLRPC.Chat chat, TLRPC.ChatFull chatFull, ej6 ej6Var, HashSet hashSet) {
        super(i, null, context);
        this.R1 = new ArrayList();
        this.S1 = new ArrayList();
        this.U1 = new ej6();
        this.V1 = new ej6();
        this.q0 = (byte) 75;
        this.P1 = chat;
        this.Q1 = chatFull;
        this.Y1 = ej6Var;
        this.Z1 = hashSet;
        this.n1.setOnItemClickListener(new wh4(this, (byte) 5));
        pe5 pe5Var = new pe5(this, context);
        this.N1 = pe5Var;
        this.o1 = pe5Var;
        ry9 ry9Var = this.n1;
        me5 me5Var = new me5(this, context);
        this.p1 = me5Var;
        ry9Var.setAdapter(me5Var);
        if (!this.W1) {
            this.T1 = false;
            O0();
        }
        P0();
        I0(0.0f);
    }

    @Override
    public final void F0(MotionEvent motionEvent, l7 l7Var) {
        ha5 ha5Var = this.a2.a;
        if (!ha5Var.q2) {
            if (motionEvent.getX() > l7Var.getLeft() && motionEvent.getX() < l7Var.getRight() && motionEvent.getY() > l7Var.getTop() && motionEvent.getY() < l7Var.getBottom()) {
                ha5Var.l1(ha5Var.y3, null, l7Var, true);
            } else {
                ha5Var.l1(ha5Var.y3, null, l7Var, false);
            }
        }
    }

    @Override
    public final void H0(String str) {
        pe5 pe5Var = this.N1;
        cy9 cy9Var = pe5Var.d;
        qe5 qe5Var = pe5Var.x;
        ne5 ne5Var = pe5Var.e;
        if (ne5Var != null) {
            gl.r(ne5Var);
            pe5Var.e = null;
        }
        cy9Var.f(null, null);
        TLRPC.Chat chat = qe5Var.P1;
        ry9 ry9Var = qe5Var.n1;
        cy9Var.g(null, true, false, true, false, chat.id, false, 2, -1);
        if (!TextUtils.isEmpty(str)) {
            qe5Var.t1.e(true, true);
            ry9Var.X1 = false;
            ry9Var.Y1 = false;
            pe5Var.f();
            ry9Var.X1 = true;
            ry9Var.Y1 = false;
            pe5Var.h = true;
            int i = pe5Var.n + 1;
            pe5Var.n = i;
            ne5 ne5Var2 = new ne5(pe5Var, str, i, (byte) 0);
            pe5Var.e = ne5Var2;
            gl.e3(ne5Var2, 300L);
            r99 adapter = ry9Var.getAdapter();
            k99 k99Var = qe5Var.o1;
            if (adapter != k99Var) {
                ry9Var.setAdapter(k99Var);
                return;
            }
            return;
        }
        pe5Var.n = -1;
    }

    @Override
    public final void L0() {
        this.C1 = pqb.Gh;
        this.D1 = pqb.Vg;
        this.E1 = pqb.Wg;
        this.F1 = pqb.kh;
        this.G1 = pqb.eh;
        this.H1 = pqb.fh;
        this.I1 = pqb.ch;
        this.J1 = pqb.ih;
        this.K1 = pqb.dh;
    }

    public final void N0() {
        if (!this.b2) {
            return;
        }
        ArrayList arrayList = uv2.r(this.a).f0;
        ArrayList arrayList2 = this.S1;
        arrayList2.addAll(arrayList);
        long j = pdc.h(this.a).n;
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            TLObject tLObject = (TLObject) arrayList2.get(i);
            if (tLObject instanceof TLRPC.TL_contact) {
                long j2 = ((TLRPC.TL_contact) tLObject).user_id;
                if (j2 == j || this.Y1.h(j2) >= 0 || this.Z1.contains(Long.valueOf(j2))) {
                    arrayList2.remove(i);
                    i--;
                    size--;
                }
            }
            i++;
        }
        Collections.sort(arrayList2, new vu2(ce7.s1(this.a), ConnectionsManager.getInstance(this.a).getCurrentTime(), (byte) 2));
    }

    public final void O0() {
        ej6 ej6Var;
        TLRPC.Chat chat = this.P1;
        boolean T = fd2.T(chat);
        TLRPC.ChatFull chatFull = this.Q1;
        if (!T) {
            this.W1 = false;
            ArrayList arrayList = this.R1;
            arrayList.clear();
            this.S1.clear();
            ej6 ej6Var2 = this.U1;
            ej6Var2.b();
            this.V1.b();
            if (chatFull != null) {
                long j = pdc.h(this.a).n;
                int size = chatFull.participants.participants.size();
                for (int i = 0; i < size; i++) {
                    TLRPC.ChatParticipant chatParticipant = chatFull.participants.participants.get(i);
                    long j2 = chatParticipant.user_id;
                    if (j2 != j && ((ej6Var = this.Y1) == null || ej6Var.h(j2) < 0)) {
                        TLRPC.User X1 = ce7.s1(this.a).X1(Long.valueOf(chatParticipant.user_id));
                        if (!cec.z(X1) && !X1.bot) {
                            arrayList.add(chatParticipant);
                            ej6Var2.k(chatParticipant.user_id, chatParticipant);
                        }
                    }
                }
                if (arrayList.isEmpty()) {
                    this.b2 = true;
                    N0();
                }
            }
            P0();
            k99 k99Var = this.p1;
            if (k99Var != null) {
                k99Var.f();
                return;
            }
            return;
        }
        this.W1 = true;
        o5b o5bVar = this.t1;
        if (o5bVar != null) {
            o5bVar.e(true, false);
        }
        k99 k99Var2 = this.p1;
        if (k99Var2 != null) {
            k99Var2.f();
        }
        TLRPC.TL_channels_getParticipants tL_channels_getParticipants = new TLRPC.TL_channels_getParticipants();
        tL_channels_getParticipants.channel = ce7.i1(chat);
        if (chatFull != null && chatFull.participants_count <= 200) {
            tL_channels_getParticipants.filter = new TLRPC.TL_channelParticipantsRecent();
        } else if (!this.T1) {
            this.O1 = 2;
            tL_channels_getParticipants.filter = new TLRPC.TL_channelParticipantsContacts();
            this.T1 = true;
            O0();
        } else {
            tL_channels_getParticipants.filter = new TLRPC.TL_channelParticipantsRecent();
        }
        tL_channels_getParticipants.filter.q = "";
        tL_channels_getParticipants.offset = 0;
        tL_channels_getParticipants.limit = 200;
        ConnectionsManager.getInstance(this.a).sendRequest(tL_channels_getParticipants, new vw3(this, tL_channels_getParticipants, (byte) 11));
    }

    public final void P0() {
        this.c2 = -1;
        this.e2 = -1;
        this.f2 = -1;
        this.g2 = -1;
        this.h2 = -1;
        this.i2 = -1;
        this.j2 = -1;
        this.d2 = -1;
        boolean z = true;
        this.l2 = 1;
        TLRPC.Chat chat = this.P1;
        if (fd2.t0(chat) || fd2.y(3, chat)) {
            int i = this.l2;
            this.l2 = i + 1;
            this.c2 = i;
        }
        if (!this.W1 || this.X1) {
            ArrayList arrayList = this.S1;
            if (!arrayList.isEmpty()) {
                int i2 = this.l2;
                int i3 = i2 + 1;
                this.l2 = i3;
                this.g2 = i2;
                this.h2 = i3;
                int size = arrayList.size() + i3;
                this.l2 = size;
                this.i2 = size;
            } else {
                z = false;
            }
            ArrayList arrayList2 = this.R1;
            if (!arrayList2.isEmpty()) {
                if (z) {
                    int i4 = this.l2;
                    this.l2 = i4 + 1;
                    this.j2 = i4;
                }
                int i5 = this.l2;
                this.e2 = i5;
                int size2 = arrayList2.size() + i5;
                this.l2 = size2;
                this.f2 = size2;
            }
        }
        if (this.W1) {
            int i6 = this.l2;
            this.l2 = i6 + 1;
            this.k2 = i6;
        }
        int i7 = this.l2;
        this.l2 = i7 + 1;
        this.d2 = i7;
    }
}
