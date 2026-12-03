package defpackage;

import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import java.io.File;
import org.json.JSONException;
import org.json.JSONObject;
public final class j30 implements xpf {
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
        if (!((wxb) this.b).p() && (obj = this.c) != null) {
            if (((wxb) this.b).b(obj) != -1) {
                z = true;
            } else {
                z = false;
            }
            v2f.f(z);
        }
        return new k30(this);
    }

    @Override
    public final dy zza() {
        long j = this.a;
        ?? obj = new Object();
        obj.c = dgf.TYPE_THIN;
        myd mydVar = new myd((byte) 11);
        mydVar.d = ((cye) this.b).e.a();
        mydVar.b = (ugf) this.c;
        mydVar.c = Long.valueOf((SystemClock.elapsedRealtime() - j) & Long.MAX_VALUE);
        obj.e = new tmf(mydVar);
        return new dy((yf4) obj, 0);
    }

    public j30() {
        this.a = 0L;
        this.b = wxb.a;
        this.c = null;
    }

    public j30(long j, Object obj, Object obj2) {
        this.b = obj;
        this.c = obj2;
        this.a = j;
    }
}
