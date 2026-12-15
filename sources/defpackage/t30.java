package defpackage;

import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import java.io.File;
import org.json.JSONException;
import org.json.JSONObject;
public final class t30 implements wtf {
    public long a;
    public Object b;
    public Object c;

    public t30(File file, long j, byte[] bArr) {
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

    public static t30 c(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (str.startsWith("{")) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                return new t30(jSONObject.getLong("timestamp"), jSONObject.getString("token"), jSONObject.getString("appVersion"));
            } catch (JSONException e) {
                Log.w("FirebaseMessaging", "Failed to parse token: " + e);
                return null;
            }
        }
        return new t30(0L, str, (Object) null);
    }

    public final u30 a() {
        Object obj;
        boolean z;
        if (!((a2c) this.b).p() && (obj = this.c) != null) {
            if (((a2c) this.b).b(obj) != -1) {
                z = true;
            } else {
                z = false;
            }
            a7f.f(z);
        }
        return new u30(this);
    }

    @Override
    public final oy zza() {
        long j = this.a;
        ?? obj = new Object();
        obj.c = bkf.TYPE_THIN;
        pxd pxdVar = new pxd((byte) 13);
        pxdVar.d = ((b2f) this.b).e.a();
        pxdVar.b = (skf) this.c;
        pxdVar.c = Long.valueOf((SystemClock.elapsedRealtime() - j) & Long.MAX_VALUE);
        obj.e = new sqf(pxdVar);
        return new oy((eh4) obj, 0);
    }

    public t30() {
        this.a = 0L;
        this.b = a2c.a;
        this.c = null;
    }

    public t30(long j, Object obj, Object obj2) {
        this.b = obj;
        this.c = obj2;
        this.a = j;
    }
}
