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
import org.telegram.tlgen.TLMethod_chatlists_editExportedInvite;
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
public final class cz2 implements we, Continuation, OnFailureListener, vzb, fj3, fxc, gu3, f57, SuccessContinuation, jn9, pz, ly2, NativeLifecycleLock.NativeCallable, NativeLifecycleLock.NativeRunnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public cz2(a83 a83Var, CancellationSignal cancellationSignal, Executor executor, g73 g73Var) {
        this.a = (byte) 2;
        this.b = cancellationSignal;
        this.c = executor;
        this.d = g73Var;
    }

    @Override
    public final boolean G(View view) {
        return false;
    }

    @Override
    public final void a(long j, long j2) {
        dt3 dt3Var = (dt3) this.c;
        long[] jArr = (long[]) this.d;
        long[] jArr2 = (long[]) DictationAsr.i.get((String) this.b);
        if (jArr2 != null) {
            jArr2[0] = j;
            if (j2 > 0) {
                jArr2[1] = j2;
            }
        }
        if (j2 > 0) {
            if (dt3Var != null) {
                dt3Var.n = Math.min(1.0f, ((float) j) / ((float) j2));
            }
            long elapsedRealtime = SystemClock.elapsedRealtime();
            if (elapsedRealtime - jArr[0] > 100) {
                jArr[0] = elapsedRealtime;
                DictationAsr.v();
            }
        }
    }

    @Override
    public final void accept(Object obj) {
        ((uc7) obj).k(((lr) this.b).b, (qc7) this.c, (h67) this.d);
    }

    @Override
    public final bl6 apply(Object obj) {
        byte b = this.a;
        Object obj2 = this.d;
        Object obj3 = this.c;
        Object obj4 = this.b;
        switch (b) {
            case 16:
                ta7 ta7Var = (ta7) obj4;
                Handler handler = ta7Var.l;
                ht6 ht6Var = new ht6(ta7Var, (s97) obj3, new vt6(ta7Var, (zb7) obj2, (t97) obj, (byte) 17));
                csa csaVar = new csa(0);
                String str = swc.a;
                ?? obj5 = new Object();
                swc.c0(handler, new gob(obj5, ht6Var, csaVar, (byte) 24));
                return obj5;
            default:
                ta7 ta7Var2 = (ta7) obj4;
                s97 s97Var = (s97) obj3;
                Handler handler2 = ta7Var2.l;
                ht6 ht6Var2 = new ht6(ta7Var2, s97Var, new jb7(ta7Var2, (ic7) obj2, s97Var, (List) obj, (byte) 1));
                csa csaVar2 = new csa(0);
                String str2 = swc.a;
                ?? obj6 = new Object();
                swc.c0(handler2, new gob(obj6, ht6Var2, csaVar2, (byte) 24));
                return obj6;
        }
    }

    @Override
    public final void b(int i, TLObject tLObject) {
        zk3 zk3Var = (zk3) this.b;
        ArrayList arrayList = (ArrayList) this.c;
        ArrayList arrayList2 = (ArrayList) this.d;
        long d = im3.d(tLObject);
        int size = arrayList.size();
        int i2 = 0;
        for (int i3 = 0; i3 < size; i3++) {
            cq7.w1(zk3Var.a).g0(-zk3Var.S1.id, ((Integer) arrayList.get(i3)).intValue(), d);
        }
        int size2 = arrayList2.size();
        while (i2 < size2) {
            Object obj = arrayList2.get(i2);
            i2++;
            cq7.w1(zk3Var.a).g0(zk3Var.W1, ((Integer) obj).intValue(), d);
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
                p34 p34Var = (p34) obj3;
                i57 i57Var = (i57) obj;
                ArrayList arrayList6 = p34Var.h;
                SparseIntArray sparseIntArray = p34Var.H;
                ArrayList arrayList7 = p34Var.n;
                q34 q34Var = p34Var.R;
                ArrayList arrayList8 = p34Var.w;
                HashSet hashSet = p34Var.P;
                ArrayList arrayList9 = p34Var.s;
                if (TextUtils.equals((String) obj2, p34Var.L)) {
                    ArrayList j = s24.j(p34Var.L, null);
                    for (int i5 = 0; i5 < j.size(); i5++) {
                        try {
                            ?? obj4 = new Object();
                            obj4.a = ((q24) j.get(i5)).c.toString();
                            arrayList5.add(obj4);
                        } catch (Exception unused) {
                        }
                    }
                    p34Var.y = 0;
                    arrayList9.clear();
                    arrayList8.clear();
                    sparseIntArray.clear();
                    arrayList7.clear();
                    int i6 = 1;
                    p34Var.y++;
                    arrayList9.add(null);
                    arrayList8.add(0L);
                    if (q34Var.a == 0) {
                        hashSet.clear();
                        for (int i7 = 0; i7 < arrayList5.size(); i7++) {
                            e57 e57Var = (e57) arrayList5.get(i7);
                            String str2 = e57Var.a;
                            if (str2 != null && !str2.startsWith("animated_") && (arrayList4 = (ArrayList) p34Var.d.get(e57Var.a)) != null) {
                                hashSet.addAll(arrayList4);
                            }
                        }
                        arrayList8.addAll(hashSet);
                        for (int i8 = 0; i8 < hashSet.size(); i8++) {
                            arrayList9.add(null);
                        }
                        p34Var.y = hashSet.size() + p34Var.y;
                        i = 0;
                        i2 = 1;
                    } else {
                        HashMap hashMap = i57Var.h0;
                        int i9 = 0;
                        while (i9 < arrayList5.size()) {
                            e57 e57Var2 = (e57) arrayList5.get(i9);
                            int i10 = i4;
                            String str3 = e57Var2.a;
                            if (str3 != null && !str3.startsWith("animated_") && (arrayList3 = (ArrayList) hashMap.get(e57Var2.a)) != null && !arrayList3.isEmpty()) {
                                i3 = i6;
                                for (int i11 = i10; i11 < arrayList3.size(); i11++) {
                                    TLRPC.Document document = (TLRPC.Document) arrayList3.get(i11);
                                    if (document != null && !arrayList9.contains(document)) {
                                        arrayList9.add(document);
                                        p34Var.y++;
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
                        ArrayList arrayList10 = i57Var.w0[i];
                        int i12 = i;
                        while (i12 < arrayList5.size()) {
                            e57 e57Var3 = (e57) arrayList5.get(i12);
                            String str4 = e57Var3.a;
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
                                        String W = qh7.W(arrayList2.get(i14), null, null);
                                        if (W != null && W.contains(e57Var3.a)) {
                                            arrayList9.add(arrayList2.get(i14));
                                            p34Var.y++;
                                        }
                                    }
                                }
                            }
                            i12++;
                            arrayList5 = arrayList;
                        }
                    }
                    String M3 = cn.M3((p34Var.L + "").toLowerCase());
                    for (int i15 = i; i15 < arrayList6.size(); i15++) {
                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) arrayList6.get(i15);
                        if (tL_messages_stickerSet != null && tL_messages_stickerSet.set != null) {
                            String M32 = cn.M3((tL_messages_stickerSet.set.title + "").toLowerCase());
                            if (M32.startsWith(M3) || M32.contains(" ".concat(M3))) {
                                int size = arrayList7.size();
                                arrayList7.add(tL_messages_stickerSet);
                                sparseIntArray.put(p34Var.y, size);
                                arrayList9.add(null);
                                p34Var.y++;
                                arrayList9.addAll(tL_messages_stickerSet.documents);
                                p34Var.y = tL_messages_stickerSet.documents.size() + p34Var.y;
                            }
                        }
                    }
                    int i16 = i2;
                    if (arrayList8.size() <= i16 && arrayList9.size() <= i16) {
                        z = i16;
                    } else {
                        z = i;
                    }
                    p34Var.x = z;
                    if (z != 0) {
                        p34Var.y += i16;
                    } else {
                        p34Var.O += i16;
                    }
                    p34Var.M = p34Var.L;
                    p34Var.f();
                    f34 f34Var = q34Var.b;
                    int i17 = f34.r3;
                    boolean z2 = i;
                    f34Var.I1(z2 ? 1 : 0, z2 ? 1 : 0);
                    q34Var.f.c(z2);
                    q34Var.e.n(z2);
                    return;
                }
                return;
            case 9:
                Runnable runnable = (Runnable) obj;
                n84 n84Var = ((m84) obj3).a;
                if (((String) obj2).equals(n84Var.w)) {
                    n84Var.x = str;
                    n84Var.n.addAll(arrayList5);
                    runnable.run();
                    return;
                }
                return;
            default:
                h94 h94Var = (h94) obj3;
                HashMap hashMap2 = (HashMap) obj2;
                Runnable runnable2 = (Runnable) obj;
                HashMap hashMap3 = h94Var.f;
                if (h94Var.x.Q == h94Var.b) {
                    int size2 = arrayList5.size();
                    while (i4 < size2) {
                        String str5 = ((e57) arrayList5.get(i4)).a;
                        ArrayList arrayList12 = (ArrayList) hashMap2.get(str5);
                        if (arrayList12 != null && !arrayList12.isEmpty() && !hashMap3.containsKey(arrayList12)) {
                            hashMap3.put(arrayList12, str5);
                            h94Var.h.add(arrayList12);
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
        dx5 dx5Var = (dx5) this.c;
        Activity activity = (Activity) this.d;
        if (qh7.F1(message.peer_id) == pVar.p0.id && (message.action instanceof TLRPC.TL_messageActionPaymentSent)) {
            cn.g3(new jb7(pVar, dx5Var, activity, message, (byte) 16));
            return true;
        }
        return false;
    }

    @Override
    public final zp9 e(int i, hlc hlcVar, int[] iArr) {
        dj3 dj3Var = (dj3) this.b;
        String str = (String) this.c;
        String str2 = (String) this.d;
        v06 p = x06.p();
        for (int i2 = 0; i2 < hlcVar.a; i2++) {
            p.c(new ej3(i, hlcVar, i2, dj3Var, iArr[i2], str, str2));
        }
        return p.g();
    }

    @Override
    public final void f(float f, float f2, int i, View view) {
        ((ul5) this.b).f1((LaunchActivity) this.c, (dh2) this.d, view, i);
    }

    @Override
    public final Object n() {
        li3 li3Var = (li3) this.b;
        nd0 nd0Var = (nd0) this.c;
        lc0 lc0Var = (lc0) this.d;
        d9a d9aVar = li3Var.d;
        d9aVar.getClass();
        v29 v29Var = nd0Var.c;
        String str = lc0Var.a;
        String str2 = nd0Var.a;
        String c = wff.c("SQLiteEventStore");
        if (Log.isLoggable(c, 3)) {
            Log.d(c, "Storing event with priority=" + v29Var + ", name=" + str + " for destination " + str2);
        }
        ((Long) d9aVar.d(new jk8(d9aVar, lc0Var, nd0Var, (byte) 8))).getClass();
        li3Var.a.A(nd0Var, 1, false);
        return null;
    }

    @Override
    public final void onFailure(Exception exc) {
        u45 t45Var;
        CancellationSignal cancellationSignal = (CancellationSignal) this.b;
        Executor executor = (Executor) this.c;
        g73 g73Var = (g73) this.d;
        exc.getClass();
        if (exc instanceof cq) {
            int statusCode = ((cq) exc).getStatusCode();
            if (statusCode == 16) {
                t45Var = new r45(exc.getMessage());
            } else if (q73.b.contains(Integer.valueOf(statusCode))) {
                t45Var = new v45(exc.getMessage());
            } else {
                t45Var = new t45("Get digital credential failed, failure: " + exc, (byte) 2);
            }
        } else {
            t45Var = new t45("Get digital credential failed, failure: " + exc, (byte) 2);
        }
        CredentialProviderPlayServicesImpl.Companion.getClass();
        if (d83.a(cancellationSignal)) {
            return;
        }
        executor.execute(new z73(g73Var, t45Var, (byte) 0));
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
        e50 e50Var = (e50) this.d;
        String str2 = (String) obj;
        r29 c = FirebaseMessaging.c(firebaseMessaging.b);
        fr4 fr4Var = firebaseMessaging.a;
        fr4Var.a();
        if ("[DEFAULT]".equals(fr4Var.b)) {
            d = "";
        } else {
            d = fr4Var.d();
        }
        String a = firebaseMessaging.i.a();
        synchronized (c) {
            String b = e50.b(System.currentTimeMillis(), str2, a);
            if (b != null) {
                SharedPreferences.Editor edit = ((SharedPreferences) c.b).edit();
                edit.putString(d + "|T|" + str + "|*", b);
                edit.commit();
            }
        }
        if (firebaseMessaging.d.r() || e50Var == null || !str2.equals((String) e50Var.b)) {
            fr4 fr4Var2 = firebaseMessaging.a;
            fr4Var2.a();
            String str3 = fr4Var2.b;
            if ("[DEFAULT]".equals(str3)) {
                if (Log.isLoggable("FirebaseMessaging", 3)) {
                    StringBuilder sb = new StringBuilder("Invoking onNewToken for app: ");
                    fr4Var2.a();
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
                new la7(firebaseMessaging.b, (byte) 1).K(intent);
            }
        }
        return Tasks.forResult(str2);
    }

    @Override
    public final void y(ef efVar, int i) {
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
                xwa.c0 = (String) obj2;
                xwa.z();
                xwa.a = false;
                dataSettingsActivity.A0(dataSettingsActivity.n);
                sz5.z().e(new ec3(dataSettingsActivity, (byte) 2));
                ((AlertDialog$Builder) obj).a.M0.run();
                return;
            case 11:
                EditTextBoldCursor editTextBoldCursor2 = (EditTextBoldCursor) obj;
                cn.x1(editTextBoldCursor2);
                ((AlertDialog$Builder) obj2).a.M0.run();
                bn4 bn4Var = ((zm4) obj3).I.c;
                bn4Var.d.title = editTextBoldCursor2.getText().toString();
                bn4Var.p0(true);
                TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite = bn4Var.d;
                if (bn4Var.I != 0) {
                    bn4Var.getConnectionsManager().cancelRequest(bn4Var.I, true);
                    bn4Var.I = 0;
                }
                TLMethod_chatlists_editExportedInvite tLMethod_chatlists_editExportedInvite = new TLMethod_chatlists_editExportedInvite();
                TL_chatlists.TL_inputChatlistDialogFilter tL_inputChatlistDialogFilter = new TL_chatlists.TL_inputChatlistDialogFilter();
                tLMethod_chatlists_editExportedInvite.chatlist = tL_inputChatlistDialogFilter;
                tL_inputChatlistDialogFilter.filter_id = bn4Var.c.a;
                tLMethod_chatlists_editExportedInvite.slug = bn4Var.l0();
                tLMethod_chatlists_editExportedInvite.revoked = tL_exportedChatlistInvite.revoked;
                tLMethod_chatlists_editExportedInvite.title = tL_exportedChatlistInvite.title;
                bn4Var.I = bn4Var.getConnectionsManager().sendRequest(tLMethod_chatlists_editExportedInvite, new mm4(bn4Var, (byte) 0));
                cxc cxcVar = bn4Var.y;
                if (cxcVar != null) {
                    cxcVar.a(tL_exportedChatlistInvite);
                    return;
                }
                return;
            case 14:
                EditTextBoldCursor editTextBoldCursor3 = (EditTextBoldCursor) obj;
                cn.x1(editTextBoldCursor3);
                ((wk5) obj3).b.S2.z(editTextBoldCursor3.getText().toString());
                ((AlertDialog$Builder) obj2).a.M0.run();
                return;
            case 15:
                ph6 ph6Var = (ph6) obj3;
                ArrayList arrayList = (ArrayList) obj;
                TLRPC.User user2 = (TLRPC.User) obj2;
                ph6Var.dismiss();
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    TLRPC.Chat chat = (TLRPC.Chat) arrayList.get(i2);
                    cq7.w1(ph6Var.a).g4(chat, false);
                    cq7.w1(ph6Var.a).e0(chat.id, user2);
                }
                return;
            case 19:
                ne7 ne7Var = (ne7) obj3;
                TLRPC.User user3 = (TLRPC.User) obj2;
                ((boolean[]) obj)[0] = true;
                if (user3 != null) {
                    cq7.w1(ne7Var.f).c4.edit().putBoolean("inlinegeo_" + user3.id, true).commit();
                    ne7Var.G();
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

    public cz2(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    public cz2(Object obj, Object obj2, Object obj3, boolean z, byte b) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.c = obj3;
    }

    @Override
    public final void x(View view, float f, float f2) {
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
