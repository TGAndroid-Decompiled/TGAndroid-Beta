package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Base64;
import android.util.LongSparseArray;
import android.util.SparseIntArray;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Map;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.messenger.camera.CameraController;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLRPC;
public final class tic implements Runnable {
    public final byte a;
    public final boolean b;
    public final Object c;

    public tic(byte b, Object obj, boolean z) {
        this.a = b;
        this.c = obj;
        this.b = z;
    }

    @Override
    public final void run() {
        int i;
        rvb y0;
        long j;
        TLRPC.TL_chatInviteImporter tL_chatInviteImporter;
        boolean z;
        TLRPC.User user = null;
        r3 = null;
        r3 = null;
        k57 k57Var = null;
        TLRPC.WallPaper wallPaper = null;
        int i2 = 8;
        boolean z2 = true;
        int i3 = 0;
        switch (this.a) {
            case 0:
                uic uicVar = (uic) this.c;
                boolean z3 = this.b;
                if (uicVar.b) {
                    synchronized (uicVar.a) {
                        try {
                            SharedPreferences.Editor edit = uicVar.j().edit();
                            if (uicVar.currentAccount == 0) {
                                edit.putInt("selectedAccount", uic.t0);
                            }
                            edit.putBoolean("registeredForPush", uicVar.d);
                            edit.putInt("lastSendMessageId", uicVar.e);
                            edit.putInt("contactsSavedCount", uicVar.h);
                            edit.putInt("lastBroadcastId", uicVar.f);
                            edit.putInt("lastContactsSyncTime", uicVar.r);
                            edit.putInt("lastHintsSyncTime", uicVar.s);
                            edit.putBoolean("draftsLoaded", uicVar.w);
                            edit.putBoolean("unreadDialogsLoaded", uicVar.x);
                            edit.putInt("ratingLoadTime", uicVar.E);
                            edit.putInt("botRatingLoadTime", uicVar.F);
                            edit.putInt("botGuestRatingLoadTime", uicVar.G);
                            edit.putInt("webappRatingLoadTime", uicVar.H);
                            edit.putBoolean("contactsReimported", uicVar.I);
                            edit.putInt("loginTime", uicVar.Z);
                            edit.putBoolean("syncContacts", uicVar.V);
                            edit.putBoolean("showCallsTab", uicVar.X);
                            edit.putBoolean("suggestContacts", uicVar.W);
                            edit.putBoolean("hasSecureData", uicVar.Y);
                            edit.putBoolean("notificationsSettingsLoaded4", uicVar.T);
                            edit.putBoolean("notificationsSignUpSettingsLoaded", uicVar.U);
                            edit.putLong("autoDownloadConfigLoadTime", uicVar.b0);
                            edit.putBoolean("hasValidDialogLoadIds", uicVar.J);
                            edit.putInt("sharingMyLocationUntil", uicVar.R);
                            edit.putInt("lastMyLocationShareTime", uicVar.S);
                            edit.putBoolean("filtersLoaded", uicVar.Q);
                            edit.putString("premiumGiftsStickerPack", uicVar.c0);
                            edit.putLong("lastUpdatedPremiumGiftsStickerPack", uicVar.g0);
                            edit.putString("genericAnimationsStickerPack", uicVar.e0);
                            edit.putLong("lastUpdatedGenericAnimations", uicVar.i0);
                            edit.putInt("6migrateOffsetId", uicVar.K);
                            if (uicVar.K != -1) {
                                edit.putInt("6migrateOffsetDate", uicVar.L);
                                edit.putLong("6migrateOffsetUserId", uicVar.M);
                                edit.putLong("6migrateOffsetChatId", uicVar.N);
                                edit.putLong("6migrateOffsetChannelId", uicVar.O);
                                edit.putLong("6migrateOffsetAccess", uicVar.P);
                            }
                            TLRPC.TL_help_termsOfService tL_help_termsOfService = uicVar.a0;
                            if (tL_help_termsOfService != null) {
                                try {
                                    SerializedData serializedData = new SerializedData(tL_help_termsOfService.getObjectSize());
                                    uicVar.a0.serializeToStream(serializedData);
                                    edit.putString("terms", Base64.encodeToString(serializedData.toByteArray(), 0));
                                    serializedData.cleanup();
                                } catch (Exception unused) {
                                }
                            } else {
                                edit.remove("terms");
                            }
                            fma.x();
                            if (uicVar.y != null) {
                                SerializedData serializedData2 = new SerializedData();
                                uicVar.y.serializeToStream(serializedData2);
                                edit.putString("tmpPassword", Base64.encodeToString(serializedData2.toByteArray(), 0));
                                serializedData2.cleanup();
                            } else {
                                edit.remove("tmpPassword");
                            }
                            if (uicVar.c != null) {
                                if (z3) {
                                    SerializedData serializedData3 = new SerializedData();
                                    uicVar.c.serializeToStream(serializedData3);
                                    edit.putString("user", Base64.encodeToString(serializedData3.toByteArray(), 0));
                                    serializedData3.cleanup();
                                }
                            } else {
                                edit.remove("user");
                            }
                            edit.apply();
                        } catch (Exception e) {
                            if4.g(e, true);
                        }
                    }
                    return;
                }
                return;
            case 1:
                b1 b1Var = (b1) this.c;
                boolean z4 = this.b;
                b1Var.H2 = null;
                b1Var.F2 = z4;
                if (z4) {
                    b1Var.G2 = SystemClock.uptimeMillis();
                }
                b1Var.x2.setLoading(z4);
                return;
            case 2:
                t7 t7Var = (t7) this.c;
                boolean z5 = this.b;
                t7Var.M = null;
                if (t7Var.getParent() != null) {
                    t7Var.getParent().requestDisallowInterceptTouchEvent(true);
                }
                if (z5) {
                    t7Var.performHapticFeedback(0);
                }
                t7Var.U(null, null);
                t7Var.r0 = true;
                return;
            case 3:
                boolean z6 = this.b;
                String str = dkc.a;
                x84 x84Var = ((s84) ((r40) ((fj2) this.c).c)).a;
                if (x84Var.d0 != z6) {
                    x84Var.d0 = z6;
                    x84Var.m.e(23, new p84((byte) 1, z6));
                    return;
                }
                return;
            case 4:
                js0 js0Var = (js0) this.c;
                boolean z7 = this.b;
                lna lnaVar = js0Var.a0;
                if (z7) {
                    new ms0(lnaVar.a, fg6.M0(2131746368, null), new og2(lnaVar, (byte) 8)).show();
                    return;
                } else {
                    lnaVar.b(js0Var.a.E);
                    return;
                }
            case 5:
                ay0 ay0Var = (ay0) this.c;
                boolean z8 = this.b;
                yx0 yx0Var = ay0Var.F;
                sx0 sx0Var = ay0Var.E;
                if (sx0Var.getWebView() != null) {
                    sx0Var.getWebView().animate().cancel();
                    sx0Var.getWebView().animate().alpha(0.0f).start();
                }
                yx0Var.setLoadProgress(0.0f);
                yx0Var.setAlpha(1.0f);
                yx0Var.setVisibility(0);
                if (!z8) {
                    user = qh7.s1(ay0Var.I).X1(Long.valueOf(ay0Var.J));
                }
                sx0Var.setBotUser(user);
                if (!z8) {
                    sx0Var.p(ay0Var.I, ay0Var.J);
                }
                yt7.f(sx0Var.N).d(new fv0(sx0Var, (byte) 1));
                return;
            case 6:
                boolean z9 = this.b;
                b11 b11Var = ((k11) this.c).d;
                boolean z10 = !z9;
                b11Var.getClass();
                if (!z10) {
                    z2 = false;
                }
                b11Var.y = z2;
                return;
            case 7:
                ((CameraController) this.c).lambda$recordVideo$11(this.b);
                return;
            case 8:
                Context context = (Context) this.c;
                if (this.b) {
                    i = 2131753015;
                } else {
                    i = 2131748136;
                }
                q11.u(context, fg6.M0(i, null));
                return;
            case 9:
                boolean z11 = this.b;
                rmb rmbVar = ((ru1) this.c).b.s1;
                if (rmbVar != null && z11) {
                    rmbVar.setVisibility(8);
                    return;
                }
                return;
            case 10:
                ia2 ia2Var = (ia2) this.c;
                if (this.b) {
                    ((ma2) ia2Var.x.c).w.setVisibility(4);
                    return;
                }
                return;
            case 11:
                za2 za2Var = (za2) this.c;
                za2Var.x0.autotranslation = this.b;
                za2Var.getMessagesController().b4(za2Var.x0, false);
                return;
            case 12:
                jg2 jg2Var = (jg2) this.c;
                boolean z12 = this.b;
                hg2 hg2Var = jg2Var.m1;
                if (hg2Var != null && hg2Var.d != null && !jg2Var.I) {
                    jg2Var.J0(z12, true);
                    if (jg2Var.B1 != null) {
                        jg2Var.E1 = true;
                        if (!jg2Var.E0()) {
                            wallPaper = jg2Var.n1.g;
                        }
                        TLRPC.WallPaper wallPaper2 = wallPaper;
                        m14 m14Var = jg2Var.B1.a;
                        boolean z13 = m14Var.a;
                        ew1 ew1Var = jg2Var.n1;
                        if (z13) {
                            ew1Var.r(null, wallPaper2, false, Boolean.valueOf(z12), false);
                        } else {
                            ew1Var.r(m14Var, wallPaper2, false, Boolean.valueOf(z12), false);
                        }
                    }
                    if (ul.Q1() && (y0 = jg2.y0(z12)) != null && y0 != svb.I) {
                        if (z12 == jg2Var.p1) {
                            z2 = false;
                        }
                        jg2Var.Y1 = z2;
                        jg2Var.N0(y0);
                    }
                    if (hg2Var.d != null) {
                        while (i3 < hg2Var.d.size()) {
                            ((ig2) hg2Var.d.get(i3)).c = z12 ? 1 : 0;
                            i3++;
                        }
                        hg2Var.f();
                        return;
                    }
                    return;
                }
                return;
            case 13:
                ((ar2) this.c).f(this.b, false);
                return;
            case 14:
                ((ConnectionsManager) this.c).lambda$setIsUpdating$22(this.b);
                return;
            case 15:
                xl3 xl3Var = (xl3) this.c;
                boolean z14 = this.b;
                Activity parentActivity = xl3Var.getParentActivity();
                if (z14) {
                    j = xl3Var.getUserConfig().e();
                } else {
                    j = -1;
                }
                xj.I(parentActivity, j, new bl3(xl3Var), xl3Var.getResourceProvider());
                return;
            case 16:
                f14 f14Var = (f14) this.c;
                if (!this.b) {
                    f14Var.E.setVisibility(8);
                    return;
                }
                return;
            case 17:
                df4 df4Var = (df4) this.c;
                boolean z15 = this.b;
                for (Map.Entry entry : df4Var.h.entrySet()) {
                    ug4 ug4Var = (ug4) entry.getValue();
                    if (ug4Var.m == 1) {
                        Utilities.d.b(new tic((byte) 18, ug4Var, z15));
                        ul.e3(new qg4(ug4Var, (byte) 2));
                    }
                }
                for (Map.Entry entry2 : df4Var.n.entrySet()) {
                    ug4 ug4Var2 = (ug4) entry2.getValue();
                    if (ug4Var2.m == 1) {
                        Utilities.d.b(new tic((byte) 18, ug4Var2, z15));
                        ul.e3(new qg4(ug4Var2, (byte) 2));
                    }
                }
                return;
            case 18:
                ug4 ug4Var3 = (ug4) this.c;
                boolean z16 = this.b;
                SparseIntArray sparseIntArray = ug4Var3.p;
                if (ug4Var3.i != z16) {
                    ug4Var3.i = z16;
                    if (j21.a) {
                        if4.b("network changed to slow = " + ug4Var3.i);
                    }
                    for (int i4 = 0; i4 < sparseIntArray.size(); i4++) {
                        ConnectionsManager.getInstance(ug4Var3.a).cancelRequest(sparseIntArray.valueAt(i4), true);
                    }
                    sparseIntArray.clear();
                    ug4Var3.b();
                    ug4Var3.b = false;
                    ug4Var3.c = false;
                    ug4Var3.k = 0;
                    ug4Var3.r = 0;
                    ug4Var3.v = 0L;
                    ug4Var3.w = 0L;
                    ug4Var3.x = 0;
                    ug4Var3.y = null;
                    ug4Var3.z = null;
                    ug4Var3.A = null;
                    ug4Var3.K = 0;
                    Arrays.fill(ug4Var3.g, 0);
                    ug4Var3.N = 0;
                    ug4Var3.P = false;
                    ug4Var3.Q.clear();
                    ug4Var3.d++;
                    if (ug4Var3.i) {
                        i2 = 1;
                    }
                    while (i3 < i2) {
                        ug4Var3.d();
                        i3++;
                    }
                    return;
                }
                return;
            case 19:
                rh4 rh4Var = (rh4) this.c;
                rh4Var.c0(rh4Var.P, this.b);
                return;
            case 20:
                tq4 tq4Var = (tq4) this.c;
                tq4Var.U0(tq4Var.p2, this.b);
                return;
            case 21:
                dx4 dx4Var = (dx4) this.c;
                if (!this.b) {
                    dx4Var.J.setVisibility(8);
                    return;
                }
                return;
            case 22:
                dj5 dj5Var = (dj5) this.c;
                if (!this.b) {
                    dj5Var.r.setVisibility(8);
                    return;
                }
                return;
            case 23:
                boolean z17 = this.b;
                jl3 jl3Var = ((oe6) this.c).b;
                if (z17) {
                    i2 = 0;
                }
                jl3Var.setVisibility(i2);
                return;
            case 24:
                lh6 lh6Var = (lh6) this.c;
                if (!this.b) {
                    lh6Var.b.setVisibility(8);
                    return;
                }
                return;
            case 25:
                zh6 zh6Var = (zh6) this.c;
                boolean z18 = this.b;
                if (!z18) {
                    zh6Var.L = Boolean.FALSE;
                }
                if (!zh6Var.b.isEmpty()) {
                    if (z18) {
                        try {
                            ((uo3) a.i()).getLastLocation(new sh6(zh6Var, (byte) 0));
                            ((uo3) a.i()).requestLocationUpdates(zh6Var.O, zh6Var.r);
                            return;
                        } catch (Throwable th) {
                            if4.g(th, true);
                            return;
                        }
                    }
                    zh6Var.p();
                    return;
                }
                return;
            case 26:
                im6 im6Var = (im6) this.c;
                if (!this.b) {
                    im6Var.X.setVisibility(8);
                    return;
                }
                return;
            case 27:
                t57 t57Var = (t57) this.c;
                boolean z19 = this.b;
                ArrayList arrayList = t57Var.c;
                boolean isEmpty = TextUtils.isEmpty(t57Var.t);
                String str2 = t57Var.t;
                t57Var.w = true;
                t57Var.A = false;
                if (isEmpty && !arrayList.isEmpty()) {
                    tL_chatInviteImporter = (TLRPC.TL_chatInviteImporter) f10.g(1, arrayList);
                } else {
                    tL_chatInviteImporter = null;
                }
                if (tL_chatInviteImporter == null) {
                    z = true;
                } else {
                    z = false;
                }
                if (isEmpty && z && z19) {
                    k57Var = new k57(t57Var, (byte) 1);
                }
                k57 k57Var2 = k57Var;
                if (isEmpty) {
                    ul.f3(k57Var2, 300L);
                }
                j57 j57Var = t57Var.i;
                long j2 = t57Var.j;
                LongSparseArray longSparseArray = t57Var.d;
                l57 l57Var = new l57(t57Var, isEmpty, k57Var2, str2, z);
                j57Var.getClass();
                boolean isEmpty2 = TextUtils.isEmpty(str2);
                TLRPC.TL_messages_getChatInviteImporters tL_messages_getChatInviteImporters = new TLRPC.TL_messages_getChatInviteImporters();
                tL_messages_getChatInviteImporters.peer = qh7.s1(j57Var.currentAccount).j1(-j2);
                tL_messages_getChatInviteImporters.requested = true;
                tL_messages_getChatInviteImporters.limit = 30;
                if (!isEmpty2) {
                    tL_messages_getChatInviteImporters.q = str2;
                    tL_messages_getChatInviteImporters.flags |= 4;
                }
                if (tL_chatInviteImporter == null) {
                    tL_messages_getChatInviteImporters.offset_user = new TLRPC.TL_inputUserEmpty();
                } else {
                    tL_messages_getChatInviteImporters.offset_user = j57Var.getMessagesController().q1((TLRPC.User) longSparseArray.get(tL_chatInviteImporter.user_id));
                    tL_messages_getChatInviteImporters.offset_date = tL_chatInviteImporter.date;
                }
                t57Var.v = j57Var.getConnectionsManager().sendRequest(tL_messages_getChatInviteImporters, new vt0(j57Var, tL_chatInviteImporter, isEmpty2, j2, l57Var, (byte) 2));
                return;
            case 28:
                qh7 qh7Var = (qh7) this.c;
                boolean z20 = this.b;
                qh7Var.J0 = null;
                qh7Var.K0.clear();
                qh7Var.getNotificationCenter().k(186, new Object[0]);
                if (z20) {
                    qh7Var.getNotificationCenter().k(3, new Object[0]);
                    return;
                }
                return;
            default:
                q38 q38Var = (q38) this.c;
                if (!this.b) {
                    q38Var.x0.setVisibility(8);
                    return;
                }
                return;
        }
    }
}
