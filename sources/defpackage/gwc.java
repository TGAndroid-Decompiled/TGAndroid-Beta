package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import android.util.LongSparseArray;
import android.util.SparseIntArray;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.atomic.AtomicLong;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.messenger.camera.CameraController;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_messages_getChatInviteImporters;
public final class gwc implements Runnable {
    public final byte a;
    public final boolean b;
    public final Object c;

    public gwc(byte b, Object obj, boolean z) {
        this.a = b;
        this.c = obj;
        this.b = z;
    }

    private final void a() {
        ok4 ok4Var = (ok4) this.c;
        boolean z = this.b;
        for (Map.Entry entry : ok4Var.h.entrySet()) {
            hm4 hm4Var = (hm4) entry.getValue();
            if (hm4Var.m == 1) {
                Utilities.d.b(new gwc((byte) 18, hm4Var, z));
                cn.g3(new dm4(hm4Var, (byte) 2));
            }
        }
        for (Map.Entry entry2 : ok4Var.n.entrySet()) {
            hm4 hm4Var2 = (hm4) entry2.getValue();
            if (hm4Var2.m == 1) {
                Utilities.d.b(new gwc((byte) 18, hm4Var2, z));
                cn.g3(new dm4(hm4Var2, (byte) 2));
            }
        }
    }

    private final void b() {
        int i;
        hm4 hm4Var = (hm4) this.c;
        SparseIntArray sparseIntArray = hm4Var.p;
        boolean z = hm4Var.i;
        boolean z2 = this.b;
        if (z != z2) {
            hm4Var.i = z2;
            if (g41.a) {
                tk4.b("network changed to slow = " + hm4Var.i);
            }
            int i2 = 0;
            while (true) {
                i = 1;
                if (i2 >= sparseIntArray.size()) {
                    break;
                }
                ConnectionsManager.getInstance(hm4Var.a).cancelRequest(sparseIntArray.valueAt(i2), true);
                i2++;
            }
            sparseIntArray.clear();
            hm4Var.b();
            hm4Var.b = false;
            hm4Var.c = false;
            hm4Var.k = 0;
            hm4Var.r = 0;
            hm4Var.v = 0L;
            hm4Var.w = 0L;
            hm4Var.x = 0;
            hm4Var.y = null;
            hm4Var.z = null;
            hm4Var.A = null;
            hm4Var.K = 0;
            Arrays.fill(hm4Var.g, 0);
            hm4Var.N = 0;
            hm4Var.P = false;
            hm4Var.Q.clear();
            hm4Var.d++;
            if (!hm4Var.i) {
                i = 8;
            }
            for (int i3 = 0; i3 < i; i3++) {
                hm4Var.d();
            }
        }
    }

    private final void c() {
        sq6 sq6Var = (sq6) this.c;
        boolean z = this.b;
        if (!z) {
            sq6Var.O = Boolean.FALSE;
        }
        if (!sq6Var.b.isEmpty()) {
            if (z) {
                try {
                    ((b73) a.i()).getLastLocation(new lq6(sq6Var, (byte) 0));
                    ((b73) a.i()).requestLocationUpdates(sq6Var.R, sq6Var.r);
                    return;
                } catch (Throwable th) {
                    tk4.g(th, true);
                    return;
                }
            }
            sq6Var.p();
        }
    }

    private final void d() {
        ev6 ev6Var = (ev6) this.c;
        if (!this.b) {
            ev6Var.a0.setVisibility(8);
        }
    }

    private final void e() {
        TLRPC.TL_chatInviteImporter tL_chatInviteImporter;
        boolean z;
        qe7 qe7Var = (qe7) this.c;
        ArrayList arrayList = qe7Var.c;
        boolean isEmpty = TextUtils.isEmpty(qe7Var.t);
        String str = qe7Var.t;
        qe7Var.w = true;
        qe7Var.A = false;
        he7 he7Var = null;
        if (isEmpty && !arrayList.isEmpty()) {
            tL_chatInviteImporter = (TLRPC.TL_chatInviteImporter) y50.g(1, arrayList);
        } else {
            tL_chatInviteImporter = null;
        }
        if (tL_chatInviteImporter == null) {
            z = true;
        } else {
            z = false;
        }
        if (isEmpty && z && this.b) {
            he7Var = new he7(qe7Var, (byte) 1);
        }
        if (isEmpty) {
            cn.h3(he7Var, 300L);
        }
        ge7 ge7Var = qe7Var.i;
        long j = qe7Var.j;
        LongSparseArray longSparseArray = qe7Var.d;
        ie7 ie7Var = new ie7(qe7Var, isEmpty, he7Var, str, z);
        ge7Var.getClass();
        boolean isEmpty2 = TextUtils.isEmpty(str);
        TLMethod_messages_getChatInviteImporters tLMethod_messages_getChatInviteImporters = new TLMethod_messages_getChatInviteImporters();
        tLMethod_messages_getChatInviteImporters.peer = pq7.v1(ge7Var.currentAccount).m1(-j);
        tLMethod_messages_getChatInviteImporters.requested = true;
        tLMethod_messages_getChatInviteImporters.limit = 30;
        if (!isEmpty2) {
            tLMethod_messages_getChatInviteImporters.q = str;
        }
        if (tL_chatInviteImporter == null) {
            tLMethod_messages_getChatInviteImporters.offset_user = new TLRPC.TL_inputUserEmpty();
        } else {
            tLMethod_messages_getChatInviteImporters.offset_user = ge7Var.getMessagesController().t1((TLRPC.User) longSparseArray.get(tL_chatInviteImporter.user_id));
            tLMethod_messages_getChatInviteImporters.offset_date = tL_chatInviteImporter.date;
        }
        qe7Var.v = ge7Var.getConnectionsManager().sendRequest(tLMethod_messages_getChatInviteImporters, new ov0(ge7Var, tL_chatInviteImporter, isEmpty2, j, ie7Var, (byte) 2));
    }

    private final void f() {
        pq7 pq7Var = (pq7) this.c;
        pq7Var.M0 = null;
        pq7Var.N0.clear();
        pq7Var.getNotificationCenter().k(j38.P2, new Object[0]);
        if (this.b) {
            pq7Var.getNotificationCenter().k(j38.r, new Object[0]);
        }
    }

    @Override
    public final void run() {
        boolean z;
        boolean z2;
        int i;
        k8c z0;
        boolean z3;
        long j;
        int i2;
        ?? r15;
        String str;
        char c = 4;
        TLRPC.User user = null;
        Bitmap bitmap = null;
        TLRPC.WallPaper wallPaper = null;
        switch (this.a) {
            case 0:
                hwc hwcVar = (hwc) this.c;
                boolean z4 = this.b;
                if (hwcVar.b) {
                    synchronized (hwcVar.a) {
                        try {
                            SharedPreferences.Editor edit = hwcVar.j().edit();
                            if (hwcVar.currentAccount == 0) {
                                edit.putInt("selectedAccount", hwc.w0);
                            }
                            edit.putBoolean("registeredForPush", hwcVar.d);
                            edit.putInt("lastSendMessageId", hwcVar.e);
                            edit.putInt("contactsSavedCount", hwcVar.h);
                            edit.putInt("lastBroadcastId", hwcVar.f);
                            edit.putInt("lastContactsSyncTime", hwcVar.r);
                            edit.putInt("lastHintsSyncTime", hwcVar.s);
                            edit.putBoolean("draftsLoaded", hwcVar.w);
                            edit.putBoolean("unreadDialogsLoaded", hwcVar.x);
                            edit.putInt("ratingLoadTime", hwcVar.H);
                            edit.putInt("botRatingLoadTime", hwcVar.I);
                            edit.putInt("botGuestRatingLoadTime", hwcVar.J);
                            edit.putInt("webappRatingLoadTime", hwcVar.K);
                            edit.putBoolean("contactsReimported", hwcVar.L);
                            edit.putInt("loginTime", hwcVar.c0);
                            edit.putBoolean("syncContacts", hwcVar.Y);
                            edit.putBoolean("showCallsTab", hwcVar.a0);
                            edit.putBoolean("suggestContacts", hwcVar.Z);
                            edit.putBoolean("hasSecureData", hwcVar.b0);
                            edit.putBoolean("notificationsSettingsLoaded4", hwcVar.W);
                            edit.putBoolean("notificationsSignUpSettingsLoaded", hwcVar.X);
                            edit.putLong("autoDownloadConfigLoadTime", hwcVar.e0);
                            edit.putBoolean("hasValidDialogLoadIds", hwcVar.M);
                            edit.putInt("sharingMyLocationUntil", hwcVar.U);
                            edit.putInt("lastMyLocationShareTime", hwcVar.V);
                            edit.putBoolean("filtersLoaded", hwcVar.T);
                            edit.putString("premiumGiftsStickerPack", hwcVar.f0);
                            edit.putLong("lastUpdatedPremiumGiftsStickerPack", hwcVar.j0);
                            edit.putString("genericAnimationsStickerPack", hwcVar.h0);
                            edit.putLong("lastUpdatedGenericAnimations", hwcVar.l0);
                            edit.putInt("6migrateOffsetId", hwcVar.N);
                            if (hwcVar.N != -1) {
                                edit.putInt("6migrateOffsetDate", hwcVar.O);
                                edit.putLong("6migrateOffsetUserId", hwcVar.P);
                                edit.putLong("6migrateOffsetChatId", hwcVar.Q);
                                edit.putLong("6migrateOffsetChannelId", hwcVar.R);
                                edit.putLong("6migrateOffsetAccess", hwcVar.S);
                            }
                            TLRPC.TL_help_termsOfService tL_help_termsOfService = hwcVar.d0;
                            if (tL_help_termsOfService != null) {
                                try {
                                    SerializedData serializedData = new SerializedData(tL_help_termsOfService.getObjectSize());
                                    hwcVar.d0.serializeToStream(serializedData);
                                    edit.putString("terms", Base64.encodeToString(serializedData.toByteArray(), 0));
                                    serializedData.cleanup();
                                } catch (Exception unused) {
                                }
                            } else {
                                edit.remove("terms");
                            }
                            yxa.z();
                            if (hwcVar.y != null) {
                                SerializedData serializedData2 = new SerializedData();
                                hwcVar.y.serializeToStream(serializedData2);
                                edit.putString("tmpPassword", Base64.encodeToString(serializedData2.toByteArray(), 0));
                                serializedData2.cleanup();
                            } else {
                                edit.remove("tmpPassword");
                            }
                            if (hwcVar.c != null) {
                                if (z4) {
                                    SerializedData serializedData3 = new SerializedData();
                                    hwcVar.c.serializeToStream(serializedData3);
                                    edit.putString("user", Base64.encodeToString(serializedData3.toByteArray(), 0));
                                    serializedData3.cleanup();
                                }
                            } else {
                                edit.remove("user");
                            }
                            edit.apply();
                        } catch (Exception e) {
                            tk4.g(e, true);
                        }
                    }
                    return;
                }
                return;
            case 1:
                a1 a1Var = (a1) this.c;
                boolean z5 = this.b;
                a1Var.K2 = null;
                a1Var.I2 = z5;
                if (z5) {
                    a1Var.J2 = SystemClock.uptimeMillis();
                }
                a1Var.A2.setLoading(z5);
                return;
            case 2:
                t7 t7Var = (t7) this.c;
                boolean z6 = this.b;
                t7Var.P = null;
                if (t7Var.getParent() != null) {
                    z = true;
                    t7Var.getParent().requestDisallowInterceptTouchEvent(true);
                } else {
                    z = true;
                }
                if (z6) {
                    t7Var.performHapticFeedback(0);
                }
                t7Var.U(null, null);
                t7Var.u0 = z;
                return;
            case 3:
                boolean z7 = this.b;
                String str2 = ayc.a;
                ae4 ae4Var = ((ud4) ((h60) ((ab7) this.c).c)).a;
                if (ae4Var.d0 != z7) {
                    ae4Var.d0 = z7;
                    ae4Var.m.e(23, new rd4((byte) 1, z7));
                    return;
                }
                return;
            case 4:
                du0 du0Var = (du0) this.c;
                boolean z8 = this.b;
                cza czaVar = du0Var.J;
                if (z8) {
                    new gu0(czaVar.a, xo6.M0(2131746254, null), new hj2(czaVar, (byte) 7)).show();
                    return;
                } else {
                    czaVar.b(du0Var.a.E);
                    return;
                }
            case 5:
                sz0 sz0Var = (sz0) this.c;
                boolean z9 = this.b;
                qz0 qz0Var = sz0Var.I;
                kz0 kz0Var = sz0Var.H;
                if (kz0Var.getWebView() != null) {
                    kz0Var.getWebView().animate().cancel();
                    kz0Var.getWebView().animate().alpha(0.0f).start();
                }
                qz0Var.setLoadProgress(0.0f);
                qz0Var.setAlpha(1.0f);
                qz0Var.setVisibility(0);
                if (!z9) {
                    user = pq7.v1(sz0Var.L).a2(Long.valueOf(sz0Var.M));
                }
                kz0Var.setBotUser(user);
                if (!z9) {
                    kz0Var.p(sz0Var.L, sz0Var.M);
                }
                j38.f(kz0Var.Q).d(new xw0(kz0Var, (byte) 1));
                return;
            case 6:
                boolean z10 = this.b;
                w21 w21Var = ((f31) this.c).d;
                boolean z11 = !z10;
                w21Var.getClass();
                if (z11) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                w21Var.y = z2;
                return;
            case 7:
                ((CameraController) this.c).lambda$recordVideo$11(this.b);
                return;
            case 8:
                Context context = (Context) this.c;
                if (this.b) {
                    i = 2131752984;
                } else {
                    i = 2131748023;
                }
                m31.u(context, xo6.M0(i, null));
                return;
            case 9:
                boolean z12 = this.b;
                izb izbVar = ((iw1) this.c).b.w1;
                if (izbVar != null && z12) {
                    izbVar.setVisibility(8);
                    return;
                }
                return;
            case 10:
                rc2 rc2Var = (rc2) this.c;
                if (this.b) {
                    ((vc2) rc2Var.x.c).w.setVisibility(4);
                    return;
                }
                return;
            case 11:
                jd2 jd2Var = (jd2) this.c;
                jd2Var.B0.autotranslation = this.b;
                jd2Var.getMessagesController().f4(jd2Var.B0, false);
                return;
            case 12:
                cj2 cj2Var = (cj2) this.c;
                boolean z13 = this.b;
                aj2 aj2Var = cj2Var.p1;
                if (aj2Var != null && aj2Var.d != null && !cj2Var.L) {
                    cj2Var.K0(z13, true);
                    if (cj2Var.E1 != null) {
                        cj2Var.H1 = true;
                        if (!cj2Var.F0()) {
                            wallPaper = cj2Var.q1.g;
                        }
                        TLRPC.WallPaper wallPaper2 = wallPaper;
                        h64 h64Var = cj2Var.E1.a;
                        boolean z14 = h64Var.a;
                        wx1 wx1Var = cj2Var.q1;
                        if (z14) {
                            wx1Var.s(null, wallPaper2, false, Boolean.valueOf(z13), false);
                        } else {
                            wx1Var.s(h64Var, wallPaper2, false, Boolean.valueOf(z13), false);
                        }
                    }
                    if (cn.S1() && (z0 = cj2.z0(z13)) != null && z0 != l8c.I) {
                        if (z13 != cj2Var.s1) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        cj2Var.b2 = z3;
                        cj2Var.O0(z0);
                    }
                    if (aj2Var.d != null) {
                        for (int i3 = 0; i3 < aj2Var.d.size(); i3++) {
                            ((bj2) aj2Var.d.get(i3)).c = z13 ? 1 : 0;
                        }
                        aj2Var.f();
                        return;
                    }
                    return;
                }
                return;
            case 13:
                ((yt2) this.c).f(this.b, false);
                return;
            case 14:
                ((ConnectionsManager) this.c).lambda$setIsUpdating$22(this.b);
                return;
            case 15:
                gq3 gq3Var = (gq3) this.c;
                boolean z15 = this.b;
                Activity parentActivity = gq3Var.getParentActivity();
                if (z15) {
                    j = gq3Var.getUserConfig().e();
                } else {
                    j = -1;
                }
                el.I(parentActivity, j, new kp3(gq3Var), gq3Var.getResourceProvider());
                return;
            case 16:
                a64 a64Var = (a64) this.c;
                if (!this.b) {
                    a64Var.H.setVisibility(8);
                    return;
                }
                return;
            case 17:
                a();
                return;
            case 18:
                b();
                return;
            case 19:
                dn4 dn4Var = (dn4) this.c;
                dn4Var.j0(dn4Var.S, this.b);
                return;
            case 20:
                nw4 nw4Var = (nw4) this.c;
                nw4Var.V0(nw4Var.s2, this.b);
                return;
            case 21:
                e35 e35Var = (e35) this.c;
                if (!this.b) {
                    e35Var.M.setVisibility(8);
                    return;
                }
                return;
            case 22:
                fr5 fr5Var = (fr5) this.c;
                if (!this.b) {
                    fr5Var.r.setVisibility(8);
                    return;
                }
                return;
            case 23:
                boolean z16 = this.b;
                sp3 sp3Var = ((gn6) this.c).b;
                if (z16) {
                    i2 = 0;
                } else {
                    i2 = 8;
                }
                sp3Var.setVisibility(i2);
                return;
            case 24:
                eq6 eq6Var = (eq6) this.c;
                if (!this.b) {
                    eq6Var.b.setVisibility(8);
                    return;
                }
                return;
            case 25:
                c();
                return;
            case 26:
                d();
                return;
            case 27:
                e();
                return;
            case 28:
                f();
                return;
            default:
                k78 k78Var = (k78) this.c;
                boolean z17 = this.b;
                try {
                    HashMap hashMap = (HashMap) k78Var.c.e;
                    if (!z17) {
                        str = "style.json";
                    } else {
                        str = "style-dark.json";
                    }
                    String str3 = (String) hashMap.get(str);
                    if (str3 == null) {
                        str3 = (String) hashMap.get("style.json");
                    }
                    jy6 jy6Var = new jy6(str3);
                    int M = cn.M(277.0f);
                    int M2 = cn.M(195.0f);
                    long[] jArr = new long[4];
                    char c2 = 2;
                    long[] jArr2 = new long[2];
                    double[][][] dArr = k78.h;
                    int i4 = k78.n;
                    k78.n = i4 + 1;
                    double[][] dArr2 = dArr[i4 % 3];
                    int length = dArr2.length;
                    int i5 = 0;
                    while (i5 < length) {
                        double[] dArr3 = dArr2[i5];
                        AtomicLong atomicLong = by6.r;
                        long j2 = atomicLong.get();
                        long nanoTime = System.nanoTime();
                        char c3 = c2;
                        long[] jArr3 = jArr2;
                        fy6.a(new gcc(k78Var.c, jy6Var, cn.p), dArr3[0], dArr3[1], M, M2);
                        jArr[0] = (System.nanoTime() - nanoTime) + jArr[0];
                        jArr3[0] = (atomicLong.get() - j2) + jArr3[0];
                        gcc gccVar = new gcc(k78Var.c, jy6Var, cn.p);
                        long nanoTime2 = System.nanoTime();
                        fy6.a(gccVar, dArr3[0], dArr3[1], M, M2);
                        jArr[1] = (System.nanoTime() - nanoTime2) + jArr[1];
                        long nanoTime3 = System.nanoTime();
                        fy6.a(gccVar, dArr3[0], dArr3[1], M, M2);
                        jArr[c3] = (System.nanoTime() - nanoTime3) + jArr[c3];
                        long j3 = atomicLong.get();
                        long nanoTime4 = System.nanoTime();
                        bitmap = fy6.a(new gcc(k78Var.c, jy6Var, cn.p), dArr3[0] + 0.0054d, dArr3[1], M, M2);
                        jArr[3] = (System.nanoTime() - nanoTime4) + jArr[3];
                        jArr3[1] = (atomicLong.get() - j3) + jArr3[1];
                        i5++;
                        jArr2 = jArr3;
                        dArr2 = dArr2;
                        length = length;
                        c = c;
                        c2 = c3;
                    }
                    char c4 = c;
                    char c5 = c2;
                    long[] jArr4 = jArr2;
                    int length2 = dArr2.length;
                    Locale locale = Locale.US;
                    Integer valueOf = Integer.valueOf(M);
                    Integer valueOf2 = Integer.valueOf(M2);
                    Integer valueOf3 = Integer.valueOf(length2);
                    r15 = 1;
                    double d = length2;
                    try {
                        Double valueOf4 = Double.valueOf((jArr[0] / 1000000.0d) / d);
                        Double valueOf5 = Double.valueOf((jArr4[0] / 1024.0d) / d);
                        Double valueOf6 = Double.valueOf((jArr[1] / 1000000.0d) / d);
                        Double valueOf7 = Double.valueOf((jArr[c5] / 1000000.0d) / d);
                        Double valueOf8 = Double.valueOf((jArr[3] / 1000000.0d) / d);
                        Double valueOf9 = Double.valueOf((jArr4[1] / 1024.0d) / d);
                        Object[] objArr = new Object[9];
                        objArr[0] = valueOf;
                        objArr[1] = valueOf2;
                        objArr[c5] = valueOf3;
                        objArr[3] = valueOf4;
                        objArr[c4] = valueOf5;
                        objArr[5] = valueOf6;
                        objArr[6] = valueOf7;
                        objArr[7] = valueOf8;
                        objArr[8] = valueOf9;
                        String format = String.format(locale, "preview %dx%d, %d places:%n cold %.0f ms, %.0f KB%n disk %.0f ms, memory %.0f ms%n 600m away %.0f ms, %.0f KB", objArr);
                        Log.i("OfflineMap", format.replace('\n', ' '));
                        cn.g3(new vn7(k78Var, format, bitmap, (byte) 27));
                        return;
                    } catch (Throwable th) {
                        th = th;
                        tk4.g(th, r15);
                        cn.g3(new j78(k78Var, th, r15));
                        return;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    r15 = 1;
                }
        }
    }
}
