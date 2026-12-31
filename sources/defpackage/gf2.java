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
public final class gf2 extends jh0 {
    public static volatile tq3 s = new tq3("chatThemeQueue");
    public static final gf2[] w = new gf2[4];
    public final HashMap a;
    public ArrayList b;
    public volatile long c;
    public volatile long d;
    public final HashMap e;
    public final ff2 f;
    public final LongSparseArray h;
    public final HashMap n;
    public final HashMap r;

    public gf2(int i) {
        super(i);
        this.a = new HashMap();
        this.e = new HashMap();
        this.f = new Object();
        this.h = new LongSparseArray();
        this.n = new HashMap();
        this.r = new HashMap();
        i();
    }

    public static gf2 e(int i) {
        gf2 gf2Var;
        gf2[] gf2VarArr = w;
        gf2 gf2Var2 = gf2VarArr[i];
        if (gf2Var2 == null) {
            synchronized (gf2.class) {
                gf2Var = gf2VarArr[i];
                if (gf2Var == null) {
                    gf2Var = new gf2(i);
                    gf2VarArr[i] = gf2Var;
                }
            }
            return gf2Var;
        }
        return gf2Var2;
    }

    public static String h(ibd ibdVar) {
        if (ibdVar != null) {
            jbd jbdVar = ibdVar.settings;
            if (jbdVar != null && !TextUtils.isEmpty(jbdVar.emoticon)) {
                return ibdVar.settings.emoticon;
            }
            return "";
        }
        return null;
    }

    public static void l(String str) {
        new ImageReceiver(null).b0(tq5.c(cw6.e0(zhf.w0).W(str)), "50_50", null, null, null, 0);
        wx3.k(str);
    }

    public static boolean t(ibd ibdVar, ibd ibdVar2) {
        if (ibdVar == null && ibdVar2 == null) {
            return true;
        }
        if ((ibdVar instanceof mbd) && (ibdVar2 instanceof mbd)) {
            if (ibdVar.id == ibdVar2.id) {
                return true;
            }
            return false;
        }
        if ((ibdVar instanceof nbd) && (ibdVar2 instanceof nbd)) {
            if (ibdVar.settings != null && ibdVar2.settings != null) {
                return TextUtils.equals(h(ibdVar), h(ibdVar2));
            }
            if (ibdVar.id == ibdVar2.id) {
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
            tLMethod.peer = gg7.q1(gg7.w1(i2).b2(Long.valueOf(j)));
            tLMethod.revert = z2;
            if (!z2) {
                t8d c2 = getMessagesController().c2(j);
                if (c2 != null) {
                    c2.wallpaper = null;
                    c2.flags &= -16777217;
                    getMessagesStorage().r2(c2, false);
                }
                p(j, null);
                if (z) {
                    ws7.f(this.currentAccount).k(ws7.G0, Long.valueOf(j), c2);
                }
            }
        } else {
            long j2 = -j;
            tLMethod.peer = gg7.o1(gg7.w1(i2).O0(Long.valueOf(j2)));
            lqb P0 = getMessagesController().P0(j2);
            if (P0 != null) {
                P0.wallpaper = null;
                P0.flags2 &= -129;
                getMessagesStorage().U1(P0, false);
            }
            p(j, null);
            if (z) {
                ws7 f = ws7.f(this.currentAccount);
                Boolean bool = Boolean.FALSE;
                f.k(ws7.V, P0, 0, bool, bool);
            }
        }
        getConnectionsManager().sendRequest(tLMethod, new mf1((byte) 2));
    }

    public final ArrayList b() {
        SharedPreferences f = f();
        int i = f.getInt("count", 0);
        ArrayList arrayList = new ArrayList(i);
        for (int i2 = 0; i2 < i; i2++) {
            SerializedData serializedData = new SerializedData(Utilities.w(f.getString("theme_" + i2, "")));
            try {
                c1d a = c1d.a(serializedData, serializedData.readInt32(true), true);
                if (a != null) {
                    arrayList.add(new e14(this.currentAccount, a));
                }
            } catch (Throwable th) {
                qe4.g(th, true);
            }
        }
        return arrayList;
    }

    public final ibd c(long j) {
        if (j >= 0) {
            t8d c2 = getMessagesController().c2(j);
            if (c2 != null) {
                return c2.wallpaper;
            }
        } else {
            lqb P0 = getMessagesController().P0(-j);
            if (P0 != null) {
                return P0.wallpaper;
            }
        }
        SharedPreferences sharedPreferences = a.b.getSharedPreferences("chatthemeconfig_emoji", 0);
        String string = sharedPreferences.getString("chatWallpaper_" + this.currentAccount + "_" + j, null);
        if (string != null) {
            SerializedData serializedData = new SerializedData(Utilities.w(string));
            try {
                return ibd.TLdeserialize(serializedData, serializedData.readInt32(true), true);
            } catch (Throwable th) {
                qe4.g(th, true);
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
        if (hasFlag && (arrayList3.isEmpty() || !((e14) arrayList3.get(0)).a)) {
            e14 e14Var = new e14(this.currentAccount);
            e14Var.e = "❌";
            e14Var.c = gwe.d("❌");
            e14Var.d = jbi.a("❌");
            e14Var.a = true;
            d14 d14Var = new d14();
            d14Var.a = e14.d(true);
            ArrayList arrayList4 = e14Var.f;
            arrayList4.add(d14Var);
            d14 d14Var2 = new d14();
            d14Var2.a = e14.d(false);
            arrayList4.add(d14Var2);
            arrayList3.add(0, e14Var);
        }
        int size = arrayList3.size();
        while (i2 < size) {
            Object obj = arrayList3.get(i2);
            i2++;
            ((e14) obj).l();
        }
        return arrayList3;
    }

    public final SharedPreferences f() {
        return vp1.l(new StringBuilder("chatthemeconfig_"), this.currentAccount, a.b, 0);
    }

    public final e14 g(gwe gweVar) {
        if (gweVar != null) {
            String str = gweVar.b;
            if (!TextUtils.isEmpty(str)) {
                return (e14) this.e.get(str);
            }
            ArrayList arrayList = this.b;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                e14 e14Var = (e14) obj;
                if (gweVar.equals(e14Var.c)) {
                    return e14Var;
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
            qe4.g(e2, true);
        }
        this.b = b();
        wi7 messagesStorage = getMessagesStorage();
        int i = 0;
        af2 af2Var = new af2(this, (byte) 0);
        messagesStorage.getClass();
        messagesStorage.L(new zf7(messagesStorage, af2Var, (byte) 1));
        l("❌");
        if (!this.b.isEmpty()) {
            ArrayList arrayList = this.b;
            int size = arrayList.size();
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                l(((e14) obj).e);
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
            e14 e14Var = (e14) obj;
            if (e14Var.i(z ? 1 : 0) != 0) {
                ibd k = e14Var.k(z ? 1 : 0);
                if (k != null && k.document != null) {
                    if (k.pattern) {
                        z2 = s4g.b(am5.c(q4g.b(k))).exists();
                    } else {
                        z2 = wei.a(wei.c(k.id)).exists();
                    }
                } else {
                    z2 = true;
                }
                if (!z2) {
                    e14Var.o(z ? 1 : 0, null);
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
            e14 e14Var = (e14) obj;
            long i2 = e14Var.i(z ? 1 : 0);
            if (i2 != 0 && !this.a.containsKey(Long.valueOf(i2))) {
                e14Var.q(z ? 1 : 0, new xc1(this, (byte) 26));
            }
        }
    }

    public final void m(s5d s5dVar) {
        if (s5dVar.peer instanceof wnc) {
            t8d c2 = getMessagesController().c2(s5dVar.peer.user_id);
            if (c2 != null && !t(c2.wallpaper, s5dVar.wallpaper)) {
                long j = c2.id;
                ibd ibdVar = s5dVar.wallpaper;
                if (ibdVar != null) {
                    c2.wallpaper_overridden = s5dVar.wallpaper_overridden;
                    c2.wallpaper = ibdVar;
                    c2.flags |= 16777216;
                } else {
                    c2.wallpaper_overridden = false;
                    c2.wallpaper = null;
                    c2.flags &= -16777217;
                }
                getMessagesStorage().r2(c2, false);
                p(j, c2.wallpaper);
                pm.h3(new bf2(this, j, c2, (byte) 0));
                return;
            }
            return;
        }
        lqb P0 = getMessagesController().P0(-nth.n(s5dVar.peer));
        if (P0 != null && !t(P0.wallpaper, s5dVar.wallpaper)) {
            long j2 = -P0.id;
            ibd ibdVar2 = s5dVar.wallpaper;
            if (ibdVar2 != null) {
                P0.wallpaper = ibdVar2;
                P0.flags2 |= 128;
            } else {
                P0.wallpaper = null;
                P0.flags2 &= -129;
            }
            getMessagesStorage().U1(P0, false);
            p(j2, P0.wallpaper);
            pm.h3(new cf2(this, P0, (byte) 0));
        }
    }

    public final void n(dtb dtbVar) {
        if (dtbVar instanceof ftb) {
            ftb ftbVar = (ftb) dtbVar;
            String str = ftbVar.gift.slug;
            HashMap hashMap = this.e;
            if (!hashMap.containsKey(str)) {
                e14 e14Var = new e14(this.currentAccount, ftbVar);
                e14Var.l();
                hashMap.put(ftbVar.gift.slug, e14Var);
                wi7 messagesStorage = getMessagesStorage();
                messagesStorage.getClass();
                messagesStorage.L(new zf7(messagesStorage, Collections.singletonList(dtbVar), (byte) 10));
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
            tq3 tq3Var = s;
            Objects.requireNonNull(tq3Var);
            connectionsManager.sendRequestTyped(tLMethod, new xe2(tq3Var, (byte) 0), new ze2(this, resultCallback, z, (byte) 0));
        }
        ArrayList arrayList2 = this.b;
        if (arrayList2 != null && !arrayList2.isEmpty()) {
            resultCallback.onComplete(d((z ? 1 : 0) | 2));
        }
    }

    public final void p(long j, ibd ibdVar) {
        if (ibdVar != null) {
            if (ibdVar.document == null) {
                return;
            }
            SerializedData serializedData = new SerializedData(ibdVar.getObjectSize());
            ibdVar.serializeToStream(serializedData);
            String f = Utilities.f(serializedData.toByteArray());
            SharedPreferences.Editor edit = a.b.getSharedPreferences("chatthemeconfig_emoji", 0).edit();
            edit.putString("chatWallpaper_" + this.currentAccount + "_" + j, f).apply();
            return;
        }
        SharedPreferences.Editor edit2 = a.b.getSharedPreferences("chatthemeconfig_emoji", 0).edit();
        edit2.remove("chatWallpaper_" + this.currentAccount + "_" + j).apply();
    }

    public final void q(long r6, defpackage.gwe r8, defpackage.dtb r9, boolean r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gf2.q(long, gwe, dtb, boolean):void");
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

    public final int s(long j, String str, vue vueVar, z77 z77Var, ud udVar) {
        boolean z;
        lqb P0;
        t8d t8dVar;
        String str2;
        ?? tLMethod = new TLMethod();
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        int i2 = this.currentAccount;
        if (i >= 0) {
            tLMethod.peer = gg7.q1(gg7.w1(i2).b2(Long.valueOf(j)));
        } else {
            tLMethod.peer = gg7.o1(gg7.w1(i2).O0(Long.valueOf(-j)));
        }
        tLMethod.for_both = vueVar.o;
        if (z77Var != null && (z77Var.k.action instanceof cdc)) {
            tLMethod.flags |= 2;
            tLMethod.id = z77Var.j1();
            int i3 = this.currentAccount;
            ibd ibdVar = null;
            if (i >= 0) {
                t8dVar = gg7.w1(i3).c2(j);
                P0 = null;
            } else {
                P0 = gg7.w1(i3).P0(-j);
                t8dVar = null;
            }
            cdc cdcVar = (cdc) z77Var.k.action;
            ?? tLObject = new TLObject();
            ibd ibdVar2 = cdcVar.wallpaper;
            tLObject.id = ibdVar2.id;
            tLObject.document = ibdVar2.document;
            ?? tLObject2 = new TLObject();
            tLObject.settings = tLObject2;
            tLObject2.intensity = (int) (vueVar.k * 100.0f);
            tLObject2.motion = vueVar.j;
            tLObject2.blur = vueVar.i;
            tLObject2.background_color = vueVar.d;
            tLObject2.second_background_color = vueVar.e;
            tLObject2.third_background_color = vueVar.f;
            tLObject2.fourth_background_color = vueVar.g;
            tLObject2.rotation = vueVar.h;
            tLObject.uploadingImage = str;
            if (t8dVar != null) {
                ibdVar = t8dVar.wallpaper;
            } else if (P0 != null) {
                ibdVar = P0.wallpaper;
            }
            if (ibdVar != null && (str2 = ibdVar.uploadingImage) != null && str2.equals(str)) {
                tLObject.stripedThumb = ibdVar.stripedThumb;
            }
            tLObject.settings.flags |= 121;
            ?? tLObject3 = new TLObject();
            ibd ibdVar3 = cdcVar.wallpaper;
            tLObject3.pattern = ibdVar3.pattern;
            tLObject3.id = ibdVar3.id;
            tLObject3.document = ibdVar3.document;
            int i4 = ibdVar3.flags;
            tLObject3.creator = ibdVar3.creator;
            tLObject3.dark = ibdVar3.dark;
            tLObject3.isDefault = ibdVar3.isDefault;
            tLObject3.slug = ibdVar3.slug;
            lqb lqbVar = P0;
            tLObject3.access_hash = ibdVar3.access_hash;
            tLObject3.stripedThumb = ibdVar3.stripedThumb;
            tLObject3.settings = tLObject.settings;
            tLObject3.flags = i4 | 4;
            z = false;
            if (t8dVar != null) {
                t8dVar.wallpaper = tLObject3;
                t8dVar.flags |= 16777216;
                getMessagesStorage().r2(t8dVar, false);
                ws7.f(this.currentAccount).k(ws7.G0, Long.valueOf(j), t8dVar);
            } else if (lqbVar != null) {
                lqbVar.wallpaper = tLObject3;
                lqbVar.flags2 |= 128;
                getMessagesStorage().U1(lqbVar, false);
                ws7 f = ws7.f(this.currentAccount);
                Boolean bool = Boolean.FALSE;
                f.k(ws7.V, lqbVar, 0, bool, bool);
            }
        } else {
            tLMethod.flags |= 1;
            tLMethod.wallpaper = gg7.v1(vueVar);
            z = true;
        }
        tLMethod.flags |= 4;
        tLMethod.settings = gg7.h2(vueVar);
        return ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod, new yt0(this, j, z, str, udVar));
    }
}
