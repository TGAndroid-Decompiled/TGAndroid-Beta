package defpackage;

import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
public final class r85 {
    public final long a;
    public final List b;
    public final long c;

    public r85(JSONObject jSONObject) {
        boolean z;
        long optLong = jSONObject.optLong("valid_until", 0L);
        this.a = optLong;
        JSONArray jSONArray = jSONObject.getJSONArray("messages");
        if (jSONArray.length() != 0 && jSONArray.length() <= 255 && optLong >= 0) {
            ArrayList arrayList = new ArrayList();
            long j = 0;
            int i = 0;
            while (i < jSONArray.length()) {
                q85 q85Var = new q85(jSONArray.getJSONObject(i));
                long j2 = q85Var.e;
                long j3 = j + j2;
                if ((j2 ^ j) < 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (z | ((j ^ j3) >= 0)) {
                    arrayList.add(q85Var);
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
            q85 q85Var = (q85) list.get(i);
            int i2 = i * 5;
            strArr[i2] = q85Var.a;
            strArr[i2 + 1] = Long.toString(q85Var.e);
            strArr[i2 + 2] = q85Var.b;
            strArr[i2 + 3] = q85Var.c;
            int i3 = i2 + 4;
            if (q85Var.f) {
                str = "1";
            } else {
                str = "0";
            }
            strArr[i3] = str;
        }
        return strArr;
    }
}
