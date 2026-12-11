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
public final class cjc implements Runnable {
    public final byte a;
    public final boolean b;
    public final Object c;

    public cjc(byte b, Object obj, boolean z) {
        this.a = b;
        this.c = obj;
        this.b = z;
    }

    @Override
    public final void run() {
        int i;
        iwb y0;
        long j;
        TLRPC.TL_chatInviteImporter tL_chatInviteImporter;
        boolean z;
        TLRPC.User user = null;
        r3 = null;
        r3 = null;
        c67 c67Var = null;
        TLRPC.WallPaper wallPaper = null;
        int i2 = 8;
        boolean z2 = true;
        int i3 = 0;
        switch (this.a) {
            case 0:
                djc djcVar = (djc) this.c;
                boolean z3 = this.b;
                if (djcVar.b) {
                    synchronized (djcVar.a) {
                        try {
                            SharedPreferences.Editor edit = djcVar.j().edit();
                            if (djcVar.currentAccount == 0) {
                                edit.putInt("selectedAccount", djc.t0);
                            }
                            edit.putBoolean("registeredForPush", djcVar.d);
                            edit.putInt("lastSendMessageId", djcVar.e);
                            edit.putInt("contactsSavedCount", djcVar.h);
                            edit.putInt("lastBroadcastId", djcVar.f);
                            edit.putInt("lastContactsSyncTime", djcVar.r);
                            edit.putInt("lastHintsSyncTime", djcVar.s);
                            edit.putBoolean("draftsLoaded", djcVar.w);
                            edit.putBoolean("unreadDialogsLoaded", djcVar.x);
                            edit.putInt("ratingLoadTime", djcVar.E);
                            edit.putInt("botRatingLoadTime", djcVar.F);
                            edit.putInt("botGuestRatingLoadTime", djcVar.G);
                            edit.putInt("webappRatingLoadTime", djcVar.H);
                            edit.putBoolean("contactsReimported", djcVar.I);
                            edit.putInt("loginTime", djcVar.Z);
                            edit.putBoolean("syncContacts", djcVar.V);
                            edit.putBoolean("showCallsTab", djcVar.X);
                            edit.putBoolean("suggestContacts", djcVar.W);
                            edit.putBoolean("hasSecureData", djcVar.Y);
                            edit.putBoolean("notificationsSettingsLoaded4", djcVar.T);
                            edit.putBoolean("notificationsSignUpSettingsLoaded", djcVar.U);
                            edit.putLong("autoDownloadConfigLoadTime", djcVar.b0);
                            edit.putBoolean("hasValidDialogLoadIds", djcVar.J);
                            edit.putInt("sharingMyLocationUntil", djcVar.R);
                            edit.putInt("lastMyLocationShareTime", djcVar.S);
                            edit.putBoolean("filtersLoaded", djcVar.Q);
                            edit.putString("premiumGiftsStickerPack", djcVar.c0);
                            edit.putLong("lastUpdatedPremiumGiftsStickerPack", djcVar.g0);
                            edit.putString("genericAnimationsStickerPack", djcVar.e0);
                            edit.putLong("lastUpdatedGenericAnimations", djcVar.i0);
                            edit.putInt("6migrateOffsetId", djcVar.K);
                            if (djcVar.K != -1) {
                                edit.putInt("6migrateOffsetDate", djcVar.L);
                                edit.putLong("6migrateOffsetUserId", djcVar.M);
                                edit.putLong("6migrateOffsetChatId", djcVar.N);
                                edit.putLong("6migrateOffsetChannelId", djcVar.O);
                                edit.putLong("6migrateOffsetAccess", djcVar.P);
                            }
                            TLRPC.TL_help_termsOfService tL_help_termsOfService = djcVar.a0;
                            if (tL_help_termsOfService != null) {
                                try {
                                    SerializedData serializedData = new SerializedData(tL_help_termsOfService.getObjectSize());
                                    djcVar.a0.serializeToStream(serializedData);
                                    edit.putString("terms", Base64.encodeToString(serializedData.toByteArray(), 0));
                                    serializedData.cleanup();
                                } catch (Exception unused) {
                                }
                            } else {
                                edit.remove("terms");
                            }
                            uma.x();
                            if (djcVar.y != null) {
                                SerializedData serializedData2 = new SerializedData();
                                djcVar.y.serializeToStream(serializedData2);
                                edit.putString("tmpPassword", Base64.encodeToString(serializedData2.toByteArray(), 0));
                                serializedData2.cleanup();
                            } else {
                                edit.remove("tmpPassword");
                            }
                            if (djcVar.c != null) {
                                if (z3) {
                                    SerializedData serializedData3 = new SerializedData();
                                    djcVar.c.serializeToStream(serializedData3);
                                    edit.putString("user", Base64.encodeToString(serializedData3.toByteArray(), 0));
                                    serializedData3.cleanup();
                                }
                            } else {
                                edit.remove("user");
                            }
                            edit.apply();
                        } catch (Exception e) {
                            lf4.g(e, true);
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
                String str = nkc.a;
                a94 a94Var = ((v84) ((w40) ((jj2) this.c).c)).a;
                if (a94Var.d0 != z6) {
                    a94Var.d0 = z6;
                    a94Var.m.e(23, new s84((byte) 1, z6));
                    return;
                }
                return;
            case 4:
                ps0 ps0Var = (ps0) this.c;
                boolean z7 = this.b;
                zna znaVar = ps0Var.a0;
                if (z7) {
                    new ss0(znaVar.a, jh6.M0(2131746351, null), new rg2(znaVar, (byte) 8)).show();
                    return;
                } else {
                    znaVar.b(ps0Var.a.E);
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
                    user = li7.s1(fy0Var.I).X1(Long.valueOf(fy0Var.J));
                }
                xx0Var.setBotUser(user);
                if (!z8) {
                    xx0Var.p(fy0Var.I, fy0Var.J);
                }
                ru7.f(xx0Var.N).d(new kv0(xx0Var, (byte) 1));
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
                    i = 2131748119;
                }
                v11.u(context, jh6.M0(i, null));
                return;
            case 9:
                boolean z11 = this.b;
                jnb jnbVar = ((su1) this.c).b.s1;
                if (jnbVar != null && z11) {
                    jnbVar.setVisibility(8);
                    return;
                }
                return;
            case 10:
                ka2 ka2Var = (ka2) this.c;
                if (this.b) {
                    ((oa2) ka2Var.x.c).w.setVisibility(4);
                    return;
                }
                return;
            case 11:
                cb2 cb2Var = (cb2) this.c;
                cb2Var.x0.autotranslation = this.b;
                cb2Var.getMessagesController().b4(cb2Var.x0, false);
                return;
            case 12:
                mg2 mg2Var = (mg2) this.c;
                boolean z12 = this.b;
                kg2 kg2Var = mg2Var.m1;
                if (kg2Var != null && kg2Var.d != null && !mg2Var.I) {
                    mg2Var.J0(z12, true);
                    if (mg2Var.B1 != null) {
                        mg2Var.E1 = true;
                        if (!mg2Var.E0()) {
                            wallPaper = mg2Var.n1.g;
                        }
                        TLRPC.WallPaper wallPaper2 = wallPaper;
                        p14 p14Var = mg2Var.B1.a;
                        boolean z13 = p14Var.a;
                        fw1 fw1Var = mg2Var.n1;
                        if (z13) {
                            fw1Var.r(null, wallPaper2, false, Boolean.valueOf(z12), false);
                        } else {
                            fw1Var.r(p14Var, wallPaper2, false, Boolean.valueOf(z12), false);
                        }
                    }
                    if (am.R1() && (y0 = mg2.y0(z12)) != null && y0 != jwb.I) {
                        if (z12 == mg2Var.p1) {
                            z2 = false;
                        }
                        mg2Var.Y1 = z2;
                        mg2Var.N0(y0);
                    }
                    if (kg2Var.d != null) {
                        while (i3 < kg2Var.d.size()) {
                            ((lg2) kg2Var.d.get(i3)).c = z12 ? 1 : 0;
                            i3++;
                        }
                        kg2Var.f();
                        return;
                    }
                    return;
                }
                return;
            case 13:
                ((er2) this.c).f(this.b, false);
                return;
            case 14:
                ((ConnectionsManager) this.c).lambda$setIsUpdating$22(this.b);
                return;
            case 15:
                am3 am3Var = (am3) this.c;
                boolean z14 = this.b;
                Activity parentActivity = am3Var.getParentActivity();
                if (z14) {
                    j = am3Var.getUserConfig().e();
                } else {
                    j = -1;
                }
                ck.I(parentActivity, j, new el3(am3Var), am3Var.getResourceProvider());
                return;
            case 16:
                i14 i14Var = (i14) this.c;
                if (!this.b) {
                    i14Var.E.setVisibility(8);
                    return;
                }
                return;
            case 17:
                gf4 gf4Var = (gf4) this.c;
                boolean z15 = this.b;
                for (Map.Entry entry : gf4Var.h.entrySet()) {
                    xg4 xg4Var = (xg4) entry.getValue();
                    if (xg4Var.m == 1) {
                        Utilities.d.b(new cjc((byte) 18, xg4Var, z15));
                        am.f3(new tg4(xg4Var, (byte) 2));
                    }
                }
                for (Map.Entry entry2 : gf4Var.n.entrySet()) {
                    xg4 xg4Var2 = (xg4) entry2.getValue();
                    if (xg4Var2.m == 1) {
                        Utilities.d.b(new cjc((byte) 18, xg4Var2, z15));
                        am.f3(new tg4(xg4Var2, (byte) 2));
                    }
                }
                return;
            case 18:
                xg4 xg4Var3 = (xg4) this.c;
                boolean z16 = this.b;
                SparseIntArray sparseIntArray = xg4Var3.p;
                if (xg4Var3.i != z16) {
                    xg4Var3.i = z16;
                    if (o21.a) {
                        lf4.b("network changed to slow = " + xg4Var3.i);
                    }
                    for (int i4 = 0; i4 < sparseIntArray.size(); i4++) {
                        ConnectionsManager.getInstance(xg4Var3.a).cancelRequest(sparseIntArray.valueAt(i4), true);
                    }
                    sparseIntArray.clear();
                    xg4Var3.b();
                    xg4Var3.b = false;
                    xg4Var3.c = false;
                    xg4Var3.k = 0;
                    xg4Var3.r = 0;
                    xg4Var3.v = 0L;
                    xg4Var3.w = 0L;
                    xg4Var3.x = 0;
                    xg4Var3.y = null;
                    xg4Var3.z = null;
                    xg4Var3.A = null;
                    xg4Var3.K = 0;
                    Arrays.fill(xg4Var3.g, 0);
                    xg4Var3.N = 0;
                    xg4Var3.P = false;
                    xg4Var3.Q.clear();
                    xg4Var3.d++;
                    if (xg4Var3.i) {
                        i2 = 1;
                    }
                    while (i3 < i2) {
                        xg4Var3.d();
                        i3++;
                    }
                    return;
                }
                return;
            case 19:
                uh4 uh4Var = (uh4) this.c;
                uh4Var.d0(uh4Var.P, this.b);
                return;
            case 20:
                xq4 xq4Var = (xq4) this.c;
                xq4Var.U0(xq4Var.p2, this.b);
                return;
            case 21:
                gx4 gx4Var = (gx4) this.c;
                if (!this.b) {
                    gx4Var.J.setVisibility(8);
                    return;
                }
                return;
            case 22:
                gk5 gk5Var = (gk5) this.c;
                if (!this.b) {
                    gk5Var.r.setVisibility(8);
                    return;
                }
                return;
            case 23:
                boolean z17 = this.b;
                ml3 ml3Var = ((sf6) this.c).b;
                if (z17) {
                    i2 = 0;
                }
                ml3Var.setVisibility(i2);
                return;
            case 24:
                pi6 pi6Var = (pi6) this.c;
                if (!this.b) {
                    pi6Var.b.setVisibility(8);
                    return;
                }
                return;
            case 25:
                dj6 dj6Var = (dj6) this.c;
                boolean z18 = this.b;
                if (!z18) {
                    dj6Var.L = Boolean.FALSE;
                }
                if (!dj6Var.b.isEmpty()) {
                    if (z18) {
                        try {
                            ((wo3) a.i()).getLastLocation(new wi6(dj6Var, (byte) 0));
                            ((wo3) a.i()).requestLocationUpdates(dj6Var.O, dj6Var.r);
                            return;
                        } catch (Throwable th) {
                            lf4.g(th, true);
                            return;
                        }
                    }
                    dj6Var.p();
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
                l67 l67Var = (l67) this.c;
                boolean z19 = this.b;
                ArrayList arrayList = l67Var.c;
                boolean isEmpty = TextUtils.isEmpty(l67Var.t);
                String str2 = l67Var.t;
                l67Var.w = true;
                l67Var.A = false;
                if (isEmpty && !arrayList.isEmpty()) {
                    tL_chatInviteImporter = (TLRPC.TL_chatInviteImporter) j10.g(1, arrayList);
                } else {
                    tL_chatInviteImporter = null;
                }
                if (tL_chatInviteImporter == null) {
                    z = true;
                } else {
                    z = false;
                }
                if (isEmpty && z && z19) {
                    c67Var = new c67(l67Var, (byte) 1);
                }
                c67 c67Var2 = c67Var;
                if (isEmpty) {
                    am.g3(c67Var2, 300L);
                }
                b67 b67Var = l67Var.i;
                long j2 = l67Var.j;
                LongSparseArray longSparseArray = l67Var.d;
                d67 d67Var = new d67(l67Var, isEmpty, c67Var2, str2, z);
                b67Var.getClass();
                boolean isEmpty2 = TextUtils.isEmpty(str2);
                TLRPC.TL_messages_getChatInviteImporters tL_messages_getChatInviteImporters = new TLRPC.TL_messages_getChatInviteImporters();
                tL_messages_getChatInviteImporters.peer = li7.s1(b67Var.currentAccount).j1(-j2);
                tL_messages_getChatInviteImporters.requested = true;
                tL_messages_getChatInviteImporters.limit = 30;
                if (!isEmpty2) {
                    tL_messages_getChatInviteImporters.q = str2;
                    tL_messages_getChatInviteImporters.flags |= 4;
                }
                if (tL_chatInviteImporter == null) {
                    tL_messages_getChatInviteImporters.offset_user = new TLRPC.TL_inputUserEmpty();
                } else {
                    tL_messages_getChatInviteImporters.offset_user = b67Var.getMessagesController().q1((TLRPC.User) longSparseArray.get(tL_chatInviteImporter.user_id));
                    tL_messages_getChatInviteImporters.offset_date = tL_chatInviteImporter.date;
                }
                l67Var.v = b67Var.getConnectionsManager().sendRequest(tL_messages_getChatInviteImporters, new au0(b67Var, tL_chatInviteImporter, isEmpty2, j2, d67Var, (byte) 2));
                return;
            case 28:
                li7 li7Var = (li7) this.c;
                boolean z20 = this.b;
                li7Var.J0 = null;
                li7Var.K0.clear();
                li7Var.getNotificationCenter().k(186, new Object[0]);
                if (z20) {
                    li7Var.getNotificationCenter().k(3, new Object[0]);
                    return;
                }
                return;
            default:
                m48 m48Var = (m48) this.c;
                if (!this.b) {
                    m48Var.x0.setVisibility(8);
                    return;
                }
                return;
        }
    }
}
