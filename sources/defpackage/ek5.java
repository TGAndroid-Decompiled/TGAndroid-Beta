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
public final class ek5 extends jmc {
    public final dk5 J1;
    public int K1;
    public final TLRPC.Chat L1;
    public final TLRPC.ChatFull M1;
    public final ArrayList N1;
    public final ArrayList O1;
    public boolean P1;
    public final wo6 Q1;
    public final wo6 R1;
    public boolean S1;
    public boolean T1;
    public final wo6 U1;
    public final HashSet V1;
    public cd5 W1;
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

    public ek5(Context context, int i, TLRPC.Chat chat, TLRPC.ChatFull chatFull, wo6 wo6Var, HashSet hashSet) {
        super(i, null, context);
        this.N1 = new ArrayList();
        this.O1 = new ArrayList();
        this.Q1 = new wo6();
        this.R1 = new wo6();
        this.o0 = (byte) 75;
        this.L1 = chat;
        this.M1 = chatFull;
        this.U1 = wo6Var;
        this.V1 = hashSet;
        this.j1.setOnItemClickListener(new al4(this, (byte) 6));
        dk5 dk5Var = new dk5(this, context);
        this.J1 = dk5Var;
        this.k1 = dk5Var;
        zc9 zc9Var = this.j1;
        ak5 ak5Var = new ak5(this, context);
        this.l1 = ak5Var;
        zc9Var.setAdapter(ak5Var);
        if (!this.S1) {
            this.P1 = false;
            I0();
        }
        J0();
        C0(0.0f);
    }

    @Override
    public final void B0(String str) {
        dk5 dk5Var = this.J1;
        s4a s4aVar = dk5Var.d;
        ek5 ek5Var = dk5Var.x;
        bk5 bk5Var = dk5Var.e;
        if (bk5Var != null) {
            bm.r(bk5Var);
            dk5Var.e = null;
        }
        s4aVar.f(null, null);
        TLRPC.Chat chat = ek5Var.L1;
        zc9 zc9Var = ek5Var.j1;
        s4aVar.g(null, true, false, true, false, chat.id, false, 2, -1);
        if (!TextUtils.isEmpty(str)) {
            ek5Var.p1.e(true, true);
            zc9Var.X1 = false;
            zc9Var.Y1 = false;
            dk5Var.f();
            zc9Var.X1 = true;
            zc9Var.Y1 = false;
            dk5Var.h = true;
            int i = dk5Var.n + 1;
            dk5Var.n = i;
            bk5 bk5Var2 = new bk5(dk5Var, str, i, (byte) 0);
            dk5Var.e = bk5Var2;
            bm.g3(bk5Var2, 300L);
            lg9 adapter = zc9Var.getAdapter();
            fg9 fg9Var = ek5Var.k1;
            if (adapter != fg9Var) {
                zc9Var.setAdapter(fg9Var);
                return;
            }
            return;
        }
        dk5Var.n = -1;
    }

    @Override
    public final void F0() {
        this.y1 = gyb.yh;
        this.z1 = gyb.Ng;
        this.A1 = gyb.Og;
        this.B1 = gyb.ch;
        this.C1 = gyb.Wg;
        this.D1 = gyb.Xg;
        this.E1 = gyb.Ug;
        this.F1 = gyb.ah;
        this.G1 = gyb.Vg;
    }

    public final void H0() {
        if (!this.X1) {
            return;
        }
        ArrayList arrayList = by2.r(this.a).f0;
        ArrayList arrayList2 = this.O1;
        arrayList2.addAll(arrayList);
        long j = ilc.h(this.a).n;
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
        Collections.sort(arrayList2, new ex2(oj7.s1(this.a), ConnectionsManager.getInstance(this.a).getCurrentTime(), (byte) 2));
    }

    public final void I0() {
        wo6 wo6Var;
        TLRPC.Chat chat = this.L1;
        boolean T = bf2.T(chat);
        TLRPC.ChatFull chatFull = this.M1;
        if (!T) {
            this.S1 = false;
            ArrayList arrayList = this.N1;
            arrayList.clear();
            this.O1.clear();
            wo6 wo6Var2 = this.Q1;
            wo6Var2.b();
            this.R1.b();
            if (chatFull != null) {
                long j = ilc.h(this.a).n;
                int size = chatFull.participants.participants.size();
                for (int i = 0; i < size; i++) {
                    TLRPC.ChatParticipant chatParticipant = chatFull.participants.participants.get(i);
                    long j2 = chatParticipant.user_id;
                    if (j2 != j && ((wo6Var = this.U1) == null || wo6Var.h(j2) < 0)) {
                        TLRPC.User X1 = oj7.s1(this.a).X1(Long.valueOf(chatParticipant.user_id));
                        if (!wlc.z(X1) && !X1.bot) {
                            arrayList.add(chatParticipant);
                            wo6Var2.k(chatParticipant.user_id, chatParticipant);
                        }
                    }
                }
                if (arrayList.isEmpty()) {
                    this.X1 = true;
                    H0();
                }
            }
            J0();
            fg9 fg9Var = this.l1;
            if (fg9Var != null) {
                fg9Var.f();
                return;
            }
            return;
        }
        this.S1 = true;
        zcb zcbVar = this.p1;
        if (zcbVar != null) {
            zcbVar.e(true, false);
        }
        fg9 fg9Var2 = this.l1;
        if (fg9Var2 != null) {
            fg9Var2.f();
        }
        TLRPC.TL_channels_getParticipants tL_channels_getParticipants = new TLRPC.TL_channels_getParticipants();
        tL_channels_getParticipants.channel = oj7.i1(chat);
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
        ConnectionsManager.getInstance(this.a).sendRequest(tL_channels_getParticipants, new oz3(this, tL_channels_getParticipants, (byte) 11));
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

    @Override
    public final void z0(MotionEvent motionEvent, n7 n7Var) {
        xf5 xf5Var = this.W1.a;
        if (!xf5Var.m2) {
            if (motionEvent.getX() > n7Var.getLeft() && motionEvent.getX() < n7Var.getRight() && motionEvent.getY() > n7Var.getTop() && motionEvent.getY() < n7Var.getBottom()) {
                xf5Var.f1(xf5Var.u3, null, n7Var, true);
            } else {
                xf5Var.f1(xf5Var.u3, null, n7Var, false);
            }
        }
    }
}
