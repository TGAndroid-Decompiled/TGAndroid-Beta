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
public final class m89 implements uv7 {
    public static final LongSparseArray[] M = new LongSparseArray[4];
    public boolean H;
    public boolean I;
    public poc L;
    public final int a;
    public final w89 b;
    public final k89 c;
    public boolean e;
    public d0c f;
    public long h;
    public int n;
    public b0c r;
    public long s;
    public poc w;
    public int x;
    public boolean y;
    public byte d = 0;
    public final j89 J = new Runnable(this) {
        public final m89 b;

        {
            this.b = this;
        }

        @Override
        public final void run() {
            byte b = r2;
            m89 m89Var = this.b;
            switch (b) {
                case 0:
                    m89Var.p();
                    return;
                default:
                    m89Var.o();
                    return;
            }
        }
    };
    public final j89 K = new Runnable(this) {
        public final m89 b;

        {
            this.b = this;
        }

        @Override
        public final void run() {
            byte b = r2;
            m89 m89Var = this.b;
            switch (b) {
                case 0:
                    m89Var.p();
                    return;
                default:
                    m89Var.o();
                    return;
            }
        }
    };

    public m89(int i, w89 w89Var, k89 k89Var) {
        this.a = i;
        this.b = w89Var;
        this.c = k89Var;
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
            tg4.g(e, true);
            return null;
        }
    }

    public final void a(poc pocVar) {
        ArrayList<TLRPC.Reaction> arrayList;
        float f;
        this.L = pocVar;
        boolean z = pocVar instanceof xoc;
        boolean z2 = false;
        w89 w89Var = this.b;
        if (z) {
            TL_stars.StarGift starGift = ((xoc) pocVar).stargift;
            if (starGift instanceof TL_stars.TL_starGiftUnique) {
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) starGift;
                ArrayList arrayList2 = w89Var.z1;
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
                t89 t89Var = w89Var.J;
                if (t89Var.a == 2 && t89Var.q == i) {
                    return;
                }
                w89Var.j2 = true;
                w89Var.M.clear();
                Runnable runnable = w89Var.i2;
                if (runnable != null) {
                    runnable.run();
                }
                w89Var.P7 = i;
                if (w89Var.k2) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                w89Var.R7 = f;
                w89Var.S7 = 1.0f;
                w89Var.I0(w89Var.getWidth() / 2.0f, (w89Var.l() / 2.0f) + w89Var.m(), i);
                w89Var.j2 = false;
                return;
            }
        }
        if (pocVar instanceof woc) {
            woc wocVar = (woc) pocVar;
            int i2 = wocVar.flags;
            if ((i2 & 1) != 0) {
                z2 = true;
            }
            int i3 = wocVar.backdrop_id;
            if ((i2 & 2) != 0) {
                arrayList = wocVar.emojis;
            } else {
                arrayList = null;
            }
            w89Var.e(i3, arrayList, z2);
            return;
        }
        w89Var.d(w89.J9);
    }

    public final void b() {
        this.w = null;
        nm.r(this.K);
        int i = this.a;
        LongSparseArray h = h(i);
        long j = this.c.f;
        l89 l89Var = (l89) h.get(j);
        if (l89Var != null && l89Var.b == 0) {
            h(i).remove(j);
        }
    }

    public final e0c c() {
        String string = f().getString("qrNoPaidToken", null);
        if (TextUtils.isEmpty(string)) {
            return null;
        }
        ?? tLObject = new TLObject();
        tLObject.token = string;
        tLObject.url = f().getString("qrNoPaidUrl", null);
        return tLObject;
    }

    public final String d(d0c d0cVar) {
        k89 k89Var = this.c;
        String str = k89Var.a;
        if (TextUtils.isEmpty(d0cVar.url) && str != null && !k89Var.d) {
            return str + "?free=" + d0cVar.token;
        } else if (TextUtils.isEmpty(d0cVar.url)) {
            return null;
        } else {
            return d0cVar.url;
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        vub vubVar;
        long j = this.c.f;
        if (i == yv7.m0) {
            r();
        } else if (i == yv7.G0) {
            if (((Long) objArr[0]).longValue() == j) {
                i(((rzc) objArr[1]).share_theme);
            }
        } else if (i == yv7.V && (vubVar = (vub) objArr[0]) != null && (-vubVar.id) == j) {
            i(vubVar.share_theme);
        }
    }

    public final p5c e() {
        k89 k89Var = this.c;
        if (k89Var.e) {
            return new TLObject();
        }
        p5c n1 = gj7.w1(this.a).n1(k89Var.f);
        if (n1 instanceof x5c) {
            return null;
        }
        return n1;
    }

    public final SharedPreferences f() {
        return gj7.w1(this.a).d4;
    }

    public final void g() {
        int i = this.a;
        gj7 w1 = gj7.w1(i);
        long j = this.c.f;
        if (j > 0) {
            qzc b2 = w1.b2(Long.valueOf(j));
            if (b2 != null) {
                yv7.f(i).b(this, yv7.G0);
                w1.t3(0, b2, true);
                return;
            }
            return;
        }
        tub O0 = w1.O0(Long.valueOf(-j));
        if (O0 == null) {
            return;
        }
        yv7.f(i).b(this, yv7.V);
        xl7.b0(i).I0(O0.id, pe2.T(O0), null, true, false, 0);
    }

    public final void i(poc pocVar) {
        long j = this.c.f;
        poc pocVar2 = pocVar;
        if (!this.I) {
            if (pocVar == null) {
                pocVar2 = new TLObject();
            }
            int i = this.a;
            l89 l89Var = (l89) h(i).get(j);
            if (l89Var != null) {
                poc pocVar3 = l89Var.a;
                byte[] q = q(pocVar2);
                byte[] q2 = q(pocVar3);
                if (q != null && Arrays.equals(q, q2)) {
                    h(i).remove(j);
                } else if (l89Var.b != 0 && SystemClock.elapsedRealtime() - l89Var.b >= 10000) {
                    h(i).remove(j);
                } else {
                    k(l89Var.a);
                    return;
                }
            }
            if (!this.y) {
                poc pocVar4 = this.L;
                if (pocVar4 == null) {
                    w89 w89Var = this.b;
                    w89Var.setInstantTheme(true);
                    a(pocVar2);
                    w89Var.setInstantTheme(false);
                    return;
                }
                byte[] q3 = q(pocVar2);
                byte[] q4 = q(pocVar4);
                if (q3 != null && Arrays.equals(q3, q4)) {
                    return;
                }
                a(pocVar2);
            }
        }
    }

    public final void j() {
        woc wocVar;
        this.y = true;
        boolean z = false;
        this.H = false;
        k89 k89Var = this.c;
        if (!k89Var.g) {
            return;
        }
        w89 w89Var = this.b;
        TL_stars.TL_starGiftUnique themeGift = w89Var.getThemeGift();
        ArrayList<TLRPC.Reaction> pickedEmoji = w89Var.getPickedEmoji();
        poc pocVar = null;
        r6 = null;
        r6 = null;
        f7c f7cVar = null;
        pocVar = null;
        if (themeGift != null) {
            if (k89Var.e) {
                if (!TextUtils.isEmpty(themeGift.slug)) {
                    ?? tLObject = new TLObject();
                    tLObject.slug = themeGift.slug;
                    f7cVar = tLObject;
                }
            } else {
                long themeGiftSavedId = w89Var.getThemeGiftSavedId();
                p5c e = e();
                if (themeGiftSavedId != 0 && e != null) {
                    ?? tLObject2 = new TLObject();
                    tLObject2.peer = e;
                    tLObject2.saved_id = themeGiftSavedId;
                    f7cVar = tLObject2;
                }
            }
            if (f7cVar == null) {
                b();
                return;
            }
            ?? tLObject3 = new TLObject();
            tLObject3.stargift = f7cVar;
            ?? tLObject4 = new TLObject();
            tLObject4.stargift = themeGift;
            wocVar = tLObject3;
            pocVar = tLObject4;
        } else {
            int themeBackdropIndex = w89Var.getThemeBackdropIndex();
            if (themeBackdropIndex >= 0 && themeBackdropIndex != w89.J9) {
                z = true;
            }
            if (z) {
                if (v41.h == null) {
                    b();
                    this.H = true;
                    return;
                }
            } else if (pickedEmoji.isEmpty()) {
                wocVar = new TLObject();
            }
            woc wocVar2 = new woc();
            if (z) {
                wocVar2.flags |= 1;
                wocVar2.backdrop_id = v41.h[themeBackdropIndex];
            }
            if (!pickedEmoji.isEmpty()) {
                wocVar2.flags |= 2;
                wocVar2.emojis = pickedEmoji;
            }
            wocVar = wocVar2;
        }
        if (pocVar == null) {
            pocVar = wocVar;
        }
        this.L = pocVar;
        ?? obj = new Object();
        obj.a = pocVar;
        h(this.a).put(k89Var.f, obj);
        k(this.L);
        this.w = wocVar;
        j89 j89Var = this.K;
        nm.r(j89Var);
        nm.i3(j89Var, 700L);
    }

    public final void k(poc pocVar) {
        int i = this.a;
        gj7 w1 = gj7.w1(i);
        long j = this.c.f;
        if (j > 0) {
            rzc c2 = w1.c2(j);
            if (c2 != null) {
                c2.share_theme = pocVar;
                xl7.b0(i).q2(c2, false);
                return;
            }
            return;
        }
        vub P0 = w1.P0(-j);
        if (P0 != null) {
            P0.share_theme = pocVar;
            xl7.b0(i).T1(P0, false);
        }
    }

    public final void l() {
        this.I = true;
        int i = this.a;
        yv7.f(i).n(this, yv7.m0);
        yv7.f(i).n(this, yv7.G0);
        yv7.f(i).n(this, yv7.V);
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
        gj7 w1 = gj7.w1(this.a);
        gb7 gb7Var = new gb7(this, (byte) 23);
        if (w1.U4) {
            return;
        }
        b0c b0cVar = w1.V4;
        if (b0cVar != null && b0cVar.expires > System.currentTimeMillis() / 1000) {
            gb7Var.a(w1.V4);
            return;
        }
        w1.U4 = true;
        w1.getConnectionsManager().sendRequest(new hkd((byte) 21), new xe7(w1, gb7Var, System.currentTimeMillis(), (byte) 9));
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
        int sendRequestTyped = ConnectionsManager.getInstance(i2).sendRequestTyped(tLMethod, new lc((byte) 0), new lg2(this, r6, z2, (byte) 2));
        this.n = sendRequestTyped;
        int[] iArr = {sendRequestTyped};
    }

    public final void o() {
        if (this.w != null) {
            ?? tLMethod = new TLMethod();
            p5c e = e();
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
            k89 k89Var = this.c;
            l89 l89Var = (l89) h.get(k89Var.f);
            long j = k89Var.f;
            int i3 = this.a;
            int sendRequestTyped = ConnectionsManager.getInstance(i3).sendRequestTyped(tLMethod, new lc((byte) 0), new fi(this, r7, l89Var, i3, j));
            this.x = sendRequestTyped;
            int[] iArr = {sendRequestTyped};
        }
    }

    public final void p() {
        d0c d0cVar;
        j89 j89Var = this.J;
        nm.r(j89Var);
        if (this.I) {
            return;
        }
        if (this.d == 1 && this.n == 0 && (this.f == null || SystemClock.elapsedRealtime() - this.h >= 30000 || ((d0cVar = this.f) != null && d0cVar.expires != 0 && ConnectionsManager.getInstance(this.a).getCurrentTime() >= this.f.expires - 5))) {
            n(false, true);
        }
        if (this.c.d && ((this.r == null || System.currentTimeMillis() / 1000 >= this.r.expires) && SystemClock.elapsedRealtime() - this.s >= 5000)) {
            m();
        }
        nm.i3(j89Var, 1000L);
    }

    public final void r() {
        long j;
        int i = this.a;
        x0c x0cVar = hx2.r(i).b0;
        if (x0cVar == null) {
            hx2.r(i).B();
            j = 0;
        } else {
            j = x0cVar.noncontact_peers_paid_stars;
        }
        w89 w89Var = this.b;
        w89Var.setFeeStars(j);
        if (j > 0 && !this.e) {
            this.e = true;
            if (!this.c.d && this.d == 0 && f().getBoolean("qrNoPaidPermanent", false)) {
                this.d = (byte) 2;
                w89Var.z0 = true;
                w89Var.A0 = false;
                w89Var.F0 = 1.0f;
                w89Var.H0 = 1.0f;
                w89Var.G0 = 1.0f;
                w89Var.J0 = true;
                w89Var.K0 = 1.0f;
                w89Var.E2 = null;
                w89Var.F2 = -1;
                w89Var.t1(false);
                w89Var.invalidate();
                e0c c = c();
                this.f = c;
                if (c != null) {
                    w89Var.setFreeLink(d(c));
                }
                n(false, false);
            }
        }
    }
}
