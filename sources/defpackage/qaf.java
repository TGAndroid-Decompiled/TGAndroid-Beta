package defpackage;

import java.util.Iterator;
import java.util.Map;
public abstract class qaf {
    public static final void a(StringBuilder sb, Iterator it, tmd tmdVar) {
        if (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            sb.append(tmd.a(entry.getKey()));
            sb.append(" : ");
            sb.append(tmd.a(entry.getValue()));
            while (it.hasNext()) {
                sb.append(",\n  ");
                Map.Entry entry2 = (Map.Entry) it.next();
                sb.append(tmd.a(entry2.getKey()));
                sb.append(" : ");
                sb.append(tmd.a(entry2.getValue()));
            }
        }
    }
}
