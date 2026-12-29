package defpackage;

import android.content.SharedPreferences;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.LongSparseArray;
import java.util.ArrayList;
import java.util.Arrays;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public final class fa9 implements ax7 {
    public static final LongSparseArray[] M = new LongSparseArray[4];
    public boolean H;
    public boolean I;
    public hrc L;
    public final int a;
    public final pa9 b;
    public final da9 c;
    public boolean e;
    public u2c f;
    public long h;
    public int n;
    public s2c r;
    public long s;
    public hrc w;
    public int x;
    public boolean y;
    public byte d = 0;
    public final ca9 J = new Runnable(this) {
        public final fa9 b;

        {
            this.b = this;
        }

        @Override
        public final void run() {
            byte b = r2;
            fa9 fa9Var = this.b;
            switch (b) {
                case 0:
                    fa9Var.p();
                    return;
                default:
                    fa9Var.o();
                    return;
            }
        }
    };
    public final ca9 K = new Runnable(this) {
        public final fa9 b;

        {
            this.b = this;
        }

        @Override
        public final void run() {
            byte b = r2;
            fa9 fa9Var = this.b;
            switch (b) {
                case 0:
                    fa9Var.p();
                    return;
                default:
                    fa9Var.o();
                    return;
            }
        }
    };

    public fa9(int i, pa9 pa9Var, da9 da9Var) {
        this.a = i;
        this.b = pa9Var;
        this.c = da9Var;
    }

    public static LongSparseArray h(int i) {
        LongSparseArray[] longSparseArrayArr = M;
        if (longSparseArrayArr[i] == null) {
            longSparseArrayArr[i] = new LongSparseArray();
        }
        return longSparseArrayArr[i];
    }

    public static byte[] q(TLObject tLObject) {
        try {
            SerializedData serializedData = new SerializedData(tLObject.getObjectSize());
            tLObject.serializeToStream(serializedData);
            byte[] byteArray = serializedData.toByteArray();
            serializedData.cleanup();
            return byteArray;
        } catch (Exception e) {
            ug4.g(e, true);
            return null;
        }
    }

    public final void a(hrc hrcVar) {
        ArrayList<TLRPC.Reaction> arrayList;
        float f;
        this.L = hrcVar;
        boolean z = hrcVar instanceof prc;
        boolean z2 = false;
        pa9 pa9Var = this.b;
        if (z) {
            TL_stars.StarGift starGift = ((prc) hrcVar).stargift;
            if (starGift instanceof TL_stars.TL_starGiftUnique) {
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) starGift;
                ArrayList arrayList2 = pa9Var.z1;
                int i = 0;
                while (true) {
                    if (i < arrayList2.size()) {
                        if (((TL_stars.TL_starGiftUnique) arrayList2.get(i)).id == tL_starGiftUnique.id) {
                            break;
                        }
                        i++;
                    } else {
                        i = -1;
                        break;
                    }
                }
                if (i < 0) {
                    arrayList2.add(0, tL_starGiftUnique);
                    i = 0;
                }
                ma9 ma9Var = pa9Var.J;
                if (ma9Var.a == 2 && ma9Var.q == i) {
                    return;
                }
                pa9Var.j2 = true;
                pa9Var.M.clear();
                Runnable runnable = pa9Var.i2;
                if (runnable != null) {
                    runnable.run();
                }
                pa9Var.U7 = i;
                if (pa9Var.k2) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                pa9Var.W7 = f;
                pa9Var.X7 = 1.0f;
                pa9Var.I0(pa9Var.getWidth() / 2.0f, (pa9Var.l() / 2.0f) + pa9Var.m(), i);
                pa9Var.j2 = false;
                return;
            }
        }
        if (hrcVar instanceof orc) {
            orc orcVar = (orc) hrcVar;
            int i2 = orcVar.flags;
            if ((i2 & 1) != 0) {
                z2 = true;
            }
            int i3 = orcVar.backdrop_id;
            if ((i2 & 2) != 0) {
                arrayList = orcVar.emojis;
            } else {
                arrayList = null;
            }
            pa9Var.e(i3, arrayList, z2);
            return;
        }
        pa9Var.d(pa9.O9);
    }

    public final void b() {
        this.w = null;
        nm.r(this.K);
        int i = this.a;
        LongSparseArray h = h(i);
        long j = this.c.f;
        ea9 ea9Var = (ea9) h.get(j);
        if (ea9Var != null && ea9Var.b == 0) {
            h(i).remove(j);
        }
    }

    public final v2c c() {
        String string = f().getString("qrNoPaidToken", null);
        if (TextUtils.isEmpty(string)) {
            return null;
        }
        ?? tLObject = new TLObject();
        tLObject.token = string;
        tLObject.url = f().getString("qrNoPaidUrl", null);
        return tLObject;
    }

    public final String d(u2c u2cVar) {
        da9 da9Var = this.c;
        String str = da9Var.a;
        if (TextUtils.isEmpty(u2cVar.url) && str != null && !da9Var.d) {
            return str + "?free=" + u2cVar.token;
        } else if (TextUtils.isEmpty(u2cVar.url)) {
            return null;
        } else {
            return u2cVar.url;
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        dxb dxbVar;
        long j = this.c.f;
        if (i == ex7.m0) {
            r();
        } else if (i == ex7.G0) {
            if (((Long) objArr[0]).longValue() == j) {
                i(((l2d) objArr[1]).share_theme);
            }
        } else if (i == ex7.V && (dxbVar = (dxb) objArr[0]) != null && (-dxbVar.id) == j) {
            i(dxbVar.share_theme);
        }
    }

    public final g8c e() {
        da9 da9Var = this.c;
        if (da9Var.e) {
            return new TLObject();
        }
        g8c n1 = mk7.w1(this.a).n1(da9Var.f);
        if (n1 instanceof o8c) {
            return null;
        }
        return n1;
    }

    public final SharedPreferences f() {
        return mk7.w1(this.a).d4;
    }

    public final void g() {
        int i = this.a;
        mk7 w1 = mk7.w1(i);
        long j = this.c.f;
        if (j > 0) {
            k2d b2 = w1.b2(Long.valueOf(j));
            if (b2 != null) {
                ex7.f(i).b(this, ex7.G0);
                w1.r3(0, b2, true);
                return;
            }
            return;
        }
        bxb O0 = w1.O0(Long.valueOf(-j));
        if (O0 == null) {
            return;
        }
        ex7.f(i).b(this, ex7.V);
        cn7.c0(i).J0(O0.id, qe2.T(O0), null, true, false, 0);
    }

    public final void i(hrc hrcVar) {
        long j = this.c.f;
        hrc hrcVar2 = hrcVar;
        if (!this.I) {
            if (hrcVar == null) {
                hrcVar2 = new TLObject();
            }
            int i = this.a;
            ea9 ea9Var = (ea9) h(i).get(j);
            if (ea9Var != null) {
                hrc hrcVar3 = ea9Var.a;
                byte[] q = q(hrcVar2);
                byte[] q2 = q(hrcVar3);
                if (q != null && Arrays.equals(q, q2)) {
                    h(i).remove(j);
                } else if (ea9Var.b != 0 && SystemClock.elapsedRealtime() - ea9Var.b >= 10000) {
                    h(i).remove(j);
                } else {
                    k(ea9Var.a);
                    return;
                }
            }
            if (!this.y) {
                hrc hrcVar4 = this.L;
                if (hrcVar4 == null) {
                    pa9 pa9Var = this.b;
                    pa9Var.setInstantTheme(true);
                    a(hrcVar2);
                    pa9Var.setInstantTheme(false);
                    return;
                }
                byte[] q3 = q(hrcVar2);
                byte[] q4 = q(hrcVar4);
                if (q3 != null && Arrays.equals(q3, q4)) {
                    return;
                }
                a(hrcVar2);
            }
        }
    }

    public final void j() {
        orc orcVar;
        this.y = true;
        boolean z = false;
        this.H = false;
        da9 da9Var = this.c;
        if (!da9Var.g) {
            return;
        }
        pa9 pa9Var = this.b;
        TL_stars.TL_starGiftUnique themeGift = pa9Var.getThemeGift();
        ArrayList<TLRPC.Reaction> pickedEmoji = pa9Var.getPickedEmoji();
        hrc hrcVar = null;
        r6 = null;
        r6 = null;
        w9c w9cVar = null;
        hrcVar = null;
        if (themeGift != null) {
            if (da9Var.e) {
                if (!TextUtils.isEmpty(themeGift.slug)) {
                    ?? tLObject = new TLObject();
                    tLObject.slug = themeGift.slug;
                    w9cVar = tLObject;
                }
            } else {
                long themeGiftSavedId = pa9Var.getThemeGiftSavedId();
                g8c e = e();
                if (themeGiftSavedId != 0 && e != null) {
                    ?? tLObject2 = new TLObject();
                    tLObject2.peer = e;
                    tLObject2.saved_id = themeGiftSavedId;
                    w9cVar = tLObject2;
                }
            }
            if (w9cVar == null) {
                b();
                return;
            }
            ?? tLObject3 = new TLObject();
            tLObject3.stargift = w9cVar;
            ?? tLObject4 = new TLObject();
            tLObject4.stargift = themeGift;
            orcVar = tLObject3;
            hrcVar = tLObject4;
        } else {
            int themeBackdropIndex = pa9Var.getThemeBackdropIndex();
            if (themeBackdropIndex >= 0 && themeBackdropIndex != pa9.O9) {
                z = true;
            }
            if (z) {
                if (w41.h == null) {
                    b();
                    this.H = true;
                    return;
                }
            } else if (pickedEmoji.isEmpty()) {
                orcVar = new TLObject();
            }
            orc orcVar2 = new orc();
            if (z) {
                orcVar2.flags |= 1;
                orcVar2.backdrop_id = w41.h[themeBackdropIndex];
            }
            if (!pickedEmoji.isEmpty()) {
                orcVar2.flags |= 2;
                orcVar2.emojis = pickedEmoji;
            }
            orcVar = orcVar2;
        }
        if (hrcVar == null) {
            hrcVar = orcVar;
        }
        this.L = hrcVar;
        ?? obj = new Object();
        obj.a = hrcVar;
        h(this.a).put(da9Var.f, obj);
        k(this.L);
        this.w = orcVar;
        ca9 ca9Var = this.K;
        nm.r(ca9Var);
        nm.i3(ca9Var, 700L);
    }

    public final void k(hrc hrcVar) {
        int i = this.a;
        mk7 w1 = mk7.w1(i);
        long j = this.c.f;
        if (j > 0) {
            l2d c2 = w1.c2(j);
            if (c2 != null) {
                c2.share_theme = hrcVar;
                cn7.c0(i).r2(c2, false);
                return;
            }
            return;
        }
        dxb P0 = w1.P0(-j);
        if (P0 != null) {
            P0.share_theme = hrcVar;
            cn7.c0(i).U1(P0, false);
        }
    }

    public final void l() {
        this.I = true;
        int i = this.a;
        ex7.f(i).n(this, ex7.m0);
        ex7.f(i).n(this, ex7.G0);
        ex7.f(i).n(this, ex7.V);
        nm.r(this.J);
        nm.r(this.K);
        o();
        if (this.n != 0) {
            ConnectionsManager.getInstance(i).cancelRequest(this.n, true);
            this.n = 0;
        }
    }

    public final void m() {
        this.s = SystemClock.elapsedRealtime();
        mk7 w1 = mk7.w1(this.a);
        mc7 mc7Var = new mc7(this, (byte) 23);
        if (w1.U4) {
            return;
        }
        s2c s2cVar = w1.V4;
        if (s2cVar != null && s2cVar.expires > System.currentTimeMillis() / 1000) {
            mc7Var.a(w1.V4);
            return;
        }
        w1.U4 = true;
        w1.getConnectionsManager().sendRequest(new cnd((byte) 21), new eg7(w1, mc7Var, System.currentTimeMillis(), (byte) 9));
    }

    public final void n(boolean z, boolean z2) {
        int i = this.n;
        int i2 = this.a;
        if (i != 0) {
            ConnectionsManager.getInstance(i2).cancelRequest(this.n, true);
        }
        ?? tLMethod = new TLMethod();
        tLMethod.revoke = z;
        tLMethod.temporary = z2;
        int sendRequestTyped = ConnectionsManager.getInstance(i2).sendRequestTyped(tLMethod, new lc((byte) 0), new mg2(this, r6, z2, (byte) 2));
        this.n = sendRequestTyped;
        int[] iArr = {sendRequestTyped};
    }

    public final void o() {
        if (this.w != null) {
            ?? tLMethod = new TLMethod();
            g8c e = e();
            tLMethod.peer = e;
            tLMethod.theme = this.w;
            this.w = null;
            if (e == null) {
                return;
            }
            int i = this.x;
            int i2 = this.a;
            if (i != 0) {
                ConnectionsManager.getInstance(i2).cancelRequest(this.x, true);
            }
            LongSparseArray h = h(i2);
            da9 da9Var = this.c;
            ea9 ea9Var = (ea9) h.get(da9Var.f);
            long j = da9Var.f;
            int i3 = this.a;
            int sendRequestTyped = ConnectionsManager.getInstance(i3).sendRequestTyped(tLMethod, new lc((byte) 0), new fi(this, r7, ea9Var, i3, j));
            this.x = sendRequestTyped;
            int[] iArr = {sendRequestTyped};
        }
    }

    public final void p() {
        u2c u2cVar;
        ca9 ca9Var = this.J;
        nm.r(ca9Var);
        if (this.I) {
            return;
        }
        if (this.d == 1 && this.n == 0 && (this.f == null || SystemClock.elapsedRealtime() - this.h >= 30000 || ((u2cVar = this.f) != null && u2cVar.expires != 0 && ConnectionsManager.getInstance(this.a).getCurrentTime() >= this.f.expires - 5))) {
            n(false, true);
        }
        if (this.c.d && ((this.r == null || System.currentTimeMillis() / 1000 >= this.r.expires) && SystemClock.elapsedRealtime() - this.s >= 5000)) {
            m();
        }
        nm.i3(ca9Var, 1000L);
    }

    public final void r() {
        long j;
        int i = this.a;
        o3c o3cVar = jx2.r(i).b0;
        if (o3cVar == null) {
            jx2.r(i).B();
            j = 0;
        } else {
            j = o3cVar.noncontact_peers_paid_stars;
        }
        pa9 pa9Var = this.b;
        pa9Var.setFeeStars(j);
        if (j > 0 && !this.e) {
            this.e = true;
            if (!this.c.d && this.d == 0 && f().getBoolean("qrNoPaidPermanent", false)) {
                this.d = (byte) 2;
                pa9Var.z0 = true;
                pa9Var.A0 = false;
                pa9Var.F0 = 1.0f;
                pa9Var.H0 = 1.0f;
                pa9Var.G0 = 1.0f;
                pa9Var.J0 = true;
                pa9Var.K0 = 1.0f;
                pa9Var.J2 = null;
                pa9Var.K2 = -1;
                pa9Var.t1(false);
                pa9Var.invalidate();
                v2c c = c();
                this.f = c;
                if (c != null) {
                    pa9Var.setFreeLink(d(c));
                }
                n(false, false);
            }
        }
    }
}
