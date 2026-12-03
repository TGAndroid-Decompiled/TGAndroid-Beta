package defpackage;

import java.util.Iterator;
import java.util.Map;
public abstract class pbf {
    public static final void a(StringBuilder sb, Iterator it, snd sndVar) {
        if (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            sb.append(snd.a(entry.getKey()));
            sb.append(" : ");
            sb.append(snd.a(entry.getValue()));
            while (it.hasNext()) {
                sb.append(",\n  ");
                Map.Entry entry2 = (Map.Entry) it.next();
                sb.append(snd.a(entry2.getKey()));
                sb.append(" : ");
                sb.append(snd.a(entry2.getValue()));
            }
        }
    }
}
