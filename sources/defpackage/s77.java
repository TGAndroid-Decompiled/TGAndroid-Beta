package defpackage;

import java.util.ArrayList;
import java.util.Comparator;
import org.telegram.tgnet.TLObject;
public final class s77 implements Comparator {
    public final xo6 a;
    public final ArrayList b;

    public s77(xo6 xo6Var, ArrayList arrayList) {
        this.a = xo6Var;
        this.b = arrayList;
    }

    @Override
    public final int compare(Object obj, Object obj2) {
        long j;
        long j2;
        TLObject tLObject = (TLObject) obj;
        TLObject tLObject2 = (TLObject) obj2;
        if (tLObject instanceof qzc) {
            j = ((qzc) tLObject).id;
        } else {
            j = -((tub) tLObject).id;
        }
        if (tLObject2 instanceof qzc) {
            j2 = ((qzc) tLObject2).id;
        } else {
            j2 = -((tub) tLObject2).id;
        }
        xo6 xo6Var = this.a;
        if (xo6Var.h(j) < 0 || xo6Var.h(j2) < 0) {
            if (xo6Var.h(j) < 0) {
                if (xo6Var.h(j2) < 0) {
                    Long valueOf = Long.valueOf(j);
                    ArrayList arrayList = this.b;
                    int indexOf = arrayList.indexOf(valueOf);
                    int indexOf2 = arrayList.indexOf(Long.valueOf(j2));
                    if (indexOf != -1) {
                        if (indexOf2 != -1) {
                            if (indexOf >= indexOf2) {
                                if (indexOf != indexOf2) {
                                    return 1;
                                }
                                return 0;
                            }
                        } else if (indexOf2 != -1) {
                            return 0;
                        }
                    } else if (indexOf2 != -1) {
                        return 1;
                    } else {
                        return 0;
                    }
                } else {
                    return 1;
                }
            }
            return -1;
        }
        return 0;
    }
}
