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
public final class hh2 extends zg0 {
    public static volatile wr3 s = new wr3("chatThemeQueue");
    public static final hh2[] w = new hh2[4];
    public final HashMap a;
    public ArrayList b;
    public volatile long c;
    public volatile long d;
    public final HashMap e;
    public final gh2 f;
    public final LongSparseArray h;
    public final HashMap n;
    public final HashMap r;

    public hh2(int i) {
        super(i);
        this.a = new HashMap();
        this.e = new HashMap();
        this.f = new Object();
        this.h = new LongSparseArray();
        this.n = new HashMap();
        this.r = new HashMap();
        i();
    }

    public static hh2 e(int i) {
        hh2 hh2Var;
        hh2[] hh2VarArr = w;
        hh2 hh2Var2 = hh2VarArr[i];
        if (hh2Var2 == null) {
            synchronized (hh2.class) {
                hh2Var = hh2VarArr[i];
                if (hh2Var == null) {
                    hh2Var = new hh2(i);
                    hh2VarArr[i] = hh2Var;
                }
            }
            return hh2Var;
        }
        return hh2Var2;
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
        new ImageReceiver(null).b0(gu5.b(uz6.e0(znc.t0).W(str)), "50_50", null, null, null, 0);
        sy3.k(str);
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
            tLMethod_messages_setChatWallPaper.peer = pk7.p1(pk7.u1(i2).Z1(Long.valueOf(j)));
            tLMethod_messages_setChatWallPaper.revert = z2;
            if (!z2) {
                TLRPC.UserFull a2 = getMessagesController().a2(j);
                if (a2 != null) {
                    a2.wallpaper = null;
                    a2.flags &= -16777217;
                    getMessagesStorage().p2(a2, false);
                }
                p(j, null);
                if (z) {
                    xw7.f(this.currentAccount).k(xw7.G0, Long.valueOf(j), a2);
                }
            }
        } else {
            long j2 = -j;
            tLMethod_messages_setChatWallPaper.peer = pk7.n1(pk7.u1(i2).M0(Long.valueOf(j2)));
            TLRPC.ChatFull N0 = getMessagesController().N0(j2);
            if (N0 != null) {
                N0.wallpaper = null;
                N0.flags2 &= -129;
                getMessagesStorage().S1(N0, false);
            }
            p(j, null);
            if (z) {
                xw7 f = xw7.f(this.currentAccount);
                Boolean bool = Boolean.FALSE;
                f.k(xw7.V, N0, 0, bool, bool);
            }
        }
        getConnectionsManager().sendRequest(tLMethod_messages_setChatWallPaper, new eh2((byte) 0));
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
                    arrayList.add(new e24(this.currentAccount, TLdeserialize));
                }
            } catch (Throwable th) {
                zf4.g(th, true);
            }
        }
        return arrayList;
    }

    public final TLRPC.WallPaper c(long j) {
        if (j >= 0) {
            TLRPC.UserFull a2 = getMessagesController().a2(j);
            if (a2 != null) {
                return a2.wallpaper;
            }
        } else {
            TLRPC.ChatFull N0 = getMessagesController().N0(-j);
            if (N0 != null) {
                return N0.wallpaper;
            }
        }
        SharedPreferences sharedPreferences = a.b.getSharedPreferences("chatthemeconfig_emoji", 0);
        String string = sharedPreferences.getString("chatWallpaper_" + this.currentAccount + "_" + j, null);
        if (string != null) {
            SerializedData serializedData = new SerializedData(Utilities.v(string));
            try {
                return TLRPC.WallPaper.TLdeserialize(serializedData, serializedData.readInt32(true), true);
            } catch (Throwable th) {
                zf4.g(th, true);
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
        if (hasFlag && (arrayList3.isEmpty() || !((e24) arrayList3.get(0)).a)) {
            e24 e24Var = new e24(this.currentAccount);
            e24Var.e = "❌";
            e24Var.c = w1c.d("❌");
            e24Var.d = TLRPC.ChatTheme.ofEmoticon("❌");
            e24Var.a = true;
            d24 d24Var = new d24();
            d24Var.a = e24.d(true);
            ArrayList arrayList4 = e24Var.f;
            arrayList4.add(d24Var);
            d24 d24Var2 = new d24();
            d24Var2.a = e24.d(false);
            arrayList4.add(d24Var2);
            arrayList3.add(0, e24Var);
        }
        int size = arrayList3.size();
        while (i2 < size) {
            Object obj = arrayList3.get(i2);
            i2++;
            ((e24) obj).k();
        }
        return arrayList3;
    }

    public final SharedPreferences f() {
        return xr1.o(new StringBuilder("chatthemeconfig_"), this.currentAccount, a.b, 0);
    }

    public final e24 g(w1c w1cVar) {
        if (w1cVar != null) {
            String str = w1cVar.b;
            if (!TextUtils.isEmpty(str)) {
                return (e24) this.e.get(str);
            }
            ArrayList arrayList = this.b;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                e24 e24Var = (e24) obj;
                if (w1cVar.equals(e24Var.c)) {
                    return e24Var;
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
            zf4.g(e2, true);
        }
        this.b = b();
        en7 messagesStorage = getMessagesStorage();
        int i = 0;
        ah2 ah2Var = new ah2(this, (byte) 0);
        messagesStorage.getClass();
        messagesStorage.J(new uf7(messagesStorage, ah2Var, (byte) 20));
        l("❌");
        if (!this.b.isEmpty()) {
            ArrayList arrayList = this.b;
            int size = arrayList.size();
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                l(((e24) obj).e);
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
            e24 e24Var = (e24) obj;
            if (e24Var.h(z ? 1 : 0) != 0) {
                TLRPC.WallPaper j = e24Var.j(z ? 1 : 0);
                if (j != null && j.document != null) {
                    if (j.pattern) {
                        z2 = w9d.b(mp5.c(u9d.b(j))).exists();
                    } else {
                        z2 = qhf.a(qhf.c(j.id)).exists();
                    }
                } else {
                    z2 = true;
                }
                if (!z2) {
                    e24Var.n(z ? 1 : 0, null);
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
            e24 e24Var = (e24) obj;
            long h = e24Var.h(z ? 1 : 0);
            if (h != 0 && !this.a.containsKey(Long.valueOf(h))) {
                e24Var.p(z ? 1 : 0, new bf1(this, (byte) 25));
            }
        }
    }

    public final void m(TL_update.TL_updatePeerWallpaper tL_updatePeerWallpaper) {
        if (tL_updatePeerWallpaper.peer instanceof TLRPC.TL_peerUser) {
            TLRPC.UserFull a2 = getMessagesController().a2(tL_updatePeerWallpaper.peer.user_id);
            if (a2 != null && !t(a2.wallpaper, tL_updatePeerWallpaper.wallpaper)) {
                long j = a2.id;
                if ((tL_updatePeerWallpaper.flags & 1) != 0) {
                    a2.wallpaper_overridden = tL_updatePeerWallpaper.wallpaper_overridden;
                    a2.wallpaper = tL_updatePeerWallpaper.wallpaper;
                    a2.flags |= 16777216;
                } else {
                    a2.wallpaper_overridden = false;
                    a2.wallpaper = null;
                    a2.flags &= -16777217;
                }
                getMessagesStorage().p2(a2, false);
                p(j, a2.wallpaper);
                bm.g3(new bh2(this, j, a2, (byte) 0));
                return;
            }
            return;
        }
        TLRPC.ChatFull N0 = getMessagesController().N0(-qi3.n(tL_updatePeerWallpaper.peer));
        if (N0 != null && !t(N0.wallpaper, tL_updatePeerWallpaper.wallpaper)) {
            long j2 = -N0.id;
            if ((tL_updatePeerWallpaper.flags & 1) != 0) {
                N0.wallpaper = tL_updatePeerWallpaper.wallpaper;
                N0.flags2 |= 128;
            } else {
                N0.wallpaper = null;
                N0.flags2 &= -129;
            }
            getMessagesStorage().S1(N0, false);
            p(j2, N0.wallpaper);
            bm.g3(new ch2(this, N0, (byte) 0));
        }
    }

    public final void n(TLRPC.ChatTheme chatTheme) {
        if (chatTheme instanceof TLRPC.TL_chatThemeUniqueGift) {
            TLRPC.TL_chatThemeUniqueGift tL_chatThemeUniqueGift = (TLRPC.TL_chatThemeUniqueGift) chatTheme;
            String str = tL_chatThemeUniqueGift.gift.slug;
            HashMap hashMap = this.e;
            if (!hashMap.containsKey(str)) {
                e24 e24Var = new e24(this.currentAccount, tL_chatThemeUniqueGift);
                e24Var.k();
                hashMap.put(tL_chatThemeUniqueGift.gift.slug, e24Var);
                en7 messagesStorage = getMessagesStorage();
                messagesStorage.getClass();
                messagesStorage.J(new im7(messagesStorage, Collections.singletonList(chatTheme), (byte) 0));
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
            wr3 wr3Var = s;
            Objects.requireNonNull(wr3Var);
            connectionsManager.sendRequestTyped(tLMethod_account_getChatThemes, new wg2(wr3Var, (byte) 0), new zg2(this, resultCallback, z, (byte) 0));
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

    public final void q(long r6, defpackage.w1c r8, org.telegram.tgnet.TLRPC.ChatTheme r9, boolean r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hh2.q(long, w1c, org.telegram.tgnet.TLRPC$ChatTheme, boolean):void");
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

    public final int s(long j, String str, j0c j0cVar, fc7 fc7Var, vc vcVar) {
        boolean z;
        TLRPC.ChatFull N0;
        TLRPC.UserFull userFull;
        String str2;
        TLMethod_messages_setChatWallPaper tLMethod_messages_setChatWallPaper = new TLMethod_messages_setChatWallPaper();
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        int i2 = this.currentAccount;
        if (i >= 0) {
            tLMethod_messages_setChatWallPaper.peer = pk7.p1(pk7.u1(i2).Z1(Long.valueOf(j)));
        } else {
            tLMethod_messages_setChatWallPaper.peer = pk7.n1(pk7.u1(i2).M0(Long.valueOf(-j)));
        }
        tLMethod_messages_setChatWallPaper.for_both = j0cVar.o;
        if (fc7Var != null && (fc7Var.k.action instanceof TLRPC.TL_messageActionSetChatWallPaper)) {
            tLMethod_messages_setChatWallPaper.flags |= 2;
            tLMethod_messages_setChatWallPaper.id = fc7Var.i1();
            int i3 = this.currentAccount;
            TLRPC.WallPaper wallPaper = null;
            if (i >= 0) {
                userFull = pk7.u1(i3).a2(j);
                N0 = null;
            } else {
                N0 = pk7.u1(i3).N0(-j);
                userFull = null;
            }
            TLRPC.TL_messageActionSetChatWallPaper tL_messageActionSetChatWallPaper = (TLRPC.TL_messageActionSetChatWallPaper) fc7Var.k.action;
            TLRPC.TL_wallPaper tL_wallPaper = new TLRPC.TL_wallPaper();
            TLRPC.WallPaper wallPaper2 = tL_messageActionSetChatWallPaper.wallpaper;
            tL_wallPaper.id = wallPaper2.id;
            tL_wallPaper.document = wallPaper2.document;
            TLRPC.TL_wallPaperSettings tL_wallPaperSettings = new TLRPC.TL_wallPaperSettings();
            tL_wallPaper.settings = tL_wallPaperSettings;
            tL_wallPaperSettings.intensity = (int) (j0cVar.k * 100.0f);
            tL_wallPaperSettings.motion = j0cVar.j;
            tL_wallPaperSettings.blur = j0cVar.i;
            tL_wallPaperSettings.background_color = j0cVar.d;
            tL_wallPaperSettings.second_background_color = j0cVar.e;
            tL_wallPaperSettings.third_background_color = j0cVar.f;
            tL_wallPaperSettings.fourth_background_color = j0cVar.g;
            tL_wallPaperSettings.rotation = j0cVar.h;
            tL_wallPaper.uploadingImage = str;
            if (userFull != null) {
                wallPaper = userFull.wallpaper;
            } else if (N0 != null) {
                wallPaper = N0.wallpaper;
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
            TLRPC.ChatFull chatFull = N0;
            tL_wallPaper2.access_hash = wallPaper3.access_hash;
            tL_wallPaper2.stripedThumb = wallPaper3.stripedThumb;
            tL_wallPaper2.settings = tL_wallPaper.settings;
            tL_wallPaper2.flags = i4 | 4;
            z = false;
            if (userFull != null) {
                userFull.wallpaper = tL_wallPaper2;
                userFull.flags |= 16777216;
                getMessagesStorage().p2(userFull, false);
                xw7.f(this.currentAccount).k(xw7.G0, Long.valueOf(j), userFull);
            } else if (chatFull != null) {
                chatFull.wallpaper = tL_wallPaper2;
                chatFull.flags2 |= 128;
                getMessagesStorage().S1(chatFull, false);
                xw7 f = xw7.f(this.currentAccount);
                Boolean bool = Boolean.FALSE;
                f.k(xw7.V, chatFull, 0, bool, bool);
            }
        } else {
            tLMethod_messages_setChatWallPaper.flags |= 1;
            tLMethod_messages_setChatWallPaper.wallpaper = pk7.t1(j0cVar);
            z = true;
        }
        tLMethod_messages_setChatWallPaper.flags |= 4;
        tLMethod_messages_setChatWallPaper.settings = pk7.f2(j0cVar);
        return ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod_messages_setChatWallPaper, new wt0(this, j, z, str, vcVar));
    }
}
