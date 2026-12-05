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
public final class bw2 implements nd, Continuation, OnFailureListener, bob, if3, ikc, qp3, pw6, SuccessContinuation, id9, zx, kv2, NativeLifecycleLock.NativeCallable, NativeLifecycleLock.NativeRunnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public bw2(z43 z43Var, CancellationSignal cancellationSignal, Executor executor, f43 f43Var) {
        this.a = (byte) 2;
        this.b = cancellationSignal;
        this.c = executor;
        this.d = f43Var;
    }

    @Override
    public final void a(long j, long j2) {
        mo3 mo3Var = (mo3) this.c;
        long[] jArr = (long[]) this.d;
        long[] jArr2 = (long[]) DictationAsr.i.get((String) this.b);
        if (jArr2 != null) {
            jArr2[0] = j;
            if (j2 > 0) {
                jArr2[1] = j2;
            }
        }
        if (j2 > 0) {
            if (mo3Var != null) {
                mo3Var.n = Math.min(1.0f, ((float) j) / ((float) j2));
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
        ((h47) obj).k(((xp) this.b).b, (d47) this.c, (rx6) this.d);
    }

    @Override
    public final gc6 apply(Object obj) {
        byte b = this.a;
        Object obj2 = this.d;
        Object obj3 = this.c;
        Object obj4 = this.b;
        switch (b) {
            case 16:
                g27 g27Var = (g27) obj4;
                Handler handler = g27Var.l;
                kq6 kq6Var = new kq6(g27Var, (f17) obj3, new ll6(g27Var, (m37) obj2, (g17) obj, (byte) 12));
                aha ahaVar = new aha(0);
                String str = wjc.a;
                ?? obj5 = new Object();
                wjc.X(handler, new hyb((Object) obj5, kq6Var, ahaVar, (byte) 11));
                return obj5;
            default:
                g27 g27Var2 = (g27) obj4;
                f17 f17Var = (f17) obj3;
                Handler handler2 = g27Var2.l;
                kq6 kq6Var2 = new kq6(g27Var2, f17Var, new w27(g27Var2, (v37) obj2, f17Var, (List) obj, (byte) 1));
                aha ahaVar2 = new aha(0);
                String str2 = wjc.a;
                ?? obj6 = new Object();
                wjc.X(handler2, new hyb((Object) obj6, kq6Var2, ahaVar2, (byte) 11));
                return obj6;
        }
    }

    @Override
    public final void b(int i, TLObject tLObject) {
        lg3 lg3Var = (lg3) this.b;
        ArrayList arrayList = (ArrayList) this.c;
        ArrayList arrayList2 = (ArrayList) this.d;
        long d = uh3.d(tLObject);
        int size = arrayList.size();
        int i2 = 0;
        for (int i3 = 0; i3 < size; i3++) {
            kh7.s1(lg3Var.a).f0(-lg3Var.P1.id, ((Integer) arrayList.get(i3)).intValue(), d);
        }
        int size2 = arrayList2.size();
        while (i2 < size2) {
            Object obj = arrayList2.get(i2);
            i2++;
            kh7.s1(lg3Var.a).f0(lg3Var.T1, ((Integer) obj).intValue(), d);
        }
    }

    public final boolean c(TLRPC.Message message) {
        p pVar = (p) this.b;
        zo5 zo5Var = (zo5) this.c;
        Activity activity = (Activity) this.d;
        if (e97.C1(message.peer_id) == pVar.m0.id && (message.action instanceof TLRPC.TL_messageActionPaymentSent)) {
            pl.e3(new w27(pVar, zo5Var, activity, message, (byte) 16));
            return true;
        }
        return false;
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
    public final void e(String str, ArrayList arrayList) {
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
                sy3 sy3Var = (sy3) obj3;
                sw6 sw6Var = (sw6) obj;
                ArrayList arrayList6 = sy3Var.h;
                SparseIntArray sparseIntArray = sy3Var.E;
                ArrayList arrayList7 = sy3Var.n;
                ty3 ty3Var = sy3Var.O;
                ArrayList arrayList8 = sy3Var.w;
                HashSet hashSet = sy3Var.M;
                ArrayList arrayList9 = sy3Var.s;
                if (TextUtils.equals((String) obj2, sy3Var.I)) {
                    ArrayList j = ux3.j(sy3Var.I, null);
                    for (int i5 = 0; i5 < j.size(); i5++) {
                        try {
                            ?? obj4 = new Object();
                            obj4.a = ((sx3) j.get(i5)).c.toString();
                            arrayList5.add(obj4);
                        } catch (Exception unused) {
                        }
                    }
                    sy3Var.y = 0;
                    arrayList9.clear();
                    arrayList8.clear();
                    sparseIntArray.clear();
                    arrayList7.clear();
                    int i6 = 1;
                    sy3Var.y++;
                    arrayList9.add(null);
                    arrayList8.add(0L);
                    if (ty3Var.a == 0) {
                        hashSet.clear();
                        for (int i7 = 0; i7 < arrayList5.size(); i7++) {
                            ow6 ow6Var = (ow6) arrayList5.get(i7);
                            String str2 = ow6Var.a;
                            if (str2 != null && !str2.startsWith("animated_") && (arrayList4 = (ArrayList) sy3Var.d.get(ow6Var.a)) != null) {
                                hashSet.addAll(arrayList4);
                            }
                        }
                        arrayList8.addAll(hashSet);
                        for (int i8 = 0; i8 < hashSet.size(); i8++) {
                            arrayList9.add(null);
                        }
                        sy3Var.y = hashSet.size() + sy3Var.y;
                        i = 0;
                        i2 = 1;
                    } else {
                        HashMap hashMap = sw6Var.e0;
                        int i9 = 0;
                        while (i9 < arrayList5.size()) {
                            ow6 ow6Var2 = (ow6) arrayList5.get(i9);
                            int i10 = i4;
                            String str3 = ow6Var2.a;
                            if (str3 != null && !str3.startsWith("animated_") && (arrayList3 = (ArrayList) hashMap.get(ow6Var2.a)) != null && !arrayList3.isEmpty()) {
                                i3 = i6;
                                for (int i11 = i10; i11 < arrayList3.size(); i11++) {
                                    TLRPC.Document document = (TLRPC.Document) arrayList3.get(i11);
                                    if (document != null && !arrayList9.contains(document)) {
                                        arrayList9.add(document);
                                        sy3Var.y++;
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
                        ArrayList arrayList10 = sw6Var.t0[i];
                        int i12 = i;
                        while (i12 < arrayList5.size()) {
                            ow6 ow6Var3 = (ow6) arrayList5.get(i12);
                            String str4 = ow6Var3.a;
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
                                        String V = e97.V(arrayList2.get(i14), null, null);
                                        if (V != null && V.contains(ow6Var3.a)) {
                                            arrayList9.add(arrayList2.get(i14));
                                            sy3Var.y++;
                                        }
                                    }
                                }
                            }
                            i12++;
                            arrayList5 = arrayList;
                        }
                    }
                    String K3 = pl.K3((sy3Var.I + "").toLowerCase());
                    for (int i15 = i; i15 < arrayList6.size(); i15++) {
                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) arrayList6.get(i15);
                        if (tL_messages_stickerSet != null && tL_messages_stickerSet.set != null) {
                            String K32 = pl.K3((tL_messages_stickerSet.set.title + "").toLowerCase());
                            if (K32.startsWith(K3) || K32.contains(" ".concat(K3))) {
                                int size = arrayList7.size();
                                arrayList7.add(tL_messages_stickerSet);
                                sparseIntArray.put(sy3Var.y, size);
                                arrayList9.add(null);
                                sy3Var.y++;
                                arrayList9.addAll(tL_messages_stickerSet.documents);
                                sy3Var.y = tL_messages_stickerSet.documents.size() + sy3Var.y;
                            }
                        }
                    }
                    int i16 = i2;
                    if (arrayList8.size() <= i16 && arrayList9.size() <= i16) {
                        z = i16;
                    } else {
                        z = i;
                    }
                    sy3Var.x = z;
                    if (z != 0) {
                        sy3Var.y += i16;
                    } else {
                        sy3Var.L += i16;
                    }
                    sy3Var.J = sy3Var.I;
                    sy3Var.f();
                    jy3 jy3Var = ty3Var.b;
                    int i17 = jy3.q3;
                    boolean z2 = i;
                    jy3Var.F1(z2 ? 1 : 0, z2 ? 1 : 0);
                    ty3Var.f.c(z2);
                    ty3Var.e.n(z2);
                    return;
                }
                return;
            case 9:
                Runnable runnable = (Runnable) obj;
                s34 s34Var = ((r34) obj3).a;
                if (((String) obj2).equals(s34Var.w)) {
                    s34Var.x = str;
                    s34Var.n.addAll(arrayList5);
                    runnable.run();
                    return;
                }
                return;
            default:
                m44 m44Var = (m44) obj3;
                HashMap hashMap2 = (HashMap) obj2;
                Runnable runnable2 = (Runnable) obj;
                HashMap hashMap3 = m44Var.f;
                if (m44Var.x.N == m44Var.b) {
                    int size2 = arrayList5.size();
                    while (i4 < size2) {
                        String str5 = ((ow6) arrayList5.get(i4)).a;
                        ArrayList arrayList12 = (ArrayList) hashMap2.get(str5);
                        if (arrayList12 != null && !arrayList12.isEmpty() && !hashMap3.containsKey(arrayList12)) {
                            hashMap3.put(arrayList12, str5);
                            m44Var.h.add(arrayList12);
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
    public final boolean e0(View view) {
        return false;
    }

    @Override
    public final void f(float f, float f2, int i, View view) {
        ((nd5) this.b).e1((LaunchActivity) this.c, (le2) this.d, view, i);
    }

    @Override
    public final Object i() {
        qe3 qe3Var = (qe3) this.b;
        rb0 rb0Var = (rb0) this.c;
        pa0 pa0Var = (pa0) this.d;
        uy9 uy9Var = qe3Var.d;
        uy9Var.getClass();
        gt8 gt8Var = rb0Var.c;
        String str = pa0Var.a;
        String str2 = rb0Var.a;
        String c = b1f.c("SQLiteEventStore");
        if (Log.isLoggable(c, 3)) {
            Log.d(c, "Storing event with priority=" + gt8Var + ", name=" + str + " for destination " + str2);
        }
        ((Long) uy9Var.c(new wa8(uy9Var, pa0Var, rb0Var, (byte) 8))).getClass();
        qe3Var.a.E(rb0Var, 1, false);
        return null;
    }

    @Override
    public final yf9 k(int i, f9c f9cVar, int[] iArr) {
        gf3 gf3Var = (gf3) this.b;
        String str = (String) this.c;
        String str2 = (String) this.d;
        os5 p = rs5.p();
        for (int i2 = 0; i2 < f9cVar.a; i2++) {
            p.c(new hf3(i, f9cVar, i2, gf3Var, iArr[i2], str, str2));
        }
        return p.f();
    }

    @Override
    public final void n(qd qdVar, int i) {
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
                tla.d0 = (String) obj2;
                tla.x();
                tla.a = false;
                dataSettingsActivity.s0(dataSettingsActivity.n);
                kr5.z().e(new a93(dataSettingsActivity, (byte) 2));
                ((AlertDialog$Builder) obj).a.M0.run();
                return;
            case 11:
                EditTextBoldCursor editTextBoldCursor2 = (EditTextBoldCursor) obj;
                pl.v1(editTextBoldCursor2);
                ((AlertDialog$Builder) obj2).a.M0.run();
                nh4 nh4Var = ((lh4) obj3).F.c;
                nh4Var.d.title = editTextBoldCursor2.getText().toString();
                nh4Var.i0(true);
                TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite = nh4Var.d;
                if (nh4Var.F != 0) {
                    nh4Var.getConnectionsManager().cancelRequest(nh4Var.F, true);
                    nh4Var.F = 0;
                }
                TL_chatlists.TL_chatlists_editExportedInvite tL_chatlists_editExportedInvite = new TL_chatlists.TL_chatlists_editExportedInvite();
                TL_chatlists.TL_inputChatlistDialogFilter tL_inputChatlistDialogFilter = new TL_chatlists.TL_inputChatlistDialogFilter();
                tL_chatlists_editExportedInvite.chatlist = tL_inputChatlistDialogFilter;
                tL_inputChatlistDialogFilter.filter_id = nh4Var.c.a;
                tL_chatlists_editExportedInvite.slug = nh4Var.e0();
                tL_chatlists_editExportedInvite.revoked = tL_exportedChatlistInvite.revoked;
                tL_chatlists_editExportedInvite.flags |= 2;
                tL_chatlists_editExportedInvite.title = tL_exportedChatlistInvite.title;
                nh4Var.F = nh4Var.getConnectionsManager().sendRequest(tL_chatlists_editExportedInvite, new yg4(nh4Var, (byte) 0));
                fkc fkcVar = nh4Var.y;
                if (fkcVar != null) {
                    fkcVar.a(tL_exportedChatlistInvite);
                    return;
                }
                return;
            case 14:
                EditTextBoldCursor editTextBoldCursor3 = (EditTextBoldCursor) obj;
                pl.v1(editTextBoldCursor3);
                ((oc5) obj3).b.P2.z(editTextBoldCursor3.getText().toString());
                ((AlertDialog$Builder) obj2).a.M0.run();
                return;
            case 15:
                u86 u86Var = (u86) obj3;
                ArrayList arrayList = (ArrayList) obj;
                TLRPC.User user2 = (TLRPC.User) obj2;
                u86Var.dismiss();
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    TLRPC.Chat chat = (TLRPC.Chat) arrayList.get(i2);
                    kh7.s1(u86Var.a).b4(chat, false);
                    kh7.s1(u86Var.a).d0(chat.id, user2);
                }
                return;
            case 19:
                a67 a67Var = (a67) obj3;
                TLRPC.User user3 = (TLRPC.User) obj2;
                ((boolean[]) obj)[0] = true;
                if (user3 != null) {
                    kh7.s1(a67Var.f).Z3.edit().putBoolean("inlinegeo_" + user3.id, true).commit();
                    a67Var.G();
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
    public final void onFailure(Exception exc) {
        qy4 py4Var;
        CancellationSignal cancellationSignal = (CancellationSignal) this.b;
        Executor executor = (Executor) this.c;
        f43 f43Var = (f43) this.d;
        exc.getClass();
        if (exc instanceof oo) {
            int statusCode = ((oo) exc).getStatusCode();
            if (statusCode == 16) {
                py4Var = new ny4(exc.getMessage());
            } else if (p43.b.contains(Integer.valueOf(statusCode))) {
                py4Var = new ry4(exc.getMessage());
            } else {
                py4Var = new py4("Get digital credential failed, failure: " + exc, (byte) 2);
            }
        } else {
            py4Var = new py4("Get digital credential failed, failure: " + exc, (byte) 2);
        }
        CredentialProviderPlayServicesImpl.Companion.getClass();
        if (c53.a(cancellationSignal)) {
            return;
        }
        executor.execute(new y43(f43Var, py4Var, (byte) 0));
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
        k30 k30Var = (k30) this.d;
        String str2 = (String) obj;
        e59 c = FirebaseMessaging.c(firebaseMessaging.b);
        ml4 ml4Var = firebaseMessaging.a;
        ml4Var.a();
        if ("[DEFAULT]".equals(ml4Var.b)) {
            d = "";
        } else {
            d = ml4Var.d();
        }
        String a = firebaseMessaging.i.a();
        synchronized (c) {
            String b = k30.b(System.currentTimeMillis(), str2, a);
            if (b != null) {
                SharedPreferences.Editor edit = ((SharedPreferences) c.b).edit();
                edit.putString(d + "|T|" + str + "|*", b);
                edit.commit();
            }
        }
        if (firebaseMessaging.d.q() || k30Var == null || !str2.equals((String) k30Var.b)) {
            ml4 ml4Var2 = firebaseMessaging.a;
            ml4Var2.a();
            String str3 = ml4Var2.b;
            if ("[DEFAULT]".equals(str3)) {
                if (Log.isLoggable("FirebaseMessaging", 3)) {
                    StringBuilder sb = new StringBuilder("Invoking onNewToken for app: ");
                    ml4Var2.a();
                    sb.append(str3);
                    Log.d("FirebaseMessaging", sb.toString());
                }
                boolean q = firebaseMessaging.d.q();
                Intent intent = new Intent();
                intent.putExtra("token", str2);
                if (q) {
                    intent.setAction("com.google.firebase.messaging.FCM_REGISTERED");
                } else {
                    intent.setAction("com.google.firebase.messaging.NEW_TOKEN");
                }
                new y17(firebaseMessaging.b, (byte) 1).P(intent);
            }
        }
        return Tasks.forResult(str2);
    }

    public bw2(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    public bw2(Object obj, Object obj2, Object obj3, boolean z, byte b) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.c = obj3;
    }

    @Override
    public final void H(View view, float f, float f2) {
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
