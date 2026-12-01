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
public final class it7 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;

    public it7(xw8 xw8Var, String str, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3) {
        this.a = (byte) 14;
        this.b = xw8Var;
        this.e = str;
        this.c = arrayList;
        this.d = arrayList2;
        this.f = arrayList3;
    }

    private final void a() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.it7.a():void");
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
        mhb mhbVar;
        int i4;
        qh8 qh8Var;
        String str;
        ysb ysbVar;
        String o;
        float f;
        long j2 = 0;
        TLRPC.TL_documentAttributeVideo tL_documentAttributeVideo = null;
        p pVar = null;
        p pVar2 = null;
        p pVar3 = null;
        switch (this.a) {
            case 0:
                ((ot7) this.b).C((ArrayList) this.c, (gl6) this.e, (ArrayList) this.d, (Collection) this.f);
                return;
            case 1:
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
                gg7 gg7Var = (gg7) this.d;
                ap4 ap4Var = (ap4) this.e;
                TL_account.verifyEmail verifyemail = (TL_account.verifyEmail) this.f;
                j58 j58Var = ((u48) this.b).a;
                if (tL_error != null) {
                    i = ((e) j58Var).currentAccount;
                    ij.c0(i, tL_error, j58Var, verifyemail, new Object[0]);
                    ap4Var.b0(null, null);
                    return;
                }
                j58Var.C1.c(j58Var.F, (String) j58Var.t1.get("email"), null, null, null, null, null, null, null, null, gg7Var, ap4Var);
                return;
            case 2:
                f58 f58Var = (f58) this.b;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.c;
                Bundle bundle = (Bundle) this.d;
                TLObject tLObject = (TLObject) this.e;
                TLRPC.TL_auth_resendCode tL_auth_resendCode = (TLRPC.TL_auth_resendCode) this.f;
                f58Var.K = false;
                j58 j58Var2 = f58Var.R;
                if (tL_error2 != null) {
                    i2 = ((e) j58Var2).currentAccount;
                    hd c0 = ij.c0(i2, tL_error2, j58Var2, tL_auth_resendCode, new Object[0]);
                    if (c0 != null && tL_error2.text.contains("PHONE_CODE_EXPIRED")) {
                        c0.n0 = new b58(f58Var, (byte) 1);
                    }
                } else {
                    j58Var2.d1(bundle, (TLRPC.TL_auth_sentCode) tLObject, true);
                }
                j58Var2.z1();
                return;
            case 3:
                ((p) this.b).m0((TLRPC.TL_error) this.c, (TLObject) this.d, (String) this.e, (TL_account.getPassword) this.f);
                return;
            case 4:
                xa8 xa8Var = (xa8) this.b;
                sdb sdbVar = (sdb) this.c;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.d;
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) this.e;
                web webVar = (web) this.f;
                ca8 ca8Var = xa8Var.S0;
                d73 d73Var = xa8Var.r0;
                if (sdbVar != null) {
                    sdbVar.run();
                }
                if (tL_error3 != null && !"STORY_NOT_MODIFIED".equals(tL_error3.text)) {
                    et2.u(null, 2131743526, new p31(ca8Var, d73Var), 2131624012, 36);
                    z4 = false;
                } else {
                    storyItem.parsedPrivacy = webVar;
                    ArrayList arrayList = webVar.b;
                    int i5 = webVar.a;
                    ArrayList arrayList2 = webVar.c;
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
                                    i7 = tte.c(i7, 1, tL_inputPrivacyValueDisallowUsers.users.get(i7).user_id, tL_privacyValueDisallowUsers.users);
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
                                        i8 = tte.c(i8, 1, tL_inputPrivacyValueAllowUsers.users.get(i8).user_id, tL_privacyValueAllowUsers.users);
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
                    fg7.s1(xa8Var.s2).O1().s0(storyItem.dialogId, storyItem, true);
                    xa8Var.R3 = true;
                    if (i5 == 4) {
                        new p31(ca8Var, d73Var).Q(2131623990, 36, ve6.N0("StorySharedToEveryone")).j();
                    } else if (i5 == 1) {
                        new p31(ca8Var, d73Var).Q(2131623990, 36, ve6.N0("StorySharedToCloseFriends")).j();
                    } else if (i5 == 2) {
                        if (arrayList2.isEmpty()) {
                            new p31(ca8Var, d73Var).Q(2131623990, 36, ve6.N0("StorySharedToAllContacts")).j();
                        } else {
                            new p31(ca8Var, d73Var).Q(2131623990, 36, ve6.G(arrayList2.size(), "StorySharedToAllContactsExcluded", new Object[0])).j();
                        }
                    } else if (i5 == 3) {
                        HashSet hashSet = new HashSet();
                        hashSet.addAll(arrayList2);
                        for (ArrayList arrayList4 : webVar.d.values()) {
                            hashSet.addAll(arrayList4);
                        }
                        z4 = false;
                        new p31(ca8Var, d73Var).Q(2131623990, 36, ve6.G(hashSet.size(), "StorySharedToContacts", new Object[0])).j();
                    }
                    z4 = false;
                }
                xa8Var.c1(z4);
                return;
            case 5:
                th3 th3Var = (th3) this.b;
                uh3 uh3Var = (uh3) this.c;
                Long l = (Long) this.d;
                ugb ugbVar = (ugb) this.e;
                Runnable runnable = (Runnable) this.f;
                if (th3Var == null) {
                    th3Var = uh3Var.e(l.longValue());
                }
                ugbVar.Y(pgb.c(th3Var));
                runnable.run();
                return;
            case 6:
                ra8 ra8Var = (ra8) this.b;
                TL_stories.StoryItem storyItem2 = (TL_stories.StoryItem) this.d;
                nhb nhbVar = (nhb) this.e;
                va8 va8Var = (va8) this.f;
                ugb D = ugb.D((Activity) this.c, ra8Var.x.s2);
                m30 m30Var = ra8Var.x.C2;
                if (m30Var != null && (mhbVar = (mhb) m30Var.c) != null) {
                    j = mhbVar.currentPosition;
                } else {
                    j = 0;
                }
                cdb n = cdb.n(ra8Var.x.E1.f(), ra8Var.x.E1.a);
                xa8 xa8Var2 = ra8Var.x;
                n.e = xa8Var2.r1;
                TL_stories.StoryItem storyItem3 = xa8Var2.E1.a;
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
                cdb g = n.g();
                g.b0 = true;
                xa8 xa8Var3 = ra8Var.x;
                TL_stories.StoryItem storyItem4 = xa8Var3.E1.a;
                g.c0 = storyItem4.media.document;
                g.d0 = new lq7(ra8Var, storyItem4, storyItem2, (byte) 3);
                if (xa8Var3.A0()) {
                    xa8 xa8Var4 = ra8Var.x;
                    g.J0 = xa8Var4.r1;
                    g.L0 = fg7.n5(xa8Var4.E1.a.media);
                    wab wabVar = nhbVar.O0;
                    if (wabVar instanceof qab) {
                        g.K0 = ((qab) wabVar).E;
                    }
                }
                D.S(pgb.d(nhbVar), g, j);
                D.R = new ha8(ra8Var, (byte) 1);
                D.S = new ia8(ra8Var, va8Var, (byte) 0);
                return;
            case 7:
                ClippingImageView[] clippingImageViewArr = (ClippingImageView[]) this.c;
                List list = (List) this.d;
                Integer num = (Integer) this.e;
                qh8 qh8Var2 = (qh8) this.f;
                PhotoViewer photoViewer = ((v) this.b).r;
                photoViewer.o4 = null;
                mh8 mh8Var = photoViewer.f0;
                if (mh8Var != null && photoViewer.h0 != null) {
                    mh8Var.setLayerType(0, null);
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
                    rh8 rh8Var = photoViewer.p4;
                    if (rh8Var != null) {
                        rh8Var.a.v0(true, true);
                    }
                    rh8 rh8Var2 = photoViewer.q4;
                    if (rh8Var2 != null && !rh8Var2.s) {
                        rh8Var2.a.v0(false, true);
                    }
                    if (list != null && (i4 = photoViewer.d2) != 3 && i4 != 1 && ((qh8Var = photoViewer.d) == null || !qh8Var.P())) {
                        photoViewer.W0();
                    }
                    okc okcVar = photoViewer.G2;
                    if (okcVar != null && okcVar.c0() && photoViewer.s1 && !photoViewer.g7.isEmpty()) {
                        photoViewer.B1(photoViewer.G2.S());
                        photoViewer.q1(true);
                    }
                    if (photoViewer.s4) {
                        photoViewer.G0(num.intValue());
                    }
                    if (qh8Var2 != null) {
                        qh8Var2.e();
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
                PrivacyControlActivity privacyControlActivity2 = ((ds8) this.b).d;
                if (((TLObject) this.c) instanceof TLRPC.TL_boolTrue) {
                    h31 Q = p31.b0(privacyControlActivity2).Q(2131623990, 36, ve6.M0(2131746577, null));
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
                        ysbVar = ((e) privacyControlActivity2).resourceProvider;
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, ysbVar, parentActivity);
                        alertDialog$Builder.a.S = ve6.M0(2131746573, null);
                        alertDialog$Builder.a.U = ve6.M0(2131746574, null);
                        alertDialog$Builder.j(ve6.M0(2131747550, null), null);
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
                ut8 ut8Var = (ut8) this.f;
                RectF rectF = ProfileActivity.Z6;
                if (!(((TLRPC.ChannelParticipant) this.c) instanceof TLRPC.TL_channelParticipantAdmin) && !(chatParticipant instanceof TLRPC.TL_chatParticipantAdmin)) {
                    ut8Var.a(1);
                    return;
                }
                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, profileActivity.A0, profileActivity.getParentActivity());
                alertDialog$Builder2.a.S = ve6.M0(2131689472, null);
                alertDialog$Builder2.a.U = ve6.a0(null, null, 2131754343, pw2.m(0, user.first_name, user.last_name));
                alertDialog$Builder2.j(ve6.M0(2131747550, null), new d38(ut8Var, (byte) 19));
                alertDialog$Builder2.g(ve6.M0(2131752562, null), null);
                profileActivity.showDialog(alertDialog$Builder2.a);
                return;
            case 11:
                ProfileActivity profileActivity2 = (ProfileActivity) this.b;
                TLObject tLObject2 = (TLObject) this.c;
                TLRPC.TL_username tL_username = (TLRPC.TL_username) this.d;
                mv8 mv8Var = (mv8) this.e;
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
                    String format = ve6.D0().n0().format(new Date(tL_collectibleInfo.purchase_date * 1000));
                    String e = ni0.h().e(tL_collectibleInfo.crypto_amount, tL_collectibleInfo.crypto_currency);
                    String e2 = ni0.h().e(tL_collectibleInfo.amount, tL_collectibleInfo.currency);
                    p31 p31Var = new p31(mv8Var.s1, profileActivity2.A0);
                    if (TextUtils.isEmpty(e2)) {
                        o = "";
                    } else {
                        o = sw6.o("(", e2, ")");
                    }
                    h31 w = p31Var.w(2131231187, gl.Y3(gl.T2(ve6.a0(null, null, 2131750472, str2, format, e, o)), new is8(profileActivity2, tL_collectibleInfo, (byte) 8)));
                    xy5 xy5Var = new xy5(profileActivity2, tL_collectibleInfo, (byte) 27);
                    l21 l21Var = w.e;
                    if (l21Var != null) {
                        l21Var.setOnClickListener(xy5Var);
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
                    at4.a(profileActivity3.getParentActivity(), 1, str3, user2, (TL_fragment.TL_collectibleInfo) tLObject3, profileActivity3.A0);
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
                xw8 xw8Var = (xw8) this.b;
                ArrayList arrayList5 = (ArrayList) this.c;
                ArrayList arrayList6 = (ArrayList) this.d;
                ArrayList arrayList7 = (ArrayList) this.f;
                e eVar = xw8Var.e;
                if (((String) this.e).equals(xw8Var.E)) {
                    if (!xw8Var.x && (eVar instanceof ProfileActivity)) {
                        try {
                            ((ProfileActivity) eVar).P.b.getImageReceiver().w0(false);
                            ((ProfileActivity) eVar).P.d.setText(ve6.M0(2131745196, null));
                        } catch (Exception e3) {
                            ae4.g(e3, true);
                        }
                    }
                    xw8Var.x = true;
                    xw8Var.r = arrayList5;
                    xw8Var.s = arrayList6;
                    xw8Var.n = arrayList7;
                    xw8Var.f();
                    if (eVar instanceof ProfileActivity) {
                        try {
                            ((ProfileActivity) eVar).P.b.getImageReceiver().w0(false);
                            return;
                        } catch (Exception e4) {
                            ae4.g(e4, true);
                            return;
                        }
                    }
                    return;
                }
                return;
            case 15:
                r59 r59Var = (r59) this.b;
                q59 q59Var = (q59) this.e;
                a87 a87Var = (a87) this.f;
                int i12 = r59Var.a;
                fg7.s1(i12).j4((ArrayList) this.c, true);
                fg7.s1(i12).c4((ArrayList) this.d, true);
                q59Var.e = a87Var;
                if (a87Var != null) {
                    a87Var.l(q59Var.a, q59Var.b);
                }
                r59Var.l();
                nr7.f(i12).k(122, new Object[0]);
                return;
            case 16:
                r59 r59Var2 = (r59) this.b;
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
                    ConnectionsManager.getInstance(r59Var2.a).sendRequest(tL_messages_sendQuickReplyMessages, null);
                    return;
                }
                ae4.d("received " + tLObject4 + " " + tL_error8 + " on getQuickReplyMessages when trying to send quick reply");
                return;
            case 17:
                r59 r59Var3 = (r59) this.b;
                Runnable runnable2 = (Runnable) this.f;
                r59Var3.e = false;
                int i15 = r59Var3.a;
                fg7.s1(i15).j4((ArrayList) this.c, true);
                fg7.s1(i15).c4((ArrayList) this.d, true);
                ArrayList arrayList10 = r59Var3.b;
                arrayList10.clear();
                arrayList10.addAll((ArrayList) this.e);
                if (runnable2 != null) {
                    runnable2.run();
                } else {
                    r59Var3.i(null, false);
                }
                nr7.f(i15).k(122, new Object[0]);
                return;
            case 18:
                ((h6a) this.b).o((View) this.c, Long.valueOf(((gm) this.d).documentId), (TLRPC.Document) this.e, ((q5a) this.f).w, null);
                return;
            case 19:
                w6a w6aVar = (w6a) this.b;
                TLRPC.TL_error tL_error9 = (TLRPC.TL_error) this.c;
                TLObject tLObject5 = (TLObject) this.d;
                TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) this.e;
                TLRPC.User user3 = (TLRPC.User) this.f;
                if (tL_error9 == null) {
                    TL_account.Password password = (TL_account.Password) tLObject5;
                    twoStepVerificationActivity.J = password;
                    TwoStepVerificationActivity.e0(password);
                    w6aVar.T0(user3, twoStepVerificationActivity.d0(), twoStepVerificationActivity);
                    return;
                }
                return;
            case 20:
                u79 u79Var = (u79) this.e;
                ArrayList arrayList11 = new ArrayList();
                arrayList11.add((TLRPC.User) this.c);
                u8a u8aVar = ((g8a) this.b).b;
                pw2.r(u8aVar.w).i(arrayList11, false);
                new p31(u8aVar, u8aVar.s).Q(2131624050, 36, ve6.a0(null, null, 2131751423, (String) this.d)).j();
                if (u8aVar.b((TL_stories.StoryView) this.f)) {
                    f = 1.0f;
                } else {
                    f = 0.5f;
                }
                u79Var.a(true, f);
                return;
            case 21:
                v9a v9aVar = (v9a) this.b;
                TLRPC.TL_inputStorePaymentGiftPremium tL_inputStorePaymentGiftPremium = (TLRPC.TL_inputStorePaymentGiftPremium) this.d;
                TLRPC.TL_error tL_error10 = (TLRPC.TL_error) this.e;
                TLRPC.TL_payments_canPurchaseStore tL_payments_canPurchaseStore = (TLRPC.TL_payments_canPurchaseStore) this.f;
                int i16 = v9aVar.P1;
                e eVar2 = v9aVar.n1;
                if (((TLObject) this.c) instanceof TLRPC.TL_boolTrue) {
                    ni0 h = ni0.h();
                    Activity parentActivity2 = eVar2.getParentActivity();
                    k5 a = k5.a(i16);
                    u07 u07Var = new u07((byte) 7, false);
                    u07Var.V(v9aVar.V1.h);
                    h.k(parentActivity2, a, tL_inputStorePaymentGiftPremium, Collections.singletonList(u07Var.u()));
                    return;
                } else if (tL_error10 != null) {
                    ij.c0(i16, tL_error10, eVar2, tL_payments_canPurchaseStore, new Object[0]);
                    return;
                } else {
                    return;
                }
            case 22:
                nca ncaVar = (nca) this.b;
                ica icaVar = (ica) this.c;
                HashMap hashMap = (HashMap) this.d;
                String str4 = (String) this.e;
                e9b e9bVar = (e9b) this.f;
                if (((gca) icaVar.d.get(0)).f != null) {
                    icaVar.b();
                } else {
                    ncaVar.F.putAll(hashMap);
                    ncaVar.G.put(str4, icaVar);
                    nca ncaVar2 = icaVar.o;
                    ncaVar2.getNotificationCenter().k(112, icaVar.e);
                    icaVar.l = SystemClock.elapsedRealtime();
                    ArrayList arrayList12 = icaVar.d;
                    int size2 = arrayList12.size();
                    for (int i17 = 0; i17 < size2; i17++) {
                        ncaVar2.getFileLoader().j0(false, 67108864, ((gca) arrayList12.get(i17)).a, true);
                    }
                    ncaVar.getNotificationCenter().k(111, str4);
                    e9bVar.a(str4);
                }
                try {
                    a.b.startService(new Intent(a.b, ImportingService.class));
                    return;
                } catch (Throwable th) {
                    ae4.g(th, true);
                    return;
                }
            case 23:
                nca ncaVar3 = (nca) this.b;
                yba ybaVar = (yba) this.c;
                TLRPC.Document document2 = (TLRPC.Document) this.e;
                a87 a87Var2 = (a87) this.f;
                ybaVar.l = null;
                ybaVar.m.k.attachPath = ((File) this.d).toString();
                if (!document2.thumbs.isEmpty()) {
                    TLRPC.PhotoSize photoSize = document2.thumbs.get(0);
                    if (!(photoSize instanceof TLRPC.TL_photoStrippedSize)) {
                        ybaVar.g = photoSize;
                        ybaVar.h = document2;
                    }
                }
                ArrayList arrayList13 = new ArrayList();
                arrayList13.add(a87Var2.k);
                ncaVar3.getMessagesStorage().k1(arrayList13, false, true, false, 0, false, a87Var2.r1 ? 1 : 0, 0L);
                ybaVar.p = true;
                ncaVar3.L(ybaVar, -1);
                ncaVar3.getNotificationCenter().k(49, ybaVar.m.k);
                return;
            case 24:
                nca ncaVar4 = (nca) this.b;
                File file = (File) this.c;
                gl.d3(new m6a(ncaVar4, ncaVar4.z(file.toString(), null, false), (a87) this.d, file, (yba) this.e, (String) this.f, (byte) 2));
                return;
            case 25:
                i2b i2bVar = (i2b) this.b;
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
                    fg7.s1(i2bVar.a).j4(paymentForm.users, false);
                    pVar3 = new p(paymentForm, tL_inputInvoiceStars, null);
                } else if (tLObject6 instanceof TLRPC.PaymentReceipt) {
                    pVar3 = new p((TLRPC.PaymentReceipt) tLObject6);
                }
                if (pVar3 != null) {
                    pVar3.a1 = new cla(tf2Var, (byte) 10);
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
                i2b i2bVar2 = (i2b) this.b;
                TLRPC.TL_error tL_error12 = (TLRPC.TL_error) this.c;
                xx4 xx4Var = (xx4) this.d;
                TLObject tLObject7 = (TLObject) this.e;
                TLRPC.TL_inputInvoiceStars tL_inputInvoiceStars2 = (TLRPC.TL_inputInvoiceStars) this.f;
                if (tL_error12 != null) {
                    xx4Var.a(Boolean.FALSE, tL_error12.text);
                    return;
                }
                if (tLObject7 instanceof TLRPC.PaymentForm) {
                    TLRPC.PaymentForm paymentForm2 = (TLRPC.PaymentForm) tLObject7;
                    paymentForm2.invoice.recurring = true;
                    fg7.s1(i2bVar2.a).j4(paymentForm2.users, false);
                    pVar2 = new p(paymentForm2, tL_inputInvoiceStars2, null);
                } else if (tLObject7 instanceof TLRPC.PaymentReceipt) {
                    pVar2 = new p((TLRPC.PaymentReceipt) tLObject7);
                }
                if (pVar2 != null) {
                    pVar2.a1 = new cla(xx4Var, (byte) 9);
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
                xx4Var.a(Boolean.FALSE, "UNKNOWN_RESPONSE");
                return;
            case 27:
                ((boolean[]) this.c)[0] = true;
                ((i2b) this.b).Z((String) this.d, (TLRPC.ChatInvite) this.e, new z45((lhc) this.f, (byte) 1));
                return;
            case 28:
                a();
                return;
            default:
                i2b i2bVar3 = (i2b) this.b;
                TLRPC.TL_error tL_error13 = (TLRPC.TL_error) this.c;
                lhc lhcVar = (lhc) this.d;
                TLObject tLObject8 = (TLObject) this.e;
                TLRPC.TL_inputInvoiceStars tL_inputInvoiceStars3 = (TLRPC.TL_inputInvoiceStars) this.f;
                if (tL_error13 != null) {
                    lhcVar.a(Boolean.FALSE, tL_error13.text);
                    return;
                }
                if (tLObject8 instanceof TLRPC.PaymentForm) {
                    TLRPC.PaymentForm paymentForm3 = (TLRPC.PaymentForm) tLObject8;
                    paymentForm3.invoice.recurring = true;
                    fg7.s1(i2bVar3.a).j4(paymentForm3.users, false);
                    pVar = new p(paymentForm3, tL_inputInvoiceStars3, null);
                } else if (tLObject8 instanceof TLRPC.PaymentReceipt) {
                    pVar = new p((TLRPC.PaymentReceipt) tLObject8);
                }
                if (pVar != null) {
                    pVar.a1 = new cla(lhcVar, (byte) 8);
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
                lhcVar.a(Boolean.FALSE, "UNKNOWN_RESPONSE");
                return;
        }
    }

    public it7(ot7 ot7Var, ArrayList arrayList, gl6 gl6Var, ArrayList arrayList2, Collection collection) {
        this.a = (byte) 0;
        this.b = ot7Var;
        this.c = arrayList;
        this.e = gl6Var;
        this.d = arrayList2;
        this.f = collection;
    }

    public it7(r59 r59Var, TLObject tLObject, ArrayList arrayList, TLRPC.TL_messages_sendQuickReplyMessages tL_messages_sendQuickReplyMessages, TLRPC.TL_error tL_error) {
        this.a = (byte) 16;
        this.b = r59Var;
        this.d = tLObject;
        this.c = arrayList;
        this.e = tL_messages_sendQuickReplyMessages;
        this.f = tL_error;
    }

    public it7(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
        this.f = obj5;
    }
}
