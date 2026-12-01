package defpackage;

import android.util.Base64OutputStream;
import java.io.ByteArrayOutputStream;
import java.util.ArrayList;
import java.util.Collection;
import java.util.concurrent.Callable;
import java.util.zip.GZIPOutputStream;
import org.json.JSONArray;
import org.json.JSONObject;
public final class mc3 implements Callable {
    public final byte a;
    public final nc3 b;

    public mc3(nc3 nc3Var, byte b) {
        this.a = b;
        this.b = nc3Var;
    }

    private final Object a() {
        String byteArrayOutputStream;
        nc3 nc3Var = this.b;
        synchronized (nc3Var) {
            ti5 ti5Var = (ti5) nc3Var.a.get();
            ArrayList b = ti5Var.b();
            ti5Var.a();
            JSONArray jSONArray = new JSONArray();
            for (int i = 0; i < b.size(); i++) {
                ga0 ga0Var = (ga0) b.get(i);
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("agent", ga0Var.a);
                jSONObject.put("dates", new JSONArray((Collection) ga0Var.b));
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
                nc3 nc3Var = this.b;
                synchronized (nc3Var) {
                    ((ti5) nc3Var.a.get()).i(System.currentTimeMillis(), ((te3) nc3Var.c.get()).a());
                }
                return null;
        }
    }
}
