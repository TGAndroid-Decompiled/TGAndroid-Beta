package defpackage;

import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import java.io.File;
import org.json.JSONException;
import org.json.JSONObject;
public final class e50 implements c7g {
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
        if (!((wcc) this.b).p() && (obj = this.c) != null) {
            if (((wcc) this.b).b(obj) != -1) {
                z = true;
            } else {
                z = false;
            }
            alf.f(z);
        }
        return new f50(this);
    }

    @Override
    public final tz zza() {
        long j = this.a;
        oic oicVar = new oic((byte) 4);
        oicVar.d = jxf.TYPE_THIN;
        g5e g5eVar = new g5e((byte) 17);
        g5eVar.d = ((jff) this.b).e.a();
        g5eVar.b = (ayf) this.c;
        g5eVar.c = Long.valueOf((SystemClock.elapsedRealtime() - j) & Long.MAX_VALUE);
        oicVar.f = new y3g(g5eVar);
        return new tz(oicVar, 0);
    }

    public e50() {
        this.a = 0L;
        this.b = wcc.a;
        this.c = null;
    }

    public e50(long j, Object obj, Object obj2) {
        this.b = obj;
        this.c = obj2;
        this.a = j;
    }
}
