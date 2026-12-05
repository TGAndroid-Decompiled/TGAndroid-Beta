package defpackage;

import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import java.io.File;
import org.json.JSONException;
import org.json.JSONObject;
public final class k30 implements mrf {
    public long a;
    public Object b;
    public Object c;

    public k30(File file, long j, byte[] bArr) {
        byte[] bArr2;
        this.b = file;
        this.a = j;
        if (bArr == null) {
            bArr2 = null;
        } else {
            bArr2 = (byte[]) bArr.clone();
        }
        this.c = bArr2;
    }

    public static String b(long j, String str, String str2) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("token", str);
            jSONObject.put("appVersion", str2);
            jSONObject.put("timestamp", j);
            return jSONObject.toString();
        } catch (JSONException e) {
            Log.w("FirebaseMessaging", "Failed to encode token: " + e);
            return null;
        }
    }

    public static k30 c(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (str.startsWith("{")) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                return new k30(jSONObject.getLong("timestamp"), jSONObject.getString("token"), jSONObject.getString("appVersion"));
            } catch (JSONException e) {
                Log.w("FirebaseMessaging", "Failed to parse token: " + e);
                return null;
            }
        }
        return new k30(0L, str, (Object) null);
    }

    public final l30 a() {
        Object obj;
        boolean z;
        if (!((nzb) this.b).p() && (obj = this.c) != null) {
            if (((nzb) this.b).b(obj) != -1) {
                z = true;
            } else {
                z = false;
            }
            q4f.f(z);
        }
        return new l30(this);
    }

    @Override
    public final ey zza() {
        long j = this.a;
        ?? obj = new Object();
        obj.c = shf.TYPE_THIN;
        c0e c0eVar = new c0e((byte) 11);
        c0eVar.d = ((tze) this.b).e.a();
        c0eVar.b = (jif) this.c;
        c0eVar.c = Long.valueOf((SystemClock.elapsedRealtime() - j) & Long.MAX_VALUE);
        obj.e = new iof(c0eVar);
        return new ey((jg4) obj, 0);
    }

    public k30() {
        this.a = 0L;
        this.b = nzb.a;
        this.c = null;
    }

    public k30(long j, Object obj, Object obj2) {
        this.b = obj;
        this.c = obj2;
        this.a = j;
    }
}
