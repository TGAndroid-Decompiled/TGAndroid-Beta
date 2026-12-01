package defpackage;

import java.util.LinkedHashMap;
import java.util.Map;
public class m4d {
    public final String a;
    public final LinkedHashMap b;

    public m4d(String str) {
        if (e6f.a(str)) {
            this.a = str;
            this.b = new LinkedHashMap();
            return;
        }
        te6.i("'name' is not a valid token.");
        throw null;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(this.a);
        for (Map.Entry entry : this.b.entrySet()) {
            sb.append("; ");
            sb.append((String) entry.getKey());
            String str = (String) entry.getValue();
            if (str != null && str.length() != 0) {
                sb.append("=");
                sb.append(str);
            }
        }
        return sb.toString();
    }
}
