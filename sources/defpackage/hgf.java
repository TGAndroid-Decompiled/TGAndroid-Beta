package defpackage;

import java.util.Iterator;
import java.util.Map;
public abstract class hgf {
    public static final void a(StringBuilder sb, Iterator it, fsd fsdVar) {
        if (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            sb.append(fsd.a(entry.getKey()));
            sb.append(" : ");
            sb.append(fsd.a(entry.getValue()));
            while (it.hasNext()) {
                sb.append(",\n  ");
                Map.Entry entry2 = (Map.Entry) it.next();
                sb.append(fsd.a(entry2.getKey()));
                sb.append(" : ");
                sb.append(fsd.a(entry2.getValue()));
            }
        }
    }
}
