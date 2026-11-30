package defpackage;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.URLConnection;
import java.util.Map;
import javax.net.ssl.HttpsURLConnection;
import org.json.JSONObject;
public final class qd9 extends vjb implements kt4 {
    public byte a;
    public final rd9 b;
    public final Map c;
    public final ki1 d;
    public final h83 e;

    public qd9(rd9 rd9Var, Map map, ki1 ki1Var, h83 h83Var, kx2 kx2Var) {
        super(2, kx2Var);
        this.b = rd9Var;
        this.c = map;
        this.d = ki1Var;
        this.e = h83Var;
    }

    @Override
    public final kx2 create(Object obj, kx2 kx2Var) {
        return new qd9(this.b, this.c, this.d, this.e, kx2Var);
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        return ((qd9) create((fy2) obj, (kx2) obj2)).invokeSuspend(edc.a);
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        edc edcVar = edc.a;
        h83 h83Var = this.e;
        gy2 gy2Var = gy2.a;
        try {
        } catch (Exception e) {
            String message = e.getMessage();
            if (message == null) {
                message = e.toString();
            }
            this.a = (byte) 3;
            h83Var.invoke(message, this);
            if (edcVar == gy2Var) {
            }
        }
        if (b != 0) {
            if (b != 1 && b != 2) {
                if (b == 3) {
                    e2f.b(obj);
                } else {
                    llb.g("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
            } else {
                e2f.b(obj);
            }
        } else {
            e2f.b(obj);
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
                ki1 ki1Var = this.d;
                this.a = (byte) 1;
                if (ki1Var.invoke(jSONObject, this) == gy2Var) {
                    return gy2Var;
                }
            } else {
                this.a = (byte) 2;
                h83Var.invoke("Bad response code: " + responseCode, this);
                if (edcVar == gy2Var) {
                    return gy2Var;
                }
            }
        }
        return edcVar;
    }
}
