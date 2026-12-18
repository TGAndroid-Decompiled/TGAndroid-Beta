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
public final class by2 implements wd, Continuation, OnFailureListener, azb, ci3, bwc, bt3, i47, SuccessContinuation, qm9, py, kx2, NativeLifecycleLock.NativeCallable, NativeLifecycleLock.NativeRunnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public by2(y63 y63Var, CancellationSignal cancellationSignal, Executor executor, e63 e63Var) {
        this.a = (byte) 2;
        this.b = cancellationSignal;
        this.c = executor;
        this.d = e63Var;
    }

    @Override
    public final boolean J(View view) {
        return false;
    }

    @Override
    public final void a(long j, long j2) {
        yr3 yr3Var = (yr3) this.c;
        long[] jArr = (long[]) this.d;
        long[] jArr2 = (long[]) DictationAsr.i.get((String) this.b);
        if (jArr2 != null) {
            jArr2[0] = j;
            if (j2 > 0) {
                jArr2[1] = j2;
            }
        }
        if (j2 > 0) {
            if (yr3Var != null) {
                yr3Var.n = Math.min(1.0f, ((float) j) / ((float) j2));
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
        ((wb7) obj).k(((lq) this.b).b, (sb7) this.c, (k57) this.d);
    }

    @Override
    public final uj6 apply(Object obj) {
        byte b = this.a;
        Object obj2 = this.d;
        Object obj3 = this.c;
        Object obj4 = this.b;
        switch (b) {
            case 16:
                w97 w97Var = (w97) obj4;
                Handler handler = w97Var.l;
                ps6 ps6Var = new ps6(w97Var, (v87) obj3, new qs6(w97Var, (bb7) obj2, (w87) obj, (byte) 14));
                lra lraVar = new lra(0);
                String str = ovc.a;
                ?? obj5 = new Object();
                ovc.c0(handler, new hsb(obj5, ps6Var, lraVar, (byte) 19));
                return obj5;
            default:
                w97 w97Var2 = (w97) obj4;
                v87 v87Var = (v87) obj3;
                Handler handler2 = w97Var2.l;
                ps6 ps6Var2 = new ps6(w97Var2, v87Var, new j37(w97Var2, (kb7) obj2, v87Var, (List) obj, (byte) 3));
                lra lraVar2 = new lra(0);
                String str2 = ovc.a;
                ?? obj6 = new Object();
                ovc.c0(handler2, new hsb(obj6, ps6Var2, lraVar2, (byte) 19));
                return obj6;
        }
    }

    @Override
    public final void b(int i, TLObject tLObject) {
        wj3 wj3Var = (wj3) this.b;
        ArrayList arrayList = (ArrayList) this.c;
        ArrayList arrayList2 = (ArrayList) this.d;
        long d = gl3.d(tLObject);
        int size = arrayList.size();
        int i2 = 0;
        for (int i3 = 0; i3 < size; i3++) {
            ep7.s1(wj3Var.a).f0(-wj3Var.S1.id, ((Integer) arrayList.get(i3)).intValue(), d);
        }
        int size2 = arrayList2.size();
        while (i2 < size2) {
            Object obj = arrayList2.get(i2);
            i2++;
            ep7.s1(wj3Var.a).f0(wj3Var.W1, ((Integer) obj).intValue(), d);
        }
    }

    @Override
    public final void c(String str, ArrayList arrayList) {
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
                j24 j24Var = (j24) obj3;
                l47 l47Var = (l47) obj;
                ArrayList arrayList6 = j24Var.h;
                SparseIntArray sparseIntArray = j24Var.H;
                ArrayList arrayList7 = j24Var.n;
                k24 k24Var = j24Var.R;
                ArrayList arrayList8 = j24Var.w;
                HashSet hashSet = j24Var.P;
                ArrayList arrayList9 = j24Var.s;
                if (TextUtils.equals((String) obj2, j24Var.L)) {
                    ArrayList j = m14.j(j24Var.L, null);
                    for (int i5 = 0; i5 < j.size(); i5++) {
                        try {
                            ?? obj4 = new Object();
                            obj4.a = ((k14) j.get(i5)).c.toString();
                            arrayList5.add(obj4);
                        } catch (Exception unused) {
                        }
                    }
                    j24Var.y = 0;
                    arrayList9.clear();
                    arrayList8.clear();
                    sparseIntArray.clear();
                    arrayList7.clear();
                    int i6 = 1;
                    j24Var.y++;
                    arrayList9.add(null);
                    arrayList8.add(0L);
                    if (k24Var.a == 0) {
                        hashSet.clear();
                        for (int i7 = 0; i7 < arrayList5.size(); i7++) {
                            h47 h47Var = (h47) arrayList5.get(i7);
                            String str2 = h47Var.a;
                            if (str2 != null && !str2.startsWith("animated_") && (arrayList4 = (ArrayList) j24Var.d.get(h47Var.a)) != null) {
                                hashSet.addAll(arrayList4);
                            }
                        }
                        arrayList8.addAll(hashSet);
                        for (int i8 = 0; i8 < hashSet.size(); i8++) {
                            arrayList9.add(null);
                        }
                        j24Var.y = hashSet.size() + j24Var.y;
                        i = 0;
                        i2 = 1;
                    } else {
                        HashMap hashMap = l47Var.h0;
                        int i9 = 0;
                        while (i9 < arrayList5.size()) {
                            h47 h47Var2 = (h47) arrayList5.get(i9);
                            int i10 = i4;
                            String str3 = h47Var2.a;
                            if (str3 != null && !str3.startsWith("animated_") && (arrayList3 = (ArrayList) hashMap.get(h47Var2.a)) != null && !arrayList3.isEmpty()) {
                                i3 = i6;
                                for (int i11 = i10; i11 < arrayList3.size(); i11++) {
                                    TLRPC.Document document = (TLRPC.Document) arrayList3.get(i11);
                                    if (document != null && !arrayList9.contains(document)) {
                                        arrayList9.add(document);
                                        j24Var.y++;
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
                        ArrayList arrayList10 = l47Var.w0[i];
                        int i12 = i;
                        while (i12 < arrayList5.size()) {
                            h47 h47Var3 = (h47) arrayList5.get(i12);
                            String str4 = h47Var3.a;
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
                                        String V = ug7.V(arrayList2.get(i14), null, null);
                                        if (V != null && V.contains(h47Var3.a)) {
                                            arrayList9.add(arrayList2.get(i14));
                                            j24Var.y++;
                                        }
                                    }
                                }
                            }
                            i12++;
                            arrayList5 = arrayList;
                        }
                    }
                    String L3 = cm.L3((j24Var.L + "").toLowerCase());
                    for (int i15 = i; i15 < arrayList6.size(); i15++) {
                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) arrayList6.get(i15);
                        if (tL_messages_stickerSet != null && tL_messages_stickerSet.set != null) {
                            String L32 = cm.L3((tL_messages_stickerSet.set.title + "").toLowerCase());
                            if (L32.startsWith(L3) || L32.contains(" ".concat(L3))) {
                                int size = arrayList7.size();
                                arrayList7.add(tL_messages_stickerSet);
                                sparseIntArray.put(j24Var.y, size);
                                arrayList9.add(null);
                                j24Var.y++;
                                arrayList9.addAll(tL_messages_stickerSet.documents);
                                j24Var.y = tL_messages_stickerSet.documents.size() + j24Var.y;
                            }
                        }
                    }
                    int i16 = i2;
                    if (arrayList8.size() <= i16 && arrayList9.size() <= i16) {
                        z = i16;
                    } else {
                        z = i;
                    }
                    j24Var.x = z;
                    if (z != 0) {
                        j24Var.y += i16;
                    } else {
                        j24Var.O += i16;
                    }
                    j24Var.M = j24Var.L;
                    j24Var.f();
                    z14 z14Var = k24Var.b;
                    int i17 = z14.s3;
                    boolean z2 = i;
                    z14Var.G1(z2 ? 1 : 0, z2 ? 1 : 0);
                    k24Var.f.c(z2);
                    k24Var.e.n(z2);
                    return;
                }
                return;
            case 9:
                Runnable runnable = (Runnable) obj;
                i74 i74Var = ((h74) obj3).a;
                if (((String) obj2).equals(i74Var.w)) {
                    i74Var.x = str;
                    i74Var.n.addAll(arrayList5);
                    runnable.run();
                    return;
                }
                return;
            default:
                c84 c84Var = (c84) obj3;
                HashMap hashMap2 = (HashMap) obj2;
                Runnable runnable2 = (Runnable) obj;
                HashMap hashMap3 = c84Var.f;
                if (c84Var.x.Q == c84Var.b) {
                    int size2 = arrayList5.size();
                    while (i4 < size2) {
                        String str5 = ((h47) arrayList5.get(i4)).a;
                        ArrayList arrayList12 = (ArrayList) hashMap2.get(str5);
                        if (arrayList12 != null && !arrayList12.isEmpty() && !hashMap3.containsKey(arrayList12)) {
                            hashMap3.put(arrayList12, str5);
                            c84Var.h.add(arrayList12);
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

    public final boolean d(TLRPC.Message message) {
        p pVar = (p) this.b;
        aw5 aw5Var = (aw5) this.c;
        Activity activity = (Activity) this.d;
        if (ug7.C1(message.peer_id) == pVar.p0.id && (message.action instanceof TLRPC.TL_messageActionPaymentSent)) {
            cm.f3(new j37(pVar, aw5Var, activity, message, (byte) 18));
            return true;
        }
        return false;
    }

    @Override
    public final hp9 e(int i, nkc nkcVar, int[] iArr) {
        ai3 ai3Var = (ai3) this.b;
        String str = (String) this.c;
        String str2 = (String) this.d;
        sz5 p = uz5.p();
        for (int i2 = 0; i2 < nkcVar.a; i2++) {
            p.c(new bi3(i, nkcVar, i2, ai3Var, iArr[i2], str, str2));
        }
        return p.g();
    }

    @Override
    public final void f(float f, float f2, int i, View view) {
        ((rk5) this.b).e1((LaunchActivity) this.c, (bg2) this.d, view, i);
    }

    @Override
    public final Object i() {
        jh3 jh3Var = (jh3) this.b;
        nc0 nc0Var = (nc0) this.c;
        lb0 lb0Var = (lb0) this.d;
        p8a p8aVar = jh3Var.d;
        p8aVar.getClass();
        i29 i29Var = nc0Var.c;
        String str = lb0Var.a;
        String str2 = nc0Var.a;
        String c = qef.c("SQLiteEventStore");
        if (Log.isLoggable(c, 3)) {
            Log.d(c, "Storing event with priority=" + i29Var + ", name=" + str + " for destination " + str2);
        }
        ((Long) p8aVar.c(new xj8(p8aVar, lb0Var, nc0Var, (byte) 8))).getClass();
        jh3Var.a.C(nc0Var, 1, false);
        return null;
    }

    @Override
    public final void onFailure(Exception exc) {
        s35 r35Var;
        CancellationSignal cancellationSignal = (CancellationSignal) this.b;
        Executor executor = (Executor) this.c;
        e63 e63Var = (e63) this.d;
        exc.getClass();
        if (exc instanceof cp) {
            int statusCode = ((cp) exc).getStatusCode();
            if (statusCode == 16) {
                r35Var = new p35(exc.getMessage());
            } else if (o63.b.contains(Integer.valueOf(statusCode))) {
                r35Var = new t35(exc.getMessage());
            } else {
                r35Var = new r35("Get digital credential failed, failure: " + exc, (byte) 2);
            }
        } else {
            r35Var = new r35("Get digital credential failed, failure: " + exc, (byte) 2);
        }
        CredentialProviderPlayServicesImpl.Companion.getClass();
        if (b73.a(cancellationSignal)) {
            return;
        }
        executor.execute(new x63(e63Var, r35Var, (byte) 0));
    }

    @Override
    public final void p(ee eeVar, int i) {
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
                contactsActivity.n0(user, false, str);
                return;
            case 3:
                DataSettingsActivity dataSettingsActivity = (DataSettingsActivity) obj3;
                dataSettingsActivity.getClass();
                hwa.d0 = (String) obj2;
                hwa.x();
                hwa.a = false;
                dataSettingsActivity.A0(dataSettingsActivity.n);
                py5.z().e(new cb3(dataSettingsActivity, (byte) 2));
                ((AlertDialog$Builder) obj).a.M0.run();
                return;
            case 11:
                EditTextBoldCursor editTextBoldCursor2 = (EditTextBoldCursor) obj;
                cm.w1(editTextBoldCursor2);
                ((AlertDialog$Builder) obj2).a.M0.run();
                zl4 zl4Var = ((xl4) obj3).I.c;
                zl4Var.d.title = editTextBoldCursor2.getText().toString();
                zl4Var.p0(true);
                TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite = zl4Var.d;
                if (zl4Var.I != 0) {
                    zl4Var.getConnectionsManager().cancelRequest(zl4Var.I, true);
                    zl4Var.I = 0;
                }
                TL_chatlists.TL_chatlists_editExportedInvite tL_chatlists_editExportedInvite = new TL_chatlists.TL_chatlists_editExportedInvite();
                TL_chatlists.TL_inputChatlistDialogFilter tL_inputChatlistDialogFilter = new TL_chatlists.TL_inputChatlistDialogFilter();
                tL_chatlists_editExportedInvite.chatlist = tL_inputChatlistDialogFilter;
                tL_inputChatlistDialogFilter.filter_id = zl4Var.c.a;
                tL_chatlists_editExportedInvite.slug = zl4Var.l0();
                tL_chatlists_editExportedInvite.revoked = tL_exportedChatlistInvite.revoked;
                tL_chatlists_editExportedInvite.flags |= 2;
                tL_chatlists_editExportedInvite.title = tL_exportedChatlistInvite.title;
                zl4Var.I = zl4Var.getConnectionsManager().sendRequest(tL_chatlists_editExportedInvite, new kl4(zl4Var, (byte) 0));
                yvc yvcVar = zl4Var.y;
                if (yvcVar != null) {
                    yvcVar.a(tL_exportedChatlistInvite);
                    return;
                }
                return;
            case 14:
                EditTextBoldCursor editTextBoldCursor3 = (EditTextBoldCursor) obj;
                cm.w1(editTextBoldCursor3);
                ((sj5) obj3).b.S2.z(editTextBoldCursor3.getText().toString());
                ((AlertDialog$Builder) obj2).a.M0.run();
                return;
            case 15:
                ig6 ig6Var = (ig6) obj3;
                ArrayList arrayList = (ArrayList) obj;
                TLRPC.User user2 = (TLRPC.User) obj2;
                ig6Var.dismiss();
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    TLRPC.Chat chat = (TLRPC.Chat) arrayList.get(i2);
                    ep7.s1(ig6Var.a).b4(chat, false);
                    ep7.s1(ig6Var.a).d0(chat.id, user2);
                }
                return;
            case 19:
                pd7 pd7Var = (pd7) obj3;
                TLRPC.User user3 = (TLRPC.User) obj2;
                ((boolean[]) obj)[0] = true;
                if (user3 != null) {
                    ep7.s1(pd7Var.f).c4.edit().putBoolean("inlinegeo_" + user3.id, true).commit();
                    pd7Var.G();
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
        d40 d40Var = (d40) this.d;
        String str2 = (String) obj;
        kt4 c = FirebaseMessaging.c(firebaseMessaging.b);
        aq4 aq4Var = firebaseMessaging.a;
        aq4Var.a();
        if ("[DEFAULT]".equals(aq4Var.b)) {
            d = "";
        } else {
            d = aq4Var.d();
        }
        String a = firebaseMessaging.i.a();
        synchronized (c) {
            String b = d40.b(System.currentTimeMillis(), str2, a);
            if (b != null) {
                SharedPreferences.Editor edit = c.a.edit();
                edit.putString(d + "|T|" + str + "|*", b);
                edit.commit();
            }
        }
        if (firebaseMessaging.d.r() || d40Var == null || !str2.equals((String) d40Var.b)) {
            aq4 aq4Var2 = firebaseMessaging.a;
            aq4Var2.a();
            String str3 = aq4Var2.b;
            if ("[DEFAULT]".equals(str3)) {
                if (Log.isLoggable("FirebaseMessaging", 3)) {
                    StringBuilder sb = new StringBuilder("Invoking onNewToken for app: ");
                    aq4Var2.a();
                    sb.append(str3);
                    Log.d("FirebaseMessaging", sb.toString());
                }
                boolean r = firebaseMessaging.d.r();
                Intent intent = new Intent();
                intent.putExtra("token", str2);
                if (r) {
                    intent.setAction("com.google.firebase.messaging.FCM_REGISTERED");
                } else {
                    intent.setAction("com.google.firebase.messaging.NEW_TOKEN");
                }
                new o97(firebaseMessaging.b, (byte) 1).P(intent);
            }
        }
        return Tasks.forResult(str2);
    }

    public by2(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    public by2(Object obj, Object obj2, Object obj3, boolean z, byte b) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.c = obj3;
    }

    @Override
    public final void y(View view, float f, float f2) {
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
