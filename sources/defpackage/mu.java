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
public final class mu implements vd, im3, bk, OnFailureListener, bg3, sz7, rz6, NativeLifecycleLock.NativeCallable, NativeLifecycleLock.NativePointerCallable, ym7, wpc, lj0, l18 {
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
    public final void F(int i, int i2, boolean z) {
        TLRPC.BotInlineResult botInlineResult;
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.d;
        Object obj3 = this.b;
        switch (b) {
            case 3:
                ((zv1) obj3).G8((TLRPC.TL_document) obj2, (String) obj, this.e, z, i);
                return;
            case 4:
            case 5:
            default:
                ((dz2) obj3).l((TLRPC.Document) obj2, (String) obj, this.e, z, i, i2);
                return;
            case 6:
                q82 q82Var = (q82) obj3;
                q82Var.v0.c((TLRPC.TL_messageMediaPoll) obj, q82Var.d0, q82Var.z1, (ArrayList) obj2, z, i, ((Long) this.e).longValue());
                q82Var.d.V(true);
                return;
            case 7:
                dz2 dz2Var = (dz2) obj3;
                TLRPC.Document document = (TLRPC.Document) obj;
                TLRPC.BotInlineResult botInlineResult2 = (TLRPC.BotInlineResult) obj2;
                if (document != null) {
                    botInlineResult = document;
                } else {
                    botInlineResult = botInlineResult2;
                }
                dz2Var.v(botInlineResult, this.e, z, i, i2);
                return;
        }
    }

    @Override
    public final boolean H() {
        byte b = this.a;
        return false;
    }

    @Override
    public final bhd N1(View view, bhd bhdVar) {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.d;
        hx5 J0 = bm.J0(bhdVar, false);
        int M = bm.M(80.0f);
        int i = J0.d;
        int i2 = M + i;
        ScrollView scrollView = ((cxb) this.b).d;
        int M2 = bm.M(24.0f);
        int i3 = J0.a;
        int i4 = J0.b;
        int M3 = bm.M(24.0f);
        int i5 = J0.c;
        scrollView.setPadding(M2 + i3, i4, M3 + i5, i2);
        ((LinearLayout) this.c).setPadding(bm.M(16.0f) + i3, bm.M(16.0f), bm.M(16.0f) + i5, bm.M(16.0f) + i);
        layoutParams.bottomMargin = i2;
        ((View) this.e).setLayoutParams(layoutParams);
        return bhd.b;
    }

    @Override
    public final void b(pj0 pj0Var, List list) {
        byte b = this.a;
        Object obj = this.e;
        Object obj2 = this.d;
        Object obj3 = this.c;
        Object obj4 = this.b;
        switch (b) {
            case 24:
                bm.g3(new f4a((a9b) obj4, list, (xg2) obj3, (TLRPC.TL_inputStorePaymentStarsGiveaway) obj2, pj0Var, (Activity) obj, (byte) 8));
                return;
            default:
                bm.g3(new y7b(list, (vpc) obj4, (TLRPC.TL_inputStorePaymentStarsTopup) obj3, (TL_stars.TL_starsTopupOption) obj2, (Activity) obj));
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
                uz6 uz6Var = (uz6) obj4;
                sz6 sz6Var = (sz6) obj3;
                tz6 tz6Var = (tz6) obj2;
                cqc cqcVar = (cqc) obj;
                HashMap hashMap = uz6Var.S1;
                if (hashMap.containsKey(sz6Var)) {
                    StringBuilder sb = new StringBuilder();
                    int size = arrayList.size();
                    int i = 0;
                    while (i < size) {
                        Object obj5 = arrayList.get(i);
                        i++;
                        qz6 qz6Var = (qz6) obj5;
                        if (!TextUtils.isEmpty(qz6Var.a) && !qz6Var.a.startsWith("animated_")) {
                            sb.append(qz6Var.a);
                        }
                    }
                    TLMethod_messages_searchStickers tLMethod_messages_searchStickers = new TLMethod_messages_searchStickers();
                    boolean z = sz6Var.a;
                    String str2 = sz6Var.b;
                    tLMethod_messages_searchStickers.emojis = z;
                    if (!TextUtils.isEmpty(str2)) {
                        tLMethod_messages_searchStickers.lang_code.add(str2);
                    }
                    tLMethod_messages_searchStickers.emoticon = sb.toString();
                    tLMethod_messages_searchStickers.q = sz6Var.c;
                    tLMethod_messages_searchStickers.limit = 100;
                    if (tz6Var == null) {
                        intValue = 0;
                    } else {
                        intValue = tz6Var.b.intValue();
                    }
                    tLMethod_messages_searchStickers.offset = intValue;
                    hashMap.put(sz6Var, Integer.valueOf(uz6Var.getConnectionsManager().sendRequestTyped(tLMethod_messages_searchStickers, new tc((byte) 0), new sv0(uz6Var, sz6Var, tz6Var, cqcVar, (byte) 11))));
                    return;
                }
                return;
            case 19:
                ArrayList arrayList3 = (ArrayList) obj3;
                ArrayList arrayList4 = (ArrayList) obj2;
                Runnable runnable = (Runnable) obj;
                TLRPC.messages_AvailableEffects E0 = pk7.u1(((jca) obj4).W).E0();
                HashSet hashSet = new HashSet();
                if (E0 != null) {
                    for (int i2 = 0; i2 < arrayList.size(); i2++) {
                        try {
                            if (!((qz6) arrayList.get(i2)).a.startsWith("animated_")) {
                                String c = sy3.c(((qz6) arrayList.get(i2)).a);
                                for (int i3 = 0; i3 < E0.effects.size(); i3++) {
                                    TLRPC.TL_availableEffect tL_availableEffect = E0.effects.get(i3);
                                    if (!hashSet.contains(Long.valueOf(tL_availableEffect.id)) && (tL_availableEffect.emoticon.contains(c) || c.contains(tL_availableEffect.emoticon))) {
                                        if (tL_availableEffect.effect_animation_id == 0) {
                                            arrayList2 = arrayList3;
                                        } else {
                                            arrayList2 = arrayList4;
                                        }
                                        arrayList2.add(vf9.e(tL_availableEffect));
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
                    String str3 = ((qz6) arrayList.get(i4)).a;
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
    public final void e(uz7 uz7Var, int i) {
        jg5 jg5Var = (jg5) this.b;
        uz7 uz7Var2 = (uz7) this.c;
        se5 se5Var = (se5) this.d;
        te5 te5Var = (te5) this.e;
        try {
            jg5Var.c.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
        dk.g(jg5Var.I1, jg5Var.H1, 0L, 604800L, 2, uz7Var2, se5Var, te5Var);
    }

    @Override
    public final Object i(Integer num, Object obj) {
        Context context = (Context) this.b;
        int[] iArr = (int[]) this.c;
        k0c k0cVar = (k0c) this.d;
        vvb vvbVar = (vvb) this.e;
        Float f = (Float) obj;
        LinearLayout i = nu9.i(context, 1);
        LinearLayout linearLayout = new LinearLayout(context);
        i.addView(linearLayout, o6f.t(-2, -2, 1, 0, 0, 0, 0));
        ImageView imageView = new ImageView(context);
        imageView.setImageResource(iArr[num.intValue() - 1]);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        linearLayout.addView(imageView, o6f.o(24, 24));
        if (num.intValue() == 7) {
            for (int i2 = 0; i2 < 2; i2++) {
                ImageView imageView2 = new ImageView(context);
                imageView2.setImageResource(iArr[num.intValue() - 1]);
                imageView2.setScaleType(ImageView.ScaleType.CENTER);
                linearLayout.addView(imageView2, o6f.o(24, 24));
            }
        }
        TextView textView = new TextView(context);
        textView.setTypeface(bm.r1("fonts/num.otf"));
        r1c.X(textView, p0c.d5, k0cVar);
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
        i.addView(textView, o6f.k(0.0f, 3.0f, 0.0f, 0.0f, -1, -2));
        return new svb(vvbVar, i, false);
    }

    @Override
    public final defpackage.gk9 k(int r17, defpackage.sec r18, int[] r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mu.k(int, sec, int[]):gk9");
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
                final g43 g43Var = (g43) obj3;
                final Executor executor = (Executor) obj2;
                final w43 w43Var = (w43) obj;
                exc.getClass();
                yv4 yv4Var = new yv4(g43Var, exc, executor, w43Var) {
                    public final Exception a;
                    public final Executor b;
                    public final w43 c;

                    {
                        this.a = exc;
                        this.b = executor;
                        this.c = w43Var;
                    }

                    @Override
                    public final Object invoke() {
                        Object k33Var;
                        Exception exc2 = this.a;
                        if (exc2 instanceof bp) {
                            int statusCode = ((bp) exc2).getStatusCode();
                            if (statusCode == 16) {
                                k33Var = new j33(exc2.getMessage());
                            } else if (statusCode == 17) {
                                k33Var = new k33("API is not supported: " + exc2.getMessage(), (byte) 3);
                            } else if (statusCode == 8) {
                                k33Var = new o33(exc2.getMessage());
                            } else if (g53.b.contains(Integer.valueOf(statusCode))) {
                                k33Var = new n33(exc2.getMessage());
                            } else {
                                k33Var = new k33("Conditional create failed, failure: " + exc2.getMessage(), (byte) 2);
                            }
                        } else if (exc2 instanceof gnc) {
                            k33Var = new k33("API is unsupported", (byte) 3);
                        } else {
                            k33Var = new k33("Conditional create failed, failure: " + exc2, (byte) 2);
                        }
                        this.b.execute(new qy2(this.c, k33Var, (byte) 11));
                        return emc.a;
                    }
                };
                CredentialProviderPlayServicesImpl.Companion.getClass();
                if (!t53.a((CancellationSignal) obj4)) {
                    yv4Var.invoke();
                    return;
                }
                return;
            default:
                CredentialProviderPlayServicesImpl.runFallbackClearCredFlow$lambda$27((CredentialProviderPlayServicesImpl) obj4, (CancellationSignal) obj3, (Executor) obj2, (w43) obj, exc);
                return;
        }
    }

    @Override
    public final boolean r(om3 om3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, scc sccVar) {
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
                fc7 fc7Var = (fc7) obj;
                if (arrayList.size() <= 1) {
                    j = 0;
                    if (((dn7) arrayList.get(0)).a != znc.h(p30Var.a).e() && charSequence == null && arrayList2 != null) {
                        dn7 dn7Var = (dn7) arrayList.get(0);
                        long j3 = dn7Var.a;
                        Bundle j4 = xu2.j("scrollToTopOnResume", true);
                        if (qi3.B(j3)) {
                            j4.putInt("enc_id", (int) (j3 & 4294967295L));
                        } else if (qi3.D(j3)) {
                            j4.putLong("user_id", j3);
                        } else {
                            j4.putLong("chat_id", -j3);
                        }
                        zv1 zv1Var = new zv1(j4);
                        if (dn7Var.b != 0) {
                            ps4.a(zv1Var, dn7Var);
                        }
                        if (p30Var.v2.v0(zv1Var, true, false)) {
                            zv1Var.ec(arrayList2);
                            if (dn7Var.b != 0) {
                                om3Var.removeSelfFromStack();
                            }
                        } else {
                            om3Var.finishFragment();
                        }
                        return true;
                    }
                } else {
                    j = 0;
                }
                int i3 = 0;
                while (i3 < arrayList.size()) {
                    long j5 = ((dn7) arrayList.get(i3)).a;
                    if (charSequence != null) {
                        j2 = j5;
                        pia.B(p30Var.a).q0(nia.b(charSequence.toString(), j2, null, null, null, true, null, null, null, true, 0, 0, null, false));
                    } else {
                        j2 = j5;
                    }
                    int i4 = p30Var.a;
                    if (arrayList2 != null) {
                        pia.B(i4).p0(arrayList2, j2, false, false, true, 0, 0, null, -1, 0L, 0L, null);
                        tL_document = tL_document2;
                    } else {
                        tL_document = tL_document2;
                        pia.B(i4).q0(nia.e(tL_document, null, fc7Var.k.attachPath, j2, null, null, null, null, null, z2, i, 0, 0, p30Var.l2, false));
                    }
                    i3++;
                    tL_document2 = tL_document;
                }
                om3Var.finishFragment();
                e R = LaunchActivity.R();
                if (R != null) {
                    j41 b0 = j41.b0(R);
                    if (arrayList.size() == 1 && ((dn7) arrayList.get(0)).a == znc.h(p30Var.a).e()) {
                        H = wi6.M0(2131750412, null);
                    } else if (arrayList.size() == 1 && ((dn7) arrayList.get(0)).a > j) {
                        H = wi6.a0(null, null, 2131750411, qi3.s(((dn7) arrayList.get(0)).a));
                    } else if (arrayList.size() == 1 && ((dn7) arrayList.get(0)).a < j) {
                        H = wi6.a0(null, null, 2131750416, qi3.s(((dn7) arrayList.get(0)).a));
                    } else {
                        H = wi6.H(',', "FwdMessageToManyChats", arrayList.size());
                    }
                    b0.Q(2131624029, 36, H).j();
                }
                return true;
            case 2:
                TLRPC.User user = (TLRPC.User) obj3;
                String str = (String) obj2;
                o48 o48Var = (o48) obj;
                by0 by0Var = ((wx0) obj4).d;
                long j6 = ((dn7) arrayList.get(0)).a;
                Bundle j7 = xu2.j("scrollToTopOnResume", true);
                if (qi3.B(j6)) {
                    j7.putInt("enc_id", (int) (j6 & 4294967295L));
                } else if (qi3.D(j6)) {
                    j7.putLong("user_id", j6);
                } else {
                    j7.putLong("chat_id", -j6);
                }
                j7.putString("start_text", "@" + moc.p(user) + " " + str);
                Activity activity = by0Var.m0;
                if (activity instanceof LaunchActivity) {
                    e lastFragment = ((LaunchActivity) activity).O().getLastFragment();
                    if (pk7.u1(by0Var.I).C(j7, lastFragment, null, null)) {
                        o48Var.dismiss();
                        by0Var.e0 = true;
                        bm.r(by0Var.v0);
                        by0Var.E.f();
                        xw7.f(by0Var.I).n(by0Var, 117);
                        xw7.e().n(by0Var, 273);
                        xw7.f(by0Var.I).n(by0Var, 242);
                        if (!by0Var.R0) {
                            super/*android.app.Dialog*/.dismiss();
                            by0Var.R0 = true;
                        }
                        qr5 qr5Var = new qr5(new zv1(j7));
                        qr5Var.b = true;
                        lastFragment.presentFragment(qr5Var);
                    }
                }
                return true;
            default:
                TLRPC.User user2 = (TLRPC.User) obj3;
                String str2 = (String) obj2;
                o48 o48Var2 = (o48) obj;
                u22 u22Var = ((t12) obj4).e;
                long j8 = ((dn7) arrayList.get(0)).a;
                Bundle j9 = xu2.j("scrollToTopOnResume", true);
                if (qi3.B(j8)) {
                    j9.putInt("enc_id", (int) (j8 & 4294967295L));
                } else if (qi3.D(j8)) {
                    j9.putLong("user_id", j8);
                } else {
                    j9.putLong("chat_id", -j8);
                }
                j9.putString("start_text", "@" + moc.p(user2) + " " + str2);
                e eVar = u22Var.k1;
                if (pk7.u1(u22Var.N2).C(j9, eVar, null, null)) {
                    o48Var2.dismiss();
                    u22Var.V(true);
                    qr5 qr5Var2 = new qr5(new zv1(j9));
                    qr5Var2.b = true;
                    eVar.presentFragment(qr5Var2);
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
                yca ycaVar = (yca) obj4;
                TLRPC.User user = (TLRPC.User) obj3;
                TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP = (TLRPC.TL_inputCheckPasswordSRP) obj2;
                TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) obj;
                if (j != 0) {
                    ycaVar.O1 = pk7.u1(ycaVar.a).M0(Long.valueOf(j));
                    ycaVar.U0(user, tL_inputCheckPasswordSRP, twoStepVerificationActivity);
                    return;
                }
                return;
            default:
                pia piaVar = (pia) obj4;
                Uri uri = (Uri) obj3;
                ArrayList arrayList = (ArrayList) obj2;
                d86 d86Var = (d86) obj;
                if (j != 0) {
                    piaVar.P(-j, uri, arrayList, d86Var);
                    return;
                } else {
                    d86Var.run(0L);
                    return;
                }
        }
    }

    @Override
    public final boolean t(om3 om3Var) {
        byte b = this.a;
        return false;
    }

    @Override
    public final void u(de deVar, int i) {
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
                ((zv1) obj4).k9((TLRPC.User) obj3, (AtomicBoolean) obj2, (TLRPC.TL_attachMenuBot) obj);
                return;
            case 13:
                String str2 = (String) obj2;
                String str3 = LaunchActivity.G1;
                jt7 jt7Var = new jt7((e) obj, (LaunchActivity) obj4);
                jt7Var.D0((String) obj3, false);
                if (str2 != null) {
                    String[] split = str2.split(" ", 2);
                    String str4 = split[0];
                    if (split.length > 1) {
                        str = split[1];
                    }
                    m48 m48Var = jt7Var.i1;
                    if (m48Var != null) {
                        m48Var.getEditText().setText(str4);
                    } else {
                        jt7Var.z1 = str4;
                    }
                    m48 m48Var2 = jt7Var.j1;
                    if (m48Var2 != null) {
                        m48Var2.getEditText().setText(str);
                    } else {
                        jt7Var.A1 = str;
                    }
                }
                jt7Var.show();
                return;
            case 14:
                ((cp6) obj4).F1((String) obj3, (String) obj2, (String) obj);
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
            case 27:
                scc sccVar = (scc) obj4;
                HashSet hashSet = (HashSet) obj3;
                HashSet hashSet2 = new HashSet();
                sccVar.B0 = hashSet2;
                hashSet2.addAll(hashSet);
                sccVar.a1(true, false);
                j41.b0(sccVar).U(wi6.J0(hashSet.size(), "TopicsDeleted"), false, new ns4(sccVar, (byte) 4), new djb(sccVar, (ArrayList) obj2, (Runnable) obj, (byte) 16)).j();
                sccVar.E0();
                deVar.dismiss();
                return;
            default:
                h7d h7dVar = (h7d) obj4;
                dj2 dj2Var = (dj2) obj3;
                c cVar = (c) obj2;
                Long l = (Long) obj;
                if (dj2Var.isEnabled()) {
                    boolean b2 = dj2Var.b();
                    dj2Var.setEnabled(false);
                    r11 h = deVar.h(i, true, true);
                    h.d();
                    if (!b2) {
                        cVar.H(false, true, false, new d7d(h7dVar, h, cVar, (byte) 0));
                        return;
                    } else if (cVar.C() < l.longValue()) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, h7dVar.getResourceProvider(), h7dVar.getParentActivity());
                        String M0 = wi6.M0(2131742536, null);
                        de deVar2 = alertDialog$Builder.a;
                        deVar2.S = M0;
                        deVar2.U = wi6.V(null, null, 2131742340, c.t(l.longValue(), false), cVar.s(l.longValue(), true));
                        alertDialog$Builder.g(wi6.M0(2131742534, null), new ila((byte) 3));
                        alertDialog$Builder.j(wi6.M0(2131742378, null), new ztb(h7dVar, (byte) 27));
                        alertDialog$Builder.o();
                        return;
                    } else {
                        d7d d7dVar = new d7d(h7dVar, h, cVar, (byte) 1);
                        c.V("prepare disable backup");
                        cVar.H(true, false, false, new xg2(cVar, d7dVar, (byte) 17));
                        return;
                    }
                }
                return;
        }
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
