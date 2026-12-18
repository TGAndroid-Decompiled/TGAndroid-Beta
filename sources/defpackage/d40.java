package defpackage;

import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import java.io.File;
import org.json.JSONException;
import org.json.JSONObject;
public final class d40 implements q4g {
    public long a;
    public Object b;
    public Object c;

    public d40(File file, long j, byte[] bArr) {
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

    public static d40 c(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (str.startsWith("{")) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                return new d40(jSONObject.getLong("timestamp"), jSONObject.getString("token"), jSONObject.getString("appVersion"));
            } catch (JSONException e) {
                Log.w("FirebaseMessaging", "Failed to parse token: " + e);
                return null;
            }
        }
        return new d40(0L, str, (Object) null);
    }

    public final e40 a() {
        Object obj;
        boolean z;
        if (!((uac) this.b).p() && (obj = this.c) != null) {
            if (((uac) this.b).b(obj) != -1) {
                z = true;
            } else {
                z = false;
            }
            nif.f(z);
        }
        return new e40(this);
    }

    @Override
    public final ty zza() {
        long j = this.a;
        ?? obj = new Object();
        obj.c = wuf.TYPE_THIN;
        r2e r2eVar = new r2e((byte) 17);
        r2eVar.d = ((wcf) this.b).e.a();
        r2eVar.b = (nvf) this.c;
        r2eVar.c = Long.valueOf((SystemClock.elapsedRealtime() - j) & Long.MAX_VALUE);
        obj.e = new m1g(r2eVar);
        return new ty((wk4) obj, 0);
    }

    public d40() {
        this.a = 0L;
        this.b = uac.a;
        this.c = null;
    }

    public d40(long j, Object obj, Object obj2) {
        this.b = obj;
        this.c = obj2;
        this.a = j;
    }
}
