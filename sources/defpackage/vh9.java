package defpackage;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.URLConnection;
import java.util.Map;
import javax.net.ssl.HttpsURLConnection;
import org.json.JSONObject;
public final class vh9 extends hob implements rv4 {
    public byte a;
    public final wh9 b;
    public final Map c;
    public final rj1 d;
    public final ca3 e;

    public vh9(wh9 wh9Var, Map map, rj1 rj1Var, ca3 ca3Var, dz2 dz2Var) {
        super(2, dz2Var);
        this.b = wh9Var;
        this.c = map;
        this.d = rj1Var;
        this.e = ca3Var;
    }

    @Override
    public final dz2 create(Object obj, dz2 dz2Var) {
        return new vh9(this.b, this.c, this.d, this.e, dz2Var);
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        return ((vh9) create((yz2) obj, (dz2) obj2)).invokeSuspend(mhc.a);
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        mhc mhcVar = mhc.a;
        ca3 ca3Var = this.e;
        zz2 zz2Var = zz2.a;
        try {
        } catch (Exception e) {
            String message = e.getMessage();
            if (message == null) {
                message = e.toString();
            }
            this.a = (byte) 3;
            ca3Var.invoke(message, this);
            if (mhcVar == zz2Var) {
            }
        }
        if (b != 0) {
            if (b != 1 && b != 2) {
                if (b == 3) {
                    w6f.b(obj);
                } else {
                    xpb.d("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
            } else {
                w6f.b(obj);
            }
        } else {
            w6f.b(obj);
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
                rj1 rj1Var = this.d;
                this.a = (byte) 1;
                if (rj1Var.invoke(jSONObject, this) == zz2Var) {
                    return zz2Var;
                }
            } else {
                this.a = (byte) 2;
                ca3Var.invoke("Bad response code: " + responseCode, this);
                if (mhcVar == zz2Var) {
                    return zz2Var;
                }
            }
        }
        return mhcVar;
    }
}
