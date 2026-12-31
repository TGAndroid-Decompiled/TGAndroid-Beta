package defpackage;

import java.util.Iterator;
import java.util.Map;
public abstract class agi {
    public static final void a(StringBuilder sb, Iterator it, yof yofVar) {
        if (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            sb.append(yof.a(entry.getKey()));
            sb.append(" : ");
            sb.append(yof.a(entry.getValue()));
            while (it.hasNext()) {
                sb.append(",\n  ");
                Map.Entry entry2 = (Map.Entry) it.next();
                sb.append(yof.a(entry2.getKey()));
                sb.append(" : ");
                sb.append(yof.a(entry2.getValue()));
            }
        }
    }
}
