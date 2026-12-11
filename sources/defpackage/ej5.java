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
public final class ej5 extends ekc {
    public final dj5 J1;
    public int K1;
    public final TLRPC.Chat L1;
    public final TLRPC.ChatFull M1;
    public final ArrayList N1;
    public final ArrayList O1;
    public boolean P1;
    public final vn6 Q1;
    public final vn6 R1;
    public boolean S1;
    public boolean T1;
    public final vn6 U1;
    public final HashSet V1;
    public cc5 W1;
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

    public ej5(Context context, int i, TLRPC.Chat chat, TLRPC.ChatFull chatFull, vn6 vn6Var, HashSet hashSet) {
        super(i, null, context);
        this.N1 = new ArrayList();
        this.O1 = new ArrayList();
        this.Q1 = new vn6();
        this.R1 = new vn6();
        this.o0 = (byte) 75;
        this.L1 = chat;
        this.M1 = chatFull;
        this.U1 = vn6Var;
        this.V1 = hashSet;
        this.j1.setOnItemClickListener(new lk4(this, (byte) 6));
        dj5 dj5Var = new dj5(this, context);
        this.J1 = dj5Var;
        this.k1 = dj5Var;
        k3a k3aVar = this.j1;
        aj5 aj5Var = new aj5(this, context);
        this.l1 = aj5Var;
        k3aVar.setAdapter(aj5Var);
        if (!this.S1) {
            this.P1 = false;
            I0();
        }
        J0();
        C0(0.0f);
    }

    @Override
    public final void B0(String str) {
        dj5 dj5Var = this.J1;
        g3a g3aVar = dj5Var.d;
        ej5 ej5Var = dj5Var.x;
        bj5 bj5Var = dj5Var.e;
        if (bj5Var != null) {
            am.r(bj5Var);
            dj5Var.e = null;
        }
        g3aVar.f(null, null);
        TLRPC.Chat chat = ej5Var.L1;
        k3a k3aVar = ej5Var.j1;
        g3aVar.g(null, true, false, true, false, chat.id, false, 2, -1);
        if (!TextUtils.isEmpty(str)) {
            ej5Var.p1.e(true, true);
            k3aVar.X1 = false;
            k3aVar.Y1 = false;
            dj5Var.f();
            k3aVar.X1 = true;
            k3aVar.Y1 = false;
            dj5Var.h = true;
            int i = dj5Var.n + 1;
            dj5Var.n = i;
            bj5 bj5Var2 = new bj5(dj5Var, str, i, (byte) 0);
            dj5Var.e = bj5Var2;
            am.g3(bj5Var2, 300L);
            df9 adapter = k3aVar.getAdapter();
            xe9 xe9Var = ej5Var.k1;
            if (adapter != xe9Var) {
                k3aVar.setAdapter(xe9Var);
                return;
            }
            return;
        }
        dj5Var.n = -1;
    }

    @Override
    public final void F0() {
        this.y1 = jwb.Eh;
        this.z1 = jwb.Tg;
        this.A1 = jwb.Ug;
        this.B1 = jwb.ih;
        this.C1 = jwb.ch;
        this.D1 = jwb.dh;
        this.E1 = jwb.ah;
        this.F1 = jwb.gh;
        this.G1 = jwb.bh;
    }

    public final void H0() {
        if (!this.X1) {
            return;
        }
        ArrayList arrayList = px2.r(this.a).f0;
        ArrayList arrayList2 = this.O1;
        arrayList2.addAll(arrayList);
        long j = djc.h(this.a).n;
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
        Collections.sort(arrayList2, new rw2(li7.s1(this.a), ConnectionsManager.getInstance(this.a).getCurrentTime(), (byte) 2));
    }

    public final void I0() {
        vn6 vn6Var;
        TLRPC.Chat chat = this.L1;
        boolean T = ve2.T(chat);
        TLRPC.ChatFull chatFull = this.M1;
        if (!T) {
            this.S1 = false;
            ArrayList arrayList = this.N1;
            arrayList.clear();
            this.O1.clear();
            vn6 vn6Var2 = this.Q1;
            vn6Var2.b();
            this.R1.b();
            if (chatFull != null) {
                long j = djc.h(this.a).n;
                int size = chatFull.participants.participants.size();
                for (int i = 0; i < size; i++) {
                    TLRPC.ChatParticipant chatParticipant = chatFull.participants.participants.get(i);
                    long j2 = chatParticipant.user_id;
                    if (j2 != j && ((vn6Var = this.U1) == null || vn6Var.h(j2) < 0)) {
                        TLRPC.User X1 = li7.s1(this.a).X1(Long.valueOf(chatParticipant.user_id));
                        if (!rjc.z(X1) && !X1.bot) {
                            arrayList.add(chatParticipant);
                            vn6Var2.k(chatParticipant.user_id, chatParticipant);
                        }
                    }
                }
                if (arrayList.isEmpty()) {
                    this.X1 = true;
                    H0();
                }
            }
            J0();
            xe9 xe9Var = this.l1;
            if (xe9Var != null) {
                xe9Var.f();
                return;
            }
            return;
        }
        this.S1 = true;
        gbb gbbVar = this.p1;
        if (gbbVar != null) {
            gbbVar.e(true, false);
        }
        xe9 xe9Var2 = this.l1;
        if (xe9Var2 != null) {
            xe9Var2.f();
        }
        TLRPC.TL_channels_getParticipants tL_channels_getParticipants = new TLRPC.TL_channels_getParticipants();
        tL_channels_getParticipants.channel = li7.i1(chat);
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
        ConnectionsManager.getInstance(this.a).sendRequest(tL_channels_getParticipants, new xy3(this, tL_channels_getParticipants, (byte) 11));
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
        if (ve2.t0(chat) || ve2.y(3, chat)) {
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
        xe5 xe5Var = this.W1.a;
        if (!xe5Var.m2) {
            if (motionEvent.getX() > n7Var.getLeft() && motionEvent.getX() < n7Var.getRight() && motionEvent.getY() > n7Var.getTop() && motionEvent.getY() < n7Var.getBottom()) {
                xe5Var.f1(xe5Var.u3, null, n7Var, true);
            } else {
                xe5Var.f1(xe5Var.u3, null, n7Var, false);
            }
        }
    }
}
