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
public final class agc implements Runnable {
    public final byte a;
    public final boolean b;
    public final Object c;

    public agc(byte b, Object obj, boolean z) {
        this.a = b;
        this.c = obj;
        this.b = z;
    }

    @Override
    public final void run() {
        int i;
        btb y0;
        long j;
        TLRPC.TL_chatInviteImporter tL_chatInviteImporter;
        boolean z;
        int i2 = 8;
        TLRPC.User user = null;
        r4 = null;
        r4 = null;
        a47 a47Var = null;
        TLRPC.WallPaper wallPaper = null;
        boolean z2 = true;
        int i3 = 0;
        switch (this.a) {
            case 0:
                bgc bgcVar = (bgc) this.c;
                boolean z3 = this.b;
                if (bgcVar.b) {
                    synchronized (bgcVar.a) {
                        try {
                            SharedPreferences.Editor edit = bgcVar.j().edit();
                            if (bgcVar.currentAccount == 0) {
                                edit.putInt("selectedAccount", bgc.t0);
                            }
                            edit.putBoolean("registeredForPush", bgcVar.d);
                            edit.putInt("lastSendMessageId", bgcVar.e);
                            edit.putInt("contactsSavedCount", bgcVar.h);
                            edit.putInt("lastBroadcastId", bgcVar.f);
                            edit.putInt("lastContactsSyncTime", bgcVar.r);
                            edit.putInt("lastHintsSyncTime", bgcVar.s);
                            edit.putBoolean("draftsLoaded", bgcVar.w);
                            edit.putBoolean("unreadDialogsLoaded", bgcVar.x);
                            edit.putInt("ratingLoadTime", bgcVar.E);
                            edit.putInt("botRatingLoadTime", bgcVar.F);
                            edit.putInt("botGuestRatingLoadTime", bgcVar.G);
                            edit.putInt("webappRatingLoadTime", bgcVar.H);
                            edit.putBoolean("contactsReimported", bgcVar.I);
                            edit.putInt("loginTime", bgcVar.Z);
                            edit.putBoolean("syncContacts", bgcVar.V);
                            edit.putBoolean("showCallsTab", bgcVar.X);
                            edit.putBoolean("suggestContacts", bgcVar.W);
                            edit.putBoolean("hasSecureData", bgcVar.Y);
                            edit.putBoolean("notificationsSettingsLoaded4", bgcVar.T);
                            edit.putBoolean("notificationsSignUpSettingsLoaded", bgcVar.U);
                            edit.putLong("autoDownloadConfigLoadTime", bgcVar.b0);
                            edit.putBoolean("hasValidDialogLoadIds", bgcVar.J);
                            edit.putInt("sharingMyLocationUntil", bgcVar.R);
                            edit.putInt("lastMyLocationShareTime", bgcVar.S);
                            edit.putBoolean("filtersLoaded", bgcVar.Q);
                            edit.putString("premiumGiftsStickerPack", bgcVar.c0);
                            edit.putLong("lastUpdatedPremiumGiftsStickerPack", bgcVar.g0);
                            edit.putString("genericAnimationsStickerPack", bgcVar.e0);
                            edit.putLong("lastUpdatedGenericAnimations", bgcVar.i0);
                            edit.putInt("6migrateOffsetId", bgcVar.K);
                            if (bgcVar.K != -1) {
                                edit.putInt("6migrateOffsetDate", bgcVar.L);
                                edit.putLong("6migrateOffsetUserId", bgcVar.M);
                                edit.putLong("6migrateOffsetChatId", bgcVar.N);
                                edit.putLong("6migrateOffsetChannelId", bgcVar.O);
                                edit.putLong("6migrateOffsetAccess", bgcVar.P);
                            }
                            TLRPC.TL_help_termsOfService tL_help_termsOfService = bgcVar.a0;
                            if (tL_help_termsOfService != null) {
                                try {
                                    SerializedData serializedData = new SerializedData(tL_help_termsOfService.getObjectSize());
                                    bgcVar.a0.serializeToStream(serializedData);
                                    edit.putString("terms", Base64.encodeToString(serializedData.toByteArray(), 0));
                                    serializedData.cleanup();
                                } catch (Exception unused) {
                                }
                            } else {
                                edit.remove("terms");
                            }
                            vja.x();
                            if (bgcVar.y != null) {
                                SerializedData serializedData2 = new SerializedData();
                                bgcVar.y.serializeToStream(serializedData2);
                                edit.putString("tmpPassword", Base64.encodeToString(serializedData2.toByteArray(), 0));
                                serializedData2.cleanup();
                            } else {
                                edit.remove("tmpPassword");
                            }
                            if (bgcVar.c != null) {
                                if (z3) {
                                    SerializedData serializedData3 = new SerializedData();
                                    bgcVar.c.serializeToStream(serializedData3);
                                    edit.putString("user", Base64.encodeToString(serializedData3.toByteArray(), 0));
                                    serializedData3.cleanup();
                                }
                            } else {
                                edit.remove("user");
                            }
                            edit.apply();
                        } catch (Exception e) {
                            ae4.g(e, true);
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
                r7 r7Var = (r7) this.c;
                boolean z5 = this.b;
                r7Var.M = null;
                if (r7Var.getParent() != null) {
                    r7Var.getParent().requestDisallowInterceptTouchEvent(true);
                }
                if (z5) {
                    r7Var.performHapticFeedback(0);
                }
                r7Var.U(null, null);
                r7Var.r0 = true;
                return;
            case 3:
                boolean z6 = this.b;
                String str = jhc.a;
                z74 z74Var = ((u74) ((y30) ((ni2) this.c).c)).a;
                if (z74Var.d0 != z6) {
                    z74Var.d0 = z6;
                    z74Var.m.e(23, new r74((byte) 1, z6));
                    return;
                }
                return;
            case 4:
                rr0 rr0Var = (rr0) this.c;
                boolean z7 = this.b;
                ala alaVar = rr0Var.a0;
                if (z7) {
                    new ur0(alaVar.a, ve6.M0(2131746412, null), new wf2(alaVar, (byte) 8)).show();
                    return;
                } else {
                    alaVar.b(rr0Var.a.E);
                    return;
                }
            case 5:
                ix0 ix0Var = (ix0) this.c;
                boolean z8 = this.b;
                gx0 gx0Var = ix0Var.F;
                ax0 ax0Var = ix0Var.E;
                if (ax0Var.getWebView() != null) {
                    ax0Var.getWebView().animate().cancel();
                    ax0Var.getWebView().animate().alpha(0.0f).start();
                }
                gx0Var.setLoadProgress(0.0f);
                gx0Var.setAlpha(1.0f);
                gx0Var.setVisibility(0);
                if (!z8) {
                    user = fg7.s1(ix0Var.I).X1(Long.valueOf(ix0Var.J));
                }
                ax0Var.setBotUser(user);
                if (!z8) {
                    ax0Var.p(ix0Var.I, ix0Var.J);
                }
                nr7.f(ax0Var.N).d(new nu0(ax0Var, (byte) 1));
                return;
            case 6:
                boolean z9 = this.b;
                j01 j01Var = ((s01) this.c).d;
                boolean z10 = !z9;
                j01Var.getClass();
                if (!z10) {
                    z2 = false;
                }
                j01Var.y = z2;
                return;
            case 7:
                CameraController.s((CameraController) this.c, this.b);
                return;
            case 8:
                Context context = (Context) this.c;
                if (this.b) {
                    i = 2131753014;
                } else {
                    i = 2131748138;
                }
                y01.u(context, ve6.M0(i, null));
                return;
            case 9:
                boolean z11 = this.b;
                ckb ckbVar = ((zt1) this.c).b.s1;
                if (ckbVar != null && z11) {
                    ckbVar.setVisibility(8);
                    return;
                }
                return;
            case 10:
                q92 q92Var = (q92) this.c;
                if (this.b) {
                    ((u92) q92Var.x.c).w.setVisibility(4);
                    return;
                }
                return;
            case 11:
                ha2 ha2Var = (ha2) this.c;
                ha2Var.x0.autotranslation = this.b;
                ha2Var.getMessagesController().a4(ha2Var.x0, false);
                return;
            case 12:
                rf2 rf2Var = (rf2) this.c;
                boolean z12 = this.b;
                pf2 pf2Var = rf2Var.m1;
                if (pf2Var != null && pf2Var.d != null && !rf2Var.I) {
                    rf2Var.J0(z12, true);
                    if (rf2Var.B1 != null) {
                        rf2Var.E1 = true;
                        if (!rf2Var.E0()) {
                            wallPaper = rf2Var.n1.g;
                        }
                        TLRPC.WallPaper wallPaper2 = wallPaper;
                        n04 n04Var = rf2Var.B1.a;
                        boolean z13 = n04Var.a;
                        mv1 mv1Var = rf2Var.n1;
                        if (z13) {
                            mv1Var.q(null, wallPaper2, false, Boolean.valueOf(z12), false);
                        } else {
                            mv1Var.q(n04Var, wallPaper2, false, Boolean.valueOf(z12), false);
                        }
                    }
                    if (gl.P1() && (y0 = rf2.y0(z12)) != null && y0 != ctb.I) {
                        if (z12 == rf2Var.p1) {
                            z2 = false;
                        }
                        rf2Var.Y1 = z2;
                        rf2Var.N0(y0);
                    }
                    if (pf2Var.d != null) {
                        while (i3 < pf2Var.d.size()) {
                            ((qf2) pf2Var.d.get(i3)).c = z12 ? 1 : 0;
                            i3++;
                        }
                        pf2Var.f();
                        return;
                    }
                    return;
                }
                return;
            case 13:
                ((iq2) this.c).f(this.b, false);
                return;
            case 14:
                ((ConnectionsManager) this.c).lambda$setIsUpdating$22(this.b);
                return;
            case 15:
                yk3 yk3Var = (yk3) this.c;
                boolean z14 = this.b;
                Activity parentActivity = yk3Var.getParentActivity();
                if (z14) {
                    j = yk3Var.getUserConfig().e();
                } else {
                    j = -1;
                }
                ij.I(parentActivity, j, new ck3(yk3Var), yk3Var.getResourceProvider());
                return;
            case 16:
                g04 g04Var = (g04) this.c;
                if (!this.b) {
                    g04Var.E.setVisibility(8);
                    return;
                }
                return;
            case 17:
                vd4 vd4Var = (vd4) this.c;
                boolean z15 = this.b;
                for (Map.Entry entry : vd4Var.h.entrySet()) {
                    lf4 lf4Var = (lf4) entry.getValue();
                    if (lf4Var.m == 1) {
                        Utilities.d.c(new agc((byte) 18, lf4Var, z15));
                        gl.d3(new hf4(lf4Var, (byte) 2));
                    }
                }
                for (Map.Entry entry2 : vd4Var.n.entrySet()) {
                    lf4 lf4Var2 = (lf4) entry2.getValue();
                    if (lf4Var2.m == 1) {
                        Utilities.d.c(new agc((byte) 18, lf4Var2, z15));
                        gl.d3(new hf4(lf4Var2, (byte) 2));
                    }
                }
                return;
            case 18:
                lf4 lf4Var3 = (lf4) this.c;
                boolean z16 = this.b;
                SparseIntArray sparseIntArray = lf4Var3.p;
                if (lf4Var3.i != z16) {
                    lf4Var3.i = z16;
                    if (r11.a) {
                        ae4.b("network changed to slow = " + lf4Var3.i);
                    }
                    for (int i4 = 0; i4 < sparseIntArray.size(); i4++) {
                        ConnectionsManager.getInstance(lf4Var3.a).cancelRequest(sparseIntArray.valueAt(i4), true);
                    }
                    sparseIntArray.clear();
                    lf4Var3.b();
                    lf4Var3.b = false;
                    lf4Var3.c = false;
                    lf4Var3.k = 0;
                    lf4Var3.r = 0;
                    lf4Var3.v = 0L;
                    lf4Var3.w = 0L;
                    lf4Var3.x = 0;
                    lf4Var3.y = null;
                    lf4Var3.z = null;
                    lf4Var3.A = null;
                    lf4Var3.K = 0;
                    Arrays.fill(lf4Var3.g, 0);
                    lf4Var3.N = 0;
                    lf4Var3.P = false;
                    lf4Var3.Q.clear();
                    lf4Var3.d++;
                    if (lf4Var3.i) {
                        i2 = 1;
                    }
                    while (i3 < i2) {
                        lf4Var3.d();
                        i3++;
                    }
                    return;
                }
                return;
            case 19:
                ig4 ig4Var = (ig4) this.c;
                ig4Var.b0(ig4Var.P, this.b);
                return;
            case 20:
                pp4 pp4Var = (pp4) this.c;
                pp4Var.U0(pp4Var.p2, this.b);
                return;
            case 21:
                vv4 vv4Var = (vv4) this.c;
                if (!this.b) {
                    vv4Var.J.setVisibility(8);
                    return;
                }
                return;
            case 22:
                uh5 uh5Var = (uh5) this.c;
                if (!this.b) {
                    uh5Var.r.setVisibility(8);
                    return;
                }
                return;
            case 23:
                boolean z17 = this.b;
                kk3 kk3Var = ((ed6) this.c).b;
                if (z17) {
                    i2 = 0;
                }
                kk3Var.setVisibility(i2);
                return;
            case 24:
                bg6 bg6Var = (bg6) this.c;
                if (!this.b) {
                    bg6Var.b.setVisibility(8);
                    return;
                }
                return;
            case 25:
                pg6 pg6Var = (pg6) this.c;
                boolean z18 = this.b;
                if (!z18) {
                    pg6Var.L = Boolean.FALSE;
                }
                if (!pg6Var.b.isEmpty()) {
                    if (z18) {
                        try {
                            ((vn3) a.i()).getLastLocation(new ig6(pg6Var, (byte) 0));
                            ((vn3) a.i()).requestLocationUpdates(pg6Var.O, pg6Var.r);
                            return;
                        } catch (Throwable th) {
                            ae4.g(th, true);
                            return;
                        }
                    }
                    pg6Var.p();
                    return;
                }
                return;
            case 26:
                yk6 yk6Var = (yk6) this.c;
                if (!this.b) {
                    yk6Var.X.setVisibility(8);
                    return;
                }
                return;
            case 27:
                j47 j47Var = (j47) this.c;
                boolean z19 = this.b;
                ArrayList arrayList = j47Var.c;
                boolean isEmpty = TextUtils.isEmpty(j47Var.t);
                String str2 = j47Var.t;
                j47Var.w = true;
                j47Var.A = false;
                if (isEmpty && !arrayList.isEmpty()) {
                    tL_chatInviteImporter = (TLRPC.TL_chatInviteImporter) m00.g(1, arrayList);
                } else {
                    tL_chatInviteImporter = null;
                }
                if (tL_chatInviteImporter == null) {
                    z = true;
                } else {
                    z = false;
                }
                if (isEmpty && z && z19) {
                    a47Var = new a47(j47Var, (byte) 1);
                }
                a47 a47Var2 = a47Var;
                if (isEmpty) {
                    gl.e3(a47Var2, 300L);
                }
                z37 z37Var = j47Var.i;
                long j2 = j47Var.j;
                LongSparseArray longSparseArray = j47Var.d;
                b47 b47Var = new b47(j47Var, isEmpty, a47Var2, str2, z);
                z37Var.getClass();
                boolean isEmpty2 = TextUtils.isEmpty(str2);
                TLRPC.TL_messages_getChatInviteImporters tL_messages_getChatInviteImporters = new TLRPC.TL_messages_getChatInviteImporters();
                tL_messages_getChatInviteImporters.peer = fg7.s1(z37Var.currentAccount).j1(-j2);
                tL_messages_getChatInviteImporters.requested = true;
                tL_messages_getChatInviteImporters.limit = 30;
                if (!isEmpty2) {
                    tL_messages_getChatInviteImporters.q = str2;
                    tL_messages_getChatInviteImporters.flags |= 4;
                }
                if (tL_chatInviteImporter == null) {
                    tL_messages_getChatInviteImporters.offset_user = new TLRPC.TL_inputUserEmpty();
                } else {
                    tL_messages_getChatInviteImporters.offset_user = z37Var.getMessagesController().q1((TLRPC.User) longSparseArray.get(tL_chatInviteImporter.user_id));
                    tL_messages_getChatInviteImporters.offset_date = tL_chatInviteImporter.date;
                }
                j47Var.v = z37Var.getConnectionsManager().sendRequest(tL_messages_getChatInviteImporters, new dt0(z37Var, tL_chatInviteImporter, isEmpty2, j2, b47Var, (byte) 2));
                return;
            default:
                fg7 fg7Var = (fg7) this.c;
                boolean z20 = this.b;
                fg7Var.H0 = null;
                fg7Var.I0.clear();
                fg7Var.getNotificationCenter().k(184, new Object[0]);
                if (z20) {
                    fg7Var.getNotificationCenter().k(3, new Object[0]);
                    return;
                }
                return;
        }
    }
}
