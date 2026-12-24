package defpackage;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.URLConnection;
import java.util.Map;
import javax.net.ssl.HttpsURLConnection;
import org.json.JSONObject;
public final class rr9 extends i0c implements q15 {
    public byte a;
    public final sr9 b;
    public final Map c;
    public final nl1 d;
    public final ad3 e;

    public rr9(sr9 sr9Var, Map map, nl1 nl1Var, ad3 ad3Var, x13 x13Var) {
        super(2, x13Var);
        this.b = sr9Var;
        this.c = map;
        this.d = nl1Var;
        this.e = ad3Var;
    }

    @Override
    public final x13 create(Object obj, x13 x13Var) {
        return new rr9(this.b, this.c, this.d, this.e, x13Var);
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        return ((rr9) create((s23) obj, (x13) obj2)).invokeSuspend(nuc.a);
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        nuc nucVar = nuc.a;
        ad3 ad3Var = this.e;
        t23 t23Var = t23.a;
        try {
        } catch (Exception e) {
            String message = e.getMessage();
            if (message == null) {
                message = e.toString();
            }
            this.a = (byte) 3;
            ad3Var.invoke(message, this);
            if (nucVar == t23Var) {
            }
        }
        if (b != 0) {
            if (b != 1 && b != 2) {
                if (b == 3) {
                    jmf.b(obj);
                } else {
                    w5c.h("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
            } else {
                jmf.b(obj);
            }
        } else {
            jmf.b(obj);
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
                nl1 nl1Var = this.d;
                this.a = (byte) 1;
                if (nl1Var.invoke(jSONObject, this) == t23Var) {
                    return t23Var;
                }
            } else {
                this.a = (byte) 2;
                ad3Var.invoke("Bad response code: " + responseCode, this);
                if (nucVar == t23Var) {
                    return t23Var;
                }
            }
        }
        return nucVar;
    }
}
