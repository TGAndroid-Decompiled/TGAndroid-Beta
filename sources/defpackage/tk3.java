package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Rect;
import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import j$.util.Collection;
import j$.util.function.Predicate$CC;
import j$.util.stream.Collectors;
import java.util.ArrayList;
import java.util.function.Predicate;
import java.util.regex.Pattern;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
public final class tk3 extends e11 {
    public int A2;
    public wde R1;
    public final TLRPC.Chat S1;
    public final TLRPC.Chat T1;
    public final boolean U1;
    public final ArrayList V1;
    public final long W1;
    public final int X1;
    public final int Y1;
    public final Runnable Z1;
    public boolean a2;
    public final boolean b2;
    public final sk3 c2;
    public final sk3 d2;
    public final sk3 e2;
    public final sk3 f2;
    public final boolean[] g2;
    public final boolean[] h2;
    public final boolean i2;
    public boolean j2;
    public final long k2;
    public yic l2;
    public int[] m2;
    public boolean n2;
    public boolean o2;
    public final TLRPC.TL_chatBannedRights p2;
    public final TLRPC.TL_chatBannedRights q2;
    public final ArrayList r2;
    public boolean s2;
    public final boolean t2;
    public final boolean u2;
    public boolean v2;
    public boolean w2;
    public boolean x2;
    public boolean y2;
    public float z2;

    public tk3(org.telegram.ui.ActionBar.e r20, org.telegram.tgnet.TLRPC.Chat r21, java.util.ArrayList r22, java.util.ArrayList r23, org.telegram.tgnet.TLRPC.ChannelParticipant[] r24, long r25, int r27, int r28, boolean r29, java.lang.Runnable r30) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tk3.<init>(org.telegram.ui.ActionBar.e, org.telegram.tgnet.TLRPC$Chat, java.util.ArrayList, java.util.ArrayList, org.telegram.tgnet.TLRPC$ChannelParticipant[], long, int, int, boolean, java.lang.Runnable):void");
    }

    @Override
    public final boolean A0(View view, float f, float f2) {
        return !(view instanceof up2);
    }

    @Override
    public final no9 C0(oo9 oo9Var) {
        wde wdeVar = new wde(oo9Var, getContext(), this.a, this.q1.getClassGuid(), true, new lk3(this, (byte) 0), this.K0);
        this.R1 = wdeVar;
        wdeVar.r = false;
        return wdeVar;
    }

    @Override
    public final CharSequence F0() {
        int i;
        boolean[] zArr;
        if (this.u2) {
            if (this.w2) {
                return qo6.M0(2131751446, null);
            }
            if (this.x2) {
                return qo6.M0(2131751428, null);
            }
            return qo6.G(1, "DeleteReactionOptionsTitle", new Object[0]);
        }
        int[] iArr = new int[1];
        ArrayList arrayList = this.V1;
        if (arrayList != null) {
            i = arrayList.size();
        } else {
            i = 0;
        }
        iArr[0] = i;
        int[] iArr2 = this.m2;
        if (iArr2 != null && this.o2) {
            if (this.t2) {
                if (this.w2) {
                    for (int i2 : iArr2) {
                        iArr[0] = iArr[0] + i2;
                    }
                }
            } else {
                int i3 = 0;
                while (true) {
                    sk3 sk3Var = this.d2;
                    if (i3 >= sk3Var.g) {
                        break;
                    }
                    if (sk3Var.d[i3] && ((zArr = sk3Var.e) == null || zArr[i3])) {
                        TLObject tLObject = (TLObject) sk3Var.c.get(i3);
                        iArr[0] = iArr[0] + this.m2[i3];
                    }
                    i3++;
                }
            }
        }
        return qo6.G(iArr[0], "DeleteOptionsTitle", new Object[0]);
    }

    public final boolean U0() {
        TLRPC.TL_chatBannedRights tL_chatBannedRights = this.p2;
        if (tL_chatBannedRights.send_photos && tL_chatBannedRights.send_videos && tL_chatBannedRights.send_stickers && tL_chatBannedRights.send_audios && tL_chatBannedRights.send_docs && tL_chatBannedRights.send_voices && tL_chatBannedRights.send_roundvideos && tL_chatBannedRights.embed_links && tL_chatBannedRights.send_polls && tL_chatBannedRights.send_reactions) {
            return true;
        }
        return false;
    }

    public final void V0(ArrayList arrayList, sk3 sk3Var) {
        boolean z;
        boolean e = sk3Var.e();
        int i = sk3Var.g;
        byte b = sk3Var.a;
        if (e) {
            boolean d = sk3Var.d();
            String str = sk3Var.b;
            boolean z2 = false;
            if (!d) {
                lce A = lce.A(b, str);
                if (sk3Var.i > 0) {
                    z2 = true;
                }
                A.N(z2);
                arrayList.add(A);
                return;
            }
            int i2 = sk3Var.i;
            if (i2 <= 0) {
                if (sk3Var.e != null) {
                    i2 = sk3Var.h;
                } else {
                    i2 = i;
                }
            }
            String valueOf = String.valueOf(i2);
            lce lceVar = new lce(36);
            lceVar.d = b;
            lceVar.m = str;
            lceVar.p = valueOf;
            if (sk3Var.i > 0) {
                z = true;
            } else {
                z = false;
            }
            lceVar.N(z);
            lceVar.f = sk3Var.f;
            lceVar.E = new pe1(this, sk3Var, (byte) 29);
            arrayList.add(lceVar);
            if (!sk3Var.f) {
                for (int i3 = 0; i3 < i; i3++) {
                    boolean[] zArr = sk3Var.e;
                    if (zArr == null || zArr[i3]) {
                        lce lceVar2 = new lce(37);
                        lceVar2.d = (b << 24) | i3;
                        lceVar2.H = (TLObject) sk3Var.c.get(i3);
                        lceVar2.N(sk3Var.d[i3]);
                        lceVar2.i = 1;
                        arrayList.add(lceVar2);
                    }
                }
            }
        }
    }

    public final void W0(TLObject tLObject, TLRPC.InputPeer inputPeer, int i, int[] iArr) {
        if (tLObject instanceof TLRPC.TL_messages_channelMessages) {
            this.m2[i] = ((TLRPC.TL_messages_channelMessages) tLObject).count - ((int) Collection.EL.stream(this.V1).filter(new uo1(inputPeer, (byte) 1)).count());
        }
        int i2 = iArr[0] - 1;
        iArr[0] = i2;
        if (i2 == 0) {
            this.n2 = false;
            this.o2 = true;
            T0();
        }
    }

    public final void X0() {
        if (this.o2) {
            T0();
        } else if (!this.n2) {
            this.n2 = true;
            sk3 sk3Var = this.d2;
            int i = sk3Var.g;
            this.m2 = new int[i];
            int[] iArr = {i};
            for (int i2 = 0; i2 < sk3Var.g; i2++) {
                pad padVar = new pad();
                padVar.peer = kq7.p1(this.S1);
                padVar.q = "";
                TLRPC.InputPeer o1 = kq7.o1((TLObject) sk3Var.c.get(i2));
                padVar.from_id = o1;
                padVar.flags |= 1;
                padVar.filter = new TLRPC.TL_inputMessagesFilterEmpty();
                padVar.limit = 1;
                ConnectionsManager.getInstance(this.a).sendRequest(padVar, new fj(this, o1, i2, iArr, (byte) 3));
            }
        }
    }

    @Override
    public final void Y() {
        Rect rect = an.Q;
        oo9 oo9Var = this.m1;
        rect.set(0, 0, oo9Var.getMeasuredWidth(), oo9Var.getMeasuredHeight() - an.M(34.0f));
        oo9Var.setClipBounds(rect);
    }

    public final void Y0() {
        boolean z;
        boolean z2;
        boolean z3 = this.a2;
        boolean z4 = false;
        sk3 sk3Var = this.f2;
        if (z3 && sk3Var.e()) {
            if (sk3Var.i > 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            this.y2 = z2;
        }
        if (this.a2 && sk3Var.e() && sk3Var.i == 0) {
            sk3Var.f();
        } else if (!this.a2 && sk3Var.e()) {
            boolean z5 = this.y2;
            if (sk3Var.i > 0) {
                z = true;
            } else {
                z = false;
            }
            if (z5 != z) {
                sk3Var.f();
            }
        }
        if (!this.a2 && sk3Var.e()) {
            if (sk3Var.i > 0) {
                z4 = true;
            }
            this.y2 = z4;
        }
    }

    public final void Z0(boolean z) {
        String str;
        boolean z2;
        int i;
        final byte b;
        sk3 sk3Var;
        boolean[] zArr;
        yic yicVar;
        int i2;
        boolean z3;
        CharSequence charSequence;
        long j = this.k2;
        boolean z4 = true;
        boolean z5 = false;
        if (z && this.j2 && (yicVar = this.l2) != null && !yicVar.creator_chat_ids.isEmpty()) {
            Context context = getContext();
            krd krdVar = this.K0;
            int i3 = this.a;
            ArrayList<Long> arrayList = this.l2.creator_chat_ids;
            nk3 nk3Var = new nk3(this, (byte) 6);
            mk3 mk3Var = new mk3(this, (byte) 0);
            Pattern pattern = dl.a;
            LinearLayout j2 = de9.j(context, 1);
            df[] dfVarArr = new df[1];
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, krdVar, context);
            String M0 = qo6.M0(2131751878, null);
            df dfVar = alertDialog$Builder.a;
            dfVar.V = M0;
            dfVar.X = an.X2(qo6.G(arrayList.size(), "CommunityBanWarningMessage", dm3.r(i3, j)));
            alertDialog$Builder.j(qo6.M0(2131753683, null), new l0(mk3Var, (byte) 15));
            alertDialog$Builder.g(qo6.M0(2131752532, null), null);
            alertDialog$Builder.n(j2);
            int size = arrayList.size();
            int i4 = 0;
            while (i4 < size) {
                Long l = arrayList.get(i4);
                i4++;
                Long l2 = l;
                df dfVar2 = dfVar;
                long longValue = l2.longValue();
                TLRPC.Chat O0 = kq7.w1(i3).O0(l2);
                TLRPC.ChatFull P0 = kq7.w1(i3).P0(longValue);
                if (O0 == null) {
                    dfVar = dfVar2;
                } else {
                    za1 za1Var = new za1(krdVar, context, z4);
                    ((TextView) za1Var.c).setText(dm3.l(O0));
                    TextView textView = (TextView) za1Var.d;
                    if (P0 != null) {
                        i2 = size;
                        z3 = false;
                        charSequence = qo6.G(P0.participants_count, "Members", new Object[0]);
                    } else {
                        i2 = size;
                        z3 = false;
                        charSequence = null;
                    }
                    textView.setText(charSequence);
                    ((vg0) za1Var.b).g(O0, new je0(O0));
                    za1Var.setBackground(ord.L0(z3));
                    za1Var.setOnClickListener(new xh(dfVarArr, nk3Var, longValue, (byte) 0));
                    j2.addView(za1Var, tzg.o(-1, -2));
                    dfVar = dfVar2;
                    z5 = z3;
                    z4 = true;
                    size = i2;
                }
            }
            df dfVar3 = dfVar;
            dfVarArr[z5 ? 1 : 0] = dfVar3;
            dfVar3.show();
            TextView textView2 = (TextView) dfVar3.d(-1);
            if (textView2 != null) {
                qsd.X(textView2, ord.k7, null);
                return;
            }
            return;
        }
        dismiss();
        Runnable runnable = this.Z1;
        if (runnable != null) {
            runnable.run();
        }
        sk3 sk3Var2 = this.c2;
        int i5 = sk3Var2.i;
        if (i5 > 0) {
            str = qo6.G(i5, "UsersReported", new Object[0]);
        } else {
            str = "";
        }
        sk3 sk3Var3 = this.f2;
        if (sk3Var3.i > 0) {
            if (!TextUtils.isEmpty(str)) {
                str = str.concat("\n");
            }
            boolean z6 = this.a2;
            int i6 = sk3Var3.i;
            if (z6) {
                str = str.concat(qo6.G(i6, "UsersRestricted", new Object[0]));
            } else {
                str = str.concat(qo6.G(i6, "UsersBanned", new Object[0]));
            }
        }
        boolean z7 = this.u2;
        if (z7 && !this.w2) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (sk3Var3.i > 0) {
            i = 2131624065;
        } else {
            i = 2131623990;
        }
        boolean isEmpty = TextUtils.isEmpty(str);
        int i7 = 2131748094;
        e eVar = this.q1;
        if (isEmpty) {
            x51 b0 = x51.b0(eVar);
            if (z2) {
                i7 = 2131745945;
            }
            sw2.v(null, i7, b0, i, 36);
        } else {
            x51 b02 = x51.b0(eVar);
            if (z2) {
                i7 = 2131745945;
            }
            b02.I(i, qo6.M0(i7, null), str).j();
        }
        if (j != 0 && this.j2) {
            kq7 w1 = kq7.w1(this.a);
            long j3 = this.T1.id;
            b = 0;
            js0 js0Var = new js0((byte) 0);
            ?? tLMethod = new TLMethod();
            tLMethod.community = w1.j1(j3);
            tLMethod.participant = w1.n1(j);
            tLMethod.unban = false;
            w1.getConnectionsManager().sendRequestTyped(tLMethod, new oc((byte) 0), new y00(w1, j3, js0Var));
        } else {
            b = 0;
        }
        ArrayList arrayList2 = this.V1;
        ArrayList arrayList3 = (ArrayList) Collection.EL.stream(arrayList2).filter(new Predicate(this) {
            public final tk3 b;

            {
                this.b = this;
            }

            public final Predicate and(Predicate predicate) {
                byte b2 = b;
                return Predicate$CC.$default$and(this, predicate);
            }

            public final Predicate negate() {
                byte b2 = b;
                return Predicate$CC.$default$negate(this);
            }

            public final Predicate or(Predicate predicate) {
                byte b2 = b;
                return Predicate$CC.$default$or(this, predicate);
            }

            @Override
            public final boolean test(Object obj) {
                byte b2 = b;
                tk3 tk3Var = this.b;
                vh7 vh7Var = (vh7) obj;
                switch (b2) {
                    case 0:
                        long j4 = tk3Var.W1;
                        TLRPC.Peer peer = vh7Var.k.peer_id;
                        if ((peer == null || peer.chat_id == (-j4)) && j4 != 0) {
                            return false;
                        }
                        return true;
                    case 1:
                        TLRPC.Peer peer2 = vh7Var.k.peer_id;
                        if (peer2 == null) {
                            return false;
                        }
                        long j5 = peer2.chat_id;
                        long j6 = tk3Var.W1;
                        if (j5 != (-j6) || j6 == 0) {
                            return false;
                        }
                        return true;
                    default:
                        TLRPC.Peer peer3 = vh7Var.k.peer_id;
                        if (peer3 == null || peer3.chat_id == (-tk3Var.W1)) {
                            return false;
                        }
                        return true;
                }
            }
        }).map(new k20((byte) 6)).collect(Collectors.toCollection(new vo1(b)));
        ArrayList arrayList4 = (ArrayList) Collection.EL.stream(arrayList2).filter(new Predicate(this) {
            public final tk3 b;

            {
                this.b = this;
            }

            public final Predicate and(Predicate predicate) {
                byte b2 = b;
                return Predicate$CC.$default$and(this, predicate);
            }

            public final Predicate negate() {
                byte b2 = b;
                return Predicate$CC.$default$negate(this);
            }

            public final Predicate or(Predicate predicate) {
                byte b2 = b;
                return Predicate$CC.$default$or(this, predicate);
            }

            @Override
            public final boolean test(Object obj) {
                byte b2 = b;
                tk3 tk3Var = this.b;
                vh7 vh7Var = (vh7) obj;
                switch (b2) {
                    case 0:
                        long j4 = tk3Var.W1;
                        TLRPC.Peer peer = vh7Var.k.peer_id;
                        if ((peer == null || peer.chat_id == (-j4)) && j4 != 0) {
                            return false;
                        }
                        return true;
                    case 1:
                        TLRPC.Peer peer2 = vh7Var.k.peer_id;
                        if (peer2 == null) {
                            return false;
                        }
                        long j5 = peer2.chat_id;
                        long j6 = tk3Var.W1;
                        if (j5 != (-j6) || j6 == 0) {
                            return false;
                        }
                        return true;
                    default:
                        TLRPC.Peer peer3 = vh7Var.k.peer_id;
                        if (peer3 == null || peer3.chat_id == (-tk3Var.W1)) {
                            return false;
                        }
                        return true;
                }
            }
        }).map(new k20((byte) 6)).collect(Collectors.toCollection(new vo1((byte) 0)));
        TLRPC.Chat chat = this.S1;
        sk3 sk3Var4 = this.d2;
        if (z7) {
            if (!this.x2) {
                sk3Var4.b(new wy2(this, arrayList3, arrayList4, (byte) 6));
            }
            sk3Var = sk3Var4;
        } else {
            if (!arrayList3.isEmpty()) {
                sk3Var = sk3Var4;
                kq7.w1(this.a).X(arrayList3, null, null, -chat.id, this.X1, false, this.Y1);
            } else {
                sk3Var = sk3Var4;
            }
            if (!arrayList4.isEmpty()) {
                kq7.w1(this.a).X(arrayList4, null, null, this.W1, this.X1, true, this.Y1);
            }
        }
        sk3Var3.c(new nk3(this, (byte) 3));
        for (int i8 = 0; i8 < sk3Var2.g; i8++) {
            if (sk3Var2.d[i8] && ((zArr = sk3Var2.e) == null || zArr[i8])) {
                TLObject tLObject = (TLObject) sk3Var2.c.get(i8);
                if (z7) {
                    int size2 = arrayList3.size();
                    int i9 = 0;
                    while (i9 < size2) {
                        Object obj = arrayList3.get(i9);
                        i9++;
                        int intValue = ((Integer) obj).intValue();
                        ?? tLMethod2 = new TLMethod();
                        tLMethod2.peer = kq7.p1(chat);
                        tLMethod2.id = intValue;
                        tLMethod2.reaction_peer = kq7.o1(tLObject);
                        ConnectionsManager.getInstance(this.a).sendRequest(tLMethod2, null);
                    }
                } else {
                    ArrayList<Integer> arrayList5 = (ArrayList) Collection.EL.stream(arrayList2).filter(new Predicate(this) {
                        public final tk3 b;

                        {
                            this.b = this;
                        }

                        public final Predicate and(Predicate predicate) {
                            byte b2 = b;
                            return Predicate$CC.$default$and(this, predicate);
                        }

                        public final Predicate negate() {
                            byte b2 = b;
                            return Predicate$CC.$default$negate(this);
                        }

                        public final Predicate or(Predicate predicate) {
                            byte b2 = b;
                            return Predicate$CC.$default$or(this, predicate);
                        }

                        @Override
                        public final boolean test(Object obj2) {
                            byte b2 = b;
                            tk3 tk3Var = this.b;
                            vh7 vh7Var = (vh7) obj2;
                            switch (b2) {
                                case 0:
                                    long j4 = tk3Var.W1;
                                    TLRPC.Peer peer = vh7Var.k.peer_id;
                                    if ((peer == null || peer.chat_id == (-j4)) && j4 != 0) {
                                        return false;
                                    }
                                    return true;
                                case 1:
                                    TLRPC.Peer peer2 = vh7Var.k.peer_id;
                                    if (peer2 == null) {
                                        return false;
                                    }
                                    long j5 = peer2.chat_id;
                                    long j6 = tk3Var.W1;
                                    if (j5 != (-j6) || j6 == 0) {
                                        return false;
                                    }
                                    return true;
                                default:
                                    TLRPC.Peer peer3 = vh7Var.k.peer_id;
                                    if (peer3 == null || peer3.chat_id == (-tk3Var.W1)) {
                                        return false;
                                    }
                                    return true;
                            }
                        }
                    }).filter(new uo1(tLObject, (byte) 2)).map(new k20((byte) 6)).collect(Collectors.toCollection(new vo1((byte) 0)));
                    ?? tLMethod3 = new TLMethod();
                    tLMethod3.id = new ArrayList<>();
                    tLMethod3.channel = kq7.k1(chat);
                    if (tLObject instanceof TLRPC.User) {
                        tLMethod3.participant = kq7.r1((TLRPC.User) tLObject);
                    } else if (tLObject instanceof TLRPC.Chat) {
                        tLMethod3.participant = kq7.p1((TLRPC.Chat) tLObject);
                    }
                    tLMethod3.id = arrayList5;
                    ConnectionsManager.getInstance(this.a).sendRequest(tLMethod3, null);
                }
            }
        }
        if (this.t2) {
            sk3Var.b(new nk3(this, (byte) 0));
            return;
        }
        sk3Var.c(new nk3(this, (byte) 1));
        this.e2.c(new nk3(this, (byte) 2));
    }

    @Override
    public final void dismiss() {
        boolean z;
        SharedPreferences.Editor edit = kq7.w1(this.a).d4.edit();
        edit.putBoolean("delete_report", this.c2.a());
        edit.putBoolean("delete_deleteAll", this.d2.a());
        if (!this.a2 && this.f2.a()) {
            z = true;
        } else {
            z = false;
        }
        edit.putBoolean("delete_ban", z);
        edit.apply();
        super.dismiss();
    }

    @Override
    public final void m0() {
        super.m0();
        int u0 = ord.u0(ord.U6, this.K0);
        if (u0 != this.A2) {
            this.A2 = u0;
            p0(u0);
        }
    }

    @Override
    public final void show() {
        super.show();
        q51.e();
    }
}
