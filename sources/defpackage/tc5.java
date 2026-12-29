package defpackage;

import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
public final class tc5 {
    public final long a;
    public final List b;
    public final long c;

    public tc5(JSONObject jSONObject) {
        boolean z;
        long optLong = jSONObject.optLong("valid_until", 0L);
        this.a = optLong;
        JSONArray jSONArray = jSONObject.getJSONArray("messages");
        if (jSONArray.length() != 0 && jSONArray.length() <= 255 && optLong >= 0) {
            ArrayList arrayList = new ArrayList();
            long j = 0;
            int i = 0;
            while (i < jSONArray.length()) {
                sc5 sc5Var = new sc5(jSONArray.getJSONObject(i));
                long j2 = sc5Var.e;
                long j3 = j + j2;
                if ((j2 ^ j) < 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (z | ((j ^ j3) >= 0)) {
                    arrayList.add(sc5Var);
                    i++;
                    j = j3;
                } else {
                    throw new ArithmeticException();
                }
            }
            this.c = j;
            this.b = DesugarCollections.unmodifiableList(arrayList);
            return;
        }
        throw new JSONException("Invalid transaction");
    }

    public final String[] a() {
        String str;
        List list = this.b;
        String[] strArr = new String[list.size() * 5];
        for (int i = 0; i < list.size(); i++) {
            sc5 sc5Var = (sc5) list.get(i);
            int i2 = i * 5;
            strArr[i2] = sc5Var.a;
            strArr[i2 + 1] = Long.toString(sc5Var.e);
            strArr[i2 + 2] = sc5Var.b;
            strArr[i2 + 3] = sc5Var.c;
            int i3 = i2 + 4;
            if (sc5Var.f) {
                str = "1";
            } else {
                str = "0";
            }
            strArr[i3] = str;
        }
        return strArr;
    }
}
