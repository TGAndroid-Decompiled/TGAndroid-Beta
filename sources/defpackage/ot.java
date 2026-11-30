package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Bundle;
import android.os.CancellationSignal;
import android.text.TextUtils;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.credentials.playservices.CredentialProviderPlayServicesImpl;
import com.google.android.gms.tasks.OnFailureListener;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.NotificationsCustomSettingsActivity;
import org.telegram.ui.TwoStepVerificationActivity;
import org.telegram.ui.Wallet.c;
import org.telegram.ui.o;
import org.webrtc.MediaConstraints;
import org.webrtc.NativeLifecycleLock;
import org.webrtc.PeerConnection;
import org.webrtc.PeerConnectionFactory;
import org.webrtc.SSLCertificateVerifier;
public final class ot implements fd, ak3, hj, OnFailureListener, ud3, it7, nu6, NativeLifecycleLock.NativeCallable, NativeLifecycleLock.NativePointerCallable, ph7, hgc, ci0 {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;

    public ot(LaunchActivity launchActivity, e eVar, String str, String str2) {
        this.a = (byte) 13;
        this.b = launchActivity;
        this.e = eVar;
        this.c = str;
        this.d = str2;
    }

    @Override
    public final boolean E() {
        byte b = this.a;
        return false;
    }

    @Override
    public final void b(String str, ArrayList arrayList) {
        int intValue;
        ArrayList arrayList2;
        byte b = this.a;
        Object obj = this.e;
        Object obj2 = this.d;
        Object obj3 = this.c;
        Object obj4 = this.b;
        switch (b) {
            case 15:
                qu6 qu6Var = (qu6) obj4;
                ou6 ou6Var = (ou6) obj3;
                pu6 pu6Var = (pu6) obj2;
                ngc ngcVar = (ngc) obj;
                HashMap hashMap = qu6Var.S1;
                if (hashMap.containsKey(ou6Var)) {
                    StringBuilder sb = new StringBuilder();
                    int size = arrayList.size();
                    int i = 0;
                    while (i < size) {
                        Object obj5 = arrayList.get(i);
                        i++;
                        mu6 mu6Var = (mu6) obj5;
                        if (!TextUtils.isEmpty(mu6Var.a) && !mu6Var.a.startsWith("animated_")) {
                            sb.append(mu6Var.a);
                        }
                    }
                    TLRPC.TL_messages_searchStickers tL_messages_searchStickers = new TLRPC.TL_messages_searchStickers();
                    boolean z = ou6Var.a;
                    String str2 = ou6Var.b;
                    tL_messages_searchStickers.emojis = z;
                    if (!TextUtils.isEmpty(str2)) {
                        tL_messages_searchStickers.lang_code.add(str2);
                    }
                    tL_messages_searchStickers.emoticon = sb.toString();
                    tL_messages_searchStickers.q = ou6Var.c;
                    tL_messages_searchStickers.limit = 100;
                    if (pu6Var == null) {
                        intValue = 0;
                    } else {
                        intValue = pu6Var.b.intValue();
                    }
                    tL_messages_searchStickers.offset = intValue;
                    hashMap.put(ou6Var, Integer.valueOf(qu6Var.getConnectionsManager().sendRequestTyped(tL_messages_searchStickers, new ic((byte) 0), new nu0(qu6Var, ou6Var, pu6Var, ngcVar, (byte) 11))));
                    return;
                }
                return;
            case 19:
                ArrayList arrayList3 = (ArrayList) obj3;
                ArrayList arrayList4 = (ArrayList) obj2;
                Runnable runnable = (Runnable) obj;
                TLRPC.messages_AvailableEffects E0 = ef7.s1(((f5a) obj4).W).E0();
                HashSet hashSet = new HashSet();
                if (E0 != null) {
                    for (int i2 = 0; i2 < arrayList.size(); i2++) {
                        try {
                            if (!((mu6) arrayList.get(i2)).a.startsWith("animated_")) {
                                String c = bw3.c(((mu6) arrayList.get(i2)).a);
                                for (int i3 = 0; i3 < E0.effects.size(); i3++) {
                                    TLRPC.TL_availableEffect tL_availableEffect = E0.effects.get(i3);
                                    if (!hashSet.contains(Long.valueOf(tL_availableEffect.id)) && (tL_availableEffect.emoticon.contains(c) || c.contains(tL_availableEffect.emoticon))) {
                                        if (tL_availableEffect.effect_animation_id == 0) {
                                            arrayList2 = arrayList3;
                                        } else {
                                            arrayList2 = arrayList4;
                                        }
                                        arrayList2.add(k89.e(tL_availableEffect));
                                        hashSet.add(Long.valueOf(tL_availableEffect.id));
                                    }
                                }
                            }
                        } catch (Exception unused) {
                        }
                    }
                }
                runnable.run();
                return;
            default:
                HashMap hashMap2 = (HashMap) obj4;
                HashMap hashMap3 = (HashMap) obj3;
                ArrayList arrayList5 = (ArrayList) obj2;
                Runnable runnable2 = (Runnable) obj;
                int size2 = arrayList.size();
                for (int i4 = 0; i4 < size2; i4++) {
                    String str3 = ((mu6) arrayList.get(i4)).a;
                    ArrayList arrayList6 = (ArrayList) hashMap2.get(str3);
                    if (arrayList6 != null && !arrayList6.isEmpty() && !hashMap3.containsKey(arrayList6)) {
                        hashMap3.put(arrayList6, str3);
                        arrayList5.add(arrayList6);
                    }
                }
                runnable2.run();
                return;
        }
    }

    @Override
    public final void c(gi0 gi0Var, List list) {
        byte b = this.a;
        Object obj = this.e;
        Object obj2 = this.d;
        Object obj3 = this.c;
        Object obj4 = this.b;
        switch (b) {
            case 24:
                hl.d3(new k5a((e1b) obj4, list, (af2) obj3, (TLRPC.TL_inputStorePaymentStarsGiveaway) obj2, gi0Var, (Activity) obj, (byte) 6));
                return;
            default:
                hl.d3(new o0b(list, (ggc) obj4, (TLRPC.TL_inputStorePaymentStarsTopup) obj3, (TL_stars.TL_starsTopupOption) obj2, (Activity) obj, (byte) 0));
                return;
        }
    }

    @Override
    public final Object call(long j) {
        PeerConnection lambda$createPeerConnectionInternal$0;
        lambda$createPeerConnectionInternal$0 = PeerConnectionFactory.lambda$createPeerConnectionInternal$0((PeerConnection.Observer) this.b, (PeerConnection.RTCConfiguration) this.c, (MediaConstraints) this.d, (SSLCertificateVerifier) this.e, j);
        return lambda$createPeerConnectionInternal$0;
    }

    @Override
    public final void e(kt7 kt7Var, int i) {
        lb5 lb5Var = (lb5) this.b;
        kt7 kt7Var2 = (kt7) this.c;
        w95 w95Var = (w95) this.d;
        x95 x95Var = (x95) this.e;
        try {
            lb5Var.c.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
        jj.g(lb5Var.M1, lb5Var.L1, 0L, 604800L, 2, kt7Var2, w95Var, x95Var);
    }

    @Override
    public final Object g(Integer num, Object obj) {
        Context context = (Context) this.b;
        int[] iArr = (int[]) this.c;
        trb trbVar = (trb) this.d;
        fnb fnbVar = (fnb) this.e;
        Float f = (Float) obj;
        LinearLayout i = jl9.i(context, 1);
        LinearLayout linearLayout = new LinearLayout(context);
        i.addView(linearLayout, rwe.t(-2, -2, 1, 0, 0, 0, 0));
        ImageView imageView = new ImageView(context);
        imageView.setImageResource(iArr[num.intValue() - 1]);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        linearLayout.addView(imageView, rwe.o(24, 24));
        if (num.intValue() == 7) {
            for (int i2 = 0; i2 < 2; i2++) {
                ImageView imageView2 = new ImageView(context);
                imageView2.setImageResource(iArr[num.intValue() - 1]);
                imageView2.setScaleType(ImageView.ScaleType.CENTER);
                linearLayout.addView(imageView2, rwe.o(24, 24));
            }
        }
        TextView textView = new TextView(context);
        textView.setTypeface(hl.o1("fonts/num.otf"));
        vsb.X(textView, xrb.j5, trbVar);
        StringBuilder sb = new StringBuilder("x");
        int i3 = (f.floatValue() > 0.0f ? 1 : (f.floatValue() == 0.0f ? 0 : -1));
        Object obj2 = f;
        if (i3 <= 0) {
            obj2 = "0";
        }
        sb.append(obj2);
        textView.setText(sb.toString());
        textView.setTextSize(1, 13.0f);
        textView.setGravity(17);
        i.addView(textView, rwe.k(0.0f, 3.0f, 0.0f, 0.0f, -1, -2));
        return new cnb(fnbVar, i, false);
    }

    @Override
    public final defpackage.yc9 k(int r17, defpackage.r5c r18, int[] r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ot.k(int, r5c, int[]):yc9");
    }

    @Override
    public final void onFailure(final Exception exc) {
        byte b = this.a;
        Object obj = this.e;
        Object obj2 = this.d;
        Object obj3 = this.c;
        Object obj4 = this.b;
        switch (b) {
            case 9:
                final b23 b23Var = (b23) obj3;
                final Executor executor = (Executor) obj2;
                final s23 s23Var = (s23) obj;
                exc.getClass();
                us4 us4Var = new us4(b23Var, exc, executor, s23Var) {
                    public final Exception a;
                    public final Executor b;
                    public final s23 c;

                    {
                        this.a = exc;
                        this.b = executor;
                        this.c = s23Var;
                    }

                    @Override
                    public final Object invoke() {
                        Object f13Var;
                        Exception exc2 = this.a;
                        if (exc2 instanceof ao) {
                            int statusCode = ((ao) exc2).getStatusCode();
                            if (statusCode == 16) {
                                f13Var = new e13(exc2.getMessage());
                            } else if (statusCode == 17) {
                                f13Var = new f13("API is not supported: " + exc2.getMessage(), (byte) 3);
                            } else if (statusCode == 8) {
                                f13Var = new j13(exc2.getMessage());
                            } else if (b33.b.contains(Integer.valueOf(statusCode))) {
                                f13Var = new i13(exc2.getMessage());
                            } else {
                                f13Var = new f13("Conditional create failed, failure: " + exc2.getMessage(), (byte) 2);
                            }
                        } else if (exc2 instanceof cec) {
                            f13Var = new f13("API is unsupported", (byte) 3);
                        } else {
                            f13Var = new f13("Conditional create failed, failure: " + exc2, (byte) 2);
                        }
                        this.b.execute(new mv2(this.c, f13Var, (byte) 13));
                        return edc.a;
                    }
                };
                CredentialProviderPlayServicesImpl.Companion.getClass();
                if (!o33.a((CancellationSignal) obj4)) {
                    us4Var.invoke();
                    return;
                }
                return;
            default:
                CredentialProviderPlayServicesImpl.runFallbackClearCredFlow$lambda$27((CredentialProviderPlayServicesImpl) obj4, (CancellationSignal) obj3, (Executor) obj2, (s23) obj, exc);
                return;
        }
    }

    @Override
    public final boolean q(gk3 gk3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, r3c r3cVar) {
        long j;
        String H;
        long j2;
        TLRPC.TL_document tL_document;
        byte b = this.a;
        Object obj = this.e;
        Object obj2 = this.c;
        Object obj3 = this.d;
        Object obj4 = this.b;
        switch (b) {
            case 1:
                i20 i20Var = (i20) obj4;
                ArrayList arrayList2 = (ArrayList) obj2;
                TLRPC.TL_document tL_document2 = (TLRPC.TL_document) obj3;
                a77 a77Var = (a77) obj;
                if (arrayList.size() <= 1) {
                    j = 0;
                    if (((th7) arrayList.get(0)).a != wec.h(i20Var.a).e() && charSequence == null && arrayList2 != null) {
                        th7 th7Var = (th7) arrayList.get(0);
                        long j3 = th7Var.a;
                        Bundle l = ls2.l("scrollToTopOnResume", true);
                        if (ig3.B(j3)) {
                            l.putInt("enc_id", (int) (j3 & 4294967295L));
                        } else if (ig3.D(j3)) {
                            l.putLong("user_id", j3);
                        } else {
                            l.putLong("chat_id", -j3);
                        }
                        cv1 cv1Var = new cv1(l);
                        if (th7Var.b != 0) {
                            up4.a(cv1Var, th7Var);
                        }
                        if (i20Var.z2.u0(cv1Var, true, false)) {
                            cv1Var.bc(arrayList2);
                            if (th7Var.b != 0) {
                                gk3Var.removeSelfFromStack();
                            }
                        } else {
                            gk3Var.finishFragment();
                        }
                        return true;
                    }
                } else {
                    j = 0;
                }
                int i3 = 0;
                while (i3 < arrayList.size()) {
                    long j4 = ((th7) arrayList.get(i3)).a;
                    if (charSequence != null) {
                        j2 = j4;
                        kba.B(i20Var.a).q0(iba.b(charSequence.toString(), j2, null, null, null, true, null, null, null, true, 0, 0, null, false));
                    } else {
                        j2 = j4;
                    }
                    int i4 = i20Var.a;
                    if (arrayList2 != null) {
                        kba.B(i4).p0(arrayList2, j2, false, false, true, 0, 0, null, -1, 0L, 0L, null);
                        tL_document = tL_document2;
                    } else {
                        tL_document = tL_document2;
                        kba.B(i4).q0(iba.e(tL_document, null, a77Var.k.attachPath, j2, null, null, null, null, null, z2, i, 0, 0, i20Var.p2, false));
                    }
                    i3++;
                    tL_document2 = tL_document;
                }
                gk3Var.finishFragment();
                e Q = LaunchActivity.Q();
                if (Q != null) {
                    e31 b0 = e31.b0(Q);
                    if (arrayList.size() == 1 && ((th7) arrayList.get(0)).a == wec.h(i20Var.a).e()) {
                        H = xd6.M0(2131750451, null);
                    } else if (arrayList.size() == 1 && ((th7) arrayList.get(0)).a > j) {
                        H = xd6.a0(null, null, 2131750450, ig3.s(((th7) arrayList.get(0)).a));
                    } else if (arrayList.size() == 1 && ((th7) arrayList.get(0)).a < j) {
                        H = xd6.a0(null, null, 2131750455, ig3.s(((th7) arrayList.get(0)).a));
                    } else {
                        H = xd6.H(',', "FwdMessageToManyChats", arrayList.size());
                    }
                    b0.Q(2131624029, 36, H).j();
                }
                return true;
            case 2:
                TLRPC.User user = (TLRPC.User) obj3;
                String str = (String) obj2;
                ox7 ox7Var = (ox7) obj;
                xw0 xw0Var = ((sw0) obj4).d;
                long j5 = ((th7) arrayList.get(0)).a;
                Bundle l2 = ls2.l("scrollToTopOnResume", true);
                if (ig3.B(j5)) {
                    l2.putInt("enc_id", (int) (j5 & 4294967295L));
                } else if (ig3.D(j5)) {
                    l2.putLong("user_id", j5);
                } else {
                    l2.putLong("chat_id", -j5);
                }
                l2.putString("start_text", "@" + jfc.p(user) + " " + str);
                Activity activity = xw0Var.m0;
                if (activity instanceof LaunchActivity) {
                    e lastFragment = ((LaunchActivity) activity).N().getLastFragment();
                    if (ef7.s1(xw0Var.I).C(l2, lastFragment, null, null)) {
                        ox7Var.dismiss();
                        xw0Var.e0 = true;
                        hl.r(xw0Var.v0);
                        xw0Var.E.f();
                        lq7.f(xw0Var.I).n(xw0Var, 115);
                        lq7.e().n(xw0Var, 268);
                        lq7.f(xw0Var.I).n(xw0Var, 237);
                        if (!xw0Var.R0) {
                            xw0.f(xw0Var);
                            xw0Var.R0 = true;
                        }
                        wm5 wm5Var = new wm5(new cv1(l2));
                        wm5Var.b = true;
                        lastFragment.presentFragment(wm5Var);
                    }
                }
                return true;
            default:
                TLRPC.User user2 = (TLRPC.User) obj3;
                String str2 = (String) obj2;
                ox7 ox7Var2 = (ox7) obj;
                s12 s12Var = ((x02) obj4).e;
                long j6 = ((th7) arrayList.get(0)).a;
                Bundle l3 = ls2.l("scrollToTopOnResume", true);
                if (ig3.B(j6)) {
                    l3.putInt("enc_id", (int) (j6 & 4294967295L));
                } else if (ig3.D(j6)) {
                    l3.putLong("user_id", j6);
                } else {
                    l3.putLong("chat_id", -j6);
                }
                l3.putString("start_text", "@" + jfc.p(user2) + " " + str2);
                e eVar = s12Var.Z1;
                if (ef7.s1(s12Var.G3).C(l3, eVar, null, null)) {
                    ox7Var2.dismiss();
                    s12Var.a(true);
                    wm5 wm5Var2 = new wm5(new cv1(l3));
                    wm5Var2.b = true;
                    eVar.presentFragment(wm5Var2);
                }
                return true;
        }
    }

    @Override
    public final void run(long j) {
        byte b = this.a;
        Object obj = this.e;
        Object obj2 = this.d;
        Object obj3 = this.c;
        Object obj4 = this.b;
        switch (b) {
            case 21:
                u5a u5aVar = (u5a) obj4;
                TLRPC.User user = (TLRPC.User) obj3;
                TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP = (TLRPC.TL_inputCheckPasswordSRP) obj2;
                TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) obj;
                if (j != 0) {
                    u5aVar.S1 = ef7.s1(u5aVar.a).M0(Long.valueOf(j));
                    u5aVar.Z0(user, tL_inputCheckPasswordSRP, twoStepVerificationActivity);
                    return;
                }
                return;
            default:
                kba kbaVar = (kba) obj4;
                Uri uri = (Uri) obj3;
                ArrayList arrayList = (ArrayList) obj2;
                j36 j36Var = (j36) obj;
                if (j != 0) {
                    kbaVar.P(-j, uri, arrayList, j36Var);
                    return;
                } else {
                    j36Var.run(0L);
                    return;
                }
        }
    }

    @Override
    public final boolean s(gk3 gk3Var) {
        byte b = this.a;
        return false;
    }

    @Override
    public final void u(id idVar, int i) {
        byte b = this.a;
        String str = null;
        Object obj = this.e;
        Object obj2 = this.d;
        Object obj3 = this.c;
        Object obj4 = this.b;
        switch (b) {
            case 0:
                ((o) obj4).P((String) obj3, (String) obj2, (vt) obj);
                return;
            case 4:
                ((cv1) obj4).k9((TLRPC.User) obj3, (AtomicBoolean) obj2, (TLRPC.TL_attachMenuBot) obj);
                return;
            case 13:
                String str2 = (String) obj2;
                String str3 = LaunchActivity.C1;
                eo7 eo7Var = new eo7((e) obj, (LaunchActivity) obj4);
                eo7Var.I0((String) obj3, false);
                if (str2 != null) {
                    String[] split = str2.split(" ", 2);
                    String str4 = split[0];
                    if (split.length > 1) {
                        str = split[1];
                    }
                    mx7 mx7Var = eo7Var.m1;
                    if (mx7Var != null) {
                        mx7Var.getEditText().setText(str4);
                    } else {
                        eo7Var.D1 = str4;
                    }
                    mx7 mx7Var2 = eo7Var.n1;
                    if (mx7Var2 != null) {
                        mx7Var2.getEditText().setText(str);
                    } else {
                        eo7Var.E1 = str;
                    }
                }
                eo7Var.show();
                return;
            case 14:
                ((ak6) obj4).v1((String) obj3, (String) obj2, (String) obj);
                return;
            case 16:
                NotificationsCustomSettingsActivity notificationsCustomSettingsActivity = (NotificationsCustomSettingsActivity) obj4;
                notificationsCustomSettingsActivity.getClass();
                SharedPreferences.Editor edit = ((SharedPreferences) obj2).edit();
                edit.putBoolean((String) obj3, ((boolean[]) obj)[0]);
                edit.apply();
                notificationsCustomSettingsActivity.p0(true);
                notificationsCustomSettingsActivity.getNotificationsController().b0(notificationsCustomSettingsActivity.s);
                return;
            case 26:
                r3c r3cVar = (r3c) obj4;
                HashSet hashSet = (HashSet) obj3;
                HashSet hashSet2 = new HashSet();
                r3cVar.B0 = hashSet2;
                hashSet2.addAll(hashSet);
                r3cVar.Y0(true, false);
                e31.b0(r3cVar).U(xd6.J0(hashSet.size(), "TopicsDeleted"), false, new sp4(r3cVar, (byte) 4), new twb(r3cVar, (ArrayList) obj2, (Runnable) obj, (byte) 3)).j();
                r3cVar.C0();
                idVar.dismiss();
                return;
            default:
                nxc nxcVar = (nxc) obj4;
                ch2 ch2Var = (ch2) obj3;
                c cVar = (c) obj2;
                Long l = (Long) obj;
                if (ch2Var.isEnabled()) {
                    boolean b2 = ch2Var.b();
                    ch2Var.setEnabled(false);
                    m01 g = idVar.g(i, true, true);
                    g.d();
                    if (!b2) {
                        cVar.F(false, true, false, new jxc(nxcVar, g, cVar, (byte) 0));
                        return;
                    } else if (cVar.A() < l.longValue()) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, nxcVar.getResourceProvider(), nxcVar.getParentActivity());
                        String M0 = xd6.M0(2131742708, null);
                        id idVar2 = alertDialog$Builder.a;
                        idVar2.S = M0;
                        idVar2.U = xd6.V(null, null, 2131742516, c.r(l.longValue(), false), cVar.q(l.longValue(), true));
                        alertDialog$Builder.g(xd6.M0(2131742706, null), new bv9((byte) 27));
                        alertDialog$Builder.j(xd6.M0(2131742554, null), new dxb(nxcVar, (byte) 18));
                        alertDialog$Builder.o();
                        return;
                    } else {
                        jxc jxcVar = new jxc(nxcVar, g, cVar, (byte) 1);
                        c.S("prepare disable backup");
                        cVar.F(true, false, false, new af2(cVar, jxcVar, (byte) 18));
                        return;
                    }
                }
                return;
        }
    }

    @Override
    public final void y(int i, int i2, boolean z) {
        TLRPC.BotInlineResult botInlineResult;
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.d;
        Object obj3 = this.b;
        switch (b) {
            case 3:
                ((cv1) obj3).G8((TLRPC.TL_document) obj2, (String) obj, this.e, z, i);
                return;
            case 4:
            case 5:
            default:
                ((ax2) obj3).k((TLRPC.Document) obj2, (String) obj, this.e, z, i, i2);
                return;
            case 6:
                h72 h72Var = (h72) obj3;
                h72Var.k0.a((TLRPC.TL_messageMediaPoll) obj, h72Var.P, h72Var.n1, (ArrayList) obj2, z, i, ((Long) this.e).longValue());
                h72Var.b.a(true);
                return;
            case 7:
                ax2 ax2Var = (ax2) obj3;
                TLRPC.Document document = (TLRPC.Document) obj;
                TLRPC.BotInlineResult botInlineResult2 = (TLRPC.BotInlineResult) obj2;
                if (document != null) {
                    botInlineResult = document;
                } else {
                    botInlineResult = botInlineResult2;
                }
                ax2Var.v(botInlineResult, this.e, z, i, i2);
                return;
        }
    }

    public ot(Object obj, Object obj2, Object obj3, String str, byte b) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.c = str;
        this.e = obj3;
    }

    public ot(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }

    @Override
    public final Object call() {
        Boolean lambda$setBitrate$38;
        lambda$setBitrate$38 = ((PeerConnection) this.b).lambda$setBitrate$38((Integer) this.c, (Integer) this.d, (Integer) this.e);
        return lambda$setBitrate$38;
    }
}
