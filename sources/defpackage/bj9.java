package defpackage;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.URLConnection;
import java.util.Map;
import javax.net.ssl.HttpsURLConnection;
import org.json.JSONObject;
public final class bj9 extends dqb implements hw4 {
    public byte a;
    public final cj9 b;
    public final Map c;
    public final uj1 d;
    public final qa3 e;

    public bj9(cj9 cj9Var, Map map, uj1 uj1Var, qa3 qa3Var, qz2 qz2Var) {
        super(2, qz2Var);
        this.b = cj9Var;
        this.c = map;
        this.d = uj1Var;
        this.e = qa3Var;
    }

    @Override
    public final qz2 create(Object obj, qz2 qz2Var) {
        return new bj9(this.b, this.c, this.d, this.e, qz2Var);
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        return ((bj9) create((l03) obj, (qz2) obj2)).invokeSuspend(ojc.a);
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        ojc ojcVar = ojc.a;
        qa3 qa3Var = this.e;
        m03 m03Var = m03.a;
        try {
        } catch (Exception e) {
            String message = e.getMessage();
            if (message == null) {
                message = e.toString();
            }
            this.a = (byte) 3;
            qa3Var.invoke(message, this);
            if (ojcVar == m03Var) {
            }
        }
        if (b != 0) {
            if (b != 1 && b != 2) {
                if (b == 3) {
                    c9f.b(obj);
                } else {
                    trb.b("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
            } else {
                c9f.b(obj);
            }
        } else {
            c9f.b(obj);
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
                uj1 uj1Var = this.d;
                this.a = (byte) 1;
                if (uj1Var.invoke(jSONObject, this) == m03Var) {
                    return m03Var;
                }
            } else {
                this.a = (byte) 2;
                qa3Var.invoke("Bad response code: " + responseCode, this);
                if (ojcVar == m03Var) {
                    return m03Var;
                }
            }
        }
        return ojcVar;
    }
}
