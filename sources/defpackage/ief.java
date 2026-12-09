package defpackage;

import java.util.Iterator;
import java.util.Map;
public abstract class ief {
    public static final void a(StringBuilder sb, Iterator it, gqd gqdVar) {
        if (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            sb.append(gqd.a(entry.getKey()));
            sb.append(" : ");
            sb.append(gqd.a(entry.getValue()));
            while (it.hasNext()) {
                sb.append(",\n  ");
                Map.Entry entry2 = (Map.Entry) it.next();
                sb.append(gqd.a(entry2.getKey()));
                sb.append(" : ");
                sb.append(gqd.a(entry2.getValue()));
            }
        }
    }
}
