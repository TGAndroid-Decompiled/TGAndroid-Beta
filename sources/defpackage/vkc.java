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
public final class vkc implements Runnable {
    public final byte a;
    public final boolean b;
    public final Object c;

    public vkc(byte b, Object obj, boolean z) {
        this.a = b;
        this.c = obj;
        this.b = z;
    }

    @Override
    public final void run() {
        int i;
        uxb y0;
        long j;
        TLRPC.TL_chatInviteImporter tL_chatInviteImporter;
        boolean z;
        TLRPC.User user = null;
        r3 = null;
        r3 = null;
        x67 x67Var = null;
        TLRPC.WallPaper wallPaper = null;
        int i2 = 8;
        boolean z2 = true;
        int i3 = 0;
        switch (this.a) {
            case 0:
                wkc wkcVar = (wkc) this.c;
                boolean z3 = this.b;
                if (wkcVar.b) {
                    synchronized (wkcVar.a) {
                        try {
                            SharedPreferences.Editor edit = wkcVar.j().edit();
                            if (wkcVar.currentAccount == 0) {
                                edit.putInt("selectedAccount", wkc.t0);
                            }
                            edit.putBoolean("registeredForPush", wkcVar.d);
                            edit.putInt("lastSendMessageId", wkcVar.e);
                            edit.putInt("contactsSavedCount", wkcVar.h);
                            edit.putInt("lastBroadcastId", wkcVar.f);
                            edit.putInt("lastContactsSyncTime", wkcVar.r);
                            edit.putInt("lastHintsSyncTime", wkcVar.s);
                            edit.putBoolean("draftsLoaded", wkcVar.w);
                            edit.putBoolean("unreadDialogsLoaded", wkcVar.x);
                            edit.putInt("ratingLoadTime", wkcVar.E);
                            edit.putInt("botRatingLoadTime", wkcVar.F);
                            edit.putInt("botGuestRatingLoadTime", wkcVar.G);
                            edit.putInt("webappRatingLoadTime", wkcVar.H);
                            edit.putBoolean("contactsReimported", wkcVar.I);
                            edit.putInt("loginTime", wkcVar.Z);
                            edit.putBoolean("syncContacts", wkcVar.V);
                            edit.putBoolean("showCallsTab", wkcVar.X);
                            edit.putBoolean("suggestContacts", wkcVar.W);
                            edit.putBoolean("hasSecureData", wkcVar.Y);
                            edit.putBoolean("notificationsSettingsLoaded4", wkcVar.T);
                            edit.putBoolean("notificationsSignUpSettingsLoaded", wkcVar.U);
                            edit.putLong("autoDownloadConfigLoadTime", wkcVar.b0);
                            edit.putBoolean("hasValidDialogLoadIds", wkcVar.J);
                            edit.putInt("sharingMyLocationUntil", wkcVar.R);
                            edit.putInt("lastMyLocationShareTime", wkcVar.S);
                            edit.putBoolean("filtersLoaded", wkcVar.Q);
                            edit.putString("premiumGiftsStickerPack", wkcVar.c0);
                            edit.putLong("lastUpdatedPremiumGiftsStickerPack", wkcVar.g0);
                            edit.putString("genericAnimationsStickerPack", wkcVar.e0);
                            edit.putLong("lastUpdatedGenericAnimations", wkcVar.i0);
                            edit.putInt("6migrateOffsetId", wkcVar.K);
                            if (wkcVar.K != -1) {
                                edit.putInt("6migrateOffsetDate", wkcVar.L);
                                edit.putLong("6migrateOffsetUserId", wkcVar.M);
                                edit.putLong("6migrateOffsetChatId", wkcVar.N);
                                edit.putLong("6migrateOffsetChannelId", wkcVar.O);
                                edit.putLong("6migrateOffsetAccess", wkcVar.P);
                            }
                            TLRPC.TL_help_termsOfService tL_help_termsOfService = wkcVar.a0;
                            if (tL_help_termsOfService != null) {
                                try {
                                    SerializedData serializedData = new SerializedData(tL_help_termsOfService.getObjectSize());
                                    wkcVar.a0.serializeToStream(serializedData);
                                    edit.putString("terms", Base64.encodeToString(serializedData.toByteArray(), 0));
                                    serializedData.cleanup();
                                } catch (Exception unused) {
                                }
                            } else {
                                edit.remove("terms");
                            }
                            doa.x();
                            if (wkcVar.y != null) {
                                SerializedData serializedData2 = new SerializedData();
                                wkcVar.y.serializeToStream(serializedData2);
                                edit.putString("tmpPassword", Base64.encodeToString(serializedData2.toByteArray(), 0));
                                serializedData2.cleanup();
                            } else {
                                edit.remove("tmpPassword");
                            }
                            if (wkcVar.c != null) {
                                if (z3) {
                                    SerializedData serializedData3 = new SerializedData();
                                    wkcVar.c.serializeToStream(serializedData3);
                                    edit.putString("user", Base64.encodeToString(serializedData3.toByteArray(), 0));
                                    serializedData3.cleanup();
                                }
                            } else {
                                edit.remove("user");
                            }
                            edit.apply();
                        } catch (Exception e) {
                            zf4.g(e, true);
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
                String str = gmc.a;
                o94 o94Var = ((j94) ((x40) ((vj2) this.c).c)).a;
                if (o94Var.d0 != z6) {
                    o94Var.d0 = z6;
                    o94Var.m.e(23, new g94((byte) 1, z6));
                    return;
                }
                return;
            case 4:
                ps0 ps0Var = (ps0) this.c;
                boolean z7 = this.b;
                hpa hpaVar = ps0Var.a0;
                if (z7) {
                    new ss0(hpaVar.a, fi6.M0(2131746335, null), new ah2(hpaVar, (byte) 8)).show();
                    return;
                } else {
                    hpaVar.b(ps0Var.a.E);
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
                    user = ij7.s1(fy0Var.I).X1(Long.valueOf(fy0Var.J));
                }
                xx0Var.setBotUser(user);
                if (!z8) {
                    xx0Var.p(fy0Var.I, fy0Var.J);
                }
                ov7.f(xx0Var.N).d(new kv0(xx0Var, (byte) 1));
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
                ((CameraController) this.c).lambda$recordVideo$11(this.b);
                return;
            case 8:
                Context context = (Context) this.c;
                if (this.b) {
                    i = 2131753016;
                } else {
                    i = 2131748103;
                }
                v11.u(context, fi6.M0(i, null));
                return;
            case 9:
                boolean z11 = this.b;
                uob uobVar = ((ru1) this.c).b.s1;
                if (uobVar != null && z11) {
                    uobVar.setVisibility(8);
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
                        c24 c24Var = vg2Var.B1.a;
                        boolean z13 = c24Var.a;
                        ew1 ew1Var = vg2Var.n1;
                        if (z13) {
                            ew1Var.r(null, wallPaper2, false, Boolean.valueOf(z12), false);
                        } else {
                            ew1Var.r(c24Var, wallPaper2, false, Boolean.valueOf(z12), false);
                        }
                    }
                    if (bm.R1() && (y0 = vg2.y0(z12)) != null && y0 != vxb.I) {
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
                nm3 nm3Var = (nm3) this.c;
                boolean z14 = this.b;
                Activity parentActivity = nm3Var.getParentActivity();
                if (z14) {
                    j = nm3Var.getUserConfig().e();
                } else {
                    j = -1;
                }
                dk.I(parentActivity, j, new rl3(nm3Var), nm3Var.getResourceProvider());
                return;
            case 16:
                v14 v14Var = (v14) this.c;
                if (!this.b) {
                    v14Var.E.setVisibility(8);
                    return;
                }
                return;
            case 17:
                uf4 uf4Var = (uf4) this.c;
                boolean z15 = this.b;
                for (Map.Entry entry : uf4Var.h.entrySet()) {
                    lh4 lh4Var = (lh4) entry.getValue();
                    if (lh4Var.m == 1) {
                        Utilities.d.b(new vkc((byte) 18, lh4Var, z15));
                        bm.f3(new hh4(lh4Var, (byte) 2));
                    }
                }
                for (Map.Entry entry2 : uf4Var.n.entrySet()) {
                    lh4 lh4Var2 = (lh4) entry2.getValue();
                    if (lh4Var2.m == 1) {
                        Utilities.d.b(new vkc((byte) 18, lh4Var2, z15));
                        bm.f3(new hh4(lh4Var2, (byte) 2));
                    }
                }
                return;
            case 18:
                lh4 lh4Var3 = (lh4) this.c;
                boolean z16 = this.b;
                SparseIntArray sparseIntArray = lh4Var3.p;
                if (lh4Var3.i != z16) {
                    lh4Var3.i = z16;
                    if (o21.a) {
                        zf4.b("network changed to slow = " + lh4Var3.i);
                    }
                    for (int i4 = 0; i4 < sparseIntArray.size(); i4++) {
                        ConnectionsManager.getInstance(lh4Var3.a).cancelRequest(sparseIntArray.valueAt(i4), true);
                    }
                    sparseIntArray.clear();
                    lh4Var3.b();
                    lh4Var3.b = false;
                    lh4Var3.c = false;
                    lh4Var3.k = 0;
                    lh4Var3.r = 0;
                    lh4Var3.v = 0L;
                    lh4Var3.w = 0L;
                    lh4Var3.x = 0;
                    lh4Var3.y = null;
                    lh4Var3.z = null;
                    lh4Var3.A = null;
                    lh4Var3.K = 0;
                    Arrays.fill(lh4Var3.g, 0);
                    lh4Var3.N = 0;
                    lh4Var3.P = false;
                    lh4Var3.Q.clear();
                    lh4Var3.d++;
                    if (lh4Var3.i) {
                        i2 = 1;
                    }
                    while (i3 < i2) {
                        lh4Var3.d();
                        i3++;
                    }
                    return;
                }
                return;
            case 19:
                hi4 hi4Var = (hi4) this.c;
                hi4Var.d0(hi4Var.P, this.b);
                return;
            case 20:
                kr4 kr4Var = (kr4) this.c;
                kr4Var.U0(kr4Var.p2, this.b);
                return;
            case 21:
                ux4 ux4Var = (ux4) this.c;
                if (!this.b) {
                    ux4Var.J.setVisibility(8);
                    return;
                }
                return;
            case 22:
                bl5 bl5Var = (bl5) this.c;
                if (!this.b) {
                    bl5Var.r.setVisibility(8);
                    return;
                }
                return;
            case 23:
                boolean z17 = this.b;
                zl3 zl3Var = ((og6) this.c).b;
                if (z17) {
                    i2 = 0;
                }
                zl3Var.setVisibility(i2);
                return;
            case 24:
                lj6 lj6Var = (lj6) this.c;
                if (!this.b) {
                    lj6Var.b.setVisibility(8);
                    return;
                }
                return;
            case 25:
                zj6 zj6Var = (zj6) this.c;
                boolean z18 = this.b;
                if (!z18) {
                    zj6Var.L = Boolean.FALSE;
                }
                if (!zj6Var.b.isEmpty()) {
                    if (z18) {
                        try {
                            ((jp3) a.i()).getLastLocation(new sj6(zj6Var, (byte) 0));
                            ((jp3) a.i()).requestLocationUpdates(zj6Var.O, zj6Var.r);
                            return;
                        } catch (Throwable th) {
                            zf4.g(th, true);
                            return;
                        }
                    }
                    zj6Var.p();
                    return;
                }
                return;
            case 26:
                io6 io6Var = (io6) this.c;
                if (!this.b) {
                    io6Var.X.setVisibility(8);
                    return;
                }
                return;
            case 27:
                g77 g77Var = (g77) this.c;
                boolean z19 = this.b;
                ArrayList arrayList = g77Var.c;
                boolean isEmpty = TextUtils.isEmpty(g77Var.t);
                String str2 = g77Var.t;
                g77Var.w = true;
                g77Var.A = false;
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
                    x67Var = new x67(g77Var, (byte) 1);
                }
                x67 x67Var2 = x67Var;
                if (isEmpty) {
                    bm.g3(x67Var2, 300L);
                }
                w67 w67Var = g77Var.i;
                long j2 = g77Var.j;
                LongSparseArray longSparseArray = g77Var.d;
                y67 y67Var = new y67(g77Var, isEmpty, x67Var2, str2, z);
                w67Var.getClass();
                boolean isEmpty2 = TextUtils.isEmpty(str2);
                TLRPC.TL_messages_getChatInviteImporters tL_messages_getChatInviteImporters = new TLRPC.TL_messages_getChatInviteImporters();
                tL_messages_getChatInviteImporters.peer = ij7.s1(w67Var.currentAccount).j1(-j2);
                tL_messages_getChatInviteImporters.requested = true;
                tL_messages_getChatInviteImporters.limit = 30;
                if (!isEmpty2) {
                    tL_messages_getChatInviteImporters.q = str2;
                    tL_messages_getChatInviteImporters.flags |= 4;
                }
                if (tL_chatInviteImporter == null) {
                    tL_messages_getChatInviteImporters.offset_user = new TLRPC.TL_inputUserEmpty();
                } else {
                    tL_messages_getChatInviteImporters.offset_user = w67Var.getMessagesController().q1((TLRPC.User) longSparseArray.get(tL_chatInviteImporter.user_id));
                    tL_messages_getChatInviteImporters.offset_date = tL_chatInviteImporter.date;
                }
                g77Var.v = w67Var.getConnectionsManager().sendRequest(tL_messages_getChatInviteImporters, new au0(w67Var, tL_chatInviteImporter, isEmpty2, j2, y67Var, (byte) 2));
                return;
            case 28:
                ij7 ij7Var = (ij7) this.c;
                boolean z20 = this.b;
                ij7Var.J0 = null;
                ij7Var.K0.clear();
                ij7Var.getNotificationCenter().k(186, new Object[0]);
                if (z20) {
                    ij7Var.getNotificationCenter().k(3, new Object[0]);
                    return;
                }
                return;
            default:
                o58 o58Var = (o58) this.c;
                if (!this.b) {
                    o58Var.y0.setVisibility(8);
                    return;
                }
                return;
        }
    }
}
