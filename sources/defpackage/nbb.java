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
public final class nbb implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;

    public nbb(yfe yfeVar, String str, TLRPC.TL_error tL_error, TLObject tLObject) {
        this.a = (byte) 24;
        this.b = yfeVar;
        this.e = str;
        this.c = tL_error;
        this.d = tLObject;
    }

    private final void a() {
        TLObject tLObject = (TLObject) this.d;
        String str = (String) this.e;
        df dfVar = (df) this.c;
        a2e a2eVar = ((w1e) this.b).a;
        if (tLObject != null) {
            TLRPC.Updates updates = (TLRPC.Updates) tLObject;
            for (int i = 0; i < updates.updates.size(); i++) {
                if (updates.updates.get(i) instanceof scc) {
                    scc sccVar = (scc) updates.updates.get(i);
                    TLRPC.TL_messageActionTopicCreate tL_messageActionTopicCreate = new TLRPC.TL_messageActionTopicCreate();
                    tL_messageActionTopicCreate.title = str;
                    TLRPC.TL_messageService tL_messageService = new TLRPC.TL_messageService();
                    tL_messageService.action = tL_messageActionTopicCreate;
                    tL_messageService.peer_id = a2eVar.getMessagesController().C1(a2eVar.a);
                    tL_messageService.dialog_id = a2eVar.a;
                    tL_messageService.id = sccVar.id;
                    tL_messageService.date = (int) (System.currentTimeMillis() / 1000);
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(new vh7(a2e.k0(a2eVar), tL_messageService, false, false));
                    TLRPC.Chat O0 = a2eVar.getMessagesController().O0(Long.valueOf(-a2eVar.a));
                    TLRPC.TL_forumTopic tL_forumTopic = new TLRPC.TL_forumTopic();
                    tL_forumTopic.id = sccVar.id;
                    long j = a2eVar.b;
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
                    tL_forumTopic.from_id = a2eVar.getMessagesController().C1(a2eVar.getUserConfig().n);
                    tL_forumTopic.notify_settings = new TLRPC.TL_peerNotifySettings();
                    tL_forumTopic.icon_color = a2eVar.I;
                    rx1 rx1Var = a2eVar.H;
                    if (rx1Var != null) {
                        rx1Var.rb();
                        rx1Var.vb();
                        rx1Var.cc(arrayList, O0, tL_messageService.id, 1, 1, tL_forumTopic);
                        rx1Var.c = true;
                        rx1Var.X6();
                        rx1Var.Pd(true);
                        rx1Var.t1.n(true);
                        rx1Var.Vd();
                        rx1Var.k2.setCurrentTopic(rx1Var.c());
                        rx1Var.Sd(true);
                        rx1Var.fd(true);
                        rx1Var.M7(true);
                        rx1Var.N4(true, true);
                        rx1Var.kb();
                        a2eVar.getMessagesController().m4.r(a2eVar.a, tL_forumTopic, true);
                        a2eVar.finishFragment();
                    } else {
                        Bundle bundle = new Bundle();
                        bundle.putLong("chat_id", -a2eVar.a);
                        bundle.putInt("message_id", 1);
                        bundle.putInt("unread_count", 0);
                        bundle.putBoolean("historyPreloaded", false);
                        rx1 rx1Var2 = new rx1(bundle);
                        rx1Var2.cc(arrayList, O0, tL_messageService.id, 1, 1, tL_forumTopic);
                        rx1Var2.c = true;
                        a2eVar.getMessagesController().m4.r(a2eVar.a, tL_forumTopic, true);
                        a2eVar.presentFragment(rx1Var2);
                    }
                }
            }
        }
        dfVar.dismiss();
    }

    private final void b() {
        l9e l9eVar = (l9e) this.b;
        vh7 vh7Var = (vh7) this.d;
        q41 q41Var = (q41) this.e;
        vh7Var.k.originalLanguage = "und";
        l9eVar.getMessagesStorage().d2(q41Var.a, vh7Var.k);
        l9eVar.Q.remove(q41Var);
        ((kt2) this.c).a("und");
    }

    private final void c() {
        l9e l9eVar = (l9e) this.b;
        TL_stories.StoryItem storyItem = (TL_stories.StoryItem) this.d;
        storyItem.detectedLng = (String) this.e;
        l9eVar.getMessagesController().S1().k.h(storyItem.dialogId, storyItem);
        l9eVar.O.remove((j9e) this.c);
    }

    private final void d() {
        String G;
        ybe ybeVar = (ybe) this.b;
        String str = (String) this.e;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
        if (((TLObject) this.d) instanceof TLRPC.TL_boolTrue) {
            ybeVar.l0(new rud(ybeVar, str, (byte) 20));
        } else if (tL_error != null && !tL_error.text.startsWith("CODE_INVALID")) {
            if (tL_error.text.startsWith("FLOOD_WAIT")) {
                int intValue = Utilities.z(tL_error.text).intValue();
                if (intValue < 60) {
                    G = qo6.G(intValue, "Seconds", new Object[0]);
                } else {
                    G = qo6.G(intValue / 60, "Minutes", new Object[0]);
                }
                ybeVar.O0(qo6.M0(2131743380, null), qo6.a0("FloodWaitTime", null, 2131750604, G));
                return;
            }
            ybeVar.O0(qo6.M0(2131743380, null), tL_error.text);
        } else {
            ybeVar.G0();
        }
    }

    private final void e() {
        ede edeVar = (ede) this.b;
        HashSet hashSet = (HashSet) this.e;
        ArrayList arrayList = (ArrayList) this.c;
        int i = edeVar.a;
        kq7.w1(i).q4((ArrayList) this.d, true);
        ArrayList arrayList2 = edeVar.b;
        boolean isEmpty = arrayList2.isEmpty();
        int i2 = 0;
        while (i2 < arrayList2.size()) {
            dde ddeVar = (dde) arrayList2.get(i2);
            if (ddeVar == null || ddeVar.a() <= 0 || hashSet.contains(Long.valueOf(ddeVar.b))) {
                arrayList2.remove(i2);
                i2--;
            }
            i2++;
        }
        arrayList2.addAll(arrayList);
        boolean isEmpty2 = arrayList2.isEmpty();
        edeVar.c = true;
        edeVar.d = false;
        if (isEmpty != isEmpty2) {
            e38.f(i).k(e38.g3, new Object[0]);
        }
        edeVar.e();
        if (edeVar.e) {
            edeVar.e = false;
            edeVar.d();
        }
    }

    private final void f() {
        String e;
        BufferedWriter bufferedWriter;
        tl4 tl4Var = (tl4) this.b;
        String str = (String) this.d;
        Map map = (Map) this.e;
        List list = (List) this.c;
        it7 it7Var = (it7) tl4Var.b;
        AtomicMarkableReference atomicMarkableReference = (AtomicMarkableReference) tl4Var.h;
        if (((String) atomicMarkableReference.getReference()) != null) {
            it7Var.i(str, (String) atomicMarkableReference.getReference());
        }
        if (!map.isEmpty()) {
            it7Var.h(str, map, false);
        }
        if (!list.isEmpty()) {
            File b = it7Var.a.b(str, "rollouts-state");
            if (list.isEmpty()) {
                it7.g(b, "Rollout state is empty for session: " + str);
                return;
            }
            BufferedWriter bufferedWriter2 = null;
            try {
                try {
                    e = it7.e(list);
                    bufferedWriter = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(b), it7.b));
                } catch (Throwable th) {
                    th = th;
                }
            } catch (Exception e2) {
                e = e2;
            }
            try {
                bufferedWriter.write(e);
                bufferedWriter.flush();
                tr2.b(bufferedWriter, "Failed to close rollouts state file.");
            } catch (Exception e3) {
                e = e3;
                bufferedWriter2 = bufferedWriter;
                Log.w("FirebaseCrashlytics", "Error serializing rollouts state.", e);
                it7.f(b);
                tr2.b(bufferedWriter2, "Failed to close rollouts state file.");
            } catch (Throwable th2) {
                th = th2;
                bufferedWriter2 = bufferedWriter;
                tr2.b(bufferedWriter2, "Failed to close rollouts state file.");
                throw th;
            }
        }
    }

    private final void g() {
        e R;
        yfe yfeVar = (yfe) this.b;
        String str = (String) this.e;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
        TLObject tLObject = (TLObject) this.d;
        int i = yfeVar.a;
        ArrayList arrayList = (ArrayList) yfeVar.c.remove(str);
        if (arrayList != null) {
            int i2 = 0;
            if (tL_error != null) {
                String str2 = tL_error.text;
                if (str2 != null && "STARREF_EXPIRED".equals(str2)) {
                    while (i2 < arrayList.size()) {
                        ((qhe) arrayList.get(i2)).a(Long.MAX_VALUE);
                        i2++;
                    }
                    return;
                }
                while (i2 < arrayList.size()) {
                    ((qhe) arrayList.get(i2)).a(null);
                    i2++;
                }
                String str3 = tL_error.text;
                if (str3 != null && str3.contains("FLOOD_WAIT") && (R = LaunchActivity.R()) != null) {
                    ayb.v(null, 2131750605, x51.b0(R), null);
                    return;
                }
                return;
            }
            ijc ijcVar = (ijc) tLObject;
            kq7.w1(i).q4(ijcVar.users, false);
            kq7.w1(i).j4(ijcVar.chats, false);
            at7.b0(i).r1(ijcVar.users, ijcVar.chats, false, true);
            long F1 = vh7.F1(ijcVar.peer);
            yfeVar.b.put(str, new xfe(F1));
            while (i2 < arrayList.size()) {
                ((qhe) arrayList.get(i2)).a(Long.valueOf(F1));
                i2++;
            }
        }
    }

    private final void h() {
        rge rgeVar = (rge) this.b;
        df dfVar = (df) this.e;
        TLObject tLObject = (TLObject) this.d;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
        if (!rgeVar.p) {
            return;
        }
        rgeVar.p = false;
        dfVar.dismiss();
        String str = null;
        if (!(tLObject instanceof akc)) {
            x51 x51Var = rgeVar.o;
            if (tL_error != null) {
                str = tL_error.text;
            }
            tge.j(x51Var, str);
            return;
        }
        akc akcVar = (akc) tLObject;
        String M0 = qo6.M0(2131750404, null);
        tge.b(rgeVar, null, M0, qo6.a0(null, null, 2131750405, "@" + rgeVar.d, qo6.a0(null, null, 2131749483, c.u(akcVar.amount, false))), new mge(rgeVar, akcVar, (byte) 1));
    }

    private final void i() {
        ((VideoAds) this.b).lambda$show$14((Context) this.d, (TLRPC.TL_sponsoredMessage) this.e, (y66) this.c);
    }

    private final void j() {
        VoIPPreNotificationService.lambda$acknowledge$2((TLObject) this.d, (TLRPC.TL_error) this.c, (Context) this.b, (Runnable) this.e);
    }

    private final void k() {
        ((VoIPService) this.b).lambda$startConferenceGroupCall$34((TLObject) this.d, (k5) this.e, (TLRPC.TL_error) this.c);
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nbb.run():void");
    }

    public nbb(a38 a38Var, TLRPC.TL_error tL_error, TLObject tLObject, Object obj, byte b) {
        this.a = b;
        this.b = a38Var;
        this.c = tL_error;
        this.d = tLObject;
        this.e = obj;
    }

    public nbb(Context context, Runnable runnable, TLObject tLObject, TLRPC.TL_error tL_error) {
        this.a = (byte) 27;
        this.d = tLObject;
        this.c = tL_error;
        this.b = context;
        this.e = runnable;
    }

    public nbb(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.e = obj3;
        this.c = obj4;
    }

    public nbb(Object obj, Object obj2, TLObject tLObject, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.e = obj2;
        this.d = tLObject;
        this.c = obj3;
    }

    public nbb(TLObject tLObject, mrd mrdVar, nrd nrdVar, TLRPC.TL_theme tL_theme) {
        this.a = (byte) 14;
        this.d = tLObject;
        this.b = mrdVar;
        this.e = nrdVar;
        this.c = tL_theme;
    }
}
