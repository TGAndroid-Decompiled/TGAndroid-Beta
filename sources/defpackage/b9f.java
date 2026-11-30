package defpackage;

import java.util.Iterator;
import java.util.Map;
public abstract class b9f {
    public static final void a(StringBuilder sb, Iterator it, pld pldVar) {
        if (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            sb.append(pld.a(entry.getKey()));
            sb.append(" : ");
            sb.append(pld.a(entry.getValue()));
            while (it.hasNext()) {
                sb.append(",\n  ");
                Map.Entry entry2 = (Map.Entry) it.next();
                sb.append(pld.a(entry2.getKey()));
                sb.append(" : ");
                sb.append(pld.a(entry2.getValue()));
            }
        }
    }
}
