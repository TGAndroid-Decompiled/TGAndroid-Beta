package defpackage;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.URLConnection;
import java.util.Map;
import javax.net.ssl.HttpsURLConnection;
import org.json.JSONObject;
public final class lr9 extends b0c implements k15 {
    public byte a;
    public final mr9 b;
    public final Map c;
    public final hl1 d;
    public final sc3 e;

    public lr9(mr9 mr9Var, Map map, hl1 hl1Var, sc3 sc3Var, p13 p13Var) {
        super(2, p13Var);
        this.b = mr9Var;
        this.c = map;
        this.d = hl1Var;
        this.e = sc3Var;
    }

    @Override
    public final p13 create(Object obj, p13 p13Var) {
        return new lr9(this.b, this.c, this.d, this.e, p13Var);
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        return ((lr9) create((k23) obj, (p13) obj2)).invokeSuspend(rde.a);
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        rde rdeVar = rde.a;
        sc3 sc3Var = this.e;
        l23 l23Var = l23.a;
        try {
        } catch (Exception e) {
            String message = e.getMessage();
            if (message == null) {
                message = e.toString();
            }
            this.a = (byte) 3;
            sc3Var.invoke(message, this);
            if (rdeVar == l23Var) {
            }
        }
        if (b != 0) {
            if (b != 1 && b != 2) {
                if (b == 3) {
                    q5h.b(obj);
                } else {
                    dld.b("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
            } else {
                q5h.b(obj);
            }
        } else {
            q5h.b(obj);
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
                hl1 hl1Var = this.d;
                this.a = (byte) 1;
                if (hl1Var.invoke(jSONObject, this) == l23Var) {
                    return l23Var;
                }
            } else {
                this.a = (byte) 2;
                sc3Var.invoke("Bad response code: " + responseCode, this);
                if (rdeVar == l23Var) {
                    return l23Var;
                }
            }
        }
        return rdeVar;
    }
}
