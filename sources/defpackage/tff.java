package defpackage;

import java.util.Iterator;
import java.util.Map;
public abstract class tff {
    public static final void a(StringBuilder sb, Iterator it, rrd rrdVar) {
        if (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            sb.append(rrd.a(entry.getKey()));
            sb.append(" : ");
            sb.append(rrd.a(entry.getValue()));
            while (it.hasNext()) {
                sb.append(",\n  ");
                Map.Entry entry2 = (Map.Entry) it.next();
                sb.append(rrd.a(entry2.getKey()));
                sb.append(" : ");
                sb.append(rrd.a(entry2.getValue()));
            }
        }
    }
}
