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
import org.telegram.tgnet.tl.TL_phone;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.tgnet.tl.TL_update;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class r9b implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;

    public r9b(luc lucVar, String str, TLRPC.TL_error tL_error, TLObject tLObject) {
        this.a = (byte) 24;
        this.b = lucVar;
        this.d = str;
        this.e = tL_error;
        this.c = tLObject;
    }

    private final void a() {
        TLObject tLObject = (TLObject) this.c;
        String str = (String) this.d;
        ee eeVar = (ee) this.e;
        qgc qgcVar = ((mgc) this.b).a;
        if (tLObject != null) {
            TLRPC.Updates updates = (TLRPC.Updates) tLObject;
            for (int i = 0; i < updates.updates.size(); i++) {
                if (updates.updates.get(i) instanceof TL_update.TL_updateMessageID) {
                    TL_update.TL_updateMessageID tL_updateMessageID = (TL_update.TL_updateMessageID) updates.updates.get(i);
                    TLRPC.TL_messageActionTopicCreate tL_messageActionTopicCreate = new TLRPC.TL_messageActionTopicCreate();
                    tL_messageActionTopicCreate.title = str;
                    TLRPC.TL_messageService tL_messageService = new TLRPC.TL_messageService();
                    tL_messageService.action = tL_messageActionTopicCreate;
                    tL_messageService.peer_id = qgcVar.getMessagesController().y1(qgcVar.a);
                    tL_messageService.dialog_id = qgcVar.a;
                    tL_messageService.id = tL_updateMessageID.id;
                    tL_messageService.date = (int) (System.currentTimeMillis() / 1000);
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(new ug7(qgc.j0(qgcVar), tL_messageService, false, false));
                    TLRPC.Chat M0 = qgcVar.getMessagesController().M0(Long.valueOf(-qgcVar.a));
                    TLRPC.TL_forumTopic tL_forumTopic = new TLRPC.TL_forumTopic();
                    tL_forumTopic.id = tL_updateMessageID.id;
                    long j = qgcVar.b;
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
                    tL_forumTopic.from_id = qgcVar.getMessagesController().y1(qgcVar.getUserConfig().n);
                    tL_forumTopic.notify_settings = new TLRPC.TL_peerNotifySettings();
                    tL_forumTopic.icon_color = qgcVar.I;
                    zw1 zw1Var = qgcVar.H;
                    if (zw1Var != null) {
                        zw1Var.kb();
                        zw1Var.ob();
                        zw1Var.Vb(arrayList, M0, tL_messageService.id, 1, 1, tL_forumTopic);
                        zw1Var.c = true;
                        zw1Var.T6();
                        zw1Var.Ed(true);
                        zw1Var.s1.n(true);
                        zw1Var.Kd();
                        zw1Var.j2.setCurrentTopic(zw1Var.c());
                        zw1Var.Hd(true);
                        zw1Var.Vc(true);
                        zw1Var.H7(true);
                        zw1Var.N4(true, true);
                        zw1Var.db();
                        qgcVar.getMessagesController().m4.q(qgcVar.a, tL_forumTopic, true);
                        qgcVar.finishFragment();
                    } else {
                        Bundle bundle = new Bundle();
                        bundle.putLong("chat_id", -qgcVar.a);
                        bundle.putInt("message_id", 1);
                        bundle.putInt("unread_count", 0);
                        bundle.putBoolean("historyPreloaded", false);
                        zw1 zw1Var2 = new zw1(bundle);
                        zw1Var2.Vb(arrayList, M0, tL_messageService.id, 1, 1, tL_forumTopic);
                        zw1Var2.c = true;
                        qgcVar.getMessagesController().m4.q(qgcVar.a, tL_forumTopic, true);
                        qgcVar.presentFragment(zw1Var2);
                    }
                }
            }
        }
        eeVar.dismiss();
    }

    private final void b() {
        boc bocVar = (boc) this.b;
        ug7 ug7Var = (ug7) this.c;
        w31 w31Var = (w31) this.d;
        ug7Var.k.originalLanguage = "und";
        bocVar.getMessagesStorage().c2(w31Var.a, ug7Var.k);
        bocVar.P.remove(w31Var);
        ((ps2) this.e).a("und");
    }

    private final void c() {
        boc bocVar = (boc) this.b;
        TL_stories.StoryItem storyItem = (TL_stories.StoryItem) this.c;
        storyItem.detectedLng = (String) this.d;
        bocVar.getMessagesController().O1().k.h(storyItem.dialogId, storyItem);
        bocVar.N.remove((znc) this.e);
    }

    private final void d() {
        String G;
        mqc mqcVar = (mqc) this.b;
        String str = (String) this.d;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.e;
        if (((TLObject) this.c) instanceof TLRPC.TL_boolTrue) {
            mqcVar.k0(new nic(mqcVar, str, (byte) 12));
        } else if (tL_error != null && !tL_error.text.startsWith("CODE_INVALID")) {
            if (tL_error.text.startsWith("FLOOD_WAIT")) {
                int intValue = Utilities.z(tL_error.text).intValue();
                if (intValue < 60) {
                    G = on6.G(intValue, "Seconds", new Object[0]);
                } else {
                    G = on6.G(intValue / 60, "Minutes", new Object[0]);
                }
                mqcVar.O0(on6.M0(2131743453, null), on6.a0("FloodWaitTime", null, 2131750640, G));
                return;
            }
            mqcVar.O0(on6.M0(2131743453, null), tL_error.text);
        } else {
            mqcVar.G0();
        }
    }

    private final void e() {
        src srcVar = (src) this.b;
        HashSet hashSet = (HashSet) this.d;
        ArrayList arrayList = (ArrayList) this.e;
        int i = srcVar.a;
        ep7.s1(i).k4((ArrayList) this.c, true);
        ArrayList arrayList2 = srcVar.b;
        boolean isEmpty = arrayList2.isEmpty();
        int i2 = 0;
        while (i2 < arrayList2.size()) {
            rrc rrcVar = (rrc) arrayList2.get(i2);
            if (rrcVar == null || rrcVar.a() <= 0 || hashSet.contains(Long.valueOf(rrcVar.b))) {
                arrayList2.remove(i2);
                i2--;
            }
            i2++;
        }
        arrayList2.addAll(arrayList);
        boolean isEmpty2 = arrayList2.isEmpty();
        srcVar.c = true;
        srcVar.d = false;
        if (isEmpty != isEmpty2) {
            v18.f(i).k(v18.g3, new Object[0]);
        }
        srcVar.e();
        if (srcVar.e) {
            srcVar.e = false;
            srcVar.d();
        }
    }

    private final void f() {
        String e;
        BufferedWriter bufferedWriter;
        nu2 nu2Var = (nu2) this.b;
        String str = (String) this.c;
        Map map = (Map) this.d;
        List list = (List) this.e;
        as7 as7Var = (as7) nu2Var.a;
        AtomicMarkableReference atomicMarkableReference = (AtomicMarkableReference) nu2Var.h;
        if (((String) atomicMarkableReference.getReference()) != null) {
            as7Var.i(str, (String) atomicMarkableReference.getReference());
        }
        if (!map.isEmpty()) {
            as7Var.h(str, map, false);
        }
        if (!list.isEmpty()) {
            File b = as7Var.a.b(str, "rollouts-state");
            if (list.isEmpty()) {
                as7.g(b, "Rollout state is empty for session: " + str);
                return;
            }
            BufferedWriter bufferedWriter2 = null;
            try {
                try {
                    e = as7.e(list);
                    bufferedWriter = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(b), as7.b));
                } catch (Throwable th) {
                    th = th;
                }
            } catch (Exception e2) {
                e = e2;
            }
            try {
                bufferedWriter.write(e);
                bufferedWriter.flush();
                yq2.b(bufferedWriter, "Failed to close rollouts state file.");
            } catch (Exception e3) {
                e = e3;
                bufferedWriter2 = bufferedWriter;
                Log.w("FirebaseCrashlytics", "Error serializing rollouts state.", e);
                as7.f(b);
                yq2.b(bufferedWriter2, "Failed to close rollouts state file.");
            } catch (Throwable th2) {
                th = th2;
                bufferedWriter2 = bufferedWriter;
                yq2.b(bufferedWriter2, "Failed to close rollouts state file.");
                throw th;
            }
        }
    }

    private final void g() {
        e Q;
        luc lucVar = (luc) this.b;
        String str = (String) this.d;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.e;
        TLObject tLObject = (TLObject) this.c;
        int i = lucVar.a;
        ArrayList arrayList = (ArrayList) lucVar.c.remove(str);
        if (arrayList != null) {
            int i2 = 0;
            if (tL_error != null) {
                String str2 = tL_error.text;
                if (str2 != null && "STARREF_EXPIRED".equals(str2)) {
                    while (i2 < arrayList.size()) {
                        ((yvc) arrayList.get(i2)).a(Long.MAX_VALUE);
                        i2++;
                    }
                    return;
                }
                while (i2 < arrayList.size()) {
                    ((yvc) arrayList.get(i2)).a(null);
                    i2++;
                }
                String str3 = tL_error.text;
                if (str3 != null && str3.contains("FLOOD_WAIT") && (Q = LaunchActivity.Q()) != null) {
                    cyb.v(null, 2131750641, d51.b0(Q), null);
                    return;
                }
                return;
            }
            TLRPC.TL_contacts_resolvedPeer tL_contacts_resolvedPeer = (TLRPC.TL_contacts_resolvedPeer) tLObject;
            ep7.s1(i).k4(tL_contacts_resolvedPeer.users, false);
            ep7.s1(i).d4(tL_contacts_resolvedPeer.chats, false);
            sr7.a0(i).q1(tL_contacts_resolvedPeer.users, tL_contacts_resolvedPeer.chats, false, true);
            long C1 = ug7.C1(tL_contacts_resolvedPeer.peer);
            lucVar.b.put(str, new kuc(C1));
            while (i2 < arrayList.size()) {
                ((yvc) arrayList.get(i2)).a(Long.valueOf(C1));
                i2++;
            }
        }
    }

    private final void h() {
        ((VideoAds) this.b).lambda$show$14((Context) this.c, (TLRPC.TL_sponsoredMessage) this.d, (y56) this.e);
    }

    private final void i() {
        VoIPPreNotificationService.lambda$acknowledge$2((TLObject) this.c, (TLRPC.TL_error) this.e, (Context) this.b, (Runnable) this.d);
    }

    private final void j() {
        ((VoIPService) this.b).lambda$startGroupCheckShortpoll$66((TLRPC.TL_error) this.e, (TLObject) this.c, (TL_phone.checkGroupCall) this.d);
    }

    private final void k() {
        ((VoIPService) this.b).lambda$startConferenceGroupCall$34((TLObject) this.c, (k5) this.d, (TLRPC.TL_error) this.e);
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.r9b.run():void");
    }

    public r9b(r18 r18Var, TLRPC.TL_error tL_error, TLObject tLObject, Object obj, byte b) {
        this.a = b;
        this.b = r18Var;
        this.e = tL_error;
        this.c = tLObject;
        this.d = obj;
    }

    public r9b(byte b, Object obj, Object obj2, Object obj3, TLObject tLObject) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.c = tLObject;
        this.e = obj3;
    }

    public r9b(Context context, Runnable runnable, TLObject tLObject, TLRPC.TL_error tL_error) {
        this.a = (byte) 26;
        this.c = tLObject;
        this.e = tL_error;
        this.b = context;
        this.d = runnable;
    }

    public r9b(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }

    public r9b(TLObject tLObject, h6c h6cVar, i6c i6cVar, TLRPC.TL_theme tL_theme) {
        this.a = (byte) 14;
        this.c = tLObject;
        this.b = h6cVar;
        this.d = i6cVar;
        this.e = tL_theme;
    }
}
