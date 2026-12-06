package defpackage;

import java.util.Iterator;
import java.util.Map;
public abstract class odf {
    public static final void a(StringBuilder sb, Iterator it, npd npdVar) {
        if (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            sb.append(npd.a(entry.getKey()));
            sb.append(" : ");
            sb.append(npd.a(entry.getValue()));
            while (it.hasNext()) {
                sb.append(",\n  ");
                Map.Entry entry2 = (Map.Entry) it.next();
                sb.append(npd.a(entry2.getKey()));
                sb.append(" : ");
                sb.append(npd.a(entry2.getValue()));
            }
        }
    }
}
