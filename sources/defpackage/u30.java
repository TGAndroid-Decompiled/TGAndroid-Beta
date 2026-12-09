package defpackage;

import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import java.io.File;
import org.json.JSONException;
import org.json.JSONObject;
public final class u30 implements lsf {
    public long a;
    public Object b;
    public Object c;

    public u30(File file, long j, byte[] bArr) {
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

    public static u30 c(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (str.startsWith("{")) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                return new u30(jSONObject.getLong("timestamp"), jSONObject.getString("token"), jSONObject.getString("appVersion"));
            } catch (JSONException e) {
                Log.w("FirebaseMessaging", "Failed to parse token: " + e);
                return null;
            }
        }
        return new u30(0L, str, (Object) null);
    }

    public final v30 a() {
        Object obj;
        boolean z;
        if (!((o0c) this.b).p() && (obj = this.c) != null) {
            if (((o0c) this.b).b(obj) != -1) {
                z = true;
            } else {
                z = false;
            }
            p5f.f(z);
        }
        return new v30(this);
    }

    @Override
    public final oy zza() {
        long j = this.a;
        ?? obj = new Object();
        obj.c = rif.TYPE_THIN;
        z0e z0eVar = new z0e((byte) 11);
        z0eVar.d = ((r0f) this.b).e.a();
        z0eVar.b = (ijf) this.c;
        z0eVar.c = Long.valueOf((SystemClock.elapsedRealtime() - j) & Long.MAX_VALUE);
        obj.e = new hpf(z0eVar);
        return new oy((rg4) obj, 0);
    }

    public u30() {
        this.a = 0L;
        this.b = o0c.a;
        this.c = null;
    }

    public u30(long j, Object obj, Object obj2) {
        this.b = obj;
        this.c = obj2;
        this.a = j;
    }
}
