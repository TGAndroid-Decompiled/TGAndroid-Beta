package defpackage;

import android.content.SharedPreferences;
import android.text.TextUtils;
import android.util.LongSparseArray;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.ResultCallback;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_update;
import org.telegram.tlgen.TLMethod_account_getChatThemes;
import org.telegram.tlgen.TLMethod_messages_setChatWallPaper;
public final class oj2 extends li0 {
    public static volatile pv3 s = new pv3("chatThemeQueue");
    public static final oj2[] w = new oj2[4];
    public final HashMap a;
    public ArrayList b;
    public volatile long c;
    public volatile long d;
    public final HashMap e;
    public final nj2 f;
    public final LongSparseArray h;
    public final HashMap n;
    public final HashMap r;

    public oj2(int i) {
        super(i);
        this.a = new HashMap();
        this.e = new HashMap();
        this.f = new Object();
        this.h = new LongSparseArray();
        this.n = new HashMap();
        this.r = new HashMap();
        i();
    }

    public static oj2 e(int i) {
        oj2 oj2Var;
        oj2[] oj2VarArr = w;
        oj2 oj2Var2 = oj2VarArr[i];
        if (oj2Var2 == null) {
            synchronized (oj2.class) {
                oj2Var = oj2VarArr[i];
                if (oj2Var == null) {
                    oj2Var = new oj2(i);
                    oj2VarArr[i] = oj2Var;
                }
            }
            return oj2Var;
        }
        return oj2Var2;
    }

    public static String h(TLRPC.WallPaper wallPaper) {
        if (wallPaper != null) {
            TLRPC.WallPaperSettings wallPaperSettings = wallPaper.settings;
            if (wallPaperSettings != null && !TextUtils.isEmpty(wallPaperSettings.emoticon)) {
                return wallPaper.settings.emoticon;
            }
            return "";
        }
        return null;
    }

    public static void l(String str) {
        new ImageReceiver(null).c0(xz5.b(x57.e0(hwc.w0).W(str)), "50_50", null, null, null, 0);
        u24.k(str);
    }

    public static boolean t(TLRPC.WallPaper wallPaper, TLRPC.WallPaper wallPaper2) {
        if (wallPaper == null && wallPaper2 == null) {
            return true;
        }
        if ((wallPaper instanceof TLRPC.TL_wallPaper) && (wallPaper2 instanceof TLRPC.TL_wallPaper)) {
            if (wallPaper.id == wallPaper2.id) {
                return true;
            }
            return false;
        }
        if ((wallPaper instanceof TLRPC.TL_wallPaperNoFile) && (wallPaper2 instanceof TLRPC.TL_wallPaperNoFile)) {
            if (wallPaper.settings != null && wallPaper2.settings != null) {
                return TextUtils.equals(h(wallPaper), h(wallPaper2));
            }
            if (wallPaper.id == wallPaper2.id) {
                return true;
            }
        }
        return false;
    }

    public final void a(long j, boolean z, boolean z2) {
        TLMethod_messages_setChatWallPaper tLMethod_messages_setChatWallPaper = new TLMethod_messages_setChatWallPaper();
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        int i2 = this.currentAccount;
        if (i >= 0) {
            tLMethod_messages_setChatWallPaper.peer = pq7.q1(pq7.v1(i2).a2(Long.valueOf(j)));
            tLMethod_messages_setChatWallPaper.revert = z2;
            if (!z2) {
                TLRPC.UserFull b2 = getMessagesController().b2(j);
                if (b2 != null) {
                    b2.wallpaper = null;
                    b2.flags &= -16777217;
                    getMessagesStorage().p2(b2, false);
                }
                p(j, null);
                if (z) {
                    j38.f(this.currentAccount).k(j38.G0, Long.valueOf(j), b2);
                }
            }
        } else {
            long j2 = -j;
            tLMethod_messages_setChatWallPaper.peer = pq7.o1(pq7.v1(i2).N0(Long.valueOf(j2)));
            TLRPC.ChatFull O0 = getMessagesController().O0(j2);
            if (O0 != null) {
                O0.wallpaper = null;
                O0.flags2 &= -129;
                getMessagesStorage().S1(O0, false);
            }
            p(j, null);
            if (z) {
                j38 f = j38.f(this.currentAccount);
                Boolean bool = Boolean.FALSE;
                f.k(j38.V, O0, 0, bool, bool);
            }
        }
        getConnectionsManager().sendRequest(tLMethod_messages_setChatWallPaper, new lj2((byte) 0));
    }

    public final ArrayList b() {
        SharedPreferences f = f();
        int i = f.getInt("count", 0);
        ArrayList arrayList = new ArrayList(i);
        for (int i2 = 0; i2 < i; i2++) {
            SerializedData serializedData = new SerializedData(Utilities.v(f.getString("theme_" + i2, "")));
            try {
                TLRPC.TL_theme TLdeserialize = TLRPC.Theme.TLdeserialize(serializedData, serializedData.readInt32(true), true);
                if (TLdeserialize != null) {
                    arrayList.add(new h64(this.currentAccount, TLdeserialize));
                }
            } catch (Throwable th) {
                tk4.g(th, true);
            }
        }
        return arrayList;
    }

    public final TLRPC.WallPaper c(long j) {
        if (j >= 0) {
            TLRPC.UserFull b2 = getMessagesController().b2(j);
            if (b2 != null) {
                return b2.wallpaper;
            }
        } else {
            TLRPC.ChatFull O0 = getMessagesController().O0(-j);
            if (O0 != null) {
                return O0.wallpaper;
            }
        }
        SharedPreferences sharedPreferences = a.b.getSharedPreferences("chatthemeconfig_emoji", 0);
        String string = sharedPreferences.getString("chatWallpaper_" + this.currentAccount + "_" + j, null);
        if (string != null) {
            SerializedData serializedData = new SerializedData(Utilities.v(string));
            try {
                return TLRPC.WallPaper.TLdeserialize(serializedData, serializedData.readInt32(true), true);
            } catch (Throwable th) {
                tk4.g(th, true);
            }
        }
        return null;
    }

    public final ArrayList d(int i) {
        ArrayList arrayList;
        ArrayList arrayList2;
        boolean hasFlag = TLObject.hasFlag(i, 1);
        boolean hasFlag2 = TLObject.hasFlag(i, 2);
        boolean hasFlag3 = TLObject.hasFlag(i, 4);
        ArrayList arrayList3 = new ArrayList();
        if (hasFlag3 && (arrayList2 = (ArrayList) this.f.d) != null) {
            arrayList3.addAll(arrayList2);
        }
        if (hasFlag2 && (arrayList = this.b) != null) {
            arrayList3.addAll(arrayList);
        }
        int i2 = 0;
        if (hasFlag && (arrayList3.isEmpty() || !((h64) arrayList3.get(0)).a)) {
            h64 h64Var = new h64(this.currentAccount);
            h64Var.e = "❌";
            h64Var.c = s9c.d("❌");
            h64Var.d = TLRPC.ChatTheme.ofEmoticon("❌");
            h64Var.a = true;
            g64 g64Var = new g64();
            g64Var.a = h64.d(true);
            ArrayList arrayList4 = h64Var.f;
            arrayList4.add(g64Var);
            g64 g64Var2 = new g64();
            g64Var2.a = h64.d(false);
            arrayList4.add(g64Var2);
            arrayList3.add(0, h64Var);
        }
        int size = arrayList3.size();
        while (i2 < size) {
            Object obj = arrayList3.get(i2);
            i2++;
            ((h64) obj).l();
        }
        return arrayList3;
    }

    public final SharedPreferences f() {
        return ds1.l(new StringBuilder("chatthemeconfig_"), this.currentAccount, a.b, 0);
    }

    public final h64 g(s9c s9cVar) {
        if (s9cVar != null) {
            String str = s9cVar.b;
            if (!TextUtils.isEmpty(str)) {
                return (h64) this.e.get(str);
            }
            ArrayList arrayList = this.b;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                h64 h64Var = (h64) obj;
                if (s9cVar.equals(h64Var.c)) {
                    return h64Var;
                }
            }
            return null;
        }
        return null;
    }

    public final void i() {
        SharedPreferences f = f();
        this.c = 0L;
        this.d = 0L;
        long e = getUserConfig().e();
        if (e != 0 && f.getLong("userId", 0L) != e) {
            f.edit().clear().apply();
        }
        try {
            this.c = f.getLong("hash", 0L);
            this.d = f.getLong("lastReload", 0L);
        } catch (Exception e2) {
            tk4.g(e2, true);
        }
        this.b = b();
        et7 messagesStorage = getMessagesStorage();
        int i = 0;
        hj2 hj2Var = new hj2(this, (byte) 0);
        messagesStorage.getClass();
        messagesStorage.J(new fe7(messagesStorage, hj2Var, (byte) 29));
        l("❌");
        if (!this.b.isEmpty()) {
            ArrayList arrayList = this.b;
            int size = arrayList.size();
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                l(((h64) obj).e);
            }
        }
    }

    public final void j(boolean z) {
        boolean z2;
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            h64 h64Var = (h64) obj;
            if (h64Var.i(z ? 1 : 0) != 0) {
                TLRPC.WallPaper k = h64Var.k(z ? 1 : 0);
                if (k != null && k.document != null) {
                    if (k.pattern) {
                        z2 = mjd.b(av5.c(kjd.b(k))).exists();
                    } else {
                        z2 = srf.a(srf.c(k.id)).exists();
                    }
                } else {
                    z2 = true;
                }
                if (!z2) {
                    h64Var.o(z ? 1 : 0, null);
                }
            }
        }
    }

    public final void k(boolean z) {
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            h64 h64Var = (h64) obj;
            long i2 = h64Var.i(z ? 1 : 0);
            if (i2 != 0 && !this.a.containsKey(Long.valueOf(i2))) {
                h64Var.q(z ? 1 : 0, new af1(this, (byte) 26));
            }
        }
    }

    public final void m(TL_update.TL_updatePeerWallpaper tL_updatePeerWallpaper) {
        if (tL_updatePeerWallpaper.peer instanceof TLRPC.TL_peerUser) {
            TLRPC.UserFull b2 = getMessagesController().b2(tL_updatePeerWallpaper.peer.user_id);
            if (b2 != null && !t(b2.wallpaper, tL_updatePeerWallpaper.wallpaper)) {
                long j = b2.id;
                if ((tL_updatePeerWallpaper.flags & 1) != 0) {
                    b2.wallpaper_overridden = tL_updatePeerWallpaper.wallpaper_overridden;
                    b2.wallpaper = tL_updatePeerWallpaper.wallpaper;
                    b2.flags |= 16777216;
                } else {
                    b2.wallpaper_overridden = false;
                    b2.wallpaper = null;
                    b2.flags &= -16777217;
                }
                getMessagesStorage().p2(b2, false);
                p(j, b2.wallpaper);
                cn.g3(new ij2(this, j, b2, (byte) 0));
                return;
            }
            return;
        }
        TLRPC.ChatFull O0 = getMessagesController().O0(-km3.n(tL_updatePeerWallpaper.peer));
        if (O0 != null && !t(O0.wallpaper, tL_updatePeerWallpaper.wallpaper)) {
            long j2 = -O0.id;
            if ((tL_updatePeerWallpaper.flags & 1) != 0) {
                O0.wallpaper = tL_updatePeerWallpaper.wallpaper;
                O0.flags2 |= 128;
            } else {
                O0.wallpaper = null;
                O0.flags2 &= -129;
            }
            getMessagesStorage().S1(O0, false);
            p(j2, O0.wallpaper);
            cn.g3(new jj2(this, O0, (byte) 0));
        }
    }

    public final void n(TLRPC.ChatTheme chatTheme) {
        if (chatTheme instanceof TLRPC.TL_chatThemeUniqueGift) {
            TLRPC.TL_chatThemeUniqueGift tL_chatThemeUniqueGift = (TLRPC.TL_chatThemeUniqueGift) chatTheme;
            String str = tL_chatThemeUniqueGift.gift.slug;
            HashMap hashMap = this.e;
            if (!hashMap.containsKey(str)) {
                h64 h64Var = new h64(this.currentAccount, tL_chatThemeUniqueGift);
                h64Var.l();
                hashMap.put(tL_chatThemeUniqueGift.gift.slug, h64Var);
                et7 messagesStorage = getMessagesStorage();
                messagesStorage.getClass();
                messagesStorage.J(new ar7(messagesStorage, Collections.singletonList(chatTheme), (byte) 9));
            }
        }
    }

    public final void o(ResultCallback resultCallback, boolean z) {
        boolean z2;
        if (this.c == 0 || this.d == 0) {
            i();
        }
        if (System.currentTimeMillis() - this.d > 7200000) {
            z2 = true;
        } else {
            z2 = false;
        }
        ArrayList arrayList = this.b;
        if (arrayList == null || arrayList.isEmpty() || z2) {
            TLMethod_account_getChatThemes tLMethod_account_getChatThemes = new TLMethod_account_getChatThemes();
            tLMethod_account_getChatThemes.hash = this.c;
            ConnectionsManager connectionsManager = getConnectionsManager();
            pv3 pv3Var = s;
            Objects.requireNonNull(pv3Var);
            connectionsManager.sendRequestTyped(tLMethod_account_getChatThemes, new dj2(pv3Var, (byte) 0), new gj2(this, resultCallback, z, (byte) 0));
        }
        ArrayList arrayList2 = this.b;
        if (arrayList2 != null && !arrayList2.isEmpty()) {
            resultCallback.onComplete(d((z ? 1 : 0) | 2));
        }
    }

    public final void p(long j, TLRPC.WallPaper wallPaper) {
        if (wallPaper != null) {
            if (wallPaper.document == null) {
                return;
            }
            SerializedData serializedData = new SerializedData(wallPaper.getObjectSize());
            wallPaper.serializeToStream(serializedData);
            String f = Utilities.f(serializedData.toByteArray());
            SharedPreferences.Editor edit = a.b.getSharedPreferences("chatthemeconfig_emoji", 0).edit();
            edit.putString("chatWallpaper_" + this.currentAccount + "_" + j, f).apply();
            return;
        }
        SharedPreferences.Editor edit2 = a.b.getSharedPreferences("chatthemeconfig_emoji", 0).edit();
        edit2.remove("chatWallpaper_" + this.currentAccount + "_" + j).apply();
    }

    public final void q(long r6, defpackage.s9c r8, org.telegram.tgnet.TLRPC.ChatTheme r9, boolean r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.oj2.q(long, s9c, org.telegram.tgnet.TLRPC$ChatTheme, boolean):void");
    }

    public final void r(long j, String str) {
        boolean isEmpty = TextUtils.isEmpty(str);
        HashMap hashMap = this.r;
        HashMap hashMap2 = this.n;
        if (isEmpty) {
            String str2 = (String) hashMap2.remove(Long.valueOf(j));
            if (str2 != null) {
                hashMap.remove(str2);
            }
        } else if (j == 0) {
            Long l = (Long) hashMap.remove(str);
            if (l != null) {
                hashMap2.remove(l);
            }
        } else {
            String str3 = (String) hashMap2.put(Long.valueOf(j), str);
            Long l2 = (Long) hashMap.put(str, Long.valueOf(j));
            if (str3 != null && !TextUtils.equals(str, str3)) {
                hashMap.remove(str3);
            }
            if (l2 != null && l2.longValue() != j) {
                hashMap2.remove(l2);
            }
        }
    }

    public final int s(long j, String str, g8c g8cVar, fi7 fi7Var, wd wdVar) {
        boolean z;
        TLRPC.ChatFull O0;
        TLRPC.UserFull userFull;
        String str2;
        TLMethod_messages_setChatWallPaper tLMethod_messages_setChatWallPaper = new TLMethod_messages_setChatWallPaper();
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        int i2 = this.currentAccount;
        if (i >= 0) {
            tLMethod_messages_setChatWallPaper.peer = pq7.q1(pq7.v1(i2).a2(Long.valueOf(j)));
        } else {
            tLMethod_messages_setChatWallPaper.peer = pq7.o1(pq7.v1(i2).N0(Long.valueOf(-j)));
        }
        tLMethod_messages_setChatWallPaper.for_both = g8cVar.o;
        if (fi7Var != null && (fi7Var.k.action instanceof TLRPC.TL_messageActionSetChatWallPaper)) {
            tLMethod_messages_setChatWallPaper.flags |= 2;
            tLMethod_messages_setChatWallPaper.id = fi7Var.i1();
            int i3 = this.currentAccount;
            TLRPC.WallPaper wallPaper = null;
            if (i >= 0) {
                userFull = pq7.v1(i3).b2(j);
                O0 = null;
            } else {
                O0 = pq7.v1(i3).O0(-j);
                userFull = null;
            }
            TLRPC.TL_messageActionSetChatWallPaper tL_messageActionSetChatWallPaper = (TLRPC.TL_messageActionSetChatWallPaper) fi7Var.k.action;
            TLRPC.TL_wallPaper tL_wallPaper = new TLRPC.TL_wallPaper();
            TLRPC.WallPaper wallPaper2 = tL_messageActionSetChatWallPaper.wallpaper;
            tL_wallPaper.id = wallPaper2.id;
            tL_wallPaper.document = wallPaper2.document;
            TLRPC.TL_wallPaperSettings tL_wallPaperSettings = new TLRPC.TL_wallPaperSettings();
            tL_wallPaper.settings = tL_wallPaperSettings;
            tL_wallPaperSettings.intensity = (int) (g8cVar.k * 100.0f);
            tL_wallPaperSettings.motion = g8cVar.j;
            tL_wallPaperSettings.blur = g8cVar.i;
            tL_wallPaperSettings.background_color = g8cVar.d;
            tL_wallPaperSettings.second_background_color = g8cVar.e;
            tL_wallPaperSettings.third_background_color = g8cVar.f;
            tL_wallPaperSettings.fourth_background_color = g8cVar.g;
            tL_wallPaperSettings.rotation = g8cVar.h;
            tL_wallPaper.uploadingImage = str;
            if (userFull != null) {
                wallPaper = userFull.wallpaper;
            } else if (O0 != null) {
                wallPaper = O0.wallpaper;
            }
            if (wallPaper != null && (str2 = wallPaper.uploadingImage) != null && str2.equals(str)) {
                tL_wallPaper.stripedThumb = wallPaper.stripedThumb;
            }
            tL_wallPaper.settings.flags |= 121;
            TLRPC.TL_wallPaper tL_wallPaper2 = new TLRPC.TL_wallPaper();
            TLRPC.WallPaper wallPaper3 = tL_messageActionSetChatWallPaper.wallpaper;
            tL_wallPaper2.pattern = wallPaper3.pattern;
            tL_wallPaper2.id = wallPaper3.id;
            tL_wallPaper2.document = wallPaper3.document;
            int i4 = wallPaper3.flags;
            tL_wallPaper2.creator = wallPaper3.creator;
            tL_wallPaper2.dark = wallPaper3.dark;
            tL_wallPaper2.isDefault = wallPaper3.isDefault;
            tL_wallPaper2.slug = wallPaper3.slug;
            TLRPC.ChatFull chatFull = O0;
            tL_wallPaper2.access_hash = wallPaper3.access_hash;
            tL_wallPaper2.stripedThumb = wallPaper3.stripedThumb;
            tL_wallPaper2.settings = tL_wallPaper.settings;
            tL_wallPaper2.flags = i4 | 4;
            z = false;
            if (userFull != null) {
                userFull.wallpaper = tL_wallPaper2;
                userFull.flags |= 16777216;
                getMessagesStorage().p2(userFull, false);
                j38.f(this.currentAccount).k(j38.G0, Long.valueOf(j), userFull);
            } else if (chatFull != null) {
                chatFull.wallpaper = tL_wallPaper2;
                chatFull.flags2 |= 128;
                getMessagesStorage().S1(chatFull, false);
                j38 f = j38.f(this.currentAccount);
                Boolean bool = Boolean.FALSE;
                f.k(j38.V, chatFull, 0, bool, bool);
            }
        } else {
            tLMethod_messages_setChatWallPaper.flags |= 1;
            tLMethod_messages_setChatWallPaper.wallpaper = pq7.u1(g8cVar);
            z = true;
        }
        tLMethod_messages_setChatWallPaper.flags |= 4;
        tLMethod_messages_setChatWallPaper.settings = pq7.g2(g8cVar);
        return ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod_messages_setChatWallPaper, new ov0(this, j, z, str, wdVar));
    }
}
