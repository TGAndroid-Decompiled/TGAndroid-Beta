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
public final class dg2 extends bg0 {
    public static volatile zp3 s = new zp3("chatThemeQueue");
    public static final dg2[] w = new dg2[4];
    public final HashMap a;
    public ArrayList b;
    public volatile long c;
    public volatile long d;
    public final HashMap e;
    public final cg2 f;
    public final LongSparseArray h;
    public final HashMap n;
    public final HashMap r;

    public dg2(int i) {
        super(i);
        this.a = new HashMap();
        this.e = new HashMap();
        this.f = new Object();
        this.h = new LongSparseArray();
        this.n = new HashMap();
        this.r = new HashMap();
        i();
    }

    public static dg2 e(int i) {
        dg2 dg2Var;
        dg2[] dg2VarArr = w;
        dg2 dg2Var2 = dg2VarArr[i];
        if (dg2Var2 == null) {
            synchronized (dg2.class) {
                dg2Var = dg2VarArr[i];
                if (dg2Var == null) {
                    dg2Var = new dg2(i);
                    dg2VarArr[i] = dg2Var;
                }
            }
            return dg2Var;
        }
        return dg2Var2;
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
        new ImageReceiver(null).d0(iq5.b(nv6.d0(yfc.t0).V(str)), "50_50", null, null, null, 0);
        yw3.k(str);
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
            tL_messages_setChatWallPaper.peer = fg7.n1(fg7.s1(i2).X1(Long.valueOf(j)));
            tL_messages_setChatWallPaper.revert = z2;
            if (!z2) {
                TLRPC.UserFull Y1 = getMessagesController().Y1(j);
                if (Y1 != null) {
                    Y1.wallpaper = null;
                    Y1.flags &= -16777217;
                    getMessagesStorage().l2(Y1, false);
                }
                p(j, null);
                if (z) {
                    kr7.f(this.currentAccount).k(kr7.E0, Long.valueOf(j), Y1);
                }
            }
        } else {
            long j2 = -j;
            tL_messages_setChatWallPaper.peer = fg7.l1(fg7.s1(i2).M0(Long.valueOf(j2)));
            TLRPC.ChatFull N0 = getMessagesController().N0(j2);
            if (N0 != null) {
                N0.wallpaper = null;
                N0.flags2 &= -129;
                getMessagesStorage().P1(N0, false);
            }
            p(j, null);
            if (z) {
                kr7 f = kr7.f(this.currentAccount);
                Boolean bool = Boolean.FALSE;
                f.k(kr7.T, N0, 0, bool, bool);
            }
        }
        getConnectionsManager().sendRequest(tL_messages_setChatWallPaper, new ag2((byte) 0));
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
                    arrayList.add(new m04(this.currentAccount, TLdeserialize));
                }
            } catch (Throwable th) {
                zd4.g(th, true);
            }
        }
        return arrayList;
    }

    public final TLRPC.WallPaper c(long j) {
        if (j >= 0) {
            TLRPC.UserFull Y1 = getMessagesController().Y1(j);
            if (Y1 != null) {
                return Y1.wallpaper;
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
                zd4.g(th, true);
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
        if (hasFlag && (arrayList3.isEmpty() || !((m04) arrayList3.get(0)).a)) {
            m04 m04Var = new m04(this.currentAccount);
            m04Var.e = "❌";
            m04Var.c = cub.d("❌");
            m04Var.d = TLRPC.ChatTheme.ofEmoticon("❌");
            m04Var.a = true;
            l04 l04Var = new l04();
            l04Var.a = m04.d(true);
            ArrayList arrayList4 = m04Var.f;
            arrayList4.add(l04Var);
            l04 l04Var2 = new l04();
            l04Var2.a = m04.d(false);
            arrayList4.add(l04Var2);
            arrayList3.add(0, m04Var);
        }
        int size = arrayList3.size();
        while (i2 < size) {
            Object obj = arrayList3.get(i2);
            i2++;
            ((m04) obj).k();
        }
        return arrayList3;
    }

    public final SharedPreferences f() {
        return pp1.k(new StringBuilder("chatthemeconfig_"), this.currentAccount, a.b, 0);
    }

    public final m04 g(cub cubVar) {
        if (cubVar != null) {
            String str = cubVar.b;
            if (!TextUtils.isEmpty(str)) {
                return (m04) this.e.get(str);
            }
            ArrayList arrayList = this.b;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                m04 m04Var = (m04) obj;
                if (cubVar.equals(m04Var.c)) {
                    return m04Var;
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
            zd4.g(e, true);
        }
        this.b = b();
        ui7 messagesStorage = getMessagesStorage();
        int i = 0;
        wf2 wf2Var = new wf2(this, (byte) 0);
        messagesStorage.getClass();
        messagesStorage.J(new dc7(messagesStorage, wf2Var, (byte) 13));
        l("❌");
        if (!this.b.isEmpty()) {
            ArrayList arrayList = this.b;
            int size = arrayList.size();
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                l(((m04) obj).e);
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
            m04 m04Var = (m04) obj;
            if (m04Var.h(z ? 1 : 0) != 0) {
                TLRPC.WallPaper j = m04Var.j(z ? 1 : 0);
                if (j != null && j.document != null) {
                    if (j.pattern) {
                        z2 = a1d.b(pl5.c(y0d.b(j))).exists();
                    } else {
                        z2 = p8f.a(p8f.c(j.id)).exists();
                    }
                } else {
                    z2 = true;
                }
                if (!z2) {
                    m04Var.n(z ? 1 : 0, null);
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
            m04 m04Var = (m04) obj;
            long h = m04Var.h(z ? 1 : 0);
            if (h != 0 && !this.a.containsKey(Long.valueOf(h))) {
                m04Var.p(z ? 1 : 0, new fe1(this, (byte) 25));
            }
        }
    }

    public final void m(TL_update.TL_updatePeerWallpaper tL_updatePeerWallpaper) {
        if (tL_updatePeerWallpaper.peer instanceof TLRPC.TL_peerUser) {
            TLRPC.UserFull Y1 = getMessagesController().Y1(tL_updatePeerWallpaper.peer.user_id);
            if (Y1 != null && !t(Y1.wallpaper, tL_updatePeerWallpaper.wallpaper)) {
                long j = Y1.id;
                if ((tL_updatePeerWallpaper.flags & 1) != 0) {
                    Y1.wallpaper_overridden = tL_updatePeerWallpaper.wallpaper_overridden;
                    Y1.wallpaper = tL_updatePeerWallpaper.wallpaper;
                    Y1.flags |= 16777216;
                } else {
                    Y1.wallpaper_overridden = false;
                    Y1.wallpaper = null;
                    Y1.flags &= -16777217;
                }
                getMessagesStorage().l2(Y1, false);
                p(j, Y1.wallpaper);
                gl.d3(new xf2(this, j, Y1, (byte) 0));
                return;
            }
            return;
        }
        TLRPC.ChatFull N0 = getMessagesController().N0(-bh3.n(tL_updatePeerWallpaper.peer));
        if (N0 != null && !t(N0.wallpaper, tL_updatePeerWallpaper.wallpaper)) {
            long j2 = -N0.id;
            if ((tL_updatePeerWallpaper.flags & 1) != 0) {
                N0.wallpaper = tL_updatePeerWallpaper.wallpaper;
                N0.flags2 |= 128;
            } else {
                N0.wallpaper = null;
                N0.flags2 &= -129;
            }
            getMessagesStorage().P1(N0, false);
            p(j2, N0.wallpaper);
            gl.d3(new yf2(this, N0, (byte) 0));
        }
    }

    public final void n(TLRPC.ChatTheme chatTheme) {
        if (chatTheme instanceof TLRPC.TL_chatThemeUniqueGift) {
            TLRPC.TL_chatThemeUniqueGift tL_chatThemeUniqueGift = (TLRPC.TL_chatThemeUniqueGift) chatTheme;
            String str = tL_chatThemeUniqueGift.gift.slug;
            HashMap hashMap = this.e;
            if (!hashMap.containsKey(str)) {
                m04 m04Var = new m04(this.currentAccount, tL_chatThemeUniqueGift);
                m04Var.k();
                hashMap.put(tL_chatThemeUniqueGift.gift.slug, m04Var);
                ui7 messagesStorage = getMessagesStorage();
                messagesStorage.getClass();
                messagesStorage.J(new dc7(messagesStorage, Collections.singletonList(chatTheme), (byte) 21));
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
            zp3 zp3Var = s;
            Objects.requireNonNull(zp3Var);
            connectionsManager.sendRequestTyped(getchatthemes, new sf2(zp3Var, (byte) 0), new vf2(this, resultCallback, z, (byte) 0));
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

    public final void q(long r6, defpackage.cub r8, org.telegram.tgnet.TLRPC.ChatTheme r9, boolean r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dg2.q(long, cub, org.telegram.tgnet.TLRPC$ChatTheme, boolean):void");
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

    public final int s(long j, String str, usb usbVar, z77 z77Var, jc jcVar) {
        boolean z;
        TLRPC.ChatFull N0;
        TLRPC.UserFull userFull;
        String str2;
        TLRPC.TL_messages_setChatWallPaper tL_messages_setChatWallPaper = new TLRPC.TL_messages_setChatWallPaper();
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        int i2 = this.currentAccount;
        if (i >= 0) {
            tL_messages_setChatWallPaper.peer = fg7.n1(fg7.s1(i2).X1(Long.valueOf(j)));
        } else {
            tL_messages_setChatWallPaper.peer = fg7.l1(fg7.s1(i2).M0(Long.valueOf(-j)));
        }
        tL_messages_setChatWallPaper.for_both = usbVar.o;
        if (z77Var != null && (z77Var.k.action instanceof TLRPC.TL_messageActionSetChatWallPaper)) {
            tL_messages_setChatWallPaper.flags |= 2;
            tL_messages_setChatWallPaper.id = z77Var.e1();
            int i3 = this.currentAccount;
            TLRPC.WallPaper wallPaper = null;
            if (i >= 0) {
                userFull = fg7.s1(i3).Y1(j);
                N0 = null;
            } else {
                N0 = fg7.s1(i3).N0(-j);
                userFull = null;
            }
            TLRPC.TL_messageActionSetChatWallPaper tL_messageActionSetChatWallPaper = (TLRPC.TL_messageActionSetChatWallPaper) z77Var.k.action;
            TLRPC.TL_wallPaper tL_wallPaper = new TLRPC.TL_wallPaper();
            TLRPC.WallPaper wallPaper2 = tL_messageActionSetChatWallPaper.wallpaper;
            tL_wallPaper.id = wallPaper2.id;
            tL_wallPaper.document = wallPaper2.document;
            TLRPC.TL_wallPaperSettings tL_wallPaperSettings = new TLRPC.TL_wallPaperSettings();
            tL_wallPaper.settings = tL_wallPaperSettings;
            tL_wallPaperSettings.intensity = (int) (usbVar.k * 100.0f);
            tL_wallPaperSettings.motion = usbVar.j;
            tL_wallPaperSettings.blur = usbVar.i;
            tL_wallPaperSettings.background_color = usbVar.d;
            tL_wallPaperSettings.second_background_color = usbVar.e;
            tL_wallPaperSettings.third_background_color = usbVar.f;
            tL_wallPaperSettings.fourth_background_color = usbVar.g;
            tL_wallPaperSettings.rotation = usbVar.h;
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
                getMessagesStorage().l2(userFull, false);
                kr7.f(this.currentAccount).k(kr7.E0, Long.valueOf(j), userFull);
            } else if (chatFull != null) {
                chatFull.wallpaper = tL_wallPaper2;
                chatFull.flags2 |= 128;
                getMessagesStorage().P1(chatFull, false);
                kr7 f = kr7.f(this.currentAccount);
                Boolean bool = Boolean.FALSE;
                f.k(kr7.T, chatFull, 0, bool, bool);
            }
        } else {
            tL_messages_setChatWallPaper.flags |= 1;
            tL_messages_setChatWallPaper.wallpaper = fg7.r1(usbVar);
            z = true;
        }
        tL_messages_setChatWallPaper.flags |= 4;
        tL_messages_setChatWallPaper.settings = fg7.d2(usbVar);
        return ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_messages_setChatWallPaper, new dt0(this, j, z, str, jcVar));
    }
}
