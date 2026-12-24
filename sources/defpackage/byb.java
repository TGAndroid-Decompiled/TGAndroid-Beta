package defpackage;

import java.util.ArrayList;
import java.util.List;
public final class byb extends gyb {
    public final gyb c;
    public final double d;
    public final double[] e;
    public final gyb[] f;

    public byb(gyb gybVar, double d, double[] dArr, gyb[] gybVarArr) {
        this.c = gybVar;
        this.d = d;
        this.e = dArr;
        this.f = gybVarArr;
    }

    @Override
    public final Object c(s65 s65Var) {
        ayb aybVar;
        List list;
        float f;
        int i;
        int i2;
        int i3;
        double[] dArr = this.e;
        ayb aybVar2 = null;
        if (dArr.length == 0) {
            return null;
        }
        double f2 = gyb.f(this.c.c(s65Var), 0.0f);
        int i4 = (f2 > dArr[0] ? 1 : (f2 == dArr[0] ? 0 : -1));
        gyb[] gybVarArr = this.f;
        if (i4 <= 0) {
            return gybVarArr[0].c(s65Var);
        }
        int length = dArr.length - 1;
        if (f2 >= dArr[length]) {
            return gybVarArr[length].c(s65Var);
        }
        int i5 = 0;
        while (i5 < length) {
            int i6 = i5 + 1;
            if (f2 < dArr[i6]) {
                break;
            }
            i5 = i6;
        }
        int i7 = i5 + 1;
        double d = dArr[i7];
        double d2 = dArr[i5];
        double d3 = d - d2;
        double d4 = f2 - d2;
        double d5 = 0.0d;
        if (d3 != 0.0d) {
            double d6 = this.d;
            if (d6 != 1.0d) {
                d4 = Math.pow(d6, d4) - 1.0d;
                d3 = Math.pow(d6, d3) - 1.0d;
            }
            d5 = d4 / d3;
        }
        Object c = gybVarArr[i5].c(s65Var);
        Object c2 = gybVarArr[i7].c(s65Var);
        if ((c instanceof Double) && (c2 instanceof Double)) {
            Double d7 = (Double) c;
            return Double.valueOf(((((Double) c2).doubleValue() - d7.doubleValue()) * d5) + d7.doubleValue());
        }
        if (c instanceof ayb) {
            aybVar = (ayb) c;
        } else if (c instanceof String) {
            aybVar = gyb.d((String) c);
        } else {
            aybVar = null;
        }
        if (c2 instanceof ayb) {
            aybVar2 = (ayb) c2;
        } else if (c2 instanceof String) {
            aybVar2 = gyb.d((String) c2);
        }
        if (aybVar != null && aybVar2 != null) {
            int i8 = aybVar.a;
            int i9 = aybVar2.a;
            float f3 = (float) d5;
            int i10 = i8 >>> 24;
            return new ayb((Math.round((((i9 >>> 24) - i10) * f3) + i10) << 24) | (Math.round(((((i9 >> 16) & 255) - i) * f3) + ((i8 >> 16) & 255)) << 16) | (Math.round(((((i9 >> 8) & 255) - i2) * f3) + ((i8 >> 8) & 255)) << 8) | Math.round((((i9 & 255) - i3) * f3) + (i8 & 255)));
        }
        if ((c instanceof List) && (c2 instanceof List)) {
            List list2 = (List) c;
            if (list2.size() == ((List) c2).size()) {
                ArrayList arrayList = new ArrayList();
                for (int i11 = 0; i11 < list2.size(); i11++) {
                    arrayList.add(Double.valueOf(((gyb.f(list.get(i11), 0.0f) - f) * d5) + gyb.f(list2.get(i11), 0.0f)));
                }
                return arrayList;
            }
        }
        if (d5 < 0.5d) {
            return c;
        }
        return c2;
    }
}
