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
import org.telegram.tgnet.tl.TL_stories;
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
public final class ft7 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;

    public ft7(uw8 uw8Var, String str, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3) {
        this.a = (byte) 14;
        this.b = uw8Var;
        this.e = str;
        this.c = arrayList;
        this.d = arrayList2;
        this.f = arrayList3;
    }

    private final void a() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ft7.a():void");
    }

    @Override
    public final void run() {
        int i;
        int i2;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        int i3;
        long j;
        TLRPC.MessageMedia messageMedia;
        TLRPC.Document document;
        jhb jhbVar;
        int i4;
        nh8 nh8Var;
        String str;
        vsb vsbVar;
        String o;
        float f;
        long j2 = 0;
        TLRPC.TL_documentAttributeVideo tL_documentAttributeVideo = null;
        p pVar = null;
        p pVar2 = null;
        p pVar3 = null;
        switch (this.a) {
            case 0:
                ((lt7) this.b).C((ArrayList) this.c, (fl6) this.e, (ArrayList) this.d, (Collection) this.f);
                return;
            case 1:
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
                ja7 ja7Var = (ja7) this.d;
                zo4 zo4Var = (zo4) this.e;
                TL_account.verifyEmail verifyemail = (TL_account.verifyEmail) this.f;
                h58 h58Var = ((r48) this.b).a;
                if (tL_error != null) {
                    i = ((e) h58Var).currentAccount;
                    ij.c0(i, tL_error, h58Var, verifyemail, new Object[0]);
                    zo4Var.b0(null, null);
                    return;
                }
                h58Var.C1.c(h58Var.F, (String) h58Var.t1.get("email"), null, null, null, null, null, null, null, null, ja7Var, zo4Var);
                return;
            case 2:
                d58 d58Var = (d58) this.b;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.c;
                Bundle bundle = (Bundle) this.d;
                TLObject tLObject = (TLObject) this.e;
                TLRPC.TL_auth_resendCode tL_auth_resendCode = (TLRPC.TL_auth_resendCode) this.f;
                d58Var.K = false;
                h58 h58Var2 = d58Var.R;
                if (tL_error2 != null) {
                    i2 = ((e) h58Var2).currentAccount;
                    hd c0 = ij.c0(i2, tL_error2, h58Var2, tL_auth_resendCode, new Object[0]);
                    if (c0 != null && tL_error2.text.contains("PHONE_CODE_EXPIRED")) {
                        c0.n0 = new y48(d58Var, (byte) 1);
                    }
                } else {
                    h58Var2.d1(bundle, (TLRPC.TL_auth_sentCode) tLObject, true);
                }
                h58Var2.z1();
                return;
            case 3:
                ((p) this.b).m0((TLRPC.TL_error) this.c, (TLObject) this.d, (String) this.e, (TL_account.getPassword) this.f);
                return;
            case 4:
                ua8 ua8Var = (ua8) this.b;
                pdb pdbVar = (pdb) this.c;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.d;
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) this.e;
                teb tebVar = (teb) this.f;
                z98 z98Var = ua8Var.S0;
                d73 d73Var = ua8Var.r0;
                if (pdbVar != null) {
                    pdbVar.run();
                }
                if (tL_error3 != null && !"STORY_NOT_MODIFIED".equals(tL_error3.text)) {
                    et2.u(null, 2131743526, new p31(z98Var, d73Var), 2131624012, 36);
                    z4 = false;
                } else {
                    storyItem.parsedPrivacy = tebVar;
                    ArrayList arrayList = tebVar.b;
                    int i5 = tebVar.a;
                    ArrayList arrayList2 = tebVar.c;
                    ArrayList<TLRPC.PrivacyRule> arrayList3 = new ArrayList<>();
                    int i6 = 0;
                    while (i6 < arrayList.size()) {
                        TLRPC.InputPrivacyRule inputPrivacyRule = (TLRPC.InputPrivacyRule) arrayList.get(i6);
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
                                int i7 = 0;
                                while (i7 < tL_inputPrivacyValueDisallowUsers.users.size()) {
                                    i7 = qte.c(i7, 1, tL_inputPrivacyValueDisallowUsers.users.get(i7).user_id, tL_privacyValueDisallowUsers.users);
                                    tL_inputPrivacyValueDisallowUsers = tL_inputPrivacyValueDisallowUsers;
                                    i6 = i6;
                                }
                                i3 = i6;
                                arrayList3.add(tL_privacyValueDisallowUsers);
                            } else {
                                i3 = i6;
                                if (inputPrivacyRule instanceof TLRPC.TL_inputPrivacyValueAllowUsers) {
                                    TLRPC.TL_privacyValueAllowUsers tL_privacyValueAllowUsers = new TLRPC.TL_privacyValueAllowUsers();
                                    int i8 = 0;
                                    for (TLRPC.TL_inputPrivacyValueAllowUsers tL_inputPrivacyValueAllowUsers = (TLRPC.TL_inputPrivacyValueAllowUsers) inputPrivacyRule; i8 < tL_inputPrivacyValueAllowUsers.users.size(); tL_inputPrivacyValueAllowUsers = tL_inputPrivacyValueAllowUsers) {
                                        i8 = qte.c(i8, 1, tL_inputPrivacyValueAllowUsers.users.get(i8).user_id, tL_privacyValueAllowUsers.users);
                                    }
                                    arrayList3.add(tL_privacyValueAllowUsers);
                                }
                            }
                            i6 = i3 + 1;
                        }
                        i3 = i6;
                        i6 = i3 + 1;
                    }
                    storyItem.privacy = arrayList3;
                    if (i5 == 1) {
                        z = true;
                    } else {
                        z = false;
                    }
                    storyItem.close_friends = z;
                    if (i5 == 2) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    storyItem.contacts = z2;
                    if (i5 == 3) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    storyItem.selected_contacts = z3;
                    fg7.s1(ua8Var.s2).O1().s0(storyItem.dialogId, storyItem, true);
                    ua8Var.R3 = true;
                    if (i5 == 4) {
                        new p31(z98Var, d73Var).Q(2131623990, 36, ue6.N0("StorySharedToEveryone")).j();
                    } else if (i5 == 1) {
                        new p31(z98Var, d73Var).Q(2131623990, 36, ue6.N0("StorySharedToCloseFriends")).j();
                    } else if (i5 == 2) {
                        if (arrayList2.isEmpty()) {
                            new p31(z98Var, d73Var).Q(2131623990, 36, ue6.N0("StorySharedToAllContacts")).j();
                        } else {
                            new p31(z98Var, d73Var).Q(2131623990, 36, ue6.G(arrayList2.size(), "StorySharedToAllContactsExcluded", new Object[0])).j();
                        }
                    } else if (i5 == 3) {
                        HashSet hashSet = new HashSet();
                        hashSet.addAll(arrayList2);
                        for (ArrayList arrayList4 : tebVar.d.values()) {
                            hashSet.addAll(arrayList4);
                        }
                        z4 = false;
                        new p31(z98Var, d73Var).Q(2131623990, 36, ue6.G(hashSet.size(), "StorySharedToContacts", new Object[0])).j();
                    }
                    z4 = false;
                }
                ua8Var.c1(z4);
                return;
            case 5:
                th3 th3Var = (th3) this.b;
                nj3 nj3Var = (nj3) this.c;
                Long l = (Long) this.d;
                rgb rgbVar = (rgb) this.e;
                Runnable runnable = (Runnable) this.f;
                if (th3Var == null) {
                    th3Var = nj3Var.e(l.longValue());
                }
                rgbVar.Y(mgb.c(th3Var));
                runnable.run();
                return;
            case 6:
                oa8 oa8Var = (oa8) this.b;
                TL_stories.StoryItem storyItem2 = (TL_stories.StoryItem) this.d;
                khb khbVar = (khb) this.e;
                sa8 sa8Var = (sa8) this.f;
                rgb D = rgb.D((Activity) this.c, oa8Var.x.s2);
                m30 m30Var = oa8Var.x.C2;
                if (m30Var != null && (jhbVar = (jhb) m30Var.c) != null) {
                    j = jhbVar.currentPosition;
                } else {
                    j = 0;
                }
                zcb n = zcb.n(oa8Var.x.E1.f(), oa8Var.x.E1.a);
                ua8 ua8Var2 = oa8Var.x;
                n.e = ua8Var2.r1;
                TL_stories.StoryItem storyItem3 = ua8Var2.E1.a;
                if (storyItem3 != null && (messageMedia = storyItem3.media) != null && (document = messageMedia.document) != null) {
                    int i9 = 0;
                    while (true) {
                        if (i9 < document.attributes.size()) {
                            if (document.attributes.get(i9) instanceof TLRPC.TL_documentAttributeVideo) {
                                tL_documentAttributeVideo = (TLRPC.TL_documentAttributeVideo) document.attributes.get(i9);
                            } else {
                                i9++;
                            }
                        }
                    }
                    if (tL_documentAttributeVideo != null) {
                        j2 = (long) (tL_documentAttributeVideo.video_start_ts * 1000.0d);
                    }
                }
                n.e0 = j2;
                zcb g = n.g();
                g.b0 = true;
                ua8 ua8Var3 = oa8Var.x;
                TL_stories.StoryItem storyItem4 = ua8Var3.E1.a;
                g.c0 = storyItem4.media.document;
                g.d0 = new iq7(oa8Var, storyItem4, storyItem2, (byte) 3);
                if (ua8Var3.A0()) {
                    ua8 ua8Var4 = oa8Var.x;
                    g.J0 = ua8Var4.r1;
                    g.L0 = fg7.n5(ua8Var4.E1.a.media);
                    tab tabVar = khbVar.O0;
                    if (tabVar instanceof nab) {
                        g.K0 = ((nab) tabVar).E;
                    }
                }
                D.S(mgb.d(khbVar), g, j);
                D.R = new ea8(oa8Var, (byte) 1);
                D.S = new fa8(oa8Var, sa8Var, (byte) 0);
                return;
            case 7:
                ClippingImageView[] clippingImageViewArr = (ClippingImageView[]) this.c;
                List list = (List) this.d;
                Integer num = (Integer) this.e;
                nh8 nh8Var2 = (nh8) this.f;
                PhotoViewer photoViewer = ((v) this.b).r;
                photoViewer.o4 = null;
                jh8 jh8Var = photoViewer.f0;
                if (jh8Var != null && photoViewer.h0 != null) {
                    jh8Var.setLayerType(0, null);
                    photoViewer.m4 = (byte) 0;
                    photoViewer.H0();
                    photoViewer.n4 = 0L;
                    photoViewer.H1 = null;
                    photoViewer.F1.a = false;
                    photoViewer.I1 = null;
                    photoViewer.G1.a = false;
                    photoViewer.M1();
                    photoViewer.I1();
                    photoViewer.f0.invalidate();
                    for (ClippingImageView clippingImageView : clippingImageViewArr) {
                        clippingImageView.setVisibility(8);
                    }
                    oh8 oh8Var = photoViewer.p4;
                    if (oh8Var != null) {
                        oh8Var.a.v0(true, true);
                    }
                    oh8 oh8Var2 = photoViewer.q4;
                    if (oh8Var2 != null && !oh8Var2.s) {
                        oh8Var2.a.v0(false, true);
                    }
                    if (list != null && (i4 = photoViewer.d2) != 3 && i4 != 1 && ((nh8Var = photoViewer.d) == null || !nh8Var.P())) {
                        photoViewer.W0();
                    }
                    lkc lkcVar = photoViewer.G2;
                    if (lkcVar != null && lkcVar.c0() && photoViewer.s1 && !photoViewer.g7.isEmpty()) {
                        photoViewer.B1(photoViewer.G2.S());
                        photoViewer.q1(true);
                    }
                    if (photoViewer.s4) {
                        photoViewer.G0(num.intValue());
                    }
                    if (nh8Var2 != null) {
                        nh8Var2.e();
                        return;
                    }
                    return;
                }
                return;
            case 8:
                PrivacyControlActivity privacyControlActivity = (PrivacyControlActivity) this.b;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) this.c;
                boolean[] zArr = (boolean[]) this.d;
                TLRPC.GlobalPrivacySettings globalPrivacySettings = (TLRPC.GlobalPrivacySettings) this.e;
                TL_account.setGlobalPrivacySettings setglobalprivacysettings = (TL_account.setGlobalPrivacySettings) this.f;
                if (tL_error4 != null) {
                    privacyControlActivity.K0();
                    return;
                }
                zArr[1] = true;
                if (globalPrivacySettings != null) {
                    TLRPC.GlobalPrivacySettings globalPrivacySettings2 = setglobalprivacysettings.settings;
                    globalPrivacySettings.new_noncontact_peers_require_premium = globalPrivacySettings2.new_noncontact_peers_require_premium;
                    int i10 = globalPrivacySettings2.flags;
                    globalPrivacySettings.flags = i10;
                    globalPrivacySettings.disallowed_stargifts = globalPrivacySettings2.disallowed_stargifts;
                    long j3 = globalPrivacySettings2.noncontact_peers_paid_stars;
                    if (j3 > 0) {
                        globalPrivacySettings.flags = i10 | 32;
                        globalPrivacySettings.noncontact_peers_paid_stars = j3;
                    } else {
                        globalPrivacySettings.flags = i10 & (-33);
                        globalPrivacySettings.noncontact_peers_paid_stars = 0L;
                    }
                }
                if (zArr[0]) {
                    privacyControlActivity.A0();
                }
                privacyControlActivity.getNotificationCenter().k(48, new Object[0]);
                return;
            case 9:
                TLRPC.UserFull userFull = (TLRPC.UserFull) this.d;
                TL_account.TL_birthday tL_birthday = (TL_account.TL_birthday) this.e;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) this.f;
                PrivacyControlActivity privacyControlActivity2 = ((as8) this.b).d;
                if (((TLObject) this.c) instanceof TLRPC.TL_boolTrue) {
                    h31 Q = p31.b0(privacyControlActivity2).Q(2131623990, 36, ue6.M0(2131746577, null));
                    Q.j = 5000;
                    Q.j();
                    return;
                }
                if (userFull != null) {
                    int i11 = userFull.flags2;
                    if (tL_birthday == null) {
                        userFull.flags2 = i11 & (-33);
                    } else {
                        userFull.flags2 = i11 | 32;
                    }
                    userFull.birthday = tL_birthday;
                    privacyControlActivity2.getMessagesStorage().l2(userFull, false);
                }
                if (tL_error5 != null && (str = tL_error5.text) != null && str.startsWith("FLOOD_WAIT_")) {
                    if (privacyControlActivity2.getParentActivity() != null) {
                        Activity parentActivity = privacyControlActivity2.getParentActivity();
                        vsbVar = ((e) privacyControlActivity2).resourceProvider;
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, vsbVar, parentActivity);
                        alertDialog$Builder.a.S = ue6.M0(2131746573, null);
                        alertDialog$Builder.a.U = ue6.M0(2131746574, null);
                        alertDialog$Builder.j(ue6.M0(2131747550, null), null);
                        privacyControlActivity2.showDialog(alertDialog$Builder.a);
                        return;
                    }
                    return;
                }
                et2.u(null, 2131743526, p31.b0(privacyControlActivity2), 2131624012, 36);
                return;
            case 10:
                ProfileActivity profileActivity = (ProfileActivity) this.b;
                TLRPC.ChatParticipant chatParticipant = (TLRPC.ChatParticipant) this.d;
                TLRPC.User user = (TLRPC.User) this.e;
                rt8 rt8Var = (rt8) this.f;
                RectF rectF = ProfileActivity.Z6;
                if (!(((TLRPC.ChannelParticipant) this.c) instanceof TLRPC.TL_channelParticipantAdmin) && !(chatParticipant instanceof TLRPC.TL_chatParticipantAdmin)) {
                    rt8Var.a(1);
                    return;
                }
                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, profileActivity.A0, profileActivity.getParentActivity());
                alertDialog$Builder2.a.S = ue6.M0(2131689472, null);
                alertDialog$Builder2.a.U = ue6.a0(null, null, 2131754343, pw2.m(0, user.first_name, user.last_name));
                alertDialog$Builder2.j(ue6.M0(2131747550, null), new a38(rt8Var, (byte) 19));
                alertDialog$Builder2.g(ue6.M0(2131752562, null), null);
                profileActivity.showDialog(alertDialog$Builder2.a);
                return;
            case 11:
                ProfileActivity profileActivity2 = (ProfileActivity) this.b;
                TLObject tLObject2 = (TLObject) this.c;
                TLRPC.TL_username tL_username = (TLRPC.TL_username) this.d;
                jv8 jv8Var = (jv8) this.e;
                TLRPC.TL_error tL_error6 = (TLRPC.TL_error) this.f;
                RectF rectF2 = ProfileActivity.Z6;
                if (tLObject2 instanceof TL_fragment.TL_collectibleInfo) {
                    TL_fragment.TL_collectibleInfo tL_collectibleInfo = (TL_fragment.TL_collectibleInfo) tLObject2;
                    if (profileActivity2.e1 != 0) {
                        profileActivity2.getMessagesController().X1(Long.valueOf(profileActivity2.e1));
                    } else {
                        profileActivity2.getMessagesController().M0(Long.valueOf(profileActivity2.f1));
                    }
                    String str2 = "@" + tL_username.username;
                    String format = ue6.D0().n0().format(new Date(tL_collectibleInfo.purchase_date * 1000));
                    String e = ni0.h().e(tL_collectibleInfo.crypto_amount, tL_collectibleInfo.crypto_currency);
                    String e2 = ni0.h().e(tL_collectibleInfo.amount, tL_collectibleInfo.currency);
                    p31 p31Var = new p31(jv8Var.s1, profileActivity2.A0);
                    if (TextUtils.isEmpty(e2)) {
                        o = "";
                    } else {
                        o = rw6.o("(", e2, ")");
                    }
                    h31 w = p31Var.w(2131231187, gl.Y3(gl.T2(ue6.a0(null, null, 2131750472, str2, format, e, o)), new fs8(profileActivity2, tL_collectibleInfo, (byte) 8)));
                    wy5 wy5Var = new wy5(profileActivity2, tL_collectibleInfo, (byte) 27);
                    l21 l21Var = w.e;
                    if (l21Var != null) {
                        l21Var.setOnClickListener(wy5Var);
                    }
                    w.k(false);
                    return;
                }
                p31.e0(tL_error6);
                return;
            case 12:
                ProfileActivity profileActivity3 = (ProfileActivity) this.b;
                TLObject tLObject3 = (TLObject) this.c;
                String str3 = (String) this.d;
                TLRPC.User user2 = (TLRPC.User) this.e;
                TLRPC.TL_error tL_error7 = (TLRPC.TL_error) this.f;
                RectF rectF3 = ProfileActivity.Z6;
                if (tLObject3 instanceof TL_fragment.TL_collectibleInfo) {
                    zs4.a(profileActivity3.getParentActivity(), 1, str3, user2, (TL_fragment.TL_collectibleInfo) tLObject3, profileActivity3.A0);
                    return;
                } else {
                    p31.e0(tL_error7);
                    return;
                }
            case 13:
                RectF rectF4 = ProfileActivity.Z6;
                ((ProfileActivity) this.b).C2((TLObject) this.c, (TLRPC.UserFull) this.d, (TL_account.TL_birthday) this.e, (TLRPC.TL_error) this.f);
                return;
            case 14:
                uw8 uw8Var = (uw8) this.b;
                ArrayList arrayList5 = (ArrayList) this.c;
                ArrayList arrayList6 = (ArrayList) this.d;
                ArrayList arrayList7 = (ArrayList) this.f;
                e eVar = uw8Var.e;
                if (((String) this.e).equals(uw8Var.E)) {
                    if (!uw8Var.x && (eVar instanceof ProfileActivity)) {
                        try {
                            ((ProfileActivity) eVar).P.b.getImageReceiver().w0(false);
                            ((ProfileActivity) eVar).P.d.setText(ue6.M0(2131745196, null));
                        } catch (Exception e3) {
                            zd4.g(e3, true);
                        }
                    }
                    uw8Var.x = true;
                    uw8Var.r = arrayList5;
                    uw8Var.s = arrayList6;
                    uw8Var.n = arrayList7;
                    uw8Var.f();
                    if (eVar instanceof ProfileActivity) {
                        try {
                            ((ProfileActivity) eVar).P.b.getImageReceiver().w0(false);
                            return;
                        } catch (Exception e4) {
                            zd4.g(e4, true);
                            return;
                        }
                    }
                    return;
                }
                return;
            case 15:
                o59 o59Var = (o59) this.b;
                n59 n59Var = (n59) this.e;
                z77 z77Var = (z77) this.f;
                int i12 = o59Var.a;
                fg7.s1(i12).j4((ArrayList) this.c, true);
                fg7.s1(i12).c4((ArrayList) this.d, true);
                n59Var.e = z77Var;
                if (z77Var != null) {
                    z77Var.l(n59Var.a, n59Var.b);
                }
                o59Var.l();
                kr7.f(i12).k(122, new Object[0]);
                return;
            case 16:
                o59 o59Var2 = (o59) this.b;
                TLObject tLObject4 = (TLObject) this.d;
                ArrayList<Integer> arrayList8 = (ArrayList) this.c;
                TLRPC.TL_messages_sendQuickReplyMessages tL_messages_sendQuickReplyMessages = (TLRPC.TL_messages_sendQuickReplyMessages) this.e;
                TLRPC.TL_error tL_error8 = (TLRPC.TL_error) this.f;
                if (tLObject4 instanceof TLRPC.TL_messages_messages) {
                    ArrayList<TLRPC.Message> arrayList9 = ((TLRPC.TL_messages_messages) tLObject4).messages;
                    arrayList8.clear();
                    int size = arrayList9.size();
                    int i13 = 0;
                    while (i13 < size) {
                        TLRPC.Message message = arrayList9.get(i13);
                        i13++;
                        arrayList8.add(Integer.valueOf(message.id));
                    }
                    tL_messages_sendQuickReplyMessages.id = arrayList8;
                    for (int i14 = 0; i14 < arrayList8.size(); i14++) {
                        tL_messages_sendQuickReplyMessages.random_id.add(Long.valueOf(Utilities.b.nextLong()));
                    }
                    ConnectionsManager.getInstance(o59Var2.a).sendRequest(tL_messages_sendQuickReplyMessages, null);
                    return;
                }
                zd4.d("received " + tLObject4 + " " + tL_error8 + " on getQuickReplyMessages when trying to send quick reply");
                return;
            case 17:
                o59 o59Var3 = (o59) this.b;
                Runnable runnable2 = (Runnable) this.f;
                o59Var3.e = false;
                int i15 = o59Var3.a;
                fg7.s1(i15).j4((ArrayList) this.c, true);
                fg7.s1(i15).c4((ArrayList) this.d, true);
                ArrayList arrayList10 = o59Var3.b;
                arrayList10.clear();
                arrayList10.addAll((ArrayList) this.e);
                if (runnable2 != null) {
                    runnable2.run();
                } else {
                    o59Var3.i(null, false);
                }
                kr7.f(i15).k(122, new Object[0]);
                return;
            case 18:
                ((e6a) this.b).o((View) this.c, Long.valueOf(((gm) this.d).documentId), (TLRPC.Document) this.e, ((n5a) this.f).w, null);
                return;
            case 19:
                t6a t6aVar = (t6a) this.b;
                TLRPC.TL_error tL_error9 = (TLRPC.TL_error) this.c;
                TLObject tLObject5 = (TLObject) this.d;
                TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) this.e;
                TLRPC.User user3 = (TLRPC.User) this.f;
                if (tL_error9 == null) {
                    TL_account.Password password = (TL_account.Password) tLObject5;
                    twoStepVerificationActivity.J = password;
                    TwoStepVerificationActivity.e0(password);
                    t6aVar.T0(user3, twoStepVerificationActivity.d0(), twoStepVerificationActivity);
                    return;
                }
                return;
            case 20:
                r79 r79Var = (r79) this.e;
                ArrayList arrayList11 = new ArrayList();
                arrayList11.add((TLRPC.User) this.c);
                r8a r8aVar = ((d8a) this.b).b;
                pw2.r(r8aVar.w).i(arrayList11, false);
                new p31(r8aVar, r8aVar.s).Q(2131624050, 36, ue6.a0(null, null, 2131751423, (String) this.d)).j();
                if (r8aVar.b((TL_stories.StoryView) this.f)) {
                    f = 1.0f;
                } else {
                    f = 0.5f;
                }
                r79Var.a(true, f);
                return;
            case 21:
                s9a s9aVar = (s9a) this.b;
                TLRPC.TL_inputStorePaymentGiftPremium tL_inputStorePaymentGiftPremium = (TLRPC.TL_inputStorePaymentGiftPremium) this.d;
                TLRPC.TL_error tL_error10 = (TLRPC.TL_error) this.e;
                TLRPC.TL_payments_canPurchaseStore tL_payments_canPurchaseStore = (TLRPC.TL_payments_canPurchaseStore) this.f;
                int i16 = s9aVar.P1;
                e eVar2 = s9aVar.n1;
                if (((TLObject) this.c) instanceof TLRPC.TL_boolTrue) {
                    ni0 h = ni0.h();
                    Activity parentActivity2 = eVar2.getParentActivity();
                    k5 a = k5.a(i16);
                    t07 t07Var = new t07((byte) 7, false);
                    t07Var.V(s9aVar.V1.h);
                    h.k(parentActivity2, a, tL_inputStorePaymentGiftPremium, Collections.singletonList(t07Var.u()));
                    return;
                } else if (tL_error10 != null) {
                    ij.c0(i16, tL_error10, eVar2, tL_payments_canPurchaseStore, new Object[0]);
                    return;
                } else {
                    return;
                }
            case 22:
                kca kcaVar = (kca) this.b;
                fca fcaVar = (fca) this.c;
                HashMap hashMap = (HashMap) this.d;
                String str4 = (String) this.e;
                b9b b9bVar = (b9b) this.f;
                if (((dca) fcaVar.d.get(0)).f != null) {
                    fcaVar.b();
                } else {
                    kcaVar.F.putAll(hashMap);
                    kcaVar.G.put(str4, fcaVar);
                    kca kcaVar2 = fcaVar.o;
                    kcaVar2.getNotificationCenter().k(112, fcaVar.e);
                    fcaVar.l = SystemClock.elapsedRealtime();
                    ArrayList arrayList12 = fcaVar.d;
                    int size2 = arrayList12.size();
                    for (int i17 = 0; i17 < size2; i17++) {
                        kcaVar2.getFileLoader().j0(false, 67108864, ((dca) arrayList12.get(i17)).a, true);
                    }
                    kcaVar.getNotificationCenter().k(111, str4);
                    b9bVar.a(str4);
                }
                try {
                    a.b.startService(new Intent(a.b, ImportingService.class));
                    return;
                } catch (Throwable th) {
                    zd4.g(th, true);
                    return;
                }
            case 23:
                kca kcaVar3 = (kca) this.b;
                vba vbaVar = (vba) this.c;
                TLRPC.Document document2 = (TLRPC.Document) this.e;
                z77 z77Var2 = (z77) this.f;
                vbaVar.l = null;
                vbaVar.m.k.attachPath = ((File) this.d).toString();
                if (!document2.thumbs.isEmpty()) {
                    TLRPC.PhotoSize photoSize = document2.thumbs.get(0);
                    if (!(photoSize instanceof TLRPC.TL_photoStrippedSize)) {
                        vbaVar.g = photoSize;
                        vbaVar.h = document2;
                    }
                }
                ArrayList arrayList13 = new ArrayList();
                arrayList13.add(z77Var2.k);
                kcaVar3.getMessagesStorage().k1(arrayList13, false, true, false, 0, false, z77Var2.r1 ? 1 : 0, 0L);
                vbaVar.p = true;
                kcaVar3.L(vbaVar, -1);
                kcaVar3.getNotificationCenter().k(49, vbaVar.m.k);
                return;
            case 24:
                kca kcaVar4 = (kca) this.b;
                File file = (File) this.c;
                gl.d3(new j6a(kcaVar4, kcaVar4.z(file.toString(), null, false), (z77) this.d, file, (vba) this.e, (String) this.f, (byte) 2));
                return;
            case 25:
                f2b f2bVar = (f2b) this.b;
                TLRPC.TL_error tL_error11 = (TLRPC.TL_error) this.c;
                tf2 tf2Var = (tf2) this.d;
                TLObject tLObject6 = (TLObject) this.e;
                TLRPC.TL_inputInvoiceStars tL_inputInvoiceStars = (TLRPC.TL_inputInvoiceStars) this.f;
                if (tL_error11 != null) {
                    tf2Var.a(Boolean.FALSE, tL_error11.text);
                    return;
                }
                if (tLObject6 instanceof TLRPC.PaymentForm) {
                    TLRPC.PaymentForm paymentForm = (TLRPC.PaymentForm) tLObject6;
                    paymentForm.invoice.recurring = true;
                    fg7.s1(f2bVar.a).j4(paymentForm.users, false);
                    pVar3 = new p(paymentForm, tL_inputInvoiceStars, null);
                } else if (tLObject6 instanceof TLRPC.PaymentReceipt) {
                    pVar3 = new p((TLRPC.PaymentReceipt) tLObject6);
                }
                if (pVar3 != null) {
                    pVar3.a1 = new zka(tf2Var, (byte) 10);
                    e Q2 = LaunchActivity.Q();
                    if (Q2 != 0) {
                        if (gl.t1(Q2)) {
                            ?? obj = new Object();
                            obj.a = true;
                            Q2.showAsSheet(pVar3, obj);
                            return;
                        }
                        Q2.presentFragment(pVar3);
                        return;
                    }
                    return;
                }
                tf2Var.a(Boolean.FALSE, "UNKNOWN_RESPONSE");
                return;
            case 26:
                f2b f2bVar2 = (f2b) this.b;
                TLRPC.TL_error tL_error12 = (TLRPC.TL_error) this.c;
                wx4 wx4Var = (wx4) this.d;
                TLObject tLObject7 = (TLObject) this.e;
                TLRPC.TL_inputInvoiceStars tL_inputInvoiceStars2 = (TLRPC.TL_inputInvoiceStars) this.f;
                if (tL_error12 != null) {
                    wx4Var.a(Boolean.FALSE, tL_error12.text);
                    return;
                }
                if (tLObject7 instanceof TLRPC.PaymentForm) {
                    TLRPC.PaymentForm paymentForm2 = (TLRPC.PaymentForm) tLObject7;
                    paymentForm2.invoice.recurring = true;
                    fg7.s1(f2bVar2.a).j4(paymentForm2.users, false);
                    pVar2 = new p(paymentForm2, tL_inputInvoiceStars2, null);
                } else if (tLObject7 instanceof TLRPC.PaymentReceipt) {
                    pVar2 = new p((TLRPC.PaymentReceipt) tLObject7);
                }
                if (pVar2 != null) {
                    pVar2.a1 = new zka(wx4Var, (byte) 9);
                    e Q3 = LaunchActivity.Q();
                    if (Q3 != 0) {
                        if (gl.t1(Q3)) {
                            ?? obj2 = new Object();
                            obj2.a = true;
                            Q3.showAsSheet(pVar2, obj2);
                            return;
                        }
                        Q3.presentFragment(pVar2);
                        return;
                    }
                    return;
                }
                wx4Var.a(Boolean.FALSE, "UNKNOWN_RESPONSE");
                return;
            case 27:
                ((boolean[]) this.c)[0] = true;
                ((f2b) this.b).Z((String) this.d, (TLRPC.ChatInvite) this.e, new y45((ihc) this.f, (byte) 1));
                return;
            case 28:
                a();
                return;
            default:
                f2b f2bVar3 = (f2b) this.b;
                TLRPC.TL_error tL_error13 = (TLRPC.TL_error) this.c;
                ihc ihcVar = (ihc) this.d;
                TLObject tLObject8 = (TLObject) this.e;
                TLRPC.TL_inputInvoiceStars tL_inputInvoiceStars3 = (TLRPC.TL_inputInvoiceStars) this.f;
                if (tL_error13 != null) {
                    ihcVar.a(Boolean.FALSE, tL_error13.text);
                    return;
                }
                if (tLObject8 instanceof TLRPC.PaymentForm) {
                    TLRPC.PaymentForm paymentForm3 = (TLRPC.PaymentForm) tLObject8;
                    paymentForm3.invoice.recurring = true;
                    fg7.s1(f2bVar3.a).j4(paymentForm3.users, false);
                    pVar = new p(paymentForm3, tL_inputInvoiceStars3, null);
                } else if (tLObject8 instanceof TLRPC.PaymentReceipt) {
                    pVar = new p((TLRPC.PaymentReceipt) tLObject8);
                }
                if (pVar != null) {
                    pVar.a1 = new zka(ihcVar, (byte) 8);
                    e Q4 = LaunchActivity.Q();
                    if (Q4 != 0) {
                        if (gl.t1(Q4)) {
                            ?? obj3 = new Object();
                            obj3.a = true;
                            Q4.showAsSheet(pVar, obj3);
                            return;
                        }
                        Q4.presentFragment(pVar);
                        return;
                    }
                    return;
                }
                ihcVar.a(Boolean.FALSE, "UNKNOWN_RESPONSE");
                return;
        }
    }

    public ft7(lt7 lt7Var, ArrayList arrayList, fl6 fl6Var, ArrayList arrayList2, Collection collection) {
        this.a = (byte) 0;
        this.b = lt7Var;
        this.c = arrayList;
        this.e = fl6Var;
        this.d = arrayList2;
        this.f = collection;
    }

    public ft7(o59 o59Var, TLObject tLObject, ArrayList arrayList, TLRPC.TL_messages_sendQuickReplyMessages tL_messages_sendQuickReplyMessages, TLRPC.TL_error tL_error) {
        this.a = (byte) 16;
        this.b = o59Var;
        this.d = tLObject;
        this.c = arrayList;
        this.e = tL_messages_sendQuickReplyMessages;
        this.f = tL_error;
    }

    public ft7(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
        this.f = obj5;
    }
}
