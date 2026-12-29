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
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.Wallet.c;
public final class p1b implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;

    public p1b(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }

    private final void a() {
        TLObject tLObject = (TLObject) this.c;
        String str = (String) this.d;
        ze zeVar = (ze) this.e;
        cwe cweVar = ((yve) this.b).a;
        if (tLObject != null) {
            y1d y1dVar = (y1d) tLObject;
            for (int i = 0; i < y1dVar.updates.size(); i++) {
                if (y1dVar.updates.get(i) instanceof nyc) {
                    nyc nycVar = (nyc) y1dVar.updates.get(i);
                    aec aecVar = new aec();
                    aecVar.title = str;
                    TLRPC.TL_messageService tL_messageService = new TLRPC.TL_messageService();
                    tL_messageService.action = aecVar;
                    tL_messageService.peer_id = cweVar.getMessagesController().C1(cweVar.a);
                    tL_messageService.dialog_id = cweVar.a;
                    tL_messageService.id = nycVar.id;
                    tL_messageService.date = (int) (System.currentTimeMillis() / 1000);
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(new dc7(cwe.k0(cweVar), tL_messageService, false, false));
                    bxb O0 = cweVar.getMessagesController().O0(Long.valueOf(-cweVar.a));
                    TLRPC.TL_forumTopic tL_forumTopic = new TLRPC.TL_forumTopic();
                    tL_forumTopic.id = nycVar.id;
                    long j = cweVar.b;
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
                    tL_forumTopic.from_id = cweVar.getMessagesController().C1(cweVar.getUserConfig().n);
                    tL_forumTopic.notify_settings = new TLObject();
                    tL_forumTopic.icon_color = cweVar.I;
                    yv1 yv1Var = cweVar.H;
                    if (yv1Var != null) {
                        yv1Var.rb();
                        yv1Var.vb();
                        yv1Var.cc(arrayList, O0, tL_messageService.id, 1, 1, tL_forumTopic);
                        yv1Var.c = true;
                        yv1Var.X6();
                        yv1Var.Rd(true);
                        yv1Var.t1.n(true);
                        yv1Var.Xd();
                        yv1Var.k2.setCurrentTopic(yv1Var.b());
                        yv1Var.Ud(true);
                        yv1Var.hd(true);
                        yv1Var.M7(true);
                        yv1Var.N4(true, true);
                        yv1Var.kb();
                        cweVar.getMessagesController().m4.r(cweVar.a, tL_forumTopic, true);
                        cweVar.finishFragment();
                    } else {
                        Bundle bundle = new Bundle();
                        bundle.putLong("chat_id", -cweVar.a);
                        bundle.putInt("message_id", 1);
                        bundle.putInt("unread_count", 0);
                        bundle.putBoolean("historyPreloaded", false);
                        yv1 yv1Var2 = new yv1(bundle);
                        yv1Var2.cc(arrayList, O0, tL_messageService.id, 1, 1, tL_forumTopic);
                        yv1Var2.c = true;
                        cweVar.getMessagesController().m4.r(cweVar.a, tL_forumTopic, true);
                        cweVar.presentFragment(yv1Var2);
                    }
                }
            }
        }
        zeVar.dismiss();
    }

    private final void b() {
        h2f h2fVar = (h2f) this.b;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
        TLObject tLObject = (TLObject) this.d;
        TLRPC.TL_textWithEntities tL_textWithEntities = (TLRPC.TL_textWithEntities) this.e;
        sn8 sn8Var = h2fVar.x1;
        g2f g2fVar = h2fVar.G1;
        h2fVar.k1 = null;
        if (tL_error != null && "TRANSLATIONS_DISABLED_ALT".equalsIgnoreCase(tL_error.text)) {
            h2fVar.V0();
            return;
        }
        if (tLObject instanceof chd) {
            chd chdVar = (chd) tLObject;
            if (!chdVar.result.isEmpty() && chdVar.result.get(0) != null && chdVar.result.get(0).text != null) {
                h2fVar.N1 = false;
                TLRPC.TL_textWithEntities L0 = h2f.L0(tL_textWithEntities, chdVar.result.get(0));
                SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(L0.text);
                dc7.b(valueOf, L0.entities, false, true, false, false, 0);
                h2fVar.y1.setText(h2fVar.M0(valueOf));
                h2fVar.S0();
                g2fVar.D(sn8Var);
                return;
            }
        }
        if (h2fVar.N1) {
            h2fVar.dismiss();
            ex7.e().k(ex7.Y4, 1, fj6.M0(2131743361, null));
            return;
        }
        mob.w(null, 2131743361, new v41((FrameLayout) h2fVar.b, h2fVar.K0), null);
        a2f a2fVar = h2fVar.v1.f;
        String str = h2fVar.u1;
        h2fVar.t1 = str;
        a2fVar.setText(h2f.H0(str, null, null));
        h2fVar.S0();
        g2fVar.D(sn8Var);
    }

    private final void c() {
        String G;
        i6f i6fVar = (i6f) this.b;
        String str = (String) this.d;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.e;
        if (mob.d(psb.boolTrue, (TLObject) this.c)) {
            i6fVar.l0(new lne(i6fVar, str, (byte) 23));
        } else if (tL_error != null && !tL_error.text.startsWith("CODE_INVALID")) {
            if (tL_error.text.startsWith("FLOOD_WAIT")) {
                int intValue = Utilities.A(tL_error.text).intValue();
                if (intValue < 60) {
                    G = fj6.G(intValue, "Seconds", new Object[0]);
                } else {
                    G = fj6.G(intValue / 60, "Minutes", new Object[0]);
                }
                i6fVar.O0(fj6.M0(2131743346, null), fj6.a0("FloodWaitTime", null, 2131750604, G));
                return;
            }
            i6fVar.O0(fj6.M0(2131743346, null), tL_error.text);
        } else {
            i6fVar.G0();
        }
    }

    private final void d() {
        o7f o7fVar = (o7f) this.b;
        HashSet hashSet = (HashSet) this.d;
        ArrayList arrayList = (ArrayList) this.e;
        int i = o7fVar.a;
        mk7.w1(i).o4((ArrayList) this.c, true);
        ArrayList arrayList2 = o7fVar.b;
        boolean isEmpty = arrayList2.isEmpty();
        int i2 = 0;
        while (i2 < arrayList2.size()) {
            n7f n7fVar = (n7f) arrayList2.get(i2);
            if (n7fVar == null || n7fVar.a() <= 0 || hashSet.contains(Long.valueOf(n7fVar.b))) {
                arrayList2.remove(i2);
                i2--;
            }
            i2++;
        }
        arrayList2.addAll(arrayList);
        boolean isEmpty2 = arrayList2.isEmpty();
        o7fVar.c = true;
        o7fVar.d = false;
        if (isEmpty != isEmpty2) {
            ex7.f(i).k(ex7.g3, new Object[0]);
        }
        o7fVar.e();
        if (o7fVar.e) {
            o7fVar.e = false;
            o7fVar.d();
        }
    }

    private final void e() {
        String e;
        BufferedWriter bufferedWriter;
        bi4 bi4Var = (bi4) this.b;
        String str = (String) this.c;
        Map map = (Map) this.d;
        List list = (List) this.e;
        kn7 kn7Var = (kn7) bi4Var.b;
        AtomicMarkableReference atomicMarkableReference = (AtomicMarkableReference) bi4Var.h;
        if (((String) atomicMarkableReference.getReference()) != null) {
            kn7Var.i(str, (String) atomicMarkableReference.getReference());
        }
        if (!map.isEmpty()) {
            kn7Var.h(str, map, false);
        }
        if (!list.isEmpty()) {
            File b = kn7Var.a.b(str, "rollouts-state");
            if (list.isEmpty()) {
                kn7.g(b, "Rollout state is empty for session: " + str);
                return;
            }
            BufferedWriter bufferedWriter2 = null;
            try {
                try {
                    e = kn7.e(list);
                    bufferedWriter = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(b), kn7.b));
                } catch (Throwable th) {
                    th = th;
                }
            } catch (Exception e2) {
                e = e2;
            }
            try {
                bufferedWriter.write(e);
                bufferedWriter.flush();
                fp2.b(bufferedWriter, "Failed to close rollouts state file.");
            } catch (Exception e3) {
                e = e3;
                bufferedWriter2 = bufferedWriter;
                Log.w("FirebaseCrashlytics", "Error serializing rollouts state.", e);
                kn7.f(b);
                fp2.b(bufferedWriter2, "Failed to close rollouts state file.");
            } catch (Throwable th2) {
                th = th2;
                bufferedWriter2 = bufferedWriter;
                fp2.b(bufferedWriter2, "Failed to close rollouts state file.");
                throw th;
            }
        }
    }

    private final void f() {
        e R;
        eaf eafVar = (eaf) this.b;
        String str = (String) this.c;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.d;
        TLObject tLObject = (TLObject) this.e;
        int i = eafVar.a;
        ArrayList arrayList = (ArrayList) eafVar.c.remove(str);
        if (arrayList != null) {
            int i2 = 0;
            if (tL_error != null) {
                String str2 = tL_error.text;
                if (str2 != null && "STARREF_EXPIRED".equals(str2)) {
                    while (i2 < arrayList.size()) {
                        ((ubf) arrayList.get(i2)).a(Long.MAX_VALUE);
                        i2++;
                    }
                    return;
                }
                while (i2 < arrayList.size()) {
                    ((ubf) arrayList.get(i2)).a(null);
                    i2++;
                }
                String str3 = tL_error.text;
                if (str3 != null && str3.contains("FLOOD_WAIT") && (R = LaunchActivity.R()) != null) {
                    mob.w(null, 2131750605, v41.b0(R), null);
                    return;
                }
                return;
            }
            fad fadVar = (fad) tLObject;
            mk7.w1(i).o4(fadVar.users, false);
            mk7.w1(i).h4(fadVar.chats, false);
            cn7.c0(i).s1(fadVar.users, fadVar.chats, false, true);
            long G1 = dc7.G1(fadVar.peer);
            eafVar.b.put(str, new daf(G1));
            while (i2 < arrayList.size()) {
                ((ubf) arrayList.get(i2)).a(Long.valueOf(G1));
                i2++;
            }
        }
    }

    private final void g() {
        waf wafVar = (waf) this.b;
        ze zeVar = (ze) this.c;
        TLObject tLObject = (TLObject) this.d;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.e;
        if (!wafVar.p) {
            return;
        }
        wafVar.p = false;
        zeVar.dismiss();
        String str = null;
        if (!(tLObject instanceof cbd)) {
            v41 v41Var = wafVar.o;
            if (tL_error != null) {
                str = tL_error.text;
            }
            yaf.j(v41Var, str);
            return;
        }
        cbd cbdVar = (cbd) tLObject;
        String M0 = fj6.M0(2131750404, null);
        yaf.b(wafVar, null, M0, fj6.a0(null, null, 2131750405, "@" + wafVar.d, fj6.a0(null, null, 2131749483, c.u(cbdVar.amount, false))), new jaf(wafVar, cbdVar, (byte) 4));
    }

    private final void h() {
        bgf bgfVar = (bgf) this.b;
        String[] strArr = (String[]) this.c;
        String str = (String) this.d;
        uhb uhbVar = (uhb) this.e;
        if (bgfVar.i != strArr) {
            return;
        }
        bgfVar.j = null;
        bgfVar.c();
        bgf.i(str);
        if (bgfVar.b == uhbVar) {
            bgfVar.a(false);
        }
        bgfVar.a.a();
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.p1b.run():void");
    }
}
