package defpackage;

import android.animation.AnimatorSet;
import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.os.IBinder;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import com.android.billingclient.api.Purchase;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import org.json.JSONObject;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_phone;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_update;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.PollVotesAlert$UserCell;
public final class of implements Runnable {
    public final byte a;
    public final int b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object h;

    public of(o61 o61Var, TLObject tLObject, vy0[] vy0VarArr, cyb cybVar, int i, TLRPC.TL_messages_checkChatInvite tL_messages_checkChatInvite) {
        this.a = (byte) 11;
        this.c = o61Var;
        this.d = tLObject;
        this.e = vy0VarArr;
        this.h = cybVar;
        this.b = i;
        this.f = tL_messages_checkChatInvite;
    }

    @Override
    public final void run() {
        hh9 V;
        byte b = this.a;
        final int i = this.b;
        Object obj = this.e;
        Object obj2 = this.h;
        Object obj3 = this.f;
        Object obj4 = this.d;
        Object obj5 = this.c;
        switch (b) {
            case 0:
                new dba((Activity) obj5, (TLRPC.Chat) obj4, (TLRPC.User) obj, new be(i, (tl7) obj3, (byte) 2), (cyb) obj2).show();
                return;
            case 1:
                jp5 jp5Var = (jp5) obj5;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj;
                TLObject tLObject = (TLObject) obj3;
                bv bvVar = (bv) obj2;
                jp5Var.r = false;
                if (!((ay) obj4).e.isEmpty()) {
                    if (tL_error == null) {
                        TLRPC.TL_contacts_resolvedPeer tL_contacts_resolvedPeer = (TLRPC.TL_contacts_resolvedPeer) tLObject;
                        if (!tL_contacts_resolvedPeer.chats.isEmpty()) {
                            oj7.s1(i).k4(tL_contacts_resolvedPeer.users, false);
                            oj7.s1(i).d4(tL_contacts_resolvedPeer.chats, false);
                            cm7.a0(i).q1(tL_contacts_resolvedPeer.users, tL_contacts_resolvedPeer.chats, false, true);
                            TLRPC.Chat chat = tL_contacts_resolvedPeer.chats.get(0);
                            jp5Var.n = chat;
                            if (chat.left && !chat.kicked) {
                                bvVar.a(0, false);
                                return;
                            } else {
                                bvVar.a(4, false);
                                return;
                            }
                        }
                        bvVar.a(4, false);
                        return;
                    }
                    bvVar.a(4, false);
                    return;
                }
                return;
            case 2:
                ((hf0) obj5).e((Runnable[]) obj4, (Bitmap) obj, (xx5) obj3, this.b, (v3e[]) obj2);
                return;
            case 3:
                zw0 zw0Var = (zw0) obj5;
                uw0 uw0Var = (uw0) obj;
                ww0 ww0Var = (ww0) obj3;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                boolean z = ((TLObject) obj4) instanceof TLRPC.TL_boolTrue;
                int i2 = this.b;
                if (z) {
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("status", "allowed");
                        zw0.t(i2, uw0Var, ww0Var, "write_access_requested", jSONObject);
                        return;
                    } catch (Exception e) {
                        cg4.g(e, true);
                        return;
                    }
                } else if (tL_error2 != null) {
                    zw0Var.Y(tL_error2.text);
                    return;
                } else {
                    String[] strArr = {"cancelled"};
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(zw0Var.getContext());
                    String M0 = ki6.M0(2131752873, null);
                    de deVar = alertDialog$Builder.a;
                    deVar.S = M0;
                    deVar.U = ki6.M0(2131752874, null);
                    alertDialog$Builder.j(ki6.M0(2131752884, null), new o(zw0Var, strArr, (byte) 25));
                    alertDialog$Builder.g(ki6.M0(2131752879, null), new ao0((byte) 7));
                    zw0Var.W(3, deVar, new pv0(strArr, i2, uw0Var, ww0Var, (byte) 1));
                    return;
                }
            case 4:
                int i3 = 0;
                TLObject tLObject2 = (TLObject) obj5;
                de deVar2 = (de) obj4;
                Context context = (Context) obj;
                cyb cybVar = (cyb) obj2;
                ti5 ti5Var = (ti5) obj3;
                boolean z2 = tLObject2 instanceof TLRPC.Updates;
                int i4 = this.b;
                if (z2) {
                    TLRPC.Updates updates = (TLRPC.Updates) tLObject2;
                    oj7.s1(i4).k4(updates.users, false);
                    oj7.s1(i4).d4(updates.chats, false);
                    ArrayList z0 = oj7.z0(updates, TL_update.TL_updateGroupCall.class);
                    int size = z0.size();
                    TLRPC.GroupCall groupCall = null;
                    while (i3 < size) {
                        Object obj6 = z0.get(i3);
                        i3++;
                        groupCall = ((TL_update.TL_updateGroupCall) obj6).call;
                    }
                    deVar2.dismiss();
                    if (groupCall != null) {
                        TLRPC.TL_inputGroupCall tL_inputGroupCall = new TLRPC.TL_inputGroupCall();
                        tL_inputGroupCall.id = groupCall.id;
                        tL_inputGroupCall.access_hash = groupCall.access_hash;
                        wa1.n0(context, i4, tL_inputGroupCall, groupCall.invite_link, cybVar, true, true);
                        bm.f3(ti5Var);
                        return;
                    }
                    return;
                } else if (tLObject2 instanceof TL_phone.groupCall) {
                    TL_phone.groupCall groupcall = (TL_phone.groupCall) tLObject2;
                    oj7.s1(i4).k4(groupcall.users, false);
                    oj7.s1(i4).d4(groupcall.chats, false);
                    TL_phone.exportGroupCallInvite exportgroupcallinvite = new TL_phone.exportGroupCallInvite();
                    TLRPC.TL_inputGroupCall tL_inputGroupCall2 = new TLRPC.TL_inputGroupCall();
                    exportgroupcallinvite.call = tL_inputGroupCall2;
                    TLRPC.GroupCall groupCall2 = groupcall.call;
                    tL_inputGroupCall2.id = groupCall2.id;
                    tL_inputGroupCall2.access_hash = groupCall2.access_hash;
                    ConnectionsManager.getInstance(i4).sendRequest(exportgroupcallinvite, new ou(deVar2, context, i4, exportgroupcallinvite, cybVar, ti5Var));
                    return;
                } else {
                    deVar2.dismiss();
                    bm.f3(ti5Var);
                    return;
                }
            case 5:
                ze2 ze2Var = (ze2) obj5;
                TLObject tLObject3 = (TLObject) obj4;
                yt0 yt0Var = (yt0) obj;
                ArrayList arrayList = (ArrayList) obj3;
                HashSet hashSet = (HashSet) obj2;
                HashSet hashSet2 = ze2Var.n;
                ArrayList arrayList2 = ze2Var.e;
                if (ze2Var.G.remove(Integer.valueOf(i))) {
                    if (tLObject3 != null) {
                        TL_phone.groupParticipants groupparticipants = (TL_phone.groupParticipants) tLObject3;
                        oj7.s1(ze2Var.C.a).k4(groupparticipants.users, false);
                        oj7.s1(ze2Var.C.a).d4(groupparticipants.chats, false);
                        int size2 = groupparticipants.participants.size();
                        for (int i5 = 0; i5 < size2; i5++) {
                            TLRPC.GroupCallParticipant groupCallParticipant = groupparticipants.participants.get(i5);
                            long C1 = db7.C1(groupCallParticipant.peer);
                            TLRPC.GroupCallParticipant groupCallParticipant2 = (TLRPC.GroupCallParticipant) ze2Var.d.f(C1);
                            if (groupCallParticipant2 != null) {
                                arrayList2.remove(groupCallParticipant2);
                                ze2Var.o(groupCallParticipant2, false);
                            }
                            ze2Var.d.k(C1, groupCallParticipant);
                            arrayList2.add(groupCallParticipant);
                            ze2Var.o(groupCallParticipant, true);
                            if (hashSet2.contains(Long.valueOf(C1))) {
                                Long valueOf = Long.valueOf(C1);
                                hashSet2.remove(valueOf);
                                ze2Var.j.remove(valueOf);
                            }
                        }
                        if (ze2Var.b.participants_count < ze2Var.d.m()) {
                            ze2Var.b.participants_count = ze2Var.d.m();
                        }
                        ze2Var.B();
                        uv7.f(ze2Var.C.a).k(168, Long.valueOf(ze2Var.c), Long.valueOf(ze2Var.b.id), Boolean.FALSE);
                        if (yt0Var != null) {
                            ((VoIPService) yt0Var.c).lambda$createGroupInstance$73(yt0Var.b, (int[]) yt0Var.d, arrayList);
                        } else {
                            ze2Var.x();
                        }
                    }
                    hashSet.removeAll(arrayList);
                    return;
                }
                return;
            case 6:
                z57 z57Var = (z57) obj5;
                pia piaVar = (pia) obj;
                String str = piaVar.b;
                g47 g47Var = (g47) obj3;
                boolean z3 = false;
                int i6 = this.b;
                sq5 sq5Var = (sq5) obj2;
                y37 y37Var = z57Var.b;
                d37 M = y37Var.M((IBinder) obj4);
                if (M != null && y37Var.X(M)) {
                    try {
                        np2 c = np2.c(piaVar);
                        Object obj7 = c.g;
                        int i7 = c.b;
                        if (!c.a()) {
                            nqd.f("MediaSessionStub", "Can't execute predefined custom command: ".concat(str));
                            z57.W(g47Var, M, i6, new pja(-6));
                            return;
                        }
                        pia piaVar2 = c.a;
                        if (piaVar2 != null) {
                            if (piaVar2.a == 40010) {
                                z3 = true;
                            }
                            o7f.p(z3);
                            z57Var.d(sq5Var, i6, null, 40010, new o57(new r57(c), (byte) 1));
                            return;
                        }
                        g47Var.t();
                        lp8 lp8Var = g47Var.t;
                        if (i7 == 1) {
                            if (obj7 == null) {
                                if (!lp8Var.s()) {
                                    z3 = true;
                                }
                            } else {
                                z3 = ((Boolean) obj7).booleanValue();
                            }
                        }
                        if (z3) {
                            z57Var.Q(M, i6);
                        } else if (i7 == 31) {
                            obj7.getClass();
                            z57Var.S(M, i6, 31, new o57(new jt6(new ws6((nz6) obj7, (byte) 8), new l57((byte) 11), (byte) 5), (byte) 1));
                        } else {
                            z57Var.S(M, i6, i7, z57.X(new r57(c)));
                        }
                        y37Var.F(M);
                        return;
                    } catch (RuntimeException e2) {
                        nqd.g("MediaSessionStub", "Failed to convert predefined custom command: ".concat(str), e2);
                        z57.W(g47Var, M, i6, new pja(-3));
                        return;
                    }
                }
                return;
            case 7:
                TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest = (TLRPC.TL_urlAuthResultRequest) obj5;
                String[] strArr2 = (String[]) obj4;
                Context context2 = (Context) obj;
                bz7 bz7Var = (bz7) obj3;
                e eVar = (e) obj2;
                if (!tL_urlAuthResultRequest.match_codes.isEmpty() && TextUtils.isEmpty(strArr2[0])) {
                    dz7.c(context2, this.b, tL_urlAuthResultRequest.match_codes, tL_urlAuthResultRequest.domain, new o85(strArr2, bz7Var, (byte) 15), true, new vc((byte) 10), eVar.getResourceProvider());
                    return;
                } else {
                    bz7Var.run();
                    return;
                }
            case 8:
                TLObject tLObject4 = (TLObject) obj5;
                TLRPC.PhotoSize photoSize = (TLRPC.PhotoSize) obj4;
                TLRPC.PhotoSize photoSize2 = (TLRPC.PhotoSize) obj;
                iu1 iu1Var = (iu1) obj3;
                ir5 ir5Var = (ir5) obj2;
                if (tLObject4 instanceof TLRPC.TL_photos_photo) {
                    TLRPC.TL_photos_photo tL_photos_photo = (TLRPC.TL_photos_photo) tLObject4;
                    oj7.s1(i).k4(tL_photos_photo.users, false);
                    TLRPC.User X1 = oj7.s1(i).X1(Long.valueOf(ilc.h(i).n));
                    TLRPC.Photo photo = tL_photos_photo.photo;
                    if ((photo instanceof TLRPC.TL_photo) && X1 != null) {
                        TLRPC.PhotoSize x = xf4.x(photo.sizes, 100, false, null, false);
                        TLRPC.PhotoSize x2 = xf4.x(tL_photos_photo.photo.sizes, 1000, false, null, false);
                        if (x != null && photoSize != null && photoSize.location != null) {
                            xf4.H(i);
                            File L = xf4.L(x, null, true, true);
                            xf4.H(i);
                            xf4.L(photoSize.location, null, true, true).renameTo(L);
                            StringBuilder sb = new StringBuilder();
                            sb.append(photoSize.location.volume_id);
                            sb.append("_");
                            String k = ss9.k(sb, photoSize.location.local_id, "@50_50");
                            StringBuilder sb2 = new StringBuilder();
                            sb2.append(x.location.volume_id);
                            sb2.append("_");
                            ut5.z().P(k, ss9.k(sb2, x.location.local_id, "@50_50"), vt5.l(i, 1, X1));
                        }
                        if (x2 != null && photoSize2 != null && photoSize2.location != null) {
                            xf4.H(i);
                            File L2 = xf4.L(x2, null, true, true);
                            xf4.H(i);
                            xf4.L(photoSize2.location, null, true, true).renameTo(L2);
                        }
                        mi8.a(tL_photos_photo.photo, X1, false);
                        ilc.h(i).v(X1);
                        ilc.h(i).u(true);
                        iu1Var.run();
                        m41.b0(ir5Var.getLastFragment()).V(Collections.singletonList(X1), bm.V2(ki6.M0(2131754204, null)), bm.Q2(ki6.M0(2131754205, null), -1, 0, new mi7(i, ir5Var, (byte) 9), null), null).j();
                        return;
                    }
                    return;
                }
                return;
            case 9:
                sr8 sr8Var = (sr8) obj5;
                TLObject tLObject5 = (TLObject) obj;
                ArrayList arrayList3 = (ArrayList) obj3;
                TLRPC.PollAnswerVoters pollAnswerVoters = (TLRPC.PollAnswerVoters) obj2;
                or8 or8Var = sr8Var.i1;
                ArrayList arrayList4 = sr8Var.s1;
                mr8 mr8Var = sr8Var.h1;
                ArrayList arrayList5 = sr8Var.v1;
                arrayList5.remove(((Integer[]) obj4)[i]);
                if (tLObject5 != null) {
                    TLRPC.TL_messages_votesList tL_messages_votesList = (TLRPC.TL_messages_votesList) tLObject5;
                    oj7.s1(sr8Var.a).k4(tL_messages_votesList.users, false);
                    if (!tL_messages_votesList.votes.isEmpty()) {
                        arrayList3.add(new rr8(tL_messages_votesList, pollAnswerVoters.option));
                    }
                    if (arrayList5.isEmpty()) {
                        int size3 = arrayList3.size();
                        boolean z4 = false;
                        for (int i8 = 0; i8 < size3; i8++) {
                            rr8 rr8Var = (rr8) arrayList3.get(i8);
                            int size4 = arrayList4.size();
                            int i9 = 0;
                            while (true) {
                                if (i9 < size4) {
                                    rr8 rr8Var2 = (rr8) arrayList4.get(i9);
                                    if (Arrays.equals(rr8Var.d, rr8Var2.d)) {
                                        rr8Var2.c = rr8Var.c;
                                        z4 = (rr8Var2.a == rr8Var.a && rr8Var2.b.size() == rr8Var.b.size()) ? true : true;
                                        rr8Var2.a = rr8Var.a;
                                        rr8Var2.b = rr8Var.b;
                                    } else {
                                        i9++;
                                    }
                                }
                            }
                        }
                        sr8Var.B1 = false;
                        if (mr8Var != null) {
                            if (sr8Var.z0 == 0 && sr8Var.G == null && !z4) {
                                int childCount = mr8Var.getChildCount();
                                ArrayList arrayList6 = new ArrayList();
                                for (int i10 = 0; i10 < childCount; i10++) {
                                    View childAt = mr8Var.getChildAt(i10);
                                    if (childAt instanceof PollVotesAlert$UserCell) {
                                        View H = mr8Var.H(childAt);
                                        if (H == null) {
                                            V = null;
                                        } else {
                                            V = mr8Var.V(H);
                                        }
                                        if (V != null) {
                                            PollVotesAlert$UserCell pollVotesAlert$UserCell = (PollVotesAlert$UserCell) childAt;
                                            pollVotesAlert$UserCell.E = arrayList6;
                                            pollVotesAlert$UserCell.setEnabled(true);
                                            or8Var.y(V);
                                            pollVotesAlert$UserCell.E = null;
                                        }
                                    }
                                }
                                if (!arrayList6.isEmpty()) {
                                    AnimatorSet animatorSet = new AnimatorSet();
                                    animatorSet.playTogether(arrayList6);
                                    animatorSet.setDuration(180L);
                                    animatorSet.start();
                                }
                                sr8Var.B1 = false;
                                return;
                            }
                            if (z4) {
                                sr8Var.A0();
                            }
                            or8Var.X(false);
                            return;
                        }
                        return;
                    }
                    return;
                }
                sr8Var.dismiss();
                return;
            case 10:
                e eVar2 = (e) obj4;
                List<Purchase> list = (List) obj;
                oj0 oj0Var = (oj0) obj3;
                ru8 ru8Var = (ru8) obj2;
                if (((qj0) obj5).a == 0) {
                    hh0 hh0Var = new hh0(eVar2, (byte) 6);
                    int i11 = this.b;
                    if (list != null && !list.isEmpty() && !ilc.h(i11).p()) {
                        for (Purchase purchase : list) {
                            if (purchase.c().contains("telegram_premium")) {
                                TLRPC.TL_payments_assignPlayMarketTransaction tL_payments_assignPlayMarketTransaction = new TLRPC.TL_payments_assignPlayMarketTransaction();
                                TLRPC.TL_dataJSON tL_dataJSON = new TLRPC.TL_dataJSON();
                                tL_payments_assignPlayMarketTransaction.receipt = tL_dataJSON;
                                tL_dataJSON.data = purchase.a;
                                TLRPC.TL_inputStorePaymentPremiumSubscription tL_inputStorePaymentPremiumSubscription = new TLRPC.TL_inputStorePaymentPremiumSubscription();
                                tL_inputStorePaymentPremiumSubscription.restore = true;
                                if (oj0Var != null) {
                                    tL_inputStorePaymentPremiumSubscription.upgrade = true;
                                }
                                tL_payments_assignPlayMarketTransaction.purpose = tL_inputStorePaymentPremiumSubscription;
                                ConnectionsManager.getInstance(i11).sendRequest(tL_payments_assignPlayMarketTransaction, new fi(i11, hh0Var, eVar2, tL_payments_assignPlayMarketTransaction), 66);
                                return;
                            }
                        }
                    }
                    mj0.h().c("telegram_premium", new dx(hh0Var, (byte) 12));
                    TLRPC.TL_payments_canPurchaseStore tL_payments_canPurchaseStore = new TLRPC.TL_payments_canPurchaseStore();
                    TLRPC.TL_inputStorePaymentPremiumSubscription tL_inputStorePaymentPremiumSubscription2 = new TLRPC.TL_inputStorePaymentPremiumSubscription();
                    if (oj0Var != null) {
                        tL_inputStorePaymentPremiumSubscription2.upgrade = true;
                    }
                    tL_payments_canPurchaseStore.purpose = tL_inputStorePaymentPremiumSubscription2;
                    ConnectionsManager.getInstance(i11).sendRequest(tL_payments_canPurchaseStore, new ou(eVar2, tL_inputStorePaymentPremiumSubscription2, ru8Var, oj0Var, i11, tL_payments_canPurchaseStore));
                    return;
                }
                return;
            case 11:
                TLObject tLObject6 = (TLObject) obj4;
                vy0[] vy0VarArr = (vy0[]) obj;
                cyb cybVar2 = (cyb) obj2;
                TLRPC.TL_messages_checkChatInvite tL_messages_checkChatInvite = (TLRPC.TL_messages_checkChatInvite) obj3;
                ((o61) obj5).setLoading(false);
                if (tLObject6 instanceof TLRPC.ChatInvite) {
                    TLRPC.ChatInvite chatInvite = (TLRPC.ChatInvite) tLObject6;
                    TL_stars.TL_starsSubscriptionPricing tL_starsSubscriptionPricing = chatInvite.subscription_pricing;
                    if (tL_starsSubscriptionPricing == null) {
                        new m41(vy0VarArr[0].E, cybVar2).t(ki6.M0(2131743437, null), null).k(false);
                        return;
                    }
                    final long j = tL_starsSubscriptionPricing.amount;
                    g7b.v(i, false).i0(tL_messages_checkChatInvite.hash, chatInvite, new vmc() {
                        @Override
                        public final void a(Object obj8, Object obj9) {
                            Long l = (Long) obj9;
                            if ("paid".equals((String) obj8) && l.longValue() != 0) {
                                bm.f3(new ld2(l, i, j, (byte) 6));
                            }
                        }
                    });
                    return;
                }
                new m41(vy0VarArr[0].E, cybVar2).t(ki6.M0(2131748631, null), null).k(false);
                return;
            default:
                ((aib) obj5).c((TLObject) obj4, this.e, (ArrayList) obj3, (boolean[]) obj2, this.b);
                return;
        }
    }

    public of(aib aibVar, TLObject tLObject, Object obj, ArrayList arrayList, boolean[] zArr, int i) {
        this.a = (byte) 12;
        this.c = aibVar;
        this.d = tLObject;
        this.e = obj;
        this.f = arrayList;
        this.h = zArr;
        this.b = i;
    }

    public of(KeyEvent.Callback callback, Object obj, int i, Object obj2, Object obj3, TLObject tLObject, byte b) {
        this.a = b;
        this.c = callback;
        this.d = obj;
        this.b = i;
        this.e = obj2;
        this.f = obj3;
        this.h = tLObject;
    }

    public of(Object obj, int i, TLObject tLObject, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = tLObject;
        this.e = obj2;
        this.f = obj3;
        this.h = obj4;
    }

    public of(Object obj, Object obj2, Object obj3, int i, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = i;
        this.f = obj4;
        this.h = obj5;
    }

    public of(Object obj, Object obj2, Object obj3, Object obj4, int i, Object obj5, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
        this.b = i;
        this.h = obj5;
    }

    public of(TLObject tLObject, int i, de deVar, Context context, cyb cybVar, ti5 ti5Var) {
        this.a = (byte) 4;
        this.c = tLObject;
        this.b = i;
        this.d = deVar;
        this.e = context;
        this.h = cybVar;
        this.f = ti5Var;
    }
}
