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

    public pg(d81 d81Var, TLObject tLObject, h01[] h01VarArr, z6c z6cVar, int i, TLMethod_messages_checkChatInvite tLMethod_messages_checkChatInvite) {
        this.a = (byte) 12;
        this.c = d81Var;
        this.d = tLObject;
        this.e = h01VarArr;
        this.h = z6cVar;
        this.b = i;
        this.f = tLMethod_messages_checkChatInvite;
    }

    @Override
    public final void run() {
        vo9 W;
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
                new mja((Activity) obj5, (TLRPC.Chat) obj4, (TLRPC.User) obj, new cf(i, (hs7) obj3, (byte) 2), (z6c) obj2).show();
                return;
            case 1:
                ev5 ev5Var = (ev5) obj5;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj;
                TLObject tLObject = (TLObject) obj3;
                dw dwVar = (dw) obj2;
                ev5Var.r = false;
                if (!((dz) obj4).e.isEmpty()) {
                    if (tL_error == null) {
                        TLRPC.TL_contacts_resolvedPeer tL_contacts_resolvedPeer = (TLRPC.TL_contacts_resolvedPeer) tLObject;
                        if (!tL_contacts_resolvedPeer.chats.isEmpty()) {
                            cq7.w1(i).p4(tL_contacts_resolvedPeer.users, false);
                            cq7.w1(i).i4(tL_contacts_resolvedPeer.chats, false);
                            qs7.a0(i).q1(tL_contacts_resolvedPeer.users, tL_contacts_resolvedPeer.chats, false, true);
                            TLRPC.Chat chat = tL_contacts_resolvedPeer.chats.get(0);
                            ev5Var.n = chat;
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
                ((sg0) obj5).e((Runnable[]) obj4, (Bitmap) obj, (e46) obj3, this.b, (vfe[]) obj2);
                return;
            case 3:
                ly0 ly0Var = (ly0) obj5;
                gy0 gy0Var = (gy0) obj;
                iy0 iy0Var = (iy0) obj3;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                boolean z2 = ((TLObject) obj4) instanceof TLRPC.TL_boolTrue;
                int i2 = this.b;
                if (z2) {
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("status", "allowed");
                        ly0.t(i2, gy0Var, iy0Var, "write_access_requested", jSONObject);
                        return;
                    } catch (Exception e) {
                        rk4.g(e, true);
                        return;
                    }
                } else if (tL_error2 != null) {
                    ly0Var.Y(tL_error2.text);
                    return;
                } else {
                    String[] strArr = {"cancelled"};
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(ly0Var.getContext());
                    String M0 = uo6.M0(2131752841, null);
                    ef efVar = alertDialog$Builder.a;
                    efVar.V = M0;
                    efVar.X = uo6.M0(2131752842, null);
                    alertDialog$Builder.j(uo6.M0(2131752852, null), new n(ly0Var, strArr, (byte) 25));
                    alertDialog$Builder.g(uo6.M0(2131752847, null), new oo0((byte) 9));
                    ly0Var.W(3, efVar, new bx0(strArr, i2, gy0Var, iy0Var, (byte) 1));
                    return;
                }
            case 4:
                TLObject tLObject2 = (TLObject) obj5;
                ef efVar2 = (ef) obj4;
                Context context = (Context) obj;
                z6c z6cVar = (z6c) obj2;
                po5 po5Var = (po5) obj3;
                boolean z3 = tLObject2 instanceof TLRPC.Updates;
                int i3 = this.b;
                if (z3) {
                    TLRPC.Updates updates = (TLRPC.Updates) tLObject2;
                    cq7.w1(i3).p4(updates.users, false);
                    cq7.w1(i3).i4(updates.chats, false);
                    ArrayList A0 = cq7.A0(updates, TL_update.TL_updateGroupCall.class);
                    int size = A0.size();
                    int i4 = 0;
                    TLRPC.GroupCall groupCall = null;
                    while (i4 < size) {
                        Object obj6 = A0.get(i4);
                        i4++;
                        groupCall = ((TL_update.TL_updateGroupCall) obj6).call;
                    }
                    efVar2.dismiss();
                    if (groupCall != null) {
                        TLRPC.TL_inputGroupCall tL_inputGroupCall = new TLRPC.TL_inputGroupCall();
                        tL_inputGroupCall.id = groupCall.id;
                        tL_inputGroupCall.access_hash = groupCall.access_hash;
                        kc1.t0(context, i3, tL_inputGroupCall, groupCall.invite_link, z6cVar, true, true);
                        cn.g3(po5Var);
                        return;
                    }
                    return;
                } else if (tLObject2 instanceof TL_phone.groupCall) {
                    TL_phone.groupCall groupcall = (TL_phone.groupCall) tLObject2;
                    cq7.w1(i3).p4(groupcall.users, false);
                    cq7.w1(i3).i4(groupcall.chats, false);
                    TLMethod_phone_exportGroupCallInvite tLMethod_phone_exportGroupCallInvite = new TLMethod_phone_exportGroupCallInvite();
                    TLRPC.TL_inputGroupCall tL_inputGroupCall2 = new TLRPC.TL_inputGroupCall();
                    tLMethod_phone_exportGroupCallInvite.call = tL_inputGroupCall2;
                    TLRPC.GroupCall groupCall2 = groupcall.call;
                    tL_inputGroupCall2.id = groupCall2.id;
                    tL_inputGroupCall2.access_hash = groupCall2.access_hash;
                    ConnectionsManager.getInstance(i3).sendRequest(tLMethod_phone_exportGroupCallInvite, new qv(efVar2, context, i3, tLMethod_phone_exportGroupCallInvite, z6cVar, po5Var));
                    return;
                } else {
                    efVar2.dismiss();
                    cn.g3(po5Var);
                    return;
                }
            case 5:
                dh2 dh2Var = (dh2) obj5;
                TLObject tLObject3 = (TLObject) obj4;
                lv0 lv0Var = (lv0) obj;
                ArrayList arrayList = (ArrayList) obj3;
                HashSet hashSet = (HashSet) obj2;
                HashSet hashSet2 = dh2Var.n;
                ArrayList arrayList2 = dh2Var.e;
                if (dh2Var.G.remove(Integer.valueOf(i))) {
                    if (tLObject3 != null) {
                        TL_phone.groupParticipants groupparticipants = (TL_phone.groupParticipants) tLObject3;
                        cq7.w1(dh2Var.C.a).p4(groupparticipants.users, false);
                        cq7.w1(dh2Var.C.a).i4(groupparticipants.chats, false);
                        int size2 = groupparticipants.participants.size();
                        int i5 = 0;
                        while (i5 < size2) {
                            TLRPC.GroupCallParticipant groupCallParticipant = groupparticipants.participants.get(i5);
                            char c2 = c;
                            int i6 = i5;
                            long F1 = qh7.F1(groupCallParticipant.peer);
                            TLRPC.GroupCallParticipant groupCallParticipant2 = (TLRPC.GroupCallParticipant) dh2Var.d.f(F1);
                            if (groupCallParticipant2 != null) {
                                arrayList2.remove(groupCallParticipant2);
                                dh2Var.o(groupCallParticipant2, false);
                            }
                            dh2Var.d.k(F1, groupCallParticipant);
                            arrayList2.add(groupCallParticipant);
                            dh2Var.o(groupCallParticipant, true);
                            if (hashSet2.contains(Long.valueOf(F1))) {
                                Long valueOf = Long.valueOf(F1);
                                hashSet2.remove(valueOf);
                                dh2Var.j.remove(valueOf);
                            }
                            i5 = i6 + 1;
                            c = c2;
                        }
                        char c3 = c;
                        if (dh2Var.b.participants_count < dh2Var.d.m()) {
                            dh2Var.b.participants_count = dh2Var.d.m();
                        }
                        dh2Var.B();
                        v28 f = v28.f(dh2Var.C.a);
                        Long valueOf2 = Long.valueOf(dh2Var.c);
                        Long valueOf3 = Long.valueOf(dh2Var.b.id);
                        Object[] objArr = new Object[3];
                        objArr[0] = valueOf2;
                        objArr[1] = valueOf3;
                        objArr[c3] = Boolean.FALSE;
                        f.k(168, objArr);
                        if (lv0Var != null) {
                            ((VoIPService) lv0Var.c).lambda$createGroupInstance$73(lv0Var.b, (int[]) lv0Var.d, arrayList);
                        } else {
                            dh2Var.x();
                        }
                    }
                    hashSet.removeAll(arrayList);
                    return;
                }
                return;
            case 6:
                xg xgVar = (xg) obj3;
                int k = si4.k(((qi4) obj5).a, i, (TLMethod) obj, new o34(xgVar, (ArrayList) obj2, (byte) 1), 0);
                ((int[]) obj4)[0] = k;
                if (k == 0) {
                    si4.e.postRunnable(new pi4(xgVar, (byte) 2), 0L);
                    return;
                }
                return;
            case 7:
                nc7 nc7Var = (nc7) obj5;
                dra draVar = (dra) obj;
                String str = draVar.b;
                ta7 ta7Var = (ta7) obj3;
                boolean z4 = false;
                int i7 = this.b;
                nw5 nw5Var = (nw5) obj2;
                ma7 ma7Var = nc7Var.b;
                s97 R = ma7Var.R((IBinder) obj4);
                if (R != null && ma7Var.c0(R)) {
                    try {
                        sr2 c4 = sr2.c(draVar);
                        Object obj7 = c4.g;
                        int i8 = c4.b;
                        if (!c4.a()) {
                            b2e.g("MediaSessionStub", "Can't execute predefined custom command: ".concat(str));
                            nc7.W(ta7Var, R, i7, new csa(-6));
                            return;
                        }
                        dra draVar2 = c4.a;
                        if (draVar2 != null) {
                            if (draVar2.a == 40010) {
                                z4 = true;
                            }
                            tjf.q(z4);
                            nc7Var.d(nw5Var, i7, null, 40010, new cc7(new fc7(c4), (byte) 1));
                            return;
                        }
                        ta7Var.t();
                        pw8 pw8Var = ta7Var.t;
                        if (i8 == 1) {
                            if (obj7 == null) {
                                if (!pw8Var.s()) {
                                    z4 = true;
                                }
                            } else {
                                z4 = ((Boolean) obj7).booleanValue();
                            }
                        }
                        if (z4) {
                            nc7Var.Q(R, i7);
                        } else if (i8 == 31) {
                            obj7.getClass();
                            nc7Var.S(R, i7, 31, new cc7(new tu6(new gs6((d67) obj7, (byte) 12), new zb7((byte) 15), (byte) 7), (byte) 1));
                        } else {
                            nc7Var.S(R, i7, i8, nc7.X(new fc7(c4)));
                        }
                        ma7Var.E(R);
                        return;
                    } catch (RuntimeException e2) {
                        b2e.h("MediaSessionStub", "Failed to convert predefined custom command: ".concat(str), e2);
                        nc7.W(ta7Var, R, i7, new csa(-3));
                        return;
                    }
                }
                return;
            case 8:
                TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest = (TLRPC.TL_urlAuthResultRequest) obj5;
                String[] strArr2 = (String[]) obj4;
                Context context2 = (Context) obj;
                d68 d68Var = (d68) obj3;
                e eVar = (e) obj2;
                if (!tL_urlAuthResultRequest.match_codes.isEmpty() && TextUtils.isEmpty(strArr2[0])) {
                    f68.c(context2, this.b, tL_urlAuthResultRequest.match_codes, tL_urlAuthResultRequest.domain, new fe5(strArr2, d68Var, (byte) 17), true, new wd((byte) 10), eVar.getResourceProvider());
                    return;
                }
                d68Var.run();
                return;
            case 9:
                TLObject tLObject4 = (TLObject) obj5;
                TLRPC.PhotoSize photoSize = (TLRPC.PhotoSize) obj4;
                TLRPC.PhotoSize photoSize2 = (TLRPC.PhotoSize) obj;
                wv1 wv1Var = (wv1) obj3;
                dx5 dx5Var = (dx5) obj2;
                if (tLObject4 instanceof TLRPC.TL_photos_photo) {
                    TLRPC.TL_photos_photo tL_photos_photo = (TLRPC.TL_photos_photo) tLObject4;
                    cq7.w1(i).p4(tL_photos_photo.users, false);
                    TLRPC.User b2 = cq7.w1(i).b2(Long.valueOf(yuc.h(i).n));
                    TLRPC.Photo photo = tL_photos_photo.photo;
                    if ((photo instanceof TLRPC.TL_photo) && b2 != null) {
                        TLRPC.PhotoSize y = mk4.y(photo.sizes, 100, false, null, false);
                        TLRPC.PhotoSize y2 = mk4.y(tL_photos_photo.photo.sizes, 1000, false, null, false);
                        if (y != null && photoSize != null && photoSize.location != null) {
                            mk4.I(i);
                            File M = mk4.M(y, null, true, true);
                            mk4.I(i);
                            mk4.M(photoSize.location, null, true, true).renameTo(M);
                            StringBuilder sb = new StringBuilder();
                            sb.append(photoSize.location.volume_id);
                            sb.append("_");
                            String j = bxb.j(sb, photoSize.location.local_id, "@50_50");
                            StringBuilder sb2 = new StringBuilder();
                            sb2.append(y.location.volume_id);
                            sb2.append("_");
                            sz5.z().P(j, bxb.j(sb2, y.location.local_id, "@50_50"), tz5.l(i, 1, b2));
                        }
                        if (y2 != null && photoSize2 != null && photoSize2.location != null) {
                            mk4.I(i);
                            File M2 = mk4.M(y2, null, true, true);
                            mk4.I(i);
                            mk4.M(photoSize2.location, null, true, true).renameTo(M2);
                        }
                        qp8.a(tL_photos_photo.photo, b2, false);
                        yuc.h(i).v(b2);
                        yuc.h(i).u(true);
                        wv1Var.run();
                        b61.b0(dx5Var.getLastFragment()).V(Collections.singletonList(b2), cn.W2(uo6.M0(2131754172, null)), cn.R2(uo6.M0(2131754173, null), -1, 0, new pr7(i, dx5Var, (byte) 8), null), null).j();
                        return;
                    }
                    return;
                }
                return;
            case 10:
                xy8 xy8Var = (xy8) obj5;
                TLObject tLObject5 = (TLObject) obj;
                ArrayList arrayList3 = (ArrayList) obj3;
                TLRPC.PollAnswerVoters pollAnswerVoters = (TLRPC.PollAnswerVoters) obj2;
                sy8 sy8Var = xy8Var.l1;
                ArrayList arrayList4 = xy8Var.v1;
                qy8 qy8Var = xy8Var.k1;
                ArrayList arrayList5 = xy8Var.y1;
                arrayList5.remove(((Integer[]) obj4)[i]);
                if (tLObject5 != null) {
                    TLRPC.TL_messages_votesList tL_messages_votesList = (TLRPC.TL_messages_votesList) tLObject5;
                    cq7.w1(xy8Var.a).p4(tL_messages_votesList.users, false);
                    if (!tL_messages_votesList.votes.isEmpty()) {
                        arrayList3.add(new wy8(tL_messages_votesList, pollAnswerVoters.option));
                    }
                    if (arrayList5.isEmpty()) {
                        int size3 = arrayList3.size();
                        boolean z5 = false;
                        for (int i9 = 0; i9 < size3; i9++) {
                            wy8 wy8Var = (wy8) arrayList3.get(i9);
                            int size4 = arrayList4.size();
                            int i10 = 0;
                            while (true) {
                                if (i10 < size4) {
                                    wy8 wy8Var2 = (wy8) arrayList4.get(i10);
                                    if (Arrays.equals(wy8Var.d, wy8Var2.d)) {
                                        wy8Var2.c = wy8Var.c;
                                        z5 = (wy8Var2.a == wy8Var.a && wy8Var2.b.size() == wy8Var.b.size()) ? true : true;
                                        wy8Var2.a = wy8Var.a;
                                        wy8Var2.b = wy8Var.b;
                                    } else {
                                        i10++;
                                    }
                                }
                            }
                        }
                        xy8Var.E1 = false;
                        if (qy8Var != null) {
                            if (xy8Var.C0 == 0 && xy8Var.J == null && !z5) {
                                int childCount = qy8Var.getChildCount();
                                ArrayList arrayList6 = new ArrayList();
                                for (int i11 = 0; i11 < childCount; i11++) {
                                    View childAt = qy8Var.getChildAt(i11);
                                    if (childAt instanceof PollVotesAlert$UserCell) {
                                        View I = qy8Var.I(childAt);
                                        if (I == null) {
                                            W = null;
                                        } else {
                                            W = qy8Var.W(I);
                                        }
                                        if (W != null) {
                                            PollVotesAlert$UserCell pollVotesAlert$UserCell = (PollVotesAlert$UserCell) childAt;
                                            pollVotesAlert$UserCell.H = arrayList6;
                                            pollVotesAlert$UserCell.setEnabled(true);
                                            sy8Var.y(W);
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
                                xy8Var.E1 = false;
                                return;
                            }
                            if (z5) {
                                xy8Var.B0();
                            }
                            sy8Var.X(false);
                            return;
                        }
                        return;
                    }
                    return;
                }
                xy8Var.dismiss();
                return;
            case 11:
                e eVar2 = (e) obj4;
                List<Purchase> list = (List) obj;
                v6e v6eVar = (v6e) obj3;
                x19 x19Var = (x19) obj2;
                if (((bl0) obj5).a == 0) {
                    ti0 ti0Var = new ti0(eVar2, (byte) 6);
                    int i12 = this.b;
                    if (list != null && !list.isEmpty() && !yuc.h(i12).p()) {
                        for (Purchase purchase : list) {
                            if (purchase.c().contains("telegram_premium")) {
                                TLMethod_payments_assignPlayMarketTransaction tLMethod_payments_assignPlayMarketTransaction = new TLMethod_payments_assignPlayMarketTransaction();
                                TLRPC.TL_dataJSON tL_dataJSON = new TLRPC.TL_dataJSON();
                                tLMethod_payments_assignPlayMarketTransaction.receipt = tL_dataJSON;
                                tL_dataJSON.data = purchase.a;
                                TLRPC.TL_inputStorePaymentPremiumSubscription tL_inputStorePaymentPremiumSubscription = new TLRPC.TL_inputStorePaymentPremiumSubscription();
                                tL_inputStorePaymentPremiumSubscription.restore = true;
                                if (v6eVar != null) {
                                    tL_inputStorePaymentPremiumSubscription.upgrade = true;
                                }
                                tLMethod_payments_assignPlayMarketTransaction.purpose = tL_inputStorePaymentPremiumSubscription;
                                ConnectionsManager.getInstance(i12).sendRequest(tLMethod_payments_assignPlayMarketTransaction, new gj(i12, ti0Var, eVar2, tLMethod_payments_assignPlayMarketTransaction), 66);
                                return;
                            }
                        }
                    }
                    yk0.h().c("telegram_premium", new gy(ti0Var, (byte) 12));
                    TLMethod_payments_canPurchaseStore tLMethod_payments_canPurchaseStore = new TLMethod_payments_canPurchaseStore();
                    TLRPC.TL_inputStorePaymentPremiumSubscription tL_inputStorePaymentPremiumSubscription2 = new TLRPC.TL_inputStorePaymentPremiumSubscription();
                    if (v6eVar != null) {
                        tL_inputStorePaymentPremiumSubscription2.upgrade = true;
                    }
                    tLMethod_payments_canPurchaseStore.purpose = tL_inputStorePaymentPremiumSubscription2;
                    ConnectionsManager.getInstance(i12).sendRequest(tLMethod_payments_canPurchaseStore, new qv(eVar2, tL_inputStorePaymentPremiumSubscription2, x19Var, v6eVar, i12, tLMethod_payments_canPurchaseStore));
                    return;
                }
                return;
            case 12:
                TLObject tLObject6 = (TLObject) obj4;
                h01[] h01VarArr = (h01[]) obj;
                z6c z6cVar2 = (z6c) obj2;
                TLMethod_messages_checkChatInvite tLMethod_messages_checkChatInvite = (TLMethod_messages_checkChatInvite) obj3;
                ((d81) obj5).setLoading(false);
                if (tLObject6 instanceof TLRPC.ChatInvite) {
                    TLRPC.ChatInvite chatInvite = (TLRPC.ChatInvite) tLObject6;
                    TL_stars.TL_starsSubscriptionPricing tL_starsSubscriptionPricing = chatInvite.subscription_pricing;
                    if (tL_starsSubscriptionPricing == null) {
                        new b61(h01VarArr[0].H, z6cVar2).t(uo6.M0(2131743328, null), null).k(false);
                        return;
                    }
                    final long j2 = tL_starsSubscriptionPricing.amount;
                    zfb.v(i, false).i0(tLMethod_messages_checkChatInvite.hash, chatInvite, new vwc() {
                        @Override
                        public final void a(Object obj8, Object obj9) {
                            Long l = (Long) obj9;
                            if ("paid".equals((String) obj8) && l.longValue() != 0) {
                                cn.g3(new g12(l, i, j2, (byte) 7));
                            }
                        }
                    });
                    return;
                }
                new b61(h01VarArr[0].H, z6cVar2).t(uo6.M0(2131748552, null), null).k(false);
                return;
            case 13:
                ((uqb) obj5).c((TLObject) obj4, this.e, (ArrayList) obj3, (boolean[]) obj2, this.b);
                return;
            default:
                pe5 pe5Var = (pe5) obj5;
                a05 a05Var = (a05) obj4;
                String str2 = (String) obj;
                Runnable[] runnableArr = (Runnable[]) obj3;
                zm0 zm0Var = (zm0) obj2;
                if (!pe5Var.i || a05Var.L) {
                    if (fwc.f(i, str2) == null) {
                        z = false;
                    }
                    if (!z && !a05Var.L && !pe5Var.g && pe5Var.m == null) {
                        pe5Var.f();
                        return;
                    }
                    pe5Var.d.remove(runnableArr[0]);
                    if (z && !a05Var.L) {
                        zm0Var.run();
                        return;
                    }
                    return;
                }
                return;
        }
    }

    public pg(uqb uqbVar, TLObject tLObject, Object obj, ArrayList arrayList, boolean[] zArr, int i) {
        this.a = (byte) 13;
        this.c = uqbVar;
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

    public pg(TLObject tLObject, int i, ef efVar, Context context, z6c z6cVar, po5 po5Var) {
        this.a = (byte) 4;
        this.c = tLObject;
        this.b = i;
        this.d = efVar;
        this.e = context;
        this.h = z6cVar;
        this.f = po5Var;
    }
}
