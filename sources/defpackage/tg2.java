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
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class tg2 extends ph0 {
    public static volatile js3 s = new js3("chatThemeQueue");
    public static final tg2[] w = new tg2[4];
    public final HashMap a;
    public ArrayList b;
    public volatile long c;
    public volatile long d;
    public final HashMap e;
    public final sg2 f;
    public final LongSparseArray h;
    public final HashMap n;
    public final HashMap r;

    public tg2(int i) {
        super(i);
        this.a = new HashMap();
        this.e = new HashMap();
        this.f = new Object();
        this.h = new LongSparseArray();
        this.n = new HashMap();
        this.r = new HashMap();
        i();
    }

    public static tg2 e(int i) {
        tg2 tg2Var;
        tg2[] tg2VarArr = w;
        tg2 tg2Var2 = tg2VarArr[i];
        if (tg2Var2 == null) {
            synchronized (tg2.class) {
                tg2Var = tg2VarArr[i];
                if (tg2Var == null) {
                    tg2Var = new tg2(i);
                    tg2VarArr[i] = tg2Var;
                }
            }
            return tg2Var;
        }
        return tg2Var2;
    }

    public static String h(m4d m4dVar) {
        if (m4dVar != null) {
            n4d n4dVar = m4dVar.settings;
            if (n4dVar != null && !TextUtils.isEmpty(n4dVar.emoticon)) {
                return m4dVar.settings.emoticon;
            }
            return "";
        }
        return null;
    }

    public static void l(String str) {
        new ImageReceiver(null).b0(au5.b(zz6.e0(t9f.w0).W(str)), "50_50", null, null, null, 0);
        oz3.k(str);
    }

    public static boolean t(m4d m4dVar, m4d m4dVar2) {
        if (m4dVar == null && m4dVar2 == null) {
            return true;
        }
        if ((m4dVar instanceof q4d) && (m4dVar2 instanceof q4d)) {
            if (m4dVar.id == m4dVar2.id) {
                return true;
            }
            return false;
        }
        if ((m4dVar instanceof r4d) && (m4dVar2 instanceof r4d)) {
            if (m4dVar.settings != null && m4dVar2.settings != null) {
                return TextUtils.equals(h(m4dVar), h(m4dVar2));
            }
            if (m4dVar.id == m4dVar2.id) {
                return true;
            }
        }
        return false;
    }

    public final void a(long j, boolean z, boolean z2) {
        ?? tLMethod = new TLMethod();
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        int i2 = this.currentAccount;
        if (i >= 0) {
            tLMethod.peer = mk7.q1(mk7.w1(i2).b2(Long.valueOf(j)));
            tLMethod.revert = z2;
            if (!z2) {
                l2d c2 = getMessagesController().c2(j);
                if (c2 != null) {
                    c2.wallpaper = null;
                    c2.flags &= -16777217;
                    getMessagesStorage().r2(c2, false);
                }
                p(j, null);
                if (z) {
                    ex7.f(this.currentAccount).k(ex7.G0, Long.valueOf(j), c2);
                }
            }
        } else {
            long j2 = -j;
            tLMethod.peer = mk7.o1(mk7.w1(i2).O0(Long.valueOf(j2)));
            dxb P0 = getMessagesController().P0(j2);
            if (P0 != null) {
                P0.wallpaper = null;
                P0.flags2 &= -129;
                getMessagesStorage().U1(P0, false);
            }
            p(j, null);
            if (z) {
                ex7 f = ex7.f(this.currentAccount);
                Boolean bool = Boolean.FALSE;
                f.k(ex7.V, P0, 0, bool, bool);
            }
        }
        getConnectionsManager().sendRequest(tLMethod, new bg1((byte) 2));
    }

    public final ArrayList b() {
        SharedPreferences f = f();
        int i = f.getInt("count", 0);
        ArrayList arrayList = new ArrayList(i);
        for (int i2 = 0; i2 < i; i2++) {
            SerializedData serializedData = new SerializedData(Utilities.w(f.getString("theme_" + i2, "")));
            try {
                TLRPC.TL_theme TLdeserialize = TLRPC.Theme.TLdeserialize(serializedData, serializedData.readInt32(true), true);
                if (TLdeserialize != null) {
                    arrayList.add(new y24(this.currentAccount, TLdeserialize));
                }
            } catch (Throwable th) {
                ug4.g(th, true);
            }
        }
        return arrayList;
    }

    public final m4d c(long j) {
        if (j >= 0) {
            l2d c2 = getMessagesController().c2(j);
            if (c2 != null) {
                return c2.wallpaper;
            }
        } else {
            dxb P0 = getMessagesController().P0(-j);
            if (P0 != null) {
                return P0.wallpaper;
            }
        }
        SharedPreferences sharedPreferences = a.b.getSharedPreferences("chatthemeconfig_emoji", 0);
        String string = sharedPreferences.getString("chatWallpaper_" + this.currentAccount + "_" + j, null);
        if (string != null) {
            SerializedData serializedData = new SerializedData(Utilities.w(string));
            try {
                return m4d.TLdeserialize(serializedData, serializedData.readInt32(true), true);
            } catch (Throwable th) {
                ug4.g(th, true);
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
        if (hasFlag && (arrayList3.isEmpty() || !((y24) arrayList3.get(0)).a)) {
            y24 y24Var = new y24(this.currentAccount);
            y24Var.e = "❌";
            y24Var.c = fne.d("❌");
            y24Var.d = b3i.a("❌");
            y24Var.a = true;
            x24 x24Var = new x24();
            x24Var.a = y24.d(true);
            ArrayList arrayList4 = y24Var.f;
            arrayList4.add(x24Var);
            x24 x24Var2 = new x24();
            x24Var2.a = y24.d(false);
            arrayList4.add(x24Var2);
            arrayList3.add(0, y24Var);
        }
        int size = arrayList3.size();
        while (i2 < size) {
            Object obj = arrayList3.get(i2);
            i2++;
            ((y24) obj).l();
        }
        return arrayList3;
    }

    public final SharedPreferences f() {
        return oq1.l(new StringBuilder("chatthemeconfig_"), this.currentAccount, a.b, 0);
    }

    public final y24 g(fne fneVar) {
        if (fneVar != null) {
            String str = fneVar.b;
            if (!TextUtils.isEmpty(str)) {
                return (y24) this.e.get(str);
            }
            ArrayList arrayList = this.b;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                y24 y24Var = (y24) obj;
                if (fneVar.equals(y24Var.c)) {
                    return y24Var;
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
            ug4.g(e2, true);
        }
        this.b = b();
        cn7 messagesStorage = getMessagesStorage();
        int i = 0;
        ng2 ng2Var = new ng2(this, (byte) 0);
        messagesStorage.getClass();
        messagesStorage.L(new fk7(messagesStorage, ng2Var, (byte) 1));
        l("❌");
        if (!this.b.isEmpty()) {
            ArrayList arrayList = this.b;
            int size = arrayList.size();
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                l(((y24) obj).e);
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
            y24 y24Var = (y24) obj;
            if (y24Var.i(z ? 1 : 0) != 0) {
                m4d k = y24Var.k(z ? 1 : 0);
                if (k != null && k.document != null) {
                    if (k.pattern) {
                        z2 = zwf.b(ep5.c(wwf.b(k))).exists();
                    } else {
                        z2 = f6i.a(f6i.c(k.id)).exists();
                    }
                } else {
                    z2 = true;
                }
                if (!z2) {
                    y24Var.o(z ? 1 : 0, null);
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
            y24 y24Var = (y24) obj;
            long i2 = y24Var.i(z ? 1 : 0);
            if (i2 != 0 && !this.a.containsKey(Long.valueOf(i2))) {
                y24Var.q(z ? 1 : 0, new md1(this, (byte) 26));
            }
        }
    }

    public final void m(kzc kzcVar) {
        if (kzcVar.peer instanceof llc) {
            l2d c2 = getMessagesController().c2(kzcVar.peer.user_id);
            if (c2 != null && !t(c2.wallpaper, kzcVar.wallpaper)) {
                long j = c2.id;
                m4d m4dVar = kzcVar.wallpaper;
                if (m4dVar != null) {
                    c2.wallpaper_overridden = kzcVar.wallpaper_overridden;
                    c2.wallpaper = m4dVar;
                    c2.flags |= 16777216;
                } else {
                    c2.wallpaper_overridden = false;
                    c2.wallpaper = null;
                    c2.flags &= -16777217;
                }
                getMessagesStorage().r2(c2, false);
                p(j, c2.wallpaper);
                nm.h3(new og2(this, j, c2, (byte) 0));
                return;
            }
            return;
        }
        dxb P0 = getMessagesController().P0(-gj3.n(kzcVar.peer));
        if (P0 != null && !t(P0.wallpaper, kzcVar.wallpaper)) {
            long j2 = -P0.id;
            m4d m4dVar2 = kzcVar.wallpaper;
            if (m4dVar2 != null) {
                P0.wallpaper = m4dVar2;
                P0.flags2 |= 128;
            } else {
                P0.wallpaper = null;
                P0.flags2 &= -129;
            }
            getMessagesStorage().U1(P0, false);
            p(j2, P0.wallpaper);
            nm.h3(new pg2(this, P0, (byte) 0));
        }
    }

    public final void n(czb czbVar) {
        if (czbVar instanceof ezb) {
            ezb ezbVar = (ezb) czbVar;
            String str = ezbVar.gift.slug;
            HashMap hashMap = this.e;
            if (!hashMap.containsKey(str)) {
                y24 y24Var = new y24(this.currentAccount, ezbVar);
                y24Var.l();
                hashMap.put(ezbVar.gift.slug, y24Var);
                cn7 messagesStorage = getMessagesStorage();
                messagesStorage.getClass();
                messagesStorage.L(new fk7(messagesStorage, Collections.singletonList(czbVar), (byte) 11));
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
            ?? tLMethod = new TLMethod();
            tLMethod.hash = this.c;
            ConnectionsManager connectionsManager = getConnectionsManager();
            js3 js3Var = s;
            Objects.requireNonNull(js3Var);
            connectionsManager.sendRequestTyped(tLMethod, new jg2(js3Var, (byte) 0), new mg2(this, resultCallback, z, (byte) 0));
        }
        ArrayList arrayList2 = this.b;
        if (arrayList2 != null && !arrayList2.isEmpty()) {
            resultCallback.onComplete(d((z ? 1 : 0) | 2));
        }
    }

    public final void p(long j, m4d m4dVar) {
        if (m4dVar != null) {
            if (m4dVar.document == null) {
                return;
            }
            SerializedData serializedData = new SerializedData(m4dVar.getObjectSize());
            m4dVar.serializeToStream(serializedData);
            String f = Utilities.f(serializedData.toByteArray());
            SharedPreferences.Editor edit = a.b.getSharedPreferences("chatthemeconfig_emoji", 0).edit();
            edit.putString("chatWallpaper_" + this.currentAccount + "_" + j, f).apply();
            return;
        }
        SharedPreferences.Editor edit2 = a.b.getSharedPreferences("chatthemeconfig_emoji", 0).edit();
        edit2.remove("chatWallpaper_" + this.currentAccount + "_" + j).apply();
    }

    public final void q(long r6, defpackage.fne r8, defpackage.czb r9, boolean r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tg2.q(long, fne, czb, boolean):void");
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

    public final int s(long j, String str, tle tleVar, dc7 dc7Var, sd sdVar) {
        boolean z;
        dxb P0;
        l2d l2dVar;
        String str2;
        ?? tLMethod = new TLMethod();
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        int i2 = this.currentAccount;
        if (i >= 0) {
            tLMethod.peer = mk7.q1(mk7.w1(i2).b2(Long.valueOf(j)));
        } else {
            tLMethod.peer = mk7.o1(mk7.w1(i2).O0(Long.valueOf(-j)));
        }
        tLMethod.for_both = tleVar.o;
        if (dc7Var != null && (dc7Var.k.action instanceof qgc)) {
            tLMethod.flags |= 2;
            tLMethod.id = dc7Var.j1();
            int i3 = this.currentAccount;
            m4d m4dVar = null;
            if (i >= 0) {
                l2dVar = mk7.w1(i3).c2(j);
                P0 = null;
            } else {
                P0 = mk7.w1(i3).P0(-j);
                l2dVar = null;
            }
            qgc qgcVar = (qgc) dc7Var.k.action;
            ?? tLObject = new TLObject();
            m4d m4dVar2 = qgcVar.wallpaper;
            tLObject.id = m4dVar2.id;
            tLObject.document = m4dVar2.document;
            ?? tLObject2 = new TLObject();
            tLObject.settings = tLObject2;
            tLObject2.intensity = (int) (tleVar.k * 100.0f);
            tLObject2.motion = tleVar.j;
            tLObject2.blur = tleVar.i;
            tLObject2.background_color = tleVar.d;
            tLObject2.second_background_color = tleVar.e;
            tLObject2.third_background_color = tleVar.f;
            tLObject2.fourth_background_color = tleVar.g;
            tLObject2.rotation = tleVar.h;
            tLObject.uploadingImage = str;
            if (l2dVar != null) {
                m4dVar = l2dVar.wallpaper;
            } else if (P0 != null) {
                m4dVar = P0.wallpaper;
            }
            if (m4dVar != null && (str2 = m4dVar.uploadingImage) != null && str2.equals(str)) {
                tLObject.stripedThumb = m4dVar.stripedThumb;
            }
            tLObject.settings.flags |= 121;
            ?? tLObject3 = new TLObject();
            m4d m4dVar3 = qgcVar.wallpaper;
            tLObject3.pattern = m4dVar3.pattern;
            tLObject3.id = m4dVar3.id;
            tLObject3.document = m4dVar3.document;
            int i4 = m4dVar3.flags;
            tLObject3.creator = m4dVar3.creator;
            tLObject3.dark = m4dVar3.dark;
            tLObject3.isDefault = m4dVar3.isDefault;
            tLObject3.slug = m4dVar3.slug;
            dxb dxbVar = P0;
            tLObject3.access_hash = m4dVar3.access_hash;
            tLObject3.stripedThumb = m4dVar3.stripedThumb;
            tLObject3.settings = tLObject.settings;
            tLObject3.flags = i4 | 4;
            z = false;
            if (l2dVar != null) {
                l2dVar.wallpaper = tLObject3;
                l2dVar.flags |= 16777216;
                getMessagesStorage().r2(l2dVar, false);
                ex7.f(this.currentAccount).k(ex7.G0, Long.valueOf(j), l2dVar);
            } else if (dxbVar != null) {
                dxbVar.wallpaper = tLObject3;
                dxbVar.flags2 |= 128;
                getMessagesStorage().U1(dxbVar, false);
                ex7 f = ex7.f(this.currentAccount);
                Boolean bool = Boolean.FALSE;
                f.k(ex7.V, dxbVar, 0, bool, bool);
            }
        } else {
            tLMethod.flags |= 1;
            tLMethod.wallpaper = mk7.v1(tleVar);
            z = true;
        }
        tLMethod.flags |= 4;
        tLMethod.settings = mk7.h2(tleVar);
        return ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod, new ju0(this, j, z, str, sdVar));
    }
}
