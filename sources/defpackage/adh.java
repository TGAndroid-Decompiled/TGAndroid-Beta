package defpackage;

import java.util.Iterator;
import java.util.Map;
public abstract class adh {
    public static final void a(StringBuilder sb, Iterator it, qff qffVar) {
        if (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            sb.append(qff.a(entry.getKey()));
            sb.append(" : ");
            sb.append(qff.a(entry.getValue()));
            while (it.hasNext()) {
                sb.append(",\n  ");
                Map.Entry entry2 = (Map.Entry) it.next();
                sb.append(qff.a(entry2.getKey()));
                sb.append(" : ");
                sb.append(qff.a(entry2.getValue()));
            }
        }
    }
}
