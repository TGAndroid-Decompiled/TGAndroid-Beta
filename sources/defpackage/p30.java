package defpackage;

import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import java.io.File;
import org.json.JSONException;
import org.json.JSONObject;
public final class p30 implements srf {
    public long a;
    public Object b;
    public Object c;

    public p30(File file, long j, byte[] bArr) {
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

    public static p30 c(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (str.startsWith("{")) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                return new p30(jSONObject.getLong("timestamp"), jSONObject.getString("token"), jSONObject.getString("appVersion"));
            } catch (JSONException e) {
                Log.w("FirebaseMessaging", "Failed to parse token: " + e);
                return null;
            }
        }
        return new p30(0L, str, (Object) null);
    }

    public final q30 a() {
        Object obj;
        boolean z;
        if (!((uzb) this.b).p() && (obj = this.c) != null) {
            if (((uzb) this.b).b(obj) != -1) {
                z = true;
            } else {
                z = false;
            }
            u4f.f(z);
        }
        return new q30(this);
    }

    @Override
    public final jy zza() {
        long j = this.a;
        ?? obj = new Object();
        obj.c = yhf.TYPE_THIN;
        g0e g0eVar = new g0e((byte) 11);
        g0eVar.d = ((xze) this.b).e.a();
        g0eVar.b = (pif) this.c;
        g0eVar.c = Long.valueOf((SystemClock.elapsedRealtime() - j) & Long.MAX_VALUE);
        obj.e = new oof(g0eVar);
        return new jy((ng4) obj, 0);
    }

    public p30() {
        this.a = 0L;
        this.b = uzb.a;
        this.c = null;
    }

    public p30(long j, Object obj, Object obj2) {
        this.b = obj;
        this.c = obj2;
        this.a = j;
    }
}
