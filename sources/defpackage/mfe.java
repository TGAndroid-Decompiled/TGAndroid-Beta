package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.util.Base64;
import android.util.LongSparseArray;
import java.util.Arrays;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class mfe extends ii0 {
    public static int w0;
    public static volatile mfe[] x0 = new mfe[4];
    public int H;
    public int I;
    public int J;
    public int K;
    public boolean L;
    public boolean M;
    public int N;
    public int O;
    public long P;
    public long Q;
    public long R;
    public long S;
    public boolean T;
    public int U;
    public int V;
    public boolean W;
    public boolean X;
    public boolean Y;
    public boolean Z;
    public final Object a;
    public boolean a0;
    public volatile boolean b;
    public boolean b0;
    public TLRPC.User c;
    public int c0;
    public boolean d;
    public TLRPC.TL_help_termsOfService d0;
    public int e;
    public long e0;
    public int f;
    public String f0;
    public String g0;
    public int h;
    public String h0;
    public String i0;
    public long j0;
    public long k0;
    public long l0;
    public long m0;
    public long n;
    public volatile byte[] n0;
    public volatile byte[] o0;
    public volatile long p0;
    public LongSparseArray q0;
    public int r;
    public LongSparseArray r0;
    public int s;
    public LongSparseArray s0;
    public int t0;
    public boolean u0;
    public long v0;
    public boolean w;
    public boolean x;
    public whc y;

    public mfe(int i) {
        super(i);
        this.a = new Object();
        this.e = -210000;
        this.f = -1;
        this.x = true;
        this.N = -1;
        this.O = -1;
        this.P = -1L;
        this.Q = -1L;
        this.R = -1L;
        this.S = -1L;
        this.Y = true;
        this.Z = true;
        this.t0 = 0;
        this.u0 = false;
    }

    public static int c() {
        int i = 0;
        for (int i2 = 0; i2 < 4; i2++) {
            if (h(k5.a(i2).a).o()) {
                i++;
            }
        }
        return i;
    }

    public static mfe h(int i) {
        mfe mfeVar;
        mfe mfeVar2 = x0[i];
        if (mfeVar2 == null) {
            synchronized (mfe.class) {
                mfeVar = x0[i];
                if (mfeVar == null) {
                    mfe[] mfeVarArr = x0;
                    mfe mfeVar3 = new mfe(i);
                    mfeVarArr[i] = mfeVar3;
                    mfeVar = mfeVar3;
                }
            }
            return mfeVar;
        }
        return mfeVar2;
    }

    public static int k() {
        int i;
        for (int i2 = -1; i2 < 4; i2++) {
            if (i2 < 0) {
                i = w0;
            } else {
                i = i2;
            }
            if (h(i).o() && !ConnectionsManager.getInstance(i).isTestBackend()) {
                return i;
            }
        }
        return w0;
    }

    public static boolean n() {
        for (int i = 0; i < 4; i++) {
            if (h(k5.a(i).a).o() && h(k5.a(i).a).getUserConfig().p()) {
                return true;
            }
        }
        return false;
    }

    public static boolean q(int i) {
        if (i >= 0 && i < 4 && h(i).o()) {
            return true;
        }
        return false;
    }

    public final void a(TLRPC.User user, final TLRPC.User user2) {
        if (user != null && user2 != null && user.premium != user2.premium) {
            an.h3(new Runnable(this) {
                public final mfe b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    byte b = r3;
                    TLRPC.User user3 = user2;
                    mfe mfeVar = this.b;
                    switch (b) {
                        case 0:
                            mfeVar.getMessagesController().H5(user3.premium);
                            e38.f(mfeVar.currentAccount).k(318, new Object[0]);
                            e38.e().k(320, new Object[0]);
                            mfeVar.getMediaDataController().V0(false);
                            mfeVar.getMediaDataController().W0(false, null);
                            npb S1 = mfeVar.getMessagesController().S1();
                            S1.R = false;
                            S1.S = null;
                            return;
                        default:
                            mfeVar.getMessagesController().H5(user3.premium);
                            e38.f(mfeVar.currentAccount).k(318, new Object[0]);
                            mfeVar.getMediaDataController().V0(true);
                            return;
                    }
                }
            });
        } else if (user == null) {
            an.h3(new Runnable(this) {
                public final mfe b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    byte b = r3;
                    TLRPC.User user3 = user2;
                    mfe mfeVar = this.b;
                    switch (b) {
                        case 0:
                            mfeVar.getMessagesController().H5(user3.premium);
                            e38.f(mfeVar.currentAccount).k(318, new Object[0]);
                            e38.e().k(320, new Object[0]);
                            mfeVar.getMediaDataController().V0(false);
                            mfeVar.getMediaDataController().W0(false, null);
                            npb S1 = mfeVar.getMessagesController().S1();
                            S1.R = false;
                            S1.S = null;
                            return;
                        default:
                            mfeVar.getMessagesController().H5(user3.premium);
                            e38.f(mfeVar.currentAccount).k(318, new Object[0]);
                            mfeVar.getMediaDataController().V0(true);
                            return;
                    }
                }
            });
        }
    }

    public final void b() {
        j().edit().clear().apply();
        this.U = 0;
        this.V = 0;
        this.c = null;
        this.n = 0L;
        this.d = false;
        this.h = 0;
        this.e = -210000;
        this.f = -1;
        this.W = false;
        this.X = false;
        this.N = -1;
        this.O = -1;
        this.P = -1L;
        this.Q = -1L;
        this.R = -1L;
        this.S = -1L;
        this.H = 0;
        this.I = 0;
        this.J = 0;
        this.K = 0;
        this.w = false;
        this.L = true;
        this.Y = true;
        this.a0 = false;
        this.Z = true;
        this.x = true;
        this.M = true;
        this.d0 = null;
        this.T = false;
        this.b0 = false;
        this.c0 = (int) (System.currentTimeMillis() / 1000);
        this.r = ((int) (System.currentTimeMillis() / 1000)) - 82800;
        this.s = ((int) (System.currentTimeMillis() / 1000)) - 90000;
        t();
        int i = 0;
        while (true) {
            if (i < 4) {
                if (h(k5.a(i).a).o()) {
                    break;
                }
                i++;
            } else {
                pxa.x = false;
                pxa.v = false;
                pxa.p = 0;
                pxa.r = 0L;
                pxa.s = 0L;
                pxa.t = 0;
                pxa.q = "";
                pxa.u = new byte[0];
                pxa.w = 3600;
                pxa.z = 0;
                pxa.B = true;
                pxa.b0 = true;
                pxa.A = false;
                pxa.y = false;
                pxa.H = 0;
                pxa.I = 0;
                pxa.J = 0L;
                pxa.K = 0;
                pxa.L = 0L;
                pxa.M = 0;
                pxa.N = false;
                pxa.O = false;
                pxa.Y0 = 3;
                pxa.Z0 = 3;
                pxa.a1 = 3;
                pxa.Z = 2;
                pxa.Q = 0;
                pxa.z();
                break;
            }
        }
        u(true);
    }

    public final String d() {
        String str;
        synchronized (this.a) {
            TLRPC.User user = this.c;
            str = (user == null || (str = user.phone) == null) ? "" : "";
        }
        return str;
    }

    public final long e() {
        long j;
        synchronized (this.a) {
            TLRPC.User user = this.c;
            if (user != null) {
                j = user.id;
            } else {
                j = 0;
            }
        }
        return j;
    }

    public final TLRPC.User f() {
        TLRPC.User user;
        synchronized (this.a) {
            user = this.c;
        }
        return user;
    }

    public final long[] g(int i) {
        Integer valueOf;
        int i2;
        Integer valueOf2;
        Integer valueOf3;
        long j;
        Integer valueOf4;
        long j2;
        Integer valueOf5;
        long j3;
        long j4;
        SharedPreferences j5 = j();
        StringBuilder sb = new StringBuilder("2dialogsLoadOffsetId");
        Object obj = "";
        if (i == 0) {
            valueOf = "";
        } else {
            valueOf = Integer.valueOf(i);
        }
        sb.append(valueOf);
        String sb2 = sb.toString();
        int i3 = -1;
        if (this.M) {
            i2 = 0;
        } else {
            i2 = -1;
        }
        int i4 = j5.getInt(sb2, i2);
        StringBuilder sb3 = new StringBuilder("2dialogsLoadOffsetDate");
        if (i == 0) {
            valueOf2 = "";
        } else {
            valueOf2 = Integer.valueOf(i);
        }
        sb3.append(valueOf2);
        String sb4 = sb3.toString();
        if (this.M) {
            i3 = 0;
        }
        int i5 = j5.getInt(sb4, i3);
        StringBuilder sb5 = new StringBuilder("2dialogsLoadOffsetUserId");
        if (i == 0) {
            valueOf3 = "";
        } else {
            valueOf3 = Integer.valueOf(i);
        }
        sb5.append(valueOf3);
        String sb6 = sb5.toString();
        if (this.M) {
            j = 0;
        } else {
            j = -1;
        }
        long e1 = an.e1(j5, sb6, j);
        StringBuilder sb7 = new StringBuilder("2dialogsLoadOffsetChatId");
        if (i == 0) {
            valueOf4 = "";
        } else {
            valueOf4 = Integer.valueOf(i);
        }
        sb7.append(valueOf4);
        String sb8 = sb7.toString();
        if (this.M) {
            j2 = 0;
        } else {
            j2 = -1;
        }
        long e12 = an.e1(j5, sb8, j2);
        StringBuilder sb9 = new StringBuilder("2dialogsLoadOffsetChannelId");
        if (i == 0) {
            valueOf5 = "";
        } else {
            valueOf5 = Integer.valueOf(i);
        }
        sb9.append(valueOf5);
        String sb10 = sb9.toString();
        if (this.M) {
            j3 = 0;
        } else {
            j3 = -1;
        }
        long e13 = an.e1(j5, sb10, j3);
        StringBuilder sb11 = new StringBuilder("2dialogsLoadOffsetAccess");
        if (i != 0) {
            obj = Integer.valueOf(i);
        }
        sb11.append(obj);
        String sb12 = sb11.toString();
        if (this.M) {
            j4 = 0;
        } else {
            j4 = -1;
        }
        return new long[]{i4, i5, e1, e12, e13, j5.getLong(sb12, j4)};
    }

    public final int i() {
        int i;
        synchronized (this.a) {
            i = this.e;
            this.e = i - 1;
        }
        return i;
    }

    public final SharedPreferences j() {
        if (this.currentAccount == 0) {
            return a.b.getSharedPreferences("userconfing", 0);
        }
        return xr1.l(new StringBuilder("userconfig"), this.currentAccount, a.b, 0);
    }

    public final LongSparseArray l(int i) {
        if (i == 1) {
            LongSparseArray longSparseArray = this.q0;
            if (longSparseArray == null) {
                Context context = a.b;
                LongSparseArray c = i6h.c(context.getSharedPreferences("users_save_gallery_exceptions_" + this.currentAccount, 0));
                this.q0 = c;
                return c;
            }
            return longSparseArray;
        } else if (i == 2) {
            LongSparseArray longSparseArray2 = this.s0;
            if (longSparseArray2 == null) {
                Context context2 = a.b;
                LongSparseArray c2 = i6h.c(context2.getSharedPreferences("groups_save_gallery_exceptions_" + this.currentAccount, 0));
                this.s0 = c2;
                return c2;
            }
            return longSparseArray2;
        } else if (i == 4) {
            LongSparseArray longSparseArray3 = this.r0;
            if (longSparseArray3 == null) {
                Context context3 = a.b;
                LongSparseArray c3 = i6h.c(context3.getSharedPreferences("channels_save_gallery_exceptions_" + this.currentAccount, 0));
                this.r0 = c3;
                return c3;
            }
            return longSparseArray3;
        } else {
            return null;
        }
    }

    public final int m(int i) {
        Object valueOf;
        SharedPreferences j = j();
        StringBuilder sb = new StringBuilder("2totalDialogsLoadCount");
        if (i == 0) {
            valueOf = "";
        } else {
            valueOf = Integer.valueOf(i);
        }
        sb.append(valueOf);
        return j.getInt(sb.toString(), 0);
    }

    public final boolean o() {
        boolean z;
        synchronized (this.a) {
            if (this.c != null) {
                z = true;
            } else {
                z = false;
            }
        }
        return z;
    }

    public final boolean p() {
        TLRPC.User user = this.c;
        if (user == null) {
            return false;
        }
        return user.premium;
    }

    public final void r() {
        boolean z;
        boolean z2;
        byte[] decode;
        byte[] decode2;
        TLObject tLObject;
        byte[] decode3;
        synchronized (this.a) {
            if (this.b) {
                return;
            }
            SharedPreferences j = j();
            if (this.currentAccount == 0) {
                w0 = j.getInt("selectedAccount", 0);
            }
            this.d = j.getBoolean("registeredForPush", false);
            this.e = j.getInt("lastSendMessageId", -210000);
            this.h = j.getInt("contactsSavedCount", 0);
            this.f = j.getInt("lastBroadcastId", -1);
            this.r = j.getInt("lastContactsSyncTime", ((int) (System.currentTimeMillis() / 1000)) - 82800);
            this.s = j.getInt("lastHintsSyncTime", ((int) (System.currentTimeMillis() / 1000)) - 90000);
            this.w = j.getBoolean("draftsLoaded", false);
            this.x = j.getBoolean("unreadDialogsLoaded", false);
            this.L = j.getBoolean("contactsReimported", false);
            this.H = j.getInt("ratingLoadTime", 0);
            this.I = j.getInt("botRatingLoadTime", 0);
            this.J = j.getInt("botGuestRatingLoadTime", 0);
            this.K = j.getInt("webappRatingLoadTime", 0);
            this.c0 = j.getInt("loginTime", this.currentAccount);
            this.Y = j.getBoolean("syncContacts", true);
            this.a0 = j.getBoolean("showCallsTab", false);
            this.Z = j.getBoolean("suggestContacts", true);
            this.b0 = j.getBoolean("hasSecureData", false);
            this.W = j.getBoolean("notificationsSettingsLoaded4", false);
            this.X = j.getBoolean("notificationsSignUpSettingsLoaded", false);
            this.e0 = j.getLong("autoDownloadConfigLoadTime", 0L);
            if (!j.contains("2dialogsLoadOffsetId") && !j.getBoolean("hasValidDialogLoadIds", false)) {
                z = false;
            } else {
                z = true;
            }
            this.M = z;
            if (!j.getBoolean("dialogsLoadOffsetFixed", false)) {
                if (this.M) {
                    int i = 0;
                    for (int i2 = 1; i <= i2; i2 = 1) {
                        w(i, 0, 0, 0L, 0L, 0L, 0L);
                        y(i, 0);
                        i++;
                    }
                }
                z2 = true;
                j.edit().putBoolean("dialogsLoadOffsetFixed", true).commit();
            } else {
                z2 = true;
            }
            this.U = j.getInt("sharingMyLocationUntil", 0);
            this.V = j.getInt("lastMyLocationShareTime", 0);
            this.T = j.getBoolean("filtersLoaded", false);
            this.f0 = j.getString("premiumGiftsStickerPack", null);
            this.j0 = j.getLong("lastUpdatedPremiumGiftsStickerPack", 0L);
            this.h0 = j.getString("genericAnimationsStickerPack", null);
            this.l0 = j.getLong("lastUpdatedGenericAnimations", 0L);
            try {
                String string = j.getString("terms", null);
                if (string != null && (decode3 = Base64.decode(string, 0)) != null) {
                    SerializedData serializedData = new SerializedData(decode3);
                    this.d0 = TLRPC.TL_help_termsOfService.TLdeserialize(serializedData, serializedData.readInt32(false), false);
                    serializedData.cleanup();
                }
            } catch (Exception e) {
                mk4.g(e, z2);
            }
            int i3 = j.getInt("6migrateOffsetId", 0);
            this.N = i3;
            if (i3 != -1) {
                this.O = j.getInt("6migrateOffsetDate", 0);
                this.P = an.e1(j, "6migrateOffsetUserId", 0L);
                this.Q = an.e1(j, "6migrateOffsetChatId", 0L);
                this.R = an.e1(j, "6migrateOffsetChannelId", 0L);
                this.S = j.getLong("6migrateOffsetAccess", 0L);
            }
            String string2 = j.getString("tmpPassword", null);
            if (string2 != null && (decode2 = Base64.decode(string2, 0)) != null) {
                SerializedData serializedData2 = new SerializedData(decode2);
                int readInt32 = serializedData2.readInt32(false);
                if (-614138572 != readInt32) {
                    int i4 = whc.a;
                    tLObject = null;
                } else {
                    tLObject = new TLObject();
                }
                this.y = (whc) TLObject.TLdeserialize("account.tmpPassword", tLObject, (InputSerializedData) serializedData2, readInt32, false);
                serializedData2.cleanup();
            }
            String string3 = j.getString("user", null);
            if (string3 != null && (decode = Base64.decode(string3, 0)) != null) {
                SerializedData serializedData3 = new SerializedData(decode);
                this.c = TLRPC.User.TLdeserialize(serializedData3, serializedData3.readInt32(false), false);
                serializedData3.cleanup();
            }
            TLRPC.User user = this.c;
            if (user != null) {
                a(null, user);
                this.n = this.c.id;
            }
            this.b = z2;
        }
    }

    public final void s() {
        if (!this.u0 && System.currentTimeMillis() - this.v0 >= 60000) {
            this.u0 = true;
            getConnectionsManager().sendRequest(new asc((byte) 21), new sja(this, (byte) 20));
        }
    }

    public final void t() {
        this.p0 = 0L;
        if (this.n0 != null) {
            Arrays.fill(this.n0, (byte) 0);
            this.n0 = null;
        }
        if (this.o0 != null) {
            Arrays.fill(this.o0, (byte) 0);
            this.o0 = null;
        }
    }

    public final void u(boolean z) {
        e38.f(this.currentAccount).d(new lfe((byte) 0, this, z));
    }

    public final void v(TLRPC.User user) {
        synchronized (this.a) {
            TLRPC.User user2 = this.c;
            this.c = user;
            this.n = user.id;
            a(user2, user);
        }
    }

    public final void w(int i, int i2, int i3, long j, long j2, long j3, long j4) {
        Integer valueOf;
        Integer valueOf2;
        Integer valueOf3;
        Integer valueOf4;
        Integer valueOf5;
        SharedPreferences.Editor edit = j().edit();
        StringBuilder sb = new StringBuilder("2dialogsLoadOffsetId");
        Object obj = "";
        if (i == 0) {
            valueOf = "";
        } else {
            valueOf = Integer.valueOf(i);
        }
        sb.append(valueOf);
        edit.putInt(sb.toString(), i2);
        StringBuilder sb2 = new StringBuilder("2dialogsLoadOffsetDate");
        if (i == 0) {
            valueOf2 = "";
        } else {
            valueOf2 = Integer.valueOf(i);
        }
        sb2.append(valueOf2);
        edit.putInt(sb2.toString(), i3);
        StringBuilder sb3 = new StringBuilder("2dialogsLoadOffsetUserId");
        if (i == 0) {
            valueOf3 = "";
        } else {
            valueOf3 = Integer.valueOf(i);
        }
        sb3.append(valueOf3);
        edit.putLong(sb3.toString(), j);
        StringBuilder sb4 = new StringBuilder("2dialogsLoadOffsetChatId");
        if (i == 0) {
            valueOf4 = "";
        } else {
            valueOf4 = Integer.valueOf(i);
        }
        sb4.append(valueOf4);
        edit.putLong(sb4.toString(), j2);
        StringBuilder sb5 = new StringBuilder("2dialogsLoadOffsetChannelId");
        if (i == 0) {
            valueOf5 = "";
        } else {
            valueOf5 = Integer.valueOf(i);
        }
        sb5.append(valueOf5);
        edit.putLong(sb5.toString(), j3);
        StringBuilder sb6 = new StringBuilder("2dialogsLoadOffsetAccess");
        if (i != 0) {
            obj = Integer.valueOf(i);
        }
        sb6.append(obj);
        edit.putLong(sb6.toString(), j4);
        edit.putBoolean("hasValidDialogLoadIds", true);
        edit.commit();
    }

    public final void x(int i, boolean z) {
        SharedPreferences.Editor edit = j().edit();
        edit.putBoolean("2pinnedDialogsLoaded" + i, z).commit();
    }

    public final void y(int i, int i2) {
        Object valueOf;
        SharedPreferences.Editor edit = j().edit();
        StringBuilder sb = new StringBuilder("2totalDialogsLoadCount");
        if (i == 0) {
            valueOf = "";
        } else {
            valueOf = Integer.valueOf(i);
        }
        sb.append(valueOf);
        edit.putInt(sb.toString(), i2).commit();
    }

    public final void z(int i, LongSparseArray longSparseArray) {
        if (i == 1) {
            this.q0 = longSparseArray;
            i6h.e(xr1.l(new StringBuilder("users_save_gallery_exceptions_"), this.currentAccount, a.b, 0), this.q0);
        } else if (i == 2) {
            this.s0 = longSparseArray;
            i6h.e(xr1.l(new StringBuilder("groups_save_gallery_exceptions_"), this.currentAccount, a.b, 0), this.s0);
        } else if (i == 4) {
            this.r0 = longSparseArray;
            i6h.e(xr1.l(new StringBuilder("channels_save_gallery_exceptions_"), this.currentAccount, a.b, 0), this.r0);
        }
    }
}
