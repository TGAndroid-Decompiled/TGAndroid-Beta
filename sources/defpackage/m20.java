package defpackage;

import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import java.io.File;
import org.json.JSONException;
import org.json.JSONObject;
public final class m20 implements dmf {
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
        if (!((qub) this.b).p() && (obj = this.c) != null) {
            if (((qub) this.b).b(obj) != -1) {
                z = true;
            } else {
                z = false;
            }
            yye.f(z);
        }
        return new n20(this);
    }

    @Override
    public final qx zza() {
        long j = this.a;
        ?? obj = new Object();
        obj.c = jcf.TYPE_THIN;
        ewd ewdVar = new ewd((byte) 10);
        ewdVar.d = ((jue) this.b).e.a();
        ewdVar.b = (adf) this.c;
        ewdVar.c = Long.valueOf((SystemClock.elapsedRealtime() - j) & Long.MAX_VALUE);
        obj.e = new zif(ewdVar);
        return new qx((f0c) obj, 0);
    }

    public m20() {
        this.a = 0L;
        this.b = qub.a;
        this.c = null;
    }

    public m20(long j, Object obj, Object obj2) {
        this.b = obj;
        this.c = obj2;
        this.a = j;
    }
}
