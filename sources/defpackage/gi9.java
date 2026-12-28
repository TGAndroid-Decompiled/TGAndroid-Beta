package defpackage;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.URLConnection;
import java.util.Map;
import javax.net.ssl.HttpsURLConnection;
import org.json.JSONObject;
public final class gi9 extends dob implements kx4 {
    public byte a;
    public final hi9 b;
    public final Map c;
    public final wj1 d;
    public final v93 e;

    public gi9(hi9 hi9Var, Map map, wj1 wj1Var, v93 v93Var, uy2 uy2Var) {
        super(2, uy2Var);
        this.b = hi9Var;
        this.c = map;
        this.d = wj1Var;
        this.e = v93Var;
    }

    @Override
    public final uy2 create(Object obj, uy2 uy2Var) {
        return new gi9(this.b, this.c, this.d, this.e, uy2Var);
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        return ((gi9) create((pz2) obj, (uy2) obj2)).invokeSuspend(j4f.a);
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        j4f j4fVar = j4f.a;
        v93 v93Var = this.e;
        qz2 qz2Var = qz2.a;
        try {
        } catch (Exception e) {
            String message = e.getMessage();
            if (message == null) {
                message = e.toString();
            }
            this.a = (byte) 3;
            v93Var.invoke(message, this);
            if (j4fVar == qz2Var) {
            }
        }
        if (b != 0) {
            if (b != 1 && b != 2) {
                if (b == 3) {
                    gwh.b(obj);
                } else {
                    vce.b("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
            } else {
                gwh.b(obj);
            }
        } else {
            gwh.b(obj);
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
                wj1 wj1Var = this.d;
                this.a = (byte) 1;
                if (wj1Var.invoke(jSONObject, this) == qz2Var) {
                    return qz2Var;
                }
            } else {
                this.a = (byte) 2;
                v93Var.invoke("Bad response code: " + responseCode, this);
                if (j4fVar == qz2Var) {
                    return qz2Var;
                }
            }
        }
        return j4fVar;
    }
}
