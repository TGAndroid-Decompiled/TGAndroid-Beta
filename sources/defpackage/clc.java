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
public final class clc implements Runnable {
    public final byte a;
    public final boolean b;
    public final Object c;

    public clc(byte b, Object obj, boolean z) {
        this.a = b;
        this.c = obj;
        this.b = z;
    }

    @Override
    public final void run() {
        int i;
        byb y0;
        long j;
        TLRPC.TL_chatInviteImporter tL_chatInviteImporter;
        boolean z;
        TLRPC.User user = null;
        r3 = null;
        r3 = null;
        a77 a77Var = null;
        TLRPC.WallPaper wallPaper = null;
        int i2 = 8;
        boolean z2 = true;
        int i3 = 0;
        switch (this.a) {
            case 0:
                dlc dlcVar = (dlc) this.c;
                boolean z3 = this.b;
                if (dlcVar.b) {
                    synchronized (dlcVar.a) {
                        try {
                            SharedPreferences.Editor edit = dlcVar.j().edit();
                            if (dlcVar.currentAccount == 0) {
                                edit.putInt("selectedAccount", dlc.t0);
                            }
                            edit.putBoolean("registeredForPush", dlcVar.d);
                            edit.putInt("lastSendMessageId", dlcVar.e);
                            edit.putInt("contactsSavedCount", dlcVar.h);
                            edit.putInt("lastBroadcastId", dlcVar.f);
                            edit.putInt("lastContactsSyncTime", dlcVar.r);
                            edit.putInt("lastHintsSyncTime", dlcVar.s);
                            edit.putBoolean("draftsLoaded", dlcVar.w);
                            edit.putBoolean("unreadDialogsLoaded", dlcVar.x);
                            edit.putInt("ratingLoadTime", dlcVar.E);
                            edit.putInt("botRatingLoadTime", dlcVar.F);
                            edit.putInt("botGuestRatingLoadTime", dlcVar.G);
                            edit.putInt("webappRatingLoadTime", dlcVar.H);
                            edit.putBoolean("contactsReimported", dlcVar.I);
                            edit.putInt("loginTime", dlcVar.Z);
                            edit.putBoolean("syncContacts", dlcVar.V);
                            edit.putBoolean("showCallsTab", dlcVar.X);
                            edit.putBoolean("suggestContacts", dlcVar.W);
                            edit.putBoolean("hasSecureData", dlcVar.Y);
                            edit.putBoolean("notificationsSettingsLoaded4", dlcVar.T);
                            edit.putBoolean("notificationsSignUpSettingsLoaded", dlcVar.U);
                            edit.putLong("autoDownloadConfigLoadTime", dlcVar.b0);
                            edit.putBoolean("hasValidDialogLoadIds", dlcVar.J);
                            edit.putInt("sharingMyLocationUntil", dlcVar.R);
                            edit.putInt("lastMyLocationShareTime", dlcVar.S);
                            edit.putBoolean("filtersLoaded", dlcVar.Q);
                            edit.putString("premiumGiftsStickerPack", dlcVar.c0);
                            edit.putLong("lastUpdatedPremiumGiftsStickerPack", dlcVar.g0);
                            edit.putString("genericAnimationsStickerPack", dlcVar.e0);
                            edit.putLong("lastUpdatedGenericAnimations", dlcVar.i0);
                            edit.putInt("6migrateOffsetId", dlcVar.K);
                            if (dlcVar.K != -1) {
                                edit.putInt("6migrateOffsetDate", dlcVar.L);
                                edit.putLong("6migrateOffsetUserId", dlcVar.M);
                                edit.putLong("6migrateOffsetChatId", dlcVar.N);
                                edit.putLong("6migrateOffsetChannelId", dlcVar.O);
                                edit.putLong("6migrateOffsetAccess", dlcVar.P);
                            }
                            TLRPC.TL_help_termsOfService tL_help_termsOfService = dlcVar.a0;
                            if (tL_help_termsOfService != null) {
                                try {
                                    SerializedData serializedData = new SerializedData(tL_help_termsOfService.getObjectSize());
                                    dlcVar.a0.serializeToStream(serializedData);
                                    edit.putString("terms", Base64.encodeToString(serializedData.toByteArray(), 0));
                                    serializedData.cleanup();
                                } catch (Exception unused) {
                                }
                            } else {
                                edit.remove("terms");
                            }
                            goa.x();
                            if (dlcVar.y != null) {
                                SerializedData serializedData2 = new SerializedData();
                                dlcVar.y.serializeToStream(serializedData2);
                                edit.putString("tmpPassword", Base64.encodeToString(serializedData2.toByteArray(), 0));
                                serializedData2.cleanup();
                            } else {
                                edit.remove("tmpPassword");
                            }
                            if (dlcVar.c != null) {
                                if (z3) {
                                    SerializedData serializedData3 = new SerializedData();
                                    dlcVar.c.serializeToStream(serializedData3);
                                    edit.putString("user", Base64.encodeToString(serializedData3.toByteArray(), 0));
                                    serializedData3.cleanup();
                                }
                            } else {
                                edit.remove("user");
                            }
                            edit.apply();
                        } catch (Exception e) {
                            bg4.g(e, true);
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
                String str = nmc.a;
                q94 q94Var = ((l94) ((x40) ((vj2) this.c).c)).a;
                if (q94Var.d0 != z6) {
                    q94Var.d0 = z6;
                    q94Var.m.e(23, new i94((byte) 1, z6));
                    return;
                }
                return;
            case 4:
                ps0 ps0Var = (ps0) this.c;
                boolean z7 = this.b;
                kpa kpaVar = ps0Var.a0;
                if (z7) {
                    new ss0(kpaVar.a, hi6.M0(2131746335, null), new ah2(kpaVar, (byte) 8)).show();
                    return;
                } else {
                    kpaVar.b(ps0Var.a.E);
                    return;
                }
            case 5:
                fy0 fy0Var = (fy0) this.c;
                boolean z8 = this.b;
                dy0 dy0Var = fy0Var.F;
                xx0 xx0Var = fy0Var.E;
                if (xx0Var.getWebView() != null) {
                    xx0Var.getWebView().animate().cancel();
                    xx0Var.getWebView().animate().alpha(0.0f).start();
                }
                dy0Var.setLoadProgress(0.0f);
                dy0Var.setAlpha(1.0f);
                dy0Var.setVisibility(0);
                if (!z8) {
                    user = lj7.s1(fy0Var.I).X1(Long.valueOf(fy0Var.J));
                }
                xx0Var.setBotUser(user);
                if (!z8) {
                    xx0Var.p(fy0Var.I, fy0Var.J);
                }
                rv7.f(xx0Var.N).d(new kv0(xx0Var, (byte) 1));
                return;
            case 6:
                boolean z9 = this.b;
                g11 g11Var = ((p11) this.c).d;
                boolean z10 = !z9;
                g11Var.getClass();
                if (!z10) {
                    z2 = false;
                }
                g11Var.y = z2;
                return;
            case 7:
                CameraController.s((CameraController) this.c, this.b);
                return;
            case 8:
                Context context = (Context) this.c;
                if (this.b) {
                    i = 2131753016;
                } else {
                    i = 2131748103;
                }
                v11.u(context, hi6.M0(i, null));
                return;
            case 9:
                boolean z11 = this.b;
                bpb bpbVar = ((ru1) this.c).b.s1;
                if (bpbVar != null && z11) {
                    bpbVar.setVisibility(8);
                    return;
                }
                return;
            case 10:
                na2 na2Var = (na2) this.c;
                if (this.b) {
                    ((ra2) na2Var.x.c).w.setVisibility(4);
                    return;
                }
                return;
            case 11:
                fb2 fb2Var = (fb2) this.c;
                fb2Var.x0.autotranslation = this.b;
                fb2Var.getMessagesController().b4(fb2Var.x0, false);
                return;
            case 12:
                vg2 vg2Var = (vg2) this.c;
                boolean z12 = this.b;
                tg2 tg2Var = vg2Var.m1;
                if (tg2Var != null && tg2Var.d != null && !vg2Var.I) {
                    vg2Var.J0(z12, true);
                    if (vg2Var.B1 != null) {
                        vg2Var.E1 = true;
                        if (!vg2Var.E0()) {
                            wallPaper = vg2Var.n1.g;
                        }
                        TLRPC.WallPaper wallPaper2 = wallPaper;
                        e24 e24Var = vg2Var.B1.a;
                        boolean z13 = e24Var.a;
                        ew1 ew1Var = vg2Var.n1;
                        if (z13) {
                            ew1Var.r(null, wallPaper2, false, Boolean.valueOf(z12), false);
                        } else {
                            ew1Var.r(e24Var, wallPaper2, false, Boolean.valueOf(z12), false);
                        }
                    }
                    if (bm.R1() && (y0 = vg2.y0(z12)) != null && y0 != cyb.I) {
                        if (z12 == vg2Var.p1) {
                            z2 = false;
                        }
                        vg2Var.Y1 = z2;
                        vg2Var.N0(y0);
                    }
                    if (tg2Var.d != null) {
                        while (i3 < tg2Var.d.size()) {
                            ((ug2) tg2Var.d.get(i3)).c = z12 ? 1 : 0;
                            i3++;
                        }
                        tg2Var.f();
                        return;
                    }
                    return;
                }
                return;
            case 13:
                ((qr2) this.c).f(this.b, false);
                return;
            case 14:
                ((ConnectionsManager) this.c).lambda$setIsUpdating$22(this.b);
                return;
            case 15:
                om3 om3Var = (om3) this.c;
                boolean z14 = this.b;
                Activity parentActivity = om3Var.getParentActivity();
                if (z14) {
                    j = om3Var.getUserConfig().e();
                } else {
                    j = -1;
                }
                dk.I(parentActivity, j, new sl3(om3Var), om3Var.getResourceProvider());
                return;
            case 16:
                x14 x14Var = (x14) this.c;
                if (!this.b) {
                    x14Var.E.setVisibility(8);
                    return;
                }
                return;
            case 17:
                wf4 wf4Var = (wf4) this.c;
                boolean z15 = this.b;
                for (Map.Entry entry : wf4Var.h.entrySet()) {
                    nh4 nh4Var = (nh4) entry.getValue();
                    if (nh4Var.m == 1) {
                        Utilities.d.b(new clc((byte) 18, nh4Var, z15));
                        bm.f3(new jh4(nh4Var, (byte) 2));
                    }
                }
                for (Map.Entry entry2 : wf4Var.n.entrySet()) {
                    nh4 nh4Var2 = (nh4) entry2.getValue();
                    if (nh4Var2.m == 1) {
                        Utilities.d.b(new clc((byte) 18, nh4Var2, z15));
                        bm.f3(new jh4(nh4Var2, (byte) 2));
                    }
                }
                return;
            case 18:
                nh4 nh4Var3 = (nh4) this.c;
                boolean z16 = this.b;
                SparseIntArray sparseIntArray = nh4Var3.p;
                if (nh4Var3.i != z16) {
                    nh4Var3.i = z16;
                    if (o21.a) {
                        bg4.b("network changed to slow = " + nh4Var3.i);
                    }
                    for (int i4 = 0; i4 < sparseIntArray.size(); i4++) {
                        ConnectionsManager.getInstance(nh4Var3.a).cancelRequest(sparseIntArray.valueAt(i4), true);
                    }
                    sparseIntArray.clear();
                    nh4Var3.b();
                    nh4Var3.b = false;
                    nh4Var3.c = false;
                    nh4Var3.k = 0;
                    nh4Var3.r = 0;
                    nh4Var3.v = 0L;
                    nh4Var3.w = 0L;
                    nh4Var3.x = 0;
                    nh4Var3.y = null;
                    nh4Var3.z = null;
                    nh4Var3.A = null;
                    nh4Var3.K = 0;
                    Arrays.fill(nh4Var3.g, 0);
                    nh4Var3.N = 0;
                    nh4Var3.P = false;
                    nh4Var3.Q.clear();
                    nh4Var3.d++;
                    if (nh4Var3.i) {
                        i2 = 1;
                    }
                    while (i3 < i2) {
                        nh4Var3.d();
                        i3++;
                    }
                    return;
                }
                return;
            case 19:
                ji4 ji4Var = (ji4) this.c;
                ji4Var.d0(ji4Var.P, this.b);
                return;
            case 20:
                mr4 mr4Var = (mr4) this.c;
                mr4Var.U0(mr4Var.p2, this.b);
                return;
            case 21:
                wx4 wx4Var = (wx4) this.c;
                if (!this.b) {
                    wx4Var.J.setVisibility(8);
                    return;
                }
                return;
            case 22:
                dl5 dl5Var = (dl5) this.c;
                if (!this.b) {
                    dl5Var.r.setVisibility(8);
                    return;
                }
                return;
            case 23:
                boolean z17 = this.b;
                am3 am3Var = ((qg6) this.c).b;
                if (z17) {
                    i2 = 0;
                }
                am3Var.setVisibility(i2);
                return;
            case 24:
                nj6 nj6Var = (nj6) this.c;
                if (!this.b) {
                    nj6Var.b.setVisibility(8);
                    return;
                }
                return;
            case 25:
                bk6 bk6Var = (bk6) this.c;
                boolean z18 = this.b;
                if (!z18) {
                    bk6Var.L = Boolean.FALSE;
                }
                if (!bk6Var.b.isEmpty()) {
                    if (z18) {
                        try {
                            ((lp3) a.i()).getLastLocation(new uj6(bk6Var, (byte) 0));
                            ((lp3) a.i()).requestLocationUpdates(bk6Var.O, bk6Var.r);
                            return;
                        } catch (Throwable th) {
                            bg4.g(th, true);
                            return;
                        }
                    }
                    bk6Var.p();
                    return;
                }
                return;
            case 26:
                ko6 ko6Var = (ko6) this.c;
                if (!this.b) {
                    ko6Var.X.setVisibility(8);
                    return;
                }
                return;
            case 27:
                j77 j77Var = (j77) this.c;
                boolean z19 = this.b;
                ArrayList arrayList = j77Var.c;
                boolean isEmpty = TextUtils.isEmpty(j77Var.t);
                String str2 = j77Var.t;
                j77Var.w = true;
                j77Var.A = false;
                if (isEmpty && !arrayList.isEmpty()) {
                    tL_chatInviteImporter = (TLRPC.TL_chatInviteImporter) o40.h(1, arrayList);
                } else {
                    tL_chatInviteImporter = null;
                }
                if (tL_chatInviteImporter == null) {
                    z = true;
                } else {
                    z = false;
                }
                if (isEmpty && z && z19) {
                    a77Var = new a77(j77Var, (byte) 1);
                }
                a77 a77Var2 = a77Var;
                if (isEmpty) {
                    bm.g3(a77Var2, 300L);
                }
                z67 z67Var = j77Var.i;
                long j2 = j77Var.j;
                LongSparseArray longSparseArray = j77Var.d;
                b77 b77Var = new b77(j77Var, isEmpty, a77Var2, str2, z);
                z67Var.getClass();
                boolean isEmpty2 = TextUtils.isEmpty(str2);
                TLRPC.TL_messages_getChatInviteImporters tL_messages_getChatInviteImporters = new TLRPC.TL_messages_getChatInviteImporters();
                tL_messages_getChatInviteImporters.peer = lj7.s1(z67Var.currentAccount).j1(-j2);
                tL_messages_getChatInviteImporters.requested = true;
                tL_messages_getChatInviteImporters.limit = 30;
                if (!isEmpty2) {
                    tL_messages_getChatInviteImporters.q = str2;
                    tL_messages_getChatInviteImporters.flags |= 4;
                }
                if (tL_chatInviteImporter == null) {
                    tL_messages_getChatInviteImporters.offset_user = new TLRPC.TL_inputUserEmpty();
                } else {
                    tL_messages_getChatInviteImporters.offset_user = z67Var.getMessagesController().q1((TLRPC.User) longSparseArray.get(tL_chatInviteImporter.user_id));
                    tL_messages_getChatInviteImporters.offset_date = tL_chatInviteImporter.date;
                }
                j77Var.v = z67Var.getConnectionsManager().sendRequest(tL_messages_getChatInviteImporters, new au0(z67Var, tL_chatInviteImporter, isEmpty2, j2, b77Var, (byte) 2));
                return;
            case 28:
                lj7 lj7Var = (lj7) this.c;
                boolean z20 = this.b;
                lj7Var.J0 = null;
                lj7Var.K0.clear();
                lj7Var.getNotificationCenter().k(186, new Object[0]);
                if (z20) {
                    lj7Var.getNotificationCenter().k(3, new Object[0]);
                    return;
                }
                return;
            default:
                r58 r58Var = (r58) this.c;
                if (!this.b) {
                    r58Var.y0.setVisibility(8);
                    return;
                }
                return;
        }
    }
}
