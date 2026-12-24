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
import org.telegram.tlgen.TLMethod_channels_getParticipants;
public final class dq5 extends rxc {
    public final cq5 M1;
    public int N1;
    public final TLRPC.Chat O1;
    public final TLRPC.ChatFull P1;
    public final ArrayList Q1;
    public final ArrayList R1;
    public boolean S1;
    public final mv6 T1;
    public final mv6 U1;
    public boolean V1;
    public boolean W1;
    public final mv6 X1;
    public final HashSet Y1;
    public cj5 Z1;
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

    public dq5(Context context, int i, TLRPC.Chat chat, TLRPC.ChatFull chatFull, mv6 mv6Var, HashSet hashSet) {
        super(i, null, context);
        this.Q1 = new ArrayList();
        this.R1 = new ArrayList();
        this.T1 = new mv6();
        this.U1 = new mv6();
        this.r0 = (byte) 75;
        this.O1 = chat;
        this.P1 = chatFull;
        this.X1 = mv6Var;
        this.Y1 = hashSet;
        this.m1.setOnItemClickListener(new ep4(this, (byte) 7));
        cq5 cq5Var = new cq5(this, context);
        this.M1 = cq5Var;
        this.n1 = cq5Var;
        bea beaVar = this.m1;
        zp5 zp5Var = new zp5(this, context);
        this.o1 = zp5Var;
        beaVar.setAdapter(zp5Var);
        if (!this.V1) {
            this.S1 = false;
            J0();
        }
        K0();
        D0(0.0f);
    }

    @Override
    public final void A0(MotionEvent motionEvent, n7 n7Var) {
        yl5 yl5Var = this.Z1.a;
        if (!yl5Var.p2) {
            if (motionEvent.getX() > n7Var.getLeft() && motionEvent.getX() < n7Var.getRight() && motionEvent.getY() > n7Var.getTop() && motionEvent.getY() < n7Var.getBottom()) {
                yl5Var.g1(yl5Var.x3, null, n7Var, true);
            } else {
                yl5Var.g1(yl5Var.x3, null, n7Var, false);
            }
        }
    }

    @Override
    public final void C0(String str) {
        cq5 cq5Var = this.M1;
        wda wdaVar = cq5Var.d;
        dq5 dq5Var = cq5Var.x;
        aq5 aq5Var = cq5Var.e;
        if (aq5Var != null) {
            cn.r(aq5Var);
            cq5Var.e = null;
        }
        wdaVar.f(null, null);
        TLRPC.Chat chat = dq5Var.O1;
        bea beaVar = dq5Var.m1;
        wdaVar.g(null, true, false, true, false, chat.id, false, 2, -1);
        if (!TextUtils.isEmpty(str)) {
            dq5Var.s1.e(true, true);
            beaVar.a2 = false;
            beaVar.b2 = false;
            cq5Var.f();
            beaVar.a2 = true;
            beaVar.b2 = false;
            cq5Var.h = true;
            int i = cq5Var.n + 1;
            cq5Var.n = i;
            aq5 aq5Var2 = new aq5(cq5Var, str, i, (byte) 0);
            cq5Var.e = aq5Var2;
            cn.h3(aq5Var2, 300L);
            zo9 adapter = beaVar.getAdapter();
            to9 to9Var = dq5Var.n1;
            if (adapter != to9Var) {
                beaVar.setAdapter(to9Var);
                return;
            }
            return;
        }
        cq5Var.n = -1;
    }

    @Override
    public final void G0() {
        this.B1 = l8c.yh;
        this.C1 = l8c.Ng;
        this.D1 = l8c.Og;
        this.E1 = l8c.ch;
        this.F1 = l8c.Wg;
        this.G1 = l8c.Xg;
        this.H1 = l8c.Ug;
        this.I1 = l8c.ah;
        this.J1 = l8c.Vg;
    }

    public final void I0() {
        if (!this.a2) {
            return;
        }
        ArrayList arrayList = j03.r(this.a).i0;
        ArrayList arrayList2 = this.R1;
        arrayList2.addAll(arrayList);
        long j = hwc.h(this.a).n;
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
        Collections.sort(arrayList2, new lz2(pq7.v1(this.a), ConnectionsManager.getInstance(this.a).getCurrentTime(), (byte) 2));
    }

    public final void J0() {
        mv6 mv6Var;
        TLRPC.Chat chat = this.O1;
        boolean T = hh2.T(chat);
        TLRPC.ChatFull chatFull = this.P1;
        if (!T) {
            this.V1 = false;
            ArrayList arrayList = this.Q1;
            arrayList.clear();
            this.R1.clear();
            mv6 mv6Var2 = this.T1;
            mv6Var2.b();
            this.U1.b();
            if (chatFull != null) {
                long j = hwc.h(this.a).n;
                int size = chatFull.participants.participants.size();
                for (int i = 0; i < size; i++) {
                    TLRPC.ChatParticipant chatParticipant = chatFull.participants.participants.get(i);
                    long j2 = chatParticipant.user_id;
                    if (j2 != j && ((mv6Var = this.X1) == null || mv6Var.h(j2) < 0)) {
                        TLRPC.User a2 = pq7.v1(this.a).a2(Long.valueOf(chatParticipant.user_id));
                        if (!uwc.z(a2) && !a2.bot) {
                            arrayList.add(chatParticipant);
                            mv6Var2.k(chatParticipant.user_id, chatParticipant);
                        }
                    }
                }
                if (arrayList.isEmpty()) {
                    this.a2 = true;
                    I0();
                }
            }
            K0();
            to9 to9Var = this.o1;
            if (to9Var != null) {
                to9Var.f();
                return;
            }
            return;
        }
        this.V1 = true;
        omb ombVar = this.s1;
        if (ombVar != null) {
            ombVar.e(true, false);
        }
        to9 to9Var2 = this.o1;
        if (to9Var2 != null) {
            to9Var2.f();
        }
        TLMethod_channels_getParticipants tLMethod_channels_getParticipants = new TLMethod_channels_getParticipants();
        tLMethod_channels_getParticipants.channel = pq7.j1(chat);
        if (chatFull != null && chatFull.participants_count <= 200) {
            tLMethod_channels_getParticipants.filter = new TLRPC.TL_channelParticipantsRecent();
        } else if (!this.S1) {
            this.N1 = 2;
            tLMethod_channels_getParticipants.filter = new TLRPC.TL_channelParticipantsContacts();
            this.S1 = true;
            J0();
        } else {
            tLMethod_channels_getParticipants.filter = new TLRPC.TL_channelParticipantsRecent();
        }
        tLMethod_channels_getParticipants.filter.q = "";
        tLMethod_channels_getParticipants.offset = 0;
        tLMethod_channels_getParticipants.limit = 200;
        ConnectionsManager.getInstance(this.a).sendRequest(tLMethod_channels_getParticipants, new q34(this, tLMethod_channels_getParticipants, (byte) 12));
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
        if (hh2.t0(chat) || hh2.y(3, chat)) {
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
