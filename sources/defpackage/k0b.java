package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.util.Log;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileOutputStream;
import java.io.OutputStreamWriter;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicMarkableReference;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.video.VideoAds;
import org.telegram.messenger.voip.VoIPPreNotificationService;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.Wallet.c;
public final class k0b implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;

    public k0b(m6f m6fVar, String str, TLRPC.TL_error tL_error, TLObject tLObject) {
        this.a = (byte) 24;
        this.b = m6fVar;
        this.e = str;
        this.c = tL_error;
        this.d = tLObject;
    }

    private final void a() {
        TLObject tLObject = (TLObject) this.d;
        String str = (String) this.e;
        ze zeVar = (ze) this.c;
        zse zseVar = ((vse) this.b).a;
        if (tLObject != null) {
            ezc ezcVar = (ezc) tLObject;
            for (int i = 0; i < ezcVar.updates.size(); i++) {
                if (ezcVar.updates.get(i) instanceof uvc) {
                    uvc uvcVar = (uvc) ezcVar.updates.get(i);
                    ibc ibcVar = new ibc();
                    ibcVar.title = str;
                    TLRPC.TL_messageService tL_messageService = new TLRPC.TL_messageService();
                    tL_messageService.action = ibcVar;
                    tL_messageService.peer_id = zseVar.getMessagesController().C1(zseVar.a);
                    tL_messageService.dialog_id = zseVar.a;
                    tL_messageService.id = uvcVar.id;
                    tL_messageService.date = (int) (System.currentTimeMillis() / 1000);
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(new xa7(zse.k0(zseVar), tL_messageService, false, false));
                    tub O0 = zseVar.getMessagesController().O0(Long.valueOf(-zseVar.a));
                    TLRPC.TL_forumTopic tL_forumTopic = new TLRPC.TL_forumTopic();
                    tL_forumTopic.id = uvcVar.id;
                    long j = zseVar.b;
                    if (j != 0) {
                        tL_forumTopic.icon_emoji_id = j;
                        tL_forumTopic.flags |= 1;
                    }
                    tL_forumTopic.my = true;
                    tL_forumTopic.flags |= 2;
                    tL_forumTopic.topicStartMessage = tL_messageService;
                    tL_forumTopic.title = str;
                    tL_forumTopic.top_message = tL_messageService.id;
                    tL_forumTopic.topMessage = tL_messageService;
                    tL_forumTopic.from_id = zseVar.getMessagesController().C1(zseVar.getUserConfig().n);
                    tL_forumTopic.notify_settings = new TLObject();
                    tL_forumTopic.icon_color = zseVar.I;
                    yv1 yv1Var = zseVar.H;
                    if (yv1Var != null) {
                        yv1Var.rb();
                        yv1Var.vb();
                        yv1Var.cc(arrayList, O0, tL_messageService.id, 1, 1, tL_forumTopic);
                        yv1Var.c = true;
                        yv1Var.X6();
                        yv1Var.Pd(true);
                        yv1Var.t1.n(true);
                        yv1Var.Vd();
                        yv1Var.k2.setCurrentTopic(yv1Var.b());
                        yv1Var.Sd(true);
                        yv1Var.fd(true);
                        yv1Var.M7(true);
                        yv1Var.N4(true, true);
                        yv1Var.kb();
                        zseVar.getMessagesController().m4.r(zseVar.a, tL_forumTopic, true);
                        zseVar.finishFragment();
                    } else {
                        Bundle bundle = new Bundle();
                        bundle.putLong("chat_id", -zseVar.a);
                        bundle.putInt("message_id", 1);
                        bundle.putInt("unread_count", 0);
                        bundle.putBoolean("historyPreloaded", false);
                        yv1 yv1Var2 = new yv1(bundle);
                        yv1Var2.cc(arrayList, O0, tL_messageService.id, 1, 1, tL_forumTopic);
                        yv1Var2.c = true;
                        zseVar.getMessagesController().m4.r(zseVar.a, tL_forumTopic, true);
                        zseVar.presentFragment(yv1Var2);
                    }
                }
            }
        }
        zeVar.dismiss();
    }

    private final void b() {
        i0f i0fVar = (i0f) this.b;
        xa7 xa7Var = (xa7) this.d;
        o31 o31Var = (o31) this.e;
        xa7Var.k.originalLanguage = "und";
        i0fVar.getMessagesStorage().d2(o31Var.a, xa7Var.k);
        i0fVar.Q.remove(o31Var);
        ((vq2) this.c).a("und");
    }

    private final void c() {
        i0f i0fVar = (i0f) this.b;
        TL_stories.StoryItem storyItem = (TL_stories.StoryItem) this.d;
        storyItem.detectedLng = (String) this.e;
        i0fVar.getMessagesController().S1().k.h(storyItem.dialogId, storyItem);
        i0fVar.O.remove((g0f) this.c);
    }

    private final void d() {
        String G;
        q2f q2fVar = (q2f) this.b;
        String str = (String) this.e;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
        if (emb.d(hqb.boolTrue, (TLObject) this.d)) {
            q2fVar.l0(new joe(q2fVar, str, (byte) 17));
        } else if (tL_error != null && !tL_error.text.startsWith("CODE_INVALID")) {
            if (tL_error.text.startsWith("FLOOD_WAIT")) {
                int intValue = Utilities.A(tL_error.text).intValue();
                if (intValue < 60) {
                    G = ki6.G(intValue, "Seconds", new Object[0]);
                } else {
                    G = ki6.G(intValue / 60, "Minutes", new Object[0]);
                }
                q2fVar.O0(ki6.M0(2131743380, null), ki6.a0("FloodWaitTime", null, 2131750604, G));
                return;
            }
            q2fVar.O0(ki6.M0(2131743380, null), tL_error.text);
        } else {
            q2fVar.G0();
        }
    }

    private final void e() {
        w3f w3fVar = (w3f) this.b;
        HashSet hashSet = (HashSet) this.e;
        ArrayList arrayList = (ArrayList) this.c;
        int i = w3fVar.a;
        gj7.w1(i).q4((ArrayList) this.d, true);
        ArrayList arrayList2 = w3fVar.b;
        boolean isEmpty = arrayList2.isEmpty();
        int i2 = 0;
        while (i2 < arrayList2.size()) {
            v3f v3fVar = (v3f) arrayList2.get(i2);
            if (v3fVar == null || v3fVar.a() <= 0 || hashSet.contains(Long.valueOf(v3fVar.b))) {
                arrayList2.remove(i2);
                i2--;
            }
            i2++;
        }
        arrayList2.addAll(arrayList);
        boolean isEmpty2 = arrayList2.isEmpty();
        w3fVar.c = true;
        w3fVar.d = false;
        if (isEmpty != isEmpty2) {
            yv7.f(i).k(yv7.g3, new Object[0]);
        }
        w3fVar.e();
        if (w3fVar.e) {
            w3fVar.e = false;
            w3fVar.d();
        }
    }

    private final void f() {
        String e;
        BufferedWriter bufferedWriter;
        ai4 ai4Var = (ai4) this.b;
        String str = (String) this.d;
        Map map = (Map) this.e;
        List list = (List) this.c;
        fm7 fm7Var = (fm7) ai4Var.b;
        AtomicMarkableReference atomicMarkableReference = (AtomicMarkableReference) ai4Var.h;
        if (((String) atomicMarkableReference.getReference()) != null) {
            fm7Var.i(str, (String) atomicMarkableReference.getReference());
        }
        if (!map.isEmpty()) {
            fm7Var.h(str, map, false);
        }
        if (!list.isEmpty()) {
            File b = fm7Var.a.b(str, "rollouts-state");
            if (list.isEmpty()) {
                fm7.g(b, "Rollout state is empty for session: " + str);
                return;
            }
            BufferedWriter bufferedWriter2 = null;
            try {
                try {
                    e = fm7.e(list);
                    bufferedWriter = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(b), fm7.b));
                } catch (Throwable th) {
                    th = th;
                }
            } catch (Exception e2) {
                e = e2;
            }
            try {
                bufferedWriter.write(e);
                bufferedWriter.flush();
                ep2.b(bufferedWriter, "Failed to close rollouts state file.");
            } catch (Exception e3) {
                e = e3;
                bufferedWriter2 = bufferedWriter;
                Log.w("FirebaseCrashlytics", "Error serializing rollouts state.", e);
                fm7.f(b);
                ep2.b(bufferedWriter2, "Failed to close rollouts state file.");
            } catch (Throwable th2) {
                th = th2;
                bufferedWriter2 = bufferedWriter;
                ep2.b(bufferedWriter2, "Failed to close rollouts state file.");
                throw th;
            }
        }
    }

    private final void g() {
        e R;
        m6f m6fVar = (m6f) this.b;
        String str = (String) this.e;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
        TLObject tLObject = (TLObject) this.d;
        int i = m6fVar.a;
        ArrayList arrayList = (ArrayList) m6fVar.c.remove(str);
        if (arrayList != null) {
            int i2 = 0;
            if (tL_error != null) {
                String str2 = tL_error.text;
                if (str2 != null && "STARREF_EXPIRED".equals(str2)) {
                    while (i2 < arrayList.size()) {
                        ((d8f) arrayList.get(i2)).a(Long.MAX_VALUE);
                        i2++;
                    }
                    return;
                }
                while (i2 < arrayList.size()) {
                    ((d8f) arrayList.get(i2)).a(null);
                    i2++;
                }
                String str3 = tL_error.text;
                if (str3 != null && str3.contains("FLOOD_WAIT") && (R = LaunchActivity.R()) != null) {
                    emb.w(null, 2131750605, u41.b0(R), null);
                    return;
                }
                return;
            }
            l7d l7dVar = (l7d) tLObject;
            gj7.w1(i).q4(l7dVar.users, false);
            gj7.w1(i).j4(l7dVar.chats, false);
            xl7.b0(i).r1(l7dVar.users, l7dVar.chats, false, true);
            long G1 = xa7.G1(l7dVar.peer);
            m6fVar.b.put(str, new l6f(G1));
            while (i2 < arrayList.size()) {
                ((d8f) arrayList.get(i2)).a(Long.valueOf(G1));
                i2++;
            }
        }
    }

    private final void h() {
        d7f d7fVar = (d7f) this.b;
        ze zeVar = (ze) this.e;
        TLObject tLObject = (TLObject) this.d;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
        if (!d7fVar.p) {
            return;
        }
        d7fVar.p = false;
        zeVar.dismiss();
        String str = null;
        if (!(tLObject instanceof i8d)) {
            u41 u41Var = d7fVar.o;
            if (tL_error != null) {
                str = tL_error.text;
            }
            f7f.j(u41Var, str);
            return;
        }
        i8d i8dVar = (i8d) tLObject;
        String M0 = ki6.M0(2131750404, null);
        f7f.b(d7fVar, null, M0, ki6.a0(null, null, 2131750405, "@" + d7fVar.d, ki6.a0(null, null, 2131749483, c.u(i8dVar.amount, false))), new joe(d7fVar, i8dVar, (byte) 28));
    }

    private final void i() {
        ((VideoAds) this.b).lambda$show$14((Context) this.d, (bpc) this.e, (g16) this.c);
    }

    private final void j() {
        VoIPPreNotificationService.lambda$acknowledge$2((TLObject) this.d, (TLRPC.TL_error) this.c, (Context) this.b, (Runnable) this.e);
    }

    private final void k() {
        ((VoIPService) this.b).lambda$startConferenceGroupCall$34((TLObject) this.d, (j5) this.e, (TLRPC.TL_error) this.c);
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.k0b.run():void");
    }

    public k0b(uv7 uv7Var, TLRPC.TL_error tL_error, TLObject tLObject, Object obj, byte b) {
        this.a = b;
        this.b = uv7Var;
        this.c = tL_error;
        this.d = tLObject;
        this.e = obj;
    }

    public k0b(Context context, Runnable runnable, TLObject tLObject, TLRPC.TL_error tL_error) {
        this.a = (byte) 27;
        this.d = tLObject;
        this.c = tL_error;
        this.b = context;
        this.e = runnable;
    }

    public k0b(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.e = obj3;
        this.c = obj4;
    }

    public k0b(Object obj, Object obj2, TLObject tLObject, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.e = obj2;
        this.d = tLObject;
        this.c = obj3;
    }

    public k0b(TLObject tLObject, yie yieVar, zie zieVar, TLRPC.TL_theme tL_theme) {
        this.a = (byte) 14;
        this.d = tLObject;
        this.b = yieVar;
        this.e = zieVar;
        this.c = tL_theme;
    }
}
