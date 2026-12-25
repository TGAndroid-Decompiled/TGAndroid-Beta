package defpackage;

import android.content.SharedPreferences;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_account_getSavedRingtones;
public final class i3a {
    public static volatile long g;
    public static volatile long h;
    public static final HashSet i = new HashSet(Arrays.asList("audio/mpeg3", "audio/mpeg", "audio/ogg", "audio/m4a"));
    public final long a;
    public final int c;
    public int d;
    public boolean f;
    public String b = null;
    public final ArrayList e = new ArrayList();

    public i3a(int i2) {
        this.c = i2;
        this.a = yuc.h(i2).n;
        SharedPreferences d = d();
        try {
            g = d.getLong("hash", 0L);
            h = d.getLong("lastReload", 0L);
        } catch (Exception e) {
            rk4.g(e, true);
        }
        cn.g3(new g3a(this, (byte) 0));
    }

    public final void a(TLRPC.Document document) {
        if (document == null || c(document.id) != null) {
            return;
        }
        ?? obj = new Object();
        obj.a = document;
        int i2 = this.d;
        this.d = i2 + 1;
        obj.c = i2;
        obj.d = false;
        this.e.add(obj);
        h();
    }

    public final void b() {
        if (!this.f) {
            f(true);
            this.f = true;
        }
        Utilities.e.b(new qy9(this, new ArrayList(this.e), (byte) 5));
    }

    public final TLRPC.Document c(long j) {
        ArrayList arrayList = this.e;
        if (!this.f) {
            f(true);
            this.f = true;
        }
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            try {
                if (arrayList.get(i2) != null && ((h3a) arrayList.get(i2)).a != null && ((h3a) arrayList.get(i2)).a.id == j) {
                    return ((h3a) arrayList.get(i2)).a;
                }
            } catch (Exception e) {
                rk4.g(e, true);
                return null;
            }
        }
        return null;
    }

    public final SharedPreferences d() {
        if (this.b == null) {
            this.b = "ringtones_pref_" + this.a;
        }
        return a.b.getSharedPreferences(this.b, 0);
    }

    public final String e(long j) {
        if (!this.f) {
            f(true);
            this.f = true;
        }
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.e;
            if (i2 < arrayList.size()) {
                if (((h3a) arrayList.get(i2)).a != null && ((h3a) arrayList.get(i2)).a.id == j) {
                    if (!TextUtils.isEmpty(((h3a) arrayList.get(i2)).b)) {
                        return ((h3a) arrayList.get(i2)).b;
                    }
                    mk4.I(this.c);
                    return mk4.L(((h3a) arrayList.get(i2)).a).toString();
                }
                i2++;
            } else {
                return "NoSound";
            }
        }
    }

    public final void f(boolean z) {
        SharedPreferences d = d();
        int i2 = d.getInt("count", 0);
        ArrayList arrayList = this.e;
        arrayList.clear();
        for (int i3 = 0; i3 < i2; i3++) {
            String string = d.getString("tone_document" + i3, "");
            String string2 = d.getString("tone_local_path" + i3, "");
            SerializedData serializedData = new SerializedData(Utilities.v(string));
            try {
                TLRPC.Document TLdeserialize = TLRPC.Document.TLdeserialize(serializedData, serializedData.readInt32(true), true);
                ?? obj = new Object();
                obj.a = TLdeserialize;
                obj.b = string2;
                int i4 = this.d;
                this.d = i4 + 1;
                obj.c = i4;
                arrayList.add(obj);
            } catch (Throwable th) {
                boolean z2 = e41.a;
                rk4.g(th, true);
            }
        }
        if (z) {
            cn.g3(new g3a(this, (byte) 1));
        }
    }

    public final void g(boolean z) {
        boolean z2;
        if (!z && System.currentTimeMillis() - h <= 86400000) {
            z2 = false;
        } else {
            z2 = true;
        }
        TLMethod_account_getSavedRingtones tLMethod_account_getSavedRingtones = new TLMethod_account_getSavedRingtones();
        tLMethod_account_getSavedRingtones.hash = g;
        if (z2) {
            ConnectionsManager.getInstance(this.c).sendRequest(tLMethod_account_getSavedRingtones, new qk5(this, (byte) 27));
            return;
        }
        if (!this.f) {
            f(true);
            this.f = true;
        }
        b();
    }

    public final void h() {
        SharedPreferences d = d();
        d.edit().clear().apply();
        SharedPreferences.Editor edit = d.edit();
        int i2 = 0;
        int i3 = 0;
        while (true) {
            ArrayList arrayList = this.e;
            if (i2 < arrayList.size()) {
                if (!((h3a) arrayList.get(i2)).d) {
                    i3++;
                    TLRPC.Document document = ((h3a) arrayList.get(i2)).a;
                    String str = ((h3a) arrayList.get(i2)).b;
                    SerializedData serializedData = new SerializedData(document.getObjectSize());
                    document.serializeToStream(serializedData);
                    edit.putString("tone_document" + i2, Utilities.f(serializedData.toByteArray()));
                    if (str != null) {
                        edit.putString("tone_local_path" + i2, str);
                    }
                }
                i2++;
            } else {
                edit.putInt("count", i3);
                edit.apply();
                v28.f(this.c).k(v28.n5, new Object[0]);
                return;
            }
        }
    }
}
