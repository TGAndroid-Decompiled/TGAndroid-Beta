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
public final class odc implements Runnable {
    public final byte a;
    public final boolean b;
    public final Object c;

    public odc(byte b, Object obj, boolean z) {
        this.a = b;
        this.c = obj;
        this.b = z;
    }

    @Override
    public final void run() {
        int i;
        oqb E0;
        long j;
        TLRPC.TL_chatInviteImporter tL_chatInviteImporter;
        boolean z;
        int i2 = 8;
        TLRPC.User user = null;
        r4 = null;
        r4 = null;
        z17 z17Var = null;
        TLRPC.WallPaper wallPaper = null;
        boolean z2 = true;
        int i3 = 0;
        switch (this.a) {
            case 0:
                pdc pdcVar = (pdc) this.c;
                boolean z3 = this.b;
                if (pdcVar.b) {
                    synchronized (pdcVar.a) {
                        try {
                            SharedPreferences.Editor edit = pdcVar.j().edit();
                            if (pdcVar.currentAccount == 0) {
                                edit.putInt("selectedAccount", pdc.t0);
                            }
                            edit.putBoolean("registeredForPush", pdcVar.d);
                            edit.putInt("lastSendMessageId", pdcVar.e);
                            edit.putInt("contactsSavedCount", pdcVar.h);
                            edit.putInt("lastBroadcastId", pdcVar.f);
                            edit.putInt("lastContactsSyncTime", pdcVar.r);
                            edit.putInt("lastHintsSyncTime", pdcVar.s);
                            edit.putBoolean("draftsLoaded", pdcVar.w);
                            edit.putBoolean("unreadDialogsLoaded", pdcVar.x);
                            edit.putInt("ratingLoadTime", pdcVar.E);
                            edit.putInt("botRatingLoadTime", pdcVar.F);
                            edit.putInt("botGuestRatingLoadTime", pdcVar.G);
                            edit.putInt("webappRatingLoadTime", pdcVar.H);
                            edit.putBoolean("contactsReimported", pdcVar.I);
                            edit.putInt("loginTime", pdcVar.Z);
                            edit.putBoolean("syncContacts", pdcVar.V);
                            edit.putBoolean("showCallsTab", pdcVar.X);
                            edit.putBoolean("suggestContacts", pdcVar.W);
                            edit.putBoolean("hasSecureData", pdcVar.Y);
                            edit.putBoolean("notificationsSettingsLoaded4", pdcVar.T);
                            edit.putBoolean("notificationsSignUpSettingsLoaded", pdcVar.U);
                            edit.putLong("autoDownloadConfigLoadTime", pdcVar.b0);
                            edit.putBoolean("hasValidDialogLoadIds", pdcVar.J);
                            edit.putInt("sharingMyLocationUntil", pdcVar.R);
                            edit.putInt("lastMyLocationShareTime", pdcVar.S);
                            edit.putBoolean("filtersLoaded", pdcVar.Q);
                            edit.putString("premiumGiftsStickerPack", pdcVar.c0);
                            edit.putLong("lastUpdatedPremiumGiftsStickerPack", pdcVar.g0);
                            edit.putString("genericAnimationsStickerPack", pdcVar.e0);
                            edit.putLong("lastUpdatedGenericAnimations", pdcVar.i0);
                            edit.putInt("6migrateOffsetId", pdcVar.K);
                            if (pdcVar.K != -1) {
                                edit.putInt("6migrateOffsetDate", pdcVar.L);
                                edit.putLong("6migrateOffsetUserId", pdcVar.M);
                                edit.putLong("6migrateOffsetChatId", pdcVar.N);
                                edit.putLong("6migrateOffsetChannelId", pdcVar.O);
                                edit.putLong("6migrateOffsetAccess", pdcVar.P);
                            }
                            TLRPC.TL_help_termsOfService tL_help_termsOfService = pdcVar.a0;
                            if (tL_help_termsOfService != null) {
                                try {
                                    SerializedData serializedData = new SerializedData(tL_help_termsOfService.getObjectSize());
                                    pdcVar.a0.serializeToStream(serializedData);
                                    edit.putString("terms", Base64.encodeToString(serializedData.toByteArray(), 0));
                                    serializedData.cleanup();
                                } catch (Exception unused) {
                                }
                            } else {
                                edit.remove("terms");
                            }
                            kha.x();
                            if (pdcVar.y != null) {
                                SerializedData serializedData2 = new SerializedData();
                                pdcVar.y.serializeToStream(serializedData2);
                                edit.putString("tmpPassword", Base64.encodeToString(serializedData2.toByteArray(), 0));
                                serializedData2.cleanup();
                            } else {
                                edit.remove("tmpPassword");
                            }
                            if (pdcVar.c != null) {
                                if (z3) {
                                    SerializedData serializedData3 = new SerializedData();
                                    pdcVar.c.serializeToStream(serializedData3);
                                    edit.putString("user", Base64.encodeToString(serializedData3.toByteArray(), 0));
                                    serializedData3.cleanup();
                                }
                            } else {
                                edit.remove("user");
                            }
                            edit.apply();
                        } catch (Exception e) {
                            yc4.g(e, true);
                        }
                    }
                    return;
                }
                return;
            case 1:
                b1 b1Var = (b1) this.c;
                boolean z4 = this.b;
                b1Var.L2 = null;
                b1Var.J2 = z4;
                if (z4) {
                    b1Var.K2 = SystemClock.uptimeMillis();
                }
                b1Var.B2.setLoading(z4);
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
                String str = xec.a;
                b74 b74Var = ((w64) ((o30) ((th2) this.c).c)).a;
                if (b74Var.d0 != z6) {
                    b74Var.d0 = z6;
                    b74Var.m.e(23, new t64((byte) 1, z6));
                    return;
                }
                return;
            case 4:
                gr0 gr0Var = (gr0) this.c;
                boolean z7 = this.b;
                oia oiaVar = gr0Var.a0;
                if (z7) {
                    new jr0(oiaVar.a, sc6.M0(2131746412, null), new cf2(oiaVar, (byte) 8)).show();
                    return;
                } else {
                    oiaVar.b(gr0Var.a.E);
                    return;
                }
            case 5:
                xw0 xw0Var = (xw0) this.c;
                boolean z8 = this.b;
                vw0 vw0Var = xw0Var.F;
                pw0 pw0Var = xw0Var.E;
                if (pw0Var.getWebView() != null) {
                    pw0Var.getWebView().animate().cancel();
                    pw0Var.getWebView().animate().alpha(0.0f).start();
                }
                vw0Var.setLoadProgress(0.0f);
                vw0Var.setAlpha(1.0f);
                vw0Var.setVisibility(0);
                if (!z8) {
                    user = ce7.s1(xw0Var.I).X1(Long.valueOf(xw0Var.J));
                }
                pw0Var.setBotUser(user);
                if (!z8) {
                    pw0Var.p(xw0Var.I, xw0Var.J);
                }
                ep7.f(pw0Var.N).d(new bu0(pw0Var, (byte) 1));
                return;
            case 6:
                boolean z9 = this.b;
                yz0 yz0Var = ((h01) this.c).d;
                boolean z10 = !z9;
                yz0Var.getClass();
                if (!z10) {
                    z2 = false;
                }
                yz0Var.y = z2;
                return;
            case 7:
                ((CameraController) this.c).lambda$recordVideo$11(this.b);
                return;
            case 8:
                Context context = (Context) this.c;
                if (this.b) {
                    i = 2131753014;
                } else {
                    i = 2131748138;
                }
                n01.u(context, sc6.M0(i, null));
                return;
            case 9:
                boolean z11 = this.b;
                qhb qhbVar = ((nt1) this.c).b.s1;
                if (qhbVar != null && z11) {
                    qhbVar.setVisibility(8);
                    return;
                }
                return;
            case 10:
                v82 v82Var = (v82) this.c;
                if (this.b) {
                    ((z82) v82Var.x.c).w.setVisibility(4);
                    return;
                }
                return;
            case 11:
                m92 m92Var = (m92) this.c;
                m92Var.x0.autotranslation = this.b;
                m92Var.getMessagesController().a4(m92Var.x0, false);
                return;
            case 12:
                xe2 xe2Var = (xe2) this.c;
                boolean z12 = this.b;
                ve2 ve2Var = xe2Var.q1;
                if (ve2Var != null && ve2Var.d != null && !xe2Var.J) {
                    xe2Var.P0(z12, true);
                    if (xe2Var.F1 != null) {
                        xe2Var.I1 = true;
                        if (!xe2Var.K0()) {
                            wallPaper = xe2Var.r1.g;
                        }
                        TLRPC.WallPaper wallPaper2 = wallPaper;
                        nz3 nz3Var = xe2Var.F1.a;
                        boolean z13 = nz3Var.a;
                        av1 av1Var = xe2Var.r1;
                        if (z13) {
                            av1Var.q(null, wallPaper2, false, Boolean.valueOf(z12), false);
                        } else {
                            av1Var.q(nz3Var, wallPaper2, false, Boolean.valueOf(z12), false);
                        }
                    }
                    if (gl.P1() && (E0 = xe2.E0(z12)) != null && E0 != pqb.I) {
                        if (z12 == xe2Var.t1) {
                            z2 = false;
                        }
                        xe2Var.c2 = z2;
                        xe2Var.T0(E0);
                    }
                    if (ve2Var.d != null) {
                        while (i3 < ve2Var.d.size()) {
                            ((we2) ve2Var.d.get(i3)).c = z12 ? 1 : 0;
                            i3++;
                        }
                        ve2Var.f();
                        return;
                    }
                    return;
                }
                return;
            case 13:
                ((op2) this.c).f(this.b, false);
                return;
            case 14:
                ((ConnectionsManager) this.c).lambda$setIsUpdating$22(this.b);
                return;
            case 15:
                dk3 dk3Var = (dk3) this.c;
                boolean z14 = this.b;
                Activity parentActivity = dk3Var.getParentActivity();
                if (z14) {
                    j = dk3Var.getUserConfig().e();
                } else {
                    j = -1;
                }
                ij.J(parentActivity, j, new gj3(dk3Var), dk3Var.getResourceProvider());
                return;
            case 16:
                gz3 gz3Var = (gz3) this.c;
                if (!this.b) {
                    gz3Var.E.setVisibility(8);
                    return;
                }
                return;
            case 17:
                tc4 tc4Var = (tc4) this.c;
                boolean z15 = this.b;
                for (Map.Entry entry : tc4Var.h.entrySet()) {
                    je4 je4Var = (je4) entry.getValue();
                    if (je4Var.m == 1) {
                        Utilities.d.c(new odc((byte) 18, je4Var, z15));
                        gl.d3(new fe4(je4Var, (byte) 2));
                    }
                }
                for (Map.Entry entry2 : tc4Var.n.entrySet()) {
                    je4 je4Var2 = (je4) entry2.getValue();
                    if (je4Var2.m == 1) {
                        Utilities.d.c(new odc((byte) 18, je4Var2, z15));
                        gl.d3(new fe4(je4Var2, (byte) 2));
                    }
                }
                return;
            case 18:
                je4 je4Var3 = (je4) this.c;
                boolean z16 = this.b;
                SparseIntArray sparseIntArray = je4Var3.p;
                if (je4Var3.i != z16) {
                    je4Var3.i = z16;
                    if (g11.a) {
                        yc4.b("network changed to slow = " + je4Var3.i);
                    }
                    for (int i4 = 0; i4 < sparseIntArray.size(); i4++) {
                        ConnectionsManager.getInstance(je4Var3.a).cancelRequest(sparseIntArray.valueAt(i4), true);
                    }
                    sparseIntArray.clear();
                    je4Var3.b();
                    je4Var3.b = false;
                    je4Var3.c = false;
                    je4Var3.k = 0;
                    je4Var3.r = 0;
                    je4Var3.v = 0L;
                    je4Var3.w = 0L;
                    je4Var3.x = 0;
                    je4Var3.y = null;
                    je4Var3.z = null;
                    je4Var3.A = null;
                    je4Var3.K = 0;
                    Arrays.fill(je4Var3.g, 0);
                    je4Var3.N = 0;
                    je4Var3.P = false;
                    je4Var3.Q.clear();
                    je4Var3.d++;
                    if (je4Var3.i) {
                        i2 = 1;
                    }
                    while (i3 < i2) {
                        je4Var3.d();
                        i3++;
                    }
                    return;
                }
                return;
            case 19:
                gf4 gf4Var = (gf4) this.c;
                gf4Var.a0(gf4Var.P, this.b);
                return;
            case 20:
                no4 no4Var = (no4) this.c;
                no4Var.a1(no4Var.t2, this.b);
                return;
            case 21:
                pu4 pu4Var = (pu4) this.c;
                if (!this.b) {
                    pu4Var.J.setVisibility(8);
                    return;
                }
                return;
            case 22:
                sf5 sf5Var = (sf5) this.c;
                if (!this.b) {
                    sf5Var.r.setVisibility(8);
                    return;
                }
                return;
            case 23:
                boolean z17 = this.b;
                pj3 pj3Var = ((bb6) this.c).b;
                if (z17) {
                    i2 = 0;
                }
                pj3Var.setVisibility(i2);
                return;
            case 24:
                yd6 yd6Var = (yd6) this.c;
                if (!this.b) {
                    yd6Var.b.setVisibility(8);
                    return;
                }
                return;
            case 25:
                me6 me6Var = (me6) this.c;
                boolean z18 = this.b;
                if (!z18) {
                    me6Var.L = Boolean.FALSE;
                }
                if (!me6Var.b.isEmpty()) {
                    if (z18) {
                        try {
                            ((zm3) a.i()).getLastLocation(new fe6(me6Var, (byte) 0));
                            ((zm3) a.i()).requestLocationUpdates(me6Var.O, me6Var.r);
                            return;
                        } catch (Throwable th) {
                            yc4.g(th, true);
                            return;
                        }
                    }
                    me6Var.p();
                    return;
                }
                return;
            case 26:
                vi6 vi6Var = (vi6) this.c;
                if (!this.b) {
                    vi6Var.X.setVisibility(8);
                    return;
                }
                return;
            case 27:
                i27 i27Var = (i27) this.c;
                boolean z19 = this.b;
                ArrayList arrayList = i27Var.c;
                boolean isEmpty = TextUtils.isEmpty(i27Var.t);
                String str2 = i27Var.t;
                i27Var.w = true;
                i27Var.A = false;
                if (isEmpty && !arrayList.isEmpty()) {
                    tL_chatInviteImporter = (TLRPC.TL_chatInviteImporter) b00.g(1, arrayList);
                } else {
                    tL_chatInviteImporter = null;
                }
                if (tL_chatInviteImporter == null) {
                    z = true;
                } else {
                    z = false;
                }
                if (isEmpty && z && z19) {
                    z17Var = new z17(i27Var, (byte) 1);
                }
                z17 z17Var2 = z17Var;
                if (isEmpty) {
                    gl.e3(z17Var2, 300L);
                }
                y17 y17Var = i27Var.i;
                long j2 = i27Var.j;
                LongSparseArray longSparseArray = i27Var.d;
                a27 a27Var = new a27(i27Var, isEmpty, z17Var2, str2, z);
                y17Var.getClass();
                boolean isEmpty2 = TextUtils.isEmpty(str2);
                TLRPC.TL_messages_getChatInviteImporters tL_messages_getChatInviteImporters = new TLRPC.TL_messages_getChatInviteImporters();
                tL_messages_getChatInviteImporters.peer = ce7.s1(y17Var.currentAccount).j1(-j2);
                tL_messages_getChatInviteImporters.requested = true;
                tL_messages_getChatInviteImporters.limit = 30;
                if (!isEmpty2) {
                    tL_messages_getChatInviteImporters.q = str2;
                    tL_messages_getChatInviteImporters.flags |= 4;
                }
                if (tL_chatInviteImporter == null) {
                    tL_messages_getChatInviteImporters.offset_user = new TLRPC.TL_inputUserEmpty();
                } else {
                    tL_messages_getChatInviteImporters.offset_user = y17Var.getMessagesController().q1((TLRPC.User) longSparseArray.get(tL_chatInviteImporter.user_id));
                    tL_messages_getChatInviteImporters.offset_date = tL_chatInviteImporter.date;
                }
                i27Var.v = y17Var.getConnectionsManager().sendRequest(tL_messages_getChatInviteImporters, new rs0(y17Var, tL_chatInviteImporter, isEmpty2, j2, a27Var, (byte) 2));
                return;
            default:
                ce7 ce7Var = (ce7) this.c;
                boolean z20 = this.b;
                ce7Var.H0 = null;
                ce7Var.I0.clear();
                ce7Var.getNotificationCenter().k(185, new Object[0]);
                if (z20) {
                    ce7Var.getNotificationCenter().k(3, new Object[0]);
                    return;
                }
                return;
        }
    }
}
