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
public final class sf3 extends zy0 {
    public lec O1;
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
    public final rf3 Z1;
    public final rf3 a2;
    public final rf3 b2;
    public final rf3 c2;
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

    public sf3(org.telegram.ui.ActionBar.e r20, org.telegram.tgnet.TLRPC.Chat r21, java.util.ArrayList r22, java.util.ArrayList r23, org.telegram.tgnet.TLRPC.ChannelParticipant[] r24, long r25, int r27, int r28, boolean r29, java.lang.Runnable r30) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sf3.<init>(org.telegram.ui.ActionBar.e, org.telegram.tgnet.TLRPC$Chat, java.util.ArrayList, java.util.ArrayList, org.telegram.tgnet.TLRPC$ChannelParticipant[], long, int, int, boolean, java.lang.Runnable):void");
    }

    @Override
    public final pb9 B0(qb9 qb9Var) {
        lec lecVar = new lec(qb9Var, getContext(), this.a, this.n1.getClassGuid(), true, new lf3(this, (byte) 0), this.H0);
        this.O1 = lecVar;
        lecVar.r = false;
        return lecVar;
    }

    @Override
    public final CharSequence E0() {
        int i;
        boolean[] zArr;
        if (this.r2) {
            if (this.t2) {
                return ue6.M0(2131751480, null);
            }
            if (this.u2) {
                return ue6.M0(2131751462, null);
            }
            return ue6.G(1, "DeleteReactionOptionsTitle", new Object[0]);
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
                    rf3 rf3Var = this.a2;
                    if (i3 >= rf3Var.g) {
                        break;
                    }
                    if (rf3Var.d[i3] && ((zArr = rf3Var.e) == null || zArr[i3])) {
                        TLObject tLObject = (TLObject) rf3Var.c.get(i3);
                        iArr[0] = iArr[0] + this.j2[i3];
                    }
                    i3++;
                }
            }
        }
        return ue6.G(iArr[0], "DeleteOptionsTitle", new Object[0]);
    }

    public final boolean T0() {
        TLRPC.TL_chatBannedRights tL_chatBannedRights = this.m2;
        if (tL_chatBannedRights.send_photos && tL_chatBannedRights.send_videos && tL_chatBannedRights.send_stickers && tL_chatBannedRights.send_audios && tL_chatBannedRights.send_docs && tL_chatBannedRights.send_voices && tL_chatBannedRights.send_roundvideos && tL_chatBannedRights.embed_links && tL_chatBannedRights.send_polls && tL_chatBannedRights.send_reactions) {
            return true;
        }
        return false;
    }

    public final void U0(ArrayList arrayList, rf3 rf3Var) {
        boolean z;
        boolean e = rf3Var.e();
        int i = rf3Var.g;
        byte b = rf3Var.a;
        if (e) {
            boolean d = rf3Var.d();
            String str = rf3Var.b;
            boolean z2 = false;
            if (!d) {
                cdc z3 = cdc.z(b, str);
                if (rf3Var.i > 0) {
                    z2 = true;
                }
                z3.L(z2);
                arrayList.add(z3);
                return;
            }
            int i2 = rf3Var.i;
            if (i2 <= 0) {
                if (rf3Var.e != null) {
                    i2 = rf3Var.h;
                } else {
                    i2 = i;
                }
            }
            String valueOf = String.valueOf(i2);
            cdc cdcVar = new cdc(36);
            cdcVar.d = b;
            cdcVar.m = str;
            cdcVar.p = valueOf;
            if (rf3Var.i > 0) {
                z = true;
            } else {
                z = false;
            }
            cdcVar.L(z);
            cdcVar.f = rf3Var.f;
            cdcVar.E = new fc1(this, rf3Var, (byte) 29);
            arrayList.add(cdcVar);
            if (!rf3Var.f) {
                for (int i3 = 0; i3 < i; i3++) {
                    boolean[] zArr = rf3Var.e;
                    if (zArr == null || zArr[i3]) {
                        cdc cdcVar2 = new cdc(37);
                        cdcVar2.d = (b << 24) | i3;
                        cdcVar2.H = (TLObject) rf3Var.c.get(i3);
                        cdcVar2.L(rf3Var.d[i3]);
                        cdcVar2.i = 1;
                        arrayList.add(cdcVar2);
                    }
                }
            }
        }
    }

    public final void V0(TLObject tLObject, TLRPC.InputPeer inputPeer, int i, int[] iArr) {
        if (tLObject instanceof TLRPC.TL_messages_channelMessages) {
            this.j2[i] = ((TLRPC.TL_messages_channelMessages) tLObject).count - ((int) Collection.EL.stream(this.S1).filter(new mm1(inputPeer, (byte) 1)).count());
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
            rf3 rf3Var = this.a2;
            int i = rf3Var.g;
            this.j2 = new int[i];
            int[] iArr = {i};
            for (int i2 = 0; i2 < rf3Var.g; i2++) {
                TLRPC.TL_messages_search tL_messages_search = new TLRPC.TL_messages_search();
                tL_messages_search.peer = fg7.l1(this.P1);
                tL_messages_search.q = "";
                TLRPC.InputPeer k1 = fg7.k1((TLObject) rf3Var.c.get(i2));
                tL_messages_search.from_id = k1;
                tL_messages_search.flags |= 1;
                tL_messages_search.filter = new TLRPC.TL_inputMessagesFilterEmpty();
                tL_messages_search.limit = 1;
                ConnectionsManager.getInstance(this.a).sendRequest(tL_messages_search, new kh(this, k1, i2, iArr, (byte) 3));
            }
        }
    }

    public final void X0() {
        boolean z;
        boolean z2;
        boolean z3 = this.X1;
        boolean z4 = false;
        rf3 rf3Var = this.c2;
        if (z3 && rf3Var.e()) {
            if (rf3Var.i > 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            this.v2 = z2;
        }
        if (this.X1 && rf3Var.e() && rf3Var.i == 0) {
            rf3Var.f();
        } else if (!this.X1 && rf3Var.e()) {
            boolean z5 = this.v2;
            if (rf3Var.i > 0) {
                z = true;
            } else {
                z = false;
            }
            if (z5 != z) {
                rf3Var.f();
            }
        }
        if (!this.X1 && rf3Var.e()) {
            if (rf3Var.i > 0) {
                z4 = true;
            }
            this.v2 = z4;
        }
    }

    @Override
    public final void Y() {
        Rect rect = gl.Q;
        qb9 qb9Var = this.j1;
        rect.set(0, 0, qb9Var.getMeasuredWidth(), qb9Var.getMeasuredHeight() - gl.M(34.0f));
        qb9Var.setClipBounds(rect);
    }

    public final void Y0(boolean z) {
        String str;
        boolean z2;
        int i;
        final byte b;
        rf3 rf3Var;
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
            vsb vsbVar = this.H0;
            int i3 = this.a;
            ArrayList<Long> arrayList = this.i2.creator_chat_ids;
            nf3 nf3Var = new nf3(this, (byte) 6);
            mf3 mf3Var = new mf3(this, (byte) 0);
            Pattern pattern = ij.a;
            LinearLayout i4 = jm9.i(context, 1);
            hd[] hdVarArr = new hd[1];
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, vsbVar, context);
            String M0 = ue6.M0(2131751912, null);
            hd hdVar = alertDialog$Builder.a;
            hdVar.S = M0;
            hdVar.U = gl.T2(ue6.G(arrayList.size(), "CommunityBanWarningMessage", bh3.r(i3, j)));
            alertDialog$Builder.j(ue6.M0(2131753714, null), new m0(mf3Var, (byte) 13));
            alertDialog$Builder.g(ue6.M0(2131752562, null), null);
            alertDialog$Builder.n(i4);
            int size = arrayList.size();
            int i5 = 0;
            while (i5 < size) {
                Long l = arrayList.get(i5);
                i5++;
                Long l2 = l;
                hd hdVar2 = hdVar;
                long longValue = l2.longValue();
                TLRPC.Chat M02 = fg7.s1(i3).M0(l2);
                TLRPC.ChatFull N0 = fg7.s1(i3).N0(longValue);
                if (M02 == null) {
                    hdVar = hdVar2;
                } else {
                    o81 o81Var = new o81(vsbVar, context, z4);
                    ((TextView) o81Var.c).setText(bh3.l(M02));
                    TextView textView = (TextView) o81Var.d;
                    if (N0 != null) {
                        i2 = size;
                        z3 = false;
                        charSequence = ue6.G(N0.participants_count, "Members", new Object[0]);
                    } else {
                        i2 = size;
                        z3 = false;
                        charSequence = null;
                    }
                    textView.setText(charSequence);
                    ((ne0) o81Var.b).g(M02, new bc0(M02));
                    o81Var.setBackground(zsb.L0(z3));
                    o81Var.setOnClickListener(new cg(hdVarArr, nf3Var, longValue, (byte) 0));
                    i4.addView(o81Var, rxe.o(-1, -2));
                    hdVar = hdVar2;
                    z5 = z3;
                    z4 = true;
                    size = i2;
                }
            }
            hd hdVar3 = hdVar;
            hdVarArr[z5 ? 1 : 0] = hdVar3;
            hdVar3.show();
            TextView textView2 = (TextView) hdVar3.c(-1);
            if (textView2 != null) {
                xtb.X(textView2, zsb.q7, null);
                return;
            }
            return;
        }
        dismiss();
        Runnable runnable = this.W1;
        if (runnable != null) {
            runnable.run();
        }
        rf3 rf3Var2 = this.Z1;
        int i6 = rf3Var2.i;
        if (i6 > 0) {
            str = ue6.G(i6, "UsersReported", new Object[0]);
        } else {
            str = "";
        }
        rf3 rf3Var3 = this.c2;
        if (rf3Var3.i > 0) {
            if (!TextUtils.isEmpty(str)) {
                str = str.concat("\n");
            }
            boolean z6 = this.X1;
            int i7 = rf3Var3.i;
            if (z6) {
                str = str.concat(ue6.G(i7, "UsersRestricted", new Object[0]));
            } else {
                str = str.concat(ue6.G(i7, "UsersBanned", new Object[0]));
            }
        }
        boolean z7 = this.r2;
        if (z7 && !this.t2) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (rf3Var3.i > 0) {
            i = 2131624049;
        } else {
            i = 2131623990;
        }
        boolean isEmpty = TextUtils.isEmpty(str);
        int i8 = 2131748206;
        e eVar = this.n1;
        if (isEmpty) {
            p31 b0 = p31.b0(eVar);
            if (z2) {
                i8 = 2131746100;
            }
            et2.u(null, i8, b0, i, 36);
        } else {
            p31 b02 = p31.b0(eVar);
            if (z2) {
                i8 = 2131746100;
            }
            b02.I(i, ue6.M0(i8, null), str).j();
        }
        if (j != 0 && this.g2) {
            fg7 s1 = fg7.s1(this.a);
            long j2 = this.Q1.id;
            b = 0;
            aq0 aq0Var = new aq0((byte) 0);
            TL_communities.TL_communities_toggleParticipantBanned tL_communities_toggleParticipantBanned = new TL_communities.TL_communities_toggleParticipantBanned();
            tL_communities_toggleParticipantBanned.community = s1.h1(j2);
            tL_communities_toggleParticipantBanned.participant = s1.j1(j);
            tL_communities_toggleParticipantBanned.unban = false;
            s1.getConnectionsManager().sendRequestTyped(tL_communities_toggleParticipantBanned, new hc((byte) 0), new vy(s1, j2, aq0Var));
        } else {
            b = 0;
        }
        ArrayList arrayList2 = this.S1;
        ArrayList arrayList3 = (ArrayList) Collection.EL.stream(arrayList2).filter(new Predicate(this) {
            public final sf3 b;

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
                sf3 sf3Var = this.b;
                z77 z77Var = (z77) obj;
                switch (b2) {
                    case 0:
                        long j3 = sf3Var.T1;
                        TLRPC.Peer peer = z77Var.k.peer_id;
                        if ((peer == null || peer.chat_id == (-j3)) && j3 != 0) {
                            return false;
                        }
                        return true;
                    case 1:
                        TLRPC.Peer peer2 = z77Var.k.peer_id;
                        if (peer2 == null) {
                            return false;
                        }
                        long j4 = peer2.chat_id;
                        long j5 = sf3Var.T1;
                        if (j4 != (-j5) || j5 == 0) {
                            return false;
                        }
                        return true;
                    default:
                        TLRPC.Peer peer3 = z77Var.k.peer_id;
                        if (peer3 == null || peer3.chat_id == (-sf3Var.T1)) {
                            return false;
                        }
                        return true;
                }
            }
        }).map(new j00((byte) 6)).collect(Collectors.toCollection(new nm1(b)));
        ArrayList arrayList4 = (ArrayList) Collection.EL.stream(arrayList2).filter(new Predicate(this) {
            public final sf3 b;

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
                sf3 sf3Var = this.b;
                z77 z77Var = (z77) obj;
                switch (b2) {
                    case 0:
                        long j3 = sf3Var.T1;
                        TLRPC.Peer peer = z77Var.k.peer_id;
                        if ((peer == null || peer.chat_id == (-j3)) && j3 != 0) {
                            return false;
                        }
                        return true;
                    case 1:
                        TLRPC.Peer peer2 = z77Var.k.peer_id;
                        if (peer2 == null) {
                            return false;
                        }
                        long j4 = peer2.chat_id;
                        long j5 = sf3Var.T1;
                        if (j4 != (-j5) || j5 == 0) {
                            return false;
                        }
                        return true;
                    default:
                        TLRPC.Peer peer3 = z77Var.k.peer_id;
                        if (peer3 == null || peer3.chat_id == (-sf3Var.T1)) {
                            return false;
                        }
                        return true;
                }
            }
        }).map(new j00((byte) 6)).collect(Collectors.toCollection(new nm1((byte) 0)));
        TLRPC.Chat chat = this.P1;
        rf3 rf3Var4 = this.a2;
        if (z7) {
            if (!this.u2) {
                rf3Var4.b(new iv2(this, arrayList3, arrayList4, (byte) 6));
            }
            rf3Var = rf3Var4;
        } else {
            if (!arrayList3.isEmpty()) {
                rf3Var = rf3Var4;
                fg7.s1(this.a).X(arrayList3, null, null, -chat.id, this.U1, false, this.V1);
            } else {
                rf3Var = rf3Var4;
            }
            if (!arrayList4.isEmpty()) {
                fg7.s1(this.a).X(arrayList4, null, null, this.T1, this.U1, true, this.V1);
            }
        }
        rf3Var3.c(new nf3(this, (byte) 3));
        for (int i9 = 0; i9 < rf3Var2.g; i9++) {
            if (rf3Var2.d[i9] && ((zArr = rf3Var2.e) == null || zArr[i9])) {
                TLObject tLObject = (TLObject) rf3Var2.c.get(i9);
                ArrayList<Integer> arrayList5 = (ArrayList) Collection.EL.stream(arrayList2).filter(new Predicate(this) {
                    public final sf3 b;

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
                        sf3 sf3Var = this.b;
                        z77 z77Var = (z77) obj;
                        switch (b2) {
                            case 0:
                                long j3 = sf3Var.T1;
                                TLRPC.Peer peer = z77Var.k.peer_id;
                                if ((peer == null || peer.chat_id == (-j3)) && j3 != 0) {
                                    return false;
                                }
                                return true;
                            case 1:
                                TLRPC.Peer peer2 = z77Var.k.peer_id;
                                if (peer2 == null) {
                                    return false;
                                }
                                long j4 = peer2.chat_id;
                                long j5 = sf3Var.T1;
                                if (j4 != (-j5) || j5 == 0) {
                                    return false;
                                }
                                return true;
                            default:
                                TLRPC.Peer peer3 = z77Var.k.peer_id;
                                if (peer3 == null || peer3.chat_id == (-sf3Var.T1)) {
                                    return false;
                                }
                                return true;
                        }
                    }
                }).filter(new mm1(tLObject, (byte) 2)).map(new j00((byte) 6)).collect(Collectors.toCollection(new nm1((byte) 0)));
                if (z7 && (tLObject instanceof TLRPC.User) && arrayList5.size() == 1) {
                    TLRPC.TL_messages_reportReaction tL_messages_reportReaction = new TLRPC.TL_messages_reportReaction();
                    tL_messages_reportReaction.peer = fg7.l1(chat);
                    tL_messages_reportReaction.user_id = fg7.s1(this.a).q1((TLRPC.User) tLObject);
                    tL_messages_reportReaction.id = arrayList5.get(0).intValue();
                    ConnectionsManager.getInstance(this.a).sendRequest(tL_messages_reportReaction, null);
                } else {
                    TLRPC.TL_channels_reportSpam tL_channels_reportSpam = new TLRPC.TL_channels_reportSpam();
                    tL_channels_reportSpam.channel = fg7.i1(chat);
                    if (tLObject instanceof TLRPC.User) {
                        tL_channels_reportSpam.participant = fg7.n1((TLRPC.User) tLObject);
                    } else if (tLObject instanceof TLRPC.Chat) {
                        tL_channels_reportSpam.participant = fg7.l1((TLRPC.Chat) tLObject);
                    }
                    tL_channels_reportSpam.id = arrayList5;
                    ConnectionsManager.getInstance(this.a).sendRequest(tL_channels_reportSpam, null);
                }
            }
        }
        if (this.q2) {
            rf3Var.b(new nf3(this, (byte) 0));
            return;
        }
        rf3Var.c(new nf3(this, (byte) 1));
        this.b2.c(new nf3(this, (byte) 2));
    }

    @Override
    public final void dismiss() {
        boolean z;
        SharedPreferences.Editor edit = fg7.s1(this.a).Y3.edit();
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
        int v0 = zsb.v0(zsb.a7, this.H0);
        if (v0 != this.x2) {
            this.x2 = v0;
            o0(v0);
        }
    }

    @Override
    public final void show() {
        super.show();
        h31.e();
    }

    @Override
    public final boolean z0(View view, float f, float f2) {
        return !(view instanceof om2);
    }
}
