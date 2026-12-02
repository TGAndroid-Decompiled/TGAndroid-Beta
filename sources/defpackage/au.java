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
public final class au implements md, ll3, oj, OnFailureListener, if3, dv7, ew6, NativeLifecycleLock.NativeCallable, NativeLifecycleLock.NativePointerCallable, jj7, kic, zi0 {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;

    public au(LaunchActivity launchActivity, e eVar, String str, String str2) {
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
                hw6 hw6Var = (hw6) obj4;
                fw6 fw6Var = (fw6) obj3;
                gw6 gw6Var = (gw6) obj2;
                qic qicVar = (qic) obj;
                HashMap hashMap = hw6Var.S1;
                if (hashMap.containsKey(fw6Var)) {
                    StringBuilder sb = new StringBuilder();
                    int size = arrayList.size();
                    int i = 0;
                    while (i < size) {
                        Object obj5 = arrayList.get(i);
                        i++;
                        dw6 dw6Var = (dw6) obj5;
                        if (!TextUtils.isEmpty(dw6Var.a) && !dw6Var.a.startsWith("animated_")) {
                            sb.append(dw6Var.a);
                        }
                    }
                    TLRPC.TL_messages_searchStickers tL_messages_searchStickers = new TLRPC.TL_messages_searchStickers();
                    boolean z = fw6Var.a;
                    String str2 = fw6Var.b;
                    tL_messages_searchStickers.emojis = z;
                    if (!TextUtils.isEmpty(str2)) {
                        tL_messages_searchStickers.lang_code.add(str2);
                    }
                    tL_messages_searchStickers.emoticon = sb.toString();
                    tL_messages_searchStickers.q = fw6Var.c;
                    tL_messages_searchStickers.limit = 100;
                    if (gw6Var == null) {
                        intValue = 0;
                    } else {
                        intValue = gw6Var.b.intValue();
                    }
                    tL_messages_searchStickers.offset = intValue;
                    hashMap.put(fw6Var, Integer.valueOf(hw6Var.getConnectionsManager().sendRequestTyped(tL_messages_searchStickers, new pc((byte) 0), new lv0(hw6Var, fw6Var, gw6Var, qicVar, (byte) 11))));
                    return;
                }
                return;
            case 19:
                ArrayList arrayList3 = (ArrayList) obj3;
                ArrayList arrayList4 = (ArrayList) obj2;
                Runnable runnable = (Runnable) obj;
                TLRPC.messages_AvailableEffects E0 = zg7.s1(((y6a) obj4).W).E0();
                HashSet hashSet = new HashSet();
                if (E0 != null) {
                    for (int i2 = 0; i2 < arrayList.size(); i2++) {
                        try {
                            if (!((dw6) arrayList.get(i2)).a.startsWith("animated_")) {
                                String c = sx3.c(((dw6) arrayList.get(i2)).a);
                                for (int i3 = 0; i3 < E0.effects.size(); i3++) {
                                    TLRPC.TL_availableEffect tL_availableEffect = E0.effects.get(i3);
                                    if (!hashSet.contains(Long.valueOf(tL_availableEffect.id)) && (tL_availableEffect.emoticon.contains(c) || c.contains(tL_availableEffect.emoticon))) {
                                        if (tL_availableEffect.effect_animation_id == 0) {
                                            arrayList2 = arrayList3;
                                        } else {
                                            arrayList2 = arrayList4;
                                        }
                                        arrayList2.add(fa9.e(tL_availableEffect));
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
                    String str3 = ((dw6) arrayList.get(i4)).a;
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
        ed5 ed5Var = (ed5) this.b;
        fv7 fv7Var2 = (fv7) this.c;
        ob5 ob5Var = (ob5) this.d;
        pb5 pb5Var = (pb5) this.e;
        try {
            ed5Var.c.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
        qj.g(ed5Var.I1, ed5Var.H1, 0L, 604800L, 2, fv7Var2, ob5Var, pb5Var);
    }

    @Override
    public final void f(ej0 ej0Var, List list) {
        byte b = this.a;
        Object obj = this.e;
        Object obj2 = this.d;
        Object obj3 = this.c;
        Object obj4 = this.b;
        switch (b) {
            case 24:
                ol.d3(new d7a((c3b) obj4, list, (gg2) obj3, (TLRPC.TL_inputStorePaymentStarsGiveaway) obj2, ej0Var, (Activity) obj, (byte) 6));
                return;
            default:
                ol.d3(new m2b(list, (jic) obj4, (TLRPC.TL_inputStorePaymentStarsTopup) obj3, (TL_stars.TL_starsTopupOption) obj2, (Activity) obj, (byte) 0));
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
        LinearLayout j = dn9.j(context, 1);
        LinearLayout linearLayout = new LinearLayout(context);
        j.addView(linearLayout, tye.t(-2, -2, 1, 0, 0, 0, 0));
        ImageView imageView = new ImageView(context);
        imageView.setImageResource(iArr[num.intValue() - 1]);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        linearLayout.addView(imageView, tye.o(24, 24));
        if (num.intValue() == 7) {
            for (int i = 0; i < 2; i++) {
                ImageView imageView2 = new ImageView(context);
                imageView2.setImageResource(iArr[num.intValue() - 1]);
                imageView2.setScaleType(ImageView.ScaleType.CENTER);
                linearLayout.addView(imageView2, tye.o(24, 24));
            }
        }
        TextView textView = new TextView(context);
        textView.setTypeface(ol.o1("fonts/num.otf"));
        vub.X(textView, xtb.j5, stbVar);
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
        j.addView(textView, tye.k(0.0f, 3.0f, 0.0f, 0.0f, -1, -2));
        return new bpb(epbVar, j, false);
    }

    @Override
    public final defpackage.te9 l(int r17, defpackage.r7c r18, int[] r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.au.l(int, r7c, int[]):te9");
    }

    @Override
    public final void n(pd pdVar, int i) {
        byte b = this.a;
        String str = null;
        Object obj = this.e;
        Object obj2 = this.d;
        Object obj3 = this.c;
        Object obj4 = this.b;
        switch (b) {
            case 0:
                ((o) obj4).P((String) obj3, (String) obj2, (hu) obj);
                return;
            case 4:
                ((bw1) obj4).l9((TLRPC.User) obj3, (AtomicBoolean) obj2, (TLRPC.TL_attachMenuBot) obj);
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
                ((sl6) obj4).w1((String) obj3, (String) obj2, (String) obj);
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
                b41.b0(r5cVar).U(pf6.J0(hashSet.size(), "TopicsDeleted"), false, new ir4(r5cVar, (byte) 4), new uyb(r5cVar, (ArrayList) obj2, (Runnable) obj, (byte) 3)).j();
                r5cVar.D0();
                pdVar.dismiss();
                return;
            default:
                nzc nzcVar = (nzc) obj4;
                ii2 ii2Var = (ii2) obj3;
                c cVar = (c) obj2;
                Long l = (Long) obj;
                if (ii2Var.isEnabled()) {
                    boolean b2 = ii2Var.b();
                    ii2Var.setEnabled(false);
                    j11 g = pdVar.g(i, true, true);
                    g.d();
                    if (!b2) {
                        cVar.F(false, true, false, new jzc(nzcVar, g, cVar, (byte) 0));
                        return;
                    } else if (cVar.A() < l.longValue()) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, nzcVar.getResourceProvider(), nzcVar.getParentActivity());
                        String M0 = pf6.M0(2131742702, null);
                        pd pdVar2 = alertDialog$Builder.a;
                        pdVar2.S = M0;
                        pdVar2.U = pf6.V(null, null, 2131742510, c.r(l.longValue(), false), cVar.q(l.longValue(), true));
                        alertDialog$Builder.g(pf6.M0(2131742700, null), new dx9((byte) 26));
                        alertDialog$Builder.j(pf6.M0(2131742548, null), new ezb(nzcVar, (byte) 18));
                        alertDialog$Builder.o();
                        return;
                    } else {
                        jzc jzcVar = new jzc(nzcVar, g, cVar, (byte) 1);
                        c.S("prepare disable backup");
                        cVar.F(true, false, false, new gg2(cVar, jzcVar, (byte) 18));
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
                final o33 o33Var = (o33) obj3;
                final Executor executor = (Executor) obj2;
                final e43 e43Var = (e43) obj;
                exc.getClass();
                ku4 ku4Var = new ku4(o33Var, exc, executor, e43Var) {
                    public final Exception a;
                    public final Executor b;
                    public final e43 c;

                    {
                        this.a = exc;
                        this.b = executor;
                        this.c = e43Var;
                    }

                    @Override
                    public final Object invoke() {
                        Object r23Var;
                        Exception exc2 = this.a;
                        if (exc2 instanceof no) {
                            int statusCode = ((no) exc2).getStatusCode();
                            if (statusCode == 16) {
                                r23Var = new q23(exc2.getMessage());
                            } else if (statusCode == 17) {
                                r23Var = new r23("API is not supported: " + exc2.getMessage(), (byte) 3);
                            } else if (statusCode == 8) {
                                r23Var = new v23(exc2.getMessage());
                            } else if (o43.b.contains(Integer.valueOf(statusCode))) {
                                r23Var = new u23(exc2.getMessage());
                            } else {
                                r23Var = new r23("Conditional create failed, failure: " + exc2.getMessage(), (byte) 2);
                            }
                        } else if (exc2 instanceof egc) {
                            r23Var = new r23("API is unsupported", (byte) 3);
                        } else {
                            r23Var = new r23("Conditional create failed, failure: " + exc2, (byte) 2);
                        }
                        this.b.execute(new yw2(this.c, r23Var, (byte) 12));
                        return gfc.a;
                    }
                };
                CredentialProviderPlayServicesImpl.Companion.getClass();
                if (!c53.a((CancellationSignal) obj4)) {
                    ku4Var.invoke();
                    return;
                }
                return;
            default:
                CredentialProviderPlayServicesImpl.$r8$lambda$ZiuN7M7j6nhSxISGIiu1ycEfVYw((CredentialProviderPlayServicesImpl) obj4, (CancellationSignal) obj3, (Executor) obj2, (e43) obj, exc);
                return;
        }
    }

    @Override
    public final boolean r(rl3 rl3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, r5c r5cVar) {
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
                f30 f30Var = (f30) obj4;
                ArrayList arrayList2 = (ArrayList) obj2;
                TLRPC.TL_document tL_document2 = (TLRPC.TL_document) obj3;
                t87 t87Var = (t87) obj;
                if (arrayList.size() <= 1) {
                    j = 0;
                    if (((oj7) arrayList.get(0)).a != ygc.h(f30Var.a).e() && charSequence == null && arrayList2 != null) {
                        oj7 oj7Var = (oj7) arrayList.get(0);
                        long j3 = oj7Var.a;
                        Bundle l = wt2.l("scrollToTopOnResume", true);
                        if (uh3.B(j3)) {
                            l.putInt("enc_id", (int) (j3 & 4294967295L));
                        } else if (uh3.D(j3)) {
                            l.putLong("user_id", j3);
                        } else {
                            l.putLong("chat_id", -j3);
                        }
                        bw1 bw1Var = new bw1(l);
                        if (oj7Var.b != 0) {
                            kr4.a(bw1Var, oj7Var);
                        }
                        if (f30Var.v2.u0(bw1Var, true, false)) {
                            bw1Var.cc(arrayList2);
                            if (oj7Var.b != 0) {
                                rl3Var.removeSelfFromStack();
                            }
                        } else {
                            rl3Var.finishFragment();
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
                        dda.B(f30Var.a).q0(bda.b(charSequence.toString(), j2, null, null, null, true, null, null, null, true, 0, 0, null, false));
                    } else {
                        j2 = j4;
                    }
                    int i4 = f30Var.a;
                    if (arrayList2 != null) {
                        dda.B(i4).p0(arrayList2, j2, false, false, true, 0, 0, null, -1, 0L, 0L, null);
                        tL_document = tL_document2;
                    } else {
                        tL_document = tL_document2;
                        dda.B(i4).q0(bda.e(tL_document, null, t87Var.k.attachPath, j2, null, null, null, null, null, z2, i, 0, 0, f30Var.l2, false));
                    }
                    i3++;
                    tL_document2 = tL_document;
                }
                rl3Var.finishFragment();
                e Q = LaunchActivity.Q();
                if (Q != null) {
                    b41 b0 = b41.b0(Q);
                    if (arrayList.size() == 1 && ((oj7) arrayList.get(0)).a == ygc.h(f30Var.a).e()) {
                        H = pf6.M0(2131750451, null);
                    } else if (arrayList.size() == 1 && ((oj7) arrayList.get(0)).a > j) {
                        H = pf6.a0(null, null, 2131750450, uh3.s(((oj7) arrayList.get(0)).a));
                    } else if (arrayList.size() == 1 && ((oj7) arrayList.get(0)).a < j) {
                        H = pf6.a0(null, null, 2131750455, uh3.s(((oj7) arrayList.get(0)).a));
                    } else {
                        H = pf6.H(',', "FwdMessageToManyChats", arrayList.size());
                    }
                    b0.Q(2131624029, 36, H).j();
                }
                return true;
            case 2:
                TLRPC.User user = (TLRPC.User) obj3;
                String str = (String) obj2;
                jz7 jz7Var = (jz7) obj;
                ux0 ux0Var = ((px0) obj4).d;
                long j5 = ((oj7) arrayList.get(0)).a;
                Bundle l2 = wt2.l("scrollToTopOnResume", true);
                if (uh3.B(j5)) {
                    l2.putInt("enc_id", (int) (j5 & 4294967295L));
                } else if (uh3.D(j5)) {
                    l2.putLong("user_id", j5);
                } else {
                    l2.putLong("chat_id", -j5);
                }
                l2.putString("start_text", "@" + mhc.p(user) + " " + str);
                Activity activity = ux0Var.m0;
                if (activity instanceof LaunchActivity) {
                    e lastFragment = ((LaunchActivity) activity).N().getLastFragment();
                    if (zg7.s1(ux0Var.I).C(l2, lastFragment, null, null)) {
                        jz7Var.dismiss();
                        ux0Var.e0 = true;
                        ol.r(ux0Var.v0);
                        ux0Var.E.f();
                        es7.f(ux0Var.I).n(ux0Var, 115);
                        es7.e().n(ux0Var, 268);
                        es7.f(ux0Var.I).n(ux0Var, 237);
                        if (!ux0Var.R0) {
                            ux0.f(ux0Var);
                            ux0Var.R0 = true;
                        }
                        oo5 oo5Var = new oo5(new bw1(l2));
                        oo5Var.b = true;
                        lastFragment.presentFragment(oo5Var);
                    }
                }
                return true;
            default:
                TLRPC.User user2 = (TLRPC.User) obj3;
                String str2 = (String) obj2;
                jz7 jz7Var2 = (jz7) obj;
                w22 w22Var = ((v12) obj4).e;
                long j6 = ((oj7) arrayList.get(0)).a;
                Bundle l3 = wt2.l("scrollToTopOnResume", true);
                if (uh3.B(j6)) {
                    l3.putInt("enc_id", (int) (j6 & 4294967295L));
                } else if (uh3.D(j6)) {
                    l3.putLong("user_id", j6);
                } else {
                    l3.putLong("chat_id", -j6);
                }
                l3.putString("start_text", "@" + mhc.p(user2) + " " + str2);
                e eVar = w22Var.k1;
                if (zg7.s1(w22Var.N2).C(l3, eVar, null, null)) {
                    jz7Var2.dismiss();
                    w22Var.W(true);
                    oo5 oo5Var2 = new oo5(new bw1(l3));
                    oo5Var2.b = true;
                    eVar.presentFragment(oo5Var2);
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
                    n7aVar.O1 = zg7.s1(n7aVar.a).M0(Long.valueOf(j));
                    n7aVar.T0(user, tL_inputCheckPasswordSRP, twoStepVerificationActivity);
                    return;
                }
                return;
            default:
                dda ddaVar = (dda) obj4;
                Uri uri = (Uri) obj3;
                ArrayList arrayList = (ArrayList) obj2;
                b56 b56Var = (b56) obj;
                if (j != 0) {
                    ddaVar.P(-j, uri, arrayList, b56Var);
                    return;
                } else {
                    b56Var.run(0L);
                    return;
                }
        }
    }

    @Override
    public final boolean t(rl3 rl3Var) {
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
                ((bw1) obj3).H8((TLRPC.TL_document) obj2, (String) obj, this.e, z, i);
                return;
            case 4:
            case 5:
            default:
                ((my2) obj3).k((TLRPC.Document) obj2, (String) obj, this.e, z, i, i2);
                return;
            case 6:
                o82 o82Var = (o82) obj3;
                o82Var.v0.a((TLRPC.TL_messageMediaPoll) obj, o82Var.d0, o82Var.z1, (ArrayList) obj2, z, i, ((Long) this.e).longValue());
                o82Var.d.W(true);
                return;
            case 7:
                my2 my2Var = (my2) obj3;
                TLRPC.Document document = (TLRPC.Document) obj;
                TLRPC.BotInlineResult botInlineResult2 = (TLRPC.BotInlineResult) obj2;
                if (document != null) {
                    botInlineResult = document;
                } else {
                    botInlineResult = botInlineResult2;
                }
                my2Var.u(botInlineResult, this.e, z, i, i2);
                return;
        }
    }

    public au(Object obj, Object obj2, Object obj3, String str, byte b) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.c = str;
        this.e = obj3;
    }

    public au(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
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
