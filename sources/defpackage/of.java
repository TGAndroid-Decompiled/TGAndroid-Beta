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

    public of(o61 o61Var, TLObject tLObject, vy0[] vy0VarArr, yxb yxbVar, int i, TLRPC.TL_messages_checkChatInvite tL_messages_checkChatInvite) {
        this.a = (byte) 11;
        this.c = o61Var;
        this.d = tLObject;
        this.e = vy0VarArr;
        this.h = yxbVar;
        this.b = i;
        this.f = tL_messages_checkChatInvite;
    }

    @Override
    public final void run() {
        eh9 V;
        byte b = this.a;
        final int i = this.b;
        Object obj = this.e;
        Object obj2 = this.h;
        Object obj3 = this.f;
        Object obj4 = this.d;
        Object obj5 = this.c;
        switch (b) {
            case 0:
                new aba((Activity) obj5, (TLRPC.Chat) obj4, (TLRPC.User) obj, new be(i, (ql7) obj3, (byte) 2), (yxb) obj2).show();
                return;
            case 1:
                gp5 gp5Var = (gp5) obj5;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj;
                TLObject tLObject = (TLObject) obj3;
                bv bvVar = (bv) obj2;
                gp5Var.r = false;
                if (!((ay) obj4).e.isEmpty()) {
                    if (tL_error == null) {
                        TLRPC.TL_contacts_resolvedPeer tL_contacts_resolvedPeer = (TLRPC.TL_contacts_resolvedPeer) tLObject;
                        if (!tL_contacts_resolvedPeer.chats.isEmpty()) {
                            lj7.s1(i).k4(tL_contacts_resolvedPeer.users, false);
                            lj7.s1(i).d4(tL_contacts_resolvedPeer.chats, false);
                            zl7.a0(i).q1(tL_contacts_resolvedPeer.users, tL_contacts_resolvedPeer.chats, false, true);
                            TLRPC.Chat chat = tL_contacts_resolvedPeer.chats.get(0);
                            gp5Var.n = chat;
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
                ((hf0) obj5).e((Runnable[]) obj4, (Bitmap) obj, (ux5) obj3, this.b, (r3e[]) obj2);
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
                        bg4.g(e, true);
                        return;
                    }
                } else if (tL_error2 != null) {
                    zw0Var.Y(tL_error2.text);
                    return;
                } else {
                    String[] strArr = {"cancelled"};
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(zw0Var.getContext());
                    String M0 = hi6.M0(2131752873, null);
                    de deVar = alertDialog$Builder.a;
                    deVar.S = M0;
                    deVar.U = hi6.M0(2131752874, null);
                    alertDialog$Builder.j(hi6.M0(2131752884, null), new o(zw0Var, strArr, (byte) 25));
                    alertDialog$Builder.g(hi6.M0(2131752879, null), new ao0((byte) 7));
                    zw0Var.W(3, deVar, new pv0(strArr, i2, uw0Var, ww0Var, (byte) 1));
                    return;
                }
            case 4:
                int i3 = 0;
                TLObject tLObject2 = (TLObject) obj5;
                de deVar2 = (de) obj4;
                Context context = (Context) obj;
                yxb yxbVar = (yxb) obj2;
                qi5 qi5Var = (qi5) obj3;
                boolean z2 = tLObject2 instanceof TLRPC.Updates;
                int i4 = this.b;
                if (z2) {
                    TLRPC.Updates updates = (TLRPC.Updates) tLObject2;
                    lj7.s1(i4).k4(updates.users, false);
                    lj7.s1(i4).d4(updates.chats, false);
                    ArrayList z0 = lj7.z0(updates, TL_update.TL_updateGroupCall.class);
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
                        wa1.n0(context, i4, tL_inputGroupCall, groupCall.invite_link, yxbVar, true, true);
                        bm.f3(qi5Var);
                        return;
                    }
                    return;
                } else if (tLObject2 instanceof TL_phone.groupCall) {
                    TL_phone.groupCall groupcall = (TL_phone.groupCall) tLObject2;
                    lj7.s1(i4).k4(groupcall.users, false);
                    lj7.s1(i4).d4(groupcall.chats, false);
                    TL_phone.exportGroupCallInvite exportgroupcallinvite = new TL_phone.exportGroupCallInvite();
                    TLRPC.TL_inputGroupCall tL_inputGroupCall2 = new TLRPC.TL_inputGroupCall();
                    exportgroupcallinvite.call = tL_inputGroupCall2;
                    TLRPC.GroupCall groupCall2 = groupcall.call;
                    tL_inputGroupCall2.id = groupCall2.id;
                    tL_inputGroupCall2.access_hash = groupCall2.access_hash;
                    ConnectionsManager.getInstance(i4).sendRequest(exportgroupcallinvite, new ou(deVar2, context, i4, exportgroupcallinvite, yxbVar, qi5Var));
                    return;
                } else {
                    deVar2.dismiss();
                    bm.f3(qi5Var);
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
                        lj7.s1(ze2Var.C.a).k4(groupparticipants.users, false);
                        lj7.s1(ze2Var.C.a).d4(groupparticipants.chats, false);
                        int size2 = groupparticipants.participants.size();
                        for (int i5 = 0; i5 < size2; i5++) {
                            TLRPC.GroupCallParticipant groupCallParticipant = groupparticipants.participants.get(i5);
                            long C1 = ab7.C1(groupCallParticipant.peer);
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
                        rv7.f(ze2Var.C.a).k(168, Long.valueOf(ze2Var.c), Long.valueOf(ze2Var.b.id), Boolean.FALSE);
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
                w57 w57Var = (w57) obj5;
                mia miaVar = (mia) obj;
                String str = miaVar.b;
                d47 d47Var = (d47) obj3;
                boolean z3 = false;
                int i6 = this.b;
                pq5 pq5Var = (pq5) obj2;
                v37 v37Var = w57Var.b;
                a37 M = v37Var.M((IBinder) obj4);
                if (M != null && v37Var.X(M)) {
                    try {
                        np2 c = np2.c(miaVar);
                        Object obj7 = c.g;
                        int i7 = c.b;
                        if (!c.a()) {
                            jqd.f("MediaSessionStub", "Can't execute predefined custom command: ".concat(str));
                            w57.W(d47Var, M, i6, new mja(-6));
                            return;
                        }
                        mia miaVar2 = c.a;
                        if (miaVar2 != null) {
                            if (miaVar2.a == 40010) {
                                z3 = true;
                            }
                            k7f.p(z3);
                            w57Var.d(pq5Var, i6, null, 40010, new l57(new o57(c), (byte) 1));
                            return;
                        }
                        d47Var.t();
                        ip8 ip8Var = d47Var.t;
                        if (i7 == 1) {
                            if (obj7 == null) {
                                if (!ip8Var.s()) {
                                    z3 = true;
                                }
                            } else {
                                z3 = ((Boolean) obj7).booleanValue();
                            }
                        }
                        if (z3) {
                            w57Var.Q(M, i6);
                        } else if (i7 == 31) {
                            obj7.getClass();
                            w57Var.S(M, i6, 31, new l57(new gt6(new ts6((kz6) obj7, (byte) 8), new i57((byte) 11), (byte) 5), (byte) 1));
                        } else {
                            w57Var.S(M, i6, i7, w57.X(new o57(c)));
                        }
                        v37Var.F(M);
                        return;
                    } catch (RuntimeException e2) {
                        jqd.g("MediaSessionStub", "Failed to convert predefined custom command: ".concat(str), e2);
                        w57.W(d47Var, M, i6, new mja(-3));
                        return;
                    }
                }
                return;
            case 7:
                TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest = (TLRPC.TL_urlAuthResultRequest) obj5;
                String[] strArr2 = (String[]) obj4;
                Context context2 = (Context) obj;
                yy7 yy7Var = (yy7) obj3;
                e eVar = (e) obj2;
                if (!tL_urlAuthResultRequest.match_codes.isEmpty() && TextUtils.isEmpty(strArr2[0])) {
                    az7.c(context2, this.b, tL_urlAuthResultRequest.match_codes, tL_urlAuthResultRequest.domain, new l85(strArr2, yy7Var, (byte) 15), true, new vc((byte) 10), eVar.getResourceProvider());
                    return;
                } else {
                    yy7Var.run();
                    return;
                }
            case 8:
                TLObject tLObject4 = (TLObject) obj5;
                TLRPC.PhotoSize photoSize = (TLRPC.PhotoSize) obj4;
                TLRPC.PhotoSize photoSize2 = (TLRPC.PhotoSize) obj;
                iu1 iu1Var = (iu1) obj3;
                fr5 fr5Var = (fr5) obj2;
                if (tLObject4 instanceof TLRPC.TL_photos_photo) {
                    TLRPC.TL_photos_photo tL_photos_photo = (TLRPC.TL_photos_photo) tLObject4;
                    lj7.s1(i).k4(tL_photos_photo.users, false);
                    TLRPC.User X1 = lj7.s1(i).X1(Long.valueOf(dlc.h(i).n));
                    TLRPC.Photo photo = tL_photos_photo.photo;
                    if ((photo instanceof TLRPC.TL_photo) && X1 != null) {
                        TLRPC.PhotoSize x = wf4.x(photo.sizes, 100, false, null, false);
                        TLRPC.PhotoSize x2 = wf4.x(tL_photos_photo.photo.sizes, 1000, false, null, false);
                        if (x != null && photoSize != null && photoSize.location != null) {
                            wf4.H(i);
                            File L = wf4.L(x, null, true, true);
                            wf4.H(i);
                            wf4.L(photoSize.location, null, true, true).renameTo(L);
                            StringBuilder sb = new StringBuilder();
                            sb.append(photoSize.location.volume_id);
                            sb.append("_");
                            String k = ps9.k(sb, photoSize.location.local_id, "@50_50");
                            StringBuilder sb2 = new StringBuilder();
                            sb2.append(x.location.volume_id);
                            sb2.append("_");
                            rt5.z().P(k, ps9.k(sb2, x.location.local_id, "@50_50"), st5.l(i, 1, X1));
                        }
                        if (x2 != null && photoSize2 != null && photoSize2.location != null) {
                            wf4.H(i);
                            File L2 = wf4.L(x2, null, true, true);
                            wf4.H(i);
                            wf4.L(photoSize2.location, null, true, true).renameTo(L2);
                        }
                        ji8.a(tL_photos_photo.photo, X1, false);
                        dlc.h(i).v(X1);
                        dlc.h(i).u(true);
                        iu1Var.run();
                        m41.b0(fr5Var.getLastFragment()).V(Collections.singletonList(X1), bm.V2(hi6.M0(2131754204, null)), bm.Q2(hi6.M0(2131754205, null), -1, 0, new ji7(i, fr5Var, (byte) 9), null), null).j();
                        return;
                    }
                    return;
                }
                return;
            case 9:
                pr8 pr8Var = (pr8) obj5;
                TLObject tLObject5 = (TLObject) obj;
                ArrayList arrayList3 = (ArrayList) obj3;
                TLRPC.PollAnswerVoters pollAnswerVoters = (TLRPC.PollAnswerVoters) obj2;
                lr8 lr8Var = pr8Var.i1;
                ArrayList arrayList4 = pr8Var.s1;
                jr8 jr8Var = pr8Var.h1;
                ArrayList arrayList5 = pr8Var.v1;
                arrayList5.remove(((Integer[]) obj4)[i]);
                if (tLObject5 != null) {
                    TLRPC.TL_messages_votesList tL_messages_votesList = (TLRPC.TL_messages_votesList) tLObject5;
                    lj7.s1(pr8Var.a).k4(tL_messages_votesList.users, false);
                    if (!tL_messages_votesList.votes.isEmpty()) {
                        arrayList3.add(new or8(tL_messages_votesList, pollAnswerVoters.option));
                    }
                    if (arrayList5.isEmpty()) {
                        int size3 = arrayList3.size();
                        boolean z4 = false;
                        for (int i8 = 0; i8 < size3; i8++) {
                            or8 or8Var = (or8) arrayList3.get(i8);
                            int size4 = arrayList4.size();
                            int i9 = 0;
                            while (true) {
                                if (i9 < size4) {
                                    or8 or8Var2 = (or8) arrayList4.get(i9);
                                    if (Arrays.equals(or8Var.d, or8Var2.d)) {
                                        or8Var2.c = or8Var.c;
                                        z4 = (or8Var2.a == or8Var.a && or8Var2.b.size() == or8Var.b.size()) ? true : true;
                                        or8Var2.a = or8Var.a;
                                        or8Var2.b = or8Var.b;
                                    } else {
                                        i9++;
                                    }
                                }
                            }
                        }
                        pr8Var.B1 = false;
                        if (jr8Var != null) {
                            if (pr8Var.z0 == 0 && pr8Var.G == null && !z4) {
                                int childCount = jr8Var.getChildCount();
                                ArrayList arrayList6 = new ArrayList();
                                for (int i10 = 0; i10 < childCount; i10++) {
                                    View childAt = jr8Var.getChildAt(i10);
                                    if (childAt instanceof PollVotesAlert$UserCell) {
                                        View H = jr8Var.H(childAt);
                                        if (H == null) {
                                            V = null;
                                        } else {
                                            V = jr8Var.V(H);
                                        }
                                        if (V != null) {
                                            PollVotesAlert$UserCell pollVotesAlert$UserCell = (PollVotesAlert$UserCell) childAt;
                                            pollVotesAlert$UserCell.E = arrayList6;
                                            pollVotesAlert$UserCell.setEnabled(true);
                                            lr8Var.y(V);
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
                                pr8Var.B1 = false;
                                return;
                            }
                            if (z4) {
                                pr8Var.A0();
                            }
                            lr8Var.X(false);
                            return;
                        }
                        return;
                    }
                    return;
                }
                pr8Var.dismiss();
                return;
            case 10:
                e eVar2 = (e) obj4;
                List<Purchase> list = (List) obj;
                oj0 oj0Var = (oj0) obj3;
                ou8 ou8Var = (ou8) obj2;
                if (((qj0) obj5).a == 0) {
                    hh0 hh0Var = new hh0(eVar2, (byte) 6);
                    int i11 = this.b;
                    if (list != null && !list.isEmpty() && !dlc.h(i11).p()) {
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
                    ConnectionsManager.getInstance(i11).sendRequest(tL_payments_canPurchaseStore, new ou(eVar2, tL_inputStorePaymentPremiumSubscription2, ou8Var, oj0Var, i11, tL_payments_canPurchaseStore));
                    return;
                }
                return;
            case 11:
                TLObject tLObject6 = (TLObject) obj4;
                vy0[] vy0VarArr = (vy0[]) obj;
                yxb yxbVar2 = (yxb) obj2;
                TLRPC.TL_messages_checkChatInvite tL_messages_checkChatInvite = (TLRPC.TL_messages_checkChatInvite) obj3;
                ((o61) obj5).setLoading(false);
                if (tLObject6 instanceof TLRPC.ChatInvite) {
                    TLRPC.ChatInvite chatInvite = (TLRPC.ChatInvite) tLObject6;
                    TL_stars.TL_starsSubscriptionPricing tL_starsSubscriptionPricing = chatInvite.subscription_pricing;
                    if (tL_starsSubscriptionPricing == null) {
                        new m41(vy0VarArr[0].E, yxbVar2).t(hi6.M0(2131743437, null), null).k(false);
                        return;
                    }
                    final long j = tL_starsSubscriptionPricing.amount;
                    d7b.v(i, false).i0(tL_messages_checkChatInvite.hash, chatInvite, new qmc() {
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
                new m41(vy0VarArr[0].E, yxbVar2).t(hi6.M0(2131748631, null), null).k(false);
                return;
            default:
                ((vhb) obj5).c((TLObject) obj4, this.e, (ArrayList) obj3, (boolean[]) obj2, this.b);
                return;
        }
    }

    public of(vhb vhbVar, TLObject tLObject, Object obj, ArrayList arrayList, boolean[] zArr, int i) {
        this.a = (byte) 12;
        this.c = vhbVar;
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

    public of(TLObject tLObject, int i, de deVar, Context context, yxb yxbVar, qi5 qi5Var) {
        this.a = (byte) 4;
        this.c = tLObject;
        this.b = i;
        this.d = deVar;
        this.e = context;
        this.h = yxbVar;
        this.f = qi5Var;
    }
}
