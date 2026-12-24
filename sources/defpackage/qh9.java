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
public final class qh9 implements f38 {
    public static final LongSparseArray[] M = new LongSparseArray[4];
    public boolean H;
    public boolean I;
    public TLRPC.ShareTheme L;
    public final int a;
    public final bi9 b;
    public final oh9 c;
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
    public final nh9 J = new Runnable(this) {
        public final qh9 b;

        {
            this.b = this;
        }

        @Override
        public final void run() {
            byte b = r2;
            qh9 qh9Var = this.b;
            switch (b) {
                case 0:
                    qh9Var.p();
                    return;
                default:
                    qh9Var.o();
                    return;
            }
        }
    };
    public final nh9 K = new Runnable(this) {
        public final qh9 b;

        {
            this.b = this;
        }

        @Override
        public final void run() {
            byte b = r2;
            qh9 qh9Var = this.b;
            switch (b) {
                case 0:
                    qh9Var.p();
                    return;
                default:
                    qh9Var.o();
                    return;
            }
        }
    };

    public qh9(int i, bi9 bi9Var, oh9 oh9Var) {
        this.a = i;
        this.b = bi9Var;
        this.c = oh9Var;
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
            tk4.g(e, true);
            return null;
        }
    }

    public final void a(TLRPC.ShareTheme shareTheme) {
        ArrayList<TLRPC.Reaction> arrayList;
        float f;
        this.L = shareTheme;
        boolean z = shareTheme instanceof TLRPC.TL_shareThemeGift;
        boolean z2 = false;
        bi9 bi9Var = this.b;
        if (z) {
            TL_stars.StarGift starGift = ((TLRPC.TL_shareThemeGift) shareTheme).stargift;
            if (starGift instanceof TL_stars.TL_starGiftUnique) {
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) starGift;
                ArrayList arrayList2 = bi9Var.z1;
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
                yh9 yh9Var = bi9Var.J;
                if (yh9Var.a == 2 && yh9Var.q == i) {
                    return;
                }
                bi9Var.j2 = true;
                bi9Var.M.clear();
                Runnable runnable = bi9Var.i2;
                if (runnable != null) {
                    runnable.run();
                }
                bi9Var.P7 = i;
                if (bi9Var.k2) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                bi9Var.R7 = f;
                bi9Var.S7 = 1.0f;
                bi9Var.I0(bi9Var.getWidth() / 2.0f, (bi9Var.l() / 2.0f) + bi9Var.m(), i);
                bi9Var.j2 = false;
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
            bi9Var.e(i3, arrayList, z2);
            return;
        }
        bi9Var.d(bi9.J9);
    }

    public final void b() {
        this.w = null;
        cn.r(this.K);
        int i = this.a;
        LongSparseArray h = h(i);
        long j = this.c.f;
        ph9 ph9Var = (ph9) h.get(j);
        if (ph9Var != null && ph9Var.b == 0) {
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
        oh9 oh9Var = this.c;
        String str = oh9Var.a;
        if (TextUtils.isEmpty(tL_exportedNoPaidMessagesToken.url) && str != null && !oh9Var.d) {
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
        if (i == j38.m0) {
            r();
        } else if (i == j38.G0) {
            if (((Long) objArr[0]).longValue() == j) {
                i(((TLRPC.UserFull) objArr[1]).share_theme);
            }
        } else if (i == j38.V && (chatFull = (TLRPC.ChatFull) objArr[0]) != null && (-chatFull.id) == j) {
            i(chatFull.share_theme);
        }
    }

    public final TLRPC.InputPeer e() {
        oh9 oh9Var = this.c;
        if (oh9Var.e) {
            return new TLRPC.TL_inputPeerSelf();
        }
        TLRPC.InputPeer m1 = pq7.v1(this.a).m1(oh9Var.f);
        if (m1 instanceof TLRPC.TL_inputPeerEmpty) {
            return null;
        }
        return m1;
    }

    public final SharedPreferences f() {
        return pq7.v1(this.a).d4;
    }

    public final void g() {
        int i = this.a;
        pq7 v1 = pq7.v1(i);
        long j = this.c.f;
        if (j > 0) {
            TLRPC.User a2 = v1.a2(Long.valueOf(j));
            if (a2 != null) {
                j38.f(i).b(this, j38.G0);
                v1.s3(0, a2, true);
                return;
            }
            return;
        }
        TLRPC.Chat N0 = v1.N0(Long.valueOf(-j));
        if (N0 == null) {
            return;
        }
        j38.f(i).b(this, j38.V);
        et7.a0(i).H0(N0.id, hh2.T(N0), null, true, false, 0);
    }

    public final void i(TLRPC.ShareTheme shareTheme) {
        long j = this.c.f;
        if (!this.I) {
            if (shareTheme == null) {
                shareTheme = new TLRPC.TL_shareThemeDefault();
            }
            int i = this.a;
            ph9 ph9Var = (ph9) h(i).get(j);
            if (ph9Var != null) {
                TLRPC.ShareTheme shareTheme2 = ph9Var.a;
                byte[] q = q(shareTheme);
                byte[] q2 = q(shareTheme2);
                if (q != null && Arrays.equals(q, q2)) {
                    h(i).remove(j);
                } else if (ph9Var.b != 0 && SystemClock.elapsedRealtime() - ph9Var.b >= 10000) {
                    h(i).remove(j);
                } else {
                    k(ph9Var.a);
                    return;
                }
            }
            if (!this.y) {
                TLRPC.ShareTheme shareTheme3 = this.L;
                if (shareTheme3 == null) {
                    bi9 bi9Var = this.b;
                    bi9Var.setInstantTheme(true);
                    a(shareTheme);
                    bi9Var.setInstantTheme(false);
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
        oh9 oh9Var = this.c;
        if (!oh9Var.g) {
            return;
        }
        bi9 bi9Var = this.b;
        TL_stars.TL_starGiftUnique themeGift = bi9Var.getThemeGift();
        ArrayList<TLRPC.Reaction> pickedEmoji = bi9Var.getPickedEmoji();
        TLRPC.TL_shareThemeGift tL_shareThemeGift2 = null;
        r6 = null;
        r6 = null;
        TL_stars.TL_inputSavedStarGiftChat tL_inputSavedStarGiftChat = null;
        tL_shareThemeGift2 = null;
        if (themeGift != null) {
            if (oh9Var.e) {
                if (!TextUtils.isEmpty(themeGift.slug)) {
                    ?? tL_inputSavedStarGiftSlug = new TL_stars.TL_inputSavedStarGiftSlug();
                    tL_inputSavedStarGiftSlug.slug = themeGift.slug;
                    tL_inputSavedStarGiftChat = tL_inputSavedStarGiftSlug;
                }
            } else {
                long themeGiftSavedId = bi9Var.getThemeGiftSavedId();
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
            int themeBackdropIndex = bi9Var.getThemeBackdropIndex();
            if (themeBackdropIndex >= 0 && themeBackdropIndex != bi9.J9) {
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
        h(this.a).put(oh9Var.f, obj);
        k(this.L);
        this.w = tL_shareThemeGift;
        nh9 nh9Var = this.K;
        cn.r(nh9Var);
        cn.h3(nh9Var, 700L);
    }

    public final void k(TLRPC.ShareTheme shareTheme) {
        int i = this.a;
        pq7 v1 = pq7.v1(i);
        long j = this.c.f;
        if (j > 0) {
            TLRPC.UserFull b2 = v1.b2(j);
            if (b2 != null) {
                b2.share_theme = shareTheme;
                et7.a0(i).p2(b2, false);
                return;
            }
            return;
        }
        TLRPC.ChatFull O0 = v1.O0(-j);
        if (O0 != null) {
            O0.share_theme = shareTheme;
            et7.a0(i).S1(O0, false);
        }
    }

    public final void l() {
        this.I = true;
        int i = this.a;
        j38.f(i).n(this, j38.m0);
        j38.f(i).n(this, j38.G0);
        j38.f(i).n(this, j38.V);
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
        pq7 v1 = pq7.v1(this.a);
        sj7 sj7Var = new sj7(this, (byte) 22);
        if (v1.U4) {
            return;
        }
        TLRPC.TL_exportedContactToken tL_exportedContactToken = v1.V4;
        if (tL_exportedContactToken != null && tL_exportedContactToken.expires > System.currentTimeMillis() / 1000) {
            sj7Var.a(v1.V4);
            return;
        }
        v1.U4 = true;
        v1.getConnectionsManager().sendRequest(new TLMethod_contacts_exportContactToken(), new im7(v1, sj7Var, System.currentTimeMillis(), (byte) 8));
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
        int sendRequestTyped = ConnectionsManager.getInstance(i2).sendRequestTyped(tLMethod_contacts_exportNoPaidMessagesToken, new oc((byte) 0), new gj2(this, r6, z2, (byte) 2));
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
            oh9 oh9Var = this.c;
            ph9 ph9Var = (ph9) h.get(oh9Var.f);
            long j = oh9Var.f;
            int i3 = this.a;
            int sendRequestTyped = ConnectionsManager.getInstance(i3).sendRequestTyped(tLMethod_messages_setShareTheme, new oc((byte) 0), new ii(this, r7, ph9Var, i3, j));
            this.x = sendRequestTyped;
            int[] iArr = {sendRequestTyped};
        }
    }

    public final void p() {
        TLRPC.TL_exportedNoPaidMessagesToken tL_exportedNoPaidMessagesToken;
        nh9 nh9Var = this.J;
        cn.r(nh9Var);
        if (this.I) {
            return;
        }
        if (this.d == 1 && this.n == 0 && (this.f == null || SystemClock.elapsedRealtime() - this.h >= 30000 || ((tL_exportedNoPaidMessagesToken = this.f) != null && tL_exportedNoPaidMessagesToken.expires != 0 && ConnectionsManager.getInstance(this.a).getCurrentTime() >= this.f.expires - 5))) {
            n(false, true);
        }
        if (this.c.d && ((this.r == null || System.currentTimeMillis() / 1000 >= this.r.expires) && SystemClock.elapsedRealtime() - this.s >= 5000)) {
            m();
        }
        cn.h3(nh9Var, 1000L);
    }

    public final void r() {
        long j;
        int i = this.a;
        TLRPC.GlobalPrivacySettings globalPrivacySettings = j03.r(i).b0;
        if (globalPrivacySettings == null) {
            j03.r(i).B();
            j = 0;
        } else {
            j = globalPrivacySettings.noncontact_peers_paid_stars;
        }
        bi9 bi9Var = this.b;
        bi9Var.setFeeStars(j);
        if (j > 0 && !this.e) {
            this.e = true;
            if (!this.c.d && this.d == 0 && f().getBoolean("qrNoPaidPermanent", false)) {
                this.d = (byte) 2;
                bi9Var.z0 = true;
                bi9Var.A0 = false;
                bi9Var.F0 = 1.0f;
                bi9Var.H0 = 1.0f;
                bi9Var.G0 = 1.0f;
                bi9Var.J0 = true;
                bi9Var.K0 = 1.0f;
                bi9Var.E2 = null;
                bi9Var.F2 = -1;
                bi9Var.t1(false);
                bi9Var.invalidate();
                TLRPC.TL_exportedNoPaidMessagesToken c = c();
                this.f = c;
                if (c != null) {
                    bi9Var.setFreeLink(d(c));
                }
                n(false, false);
            }
        }
    }
}
