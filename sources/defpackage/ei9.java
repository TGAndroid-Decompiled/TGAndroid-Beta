package defpackage;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.URLConnection;
import java.util.Map;
import javax.net.ssl.HttpsURLConnection;
import org.json.JSONObject;
public final class ei9 extends lob implements tv4 {
    public byte a;
    public final fi9 b;
    public final Map c;
    public final tj1 d;
    public final ea3 e;

    public ei9(fi9 fi9Var, Map map, tj1 tj1Var, ea3 ea3Var, gz2 gz2Var) {
        super(2, gz2Var);
        this.b = fi9Var;
        this.c = map;
        this.d = tj1Var;
        this.e = ea3Var;
    }

    @Override
    public final gz2 create(Object obj, gz2 gz2Var) {
        return new ei9(this.b, this.c, this.d, this.e, gz2Var);
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        return ((ei9) create((b03) obj, (gz2) obj2)).invokeSuspend(whc.a);
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        whc whcVar = whc.a;
        ea3 ea3Var = this.e;
        c03 c03Var = c03.a;
        try {
        } catch (Exception e) {
            String message = e.getMessage();
            if (message == null) {
                message = e.toString();
            }
            this.a = (byte) 3;
            ea3Var.invoke(message, this);
            if (whcVar == c03Var) {
            }
        }
        if (b != 0) {
            if (b != 1 && b != 2) {
                if (b == 3) {
                    f7f.b(obj);
                } else {
                    bqb.d("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
            } else {
                f7f.b(obj);
            }
        } else {
            f7f.b(obj);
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
                tj1 tj1Var = this.d;
                this.a = (byte) 1;
                if (tj1Var.invoke(jSONObject, this) == c03Var) {
                    return c03Var;
                }
            } else {
                this.a = (byte) 2;
                ea3Var.invoke("Bad response code: " + responseCode, this);
                if (whcVar == c03Var) {
                    return c03Var;
                }
            }
        }
        return whcVar;
    }
}
