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
public final class gb5 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;

    public gb5(sb5 sb5Var, o61 o61Var, int[] iArr, o61 o61Var2) {
        this.a = (byte) 0;
        this.b = sb5Var;
        this.c = o61Var;
        this.e = iArr;
        this.d = o61Var2;
    }

    private final void a() {
        byte[] bArr = (byte[]) this.d;
        ab7 ab7Var = (ab7) this.e;
        ConcurrentHashMap concurrentHashMap = MediaController.K1;
        ab7 ab7Var2 = (ab7) ((MediaController) this.b).d0.remove((String) this.c);
        if (ab7Var2 != null) {
            int i = ab7Var2.K1;
            if (bArr != null && ab7Var2.F0() != null) {
                int i2 = 0;
                while (true) {
                    if (i2 >= ab7Var2.F0().attributes.size()) {
                        break;
                    }
                    TLRPC.DocumentAttribute documentAttribute = ab7Var2.F0().attributes.get(i2);
                    if (documentAttribute instanceof TLRPC.TL_documentAttributeAudio) {
                        documentAttribute.waveform = bArr;
                        documentAttribute.flags |= 4;
                        break;
                    }
                    i2++;
                }
                TLRPC.TL_messages_messages tL_messages_messages = new TLRPC.TL_messages_messages();
                tL_messages_messages.messages.add(ab7Var2.k);
                zl7.a0(i).l1(-1, 0, ab7Var.r1 ? 1 : 0, ab7.B0(ab7Var2.k), 0L, tL_messages_messages, false);
                rv7.f(i).k(rv7.o0, Long.valueOf(ab7.B0(ab7Var2.k)), io4.t(ab7Var2));
            }
        }
    }

    private final void b() {
        py6 py6Var = (py6) this.b;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
        TLObject tLObject = (TLObject) this.d;
        SharedPreferences sharedPreferences = (SharedPreferences) this.e;
        ArrayList arrayList = py6Var.H1;
        if (tL_error == null && (tLObject instanceof TLRPC.TL_messages_reactions)) {
            TLRPC.TL_messages_reactions tL_messages_reactions = (TLRPC.TL_messages_reactions) tLObject;
            arrayList.clear();
            arrayList.addAll(tL_messages_reactions.reactions);
            py6.W1(sharedPreferences, tL_messages_reactions.hash, tL_messages_reactions.reactions);
            py6Var.getNotificationCenter().k(rv7.k3, 0L);
        }
        py6Var.K1 = false;
    }

    private final void c() {
        ((py6) this.b).d1(5, true, false, false, new rd((boolean[]) this.c, (ArrayList[]) this.d, (jx6) this.e, (byte) 27));
    }

    private final void d() {
        py6 py6Var = (py6) this.b;
        String[] strArr = (String[]) this.c;
        my6 my6Var = (my6) this.d;
        ArrayList arrayList = (ArrayList) this.e;
        for (String str : strArr) {
            if (py6Var.C1.get(str) != null) {
                return;
            }
        }
        my6Var.i(null, arrayList);
    }

    @Override
    public final void run() {
        int i;
        boolean z;
        boolean z2;
        long j;
        TLRPC.VideoSize videoSize;
        int i2;
        to6 to6Var;
        ArrayList arrayList;
        boolean z3;
        to6 to6Var2;
        String a0;
        int i3;
        byte[] bArr;
        int i4;
        String G;
        int i5;
        boolean z4 = true;
        switch (this.a) {
            case 0:
                sb5 sb5Var = (sb5) this.b;
                o61 o61Var = (o61) this.c;
                int[] iArr = (int[]) this.e;
                o61 o61Var2 = (o61) this.d;
                boolean a = sb5Var.a();
                if (iArr[0] == 2) {
                    i = 2131742461;
                } else {
                    i = 2131742721;
                }
                o61Var.setText(hi6.M0(i, null));
                if (!a && !sb5Var.d) {
                    int i6 = iArr[0];
                    z = true;
                    if (i6 == 1 || i6 == 2) {
                        z2 = true;
                        o61Var.setEnabled(z2);
                        o61Var2.setEnabled((!a || sb5Var.d) ? false : false);
                        return;
                    }
                } else {
                    z = true;
                }
                z2 = false;
                o61Var.setEnabled(z2);
                if (a) {
                }
                o61Var2.setEnabled((!a || sb5Var.d) ? false : false);
                return;
            case 1:
                uf5 uf5Var = (uf5) this.b;
                TLRPC.Chat chat = (TLRPC.Chat) this.c;
                TLRPC.InputPeer inputPeer = (TLRPC.InputPeer) this.d;
                TL_update.TL_updateGroupCall tL_updateGroupCall = (TL_update.TL_updateGroupCall) this.e;
                k5 k5Var = uf5Var.j1;
                ze2 ze2Var = new ze2();
                uf5Var.P2 = ze2Var;
                ze2Var.b = new TLRPC.TL_groupCall();
                ze2 ze2Var2 = uf5Var.P2;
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
                groupCall.schedule_date = uf5Var.Y3;
                groupCall.flags |= 128;
                ze2Var2.C = k5Var;
                ze2Var2.y(inputPeer);
                ze2 ze2Var3 = uf5Var.P2;
                TLRPC.GroupCall groupCall2 = ze2Var3.b;
                TLRPC.GroupCall groupCall3 = tL_updateGroupCall.call;
                groupCall2.access_hash = groupCall3.access_hash;
                groupCall2.id = groupCall3.id;
                ze2Var3.f();
                ag5 ag5Var = uf5Var.d4;
                ze2 ze2Var4 = uf5Var.P2;
                ag5Var.c = ze2Var4;
                uf5Var.P3.setGroupCall(ze2Var4);
                ci5 ci5Var = uf5Var.c4;
                ze2 ze2Var5 = uf5Var.P2;
                ci5Var.c = ze2Var5;
                uf5Var.R1.I0(k5Var.a, ze2Var5.h(false));
                lj7 s1 = lj7.s1(k5Var.a);
                ze2 ze2Var6 = uf5Var.P2;
                s1.i4(ze2Var6.c, ze2Var6);
                return;
            case 2:
                uf5 uf5Var2 = (uf5) this.b;
                ze2 ze2Var7 = (ze2) this.d;
                String str = (String) this.e;
                uf5Var2.getClass();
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
                    arrayList2.add(lj7.s1(uf5Var2.a).X1(l));
                    ArrayList<TLRPC.InputUser> arrayList5 = getrequirementstocontact.id;
                    lj7 s12 = lj7.s1(uf5Var2.a);
                    arrayList5.add(s12.q1(s12.X1(l)));
                }
                l25 l25Var = new l25(uf5Var2, arrayList2, arrayList3, arrayList4, str, (byte) 6);
                if (dlc.h(uf5Var2.a).p()) {
                    l25Var.run();
                    return;
                } else {
                    ConnectionsManager.getInstance(uf5Var2.a).sendRequest(getrequirementstocontact, new wc5(arrayList2, arrayList3, l25Var, (byte) 0));
                    return;
                }
            case 3:
                TLObject tLObject = (TLObject) this.b;
                ArrayList arrayList6 = (ArrayList) this.c;
                ArrayList arrayList7 = (ArrayList) this.d;
                l25 l25Var2 = (l25) this.e;
                if (tLObject instanceof Vector) {
                    Vector vector = (Vector) tLObject;
                    for (int i7 = 0; i7 < Math.min(arrayList6.size(), vector.objects.size()); i7++) {
                        if (vector.objects.get(i7) instanceof TL_account.requirementToContactPremium) {
                            arrayList7.add(Long.valueOf(((TLRPC.User) arrayList6.get(i7)).id));
                        }
                    }
                }
                l25Var2.run();
                return;
            case 4:
                ff5 ff5Var = (ff5) this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
                TLObject tLObject2 = (TLObject) this.d;
                String str2 = (String) this.e;
                uf5 uf5Var3 = ff5Var.f;
                k5 k5Var2 = uf5Var3.j1;
                sd5 sd5Var = uf5Var3.h1;
                st5 st5Var = ff5Var.d;
                if (st5Var != null) {
                    sd5Var.L0 = st5Var;
                    sd5Var.r1 = null;
                    sd5Var.s1 = null;
                    ff5Var.d = null;
                }
                if (tL_error == null) {
                    lj7 s13 = lj7.s1(k5Var2.a);
                    int i8 = k5Var2.a;
                    int i9 = k5Var2.a;
                    TLRPC.User X1 = s13.X1(Long.valueOf(dlc.h(i8).e()));
                    if (X1 == null) {
                        X1 = dlc.h(i9).f();
                        if (X1 != null) {
                            lj7.s1(i9).j4(X1, false, false);
                        } else {
                            return;
                        }
                    } else {
                        dlc.h(i9).v(X1);
                    }
                    TLRPC.TL_photos_photo tL_photos_photo = (TLRPC.TL_photos_photo) tLObject2;
                    ArrayList<TLRPC.PhotoSize> arrayList8 = tL_photos_photo.photo.sizes;
                    TLRPC.PhotoSize x = wf4.x(arrayList8, 150, false, null, false);
                    TLRPC.PhotoSize x2 = wf4.x(arrayList8, 800, false, null, false);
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
                    if (x != null && ff5Var.c != null) {
                        wf4.H(uf5Var3.a);
                        File L = wf4.L(x, null, true, true);
                        wf4.H(uf5Var3.a);
                        wf4.L(ff5Var.c, null, true, true).renameTo(L);
                        StringBuilder sb = new StringBuilder();
                        sb.append(ff5Var.c.volume_id);
                        sb.append("_");
                        String k = ps9.k(sb, ff5Var.c.local_id, "@50_50");
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(x.location.volume_id);
                        sb2.append("_");
                        z4 = true;
                        rt5.z().P(k, ps9.k(sb2, x.location.local_id, "@50_50"), st5.l(uf5Var3.a, 1, X1));
                    }
                    if (x2 != null && ff5Var.b != null) {
                        wf4.H(uf5Var3.a);
                        File L2 = wf4.L(x2, null, z4, z4);
                        wf4.H(uf5Var3.a);
                        wf4.L(ff5Var.b, null, z4, z4).renameTo(L2);
                    }
                    if (videoSize2 != null && str2 != null) {
                        wf4.H(uf5Var3.a);
                        new File(str2).renameTo(wf4.L(videoSize2, "mp4", z4, z4));
                    }
                    lj7.s1(i9).U0(X1.id).f();
                    ArrayList arrayList9 = new ArrayList();
                    arrayList9.add(X1);
                    zl7.a0(i9).q1(arrayList9, null, false, true);
                    TLRPC.User X12 = lj7.s1(i9).X1(Long.valueOf(ff5Var.e));
                    st5 l2 = st5.l(i9, 0, X12);
                    st5 l3 = st5.l(i9, 1, X12);
                    if (st5.e(ff5Var.b) == null) {
                        l3 = st5.e(ff5Var.c);
                    }
                    sd5Var.setCreateThumbFromParent(false);
                    sd5Var.H(null, l2, l3, true);
                    ff5Var.c = null;
                    ff5Var.b = null;
                    bm.Y3(uf5Var3.F1);
                    ff5Var.a(1.0f);
                }
                rv7 f = rv7.f(k5Var2.a);
                int i10 = lj7.w5;
                f.k(2, 1050111);
                rv7.f(k5Var2.a).k(49, new Object[0]);
                dlc.h(k5Var2.a).u(true);
                return;
            case 5:
                ((gj5) this.b).e0((ArrayList) this.c, (ArrayList) this.d, (CountDownLatch) this.e);
                return;
            case 6:
                vj5 vj5Var = (vj5) this.b;
                vj5Var.d = (ArrayList) this.c;
                vj5Var.e = (ArrayList) this.d;
                vj5Var.f();
                wj5 wj5Var = vj5Var.r;
                wj5Var.b.d.setVisibility(8);
                wj5Var.b.e.setText(hi6.a0(null, null, 2131752076, (String) this.e));
                wj5Var.b.e(false, true);
                return;
            case 7:
                bk5 bk5Var = (bk5) this.b;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.c;
                TLObject tLObject3 = (TLObject) this.d;
                TLRPC.TL_channels_getParticipants tL_channels_getParticipants = (TLRPC.TL_channels_getParticipants) this.e;
                wcb wcbVar = bk5Var.p1;
                to6 to6Var3 = bk5Var.Q1;
                to6 to6Var4 = bk5Var.R1;
                ArrayList arrayList10 = bk5Var.N1;
                if (tL_error2 == null) {
                    TLRPC.TL_channels_channelParticipants tL_channels_channelParticipants = (TLRPC.TL_channels_channelParticipants) tLObject3;
                    lj7.s1(bk5Var.a).k4(tL_channels_channelParticipants.users, false);
                    lj7.s1(bk5Var.a).d4(tL_channels_channelParticipants.chats, false);
                    long e = dlc.h(bk5Var.a).e();
                    int i11 = 0;
                    while (true) {
                        if (i11 < tL_channels_channelParticipants.participants.size()) {
                            if (ab7.C1(tL_channels_channelParticipants.participants.get(i11).peer) == e) {
                                tL_channels_channelParticipants.participants.remove(i11);
                            } else {
                                i11++;
                            }
                        }
                    }
                    bk5Var.K1--;
                    if (tL_channels_getParticipants.filter instanceof TLRPC.TL_channelParticipantsContacts) {
                        arrayList = bk5Var.O1;
                        to6Var = to6Var4;
                    } else {
                        to6Var = to6Var3;
                        arrayList = arrayList10;
                    }
                    arrayList.clear();
                    arrayList.addAll(tL_channels_channelParticipants.participants);
                    int size = tL_channels_channelParticipants.participants.size();
                    for (int i12 = 0; i12 < size; i12++) {
                        TLRPC.ChannelParticipant channelParticipant = tL_channels_channelParticipants.participants.get(i12);
                        to6Var.k(ab7.C1(channelParticipant.peer), channelParticipant);
                    }
                    int size2 = arrayList10.size();
                    int i13 = 0;
                    while (i13 < size2) {
                        long C1 = ab7.C1(((TLRPC.ChannelParticipant) arrayList10.get(i13)).peer);
                        if (to6Var4.f(C1) != null || ((to6Var2 = bk5Var.U1) != null && to6Var2.h(C1) >= 0)) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        TLRPC.User X13 = lj7.s1(bk5Var.a).X1(Long.valueOf(C1));
                        if ((X13 != null && X13.bot) || rlc.z(X13)) {
                            z3 = true;
                        }
                        if (z3) {
                            arrayList10.remove(i13);
                            to6Var3.l(C1);
                            i13--;
                            size2--;
                        }
                        i13++;
                    }
                    try {
                        if (bk5Var.M1.participants_count <= 200) {
                            Collections.sort(arrayList, new ph2(bk5Var, ConnectionsManager.getInstance(bk5Var.a).getCurrentTime(), (byte) 1));
                        }
                    } catch (Exception e2) {
                        bg4.g(e2, true);
                    }
                }
                if (bk5Var.K1 <= 0) {
                    bk5Var.S1 = false;
                    bk5Var.T1 = true;
                    if (bk5Var.g2 == 1) {
                        i2 = 1;
                    } else {
                        cg9 cg9Var = bk5Var.l1;
                        if (cg9Var != null) {
                            i2 = cg9Var.b() - 1;
                        } else {
                            i2 = 0;
                        }
                    }
                    bk5Var.E0(i2);
                    if (arrayList10.isEmpty()) {
                        bk5Var.X1 = true;
                        bk5Var.H0();
                    }
                }
                bk5Var.J0();
                cg9 cg9Var2 = bk5Var.l1;
                if (cg9Var2 != null) {
                    cg9Var2.f();
                    if (wcbVar != null && bk5Var.l1.b() == 0 && bk5Var.T1) {
                        wcbVar.e(false, true);
                        return;
                    }
                    return;
                }
                return;
            case 8:
                ((rt5) this.b).P((String) this.c, (String) this.d, (st5) this.e);
                return;
            case 9:
                v26 v26Var = (v26) this.b;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.c;
                TLRPC.Updates updates = (TLRPC.Updates) this.d;
                TLRPC.TL_messages_importChatInvite tL_messages_importChatInvite = (TLRPC.TL_messages_importChatInvite) this.e;
                e eVar = v26Var.j1;
                if (eVar != null && eVar.getParentActivity() != null) {
                    if (tL_error3 == null) {
                        if (updates != null && !updates.chats.isEmpty()) {
                            TLRPC.Chat chat2 = updates.chats.get(0);
                            chat2.left = false;
                            chat2.kicked = false;
                            lj7.s1(v26Var.a).k4(updates.users, false);
                            lj7.s1(v26Var.a).d4(updates.chats, false);
                            long j2 = chat2.id;
                            boolean z5 = !bf2.V(chat2);
                            Bundle k2 = d37.k(j2, "chat_id");
                            lj7 s14 = lj7.s1(v26Var.a);
                            e eVar2 = v26Var.j1;
                            if (s14.C(k2, eVar2, null, null)) {
                                eVar2.presentFragment(new u26(v26Var, k2, z5, j2), eVar2 instanceof gw1);
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    "USER_ALREADY_PARTICIPANT".equals(tL_error3.text);
                    dk.c0(v26Var.a, tL_error3, eVar, tL_messages_importChatInvite, new Object[0]);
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
                    bm.f3(new rj5(x8Var, tL_error4, (byte) 24));
                    return;
                }
                return;
            case 11:
                LaunchActivity launchActivity = (LaunchActivity) this.b;
                z76 z76Var = (z76) this.c;
                TLObject tLObject5 = (TLObject) this.d;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) this.e;
                String str4 = LaunchActivity.D1;
                try {
                    z76Var.run();
                } catch (Exception e3) {
                    bg4.g(e3, true);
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
                    if (hi6.D0().B.c.equals(tL_langPackLanguage.lang_code)) {
                        alertDialog$Builder.a.S = hi6.M0(2131748775, null);
                        a0 = hi6.a0("LanguageSame", null, 2131748766, tL_langPackLanguage.name);
                        alertDialog$Builder.g(hi6.M0(2131747473, null), null);
                        alertDialog$Builder.h(hi6.M0(2131745623, null), new ke(launchActivity, (byte) 1));
                    } else if (tL_langPackLanguage.strings_count == 0) {
                        alertDialog$Builder.a.S = hi6.M0(2131748763, null);
                        a0 = hi6.a0("LanguageUnknownCustomAlert", null, 2131748764, tL_langPackLanguage.name);
                        alertDialog$Builder.g(hi6.M0(2131747473, null), null);
                    } else {
                        alertDialog$Builder.a.S = hi6.M0(2131748765, null);
                        boolean z6 = tL_langPackLanguage.official;
                        String str6 = tL_langPackLanguage.name;
                        int i14 = tL_langPackLanguage.translated_count;
                        int i15 = tL_langPackLanguage.strings_count;
                        if (z6) {
                            a0 = hi6.a0("LanguageAlert", null, 2131748774, str6, Integer.valueOf((int) Math.ceil((i14 / i15) * 100.0f)));
                        } else {
                            a0 = hi6.a0("LanguageCustomAlert", null, 2131748771, str6, Integer.valueOf((int) Math.ceil((i14 / i15) * 100.0f)));
                        }
                        alertDialog$Builder.j(hi6.M0(2131752527, null), new o(tL_langPackLanguage, launchActivity, (byte) 2));
                        alertDialog$Builder.g(hi6.M0(2131752564, null), null);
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
                    ezb.G(textView, cyb.e5, null);
                    ezb.C(textView, cyb.f5, null);
                    textView.setPadding(bm.M(23.0f), 0, bm.M(23.0f), 0);
                    textView.setMovementMethod(new xl((byte) 0));
                    ezb.X(textView, cyb.d5, null);
                    alertDialog$Builder.n(textView);
                    launchActivity.F0(alertDialog$Builder);
                    return;
                } else if (tL_error5 != null) {
                    if ("LANG_CODE_NOT_SUPPORTED".equals(tL_error5.text)) {
                        launchActivity.F0(dk.K(launchActivity, null, hi6.M0(2131748762, null)));
                        return;
                    }
                    launchActivity.F0(dk.K(launchActivity, null, hi6.M0(2131751064, null) + "\n" + tL_error5.text));
                    return;
                } else {
                    return;
                }
            case 12:
                zb6 zb6Var = (zb6) this.b;
                TLRPC.TL_chatInviteExported tL_chatInviteExported = (TLRPC.TL_chatInviteExported) this.c;
                TLRPC.TL_error tL_error6 = (TLRPC.TL_error) this.d;
                TLObject tLObject6 = (TLObject) this.e;
                zb6Var.E = false;
                zb6Var.M = tL_chatInviteExported.link;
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
                    zb6Var.e(tL_chatInviteExported.usage, tL_chatInviteExported.importers, true);
                    return;
                }
                return;
            case 13:
                uc6 uc6Var = (uc6) this.b;
                e eVar3 = (e) this.c;
                TLRPC.User[] userArr = (TLRPC.User[]) this.d;
                l33.e(eVar3.getContext(), uc6Var.b, userArr[0], (TLRPC.TL_requestPeerTypeCreateBot) this.e, true, new l85(uc6Var, userArr, (byte) 9), eVar3.getResourceProvider(), uc6.d());
                return;
            case 14:
                ((rc6) this.b).A0((TLObject) this.c, (HashSet) this.d, (TLRPC.TL_error) this.e);
                return;
            case 15:
                bk6 bk6Var = (bk6) this.b;
                bk6Var.getMessagesController().k4((ArrayList) this.c, true);
                bk6Var.getMessagesController().d4((ArrayList) this.d, true);
                Utilities.d.b(new xj6(bk6Var, (ArrayList) this.e, (byte) 0));
                return;
            case 16:
                EditText editText = (EditText) this.d;
                b00 b00Var = (b00) this.e;
                ((x28) this.b).a(0.0f);
                ((View) this.c).setTag(2131296715, null);
                if (editText != null) {
                    editText.post(new z76(editText, b00Var, (byte) 16));
                    return;
                }
                return;
            case 17:
                cm6 cm6Var = (cm6) this.b;
                String str7 = (String) this.c;
                String str8 = (String) this.d;
                TLRPC.TL_auth_recoverPassword tL_auth_recoverPassword = (TLRPC.TL_auth_recoverPassword) this.e;
                if (str7 != null) {
                    bArr = bm.j1(str7);
                } else {
                    bArr = null;
                }
                bm6 bm6Var = new bm6(cm6Var, str7, str8, (byte) 0);
                TLRPC.PasswordKdfAlgo passwordKdfAlgo = cm6Var.s.new_algo;
                if (passwordKdfAlgo instanceof TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow) {
                    if (str7 != null) {
                        tL_auth_recoverPassword.new_settings.new_password_hash = b1a.b(bArr, (TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow) passwordKdfAlgo);
                        if (tL_auth_recoverPassword.new_settings.new_password_hash == null) {
                            TLRPC.TL_error tL_error7 = new TLRPC.TL_error();
                            tL_error7.text = "ALGO_INVALID";
                            bm6Var.run(null, tL_error7);
                        }
                    }
                    i4 = ((e) cm6Var.H).currentAccount;
                    ConnectionsManager.getInstance(i4).sendRequest(tL_auth_recoverPassword, bm6Var, 10);
                    return;
                }
                TLRPC.TL_error tL_error8 = new TLRPC.TL_error();
                tL_error8.text = "PASSWORD_HASH_INVALID";
                bm6Var.run(null, tL_error8);
                return;
            case 18:
                qm6 qm6Var = (qm6) this.b;
                String str9 = (String) this.d;
                TLRPC.TL_error tL_error9 = (TLRPC.TL_error) this.e;
                ko6 ko6Var = qm6Var.E;
                ko6Var.z1(false, true);
                qm6Var.n = false;
                if (((TLObject) this.c) instanceof TLRPC.TL_boolTrue) {
                    Bundle bundle = new Bundle();
                    bundle.putString("emailCode", str9);
                    bundle.putString("password", qm6Var.h);
                    ko6Var.L1(9, true, bundle, false);
                    return;
                } else if (tL_error9 != null && !tL_error9.text.startsWith("CODE_INVALID")) {
                    if (tL_error9.text.startsWith("FLOOD_WAIT")) {
                        int intValue = Utilities.z(tL_error9.text).intValue();
                        if (intValue < 60) {
                            G = hi6.G(intValue, "Seconds", new Object[0]);
                        } else {
                            G = hi6.G(intValue / 60, "Minutes", new Object[0]);
                        }
                        ko6Var.A1(hi6.M0(2131745710, null), hi6.a0("FloodWaitTime", null, 2131750640, G));
                        return;
                    }
                    ko6Var.A1(hi6.M0(2131745710, null), tL_error9.text);
                    return;
                } else {
                    qm6Var.n(true);
                    return;
                }
            case 19:
                on6 on6Var = (on6) this.b;
                TLRPC.TL_error tL_error10 = (TLRPC.TL_error) this.c;
                Bundle bundle2 = (Bundle) this.d;
                TLObject tLObject7 = (TLObject) this.e;
                ko6 ko6Var2 = on6Var.v0;
                on6Var.g0 = false;
                if (tL_error10 == null) {
                    on6Var.r0 = bundle2;
                    if (tLObject7 instanceof TLRPC.TL_auth_sentCode) {
                        TLRPC.TL_auth_sentCode tL_auth_sentCode = (TLRPC.TL_auth_sentCode) tLObject7;
                        on6Var.s0 = tL_auth_sentCode;
                        TLRPC.auth_SentCodeType auth_sentcodetype = tL_auth_sentCode.type;
                        if (auth_sentcodetype instanceof TLRPC.TL_auth_sentCodeTypeSmsPhrase) {
                            on6Var.j0 = 17;
                        } else if (auth_sentcodetype instanceof TLRPC.TL_auth_sentCodeTypeSmsWord) {
                            on6Var.j0 = 16;
                        }
                        ko6Var2.r1(bundle2, tL_auth_sentCode, true);
                    } else if (tLObject7 instanceof TLRPC.TL_auth_sentCodePaymentRequired) {
                        TLRPC.TL_auth_sentCodePaymentRequired tL_auth_sentCodePaymentRequired = (TLRPC.TL_auth_sentCodePaymentRequired) tLObject7;
                        bundle2.putString("product", tL_auth_sentCodePaymentRequired.store_product);
                        bundle2.putString("phoneHash", tL_auth_sentCodePaymentRequired.phone_code_hash);
                        bundle2.putString("support_email_address", tL_auth_sentCodePaymentRequired.support_email_address);
                        bundle2.putString("support_email_subject", tL_auth_sentCodePaymentRequired.support_email_subject);
                        bundle2.putString("currency", tL_auth_sentCodePaymentRequired.currency);
                        bundle2.putInt("premium_days", tL_auth_sentCodePaymentRequired.premium_days);
                        bundle2.putLong("amount", tL_auth_sentCodePaymentRequired.amount);
                        ko6Var2.L1(18, true, bundle2, true);
                    }
                } else {
                    String str10 = tL_error10.text;
                    if (str10 != null) {
                        if (str10.contains("PHONE_NUMBER_INVALID")) {
                            ko6Var2.A1(hi6.M0(2131745710, null), hi6.M0(2131748900, null));
                        } else if (!tL_error10.text.contains("PHONE_CODE_EMPTY") && !tL_error10.text.contains("PHONE_CODE_INVALID")) {
                            if (tL_error10.text.contains("PHONE_CODE_EXPIRED")) {
                                on6Var.c(true);
                                ko6Var2.L1(0, true, null, true);
                                ko6Var2.A1(hi6.M0(2131745710, null), hi6.M0(2131751980, null));
                            } else if (tL_error10.text.startsWith("FLOOD_WAIT")) {
                                ko6Var2.A1(hi6.M0(2131745710, null), hi6.M0(2131750641, null));
                            } else if (tL_error10.code != -1000) {
                                ko6Var2.A1(hi6.M0(2131745710, null), hi6.M0(2131751064, null) + "\n" + tL_error10.text);
                            }
                        } else {
                            ko6Var2.A1(hi6.M0(2131745710, null), hi6.M0(2131748904, null));
                        }
                    }
                }
                on6Var.x(false);
                return;
            case 20:
                ((un6) this.b).n((String) this.c, (String) this.d, (String) this.e);
                return;
            case 21:
                rx8 rx8Var = (rx8) this.c;
                bi3 bi3Var = (bi3) this.d;
                ko6 ko6Var3 = ((un6) this.b).w;
                ko6Var3.e = true;
                mj0.h().c(rx8Var.c, new dx(bi3Var, (byte) 10));
                mj0.h().h = new sn6(bi3Var, (byte) 0);
                mj0 h = mj0.h();
                Activity parentActivity = ko6Var3.getParentActivity();
                i5 = ((e) ko6Var3).currentAccount;
                k5 a2 = k5.a(i5);
                u37 u37Var = new u37((byte) 7, false);
                u37Var.T(rx8Var);
                h.k(parentActivity, a2, (TLRPC.TL_inputStorePaymentAuthCode) this.e, Collections.singletonList(u37Var.h()));
                return;
            case 22:
                jo6 jo6Var = (jo6) this.b;
                TLRPC.TL_error tL_error11 = (TLRPC.TL_error) this.c;
                TLObject tLObject8 = (TLObject) this.d;
                String str11 = (String) this.e;
                jo6Var.N = false;
                ko6 ko6Var4 = jo6Var.h0;
                ko6Var4.M1(false, true);
                if (tL_error11 == null) {
                    TL_account.Password password = (TL_account.Password) tLObject8;
                    if (!TwoStepVerificationActivity.c0(password, true)) {
                        dk.u0(ko6Var4.getParentActivity(), hi6.M0(2131743378, "UpdateAppAlert"), true);
                        return;
                    }
                    Bundle bundle3 = new Bundle();
                    SerializedData serializedData = new SerializedData(password.getObjectSize());
                    password.serializeToStream(serializedData);
                    bundle3.putString("password", Utilities.f(serializedData.toByteArray()));
                    bundle3.putString("phoneFormated", str11);
                    ko6Var4.L1(6, true, bundle3, false);
                    return;
                }
                ko6Var4.A1(hi6.M0(2131745710, null), tL_error11.text);
                return;
            case 23:
                ws6 ws6Var = (ws6) this.b;
                ArrayList arrayList12 = (ArrayList) this.d;
                boolean[] zArr = (boolean[]) this.e;
                ((boolean[]) this.c)[0] = true;
                bm.r(ws6Var.R);
                for (int i18 = 0; i18 < arrayList12.size(); i18++) {
                    ((TL_stories.StoryItem) arrayList12.get(i18)).pinned = zArr[i18];
                }
                ws6Var.getMessagesController().O1().q0(ws6Var.e, arrayList12, false);
                return;
            case 24:
                try {
                    bm.f3(new gb5((MediaController) this.b, (String) this.d, MediaController.getWaveform((String) this.c), (ab7) this.e, (byte) 25));
                    return;
                } catch (Exception e4) {
                    bg4.g(e4, true);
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
                v8a v8aVar = (v8a) this.e;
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
                v8aVar.a(arrayList15);
                return;
        }
    }

    public gb5(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }
}
