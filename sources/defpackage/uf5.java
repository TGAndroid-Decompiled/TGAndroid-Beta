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
public final class uf5 extends vfc {
    public final tf5 N1;
    public int O1;
    public final TLRPC.Chat P1;
    public final TLRPC.ChatFull Q1;
    public final ArrayList R1;
    public final ArrayList S1;
    public boolean T1;
    public final ik6 U1;
    public final ik6 V1;
    public boolean W1;
    public boolean X1;
    public final ik6 Y1;
    public final HashSet Z1;
    public q85 a2;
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

    public uf5(Context context, int i, TLRPC.Chat chat, TLRPC.ChatFull chatFull, ik6 ik6Var, HashSet hashSet) {
        super(i, null, context);
        this.R1 = new ArrayList();
        this.S1 = new ArrayList();
        this.U1 = new ik6();
        this.V1 = new ik6();
        this.q0 = (byte) 75;
        this.P1 = chat;
        this.Q1 = chatFull;
        this.Y1 = ik6Var;
        this.Z1 = hashSet;
        this.n1.setOnItemClickListener(new di4(this, (byte) 5));
        tf5 tf5Var = new tf5(this, context);
        this.N1 = tf5Var;
        this.o1 = tf5Var;
        yz9 yz9Var = this.n1;
        qf5 qf5Var = new qf5(this, context);
        this.p1 = qf5Var;
        yz9Var.setAdapter(qf5Var);
        if (!this.W1) {
            this.T1 = false;
            O0();
        }
        P0();
        I0(0.0f);
    }

    @Override
    public final void F0(MotionEvent motionEvent, l7 l7Var) {
        lb5 lb5Var = this.a2.a;
        if (!lb5Var.q2) {
            if (motionEvent.getX() > l7Var.getLeft() && motionEvent.getX() < l7Var.getRight() && motionEvent.getY() > l7Var.getTop() && motionEvent.getY() < l7Var.getBottom()) {
                lb5Var.l1(lb5Var.y3, null, l7Var, true);
            } else {
                lb5Var.l1(lb5Var.y3, null, l7Var, false);
            }
        }
    }

    @Override
    public final void H0(String str) {
        tf5 tf5Var = this.N1;
        jz9 jz9Var = tf5Var.d;
        uf5 uf5Var = tf5Var.x;
        rf5 rf5Var = tf5Var.e;
        if (rf5Var != null) {
            hl.r(rf5Var);
            tf5Var.e = null;
        }
        jz9Var.f(null, null);
        TLRPC.Chat chat = uf5Var.P1;
        yz9 yz9Var = uf5Var.n1;
        jz9Var.g(null, true, false, true, false, chat.id, false, 2, -1);
        if (!TextUtils.isEmpty(str)) {
            uf5Var.t1.e(true, true);
            yz9Var.X1 = false;
            yz9Var.Y1 = false;
            tf5Var.f();
            yz9Var.X1 = true;
            yz9Var.Y1 = false;
            tf5Var.h = true;
            int i = tf5Var.n + 1;
            tf5Var.n = i;
            rf5 rf5Var2 = new rf5(tf5Var, str, i, (byte) 0);
            tf5Var.e = rf5Var2;
            hl.e3(rf5Var2, 300L);
            xa9 adapter = yz9Var.getAdapter();
            qa9 qa9Var = uf5Var.o1;
            if (adapter != qa9Var) {
                yz9Var.setAdapter(qa9Var);
                return;
            }
            return;
        }
        tf5Var.n = -1;
    }

    @Override
    public final void L0() {
        this.C1 = xrb.Gh;
        this.D1 = xrb.Vg;
        this.E1 = xrb.Wg;
        this.F1 = xrb.kh;
        this.G1 = xrb.eh;
        this.H1 = xrb.fh;
        this.I1 = xrb.ch;
        this.J1 = xrb.ih;
        this.K1 = xrb.dh;
    }

    public final void N0() {
        if (!this.b2) {
            return;
        }
        ArrayList arrayList = wv2.r(this.a).f0;
        ArrayList arrayList2 = this.S1;
        arrayList2.addAll(arrayList);
        long j = wec.h(this.a).n;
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
        Collections.sort(arrayList2, new xu2(ef7.s1(this.a), ConnectionsManager.getInstance(this.a).getCurrentTime(), (byte) 2));
    }

    public final void O0() {
        ik6 ik6Var;
        TLRPC.Chat chat = this.P1;
        boolean T = gd2.T(chat);
        TLRPC.ChatFull chatFull = this.Q1;
        if (!T) {
            this.W1 = false;
            ArrayList arrayList = this.R1;
            arrayList.clear();
            this.S1.clear();
            ik6 ik6Var2 = this.U1;
            ik6Var2.b();
            this.V1.b();
            if (chatFull != null) {
                long j = wec.h(this.a).n;
                int size = chatFull.participants.participants.size();
                for (int i = 0; i < size; i++) {
                    TLRPC.ChatParticipant chatParticipant = chatFull.participants.participants.get(i);
                    long j2 = chatParticipant.user_id;
                    if (j2 != j && ((ik6Var = this.Y1) == null || ik6Var.h(j2) < 0)) {
                        TLRPC.User X1 = ef7.s1(this.a).X1(Long.valueOf(chatParticipant.user_id));
                        if (!jfc.z(X1) && !X1.bot) {
                            arrayList.add(chatParticipant);
                            ik6Var2.k(chatParticipant.user_id, chatParticipant);
                        }
                    }
                }
                if (arrayList.isEmpty()) {
                    this.b2 = true;
                    N0();
                }
            }
            P0();
            qa9 qa9Var = this.p1;
            if (qa9Var != null) {
                qa9Var.f();
                return;
            }
            return;
        }
        this.W1 = true;
        u6b u6bVar = this.t1;
        if (u6bVar != null) {
            u6bVar.e(true, false);
        }
        qa9 qa9Var2 = this.p1;
        if (qa9Var2 != null) {
            qa9Var2.f();
        }
        TLRPC.TL_channels_getParticipants tL_channels_getParticipants = new TLRPC.TL_channels_getParticipants();
        tL_channels_getParticipants.channel = ef7.i1(chat);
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
        ConnectionsManager.getInstance(this.a).sendRequest(tL_channels_getParticipants, new yw3(this, tL_channels_getParticipants, (byte) 11));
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
        if (gd2.t0(chat) || gd2.y(3, chat)) {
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
