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
public final class bu implements nd, ml3, pj, OnFailureListener, jf3, dv7, fw6, NativeLifecycleLock.NativeCallable, NativeLifecycleLock.NativePointerCallable, jj7, kic, aj0 {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;

    public bu(LaunchActivity launchActivity, e eVar, String str, String str2) {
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
                iw6 iw6Var = (iw6) obj4;
                gw6 gw6Var = (gw6) obj3;
                hw6 hw6Var = (hw6) obj2;
                qic qicVar = (qic) obj;
                HashMap hashMap = iw6Var.S1;
                if (hashMap.containsKey(gw6Var)) {
                    StringBuilder sb = new StringBuilder();
                    int size = arrayList.size();
                    int i = 0;
                    while (i < size) {
                        Object obj5 = arrayList.get(i);
                        i++;
                        ew6 ew6Var = (ew6) obj5;
                        if (!TextUtils.isEmpty(ew6Var.a) && !ew6Var.a.startsWith("animated_")) {
                            sb.append(ew6Var.a);
                        }
                    }
                    TLRPC.TL_messages_searchStickers tL_messages_searchStickers = new TLRPC.TL_messages_searchStickers();
                    boolean z = gw6Var.a;
                    String str2 = gw6Var.b;
                    tL_messages_searchStickers.emojis = z;
                    if (!TextUtils.isEmpty(str2)) {
                        tL_messages_searchStickers.lang_code.add(str2);
                    }
                    tL_messages_searchStickers.emoticon = sb.toString();
                    tL_messages_searchStickers.q = gw6Var.c;
                    tL_messages_searchStickers.limit = 100;
                    if (hw6Var == null) {
                        intValue = 0;
                    } else {
                        intValue = hw6Var.b.intValue();
                    }
                    tL_messages_searchStickers.offset = intValue;
                    hashMap.put(gw6Var, Integer.valueOf(iw6Var.getConnectionsManager().sendRequestTyped(tL_messages_searchStickers, new qc((byte) 0), new mv0(iw6Var, gw6Var, hw6Var, qicVar, (byte) 11))));
                    return;
                }
                return;
            case 19:
                ArrayList arrayList3 = (ArrayList) obj3;
                ArrayList arrayList4 = (ArrayList) obj2;
                Runnable runnable = (Runnable) obj;
                TLRPC.messages_AvailableEffects E0 = ah7.s1(((y6a) obj4).W).E0();
                HashSet hashSet = new HashSet();
                if (E0 != null) {
                    for (int i2 = 0; i2 < arrayList.size(); i2++) {
                        try {
                            if (!((ew6) arrayList.get(i2)).a.startsWith("animated_")) {
                                String c = tx3.c(((ew6) arrayList.get(i2)).a);
                                for (int i3 = 0; i3 < E0.effects.size(); i3++) {
                                    TLRPC.TL_availableEffect tL_availableEffect = E0.effects.get(i3);
                                    if (!hashSet.contains(Long.valueOf(tL_availableEffect.id)) && (tL_availableEffect.emoticon.contains(c) || c.contains(tL_availableEffect.emoticon))) {
                                        if (tL_availableEffect.effect_animation_id == 0) {
                                            arrayList2 = arrayList3;
                                        } else {
                                            arrayList2 = arrayList4;
                                        }
                                        arrayList2.add(ga9.e(tL_availableEffect));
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
                    String str3 = ((ew6) arrayList.get(i4)).a;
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
    public final void e(fv7 fv7Var, int i) {
        fd5 fd5Var = (fd5) this.b;
        fv7 fv7Var2 = (fv7) this.c;
        pb5 pb5Var = (pb5) this.d;
        qb5 qb5Var = (qb5) this.e;
        try {
            fd5Var.c.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
        rj.g(fd5Var.I1, fd5Var.H1, 0L, 604800L, 2, fv7Var2, pb5Var, qb5Var);
    }

    @Override
    public final void f(fj0 fj0Var, List list) {
        byte b = this.a;
        Object obj = this.e;
        Object obj2 = this.d;
        Object obj3 = this.c;
        Object obj4 = this.b;
        switch (b) {
            case 24:
                pl.e3(new d7a((c3b) obj4, list, (hg2) obj3, (TLRPC.TL_inputStorePaymentStarsGiveaway) obj2, fj0Var, (Activity) obj, (byte) 6));
                return;
            default:
                pl.e3(new m2b(list, (jic) obj4, (TLRPC.TL_inputStorePaymentStarsTopup) obj3, (TL_stars.TL_starsTopupOption) obj2, (Activity) obj, (byte) 0));
                return;
        }
    }

    @Override
    public final Object g(Integer num, Object obj) {
        Context context = (Context) this.b;
        int[] iArr = (int[]) this.c;
        stb stbVar = (stb) this.d;
        epb epbVar = (epb) this.e;
        Float f = (Float) obj;
        LinearLayout i = ep9.i(context, 1);
        LinearLayout linearLayout = new LinearLayout(context);
        i.addView(linearLayout, sye.t(-2, -2, 1, 0, 0, 0, 0));
        ImageView imageView = new ImageView(context);
        imageView.setImageResource(iArr[num.intValue() - 1]);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        linearLayout.addView(imageView, sye.o(24, 24));
        if (num.intValue() == 7) {
            for (int i2 = 0; i2 < 2; i2++) {
                ImageView imageView2 = new ImageView(context);
                imageView2.setImageResource(iArr[num.intValue() - 1]);
                imageView2.setScaleType(ImageView.ScaleType.CENTER);
                linearLayout.addView(imageView2, sye.o(24, 24));
            }
        }
        TextView textView = new TextView(context);
        textView.setTypeface(pl.p1("fonts/num.otf"));
        uub.X(textView, wtb.j5, stbVar);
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
        i.addView(textView, sye.k(0.0f, 3.0f, 0.0f, 0.0f, -1, -2));
        return new bpb(epbVar, i, false);
    }

    @Override
    public final defpackage.te9 l(int r17, defpackage.r7c r18, int[] r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bu.l(int, r7c, int[]):te9");
    }

    @Override
    public final void n(qd qdVar, int i) {
        byte b = this.a;
        String str = null;
        Object obj = this.e;
        Object obj2 = this.d;
        Object obj3 = this.c;
        Object obj4 = this.b;
        switch (b) {
            case 0:
                ((o) obj4).P((String) obj3, (String) obj2, (iu) obj);
                return;
            case 4:
                ((cw1) obj4).l9((TLRPC.User) obj3, (AtomicBoolean) obj2, (TLRPC.TL_attachMenuBot) obj);
                return;
            case 13:
                String str2 = (String) obj2;
                String str3 = LaunchActivity.C1;
                up7 up7Var = new up7((e) obj, (LaunchActivity) obj4);
                up7Var.C0((String) obj3, false);
                if (str2 != null) {
                    String[] split = str2.split(" ", 2);
                    String str4 = split[0];
                    if (split.length > 1) {
                        str = split[1];
                    }
                    hz7 hz7Var = up7Var.i1;
                    if (hz7Var != null) {
                        hz7Var.getEditText().setText(str4);
                    } else {
                        up7Var.z1 = str4;
                    }
                    hz7 hz7Var2 = up7Var.j1;
                    if (hz7Var2 != null) {
                        hz7Var2.getEditText().setText(str);
                    } else {
                        up7Var.A1 = str;
                    }
                }
                up7Var.show();
                return;
            case 14:
                ((tl6) obj4).w1((String) obj3, (String) obj2, (String) obj);
                return;
            case 16:
                NotificationsCustomSettingsActivity notificationsCustomSettingsActivity = (NotificationsCustomSettingsActivity) obj4;
                notificationsCustomSettingsActivity.getClass();
                SharedPreferences.Editor edit = ((SharedPreferences) obj2).edit();
                edit.putBoolean((String) obj3, ((boolean[]) obj)[0]);
                edit.apply();
                notificationsCustomSettingsActivity.q0(true);
                notificationsCustomSettingsActivity.getNotificationsController().b0(notificationsCustomSettingsActivity.s);
                return;
            case 26:
                r5c r5cVar = (r5c) obj4;
                HashSet hashSet = (HashSet) obj3;
                HashSet hashSet2 = new HashSet();
                r5cVar.B0 = hashSet2;
                hashSet2.addAll(hashSet);
                r5cVar.Z0(true, false);
                c41.b0(r5cVar).U(qf6.J0(hashSet.size(), "TopicsDeleted"), false, new jr4(r5cVar, (byte) 4), new tyb(r5cVar, (ArrayList) obj2, (Runnable) obj, (byte) 3)).j();
                r5cVar.D0();
                qdVar.dismiss();
                return;
            default:
                nzc nzcVar = (nzc) obj4;
                ji2 ji2Var = (ji2) obj3;
                c cVar = (c) obj2;
                Long l = (Long) obj;
                if (ji2Var.isEnabled()) {
                    boolean b2 = ji2Var.b();
                    ji2Var.setEnabled(false);
                    k11 g = qdVar.g(i, true, true);
                    g.d();
                    if (!b2) {
                        cVar.F(false, true, false, new jzc(nzcVar, g, cVar, (byte) 0));
                        return;
                    } else if (cVar.A() < l.longValue()) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, nzcVar.getResourceProvider(), nzcVar.getParentActivity());
                        String M0 = qf6.M0(2131742699, null);
                        qd qdVar2 = alertDialog$Builder.a;
                        qdVar2.S = M0;
                        qdVar2.U = qf6.V(null, null, 2131742507, c.r(l.longValue(), false), cVar.q(l.longValue(), true));
                        alertDialog$Builder.g(qf6.M0(2131742697, null), new dx9((byte) 26));
                        alertDialog$Builder.j(qf6.M0(2131742545, null), new dzb(nzcVar, (byte) 18));
                        alertDialog$Builder.o();
                        return;
                    } else {
                        jzc jzcVar = new jzc(nzcVar, g, cVar, (byte) 1);
                        c.S("prepare disable backup");
                        cVar.F(true, false, false, new hg2(cVar, jzcVar, (byte) 18));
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
                final p33 p33Var = (p33) obj3;
                final Executor executor = (Executor) obj2;
                final f43 f43Var = (f43) obj;
                exc.getClass();
                lu4 lu4Var = new lu4(p33Var, exc, executor, f43Var) {
                    public final Exception a;
                    public final Executor b;
                    public final f43 c;

                    {
                        this.a = exc;
                        this.b = executor;
                        this.c = f43Var;
                    }

                    @Override
                    public final Object invoke() {
                        Object s23Var;
                        Exception exc2 = this.a;
                        if (exc2 instanceof oo) {
                            int statusCode = ((oo) exc2).getStatusCode();
                            if (statusCode == 16) {
                                s23Var = new r23(exc2.getMessage());
                            } else if (statusCode == 17) {
                                s23Var = new s23("API is not supported: " + exc2.getMessage(), (byte) 3);
                            } else if (statusCode == 8) {
                                s23Var = new w23(exc2.getMessage());
                            } else if (p43.b.contains(Integer.valueOf(statusCode))) {
                                s23Var = new v23(exc2.getMessage());
                            } else {
                                s23Var = new s23("Conditional create failed, failure: " + exc2.getMessage(), (byte) 2);
                            }
                        } else if (exc2 instanceof egc) {
                            s23Var = new s23("API is unsupported", (byte) 3);
                        } else {
                            s23Var = new s23("Conditional create failed, failure: " + exc2, (byte) 2);
                        }
                        this.b.execute(new zw2(this.c, s23Var, (byte) 12));
                        return gfc.a;
                    }
                };
                CredentialProviderPlayServicesImpl.Companion.getClass();
                if (!d53.a((CancellationSignal) obj4)) {
                    lu4Var.invoke();
                    return;
                }
                return;
            default:
                CredentialProviderPlayServicesImpl.$r8$lambda$ZiuN7M7j6nhSxISGIiu1ycEfVYw((CredentialProviderPlayServicesImpl) obj4, (CancellationSignal) obj3, (Executor) obj2, (f43) obj, exc);
                return;
        }
    }

    @Override
    public final boolean r(sl3 sl3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, r5c r5cVar) {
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
                g30 g30Var = (g30) obj4;
                ArrayList arrayList2 = (ArrayList) obj2;
                TLRPC.TL_document tL_document2 = (TLRPC.TL_document) obj3;
                u87 u87Var = (u87) obj;
                if (arrayList.size() <= 1) {
                    j = 0;
                    if (((oj7) arrayList.get(0)).a != ygc.h(g30Var.a).e() && charSequence == null && arrayList2 != null) {
                        oj7 oj7Var = (oj7) arrayList.get(0);
                        long j3 = oj7Var.a;
                        Bundle k = zt2.k("scrollToTopOnResume", true);
                        if (vh3.B(j3)) {
                            k.putInt("enc_id", (int) (j3 & 4294967295L));
                        } else if (vh3.D(j3)) {
                            k.putLong("user_id", j3);
                        } else {
                            k.putLong("chat_id", -j3);
                        }
                        cw1 cw1Var = new cw1(k);
                        if (oj7Var.b != 0) {
                            lr4.a(cw1Var, oj7Var);
                        }
                        if (g30Var.v2.u0(cw1Var, true, false)) {
                            cw1Var.bc(arrayList2);
                            if (oj7Var.b != 0) {
                                sl3Var.removeSelfFromStack();
                            }
                        } else {
                            sl3Var.finishFragment();
                        }
                        return true;
                    }
                } else {
                    j = 0;
                }
                int i3 = 0;
                while (i3 < arrayList.size()) {
                    long j4 = ((oj7) arrayList.get(i3)).a;
                    if (charSequence != null) {
                        j2 = j4;
                        dda.B(g30Var.a).q0(bda.b(charSequence.toString(), j2, null, null, null, true, null, null, null, true, 0, 0, null, false));
                    } else {
                        j2 = j4;
                    }
                    int i4 = g30Var.a;
                    if (arrayList2 != null) {
                        dda.B(i4).p0(arrayList2, j2, false, false, true, 0, 0, null, -1, 0L, 0L, null);
                        tL_document = tL_document2;
                    } else {
                        tL_document = tL_document2;
                        dda.B(i4).q0(bda.e(tL_document, null, u87Var.k.attachPath, j2, null, null, null, null, null, z2, i, 0, 0, g30Var.l2, false));
                    }
                    i3++;
                    tL_document2 = tL_document;
                }
                sl3Var.finishFragment();
                e Q = LaunchActivity.Q();
                if (Q != null) {
                    c41 b0 = c41.b0(Q);
                    if (arrayList.size() == 1 && ((oj7) arrayList.get(0)).a == ygc.h(g30Var.a).e()) {
                        H = qf6.M0(2131750451, null);
                    } else if (arrayList.size() == 1 && ((oj7) arrayList.get(0)).a > j) {
                        H = qf6.a0(null, null, 2131750450, vh3.s(((oj7) arrayList.get(0)).a));
                    } else if (arrayList.size() == 1 && ((oj7) arrayList.get(0)).a < j) {
                        H = qf6.a0(null, null, 2131750455, vh3.s(((oj7) arrayList.get(0)).a));
                    } else {
                        H = qf6.H(',', "FwdMessageToManyChats", arrayList.size());
                    }
                    b0.Q(2131624029, 36, H).j();
                }
                return true;
            case 2:
                TLRPC.User user = (TLRPC.User) obj3;
                String str = (String) obj2;
                jz7 jz7Var = (jz7) obj;
                vx0 vx0Var = ((qx0) obj4).d;
                long j5 = ((oj7) arrayList.get(0)).a;
                Bundle k2 = zt2.k("scrollToTopOnResume", true);
                if (vh3.B(j5)) {
                    k2.putInt("enc_id", (int) (j5 & 4294967295L));
                } else if (vh3.D(j5)) {
                    k2.putLong("user_id", j5);
                } else {
                    k2.putLong("chat_id", -j5);
                }
                k2.putString("start_text", "@" + mhc.p(user) + " " + str);
                Activity activity = vx0Var.m0;
                if (activity instanceof LaunchActivity) {
                    e lastFragment = ((LaunchActivity) activity).N().getLastFragment();
                    if (ah7.s1(vx0Var.I).C(k2, lastFragment, null, null)) {
                        jz7Var.dismiss();
                        vx0Var.e0 = true;
                        pl.r(vx0Var.v0);
                        vx0Var.E.f();
                        es7.f(vx0Var.I).n(vx0Var, 115);
                        es7.e().n(vx0Var, 268);
                        es7.f(vx0Var.I).n(vx0Var, 237);
                        if (!vx0Var.R0) {
                            vx0.f(vx0Var);
                            vx0Var.R0 = true;
                        }
                        po5 po5Var = new po5(new cw1(k2));
                        po5Var.b = true;
                        lastFragment.presentFragment(po5Var);
                    }
                }
                return true;
            default:
                TLRPC.User user2 = (TLRPC.User) obj3;
                String str2 = (String) obj2;
                jz7 jz7Var2 = (jz7) obj;
                x22 x22Var = ((w12) obj4).e;
                long j6 = ((oj7) arrayList.get(0)).a;
                Bundle k3 = zt2.k("scrollToTopOnResume", true);
                if (vh3.B(j6)) {
                    k3.putInt("enc_id", (int) (j6 & 4294967295L));
                } else if (vh3.D(j6)) {
                    k3.putLong("user_id", j6);
                } else {
                    k3.putLong("chat_id", -j6);
                }
                k3.putString("start_text", "@" + mhc.p(user2) + " " + str2);
                e eVar = x22Var.k1;
                if (ah7.s1(x22Var.N2).C(k3, eVar, null, null)) {
                    jz7Var2.dismiss();
                    x22Var.W(true);
                    po5 po5Var2 = new po5(new cw1(k3));
                    po5Var2.b = true;
                    eVar.presentFragment(po5Var2);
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
                n7a n7aVar = (n7a) obj4;
                TLRPC.User user = (TLRPC.User) obj3;
                TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP = (TLRPC.TL_inputCheckPasswordSRP) obj2;
                TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) obj;
                if (j != 0) {
                    n7aVar.O1 = ah7.s1(n7aVar.a).M0(Long.valueOf(j));
                    n7aVar.T0(user, tL_inputCheckPasswordSRP, twoStepVerificationActivity);
                    return;
                }
                return;
            default:
                dda ddaVar = (dda) obj4;
                Uri uri = (Uri) obj3;
                ArrayList arrayList = (ArrayList) obj2;
                c56 c56Var = (c56) obj;
                if (j != 0) {
                    ddaVar.P(-j, uri, arrayList, c56Var);
                    return;
                } else {
                    c56Var.run(0L);
                    return;
                }
        }
    }

    @Override
    public final boolean t(sl3 sl3Var) {
        byte b = this.a;
        return false;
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
                ((cw1) obj3).H8((TLRPC.TL_document) obj2, (String) obj, this.e, z, i);
                return;
            case 4:
            case 5:
            default:
                ((ny2) obj3).k((TLRPC.Document) obj2, (String) obj, this.e, z, i, i2);
                return;
            case 6:
                p82 p82Var = (p82) obj3;
                p82Var.v0.a((TLRPC.TL_messageMediaPoll) obj, p82Var.d0, p82Var.z1, (ArrayList) obj2, z, i, ((Long) this.e).longValue());
                p82Var.d.W(true);
                return;
            case 7:
                ny2 ny2Var = (ny2) obj3;
                TLRPC.Document document = (TLRPC.Document) obj;
                TLRPC.BotInlineResult botInlineResult2 = (TLRPC.BotInlineResult) obj2;
                if (document != null) {
                    botInlineResult = document;
                } else {
                    botInlineResult = botInlineResult2;
                }
                ny2Var.u(botInlineResult, this.e, z, i, i2);
                return;
        }
    }

    public bu(Object obj, Object obj2, Object obj3, String str, byte b) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.c = str;
        this.e = obj3;
    }

    public bu(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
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
