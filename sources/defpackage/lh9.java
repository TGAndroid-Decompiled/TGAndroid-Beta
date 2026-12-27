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
public final class lh9 implements a38 {
    public static final LongSparseArray[] M = new LongSparseArray[4];
    public boolean H;
    public boolean I;
    public TLRPC.ShareTheme L;
    public final int a;
    public final vh9 b;
    public final jh9 c;
    public boolean e;
    public TLRPC.TL_exportedNoPaidMessagesToken f;
    public long h;
    public int n;
    public a3c r;
    public long s;
    public TLRPC.ShareTheme w;
    public int x;
    public boolean y;
    public byte d = 0;
    public final ih9 J = new Runnable(this) {
        public final lh9 b;

        {
            this.b = this;
        }

        @Override
        public final void run() {
            byte b = r2;
            lh9 lh9Var = this.b;
            switch (b) {
                case 0:
                    lh9Var.p();
                    return;
                default:
                    lh9Var.o();
                    return;
            }
        }
    };
    public final ih9 K = new Runnable(this) {
        public final lh9 b;

        {
            this.b = this;
        }

        @Override
        public final void run() {
            byte b = r2;
            lh9 lh9Var = this.b;
            switch (b) {
                case 0:
                    lh9Var.p();
                    return;
                default:
                    lh9Var.o();
                    return;
            }
        }
    };

    public lh9(int i, vh9 vh9Var, jh9 jh9Var) {
        this.a = i;
        this.b = vh9Var;
        this.c = jh9Var;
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
            mk4.g(e, true);
            return null;
        }
    }

    public final void a(TLRPC.ShareTheme shareTheme) {
        ArrayList<TLRPC.Reaction> arrayList;
        float f;
        this.L = shareTheme;
        boolean z = shareTheme instanceof TLRPC.TL_shareThemeGift;
        boolean z2 = false;
        vh9 vh9Var = this.b;
        if (z) {
            TL_stars.StarGift starGift = ((TLRPC.TL_shareThemeGift) shareTheme).stargift;
            if (starGift instanceof TL_stars.TL_starGiftUnique) {
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) starGift;
                ArrayList arrayList2 = vh9Var.z1;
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
                sh9 sh9Var = vh9Var.J;
                if (sh9Var.a == 2 && sh9Var.q == i) {
                    return;
                }
                vh9Var.j2 = true;
                vh9Var.M.clear();
                Runnable runnable = vh9Var.i2;
                if (runnable != null) {
                    runnable.run();
                }
                vh9Var.P7 = i;
                if (vh9Var.k2) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                vh9Var.R7 = f;
                vh9Var.S7 = 1.0f;
                vh9Var.I0(vh9Var.getWidth() / 2.0f, (vh9Var.l() / 2.0f) + vh9Var.m(), i);
                vh9Var.j2 = false;
                return;
            }
        }
        if (shareTheme instanceof TLRPC.TL_shareThemeEmojiBackdrop) {
            TLRPC.TL_shareThemeEmojiBackdrop tL_shareThemeEmojiBackdrop = (TLRPC.TL_shareThemeEmojiBackdrop) shareTheme;
            int i2 = tL_shareThemeEmojiBackdrop.flags;
            if ((i2 & 1) != 0) {
                z2 = true;
            }
            int i3 = tL_shareThemeEmojiBackdrop.backdrop_id;
            if ((i2 & 2) != 0) {
                arrayList = tL_shareThemeEmojiBackdrop.emojis;
            } else {
                arrayList = null;
            }
            vh9Var.e(i3, arrayList, z2);
            return;
        }
        vh9Var.d(vh9.J9);
    }

    public final void b() {
        this.w = null;
        an.r(this.K);
        int i = this.a;
        LongSparseArray h = h(i);
        long j = this.c.f;
        kh9 kh9Var = (kh9) h.get(j);
        if (kh9Var != null && kh9Var.b == 0) {
            h(i).remove(j);
        }
    }

    public final TLRPC.TL_exportedNoPaidMessagesToken c() {
        String string = f().getString("qrNoPaidToken", null);
        if (TextUtils.isEmpty(string)) {
            return null;
        }
        TLRPC.TL_exportedNoPaidMessagesToken tL_exportedNoPaidMessagesToken = new TLRPC.TL_exportedNoPaidMessagesToken();
        tL_exportedNoPaidMessagesToken.token = string;
        tL_exportedNoPaidMessagesToken.url = f().getString("qrNoPaidUrl", null);
        return tL_exportedNoPaidMessagesToken;
    }

    public final String d(TLRPC.TL_exportedNoPaidMessagesToken tL_exportedNoPaidMessagesToken) {
        jh9 jh9Var = this.c;
        String str = jh9Var.a;
        if (TextUtils.isEmpty(tL_exportedNoPaidMessagesToken.url) && str != null && !jh9Var.d) {
            return str + "?free=" + tL_exportedNoPaidMessagesToken.token;
        } else if (TextUtils.isEmpty(tL_exportedNoPaidMessagesToken.url)) {
            return null;
        } else {
            return tL_exportedNoPaidMessagesToken.url;
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        TLRPC.ChatFull chatFull;
        long j = this.c.f;
        if (i == e38.m0) {
            r();
        } else if (i == e38.G0) {
            if (((Long) objArr[0]).longValue() == j) {
                i(((TLRPC.UserFull) objArr[1]).share_theme);
            }
        } else if (i == e38.V && (chatFull = (TLRPC.ChatFull) objArr[0]) != null && (-chatFull.id) == j) {
            i(chatFull.share_theme);
        }
    }

    public final TLRPC.InputPeer e() {
        jh9 jh9Var = this.c;
        if (jh9Var.e) {
            return new TLRPC.TL_inputPeerSelf();
        }
        TLRPC.InputPeer n1 = kq7.w1(this.a).n1(jh9Var.f);
        if (n1 instanceof TLRPC.TL_inputPeerEmpty) {
            return null;
        }
        return n1;
    }

    public final SharedPreferences f() {
        return kq7.w1(this.a).d4;
    }

    public final void g() {
        int i = this.a;
        kq7 w1 = kq7.w1(i);
        long j = this.c.f;
        if (j > 0) {
            TLRPC.User b2 = w1.b2(Long.valueOf(j));
            if (b2 != null) {
                e38.f(i).b(this, e38.G0);
                w1.t3(0, b2, true);
                return;
            }
            return;
        }
        TLRPC.Chat O0 = w1.O0(Long.valueOf(-j));
        if (O0 == null) {
            return;
        }
        e38.f(i).b(this, e38.V);
        at7.b0(i).I0(O0.id, yg2.T(O0), null, true, false, 0);
    }

    public final void i(TLRPC.ShareTheme shareTheme) {
        long j = this.c.f;
        if (!this.I) {
            if (shareTheme == null) {
                shareTheme = new TLRPC.TL_shareThemeDefault();
            }
            int i = this.a;
            kh9 kh9Var = (kh9) h(i).get(j);
            if (kh9Var != null) {
                TLRPC.ShareTheme shareTheme2 = kh9Var.a;
                byte[] q = q(shareTheme);
                byte[] q2 = q(shareTheme2);
                if (q != null && Arrays.equals(q, q2)) {
                    h(i).remove(j);
                } else if (kh9Var.b != 0 && SystemClock.elapsedRealtime() - kh9Var.b >= 10000) {
                    h(i).remove(j);
                } else {
                    k(kh9Var.a);
                    return;
                }
            }
            if (!this.y) {
                TLRPC.ShareTheme shareTheme3 = this.L;
                if (shareTheme3 == null) {
                    vh9 vh9Var = this.b;
                    vh9Var.setInstantTheme(true);
                    a(shareTheme);
                    vh9Var.setInstantTheme(false);
                    return;
                }
                byte[] q3 = q(shareTheme);
                byte[] q4 = q(shareTheme3);
                if (q3 != null && Arrays.equals(q3, q4)) {
                    return;
                }
                a(shareTheme);
            }
        }
    }

    public final void j() {
        TLRPC.TL_shareThemeGift tL_shareThemeGift;
        this.y = true;
        boolean z = false;
        this.H = false;
        jh9 jh9Var = this.c;
        if (!jh9Var.g) {
            return;
        }
        vh9 vh9Var = this.b;
        TL_stars.TL_starGiftUnique themeGift = vh9Var.getThemeGift();
        ArrayList<TLRPC.Reaction> pickedEmoji = vh9Var.getPickedEmoji();
        TLRPC.TL_shareThemeGift tL_shareThemeGift2 = null;
        r6 = null;
        r6 = null;
        t4c t4cVar = null;
        tL_shareThemeGift2 = null;
        if (themeGift != null) {
            if (jh9Var.e) {
                if (!TextUtils.isEmpty(themeGift.slug)) {
                    ?? tLObject = new TLObject();
                    tLObject.slug = themeGift.slug;
                    t4cVar = tLObject;
                }
            } else {
                long themeGiftSavedId = vh9Var.getThemeGiftSavedId();
                TLRPC.InputPeer e = e();
                if (themeGiftSavedId != 0 && e != null) {
                    ?? tLObject2 = new TLObject();
                    tLObject2.peer = e;
                    tLObject2.saved_id = themeGiftSavedId;
                    t4cVar = tLObject2;
                }
            }
            if (t4cVar == null) {
                b();
                return;
            }
            ?? tL_inputShareThemeGift = new TLRPC.TL_inputShareThemeGift();
            tL_inputShareThemeGift.stargift = t4cVar;
            tL_shareThemeGift2 = new TLRPC.TL_shareThemeGift();
            tL_shareThemeGift2.stargift = themeGift;
            tL_shareThemeGift = tL_inputShareThemeGift;
        } else {
            int themeBackdropIndex = vh9Var.getThemeBackdropIndex();
            if (themeBackdropIndex >= 0 && themeBackdropIndex != vh9.J9) {
                z = true;
            }
            if (z) {
                if (y51.h == null) {
                    b();
                    this.H = true;
                    return;
                }
            } else if (pickedEmoji.isEmpty()) {
                tL_shareThemeGift = new TLRPC.TL_shareThemeDefault();
            }
            ?? tL_shareThemeEmojiBackdrop = new TLRPC.TL_shareThemeEmojiBackdrop();
            if (z) {
                tL_shareThemeEmojiBackdrop.flags |= 1;
                tL_shareThemeEmojiBackdrop.backdrop_id = y51.h[themeBackdropIndex];
            }
            if (!pickedEmoji.isEmpty()) {
                tL_shareThemeEmojiBackdrop.flags |= 2;
                tL_shareThemeEmojiBackdrop.emojis = pickedEmoji;
            }
            tL_shareThemeGift = tL_shareThemeEmojiBackdrop;
        }
        if (tL_shareThemeGift2 == null) {
            tL_shareThemeGift2 = tL_shareThemeGift;
        }
        this.L = tL_shareThemeGift2;
        ?? obj = new Object();
        obj.a = tL_shareThemeGift2;
        h(this.a).put(jh9Var.f, obj);
        k(this.L);
        this.w = tL_shareThemeGift;
        ih9 ih9Var = this.K;
        an.r(ih9Var);
        an.i3(ih9Var, 700L);
    }

    public final void k(TLRPC.ShareTheme shareTheme) {
        int i = this.a;
        kq7 w1 = kq7.w1(i);
        long j = this.c.f;
        if (j > 0) {
            TLRPC.UserFull c2 = w1.c2(j);
            if (c2 != null) {
                c2.share_theme = shareTheme;
                at7.b0(i).q2(c2, false);
                return;
            }
            return;
        }
        TLRPC.ChatFull P0 = w1.P0(-j);
        if (P0 != null) {
            P0.share_theme = shareTheme;
            at7.b0(i).T1(P0, false);
        }
    }

    public final void l() {
        this.I = true;
        int i = this.a;
        e38.f(i).n(this, e38.m0);
        e38.f(i).n(this, e38.G0);
        e38.f(i).n(this, e38.V);
        an.r(this.J);
        an.r(this.K);
        o();
        if (this.n != 0) {
            ConnectionsManager.getInstance(i).cancelRequest(this.n, true);
            this.n = 0;
        }
    }

    public final void m() {
        this.s = SystemClock.elapsedRealtime();
        kq7 w1 = kq7.w1(this.a);
        gi7 gi7Var = new gi7(this, (byte) 23);
        if (w1.U4) {
            return;
        }
        a3c a3cVar = w1.V4;
        if (a3cVar != null && a3cVar.expires > System.currentTimeMillis() / 1000) {
            gi7Var.a(w1.V4);
            return;
        }
        w1.U4 = true;
        w1.getConnectionsManager().sendRequest(new asc((byte) 14), new zl7(w1, gi7Var, System.currentTimeMillis(), (byte) 8));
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
        int sendRequestTyped = ConnectionsManager.getInstance(i2).sendRequestTyped(tLMethod, new oc((byte) 0), new xi2(this, r6, z2, (byte) 2));
        this.n = sendRequestTyped;
        int[] iArr = {sendRequestTyped};
    }

    public final void o() {
        if (this.w != null) {
            ?? tLMethod = new TLMethod();
            TLRPC.InputPeer e = e();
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
            jh9 jh9Var = this.c;
            kh9 kh9Var = (kh9) h.get(jh9Var.f);
            long j = jh9Var.f;
            int i3 = this.a;
            int sendRequestTyped = ConnectionsManager.getInstance(i3).sendRequestTyped(tLMethod, new oc((byte) 0), new hi(this, r7, kh9Var, i3, j));
            this.x = sendRequestTyped;
            int[] iArr = {sendRequestTyped};
        }
    }

    public final void p() {
        TLRPC.TL_exportedNoPaidMessagesToken tL_exportedNoPaidMessagesToken;
        ih9 ih9Var = this.J;
        an.r(ih9Var);
        if (this.I) {
            return;
        }
        if (this.d == 1 && this.n == 0 && (this.f == null || SystemClock.elapsedRealtime() - this.h >= 30000 || ((tL_exportedNoPaidMessagesToken = this.f) != null && tL_exportedNoPaidMessagesToken.expires != 0 && ConnectionsManager.getInstance(this.a).getCurrentTime() >= this.f.expires - 5))) {
            n(false, true);
        }
        if (this.c.d && ((this.r == null || System.currentTimeMillis() / 1000 >= this.r.expires) && SystemClock.elapsedRealtime() - this.s >= 5000)) {
            m();
        }
        an.i3(ih9Var, 1000L);
    }

    public final void r() {
        long j;
        int i = this.a;
        TLRPC.GlobalPrivacySettings globalPrivacySettings = b03.r(i).b0;
        if (globalPrivacySettings == null) {
            b03.r(i).B();
            j = 0;
        } else {
            j = globalPrivacySettings.noncontact_peers_paid_stars;
        }
        vh9 vh9Var = this.b;
        vh9Var.setFeeStars(j);
        if (j > 0 && !this.e) {
            this.e = true;
            if (!this.c.d && this.d == 0 && f().getBoolean("qrNoPaidPermanent", false)) {
                this.d = (byte) 2;
                vh9Var.z0 = true;
                vh9Var.A0 = false;
                vh9Var.F0 = 1.0f;
                vh9Var.H0 = 1.0f;
                vh9Var.G0 = 1.0f;
                vh9Var.J0 = true;
                vh9Var.K0 = 1.0f;
                vh9Var.E2 = null;
                vh9Var.F2 = -1;
                vh9Var.t1(false);
                vh9Var.invalidate();
                TLRPC.TL_exportedNoPaidMessagesToken c = c();
                this.f = c;
                if (c != null) {
                    vh9Var.setFreeLink(d(c));
                }
                n(false, false);
            }
        }
    }
}
