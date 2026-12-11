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
public final class lu implements ud, ul3, ak, OnFailureListener, rf3, mx7, ox6, NativeLifecycleLock.NativeCallable, NativeLifecycleLock.NativePointerCallable, tk7, rkc, lj0 {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;

    public lu(LaunchActivity launchActivity, e eVar, String str, String str2) {
        this.a = (byte) 13;
        this.b = launchActivity;
        this.e = eVar;
        this.c = str;
        this.d = str2;
    }

    @Override
    public final boolean F() {
        byte b = this.a;
        return false;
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
                am.f3(new i5a((o5b) obj4, list, (og2) obj3, (TLRPC.TL_inputStorePaymentStarsGiveaway) obj2, qj0Var, (Activity) obj));
                return;
            default:
                am.f3(new y4b((Object) list, (Object) ((qkc) obj4), (TLObject) ((TLRPC.TL_inputStorePaymentStarsTopup) obj3), (TLObject) ((TL_stars.TL_starsTopupOption) obj2), (KeyEvent.Callback) ((Activity) obj), (byte) 1));
                return;
        }
    }

    @Override
    public final Object call(long j) {
        return PeerConnectionFactory.m((PeerConnection.Observer) this.b, (PeerConnection.RTCConfiguration) this.c, (MediaConstraints) this.d, (SSLCertificateVerifier) this.e, j);
    }

    @Override
    public final defpackage.dh9 f(int r17, defpackage.z9c r18, int[] r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lu.f(int, z9c, int[]):dh9");
    }

    @Override
    public final Object g(Integer num, Object obj) {
        Context context = (Context) this.b;
        int[] iArr = (int[]) this.c;
        ewb ewbVar = (ewb) this.d;
        qrb qrbVar = (qrb) this.e;
        Float f = (Float) obj;
        LinearLayout j = gp9.j(context, 1);
        LinearLayout linearLayout = new LinearLayout(context);
        j.addView(linearLayout, b1f.t(-2, -2, 1, 0, 0, 0, 0));
        ImageView imageView = new ImageView(context);
        imageView.setImageResource(iArr[num.intValue() - 1]);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        linearLayout.addView(imageView, b1f.o(24, 24));
        if (num.intValue() == 7) {
            for (int i = 0; i < 2; i++) {
                ImageView imageView2 = new ImageView(context);
                imageView2.setImageResource(iArr[num.intValue() - 1]);
                imageView2.setScaleType(ImageView.ScaleType.CENTER);
                linearLayout.addView(imageView2, b1f.o(24, 24));
            }
        }
        TextView textView = new TextView(context);
        textView.setTypeface(am.q1("fonts/num.otf"));
        hxb.X(textView, jwb.j5, ewbVar);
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
        j.addView(textView, b1f.k(0.0f, 3.0f, 0.0f, 0.0f, -1, -2));
        return new nrb(qrbVar, j, false);
    }

    @Override
    public final void h(String str, ArrayList arrayList) {
        int intValue;
        ArrayList arrayList2;
        byte b = this.a;
        Object obj = this.e;
        Object obj2 = this.d;
        Object obj3 = this.c;
        Object obj4 = this.b;
        switch (b) {
            case 15:
                rx6 rx6Var = (rx6) obj4;
                px6 px6Var = (px6) obj3;
                qx6 qx6Var = (qx6) obj2;
                xkc xkcVar = (xkc) obj;
                HashMap hashMap = rx6Var.S1;
                if (hashMap.containsKey(px6Var)) {
                    StringBuilder sb = new StringBuilder();
                    int size = arrayList.size();
                    int i = 0;
                    while (i < size) {
                        Object obj5 = arrayList.get(i);
                        i++;
                        nx6 nx6Var = (nx6) obj5;
                        if (!TextUtils.isEmpty(nx6Var.a) && !nx6Var.a.startsWith("animated_")) {
                            sb.append(nx6Var.a);
                        }
                    }
                    TLRPC.TL_messages_searchStickers tL_messages_searchStickers = new TLRPC.TL_messages_searchStickers();
                    boolean z = px6Var.a;
                    String str2 = px6Var.b;
                    tL_messages_searchStickers.emojis = z;
                    if (!TextUtils.isEmpty(str2)) {
                        tL_messages_searchStickers.lang_code.add(str2);
                    }
                    tL_messages_searchStickers.emoticon = sb.toString();
                    tL_messages_searchStickers.q = px6Var.c;
                    tL_messages_searchStickers.limit = 100;
                    if (qx6Var == null) {
                        intValue = 0;
                    } else {
                        intValue = qx6Var.b.intValue();
                    }
                    tL_messages_searchStickers.offset = intValue;
                    hashMap.put(px6Var, Integer.valueOf(rx6Var.getConnectionsManager().sendRequestTyped(tL_messages_searchStickers, new sc((byte) 0), new wv0(rx6Var, px6Var, qx6Var, xkcVar, (byte) 11))));
                    return;
                }
                return;
            case 19:
                ArrayList arrayList3 = (ArrayList) obj3;
                ArrayList arrayList4 = (ArrayList) obj2;
                Runnable runnable = (Runnable) obj;
                TLRPC.messages_AvailableEffects E0 = li7.s1(((e9a) obj4).W).E0();
                HashSet hashSet = new HashSet();
                if (E0 != null) {
                    for (int i2 = 0; i2 < arrayList.size(); i2++) {
                        try {
                            if (!((nx6) arrayList.get(i2)).a.startsWith("animated_")) {
                                String c = ay3.c(((nx6) arrayList.get(i2)).a);
                                for (int i3 = 0; i3 < E0.effects.size(); i3++) {
                                    TLRPC.TL_availableEffect tL_availableEffect = E0.effects.get(i3);
                                    if (!hashSet.contains(Long.valueOf(tL_availableEffect.id)) && (tL_availableEffect.emoticon.contains(c) || c.contains(tL_availableEffect.emoticon))) {
                                        if (tL_availableEffect.effect_animation_id == 0) {
                                            arrayList2 = arrayList3;
                                        } else {
                                            arrayList2 = arrayList4;
                                        }
                                        arrayList2.add(sc9.e(tL_availableEffect));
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
                    String str3 = ((nx6) arrayList.get(i4)).a;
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
    public final void i(ox7 ox7Var, int i) {
        xe5 xe5Var = (xe5) this.b;
        ox7 ox7Var2 = (ox7) this.c;
        id5 id5Var = (id5) this.d;
        jd5 jd5Var = (jd5) this.e;
        try {
            xe5Var.c.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
        ck.g(xe5Var.I1, xe5Var.H1, 0L, 604800L, 2, ox7Var2, id5Var, jd5Var);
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
                final x33 x33Var = (x33) obj3;
                final Executor executor = (Executor) obj2;
                final n43 n43Var = (n43) obj;
                exc.getClass();
                bv4 bv4Var = new bv4(x33Var, exc, executor, n43Var) {
                    public final Exception a;
                    public final Executor b;
                    public final n43 c;

                    {
                        this.a = exc;
                        this.b = executor;
                        this.c = n43Var;
                    }

                    @Override
                    public final Object invoke() {
                        Object a33Var;
                        Exception exc2 = this.a;
                        if (exc2 instanceof ap) {
                            int statusCode = ((ap) exc2).getStatusCode();
                            if (statusCode == 16) {
                                a33Var = new z23(exc2.getMessage());
                            } else if (statusCode == 17) {
                                a33Var = new a33("API is not supported: " + exc2.getMessage(), (byte) 3);
                            } else if (statusCode == 8) {
                                a33Var = new e33(exc2.getMessage());
                            } else if (w43.b.contains(Integer.valueOf(statusCode))) {
                                a33Var = new d33(exc2.getMessage());
                            } else {
                                a33Var = new a33("Conditional create failed, failure: " + exc2.getMessage(), (byte) 2);
                            }
                        } else if (exc2 instanceof kic) {
                            a33Var = new a33("API is unsupported", (byte) 3);
                        } else {
                            a33Var = new a33("Conditional create failed, failure: " + exc2, (byte) 2);
                        }
                        this.b.execute(new gx2(this.c, a33Var, (byte) 13));
                        return mhc.a;
                    }
                };
                CredentialProviderPlayServicesImpl.Companion.getClass();
                if (!k53.a((CancellationSignal) obj4)) {
                    bv4Var.invoke();
                    return;
                }
                return;
            default:
                CredentialProviderPlayServicesImpl.runFallbackClearCredFlow$lambda$27((CredentialProviderPlayServicesImpl) obj4, (CancellationSignal) obj3, (Executor) obj2, (n43) obj, exc);
                return;
        }
    }

    @Override
    public final void p(ce ceVar, int i) {
        byte b = this.a;
        String str = null;
        Object obj = this.e;
        Object obj2 = this.d;
        Object obj3 = this.c;
        Object obj4 = this.b;
        switch (b) {
            case 0:
                ((o) obj4).P((String) obj3, (String) obj2, (ru) obj);
                return;
            case 4:
                ((hw1) obj4).m9((TLRPC.User) obj3, (AtomicBoolean) obj2, (TLRPC.TL_attachMenuBot) obj);
                return;
            case 13:
                String str2 = (String) obj2;
                String str3 = LaunchActivity.D1;
                fr7 fr7Var = new fr7((e) obj, (LaunchActivity) obj4);
                fr7Var.C0((String) obj3, false);
                if (str2 != null) {
                    String[] split = str2.split(" ", 2);
                    String str4 = split[0];
                    if (split.length > 1) {
                        str = split[1];
                    }
                    q18 q18Var = fr7Var.i1;
                    if (q18Var != null) {
                        q18Var.getEditText().setText(str4);
                    } else {
                        fr7Var.z1 = str4;
                    }
                    q18 q18Var2 = fr7Var.j1;
                    if (q18Var2 != null) {
                        q18Var2.getEditText().setText(str);
                    } else {
                        fr7Var.A1 = str;
                    }
                }
                fr7Var.show();
                return;
            case 14:
                ((nn6) obj4).x1((String) obj3, (String) obj2, (String) obj);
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
                z7c z7cVar = (z7c) obj4;
                HashSet hashSet = (HashSet) obj3;
                HashSet hashSet2 = new HashSet();
                z7cVar.B0 = hashSet2;
                hashSet2.addAll(hashSet);
                z7cVar.a1(true, false);
                m41.b0(z7cVar).U(jh6.J0(hashSet.size(), "TopicsDeleted"), false, new xr4(z7cVar, (byte) 4), new ezb(z7cVar, (ArrayList) obj2, (Runnable) obj, (byte) 6)).j();
                z7cVar.E0();
                ceVar.dismiss();
                return;
            default:
                t1d t1dVar = (t1d) obj4;
                ri2 ri2Var = (ri2) obj3;
                c cVar = (c) obj2;
                Long l = (Long) obj;
                if (ri2Var.isEnabled()) {
                    boolean b2 = ri2Var.b();
                    ri2Var.setEnabled(false);
                    u11 h = ceVar.h(i, true, true);
                    h.d();
                    if (!b2) {
                        cVar.F(false, true, false, new p1d(t1dVar, h, cVar, (byte) 0));
                        return;
                    } else if (cVar.A() < l.longValue()) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, t1dVar.getResourceProvider(), t1dVar.getParentActivity());
                        String M0 = jh6.M0(2131742635, null);
                        ce ceVar2 = alertDialog$Builder.a;
                        ceVar2.S = M0;
                        ceVar2.U = jh6.V(null, null, 2131742443, c.r(l.longValue(), false), cVar.q(l.longValue(), true));
                        alertDialog$Builder.g(jh6.M0(2131742633, null), new sma((byte) 1));
                        alertDialog$Builder.j(jh6.M0(2131742481, null), new cyb(t1dVar, (byte) 20));
                        alertDialog$Builder.o();
                        return;
                    } else {
                        p1d p1dVar = new p1d(t1dVar, h, cVar, (byte) 1);
                        c.S("prepare disable backup");
                        cVar.F(true, false, false, new og2(cVar, p1dVar, (byte) 18));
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
                s9a s9aVar = (s9a) obj4;
                TLRPC.User user = (TLRPC.User) obj3;
                TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP = (TLRPC.TL_inputCheckPasswordSRP) obj2;
                TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) obj;
                if (j != 0) {
                    s9aVar.O1 = li7.s1(s9aVar.a).M0(Long.valueOf(j));
                    s9aVar.T0(user, tL_inputCheckPasswordSRP, twoStepVerificationActivity);
                    return;
                }
                return;
            default:
                ifa ifaVar = (ifa) obj4;
                Uri uri = (Uri) obj3;
                ArrayList arrayList = (ArrayList) obj2;
                s66 s66Var = (s66) obj;
                if (j != 0) {
                    ifaVar.P(-j, uri, arrayList, s66Var);
                    return;
                } else {
                    s66Var.run(0L);
                    return;
                }
        }
    }

    @Override
    public final void s(int i, int i2, boolean z) {
        TLRPC.BotInlineResult botInlineResult;
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.d;
        Object obj3 = this.b;
        switch (b) {
            case 3:
                ((hw1) obj3).I8((TLRPC.TL_document) obj2, (String) obj, this.e, z, i);
                return;
            case 4:
            case 5:
            default:
                ((ty2) obj3).k((TLRPC.Document) obj2, (String) obj, this.e, z, i, i2);
                return;
            case 6:
                v82 v82Var = (v82) obj3;
                v82Var.v0.c((TLRPC.TL_messageMediaPoll) obj, v82Var.d0, v82Var.z1, (ArrayList) obj2, z, i, ((Long) this.e).longValue());
                v82Var.d.W(true);
                return;
            case 7:
                ty2 ty2Var = (ty2) obj3;
                TLRPC.Document document = (TLRPC.Document) obj;
                TLRPC.BotInlineResult botInlineResult2 = (TLRPC.BotInlineResult) obj2;
                if (document != null) {
                    botInlineResult = document;
                } else {
                    botInlineResult = botInlineResult2;
                }
                ty2Var.u(botInlineResult, this.e, z, i, i2);
                return;
        }
    }

    @Override
    public final boolean t(am3 am3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, z7c z7cVar) {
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
                ca7 ca7Var = (ca7) obj;
                if (arrayList.size() <= 1) {
                    j = 0;
                    if (((yk7) arrayList.get(0)).a != djc.h(p30Var.a).e() && charSequence == null && arrayList2 != null) {
                        yk7 yk7Var = (yk7) arrayList.get(0);
                        long j3 = yk7Var.a;
                        Bundle k = ku2.k("scrollToTopOnResume", true);
                        if (fi3.B(j3)) {
                            k.putInt("enc_id", (int) (j3 & 4294967295L));
                        } else if (fi3.D(j3)) {
                            k.putLong("user_id", j3);
                        } else {
                            k.putLong("chat_id", -j3);
                        }
                        hw1 hw1Var = new hw1(k);
                        if (yk7Var.b != 0) {
                            zr4.a(hw1Var, yk7Var);
                        }
                        if (p30Var.v2.u0(hw1Var, true, false)) {
                            hw1Var.ec(arrayList2);
                            if (yk7Var.b != 0) {
                                am3Var.removeSelfFromStack();
                            }
                        } else {
                            am3Var.finishFragment();
                        }
                        return true;
                    }
                } else {
                    j = 0;
                }
                int i3 = 0;
                while (i3 < arrayList.size()) {
                    long j4 = ((yk7) arrayList.get(i3)).a;
                    if (charSequence != null) {
                        j2 = j4;
                        ifa.B(p30Var.a).q0(gfa.b(charSequence.toString(), j2, null, null, null, true, null, null, null, true, 0, 0, null, false));
                    } else {
                        j2 = j4;
                    }
                    int i4 = p30Var.a;
                    if (arrayList2 != null) {
                        ifa.B(i4).p0(arrayList2, j2, false, false, true, 0, 0, null, -1, 0L, 0L, null);
                        tL_document = tL_document2;
                    } else {
                        tL_document = tL_document2;
                        ifa.B(i4).q0(gfa.e(tL_document, null, ca7Var.k.attachPath, j2, null, null, null, null, null, z2, i, 0, 0, p30Var.l2, false));
                    }
                    i3++;
                    tL_document2 = tL_document;
                }
                am3Var.finishFragment();
                e Q = LaunchActivity.Q();
                if (Q != null) {
                    m41 b0 = m41.b0(Q);
                    if (arrayList.size() == 1 && ((yk7) arrayList.get(0)).a == djc.h(p30Var.a).e()) {
                        H = jh6.M0(2131750453, null);
                    } else if (arrayList.size() == 1 && ((yk7) arrayList.get(0)).a > j) {
                        H = jh6.a0(null, null, 2131750452, fi3.s(((yk7) arrayList.get(0)).a));
                    } else if (arrayList.size() == 1 && ((yk7) arrayList.get(0)).a < j) {
                        H = jh6.a0(null, null, 2131750457, fi3.s(((yk7) arrayList.get(0)).a));
                    } else {
                        H = jh6.H(',', "FwdMessageToManyChats", arrayList.size());
                    }
                    b0.Q(2131624029, 36, H).j();
                }
                return true;
            case 2:
                TLRPC.User user = (TLRPC.User) obj3;
                String str = (String) obj2;
                s18 s18Var = (s18) obj;
                fy0 fy0Var = ((ay0) obj4).d;
                long j5 = ((yk7) arrayList.get(0)).a;
                Bundle k2 = ku2.k("scrollToTopOnResume", true);
                if (fi3.B(j5)) {
                    k2.putInt("enc_id", (int) (j5 & 4294967295L));
                } else if (fi3.D(j5)) {
                    k2.putLong("user_id", j5);
                } else {
                    k2.putLong("chat_id", -j5);
                }
                k2.putString("start_text", "@" + rjc.p(user) + " " + str);
                Activity activity = fy0Var.m0;
                if (activity instanceof LaunchActivity) {
                    e lastFragment = ((LaunchActivity) activity).N().getLastFragment();
                    if (li7.s1(fy0Var.I).C(k2, lastFragment, null, null)) {
                        s18Var.dismiss();
                        fy0Var.e0 = true;
                        am.r(fy0Var.v0);
                        fy0Var.E.f();
                        ru7.f(fy0Var.I).n(fy0Var, 117);
                        ru7.e().n(fy0Var, 270);
                        ru7.f(fy0Var.I).n(fy0Var, 239);
                        if (!fy0Var.R0) {
                            super/*android.app.Dialog*/.dismiss();
                            fy0Var.R0 = true;
                        }
                        fq5 fq5Var = new fq5(new hw1(k2));
                        fq5Var.b = true;
                        lastFragment.presentFragment(fq5Var);
                    }
                }
                return true;
            default:
                TLRPC.User user2 = (TLRPC.User) obj3;
                String str2 = (String) obj2;
                s18 s18Var2 = (s18) obj;
                b32 b32Var = ((a22) obj4).e;
                long j6 = ((yk7) arrayList.get(0)).a;
                Bundle k3 = ku2.k("scrollToTopOnResume", true);
                if (fi3.B(j6)) {
                    k3.putInt("enc_id", (int) (j6 & 4294967295L));
                } else if (fi3.D(j6)) {
                    k3.putLong("user_id", j6);
                } else {
                    k3.putLong("chat_id", -j6);
                }
                k3.putString("start_text", "@" + rjc.p(user2) + " " + str2);
                e eVar = b32Var.k1;
                if (li7.s1(b32Var.N2).C(k3, eVar, null, null)) {
                    s18Var2.dismiss();
                    b32Var.W(true);
                    fq5 fq5Var2 = new fq5(new hw1(k3));
                    fq5Var2.b = true;
                    eVar.presentFragment(fq5Var2);
                }
                return true;
        }
    }

    @Override
    public final boolean u(am3 am3Var) {
        byte b = this.a;
        return false;
    }

    public lu(Object obj, Object obj2, Object obj3, String str, byte b) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.c = str;
        this.e = obj3;
    }

    public lu(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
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
