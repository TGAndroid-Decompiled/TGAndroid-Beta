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
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
public final class s9f implements Runnable {
    public final byte a;
    public final boolean b;
    public final Object c;

    public s9f(Object obj, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.b = z;
    }

    @Override
    public final void run() {
        int i;
        xle z0;
        long j;
        myb mybVar;
        boolean z;
        int i2 = 8;
        k2d k2dVar = null;
        r3 = null;
        r3 = null;
        i87 i87Var = null;
        m4d m4dVar = null;
        boolean z2 = true;
        int i3 = 0;
        switch (this.a) {
            case 0:
                t9f t9fVar = (t9f) this.c;
                boolean z3 = this.b;
                if (t9fVar.b) {
                    synchronized (t9fVar.a) {
                        try {
                            SharedPreferences.Editor edit = t9fVar.j().edit();
                            if (t9fVar.currentAccount == 0) {
                                edit.putInt("selectedAccount", t9f.w0);
                            }
                            edit.putBoolean("registeredForPush", t9fVar.d);
                            edit.putInt("lastSendMessageId", t9fVar.e);
                            edit.putInt("contactsSavedCount", t9fVar.h);
                            edit.putInt("lastBroadcastId", t9fVar.f);
                            edit.putInt("lastContactsSyncTime", t9fVar.r);
                            edit.putInt("lastHintsSyncTime", t9fVar.s);
                            edit.putBoolean("draftsLoaded", t9fVar.w);
                            edit.putBoolean("unreadDialogsLoaded", t9fVar.x);
                            edit.putInt("ratingLoadTime", t9fVar.H);
                            edit.putInt("botRatingLoadTime", t9fVar.I);
                            edit.putInt("botGuestRatingLoadTime", t9fVar.J);
                            edit.putInt("webappRatingLoadTime", t9fVar.K);
                            edit.putBoolean("contactsReimported", t9fVar.L);
                            edit.putInt("loginTime", t9fVar.c0);
                            edit.putBoolean("syncContacts", t9fVar.Y);
                            edit.putBoolean("showCallsTab", t9fVar.a0);
                            edit.putBoolean("suggestContacts", t9fVar.Z);
                            edit.putBoolean("hasSecureData", t9fVar.b0);
                            edit.putBoolean("notificationsSettingsLoaded4", t9fVar.W);
                            edit.putBoolean("notificationsSignUpSettingsLoaded", t9fVar.X);
                            edit.putLong("autoDownloadConfigLoadTime", t9fVar.e0);
                            edit.putBoolean("hasValidDialogLoadIds", t9fVar.M);
                            edit.putInt("sharingMyLocationUntil", t9fVar.U);
                            edit.putInt("lastMyLocationShareTime", t9fVar.V);
                            edit.putBoolean("filtersLoaded", t9fVar.T);
                            edit.putString("premiumGiftsStickerPack", t9fVar.f0);
                            edit.putLong("lastUpdatedPremiumGiftsStickerPack", t9fVar.j0);
                            edit.putString("genericAnimationsStickerPack", t9fVar.h0);
                            edit.putLong("lastUpdatedGenericAnimations", t9fVar.l0);
                            edit.putInt("6migrateOffsetId", t9fVar.N);
                            if (t9fVar.N != -1) {
                                edit.putInt("6migrateOffsetDate", t9fVar.O);
                                edit.putLong("6migrateOffsetUserId", t9fVar.P);
                                edit.putLong("6migrateOffsetChatId", t9fVar.Q);
                                edit.putLong("6migrateOffsetChannelId", t9fVar.R);
                                edit.putLong("6migrateOffsetAccess", t9fVar.S);
                            }
                            icd icdVar = t9fVar.d0;
                            if (icdVar != null) {
                                try {
                                    SerializedData serializedData = new SerializedData(icdVar.getObjectSize());
                                    t9fVar.d0.serializeToStream(serializedData);
                                    edit.putString("terms", Base64.encodeToString(serializedData.toByteArray(), 0));
                                    serializedData.cleanup();
                                } catch (Exception unused) {
                                }
                            } else {
                                edit.remove("terms");
                            }
                            apa.z();
                            if (t9fVar.y != null) {
                                SerializedData serializedData2 = new SerializedData();
                                t9fVar.y.serializeToStream(serializedData2);
                                edit.putString("tmpPassword", Base64.encodeToString(serializedData2.toByteArray(), 0));
                                serializedData2.cleanup();
                            } else {
                                edit.remove("tmpPassword");
                            }
                            if (t9fVar.c != null) {
                                if (z3) {
                                    SerializedData serializedData3 = new SerializedData();
                                    t9fVar.c.serializeToStream(serializedData3);
                                    edit.putString("user", Base64.encodeToString(serializedData3.toByteArray(), 0));
                                    serializedData3.cleanup();
                                }
                            } else {
                                edit.remove("user");
                            }
                            edit.apply();
                        } catch (Exception e) {
                            ug4.g(e, true);
                        }
                    }
                    return;
                }
                return;
            case 1:
                a1 a1Var = (a1) this.c;
                boolean z4 = this.b;
                a1Var.K2 = null;
                a1Var.I2 = z4;
                if (z4) {
                    a1Var.J2 = SystemClock.uptimeMillis();
                }
                a1Var.A2.setLoading(z4);
                return;
            case 2:
                r7 r7Var = (r7) this.c;
                boolean z5 = this.b;
                r7Var.P = null;
                if (r7Var.getParent() != null) {
                    r7Var.getParent().requestDisallowInterceptTouchEvent(true);
                }
                if (z5) {
                    r7Var.performHapticFeedback(0);
                }
                r7Var.V(null, null);
                r7Var.u0 = true;
                return;
            case 3:
                boolean z6 = this.b;
                String str = lbf.a;
                fa4 fa4Var = ((z94) ((q50) ((c57) this.c).c)).a;
                if (fa4Var.d0 != z6) {
                    fa4Var.d0 = z6;
                    fa4Var.m.e(23, new w94((byte) 1, z6));
                    return;
                }
                return;
            case 4:
                bt0 bt0Var = (bt0) this.c;
                boolean z7 = this.b;
                dqa dqaVar = bt0Var.J;
                if (z7) {
                    new et0(dqaVar.a, fj6.M0(2131746224, null), new ng2(dqaVar, (byte) 7)).show();
                    return;
                } else {
                    dqaVar.b(bt0Var.a.E);
                    return;
                }
            case 5:
                ny0 ny0Var = (ny0) this.c;
                boolean z8 = this.b;
                ly0 ly0Var = ny0Var.I;
                fy0 fy0Var = ny0Var.H;
                if (fy0Var.getWebView() != null) {
                    fy0Var.getWebView().animate().cancel();
                    fy0Var.getWebView().animate().alpha(0.0f).start();
                }
                ly0Var.setLoadProgress(0.0f);
                ly0Var.setAlpha(1.0f);
                ly0Var.setVisibility(0);
                if (!z8) {
                    k2dVar = mk7.w1(ny0Var.L).b2(Long.valueOf(ny0Var.M));
                }
                fy0Var.setBotUser(k2dVar);
                if (!z8) {
                    fy0Var.p(ny0Var.L, ny0Var.M);
                }
                ex7.f(fy0Var.Q).d(new sv0(fy0Var, (byte) 1));
                return;
            case 6:
                boolean z9 = this.b;
                p11 p11Var = ((y11) this.c).d;
                boolean z10 = !z9;
                p11Var.getClass();
                if (!z10) {
                    z2 = false;
                }
                p11Var.y = z2;
                return;
            case 7:
                ((CameraController) this.c).lambda$recordVideo$11(this.b);
                return;
            case 8:
                Context context = (Context) this.c;
                if (this.b) {
                    i = 2131752984;
                } else {
                    i = 2131747993;
                }
                f21.u(context, fj6.M0(i, null));
                return;
            case 9:
                boolean z11 = this.b;
                mpb mpbVar = ((nu1) this.c).b.w1;
                if (mpbVar != null && z11) {
                    mpbVar.setVisibility(8);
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
                bb2 bb2Var = (bb2) this.c;
                bb2Var.B0.autotranslation = this.b;
                bb2Var.getMessagesController().f4(bb2Var.B0, false);
                return;
            case 12:
                ig2 ig2Var = (ig2) this.c;
                boolean z12 = this.b;
                gg2 gg2Var = ig2Var.p1;
                if (gg2Var != null && gg2Var.d != null && !ig2Var.L) {
                    ig2Var.K0(z12, true);
                    if (ig2Var.E1 != null) {
                        ig2Var.H1 = true;
                        if (!ig2Var.F0()) {
                            m4dVar = ig2Var.q1.g;
                        }
                        m4d m4dVar2 = m4dVar;
                        y24 y24Var = ig2Var.E1.a;
                        boolean z13 = y24Var.a;
                        wv1 wv1Var = ig2Var.q1;
                        if (z13) {
                            wv1Var.s(null, m4dVar2, false, Boolean.valueOf(z12), false);
                        } else {
                            wv1Var.s(y24Var, m4dVar2, false, Boolean.valueOf(z12), false);
                        }
                    }
                    if (nm.S1() && (z0 = ig2.z0(z12)) != null && z0 != yle.I) {
                        if (z12 == ig2Var.s1) {
                            z2 = false;
                        }
                        ig2Var.b2 = z2;
                        ig2Var.O0(z0);
                    }
                    if (gg2Var.d != null) {
                        while (i3 < gg2Var.d.size()) {
                            ((hg2) gg2Var.d.get(i3)).c = z12 ? 1 : 0;
                            i3++;
                        }
                        gg2Var.f();
                        return;
                    }
                    return;
                }
                return;
            case 13:
                ((cr2) this.c).f(this.b, false);
                return;
            case 14:
                ((ConnectionsManager) this.c).lambda$setIsUpdating$19(this.b);
                return;
            case 15:
                an3 an3Var = (an3) this.c;
                boolean z14 = this.b;
                Activity parentActivity = an3Var.getParentActivity();
                if (z14) {
                    j = an3Var.getUserConfig().e();
                } else {
                    j = -1;
                }
                qk.I(parentActivity, j, new fm3(an3Var), an3Var.getResourceProvider());
                return;
            case 16:
                r24 r24Var = (r24) this.c;
                if (!this.b) {
                    r24Var.H.setVisibility(8);
                    return;
                }
                return;
            case 17:
                pg4 pg4Var = (pg4) this.c;
                boolean z15 = this.b;
                for (Map.Entry entry : pg4Var.h.entrySet()) {
                    ii4 ii4Var = (ii4) entry.getValue();
                    if (ii4Var.m == 1) {
                        Utilities.d.b(new s9f(ii4Var, z15, (byte) 18));
                        nm.h3(new ei4(ii4Var, (byte) 2));
                    }
                }
                for (Map.Entry entry2 : pg4Var.n.entrySet()) {
                    ii4 ii4Var2 = (ii4) entry2.getValue();
                    if (ii4Var2.m == 1) {
                        Utilities.d.b(new s9f(ii4Var2, z15, (byte) 18));
                        nm.h3(new ei4(ii4Var2, (byte) 2));
                    }
                }
                return;
            case 18:
                ii4 ii4Var3 = (ii4) this.c;
                boolean z16 = this.b;
                SparseIntArray sparseIntArray = ii4Var3.p;
                if (ii4Var3.i != z16) {
                    ii4Var3.i = z16;
                    if (z21.a) {
                        ug4.b("network changed to slow = " + ii4Var3.i);
                    }
                    for (int i4 = 0; i4 < sparseIntArray.size(); i4++) {
                        ConnectionsManager.getInstance(ii4Var3.a).cancelRequest(sparseIntArray.valueAt(i4), true);
                    }
                    sparseIntArray.clear();
                    ii4Var3.b();
                    ii4Var3.b = false;
                    ii4Var3.c = false;
                    ii4Var3.k = 0;
                    ii4Var3.r = 0;
                    ii4Var3.v = 0L;
                    ii4Var3.w = 0L;
                    ii4Var3.x = 0;
                    ii4Var3.y = null;
                    ii4Var3.z = null;
                    ii4Var3.A = null;
                    ii4Var3.K = 0;
                    Arrays.fill(ii4Var3.g, 0);
                    ii4Var3.N = 0;
                    ii4Var3.P = false;
                    ii4Var3.Q.clear();
                    ii4Var3.d++;
                    if (ii4Var3.i) {
                        i2 = 1;
                    }
                    while (i3 < i2) {
                        ii4Var3.d();
                        i3++;
                    }
                    return;
                }
                return;
            case 19:
                fj4 fj4Var = (fj4) this.c;
                fj4Var.k0(fj4Var.S, this.b);
                return;
            case 20:
                js4 js4Var = (js4) this.c;
                js4Var.V0(js4Var.s2, this.b);
                return;
            case 21:
                zy4 zy4Var = (zy4) this.c;
                if (!this.b) {
                    zy4Var.M.setVisibility(8);
                    return;
                }
                return;
            case 22:
                kl5 kl5Var = (kl5) this.c;
                if (!this.b) {
                    kl5Var.r.setVisibility(8);
                    return;
                }
                return;
            case 23:
                boolean z17 = this.b;
                mm3 mm3Var = ((xg6) this.c).b;
                if (z17) {
                    i2 = 0;
                }
                mm3Var.setVisibility(i2);
                return;
            case 24:
                String str2 = (String) this.c;
                boolean z18 = this.b;
                qi6.j.remove(str2);
                ArrayList arrayList = (ArrayList) qi6.k.remove(str2);
                if (arrayList != null) {
                    int size = arrayList.size();
                    while (i3 < size) {
                        Object obj = arrayList.get(i3);
                        i3++;
                        ((ubf) obj).a(Boolean.valueOf(z18));
                    }
                }
                qi6.n();
                return;
            case 25:
                lk6 lk6Var = (lk6) this.c;
                if (!this.b) {
                    lk6Var.b.setVisibility(8);
                    return;
                }
                return;
            case 26:
                zk6 zk6Var = (zk6) this.c;
                boolean z19 = this.b;
                if (!z19) {
                    zk6Var.O = Boolean.FALSE;
                }
                if (!zk6Var.b.isEmpty()) {
                    if (z19) {
                        try {
                            ((cl2) a.i()).getLastLocation(new sk6(zk6Var, (byte) 0));
                            ((cl2) a.i()).requestLocationUpdates(zk6Var.R, zk6Var.r);
                            return;
                        } catch (Throwable th) {
                            ug4.g(th, true);
                            return;
                        }
                    }
                    zk6Var.p();
                    return;
                }
                return;
            case 27:
                kp6 kp6Var = (kp6) this.c;
                if (!this.b) {
                    kp6Var.a0.setVisibility(8);
                    return;
                }
                return;
            case 28:
                q87 q87Var = (q87) this.c;
                boolean z20 = this.b;
                ArrayList arrayList2 = q87Var.c;
                boolean isEmpty = TextUtils.isEmpty(q87Var.t);
                String str3 = q87Var.t;
                q87Var.w = true;
                q87Var.A = false;
                if (isEmpty && !arrayList2.isEmpty()) {
                    mybVar = (myb) h50.g(1, arrayList2);
                } else {
                    mybVar = null;
                }
                if (mybVar == null) {
                    z = true;
                } else {
                    z = false;
                }
                if (isEmpty && z && z20) {
                    i87Var = new i87(q87Var, (byte) 1);
                }
                i87 i87Var2 = i87Var;
                if (isEmpty) {
                    nm.i3(i87Var2, 300L);
                }
                h87 h87Var = q87Var.i;
                long j2 = q87Var.j;
                LongSparseArray longSparseArray = q87Var.d;
                j87 j87Var = new j87(q87Var, isEmpty, i87Var2, str3, z);
                h87Var.getClass();
                boolean isEmpty2 = TextUtils.isEmpty(str3);
                ?? tLMethod = new TLMethod();
                tLMethod.peer = mk7.w1(h87Var.currentAccount).n1(-j2);
                tLMethod.requested = true;
                tLMethod.limit = 30;
                if (!isEmpty2) {
                    tLMethod.q = str3;
                }
                if (mybVar == null) {
                    tLMethod.offset_user = new TLObject();
                } else {
                    tLMethod.offset_user = h87Var.getMessagesController().u1((k2d) longSparseArray.get(mybVar.user_id));
                    tLMethod.offset_date = mybVar.date;
                }
                q87Var.v = h87Var.getConnectionsManager().sendRequest(tLMethod, new ju0(h87Var, mybVar, isEmpty2, j2, j87Var, (byte) 2));
                return;
            default:
                mk7 mk7Var = (mk7) this.c;
                boolean z21 = this.b;
                mk7Var.M0 = null;
                mk7Var.N0.clear();
                mk7Var.getNotificationCenter().k(186, new Object[0]);
                if (z21) {
                    mk7Var.getNotificationCenter().k(3, new Object[0]);
                    return;
                }
                return;
        }
    }
}
