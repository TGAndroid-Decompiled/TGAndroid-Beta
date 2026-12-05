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
public final class mic implements Runnable {
    public final byte a;
    public final boolean b;
    public final Object c;

    public mic(byte b, Object obj, boolean z) {
        this.a = b;
        this.c = obj;
        this.b = z;
    }

    @Override
    public final void run() {
        int i;
        kvb y0;
        long j;
        TLRPC.TL_chatInviteImporter tL_chatInviteImporter;
        boolean z;
        TLRPC.User user = null;
        r3 = null;
        r3 = null;
        e57 e57Var = null;
        TLRPC.WallPaper wallPaper = null;
        int i2 = 8;
        boolean z2 = true;
        int i3 = 0;
        switch (this.a) {
            case 0:
                nic nicVar = (nic) this.c;
                boolean z3 = this.b;
                if (nicVar.b) {
                    synchronized (nicVar.a) {
                        try {
                            SharedPreferences.Editor edit = nicVar.j().edit();
                            if (nicVar.currentAccount == 0) {
                                edit.putInt("selectedAccount", nic.t0);
                            }
                            edit.putBoolean("registeredForPush", nicVar.d);
                            edit.putInt("lastSendMessageId", nicVar.e);
                            edit.putInt("contactsSavedCount", nicVar.h);
                            edit.putInt("lastBroadcastId", nicVar.f);
                            edit.putInt("lastContactsSyncTime", nicVar.r);
                            edit.putInt("lastHintsSyncTime", nicVar.s);
                            edit.putBoolean("draftsLoaded", nicVar.w);
                            edit.putBoolean("unreadDialogsLoaded", nicVar.x);
                            edit.putInt("ratingLoadTime", nicVar.E);
                            edit.putInt("botRatingLoadTime", nicVar.F);
                            edit.putInt("botGuestRatingLoadTime", nicVar.G);
                            edit.putInt("webappRatingLoadTime", nicVar.H);
                            edit.putBoolean("contactsReimported", nicVar.I);
                            edit.putInt("loginTime", nicVar.Z);
                            edit.putBoolean("syncContacts", nicVar.V);
                            edit.putBoolean("showCallsTab", nicVar.X);
                            edit.putBoolean("suggestContacts", nicVar.W);
                            edit.putBoolean("hasSecureData", nicVar.Y);
                            edit.putBoolean("notificationsSettingsLoaded4", nicVar.T);
                            edit.putBoolean("notificationsSignUpSettingsLoaded", nicVar.U);
                            edit.putLong("autoDownloadConfigLoadTime", nicVar.b0);
                            edit.putBoolean("hasValidDialogLoadIds", nicVar.J);
                            edit.putInt("sharingMyLocationUntil", nicVar.R);
                            edit.putInt("lastMyLocationShareTime", nicVar.S);
                            edit.putBoolean("filtersLoaded", nicVar.Q);
                            edit.putString("premiumGiftsStickerPack", nicVar.c0);
                            edit.putLong("lastUpdatedPremiumGiftsStickerPack", nicVar.g0);
                            edit.putString("genericAnimationsStickerPack", nicVar.e0);
                            edit.putLong("lastUpdatedGenericAnimations", nicVar.i0);
                            edit.putInt("6migrateOffsetId", nicVar.K);
                            if (nicVar.K != -1) {
                                edit.putInt("6migrateOffsetDate", nicVar.L);
                                edit.putLong("6migrateOffsetUserId", nicVar.M);
                                edit.putLong("6migrateOffsetChatId", nicVar.N);
                                edit.putLong("6migrateOffsetChannelId", nicVar.O);
                                edit.putLong("6migrateOffsetAccess", nicVar.P);
                            }
                            TLRPC.TL_help_termsOfService tL_help_termsOfService = nicVar.a0;
                            if (tL_help_termsOfService != null) {
                                try {
                                    SerializedData serializedData = new SerializedData(tL_help_termsOfService.getObjectSize());
                                    nicVar.a0.serializeToStream(serializedData);
                                    edit.putString("terms", Base64.encodeToString(serializedData.toByteArray(), 0));
                                    serializedData.cleanup();
                                } catch (Exception unused) {
                                }
                            } else {
                                edit.remove("terms");
                            }
                            tla.x();
                            if (nicVar.y != null) {
                                SerializedData serializedData2 = new SerializedData();
                                nicVar.y.serializeToStream(serializedData2);
                                edit.putString("tmpPassword", Base64.encodeToString(serializedData2.toByteArray(), 0));
                                serializedData2.cleanup();
                            } else {
                                edit.remove("tmpPassword");
                            }
                            if (nicVar.c != null) {
                                if (z3) {
                                    SerializedData serializedData3 = new SerializedData();
                                    nicVar.c.serializeToStream(serializedData3);
                                    edit.putString("user", Base64.encodeToString(serializedData3.toByteArray(), 0));
                                    serializedData3.cleanup();
                                }
                            } else {
                                edit.remove("user");
                            }
                            edit.apply();
                        } catch (Exception e) {
                            ef4.g(e, true);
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
                s7 s7Var = (s7) this.c;
                boolean z5 = this.b;
                s7Var.M = null;
                if (s7Var.getParent() != null) {
                    s7Var.getParent().requestDisallowInterceptTouchEvent(true);
                }
                if (z5) {
                    s7Var.performHapticFeedback(0);
                }
                s7Var.U(null, null);
                s7Var.r0 = true;
                return;
            case 3:
                boolean z6 = this.b;
                String str = wjc.a;
                t84 t84Var = ((o84) ((m40) ((aj2) this.c).c)).a;
                if (t84Var.d0 != z6) {
                    t84Var.d0 = z6;
                    t84Var.m.e(23, new l84((byte) 1, z6));
                    return;
                }
                return;
            case 4:
                es0 es0Var = (es0) this.c;
                boolean z7 = this.b;
                zma zmaVar = es0Var.a0;
                if (z7) {
                    new hs0(zmaVar.a, ag6.M0(2131746367, null), new jg2(zmaVar, (byte) 8)).show();
                    return;
                } else {
                    zmaVar.b(es0Var.a.E);
                    return;
                }
            case 5:
                vx0 vx0Var = (vx0) this.c;
                boolean z8 = this.b;
                tx0 tx0Var = vx0Var.F;
                nx0 nx0Var = vx0Var.E;
                if (nx0Var.getWebView() != null) {
                    nx0Var.getWebView().animate().cancel();
                    nx0Var.getWebView().animate().alpha(0.0f).start();
                }
                tx0Var.setLoadProgress(0.0f);
                tx0Var.setAlpha(1.0f);
                tx0Var.setVisibility(0);
                if (!z8) {
                    user = kh7.s1(vx0Var.I).X1(Long.valueOf(vx0Var.J));
                }
                nx0Var.setBotUser(user);
                if (!z8) {
                    nx0Var.p(vx0Var.I, vx0Var.J);
                }
                rt7.f(nx0Var.N).d(new av0(nx0Var, (byte) 1));
                return;
            case 6:
                boolean z9 = this.b;
                w01 w01Var = ((f11) this.c).d;
                boolean z10 = !z9;
                w01Var.getClass();
                if (!z10) {
                    z2 = false;
                }
                w01Var.y = z2;
                return;
            case 7:
                ((CameraController) this.c).lambda$recordVideo$11(this.b);
                return;
            case 8:
                Context context = (Context) this.c;
                if (this.b) {
                    i = 2131753014;
                } else {
                    i = 2131748135;
                }
                l11.u(context, ag6.M0(i, null));
                return;
            case 9:
                boolean z11 = this.b;
                jmb jmbVar = ((mu1) this.c).b.s1;
                if (jmbVar != null && z11) {
                    jmbVar.setVisibility(8);
                    return;
                }
                return;
            case 10:
                da2 da2Var = (da2) this.c;
                if (this.b) {
                    ((ha2) da2Var.x.c).w.setVisibility(4);
                    return;
                }
                return;
            case 11:
                ua2 ua2Var = (ua2) this.c;
                ua2Var.x0.autotranslation = this.b;
                ua2Var.getMessagesController().b4(ua2Var.x0, false);
                return;
            case 12:
                eg2 eg2Var = (eg2) this.c;
                boolean z12 = this.b;
                cg2 cg2Var = eg2Var.m1;
                if (cg2Var != null && cg2Var.d != null && !eg2Var.I) {
                    eg2Var.J0(z12, true);
                    if (eg2Var.B1 != null) {
                        eg2Var.E1 = true;
                        if (!eg2Var.E0()) {
                            wallPaper = eg2Var.n1.g;
                        }
                        TLRPC.WallPaper wallPaper2 = wallPaper;
                        i14 i14Var = eg2Var.B1.a;
                        boolean z13 = i14Var.a;
                        zv1 zv1Var = eg2Var.n1;
                        if (z13) {
                            zv1Var.q(null, wallPaper2, false, Boolean.valueOf(z12), false);
                        } else {
                            zv1Var.q(i14Var, wallPaper2, false, Boolean.valueOf(z12), false);
                        }
                    }
                    if (pl.Q1() && (y0 = eg2.y0(z12)) != null && y0 != lvb.I) {
                        if (z12 == eg2Var.p1) {
                            z2 = false;
                        }
                        eg2Var.Y1 = z2;
                        eg2Var.N0(y0);
                    }
                    if (cg2Var.d != null) {
                        while (i3 < cg2Var.d.size()) {
                            ((dg2) cg2Var.d.get(i3)).c = z12 ? 1 : 0;
                            i3++;
                        }
                        cg2Var.f();
                        return;
                    }
                    return;
                }
                return;
            case 13:
                ((wq2) this.c).f(this.b, false);
                return;
            case 14:
                ((ConnectionsManager) this.c).lambda$setIsUpdating$22(this.b);
                return;
            case 15:
                rl3 rl3Var = (rl3) this.c;
                boolean z14 = this.b;
                Activity parentActivity = rl3Var.getParentActivity();
                if (z14) {
                    j = rl3Var.getUserConfig().e();
                } else {
                    j = -1;
                }
                rj.I(parentActivity, j, new vk3(rl3Var), rl3Var.getResourceProvider());
                return;
            case 16:
                b14 b14Var = (b14) this.c;
                if (!this.b) {
                    b14Var.E.setVisibility(8);
                    return;
                }
                return;
            case 17:
                ze4 ze4Var = (ze4) this.c;
                boolean z15 = this.b;
                for (Map.Entry entry : ze4Var.h.entrySet()) {
                    qg4 qg4Var = (qg4) entry.getValue();
                    if (qg4Var.m == 1) {
                        Utilities.d.b(new mic((byte) 18, qg4Var, z15));
                        pl.e3(new mg4(qg4Var, (byte) 2));
                    }
                }
                for (Map.Entry entry2 : ze4Var.n.entrySet()) {
                    qg4 qg4Var2 = (qg4) entry2.getValue();
                    if (qg4Var2.m == 1) {
                        Utilities.d.b(new mic((byte) 18, qg4Var2, z15));
                        pl.e3(new mg4(qg4Var2, (byte) 2));
                    }
                }
                return;
            case 18:
                qg4 qg4Var3 = (qg4) this.c;
                boolean z16 = this.b;
                SparseIntArray sparseIntArray = qg4Var3.p;
                if (qg4Var3.i != z16) {
                    qg4Var3.i = z16;
                    if (e21.a) {
                        ef4.b("network changed to slow = " + qg4Var3.i);
                    }
                    for (int i4 = 0; i4 < sparseIntArray.size(); i4++) {
                        ConnectionsManager.getInstance(qg4Var3.a).cancelRequest(sparseIntArray.valueAt(i4), true);
                    }
                    sparseIntArray.clear();
                    qg4Var3.b();
                    qg4Var3.b = false;
                    qg4Var3.c = false;
                    qg4Var3.k = 0;
                    qg4Var3.r = 0;
                    qg4Var3.v = 0L;
                    qg4Var3.w = 0L;
                    qg4Var3.x = 0;
                    qg4Var3.y = null;
                    qg4Var3.z = null;
                    qg4Var3.A = null;
                    qg4Var3.K = 0;
                    Arrays.fill(qg4Var3.g, 0);
                    qg4Var3.N = 0;
                    qg4Var3.P = false;
                    qg4Var3.Q.clear();
                    qg4Var3.d++;
                    if (qg4Var3.i) {
                        i2 = 1;
                    }
                    while (i3 < i2) {
                        qg4Var3.d();
                        i3++;
                    }
                    return;
                }
                return;
            case 19:
                nh4 nh4Var = (nh4) this.c;
                nh4Var.c0(nh4Var.P, this.b);
                return;
            case 20:
                rq4 rq4Var = (rq4) this.c;
                rq4Var.U0(rq4Var.p2, this.b);
                return;
            case 21:
                yw4 yw4Var = (yw4) this.c;
                if (!this.b) {
                    yw4Var.J.setVisibility(8);
                    return;
                }
                return;
            case 22:
                xi5 xi5Var = (xi5) this.c;
                if (!this.b) {
                    xi5Var.r.setVisibility(8);
                    return;
                }
                return;
            case 23:
                boolean z17 = this.b;
                dl3 dl3Var = ((je6) this.c).b;
                if (z17) {
                    i2 = 0;
                }
                dl3Var.setVisibility(i2);
                return;
            case 24:
                gh6 gh6Var = (gh6) this.c;
                if (!this.b) {
                    gh6Var.b.setVisibility(8);
                    return;
                }
                return;
            case 25:
                uh6 uh6Var = (uh6) this.c;
                boolean z18 = this.b;
                if (!z18) {
                    uh6Var.L = Boolean.FALSE;
                }
                if (!uh6Var.b.isEmpty()) {
                    if (z18) {
                        try {
                            ((oo3) a.i()).getLastLocation(new nh6(uh6Var, (byte) 0));
                            ((oo3) a.i()).requestLocationUpdates(uh6Var.O, uh6Var.r);
                            return;
                        } catch (Throwable th) {
                            ef4.g(th, true);
                            return;
                        }
                    }
                    uh6Var.p();
                    return;
                }
                return;
            case 26:
                dm6 dm6Var = (dm6) this.c;
                if (!this.b) {
                    dm6Var.X.setVisibility(8);
                    return;
                }
                return;
            case 27:
                n57 n57Var = (n57) this.c;
                boolean z19 = this.b;
                ArrayList arrayList = n57Var.c;
                boolean isEmpty = TextUtils.isEmpty(n57Var.t);
                String str2 = n57Var.t;
                n57Var.w = true;
                n57Var.A = false;
                if (isEmpty && !arrayList.isEmpty()) {
                    tL_chatInviteImporter = (TLRPC.TL_chatInviteImporter) a10.g(1, arrayList);
                } else {
                    tL_chatInviteImporter = null;
                }
                if (tL_chatInviteImporter == null) {
                    z = true;
                } else {
                    z = false;
                }
                if (isEmpty && z && z19) {
                    e57Var = new e57(n57Var, (byte) 1);
                }
                e57 e57Var2 = e57Var;
                if (isEmpty) {
                    pl.f3(e57Var2, 300L);
                }
                d57 d57Var = n57Var.i;
                long j2 = n57Var.j;
                LongSparseArray longSparseArray = n57Var.d;
                f57 f57Var = new f57(n57Var, isEmpty, e57Var2, str2, z);
                d57Var.getClass();
                boolean isEmpty2 = TextUtils.isEmpty(str2);
                TLRPC.TL_messages_getChatInviteImporters tL_messages_getChatInviteImporters = new TLRPC.TL_messages_getChatInviteImporters();
                tL_messages_getChatInviteImporters.peer = kh7.s1(d57Var.currentAccount).j1(-j2);
                tL_messages_getChatInviteImporters.requested = true;
                tL_messages_getChatInviteImporters.limit = 30;
                if (!isEmpty2) {
                    tL_messages_getChatInviteImporters.q = str2;
                    tL_messages_getChatInviteImporters.flags |= 4;
                }
                if (tL_chatInviteImporter == null) {
                    tL_messages_getChatInviteImporters.offset_user = new TLRPC.TL_inputUserEmpty();
                } else {
                    tL_messages_getChatInviteImporters.offset_user = d57Var.getMessagesController().q1((TLRPC.User) longSparseArray.get(tL_chatInviteImporter.user_id));
                    tL_messages_getChatInviteImporters.offset_date = tL_chatInviteImporter.date;
                }
                n57Var.v = d57Var.getConnectionsManager().sendRequest(tL_messages_getChatInviteImporters, new qt0(d57Var, tL_chatInviteImporter, isEmpty2, j2, f57Var, (byte) 2));
                return;
            case 28:
                kh7 kh7Var = (kh7) this.c;
                boolean z20 = this.b;
                kh7Var.J0 = null;
                kh7Var.K0.clear();
                kh7Var.getNotificationCenter().k(186, new Object[0]);
                if (z20) {
                    kh7Var.getNotificationCenter().k(3, new Object[0]);
                    return;
                }
                return;
            default:
                j38 j38Var = (j38) this.c;
                if (!this.b) {
                    j38Var.R0.setVisibility(8);
                    return;
                }
                return;
        }
    }
}
