package defpackage;

import android.app.Activity;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.CancellationSignal;
import android.os.Handler;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import android.util.SparseIntArray;
import android.view.View;
import androidx.credentials.playservices.CredentialProviderPlayServicesImpl;
import com.google.android.gms.tasks.CancellationTokenSource;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.SuccessContinuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.messaging.FirebaseMessaging;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_chatlists;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.ContactsActivity;
import org.telegram.ui.DataSettingsActivity;
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.NotificationsCustomSettingsActivity;
import org.telegram.ui.NotificationsSettingsActivity;
import org.telegram.ui.p;
import org.webrtc.AddIceObserver;
import org.webrtc.DataChannel;
import org.webrtc.IceCandidate;
import org.webrtc.MediaStreamTrack;
import org.webrtc.NativeLifecycleLock;
import org.webrtc.PeerConnection;
import org.webrtc.RTCStatsCollectorCallback;
import org.webrtc.RtpReceiver;
import org.webrtc.RtpSender;
import org.webrtc.RtpTransceiver;
import org.webrtc.StatsObserver;
public final class gw2 implements td, Continuation, OnFailureListener, job, of3, pkc, vp3, vw6, SuccessContinuation, rd9, fy, ov2, NativeLifecycleLock.NativeCallable, NativeLifecycleLock.NativeRunnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public gw2(d53 d53Var, CancellationSignal cancellationSignal, Executor executor, j43 j43Var) {
        this.a = (byte) 2;
        this.b = cancellationSignal;
        this.c = executor;
        this.d = j43Var;
    }

    @Override
    public final void a(long j, long j2) {
        so3 so3Var = (so3) this.c;
        long[] jArr = (long[]) this.d;
        long[] jArr2 = (long[]) DictationAsr.i.get((String) this.b);
        if (jArr2 != null) {
            jArr2[0] = j;
            if (j2 > 0) {
                jArr2[1] = j2;
            }
        }
        if (j2 > 0) {
            if (so3Var != null) {
                so3Var.n = Math.min(1.0f, ((float) j) / ((float) j2));
            }
            long elapsedRealtime = SystemClock.elapsedRealtime();
            if (elapsedRealtime - jArr[0] > 100) {
                jArr[0] = elapsedRealtime;
                DictationAsr.p();
            }
        }
    }

    @Override
    public final void accept(Object obj) {
        ((n47) obj).k(((cq) this.b).b, (j47) this.c, (xx6) this.d);
    }

    @Override
    public final lc6 apply(Object obj) {
        byte b = this.a;
        Object obj2 = this.d;
        Object obj3 = this.c;
        Object obj4 = this.b;
        switch (b) {
            case 16:
                m27 m27Var = (m27) obj4;
                Handler handler = m27Var.l;
                qq6 qq6Var = new qq6(m27Var, (l17) obj3, new ql6(m27Var, (s37) obj2, (m17) obj, (byte) 12));
                lha lhaVar = new lha(0);
                String str = dkc.a;
                ?? obj5 = new Object();
                dkc.X(handler, new oyb((Object) obj5, qq6Var, lhaVar, (byte) 11));
                return obj5;
            default:
                m27 m27Var2 = (m27) obj4;
                l17 l17Var = (l17) obj3;
                Handler handler2 = m27Var2.l;
                qq6 qq6Var2 = new qq6(m27Var2, l17Var, new c37(m27Var2, (b47) obj2, l17Var, (List) obj, (byte) 1));
                lha lhaVar2 = new lha(0);
                String str2 = dkc.a;
                ?? obj6 = new Object();
                dkc.X(handler2, new oyb((Object) obj6, qq6Var2, lhaVar2, (byte) 11));
                return obj6;
        }
    }

    @Override
    public final void b(String str, ArrayList arrayList) {
        int i;
        int i2;
        ArrayList<TLRPC.Document> arrayList2;
        int i3;
        ArrayList arrayList3;
        boolean z;
        ArrayList arrayList4;
        ArrayList arrayList5 = arrayList;
        byte b = this.a;
        int i4 = 0;
        Object obj = this.d;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 8:
                wy3 wy3Var = (wy3) obj3;
                yw6 yw6Var = (yw6) obj;
                ArrayList arrayList6 = wy3Var.h;
                SparseIntArray sparseIntArray = wy3Var.E;
                ArrayList arrayList7 = wy3Var.n;
                xy3 xy3Var = wy3Var.O;
                ArrayList arrayList8 = wy3Var.w;
                HashSet hashSet = wy3Var.M;
                ArrayList arrayList9 = wy3Var.s;
                if (TextUtils.equals((String) obj2, wy3Var.I)) {
                    ArrayList j = yx3.j(wy3Var.I, null);
                    for (int i5 = 0; i5 < j.size(); i5++) {
                        try {
                            ?? obj4 = new Object();
                            obj4.a = ((wx3) j.get(i5)).c.toString();
                            arrayList5.add(obj4);
                        } catch (Exception unused) {
                        }
                    }
                    wy3Var.y = 0;
                    arrayList9.clear();
                    arrayList8.clear();
                    sparseIntArray.clear();
                    arrayList7.clear();
                    int i6 = 1;
                    wy3Var.y++;
                    arrayList9.add(null);
                    arrayList8.add(0L);
                    if (xy3Var.a == 0) {
                        hashSet.clear();
                        for (int i7 = 0; i7 < arrayList5.size(); i7++) {
                            uw6 uw6Var = (uw6) arrayList5.get(i7);
                            String str2 = uw6Var.a;
                            if (str2 != null && !str2.startsWith("animated_") && (arrayList4 = (ArrayList) wy3Var.d.get(uw6Var.a)) != null) {
                                hashSet.addAll(arrayList4);
                            }
                        }
                        arrayList8.addAll(hashSet);
                        for (int i8 = 0; i8 < hashSet.size(); i8++) {
                            arrayList9.add(null);
                        }
                        wy3Var.y = hashSet.size() + wy3Var.y;
                        i = 0;
                        i2 = 1;
                    } else {
                        HashMap hashMap = yw6Var.e0;
                        int i9 = 0;
                        while (i9 < arrayList5.size()) {
                            uw6 uw6Var2 = (uw6) arrayList5.get(i9);
                            int i10 = i4;
                            String str3 = uw6Var2.a;
                            if (str3 != null && !str3.startsWith("animated_") && (arrayList3 = (ArrayList) hashMap.get(uw6Var2.a)) != null && !arrayList3.isEmpty()) {
                                i3 = i6;
                                for (int i11 = i10; i11 < arrayList3.size(); i11++) {
                                    TLRPC.Document document = (TLRPC.Document) arrayList3.get(i11);
                                    if (document != null && !arrayList9.contains(document)) {
                                        arrayList9.add(document);
                                        wy3Var.y++;
                                    }
                                }
                            } else {
                                i3 = i6;
                            }
                            i9++;
                            i6 = i3;
                            i4 = i10;
                        }
                        i = i4;
                        i2 = i6;
                        ArrayList arrayList10 = yw6Var.t0[i];
                        int i12 = i;
                        while (i12 < arrayList5.size()) {
                            uw6 uw6Var3 = (uw6) arrayList5.get(i12);
                            String str4 = uw6Var3.a;
                            if (str4 != null && !str4.startsWith("animated_")) {
                                for (int i13 = i; i13 < arrayList10.size(); i13++) {
                                    TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) arrayList10.get(i13);
                                    if (stickerSetCovered instanceof TLRPC.TL_stickerSetFullCovered) {
                                        arrayList2 = ((TLRPC.TL_stickerSetFullCovered) stickerSetCovered).documents;
                                    } else if (!stickerSetCovered.covers.isEmpty()) {
                                        arrayList2 = stickerSetCovered.covers;
                                    } else if (stickerSetCovered.cover != null) {
                                        ArrayList<TLRPC.Document> arrayList11 = new ArrayList<>();
                                        arrayList11.add(stickerSetCovered.cover);
                                        arrayList2 = arrayList11;
                                    }
                                    for (int i14 = i; i14 < arrayList2.size(); i14++) {
                                        String V = k97.V(arrayList2.get(i14), null, null);
                                        if (V != null && V.contains(uw6Var3.a)) {
                                            arrayList9.add(arrayList2.get(i14));
                                            wy3Var.y++;
                                        }
                                    }
                                }
                            }
                            i12++;
                            arrayList5 = arrayList;
                        }
                    }
                    String K3 = ul.K3((wy3Var.I + "").toLowerCase());
                    for (int i15 = i; i15 < arrayList6.size(); i15++) {
                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) arrayList6.get(i15);
                        if (tL_messages_stickerSet != null && tL_messages_stickerSet.set != null) {
                            String K32 = ul.K3((tL_messages_stickerSet.set.title + "").toLowerCase());
                            if (K32.startsWith(K3) || K32.contains(" ".concat(K3))) {
                                int size = arrayList7.size();
                                arrayList7.add(tL_messages_stickerSet);
                                sparseIntArray.put(wy3Var.y, size);
                                arrayList9.add(null);
                                wy3Var.y++;
                                arrayList9.addAll(tL_messages_stickerSet.documents);
                                wy3Var.y = tL_messages_stickerSet.documents.size() + wy3Var.y;
                            }
                        }
                    }
                    int i16 = i2;
                    if (arrayList8.size() <= i16 && arrayList9.size() <= i16) {
                        z = i16;
                    } else {
                        z = i;
                    }
                    wy3Var.x = z;
                    if (z != 0) {
                        wy3Var.y += i16;
                    } else {
                        wy3Var.L += i16;
                    }
                    wy3Var.J = wy3Var.I;
                    wy3Var.f();
                    ny3 ny3Var = xy3Var.b;
                    int i17 = ny3.r3;
                    boolean z2 = i;
                    ny3Var.G1(z2 ? 1 : 0, z2 ? 1 : 0);
                    xy3Var.f.c(z2);
                    xy3Var.e.n(z2);
                    return;
                }
                return;
            case 9:
                Runnable runnable = (Runnable) obj;
                w34 w34Var = ((v34) obj3).a;
                if (((String) obj2).equals(w34Var.w)) {
                    w34Var.x = str;
                    w34Var.n.addAll(arrayList5);
                    runnable.run();
                    return;
                }
                return;
            default:
                q44 q44Var = (q44) obj3;
                HashMap hashMap2 = (HashMap) obj2;
                Runnable runnable2 = (Runnable) obj;
                HashMap hashMap3 = q44Var.f;
                if (q44Var.x.N == q44Var.b) {
                    int size2 = arrayList5.size();
                    while (i4 < size2) {
                        String str5 = ((uw6) arrayList5.get(i4)).a;
                        ArrayList arrayList12 = (ArrayList) hashMap2.get(str5);
                        if (arrayList12 != null && !arrayList12.isEmpty() && !hashMap3.containsKey(arrayList12)) {
                            hashMap3.put(arrayList12, str5);
                            q44Var.h.add(arrayList12);
                        }
                        i4++;
                    }
                    runnable2.run();
                    return;
                }
                return;
        }
    }

    @Override
    public final void c(float f, float f2, int i, View view) {
        ((td5) this.b).e1((LaunchActivity) this.c, (qe2) this.d, view, i);
    }

    @Override
    public final Object call() {
        DataChannel lambda$createDataChannel$3;
        RtpTransceiver lambda$addTransceiver$29;
        Boolean lambda$getStats$32;
        RtpSender lambda$addTrack$25;
        RtpTransceiver lambda$addTransceiver$30;
        byte b = this.a;
        Object obj = this.d;
        Object obj2 = this.c;
        PeerConnection peerConnection = (PeerConnection) this.b;
        switch (b) {
            case 22:
                lambda$createDataChannel$3 = peerConnection.lambda$createDataChannel$3((String) obj2, (DataChannel.Init) obj);
                return lambda$createDataChannel$3;
            case 23:
            case 24:
            case 27:
            default:
                lambda$addTransceiver$30 = peerConnection.lambda$addTransceiver$30((MediaStreamTrack.MediaType) obj2, (RtpTransceiver.RtpTransceiverInit) obj);
                return lambda$addTransceiver$30;
            case 25:
                lambda$addTransceiver$29 = peerConnection.lambda$addTransceiver$29((MediaStreamTrack) obj2, (RtpTransceiver.RtpTransceiverInit) obj);
                return lambda$addTransceiver$29;
            case 26:
                lambda$getStats$32 = peerConnection.lambda$getStats$32((MediaStreamTrack) obj2, (StatsObserver) obj);
                return lambda$getStats$32;
            case 28:
                lambda$addTrack$25 = peerConnection.lambda$addTrack$25((MediaStreamTrack) obj2, (List) obj);
                return lambda$addTrack$25;
        }
    }

    @Override
    public final void d(int i, TLObject tLObject) {
        rg3 rg3Var = (rg3) this.b;
        ArrayList arrayList = (ArrayList) this.c;
        ArrayList arrayList2 = (ArrayList) this.d;
        long d = ai3.d(tLObject);
        int size = arrayList.size();
        int i2 = 0;
        for (int i3 = 0; i3 < size; i3++) {
            qh7.s1(rg3Var.a).f0(-rg3Var.P1.id, ((Integer) arrayList.get(i3)).intValue(), d);
        }
        int size2 = arrayList2.size();
        while (i2 < size2) {
            Object obj = arrayList2.get(i2);
            i2++;
            qh7.s1(rg3Var.a).f0(rg3Var.T1, ((Integer) obj).intValue(), d);
        }
    }

    public final boolean e(TLRPC.Message message) {
        p pVar = (p) this.b;
        fp5 fp5Var = (fp5) this.c;
        Activity activity = (Activity) this.d;
        if (k97.C1(message.peer_id) == pVar.m0.id && (message.action instanceof TLRPC.TL_messageActionPaymentSent)) {
            ul.e3(new c37(pVar, fp5Var, activity, message, (byte) 16));
            return true;
        }
        return false;
    }

    @Override
    public final Object f() {
        we3 we3Var = (we3) this.b;
        wb0 wb0Var = (wb0) this.c;
        ua0 ua0Var = (ua0) this.d;
        fz9 fz9Var = we3Var.d;
        fz9Var.getClass();
        mt8 mt8Var = wb0Var.c;
        String str = ua0Var.a;
        String str2 = wb0Var.a;
        String c = f1f.c("SQLiteEventStore");
        if (Log.isLoggable(c, 3)) {
            Log.d(c, "Storing event with priority=" + mt8Var + ", name=" + str + " for destination " + str2);
        }
        ((Long) fz9Var.c(new db8(fz9Var, ua0Var, wb0Var, (byte) 8))).getClass();
        we3Var.a.E(wb0Var, 1, false);
        return null;
    }

    @Override
    public final ig9 i(int i, l9c l9cVar, int[] iArr) {
        mf3 mf3Var = (mf3) this.b;
        String str = (String) this.c;
        String str2 = (String) this.d;
        vs5 p = ys5.p();
        for (int i2 = 0; i2 < l9cVar.a; i2++) {
            p.c(new nf3(i, l9cVar, i2, mf3Var, iArr[i2], str, str2));
        }
        return p.f();
    }

    @Override
    public final boolean o0(View view) {
        return false;
    }

    @Override
    public final void onFailure(Exception exc) {
        wy4 vy4Var;
        CancellationSignal cancellationSignal = (CancellationSignal) this.b;
        Executor executor = (Executor) this.c;
        j43 j43Var = (j43) this.d;
        exc.getClass();
        if (exc instanceof to) {
            int statusCode = ((to) exc).getStatusCode();
            if (statusCode == 16) {
                vy4Var = new ty4(exc.getMessage());
            } else if (s43.b.contains(Integer.valueOf(statusCode))) {
                vy4Var = new xy4(exc.getMessage());
            } else {
                vy4Var = new vy4("Get digital credential failed, failure: " + exc, (byte) 2);
            }
        } else {
            vy4Var = new vy4("Get digital credential failed, failure: " + exc, (byte) 2);
        }
        CredentialProviderPlayServicesImpl.Companion.getClass();
        if (g53.a(cancellationSignal)) {
            return;
        }
        executor.execute(new c53(j43Var, vy4Var, (byte) 0));
    }

    @Override
    public final void r(wd wdVar, int i) {
        String str;
        byte b = this.a;
        Object obj = this.d;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                ContactsActivity contactsActivity = (ContactsActivity) obj3;
                TLRPC.User user = (TLRPC.User) obj2;
                EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) obj;
                if (editTextBoldCursor != null) {
                    str = editTextBoldCursor.getText().toString();
                } else {
                    str = "0";
                }
                contactsActivity.g0(user, false, str);
                return;
            case 3:
                DataSettingsActivity dataSettingsActivity = (DataSettingsActivity) obj3;
                dataSettingsActivity.getClass();
                fma.d0 = (String) obj2;
                fma.x();
                fma.a = false;
                dataSettingsActivity.s0(dataSettingsActivity.n);
                rr5.z().e(new f93(dataSettingsActivity, (byte) 2));
                ((AlertDialog$Builder) obj).a.J0.run();
                return;
            case 11:
                EditTextBoldCursor editTextBoldCursor2 = (EditTextBoldCursor) obj;
                ul.v1(editTextBoldCursor2);
                ((AlertDialog$Builder) obj2).a.J0.run();
                rh4 rh4Var = ((ph4) obj3).F.c;
                rh4Var.d.title = editTextBoldCursor2.getText().toString();
                rh4Var.i0(true);
                TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite = rh4Var.d;
                if (rh4Var.F != 0) {
                    rh4Var.getConnectionsManager().cancelRequest(rh4Var.F, true);
                    rh4Var.F = 0;
                }
                TL_chatlists.TL_chatlists_editExportedInvite tL_chatlists_editExportedInvite = new TL_chatlists.TL_chatlists_editExportedInvite();
                TL_chatlists.TL_inputChatlistDialogFilter tL_inputChatlistDialogFilter = new TL_chatlists.TL_inputChatlistDialogFilter();
                tL_chatlists_editExportedInvite.chatlist = tL_inputChatlistDialogFilter;
                tL_inputChatlistDialogFilter.filter_id = rh4Var.c.a;
                tL_chatlists_editExportedInvite.slug = rh4Var.e0();
                tL_chatlists_editExportedInvite.revoked = tL_exportedChatlistInvite.revoked;
                tL_chatlists_editExportedInvite.flags |= 2;
                tL_chatlists_editExportedInvite.title = tL_exportedChatlistInvite.title;
                rh4Var.F = rh4Var.getConnectionsManager().sendRequest(tL_chatlists_editExportedInvite, new ch4(rh4Var, (byte) 0));
                mkc mkcVar = rh4Var.y;
                if (mkcVar != null) {
                    mkcVar.a(tL_exportedChatlistInvite);
                    return;
                }
                return;
            case 14:
                EditTextBoldCursor editTextBoldCursor3 = (EditTextBoldCursor) obj;
                ul.v1(editTextBoldCursor3);
                ((uc5) obj3).b.P2.z(editTextBoldCursor3.getText().toString());
                ((AlertDialog$Builder) obj2).a.J0.run();
                return;
            case 15:
                z86 z86Var = (z86) obj3;
                ArrayList arrayList = (ArrayList) obj;
                TLRPC.User user2 = (TLRPC.User) obj2;
                z86Var.dismiss();
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    TLRPC.Chat chat = (TLRPC.Chat) arrayList.get(i2);
                    qh7.s1(z86Var.a).b4(chat, false);
                    qh7.s1(z86Var.a).d0(chat.id, user2);
                }
                return;
            case 19:
                g67 g67Var = (g67) obj3;
                TLRPC.User user3 = (TLRPC.User) obj2;
                ((boolean[]) obj)[0] = true;
                if (user3 != null) {
                    qh7.s1(g67Var.f).Z3.edit().putBoolean("inlinegeo_" + user3.id, true).commit();
                    g67Var.G();
                    return;
                }
                return;
            default:
                NotificationsSettingsActivity notificationsSettingsActivity = (NotificationsSettingsActivity) obj3;
                notificationsSettingsActivity.getClass();
                notificationsSettingsActivity.presentFragment(new NotificationsCustomSettingsActivity(-1, (ArrayList) obj2, (ArrayList) obj, false));
                return;
        }
    }

    @Override
    public final void run() {
        byte b = this.a;
        Object obj = this.d;
        Object obj2 = this.c;
        PeerConnection peerConnection = (PeerConnection) this.b;
        switch (b) {
            case 23:
                peerConnection.lambda$getStats$37((RtpReceiver) obj2, (RTCStatsCollectorCallback) obj);
                return;
            case 24:
                peerConnection.lambda$getStats$35((RtpSender) obj2, (RTCStatsCollectorCallback) obj);
                return;
            default:
                peerConnection.lambda$addIceCandidate$14((IceCandidate) obj2, (AddIceObserver) obj);
                return;
        }
    }

    @Override
    public final Task then(Object obj) {
        String d;
        FirebaseMessaging firebaseMessaging = (FirebaseMessaging) this.b;
        String str = (String) this.c;
        p30 p30Var = (p30) this.d;
        String str2 = (String) obj;
        n59 c = FirebaseMessaging.c(firebaseMessaging.b);
        ol4 ol4Var = firebaseMessaging.a;
        ol4Var.a();
        if ("[DEFAULT]".equals(ol4Var.b)) {
            d = "";
        } else {
            d = ol4Var.d();
        }
        String a = firebaseMessaging.i.a();
        synchronized (c) {
            String b = p30.b(System.currentTimeMillis(), str2, a);
            if (b != null) {
                SharedPreferences.Editor edit = ((SharedPreferences) c.b).edit();
                edit.putString(d + "|T|" + str + "|*", b);
                edit.commit();
            }
        }
        if (firebaseMessaging.d.s() || p30Var == null || !str2.equals((String) p30Var.b)) {
            ol4 ol4Var2 = firebaseMessaging.a;
            ol4Var2.a();
            String str3 = ol4Var2.b;
            if ("[DEFAULT]".equals(str3)) {
                if (Log.isLoggable("FirebaseMessaging", 3)) {
                    StringBuilder sb = new StringBuilder("Invoking onNewToken for app: ");
                    ol4Var2.a();
                    sb.append(str3);
                    Log.d("FirebaseMessaging", sb.toString());
                }
                boolean s = firebaseMessaging.d.s();
                Intent intent = new Intent();
                intent.putExtra("token", str2);
                if (s) {
                    intent.setAction("com.google.firebase.messaging.FCM_REGISTERED");
                } else {
                    intent.setAction("com.google.firebase.messaging.NEW_TOKEN");
                }
                new e27(firebaseMessaging.b, (byte) 1).N(intent);
            }
        }
        return Tasks.forResult(str2);
    }

    public gw2(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    public gw2(Object obj, Object obj2, Object obj3, boolean z, byte b) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.c = obj3;
    }

    @Override
    public final void Q(View view, float f, float f2) {
    }

    @Override
    public final Object then(Task task) {
        TaskCompletionSource taskCompletionSource = (TaskCompletionSource) this.b;
        AtomicBoolean atomicBoolean = (AtomicBoolean) this.c;
        CancellationTokenSource cancellationTokenSource = (CancellationTokenSource) this.d;
        if (task.isSuccessful()) {
            taskCompletionSource.trySetResult(task.getResult());
        } else if (task.getException() != null) {
            taskCompletionSource.trySetException(task.getException());
        } else if (atomicBoolean.getAndSet(true)) {
            cancellationTokenSource.cancel();
        }
        return Tasks.forResult(null);
    }
}
