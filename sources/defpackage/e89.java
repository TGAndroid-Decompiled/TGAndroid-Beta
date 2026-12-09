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
public final class e89 implements zu7 {
    public static final LongSparseArray[] J = new LongSparseArray[4];
    public boolean E;
    public boolean F;
    public TLRPC.ShareTheme I;
    public final int a;
    public final o89 b;
    public final c89 c;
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
    public final b89 G = new Runnable(this) {
        public final e89 b;

        {
            this.b = this;
        }

        @Override
        public final void run() {
            byte b = r2;
            e89 e89Var = this.b;
            switch (b) {
                case 0:
                    e89Var.p();
                    return;
                default:
                    e89Var.o();
                    return;
            }
        }
    };
    public final b89 H = new Runnable(this) {
        public final e89 b;

        {
            this.b = this;
        }

        @Override
        public final void run() {
            byte b = r2;
            e89 e89Var = this.b;
            switch (b) {
                case 0:
                    e89Var.p();
                    return;
                default:
                    e89Var.o();
                    return;
            }
        }
    };

    public e89(int i, o89 o89Var, c89 c89Var) {
        this.a = i;
        this.b = o89Var;
        this.c = c89Var;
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
            mf4.g(e, true);
            return null;
        }
    }

    public final void a(TLRPC.ShareTheme shareTheme) {
        ArrayList<TLRPC.Reaction> arrayList;
        float f;
        this.I = shareTheme;
        boolean z = shareTheme instanceof TLRPC.TL_shareThemeGift;
        boolean z2 = false;
        o89 o89Var = this.b;
        if (z) {
            TL_stars.StarGift starGift = ((TLRPC.TL_shareThemeGift) shareTheme).stargift;
            if (starGift instanceof TL_stars.TL_starGiftUnique) {
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) starGift;
                ArrayList arrayList2 = o89Var.w1;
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
                l89 l89Var = o89Var.G;
                if (l89Var.a == 2 && l89Var.q == i) {
                    return;
                }
                o89Var.g2 = true;
                o89Var.J.clear();
                Runnable runnable = o89Var.f2;
                if (runnable != null) {
                    runnable.run();
                }
                o89Var.M7 = i;
                if (o89Var.h2) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                o89Var.O7 = f;
                o89Var.P7 = 1.0f;
                o89Var.I0(o89Var.getWidth() / 2.0f, (o89Var.l() / 2.0f) + o89Var.m(), i);
                o89Var.g2 = false;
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
            o89Var.e(i3, arrayList, z2);
            return;
        }
        o89Var.d(o89.G9);
    }

    public final void b() {
        this.w = null;
        bm.r(this.H);
        int i = this.a;
        LongSparseArray h = h(i);
        long j = this.c.f;
        d89 d89Var = (d89) h.get(j);
        if (d89Var != null && d89Var.b == 0) {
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
        c89 c89Var = this.c;
        String str = c89Var.a;
        if (TextUtils.isEmpty(tL_exportedNoPaidMessagesToken.url) && str != null && !c89Var.d) {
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
        if (i == dv7.m0) {
            r();
        } else if (i == dv7.G0) {
            if (((Long) objArr[0]).longValue() == j) {
                i(((TLRPC.UserFull) objArr[1]).share_theme);
            }
        } else if (i == dv7.V && (chatFull = (TLRPC.ChatFull) objArr[0]) != null && (-chatFull.id) == j) {
            i(chatFull.share_theme);
        }
    }

    public final TLRPC.InputPeer e() {
        c89 c89Var = this.c;
        if (c89Var.e) {
            return new TLRPC.TL_inputPeerSelf();
        }
        TLRPC.InputPeer j1 = xi7.s1(this.a).j1(c89Var.f);
        if (j1 instanceof TLRPC.TL_inputPeerEmpty) {
            return null;
        }
        return j1;
    }

    public final SharedPreferences f() {
        return xi7.s1(this.a).a4;
    }

    public final void g() {
        int i = this.a;
        xi7 s1 = xi7.s1(i);
        long j = this.c.f;
        if (j > 0) {
            TLRPC.User X1 = s1.X1(Long.valueOf(j));
            if (X1 != null) {
                dv7.f(i).b(this, dv7.G0);
                s1.o3(0, X1, true);
                return;
            }
            return;
        }
        TLRPC.Chat M0 = s1.M0(Long.valueOf(-j));
        if (M0 == null) {
            return;
        }
        dv7.f(i).b(this, dv7.V);
        ml7.a0(i).F0(M0.id, we2.T(M0), null, true, false, 0);
    }

    public final void i(TLRPC.ShareTheme shareTheme) {
        long j = this.c.f;
        if (!this.F) {
            if (shareTheme == null) {
                shareTheme = new TLRPC.TL_shareThemeDefault();
            }
            int i = this.a;
            d89 d89Var = (d89) h(i).get(j);
            if (d89Var != null) {
                TLRPC.ShareTheme shareTheme2 = d89Var.a;
                byte[] q = q(shareTheme);
                byte[] q2 = q(shareTheme2);
                if (q != null && Arrays.equals(q, q2)) {
                    h(i).remove(j);
                } else if (d89Var.b != 0 && SystemClock.elapsedRealtime() - d89Var.b >= 10000) {
                    h(i).remove(j);
                } else {
                    k(d89Var.a);
                    return;
                }
            }
            if (!this.y) {
                TLRPC.ShareTheme shareTheme3 = this.I;
                if (shareTheme3 == null) {
                    o89 o89Var = this.b;
                    o89Var.setInstantTheme(true);
                    a(shareTheme);
                    o89Var.setInstantTheme(false);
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
        c89 c89Var = this.c;
        if (!c89Var.g) {
            return;
        }
        o89 o89Var = this.b;
        TL_stars.TL_starGiftUnique themeGift = o89Var.getThemeGift();
        ArrayList<TLRPC.Reaction> pickedEmoji = o89Var.getPickedEmoji();
        TLRPC.TL_shareThemeGift tL_shareThemeGift2 = null;
        r6 = null;
        r6 = null;
        TL_stars.TL_inputSavedStarGiftChat tL_inputSavedStarGiftChat = null;
        tL_shareThemeGift2 = null;
        if (themeGift != null) {
            if (c89Var.e) {
                if (!TextUtils.isEmpty(themeGift.slug)) {
                    ?? tL_inputSavedStarGiftSlug = new TL_stars.TL_inputSavedStarGiftSlug();
                    tL_inputSavedStarGiftSlug.slug = themeGift.slug;
                    tL_inputSavedStarGiftChat = tL_inputSavedStarGiftSlug;
                }
            } else {
                long themeGiftSavedId = o89Var.getThemeGiftSavedId();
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
            int themeBackdropIndex = o89Var.getThemeBackdropIndex();
            if (themeBackdropIndex >= 0 && themeBackdropIndex != o89.G9) {
                z = true;
            }
            if (z) {
                if (ve0.h == null) {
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
                tL_shareThemeEmojiBackdrop.backdrop_id = ve0.h[themeBackdropIndex];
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
        h(this.a).put(c89Var.f, obj);
        k(this.I);
        this.w = tL_shareThemeGift;
        b89 b89Var = this.H;
        bm.r(b89Var);
        bm.g3(b89Var, 700L);
    }

    public final void k(TLRPC.ShareTheme shareTheme) {
        int i = this.a;
        xi7 s1 = xi7.s1(i);
        long j = this.c.f;
        if (j > 0) {
            TLRPC.UserFull Y1 = s1.Y1(j);
            if (Y1 != null) {
                Y1.share_theme = shareTheme;
                ml7.a0(i).m2(Y1, false);
                return;
            }
            return;
        }
        TLRPC.ChatFull N0 = s1.N0(-j);
        if (N0 != null) {
            N0.share_theme = shareTheme;
            ml7.a0(i).Q1(N0, false);
        }
    }

    public final void l() {
        this.F = true;
        int i = this.a;
        dv7.f(i).n(this, dv7.m0);
        dv7.f(i).n(this, dv7.G0);
        dv7.f(i).n(this, dv7.V);
        bm.r(this.G);
        bm.r(this.H);
        o();
        if (this.n != 0) {
            ConnectionsManager.getInstance(i).cancelRequest(this.n, true);
            this.n = 0;
        }
    }

    public final void m() {
        this.s = SystemClock.elapsedRealtime();
        xi7 s1 = xi7.s1(this.a);
        io7 io7Var = new io7(this, (byte) 21);
        if (s1.Q4) {
            return;
        }
        TLRPC.TL_exportedContactToken tL_exportedContactToken = s1.R4;
        if (tL_exportedContactToken != null && tL_exportedContactToken.expires > System.currentTimeMillis() / 1000) {
            io7Var.a(s1.R4);
            return;
        }
        s1.Q4 = true;
        s1.getConnectionsManager().sendRequest(new TLRPC.TL_contacts_exportContactToken(), new pe7(s1, io7Var, System.currentTimeMillis(), (byte) 8));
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
        int sendRequestTyped = ConnectionsManager.getInstance(i2).sendRequestTyped(tL_contacts_exportNoPaidMessagesToken, new tc((byte) 0), new rg2(this, r6, z2, (byte) 2));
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
            c89 c89Var = this.c;
            d89 d89Var = (d89) h.get(c89Var.f);
            long j = c89Var.f;
            int i3 = this.a;
            int sendRequestTyped = ConnectionsManager.getInstance(i3).sendRequestTyped(tL_messages_setShareTheme, new tc((byte) 0), new hh(this, r7, d89Var, i3, j));
            this.x = sendRequestTyped;
            int[] iArr = {sendRequestTyped};
        }
    }

    public final void p() {
        TLRPC.TL_exportedNoPaidMessagesToken tL_exportedNoPaidMessagesToken;
        b89 b89Var = this.G;
        bm.r(b89Var);
        if (this.F) {
            return;
        }
        if (this.d == 1 && this.n == 0 && (this.f == null || SystemClock.elapsedRealtime() - this.h >= 30000 || ((tL_exportedNoPaidMessagesToken = this.f) != null && tL_exportedNoPaidMessagesToken.expires != 0 && ConnectionsManager.getInstance(this.a).getCurrentTime() >= this.f.expires - 5))) {
            n(false, true);
        }
        if (this.c.d && ((this.r == null || System.currentTimeMillis() / 1000 >= this.r.expires) && SystemClock.elapsedRealtime() - this.s >= 5000)) {
            m();
        }
        bm.g3(b89Var, 1000L);
    }

    public final void r() {
        long j;
        int i = this.a;
        TLRPC.GlobalPrivacySettings globalPrivacySettings = sx2.r(i).Y;
        if (globalPrivacySettings == null) {
            sx2.r(i).B();
            j = 0;
        } else {
            j = globalPrivacySettings.noncontact_peers_paid_stars;
        }
        o89 o89Var = this.b;
        o89Var.setFeeStars(j);
        if (j > 0 && !this.e) {
            this.e = true;
            if (!this.c.d && this.d == 0 && f().getBoolean("qrNoPaidPermanent", false)) {
                this.d = (byte) 2;
                o89Var.w0 = true;
                o89Var.x0 = false;
                o89Var.C0 = 1.0f;
                o89Var.E0 = 1.0f;
                o89Var.D0 = 1.0f;
                o89Var.G0 = true;
                o89Var.H0 = 1.0f;
                o89Var.B2 = null;
                o89Var.C2 = -1;
                o89Var.t1(false);
                o89Var.invalidate();
                TLRPC.TL_exportedNoPaidMessagesToken c = c();
                this.f = c;
                if (c != null) {
                    o89Var.setFreeLink(d(c));
                }
                n(false, false);
            }
        }
    }
}
