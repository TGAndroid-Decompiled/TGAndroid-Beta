package defpackage;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.URLConnection;
import java.util.Map;
import javax.net.ssl.HttpsURLConnection;
import org.json.JSONObject;
public final class tc9 extends yib implements kt4 {
    public byte a;
    public final uc9 b;
    public final Map c;
    public final ij1 d;
    public final d93 e;

    public tc9(uc9 uc9Var, Map map, ij1 ij1Var, d93 d93Var, fy2 fy2Var) {
        super(2, fy2Var);
        this.b = uc9Var;
        this.c = map;
        this.d = ij1Var;
        this.e = d93Var;
    }

    @Override
    public final fy2 create(Object obj, fy2 fy2Var) {
        return new tc9(this.b, this.c, this.d, this.e, fy2Var);
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        return ((tc9) create((az2) obj, (fy2) obj2)).invokeSuspend(icc.a);
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        icc iccVar = icc.a;
        d93 d93Var = this.e;
        bz2 bz2Var = bz2.a;
        try {
        } catch (Exception e) {
            String message = e.getMessage();
            if (message == null) {
                message = e.toString();
            }
            this.a = (byte) 3;
            d93Var.invoke(message, this);
            if (iccVar == bz2Var) {
            }
        }
        if (b != 0) {
            if (b != 1 && b != 2) {
                if (b == 3) {
                    w0f.b(obj);
                } else {
                    okb.g("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
            } else {
                w0f.b(obj);
            }
        } else {
            w0f.b(obj);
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
                ij1 ij1Var = this.d;
                this.a = (byte) 1;
                if (ij1Var.invoke(jSONObject, this) == bz2Var) {
                    return bz2Var;
                }
            } else {
                this.a = (byte) 2;
                d93Var.invoke("Bad response code: " + responseCode, this);
                if (iccVar == bz2Var) {
                    return bz2Var;
                }
            }
        }
        return iccVar;
    }
}
