package defpackage;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.URLConnection;
import java.util.Map;
import javax.net.ssl.HttpsURLConnection;
import org.json.JSONObject;
public final class ve9 extends blb implements gu4 {
    public byte a;
    public final we9 b;
    public final Map c;
    public final wi1 d;
    public final b93 e;

    public ve9(we9 we9Var, Map map, wi1 wi1Var, b93 b93Var, dy2 dy2Var) {
        super(2, dy2Var);
        this.b = we9Var;
        this.c = map;
        this.d = wi1Var;
        this.e = b93Var;
    }

    @Override
    public final dy2 create(Object obj, dy2 dy2Var) {
        return new ve9(this.b, this.c, this.d, this.e, dy2Var);
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        return ((ve9) create((yy2) obj, (dy2) obj2)).invokeSuspend(lec.a);
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        lec lecVar = lec.a;
        b93 b93Var = this.e;
        zy2 zy2Var = zy2.a;
        try {
        } catch (Exception e) {
            String message = e.getMessage();
            if (message == null) {
                message = e.toString();
            }
            this.a = (byte) 3;
            b93Var.invoke(message, this);
            if (lecVar == zy2Var) {
            }
        }
        if (b != 0) {
            if (b != 1 && b != 2) {
                if (b == 3) {
                    m3f.b(obj);
                } else {
                    rmb.g("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
            } else {
                m3f.b(obj);
            }
        } else {
            m3f.b(obj);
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
                wi1 wi1Var = this.d;
                this.a = (byte) 1;
                if (wi1Var.invoke(jSONObject, this) == zy2Var) {
                    return zy2Var;
                }
            } else {
                this.a = (byte) 2;
                b93Var.invoke("Bad response code: " + responseCode, this);
                if (lecVar == zy2Var) {
                    return zy2Var;
                }
            }
        }
        return lecVar;
    }
}
