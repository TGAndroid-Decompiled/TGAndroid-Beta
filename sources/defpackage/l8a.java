package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.ListIterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicLong;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.QuickAckDelegate;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_phone_getGroupCallStreamRtmpUrl;
import org.telegram.tlgen.TLMethod_stickers_deleteStickerSet;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ThemeActivity;
import org.telegram.ui.TwoStepVerificationActivity;
import org.telegram.ui.f0;
import org.telegram.ui.g0;
import org.webrtc.NativeLifecycleLock;
import org.webrtc.RtpReceiver;
public final class l8a implements i21, NativeLifecycleLock.NativePointerRunnable, b9a, we, f57, QuickAckDelegate, hs7, jn9, ly2, ck7, kn9, wx8, rb9, fl6, ln9, vzb {
    public final byte a;
    public final Object b;
    public final Object c;

    public l8a(r29 r29Var, ye4 ye4Var, ve4 ve4Var) {
        this.a = (byte) 21;
        this.b = r29Var;
        this.c = ve4Var;
    }

    @Override
    public final boolean G(View view) {
        byte b = this.a;
        return false;
    }

    @Override
    public final void a(TLRPC.MessageMedia messageMedia) {
        adc adcVar = (adc) this.b;
        wx1 wx1Var = (wx1) this.c;
        if (messageMedia instanceof TLRPC.TL_messageMediaToDo) {
            TLRPC.MessageMedia messageMedia2 = adcVar.K.k.media;
            if (messageMedia2 instanceof TLRPC.TL_messageMediaToDo) {
                ((TLRPC.TL_messageMediaToDo) messageMedia).completions = ((TLRPC.TL_messageMediaToDo) messageMedia2).completions;
            }
        }
        adcVar.K.k.media = messageMedia;
        wx1Var.getSendMessagesHelper().s(adcVar.K, null, null, null, null, null, null, null, false, false, null);
    }

    @Override
    public final void accept(Object obj) {
        long max;
        pxb pxbVar = (pxb) this.b;
        AtomicLong atomicLong = (AtomicLong) this.c;
        p93 p93Var = (p93) obj;
        oxb oxbVar = new oxb(p93Var.b, fo2.u(p93Var.a, p93Var.c));
        pxbVar.c.add(oxbVar);
        long j = p93Var.d;
        if (j != -9223372036854775807L) {
            if (atomicLong.get() == -9223372036854775807L) {
                max = j;
            } else {
                max = Math.max(atomicLong.get(), j);
            }
            atomicLong.set(max);
        }
        long j2 = pxbVar.l;
        if (j2 != -9223372036854775807L && j < j2) {
            return;
        }
        pxbVar.g(oxbVar);
    }

    @Override
    public final Object apply(Object obj) {
        v29[] values;
        d9a d9aVar = (d9a) this.b;
        nd0 nd0Var = (nd0) this.c;
        SQLiteDatabase sQLiteDatabase = (SQLiteDatabase) obj;
        mc0 mc0Var = d9aVar.d;
        ArrayList e = d9aVar.e(sQLiteDatabase, nd0Var, mc0Var.b);
        for (v29 v29Var : v29.values()) {
            if (v29Var != nd0Var.c) {
                int size = mc0Var.b - e.size();
                if (size <= 0) {
                    break;
                }
                e.addAll(d9aVar.e(sQLiteDatabase, nd0Var.b(v29Var), size));
            }
        }
        HashMap hashMap = new HashMap();
        StringBuilder sb = new StringBuilder("event_id IN (");
        for (int i = 0; i < e.size(); i++) {
            sb.append(((ad0) e.get(i)).a);
            if (i < e.size() - 1) {
                sb.append(',');
            }
        }
        sb.append(')');
        Cursor query = sQLiteDatabase.query("event_metadata", new String[]{"event_id", "name", "value"}, sb.toString(), null, null, null, null);
        while (query.moveToNext()) {
            try {
                long j = query.getLong(0);
                Set set = (Set) hashMap.get(Long.valueOf(j));
                if (set == null) {
                    set = new HashSet();
                    hashMap.put(Long.valueOf(j), set);
                }
                set.add(new c9a(query.getString(1), query.getString(2)));
            } catch (Throwable th) {
                query.close();
                throw th;
            }
        }
        query.close();
        ListIterator listIterator = e.listIterator();
        while (listIterator.hasNext()) {
            ad0 ad0Var = (ad0) listIterator.next();
            long j2 = ad0Var.a;
            if (hashMap.containsKey(Long.valueOf(j2))) {
                kc0 c = ad0Var.c.c();
                for (c9a c9aVar : (Set) hashMap.get(Long.valueOf(j2))) {
                    c.a(c9aVar.a, c9aVar.b);
                }
                listIterator.set(new ad0(j2, ad0Var.b, c.b()));
            }
        }
        return e;
    }

    @Override
    public final void c(String str, ArrayList arrayList) {
        LinkedHashSet linkedHashSet = (LinkedHashSet) this.b;
        Runnable runnable = (Runnable) this.c;
        for (int i = 0; i < arrayList.size(); i++) {
            try {
                if (!((e57) arrayList.get(i)).a.startsWith("animated_")) {
                    String c = s24.c(((e57) arrayList.get(i)).a);
                    if (s24.g(c) != null) {
                        linkedHashSet.add(c);
                    }
                }
            } catch (Exception unused) {
            }
        }
        runnable.run();
    }

    @Override
    public final void cancel() {
        ((s8a) this.b).b.removeCallbacks((k8a) this.c);
    }

    @Override
    public final boolean d(int i, View view) {
        String str;
        ykc ykcVar;
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 15:
                f0 f0Var = (f0) obj2;
                g0 g0Var = (g0) obj;
                ThemeActivity themeActivity = f0Var.e;
                if (i < 0 || i >= g0Var.e.size()) {
                    return false;
                }
                b7c b7cVar = (b7c) g0Var.e.get(i);
                if (b7cVar.a < 100 || b7cVar.z) {
                    return false;
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(themeActivity.getParentActivity());
                String M0 = uo6.M0(2131747362, "OpenInEditor");
                String M02 = uo6.M0(2131744982, "ShareTheme");
                TLRPC.TL_theme tL_theme = b7cVar.r;
                if (tL_theme != null && tL_theme.creator) {
                    str = uo6.M0(2131743594, "ThemeSetUrl");
                } else {
                    str = null;
                }
                CharSequence[] charSequenceArr = {M0, M02, str, uo6.M0(2131751409, "DeleteTheme")};
                d06 d06Var = new d06(f0Var, b7cVar, g0Var, (byte) 1);
                ef efVar = alertDialog$Builder.a;
                efVar.T = charSequenceArr;
                efVar.U = new int[]{2131232131, 2131232378, 2131232218, 2131232123};
                efVar.Q = d06Var;
                themeActivity.showDialog(efVar);
                efVar.m(efVar.O0.size() - 1, d7c.v0(null, d7c.k7, false), d7c.v0(null, d7c.j7, false));
                return true;
            default:
                yu1 yu1Var = (yu1) obj;
                TLRPC.TL_forumTopic tL_forumTopic = ((vjc) ((zjc) obj2).s.c.get(i)).a;
                if (tL_forumTopic == null || (ykcVar = yu1Var.a.k2) == null || !ykcVar.l(tL_forumTopic, view, true)) {
                    return false;
                }
                return true;
        }
    }

    @Override
    public final void f(float f, float f2, int i, View view) {
        long e;
        int i2;
        int i3;
        int i4;
        int i5;
        TLRPC.ChatParticipants chatParticipants;
        ArrayList<TLRPC.ChatParticipant> arrayList;
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 10:
                ssb ssbVar = (ssb) obj2;
                Context context = (Context) obj;
                ArrayList arrayList2 = ssbVar.P;
                jv6 jv6Var = ssbVar.b;
                msb msbVar = ssbVar.y;
                HashMap hashMap = ssbVar.d;
                ArrayList arrayList3 = ssbVar.c;
                ysb ysbVar = ssbVar.d0;
                yz0 yz0Var = ysbVar.c;
                if (i >= 0 && i < arrayList2.size()) {
                    isb isbVar = (isb) arrayList2.get(i);
                    int i6 = isbVar.a;
                    int i7 = 0;
                    if (i6 == 3) {
                        if (isbVar.n && ysbVar.y1) {
                            new esb(context, ysbVar.a, ysbVar.D1, ysbVar.l1, new ksb(ssbVar, (byte) 0), ysbVar.K0).show();
                            return;
                        }
                        byte b2 = isbVar.i;
                        if (b2 == 1) {
                            if (ysbVar.G1 == 1 || ysbVar.D0().isEmpty()) {
                                ysbVar.F1 = 1;
                                ysbVar.k1.E(1);
                            }
                            ysbVar.G1 = 1;
                            ssbVar.g(true);
                            return;
                        } else if (b2 == 3) {
                            if (ysbVar.G1 == 3 || (ysbVar.q1.isEmpty() && ysbVar.r1.isEmpty())) {
                                ysbVar.F1 = 3;
                                ysbVar.k1.E(1);
                            }
                            ysbVar.G1 = 3;
                            ssbVar.g(true);
                            return;
                        } else if (b2 == 2) {
                            if (ysbVar.G1 == 2) {
                                ysbVar.F1 = 2;
                                ysbVar.k1.E(1);
                            }
                            ysbVar.G1 = 2;
                            ssbVar.g(true);
                            return;
                        } else if (b2 == 4) {
                            if (ysbVar.G1 == 4) {
                                ysbVar.F1 = 4;
                                ysbVar.k1.E(1);
                            }
                            ysbVar.G1 = 4;
                            ssbVar.g(true);
                            return;
                        } else {
                            if (b2 > 0) {
                                arrayList3.clear();
                                hashMap.clear();
                                ysbVar.G1 = isbVar.i;
                                msbVar.d.a();
                            } else {
                                TLRPC.Chat chat = isbVar.h;
                                if (chat != null) {
                                    long j = chat.id;
                                    int i8 = ysb.W1;
                                    if (ysbVar.F0(chat) > 200) {
                                        try {
                                            ssbVar.performHapticFeedback(3, 1);
                                        } catch (Throwable unused) {
                                        }
                                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, ysbVar.K0, ssbVar.getContext());
                                        String M0 = uo6.M0(2131749036, null);
                                        ef efVar = alertDialog$Builder.a;
                                        efVar.V = M0;
                                        efVar.X = uo6.M0(2131749035, null);
                                        y50.v(null, 2131747396, alertDialog$Builder, null);
                                    } else if (hashMap.containsKey(Long.valueOf(j))) {
                                        ArrayList arrayList4 = (ArrayList) hashMap.get(Long.valueOf(j));
                                        if (arrayList4 != null) {
                                            int size = arrayList4.size();
                                            while (i7 < size) {
                                                Object obj3 = arrayList4.get(i7);
                                                i7++;
                                                jv6Var.k(((Long) obj3).longValue(), Boolean.FALSE);
                                            }
                                        }
                                        hashMap.remove(Long.valueOf(j));
                                        ssbVar.j(true);
                                    } else {
                                        TLRPC.Chat O0 = cq7.w1(ysbVar.a).O0(Long.valueOf(j));
                                        TLRPC.ChatFull P0 = cq7.w1(ysbVar.a).P0(j);
                                        if (P0 != null && (chatParticipants = P0.participants) != null && (arrayList = chatParticipants.participants) != null && !arrayList.isEmpty() && P0.participants.participants.size() >= P0.participants_count - 1) {
                                            ssbVar.e(j, P0.participants);
                                        } else {
                                            ef efVar2 = ssbVar.K;
                                            if (efVar2 != null) {
                                                efVar2.dismiss();
                                                ssbVar.K = null;
                                            }
                                            ssbVar.L = j;
                                            ef efVar3 = new ef(3, ysbVar.K0, ssbVar.getContext());
                                            ssbVar.K = efVar3;
                                            efVar3.r(50L);
                                            qs7 a0 = qs7.a0(ysbVar.a);
                                            a0.a.b(new th9(ssbVar, O0, a0, j));
                                        }
                                        if (!TextUtils.isEmpty(ssbVar.M)) {
                                            msbVar.setText("");
                                            ssbVar.M = null;
                                            ssbVar.h(false);
                                        }
                                    }
                                } else {
                                    TLRPC.User user = isbVar.g;
                                    if (user != null) {
                                        if (ssbVar.a == 0) {
                                            ysbVar.G1 = 0;
                                        }
                                        long j2 = user.id;
                                        HashSet hashSet = new HashSet(arrayList3);
                                        if (arrayList3.contains(Long.valueOf(j2))) {
                                            Iterator it = hashMap.entrySet().iterator();
                                            while (it.hasNext()) {
                                                Map.Entry entry = (Map.Entry) it.next();
                                                if (((ArrayList) entry.getValue()).contains(Long.valueOf(j2))) {
                                                    it.remove();
                                                    hashSet.addAll((Collection) entry.getValue());
                                                }
                                            }
                                            hashSet.remove(Long.valueOf(j2));
                                            jv6Var.k(j2, Boolean.FALSE);
                                        } else {
                                            Iterator it2 = hashMap.entrySet().iterator();
                                            while (it2.hasNext()) {
                                                Map.Entry entry2 = (Map.Entry) it2.next();
                                                if (((ArrayList) entry2.getValue()).contains(Long.valueOf(j2))) {
                                                    it2.remove();
                                                    hashSet.addAll((Collection) entry2.getValue());
                                                }
                                            }
                                            hashSet.add(Long.valueOf(j2));
                                            if (!TextUtils.isEmpty(ssbVar.M)) {
                                                msbVar.setText("");
                                                ssbVar.M = null;
                                                ssbVar.h(false);
                                            }
                                            jv6Var.k(j2, Boolean.TRUE);
                                        }
                                        arrayList3.clear();
                                        arrayList3.addAll(hashSet);
                                        ssbVar.j(true);
                                    }
                                }
                            }
                            ssbVar.g(true);
                            ssbVar.f(true);
                            msbVar.P = true;
                            return;
                        }
                    } else if (i6 == 7) {
                        if (view instanceof w3c) {
                            w3c w3cVar = (w3c) view;
                            w3cVar.setChecked(!w3cVar.d());
                            isbVar.k = w3cVar.d();
                            byte b3 = isbVar.c;
                            if (b3 == 0) {
                                boolean d = w3cVar.d();
                                ysbVar.v1 = d;
                                if (ysbVar.G1 == 4) {
                                    i7 = 1;
                                }
                                z6c z6cVar = ysbVar.K0;
                                if (d) {
                                    b61 b61Var = new b61(yz0Var, z6cVar);
                                    if (i7 != 0) {
                                        i5 = 2131744119;
                                    } else {
                                        i5 = 2131744120;
                                    }
                                    u51 G = b61Var.G(2131624072, 4, uo6.M0(i5, null));
                                    G.j = 5000;
                                    G.k(true);
                                    return;
                                }
                                b61 b61Var2 = new b61(yz0Var, z6cVar);
                                if (i7 != 0) {
                                    i4 = 2131744133;
                                } else {
                                    i4 = 2131744134;
                                }
                                u51 G2 = b61Var2.G(2131624133, 4, uo6.M0(i4, null));
                                G2.j = 5000;
                                G2.k(true);
                                return;
                            } else if (b3 == 1) {
                                boolean d2 = w3cVar.d();
                                ysbVar.w1 = d2;
                                boolean z = ysbVar.l1 instanceof TLRPC.TL_inputPeerChannel;
                                z6c z6cVar2 = ysbVar.K0;
                                if (d2) {
                                    b61 b61Var3 = new b61(yz0Var, z6cVar2);
                                    if (z) {
                                        i3 = 2131744157;
                                    } else {
                                        i3 = 2131744121;
                                    }
                                    u51 G3 = b61Var3.G(2131624121, 4, uo6.M0(i3, null));
                                    G3.j = 5000;
                                    G3.k(true);
                                } else {
                                    b61 b61Var4 = new b61(yz0Var, z6cVar2);
                                    if (z) {
                                        i2 = 2131744158;
                                    } else {
                                        i2 = 2131744135;
                                    }
                                    u51 G4 = b61Var4.G(2131624021, 4, uo6.M0(i2, null));
                                    G4.j = 5000;
                                    G4.k(true);
                                }
                                ssbVar.h(true);
                                return;
                            } else if (b3 == 2) {
                                ysbVar.u1 = w3cVar.d();
                                ssbVar.h(true);
                                return;
                            } else {
                                return;
                            }
                        }
                        return;
                    } else if (i6 == 9) {
                        byte b4 = isbVar.q;
                        if (b4 == 0) {
                            dtb dtbVar = ysbVar.V1;
                            if (dtbVar != null) {
                                dtbVar.run();
                                return;
                            }
                            return;
                        } else if (b4 == 1) {
                            TLRPC.InputPeer inputPeer = ysbVar.l1;
                            if (inputPeer != null) {
                                e = im3.m(inputPeer);
                            } else {
                                e = yuc.h(ysbVar.a).e();
                            }
                            int i9 = ysb.W1;
                            d76 I = d76.I(ssbVar, ysbVar.K0, view);
                            I.b(2131232061, uo6.M0(2131744238, null), new t5a(ssbVar, e, (byte) 9), false);
                            I.k();
                            d76.e(I, cq7.w1(ysbVar.a).S1().A(e, true), ysbVar.t1, false, null, new ut9(ssbVar, I, (byte) 22));
                            I.c0();
                            return;
                        } else if (b4 == 5) {
                            Context context2 = ssbVar.getContext();
                            int i10 = ysb.W1;
                            ef efVar4 = new ef(3, ysbVar.K0, context2);
                            efVar4.r(500L);
                            TLMethod_phone_getGroupCallStreamRtmpUrl tLMethod_phone_getGroupCallStreamRtmpUrl = new TLMethod_phone_getGroupCallStreamRtmpUrl();
                            tLMethod_phone_getGroupCallStreamRtmpUrl.live_story = true;
                            TLRPC.InputPeer inputPeer2 = ysbVar.l1;
                            if (inputPeer2 == null) {
                                inputPeer2 = new TLRPC.TL_inputPeerSelf();
                            }
                            tLMethod_phone_getGroupCallStreamRtmpUrl.peer = inputPeer2;
                            ConnectionsManager.getInstance(ysbVar.a).sendRequest(tLMethod_phone_getGroupCallStreamRtmpUrl, new q39(ssbVar, efVar4, tLMethod_phone_getGroupCallStreamRtmpUrl, (byte) 25));
                            return;
                        } else if (b4 == 6) {
                            ysbVar.z1 = false;
                            ssbVar.h(true);
                            return;
                        } else {
                            return;
                        }
                    } else {
                        return;
                    }
                }
                return;
            case 13:
                ((ThemeActivity) obj2).H0((Context) obj, view, i, f);
                return;
            default:
                axc axcVar = (axc) obj;
                yrc G5 = ((ptc) obj2).j3.G(i);
                if (G5 != null) {
                    axcVar.m(G5, view, Integer.valueOf(i), Float.valueOf(f), Float.valueOf(f2));
                    return;
                }
                return;
        }
    }

    @Override
    public final void h(h58 h58Var) {
        mjc mjcVar = ((jjc) this.b).a;
        mjcVar.e.add(Integer.valueOf(((TLRPC.TL_forumTopic) this.c).id));
        mjcVar.h0();
    }

    @Override
    public final void invoke(Object obj) {
        m4a m4aVar = (m4a) obj;
        ((qmc) ((r29) this.b).b).p.getClass();
        m4aVar.getClass();
        rk4.g((ve4) this.c, true);
        m4aVar.b.countDown();
    }

    @Override
    public final Object n() {
        byte b = this.a;
        Object obj = this.c;
        vc0 vc0Var = (vc0) this.b;
        switch (b) {
            case 25:
                Iterable iterable = (Iterable) obj;
                d9a d9aVar = (d9a) vc0Var.c;
                d9aVar.getClass();
                if (iterable.iterator().hasNext()) {
                    d9aVar.a().compileStatement("DELETE FROM events WHERE _id in ".concat(d9a.j(iterable))).execute();
                }
                return null;
            default:
                for (Map.Entry entry : ((HashMap) obj).entrySet()) {
                    ((d9a) vc0Var.i).f(((Integer) entry.getValue()).intValue(), jr6.INVALID_PAYLOD, (String) entry.getKey());
                }
                return null;
        }
    }

    @Override
    public final void p(boolean z) {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 8:
                a1b a1bVar = (a1b) obj2;
                e eVar = a1bVar.k1;
                eVar.finishFragment();
                eVar.getNotificationCenter().n((r28) eVar, 4);
                eVar.getNotificationCenter().k(4, new Object[0]);
                eVar.getNotificationCenter().k(182, Long.valueOf(a1bVar.c1), (TLRPC.User) obj, null, Boolean.valueOf(z));
                eVar.getMessagesController().h5(false);
                return;
            default:
                TLRPC.Chat chat = (TLRPC.Chat) obj;
                gjc gjcVar = ((sic) obj2).b;
                gjcVar.getNotificationCenter().n(gjcVar, 4);
                gjcVar.getNotificationCenter().k(4, new Object[0]);
                gjcVar.finishFragment();
                gjcVar.getNotificationCenter().k(182, Long.valueOf(-chat.id), null, chat, Boolean.valueOf(z));
                return;
        }
    }

    @Override
    public final void run() {
        TLRPC.Message message = (TLRPC.Message) this.c;
        cn.g3(new ena((epa) this.b, message, message.id, (byte) 1));
    }

    @Override
    public final void x(View view, float f, float f2) {
        byte b = this.a;
    }

    @Override
    public final void y(ef efVar, int i) {
        boolean z;
        boolean z2;
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 3:
                lp3 lp3Var = (lp3) obj2;
                lp3Var.getClass();
                efVar.dismiss();
                lp3Var.P0.getDownloadController().j((ArrayList) obj);
                lp3Var.R(false);
                return;
            case 6:
                mja mjaVar = (mja) obj2;
                TLRPC.User user = (TLRPC.User) obj;
                e T = LaunchActivity.T();
                if (T != null) {
                    mjaVar.dismiss();
                    TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                    jk8 jk8Var = new jk8(mjaVar, user, twoStepVerificationActivity, (byte) 11);
                    twoStepVerificationActivity.c0 = (byte) 0;
                    twoStepVerificationActivity.e0 = jk8Var;
                    T.presentFragment(twoStepVerificationActivity);
                    return;
                }
                return;
            case 9:
                ((Runnable) obj2).run();
                TLMethod_stickers_deleteStickerSet tLMethod_stickers_deleteStickerSet = new TLMethod_stickers_deleteStickerSet();
                tLMethod_stickers_deleteStickerSet.stickerset = i57.c0((TLRPC.StickerSet) obj);
                ConnectionsManager.getInstance(yuc.w0).sendRequest(tLMethod_stickers_deleteStickerSet, new jj2((byte) 9));
                return;
            case 12:
                ((ThemeActivity) obj2).G0((epb) obj);
                return;
            case 16:
                f0 f0Var = (f0) obj2;
                c7c c7cVar = (c7c) obj;
                f0Var.getClass();
                cq7 w1 = cq7.w1(c7cVar.I);
                if (c7cVar == d7c.J) {
                    z = true;
                } else {
                    z = false;
                }
                w1.O4(c7cVar, null, z, true);
                HashMap hashMap = d7c.H;
                if (c7cVar.b == null) {
                    z2 = false;
                } else {
                    if (d7c.I == c7cVar) {
                        d7c.q(d7c.L, true, false);
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (c7cVar == d7c.J) {
                        d7c.J = (c7c) hashMap.get("Dark Blue");
                    }
                    c7cVar.s();
                    d7c.G.remove(c7cVar);
                    hashMap.remove(c7cVar.a);
                    y6c y6cVar = c7cVar.m0;
                    if (y6cVar != null) {
                        y6cVar.a();
                    }
                    d7c.F.remove(c7cVar);
                    new File(c7cVar.b).delete();
                    d7c.x1(true, false);
                }
                if (z2) {
                    ((ActionBarLayout) ThemeActivity.C0(f0Var.e)).W(true, true);
                }
                v28.e().k(275, new Object[0]);
                return;
            case 22:
                ((lrc) obj2).A0((byte[]) obj);
                return;
            case 27:
                Runnable runnable = (Runnable) obj;
                wbc wbcVar = ((dwc) obj2).n;
                if (wbcVar != null) {
                    wbcVar.run();
                }
                runnable.run();
                return;
            case 28:
                h6d h6dVar = (h6d) obj2;
                ((boolean[]) obj)[0] = true;
                h6dVar.s0 = 17;
                Intent intent = new Intent(h6dVar.b, VoIPService.class);
                intent.putExtra("user_id", h6dVar.d.id);
                intent.putExtra("is_outgoing", true);
                intent.putExtra("start_incall_activity", false);
                intent.putExtra("video_call", false);
                intent.putExtra("can_video_call", false);
                intent.putExtra("account", h6dVar.a);
                try {
                    h6dVar.b.startService(intent);
                    return;
                } catch (Throwable th) {
                    rk4.g(th, true);
                    return;
                }
            default:
                Activity activity = (Activity) obj2;
                Intent intent2 = new Intent(activity, LaunchActivity.class);
                intent2.setAction("android.intent.action.SEND");
                intent2.putExtra("android.intent.extra.STREAM", Uri.fromFile((File) obj));
                activity.startActivity(intent2);
                return;
        }
    }

    public l8a(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final void run(long j) {
        ((RtpReceiver) this.b).lambda$SetObserver$4((RtpReceiver.Observer) this.c, j);
    }

    @Override
    public final void e() {
    }

    @Override
    public final void i() {
    }

    @Override
    public final void j(float f) {
    }

    private final void b(View view, float f, float f2) {
    }

    private final void g(View view, float f, float f2) {
    }

    private final void k(View view, float f, float f2) {
    }

    @Override
    public final boolean mo10f(float f, float f2, int i, View view) {
        bxc bxcVar = (bxc) this.c;
        yrc G = ((ptc) this.b).j3.G(i);
        if (G == null) {
            return false;
        }
        return bxcVar.e(G, view, Integer.valueOf(i), Float.valueOf(f), Float.valueOf(f2)).booleanValue();
    }
}
