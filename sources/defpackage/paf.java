package defpackage;

import java.util.Iterator;
import java.util.Map;
public abstract class paf {
    public static final void a(StringBuilder sb, Iterator it, smd smdVar) {
        if (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            sb.append(smd.a(entry.getKey()));
            sb.append(" : ");
            sb.append(smd.a(entry.getValue()));
            while (it.hasNext()) {
                sb.append(",\n  ");
                Map.Entry entry2 = (Map.Entry) it.next();
                sb.append(smd.a(entry2.getKey()));
                sb.append(" : ");
                sb.append(smd.a(entry2.getValue()));
            }
        }
    }
}
