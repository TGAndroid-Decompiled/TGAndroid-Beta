package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.util.Log;
import android.util.LruCache;
import android.widget.FrameLayout;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileOutputStream;
import java.io.OutputStreamWriter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicMarkableReference;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.video.VideoAds;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.Wallet.c;
public final class cva implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;

    public cva(yq yqVar, String str, jxb jxbVar, TLObject tLObject) {
        this.a = (byte) 25;
        this.b = yqVar;
        this.e = str;
        this.d = jxbVar;
        this.c = tLObject;
    }

    private final void a() {
        TLObject tLObject = (TLObject) this.c;
        String str = (String) this.e;
        bf bfVar = (bf) this.d;
        y4f y4fVar = (y4f) ((u4f) this.b).b;
        if (tLObject != null) {
            g8d g8dVar = (g8d) tLObject;
            for (int i = 0; i < g8dVar.updates.size(); i++) {
                if (g8dVar.updates.get(i) instanceof v4d) {
                    v4d v4dVar = (v4d) g8dVar.updates.get(i);
                    gac gacVar = new gac();
                    gacVar.title = str;
                    fac facVar = new fac();
                    facVar.action = gacVar;
                    facVar.peer_id = y4fVar.getMessagesController().C1(y4fVar.a);
                    facVar.dialog_id = y4fVar.a;
                    facVar.id = v4dVar.id;
                    facVar.date = (int) (System.currentTimeMillis() / 1000);
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(new z77(y4f.j0(y4fVar), facVar, false, false));
                    iqb O0 = y4fVar.getMessagesController().O0(Long.valueOf(-y4fVar.a));
                    ?? tLObject2 = new TLObject();
                    tLObject2.id = v4dVar.id;
                    long j = y4fVar.b;
                    if (j != 0) {
                        tLObject2.icon_emoji_id = j;
                        tLObject2.flags |= 1;
                    }
                    tLObject2.my = true;
                    tLObject2.flags |= 2;
                    tLObject2.topicStartMessage = facVar;
                    tLObject2.title = str;
                    tLObject2.top_message = facVar.id;
                    tLObject2.topMessage = facVar;
                    tLObject2.from_id = y4fVar.getMessagesController().C1(y4fVar.getUserConfig().n);
                    tLObject2.notify_settings = new TLObject();
                    tLObject2.icon_color = y4fVar.I;
                    wu1 wu1Var = y4fVar.H;
                    if (wu1Var != 0) {
                        wu1Var.rb();
                        wu1Var.vb();
                        wu1Var.cc(arrayList, O0, facVar.id, 1, 1, tLObject2);
                        wu1Var.c = true;
                        wu1Var.X6();
                        wu1Var.Rd(true);
                        wu1Var.t1.n(true);
                        wu1Var.Xd();
                        wu1Var.k2.setCurrentTopic(wu1Var.b());
                        wu1Var.Ud(true);
                        wu1Var.hd(true);
                        wu1Var.M7(true);
                        wu1Var.N4(true, true);
                        wu1Var.kb();
                        y4fVar.getMessagesController().m4.r(y4fVar.a, tLObject2, true);
                        y4fVar.finishFragment();
                    } else {
                        Bundle bundle = new Bundle();
                        bundle.putLong("chat_id", -y4fVar.a);
                        bundle.putInt("message_id", 1);
                        bundle.putInt("unread_count", 0);
                        bundle.putBoolean("historyPreloaded", false);
                        wu1 wu1Var2 = new wu1(bundle);
                        wu1Var2.cc(arrayList, O0, facVar.id, 1, 1, tLObject2);
                        wu1Var2.c = true;
                        y4fVar.getMessagesController().m4.r(y4fVar.a, tLObject2, true);
                        y4fVar.presentFragment(wu1Var2);
                    }
                }
            }
        }
        bfVar.dismiss();
    }

    private final void b() {
        paf pafVar = (paf) this.b;
        jxb jxbVar = (jxb) this.d;
        TLObject tLObject = (TLObject) this.c;
        TLRPC.TL_textWithEntities tL_textWithEntities = (TLRPC.TL_textWithEntities) this.e;
        yi8 yi8Var = pafVar.x1;
        oaf oafVar = pafVar.G1;
        pafVar.k1 = null;
        if (jxbVar != null && "TRANSLATIONS_DISABLED_ALT".equalsIgnoreCase(jxbVar.text)) {
            pafVar.V0();
            return;
        }
        if (tLObject instanceof qpd) {
            qpd qpdVar = (qpd) tLObject;
            if (!qpdVar.result.isEmpty() && qpdVar.result.get(0) != null && qpdVar.result.get(0).text != null) {
                pafVar.N1 = false;
                TLRPC.TL_textWithEntities L0 = paf.L0(tL_textWithEntities, qpdVar.result.get(0));
                SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(L0.text);
                z77.b(valueOf, L0.entities, false, true, false, false, 0);
                pafVar.y1.setText(pafVar.M0(valueOf));
                pafVar.S0();
                oafVar.D(yi8Var);
                return;
            }
        }
        if (pafVar.N1) {
            pafVar.dismiss();
            ws7.e().k(ws7.Y4, 1, rf6.M0(2131743359, null));
            return;
        }
        loa.v(null, 2131743359, new j41((FrameLayout) pafVar.b, pafVar.K0), null);
        iaf iafVar = pafVar.v1.f;
        String str = pafVar.u1;
        pafVar.t1 = str;
        iafVar.setText(paf.H0(str, null, null));
        pafVar.S0();
        oafVar.D(yi8Var);
    }

    private final void c() {
        String G;
        nef nefVar = (nef) this.b;
        String str = (String) this.e;
        jxb jxbVar = (jxb) this.d;
        if (loa.d(flb.boolTrue, (TLObject) this.c)) {
            nefVar.k0(new mwe(nefVar, str, (byte) 23));
        } else if (jxbVar != null && !jxbVar.text.startsWith("CODE_INVALID")) {
            if (jxbVar.text.startsWith("FLOOD_WAIT")) {
                int intValue = Utilities.A(jxbVar.text).intValue();
                if (intValue < 60) {
                    G = rf6.G(intValue, "Seconds", new Object[0]);
                } else {
                    G = rf6.G(intValue / 60, "Minutes", new Object[0]);
                }
                nefVar.O0(rf6.M0(2131743344, null), rf6.a0("FloodWaitTime", null, 2131750604, G));
                return;
            }
            nefVar.O0(rf6.M0(2131743344, null), jxbVar.text);
        } else {
            nefVar.F0();
        }
    }

    private final void d() {
        tff tffVar = (tff) this.b;
        HashSet hashSet = (HashSet) this.d;
        ArrayList arrayList = (ArrayList) this.e;
        int i = tffVar.a;
        gg7.w1(i).o4((ArrayList) this.c, true);
        ArrayList arrayList2 = tffVar.b;
        boolean isEmpty = arrayList2.isEmpty();
        int i2 = 0;
        while (i2 < arrayList2.size()) {
            sff sffVar = (sff) arrayList2.get(i2);
            if (sffVar == null || sffVar.a() <= 0 || hashSet.contains(Long.valueOf(sffVar.b))) {
                arrayList2.remove(i2);
                i2--;
            }
            i2++;
        }
        arrayList2.addAll(arrayList);
        boolean isEmpty2 = arrayList2.isEmpty();
        tffVar.c = true;
        tffVar.d = false;
        if (isEmpty != isEmpty2) {
            ws7.f(i).k(ws7.g3, new Object[0]);
        }
        tffVar.e();
        if (tffVar.e) {
            tffVar.e = false;
            tffVar.d();
        }
    }

    private final void e() {
        String e;
        BufferedWriter bufferedWriter;
        xf4 xf4Var = (xf4) this.b;
        String str = (String) this.e;
        Map map = (Map) this.c;
        List list = (List) this.d;
        ej7 ej7Var = (ej7) xf4Var.b;
        AtomicMarkableReference atomicMarkableReference = (AtomicMarkableReference) xf4Var.h;
        if (((String) atomicMarkableReference.getReference()) != null) {
            ej7Var.i(str, (String) atomicMarkableReference.getReference());
        }
        if (!map.isEmpty()) {
            ej7Var.h(str, map, false);
        }
        if (!list.isEmpty()) {
            File b = ej7Var.a.b(str, "rollouts-state");
            if (list.isEmpty()) {
                ej7.g(b, "Rollout state is empty for session: " + str);
                return;
            }
            BufferedWriter bufferedWriter2 = null;
            try {
                try {
                    e = ej7.e(list);
                    bufferedWriter = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(b), ej7.b));
                } catch (Throwable th) {
                    th = th;
                }
            } catch (Exception e2) {
                e = e2;
            }
            try {
                bufferedWriter.write(e);
                bufferedWriter.flush();
                rn2.b(bufferedWriter, "Failed to close rollouts state file.");
            } catch (Exception e3) {
                e = e3;
                bufferedWriter2 = bufferedWriter;
                Log.w("FirebaseCrashlytics", "Error serializing rollouts state.", e);
                ej7.f(b);
                rn2.b(bufferedWriter2, "Failed to close rollouts state file.");
            } catch (Throwable th2) {
                th = th2;
                bufferedWriter2 = bufferedWriter;
                rn2.b(bufferedWriter2, "Failed to close rollouts state file.");
                throw th;
            }
        }
    }

    private final void f() {
        e R;
        yq yqVar = (yq) this.b;
        String str = (String) this.e;
        jxb jxbVar = (jxb) this.d;
        TLObject tLObject = (TLObject) this.c;
        int i = yqVar.b;
        ArrayList arrayList = (ArrayList) ((HashMap) yqVar.d).remove(str);
        if (arrayList != null) {
            int i2 = 0;
            if (jxbVar != null) {
                String str2 = jxbVar.text;
                if (str2 != null && "STARREF_EXPIRED".equals(str2)) {
                    while (i2 < arrayList.size()) {
                        ((yjf) arrayList.get(i2)).a(Long.MAX_VALUE);
                        i2++;
                    }
                    return;
                }
                while (i2 < arrayList.size()) {
                    ((yjf) arrayList.get(i2)).a(null);
                    i2++;
                }
                String str3 = jxbVar.text;
                if (str3 != null && str3.contains("FLOOD_WAIT") && (R = LaunchActivity.R()) != null) {
                    loa.v(null, 2131750605, j41.b0(R), null);
                    return;
                }
                return;
            }
            hid hidVar = (hid) tLObject;
            gg7.w1(i).o4(hidVar.users, false);
            gg7.w1(i).h4(hidVar.chats, false);
            wi7.c0(i).s1(hidVar.users, hidVar.chats, false, true);
            long G1 = z77.G1(hidVar.peer);
            ((LruCache) yqVar.c).put(str, new hif(G1));
            while (i2 < arrayList.size()) {
                ((yjf) arrayList.get(i2)).a(Long.valueOf(G1));
                i2++;
            }
        }
    }

    private final void g() {
        zif zifVar = (zif) this.b;
        bf bfVar = (bf) this.d;
        TLObject tLObject = (TLObject) this.c;
        jxb jxbVar = (jxb) this.e;
        if (!zifVar.p) {
            return;
        }
        zifVar.p = false;
        bfVar.dismiss();
        String str = null;
        if (!(tLObject instanceof fjd)) {
            j41 j41Var = zifVar.o;
            if (jxbVar != null) {
                str = jxbVar.text;
            }
            bjf.j(j41Var, str);
            return;
        }
        fjd fjdVar = (fjd) tLObject;
        String M0 = rf6.M0(2131750404, null);
        bjf.b(zifVar, null, M0, rf6.a0(null, null, 2131750405, "@" + zifVar.d, rf6.a0(null, null, 2131749483, c.u(fjdVar.amount, false))), new nif(zifVar, fjdVar, (byte) 4));
    }

    private final void h() {
        ((VideoAds) this.b).lambda$show$14((Context) this.c, (cwc) this.d, (wx5) this.e);
    }

    private final void i() {
        dof dofVar = (dof) this.b;
        String[] strArr = (String[]) this.c;
        String str = (String) this.e;
        qab qabVar = (qab) this.d;
        if (dofVar.i != strArr) {
            return;
        }
        dofVar.j = null;
        dofVar.c();
        dof.i(str);
        if (dofVar.b == qabVar) {
            dofVar.a(false);
        }
        dofVar.a.a();
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cva.run():void");
    }

    public cva(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }

    public cva(Object obj, Object obj2, String str, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.e = str;
        this.d = obj3;
    }

    public cva(Object obj, Object obj2, TLObject tLObject, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.c = tLObject;
        this.e = obj3;
    }

    public cva(Object obj, String str, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.e = str;
        this.c = obj2;
        this.d = obj3;
    }

    public cva(TLObject tLObject, Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = tLObject;
        this.b = obj;
        this.d = obj2;
        this.e = obj3;
    }
}
