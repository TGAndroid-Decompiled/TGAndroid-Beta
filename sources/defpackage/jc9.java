package defpackage;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.URLConnection;
import java.util.Map;
import javax.net.ssl.HttpsURLConnection;
import org.json.JSONObject;
public final class jc9 extends oib implements ft4 {
    public byte a;
    public final kc9 b;
    public final Map c;
    public final ki1 d;
    public final e83 e;

    public jc9(kc9 kc9Var, Map map, ki1 ki1Var, e83 e83Var, ix2 ix2Var) {
        super(2, ix2Var);
        this.b = kc9Var;
        this.c = map;
        this.d = ki1Var;
        this.e = e83Var;
    }

    @Override
    public final ix2 create(Object obj, ix2 ix2Var) {
        return new jc9(this.b, this.c, this.d, this.e, ix2Var);
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        return ((jc9) create((dy2) obj, (ix2) obj2)).invokeSuspend(xbc.a);
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        xbc xbcVar = xbc.a;
        e83 e83Var = this.e;
        ey2 ey2Var = ey2.a;
        try {
        } catch (Exception e) {
            String message = e.getMessage();
            if (message == null) {
                message = e.toString();
            }
            this.a = (byte) 3;
            e83Var.invoke(message, this);
            if (xbcVar == ey2Var) {
            }
        }
        if (b != 0) {
            if (b != 1 && b != 2) {
                if (b == 3) {
                    k0f.b(obj);
                } else {
                    wtb.i("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
            } else {
                k0f.b(obj);
            }
        } else {
            k0f.b(obj);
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
                if (ki1Var.invoke(jSONObject, this) == ey2Var) {
                    return ey2Var;
                }
            } else {
                this.a = (byte) 2;
                e83Var.invoke("Bad response code: " + responseCode, this);
                if (xbcVar == ey2Var) {
                    return ey2Var;
                }
            }
        }
        return xbcVar;
    }
}
