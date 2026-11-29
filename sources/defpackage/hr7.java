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
public final class hr7 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;

    public hr7(uu8 uu8Var, String str, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3) {
        this.a = (byte) 14;
        this.b = uu8Var;
        this.e = str;
        this.c = arrayList;
        this.d = arrayList2;
        this.f = arrayList3;
    }

    private final void a() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hr7.a():void");
    }

    @Override
    public final void run() {
        int i;
        int i2;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        ArrayList arrayList;
        long j;
        TLRPC.MessageMedia messageMedia;
        TLRPC.Document document;
        kfb kfbVar;
        int i3;
        of8 of8Var;
        String str;
        wqb wqbVar;
        String y;
        float f;
        long j2 = 0;
        TLRPC.TL_documentAttributeVideo tL_documentAttributeVideo = null;
        p pVar = null;
        p pVar2 = null;
        p pVar3 = null;
        switch (this.a) {
            case 0:
                ((nr7) this.b).C((ArrayList) this.c, (zj6) this.e, (ArrayList) this.d, (Collection) this.f);
                return;
            case 1:
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
                c97 c97Var = (c97) this.d;
                do4 do4Var = (do4) this.e;
                TL_account.verifyEmail verifyemail = (TL_account.verifyEmail) this.f;
                j38 j38Var = ((u28) this.b).a;
                if (tL_error != null) {
                    i = ((e) j38Var).currentAccount;
                    jk.c0(i, tL_error, j38Var, verifyemail, new Object[0]);
                    do4Var.b0(null, null);
                    return;
                }
                j38Var.C1.c(j38Var.F, (String) j38Var.t1.get("email"), null, null, null, null, null, null, null, null, c97Var, do4Var);
                return;
            case 2:
                f38 f38Var = (f38) this.b;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.c;
                Bundle bundle = (Bundle) this.d;
                TLObject tLObject = (TLObject) this.e;
                TLRPC.TL_auth_resendCode tL_auth_resendCode = (TLRPC.TL_auth_resendCode) this.f;
                f38Var.K = false;
                j38 j38Var2 = f38Var.R;
                if (tL_error2 != null) {
                    i2 = ((e) j38Var2).currentAccount;
                    ie c0 = jk.c0(i2, tL_error2, j38Var2, tL_auth_resendCode, new Object[0]);
                    if (c0 != null && tL_error2.text.contains("PHONE_CODE_EXPIRED")) {
                        c0.n0 = new b38(f38Var, (byte) 1);
                    }
                } else {
                    j38Var2.e1(bundle, (TLRPC.TL_auth_sentCode) tLObject, true);
                }
                j38Var2.A1();
                return;
            case 3:
                ((p) this.b).n0((TLRPC.TL_error) this.c, (TLObject) this.d, (String) this.e, (TL_account.getPassword) this.f);
                return;
            case 4:
                x88 x88Var = (x88) this.b;
                wbb wbbVar = (wbb) this.c;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.d;
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) this.e;
                ucb ucbVar = (ucb) this.f;
                c88 c88Var = x88Var.S0;
                f73 f73Var = x88Var.r0;
                if (wbbVar != null) {
                    wbbVar.run();
                }
                if (tL_error3 != null && !"STORY_NOT_MODIFIED".equals(tL_error3.text)) {
                    ht2.v(null, 2131743502, new d41(c88Var, f73Var), 2131624012, 36);
                    z4 = false;
                } else {
                    storyItem.parsedPrivacy = ucbVar;
                    ArrayList arrayList2 = ucbVar.b;
                    int i4 = ucbVar.a;
                    ArrayList arrayList3 = ucbVar.c;
                    ArrayList<TLRPC.PrivacyRule> arrayList4 = new ArrayList<>();
                    int i5 = 0;
                    while (i5 < arrayList2.size()) {
                        TLRPC.InputPrivacyRule inputPrivacyRule = (TLRPC.InputPrivacyRule) arrayList2.get(i5);
                        if (inputPrivacyRule instanceof TLRPC.TL_inputPrivacyValueAllowAll) {
                            arrayList4.add(new TLRPC.TL_privacyValueAllowAll());
                        } else if (inputPrivacyRule instanceof TLRPC.TL_inputPrivacyValueAllowCloseFriends) {
                            arrayList4.add(new TLRPC.TL_privacyValueAllowCloseFriends());
                        } else if (inputPrivacyRule instanceof TLRPC.TL_inputPrivacyValueAllowContacts) {
                            arrayList4.add(new TLRPC.TL_privacyValueAllowContacts());
                        } else {
                            if (inputPrivacyRule instanceof TLRPC.TL_inputPrivacyValueDisallowUsers) {
                                TLRPC.TL_inputPrivacyValueDisallowUsers tL_inputPrivacyValueDisallowUsers = (TLRPC.TL_inputPrivacyValueDisallowUsers) inputPrivacyRule;
                                TLRPC.TL_privacyValueDisallowUsers tL_privacyValueDisallowUsers = new TLRPC.TL_privacyValueDisallowUsers();
                                int i6 = 0;
                                while (i6 < tL_inputPrivacyValueDisallowUsers.users.size()) {
                                    i6 = m2f.c(i6, 1, tL_inputPrivacyValueDisallowUsers.users.get(i6).user_id, tL_privacyValueDisallowUsers.users);
                                    tL_inputPrivacyValueDisallowUsers = tL_inputPrivacyValueDisallowUsers;
                                    arrayList3 = arrayList3;
                                }
                                arrayList = arrayList3;
                                arrayList4.add(tL_privacyValueDisallowUsers);
                            } else {
                                arrayList = arrayList3;
                                if (inputPrivacyRule instanceof TLRPC.TL_inputPrivacyValueAllowUsers) {
                                    TLRPC.TL_inputPrivacyValueAllowUsers tL_inputPrivacyValueAllowUsers = (TLRPC.TL_inputPrivacyValueAllowUsers) inputPrivacyRule;
                                    TLRPC.TL_privacyValueAllowUsers tL_privacyValueAllowUsers = new TLRPC.TL_privacyValueAllowUsers();
                                    for (int i7 = 0; i7 < tL_inputPrivacyValueAllowUsers.users.size(); i7 = m2f.c(i7, 1, tL_inputPrivacyValueAllowUsers.users.get(i7).user_id, tL_privacyValueAllowUsers.users)) {
                                    }
                                    arrayList4.add(tL_privacyValueAllowUsers);
                                }
                            }
                            i5++;
                            arrayList3 = arrayList;
                        }
                        arrayList = arrayList3;
                        i5++;
                        arrayList3 = arrayList;
                    }
                    ArrayList arrayList5 = arrayList3;
                    storyItem.privacy = arrayList4;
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
                    ye7.t1(x88Var.s2).P1().s0(storyItem.dialogId, storyItem, true);
                    x88Var.R3 = true;
                    if (i4 == 4) {
                        new d41(c88Var, f73Var).Q(2131623990, 36, nd6.N0("StorySharedToEveryone")).j();
                    } else if (i4 == 1) {
                        new d41(c88Var, f73Var).Q(2131623990, 36, nd6.N0("StorySharedToCloseFriends")).j();
                    } else if (i4 == 2) {
                        if (arrayList5.isEmpty()) {
                            new d41(c88Var, f73Var).Q(2131623990, 36, nd6.N0("StorySharedToAllContacts")).j();
                        } else {
                            new d41(c88Var, f73Var).Q(2131623990, 36, nd6.G(arrayList5.size(), "StorySharedToAllContactsExcluded", new Object[0])).j();
                        }
                    } else if (i4 == 3) {
                        HashSet hashSet = new HashSet();
                        hashSet.addAll(arrayList5);
                        for (ArrayList arrayList6 : ucbVar.d.values()) {
                            hashSet.addAll(arrayList6);
                        }
                        z4 = false;
                        new d41(c88Var, f73Var).Q(2131623990, 36, nd6.G(hashSet.size(), "StorySharedToContacts", new Object[0])).j();
                    }
                    z4 = false;
                }
                x88Var.c1(z4);
                return;
            case 5:
                xh3 xh3Var = (xh3) this.b;
                yh3 yh3Var = (yh3) this.c;
                Long l = (Long) this.d;
                seb sebVar = (seb) this.e;
                Runnable runnable = (Runnable) this.f;
                if (xh3Var == null) {
                    xh3Var = yh3Var.e(l.longValue());
                }
                sebVar.Y(neb.c(xh3Var));
                runnable.run();
                return;
            case 6:
                r88 r88Var = (r88) this.b;
                TL_stories.StoryItem storyItem2 = (TL_stories.StoryItem) this.d;
                lfb lfbVar = (lfb) this.e;
                v88 v88Var = (v88) this.f;
                seb D = seb.D((Activity) this.c, r88Var.x.s2);
                c40 c40Var = r88Var.x.C2;
                if (c40Var != null && (kfbVar = (kfb) c40Var.c) != null) {
                    j = kfbVar.currentPosition;
                } else {
                    j = 0;
                }
                zab n = zab.n(r88Var.x.E1.f(), r88Var.x.E1.a);
                x88 x88Var2 = r88Var.x;
                n.e = x88Var2.r1;
                TL_stories.StoryItem storyItem3 = x88Var2.E1.a;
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
                n.e0 = j2;
                zab g = n.g();
                g.b0 = true;
                x88 x88Var3 = r88Var.x;
                TL_stories.StoryItem storyItem4 = x88Var3.E1.a;
                g.c0 = storyItem4.media.document;
                g.d0 = new e88(r88Var, storyItem4, storyItem2, (byte) 1);
                if (x88Var3.A0()) {
                    x88 x88Var4 = r88Var.x;
                    g.J0 = x88Var4.r1;
                    g.L0 = ye7.o5(x88Var4.E1.a.media);
                    s8b s8bVar = lfbVar.O0;
                    if (s8bVar instanceof m8b) {
                        g.K0 = ((m8b) s8bVar).E;
                    }
                }
                D.S(neb.d(lfbVar), g, j);
                D.R = new i88(r88Var, (byte) 1);
                D.S = new j88(r88Var, v88Var, (byte) 0);
                return;
            case 7:
                ClippingImageView[] clippingImageViewArr = (ClippingImageView[]) this.c;
                List list = (List) this.d;
                Integer num = (Integer) this.e;
                of8 of8Var2 = (of8) this.f;
                PhotoViewer photoViewer = ((v) this.b).r;
                photoViewer.o4 = null;
                kf8 kf8Var = photoViewer.f0;
                if (kf8Var != null && photoViewer.h0 != null) {
                    kf8Var.setLayerType(0, null);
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
                    pf8 pf8Var = photoViewer.p4;
                    if (pf8Var != null) {
                        pf8Var.a.v0(true, true);
                    }
                    pf8 pf8Var2 = photoViewer.q4;
                    if (pf8Var2 != null && !pf8Var2.s) {
                        pf8Var2.a.v0(false, true);
                    }
                    if (list != null && (i3 = photoViewer.d2) != 3 && i3 != 1 && ((of8Var = photoViewer.d) == null || !of8Var.P())) {
                        photoViewer.W0();
                    }
                    mic micVar = photoViewer.G2;
                    if (micVar != null && micVar.c0() && photoViewer.s1 && !photoViewer.g7.isEmpty()) {
                        photoViewer.B1(photoViewer.G2.S());
                        photoViewer.q1(true);
                    }
                    if (photoViewer.s4) {
                        photoViewer.G0(num.intValue());
                    }
                    if (of8Var2 != null) {
                        of8Var2.e();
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
                    privacyControlActivity.B0();
                }
                privacyControlActivity.getNotificationCenter().k(48, new Object[0]);
                return;
            case 9:
                TLRPC.UserFull userFull = (TLRPC.UserFull) this.d;
                TL_account.TL_birthday tL_birthday = (TL_account.TL_birthday) this.e;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) this.f;
                PrivacyControlActivity privacyControlActivity2 = ((zp8) this.b).d;
                if (((TLObject) this.c) instanceof TLRPC.TL_boolTrue) {
                    v31 Q = d41.b0(privacyControlActivity2).Q(2131623990, 36, nd6.M0(2131746553, null));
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
                    privacyControlActivity2.getMessagesStorage().l2(userFull, false);
                }
                if (tL_error5 != null && (str = tL_error5.text) != null && str.startsWith("FLOOD_WAIT_")) {
                    if (privacyControlActivity2.getParentActivity() != null) {
                        Activity parentActivity = privacyControlActivity2.getParentActivity();
                        wqbVar = ((e) privacyControlActivity2).resourceProvider;
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, wqbVar, parentActivity);
                        alertDialog$Builder.a.S = nd6.M0(2131746549, null);
                        alertDialog$Builder.a.U = nd6.M0(2131746550, null);
                        alertDialog$Builder.j(nd6.M0(2131747526, null), null);
                        privacyControlActivity2.showDialog(alertDialog$Builder.a);
                        return;
                    }
                    return;
                }
                ht2.v(null, 2131743502, d41.b0(privacyControlActivity2), 2131624012, 36);
                return;
            case 10:
                ProfileActivity profileActivity = (ProfileActivity) this.b;
                TLRPC.ChatParticipant chatParticipant = (TLRPC.ChatParticipant) this.d;
                TLRPC.User user = (TLRPC.User) this.e;
                rr8 rr8Var = (rr8) this.f;
                RectF rectF = ProfileActivity.e7;
                if (!(((TLRPC.ChannelParticipant) this.c) instanceof TLRPC.TL_channelParticipantAdmin) && !(chatParticipant instanceof TLRPC.TL_chatParticipantAdmin)) {
                    rr8Var.a(1);
                    return;
                }
                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, profileActivity.A0, profileActivity.getParentActivity());
                alertDialog$Builder2.a.S = nd6.M0(2131689472, null);
                alertDialog$Builder2.a.U = nd6.a0(null, null, 2131754343, rw2.m(0, user.first_name, user.last_name));
                alertDialog$Builder2.j(nd6.M0(2131747526, null), new ez7(rr8Var, (byte) 21));
                alertDialog$Builder2.g(nd6.M0(2131752538, null), null);
                profileActivity.showDialog(alertDialog$Builder2.a);
                return;
            case 11:
                ProfileActivity profileActivity2 = (ProfileActivity) this.b;
                TLObject tLObject2 = (TLObject) this.c;
                TLRPC.TL_username tL_username = (TLRPC.TL_username) this.d;
                jt8 jt8Var = (jt8) this.e;
                TLRPC.TL_error tL_error6 = (TLRPC.TL_error) this.f;
                RectF rectF2 = ProfileActivity.e7;
                if (tLObject2 instanceof TL_fragment.TL_collectibleInfo) {
                    TL_fragment.TL_collectibleInfo tL_collectibleInfo = (TL_fragment.TL_collectibleInfo) tLObject2;
                    if (profileActivity2.e1 != 0) {
                        profileActivity2.getMessagesController().Y1(Long.valueOf(profileActivity2.e1));
                    } else {
                        profileActivity2.getMessagesController().N0(Long.valueOf(profileActivity2.f1));
                    }
                    String str2 = "@" + tL_username.username;
                    String format = nd6.D0().n0().format(new Date(tL_collectibleInfo.purchase_date * 1000));
                    String e = dj0.h().e(tL_collectibleInfo.crypto_amount, tL_collectibleInfo.crypto_currency);
                    String e2 = dj0.h().e(tL_collectibleInfo.amount, tL_collectibleInfo.currency);
                    d41 d41Var = new d41(jt8Var.w1, profileActivity2.A0);
                    if (TextUtils.isEmpty(e2)) {
                        y = "";
                    } else {
                        y = te4.y("(", e2, ")");
                    }
                    v31 w = d41Var.w(2131231185, hm.X3(hm.S2(nd6.a0(null, null, 2131750448, str2, format, e, y)), new lr8(profileActivity2, tL_collectibleInfo, (byte) 5)));
                    qx5 qx5Var = new qx5(profileActivity2, tL_collectibleInfo, (byte) 26);
                    z21 z21Var = w.e;
                    if (z21Var != null) {
                        z21Var.setOnClickListener(qx5Var);
                    }
                    w.k(false);
                    return;
                }
                d41.e0(tL_error6);
                return;
            case 12:
                ProfileActivity profileActivity3 = (ProfileActivity) this.b;
                TLObject tLObject3 = (TLObject) this.c;
                String str3 = (String) this.d;
                TLRPC.User user2 = (TLRPC.User) this.e;
                TLRPC.TL_error tL_error7 = (TLRPC.TL_error) this.f;
                RectF rectF3 = ProfileActivity.e7;
                if (tLObject3 instanceof TL_fragment.TL_collectibleInfo) {
                    ds4.a(profileActivity3.getParentActivity(), 1, str3, user2, (TL_fragment.TL_collectibleInfo) tLObject3, profileActivity3.A0);
                    return;
                } else {
                    d41.e0(tL_error7);
                    return;
                }
            case 13:
                RectF rectF4 = ProfileActivity.e7;
                ((ProfileActivity) this.b).F2((TLObject) this.c, (TLRPC.UserFull) this.d, (TL_account.TL_birthday) this.e, (TLRPC.TL_error) this.f);
                return;
            case 14:
                uu8 uu8Var = (uu8) this.b;
                ArrayList arrayList7 = (ArrayList) this.c;
                ArrayList arrayList8 = (ArrayList) this.d;
                ArrayList arrayList9 = (ArrayList) this.f;
                e eVar = uu8Var.e;
                if (((String) this.e).equals(uu8Var.E)) {
                    if (!uu8Var.x && (eVar instanceof ProfileActivity)) {
                        try {
                            ((ProfileActivity) eVar).P.b.getImageReceiver().w0(false);
                            ((ProfileActivity) eVar).P.d.setText(nd6.M0(2131745172, null));
                        } catch (Exception e3) {
                            fd4.g(e3, true);
                        }
                    }
                    uu8Var.x = true;
                    uu8Var.r = arrayList7;
                    uu8Var.s = arrayList8;
                    uu8Var.n = arrayList9;
                    uu8Var.f();
                    if (eVar instanceof ProfileActivity) {
                        try {
                            ((ProfileActivity) eVar).P.b.getImageReceiver().w0(false);
                            return;
                        } catch (Exception e4) {
                            fd4.g(e4, true);
                            return;
                        }
                    }
                    return;
                }
                return;
            case 15:
                q39 q39Var = (q39) this.b;
                p39 p39Var = (p39) this.e;
                s67 s67Var = (s67) this.f;
                int i11 = q39Var.a;
                ye7.t1(i11).k4((ArrayList) this.c, true);
                ye7.t1(i11).d4((ArrayList) this.d, true);
                p39Var.e = s67Var;
                if (s67Var != null) {
                    s67Var.l(p39Var.a, p39Var.b);
                }
                q39Var.l();
                op7.f(i11).k(122, new Object[0]);
                return;
            case 16:
                q39 q39Var2 = (q39) this.b;
                TLObject tLObject4 = (TLObject) this.d;
                ArrayList<Integer> arrayList10 = (ArrayList) this.c;
                TLRPC.TL_messages_sendQuickReplyMessages tL_messages_sendQuickReplyMessages = (TLRPC.TL_messages_sendQuickReplyMessages) this.e;
                TLRPC.TL_error tL_error8 = (TLRPC.TL_error) this.f;
                if (tLObject4 instanceof TLRPC.TL_messages_messages) {
                    ArrayList<TLRPC.Message> arrayList11 = ((TLRPC.TL_messages_messages) tLObject4).messages;
                    arrayList10.clear();
                    int size = arrayList11.size();
                    int i12 = 0;
                    while (i12 < size) {
                        TLRPC.Message message = arrayList11.get(i12);
                        i12++;
                        arrayList10.add(Integer.valueOf(message.id));
                    }
                    tL_messages_sendQuickReplyMessages.id = arrayList10;
                    for (int i13 = 0; i13 < arrayList10.size(); i13++) {
                        tL_messages_sendQuickReplyMessages.random_id.add(Long.valueOf(Utilities.b.nextLong()));
                    }
                    ConnectionsManager.getInstance(q39Var2.a).sendRequest(tL_messages_sendQuickReplyMessages, null);
                    return;
                }
                fd4.d("received " + tLObject4 + " " + tL_error8 + " on getQuickReplyMessages when trying to send quick reply");
                return;
            case 17:
                q39 q39Var3 = (q39) this.b;
                Runnable runnable2 = (Runnable) this.f;
                q39Var3.e = false;
                int i14 = q39Var3.a;
                ye7.t1(i14).k4((ArrayList) this.c, true);
                ye7.t1(i14).d4((ArrayList) this.d, true);
                ArrayList arrayList12 = q39Var3.b;
                arrayList12.clear();
                arrayList12.addAll((ArrayList) this.e);
                if (runnable2 != null) {
                    runnable2.run();
                } else {
                    q39Var3.i(null, false);
                }
                op7.f(i14).k(122, new Object[0]);
                return;
            case 18:
                ((g4a) this.b).o((View) this.c, Long.valueOf(((hn) this.d).documentId), (TLRPC.Document) this.e, ((p3a) this.f).w, null);
                return;
            case 19:
                u4a u4aVar = (u4a) this.b;
                TLRPC.TL_error tL_error9 = (TLRPC.TL_error) this.c;
                TLObject tLObject5 = (TLObject) this.d;
                TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) this.e;
                TLRPC.User user3 = (TLRPC.User) this.f;
                if (tL_error9 == null) {
                    TL_account.Password password = (TL_account.Password) tLObject5;
                    twoStepVerificationActivity.J = password;
                    TwoStepVerificationActivity.f0(password);
                    u4aVar.Z0(user3, twoStepVerificationActivity.e0(), twoStepVerificationActivity);
                    return;
                }
                return;
            case 20:
                t59 t59Var = (t59) this.e;
                ArrayList arrayList13 = new ArrayList();
                arrayList13.add((TLRPC.User) this.c);
                r6a r6aVar = ((d6a) this.b).b;
                rw2.r(r6aVar.w).i(arrayList13, false);
                new d41(r6aVar, r6aVar.s).Q(2131624050, 36, nd6.a0(null, null, 2131751399, (String) this.d)).j();
                if (r6aVar.b((TL_stories.StoryView) this.f)) {
                    f = 1.0f;
                } else {
                    f = 0.5f;
                }
                t59Var.a(true, f);
                return;
            case 21:
                s7a s7aVar = (s7a) this.b;
                TLRPC.TL_inputStorePaymentGiftPremium tL_inputStorePaymentGiftPremium = (TLRPC.TL_inputStorePaymentGiftPremium) this.d;
                TLRPC.TL_error tL_error10 = (TLRPC.TL_error) this.e;
                TLRPC.TL_payments_canPurchaseStore tL_payments_canPurchaseStore = (TLRPC.TL_payments_canPurchaseStore) this.f;
                int i15 = s7aVar.T1;
                e eVar2 = s7aVar.r1;
                if (((TLObject) this.c) instanceof TLRPC.TL_boolTrue) {
                    dj0 h = dj0.h();
                    Activity parentActivity2 = eVar2.getParentActivity();
                    k5 a = k5.a(i15);
                    si2 si2Var = new si2((byte) 9, false);
                    si2Var.T(s7aVar.Z1.h);
                    h.k(parentActivity2, a, tL_inputStorePaymentGiftPremium, Collections.singletonList(si2Var.u()));
                    return;
                } else if (tL_error10 != null) {
                    jk.c0(i15, tL_error10, eVar2, tL_payments_canPurchaseStore, new Object[0]);
                    return;
                } else {
                    return;
                }
            case 22:
                jaa jaaVar = (jaa) this.b;
                eaa eaaVar = (eaa) this.c;
                HashMap hashMap = (HashMap) this.d;
                String str4 = (String) this.e;
                a7b a7bVar = (a7b) this.f;
                if (((caa) eaaVar.d.get(0)).f != null) {
                    eaaVar.b();
                } else {
                    jaaVar.F.putAll(hashMap);
                    jaaVar.G.put(str4, eaaVar);
                    jaa jaaVar2 = eaaVar.o;
                    jaaVar2.getNotificationCenter().k(112, eaaVar.e);
                    eaaVar.l = SystemClock.elapsedRealtime();
                    ArrayList arrayList14 = eaaVar.d;
                    int size2 = arrayList14.size();
                    for (int i16 = 0; i16 < size2; i16++) {
                        jaaVar2.getFileLoader().h0(false, 67108864, ((caa) arrayList14.get(i16)).a, true);
                    }
                    jaaVar.getNotificationCenter().k(111, str4);
                    a7bVar.a(str4);
                }
                try {
                    a.b.startService(new Intent(a.b, ImportingService.class));
                    return;
                } catch (Throwable th) {
                    fd4.g(th, true);
                    return;
                }
            case 23:
                jaa jaaVar3 = (jaa) this.b;
                v9a v9aVar = (v9a) this.c;
                TLRPC.Document document2 = (TLRPC.Document) this.e;
                s67 s67Var2 = (s67) this.f;
                v9aVar.l = null;
                v9aVar.m.k.attachPath = ((File) this.d).toString();
                if (!document2.thumbs.isEmpty()) {
                    TLRPC.PhotoSize photoSize = document2.thumbs.get(0);
                    if (!(photoSize instanceof TLRPC.TL_photoStrippedSize)) {
                        v9aVar.g = photoSize;
                        v9aVar.h = document2;
                    }
                }
                ArrayList arrayList15 = new ArrayList();
                arrayList15.add(s67Var2.k);
                jaaVar3.getMessagesStorage().k1(arrayList15, false, true, false, 0, false, s67Var2.r1 ? 1 : 0, 0L);
                v9aVar.p = true;
                jaaVar3.L(v9aVar, -1);
                jaaVar3.getNotificationCenter().k(49, v9aVar.m.k);
                return;
            case 24:
                jaa jaaVar4 = (jaa) this.b;
                File file = (File) this.c;
                hm.c3(new cb7(jaaVar4, jaaVar4.z(file.toString(), null, false), (s67) this.d, file, (v9a) this.e, (String) this.f));
                return;
            case 25:
                e0b e0bVar = (e0b) this.b;
                TLRPC.TL_error tL_error11 = (TLRPC.TL_error) this.c;
                wf2 wf2Var = (wf2) this.d;
                TLObject tLObject6 = (TLObject) this.e;
                TLRPC.TL_inputInvoiceStars tL_inputInvoiceStars = (TLRPC.TL_inputInvoiceStars) this.f;
                if (tL_error11 != null) {
                    wf2Var.a(Boolean.FALSE, tL_error11.text);
                    return;
                }
                if (tLObject6 instanceof TLRPC.PaymentForm) {
                    TLRPC.PaymentForm paymentForm = (TLRPC.PaymentForm) tLObject6;
                    paymentForm.invoice.recurring = true;
                    ye7.t1(e0bVar.a).k4(paymentForm.users, false);
                    pVar3 = new p(paymentForm, tL_inputInvoiceStars, null);
                } else if (tLObject6 instanceof TLRPC.PaymentReceipt) {
                    pVar3 = new p((TLRPC.PaymentReceipt) tLObject6);
                }
                if (pVar3 != null) {
                    pVar3.a1 = new eha(wf2Var, (byte) 12);
                    e Q2 = LaunchActivity.Q();
                    if (Q2 != 0) {
                        if (hm.s1(Q2)) {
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
                wf2Var.a(Boolean.FALSE, "UNKNOWN_RESPONSE");
                return;
            case 26:
                e0b e0bVar2 = (e0b) this.b;
                TLRPC.TL_error tL_error12 = (TLRPC.TL_error) this.c;
                ax4 ax4Var = (ax4) this.d;
                TLObject tLObject7 = (TLObject) this.e;
                TLRPC.TL_inputInvoiceStars tL_inputInvoiceStars2 = (TLRPC.TL_inputInvoiceStars) this.f;
                if (tL_error12 != null) {
                    ax4Var.a(Boolean.FALSE, tL_error12.text);
                    return;
                }
                if (tLObject7 instanceof TLRPC.PaymentForm) {
                    TLRPC.PaymentForm paymentForm2 = (TLRPC.PaymentForm) tLObject7;
                    paymentForm2.invoice.recurring = true;
                    ye7.t1(e0bVar2.a).k4(paymentForm2.users, false);
                    pVar2 = new p(paymentForm2, tL_inputInvoiceStars2, null);
                } else if (tLObject7 instanceof TLRPC.PaymentReceipt) {
                    pVar2 = new p((TLRPC.PaymentReceipt) tLObject7);
                }
                if (pVar2 != null) {
                    pVar2.a1 = new eha(ax4Var, (byte) 11);
                    e Q3 = LaunchActivity.Q();
                    if (Q3 != 0) {
                        if (hm.s1(Q3)) {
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
                ax4Var.a(Boolean.FALSE, "UNKNOWN_RESPONSE");
                return;
            case 27:
                ((boolean[]) this.c)[0] = true;
                ((e0b) this.b).Z((String) this.d, (TLRPC.ChatInvite) this.e, new b45((kfc) this.f, (byte) 1));
                return;
            case 28:
                a();
                return;
            default:
                e0b e0bVar3 = (e0b) this.b;
                TLRPC.TL_error tL_error13 = (TLRPC.TL_error) this.c;
                kfc kfcVar = (kfc) this.d;
                TLObject tLObject8 = (TLObject) this.e;
                TLRPC.TL_inputInvoiceStars tL_inputInvoiceStars3 = (TLRPC.TL_inputInvoiceStars) this.f;
                if (tL_error13 != null) {
                    kfcVar.a(Boolean.FALSE, tL_error13.text);
                    return;
                }
                if (tLObject8 instanceof TLRPC.PaymentForm) {
                    TLRPC.PaymentForm paymentForm3 = (TLRPC.PaymentForm) tLObject8;
                    paymentForm3.invoice.recurring = true;
                    ye7.t1(e0bVar3.a).k4(paymentForm3.users, false);
                    pVar = new p(paymentForm3, tL_inputInvoiceStars3, null);
                } else if (tLObject8 instanceof TLRPC.PaymentReceipt) {
                    pVar = new p((TLRPC.PaymentReceipt) tLObject8);
                }
                if (pVar != null) {
                    pVar.a1 = new eha(kfcVar, (byte) 10);
                    e Q4 = LaunchActivity.Q();
                    if (Q4 != 0) {
                        if (hm.s1(Q4)) {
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
                kfcVar.a(Boolean.FALSE, "UNKNOWN_RESPONSE");
                return;
        }
    }

    public hr7(nr7 nr7Var, ArrayList arrayList, zj6 zj6Var, ArrayList arrayList2, Collection collection) {
        this.a = (byte) 0;
        this.b = nr7Var;
        this.c = arrayList;
        this.e = zj6Var;
        this.d = arrayList2;
        this.f = collection;
    }

    public hr7(q39 q39Var, TLObject tLObject, ArrayList arrayList, TLRPC.TL_messages_sendQuickReplyMessages tL_messages_sendQuickReplyMessages, TLRPC.TL_error tL_error) {
        this.a = (byte) 16;
        this.b = q39Var;
        this.d = tLObject;
        this.c = arrayList;
        this.e = tL_messages_sendQuickReplyMessages;
        this.f = tL_error;
    }

    public hr7(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
        this.f = obj5;
    }
}
