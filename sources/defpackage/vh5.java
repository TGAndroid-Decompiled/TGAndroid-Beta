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
public final class vh5 extends njc {
    public final uh5 J1;
    public int K1;
    public final TLRPC.Chat L1;
    public final TLRPC.ChatFull M1;
    public final ArrayList N1;
    public final ArrayList O1;
    public boolean P1;
    public final lm6 Q1;
    public final lm6 R1;
    public boolean S1;
    public boolean T1;
    public final lm6 U1;
    public final HashSet V1;
    public ra5 W1;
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

    public vh5(Context context, int i, TLRPC.Chat chat, TLRPC.ChatFull chatFull, lm6 lm6Var, HashSet hashSet) {
        super(i, null, context);
        this.N1 = new ArrayList();
        this.O1 = new ArrayList();
        this.Q1 = new lm6();
        this.R1 = new lm6();
        this.o0 = (byte) 75;
        this.L1 = chat;
        this.M1 = chatFull;
        this.U1 = lm6Var;
        this.V1 = hashSet;
        this.j1.setOnItemClickListener(new fk4(this, (byte) 5));
        uh5 uh5Var = new uh5(this, context);
        this.J1 = uh5Var;
        this.k1 = uh5Var;
        y2a y2aVar = this.j1;
        rh5 rh5Var = new rh5(this, context);
        this.l1 = rh5Var;
        y2aVar.setAdapter(rh5Var);
        if (!this.S1) {
            this.P1 = false;
            I0();
        }
        J0();
        C0(0.0f);
    }

    @Override
    public final void B0(String str) {
        uh5 uh5Var = this.J1;
        j2a j2aVar = uh5Var.d;
        vh5 vh5Var = uh5Var.x;
        sh5 sh5Var = uh5Var.e;
        if (sh5Var != null) {
            pl.r(sh5Var);
            uh5Var.e = null;
        }
        j2aVar.f(null, null);
        TLRPC.Chat chat = vh5Var.L1;
        y2a y2aVar = vh5Var.j1;
        j2aVar.g(null, true, false, true, false, chat.id, false, 2, -1);
        if (!TextUtils.isEmpty(str)) {
            vh5Var.p1.e(true, true);
            y2aVar.X1 = false;
            y2aVar.Y1 = false;
            uh5Var.f();
            y2aVar.X1 = true;
            y2aVar.Y1 = false;
            uh5Var.h = true;
            int i = uh5Var.n + 1;
            uh5Var.n = i;
            sh5 sh5Var2 = new sh5(uh5Var, str, i, (byte) 0);
            uh5Var.e = sh5Var2;
            pl.f3(sh5Var2, 300L);
            yd9 adapter = y2aVar.getAdapter();
            sd9 sd9Var = vh5Var.k1;
            if (adapter != sd9Var) {
                y2aVar.setAdapter(sd9Var);
                return;
            }
            return;
        }
        uh5Var.n = -1;
    }

    @Override
    public final void F0() {
        this.y1 = lvb.Gh;
        this.z1 = lvb.Vg;
        this.A1 = lvb.Wg;
        this.B1 = lvb.kh;
        this.C1 = lvb.eh;
        this.D1 = lvb.fh;
        this.E1 = lvb.ch;
        this.F1 = lvb.ih;
        this.G1 = lvb.dh;
    }

    public final void H0() {
        if (!this.X1) {
            return;
        }
        ArrayList arrayList = ix2.r(this.a).f0;
        ArrayList arrayList2 = this.O1;
        arrayList2.addAll(arrayList);
        long j = nic.h(this.a).n;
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
        Collections.sort(arrayList2, new jw2(kh7.s1(this.a), ConnectionsManager.getInstance(this.a).getCurrentTime(), (byte) 2));
    }

    public final void I0() {
        lm6 lm6Var;
        TLRPC.Chat chat = this.L1;
        boolean T = ne2.T(chat);
        TLRPC.ChatFull chatFull = this.M1;
        if (!T) {
            this.S1 = false;
            ArrayList arrayList = this.N1;
            arrayList.clear();
            this.O1.clear();
            lm6 lm6Var2 = this.Q1;
            lm6Var2.b();
            this.R1.b();
            if (chatFull != null) {
                long j = nic.h(this.a).n;
                int size = chatFull.participants.participants.size();
                for (int i = 0; i < size; i++) {
                    TLRPC.ChatParticipant chatParticipant = chatFull.participants.participants.get(i);
                    long j2 = chatParticipant.user_id;
                    if (j2 != j && ((lm6Var = this.U1) == null || lm6Var.h(j2) < 0)) {
                        TLRPC.User X1 = kh7.s1(this.a).X1(Long.valueOf(chatParticipant.user_id));
                        if (!bjc.z(X1) && !X1.bot) {
                            arrayList.add(chatParticipant);
                            lm6Var2.k(chatParticipant.user_id, chatParticipant);
                        }
                    }
                }
                if (arrayList.isEmpty()) {
                    this.X1 = true;
                    H0();
                }
            }
            J0();
            sd9 sd9Var = this.l1;
            if (sd9Var != null) {
                sd9Var.f();
                return;
            }
            return;
        }
        this.S1 = true;
        gab gabVar = this.p1;
        if (gabVar != null) {
            gabVar.e(true, false);
        }
        sd9 sd9Var2 = this.l1;
        if (sd9Var2 != null) {
            sd9Var2.f();
        }
        TLRPC.TL_channels_getParticipants tL_channels_getParticipants = new TLRPC.TL_channels_getParticipants();
        tL_channels_getParticipants.channel = kh7.i1(chat);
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
        ConnectionsManager.getInstance(this.a).sendRequest(tL_channels_getParticipants, new ry3(this, tL_channels_getParticipants, (byte) 11));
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
        if (ne2.t0(chat) || ne2.y(3, chat)) {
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
    public final void z0(MotionEvent motionEvent, m7 m7Var) {
        nd5 nd5Var = this.W1.a;
        if (!nd5Var.m2) {
            if (motionEvent.getX() > m7Var.getLeft() && motionEvent.getX() < m7Var.getRight() && motionEvent.getY() > m7Var.getTop() && motionEvent.getY() < m7Var.getBottom()) {
                nd5Var.f1(nd5Var.u3, null, m7Var, true);
            } else {
                nd5Var.f1(nd5Var.u3, null, m7Var, false);
            }
        }
    }
}
