package defpackage;

import android.animation.AnimatorSet;
import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.os.IBinder;
import android.text.TextUtils;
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
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_phone;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_update;
import org.telegram.tlgen.TLMethod_messages_checkChatInvite;
import org.telegram.tlgen.TLMethod_payments_assignPlayMarketTransaction;
import org.telegram.tlgen.TLMethod_payments_canPurchaseStore;
import org.telegram.tlgen.TLMethod_phone_exportGroupCallInvite;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.PollVotesAlert$UserCell;
public final class pg implements Runnable {
    public final byte a;
    public final int b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object h;

    public pg(f81 f81Var, TLObject tLObject, i01[] i01VarArr, h8c h8cVar, int i, TLMethod_messages_checkChatInvite tLMethod_messages_checkChatInvite) {
        this.a = (byte) 12;
        this.c = f81Var;
        this.d = tLObject;
        this.e = i01VarArr;
        this.h = h8cVar;
        this.b = i;
        this.f = tLMethod_messages_checkChatInvite;
    }

    @Override
    public final void run() {
        vp9 W;
        byte b = this.a;
        char c = 2;
        final int i = this.b;
        boolean z = true;
        Object obj = this.e;
        Object obj2 = this.h;
        Object obj3 = this.f;
        Object obj4 = this.d;
        Object obj5 = this.c;
        switch (b) {
            case 0:
                new nka((Activity) obj5, (TLRPC.Chat) obj4, (TLRPC.User) obj, new cf(i, (vs7) obj3, (byte) 2), (h8c) obj2).show();
                return;
            case 1:
                iv5 iv5Var = (iv5) obj5;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj;
                TLObject tLObject = (TLObject) obj3;
                dw dwVar = (dw) obj2;
                iv5Var.r = false;
                if (!((dz) obj4).e.isEmpty()) {
                    if (tL_error == null) {
                        TLRPC.TL_contacts_resolvedPeer tL_contacts_resolvedPeer = (TLRPC.TL_contacts_resolvedPeer) tLObject;
                        if (!tL_contacts_resolvedPeer.chats.isEmpty()) {
                            pq7.v1(i).o4(tL_contacts_resolvedPeer.users, false);
                            pq7.v1(i).h4(tL_contacts_resolvedPeer.chats, false);
                            et7.a0(i).q1(tL_contacts_resolvedPeer.users, tL_contacts_resolvedPeer.chats, false, true);
                            TLRPC.Chat chat = tL_contacts_resolvedPeer.chats.get(0);
                            iv5Var.n = chat;
                            if (chat.left && !chat.kicked) {
                                dwVar.a(0, false);
                                return;
                            } else {
                                dwVar.a(4, false);
                                return;
                            }
                        }
                        dwVar.a(4, false);
                        return;
                    }
                    dwVar.a(4, false);
                    return;
                }
                return;
            case 2:
                ((sg0) obj5).e((Runnable[]) obj4, (Bitmap) obj, (h46) obj3, this.b, (dhe[]) obj2);
                return;
            case 3:
                my0 my0Var = (my0) obj5;
                hy0 hy0Var = (hy0) obj;
                jy0 jy0Var = (jy0) obj3;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                boolean z2 = ((TLObject) obj4) instanceof TLRPC.TL_boolTrue;
                int i2 = this.b;
                if (z2) {
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("status", "allowed");
                        my0.t(i2, hy0Var, jy0Var, "write_access_requested", jSONObject);
                        return;
                    } catch (Exception e) {
                        tk4.g(e, true);
                        return;
                    }
                } else if (tL_error2 != null) {
                    my0Var.Y(tL_error2.text);
                    return;
                } else {
                    String[] strArr = {"cancelled"};
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(my0Var.getContext());
                    String M0 = xo6.M0(2131752841, null);
                    ef efVar = alertDialog$Builder.a;
                    efVar.V = M0;
                    efVar.X = xo6.M0(2131752842, null);
                    alertDialog$Builder.j(xo6.M0(2131752852, null), new n(my0Var, strArr, (byte) 25));
                    alertDialog$Builder.g(xo6.M0(2131752847, null), new po0((byte) 9));
                    my0Var.W(3, efVar, new cx0(strArr, i2, hy0Var, jy0Var, (byte) 1));
                    return;
                }
            case 4:
                TLObject tLObject2 = (TLObject) obj5;
                ef efVar2 = (ef) obj4;
                Context context = (Context) obj;
                h8c h8cVar = (h8c) obj2;
                to5 to5Var = (to5) obj3;
                boolean z3 = tLObject2 instanceof TLRPC.Updates;
                int i3 = this.b;
                if (z3) {
                    TLRPC.Updates updates = (TLRPC.Updates) tLObject2;
                    pq7.v1(i3).o4(updates.users, false);
                    pq7.v1(i3).h4(updates.chats, false);
                    ArrayList z0 = pq7.z0(updates, TL_update.TL_updateGroupCall.class);
                    int size = z0.size();
                    int i4 = 0;
                    TLRPC.GroupCall groupCall = null;
                    while (i4 < size) {
                        Object obj6 = z0.get(i4);
                        i4++;
                        groupCall = ((TL_update.TL_updateGroupCall) obj6).call;
                    }
                    efVar2.dismiss();
                    if (groupCall != null) {
                        TLRPC.TL_inputGroupCall tL_inputGroupCall = new TLRPC.TL_inputGroupCall();
                        tL_inputGroupCall.id = groupCall.id;
                        tL_inputGroupCall.access_hash = groupCall.access_hash;
                        mc1.t0(context, i3, tL_inputGroupCall, groupCall.invite_link, h8cVar, true, true);
                        cn.g3(to5Var);
                        return;
                    }
                    return;
                } else if (tLObject2 instanceof TL_phone.groupCall) {
                    TL_phone.groupCall groupcall = (TL_phone.groupCall) tLObject2;
                    pq7.v1(i3).o4(groupcall.users, false);
                    pq7.v1(i3).h4(groupcall.chats, false);
                    TLMethod_phone_exportGroupCallInvite tLMethod_phone_exportGroupCallInvite = new TLMethod_phone_exportGroupCallInvite();
                    TLRPC.TL_inputGroupCall tL_inputGroupCall2 = new TLRPC.TL_inputGroupCall();
                    tLMethod_phone_exportGroupCallInvite.call = tL_inputGroupCall2;
                    TLRPC.GroupCall groupCall2 = groupcall.call;
                    tL_inputGroupCall2.id = groupCall2.id;
                    tL_inputGroupCall2.access_hash = groupCall2.access_hash;
                    ConnectionsManager.getInstance(i3).sendRequest(tLMethod_phone_exportGroupCallInvite, new qv(efVar2, context, i3, tLMethod_phone_exportGroupCallInvite, h8cVar, to5Var));
                    return;
                } else {
                    efVar2.dismiss();
                    cn.g3(to5Var);
                    return;
                }
            case 5:
                fh2 fh2Var = (fh2) obj5;
                TLObject tLObject3 = (TLObject) obj4;
                mv0 mv0Var = (mv0) obj;
                ArrayList arrayList = (ArrayList) obj3;
                HashSet hashSet = (HashSet) obj2;
                HashSet hashSet2 = fh2Var.n;
                ArrayList arrayList2 = fh2Var.e;
                if (fh2Var.G.remove(Integer.valueOf(i))) {
                    if (tLObject3 != null) {
                        TL_phone.groupParticipants groupparticipants = (TL_phone.groupParticipants) tLObject3;
                        pq7.v1(fh2Var.C.a).o4(groupparticipants.users, false);
                        pq7.v1(fh2Var.C.a).h4(groupparticipants.chats, false);
                        int size2 = groupparticipants.participants.size();
                        int i5 = 0;
                        while (i5 < size2) {
                            TLRPC.GroupCallParticipant groupCallParticipant = groupparticipants.participants.get(i5);
                            char c2 = c;
                            int i6 = i5;
                            long F1 = fi7.F1(groupCallParticipant.peer);
                            TLRPC.GroupCallParticipant groupCallParticipant2 = (TLRPC.GroupCallParticipant) fh2Var.d.f(F1);
                            if (groupCallParticipant2 != null) {
                                arrayList2.remove(groupCallParticipant2);
                                fh2Var.o(groupCallParticipant2, false);
                            }
                            fh2Var.d.k(F1, groupCallParticipant);
                            arrayList2.add(groupCallParticipant);
                            fh2Var.o(groupCallParticipant, true);
                            if (hashSet2.contains(Long.valueOf(F1))) {
                                Long valueOf = Long.valueOf(F1);
                                hashSet2.remove(valueOf);
                                fh2Var.j.remove(valueOf);
                            }
                            i5 = i6 + 1;
                            c = c2;
                        }
                        char c3 = c;
                        if (fh2Var.b.participants_count < fh2Var.d.m()) {
                            fh2Var.b.participants_count = fh2Var.d.m();
                        }
                        fh2Var.B();
                        j38 f = j38.f(fh2Var.C.a);
                        Long valueOf2 = Long.valueOf(fh2Var.c);
                        Long valueOf3 = Long.valueOf(fh2Var.b.id);
                        Object[] objArr = new Object[3];
                        objArr[0] = valueOf2;
                        objArr[1] = valueOf3;
                        objArr[c3] = Boolean.FALSE;
                        f.k(168, objArr);
                        if (mv0Var != null) {
                            ((VoIPService) mv0Var.c).lambda$createGroupInstance$73(mv0Var.b, (int[]) mv0Var.d, arrayList);
                        } else {
                            fh2Var.x();
                        }
                    }
                    hashSet.removeAll(arrayList);
                    return;
                }
                return;
            case 6:
                xg xgVar = (xg) obj3;
                int k = ui4.k(((si4) obj5).a, i, (TLMethod) obj, new q34(xgVar, (ArrayList) obj2, (byte) 1), 0);
                ((int[]) obj4)[0] = k;
                if (k == 0) {
                    ui4.e.postRunnable(new ri4(xgVar, (byte) 2), 0L);
                    return;
                }
                return;
            case 7:
                cd7 cd7Var = (cd7) obj5;
                dsa dsaVar = (dsa) obj;
                String str = dsaVar.b;
                ib7 ib7Var = (ib7) obj3;
                boolean z4 = false;
                int i7 = this.b;
                rw5 rw5Var = (rw5) obj2;
                bb7 bb7Var = cd7Var.b;
                ha7 R = bb7Var.R((IBinder) obj4);
                if (R != null && bb7Var.c0(R)) {
                    try {
                        ur2 c4 = ur2.c(dsaVar);
                        Object obj7 = c4.g;
                        int i8 = c4.b;
                        if (!c4.a()) {
                            j3e.g("MediaSessionStub", "Can't execute predefined custom command: ".concat(str));
                            cd7.W(ib7Var, R, i7, new cta(-6));
                            return;
                        }
                        dsa dsaVar2 = c4.a;
                        if (dsaVar2 != null) {
                            if (dsaVar2.a == 40010) {
                                z4 = true;
                            }
                            alf.q(z4);
                            cd7Var.d(rw5Var, i7, null, 40010, new rc7(new uc7(c4), (byte) 1));
                            return;
                        }
                        ib7Var.t();
                        px8 px8Var = ib7Var.t;
                        if (i8 == 1) {
                            if (obj7 == null) {
                                if (!px8Var.s()) {
                                    z4 = true;
                                }
                            } else {
                                z4 = ((Boolean) obj7).booleanValue();
                            }
                        }
                        if (z4) {
                            cd7Var.Q(R, i7);
                        } else if (i8 == 31) {
                            obj7.getClass();
                            cd7Var.S(R, i7, 31, new rc7(new wu6(new xs6((s67) obj7, (byte) 12), new oc7((byte) 15), (byte) 7), (byte) 1));
                        } else {
                            cd7Var.S(R, i7, i8, cd7.X(new uc7(c4)));
                        }
                        bb7Var.E(R);
                        return;
                    } catch (RuntimeException e2) {
                        j3e.h("MediaSessionStub", "Failed to convert predefined custom command: ".concat(str), e2);
                        cd7.W(ib7Var, R, i7, new cta(-3));
                        return;
                    }
                }
                return;
            case 8:
                TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest = (TLRPC.TL_urlAuthResultRequest) obj5;
                String[] strArr2 = (String[]) obj4;
                Context context2 = (Context) obj;
                r68 r68Var = (r68) obj3;
                e eVar = (e) obj2;
                if (!tL_urlAuthResultRequest.match_codes.isEmpty() && TextUtils.isEmpty(strArr2[0])) {
                    t68.c(context2, this.b, tL_urlAuthResultRequest.match_codes, tL_urlAuthResultRequest.domain, new je5(strArr2, r68Var, (byte) 18), true, new wd((byte) 10), eVar.getResourceProvider());
                    return;
                }
                r68Var.run();
                return;
            case 9:
                TLObject tLObject4 = (TLObject) obj5;
                TLRPC.PhotoSize photoSize = (TLRPC.PhotoSize) obj4;
                TLRPC.PhotoSize photoSize2 = (TLRPC.PhotoSize) obj;
                yv1 yv1Var = (yv1) obj3;
                hx5 hx5Var = (hx5) obj2;
                if (tLObject4 instanceof TLRPC.TL_photos_photo) {
                    TLRPC.TL_photos_photo tL_photos_photo = (TLRPC.TL_photos_photo) tLObject4;
                    pq7.v1(i).o4(tL_photos_photo.users, false);
                    TLRPC.User a2 = pq7.v1(i).a2(Long.valueOf(hwc.h(i).n));
                    TLRPC.Photo photo = tL_photos_photo.photo;
                    if ((photo instanceof TLRPC.TL_photo) && a2 != null) {
                        TLRPC.PhotoSize y = ok4.y(photo.sizes, 100, false, null, false);
                        TLRPC.PhotoSize y2 = ok4.y(tL_photos_photo.photo.sizes, 1000, false, null, false);
                        if (y != null && photoSize != null && photoSize.location != null) {
                            ok4.I(i);
                            File M = ok4.M(y, null, true, true);
                            ok4.I(i);
                            ok4.M(photoSize.location, null, true, true).renameTo(M);
                            StringBuilder sb = new StringBuilder();
                            sb.append(photoSize.location.volume_id);
                            sb.append("_");
                            String i9 = xyb.i(sb, photoSize.location.local_id, "@50_50");
                            StringBuilder sb2 = new StringBuilder();
                            sb2.append(y.location.volume_id);
                            sb2.append("_");
                            wz5.z().P(i9, xyb.i(sb2, y.location.local_id, "@50_50"), xz5.l(i, 1, a2));
                        }
                        if (y2 != null && photoSize2 != null && photoSize2.location != null) {
                            ok4.I(i);
                            File M2 = ok4.M(y2, null, true, true);
                            ok4.I(i);
                            ok4.M(photoSize2.location, null, true, true).renameTo(M2);
                        }
                        qq8.a(tL_photos_photo.photo, a2, false);
                        hwc.h(i).v(a2);
                        hwc.h(i).u(true);
                        yv1Var.run();
                        d61.b0(hx5Var.getLastFragment()).V(Collections.singletonList(a2), cn.W2(xo6.M0(2131754172, null)), cn.R2(xo6.M0(2131754173, null), -1, 0, new ds7(i, hx5Var, (byte) 8), null), null).j();
                        return;
                    }
                    return;
                }
                return;
            case 10:
                wz8 wz8Var = (wz8) obj5;
                TLObject tLObject5 = (TLObject) obj;
                ArrayList arrayList3 = (ArrayList) obj3;
                TLRPC.PollAnswerVoters pollAnswerVoters = (TLRPC.PollAnswerVoters) obj2;
                sz8 sz8Var = wz8Var.l1;
                ArrayList arrayList4 = wz8Var.v1;
                qz8 qz8Var = wz8Var.k1;
                ArrayList arrayList5 = wz8Var.y1;
                arrayList5.remove(((Integer[]) obj4)[i]);
                if (tLObject5 != null) {
                    TLRPC.TL_messages_votesList tL_messages_votesList = (TLRPC.TL_messages_votesList) tLObject5;
                    pq7.v1(wz8Var.a).o4(tL_messages_votesList.users, false);
                    if (!tL_messages_votesList.votes.isEmpty()) {
                        arrayList3.add(new vz8(tL_messages_votesList, pollAnswerVoters.option));
                    }
                    if (arrayList5.isEmpty()) {
                        int size3 = arrayList3.size();
                        boolean z5 = false;
                        for (int i10 = 0; i10 < size3; i10++) {
                            vz8 vz8Var = (vz8) arrayList3.get(i10);
                            int size4 = arrayList4.size();
                            int i11 = 0;
                            while (true) {
                                if (i11 < size4) {
                                    vz8 vz8Var2 = (vz8) arrayList4.get(i11);
                                    if (Arrays.equals(vz8Var.d, vz8Var2.d)) {
                                        vz8Var2.c = vz8Var.c;
                                        z5 = (vz8Var2.a == vz8Var.a && vz8Var2.b.size() == vz8Var.b.size()) ? true : true;
                                        vz8Var2.a = vz8Var.a;
                                        vz8Var2.b = vz8Var.b;
                                    } else {
                                        i11++;
                                    }
                                }
                            }
                        }
                        wz8Var.E1 = false;
                        if (qz8Var != null) {
                            if (wz8Var.C0 == 0 && wz8Var.J == null && !z5) {
                                int childCount = qz8Var.getChildCount();
                                ArrayList arrayList6 = new ArrayList();
                                for (int i12 = 0; i12 < childCount; i12++) {
                                    View childAt = qz8Var.getChildAt(i12);
                                    if (childAt instanceof PollVotesAlert$UserCell) {
                                        View I = qz8Var.I(childAt);
                                        if (I == null) {
                                            W = null;
                                        } else {
                                            W = qz8Var.W(I);
                                        }
                                        if (W != null) {
                                            PollVotesAlert$UserCell pollVotesAlert$UserCell = (PollVotesAlert$UserCell) childAt;
                                            pollVotesAlert$UserCell.H = arrayList6;
                                            pollVotesAlert$UserCell.setEnabled(true);
                                            sz8Var.y(W);
                                            pollVotesAlert$UserCell.H = null;
                                        }
                                    }
                                }
                                if (!arrayList6.isEmpty()) {
                                    AnimatorSet animatorSet = new AnimatorSet();
                                    animatorSet.playTogether(arrayList6);
                                    animatorSet.setDuration(180L);
                                    animatorSet.start();
                                }
                                wz8Var.E1 = false;
                                return;
                            }
                            if (z5) {
                                wz8Var.B0();
                            }
                            sz8Var.X(false);
                            return;
                        }
                        return;
                    }
                    return;
                }
                wz8Var.dismiss();
                return;
            case 11:
                e eVar2 = (e) obj4;
                List<Purchase> list = (List) obj;
                e8e e8eVar = (e8e) obj3;
                x29 x29Var = (x29) obj2;
                if (((bl0) obj5).a == 0) {
                    ti0 ti0Var = new ti0(eVar2, (byte) 6);
                    int i13 = this.b;
                    if (list != null && !list.isEmpty() && !hwc.h(i13).p()) {
                        for (Purchase purchase : list) {
                            if (purchase.c().contains("telegram_premium")) {
                                TLMethod_payments_assignPlayMarketTransaction tLMethod_payments_assignPlayMarketTransaction = new TLMethod_payments_assignPlayMarketTransaction();
                                TLRPC.TL_dataJSON tL_dataJSON = new TLRPC.TL_dataJSON();
                                tLMethod_payments_assignPlayMarketTransaction.receipt = tL_dataJSON;
                                tL_dataJSON.data = purchase.a;
                                TLRPC.TL_inputStorePaymentPremiumSubscription tL_inputStorePaymentPremiumSubscription = new TLRPC.TL_inputStorePaymentPremiumSubscription();
                                tL_inputStorePaymentPremiumSubscription.restore = true;
                                if (e8eVar != null) {
                                    tL_inputStorePaymentPremiumSubscription.upgrade = true;
                                }
                                tLMethod_payments_assignPlayMarketTransaction.purpose = tL_inputStorePaymentPremiumSubscription;
                                ConnectionsManager.getInstance(i13).sendRequest(tLMethod_payments_assignPlayMarketTransaction, new gj(i13, ti0Var, eVar2, tLMethod_payments_assignPlayMarketTransaction), 66);
                                return;
                            }
                        }
                    }
                    yk0.h().c("telegram_premium", new gy(ti0Var, (byte) 12));
                    TLMethod_payments_canPurchaseStore tLMethod_payments_canPurchaseStore = new TLMethod_payments_canPurchaseStore();
                    TLRPC.TL_inputStorePaymentPremiumSubscription tL_inputStorePaymentPremiumSubscription2 = new TLRPC.TL_inputStorePaymentPremiumSubscription();
                    if (e8eVar != null) {
                        tL_inputStorePaymentPremiumSubscription2.upgrade = true;
                    }
                    tLMethod_payments_canPurchaseStore.purpose = tL_inputStorePaymentPremiumSubscription2;
                    ConnectionsManager.getInstance(i13).sendRequest(tLMethod_payments_canPurchaseStore, new qv(eVar2, tL_inputStorePaymentPremiumSubscription2, x29Var, e8eVar, i13, tLMethod_payments_canPurchaseStore));
                    return;
                }
                return;
            case 12:
                TLObject tLObject6 = (TLObject) obj4;
                i01[] i01VarArr = (i01[]) obj;
                h8c h8cVar2 = (h8c) obj2;
                TLMethod_messages_checkChatInvite tLMethod_messages_checkChatInvite = (TLMethod_messages_checkChatInvite) obj3;
                ((f81) obj5).setLoading(false);
                if (tLObject6 instanceof TLRPC.ChatInvite) {
                    TLRPC.ChatInvite chatInvite = (TLRPC.ChatInvite) tLObject6;
                    TL_stars.TL_starsSubscriptionPricing tL_starsSubscriptionPricing = chatInvite.subscription_pricing;
                    if (tL_starsSubscriptionPricing == null) {
                        new d61(i01VarArr[0].H, h8cVar2).t(xo6.M0(2131743325, null), null).k(false);
                        return;
                    }
                    final long j = tL_starsSubscriptionPricing.amount;
                    ygb.v(i, false).i0(tLMethod_messages_checkChatInvite.hash, chatInvite, new dyc() {
                        @Override
                        public final void a(Object obj8, Object obj9) {
                            Long l = (Long) obj9;
                            if ("paid".equals((String) obj8) && l.longValue() != 0) {
                                cn.g3(new i12(l, i, j, (byte) 7));
                            }
                        }
                    });
                    return;
                }
                new d61(i01VarArr[0].H, h8cVar2).t(xo6.M0(2131748549, null), null).k(false);
                return;
            case 13:
                ((trb) obj5).c((TLObject) obj4, this.e, (ArrayList) obj3, (boolean[]) obj2, this.b);
                return;
            default:
                te5 te5Var = (te5) obj5;
                c05 c05Var = (c05) obj4;
                String str2 = (String) obj;
                Runnable[] runnableArr = (Runnable[]) obj3;
                an0 an0Var = (an0) obj2;
                if (!te5Var.i || c05Var.L) {
                    if (nxc.f(i, str2) == null) {
                        z = false;
                    }
                    if (!z && !c05Var.L && !te5Var.g && te5Var.m == null) {
                        te5Var.f();
                        return;
                    }
                    te5Var.d.remove(runnableArr[0]);
                    if (z && !c05Var.L) {
                        an0Var.run();
                        return;
                    }
                    return;
                }
                return;
        }
    }

    public pg(trb trbVar, TLObject tLObject, Object obj, ArrayList arrayList, boolean[] zArr, int i) {
        this.a = (byte) 13;
        this.c = trbVar;
        this.d = tLObject;
        this.e = obj;
        this.f = arrayList;
        this.h = zArr;
        this.b = i;
    }

    public pg(Object obj, int i, TLObject tLObject, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = tLObject;
        this.e = obj2;
        this.f = obj3;
        this.h = obj4;
    }

    public pg(Object obj, Object obj2, int i, Object obj3, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
        this.e = obj3;
        this.f = obj4;
        this.h = obj5;
    }

    public pg(Object obj, Object obj2, Object obj3, int i, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = i;
        this.f = obj4;
        this.h = obj5;
    }

    public pg(Object obj, Object obj2, Object obj3, Object obj4, int i, Object obj5, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
        this.b = i;
        this.h = obj5;
    }

    public pg(TLObject tLObject, int i, ef efVar, Context context, h8c h8cVar, to5 to5Var) {
        this.a = (byte) 4;
        this.c = tLObject;
        this.b = i;
        this.d = efVar;
        this.e = context;
        this.h = h8cVar;
        this.f = to5Var;
    }
}
