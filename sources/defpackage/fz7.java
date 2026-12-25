package defpackage;

import android.app.Activity;
import android.content.Intent;
import android.graphics.RectF;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import org.telegram.messenger.ImportingService;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_fragment;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.tlgen.TLMethod_account_getPassword;
import org.telegram.tlgen.TLMethod_account_setGlobalPrivacySettings;
import org.telegram.tlgen.TLMethod_account_verifyEmail;
import org.telegram.tlgen.TLMethod_auth_resendCode;
import org.telegram.tlgen.TLMethod_contacts_importContacts;
import org.telegram.tlgen.TLMethod_messages_sendQuickReplyMessages;
import org.telegram.tlgen.TLMethod_payments_canPurchaseStore;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ClippingImageView;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.PrivacyControlActivity;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.TwoStepVerificationActivity;
import org.telegram.ui.p;
import org.telegram.ui.v;
public final class fz7 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;

    public fz7(byte b, Object obj, Object obj2, Object obj3, Object obj4, TLRPC.TL_error tL_error) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.e = tL_error;
        this.d = obj3;
        this.f = obj4;
    }

    private final void a() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fz7.a():void");
    }

    @Override
    public final void run() {
        int i;
        int i2;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        ab3 ab3Var;
        long j;
        TLRPC.MessageMedia messageMedia;
        TLRPC.Document document;
        mvb mvbVar;
        int i3;
        ct8 ct8Var;
        String str;
        z6c z6cVar;
        String n;
        TL_stars.starGiftAttributeModel stargiftattributemodel;
        double F0;
        Double d;
        float f;
        long j2 = 0;
        TLRPC.TL_documentAttributeVideo tL_documentAttributeVideo = null;
        p pVar = null;
        p pVar2 = null;
        switch (this.a) {
            case 0:
                hz7 hz7Var = (hz7) this.b;
                TLRPC.TL_contacts_importedContacts tL_contacts_importedContacts = (TLRPC.TL_contacts_importedContacts) this.c;
                TLRPC.TL_inputPhoneContact tL_inputPhoneContact = (TLRPC.TL_inputPhoneContact) this.d;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.e;
                TLMethod_contacts_importContacts tLMethod_contacts_importContacts = (TLMethod_contacts_importContacts) this.f;
                e eVar = hz7Var.E1;
                hz7Var.z1 = false;
                if (tL_contacts_importedContacts != null) {
                    if (!tL_contacts_importedContacts.users.isEmpty()) {
                        cq7.w1(hz7Var.a).p4(tL_contacts_importedContacts.users, false);
                        cq7.w1(hz7Var.a).O3(tL_contacts_importedContacts.users.get(0), null, eVar, 1);
                        hz7Var.dismiss();
                        return;
                    } else if (eVar.getParentActivity() != null) {
                        cn.X3(hz7Var.P1, true, 0.5f, true, true);
                        cn.X3(hz7Var.Q1, false, 0.5f, true, true);
                        el.u(eVar, tL_inputPhoneContact.first_name, tL_inputPhoneContact.last_name, tL_inputPhoneContact.phone);
                        return;
                    } else {
                        return;
                    }
                }
                cn.X3(hz7Var.P1, true, 0.5f, true, true);
                cn.X3(hz7Var.Q1, false, 0.5f, true, true);
                el.c0(hz7Var.a, tL_error, eVar, tLMethod_contacts_importContacts, new Object[0]);
                return;
            case 1:
                ((t48) this.b).C((ArrayList) this.c, (jv6) this.d, (ArrayList) this.e, (Collection) this.f);
                return;
            case 2:
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.e;
                p18 p18Var = (p18) this.c;
                at4 at4Var = (at4) this.d;
                TLMethod_account_verifyEmail tLMethod_account_verifyEmail = (TLMethod_account_verifyEmail) this.f;
                wg8 wg8Var = ((hg8) this.b).a;
                if (tL_error2 != null) {
                    i = ((e) wg8Var).currentAccount;
                    el.c0(i, tL_error2, wg8Var, tLMethod_account_verifyEmail, new Object[0]);
                    at4Var.h0(null, null);
                    return;
                }
                wg8Var.F1.c(wg8Var.I, (String) wg8Var.w1.get("email"), null, null, null, null, null, null, null, null, p18Var, at4Var);
                return;
            case 3:
                sg8 sg8Var = (sg8) this.b;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.e;
                Bundle bundle = (Bundle) this.c;
                TLObject tLObject = (TLObject) this.d;
                TLMethod_auth_resendCode tLMethod_auth_resendCode = (TLMethod_auth_resendCode) this.f;
                sg8Var.N = false;
                wg8 wg8Var2 = sg8Var.U;
                if (tL_error3 != null) {
                    i2 = ((e) wg8Var2).currentAccount;
                    ef efVar = (ef) el.c0(i2, tL_error3, wg8Var2, tLMethod_auth_resendCode, new Object[0]);
                    if (efVar != null && tL_error3.text.contains("PHONE_CODE_EXPIRED")) {
                        efVar.q0 = new og8(sg8Var, (byte) 1);
                    }
                } else {
                    wg8Var2.m1(bundle, (TLRPC.TL_auth_sentCode) tLObject, true);
                }
                wg8Var2.I1();
                return;
            case 4:
                ((p) this.b).v0((TLRPC.TL_error) this.e, (TLObject) this.c, (String) this.d, (TLMethod_account_getPassword) this.f);
                return;
            case 5:
                jm8 jm8Var = (jm8) this.b;
                epb epbVar = (epb) this.c;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) this.e;
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) this.d;
                wsb wsbVar = (wsb) this.f;
                ql8 ql8Var = jm8Var.G0;
                ab3 ab3Var2 = jm8Var.f0;
                if (epbVar != null) {
                    epbVar.run();
                }
                if (tL_error4 != null && !"STORY_NOT_MODIFIED".equals(tL_error4.text)) {
                    yw2.v(null, 2131743328, new b61(ql8Var, ab3Var2), 2131624012, 36);
                    z4 = false;
                } else {
                    storyItem.parsedPrivacy = wsbVar;
                    ArrayList arrayList = wsbVar.b;
                    int i4 = wsbVar.a;
                    ArrayList arrayList2 = wsbVar.c;
                    ArrayList<TLRPC.PrivacyRule> arrayList3 = new ArrayList<>();
                    int i5 = 0;
                    while (i5 < arrayList.size()) {
                        TLRPC.InputPrivacyRule inputPrivacyRule = (TLRPC.InputPrivacyRule) arrayList.get(i5);
                        if (inputPrivacyRule instanceof TLRPC.TL_inputPrivacyValueAllowAll) {
                            arrayList3.add(new TLRPC.TL_privacyValueAllowAll());
                        } else if (inputPrivacyRule instanceof TLRPC.TL_inputPrivacyValueAllowCloseFriends) {
                            arrayList3.add(new TLRPC.TL_privacyValueAllowCloseFriends());
                        } else if (inputPrivacyRule instanceof TLRPC.TL_inputPrivacyValueAllowContacts) {
                            arrayList3.add(new TLRPC.TL_privacyValueAllowContacts());
                        } else {
                            if (inputPrivacyRule instanceof TLRPC.TL_inputPrivacyValueDisallowUsers) {
                                TLRPC.TL_inputPrivacyValueDisallowUsers tL_inputPrivacyValueDisallowUsers = (TLRPC.TL_inputPrivacyValueDisallowUsers) inputPrivacyRule;
                                TLRPC.TL_privacyValueDisallowUsers tL_privacyValueDisallowUsers = new TLRPC.TL_privacyValueDisallowUsers();
                                int i6 = 0;
                                while (i6 < tL_inputPrivacyValueDisallowUsers.users.size()) {
                                    i6 = u9e.f(i6, 1, tL_inputPrivacyValueDisallowUsers.users.get(i6).user_id, tL_privacyValueDisallowUsers.users);
                                    tL_inputPrivacyValueDisallowUsers = tL_inputPrivacyValueDisallowUsers;
                                    ab3Var2 = ab3Var2;
                                }
                                ab3Var = ab3Var2;
                                arrayList3.add(tL_privacyValueDisallowUsers);
                            } else {
                                ab3Var = ab3Var2;
                                if (inputPrivacyRule instanceof TLRPC.TL_inputPrivacyValueAllowUsers) {
                                    TLRPC.TL_inputPrivacyValueAllowUsers tL_inputPrivacyValueAllowUsers = (TLRPC.TL_inputPrivacyValueAllowUsers) inputPrivacyRule;
                                    TLRPC.TL_privacyValueAllowUsers tL_privacyValueAllowUsers = new TLRPC.TL_privacyValueAllowUsers();
                                    for (int i7 = 0; i7 < tL_inputPrivacyValueAllowUsers.users.size(); i7 = u9e.f(i7, 1, tL_inputPrivacyValueAllowUsers.users.get(i7).user_id, tL_privacyValueAllowUsers.users)) {
                                    }
                                    arrayList3.add(tL_privacyValueAllowUsers);
                                }
                            }
                            i5++;
                            ab3Var2 = ab3Var;
                        }
                        ab3Var = ab3Var2;
                        i5++;
                        ab3Var2 = ab3Var;
                    }
                    ab3 ab3Var3 = ab3Var2;
                    storyItem.privacy = arrayList3;
                    if (i4 == 1) {
                        z = true;
                    } else {
                        z = false;
                    }
                    storyItem.close_friends = z;
                    if (i4 == 2) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    storyItem.contacts = z2;
                    if (i4 == 3) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    storyItem.selected_contacts = z3;
                    cq7.w1(jm8Var.g2).S1().s0(storyItem.dialogId, storyItem, true);
                    jm8Var.F3 = true;
                    if (i4 == 4) {
                        new b61(ql8Var, ab3Var3).Q(2131623990, 36, uo6.N0("StorySharedToEveryone")).j();
                    } else if (i4 == 1) {
                        new b61(ql8Var, ab3Var3).Q(2131623990, 36, uo6.N0("StorySharedToCloseFriends")).j();
                    } else if (i4 == 2) {
                        if (arrayList2.isEmpty()) {
                            new b61(ql8Var, ab3Var3).Q(2131623990, 36, uo6.N0("StorySharedToAllContacts")).j();
                        } else {
                            new b61(ql8Var, ab3Var3).Q(2131623990, 36, uo6.G(arrayList2.size(), "StorySharedToAllContactsExcluded", new Object[0])).j();
                        }
                    } else if (i4 == 3) {
                        HashSet hashSet = new HashSet();
                        hashSet.addAll(arrayList2);
                        for (ArrayList arrayList4 : wsbVar.d.values()) {
                            hashSet.addAll(arrayList4);
                        }
                        b61 b61Var = new b61(ql8Var, ab3Var3);
                        int size = hashSet.size();
                        z4 = false;
                        b61Var.Q(2131623990, 36, uo6.G(size, "StorySharedToContacts", new Object[0])).j();
                    }
                    z4 = false;
                }
                jm8Var.W0(z4);
                return;
            case 6:
                bn3 bn3Var = (bn3) this.b;
                to3 to3Var = (to3) this.c;
                Long l = (Long) this.d;
                uub uubVar = (uub) this.e;
                Runnable runnable = (Runnable) this.f;
                if (bn3Var == null) {
                    bn3Var = to3Var.e(l.longValue());
                }
                uubVar.Y(pub.c(bn3Var));
                runnable.run();
                return;
            case 7:
                em8 em8Var = (em8) this.b;
                TL_stories.StoryItem storyItem2 = (TL_stories.StoryItem) this.d;
                nvb nvbVar = (nvb) this.e;
                hm8 hm8Var = (hm8) this.f;
                uub D = uub.D((Activity) this.c, em8Var.x.g2);
                u50 u50Var = em8Var.x.q2;
                if (u50Var != null && (mvbVar = (mvb) u50Var.c) != null) {
                    j = mvbVar.currentPosition;
                } else {
                    j = 0;
                }
                crb n2 = crb.n(em8Var.x.s1.f(), em8Var.x.s1.a);
                jm8 jm8Var2 = em8Var.x;
                n2.e = jm8Var2.f1;
                TL_stories.StoryItem storyItem3 = jm8Var2.s1.a;
                if (storyItem3 != null && (messageMedia = storyItem3.media) != null && (document = messageMedia.document) != null) {
                    int i8 = 0;
                    while (true) {
                        if (i8 < document.attributes.size()) {
                            if (document.attributes.get(i8) instanceof TLRPC.TL_documentAttributeVideo) {
                                tL_documentAttributeVideo = (TLRPC.TL_documentAttributeVideo) document.attributes.get(i8);
                            } else {
                                i8++;
                            }
                        }
                    }
                    if (tL_documentAttributeVideo != null) {
                        j2 = (long) (tL_documentAttributeVideo.video_start_ts * 1000.0d);
                    }
                }
                n2.e0 = j2;
                crb g = n2.g();
                g.b0 = true;
                jm8 jm8Var3 = em8Var.x;
                TL_stories.StoryItem storyItem4 = jm8Var3.s1.a;
                g.c0 = storyItem4.media.document;
                g.d0 = new z08(em8Var, storyItem4, storyItem2, (byte) 3);
                if (jm8Var3.u0()) {
                    jm8 jm8Var4 = em8Var.x;
                    g.J0 = jm8Var4.f1;
                    g.L0 = cq7.t5(jm8Var4.s1.a.media);
                    nob nobVar = nvbVar.R0;
                    if (nobVar instanceof hob) {
                        g.K0 = ((hob) nobVar).E;
                    }
                }
                D.S(pub.d(nvbVar), g, j);
                D.U = new vl8(em8Var, (byte) 1);
                D.V = new wl8(em8Var, hm8Var, (byte) 0);
                return;
            case 8:
                ClippingImageView[] clippingImageViewArr = (ClippingImageView[]) this.c;
                List list = (List) this.d;
                Integer num = (Integer) this.e;
                ct8 ct8Var2 = (ct8) this.f;
                PhotoViewer photoViewer = ((v) this.b).r;
                photoViewer.r4 = null;
                ys8 ys8Var = photoViewer.i0;
                if (ys8Var != null && photoViewer.k0 != null) {
                    ys8Var.setLayerType(0, null);
                    photoViewer.p4 = (byte) 0;
                    photoViewer.I0();
                    photoViewer.q4 = 0L;
                    photoViewer.K1 = null;
                    photoViewer.I1.a = false;
                    photoViewer.L1 = null;
                    photoViewer.J1.a = false;
                    photoViewer.N1();
                    photoViewer.J1();
                    photoViewer.i0.invalidate();
                    for (ClippingImageView clippingImageView : clippingImageViewArr) {
                        clippingImageView.setVisibility(8);
                    }
                    dt8 dt8Var = photoViewer.s4;
                    if (dt8Var != null) {
                        dt8Var.a.u0(true, true);
                    }
                    dt8 dt8Var2 = photoViewer.t4;
                    if (dt8Var2 != null && !dt8Var2.s) {
                        dt8Var2.a.u0(false, true);
                    }
                    if (list != null && (i3 = photoViewer.g2) != 3 && i3 != 1 && ((ct8Var = photoViewer.d) == null || !ct8Var.P())) {
                        photoViewer.X0();
                    }
                    a1d a1dVar = photoViewer.J2;
                    if (a1dVar != null && a1dVar.c0() && photoViewer.v1 && !photoViewer.j7.isEmpty()) {
                        photoViewer.C1(photoViewer.J2.S());
                        photoViewer.r1(true);
                    }
                    if (photoViewer.v4) {
                        photoViewer.H0(num.intValue());
                    }
                    if (ct8Var2 != null) {
                        ct8Var2.e();
                        return;
                    }
                    return;
                }
                return;
            case 9:
                PrivacyControlActivity privacyControlActivity = (PrivacyControlActivity) this.b;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) this.e;
                boolean[] zArr = (boolean[]) this.c;
                TLRPC.GlobalPrivacySettings globalPrivacySettings = (TLRPC.GlobalPrivacySettings) this.d;
                TLMethod_account_setGlobalPrivacySettings tLMethod_account_setGlobalPrivacySettings = (TLMethod_account_setGlobalPrivacySettings) this.f;
                if (tL_error5 != null) {
                    privacyControlActivity.T0();
                    return;
                }
                zArr[1] = true;
                if (globalPrivacySettings != null) {
                    TLRPC.GlobalPrivacySettings globalPrivacySettings2 = tLMethod_account_setGlobalPrivacySettings.settings;
                    globalPrivacySettings.new_noncontact_peers_require_premium = globalPrivacySettings2.new_noncontact_peers_require_premium;
                    int i9 = globalPrivacySettings2.flags;
                    globalPrivacySettings.flags = i9;
                    globalPrivacySettings.disallowed_stargifts = globalPrivacySettings2.disallowed_stargifts;
                    long j3 = globalPrivacySettings2.noncontact_peers_paid_stars;
                    if (j3 > 0) {
                        globalPrivacySettings.flags = i9 | 32;
                        globalPrivacySettings.noncontact_peers_paid_stars = j3;
                    } else {
                        globalPrivacySettings.flags = i9 & (-33);
                        globalPrivacySettings.noncontact_peers_paid_stars = 0L;
                    }
                }
                if (zArr[0]) {
                    privacyControlActivity.J0();
                }
                privacyControlActivity.getNotificationCenter().k(50, new Object[0]);
                return;
            case 10:
                TLRPC.UserFull userFull = (TLRPC.UserFull) this.d;
                TL_account.TL_birthday tL_birthday = (TL_account.TL_birthday) this.f;
                TLRPC.TL_error tL_error6 = (TLRPC.TL_error) this.e;
                PrivacyControlActivity privacyControlActivity2 = ((r39) this.b).d;
                if (((TLObject) this.c) instanceof TLRPC.TL_boolTrue) {
                    u51 Q = b61.b0(privacyControlActivity2).Q(2131623990, 36, uo6.M0(2131746422, null));
                    Q.j = 5000;
                    Q.j();
                    return;
                }
                if (userFull != null) {
                    int i10 = userFull.flags2;
                    if (tL_birthday == null) {
                        userFull.flags2 = i10 & (-33);
                    } else {
                        userFull.flags2 = i10 | 32;
                    }
                    userFull.birthday = tL_birthday;
                    privacyControlActivity2.getMessagesStorage().p2(userFull, false);
                }
                if (tL_error6 != null && (str = tL_error6.text) != null && str.startsWith("FLOOD_WAIT_")) {
                    if (privacyControlActivity2.getParentActivity() != null) {
                        Activity parentActivity = privacyControlActivity2.getParentActivity();
                        z6cVar = ((e) privacyControlActivity2).resourceProvider;
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, z6cVar, parentActivity);
                        alertDialog$Builder.a.V = uo6.M0(2131746418, null);
                        alertDialog$Builder.a.X = uo6.M0(2131746419, null);
                        alertDialog$Builder.j(uo6.M0(2131747396, null), null);
                        privacyControlActivity2.showDialog(alertDialog$Builder.a);
                        return;
                    }
                    return;
                }
                yw2.v(null, 2131743328, b61.b0(privacyControlActivity2), 2131624012, 36);
                return;
            case 11:
                ProfileActivity profileActivity = (ProfileActivity) this.b;
                TLRPC.ChatParticipant chatParticipant = (TLRPC.ChatParticipant) this.d;
                TLRPC.User user = (TLRPC.User) this.e;
                f69 f69Var = (f69) this.f;
                RectF rectF = ProfileActivity.o7;
                if (!(((TLRPC.ChannelParticipant) this.c) instanceof TLRPC.TL_channelParticipantAdmin) && !(chatParticipant instanceof TLRPC.TL_chatParticipantAdmin)) {
                    f69Var.a(1);
                    return;
                }
                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, profileActivity.D0, profileActivity.getParentActivity());
                alertDialog$Builder2.a.V = uo6.M0(2131689472, null);
                alertDialog$Builder2.a.X = uo6.a0(null, null, 2131754343, h03.m(0, user.first_name, user.last_name));
                alertDialog$Builder2.j(uo6.M0(2131747396, null), new dc8(f69Var, (byte) 22));
                alertDialog$Builder2.g(uo6.M0(2131752532, null), null);
                profileActivity.showDialog(alertDialog$Builder2.a);
                return;
            case 12:
                ProfileActivity profileActivity2 = (ProfileActivity) this.b;
                TLObject tLObject2 = (TLObject) this.c;
                String str2 = (String) this.d;
                TLRPC.User user2 = (TLRPC.User) this.f;
                TLRPC.TL_error tL_error7 = (TLRPC.TL_error) this.e;
                RectF rectF2 = ProfileActivity.o7;
                if (tLObject2 instanceof TL_fragment.TL_collectibleInfo) {
                    f05.a(profileActivity2.getParentActivity(), 1, str2, user2, (TL_fragment.TL_collectibleInfo) tLObject2, profileActivity2.D0);
                    return;
                } else {
                    b61.e0(tL_error7);
                    return;
                }
            case 13:
                ProfileActivity profileActivity3 = (ProfileActivity) this.b;
                TLObject tLObject3 = (TLObject) this.c;
                TLRPC.TL_username tL_username = (TLRPC.TL_username) this.d;
                f79 f79Var = (f79) this.f;
                TLRPC.TL_error tL_error8 = (TLRPC.TL_error) this.e;
                RectF rectF3 = ProfileActivity.o7;
                if (tLObject3 instanceof TL_fragment.TL_collectibleInfo) {
                    TL_fragment.TL_collectibleInfo tL_collectibleInfo = (TL_fragment.TL_collectibleInfo) tLObject3;
                    if (profileActivity3.h1 != 0) {
                        profileActivity3.getMessagesController().b2(Long.valueOf(profileActivity3.h1));
                    } else {
                        profileActivity3.getMessagesController().O0(Long.valueOf(profileActivity3.i1));
                    }
                    String str3 = "@" + tL_username.username;
                    String format = uo6.D0().n0().format(new Date(tL_collectibleInfo.purchase_date * 1000));
                    String e = yk0.h().e(tL_collectibleInfo.crypto_amount, tL_collectibleInfo.crypto_currency);
                    String e2 = yk0.h().e(tL_collectibleInfo.amount, tL_collectibleInfo.currency);
                    b61 b61Var2 = new b61(f79Var.v1, profileActivity3.D0);
                    if (TextUtils.isEmpty(e2)) {
                        n = "";
                    } else {
                        n = jz6.n("(", e2, ")");
                    }
                    u51 w = b61Var2.w(2131231189, cn.c4(cn.W2(uo6.a0(null, null, 2131750438, str3, format, e, n)), new x39(profileActivity3, tL_collectibleInfo, (byte) 7)));
                    t59 t59Var = new t59(profileActivity3, tL_collectibleInfo, (byte) 0);
                    y41 y41Var = w.e;
                    if (y41Var != null) {
                        y41Var.setOnClickListener(t59Var);
                    }
                    w.k(false);
                    return;
                }
                b61.e0(tL_error8);
                return;
            case 14:
                RectF rectF4 = ProfileActivity.o7;
                ((ProfileActivity) this.b).Z2((TLObject) this.c, (TLRPC.UserFull) this.d, (TL_account.TL_birthday) this.f, (TLRPC.TL_error) this.e);
                return;
            case 15:
                r89 r89Var = (r89) this.b;
                ArrayList arrayList5 = (ArrayList) this.d;
                ArrayList arrayList6 = (ArrayList) this.e;
                ArrayList arrayList7 = (ArrayList) this.f;
                e eVar2 = r89Var.e;
                if (((String) this.c).equals(r89Var.H)) {
                    if (!r89Var.x && (eVar2 instanceof ProfileActivity)) {
                        try {
                            ((ProfileActivity) eVar2).S.b.getImageReceiver().v0(false);
                            ((ProfileActivity) eVar2).S.d.setText(uo6.M0(2131745032, null));
                        } catch (Exception e3) {
                            rk4.g(e3, true);
                        }
                    }
                    r89Var.x = true;
                    r89Var.r = arrayList5;
                    r89Var.s = arrayList6;
                    r89Var.n = arrayList7;
                    r89Var.f();
                    if (eVar2 instanceof ProfileActivity) {
                        try {
                            ((ProfileActivity) eVar2).S.b.getImageReceiver().v0(false);
                            return;
                        } catch (Exception e4) {
                            rk4.g(e4, true);
                            return;
                        }
                    }
                    return;
                }
                return;
            case 16:
                vh9 vh9Var = (vh9) this.b;
                uh9 uh9Var = (uh9) this.e;
                qh7 qh7Var = (qh7) this.f;
                int i11 = vh9Var.a;
                cq7.w1(i11).p4((ArrayList) this.c, true);
                cq7.w1(i11).i4((ArrayList) this.d, true);
                uh9Var.e = qh7Var;
                if (qh7Var != null) {
                    qh7Var.l(uh9Var.a, uh9Var.b);
                }
                vh9Var.l();
                v28.f(i11).k(124, new Object[0]);
                return;
            case 17:
                vh9 vh9Var2 = (vh9) this.b;
                TLObject tLObject4 = (TLObject) this.c;
                ArrayList<Integer> arrayList8 = (ArrayList) this.d;
                TLMethod_messages_sendQuickReplyMessages tLMethod_messages_sendQuickReplyMessages = (TLMethod_messages_sendQuickReplyMessages) this.f;
                TLRPC.TL_error tL_error9 = (TLRPC.TL_error) this.e;
                if (tLObject4 instanceof TLRPC.TL_messages_messages) {
                    ArrayList<TLRPC.Message> arrayList9 = ((TLRPC.TL_messages_messages) tLObject4).messages;
                    arrayList8.clear();
                    int size2 = arrayList9.size();
                    int i12 = 0;
                    while (i12 < size2) {
                        TLRPC.Message message = arrayList9.get(i12);
                        i12++;
                        arrayList8.add(Integer.valueOf(message.id));
                    }
                    tLMethod_messages_sendQuickReplyMessages.id = arrayList8;
                    for (int i13 = 0; i13 < arrayList8.size(); i13++) {
                        tLMethod_messages_sendQuickReplyMessages.random_id.add(Long.valueOf(Utilities.b.nextLong()));
                    }
                    ConnectionsManager.getInstance(vh9Var2.a).sendRequest(tLMethod_messages_sendQuickReplyMessages, null);
                    return;
                }
                rk4.d("received " + tLObject4 + " " + tL_error9 + " on getQuickReplyMessages when trying to send quick reply");
                return;
            case 18:
                vh9 vh9Var3 = (vh9) this.b;
                Runnable runnable2 = (Runnable) this.f;
                vh9Var3.e = false;
                int i14 = vh9Var3.a;
                cq7.w1(i14).p4((ArrayList) this.c, true);
                cq7.w1(i14).i4((ArrayList) this.d, true);
                ArrayList arrayList10 = vh9Var3.b;
                arrayList10.clear();
                arrayList10.addAll((ArrayList) this.e);
                if (runnable2 != null) {
                    runnable2.run();
                } else {
                    vh9Var3.i(null, false);
                }
                v28.f(i14).k(124, new Object[0]);
                return;
            case 19:
                TLObject tLObject5 = (TLObject) this.b;
                HashMap hashMap = (HashMap) this.c;
                boolean[] zArr2 = (boolean[]) this.d;
                g65 g65Var = (g65) this.e;
                ig9 ig9Var = (ig9) this.f;
                if (tLObject5 instanceof TL_stars.resaleStarGifts) {
                    ArrayList<TL_stars.StarGift> arrayList11 = ((TL_stars.resaleStarGifts) tLObject5).gifts;
                    int size3 = arrayList11.size();
                    int i15 = 0;
                    while (i15 < size3) {
                        TL_stars.StarGift starGift = arrayList11.get(i15);
                        i15++;
                        TL_stars.StarGift starGift2 = starGift;
                        if ((starGift2 instanceof TL_stars.TL_starGiftUnique) && (stargiftattributemodel = (TL_stars.starGiftAttributeModel) zfb.i(starGift2.attributes, TL_stars.starGiftAttributeModel.class)) != null && stargiftattributemodel.document != null) {
                            TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) starGift2;
                            jl resellAmount = tL_starGiftUnique.getResellAmount(kl.b);
                            if (!resellAmount.l()) {
                                F0 = resellAmount.c();
                            } else {
                                F0 = zt9.F0(tL_starGiftUnique.getResellAmount(kl.a).a());
                            }
                            if (F0 >= 0.0d && ((d = (Double) hashMap.get(Long.valueOf(stargiftattributemodel.document.id))) == null || F0 < d.doubleValue())) {
                                hashMap.put(Long.valueOf(stargiftattributemodel.document.id), Double.valueOf(F0));
                            }
                        }
                    }
                }
                zArr2[0] = true;
                if (g65Var.isShowing()) {
                    ig9Var.run();
                    return;
                }
                return;
            case 20:
                ((xia) this.b).n((View) this.c, Long.valueOf(((co) this.d).documentId), (TLRPC.Document) this.e, ((gia) this.f).s, null);
                return;
            case 21:
                mja mjaVar = (mja) this.b;
                TLRPC.TL_error tL_error10 = (TLRPC.TL_error) this.e;
                TLObject tLObject6 = (TLObject) this.c;
                TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) this.d;
                TLRPC.User user3 = (TLRPC.User) this.f;
                if (tL_error10 == null) {
                    TL_account.Password password = (TL_account.Password) tLObject6;
                    twoStepVerificationActivity.H = password;
                    TwoStepVerificationActivity.m0(password);
                    mjaVar.U0(user3, twoStepVerificationActivity.l0(), twoStepVerificationActivity);
                    return;
                }
                return;
            case 22:
                yj9 yj9Var = (yj9) this.e;
                ArrayList arrayList12 = new ArrayList();
                arrayList12.add((TLRPC.User) this.c);
                mla mlaVar = ((xka) this.b).b;
                h03.r(mlaVar.w).i(arrayList12, false);
                new b61(mlaVar, mlaVar.s).Q(2131624066, 36, uo6.a0(null, null, 2131751389, (String) this.d)).j();
                if (mlaVar.b((TL_stories.StoryView) this.f)) {
                    f = 1.0f;
                } else {
                    f = 0.5f;
                }
                yj9Var.a(true, f);
                return;
            case 23:
                nma nmaVar = (nma) this.b;
                TLRPC.TL_inputStorePaymentGiftPremium tL_inputStorePaymentGiftPremium = (TLRPC.TL_inputStorePaymentGiftPremium) this.d;
                TLRPC.TL_error tL_error11 = (TLRPC.TL_error) this.e;
                TLMethod_payments_canPurchaseStore tLMethod_payments_canPurchaseStore = (TLMethod_payments_canPurchaseStore) this.f;
                int i16 = nmaVar.S1;
                e eVar3 = nmaVar.q1;
                if (((TLObject) this.c) instanceof TLRPC.TL_boolTrue) {
                    yk0 h = yk0.h();
                    Activity parentActivity2 = eVar3.getParentActivity();
                    k5 a = k5.a(i16);
                    zl2 zl2Var = new zl2((byte) 8, false);
                    zl2Var.c0(nmaVar.Y1.h);
                    h.k(parentActivity2, a, tL_inputStorePaymentGiftPremium, Collections.singletonList(zl2Var.C()));
                    return;
                } else if (tL_error11 != null) {
                    el.c0(i16, tL_error11, eVar3, tLMethod_payments_canPurchaseStore, new Object[0]);
                    return;
                } else {
                    return;
                }
            case 24:
                epa epaVar = (epa) this.b;
                zoa zoaVar = (zoa) this.c;
                HashMap hashMap2 = (HashMap) this.d;
                String str4 = (String) this.e;
                vmb vmbVar = (vmb) this.f;
                if (((xoa) zoaVar.d.get(0)).f != null) {
                    zoaVar.b();
                } else {
                    epaVar.I.putAll(hashMap2);
                    epaVar.J.put(str4, zoaVar);
                    epa epaVar2 = zoaVar.o;
                    epaVar2.getNotificationCenter().k(114, zoaVar.e);
                    zoaVar.l = SystemClock.elapsedRealtime();
                    ArrayList arrayList13 = zoaVar.d;
                    int size4 = arrayList13.size();
                    for (int i17 = 0; i17 < size4; i17++) {
                        epaVar2.getFileLoader().k0(false, 67108864, ((xoa) arrayList13.get(i17)).a, true);
                    }
                    epaVar.getNotificationCenter().k(113, str4);
                    vmbVar.a(str4);
                }
                try {
                    a.b.startService(new Intent(a.b, ImportingService.class));
                    return;
                } catch (Throwable th) {
                    rk4.g(th, true);
                    return;
                }
            case 25:
                epa epaVar3 = (epa) this.b;
                qoa qoaVar = (qoa) this.c;
                TLRPC.Document document2 = (TLRPC.Document) this.e;
                qh7 qh7Var2 = (qh7) this.f;
                qoaVar.l = null;
                qoaVar.m.k.attachPath = ((File) this.d).toString();
                if (!document2.thumbs.isEmpty()) {
                    TLRPC.PhotoSize photoSize = document2.thumbs.get(0);
                    if (!(photoSize instanceof TLRPC.TL_photoStrippedSize)) {
                        qoaVar.g = photoSize;
                        qoaVar.h = document2;
                    }
                }
                ArrayList arrayList14 = new ArrayList();
                arrayList14.add(qh7Var2.k);
                epaVar3.getMessagesStorage().n1(arrayList14, false, true, false, 0, false, qh7Var2.r1 ? 1 : 0, 0L);
                qoaVar.p = true;
                epaVar3.L(qoaVar, -1);
                epaVar3.getNotificationCenter().k(51, qoaVar.m.k);
                return;
            case 26:
                epa epaVar4 = (epa) this.b;
                File file = (File) this.c;
                cn.g3(new naa(epaVar4, epaVar4.z(file.toString(), null, false), (qh7) this.d, file, (qoa) this.e, (String) this.f, (byte) 5));
                return;
            case 27:
                a();
                return;
            case 28:
                zfb zfbVar = (zfb) this.b;
                TLRPC.TL_error tL_error12 = (TLRPC.TL_error) this.e;
                cj2 cj2Var = (cj2) this.c;
                TLObject tLObject7 = (TLObject) this.d;
                TLRPC.TL_inputInvoiceStars tL_inputInvoiceStars = (TLRPC.TL_inputInvoiceStars) this.f;
                if (tL_error12 != null) {
                    cj2Var.a(Boolean.FALSE, tL_error12.text);
                    return;
                }
                if (tLObject7 instanceof TLRPC.PaymentForm) {
                    TLRPC.PaymentForm paymentForm = (TLRPC.PaymentForm) tLObject7;
                    paymentForm.invoice.recurring = true;
                    cq7.w1(zfbVar.a).p4(paymentForm.users, false);
                    pVar2 = new p(paymentForm, tL_inputInvoiceStars, null);
                } else if (tLObject7 instanceof TLRPC.PaymentReceipt) {
                    pVar2 = new p((TLRPC.PaymentReceipt) tLObject7);
                }
                if (pVar2 != null) {
                    pVar2.d1 = new cka(cj2Var, (byte) 15);
                    e R = LaunchActivity.R();
                    if (R != 0) {
                        if (cn.w1(R)) {
                            ?? obj = new Object();
                            obj.a = true;
                            R.showAsSheet(pVar2, obj);
                            return;
                        }
                        R.presentFragment(pVar2);
                        return;
                    }
                    return;
                }
                cj2Var.a(Boolean.FALSE, "UNKNOWN_RESPONSE");
                return;
            default:
                zfb zfbVar2 = (zfb) this.b;
                TLRPC.TL_error tL_error13 = (TLRPC.TL_error) this.e;
                e55 e55Var = (e55) this.c;
                TLObject tLObject8 = (TLObject) this.d;
                TLRPC.TL_inputInvoiceStars tL_inputInvoiceStars2 = (TLRPC.TL_inputInvoiceStars) this.f;
                if (tL_error13 != null) {
                    e55Var.a(Boolean.FALSE, tL_error13.text);
                    return;
                }
                if (tLObject8 instanceof TLRPC.PaymentForm) {
                    TLRPC.PaymentForm paymentForm2 = (TLRPC.PaymentForm) tLObject8;
                    paymentForm2.invoice.recurring = true;
                    cq7.w1(zfbVar2.a).p4(paymentForm2.users, false);
                    pVar = new p(paymentForm2, tL_inputInvoiceStars2, null);
                } else if (tLObject8 instanceof TLRPC.PaymentReceipt) {
                    pVar = new p((TLRPC.PaymentReceipt) tLObject8);
                }
                if (pVar != null) {
                    pVar.d1 = new cka(e55Var, (byte) 14);
                    e R2 = LaunchActivity.R();
                    if (R2 != 0) {
                        if (cn.w1(R2)) {
                            ?? obj2 = new Object();
                            obj2.a = true;
                            R2.showAsSheet(pVar, obj2);
                            return;
                        }
                        R2.presentFragment(pVar);
                        return;
                    }
                    return;
                }
                e55Var.a(Boolean.FALSE, "UNKNOWN_RESPONSE");
                return;
        }
    }

    public fz7(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
        this.f = obj5;
    }

    public fz7(Object obj, TLObject tLObject, Object obj2, Object obj3, TLRPC.TL_error tL_error, byte b) {
        this.a = b;
        this.b = obj;
        this.c = tLObject;
        this.d = obj2;
        this.f = obj3;
        this.e = tL_error;
    }

    public fz7(Object obj, TLRPC.TL_error tL_error, Object obj2, Object obj3, TLObject tLObject, byte b) {
        this.a = b;
        this.b = obj;
        this.e = tL_error;
        this.c = obj2;
        this.d = obj3;
        this.f = tLObject;
    }
}
