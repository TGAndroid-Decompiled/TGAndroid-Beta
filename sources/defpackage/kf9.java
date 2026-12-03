package defpackage;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.URLConnection;
import java.util.Map;
import javax.net.ssl.HttpsURLConnection;
import org.json.JSONObject;
public final class kf9 extends tlb implements zu4 {
    public byte a;
    public final lf9 b;
    public final Map c;
    public final jj1 d;
    public final u93 e;

    public kf9(lf9 lf9Var, Map map, jj1 jj1Var, u93 u93Var, wy2 wy2Var) {
        super(2, wy2Var);
        this.b = lf9Var;
        this.c = map;
        this.d = jj1Var;
        this.e = u93Var;
    }

    @Override
    public final wy2 create(Object obj, wy2 wy2Var) {
        return new kf9(this.b, this.c, this.d, this.e, wy2Var);
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        return ((kf9) create((rz2) obj, (wy2) obj2)).invokeSuspend(ffc.a);
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        ffc ffcVar = ffc.a;
        u93 u93Var = this.e;
        sz2 sz2Var = sz2.a;
        try {
        } catch (Exception e) {
            String message = e.getMessage();
            if (message == null) {
                message = e.toString();
            }
            this.a = (byte) 3;
            u93Var.invoke(message, this);
            if (ffcVar == sz2Var) {
            }
        }
        if (b != 0) {
            if (b != 1 && b != 2) {
                if (b == 3) {
                    j4f.b(obj);
                } else {
                    jnb.g("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
            } else {
                j4f.b(obj);
            }
        } else {
            j4f.b(obj);
            URLConnection openConnection = this.b.a().openConnection();
            openConnection.getClass();
            HttpsURLConnection httpsURLConnection = (HttpsURLConnection) openConnection;
            httpsURLConnection.setRequestMethod("GET");
            httpsURLConnection.setRequestProperty("Accept", "application/json");
            for (Map.Entry entry : this.c.entrySet()) {
                httpsURLConnection.setRequestProperty((String) entry.getKey(), (String) entry.getValue());
            }
            int responseCode = httpsURLConnection.getResponseCode();
            if (responseCode == 200) {
                InputStream inputStream = httpsURLConnection.getInputStream();
                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream));
                StringBuilder sb = new StringBuilder();
                while (true) {
                    String readLine = bufferedReader.readLine();
                    if (readLine == null) {
                        break;
                    }
                    sb.append(readLine);
                }
                bufferedReader.close();
                inputStream.close();
                JSONObject jSONObject = new JSONObject(sb.toString());
                jj1 jj1Var = this.d;
                this.a = (byte) 1;
                if (jj1Var.invoke(jSONObject, this) == sz2Var) {
                    return sz2Var;
                }
            } else {
                this.a = (byte) 2;
                u93Var.invoke("Bad response code: " + responseCode, this);
                if (ffcVar == sz2Var) {
                    return sz2Var;
                }
            }
        }
        return ffcVar;
    }
}
