package defpackage;

import android.app.Activity;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import j$.util.concurrent.ConcurrentHashMap;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.CountDownLatch;
import java.util.regex.Pattern;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.tgnet.tl.TL_update;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.TwoStepVerificationActivity;
public final class eb5 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;

    public eb5(qb5 qb5Var, o61 o61Var, int[] iArr, o61 o61Var2) {
        this.a = (byte) 0;
        this.b = qb5Var;
        this.c = o61Var;
        this.e = iArr;
        this.d = o61Var2;
    }

    private final void a() {
        byte[] bArr = (byte[]) this.d;
        xa7 xa7Var = (xa7) this.e;
        ConcurrentHashMap concurrentHashMap = MediaController.J1;
        xa7 xa7Var2 = (xa7) ((MediaController) this.b).d0.remove((String) this.c);
        if (xa7Var2 != null) {
            int i = xa7Var2.K1;
            if (bArr != null && xa7Var2.F0() != null) {
                int i2 = 0;
                while (true) {
                    if (i2 >= xa7Var2.F0().attributes.size()) {
                        break;
                    }
                    TLRPC.DocumentAttribute documentAttribute = xa7Var2.F0().attributes.get(i2);
                    if (documentAttribute instanceof TLRPC.TL_documentAttributeAudio) {
                        documentAttribute.waveform = bArr;
                        documentAttribute.flags |= 4;
                        break;
                    }
                    i2++;
                }
                TLRPC.TL_messages_messages tL_messages_messages = new TLRPC.TL_messages_messages();
                tL_messages_messages.messages.add(xa7Var2.k);
                wl7.a0(i).k1(-1, 0, xa7Var.r1 ? 1 : 0, xa7.B0(xa7Var2.k), 0L, tL_messages_messages, false);
                ov7.f(i).k(ov7.o0, Long.valueOf(xa7.B0(xa7Var2.k)), go4.t(xa7Var2));
            }
        }
    }

    private final void b() {
        my6 my6Var = (my6) this.b;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
        TLObject tLObject = (TLObject) this.d;
        SharedPreferences sharedPreferences = (SharedPreferences) this.e;
        ArrayList arrayList = my6Var.H1;
        if (tL_error == null && (tLObject instanceof TLRPC.TL_messages_reactions)) {
            TLRPC.TL_messages_reactions tL_messages_reactions = (TLRPC.TL_messages_reactions) tLObject;
            arrayList.clear();
            arrayList.addAll(tL_messages_reactions.reactions);
            my6.W1(sharedPreferences, tL_messages_reactions.hash, tL_messages_reactions.reactions);
            my6Var.getNotificationCenter().k(ov7.k3, 0L);
        }
        my6Var.K1 = false;
    }

    private final void c() {
        ((my6) this.b).d1(5, true, false, false, new rd((boolean[]) this.c, (ArrayList[]) this.d, (gx6) this.e, (byte) 27));
    }

    private final void d() {
        my6 my6Var = (my6) this.b;
        String[] strArr = (String[]) this.c;
        jy6 jy6Var = (jy6) this.d;
        ArrayList arrayList = (ArrayList) this.e;
        for (String str : strArr) {
            if (my6Var.C1.get(str) != null) {
                return;
            }
        }
        jy6Var.i(null, arrayList);
    }

    @Override
    public final void run() {
        int i;
        boolean z;
        boolean z2;
        long j;
        TLRPC.VideoSize videoSize;
        int i2;
        ro6 ro6Var;
        ArrayList arrayList;
        boolean z3;
        ro6 ro6Var2;
        String a0;
        int i3;
        byte[] bArr;
        int i4;
        String G;
        int i5;
        boolean z4 = true;
        switch (this.a) {
            case 0:
                qb5 qb5Var = (qb5) this.b;
                o61 o61Var = (o61) this.c;
                int[] iArr = (int[]) this.e;
                o61 o61Var2 = (o61) this.d;
                boolean a = qb5Var.a();
                if (iArr[0] == 2) {
                    i = 2131742461;
                } else {
                    i = 2131742721;
                }
                o61Var.setText(fi6.M0(i, null));
                if (!a && !qb5Var.d) {
                    int i6 = iArr[0];
                    z = true;
                    if (i6 == 1 || i6 == 2) {
                        z2 = true;
                        o61Var.setEnabled(z2);
                        o61Var2.setEnabled((!a || qb5Var.d) ? false : false);
                        return;
                    }
                } else {
                    z = true;
                }
                z2 = false;
                o61Var.setEnabled(z2);
                if (a) {
                }
                o61Var2.setEnabled((!a || qb5Var.d) ? false : false);
                return;
            case 1:
                sf5 sf5Var = (sf5) this.b;
                TLRPC.Chat chat = (TLRPC.Chat) this.c;
                TLRPC.InputPeer inputPeer = (TLRPC.InputPeer) this.d;
                TL_update.TL_updateGroupCall tL_updateGroupCall = (TL_update.TL_updateGroupCall) this.e;
                k5 k5Var = sf5Var.j1;
                ze2 ze2Var = new ze2();
                sf5Var.P2 = ze2Var;
                ze2Var.b = new TLRPC.TL_groupCall();
                ze2 ze2Var2 = sf5Var.P2;
                TLRPC.GroupCall groupCall = ze2Var2.b;
                groupCall.participants_count = 0;
                groupCall.version = 1;
                groupCall.can_start_video = true;
                groupCall.can_change_join_muted = true;
                if (chat == null) {
                    j = 0;
                } else {
                    j = chat.id;
                }
                ze2Var2.c = j;
                groupCall.schedule_date = sf5Var.Y3;
                groupCall.flags |= 128;
                ze2Var2.C = k5Var;
                ze2Var2.y(inputPeer);
                ze2 ze2Var3 = sf5Var.P2;
                TLRPC.GroupCall groupCall2 = ze2Var3.b;
                TLRPC.GroupCall groupCall3 = tL_updateGroupCall.call;
                groupCall2.access_hash = groupCall3.access_hash;
                groupCall2.id = groupCall3.id;
                ze2Var3.f();
                yf5 yf5Var = sf5Var.d4;
                ze2 ze2Var4 = sf5Var.P2;
                yf5Var.c = ze2Var4;
                sf5Var.P3.setGroupCall(ze2Var4);
                ai5 ai5Var = sf5Var.c4;
                ze2 ze2Var5 = sf5Var.P2;
                ai5Var.c = ze2Var5;
                sf5Var.R1.I0(k5Var.a, ze2Var5.h(false));
                ij7 s1 = ij7.s1(k5Var.a);
                ze2 ze2Var6 = sf5Var.P2;
                s1.i4(ze2Var6.c, ze2Var6);
                return;
            case 2:
                sf5 sf5Var2 = (sf5) this.b;
                ze2 ze2Var7 = (ze2) this.d;
                String str = (String) this.e;
                sf5Var2.getClass();
                TL_account.getRequirementsToContact getrequirementstocontact = new TL_account.getRequirementsToContact();
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                ArrayList arrayList4 = new ArrayList();
                Iterator it = ((HashSet) this.c).iterator();
                while (it.hasNext()) {
                    Long l = (Long) it.next();
                    long longValue = l.longValue();
                    if (ze2Var7 != null) {
                        ze2Var7.u(longValue);
                    }
                    arrayList2.add(ij7.s1(sf5Var2.a).X1(l));
                    ArrayList<TLRPC.InputUser> arrayList5 = getrequirementstocontact.id;
                    ij7 s12 = ij7.s1(sf5Var2.a);
                    arrayList5.add(s12.q1(s12.X1(l)));
                }
                j25 j25Var = new j25(sf5Var2, arrayList2, arrayList3, arrayList4, str, (byte) 6);
                if (wkc.h(sf5Var2.a).p()) {
                    j25Var.run();
                    return;
                } else {
                    ConnectionsManager.getInstance(sf5Var2.a).sendRequest(getrequirementstocontact, new uc5(arrayList2, arrayList3, j25Var, (byte) 0));
                    return;
                }
            case 3:
                TLObject tLObject = (TLObject) this.b;
                ArrayList arrayList6 = (ArrayList) this.c;
                ArrayList arrayList7 = (ArrayList) this.d;
                j25 j25Var2 = (j25) this.e;
                if (tLObject instanceof Vector) {
                    Vector vector = (Vector) tLObject;
                    for (int i7 = 0; i7 < Math.min(arrayList6.size(), vector.objects.size()); i7++) {
                        if (vector.objects.get(i7) instanceof TL_account.requirementToContactPremium) {
                            arrayList7.add(Long.valueOf(((TLRPC.User) arrayList6.get(i7)).id));
                        }
                    }
                }
                j25Var2.run();
                return;
            case 4:
                df5 df5Var = (df5) this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
                TLObject tLObject2 = (TLObject) this.d;
                String str2 = (String) this.e;
                sf5 sf5Var3 = df5Var.f;
                k5 k5Var2 = sf5Var3.j1;
                qd5 qd5Var = sf5Var3.h1;
                qt5 qt5Var = df5Var.d;
                if (qt5Var != null) {
                    qd5Var.L0 = qt5Var;
                    qd5Var.r1 = null;
                    qd5Var.s1 = null;
                    df5Var.d = null;
                }
                if (tL_error == null) {
                    ij7 s13 = ij7.s1(k5Var2.a);
                    int i8 = k5Var2.a;
                    int i9 = k5Var2.a;
                    TLRPC.User X1 = s13.X1(Long.valueOf(wkc.h(i8).e()));
                    if (X1 == null) {
                        X1 = wkc.h(i9).f();
                        if (X1 != null) {
                            ij7.s1(i9).j4(X1, false, false);
                        } else {
                            return;
                        }
                    } else {
                        wkc.h(i9).v(X1);
                    }
                    TLRPC.TL_photos_photo tL_photos_photo = (TLRPC.TL_photos_photo) tLObject2;
                    ArrayList<TLRPC.PhotoSize> arrayList8 = tL_photos_photo.photo.sizes;
                    TLRPC.PhotoSize x = uf4.x(arrayList8, 150, false, null, false);
                    TLRPC.PhotoSize x2 = uf4.x(arrayList8, 800, false, null, false);
                    if (tL_photos_photo.photo.video_sizes.isEmpty()) {
                        videoSize = null;
                    } else {
                        videoSize = tL_photos_photo.photo.video_sizes.get(0);
                    }
                    TLRPC.TL_userProfilePhoto tL_userProfilePhoto = new TLRPC.TL_userProfilePhoto();
                    X1.photo = tL_userProfilePhoto;
                    TLRPC.VideoSize videoSize2 = videoSize;
                    tL_userProfilePhoto.photo_id = tL_photos_photo.photo.id;
                    if (x != null) {
                        tL_userProfilePhoto.photo_small = x.location;
                    }
                    if (x2 != null) {
                        tL_userProfilePhoto.photo_big = x2.location;
                    }
                    if (x != null && df5Var.c != null) {
                        uf4.H(sf5Var3.a);
                        File L = uf4.L(x, null, true, true);
                        uf4.H(sf5Var3.a);
                        uf4.L(df5Var.c, null, true, true).renameTo(L);
                        StringBuilder sb = new StringBuilder();
                        sb.append(df5Var.c.volume_id);
                        sb.append("_");
                        String k = ms9.k(sb, df5Var.c.local_id, "@50_50");
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(x.location.volume_id);
                        sb2.append("_");
                        z4 = true;
                        pt5.z().P(k, ms9.k(sb2, x.location.local_id, "@50_50"), qt5.l(sf5Var3.a, 1, X1));
                    }
                    if (x2 != null && df5Var.b != null) {
                        uf4.H(sf5Var3.a);
                        File L2 = uf4.L(x2, null, z4, z4);
                        uf4.H(sf5Var3.a);
                        uf4.L(df5Var.b, null, z4, z4).renameTo(L2);
                    }
                    if (videoSize2 != null && str2 != null) {
                        uf4.H(sf5Var3.a);
                        new File(str2).renameTo(uf4.L(videoSize2, "mp4", z4, z4));
                    }
                    ij7.s1(i9).U0(X1.id).f();
                    ArrayList arrayList9 = new ArrayList();
                    arrayList9.add(X1);
                    wl7.a0(i9).p1(arrayList9, null, false, true);
                    TLRPC.User X12 = ij7.s1(i9).X1(Long.valueOf(df5Var.e));
                    qt5 l2 = qt5.l(i9, 0, X12);
                    qt5 l3 = qt5.l(i9, 1, X12);
                    if (qt5.e(df5Var.b) == null) {
                        l3 = qt5.e(df5Var.c);
                    }
                    qd5Var.setCreateThumbFromParent(false);
                    qd5Var.H(null, l2, l3, true);
                    df5Var.c = null;
                    df5Var.b = null;
                    bm.Y3(sf5Var3.F1);
                    df5Var.a(1.0f);
                }
                ov7 f = ov7.f(k5Var2.a);
                int i10 = ij7.w5;
                f.k(2, 1050111);
                ov7.f(k5Var2.a).k(49, new Object[0]);
                wkc.h(k5Var2.a).u(true);
                return;
            case 5:
                ((ej5) this.b).e0((ArrayList) this.c, (ArrayList) this.d, (CountDownLatch) this.e);
                return;
            case 6:
                tj5 tj5Var = (tj5) this.b;
                tj5Var.d = (ArrayList) this.c;
                tj5Var.e = (ArrayList) this.d;
                tj5Var.f();
                uj5 uj5Var = tj5Var.r;
                uj5Var.b.d.setVisibility(8);
                uj5Var.b.e.setText(fi6.a0(null, null, 2131752076, (String) this.e));
                uj5Var.b.e(false, true);
                return;
            case 7:
                zj5 zj5Var = (zj5) this.b;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.c;
                TLObject tLObject3 = (TLObject) this.d;
                TLRPC.TL_channels_getParticipants tL_channels_getParticipants = (TLRPC.TL_channels_getParticipants) this.e;
                tcb tcbVar = zj5Var.p1;
                ro6 ro6Var3 = zj5Var.Q1;
                ro6 ro6Var4 = zj5Var.R1;
                ArrayList arrayList10 = zj5Var.N1;
                if (tL_error2 == null) {
                    TLRPC.TL_channels_channelParticipants tL_channels_channelParticipants = (TLRPC.TL_channels_channelParticipants) tLObject3;
                    ij7.s1(zj5Var.a).k4(tL_channels_channelParticipants.users, false);
                    ij7.s1(zj5Var.a).d4(tL_channels_channelParticipants.chats, false);
                    long e = wkc.h(zj5Var.a).e();
                    int i11 = 0;
                    while (true) {
                        if (i11 < tL_channels_channelParticipants.participants.size()) {
                            if (xa7.C1(tL_channels_channelParticipants.participants.get(i11).peer) == e) {
                                tL_channels_channelParticipants.participants.remove(i11);
                            } else {
                                i11++;
                            }
                        }
                    }
                    zj5Var.K1--;
                    if (tL_channels_getParticipants.filter instanceof TLRPC.TL_channelParticipantsContacts) {
                        arrayList = zj5Var.O1;
                        ro6Var = ro6Var4;
                    } else {
                        ro6Var = ro6Var3;
                        arrayList = arrayList10;
                    }
                    arrayList.clear();
                    arrayList.addAll(tL_channels_channelParticipants.participants);
                    int size = tL_channels_channelParticipants.participants.size();
                    for (int i12 = 0; i12 < size; i12++) {
                        TLRPC.ChannelParticipant channelParticipant = tL_channels_channelParticipants.participants.get(i12);
                        ro6Var.k(xa7.C1(channelParticipant.peer), channelParticipant);
                    }
                    int size2 = arrayList10.size();
                    int i13 = 0;
                    while (i13 < size2) {
                        long C1 = xa7.C1(((TLRPC.ChannelParticipant) arrayList10.get(i13)).peer);
                        if (ro6Var4.f(C1) != null || ((ro6Var2 = zj5Var.U1) != null && ro6Var2.h(C1) >= 0)) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        TLRPC.User X13 = ij7.s1(zj5Var.a).X1(Long.valueOf(C1));
                        if ((X13 != null && X13.bot) || klc.z(X13)) {
                            z3 = true;
                        }
                        if (z3) {
                            arrayList10.remove(i13);
                            ro6Var3.l(C1);
                            i13--;
                            size2--;
                        }
                        i13++;
                    }
                    try {
                        if (zj5Var.M1.participants_count <= 200) {
                            Collections.sort(arrayList, new ph2(zj5Var, ConnectionsManager.getInstance(zj5Var.a).getCurrentTime(), (byte) 1));
                        }
                    } catch (Exception e2) {
                        zf4.g(e2, true);
                    }
                }
                if (zj5Var.K1 <= 0) {
                    zj5Var.S1 = false;
                    zj5Var.T1 = true;
                    if (zj5Var.g2 == 1) {
                        i2 = 1;
                    } else {
                        zf9 zf9Var = zj5Var.l1;
                        if (zf9Var != null) {
                            i2 = zf9Var.b() - 1;
                        } else {
                            i2 = 0;
                        }
                    }
                    zj5Var.E0(i2);
                    if (arrayList10.isEmpty()) {
                        zj5Var.X1 = true;
                        zj5Var.H0();
                    }
                }
                zj5Var.J0();
                zf9 zf9Var2 = zj5Var.l1;
                if (zf9Var2 != null) {
                    zf9Var2.f();
                    if (tcbVar != null && zj5Var.l1.b() == 0 && zj5Var.T1) {
                        tcbVar.e(false, true);
                        return;
                    }
                    return;
                }
                return;
            case 8:
                ((pt5) this.b).P((String) this.c, (String) this.d, (qt5) this.e);
                return;
            case 9:
                t26 t26Var = (t26) this.b;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.c;
                TLRPC.Updates updates = (TLRPC.Updates) this.d;
                TLRPC.TL_messages_importChatInvite tL_messages_importChatInvite = (TLRPC.TL_messages_importChatInvite) this.e;
                e eVar = t26Var.j1;
                if (eVar != null && eVar.getParentActivity() != null) {
                    if (tL_error3 == null) {
                        if (updates != null && !updates.chats.isEmpty()) {
                            TLRPC.Chat chat2 = updates.chats.get(0);
                            chat2.left = false;
                            chat2.kicked = false;
                            ij7.s1(t26Var.a).k4(updates.users, false);
                            ij7.s1(t26Var.a).d4(updates.chats, false);
                            long j2 = chat2.id;
                            boolean z5 = !bf2.V(chat2);
                            Bundle k2 = a37.k(j2, "chat_id");
                            ij7 s14 = ij7.s1(t26Var.a);
                            e eVar2 = t26Var.j1;
                            if (s14.C(k2, eVar2, null, null)) {
                                eVar2.presentFragment(new s26(t26Var, k2, z5, j2), eVar2 instanceof gw1);
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    "USER_ALREADY_PARTICIPANT".equals(tL_error3.text);
                    dk.c0(t26Var.a, tL_error3, eVar, tL_messages_importChatInvite, new Object[0]);
                    return;
                }
                return;
            case 10:
                de deVar = (de) this.b;
                TLObject tLObject4 = (TLObject) this.c;
                x8 x8Var = (x8) this.d;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) this.e;
                String str3 = LaunchActivity.D1;
                try {
                    deVar.dismiss();
                } catch (Exception unused) {
                }
                if (!(tLObject4 instanceof TLRPC.TL_authorization)) {
                    bm.f3(new pj5(x8Var, tL_error4, (byte) 24));
                    return;
                }
                return;
            case 11:
                LaunchActivity launchActivity = (LaunchActivity) this.b;
                x76 x76Var = (x76) this.c;
                TLObject tLObject5 = (TLObject) this.d;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) this.e;
                String str4 = LaunchActivity.D1;
                try {
                    x76Var.run();
                } catch (Exception e3) {
                    zf4.g(e3, true);
                }
                if (tLObject5 instanceof TLRPC.TL_langPackLanguage) {
                    TLRPC.TL_langPackLanguage tL_langPackLanguage = (TLRPC.TL_langPackLanguage) tLObject5;
                    Pattern pattern = dk.a;
                    tL_langPackLanguage.lang_code = tL_langPackLanguage.lang_code.replace('-', '_').toLowerCase();
                    tL_langPackLanguage.plural_code = tL_langPackLanguage.plural_code.replace('-', '_').toLowerCase();
                    String str5 = tL_langPackLanguage.base_lang_code;
                    if (str5 != null) {
                        tL_langPackLanguage.base_lang_code = str5.replace('-', '_').toLowerCase();
                    }
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(launchActivity);
                    if (fi6.D0().B.c.equals(tL_langPackLanguage.lang_code)) {
                        alertDialog$Builder.a.S = fi6.M0(2131748775, null);
                        a0 = fi6.a0("LanguageSame", null, 2131748766, tL_langPackLanguage.name);
                        alertDialog$Builder.g(fi6.M0(2131747473, null), null);
                        alertDialog$Builder.h(fi6.M0(2131745623, null), new ke(launchActivity, (byte) 1));
                    } else if (tL_langPackLanguage.strings_count == 0) {
                        alertDialog$Builder.a.S = fi6.M0(2131748763, null);
                        a0 = fi6.a0("LanguageUnknownCustomAlert", null, 2131748764, tL_langPackLanguage.name);
                        alertDialog$Builder.g(fi6.M0(2131747473, null), null);
                    } else {
                        alertDialog$Builder.a.S = fi6.M0(2131748765, null);
                        boolean z6 = tL_langPackLanguage.official;
                        String str6 = tL_langPackLanguage.name;
                        int i14 = tL_langPackLanguage.translated_count;
                        int i15 = tL_langPackLanguage.strings_count;
                        if (z6) {
                            a0 = fi6.a0("LanguageAlert", null, 2131748774, str6, Integer.valueOf((int) Math.ceil((i14 / i15) * 100.0f)));
                        } else {
                            a0 = fi6.a0("LanguageCustomAlert", null, 2131748771, str6, Integer.valueOf((int) Math.ceil((i14 / i15) * 100.0f)));
                        }
                        alertDialog$Builder.j(fi6.M0(2131752527, null), new o(tL_langPackLanguage, launchActivity, (byte) 2));
                        alertDialog$Builder.g(fi6.M0(2131752564, null), null);
                    }
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(bm.V2(a0));
                    int indexOf = TextUtils.indexOf((CharSequence) spannableStringBuilder, '[');
                    if (indexOf != -1) {
                        int i16 = indexOf + 1;
                        i3 = TextUtils.indexOf((CharSequence) spannableStringBuilder, ']', i16);
                        if (i3 != -1) {
                            spannableStringBuilder.delete(i3, i3 + 1);
                            spannableStringBuilder.delete(indexOf, i16);
                        }
                    } else {
                        i3 = -1;
                    }
                    if (indexOf != -1 && i3 != -1) {
                        spannableStringBuilder.setSpan(new si(tL_langPackLanguage.translations_url, alertDialog$Builder), indexOf, i3 - 1, 33);
                    }
                    TextView textView = new TextView(launchActivity);
                    textView.setText(spannableStringBuilder);
                    textView.setTextSize(1, 16.0f);
                    xyb.G(textView, vxb.e5, null);
                    xyb.C(textView, vxb.f5, null);
                    textView.setPadding(bm.M(23.0f), 0, bm.M(23.0f), 0);
                    textView.setMovementMethod(new xl((byte) 0));
                    xyb.X(textView, vxb.d5, null);
                    alertDialog$Builder.n(textView);
                    launchActivity.F0(alertDialog$Builder);
                    return;
                } else if (tL_error5 != null) {
                    if ("LANG_CODE_NOT_SUPPORTED".equals(tL_error5.text)) {
                        launchActivity.F0(dk.K(launchActivity, null, fi6.M0(2131748762, null)));
                        return;
                    }
                    launchActivity.F0(dk.K(launchActivity, null, fi6.M0(2131751064, null) + "\n" + tL_error5.text));
                    return;
                } else {
                    return;
                }
            case 12:
                xb6 xb6Var = (xb6) this.b;
                TLRPC.TL_chatInviteExported tL_chatInviteExported = (TLRPC.TL_chatInviteExported) this.c;
                TLRPC.TL_error tL_error6 = (TLRPC.TL_error) this.d;
                TLObject tLObject6 = (TLObject) this.e;
                xb6Var.E = false;
                xb6Var.M = tL_chatInviteExported.link;
                if (tL_error6 == null) {
                    TLRPC.TL_messages_chatInviteImporters tL_messages_chatInviteImporters = (TLRPC.TL_messages_chatInviteImporters) tLObject6;
                    ArrayList<TLRPC.User> arrayList11 = tL_chatInviteExported.importers;
                    if (arrayList11 == null) {
                        arrayList11 = new ArrayList<>(3);
                        tL_chatInviteExported.importers = arrayList11;
                    }
                    arrayList11.clear();
                    for (int i17 = 0; i17 < tL_messages_chatInviteImporters.users.size(); i17++) {
                        tL_chatInviteExported.importers.addAll(tL_messages_chatInviteImporters.users);
                    }
                    xb6Var.e(tL_chatInviteExported.usage, tL_chatInviteExported.importers, true);
                    return;
                }
                return;
            case 13:
                sc6 sc6Var = (sc6) this.b;
                e eVar3 = (e) this.c;
                TLRPC.User[] userArr = (TLRPC.User[]) this.d;
                l33.e(eVar3.getContext(), sc6Var.b, userArr[0], (TLRPC.TL_requestPeerTypeCreateBot) this.e, true, new j85(sc6Var, userArr, (byte) 9), eVar3.getResourceProvider(), sc6.d());
                return;
            case 14:
                ((pc6) this.b).A0((TLObject) this.c, (HashSet) this.d, (TLRPC.TL_error) this.e);
                return;
            case 15:
                zj6 zj6Var = (zj6) this.b;
                zj6Var.getMessagesController().k4((ArrayList) this.c, true);
                zj6Var.getMessagesController().d4((ArrayList) this.d, true);
                Utilities.d.b(new vj6(zj6Var, (ArrayList) this.e, (byte) 0));
                return;
            case 16:
                EditText editText = (EditText) this.d;
                b00 b00Var = (b00) this.e;
                ((t28) this.b).a(0.0f);
                ((View) this.c).setTag(2131296715, null);
                if (editText != null) {
                    editText.post(new x76(editText, b00Var, (byte) 16));
                    return;
                }
                return;
            case 17:
                am6 am6Var = (am6) this.b;
                String str7 = (String) this.c;
                String str8 = (String) this.d;
                TLRPC.TL_auth_recoverPassword tL_auth_recoverPassword = (TLRPC.TL_auth_recoverPassword) this.e;
                if (str7 != null) {
                    bArr = bm.j1(str7);
                } else {
                    bArr = null;
                }
                zl6 zl6Var = new zl6(am6Var, str7, str8, (byte) 0);
                TLRPC.PasswordKdfAlgo passwordKdfAlgo = am6Var.s.new_algo;
                if (passwordKdfAlgo instanceof TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow) {
                    if (str7 != null) {
                        tL_auth_recoverPassword.new_settings.new_password_hash = y0a.b(bArr, (TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow) passwordKdfAlgo);
                        if (tL_auth_recoverPassword.new_settings.new_password_hash == null) {
                            TLRPC.TL_error tL_error7 = new TLRPC.TL_error();
                            tL_error7.text = "ALGO_INVALID";
                            zl6Var.run(null, tL_error7);
                        }
                    }
                    i4 = ((e) am6Var.H).currentAccount;
                    ConnectionsManager.getInstance(i4).sendRequest(tL_auth_recoverPassword, zl6Var, 10);
                    return;
                }
                TLRPC.TL_error tL_error8 = new TLRPC.TL_error();
                tL_error8.text = "PASSWORD_HASH_INVALID";
                zl6Var.run(null, tL_error8);
                return;
            case 18:
                om6 om6Var = (om6) this.b;
                String str9 = (String) this.d;
                TLRPC.TL_error tL_error9 = (TLRPC.TL_error) this.e;
                io6 io6Var = om6Var.E;
                io6Var.z1(false, true);
                om6Var.n = false;
                if (((TLObject) this.c) instanceof TLRPC.TL_boolTrue) {
                    Bundle bundle = new Bundle();
                    bundle.putString("emailCode", str9);
                    bundle.putString("password", om6Var.h);
                    io6Var.L1(9, true, bundle, false);
                    return;
                } else if (tL_error9 != null && !tL_error9.text.startsWith("CODE_INVALID")) {
                    if (tL_error9.text.startsWith("FLOOD_WAIT")) {
                        int intValue = Utilities.z(tL_error9.text).intValue();
                        if (intValue < 60) {
                            G = fi6.G(intValue, "Seconds", new Object[0]);
                        } else {
                            G = fi6.G(intValue / 60, "Minutes", new Object[0]);
                        }
                        io6Var.A1(fi6.M0(2131745710, null), fi6.a0("FloodWaitTime", null, 2131750640, G));
                        return;
                    }
                    io6Var.A1(fi6.M0(2131745710, null), tL_error9.text);
                    return;
                } else {
                    om6Var.n(true);
                    return;
                }
            case 19:
                mn6 mn6Var = (mn6) this.b;
                TLRPC.TL_error tL_error10 = (TLRPC.TL_error) this.c;
                Bundle bundle2 = (Bundle) this.d;
                TLObject tLObject7 = (TLObject) this.e;
                io6 io6Var2 = mn6Var.v0;
                mn6Var.g0 = false;
                if (tL_error10 == null) {
                    mn6Var.r0 = bundle2;
                    if (tLObject7 instanceof TLRPC.TL_auth_sentCode) {
                        TLRPC.TL_auth_sentCode tL_auth_sentCode = (TLRPC.TL_auth_sentCode) tLObject7;
                        mn6Var.s0 = tL_auth_sentCode;
                        TLRPC.auth_SentCodeType auth_sentcodetype = tL_auth_sentCode.type;
                        if (auth_sentcodetype instanceof TLRPC.TL_auth_sentCodeTypeSmsPhrase) {
                            mn6Var.j0 = 17;
                        } else if (auth_sentcodetype instanceof TLRPC.TL_auth_sentCodeTypeSmsWord) {
                            mn6Var.j0 = 16;
                        }
                        io6Var2.r1(bundle2, tL_auth_sentCode, true);
                    } else if (tLObject7 instanceof TLRPC.TL_auth_sentCodePaymentRequired) {
                        TLRPC.TL_auth_sentCodePaymentRequired tL_auth_sentCodePaymentRequired = (TLRPC.TL_auth_sentCodePaymentRequired) tLObject7;
                        bundle2.putString("product", tL_auth_sentCodePaymentRequired.store_product);
                        bundle2.putString("phoneHash", tL_auth_sentCodePaymentRequired.phone_code_hash);
                        bundle2.putString("support_email_address", tL_auth_sentCodePaymentRequired.support_email_address);
                        bundle2.putString("support_email_subject", tL_auth_sentCodePaymentRequired.support_email_subject);
                        bundle2.putString("currency", tL_auth_sentCodePaymentRequired.currency);
                        bundle2.putInt("premium_days", tL_auth_sentCodePaymentRequired.premium_days);
                        bundle2.putLong("amount", tL_auth_sentCodePaymentRequired.amount);
                        io6Var2.L1(18, true, bundle2, true);
                    }
                } else {
                    String str10 = tL_error10.text;
                    if (str10 != null) {
                        if (str10.contains("PHONE_NUMBER_INVALID")) {
                            io6Var2.A1(fi6.M0(2131745710, null), fi6.M0(2131748900, null));
                        } else if (!tL_error10.text.contains("PHONE_CODE_EMPTY") && !tL_error10.text.contains("PHONE_CODE_INVALID")) {
                            if (tL_error10.text.contains("PHONE_CODE_EXPIRED")) {
                                mn6Var.c(true);
                                io6Var2.L1(0, true, null, true);
                                io6Var2.A1(fi6.M0(2131745710, null), fi6.M0(2131751980, null));
                            } else if (tL_error10.text.startsWith("FLOOD_WAIT")) {
                                io6Var2.A1(fi6.M0(2131745710, null), fi6.M0(2131750641, null));
                            } else if (tL_error10.code != -1000) {
                                io6Var2.A1(fi6.M0(2131745710, null), fi6.M0(2131751064, null) + "\n" + tL_error10.text);
                            }
                        } else {
                            io6Var2.A1(fi6.M0(2131745710, null), fi6.M0(2131748904, null));
                        }
                    }
                }
                mn6Var.x(false);
                return;
            case 20:
                ((sn6) this.b).n((String) this.c, (String) this.d, (String) this.e);
                return;
            case 21:
                ox8 ox8Var = (ox8) this.c;
                sm3 sm3Var = (sm3) this.d;
                io6 io6Var3 = ((sn6) this.b).w;
                io6Var3.e = true;
                mj0.h().c(ox8Var.c, new dx(sm3Var, (byte) 10));
                mj0.h().h = new qn6(sm3Var, (byte) 0);
                mj0 h = mj0.h();
                Activity parentActivity = io6Var3.getParentActivity();
                i5 = ((e) io6Var3).currentAccount;
                k5 a2 = k5.a(i5);
                r37 r37Var = new r37((byte) 7, false);
                r37Var.T(ox8Var);
                h.k(parentActivity, a2, (TLRPC.TL_inputStorePaymentAuthCode) this.e, Collections.singletonList(r37Var.h()));
                return;
            case 22:
                ho6 ho6Var = (ho6) this.b;
                TLRPC.TL_error tL_error11 = (TLRPC.TL_error) this.c;
                TLObject tLObject8 = (TLObject) this.d;
                String str11 = (String) this.e;
                ho6Var.N = false;
                io6 io6Var4 = ho6Var.h0;
                io6Var4.M1(false, true);
                if (tL_error11 == null) {
                    TL_account.Password password = (TL_account.Password) tLObject8;
                    if (!TwoStepVerificationActivity.c0(password, true)) {
                        dk.u0(io6Var4.getParentActivity(), fi6.M0(2131743378, "UpdateAppAlert"), true);
                        return;
                    }
                    Bundle bundle3 = new Bundle();
                    SerializedData serializedData = new SerializedData(password.getObjectSize());
                    password.serializeToStream(serializedData);
                    bundle3.putString("password", Utilities.f(serializedData.toByteArray()));
                    bundle3.putString("phoneFormated", str11);
                    io6Var4.L1(6, true, bundle3, false);
                    return;
                }
                io6Var4.A1(fi6.M0(2131745710, null), tL_error11.text);
                return;
            case 23:
                us6 us6Var = (us6) this.b;
                ArrayList arrayList12 = (ArrayList) this.d;
                boolean[] zArr = (boolean[]) this.e;
                ((boolean[]) this.c)[0] = true;
                bm.r(us6Var.R);
                for (int i18 = 0; i18 < arrayList12.size(); i18++) {
                    ((TL_stories.StoryItem) arrayList12.get(i18)).pinned = zArr[i18];
                }
                us6Var.getMessagesController().O1().q0(us6Var.e, arrayList12, false);
                return;
            case 24:
                try {
                    bm.f3(new eb5((MediaController) this.b, (String) this.d, MediaController.getWaveform((String) this.c), (xa7) this.e, (byte) 25));
                    return;
                } catch (Exception e4) {
                    zf4.g(e4, true);
                    return;
                }
            case 25:
                a();
                return;
            case 26:
                b();
                return;
            case 27:
                c();
                return;
            case 28:
                d();
                return;
            default:
                ArrayList arrayList13 = (ArrayList) this.c;
                ArrayList arrayList14 = (ArrayList) this.d;
                s8a s8aVar = (s8a) this.e;
                ArrayList arrayList15 = new ArrayList();
                ArrayList arrayList16 = new ArrayList();
                String lowerCase = ((String) this.b).toLowerCase();
                for (int i19 = 0; i19 < arrayList13.size(); i19++) {
                    if (((TLRPC.TL_messages_stickerSet) arrayList13.get(i19)).keywords != null) {
                        ArrayList<TLRPC.TL_stickerKeyword> arrayList17 = ((TLRPC.TL_messages_stickerSet) arrayList13.get(i19)).keywords;
                        for (int i20 = 0; i20 < arrayList17.size(); i20++) {
                            for (int i21 = 0; i21 < arrayList17.get(i20).keyword.size(); i21++) {
                                String str12 = arrayList17.get(i20).keyword.get(i21);
                                if (lowerCase.equals(str12)) {
                                    arrayList15.add(Long.valueOf(arrayList17.get(i20).document_id));
                                } else if (lowerCase.contains(str12) || str12.contains(lowerCase)) {
                                    arrayList16.add(Long.valueOf(arrayList17.get(i20).document_id));
                                }
                            }
                        }
                    }
                }
                for (int i22 = 0; i22 < arrayList14.size(); i22++) {
                    if ((arrayList14.get(i22) instanceof TLRPC.TL_stickerSetFullCovered) && ((TLRPC.TL_stickerSetFullCovered) arrayList14.get(i22)).keywords != null) {
                        ArrayList<TLRPC.TL_stickerKeyword> arrayList18 = ((TLRPC.TL_stickerSetFullCovered) arrayList14.get(i22)).keywords;
                        for (int i23 = 0; i23 < arrayList18.size(); i23++) {
                            for (int i24 = 0; i24 < arrayList18.get(i23).keyword.size(); i24++) {
                                String str13 = arrayList18.get(i23).keyword.get(i24);
                                if (lowerCase.equals(str13)) {
                                    arrayList15.add(Long.valueOf(arrayList18.get(i23).document_id));
                                } else if (lowerCase.contains(str13) || str13.contains(lowerCase)) {
                                    arrayList16.add(Long.valueOf(arrayList18.get(i23).document_id));
                                }
                            }
                        }
                    }
                }
                arrayList15.addAll(arrayList16);
                s8aVar.a(arrayList15);
                return;
        }
    }

    public eb5(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }
}
