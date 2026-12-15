package defpackage;

import java.util.Iterator;
import java.util.Map;
public abstract class fgf {
    public static final void a(StringBuilder sb, Iterator it, dsd dsdVar) {
        if (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            sb.append(dsd.a(entry.getKey()));
            sb.append(" : ");
            sb.append(dsd.a(entry.getValue()));
            while (it.hasNext()) {
                sb.append(",\n  ");
                Map.Entry entry2 = (Map.Entry) it.next();
                sb.append(dsd.a(entry2.getKey()));
                sb.append(" : ");
                sb.append(dsd.a(entry2.getValue()));
            }
        }
    }
}
