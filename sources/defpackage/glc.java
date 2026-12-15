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
public final class glc implements Runnable {
    public final byte a;
    public final boolean b;
    public final Object c;

    public glc(byte b, Object obj, boolean z) {
        this.a = b;
        this.c = obj;
        this.b = z;
    }

    @Override
    public final void run() {
        int i;
        fyb y0;
        long j;
        TLRPC.TL_chatInviteImporter tL_chatInviteImporter;
        boolean z;
        TLRPC.User user = null;
        r3 = null;
        r3 = null;
        d77 d77Var = null;
        TLRPC.WallPaper wallPaper = null;
        int i2 = 8;
        boolean z2 = true;
        int i3 = 0;
        switch (this.a) {
            case 0:
                ilc ilcVar = (ilc) this.c;
                boolean z3 = this.b;
                if (ilcVar.b) {
                    synchronized (ilcVar.a) {
                        try {
                            SharedPreferences.Editor edit = ilcVar.j().edit();
                            if (ilcVar.currentAccount == 0) {
                                edit.putInt("selectedAccount", ilc.t0);
                            }
                            edit.putBoolean("registeredForPush", ilcVar.d);
                            edit.putInt("lastSendMessageId", ilcVar.e);
                            edit.putInt("contactsSavedCount", ilcVar.h);
                            edit.putInt("lastBroadcastId", ilcVar.f);
                            edit.putInt("lastContactsSyncTime", ilcVar.r);
                            edit.putInt("lastHintsSyncTime", ilcVar.s);
                            edit.putBoolean("draftsLoaded", ilcVar.w);
                            edit.putBoolean("unreadDialogsLoaded", ilcVar.x);
                            edit.putInt("ratingLoadTime", ilcVar.E);
                            edit.putInt("botRatingLoadTime", ilcVar.F);
                            edit.putInt("botGuestRatingLoadTime", ilcVar.G);
                            edit.putInt("webappRatingLoadTime", ilcVar.H);
                            edit.putBoolean("contactsReimported", ilcVar.I);
                            edit.putInt("loginTime", ilcVar.Z);
                            edit.putBoolean("syncContacts", ilcVar.V);
                            edit.putBoolean("showCallsTab", ilcVar.X);
                            edit.putBoolean("suggestContacts", ilcVar.W);
                            edit.putBoolean("hasSecureData", ilcVar.Y);
                            edit.putBoolean("notificationsSettingsLoaded4", ilcVar.T);
                            edit.putBoolean("notificationsSignUpSettingsLoaded", ilcVar.U);
                            edit.putLong("autoDownloadConfigLoadTime", ilcVar.b0);
                            edit.putBoolean("hasValidDialogLoadIds", ilcVar.J);
                            edit.putInt("sharingMyLocationUntil", ilcVar.R);
                            edit.putInt("lastMyLocationShareTime", ilcVar.S);
                            edit.putBoolean("filtersLoaded", ilcVar.Q);
                            edit.putString("premiumGiftsStickerPack", ilcVar.c0);
                            edit.putLong("lastUpdatedPremiumGiftsStickerPack", ilcVar.g0);
                            edit.putString("genericAnimationsStickerPack", ilcVar.e0);
                            edit.putLong("lastUpdatedGenericAnimations", ilcVar.i0);
                            edit.putInt("6migrateOffsetId", ilcVar.K);
                            if (ilcVar.K != -1) {
                                edit.putInt("6migrateOffsetDate", ilcVar.L);
                                edit.putLong("6migrateOffsetUserId", ilcVar.M);
                                edit.putLong("6migrateOffsetChatId", ilcVar.N);
                                edit.putLong("6migrateOffsetChannelId", ilcVar.O);
                                edit.putLong("6migrateOffsetAccess", ilcVar.P);
                            }
                            TLRPC.TL_help_termsOfService tL_help_termsOfService = ilcVar.a0;
                            if (tL_help_termsOfService != null) {
                                try {
                                    SerializedData serializedData = new SerializedData(tL_help_termsOfService.getObjectSize());
                                    ilcVar.a0.serializeToStream(serializedData);
                                    edit.putString("terms", Base64.encodeToString(serializedData.toByteArray(), 0));
                                    serializedData.cleanup();
                                } catch (Exception unused) {
                                }
                            } else {
                                edit.remove("terms");
                            }
                            joa.x();
                            if (ilcVar.y != null) {
                                SerializedData serializedData2 = new SerializedData();
                                ilcVar.y.serializeToStream(serializedData2);
                                edit.putString("tmpPassword", Base64.encodeToString(serializedData2.toByteArray(), 0));
                                serializedData2.cleanup();
                            } else {
                                edit.remove("tmpPassword");
                            }
                            if (ilcVar.c != null) {
                                if (z3) {
                                    SerializedData serializedData3 = new SerializedData();
                                    ilcVar.c.serializeToStream(serializedData3);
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
                String str = smc.a;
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
                npa npaVar = ps0Var.a0;
                if (z7) {
                    new ss0(npaVar.a, ki6.M0(2131746335, null), new ah2(npaVar, (byte) 8)).show();
                    return;
                } else {
                    npaVar.b(ps0Var.a.E);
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
                    user = oj7.s1(fy0Var.I).X1(Long.valueOf(fy0Var.J));
                }
                xx0Var.setBotUser(user);
                if (!z8) {
                    xx0Var.p(fy0Var.I, fy0Var.J);
                }
                uv7.f(xx0Var.N).d(new kv0(xx0Var, (byte) 1));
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
                v11.u(context, ki6.M0(i, null));
                return;
            case 9:
                boolean z11 = this.b;
                hpb hpbVar = ((ru1) this.c).b.s1;
                if (hpbVar != null && z11) {
                    hpbVar.setVisibility(8);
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
                    if (bm.R1() && (y0 = vg2.y0(z12)) != null && y0 != gyb.I) {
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
                        Utilities.d.b(new glc((byte) 18, oh4Var, z15));
                        bm.f3(new kh4(oh4Var, (byte) 2));
                    }
                }
                for (Map.Entry entry2 : xf4Var.n.entrySet()) {
                    oh4 oh4Var2 = (oh4) entry2.getValue();
                    if (oh4Var2.m == 1) {
                        Utilities.d.b(new glc((byte) 18, oh4Var2, z15));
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
                zx4 zx4Var = (zx4) this.c;
                if (!this.b) {
                    zx4Var.J.setVisibility(8);
                    return;
                }
                return;
            case 22:
                gl5 gl5Var = (gl5) this.c;
                if (!this.b) {
                    gl5Var.r.setVisibility(8);
                    return;
                }
                return;
            case 23:
                boolean z17 = this.b;
                am3 am3Var = ((tg6) this.c).b;
                if (z17) {
                    i2 = 0;
                }
                am3Var.setVisibility(i2);
                return;
            case 24:
                qj6 qj6Var = (qj6) this.c;
                if (!this.b) {
                    qj6Var.b.setVisibility(8);
                    return;
                }
                return;
            case 25:
                ek6 ek6Var = (ek6) this.c;
                boolean z18 = this.b;
                if (!z18) {
                    ek6Var.L = Boolean.FALSE;
                }
                if (!ek6Var.b.isEmpty()) {
                    if (z18) {
                        try {
                            ((lp3) a.i()).getLastLocation(new xj6(ek6Var, (byte) 0));
                            ((lp3) a.i()).requestLocationUpdates(ek6Var.O, ek6Var.r);
                            return;
                        } catch (Throwable th) {
                            cg4.g(th, true);
                            return;
                        }
                    }
                    ek6Var.p();
                    return;
                }
                return;
            case 26:
                no6 no6Var = (no6) this.c;
                if (!this.b) {
                    no6Var.X.setVisibility(8);
                    return;
                }
                return;
            case 27:
                m77 m77Var = (m77) this.c;
                boolean z19 = this.b;
                ArrayList arrayList = m77Var.c;
                boolean isEmpty = TextUtils.isEmpty(m77Var.t);
                String str2 = m77Var.t;
                m77Var.w = true;
                m77Var.A = false;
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
                    d77Var = new d77(m77Var, (byte) 1);
                }
                d77 d77Var2 = d77Var;
                if (isEmpty) {
                    bm.g3(d77Var2, 300L);
                }
                c77 c77Var = m77Var.i;
                long j2 = m77Var.j;
                LongSparseArray longSparseArray = m77Var.d;
                e77 e77Var = new e77(m77Var, isEmpty, d77Var2, str2, z);
                c77Var.getClass();
                boolean isEmpty2 = TextUtils.isEmpty(str2);
                TLRPC.TL_messages_getChatInviteImporters tL_messages_getChatInviteImporters = new TLRPC.TL_messages_getChatInviteImporters();
                tL_messages_getChatInviteImporters.peer = oj7.s1(c77Var.currentAccount).j1(-j2);
                tL_messages_getChatInviteImporters.requested = true;
                tL_messages_getChatInviteImporters.limit = 30;
                if (!isEmpty2) {
                    tL_messages_getChatInviteImporters.q = str2;
                    tL_messages_getChatInviteImporters.flags |= 4;
                }
                if (tL_chatInviteImporter == null) {
                    tL_messages_getChatInviteImporters.offset_user = new TLRPC.TL_inputUserEmpty();
                } else {
                    tL_messages_getChatInviteImporters.offset_user = c77Var.getMessagesController().q1((TLRPC.User) longSparseArray.get(tL_chatInviteImporter.user_id));
                    tL_messages_getChatInviteImporters.offset_date = tL_chatInviteImporter.date;
                }
                m77Var.v = c77Var.getConnectionsManager().sendRequest(tL_messages_getChatInviteImporters, new au0(c77Var, tL_chatInviteImporter, isEmpty2, j2, e77Var, (byte) 2));
                return;
            case 28:
                oj7 oj7Var = (oj7) this.c;
                boolean z20 = this.b;
                oj7Var.J0 = null;
                oj7Var.K0.clear();
                oj7Var.getNotificationCenter().k(186, new Object[0]);
                if (z20) {
                    oj7Var.getNotificationCenter().k(3, new Object[0]);
                    return;
                }
                return;
            default:
                u58 u58Var = (u58) this.c;
                if (!this.b) {
                    u58Var.y0.setVisibility(8);
                    return;
                }
                return;
        }
    }
}
