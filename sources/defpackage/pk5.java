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
public final class pk5 extends jpc {
    public final ok5 J1;
    public int K1;
    public final TLRPC.Chat L1;
    public final TLRPC.ChatFull M1;
    public final ArrayList N1;
    public final ArrayList O1;
    public boolean P1;
    public final kp6 Q1;
    public final kp6 R1;
    public boolean S1;
    public boolean T1;
    public final kp6 U1;
    public final HashSet V1;
    public md5 W1;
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

    public pk5(Context context, int i, TLRPC.Chat chat, TLRPC.ChatFull chatFull, kp6 kp6Var, HashSet hashSet) {
        super(i, null, context);
        this.N1 = new ArrayList();
        this.O1 = new ArrayList();
        this.Q1 = new kp6();
        this.R1 = new kp6();
        this.o0 = (byte) 75;
        this.L1 = chat;
        this.M1 = chatFull;
        this.U1 = kp6Var;
        this.V1 = hashSet;
        this.j1.setOnItemClickListener(new wk4(this, (byte) 6));
        ok5 ok5Var = new ok5(this, context);
        this.J1 = ok5Var;
        this.k1 = ok5Var;
        r6a r6aVar = this.j1;
        lk5 lk5Var = new lk5(this, context);
        this.l1 = lk5Var;
        r6aVar.setAdapter(lk5Var);
        if (!this.S1) {
            this.P1 = false;
            J0();
        }
        K0();
        D0(0.0f);
    }

    @Override
    public final void A0(MotionEvent motionEvent, n7 n7Var) {
        jg5 jg5Var = this.W1.a;
        if (!jg5Var.m2) {
            if (motionEvent.getX() > n7Var.getLeft() && motionEvent.getX() < n7Var.getRight() && motionEvent.getY() > n7Var.getTop() && motionEvent.getY() < n7Var.getBottom()) {
                jg5Var.g1(jg5Var.u3, null, n7Var, true);
            } else {
                jg5Var.g1(jg5Var.u3, null, n7Var, false);
            }
        }
    }

    @Override
    public final void C0(String str) {
        ok5 ok5Var = this.J1;
        m6a m6aVar = ok5Var.d;
        pk5 pk5Var = ok5Var.x;
        mk5 mk5Var = ok5Var.e;
        if (mk5Var != null) {
            bm.r(mk5Var);
            ok5Var.e = null;
        }
        m6aVar.f(null, null);
        TLRPC.Chat chat = pk5Var.L1;
        r6a r6aVar = pk5Var.j1;
        m6aVar.g(null, true, false, true, false, chat.id, false, 2, -1);
        if (!TextUtils.isEmpty(str)) {
            pk5Var.p1.e(true, true);
            r6aVar.X1 = false;
            r6aVar.Y1 = false;
            ok5Var.f();
            r6aVar.X1 = true;
            r6aVar.Y1 = false;
            ok5Var.h = true;
            int i = ok5Var.n + 1;
            ok5Var.n = i;
            mk5 mk5Var2 = new mk5(ok5Var, str, i, (byte) 0);
            ok5Var.e = mk5Var2;
            bm.h3(mk5Var2, 300L);
            gi9 adapter = r6aVar.getAdapter();
            ai9 ai9Var = pk5Var.k1;
            if (adapter != ai9Var) {
                r6aVar.setAdapter(ai9Var);
                return;
            }
            return;
        }
        ok5Var.n = -1;
    }

    @Override
    public final void G0() {
        this.y1 = p0c.yh;
        this.z1 = p0c.Ng;
        this.A1 = p0c.Og;
        this.B1 = p0c.ch;
        this.C1 = p0c.Wg;
        this.D1 = p0c.Xg;
        this.E1 = p0c.Ug;
        this.F1 = p0c.ah;
        this.G1 = p0c.Vg;
    }

    public final void I0() {
        if (!this.X1) {
            return;
        }
        ArrayList arrayList = yx2.r(this.a).f0;
        ArrayList arrayList2 = this.O1;
        arrayList2.addAll(arrayList);
        long j = znc.h(this.a).n;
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
        Collections.sort(arrayList2, new bx2(pk7.u1(this.a), ConnectionsManager.getInstance(this.a).getCurrentTime(), (byte) 2));
    }

    public final void J0() {
        kp6 kp6Var;
        TLRPC.Chat chat = this.L1;
        boolean T = bf2.T(chat);
        TLRPC.ChatFull chatFull = this.M1;
        if (!T) {
            this.S1 = false;
            ArrayList arrayList = this.N1;
            arrayList.clear();
            this.O1.clear();
            kp6 kp6Var2 = this.Q1;
            kp6Var2.b();
            this.R1.b();
            if (chatFull != null) {
                long j = znc.h(this.a).n;
                int size = chatFull.participants.participants.size();
                for (int i = 0; i < size; i++) {
                    TLRPC.ChatParticipant chatParticipant = chatFull.participants.participants.get(i);
                    long j2 = chatParticipant.user_id;
                    if (j2 != j && ((kp6Var = this.U1) == null || kp6Var.h(j2) < 0)) {
                        TLRPC.User Z1 = pk7.u1(this.a).Z1(Long.valueOf(chatParticipant.user_id));
                        if (!moc.z(Z1) && !Z1.bot) {
                            arrayList.add(chatParticipant);
                            kp6Var2.k(chatParticipant.user_id, chatParticipant);
                        }
                    }
                }
                if (arrayList.isEmpty()) {
                    this.X1 = true;
                    I0();
                }
            }
            K0();
            ai9 ai9Var = this.l1;
            if (ai9Var != null) {
                ai9Var.f();
                return;
            }
            return;
        }
        this.S1 = true;
        teb tebVar = this.p1;
        if (tebVar != null) {
            tebVar.e(true, false);
        }
        ai9 ai9Var2 = this.l1;
        if (ai9Var2 != null) {
            ai9Var2.f();
        }
        TLMethod_channels_getParticipants tLMethod_channels_getParticipants = new TLMethod_channels_getParticipants();
        tLMethod_channels_getParticipants.channel = pk7.i1(chat);
        if (chatFull != null && chatFull.participants_count <= 200) {
            tLMethod_channels_getParticipants.filter = new TLRPC.TL_channelParticipantsRecent();
        } else if (!this.P1) {
            this.K1 = 2;
            tLMethod_channels_getParticipants.filter = new TLRPC.TL_channelParticipantsContacts();
            this.P1 = true;
            J0();
        } else {
            tLMethod_channels_getParticipants.filter = new TLRPC.TL_channelParticipantsRecent();
        }
        tLMethod_channels_getParticipants.filter.q = "";
        tLMethod_channels_getParticipants.offset = 0;
        tLMethod_channels_getParticipants.limit = 200;
        ConnectionsManager.getInstance(this.a).sendRequest(tLMethod_channels_getParticipants, new oz3(this, tLMethod_channels_getParticipants, (byte) 12));
    }

    public final void K0() {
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
        if (bf2.t0(chat) || bf2.y(3, chat)) {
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
}
