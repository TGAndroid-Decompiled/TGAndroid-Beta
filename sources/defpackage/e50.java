package defpackage;

import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import java.io.File;
import org.json.JSONException;
import org.json.JSONObject;
public final class e50 implements t5g {
    public long a;
    public Object b;
    public Object c;

    public e50(File file, long j, byte[] bArr) {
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

    public static e50 c(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (str.startsWith("{")) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                return new e50(jSONObject.getLong("timestamp"), jSONObject.getString("token"), jSONObject.getString("appVersion"));
            } catch (JSONException e) {
                Log.w("FirebaseMessaging", "Failed to parse token: " + e);
                return null;
            }
        }
        return new e50(0L, str, (Object) null);
    }

    public final f50 a() {
        Object obj;
        boolean z;
        if (!((lbc) this.b).p() && (obj = this.c) != null) {
            if (((lbc) this.b).b(obj) != -1) {
                z = true;
            } else {
                z = false;
            }
            tjf.f(z);
        }
        return new f50(this);
    }

    @Override
    public final tz zza() {
        long j = this.a;
        ehc ehcVar = new ehc((byte) 4);
        ehcVar.d = awf.TYPE_THIN;
        x3e x3eVar = new x3e((byte) 17);
        x3eVar.d = ((aef) this.b).e.a();
        x3eVar.b = (rwf) this.c;
        x3eVar.c = Long.valueOf((SystemClock.elapsedRealtime() - j) & Long.MAX_VALUE);
        ehcVar.f = new p2g(x3eVar);
        return new tz(ehcVar, 0);
    }

    public e50() {
        this.a = 0L;
        this.b = lbc.a;
        this.c = null;
    }

    public e50(long j, Object obj, Object obj2) {
        this.b = obj;
        this.c = obj2;
        this.a = j;
    }
}
