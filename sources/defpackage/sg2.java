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
public final class sg2 extends ph0 {
    public static volatile is3 s = new is3("chatThemeQueue");
    public static final sg2[] w = new sg2[4];
    public final HashMap a;
    public ArrayList b;
    public volatile long c;
    public volatile long d;
    public final HashMap e;
    public final rg2 f;
    public final LongSparseArray h;
    public final HashMap n;
    public final HashMap r;

    public sg2(int i) {
        super(i);
        this.a = new HashMap();
        this.e = new HashMap();
        this.f = new Object();
        this.h = new LongSparseArray();
        this.n = new HashMap();
        this.r = new HashMap();
        i();
    }

    public static sg2 e(int i) {
        sg2 sg2Var;
        sg2[] sg2VarArr = w;
        sg2 sg2Var2 = sg2VarArr[i];
        if (sg2Var2 == null) {
            synchronized (sg2.class) {
                sg2Var = sg2VarArr[i];
                if (sg2Var == null) {
                    sg2Var = new sg2(i);
                    sg2VarArr[i] = sg2Var;
                }
            }
            return sg2Var;
        }
        return sg2Var2;
    }

    public static String h(s1d s1dVar) {
        if (s1dVar != null) {
            t1d t1dVar = s1dVar.settings;
            if (t1dVar != null && !TextUtils.isEmpty(t1dVar.emoticon)) {
                return s1dVar.settings.emoticon;
            }
            return "";
        }
        return null;
    }

    public static void l(String str) {
        new ImageReceiver(null).b0(yt5.b(sy6.e0(b6f.w0).W(str)), "50_50", null, null, null, 0);
        nz3.k(str);
    }

    public static boolean t(s1d s1dVar, s1d s1dVar2) {
        if (s1dVar == null && s1dVar2 == null) {
            return true;
        }
        if ((s1dVar instanceof w1d) && (s1dVar2 instanceof w1d)) {
            if (s1dVar.id == s1dVar2.id) {
                return true;
            }
            return false;
        }
        if ((s1dVar instanceof x1d) && (s1dVar2 instanceof x1d)) {
            if (s1dVar.settings != null && s1dVar2.settings != null) {
                return TextUtils.equals(h(s1dVar), h(s1dVar2));
            }
            if (s1dVar.id == s1dVar2.id) {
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
            tLMethod.peer = gj7.q1(gj7.w1(i2).b2(Long.valueOf(j)));
            tLMethod.revert = z2;
            if (!z2) {
                rzc c2 = getMessagesController().c2(j);
                if (c2 != null) {
                    c2.wallpaper = null;
                    c2.flags &= -16777217;
                    getMessagesStorage().q2(c2, false);
                }
                p(j, null);
                if (z) {
                    yv7.f(this.currentAccount).k(yv7.G0, Long.valueOf(j), c2);
                }
            }
        } else {
            long j2 = -j;
            tLMethod.peer = gj7.o1(gj7.w1(i2).O0(Long.valueOf(j2)));
            vub P0 = getMessagesController().P0(j2);
            if (P0 != null) {
                P0.wallpaper = null;
                P0.flags2 &= -129;
                getMessagesStorage().T1(P0, false);
            }
            p(j, null);
            if (z) {
                yv7 f = yv7.f(this.currentAccount);
                Boolean bool = Boolean.FALSE;
                f.k(yv7.V, P0, 0, bool, bool);
            }
        }
        getConnectionsManager().sendRequest(tLMethod, new ag1((byte) 2));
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
                    arrayList.add(new x24(this.currentAccount, TLdeserialize));
                }
            } catch (Throwable th) {
                tg4.g(th, true);
            }
        }
        return arrayList;
    }

    public final s1d c(long j) {
        if (j >= 0) {
            rzc c2 = getMessagesController().c2(j);
            if (c2 != null) {
                return c2.wallpaper;
            }
        } else {
            vub P0 = getMessagesController().P0(-j);
            if (P0 != null) {
                return P0.wallpaper;
            }
        }
        SharedPreferences sharedPreferences = a.b.getSharedPreferences("chatthemeconfig_emoji", 0);
        String string = sharedPreferences.getString("chatWallpaper_" + this.currentAccount + "_" + j, null);
        if (string != null) {
            SerializedData serializedData = new SerializedData(Utilities.w(string));
            try {
                return s1d.TLdeserialize(serializedData, serializedData.readInt32(true), true);
            } catch (Throwable th) {
                tg4.g(th, true);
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
        if (hasFlag && (arrayList3.isEmpty() || !((x24) arrayList3.get(0)).a)) {
            x24 x24Var = new x24(this.currentAccount);
            x24Var.e = "❌";
            x24Var.c = hke.d("❌");
            x24Var.d = lzh.a("❌");
            x24Var.a = true;
            w24 w24Var = new w24();
            w24Var.a = x24.d(true);
            ArrayList arrayList4 = x24Var.f;
            arrayList4.add(w24Var);
            w24 w24Var2 = new w24();
            w24Var2.a = x24.d(false);
            arrayList4.add(w24Var2);
            arrayList3.add(0, x24Var);
        }
        int size = arrayList3.size();
        while (i2 < size) {
            Object obj = arrayList3.get(i2);
            i2++;
            ((x24) obj).l();
        }
        return arrayList3;
    }

    public final SharedPreferences f() {
        return mq1.l(new StringBuilder("chatthemeconfig_"), this.currentAccount, a.b, 0);
    }

    public final x24 g(hke hkeVar) {
        if (hkeVar != null) {
            String str = hkeVar.b;
            if (!TextUtils.isEmpty(str)) {
                return (x24) this.e.get(str);
            }
            ArrayList arrayList = this.b;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                x24 x24Var = (x24) obj;
                if (hkeVar.equals(x24Var.c)) {
                    return x24Var;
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
            tg4.g(e2, true);
        }
        this.b = b();
        xl7 messagesStorage = getMessagesStorage();
        int i = 0;
        mg2 mg2Var = new mg2(this, (byte) 0);
        messagesStorage.getClass();
        messagesStorage.K(new d77(messagesStorage, mg2Var, (byte) 28));
        l("❌");
        if (!this.b.isEmpty()) {
            ArrayList arrayList = this.b;
            int size = arrayList.size();
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                l(((x24) obj).e);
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
            x24 x24Var = (x24) obj;
            if (x24Var.i(z ? 1 : 0) != 0) {
                s1d k = x24Var.k(z ? 1 : 0);
                if (k != null && k.document != null) {
                    if (k.pattern) {
                        z2 = etf.b(cp5.c(ctf.b(k))).exists();
                    } else {
                        z2 = n2i.a(n2i.c(k.id)).exists();
                    }
                } else {
                    z2 = true;
                }
                if (!z2) {
                    x24Var.o(z ? 1 : 0, null);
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
            x24 x24Var = (x24) obj;
            long i2 = x24Var.i(z ? 1 : 0);
            if (i2 != 0 && !this.a.containsKey(Long.valueOf(i2))) {
                x24Var.q(z ? 1 : 0, new ld1(this, (byte) 26));
            }
        }
    }

    public final void m(rwc rwcVar) {
        if (rwcVar.peer instanceof tic) {
            rzc c2 = getMessagesController().c2(rwcVar.peer.user_id);
            if (c2 != null && !t(c2.wallpaper, rwcVar.wallpaper)) {
                long j = c2.id;
                s1d s1dVar = rwcVar.wallpaper;
                if (s1dVar != null) {
                    c2.wallpaper_overridden = rwcVar.wallpaper_overridden;
                    c2.wallpaper = s1dVar;
                    c2.flags |= 16777216;
                } else {
                    c2.wallpaper_overridden = false;
                    c2.wallpaper = null;
                    c2.flags &= -16777217;
                }
                getMessagesStorage().q2(c2, false);
                p(j, c2.wallpaper);
                nm.h3(new ng2(this, j, c2, (byte) 0));
                return;
            }
            return;
        }
        vub P0 = getMessagesController().P0(-fj3.n(rwcVar.peer));
        if (P0 != null && !t(P0.wallpaper, rwcVar.wallpaper)) {
            long j2 = -P0.id;
            s1d s1dVar2 = rwcVar.wallpaper;
            if (s1dVar2 != null) {
                P0.wallpaper = s1dVar2;
                P0.flags2 |= 128;
            } else {
                P0.wallpaper = null;
                P0.flags2 &= -129;
            }
            getMessagesStorage().T1(P0, false);
            p(j2, P0.wallpaper);
            nm.h3(new og2(this, P0, (byte) 0));
        }
    }

    public final void n(uwb uwbVar) {
        if (uwbVar instanceof wwb) {
            wwb wwbVar = (wwb) uwbVar;
            String str = wwbVar.gift.slug;
            HashMap hashMap = this.e;
            if (!hashMap.containsKey(str)) {
                x24 x24Var = new x24(this.currentAccount, wwbVar);
                x24Var.l();
                hashMap.put(wwbVar.gift.slug, x24Var);
                xl7 messagesStorage = getMessagesStorage();
                messagesStorage.getClass();
                messagesStorage.K(new yj7(messagesStorage, Collections.singletonList(uwbVar), (byte) 8));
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
            is3 is3Var = s;
            Objects.requireNonNull(is3Var);
            connectionsManager.sendRequestTyped(tLMethod, new ig2(is3Var, (byte) 0), new lg2(this, resultCallback, z, (byte) 0));
        }
        ArrayList arrayList2 = this.b;
        if (arrayList2 != null && !arrayList2.isEmpty()) {
            resultCallback.onComplete(d((z ? 1 : 0) | 2));
        }
    }

    public final void p(long j, s1d s1dVar) {
        if (s1dVar != null) {
            if (s1dVar.document == null) {
                return;
            }
            SerializedData serializedData = new SerializedData(s1dVar.getObjectSize());
            s1dVar.serializeToStream(serializedData);
            String f = Utilities.f(serializedData.toByteArray());
            SharedPreferences.Editor edit = a.b.getSharedPreferences("chatthemeconfig_emoji", 0).edit();
            edit.putString("chatWallpaper_" + this.currentAccount + "_" + j, f).apply();
            return;
        }
        SharedPreferences.Editor edit2 = a.b.getSharedPreferences("chatthemeconfig_emoji", 0).edit();
        edit2.remove("chatWallpaper_" + this.currentAccount + "_" + j).apply();
    }

    public final void q(long r6, defpackage.hke r8, defpackage.uwb r9, boolean r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sg2.q(long, hke, uwb, boolean):void");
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

    public final int s(long j, String str, vie vieVar, xa7 xa7Var, sd sdVar) {
        boolean z;
        vub P0;
        rzc rzcVar;
        String str2;
        ?? tLMethod = new TLMethod();
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        int i2 = this.currentAccount;
        if (i >= 0) {
            tLMethod.peer = gj7.q1(gj7.w1(i2).b2(Long.valueOf(j)));
        } else {
            tLMethod.peer = gj7.o1(gj7.w1(i2).O0(Long.valueOf(-j)));
        }
        tLMethod.for_both = vieVar.o;
        if (xa7Var != null && (xa7Var.k.action instanceof ydc)) {
            tLMethod.flags |= 2;
            tLMethod.id = xa7Var.j1();
            int i3 = this.currentAccount;
            s1d s1dVar = null;
            if (i >= 0) {
                rzcVar = gj7.w1(i3).c2(j);
                P0 = null;
            } else {
                P0 = gj7.w1(i3).P0(-j);
                rzcVar = null;
            }
            ydc ydcVar = (ydc) xa7Var.k.action;
            ?? tLObject = new TLObject();
            s1d s1dVar2 = ydcVar.wallpaper;
            tLObject.id = s1dVar2.id;
            tLObject.document = s1dVar2.document;
            ?? tLObject2 = new TLObject();
            tLObject.settings = tLObject2;
            tLObject2.intensity = (int) (vieVar.k * 100.0f);
            tLObject2.motion = vieVar.j;
            tLObject2.blur = vieVar.i;
            tLObject2.background_color = vieVar.d;
            tLObject2.second_background_color = vieVar.e;
            tLObject2.third_background_color = vieVar.f;
            tLObject2.fourth_background_color = vieVar.g;
            tLObject2.rotation = vieVar.h;
            tLObject.uploadingImage = str;
            if (rzcVar != null) {
                s1dVar = rzcVar.wallpaper;
            } else if (P0 != null) {
                s1dVar = P0.wallpaper;
            }
            if (s1dVar != null && (str2 = s1dVar.uploadingImage) != null && str2.equals(str)) {
                tLObject.stripedThumb = s1dVar.stripedThumb;
            }
            tLObject.settings.flags |= 121;
            ?? tLObject3 = new TLObject();
            s1d s1dVar3 = ydcVar.wallpaper;
            tLObject3.pattern = s1dVar3.pattern;
            tLObject3.id = s1dVar3.id;
            tLObject3.document = s1dVar3.document;
            int i4 = s1dVar3.flags;
            tLObject3.creator = s1dVar3.creator;
            tLObject3.dark = s1dVar3.dark;
            tLObject3.isDefault = s1dVar3.isDefault;
            tLObject3.slug = s1dVar3.slug;
            vub vubVar = P0;
            tLObject3.access_hash = s1dVar3.access_hash;
            tLObject3.stripedThumb = s1dVar3.stripedThumb;
            tLObject3.settings = tLObject.settings;
            tLObject3.flags = i4 | 4;
            z = false;
            if (rzcVar != null) {
                rzcVar.wallpaper = tLObject3;
                rzcVar.flags |= 16777216;
                getMessagesStorage().q2(rzcVar, false);
                yv7.f(this.currentAccount).k(yv7.G0, Long.valueOf(j), rzcVar);
            } else if (vubVar != null) {
                vubVar.wallpaper = tLObject3;
                vubVar.flags2 |= 128;
                getMessagesStorage().T1(vubVar, false);
                yv7 f = yv7.f(this.currentAccount);
                Boolean bool = Boolean.FALSE;
                f.k(yv7.V, vubVar, 0, bool, bool);
            }
        } else {
            tLMethod.flags |= 1;
            tLMethod.wallpaper = gj7.v1(vieVar);
            z = true;
        }
        tLMethod.flags |= 4;
        tLMethod.settings = gj7.h2(vieVar);
        return ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod, new ju0(this, j, z, str, sdVar));
    }
}
