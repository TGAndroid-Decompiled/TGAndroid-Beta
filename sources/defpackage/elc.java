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
public final class elc implements Runnable {
    public final byte a;
    public final boolean b;
    public final Object c;

    public elc(byte b, Object obj, boolean z) {
        this.a = b;
        this.c = obj;
        this.b = z;
    }

    @Override
    public final void run() {
        int i;
        dyb y0;
        long j;
        TLRPC.TL_chatInviteImporter tL_chatInviteImporter;
        boolean z;
        TLRPC.User user = null;
        r3 = null;
        r3 = null;
        b77 b77Var = null;
        TLRPC.WallPaper wallPaper = null;
        int i2 = 8;
        boolean z2 = true;
        int i3 = 0;
        switch (this.a) {
            case 0:
                glc glcVar = (glc) this.c;
                boolean z3 = this.b;
                if (glcVar.b) {
                    synchronized (glcVar.a) {
                        try {
                            SharedPreferences.Editor edit = glcVar.j().edit();
                            if (glcVar.currentAccount == 0) {
                                edit.putInt("selectedAccount", glc.t0);
                            }
                            edit.putBoolean("registeredForPush", glcVar.d);
                            edit.putInt("lastSendMessageId", glcVar.e);
                            edit.putInt("contactsSavedCount", glcVar.h);
                            edit.putInt("lastBroadcastId", glcVar.f);
                            edit.putInt("lastContactsSyncTime", glcVar.r);
                            edit.putInt("lastHintsSyncTime", glcVar.s);
                            edit.putBoolean("draftsLoaded", glcVar.w);
                            edit.putBoolean("unreadDialogsLoaded", glcVar.x);
                            edit.putInt("ratingLoadTime", glcVar.E);
                            edit.putInt("botRatingLoadTime", glcVar.F);
                            edit.putInt("botGuestRatingLoadTime", glcVar.G);
                            edit.putInt("webappRatingLoadTime", glcVar.H);
                            edit.putBoolean("contactsReimported", glcVar.I);
                            edit.putInt("loginTime", glcVar.Z);
                            edit.putBoolean("syncContacts", glcVar.V);
                            edit.putBoolean("showCallsTab", glcVar.X);
                            edit.putBoolean("suggestContacts", glcVar.W);
                            edit.putBoolean("hasSecureData", glcVar.Y);
                            edit.putBoolean("notificationsSettingsLoaded4", glcVar.T);
                            edit.putBoolean("notificationsSignUpSettingsLoaded", glcVar.U);
                            edit.putLong("autoDownloadConfigLoadTime", glcVar.b0);
                            edit.putBoolean("hasValidDialogLoadIds", glcVar.J);
                            edit.putInt("sharingMyLocationUntil", glcVar.R);
                            edit.putInt("lastMyLocationShareTime", glcVar.S);
                            edit.putBoolean("filtersLoaded", glcVar.Q);
                            edit.putString("premiumGiftsStickerPack", glcVar.c0);
                            edit.putLong("lastUpdatedPremiumGiftsStickerPack", glcVar.g0);
                            edit.putString("genericAnimationsStickerPack", glcVar.e0);
                            edit.putLong("lastUpdatedGenericAnimations", glcVar.i0);
                            edit.putInt("6migrateOffsetId", glcVar.K);
                            if (glcVar.K != -1) {
                                edit.putInt("6migrateOffsetDate", glcVar.L);
                                edit.putLong("6migrateOffsetUserId", glcVar.M);
                                edit.putLong("6migrateOffsetChatId", glcVar.N);
                                edit.putLong("6migrateOffsetChannelId", glcVar.O);
                                edit.putLong("6migrateOffsetAccess", glcVar.P);
                            }
                            TLRPC.TL_help_termsOfService tL_help_termsOfService = glcVar.a0;
                            if (tL_help_termsOfService != null) {
                                try {
                                    SerializedData serializedData = new SerializedData(tL_help_termsOfService.getObjectSize());
                                    glcVar.a0.serializeToStream(serializedData);
                                    edit.putString("terms", Base64.encodeToString(serializedData.toByteArray(), 0));
                                    serializedData.cleanup();
                                } catch (Exception unused) {
                                }
                            } else {
                                edit.remove("terms");
                            }
                            hoa.x();
                            if (glcVar.y != null) {
                                SerializedData serializedData2 = new SerializedData();
                                glcVar.y.serializeToStream(serializedData2);
                                edit.putString("tmpPassword", Base64.encodeToString(serializedData2.toByteArray(), 0));
                                serializedData2.cleanup();
                            } else {
                                edit.remove("tmpPassword");
                            }
                            if (glcVar.c != null) {
                                if (z3) {
                                    SerializedData serializedData3 = new SerializedData();
                                    glcVar.c.serializeToStream(serializedData3);
                                    edit.putString("user", Base64.encodeToString(serializedData3.toByteArray(), 0));
                                    serializedData3.cleanup();
                                }
                            } else {
                                edit.remove("user");
                            }
                            edit.apply();
                        } catch (Exception e) {
                            cg4.g(e, true);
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
                String str = pmc.a;
                r94 r94Var = ((m94) ((x40) ((vj2) this.c).c)).a;
                if (r94Var.d0 != z6) {
                    r94Var.d0 = z6;
                    r94Var.m.e(23, new j94((byte) 1, z6));
                    return;
                }
                return;
            case 4:
                ps0 ps0Var = (ps0) this.c;
                boolean z7 = this.b;
                lpa lpaVar = ps0Var.a0;
                if (z7) {
                    new ss0(lpaVar.a, ii6.M0(2131746335, null), new ah2(lpaVar, (byte) 8)).show();
                    return;
                } else {
                    lpaVar.b(ps0Var.a.E);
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
                    user = mj7.s1(fy0Var.I).X1(Long.valueOf(fy0Var.J));
                }
                xx0Var.setBotUser(user);
                if (!z8) {
                    xx0Var.p(fy0Var.I, fy0Var.J);
                }
                sv7.f(xx0Var.N).d(new kv0(xx0Var, (byte) 1));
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
                v11.u(context, ii6.M0(i, null));
                return;
            case 9:
                boolean z11 = this.b;
                fpb fpbVar = ((ru1) this.c).b.s1;
                if (fpbVar != null && z11) {
                    fpbVar.setVisibility(8);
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
                        f24 f24Var = vg2Var.B1.a;
                        boolean z13 = f24Var.a;
                        ew1 ew1Var = vg2Var.n1;
                        if (z13) {
                            ew1Var.r(null, wallPaper2, false, Boolean.valueOf(z12), false);
                        } else {
                            ew1Var.r(f24Var, wallPaper2, false, Boolean.valueOf(z12), false);
                        }
                    }
                    if (bm.R1() && (y0 = vg2.y0(z12)) != null && y0 != eyb.I) {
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
                y14 y14Var = (y14) this.c;
                if (!this.b) {
                    y14Var.E.setVisibility(8);
                    return;
                }
                return;
            case 17:
                xf4 xf4Var = (xf4) this.c;
                boolean z15 = this.b;
                for (Map.Entry entry : xf4Var.h.entrySet()) {
                    oh4 oh4Var = (oh4) entry.getValue();
                    if (oh4Var.m == 1) {
                        Utilities.d.b(new elc((byte) 18, oh4Var, z15));
                        bm.f3(new kh4(oh4Var, (byte) 2));
                    }
                }
                for (Map.Entry entry2 : xf4Var.n.entrySet()) {
                    oh4 oh4Var2 = (oh4) entry2.getValue();
                    if (oh4Var2.m == 1) {
                        Utilities.d.b(new elc((byte) 18, oh4Var2, z15));
                        bm.f3(new kh4(oh4Var2, (byte) 2));
                    }
                }
                return;
            case 18:
                oh4 oh4Var3 = (oh4) this.c;
                boolean z16 = this.b;
                SparseIntArray sparseIntArray = oh4Var3.p;
                if (oh4Var3.i != z16) {
                    oh4Var3.i = z16;
                    if (o21.a) {
                        cg4.b("network changed to slow = " + oh4Var3.i);
                    }
                    for (int i4 = 0; i4 < sparseIntArray.size(); i4++) {
                        ConnectionsManager.getInstance(oh4Var3.a).cancelRequest(sparseIntArray.valueAt(i4), true);
                    }
                    sparseIntArray.clear();
                    oh4Var3.b();
                    oh4Var3.b = false;
                    oh4Var3.c = false;
                    oh4Var3.k = 0;
                    oh4Var3.r = 0;
                    oh4Var3.v = 0L;
                    oh4Var3.w = 0L;
                    oh4Var3.x = 0;
                    oh4Var3.y = null;
                    oh4Var3.z = null;
                    oh4Var3.A = null;
                    oh4Var3.K = 0;
                    Arrays.fill(oh4Var3.g, 0);
                    oh4Var3.N = 0;
                    oh4Var3.P = false;
                    oh4Var3.Q.clear();
                    oh4Var3.d++;
                    if (oh4Var3.i) {
                        i2 = 1;
                    }
                    while (i3 < i2) {
                        oh4Var3.d();
                        i3++;
                    }
                    return;
                }
                return;
            case 19:
                ki4 ki4Var = (ki4) this.c;
                ki4Var.d0(ki4Var.P, this.b);
                return;
            case 20:
                nr4 nr4Var = (nr4) this.c;
                nr4Var.U0(nr4Var.p2, this.b);
                return;
            case 21:
                xx4 xx4Var = (xx4) this.c;
                if (!this.b) {
                    xx4Var.J.setVisibility(8);
                    return;
                }
                return;
            case 22:
                el5 el5Var = (el5) this.c;
                if (!this.b) {
                    el5Var.r.setVisibility(8);
                    return;
                }
                return;
            case 23:
                boolean z17 = this.b;
                am3 am3Var = ((rg6) this.c).b;
                if (z17) {
                    i2 = 0;
                }
                am3Var.setVisibility(i2);
                return;
            case 24:
                oj6 oj6Var = (oj6) this.c;
                if (!this.b) {
                    oj6Var.b.setVisibility(8);
                    return;
                }
                return;
            case 25:
                ck6 ck6Var = (ck6) this.c;
                boolean z18 = this.b;
                if (!z18) {
                    ck6Var.L = Boolean.FALSE;
                }
                if (!ck6Var.b.isEmpty()) {
                    if (z18) {
                        try {
                            ((lp3) a.i()).getLastLocation(new vj6(ck6Var, (byte) 0));
                            ((lp3) a.i()).requestLocationUpdates(ck6Var.O, ck6Var.r);
                            return;
                        } catch (Throwable th) {
                            cg4.g(th, true);
                            return;
                        }
                    }
                    ck6Var.p();
                    return;
                }
                return;
            case 26:
                lo6 lo6Var = (lo6) this.c;
                if (!this.b) {
                    lo6Var.X.setVisibility(8);
                    return;
                }
                return;
            case 27:
                k77 k77Var = (k77) this.c;
                boolean z19 = this.b;
                ArrayList arrayList = k77Var.c;
                boolean isEmpty = TextUtils.isEmpty(k77Var.t);
                String str2 = k77Var.t;
                k77Var.w = true;
                k77Var.A = false;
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
                    b77Var = new b77(k77Var, (byte) 1);
                }
                b77 b77Var2 = b77Var;
                if (isEmpty) {
                    bm.g3(b77Var2, 300L);
                }
                a77 a77Var = k77Var.i;
                long j2 = k77Var.j;
                LongSparseArray longSparseArray = k77Var.d;
                c77 c77Var = new c77(k77Var, isEmpty, b77Var2, str2, z);
                a77Var.getClass();
                boolean isEmpty2 = TextUtils.isEmpty(str2);
                TLRPC.TL_messages_getChatInviteImporters tL_messages_getChatInviteImporters = new TLRPC.TL_messages_getChatInviteImporters();
                tL_messages_getChatInviteImporters.peer = mj7.s1(a77Var.currentAccount).j1(-j2);
                tL_messages_getChatInviteImporters.requested = true;
                tL_messages_getChatInviteImporters.limit = 30;
                if (!isEmpty2) {
                    tL_messages_getChatInviteImporters.q = str2;
                    tL_messages_getChatInviteImporters.flags |= 4;
                }
                if (tL_chatInviteImporter == null) {
                    tL_messages_getChatInviteImporters.offset_user = new TLRPC.TL_inputUserEmpty();
                } else {
                    tL_messages_getChatInviteImporters.offset_user = a77Var.getMessagesController().q1((TLRPC.User) longSparseArray.get(tL_chatInviteImporter.user_id));
                    tL_messages_getChatInviteImporters.offset_date = tL_chatInviteImporter.date;
                }
                k77Var.v = a77Var.getConnectionsManager().sendRequest(tL_messages_getChatInviteImporters, new au0(a77Var, tL_chatInviteImporter, isEmpty2, j2, c77Var, (byte) 2));
                return;
            case 28:
                mj7 mj7Var = (mj7) this.c;
                boolean z20 = this.b;
                mj7Var.J0 = null;
                mj7Var.K0.clear();
                mj7Var.getNotificationCenter().k(186, new Object[0]);
                if (z20) {
                    mj7Var.getNotificationCenter().k(3, new Object[0]);
                    return;
                }
                return;
            default:
                s58 s58Var = (s58) this.c;
                if (!this.b) {
                    s58Var.y0.setVisibility(8);
                    return;
                }
                return;
        }
    }
}
