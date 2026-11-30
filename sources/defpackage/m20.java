package defpackage;

import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import java.io.File;
import org.json.JSONException;
import org.json.JSONObject;
public final class m20 implements vnf {
    public long a;
    public Object b;
    public Object c;

    public m20(File file, long j, byte[] bArr) {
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

    public static m20 c(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (str.startsWith("{")) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                return new m20(jSONObject.getLong("timestamp"), jSONObject.getString("token"), jSONObject.getString("appVersion"));
            } catch (JSONException e) {
                Log.w("FirebaseMessaging", "Failed to parse token: " + e);
                return null;
            }
        }
        return new m20(0L, str, (Object) null);
    }

    public final n20 a() {
        Object obj;
        boolean z;
        if (!((xvb) this.b).p() && (obj = this.c) != null) {
            if (((xvb) this.b).b(obj) != -1) {
                z = true;
            } else {
                z = false;
            }
            u0f.f(z);
        }
        return new n20(this);
    }

    @Override
    public final qx zza() {
        long j = this.a;
        ?? obj = new Object();
        obj.c = bef.TYPE_THIN;
        jwd jwdVar = new jwd((byte) 11);
        jwdVar.d = ((cwe) this.b).e.a();
        jwdVar.b = (sef) this.c;
        jwdVar.c = Long.valueOf((SystemClock.elapsedRealtime() - j) & Long.MAX_VALUE);
        obj.e = new rkf(jwdVar);
        return new qx((ie4) obj, 0);
    }

    public m20() {
        this.a = 0L;
        this.b = xvb.a;
        this.c = null;
    }

    public m20(long j, Object obj, Object obj2) {
        this.b = obj;
        this.c = obj2;
        this.a = j;
    }
}
