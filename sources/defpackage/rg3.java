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
public final class rg3 extends rz0 {
    public hhc O1;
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
    public final qg3 Z1;
    public final qg3 a2;
    public final qg3 b2;
    public final qg3 c2;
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

    public rg3(org.telegram.ui.ActionBar.e r20, org.telegram.tgnet.TLRPC.Chat r21, java.util.ArrayList r22, java.util.ArrayList r23, org.telegram.tgnet.TLRPC.ChannelParticipant[] r24, long r25, int r27, int r28, boolean r29, java.lang.Runnable r30) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rg3.<init>(org.telegram.ui.ActionBar.e, org.telegram.tgnet.TLRPC$Chat, java.util.ArrayList, java.util.ArrayList, org.telegram.tgnet.TLRPC$ChannelParticipant[], long, int, int, boolean, java.lang.Runnable):void");
    }

    @Override
    public final be9 B0(ce9 ce9Var) {
        hhc hhcVar = new hhc(ce9Var, getContext(), this.a, this.n1.getClassGuid(), true, new kg3(this, (byte) 0), this.H0);
        this.O1 = hhcVar;
        hhcVar.r = false;
        return hhcVar;
    }

    @Override
    public final CharSequence E0() {
        int i;
        boolean[] zArr;
        if (this.r2) {
            if (this.t2) {
                return fg6.M0(2131751481, null);
            }
            if (this.u2) {
                return fg6.M0(2131751463, null);
            }
            return fg6.G(1, "DeleteReactionOptionsTitle", new Object[0]);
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
                    qg3 qg3Var = this.a2;
                    if (i3 >= qg3Var.g) {
                        break;
                    }
                    if (qg3Var.d[i3] && ((zArr = qg3Var.e) == null || zArr[i3])) {
                        TLObject tLObject = (TLObject) qg3Var.c.get(i3);
                        iArr[0] = iArr[0] + this.j2[i3];
                    }
                    i3++;
                }
            }
        }
        return fg6.G(iArr[0], "DeleteOptionsTitle", new Object[0]);
    }

    public final boolean T0() {
        TLRPC.TL_chatBannedRights tL_chatBannedRights = this.m2;
        if (tL_chatBannedRights.send_photos && tL_chatBannedRights.send_videos && tL_chatBannedRights.send_stickers && tL_chatBannedRights.send_audios && tL_chatBannedRights.send_docs && tL_chatBannedRights.send_voices && tL_chatBannedRights.send_roundvideos && tL_chatBannedRights.embed_links && tL_chatBannedRights.send_polls && tL_chatBannedRights.send_reactions) {
            return true;
        }
        return false;
    }

    public final void U0(ArrayList arrayList, qg3 qg3Var) {
        boolean z;
        boolean e = qg3Var.e();
        int i = qg3Var.g;
        byte b = qg3Var.a;
        if (e) {
            boolean d = qg3Var.d();
            String str = qg3Var.b;
            boolean z2 = false;
            if (!d) {
                yfc A = yfc.A(b, str);
                if (qg3Var.i > 0) {
                    z2 = true;
                }
                A.M(z2);
                arrayList.add(A);
                return;
            }
            int i2 = qg3Var.i;
            if (i2 <= 0) {
                if (qg3Var.e != null) {
                    i2 = qg3Var.h;
                } else {
                    i2 = i;
                }
            }
            String valueOf = String.valueOf(i2);
            yfc yfcVar = new yfc(36);
            yfcVar.d = b;
            yfcVar.m = str;
            yfcVar.p = valueOf;
            if (qg3Var.i > 0) {
                z = true;
            } else {
                z = false;
            }
            yfcVar.M(z);
            yfcVar.f = qg3Var.f;
            yfcVar.E = new xc1(this, qg3Var, (byte) 29);
            arrayList.add(yfcVar);
            if (!qg3Var.f) {
                for (int i3 = 0; i3 < i; i3++) {
                    boolean[] zArr = qg3Var.e;
                    if (zArr == null || zArr[i3]) {
                        yfc yfcVar2 = new yfc(37);
                        yfcVar2.d = (b << 24) | i3;
                        yfcVar2.H = (TLObject) qg3Var.c.get(i3);
                        yfcVar2.M(qg3Var.d[i3]);
                        yfcVar2.i = 1;
                        arrayList.add(yfcVar2);
                    }
                }
            }
        }
    }

    public final void V0(TLObject tLObject, TLRPC.InputPeer inputPeer, int i, int[] iArr) {
        if (tLObject instanceof TLRPC.TL_messages_channelMessages) {
            this.j2[i] = ((TLRPC.TL_messages_channelMessages) tLObject).count - ((int) Collection.EL.stream(this.S1).filter(new fn1(inputPeer, (byte) 1)).count());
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
            qg3 qg3Var = this.a2;
            int i = qg3Var.g;
            this.j2 = new int[i];
            int[] iArr = {i};
            for (int i2 = 0; i2 < qg3Var.g; i2++) {
                TLRPC.TL_messages_search tL_messages_search = new TLRPC.TL_messages_search();
                tL_messages_search.peer = qh7.l1(this.P1);
                tL_messages_search.q = "";
                TLRPC.InputPeer k1 = qh7.k1((TLObject) qg3Var.c.get(i2));
                tL_messages_search.from_id = k1;
                tL_messages_search.flags |= 1;
                tL_messages_search.filter = new TLRPC.TL_inputMessagesFilterEmpty();
                tL_messages_search.limit = 1;
                ConnectionsManager.getInstance(this.a).sendRequest(tL_messages_search, new zh(this, k1, i2, iArr, (byte) 3));
            }
        }
    }

    public final void X0() {
        boolean z;
        boolean z2;
        boolean z3 = this.X1;
        boolean z4 = false;
        qg3 qg3Var = this.c2;
        if (z3 && qg3Var.e()) {
            if (qg3Var.i > 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            this.v2 = z2;
        }
        if (this.X1 && qg3Var.e() && qg3Var.i == 0) {
            qg3Var.f();
        } else if (!this.X1 && qg3Var.e()) {
            boolean z5 = this.v2;
            if (qg3Var.i > 0) {
                z = true;
            } else {
                z = false;
            }
            if (z5 != z) {
                qg3Var.f();
            }
        }
        if (!this.X1 && qg3Var.e()) {
            if (qg3Var.i > 0) {
                z4 = true;
            }
            this.v2 = z4;
        }
    }

    @Override
    public final void Y() {
        Rect rect = ul.Q;
        ce9 ce9Var = this.j1;
        rect.set(0, 0, ce9Var.getMeasuredWidth(), ce9Var.getMeasuredHeight() - ul.M(34.0f));
        ce9Var.setClipBounds(rect);
    }

    public final void Y0(boolean z) {
        String str;
        boolean z2;
        int i;
        final byte b;
        qg3 qg3Var;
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
            nvb nvbVar = this.H0;
            int i3 = this.a;
            ArrayList<Long> arrayList = this.i2.creator_chat_ids;
            mg3 mg3Var = new mg3(this, (byte) 6);
            lg3 lg3Var = new lg3(this, (byte) 0);
            Pattern pattern = xj.a;
            LinearLayout j2 = to9.j(context, 1);
            wd[] wdVarArr = new wd[1];
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, nvbVar, context);
            String M0 = fg6.M0(2131751913, null);
            wd wdVar = alertDialog$Builder.a;
            wdVar.S = M0;
            wdVar.U = ul.U2(fg6.G(arrayList.size(), "CommunityBanWarningMessage", ai3.r(i3, j)));
            alertDialog$Builder.j(fg6.M0(2131753714, null), new m0(lg3Var, (byte) 12));
            alertDialog$Builder.g(fg6.M0(2131752563, null), null);
            alertDialog$Builder.n(j2);
            int size = arrayList.size();
            int i4 = 0;
            while (i4 < size) {
                Long l = arrayList.get(i4);
                i4++;
                Long l2 = l;
                wd wdVar2 = wdVar;
                long longValue = l2.longValue();
                TLRPC.Chat M02 = qh7.s1(i3).M0(l2);
                TLRPC.ChatFull N0 = qh7.s1(i3).N0(longValue);
                if (M02 == null) {
                    wdVar = wdVar2;
                } else {
                    g91 g91Var = new g91(nvbVar, context, z4);
                    ((TextView) g91Var.c).setText(ai3.l(M02));
                    TextView textView = (TextView) g91Var.d;
                    if (N0 != null) {
                        i2 = size;
                        z3 = false;
                        charSequence = fg6.G(N0.participants_count, "Members", new Object[0]);
                    } else {
                        i2 = size;
                        z3 = false;
                        charSequence = null;
                    }
                    textView.setText(charSequence);
                    ((gf0) g91Var.b).g(M02, new uc0(M02));
                    g91Var.setBackground(svb.M0(z3));
                    g91Var.setOnClickListener(new rg(wdVarArr, mg3Var, longValue, (byte) 0));
                    j2.addView(g91Var, n0f.o(-1, -2));
                    wdVar = wdVar2;
                    z5 = z3;
                    z4 = true;
                    size = i2;
                }
            }
            wd wdVar3 = wdVar;
            wdVarArr[z5 ? 1 : 0] = wdVar3;
            wdVar3.show();
            TextView textView2 = (TextView) wdVar3.f(-1);
            if (textView2 != null) {
                qwb.X(textView2, svb.q7, null);
                return;
            }
            return;
        }
        dismiss();
        Runnable runnable = this.W1;
        if (runnable != null) {
            runnable.run();
        }
        qg3 qg3Var2 = this.Z1;
        int i5 = qg3Var2.i;
        if (i5 > 0) {
            str = fg6.G(i5, "UsersReported", new Object[0]);
        } else {
            str = "";
        }
        qg3 qg3Var3 = this.c2;
        if (qg3Var3.i > 0) {
            if (!TextUtils.isEmpty(str)) {
                str = str.concat("\n");
            }
            boolean z6 = this.X1;
            int i6 = qg3Var3.i;
            if (z6) {
                str = str.concat(fg6.G(i6, "UsersRestricted", new Object[0]));
            } else {
                str = str.concat(fg6.G(i6, "UsersBanned", new Object[0]));
            }
        }
        boolean z7 = this.r2;
        if (z7 && !this.t2) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (qg3Var3.i > 0) {
            i = 2131624050;
        } else {
            i = 2131623990;
        }
        boolean isEmpty = TextUtils.isEmpty(str);
        int i7 = 2131748204;
        e eVar = this.n1;
        if (isEmpty) {
            h41 b0 = h41.b0(eVar);
            if (z2) {
                i7 = 2131746056;
            }
            gu2.u(null, i7, b0, i, 36);
        } else {
            h41 b02 = h41.b0(eVar);
            if (z2) {
                i7 = 2131746056;
            }
            b02.I(i, fg6.M0(i7, null), str).j();
        }
        if (j != 0 && this.g2) {
            qh7 s1 = qh7.s1(this.a);
            long j3 = this.Q1.id;
            b = 0;
            sq0 sq0Var = new sq0((byte) 0);
            TL_communities.TL_communities_toggleParticipantBanned tL_communities_toggleParticipantBanned = new TL_communities.TL_communities_toggleParticipantBanned();
            tL_communities_toggleParticipantBanned.community = s1.h1(j3);
            tL_communities_toggleParticipantBanned.participant = s1.j1(j);
            tL_communities_toggleParticipantBanned.unban = false;
            s1.getConnectionsManager().sendRequestTyped(tL_communities_toggleParticipantBanned, new sc((byte) 0), new oz(s1, j3, sq0Var));
        } else {
            b = 0;
        }
        ArrayList arrayList2 = this.S1;
        ArrayList arrayList3 = (ArrayList) Collection.EL.stream(arrayList2).filter(new Predicate(this) {
            public final rg3 b;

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
                rg3 rg3Var = this.b;
                k97 k97Var = (k97) obj;
                switch (b2) {
                    case 0:
                        long j4 = rg3Var.T1;
                        TLRPC.Peer peer = k97Var.k.peer_id;
                        if ((peer == null || peer.chat_id == (-j4)) && j4 != 0) {
                            return false;
                        }
                        return true;
                    case 1:
                        TLRPC.Peer peer2 = k97Var.k.peer_id;
                        if (peer2 == null) {
                            return false;
                        }
                        long j5 = peer2.chat_id;
                        long j6 = rg3Var.T1;
                        if (j5 != (-j6) || j6 == 0) {
                            return false;
                        }
                        return true;
                    default:
                        TLRPC.Peer peer3 = k97Var.k.peer_id;
                        if (peer3 == null || peer3.chat_id == (-rg3Var.T1)) {
                            return false;
                        }
                        return true;
                }
            }
        }).map(new c10((byte) 6)).collect(Collectors.toCollection(new gn1(b)));
        ArrayList arrayList4 = (ArrayList) Collection.EL.stream(arrayList2).filter(new Predicate(this) {
            public final rg3 b;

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
                rg3 rg3Var = this.b;
                k97 k97Var = (k97) obj;
                switch (b2) {
                    case 0:
                        long j4 = rg3Var.T1;
                        TLRPC.Peer peer = k97Var.k.peer_id;
                        if ((peer == null || peer.chat_id == (-j4)) && j4 != 0) {
                            return false;
                        }
                        return true;
                    case 1:
                        TLRPC.Peer peer2 = k97Var.k.peer_id;
                        if (peer2 == null) {
                            return false;
                        }
                        long j5 = peer2.chat_id;
                        long j6 = rg3Var.T1;
                        if (j5 != (-j6) || j6 == 0) {
                            return false;
                        }
                        return true;
                    default:
                        TLRPC.Peer peer3 = k97Var.k.peer_id;
                        if (peer3 == null || peer3.chat_id == (-rg3Var.T1)) {
                            return false;
                        }
                        return true;
                }
            }
        }).map(new c10((byte) 6)).collect(Collectors.toCollection(new gn1((byte) 0)));
        TLRPC.Chat chat = this.P1;
        qg3 qg3Var4 = this.a2;
        if (z7) {
            if (!this.u2) {
                qg3Var4.b(new gw2(this, arrayList3, arrayList4, (byte) 6));
            }
            qg3Var = qg3Var4;
        } else {
            if (!arrayList3.isEmpty()) {
                qg3Var = qg3Var4;
                qh7.s1(this.a).X(arrayList3, null, null, -chat.id, this.U1, false, this.V1);
            } else {
                qg3Var = qg3Var4;
            }
            if (!arrayList4.isEmpty()) {
                qh7.s1(this.a).X(arrayList4, null, null, this.T1, this.U1, true, this.V1);
            }
        }
        qg3Var3.c(new mg3(this, (byte) 3));
        for (int i8 = 0; i8 < qg3Var2.g; i8++) {
            if (qg3Var2.d[i8] && ((zArr = qg3Var2.e) == null || zArr[i8])) {
                TLObject tLObject = (TLObject) qg3Var2.c.get(i8);
                ArrayList<Integer> arrayList5 = (ArrayList) Collection.EL.stream(arrayList2).filter(new Predicate(this) {
                    public final rg3 b;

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
                        rg3 rg3Var = this.b;
                        k97 k97Var = (k97) obj;
                        switch (b2) {
                            case 0:
                                long j4 = rg3Var.T1;
                                TLRPC.Peer peer = k97Var.k.peer_id;
                                if ((peer == null || peer.chat_id == (-j4)) && j4 != 0) {
                                    return false;
                                }
                                return true;
                            case 1:
                                TLRPC.Peer peer2 = k97Var.k.peer_id;
                                if (peer2 == null) {
                                    return false;
                                }
                                long j5 = peer2.chat_id;
                                long j6 = rg3Var.T1;
                                if (j5 != (-j6) || j6 == 0) {
                                    return false;
                                }
                                return true;
                            default:
                                TLRPC.Peer peer3 = k97Var.k.peer_id;
                                if (peer3 == null || peer3.chat_id == (-rg3Var.T1)) {
                                    return false;
                                }
                                return true;
                        }
                    }
                }).filter(new fn1(tLObject, (byte) 2)).map(new c10((byte) 6)).collect(Collectors.toCollection(new gn1((byte) 0)));
                if (z7 && (tLObject instanceof TLRPC.User) && arrayList5.size() == 1) {
                    TLRPC.TL_messages_reportReaction tL_messages_reportReaction = new TLRPC.TL_messages_reportReaction();
                    tL_messages_reportReaction.peer = qh7.l1(chat);
                    tL_messages_reportReaction.user_id = qh7.s1(this.a).q1((TLRPC.User) tLObject);
                    tL_messages_reportReaction.id = arrayList5.get(0).intValue();
                    ConnectionsManager.getInstance(this.a).sendRequest(tL_messages_reportReaction, null);
                } else {
                    TLRPC.TL_channels_reportSpam tL_channels_reportSpam = new TLRPC.TL_channels_reportSpam();
                    tL_channels_reportSpam.channel = qh7.i1(chat);
                    if (tLObject instanceof TLRPC.User) {
                        tL_channels_reportSpam.participant = qh7.n1((TLRPC.User) tLObject);
                    } else if (tLObject instanceof TLRPC.Chat) {
                        tL_channels_reportSpam.participant = qh7.l1((TLRPC.Chat) tLObject);
                    }
                    tL_channels_reportSpam.id = arrayList5;
                    ConnectionsManager.getInstance(this.a).sendRequest(tL_channels_reportSpam, null);
                }
            }
        }
        if (this.q2) {
            qg3Var.b(new mg3(this, (byte) 0));
            return;
        }
        qg3Var.c(new mg3(this, (byte) 1));
        this.b2.c(new mg3(this, (byte) 2));
    }

    @Override
    public final void dismiss() {
        boolean z;
        SharedPreferences.Editor edit = qh7.s1(this.a).a4.edit();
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
        int w0 = svb.w0(svb.a7, this.H0);
        if (w0 != this.x2) {
            this.x2 = w0;
            o0(w0);
        }
    }

    @Override
    public final void show() {
        super.show();
        z31.e();
    }

    @Override
    public final boolean z0(View view, float f, float f2) {
        return !(view instanceof gn2);
    }
}
