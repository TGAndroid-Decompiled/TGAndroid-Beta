package defpackage;

import android.content.SharedPreferences;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.LongSparseArray;
import java.util.ArrayList;
import java.util.Arrays;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tlgen.TLMethod_contacts_exportContactToken;
import org.telegram.tlgen.TLMethod_contacts_exportNoPaidMessagesToken;
import org.telegram.tlgen.TLMethod_messages_setShareTheme;
public final class rg9 implements r28 {
    public static final LongSparseArray[] M = new LongSparseArray[4];
    public boolean H;
    public boolean I;
    public TLRPC.ShareTheme L;
    public final int a;
    public final bh9 b;
    public final pg9 c;
    public boolean e;
    public TLRPC.TL_exportedNoPaidMessagesToken f;
    public long h;
    public int n;
    public TLRPC.TL_exportedContactToken r;
    public long s;
    public TLRPC.ShareTheme w;
    public int x;
    public boolean y;
    public byte d = 0;
    public final og9 J = new Runnable(this) {
        public final rg9 b;

        {
            this.b = this;
        }

        @Override
        public final void run() {
            byte b = r2;
            rg9 rg9Var = this.b;
            switch (b) {
                case 0:
                    rg9Var.p();
                    return;
                default:
                    rg9Var.o();
                    return;
            }
        }
    };
    public final og9 K = new Runnable(this) {
        public final rg9 b;

        {
            this.b = this;
        }

        @Override
        public final void run() {
            byte b = r2;
            rg9 rg9Var = this.b;
            switch (b) {
                case 0:
                    rg9Var.p();
                    return;
                default:
                    rg9Var.o();
                    return;
            }
        }
    };

    public rg9(int i, bh9 bh9Var, pg9 pg9Var) {
        this.a = i;
        this.b = bh9Var;
        this.c = pg9Var;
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
            rk4.g(e, true);
            return null;
        }
    }

    public final void a(TLRPC.ShareTheme shareTheme) {
        ArrayList<TLRPC.Reaction> arrayList;
        float f;
        this.L = shareTheme;
        boolean z = shareTheme instanceof TLRPC.TL_shareThemeGift;
        boolean z2 = false;
        bh9 bh9Var = this.b;
        if (z) {
            TL_stars.StarGift starGift = ((TLRPC.TL_shareThemeGift) shareTheme).stargift;
            if (starGift instanceof TL_stars.TL_starGiftUnique) {
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) starGift;
                ArrayList arrayList2 = bh9Var.z1;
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
                yg9 yg9Var = bh9Var.J;
                if (yg9Var.a == 2 && yg9Var.q == i) {
                    return;
                }
                bh9Var.j2 = true;
                bh9Var.M.clear();
                Runnable runnable = bh9Var.i2;
                if (runnable != null) {
                    runnable.run();
                }
                bh9Var.P7 = i;
                if (bh9Var.k2) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                bh9Var.R7 = f;
                bh9Var.S7 = 1.0f;
                bh9Var.I0(bh9Var.getWidth() / 2.0f, (bh9Var.l() / 2.0f) + bh9Var.m(), i);
                bh9Var.j2 = false;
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
            bh9Var.e(i3, arrayList, z2);
            return;
        }
        bh9Var.d(bh9.J9);
    }

    public final void b() {
        this.w = null;
        cn.r(this.K);
        int i = this.a;
        LongSparseArray h = h(i);
        long j = this.c.f;
        qg9 qg9Var = (qg9) h.get(j);
        if (qg9Var != null && qg9Var.b == 0) {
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
        pg9 pg9Var = this.c;
        String str = pg9Var.a;
        if (TextUtils.isEmpty(tL_exportedNoPaidMessagesToken.url) && str != null && !pg9Var.d) {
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
        if (i == v28.m0) {
            r();
        } else if (i == v28.G0) {
            if (((Long) objArr[0]).longValue() == j) {
                i(((TLRPC.UserFull) objArr[1]).share_theme);
            }
        } else if (i == v28.V && (chatFull = (TLRPC.ChatFull) objArr[0]) != null && (-chatFull.id) == j) {
            i(chatFull.share_theme);
        }
    }

    public final TLRPC.InputPeer e() {
        pg9 pg9Var = this.c;
        if (pg9Var.e) {
            return new TLRPC.TL_inputPeerSelf();
        }
        TLRPC.InputPeer n1 = cq7.w1(this.a).n1(pg9Var.f);
        if (n1 instanceof TLRPC.TL_inputPeerEmpty) {
            return null;
        }
        return n1;
    }

    public final SharedPreferences f() {
        return cq7.w1(this.a).d4;
    }

    public final void g() {
        int i = this.a;
        cq7 w1 = cq7.w1(i);
        long j = this.c.f;
        if (j > 0) {
            TLRPC.User b2 = w1.b2(Long.valueOf(j));
            if (b2 != null) {
                v28.f(i).b(this, v28.G0);
                w1.t3(0, b2, true);
                return;
            }
            return;
        }
        TLRPC.Chat O0 = w1.O0(Long.valueOf(-j));
        if (O0 == null) {
            return;
        }
        v28.f(i).b(this, v28.V);
        qs7.a0(i).H0(O0.id, fh2.T(O0), null, true, false, 0);
    }

    public final void i(TLRPC.ShareTheme shareTheme) {
        long j = this.c.f;
        if (!this.I) {
            if (shareTheme == null) {
                shareTheme = new TLRPC.TL_shareThemeDefault();
            }
            int i = this.a;
            qg9 qg9Var = (qg9) h(i).get(j);
            if (qg9Var != null) {
                TLRPC.ShareTheme shareTheme2 = qg9Var.a;
                byte[] q = q(shareTheme);
                byte[] q2 = q(shareTheme2);
                if (q != null && Arrays.equals(q, q2)) {
                    h(i).remove(j);
                } else if (qg9Var.b != 0 && SystemClock.elapsedRealtime() - qg9Var.b >= 10000) {
                    h(i).remove(j);
                } else {
                    k(qg9Var.a);
                    return;
                }
            }
            if (!this.y) {
                TLRPC.ShareTheme shareTheme3 = this.L;
                if (shareTheme3 == null) {
                    bh9 bh9Var = this.b;
                    bh9Var.setInstantTheme(true);
                    a(shareTheme);
                    bh9Var.setInstantTheme(false);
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
        pg9 pg9Var = this.c;
        if (!pg9Var.g) {
            return;
        }
        bh9 bh9Var = this.b;
        TL_stars.TL_starGiftUnique themeGift = bh9Var.getThemeGift();
        ArrayList<TLRPC.Reaction> pickedEmoji = bh9Var.getPickedEmoji();
        TLRPC.TL_shareThemeGift tL_shareThemeGift2 = null;
        r6 = null;
        r6 = null;
        TL_stars.TL_inputSavedStarGiftChat tL_inputSavedStarGiftChat = null;
        tL_shareThemeGift2 = null;
        if (themeGift != null) {
            if (pg9Var.e) {
                if (!TextUtils.isEmpty(themeGift.slug)) {
                    ?? tL_inputSavedStarGiftSlug = new TL_stars.TL_inputSavedStarGiftSlug();
                    tL_inputSavedStarGiftSlug.slug = themeGift.slug;
                    tL_inputSavedStarGiftChat = tL_inputSavedStarGiftSlug;
                }
            } else {
                long themeGiftSavedId = bh9Var.getThemeGiftSavedId();
                TLRPC.InputPeer e = e();
                if (themeGiftSavedId != 0 && e != null) {
                    TL_stars.TL_inputSavedStarGiftChat tL_inputSavedStarGiftChat2 = new TL_stars.TL_inputSavedStarGiftChat();
                    tL_inputSavedStarGiftChat2.peer = e;
                    tL_inputSavedStarGiftChat2.saved_id = themeGiftSavedId;
                    tL_inputSavedStarGiftChat = tL_inputSavedStarGiftChat2;
                }
            }
            if (tL_inputSavedStarGiftChat == null) {
                b();
                return;
            }
            ?? tL_inputShareThemeGift = new TLRPC.TL_inputShareThemeGift();
            tL_inputShareThemeGift.stargift = tL_inputSavedStarGiftChat;
            tL_shareThemeGift2 = new TLRPC.TL_shareThemeGift();
            tL_shareThemeGift2.stargift = themeGift;
            tL_shareThemeGift = tL_inputShareThemeGift;
        } else {
            int themeBackdropIndex = bh9Var.getThemeBackdropIndex();
            if (themeBackdropIndex >= 0 && themeBackdropIndex != bh9.J9) {
                z = true;
            }
            if (z) {
                if (hg0.h == null) {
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
                tL_shareThemeEmojiBackdrop.backdrop_id = hg0.h[themeBackdropIndex];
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
        h(this.a).put(pg9Var.f, obj);
        k(this.L);
        this.w = tL_shareThemeGift;
        og9 og9Var = this.K;
        cn.r(og9Var);
        cn.h3(og9Var, 700L);
    }

    public final void k(TLRPC.ShareTheme shareTheme) {
        int i = this.a;
        cq7 w1 = cq7.w1(i);
        long j = this.c.f;
        if (j > 0) {
            TLRPC.UserFull c2 = w1.c2(j);
            if (c2 != null) {
                c2.share_theme = shareTheme;
                qs7.a0(i).p2(c2, false);
                return;
            }
            return;
        }
        TLRPC.ChatFull P0 = w1.P0(-j);
        if (P0 != null) {
            P0.share_theme = shareTheme;
            qs7.a0(i).S1(P0, false);
        }
    }

    public final void l() {
        this.I = true;
        int i = this.a;
        v28.f(i).n(this, v28.m0);
        v28.f(i).n(this, v28.G0);
        v28.f(i).n(this, v28.V);
        cn.r(this.J);
        cn.r(this.K);
        o();
        if (this.n != 0) {
            ConnectionsManager.getInstance(i).cancelRequest(this.n, true);
            this.n = 0;
        }
    }

    public final void m() {
        this.s = SystemClock.elapsedRealtime();
        cq7 w1 = cq7.w1(this.a);
        bi7 bi7Var = new bi7(this, (byte) 23);
        if (w1.U4) {
            return;
        }
        TLRPC.TL_exportedContactToken tL_exportedContactToken = w1.V4;
        if (tL_exportedContactToken != null && tL_exportedContactToken.expires > System.currentTimeMillis() / 1000) {
            bi7Var.a(w1.V4);
            return;
        }
        w1.U4 = true;
        w1.getConnectionsManager().sendRequest(new TLMethod_contacts_exportContactToken(), new rl7(w1, bi7Var, System.currentTimeMillis(), (byte) 8));
    }

    public final void n(boolean z, boolean z2) {
        int i = this.n;
        int i2 = this.a;
        if (i != 0) {
            ConnectionsManager.getInstance(i2).cancelRequest(this.n, true);
        }
        TLMethod_contacts_exportNoPaidMessagesToken tLMethod_contacts_exportNoPaidMessagesToken = new TLMethod_contacts_exportNoPaidMessagesToken();
        tLMethod_contacts_exportNoPaidMessagesToken.revoke = z;
        tLMethod_contacts_exportNoPaidMessagesToken.temporary = z2;
        int sendRequestTyped = ConnectionsManager.getInstance(i2).sendRequestTyped(tLMethod_contacts_exportNoPaidMessagesToken, new oc((byte) 0), new ej2(this, r6, z2, (byte) 2));
        this.n = sendRequestTyped;
        int[] iArr = {sendRequestTyped};
    }

    public final void o() {
        if (this.w != null) {
            TLMethod_messages_setShareTheme tLMethod_messages_setShareTheme = new TLMethod_messages_setShareTheme();
            TLRPC.InputPeer e = e();
            tLMethod_messages_setShareTheme.peer = e;
            tLMethod_messages_setShareTheme.theme = this.w;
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
            pg9 pg9Var = this.c;
            qg9 qg9Var = (qg9) h.get(pg9Var.f);
            long j = pg9Var.f;
            int i3 = this.a;
            int sendRequestTyped = ConnectionsManager.getInstance(i3).sendRequestTyped(tLMethod_messages_setShareTheme, new oc((byte) 0), new ii(this, r7, qg9Var, i3, j));
            this.x = sendRequestTyped;
            int[] iArr = {sendRequestTyped};
        }
    }

    public final void p() {
        TLRPC.TL_exportedNoPaidMessagesToken tL_exportedNoPaidMessagesToken;
        og9 og9Var = this.J;
        cn.r(og9Var);
        if (this.I) {
            return;
        }
        if (this.d == 1 && this.n == 0 && (this.f == null || SystemClock.elapsedRealtime() - this.h >= 30000 || ((tL_exportedNoPaidMessagesToken = this.f) != null && tL_exportedNoPaidMessagesToken.expires != 0 && ConnectionsManager.getInstance(this.a).getCurrentTime() >= this.f.expires - 5))) {
            n(false, true);
        }
        if (this.c.d && ((this.r == null || System.currentTimeMillis() / 1000 >= this.r.expires) && SystemClock.elapsedRealtime() - this.s >= 5000)) {
            m();
        }
        cn.h3(og9Var, 1000L);
    }

    public final void r() {
        long j;
        int i = this.a;
        TLRPC.GlobalPrivacySettings globalPrivacySettings = h03.r(i).b0;
        if (globalPrivacySettings == null) {
            h03.r(i).B();
            j = 0;
        } else {
            j = globalPrivacySettings.noncontact_peers_paid_stars;
        }
        bh9 bh9Var = this.b;
        bh9Var.setFeeStars(j);
        if (j > 0 && !this.e) {
            this.e = true;
            if (!this.c.d && this.d == 0 && f().getBoolean("qrNoPaidPermanent", false)) {
                this.d = (byte) 2;
                bh9Var.z0 = true;
                bh9Var.A0 = false;
                bh9Var.F0 = 1.0f;
                bh9Var.H0 = 1.0f;
                bh9Var.G0 = 1.0f;
                bh9Var.J0 = true;
                bh9Var.K0 = 1.0f;
                bh9Var.E2 = null;
                bh9Var.F2 = -1;
                bh9Var.t1(false);
                bh9Var.invalidate();
                TLRPC.TL_exportedNoPaidMessagesToken c = c();
                this.f = c;
                if (c != null) {
                    bh9Var.setFreeLink(d(c));
                }
                n(false, false);
            }
        }
    }
}
