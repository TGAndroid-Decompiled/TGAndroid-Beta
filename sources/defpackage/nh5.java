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
public final class nh5 extends yhc {
    public final mh5 J1;
    public int K1;
    public final TLRPC.Chat L1;
    public final TLRPC.ChatFull M1;
    public final ArrayList N1;
    public final ArrayList O1;
    public boolean P1;
    public final bm6 Q1;
    public final bm6 R1;
    public boolean S1;
    public boolean T1;
    public final bm6 U1;
    public final HashSet V1;
    public ja5 W1;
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

    public nh5(Context context, int i, TLRPC.Chat chat, TLRPC.ChatFull chatFull, bm6 bm6Var, HashSet hashSet) {
        super(i, null, context);
        this.N1 = new ArrayList();
        this.O1 = new ArrayList();
        this.Q1 = new bm6();
        this.R1 = new bm6();
        this.o0 = (byte) 75;
        this.L1 = chat;
        this.M1 = chatFull;
        this.U1 = bm6Var;
        this.V1 = hashSet;
        this.j1.setOnItemClickListener(new vj4(this, (byte) 5));
        mh5 mh5Var = new mh5(this, context);
        this.J1 = mh5Var;
        this.k1 = mh5Var;
        s1a s1aVar = this.j1;
        jh5 jh5Var = new jh5(this, context);
        this.l1 = jh5Var;
        s1aVar.setAdapter(jh5Var);
        if (!this.S1) {
            this.P1 = false;
            I0();
        }
        J0();
        C0(0.0f);
    }

    @Override
    public final void B0(String str) {
        mh5 mh5Var = this.J1;
        c1a c1aVar = mh5Var.d;
        nh5 nh5Var = mh5Var.x;
        kh5 kh5Var = mh5Var.e;
        if (kh5Var != null) {
            pl.r(kh5Var);
            mh5Var.e = null;
        }
        c1aVar.f(null, null);
        TLRPC.Chat chat = nh5Var.L1;
        s1a s1aVar = nh5Var.j1;
        c1aVar.g(null, true, false, true, false, chat.id, false, 2, -1);
        if (!TextUtils.isEmpty(str)) {
            nh5Var.p1.e(true, true);
            s1aVar.X1 = false;
            s1aVar.Y1 = false;
            mh5Var.f();
            s1aVar.X1 = true;
            s1aVar.Y1 = false;
            mh5Var.h = true;
            int i = mh5Var.n + 1;
            mh5Var.n = i;
            kh5 kh5Var2 = new kh5(mh5Var, str, i, (byte) 0);
            mh5Var.e = kh5Var2;
            pl.f3(kh5Var2, 300L);
            sc9 adapter = s1aVar.getAdapter();
            lc9 lc9Var = nh5Var.k1;
            if (adapter != lc9Var) {
                s1aVar.setAdapter(lc9Var);
                return;
            }
            return;
        }
        mh5Var.n = -1;
    }

    @Override
    public final void F0() {
        this.y1 = wtb.Gh;
        this.z1 = wtb.Vg;
        this.A1 = wtb.Wg;
        this.B1 = wtb.kh;
        this.C1 = wtb.eh;
        this.D1 = wtb.fh;
        this.E1 = wtb.ch;
        this.F1 = wtb.ih;
        this.G1 = wtb.dh;
    }

    public final void H0() {
        if (!this.X1) {
            return;
        }
        ArrayList arrayList = jx2.r(this.a).f0;
        ArrayList arrayList2 = this.O1;
        arrayList2.addAll(arrayList);
        long j = ygc.h(this.a).n;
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
        Collections.sort(arrayList2, new kw2(ah7.s1(this.a), ConnectionsManager.getInstance(this.a).getCurrentTime(), (byte) 2));
    }

    public final void I0() {
        bm6 bm6Var;
        TLRPC.Chat chat = this.L1;
        boolean T = oe2.T(chat);
        TLRPC.ChatFull chatFull = this.M1;
        if (!T) {
            this.S1 = false;
            ArrayList arrayList = this.N1;
            arrayList.clear();
            this.O1.clear();
            bm6 bm6Var2 = this.Q1;
            bm6Var2.b();
            this.R1.b();
            if (chatFull != null) {
                long j = ygc.h(this.a).n;
                int size = chatFull.participants.participants.size();
                for (int i = 0; i < size; i++) {
                    TLRPC.ChatParticipant chatParticipant = chatFull.participants.participants.get(i);
                    long j2 = chatParticipant.user_id;
                    if (j2 != j && ((bm6Var = this.U1) == null || bm6Var.h(j2) < 0)) {
                        TLRPC.User X1 = ah7.s1(this.a).X1(Long.valueOf(chatParticipant.user_id));
                        if (!mhc.z(X1) && !X1.bot) {
                            arrayList.add(chatParticipant);
                            bm6Var2.k(chatParticipant.user_id, chatParticipant);
                        }
                    }
                }
                if (arrayList.isEmpty()) {
                    this.X1 = true;
                    H0();
                }
            }
            J0();
            lc9 lc9Var = this.l1;
            if (lc9Var != null) {
                lc9Var.f();
                return;
            }
            return;
        }
        this.S1 = true;
        t8b t8bVar = this.p1;
        if (t8bVar != null) {
            t8bVar.e(true, false);
        }
        lc9 lc9Var2 = this.l1;
        if (lc9Var2 != null) {
            lc9Var2.f();
        }
        TLRPC.TL_channels_getParticipants tL_channels_getParticipants = new TLRPC.TL_channels_getParticipants();
        tL_channels_getParticipants.channel = ah7.i1(chat);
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
        ConnectionsManager.getInstance(this.a).sendRequest(tL_channels_getParticipants, new qy3(this, tL_channels_getParticipants, (byte) 11));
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
        if (oe2.t0(chat) || oe2.y(3, chat)) {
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
        fd5 fd5Var = this.W1.a;
        if (!fd5Var.m2) {
            if (motionEvent.getX() > l7Var.getLeft() && motionEvent.getX() < l7Var.getRight() && motionEvent.getY() > l7Var.getTop() && motionEvent.getY() < l7Var.getBottom()) {
                fd5Var.f1(fd5Var.u3, null, l7Var, true);
            } else {
                fd5Var.f1(fd5Var.u3, null, l7Var, false);
            }
        }
    }
}
