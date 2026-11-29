package defpackage;

import java.util.Iterator;
import java.util.Map;
public abstract class t7f {
    public static final void a(StringBuilder sb, Iterator it, jkd jkdVar) {
        if (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            sb.append(jkd.a(entry.getKey()));
            sb.append(" : ");
            sb.append(jkd.a(entry.getValue()));
            while (it.hasNext()) {
                sb.append(",\n  ");
                Map.Entry entry2 = (Map.Entry) it.next();
                sb.append(jkd.a(entry2.getKey()));
                sb.append(" : ");
                sb.append(jkd.a(entry2.getValue()));
            }
        }
    }
}
