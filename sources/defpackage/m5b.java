package defpackage;

import java.util.ArrayList;
import java.util.List;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;
public final class m5b implements Runnable {
    public final byte a;
    public final h7b b;
    public final TLObject c;

    public m5b(h7b h7bVar, TLObject tLObject, byte b) {
        this.a = b;
        this.b = h7bVar;
        this.c = tLObject;
    }

    @Override
    public final void run() {
        byte b = this.a;
        boolean z = true;
        TLObject tLObject = this.c;
        final h7b h7bVar = this.b;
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
                        if (obj instanceof etc) {
                            etc etcVar = (etc) obj;
                            arrayList.add(etcVar);
                            if (etcVar.store_product != null && !z21.b()) {
                                arrayList2.add(etcVar);
                                etcVar.loadingStorePrice = true;
                            }
                        }
                    }
                    h7bVar.o = true;
                }
                h7bVar.p = arrayList;
                h7bVar.n = false;
                ex7.f(h7bVar.a).k(227, new Object[0]);
                if (!arrayList2.isEmpty()) {
                    Runnable runnable = new Runnable() {
                        @Override
                        public final void run() {
                            byte b2 = r3;
                            final ArrayList arrayList4 = arrayList2;
                            final h7b h7bVar2 = h7bVar;
                            int i2 = 0;
                            switch (b2) {
                                case 0:
                                    ArrayList arrayList5 = new ArrayList();
                                    for (int i3 = 0; i3 < arrayList4.size(); i3++) {
                                        ?? obj2 = new Object();
                                        obj2.b = "inapp";
                                        obj2.a = ((etc) arrayList4.get(i3)).store_product;
                                        arrayList5.add(obj2.a());
                                    }
                                    ck0.h().o(arrayList5, new bk0() {
                                        @Override
                                        public final void e(final fk0 fk0Var, final List list) {
                                            switch (r3) {
                                                case 0:
                                                    final h7b h7bVar3 = h7bVar2;
                                                    final ArrayList arrayList6 = arrayList4;
                                                    nm.h3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            dtc dtcVar;
                                                            wy8 a;
                                                            etc etcVar2;
                                                            wy8 a2;
                                                            mtc mtcVar;
                                                            double d;
                                                            wy8 a3;
                                                            byte b3 = r5;
                                                            double d2 = 1000000.0d;
                                                            ArrayList arrayList7 = arrayList6;
                                                            List list2 = list;
                                                            fk0 fk0Var2 = fk0Var;
                                                            h7b h7bVar4 = h7bVar3;
                                                            switch (b3) {
                                                                case 0:
                                                                    int i4 = fk0Var2.a;
                                                                    if (i4 != 0) {
                                                                        h7b.c("BILLING_".concat(ck0.i(i4)));
                                                                        return;
                                                                    }
                                                                    if (list2 != null) {
                                                                        for (int i5 = 0; i5 < list2.size(); i5++) {
                                                                            zy8 zy8Var = (zy8) list2.get(i5);
                                                                            int i6 = 0;
                                                                            while (true) {
                                                                                if (i6 < arrayList7.size()) {
                                                                                    if (((dtc) arrayList7.get(i6)).store_product.equals(zy8Var.c)) {
                                                                                        dtcVar = (dtc) arrayList7.get(i6);
                                                                                    } else {
                                                                                        i6++;
                                                                                    }
                                                                                } else {
                                                                                    dtcVar = null;
                                                                                }
                                                                            }
                                                                            if (dtcVar != null && (a = zy8Var.a()) != null) {
                                                                                dtcVar.currency = a.c;
                                                                                dtcVar.amount = (long) (Math.pow(10.0d, ck0.h().g(dtcVar.currency)) * (a.b / 1000000.0d));
                                                                                dtcVar.loadingStorePrice = false;
                                                                            }
                                                                        }
                                                                    }
                                                                    if (h7bVar4.m != null) {
                                                                        for (int i7 = 0; i7 < h7bVar4.m.size(); i7++) {
                                                                            dtc dtcVar2 = (dtc) h7bVar4.m.get(i7);
                                                                            if (dtcVar2 != null && dtcVar2.loadingStorePrice) {
                                                                                dtcVar2.missingStorePrice = true;
                                                                            }
                                                                        }
                                                                    }
                                                                    ex7.f(h7bVar4.a).k(226, new Object[0]);
                                                                    return;
                                                                case 1:
                                                                    int i8 = fk0Var2.a;
                                                                    if (i8 != 0) {
                                                                        h7b.c("BILLING_".concat(ck0.i(i8)));
                                                                        return;
                                                                    }
                                                                    if (list2 != null) {
                                                                        for (int i9 = 0; i9 < list2.size(); i9++) {
                                                                            zy8 zy8Var2 = (zy8) list2.get(i9);
                                                                            int i10 = 0;
                                                                            while (true) {
                                                                                if (i10 < arrayList7.size()) {
                                                                                    if (((etc) arrayList7.get(i10)).store_product.equals(zy8Var2.c)) {
                                                                                        etcVar2 = (etc) arrayList7.get(i10);
                                                                                    } else {
                                                                                        i10++;
                                                                                    }
                                                                                } else {
                                                                                    etcVar2 = null;
                                                                                }
                                                                            }
                                                                            if (etcVar2 != null && (a2 = zy8Var2.a()) != null) {
                                                                                etcVar2.currency = a2.c;
                                                                                etcVar2.amount = (long) (Math.pow(10.0d, ck0.h().g(etcVar2.currency)) * (a2.b / 1000000.0d));
                                                                                etcVar2.loadingStorePrice = false;
                                                                            }
                                                                        }
                                                                    }
                                                                    if (h7bVar4.p != null) {
                                                                        for (int i11 = 0; i11 < h7bVar4.p.size(); i11++) {
                                                                            etc etcVar3 = (etc) h7bVar4.p.get(i11);
                                                                            if (etcVar3 != null && etcVar3.loadingStorePrice) {
                                                                                etcVar3.missingStorePrice = true;
                                                                            }
                                                                        }
                                                                    }
                                                                    ex7.f(h7bVar4.a).k(227, new Object[0]);
                                                                    return;
                                                                default:
                                                                    int i12 = fk0Var2.a;
                                                                    if (i12 != 0) {
                                                                        h7b.c("BILLING_".concat(ck0.i(i12)));
                                                                        return;
                                                                    }
                                                                    if (list2 != null) {
                                                                        int i13 = 0;
                                                                        while (i13 < list2.size()) {
                                                                            zy8 zy8Var3 = (zy8) list2.get(i13);
                                                                            int i14 = 0;
                                                                            while (true) {
                                                                                if (i14 < arrayList7.size()) {
                                                                                    if (((mtc) arrayList7.get(i14)).store_product.equals(zy8Var3.c)) {
                                                                                        mtcVar = (mtc) arrayList7.get(i14);
                                                                                    } else {
                                                                                        i14++;
                                                                                    }
                                                                                } else {
                                                                                    mtcVar = null;
                                                                                }
                                                                            }
                                                                            if (mtcVar != null && (a3 = zy8Var3.a()) != null) {
                                                                                mtcVar.currency = a3.c;
                                                                                d = d2;
                                                                                mtcVar.amount = (long) (Math.pow(10.0d, ck0.h().g(mtcVar.currency)) * (a3.b / d2));
                                                                                mtcVar.loadingStorePrice = false;
                                                                            } else {
                                                                                d = d2;
                                                                            }
                                                                            i13++;
                                                                            d2 = d;
                                                                        }
                                                                    }
                                                                    if (h7bVar4.j != null) {
                                                                        for (int i15 = 0; i15 < h7bVar4.j.size(); i15++) {
                                                                            mtc mtcVar2 = (mtc) h7bVar4.j.get(i15);
                                                                            if (mtcVar2 != null && mtcVar2.loadingStorePrice) {
                                                                                mtcVar2.missingStorePrice = true;
                                                                            }
                                                                        }
                                                                    }
                                                                    ex7.f(h7bVar4.a).k(225, new Object[0]);
                                                                    return;
                                                            }
                                                        }
                                                    });
                                                    return;
                                                case 1:
                                                    final h7b h7bVar4 = h7bVar2;
                                                    final ArrayList arrayList7 = arrayList4;
                                                    nm.h3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            dtc dtcVar;
                                                            wy8 a;
                                                            etc etcVar2;
                                                            wy8 a2;
                                                            mtc mtcVar;
                                                            double d;
                                                            wy8 a3;
                                                            byte b3 = r5;
                                                            double d2 = 1000000.0d;
                                                            ArrayList arrayList72 = arrayList7;
                                                            List list2 = list;
                                                            fk0 fk0Var2 = fk0Var;
                                                            h7b h7bVar42 = h7bVar4;
                                                            switch (b3) {
                                                                case 0:
                                                                    int i4 = fk0Var2.a;
                                                                    if (i4 != 0) {
                                                                        h7b.c("BILLING_".concat(ck0.i(i4)));
                                                                        return;
                                                                    }
                                                                    if (list2 != null) {
                                                                        for (int i5 = 0; i5 < list2.size(); i5++) {
                                                                            zy8 zy8Var = (zy8) list2.get(i5);
                                                                            int i6 = 0;
                                                                            while (true) {
                                                                                if (i6 < arrayList72.size()) {
                                                                                    if (((dtc) arrayList72.get(i6)).store_product.equals(zy8Var.c)) {
                                                                                        dtcVar = (dtc) arrayList72.get(i6);
                                                                                    } else {
                                                                                        i6++;
                                                                                    }
                                                                                } else {
                                                                                    dtcVar = null;
                                                                                }
                                                                            }
                                                                            if (dtcVar != null && (a = zy8Var.a()) != null) {
                                                                                dtcVar.currency = a.c;
                                                                                dtcVar.amount = (long) (Math.pow(10.0d, ck0.h().g(dtcVar.currency)) * (a.b / 1000000.0d));
                                                                                dtcVar.loadingStorePrice = false;
                                                                            }
                                                                        }
                                                                    }
                                                                    if (h7bVar42.m != null) {
                                                                        for (int i7 = 0; i7 < h7bVar42.m.size(); i7++) {
                                                                            dtc dtcVar2 = (dtc) h7bVar42.m.get(i7);
                                                                            if (dtcVar2 != null && dtcVar2.loadingStorePrice) {
                                                                                dtcVar2.missingStorePrice = true;
                                                                            }
                                                                        }
                                                                    }
                                                                    ex7.f(h7bVar42.a).k(226, new Object[0]);
                                                                    return;
                                                                case 1:
                                                                    int i8 = fk0Var2.a;
                                                                    if (i8 != 0) {
                                                                        h7b.c("BILLING_".concat(ck0.i(i8)));
                                                                        return;
                                                                    }
                                                                    if (list2 != null) {
                                                                        for (int i9 = 0; i9 < list2.size(); i9++) {
                                                                            zy8 zy8Var2 = (zy8) list2.get(i9);
                                                                            int i10 = 0;
                                                                            while (true) {
                                                                                if (i10 < arrayList72.size()) {
                                                                                    if (((etc) arrayList72.get(i10)).store_product.equals(zy8Var2.c)) {
                                                                                        etcVar2 = (etc) arrayList72.get(i10);
                                                                                    } else {
                                                                                        i10++;
                                                                                    }
                                                                                } else {
                                                                                    etcVar2 = null;
                                                                                }
                                                                            }
                                                                            if (etcVar2 != null && (a2 = zy8Var2.a()) != null) {
                                                                                etcVar2.currency = a2.c;
                                                                                etcVar2.amount = (long) (Math.pow(10.0d, ck0.h().g(etcVar2.currency)) * (a2.b / 1000000.0d));
                                                                                etcVar2.loadingStorePrice = false;
                                                                            }
                                                                        }
                                                                    }
                                                                    if (h7bVar42.p != null) {
                                                                        for (int i11 = 0; i11 < h7bVar42.p.size(); i11++) {
                                                                            etc etcVar3 = (etc) h7bVar42.p.get(i11);
                                                                            if (etcVar3 != null && etcVar3.loadingStorePrice) {
                                                                                etcVar3.missingStorePrice = true;
                                                                            }
                                                                        }
                                                                    }
                                                                    ex7.f(h7bVar42.a).k(227, new Object[0]);
                                                                    return;
                                                                default:
                                                                    int i12 = fk0Var2.a;
                                                                    if (i12 != 0) {
                                                                        h7b.c("BILLING_".concat(ck0.i(i12)));
                                                                        return;
                                                                    }
                                                                    if (list2 != null) {
                                                                        int i13 = 0;
                                                                        while (i13 < list2.size()) {
                                                                            zy8 zy8Var3 = (zy8) list2.get(i13);
                                                                            int i14 = 0;
                                                                            while (true) {
                                                                                if (i14 < arrayList72.size()) {
                                                                                    if (((mtc) arrayList72.get(i14)).store_product.equals(zy8Var3.c)) {
                                                                                        mtcVar = (mtc) arrayList72.get(i14);
                                                                                    } else {
                                                                                        i14++;
                                                                                    }
                                                                                } else {
                                                                                    mtcVar = null;
                                                                                }
                                                                            }
                                                                            if (mtcVar != null && (a3 = zy8Var3.a()) != null) {
                                                                                mtcVar.currency = a3.c;
                                                                                d = d2;
                                                                                mtcVar.amount = (long) (Math.pow(10.0d, ck0.h().g(mtcVar.currency)) * (a3.b / d2));
                                                                                mtcVar.loadingStorePrice = false;
                                                                            } else {
                                                                                d = d2;
                                                                            }
                                                                            i13++;
                                                                            d2 = d;
                                                                        }
                                                                    }
                                                                    if (h7bVar42.j != null) {
                                                                        for (int i15 = 0; i15 < h7bVar42.j.size(); i15++) {
                                                                            mtc mtcVar2 = (mtc) h7bVar42.j.get(i15);
                                                                            if (mtcVar2 != null && mtcVar2.loadingStorePrice) {
                                                                                mtcVar2.missingStorePrice = true;
                                                                            }
                                                                        }
                                                                    }
                                                                    ex7.f(h7bVar42.a).k(225, new Object[0]);
                                                                    return;
                                                            }
                                                        }
                                                    });
                                                    return;
                                                default:
                                                    final h7b h7bVar5 = h7bVar2;
                                                    final ArrayList arrayList8 = arrayList4;
                                                    nm.h3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            dtc dtcVar;
                                                            wy8 a;
                                                            etc etcVar2;
                                                            wy8 a2;
                                                            mtc mtcVar;
                                                            double d;
                                                            wy8 a3;
                                                            byte b3 = r5;
                                                            double d2 = 1000000.0d;
                                                            ArrayList arrayList72 = arrayList8;
                                                            List list2 = list;
                                                            fk0 fk0Var2 = fk0Var;
                                                            h7b h7bVar42 = h7bVar5;
                                                            switch (b3) {
                                                                case 0:
                                                                    int i4 = fk0Var2.a;
                                                                    if (i4 != 0) {
                                                                        h7b.c("BILLING_".concat(ck0.i(i4)));
                                                                        return;
                                                                    }
                                                                    if (list2 != null) {
                                                                        for (int i5 = 0; i5 < list2.size(); i5++) {
                                                                            zy8 zy8Var = (zy8) list2.get(i5);
                                                                            int i6 = 0;
                                                                            while (true) {
                                                                                if (i6 < arrayList72.size()) {
                                                                                    if (((dtc) arrayList72.get(i6)).store_product.equals(zy8Var.c)) {
                                                                                        dtcVar = (dtc) arrayList72.get(i6);
                                                                                    } else {
                                                                                        i6++;
                                                                                    }
                                                                                } else {
                                                                                    dtcVar = null;
                                                                                }
                                                                            }
                                                                            if (dtcVar != null && (a = zy8Var.a()) != null) {
                                                                                dtcVar.currency = a.c;
                                                                                dtcVar.amount = (long) (Math.pow(10.0d, ck0.h().g(dtcVar.currency)) * (a.b / 1000000.0d));
                                                                                dtcVar.loadingStorePrice = false;
                                                                            }
                                                                        }
                                                                    }
                                                                    if (h7bVar42.m != null) {
                                                                        for (int i7 = 0; i7 < h7bVar42.m.size(); i7++) {
                                                                            dtc dtcVar2 = (dtc) h7bVar42.m.get(i7);
                                                                            if (dtcVar2 != null && dtcVar2.loadingStorePrice) {
                                                                                dtcVar2.missingStorePrice = true;
                                                                            }
                                                                        }
                                                                    }
                                                                    ex7.f(h7bVar42.a).k(226, new Object[0]);
                                                                    return;
                                                                case 1:
                                                                    int i8 = fk0Var2.a;
                                                                    if (i8 != 0) {
                                                                        h7b.c("BILLING_".concat(ck0.i(i8)));
                                                                        return;
                                                                    }
                                                                    if (list2 != null) {
                                                                        for (int i9 = 0; i9 < list2.size(); i9++) {
                                                                            zy8 zy8Var2 = (zy8) list2.get(i9);
                                                                            int i10 = 0;
                                                                            while (true) {
                                                                                if (i10 < arrayList72.size()) {
                                                                                    if (((etc) arrayList72.get(i10)).store_product.equals(zy8Var2.c)) {
                                                                                        etcVar2 = (etc) arrayList72.get(i10);
                                                                                    } else {
                                                                                        i10++;
                                                                                    }
                                                                                } else {
                                                                                    etcVar2 = null;
                                                                                }
                                                                            }
                                                                            if (etcVar2 != null && (a2 = zy8Var2.a()) != null) {
                                                                                etcVar2.currency = a2.c;
                                                                                etcVar2.amount = (long) (Math.pow(10.0d, ck0.h().g(etcVar2.currency)) * (a2.b / 1000000.0d));
                                                                                etcVar2.loadingStorePrice = false;
                                                                            }
                                                                        }
                                                                    }
                                                                    if (h7bVar42.p != null) {
                                                                        for (int i11 = 0; i11 < h7bVar42.p.size(); i11++) {
                                                                            etc etcVar3 = (etc) h7bVar42.p.get(i11);
                                                                            if (etcVar3 != null && etcVar3.loadingStorePrice) {
                                                                                etcVar3.missingStorePrice = true;
                                                                            }
                                                                        }
                                                                    }
                                                                    ex7.f(h7bVar42.a).k(227, new Object[0]);
                                                                    return;
                                                                default:
                                                                    int i12 = fk0Var2.a;
                                                                    if (i12 != 0) {
                                                                        h7b.c("BILLING_".concat(ck0.i(i12)));
                                                                        return;
                                                                    }
                                                                    if (list2 != null) {
                                                                        int i13 = 0;
                                                                        while (i13 < list2.size()) {
                                                                            zy8 zy8Var3 = (zy8) list2.get(i13);
                                                                            int i14 = 0;
                                                                            while (true) {
                                                                                if (i14 < arrayList72.size()) {
                                                                                    if (((mtc) arrayList72.get(i14)).store_product.equals(zy8Var3.c)) {
                                                                                        mtcVar = (mtc) arrayList72.get(i14);
                                                                                    } else {
                                                                                        i14++;
                                                                                    }
                                                                                } else {
                                                                                    mtcVar = null;
                                                                                }
                                                                            }
                                                                            if (mtcVar != null && (a3 = zy8Var3.a()) != null) {
                                                                                mtcVar.currency = a3.c;
                                                                                d = d2;
                                                                                mtcVar.amount = (long) (Math.pow(10.0d, ck0.h().g(mtcVar.currency)) * (a3.b / d2));
                                                                                mtcVar.loadingStorePrice = false;
                                                                            } else {
                                                                                d = d2;
                                                                            }
                                                                            i13++;
                                                                            d2 = d;
                                                                        }
                                                                    }
                                                                    if (h7bVar42.j != null) {
                                                                        for (int i15 = 0; i15 < h7bVar42.j.size(); i15++) {
                                                                            mtc mtcVar2 = (mtc) h7bVar42.j.get(i15);
                                                                            if (mtcVar2 != null && mtcVar2.loadingStorePrice) {
                                                                                mtcVar2.missingStorePrice = true;
                                                                            }
                                                                        }
                                                                    }
                                                                    ex7.f(h7bVar42.a).k(225, new Object[0]);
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
                                        obj3.a = ((mtc) arrayList4.get(i2)).store_product;
                                        arrayList6.add(obj3.a());
                                        i2++;
                                    }
                                    ck0.h().o(arrayList6, new bk0() {
                                        @Override
                                        public final void e(final fk0 fk0Var, final List list) {
                                            switch (r3) {
                                                case 0:
                                                    final h7b h7bVar3 = h7bVar2;
                                                    final ArrayList arrayList62 = arrayList4;
                                                    nm.h3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            dtc dtcVar;
                                                            wy8 a;
                                                            etc etcVar2;
                                                            wy8 a2;
                                                            mtc mtcVar;
                                                            double d;
                                                            wy8 a3;
                                                            byte b3 = r5;
                                                            double d2 = 1000000.0d;
                                                            ArrayList arrayList72 = arrayList62;
                                                            List list2 = list;
                                                            fk0 fk0Var2 = fk0Var;
                                                            h7b h7bVar42 = h7bVar3;
                                                            switch (b3) {
                                                                case 0:
                                                                    int i4 = fk0Var2.a;
                                                                    if (i4 != 0) {
                                                                        h7b.c("BILLING_".concat(ck0.i(i4)));
                                                                        return;
                                                                    }
                                                                    if (list2 != null) {
                                                                        for (int i5 = 0; i5 < list2.size(); i5++) {
                                                                            zy8 zy8Var = (zy8) list2.get(i5);
                                                                            int i6 = 0;
                                                                            while (true) {
                                                                                if (i6 < arrayList72.size()) {
                                                                                    if (((dtc) arrayList72.get(i6)).store_product.equals(zy8Var.c)) {
                                                                                        dtcVar = (dtc) arrayList72.get(i6);
                                                                                    } else {
                                                                                        i6++;
                                                                                    }
                                                                                } else {
                                                                                    dtcVar = null;
                                                                                }
                                                                            }
                                                                            if (dtcVar != null && (a = zy8Var.a()) != null) {
                                                                                dtcVar.currency = a.c;
                                                                                dtcVar.amount = (long) (Math.pow(10.0d, ck0.h().g(dtcVar.currency)) * (a.b / 1000000.0d));
                                                                                dtcVar.loadingStorePrice = false;
                                                                            }
                                                                        }
                                                                    }
                                                                    if (h7bVar42.m != null) {
                                                                        for (int i7 = 0; i7 < h7bVar42.m.size(); i7++) {
                                                                            dtc dtcVar2 = (dtc) h7bVar42.m.get(i7);
                                                                            if (dtcVar2 != null && dtcVar2.loadingStorePrice) {
                                                                                dtcVar2.missingStorePrice = true;
                                                                            }
                                                                        }
                                                                    }
                                                                    ex7.f(h7bVar42.a).k(226, new Object[0]);
                                                                    return;
                                                                case 1:
                                                                    int i8 = fk0Var2.a;
                                                                    if (i8 != 0) {
                                                                        h7b.c("BILLING_".concat(ck0.i(i8)));
                                                                        return;
                                                                    }
                                                                    if (list2 != null) {
                                                                        for (int i9 = 0; i9 < list2.size(); i9++) {
                                                                            zy8 zy8Var2 = (zy8) list2.get(i9);
                                                                            int i10 = 0;
                                                                            while (true) {
                                                                                if (i10 < arrayList72.size()) {
                                                                                    if (((etc) arrayList72.get(i10)).store_product.equals(zy8Var2.c)) {
                                                                                        etcVar2 = (etc) arrayList72.get(i10);
                                                                                    } else {
                                                                                        i10++;
                                                                                    }
                                                                                } else {
                                                                                    etcVar2 = null;
                                                                                }
                                                                            }
                                                                            if (etcVar2 != null && (a2 = zy8Var2.a()) != null) {
                                                                                etcVar2.currency = a2.c;
                                                                                etcVar2.amount = (long) (Math.pow(10.0d, ck0.h().g(etcVar2.currency)) * (a2.b / 1000000.0d));
                                                                                etcVar2.loadingStorePrice = false;
                                                                            }
                                                                        }
                                                                    }
                                                                    if (h7bVar42.p != null) {
                                                                        for (int i11 = 0; i11 < h7bVar42.p.size(); i11++) {
                                                                            etc etcVar3 = (etc) h7bVar42.p.get(i11);
                                                                            if (etcVar3 != null && etcVar3.loadingStorePrice) {
                                                                                etcVar3.missingStorePrice = true;
                                                                            }
                                                                        }
                                                                    }
                                                                    ex7.f(h7bVar42.a).k(227, new Object[0]);
                                                                    return;
                                                                default:
                                                                    int i12 = fk0Var2.a;
                                                                    if (i12 != 0) {
                                                                        h7b.c("BILLING_".concat(ck0.i(i12)));
                                                                        return;
                                                                    }
                                                                    if (list2 != null) {
                                                                        int i13 = 0;
                                                                        while (i13 < list2.size()) {
                                                                            zy8 zy8Var3 = (zy8) list2.get(i13);
                                                                            int i14 = 0;
                                                                            while (true) {
                                                                                if (i14 < arrayList72.size()) {
                                                                                    if (((mtc) arrayList72.get(i14)).store_product.equals(zy8Var3.c)) {
                                                                                        mtcVar = (mtc) arrayList72.get(i14);
                                                                                    } else {
                                                                                        i14++;
                                                                                    }
                                                                                } else {
                                                                                    mtcVar = null;
                                                                                }
                                                                            }
                                                                            if (mtcVar != null && (a3 = zy8Var3.a()) != null) {
                                                                                mtcVar.currency = a3.c;
                                                                                d = d2;
                                                                                mtcVar.amount = (long) (Math.pow(10.0d, ck0.h().g(mtcVar.currency)) * (a3.b / d2));
                                                                                mtcVar.loadingStorePrice = false;
                                                                            } else {
                                                                                d = d2;
                                                                            }
                                                                            i13++;
                                                                            d2 = d;
                                                                        }
                                                                    }
                                                                    if (h7bVar42.j != null) {
                                                                        for (int i15 = 0; i15 < h7bVar42.j.size(); i15++) {
                                                                            mtc mtcVar2 = (mtc) h7bVar42.j.get(i15);
                                                                            if (mtcVar2 != null && mtcVar2.loadingStorePrice) {
                                                                                mtcVar2.missingStorePrice = true;
                                                                            }
                                                                        }
                                                                    }
                                                                    ex7.f(h7bVar42.a).k(225, new Object[0]);
                                                                    return;
                                                            }
                                                        }
                                                    });
                                                    return;
                                                case 1:
                                                    final h7b h7bVar4 = h7bVar2;
                                                    final ArrayList arrayList7 = arrayList4;
                                                    nm.h3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            dtc dtcVar;
                                                            wy8 a;
                                                            etc etcVar2;
                                                            wy8 a2;
                                                            mtc mtcVar;
                                                            double d;
                                                            wy8 a3;
                                                            byte b3 = r5;
                                                            double d2 = 1000000.0d;
                                                            ArrayList arrayList72 = arrayList7;
                                                            List list2 = list;
                                                            fk0 fk0Var2 = fk0Var;
                                                            h7b h7bVar42 = h7bVar4;
                                                            switch (b3) {
                                                                case 0:
                                                                    int i4 = fk0Var2.a;
                                                                    if (i4 != 0) {
                                                                        h7b.c("BILLING_".concat(ck0.i(i4)));
                                                                        return;
                                                                    }
                                                                    if (list2 != null) {
                                                                        for (int i5 = 0; i5 < list2.size(); i5++) {
                                                                            zy8 zy8Var = (zy8) list2.get(i5);
                                                                            int i6 = 0;
                                                                            while (true) {
                                                                                if (i6 < arrayList72.size()) {
                                                                                    if (((dtc) arrayList72.get(i6)).store_product.equals(zy8Var.c)) {
                                                                                        dtcVar = (dtc) arrayList72.get(i6);
                                                                                    } else {
                                                                                        i6++;
                                                                                    }
                                                                                } else {
                                                                                    dtcVar = null;
                                                                                }
                                                                            }
                                                                            if (dtcVar != null && (a = zy8Var.a()) != null) {
                                                                                dtcVar.currency = a.c;
                                                                                dtcVar.amount = (long) (Math.pow(10.0d, ck0.h().g(dtcVar.currency)) * (a.b / 1000000.0d));
                                                                                dtcVar.loadingStorePrice = false;
                                                                            }
                                                                        }
                                                                    }
                                                                    if (h7bVar42.m != null) {
                                                                        for (int i7 = 0; i7 < h7bVar42.m.size(); i7++) {
                                                                            dtc dtcVar2 = (dtc) h7bVar42.m.get(i7);
                                                                            if (dtcVar2 != null && dtcVar2.loadingStorePrice) {
                                                                                dtcVar2.missingStorePrice = true;
                                                                            }
                                                                        }
                                                                    }
                                                                    ex7.f(h7bVar42.a).k(226, new Object[0]);
                                                                    return;
                                                                case 1:
                                                                    int i8 = fk0Var2.a;
                                                                    if (i8 != 0) {
                                                                        h7b.c("BILLING_".concat(ck0.i(i8)));
                                                                        return;
                                                                    }
                                                                    if (list2 != null) {
                                                                        for (int i9 = 0; i9 < list2.size(); i9++) {
                                                                            zy8 zy8Var2 = (zy8) list2.get(i9);
                                                                            int i10 = 0;
                                                                            while (true) {
                                                                                if (i10 < arrayList72.size()) {
                                                                                    if (((etc) arrayList72.get(i10)).store_product.equals(zy8Var2.c)) {
                                                                                        etcVar2 = (etc) arrayList72.get(i10);
                                                                                    } else {
                                                                                        i10++;
                                                                                    }
                                                                                } else {
                                                                                    etcVar2 = null;
                                                                                }
                                                                            }
                                                                            if (etcVar2 != null && (a2 = zy8Var2.a()) != null) {
                                                                                etcVar2.currency = a2.c;
                                                                                etcVar2.amount = (long) (Math.pow(10.0d, ck0.h().g(etcVar2.currency)) * (a2.b / 1000000.0d));
                                                                                etcVar2.loadingStorePrice = false;
                                                                            }
                                                                        }
                                                                    }
                                                                    if (h7bVar42.p != null) {
                                                                        for (int i11 = 0; i11 < h7bVar42.p.size(); i11++) {
                                                                            etc etcVar3 = (etc) h7bVar42.p.get(i11);
                                                                            if (etcVar3 != null && etcVar3.loadingStorePrice) {
                                                                                etcVar3.missingStorePrice = true;
                                                                            }
                                                                        }
                                                                    }
                                                                    ex7.f(h7bVar42.a).k(227, new Object[0]);
                                                                    return;
                                                                default:
                                                                    int i12 = fk0Var2.a;
                                                                    if (i12 != 0) {
                                                                        h7b.c("BILLING_".concat(ck0.i(i12)));
                                                                        return;
                                                                    }
                                                                    if (list2 != null) {
                                                                        int i13 = 0;
                                                                        while (i13 < list2.size()) {
                                                                            zy8 zy8Var3 = (zy8) list2.get(i13);
                                                                            int i14 = 0;
                                                                            while (true) {
                                                                                if (i14 < arrayList72.size()) {
                                                                                    if (((mtc) arrayList72.get(i14)).store_product.equals(zy8Var3.c)) {
                                                                                        mtcVar = (mtc) arrayList72.get(i14);
                                                                                    } else {
                                                                                        i14++;
                                                                                    }
                                                                                } else {
                                                                                    mtcVar = null;
                                                                                }
                                                                            }
                                                                            if (mtcVar != null && (a3 = zy8Var3.a()) != null) {
                                                                                mtcVar.currency = a3.c;
                                                                                d = d2;
                                                                                mtcVar.amount = (long) (Math.pow(10.0d, ck0.h().g(mtcVar.currency)) * (a3.b / d2));
                                                                                mtcVar.loadingStorePrice = false;
                                                                            } else {
                                                                                d = d2;
                                                                            }
                                                                            i13++;
                                                                            d2 = d;
                                                                        }
                                                                    }
                                                                    if (h7bVar42.j != null) {
                                                                        for (int i15 = 0; i15 < h7bVar42.j.size(); i15++) {
                                                                            mtc mtcVar2 = (mtc) h7bVar42.j.get(i15);
                                                                            if (mtcVar2 != null && mtcVar2.loadingStorePrice) {
                                                                                mtcVar2.missingStorePrice = true;
                                                                            }
                                                                        }
                                                                    }
                                                                    ex7.f(h7bVar42.a).k(225, new Object[0]);
                                                                    return;
                                                            }
                                                        }
                                                    });
                                                    return;
                                                default:
                                                    final h7b h7bVar5 = h7bVar2;
                                                    final ArrayList arrayList8 = arrayList4;
                                                    nm.h3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            dtc dtcVar;
                                                            wy8 a;
                                                            etc etcVar2;
                                                            wy8 a2;
                                                            mtc mtcVar;
                                                            double d;
                                                            wy8 a3;
                                                            byte b3 = r5;
                                                            double d2 = 1000000.0d;
                                                            ArrayList arrayList72 = arrayList8;
                                                            List list2 = list;
                                                            fk0 fk0Var2 = fk0Var;
                                                            h7b h7bVar42 = h7bVar5;
                                                            switch (b3) {
                                                                case 0:
                                                                    int i4 = fk0Var2.a;
                                                                    if (i4 != 0) {
                                                                        h7b.c("BILLING_".concat(ck0.i(i4)));
                                                                        return;
                                                                    }
                                                                    if (list2 != null) {
                                                                        for (int i5 = 0; i5 < list2.size(); i5++) {
                                                                            zy8 zy8Var = (zy8) list2.get(i5);
                                                                            int i6 = 0;
                                                                            while (true) {
                                                                                if (i6 < arrayList72.size()) {
                                                                                    if (((dtc) arrayList72.get(i6)).store_product.equals(zy8Var.c)) {
                                                                                        dtcVar = (dtc) arrayList72.get(i6);
                                                                                    } else {
                                                                                        i6++;
                                                                                    }
                                                                                } else {
                                                                                    dtcVar = null;
                                                                                }
                                                                            }
                                                                            if (dtcVar != null && (a = zy8Var.a()) != null) {
                                                                                dtcVar.currency = a.c;
                                                                                dtcVar.amount = (long) (Math.pow(10.0d, ck0.h().g(dtcVar.currency)) * (a.b / 1000000.0d));
                                                                                dtcVar.loadingStorePrice = false;
                                                                            }
                                                                        }
                                                                    }
                                                                    if (h7bVar42.m != null) {
                                                                        for (int i7 = 0; i7 < h7bVar42.m.size(); i7++) {
                                                                            dtc dtcVar2 = (dtc) h7bVar42.m.get(i7);
                                                                            if (dtcVar2 != null && dtcVar2.loadingStorePrice) {
                                                                                dtcVar2.missingStorePrice = true;
                                                                            }
                                                                        }
                                                                    }
                                                                    ex7.f(h7bVar42.a).k(226, new Object[0]);
                                                                    return;
                                                                case 1:
                                                                    int i8 = fk0Var2.a;
                                                                    if (i8 != 0) {
                                                                        h7b.c("BILLING_".concat(ck0.i(i8)));
                                                                        return;
                                                                    }
                                                                    if (list2 != null) {
                                                                        for (int i9 = 0; i9 < list2.size(); i9++) {
                                                                            zy8 zy8Var2 = (zy8) list2.get(i9);
                                                                            int i10 = 0;
                                                                            while (true) {
                                                                                if (i10 < arrayList72.size()) {
                                                                                    if (((etc) arrayList72.get(i10)).store_product.equals(zy8Var2.c)) {
                                                                                        etcVar2 = (etc) arrayList72.get(i10);
                                                                                    } else {
                                                                                        i10++;
                                                                                    }
                                                                                } else {
                                                                                    etcVar2 = null;
                                                                                }
                                                                            }
                                                                            if (etcVar2 != null && (a2 = zy8Var2.a()) != null) {
                                                                                etcVar2.currency = a2.c;
                                                                                etcVar2.amount = (long) (Math.pow(10.0d, ck0.h().g(etcVar2.currency)) * (a2.b / 1000000.0d));
                                                                                etcVar2.loadingStorePrice = false;
                                                                            }
                                                                        }
                                                                    }
                                                                    if (h7bVar42.p != null) {
                                                                        for (int i11 = 0; i11 < h7bVar42.p.size(); i11++) {
                                                                            etc etcVar3 = (etc) h7bVar42.p.get(i11);
                                                                            if (etcVar3 != null && etcVar3.loadingStorePrice) {
                                                                                etcVar3.missingStorePrice = true;
                                                                            }
                                                                        }
                                                                    }
                                                                    ex7.f(h7bVar42.a).k(227, new Object[0]);
                                                                    return;
                                                                default:
                                                                    int i12 = fk0Var2.a;
                                                                    if (i12 != 0) {
                                                                        h7b.c("BILLING_".concat(ck0.i(i12)));
                                                                        return;
                                                                    }
                                                                    if (list2 != null) {
                                                                        int i13 = 0;
                                                                        while (i13 < list2.size()) {
                                                                            zy8 zy8Var3 = (zy8) list2.get(i13);
                                                                            int i14 = 0;
                                                                            while (true) {
                                                                                if (i14 < arrayList72.size()) {
                                                                                    if (((mtc) arrayList72.get(i14)).store_product.equals(zy8Var3.c)) {
                                                                                        mtcVar = (mtc) arrayList72.get(i14);
                                                                                    } else {
                                                                                        i14++;
                                                                                    }
                                                                                } else {
                                                                                    mtcVar = null;
                                                                                }
                                                                            }
                                                                            if (mtcVar != null && (a3 = zy8Var3.a()) != null) {
                                                                                mtcVar.currency = a3.c;
                                                                                d = d2;
                                                                                mtcVar.amount = (long) (Math.pow(10.0d, ck0.h().g(mtcVar.currency)) * (a3.b / d2));
                                                                                mtcVar.loadingStorePrice = false;
                                                                            } else {
                                                                                d = d2;
                                                                            }
                                                                            i13++;
                                                                            d2 = d;
                                                                        }
                                                                    }
                                                                    if (h7bVar42.j != null) {
                                                                        for (int i15 = 0; i15 < h7bVar42.j.size(); i15++) {
                                                                            mtc mtcVar2 = (mtc) h7bVar42.j.get(i15);
                                                                            if (mtcVar2 != null && mtcVar2.loadingStorePrice) {
                                                                                mtcVar2.missingStorePrice = true;
                                                                            }
                                                                        }
                                                                    }
                                                                    ex7.f(h7bVar42.a).k(225, new Object[0]);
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
                                        obj4.a = ((dtc) arrayList4.get(i2)).store_product;
                                        arrayList7.add(obj4.a());
                                        i2++;
                                    }
                                    ck0.h().o(arrayList7, new bk0() {
                                        @Override
                                        public final void e(final fk0 fk0Var, final List list) {
                                            switch (r3) {
                                                case 0:
                                                    final h7b h7bVar3 = h7bVar2;
                                                    final ArrayList arrayList62 = arrayList4;
                                                    nm.h3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            dtc dtcVar;
                                                            wy8 a;
                                                            etc etcVar2;
                                                            wy8 a2;
                                                            mtc mtcVar;
                                                            double d;
                                                            wy8 a3;
                                                            byte b3 = r5;
                                                            double d2 = 1000000.0d;
                                                            ArrayList arrayList72 = arrayList62;
                                                            List list2 = list;
                                                            fk0 fk0Var2 = fk0Var;
                                                            h7b h7bVar42 = h7bVar3;
                                                            switch (b3) {
                                                                case 0:
                                                                    int i4 = fk0Var2.a;
                                                                    if (i4 != 0) {
                                                                        h7b.c("BILLING_".concat(ck0.i(i4)));
                                                                        return;
                                                                    }
                                                                    if (list2 != null) {
                                                                        for (int i5 = 0; i5 < list2.size(); i5++) {
                                                                            zy8 zy8Var = (zy8) list2.get(i5);
                                                                            int i6 = 0;
                                                                            while (true) {
                                                                                if (i6 < arrayList72.size()) {
                                                                                    if (((dtc) arrayList72.get(i6)).store_product.equals(zy8Var.c)) {
                                                                                        dtcVar = (dtc) arrayList72.get(i6);
                                                                                    } else {
                                                                                        i6++;
                                                                                    }
                                                                                } else {
                                                                                    dtcVar = null;
                                                                                }
                                                                            }
                                                                            if (dtcVar != null && (a = zy8Var.a()) != null) {
                                                                                dtcVar.currency = a.c;
                                                                                dtcVar.amount = (long) (Math.pow(10.0d, ck0.h().g(dtcVar.currency)) * (a.b / 1000000.0d));
                                                                                dtcVar.loadingStorePrice = false;
                                                                            }
                                                                        }
                                                                    }
                                                                    if (h7bVar42.m != null) {
                                                                        for (int i7 = 0; i7 < h7bVar42.m.size(); i7++) {
                                                                            dtc dtcVar2 = (dtc) h7bVar42.m.get(i7);
                                                                            if (dtcVar2 != null && dtcVar2.loadingStorePrice) {
                                                                                dtcVar2.missingStorePrice = true;
                                                                            }
                                                                        }
                                                                    }
                                                                    ex7.f(h7bVar42.a).k(226, new Object[0]);
                                                                    return;
                                                                case 1:
                                                                    int i8 = fk0Var2.a;
                                                                    if (i8 != 0) {
                                                                        h7b.c("BILLING_".concat(ck0.i(i8)));
                                                                        return;
                                                                    }
                                                                    if (list2 != null) {
                                                                        for (int i9 = 0; i9 < list2.size(); i9++) {
                                                                            zy8 zy8Var2 = (zy8) list2.get(i9);
                                                                            int i10 = 0;
                                                                            while (true) {
                                                                                if (i10 < arrayList72.size()) {
                                                                                    if (((etc) arrayList72.get(i10)).store_product.equals(zy8Var2.c)) {
                                                                                        etcVar2 = (etc) arrayList72.get(i10);
                                                                                    } else {
                                                                                        i10++;
                                                                                    }
                                                                                } else {
                                                                                    etcVar2 = null;
                                                                                }
                                                                            }
                                                                            if (etcVar2 != null && (a2 = zy8Var2.a()) != null) {
                                                                                etcVar2.currency = a2.c;
                                                                                etcVar2.amount = (long) (Math.pow(10.0d, ck0.h().g(etcVar2.currency)) * (a2.b / 1000000.0d));
                                                                                etcVar2.loadingStorePrice = false;
                                                                            }
                                                                        }
                                                                    }
                                                                    if (h7bVar42.p != null) {
                                                                        for (int i11 = 0; i11 < h7bVar42.p.size(); i11++) {
                                                                            etc etcVar3 = (etc) h7bVar42.p.get(i11);
                                                                            if (etcVar3 != null && etcVar3.loadingStorePrice) {
                                                                                etcVar3.missingStorePrice = true;
                                                                            }
                                                                        }
                                                                    }
                                                                    ex7.f(h7bVar42.a).k(227, new Object[0]);
                                                                    return;
                                                                default:
                                                                    int i12 = fk0Var2.a;
                                                                    if (i12 != 0) {
                                                                        h7b.c("BILLING_".concat(ck0.i(i12)));
                                                                        return;
                                                                    }
                                                                    if (list2 != null) {
                                                                        int i13 = 0;
                                                                        while (i13 < list2.size()) {
                                                                            zy8 zy8Var3 = (zy8) list2.get(i13);
                                                                            int i14 = 0;
                                                                            while (true) {
                                                                                if (i14 < arrayList72.size()) {
                                                                                    if (((mtc) arrayList72.get(i14)).store_product.equals(zy8Var3.c)) {
                                                                                        mtcVar = (mtc) arrayList72.get(i14);
                                                                                    } else {
                                                                                        i14++;
                                                                                    }
                                                                                } else {
                                                                                    mtcVar = null;
                                                                                }
                                                                            }
                                                                            if (mtcVar != null && (a3 = zy8Var3.a()) != null) {
                                                                                mtcVar.currency = a3.c;
                                                                                d = d2;
                                                                                mtcVar.amount = (long) (Math.pow(10.0d, ck0.h().g(mtcVar.currency)) * (a3.b / d2));
                                                                                mtcVar.loadingStorePrice = false;
                                                                            } else {
                                                                                d = d2;
                                                                            }
                                                                            i13++;
                                                                            d2 = d;
                                                                        }
                                                                    }
                                                                    if (h7bVar42.j != null) {
                                                                        for (int i15 = 0; i15 < h7bVar42.j.size(); i15++) {
                                                                            mtc mtcVar2 = (mtc) h7bVar42.j.get(i15);
                                                                            if (mtcVar2 != null && mtcVar2.loadingStorePrice) {
                                                                                mtcVar2.missingStorePrice = true;
                                                                            }
                                                                        }
                                                                    }
                                                                    ex7.f(h7bVar42.a).k(225, new Object[0]);
                                                                    return;
                                                            }
                                                        }
                                                    });
                                                    return;
                                                case 1:
                                                    final h7b h7bVar4 = h7bVar2;
                                                    final ArrayList arrayList72 = arrayList4;
                                                    nm.h3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            dtc dtcVar;
                                                            wy8 a;
                                                            etc etcVar2;
                                                            wy8 a2;
                                                            mtc mtcVar;
                                                            double d;
                                                            wy8 a3;
                                                            byte b3 = r5;
                                                            double d2 = 1000000.0d;
                                                            ArrayList arrayList722 = arrayList72;
                                                            List list2 = list;
                                                            fk0 fk0Var2 = fk0Var;
                                                            h7b h7bVar42 = h7bVar4;
                                                            switch (b3) {
                                                                case 0:
                                                                    int i4 = fk0Var2.a;
                                                                    if (i4 != 0) {
                                                                        h7b.c("BILLING_".concat(ck0.i(i4)));
                                                                        return;
                                                                    }
                                                                    if (list2 != null) {
                                                                        for (int i5 = 0; i5 < list2.size(); i5++) {
                                                                            zy8 zy8Var = (zy8) list2.get(i5);
                                                                            int i6 = 0;
                                                                            while (true) {
                                                                                if (i6 < arrayList722.size()) {
                                                                                    if (((dtc) arrayList722.get(i6)).store_product.equals(zy8Var.c)) {
                                                                                        dtcVar = (dtc) arrayList722.get(i6);
                                                                                    } else {
                                                                                        i6++;
                                                                                    }
                                                                                } else {
                                                                                    dtcVar = null;
                                                                                }
                                                                            }
                                                                            if (dtcVar != null && (a = zy8Var.a()) != null) {
                                                                                dtcVar.currency = a.c;
                                                                                dtcVar.amount = (long) (Math.pow(10.0d, ck0.h().g(dtcVar.currency)) * (a.b / 1000000.0d));
                                                                                dtcVar.loadingStorePrice = false;
                                                                            }
                                                                        }
                                                                    }
                                                                    if (h7bVar42.m != null) {
                                                                        for (int i7 = 0; i7 < h7bVar42.m.size(); i7++) {
                                                                            dtc dtcVar2 = (dtc) h7bVar42.m.get(i7);
                                                                            if (dtcVar2 != null && dtcVar2.loadingStorePrice) {
                                                                                dtcVar2.missingStorePrice = true;
                                                                            }
                                                                        }
                                                                    }
                                                                    ex7.f(h7bVar42.a).k(226, new Object[0]);
                                                                    return;
                                                                case 1:
                                                                    int i8 = fk0Var2.a;
                                                                    if (i8 != 0) {
                                                                        h7b.c("BILLING_".concat(ck0.i(i8)));
                                                                        return;
                                                                    }
                                                                    if (list2 != null) {
                                                                        for (int i9 = 0; i9 < list2.size(); i9++) {
                                                                            zy8 zy8Var2 = (zy8) list2.get(i9);
                                                                            int i10 = 0;
                                                                            while (true) {
                                                                                if (i10 < arrayList722.size()) {
                                                                                    if (((etc) arrayList722.get(i10)).store_product.equals(zy8Var2.c)) {
                                                                                        etcVar2 = (etc) arrayList722.get(i10);
                                                                                    } else {
                                                                                        i10++;
                                                                                    }
                                                                                } else {
                                                                                    etcVar2 = null;
                                                                                }
                                                                            }
                                                                            if (etcVar2 != null && (a2 = zy8Var2.a()) != null) {
                                                                                etcVar2.currency = a2.c;
                                                                                etcVar2.amount = (long) (Math.pow(10.0d, ck0.h().g(etcVar2.currency)) * (a2.b / 1000000.0d));
                                                                                etcVar2.loadingStorePrice = false;
                                                                            }
                                                                        }
                                                                    }
                                                                    if (h7bVar42.p != null) {
                                                                        for (int i11 = 0; i11 < h7bVar42.p.size(); i11++) {
                                                                            etc etcVar3 = (etc) h7bVar42.p.get(i11);
                                                                            if (etcVar3 != null && etcVar3.loadingStorePrice) {
                                                                                etcVar3.missingStorePrice = true;
                                                                            }
                                                                        }
                                                                    }
                                                                    ex7.f(h7bVar42.a).k(227, new Object[0]);
                                                                    return;
                                                                default:
                                                                    int i12 = fk0Var2.a;
                                                                    if (i12 != 0) {
                                                                        h7b.c("BILLING_".concat(ck0.i(i12)));
                                                                        return;
                                                                    }
                                                                    if (list2 != null) {
                                                                        int i13 = 0;
                                                                        while (i13 < list2.size()) {
                                                                            zy8 zy8Var3 = (zy8) list2.get(i13);
                                                                            int i14 = 0;
                                                                            while (true) {
                                                                                if (i14 < arrayList722.size()) {
                                                                                    if (((mtc) arrayList722.get(i14)).store_product.equals(zy8Var3.c)) {
                                                                                        mtcVar = (mtc) arrayList722.get(i14);
                                                                                    } else {
                                                                                        i14++;
                                                                                    }
                                                                                } else {
                                                                                    mtcVar = null;
                                                                                }
                                                                            }
                                                                            if (mtcVar != null && (a3 = zy8Var3.a()) != null) {
                                                                                mtcVar.currency = a3.c;
                                                                                d = d2;
                                                                                mtcVar.amount = (long) (Math.pow(10.0d, ck0.h().g(mtcVar.currency)) * (a3.b / d2));
                                                                                mtcVar.loadingStorePrice = false;
                                                                            } else {
                                                                                d = d2;
                                                                            }
                                                                            i13++;
                                                                            d2 = d;
                                                                        }
                                                                    }
                                                                    if (h7bVar42.j != null) {
                                                                        for (int i15 = 0; i15 < h7bVar42.j.size(); i15++) {
                                                                            mtc mtcVar2 = (mtc) h7bVar42.j.get(i15);
                                                                            if (mtcVar2 != null && mtcVar2.loadingStorePrice) {
                                                                                mtcVar2.missingStorePrice = true;
                                                                            }
                                                                        }
                                                                    }
                                                                    ex7.f(h7bVar42.a).k(225, new Object[0]);
                                                                    return;
                                                            }
                                                        }
                                                    });
                                                    return;
                                                default:
                                                    final h7b h7bVar5 = h7bVar2;
                                                    final ArrayList arrayList8 = arrayList4;
                                                    nm.h3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            dtc dtcVar;
                                                            wy8 a;
                                                            etc etcVar2;
                                                            wy8 a2;
                                                            mtc mtcVar;
                                                            double d;
                                                            wy8 a3;
                                                            byte b3 = r5;
                                                            double d2 = 1000000.0d;
                                                            ArrayList arrayList722 = arrayList8;
                                                            List list2 = list;
                                                            fk0 fk0Var2 = fk0Var;
                                                            h7b h7bVar42 = h7bVar5;
                                                            switch (b3) {
                                                                case 0:
                                                                    int i4 = fk0Var2.a;
                                                                    if (i4 != 0) {
                                                                        h7b.c("BILLING_".concat(ck0.i(i4)));
                                                                        return;
                                                                    }
                                                                    if (list2 != null) {
                                                                        for (int i5 = 0; i5 < list2.size(); i5++) {
                                                                            zy8 zy8Var = (zy8) list2.get(i5);
                                                                            int i6 = 0;
                                                                            while (true) {
                                                                                if (i6 < arrayList722.size()) {
                                                                                    if (((dtc) arrayList722.get(i6)).store_product.equals(zy8Var.c)) {
                                                                                        dtcVar = (dtc) arrayList722.get(i6);
                                                                                    } else {
                                                                                        i6++;
                                                                                    }
                                                                                } else {
                                                                                    dtcVar = null;
                                                                                }
                                                                            }
                                                                            if (dtcVar != null && (a = zy8Var.a()) != null) {
                                                                                dtcVar.currency = a.c;
                                                                                dtcVar.amount = (long) (Math.pow(10.0d, ck0.h().g(dtcVar.currency)) * (a.b / 1000000.0d));
                                                                                dtcVar.loadingStorePrice = false;
                                                                            }
                                                                        }
                                                                    }
                                                                    if (h7bVar42.m != null) {
                                                                        for (int i7 = 0; i7 < h7bVar42.m.size(); i7++) {
                                                                            dtc dtcVar2 = (dtc) h7bVar42.m.get(i7);
                                                                            if (dtcVar2 != null && dtcVar2.loadingStorePrice) {
                                                                                dtcVar2.missingStorePrice = true;
                                                                            }
                                                                        }
                                                                    }
                                                                    ex7.f(h7bVar42.a).k(226, new Object[0]);
                                                                    return;
                                                                case 1:
                                                                    int i8 = fk0Var2.a;
                                                                    if (i8 != 0) {
                                                                        h7b.c("BILLING_".concat(ck0.i(i8)));
                                                                        return;
                                                                    }
                                                                    if (list2 != null) {
                                                                        for (int i9 = 0; i9 < list2.size(); i9++) {
                                                                            zy8 zy8Var2 = (zy8) list2.get(i9);
                                                                            int i10 = 0;
                                                                            while (true) {
                                                                                if (i10 < arrayList722.size()) {
                                                                                    if (((etc) arrayList722.get(i10)).store_product.equals(zy8Var2.c)) {
                                                                                        etcVar2 = (etc) arrayList722.get(i10);
                                                                                    } else {
                                                                                        i10++;
                                                                                    }
                                                                                } else {
                                                                                    etcVar2 = null;
                                                                                }
                                                                            }
                                                                            if (etcVar2 != null && (a2 = zy8Var2.a()) != null) {
                                                                                etcVar2.currency = a2.c;
                                                                                etcVar2.amount = (long) (Math.pow(10.0d, ck0.h().g(etcVar2.currency)) * (a2.b / 1000000.0d));
                                                                                etcVar2.loadingStorePrice = false;
                                                                            }
                                                                        }
                                                                    }
                                                                    if (h7bVar42.p != null) {
                                                                        for (int i11 = 0; i11 < h7bVar42.p.size(); i11++) {
                                                                            etc etcVar3 = (etc) h7bVar42.p.get(i11);
                                                                            if (etcVar3 != null && etcVar3.loadingStorePrice) {
                                                                                etcVar3.missingStorePrice = true;
                                                                            }
                                                                        }
                                                                    }
                                                                    ex7.f(h7bVar42.a).k(227, new Object[0]);
                                                                    return;
                                                                default:
                                                                    int i12 = fk0Var2.a;
                                                                    if (i12 != 0) {
                                                                        h7b.c("BILLING_".concat(ck0.i(i12)));
                                                                        return;
                                                                    }
                                                                    if (list2 != null) {
                                                                        int i13 = 0;
                                                                        while (i13 < list2.size()) {
                                                                            zy8 zy8Var3 = (zy8) list2.get(i13);
                                                                            int i14 = 0;
                                                                            while (true) {
                                                                                if (i14 < arrayList722.size()) {
                                                                                    if (((mtc) arrayList722.get(i14)).store_product.equals(zy8Var3.c)) {
                                                                                        mtcVar = (mtc) arrayList722.get(i14);
                                                                                    } else {
                                                                                        i14++;
                                                                                    }
                                                                                } else {
                                                                                    mtcVar = null;
                                                                                }
                                                                            }
                                                                            if (mtcVar != null && (a3 = zy8Var3.a()) != null) {
                                                                                mtcVar.currency = a3.c;
                                                                                d = d2;
                                                                                mtcVar.amount = (long) (Math.pow(10.0d, ck0.h().g(mtcVar.currency)) * (a3.b / d2));
                                                                                mtcVar.loadingStorePrice = false;
                                                                            } else {
                                                                                d = d2;
                                                                            }
                                                                            i13++;
                                                                            d2 = d;
                                                                        }
                                                                    }
                                                                    if (h7bVar42.j != null) {
                                                                        for (int i15 = 0; i15 < h7bVar42.j.size(); i15++) {
                                                                            mtc mtcVar2 = (mtc) h7bVar42.j.get(i15);
                                                                            if (mtcVar2 != null && mtcVar2.loadingStorePrice) {
                                                                                mtcVar2.missingStorePrice = true;
                                                                            }
                                                                        }
                                                                    }
                                                                    ex7.f(h7bVar42.a).k(225, new Object[0]);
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
                int i2 = h7bVar.a;
                h7bVar.x = false;
                if (tLObject instanceof ajd) {
                    ajd ajdVar = (ajd) tLObject;
                    mk7.w1(i2).o4(ajdVar.users, false);
                    mk7.w1(i2).h4(ajdVar.chats, false);
                    h7bVar.v.addAll(ajdVar.subscriptions);
                    if ((ajdVar.flags & 4) != 0) {
                        z = false;
                    }
                    h7bVar.y = z;
                    h7bVar.w = ajdVar.subscriptions_next_offset;
                    h7bVar.j0(ajdVar.balance);
                    ex7.f(i2).k(230, new Object[0]);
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
                        if (obj2 instanceof mtc) {
                            mtc mtcVar = (mtc) obj2;
                            arrayList4.add(mtcVar);
                            if (mtcVar.store_product != null && !z21.b()) {
                                arrayList5.add(mtcVar);
                                mtcVar.loadingStorePrice = true;
                            }
                        }
                    }
                    h7bVar.i = true;
                }
                h7bVar.j = arrayList4;
                h7bVar.h = false;
                ex7.f(h7bVar.a).k(225, new Object[0]);
                if (!arrayList5.isEmpty()) {
                    Runnable runnable2 = new Runnable() {
                        @Override
                        public final void run() {
                            byte b2 = r3;
                            final ArrayList arrayList42 = arrayList5;
                            final h7b h7bVar2 = h7bVar;
                            int i22 = 0;
                            switch (b2) {
                                case 0:
                                    ArrayList arrayList52 = new ArrayList();
                                    for (int i32 = 0; i32 < arrayList42.size(); i32++) {
                                        ?? obj22 = new Object();
                                        obj22.b = "inapp";
                                        obj22.a = ((etc) arrayList42.get(i32)).store_product;
                                        arrayList52.add(obj22.a());
                                    }
                                    ck0.h().o(arrayList52, new bk0() {
                                        @Override
                                        public final void e(final fk0 fk0Var, final List list) {
                                            switch (r3) {
                                                case 0:
                                                    final h7b h7bVar3 = h7bVar2;
                                                    final ArrayList arrayList62 = arrayList42;
                                                    nm.h3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            dtc dtcVar;
                                                            wy8 a;
                                                            etc etcVar2;
                                                            wy8 a2;
                                                            mtc mtcVar2;
                                                            double d;
                                                            wy8 a3;
                                                            byte b3 = r5;
                                                            double d2 = 1000000.0d;
                                                            ArrayList arrayList722 = arrayList62;
                                                            List list2 = list;
                                                            fk0 fk0Var2 = fk0Var;
                                                            h7b h7bVar42 = h7bVar3;
                                                            switch (b3) {
                                                                case 0:
                                                                    int i4 = fk0Var2.a;
                                                                    if (i4 != 0) {
                                                                        h7b.c("BILLING_".concat(ck0.i(i4)));
                                                                        return;
                                                                    }
                                                                    if (list2 != null) {
                                                                        for (int i5 = 0; i5 < list2.size(); i5++) {
                                                                            zy8 zy8Var = (zy8) list2.get(i5);
                                                                            int i6 = 0;
                                                                            while (true) {
                                                                                if (i6 < arrayList722.size()) {
                                                                                    if (((dtc) arrayList722.get(i6)).store_product.equals(zy8Var.c)) {
                                                                                        dtcVar = (dtc) arrayList722.get(i6);
                                                                                    } else {
                                                                                        i6++;
                                                                                    }
                                                                                } else {
                                                                                    dtcVar = null;
                                                                                }
                                                                            }
                                                                            if (dtcVar != null && (a = zy8Var.a()) != null) {
                                                                                dtcVar.currency = a.c;
                                                                                dtcVar.amount = (long) (Math.pow(10.0d, ck0.h().g(dtcVar.currency)) * (a.b / 1000000.0d));
                                                                                dtcVar.loadingStorePrice = false;
                                                                            }
                                                                        }
                                                                    }
                                                                    if (h7bVar42.m != null) {
                                                                        for (int i7 = 0; i7 < h7bVar42.m.size(); i7++) {
                                                                            dtc dtcVar2 = (dtc) h7bVar42.m.get(i7);
                                                                            if (dtcVar2 != null && dtcVar2.loadingStorePrice) {
                                                                                dtcVar2.missingStorePrice = true;
                                                                            }
                                                                        }
                                                                    }
                                                                    ex7.f(h7bVar42.a).k(226, new Object[0]);
                                                                    return;
                                                                case 1:
                                                                    int i8 = fk0Var2.a;
                                                                    if (i8 != 0) {
                                                                        h7b.c("BILLING_".concat(ck0.i(i8)));
                                                                        return;
                                                                    }
                                                                    if (list2 != null) {
                                                                        for (int i9 = 0; i9 < list2.size(); i9++) {
                                                                            zy8 zy8Var2 = (zy8) list2.get(i9);
                                                                            int i10 = 0;
                                                                            while (true) {
                                                                                if (i10 < arrayList722.size()) {
                                                                                    if (((etc) arrayList722.get(i10)).store_product.equals(zy8Var2.c)) {
                                                                                        etcVar2 = (etc) arrayList722.get(i10);
                                                                                    } else {
                                                                                        i10++;
                                                                                    }
                                                                                } else {
                                                                                    etcVar2 = null;
                                                                                }
                                                                            }
                                                                            if (etcVar2 != null && (a2 = zy8Var2.a()) != null) {
                                                                                etcVar2.currency = a2.c;
                                                                                etcVar2.amount = (long) (Math.pow(10.0d, ck0.h().g(etcVar2.currency)) * (a2.b / 1000000.0d));
                                                                                etcVar2.loadingStorePrice = false;
                                                                            }
                                                                        }
                                                                    }
                                                                    if (h7bVar42.p != null) {
                                                                        for (int i11 = 0; i11 < h7bVar42.p.size(); i11++) {
                                                                            etc etcVar3 = (etc) h7bVar42.p.get(i11);
                                                                            if (etcVar3 != null && etcVar3.loadingStorePrice) {
                                                                                etcVar3.missingStorePrice = true;
                                                                            }
                                                                        }
                                                                    }
                                                                    ex7.f(h7bVar42.a).k(227, new Object[0]);
                                                                    return;
                                                                default:
                                                                    int i12 = fk0Var2.a;
                                                                    if (i12 != 0) {
                                                                        h7b.c("BILLING_".concat(ck0.i(i12)));
                                                                        return;
                                                                    }
                                                                    if (list2 != null) {
                                                                        int i13 = 0;
                                                                        while (i13 < list2.size()) {
                                                                            zy8 zy8Var3 = (zy8) list2.get(i13);
                                                                            int i14 = 0;
                                                                            while (true) {
                                                                                if (i14 < arrayList722.size()) {
                                                                                    if (((mtc) arrayList722.get(i14)).store_product.equals(zy8Var3.c)) {
                                                                                        mtcVar2 = (mtc) arrayList722.get(i14);
                                                                                    } else {
                                                                                        i14++;
                                                                                    }
                                                                                } else {
                                                                                    mtcVar2 = null;
                                                                                }
                                                                            }
                                                                            if (mtcVar2 != null && (a3 = zy8Var3.a()) != null) {
                                                                                mtcVar2.currency = a3.c;
                                                                                d = d2;
                                                                                mtcVar2.amount = (long) (Math.pow(10.0d, ck0.h().g(mtcVar2.currency)) * (a3.b / d2));
                                                                                mtcVar2.loadingStorePrice = false;
                                                                            } else {
                                                                                d = d2;
                                                                            }
                                                                            i13++;
                                                                            d2 = d;
                                                                        }
                                                                    }
                                                                    if (h7bVar42.j != null) {
                                                                        for (int i15 = 0; i15 < h7bVar42.j.size(); i15++) {
                                                                            mtc mtcVar22 = (mtc) h7bVar42.j.get(i15);
                                                                            if (mtcVar22 != null && mtcVar22.loadingStorePrice) {
                                                                                mtcVar22.missingStorePrice = true;
                                                                            }
                                                                        }
                                                                    }
                                                                    ex7.f(h7bVar42.a).k(225, new Object[0]);
                                                                    return;
                                                            }
                                                        }
                                                    });
                                                    return;
                                                case 1:
                                                    final h7b h7bVar4 = h7bVar2;
                                                    final ArrayList arrayList72 = arrayList42;
                                                    nm.h3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            dtc dtcVar;
                                                            wy8 a;
                                                            etc etcVar2;
                                                            wy8 a2;
                                                            mtc mtcVar2;
                                                            double d;
                                                            wy8 a3;
                                                            byte b3 = r5;
                                                            double d2 = 1000000.0d;
                                                            ArrayList arrayList722 = arrayList72;
                                                            List list2 = list;
                                                            fk0 fk0Var2 = fk0Var;
                                                            h7b h7bVar42 = h7bVar4;
                                                            switch (b3) {
                                                                case 0:
                                                                    int i4 = fk0Var2.a;
                                                                    if (i4 != 0) {
                                                                        h7b.c("BILLING_".concat(ck0.i(i4)));
                                                                        return;
                                                                    }
                                                                    if (list2 != null) {
                                                                        for (int i5 = 0; i5 < list2.size(); i5++) {
                                                                            zy8 zy8Var = (zy8) list2.get(i5);
                                                                            int i6 = 0;
                                                                            while (true) {
                                                                                if (i6 < arrayList722.size()) {
                                                                                    if (((dtc) arrayList722.get(i6)).store_product.equals(zy8Var.c)) {
                                                                                        dtcVar = (dtc) arrayList722.get(i6);
                                                                                    } else {
                                                                                        i6++;
                                                                                    }
                                                                                } else {
                                                                                    dtcVar = null;
                                                                                }
                                                                            }
                                                                            if (dtcVar != null && (a = zy8Var.a()) != null) {
                                                                                dtcVar.currency = a.c;
                                                                                dtcVar.amount = (long) (Math.pow(10.0d, ck0.h().g(dtcVar.currency)) * (a.b / 1000000.0d));
                                                                                dtcVar.loadingStorePrice = false;
                                                                            }
                                                                        }
                                                                    }
                                                                    if (h7bVar42.m != null) {
                                                                        for (int i7 = 0; i7 < h7bVar42.m.size(); i7++) {
                                                                            dtc dtcVar2 = (dtc) h7bVar42.m.get(i7);
                                                                            if (dtcVar2 != null && dtcVar2.loadingStorePrice) {
                                                                                dtcVar2.missingStorePrice = true;
                                                                            }
                                                                        }
                                                                    }
                                                                    ex7.f(h7bVar42.a).k(226, new Object[0]);
                                                                    return;
                                                                case 1:
                                                                    int i8 = fk0Var2.a;
                                                                    if (i8 != 0) {
                                                                        h7b.c("BILLING_".concat(ck0.i(i8)));
                                                                        return;
                                                                    }
                                                                    if (list2 != null) {
                                                                        for (int i9 = 0; i9 < list2.size(); i9++) {
                                                                            zy8 zy8Var2 = (zy8) list2.get(i9);
                                                                            int i10 = 0;
                                                                            while (true) {
                                                                                if (i10 < arrayList722.size()) {
                                                                                    if (((etc) arrayList722.get(i10)).store_product.equals(zy8Var2.c)) {
                                                                                        etcVar2 = (etc) arrayList722.get(i10);
                                                                                    } else {
                                                                                        i10++;
                                                                                    }
                                                                                } else {
                                                                                    etcVar2 = null;
                                                                                }
                                                                            }
                                                                            if (etcVar2 != null && (a2 = zy8Var2.a()) != null) {
                                                                                etcVar2.currency = a2.c;
                                                                                etcVar2.amount = (long) (Math.pow(10.0d, ck0.h().g(etcVar2.currency)) * (a2.b / 1000000.0d));
                                                                                etcVar2.loadingStorePrice = false;
                                                                            }
                                                                        }
                                                                    }
                                                                    if (h7bVar42.p != null) {
                                                                        for (int i11 = 0; i11 < h7bVar42.p.size(); i11++) {
                                                                            etc etcVar3 = (etc) h7bVar42.p.get(i11);
                                                                            if (etcVar3 != null && etcVar3.loadingStorePrice) {
                                                                                etcVar3.missingStorePrice = true;
                                                                            }
                                                                        }
                                                                    }
                                                                    ex7.f(h7bVar42.a).k(227, new Object[0]);
                                                                    return;
                                                                default:
                                                                    int i12 = fk0Var2.a;
                                                                    if (i12 != 0) {
                                                                        h7b.c("BILLING_".concat(ck0.i(i12)));
                                                                        return;
                                                                    }
                                                                    if (list2 != null) {
                                                                        int i13 = 0;
                                                                        while (i13 < list2.size()) {
                                                                            zy8 zy8Var3 = (zy8) list2.get(i13);
                                                                            int i14 = 0;
                                                                            while (true) {
                                                                                if (i14 < arrayList722.size()) {
                                                                                    if (((mtc) arrayList722.get(i14)).store_product.equals(zy8Var3.c)) {
                                                                                        mtcVar2 = (mtc) arrayList722.get(i14);
                                                                                    } else {
                                                                                        i14++;
                                                                                    }
                                                                                } else {
                                                                                    mtcVar2 = null;
                                                                                }
                                                                            }
                                                                            if (mtcVar2 != null && (a3 = zy8Var3.a()) != null) {
                                                                                mtcVar2.currency = a3.c;
                                                                                d = d2;
                                                                                mtcVar2.amount = (long) (Math.pow(10.0d, ck0.h().g(mtcVar2.currency)) * (a3.b / d2));
                                                                                mtcVar2.loadingStorePrice = false;
                                                                            } else {
                                                                                d = d2;
                                                                            }
                                                                            i13++;
                                                                            d2 = d;
                                                                        }
                                                                    }
                                                                    if (h7bVar42.j != null) {
                                                                        for (int i15 = 0; i15 < h7bVar42.j.size(); i15++) {
                                                                            mtc mtcVar22 = (mtc) h7bVar42.j.get(i15);
                                                                            if (mtcVar22 != null && mtcVar22.loadingStorePrice) {
                                                                                mtcVar22.missingStorePrice = true;
                                                                            }
                                                                        }
                                                                    }
                                                                    ex7.f(h7bVar42.a).k(225, new Object[0]);
                                                                    return;
                                                            }
                                                        }
                                                    });
                                                    return;
                                                default:
                                                    final h7b h7bVar5 = h7bVar2;
                                                    final ArrayList arrayList8 = arrayList42;
                                                    nm.h3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            dtc dtcVar;
                                                            wy8 a;
                                                            etc etcVar2;
                                                            wy8 a2;
                                                            mtc mtcVar2;
                                                            double d;
                                                            wy8 a3;
                                                            byte b3 = r5;
                                                            double d2 = 1000000.0d;
                                                            ArrayList arrayList722 = arrayList8;
                                                            List list2 = list;
                                                            fk0 fk0Var2 = fk0Var;
                                                            h7b h7bVar42 = h7bVar5;
                                                            switch (b3) {
                                                                case 0:
                                                                    int i4 = fk0Var2.a;
                                                                    if (i4 != 0) {
                                                                        h7b.c("BILLING_".concat(ck0.i(i4)));
                                                                        return;
                                                                    }
                                                                    if (list2 != null) {
                                                                        for (int i5 = 0; i5 < list2.size(); i5++) {
                                                                            zy8 zy8Var = (zy8) list2.get(i5);
                                                                            int i6 = 0;
                                                                            while (true) {
                                                                                if (i6 < arrayList722.size()) {
                                                                                    if (((dtc) arrayList722.get(i6)).store_product.equals(zy8Var.c)) {
                                                                                        dtcVar = (dtc) arrayList722.get(i6);
                                                                                    } else {
                                                                                        i6++;
                                                                                    }
                                                                                } else {
                                                                                    dtcVar = null;
                                                                                }
                                                                            }
                                                                            if (dtcVar != null && (a = zy8Var.a()) != null) {
                                                                                dtcVar.currency = a.c;
                                                                                dtcVar.amount = (long) (Math.pow(10.0d, ck0.h().g(dtcVar.currency)) * (a.b / 1000000.0d));
                                                                                dtcVar.loadingStorePrice = false;
                                                                            }
                                                                        }
                                                                    }
                                                                    if (h7bVar42.m != null) {
                                                                        for (int i7 = 0; i7 < h7bVar42.m.size(); i7++) {
                                                                            dtc dtcVar2 = (dtc) h7bVar42.m.get(i7);
                                                                            if (dtcVar2 != null && dtcVar2.loadingStorePrice) {
                                                                                dtcVar2.missingStorePrice = true;
                                                                            }
                                                                        }
                                                                    }
                                                                    ex7.f(h7bVar42.a).k(226, new Object[0]);
                                                                    return;
                                                                case 1:
                                                                    int i8 = fk0Var2.a;
                                                                    if (i8 != 0) {
                                                                        h7b.c("BILLING_".concat(ck0.i(i8)));
                                                                        return;
                                                                    }
                                                                    if (list2 != null) {
                                                                        for (int i9 = 0; i9 < list2.size(); i9++) {
                                                                            zy8 zy8Var2 = (zy8) list2.get(i9);
                                                                            int i10 = 0;
                                                                            while (true) {
                                                                                if (i10 < arrayList722.size()) {
                                                                                    if (((etc) arrayList722.get(i10)).store_product.equals(zy8Var2.c)) {
                                                                                        etcVar2 = (etc) arrayList722.get(i10);
                                                                                    } else {
                                                                                        i10++;
                                                                                    }
                                                                                } else {
                                                                                    etcVar2 = null;
                                                                                }
                                                                            }
                                                                            if (etcVar2 != null && (a2 = zy8Var2.a()) != null) {
                                                                                etcVar2.currency = a2.c;
                                                                                etcVar2.amount = (long) (Math.pow(10.0d, ck0.h().g(etcVar2.currency)) * (a2.b / 1000000.0d));
                                                                                etcVar2.loadingStorePrice = false;
                                                                            }
                                                                        }
                                                                    }
                                                                    if (h7bVar42.p != null) {
                                                                        for (int i11 = 0; i11 < h7bVar42.p.size(); i11++) {
                                                                            etc etcVar3 = (etc) h7bVar42.p.get(i11);
                                                                            if (etcVar3 != null && etcVar3.loadingStorePrice) {
                                                                                etcVar3.missingStorePrice = true;
                                                                            }
                                                                        }
                                                                    }
                                                                    ex7.f(h7bVar42.a).k(227, new Object[0]);
                                                                    return;
                                                                default:
                                                                    int i12 = fk0Var2.a;
                                                                    if (i12 != 0) {
                                                                        h7b.c("BILLING_".concat(ck0.i(i12)));
                                                                        return;
                                                                    }
                                                                    if (list2 != null) {
                                                                        int i13 = 0;
                                                                        while (i13 < list2.size()) {
                                                                            zy8 zy8Var3 = (zy8) list2.get(i13);
                                                                            int i14 = 0;
                                                                            while (true) {
                                                                                if (i14 < arrayList722.size()) {
                                                                                    if (((mtc) arrayList722.get(i14)).store_product.equals(zy8Var3.c)) {
                                                                                        mtcVar2 = (mtc) arrayList722.get(i14);
                                                                                    } else {
                                                                                        i14++;
                                                                                    }
                                                                                } else {
                                                                                    mtcVar2 = null;
                                                                                }
                                                                            }
                                                                            if (mtcVar2 != null && (a3 = zy8Var3.a()) != null) {
                                                                                mtcVar2.currency = a3.c;
                                                                                d = d2;
                                                                                mtcVar2.amount = (long) (Math.pow(10.0d, ck0.h().g(mtcVar2.currency)) * (a3.b / d2));
                                                                                mtcVar2.loadingStorePrice = false;
                                                                            } else {
                                                                                d = d2;
                                                                            }
                                                                            i13++;
                                                                            d2 = d;
                                                                        }
                                                                    }
                                                                    if (h7bVar42.j != null) {
                                                                        for (int i15 = 0; i15 < h7bVar42.j.size(); i15++) {
                                                                            mtc mtcVar22 = (mtc) h7bVar42.j.get(i15);
                                                                            if (mtcVar22 != null && mtcVar22.loadingStorePrice) {
                                                                                mtcVar22.missingStorePrice = true;
                                                                            }
                                                                        }
                                                                    }
                                                                    ex7.f(h7bVar42.a).k(225, new Object[0]);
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
                                        obj3.a = ((mtc) arrayList42.get(i22)).store_product;
                                        arrayList62.add(obj3.a());
                                        i22++;
                                    }
                                    ck0.h().o(arrayList62, new bk0() {
                                        @Override
                                        public final void e(final fk0 fk0Var, final List list) {
                                            switch (r3) {
                                                case 0:
                                                    final h7b h7bVar3 = h7bVar2;
                                                    final ArrayList arrayList622 = arrayList42;
                                                    nm.h3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            dtc dtcVar;
                                                            wy8 a;
                                                            etc etcVar2;
                                                            wy8 a2;
                                                            mtc mtcVar2;
                                                            double d;
                                                            wy8 a3;
                                                            byte b3 = r5;
                                                            double d2 = 1000000.0d;
                                                            ArrayList arrayList722 = arrayList622;
                                                            List list2 = list;
                                                            fk0 fk0Var2 = fk0Var;
                                                            h7b h7bVar42 = h7bVar3;
                                                            switch (b3) {
                                                                case 0:
                                                                    int i4 = fk0Var2.a;
                                                                    if (i4 != 0) {
                                                                        h7b.c("BILLING_".concat(ck0.i(i4)));
                                                                        return;
                                                                    }
                                                                    if (list2 != null) {
                                                                        for (int i5 = 0; i5 < list2.size(); i5++) {
                                                                            zy8 zy8Var = (zy8) list2.get(i5);
                                                                            int i6 = 0;
                                                                            while (true) {
                                                                                if (i6 < arrayList722.size()) {
                                                                                    if (((dtc) arrayList722.get(i6)).store_product.equals(zy8Var.c)) {
                                                                                        dtcVar = (dtc) arrayList722.get(i6);
                                                                                    } else {
                                                                                        i6++;
                                                                                    }
                                                                                } else {
                                                                                    dtcVar = null;
                                                                                }
                                                                            }
                                                                            if (dtcVar != null && (a = zy8Var.a()) != null) {
                                                                                dtcVar.currency = a.c;
                                                                                dtcVar.amount = (long) (Math.pow(10.0d, ck0.h().g(dtcVar.currency)) * (a.b / 1000000.0d));
                                                                                dtcVar.loadingStorePrice = false;
                                                                            }
                                                                        }
                                                                    }
                                                                    if (h7bVar42.m != null) {
                                                                        for (int i7 = 0; i7 < h7bVar42.m.size(); i7++) {
                                                                            dtc dtcVar2 = (dtc) h7bVar42.m.get(i7);
                                                                            if (dtcVar2 != null && dtcVar2.loadingStorePrice) {
                                                                                dtcVar2.missingStorePrice = true;
                                                                            }
                                                                        }
                                                                    }
                                                                    ex7.f(h7bVar42.a).k(226, new Object[0]);
                                                                    return;
                                                                case 1:
                                                                    int i8 = fk0Var2.a;
                                                                    if (i8 != 0) {
                                                                        h7b.c("BILLING_".concat(ck0.i(i8)));
                                                                        return;
                                                                    }
                                                                    if (list2 != null) {
                                                                        for (int i9 = 0; i9 < list2.size(); i9++) {
                                                                            zy8 zy8Var2 = (zy8) list2.get(i9);
                                                                            int i10 = 0;
                                                                            while (true) {
                                                                                if (i10 < arrayList722.size()) {
                                                                                    if (((etc) arrayList722.get(i10)).store_product.equals(zy8Var2.c)) {
                                                                                        etcVar2 = (etc) arrayList722.get(i10);
                                                                                    } else {
                                                                                        i10++;
                                                                                    }
                                                                                } else {
                                                                                    etcVar2 = null;
                                                                                }
                                                                            }
                                                                            if (etcVar2 != null && (a2 = zy8Var2.a()) != null) {
                                                                                etcVar2.currency = a2.c;
                                                                                etcVar2.amount = (long) (Math.pow(10.0d, ck0.h().g(etcVar2.currency)) * (a2.b / 1000000.0d));
                                                                                etcVar2.loadingStorePrice = false;
                                                                            }
                                                                        }
                                                                    }
                                                                    if (h7bVar42.p != null) {
                                                                        for (int i11 = 0; i11 < h7bVar42.p.size(); i11++) {
                                                                            etc etcVar3 = (etc) h7bVar42.p.get(i11);
                                                                            if (etcVar3 != null && etcVar3.loadingStorePrice) {
                                                                                etcVar3.missingStorePrice = true;
                                                                            }
                                                                        }
                                                                    }
                                                                    ex7.f(h7bVar42.a).k(227, new Object[0]);
                                                                    return;
                                                                default:
                                                                    int i12 = fk0Var2.a;
                                                                    if (i12 != 0) {
                                                                        h7b.c("BILLING_".concat(ck0.i(i12)));
                                                                        return;
                                                                    }
                                                                    if (list2 != null) {
                                                                        int i13 = 0;
                                                                        while (i13 < list2.size()) {
                                                                            zy8 zy8Var3 = (zy8) list2.get(i13);
                                                                            int i14 = 0;
                                                                            while (true) {
                                                                                if (i14 < arrayList722.size()) {
                                                                                    if (((mtc) arrayList722.get(i14)).store_product.equals(zy8Var3.c)) {
                                                                                        mtcVar2 = (mtc) arrayList722.get(i14);
                                                                                    } else {
                                                                                        i14++;
                                                                                    }
                                                                                } else {
                                                                                    mtcVar2 = null;
                                                                                }
                                                                            }
                                                                            if (mtcVar2 != null && (a3 = zy8Var3.a()) != null) {
                                                                                mtcVar2.currency = a3.c;
                                                                                d = d2;
                                                                                mtcVar2.amount = (long) (Math.pow(10.0d, ck0.h().g(mtcVar2.currency)) * (a3.b / d2));
                                                                                mtcVar2.loadingStorePrice = false;
                                                                            } else {
                                                                                d = d2;
                                                                            }
                                                                            i13++;
                                                                            d2 = d;
                                                                        }
                                                                    }
                                                                    if (h7bVar42.j != null) {
                                                                        for (int i15 = 0; i15 < h7bVar42.j.size(); i15++) {
                                                                            mtc mtcVar22 = (mtc) h7bVar42.j.get(i15);
                                                                            if (mtcVar22 != null && mtcVar22.loadingStorePrice) {
                                                                                mtcVar22.missingStorePrice = true;
                                                                            }
                                                                        }
                                                                    }
                                                                    ex7.f(h7bVar42.a).k(225, new Object[0]);
                                                                    return;
                                                            }
                                                        }
                                                    });
                                                    return;
                                                case 1:
                                                    final h7b h7bVar4 = h7bVar2;
                                                    final ArrayList arrayList72 = arrayList42;
                                                    nm.h3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            dtc dtcVar;
                                                            wy8 a;
                                                            etc etcVar2;
                                                            wy8 a2;
                                                            mtc mtcVar2;
                                                            double d;
                                                            wy8 a3;
                                                            byte b3 = r5;
                                                            double d2 = 1000000.0d;
                                                            ArrayList arrayList722 = arrayList72;
                                                            List list2 = list;
                                                            fk0 fk0Var2 = fk0Var;
                                                            h7b h7bVar42 = h7bVar4;
                                                            switch (b3) {
                                                                case 0:
                                                                    int i4 = fk0Var2.a;
                                                                    if (i4 != 0) {
                                                                        h7b.c("BILLING_".concat(ck0.i(i4)));
                                                                        return;
                                                                    }
                                                                    if (list2 != null) {
                                                                        for (int i5 = 0; i5 < list2.size(); i5++) {
                                                                            zy8 zy8Var = (zy8) list2.get(i5);
                                                                            int i6 = 0;
                                                                            while (true) {
                                                                                if (i6 < arrayList722.size()) {
                                                                                    if (((dtc) arrayList722.get(i6)).store_product.equals(zy8Var.c)) {
                                                                                        dtcVar = (dtc) arrayList722.get(i6);
                                                                                    } else {
                                                                                        i6++;
                                                                                    }
                                                                                } else {
                                                                                    dtcVar = null;
                                                                                }
                                                                            }
                                                                            if (dtcVar != null && (a = zy8Var.a()) != null) {
                                                                                dtcVar.currency = a.c;
                                                                                dtcVar.amount = (long) (Math.pow(10.0d, ck0.h().g(dtcVar.currency)) * (a.b / 1000000.0d));
                                                                                dtcVar.loadingStorePrice = false;
                                                                            }
                                                                        }
                                                                    }
                                                                    if (h7bVar42.m != null) {
                                                                        for (int i7 = 0; i7 < h7bVar42.m.size(); i7++) {
                                                                            dtc dtcVar2 = (dtc) h7bVar42.m.get(i7);
                                                                            if (dtcVar2 != null && dtcVar2.loadingStorePrice) {
                                                                                dtcVar2.missingStorePrice = true;
                                                                            }
                                                                        }
                                                                    }
                                                                    ex7.f(h7bVar42.a).k(226, new Object[0]);
                                                                    return;
                                                                case 1:
                                                                    int i8 = fk0Var2.a;
                                                                    if (i8 != 0) {
                                                                        h7b.c("BILLING_".concat(ck0.i(i8)));
                                                                        return;
                                                                    }
                                                                    if (list2 != null) {
                                                                        for (int i9 = 0; i9 < list2.size(); i9++) {
                                                                            zy8 zy8Var2 = (zy8) list2.get(i9);
                                                                            int i10 = 0;
                                                                            while (true) {
                                                                                if (i10 < arrayList722.size()) {
                                                                                    if (((etc) arrayList722.get(i10)).store_product.equals(zy8Var2.c)) {
                                                                                        etcVar2 = (etc) arrayList722.get(i10);
                                                                                    } else {
                                                                                        i10++;
                                                                                    }
                                                                                } else {
                                                                                    etcVar2 = null;
                                                                                }
                                                                            }
                                                                            if (etcVar2 != null && (a2 = zy8Var2.a()) != null) {
                                                                                etcVar2.currency = a2.c;
                                                                                etcVar2.amount = (long) (Math.pow(10.0d, ck0.h().g(etcVar2.currency)) * (a2.b / 1000000.0d));
                                                                                etcVar2.loadingStorePrice = false;
                                                                            }
                                                                        }
                                                                    }
                                                                    if (h7bVar42.p != null) {
                                                                        for (int i11 = 0; i11 < h7bVar42.p.size(); i11++) {
                                                                            etc etcVar3 = (etc) h7bVar42.p.get(i11);
                                                                            if (etcVar3 != null && etcVar3.loadingStorePrice) {
                                                                                etcVar3.missingStorePrice = true;
                                                                            }
                                                                        }
                                                                    }
                                                                    ex7.f(h7bVar42.a).k(227, new Object[0]);
                                                                    return;
                                                                default:
                                                                    int i12 = fk0Var2.a;
                                                                    if (i12 != 0) {
                                                                        h7b.c("BILLING_".concat(ck0.i(i12)));
                                                                        return;
                                                                    }
                                                                    if (list2 != null) {
                                                                        int i13 = 0;
                                                                        while (i13 < list2.size()) {
                                                                            zy8 zy8Var3 = (zy8) list2.get(i13);
                                                                            int i14 = 0;
                                                                            while (true) {
                                                                                if (i14 < arrayList722.size()) {
                                                                                    if (((mtc) arrayList722.get(i14)).store_product.equals(zy8Var3.c)) {
                                                                                        mtcVar2 = (mtc) arrayList722.get(i14);
                                                                                    } else {
                                                                                        i14++;
                                                                                    }
                                                                                } else {
                                                                                    mtcVar2 = null;
                                                                                }
                                                                            }
                                                                            if (mtcVar2 != null && (a3 = zy8Var3.a()) != null) {
                                                                                mtcVar2.currency = a3.c;
                                                                                d = d2;
                                                                                mtcVar2.amount = (long) (Math.pow(10.0d, ck0.h().g(mtcVar2.currency)) * (a3.b / d2));
                                                                                mtcVar2.loadingStorePrice = false;
                                                                            } else {
                                                                                d = d2;
                                                                            }
                                                                            i13++;
                                                                            d2 = d;
                                                                        }
                                                                    }
                                                                    if (h7bVar42.j != null) {
                                                                        for (int i15 = 0; i15 < h7bVar42.j.size(); i15++) {
                                                                            mtc mtcVar22 = (mtc) h7bVar42.j.get(i15);
                                                                            if (mtcVar22 != null && mtcVar22.loadingStorePrice) {
                                                                                mtcVar22.missingStorePrice = true;
                                                                            }
                                                                        }
                                                                    }
                                                                    ex7.f(h7bVar42.a).k(225, new Object[0]);
                                                                    return;
                                                            }
                                                        }
                                                    });
                                                    return;
                                                default:
                                                    final h7b h7bVar5 = h7bVar2;
                                                    final ArrayList arrayList8 = arrayList42;
                                                    nm.h3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            dtc dtcVar;
                                                            wy8 a;
                                                            etc etcVar2;
                                                            wy8 a2;
                                                            mtc mtcVar2;
                                                            double d;
                                                            wy8 a3;
                                                            byte b3 = r5;
                                                            double d2 = 1000000.0d;
                                                            ArrayList arrayList722 = arrayList8;
                                                            List list2 = list;
                                                            fk0 fk0Var2 = fk0Var;
                                                            h7b h7bVar42 = h7bVar5;
                                                            switch (b3) {
                                                                case 0:
                                                                    int i4 = fk0Var2.a;
                                                                    if (i4 != 0) {
                                                                        h7b.c("BILLING_".concat(ck0.i(i4)));
                                                                        return;
                                                                    }
                                                                    if (list2 != null) {
                                                                        for (int i5 = 0; i5 < list2.size(); i5++) {
                                                                            zy8 zy8Var = (zy8) list2.get(i5);
                                                                            int i6 = 0;
                                                                            while (true) {
                                                                                if (i6 < arrayList722.size()) {
                                                                                    if (((dtc) arrayList722.get(i6)).store_product.equals(zy8Var.c)) {
                                                                                        dtcVar = (dtc) arrayList722.get(i6);
                                                                                    } else {
                                                                                        i6++;
                                                                                    }
                                                                                } else {
                                                                                    dtcVar = null;
                                                                                }
                                                                            }
                                                                            if (dtcVar != null && (a = zy8Var.a()) != null) {
                                                                                dtcVar.currency = a.c;
                                                                                dtcVar.amount = (long) (Math.pow(10.0d, ck0.h().g(dtcVar.currency)) * (a.b / 1000000.0d));
                                                                                dtcVar.loadingStorePrice = false;
                                                                            }
                                                                        }
                                                                    }
                                                                    if (h7bVar42.m != null) {
                                                                        for (int i7 = 0; i7 < h7bVar42.m.size(); i7++) {
                                                                            dtc dtcVar2 = (dtc) h7bVar42.m.get(i7);
                                                                            if (dtcVar2 != null && dtcVar2.loadingStorePrice) {
                                                                                dtcVar2.missingStorePrice = true;
                                                                            }
                                                                        }
                                                                    }
                                                                    ex7.f(h7bVar42.a).k(226, new Object[0]);
                                                                    return;
                                                                case 1:
                                                                    int i8 = fk0Var2.a;
                                                                    if (i8 != 0) {
                                                                        h7b.c("BILLING_".concat(ck0.i(i8)));
                                                                        return;
                                                                    }
                                                                    if (list2 != null) {
                                                                        for (int i9 = 0; i9 < list2.size(); i9++) {
                                                                            zy8 zy8Var2 = (zy8) list2.get(i9);
                                                                            int i10 = 0;
                                                                            while (true) {
                                                                                if (i10 < arrayList722.size()) {
                                                                                    if (((etc) arrayList722.get(i10)).store_product.equals(zy8Var2.c)) {
                                                                                        etcVar2 = (etc) arrayList722.get(i10);
                                                                                    } else {
                                                                                        i10++;
                                                                                    }
                                                                                } else {
                                                                                    etcVar2 = null;
                                                                                }
                                                                            }
                                                                            if (etcVar2 != null && (a2 = zy8Var2.a()) != null) {
                                                                                etcVar2.currency = a2.c;
                                                                                etcVar2.amount = (long) (Math.pow(10.0d, ck0.h().g(etcVar2.currency)) * (a2.b / 1000000.0d));
                                                                                etcVar2.loadingStorePrice = false;
                                                                            }
                                                                        }
                                                                    }
                                                                    if (h7bVar42.p != null) {
                                                                        for (int i11 = 0; i11 < h7bVar42.p.size(); i11++) {
                                                                            etc etcVar3 = (etc) h7bVar42.p.get(i11);
                                                                            if (etcVar3 != null && etcVar3.loadingStorePrice) {
                                                                                etcVar3.missingStorePrice = true;
                                                                            }
                                                                        }
                                                                    }
                                                                    ex7.f(h7bVar42.a).k(227, new Object[0]);
                                                                    return;
                                                                default:
                                                                    int i12 = fk0Var2.a;
                                                                    if (i12 != 0) {
                                                                        h7b.c("BILLING_".concat(ck0.i(i12)));
                                                                        return;
                                                                    }
                                                                    if (list2 != null) {
                                                                        int i13 = 0;
                                                                        while (i13 < list2.size()) {
                                                                            zy8 zy8Var3 = (zy8) list2.get(i13);
                                                                            int i14 = 0;
                                                                            while (true) {
                                                                                if (i14 < arrayList722.size()) {
                                                                                    if (((mtc) arrayList722.get(i14)).store_product.equals(zy8Var3.c)) {
                                                                                        mtcVar2 = (mtc) arrayList722.get(i14);
                                                                                    } else {
                                                                                        i14++;
                                                                                    }
                                                                                } else {
                                                                                    mtcVar2 = null;
                                                                                }
                                                                            }
                                                                            if (mtcVar2 != null && (a3 = zy8Var3.a()) != null) {
                                                                                mtcVar2.currency = a3.c;
                                                                                d = d2;
                                                                                mtcVar2.amount = (long) (Math.pow(10.0d, ck0.h().g(mtcVar2.currency)) * (a3.b / d2));
                                                                                mtcVar2.loadingStorePrice = false;
                                                                            } else {
                                                                                d = d2;
                                                                            }
                                                                            i13++;
                                                                            d2 = d;
                                                                        }
                                                                    }
                                                                    if (h7bVar42.j != null) {
                                                                        for (int i15 = 0; i15 < h7bVar42.j.size(); i15++) {
                                                                            mtc mtcVar22 = (mtc) h7bVar42.j.get(i15);
                                                                            if (mtcVar22 != null && mtcVar22.loadingStorePrice) {
                                                                                mtcVar22.missingStorePrice = true;
                                                                            }
                                                                        }
                                                                    }
                                                                    ex7.f(h7bVar42.a).k(225, new Object[0]);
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
                                        obj4.a = ((dtc) arrayList42.get(i22)).store_product;
                                        arrayList7.add(obj4.a());
                                        i22++;
                                    }
                                    ck0.h().o(arrayList7, new bk0() {
                                        @Override
                                        public final void e(final fk0 fk0Var, final List list) {
                                            switch (r3) {
                                                case 0:
                                                    final h7b h7bVar3 = h7bVar2;
                                                    final ArrayList arrayList622 = arrayList42;
                                                    nm.h3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            dtc dtcVar;
                                                            wy8 a;
                                                            etc etcVar2;
                                                            wy8 a2;
                                                            mtc mtcVar2;
                                                            double d;
                                                            wy8 a3;
                                                            byte b3 = r5;
                                                            double d2 = 1000000.0d;
                                                            ArrayList arrayList722 = arrayList622;
                                                            List list2 = list;
                                                            fk0 fk0Var2 = fk0Var;
                                                            h7b h7bVar42 = h7bVar3;
                                                            switch (b3) {
                                                                case 0:
                                                                    int i4 = fk0Var2.a;
                                                                    if (i4 != 0) {
                                                                        h7b.c("BILLING_".concat(ck0.i(i4)));
                                                                        return;
                                                                    }
                                                                    if (list2 != null) {
                                                                        for (int i5 = 0; i5 < list2.size(); i5++) {
                                                                            zy8 zy8Var = (zy8) list2.get(i5);
                                                                            int i6 = 0;
                                                                            while (true) {
                                                                                if (i6 < arrayList722.size()) {
                                                                                    if (((dtc) arrayList722.get(i6)).store_product.equals(zy8Var.c)) {
                                                                                        dtcVar = (dtc) arrayList722.get(i6);
                                                                                    } else {
                                                                                        i6++;
                                                                                    }
                                                                                } else {
                                                                                    dtcVar = null;
                                                                                }
                                                                            }
                                                                            if (dtcVar != null && (a = zy8Var.a()) != null) {
                                                                                dtcVar.currency = a.c;
                                                                                dtcVar.amount = (long) (Math.pow(10.0d, ck0.h().g(dtcVar.currency)) * (a.b / 1000000.0d));
                                                                                dtcVar.loadingStorePrice = false;
                                                                            }
                                                                        }
                                                                    }
                                                                    if (h7bVar42.m != null) {
                                                                        for (int i7 = 0; i7 < h7bVar42.m.size(); i7++) {
                                                                            dtc dtcVar2 = (dtc) h7bVar42.m.get(i7);
                                                                            if (dtcVar2 != null && dtcVar2.loadingStorePrice) {
                                                                                dtcVar2.missingStorePrice = true;
                                                                            }
                                                                        }
                                                                    }
                                                                    ex7.f(h7bVar42.a).k(226, new Object[0]);
                                                                    return;
                                                                case 1:
                                                                    int i8 = fk0Var2.a;
                                                                    if (i8 != 0) {
                                                                        h7b.c("BILLING_".concat(ck0.i(i8)));
                                                                        return;
                                                                    }
                                                                    if (list2 != null) {
                                                                        for (int i9 = 0; i9 < list2.size(); i9++) {
                                                                            zy8 zy8Var2 = (zy8) list2.get(i9);
                                                                            int i10 = 0;
                                                                            while (true) {
                                                                                if (i10 < arrayList722.size()) {
                                                                                    if (((etc) arrayList722.get(i10)).store_product.equals(zy8Var2.c)) {
                                                                                        etcVar2 = (etc) arrayList722.get(i10);
                                                                                    } else {
                                                                                        i10++;
                                                                                    }
                                                                                } else {
                                                                                    etcVar2 = null;
                                                                                }
                                                                            }
                                                                            if (etcVar2 != null && (a2 = zy8Var2.a()) != null) {
                                                                                etcVar2.currency = a2.c;
                                                                                etcVar2.amount = (long) (Math.pow(10.0d, ck0.h().g(etcVar2.currency)) * (a2.b / 1000000.0d));
                                                                                etcVar2.loadingStorePrice = false;
                                                                            }
                                                                        }
                                                                    }
                                                                    if (h7bVar42.p != null) {
                                                                        for (int i11 = 0; i11 < h7bVar42.p.size(); i11++) {
                                                                            etc etcVar3 = (etc) h7bVar42.p.get(i11);
                                                                            if (etcVar3 != null && etcVar3.loadingStorePrice) {
                                                                                etcVar3.missingStorePrice = true;
                                                                            }
                                                                        }
                                                                    }
                                                                    ex7.f(h7bVar42.a).k(227, new Object[0]);
                                                                    return;
                                                                default:
                                                                    int i12 = fk0Var2.a;
                                                                    if (i12 != 0) {
                                                                        h7b.c("BILLING_".concat(ck0.i(i12)));
                                                                        return;
                                                                    }
                                                                    if (list2 != null) {
                                                                        int i13 = 0;
                                                                        while (i13 < list2.size()) {
                                                                            zy8 zy8Var3 = (zy8) list2.get(i13);
                                                                            int i14 = 0;
                                                                            while (true) {
                                                                                if (i14 < arrayList722.size()) {
                                                                                    if (((mtc) arrayList722.get(i14)).store_product.equals(zy8Var3.c)) {
                                                                                        mtcVar2 = (mtc) arrayList722.get(i14);
                                                                                    } else {
                                                                                        i14++;
                                                                                    }
                                                                                } else {
                                                                                    mtcVar2 = null;
                                                                                }
                                                                            }
                                                                            if (mtcVar2 != null && (a3 = zy8Var3.a()) != null) {
                                                                                mtcVar2.currency = a3.c;
                                                                                d = d2;
                                                                                mtcVar2.amount = (long) (Math.pow(10.0d, ck0.h().g(mtcVar2.currency)) * (a3.b / d2));
                                                                                mtcVar2.loadingStorePrice = false;
                                                                            } else {
                                                                                d = d2;
                                                                            }
                                                                            i13++;
                                                                            d2 = d;
                                                                        }
                                                                    }
                                                                    if (h7bVar42.j != null) {
                                                                        for (int i15 = 0; i15 < h7bVar42.j.size(); i15++) {
                                                                            mtc mtcVar22 = (mtc) h7bVar42.j.get(i15);
                                                                            if (mtcVar22 != null && mtcVar22.loadingStorePrice) {
                                                                                mtcVar22.missingStorePrice = true;
                                                                            }
                                                                        }
                                                                    }
                                                                    ex7.f(h7bVar42.a).k(225, new Object[0]);
                                                                    return;
                                                            }
                                                        }
                                                    });
                                                    return;
                                                case 1:
                                                    final h7b h7bVar4 = h7bVar2;
                                                    final ArrayList arrayList72 = arrayList42;
                                                    nm.h3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            dtc dtcVar;
                                                            wy8 a;
                                                            etc etcVar2;
                                                            wy8 a2;
                                                            mtc mtcVar2;
                                                            double d;
                                                            wy8 a3;
                                                            byte b3 = r5;
                                                            double d2 = 1000000.0d;
                                                            ArrayList arrayList722 = arrayList72;
                                                            List list2 = list;
                                                            fk0 fk0Var2 = fk0Var;
                                                            h7b h7bVar42 = h7bVar4;
                                                            switch (b3) {
                                                                case 0:
                                                                    int i4 = fk0Var2.a;
                                                                    if (i4 != 0) {
                                                                        h7b.c("BILLING_".concat(ck0.i(i4)));
                                                                        return;
                                                                    }
                                                                    if (list2 != null) {
                                                                        for (int i5 = 0; i5 < list2.size(); i5++) {
                                                                            zy8 zy8Var = (zy8) list2.get(i5);
                                                                            int i6 = 0;
                                                                            while (true) {
                                                                                if (i6 < arrayList722.size()) {
                                                                                    if (((dtc) arrayList722.get(i6)).store_product.equals(zy8Var.c)) {
                                                                                        dtcVar = (dtc) arrayList722.get(i6);
                                                                                    } else {
                                                                                        i6++;
                                                                                    }
                                                                                } else {
                                                                                    dtcVar = null;
                                                                                }
                                                                            }
                                                                            if (dtcVar != null && (a = zy8Var.a()) != null) {
                                                                                dtcVar.currency = a.c;
                                                                                dtcVar.amount = (long) (Math.pow(10.0d, ck0.h().g(dtcVar.currency)) * (a.b / 1000000.0d));
                                                                                dtcVar.loadingStorePrice = false;
                                                                            }
                                                                        }
                                                                    }
                                                                    if (h7bVar42.m != null) {
                                                                        for (int i7 = 0; i7 < h7bVar42.m.size(); i7++) {
                                                                            dtc dtcVar2 = (dtc) h7bVar42.m.get(i7);
                                                                            if (dtcVar2 != null && dtcVar2.loadingStorePrice) {
                                                                                dtcVar2.missingStorePrice = true;
                                                                            }
                                                                        }
                                                                    }
                                                                    ex7.f(h7bVar42.a).k(226, new Object[0]);
                                                                    return;
                                                                case 1:
                                                                    int i8 = fk0Var2.a;
                                                                    if (i8 != 0) {
                                                                        h7b.c("BILLING_".concat(ck0.i(i8)));
                                                                        return;
                                                                    }
                                                                    if (list2 != null) {
                                                                        for (int i9 = 0; i9 < list2.size(); i9++) {
                                                                            zy8 zy8Var2 = (zy8) list2.get(i9);
                                                                            int i10 = 0;
                                                                            while (true) {
                                                                                if (i10 < arrayList722.size()) {
                                                                                    if (((etc) arrayList722.get(i10)).store_product.equals(zy8Var2.c)) {
                                                                                        etcVar2 = (etc) arrayList722.get(i10);
                                                                                    } else {
                                                                                        i10++;
                                                                                    }
                                                                                } else {
                                                                                    etcVar2 = null;
                                                                                }
                                                                            }
                                                                            if (etcVar2 != null && (a2 = zy8Var2.a()) != null) {
                                                                                etcVar2.currency = a2.c;
                                                                                etcVar2.amount = (long) (Math.pow(10.0d, ck0.h().g(etcVar2.currency)) * (a2.b / 1000000.0d));
                                                                                etcVar2.loadingStorePrice = false;
                                                                            }
                                                                        }
                                                                    }
                                                                    if (h7bVar42.p != null) {
                                                                        for (int i11 = 0; i11 < h7bVar42.p.size(); i11++) {
                                                                            etc etcVar3 = (etc) h7bVar42.p.get(i11);
                                                                            if (etcVar3 != null && etcVar3.loadingStorePrice) {
                                                                                etcVar3.missingStorePrice = true;
                                                                            }
                                                                        }
                                                                    }
                                                                    ex7.f(h7bVar42.a).k(227, new Object[0]);
                                                                    return;
                                                                default:
                                                                    int i12 = fk0Var2.a;
                                                                    if (i12 != 0) {
                                                                        h7b.c("BILLING_".concat(ck0.i(i12)));
                                                                        return;
                                                                    }
                                                                    if (list2 != null) {
                                                                        int i13 = 0;
                                                                        while (i13 < list2.size()) {
                                                                            zy8 zy8Var3 = (zy8) list2.get(i13);
                                                                            int i14 = 0;
                                                                            while (true) {
                                                                                if (i14 < arrayList722.size()) {
                                                                                    if (((mtc) arrayList722.get(i14)).store_product.equals(zy8Var3.c)) {
                                                                                        mtcVar2 = (mtc) arrayList722.get(i14);
                                                                                    } else {
                                                                                        i14++;
                                                                                    }
                                                                                } else {
                                                                                    mtcVar2 = null;
                                                                                }
                                                                            }
                                                                            if (mtcVar2 != null && (a3 = zy8Var3.a()) != null) {
                                                                                mtcVar2.currency = a3.c;
                                                                                d = d2;
                                                                                mtcVar2.amount = (long) (Math.pow(10.0d, ck0.h().g(mtcVar2.currency)) * (a3.b / d2));
                                                                                mtcVar2.loadingStorePrice = false;
                                                                            } else {
                                                                                d = d2;
                                                                            }
                                                                            i13++;
                                                                            d2 = d;
                                                                        }
                                                                    }
                                                                    if (h7bVar42.j != null) {
                                                                        for (int i15 = 0; i15 < h7bVar42.j.size(); i15++) {
                                                                            mtc mtcVar22 = (mtc) h7bVar42.j.get(i15);
                                                                            if (mtcVar22 != null && mtcVar22.loadingStorePrice) {
                                                                                mtcVar22.missingStorePrice = true;
                                                                            }
                                                                        }
                                                                    }
                                                                    ex7.f(h7bVar42.a).k(225, new Object[0]);
                                                                    return;
                                                            }
                                                        }
                                                    });
                                                    return;
                                                default:
                                                    final h7b h7bVar5 = h7bVar2;
                                                    final ArrayList arrayList8 = arrayList42;
                                                    nm.h3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            dtc dtcVar;
                                                            wy8 a;
                                                            etc etcVar2;
                                                            wy8 a2;
                                                            mtc mtcVar2;
                                                            double d;
                                                            wy8 a3;
                                                            byte b3 = r5;
                                                            double d2 = 1000000.0d;
                                                            ArrayList arrayList722 = arrayList8;
                                                            List list2 = list;
                                                            fk0 fk0Var2 = fk0Var;
                                                            h7b h7bVar42 = h7bVar5;
                                                            switch (b3) {
                                                                case 0:
                                                                    int i4 = fk0Var2.a;
                                                                    if (i4 != 0) {
                                                                        h7b.c("BILLING_".concat(ck0.i(i4)));
                                                                        return;
                                                                    }
                                                                    if (list2 != null) {
                                                                        for (int i5 = 0; i5 < list2.size(); i5++) {
                                                                            zy8 zy8Var = (zy8) list2.get(i5);
                                                                            int i6 = 0;
                                                                            while (true) {
                                                                                if (i6 < arrayList722.size()) {
                                                                                    if (((dtc) arrayList722.get(i6)).store_product.equals(zy8Var.c)) {
                                                                                        dtcVar = (dtc) arrayList722.get(i6);
                                                                                    } else {
                                                                                        i6++;
                                                                                    }
                                                                                } else {
                                                                                    dtcVar = null;
                                                                                }
                                                                            }
                                                                            if (dtcVar != null && (a = zy8Var.a()) != null) {
                                                                                dtcVar.currency = a.c;
                                                                                dtcVar.amount = (long) (Math.pow(10.0d, ck0.h().g(dtcVar.currency)) * (a.b / 1000000.0d));
                                                                                dtcVar.loadingStorePrice = false;
                                                                            }
                                                                        }
                                                                    }
                                                                    if (h7bVar42.m != null) {
                                                                        for (int i7 = 0; i7 < h7bVar42.m.size(); i7++) {
                                                                            dtc dtcVar2 = (dtc) h7bVar42.m.get(i7);
                                                                            if (dtcVar2 != null && dtcVar2.loadingStorePrice) {
                                                                                dtcVar2.missingStorePrice = true;
                                                                            }
                                                                        }
                                                                    }
                                                                    ex7.f(h7bVar42.a).k(226, new Object[0]);
                                                                    return;
                                                                case 1:
                                                                    int i8 = fk0Var2.a;
                                                                    if (i8 != 0) {
                                                                        h7b.c("BILLING_".concat(ck0.i(i8)));
                                                                        return;
                                                                    }
                                                                    if (list2 != null) {
                                                                        for (int i9 = 0; i9 < list2.size(); i9++) {
                                                                            zy8 zy8Var2 = (zy8) list2.get(i9);
                                                                            int i10 = 0;
                                                                            while (true) {
                                                                                if (i10 < arrayList722.size()) {
                                                                                    if (((etc) arrayList722.get(i10)).store_product.equals(zy8Var2.c)) {
                                                                                        etcVar2 = (etc) arrayList722.get(i10);
                                                                                    } else {
                                                                                        i10++;
                                                                                    }
                                                                                } else {
                                                                                    etcVar2 = null;
                                                                                }
                                                                            }
                                                                            if (etcVar2 != null && (a2 = zy8Var2.a()) != null) {
                                                                                etcVar2.currency = a2.c;
                                                                                etcVar2.amount = (long) (Math.pow(10.0d, ck0.h().g(etcVar2.currency)) * (a2.b / 1000000.0d));
                                                                                etcVar2.loadingStorePrice = false;
                                                                            }
                                                                        }
                                                                    }
                                                                    if (h7bVar42.p != null) {
                                                                        for (int i11 = 0; i11 < h7bVar42.p.size(); i11++) {
                                                                            etc etcVar3 = (etc) h7bVar42.p.get(i11);
                                                                            if (etcVar3 != null && etcVar3.loadingStorePrice) {
                                                                                etcVar3.missingStorePrice = true;
                                                                            }
                                                                        }
                                                                    }
                                                                    ex7.f(h7bVar42.a).k(227, new Object[0]);
                                                                    return;
                                                                default:
                                                                    int i12 = fk0Var2.a;
                                                                    if (i12 != 0) {
                                                                        h7b.c("BILLING_".concat(ck0.i(i12)));
                                                                        return;
                                                                    }
                                                                    if (list2 != null) {
                                                                        int i13 = 0;
                                                                        while (i13 < list2.size()) {
                                                                            zy8 zy8Var3 = (zy8) list2.get(i13);
                                                                            int i14 = 0;
                                                                            while (true) {
                                                                                if (i14 < arrayList722.size()) {
                                                                                    if (((mtc) arrayList722.get(i14)).store_product.equals(zy8Var3.c)) {
                                                                                        mtcVar2 = (mtc) arrayList722.get(i14);
                                                                                    } else {
                                                                                        i14++;
                                                                                    }
                                                                                } else {
                                                                                    mtcVar2 = null;
                                                                                }
                                                                            }
                                                                            if (mtcVar2 != null && (a3 = zy8Var3.a()) != null) {
                                                                                mtcVar2.currency = a3.c;
                                                                                d = d2;
                                                                                mtcVar2.amount = (long) (Math.pow(10.0d, ck0.h().g(mtcVar2.currency)) * (a3.b / d2));
                                                                                mtcVar2.loadingStorePrice = false;
                                                                            } else {
                                                                                d = d2;
                                                                            }
                                                                            i13++;
                                                                            d2 = d;
                                                                        }
                                                                    }
                                                                    if (h7bVar42.j != null) {
                                                                        for (int i15 = 0; i15 < h7bVar42.j.size(); i15++) {
                                                                            mtc mtcVar22 = (mtc) h7bVar42.j.get(i15);
                                                                            if (mtcVar22 != null && mtcVar22.loadingStorePrice) {
                                                                                mtcVar22.missingStorePrice = true;
                                                                            }
                                                                        }
                                                                    }
                                                                    ex7.f(h7bVar42.a).k(225, new Object[0]);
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
                int i4 = h7bVar.a;
                h7bVar.A = false;
                if (tLObject instanceof ajd) {
                    ajd ajdVar2 = (ajd) tLObject;
                    mk7.w1(i4).o4(ajdVar2.users, false);
                    mk7.w1(i4).h4(ajdVar2.chats, false);
                    h7bVar.z.addAll(ajdVar2.subscriptions);
                    h7bVar.j0(ajdVar2.balance);
                    ex7.f(i4).k(230, new Object[0]);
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
                        if (obj3 instanceof dtc) {
                            dtc dtcVar = (dtc) obj3;
                            arrayList7.add(dtcVar);
                            if (dtcVar.store_product != null && !z21.b()) {
                                arrayList8.add(dtcVar);
                                dtcVar.loadingStorePrice = true;
                            }
                        }
                    }
                    h7bVar.l = true;
                }
                h7bVar.m = arrayList7;
                h7bVar.k = false;
                ex7.f(h7bVar.a).k(226, new Object[0]);
                if (!arrayList8.isEmpty()) {
                    Runnable runnable3 = new Runnable() {
                        @Override
                        public final void run() {
                            byte b2 = r3;
                            final ArrayList arrayList42 = arrayList8;
                            final h7b h7bVar2 = h7bVar;
                            int i22 = 0;
                            switch (b2) {
                                case 0:
                                    ArrayList arrayList52 = new ArrayList();
                                    for (int i32 = 0; i32 < arrayList42.size(); i32++) {
                                        ?? obj22 = new Object();
                                        obj22.b = "inapp";
                                        obj22.a = ((etc) arrayList42.get(i32)).store_product;
                                        arrayList52.add(obj22.a());
                                    }
                                    ck0.h().o(arrayList52, new bk0() {
                                        @Override
                                        public final void e(final fk0 fk0Var, final List list) {
                                            switch (r3) {
                                                case 0:
                                                    final h7b h7bVar3 = h7bVar2;
                                                    final ArrayList arrayList622 = arrayList42;
                                                    nm.h3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            dtc dtcVar2;
                                                            wy8 a;
                                                            etc etcVar2;
                                                            wy8 a2;
                                                            mtc mtcVar2;
                                                            double d;
                                                            wy8 a3;
                                                            byte b3 = r5;
                                                            double d2 = 1000000.0d;
                                                            ArrayList arrayList722 = arrayList622;
                                                            List list2 = list;
                                                            fk0 fk0Var2 = fk0Var;
                                                            h7b h7bVar42 = h7bVar3;
                                                            switch (b3) {
                                                                case 0:
                                                                    int i42 = fk0Var2.a;
                                                                    if (i42 != 0) {
                                                                        h7b.c("BILLING_".concat(ck0.i(i42)));
                                                                        return;
                                                                    }
                                                                    if (list2 != null) {
                                                                        for (int i52 = 0; i52 < list2.size(); i52++) {
                                                                            zy8 zy8Var = (zy8) list2.get(i52);
                                                                            int i6 = 0;
                                                                            while (true) {
                                                                                if (i6 < arrayList722.size()) {
                                                                                    if (((dtc) arrayList722.get(i6)).store_product.equals(zy8Var.c)) {
                                                                                        dtcVar2 = (dtc) arrayList722.get(i6);
                                                                                    } else {
                                                                                        i6++;
                                                                                    }
                                                                                } else {
                                                                                    dtcVar2 = null;
                                                                                }
                                                                            }
                                                                            if (dtcVar2 != null && (a = zy8Var.a()) != null) {
                                                                                dtcVar2.currency = a.c;
                                                                                dtcVar2.amount = (long) (Math.pow(10.0d, ck0.h().g(dtcVar2.currency)) * (a.b / 1000000.0d));
                                                                                dtcVar2.loadingStorePrice = false;
                                                                            }
                                                                        }
                                                                    }
                                                                    if (h7bVar42.m != null) {
                                                                        for (int i7 = 0; i7 < h7bVar42.m.size(); i7++) {
                                                                            dtc dtcVar22 = (dtc) h7bVar42.m.get(i7);
                                                                            if (dtcVar22 != null && dtcVar22.loadingStorePrice) {
                                                                                dtcVar22.missingStorePrice = true;
                                                                            }
                                                                        }
                                                                    }
                                                                    ex7.f(h7bVar42.a).k(226, new Object[0]);
                                                                    return;
                                                                case 1:
                                                                    int i8 = fk0Var2.a;
                                                                    if (i8 != 0) {
                                                                        h7b.c("BILLING_".concat(ck0.i(i8)));
                                                                        return;
                                                                    }
                                                                    if (list2 != null) {
                                                                        for (int i9 = 0; i9 < list2.size(); i9++) {
                                                                            zy8 zy8Var2 = (zy8) list2.get(i9);
                                                                            int i10 = 0;
                                                                            while (true) {
                                                                                if (i10 < arrayList722.size()) {
                                                                                    if (((etc) arrayList722.get(i10)).store_product.equals(zy8Var2.c)) {
                                                                                        etcVar2 = (etc) arrayList722.get(i10);
                                                                                    } else {
                                                                                        i10++;
                                                                                    }
                                                                                } else {
                                                                                    etcVar2 = null;
                                                                                }
                                                                            }
                                                                            if (etcVar2 != null && (a2 = zy8Var2.a()) != null) {
                                                                                etcVar2.currency = a2.c;
                                                                                etcVar2.amount = (long) (Math.pow(10.0d, ck0.h().g(etcVar2.currency)) * (a2.b / 1000000.0d));
                                                                                etcVar2.loadingStorePrice = false;
                                                                            }
                                                                        }
                                                                    }
                                                                    if (h7bVar42.p != null) {
                                                                        for (int i11 = 0; i11 < h7bVar42.p.size(); i11++) {
                                                                            etc etcVar3 = (etc) h7bVar42.p.get(i11);
                                                                            if (etcVar3 != null && etcVar3.loadingStorePrice) {
                                                                                etcVar3.missingStorePrice = true;
                                                                            }
                                                                        }
                                                                    }
                                                                    ex7.f(h7bVar42.a).k(227, new Object[0]);
                                                                    return;
                                                                default:
                                                                    int i12 = fk0Var2.a;
                                                                    if (i12 != 0) {
                                                                        h7b.c("BILLING_".concat(ck0.i(i12)));
                                                                        return;
                                                                    }
                                                                    if (list2 != null) {
                                                                        int i13 = 0;
                                                                        while (i13 < list2.size()) {
                                                                            zy8 zy8Var3 = (zy8) list2.get(i13);
                                                                            int i14 = 0;
                                                                            while (true) {
                                                                                if (i14 < arrayList722.size()) {
                                                                                    if (((mtc) arrayList722.get(i14)).store_product.equals(zy8Var3.c)) {
                                                                                        mtcVar2 = (mtc) arrayList722.get(i14);
                                                                                    } else {
                                                                                        i14++;
                                                                                    }
                                                                                } else {
                                                                                    mtcVar2 = null;
                                                                                }
                                                                            }
                                                                            if (mtcVar2 != null && (a3 = zy8Var3.a()) != null) {
                                                                                mtcVar2.currency = a3.c;
                                                                                d = d2;
                                                                                mtcVar2.amount = (long) (Math.pow(10.0d, ck0.h().g(mtcVar2.currency)) * (a3.b / d2));
                                                                                mtcVar2.loadingStorePrice = false;
                                                                            } else {
                                                                                d = d2;
                                                                            }
                                                                            i13++;
                                                                            d2 = d;
                                                                        }
                                                                    }
                                                                    if (h7bVar42.j != null) {
                                                                        for (int i15 = 0; i15 < h7bVar42.j.size(); i15++) {
                                                                            mtc mtcVar22 = (mtc) h7bVar42.j.get(i15);
                                                                            if (mtcVar22 != null && mtcVar22.loadingStorePrice) {
                                                                                mtcVar22.missingStorePrice = true;
                                                                            }
                                                                        }
                                                                    }
                                                                    ex7.f(h7bVar42.a).k(225, new Object[0]);
                                                                    return;
                                                            }
                                                        }
                                                    });
                                                    return;
                                                case 1:
                                                    final h7b h7bVar4 = h7bVar2;
                                                    final ArrayList arrayList72 = arrayList42;
                                                    nm.h3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            dtc dtcVar2;
                                                            wy8 a;
                                                            etc etcVar2;
                                                            wy8 a2;
                                                            mtc mtcVar2;
                                                            double d;
                                                            wy8 a3;
                                                            byte b3 = r5;
                                                            double d2 = 1000000.0d;
                                                            ArrayList arrayList722 = arrayList72;
                                                            List list2 = list;
                                                            fk0 fk0Var2 = fk0Var;
                                                            h7b h7bVar42 = h7bVar4;
                                                            switch (b3) {
                                                                case 0:
                                                                    int i42 = fk0Var2.a;
                                                                    if (i42 != 0) {
                                                                        h7b.c("BILLING_".concat(ck0.i(i42)));
                                                                        return;
                                                                    }
                                                                    if (list2 != null) {
                                                                        for (int i52 = 0; i52 < list2.size(); i52++) {
                                                                            zy8 zy8Var = (zy8) list2.get(i52);
                                                                            int i6 = 0;
                                                                            while (true) {
                                                                                if (i6 < arrayList722.size()) {
                                                                                    if (((dtc) arrayList722.get(i6)).store_product.equals(zy8Var.c)) {
                                                                                        dtcVar2 = (dtc) arrayList722.get(i6);
                                                                                    } else {
                                                                                        i6++;
                                                                                    }
                                                                                } else {
                                                                                    dtcVar2 = null;
                                                                                }
                                                                            }
                                                                            if (dtcVar2 != null && (a = zy8Var.a()) != null) {
                                                                                dtcVar2.currency = a.c;
                                                                                dtcVar2.amount = (long) (Math.pow(10.0d, ck0.h().g(dtcVar2.currency)) * (a.b / 1000000.0d));
                                                                                dtcVar2.loadingStorePrice = false;
                                                                            }
                                                                        }
                                                                    }
                                                                    if (h7bVar42.m != null) {
                                                                        for (int i7 = 0; i7 < h7bVar42.m.size(); i7++) {
                                                                            dtc dtcVar22 = (dtc) h7bVar42.m.get(i7);
                                                                            if (dtcVar22 != null && dtcVar22.loadingStorePrice) {
                                                                                dtcVar22.missingStorePrice = true;
                                                                            }
                                                                        }
                                                                    }
                                                                    ex7.f(h7bVar42.a).k(226, new Object[0]);
                                                                    return;
                                                                case 1:
                                                                    int i8 = fk0Var2.a;
                                                                    if (i8 != 0) {
                                                                        h7b.c("BILLING_".concat(ck0.i(i8)));
                                                                        return;
                                                                    }
                                                                    if (list2 != null) {
                                                                        for (int i9 = 0; i9 < list2.size(); i9++) {
                                                                            zy8 zy8Var2 = (zy8) list2.get(i9);
                                                                            int i10 = 0;
                                                                            while (true) {
                                                                                if (i10 < arrayList722.size()) {
                                                                                    if (((etc) arrayList722.get(i10)).store_product.equals(zy8Var2.c)) {
                                                                                        etcVar2 = (etc) arrayList722.get(i10);
                                                                                    } else {
                                                                                        i10++;
                                                                                    }
                                                                                } else {
                                                                                    etcVar2 = null;
                                                                                }
                                                                            }
                                                                            if (etcVar2 != null && (a2 = zy8Var2.a()) != null) {
                                                                                etcVar2.currency = a2.c;
                                                                                etcVar2.amount = (long) (Math.pow(10.0d, ck0.h().g(etcVar2.currency)) * (a2.b / 1000000.0d));
                                                                                etcVar2.loadingStorePrice = false;
                                                                            }
                                                                        }
                                                                    }
                                                                    if (h7bVar42.p != null) {
                                                                        for (int i11 = 0; i11 < h7bVar42.p.size(); i11++) {
                                                                            etc etcVar3 = (etc) h7bVar42.p.get(i11);
                                                                            if (etcVar3 != null && etcVar3.loadingStorePrice) {
                                                                                etcVar3.missingStorePrice = true;
                                                                            }
                                                                        }
                                                                    }
                                                                    ex7.f(h7bVar42.a).k(227, new Object[0]);
                                                                    return;
                                                                default:
                                                                    int i12 = fk0Var2.a;
                                                                    if (i12 != 0) {
                                                                        h7b.c("BILLING_".concat(ck0.i(i12)));
                                                                        return;
                                                                    }
                                                                    if (list2 != null) {
                                                                        int i13 = 0;
                                                                        while (i13 < list2.size()) {
                                                                            zy8 zy8Var3 = (zy8) list2.get(i13);
                                                                            int i14 = 0;
                                                                            while (true) {
                                                                                if (i14 < arrayList722.size()) {
                                                                                    if (((mtc) arrayList722.get(i14)).store_product.equals(zy8Var3.c)) {
                                                                                        mtcVar2 = (mtc) arrayList722.get(i14);
                                                                                    } else {
                                                                                        i14++;
                                                                                    }
                                                                                } else {
                                                                                    mtcVar2 = null;
                                                                                }
                                                                            }
                                                                            if (mtcVar2 != null && (a3 = zy8Var3.a()) != null) {
                                                                                mtcVar2.currency = a3.c;
                                                                                d = d2;
                                                                                mtcVar2.amount = (long) (Math.pow(10.0d, ck0.h().g(mtcVar2.currency)) * (a3.b / d2));
                                                                                mtcVar2.loadingStorePrice = false;
                                                                            } else {
                                                                                d = d2;
                                                                            }
                                                                            i13++;
                                                                            d2 = d;
                                                                        }
                                                                    }
                                                                    if (h7bVar42.j != null) {
                                                                        for (int i15 = 0; i15 < h7bVar42.j.size(); i15++) {
                                                                            mtc mtcVar22 = (mtc) h7bVar42.j.get(i15);
                                                                            if (mtcVar22 != null && mtcVar22.loadingStorePrice) {
                                                                                mtcVar22.missingStorePrice = true;
                                                                            }
                                                                        }
                                                                    }
                                                                    ex7.f(h7bVar42.a).k(225, new Object[0]);
                                                                    return;
                                                            }
                                                        }
                                                    });
                                                    return;
                                                default:
                                                    final h7b h7bVar5 = h7bVar2;
                                                    final ArrayList arrayList82 = arrayList42;
                                                    nm.h3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            dtc dtcVar2;
                                                            wy8 a;
                                                            etc etcVar2;
                                                            wy8 a2;
                                                            mtc mtcVar2;
                                                            double d;
                                                            wy8 a3;
                                                            byte b3 = r5;
                                                            double d2 = 1000000.0d;
                                                            ArrayList arrayList722 = arrayList82;
                                                            List list2 = list;
                                                            fk0 fk0Var2 = fk0Var;
                                                            h7b h7bVar42 = h7bVar5;
                                                            switch (b3) {
                                                                case 0:
                                                                    int i42 = fk0Var2.a;
                                                                    if (i42 != 0) {
                                                                        h7b.c("BILLING_".concat(ck0.i(i42)));
                                                                        return;
                                                                    }
                                                                    if (list2 != null) {
                                                                        for (int i52 = 0; i52 < list2.size(); i52++) {
                                                                            zy8 zy8Var = (zy8) list2.get(i52);
                                                                            int i6 = 0;
                                                                            while (true) {
                                                                                if (i6 < arrayList722.size()) {
                                                                                    if (((dtc) arrayList722.get(i6)).store_product.equals(zy8Var.c)) {
                                                                                        dtcVar2 = (dtc) arrayList722.get(i6);
                                                                                    } else {
                                                                                        i6++;
                                                                                    }
                                                                                } else {
                                                                                    dtcVar2 = null;
                                                                                }
                                                                            }
                                                                            if (dtcVar2 != null && (a = zy8Var.a()) != null) {
                                                                                dtcVar2.currency = a.c;
                                                                                dtcVar2.amount = (long) (Math.pow(10.0d, ck0.h().g(dtcVar2.currency)) * (a.b / 1000000.0d));
                                                                                dtcVar2.loadingStorePrice = false;
                                                                            }
                                                                        }
                                                                    }
                                                                    if (h7bVar42.m != null) {
                                                                        for (int i7 = 0; i7 < h7bVar42.m.size(); i7++) {
                                                                            dtc dtcVar22 = (dtc) h7bVar42.m.get(i7);
                                                                            if (dtcVar22 != null && dtcVar22.loadingStorePrice) {
                                                                                dtcVar22.missingStorePrice = true;
                                                                            }
                                                                        }
                                                                    }
                                                                    ex7.f(h7bVar42.a).k(226, new Object[0]);
                                                                    return;
                                                                case 1:
                                                                    int i8 = fk0Var2.a;
                                                                    if (i8 != 0) {
                                                                        h7b.c("BILLING_".concat(ck0.i(i8)));
                                                                        return;
                                                                    }
                                                                    if (list2 != null) {
                                                                        for (int i9 = 0; i9 < list2.size(); i9++) {
                                                                            zy8 zy8Var2 = (zy8) list2.get(i9);
                                                                            int i10 = 0;
                                                                            while (true) {
                                                                                if (i10 < arrayList722.size()) {
                                                                                    if (((etc) arrayList722.get(i10)).store_product.equals(zy8Var2.c)) {
                                                                                        etcVar2 = (etc) arrayList722.get(i10);
                                                                                    } else {
                                                                                        i10++;
                                                                                    }
                                                                                } else {
                                                                                    etcVar2 = null;
                                                                                }
                                                                            }
                                                                            if (etcVar2 != null && (a2 = zy8Var2.a()) != null) {
                                                                                etcVar2.currency = a2.c;
                                                                                etcVar2.amount = (long) (Math.pow(10.0d, ck0.h().g(etcVar2.currency)) * (a2.b / 1000000.0d));
                                                                                etcVar2.loadingStorePrice = false;
                                                                            }
                                                                        }
                                                                    }
                                                                    if (h7bVar42.p != null) {
                                                                        for (int i11 = 0; i11 < h7bVar42.p.size(); i11++) {
                                                                            etc etcVar3 = (etc) h7bVar42.p.get(i11);
                                                                            if (etcVar3 != null && etcVar3.loadingStorePrice) {
                                                                                etcVar3.missingStorePrice = true;
                                                                            }
                                                                        }
                                                                    }
                                                                    ex7.f(h7bVar42.a).k(227, new Object[0]);
                                                                    return;
                                                                default:
                                                                    int i12 = fk0Var2.a;
                                                                    if (i12 != 0) {
                                                                        h7b.c("BILLING_".concat(ck0.i(i12)));
                                                                        return;
                                                                    }
                                                                    if (list2 != null) {
                                                                        int i13 = 0;
                                                                        while (i13 < list2.size()) {
                                                                            zy8 zy8Var3 = (zy8) list2.get(i13);
                                                                            int i14 = 0;
                                                                            while (true) {
                                                                                if (i14 < arrayList722.size()) {
                                                                                    if (((mtc) arrayList722.get(i14)).store_product.equals(zy8Var3.c)) {
                                                                                        mtcVar2 = (mtc) arrayList722.get(i14);
                                                                                    } else {
                                                                                        i14++;
                                                                                    }
                                                                                } else {
                                                                                    mtcVar2 = null;
                                                                                }
                                                                            }
                                                                            if (mtcVar2 != null && (a3 = zy8Var3.a()) != null) {
                                                                                mtcVar2.currency = a3.c;
                                                                                d = d2;
                                                                                mtcVar2.amount = (long) (Math.pow(10.0d, ck0.h().g(mtcVar2.currency)) * (a3.b / d2));
                                                                                mtcVar2.loadingStorePrice = false;
                                                                            } else {
                                                                                d = d2;
                                                                            }
                                                                            i13++;
                                                                            d2 = d;
                                                                        }
                                                                    }
                                                                    if (h7bVar42.j != null) {
                                                                        for (int i15 = 0; i15 < h7bVar42.j.size(); i15++) {
                                                                            mtc mtcVar22 = (mtc) h7bVar42.j.get(i15);
                                                                            if (mtcVar22 != null && mtcVar22.loadingStorePrice) {
                                                                                mtcVar22.missingStorePrice = true;
                                                                            }
                                                                        }
                                                                    }
                                                                    ex7.f(h7bVar42.a).k(225, new Object[0]);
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
                                        obj32.a = ((mtc) arrayList42.get(i22)).store_product;
                                        arrayList62.add(obj32.a());
                                        i22++;
                                    }
                                    ck0.h().o(arrayList62, new bk0() {
                                        @Override
                                        public final void e(final fk0 fk0Var, final List list) {
                                            switch (r3) {
                                                case 0:
                                                    final h7b h7bVar3 = h7bVar2;
                                                    final ArrayList arrayList622 = arrayList42;
                                                    nm.h3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            dtc dtcVar2;
                                                            wy8 a;
                                                            etc etcVar2;
                                                            wy8 a2;
                                                            mtc mtcVar2;
                                                            double d;
                                                            wy8 a3;
                                                            byte b3 = r5;
                                                            double d2 = 1000000.0d;
                                                            ArrayList arrayList722 = arrayList622;
                                                            List list2 = list;
                                                            fk0 fk0Var2 = fk0Var;
                                                            h7b h7bVar42 = h7bVar3;
                                                            switch (b3) {
                                                                case 0:
                                                                    int i42 = fk0Var2.a;
                                                                    if (i42 != 0) {
                                                                        h7b.c("BILLING_".concat(ck0.i(i42)));
                                                                        return;
                                                                    }
                                                                    if (list2 != null) {
                                                                        for (int i52 = 0; i52 < list2.size(); i52++) {
                                                                            zy8 zy8Var = (zy8) list2.get(i52);
                                                                            int i6 = 0;
                                                                            while (true) {
                                                                                if (i6 < arrayList722.size()) {
                                                                                    if (((dtc) arrayList722.get(i6)).store_product.equals(zy8Var.c)) {
                                                                                        dtcVar2 = (dtc) arrayList722.get(i6);
                                                                                    } else {
                                                                                        i6++;
                                                                                    }
                                                                                } else {
                                                                                    dtcVar2 = null;
                                                                                }
                                                                            }
                                                                            if (dtcVar2 != null && (a = zy8Var.a()) != null) {
                                                                                dtcVar2.currency = a.c;
                                                                                dtcVar2.amount = (long) (Math.pow(10.0d, ck0.h().g(dtcVar2.currency)) * (a.b / 1000000.0d));
                                                                                dtcVar2.loadingStorePrice = false;
                                                                            }
                                                                        }
                                                                    }
                                                                    if (h7bVar42.m != null) {
                                                                        for (int i7 = 0; i7 < h7bVar42.m.size(); i7++) {
                                                                            dtc dtcVar22 = (dtc) h7bVar42.m.get(i7);
                                                                            if (dtcVar22 != null && dtcVar22.loadingStorePrice) {
                                                                                dtcVar22.missingStorePrice = true;
                                                                            }
                                                                        }
                                                                    }
                                                                    ex7.f(h7bVar42.a).k(226, new Object[0]);
                                                                    return;
                                                                case 1:
                                                                    int i8 = fk0Var2.a;
                                                                    if (i8 != 0) {
                                                                        h7b.c("BILLING_".concat(ck0.i(i8)));
                                                                        return;
                                                                    }
                                                                    if (list2 != null) {
                                                                        for (int i9 = 0; i9 < list2.size(); i9++) {
                                                                            zy8 zy8Var2 = (zy8) list2.get(i9);
                                                                            int i10 = 0;
                                                                            while (true) {
                                                                                if (i10 < arrayList722.size()) {
                                                                                    if (((etc) arrayList722.get(i10)).store_product.equals(zy8Var2.c)) {
                                                                                        etcVar2 = (etc) arrayList722.get(i10);
                                                                                    } else {
                                                                                        i10++;
                                                                                    }
                                                                                } else {
                                                                                    etcVar2 = null;
                                                                                }
                                                                            }
                                                                            if (etcVar2 != null && (a2 = zy8Var2.a()) != null) {
                                                                                etcVar2.currency = a2.c;
                                                                                etcVar2.amount = (long) (Math.pow(10.0d, ck0.h().g(etcVar2.currency)) * (a2.b / 1000000.0d));
                                                                                etcVar2.loadingStorePrice = false;
                                                                            }
                                                                        }
                                                                    }
                                                                    if (h7bVar42.p != null) {
                                                                        for (int i11 = 0; i11 < h7bVar42.p.size(); i11++) {
                                                                            etc etcVar3 = (etc) h7bVar42.p.get(i11);
                                                                            if (etcVar3 != null && etcVar3.loadingStorePrice) {
                                                                                etcVar3.missingStorePrice = true;
                                                                            }
                                                                        }
                                                                    }
                                                                    ex7.f(h7bVar42.a).k(227, new Object[0]);
                                                                    return;
                                                                default:
                                                                    int i12 = fk0Var2.a;
                                                                    if (i12 != 0) {
                                                                        h7b.c("BILLING_".concat(ck0.i(i12)));
                                                                        return;
                                                                    }
                                                                    if (list2 != null) {
                                                                        int i13 = 0;
                                                                        while (i13 < list2.size()) {
                                                                            zy8 zy8Var3 = (zy8) list2.get(i13);
                                                                            int i14 = 0;
                                                                            while (true) {
                                                                                if (i14 < arrayList722.size()) {
                                                                                    if (((mtc) arrayList722.get(i14)).store_product.equals(zy8Var3.c)) {
                                                                                        mtcVar2 = (mtc) arrayList722.get(i14);
                                                                                    } else {
                                                                                        i14++;
                                                                                    }
                                                                                } else {
                                                                                    mtcVar2 = null;
                                                                                }
                                                                            }
                                                                            if (mtcVar2 != null && (a3 = zy8Var3.a()) != null) {
                                                                                mtcVar2.currency = a3.c;
                                                                                d = d2;
                                                                                mtcVar2.amount = (long) (Math.pow(10.0d, ck0.h().g(mtcVar2.currency)) * (a3.b / d2));
                                                                                mtcVar2.loadingStorePrice = false;
                                                                            } else {
                                                                                d = d2;
                                                                            }
                                                                            i13++;
                                                                            d2 = d;
                                                                        }
                                                                    }
                                                                    if (h7bVar42.j != null) {
                                                                        for (int i15 = 0; i15 < h7bVar42.j.size(); i15++) {
                                                                            mtc mtcVar22 = (mtc) h7bVar42.j.get(i15);
                                                                            if (mtcVar22 != null && mtcVar22.loadingStorePrice) {
                                                                                mtcVar22.missingStorePrice = true;
                                                                            }
                                                                        }
                                                                    }
                                                                    ex7.f(h7bVar42.a).k(225, new Object[0]);
                                                                    return;
                                                            }
                                                        }
                                                    });
                                                    return;
                                                case 1:
                                                    final h7b h7bVar4 = h7bVar2;
                                                    final ArrayList arrayList72 = arrayList42;
                                                    nm.h3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            dtc dtcVar2;
                                                            wy8 a;
                                                            etc etcVar2;
                                                            wy8 a2;
                                                            mtc mtcVar2;
                                                            double d;
                                                            wy8 a3;
                                                            byte b3 = r5;
                                                            double d2 = 1000000.0d;
                                                            ArrayList arrayList722 = arrayList72;
                                                            List list2 = list;
                                                            fk0 fk0Var2 = fk0Var;
                                                            h7b h7bVar42 = h7bVar4;
                                                            switch (b3) {
                                                                case 0:
                                                                    int i42 = fk0Var2.a;
                                                                    if (i42 != 0) {
                                                                        h7b.c("BILLING_".concat(ck0.i(i42)));
                                                                        return;
                                                                    }
                                                                    if (list2 != null) {
                                                                        for (int i52 = 0; i52 < list2.size(); i52++) {
                                                                            zy8 zy8Var = (zy8) list2.get(i52);
                                                                            int i6 = 0;
                                                                            while (true) {
                                                                                if (i6 < arrayList722.size()) {
                                                                                    if (((dtc) arrayList722.get(i6)).store_product.equals(zy8Var.c)) {
                                                                                        dtcVar2 = (dtc) arrayList722.get(i6);
                                                                                    } else {
                                                                                        i6++;
                                                                                    }
                                                                                } else {
                                                                                    dtcVar2 = null;
                                                                                }
                                                                            }
                                                                            if (dtcVar2 != null && (a = zy8Var.a()) != null) {
                                                                                dtcVar2.currency = a.c;
                                                                                dtcVar2.amount = (long) (Math.pow(10.0d, ck0.h().g(dtcVar2.currency)) * (a.b / 1000000.0d));
                                                                                dtcVar2.loadingStorePrice = false;
                                                                            }
                                                                        }
                                                                    }
                                                                    if (h7bVar42.m != null) {
                                                                        for (int i7 = 0; i7 < h7bVar42.m.size(); i7++) {
                                                                            dtc dtcVar22 = (dtc) h7bVar42.m.get(i7);
                                                                            if (dtcVar22 != null && dtcVar22.loadingStorePrice) {
                                                                                dtcVar22.missingStorePrice = true;
                                                                            }
                                                                        }
                                                                    }
                                                                    ex7.f(h7bVar42.a).k(226, new Object[0]);
                                                                    return;
                                                                case 1:
                                                                    int i8 = fk0Var2.a;
                                                                    if (i8 != 0) {
                                                                        h7b.c("BILLING_".concat(ck0.i(i8)));
                                                                        return;
                                                                    }
                                                                    if (list2 != null) {
                                                                        for (int i9 = 0; i9 < list2.size(); i9++) {
                                                                            zy8 zy8Var2 = (zy8) list2.get(i9);
                                                                            int i10 = 0;
                                                                            while (true) {
                                                                                if (i10 < arrayList722.size()) {
                                                                                    if (((etc) arrayList722.get(i10)).store_product.equals(zy8Var2.c)) {
                                                                                        etcVar2 = (etc) arrayList722.get(i10);
                                                                                    } else {
                                                                                        i10++;
                                                                                    }
                                                                                } else {
                                                                                    etcVar2 = null;
                                                                                }
                                                                            }
                                                                            if (etcVar2 != null && (a2 = zy8Var2.a()) != null) {
                                                                                etcVar2.currency = a2.c;
                                                                                etcVar2.amount = (long) (Math.pow(10.0d, ck0.h().g(etcVar2.currency)) * (a2.b / 1000000.0d));
                                                                                etcVar2.loadingStorePrice = false;
                                                                            }
                                                                        }
                                                                    }
                                                                    if (h7bVar42.p != null) {
                                                                        for (int i11 = 0; i11 < h7bVar42.p.size(); i11++) {
                                                                            etc etcVar3 = (etc) h7bVar42.p.get(i11);
                                                                            if (etcVar3 != null && etcVar3.loadingStorePrice) {
                                                                                etcVar3.missingStorePrice = true;
                                                                            }
                                                                        }
                                                                    }
                                                                    ex7.f(h7bVar42.a).k(227, new Object[0]);
                                                                    return;
                                                                default:
                                                                    int i12 = fk0Var2.a;
                                                                    if (i12 != 0) {
                                                                        h7b.c("BILLING_".concat(ck0.i(i12)));
                                                                        return;
                                                                    }
                                                                    if (list2 != null) {
                                                                        int i13 = 0;
                                                                        while (i13 < list2.size()) {
                                                                            zy8 zy8Var3 = (zy8) list2.get(i13);
                                                                            int i14 = 0;
                                                                            while (true) {
                                                                                if (i14 < arrayList722.size()) {
                                                                                    if (((mtc) arrayList722.get(i14)).store_product.equals(zy8Var3.c)) {
                                                                                        mtcVar2 = (mtc) arrayList722.get(i14);
                                                                                    } else {
                                                                                        i14++;
                                                                                    }
                                                                                } else {
                                                                                    mtcVar2 = null;
                                                                                }
                                                                            }
                                                                            if (mtcVar2 != null && (a3 = zy8Var3.a()) != null) {
                                                                                mtcVar2.currency = a3.c;
                                                                                d = d2;
                                                                                mtcVar2.amount = (long) (Math.pow(10.0d, ck0.h().g(mtcVar2.currency)) * (a3.b / d2));
                                                                                mtcVar2.loadingStorePrice = false;
                                                                            } else {
                                                                                d = d2;
                                                                            }
                                                                            i13++;
                                                                            d2 = d;
                                                                        }
                                                                    }
                                                                    if (h7bVar42.j != null) {
                                                                        for (int i15 = 0; i15 < h7bVar42.j.size(); i15++) {
                                                                            mtc mtcVar22 = (mtc) h7bVar42.j.get(i15);
                                                                            if (mtcVar22 != null && mtcVar22.loadingStorePrice) {
                                                                                mtcVar22.missingStorePrice = true;
                                                                            }
                                                                        }
                                                                    }
                                                                    ex7.f(h7bVar42.a).k(225, new Object[0]);
                                                                    return;
                                                            }
                                                        }
                                                    });
                                                    return;
                                                default:
                                                    final h7b h7bVar5 = h7bVar2;
                                                    final ArrayList arrayList82 = arrayList42;
                                                    nm.h3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            dtc dtcVar2;
                                                            wy8 a;
                                                            etc etcVar2;
                                                            wy8 a2;
                                                            mtc mtcVar2;
                                                            double d;
                                                            wy8 a3;
                                                            byte b3 = r5;
                                                            double d2 = 1000000.0d;
                                                            ArrayList arrayList722 = arrayList82;
                                                            List list2 = list;
                                                            fk0 fk0Var2 = fk0Var;
                                                            h7b h7bVar42 = h7bVar5;
                                                            switch (b3) {
                                                                case 0:
                                                                    int i42 = fk0Var2.a;
                                                                    if (i42 != 0) {
                                                                        h7b.c("BILLING_".concat(ck0.i(i42)));
                                                                        return;
                                                                    }
                                                                    if (list2 != null) {
                                                                        for (int i52 = 0; i52 < list2.size(); i52++) {
                                                                            zy8 zy8Var = (zy8) list2.get(i52);
                                                                            int i6 = 0;
                                                                            while (true) {
                                                                                if (i6 < arrayList722.size()) {
                                                                                    if (((dtc) arrayList722.get(i6)).store_product.equals(zy8Var.c)) {
                                                                                        dtcVar2 = (dtc) arrayList722.get(i6);
                                                                                    } else {
                                                                                        i6++;
                                                                                    }
                                                                                } else {
                                                                                    dtcVar2 = null;
                                                                                }
                                                                            }
                                                                            if (dtcVar2 != null && (a = zy8Var.a()) != null) {
                                                                                dtcVar2.currency = a.c;
                                                                                dtcVar2.amount = (long) (Math.pow(10.0d, ck0.h().g(dtcVar2.currency)) * (a.b / 1000000.0d));
                                                                                dtcVar2.loadingStorePrice = false;
                                                                            }
                                                                        }
                                                                    }
                                                                    if (h7bVar42.m != null) {
                                                                        for (int i7 = 0; i7 < h7bVar42.m.size(); i7++) {
                                                                            dtc dtcVar22 = (dtc) h7bVar42.m.get(i7);
                                                                            if (dtcVar22 != null && dtcVar22.loadingStorePrice) {
                                                                                dtcVar22.missingStorePrice = true;
                                                                            }
                                                                        }
                                                                    }
                                                                    ex7.f(h7bVar42.a).k(226, new Object[0]);
                                                                    return;
                                                                case 1:
                                                                    int i8 = fk0Var2.a;
                                                                    if (i8 != 0) {
                                                                        h7b.c("BILLING_".concat(ck0.i(i8)));
                                                                        return;
                                                                    }
                                                                    if (list2 != null) {
                                                                        for (int i9 = 0; i9 < list2.size(); i9++) {
                                                                            zy8 zy8Var2 = (zy8) list2.get(i9);
                                                                            int i10 = 0;
                                                                            while (true) {
                                                                                if (i10 < arrayList722.size()) {
                                                                                    if (((etc) arrayList722.get(i10)).store_product.equals(zy8Var2.c)) {
                                                                                        etcVar2 = (etc) arrayList722.get(i10);
                                                                                    } else {
                                                                                        i10++;
                                                                                    }
                                                                                } else {
                                                                                    etcVar2 = null;
                                                                                }
                                                                            }
                                                                            if (etcVar2 != null && (a2 = zy8Var2.a()) != null) {
                                                                                etcVar2.currency = a2.c;
                                                                                etcVar2.amount = (long) (Math.pow(10.0d, ck0.h().g(etcVar2.currency)) * (a2.b / 1000000.0d));
                                                                                etcVar2.loadingStorePrice = false;
                                                                            }
                                                                        }
                                                                    }
                                                                    if (h7bVar42.p != null) {
                                                                        for (int i11 = 0; i11 < h7bVar42.p.size(); i11++) {
                                                                            etc etcVar3 = (etc) h7bVar42.p.get(i11);
                                                                            if (etcVar3 != null && etcVar3.loadingStorePrice) {
                                                                                etcVar3.missingStorePrice = true;
                                                                            }
                                                                        }
                                                                    }
                                                                    ex7.f(h7bVar42.a).k(227, new Object[0]);
                                                                    return;
                                                                default:
                                                                    int i12 = fk0Var2.a;
                                                                    if (i12 != 0) {
                                                                        h7b.c("BILLING_".concat(ck0.i(i12)));
                                                                        return;
                                                                    }
                                                                    if (list2 != null) {
                                                                        int i13 = 0;
                                                                        while (i13 < list2.size()) {
                                                                            zy8 zy8Var3 = (zy8) list2.get(i13);
                                                                            int i14 = 0;
                                                                            while (true) {
                                                                                if (i14 < arrayList722.size()) {
                                                                                    if (((mtc) arrayList722.get(i14)).store_product.equals(zy8Var3.c)) {
                                                                                        mtcVar2 = (mtc) arrayList722.get(i14);
                                                                                    } else {
                                                                                        i14++;
                                                                                    }
                                                                                } else {
                                                                                    mtcVar2 = null;
                                                                                }
                                                                            }
                                                                            if (mtcVar2 != null && (a3 = zy8Var3.a()) != null) {
                                                                                mtcVar2.currency = a3.c;
                                                                                d = d2;
                                                                                mtcVar2.amount = (long) (Math.pow(10.0d, ck0.h().g(mtcVar2.currency)) * (a3.b / d2));
                                                                                mtcVar2.loadingStorePrice = false;
                                                                            } else {
                                                                                d = d2;
                                                                            }
                                                                            i13++;
                                                                            d2 = d;
                                                                        }
                                                                    }
                                                                    if (h7bVar42.j != null) {
                                                                        for (int i15 = 0; i15 < h7bVar42.j.size(); i15++) {
                                                                            mtc mtcVar22 = (mtc) h7bVar42.j.get(i15);
                                                                            if (mtcVar22 != null && mtcVar22.loadingStorePrice) {
                                                                                mtcVar22.missingStorePrice = true;
                                                                            }
                                                                        }
                                                                    }
                                                                    ex7.f(h7bVar42.a).k(225, new Object[0]);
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
                                        obj4.a = ((dtc) arrayList42.get(i22)).store_product;
                                        arrayList72.add(obj4.a());
                                        i22++;
                                    }
                                    ck0.h().o(arrayList72, new bk0() {
                                        @Override
                                        public final void e(final fk0 fk0Var, final List list) {
                                            switch (r3) {
                                                case 0:
                                                    final h7b h7bVar3 = h7bVar2;
                                                    final ArrayList arrayList622 = arrayList42;
                                                    nm.h3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            dtc dtcVar2;
                                                            wy8 a;
                                                            etc etcVar2;
                                                            wy8 a2;
                                                            mtc mtcVar2;
                                                            double d;
                                                            wy8 a3;
                                                            byte b3 = r5;
                                                            double d2 = 1000000.0d;
                                                            ArrayList arrayList722 = arrayList622;
                                                            List list2 = list;
                                                            fk0 fk0Var2 = fk0Var;
                                                            h7b h7bVar42 = h7bVar3;
                                                            switch (b3) {
                                                                case 0:
                                                                    int i42 = fk0Var2.a;
                                                                    if (i42 != 0) {
                                                                        h7b.c("BILLING_".concat(ck0.i(i42)));
                                                                        return;
                                                                    }
                                                                    if (list2 != null) {
                                                                        for (int i52 = 0; i52 < list2.size(); i52++) {
                                                                            zy8 zy8Var = (zy8) list2.get(i52);
                                                                            int i6 = 0;
                                                                            while (true) {
                                                                                if (i6 < arrayList722.size()) {
                                                                                    if (((dtc) arrayList722.get(i6)).store_product.equals(zy8Var.c)) {
                                                                                        dtcVar2 = (dtc) arrayList722.get(i6);
                                                                                    } else {
                                                                                        i6++;
                                                                                    }
                                                                                } else {
                                                                                    dtcVar2 = null;
                                                                                }
                                                                            }
                                                                            if (dtcVar2 != null && (a = zy8Var.a()) != null) {
                                                                                dtcVar2.currency = a.c;
                                                                                dtcVar2.amount = (long) (Math.pow(10.0d, ck0.h().g(dtcVar2.currency)) * (a.b / 1000000.0d));
                                                                                dtcVar2.loadingStorePrice = false;
                                                                            }
                                                                        }
                                                                    }
                                                                    if (h7bVar42.m != null) {
                                                                        for (int i7 = 0; i7 < h7bVar42.m.size(); i7++) {
                                                                            dtc dtcVar22 = (dtc) h7bVar42.m.get(i7);
                                                                            if (dtcVar22 != null && dtcVar22.loadingStorePrice) {
                                                                                dtcVar22.missingStorePrice = true;
                                                                            }
                                                                        }
                                                                    }
                                                                    ex7.f(h7bVar42.a).k(226, new Object[0]);
                                                                    return;
                                                                case 1:
                                                                    int i8 = fk0Var2.a;
                                                                    if (i8 != 0) {
                                                                        h7b.c("BILLING_".concat(ck0.i(i8)));
                                                                        return;
                                                                    }
                                                                    if (list2 != null) {
                                                                        for (int i9 = 0; i9 < list2.size(); i9++) {
                                                                            zy8 zy8Var2 = (zy8) list2.get(i9);
                                                                            int i10 = 0;
                                                                            while (true) {
                                                                                if (i10 < arrayList722.size()) {
                                                                                    if (((etc) arrayList722.get(i10)).store_product.equals(zy8Var2.c)) {
                                                                                        etcVar2 = (etc) arrayList722.get(i10);
                                                                                    } else {
                                                                                        i10++;
                                                                                    }
                                                                                } else {
                                                                                    etcVar2 = null;
                                                                                }
                                                                            }
                                                                            if (etcVar2 != null && (a2 = zy8Var2.a()) != null) {
                                                                                etcVar2.currency = a2.c;
                                                                                etcVar2.amount = (long) (Math.pow(10.0d, ck0.h().g(etcVar2.currency)) * (a2.b / 1000000.0d));
                                                                                etcVar2.loadingStorePrice = false;
                                                                            }
                                                                        }
                                                                    }
                                                                    if (h7bVar42.p != null) {
                                                                        for (int i11 = 0; i11 < h7bVar42.p.size(); i11++) {
                                                                            etc etcVar3 = (etc) h7bVar42.p.get(i11);
                                                                            if (etcVar3 != null && etcVar3.loadingStorePrice) {
                                                                                etcVar3.missingStorePrice = true;
                                                                            }
                                                                        }
                                                                    }
                                                                    ex7.f(h7bVar42.a).k(227, new Object[0]);
                                                                    return;
                                                                default:
                                                                    int i12 = fk0Var2.a;
                                                                    if (i12 != 0) {
                                                                        h7b.c("BILLING_".concat(ck0.i(i12)));
                                                                        return;
                                                                    }
                                                                    if (list2 != null) {
                                                                        int i13 = 0;
                                                                        while (i13 < list2.size()) {
                                                                            zy8 zy8Var3 = (zy8) list2.get(i13);
                                                                            int i14 = 0;
                                                                            while (true) {
                                                                                if (i14 < arrayList722.size()) {
                                                                                    if (((mtc) arrayList722.get(i14)).store_product.equals(zy8Var3.c)) {
                                                                                        mtcVar2 = (mtc) arrayList722.get(i14);
                                                                                    } else {
                                                                                        i14++;
                                                                                    }
                                                                                } else {
                                                                                    mtcVar2 = null;
                                                                                }
                                                                            }
                                                                            if (mtcVar2 != null && (a3 = zy8Var3.a()) != null) {
                                                                                mtcVar2.currency = a3.c;
                                                                                d = d2;
                                                                                mtcVar2.amount = (long) (Math.pow(10.0d, ck0.h().g(mtcVar2.currency)) * (a3.b / d2));
                                                                                mtcVar2.loadingStorePrice = false;
                                                                            } else {
                                                                                d = d2;
                                                                            }
                                                                            i13++;
                                                                            d2 = d;
                                                                        }
                                                                    }
                                                                    if (h7bVar42.j != null) {
                                                                        for (int i15 = 0; i15 < h7bVar42.j.size(); i15++) {
                                                                            mtc mtcVar22 = (mtc) h7bVar42.j.get(i15);
                                                                            if (mtcVar22 != null && mtcVar22.loadingStorePrice) {
                                                                                mtcVar22.missingStorePrice = true;
                                                                            }
                                                                        }
                                                                    }
                                                                    ex7.f(h7bVar42.a).k(225, new Object[0]);
                                                                    return;
                                                            }
                                                        }
                                                    });
                                                    return;
                                                case 1:
                                                    final h7b h7bVar4 = h7bVar2;
                                                    final ArrayList arrayList722 = arrayList42;
                                                    nm.h3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            dtc dtcVar2;
                                                            wy8 a;
                                                            etc etcVar2;
                                                            wy8 a2;
                                                            mtc mtcVar2;
                                                            double d;
                                                            wy8 a3;
                                                            byte b3 = r5;
                                                            double d2 = 1000000.0d;
                                                            ArrayList arrayList7222 = arrayList722;
                                                            List list2 = list;
                                                            fk0 fk0Var2 = fk0Var;
                                                            h7b h7bVar42 = h7bVar4;
                                                            switch (b3) {
                                                                case 0:
                                                                    int i42 = fk0Var2.a;
                                                                    if (i42 != 0) {
                                                                        h7b.c("BILLING_".concat(ck0.i(i42)));
                                                                        return;
                                                                    }
                                                                    if (list2 != null) {
                                                                        for (int i52 = 0; i52 < list2.size(); i52++) {
                                                                            zy8 zy8Var = (zy8) list2.get(i52);
                                                                            int i6 = 0;
                                                                            while (true) {
                                                                                if (i6 < arrayList7222.size()) {
                                                                                    if (((dtc) arrayList7222.get(i6)).store_product.equals(zy8Var.c)) {
                                                                                        dtcVar2 = (dtc) arrayList7222.get(i6);
                                                                                    } else {
                                                                                        i6++;
                                                                                    }
                                                                                } else {
                                                                                    dtcVar2 = null;
                                                                                }
                                                                            }
                                                                            if (dtcVar2 != null && (a = zy8Var.a()) != null) {
                                                                                dtcVar2.currency = a.c;
                                                                                dtcVar2.amount = (long) (Math.pow(10.0d, ck0.h().g(dtcVar2.currency)) * (a.b / 1000000.0d));
                                                                                dtcVar2.loadingStorePrice = false;
                                                                            }
                                                                        }
                                                                    }
                                                                    if (h7bVar42.m != null) {
                                                                        for (int i7 = 0; i7 < h7bVar42.m.size(); i7++) {
                                                                            dtc dtcVar22 = (dtc) h7bVar42.m.get(i7);
                                                                            if (dtcVar22 != null && dtcVar22.loadingStorePrice) {
                                                                                dtcVar22.missingStorePrice = true;
                                                                            }
                                                                        }
                                                                    }
                                                                    ex7.f(h7bVar42.a).k(226, new Object[0]);
                                                                    return;
                                                                case 1:
                                                                    int i8 = fk0Var2.a;
                                                                    if (i8 != 0) {
                                                                        h7b.c("BILLING_".concat(ck0.i(i8)));
                                                                        return;
                                                                    }
                                                                    if (list2 != null) {
                                                                        for (int i9 = 0; i9 < list2.size(); i9++) {
                                                                            zy8 zy8Var2 = (zy8) list2.get(i9);
                                                                            int i10 = 0;
                                                                            while (true) {
                                                                                if (i10 < arrayList7222.size()) {
                                                                                    if (((etc) arrayList7222.get(i10)).store_product.equals(zy8Var2.c)) {
                                                                                        etcVar2 = (etc) arrayList7222.get(i10);
                                                                                    } else {
                                                                                        i10++;
                                                                                    }
                                                                                } else {
                                                                                    etcVar2 = null;
                                                                                }
                                                                            }
                                                                            if (etcVar2 != null && (a2 = zy8Var2.a()) != null) {
                                                                                etcVar2.currency = a2.c;
                                                                                etcVar2.amount = (long) (Math.pow(10.0d, ck0.h().g(etcVar2.currency)) * (a2.b / 1000000.0d));
                                                                                etcVar2.loadingStorePrice = false;
                                                                            }
                                                                        }
                                                                    }
                                                                    if (h7bVar42.p != null) {
                                                                        for (int i11 = 0; i11 < h7bVar42.p.size(); i11++) {
                                                                            etc etcVar3 = (etc) h7bVar42.p.get(i11);
                                                                            if (etcVar3 != null && etcVar3.loadingStorePrice) {
                                                                                etcVar3.missingStorePrice = true;
                                                                            }
                                                                        }
                                                                    }
                                                                    ex7.f(h7bVar42.a).k(227, new Object[0]);
                                                                    return;
                                                                default:
                                                                    int i12 = fk0Var2.a;
                                                                    if (i12 != 0) {
                                                                        h7b.c("BILLING_".concat(ck0.i(i12)));
                                                                        return;
                                                                    }
                                                                    if (list2 != null) {
                                                                        int i13 = 0;
                                                                        while (i13 < list2.size()) {
                                                                            zy8 zy8Var3 = (zy8) list2.get(i13);
                                                                            int i14 = 0;
                                                                            while (true) {
                                                                                if (i14 < arrayList7222.size()) {
                                                                                    if (((mtc) arrayList7222.get(i14)).store_product.equals(zy8Var3.c)) {
                                                                                        mtcVar2 = (mtc) arrayList7222.get(i14);
                                                                                    } else {
                                                                                        i14++;
                                                                                    }
                                                                                } else {
                                                                                    mtcVar2 = null;
                                                                                }
                                                                            }
                                                                            if (mtcVar2 != null && (a3 = zy8Var3.a()) != null) {
                                                                                mtcVar2.currency = a3.c;
                                                                                d = d2;
                                                                                mtcVar2.amount = (long) (Math.pow(10.0d, ck0.h().g(mtcVar2.currency)) * (a3.b / d2));
                                                                                mtcVar2.loadingStorePrice = false;
                                                                            } else {
                                                                                d = d2;
                                                                            }
                                                                            i13++;
                                                                            d2 = d;
                                                                        }
                                                                    }
                                                                    if (h7bVar42.j != null) {
                                                                        for (int i15 = 0; i15 < h7bVar42.j.size(); i15++) {
                                                                            mtc mtcVar22 = (mtc) h7bVar42.j.get(i15);
                                                                            if (mtcVar22 != null && mtcVar22.loadingStorePrice) {
                                                                                mtcVar22.missingStorePrice = true;
                                                                            }
                                                                        }
                                                                    }
                                                                    ex7.f(h7bVar42.a).k(225, new Object[0]);
                                                                    return;
                                                            }
                                                        }
                                                    });
                                                    return;
                                                default:
                                                    final h7b h7bVar5 = h7bVar2;
                                                    final ArrayList arrayList82 = arrayList42;
                                                    nm.h3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            dtc dtcVar2;
                                                            wy8 a;
                                                            etc etcVar2;
                                                            wy8 a2;
                                                            mtc mtcVar2;
                                                            double d;
                                                            wy8 a3;
                                                            byte b3 = r5;
                                                            double d2 = 1000000.0d;
                                                            ArrayList arrayList7222 = arrayList82;
                                                            List list2 = list;
                                                            fk0 fk0Var2 = fk0Var;
                                                            h7b h7bVar42 = h7bVar5;
                                                            switch (b3) {
                                                                case 0:
                                                                    int i42 = fk0Var2.a;
                                                                    if (i42 != 0) {
                                                                        h7b.c("BILLING_".concat(ck0.i(i42)));
                                                                        return;
                                                                    }
                                                                    if (list2 != null) {
                                                                        for (int i52 = 0; i52 < list2.size(); i52++) {
                                                                            zy8 zy8Var = (zy8) list2.get(i52);
                                                                            int i6 = 0;
                                                                            while (true) {
                                                                                if (i6 < arrayList7222.size()) {
                                                                                    if (((dtc) arrayList7222.get(i6)).store_product.equals(zy8Var.c)) {
                                                                                        dtcVar2 = (dtc) arrayList7222.get(i6);
                                                                                    } else {
                                                                                        i6++;
                                                                                    }
                                                                                } else {
                                                                                    dtcVar2 = null;
                                                                                }
                                                                            }
                                                                            if (dtcVar2 != null && (a = zy8Var.a()) != null) {
                                                                                dtcVar2.currency = a.c;
                                                                                dtcVar2.amount = (long) (Math.pow(10.0d, ck0.h().g(dtcVar2.currency)) * (a.b / 1000000.0d));
                                                                                dtcVar2.loadingStorePrice = false;
                                                                            }
                                                                        }
                                                                    }
                                                                    if (h7bVar42.m != null) {
                                                                        for (int i7 = 0; i7 < h7bVar42.m.size(); i7++) {
                                                                            dtc dtcVar22 = (dtc) h7bVar42.m.get(i7);
                                                                            if (dtcVar22 != null && dtcVar22.loadingStorePrice) {
                                                                                dtcVar22.missingStorePrice = true;
                                                                            }
                                                                        }
                                                                    }
                                                                    ex7.f(h7bVar42.a).k(226, new Object[0]);
                                                                    return;
                                                                case 1:
                                                                    int i8 = fk0Var2.a;
                                                                    if (i8 != 0) {
                                                                        h7b.c("BILLING_".concat(ck0.i(i8)));
                                                                        return;
                                                                    }
                                                                    if (list2 != null) {
                                                                        for (int i9 = 0; i9 < list2.size(); i9++) {
                                                                            zy8 zy8Var2 = (zy8) list2.get(i9);
                                                                            int i10 = 0;
                                                                            while (true) {
                                                                                if (i10 < arrayList7222.size()) {
                                                                                    if (((etc) arrayList7222.get(i10)).store_product.equals(zy8Var2.c)) {
                                                                                        etcVar2 = (etc) arrayList7222.get(i10);
                                                                                    } else {
                                                                                        i10++;
                                                                                    }
                                                                                } else {
                                                                                    etcVar2 = null;
                                                                                }
                                                                            }
                                                                            if (etcVar2 != null && (a2 = zy8Var2.a()) != null) {
                                                                                etcVar2.currency = a2.c;
                                                                                etcVar2.amount = (long) (Math.pow(10.0d, ck0.h().g(etcVar2.currency)) * (a2.b / 1000000.0d));
                                                                                etcVar2.loadingStorePrice = false;
                                                                            }
                                                                        }
                                                                    }
                                                                    if (h7bVar42.p != null) {
                                                                        for (int i11 = 0; i11 < h7bVar42.p.size(); i11++) {
                                                                            etc etcVar3 = (etc) h7bVar42.p.get(i11);
                                                                            if (etcVar3 != null && etcVar3.loadingStorePrice) {
                                                                                etcVar3.missingStorePrice = true;
                                                                            }
                                                                        }
                                                                    }
                                                                    ex7.f(h7bVar42.a).k(227, new Object[0]);
                                                                    return;
                                                                default:
                                                                    int i12 = fk0Var2.a;
                                                                    if (i12 != 0) {
                                                                        h7b.c("BILLING_".concat(ck0.i(i12)));
                                                                        return;
                                                                    }
                                                                    if (list2 != null) {
                                                                        int i13 = 0;
                                                                        while (i13 < list2.size()) {
                                                                            zy8 zy8Var3 = (zy8) list2.get(i13);
                                                                            int i14 = 0;
                                                                            while (true) {
                                                                                if (i14 < arrayList7222.size()) {
                                                                                    if (((mtc) arrayList7222.get(i14)).store_product.equals(zy8Var3.c)) {
                                                                                        mtcVar2 = (mtc) arrayList7222.get(i14);
                                                                                    } else {
                                                                                        i14++;
                                                                                    }
                                                                                } else {
                                                                                    mtcVar2 = null;
                                                                                }
                                                                            }
                                                                            if (mtcVar2 != null && (a3 = zy8Var3.a()) != null) {
                                                                                mtcVar2.currency = a3.c;
                                                                                d = d2;
                                                                                mtcVar2.amount = (long) (Math.pow(10.0d, ck0.h().g(mtcVar2.currency)) * (a3.b / d2));
                                                                                mtcVar2.loadingStorePrice = false;
                                                                            } else {
                                                                                d = d2;
                                                                            }
                                                                            i13++;
                                                                            d2 = d;
                                                                        }
                                                                    }
                                                                    if (h7bVar42.j != null) {
                                                                        for (int i15 = 0; i15 < h7bVar42.j.size(); i15++) {
                                                                            mtc mtcVar22 = (mtc) h7bVar42.j.get(i15);
                                                                            if (mtcVar22 != null && mtcVar22.loadingStorePrice) {
                                                                                mtcVar22.missingStorePrice = true;
                                                                            }
                                                                        }
                                                                    }
                                                                    ex7.f(h7bVar42.a).k(225, new Object[0]);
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
                mk7.w1(h7bVar.a).d4((y1d) tLObject, false);
                return;
        }
    }
}
