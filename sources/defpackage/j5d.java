package defpackage;

import java.util.LinkedHashMap;
import java.util.Map;
public class j5d {
    public final String a;
    public final LinkedHashMap b;

    public j5d(String str) {
        if (c7f.a(str)) {
            this.a = str;
            this.b = new LinkedHashMap();
            return;
        }
        nf6.i("'name' is not a valid token.");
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
