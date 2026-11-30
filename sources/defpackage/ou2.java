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
public final class ou2 implements ed, Continuation, OnFailureListener, ijb, rd3, jfc, zn3, lt6, SuccessContinuation, a99, mx, xt2, NativeLifecycleLock.NativeCallable, NativeLifecycleLock.NativeRunnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public ou2(j33 j33Var, CancellationSignal cancellationSignal, Executor executor, q23 q23Var) {
        this.a = (byte) 2;
        this.b = cancellationSignal;
        this.c = executor;
        this.d = q23Var;
    }

    @Override
    public final boolean C(View view) {
        return false;
    }

    @Override
    public final void a(long j, long j2) {
        xm3 xm3Var = (xm3) this.c;
        long[] jArr = (long[]) this.d;
        long[] jArr2 = (long[]) DictationAsr.h.get((String) this.b);
        if (jArr2 != null) {
            jArr2[0] = j;
            if (j2 > 0) {
                jArr2[1] = j2;
            }
        }
        if (j2 > 0) {
            if (xm3Var != null) {
                xm3Var.k = Math.min(1.0f, ((float) j) / ((float) j2));
            }
            long elapsedRealtime = SystemClock.elapsedRealtime();
            if (elapsedRealtime - jArr[0] > 100) {
                jArr[0] = elapsedRealtime;
                DictationAsr.o();
            }
        }
    }

    @Override
    public final void accept(Object obj) {
        ((d17) obj).k(((kp) this.b).b, (z07) this.c, (nu6) this.d);
    }

    @Override
    public final a96 apply(Object obj) {
        byte b = this.a;
        Object obj2 = this.d;
        Object obj3 = this.c;
        Object obj4 = this.b;
        switch (b) {
            case 16:
                cz6 cz6Var = (cz6) obj4;
                Handler handler = cz6Var.l;
                ro6 ro6Var = new ro6(cz6Var, (by6) obj3, new di6(cz6Var, (l07) obj2, (cy6) obj, (byte) 12));
                tca tcaVar = new tca(0);
                String str = xec.a;
                ?? obj5 = new Object();
                xec.X(handler, new nvb((Object) obj5, ro6Var, tcaVar, (byte) 9));
                return obj5;
            default:
                cz6 cz6Var2 = (cz6) obj4;
                by6 by6Var = (by6) obj3;
                Handler handler2 = cz6Var2.l;
                ro6 ro6Var2 = new ro6(cz6Var2, by6Var, new sz6(cz6Var2, (r07) obj2, by6Var, (List) obj, (byte) 1));
                tca tcaVar2 = new tca(0);
                String str2 = xec.a;
                ?? obj6 = new Object();
                xec.X(handler2, new nvb((Object) obj6, ro6Var2, tcaVar2, (byte) 9));
                return obj6;
        }
    }

    @Override
    public final void b(int i, TLObject tLObject) {
        ve3 ve3Var = (ve3) this.b;
        ArrayList arrayList = (ArrayList) this.c;
        ArrayList arrayList2 = (ArrayList) this.d;
        long d = fg3.d(tLObject);
        int size = arrayList.size();
        int i2 = 0;
        for (int i3 = 0; i3 < size; i3++) {
            ce7.s1(ve3Var.a).f0(-ve3Var.T1.id, ((Integer) arrayList.get(i3)).intValue(), d);
        }
        int size2 = arrayList2.size();
        while (i2 < size2) {
            Object obj = arrayList2.get(i2);
            i2++;
            ce7.s1(ve3Var.a).f0(ve3Var.X1, ((Integer) obj).intValue(), d);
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
                ww3 ww3Var = (ww3) obj3;
                ot6 ot6Var = (ot6) obj;
                ArrayList arrayList6 = ww3Var.h;
                SparseIntArray sparseIntArray = ww3Var.E;
                ArrayList arrayList7 = ww3Var.n;
                xw3 xw3Var = ww3Var.O;
                ArrayList arrayList8 = ww3Var.w;
                HashSet hashSet = ww3Var.M;
                ArrayList arrayList9 = ww3Var.s;
                if (TextUtils.equals((String) obj2, ww3Var.I)) {
                    ArrayList j = yv3.j(ww3Var.I, null);
                    for (int i5 = 0; i5 < j.size(); i5++) {
                        try {
                            ?? obj4 = new Object();
                            obj4.a = ((wv3) j.get(i5)).c.toString();
                            arrayList5.add(obj4);
                        } catch (Exception unused) {
                        }
                    }
                    ww3Var.y = 0;
                    arrayList9.clear();
                    arrayList8.clear();
                    sparseIntArray.clear();
                    arrayList7.clear();
                    int i6 = 1;
                    ww3Var.y++;
                    arrayList9.add(null);
                    arrayList8.add(0L);
                    if (xw3Var.a == 0) {
                        hashSet.clear();
                        for (int i7 = 0; i7 < arrayList5.size(); i7++) {
                            kt6 kt6Var = (kt6) arrayList5.get(i7);
                            String str2 = kt6Var.a;
                            if (str2 != null && !str2.startsWith("animated_") && (arrayList4 = (ArrayList) ww3Var.d.get(kt6Var.a)) != null) {
                                hashSet.addAll(arrayList4);
                            }
                        }
                        arrayList8.addAll(hashSet);
                        for (int i8 = 0; i8 < hashSet.size(); i8++) {
                            arrayList9.add(null);
                        }
                        ww3Var.y = hashSet.size() + ww3Var.y;
                        i = 0;
                        i2 = 1;
                    } else {
                        HashMap hashMap = ot6Var.e0;
                        int i9 = 0;
                        while (i9 < arrayList5.size()) {
                            kt6 kt6Var2 = (kt6) arrayList5.get(i9);
                            int i10 = i4;
                            String str3 = kt6Var2.a;
                            if (str3 != null && !str3.startsWith("animated_") && (arrayList3 = (ArrayList) hashMap.get(kt6Var2.a)) != null && !arrayList3.isEmpty()) {
                                i3 = i6;
                                for (int i11 = i10; i11 < arrayList3.size(); i11++) {
                                    TLRPC.Document document = (TLRPC.Document) arrayList3.get(i11);
                                    if (document != null && !arrayList9.contains(document)) {
                                        arrayList9.add(document);
                                        ww3Var.y++;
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
                        ArrayList arrayList10 = ot6Var.t0[i];
                        int i12 = i;
                        while (i12 < arrayList5.size()) {
                            kt6 kt6Var3 = (kt6) arrayList5.get(i12);
                            String str4 = kt6Var3.a;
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
                                        String V = y57.V(arrayList2.get(i14), null, null);
                                        if (V != null && V.contains(kt6Var3.a)) {
                                            arrayList9.add(arrayList2.get(i14));
                                            ww3Var.y++;
                                        }
                                    }
                                }
                            }
                            i12++;
                            arrayList5 = arrayList;
                        }
                    }
                    String J3 = gl.J3((ww3Var.I + "").toLowerCase());
                    for (int i15 = i; i15 < arrayList6.size(); i15++) {
                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) arrayList6.get(i15);
                        if (tL_messages_stickerSet != null && tL_messages_stickerSet.set != null) {
                            String J32 = gl.J3((tL_messages_stickerSet.set.title + "").toLowerCase());
                            if (J32.startsWith(J3) || J32.contains(" ".concat(J3))) {
                                int size = arrayList7.size();
                                arrayList7.add(tL_messages_stickerSet);
                                sparseIntArray.put(ww3Var.y, size);
                                arrayList9.add(null);
                                ww3Var.y++;
                                arrayList9.addAll(tL_messages_stickerSet.documents);
                                ww3Var.y = tL_messages_stickerSet.documents.size() + ww3Var.y;
                            }
                        }
                    }
                    int i16 = i2;
                    if (arrayList8.size() <= i16 && arrayList9.size() <= i16) {
                        z = i16;
                    } else {
                        z = i;
                    }
                    ww3Var.x = z;
                    if (z != 0) {
                        ww3Var.y += i16;
                    } else {
                        ww3Var.L += i16;
                    }
                    ww3Var.J = ww3Var.I;
                    ww3Var.f();
                    mw3 mw3Var = xw3Var.b;
                    int i17 = mw3.q3;
                    boolean z2 = i;
                    mw3Var.C1(z2 ? 1 : 0, z2 ? 1 : 0);
                    xw3Var.f.c(z2);
                    xw3Var.e.n(z2);
                    return;
                }
                return;
            case 9:
                Runnable runnable = (Runnable) obj;
                x14 x14Var = ((w14) obj3).a;
                if (((String) obj2).equals(x14Var.w)) {
                    x14Var.x = str;
                    x14Var.n.addAll(arrayList5);
                    runnable.run();
                    return;
                }
                return;
            default:
                r24 r24Var = (r24) obj3;
                HashMap hashMap2 = (HashMap) obj2;
                Runnable runnable2 = (Runnable) obj;
                HashMap hashMap3 = r24Var.f;
                if (r24Var.x.N == r24Var.b) {
                    int size2 = arrayList5.size();
                    while (i4 < size2) {
                        String str5 = ((kt6) arrayList5.get(i4)).a;
                        ArrayList arrayList12 = (ArrayList) hashMap2.get(str5);
                        if (arrayList12 != null && !arrayList12.isEmpty() && !hashMap3.containsKey(arrayList12)) {
                            hashMap3.put(arrayList12, str5);
                            r24Var.h.add(arrayList12);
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

    @Override
    public final void d(float f, float f2, int i, View view) {
        ((ha5) this.b).k1((LaunchActivity) this.c, (dd2) this.d, view, i);
    }

    public final boolean e(TLRPC.Message message) {
        p pVar = (p) this.b;
        vl5 vl5Var = (vl5) this.c;
        Activity activity = (Activity) this.d;
        if (y57.B1(message.peer_id) == pVar.m0.id && (message.action instanceof TLRPC.TL_messageActionPaymentSent)) {
            gl.d3(new sz6(pVar, vl5Var, activity, message, (byte) 16));
            return true;
        }
        return false;
    }

    @Override
    public final rb9 f(int i, k4c k4cVar, int[] iArr) {
        pd3 pd3Var = (pd3) this.b;
        String str = (String) this.c;
        String str2 = (String) this.d;
        lp5 p = op5.p();
        for (int i2 = 0; i2 < k4cVar.a; i2++) {
            p.c(new qd3(i, k4cVar, i2, pd3Var, iArr[i2], str, str2));
        }
        return p.f();
    }

    @Override
    public final Object j() {
        ad3 ad3Var = (ad3) this.b;
        ta0 ta0Var = (ta0) this.c;
        r90 r90Var = (r90) this.d;
        mu9 mu9Var = ad3Var.d;
        mu9Var.getClass();
        uo8 uo8Var = ta0Var.c;
        String str = r90Var.a;
        String str2 = ta0Var.a;
        String c = mve.c("SQLiteEventStore");
        if (Log.isLoggable(c, 3)) {
            StringBuilder sb = new StringBuilder("Storing event with priority=");
            sb.append(uo8Var);
            sb.append(", name=");
            sb.append(str);
            sb.append(" for destination ");
            ks2.x(sb, str2, c);
        }
        ((Long) mu9Var.c(new n68(mu9Var, r90Var, ta0Var, (byte) 8))).getClass();
        ad3Var.a.E(ta0Var, 1, false);
        return null;
    }

    @Override
    public final void onFailure(Exception exc) {
        vv4 uv4Var;
        CancellationSignal cancellationSignal = (CancellationSignal) this.b;
        Executor executor = (Executor) this.c;
        q23 q23Var = (q23) this.d;
        exc.getClass();
        if (exc instanceof zn) {
            int statusCode = ((zn) exc).getStatusCode();
            if (statusCode == 16) {
                uv4Var = new sv4(exc.getMessage());
            } else if (z23.b.contains(Integer.valueOf(statusCode))) {
                uv4Var = new wv4(exc.getMessage());
            } else {
                uv4Var = new uv4("Get digital credential failed, failure: " + exc, (byte) 2);
            }
        } else {
            uv4Var = new uv4("Get digital credential failed, failure: " + exc, (byte) 2);
        }
        CredentialProviderPlayServicesImpl.Companion.getClass();
        if (m33.a(cancellationSignal)) {
            return;
        }
        executor.execute(new i33(q23Var, uv4Var, (byte) 0));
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
        m20 m20Var = (m20) this.d;
        String str2 = (String) obj;
        r29 c = FirebaseMessaging.c(firebaseMessaging.b);
        gj4 gj4Var = firebaseMessaging.a;
        gj4Var.a();
        if ("[DEFAULT]".equals(gj4Var.b)) {
            d = "";
        } else {
            d = gj4Var.d();
        }
        String a = firebaseMessaging.i.a();
        synchronized (c) {
            String b = m20.b(System.currentTimeMillis(), str2, a);
            if (b != null) {
                SharedPreferences.Editor edit = ((SharedPreferences) c.b).edit();
                edit.putString(d + "|T|" + str + "|*", b);
                edit.commit();
            }
        }
        if (firebaseMessaging.d.r() || m20Var == null || !str2.equals((String) m20Var.b)) {
            gj4 gj4Var2 = firebaseMessaging.a;
            gj4Var2.a();
            String str3 = gj4Var2.b;
            if ("[DEFAULT]".equals(str3)) {
                if (Log.isLoggable("FirebaseMessaging", 3)) {
                    StringBuilder sb = new StringBuilder("Invoking onNewToken for app: ");
                    gj4Var2.a();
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
                new uy6(firebaseMessaging.b, (byte) 1).H(intent);
            }
        }
        return Tasks.forResult(str2);
    }

    @Override
    public final void w(hd hdVar, int i) {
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
                contactsActivity.f0(user, false, str);
                return;
            case 3:
                DataSettingsActivity dataSettingsActivity = (DataSettingsActivity) obj3;
                dataSettingsActivity.getClass();
                kha.e0 = (String) obj2;
                kha.x();
                kha.a = false;
                dataSettingsActivity.q0(dataSettingsActivity.n);
                ho5.z().e(new k73(dataSettingsActivity, (byte) 2));
                ((AlertDialog$Builder) obj).a.M0.run();
                return;
            case 11:
                EditTextBoldCursor editTextBoldCursor2 = (EditTextBoldCursor) obj;
                gl.u1(editTextBoldCursor2);
                ((AlertDialog$Builder) obj2).a.M0.run();
                gf4 gf4Var = ((ef4) obj3).F.c;
                gf4Var.d.title = editTextBoldCursor2.getText().toString();
                gf4Var.g0(true);
                TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite = gf4Var.d;
                if (gf4Var.F != 0) {
                    gf4Var.getConnectionsManager().cancelRequest(gf4Var.F, true);
                    gf4Var.F = 0;
                }
                TL_chatlists.TL_chatlists_editExportedInvite tL_chatlists_editExportedInvite = new TL_chatlists.TL_chatlists_editExportedInvite();
                TL_chatlists.TL_inputChatlistDialogFilter tL_inputChatlistDialogFilter = new TL_chatlists.TL_inputChatlistDialogFilter();
                tL_chatlists_editExportedInvite.chatlist = tL_inputChatlistDialogFilter;
                tL_inputChatlistDialogFilter.filter_id = gf4Var.c.a;
                tL_chatlists_editExportedInvite.slug = gf4Var.c0();
                tL_chatlists_editExportedInvite.revoked = tL_exportedChatlistInvite.revoked;
                tL_chatlists_editExportedInvite.flags |= 2;
                tL_chatlists_editExportedInvite.title = tL_exportedChatlistInvite.title;
                gf4Var.F = gf4Var.getConnectionsManager().sendRequest(tL_chatlists_editExportedInvite, new re4(gf4Var, (byte) 0));
                gfc gfcVar = gf4Var.y;
                if (gfcVar != null) {
                    gfcVar.a(tL_exportedChatlistInvite);
                    return;
                }
                return;
            case 14:
                EditTextBoldCursor editTextBoldCursor3 = (EditTextBoldCursor) obj;
                gl.u1(editTextBoldCursor3);
                ((j95) obj3).b.T2.z(editTextBoldCursor3.getText().toString());
                ((AlertDialog$Builder) obj2).a.M0.run();
                return;
            case 15:
                o56 o56Var = (o56) obj3;
                ArrayList arrayList = (ArrayList) obj;
                TLRPC.User user2 = (TLRPC.User) obj2;
                o56Var.dismiss();
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    TLRPC.Chat chat = (TLRPC.Chat) arrayList.get(i2);
                    ce7.s1(o56Var.a).a4(chat, false);
                    ce7.s1(o56Var.a).d0(chat.id, user2);
                }
                return;
            case 19:
                v27 v27Var = (v27) obj3;
                TLRPC.User user3 = (TLRPC.User) obj2;
                ((boolean[]) obj)[0] = true;
                if (user3 != null) {
                    ce7.s1(v27Var.f).X3.edit().putBoolean("inlinegeo_" + user3.id, true).commit();
                    v27Var.G();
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

    public ou2(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    public ou2(Object obj, Object obj2, Object obj3, boolean z, byte b) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.c = obj3;
    }

    @Override
    public final void u(View view, float f, float f2) {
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
