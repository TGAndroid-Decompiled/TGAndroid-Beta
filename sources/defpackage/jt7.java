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
public final class jt7 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;

    public jt7(yw8 yw8Var, String str, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3) {
        this.a = (byte) 14;
        this.b = yw8Var;
        this.e = str;
        this.c = arrayList;
        this.d = arrayList2;
        this.f = arrayList3;
    }

    private final void a() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jt7.a():void");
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
        nhb nhbVar;
        int i4;
        rh8 rh8Var;
        String str;
        atb atbVar;
        String o;
        float f;
        TLRPC.TL_documentAttributeVideo tL_documentAttributeVideo = null;
        p pVar = null;
        p pVar2 = null;
        p pVar3 = null;
        switch (this.a) {
            case 0:
                ((pt7) this.b).C((ArrayList) this.c, (fl6) this.e, (ArrayList) this.d, (Collection) this.f);
                return;
            case 1:
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
                ja7 ja7Var = (ja7) this.d;
                zo4 zo4Var = (zo4) this.e;
                TL_account.verifyEmail verifyemail = (TL_account.verifyEmail) this.f;
                l58 l58Var = ((v48) this.b).a;
                if (tL_error != null) {
                    i = ((e) l58Var).currentAccount;
                    ij.c0(i, tL_error, l58Var, verifyemail, new Object[0]);
                    zo4Var.b0(null, null);
                    return;
                }
                l58Var.C1.c(l58Var.F, (String) l58Var.t1.get("email"), null, null, null, null, null, null, null, null, ja7Var, zo4Var);
                return;
            case 2:
                h58 h58Var = (h58) this.b;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.c;
                Bundle bundle = (Bundle) this.d;
                TLObject tLObject = (TLObject) this.e;
                TLRPC.TL_auth_resendCode tL_auth_resendCode = (TLRPC.TL_auth_resendCode) this.f;
                h58Var.K = false;
                l58 l58Var2 = h58Var.R;
                if (tL_error2 != null) {
                    i2 = ((e) l58Var2).currentAccount;
                    hd c0 = ij.c0(i2, tL_error2, l58Var2, tL_auth_resendCode, new Object[0]);
                    if (c0 != null && tL_error2.text.contains("PHONE_CODE_EXPIRED")) {
                        c0.n0 = new c58(h58Var, (byte) 1);
                    }
                } else {
                    l58Var2.e1(bundle, (TLRPC.TL_auth_sentCode) tLObject, true);
                }
                l58Var2.A1();
                return;
            case 3:
                ((p) this.b).n0((TLRPC.TL_error) this.c, (TLObject) this.d, (String) this.e, (TL_account.getPassword) this.f);
                return;
            case 4:
                ya8 ya8Var = (ya8) this.b;
                pdb pdbVar = (pdb) this.c;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.d;
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) this.e;
                xeb xebVar = (xeb) this.f;
                da8 da8Var = ya8Var.S0;
                d73 d73Var = ya8Var.r0;
                if (pdbVar != null) {
                    pdbVar.run();
                }
                if (tL_error3 != null && !"STORY_NOT_MODIFIED".equals(tL_error3.text)) {
                    et2.u(null, 2131743524, new p31(da8Var, d73Var), 2131624012, 36);
                    z4 = false;
                } else {
                    storyItem.parsedPrivacy = xebVar;
                    ArrayList arrayList = xebVar.b;
                    int i5 = xebVar.a;
                    ArrayList arrayList2 = xebVar.c;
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
                                    i7 = ute.c(i7, 1, tL_inputPrivacyValueDisallowUsers.users.get(i7).user_id, tL_privacyValueDisallowUsers.users);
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
                                        i8 = ute.c(i8, 1, tL_inputPrivacyValueAllowUsers.users.get(i8).user_id, tL_privacyValueAllowUsers.users);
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
                    fg7.s1(ya8Var.s2).O1().s0(storyItem.dialogId, storyItem, true);
                    ya8Var.R3 = true;
                    if (i5 == 4) {
                        new p31(da8Var, d73Var).Q(2131623990, 36, ue6.N0("StorySharedToEveryone")).j();
                    } else if (i5 == 1) {
                        new p31(da8Var, d73Var).Q(2131623990, 36, ue6.N0("StorySharedToCloseFriends")).j();
                    } else if (i5 == 2) {
                        if (arrayList2.isEmpty()) {
                            new p31(da8Var, d73Var).Q(2131623990, 36, ue6.N0("StorySharedToAllContacts")).j();
                        } else {
                            new p31(da8Var, d73Var).Q(2131623990, 36, ue6.G(arrayList2.size(), "StorySharedToAllContactsExcluded", new Object[0])).j();
                        }
                    } else if (i5 == 3) {
                        HashSet hashSet = new HashSet();
                        hashSet.addAll(arrayList2);
                        for (ArrayList arrayList4 : xebVar.d.values()) {
                            hashSet.addAll(arrayList4);
                        }
                        z4 = false;
                        new p31(da8Var, d73Var).Q(2131623990, 36, ue6.G(hashSet.size(), "StorySharedToContacts", new Object[0])).j();
                    }
                    z4 = false;
                }
                ya8Var.c1(z4);
                return;
            case 5:
                th3 th3Var = (th3) this.b;
                nj3 nj3Var = (nj3) this.c;
                Long l = (Long) this.d;
                vgb vgbVar = (vgb) this.e;
                Runnable runnable = (Runnable) this.f;
                if (th3Var == null) {
                    th3Var = nj3Var.e(l.longValue());
                }
                vgbVar.Y(qgb.c(th3Var));
                runnable.run();
                return;
            case 6:
                long j2 = 0;
                sa8 sa8Var = (sa8) this.b;
                TL_stories.StoryItem storyItem2 = (TL_stories.StoryItem) this.d;
                ohb ohbVar = (ohb) this.e;
                wa8 wa8Var = (wa8) this.f;
                vgb D = vgb.D((Activity) this.c, sa8Var.x.s2);
                m30 m30Var = sa8Var.x.C2;
                if (m30Var != null && (nhbVar = (nhb) m30Var.c) != null) {
                    j = nhbVar.currentPosition;
                } else {
                    j = 0;
                }
                ddb n = ddb.n(sa8Var.x.E1.f(), sa8Var.x.E1.a);
                ya8 ya8Var2 = sa8Var.x;
                n.e = ya8Var2.r1;
                TL_stories.StoryItem storyItem3 = ya8Var2.E1.a;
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
                ddb g = n.g();
                g.b0 = true;
                ya8 ya8Var3 = sa8Var.x;
                TL_stories.StoryItem storyItem4 = ya8Var3.E1.a;
                g.c0 = storyItem4.media.document;
                g.d0 = new mq7(sa8Var, storyItem4, storyItem2, (byte) 3);
                if (ya8Var3.A0()) {
                    ya8 ya8Var4 = sa8Var.x;
                    g.J0 = ya8Var4.r1;
                    g.L0 = fg7.n5(ya8Var4.E1.a.media);
                    xab xabVar = ohbVar.O0;
                    if (xabVar instanceof rab) {
                        g.K0 = ((rab) xabVar).E;
                    }
                }
                D.S(qgb.d(ohbVar), g, j);
                D.R = new ia8(sa8Var, (byte) 1);
                D.S = new ja8(sa8Var, wa8Var, (byte) 0);
                return;
            case 7:
                ClippingImageView[] clippingImageViewArr = (ClippingImageView[]) this.c;
                List list = (List) this.d;
                Integer num = (Integer) this.e;
                rh8 rh8Var2 = (rh8) this.f;
                PhotoViewer photoViewer = ((v) this.b).r;
                photoViewer.o4 = null;
                nh8 nh8Var = photoViewer.f0;
                if (nh8Var != null && photoViewer.h0 != null) {
                    nh8Var.setLayerType(0, null);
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
                    sh8 sh8Var = photoViewer.p4;
                    if (sh8Var != null) {
                        sh8Var.a.v0(true, true);
                    }
                    sh8 sh8Var2 = photoViewer.q4;
                    if (sh8Var2 != null && !sh8Var2.s) {
                        sh8Var2.a.v0(false, true);
                    }
                    if (list != null && (i4 = photoViewer.d2) != 3 && i4 != 1 && ((rh8Var = photoViewer.d) == null || !rh8Var.P())) {
                        photoViewer.W0();
                    }
                    rkc rkcVar = photoViewer.G2;
                    if (rkcVar != null && rkcVar.c0() && photoViewer.s1 && !photoViewer.g7.isEmpty()) {
                        photoViewer.B1(photoViewer.G2.S());
                        photoViewer.q1(true);
                    }
                    if (photoViewer.s4) {
                        photoViewer.G0(num.intValue());
                    }
                    if (rh8Var2 != null) {
                        rh8Var2.e();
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
                    privacyControlActivity.L0();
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
                    privacyControlActivity.B0();
                }
                privacyControlActivity.getNotificationCenter().k(48, new Object[0]);
                return;
            case 9:
                TLRPC.UserFull userFull = (TLRPC.UserFull) this.d;
                TL_account.TL_birthday tL_birthday = (TL_account.TL_birthday) this.e;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) this.f;
                PrivacyControlActivity privacyControlActivity2 = ((fs8) this.b).d;
                if (((TLObject) this.c) instanceof TLRPC.TL_boolTrue) {
                    h31 Q = p31.b0(privacyControlActivity2).Q(2131623990, 36, ue6.M0(2131746575, null));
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
                        atbVar = ((e) privacyControlActivity2).resourceProvider;
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, atbVar, parentActivity);
                        alertDialog$Builder.a.S = ue6.M0(2131746571, null);
                        alertDialog$Builder.a.U = ue6.M0(2131746572, null);
                        alertDialog$Builder.j(ue6.M0(2131747548, null), null);
                        privacyControlActivity2.showDialog(alertDialog$Builder.a);
                        return;
                    }
                    return;
                }
                et2.u(null, 2131743524, p31.b0(privacyControlActivity2), 2131624012, 36);
                return;
            case 10:
                ProfileActivity profileActivity = (ProfileActivity) this.b;
                TLRPC.ChatParticipant chatParticipant = (TLRPC.ChatParticipant) this.d;
                TLRPC.User user = (TLRPC.User) this.e;
                vt8 vt8Var = (vt8) this.f;
                RectF rectF = ProfileActivity.Z6;
                if (!(((TLRPC.ChannelParticipant) this.c) instanceof TLRPC.TL_channelParticipantAdmin) && !(chatParticipant instanceof TLRPC.TL_chatParticipantAdmin)) {
                    vt8Var.a(1);
                    return;
                }
                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, profileActivity.A0, profileActivity.getParentActivity());
                alertDialog$Builder2.a.S = ue6.M0(2131689472, null);
                alertDialog$Builder2.a.U = ue6.a0(null, null, 2131754343, pw2.m(0, user.first_name, user.last_name));
                alertDialog$Builder2.j(ue6.M0(2131747548, null), new s38(vt8Var, (byte) 18));
                alertDialog$Builder2.g(ue6.M0(2131752562, null), null);
                profileActivity.showDialog(alertDialog$Builder2.a);
                return;
            case 11:
                ProfileActivity profileActivity2 = (ProfileActivity) this.b;
                TLObject tLObject2 = (TLObject) this.c;
                TLRPC.TL_username tL_username = (TLRPC.TL_username) this.d;
                nv8 nv8Var = (nv8) this.e;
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
                    p31 p31Var = new p31(nv8Var.s1, profileActivity2.A0);
                    if (TextUtils.isEmpty(e2)) {
                        o = "";
                    } else {
                        o = rw6.o("(", e2, ")");
                    }
                    h31 w = p31Var.w(2131231187, gl.Y3(gl.T2(ue6.a0(null, null, 2131750472, str2, format, e, o)), new yr8(profileActivity2, tL_collectibleInfo, (byte) 9)));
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
                ((ProfileActivity) this.b).D2((TLObject) this.c, (TLRPC.UserFull) this.d, (TL_account.TL_birthday) this.e, (TLRPC.TL_error) this.f);
                return;
            case 14:
                yw8 yw8Var = (yw8) this.b;
                ArrayList arrayList5 = (ArrayList) this.c;
                ArrayList arrayList6 = (ArrayList) this.d;
                ArrayList arrayList7 = (ArrayList) this.f;
                e eVar = yw8Var.e;
                if (((String) this.e).equals(yw8Var.E)) {
                    if (!yw8Var.x && (eVar instanceof ProfileActivity)) {
                        try {
                            ((ProfileActivity) eVar).P.b.getImageReceiver().w0(false);
                            ((ProfileActivity) eVar).P.d.setText(ue6.M0(2131745194, null));
                        } catch (Exception e3) {
                            zd4.g(e3, true);
                        }
                    }
                    yw8Var.x = true;
                    yw8Var.r = arrayList5;
                    yw8Var.s = arrayList6;
                    yw8Var.n = arrayList7;
                    yw8Var.f();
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
                t59 t59Var = (t59) this.b;
                s59 s59Var = (s59) this.e;
                z77 z77Var = (z77) this.f;
                int i12 = t59Var.a;
                fg7.s1(i12).j4((ArrayList) this.c, true);
                fg7.s1(i12).c4((ArrayList) this.d, true);
                s59Var.e = z77Var;
                if (z77Var != null) {
                    z77Var.l(s59Var.a, s59Var.b);
                }
                t59Var.l();
                or7.f(i12).k(122, new Object[0]);
                return;
            case 16:
                t59 t59Var2 = (t59) this.b;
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
                    ConnectionsManager.getInstance(t59Var2.a).sendRequest(tL_messages_sendQuickReplyMessages, null);
                    return;
                }
                zd4.d("received " + tLObject4 + " " + tL_error8 + " on getQuickReplyMessages when trying to send quick reply");
                return;
            case 17:
                t59 t59Var3 = (t59) this.b;
                Runnable runnable2 = (Runnable) this.f;
                t59Var3.e = false;
                int i15 = t59Var3.a;
                fg7.s1(i15).j4((ArrayList) this.c, true);
                fg7.s1(i15).c4((ArrayList) this.d, true);
                ArrayList arrayList10 = t59Var3.b;
                arrayList10.clear();
                arrayList10.addAll((ArrayList) this.e);
                if (runnable2 != null) {
                    runnable2.run();
                } else {
                    t59Var3.i(null, false);
                }
                or7.f(i15).k(122, new Object[0]);
                return;
            case 18:
                ((i6a) this.b).o((View) this.c, Long.valueOf(((gm) this.d).documentId), (TLRPC.Document) this.e, ((r5a) this.f).w, null);
                return;
            case 19:
                x6a x6aVar = (x6a) this.b;
                TLRPC.TL_error tL_error9 = (TLRPC.TL_error) this.c;
                TLObject tLObject5 = (TLObject) this.d;
                TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) this.e;
                TLRPC.User user3 = (TLRPC.User) this.f;
                if (tL_error9 == null) {
                    TL_account.Password password = (TL_account.Password) tLObject5;
                    twoStepVerificationActivity.J = password;
                    TwoStepVerificationActivity.f0(password);
                    x6aVar.T0(user3, twoStepVerificationActivity.e0(), twoStepVerificationActivity);
                    return;
                }
                return;
            case 20:
                v79 v79Var = (v79) this.e;
                ArrayList arrayList11 = new ArrayList();
                arrayList11.add((TLRPC.User) this.c);
                v8a v8aVar = ((h8a) this.b).b;
                pw2.r(v8aVar.w).i(arrayList11, false);
                new p31(v8aVar, v8aVar.s).Q(2131624050, 36, ue6.a0(null, null, 2131751423, (String) this.d)).j();
                if (v8aVar.b((TL_stories.StoryView) this.f)) {
                    f = 1.0f;
                } else {
                    f = 0.5f;
                }
                v79Var.a(true, f);
                return;
            case 21:
                w9a w9aVar = (w9a) this.b;
                TLRPC.TL_inputStorePaymentGiftPremium tL_inputStorePaymentGiftPremium = (TLRPC.TL_inputStorePaymentGiftPremium) this.d;
                TLRPC.TL_error tL_error10 = (TLRPC.TL_error) this.e;
                TLRPC.TL_payments_canPurchaseStore tL_payments_canPurchaseStore = (TLRPC.TL_payments_canPurchaseStore) this.f;
                int i16 = w9aVar.P1;
                e eVar2 = w9aVar.n1;
                if (((TLObject) this.c) instanceof TLRPC.TL_boolTrue) {
                    ni0 h = ni0.h();
                    Activity parentActivity2 = eVar2.getParentActivity();
                    k5 a = k5.a(i16);
                    t07 t07Var = new t07((byte) 7, false);
                    t07Var.V(w9aVar.V1.h);
                    h.k(parentActivity2, a, tL_inputStorePaymentGiftPremium, Collections.singletonList(t07Var.u()));
                    return;
                } else if (tL_error10 != null) {
                    ij.c0(i16, tL_error10, eVar2, tL_payments_canPurchaseStore, new Object[0]);
                    return;
                } else {
                    return;
                }
            case 22:
                oca ocaVar = (oca) this.b;
                jca jcaVar = (jca) this.c;
                HashMap hashMap = (HashMap) this.d;
                String str4 = (String) this.e;
                f9b f9bVar = (f9b) this.f;
                if (((hca) jcaVar.d.get(0)).f != null) {
                    jcaVar.b();
                } else {
                    ocaVar.F.putAll(hashMap);
                    ocaVar.G.put(str4, jcaVar);
                    oca ocaVar2 = jcaVar.o;
                    ocaVar2.getNotificationCenter().k(112, jcaVar.e);
                    jcaVar.l = SystemClock.elapsedRealtime();
                    ArrayList arrayList12 = jcaVar.d;
                    int size2 = arrayList12.size();
                    for (int i17 = 0; i17 < size2; i17++) {
                        ocaVar2.getFileLoader().j0(false, 67108864, ((hca) arrayList12.get(i17)).a, true);
                    }
                    ocaVar.getNotificationCenter().k(111, str4);
                    f9bVar.a(str4);
                }
                try {
                    a.b.startService(new Intent(a.b, ImportingService.class));
                    return;
                } catch (Throwable th) {
                    zd4.g(th, true);
                    return;
                }
            case 23:
                oca ocaVar3 = (oca) this.b;
                aca acaVar = (aca) this.c;
                TLRPC.Document document2 = (TLRPC.Document) this.e;
                z77 z77Var2 = (z77) this.f;
                acaVar.l = null;
                acaVar.m.k.attachPath = ((File) this.d).toString();
                if (!document2.thumbs.isEmpty()) {
                    TLRPC.PhotoSize photoSize = document2.thumbs.get(0);
                    if (!(photoSize instanceof TLRPC.TL_photoStrippedSize)) {
                        acaVar.g = photoSize;
                        acaVar.h = document2;
                    }
                }
                ArrayList arrayList13 = new ArrayList();
                arrayList13.add(z77Var2.k);
                ocaVar3.getMessagesStorage().k1(arrayList13, false, true, false, 0, false, z77Var2.r1 ? 1 : 0, 0L);
                acaVar.p = true;
                ocaVar3.L(acaVar, -1);
                ocaVar3.getNotificationCenter().k(49, acaVar.m.k);
                return;
            case 24:
                oca ocaVar4 = (oca) this.b;
                File file = (File) this.c;
                gl.d3(new n6a(ocaVar4, ocaVar4.z(file.toString(), null, false), (z77) this.d, file, (aca) this.e, (String) this.f, (byte) 2));
                return;
            case 25:
                j2b j2bVar = (j2b) this.b;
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
                    fg7.s1(j2bVar.a).j4(paymentForm.users, false);
                    pVar3 = new p(paymentForm, tL_inputInvoiceStars, null);
                } else if (tLObject6 instanceof TLRPC.PaymentReceipt) {
                    pVar3 = new p((TLRPC.PaymentReceipt) tLObject6);
                }
                if (pVar3 != null) {
                    pVar3.a1 = new ioa(tf2Var, (byte) 9);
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
                j2b j2bVar2 = (j2b) this.b;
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
                    fg7.s1(j2bVar2.a).j4(paymentForm2.users, false);
                    pVar2 = new p(paymentForm2, tL_inputInvoiceStars2, null);
                } else if (tLObject7 instanceof TLRPC.PaymentReceipt) {
                    pVar2 = new p((TLRPC.PaymentReceipt) tLObject7);
                }
                if (pVar2 != null) {
                    pVar2.a1 = new ioa(wx4Var, (byte) 8);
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
                ((j2b) this.b).Z((String) this.d, (TLRPC.ChatInvite) this.e, new y45((ohc) this.f, (byte) 1));
                return;
            case 28:
                a();
                return;
            default:
                j2b j2bVar3 = (j2b) this.b;
                TLRPC.TL_error tL_error13 = (TLRPC.TL_error) this.c;
                ohc ohcVar = (ohc) this.d;
                TLObject tLObject8 = (TLObject) this.e;
                TLRPC.TL_inputInvoiceStars tL_inputInvoiceStars3 = (TLRPC.TL_inputInvoiceStars) this.f;
                if (tL_error13 != null) {
                    ohcVar.a(Boolean.FALSE, tL_error13.text);
                    return;
                }
                if (tLObject8 instanceof TLRPC.PaymentForm) {
                    TLRPC.PaymentForm paymentForm3 = (TLRPC.PaymentForm) tLObject8;
                    paymentForm3.invoice.recurring = true;
                    fg7.s1(j2bVar3.a).j4(paymentForm3.users, false);
                    pVar = new p(paymentForm3, tL_inputInvoiceStars3, null);
                } else if (tLObject8 instanceof TLRPC.PaymentReceipt) {
                    pVar = new p((TLRPC.PaymentReceipt) tLObject8);
                }
                if (pVar != null) {
                    pVar.a1 = new ioa(ohcVar, (byte) 7);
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
                ohcVar.a(Boolean.FALSE, "UNKNOWN_RESPONSE");
                return;
        }
    }

    public jt7(pt7 pt7Var, ArrayList arrayList, fl6 fl6Var, ArrayList arrayList2, Collection collection) {
        this.a = (byte) 0;
        this.b = pt7Var;
        this.c = arrayList;
        this.e = fl6Var;
        this.d = arrayList2;
        this.f = collection;
    }

    public jt7(t59 t59Var, TLObject tLObject, ArrayList arrayList, TLRPC.TL_messages_sendQuickReplyMessages tL_messages_sendQuickReplyMessages, TLRPC.TL_error tL_error) {
        this.a = (byte) 16;
        this.b = t59Var;
        this.d = tLObject;
        this.c = arrayList;
        this.e = tL_messages_sendQuickReplyMessages;
        this.f = tL_error;
    }

    public jt7(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
        this.f = obj5;
    }
}
