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
public final class bu implements nd, ll3, pj, OnFailureListener, if3, nw7, pw6, NativeLifecycleLock.NativeCallable, NativeLifecycleLock.NativePointerCallable, uj7, zjc, aj0 {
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
    public final void b(fj0 fj0Var, List list) {
        byte b = this.a;
        Object obj = this.e;
        Object obj2 = this.d;
        Object obj3 = this.c;
        Object obj4 = this.b;
        switch (b) {
            case 24:
                pl.e3(new m4a((o4b) obj4, list, (gg2) obj3, (TLRPC.TL_inputStorePaymentStarsGiveaway) obj2, fj0Var, (Activity) obj));
                return;
            default:
                pl.e3(new y3b((Object) list, (Object) ((yjc) obj4), (TLObject) ((TLRPC.TL_inputStorePaymentStarsTopup) obj3), (TLObject) ((TL_stars.TL_starsTopupOption) obj2), (KeyEvent.Callback) ((Activity) obj), (byte) 1));
                return;
        }
    }

    @Override
    public final Object call(long j) {
        return PeerConnectionFactory.m((PeerConnection.Observer) this.b, (PeerConnection.RTCConfiguration) this.c, (MediaConstraints) this.d, (SSLCertificateVerifier) this.e, j);
    }

    @Override
    public final void e(String str, ArrayList arrayList) {
        int intValue;
        ArrayList arrayList2;
        byte b = this.a;
        Object obj = this.e;
        Object obj2 = this.d;
        Object obj3 = this.c;
        Object obj4 = this.b;
        switch (b) {
            case 15:
                sw6 sw6Var = (sw6) obj4;
                qw6 qw6Var = (qw6) obj3;
                rw6 rw6Var = (rw6) obj2;
                fkc fkcVar = (fkc) obj;
                HashMap hashMap = sw6Var.S1;
                if (hashMap.containsKey(qw6Var)) {
                    StringBuilder sb = new StringBuilder();
                    int size = arrayList.size();
                    int i = 0;
                    while (i < size) {
                        Object obj5 = arrayList.get(i);
                        i++;
                        ow6 ow6Var = (ow6) obj5;
                        if (!TextUtils.isEmpty(ow6Var.a) && !ow6Var.a.startsWith("animated_")) {
                            sb.append(ow6Var.a);
                        }
                    }
                    TLRPC.TL_messages_searchStickers tL_messages_searchStickers = new TLRPC.TL_messages_searchStickers();
                    boolean z = qw6Var.a;
                    String str2 = qw6Var.b;
                    tL_messages_searchStickers.emojis = z;
                    if (!TextUtils.isEmpty(str2)) {
                        tL_messages_searchStickers.lang_code.add(str2);
                    }
                    tL_messages_searchStickers.emoticon = sb.toString();
                    tL_messages_searchStickers.q = qw6Var.c;
                    tL_messages_searchStickers.limit = 100;
                    if (rw6Var == null) {
                        intValue = 0;
                    } else {
                        intValue = rw6Var.b.intValue();
                    }
                    tL_messages_searchStickers.offset = intValue;
                    hashMap.put(qw6Var, Integer.valueOf(sw6Var.getConnectionsManager().sendRequestTyped(tL_messages_searchStickers, new qc((byte) 0), new mv0(sw6Var, qw6Var, rw6Var, fkcVar, (byte) 11))));
                    return;
                }
                return;
            case 19:
                ArrayList arrayList3 = (ArrayList) obj3;
                ArrayList arrayList4 = (ArrayList) obj2;
                Runnable runnable = (Runnable) obj;
                TLRPC.messages_AvailableEffects E0 = kh7.s1(((g8a) obj4).W).E0();
                HashSet hashSet = new HashSet();
                if (E0 != null) {
                    for (int i2 = 0; i2 < arrayList.size(); i2++) {
                        try {
                            if (!((ow6) arrayList.get(i2)).a.startsWith("animated_")) {
                                String c = ux3.c(((ow6) arrayList.get(i2)).a);
                                for (int i3 = 0; i3 < E0.effects.size(); i3++) {
                                    TLRPC.TL_availableEffect tL_availableEffect = E0.effects.get(i3);
                                    if (!hashSet.contains(Long.valueOf(tL_availableEffect.id)) && (tL_availableEffect.emoticon.contains(c) || c.contains(tL_availableEffect.emoticon))) {
                                        if (tL_availableEffect.effect_animation_id == 0) {
                                            arrayList2 = arrayList3;
                                        } else {
                                            arrayList2 = arrayList4;
                                        }
                                        arrayList2.add(nb9.e(tL_availableEffect));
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
                    String str3 = ((ow6) arrayList.get(i4)).a;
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
    public final Object g(Integer num, Object obj) {
        Context context = (Context) this.b;
        int[] iArr = (int[]) this.c;
        hvb hvbVar = (hvb) this.d;
        rqb rqbVar = (rqb) this.e;
        Float f = (Float) obj;
        LinearLayout i = io9.i(context, 1);
        LinearLayout linearLayout = new LinearLayout(context);
        i.addView(linearLayout, j0f.t(-2, -2, 1, 0, 0, 0, 0));
        ImageView imageView = new ImageView(context);
        imageView.setImageResource(iArr[num.intValue() - 1]);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        linearLayout.addView(imageView, j0f.o(24, 24));
        if (num.intValue() == 7) {
            for (int i2 = 0; i2 < 2; i2++) {
                ImageView imageView2 = new ImageView(context);
                imageView2.setImageResource(iArr[num.intValue() - 1]);
                imageView2.setScaleType(ImageView.ScaleType.CENTER);
                linearLayout.addView(imageView2, j0f.o(24, 24));
            }
        }
        TextView textView = new TextView(context);
        textView.setTypeface(pl.p1("fonts/num.otf"));
        jwb.X(textView, lvb.j5, hvbVar);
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
        i.addView(textView, j0f.k(0.0f, 3.0f, 0.0f, 0.0f, -1, -2));
        return new oqb(rqbVar, i, false);
    }

    @Override
    public final void i(pw7 pw7Var, int i) {
        nd5 nd5Var = (nd5) this.b;
        pw7 pw7Var2 = (pw7) this.c;
        xb5 xb5Var = (xb5) this.d;
        yb5 yb5Var = (yb5) this.e;
        try {
            nd5Var.c.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
        rj.g(nd5Var.I1, nd5Var.H1, 0L, 604800L, 2, pw7Var2, xb5Var, yb5Var);
    }

    @Override
    public final defpackage.yf9 k(int r17, defpackage.f9c r18, int[] r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bu.k(int, f9c, int[]):yf9");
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
                ((bw1) obj4).l9((TLRPC.User) obj3, (AtomicBoolean) obj2, (TLRPC.TL_attachMenuBot) obj);
                return;
            case 13:
                String str2 = (String) obj2;
                String str3 = LaunchActivity.C1;
                eq7 eq7Var = new eq7((e) obj, (LaunchActivity) obj4);
                eq7Var.C0((String) obj3, false);
                if (str2 != null) {
                    String[] split = str2.split(" ", 2);
                    String str4 = split[0];
                    if (split.length > 1) {
                        str = split[1];
                    }
                    p08 p08Var = eq7Var.i1;
                    if (p08Var != null) {
                        p08Var.getEditText().setText(str4);
                    } else {
                        eq7Var.z1 = str4;
                    }
                    p08 p08Var2 = eq7Var.j1;
                    if (p08Var2 != null) {
                        p08Var2.getEditText().setText(str);
                    } else {
                        eq7Var.A1 = str;
                    }
                }
                eq7Var.show();
                return;
            case 14:
                ((dm6) obj4).w1((String) obj3, (String) obj2, (String) obj);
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
                f7c f7cVar = (f7c) obj4;
                HashSet hashSet = (HashSet) obj3;
                HashSet hashSet2 = new HashSet();
                f7cVar.B0 = hashSet2;
                hashSet2.addAll(hashSet);
                f7cVar.Z0(true, false);
                c41.b0(f7cVar).U(ag6.J0(hashSet.size(), "TopicsDeleted"), false, new rr4(f7cVar, (byte) 4), new hyb(f7cVar, (ArrayList) obj2, (Runnable) obj, (byte) 5)).j();
                f7cVar.D0();
                qdVar.dismiss();
                return;
            default:
                c1d c1dVar = (c1d) obj4;
                ii2 ii2Var = (ii2) obj3;
                c cVar = (c) obj2;
                Long l = (Long) obj;
                if (ii2Var.isEnabled()) {
                    boolean b2 = ii2Var.b();
                    ii2Var.setEnabled(false);
                    k11 g = qdVar.g(i, true, true);
                    g.d();
                    if (!b2) {
                        cVar.F(false, true, false, new y0d(c1dVar, g, cVar, (byte) 0));
                        return;
                    } else if (cVar.A() < l.longValue()) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, c1dVar.getResourceProvider(), c1dVar.getParentActivity());
                        String M0 = ag6.M0(2131742657, null);
                        qd qdVar2 = alertDialog$Builder.a;
                        qdVar2.S = M0;
                        qdVar2.U = ag6.V(null, null, 2131742465, c.r(l.longValue(), false), cVar.q(l.longValue(), true));
                        alertDialog$Builder.g(ag6.M0(2131742655, null), new rla((byte) 1));
                        alertDialog$Builder.j(ag6.M0(2131742503, null), new t0c(c1dVar, (byte) 18));
                        alertDialog$Builder.o();
                        return;
                    } else {
                        y0d y0dVar = new y0d(c1dVar, g, cVar, (byte) 1);
                        c.S("prepare disable backup");
                        cVar.F(true, false, false, new gg2(cVar, y0dVar, (byte) 18));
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
                final f43 f43Var = (f43) obj;
                exc.getClass();
                tu4 tu4Var = new tu4(o33Var, exc, executor, f43Var) {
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
                        Object r23Var;
                        Exception exc2 = this.a;
                        if (exc2 instanceof oo) {
                            int statusCode = ((oo) exc2).getStatusCode();
                            if (statusCode == 16) {
                                r23Var = new q23(exc2.getMessage());
                            } else if (statusCode == 17) {
                                r23Var = new r23("API is not supported: " + exc2.getMessage(), (byte) 3);
                            } else if (statusCode == 8) {
                                r23Var = new v23(exc2.getMessage());
                            } else if (p43.b.contains(Integer.valueOf(statusCode))) {
                                r23Var = new u23(exc2.getMessage());
                            } else {
                                r23Var = new r23("Conditional create failed, failure: " + exc2.getMessage(), (byte) 2);
                            }
                        } else if (exc2 instanceof thc) {
                            r23Var = new r23("API is unsupported", (byte) 3);
                        } else {
                            r23Var = new r23("Conditional create failed, failure: " + exc2, (byte) 2);
                        }
                        this.b.execute(new yw2(this.c, r23Var, (byte) 12));
                        return vgc.a;
                    }
                };
                CredentialProviderPlayServicesImpl.Companion.getClass();
                if (!c53.a((CancellationSignal) obj4)) {
                    tu4Var.invoke();
                    return;
                }
                return;
            default:
                CredentialProviderPlayServicesImpl.$r8$lambda$ZiuN7M7j6nhSxISGIiu1ycEfVYw((CredentialProviderPlayServicesImpl) obj4, (CancellationSignal) obj3, (Executor) obj2, (f43) obj, exc);
                return;
        }
    }

    @Override
    public final boolean r(rl3 rl3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, f7c f7cVar) {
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
                e97 e97Var = (e97) obj;
                if (arrayList.size() <= 1) {
                    j = 0;
                    if (((zj7) arrayList.get(0)).a != nic.h(g30Var.a).e() && charSequence == null && arrayList2 != null) {
                        zj7 zj7Var = (zj7) arrayList.get(0);
                        long j3 = zj7Var.a;
                        Bundle l = zt2.l("scrollToTopOnResume", true);
                        if (uh3.B(j3)) {
                            l.putInt("enc_id", (int) (j3 & 4294967295L));
                        } else if (uh3.D(j3)) {
                            l.putLong("user_id", j3);
                        } else {
                            l.putLong("chat_id", -j3);
                        }
                        bw1 bw1Var = new bw1(l);
                        if (zj7Var.b != 0) {
                            tr4.a(bw1Var, zj7Var);
                        }
                        if (g30Var.v2.u0(bw1Var, true, false)) {
                            bw1Var.cc(arrayList2);
                            if (zj7Var.b != 0) {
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
                    long j4 = ((zj7) arrayList.get(i3)).a;
                    if (charSequence != null) {
                        j2 = j4;
                        kea.B(g30Var.a).q0(iea.b(charSequence.toString(), j2, null, null, null, true, null, null, null, true, 0, 0, null, false));
                    } else {
                        j2 = j4;
                    }
                    int i4 = g30Var.a;
                    if (arrayList2 != null) {
                        kea.B(i4).p0(arrayList2, j2, false, false, true, 0, 0, null, -1, 0L, 0L, null);
                        tL_document = tL_document2;
                    } else {
                        tL_document = tL_document2;
                        kea.B(i4).q0(iea.e(tL_document, null, e97Var.k.attachPath, j2, null, null, null, null, null, z2, i, 0, 0, g30Var.l2, false));
                    }
                    i3++;
                    tL_document2 = tL_document;
                }
                rl3Var.finishFragment();
                e Q = LaunchActivity.Q();
                if (Q != null) {
                    c41 b0 = c41.b0(Q);
                    if (arrayList.size() == 1 && ((zj7) arrayList.get(0)).a == nic.h(g30Var.a).e()) {
                        H = ag6.M0(2131750451, null);
                    } else if (arrayList.size() == 1 && ((zj7) arrayList.get(0)).a > j) {
                        H = ag6.a0(null, null, 2131750450, uh3.s(((zj7) arrayList.get(0)).a));
                    } else if (arrayList.size() == 1 && ((zj7) arrayList.get(0)).a < j) {
                        H = ag6.a0(null, null, 2131750455, uh3.s(((zj7) arrayList.get(0)).a));
                    } else {
                        H = ag6.H(',', "FwdMessageToManyChats", arrayList.size());
                    }
                    b0.Q(2131624029, 36, H).j();
                }
                return true;
            case 2:
                TLRPC.User user = (TLRPC.User) obj3;
                String str = (String) obj2;
                r08 r08Var = (r08) obj;
                vx0 vx0Var = ((qx0) obj4).d;
                long j5 = ((zj7) arrayList.get(0)).a;
                Bundle l2 = zt2.l("scrollToTopOnResume", true);
                if (uh3.B(j5)) {
                    l2.putInt("enc_id", (int) (j5 & 4294967295L));
                } else if (uh3.D(j5)) {
                    l2.putLong("user_id", j5);
                } else {
                    l2.putLong("chat_id", -j5);
                }
                l2.putString("start_text", "@" + bjc.p(user) + " " + str);
                Activity activity = vx0Var.m0;
                if (activity instanceof LaunchActivity) {
                    e lastFragment = ((LaunchActivity) activity).N().getLastFragment();
                    if (kh7.s1(vx0Var.I).C(l2, lastFragment, null, null)) {
                        r08Var.dismiss();
                        vx0Var.e0 = true;
                        pl.r(vx0Var.v0);
                        vx0Var.E.f();
                        rt7.f(vx0Var.I).n(vx0Var, 117);
                        rt7.e().n(vx0Var, 270);
                        rt7.f(vx0Var.I).n(vx0Var, 239);
                        if (!vx0Var.R0) {
                            vx0.f(vx0Var);
                            vx0Var.R0 = true;
                        }
                        wo5 wo5Var = new wo5(new bw1(l2));
                        wo5Var.b = true;
                        lastFragment.presentFragment(wo5Var);
                    }
                }
                return true;
            default:
                TLRPC.User user2 = (TLRPC.User) obj3;
                String str2 = (String) obj2;
                r08 r08Var2 = (r08) obj;
                w22 w22Var = ((v12) obj4).e;
                long j6 = ((zj7) arrayList.get(0)).a;
                Bundle l3 = zt2.l("scrollToTopOnResume", true);
                if (uh3.B(j6)) {
                    l3.putInt("enc_id", (int) (j6 & 4294967295L));
                } else if (uh3.D(j6)) {
                    l3.putLong("user_id", j6);
                } else {
                    l3.putLong("chat_id", -j6);
                }
                l3.putString("start_text", "@" + bjc.p(user2) + " " + str2);
                e eVar = w22Var.k1;
                if (kh7.s1(w22Var.N2).C(l3, eVar, null, null)) {
                    r08Var2.dismiss();
                    w22Var.W(true);
                    wo5 wo5Var2 = new wo5(new bw1(l3));
                    wo5Var2.b = true;
                    eVar.presentFragment(wo5Var2);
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
                u8a u8aVar = (u8a) obj4;
                TLRPC.User user = (TLRPC.User) obj3;
                TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP = (TLRPC.TL_inputCheckPasswordSRP) obj2;
                TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) obj;
                if (j != 0) {
                    u8aVar.O1 = kh7.s1(u8aVar.a).M0(Long.valueOf(j));
                    u8aVar.T0(user, tL_inputCheckPasswordSRP, twoStepVerificationActivity);
                    return;
                }
                return;
            default:
                kea keaVar = (kea) obj4;
                Uri uri = (Uri) obj3;
                ArrayList arrayList = (ArrayList) obj2;
                l56 l56Var = (l56) obj;
                if (j != 0) {
                    keaVar.P(-j, uri, arrayList, l56Var);
                    return;
                } else {
                    l56Var.run(0L);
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
