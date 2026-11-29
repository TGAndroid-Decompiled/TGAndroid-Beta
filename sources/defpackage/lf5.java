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
public final class lf5 extends zec {
    public final kf5 N1;
    public int O1;
    public final TLRPC.Chat P1;
    public final TLRPC.ChatFull Q1;
    public final ArrayList R1;
    public final ArrayList S1;
    public boolean T1;
    public final zj6 U1;
    public final zj6 V1;
    public boolean W1;
    public boolean X1;
    public final zj6 Y1;
    public final HashSet Z1;
    public h85 a2;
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

    public lf5(Context context, int i, TLRPC.Chat chat, TLRPC.ChatFull chatFull, zj6 zj6Var, HashSet hashSet) {
        super(i, null, context);
        this.R1 = new ArrayList();
        this.S1 = new ArrayList();
        this.U1 = new zj6();
        this.V1 = new zj6();
        this.q0 = (byte) 75;
        this.P1 = chat;
        this.Q1 = chatFull;
        this.Y1 = zj6Var;
        this.Z1 = hashSet;
        this.n1.setOnItemClickListener(new mh4(this, (byte) 6));
        kf5 kf5Var = new kf5(this, context);
        this.N1 = kf5Var;
        this.o1 = kf5Var;
        az9 az9Var = this.n1;
        hf5 hf5Var = new hf5(this, context);
        this.p1 = hf5Var;
        az9Var.setAdapter(hf5Var);
        if (!this.W1) {
            this.T1 = false;
            O0();
        }
        P0();
        I0(0.0f);
    }

    @Override
    public final void F0(MotionEvent motionEvent, l7 l7Var) {
        db5 db5Var = this.a2.a;
        if (!db5Var.q2) {
            if (motionEvent.getX() > l7Var.getLeft() && motionEvent.getX() < l7Var.getRight() && motionEvent.getY() > l7Var.getTop() && motionEvent.getY() < l7Var.getBottom()) {
                db5Var.l1(db5Var.y3, null, l7Var, true);
            } else {
                db5Var.l1(db5Var.y3, null, l7Var, false);
            }
        }
    }

    @Override
    public final void H0(String str) {
        kf5 kf5Var = this.N1;
        ky9 ky9Var = kf5Var.d;
        lf5 lf5Var = kf5Var.x;
        if5 if5Var = kf5Var.e;
        if (if5Var != null) {
            hm.r(if5Var);
            kf5Var.e = null;
        }
        ky9Var.f(null, null);
        TLRPC.Chat chat = lf5Var.P1;
        az9 az9Var = lf5Var.n1;
        ky9Var.g(null, true, false, true, false, chat.id, false, 2, -1);
        if (!TextUtils.isEmpty(str)) {
            lf5Var.t1.e(true, true);
            az9Var.X1 = false;
            az9Var.Y1 = false;
            kf5Var.f();
            az9Var.X1 = true;
            az9Var.Y1 = false;
            kf5Var.h = true;
            int i = kf5Var.n + 1;
            kf5Var.n = i;
            if5 if5Var2 = new if5(kf5Var, str, i, (byte) 0);
            kf5Var.e = if5Var2;
            hm.d3(if5Var2, 300L);
            aa9 adapter = az9Var.getAdapter();
            t99 t99Var = lf5Var.o1;
            if (adapter != t99Var) {
                az9Var.setAdapter(t99Var);
                return;
            }
            return;
        }
        kf5Var.n = -1;
    }

    @Override
    public final void L0() {
        this.C1 = brb.Gh;
        this.D1 = brb.Vg;
        this.E1 = brb.Wg;
        this.F1 = brb.kh;
        this.G1 = brb.eh;
        this.H1 = brb.fh;
        this.I1 = brb.ch;
        this.J1 = brb.ih;
        this.K1 = brb.dh;
    }

    public final void N0() {
        if (!this.b2) {
            return;
        }
        ArrayList arrayList = rw2.r(this.a).f0;
        ArrayList arrayList2 = this.S1;
        arrayList2.addAll(arrayList);
        long j = aec.h(this.a).n;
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
        Collections.sort(arrayList2, new sv2(ye7.t1(this.a), ConnectionsManager.getInstance(this.a).getCurrentTime(), (byte) 2));
    }

    public final void O0() {
        zj6 zj6Var;
        TLRPC.Chat chat = this.P1;
        boolean T = de2.T(chat);
        TLRPC.ChatFull chatFull = this.Q1;
        if (!T) {
            this.W1 = false;
            ArrayList arrayList = this.R1;
            arrayList.clear();
            this.S1.clear();
            zj6 zj6Var2 = this.U1;
            zj6Var2.b();
            this.V1.b();
            if (chatFull != null) {
                long j = aec.h(this.a).n;
                int size = chatFull.participants.participants.size();
                for (int i = 0; i < size; i++) {
                    TLRPC.ChatParticipant chatParticipant = chatFull.participants.participants.get(i);
                    long j2 = chatParticipant.user_id;
                    if (j2 != j && ((zj6Var = this.Y1) == null || zj6Var.h(j2) < 0)) {
                        TLRPC.User Y1 = ye7.t1(this.a).Y1(Long.valueOf(chatParticipant.user_id));
                        if (!nec.z(Y1) && !Y1.bot) {
                            arrayList.add(chatParticipant);
                            zj6Var2.k(chatParticipant.user_id, chatParticipant);
                        }
                    }
                }
                if (arrayList.isEmpty()) {
                    this.b2 = true;
                    N0();
                }
            }
            P0();
            t99 t99Var = this.p1;
            if (t99Var != null) {
                t99Var.f();
                return;
            }
            return;
        }
        this.W1 = true;
        v5b v5bVar = this.t1;
        if (v5bVar != null) {
            v5bVar.e(true, false);
        }
        t99 t99Var2 = this.p1;
        if (t99Var2 != null) {
            t99Var2.f();
        }
        TLRPC.TL_channels_getParticipants tL_channels_getParticipants = new TLRPC.TL_channels_getParticipants();
        tL_channels_getParticipants.channel = ye7.j1(chat);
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
        ConnectionsManager.getInstance(this.a).sendRequest(tL_channels_getParticipants, new sx3(this, tL_channels_getParticipants, (byte) 11));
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
        if (de2.t0(chat) || de2.y(3, chat)) {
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
