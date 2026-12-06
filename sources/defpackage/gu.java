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
public final class gu implements td, rl3, vj, OnFailureListener, of3, uw7, vw6, NativeLifecycleLock.NativeCallable, NativeLifecycleLock.NativePointerCallable, ak7, gkc, fj0 {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;

    public gu(LaunchActivity launchActivity, e eVar, String str, String str2) {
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
                ((gw1) obj3).H8((TLRPC.TL_document) obj2, (String) obj, this.e, z, i);
                return;
            case 4:
            case 5:
            default:
                ((ry2) obj3).k((TLRPC.Document) obj2, (String) obj, this.e, z, i, i2);
                return;
            case 6:
                t82 t82Var = (t82) obj3;
                t82Var.v0.c((TLRPC.TL_messageMediaPoll) obj, t82Var.d0, t82Var.z1, (ArrayList) obj2, z, i, ((Long) this.e).longValue());
                t82Var.d.W(true);
                return;
            case 7:
                ry2 ry2Var = (ry2) obj3;
                TLRPC.Document document = (TLRPC.Document) obj;
                TLRPC.BotInlineResult botInlineResult2 = (TLRPC.BotInlineResult) obj2;
                if (document != null) {
                    botInlineResult = document;
                } else {
                    botInlineResult = botInlineResult2;
                }
                ry2Var.u(botInlineResult, this.e, z, i, i2);
                return;
        }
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
                yw6 yw6Var = (yw6) obj4;
                ww6 ww6Var = (ww6) obj3;
                xw6 xw6Var = (xw6) obj2;
                mkc mkcVar = (mkc) obj;
                HashMap hashMap = yw6Var.S1;
                if (hashMap.containsKey(ww6Var)) {
                    StringBuilder sb = new StringBuilder();
                    int size = arrayList.size();
                    int i = 0;
                    while (i < size) {
                        Object obj5 = arrayList.get(i);
                        i++;
                        uw6 uw6Var = (uw6) obj5;
                        if (!TextUtils.isEmpty(uw6Var.a) && !uw6Var.a.startsWith("animated_")) {
                            sb.append(uw6Var.a);
                        }
                    }
                    TLRPC.TL_messages_searchStickers tL_messages_searchStickers = new TLRPC.TL_messages_searchStickers();
                    boolean z = ww6Var.a;
                    String str2 = ww6Var.b;
                    tL_messages_searchStickers.emojis = z;
                    if (!TextUtils.isEmpty(str2)) {
                        tL_messages_searchStickers.lang_code.add(str2);
                    }
                    tL_messages_searchStickers.emoticon = sb.toString();
                    tL_messages_searchStickers.q = ww6Var.c;
                    tL_messages_searchStickers.limit = 100;
                    if (xw6Var == null) {
                        intValue = 0;
                    } else {
                        intValue = xw6Var.b.intValue();
                    }
                    tL_messages_searchStickers.offset = intValue;
                    hashMap.put(ww6Var, Integer.valueOf(yw6Var.getConnectionsManager().sendRequestTyped(tL_messages_searchStickers, new sc((byte) 0), new rv0(yw6Var, ww6Var, xw6Var, mkcVar, (byte) 11))));
                    return;
                }
                return;
            case 19:
                ArrayList arrayList3 = (ArrayList) obj3;
                ArrayList arrayList4 = (ArrayList) obj2;
                Runnable runnable = (Runnable) obj;
                TLRPC.messages_AvailableEffects E0 = qh7.s1(((r8a) obj4).W).E0();
                HashSet hashSet = new HashSet();
                if (E0 != null) {
                    for (int i2 = 0; i2 < arrayList.size(); i2++) {
                        try {
                            if (!((uw6) arrayList.get(i2)).a.startsWith("animated_")) {
                                String c = yx3.c(((uw6) arrayList.get(i2)).a);
                                for (int i3 = 0; i3 < E0.effects.size(); i3++) {
                                    TLRPC.TL_availableEffect tL_availableEffect = E0.effects.get(i3);
                                    if (!hashSet.contains(Long.valueOf(tL_availableEffect.id)) && (tL_availableEffect.emoticon.contains(c) || c.contains(tL_availableEffect.emoticon))) {
                                        if (tL_availableEffect.effect_animation_id == 0) {
                                            arrayList2 = arrayList3;
                                        } else {
                                            arrayList2 = arrayList4;
                                        }
                                        arrayList2.add(wb9.e(tL_availableEffect));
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
                    String str3 = ((uw6) arrayList.get(i4)).a;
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
    public final Object f(Integer num, Object obj) {
        Context context = (Context) this.b;
        int[] iArr = (int[]) this.c;
        nvb nvbVar = (nvb) this.d;
        zqb zqbVar = (zqb) this.e;
        Float f = (Float) obj;
        LinearLayout j = to9.j(context, 1);
        LinearLayout linearLayout = new LinearLayout(context);
        j.addView(linearLayout, n0f.t(-2, -2, 1, 0, 0, 0, 0));
        ImageView imageView = new ImageView(context);
        imageView.setImageResource(iArr[num.intValue() - 1]);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        linearLayout.addView(imageView, n0f.o(24, 24));
        if (num.intValue() == 7) {
            for (int i = 0; i < 2; i++) {
                ImageView imageView2 = new ImageView(context);
                imageView2.setImageResource(iArr[num.intValue() - 1]);
                imageView2.setScaleType(ImageView.ScaleType.CENTER);
                linearLayout.addView(imageView2, n0f.o(24, 24));
            }
        }
        TextView textView = new TextView(context);
        textView.setTypeface(ul.p1("fonts/num.otf"));
        qwb.X(textView, svb.j5, nvbVar);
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
        j.addView(textView, n0f.k(0.0f, 3.0f, 0.0f, 0.0f, -1, -2));
        return new wqb(zqbVar, j, false);
    }

    @Override
    public final void g(kj0 kj0Var, List list) {
        byte b = this.a;
        Object obj = this.e;
        Object obj2 = this.d;
        Object obj3 = this.c;
        Object obj4 = this.b;
        switch (b) {
            case 24:
                ul.e3(new w4a((x4b) obj4, list, (lg2) obj3, (TLRPC.TL_inputStorePaymentStarsGiveaway) obj2, kj0Var, (Activity) obj));
                return;
            default:
                ul.e3(new h4b((Object) list, (Object) ((fkc) obj4), (TLObject) ((TLRPC.TL_inputStorePaymentStarsTopup) obj3), (TLObject) ((TL_stars.TL_starsTopupOption) obj2), (KeyEvent.Callback) ((Activity) obj), (byte) 1));
                return;
        }
    }

    @Override
    public final void h(ww7 ww7Var, int i) {
        td5 td5Var = (td5) this.b;
        ww7 ww7Var2 = (ww7) this.c;
        dc5 dc5Var = (dc5) this.d;
        ec5 ec5Var = (ec5) this.e;
        try {
            td5Var.c.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
        xj.g(td5Var.I1, td5Var.H1, 0L, 604800L, 2, ww7Var2, dc5Var, ec5Var);
    }

    @Override
    public final defpackage.ig9 i(int r17, defpackage.l9c r18, int[] r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gu.i(int, l9c, int[]):ig9");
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
                final t33 t33Var = (t33) obj3;
                final Executor executor = (Executor) obj2;
                final j43 j43Var = (j43) obj;
                exc.getClass();
                yu4 yu4Var = new yu4(t33Var, exc, executor, j43Var) {
                    public final Exception a;
                    public final Executor b;
                    public final j43 c;

                    {
                        this.a = exc;
                        this.b = executor;
                        this.c = j43Var;
                    }

                    @Override
                    public final Object invoke() {
                        Object w23Var;
                        Exception exc2 = this.a;
                        if (exc2 instanceof to) {
                            int statusCode = ((to) exc2).getStatusCode();
                            if (statusCode == 16) {
                                w23Var = new v23(exc2.getMessage());
                            } else if (statusCode == 17) {
                                w23Var = new w23("API is not supported: " + exc2.getMessage(), (byte) 3);
                            } else if (statusCode == 8) {
                                w23Var = new a33(exc2.getMessage());
                            } else if (s43.b.contains(Integer.valueOf(statusCode))) {
                                w23Var = new z23(exc2.getMessage());
                            } else {
                                w23Var = new w23("Conditional create failed, failure: " + exc2.getMessage(), (byte) 2);
                            }
                        } else if (exc2 instanceof aic) {
                            w23Var = new w23("API is unsupported", (byte) 3);
                        } else {
                            w23Var = new w23("Conditional create failed, failure: " + exc2, (byte) 2);
                        }
                        this.b.execute(new dx2(this.c, w23Var, (byte) 12));
                        return chc.a;
                    }
                };
                CredentialProviderPlayServicesImpl.Companion.getClass();
                if (!g53.a((CancellationSignal) obj4)) {
                    yu4Var.invoke();
                    return;
                }
                return;
            default:
                CredentialProviderPlayServicesImpl.runFallbackClearCredFlow$lambda$27((CredentialProviderPlayServicesImpl) obj4, (CancellationSignal) obj3, (Executor) obj2, (j43) obj, exc);
                return;
        }
    }

    @Override
    public final void r(wd wdVar, int i) {
        byte b = this.a;
        String str = null;
        Object obj = this.e;
        Object obj2 = this.d;
        Object obj3 = this.c;
        Object obj4 = this.b;
        switch (b) {
            case 0:
                ((o) obj4).P((String) obj3, (String) obj2, (nu) obj);
                return;
            case 4:
                ((gw1) obj4).l9((TLRPC.User) obj3, (AtomicBoolean) obj2, (TLRPC.TL_attachMenuBot) obj);
                return;
            case 13:
                String str2 = (String) obj2;
                String str3 = LaunchActivity.C1;
                kq7 kq7Var = new kq7((e) obj, (LaunchActivity) obj4);
                kq7Var.C0((String) obj3, false);
                if (str2 != null) {
                    String[] split = str2.split(" ", 2);
                    String str4 = split[0];
                    if (split.length > 1) {
                        str = split[1];
                    }
                    w08 w08Var = kq7Var.i1;
                    if (w08Var != null) {
                        w08Var.getEditText().setText(str4);
                    } else {
                        kq7Var.z1 = str4;
                    }
                    w08 w08Var2 = kq7Var.j1;
                    if (w08Var2 != null) {
                        w08Var2.getEditText().setText(str);
                    } else {
                        kq7Var.A1 = str;
                    }
                }
                kq7Var.show();
                return;
            case 14:
                ((im6) obj4).w1((String) obj3, (String) obj2, (String) obj);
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
                l7c l7cVar = (l7c) obj4;
                HashSet hashSet = (HashSet) obj3;
                HashSet hashSet2 = new HashSet();
                l7cVar.B0 = hashSet2;
                hashSet2.addAll(hashSet);
                l7cVar.Z0(true, false);
                h41.b0(l7cVar).U(fg6.J0(hashSet.size(), "TopicsDeleted"), false, new tr4(l7cVar, (byte) 4), new oyb(l7cVar, (ArrayList) obj2, (Runnable) obj, (byte) 5)).j();
                l7cVar.D0();
                wdVar.dismiss();
                return;
            default:
                j1d j1dVar = (j1d) obj4;
                ni2 ni2Var = (ni2) obj3;
                c cVar = (c) obj2;
                Long l = (Long) obj;
                if (ni2Var.isEnabled()) {
                    boolean b2 = ni2Var.b();
                    ni2Var.setEnabled(false);
                    p11 j = wdVar.j(i, true, true);
                    j.d();
                    if (!b2) {
                        cVar.F(false, true, false, new f1d(j1dVar, j, cVar, (byte) 0));
                        return;
                    } else if (cVar.A() < l.longValue()) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, j1dVar.getResourceProvider(), j1dVar.getParentActivity());
                        String M0 = fg6.M0(2131742658, null);
                        wd wdVar2 = alertDialog$Builder.a;
                        wdVar2.S = M0;
                        wdVar2.U = fg6.V(null, null, 2131742466, c.r(l.longValue(), false), cVar.q(l.longValue(), true));
                        alertDialog$Builder.g(fg6.M0(2131742656, null), new dma((byte) 0));
                        alertDialog$Builder.j(fg6.M0(2131742504, null), new a1c(j1dVar, (byte) 18));
                        alertDialog$Builder.o();
                        return;
                    } else {
                        f1d f1dVar = new f1d(j1dVar, j, cVar, (byte) 1);
                        c.S("prepare disable backup");
                        cVar.F(true, false, false, new lg2(cVar, f1dVar, (byte) 18));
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
                f9a f9aVar = (f9a) obj4;
                TLRPC.User user = (TLRPC.User) obj3;
                TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP = (TLRPC.TL_inputCheckPasswordSRP) obj2;
                TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) obj;
                if (j != 0) {
                    f9aVar.O1 = qh7.s1(f9aVar.a).M0(Long.valueOf(j));
                    f9aVar.T0(user, tL_inputCheckPasswordSRP, twoStepVerificationActivity);
                    return;
                }
                return;
            default:
                vea veaVar = (vea) obj4;
                Uri uri = (Uri) obj3;
                ArrayList arrayList = (ArrayList) obj2;
                q56 q56Var = (q56) obj;
                if (j != 0) {
                    veaVar.P(-j, uri, arrayList, q56Var);
                    return;
                } else {
                    q56Var.run(0L);
                    return;
                }
        }
    }

    @Override
    public final boolean s(xl3 xl3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, l7c l7cVar) {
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
                l30 l30Var = (l30) obj4;
                ArrayList arrayList2 = (ArrayList) obj2;
                TLRPC.TL_document tL_document2 = (TLRPC.TL_document) obj3;
                k97 k97Var = (k97) obj;
                if (arrayList.size() <= 1) {
                    j = 0;
                    if (((fk7) arrayList.get(0)).a != uic.h(l30Var.a).e() && charSequence == null && arrayList2 != null) {
                        fk7 fk7Var = (fk7) arrayList.get(0);
                        long j3 = fk7Var.a;
                        Bundle k = gu2.k("scrollToTopOnResume", true);
                        if (ai3.B(j3)) {
                            k.putInt("enc_id", (int) (j3 & 4294967295L));
                        } else if (ai3.D(j3)) {
                            k.putLong("user_id", j3);
                        } else {
                            k.putLong("chat_id", -j3);
                        }
                        gw1 gw1Var = new gw1(k);
                        if (fk7Var.b != 0) {
                            vr4.a(gw1Var, fk7Var);
                        }
                        if (l30Var.v2.u0(gw1Var, true, false)) {
                            gw1Var.dc(arrayList2);
                            if (fk7Var.b != 0) {
                                xl3Var.removeSelfFromStack();
                            }
                        } else {
                            xl3Var.finishFragment();
                        }
                        return true;
                    }
                } else {
                    j = 0;
                }
                int i3 = 0;
                while (i3 < arrayList.size()) {
                    long j4 = ((fk7) arrayList.get(i3)).a;
                    if (charSequence != null) {
                        j2 = j4;
                        vea.B(l30Var.a).q0(tea.b(charSequence.toString(), j2, null, null, null, true, null, null, null, true, 0, 0, null, false));
                    } else {
                        j2 = j4;
                    }
                    int i4 = l30Var.a;
                    if (arrayList2 != null) {
                        vea.B(i4).p0(arrayList2, j2, false, false, true, 0, 0, null, -1, 0L, 0L, null);
                        tL_document = tL_document2;
                    } else {
                        tL_document = tL_document2;
                        vea.B(i4).q0(tea.e(tL_document, null, k97Var.k.attachPath, j2, null, null, null, null, null, z2, i, 0, 0, l30Var.l2, false));
                    }
                    i3++;
                    tL_document2 = tL_document;
                }
                xl3Var.finishFragment();
                e Q = LaunchActivity.Q();
                if (Q != null) {
                    h41 b0 = h41.b0(Q);
                    if (arrayList.size() == 1 && ((fk7) arrayList.get(0)).a == uic.h(l30Var.a).e()) {
                        H = fg6.M0(2131750452, null);
                    } else if (arrayList.size() == 1 && ((fk7) arrayList.get(0)).a > j) {
                        H = fg6.a0(null, null, 2131750451, ai3.s(((fk7) arrayList.get(0)).a));
                    } else if (arrayList.size() == 1 && ((fk7) arrayList.get(0)).a < j) {
                        H = fg6.a0(null, null, 2131750456, ai3.s(((fk7) arrayList.get(0)).a));
                    } else {
                        H = fg6.H(',', "FwdMessageToManyChats", arrayList.size());
                    }
                    b0.Q(2131624029, 36, H).j();
                }
                return true;
            case 2:
                TLRPC.User user = (TLRPC.User) obj3;
                String str = (String) obj2;
                y08 y08Var = (y08) obj;
                ay0 ay0Var = ((vx0) obj4).d;
                long j5 = ((fk7) arrayList.get(0)).a;
                Bundle k2 = gu2.k("scrollToTopOnResume", true);
                if (ai3.B(j5)) {
                    k2.putInt("enc_id", (int) (j5 & 4294967295L));
                } else if (ai3.D(j5)) {
                    k2.putLong("user_id", j5);
                } else {
                    k2.putLong("chat_id", -j5);
                }
                k2.putString("start_text", "@" + ijc.p(user) + " " + str);
                Activity activity = ay0Var.m0;
                if (activity instanceof LaunchActivity) {
                    e lastFragment = ((LaunchActivity) activity).N().getLastFragment();
                    if (qh7.s1(ay0Var.I).C(k2, lastFragment, null, null)) {
                        y08Var.dismiss();
                        ay0Var.e0 = true;
                        ul.r(ay0Var.v0);
                        ay0Var.E.f();
                        yt7.f(ay0Var.I).n(ay0Var, 117);
                        yt7.e().n(ay0Var, 270);
                        yt7.f(ay0Var.I).n(ay0Var, 239);
                        if (!ay0Var.R0) {
                            super/*android.app.Dialog*/.dismiss();
                            ay0Var.R0 = true;
                        }
                        cp5 cp5Var = new cp5(new gw1(k2));
                        cp5Var.b = true;
                        lastFragment.presentFragment(cp5Var);
                    }
                }
                return true;
            default:
                TLRPC.User user2 = (TLRPC.User) obj3;
                String str2 = (String) obj2;
                y08 y08Var2 = (y08) obj;
                b32 b32Var = ((a22) obj4).e;
                long j6 = ((fk7) arrayList.get(0)).a;
                Bundle k3 = gu2.k("scrollToTopOnResume", true);
                if (ai3.B(j6)) {
                    k3.putInt("enc_id", (int) (j6 & 4294967295L));
                } else if (ai3.D(j6)) {
                    k3.putLong("user_id", j6);
                } else {
                    k3.putLong("chat_id", -j6);
                }
                k3.putString("start_text", "@" + ijc.p(user2) + " " + str2);
                e eVar = b32Var.k1;
                if (qh7.s1(b32Var.N2).C(k3, eVar, null, null)) {
                    y08Var2.dismiss();
                    b32Var.W(true);
                    cp5 cp5Var2 = new cp5(new gw1(k3));
                    cp5Var2.b = true;
                    eVar.presentFragment(cp5Var2);
                }
                return true;
        }
    }

    @Override
    public final boolean u(xl3 xl3Var) {
        byte b = this.a;
        return false;
    }

    public gu(Object obj, Object obj2, Object obj3, String str, byte b) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.c = str;
        this.e = obj3;
    }

    public gu(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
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
