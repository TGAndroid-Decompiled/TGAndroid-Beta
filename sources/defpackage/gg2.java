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
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_update;
public final class gg2 extends rg0 {
    public static volatile aq3 s = new aq3("chatThemeQueue");
    public static final gg2[] w = new gg2[4];
    public final HashMap a;
    public ArrayList b;
    public volatile long c;
    public volatile long d;
    public final HashMap e;
    public final fg2 f;
    public final LongSparseArray h;
    public final HashMap n;
    public final HashMap r;

    public gg2(int i) {
        super(i);
        this.a = new HashMap();
        this.e = new HashMap();
        this.f = new Object();
        this.h = new LongSparseArray();
        this.n = new HashMap();
        this.r = new HashMap();
        i();
    }

    public static gg2 e(int i) {
        gg2 gg2Var;
        gg2[] gg2VarArr = w;
        gg2 gg2Var2 = gg2VarArr[i];
        if (gg2Var2 == null) {
            synchronized (gg2.class) {
                gg2Var = gg2VarArr[i];
                if (gg2Var == null) {
                    gg2Var = new gg2(i);
                    gg2VarArr[i] = gg2Var;
                }
            }
            return gg2Var;
        }
        return gg2Var2;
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
        new ImageReceiver(null).d0(ep5.b(iu6.d0(aec.t0).V(str)), "50_50", null, null, null, 0);
        uw3.k(str);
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
        TLRPC.TL_messages_setChatWallPaper tL_messages_setChatWallPaper = new TLRPC.TL_messages_setChatWallPaper();
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        int i2 = this.currentAccount;
        if (i >= 0) {
            tL_messages_setChatWallPaper.peer = ye7.o1(ye7.t1(i2).Y1(Long.valueOf(j)));
            tL_messages_setChatWallPaper.revert = z2;
            if (!z2) {
                TLRPC.UserFull Z1 = getMessagesController().Z1(j);
                if (Z1 != null) {
                    Z1.wallpaper = null;
                    Z1.flags &= -16777217;
                    getMessagesStorage().l2(Z1, false);
                }
                p(j, null);
                if (z) {
                    op7.f(this.currentAccount).k(op7.E0, Long.valueOf(j), Z1);
                }
            }
        } else {
            long j2 = -j;
            tL_messages_setChatWallPaper.peer = ye7.m1(ye7.t1(i2).N0(Long.valueOf(j2)));
            TLRPC.ChatFull O0 = getMessagesController().O0(j2);
            if (O0 != null) {
                O0.wallpaper = null;
                O0.flags2 &= -129;
                getMessagesStorage().P1(O0, false);
            }
            p(j, null);
            if (z) {
                op7 f = op7.f(this.currentAccount);
                Boolean bool = Boolean.FALSE;
                f.k(op7.T, O0, 0, bool, bool);
            }
        }
        getConnectionsManager().sendRequest(tL_messages_setChatWallPaper, new dg2((byte) 0));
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
                    arrayList.add(new j04(this.currentAccount, TLdeserialize));
                }
            } catch (Throwable th) {
                fd4.g(th, true);
            }
        }
        return arrayList;
    }

    public final TLRPC.WallPaper c(long j) {
        if (j >= 0) {
            TLRPC.UserFull Z1 = getMessagesController().Z1(j);
            if (Z1 != null) {
                return Z1.wallpaper;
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
                fd4.g(th, true);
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
        if (hasFlag && (arrayList3.isEmpty() || !((j04) arrayList3.get(0)).a)) {
            j04 j04Var = new j04(this.currentAccount);
            j04Var.e = "❌";
            j04Var.c = fsb.d("❌");
            j04Var.d = TLRPC.ChatTheme.ofEmoticon("❌");
            j04Var.a = true;
            i04 i04Var = new i04();
            i04Var.a = j04.d(true);
            ArrayList arrayList4 = j04Var.f;
            arrayList4.add(i04Var);
            i04 i04Var2 = new i04();
            i04Var2.a = j04.d(false);
            arrayList4.add(i04Var2);
            arrayList3.add(0, j04Var);
        }
        int size = arrayList3.size();
        while (i2 < size) {
            Object obj = arrayList3.get(i2);
            i2++;
            ((j04) obj).k();
        }
        return arrayList3;
    }

    public final SharedPreferences f() {
        return bq1.k(new StringBuilder("chatthemeconfig_"), this.currentAccount, a.b, 0);
    }

    public final j04 g(fsb fsbVar) {
        if (fsbVar != null) {
            String str = fsbVar.b;
            if (!TextUtils.isEmpty(str)) {
                return (j04) this.e.get(str);
            }
            ArrayList arrayList = this.b;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                j04 j04Var = (j04) obj;
                if (fsbVar.equals(j04Var.c)) {
                    return j04Var;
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
        try {
            this.c = f.getLong("hash", 0L);
            this.d = f.getLong("lastReload", 0L);
        } catch (Exception e) {
            fd4.g(e, true);
        }
        this.b = b();
        nh7 messagesStorage = getMessagesStorage();
        int i = 0;
        zf2 zf2Var = new zf2(this, (byte) 0);
        messagesStorage.getClass();
        messagesStorage.J(new sa7(messagesStorage, zf2Var, (byte) 14));
        l("❌");
        if (!this.b.isEmpty()) {
            ArrayList arrayList = this.b;
            int size = arrayList.size();
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                l(((j04) obj).e);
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
            j04 j04Var = (j04) obj;
            if (j04Var.h(z ? 1 : 0) != 0) {
                TLRPC.WallPaper j = j04Var.j(z ? 1 : 0);
                if (j != null && j.document != null) {
                    if (j.pattern) {
                        z2 = syc.b(jk5.c(qyc.b(j))).exists();
                    } else {
                        z2 = g6f.a(g6f.c(j.id)).exists();
                    }
                } else {
                    z2 = true;
                }
                if (!z2) {
                    j04Var.n(z ? 1 : 0, null);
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
            j04 j04Var = (j04) obj;
            long h = j04Var.h(z ? 1 : 0);
            if (h != 0 && !this.a.containsKey(Long.valueOf(h))) {
                j04Var.p(z ? 1 : 0, new yc1(this, (byte) 27));
            }
        }
    }

    public final void m(TL_update.TL_updatePeerWallpaper tL_updatePeerWallpaper) {
        if (tL_updatePeerWallpaper.peer instanceof TLRPC.TL_peerUser) {
            TLRPC.UserFull Z1 = getMessagesController().Z1(tL_updatePeerWallpaper.peer.user_id);
            if (Z1 != null && !t(Z1.wallpaper, tL_updatePeerWallpaper.wallpaper)) {
                long j = Z1.id;
                if ((tL_updatePeerWallpaper.flags & 1) != 0) {
                    Z1.wallpaper_overridden = tL_updatePeerWallpaper.wallpaper_overridden;
                    Z1.wallpaper = tL_updatePeerWallpaper.wallpaper;
                    Z1.flags |= 16777216;
                } else {
                    Z1.wallpaper_overridden = false;
                    Z1.wallpaper = null;
                    Z1.flags &= -16777217;
                }
                getMessagesStorage().l2(Z1, false);
                p(j, Z1.wallpaper);
                hm.c3(new ag2(this, j, Z1, (byte) 0));
                return;
            }
            return;
        }
        TLRPC.ChatFull O0 = getMessagesController().O0(-fh3.n(tL_updatePeerWallpaper.peer));
        if (O0 != null && !t(O0.wallpaper, tL_updatePeerWallpaper.wallpaper)) {
            long j2 = -O0.id;
            if ((tL_updatePeerWallpaper.flags & 1) != 0) {
                O0.wallpaper = tL_updatePeerWallpaper.wallpaper;
                O0.flags2 |= 128;
            } else {
                O0.wallpaper = null;
                O0.flags2 &= -129;
            }
            getMessagesStorage().P1(O0, false);
            p(j2, O0.wallpaper);
            hm.c3(new bg2(this, O0, (byte) 0));
        }
    }

    public final void n(TLRPC.ChatTheme chatTheme) {
        if (chatTheme instanceof TLRPC.TL_chatThemeUniqueGift) {
            TLRPC.TL_chatThemeUniqueGift tL_chatThemeUniqueGift = (TLRPC.TL_chatThemeUniqueGift) chatTheme;
            String str = tL_chatThemeUniqueGift.gift.slug;
            HashMap hashMap = this.e;
            if (!hashMap.containsKey(str)) {
                j04 j04Var = new j04(this.currentAccount, tL_chatThemeUniqueGift);
                j04Var.k();
                hashMap.put(tL_chatThemeUniqueGift.gift.slug, j04Var);
                nh7 messagesStorage = getMessagesStorage();
                messagesStorage.getClass();
                messagesStorage.J(new sa7(messagesStorage, Collections.singletonList(chatTheme), (byte) 22));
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
            TL_account.getChatThemes getchatthemes = new TL_account.getChatThemes();
            getchatthemes.hash = this.c;
            ConnectionsManager connectionsManager = getConnectionsManager();
            aq3 aq3Var = s;
            Objects.requireNonNull(aq3Var);
            connectionsManager.sendRequestTyped(getchatthemes, new vf2(aq3Var, (byte) 0), new yf2(this, resultCallback, z, (byte) 0));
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

    public final void q(long r6, defpackage.fsb r8, org.telegram.tgnet.TLRPC.ChatTheme r9, boolean r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gg2.q(long, fsb, org.telegram.tgnet.TLRPC$ChatTheme, boolean):void");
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

    public final int s(long j, String str, vqb vqbVar, s67 s67Var, kd kdVar) {
        boolean z;
        TLRPC.ChatFull O0;
        TLRPC.UserFull userFull;
        String str2;
        TLRPC.TL_messages_setChatWallPaper tL_messages_setChatWallPaper = new TLRPC.TL_messages_setChatWallPaper();
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        int i2 = this.currentAccount;
        if (i >= 0) {
            tL_messages_setChatWallPaper.peer = ye7.o1(ye7.t1(i2).Y1(Long.valueOf(j)));
        } else {
            tL_messages_setChatWallPaper.peer = ye7.m1(ye7.t1(i2).N0(Long.valueOf(-j)));
        }
        tL_messages_setChatWallPaper.for_both = vqbVar.o;
        if (s67Var != null && (s67Var.k.action instanceof TLRPC.TL_messageActionSetChatWallPaper)) {
            tL_messages_setChatWallPaper.flags |= 2;
            tL_messages_setChatWallPaper.id = s67Var.e1();
            int i3 = this.currentAccount;
            TLRPC.WallPaper wallPaper = null;
            if (i >= 0) {
                userFull = ye7.t1(i3).Z1(j);
                O0 = null;
            } else {
                O0 = ye7.t1(i3).O0(-j);
                userFull = null;
            }
            TLRPC.TL_messageActionSetChatWallPaper tL_messageActionSetChatWallPaper = (TLRPC.TL_messageActionSetChatWallPaper) s67Var.k.action;
            TLRPC.TL_wallPaper tL_wallPaper = new TLRPC.TL_wallPaper();
            TLRPC.WallPaper wallPaper2 = tL_messageActionSetChatWallPaper.wallpaper;
            tL_wallPaper.id = wallPaper2.id;
            tL_wallPaper.document = wallPaper2.document;
            TLRPC.TL_wallPaperSettings tL_wallPaperSettings = new TLRPC.TL_wallPaperSettings();
            tL_wallPaper.settings = tL_wallPaperSettings;
            tL_wallPaperSettings.intensity = (int) (vqbVar.k * 100.0f);
            tL_wallPaperSettings.motion = vqbVar.j;
            tL_wallPaperSettings.blur = vqbVar.i;
            tL_wallPaperSettings.background_color = vqbVar.d;
            tL_wallPaperSettings.second_background_color = vqbVar.e;
            tL_wallPaperSettings.third_background_color = vqbVar.f;
            tL_wallPaperSettings.fourth_background_color = vqbVar.g;
            tL_wallPaperSettings.rotation = vqbVar.h;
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
                getMessagesStorage().l2(userFull, false);
                op7.f(this.currentAccount).k(op7.E0, Long.valueOf(j), userFull);
            } else if (chatFull != null) {
                chatFull.wallpaper = tL_wallPaper2;
                chatFull.flags2 |= 128;
                getMessagesStorage().P1(chatFull, false);
                op7 f = op7.f(this.currentAccount);
                Boolean bool = Boolean.FALSE;
                f.k(op7.T, chatFull, 0, bool, bool);
            }
        } else {
            tL_messages_setChatWallPaper.flags |= 1;
            tL_messages_setChatWallPaper.wallpaper = ye7.s1(vqbVar);
            z = true;
        }
        tL_messages_setChatWallPaper.flags |= 4;
        tL_messages_setChatWallPaper.settings = ye7.e2(vqbVar);
        return ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_messages_setChatWallPaper, new st0(this, j, z, str, kdVar));
    }
}
