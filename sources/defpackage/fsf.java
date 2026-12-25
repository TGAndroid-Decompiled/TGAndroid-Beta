package defpackage;

import java.util.Iterator;
import java.util.Map;
public abstract class fsf {
    public static final void a(StringBuilder sb, Iterator it, bvd bvdVar) {
        if (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            sb.append(bvd.a(entry.getKey()));
            sb.append(" : ");
            sb.append(bvd.a(entry.getValue()));
            while (it.hasNext()) {
                sb.append(",\n  ");
                Map.Entry entry2 = (Map.Entry) it.next();
                sb.append(bvd.a(entry2.getKey()));
                sb.append(" : ");
                sb.append(bvd.a(entry2.getValue()));
            }
        }
    }
}
