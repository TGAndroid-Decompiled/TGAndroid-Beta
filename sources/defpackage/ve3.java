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
public final class ve3 extends oy0 {
    public float A2;
    public int B2;
    public ccc S1;
    public final TLRPC.Chat T1;
    public final TLRPC.Chat U1;
    public final boolean V1;
    public final ArrayList W1;
    public final long X1;
    public final int Y1;
    public final int Z1;
    public final Runnable a2;
    public boolean b2;
    public final boolean c2;
    public final ue3 d2;
    public final ue3 e2;
    public final ue3 f2;
    public final ue3 g2;
    public final boolean[] h2;
    public final boolean[] i2;
    public final boolean j2;
    public boolean k2;
    public final long l2;
    public TL_communities.ParticipantJoinedChats m2;
    public int[] n2;
    public boolean o2;
    public boolean p2;
    public final TLRPC.TL_chatBannedRights q2;
    public final TLRPC.TL_chatBannedRights r2;
    public final ArrayList s2;
    public boolean t2;
    public final boolean u2;
    public final boolean v2;
    public boolean w2;
    public boolean x2;
    public boolean y2;
    public boolean z2;

    public ve3(org.telegram.ui.ActionBar.e r20, org.telegram.tgnet.TLRPC.Chat r21, java.util.ArrayList r22, java.util.ArrayList r23, org.telegram.tgnet.TLRPC.ChannelParticipant[] r24, long r25, int r27, int r28, boolean r29, java.lang.Runnable r30) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ve3.<init>(org.telegram.ui.ActionBar.e, org.telegram.tgnet.TLRPC$Chat, java.util.ArrayList, java.util.ArrayList, org.telegram.tgnet.TLRPC$ChannelParticipant[], long, int, int, boolean, java.lang.Runnable):void");
    }

    @Override
    public final boolean F0(View view, float f, float f2) {
        return !(view instanceof ul2);
    }

    @Override
    public final k99 H0(l99 l99Var) {
        ccc cccVar = new ccc(l99Var, getContext(), this.a, this.r1.getClassGuid(), true, new oe3(this, (byte) 0), this.J0);
        this.S1 = cccVar;
        cccVar.r = false;
        return cccVar;
    }

    @Override
    public final CharSequence K0() {
        int i;
        boolean[] zArr;
        if (this.v2) {
            if (this.x2) {
                return sc6.M0(2131751480, null);
            }
            if (this.y2) {
                return sc6.M0(2131751462, null);
            }
            return sc6.G(1, "DeleteReactionOptionsTitle", new Object[0]);
        }
        int[] iArr = new int[1];
        ArrayList arrayList = this.W1;
        if (arrayList != null) {
            i = arrayList.size();
        } else {
            i = 0;
        }
        iArr[0] = i;
        int[] iArr2 = this.n2;
        if (iArr2 != null && this.p2) {
            if (this.u2) {
                if (this.x2) {
                    for (int i2 : iArr2) {
                        iArr[0] = iArr[0] + i2;
                    }
                }
            } else {
                int i3 = 0;
                while (true) {
                    ue3 ue3Var = this.e2;
                    if (i3 >= ue3Var.g) {
                        break;
                    }
                    if (ue3Var.d[i3] && ((zArr = ue3Var.e) == null || zArr[i3])) {
                        TLObject tLObject = (TLObject) ue3Var.c.get(i3);
                        iArr[0] = iArr[0] + this.n2[i3];
                    }
                    i3++;
                }
            }
        }
        return sc6.G(iArr[0], "DeleteOptionsTitle", new Object[0]);
    }

    public final boolean Z0() {
        TLRPC.TL_chatBannedRights tL_chatBannedRights = this.q2;
        if (tL_chatBannedRights.send_photos && tL_chatBannedRights.send_videos && tL_chatBannedRights.send_stickers && tL_chatBannedRights.send_audios && tL_chatBannedRights.send_docs && tL_chatBannedRights.send_voices && tL_chatBannedRights.send_roundvideos && tL_chatBannedRights.embed_links && tL_chatBannedRights.send_polls && tL_chatBannedRights.send_reactions) {
            return true;
        }
        return false;
    }

    public final void a1(ArrayList arrayList, ue3 ue3Var) {
        boolean z;
        boolean e = ue3Var.e();
        int i = ue3Var.g;
        byte b = ue3Var.a;
        if (e) {
            boolean d = ue3Var.d();
            String str = ue3Var.b;
            boolean z2 = false;
            if (!d) {
                tac z3 = tac.z(b, str);
                if (ue3Var.i > 0) {
                    z2 = true;
                }
                z3.L(z2);
                arrayList.add(z3);
                return;
            }
            int i2 = ue3Var.i;
            if (i2 <= 0) {
                if (ue3Var.e != null) {
                    i2 = ue3Var.h;
                } else {
                    i2 = i;
                }
            }
            String valueOf = String.valueOf(i2);
            tac tacVar = new tac(36);
            tacVar.d = b;
            tacVar.m = str;
            tacVar.p = valueOf;
            if (ue3Var.i > 0) {
                z = true;
            } else {
                z = false;
            }
            tacVar.L(z);
            tacVar.f = ue3Var.f;
            tacVar.E = new ub1(this, ue3Var, (byte) 29);
            arrayList.add(tacVar);
            if (!ue3Var.f) {
                for (int i3 = 0; i3 < i; i3++) {
                    boolean[] zArr = ue3Var.e;
                    if (zArr == null || zArr[i3]) {
                        tac tacVar2 = new tac(37);
                        tacVar2.d = (b << 24) | i3;
                        tacVar2.H = (TLObject) ue3Var.c.get(i3);
                        tacVar2.L(ue3Var.d[i3]);
                        tacVar2.i = 1;
                        arrayList.add(tacVar2);
                    }
                }
            }
        }
    }

    @Override
    public final void b0() {
        Rect rect = gl.Q;
        l99 l99Var = this.n1;
        rect.set(0, 0, l99Var.getMeasuredWidth(), l99Var.getMeasuredHeight() - gl.M(34.0f));
        l99Var.setClipBounds(rect);
    }

    public final void b1(TLObject tLObject, TLRPC.InputPeer inputPeer, int i, int[] iArr) {
        if (tLObject instanceof TLRPC.TL_messages_channelMessages) {
            this.n2[i] = ((TLRPC.TL_messages_channelMessages) tLObject).count - ((int) Collection.EL.stream(this.W1).filter(new am1(inputPeer, (byte) 1)).count());
        }
        int i2 = iArr[0] - 1;
        iArr[0] = i2;
        if (i2 == 0) {
            this.o2 = false;
            this.p2 = true;
            Y0();
        }
    }

    public final void c1() {
        if (this.p2) {
            Y0();
        } else if (!this.o2) {
            this.o2 = true;
            ue3 ue3Var = this.e2;
            int i = ue3Var.g;
            this.n2 = new int[i];
            int[] iArr = {i};
            for (int i2 = 0; i2 < ue3Var.g; i2++) {
                TLRPC.TL_messages_search tL_messages_search = new TLRPC.TL_messages_search();
                tL_messages_search.peer = ce7.l1(this.T1);
                tL_messages_search.q = "";
                TLRPC.InputPeer k1 = ce7.k1((TLObject) ue3Var.c.get(i2));
                tL_messages_search.from_id = k1;
                tL_messages_search.flags |= 1;
                tL_messages_search.filter = new TLRPC.TL_inputMessagesFilterEmpty();
                tL_messages_search.limit = 1;
                ConnectionsManager.getInstance(this.a).sendRequest(tL_messages_search, new kh(this, k1, i2, iArr, (byte) 3));
            }
        }
    }

    public final void d1() {
        boolean z;
        boolean z2;
        boolean z3 = this.b2;
        boolean z4 = false;
        ue3 ue3Var = this.g2;
        if (z3 && ue3Var.e()) {
            if (ue3Var.i > 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            this.z2 = z2;
        }
        if (this.b2 && ue3Var.e() && ue3Var.i == 0) {
            ue3Var.f();
        } else if (!this.b2 && ue3Var.e()) {
            boolean z5 = this.z2;
            if (ue3Var.i > 0) {
                z = true;
            } else {
                z = false;
            }
            if (z5 != z) {
                ue3Var.f();
            }
        }
        if (!this.b2 && ue3Var.e()) {
            if (ue3Var.i > 0) {
                z4 = true;
            }
            this.z2 = z4;
        }
    }

    @Override
    public final void dismiss() {
        boolean z;
        SharedPreferences.Editor edit = ce7.s1(this.a).Y3.edit();
        edit.putBoolean("delete_report", this.d2.a());
        edit.putBoolean("delete_deleteAll", this.e2.a());
        if (!this.b2 && this.g2.a()) {
            z = true;
        } else {
            z = false;
        }
        edit.putBoolean("delete_ban", z);
        edit.apply();
        super.dismiss();
    }

    public final void e1(boolean z) {
        String str;
        boolean z2;
        int i;
        final byte b;
        ue3 ue3Var;
        boolean[] zArr;
        TL_communities.ParticipantJoinedChats participantJoinedChats;
        int i2;
        boolean z3;
        CharSequence charSequence;
        long j = this.l2;
        boolean z4 = true;
        boolean z5 = false;
        if (z && this.k2 && (participantJoinedChats = this.m2) != null && !participantJoinedChats.creator_chat_ids.isEmpty()) {
            Context context = getContext();
            kqb kqbVar = this.J0;
            int i3 = this.a;
            ArrayList<Long> arrayList = this.m2.creator_chat_ids;
            qe3 qe3Var = new qe3(this, (byte) 6);
            pe3 pe3Var = new pe3(this, (byte) 0);
            Pattern pattern = ij.a;
            LinearLayout j2 = ck9.j(context, 1);
            hd[] hdVarArr = new hd[1];
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, kqbVar, context);
            String M0 = sc6.M0(2131751912, null);
            hd hdVar = alertDialog$Builder.a;
            hdVar.S = M0;
            hdVar.U = gl.T2(sc6.G(arrayList.size(), "CommunityBanWarningMessage", fg3.r(i3, j)));
            alertDialog$Builder.j(sc6.M0(2131753714, null), new m0(pe3Var, (byte) 13));
            alertDialog$Builder.g(sc6.M0(2131752562, null), null);
            alertDialog$Builder.n(j2);
            int size = arrayList.size();
            int i4 = 0;
            while (i4 < size) {
                Long l = arrayList.get(i4);
                i4++;
                Long l2 = l;
                hd hdVar2 = hdVar;
                long longValue = l2.longValue();
                TLRPC.Chat M02 = ce7.s1(i3).M0(l2);
                TLRPC.ChatFull N0 = ce7.s1(i3).N0(longValue);
                if (M02 == null) {
                    hdVar = hdVar2;
                } else {
                    c81 c81Var = new c81(kqbVar, context, z4);
                    ((TextView) c81Var.c).setText(fg3.l(M02));
                    TextView textView = (TextView) c81Var.d;
                    if (N0 != null) {
                        i2 = size;
                        z3 = false;
                        charSequence = sc6.G(N0.participants_count, "Members", new Object[0]);
                    } else {
                        i2 = size;
                        z3 = false;
                        charSequence = null;
                    }
                    textView.setText(charSequence);
                    ((de0) c81Var.b).g(M02, new rb0(M02));
                    c81Var.setBackground(pqb.L0(z3));
                    c81Var.setOnClickListener(new cg(hdVarArr, qe3Var, longValue, (byte) 0));
                    j2.addView(c81Var, que.o(-1, -2));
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
                nrb.X(textView2, pqb.q7, null);
                return;
            }
            return;
        }
        dismiss();
        Runnable runnable = this.a2;
        if (runnable != null) {
            runnable.run();
        }
        ue3 ue3Var2 = this.d2;
        int i5 = ue3Var2.i;
        if (i5 > 0) {
            str = sc6.G(i5, "UsersReported", new Object[0]);
        } else {
            str = "";
        }
        ue3 ue3Var3 = this.g2;
        if (ue3Var3.i > 0) {
            if (!TextUtils.isEmpty(str)) {
                str = str.concat("\n");
            }
            boolean z6 = this.b2;
            int i6 = ue3Var3.i;
            if (z6) {
                str = str.concat(sc6.G(i6, "UsersRestricted", new Object[0]));
            } else {
                str = str.concat(sc6.G(i6, "UsersBanned", new Object[0]));
            }
        }
        boolean z7 = this.v2;
        if (z7 && !this.x2) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (ue3Var3.i > 0) {
            i = 2131624049;
        } else {
            i = 2131623990;
        }
        boolean isEmpty = TextUtils.isEmpty(str);
        int i7 = 2131748206;
        e eVar = this.r1;
        if (isEmpty) {
            e31 b0 = e31.b0(eVar);
            if (z2) {
                i7 = 2131746100;
            }
            ks2.v(null, i7, b0, i, 36);
        } else {
            e31 b02 = e31.b0(eVar);
            if (z2) {
                i7 = 2131746100;
            }
            b02.I(i, sc6.M0(i7, null), str).j();
        }
        if (j != 0 && this.k2) {
            ce7 s1 = ce7.s1(this.a);
            long j3 = this.U1.id;
            b = 0;
            pp0 pp0Var = new pp0((byte) 0);
            TL_communities.TL_communities_toggleParticipantBanned tL_communities_toggleParticipantBanned = new TL_communities.TL_communities_toggleParticipantBanned();
            tL_communities_toggleParticipantBanned.community = s1.h1(j3);
            tL_communities_toggleParticipantBanned.participant = s1.j1(j);
            tL_communities_toggleParticipantBanned.unban = false;
            s1.getConnectionsManager().sendRequestTyped(tL_communities_toggleParticipantBanned, new hc((byte) 0), new jy(s1, j3, pp0Var));
        } else {
            b = 0;
        }
        ArrayList arrayList2 = this.W1;
        ArrayList arrayList3 = (ArrayList) Collection.EL.stream(arrayList2).filter(new Predicate(this) {
            public final ve3 b;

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
                ve3 ve3Var = this.b;
                y57 y57Var = (y57) obj;
                switch (b2) {
                    case 0:
                        long j4 = ve3Var.X1;
                        TLRPC.Peer peer = y57Var.k.peer_id;
                        if ((peer == null || peer.chat_id == (-j4)) && j4 != 0) {
                            return false;
                        }
                        return true;
                    case 1:
                        TLRPC.Peer peer2 = y57Var.k.peer_id;
                        if (peer2 == null) {
                            return false;
                        }
                        long j5 = peer2.chat_id;
                        long j6 = ve3Var.X1;
                        if (j5 != (-j6) || j6 == 0) {
                            return false;
                        }
                        return true;
                    default:
                        TLRPC.Peer peer3 = y57Var.k.peer_id;
                        if (peer3 == null || peer3.chat_id == (-ve3Var.X1)) {
                            return false;
                        }
                        return true;
                }
            }
        }).map(new xz((byte) 6)).collect(Collectors.toCollection(new bm1(b)));
        ArrayList arrayList4 = (ArrayList) Collection.EL.stream(arrayList2).filter(new Predicate(this) {
            public final ve3 b;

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
                ve3 ve3Var = this.b;
                y57 y57Var = (y57) obj;
                switch (b2) {
                    case 0:
                        long j4 = ve3Var.X1;
                        TLRPC.Peer peer = y57Var.k.peer_id;
                        if ((peer == null || peer.chat_id == (-j4)) && j4 != 0) {
                            return false;
                        }
                        return true;
                    case 1:
                        TLRPC.Peer peer2 = y57Var.k.peer_id;
                        if (peer2 == null) {
                            return false;
                        }
                        long j5 = peer2.chat_id;
                        long j6 = ve3Var.X1;
                        if (j5 != (-j6) || j6 == 0) {
                            return false;
                        }
                        return true;
                    default:
                        TLRPC.Peer peer3 = y57Var.k.peer_id;
                        if (peer3 == null || peer3.chat_id == (-ve3Var.X1)) {
                            return false;
                        }
                        return true;
                }
            }
        }).map(new xz((byte) 6)).collect(Collectors.toCollection(new bm1((byte) 0)));
        TLRPC.Chat chat = this.T1;
        ue3 ue3Var4 = this.e2;
        if (z7) {
            if (!this.y2) {
                ue3Var4.b(new ou2(this, arrayList3, arrayList4, (byte) 6));
            }
            ue3Var = ue3Var4;
        } else {
            if (!arrayList3.isEmpty()) {
                ue3Var = ue3Var4;
                ce7.s1(this.a).X(arrayList3, null, null, -chat.id, this.Y1, false, this.Z1);
            } else {
                ue3Var = ue3Var4;
            }
            if (!arrayList4.isEmpty()) {
                ce7.s1(this.a).X(arrayList4, null, null, this.X1, this.Y1, true, this.Z1);
            }
        }
        ue3Var3.c(new qe3(this, (byte) 3));
        for (int i8 = 0; i8 < ue3Var2.g; i8++) {
            if (ue3Var2.d[i8] && ((zArr = ue3Var2.e) == null || zArr[i8])) {
                TLObject tLObject = (TLObject) ue3Var2.c.get(i8);
                ArrayList<Integer> arrayList5 = (ArrayList) Collection.EL.stream(arrayList2).filter(new Predicate(this) {
                    public final ve3 b;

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
                        ve3 ve3Var = this.b;
                        y57 y57Var = (y57) obj;
                        switch (b2) {
                            case 0:
                                long j4 = ve3Var.X1;
                                TLRPC.Peer peer = y57Var.k.peer_id;
                                if ((peer == null || peer.chat_id == (-j4)) && j4 != 0) {
                                    return false;
                                }
                                return true;
                            case 1:
                                TLRPC.Peer peer2 = y57Var.k.peer_id;
                                if (peer2 == null) {
                                    return false;
                                }
                                long j5 = peer2.chat_id;
                                long j6 = ve3Var.X1;
                                if (j5 != (-j6) || j6 == 0) {
                                    return false;
                                }
                                return true;
                            default:
                                TLRPC.Peer peer3 = y57Var.k.peer_id;
                                if (peer3 == null || peer3.chat_id == (-ve3Var.X1)) {
                                    return false;
                                }
                                return true;
                        }
                    }
                }).filter(new am1(tLObject, (byte) 2)).map(new xz((byte) 6)).collect(Collectors.toCollection(new bm1((byte) 0)));
                if (z7 && (tLObject instanceof TLRPC.User) && arrayList5.size() == 1) {
                    TLRPC.TL_messages_reportReaction tL_messages_reportReaction = new TLRPC.TL_messages_reportReaction();
                    tL_messages_reportReaction.peer = ce7.l1(chat);
                    tL_messages_reportReaction.user_id = ce7.s1(this.a).q1((TLRPC.User) tLObject);
                    tL_messages_reportReaction.id = arrayList5.get(0).intValue();
                    ConnectionsManager.getInstance(this.a).sendRequest(tL_messages_reportReaction, null);
                } else {
                    TLRPC.TL_channels_reportSpam tL_channels_reportSpam = new TLRPC.TL_channels_reportSpam();
                    tL_channels_reportSpam.channel = ce7.i1(chat);
                    if (tLObject instanceof TLRPC.User) {
                        tL_channels_reportSpam.participant = ce7.n1((TLRPC.User) tLObject);
                    } else if (tLObject instanceof TLRPC.Chat) {
                        tL_channels_reportSpam.participant = ce7.l1((TLRPC.Chat) tLObject);
                    }
                    tL_channels_reportSpam.id = arrayList5;
                    ConnectionsManager.getInstance(this.a).sendRequest(tL_channels_reportSpam, null);
                }
            }
        }
        if (this.u2) {
            ue3Var.b(new qe3(this, (byte) 0));
            return;
        }
        ue3Var.c(new qe3(this, (byte) 1));
        this.f2.c(new qe3(this, (byte) 2));
    }

    @Override
    public final void p0() {
        super.p0();
        int v0 = pqb.v0(pqb.a7, this.J0);
        if (v0 != this.B2) {
            this.B2 = v0;
            s0(v0);
        }
    }

    @Override
    public final void show() {
        super.show();
        w21.e();
    }
}
