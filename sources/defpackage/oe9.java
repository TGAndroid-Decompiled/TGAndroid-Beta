package defpackage;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.URLConnection;
import java.util.Map;
import javax.net.ssl.HttpsURLConnection;
import org.json.JSONObject;
public final class oe9 extends ajb implements vu4 {
    public byte a;
    public final pe9 b;
    public final Map c;
    public final gj1 d;
    public final h83 e;

    public oe9(pe9 pe9Var, Map map, gj1 gj1Var, h83 h83Var, hx2 hx2Var) {
        super(2, hx2Var);
        this.b = pe9Var;
        this.c = map;
        this.d = gj1Var;
        this.e = h83Var;
    }

    @Override
    public final hx2 create(Object obj, hx2 hx2Var) {
        return new oe9(this.b, this.c, this.d, this.e, hx2Var);
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        return ((oe9) create((cy2) obj, (hx2) obj2)).invokeSuspend(fgf.a);
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        fgf fgfVar = fgf.a;
        h83 h83Var = this.e;
        dy2 dy2Var = dy2.a;
        try {
        } catch (Exception e) {
            String message = e.getMessage();
            if (message == null) {
                message = e.toString();
            }
            this.a = (byte) 3;
            h83Var.invoke(message, this);
            if (fgfVar == dy2Var) {
            }
        }
        if (b != 0) {
            if (b != 1 && b != 2) {
                if (b == 3) {
                    x7i.b(obj);
                } else {
                    une.b("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
            } else {
                x7i.b(obj);
            }
        } else {
            x7i.b(obj);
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
                gj1 gj1Var = this.d;
                this.a = (byte) 1;
                if (gj1Var.invoke(jSONObject, this) == dy2Var) {
                    return dy2Var;
                }
            } else {
                this.a = (byte) 2;
                h83Var.invoke("Bad response code: " + responseCode, this);
                if (fgfVar == dy2Var) {
                    return dy2Var;
                }
            }
        }
        return fgfVar;
    }
}
