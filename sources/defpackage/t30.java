package defpackage;

import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import java.io.File;
import org.json.JSONException;
import org.json.JSONObject;
public final class t30 implements sxf {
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
        if (!((y4c) this.b).p() && (obj = this.c) != null) {
            if (((y4c) this.b).b(obj) != -1) {
                z = true;
            } else {
                z = false;
            }
            vaf.f(z);
        }
        return new u30(this);
    }

    @Override
    public final oy zza() {
        long j = this.a;
        qac qacVar = new qac((byte) 4);
        qacVar.d = ynf.TYPE_THIN;
        b0e b0eVar = new b0e((byte) 14);
        b0eVar.d = ((y5f) this.b).e.a();
        b0eVar.b = (pof) this.c;
        b0eVar.c = Long.valueOf((SystemClock.elapsedRealtime() - j) & Long.MAX_VALUE);
        qacVar.f = new ouf(b0eVar);
        return new oy(qacVar, 0);
    }

    public t30() {
        this.a = 0L;
        this.b = y4c.a;
        this.c = null;
    }

    public t30(long j, Object obj, Object obj2) {
        this.b = obj;
        this.c = obj2;
        this.a = j;
    }
}
