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
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.PollVotesAlert$UserCell;
public final class og implements Runnable {
    public final byte a;
    public final int b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object h;

    public og(z71 z71Var, TLObject tLObject, d01[] d01VarArr, krd krdVar, int i, o3d o3dVar) {
        this.a = (byte) 12;
        this.c = z71Var;
        this.d = tLObject;
        this.e = d01VarArr;
        this.h = krdVar;
        this.b = i;
        this.f = o3dVar;
    }

    @Override
    public final void run() {
        pp9 W;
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
                new gka((Activity) obj5, (TLRPC.Chat) obj4, (TLRPC.User) obj, new bf(i, (rs7) obj3, (byte) 2), (krd) obj2).show();
                return;
            case 1:
                zu5 zu5Var = (zu5) obj5;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj;
                TLObject tLObject = (TLObject) obj3;
                bw bwVar = (bw) obj2;
                zu5Var.r = false;
                if (!((bz) obj4).e.isEmpty()) {
                    if (tL_error == null) {
                        ijc ijcVar = (ijc) tLObject;
                        if (!ijcVar.chats.isEmpty()) {
                            kq7.w1(i).q4(ijcVar.users, false);
                            kq7.w1(i).j4(ijcVar.chats, false);
                            at7.b0(i).r1(ijcVar.users, ijcVar.chats, false, true);
                            TLRPC.Chat chat = ijcVar.chats.get(0);
                            zu5Var.n = chat;
                            if (chat.left && !chat.kicked) {
                                bwVar.a(0, false);
                                return;
                            } else {
                                bwVar.a(4, false);
                                return;
                            }
                        }
                        bwVar.a(4, false);
                        return;
                    }
                    bwVar.a(4, false);
                    return;
                }
                return;
            case 2:
                ((pg0) obj5).e((Runnable[]) obj4, (Bitmap) obj, (z36) obj3, this.b, (k0g[]) obj2);
                return;
            case 3:
                hy0 hy0Var = (hy0) obj5;
                cy0 cy0Var = (cy0) obj;
                ey0 ey0Var = (ey0) obj3;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                boolean z2 = ((TLObject) obj4) instanceof TLRPC.TL_boolTrue;
                int i2 = this.b;
                if (z2) {
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("status", "allowed");
                        hy0.t(i2, cy0Var, ey0Var, "write_access_requested", jSONObject);
                        return;
                    } catch (Exception e) {
                        mk4.g(e, true);
                        return;
                    }
                } else if (tL_error2 != null) {
                    hy0Var.Y(tL_error2.text);
                    return;
                } else {
                    String[] strArr = {"cancelled"};
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(hy0Var.getContext());
                    String M0 = qo6.M0(2131752841, null);
                    df dfVar = alertDialog$Builder.a;
                    dfVar.V = M0;
                    dfVar.X = qo6.M0(2131752842, null);
                    alertDialog$Builder.j(qo6.M0(2131752852, null), new n(hy0Var, strArr, (byte) 25));
                    alertDialog$Builder.g(qo6.M0(2131752847, null), new lo0((byte) 9));
                    hy0Var.W(3, dfVar, new xw0(strArr, i2, cy0Var, ey0Var, (byte) 1));
                    return;
                }
            case 4:
                TLObject tLObject2 = (TLObject) obj5;
                df dfVar2 = (df) obj4;
                Context context = (Context) obj;
                krd krdVar = (krd) obj2;
                ko5 ko5Var = (ko5) obj3;
                boolean z3 = tLObject2 instanceof TLRPC.Updates;
                int i3 = this.b;
                if (z3) {
                    TLRPC.Updates updates = (TLRPC.Updates) tLObject2;
                    kq7.w1(i3).q4(updates.users, false);
                    kq7.w1(i3).j4(updates.chats, false);
                    ArrayList A0 = kq7.A0(updates, fcc.class);
                    int size = A0.size();
                    int i4 = 0;
                    TLRPC.GroupCall groupCall = null;
                    while (i4 < size) {
                        Object obj6 = A0.get(i4);
                        i4++;
                        groupCall = ((fcc) obj6).call;
                    }
                    dfVar2.dismiss();
                    if (groupCall != null) {
                        TLRPC.TL_inputGroupCall tL_inputGroupCall = new TLRPC.TL_inputGroupCall();
                        tL_inputGroupCall.id = groupCall.id;
                        tL_inputGroupCall.access_hash = groupCall.access_hash;
                        gc1.u0(context, i3, tL_inputGroupCall, groupCall.invite_link, krdVar, true, true);
                        an.h3(ko5Var);
                        return;
                    }
                    return;
                } else if (tLObject2 instanceof TL_phone.groupCall) {
                    TL_phone.groupCall groupcall = (TL_phone.groupCall) tLObject2;
                    kq7.w1(i3).q4(groupcall.users, false);
                    kq7.w1(i3).j4(groupcall.chats, false);
                    ?? tLMethod = new TLMethod();
                    TLRPC.TL_inputGroupCall tL_inputGroupCall2 = new TLRPC.TL_inputGroupCall();
                    tLMethod.call = tL_inputGroupCall2;
                    TLRPC.GroupCall groupCall2 = groupcall.call;
                    tL_inputGroupCall2.id = groupCall2.id;
                    tL_inputGroupCall2.access_hash = groupCall2.access_hash;
                    ConnectionsManager.getInstance(i3).sendRequest(tLMethod, new ov(dfVar2, context, i3, (zfd) tLMethod, krdVar, ko5Var));
                    return;
                } else {
                    dfVar2.dismiss();
                    an.h3(ko5Var);
                    return;
                }
            case 5:
                wg2 wg2Var = (wg2) obj5;
                TLObject tLObject3 = (TLObject) obj4;
                hv0 hv0Var = (hv0) obj;
                ArrayList arrayList = (ArrayList) obj3;
                HashSet hashSet = (HashSet) obj2;
                HashSet hashSet2 = wg2Var.n;
                ArrayList arrayList2 = wg2Var.e;
                if (wg2Var.G.remove(Integer.valueOf(i))) {
                    if (tLObject3 != null) {
                        TL_phone.groupParticipants groupparticipants = (TL_phone.groupParticipants) tLObject3;
                        kq7.w1(wg2Var.C.a).q4(groupparticipants.users, false);
                        kq7.w1(wg2Var.C.a).j4(groupparticipants.chats, false);
                        int size2 = groupparticipants.participants.size();
                        int i5 = 0;
                        while (i5 < size2) {
                            TLRPC.GroupCallParticipant groupCallParticipant = groupparticipants.participants.get(i5);
                            long F1 = vh7.F1(groupCallParticipant.peer);
                            char c2 = c;
                            TLRPC.GroupCallParticipant groupCallParticipant2 = (TLRPC.GroupCallParticipant) wg2Var.d.f(F1);
                            if (groupCallParticipant2 != null) {
                                arrayList2.remove(groupCallParticipant2);
                                wg2Var.o(groupCallParticipant2, false);
                            }
                            wg2Var.d.k(F1, groupCallParticipant);
                            arrayList2.add(groupCallParticipant);
                            wg2Var.o(groupCallParticipant, true);
                            if (hashSet2.contains(Long.valueOf(F1))) {
                                Long valueOf = Long.valueOf(F1);
                                hashSet2.remove(valueOf);
                                wg2Var.j.remove(valueOf);
                            }
                            i5++;
                            c = c2;
                        }
                        char c3 = c;
                        if (wg2Var.b.participants_count < wg2Var.d.m()) {
                            wg2Var.b.participants_count = wg2Var.d.m();
                        }
                        wg2Var.B();
                        e38 f = e38.f(wg2Var.C.a);
                        Long valueOf2 = Long.valueOf(wg2Var.c);
                        Long valueOf3 = Long.valueOf(wg2Var.b.id);
                        Object[] objArr = new Object[3];
                        objArr[0] = valueOf2;
                        objArr[1] = valueOf3;
                        objArr[c3] = Boolean.FALSE;
                        f.k(168, objArr);
                        if (hv0Var != null) {
                            ((VoIPService) hv0Var.c).lambda$createGroupInstance$73(hv0Var.b, (int[]) hv0Var.d, arrayList);
                        } else {
                            wg2Var.x();
                        }
                    }
                    hashSet.removeAll(arrayList);
                    return;
                }
                return;
            case 6:
                wg wgVar = (wg) obj3;
                int k = ni4.k(((li4) obj5).a, i, (TLMethod) obj, new l34(wgVar, (ArrayList) obj2, (byte) 1), 0);
                ((int[]) obj4)[0] = k;
                if (k == 0) {
                    ni4.e.postRunnable(new ki4(wgVar, (byte) 2), 0L);
                    return;
                }
                return;
            case 7:
                uc7 uc7Var = (uc7) obj5;
                vra vraVar = (vra) obj;
                String str = vraVar.b;
                ab7 ab7Var = (ab7) obj3;
                boolean z4 = false;
                int i6 = this.b;
                iw5 iw5Var = (iw5) obj2;
                ta7 ta7Var = uc7Var.b;
                z97 L = ta7Var.L((IBinder) obj4);
                if (L != null && ta7Var.a0(L)) {
                    try {
                        mr2 c4 = mr2.c(vraVar);
                        Object obj7 = c4.g;
                        int i7 = c4.b;
                        if (!c4.a()) {
                            rmf.g("MediaSessionStub", "Can't execute predefined custom command: ".concat(str));
                            uc7.W(ab7Var, L, i6, new usa(-6));
                            return;
                        }
                        vra vraVar2 = c4.a;
                        if (vraVar2 != null) {
                            if (vraVar2.a == 40010) {
                                z4 = true;
                            }
                            i4h.q(z4);
                            uc7Var.d(iw5Var, i6, null, 40010, new jc7(new mc7(c4), (byte) 1));
                            return;
                        }
                        ab7Var.t();
                        kx8 kx8Var = ab7Var.t;
                        if (i7 == 1) {
                            if (obj7 == null) {
                                if (!kx8Var.s()) {
                                    z4 = true;
                                }
                            } else {
                                z4 = ((Boolean) obj7).booleanValue();
                            }
                        }
                        if (z4) {
                            uc7Var.Q(L, i6);
                        } else if (i7 == 31) {
                            obj7.getClass();
                            uc7Var.S(L, i6, 31, new jc7(new tt6(new cs6((l67) obj7, (byte) 13), new gc7((byte) 15), (byte) 8), (byte) 1));
                        } else {
                            uc7Var.S(L, i6, i7, uc7.X(new mc7(c4)));
                        }
                        ta7Var.E(L);
                        return;
                    } catch (RuntimeException e2) {
                        rmf.h("MediaSessionStub", "Failed to convert predefined custom command: ".concat(str), e2);
                        uc7.W(ab7Var, L, i6, new usa(-3));
                        return;
                    }
                }
                return;
            case 8:
                TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest = (TLRPC.TL_urlAuthResultRequest) obj5;
                String[] strArr2 = (String[]) obj4;
                Context context2 = (Context) obj;
                m68 m68Var = (m68) obj3;
                e eVar = (e) obj2;
                if (!tL_urlAuthResultRequest.match_codes.isEmpty() && TextUtils.isEmpty(strArr2[0])) {
                    o68.c(context2, this.b, tL_urlAuthResultRequest.match_codes, tL_urlAuthResultRequest.domain, new ee5(strArr2, m68Var, (byte) 17), true, new wd((byte) 10), eVar.getResourceProvider());
                    return;
                }
                m68Var.run();
                return;
            case 9:
                TLObject tLObject4 = (TLObject) obj5;
                TLRPC.PhotoSize photoSize = (TLRPC.PhotoSize) obj4;
                TLRPC.PhotoSize photoSize2 = (TLRPC.PhotoSize) obj;
                rv1 rv1Var = (rv1) obj3;
                yw5 yw5Var = (yw5) obj2;
                if (tLObject4 instanceof lpc) {
                    lpc lpcVar = (lpc) tLObject4;
                    kq7.w1(i).q4(lpcVar.users, false);
                    TLRPC.User b2 = kq7.w1(i).b2(Long.valueOf(mfe.h(i).n));
                    TLRPC.Photo photo = lpcVar.photo;
                    if ((photo instanceof TLRPC.TL_photo) && b2 != null) {
                        TLRPC.PhotoSize y = hk4.y(photo.sizes, 100, false, null, false);
                        TLRPC.PhotoSize y2 = hk4.y(lpcVar.photo.sizes, 1000, false, null, false);
                        if (y != null && photoSize != null && photoSize.location != null) {
                            hk4.I(i);
                            File M = hk4.M(y, null, true, true);
                            hk4.I(i);
                            hk4.M(photoSize.location, null, true, true).renameTo(M);
                            StringBuilder sb = new StringBuilder();
                            sb.append(photoSize.location.volume_id);
                            sb.append("_");
                            String j = ayb.j(sb, photoSize.location.local_id, "@50_50");
                            StringBuilder sb2 = new StringBuilder();
                            sb2.append(y.location.volume_id);
                            sb2.append("_");
                            nz5.z().P(j, ayb.j(sb2, y.location.local_id, "@50_50"), oz5.l(i, 1, b2));
                        }
                        if (y2 != null && photoSize2 != null && photoSize2.location != null) {
                            hk4.I(i);
                            File M2 = hk4.M(y2, null, true, true);
                            hk4.I(i);
                            hk4.M(photoSize2.location, null, true, true).renameTo(M2);
                        }
                        lq8.a(lpcVar.photo, b2, false);
                        mfe.h(i).v(b2);
                        mfe.h(i).u(true);
                        rv1Var.run();
                        x51.b0(yw5Var.getLastFragment()).V(Collections.singletonList(b2), an.X2(qo6.M0(2131754172, null)), an.S2(qo6.M0(2131754173, null), -1, 0, new xr7(i, yw5Var, (byte) 8), null), null).j();
                        return;
                    }
                    return;
                }
                return;
            case 10:
                sz8 sz8Var = (sz8) obj5;
                TLObject tLObject5 = (TLObject) obj;
                ArrayList arrayList3 = (ArrayList) obj3;
                TLRPC.PollAnswerVoters pollAnswerVoters = (TLRPC.PollAnswerVoters) obj2;
                nz8 nz8Var = sz8Var.l1;
                ArrayList arrayList4 = sz8Var.v1;
                lz8 lz8Var = sz8Var.k1;
                ArrayList arrayList5 = sz8Var.y1;
                arrayList5.remove(((Integer[]) obj4)[i]);
                if (tLObject5 != null) {
                    TLRPC.TL_messages_votesList tL_messages_votesList = (TLRPC.TL_messages_votesList) tLObject5;
                    kq7.w1(sz8Var.a).q4(tL_messages_votesList.users, false);
                    if (!tL_messages_votesList.votes.isEmpty()) {
                        arrayList3.add(new rz8(tL_messages_votesList, pollAnswerVoters.option));
                    }
                    if (arrayList5.isEmpty()) {
                        int size3 = arrayList3.size();
                        boolean z5 = false;
                        for (int i8 = 0; i8 < size3; i8++) {
                            rz8 rz8Var = (rz8) arrayList3.get(i8);
                            int size4 = arrayList4.size();
                            int i9 = 0;
                            while (true) {
                                if (i9 < size4) {
                                    rz8 rz8Var2 = (rz8) arrayList4.get(i9);
                                    if (Arrays.equals(rz8Var.d, rz8Var2.d)) {
                                        rz8Var2.c = rz8Var.c;
                                        z5 = (rz8Var2.a == rz8Var.a && rz8Var2.b.size() == rz8Var.b.size()) ? true : true;
                                        rz8Var2.a = rz8Var.a;
                                        rz8Var2.b = rz8Var.b;
                                    } else {
                                        i9++;
                                    }
                                }
                            }
                        }
                        sz8Var.E1 = false;
                        if (lz8Var != null) {
                            if (sz8Var.C0 == 0 && sz8Var.J == null && !z5) {
                                int childCount = lz8Var.getChildCount();
                                ArrayList arrayList6 = new ArrayList();
                                for (int i10 = 0; i10 < childCount; i10++) {
                                    View childAt = lz8Var.getChildAt(i10);
                                    if (childAt instanceof PollVotesAlert$UserCell) {
                                        View I = lz8Var.I(childAt);
                                        if (I == null) {
                                            W = null;
                                        } else {
                                            W = lz8Var.W(I);
                                        }
                                        if (W != null) {
                                            PollVotesAlert$UserCell pollVotesAlert$UserCell = (PollVotesAlert$UserCell) childAt;
                                            pollVotesAlert$UserCell.H = arrayList6;
                                            pollVotesAlert$UserCell.setEnabled(true);
                                            nz8Var.y(W);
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
                                sz8Var.E1 = false;
                                return;
                            }
                            if (z5) {
                                sz8Var.B0();
                            }
                            nz8Var.X(false);
                            return;
                        }
                        return;
                    }
                    return;
                }
                sz8Var.dismiss();
                return;
            case 11:
                e eVar2 = (e) obj4;
                List<Purchase> list = (List) obj;
                lrf lrfVar = (lrf) obj3;
                t29 t29Var = (t29) obj2;
                if (((yk0) obj5).a == 0) {
                    qi0 qi0Var = new qi0(eVar2, (byte) 6);
                    int i11 = this.b;
                    if (list != null && !list.isEmpty() && !mfe.h(i11).p()) {
                        for (Purchase purchase : list) {
                            if (purchase.c().contains("telegram_premium")) {
                                ?? tLMethod2 = new TLMethod();
                                ?? tLObject6 = new TLObject();
                                tLMethod2.receipt = tLObject6;
                                tLObject6.data = purchase.a;
                                TLRPC.TL_inputStorePaymentPremiumSubscription tL_inputStorePaymentPremiumSubscription = new TLRPC.TL_inputStorePaymentPremiumSubscription();
                                tL_inputStorePaymentPremiumSubscription.restore = true;
                                if (lrfVar != null) {
                                    tL_inputStorePaymentPremiumSubscription.upgrade = true;
                                }
                                tLMethod2.purpose = tL_inputStorePaymentPremiumSubscription;
                                ConnectionsManager.getInstance(i11).sendRequest(tLMethod2, new fj(i11, qi0Var, eVar2, (rcd) tLMethod2), 66);
                                return;
                            }
                        }
                    }
                    vk0.h().c("telegram_premium", new ey(qi0Var, (byte) 12));
                    ?? tLMethod3 = new TLMethod();
                    TLRPC.TL_inputStorePaymentPremiumSubscription tL_inputStorePaymentPremiumSubscription2 = new TLRPC.TL_inputStorePaymentPremiumSubscription();
                    if (lrfVar != null) {
                        tL_inputStorePaymentPremiumSubscription2.upgrade = true;
                    }
                    tLMethod3.purpose = tL_inputStorePaymentPremiumSubscription2;
                    ConnectionsManager.getInstance(i11).sendRequest(tLMethod3, new ov(eVar2, tL_inputStorePaymentPremiumSubscription2, t29Var, lrfVar, i11, (tcd) tLMethod3));
                    return;
                }
                return;
            case 12:
                TLObject tLObject7 = (TLObject) obj4;
                d01[] d01VarArr = (d01[]) obj;
                krd krdVar2 = (krd) obj2;
                o3d o3dVar = (o3d) obj3;
                ((z71) obj5).setLoading(false);
                if (tLObject7 instanceof TLRPC.ChatInvite) {
                    TLRPC.ChatInvite chatInvite = (TLRPC.ChatInvite) tLObject7;
                    i9c i9cVar = chatInvite.subscription_pricing;
                    if (i9cVar == null) {
                        new x51(d01VarArr[0].H, krdVar2).t(qo6.M0(2131743328, null), null).k(false);
                        return;
                    }
                    final long j2 = i9cVar.amount;
                    sgb.v(i, false).i0(o3dVar.hash, chatInvite, new jhe() {
                        @Override
                        public final void a(Object obj8, Object obj9) {
                            Long l = (Long) obj9;
                            if ("paid".equals((String) obj8) && l.longValue() != 0) {
                                an.h3(new b12(l, i, j2, (byte) 7));
                            }
                        }
                    });
                    return;
                }
                new x51(d01VarArr[0].H, krdVar2).t(qo6.M0(2131748552, null), null).k(false);
                return;
            case 13:
                ((mrb) obj5).c((TLObject) obj4, this.e, (ArrayList) obj3, (boolean[]) obj2, this.b);
                return;
            default:
                me5 me5Var = (me5) obj5;
                wz4 wz4Var = (wz4) obj4;
                String str2 = (String) obj;
                Runnable[] runnableArr = (Runnable[]) obj3;
                wm0 wm0Var = (wm0) obj2;
                if (!me5Var.i || wz4Var.L) {
                    if (tge.f(i, str2) == null) {
                        z = false;
                    }
                    if (!z && !wz4Var.L && !me5Var.g && me5Var.m == null) {
                        me5Var.f();
                        return;
                    }
                    me5Var.d.remove(runnableArr[0]);
                    if (z && !wz4Var.L) {
                        wm0Var.run();
                        return;
                    }
                    return;
                }
                return;
        }
    }

    public og(mrb mrbVar, TLObject tLObject, Object obj, ArrayList arrayList, boolean[] zArr, int i) {
        this.a = (byte) 13;
        this.c = mrbVar;
        this.d = tLObject;
        this.e = obj;
        this.f = arrayList;
        this.h = zArr;
        this.b = i;
    }

    public og(Object obj, int i, TLObject tLObject, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = tLObject;
        this.e = obj2;
        this.f = obj3;
        this.h = obj4;
    }

    public og(Object obj, Object obj2, int i, Object obj3, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
        this.e = obj3;
        this.f = obj4;
        this.h = obj5;
    }

    public og(Object obj, Object obj2, Object obj3, int i, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = i;
        this.f = obj4;
        this.h = obj5;
    }

    public og(Object obj, Object obj2, Object obj3, Object obj4, int i, Object obj5, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
        this.b = i;
        this.h = obj5;
    }

    public og(TLObject tLObject, int i, df dfVar, Context context, krd krdVar, ko5 ko5Var) {
        this.a = (byte) 4;
        this.c = tLObject;
        this.b = i;
        this.d = dfVar;
        this.e = context;
        this.h = krdVar;
        this.f = ko5Var;
    }
}
