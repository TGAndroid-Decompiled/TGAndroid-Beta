package defpackage;

import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
public abstract class v4f {
    protected int zza;

    public static void a(List list, List list2) {
        Charset charset = lff.a;
        list.getClass();
        if (list instanceof jif) {
            List zzd = ((jif) list).zzd();
            jif jifVar = (jif) list2;
            int size = list2.size();
            for (Object obj : zzd) {
                if (obj == null) {
                    StringBuilder sb = new StringBuilder(37);
                    sb.append("Element at index ");
                    sb.append(jifVar.size() - size);
                    sb.append(" is null.");
                    String sb2 = sb.toString();
                    for (int size2 = jifVar.size() - 1; size2 >= size; size2--) {
                        jifVar.remove(size2);
                    }
                    pod.j(sb2);
                    return;
                } else if (obj instanceof x9f) {
                    jifVar.f((x9f) obj);
                } else {
                    jifVar.add((String) obj);
                }
            }
        } else if (list instanceof dnf) {
            list2.addAll(list);
        } else {
            if ((list2 instanceof ArrayList) && (list instanceof Collection)) {
                ((ArrayList) list2).ensureCapacity(list.size() + list2.size());
            }
            int size3 = list2.size();
            for (Object obj2 : list) {
                if (obj2 == null) {
                    StringBuilder sb3 = new StringBuilder(37);
                    sb3.append("Element at index ");
                    sb3.append(list2.size() - size3);
                    sb3.append(" is null.");
                    String sb4 = sb3.toString();
                    for (int size4 = list2.size() - 1; size4 >= size3; size4--) {
                        list2.remove(size4);
                    }
                    pod.j(sb4);
                    return;
                }
                list2.add(obj2);
            }
        }
    }

    public abstract void b(int i);

    public abstract int c();
}
