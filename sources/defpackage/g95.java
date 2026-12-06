package defpackage;

import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
public final class g95 {
    public final long a;
    public final List b;
    public final long c;

    public g95(JSONObject jSONObject) {
        boolean z;
        long optLong = jSONObject.optLong("valid_until", 0L);
        this.a = optLong;
        JSONArray jSONArray = jSONObject.getJSONArray("messages");
        if (jSONArray.length() != 0 && jSONArray.length() <= 255 && optLong >= 0) {
            ArrayList arrayList = new ArrayList();
            long j = 0;
            int i = 0;
            while (i < jSONArray.length()) {
                f95 f95Var = new f95(jSONArray.getJSONObject(i));
                long j2 = f95Var.e;
                long j3 = j + j2;
                if ((j2 ^ j) < 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (z | ((j ^ j3) >= 0)) {
                    arrayList.add(f95Var);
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
            f95 f95Var = (f95) list.get(i);
            int i2 = i * 5;
            strArr[i2] = f95Var.a;
            strArr[i2 + 1] = Long.toString(f95Var.e);
            strArr[i2 + 2] = f95Var.b;
            strArr[i2 + 3] = f95Var.c;
            int i3 = i2 + 4;
            if (f95Var.f) {
                str = "1";
            } else {
                str = "0";
            }
            strArr[i3] = str;
        }
        return strArr;
    }
}
