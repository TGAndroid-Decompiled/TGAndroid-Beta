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
public final class sg5 extends ahc {
    public final rg5 J1;
    public int K1;
    public final TLRPC.Chat L1;
    public final TLRPC.ChatFull M1;
    public final ArrayList N1;
    public final ArrayList O1;
    public boolean P1;
    public final gl6 Q1;
    public final gl6 R1;
    public boolean S1;
    public boolean T1;
    public final gl6 U1;
    public final HashSet V1;
    public o95 W1;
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

    public sg5(Context context, int i, TLRPC.Chat chat, TLRPC.ChatFull chatFull, gl6 gl6Var, HashSet hashSet) {
        super(i, null, context);
        this.N1 = new ArrayList();
        this.O1 = new ArrayList();
        this.Q1 = new gl6();
        this.R1 = new gl6();
        this.o0 = (byte) 75;
        this.L1 = chat;
        this.M1 = chatFull;
        this.U1 = gl6Var;
        this.V1 = hashSet;
        this.j1.setOnItemClickListener(new bj4(this, (byte) 5));
        rg5 rg5Var = new rg5(this, context);
        this.J1 = rg5Var;
        this.k1 = rg5Var;
        b1a b1aVar = this.j1;
        og5 og5Var = new og5(this, context);
        this.l1 = og5Var;
        b1aVar.setAdapter(og5Var);
        if (!this.S1) {
            this.P1 = false;
            I0();
        }
        J0();
        C0(0.0f);
    }

    @Override
    public final void B0(String str) {
        rg5 rg5Var = this.J1;
        l0a l0aVar = rg5Var.d;
        sg5 sg5Var = rg5Var.x;
        pg5 pg5Var = rg5Var.e;
        if (pg5Var != null) {
            gl.r(pg5Var);
            rg5Var.e = null;
        }
        l0aVar.f(null, null);
        TLRPC.Chat chat = sg5Var.L1;
        b1a b1aVar = sg5Var.j1;
        l0aVar.g(null, true, false, true, false, chat.id, false, 2, -1);
        if (!TextUtils.isEmpty(str)) {
            sg5Var.p1.e(true, true);
            b1aVar.X1 = false;
            b1aVar.Y1 = false;
            rg5Var.f();
            b1aVar.X1 = true;
            b1aVar.Y1 = false;
            rg5Var.h = true;
            int i = rg5Var.n + 1;
            rg5Var.n = i;
            pg5 pg5Var2 = new pg5(rg5Var, str, i, (byte) 0);
            rg5Var.e = pg5Var2;
            gl.e3(pg5Var2, 300L);
            bc9 adapter = b1aVar.getAdapter();
            sb9 sb9Var = sg5Var.k1;
            if (adapter != sb9Var) {
                b1aVar.setAdapter(sb9Var);
                return;
            }
            return;
        }
        rg5Var.n = -1;
    }

    @Override
    public final void F0() {
        this.y1 = ctb.Gh;
        this.z1 = ctb.Vg;
        this.A1 = ctb.Wg;
        this.B1 = ctb.kh;
        this.C1 = ctb.eh;
        this.D1 = ctb.fh;
        this.E1 = ctb.ch;
        this.F1 = ctb.ih;
        this.G1 = ctb.dh;
    }

    public final void H0() {
        if (!this.X1) {
            return;
        }
        ArrayList arrayList = pw2.r(this.a).f0;
        ArrayList arrayList2 = this.O1;
        arrayList2.addAll(arrayList);
        long j = bgc.h(this.a).n;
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
        gl6 gl6Var;
        TLRPC.Chat chat = this.L1;
        boolean T = ae2.T(chat);
        TLRPC.ChatFull chatFull = this.M1;
        if (!T) {
            this.S1 = false;
            ArrayList arrayList = this.N1;
            arrayList.clear();
            this.O1.clear();
            gl6 gl6Var2 = this.Q1;
            gl6Var2.b();
            this.R1.b();
            if (chatFull != null) {
                long j = bgc.h(this.a).n;
                int size = chatFull.participants.participants.size();
                for (int i = 0; i < size; i++) {
                    TLRPC.ChatParticipant chatParticipant = chatFull.participants.participants.get(i);
                    long j2 = chatParticipant.user_id;
                    if (j2 != j && ((gl6Var = this.U1) == null || gl6Var.h(j2) < 0)) {
                        TLRPC.User X1 = fg7.s1(this.a).X1(Long.valueOf(chatParticipant.user_id));
                        if (!ogc.z(X1) && !X1.bot) {
                            arrayList.add(chatParticipant);
                            gl6Var2.k(chatParticipant.user_id, chatParticipant);
                        }
                    }
                }
                if (arrayList.isEmpty()) {
                    this.X1 = true;
                    H0();
                }
            }
            J0();
            sb9 sb9Var = this.l1;
            if (sb9Var != null) {
                sb9Var.f();
                return;
            }
            return;
        }
        this.S1 = true;
        z7b z7bVar = this.p1;
        if (z7bVar != null) {
            z7bVar.e(true, false);
        }
        sb9 sb9Var2 = this.l1;
        if (sb9Var2 != null) {
            sb9Var2.f();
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
        ConnectionsManager.getInstance(this.a).sendRequest(tL_channels_getParticipants, new wx3(this, tL_channels_getParticipants, (byte) 11));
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
