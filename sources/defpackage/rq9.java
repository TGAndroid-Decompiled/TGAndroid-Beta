package defpackage;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.URLConnection;
import java.util.Map;
import javax.net.ssl.HttpsURLConnection;
import org.json.JSONObject;
public final class rq9 extends bzb implements o15 {
    public byte a;
    public final sq9 b;
    public final Map c;
    public final ll1 d;
    public final yc3 e;

    public rq9(sq9 sq9Var, Map map, ll1 ll1Var, yc3 yc3Var, v13 v13Var) {
        super(2, v13Var);
        this.b = sq9Var;
        this.c = map;
        this.d = ll1Var;
        this.e = yc3Var;
    }

    @Override
    public final v13 create(Object obj, v13 v13Var) {
        return new rq9(this.b, this.c, this.d, this.e, v13Var);
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        return ((rq9) create((q23) obj, (v13) obj2)).invokeSuspend(etc.a);
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        etc etcVar = etc.a;
        yc3 yc3Var = this.e;
        r23 r23Var = r23.a;
        try {
        } catch (Exception e) {
            String message = e.getMessage();
            if (message == null) {
                message = e.toString();
            }
            this.a = (byte) 3;
            yc3Var.invoke(message, this);
            if (etcVar == r23Var) {
            }
        }
        if (b != 0) {
            if (b != 1 && b != 2) {
                if (b == 3) {
                    blf.b(obj);
                } else {
                    qac.g("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
            } else {
                blf.b(obj);
            }
        } else {
            blf.b(obj);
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
                ll1 ll1Var = this.d;
                this.a = (byte) 1;
                if (ll1Var.invoke(jSONObject, this) == r23Var) {
                    return r23Var;
                }
            } else {
                this.a = (byte) 2;
                yc3Var.invoke("Bad response code: " + responseCode, this);
                if (etcVar == r23Var) {
                    return r23Var;
                }
            }
        }
        return etcVar;
    }
}
