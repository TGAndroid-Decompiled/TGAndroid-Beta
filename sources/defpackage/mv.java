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
import org.telegram.tgnet.TLMethod;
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
public final class mv implements ve, tp3, bl, OnFailureListener, yi3, a68, n57, NativeLifecycleLock.NativeCallable, NativeLifecycleLock.NativePointerCallable, us7, khe, uk0, s78 {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;

    public mv(LaunchActivity launchActivity, e eVar, String str, String str2) {
        this.a = (byte) 13;
        this.b = launchActivity;
        this.e = eVar;
        this.c = str;
        this.d = str2;
    }

    @Override
    public final void D(int i, int i2, boolean z) {
        TLRPC.BotInlineResult botInlineResult;
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.d;
        Object obj3 = this.b;
        switch (b) {
            case 3:
                ((rx1) obj3).S8((TLRPC.TL_document) obj2, (String) obj, this.e, z, i);
                return;
            case 4:
            case 5:
            default:
                ((f13) obj3).o((TLRPC.Document) obj2, (String) obj, this.e, z, i, i2);
                return;
            case 6:
                oa2 oa2Var = (oa2) obj3;
                oa2Var.y0.h((TLRPC.TL_messageMediaPoll) obj, oa2Var.g0, oa2Var.C1, (ArrayList) obj2, z, i, ((Long) this.e).longValue());
                oa2Var.d.V(true);
                return;
            case 7:
                f13 f13Var = (f13) obj3;
                TLRPC.Document document = (TLRPC.Document) obj;
                TLRPC.BotInlineResult botInlineResult2 = (TLRPC.BotInlineResult) obj2;
                if (document != null) {
                    botInlineResult = document;
                } else {
                    botInlineResult = botInlineResult2;
                }
                f13Var.A(botInlineResult, this.e, z, i, i2);
                return;
        }
    }

    @Override
    public final w9f D1(View view, w9f w9fVar) {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.d;
        t26 J0 = an.J0(w9fVar, false);
        int M = an.M(80.0f);
        int i = J0.d;
        int i2 = M + i;
        ScrollView scrollView = ((bod) this.b).d;
        int M2 = an.M(24.0f);
        int i3 = J0.a;
        int i4 = J0.b;
        int M3 = an.M(24.0f);
        int i5 = J0.c;
        scrollView.setPadding(M2 + i3, i4, M3 + i5, i2);
        ((LinearLayout) this.c).setPadding(an.M(16.0f) + i3, an.M(16.0f), an.M(16.0f) + i5, an.M(16.0f) + i);
        layoutParams.bottomMargin = i2;
        ((View) this.e).setLayoutParams(layoutParams);
        return w9f.b;
    }

    @Override
    public final boolean I() {
        byte b = this.a;
        return false;
    }

    @Override
    public final void b(yk0 yk0Var, List list) {
        byte b = this.a;
        Object obj = this.e;
        Object obj2 = this.d;
        Object obj3 = this.c;
        Object obj4 = this.b;
        switch (b) {
            case 24:
                an.h3(new fba((sgb) obj4, list, (vi2) obj3, (TLRPC.TL_inputStorePaymentStarsGiveaway) obj2, yk0Var, (Activity) obj, (byte) 9));
                return;
            default:
                an.h3(new pfb(list, (jhe) obj4, (TLRPC.TL_inputStorePaymentStarsTopup) obj3, (TL_stars.TL_starsTopupOption) obj2, (Activity) obj));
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
                q57 q57Var = (q57) obj4;
                o57 o57Var = (o57) obj3;
                p57 p57Var = (p57) obj2;
                qhe qheVar = (qhe) obj;
                HashMap hashMap = q57Var.V1;
                if (hashMap.containsKey(o57Var)) {
                    StringBuilder sb = new StringBuilder();
                    int size = arrayList.size();
                    int i = 0;
                    while (i < size) {
                        Object obj5 = arrayList.get(i);
                        i++;
                        m57 m57Var = (m57) obj5;
                        if (!TextUtils.isEmpty(m57Var.a) && !m57Var.a.startsWith("animated_")) {
                            sb.append(m57Var.a);
                        }
                    }
                    ?? tLMethod = new TLMethod();
                    tLMethod.lang_code = new ArrayList<>();
                    boolean z = o57Var.a;
                    String str2 = o57Var.b;
                    tLMethod.emojis = z;
                    if (!TextUtils.isEmpty(str2)) {
                        tLMethod.lang_code.add(str2);
                    }
                    tLMethod.emoticon = sb.toString();
                    tLMethod.q = o57Var.c;
                    tLMethod.limit = 100;
                    if (p57Var == null) {
                        intValue = 0;
                    } else {
                        intValue = p57Var.b.intValue();
                    }
                    tLMethod.offset = intValue;
                    hashMap.put(o57Var, Integer.valueOf(q57Var.getConnectionsManager().sendRequestTyped(tLMethod, new oc((byte) 0), new ex0(q57Var, o57Var, p57Var, qheVar, (byte) 11))));
                    return;
                }
                return;
            case 19:
                ArrayList arrayList3 = (ArrayList) obj3;
                ArrayList arrayList4 = (ArrayList) obj2;
                Runnable runnable = (Runnable) obj;
                TLRPC.messages_AvailableEffects G0 = kq7.w1(((pja) obj4).c0).G0();
                HashSet hashSet = new HashSet();
                if (G0 != null) {
                    for (int i2 = 0; i2 < arrayList.size(); i2++) {
                        try {
                            if (!((m57) arrayList.get(i2)).a.startsWith("animated_")) {
                                String c = p24.c(((m57) arrayList.get(i2)).a);
                                for (int i3 = 0; i3 < G0.effects.size(); i3++) {
                                    TLRPC.TL_availableEffect tL_availableEffect = G0.effects.get(i3);
                                    if (!hashSet.contains(Long.valueOf(tL_availableEffect.id)) && (tL_availableEffect.emoticon.contains(c) || c.contains(tL_availableEffect.emoticon))) {
                                        if (tL_availableEffect.effect_animation_id == 0) {
                                            arrayList2 = arrayList3;
                                        } else {
                                            arrayList2 = arrayList4;
                                        }
                                        arrayList2.add(jm9.e(tL_availableEffect));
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
                    String str3 = ((m57) arrayList.get(i4)).a;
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
        return PeerConnectionFactory.m((PeerConnection.Observer) this.b, (PeerConnection.RTCConfiguration) this.c, (MediaConstraints) this.d, (SSLCertificateVerifier) this.e, j);
    }

    @Override
    public final defpackage.tq9 e(int r17, defpackage.v5e r18, int[] r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mv.e(int, v5e, int[]):tq9");
    }

    @Override
    public final void f(c68 c68Var, int i) {
        pl5 pl5Var = (pl5) this.b;
        c68 c68Var2 = (c68) this.c;
        zj5 zj5Var = (zj5) this.d;
        ak5 ak5Var = (ak5) this.e;
        try {
            pl5Var.c.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
        dl.g(pl5Var.L1, pl5Var.K1, 0L, 604800L, 2, c68Var2, zj5Var, ak5Var);
    }

    @Override
    public final Object h(Integer num, Object obj) {
        Context context = (Context) this.b;
        int[] iArr = (int[]) this.c;
        krd krdVar = (krd) this.d;
        wmd wmdVar = (wmd) this.e;
        Float f = (Float) obj;
        LinearLayout j = de9.j(context, 1);
        LinearLayout linearLayout = new LinearLayout(context);
        j.addView(linearLayout, tzg.t(-2, -2, 1, 0, 0, 0, 0));
        ImageView imageView = new ImageView(context);
        imageView.setImageResource(iArr[num.intValue() - 1]);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        linearLayout.addView(imageView, tzg.o(24, 24));
        if (num.intValue() == 7) {
            for (int i = 0; i < 2; i++) {
                ImageView imageView2 = new ImageView(context);
                imageView2.setImageResource(iArr[num.intValue() - 1]);
                imageView2.setScaleType(ImageView.ScaleType.CENTER);
                linearLayout.addView(imageView2, tzg.o(24, 24));
            }
        }
        TextView textView = new TextView(context);
        textView.setTypeface(an.r1("fonts/num.otf"));
        qsd.X(textView, ord.d5, krdVar);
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
        j.addView(textView, tzg.k(0.0f, 3.0f, 0.0f, 0.0f, -1, -2));
        return new tmd(wmdVar, j, false);
    }

    @Override
    public final void o(df dfVar, int i) {
        byte b = this.a;
        String str = null;
        Object obj = this.e;
        Object obj2 = this.d;
        Object obj3 = this.c;
        Object obj4 = this.b;
        switch (b) {
            case 0:
                ((o) obj4).P((String) obj3, (String) obj2, (sv) obj);
                return;
            case 4:
                ((rx1) obj4).w9((TLRPC.User) obj3, (AtomicBoolean) obj2, (TLRPC.TL_attachMenuBot) obj);
                return;
            case 13:
                String str2 = (String) obj2;
                String str3 = LaunchActivity.I1;
                rz7 rz7Var = new rz7((e) obj, (LaunchActivity) obj4);
                rz7Var.D0((String) obj3, false);
                if (str2 != null) {
                    String[] split = str2.split(" ", 2);
                    String str4 = split[0];
                    if (split.length > 1) {
                        str = split[1];
                    }
                    va8 va8Var = rz7Var.l1;
                    if (va8Var != null) {
                        va8Var.getEditText().setText(str4);
                    } else {
                        rz7Var.C1 = str4;
                    }
                    va8 va8Var2 = rz7Var.m1;
                    if (va8Var2 != null) {
                        va8Var2.getEditText().setText(str);
                    } else {
                        rz7Var.D1 = str;
                    }
                }
                rz7Var.show();
                return;
            case 14:
                ((xu6) obj4).M1((String) obj3, (String) obj2, (String) obj);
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
                u3e u3eVar = (u3e) obj4;
                HashSet hashSet = (HashSet) obj3;
                HashSet hashSet2 = new HashSet();
                u3eVar.E0 = hashSet2;
                hashSet2.addAll(hashSet);
                u3eVar.h1(true, false);
                x51.b0(u3eVar).U(qo6.J0(hashSet.size(), "TopicsDeleted"), false, new hx4(u3eVar, (byte) 4), new yob(u3eVar, (ArrayList) obj2, (Runnable) obj, (byte) 18)).j();
                u3eVar.L0();
                dfVar.dismiss();
                return;
            default:
                f0f f0fVar = (f0f) obj4;
                al2 al2Var = (al2) obj3;
                c cVar = (c) obj2;
                Long l = (Long) obj;
                if (al2Var.isEnabled()) {
                    boolean b2 = al2Var.b();
                    al2Var.setEnabled(false);
                    f31 h = dfVar.h(i, true, true);
                    h.d();
                    if (!b2) {
                        cVar.H(false, true, false, new a0f(f0fVar, h, cVar, (byte) 0));
                        return;
                    } else if (cVar.C() < l.longValue()) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, f0fVar.getResourceProvider(), f0fVar.getParentActivity());
                        String M0 = qo6.M0(2131742508, null);
                        df dfVar2 = alertDialog$Builder.a;
                        dfVar2.V = M0;
                        dfVar2.X = qo6.V(null, null, 2131742312, c.t(l.longValue(), false), cVar.s(l.longValue(), true));
                        alertDialog$Builder.g(qo6.M0(2131742506, null), new oga((byte) 8));
                        alertDialog$Builder.j(qo6.M0(2131742350, null), new xxe(f0fVar, (byte) 3));
                        alertDialog$Builder.o();
                        return;
                    } else {
                        a0f a0fVar = new a0f(f0fVar, h, cVar, (byte) 1);
                        c.V("prepare disable backup");
                        cVar.H(true, false, false, new vi2(cVar, a0fVar, (byte) 19));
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
                final j63 j63Var = (j63) obj3;
                final Executor executor = (Executor) obj2;
                final a73 a73Var = (a73) obj;
                exc.getClass();
                u05 u05Var = new u05(j63Var, exc, executor, a73Var) {
                    public final Exception a;
                    public final Executor b;
                    public final a73 c;

                    {
                        this.a = exc;
                        this.b = executor;
                        this.c = a73Var;
                    }

                    @Override
                    public final Object invoke() {
                        Object m53Var;
                        Exception exc2 = this.a;
                        if (exc2 instanceof aq) {
                            int statusCode = ((aq) exc2).getStatusCode();
                            if (statusCode == 16) {
                                m53Var = new l53(exc2.getMessage());
                            } else if (statusCode == 17) {
                                m53Var = new m53("API is not supported: " + exc2.getMessage(), (byte) 3);
                            } else if (statusCode == 8) {
                                m53Var = new q53(exc2.getMessage());
                            } else if (j73.b.contains(Integer.valueOf(statusCode))) {
                                m53Var = new p53(exc2.getMessage());
                            } else {
                                m53Var = new m53("Conditional create failed, failure: " + exc2.getMessage(), (byte) 2);
                            }
                        } else if (exc2 instanceof see) {
                            m53Var = new m53("API is unsupported", (byte) 3);
                        } else {
                            m53Var = new m53("Conditional create failed, failure: " + exc2, (byte) 2);
                        }
                        this.b.execute(new sz2(this.c, m53Var, (byte) 13));
                        return rde.a;
                    }
                };
                CredentialProviderPlayServicesImpl.Companion.getClass();
                if (!w73.a((CancellationSignal) obj4)) {
                    u05Var.invoke();
                    return;
                }
                return;
            default:
                CredentialProviderPlayServicesImpl.runFallbackClearCredFlow$lambda$27((CredentialProviderPlayServicesImpl) obj4, (CancellationSignal) obj3, (Executor) obj2, (a73) obj, exc);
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
                gka gkaVar = (gka) obj4;
                TLRPC.User user = (TLRPC.User) obj3;
                d4c d4cVar = (d4c) obj2;
                TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) obj;
                if (j != 0) {
                    gkaVar.R1 = kq7.w1(gkaVar.a).O0(Long.valueOf(j));
                    gkaVar.U0(user, d4cVar, twoStepVerificationActivity);
                    return;
                }
                return;
            default:
                wpa wpaVar = (wpa) obj4;
                Uri uri = (Uri) obj3;
                ArrayList arrayList = (ArrayList) obj2;
                ae6 ae6Var = (ae6) obj;
                if (j != 0) {
                    wpaVar.P(-j, uri, arrayList, ae6Var);
                    return;
                } else {
                    ae6Var.run(0L);
                    return;
                }
        }
    }

    @Override
    public final boolean s(zp3 zp3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, u3e u3eVar) {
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
                y40 y40Var = (y40) obj4;
                ArrayList arrayList2 = (ArrayList) obj2;
                TLRPC.TL_document tL_document2 = (TLRPC.TL_document) obj3;
                vh7 vh7Var = (vh7) obj;
                if (arrayList.size() <= 1) {
                    j = 0;
                    if (((zs7) arrayList.get(0)).a != mfe.h(y40Var.a).e() && charSequence == null && arrayList2 != null) {
                        zs7 zs7Var = (zs7) arrayList.get(0);
                        long j3 = zs7Var.a;
                        Bundle m = sw2.m("scrollToTopOnResume", true);
                        if (dm3.B(j3)) {
                            m.putInt("enc_id", (int) (j3 & 4294967295L));
                        } else if (dm3.D(j3)) {
                            m.putLong("user_id", j3);
                        } else {
                            m.putLong("chat_id", -j3);
                        }
                        rx1 rx1Var = new rx1(m);
                        if (zs7Var.b != 0) {
                            jx4.a(rx1Var, zs7Var);
                        }
                        if (y40Var.y2.v0(rx1Var, true, false)) {
                            rx1Var.rc(arrayList2);
                            if (zs7Var.b != 0) {
                                zp3Var.removeSelfFromStack();
                            }
                        } else {
                            zp3Var.finishFragment();
                        }
                        return true;
                    }
                } else {
                    j = 0;
                }
                int i3 = 0;
                while (i3 < arrayList.size()) {
                    long j4 = ((zs7) arrayList.get(i3)).a;
                    if (charSequence != null) {
                        j2 = j4;
                        wpa.B(y40Var.a).q0(upa.b(charSequence.toString(), j2, null, null, null, true, null, null, null, true, 0, 0, null, false));
                    } else {
                        j2 = j4;
                    }
                    int i4 = y40Var.a;
                    if (arrayList2 != null) {
                        wpa.B(i4).p0(arrayList2, j2, false, false, true, 0, 0, null, -1, 0L, 0L, null);
                        tL_document = tL_document2;
                    } else {
                        tL_document = tL_document2;
                        wpa.B(i4).q0(upa.e(tL_document, null, vh7Var.k.attachPath, j2, null, null, null, null, null, z2, i, 0, 0, y40Var.o2, false));
                    }
                    i3++;
                    tL_document2 = tL_document;
                }
                zp3Var.finishFragment();
                e R = LaunchActivity.R();
                if (R != null) {
                    x51 b0 = x51.b0(R);
                    if (arrayList.size() == 1 && ((zs7) arrayList.get(0)).a == mfe.h(y40Var.a).e()) {
                        H = qo6.M0(2131750378, null);
                    } else if (arrayList.size() == 1 && ((zs7) arrayList.get(0)).a > j) {
                        H = qo6.a0(null, null, 2131750377, dm3.s(((zs7) arrayList.get(0)).a));
                    } else if (arrayList.size() == 1 && ((zs7) arrayList.get(0)).a < j) {
                        H = qo6.a0(null, null, 2131750382, dm3.s(((zs7) arrayList.get(0)).a));
                    } else {
                        H = qo6.H(',', "FwdMessageToManyChats", arrayList.size());
                    }
                    b0.Q(2131624029, 36, H).j();
                }
                return true;
            case 2:
                TLRPC.User user = (TLRPC.User) obj3;
                String str = (String) obj2;
                xa8 xa8Var = (xa8) obj;
                nz0 nz0Var = ((iz0) obj4).d;
                long j5 = ((zs7) arrayList.get(0)).a;
                Bundle m2 = sw2.m("scrollToTopOnResume", true);
                if (dm3.B(j5)) {
                    m2.putInt("enc_id", (int) (j5 & 4294967295L));
                } else if (dm3.D(j5)) {
                    m2.putLong("user_id", j5);
                } else {
                    m2.putLong("chat_id", -j5);
                }
                m2.putString("start_text", "@" + zfe.p(user) + " " + str);
                Activity activity = nz0Var.p0;
                if (activity instanceof LaunchActivity) {
                    e lastFragment = ((LaunchActivity) activity).O().getLastFragment();
                    if (kq7.w1(nz0Var.L).C(m2, lastFragment, null, null)) {
                        xa8Var.dismiss();
                        nz0Var.h0 = true;
                        an.r(nz0Var.y0);
                        nz0Var.H.f();
                        e38.f(nz0Var.L).n(nz0Var, 117);
                        e38.e().n(nz0Var, 274);
                        e38.f(nz0Var.L).n(nz0Var, 242);
                        if (!nz0Var.U0) {
                            nz0.f(nz0Var);
                            nz0Var.U0 = true;
                        }
                        vw5 vw5Var = new vw5(new rx1(m2));
                        vw5Var.b = true;
                        lastFragment.presentFragment(vw5Var);
                    }
                }
                return true;
            default:
                TLRPC.User user2 = (TLRPC.User) obj3;
                String str2 = (String) obj2;
                xa8 xa8Var2 = (xa8) obj;
                t42 t42Var = ((s32) obj4).e;
                long j6 = ((zs7) arrayList.get(0)).a;
                Bundle m3 = sw2.m("scrollToTopOnResume", true);
                if (dm3.B(j6)) {
                    m3.putInt("enc_id", (int) (j6 & 4294967295L));
                } else if (dm3.D(j6)) {
                    m3.putLong("user_id", j6);
                } else {
                    m3.putLong("chat_id", -j6);
                }
                m3.putString("start_text", "@" + zfe.p(user2) + " " + str2);
                e eVar = t42Var.n1;
                if (kq7.w1(t42Var.Q2).C(m3, eVar, null, null)) {
                    xa8Var2.dismiss();
                    t42Var.V(true);
                    vw5 vw5Var2 = new vw5(new rx1(m3));
                    vw5Var2.b = true;
                    eVar.presentFragment(vw5Var2);
                }
                return true;
        }
    }

    @Override
    public final boolean w(zp3 zp3Var) {
        byte b = this.a;
        return false;
    }

    public mv(Object obj, Object obj2, Object obj3, String str, byte b) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.c = str;
        this.e = obj3;
    }

    public mv(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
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
