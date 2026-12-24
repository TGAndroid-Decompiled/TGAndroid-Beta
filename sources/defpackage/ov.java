package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Bundle;
import android.os.CancellationSignal;
import android.text.TextUtils;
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
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tlgen.TLMethod_messages_searchStickers;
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
public final class ov implements we, aq3, cl, OnFailureListener, hj3, f68, u57, NativeLifecycleLock.NativeCallable, NativeLifecycleLock.NativePointerCallable, ys7, eyc, xk0, x78 {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;

    public ov(LaunchActivity launchActivity, e eVar, String str, String str2) {
        this.a = (byte) 13;
        this.b = launchActivity;
        this.e = eVar;
        this.c = str;
        this.d = str2;
    }

    @Override
    public final rqd A1(View view, rqd rqdVar) {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.d;
        b36 J0 = cn.J0(rqdVar, false);
        int M = cn.M(80.0f);
        int i = J0.d;
        int i2 = M + i;
        ScrollView scrollView = ((w4c) this.b).d;
        int M2 = cn.M(24.0f);
        int i3 = J0.a;
        int i4 = J0.b;
        int M3 = cn.M(24.0f);
        int i5 = J0.c;
        scrollView.setPadding(M2 + i3, i4, M3 + i5, i2);
        ((LinearLayout) this.c).setPadding(cn.M(16.0f) + i3, cn.M(16.0f), cn.M(16.0f) + i5, cn.M(16.0f) + i);
        layoutParams.bottomMargin = i2;
        ((View) this.e).setLayoutParams(layoutParams);
        return rqd.b;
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
                ((yx1) obj3).O8((TLRPC.TL_document) obj2, (String) obj, this.e, z, i);
                return;
            case 4:
            case 5:
            default:
                ((n13) obj3).p((TLRPC.Document) obj2, (String) obj, this.e, z, i, i2);
                return;
            case 6:
                va2 va2Var = (va2) obj3;
                va2Var.y0.a((TLRPC.TL_messageMediaPoll) obj, va2Var.g0, va2Var.C1, (ArrayList) obj2, z, i, ((Long) this.e).longValue());
                va2Var.d.V(true);
                return;
            case 7:
                n13 n13Var = (n13) obj3;
                TLRPC.Document document = (TLRPC.Document) obj;
                TLRPC.BotInlineResult botInlineResult2 = (TLRPC.BotInlineResult) obj2;
                if (document != null) {
                    botInlineResult = document;
                } else {
                    botInlineResult = botInlineResult2;
                }
                n13Var.z(botInlineResult, this.e, z, i, i2);
                return;
        }
    }

    @Override
    public final boolean J() {
        byte b = this.a;
        return false;
    }

    @Override
    public final void b(bl0 bl0Var, List list) {
        byte b = this.a;
        Object obj = this.e;
        Object obj2 = this.d;
        Object obj3 = this.c;
        Object obj4 = this.b;
        switch (b) {
            case 24:
                cn.g3(new nba((ygb) obj4, list, (ej2) obj3, (TLRPC.TL_inputStorePaymentStarsGiveaway) obj2, bl0Var, (Activity) obj, (byte) 9));
                return;
            default:
                cn.g3(new vfb(list, (dyc) obj4, (TLRPC.TL_inputStorePaymentStarsTopup) obj3, (TL_stars.TL_starsTopupOption) obj2, (Activity) obj));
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
                x57 x57Var = (x57) obj4;
                v57 v57Var = (v57) obj3;
                w57 w57Var = (w57) obj2;
                kyc kycVar = (kyc) obj;
                HashMap hashMap = x57Var.V1;
                if (hashMap.containsKey(v57Var)) {
                    StringBuilder sb = new StringBuilder();
                    int size = arrayList.size();
                    int i = 0;
                    while (i < size) {
                        Object obj5 = arrayList.get(i);
                        i++;
                        t57 t57Var = (t57) obj5;
                        if (!TextUtils.isEmpty(t57Var.a) && !t57Var.a.startsWith("animated_")) {
                            sb.append(t57Var.a);
                        }
                    }
                    TLMethod_messages_searchStickers tLMethod_messages_searchStickers = new TLMethod_messages_searchStickers();
                    boolean z = v57Var.a;
                    String str2 = v57Var.b;
                    tLMethod_messages_searchStickers.emojis = z;
                    if (!TextUtils.isEmpty(str2)) {
                        tLMethod_messages_searchStickers.lang_code.add(str2);
                    }
                    tLMethod_messages_searchStickers.emoticon = sb.toString();
                    tLMethod_messages_searchStickers.q = v57Var.c;
                    tLMethod_messages_searchStickers.limit = 100;
                    if (w57Var == null) {
                        intValue = 0;
                    } else {
                        intValue = w57Var.b.intValue();
                    }
                    tLMethod_messages_searchStickers.offset = intValue;
                    hashMap.put(v57Var, Integer.valueOf(x57Var.getConnectionsManager().sendRequestTyped(tLMethod_messages_searchStickers, new oc((byte) 0), new jx0(x57Var, v57Var, w57Var, kycVar, (byte) 11))));
                    return;
                }
                return;
            case 19:
                ArrayList arrayList3 = (ArrayList) obj3;
                ArrayList arrayList4 = (ArrayList) obj2;
                Runnable runnable = (Runnable) obj;
                TLRPC.messages_AvailableEffects F0 = pq7.v1(((xja) obj4).c0).F0();
                HashSet hashSet = new HashSet();
                if (F0 != null) {
                    for (int i2 = 0; i2 < arrayList.size(); i2++) {
                        try {
                            if (!((t57) arrayList.get(i2)).a.startsWith("animated_")) {
                                String c = u24.c(((t57) arrayList.get(i2)).a);
                                for (int i3 = 0; i3 < F0.effects.size(); i3++) {
                                    TLRPC.TL_availableEffect tL_availableEffect = F0.effects.get(i3);
                                    if (!hashSet.contains(Long.valueOf(tL_availableEffect.id)) && (tL_availableEffect.emoticon.contains(c) || c.contains(tL_availableEffect.emoticon))) {
                                        if (tL_availableEffect.effect_animation_id == 0) {
                                            arrayList2 = arrayList3;
                                        } else {
                                            arrayList2 = arrayList4;
                                        }
                                        arrayList2.add(pm9.e(tL_availableEffect));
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
                    String str3 = ((t57) arrayList.get(i4)).a;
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
    public final defpackage.zq9 e(int r17, defpackage.rmc r18, int[] r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ov.e(int, rmc, int[]):zq9");
    }

    @Override
    public final void g(h68 h68Var, int i) {
        yl5 yl5Var = (yl5) this.b;
        h68 h68Var2 = (h68) this.c;
        ik5 ik5Var = (ik5) this.d;
        jk5 jk5Var = (jk5) this.e;
        try {
            yl5Var.c.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
        el.g(yl5Var.L1, yl5Var.K1, 0L, 604800L, 2, h68Var2, ik5Var, jk5Var);
    }

    @Override
    public final Object i(Integer num, Object obj) {
        Context context = (Context) this.b;
        int[] iArr = (int[]) this.c;
        h8c h8cVar = (h8c) this.d;
        r3c r3cVar = (r3c) this.e;
        Float f = (Float) obj;
        LinearLayout j = dg9.j(context, 1);
        LinearLayout linearLayout = new LinearLayout(context);
        j.addView(linearLayout, mgf.t(-2, -2, 1, 0, 0, 0, 0));
        ImageView imageView = new ImageView(context);
        imageView.setImageResource(iArr[num.intValue() - 1]);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        linearLayout.addView(imageView, mgf.o(24, 24));
        if (num.intValue() == 7) {
            for (int i = 0; i < 2; i++) {
                ImageView imageView2 = new ImageView(context);
                imageView2.setImageResource(iArr[num.intValue() - 1]);
                imageView2.setScaleType(ImageView.ScaleType.CENTER);
                linearLayout.addView(imageView2, mgf.o(24, 24));
            }
        }
        TextView textView = new TextView(context);
        textView.setTypeface(cn.r1("fonts/num.otf"));
        n9c.X(textView, l8c.d5, h8cVar);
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
        j.addView(textView, mgf.k(0.0f, 3.0f, 0.0f, 0.0f, -1, -2));
        return new o3c(r3cVar, j, false);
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
                final r63 r63Var = (r63) obj3;
                final Executor executor = (Executor) obj2;
                final i73 i73Var = (i73) obj;
                exc.getClass();
                a15 a15Var = new a15(r63Var, exc, executor, i73Var) {
                    public final Exception a;
                    public final Executor b;
                    public final i73 c;

                    {
                        this.a = exc;
                        this.b = executor;
                        this.c = i73Var;
                    }

                    @Override
                    public final Object invoke() {
                        Object u53Var;
                        Exception exc2 = this.a;
                        if (exc2 instanceof cq) {
                            int statusCode = ((cq) exc2).getStatusCode();
                            if (statusCode == 16) {
                                u53Var = new t53(exc2.getMessage());
                            } else if (statusCode == 17) {
                                u53Var = new u53("API is not supported: " + exc2.getMessage(), (byte) 3);
                            } else if (statusCode == 8) {
                                u53Var = new y53(exc2.getMessage());
                            } else if (s73.b.contains(Integer.valueOf(statusCode))) {
                                u53Var = new x53(exc2.getMessage());
                            } else {
                                u53Var = new u53("Conditional create failed, failure: " + exc2.getMessage(), (byte) 2);
                            }
                        } else if (exc2 instanceof ovc) {
                            u53Var = new u53("API is unsupported", (byte) 3);
                        } else {
                            u53Var = new u53("Conditional create failed, failure: " + exc2, (byte) 2);
                        }
                        this.b.execute(new a03(this.c, u53Var, (byte) 13));
                        return nuc.a;
                    }
                };
                CredentialProviderPlayServicesImpl.Companion.getClass();
                if (!f83.a((CancellationSignal) obj4)) {
                    a15Var.invoke();
                    return;
                }
                return;
            default:
                CredentialProviderPlayServicesImpl.runFallbackClearCredFlow$lambda$27((CredentialProviderPlayServicesImpl) obj4, (CancellationSignal) obj3, (Executor) obj2, (i73) obj, exc);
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
                nka nkaVar = (nka) obj4;
                TLRPC.User user = (TLRPC.User) obj3;
                TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP = (TLRPC.TL_inputCheckPasswordSRP) obj2;
                TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) obj;
                if (j != 0) {
                    nkaVar.R1 = pq7.v1(nkaVar.a).N0(Long.valueOf(j));
                    nkaVar.U0(user, tL_inputCheckPasswordSRP, twoStepVerificationActivity);
                    return;
                }
                return;
            default:
                eqa eqaVar = (eqa) obj4;
                Uri uri = (Uri) obj3;
                ArrayList arrayList = (ArrayList) obj2;
                fe6 fe6Var = (fe6) obj;
                if (j != 0) {
                    eqaVar.P(-j, uri, arrayList, fe6Var);
                    return;
                } else {
                    fe6Var.run(0L);
                    return;
                }
        }
    }

    @Override
    public final boolean t(gq3 gq3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, qkc qkcVar) {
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
                a50 a50Var = (a50) obj4;
                ArrayList arrayList2 = (ArrayList) obj2;
                TLRPC.TL_document tL_document2 = (TLRPC.TL_document) obj3;
                fi7 fi7Var = (fi7) obj;
                if (arrayList.size() <= 1) {
                    j = 0;
                    if (((dt7) arrayList.get(0)).a != hwc.h(a50Var.a).e() && charSequence == null && arrayList2 != null) {
                        dt7 dt7Var = (dt7) arrayList.get(0);
                        long j3 = dt7Var.a;
                        Bundle m = ax2.m("scrollToTopOnResume", true);
                        if (km3.B(j3)) {
                            m.putInt("enc_id", (int) (j3 & 4294967295L));
                        } else if (km3.D(j3)) {
                            m.putLong("user_id", j3);
                        } else {
                            m.putLong("chat_id", -j3);
                        }
                        yx1 yx1Var = new yx1(m);
                        if (dt7Var.b != 0) {
                            px4.a(yx1Var, dt7Var);
                        }
                        if (a50Var.y2.v0(yx1Var, true, false)) {
                            yx1Var.nc(arrayList2);
                            if (dt7Var.b != 0) {
                                gq3Var.removeSelfFromStack();
                            }
                        } else {
                            gq3Var.finishFragment();
                        }
                        return true;
                    }
                } else {
                    j = 0;
                }
                int i3 = 0;
                while (i3 < arrayList.size()) {
                    long j4 = ((dt7) arrayList.get(i3)).a;
                    if (charSequence != null) {
                        j2 = j4;
                        eqa.B(a50Var.a).q0(cqa.b(charSequence.toString(), j2, null, null, null, true, null, null, null, true, 0, 0, null, false));
                    } else {
                        j2 = j4;
                    }
                    int i4 = a50Var.a;
                    if (arrayList2 != null) {
                        eqa.B(i4).p0(arrayList2, j2, false, false, true, 0, 0, null, -1, 0L, 0L, null);
                        tL_document = tL_document2;
                    } else {
                        tL_document = tL_document2;
                        eqa.B(i4).q0(cqa.e(tL_document, null, fi7Var.k.attachPath, j2, null, null, null, null, null, z2, i, 0, 0, a50Var.o2, false));
                    }
                    i3++;
                    tL_document2 = tL_document;
                }
                gq3Var.finishFragment();
                e R = LaunchActivity.R();
                if (R != null) {
                    d61 b0 = d61.b0(R);
                    if (arrayList.size() == 1 && ((dt7) arrayList.get(0)).a == hwc.h(a50Var.a).e()) {
                        H = xo6.M0(2131750379, null);
                    } else if (arrayList.size() == 1 && ((dt7) arrayList.get(0)).a > j) {
                        H = xo6.a0(null, null, 2131750378, km3.s(((dt7) arrayList.get(0)).a));
                    } else if (arrayList.size() == 1 && ((dt7) arrayList.get(0)).a < j) {
                        H = xo6.a0(null, null, 2131750383, km3.s(((dt7) arrayList.get(0)).a));
                    } else {
                        H = xo6.H(',', "FwdMessageToManyChats", arrayList.size());
                    }
                    b0.Q(2131624029, 36, H).j();
                }
                return true;
            case 2:
                TLRPC.User user = (TLRPC.User) obj3;
                String str = (String) obj2;
                bb8 bb8Var = (bb8) obj;
                sz0 sz0Var = ((nz0) obj4).d;
                long j5 = ((dt7) arrayList.get(0)).a;
                Bundle m2 = ax2.m("scrollToTopOnResume", true);
                if (km3.B(j5)) {
                    m2.putInt("enc_id", (int) (j5 & 4294967295L));
                } else if (km3.D(j5)) {
                    m2.putLong("user_id", j5);
                } else {
                    m2.putLong("chat_id", -j5);
                }
                m2.putString("start_text", "@" + uwc.p(user) + " " + str);
                Activity activity = sz0Var.p0;
                if (activity instanceof LaunchActivity) {
                    e lastFragment = ((LaunchActivity) activity).O().getLastFragment();
                    if (pq7.v1(sz0Var.L).C(m2, lastFragment, null, null)) {
                        bb8Var.dismiss();
                        sz0Var.h0 = true;
                        cn.r(sz0Var.y0);
                        sz0Var.H.f();
                        j38.f(sz0Var.L).n(sz0Var, 117);
                        j38.e().n(sz0Var, 274);
                        j38.f(sz0Var.L).n(sz0Var, 242);
                        if (!sz0Var.U0) {
                            sz0.f(sz0Var);
                            sz0Var.U0 = true;
                        }
                        ex5 ex5Var = new ex5(new yx1(m2));
                        ex5Var.b = true;
                        lastFragment.presentFragment(ex5Var);
                    }
                }
                return true;
            default:
                TLRPC.User user2 = (TLRPC.User) obj3;
                String str2 = (String) obj2;
                bb8 bb8Var2 = (bb8) obj;
                a52 a52Var = ((z32) obj4).e;
                long j6 = ((dt7) arrayList.get(0)).a;
                Bundle m3 = ax2.m("scrollToTopOnResume", true);
                if (km3.B(j6)) {
                    m3.putInt("enc_id", (int) (j6 & 4294967295L));
                } else if (km3.D(j6)) {
                    m3.putLong("user_id", j6);
                } else {
                    m3.putLong("chat_id", -j6);
                }
                m3.putString("start_text", "@" + uwc.p(user2) + " " + str2);
                e eVar = a52Var.n1;
                if (pq7.v1(a52Var.Q2).C(m3, eVar, null, null)) {
                    bb8Var2.dismiss();
                    a52Var.V(true);
                    ex5 ex5Var2 = new ex5(new yx1(m3));
                    ex5Var2.b = true;
                    eVar.presentFragment(ex5Var2);
                }
                return true;
        }
    }

    @Override
    public final boolean v(gq3 gq3Var) {
        byte b = this.a;
        return false;
    }

    @Override
    public final void y(ef efVar, int i) {
        byte b = this.a;
        String str = null;
        Object obj = this.e;
        Object obj2 = this.d;
        Object obj3 = this.c;
        Object obj4 = this.b;
        switch (b) {
            case 0:
                ((o) obj4).P((String) obj3, (String) obj2, (uv) obj);
                return;
            case 4:
                ((yx1) obj4).s9((TLRPC.User) obj3, (AtomicBoolean) obj2, (TLRPC.TL_attachMenuBot) obj);
                return;
            case 13:
                String str2 = (String) obj2;
                String str3 = LaunchActivity.J1;
                vz7 vz7Var = new vz7((e) obj, (LaunchActivity) obj4);
                vz7Var.D0((String) obj3, false);
                if (str2 != null) {
                    String[] split = str2.split(" ", 2);
                    String str4 = split[0];
                    if (split.length > 1) {
                        str = split[1];
                    }
                    za8 za8Var = vz7Var.l1;
                    if (za8Var != null) {
                        za8Var.getEditText().setText(str4);
                    } else {
                        vz7Var.C1 = str4;
                    }
                    za8 za8Var2 = vz7Var.m1;
                    if (za8Var2 != null) {
                        za8Var2.getEditText().setText(str);
                    } else {
                        vz7Var.D1 = str;
                    }
                }
                vz7Var.show();
                return;
            case 14:
                ((ev6) obj4).M1((String) obj3, (String) obj2, (String) obj);
                return;
            case 16:
                NotificationsCustomSettingsActivity notificationsCustomSettingsActivity = (NotificationsCustomSettingsActivity) obj4;
                notificationsCustomSettingsActivity.getClass();
                SharedPreferences.Editor edit = ((SharedPreferences) obj2).edit();
                edit.putBoolean((String) obj3, ((boolean[]) obj)[0]);
                edit.apply();
                notificationsCustomSettingsActivity.y0(true);
                notificationsCustomSettingsActivity.getNotificationsController().b0(notificationsCustomSettingsActivity.s);
                return;
            case 27:
                qkc qkcVar = (qkc) obj4;
                HashSet hashSet = (HashSet) obj3;
                HashSet hashSet2 = new HashSet();
                qkcVar.E0 = hashSet2;
                hashSet2.addAll(hashSet);
                qkcVar.h1(true, false);
                d61.b0(qkcVar).U(xo6.J0(hashSet.size(), "TopicsDeleted"), false, new nx4(qkcVar, (byte) 4), new fpb(qkcVar, (ArrayList) obj2, (Runnable) obj, (byte) 18)).j();
                qkcVar.L0();
                efVar.dismiss();
                return;
            default:
                wgd wgdVar = (wgd) obj4;
                jl2 jl2Var = (jl2) obj3;
                c cVar = (c) obj2;
                Long l = (Long) obj;
                if (jl2Var.isEnabled()) {
                    boolean b2 = jl2Var.b();
                    jl2Var.setEnabled(false);
                    l31 h = efVar.h(i, true, true);
                    h.d();
                    if (!b2) {
                        cVar.H(false, true, false, new rgd(wgdVar, h, cVar, (byte) 0));
                        return;
                    } else if (cVar.C() < l.longValue()) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, wgdVar.getResourceProvider(), wgdVar.getParentActivity());
                        String M0 = xo6.M0(2131742505, null);
                        ef efVar2 = alertDialog$Builder.a;
                        efVar2.V = M0;
                        efVar2.X = xo6.V(null, null, 2131742309, c.t(l.longValue(), false), cVar.s(l.longValue(), true));
                        alertDialog$Builder.g(xo6.M0(2131742503, null), new vga((byte) 8));
                        alertDialog$Builder.j(xo6.M0(2131742347, null), new red(wgdVar, (byte) 2));
                        alertDialog$Builder.o();
                        return;
                    } else {
                        rgd rgdVar = new rgd(wgdVar, h, cVar, (byte) 1);
                        c.V("prepare disable backup");
                        cVar.H(true, false, false, new ej2(cVar, rgdVar, (byte) 19));
                        return;
                    }
                }
                return;
        }
    }

    public ov(Object obj, Object obj2, Object obj3, String str, byte b) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.c = str;
        this.e = obj3;
    }

    public ov(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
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
