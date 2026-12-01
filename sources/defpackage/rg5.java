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
public final class rg5 extends dhc {
    public final qg5 J1;
    public int K1;
    public final TLRPC.Chat L1;
    public final TLRPC.ChatFull M1;
    public final ArrayList N1;
    public final ArrayList O1;
    public boolean P1;
    public final fl6 Q1;
    public final fl6 R1;
    public boolean S1;
    public boolean T1;
    public final fl6 U1;
    public final HashSet V1;
    public n95 W1;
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

    public rg5(Context context, int i, TLRPC.Chat chat, TLRPC.ChatFull chatFull, fl6 fl6Var, HashSet hashSet) {
        super(i, null, context);
        this.N1 = new ArrayList();
        this.O1 = new ArrayList();
        this.Q1 = new fl6();
        this.R1 = new fl6();
        this.o0 = (byte) 75;
        this.L1 = chat;
        this.M1 = chatFull;
        this.U1 = fl6Var;
        this.V1 = hashSet;
        this.j1.setOnItemClickListener(new aj4(this, (byte) 5));
        qg5 qg5Var = new qg5(this, context);
        this.J1 = qg5Var;
        this.k1 = qg5Var;
        c1a c1aVar = this.j1;
        ng5 ng5Var = new ng5(this, context);
        this.l1 = ng5Var;
        c1aVar.setAdapter(ng5Var);
        if (!this.S1) {
            this.P1 = false;
            I0();
        }
        J0();
        C0(0.0f);
    }

    @Override
    public final void B0(String str) {
        qg5 qg5Var = this.J1;
        m0a m0aVar = qg5Var.d;
        rg5 rg5Var = qg5Var.x;
        og5 og5Var = qg5Var.e;
        if (og5Var != null) {
            gl.r(og5Var);
            qg5Var.e = null;
        }
        m0aVar.f(null, null);
        TLRPC.Chat chat = rg5Var.L1;
        c1a c1aVar = rg5Var.j1;
        m0aVar.g(null, true, false, true, false, chat.id, false, 2, -1);
        if (!TextUtils.isEmpty(str)) {
            rg5Var.p1.e(true, true);
            c1aVar.X1 = false;
            c1aVar.Y1 = false;
            qg5Var.f();
            c1aVar.X1 = true;
            c1aVar.Y1 = false;
            qg5Var.h = true;
            int i = qg5Var.n + 1;
            qg5Var.n = i;
            og5 og5Var2 = new og5(qg5Var, str, i, (byte) 0);
            qg5Var.e = og5Var2;
            gl.e3(og5Var2, 300L);
            cc9 adapter = c1aVar.getAdapter();
            tb9 tb9Var = rg5Var.k1;
            if (adapter != tb9Var) {
                c1aVar.setAdapter(tb9Var);
                return;
            }
            return;
        }
        qg5Var.n = -1;
    }

    @Override
    public final void F0() {
        this.y1 = etb.Gh;
        this.z1 = etb.Vg;
        this.A1 = etb.Wg;
        this.B1 = etb.kh;
        this.C1 = etb.eh;
        this.D1 = etb.fh;
        this.E1 = etb.ch;
        this.F1 = etb.ih;
        this.G1 = etb.dh;
    }

    public final void H0() {
        if (!this.X1) {
            return;
        }
        ArrayList arrayList = pw2.r(this.a).f0;
        ArrayList arrayList2 = this.O1;
        arrayList2.addAll(arrayList);
        long j = dgc.h(this.a).n;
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
        Collections.sort(arrayList2, new qv2(fg7.s1(this.a), ConnectionsManager.getInstance(this.a).getCurrentTime(), (byte) 2));
    }

    public final void I0() {
        fl6 fl6Var;
        TLRPC.Chat chat = this.L1;
        boolean T = ae2.T(chat);
        TLRPC.ChatFull chatFull = this.M1;
        if (!T) {
            this.S1 = false;
            ArrayList arrayList = this.N1;
            arrayList.clear();
            this.O1.clear();
            fl6 fl6Var2 = this.Q1;
            fl6Var2.b();
            this.R1.b();
            if (chatFull != null) {
                long j = dgc.h(this.a).n;
                int size = chatFull.participants.participants.size();
                for (int i = 0; i < size; i++) {
                    TLRPC.ChatParticipant chatParticipant = chatFull.participants.participants.get(i);
                    long j2 = chatParticipant.user_id;
                    if (j2 != j && ((fl6Var = this.U1) == null || fl6Var.h(j2) < 0)) {
                        TLRPC.User X1 = fg7.s1(this.a).X1(Long.valueOf(chatParticipant.user_id));
                        if (!rgc.z(X1) && !X1.bot) {
                            arrayList.add(chatParticipant);
                            fl6Var2.k(chatParticipant.user_id, chatParticipant);
                        }
                    }
                }
                if (arrayList.isEmpty()) {
                    this.X1 = true;
                    H0();
                }
            }
            J0();
            tb9 tb9Var = this.l1;
            if (tb9Var != null) {
                tb9Var.f();
                return;
            }
            return;
        }
        this.S1 = true;
        a8b a8bVar = this.p1;
        if (a8bVar != null) {
            a8bVar.e(true, false);
        }
        tb9 tb9Var2 = this.l1;
        if (tb9Var2 != null) {
            tb9Var2.f();
        }
        TLRPC.TL_channels_getParticipants tL_channels_getParticipants = new TLRPC.TL_channels_getParticipants();
        tL_channels_getParticipants.channel = fg7.i1(chat);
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
        ConnectionsManager.getInstance(this.a).sendRequest(tL_channels_getParticipants, new vx3(this, tL_channels_getParticipants, (byte) 11));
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
        if (ae2.t0(chat) || ae2.y(3, chat)) {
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
    public final void z0(MotionEvent motionEvent, l7 l7Var) {
        jc5 jc5Var = this.W1.a;
        if (!jc5Var.m2) {
            if (motionEvent.getX() > l7Var.getLeft() && motionEvent.getX() < l7Var.getRight() && motionEvent.getY() > l7Var.getTop() && motionEvent.getY() < l7Var.getBottom()) {
                jc5Var.f1(jc5Var.u3, null, l7Var, true);
            } else {
                jc5Var.f1(jc5Var.u3, null, l7Var, false);
            }
        }
    }
}
