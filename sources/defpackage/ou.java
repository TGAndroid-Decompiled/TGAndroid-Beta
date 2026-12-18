package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Bundle;
import android.os.CancellationSignal;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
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
public final class ou implements wd, vo3, ck, OnFailureListener, ci3, q48, i47, NativeLifecycleLock.NativeCallable, NativeLifecycleLock.NativePointerCallable, mr7, svc, xj0, i68 {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;

    public ou(LaunchActivity launchActivity, e eVar, String str, String str2) {
        this.a = (byte) 13;
        this.b = launchActivity;
        this.e = eVar;
        this.c = str;
        this.d = str2;
    }

    @Override
    public final void B(int i, int i2, boolean z) {
        TLRPC.BotInlineResult botInlineResult;
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.d;
        Object obj3 = this.b;
        switch (b) {
            case 3:
                ((zw1) obj3).L8((TLRPC.TL_document) obj2, (String) obj, this.e, z, i);
                return;
            case 4:
            case 5:
            default:
                ((l03) obj3).p((TLRPC.Document) obj2, (String) obj, this.e, z, i, i2);
                return;
            case 6:
                y92 y92Var = (y92) obj3;
                y92Var.y0.a((TLRPC.TL_messageMediaPoll) obj, y92Var.g0, y92Var.C1, (ArrayList) obj2, z, i, ((Long) this.e).longValue());
                y92Var.d.V(true);
                return;
            case 7:
                l03 l03Var = (l03) obj3;
                TLRPC.Document document = (TLRPC.Document) obj;
                TLRPC.BotInlineResult botInlineResult2 = (TLRPC.BotInlineResult) obj2;
                if (document != null) {
                    botInlineResult = document;
                } else {
                    botInlineResult = botInlineResult2;
                }
                l03Var.z(botInlineResult, this.e, z, i, i2);
                return;
        }
    }

    @Override
    public final boolean I() {
        byte b = this.a;
        return false;
    }

    @Override
    public final cod J0(View view, cod codVar) {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.d;
        u16 I0 = cm.I0(codVar, false);
        int M = cm.M(80.0f);
        int i = I0.d;
        int i2 = M + i;
        ScrollView scrollView = ((v2c) this.b).d;
        int M2 = cm.M(24.0f);
        int i3 = I0.a;
        int i4 = I0.b;
        int M3 = cm.M(24.0f);
        int i5 = I0.c;
        scrollView.setPadding(M2 + i3, i4, M3 + i5, i2);
        ((LinearLayout) this.c).setPadding(cm.M(16.0f) + i3, cm.M(16.0f), cm.M(16.0f) + i5, cm.M(16.0f) + i);
        layoutParams.bottomMargin = i2;
        ((View) this.e).setLayoutParams(layoutParams);
        return cod.b;
    }

    @Override
    public final void b(bk0 bk0Var, List list) {
        byte b = this.a;
        Object obj = this.e;
        Object obj2 = this.d;
        Object obj3 = this.c;
        Object obj4 = this.b;
        switch (b) {
            case 24:
                cm.f3(new aaa((afb) obj4, list, (ai2) obj3, (TLRPC.TL_inputStorePaymentStarsGiveaway) obj2, bk0Var, (Activity) obj, (byte) 8));
                return;
            default:
                cm.f3(new keb((Object) list, (Object) ((rvc) obj4), (TLObject) ((TLRPC.TL_inputStorePaymentStarsTopup) obj3), (TLObject) ((TL_stars.TL_starsTopupOption) obj2), (KeyEvent.Callback) ((Activity) obj), (byte) 1));
                return;
        }
    }

    @Override
    public final void c(String str, ArrayList arrayList) {
        int intValue;
        ArrayList arrayList2;
        byte b = this.a;
        Object obj = this.e;
        Object obj2 = this.d;
        Object obj3 = this.c;
        Object obj4 = this.b;
        switch (b) {
            case 15:
                l47 l47Var = (l47) obj4;
                j47 j47Var = (j47) obj3;
                k47 k47Var = (k47) obj2;
                yvc yvcVar = (yvc) obj;
                HashMap hashMap = l47Var.V1;
                if (hashMap.containsKey(j47Var)) {
                    StringBuilder sb = new StringBuilder();
                    int size = arrayList.size();
                    int i = 0;
                    while (i < size) {
                        Object obj5 = arrayList.get(i);
                        i++;
                        h47 h47Var = (h47) obj5;
                        if (!TextUtils.isEmpty(h47Var.a) && !h47Var.a.startsWith("animated_")) {
                            sb.append(h47Var.a);
                        }
                    }
                    TLRPC.TL_messages_searchStickers tL_messages_searchStickers = new TLRPC.TL_messages_searchStickers();
                    boolean z = j47Var.a;
                    String str2 = j47Var.b;
                    tL_messages_searchStickers.emojis = z;
                    if (!TextUtils.isEmpty(str2)) {
                        tL_messages_searchStickers.lang_code.add(str2);
                    }
                    tL_messages_searchStickers.emoticon = sb.toString();
                    tL_messages_searchStickers.q = j47Var.c;
                    tL_messages_searchStickers.limit = 100;
                    if (k47Var == null) {
                        intValue = 0;
                    } else {
                        intValue = k47Var.b.intValue();
                    }
                    tL_messages_searchStickers.offset = intValue;
                    hashMap.put(j47Var, Integer.valueOf(l47Var.getConnectionsManager().sendRequestTyped(tL_messages_searchStickers, new tc((byte) 0), new kw0(l47Var, j47Var, k47Var, yvcVar, (byte) 11))));
                    return;
                }
                return;
            case 19:
                ArrayList arrayList3 = (ArrayList) obj3;
                ArrayList arrayList4 = (ArrayList) obj2;
                Runnable runnable = (Runnable) obj;
                TLRPC.messages_AvailableEffects E0 = ep7.s1(((iia) obj4).c0).E0();
                HashSet hashSet = new HashSet();
                if (E0 != null) {
                    for (int i2 = 0; i2 < arrayList.size(); i2++) {
                        try {
                            if (!((h47) arrayList.get(i2)).a.startsWith("animated_")) {
                                String c = m14.c(((h47) arrayList.get(i2)).a);
                                for (int i3 = 0; i3 < E0.effects.size(); i3++) {
                                    TLRPC.TL_availableEffect tL_availableEffect = E0.effects.get(i3);
                                    if (!hashSet.contains(Long.valueOf(tL_availableEffect.id)) && (tL_availableEffect.emoticon.contains(c) || c.contains(tL_availableEffect.emoticon))) {
                                        if (tL_availableEffect.effect_animation_id == 0) {
                                            arrayList2 = arrayList3;
                                        } else {
                                            arrayList2 = arrayList4;
                                        }
                                        arrayList2.add(vk9.e(tL_availableEffect));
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
                    String str3 = ((h47) arrayList.get(i4)).a;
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
    public final Object call(long j) {
        PeerConnection lambda$createPeerConnectionInternal$0;
        lambda$createPeerConnectionInternal$0 = PeerConnectionFactory.lambda$createPeerConnectionInternal$0((PeerConnection.Observer) this.b, (PeerConnection.RTCConfiguration) this.c, (MediaConstraints) this.d, (SSLCertificateVerifier) this.e, j);
        return lambda$createPeerConnectionInternal$0;
    }

    @Override
    public final defpackage.hp9 e(int r17, defpackage.nkc r18, int[] r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ou.e(int, nkc, int[]):hp9");
    }

    @Override
    public final void h(s48 s48Var, int i) {
        rk5 rk5Var = (rk5) this.b;
        s48 s48Var2 = (s48) this.c;
        bj5 bj5Var = (bj5) this.d;
        cj5 cj5Var = (cj5) this.e;
        try {
            rk5Var.c.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
        ek.g(rk5Var.L1, rk5Var.K1, 0L, 604800L, 2, s48Var2, bj5Var, cj5Var);
    }

    @Override
    public final Object i(Integer num, Object obj) {
        Context context = (Context) this.b;
        int[] iArr = (int[]) this.c;
        f6c f6cVar = (f6c) this.d;
        q1c q1cVar = (q1c) this.e;
        Float f = (Float) obj;
        LinearLayout k = le9.k(context, 1);
        LinearLayout linearLayout = new LinearLayout(context);
        k.addView(linearLayout, zdf.t(-2, -2, 1, 0, 0, 0, 0));
        ImageView imageView = new ImageView(context);
        imageView.setImageResource(iArr[num.intValue() - 1]);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        linearLayout.addView(imageView, zdf.o(24, 24));
        if (num.intValue() == 7) {
            for (int i = 0; i < 2; i++) {
                ImageView imageView2 = new ImageView(context);
                imageView2.setImageResource(iArr[num.intValue() - 1]);
                imageView2.setScaleType(ImageView.ScaleType.CENTER);
                linearLayout.addView(imageView2, zdf.o(24, 24));
            }
        }
        TextView textView = new TextView(context);
        textView.setTypeface(cm.q1("fonts/num.otf"));
        m7c.X(textView, j6c.d5, f6cVar);
        StringBuilder sb = new StringBuilder("x");
        int i2 = (f.floatValue() > 0.0f ? 1 : (f.floatValue() == 0.0f ? 0 : -1));
        Object obj2 = f;
        if (i2 <= 0) {
            obj2 = "0";
        }
        sb.append(obj2);
        textView.setText(sb.toString());
        textView.setTextSize(1, 13.0f);
        textView.setGravity(17);
        k.addView(textView, zdf.k(0.0f, 3.0f, 0.0f, 0.0f, -1, -2));
        return new n1c(q1cVar, k, false);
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
                final o53 o53Var = (o53) obj3;
                final Executor executor = (Executor) obj2;
                final e63 e63Var = (e63) obj;
                exc.getClass();
                vz4 vz4Var = new vz4(o53Var, exc, executor, e63Var) {
                    public final Exception a;
                    public final Executor b;
                    public final e63 c;

                    {
                        this.a = exc;
                        this.b = executor;
                        this.c = e63Var;
                    }

                    @Override
                    public final Object invoke() {
                        Object s43Var;
                        Exception exc2 = this.a;
                        if (exc2 instanceof cp) {
                            int statusCode = ((cp) exc2).getStatusCode();
                            if (statusCode == 16) {
                                s43Var = new r43(exc2.getMessage());
                            } else if (statusCode == 17) {
                                s43Var = new s43("API is not supported: " + exc2.getMessage(), (byte) 3);
                            } else if (statusCode == 8) {
                                s43Var = new w43(exc2.getMessage());
                            } else if (o63.b.contains(Integer.valueOf(statusCode))) {
                                s43Var = new v43(exc2.getMessage());
                            } else {
                                s43Var = new s43("Conditional create failed, failure: " + exc2.getMessage(), (byte) 2);
                            }
                        } else if (exc2 instanceof gtc) {
                            s43Var = new s43("API is unsupported", (byte) 3);
                        } else {
                            s43Var = new s43("Conditional create failed, failure: " + exc2, (byte) 2);
                        }
                        this.b.execute(new xy2(this.c, s43Var, (byte) 12));
                        return fsc.a;
                    }
                };
                CredentialProviderPlayServicesImpl.Companion.getClass();
                if (!b73.a((CancellationSignal) obj4)) {
                    vz4Var.invoke();
                    return;
                }
                return;
            default:
                CredentialProviderPlayServicesImpl.runFallbackClearCredFlow$lambda$27((CredentialProviderPlayServicesImpl) obj4, (CancellationSignal) obj3, (Executor) obj2, (e63) obj, exc);
                return;
        }
    }

    @Override
    public final void p(ee eeVar, int i) {
        byte b = this.a;
        String str = null;
        Object obj = this.e;
        Object obj2 = this.d;
        Object obj3 = this.c;
        Object obj4 = this.b;
        switch (b) {
            case 0:
                ((o) obj4).P((String) obj3, (String) obj2, (uu) obj);
                return;
            case 4:
                ((zw1) obj4).p9((TLRPC.User) obj3, (AtomicBoolean) obj2, (TLRPC.TL_attachMenuBot) obj);
                return;
            case 13:
                String str2 = (String) obj2;
                String str3 = LaunchActivity.G1;
                jy7 jy7Var = new jy7((e) obj, (LaunchActivity) obj4);
                jy7Var.C0((String) obj3, false);
                if (str2 != null) {
                    String[] split = str2.split(" ", 2);
                    String str4 = split[0];
                    if (split.length > 1) {
                        str = split[1];
                    }
                    k98 k98Var = jy7Var.l1;
                    if (k98Var != null) {
                        k98Var.getEditText().setText(str4);
                    } else {
                        jy7Var.C1 = str4;
                    }
                    k98 k98Var2 = jy7Var.m1;
                    if (k98Var2 != null) {
                        k98Var2.getEditText().setText(str);
                    } else {
                        jy7Var.D1 = str;
                    }
                }
                jy7Var.show();
                return;
            case 14:
                ((ut6) obj4).E1((String) obj3, (String) obj2, (String) obj);
                return;
            case 16:
                NotificationsCustomSettingsActivity notificationsCustomSettingsActivity = (NotificationsCustomSettingsActivity) obj4;
                notificationsCustomSettingsActivity.getClass();
                SharedPreferences.Editor edit = ((SharedPreferences) obj2).edit();
                edit.putBoolean((String) obj3, ((boolean[]) obj)[0]);
                edit.apply();
                notificationsCustomSettingsActivity.x0(true);
                notificationsCustomSettingsActivity.getNotificationsController().b0(notificationsCustomSettingsActivity.s);
                return;
            case 27:
                lic licVar = (lic) obj4;
                HashSet hashSet = (HashSet) obj3;
                HashSet hashSet2 = new HashSet();
                licVar.E0 = hashSet2;
                hashSet2.addAll(hashSet);
                licVar.h1(true, false);
                d51.b0(licVar).U(on6.J0(hashSet.size(), "TopicsDeleted"), false, new jw4(licVar, (byte) 4), new hsb(licVar, (ArrayList) obj2, (Runnable) obj, (byte) 11)).j();
                licVar.L0();
                eeVar.dismiss();
                return;
            default:
                jed jedVar = (jed) obj4;
                gk2 gk2Var = (gk2) obj3;
                c cVar = (c) obj2;
                Long l = (Long) obj;
                if (gk2Var.isEnabled()) {
                    boolean b2 = gk2Var.b();
                    gk2Var.setEnabled(false);
                    k21 h = eeVar.h(i, true, true);
                    h.d();
                    if (!b2) {
                        cVar.F(false, true, false, new eed(jedVar, h, cVar, (byte) 0));
                        return;
                    } else if (cVar.A() < l.longValue()) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, jedVar.getResourceProvider(), jedVar.getParentActivity());
                        String M0 = on6.M0(2131742581, null);
                        ee eeVar2 = alertDialog$Builder.a;
                        eeVar2.V = M0;
                        eeVar2.X = on6.V(null, null, 2131742385, c.r(l.longValue(), false), cVar.q(l.longValue(), true));
                        alertDialog$Builder.g(on6.M0(2131742579, null), new ffa((byte) 8));
                        alertDialog$Builder.j(on6.M0(2131742423, null), new t6c(jedVar, (byte) 25));
                        alertDialog$Builder.o();
                        return;
                    } else {
                        eed eedVar = new eed(jedVar, h, cVar, (byte) 1);
                        c.S("prepare disable backup");
                        cVar.F(true, false, false, new ai2(cVar, eedVar, (byte) 17));
                        return;
                    }
                }
                return;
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
                wia wiaVar = (wia) obj4;
                TLRPC.User user = (TLRPC.User) obj3;
                TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP = (TLRPC.TL_inputCheckPasswordSRP) obj2;
                TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) obj;
                if (j != 0) {
                    wiaVar.R1 = ep7.s1(wiaVar.a).M0(Long.valueOf(j));
                    wiaVar.T0(user, tL_inputCheckPasswordSRP, twoStepVerificationActivity);
                    return;
                }
                return;
            default:
                noa noaVar = (noa) obj4;
                Uri uri = (Uri) obj3;
                ArrayList arrayList = (ArrayList) obj2;
                zc6 zc6Var = (zc6) obj;
                if (j != 0) {
                    noaVar.P(-j, uri, arrayList, zc6Var);
                    return;
                } else {
                    zc6Var.run(0L);
                    return;
                }
        }
    }

    @Override
    public final boolean t(bp3 bp3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, lic licVar) {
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
                z30 z30Var = (z30) obj4;
                ArrayList arrayList2 = (ArrayList) obj2;
                TLRPC.TL_document tL_document2 = (TLRPC.TL_document) obj3;
                ug7 ug7Var = (ug7) obj;
                if (arrayList.size() <= 1) {
                    j = 0;
                    if (((rr7) arrayList.get(0)).a != ztc.h(z30Var.a).e() && charSequence == null && arrayList2 != null) {
                        rr7 rr7Var = (rr7) arrayList.get(0);
                        long j3 = rr7Var.a;
                        Bundle m = xv2.m("scrollToTopOnResume", true);
                        if (gl3.B(j3)) {
                            m.putInt("enc_id", (int) (j3 & 4294967295L));
                        } else if (gl3.D(j3)) {
                            m.putLong("user_id", j3);
                        } else {
                            m.putLong("chat_id", -j3);
                        }
                        zw1 zw1Var = new zw1(m);
                        if (rr7Var.b != 0) {
                            lw4.a(zw1Var, rr7Var);
                        }
                        if (z30Var.y2.u0(zw1Var, true, false)) {
                            zw1Var.ic(arrayList2);
                            if (rr7Var.b != 0) {
                                bp3Var.removeSelfFromStack();
                            }
                        } else {
                            bp3Var.finishFragment();
                        }
                        return true;
                    }
                } else {
                    j = 0;
                }
                int i3 = 0;
                while (i3 < arrayList.size()) {
                    long j4 = ((rr7) arrayList.get(i3)).a;
                    if (charSequence != null) {
                        j2 = j4;
                        noa.B(z30Var.a).q0(loa.b(charSequence.toString(), j2, null, null, null, true, null, null, null, true, 0, 0, null, false));
                    } else {
                        j2 = j4;
                    }
                    int i4 = z30Var.a;
                    if (arrayList2 != null) {
                        noa.B(i4).p0(arrayList2, j2, false, false, true, 0, 0, null, -1, 0L, 0L, null);
                        tL_document = tL_document2;
                    } else {
                        tL_document = tL_document2;
                        noa.B(i4).q0(loa.e(tL_document, null, ug7Var.k.attachPath, j2, null, null, null, null, null, z2, i, 0, 0, z30Var.o2, false));
                    }
                    i3++;
                    tL_document2 = tL_document;
                }
                bp3Var.finishFragment();
                e Q = LaunchActivity.Q();
                if (Q != null) {
                    d51 b0 = d51.b0(Q);
                    if (arrayList.size() == 1 && ((rr7) arrayList.get(0)).a == ztc.h(z30Var.a).e()) {
                        H = on6.M0(2131750425, null);
                    } else if (arrayList.size() == 1 && ((rr7) arrayList.get(0)).a > j) {
                        H = on6.a0(null, null, 2131750424, gl3.s(((rr7) arrayList.get(0)).a));
                    } else if (arrayList.size() == 1 && ((rr7) arrayList.get(0)).a < j) {
                        H = on6.a0(null, null, 2131750429, gl3.s(((rr7) arrayList.get(0)).a));
                    } else {
                        H = on6.H(',', "FwdMessageToManyChats", arrayList.size());
                    }
                    b0.Q(2131624029, 36, H).j();
                }
                return true;
            case 2:
                TLRPC.User user = (TLRPC.User) obj3;
                String str = (String) obj2;
                m98 m98Var = (m98) obj;
                ty0 ty0Var = ((oy0) obj4).d;
                long j5 = ((rr7) arrayList.get(0)).a;
                Bundle m2 = xv2.m("scrollToTopOnResume", true);
                if (gl3.B(j5)) {
                    m2.putInt("enc_id", (int) (j5 & 4294967295L));
                } else if (gl3.D(j5)) {
                    m2.putLong("user_id", j5);
                } else {
                    m2.putLong("chat_id", -j5);
                }
                m2.putString("start_text", "@" + muc.p(user) + " " + str);
                Activity activity = ty0Var.p0;
                if (activity instanceof LaunchActivity) {
                    e lastFragment = ((LaunchActivity) activity).N().getLastFragment();
                    if (ep7.s1(ty0Var.L).C(m2, lastFragment, null, null)) {
                        m98Var.dismiss();
                        ty0Var.h0 = true;
                        cm.r(ty0Var.y0);
                        ty0Var.H.f();
                        v18.f(ty0Var.L).n(ty0Var, 117);
                        v18.e().n(ty0Var, 270);
                        v18.f(ty0Var.L).n(ty0Var, 239);
                        if (!ty0Var.U0) {
                            ty0.f(ty0Var);
                            ty0Var.U0 = true;
                        }
                        xv5 xv5Var = new xv5(new zw1(m2));
                        xv5Var.b = true;
                        lastFragment.presentFragment(xv5Var);
                    }
                }
                return true;
            default:
                TLRPC.User user2 = (TLRPC.User) obj3;
                String str2 = (String) obj2;
                m98 m98Var2 = (m98) obj;
                d42 d42Var = ((c32) obj4).e;
                long j6 = ((rr7) arrayList.get(0)).a;
                Bundle m3 = xv2.m("scrollToTopOnResume", true);
                if (gl3.B(j6)) {
                    m3.putInt("enc_id", (int) (j6 & 4294967295L));
                } else if (gl3.D(j6)) {
                    m3.putLong("user_id", j6);
                } else {
                    m3.putLong("chat_id", -j6);
                }
                m3.putString("start_text", "@" + muc.p(user2) + " " + str2);
                e eVar = d42Var.n1;
                if (ep7.s1(d42Var.Q2).C(m3, eVar, null, null)) {
                    m98Var2.dismiss();
                    d42Var.V(true);
                    xv5 xv5Var2 = new xv5(new zw1(m3));
                    xv5Var2.b = true;
                    eVar.presentFragment(xv5Var2);
                }
                return true;
        }
    }

    @Override
    public final boolean v(bp3 bp3Var) {
        byte b = this.a;
        return false;
    }

    public ou(Object obj, Object obj2, Object obj3, String str, byte b) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.c = str;
        this.e = obj3;
    }

    public ou(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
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
