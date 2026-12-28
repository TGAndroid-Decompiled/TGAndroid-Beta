package defpackage;

import java.util.ArrayList;
import java.util.List;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;
public final class t3b implements Runnable {
    public final byte a;
    public final o5b b;
    public final TLObject c;

    public t3b(o5b o5bVar, TLObject tLObject, byte b) {
        this.a = b;
        this.b = o5bVar;
        this.c = tLObject;
    }

    @Override
    public final void run() {
        byte b = this.a;
        boolean z = true;
        TLObject tLObject = this.c;
        final o5b o5bVar = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = new ArrayList();
                final ArrayList arrayList2 = new ArrayList();
                if (tLObject instanceof Vector) {
                    ArrayList<T> arrayList3 = ((Vector) tLObject).objects;
                    int size = arrayList3.size();
                    int i = 0;
                    while (i < size) {
                        Object obj = arrayList3.get(i);
                        i++;
                        if (obj instanceof mqc) {
                            mqc mqcVar = (mqc) obj;
                            arrayList.add(mqcVar);
                            if (mqcVar.store_product != null && !y21.b()) {
                                arrayList2.add(mqcVar);
                                mqcVar.loadingStorePrice = true;
                            }
                        }
                    }
                    o5bVar.o = true;
                }
                o5bVar.p = arrayList;
                o5bVar.n = false;
                yv7.f(o5bVar.a).k(227, new Object[0]);
                if (!arrayList2.isEmpty()) {
                    Runnable runnable = new Runnable() {
                        @Override
                        public final void run() {
                            byte b2 = r3;
                            final ArrayList arrayList4 = arrayList2;
                            final o5b o5bVar2 = o5bVar;
                            int i2 = 0;
                            switch (b2) {
                                case 0:
                                    ArrayList arrayList5 = new ArrayList();
                                    for (int i3 = 0; i3 < arrayList4.size(); i3++) {
                                        ?? obj2 = new Object();
                                        obj2.b = "inapp";
                                        obj2.a = ((mqc) arrayList4.get(i3)).store_product;
                                        arrayList5.add(obj2.a());
                                    }
                                    ck0.h().o(arrayList5, new bk0() {
                                        @Override
                                        public final void e(final fk0 fk0Var, final List list) {
                                            switch (r3) {
                                                case 0:
                                                    final o5b o5bVar3 = o5bVar2;
                                                    final ArrayList arrayList6 = arrayList4;
                                                    nm.h3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            lqc lqcVar;
                                                            fx8 a;
                                                            mqc mqcVar2;
                                                            fx8 a2;
                                                            uqc uqcVar;
                                                            double d;
                                                            fx8 a3;
                                                            byte b3 = r5;
                                                            double d2 = 1000000.0d;
                                                            ArrayList arrayList7 = arrayList6;
                                                            List list2 = list;
                                                            fk0 fk0Var2 = fk0Var;
                                                            o5b o5bVar4 = o5bVar3;
                                                            switch (b3) {
                                                                case 0:
                                                                    int i4 = fk0Var2.a;
                                                                    if (i4 != 0) {
                                                                        o5b.c("BILLING_".concat(ck0.i(i4)));
                                                                        return;
                                                                    }
                                                                    if (list2 != null) {
                                                                        for (int i5 = 0; i5 < list2.size(); i5++) {
                                                                            ix8 ix8Var = (ix8) list2.get(i5);
                                                                            int i6 = 0;
                                                                            while (true) {
                                                                                if (i6 < arrayList7.size()) {
                                                                                    if (((lqc) arrayList7.get(i6)).store_product.equals(ix8Var.c)) {
                                                                                        lqcVar = (lqc) arrayList7.get(i6);
                                                                                    } else {
                                                                                        i6++;
                                                                                    }
                                                                                } else {
                                                                                    lqcVar = null;
                                                                                }
                                                                            }
                                                                            if (lqcVar != null && (a = ix8Var.a()) != null) {
                                                                                lqcVar.currency = a.c;
                                                                                lqcVar.amount = (long) (Math.pow(10.0d, ck0.h().g(lqcVar.currency)) * (a.b / 1000000.0d));
                                                                                lqcVar.loadingStorePrice = false;
                                                                            }
                                                                        }
                                                                    }
                                                                    if (o5bVar4.m != null) {
                                                                        for (int i7 = 0; i7 < o5bVar4.m.size(); i7++) {
                                                                            lqc lqcVar2 = (lqc) o5bVar4.m.get(i7);
                                                                            if (lqcVar2 != null && lqcVar2.loadingStorePrice) {
                                                                                lqcVar2.missingStorePrice = true;
                                                                            }
                                                                        }
                                                                    }
                                                                    yv7.f(o5bVar4.a).k(226, new Object[0]);
                                                                    return;
                                                                case 1:
                                                                    int i8 = fk0Var2.a;
                                                                    if (i8 != 0) {
                                                                        o5b.c("BILLING_".concat(ck0.i(i8)));
                                                                        return;
                                                                    }
                                                                    if (list2 != null) {
                                                                        for (int i9 = 0; i9 < list2.size(); i9++) {
                                                                            ix8 ix8Var2 = (ix8) list2.get(i9);
                                                                            int i10 = 0;
                                                                            while (true) {
                                                                                if (i10 < arrayList7.size()) {
                                                                                    if (((mqc) arrayList7.get(i10)).store_product.equals(ix8Var2.c)) {
                                                                                        mqcVar2 = (mqc) arrayList7.get(i10);
                                                                                    } else {
                                                                                        i10++;
                                                                                    }
                                                                                } else {
                                                                                    mqcVar2 = null;
                                                                                }
                                                                            }
                                                                            if (mqcVar2 != null && (a2 = ix8Var2.a()) != null) {
                                                                                mqcVar2.currency = a2.c;
                                                                                mqcVar2.amount = (long) (Math.pow(10.0d, ck0.h().g(mqcVar2.currency)) * (a2.b / 1000000.0d));
                                                                                mqcVar2.loadingStorePrice = false;
                                                                            }
                                                                        }
                                                                    }
                                                                    if (o5bVar4.p != null) {
                                                                        for (int i11 = 0; i11 < o5bVar4.p.size(); i11++) {
                                                                            mqc mqcVar3 = (mqc) o5bVar4.p.get(i11);
                                                                            if (mqcVar3 != null && mqcVar3.loadingStorePrice) {
                                                                                mqcVar3.missingStorePrice = true;
                                                                            }
                                                                        }
                                                                    }
                                                                    yv7.f(o5bVar4.a).k(227, new Object[0]);
                                                                    return;
                                                                default:
                                                                    int i12 = fk0Var2.a;
                                                                    if (i12 != 0) {
                                                                        o5b.c("BILLING_".concat(ck0.i(i12)));
                                                                        return;
                                                                    }
                                                                    if (list2 != null) {
                                                                        int i13 = 0;
                                                                        while (i13 < list2.size()) {
                                                                            ix8 ix8Var3 = (ix8) list2.get(i13);
                                                                            int i14 = 0;
                                                                            while (true) {
                                                                                if (i14 < arrayList7.size()) {
                                                                                    if (((uqc) arrayList7.get(i14)).store_product.equals(ix8Var3.c)) {
                                                                                        uqcVar = (uqc) arrayList7.get(i14);
                                                                                    } else {
                                                                                        i14++;
                                                                                    }
                                                                                } else {
                                                                                    uqcVar = null;
                                                                                }
                                                                            }
                                                                            if (uqcVar != null && (a3 = ix8Var3.a()) != null) {
                                                                                uqcVar.currency = a3.c;
                                                                                d = d2;
                                                                                uqcVar.amount = (long) (Math.pow(10.0d, ck0.h().g(uqcVar.currency)) * (a3.b / d2));
                                                                                uqcVar.loadingStorePrice = false;
                                                                            } else {
                                                                                d = d2;
                                                                            }
                                                                            i13++;
                                                                            d2 = d;
                                                                        }
                                                                    }
                                                                    if (o5bVar4.j != null) {
                                                                        for (int i15 = 0; i15 < o5bVar4.j.size(); i15++) {
                                                                            uqc uqcVar2 = (uqc) o5bVar4.j.get(i15);
                                                                            if (uqcVar2 != null && uqcVar2.loadingStorePrice) {
                                                                                uqcVar2.missingStorePrice = true;
                                                                            }
                                                                        }
                                                                    }
                                                                    yv7.f(o5bVar4.a).k(225, new Object[0]);
                                                                    return;
                                                            }
                                                        }
                                                    });
                                                    return;
                                                case 1:
                                                    final o5b o5bVar4 = o5bVar2;
                                                    final ArrayList arrayList7 = arrayList4;
                                                    nm.h3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            lqc lqcVar;
                                                            fx8 a;
                                                            mqc mqcVar2;
                                                            fx8 a2;
                                                            uqc uqcVar;
                                                            double d;
                                                            fx8 a3;
                                                            byte b3 = r5;
                                                            double d2 = 1000000.0d;
                                                            ArrayList arrayList72 = arrayList7;
                                                            List list2 = list;
                                                            fk0 fk0Var2 = fk0Var;
                                                            o5b o5bVar42 = o5bVar4;
                                                            switch (b3) {
                                                                case 0:
                                                                    int i4 = fk0Var2.a;
                                                                    if (i4 != 0) {
                                                                        o5b.c("BILLING_".concat(ck0.i(i4)));
                                                                        return;
                                                                    }
                                                                    if (list2 != null) {
                                                                        for (int i5 = 0; i5 < list2.size(); i5++) {
                                                                            ix8 ix8Var = (ix8) list2.get(i5);
                                                                            int i6 = 0;
                                                                            while (true) {
                                                                                if (i6 < arrayList72.size()) {
                                                                                    if (((lqc) arrayList72.get(i6)).store_product.equals(ix8Var.c)) {
                                                                                        lqcVar = (lqc) arrayList72.get(i6);
                                                                                    } else {
                                                                                        i6++;
                                                                                    }
                                                                                } else {
                                                                                    lqcVar = null;
                                                                                }
                                                                            }
                                                                            if (lqcVar != null && (a = ix8Var.a()) != null) {
                                                                                lqcVar.currency = a.c;
                                                                                lqcVar.amount = (long) (Math.pow(10.0d, ck0.h().g(lqcVar.currency)) * (a.b / 1000000.0d));
                                                                                lqcVar.loadingStorePrice = false;
                                                                            }
                                                                        }
                                                                    }
                                                                    if (o5bVar42.m != null) {
                                                                        for (int i7 = 0; i7 < o5bVar42.m.size(); i7++) {
                                                                            lqc lqcVar2 = (lqc) o5bVar42.m.get(i7);
                                                                            if (lqcVar2 != null && lqcVar2.loadingStorePrice) {
                                                                                lqcVar2.missingStorePrice = true;
                                                                            }
                                                                        }
                                                                    }
                                                                    yv7.f(o5bVar42.a).k(226, new Object[0]);
                                                                    return;
                                                                case 1:
                                                                    int i8 = fk0Var2.a;
                                                                    if (i8 != 0) {
                                                                        o5b.c("BILLING_".concat(ck0.i(i8)));
                                                                        return;
                                                                    }
                                                                    if (list2 != null) {
                                                                        for (int i9 = 0; i9 < list2.size(); i9++) {
                                                                            ix8 ix8Var2 = (ix8) list2.get(i9);
                                                                            int i10 = 0;
                                                                            while (true) {
                                                                                if (i10 < arrayList72.size()) {
                                                                                    if (((mqc) arrayList72.get(i10)).store_product.equals(ix8Var2.c)) {
                                                                                        mqcVar2 = (mqc) arrayList72.get(i10);
                                                                                    } else {
                                                                                        i10++;
                                                                                    }
                                                                                } else {
                                                                                    mqcVar2 = null;
                                                                                }
                                                                            }
                                                                            if (mqcVar2 != null && (a2 = ix8Var2.a()) != null) {
                                                                                mqcVar2.currency = a2.c;
                                                                                mqcVar2.amount = (long) (Math.pow(10.0d, ck0.h().g(mqcVar2.currency)) * (a2.b / 1000000.0d));
                                                                                mqcVar2.loadingStorePrice = false;
                                                                            }
                                                                        }
                                                                    }
                                                                    if (o5bVar42.p != null) {
                                                                        for (int i11 = 0; i11 < o5bVar42.p.size(); i11++) {
                                                                            mqc mqcVar3 = (mqc) o5bVar42.p.get(i11);
                                                                            if (mqcVar3 != null && mqcVar3.loadingStorePrice) {
                                                                                mqcVar3.missingStorePrice = true;
                                                                            }
                                                                        }
                                                                    }
                                                                    yv7.f(o5bVar42.a).k(227, new Object[0]);
                                                                    return;
                                                                default:
                                                                    int i12 = fk0Var2.a;
                                                                    if (i12 != 0) {
                                                                        o5b.c("BILLING_".concat(ck0.i(i12)));
                                                                        return;
                                                                    }
                                                                    if (list2 != null) {
                                                                        int i13 = 0;
                                                                        while (i13 < list2.size()) {
                                                                            ix8 ix8Var3 = (ix8) list2.get(i13);
                                                                            int i14 = 0;
                                                                            while (true) {
                                                                                if (i14 < arrayList72.size()) {
                                                                                    if (((uqc) arrayList72.get(i14)).store_product.equals(ix8Var3.c)) {
                                                                                        uqcVar = (uqc) arrayList72.get(i14);
                                                                                    } else {
                                                                                        i14++;
                                                                                    }
                                                                                } else {
                                                                                    uqcVar = null;
                                                                                }
                                                                            }
                                                                            if (uqcVar != null && (a3 = ix8Var3.a()) != null) {
                                                                                uqcVar.currency = a3.c;
                                                                                d = d2;
                                                                                uqcVar.amount = (long) (Math.pow(10.0d, ck0.h().g(uqcVar.currency)) * (a3.b / d2));
                                                                                uqcVar.loadingStorePrice = false;
                                                                            } else {
                                                                                d = d2;
                                                                            }
                                                                            i13++;
                                                                            d2 = d;
                                                                        }
                                                                    }
                                                                    if (o5bVar42.j != null) {
                                                                        for (int i15 = 0; i15 < o5bVar42.j.size(); i15++) {
                                                                            uqc uqcVar2 = (uqc) o5bVar42.j.get(i15);
                                                                            if (uqcVar2 != null && uqcVar2.loadingStorePrice) {
                                                                                uqcVar2.missingStorePrice = true;
                                                                            }
                                                                        }
                                                                    }
                                                                    yv7.f(o5bVar42.a).k(225, new Object[0]);
                                                                    return;
                                                            }
                                                        }
                                                    });
                                                    return;
                                                default:
                                                    final o5b o5bVar5 = o5bVar2;
                                                    final ArrayList arrayList8 = arrayList4;
                                                    nm.h3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            lqc lqcVar;
                                                            fx8 a;
                                                            mqc mqcVar2;
                                                            fx8 a2;
                                                            uqc uqcVar;
                                                            double d;
                                                            fx8 a3;
                                                            byte b3 = r5;
                                                            double d2 = 1000000.0d;
                                                            ArrayList arrayList72 = arrayList8;
                                                            List list2 = list;
                                                            fk0 fk0Var2 = fk0Var;
                                                            o5b o5bVar42 = o5bVar5;
                                                            switch (b3) {
                                                                case 0:
                                                                    int i4 = fk0Var2.a;
                                                                    if (i4 != 0) {
                                                                        o5b.c("BILLING_".concat(ck0.i(i4)));
                                                                        return;
                                                                    }
                                                                    if (list2 != null) {
                                                                        for (int i5 = 0; i5 < list2.size(); i5++) {
                                                                            ix8 ix8Var = (ix8) list2.get(i5);
                                                                            int i6 = 0;
                                                                            while (true) {
                                                                                if (i6 < arrayList72.size()) {
                                                                                    if (((lqc) arrayList72.get(i6)).store_product.equals(ix8Var.c)) {
                                                                                        lqcVar = (lqc) arrayList72.get(i6);
                                                                                    } else {
                                                                                        i6++;
                                                                                    }
                                                                                } else {
                                                                                    lqcVar = null;
                                                                                }
                                                                            }
                                                                            if (lqcVar != null && (a = ix8Var.a()) != null) {
                                                                                lqcVar.currency = a.c;
                                                                                lqcVar.amount = (long) (Math.pow(10.0d, ck0.h().g(lqcVar.currency)) * (a.b / 1000000.0d));
                                                                                lqcVar.loadingStorePrice = false;
                                                                            }
                                                                        }
                                                                    }
                                                                    if (o5bVar42.m != null) {
                                                                        for (int i7 = 0; i7 < o5bVar42.m.size(); i7++) {
                                                                            lqc lqcVar2 = (lqc) o5bVar42.m.get(i7);
                                                                            if (lqcVar2 != null && lqcVar2.loadingStorePrice) {
                                                                                lqcVar2.missingStorePrice = true;
                                                                            }
                                                                        }
                                                                    }
                                                                    yv7.f(o5bVar42.a).k(226, new Object[0]);
                                                                    return;
                                                                case 1:
                                                                    int i8 = fk0Var2.a;
                                                                    if (i8 != 0) {
                                                                        o5b.c("BILLING_".concat(ck0.i(i8)));
                                                                        return;
                                                                    }
                                                                    if (list2 != null) {
                                                                        for (int i9 = 0; i9 < list2.size(); i9++) {
                                                                            ix8 ix8Var2 = (ix8) list2.get(i9);
                                                                            int i10 = 0;
                                                                            while (true) {
                                                                                if (i10 < arrayList72.size()) {
                                                                                    if (((mqc) arrayList72.get(i10)).store_product.equals(ix8Var2.c)) {
                                                                                        mqcVar2 = (mqc) arrayList72.get(i10);
                                                                                    } else {
                                                                                        i10++;
                                                                                    }
                                                                                } else {
                                                                                    mqcVar2 = null;
                                                                                }
                                                                            }
                                                                            if (mqcVar2 != null && (a2 = ix8Var2.a()) != null) {
                                                                                mqcVar2.currency = a2.c;
                                                                                mqcVar2.amount = (long) (Math.pow(10.0d, ck0.h().g(mqcVar2.currency)) * (a2.b / 1000000.0d));
                                                                                mqcVar2.loadingStorePrice = false;
                                                                            }
                                                                        }
                                                                    }
                                                                    if (o5bVar42.p != null) {
                                                                        for (int i11 = 0; i11 < o5bVar42.p.size(); i11++) {
                                                                            mqc mqcVar3 = (mqc) o5bVar42.p.get(i11);
                                                                            if (mqcVar3 != null && mqcVar3.loadingStorePrice) {
                                                                                mqcVar3.missingStorePrice = true;
                                                                            }
                                                                        }
                                                                    }
                                                                    yv7.f(o5bVar42.a).k(227, new Object[0]);
                                                                    return;
                                                                default:
                                                                    int i12 = fk0Var2.a;
                                                                    if (i12 != 0) {
                                                                        o5b.c("BILLING_".concat(ck0.i(i12)));
                                                                        return;
                                                                    }
                                                                    if (list2 != null) {
                                                                        int i13 = 0;
                                                                        while (i13 < list2.size()) {
                                                                            ix8 ix8Var3 = (ix8) list2.get(i13);
                                                                            int i14 = 0;
                                                                            while (true) {
                                                                                if (i14 < arrayList72.size()) {
                                                                                    if (((uqc) arrayList72.get(i14)).store_product.equals(ix8Var3.c)) {
                                                                                        uqcVar = (uqc) arrayList72.get(i14);
                                                                                    } else {
                                                                                        i14++;
                                                                                    }
                                                                                } else {
                                                                                    uqcVar = null;
                                                                                }
                                                                            }
                                                                            if (uqcVar != null && (a3 = ix8Var3.a()) != null) {
                                                                                uqcVar.currency = a3.c;
                                                                                d = d2;
                                                                                uqcVar.amount = (long) (Math.pow(10.0d, ck0.h().g(uqcVar.currency)) * (a3.b / d2));
                                                                                uqcVar.loadingStorePrice = false;
                                                                            } else {
                                                                                d = d2;
                                                                            }
                                                                            i13++;
                                                                            d2 = d;
                                                                        }
                                                                    }
                                                                    if (o5bVar42.j != null) {
                                                                        for (int i15 = 0; i15 < o5bVar42.j.size(); i15++) {
                                                                            uqc uqcVar2 = (uqc) o5bVar42.j.get(i15);
                                                                            if (uqcVar2 != null && uqcVar2.loadingStorePrice) {
                                                                                uqcVar2.missingStorePrice = true;
                                                                            }
                                                                        }
                                                                    }
                                                                    yv7.f(o5bVar42.a).k(225, new Object[0]);
                                                                    return;
                                                            }
                                                        }
                                                    });
                                                    return;
                                            }
                                        }
                                    });
                                    return;
                                case 1:
                                    ArrayList arrayList6 = new ArrayList();
                                    while (i2 < arrayList4.size()) {
                                        ?? obj3 = new Object();
                                        obj3.b = "inapp";
                                        obj3.a = ((uqc) arrayList4.get(i2)).store_product;
                                        arrayList6.add(obj3.a());
                                        i2++;
                                    }
                                    ck0.h().o(arrayList6, new bk0() {
                                        @Override
                                        public final void e(final fk0 fk0Var, final List list) {
                                            switch (r3) {
                                                case 0:
                                                    final o5b o5bVar3 = o5bVar2;
                                                    final ArrayList arrayList62 = arrayList4;
                                                    nm.h3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            lqc lqcVar;
                                                            fx8 a;
                                                            mqc mqcVar2;
                                                            fx8 a2;
                                                            uqc uqcVar;
                                                            double d;
                                                            fx8 a3;
                                                            byte b3 = r5;
                                                            double d2 = 1000000.0d;
                                                            ArrayList arrayList72 = arrayList62;
                                                            List list2 = list;
                                                            fk0 fk0Var2 = fk0Var;
                                                            o5b o5bVar42 = o5bVar3;
                                                            switch (b3) {
                                                                case 0:
                                                                    int i4 = fk0Var2.a;
                                                                    if (i4 != 0) {
                                                                        o5b.c("BILLING_".concat(ck0.i(i4)));
                                                                        return;
                                                                    }
                                                                    if (list2 != null) {
                                                                        for (int i5 = 0; i5 < list2.size(); i5++) {
                                                                            ix8 ix8Var = (ix8) list2.get(i5);
                                                                            int i6 = 0;
                                                                            while (true) {
                                                                                if (i6 < arrayList72.size()) {
                                                                                    if (((lqc) arrayList72.get(i6)).store_product.equals(ix8Var.c)) {
                                                                                        lqcVar = (lqc) arrayList72.get(i6);
                                                                                    } else {
                                                                                        i6++;
                                                                                    }
                                                                                } else {
                                                                                    lqcVar = null;
                                                                                }
                                                                            }
                                                                            if (lqcVar != null && (a = ix8Var.a()) != null) {
                                                                                lqcVar.currency = a.c;
                                                                                lqcVar.amount = (long) (Math.pow(10.0d, ck0.h().g(lqcVar.currency)) * (a.b / 1000000.0d));
                                                                                lqcVar.loadingStorePrice = false;
                                                                            }
                                                                        }
                                                                    }
                                                                    if (o5bVar42.m != null) {
                                                                        for (int i7 = 0; i7 < o5bVar42.m.size(); i7++) {
                                                                            lqc lqcVar2 = (lqc) o5bVar42.m.get(i7);
                                                                            if (lqcVar2 != null && lqcVar2.loadingStorePrice) {
                                                                                lqcVar2.missingStorePrice = true;
                                                                            }
                                                                        }
                                                                    }
                                                                    yv7.f(o5bVar42.a).k(226, new Object[0]);
                                                                    return;
                                                                case 1:
                                                                    int i8 = fk0Var2.a;
                                                                    if (i8 != 0) {
                                                                        o5b.c("BILLING_".concat(ck0.i(i8)));
                                                                        return;
                                                                    }
                                                                    if (list2 != null) {
                                                                        for (int i9 = 0; i9 < list2.size(); i9++) {
                                                                            ix8 ix8Var2 = (ix8) list2.get(i9);
                                                                            int i10 = 0;
                                                                            while (true) {
                                                                                if (i10 < arrayList72.size()) {
                                                                                    if (((mqc) arrayList72.get(i10)).store_product.equals(ix8Var2.c)) {
                                                                                        mqcVar2 = (mqc) arrayList72.get(i10);
                                                                                    } else {
                                                                                        i10++;
                                                                                    }
                                                                                } else {
                                                                                    mqcVar2 = null;
                                                                                }
                                                                            }
                                                                            if (mqcVar2 != null && (a2 = ix8Var2.a()) != null) {
                                                                                mqcVar2.currency = a2.c;
                                                                                mqcVar2.amount = (long) (Math.pow(10.0d, ck0.h().g(mqcVar2.currency)) * (a2.b / 1000000.0d));
                                                                                mqcVar2.loadingStorePrice = false;
                                                                            }
                                                                        }
                                                                    }
                                                                    if (o5bVar42.p != null) {
                                                                        for (int i11 = 0; i11 < o5bVar42.p.size(); i11++) {
                                                                            mqc mqcVar3 = (mqc) o5bVar42.p.get(i11);
                                                                            if (mqcVar3 != null && mqcVar3.loadingStorePrice) {
                                                                                mqcVar3.missingStorePrice = true;
                                                                            }
                                                                        }
                                                                    }
                                                                    yv7.f(o5bVar42.a).k(227, new Object[0]);
                                                                    return;
                                                                default:
                                                                    int i12 = fk0Var2.a;
                                                                    if (i12 != 0) {
                                                                        o5b.c("BILLING_".concat(ck0.i(i12)));
                                                                        return;
                                                                    }
                                                                    if (list2 != null) {
                                                                        int i13 = 0;
                                                                        while (i13 < list2.size()) {
                                                                            ix8 ix8Var3 = (ix8) list2.get(i13);
                                                                            int i14 = 0;
                                                                            while (true) {
                                                                                if (i14 < arrayList72.size()) {
                                                                                    if (((uqc) arrayList72.get(i14)).store_product.equals(ix8Var3.c)) {
                                                                                        uqcVar = (uqc) arrayList72.get(i14);
                                                                                    } else {
                                                                                        i14++;
                                                                                    }
                                                                                } else {
                                                                                    uqcVar = null;
                                                                                }
                                                                            }
                                                                            if (uqcVar != null && (a3 = ix8Var3.a()) != null) {
                                                                                uqcVar.currency = a3.c;
                                                                                d = d2;
                                                                                uqcVar.amount = (long) (Math.pow(10.0d, ck0.h().g(uqcVar.currency)) * (a3.b / d2));
                                                                                uqcVar.loadingStorePrice = false;
                                                                            } else {
                                                                                d = d2;
                                                                            }
                                                                            i13++;
                                                                            d2 = d;
                                                                        }
                                                                    }
                                                                    if (o5bVar42.j != null) {
                                                                        for (int i15 = 0; i15 < o5bVar42.j.size(); i15++) {
                                                                            uqc uqcVar2 = (uqc) o5bVar42.j.get(i15);
                                                                            if (uqcVar2 != null && uqcVar2.loadingStorePrice) {
                                                                                uqcVar2.missingStorePrice = true;
                                                                            }
                                                                        }
                                                                    }
                                                                    yv7.f(o5bVar42.a).k(225, new Object[0]);
                                                                    return;
                                                            }
                                                        }
                                                    });
                                                    return;
                                                case 1:
                                                    final o5b o5bVar4 = o5bVar2;
                                                    final ArrayList arrayList7 = arrayList4;
                                                    nm.h3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            lqc lqcVar;
                                                            fx8 a;
                                                            mqc mqcVar2;
                                                            fx8 a2;
                                                            uqc uqcVar;
                                                            double d;
                                                            fx8 a3;
                                                            byte b3 = r5;
                                                            double d2 = 1000000.0d;
                                                            ArrayList arrayList72 = arrayList7;
                                                            List list2 = list;
                                                            fk0 fk0Var2 = fk0Var;
                                                            o5b o5bVar42 = o5bVar4;
                                                            switch (b3) {
                                                                case 0:
                                                                    int i4 = fk0Var2.a;
                                                                    if (i4 != 0) {
                                                                        o5b.c("BILLING_".concat(ck0.i(i4)));
                                                                        return;
                                                                    }
                                                                    if (list2 != null) {
                                                                        for (int i5 = 0; i5 < list2.size(); i5++) {
                                                                            ix8 ix8Var = (ix8) list2.get(i5);
                                                                            int i6 = 0;
                                                                            while (true) {
                                                                                if (i6 < arrayList72.size()) {
                                                                                    if (((lqc) arrayList72.get(i6)).store_product.equals(ix8Var.c)) {
                                                                                        lqcVar = (lqc) arrayList72.get(i6);
                                                                                    } else {
                                                                                        i6++;
                                                                                    }
                                                                                } else {
                                                                                    lqcVar = null;
                                                                                }
                                                                            }
                                                                            if (lqcVar != null && (a = ix8Var.a()) != null) {
                                                                                lqcVar.currency = a.c;
                                                                                lqcVar.amount = (long) (Math.pow(10.0d, ck0.h().g(lqcVar.currency)) * (a.b / 1000000.0d));
                                                                                lqcVar.loadingStorePrice = false;
                                                                            }
                                                                        }
                                                                    }
                                                                    if (o5bVar42.m != null) {
                                                                        for (int i7 = 0; i7 < o5bVar42.m.size(); i7++) {
                                                                            lqc lqcVar2 = (lqc) o5bVar42.m.get(i7);
                                                                            if (lqcVar2 != null && lqcVar2.loadingStorePrice) {
                                                                                lqcVar2.missingStorePrice = true;
                                                                            }
                                                                        }
                                                                    }
                                                                    yv7.f(o5bVar42.a).k(226, new Object[0]);
                                                                    return;
                                                                case 1:
                                                                    int i8 = fk0Var2.a;
                                                                    if (i8 != 0) {
                                                                        o5b.c("BILLING_".concat(ck0.i(i8)));
                                                                        return;
                                                                    }
                                                                    if (list2 != null) {
                                                                        for (int i9 = 0; i9 < list2.size(); i9++) {
                                                                            ix8 ix8Var2 = (ix8) list2.get(i9);
                                                                            int i10 = 0;
                                                                            while (true) {
                                                                                if (i10 < arrayList72.size()) {
                                                                                    if (((mqc) arrayList72.get(i10)).store_product.equals(ix8Var2.c)) {
                                                                                        mqcVar2 = (mqc) arrayList72.get(i10);
                                                                                    } else {
                                                                                        i10++;
                                                                                    }
                                                                                } else {
                                                                                    mqcVar2 = null;
                                                                                }
                                                                            }
                                                                            if (mqcVar2 != null && (a2 = ix8Var2.a()) != null) {
                                                                                mqcVar2.currency = a2.c;
                                                                                mqcVar2.amount = (long) (Math.pow(10.0d, ck0.h().g(mqcVar2.currency)) * (a2.b / 1000000.0d));
                                                                                mqcVar2.loadingStorePrice = false;
                                                                            }
                                                                        }
                                                                    }
                                                                    if (o5bVar42.p != null) {
                                                                        for (int i11 = 0; i11 < o5bVar42.p.size(); i11++) {
                                                                            mqc mqcVar3 = (mqc) o5bVar42.p.get(i11);
                                                                            if (mqcVar3 != null && mqcVar3.loadingStorePrice) {
                                                                                mqcVar3.missingStorePrice = true;
                                                                            }
                                                                        }
                                                                    }
                                                                    yv7.f(o5bVar42.a).k(227, new Object[0]);
                                                                    return;
                                                                default:
                                                                    int i12 = fk0Var2.a;
                                                                    if (i12 != 0) {
                                                                        o5b.c("BILLING_".concat(ck0.i(i12)));
                                                                        return;
                                                                    }
                                                                    if (list2 != null) {
                                                                        int i13 = 0;
                                                                        while (i13 < list2.size()) {
                                                                            ix8 ix8Var3 = (ix8) list2.get(i13);
                                                                            int i14 = 0;
                                                                            while (true) {
                                                                                if (i14 < arrayList72.size()) {
                                                                                    if (((uqc) arrayList72.get(i14)).store_product.equals(ix8Var3.c)) {
                                                                                        uqcVar = (uqc) arrayList72.get(i14);
                                                                                    } else {
                                                                                        i14++;
                                                                                    }
                                                                                } else {
                                                                                    uqcVar = null;
                                                                                }
                                                                            }
                                                                            if (uqcVar != null && (a3 = ix8Var3.a()) != null) {
                                                                                uqcVar.currency = a3.c;
                                                                                d = d2;
                                                                                uqcVar.amount = (long) (Math.pow(10.0d, ck0.h().g(uqcVar.currency)) * (a3.b / d2));
                                                                                uqcVar.loadingStorePrice = false;
                                                                            } else {
                                                                                d = d2;
                                                                            }
                                                                            i13++;
                                                                            d2 = d;
                                                                        }
                                                                    }
                                                                    if (o5bVar42.j != null) {
                                                                        for (int i15 = 0; i15 < o5bVar42.j.size(); i15++) {
                                                                            uqc uqcVar2 = (uqc) o5bVar42.j.get(i15);
                                                                            if (uqcVar2 != null && uqcVar2.loadingStorePrice) {
                                                                                uqcVar2.missingStorePrice = true;
                                                                            }
                                                                        }
                                                                    }
                                                                    yv7.f(o5bVar42.a).k(225, new Object[0]);
                                                                    return;
                                                            }
                                                        }
                                                    });
                                                    return;
                                                default:
                                                    final o5b o5bVar5 = o5bVar2;
                                                    final ArrayList arrayList8 = arrayList4;
                                                    nm.h3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            lqc lqcVar;
                                                            fx8 a;
                                                            mqc mqcVar2;
                                                            fx8 a2;
                                                            uqc uqcVar;
                                                            double d;
                                                            fx8 a3;
                                                            byte b3 = r5;
                                                            double d2 = 1000000.0d;
                                                            ArrayList arrayList72 = arrayList8;
                                                            List list2 = list;
                                                            fk0 fk0Var2 = fk0Var;
                                                            o5b o5bVar42 = o5bVar5;
                                                            switch (b3) {
                                                                case 0:
                                                                    int i4 = fk0Var2.a;
                                                                    if (i4 != 0) {
                                                                        o5b.c("BILLING_".concat(ck0.i(i4)));
                                                                        return;
                                                                    }
                                                                    if (list2 != null) {
                                                                        for (int i5 = 0; i5 < list2.size(); i5++) {
                                                                            ix8 ix8Var = (ix8) list2.get(i5);
                                                                            int i6 = 0;
                                                                            while (true) {
                                                                                if (i6 < arrayList72.size()) {
                                                                                    if (((lqc) arrayList72.get(i6)).store_product.equals(ix8Var.c)) {
                                                                                        lqcVar = (lqc) arrayList72.get(i6);
                                                                                    } else {
                                                                                        i6++;
                                                                                    }
                                                                                } else {
                                                                                    lqcVar = null;
                                                                                }
                                                                            }
                                                                            if (lqcVar != null && (a = ix8Var.a()) != null) {
                                                                                lqcVar.currency = a.c;
                                                                                lqcVar.amount = (long) (Math.pow(10.0d, ck0.h().g(lqcVar.currency)) * (a.b / 1000000.0d));
                                                                                lqcVar.loadingStorePrice = false;
                                                                            }
                                                                        }
                                                                    }
                                                                    if (o5bVar42.m != null) {
                                                                        for (int i7 = 0; i7 < o5bVar42.m.size(); i7++) {
                                                                            lqc lqcVar2 = (lqc) o5bVar42.m.get(i7);
                                                                            if (lqcVar2 != null && lqcVar2.loadingStorePrice) {
                                                                                lqcVar2.missingStorePrice = true;
                                                                            }
                                                                        }
                                                                    }
                                                                    yv7.f(o5bVar42.a).k(226, new Object[0]);
                                                                    return;
                                                                case 1:
                                                                    int i8 = fk0Var2.a;
                                                                    if (i8 != 0) {
                                                                        o5b.c("BILLING_".concat(ck0.i(i8)));
                                                                        return;
                                                                    }
                                                                    if (list2 != null) {
                                                                        for (int i9 = 0; i9 < list2.size(); i9++) {
                                                                            ix8 ix8Var2 = (ix8) list2.get(i9);
                                                                            int i10 = 0;
                                                                            while (true) {
                                                                                if (i10 < arrayList72.size()) {
                                                                                    if (((mqc) arrayList72.get(i10)).store_product.equals(ix8Var2.c)) {
                                                                                        mqcVar2 = (mqc) arrayList72.get(i10);
                                                                                    } else {
                                                                                        i10++;
                                                                                    }
                                                                                } else {
                                                                                    mqcVar2 = null;
                                                                                }
                                                                            }
                                                                            if (mqcVar2 != null && (a2 = ix8Var2.a()) != null) {
                                                                                mqcVar2.currency = a2.c;
                                                                                mqcVar2.amount = (long) (Math.pow(10.0d, ck0.h().g(mqcVar2.currency)) * (a2.b / 1000000.0d));
                                                                                mqcVar2.loadingStorePrice = false;
                                                                            }
                                                                        }
                                                                    }
                                                                    if (o5bVar42.p != null) {
                                                                        for (int i11 = 0; i11 < o5bVar42.p.size(); i11++) {
                                                                            mqc mqcVar3 = (mqc) o5bVar42.p.get(i11);
                                                                            if (mqcVar3 != null && mqcVar3.loadingStorePrice) {
                                                                                mqcVar3.missingStorePrice = true;
                                                                            }
                                                                        }
                                                                    }
                                                                    yv7.f(o5bVar42.a).k(227, new Object[0]);
                                                                    return;
                                                                default:
                                                                    int i12 = fk0Var2.a;
                                                                    if (i12 != 0) {
                                                                        o5b.c("BILLING_".concat(ck0.i(i12)));
                                                                        return;
                                                                    }
                                                                    if (list2 != null) {
                                                                        int i13 = 0;
                                                                        while (i13 < list2.size()) {
                                                                            ix8 ix8Var3 = (ix8) list2.get(i13);
                                                                            int i14 = 0;
                                                                            while (true) {
                                                                                if (i14 < arrayList72.size()) {
                                                                                    if (((uqc) arrayList72.get(i14)).store_product.equals(ix8Var3.c)) {
                                                                                        uqcVar = (uqc) arrayList72.get(i14);
                                                                                    } else {
                                                                                        i14++;
                                                                                    }
                                                                                } else {
                                                                                    uqcVar = null;
                                                                                }
                                                                            }
                                                                            if (uqcVar != null && (a3 = ix8Var3.a()) != null) {
                                                                                uqcVar.currency = a3.c;
                                                                                d = d2;
                                                                                uqcVar.amount = (long) (Math.pow(10.0d, ck0.h().g(uqcVar.currency)) * (a3.b / d2));
                                                                                uqcVar.loadingStorePrice = false;
                                                                            } else {
                                                                                d = d2;
                                                                            }
                                                                            i13++;
                                                                            d2 = d;
                                                                        }
                                                                    }
                                                                    if (o5bVar42.j != null) {
                                                                        for (int i15 = 0; i15 < o5bVar42.j.size(); i15++) {
                                                                            uqc uqcVar2 = (uqc) o5bVar42.j.get(i15);
                                                                            if (uqcVar2 != null && uqcVar2.loadingStorePrice) {
                                                                                uqcVar2.missingStorePrice = true;
                                                                            }
                                                                        }
                                                                    }
                                                                    yv7.f(o5bVar42.a).k(225, new Object[0]);
                                                                    return;
                                                            }
                                                        }
                                                    });
                                                    return;
                                            }
                                        }
                                    });
                                    return;
                                default:
                                    ArrayList arrayList7 = new ArrayList();
                                    while (i2 < arrayList4.size()) {
                                        ?? obj4 = new Object();
                                        obj4.b = "inapp";
                                        obj4.a = ((lqc) arrayList4.get(i2)).store_product;
                                        arrayList7.add(obj4.a());
                                        i2++;
                                    }
                                    ck0.h().o(arrayList7, new bk0() {
                                        @Override
                                        public final void e(final fk0 fk0Var, final List list) {
                                            switch (r3) {
                                                case 0:
                                                    final o5b o5bVar3 = o5bVar2;
                                                    final ArrayList arrayList62 = arrayList4;
                                                    nm.h3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            lqc lqcVar;
                                                            fx8 a;
                                                            mqc mqcVar2;
                                                            fx8 a2;
                                                            uqc uqcVar;
                                                            double d;
                                                            fx8 a3;
                                                            byte b3 = r5;
                                                            double d2 = 1000000.0d;
                                                            ArrayList arrayList72 = arrayList62;
                                                            List list2 = list;
                                                            fk0 fk0Var2 = fk0Var;
                                                            o5b o5bVar42 = o5bVar3;
                                                            switch (b3) {
                                                                case 0:
                                                                    int i4 = fk0Var2.a;
                                                                    if (i4 != 0) {
                                                                        o5b.c("BILLING_".concat(ck0.i(i4)));
                                                                        return;
                                                                    }
                                                                    if (list2 != null) {
                                                                        for (int i5 = 0; i5 < list2.size(); i5++) {
                                                                            ix8 ix8Var = (ix8) list2.get(i5);
                                                                            int i6 = 0;
                                                                            while (true) {
                                                                                if (i6 < arrayList72.size()) {
                                                                                    if (((lqc) arrayList72.get(i6)).store_product.equals(ix8Var.c)) {
                                                                                        lqcVar = (lqc) arrayList72.get(i6);
                                                                                    } else {
                                                                                        i6++;
                                                                                    }
                                                                                } else {
                                                                                    lqcVar = null;
                                                                                }
                                                                            }
                                                                            if (lqcVar != null && (a = ix8Var.a()) != null) {
                                                                                lqcVar.currency = a.c;
                                                                                lqcVar.amount = (long) (Math.pow(10.0d, ck0.h().g(lqcVar.currency)) * (a.b / 1000000.0d));
                                                                                lqcVar.loadingStorePrice = false;
                                                                            }
                                                                        }
                                                                    }
                                                                    if (o5bVar42.m != null) {
                                                                        for (int i7 = 0; i7 < o5bVar42.m.size(); i7++) {
                                                                            lqc lqcVar2 = (lqc) o5bVar42.m.get(i7);
                                                                            if (lqcVar2 != null && lqcVar2.loadingStorePrice) {
                                                                                lqcVar2.missingStorePrice = true;
                                                                            }
                                                                        }
                                                                    }
                                                                    yv7.f(o5bVar42.a).k(226, new Object[0]);
                                                                    return;
                                                                case 1:
                                                                    int i8 = fk0Var2.a;
                                                                    if (i8 != 0) {
                                                                        o5b.c("BILLING_".concat(ck0.i(i8)));
                                                                        return;
                                                                    }
                                                                    if (list2 != null) {
                                                                        for (int i9 = 0; i9 < list2.size(); i9++) {
                                                                            ix8 ix8Var2 = (ix8) list2.get(i9);
                                                                            int i10 = 0;
                                                                            while (true) {
                                                                                if (i10 < arrayList72.size()) {
                                                                                    if (((mqc) arrayList72.get(i10)).store_product.equals(ix8Var2.c)) {
                                                                                        mqcVar2 = (mqc) arrayList72.get(i10);
                                                                                    } else {
                                                                                        i10++;
                                                                                    }
                                                                                } else {
                                                                                    mqcVar2 = null;
                                                                                }
                                                                            }
                                                                            if (mqcVar2 != null && (a2 = ix8Var2.a()) != null) {
                                                                                mqcVar2.currency = a2.c;
                                                                                mqcVar2.amount = (long) (Math.pow(10.0d, ck0.h().g(mqcVar2.currency)) * (a2.b / 1000000.0d));
                                                                                mqcVar2.loadingStorePrice = false;
                                                                            }
                                                                        }
                                                                    }
                                                                    if (o5bVar42.p != null) {
                                                                        for (int i11 = 0; i11 < o5bVar42.p.size(); i11++) {
                                                                            mqc mqcVar3 = (mqc) o5bVar42.p.get(i11);
                                                                            if (mqcVar3 != null && mqcVar3.loadingStorePrice) {
                                                                                mqcVar3.missingStorePrice = true;
                                                                            }
                                                                        }
                                                                    }
                                                                    yv7.f(o5bVar42.a).k(227, new Object[0]);
                                                                    return;
                                                                default:
                                                                    int i12 = fk0Var2.a;
                                                                    if (i12 != 0) {
                                                                        o5b.c("BILLING_".concat(ck0.i(i12)));
                                                                        return;
                                                                    }
                                                                    if (list2 != null) {
                                                                        int i13 = 0;
                                                                        while (i13 < list2.size()) {
                                                                            ix8 ix8Var3 = (ix8) list2.get(i13);
                                                                            int i14 = 0;
                                                                            while (true) {
                                                                                if (i14 < arrayList72.size()) {
                                                                                    if (((uqc) arrayList72.get(i14)).store_product.equals(ix8Var3.c)) {
                                                                                        uqcVar = (uqc) arrayList72.get(i14);
                                                                                    } else {
                                                                                        i14++;
                                                                                    }
                                                                                } else {
                                                                                    uqcVar = null;
                                                                                }
                                                                            }
                                                                            if (uqcVar != null && (a3 = ix8Var3.a()) != null) {
                                                                                uqcVar.currency = a3.c;
                                                                                d = d2;
                                                                                uqcVar.amount = (long) (Math.pow(10.0d, ck0.h().g(uqcVar.currency)) * (a3.b / d2));
                                                                                uqcVar.loadingStorePrice = false;
                                                                            } else {
                                                                                d = d2;
                                                                            }
                                                                            i13++;
                                                                            d2 = d;
                                                                        }
                                                                    }
                                                                    if (o5bVar42.j != null) {
                                                                        for (int i15 = 0; i15 < o5bVar42.j.size(); i15++) {
                                                                            uqc uqcVar2 = (uqc) o5bVar42.j.get(i15);
                                                                            if (uqcVar2 != null && uqcVar2.loadingStorePrice) {
                                                                                uqcVar2.missingStorePrice = true;
                                                                            }
                                                                        }
                                                                    }
                                                                    yv7.f(o5bVar42.a).k(225, new Object[0]);
                                                                    return;
                                                            }
                                                        }
                                                    });
                                                    return;
                                                case 1:
                                                    final o5b o5bVar4 = o5bVar2;
                                                    final ArrayList arrayList72 = arrayList4;
                                                    nm.h3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            lqc lqcVar;
                                                            fx8 a;
                                                            mqc mqcVar2;
                                                            fx8 a2;
                                                            uqc uqcVar;
                                                            double d;
                                                            fx8 a3;
                                                            byte b3 = r5;
                                                            double d2 = 1000000.0d;
                                                            ArrayList arrayList722 = arrayList72;
                                                            List list2 = list;
                                                            fk0 fk0Var2 = fk0Var;
                                                            o5b o5bVar42 = o5bVar4;
                                                            switch (b3) {
                                                                case 0:
                                                                    int i4 = fk0Var2.a;
                                                                    if (i4 != 0) {
                                                                        o5b.c("BILLING_".concat(ck0.i(i4)));
                                                                        return;
                                                                    }
                                                                    if (list2 != null) {
                                                                        for (int i5 = 0; i5 < list2.size(); i5++) {
                                                                            ix8 ix8Var = (ix8) list2.get(i5);
                                                                            int i6 = 0;
                                                                            while (true) {
                                                                                if (i6 < arrayList722.size()) {
                                                                                    if (((lqc) arrayList722.get(i6)).store_product.equals(ix8Var.c)) {
                                                                                        lqcVar = (lqc) arrayList722.get(i6);
                                                                                    } else {
                                                                                        i6++;
                                                                                    }
                                                                                } else {
                                                                                    lqcVar = null;
                                                                                }
                                                                            }
                                                                            if (lqcVar != null && (a = ix8Var.a()) != null) {
                                                                                lqcVar.currency = a.c;
                                                                                lqcVar.amount = (long) (Math.pow(10.0d, ck0.h().g(lqcVar.currency)) * (a.b / 1000000.0d));
                                                                                lqcVar.loadingStorePrice = false;
                                                                            }
                                                                        }
                                                                    }
                                                                    if (o5bVar42.m != null) {
                                                                        for (int i7 = 0; i7 < o5bVar42.m.size(); i7++) {
                                                                            lqc lqcVar2 = (lqc) o5bVar42.m.get(i7);
                                                                            if (lqcVar2 != null && lqcVar2.loadingStorePrice) {
                                                                                lqcVar2.missingStorePrice = true;
                                                                            }
                                                                        }
                                                                    }
                                                                    yv7.f(o5bVar42.a).k(226, new Object[0]);
                                                                    return;
                                                                case 1:
                                                                    int i8 = fk0Var2.a;
                                                                    if (i8 != 0) {
                                                                        o5b.c("BILLING_".concat(ck0.i(i8)));
                                                                        return;
                                                                    }
                                                                    if (list2 != null) {
                                                                        for (int i9 = 0; i9 < list2.size(); i9++) {
                                                                            ix8 ix8Var2 = (ix8) list2.get(i9);
                                                                            int i10 = 0;
                                                                            while (true) {
                                                                                if (i10 < arrayList722.size()) {
                                                                                    if (((mqc) arrayList722.get(i10)).store_product.equals(ix8Var2.c)) {
                                                                                        mqcVar2 = (mqc) arrayList722.get(i10);
                                                                                    } else {
                                                                                        i10++;
                                                                                    }
                                                                                } else {
                                                                                    mqcVar2 = null;
                                                                                }
                                                                            }
                                                                            if (mqcVar2 != null && (a2 = ix8Var2.a()) != null) {
                                                                                mqcVar2.currency = a2.c;
                                                                                mqcVar2.amount = (long) (Math.pow(10.0d, ck0.h().g(mqcVar2.currency)) * (a2.b / 1000000.0d));
                                                                                mqcVar2.loadingStorePrice = false;
                                                                            }
                                                                        }
                                                                    }
                                                                    if (o5bVar42.p != null) {
                                                                        for (int i11 = 0; i11 < o5bVar42.p.size(); i11++) {
                                                                            mqc mqcVar3 = (mqc) o5bVar42.p.get(i11);
                                                                            if (mqcVar3 != null && mqcVar3.loadingStorePrice) {
                                                                                mqcVar3.missingStorePrice = true;
                                                                            }
                                                                        }
                                                                    }
                                                                    yv7.f(o5bVar42.a).k(227, new Object[0]);
                                                                    return;
                                                                default:
                                                                    int i12 = fk0Var2.a;
                                                                    if (i12 != 0) {
                                                                        o5b.c("BILLING_".concat(ck0.i(i12)));
                                                                        return;
                                                                    }
                                                                    if (list2 != null) {
                                                                        int i13 = 0;
                                                                        while (i13 < list2.size()) {
                                                                            ix8 ix8Var3 = (ix8) list2.get(i13);
                                                                            int i14 = 0;
                                                                            while (true) {
                                                                                if (i14 < arrayList722.size()) {
                                                                                    if (((uqc) arrayList722.get(i14)).store_product.equals(ix8Var3.c)) {
                                                                                        uqcVar = (uqc) arrayList722.get(i14);
                                                                                    } else {
                                                                                        i14++;
                                                                                    }
                                                                                } else {
                                                                                    uqcVar = null;
                                                                                }
                                                                            }
                                                                            if (uqcVar != null && (a3 = ix8Var3.a()) != null) {
                                                                                uqcVar.currency = a3.c;
                                                                                d = d2;
                                                                                uqcVar.amount = (long) (Math.pow(10.0d, ck0.h().g(uqcVar.currency)) * (a3.b / d2));
                                                                                uqcVar.loadingStorePrice = false;
                                                                            } else {
                                                                                d = d2;
                                                                            }
                                                                            i13++;
                                                                            d2 = d;
                                                                        }
                                                                    }
                                                                    if (o5bVar42.j != null) {
                                                                        for (int i15 = 0; i15 < o5bVar42.j.size(); i15++) {
                                                                            uqc uqcVar2 = (uqc) o5bVar42.j.get(i15);
                                                                            if (uqcVar2 != null && uqcVar2.loadingStorePrice) {
                                                                                uqcVar2.missingStorePrice = true;
                                                                            }
                                                                        }
                                                                    }
                                                                    yv7.f(o5bVar42.a).k(225, new Object[0]);
                                                                    return;
                                                            }
                                                        }
                                                    });
                                                    return;
                                                default:
                                                    final o5b o5bVar5 = o5bVar2;
                                                    final ArrayList arrayList8 = arrayList4;
                                                    nm.h3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            lqc lqcVar;
                                                            fx8 a;
                                                            mqc mqcVar2;
                                                            fx8 a2;
                                                            uqc uqcVar;
                                                            double d;
                                                            fx8 a3;
                                                            byte b3 = r5;
                                                            double d2 = 1000000.0d;
                                                            ArrayList arrayList722 = arrayList8;
                                                            List list2 = list;
                                                            fk0 fk0Var2 = fk0Var;
                                                            o5b o5bVar42 = o5bVar5;
                                                            switch (b3) {
                                                                case 0:
                                                                    int i4 = fk0Var2.a;
                                                                    if (i4 != 0) {
                                                                        o5b.c("BILLING_".concat(ck0.i(i4)));
                                                                        return;
                                                                    }
                                                                    if (list2 != null) {
                                                                        for (int i5 = 0; i5 < list2.size(); i5++) {
                                                                            ix8 ix8Var = (ix8) list2.get(i5);
                                                                            int i6 = 0;
                                                                            while (true) {
                                                                                if (i6 < arrayList722.size()) {
                                                                                    if (((lqc) arrayList722.get(i6)).store_product.equals(ix8Var.c)) {
                                                                                        lqcVar = (lqc) arrayList722.get(i6);
                                                                                    } else {
                                                                                        i6++;
                                                                                    }
                                                                                } else {
                                                                                    lqcVar = null;
                                                                                }
                                                                            }
                                                                            if (lqcVar != null && (a = ix8Var.a()) != null) {
                                                                                lqcVar.currency = a.c;
                                                                                lqcVar.amount = (long) (Math.pow(10.0d, ck0.h().g(lqcVar.currency)) * (a.b / 1000000.0d));
                                                                                lqcVar.loadingStorePrice = false;
                                                                            }
                                                                        }
                                                                    }
                                                                    if (o5bVar42.m != null) {
                                                                        for (int i7 = 0; i7 < o5bVar42.m.size(); i7++) {
                                                                            lqc lqcVar2 = (lqc) o5bVar42.m.get(i7);
                                                                            if (lqcVar2 != null && lqcVar2.loadingStorePrice) {
                                                                                lqcVar2.missingStorePrice = true;
                                                                            }
                                                                        }
                                                                    }
                                                                    yv7.f(o5bVar42.a).k(226, new Object[0]);
                                                                    return;
                                                                case 1:
                                                                    int i8 = fk0Var2.a;
                                                                    if (i8 != 0) {
                                                                        o5b.c("BILLING_".concat(ck0.i(i8)));
                                                                        return;
                                                                    }
                                                                    if (list2 != null) {
                                                                        for (int i9 = 0; i9 < list2.size(); i9++) {
                                                                            ix8 ix8Var2 = (ix8) list2.get(i9);
                                                                            int i10 = 0;
                                                                            while (true) {
                                                                                if (i10 < arrayList722.size()) {
                                                                                    if (((mqc) arrayList722.get(i10)).store_product.equals(ix8Var2.c)) {
                                                                                        mqcVar2 = (mqc) arrayList722.get(i10);
                                                                                    } else {
                                                                                        i10++;
                                                                                    }
                                                                                } else {
                                                                                    mqcVar2 = null;
                                                                                }
                                                                            }
                                                                            if (mqcVar2 != null && (a2 = ix8Var2.a()) != null) {
                                                                                mqcVar2.currency = a2.c;
                                                                                mqcVar2.amount = (long) (Math.pow(10.0d, ck0.h().g(mqcVar2.currency)) * (a2.b / 1000000.0d));
                                                                                mqcVar2.loadingStorePrice = false;
                                                                            }
                                                                        }
                                                                    }
                                                                    if (o5bVar42.p != null) {
                                                                        for (int i11 = 0; i11 < o5bVar42.p.size(); i11++) {
                                                                            mqc mqcVar3 = (mqc) o5bVar42.p.get(i11);
                                                                            if (mqcVar3 != null && mqcVar3.loadingStorePrice) {
                                                                                mqcVar3.missingStorePrice = true;
                                                                            }
                                                                        }
                                                                    }
                                                                    yv7.f(o5bVar42.a).k(227, new Object[0]);
                                                                    return;
                                                                default:
                                                                    int i12 = fk0Var2.a;
                                                                    if (i12 != 0) {
                                                                        o5b.c("BILLING_".concat(ck0.i(i12)));
                                                                        return;
                                                                    }
                                                                    if (list2 != null) {
                                                                        int i13 = 0;
                                                                        while (i13 < list2.size()) {
                                                                            ix8 ix8Var3 = (ix8) list2.get(i13);
                                                                            int i14 = 0;
                                                                            while (true) {
                                                                                if (i14 < arrayList722.size()) {
                                                                                    if (((uqc) arrayList722.get(i14)).store_product.equals(ix8Var3.c)) {
                                                                                        uqcVar = (uqc) arrayList722.get(i14);
                                                                                    } else {
                                                                                        i14++;
                                                                                    }
                                                                                } else {
                                                                                    uqcVar = null;
                                                                                }
                                                                            }
                                                                            if (uqcVar != null && (a3 = ix8Var3.a()) != null) {
                                                                                uqcVar.currency = a3.c;
                                                                                d = d2;
                                                                                uqcVar.amount = (long) (Math.pow(10.0d, ck0.h().g(uqcVar.currency)) * (a3.b / d2));
                                                                                uqcVar.loadingStorePrice = false;
                                                                            } else {
                                                                                d = d2;
                                                                            }
                                                                            i13++;
                                                                            d2 = d;
                                                                        }
                                                                    }
                                                                    if (o5bVar42.j != null) {
                                                                        for (int i15 = 0; i15 < o5bVar42.j.size(); i15++) {
                                                                            uqc uqcVar2 = (uqc) o5bVar42.j.get(i15);
                                                                            if (uqcVar2 != null && uqcVar2.loadingStorePrice) {
                                                                                uqcVar2.missingStorePrice = true;
                                                                            }
                                                                        }
                                                                    }
                                                                    yv7.f(o5bVar42.a).k(225, new Object[0]);
                                                                    return;
                                                            }
                                                        }
                                                    });
                                                    return;
                                            }
                                        }
                                    });
                                    return;
                            }
                        }
                    };
                    if (!ck0.h().j()) {
                        ck0.h().i.add(runnable);
                        return;
                    } else {
                        runnable.run();
                        return;
                    }
                }
                return;
            case 1:
                int i2 = o5bVar.a;
                o5bVar.x = false;
                if (tLObject instanceof ggd) {
                    ggd ggdVar = (ggd) tLObject;
                    gj7.w1(i2).q4(ggdVar.users, false);
                    gj7.w1(i2).j4(ggdVar.chats, false);
                    o5bVar.v.addAll(ggdVar.subscriptions);
                    if ((ggdVar.flags & 4) != 0) {
                        z = false;
                    }
                    o5bVar.y = z;
                    o5bVar.w = ggdVar.subscriptions_next_offset;
                    o5bVar.j0(ggdVar.balance);
                    yv7.f(i2).k(230, new Object[0]);
                    return;
                }
                return;
            case 2:
                ArrayList arrayList4 = new ArrayList();
                final ArrayList arrayList5 = new ArrayList();
                if (tLObject instanceof Vector) {
                    ArrayList<T> arrayList6 = ((Vector) tLObject).objects;
                    int size2 = arrayList6.size();
                    int i3 = 0;
                    while (i3 < size2) {
                        Object obj2 = arrayList6.get(i3);
                        i3++;
                        if (obj2 instanceof uqc) {
                            uqc uqcVar = (uqc) obj2;
                            arrayList4.add(uqcVar);
                            if (uqcVar.store_product != null && !y21.b()) {
                                arrayList5.add(uqcVar);
                                uqcVar.loadingStorePrice = true;
                            }
                        }
                    }
                    o5bVar.i = true;
                }
                o5bVar.j = arrayList4;
                o5bVar.h = false;
                yv7.f(o5bVar.a).k(225, new Object[0]);
                if (!arrayList5.isEmpty()) {
                    Runnable runnable2 = new Runnable() {
                        @Override
                        public final void run() {
                            byte b2 = r3;
                            final ArrayList arrayList42 = arrayList5;
                            final o5b o5bVar2 = o5bVar;
                            int i22 = 0;
                            switch (b2) {
                                case 0:
                                    ArrayList arrayList52 = new ArrayList();
                                    for (int i32 = 0; i32 < arrayList42.size(); i32++) {
                                        ?? obj22 = new Object();
                                        obj22.b = "inapp";
                                        obj22.a = ((mqc) arrayList42.get(i32)).store_product;
                                        arrayList52.add(obj22.a());
                                    }
                                    ck0.h().o(arrayList52, new bk0() {
                                        @Override
                                        public final void e(final fk0 fk0Var, final List list) {
                                            switch (r3) {
                                                case 0:
                                                    final o5b o5bVar3 = o5bVar2;
                                                    final ArrayList arrayList62 = arrayList42;
                                                    nm.h3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            lqc lqcVar;
                                                            fx8 a;
                                                            mqc mqcVar2;
                                                            fx8 a2;
                                                            uqc uqcVar2;
                                                            double d;
                                                            fx8 a3;
                                                            byte b3 = r5;
                                                            double d2 = 1000000.0d;
                                                            ArrayList arrayList722 = arrayList62;
                                                            List list2 = list;
                                                            fk0 fk0Var2 = fk0Var;
                                                            o5b o5bVar42 = o5bVar3;
                                                            switch (b3) {
                                                                case 0:
                                                                    int i4 = fk0Var2.a;
                                                                    if (i4 != 0) {
                                                                        o5b.c("BILLING_".concat(ck0.i(i4)));
                                                                        return;
                                                                    }
                                                                    if (list2 != null) {
                                                                        for (int i5 = 0; i5 < list2.size(); i5++) {
                                                                            ix8 ix8Var = (ix8) list2.get(i5);
                                                                            int i6 = 0;
                                                                            while (true) {
                                                                                if (i6 < arrayList722.size()) {
                                                                                    if (((lqc) arrayList722.get(i6)).store_product.equals(ix8Var.c)) {
                                                                                        lqcVar = (lqc) arrayList722.get(i6);
                                                                                    } else {
                                                                                        i6++;
                                                                                    }
                                                                                } else {
                                                                                    lqcVar = null;
                                                                                }
                                                                            }
                                                                            if (lqcVar != null && (a = ix8Var.a()) != null) {
                                                                                lqcVar.currency = a.c;
                                                                                lqcVar.amount = (long) (Math.pow(10.0d, ck0.h().g(lqcVar.currency)) * (a.b / 1000000.0d));
                                                                                lqcVar.loadingStorePrice = false;
                                                                            }
                                                                        }
                                                                    }
                                                                    if (o5bVar42.m != null) {
                                                                        for (int i7 = 0; i7 < o5bVar42.m.size(); i7++) {
                                                                            lqc lqcVar2 = (lqc) o5bVar42.m.get(i7);
                                                                            if (lqcVar2 != null && lqcVar2.loadingStorePrice) {
                                                                                lqcVar2.missingStorePrice = true;
                                                                            }
                                                                        }
                                                                    }
                                                                    yv7.f(o5bVar42.a).k(226, new Object[0]);
                                                                    return;
                                                                case 1:
                                                                    int i8 = fk0Var2.a;
                                                                    if (i8 != 0) {
                                                                        o5b.c("BILLING_".concat(ck0.i(i8)));
                                                                        return;
                                                                    }
                                                                    if (list2 != null) {
                                                                        for (int i9 = 0; i9 < list2.size(); i9++) {
                                                                            ix8 ix8Var2 = (ix8) list2.get(i9);
                                                                            int i10 = 0;
                                                                            while (true) {
                                                                                if (i10 < arrayList722.size()) {
                                                                                    if (((mqc) arrayList722.get(i10)).store_product.equals(ix8Var2.c)) {
                                                                                        mqcVar2 = (mqc) arrayList722.get(i10);
                                                                                    } else {
                                                                                        i10++;
                                                                                    }
                                                                                } else {
                                                                                    mqcVar2 = null;
                                                                                }
                                                                            }
                                                                            if (mqcVar2 != null && (a2 = ix8Var2.a()) != null) {
                                                                                mqcVar2.currency = a2.c;
                                                                                mqcVar2.amount = (long) (Math.pow(10.0d, ck0.h().g(mqcVar2.currency)) * (a2.b / 1000000.0d));
                                                                                mqcVar2.loadingStorePrice = false;
                                                                            }
                                                                        }
                                                                    }
                                                                    if (o5bVar42.p != null) {
                                                                        for (int i11 = 0; i11 < o5bVar42.p.size(); i11++) {
                                                                            mqc mqcVar3 = (mqc) o5bVar42.p.get(i11);
                                                                            if (mqcVar3 != null && mqcVar3.loadingStorePrice) {
                                                                                mqcVar3.missingStorePrice = true;
                                                                            }
                                                                        }
                                                                    }
                                                                    yv7.f(o5bVar42.a).k(227, new Object[0]);
                                                                    return;
                                                                default:
                                                                    int i12 = fk0Var2.a;
                                                                    if (i12 != 0) {
                                                                        o5b.c("BILLING_".concat(ck0.i(i12)));
                                                                        return;
                                                                    }
                                                                    if (list2 != null) {
                                                                        int i13 = 0;
                                                                        while (i13 < list2.size()) {
                                                                            ix8 ix8Var3 = (ix8) list2.get(i13);
                                                                            int i14 = 0;
                                                                            while (true) {
                                                                                if (i14 < arrayList722.size()) {
                                                                                    if (((uqc) arrayList722.get(i14)).store_product.equals(ix8Var3.c)) {
                                                                                        uqcVar2 = (uqc) arrayList722.get(i14);
                                                                                    } else {
                                                                                        i14++;
                                                                                    }
                                                                                } else {
                                                                                    uqcVar2 = null;
                                                                                }
                                                                            }
                                                                            if (uqcVar2 != null && (a3 = ix8Var3.a()) != null) {
                                                                                uqcVar2.currency = a3.c;
                                                                                d = d2;
                                                                                uqcVar2.amount = (long) (Math.pow(10.0d, ck0.h().g(uqcVar2.currency)) * (a3.b / d2));
                                                                                uqcVar2.loadingStorePrice = false;
                                                                            } else {
                                                                                d = d2;
                                                                            }
                                                                            i13++;
                                                                            d2 = d;
                                                                        }
                                                                    }
                                                                    if (o5bVar42.j != null) {
                                                                        for (int i15 = 0; i15 < o5bVar42.j.size(); i15++) {
                                                                            uqc uqcVar22 = (uqc) o5bVar42.j.get(i15);
                                                                            if (uqcVar22 != null && uqcVar22.loadingStorePrice) {
                                                                                uqcVar22.missingStorePrice = true;
                                                                            }
                                                                        }
                                                                    }
                                                                    yv7.f(o5bVar42.a).k(225, new Object[0]);
                                                                    return;
                                                            }
                                                        }
                                                    });
                                                    return;
                                                case 1:
                                                    final o5b o5bVar4 = o5bVar2;
                                                    final ArrayList arrayList72 = arrayList42;
                                                    nm.h3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            lqc lqcVar;
                                                            fx8 a;
                                                            mqc mqcVar2;
                                                            fx8 a2;
                                                            uqc uqcVar2;
                                                            double d;
                                                            fx8 a3;
                                                            byte b3 = r5;
                                                            double d2 = 1000000.0d;
                                                            ArrayList arrayList722 = arrayList72;
                                                            List list2 = list;
                                                            fk0 fk0Var2 = fk0Var;
                                                            o5b o5bVar42 = o5bVar4;
                                                            switch (b3) {
                                                                case 0:
                                                                    int i4 = fk0Var2.a;
                                                                    if (i4 != 0) {
                                                                        o5b.c("BILLING_".concat(ck0.i(i4)));
                                                                        return;
                                                                    }
                                                                    if (list2 != null) {
                                                                        for (int i5 = 0; i5 < list2.size(); i5++) {
                                                                            ix8 ix8Var = (ix8) list2.get(i5);
                                                                            int i6 = 0;
                                                                            while (true) {
                                                                                if (i6 < arrayList722.size()) {
                                                                                    if (((lqc) arrayList722.get(i6)).store_product.equals(ix8Var.c)) {
                                                                                        lqcVar = (lqc) arrayList722.get(i6);
                                                                                    } else {
                                                                                        i6++;
                                                                                    }
                                                                                } else {
                                                                                    lqcVar = null;
                                                                                }
                                                                            }
                                                                            if (lqcVar != null && (a = ix8Var.a()) != null) {
                                                                                lqcVar.currency = a.c;
                                                                                lqcVar.amount = (long) (Math.pow(10.0d, ck0.h().g(lqcVar.currency)) * (a.b / 1000000.0d));
                                                                                lqcVar.loadingStorePrice = false;
                                                                            }
                                                                        }
                                                                    }
                                                                    if (o5bVar42.m != null) {
                                                                        for (int i7 = 0; i7 < o5bVar42.m.size(); i7++) {
                                                                            lqc lqcVar2 = (lqc) o5bVar42.m.get(i7);
                                                                            if (lqcVar2 != null && lqcVar2.loadingStorePrice) {
                                                                                lqcVar2.missingStorePrice = true;
                                                                            }
                                                                        }
                                                                    }
                                                                    yv7.f(o5bVar42.a).k(226, new Object[0]);
                                                                    return;
                                                                case 1:
                                                                    int i8 = fk0Var2.a;
                                                                    if (i8 != 0) {
                                                                        o5b.c("BILLING_".concat(ck0.i(i8)));
                                                                        return;
                                                                    }
                                                                    if (list2 != null) {
                                                                        for (int i9 = 0; i9 < list2.size(); i9++) {
                                                                            ix8 ix8Var2 = (ix8) list2.get(i9);
                                                                            int i10 = 0;
                                                                            while (true) {
                                                                                if (i10 < arrayList722.size()) {
                                                                                    if (((mqc) arrayList722.get(i10)).store_product.equals(ix8Var2.c)) {
                                                                                        mqcVar2 = (mqc) arrayList722.get(i10);
                                                                                    } else {
                                                                                        i10++;
                                                                                    }
                                                                                } else {
                                                                                    mqcVar2 = null;
                                                                                }
                                                                            }
                                                                            if (mqcVar2 != null && (a2 = ix8Var2.a()) != null) {
                                                                                mqcVar2.currency = a2.c;
                                                                                mqcVar2.amount = (long) (Math.pow(10.0d, ck0.h().g(mqcVar2.currency)) * (a2.b / 1000000.0d));
                                                                                mqcVar2.loadingStorePrice = false;
                                                                            }
                                                                        }
                                                                    }
                                                                    if (o5bVar42.p != null) {
                                                                        for (int i11 = 0; i11 < o5bVar42.p.size(); i11++) {
                                                                            mqc mqcVar3 = (mqc) o5bVar42.p.get(i11);
                                                                            if (mqcVar3 != null && mqcVar3.loadingStorePrice) {
                                                                                mqcVar3.missingStorePrice = true;
                                                                            }
                                                                        }
                                                                    }
                                                                    yv7.f(o5bVar42.a).k(227, new Object[0]);
                                                                    return;
                                                                default:
                                                                    int i12 = fk0Var2.a;
                                                                    if (i12 != 0) {
                                                                        o5b.c("BILLING_".concat(ck0.i(i12)));
                                                                        return;
                                                                    }
                                                                    if (list2 != null) {
                                                                        int i13 = 0;
                                                                        while (i13 < list2.size()) {
                                                                            ix8 ix8Var3 = (ix8) list2.get(i13);
                                                                            int i14 = 0;
                                                                            while (true) {
                                                                                if (i14 < arrayList722.size()) {
                                                                                    if (((uqc) arrayList722.get(i14)).store_product.equals(ix8Var3.c)) {
                                                                                        uqcVar2 = (uqc) arrayList722.get(i14);
                                                                                    } else {
                                                                                        i14++;
                                                                                    }
                                                                                } else {
                                                                                    uqcVar2 = null;
                                                                                }
                                                                            }
                                                                            if (uqcVar2 != null && (a3 = ix8Var3.a()) != null) {
                                                                                uqcVar2.currency = a3.c;
                                                                                d = d2;
                                                                                uqcVar2.amount = (long) (Math.pow(10.0d, ck0.h().g(uqcVar2.currency)) * (a3.b / d2));
                                                                                uqcVar2.loadingStorePrice = false;
                                                                            } else {
                                                                                d = d2;
                                                                            }
                                                                            i13++;
                                                                            d2 = d;
                                                                        }
                                                                    }
                                                                    if (o5bVar42.j != null) {
                                                                        for (int i15 = 0; i15 < o5bVar42.j.size(); i15++) {
                                                                            uqc uqcVar22 = (uqc) o5bVar42.j.get(i15);
                                                                            if (uqcVar22 != null && uqcVar22.loadingStorePrice) {
                                                                                uqcVar22.missingStorePrice = true;
                                                                            }
                                                                        }
                                                                    }
                                                                    yv7.f(o5bVar42.a).k(225, new Object[0]);
                                                                    return;
                                                            }
                                                        }
                                                    });
                                                    return;
                                                default:
                                                    final o5b o5bVar5 = o5bVar2;
                                                    final ArrayList arrayList8 = arrayList42;
                                                    nm.h3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            lqc lqcVar;
                                                            fx8 a;
                                                            mqc mqcVar2;
                                                            fx8 a2;
                                                            uqc uqcVar2;
                                                            double d;
                                                            fx8 a3;
                                                            byte b3 = r5;
                                                            double d2 = 1000000.0d;
                                                            ArrayList arrayList722 = arrayList8;
                                                            List list2 = list;
                                                            fk0 fk0Var2 = fk0Var;
                                                            o5b o5bVar42 = o5bVar5;
                                                            switch (b3) {
                                                                case 0:
                                                                    int i4 = fk0Var2.a;
                                                                    if (i4 != 0) {
                                                                        o5b.c("BILLING_".concat(ck0.i(i4)));
                                                                        return;
                                                                    }
                                                                    if (list2 != null) {
                                                                        for (int i5 = 0; i5 < list2.size(); i5++) {
                                                                            ix8 ix8Var = (ix8) list2.get(i5);
                                                                            int i6 = 0;
                                                                            while (true) {
                                                                                if (i6 < arrayList722.size()) {
                                                                                    if (((lqc) arrayList722.get(i6)).store_product.equals(ix8Var.c)) {
                                                                                        lqcVar = (lqc) arrayList722.get(i6);
                                                                                    } else {
                                                                                        i6++;
                                                                                    }
                                                                                } else {
                                                                                    lqcVar = null;
                                                                                }
                                                                            }
                                                                            if (lqcVar != null && (a = ix8Var.a()) != null) {
                                                                                lqcVar.currency = a.c;
                                                                                lqcVar.amount = (long) (Math.pow(10.0d, ck0.h().g(lqcVar.currency)) * (a.b / 1000000.0d));
                                                                                lqcVar.loadingStorePrice = false;
                                                                            }
                                                                        }
                                                                    }
                                                                    if (o5bVar42.m != null) {
                                                                        for (int i7 = 0; i7 < o5bVar42.m.size(); i7++) {
                                                                            lqc lqcVar2 = (lqc) o5bVar42.m.get(i7);
                                                                            if (lqcVar2 != null && lqcVar2.loadingStorePrice) {
                                                                                lqcVar2.missingStorePrice = true;
                                                                            }
                                                                        }
                                                                    }
                                                                    yv7.f(o5bVar42.a).k(226, new Object[0]);
                                                                    return;
                                                                case 1:
                                                                    int i8 = fk0Var2.a;
                                                                    if (i8 != 0) {
                                                                        o5b.c("BILLING_".concat(ck0.i(i8)));
                                                                        return;
                                                                    }
                                                                    if (list2 != null) {
                                                                        for (int i9 = 0; i9 < list2.size(); i9++) {
                                                                            ix8 ix8Var2 = (ix8) list2.get(i9);
                                                                            int i10 = 0;
                                                                            while (true) {
                                                                                if (i10 < arrayList722.size()) {
                                                                                    if (((mqc) arrayList722.get(i10)).store_product.equals(ix8Var2.c)) {
                                                                                        mqcVar2 = (mqc) arrayList722.get(i10);
                                                                                    } else {
                                                                                        i10++;
                                                                                    }
                                                                                } else {
                                                                                    mqcVar2 = null;
                                                                                }
                                                                            }
                                                                            if (mqcVar2 != null && (a2 = ix8Var2.a()) != null) {
                                                                                mqcVar2.currency = a2.c;
                                                                                mqcVar2.amount = (long) (Math.pow(10.0d, ck0.h().g(mqcVar2.currency)) * (a2.b / 1000000.0d));
                                                                                mqcVar2.loadingStorePrice = false;
                                                                            }
                                                                        }
                                                                    }
                                                                    if (o5bVar42.p != null) {
                                                                        for (int i11 = 0; i11 < o5bVar42.p.size(); i11++) {
                                                                            mqc mqcVar3 = (mqc) o5bVar42.p.get(i11);
                                                                            if (mqcVar3 != null && mqcVar3.loadingStorePrice) {
                                                                                mqcVar3.missingStorePrice = true;
                                                                            }
                                                                        }
                                                                    }
                                                                    yv7.f(o5bVar42.a).k(227, new Object[0]);
                                                                    return;
                                                                default:
                                                                    int i12 = fk0Var2.a;
                                                                    if (i12 != 0) {
                                                                        o5b.c("BILLING_".concat(ck0.i(i12)));
                                                                        return;
                                                                    }
                                                                    if (list2 != null) {
                                                                        int i13 = 0;
                                                                        while (i13 < list2.size()) {
                                                                            ix8 ix8Var3 = (ix8) list2.get(i13);
                                                                            int i14 = 0;
                                                                            while (true) {
                                                                                if (i14 < arrayList722.size()) {
                                                                                    if (((uqc) arrayList722.get(i14)).store_product.equals(ix8Var3.c)) {
                                                                                        uqcVar2 = (uqc) arrayList722.get(i14);
                                                                                    } else {
                                                                                        i14++;
                                                                                    }
                                                                                } else {
                                                                                    uqcVar2 = null;
                                                                                }
                                                                            }
                                                                            if (uqcVar2 != null && (a3 = ix8Var3.a()) != null) {
                                                                                uqcVar2.currency = a3.c;
                                                                                d = d2;
                                                                                uqcVar2.amount = (long) (Math.pow(10.0d, ck0.h().g(uqcVar2.currency)) * (a3.b / d2));
                                                                                uqcVar2.loadingStorePrice = false;
                                                                            } else {
                                                                                d = d2;
                                                                            }
                                                                            i13++;
                                                                            d2 = d;
                                                                        }
                                                                    }
                                                                    if (o5bVar42.j != null) {
                                                                        for (int i15 = 0; i15 < o5bVar42.j.size(); i15++) {
                                                                            uqc uqcVar22 = (uqc) o5bVar42.j.get(i15);
                                                                            if (uqcVar22 != null && uqcVar22.loadingStorePrice) {
                                                                                uqcVar22.missingStorePrice = true;
                                                                            }
                                                                        }
                                                                    }
                                                                    yv7.f(o5bVar42.a).k(225, new Object[0]);
                                                                    return;
                                                            }
                                                        }
                                                    });
                                                    return;
                                            }
                                        }
                                    });
                                    return;
                                case 1:
                                    ArrayList arrayList62 = new ArrayList();
                                    while (i22 < arrayList42.size()) {
                                        ?? obj3 = new Object();
                                        obj3.b = "inapp";
                                        obj3.a = ((uqc) arrayList42.get(i22)).store_product;
                                        arrayList62.add(obj3.a());
                                        i22++;
                                    }
                                    ck0.h().o(arrayList62, new bk0() {
                                        @Override
                                        public final void e(final fk0 fk0Var, final List list) {
                                            switch (r3) {
                                                case 0:
                                                    final o5b o5bVar3 = o5bVar2;
                                                    final ArrayList arrayList622 = arrayList42;
                                                    nm.h3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            lqc lqcVar;
                                                            fx8 a;
                                                            mqc mqcVar2;
                                                            fx8 a2;
                                                            uqc uqcVar2;
                                                            double d;
                                                            fx8 a3;
                                                            byte b3 = r5;
                                                            double d2 = 1000000.0d;
                                                            ArrayList arrayList722 = arrayList622;
                                                            List list2 = list;
                                                            fk0 fk0Var2 = fk0Var;
                                                            o5b o5bVar42 = o5bVar3;
                                                            switch (b3) {
                                                                case 0:
                                                                    int i4 = fk0Var2.a;
                                                                    if (i4 != 0) {
                                                                        o5b.c("BILLING_".concat(ck0.i(i4)));
                                                                        return;
                                                                    }
                                                                    if (list2 != null) {
                                                                        for (int i5 = 0; i5 < list2.size(); i5++) {
                                                                            ix8 ix8Var = (ix8) list2.get(i5);
                                                                            int i6 = 0;
                                                                            while (true) {
                                                                                if (i6 < arrayList722.size()) {
                                                                                    if (((lqc) arrayList722.get(i6)).store_product.equals(ix8Var.c)) {
                                                                                        lqcVar = (lqc) arrayList722.get(i6);
                                                                                    } else {
                                                                                        i6++;
                                                                                    }
                                                                                } else {
                                                                                    lqcVar = null;
                                                                                }
                                                                            }
                                                                            if (lqcVar != null && (a = ix8Var.a()) != null) {
                                                                                lqcVar.currency = a.c;
                                                                                lqcVar.amount = (long) (Math.pow(10.0d, ck0.h().g(lqcVar.currency)) * (a.b / 1000000.0d));
                                                                                lqcVar.loadingStorePrice = false;
                                                                            }
                                                                        }
                                                                    }
                                                                    if (o5bVar42.m != null) {
                                                                        for (int i7 = 0; i7 < o5bVar42.m.size(); i7++) {
                                                                            lqc lqcVar2 = (lqc) o5bVar42.m.get(i7);
                                                                            if (lqcVar2 != null && lqcVar2.loadingStorePrice) {
                                                                                lqcVar2.missingStorePrice = true;
                                                                            }
                                                                        }
                                                                    }
                                                                    yv7.f(o5bVar42.a).k(226, new Object[0]);
                                                                    return;
                                                                case 1:
                                                                    int i8 = fk0Var2.a;
                                                                    if (i8 != 0) {
                                                                        o5b.c("BILLING_".concat(ck0.i(i8)));
                                                                        return;
                                                                    }
                                                                    if (list2 != null) {
                                                                        for (int i9 = 0; i9 < list2.size(); i9++) {
                                                                            ix8 ix8Var2 = (ix8) list2.get(i9);
                                                                            int i10 = 0;
                                                                            while (true) {
                                                                                if (i10 < arrayList722.size()) {
                                                                                    if (((mqc) arrayList722.get(i10)).store_product.equals(ix8Var2.c)) {
                                                                                        mqcVar2 = (mqc) arrayList722.get(i10);
                                                                                    } else {
                                                                                        i10++;
                                                                                    }
                                                                                } else {
                                                                                    mqcVar2 = null;
                                                                                }
                                                                            }
                                                                            if (mqcVar2 != null && (a2 = ix8Var2.a()) != null) {
                                                                                mqcVar2.currency = a2.c;
                                                                                mqcVar2.amount = (long) (Math.pow(10.0d, ck0.h().g(mqcVar2.currency)) * (a2.b / 1000000.0d));
                                                                                mqcVar2.loadingStorePrice = false;
                                                                            }
                                                                        }
                                                                    }
                                                                    if (o5bVar42.p != null) {
                                                                        for (int i11 = 0; i11 < o5bVar42.p.size(); i11++) {
                                                                            mqc mqcVar3 = (mqc) o5bVar42.p.get(i11);
                                                                            if (mqcVar3 != null && mqcVar3.loadingStorePrice) {
                                                                                mqcVar3.missingStorePrice = true;
                                                                            }
                                                                        }
                                                                    }
                                                                    yv7.f(o5bVar42.a).k(227, new Object[0]);
                                                                    return;
                                                                default:
                                                                    int i12 = fk0Var2.a;
                                                                    if (i12 != 0) {
                                                                        o5b.c("BILLING_".concat(ck0.i(i12)));
                                                                        return;
                                                                    }
                                                                    if (list2 != null) {
                                                                        int i13 = 0;
                                                                        while (i13 < list2.size()) {
                                                                            ix8 ix8Var3 = (ix8) list2.get(i13);
                                                                            int i14 = 0;
                                                                            while (true) {
                                                                                if (i14 < arrayList722.size()) {
                                                                                    if (((uqc) arrayList722.get(i14)).store_product.equals(ix8Var3.c)) {
                                                                                        uqcVar2 = (uqc) arrayList722.get(i14);
                                                                                    } else {
                                                                                        i14++;
                                                                                    }
                                                                                } else {
                                                                                    uqcVar2 = null;
                                                                                }
                                                                            }
                                                                            if (uqcVar2 != null && (a3 = ix8Var3.a()) != null) {
                                                                                uqcVar2.currency = a3.c;
                                                                                d = d2;
                                                                                uqcVar2.amount = (long) (Math.pow(10.0d, ck0.h().g(uqcVar2.currency)) * (a3.b / d2));
                                                                                uqcVar2.loadingStorePrice = false;
                                                                            } else {
                                                                                d = d2;
                                                                            }
                                                                            i13++;
                                                                            d2 = d;
                                                                        }
                                                                    }
                                                                    if (o5bVar42.j != null) {
                                                                        for (int i15 = 0; i15 < o5bVar42.j.size(); i15++) {
                                                                            uqc uqcVar22 = (uqc) o5bVar42.j.get(i15);
                                                                            if (uqcVar22 != null && uqcVar22.loadingStorePrice) {
                                                                                uqcVar22.missingStorePrice = true;
                                                                            }
                                                                        }
                                                                    }
                                                                    yv7.f(o5bVar42.a).k(225, new Object[0]);
                                                                    return;
                                                            }
                                                        }
                                                    });
                                                    return;
                                                case 1:
                                                    final o5b o5bVar4 = o5bVar2;
                                                    final ArrayList arrayList72 = arrayList42;
                                                    nm.h3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            lqc lqcVar;
                                                            fx8 a;
                                                            mqc mqcVar2;
                                                            fx8 a2;
                                                            uqc uqcVar2;
                                                            double d;
                                                            fx8 a3;
                                                            byte b3 = r5;
                                                            double d2 = 1000000.0d;
                                                            ArrayList arrayList722 = arrayList72;
                                                            List list2 = list;
                                                            fk0 fk0Var2 = fk0Var;
                                                            o5b o5bVar42 = o5bVar4;
                                                            switch (b3) {
                                                                case 0:
                                                                    int i4 = fk0Var2.a;
                                                                    if (i4 != 0) {
                                                                        o5b.c("BILLING_".concat(ck0.i(i4)));
                                                                        return;
                                                                    }
                                                                    if (list2 != null) {
                                                                        for (int i5 = 0; i5 < list2.size(); i5++) {
                                                                            ix8 ix8Var = (ix8) list2.get(i5);
                                                                            int i6 = 0;
                                                                            while (true) {
                                                                                if (i6 < arrayList722.size()) {
                                                                                    if (((lqc) arrayList722.get(i6)).store_product.equals(ix8Var.c)) {
                                                                                        lqcVar = (lqc) arrayList722.get(i6);
                                                                                    } else {
                                                                                        i6++;
                                                                                    }
                                                                                } else {
                                                                                    lqcVar = null;
                                                                                }
                                                                            }
                                                                            if (lqcVar != null && (a = ix8Var.a()) != null) {
                                                                                lqcVar.currency = a.c;
                                                                                lqcVar.amount = (long) (Math.pow(10.0d, ck0.h().g(lqcVar.currency)) * (a.b / 1000000.0d));
                                                                                lqcVar.loadingStorePrice = false;
                                                                            }
                                                                        }
                                                                    }
                                                                    if (o5bVar42.m != null) {
                                                                        for (int i7 = 0; i7 < o5bVar42.m.size(); i7++) {
                                                                            lqc lqcVar2 = (lqc) o5bVar42.m.get(i7);
                                                                            if (lqcVar2 != null && lqcVar2.loadingStorePrice) {
                                                                                lqcVar2.missingStorePrice = true;
                                                                            }
                                                                        }
                                                                    }
                                                                    yv7.f(o5bVar42.a).k(226, new Object[0]);
                                                                    return;
                                                                case 1:
                                                                    int i8 = fk0Var2.a;
                                                                    if (i8 != 0) {
                                                                        o5b.c("BILLING_".concat(ck0.i(i8)));
                                                                        return;
                                                                    }
                                                                    if (list2 != null) {
                                                                        for (int i9 = 0; i9 < list2.size(); i9++) {
                                                                            ix8 ix8Var2 = (ix8) list2.get(i9);
                                                                            int i10 = 0;
                                                                            while (true) {
                                                                                if (i10 < arrayList722.size()) {
                                                                                    if (((mqc) arrayList722.get(i10)).store_product.equals(ix8Var2.c)) {
                                                                                        mqcVar2 = (mqc) arrayList722.get(i10);
                                                                                    } else {
                                                                                        i10++;
                                                                                    }
                                                                                } else {
                                                                                    mqcVar2 = null;
                                                                                }
                                                                            }
                                                                            if (mqcVar2 != null && (a2 = ix8Var2.a()) != null) {
                                                                                mqcVar2.currency = a2.c;
                                                                                mqcVar2.amount = (long) (Math.pow(10.0d, ck0.h().g(mqcVar2.currency)) * (a2.b / 1000000.0d));
                                                                                mqcVar2.loadingStorePrice = false;
                                                                            }
                                                                        }
                                                                    }
                                                                    if (o5bVar42.p != null) {
                                                                        for (int i11 = 0; i11 < o5bVar42.p.size(); i11++) {
                                                                            mqc mqcVar3 = (mqc) o5bVar42.p.get(i11);
                                                                            if (mqcVar3 != null && mqcVar3.loadingStorePrice) {
                                                                                mqcVar3.missingStorePrice = true;
                                                                            }
                                                                        }
                                                                    }
                                                                    yv7.f(o5bVar42.a).k(227, new Object[0]);
                                                                    return;
                                                                default:
                                                                    int i12 = fk0Var2.a;
                                                                    if (i12 != 0) {
                                                                        o5b.c("BILLING_".concat(ck0.i(i12)));
                                                                        return;
                                                                    }
                                                                    if (list2 != null) {
                                                                        int i13 = 0;
                                                                        while (i13 < list2.size()) {
                                                                            ix8 ix8Var3 = (ix8) list2.get(i13);
                                                                            int i14 = 0;
                                                                            while (true) {
                                                                                if (i14 < arrayList722.size()) {
                                                                                    if (((uqc) arrayList722.get(i14)).store_product.equals(ix8Var3.c)) {
                                                                                        uqcVar2 = (uqc) arrayList722.get(i14);
                                                                                    } else {
                                                                                        i14++;
                                                                                    }
                                                                                } else {
                                                                                    uqcVar2 = null;
                                                                                }
                                                                            }
                                                                            if (uqcVar2 != null && (a3 = ix8Var3.a()) != null) {
                                                                                uqcVar2.currency = a3.c;
                                                                                d = d2;
                                                                                uqcVar2.amount = (long) (Math.pow(10.0d, ck0.h().g(uqcVar2.currency)) * (a3.b / d2));
                                                                                uqcVar2.loadingStorePrice = false;
                                                                            } else {
                                                                                d = d2;
                                                                            }
                                                                            i13++;
                                                                            d2 = d;
                                                                        }
                                                                    }
                                                                    if (o5bVar42.j != null) {
                                                                        for (int i15 = 0; i15 < o5bVar42.j.size(); i15++) {
                                                                            uqc uqcVar22 = (uqc) o5bVar42.j.get(i15);
                                                                            if (uqcVar22 != null && uqcVar22.loadingStorePrice) {
                                                                                uqcVar22.missingStorePrice = true;
                                                                            }
                                                                        }
                                                                    }
                                                                    yv7.f(o5bVar42.a).k(225, new Object[0]);
                                                                    return;
                                                            }
                                                        }
                                                    });
                                                    return;
                                                default:
                                                    final o5b o5bVar5 = o5bVar2;
                                                    final ArrayList arrayList8 = arrayList42;
                                                    nm.h3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            lqc lqcVar;
                                                            fx8 a;
                                                            mqc mqcVar2;
                                                            fx8 a2;
                                                            uqc uqcVar2;
                                                            double d;
                                                            fx8 a3;
                                                            byte b3 = r5;
                                                            double d2 = 1000000.0d;
                                                            ArrayList arrayList722 = arrayList8;
                                                            List list2 = list;
                                                            fk0 fk0Var2 = fk0Var;
                                                            o5b o5bVar42 = o5bVar5;
                                                            switch (b3) {
                                                                case 0:
                                                                    int i4 = fk0Var2.a;
                                                                    if (i4 != 0) {
                                                                        o5b.c("BILLING_".concat(ck0.i(i4)));
                                                                        return;
                                                                    }
                                                                    if (list2 != null) {
                                                                        for (int i5 = 0; i5 < list2.size(); i5++) {
                                                                            ix8 ix8Var = (ix8) list2.get(i5);
                                                                            int i6 = 0;
                                                                            while (true) {
                                                                                if (i6 < arrayList722.size()) {
                                                                                    if (((lqc) arrayList722.get(i6)).store_product.equals(ix8Var.c)) {
                                                                                        lqcVar = (lqc) arrayList722.get(i6);
                                                                                    } else {
                                                                                        i6++;
                                                                                    }
                                                                                } else {
                                                                                    lqcVar = null;
                                                                                }
                                                                            }
                                                                            if (lqcVar != null && (a = ix8Var.a()) != null) {
                                                                                lqcVar.currency = a.c;
                                                                                lqcVar.amount = (long) (Math.pow(10.0d, ck0.h().g(lqcVar.currency)) * (a.b / 1000000.0d));
                                                                                lqcVar.loadingStorePrice = false;
                                                                            }
                                                                        }
                                                                    }
                                                                    if (o5bVar42.m != null) {
                                                                        for (int i7 = 0; i7 < o5bVar42.m.size(); i7++) {
                                                                            lqc lqcVar2 = (lqc) o5bVar42.m.get(i7);
                                                                            if (lqcVar2 != null && lqcVar2.loadingStorePrice) {
                                                                                lqcVar2.missingStorePrice = true;
                                                                            }
                                                                        }
                                                                    }
                                                                    yv7.f(o5bVar42.a).k(226, new Object[0]);
                                                                    return;
                                                                case 1:
                                                                    int i8 = fk0Var2.a;
                                                                    if (i8 != 0) {
                                                                        o5b.c("BILLING_".concat(ck0.i(i8)));
                                                                        return;
                                                                    }
                                                                    if (list2 != null) {
                                                                        for (int i9 = 0; i9 < list2.size(); i9++) {
                                                                            ix8 ix8Var2 = (ix8) list2.get(i9);
                                                                            int i10 = 0;
                                                                            while (true) {
                                                                                if (i10 < arrayList722.size()) {
                                                                                    if (((mqc) arrayList722.get(i10)).store_product.equals(ix8Var2.c)) {
                                                                                        mqcVar2 = (mqc) arrayList722.get(i10);
                                                                                    } else {
                                                                                        i10++;
                                                                                    }
                                                                                } else {
                                                                                    mqcVar2 = null;
                                                                                }
                                                                            }
                                                                            if (mqcVar2 != null && (a2 = ix8Var2.a()) != null) {
                                                                                mqcVar2.currency = a2.c;
                                                                                mqcVar2.amount = (long) (Math.pow(10.0d, ck0.h().g(mqcVar2.currency)) * (a2.b / 1000000.0d));
                                                                                mqcVar2.loadingStorePrice = false;
                                                                            }
                                                                        }
                                                                    }
                                                                    if (o5bVar42.p != null) {
                                                                        for (int i11 = 0; i11 < o5bVar42.p.size(); i11++) {
                                                                            mqc mqcVar3 = (mqc) o5bVar42.p.get(i11);
                                                                            if (mqcVar3 != null && mqcVar3.loadingStorePrice) {
                                                                                mqcVar3.missingStorePrice = true;
                                                                            }
                                                                        }
                                                                    }
                                                                    yv7.f(o5bVar42.a).k(227, new Object[0]);
                                                                    return;
                                                                default:
                                                                    int i12 = fk0Var2.a;
                                                                    if (i12 != 0) {
                                                                        o5b.c("BILLING_".concat(ck0.i(i12)));
                                                                        return;
                                                                    }
                                                                    if (list2 != null) {
                                                                        int i13 = 0;
                                                                        while (i13 < list2.size()) {
                                                                            ix8 ix8Var3 = (ix8) list2.get(i13);
                                                                            int i14 = 0;
                                                                            while (true) {
                                                                                if (i14 < arrayList722.size()) {
                                                                                    if (((uqc) arrayList722.get(i14)).store_product.equals(ix8Var3.c)) {
                                                                                        uqcVar2 = (uqc) arrayList722.get(i14);
                                                                                    } else {
                                                                                        i14++;
                                                                                    }
                                                                                } else {
                                                                                    uqcVar2 = null;
                                                                                }
                                                                            }
                                                                            if (uqcVar2 != null && (a3 = ix8Var3.a()) != null) {
                                                                                uqcVar2.currency = a3.c;
                                                                                d = d2;
                                                                                uqcVar2.amount = (long) (Math.pow(10.0d, ck0.h().g(uqcVar2.currency)) * (a3.b / d2));
                                                                                uqcVar2.loadingStorePrice = false;
                                                                            } else {
                                                                                d = d2;
                                                                            }
                                                                            i13++;
                                                                            d2 = d;
                                                                        }
                                                                    }
                                                                    if (o5bVar42.j != null) {
                                                                        for (int i15 = 0; i15 < o5bVar42.j.size(); i15++) {
                                                                            uqc uqcVar22 = (uqc) o5bVar42.j.get(i15);
                                                                            if (uqcVar22 != null && uqcVar22.loadingStorePrice) {
                                                                                uqcVar22.missingStorePrice = true;
                                                                            }
                                                                        }
                                                                    }
                                                                    yv7.f(o5bVar42.a).k(225, new Object[0]);
                                                                    return;
                                                            }
                                                        }
                                                    });
                                                    return;
                                            }
                                        }
                                    });
                                    return;
                                default:
                                    ArrayList arrayList7 = new ArrayList();
                                    while (i22 < arrayList42.size()) {
                                        ?? obj4 = new Object();
                                        obj4.b = "inapp";
                                        obj4.a = ((lqc) arrayList42.get(i22)).store_product;
                                        arrayList7.add(obj4.a());
                                        i22++;
                                    }
                                    ck0.h().o(arrayList7, new bk0() {
                                        @Override
                                        public final void e(final fk0 fk0Var, final List list) {
                                            switch (r3) {
                                                case 0:
                                                    final o5b o5bVar3 = o5bVar2;
                                                    final ArrayList arrayList622 = arrayList42;
                                                    nm.h3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            lqc lqcVar;
                                                            fx8 a;
                                                            mqc mqcVar2;
                                                            fx8 a2;
                                                            uqc uqcVar2;
                                                            double d;
                                                            fx8 a3;
                                                            byte b3 = r5;
                                                            double d2 = 1000000.0d;
                                                            ArrayList arrayList722 = arrayList622;
                                                            List list2 = list;
                                                            fk0 fk0Var2 = fk0Var;
                                                            o5b o5bVar42 = o5bVar3;
                                                            switch (b3) {
                                                                case 0:
                                                                    int i4 = fk0Var2.a;
                                                                    if (i4 != 0) {
                                                                        o5b.c("BILLING_".concat(ck0.i(i4)));
                                                                        return;
                                                                    }
                                                                    if (list2 != null) {
                                                                        for (int i5 = 0; i5 < list2.size(); i5++) {
                                                                            ix8 ix8Var = (ix8) list2.get(i5);
                                                                            int i6 = 0;
                                                                            while (true) {
                                                                                if (i6 < arrayList722.size()) {
                                                                                    if (((lqc) arrayList722.get(i6)).store_product.equals(ix8Var.c)) {
                                                                                        lqcVar = (lqc) arrayList722.get(i6);
                                                                                    } else {
                                                                                        i6++;
                                                                                    }
                                                                                } else {
                                                                                    lqcVar = null;
                                                                                }
                                                                            }
                                                                            if (lqcVar != null && (a = ix8Var.a()) != null) {
                                                                                lqcVar.currency = a.c;
                                                                                lqcVar.amount = (long) (Math.pow(10.0d, ck0.h().g(lqcVar.currency)) * (a.b / 1000000.0d));
                                                                                lqcVar.loadingStorePrice = false;
                                                                            }
                                                                        }
                                                                    }
                                                                    if (o5bVar42.m != null) {
                                                                        for (int i7 = 0; i7 < o5bVar42.m.size(); i7++) {
                                                                            lqc lqcVar2 = (lqc) o5bVar42.m.get(i7);
                                                                            if (lqcVar2 != null && lqcVar2.loadingStorePrice) {
                                                                                lqcVar2.missingStorePrice = true;
                                                                            }
                                                                        }
                                                                    }
                                                                    yv7.f(o5bVar42.a).k(226, new Object[0]);
                                                                    return;
                                                                case 1:
                                                                    int i8 = fk0Var2.a;
                                                                    if (i8 != 0) {
                                                                        o5b.c("BILLING_".concat(ck0.i(i8)));
                                                                        return;
                                                                    }
                                                                    if (list2 != null) {
                                                                        for (int i9 = 0; i9 < list2.size(); i9++) {
                                                                            ix8 ix8Var2 = (ix8) list2.get(i9);
                                                                            int i10 = 0;
                                                                            while (true) {
                                                                                if (i10 < arrayList722.size()) {
                                                                                    if (((mqc) arrayList722.get(i10)).store_product.equals(ix8Var2.c)) {
                                                                                        mqcVar2 = (mqc) arrayList722.get(i10);
                                                                                    } else {
                                                                                        i10++;
                                                                                    }
                                                                                } else {
                                                                                    mqcVar2 = null;
                                                                                }
                                                                            }
                                                                            if (mqcVar2 != null && (a2 = ix8Var2.a()) != null) {
                                                                                mqcVar2.currency = a2.c;
                                                                                mqcVar2.amount = (long) (Math.pow(10.0d, ck0.h().g(mqcVar2.currency)) * (a2.b / 1000000.0d));
                                                                                mqcVar2.loadingStorePrice = false;
                                                                            }
                                                                        }
                                                                    }
                                                                    if (o5bVar42.p != null) {
                                                                        for (int i11 = 0; i11 < o5bVar42.p.size(); i11++) {
                                                                            mqc mqcVar3 = (mqc) o5bVar42.p.get(i11);
                                                                            if (mqcVar3 != null && mqcVar3.loadingStorePrice) {
                                                                                mqcVar3.missingStorePrice = true;
                                                                            }
                                                                        }
                                                                    }
                                                                    yv7.f(o5bVar42.a).k(227, new Object[0]);
                                                                    return;
                                                                default:
                                                                    int i12 = fk0Var2.a;
                                                                    if (i12 != 0) {
                                                                        o5b.c("BILLING_".concat(ck0.i(i12)));
                                                                        return;
                                                                    }
                                                                    if (list2 != null) {
                                                                        int i13 = 0;
                                                                        while (i13 < list2.size()) {
                                                                            ix8 ix8Var3 = (ix8) list2.get(i13);
                                                                            int i14 = 0;
                                                                            while (true) {
                                                                                if (i14 < arrayList722.size()) {
                                                                                    if (((uqc) arrayList722.get(i14)).store_product.equals(ix8Var3.c)) {
                                                                                        uqcVar2 = (uqc) arrayList722.get(i14);
                                                                                    } else {
                                                                                        i14++;
                                                                                    }
                                                                                } else {
                                                                                    uqcVar2 = null;
                                                                                }
                                                                            }
                                                                            if (uqcVar2 != null && (a3 = ix8Var3.a()) != null) {
                                                                                uqcVar2.currency = a3.c;
                                                                                d = d2;
                                                                                uqcVar2.amount = (long) (Math.pow(10.0d, ck0.h().g(uqcVar2.currency)) * (a3.b / d2));
                                                                                uqcVar2.loadingStorePrice = false;
                                                                            } else {
                                                                                d = d2;
                                                                            }
                                                                            i13++;
                                                                            d2 = d;
                                                                        }
                                                                    }
                                                                    if (o5bVar42.j != null) {
                                                                        for (int i15 = 0; i15 < o5bVar42.j.size(); i15++) {
                                                                            uqc uqcVar22 = (uqc) o5bVar42.j.get(i15);
                                                                            if (uqcVar22 != null && uqcVar22.loadingStorePrice) {
                                                                                uqcVar22.missingStorePrice = true;
                                                                            }
                                                                        }
                                                                    }
                                                                    yv7.f(o5bVar42.a).k(225, new Object[0]);
                                                                    return;
                                                            }
                                                        }
                                                    });
                                                    return;
                                                case 1:
                                                    final o5b o5bVar4 = o5bVar2;
                                                    final ArrayList arrayList72 = arrayList42;
                                                    nm.h3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            lqc lqcVar;
                                                            fx8 a;
                                                            mqc mqcVar2;
                                                            fx8 a2;
                                                            uqc uqcVar2;
                                                            double d;
                                                            fx8 a3;
                                                            byte b3 = r5;
                                                            double d2 = 1000000.0d;
                                                            ArrayList arrayList722 = arrayList72;
                                                            List list2 = list;
                                                            fk0 fk0Var2 = fk0Var;
                                                            o5b o5bVar42 = o5bVar4;
                                                            switch (b3) {
                                                                case 0:
                                                                    int i4 = fk0Var2.a;
                                                                    if (i4 != 0) {
                                                                        o5b.c("BILLING_".concat(ck0.i(i4)));
                                                                        return;
                                                                    }
                                                                    if (list2 != null) {
                                                                        for (int i5 = 0; i5 < list2.size(); i5++) {
                                                                            ix8 ix8Var = (ix8) list2.get(i5);
                                                                            int i6 = 0;
                                                                            while (true) {
                                                                                if (i6 < arrayList722.size()) {
                                                                                    if (((lqc) arrayList722.get(i6)).store_product.equals(ix8Var.c)) {
                                                                                        lqcVar = (lqc) arrayList722.get(i6);
                                                                                    } else {
                                                                                        i6++;
                                                                                    }
                                                                                } else {
                                                                                    lqcVar = null;
                                                                                }
                                                                            }
                                                                            if (lqcVar != null && (a = ix8Var.a()) != null) {
                                                                                lqcVar.currency = a.c;
                                                                                lqcVar.amount = (long) (Math.pow(10.0d, ck0.h().g(lqcVar.currency)) * (a.b / 1000000.0d));
                                                                                lqcVar.loadingStorePrice = false;
                                                                            }
                                                                        }
                                                                    }
                                                                    if (o5bVar42.m != null) {
                                                                        for (int i7 = 0; i7 < o5bVar42.m.size(); i7++) {
                                                                            lqc lqcVar2 = (lqc) o5bVar42.m.get(i7);
                                                                            if (lqcVar2 != null && lqcVar2.loadingStorePrice) {
                                                                                lqcVar2.missingStorePrice = true;
                                                                            }
                                                                        }
                                                                    }
                                                                    yv7.f(o5bVar42.a).k(226, new Object[0]);
                                                                    return;
                                                                case 1:
                                                                    int i8 = fk0Var2.a;
                                                                    if (i8 != 0) {
                                                                        o5b.c("BILLING_".concat(ck0.i(i8)));
                                                                        return;
                                                                    }
                                                                    if (list2 != null) {
                                                                        for (int i9 = 0; i9 < list2.size(); i9++) {
                                                                            ix8 ix8Var2 = (ix8) list2.get(i9);
                                                                            int i10 = 0;
                                                                            while (true) {
                                                                                if (i10 < arrayList722.size()) {
                                                                                    if (((mqc) arrayList722.get(i10)).store_product.equals(ix8Var2.c)) {
                                                                                        mqcVar2 = (mqc) arrayList722.get(i10);
                                                                                    } else {
                                                                                        i10++;
                                                                                    }
                                                                                } else {
                                                                                    mqcVar2 = null;
                                                                                }
                                                                            }
                                                                            if (mqcVar2 != null && (a2 = ix8Var2.a()) != null) {
                                                                                mqcVar2.currency = a2.c;
                                                                                mqcVar2.amount = (long) (Math.pow(10.0d, ck0.h().g(mqcVar2.currency)) * (a2.b / 1000000.0d));
                                                                                mqcVar2.loadingStorePrice = false;
                                                                            }
                                                                        }
                                                                    }
                                                                    if (o5bVar42.p != null) {
                                                                        for (int i11 = 0; i11 < o5bVar42.p.size(); i11++) {
                                                                            mqc mqcVar3 = (mqc) o5bVar42.p.get(i11);
                                                                            if (mqcVar3 != null && mqcVar3.loadingStorePrice) {
                                                                                mqcVar3.missingStorePrice = true;
                                                                            }
                                                                        }
                                                                    }
                                                                    yv7.f(o5bVar42.a).k(227, new Object[0]);
                                                                    return;
                                                                default:
                                                                    int i12 = fk0Var2.a;
                                                                    if (i12 != 0) {
                                                                        o5b.c("BILLING_".concat(ck0.i(i12)));
                                                                        return;
                                                                    }
                                                                    if (list2 != null) {
                                                                        int i13 = 0;
                                                                        while (i13 < list2.size()) {
                                                                            ix8 ix8Var3 = (ix8) list2.get(i13);
                                                                            int i14 = 0;
                                                                            while (true) {
                                                                                if (i14 < arrayList722.size()) {
                                                                                    if (((uqc) arrayList722.get(i14)).store_product.equals(ix8Var3.c)) {
                                                                                        uqcVar2 = (uqc) arrayList722.get(i14);
                                                                                    } else {
                                                                                        i14++;
                                                                                    }
                                                                                } else {
                                                                                    uqcVar2 = null;
                                                                                }
                                                                            }
                                                                            if (uqcVar2 != null && (a3 = ix8Var3.a()) != null) {
                                                                                uqcVar2.currency = a3.c;
                                                                                d = d2;
                                                                                uqcVar2.amount = (long) (Math.pow(10.0d, ck0.h().g(uqcVar2.currency)) * (a3.b / d2));
                                                                                uqcVar2.loadingStorePrice = false;
                                                                            } else {
                                                                                d = d2;
                                                                            }
                                                                            i13++;
                                                                            d2 = d;
                                                                        }
                                                                    }
                                                                    if (o5bVar42.j != null) {
                                                                        for (int i15 = 0; i15 < o5bVar42.j.size(); i15++) {
                                                                            uqc uqcVar22 = (uqc) o5bVar42.j.get(i15);
                                                                            if (uqcVar22 != null && uqcVar22.loadingStorePrice) {
                                                                                uqcVar22.missingStorePrice = true;
                                                                            }
                                                                        }
                                                                    }
                                                                    yv7.f(o5bVar42.a).k(225, new Object[0]);
                                                                    return;
                                                            }
                                                        }
                                                    });
                                                    return;
                                                default:
                                                    final o5b o5bVar5 = o5bVar2;
                                                    final ArrayList arrayList8 = arrayList42;
                                                    nm.h3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            lqc lqcVar;
                                                            fx8 a;
                                                            mqc mqcVar2;
                                                            fx8 a2;
                                                            uqc uqcVar2;
                                                            double d;
                                                            fx8 a3;
                                                            byte b3 = r5;
                                                            double d2 = 1000000.0d;
                                                            ArrayList arrayList722 = arrayList8;
                                                            List list2 = list;
                                                            fk0 fk0Var2 = fk0Var;
                                                            o5b o5bVar42 = o5bVar5;
                                                            switch (b3) {
                                                                case 0:
                                                                    int i4 = fk0Var2.a;
                                                                    if (i4 != 0) {
                                                                        o5b.c("BILLING_".concat(ck0.i(i4)));
                                                                        return;
                                                                    }
                                                                    if (list2 != null) {
                                                                        for (int i5 = 0; i5 < list2.size(); i5++) {
                                                                            ix8 ix8Var = (ix8) list2.get(i5);
                                                                            int i6 = 0;
                                                                            while (true) {
                                                                                if (i6 < arrayList722.size()) {
                                                                                    if (((lqc) arrayList722.get(i6)).store_product.equals(ix8Var.c)) {
                                                                                        lqcVar = (lqc) arrayList722.get(i6);
                                                                                    } else {
                                                                                        i6++;
                                                                                    }
                                                                                } else {
                                                                                    lqcVar = null;
                                                                                }
                                                                            }
                                                                            if (lqcVar != null && (a = ix8Var.a()) != null) {
                                                                                lqcVar.currency = a.c;
                                                                                lqcVar.amount = (long) (Math.pow(10.0d, ck0.h().g(lqcVar.currency)) * (a.b / 1000000.0d));
                                                                                lqcVar.loadingStorePrice = false;
                                                                            }
                                                                        }
                                                                    }
                                                                    if (o5bVar42.m != null) {
                                                                        for (int i7 = 0; i7 < o5bVar42.m.size(); i7++) {
                                                                            lqc lqcVar2 = (lqc) o5bVar42.m.get(i7);
                                                                            if (lqcVar2 != null && lqcVar2.loadingStorePrice) {
                                                                                lqcVar2.missingStorePrice = true;
                                                                            }
                                                                        }
                                                                    }
                                                                    yv7.f(o5bVar42.a).k(226, new Object[0]);
                                                                    return;
                                                                case 1:
                                                                    int i8 = fk0Var2.a;
                                                                    if (i8 != 0) {
                                                                        o5b.c("BILLING_".concat(ck0.i(i8)));
                                                                        return;
                                                                    }
                                                                    if (list2 != null) {
                                                                        for (int i9 = 0; i9 < list2.size(); i9++) {
                                                                            ix8 ix8Var2 = (ix8) list2.get(i9);
                                                                            int i10 = 0;
                                                                            while (true) {
                                                                                if (i10 < arrayList722.size()) {
                                                                                    if (((mqc) arrayList722.get(i10)).store_product.equals(ix8Var2.c)) {
                                                                                        mqcVar2 = (mqc) arrayList722.get(i10);
                                                                                    } else {
                                                                                        i10++;
                                                                                    }
                                                                                } else {
                                                                                    mqcVar2 = null;
                                                                                }
                                                                            }
                                                                            if (mqcVar2 != null && (a2 = ix8Var2.a()) != null) {
                                                                                mqcVar2.currency = a2.c;
                                                                                mqcVar2.amount = (long) (Math.pow(10.0d, ck0.h().g(mqcVar2.currency)) * (a2.b / 1000000.0d));
                                                                                mqcVar2.loadingStorePrice = false;
                                                                            }
                                                                        }
                                                                    }
                                                                    if (o5bVar42.p != null) {
                                                                        for (int i11 = 0; i11 < o5bVar42.p.size(); i11++) {
                                                                            mqc mqcVar3 = (mqc) o5bVar42.p.get(i11);
                                                                            if (mqcVar3 != null && mqcVar3.loadingStorePrice) {
                                                                                mqcVar3.missingStorePrice = true;
                                                                            }
                                                                        }
                                                                    }
                                                                    yv7.f(o5bVar42.a).k(227, new Object[0]);
                                                                    return;
                                                                default:
                                                                    int i12 = fk0Var2.a;
                                                                    if (i12 != 0) {
                                                                        o5b.c("BILLING_".concat(ck0.i(i12)));
                                                                        return;
                                                                    }
                                                                    if (list2 != null) {
                                                                        int i13 = 0;
                                                                        while (i13 < list2.size()) {
                                                                            ix8 ix8Var3 = (ix8) list2.get(i13);
                                                                            int i14 = 0;
                                                                            while (true) {
                                                                                if (i14 < arrayList722.size()) {
                                                                                    if (((uqc) arrayList722.get(i14)).store_product.equals(ix8Var3.c)) {
                                                                                        uqcVar2 = (uqc) arrayList722.get(i14);
                                                                                    } else {
                                                                                        i14++;
                                                                                    }
                                                                                } else {
                                                                                    uqcVar2 = null;
                                                                                }
                                                                            }
                                                                            if (uqcVar2 != null && (a3 = ix8Var3.a()) != null) {
                                                                                uqcVar2.currency = a3.c;
                                                                                d = d2;
                                                                                uqcVar2.amount = (long) (Math.pow(10.0d, ck0.h().g(uqcVar2.currency)) * (a3.b / d2));
                                                                                uqcVar2.loadingStorePrice = false;
                                                                            } else {
                                                                                d = d2;
                                                                            }
                                                                            i13++;
                                                                            d2 = d;
                                                                        }
                                                                    }
                                                                    if (o5bVar42.j != null) {
                                                                        for (int i15 = 0; i15 < o5bVar42.j.size(); i15++) {
                                                                            uqc uqcVar22 = (uqc) o5bVar42.j.get(i15);
                                                                            if (uqcVar22 != null && uqcVar22.loadingStorePrice) {
                                                                                uqcVar22.missingStorePrice = true;
                                                                            }
                                                                        }
                                                                    }
                                                                    yv7.f(o5bVar42.a).k(225, new Object[0]);
                                                                    return;
                                                            }
                                                        }
                                                    });
                                                    return;
                                            }
                                        }
                                    });
                                    return;
                            }
                        }
                    };
                    if (!ck0.h().j()) {
                        ck0.h().i.add(runnable2);
                        return;
                    } else {
                        runnable2.run();
                        return;
                    }
                }
                return;
            case 3:
                int i4 = o5bVar.a;
                o5bVar.A = false;
                if (tLObject instanceof ggd) {
                    ggd ggdVar2 = (ggd) tLObject;
                    gj7.w1(i4).q4(ggdVar2.users, false);
                    gj7.w1(i4).j4(ggdVar2.chats, false);
                    o5bVar.z.addAll(ggdVar2.subscriptions);
                    o5bVar.j0(ggdVar2.balance);
                    yv7.f(i4).k(230, new Object[0]);
                    return;
                }
                return;
            case 4:
                ArrayList arrayList7 = new ArrayList();
                final ArrayList arrayList8 = new ArrayList();
                if (tLObject instanceof Vector) {
                    ArrayList<T> arrayList9 = ((Vector) tLObject).objects;
                    int size3 = arrayList9.size();
                    int i5 = 0;
                    while (i5 < size3) {
                        Object obj3 = arrayList9.get(i5);
                        i5++;
                        if (obj3 instanceof lqc) {
                            lqc lqcVar = (lqc) obj3;
                            arrayList7.add(lqcVar);
                            if (lqcVar.store_product != null && !y21.b()) {
                                arrayList8.add(lqcVar);
                                lqcVar.loadingStorePrice = true;
                            }
                        }
                    }
                    o5bVar.l = true;
                }
                o5bVar.m = arrayList7;
                o5bVar.k = false;
                yv7.f(o5bVar.a).k(226, new Object[0]);
                if (!arrayList8.isEmpty()) {
                    Runnable runnable3 = new Runnable() {
                        @Override
                        public final void run() {
                            byte b2 = r3;
                            final ArrayList arrayList42 = arrayList8;
                            final o5b o5bVar2 = o5bVar;
                            int i22 = 0;
                            switch (b2) {
                                case 0:
                                    ArrayList arrayList52 = new ArrayList();
                                    for (int i32 = 0; i32 < arrayList42.size(); i32++) {
                                        ?? obj22 = new Object();
                                        obj22.b = "inapp";
                                        obj22.a = ((mqc) arrayList42.get(i32)).store_product;
                                        arrayList52.add(obj22.a());
                                    }
                                    ck0.h().o(arrayList52, new bk0() {
                                        @Override
                                        public final void e(final fk0 fk0Var, final List list) {
                                            switch (r3) {
                                                case 0:
                                                    final o5b o5bVar3 = o5bVar2;
                                                    final ArrayList arrayList622 = arrayList42;
                                                    nm.h3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            lqc lqcVar2;
                                                            fx8 a;
                                                            mqc mqcVar2;
                                                            fx8 a2;
                                                            uqc uqcVar2;
                                                            double d;
                                                            fx8 a3;
                                                            byte b3 = r5;
                                                            double d2 = 1000000.0d;
                                                            ArrayList arrayList722 = arrayList622;
                                                            List list2 = list;
                                                            fk0 fk0Var2 = fk0Var;
                                                            o5b o5bVar42 = o5bVar3;
                                                            switch (b3) {
                                                                case 0:
                                                                    int i42 = fk0Var2.a;
                                                                    if (i42 != 0) {
                                                                        o5b.c("BILLING_".concat(ck0.i(i42)));
                                                                        return;
                                                                    }
                                                                    if (list2 != null) {
                                                                        for (int i52 = 0; i52 < list2.size(); i52++) {
                                                                            ix8 ix8Var = (ix8) list2.get(i52);
                                                                            int i6 = 0;
                                                                            while (true) {
                                                                                if (i6 < arrayList722.size()) {
                                                                                    if (((lqc) arrayList722.get(i6)).store_product.equals(ix8Var.c)) {
                                                                                        lqcVar2 = (lqc) arrayList722.get(i6);
                                                                                    } else {
                                                                                        i6++;
                                                                                    }
                                                                                } else {
                                                                                    lqcVar2 = null;
                                                                                }
                                                                            }
                                                                            if (lqcVar2 != null && (a = ix8Var.a()) != null) {
                                                                                lqcVar2.currency = a.c;
                                                                                lqcVar2.amount = (long) (Math.pow(10.0d, ck0.h().g(lqcVar2.currency)) * (a.b / 1000000.0d));
                                                                                lqcVar2.loadingStorePrice = false;
                                                                            }
                                                                        }
                                                                    }
                                                                    if (o5bVar42.m != null) {
                                                                        for (int i7 = 0; i7 < o5bVar42.m.size(); i7++) {
                                                                            lqc lqcVar22 = (lqc) o5bVar42.m.get(i7);
                                                                            if (lqcVar22 != null && lqcVar22.loadingStorePrice) {
                                                                                lqcVar22.missingStorePrice = true;
                                                                            }
                                                                        }
                                                                    }
                                                                    yv7.f(o5bVar42.a).k(226, new Object[0]);
                                                                    return;
                                                                case 1:
                                                                    int i8 = fk0Var2.a;
                                                                    if (i8 != 0) {
                                                                        o5b.c("BILLING_".concat(ck0.i(i8)));
                                                                        return;
                                                                    }
                                                                    if (list2 != null) {
                                                                        for (int i9 = 0; i9 < list2.size(); i9++) {
                                                                            ix8 ix8Var2 = (ix8) list2.get(i9);
                                                                            int i10 = 0;
                                                                            while (true) {
                                                                                if (i10 < arrayList722.size()) {
                                                                                    if (((mqc) arrayList722.get(i10)).store_product.equals(ix8Var2.c)) {
                                                                                        mqcVar2 = (mqc) arrayList722.get(i10);
                                                                                    } else {
                                                                                        i10++;
                                                                                    }
                                                                                } else {
                                                                                    mqcVar2 = null;
                                                                                }
                                                                            }
                                                                            if (mqcVar2 != null && (a2 = ix8Var2.a()) != null) {
                                                                                mqcVar2.currency = a2.c;
                                                                                mqcVar2.amount = (long) (Math.pow(10.0d, ck0.h().g(mqcVar2.currency)) * (a2.b / 1000000.0d));
                                                                                mqcVar2.loadingStorePrice = false;
                                                                            }
                                                                        }
                                                                    }
                                                                    if (o5bVar42.p != null) {
                                                                        for (int i11 = 0; i11 < o5bVar42.p.size(); i11++) {
                                                                            mqc mqcVar3 = (mqc) o5bVar42.p.get(i11);
                                                                            if (mqcVar3 != null && mqcVar3.loadingStorePrice) {
                                                                                mqcVar3.missingStorePrice = true;
                                                                            }
                                                                        }
                                                                    }
                                                                    yv7.f(o5bVar42.a).k(227, new Object[0]);
                                                                    return;
                                                                default:
                                                                    int i12 = fk0Var2.a;
                                                                    if (i12 != 0) {
                                                                        o5b.c("BILLING_".concat(ck0.i(i12)));
                                                                        return;
                                                                    }
                                                                    if (list2 != null) {
                                                                        int i13 = 0;
                                                                        while (i13 < list2.size()) {
                                                                            ix8 ix8Var3 = (ix8) list2.get(i13);
                                                                            int i14 = 0;
                                                                            while (true) {
                                                                                if (i14 < arrayList722.size()) {
                                                                                    if (((uqc) arrayList722.get(i14)).store_product.equals(ix8Var3.c)) {
                                                                                        uqcVar2 = (uqc) arrayList722.get(i14);
                                                                                    } else {
                                                                                        i14++;
                                                                                    }
                                                                                } else {
                                                                                    uqcVar2 = null;
                                                                                }
                                                                            }
                                                                            if (uqcVar2 != null && (a3 = ix8Var3.a()) != null) {
                                                                                uqcVar2.currency = a3.c;
                                                                                d = d2;
                                                                                uqcVar2.amount = (long) (Math.pow(10.0d, ck0.h().g(uqcVar2.currency)) * (a3.b / d2));
                                                                                uqcVar2.loadingStorePrice = false;
                                                                            } else {
                                                                                d = d2;
                                                                            }
                                                                            i13++;
                                                                            d2 = d;
                                                                        }
                                                                    }
                                                                    if (o5bVar42.j != null) {
                                                                        for (int i15 = 0; i15 < o5bVar42.j.size(); i15++) {
                                                                            uqc uqcVar22 = (uqc) o5bVar42.j.get(i15);
                                                                            if (uqcVar22 != null && uqcVar22.loadingStorePrice) {
                                                                                uqcVar22.missingStorePrice = true;
                                                                            }
                                                                        }
                                                                    }
                                                                    yv7.f(o5bVar42.a).k(225, new Object[0]);
                                                                    return;
                                                            }
                                                        }
                                                    });
                                                    return;
                                                case 1:
                                                    final o5b o5bVar4 = o5bVar2;
                                                    final ArrayList arrayList72 = arrayList42;
                                                    nm.h3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            lqc lqcVar2;
                                                            fx8 a;
                                                            mqc mqcVar2;
                                                            fx8 a2;
                                                            uqc uqcVar2;
                                                            double d;
                                                            fx8 a3;
                                                            byte b3 = r5;
                                                            double d2 = 1000000.0d;
                                                            ArrayList arrayList722 = arrayList72;
                                                            List list2 = list;
                                                            fk0 fk0Var2 = fk0Var;
                                                            o5b o5bVar42 = o5bVar4;
                                                            switch (b3) {
                                                                case 0:
                                                                    int i42 = fk0Var2.a;
                                                                    if (i42 != 0) {
                                                                        o5b.c("BILLING_".concat(ck0.i(i42)));
                                                                        return;
                                                                    }
                                                                    if (list2 != null) {
                                                                        for (int i52 = 0; i52 < list2.size(); i52++) {
                                                                            ix8 ix8Var = (ix8) list2.get(i52);
                                                                            int i6 = 0;
                                                                            while (true) {
                                                                                if (i6 < arrayList722.size()) {
                                                                                    if (((lqc) arrayList722.get(i6)).store_product.equals(ix8Var.c)) {
                                                                                        lqcVar2 = (lqc) arrayList722.get(i6);
                                                                                    } else {
                                                                                        i6++;
                                                                                    }
                                                                                } else {
                                                                                    lqcVar2 = null;
                                                                                }
                                                                            }
                                                                            if (lqcVar2 != null && (a = ix8Var.a()) != null) {
                                                                                lqcVar2.currency = a.c;
                                                                                lqcVar2.amount = (long) (Math.pow(10.0d, ck0.h().g(lqcVar2.currency)) * (a.b / 1000000.0d));
                                                                                lqcVar2.loadingStorePrice = false;
                                                                            }
                                                                        }
                                                                    }
                                                                    if (o5bVar42.m != null) {
                                                                        for (int i7 = 0; i7 < o5bVar42.m.size(); i7++) {
                                                                            lqc lqcVar22 = (lqc) o5bVar42.m.get(i7);
                                                                            if (lqcVar22 != null && lqcVar22.loadingStorePrice) {
                                                                                lqcVar22.missingStorePrice = true;
                                                                            }
                                                                        }
                                                                    }
                                                                    yv7.f(o5bVar42.a).k(226, new Object[0]);
                                                                    return;
                                                                case 1:
                                                                    int i8 = fk0Var2.a;
                                                                    if (i8 != 0) {
                                                                        o5b.c("BILLING_".concat(ck0.i(i8)));
                                                                        return;
                                                                    }
                                                                    if (list2 != null) {
                                                                        for (int i9 = 0; i9 < list2.size(); i9++) {
                                                                            ix8 ix8Var2 = (ix8) list2.get(i9);
                                                                            int i10 = 0;
                                                                            while (true) {
                                                                                if (i10 < arrayList722.size()) {
                                                                                    if (((mqc) arrayList722.get(i10)).store_product.equals(ix8Var2.c)) {
                                                                                        mqcVar2 = (mqc) arrayList722.get(i10);
                                                                                    } else {
                                                                                        i10++;
                                                                                    }
                                                                                } else {
                                                                                    mqcVar2 = null;
                                                                                }
                                                                            }
                                                                            if (mqcVar2 != null && (a2 = ix8Var2.a()) != null) {
                                                                                mqcVar2.currency = a2.c;
                                                                                mqcVar2.amount = (long) (Math.pow(10.0d, ck0.h().g(mqcVar2.currency)) * (a2.b / 1000000.0d));
                                                                                mqcVar2.loadingStorePrice = false;
                                                                            }
                                                                        }
                                                                    }
                                                                    if (o5bVar42.p != null) {
                                                                        for (int i11 = 0; i11 < o5bVar42.p.size(); i11++) {
                                                                            mqc mqcVar3 = (mqc) o5bVar42.p.get(i11);
                                                                            if (mqcVar3 != null && mqcVar3.loadingStorePrice) {
                                                                                mqcVar3.missingStorePrice = true;
                                                                            }
                                                                        }
                                                                    }
                                                                    yv7.f(o5bVar42.a).k(227, new Object[0]);
                                                                    return;
                                                                default:
                                                                    int i12 = fk0Var2.a;
                                                                    if (i12 != 0) {
                                                                        o5b.c("BILLING_".concat(ck0.i(i12)));
                                                                        return;
                                                                    }
                                                                    if (list2 != null) {
                                                                        int i13 = 0;
                                                                        while (i13 < list2.size()) {
                                                                            ix8 ix8Var3 = (ix8) list2.get(i13);
                                                                            int i14 = 0;
                                                                            while (true) {
                                                                                if (i14 < arrayList722.size()) {
                                                                                    if (((uqc) arrayList722.get(i14)).store_product.equals(ix8Var3.c)) {
                                                                                        uqcVar2 = (uqc) arrayList722.get(i14);
                                                                                    } else {
                                                                                        i14++;
                                                                                    }
                                                                                } else {
                                                                                    uqcVar2 = null;
                                                                                }
                                                                            }
                                                                            if (uqcVar2 != null && (a3 = ix8Var3.a()) != null) {
                                                                                uqcVar2.currency = a3.c;
                                                                                d = d2;
                                                                                uqcVar2.amount = (long) (Math.pow(10.0d, ck0.h().g(uqcVar2.currency)) * (a3.b / d2));
                                                                                uqcVar2.loadingStorePrice = false;
                                                                            } else {
                                                                                d = d2;
                                                                            }
                                                                            i13++;
                                                                            d2 = d;
                                                                        }
                                                                    }
                                                                    if (o5bVar42.j != null) {
                                                                        for (int i15 = 0; i15 < o5bVar42.j.size(); i15++) {
                                                                            uqc uqcVar22 = (uqc) o5bVar42.j.get(i15);
                                                                            if (uqcVar22 != null && uqcVar22.loadingStorePrice) {
                                                                                uqcVar22.missingStorePrice = true;
                                                                            }
                                                                        }
                                                                    }
                                                                    yv7.f(o5bVar42.a).k(225, new Object[0]);
                                                                    return;
                                                            }
                                                        }
                                                    });
                                                    return;
                                                default:
                                                    final o5b o5bVar5 = o5bVar2;
                                                    final ArrayList arrayList82 = arrayList42;
                                                    nm.h3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            lqc lqcVar2;
                                                            fx8 a;
                                                            mqc mqcVar2;
                                                            fx8 a2;
                                                            uqc uqcVar2;
                                                            double d;
                                                            fx8 a3;
                                                            byte b3 = r5;
                                                            double d2 = 1000000.0d;
                                                            ArrayList arrayList722 = arrayList82;
                                                            List list2 = list;
                                                            fk0 fk0Var2 = fk0Var;
                                                            o5b o5bVar42 = o5bVar5;
                                                            switch (b3) {
                                                                case 0:
                                                                    int i42 = fk0Var2.a;
                                                                    if (i42 != 0) {
                                                                        o5b.c("BILLING_".concat(ck0.i(i42)));
                                                                        return;
                                                                    }
                                                                    if (list2 != null) {
                                                                        for (int i52 = 0; i52 < list2.size(); i52++) {
                                                                            ix8 ix8Var = (ix8) list2.get(i52);
                                                                            int i6 = 0;
                                                                            while (true) {
                                                                                if (i6 < arrayList722.size()) {
                                                                                    if (((lqc) arrayList722.get(i6)).store_product.equals(ix8Var.c)) {
                                                                                        lqcVar2 = (lqc) arrayList722.get(i6);
                                                                                    } else {
                                                                                        i6++;
                                                                                    }
                                                                                } else {
                                                                                    lqcVar2 = null;
                                                                                }
                                                                            }
                                                                            if (lqcVar2 != null && (a = ix8Var.a()) != null) {
                                                                                lqcVar2.currency = a.c;
                                                                                lqcVar2.amount = (long) (Math.pow(10.0d, ck0.h().g(lqcVar2.currency)) * (a.b / 1000000.0d));
                                                                                lqcVar2.loadingStorePrice = false;
                                                                            }
                                                                        }
                                                                    }
                                                                    if (o5bVar42.m != null) {
                                                                        for (int i7 = 0; i7 < o5bVar42.m.size(); i7++) {
                                                                            lqc lqcVar22 = (lqc) o5bVar42.m.get(i7);
                                                                            if (lqcVar22 != null && lqcVar22.loadingStorePrice) {
                                                                                lqcVar22.missingStorePrice = true;
                                                                            }
                                                                        }
                                                                    }
                                                                    yv7.f(o5bVar42.a).k(226, new Object[0]);
                                                                    return;
                                                                case 1:
                                                                    int i8 = fk0Var2.a;
                                                                    if (i8 != 0) {
                                                                        o5b.c("BILLING_".concat(ck0.i(i8)));
                                                                        return;
                                                                    }
                                                                    if (list2 != null) {
                                                                        for (int i9 = 0; i9 < list2.size(); i9++) {
                                                                            ix8 ix8Var2 = (ix8) list2.get(i9);
                                                                            int i10 = 0;
                                                                            while (true) {
                                                                                if (i10 < arrayList722.size()) {
                                                                                    if (((mqc) arrayList722.get(i10)).store_product.equals(ix8Var2.c)) {
                                                                                        mqcVar2 = (mqc) arrayList722.get(i10);
                                                                                    } else {
                                                                                        i10++;
                                                                                    }
                                                                                } else {
                                                                                    mqcVar2 = null;
                                                                                }
                                                                            }
                                                                            if (mqcVar2 != null && (a2 = ix8Var2.a()) != null) {
                                                                                mqcVar2.currency = a2.c;
                                                                                mqcVar2.amount = (long) (Math.pow(10.0d, ck0.h().g(mqcVar2.currency)) * (a2.b / 1000000.0d));
                                                                                mqcVar2.loadingStorePrice = false;
                                                                            }
                                                                        }
                                                                    }
                                                                    if (o5bVar42.p != null) {
                                                                        for (int i11 = 0; i11 < o5bVar42.p.size(); i11++) {
                                                                            mqc mqcVar3 = (mqc) o5bVar42.p.get(i11);
                                                                            if (mqcVar3 != null && mqcVar3.loadingStorePrice) {
                                                                                mqcVar3.missingStorePrice = true;
                                                                            }
                                                                        }
                                                                    }
                                                                    yv7.f(o5bVar42.a).k(227, new Object[0]);
                                                                    return;
                                                                default:
                                                                    int i12 = fk0Var2.a;
                                                                    if (i12 != 0) {
                                                                        o5b.c("BILLING_".concat(ck0.i(i12)));
                                                                        return;
                                                                    }
                                                                    if (list2 != null) {
                                                                        int i13 = 0;
                                                                        while (i13 < list2.size()) {
                                                                            ix8 ix8Var3 = (ix8) list2.get(i13);
                                                                            int i14 = 0;
                                                                            while (true) {
                                                                                if (i14 < arrayList722.size()) {
                                                                                    if (((uqc) arrayList722.get(i14)).store_product.equals(ix8Var3.c)) {
                                                                                        uqcVar2 = (uqc) arrayList722.get(i14);
                                                                                    } else {
                                                                                        i14++;
                                                                                    }
                                                                                } else {
                                                                                    uqcVar2 = null;
                                                                                }
                                                                            }
                                                                            if (uqcVar2 != null && (a3 = ix8Var3.a()) != null) {
                                                                                uqcVar2.currency = a3.c;
                                                                                d = d2;
                                                                                uqcVar2.amount = (long) (Math.pow(10.0d, ck0.h().g(uqcVar2.currency)) * (a3.b / d2));
                                                                                uqcVar2.loadingStorePrice = false;
                                                                            } else {
                                                                                d = d2;
                                                                            }
                                                                            i13++;
                                                                            d2 = d;
                                                                        }
                                                                    }
                                                                    if (o5bVar42.j != null) {
                                                                        for (int i15 = 0; i15 < o5bVar42.j.size(); i15++) {
                                                                            uqc uqcVar22 = (uqc) o5bVar42.j.get(i15);
                                                                            if (uqcVar22 != null && uqcVar22.loadingStorePrice) {
                                                                                uqcVar22.missingStorePrice = true;
                                                                            }
                                                                        }
                                                                    }
                                                                    yv7.f(o5bVar42.a).k(225, new Object[0]);
                                                                    return;
                                                            }
                                                        }
                                                    });
                                                    return;
                                            }
                                        }
                                    });
                                    return;
                                case 1:
                                    ArrayList arrayList62 = new ArrayList();
                                    while (i22 < arrayList42.size()) {
                                        ?? obj32 = new Object();
                                        obj32.b = "inapp";
                                        obj32.a = ((uqc) arrayList42.get(i22)).store_product;
                                        arrayList62.add(obj32.a());
                                        i22++;
                                    }
                                    ck0.h().o(arrayList62, new bk0() {
                                        @Override
                                        public final void e(final fk0 fk0Var, final List list) {
                                            switch (r3) {
                                                case 0:
                                                    final o5b o5bVar3 = o5bVar2;
                                                    final ArrayList arrayList622 = arrayList42;
                                                    nm.h3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            lqc lqcVar2;
                                                            fx8 a;
                                                            mqc mqcVar2;
                                                            fx8 a2;
                                                            uqc uqcVar2;
                                                            double d;
                                                            fx8 a3;
                                                            byte b3 = r5;
                                                            double d2 = 1000000.0d;
                                                            ArrayList arrayList722 = arrayList622;
                                                            List list2 = list;
                                                            fk0 fk0Var2 = fk0Var;
                                                            o5b o5bVar42 = o5bVar3;
                                                            switch (b3) {
                                                                case 0:
                                                                    int i42 = fk0Var2.a;
                                                                    if (i42 != 0) {
                                                                        o5b.c("BILLING_".concat(ck0.i(i42)));
                                                                        return;
                                                                    }
                                                                    if (list2 != null) {
                                                                        for (int i52 = 0; i52 < list2.size(); i52++) {
                                                                            ix8 ix8Var = (ix8) list2.get(i52);
                                                                            int i6 = 0;
                                                                            while (true) {
                                                                                if (i6 < arrayList722.size()) {
                                                                                    if (((lqc) arrayList722.get(i6)).store_product.equals(ix8Var.c)) {
                                                                                        lqcVar2 = (lqc) arrayList722.get(i6);
                                                                                    } else {
                                                                                        i6++;
                                                                                    }
                                                                                } else {
                                                                                    lqcVar2 = null;
                                                                                }
                                                                            }
                                                                            if (lqcVar2 != null && (a = ix8Var.a()) != null) {
                                                                                lqcVar2.currency = a.c;
                                                                                lqcVar2.amount = (long) (Math.pow(10.0d, ck0.h().g(lqcVar2.currency)) * (a.b / 1000000.0d));
                                                                                lqcVar2.loadingStorePrice = false;
                                                                            }
                                                                        }
                                                                    }
                                                                    if (o5bVar42.m != null) {
                                                                        for (int i7 = 0; i7 < o5bVar42.m.size(); i7++) {
                                                                            lqc lqcVar22 = (lqc) o5bVar42.m.get(i7);
                                                                            if (lqcVar22 != null && lqcVar22.loadingStorePrice) {
                                                                                lqcVar22.missingStorePrice = true;
                                                                            }
                                                                        }
                                                                    }
                                                                    yv7.f(o5bVar42.a).k(226, new Object[0]);
                                                                    return;
                                                                case 1:
                                                                    int i8 = fk0Var2.a;
                                                                    if (i8 != 0) {
                                                                        o5b.c("BILLING_".concat(ck0.i(i8)));
                                                                        return;
                                                                    }
                                                                    if (list2 != null) {
                                                                        for (int i9 = 0; i9 < list2.size(); i9++) {
                                                                            ix8 ix8Var2 = (ix8) list2.get(i9);
                                                                            int i10 = 0;
                                                                            while (true) {
                                                                                if (i10 < arrayList722.size()) {
                                                                                    if (((mqc) arrayList722.get(i10)).store_product.equals(ix8Var2.c)) {
                                                                                        mqcVar2 = (mqc) arrayList722.get(i10);
                                                                                    } else {
                                                                                        i10++;
                                                                                    }
                                                                                } else {
                                                                                    mqcVar2 = null;
                                                                                }
                                                                            }
                                                                            if (mqcVar2 != null && (a2 = ix8Var2.a()) != null) {
                                                                                mqcVar2.currency = a2.c;
                                                                                mqcVar2.amount = (long) (Math.pow(10.0d, ck0.h().g(mqcVar2.currency)) * (a2.b / 1000000.0d));
                                                                                mqcVar2.loadingStorePrice = false;
                                                                            }
                                                                        }
                                                                    }
                                                                    if (o5bVar42.p != null) {
                                                                        for (int i11 = 0; i11 < o5bVar42.p.size(); i11++) {
                                                                            mqc mqcVar3 = (mqc) o5bVar42.p.get(i11);
                                                                            if (mqcVar3 != null && mqcVar3.loadingStorePrice) {
                                                                                mqcVar3.missingStorePrice = true;
                                                                            }
                                                                        }
                                                                    }
                                                                    yv7.f(o5bVar42.a).k(227, new Object[0]);
                                                                    return;
                                                                default:
                                                                    int i12 = fk0Var2.a;
                                                                    if (i12 != 0) {
                                                                        o5b.c("BILLING_".concat(ck0.i(i12)));
                                                                        return;
                                                                    }
                                                                    if (list2 != null) {
                                                                        int i13 = 0;
                                                                        while (i13 < list2.size()) {
                                                                            ix8 ix8Var3 = (ix8) list2.get(i13);
                                                                            int i14 = 0;
                                                                            while (true) {
                                                                                if (i14 < arrayList722.size()) {
                                                                                    if (((uqc) arrayList722.get(i14)).store_product.equals(ix8Var3.c)) {
                                                                                        uqcVar2 = (uqc) arrayList722.get(i14);
                                                                                    } else {
                                                                                        i14++;
                                                                                    }
                                                                                } else {
                                                                                    uqcVar2 = null;
                                                                                }
                                                                            }
                                                                            if (uqcVar2 != null && (a3 = ix8Var3.a()) != null) {
                                                                                uqcVar2.currency = a3.c;
                                                                                d = d2;
                                                                                uqcVar2.amount = (long) (Math.pow(10.0d, ck0.h().g(uqcVar2.currency)) * (a3.b / d2));
                                                                                uqcVar2.loadingStorePrice = false;
                                                                            } else {
                                                                                d = d2;
                                                                            }
                                                                            i13++;
                                                                            d2 = d;
                                                                        }
                                                                    }
                                                                    if (o5bVar42.j != null) {
                                                                        for (int i15 = 0; i15 < o5bVar42.j.size(); i15++) {
                                                                            uqc uqcVar22 = (uqc) o5bVar42.j.get(i15);
                                                                            if (uqcVar22 != null && uqcVar22.loadingStorePrice) {
                                                                                uqcVar22.missingStorePrice = true;
                                                                            }
                                                                        }
                                                                    }
                                                                    yv7.f(o5bVar42.a).k(225, new Object[0]);
                                                                    return;
                                                            }
                                                        }
                                                    });
                                                    return;
                                                case 1:
                                                    final o5b o5bVar4 = o5bVar2;
                                                    final ArrayList arrayList72 = arrayList42;
                                                    nm.h3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            lqc lqcVar2;
                                                            fx8 a;
                                                            mqc mqcVar2;
                                                            fx8 a2;
                                                            uqc uqcVar2;
                                                            double d;
                                                            fx8 a3;
                                                            byte b3 = r5;
                                                            double d2 = 1000000.0d;
                                                            ArrayList arrayList722 = arrayList72;
                                                            List list2 = list;
                                                            fk0 fk0Var2 = fk0Var;
                                                            o5b o5bVar42 = o5bVar4;
                                                            switch (b3) {
                                                                case 0:
                                                                    int i42 = fk0Var2.a;
                                                                    if (i42 != 0) {
                                                                        o5b.c("BILLING_".concat(ck0.i(i42)));
                                                                        return;
                                                                    }
                                                                    if (list2 != null) {
                                                                        for (int i52 = 0; i52 < list2.size(); i52++) {
                                                                            ix8 ix8Var = (ix8) list2.get(i52);
                                                                            int i6 = 0;
                                                                            while (true) {
                                                                                if (i6 < arrayList722.size()) {
                                                                                    if (((lqc) arrayList722.get(i6)).store_product.equals(ix8Var.c)) {
                                                                                        lqcVar2 = (lqc) arrayList722.get(i6);
                                                                                    } else {
                                                                                        i6++;
                                                                                    }
                                                                                } else {
                                                                                    lqcVar2 = null;
                                                                                }
                                                                            }
                                                                            if (lqcVar2 != null && (a = ix8Var.a()) != null) {
                                                                                lqcVar2.currency = a.c;
                                                                                lqcVar2.amount = (long) (Math.pow(10.0d, ck0.h().g(lqcVar2.currency)) * (a.b / 1000000.0d));
                                                                                lqcVar2.loadingStorePrice = false;
                                                                            }
                                                                        }
                                                                    }
                                                                    if (o5bVar42.m != null) {
                                                                        for (int i7 = 0; i7 < o5bVar42.m.size(); i7++) {
                                                                            lqc lqcVar22 = (lqc) o5bVar42.m.get(i7);
                                                                            if (lqcVar22 != null && lqcVar22.loadingStorePrice) {
                                                                                lqcVar22.missingStorePrice = true;
                                                                            }
                                                                        }
                                                                    }
                                                                    yv7.f(o5bVar42.a).k(226, new Object[0]);
                                                                    return;
                                                                case 1:
                                                                    int i8 = fk0Var2.a;
                                                                    if (i8 != 0) {
                                                                        o5b.c("BILLING_".concat(ck0.i(i8)));
                                                                        return;
                                                                    }
                                                                    if (list2 != null) {
                                                                        for (int i9 = 0; i9 < list2.size(); i9++) {
                                                                            ix8 ix8Var2 = (ix8) list2.get(i9);
                                                                            int i10 = 0;
                                                                            while (true) {
                                                                                if (i10 < arrayList722.size()) {
                                                                                    if (((mqc) arrayList722.get(i10)).store_product.equals(ix8Var2.c)) {
                                                                                        mqcVar2 = (mqc) arrayList722.get(i10);
                                                                                    } else {
                                                                                        i10++;
                                                                                    }
                                                                                } else {
                                                                                    mqcVar2 = null;
                                                                                }
                                                                            }
                                                                            if (mqcVar2 != null && (a2 = ix8Var2.a()) != null) {
                                                                                mqcVar2.currency = a2.c;
                                                                                mqcVar2.amount = (long) (Math.pow(10.0d, ck0.h().g(mqcVar2.currency)) * (a2.b / 1000000.0d));
                                                                                mqcVar2.loadingStorePrice = false;
                                                                            }
                                                                        }
                                                                    }
                                                                    if (o5bVar42.p != null) {
                                                                        for (int i11 = 0; i11 < o5bVar42.p.size(); i11++) {
                                                                            mqc mqcVar3 = (mqc) o5bVar42.p.get(i11);
                                                                            if (mqcVar3 != null && mqcVar3.loadingStorePrice) {
                                                                                mqcVar3.missingStorePrice = true;
                                                                            }
                                                                        }
                                                                    }
                                                                    yv7.f(o5bVar42.a).k(227, new Object[0]);
                                                                    return;
                                                                default:
                                                                    int i12 = fk0Var2.a;
                                                                    if (i12 != 0) {
                                                                        o5b.c("BILLING_".concat(ck0.i(i12)));
                                                                        return;
                                                                    }
                                                                    if (list2 != null) {
                                                                        int i13 = 0;
                                                                        while (i13 < list2.size()) {
                                                                            ix8 ix8Var3 = (ix8) list2.get(i13);
                                                                            int i14 = 0;
                                                                            while (true) {
                                                                                if (i14 < arrayList722.size()) {
                                                                                    if (((uqc) arrayList722.get(i14)).store_product.equals(ix8Var3.c)) {
                                                                                        uqcVar2 = (uqc) arrayList722.get(i14);
                                                                                    } else {
                                                                                        i14++;
                                                                                    }
                                                                                } else {
                                                                                    uqcVar2 = null;
                                                                                }
                                                                            }
                                                                            if (uqcVar2 != null && (a3 = ix8Var3.a()) != null) {
                                                                                uqcVar2.currency = a3.c;
                                                                                d = d2;
                                                                                uqcVar2.amount = (long) (Math.pow(10.0d, ck0.h().g(uqcVar2.currency)) * (a3.b / d2));
                                                                                uqcVar2.loadingStorePrice = false;
                                                                            } else {
                                                                                d = d2;
                                                                            }
                                                                            i13++;
                                                                            d2 = d;
                                                                        }
                                                                    }
                                                                    if (o5bVar42.j != null) {
                                                                        for (int i15 = 0; i15 < o5bVar42.j.size(); i15++) {
                                                                            uqc uqcVar22 = (uqc) o5bVar42.j.get(i15);
                                                                            if (uqcVar22 != null && uqcVar22.loadingStorePrice) {
                                                                                uqcVar22.missingStorePrice = true;
                                                                            }
                                                                        }
                                                                    }
                                                                    yv7.f(o5bVar42.a).k(225, new Object[0]);
                                                                    return;
                                                            }
                                                        }
                                                    });
                                                    return;
                                                default:
                                                    final o5b o5bVar5 = o5bVar2;
                                                    final ArrayList arrayList82 = arrayList42;
                                                    nm.h3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            lqc lqcVar2;
                                                            fx8 a;
                                                            mqc mqcVar2;
                                                            fx8 a2;
                                                            uqc uqcVar2;
                                                            double d;
                                                            fx8 a3;
                                                            byte b3 = r5;
                                                            double d2 = 1000000.0d;
                                                            ArrayList arrayList722 = arrayList82;
                                                            List list2 = list;
                                                            fk0 fk0Var2 = fk0Var;
                                                            o5b o5bVar42 = o5bVar5;
                                                            switch (b3) {
                                                                case 0:
                                                                    int i42 = fk0Var2.a;
                                                                    if (i42 != 0) {
                                                                        o5b.c("BILLING_".concat(ck0.i(i42)));
                                                                        return;
                                                                    }
                                                                    if (list2 != null) {
                                                                        for (int i52 = 0; i52 < list2.size(); i52++) {
                                                                            ix8 ix8Var = (ix8) list2.get(i52);
                                                                            int i6 = 0;
                                                                            while (true) {
                                                                                if (i6 < arrayList722.size()) {
                                                                                    if (((lqc) arrayList722.get(i6)).store_product.equals(ix8Var.c)) {
                                                                                        lqcVar2 = (lqc) arrayList722.get(i6);
                                                                                    } else {
                                                                                        i6++;
                                                                                    }
                                                                                } else {
                                                                                    lqcVar2 = null;
                                                                                }
                                                                            }
                                                                            if (lqcVar2 != null && (a = ix8Var.a()) != null) {
                                                                                lqcVar2.currency = a.c;
                                                                                lqcVar2.amount = (long) (Math.pow(10.0d, ck0.h().g(lqcVar2.currency)) * (a.b / 1000000.0d));
                                                                                lqcVar2.loadingStorePrice = false;
                                                                            }
                                                                        }
                                                                    }
                                                                    if (o5bVar42.m != null) {
                                                                        for (int i7 = 0; i7 < o5bVar42.m.size(); i7++) {
                                                                            lqc lqcVar22 = (lqc) o5bVar42.m.get(i7);
                                                                            if (lqcVar22 != null && lqcVar22.loadingStorePrice) {
                                                                                lqcVar22.missingStorePrice = true;
                                                                            }
                                                                        }
                                                                    }
                                                                    yv7.f(o5bVar42.a).k(226, new Object[0]);
                                                                    return;
                                                                case 1:
                                                                    int i8 = fk0Var2.a;
                                                                    if (i8 != 0) {
                                                                        o5b.c("BILLING_".concat(ck0.i(i8)));
                                                                        return;
                                                                    }
                                                                    if (list2 != null) {
                                                                        for (int i9 = 0; i9 < list2.size(); i9++) {
                                                                            ix8 ix8Var2 = (ix8) list2.get(i9);
                                                                            int i10 = 0;
                                                                            while (true) {
                                                                                if (i10 < arrayList722.size()) {
                                                                                    if (((mqc) arrayList722.get(i10)).store_product.equals(ix8Var2.c)) {
                                                                                        mqcVar2 = (mqc) arrayList722.get(i10);
                                                                                    } else {
                                                                                        i10++;
                                                                                    }
                                                                                } else {
                                                                                    mqcVar2 = null;
                                                                                }
                                                                            }
                                                                            if (mqcVar2 != null && (a2 = ix8Var2.a()) != null) {
                                                                                mqcVar2.currency = a2.c;
                                                                                mqcVar2.amount = (long) (Math.pow(10.0d, ck0.h().g(mqcVar2.currency)) * (a2.b / 1000000.0d));
                                                                                mqcVar2.loadingStorePrice = false;
                                                                            }
                                                                        }
                                                                    }
                                                                    if (o5bVar42.p != null) {
                                                                        for (int i11 = 0; i11 < o5bVar42.p.size(); i11++) {
                                                                            mqc mqcVar3 = (mqc) o5bVar42.p.get(i11);
                                                                            if (mqcVar3 != null && mqcVar3.loadingStorePrice) {
                                                                                mqcVar3.missingStorePrice = true;
                                                                            }
                                                                        }
                                                                    }
                                                                    yv7.f(o5bVar42.a).k(227, new Object[0]);
                                                                    return;
                                                                default:
                                                                    int i12 = fk0Var2.a;
                                                                    if (i12 != 0) {
                                                                        o5b.c("BILLING_".concat(ck0.i(i12)));
                                                                        return;
                                                                    }
                                                                    if (list2 != null) {
                                                                        int i13 = 0;
                                                                        while (i13 < list2.size()) {
                                                                            ix8 ix8Var3 = (ix8) list2.get(i13);
                                                                            int i14 = 0;
                                                                            while (true) {
                                                                                if (i14 < arrayList722.size()) {
                                                                                    if (((uqc) arrayList722.get(i14)).store_product.equals(ix8Var3.c)) {
                                                                                        uqcVar2 = (uqc) arrayList722.get(i14);
                                                                                    } else {
                                                                                        i14++;
                                                                                    }
                                                                                } else {
                                                                                    uqcVar2 = null;
                                                                                }
                                                                            }
                                                                            if (uqcVar2 != null && (a3 = ix8Var3.a()) != null) {
                                                                                uqcVar2.currency = a3.c;
                                                                                d = d2;
                                                                                uqcVar2.amount = (long) (Math.pow(10.0d, ck0.h().g(uqcVar2.currency)) * (a3.b / d2));
                                                                                uqcVar2.loadingStorePrice = false;
                                                                            } else {
                                                                                d = d2;
                                                                            }
                                                                            i13++;
                                                                            d2 = d;
                                                                        }
                                                                    }
                                                                    if (o5bVar42.j != null) {
                                                                        for (int i15 = 0; i15 < o5bVar42.j.size(); i15++) {
                                                                            uqc uqcVar22 = (uqc) o5bVar42.j.get(i15);
                                                                            if (uqcVar22 != null && uqcVar22.loadingStorePrice) {
                                                                                uqcVar22.missingStorePrice = true;
                                                                            }
                                                                        }
                                                                    }
                                                                    yv7.f(o5bVar42.a).k(225, new Object[0]);
                                                                    return;
                                                            }
                                                        }
                                                    });
                                                    return;
                                            }
                                        }
                                    });
                                    return;
                                default:
                                    ArrayList arrayList72 = new ArrayList();
                                    while (i22 < arrayList42.size()) {
                                        ?? obj4 = new Object();
                                        obj4.b = "inapp";
                                        obj4.a = ((lqc) arrayList42.get(i22)).store_product;
                                        arrayList72.add(obj4.a());
                                        i22++;
                                    }
                                    ck0.h().o(arrayList72, new bk0() {
                                        @Override
                                        public final void e(final fk0 fk0Var, final List list) {
                                            switch (r3) {
                                                case 0:
                                                    final o5b o5bVar3 = o5bVar2;
                                                    final ArrayList arrayList622 = arrayList42;
                                                    nm.h3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            lqc lqcVar2;
                                                            fx8 a;
                                                            mqc mqcVar2;
                                                            fx8 a2;
                                                            uqc uqcVar2;
                                                            double d;
                                                            fx8 a3;
                                                            byte b3 = r5;
                                                            double d2 = 1000000.0d;
                                                            ArrayList arrayList722 = arrayList622;
                                                            List list2 = list;
                                                            fk0 fk0Var2 = fk0Var;
                                                            o5b o5bVar42 = o5bVar3;
                                                            switch (b3) {
                                                                case 0:
                                                                    int i42 = fk0Var2.a;
                                                                    if (i42 != 0) {
                                                                        o5b.c("BILLING_".concat(ck0.i(i42)));
                                                                        return;
                                                                    }
                                                                    if (list2 != null) {
                                                                        for (int i52 = 0; i52 < list2.size(); i52++) {
                                                                            ix8 ix8Var = (ix8) list2.get(i52);
                                                                            int i6 = 0;
                                                                            while (true) {
                                                                                if (i6 < arrayList722.size()) {
                                                                                    if (((lqc) arrayList722.get(i6)).store_product.equals(ix8Var.c)) {
                                                                                        lqcVar2 = (lqc) arrayList722.get(i6);
                                                                                    } else {
                                                                                        i6++;
                                                                                    }
                                                                                } else {
                                                                                    lqcVar2 = null;
                                                                                }
                                                                            }
                                                                            if (lqcVar2 != null && (a = ix8Var.a()) != null) {
                                                                                lqcVar2.currency = a.c;
                                                                                lqcVar2.amount = (long) (Math.pow(10.0d, ck0.h().g(lqcVar2.currency)) * (a.b / 1000000.0d));
                                                                                lqcVar2.loadingStorePrice = false;
                                                                            }
                                                                        }
                                                                    }
                                                                    if (o5bVar42.m != null) {
                                                                        for (int i7 = 0; i7 < o5bVar42.m.size(); i7++) {
                                                                            lqc lqcVar22 = (lqc) o5bVar42.m.get(i7);
                                                                            if (lqcVar22 != null && lqcVar22.loadingStorePrice) {
                                                                                lqcVar22.missingStorePrice = true;
                                                                            }
                                                                        }
                                                                    }
                                                                    yv7.f(o5bVar42.a).k(226, new Object[0]);
                                                                    return;
                                                                case 1:
                                                                    int i8 = fk0Var2.a;
                                                                    if (i8 != 0) {
                                                                        o5b.c("BILLING_".concat(ck0.i(i8)));
                                                                        return;
                                                                    }
                                                                    if (list2 != null) {
                                                                        for (int i9 = 0; i9 < list2.size(); i9++) {
                                                                            ix8 ix8Var2 = (ix8) list2.get(i9);
                                                                            int i10 = 0;
                                                                            while (true) {
                                                                                if (i10 < arrayList722.size()) {
                                                                                    if (((mqc) arrayList722.get(i10)).store_product.equals(ix8Var2.c)) {
                                                                                        mqcVar2 = (mqc) arrayList722.get(i10);
                                                                                    } else {
                                                                                        i10++;
                                                                                    }
                                                                                } else {
                                                                                    mqcVar2 = null;
                                                                                }
                                                                            }
                                                                            if (mqcVar2 != null && (a2 = ix8Var2.a()) != null) {
                                                                                mqcVar2.currency = a2.c;
                                                                                mqcVar2.amount = (long) (Math.pow(10.0d, ck0.h().g(mqcVar2.currency)) * (a2.b / 1000000.0d));
                                                                                mqcVar2.loadingStorePrice = false;
                                                                            }
                                                                        }
                                                                    }
                                                                    if (o5bVar42.p != null) {
                                                                        for (int i11 = 0; i11 < o5bVar42.p.size(); i11++) {
                                                                            mqc mqcVar3 = (mqc) o5bVar42.p.get(i11);
                                                                            if (mqcVar3 != null && mqcVar3.loadingStorePrice) {
                                                                                mqcVar3.missingStorePrice = true;
                                                                            }
                                                                        }
                                                                    }
                                                                    yv7.f(o5bVar42.a).k(227, new Object[0]);
                                                                    return;
                                                                default:
                                                                    int i12 = fk0Var2.a;
                                                                    if (i12 != 0) {
                                                                        o5b.c("BILLING_".concat(ck0.i(i12)));
                                                                        return;
                                                                    }
                                                                    if (list2 != null) {
                                                                        int i13 = 0;
                                                                        while (i13 < list2.size()) {
                                                                            ix8 ix8Var3 = (ix8) list2.get(i13);
                                                                            int i14 = 0;
                                                                            while (true) {
                                                                                if (i14 < arrayList722.size()) {
                                                                                    if (((uqc) arrayList722.get(i14)).store_product.equals(ix8Var3.c)) {
                                                                                        uqcVar2 = (uqc) arrayList722.get(i14);
                                                                                    } else {
                                                                                        i14++;
                                                                                    }
                                                                                } else {
                                                                                    uqcVar2 = null;
                                                                                }
                                                                            }
                                                                            if (uqcVar2 != null && (a3 = ix8Var3.a()) != null) {
                                                                                uqcVar2.currency = a3.c;
                                                                                d = d2;
                                                                                uqcVar2.amount = (long) (Math.pow(10.0d, ck0.h().g(uqcVar2.currency)) * (a3.b / d2));
                                                                                uqcVar2.loadingStorePrice = false;
                                                                            } else {
                                                                                d = d2;
                                                                            }
                                                                            i13++;
                                                                            d2 = d;
                                                                        }
                                                                    }
                                                                    if (o5bVar42.j != null) {
                                                                        for (int i15 = 0; i15 < o5bVar42.j.size(); i15++) {
                                                                            uqc uqcVar22 = (uqc) o5bVar42.j.get(i15);
                                                                            if (uqcVar22 != null && uqcVar22.loadingStorePrice) {
                                                                                uqcVar22.missingStorePrice = true;
                                                                            }
                                                                        }
                                                                    }
                                                                    yv7.f(o5bVar42.a).k(225, new Object[0]);
                                                                    return;
                                                            }
                                                        }
                                                    });
                                                    return;
                                                case 1:
                                                    final o5b o5bVar4 = o5bVar2;
                                                    final ArrayList arrayList722 = arrayList42;
                                                    nm.h3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            lqc lqcVar2;
                                                            fx8 a;
                                                            mqc mqcVar2;
                                                            fx8 a2;
                                                            uqc uqcVar2;
                                                            double d;
                                                            fx8 a3;
                                                            byte b3 = r5;
                                                            double d2 = 1000000.0d;
                                                            ArrayList arrayList7222 = arrayList722;
                                                            List list2 = list;
                                                            fk0 fk0Var2 = fk0Var;
                                                            o5b o5bVar42 = o5bVar4;
                                                            switch (b3) {
                                                                case 0:
                                                                    int i42 = fk0Var2.a;
                                                                    if (i42 != 0) {
                                                                        o5b.c("BILLING_".concat(ck0.i(i42)));
                                                                        return;
                                                                    }
                                                                    if (list2 != null) {
                                                                        for (int i52 = 0; i52 < list2.size(); i52++) {
                                                                            ix8 ix8Var = (ix8) list2.get(i52);
                                                                            int i6 = 0;
                                                                            while (true) {
                                                                                if (i6 < arrayList7222.size()) {
                                                                                    if (((lqc) arrayList7222.get(i6)).store_product.equals(ix8Var.c)) {
                                                                                        lqcVar2 = (lqc) arrayList7222.get(i6);
                                                                                    } else {
                                                                                        i6++;
                                                                                    }
                                                                                } else {
                                                                                    lqcVar2 = null;
                                                                                }
                                                                            }
                                                                            if (lqcVar2 != null && (a = ix8Var.a()) != null) {
                                                                                lqcVar2.currency = a.c;
                                                                                lqcVar2.amount = (long) (Math.pow(10.0d, ck0.h().g(lqcVar2.currency)) * (a.b / 1000000.0d));
                                                                                lqcVar2.loadingStorePrice = false;
                                                                            }
                                                                        }
                                                                    }
                                                                    if (o5bVar42.m != null) {
                                                                        for (int i7 = 0; i7 < o5bVar42.m.size(); i7++) {
                                                                            lqc lqcVar22 = (lqc) o5bVar42.m.get(i7);
                                                                            if (lqcVar22 != null && lqcVar22.loadingStorePrice) {
                                                                                lqcVar22.missingStorePrice = true;
                                                                            }
                                                                        }
                                                                    }
                                                                    yv7.f(o5bVar42.a).k(226, new Object[0]);
                                                                    return;
                                                                case 1:
                                                                    int i8 = fk0Var2.a;
                                                                    if (i8 != 0) {
                                                                        o5b.c("BILLING_".concat(ck0.i(i8)));
                                                                        return;
                                                                    }
                                                                    if (list2 != null) {
                                                                        for (int i9 = 0; i9 < list2.size(); i9++) {
                                                                            ix8 ix8Var2 = (ix8) list2.get(i9);
                                                                            int i10 = 0;
                                                                            while (true) {
                                                                                if (i10 < arrayList7222.size()) {
                                                                                    if (((mqc) arrayList7222.get(i10)).store_product.equals(ix8Var2.c)) {
                                                                                        mqcVar2 = (mqc) arrayList7222.get(i10);
                                                                                    } else {
                                                                                        i10++;
                                                                                    }
                                                                                } else {
                                                                                    mqcVar2 = null;
                                                                                }
                                                                            }
                                                                            if (mqcVar2 != null && (a2 = ix8Var2.a()) != null) {
                                                                                mqcVar2.currency = a2.c;
                                                                                mqcVar2.amount = (long) (Math.pow(10.0d, ck0.h().g(mqcVar2.currency)) * (a2.b / 1000000.0d));
                                                                                mqcVar2.loadingStorePrice = false;
                                                                            }
                                                                        }
                                                                    }
                                                                    if (o5bVar42.p != null) {
                                                                        for (int i11 = 0; i11 < o5bVar42.p.size(); i11++) {
                                                                            mqc mqcVar3 = (mqc) o5bVar42.p.get(i11);
                                                                            if (mqcVar3 != null && mqcVar3.loadingStorePrice) {
                                                                                mqcVar3.missingStorePrice = true;
                                                                            }
                                                                        }
                                                                    }
                                                                    yv7.f(o5bVar42.a).k(227, new Object[0]);
                                                                    return;
                                                                default:
                                                                    int i12 = fk0Var2.a;
                                                                    if (i12 != 0) {
                                                                        o5b.c("BILLING_".concat(ck0.i(i12)));
                                                                        return;
                                                                    }
                                                                    if (list2 != null) {
                                                                        int i13 = 0;
                                                                        while (i13 < list2.size()) {
                                                                            ix8 ix8Var3 = (ix8) list2.get(i13);
                                                                            int i14 = 0;
                                                                            while (true) {
                                                                                if (i14 < arrayList7222.size()) {
                                                                                    if (((uqc) arrayList7222.get(i14)).store_product.equals(ix8Var3.c)) {
                                                                                        uqcVar2 = (uqc) arrayList7222.get(i14);
                                                                                    } else {
                                                                                        i14++;
                                                                                    }
                                                                                } else {
                                                                                    uqcVar2 = null;
                                                                                }
                                                                            }
                                                                            if (uqcVar2 != null && (a3 = ix8Var3.a()) != null) {
                                                                                uqcVar2.currency = a3.c;
                                                                                d = d2;
                                                                                uqcVar2.amount = (long) (Math.pow(10.0d, ck0.h().g(uqcVar2.currency)) * (a3.b / d2));
                                                                                uqcVar2.loadingStorePrice = false;
                                                                            } else {
                                                                                d = d2;
                                                                            }
                                                                            i13++;
                                                                            d2 = d;
                                                                        }
                                                                    }
                                                                    if (o5bVar42.j != null) {
                                                                        for (int i15 = 0; i15 < o5bVar42.j.size(); i15++) {
                                                                            uqc uqcVar22 = (uqc) o5bVar42.j.get(i15);
                                                                            if (uqcVar22 != null && uqcVar22.loadingStorePrice) {
                                                                                uqcVar22.missingStorePrice = true;
                                                                            }
                                                                        }
                                                                    }
                                                                    yv7.f(o5bVar42.a).k(225, new Object[0]);
                                                                    return;
                                                            }
                                                        }
                                                    });
                                                    return;
                                                default:
                                                    final o5b o5bVar5 = o5bVar2;
                                                    final ArrayList arrayList82 = arrayList42;
                                                    nm.h3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            lqc lqcVar2;
                                                            fx8 a;
                                                            mqc mqcVar2;
                                                            fx8 a2;
                                                            uqc uqcVar2;
                                                            double d;
                                                            fx8 a3;
                                                            byte b3 = r5;
                                                            double d2 = 1000000.0d;
                                                            ArrayList arrayList7222 = arrayList82;
                                                            List list2 = list;
                                                            fk0 fk0Var2 = fk0Var;
                                                            o5b o5bVar42 = o5bVar5;
                                                            switch (b3) {
                                                                case 0:
                                                                    int i42 = fk0Var2.a;
                                                                    if (i42 != 0) {
                                                                        o5b.c("BILLING_".concat(ck0.i(i42)));
                                                                        return;
                                                                    }
                                                                    if (list2 != null) {
                                                                        for (int i52 = 0; i52 < list2.size(); i52++) {
                                                                            ix8 ix8Var = (ix8) list2.get(i52);
                                                                            int i6 = 0;
                                                                            while (true) {
                                                                                if (i6 < arrayList7222.size()) {
                                                                                    if (((lqc) arrayList7222.get(i6)).store_product.equals(ix8Var.c)) {
                                                                                        lqcVar2 = (lqc) arrayList7222.get(i6);
                                                                                    } else {
                                                                                        i6++;
                                                                                    }
                                                                                } else {
                                                                                    lqcVar2 = null;
                                                                                }
                                                                            }
                                                                            if (lqcVar2 != null && (a = ix8Var.a()) != null) {
                                                                                lqcVar2.currency = a.c;
                                                                                lqcVar2.amount = (long) (Math.pow(10.0d, ck0.h().g(lqcVar2.currency)) * (a.b / 1000000.0d));
                                                                                lqcVar2.loadingStorePrice = false;
                                                                            }
                                                                        }
                                                                    }
                                                                    if (o5bVar42.m != null) {
                                                                        for (int i7 = 0; i7 < o5bVar42.m.size(); i7++) {
                                                                            lqc lqcVar22 = (lqc) o5bVar42.m.get(i7);
                                                                            if (lqcVar22 != null && lqcVar22.loadingStorePrice) {
                                                                                lqcVar22.missingStorePrice = true;
                                                                            }
                                                                        }
                                                                    }
                                                                    yv7.f(o5bVar42.a).k(226, new Object[0]);
                                                                    return;
                                                                case 1:
                                                                    int i8 = fk0Var2.a;
                                                                    if (i8 != 0) {
                                                                        o5b.c("BILLING_".concat(ck0.i(i8)));
                                                                        return;
                                                                    }
                                                                    if (list2 != null) {
                                                                        for (int i9 = 0; i9 < list2.size(); i9++) {
                                                                            ix8 ix8Var2 = (ix8) list2.get(i9);
                                                                            int i10 = 0;
                                                                            while (true) {
                                                                                if (i10 < arrayList7222.size()) {
                                                                                    if (((mqc) arrayList7222.get(i10)).store_product.equals(ix8Var2.c)) {
                                                                                        mqcVar2 = (mqc) arrayList7222.get(i10);
                                                                                    } else {
                                                                                        i10++;
                                                                                    }
                                                                                } else {
                                                                                    mqcVar2 = null;
                                                                                }
                                                                            }
                                                                            if (mqcVar2 != null && (a2 = ix8Var2.a()) != null) {
                                                                                mqcVar2.currency = a2.c;
                                                                                mqcVar2.amount = (long) (Math.pow(10.0d, ck0.h().g(mqcVar2.currency)) * (a2.b / 1000000.0d));
                                                                                mqcVar2.loadingStorePrice = false;
                                                                            }
                                                                        }
                                                                    }
                                                                    if (o5bVar42.p != null) {
                                                                        for (int i11 = 0; i11 < o5bVar42.p.size(); i11++) {
                                                                            mqc mqcVar3 = (mqc) o5bVar42.p.get(i11);
                                                                            if (mqcVar3 != null && mqcVar3.loadingStorePrice) {
                                                                                mqcVar3.missingStorePrice = true;
                                                                            }
                                                                        }
                                                                    }
                                                                    yv7.f(o5bVar42.a).k(227, new Object[0]);
                                                                    return;
                                                                default:
                                                                    int i12 = fk0Var2.a;
                                                                    if (i12 != 0) {
                                                                        o5b.c("BILLING_".concat(ck0.i(i12)));
                                                                        return;
                                                                    }
                                                                    if (list2 != null) {
                                                                        int i13 = 0;
                                                                        while (i13 < list2.size()) {
                                                                            ix8 ix8Var3 = (ix8) list2.get(i13);
                                                                            int i14 = 0;
                                                                            while (true) {
                                                                                if (i14 < arrayList7222.size()) {
                                                                                    if (((uqc) arrayList7222.get(i14)).store_product.equals(ix8Var3.c)) {
                                                                                        uqcVar2 = (uqc) arrayList7222.get(i14);
                                                                                    } else {
                                                                                        i14++;
                                                                                    }
                                                                                } else {
                                                                                    uqcVar2 = null;
                                                                                }
                                                                            }
                                                                            if (uqcVar2 != null && (a3 = ix8Var3.a()) != null) {
                                                                                uqcVar2.currency = a3.c;
                                                                                d = d2;
                                                                                uqcVar2.amount = (long) (Math.pow(10.0d, ck0.h().g(uqcVar2.currency)) * (a3.b / d2));
                                                                                uqcVar2.loadingStorePrice = false;
                                                                            } else {
                                                                                d = d2;
                                                                            }
                                                                            i13++;
                                                                            d2 = d;
                                                                        }
                                                                    }
                                                                    if (o5bVar42.j != null) {
                                                                        for (int i15 = 0; i15 < o5bVar42.j.size(); i15++) {
                                                                            uqc uqcVar22 = (uqc) o5bVar42.j.get(i15);
                                                                            if (uqcVar22 != null && uqcVar22.loadingStorePrice) {
                                                                                uqcVar22.missingStorePrice = true;
                                                                            }
                                                                        }
                                                                    }
                                                                    yv7.f(o5bVar42.a).k(225, new Object[0]);
                                                                    return;
                                                            }
                                                        }
                                                    });
                                                    return;
                                            }
                                        }
                                    });
                                    return;
                            }
                        }
                    };
                    if (!ck0.h().j()) {
                        ck0.h().i.add(runnable3);
                        return;
                    } else {
                        runnable3.run();
                        return;
                    }
                }
                return;
            default:
                gj7.w1(o5bVar.a).f4((ezc) tLObject, false);
                return;
        }
    }
}
