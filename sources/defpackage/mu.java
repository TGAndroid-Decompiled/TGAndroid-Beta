package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Bundle;
import android.os.CancellationSignal;
import android.text.TextUtils;
import android.view.KeyEvent;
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
import org.telegram.tgnet.TLObject;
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
public final class mu implements vd, hm3, bk, OnFailureListener, eg3, jy7, jy6, NativeLifecycleLock.NativeCallable, NativeLifecycleLock.NativePointerCallable, ql7, kmc, lj0 {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;

    public mu(LaunchActivity launchActivity, e eVar, String str, String str2) {
        this.a = (byte) 13;
        this.b = launchActivity;
        this.e = eVar;
        this.c = str;
        this.d = str2;
    }

    @Override
    public final boolean G() {
        byte b = this.a;
        return false;
    }

    @Override
    public final void H(int i, int i2, boolean z) {
        TLRPC.BotInlineResult botInlineResult;
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.d;
        Object obj3 = this.b;
        switch (b) {
            case 3:
                ((gw1) obj3).E8((TLRPC.TL_document) obj2, (String) obj, this.e, z, i);
                return;
            case 4:
            case 5:
            default:
                ((gz2) obj3).k((TLRPC.Document) obj2, (String) obj, this.e, z, i, i2);
                return;
            case 6:
                v82 v82Var = (v82) obj3;
                v82Var.v0.a((TLRPC.TL_messageMediaPoll) obj, v82Var.d0, v82Var.z1, (ArrayList) obj2, z, i, ((Long) this.e).longValue());
                v82Var.d.W(true);
                return;
            case 7:
                gz2 gz2Var = (gz2) obj3;
                TLRPC.Document document = (TLRPC.Document) obj;
                TLRPC.BotInlineResult botInlineResult2 = (TLRPC.BotInlineResult) obj2;
                if (document != null) {
                    botInlineResult = document;
                } else {
                    botInlineResult = botInlineResult2;
                }
                gz2Var.u(botInlineResult, this.e, z, i, i2);
                return;
        }
    }

    @Override
    public final void b(qj0 qj0Var, List list) {
        byte b = this.a;
        Object obj = this.e;
        Object obj2 = this.d;
        Object obj3 = this.c;
        Object obj4 = this.b;
        switch (b) {
            case 24:
                bm.f3(new m6a((a7b) obj4, list, (xg2) obj3, (TLRPC.TL_inputStorePaymentStarsGiveaway) obj2, qj0Var, (Activity) obj));
                return;
            default:
                bm.f3(new k6b((Object) list, (Object) ((jmc) obj4), (TLObject) ((TLRPC.TL_inputStorePaymentStarsTopup) obj3), (TLObject) ((TL_stars.TL_starsTopupOption) obj2), (KeyEvent.Callback) ((Activity) obj), (byte) 1));
                return;
        }
    }

    @Override
    public final Object call(long j) {
        return PeerConnectionFactory.m((PeerConnection.Observer) this.b, (PeerConnection.RTCConfiguration) this.c, (MediaConstraints) this.d, (SSLCertificateVerifier) this.e, j);
    }

    @Override
    public final Object f(Integer num, Object obj) {
        Context context = (Context) this.b;
        int[] iArr = (int[]) this.c;
        rxb rxbVar = (rxb) this.d;
        ctb ctbVar = (ctb) this.e;
        Float f = (Float) obj;
        LinearLayout i = ms9.i(context, 1);
        LinearLayout linearLayout = new LinearLayout(context);
        i.addView(linearLayout, x2f.t(-2, -2, 1, 0, 0, 0, 0));
        ImageView imageView = new ImageView(context);
        imageView.setImageResource(iArr[num.intValue() - 1]);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        linearLayout.addView(imageView, x2f.o(24, 24));
        if (num.intValue() == 7) {
            for (int i2 = 0; i2 < 2; i2++) {
                ImageView imageView2 = new ImageView(context);
                imageView2.setImageResource(iArr[num.intValue() - 1]);
                imageView2.setScaleType(ImageView.ScaleType.CENTER);
                linearLayout.addView(imageView2, x2f.o(24, 24));
            }
        }
        TextView textView = new TextView(context);
        textView.setTypeface(bm.q1("fonts/num.otf"));
        xyb.X(textView, vxb.d5, rxbVar);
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
        i.addView(textView, x2f.k(0.0f, 3.0f, 0.0f, 0.0f, -1, -2));
        return new zsb(ctbVar, i, false);
    }

    @Override
    public final void i(String str, ArrayList arrayList) {
        int intValue;
        ArrayList arrayList2;
        byte b = this.a;
        Object obj = this.e;
        Object obj2 = this.d;
        Object obj3 = this.c;
        Object obj4 = this.b;
        switch (b) {
            case 15:
                my6 my6Var = (my6) obj4;
                ky6 ky6Var = (ky6) obj3;
                ly6 ly6Var = (ly6) obj2;
                qmc qmcVar = (qmc) obj;
                HashMap hashMap = my6Var.S1;
                if (hashMap.containsKey(ky6Var)) {
                    StringBuilder sb = new StringBuilder();
                    int size = arrayList.size();
                    int i = 0;
                    while (i < size) {
                        Object obj5 = arrayList.get(i);
                        i++;
                        iy6 iy6Var = (iy6) obj5;
                        if (!TextUtils.isEmpty(iy6Var.a) && !iy6Var.a.startsWith("animated_")) {
                            sb.append(iy6Var.a);
                        }
                    }
                    TLRPC.TL_messages_searchStickers tL_messages_searchStickers = new TLRPC.TL_messages_searchStickers();
                    boolean z = ky6Var.a;
                    String str2 = ky6Var.b;
                    tL_messages_searchStickers.emojis = z;
                    if (!TextUtils.isEmpty(str2)) {
                        tL_messages_searchStickers.lang_code.add(str2);
                    }
                    tL_messages_searchStickers.emoticon = sb.toString();
                    tL_messages_searchStickers.q = ky6Var.c;
                    tL_messages_searchStickers.limit = 100;
                    if (ly6Var == null) {
                        intValue = 0;
                    } else {
                        intValue = ly6Var.b.intValue();
                    }
                    tL_messages_searchStickers.offset = intValue;
                    hashMap.put(ky6Var, Integer.valueOf(my6Var.getConnectionsManager().sendRequestTyped(tL_messages_searchStickers, new tc((byte) 0), new wv0(my6Var, ky6Var, ly6Var, qmcVar, (byte) 11))));
                    return;
                }
                return;
            case 19:
                ArrayList arrayList3 = (ArrayList) obj3;
                ArrayList arrayList4 = (ArrayList) obj2;
                Runnable runnable = (Runnable) obj;
                TLRPC.messages_AvailableEffects E0 = ij7.s1(((jaa) obj4).W).E0();
                HashSet hashSet = new HashSet();
                if (E0 != null) {
                    for (int i2 = 0; i2 < arrayList.size(); i2++) {
                        try {
                            if (!((iy6) arrayList.get(i2)).a.startsWith("animated_")) {
                                String c = oy3.c(((iy6) arrayList.get(i2)).a);
                                for (int i3 = 0; i3 < E0.effects.size(); i3++) {
                                    TLRPC.TL_availableEffect tL_availableEffect = E0.effects.get(i3);
                                    if (!hashSet.contains(Long.valueOf(tL_availableEffect.id)) && (tL_availableEffect.emoticon.contains(c) || c.contains(tL_availableEffect.emoticon))) {
                                        if (tL_availableEffect.effect_animation_id == 0) {
                                            arrayList2 = arrayList3;
                                        } else {
                                            arrayList2 = arrayList4;
                                        }
                                        arrayList2.add(ud9.e(tL_availableEffect));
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
                    String str3 = ((iy6) arrayList.get(i4)).a;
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
    public final void k(ly7 ly7Var, int i) {
        sf5 sf5Var = (sf5) this.b;
        ly7 ly7Var2 = (ly7) this.c;
        de5 de5Var = (de5) this.d;
        ee5 ee5Var = (ee5) this.e;
        try {
            sf5Var.c.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
        dk.g(sf5Var.I1, sf5Var.H1, 0L, 604800L, 2, ly7Var2, de5Var, ee5Var);
    }

    @Override
    public final void o(de deVar, int i) {
        byte b = this.a;
        String str = null;
        Object obj = this.e;
        Object obj2 = this.d;
        Object obj3 = this.c;
        Object obj4 = this.b;
        switch (b) {
            case 0:
                ((o) obj4).P((String) obj3, (String) obj2, (su) obj);
                return;
            case 4:
                ((gw1) obj4).i9((TLRPC.User) obj3, (AtomicBoolean) obj2, (TLRPC.TL_attachMenuBot) obj);
                return;
            case 13:
                String str2 = (String) obj2;
                String str3 = LaunchActivity.D1;
                bs7 bs7Var = new bs7((e) obj, (LaunchActivity) obj4);
                bs7Var.C0((String) obj3, false);
                if (str2 != null) {
                    String[] split = str2.split(" ", 2);
                    String str4 = split[0];
                    if (split.length > 1) {
                        str = split[1];
                    }
                    s28 s28Var = bs7Var.i1;
                    if (s28Var != null) {
                        s28Var.getEditText().setText(str4);
                    } else {
                        bs7Var.z1 = str4;
                    }
                    s28 s28Var2 = bs7Var.j1;
                    if (s28Var2 != null) {
                        s28Var2.getEditText().setText(str);
                    } else {
                        bs7Var.A1 = str;
                    }
                }
                bs7Var.show();
                return;
            case 14:
                ((io6) obj4).x1((String) obj3, (String) obj2, (String) obj);
                return;
            case 16:
                NotificationsCustomSettingsActivity notificationsCustomSettingsActivity = (NotificationsCustomSettingsActivity) obj4;
                notificationsCustomSettingsActivity.getClass();
                SharedPreferences.Editor edit = ((SharedPreferences) obj2).edit();
                edit.putBoolean((String) obj3, ((boolean[]) obj)[0]);
                edit.apply();
                notificationsCustomSettingsActivity.r0(true);
                notificationsCustomSettingsActivity.getNotificationsController().b0(notificationsCustomSettingsActivity.s);
                return;
            case 26:
                s9c s9cVar = (s9c) obj4;
                HashSet hashSet = (HashSet) obj3;
                HashSet hashSet2 = new HashSet();
                s9cVar.B0 = hashSet2;
                hashSet2.addAll(hashSet);
                s9cVar.a1(true, false);
                m41.b0(s9cVar).U(fi6.J0(hashSet.size(), "TopicsDeleted"), false, new ks4(s9cVar, (byte) 4), new ytb(s9cVar, (ArrayList) obj2, (Runnable) obj, (byte) 8)).j();
                s9cVar.E0();
                deVar.dismiss();
                return;
            default:
                n3d n3dVar = (n3d) obj4;
                dj2 dj2Var = (dj2) obj3;
                c cVar = (c) obj2;
                Long l = (Long) obj;
                if (dj2Var.isEnabled()) {
                    boolean b2 = dj2Var.b();
                    dj2Var.setEnabled(false);
                    u11 h = deVar.h(i, true, true);
                    h.d();
                    if (!b2) {
                        cVar.F(false, true, false, new j3d(n3dVar, h, cVar, (byte) 0));
                        return;
                    } else if (cVar.A() < l.longValue()) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, n3dVar.getResourceProvider(), n3dVar.getParentActivity());
                        String M0 = fi6.M0(2131742618, null);
                        de deVar2 = alertDialog$Builder.a;
                        deVar2.S = M0;
                        deVar2.U = fi6.V(null, null, 2131742423, c.r(l.longValue(), false), cVar.q(l.longValue(), true));
                        alertDialog$Builder.g(fi6.M0(2131742616, null), new gja((byte) 3));
                        alertDialog$Builder.j(fi6.M0(2131742461, null), new v2c(n3dVar, (byte) 19));
                        alertDialog$Builder.o();
                        return;
                    } else {
                        j3d j3dVar = new j3d(n3dVar, h, cVar, (byte) 1);
                        c.S("prepare disable backup");
                        cVar.F(true, false, false, new xg2(cVar, j3dVar, (byte) 17));
                        return;
                    }
                }
                return;
        }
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
                final k43 k43Var = (k43) obj3;
                final Executor executor = (Executor) obj2;
                final a53 a53Var = (a53) obj;
                exc.getClass();
                ov4 ov4Var = new ov4(k43Var, exc, executor, a53Var) {
                    public final Exception a;
                    public final Executor b;
                    public final a53 c;

                    {
                        this.a = exc;
                        this.b = executor;
                        this.c = a53Var;
                    }

                    @Override
                    public final Object invoke() {
                        Object n33Var;
                        Exception exc2 = this.a;
                        if (exc2 instanceof bp) {
                            int statusCode = ((bp) exc2).getStatusCode();
                            if (statusCode == 16) {
                                n33Var = new m33(exc2.getMessage());
                            } else if (statusCode == 17) {
                                n33Var = new n33("API is not supported: " + exc2.getMessage(), (byte) 3);
                            } else if (statusCode == 8) {
                                n33Var = new r33(exc2.getMessage());
                            } else if (k53.b.contains(Integer.valueOf(statusCode))) {
                                n33Var = new q33(exc2.getMessage());
                            } else {
                                n33Var = new n33("Conditional create failed, failure: " + exc2.getMessage(), (byte) 2);
                            }
                        } else if (exc2 instanceof dkc) {
                            n33Var = new n33("API is unsupported", (byte) 3);
                        } else {
                            n33Var = new n33("Conditional create failed, failure: " + exc2, (byte) 2);
                        }
                        this.b.execute(new ty2(this.c, n33Var, (byte) 11));
                        return fjc.a;
                    }
                };
                CredentialProviderPlayServicesImpl.Companion.getClass();
                if (!y53.a((CancellationSignal) obj4)) {
                    ov4Var.invoke();
                    return;
                }
                return;
            default:
                CredentialProviderPlayServicesImpl.$r8$lambda$ZiuN7M7j6nhSxISGIiu1ycEfVYw((CredentialProviderPlayServicesImpl) obj4, (CancellationSignal) obj3, (Executor) obj2, (a53) obj, exc);
                return;
        }
    }

    @Override
    public final defpackage.fi9 q(int r17, defpackage.sbc r18, int[] r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mu.q(int, sbc, int[]):fi9");
    }

    @Override
    public final boolean r(nm3 nm3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, s9c s9cVar) {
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
                p30 p30Var = (p30) obj4;
                ArrayList arrayList2 = (ArrayList) obj2;
                TLRPC.TL_document tL_document2 = (TLRPC.TL_document) obj3;
                xa7 xa7Var = (xa7) obj;
                if (arrayList.size() <= 1) {
                    j = 0;
                    if (((vl7) arrayList.get(0)).a != wkc.h(p30Var.a).e() && charSequence == null && arrayList2 != null) {
                        vl7 vl7Var = (vl7) arrayList.get(0);
                        long j3 = vl7Var.a;
                        Bundle j4 = zu2.j("scrollToTopOnResume", true);
                        if (ri3.B(j3)) {
                            j4.putInt("enc_id", (int) (j3 & 4294967295L));
                        } else if (ri3.D(j3)) {
                            j4.putLong("user_id", j3);
                        } else {
                            j4.putLong("chat_id", -j3);
                        }
                        gw1 gw1Var = new gw1(j4);
                        if (vl7Var.b != 0) {
                            ms4.a(gw1Var, vl7Var);
                        }
                        if (p30Var.v2.u0(gw1Var, true, false)) {
                            gw1Var.bc(arrayList2);
                            if (vl7Var.b != 0) {
                                nm3Var.removeSelfFromStack();
                            }
                        } else {
                            nm3Var.finishFragment();
                        }
                        return true;
                    }
                } else {
                    j = 0;
                }
                int i3 = 0;
                while (i3 < arrayList.size()) {
                    long j5 = ((vl7) arrayList.get(i3)).a;
                    if (charSequence != null) {
                        j2 = j5;
                        nga.B(p30Var.a).q0(lga.b(charSequence.toString(), j2, null, null, null, true, null, null, null, true, 0, 0, null, false));
                    } else {
                        j2 = j5;
                    }
                    int i4 = p30Var.a;
                    if (arrayList2 != null) {
                        nga.B(i4).p0(arrayList2, j2, false, false, true, 0, 0, null, -1, 0L, 0L, null);
                        tL_document = tL_document2;
                    } else {
                        tL_document = tL_document2;
                        nga.B(i4).q0(lga.e(tL_document, null, xa7Var.k.attachPath, j2, null, null, null, null, null, z2, i, 0, 0, p30Var.l2, false));
                    }
                    i3++;
                    tL_document2 = tL_document;
                }
                nm3Var.finishFragment();
                e Q = LaunchActivity.Q();
                if (Q != null) {
                    m41 b0 = m41.b0(Q);
                    if (arrayList.size() == 1 && ((vl7) arrayList.get(0)).a == wkc.h(p30Var.a).e()) {
                        H = fi6.M0(2131750449, null);
                    } else if (arrayList.size() == 1 && ((vl7) arrayList.get(0)).a > j) {
                        H = fi6.a0(null, null, 2131750448, ri3.s(((vl7) arrayList.get(0)).a));
                    } else if (arrayList.size() == 1 && ((vl7) arrayList.get(0)).a < j) {
                        H = fi6.a0(null, null, 2131750453, ri3.s(((vl7) arrayList.get(0)).a));
                    } else {
                        H = fi6.H(',', "FwdMessageToManyChats", arrayList.size());
                    }
                    b0.Q(2131624029, 36, H).j();
                }
                return true;
            case 2:
                TLRPC.User user = (TLRPC.User) obj3;
                String str = (String) obj2;
                u28 u28Var = (u28) obj;
                fy0 fy0Var = ((ay0) obj4).d;
                long j6 = ((vl7) arrayList.get(0)).a;
                Bundle j7 = zu2.j("scrollToTopOnResume", true);
                if (ri3.B(j6)) {
                    j7.putInt("enc_id", (int) (j6 & 4294967295L));
                } else if (ri3.D(j6)) {
                    j7.putLong("user_id", j6);
                } else {
                    j7.putLong("chat_id", -j6);
                }
                j7.putString("start_text", "@" + klc.p(user) + " " + str);
                Activity activity = fy0Var.m0;
                if (activity instanceof LaunchActivity) {
                    e lastFragment = ((LaunchActivity) activity).N().getLastFragment();
                    if (ij7.s1(fy0Var.I).C(j7, lastFragment, null, null)) {
                        u28Var.dismiss();
                        fy0Var.e0 = true;
                        bm.r(fy0Var.v0);
                        fy0Var.E.f();
                        ov7.f(fy0Var.I).n(fy0Var, 117);
                        ov7.e().n(fy0Var, 270);
                        ov7.f(fy0Var.I).n(fy0Var, 239);
                        if (!fy0Var.R0) {
                            super/*android.app.Dialog*/.dismiss();
                            fy0Var.R0 = true;
                        }
                        ar5 ar5Var = new ar5(new gw1(j7));
                        ar5Var.b = true;
                        lastFragment.presentFragment(ar5Var);
                    }
                }
                return true;
            default:
                TLRPC.User user2 = (TLRPC.User) obj3;
                String str2 = (String) obj2;
                u28 u28Var2 = (u28) obj;
                b32 b32Var = ((a22) obj4).e;
                long j8 = ((vl7) arrayList.get(0)).a;
                Bundle j9 = zu2.j("scrollToTopOnResume", true);
                if (ri3.B(j8)) {
                    j9.putInt("enc_id", (int) (j8 & 4294967295L));
                } else if (ri3.D(j8)) {
                    j9.putLong("user_id", j8);
                } else {
                    j9.putLong("chat_id", -j8);
                }
                j9.putString("start_text", "@" + klc.p(user2) + " " + str2);
                e eVar = b32Var.k1;
                if (ij7.s1(b32Var.N2).C(j9, eVar, null, null)) {
                    u28Var2.dismiss();
                    b32Var.W(true);
                    ar5 ar5Var2 = new ar5(new gw1(j9));
                    ar5Var2.b = true;
                    eVar.presentFragment(ar5Var2);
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
                xaa xaaVar = (xaa) obj4;
                TLRPC.User user = (TLRPC.User) obj3;
                TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP = (TLRPC.TL_inputCheckPasswordSRP) obj2;
                TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) obj;
                if (j != 0) {
                    xaaVar.O1 = ij7.s1(xaaVar.a).M0(Long.valueOf(j));
                    xaaVar.T0(user, tL_inputCheckPasswordSRP, twoStepVerificationActivity);
                    return;
                }
                return;
            default:
                nga ngaVar = (nga) obj4;
                Uri uri = (Uri) obj3;
                ArrayList arrayList = (ArrayList) obj2;
                o76 o76Var = (o76) obj;
                if (j != 0) {
                    ngaVar.P(-j, uri, arrayList, o76Var);
                    return;
                } else {
                    o76Var.run(0L);
                    return;
                }
        }
    }

    @Override
    public final boolean u(nm3 nm3Var) {
        byte b = this.a;
        return false;
    }

    public mu(Object obj, Object obj2, Object obj3, String str, byte b) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.c = str;
        this.e = obj3;
    }

    public mu(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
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
