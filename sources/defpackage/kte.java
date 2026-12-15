package defpackage;

import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
public abstract class kte {
    protected int zza;

    public static void a(List list, List list2) {
        Charset charset = a4f.a;
        list.getClass();
        if (list instanceof y6f) {
            List zzd = ((y6f) list).zzd();
            y6f y6fVar = (y6f) list2;
            int size = list2.size();
            for (Object obj : zzd) {
                if (obj == null) {
                    StringBuilder sb = new StringBuilder(37);
                    sb.append("Element at index ");
                    sb.append(y6fVar.size() - size);
                    sb.append(" is null.");
                    String sb2 = sb.toString();
                    for (int size2 = y6fVar.size() - 1; size2 >= size; size2--) {
                        y6fVar.remove(size2);
                    }
                    bbd.f(sb2);
                    return;
                } else if (obj instanceof mye) {
                    y6fVar.e((mye) obj);
                } else {
                    y6fVar.add((String) obj);
                }
            }
        } else if (list instanceof sbf) {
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
                    bbd.f(sb4);
                    return;
                }
                list2.add(obj2);
            }
        }
    }

    public abstract void b(int i);

    public abstract int c();
}
