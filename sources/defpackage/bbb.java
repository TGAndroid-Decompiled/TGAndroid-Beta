package defpackage;

import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.util.Log;
import android.widget.FrameLayout;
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
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_update;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class bbb implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;

    public bbb(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }

    private final void a() {
        TLObject tLObject = (TLObject) this.c;
        String str = (String) this.d;
        ef efVar = (ef) this.e;
        wic wicVar = ((sic) this.b).a;
        if (tLObject != null) {
            TLRPC.Updates updates = (TLRPC.Updates) tLObject;
            for (int i = 0; i < updates.updates.size(); i++) {
                if (updates.updates.get(i) instanceof TL_update.TL_updateMessageID) {
                    TL_update.TL_updateMessageID tL_updateMessageID = (TL_update.TL_updateMessageID) updates.updates.get(i);
                    TLRPC.TL_messageActionTopicCreate tL_messageActionTopicCreate = new TLRPC.TL_messageActionTopicCreate();
                    tL_messageActionTopicCreate.title = str;
                    TLRPC.TL_messageService tL_messageService = new TLRPC.TL_messageService();
                    tL_messageService.action = tL_messageActionTopicCreate;
                    tL_messageService.peer_id = wicVar.getMessagesController().B1(wicVar.a);
                    tL_messageService.dialog_id = wicVar.a;
                    tL_messageService.id = tL_updateMessageID.id;
                    tL_messageService.date = (int) (System.currentTimeMillis() / 1000);
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(new fi7(wic.j0(wicVar), tL_messageService, false, false));
                    TLRPC.Chat N0 = wicVar.getMessagesController().N0(Long.valueOf(-wicVar.a));
                    TLRPC.TL_forumTopic tL_forumTopic = new TLRPC.TL_forumTopic();
                    tL_forumTopic.id = tL_updateMessageID.id;
                    long j = wicVar.b;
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
                    tL_forumTopic.from_id = wicVar.getMessagesController().B1(wicVar.getUserConfig().n);
                    tL_forumTopic.notify_settings = new TLRPC.TL_peerNotifySettings();
                    tL_forumTopic.icon_color = wicVar.I;
                    yx1 yx1Var = wicVar.H;
                    if (yx1Var != null) {
                        yx1Var.nb();
                        yx1Var.rb();
                        yx1Var.Yb(arrayList, N0, tL_messageService.id, 1, 1, tL_forumTopic);
                        yx1Var.c = true;
                        yx1Var.U6();
                        yx1Var.Kd(true);
                        yx1Var.t1.n(true);
                        yx1Var.Qd();
                        yx1Var.k2.setCurrentTopic(yx1Var.c());
                        yx1Var.Nd(true);
                        yx1Var.bd(true);
                        yx1Var.J7(true);
                        yx1Var.N4(true, true);
                        yx1Var.gb();
                        wicVar.getMessagesController().m4.r(wicVar.a, tL_forumTopic, true);
                        wicVar.finishFragment();
                    } else {
                        Bundle bundle = new Bundle();
                        bundle.putLong("chat_id", -wicVar.a);
                        bundle.putInt("message_id", 1);
                        bundle.putInt("unread_count", 0);
                        bundle.putBoolean("historyPreloaded", false);
                        yx1 yx1Var2 = new yx1(bundle);
                        yx1Var2.Yb(arrayList, N0, tL_messageService.id, 1, 1, tL_forumTopic);
                        yx1Var2.c = true;
                        wicVar.getMessagesController().m4.r(wicVar.a, tL_forumTopic, true);
                        wicVar.presentFragment(yx1Var2);
                    }
                }
            }
        }
        efVar.dismiss();
    }

    private final void b() {
        voc vocVar = (voc) this.b;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
        TLObject tLObject = (TLObject) this.d;
        TLRPC.TL_textWithEntities tL_textWithEntities = (TLRPC.TL_textWithEntities) this.e;
        foc focVar = vocVar.x1;
        uoc uocVar = vocVar.G1;
        vocVar.k1 = null;
        if (tL_error != null && "TRANSLATIONS_DISABLED_ALT".equalsIgnoreCase(tL_error.text)) {
            vocVar.Q0();
            return;
        }
        if (tLObject instanceof TLRPC.TL_messages_translateResult) {
            TLRPC.TL_messages_translateResult tL_messages_translateResult = (TLRPC.TL_messages_translateResult) tLObject;
            if (!tL_messages_translateResult.result.isEmpty() && tL_messages_translateResult.result.get(0) != null && tL_messages_translateResult.result.get(0).text != null) {
                vocVar.N1 = false;
                TLRPC.TL_textWithEntities I0 = voc.I0(tL_textWithEntities, tL_messages_translateResult.result.get(0));
                SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(I0.text);
                fi7.b(valueOf, I0.entities, false, true, false, false, 0);
                vocVar.y1.setText(vocVar.J0(valueOf));
                uocVar.D(focVar);
                return;
            }
        }
        if (vocVar.N1) {
            vocVar.dismiss();
            j38.e().k(j38.Y4, 1, xo6.M0(2131743392, null));
            return;
        }
        xyb.v(null, 2131743392, new d61((FrameLayout) vocVar.b, vocVar.K0), null);
        qoc qocVar = vocVar.v1.e;
        String str = vocVar.u1;
        vocVar.t1 = str;
        qocVar.setText(voc.G0(str, null, null));
        uocVar.D(focVar);
    }

    private final void c() {
        String G;
        usc uscVar = (usc) this.b;
        String str = (String) this.d;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.e;
        if (((TLObject) this.c) instanceof TLRPC.TL_boolTrue) {
            uscVar.k0(new y9c(uscVar, str, (byte) 22));
        } else if (tL_error != null && !tL_error.text.startsWith("CODE_INVALID")) {
            if (tL_error.text.startsWith("FLOOD_WAIT")) {
                int intValue = Utilities.z(tL_error.text).intValue();
                if (intValue < 60) {
                    G = xo6.G(intValue, "Seconds", new Object[0]);
                } else {
                    G = xo6.G(intValue / 60, "Minutes", new Object[0]);
                }
                uscVar.O0(xo6.M0(2131743377, null), xo6.a0("FloodWaitTime", null, 2131750604, G));
                return;
            }
            uscVar.O0(xo6.M0(2131743377, null), tL_error.text);
        } else {
            uscVar.G0();
        }
    }

    private final void d() {
        auc aucVar = (auc) this.b;
        HashSet hashSet = (HashSet) this.d;
        ArrayList arrayList = (ArrayList) this.e;
        int i = aucVar.a;
        pq7.v1(i).o4((ArrayList) this.c, true);
        ArrayList arrayList2 = aucVar.b;
        boolean isEmpty = arrayList2.isEmpty();
        int i2 = 0;
        while (i2 < arrayList2.size()) {
            ztc ztcVar = (ztc) arrayList2.get(i2);
            if (ztcVar == null || ztcVar.a() <= 0 || hashSet.contains(Long.valueOf(ztcVar.b))) {
                arrayList2.remove(i2);
                i2--;
            }
            i2++;
        }
        arrayList2.addAll(arrayList);
        boolean isEmpty2 = arrayList2.isEmpty();
        aucVar.c = true;
        aucVar.d = false;
        if (isEmpty != isEmpty2) {
            j38.f(i).k(j38.g3, new Object[0]);
        }
        aucVar.e();
        if (aucVar.e) {
            aucVar.e = false;
            aucVar.d();
        }
    }

    private final void e() {
        String e;
        BufferedWriter bufferedWriter;
        am4 am4Var = (am4) this.b;
        String str = (String) this.c;
        Map map = (Map) this.d;
        List list = (List) this.e;
        mt7 mt7Var = (mt7) am4Var.b;
        AtomicMarkableReference atomicMarkableReference = (AtomicMarkableReference) am4Var.h;
        if (((String) atomicMarkableReference.getReference()) != null) {
            mt7Var.i(str, (String) atomicMarkableReference.getReference());
        }
        if (!map.isEmpty()) {
            mt7Var.h(str, map, false);
        }
        if (!list.isEmpty()) {
            File b = mt7Var.a.b(str, "rollouts-state");
            if (list.isEmpty()) {
                mt7.g(b, "Rollout state is empty for session: " + str);
                return;
            }
            BufferedWriter bufferedWriter2 = null;
            try {
                try {
                    e = mt7.e(list);
                    bufferedWriter = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(b), mt7.b));
                } catch (Throwable th) {
                    th = th;
                }
            } catch (Exception e2) {
                e = e2;
            }
            try {
                bufferedWriter.write(e);
                bufferedWriter.flush();
                bs2.b(bufferedWriter, "Failed to close rollouts state file.");
            } catch (Exception e3) {
                e = e3;
                bufferedWriter2 = bufferedWriter;
                Log.w("FirebaseCrashlytics", "Error serializing rollouts state.", e);
                mt7.f(b);
                bs2.b(bufferedWriter2, "Failed to close rollouts state file.");
            } catch (Throwable th2) {
                th = th2;
                bufferedWriter2 = bufferedWriter;
                bs2.b(bufferedWriter2, "Failed to close rollouts state file.");
                throw th;
            }
        }
    }

    private final void f() {
        e R;
        twc twcVar = (twc) this.b;
        String str = (String) this.c;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.d;
        TLObject tLObject = (TLObject) this.e;
        int i = twcVar.a;
        ArrayList arrayList = (ArrayList) twcVar.c.remove(str);
        if (arrayList != null) {
            int i2 = 0;
            if (tL_error != null) {
                String str2 = tL_error.text;
                if (str2 != null && "STARREF_EXPIRED".equals(str2)) {
                    while (i2 < arrayList.size()) {
                        ((kyc) arrayList.get(i2)).a(Long.MAX_VALUE);
                        i2++;
                    }
                    return;
                }
                while (i2 < arrayList.size()) {
                    ((kyc) arrayList.get(i2)).a(null);
                    i2++;
                }
                String str3 = tL_error.text;
                if (str3 != null && str3.contains("FLOOD_WAIT") && (R = LaunchActivity.R()) != null) {
                    xyb.v(null, 2131750605, d61.b0(R), null);
                    return;
                }
                return;
            }
            TLRPC.TL_contacts_resolvedPeer tL_contacts_resolvedPeer = (TLRPC.TL_contacts_resolvedPeer) tLObject;
            pq7.v1(i).o4(tL_contacts_resolvedPeer.users, false);
            pq7.v1(i).h4(tL_contacts_resolvedPeer.chats, false);
            et7.a0(i).q1(tL_contacts_resolvedPeer.users, tL_contacts_resolvedPeer.chats, false, true);
            long F1 = fi7.F1(tL_contacts_resolvedPeer.peer);
            twcVar.b.put(str, new swc(F1));
            while (i2 < arrayList.size()) {
                ((kyc) arrayList.get(i2)).a(Long.valueOf(F1));
                i2++;
            }
        }
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bbb.run():void");
    }
}
