package defpackage;

import android.content.Context;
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
import org.telegram.messenger.video.VideoAds;
import org.telegram.messenger.voip.VoIPPreNotificationService;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_phone;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.TwoStepVerificationActivity;
public final class qza implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;

    public qza(zrb zrbVar, qd qdVar, TLObject tLObject, TLRPC.TL_error tL_error) {
        this.a = (byte) 11;
        this.b = zrbVar;
        this.e = qdVar;
        this.d = tLObject;
        this.c = tL_error;
    }

    private final void a() {
        dbc dbcVar = (dbc) this.b;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
        TLObject tLObject = (TLObject) this.d;
        TLRPC.TL_textWithEntities tL_textWithEntities = (TLRPC.TL_textWithEntities) this.e;
        nac nacVar = dbcVar.u1;
        cbc cbcVar = dbcVar.D1;
        dbcVar.h1 = null;
        if (tL_error != null && "TRANSLATIONS_DISABLED_ALT".equalsIgnoreCase(tL_error.text)) {
            dbcVar.P0();
            return;
        }
        if (tLObject instanceof TLRPC.TL_messages_translateResult) {
            TLRPC.TL_messages_translateResult tL_messages_translateResult = (TLRPC.TL_messages_translateResult) tLObject;
            if (!tL_messages_translateResult.result.isEmpty() && tL_messages_translateResult.result.get(0) != null && tL_messages_translateResult.result.get(0).text != null) {
                dbcVar.K1 = false;
                TLRPC.TL_textWithEntities H0 = dbc.H0(tL_textWithEntities, tL_messages_translateResult.result.get(0));
                SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(H0.text);
                e97.b(valueOf, H0.entities, false, true, false, false, 0);
                dbcVar.v1.setText(dbcVar.I0(valueOf));
                cbcVar.D(nacVar);
                return;
            }
        }
        if (dbcVar.K1) {
            dbcVar.dismiss();
            rt7.e().k(rt7.U4, 1, ag6.M0(2131743542, null));
            return;
        }
        wub.y(null, 2131743542, new c41((FrameLayout) dbcVar.b, dbcVar.H0), null);
        yac yacVar = dbcVar.s1.e;
        String str = dbcVar.r1;
        dbcVar.q1 = str;
        yacVar.setText(dbc.F0(str, null, null));
        cbcVar.D(nacVar);
    }

    private final void b() {
        ncc nccVar = (ncc) this.b;
        e97 e97Var = (e97) this.c;
        u21 u21Var = (u21) this.d;
        e97Var.k.originalLanguage = "und";
        nccVar.getMessagesStorage().a2(u21Var.a, e97Var.k);
        nccVar.M.remove(u21Var);
        ((qq2) this.e).a("und");
    }

    private final void c() {
        ncc nccVar = (ncc) this.b;
        TL_stories.StoryItem storyItem = (TL_stories.StoryItem) this.c;
        storyItem.detectedLng = (String) this.d;
        nccVar.getMessagesController().O1().k.h(storyItem.dialogId, storyItem);
        nccVar.K.remove((lcc) this.e);
    }

    private final void d() {
        ((TwoStepVerificationActivity) this.b).o0((byte[]) this.c, (TLObject) this.d, (byte[]) this.e);
    }

    private final void e() {
        String G;
        efc efcVar = (efc) this.b;
        String str = (String) this.e;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
        if (((TLObject) this.d) instanceof TLRPC.TL_boolTrue) {
            efcVar.l0(new q0c(efcVar, str, (byte) 15));
        } else if (tL_error != null && !tL_error.text.startsWith("CODE_INVALID")) {
            if (tL_error.text.startsWith("FLOOD_WAIT")) {
                int intValue = Utilities.z(tL_error.text).intValue();
                if (intValue < 60) {
                    G = ag6.G(intValue, "Seconds", new Object[0]);
                } else {
                    G = ag6.G(intValue / 60, "Minutes", new Object[0]);
                }
                efcVar.L0(ag6.M0(2131743527, null), ag6.a0("FloodWaitTime", null, 2131750638, G));
                return;
            }
            efcVar.L0(ag6.M0(2131743527, null), tL_error.text);
        } else {
            efcVar.D0();
        }
    }

    private final void f() {
        kgc kgcVar = (kgc) this.b;
        HashSet hashSet = (HashSet) this.d;
        ArrayList arrayList = (ArrayList) this.e;
        int i = kgcVar.a;
        kh7.s1(i).k4((ArrayList) this.c, true);
        ArrayList arrayList2 = kgcVar.b;
        boolean isEmpty = arrayList2.isEmpty();
        int i2 = 0;
        while (i2 < arrayList2.size()) {
            jgc jgcVar = (jgc) arrayList2.get(i2);
            if (jgcVar == null || jgcVar.a() <= 0 || hashSet.contains(Long.valueOf(jgcVar.b))) {
                arrayList2.remove(i2);
                i2--;
            }
            i2++;
        }
        arrayList2.addAll(arrayList);
        boolean isEmpty2 = arrayList2.isEmpty();
        kgcVar.c = true;
        kgcVar.d = false;
        if (isEmpty != isEmpty2) {
            rt7.f(i).k(rt7.g3, new Object[0]);
        }
        kgcVar.e();
        if (kgcVar.e) {
            kgcVar.e = false;
            kgcVar.d();
        }
    }

    private final void g() {
        String e;
        BufferedWriter bufferedWriter;
        os2 os2Var = (os2) this.b;
        String str = (String) this.c;
        Map map = (Map) this.d;
        List list = (List) this.e;
        hk7 hk7Var = (hk7) os2Var.a;
        AtomicMarkableReference atomicMarkableReference = (AtomicMarkableReference) os2Var.h;
        if (((String) atomicMarkableReference.getReference()) != null) {
            hk7Var.i(str, (String) atomicMarkableReference.getReference());
        }
        if (!map.isEmpty()) {
            hk7Var.h(str, map, false);
        }
        if (!list.isEmpty()) {
            File b = hk7Var.a.b(str, "rollouts-state");
            if (list.isEmpty()) {
                hk7.g(b, "Rollout state is empty for session: " + str);
                return;
            }
            BufferedWriter bufferedWriter2 = null;
            try {
                try {
                    e = hk7.e(list);
                    bufferedWriter = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(b), hk7.b));
                } catch (Throwable th) {
                    th = th;
                }
            } catch (Exception e2) {
                e = e2;
            }
            try {
                bufferedWriter.write(e);
                bufferedWriter.flush();
                zo2.b(bufferedWriter, "Failed to close rollouts state file.");
            } catch (Exception e3) {
                e = e3;
                bufferedWriter2 = bufferedWriter;
                Log.w("FirebaseCrashlytics", "Error serializing rollouts state.", e);
                hk7.f(b);
                zo2.b(bufferedWriter2, "Failed to close rollouts state file.");
            } catch (Throwable th2) {
                th = th2;
                bufferedWriter2 = bufferedWriter;
                zo2.b(bufferedWriter2, "Failed to close rollouts state file.");
                throw th;
            }
        }
    }

    private final void h() {
        e Q;
        ajc ajcVar = (ajc) this.b;
        String str = (String) this.e;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
        TLObject tLObject = (TLObject) this.d;
        int i = ajcVar.a;
        ArrayList arrayList = (ArrayList) ajcVar.c.remove(str);
        if (arrayList != null) {
            int i2 = 0;
            if (tL_error != null) {
                String str2 = tL_error.text;
                if (str2 != null && "STARREF_EXPIRED".equals(str2)) {
                    while (i2 < arrayList.size()) {
                        ((fkc) arrayList.get(i2)).a(Long.MAX_VALUE);
                        i2++;
                    }
                    return;
                }
                while (i2 < arrayList.size()) {
                    ((fkc) arrayList.get(i2)).a(null);
                    i2++;
                }
                String str3 = tL_error.text;
                if (str3 != null && str3.contains("FLOOD_WAIT") && (Q = LaunchActivity.Q()) != null) {
                    wub.y(null, 2131750639, c41.b0(Q), null);
                    return;
                }
                return;
            }
            TLRPC.TL_contacts_resolvedPeer tL_contacts_resolvedPeer = (TLRPC.TL_contacts_resolvedPeer) tLObject;
            kh7.s1(i).k4(tL_contacts_resolvedPeer.users, false);
            kh7.s1(i).d4(tL_contacts_resolvedPeer.chats, false);
            ak7.a0(i).o1(tL_contacts_resolvedPeer.users, tL_contacts_resolvedPeer.chats, false, true);
            long C1 = e97.C1(tL_contacts_resolvedPeer.peer);
            ajcVar.b.put(str, new zic(C1));
            while (i2 < arrayList.size()) {
                ((fkc) arrayList.get(i2)).a(Long.valueOf(C1));
                i2++;
            }
        }
    }

    private final void i() {
        ((VideoAds) this.b).lambda$show$14((Context) this.c, (TLRPC.TL_sponsoredMessage) this.d, (ny5) this.e);
    }

    private final void j() {
        VoIPPreNotificationService.lambda$acknowledge$2((TLObject) this.d, (TLRPC.TL_error) this.c, (Context) this.b, (Runnable) this.e);
    }

    private final void k() {
        ((VoIPService) this.b).lambda$startGroupCheckShortpoll$66((TLRPC.TL_error) this.c, (TLObject) this.d, (TL_phone.checkGroupCall) this.e);
    }

    private final void l() {
        ((VoIPService) this.b).lambda$startConferenceGroupCall$34((TLObject) this.d, (k5) this.e, (TLRPC.TL_error) this.c);
    }

    private final void m() {
        ((VoIPService) this.b).lambda$startOutgoingCall$9((TLRPC.TL_error) this.c, (TLObject) this.d, (byte[]) this.e);
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qza.run():void");
    }

    public qza(ajc ajcVar, String str, TLRPC.TL_error tL_error, TLObject tLObject) {
        this.a = (byte) 23;
        this.b = ajcVar;
        this.e = str;
        this.c = tL_error;
        this.d = tLObject;
    }

    public qza(Context context, Runnable runnable, TLObject tLObject, TLRPC.TL_error tL_error) {
        this.a = (byte) 25;
        this.d = tLObject;
        this.c = tL_error;
        this.b = context;
        this.e = runnable;
    }

    public qza(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }

    public qza(Object obj, TLObject tLObject, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.d = tLObject;
        this.c = obj2;
        this.e = obj3;
    }

    public qza(Object obj, TLObject tLObject, Object obj2, TLRPC.TL_error tL_error, byte b) {
        this.a = b;
        this.b = obj;
        this.d = tLObject;
        this.e = obj2;
        this.c = tL_error;
    }

    public qza(TLObject tLObject, jvb jvbVar, kvb kvbVar, TLRPC.TL_theme tL_theme) {
        this.a = (byte) 12;
        this.d = tLObject;
        this.b = jvbVar;
        this.c = kvbVar;
        this.e = tL_theme;
    }
}
