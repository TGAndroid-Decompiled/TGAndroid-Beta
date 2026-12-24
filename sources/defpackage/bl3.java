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
import org.telegram.tlgen.TLMethod_channels_reportSpam;
import org.telegram.tlgen.TLMethod_communities_toggleParticipantBanned;
import org.telegram.tlgen.TLMethod_messages_search;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
public final class bl3 extends k11 {
    public int A2;
    public suc R1;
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
    public final al3 c2;
    public final al3 d2;
    public final al3 e2;
    public final al3 f2;
    public final boolean[] g2;
    public final boolean[] h2;
    public final boolean i2;
    public boolean j2;
    public final long k2;
    public TL_communities.ParticipantJoinedChats l2;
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

    public bl3(org.telegram.ui.ActionBar.e r20, org.telegram.tgnet.TLRPC.Chat r21, java.util.ArrayList r22, java.util.ArrayList r23, org.telegram.tgnet.TLRPC.ChannelParticipant[] r24, long r25, int r27, int r28, boolean r29, java.lang.Runnable r30) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bl3.<init>(org.telegram.ui.ActionBar.e, org.telegram.tgnet.TLRPC$Chat, java.util.ArrayList, java.util.ArrayList, org.telegram.tgnet.TLRPC$ChannelParticipant[], long, int, int, boolean, java.lang.Runnable):void");
    }

    @Override
    public final boolean A0(View view, float f, float f2) {
        return !(view instanceof cq2);
    }

    @Override
    public final to9 C0(uo9 uo9Var) {
        suc sucVar = new suc(uo9Var, getContext(), this.a, this.q1.getClassGuid(), true, new tk3(this, (byte) 0), this.K0);
        this.R1 = sucVar;
        sucVar.r = false;
        return sucVar;
    }

    @Override
    public final CharSequence F0() {
        int i;
        boolean[] zArr;
        if (this.u2) {
            if (this.w2) {
                return xo6.M0(2131751446, null);
            }
            if (this.x2) {
                return xo6.M0(2131751428, null);
            }
            return xo6.G(1, "DeleteReactionOptionsTitle", new Object[0]);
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
                    al3 al3Var = this.d2;
                    if (i3 >= al3Var.g) {
                        break;
                    }
                    if (al3Var.d[i3] && ((zArr = al3Var.e) == null || zArr[i3])) {
                        TLObject tLObject = (TLObject) al3Var.c.get(i3);
                        iArr[0] = iArr[0] + this.m2[i3];
                    }
                    i3++;
                }
            }
        }
        return xo6.G(iArr[0], "DeleteOptionsTitle", new Object[0]);
    }

    public final boolean U0() {
        TLRPC.TL_chatBannedRights tL_chatBannedRights = this.p2;
        if (tL_chatBannedRights.send_photos && tL_chatBannedRights.send_videos && tL_chatBannedRights.send_stickers && tL_chatBannedRights.send_audios && tL_chatBannedRights.send_docs && tL_chatBannedRights.send_voices && tL_chatBannedRights.send_roundvideos && tL_chatBannedRights.embed_links && tL_chatBannedRights.send_polls && tL_chatBannedRights.send_reactions) {
            return true;
        }
        return false;
    }

    public final void V0(ArrayList arrayList, al3 al3Var) {
        boolean z;
        boolean e = al3Var.e();
        int i = al3Var.g;
        byte b = al3Var.a;
        if (e) {
            boolean d = al3Var.d();
            String str = al3Var.b;
            boolean z2 = false;
            if (!d) {
                htc A = htc.A(b, str);
                if (al3Var.i > 0) {
                    z2 = true;
                }
                A.N(z2);
                arrayList.add(A);
                return;
            }
            int i2 = al3Var.i;
            if (i2 <= 0) {
                if (al3Var.e != null) {
                    i2 = al3Var.h;
                } else {
                    i2 = i;
                }
            }
            String valueOf = String.valueOf(i2);
            htc htcVar = new htc(36);
            htcVar.d = b;
            htcVar.m = str;
            htcVar.p = valueOf;
            if (al3Var.i > 0) {
                z = true;
            } else {
                z = false;
            }
            htcVar.N(z);
            htcVar.f = al3Var.f;
            htcVar.E = new ve1(this, al3Var, (byte) 29);
            arrayList.add(htcVar);
            if (!al3Var.f) {
                for (int i3 = 0; i3 < i; i3++) {
                    boolean[] zArr = al3Var.e;
                    if (zArr == null || zArr[i3]) {
                        htc htcVar2 = new htc(37);
                        htcVar2.d = (b << 24) | i3;
                        htcVar2.H = (TLObject) al3Var.c.get(i3);
                        htcVar2.N(al3Var.d[i3]);
                        htcVar2.i = 1;
                        arrayList.add(htcVar2);
                    }
                }
            }
        }
    }

    public final void W0(TLObject tLObject, TLRPC.InputPeer inputPeer, int i, int[] iArr) {
        if (tLObject instanceof TLRPC.TL_messages_channelMessages) {
            this.m2[i] = ((TLRPC.TL_messages_channelMessages) tLObject).count - ((int) Collection.EL.stream(this.V1).filter(new ap1(inputPeer, (byte) 1)).count());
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
            al3 al3Var = this.d2;
            int i = al3Var.g;
            this.m2 = new int[i];
            int[] iArr = {i};
            for (int i2 = 0; i2 < al3Var.g; i2++) {
                TLMethod_messages_search tLMethod_messages_search = new TLMethod_messages_search();
                tLMethod_messages_search.peer = pq7.o1(this.S1);
                tLMethod_messages_search.q = "";
                TLRPC.InputPeer n1 = pq7.n1((TLObject) al3Var.c.get(i2));
                tLMethod_messages_search.from_id = n1;
                tLMethod_messages_search.flags |= 1;
                tLMethod_messages_search.filter = new TLRPC.TL_inputMessagesFilterEmpty();
                tLMethod_messages_search.limit = 1;
                ConnectionsManager.getInstance(this.a).sendRequest(tLMethod_messages_search, new gj(this, n1, i2, iArr, (byte) 3));
            }
        }
    }

    @Override
    public final void Y() {
        Rect rect = cn.Q;
        uo9 uo9Var = this.m1;
        rect.set(0, 0, uo9Var.getMeasuredWidth(), uo9Var.getMeasuredHeight() - cn.M(34.0f));
        uo9Var.setClipBounds(rect);
    }

    public final void Y0() {
        boolean z;
        boolean z2;
        boolean z3 = this.a2;
        boolean z4 = false;
        al3 al3Var = this.f2;
        if (z3 && al3Var.e()) {
            if (al3Var.i > 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            this.y2 = z2;
        }
        if (this.a2 && al3Var.e() && al3Var.i == 0) {
            al3Var.f();
        } else if (!this.a2 && al3Var.e()) {
            boolean z5 = this.y2;
            if (al3Var.i > 0) {
                z = true;
            } else {
                z = false;
            }
            if (z5 != z) {
                al3Var.f();
            }
        }
        if (!this.a2 && al3Var.e()) {
            if (al3Var.i > 0) {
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
        al3 al3Var;
        boolean[] zArr;
        TL_communities.ParticipantJoinedChats participantJoinedChats;
        int i2;
        boolean z3;
        CharSequence charSequence;
        long j = this.k2;
        boolean z4 = true;
        boolean z5 = false;
        if (z && this.j2 && (participantJoinedChats = this.l2) != null && !participantJoinedChats.creator_chat_ids.isEmpty()) {
            Context context = getContext();
            h8c h8cVar = this.K0;
            int i3 = this.a;
            ArrayList<Long> arrayList = this.l2.creator_chat_ids;
            vk3 vk3Var = new vk3(this, (byte) 6);
            uk3 uk3Var = new uk3(this, (byte) 0);
            Pattern pattern = el.a;
            LinearLayout j2 = dg9.j(context, 1);
            ef[] efVarArr = new ef[1];
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, h8cVar, context);
            String M0 = xo6.M0(2131751878, null);
            ef efVar = alertDialog$Builder.a;
            efVar.V = M0;
            efVar.X = cn.W2(xo6.G(arrayList.size(), "CommunityBanWarningMessage", km3.r(i3, j)));
            alertDialog$Builder.j(xo6.M0(2131753683, null), new l0(uk3Var, (byte) 15));
            alertDialog$Builder.g(xo6.M0(2131752532, null), null);
            alertDialog$Builder.n(j2);
            int size = arrayList.size();
            int i4 = 0;
            while (i4 < size) {
                Long l = arrayList.get(i4);
                i4++;
                Long l2 = l;
                ef efVar2 = efVar;
                long longValue = l2.longValue();
                TLRPC.Chat N0 = pq7.v1(i3).N0(l2);
                TLRPC.ChatFull O0 = pq7.v1(i3).O0(longValue);
                if (N0 == null) {
                    efVar = efVar2;
                } else {
                    fb1 fb1Var = new fb1(h8cVar, context, z4);
                    ((TextView) fb1Var.c).setText(km3.l(N0));
                    TextView textView = (TextView) fb1Var.d;
                    if (O0 != null) {
                        i2 = size;
                        z3 = false;
                        charSequence = xo6.G(O0.participants_count, "Members", new Object[0]);
                    } else {
                        i2 = size;
                        z3 = false;
                        charSequence = null;
                    }
                    textView.setText(charSequence);
                    ((yg0) fb1Var.b).g(N0, new le0(N0));
                    fb1Var.setBackground(l8c.L0(z3));
                    fb1Var.setOnClickListener(new yh(efVarArr, vk3Var, longValue, (byte) 0));
                    j2.addView(fb1Var, mgf.o(-1, -2));
                    efVar = efVar2;
                    z5 = z3;
                    z4 = true;
                    size = i2;
                }
            }
            ef efVar3 = efVar;
            efVarArr[z5 ? 1 : 0] = efVar3;
            efVar3.show();
            TextView textView2 = (TextView) efVar3.d(-1);
            if (textView2 != null) {
                n9c.X(textView2, l8c.k7, null);
                return;
            }
            return;
        }
        dismiss();
        Runnable runnable = this.Z1;
        if (runnable != null) {
            runnable.run();
        }
        al3 al3Var2 = this.c2;
        int i5 = al3Var2.i;
        if (i5 > 0) {
            str = xo6.G(i5, "UsersReported", new Object[0]);
        } else {
            str = "";
        }
        al3 al3Var3 = this.f2;
        if (al3Var3.i > 0) {
            if (!TextUtils.isEmpty(str)) {
                str = str.concat("\n");
            }
            boolean z6 = this.a2;
            int i6 = al3Var3.i;
            if (z6) {
                str = str.concat(xo6.G(i6, "UsersRestricted", new Object[0]));
            } else {
                str = str.concat(xo6.G(i6, "UsersBanned", new Object[0]));
            }
        }
        boolean z7 = this.u2;
        if (z7 && !this.w2) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (al3Var3.i > 0) {
            i = 2131624065;
        } else {
            i = 2131623990;
        }
        boolean isEmpty = TextUtils.isEmpty(str);
        int i7 = 2131748091;
        e eVar = this.q1;
        if (isEmpty) {
            d61 b0 = d61.b0(eVar);
            if (z2) {
                i7 = 2131745942;
            }
            ax2.v(null, i7, b0, i, 36);
        } else {
            d61 b02 = d61.b0(eVar);
            if (z2) {
                i7 = 2131745942;
            }
            b02.I(i, xo6.M0(i7, null), str).j();
        }
        if (j != 0 && this.j2) {
            pq7 v1 = pq7.v1(this.a);
            long j3 = this.T1.id;
            b = 0;
            os0 os0Var = new os0((byte) 0);
            TLMethod_communities_toggleParticipantBanned tLMethod_communities_toggleParticipantBanned = new TLMethod_communities_toggleParticipantBanned();
            tLMethod_communities_toggleParticipantBanned.community = v1.i1(j3);
            tLMethod_communities_toggleParticipantBanned.participant = v1.m1(j);
            tLMethod_communities_toggleParticipantBanned.unban = false;
            v1.getConnectionsManager().sendRequestTyped(tLMethod_communities_toggleParticipantBanned, new oc((byte) 0), new a10(v1, j3, os0Var));
        } else {
            b = 0;
        }
        ArrayList arrayList2 = this.V1;
        ArrayList arrayList3 = (ArrayList) Collection.EL.stream(arrayList2).filter(new Predicate(this) {
            public final bl3 b;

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
                bl3 bl3Var = this.b;
                fi7 fi7Var = (fi7) obj;
                switch (b2) {
                    case 0:
                        long j4 = bl3Var.W1;
                        TLRPC.Peer peer = fi7Var.k.peer_id;
                        if ((peer == null || peer.chat_id == (-j4)) && j4 != 0) {
                            return false;
                        }
                        return true;
                    case 1:
                        TLRPC.Peer peer2 = fi7Var.k.peer_id;
                        if (peer2 == null) {
                            return false;
                        }
                        long j5 = peer2.chat_id;
                        long j6 = bl3Var.W1;
                        if (j5 != (-j6) || j6 == 0) {
                            return false;
                        }
                        return true;
                    default:
                        TLRPC.Peer peer3 = fi7Var.k.peer_id;
                        if (peer3 == null || peer3.chat_id == (-bl3Var.W1)) {
                            return false;
                        }
                        return true;
                }
            }
        }).map(new m20((byte) 6)).collect(Collectors.toCollection(new bp1(b)));
        ArrayList arrayList4 = (ArrayList) Collection.EL.stream(arrayList2).filter(new Predicate(this) {
            public final bl3 b;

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
                bl3 bl3Var = this.b;
                fi7 fi7Var = (fi7) obj;
                switch (b2) {
                    case 0:
                        long j4 = bl3Var.W1;
                        TLRPC.Peer peer = fi7Var.k.peer_id;
                        if ((peer == null || peer.chat_id == (-j4)) && j4 != 0) {
                            return false;
                        }
                        return true;
                    case 1:
                        TLRPC.Peer peer2 = fi7Var.k.peer_id;
                        if (peer2 == null) {
                            return false;
                        }
                        long j5 = peer2.chat_id;
                        long j6 = bl3Var.W1;
                        if (j5 != (-j6) || j6 == 0) {
                            return false;
                        }
                        return true;
                    default:
                        TLRPC.Peer peer3 = fi7Var.k.peer_id;
                        if (peer3 == null || peer3.chat_id == (-bl3Var.W1)) {
                            return false;
                        }
                        return true;
                }
            }
        }).map(new m20((byte) 6)).collect(Collectors.toCollection(new bp1((byte) 0)));
        TLRPC.Chat chat = this.S1;
        al3 al3Var4 = this.d2;
        if (z7) {
            if (!this.x2) {
                al3Var4.b(new ez2(this, arrayList3, arrayList4, (byte) 6));
            }
            al3Var = al3Var4;
        } else {
            if (!arrayList3.isEmpty()) {
                al3Var = al3Var4;
                pq7.v1(this.a).X(arrayList3, null, null, -chat.id, this.X1, false, this.Y1);
            } else {
                al3Var = al3Var4;
            }
            if (!arrayList4.isEmpty()) {
                pq7.v1(this.a).X(arrayList4, null, null, this.W1, this.X1, true, this.Y1);
            }
        }
        al3Var3.c(new vk3(this, (byte) 3));
        for (int i8 = 0; i8 < al3Var2.g; i8++) {
            if (al3Var2.d[i8] && ((zArr = al3Var2.e) == null || zArr[i8])) {
                TLObject tLObject = (TLObject) al3Var2.c.get(i8);
                ArrayList<Integer> arrayList5 = (ArrayList) Collection.EL.stream(arrayList2).filter(new Predicate(this) {
                    public final bl3 b;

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
                        bl3 bl3Var = this.b;
                        fi7 fi7Var = (fi7) obj;
                        switch (b2) {
                            case 0:
                                long j4 = bl3Var.W1;
                                TLRPC.Peer peer = fi7Var.k.peer_id;
                                if ((peer == null || peer.chat_id == (-j4)) && j4 != 0) {
                                    return false;
                                }
                                return true;
                            case 1:
                                TLRPC.Peer peer2 = fi7Var.k.peer_id;
                                if (peer2 == null) {
                                    return false;
                                }
                                long j5 = peer2.chat_id;
                                long j6 = bl3Var.W1;
                                if (j5 != (-j6) || j6 == 0) {
                                    return false;
                                }
                                return true;
                            default:
                                TLRPC.Peer peer3 = fi7Var.k.peer_id;
                                if (peer3 == null || peer3.chat_id == (-bl3Var.W1)) {
                                    return false;
                                }
                                return true;
                        }
                    }
                }).filter(new ap1(tLObject, (byte) 2)).map(new m20((byte) 6)).collect(Collectors.toCollection(new bp1((byte) 0)));
                if (z7 && (tLObject instanceof TLRPC.User) && arrayList5.size() == 1) {
                    TLRPC.TL_messages_reportReaction tL_messages_reportReaction = new TLRPC.TL_messages_reportReaction();
                    tL_messages_reportReaction.peer = pq7.o1(chat);
                    tL_messages_reportReaction.user_id = pq7.v1(this.a).t1((TLRPC.User) tLObject);
                    tL_messages_reportReaction.id = arrayList5.get(0).intValue();
                    ConnectionsManager.getInstance(this.a).sendRequest(tL_messages_reportReaction, null);
                } else {
                    TLMethod_channels_reportSpam tLMethod_channels_reportSpam = new TLMethod_channels_reportSpam();
                    tLMethod_channels_reportSpam.channel = pq7.j1(chat);
                    if (tLObject instanceof TLRPC.User) {
                        tLMethod_channels_reportSpam.participant = pq7.q1((TLRPC.User) tLObject);
                    } else if (tLObject instanceof TLRPC.Chat) {
                        tLMethod_channels_reportSpam.participant = pq7.o1((TLRPC.Chat) tLObject);
                    }
                    tLMethod_channels_reportSpam.id = arrayList5;
                    ConnectionsManager.getInstance(this.a).sendRequest(tLMethod_channels_reportSpam, null);
                }
            }
        }
        if (this.t2) {
            al3Var.b(new vk3(this, (byte) 0));
            return;
        }
        al3Var.c(new vk3(this, (byte) 1));
        this.e2.c(new vk3(this, (byte) 2));
    }

    @Override
    public final void dismiss() {
        boolean z;
        SharedPreferences.Editor edit = pq7.v1(this.a).d4.edit();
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
    public final void l0() {
        super.l0();
        int u0 = l8c.u0(l8c.U6, this.K0);
        if (u0 != this.A2) {
            this.A2 = u0;
            o0(u0);
        }
    }

    @Override
    public final void show() {
        super.show();
        w51.e();
    }
}
