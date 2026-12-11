package defpackage;

import java.util.Iterator;
import java.util.Map;
public abstract class aef {
    public static final void a(StringBuilder sb, Iterator it, zpd zpdVar) {
        if (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            sb.append(zpd.a(entry.getKey()));
            sb.append(" : ");
            sb.append(zpd.a(entry.getValue()));
            while (it.hasNext()) {
                sb.append(",\n  ");
                Map.Entry entry2 = (Map.Entry) it.next();
                sb.append(zpd.a(entry2.getKey()));
                sb.append(" : ");
                sb.append(zpd.a(entry2.getValue()));
            }
        }
    }
}
