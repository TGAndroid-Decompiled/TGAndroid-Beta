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
public final class mjc implements Runnable {
    public final byte a;
    public final boolean b;
    public final Object c;

    public mjc(byte b, Object obj, boolean z) {
        this.a = b;
        this.c = obj;
        this.b = z;
    }

    @Override
    public final void run() {
        int i;
        mwb y0;
        long j;
        TLRPC.TL_chatInviteImporter tL_chatInviteImporter;
        boolean z;
        TLRPC.User user = null;
        r3 = null;
        r3 = null;
        o67 o67Var = null;
        TLRPC.WallPaper wallPaper = null;
        int i2 = 8;
        boolean z2 = true;
        int i3 = 0;
        switch (this.a) {
            case 0:
                njc njcVar = (njc) this.c;
                boolean z3 = this.b;
                if (njcVar.b) {
                    synchronized (njcVar.a) {
                        try {
                            SharedPreferences.Editor edit = njcVar.j().edit();
                            if (njcVar.currentAccount == 0) {
                                edit.putInt("selectedAccount", njc.t0);
                            }
                            edit.putBoolean("registeredForPush", njcVar.d);
                            edit.putInt("lastSendMessageId", njcVar.e);
                            edit.putInt("contactsSavedCount", njcVar.h);
                            edit.putInt("lastBroadcastId", njcVar.f);
                            edit.putInt("lastContactsSyncTime", njcVar.r);
                            edit.putInt("lastHintsSyncTime", njcVar.s);
                            edit.putBoolean("draftsLoaded", njcVar.w);
                            edit.putBoolean("unreadDialogsLoaded", njcVar.x);
                            edit.putInt("ratingLoadTime", njcVar.E);
                            edit.putInt("botRatingLoadTime", njcVar.F);
                            edit.putInt("botGuestRatingLoadTime", njcVar.G);
                            edit.putInt("webappRatingLoadTime", njcVar.H);
                            edit.putBoolean("contactsReimported", njcVar.I);
                            edit.putInt("loginTime", njcVar.Z);
                            edit.putBoolean("syncContacts", njcVar.V);
                            edit.putBoolean("showCallsTab", njcVar.X);
                            edit.putBoolean("suggestContacts", njcVar.W);
                            edit.putBoolean("hasSecureData", njcVar.Y);
                            edit.putBoolean("notificationsSettingsLoaded4", njcVar.T);
                            edit.putBoolean("notificationsSignUpSettingsLoaded", njcVar.U);
                            edit.putLong("autoDownloadConfigLoadTime", njcVar.b0);
                            edit.putBoolean("hasValidDialogLoadIds", njcVar.J);
                            edit.putInt("sharingMyLocationUntil", njcVar.R);
                            edit.putInt("lastMyLocationShareTime", njcVar.S);
                            edit.putBoolean("filtersLoaded", njcVar.Q);
                            edit.putString("premiumGiftsStickerPack", njcVar.c0);
                            edit.putLong("lastUpdatedPremiumGiftsStickerPack", njcVar.g0);
                            edit.putString("genericAnimationsStickerPack", njcVar.e0);
                            edit.putLong("lastUpdatedGenericAnimations", njcVar.i0);
                            edit.putInt("6migrateOffsetId", njcVar.K);
                            if (njcVar.K != -1) {
                                edit.putInt("6migrateOffsetDate", njcVar.L);
                                edit.putLong("6migrateOffsetUserId", njcVar.M);
                                edit.putLong("6migrateOffsetChatId", njcVar.N);
                                edit.putLong("6migrateOffsetChannelId", njcVar.O);
                                edit.putLong("6migrateOffsetAccess", njcVar.P);
                            }
                            TLRPC.TL_help_termsOfService tL_help_termsOfService = njcVar.a0;
                            if (tL_help_termsOfService != null) {
                                try {
                                    SerializedData serializedData = new SerializedData(tL_help_termsOfService.getObjectSize());
                                    njcVar.a0.serializeToStream(serializedData);
                                    edit.putString("terms", Base64.encodeToString(serializedData.toByteArray(), 0));
                                    serializedData.cleanup();
                                } catch (Exception unused) {
                                }
                            } else {
                                edit.remove("terms");
                            }
                            bna.x();
                            if (njcVar.y != null) {
                                SerializedData serializedData2 = new SerializedData();
                                njcVar.y.serializeToStream(serializedData2);
                                edit.putString("tmpPassword", Base64.encodeToString(serializedData2.toByteArray(), 0));
                                serializedData2.cleanup();
                            } else {
                                edit.remove("tmpPassword");
                            }
                            if (njcVar.c != null) {
                                if (z3) {
                                    SerializedData serializedData3 = new SerializedData();
                                    njcVar.c.serializeToStream(serializedData3);
                                    edit.putString("user", Base64.encodeToString(serializedData3.toByteArray(), 0));
                                    serializedData3.cleanup();
                                }
                            } else {
                                edit.remove("user");
                            }
                            edit.apply();
                        } catch (Exception e) {
                            mf4.g(e, true);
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
                String str = wkc.a;
                b94 b94Var = ((w84) ((w40) ((jj2) this.c).c)).a;
                if (b94Var.d0 != z6) {
                    b94Var.d0 = z6;
                    b94Var.m.e(23, new t84((byte) 1, z6));
                    return;
                }
                return;
            case 4:
                os0 os0Var = (os0) this.c;
                boolean z7 = this.b;
                foa foaVar = os0Var.a0;
                if (z7) {
                    new rs0(foaVar.a, kh6.M0(2131746359, null), new sg2(foaVar, (byte) 8)).show();
                    return;
                } else {
                    foaVar.b(os0Var.a.E);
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
                    user = xi7.s1(fy0Var.I).X1(Long.valueOf(fy0Var.J));
                }
                xx0Var.setBotUser(user);
                if (!z8) {
                    xx0Var.p(fy0Var.I, fy0Var.J);
                }
                dv7.f(xx0Var.N).d(new kv0(xx0Var, (byte) 1));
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
                    i = 2131753015;
                } else {
                    i = 2131748127;
                }
                v11.u(context, kh6.M0(i, null));
                return;
            case 9:
                boolean z11 = this.b;
                nnb nnbVar = ((vu1) this.c).b.s1;
                if (nnbVar != null && z11) {
                    nnbVar.setVisibility(8);
                    return;
                }
                return;
            case 10:
                ma2 ma2Var = (ma2) this.c;
                if (this.b) {
                    ((qa2) ma2Var.x.c).w.setVisibility(4);
                    return;
                }
                return;
            case 11:
                eb2 eb2Var = (eb2) this.c;
                eb2Var.x0.autotranslation = this.b;
                eb2Var.getMessagesController().b4(eb2Var.x0, false);
                return;
            case 12:
                ng2 ng2Var = (ng2) this.c;
                boolean z12 = this.b;
                lg2 lg2Var = ng2Var.m1;
                if (lg2Var != null && lg2Var.d != null && !ng2Var.I) {
                    ng2Var.J0(z12, true);
                    if (ng2Var.B1 != null) {
                        ng2Var.E1 = true;
                        if (!ng2Var.E0()) {
                            wallPaper = ng2Var.n1.g;
                        }
                        TLRPC.WallPaper wallPaper2 = wallPaper;
                        r14 r14Var = ng2Var.B1.a;
                        boolean z13 = r14Var.a;
                        iw1 iw1Var = ng2Var.n1;
                        if (z13) {
                            iw1Var.r(null, wallPaper2, false, Boolean.valueOf(z12), false);
                        } else {
                            iw1Var.r(r14Var, wallPaper2, false, Boolean.valueOf(z12), false);
                        }
                    }
                    if (bm.R1() && (y0 = ng2.y0(z12)) != null && y0 != nwb.I) {
                        if (z12 == ng2Var.p1) {
                            z2 = false;
                        }
                        ng2Var.Y1 = z2;
                        ng2Var.N0(y0);
                    }
                    if (lg2Var.d != null) {
                        while (i3 < lg2Var.d.size()) {
                            ((mg2) lg2Var.d.get(i3)).c = z12 ? 1 : 0;
                            i3++;
                        }
                        lg2Var.f();
                        return;
                    }
                    return;
                }
                return;
            case 13:
                ((fr2) this.c).f(this.b, false);
                return;
            case 14:
                ((ConnectionsManager) this.c).lambda$setIsUpdating$22(this.b);
                return;
            case 15:
                bm3 bm3Var = (bm3) this.c;
                boolean z14 = this.b;
                Activity parentActivity = bm3Var.getParentActivity();
                if (z14) {
                    j = bm3Var.getUserConfig().e();
                } else {
                    j = -1;
                }
                dk.I(parentActivity, j, new fl3(bm3Var), bm3Var.getResourceProvider());
                return;
            case 16:
                k14 k14Var = (k14) this.c;
                if (!this.b) {
                    k14Var.E.setVisibility(8);
                    return;
                }
                return;
            case 17:
                hf4 hf4Var = (hf4) this.c;
                boolean z15 = this.b;
                for (Map.Entry entry : hf4Var.h.entrySet()) {
                    yg4 yg4Var = (yg4) entry.getValue();
                    if (yg4Var.m == 1) {
                        Utilities.d.b(new mjc((byte) 18, yg4Var, z15));
                        bm.f3(new ug4(yg4Var, (byte) 2));
                    }
                }
                for (Map.Entry entry2 : hf4Var.n.entrySet()) {
                    yg4 yg4Var2 = (yg4) entry2.getValue();
                    if (yg4Var2.m == 1) {
                        Utilities.d.b(new mjc((byte) 18, yg4Var2, z15));
                        bm.f3(new ug4(yg4Var2, (byte) 2));
                    }
                }
                return;
            case 18:
                yg4 yg4Var3 = (yg4) this.c;
                boolean z16 = this.b;
                SparseIntArray sparseIntArray = yg4Var3.p;
                if (yg4Var3.i != z16) {
                    yg4Var3.i = z16;
                    if (o21.a) {
                        mf4.b("network changed to slow = " + yg4Var3.i);
                    }
                    for (int i4 = 0; i4 < sparseIntArray.size(); i4++) {
                        ConnectionsManager.getInstance(yg4Var3.a).cancelRequest(sparseIntArray.valueAt(i4), true);
                    }
                    sparseIntArray.clear();
                    yg4Var3.b();
                    yg4Var3.b = false;
                    yg4Var3.c = false;
                    yg4Var3.k = 0;
                    yg4Var3.r = 0;
                    yg4Var3.v = 0L;
                    yg4Var3.w = 0L;
                    yg4Var3.x = 0;
                    yg4Var3.y = null;
                    yg4Var3.z = null;
                    yg4Var3.A = null;
                    yg4Var3.K = 0;
                    Arrays.fill(yg4Var3.g, 0);
                    yg4Var3.N = 0;
                    yg4Var3.P = false;
                    yg4Var3.Q.clear();
                    yg4Var3.d++;
                    if (yg4Var3.i) {
                        i2 = 1;
                    }
                    while (i3 < i2) {
                        yg4Var3.d();
                        i3++;
                    }
                    return;
                }
                return;
            case 19:
                vh4 vh4Var = (vh4) this.c;
                vh4Var.c0(vh4Var.P, this.b);
                return;
            case 20:
                zq4 zq4Var = (zq4) this.c;
                zq4Var.U0(zq4Var.p2, this.b);
                return;
            case 21:
                ix4 ix4Var = (ix4) this.c;
                if (!this.b) {
                    ix4Var.J.setVisibility(8);
                    return;
                }
                return;
            case 22:
                hk5 hk5Var = (hk5) this.c;
                if (!this.b) {
                    hk5Var.r.setVisibility(8);
                    return;
                }
                return;
            case 23:
                boolean z17 = this.b;
                nl3 nl3Var = ((tf6) this.c).b;
                if (z17) {
                    i2 = 0;
                }
                nl3Var.setVisibility(i2);
                return;
            case 24:
                qi6 qi6Var = (qi6) this.c;
                if (!this.b) {
                    qi6Var.b.setVisibility(8);
                    return;
                }
                return;
            case 25:
                ej6 ej6Var = (ej6) this.c;
                boolean z18 = this.b;
                if (!z18) {
                    ej6Var.L = Boolean.FALSE;
                }
                if (!ej6Var.b.isEmpty()) {
                    if (z18) {
                        try {
                            ((xo3) a.i()).getLastLocation(new xi6(ej6Var, (byte) 0));
                            ((xo3) a.i()).requestLocationUpdates(ej6Var.O, ej6Var.r);
                            return;
                        } catch (Throwable th) {
                            mf4.g(th, true);
                            return;
                        }
                    }
                    ej6Var.p();
                    return;
                }
                return;
            case 26:
                nn6 nn6Var = (nn6) this.c;
                if (!this.b) {
                    nn6Var.X.setVisibility(8);
                    return;
                }
                return;
            case 27:
                x67 x67Var = (x67) this.c;
                boolean z19 = this.b;
                ArrayList arrayList = x67Var.c;
                boolean isEmpty = TextUtils.isEmpty(x67Var.t);
                String str2 = x67Var.t;
                x67Var.w = true;
                x67Var.A = false;
                if (isEmpty && !arrayList.isEmpty()) {
                    tL_chatInviteImporter = (TLRPC.TL_chatInviteImporter) k10.g(1, arrayList);
                } else {
                    tL_chatInviteImporter = null;
                }
                if (tL_chatInviteImporter == null) {
                    z = true;
                } else {
                    z = false;
                }
                if (isEmpty && z && z19) {
                    o67Var = new o67(x67Var, (byte) 1);
                }
                o67 o67Var2 = o67Var;
                if (isEmpty) {
                    bm.g3(o67Var2, 300L);
                }
                n67 n67Var = x67Var.i;
                long j2 = x67Var.j;
                LongSparseArray longSparseArray = x67Var.d;
                p67 p67Var = new p67(x67Var, isEmpty, o67Var2, str2, z);
                n67Var.getClass();
                boolean isEmpty2 = TextUtils.isEmpty(str2);
                TLRPC.TL_messages_getChatInviteImporters tL_messages_getChatInviteImporters = new TLRPC.TL_messages_getChatInviteImporters();
                tL_messages_getChatInviteImporters.peer = xi7.s1(n67Var.currentAccount).j1(-j2);
                tL_messages_getChatInviteImporters.requested = true;
                tL_messages_getChatInviteImporters.limit = 30;
                if (!isEmpty2) {
                    tL_messages_getChatInviteImporters.q = str2;
                    tL_messages_getChatInviteImporters.flags |= 4;
                }
                if (tL_chatInviteImporter == null) {
                    tL_messages_getChatInviteImporters.offset_user = new TLRPC.TL_inputUserEmpty();
                } else {
                    tL_messages_getChatInviteImporters.offset_user = n67Var.getMessagesController().q1((TLRPC.User) longSparseArray.get(tL_chatInviteImporter.user_id));
                    tL_messages_getChatInviteImporters.offset_date = tL_chatInviteImporter.date;
                }
                x67Var.v = n67Var.getConnectionsManager().sendRequest(tL_messages_getChatInviteImporters, new au0(n67Var, tL_chatInviteImporter, isEmpty2, j2, p67Var, (byte) 2));
                return;
            case 28:
                xi7 xi7Var = (xi7) this.c;
                boolean z20 = this.b;
                xi7Var.J0 = null;
                xi7Var.K0.clear();
                xi7Var.getNotificationCenter().k(186, new Object[0]);
                if (z20) {
                    xi7Var.getNotificationCenter().k(3, new Object[0]);
                    return;
                }
                return;
            default:
                y48 y48Var = (y48) this.c;
                if (!this.b) {
                    y48Var.x0.setVisibility(8);
                    return;
                }
                return;
        }
    }
}
