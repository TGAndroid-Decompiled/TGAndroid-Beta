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
import org.telegram.tgnet.tl.TL_fragment;
import org.telegram.tgnet.tl.TL_update;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.Wallet.c;
public final class bab implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;

    public bab(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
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
        mhc mhcVar = ((ihc) this.b).a;
        if (tLObject != null) {
            TLRPC.Updates updates = (TLRPC.Updates) tLObject;
            for (int i = 0; i < updates.updates.size(); i++) {
                if (updates.updates.get(i) instanceof TL_update.TL_updateMessageID) {
                    TL_update.TL_updateMessageID tL_updateMessageID = (TL_update.TL_updateMessageID) updates.updates.get(i);
                    TLRPC.TL_messageActionTopicCreate tL_messageActionTopicCreate = new TLRPC.TL_messageActionTopicCreate();
                    tL_messageActionTopicCreate.title = str;
                    TLRPC.TL_messageService tL_messageService = new TLRPC.TL_messageService();
                    tL_messageService.action = tL_messageActionTopicCreate;
                    tL_messageService.peer_id = mhcVar.getMessagesController().C1(mhcVar.a);
                    tL_messageService.dialog_id = mhcVar.a;
                    tL_messageService.id = tL_updateMessageID.id;
                    tL_messageService.date = (int) (System.currentTimeMillis() / 1000);
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(new qh7(mhc.j0(mhcVar), tL_messageService, false, false));
                    TLRPC.Chat O0 = mhcVar.getMessagesController().O0(Long.valueOf(-mhcVar.a));
                    TLRPC.TL_forumTopic tL_forumTopic = new TLRPC.TL_forumTopic();
                    tL_forumTopic.id = tL_updateMessageID.id;
                    long j = mhcVar.b;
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
                    tL_forumTopic.from_id = mhcVar.getMessagesController().C1(mhcVar.getUserConfig().n);
                    tL_forumTopic.notify_settings = new TLRPC.TL_peerNotifySettings();
                    tL_forumTopic.icon_color = mhcVar.I;
                    wx1 wx1Var = mhcVar.H;
                    if (wx1Var != null) {
                        wx1Var.ob();
                        wx1Var.sb();
                        wx1Var.Zb(arrayList, O0, tL_messageService.id, 1, 1, tL_forumTopic);
                        wx1Var.c = true;
                        wx1Var.U6();
                        wx1Var.Ld(true);
                        wx1Var.t1.n(true);
                        wx1Var.Rd();
                        wx1Var.k2.setCurrentTopic(wx1Var.c());
                        wx1Var.Od(true);
                        wx1Var.cd(true);
                        wx1Var.J7(true);
                        wx1Var.N4(true, true);
                        wx1Var.hb();
                        mhcVar.getMessagesController().m4.r(mhcVar.a, tL_forumTopic, true);
                        mhcVar.finishFragment();
                    } else {
                        Bundle bundle = new Bundle();
                        bundle.putLong("chat_id", -mhcVar.a);
                        bundle.putInt("message_id", 1);
                        bundle.putInt("unread_count", 0);
                        bundle.putBoolean("historyPreloaded", false);
                        wx1 wx1Var2 = new wx1(bundle);
                        wx1Var2.Zb(arrayList, O0, tL_messageService.id, 1, 1, tL_forumTopic);
                        wx1Var2.c = true;
                        mhcVar.getMessagesController().m4.r(mhcVar.a, tL_forumTopic, true);
                        mhcVar.presentFragment(wx1Var2);
                    }
                }
            }
        }
        efVar.dismiss();
    }

    private final void b() {
        onc oncVar = (onc) this.b;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
        TLObject tLObject = (TLObject) this.d;
        TLRPC.TL_textWithEntities tL_textWithEntities = (TLRPC.TL_textWithEntities) this.e;
        ymc ymcVar = oncVar.x1;
        nnc nncVar = oncVar.G1;
        oncVar.k1 = null;
        if (tL_error != null && "TRANSLATIONS_DISABLED_ALT".equalsIgnoreCase(tL_error.text)) {
            oncVar.Q0();
            return;
        }
        if (tLObject instanceof TLRPC.TL_messages_translateResult) {
            TLRPC.TL_messages_translateResult tL_messages_translateResult = (TLRPC.TL_messages_translateResult) tLObject;
            if (!tL_messages_translateResult.result.isEmpty() && tL_messages_translateResult.result.get(0) != null && tL_messages_translateResult.result.get(0).text != null) {
                oncVar.N1 = false;
                TLRPC.TL_textWithEntities I0 = onc.I0(tL_textWithEntities, tL_messages_translateResult.result.get(0));
                SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(I0.text);
                qh7.b(valueOf, I0.entities, false, true, false, false, 0);
                oncVar.y1.setText(oncVar.J0(valueOf));
                nncVar.D(ymcVar);
                return;
            }
        }
        if (oncVar.N1) {
            oncVar.dismiss();
            v28.e().k(v28.Y4, 1, uo6.M0(2131743395, null));
            return;
        }
        bxb.v(null, 2131743395, new b61((FrameLayout) oncVar.b, oncVar.K0), null);
        jnc jncVar = oncVar.v1.e;
        String str = oncVar.u1;
        oncVar.t1 = str;
        jncVar.setText(onc.G0(str, null, null));
        nncVar.D(ymcVar);
    }

    private final void c() {
        String G;
        lrc lrcVar = (lrc) this.b;
        String str = (String) this.d;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.e;
        if (((TLObject) this.c) instanceof TLRPC.TL_boolTrue) {
            lrcVar.k0(new wbc(lrcVar, str, (byte) 18));
        } else if (tL_error != null && !tL_error.text.startsWith("CODE_INVALID")) {
            if (tL_error.text.startsWith("FLOOD_WAIT")) {
                int intValue = Utilities.z(tL_error.text).intValue();
                if (intValue < 60) {
                    G = uo6.G(intValue, "Seconds", new Object[0]);
                } else {
                    G = uo6.G(intValue / 60, "Minutes", new Object[0]);
                }
                lrcVar.O0(uo6.M0(2131743380, null), uo6.a0("FloodWaitTime", null, 2131750604, G));
                return;
            }
            lrcVar.O0(uo6.M0(2131743380, null), tL_error.text);
        } else {
            lrcVar.G0();
        }
    }

    private final void d() {
        rsc rscVar = (rsc) this.b;
        HashSet hashSet = (HashSet) this.d;
        ArrayList arrayList = (ArrayList) this.e;
        int i = rscVar.a;
        cq7.w1(i).p4((ArrayList) this.c, true);
        ArrayList arrayList2 = rscVar.b;
        boolean isEmpty = arrayList2.isEmpty();
        int i2 = 0;
        while (i2 < arrayList2.size()) {
            qsc qscVar = (qsc) arrayList2.get(i2);
            if (qscVar == null || qscVar.a() <= 0 || hashSet.contains(Long.valueOf(qscVar.b))) {
                arrayList2.remove(i2);
                i2--;
            }
            i2++;
        }
        arrayList2.addAll(arrayList);
        boolean isEmpty2 = arrayList2.isEmpty();
        rscVar.c = true;
        rscVar.d = false;
        if (isEmpty != isEmpty2) {
            v28.f(i).k(v28.g3, new Object[0]);
        }
        rscVar.e();
        if (rscVar.e) {
            rscVar.e = false;
            rscVar.d();
        }
    }

    private final void e() {
        String e;
        BufferedWriter bufferedWriter;
        yl4 yl4Var = (yl4) this.b;
        String str = (String) this.c;
        Map map = (Map) this.d;
        List list = (List) this.e;
        ys7 ys7Var = (ys7) yl4Var.b;
        AtomicMarkableReference atomicMarkableReference = (AtomicMarkableReference) yl4Var.h;
        if (((String) atomicMarkableReference.getReference()) != null) {
            ys7Var.i(str, (String) atomicMarkableReference.getReference());
        }
        if (!map.isEmpty()) {
            ys7Var.h(str, map, false);
        }
        if (!list.isEmpty()) {
            File b = ys7Var.a.b(str, "rollouts-state");
            if (list.isEmpty()) {
                ys7.g(b, "Rollout state is empty for session: " + str);
                return;
            }
            BufferedWriter bufferedWriter2 = null;
            try {
                try {
                    e = ys7.e(list);
                    bufferedWriter = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(b), ys7.b));
                } catch (Throwable th) {
                    th = th;
                }
            } catch (Exception e2) {
                e = e2;
            }
            try {
                bufferedWriter.write(e);
                bufferedWriter.flush();
                zr2.b(bufferedWriter, "Failed to close rollouts state file.");
            } catch (Exception e3) {
                e = e3;
                bufferedWriter2 = bufferedWriter;
                Log.w("FirebaseCrashlytics", "Error serializing rollouts state.", e);
                ys7.f(b);
                zr2.b(bufferedWriter2, "Failed to close rollouts state file.");
            } catch (Throwable th2) {
                th = th2;
                bufferedWriter2 = bufferedWriter;
                zr2.b(bufferedWriter2, "Failed to close rollouts state file.");
                throw th;
            }
        }
    }

    private final void f() {
        e R;
        kvc kvcVar = (kvc) this.b;
        String str = (String) this.c;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.d;
        TLObject tLObject = (TLObject) this.e;
        int i = kvcVar.a;
        ArrayList arrayList = (ArrayList) kvcVar.c.remove(str);
        if (arrayList != null) {
            int i2 = 0;
            if (tL_error != null) {
                String str2 = tL_error.text;
                if (str2 != null && "STARREF_EXPIRED".equals(str2)) {
                    while (i2 < arrayList.size()) {
                        ((cxc) arrayList.get(i2)).a(Long.MAX_VALUE);
                        i2++;
                    }
                    return;
                }
                while (i2 < arrayList.size()) {
                    ((cxc) arrayList.get(i2)).a(null);
                    i2++;
                }
                String str3 = tL_error.text;
                if (str3 != null && str3.contains("FLOOD_WAIT") && (R = LaunchActivity.R()) != null) {
                    bxb.v(null, 2131750605, b61.b0(R), null);
                    return;
                }
                return;
            }
            TLRPC.TL_contacts_resolvedPeer tL_contacts_resolvedPeer = (TLRPC.TL_contacts_resolvedPeer) tLObject;
            cq7.w1(i).p4(tL_contacts_resolvedPeer.users, false);
            cq7.w1(i).i4(tL_contacts_resolvedPeer.chats, false);
            qs7.a0(i).q1(tL_contacts_resolvedPeer.users, tL_contacts_resolvedPeer.chats, false, true);
            long F1 = qh7.F1(tL_contacts_resolvedPeer.peer);
            kvcVar.b.put(str, new jvc(F1));
            while (i2 < arrayList.size()) {
                ((cxc) arrayList.get(i2)).a(Long.valueOf(F1));
                i2++;
            }
        }
    }

    private final void g() {
        dwc dwcVar = (dwc) this.b;
        ef efVar = (ef) this.c;
        TLObject tLObject = (TLObject) this.d;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.e;
        if (!dwcVar.p) {
            return;
        }
        dwcVar.p = false;
        efVar.dismiss();
        String str = null;
        if (!(tLObject instanceof TL_fragment.TL_assignUsernameResultWallet)) {
            b61 b61Var = dwcVar.o;
            if (tL_error != null) {
                str = tL_error.text;
            }
            fwc.j(b61Var, str);
            return;
        }
        TL_fragment.TL_assignUsernameResultWallet tL_assignUsernameResultWallet = (TL_fragment.TL_assignUsernameResultWallet) tLObject;
        String M0 = uo6.M0(2131750404, null);
        fwc.b(dwcVar, null, M0, uo6.a0(null, null, 2131750405, "@" + dwcVar.d, uo6.a0(null, null, 2131749483, c.u(tL_assignUsernameResultWallet.amount, false))), new wbc(dwcVar, tL_assignUsernameResultWallet, (byte) 29));
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bab.run():void");
    }
}
