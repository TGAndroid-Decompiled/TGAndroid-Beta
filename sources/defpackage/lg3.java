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
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_communities;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
public final class lg3 extends lz0 {
    public lfc O1;
    public final TLRPC.Chat P1;
    public final TLRPC.Chat Q1;
    public final boolean R1;
    public final ArrayList S1;
    public final long T1;
    public final int U1;
    public final int V1;
    public final Runnable W1;
    public boolean X1;
    public final boolean Y1;
    public final kg3 Z1;
    public final kg3 a2;
    public final kg3 b2;
    public final kg3 c2;
    public final boolean[] d2;
    public final boolean[] e2;
    public final boolean f2;
    public boolean g2;
    public final long h2;
    public TL_communities.ParticipantJoinedChats i2;
    public int[] j2;
    public boolean k2;
    public boolean l2;
    public final TLRPC.TL_chatBannedRights m2;
    public final TLRPC.TL_chatBannedRights n2;
    public final ArrayList o2;
    public boolean p2;
    public final boolean q2;
    public final boolean r2;
    public boolean s2;
    public boolean t2;
    public boolean u2;
    public boolean v2;
    public float w2;
    public int x2;

    public lg3(org.telegram.ui.ActionBar.e r20, org.telegram.tgnet.TLRPC.Chat r21, java.util.ArrayList r22, java.util.ArrayList r23, org.telegram.tgnet.TLRPC.ChannelParticipant[] r24, long r25, int r27, int r28, boolean r29, java.lang.Runnable r30) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lg3.<init>(org.telegram.ui.ActionBar.e, org.telegram.tgnet.TLRPC$Chat, java.util.ArrayList, java.util.ArrayList, org.telegram.tgnet.TLRPC$ChannelParticipant[], long, int, int, boolean, java.lang.Runnable):void");
    }

    @Override
    public final lc9 B0(mc9 mc9Var) {
        lfc lfcVar = new lfc(mc9Var, getContext(), this.a, this.n1.getClassGuid(), true, new eg3(this, (byte) 0), this.H0);
        this.O1 = lfcVar;
        lfcVar.r = false;
        return lfcVar;
    }

    @Override
    public final CharSequence E0() {
        int i;
        boolean[] zArr;
        if (this.r2) {
            if (this.t2) {
                return pf6.M0(2131751480, null);
            }
            if (this.u2) {
                return pf6.M0(2131751462, null);
            }
            return pf6.G(1, "DeleteReactionOptionsTitle", new Object[0]);
        }
        int[] iArr = new int[1];
        ArrayList arrayList = this.S1;
        if (arrayList != null) {
            i = arrayList.size();
        } else {
            i = 0;
        }
        iArr[0] = i;
        int[] iArr2 = this.j2;
        if (iArr2 != null && this.l2) {
            if (this.q2) {
                if (this.t2) {
                    for (int i2 : iArr2) {
                        iArr[0] = iArr[0] + i2;
                    }
                }
            } else {
                int i3 = 0;
                while (true) {
                    kg3 kg3Var = this.a2;
                    if (i3 >= kg3Var.g) {
                        break;
                    }
                    if (kg3Var.d[i3] && ((zArr = kg3Var.e) == null || zArr[i3])) {
                        TLObject tLObject = (TLObject) kg3Var.c.get(i3);
                        iArr[0] = iArr[0] + this.j2[i3];
                    }
                    i3++;
                }
            }
        }
        return pf6.G(iArr[0], "DeleteOptionsTitle", new Object[0]);
    }

    public final boolean T0() {
        TLRPC.TL_chatBannedRights tL_chatBannedRights = this.m2;
        if (tL_chatBannedRights.send_photos && tL_chatBannedRights.send_videos && tL_chatBannedRights.send_stickers && tL_chatBannedRights.send_audios && tL_chatBannedRights.send_docs && tL_chatBannedRights.send_voices && tL_chatBannedRights.send_roundvideos && tL_chatBannedRights.embed_links && tL_chatBannedRights.send_polls && tL_chatBannedRights.send_reactions) {
            return true;
        }
        return false;
    }

    public final void U0(ArrayList arrayList, kg3 kg3Var) {
        boolean z;
        boolean e = kg3Var.e();
        int i = kg3Var.g;
        byte b = kg3Var.a;
        if (e) {
            boolean d = kg3Var.d();
            String str = kg3Var.b;
            boolean z2 = false;
            if (!d) {
                cec A = cec.A(b, str);
                if (kg3Var.i > 0) {
                    z2 = true;
                }
                A.M(z2);
                arrayList.add(A);
                return;
            }
            int i2 = kg3Var.i;
            if (i2 <= 0) {
                if (kg3Var.e != null) {
                    i2 = kg3Var.h;
                } else {
                    i2 = i;
                }
            }
            String valueOf = String.valueOf(i2);
            cec cecVar = new cec(36);
            cecVar.d = b;
            cecVar.m = str;
            cecVar.p = valueOf;
            if (kg3Var.i > 0) {
                z = true;
            } else {
                z = false;
            }
            cecVar.M(z);
            cecVar.f = kg3Var.f;
            cecVar.E = new rc1(this, kg3Var, (byte) 29);
            arrayList.add(cecVar);
            if (!kg3Var.f) {
                for (int i3 = 0; i3 < i; i3++) {
                    boolean[] zArr = kg3Var.e;
                    if (zArr == null || zArr[i3]) {
                        cec cecVar2 = new cec(37);
                        cecVar2.d = (b << 24) | i3;
                        cecVar2.H = (TLObject) kg3Var.c.get(i3);
                        cecVar2.M(kg3Var.d[i3]);
                        cecVar2.i = 1;
                        arrayList.add(cecVar2);
                    }
                }
            }
        }
    }

    public final void V0(TLObject tLObject, TLRPC.InputPeer inputPeer, int i, int[] iArr) {
        if (tLObject instanceof TLRPC.TL_messages_channelMessages) {
            this.j2[i] = ((TLRPC.TL_messages_channelMessages) tLObject).count - ((int) Collection.EL.stream(this.S1).filter(new zm1(inputPeer, (byte) 1)).count());
        }
        int i2 = iArr[0] - 1;
        iArr[0] = i2;
        if (i2 == 0) {
            this.k2 = false;
            this.l2 = true;
            S0();
        }
    }

    public final void W0() {
        if (this.l2) {
            S0();
        } else if (!this.k2) {
            this.k2 = true;
            kg3 kg3Var = this.a2;
            int i = kg3Var.g;
            this.j2 = new int[i];
            int[] iArr = {i};
            for (int i2 = 0; i2 < kg3Var.g; i2++) {
                TLRPC.TL_messages_search tL_messages_search = new TLRPC.TL_messages_search();
                tL_messages_search.peer = zg7.l1(this.P1);
                tL_messages_search.q = "";
                TLRPC.InputPeer k1 = zg7.k1((TLObject) kg3Var.c.get(i2));
                tL_messages_search.from_id = k1;
                tL_messages_search.flags |= 1;
                tL_messages_search.filter = new TLRPC.TL_inputMessagesFilterEmpty();
                tL_messages_search.limit = 1;
                ConnectionsManager.getInstance(this.a).sendRequest(tL_messages_search, new sh(this, k1, i2, iArr, (byte) 3));
            }
        }
    }

    public final void X0() {
        boolean z;
        boolean z2;
        boolean z3 = this.X1;
        boolean z4 = false;
        kg3 kg3Var = this.c2;
        if (z3 && kg3Var.e()) {
            if (kg3Var.i > 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            this.v2 = z2;
        }
        if (this.X1 && kg3Var.e() && kg3Var.i == 0) {
            kg3Var.f();
        } else if (!this.X1 && kg3Var.e()) {
            boolean z5 = this.v2;
            if (kg3Var.i > 0) {
                z = true;
            } else {
                z = false;
            }
            if (z5 != z) {
                kg3Var.f();
            }
        }
        if (!this.X1 && kg3Var.e()) {
            if (kg3Var.i > 0) {
                z4 = true;
            }
            this.v2 = z4;
        }
    }

    @Override
    public final void Y() {
        Rect rect = ol.Q;
        mc9 mc9Var = this.j1;
        rect.set(0, 0, mc9Var.getMeasuredWidth(), mc9Var.getMeasuredHeight() - ol.M(34.0f));
        mc9Var.setClipBounds(rect);
    }

    public final void Y0(boolean z) {
        String str;
        boolean z2;
        int i;
        final byte b;
        kg3 kg3Var;
        boolean[] zArr;
        TL_communities.ParticipantJoinedChats participantJoinedChats;
        int i2;
        boolean z3;
        CharSequence charSequence;
        long j = this.h2;
        boolean z4 = true;
        boolean z5 = false;
        if (z && this.g2 && (participantJoinedChats = this.i2) != null && !participantJoinedChats.creator_chat_ids.isEmpty()) {
            Context context = getContext();
            stb stbVar = this.H0;
            int i3 = this.a;
            ArrayList<Long> arrayList = this.i2.creator_chat_ids;
            gg3 gg3Var = new gg3(this, (byte) 6);
            fg3 fg3Var = new fg3(this, (byte) 0);
            Pattern pattern = qj.a;
            LinearLayout j2 = dn9.j(context, 1);
            pd[] pdVarArr = new pd[1];
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, stbVar, context);
            String M0 = pf6.M0(2131751912, null);
            pd pdVar = alertDialog$Builder.a;
            pdVar.S = M0;
            pdVar.U = ol.T2(pf6.G(arrayList.size(), "CommunityBanWarningMessage", uh3.r(i3, j)));
            alertDialog$Builder.j(pf6.M0(2131753714, null), new m0(fg3Var, (byte) 13));
            alertDialog$Builder.g(pf6.M0(2131752562, null), null);
            alertDialog$Builder.n(j2);
            int size = arrayList.size();
            int i4 = 0;
            while (i4 < size) {
                Long l = arrayList.get(i4);
                i4++;
                Long l2 = l;
                pd pdVar2 = pdVar;
                long longValue = l2.longValue();
                TLRPC.Chat M02 = zg7.s1(i3).M0(l2);
                TLRPC.ChatFull N0 = zg7.s1(i3).N0(longValue);
                if (M02 == null) {
                    pdVar = pdVar2;
                } else {
                    a91 a91Var = new a91(stbVar, context, z4);
                    ((TextView) a91Var.c).setText(uh3.l(M02));
                    TextView textView = (TextView) a91Var.d;
                    if (N0 != null) {
                        i2 = size;
                        z3 = false;
                        charSequence = pf6.G(N0.participants_count, "Members", new Object[0]);
                    } else {
                        i2 = size;
                        z3 = false;
                        charSequence = null;
                    }
                    textView.setText(charSequence);
                    ((af0) a91Var.b).g(M02, new oc0(M02));
                    a91Var.setBackground(xtb.L0(z3));
                    a91Var.setOnClickListener(new kg(pdVarArr, gg3Var, longValue, (byte) 0));
                    j2.addView(a91Var, tye.o(-1, -2));
                    pdVar = pdVar2;
                    z5 = z3;
                    z4 = true;
                    size = i2;
                }
            }
            pd pdVar3 = pdVar;
            pdVarArr[z5 ? 1 : 0] = pdVar3;
            pdVar3.show();
            TextView textView2 = (TextView) pdVar3.c(-1);
            if (textView2 != null) {
                vub.X(textView2, xtb.q7, null);
                return;
            }
            return;
        }
        dismiss();
        Runnable runnable = this.W1;
        if (runnable != null) {
            runnable.run();
        }
        kg3 kg3Var2 = this.Z1;
        int i5 = kg3Var2.i;
        if (i5 > 0) {
            str = pf6.G(i5, "UsersReported", new Object[0]);
        } else {
            str = "";
        }
        kg3 kg3Var3 = this.c2;
        if (kg3Var3.i > 0) {
            if (!TextUtils.isEmpty(str)) {
                str = str.concat("\n");
            }
            boolean z6 = this.X1;
            int i6 = kg3Var3.i;
            if (z6) {
                str = str.concat(pf6.G(i6, "UsersRestricted", new Object[0]));
            } else {
                str = str.concat(pf6.G(i6, "UsersBanned", new Object[0]));
            }
        }
        boolean z7 = this.r2;
        if (z7 && !this.t2) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (kg3Var3.i > 0) {
            i = 2131624049;
        } else {
            i = 2131623990;
        }
        boolean isEmpty = TextUtils.isEmpty(str);
        int i7 = 2131748203;
        e eVar = this.n1;
        if (isEmpty) {
            b41 b0 = b41.b0(eVar);
            if (z2) {
                i7 = 2131746095;
            }
            wt2.v(null, i7, b0, i, 36);
        } else {
            b41 b02 = b41.b0(eVar);
            if (z2) {
                i7 = 2131746095;
            }
            b02.I(i, pf6.M0(i7, null), str).j();
        }
        if (j != 0 && this.g2) {
            zg7 s1 = zg7.s1(this.a);
            long j3 = this.Q1.id;
            b = 0;
            mq0 mq0Var = new mq0((byte) 0);
            TL_communities.TL_communities_toggleParticipantBanned tL_communities_toggleParticipantBanned = new TL_communities.TL_communities_toggleParticipantBanned();
            tL_communities_toggleParticipantBanned.community = s1.h1(j3);
            tL_communities_toggleParticipantBanned.participant = s1.j1(j);
            tL_communities_toggleParticipantBanned.unban = false;
            s1.getConnectionsManager().sendRequestTyped(tL_communities_toggleParticipantBanned, new pc((byte) 0), new iz(s1, j3, mq0Var));
        } else {
            b = 0;
        }
        ArrayList arrayList2 = this.S1;
        ArrayList arrayList3 = (ArrayList) Collection.EL.stream(arrayList2).filter(new Predicate(this) {
            public final lg3 b;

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
                lg3 lg3Var = this.b;
                t87 t87Var = (t87) obj;
                switch (b2) {
                    case 0:
                        long j4 = lg3Var.T1;
                        TLRPC.Peer peer = t87Var.k.peer_id;
                        if ((peer == null || peer.chat_id == (-j4)) && j4 != 0) {
                            return false;
                        }
                        return true;
                    case 1:
                        TLRPC.Peer peer2 = t87Var.k.peer_id;
                        if (peer2 == null) {
                            return false;
                        }
                        long j5 = peer2.chat_id;
                        long j6 = lg3Var.T1;
                        if (j5 != (-j6) || j6 == 0) {
                            return false;
                        }
                        return true;
                    default:
                        TLRPC.Peer peer3 = t87Var.k.peer_id;
                        if (peer3 == null || peer3.chat_id == (-lg3Var.T1)) {
                            return false;
                        }
                        return true;
                }
            }
        }).map(new w00((byte) 6)).collect(Collectors.toCollection(new an1(b)));
        ArrayList arrayList4 = (ArrayList) Collection.EL.stream(arrayList2).filter(new Predicate(this) {
            public final lg3 b;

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
                lg3 lg3Var = this.b;
                t87 t87Var = (t87) obj;
                switch (b2) {
                    case 0:
                        long j4 = lg3Var.T1;
                        TLRPC.Peer peer = t87Var.k.peer_id;
                        if ((peer == null || peer.chat_id == (-j4)) && j4 != 0) {
                            return false;
                        }
                        return true;
                    case 1:
                        TLRPC.Peer peer2 = t87Var.k.peer_id;
                        if (peer2 == null) {
                            return false;
                        }
                        long j5 = peer2.chat_id;
                        long j6 = lg3Var.T1;
                        if (j5 != (-j6) || j6 == 0) {
                            return false;
                        }
                        return true;
                    default:
                        TLRPC.Peer peer3 = t87Var.k.peer_id;
                        if (peer3 == null || peer3.chat_id == (-lg3Var.T1)) {
                            return false;
                        }
                        return true;
                }
            }
        }).map(new w00((byte) 6)).collect(Collectors.toCollection(new an1((byte) 0)));
        TLRPC.Chat chat = this.P1;
        kg3 kg3Var4 = this.a2;
        if (z7) {
            if (!this.u2) {
                kg3Var4.b(new bw2(this, arrayList3, arrayList4, (byte) 6));
            }
            kg3Var = kg3Var4;
        } else {
            if (!arrayList3.isEmpty()) {
                kg3Var = kg3Var4;
                zg7.s1(this.a).X(arrayList3, null, null, -chat.id, this.U1, false, this.V1);
            } else {
                kg3Var = kg3Var4;
            }
            if (!arrayList4.isEmpty()) {
                zg7.s1(this.a).X(arrayList4, null, null, this.T1, this.U1, true, this.V1);
            }
        }
        kg3Var3.c(new gg3(this, (byte) 3));
        for (int i8 = 0; i8 < kg3Var2.g; i8++) {
            if (kg3Var2.d[i8] && ((zArr = kg3Var2.e) == null || zArr[i8])) {
                TLObject tLObject = (TLObject) kg3Var2.c.get(i8);
                ArrayList<Integer> arrayList5 = (ArrayList) Collection.EL.stream(arrayList2).filter(new Predicate(this) {
                    public final lg3 b;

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
                        lg3 lg3Var = this.b;
                        t87 t87Var = (t87) obj;
                        switch (b2) {
                            case 0:
                                long j4 = lg3Var.T1;
                                TLRPC.Peer peer = t87Var.k.peer_id;
                                if ((peer == null || peer.chat_id == (-j4)) && j4 != 0) {
                                    return false;
                                }
                                return true;
                            case 1:
                                TLRPC.Peer peer2 = t87Var.k.peer_id;
                                if (peer2 == null) {
                                    return false;
                                }
                                long j5 = peer2.chat_id;
                                long j6 = lg3Var.T1;
                                if (j5 != (-j6) || j6 == 0) {
                                    return false;
                                }
                                return true;
                            default:
                                TLRPC.Peer peer3 = t87Var.k.peer_id;
                                if (peer3 == null || peer3.chat_id == (-lg3Var.T1)) {
                                    return false;
                                }
                                return true;
                        }
                    }
                }).filter(new zm1(tLObject, (byte) 2)).map(new w00((byte) 6)).collect(Collectors.toCollection(new an1((byte) 0)));
                if (z7 && (tLObject instanceof TLRPC.User) && arrayList5.size() == 1) {
                    TLRPC.TL_messages_reportReaction tL_messages_reportReaction = new TLRPC.TL_messages_reportReaction();
                    tL_messages_reportReaction.peer = zg7.l1(chat);
                    tL_messages_reportReaction.user_id = zg7.s1(this.a).q1((TLRPC.User) tLObject);
                    tL_messages_reportReaction.id = arrayList5.get(0).intValue();
                    ConnectionsManager.getInstance(this.a).sendRequest(tL_messages_reportReaction, null);
                } else {
                    TLRPC.TL_channels_reportSpam tL_channels_reportSpam = new TLRPC.TL_channels_reportSpam();
                    tL_channels_reportSpam.channel = zg7.i1(chat);
                    if (tLObject instanceof TLRPC.User) {
                        tL_channels_reportSpam.participant = zg7.n1((TLRPC.User) tLObject);
                    } else if (tLObject instanceof TLRPC.Chat) {
                        tL_channels_reportSpam.participant = zg7.l1((TLRPC.Chat) tLObject);
                    }
                    tL_channels_reportSpam.id = arrayList5;
                    ConnectionsManager.getInstance(this.a).sendRequest(tL_channels_reportSpam, null);
                }
            }
        }
        if (this.q2) {
            kg3Var.b(new gg3(this, (byte) 0));
            return;
        }
        kg3Var.c(new gg3(this, (byte) 1));
        this.b2.c(new gg3(this, (byte) 2));
    }

    @Override
    public final void dismiss() {
        boolean z;
        SharedPreferences.Editor edit = zg7.s1(this.a).Y3.edit();
        edit.putBoolean("delete_report", this.Z1.a());
        edit.putBoolean("delete_deleteAll", this.a2.a());
        if (!this.X1 && this.c2.a()) {
            z = true;
        } else {
            z = false;
        }
        edit.putBoolean("delete_ban", z);
        edit.apply();
        super.dismiss();
    }

    @Override
    public final void l0() {
        super.l0();
        int v0 = xtb.v0(xtb.a7, this.H0);
        if (v0 != this.x2) {
            this.x2 = v0;
            o0(v0);
        }
    }

    @Override
    public final void show() {
        super.show();
        t31.e();
    }

    @Override
    public final boolean z0(View view, float f, float f2) {
        return !(view instanceof cn2);
    }
}
