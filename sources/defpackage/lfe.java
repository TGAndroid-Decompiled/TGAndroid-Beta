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
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
public final class lfe implements Runnable {
    public final byte a;
    public final boolean b;
    public final Object c;

    public lfe(byte b, Object obj, boolean z) {
        this.a = b;
        this.c = obj;
        this.b = z;
    }

    private final void a() {
        hk4 hk4Var = (hk4) this.c;
        boolean z = this.b;
        for (Map.Entry entry : hk4Var.h.entrySet()) {
            am4 am4Var = (am4) entry.getValue();
            if (am4Var.m == 1) {
                Utilities.d.b(new lfe((byte) 18, am4Var, z));
                an.h3(new wl4(am4Var, (byte) 2));
            }
        }
        for (Map.Entry entry2 : hk4Var.n.entrySet()) {
            am4 am4Var2 = (am4) entry2.getValue();
            if (am4Var2.m == 1) {
                Utilities.d.b(new lfe((byte) 18, am4Var2, z));
                an.h3(new wl4(am4Var2, (byte) 2));
            }
        }
    }

    private final void b() {
        int i;
        am4 am4Var = (am4) this.c;
        SparseIntArray sparseIntArray = am4Var.p;
        boolean z = am4Var.i;
        boolean z2 = this.b;
        if (z != z2) {
            am4Var.i = z2;
            if (a41.a) {
                mk4.b("network changed to slow = " + am4Var.i);
            }
            int i2 = 0;
            while (true) {
                i = 1;
                if (i2 >= sparseIntArray.size()) {
                    break;
                }
                ConnectionsManager.getInstance(am4Var.a).cancelRequest(sparseIntArray.valueAt(i2), true);
                i2++;
            }
            sparseIntArray.clear();
            am4Var.b();
            am4Var.b = false;
            am4Var.c = false;
            am4Var.k = 0;
            am4Var.r = 0;
            am4Var.v = 0L;
            am4Var.w = 0L;
            am4Var.x = 0;
            am4Var.y = null;
            am4Var.z = null;
            am4Var.A = null;
            am4Var.K = 0;
            Arrays.fill(am4Var.g, 0);
            am4Var.N = 0;
            am4Var.P = false;
            am4Var.Q.clear();
            am4Var.d++;
            if (!am4Var.i) {
                i = 8;
            }
            for (int i3 = 0; i3 < i; i3++) {
                am4Var.d();
            }
        }
    }

    private final void c() {
        lq6 lq6Var = (lq6) this.c;
        boolean z = this.b;
        if (!z) {
            lq6Var.O = Boolean.FALSE;
        }
        if (!lq6Var.b.isEmpty()) {
            if (z) {
                try {
                    ((t63) a.i()).getLastLocation(new eq6(lq6Var, (byte) 0));
                    ((t63) a.i()).requestLocationUpdates(lq6Var.R, lq6Var.r);
                    return;
                } catch (Throwable th) {
                    mk4.g(th, true);
                    return;
                }
            }
            lq6Var.p();
        }
    }

    private final void d() {
        xu6 xu6Var = (xu6) this.c;
        if (!this.b) {
            xu6Var.a0.setVisibility(8);
        }
    }

    private final void e() {
        TLRPC.TL_chatInviteImporter tL_chatInviteImporter;
        boolean z;
        ie7 ie7Var = (ie7) this.c;
        ArrayList arrayList = ie7Var.c;
        boolean isEmpty = TextUtils.isEmpty(ie7Var.t);
        String str = ie7Var.t;
        ie7Var.w = true;
        ie7Var.A = false;
        zd7 zd7Var = null;
        if (isEmpty && !arrayList.isEmpty()) {
            tL_chatInviteImporter = (TLRPC.TL_chatInviteImporter) w50.g(1, arrayList);
        } else {
            tL_chatInviteImporter = null;
        }
        if (tL_chatInviteImporter == null) {
            z = true;
        } else {
            z = false;
        }
        if (isEmpty && z && this.b) {
            zd7Var = new zd7(ie7Var, (byte) 1);
        }
        if (isEmpty) {
            an.i3(zd7Var, 300L);
        }
        yd7 yd7Var = ie7Var.i;
        long j = ie7Var.j;
        LongSparseArray longSparseArray = ie7Var.d;
        ae7 ae7Var = new ae7(ie7Var, isEmpty, zd7Var, str, z);
        yd7Var.getClass();
        boolean isEmpty2 = TextUtils.isEmpty(str);
        ?? tLMethod = new TLMethod();
        tLMethod.peer = kq7.w1(yd7Var.currentAccount).n1(-j);
        tLMethod.requested = true;
        tLMethod.limit = 30;
        if (!isEmpty2) {
            tLMethod.q = str;
        }
        if (tL_chatInviteImporter == null) {
            tLMethod.offset_user = new TLRPC.TL_inputUserEmpty();
        } else {
            tLMethod.offset_user = yd7Var.getMessagesController().u1((TLRPC.User) longSparseArray.get(tL_chatInviteImporter.user_id));
            tLMethod.offset_date = tL_chatInviteImporter.date;
        }
        ie7Var.v = yd7Var.getConnectionsManager().sendRequest(tLMethod, new jv0(yd7Var, tL_chatInviteImporter, isEmpty2, j, ae7Var, (byte) 2));
    }

    private final void f() {
        kq7 kq7Var = (kq7) this.c;
        kq7Var.M0 = null;
        kq7Var.N0.clear();
        kq7Var.getNotificationCenter().k(e38.P2, new Object[0]);
        if (this.b) {
            kq7Var.getNotificationCenter().k(e38.r, new Object[0]);
        }
    }

    @Override
    public final void run() {
        boolean z;
        boolean z2;
        int i;
        nrd z0;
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
                mfe mfeVar = (mfe) this.c;
                boolean z4 = this.b;
                if (mfeVar.b) {
                    synchronized (mfeVar.a) {
                        try {
                            SharedPreferences.Editor edit = mfeVar.j().edit();
                            if (mfeVar.currentAccount == 0) {
                                edit.putInt("selectedAccount", mfe.w0);
                            }
                            edit.putBoolean("registeredForPush", mfeVar.d);
                            edit.putInt("lastSendMessageId", mfeVar.e);
                            edit.putInt("contactsSavedCount", mfeVar.h);
                            edit.putInt("lastBroadcastId", mfeVar.f);
                            edit.putInt("lastContactsSyncTime", mfeVar.r);
                            edit.putInt("lastHintsSyncTime", mfeVar.s);
                            edit.putBoolean("draftsLoaded", mfeVar.w);
                            edit.putBoolean("unreadDialogsLoaded", mfeVar.x);
                            edit.putInt("ratingLoadTime", mfeVar.H);
                            edit.putInt("botRatingLoadTime", mfeVar.I);
                            edit.putInt("botGuestRatingLoadTime", mfeVar.J);
                            edit.putInt("webappRatingLoadTime", mfeVar.K);
                            edit.putBoolean("contactsReimported", mfeVar.L);
                            edit.putInt("loginTime", mfeVar.c0);
                            edit.putBoolean("syncContacts", mfeVar.Y);
                            edit.putBoolean("showCallsTab", mfeVar.a0);
                            edit.putBoolean("suggestContacts", mfeVar.Z);
                            edit.putBoolean("hasSecureData", mfeVar.b0);
                            edit.putBoolean("notificationsSettingsLoaded4", mfeVar.W);
                            edit.putBoolean("notificationsSignUpSettingsLoaded", mfeVar.X);
                            edit.putLong("autoDownloadConfigLoadTime", mfeVar.e0);
                            edit.putBoolean("hasValidDialogLoadIds", mfeVar.M);
                            edit.putInt("sharingMyLocationUntil", mfeVar.U);
                            edit.putInt("lastMyLocationShareTime", mfeVar.V);
                            edit.putBoolean("filtersLoaded", mfeVar.T);
                            edit.putString("premiumGiftsStickerPack", mfeVar.f0);
                            edit.putLong("lastUpdatedPremiumGiftsStickerPack", mfeVar.j0);
                            edit.putString("genericAnimationsStickerPack", mfeVar.h0);
                            edit.putLong("lastUpdatedGenericAnimations", mfeVar.l0);
                            edit.putInt("6migrateOffsetId", mfeVar.N);
                            if (mfeVar.N != -1) {
                                edit.putInt("6migrateOffsetDate", mfeVar.O);
                                edit.putLong("6migrateOffsetUserId", mfeVar.P);
                                edit.putLong("6migrateOffsetChatId", mfeVar.Q);
                                edit.putLong("6migrateOffsetChannelId", mfeVar.R);
                                edit.putLong("6migrateOffsetAccess", mfeVar.S);
                            }
                            TLRPC.TL_help_termsOfService tL_help_termsOfService = mfeVar.d0;
                            if (tL_help_termsOfService != null) {
                                try {
                                    SerializedData serializedData = new SerializedData(tL_help_termsOfService.getObjectSize());
                                    mfeVar.d0.serializeToStream(serializedData);
                                    edit.putString("terms", Base64.encodeToString(serializedData.toByteArray(), 0));
                                    serializedData.cleanup();
                                } catch (Exception unused) {
                                }
                            } else {
                                edit.remove("terms");
                            }
                            pxa.z();
                            if (mfeVar.y != null) {
                                SerializedData serializedData2 = new SerializedData();
                                mfeVar.y.serializeToStream(serializedData2);
                                edit.putString("tmpPassword", Base64.encodeToString(serializedData2.toByteArray(), 0));
                                serializedData2.cleanup();
                            } else {
                                edit.remove("tmpPassword");
                            }
                            if (mfeVar.c != null) {
                                if (z4) {
                                    SerializedData serializedData3 = new SerializedData();
                                    mfeVar.c.serializeToStream(serializedData3);
                                    edit.putString("user", Base64.encodeToString(serializedData3.toByteArray(), 0));
                                    serializedData3.cleanup();
                                }
                            } else {
                                edit.remove("user");
                            }
                            edit.apply();
                        } catch (Exception e) {
                            mk4.g(e, true);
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
                String str2 = ghe.a;
                td4 td4Var = ((nd4) ((f60) ((sa7) this.c).c)).a;
                if (td4Var.d0 != z7) {
                    td4Var.d0 = z7;
                    td4Var.m.e(23, new kd4((byte) 1, z7));
                    return;
                }
                return;
            case 4:
                yt0 yt0Var = (yt0) this.c;
                boolean z8 = this.b;
                tya tyaVar = yt0Var.J;
                if (z8) {
                    new bu0(tyaVar.a, qo6.M0(2131746257, null), new yi2(tyaVar, (byte) 7)).show();
                    return;
                } else {
                    tyaVar.b(yt0Var.a.E);
                    return;
                }
            case 5:
                nz0 nz0Var = (nz0) this.c;
                boolean z9 = this.b;
                lz0 lz0Var = nz0Var.I;
                fz0 fz0Var = nz0Var.H;
                if (fz0Var.getWebView() != null) {
                    fz0Var.getWebView().animate().cancel();
                    fz0Var.getWebView().animate().alpha(0.0f).start();
                }
                lz0Var.setLoadProgress(0.0f);
                lz0Var.setAlpha(1.0f);
                lz0Var.setVisibility(0);
                if (!z9) {
                    user = kq7.w1(nz0Var.L).b2(Long.valueOf(nz0Var.M));
                }
                fz0Var.setBotUser(user);
                if (!z9) {
                    fz0Var.p(nz0Var.L, nz0Var.M);
                }
                e38.f(fz0Var.Q).d(new sw0(fz0Var, (byte) 1));
                return;
            case 6:
                boolean z10 = this.b;
                q21 q21Var = ((z21) this.c).d;
                boolean z11 = !z10;
                q21Var.getClass();
                if (z11) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                q21Var.y = z2;
                return;
            case 7:
                ((CameraController) this.c).lambda$recordVideo$11(this.b);
                return;
            case 8:
                Context context = (Context) this.c;
                if (this.b) {
                    i = 2131752984;
                } else {
                    i = 2131748026;
                }
                g31.u(context, qo6.M0(i, null));
                return;
            case 9:
                boolean z12 = this.b;
                czb czbVar = ((bw1) this.c).b.w1;
                if (czbVar != null && z12) {
                    czbVar.setVisibility(8);
                    return;
                }
                return;
            case 10:
                jc2 jc2Var = (jc2) this.c;
                if (this.b) {
                    ((nc2) jc2Var.x.c).w.setVisibility(4);
                    return;
                }
                return;
            case 11:
                cd2 cd2Var = (cd2) this.c;
                cd2Var.B0.autotranslation = this.b;
                cd2Var.getMessagesController().h4(cd2Var.B0, false);
                return;
            case 12:
                ti2 ti2Var = (ti2) this.c;
                boolean z13 = this.b;
                ri2 ri2Var = ti2Var.p1;
                if (ri2Var != null && ri2Var.d != null && !ti2Var.L) {
                    ti2Var.K0(z13, true);
                    if (ti2Var.E1 != null) {
                        ti2Var.H1 = true;
                        if (!ti2Var.F0()) {
                            wallPaper = ti2Var.q1.g;
                        }
                        TLRPC.WallPaper wallPaper2 = wallPaper;
                        b64 b64Var = ti2Var.E1.a;
                        boolean z14 = b64Var.a;
                        px1 px1Var = ti2Var.q1;
                        if (z14) {
                            px1Var.s(null, wallPaper2, false, Boolean.valueOf(z13), false);
                        } else {
                            px1Var.s(b64Var, wallPaper2, false, Boolean.valueOf(z13), false);
                        }
                    }
                    if (an.S1() && (z0 = ti2.z0(z13)) != null && z0 != ord.I) {
                        if (z13 != ti2Var.s1) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        ti2Var.b2 = z3;
                        ti2Var.O0(z0);
                    }
                    if (ri2Var.d != null) {
                        for (int i3 = 0; i3 < ri2Var.d.size(); i3++) {
                            ((si2) ri2Var.d.get(i3)).c = z13 ? 1 : 0;
                        }
                        ri2Var.f();
                        return;
                    }
                    return;
                }
                return;
            case 13:
                ((qt2) this.c).f(this.b, false);
                return;
            case 14:
                ((ConnectionsManager) this.c).lambda$setIsUpdating$19(this.b);
                return;
            case 15:
                zp3 zp3Var = (zp3) this.c;
                boolean z15 = this.b;
                Activity parentActivity = zp3Var.getParentActivity();
                if (z15) {
                    j = zp3Var.getUserConfig().e();
                } else {
                    j = -1;
                }
                dl.I(parentActivity, j, new dp3(zp3Var), zp3Var.getResourceProvider());
                return;
            case 16:
                u54 u54Var = (u54) this.c;
                if (!this.b) {
                    u54Var.H.setVisibility(8);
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
                wm4 wm4Var = (wm4) this.c;
                wm4Var.k0(wm4Var.S, this.b);
                return;
            case 20:
                hw4 hw4Var = (hw4) this.c;
                hw4Var.V0(hw4Var.s2, this.b);
                return;
            case 21:
                y25 y25Var = (y25) this.c;
                if (!this.b) {
                    y25Var.M.setVisibility(8);
                    return;
                }
                return;
            case 22:
                wq5 wq5Var = (wq5) this.c;
                if (!this.b) {
                    wq5Var.r.setVisibility(8);
                    return;
                }
                return;
            case 23:
                boolean z16 = this.b;
                lp3 lp3Var = ((zm6) this.c).b;
                if (z16) {
                    i2 = 0;
                } else {
                    i2 = 8;
                }
                lp3Var.setVisibility(i2);
                return;
            case 24:
                xp6 xp6Var = (xp6) this.c;
                if (!this.b) {
                    xp6Var.b.setVisibility(8);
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
                f78 f78Var = (f78) this.c;
                boolean z17 = this.b;
                try {
                    HashMap hashMap = (HashMap) f78Var.c.e;
                    if (!z17) {
                        str = "style.json";
                    } else {
                        str = "style-dark.json";
                    }
                    String str3 = (String) hashMap.get(str);
                    if (str3 == null) {
                        str3 = (String) hashMap.get("style.json");
                    }
                    cy6 cy6Var = new cy6(str3);
                    int M = an.M(277.0f);
                    int M2 = an.M(195.0f);
                    long[] jArr = new long[4];
                    char c2 = 2;
                    long[] jArr2 = new long[2];
                    double[][][] dArr = f78.h;
                    int i4 = f78.n;
                    f78.n = i4 + 1;
                    double[][] dArr2 = dArr[i4 % 3];
                    int length = dArr2.length;
                    int i5 = 0;
                    while (i5 < length) {
                        double[] dArr3 = dArr2[i5];
                        AtomicLong atomicLong = ux6.r;
                        long j2 = atomicLong.get();
                        long nanoTime = System.nanoTime();
                        char c3 = c2;
                        long[] jArr3 = jArr2;
                        yx6.a(new kvd(f78Var.c, cy6Var, an.p), dArr3[0], dArr3[1], M, M2);
                        jArr[0] = (System.nanoTime() - nanoTime) + jArr[0];
                        jArr3[0] = (atomicLong.get() - j2) + jArr3[0];
                        kvd kvdVar = new kvd(f78Var.c, cy6Var, an.p);
                        long nanoTime2 = System.nanoTime();
                        yx6.a(kvdVar, dArr3[0], dArr3[1], M, M2);
                        jArr[1] = (System.nanoTime() - nanoTime2) + jArr[1];
                        long nanoTime3 = System.nanoTime();
                        yx6.a(kvdVar, dArr3[0], dArr3[1], M, M2);
                        jArr[c3] = (System.nanoTime() - nanoTime3) + jArr[c3];
                        long j3 = atomicLong.get();
                        long nanoTime4 = System.nanoTime();
                        bitmap = yx6.a(new kvd(f78Var.c, cy6Var, an.p), dArr3[0] + 0.0054d, dArr3[1], M, M2);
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
                        an.h3(new rn7(f78Var, format, bitmap, (byte) 27));
                        return;
                    } catch (Throwable th) {
                        th = th;
                        mk4.g(th, r15);
                        an.h3(new e78(f78Var, th, r15));
                        return;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    r15 = 1;
                }
        }
    }
}
