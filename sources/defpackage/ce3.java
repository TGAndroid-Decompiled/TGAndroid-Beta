package defpackage;

import android.util.Base64OutputStream;
import java.io.ByteArrayOutputStream;
import java.util.ArrayList;
import java.util.Collection;
import java.util.concurrent.Callable;
import java.util.zip.GZIPOutputStream;
import org.json.JSONArray;
import org.json.JSONObject;
public final class ce3 implements Callable {
    public final byte a;
    public final de3 b;

    public ce3(de3 de3Var, byte b) {
        this.a = b;
        this.b = de3Var;
    }

    private final Object a() {
        String byteArrayOutputStream;
        de3 de3Var = this.b;
        synchronized (de3Var) {
            dm5 dm5Var = (dm5) de3Var.a.get();
            ArrayList b = dm5Var.b();
            dm5Var.a();
            JSONArray jSONArray = new JSONArray();
            for (int i = 0; i < b.size(); i++) {
                fb0 fb0Var = (fb0) b.get(i);
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("agent", fb0Var.a);
                jSONObject.put("dates", new JSONArray((Collection) fb0Var.b));
                jSONArray.put(jSONObject);
            }
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("heartbeats", jSONArray);
            jSONObject2.put("version", "2");
            ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
            Base64OutputStream base64OutputStream = new Base64OutputStream(byteArrayOutputStream2, 11);
            GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(base64OutputStream);
            try {
                gZIPOutputStream.write(jSONObject2.toString().getBytes("UTF-8"));
                gZIPOutputStream.close();
                base64OutputStream.close();
                byteArrayOutputStream = byteArrayOutputStream2.toString("UTF-8");
            } catch (Throwable th) {
                try {
                    gZIPOutputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        }
        return byteArrayOutputStream;
    }

    @Override
    public final Object call() {
        switch (this.a) {
            case 0:
                return a();
            default:
                de3 de3Var = this.b;
                synchronized (de3Var) {
                    ((dm5) de3Var.a.get()).i(System.currentTimeMillis(), ((ig3) de3Var.c.get()).a());
                }
                return null;
        }
    }
}
