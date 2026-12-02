package defpackage;

import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import java.io.File;
import org.json.JSONException;
import org.json.JSONObject;
public final class j30 implements ypf {
    public long a;
    public Object b;
    public Object c;

    public j30(File file, long j, byte[] bArr) {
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

    public static j30 c(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (str.startsWith("{")) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                return new j30(jSONObject.getLong("timestamp"), jSONObject.getString("token"), jSONObject.getString("appVersion"));
            } catch (JSONException e) {
                Log.w("FirebaseMessaging", "Failed to parse token: " + e);
                return null;
            }
        }
        return new j30(0L, str, (Object) null);
    }

    public final k30 a() {
        Object obj;
        boolean z;
        if (!((xxb) this.b).p() && (obj = this.c) != null) {
            if (((xxb) this.b).b(obj) != -1) {
                z = true;
            } else {
                z = false;
            }
            w2f.f(z);
        }
        return new k30(this);
    }

    @Override
    public final dy zza() {
        long j = this.a;
        ?? obj = new Object();
        obj.c = egf.TYPE_THIN;
        nyd nydVar = new nyd((byte) 11);
        nydVar.d = ((dye) this.b).e.a();
        nydVar.b = (vgf) this.c;
        nydVar.c = Long.valueOf((SystemClock.elapsedRealtime() - j) & Long.MAX_VALUE);
        obj.e = new umf(nydVar);
        return new dy((zf4) obj, 0);
    }

    public j30() {
        this.a = 0L;
        this.b = xxb.a;
        this.c = null;
    }

    public j30(long j, Object obj, Object obj2) {
        this.b = obj;
        this.c = obj2;
        this.a = j;
    }
}
