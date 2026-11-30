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
public final class cwa implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;

    public cwa(lob lobVar, id idVar, TLObject tLObject, TLRPC.TL_error tL_error) {
        this.a = (byte) 11;
        this.b = lobVar;
        this.e = idVar;
        this.d = tLObject;
        this.c = tL_error;
    }

    private final void a() {
        p7c p7cVar = (p7c) this.b;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
        TLObject tLObject = (TLObject) this.d;
        TLRPC.TL_textWithEntities tL_textWithEntities = (TLRPC.TL_textWithEntities) this.e;
        z6c z6cVar = p7cVar.y1;
        o7c o7cVar = p7cVar.H1;
        p7cVar.l1 = null;
        if (tL_error != null && "TRANSLATIONS_DISABLED_ALT".equalsIgnoreCase(tL_error.text)) {
            p7cVar.U0();
            return;
        }
        if (tLObject instanceof TLRPC.TL_messages_translateResult) {
            TLRPC.TL_messages_translateResult tL_messages_translateResult = (TLRPC.TL_messages_translateResult) tLObject;
            if (!tL_messages_translateResult.result.isEmpty() && tL_messages_translateResult.result.get(0) != null && tL_messages_translateResult.result.get(0).text != null) {
                p7cVar.O1 = false;
                TLRPC.TL_textWithEntities M0 = p7c.M0(tL_textWithEntities, tL_messages_translateResult.result.get(0));
                SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(M0.text);
                a77.b(valueOf, M0.entities, false, true, false, false, 0);
                p7cVar.z1.setText(p7cVar.N0(valueOf));
                o7cVar.D(z6cVar);
                return;
            }
        }
        if (p7cVar.O1) {
            p7cVar.dismiss();
            lq7.e().k(lq7.S4, 1, xd6.M0(2131743593, null));
            return;
        }
        irb.y(null, 2131743593, new e31((FrameLayout) p7cVar.b, p7cVar.J0), null);
        k7c k7cVar = p7cVar.w1.e;
        String str = p7cVar.v1;
        p7cVar.u1 = str;
        k7cVar.setText(p7c.K0(str, null, null));
        o7cVar.D(z6cVar);
    }

    private final void b() {
        y8c y8cVar = (y8c) this.b;
        a77 a77Var = (a77) this.c;
        w11 w11Var = (w11) this.d;
        a77Var.k.originalLanguage = "und";
        y8cVar.getMessagesStorage().Z1(w11Var.a, a77Var.k);
        y8cVar.L.remove(w11Var);
        ((jp2) this.e).a("und");
    }

    private final void c() {
        y8c y8cVar = (y8c) this.b;
        TL_stories.StoryItem storyItem = (TL_stories.StoryItem) this.c;
        storyItem.detectedLng = (String) this.d;
        y8cVar.getMessagesController().O1().k.h(storyItem.dialogId, storyItem);
        y8cVar.J.remove((w8c) this.e);
    }

    private final void d() {
        ((TwoStepVerificationActivity) this.b).n0((byte[]) this.c, (TLObject) this.d, (byte[]) this.e);
    }

    private final void e() {
        String G;
        nbc nbcVar = (nbc) this.b;
        String str = (String) this.e;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
        if (((TLObject) this.d) instanceof TLRPC.TL_boolTrue) {
            nbcVar.k0(new sac(nbcVar, str, (byte) 3));
        } else if (tL_error != null && !tL_error.text.startsWith("CODE_INVALID")) {
            if (tL_error.text.startsWith("FLOOD_WAIT")) {
                int intValue = Utilities.z(tL_error.text).intValue();
                if (intValue < 60) {
                    G = xd6.G(intValue, "Seconds", new Object[0]);
                } else {
                    G = xd6.G(intValue / 60, "Minutes", new Object[0]);
                }
                nbcVar.K0(xd6.M0(2131743578, null), xd6.a0("FloodWaitTime", null, 2131750638, G));
                return;
            }
            nbcVar.K0(xd6.M0(2131743578, null), tL_error.text);
        } else {
            nbcVar.C0();
        }
    }

    private final void f() {
        tcc tccVar = (tcc) this.b;
        HashSet hashSet = (HashSet) this.d;
        ArrayList arrayList = (ArrayList) this.e;
        int i = tccVar.a;
        ef7.s1(i).j4((ArrayList) this.c, true);
        ArrayList arrayList2 = tccVar.b;
        boolean isEmpty = arrayList2.isEmpty();
        int i2 = 0;
        while (i2 < arrayList2.size()) {
            scc sccVar = (scc) arrayList2.get(i2);
            if (sccVar == null || sccVar.a() <= 0 || hashSet.contains(Long.valueOf(sccVar.b))) {
                arrayList2.remove(i2);
                i2--;
            }
            i2++;
        }
        arrayList2.addAll(arrayList);
        boolean isEmpty2 = arrayList2.isEmpty();
        tccVar.c = true;
        tccVar.d = false;
        if (isEmpty != isEmpty2) {
            lq7.f(i).k(lq7.e3, new Object[0]);
        }
        tccVar.e();
        if (tccVar.e) {
            tccVar.e = false;
            tccVar.d();
        }
    }

    private final void g() {
        String e;
        BufferedWriter bufferedWriter;
        hr2 hr2Var = (hr2) this.b;
        String str = (String) this.c;
        Map map = (Map) this.d;
        List list = (List) this.e;
        bi7 bi7Var = (bi7) hr2Var.a;
        AtomicMarkableReference atomicMarkableReference = (AtomicMarkableReference) hr2Var.h;
        if (((String) atomicMarkableReference.getReference()) != null) {
            bi7Var.i(str, (String) atomicMarkableReference.getReference());
        }
        if (!map.isEmpty()) {
            bi7Var.h(str, map, false);
        }
        if (!list.isEmpty()) {
            File b = bi7Var.a.b(str, "rollouts-state");
            if (list.isEmpty()) {
                bi7.g(b, "Rollout state is empty for session: " + str);
                return;
            }
            BufferedWriter bufferedWriter2 = null;
            try {
                try {
                    e = bi7.e(list);
                    bufferedWriter = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(b), bi7.b));
                } catch (Throwable th) {
                    th = th;
                }
            } catch (Exception e2) {
                e = e2;
            }
            try {
                bufferedWriter.write(e);
                bufferedWriter.flush();
                tn2.b(bufferedWriter, "Failed to close rollouts state file.");
            } catch (Exception e3) {
                e = e3;
                bufferedWriter2 = bufferedWriter;
                Log.w("FirebaseCrashlytics", "Error serializing rollouts state.", e);
                bi7.f(b);
                tn2.b(bufferedWriter2, "Failed to close rollouts state file.");
            } catch (Throwable th2) {
                th = th2;
                bufferedWriter2 = bufferedWriter;
                tn2.b(bufferedWriter2, "Failed to close rollouts state file.");
                throw th;
            }
        }
    }

    private final void h() {
        e Q;
        ifc ifcVar = (ifc) this.b;
        String str = (String) this.e;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
        TLObject tLObject = (TLObject) this.d;
        int i = ifcVar.a;
        ArrayList arrayList = (ArrayList) ifcVar.c.remove(str);
        if (arrayList != null) {
            int i2 = 0;
            if (tL_error != null) {
                String str2 = tL_error.text;
                if (str2 != null && "STARREF_EXPIRED".equals(str2)) {
                    while (i2 < arrayList.size()) {
                        ((ngc) arrayList.get(i2)).a(Long.MAX_VALUE);
                        i2++;
                    }
                    return;
                }
                while (i2 < arrayList.size()) {
                    ((ngc) arrayList.get(i2)).a(null);
                    i2++;
                }
                String str3 = tL_error.text;
                if (str3 != null && str3.contains("FLOOD_WAIT") && (Q = LaunchActivity.Q()) != null) {
                    irb.y(null, 2131750639, e31.b0(Q), null);
                    return;
                }
                return;
            }
            TLRPC.TL_contacts_resolvedPeer tL_contacts_resolvedPeer = (TLRPC.TL_contacts_resolvedPeer) tLObject;
            ef7.s1(i).j4(tL_contacts_resolvedPeer.users, false);
            ef7.s1(i).c4(tL_contacts_resolvedPeer.chats, false);
            uh7.a0(i).n1(tL_contacts_resolvedPeer.users, tL_contacts_resolvedPeer.chats, false, true);
            long B1 = a77.B1(tL_contacts_resolvedPeer.peer);
            ifcVar.b.put(str, new hfc(B1));
            while (i2 < arrayList.size()) {
                ((ngc) arrayList.get(i2)).a(Long.valueOf(B1));
                i2++;
            }
        }
    }

    private final void i() {
        ((VideoAds) this.b).lambda$show$14((Context) this.c, (TLRPC.TL_sponsoredMessage) this.d, (jw5) this.e);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cwa.run():void");
    }

    public cwa(ifc ifcVar, String str, TLRPC.TL_error tL_error, TLObject tLObject) {
        this.a = (byte) 23;
        this.b = ifcVar;
        this.e = str;
        this.c = tL_error;
        this.d = tLObject;
    }

    public cwa(Context context, Runnable runnable, TLObject tLObject, TLRPC.TL_error tL_error) {
        this.a = (byte) 25;
        this.d = tLObject;
        this.c = tL_error;
        this.b = context;
        this.e = runnable;
    }

    public cwa(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }

    public cwa(Object obj, TLObject tLObject, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.d = tLObject;
        this.c = obj2;
        this.e = obj3;
    }

    public cwa(Object obj, TLObject tLObject, Object obj2, TLRPC.TL_error tL_error, byte b) {
        this.a = b;
        this.b = obj;
        this.d = tLObject;
        this.e = obj2;
        this.c = tL_error;
    }

    public cwa(TLObject tLObject, vrb vrbVar, wrb wrbVar, TLRPC.TL_theme tL_theme) {
        this.a = (byte) 12;
        this.d = tLObject;
        this.b = vrbVar;
        this.c = wrbVar;
        this.e = tL_theme;
    }
}
