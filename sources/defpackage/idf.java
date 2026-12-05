package defpackage;

import java.util.Iterator;
import java.util.Map;
public abstract class idf {
    public static final void a(StringBuilder sb, Iterator it, ipd ipdVar) {
        if (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            sb.append(ipd.a(entry.getKey()));
            sb.append(" : ");
            sb.append(ipd.a(entry.getValue()));
            while (it.hasNext()) {
                sb.append(",\n  ");
                Map.Entry entry2 = (Map.Entry) it.next();
                sb.append(ipd.a(entry2.getKey()));
                sb.append(" : ");
                sb.append(ipd.a(entry2.getValue()));
            }
        }
    }
}
