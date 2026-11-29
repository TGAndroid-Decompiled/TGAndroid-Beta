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
public final class m29 implements kp7 {
    public static final LongSparseArray[] J = new LongSparseArray[4];
    public boolean E;
    public boolean F;
    public TLRPC.ShareTheme I;
    public final int a;
    public final w29 b;
    public final k29 c;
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
    public final j29 G = new Runnable(this) {
        public final m29 b;

        {
            this.b = this;
        }

        @Override
        public final void run() {
            byte b = r2;
            m29 m29Var = this.b;
            switch (b) {
                case 0:
                    m29Var.p();
                    return;
                default:
                    m29Var.o();
                    return;
            }
        }
    };
    public final j29 H = new Runnable(this) {
        public final m29 b;

        {
            this.b = this;
        }

        @Override
        public final void run() {
            byte b = r2;
            m29 m29Var = this.b;
            switch (b) {
                case 0:
                    m29Var.p();
                    return;
                default:
                    m29Var.o();
                    return;
            }
        }
    };

    public m29(int i, w29 w29Var, k29 k29Var) {
        this.a = i;
        this.b = w29Var;
        this.c = k29Var;
    }

    public static LongSparseArray h(int i) {
        LongSparseArray[] longSparseArrayArr = J;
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
            fd4.g(e, true);
            return null;
        }
    }

    public final void a(TLRPC.ShareTheme shareTheme) {
        ArrayList<TLRPC.Reaction> arrayList;
        float f;
        this.I = shareTheme;
        boolean z = shareTheme instanceof TLRPC.TL_shareThemeGift;
        boolean z2 = false;
        w29 w29Var = this.b;
        if (z) {
            TL_stars.StarGift starGift = ((TLRPC.TL_shareThemeGift) shareTheme).stargift;
            if (starGift instanceof TL_stars.TL_starGiftUnique) {
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) starGift;
                ArrayList arrayList2 = w29Var.w1;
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
                t29 t29Var = w29Var.G;
                if (t29Var.a == 2 && t29Var.q == i) {
                    return;
                }
                w29Var.g2 = true;
                w29Var.J.clear();
                Runnable runnable = w29Var.f2;
                if (runnable != null) {
                    runnable.run();
                }
                w29Var.M7 = i;
                if (w29Var.h2) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                w29Var.O7 = f;
                w29Var.P7 = 1.0f;
                w29Var.I0(w29Var.getWidth() / 2.0f, (w29Var.l() / 2.0f) + w29Var.m(), i);
                w29Var.g2 = false;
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
            w29Var.e(i3, arrayList, z2);
            return;
        }
        w29Var.d(w29.G9);
    }

    public final void b() {
        this.w = null;
        hm.r(this.H);
        int i = this.a;
        LongSparseArray h = h(i);
        long j = this.c.f;
        l29 l29Var = (l29) h.get(j);
        if (l29Var != null && l29Var.b == 0) {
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
        k29 k29Var = this.c;
        String str = k29Var.a;
        if (TextUtils.isEmpty(tL_exportedNoPaidMessagesToken.url) && str != null && !k29Var.d) {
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
        if (i == op7.k0) {
            r();
        } else if (i == op7.E0) {
            if (((Long) objArr[0]).longValue() == j) {
                i(((TLRPC.UserFull) objArr[1]).share_theme);
            }
        } else if (i == op7.T && (chatFull = (TLRPC.ChatFull) objArr[0]) != null && (-chatFull.id) == j) {
            i(chatFull.share_theme);
        }
    }

    public final TLRPC.InputPeer e() {
        k29 k29Var = this.c;
        if (k29Var.e) {
            return new TLRPC.TL_inputPeerSelf();
        }
        TLRPC.InputPeer k1 = ye7.t1(this.a).k1(k29Var.f);
        if (k1 instanceof TLRPC.TL_inputPeerEmpty) {
            return null;
        }
        return k1;
    }

    public final SharedPreferences f() {
        return ye7.t1(this.a).Y3;
    }

    public final void g() {
        int i = this.a;
        ye7 t1 = ye7.t1(i);
        long j = this.c.f;
        if (j > 0) {
            TLRPC.User Y1 = t1.Y1(Long.valueOf(j));
            if (Y1 != null) {
                op7.f(i).b(this, op7.E0);
                t1.p3(0, Y1, true);
                return;
            }
            return;
        }
        TLRPC.Chat N0 = t1.N0(Long.valueOf(-j));
        if (N0 == null) {
            return;
        }
        op7.f(i).b(this, op7.T);
        nh7.a0(i).F0(N0.id, de2.T(N0), null, true, false, 0);
    }

    public final void i(TLRPC.ShareTheme shareTheme) {
        long j = this.c.f;
        if (!this.F) {
            if (shareTheme == null) {
                shareTheme = new TLRPC.TL_shareThemeDefault();
            }
            int i = this.a;
            l29 l29Var = (l29) h(i).get(j);
            if (l29Var != null) {
                TLRPC.ShareTheme shareTheme2 = l29Var.a;
                byte[] q = q(shareTheme);
                byte[] q2 = q(shareTheme2);
                if (q != null && Arrays.equals(q, q2)) {
                    h(i).remove(j);
                } else if (l29Var.b != 0 && SystemClock.elapsedRealtime() - l29Var.b >= 10000) {
                    h(i).remove(j);
                } else {
                    k(l29Var.a);
                    return;
                }
            }
            if (!this.y) {
                TLRPC.ShareTheme shareTheme3 = this.I;
                if (shareTheme3 == null) {
                    w29 w29Var = this.b;
                    w29Var.setInstantTheme(true);
                    a(shareTheme);
                    w29Var.setInstantTheme(false);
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
        this.E = false;
        k29 k29Var = this.c;
        if (!k29Var.g) {
            return;
        }
        w29 w29Var = this.b;
        TL_stars.TL_starGiftUnique themeGift = w29Var.getThemeGift();
        ArrayList<TLRPC.Reaction> pickedEmoji = w29Var.getPickedEmoji();
        TLRPC.TL_shareThemeGift tL_shareThemeGift2 = null;
        r6 = null;
        r6 = null;
        TL_stars.TL_inputSavedStarGiftChat tL_inputSavedStarGiftChat = null;
        tL_shareThemeGift2 = null;
        if (themeGift != null) {
            if (k29Var.e) {
                if (!TextUtils.isEmpty(themeGift.slug)) {
                    ?? tL_inputSavedStarGiftSlug = new TL_stars.TL_inputSavedStarGiftSlug();
                    tL_inputSavedStarGiftSlug.slug = themeGift.slug;
                    tL_inputSavedStarGiftChat = tL_inputSavedStarGiftSlug;
                }
            } else {
                long themeGiftSavedId = w29Var.getThemeGiftSavedId();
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
            int themeBackdropIndex = w29Var.getThemeBackdropIndex();
            if (themeBackdropIndex >= 0 && themeBackdropIndex != w29.G9) {
                z = true;
            }
            if (z) {
                if (ne0.h == null) {
                    b();
                    this.E = true;
                    return;
                }
            } else if (pickedEmoji.isEmpty()) {
                tL_shareThemeGift = new TLRPC.TL_shareThemeDefault();
            }
            ?? tL_shareThemeEmojiBackdrop = new TLRPC.TL_shareThemeEmojiBackdrop();
            if (z) {
                tL_shareThemeEmojiBackdrop.flags |= 1;
                tL_shareThemeEmojiBackdrop.backdrop_id = ne0.h[themeBackdropIndex];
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
        this.I = tL_shareThemeGift2;
        ?? obj = new Object();
        obj.a = tL_shareThemeGift2;
        h(this.a).put(k29Var.f, obj);
        k(this.I);
        this.w = tL_shareThemeGift;
        j29 j29Var = this.H;
        hm.r(j29Var);
        hm.d3(j29Var, 700L);
    }

    public final void k(TLRPC.ShareTheme shareTheme) {
        int i = this.a;
        ye7 t1 = ye7.t1(i);
        long j = this.c.f;
        if (j > 0) {
            TLRPC.UserFull Z1 = t1.Z1(j);
            if (Z1 != null) {
                Z1.share_theme = shareTheme;
                nh7.a0(i).l2(Z1, false);
                return;
            }
            return;
        }
        TLRPC.ChatFull O0 = t1.O0(-j);
        if (O0 != null) {
            O0.share_theme = shareTheme;
            nh7.a0(i).P1(O0, false);
        }
    }

    public final void l() {
        this.F = true;
        int i = this.a;
        op7.f(i).n(this, op7.k0);
        op7.f(i).n(this, op7.E0);
        op7.f(i).n(this, op7.T);
        hm.r(this.G);
        hm.r(this.H);
        o();
        if (this.n != 0) {
            ConnectionsManager.getInstance(i).cancelRequest(this.n, true);
            this.n = 0;
        }
    }

    public final void m() {
        this.s = SystemClock.elapsedRealtime();
        ye7 t1 = ye7.t1(this.a);
        nk7 nk7Var = new nk7(this, (byte) 22);
        if (t1.N4) {
            return;
        }
        TLRPC.TL_exportedContactToken tL_exportedContactToken = t1.O4;
        if (tL_exportedContactToken != null && tL_exportedContactToken.expires > System.currentTimeMillis() / 1000) {
            nk7Var.a(t1.O4);
            return;
        }
        t1.N4 = true;
        t1.getConnectionsManager().sendRequest(new TLRPC.TL_contacts_exportContactToken(), new ta7(t1, nk7Var, System.currentTimeMillis(), (byte) 8));
    }

    public final void n(boolean z, boolean z2) {
        int i = this.n;
        int i2 = this.a;
        if (i != 0) {
            ConnectionsManager.getInstance(i2).cancelRequest(this.n, true);
        }
        TLRPC.TL_contacts_exportNoPaidMessagesToken tL_contacts_exportNoPaidMessagesToken = new TLRPC.TL_contacts_exportNoPaidMessagesToken();
        tL_contacts_exportNoPaidMessagesToken.revoke = z;
        tL_contacts_exportNoPaidMessagesToken.temporary = z2;
        int sendRequestTyped = ConnectionsManager.getInstance(i2).sendRequestTyped(tL_contacts_exportNoPaidMessagesToken, new lc((byte) 0), new yf2(this, r6, z2, (byte) 2));
        this.n = sendRequestTyped;
        int[] iArr = {sendRequestTyped};
    }

    public final void o() {
        if (this.w != null) {
            TLRPC.TL_messages_setShareTheme tL_messages_setShareTheme = new TLRPC.TL_messages_setShareTheme();
            TLRPC.InputPeer e = e();
            tL_messages_setShareTheme.peer = e;
            tL_messages_setShareTheme.theme = this.w;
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
            k29 k29Var = this.c;
            l29 l29Var = (l29) h.get(k29Var.f);
            long j = k29Var.f;
            int i3 = this.a;
            int sendRequestTyped = ConnectionsManager.getInstance(i3).sendRequestTyped(tL_messages_setShareTheme, new lc((byte) 0), new nh(this, r7, l29Var, i3, j));
            this.x = sendRequestTyped;
            int[] iArr = {sendRequestTyped};
        }
    }

    public final void p() {
        TLRPC.TL_exportedNoPaidMessagesToken tL_exportedNoPaidMessagesToken;
        j29 j29Var = this.G;
        hm.r(j29Var);
        if (this.F) {
            return;
        }
        if (this.d == 1 && this.n == 0 && (this.f == null || SystemClock.elapsedRealtime() - this.h >= 30000 || ((tL_exportedNoPaidMessagesToken = this.f) != null && tL_exportedNoPaidMessagesToken.expires != 0 && ConnectionsManager.getInstance(this.a).getCurrentTime() >= this.f.expires - 5))) {
            n(false, true);
        }
        if (this.c.d && ((this.r == null || System.currentTimeMillis() / 1000 >= this.r.expires) && SystemClock.elapsedRealtime() - this.s >= 5000)) {
            m();
        }
        hm.d3(j29Var, 1000L);
    }

    public final void r() {
        long j;
        int i = this.a;
        TLRPC.GlobalPrivacySettings globalPrivacySettings = rw2.r(i).Y;
        if (globalPrivacySettings == null) {
            rw2.r(i).B();
            j = 0;
        } else {
            j = globalPrivacySettings.noncontact_peers_paid_stars;
        }
        w29 w29Var = this.b;
        w29Var.setFeeStars(j);
        if (j > 0 && !this.e) {
            this.e = true;
            if (!this.c.d && this.d == 0 && f().getBoolean("qrNoPaidPermanent", false)) {
                this.d = (byte) 2;
                w29Var.w0 = true;
                w29Var.x0 = false;
                w29Var.C0 = 1.0f;
                w29Var.E0 = 1.0f;
                w29Var.D0 = 1.0f;
                w29Var.G0 = true;
                w29Var.H0 = 1.0f;
                w29Var.B2 = null;
                w29Var.C2 = -1;
                w29Var.t1(false);
                w29Var.invalidate();
                TLRPC.TL_exportedNoPaidMessagesToken c = c();
                this.f = c;
                if (c != null) {
                    w29Var.setFreeLink(d(c));
                }
                n(false, false);
            }
        }
    }
}
