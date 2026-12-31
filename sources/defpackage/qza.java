package defpackage;

import java.util.ArrayList;
import java.util.List;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;
public final class qza implements Runnable {
    public final byte a;
    public final l0b b;
    public final TLObject c;

    public qza(l0b l0bVar, TLObject tLObject, byte b) {
        this.a = b;
        this.b = l0bVar;
        this.c = tLObject;
    }

    @Override
    public final void run() {
        byte b = this.a;
        boolean z = true;
        TLObject tLObject = this.c;
        final l0b l0bVar = this.b;
        switch (b) {
            case 0:
                int i = l0bVar.a;
                l0bVar.x = false;
                if (tLObject instanceof trd) {
                    trd trdVar = (trd) tLObject;
                    gg7.w1(i).o4(trdVar.users, false);
                    gg7.w1(i).h4(trdVar.chats, false);
                    l0bVar.v.addAll(trdVar.subscriptions);
                    if ((trdVar.flags & 4) != 0) {
                        z = false;
                    }
                    l0bVar.y = z;
                    l0bVar.w = trdVar.subscriptions_next_offset;
                    l0bVar.j0(trdVar.balance);
                    ws7.f(i).k(230, new Object[0]);
                    return;
                }
                return;
            case 1:
                ArrayList arrayList = new ArrayList();
                final ArrayList arrayList2 = new ArrayList();
                if (tLObject instanceof Vector) {
                    ArrayList<T> arrayList3 = ((Vector) tLObject).objects;
                    int size = arrayList3.size();
                    int i2 = 0;
                    while (i2 < size) {
                        Object obj = arrayList3.get(i2);
                        i2++;
                        if (obj instanceof jyc) {
                            jyc jycVar = (jyc) obj;
                            arrayList.add(jycVar);
                            if (jycVar.store_product != null && !n21.b()) {
                                arrayList2.add(jycVar);
                                jycVar.loadingStorePrice = true;
                            }
                        }
                    }
                    l0bVar.i = true;
                }
                l0bVar.j = arrayList;
                l0bVar.h = false;
                ws7.f(l0bVar.a).k(225, new Object[0]);
                if (!arrayList2.isEmpty()) {
                    Runnable runnable = new Runnable() {
                        @Override
                        public final void run() {
                            byte b2 = r3;
                            final ArrayList arrayList4 = arrayList2;
                            final l0b l0bVar2 = l0bVar;
                            int i3 = 0;
                            switch (b2) {
                                case 0:
                                    ArrayList arrayList5 = new ArrayList();
                                    for (int i4 = 0; i4 < arrayList4.size(); i4++) {
                                        ?? obj2 = new Object();
                                        obj2.b = "inapp";
                                        obj2.a = ((byc) arrayList4.get(i4)).store_product;
                                        arrayList5.add(obj2.a());
                                    }
                                    wj0.h().o(arrayList5, new vj0() {
                                        @Override
                                        public final void d(final zj0 zj0Var, final List list) {
                                            switch (r3) {
                                                case 0:
                                                    final l0b l0bVar3 = l0bVar2;
                                                    final ArrayList arrayList6 = arrayList4;
                                                    pm.h3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            ayc aycVar;
                                                            wt8 a;
                                                            byc bycVar;
                                                            wt8 a2;
                                                            jyc jycVar2;
                                                            double d;
                                                            wt8 a3;
                                                            byte b3 = r5;
                                                            double d2 = 1000000.0d;
                                                            ArrayList arrayList7 = arrayList6;
                                                            List list2 = list;
                                                            zj0 zj0Var2 = zj0Var;
                                                            l0b l0bVar4 = l0bVar3;
                                                            switch (b3) {
                                                                case 0:
                                                                    int i5 = zj0Var2.a;
                                                                    if (i5 != 0) {
                                                                        l0b.c("BILLING_".concat(wj0.i(i5)));
                                                                        return;
                                                                    }
                                                                    if (list2 != null) {
                                                                        for (int i6 = 0; i6 < list2.size(); i6++) {
                                                                            zt8 zt8Var = (zt8) list2.get(i6);
                                                                            int i7 = 0;
                                                                            while (true) {
                                                                                if (i7 < arrayList7.size()) {
                                                                                    if (((ayc) arrayList7.get(i7)).store_product.equals(zt8Var.c)) {
                                                                                        aycVar = (ayc) arrayList7.get(i7);
                                                                                    } else {
                                                                                        i7++;
                                                                                    }
                                                                                } else {
                                                                                    aycVar = null;
                                                                                }
                                                                            }
                                                                            if (aycVar != null && (a = zt8Var.a()) != null) {
                                                                                aycVar.currency = a.c;
                                                                                aycVar.amount = (long) (Math.pow(10.0d, wj0.h().g(aycVar.currency)) * (a.b / 1000000.0d));
                                                                                aycVar.loadingStorePrice = false;
                                                                            }
                                                                        }
                                                                    }
                                                                    if (l0bVar4.m != null) {
                                                                        for (int i8 = 0; i8 < l0bVar4.m.size(); i8++) {
                                                                            ayc aycVar2 = (ayc) l0bVar4.m.get(i8);
                                                                            if (aycVar2 != null && aycVar2.loadingStorePrice) {
                                                                                aycVar2.missingStorePrice = true;
                                                                            }
                                                                        }
                                                                    }
                                                                    ws7.f(l0bVar4.a).k(226, new Object[0]);
                                                                    return;
                                                                case 1:
                                                                    int i9 = zj0Var2.a;
                                                                    if (i9 != 0) {
                                                                        l0b.c("BILLING_".concat(wj0.i(i9)));
                                                                        return;
                                                                    }
                                                                    if (list2 != null) {
                                                                        for (int i10 = 0; i10 < list2.size(); i10++) {
                                                                            zt8 zt8Var2 = (zt8) list2.get(i10);
                                                                            int i11 = 0;
                                                                            while (true) {
                                                                                if (i11 < arrayList7.size()) {
                                                                                    if (((byc) arrayList7.get(i11)).store_product.equals(zt8Var2.c)) {
                                                                                        bycVar = (byc) arrayList7.get(i11);
                                                                                    } else {
                                                                                        i11++;
                                                                                    }
                                                                                } else {
                                                                                    bycVar = null;
                                                                                }
                                                                            }
                                                                            if (bycVar != null && (a2 = zt8Var2.a()) != null) {
                                                                                bycVar.currency = a2.c;
                                                                                bycVar.amount = (long) (Math.pow(10.0d, wj0.h().g(bycVar.currency)) * (a2.b / 1000000.0d));
                                                                                bycVar.loadingStorePrice = false;
                                                                            }
                                                                        }
                                                                    }
                                                                    if (l0bVar4.p != null) {
                                                                        for (int i12 = 0; i12 < l0bVar4.p.size(); i12++) {
                                                                            byc bycVar2 = (byc) l0bVar4.p.get(i12);
                                                                            if (bycVar2 != null && bycVar2.loadingStorePrice) {
                                                                                bycVar2.missingStorePrice = true;
                                                                            }
                                                                        }
                                                                    }
                                                                    ws7.f(l0bVar4.a).k(227, new Object[0]);
                                                                    return;
                                                                default:
                                                                    int i13 = zj0Var2.a;
                                                                    if (i13 != 0) {
                                                                        l0b.c("BILLING_".concat(wj0.i(i13)));
                                                                        return;
                                                                    }
                                                                    if (list2 != null) {
                                                                        int i14 = 0;
                                                                        while (i14 < list2.size()) {
                                                                            zt8 zt8Var3 = (zt8) list2.get(i14);
                                                                            int i15 = 0;
                                                                            while (true) {
                                                                                if (i15 < arrayList7.size()) {
                                                                                    if (((jyc) arrayList7.get(i15)).store_product.equals(zt8Var3.c)) {
                                                                                        jycVar2 = (jyc) arrayList7.get(i15);
                                                                                    } else {
                                                                                        i15++;
                                                                                    }
                                                                                } else {
                                                                                    jycVar2 = null;
                                                                                }
                                                                            }
                                                                            if (jycVar2 != null && (a3 = zt8Var3.a()) != null) {
                                                                                jycVar2.currency = a3.c;
                                                                                d = d2;
                                                                                jycVar2.amount = (long) (Math.pow(10.0d, wj0.h().g(jycVar2.currency)) * (a3.b / d2));
                                                                                jycVar2.loadingStorePrice = false;
                                                                            } else {
                                                                                d = d2;
                                                                            }
                                                                            i14++;
                                                                            d2 = d;
                                                                        }
                                                                    }
                                                                    if (l0bVar4.j != null) {
                                                                        for (int i16 = 0; i16 < l0bVar4.j.size(); i16++) {
                                                                            jyc jycVar3 = (jyc) l0bVar4.j.get(i16);
                                                                            if (jycVar3 != null && jycVar3.loadingStorePrice) {
                                                                                jycVar3.missingStorePrice = true;
                                                                            }
                                                                        }
                                                                    }
                                                                    ws7.f(l0bVar4.a).k(225, new Object[0]);
                                                                    return;
                                                            }
                                                        }
                                                    });
                                                    return;
                                                case 1:
                                                    final l0b l0bVar4 = l0bVar2;
                                                    final ArrayList arrayList7 = arrayList4;
                                                    pm.h3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            ayc aycVar;
                                                            wt8 a;
                                                            byc bycVar;
                                                            wt8 a2;
                                                            jyc jycVar2;
                                                            double d;
                                                            wt8 a3;
                                                            byte b3 = r5;
                                                            double d2 = 1000000.0d;
                                                            ArrayList arrayList72 = arrayList7;
                                                            List list2 = list;
                                                            zj0 zj0Var2 = zj0Var;
                                                            l0b l0bVar42 = l0bVar4;
                                                            switch (b3) {
                                                                case 0:
                                                                    int i5 = zj0Var2.a;
                                                                    if (i5 != 0) {
                                                                        l0b.c("BILLING_".concat(wj0.i(i5)));
                                                                        return;
                                                                    }
                                                                    if (list2 != null) {
                                                                        for (int i6 = 0; i6 < list2.size(); i6++) {
                                                                            zt8 zt8Var = (zt8) list2.get(i6);
                                                                            int i7 = 0;
                                                                            while (true) {
                                                                                if (i7 < arrayList72.size()) {
                                                                                    if (((ayc) arrayList72.get(i7)).store_product.equals(zt8Var.c)) {
                                                                                        aycVar = (ayc) arrayList72.get(i7);
                                                                                    } else {
                                                                                        i7++;
                                                                                    }
                                                                                } else {
                                                                                    aycVar = null;
                                                                                }
                                                                            }
                                                                            if (aycVar != null && (a = zt8Var.a()) != null) {
                                                                                aycVar.currency = a.c;
                                                                                aycVar.amount = (long) (Math.pow(10.0d, wj0.h().g(aycVar.currency)) * (a.b / 1000000.0d));
                                                                                aycVar.loadingStorePrice = false;
                                                                            }
                                                                        }
                                                                    }
                                                                    if (l0bVar42.m != null) {
                                                                        for (int i8 = 0; i8 < l0bVar42.m.size(); i8++) {
                                                                            ayc aycVar2 = (ayc) l0bVar42.m.get(i8);
                                                                            if (aycVar2 != null && aycVar2.loadingStorePrice) {
                                                                                aycVar2.missingStorePrice = true;
                                                                            }
                                                                        }
                                                                    }
                                                                    ws7.f(l0bVar42.a).k(226, new Object[0]);
                                                                    return;
                                                                case 1:
                                                                    int i9 = zj0Var2.a;
                                                                    if (i9 != 0) {
                                                                        l0b.c("BILLING_".concat(wj0.i(i9)));
                                                                        return;
                                                                    }
                                                                    if (list2 != null) {
                                                                        for (int i10 = 0; i10 < list2.size(); i10++) {
                                                                            zt8 zt8Var2 = (zt8) list2.get(i10);
                                                                            int i11 = 0;
                                                                            while (true) {
                                                                                if (i11 < arrayList72.size()) {
                                                                                    if (((byc) arrayList72.get(i11)).store_product.equals(zt8Var2.c)) {
                                                                                        bycVar = (byc) arrayList72.get(i11);
                                                                                    } else {
                                                                                        i11++;
                                                                                    }
                                                                                } else {
                                                                                    bycVar = null;
                                                                                }
                                                                            }
                                                                            if (bycVar != null && (a2 = zt8Var2.a()) != null) {
                                                                                bycVar.currency = a2.c;
                                                                                bycVar.amount = (long) (Math.pow(10.0d, wj0.h().g(bycVar.currency)) * (a2.b / 1000000.0d));
                                                                                bycVar.loadingStorePrice = false;
                                                                            }
                                                                        }
                                                                    }
                                                                    if (l0bVar42.p != null) {
                                                                        for (int i12 = 0; i12 < l0bVar42.p.size(); i12++) {
                                                                            byc bycVar2 = (byc) l0bVar42.p.get(i12);
                                                                            if (bycVar2 != null && bycVar2.loadingStorePrice) {
                                                                                bycVar2.missingStorePrice = true;
                                                                            }
                                                                        }
                                                                    }
                                                                    ws7.f(l0bVar42.a).k(227, new Object[0]);
                                                                    return;
                                                                default:
                                                                    int i13 = zj0Var2.a;
                                                                    if (i13 != 0) {
                                                                        l0b.c("BILLING_".concat(wj0.i(i13)));
                                                                        return;
                                                                    }
                                                                    if (list2 != null) {
                                                                        int i14 = 0;
                                                                        while (i14 < list2.size()) {
                                                                            zt8 zt8Var3 = (zt8) list2.get(i14);
                                                                            int i15 = 0;
                                                                            while (true) {
                                                                                if (i15 < arrayList72.size()) {
                                                                                    if (((jyc) arrayList72.get(i15)).store_product.equals(zt8Var3.c)) {
                                                                                        jycVar2 = (jyc) arrayList72.get(i15);
                                                                                    } else {
                                                                                        i15++;
                                                                                    }
                                                                                } else {
                                                                                    jycVar2 = null;
                                                                                }
                                                                            }
                                                                            if (jycVar2 != null && (a3 = zt8Var3.a()) != null) {
                                                                                jycVar2.currency = a3.c;
                                                                                d = d2;
                                                                                jycVar2.amount = (long) (Math.pow(10.0d, wj0.h().g(jycVar2.currency)) * (a3.b / d2));
                                                                                jycVar2.loadingStorePrice = false;
                                                                            } else {
                                                                                d = d2;
                                                                            }
                                                                            i14++;
                                                                            d2 = d;
                                                                        }
                                                                    }
                                                                    if (l0bVar42.j != null) {
                                                                        for (int i16 = 0; i16 < l0bVar42.j.size(); i16++) {
                                                                            jyc jycVar3 = (jyc) l0bVar42.j.get(i16);
                                                                            if (jycVar3 != null && jycVar3.loadingStorePrice) {
                                                                                jycVar3.missingStorePrice = true;
                                                                            }
                                                                        }
                                                                    }
                                                                    ws7.f(l0bVar42.a).k(225, new Object[0]);
                                                                    return;
                                                            }
                                                        }
                                                    });
                                                    return;
                                                default:
                                                    final l0b l0bVar5 = l0bVar2;
                                                    final ArrayList arrayList8 = arrayList4;
                                                    pm.h3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            ayc aycVar;
                                                            wt8 a;
                                                            byc bycVar;
                                                            wt8 a2;
                                                            jyc jycVar2;
                                                            double d;
                                                            wt8 a3;
                                                            byte b3 = r5;
                                                            double d2 = 1000000.0d;
                                                            ArrayList arrayList72 = arrayList8;
                                                            List list2 = list;
                                                            zj0 zj0Var2 = zj0Var;
                                                            l0b l0bVar42 = l0bVar5;
                                                            switch (b3) {
                                                                case 0:
                                                                    int i5 = zj0Var2.a;
                                                                    if (i5 != 0) {
                                                                        l0b.c("BILLING_".concat(wj0.i(i5)));
                                                                        return;
                                                                    }
                                                                    if (list2 != null) {
                                                                        for (int i6 = 0; i6 < list2.size(); i6++) {
                                                                            zt8 zt8Var = (zt8) list2.get(i6);
                                                                            int i7 = 0;
                                                                            while (true) {
                                                                                if (i7 < arrayList72.size()) {
                                                                                    if (((ayc) arrayList72.get(i7)).store_product.equals(zt8Var.c)) {
                                                                                        aycVar = (ayc) arrayList72.get(i7);
                                                                                    } else {
                                                                                        i7++;
                                                                                    }
                                                                                } else {
                                                                                    aycVar = null;
                                                                                }
                                                                            }
                                                                            if (aycVar != null && (a = zt8Var.a()) != null) {
                                                                                aycVar.currency = a.c;
                                                                                aycVar.amount = (long) (Math.pow(10.0d, wj0.h().g(aycVar.currency)) * (a.b / 1000000.0d));
                                                                                aycVar.loadingStorePrice = false;
                                                                            }
                                                                        }
                                                                    }
                                                                    if (l0bVar42.m != null) {
                                                                        for (int i8 = 0; i8 < l0bVar42.m.size(); i8++) {
                                                                            ayc aycVar2 = (ayc) l0bVar42.m.get(i8);
                                                                            if (aycVar2 != null && aycVar2.loadingStorePrice) {
                                                                                aycVar2.missingStorePrice = true;
                                                                            }
                                                                        }
                                                                    }
                                                                    ws7.f(l0bVar42.a).k(226, new Object[0]);
                                                                    return;
                                                                case 1:
                                                                    int i9 = zj0Var2.a;
                                                                    if (i9 != 0) {
                                                                        l0b.c("BILLING_".concat(wj0.i(i9)));
                                                                        return;
                                                                    }
                                                                    if (list2 != null) {
                                                                        for (int i10 = 0; i10 < list2.size(); i10++) {
                                                                            zt8 zt8Var2 = (zt8) list2.get(i10);
                                                                            int i11 = 0;
                                                                            while (true) {
                                                                                if (i11 < arrayList72.size()) {
                                                                                    if (((byc) arrayList72.get(i11)).store_product.equals(zt8Var2.c)) {
                                                                                        bycVar = (byc) arrayList72.get(i11);
                                                                                    } else {
                                                                                        i11++;
                                                                                    }
                                                                                } else {
                                                                                    bycVar = null;
                                                                                }
                                                                            }
                                                                            if (bycVar != null && (a2 = zt8Var2.a()) != null) {
                                                                                bycVar.currency = a2.c;
                                                                                bycVar.amount = (long) (Math.pow(10.0d, wj0.h().g(bycVar.currency)) * (a2.b / 1000000.0d));
                                                                                bycVar.loadingStorePrice = false;
                                                                            }
                                                                        }
                                                                    }
                                                                    if (l0bVar42.p != null) {
                                                                        for (int i12 = 0; i12 < l0bVar42.p.size(); i12++) {
                                                                            byc bycVar2 = (byc) l0bVar42.p.get(i12);
                                                                            if (bycVar2 != null && bycVar2.loadingStorePrice) {
                                                                                bycVar2.missingStorePrice = true;
                                                                            }
                                                                        }
                                                                    }
                                                                    ws7.f(l0bVar42.a).k(227, new Object[0]);
                                                                    return;
                                                                default:
                                                                    int i13 = zj0Var2.a;
                                                                    if (i13 != 0) {
                                                                        l0b.c("BILLING_".concat(wj0.i(i13)));
                                                                        return;
                                                                    }
                                                                    if (list2 != null) {
                                                                        int i14 = 0;
                                                                        while (i14 < list2.size()) {
                                                                            zt8 zt8Var3 = (zt8) list2.get(i14);
                                                                            int i15 = 0;
                                                                            while (true) {
                                                                                if (i15 < arrayList72.size()) {
                                                                                    if (((jyc) arrayList72.get(i15)).store_product.equals(zt8Var3.c)) {
                                                                                        jycVar2 = (jyc) arrayList72.get(i15);
                                                                                    } else {
                                                                                        i15++;
                                                                                    }
                                                                                } else {
                                                                                    jycVar2 = null;
                                                                                }
                                                                            }
                                                                            if (jycVar2 != null && (a3 = zt8Var3.a()) != null) {
                                                                                jycVar2.currency = a3.c;
                                                                                d = d2;
                                                                                jycVar2.amount = (long) (Math.pow(10.0d, wj0.h().g(jycVar2.currency)) * (a3.b / d2));
                                                                                jycVar2.loadingStorePrice = false;
                                                                            } else {
                                                                                d = d2;
                                                                            }
                                                                            i14++;
                                                                            d2 = d;
                                                                        }
                                                                    }
                                                                    if (l0bVar42.j != null) {
                                                                        for (int i16 = 0; i16 < l0bVar42.j.size(); i16++) {
                                                                            jyc jycVar3 = (jyc) l0bVar42.j.get(i16);
                                                                            if (jycVar3 != null && jycVar3.loadingStorePrice) {
                                                                                jycVar3.missingStorePrice = true;
                                                                            }
                                                                        }
                                                                    }
                                                                    ws7.f(l0bVar42.a).k(225, new Object[0]);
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
                                    while (i3 < arrayList4.size()) {
                                        ?? obj3 = new Object();
                                        obj3.b = "inapp";
                                        obj3.a = ((jyc) arrayList4.get(i3)).store_product;
                                        arrayList6.add(obj3.a());
                                        i3++;
                                    }
                                    wj0.h().o(arrayList6, new vj0() {
                                        @Override
                                        public final void d(final zj0 zj0Var, final List list) {
                                            switch (r3) {
                                                case 0:
                                                    final l0b l0bVar3 = l0bVar2;
                                                    final ArrayList arrayList62 = arrayList4;
                                                    pm.h3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            ayc aycVar;
                                                            wt8 a;
                                                            byc bycVar;
                                                            wt8 a2;
                                                            jyc jycVar2;
                                                            double d;
                                                            wt8 a3;
                                                            byte b3 = r5;
                                                            double d2 = 1000000.0d;
                                                            ArrayList arrayList72 = arrayList62;
                                                            List list2 = list;
                                                            zj0 zj0Var2 = zj0Var;
                                                            l0b l0bVar42 = l0bVar3;
                                                            switch (b3) {
                                                                case 0:
                                                                    int i5 = zj0Var2.a;
                                                                    if (i5 != 0) {
                                                                        l0b.c("BILLING_".concat(wj0.i(i5)));
                                                                        return;
                                                                    }
                                                                    if (list2 != null) {
                                                                        for (int i6 = 0; i6 < list2.size(); i6++) {
                                                                            zt8 zt8Var = (zt8) list2.get(i6);
                                                                            int i7 = 0;
                                                                            while (true) {
                                                                                if (i7 < arrayList72.size()) {
                                                                                    if (((ayc) arrayList72.get(i7)).store_product.equals(zt8Var.c)) {
                                                                                        aycVar = (ayc) arrayList72.get(i7);
                                                                                    } else {
                                                                                        i7++;
                                                                                    }
                                                                                } else {
                                                                                    aycVar = null;
                                                                                }
                                                                            }
                                                                            if (aycVar != null && (a = zt8Var.a()) != null) {
                                                                                aycVar.currency = a.c;
                                                                                aycVar.amount = (long) (Math.pow(10.0d, wj0.h().g(aycVar.currency)) * (a.b / 1000000.0d));
                                                                                aycVar.loadingStorePrice = false;
                                                                            }
                                                                        }
                                                                    }
                                                                    if (l0bVar42.m != null) {
                                                                        for (int i8 = 0; i8 < l0bVar42.m.size(); i8++) {
                                                                            ayc aycVar2 = (ayc) l0bVar42.m.get(i8);
                                                                            if (aycVar2 != null && aycVar2.loadingStorePrice) {
                                                                                aycVar2.missingStorePrice = true;
                                                                            }
                                                                        }
                                                                    }
                                                                    ws7.f(l0bVar42.a).k(226, new Object[0]);
                                                                    return;
                                                                case 1:
                                                                    int i9 = zj0Var2.a;
                                                                    if (i9 != 0) {
                                                                        l0b.c("BILLING_".concat(wj0.i(i9)));
                                                                        return;
                                                                    }
                                                                    if (list2 != null) {
                                                                        for (int i10 = 0; i10 < list2.size(); i10++) {
                                                                            zt8 zt8Var2 = (zt8) list2.get(i10);
                                                                            int i11 = 0;
                                                                            while (true) {
                                                                                if (i11 < arrayList72.size()) {
                                                                                    if (((byc) arrayList72.get(i11)).store_product.equals(zt8Var2.c)) {
                                                                                        bycVar = (byc) arrayList72.get(i11);
                                                                                    } else {
                                                                                        i11++;
                                                                                    }
                                                                                } else {
                                                                                    bycVar = null;
                                                                                }
                                                                            }
                                                                            if (bycVar != null && (a2 = zt8Var2.a()) != null) {
                                                                                bycVar.currency = a2.c;
                                                                                bycVar.amount = (long) (Math.pow(10.0d, wj0.h().g(bycVar.currency)) * (a2.b / 1000000.0d));
                                                                                bycVar.loadingStorePrice = false;
                                                                            }
                                                                        }
                                                                    }
                                                                    if (l0bVar42.p != null) {
                                                                        for (int i12 = 0; i12 < l0bVar42.p.size(); i12++) {
                                                                            byc bycVar2 = (byc) l0bVar42.p.get(i12);
                                                                            if (bycVar2 != null && bycVar2.loadingStorePrice) {
                                                                                bycVar2.missingStorePrice = true;
                                                                            }
                                                                        }
                                                                    }
                                                                    ws7.f(l0bVar42.a).k(227, new Object[0]);
                                                                    return;
                                                                default:
                                                                    int i13 = zj0Var2.a;
                                                                    if (i13 != 0) {
                                                                        l0b.c("BILLING_".concat(wj0.i(i13)));
                                                                        return;
                                                                    }
                                                                    if (list2 != null) {
                                                                        int i14 = 0;
                                                                        while (i14 < list2.size()) {
                                                                            zt8 zt8Var3 = (zt8) list2.get(i14);
                                                                            int i15 = 0;
                                                                            while (true) {
                                                                                if (i15 < arrayList72.size()) {
                                                                                    if (((jyc) arrayList72.get(i15)).store_product.equals(zt8Var3.c)) {
                                                                                        jycVar2 = (jyc) arrayList72.get(i15);
                                                                                    } else {
                                                                                        i15++;
                                                                                    }
                                                                                } else {
                                                                                    jycVar2 = null;
                                                                                }
                                                                            }
                                                                            if (jycVar2 != null && (a3 = zt8Var3.a()) != null) {
                                                                                jycVar2.currency = a3.c;
                                                                                d = d2;
                                                                                jycVar2.amount = (long) (Math.pow(10.0d, wj0.h().g(jycVar2.currency)) * (a3.b / d2));
                                                                                jycVar2.loadingStorePrice = false;
                                                                            } else {
                                                                                d = d2;
                                                                            }
                                                                            i14++;
                                                                            d2 = d;
                                                                        }
                                                                    }
                                                                    if (l0bVar42.j != null) {
                                                                        for (int i16 = 0; i16 < l0bVar42.j.size(); i16++) {
                                                                            jyc jycVar3 = (jyc) l0bVar42.j.get(i16);
                                                                            if (jycVar3 != null && jycVar3.loadingStorePrice) {
                                                                                jycVar3.missingStorePrice = true;
                                                                            }
                                                                        }
                                                                    }
                                                                    ws7.f(l0bVar42.a).k(225, new Object[0]);
                                                                    return;
                                                            }
                                                        }
                                                    });
                                                    return;
                                                case 1:
                                                    final l0b l0bVar4 = l0bVar2;
                                                    final ArrayList arrayList7 = arrayList4;
                                                    pm.h3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            ayc aycVar;
                                                            wt8 a;
                                                            byc bycVar;
                                                            wt8 a2;
                                                            jyc jycVar2;
                                                            double d;
                                                            wt8 a3;
                                                            byte b3 = r5;
                                                            double d2 = 1000000.0d;
                                                            ArrayList arrayList72 = arrayList7;
                                                            List list2 = list;
                                                            zj0 zj0Var2 = zj0Var;
                                                            l0b l0bVar42 = l0bVar4;
                                                            switch (b3) {
                                                                case 0:
                                                                    int i5 = zj0Var2.a;
                                                                    if (i5 != 0) {
                                                                        l0b.c("BILLING_".concat(wj0.i(i5)));
                                                                        return;
                                                                    }
                                                                    if (list2 != null) {
                                                                        for (int i6 = 0; i6 < list2.size(); i6++) {
                                                                            zt8 zt8Var = (zt8) list2.get(i6);
                                                                            int i7 = 0;
                                                                            while (true) {
                                                                                if (i7 < arrayList72.size()) {
                                                                                    if (((ayc) arrayList72.get(i7)).store_product.equals(zt8Var.c)) {
                                                                                        aycVar = (ayc) arrayList72.get(i7);
                                                                                    } else {
                                                                                        i7++;
                                                                                    }
                                                                                } else {
                                                                                    aycVar = null;
                                                                                }
                                                                            }
                                                                            if (aycVar != null && (a = zt8Var.a()) != null) {
                                                                                aycVar.currency = a.c;
                                                                                aycVar.amount = (long) (Math.pow(10.0d, wj0.h().g(aycVar.currency)) * (a.b / 1000000.0d));
                                                                                aycVar.loadingStorePrice = false;
                                                                            }
                                                                        }
                                                                    }
                                                                    if (l0bVar42.m != null) {
                                                                        for (int i8 = 0; i8 < l0bVar42.m.size(); i8++) {
                                                                            ayc aycVar2 = (ayc) l0bVar42.m.get(i8);
                                                                            if (aycVar2 != null && aycVar2.loadingStorePrice) {
                                                                                aycVar2.missingStorePrice = true;
                                                                            }
                                                                        }
                                                                    }
                                                                    ws7.f(l0bVar42.a).k(226, new Object[0]);
                                                                    return;
                                                                case 1:
                                                                    int i9 = zj0Var2.a;
                                                                    if (i9 != 0) {
                                                                        l0b.c("BILLING_".concat(wj0.i(i9)));
                                                                        return;
                                                                    }
                                                                    if (list2 != null) {
                                                                        for (int i10 = 0; i10 < list2.size(); i10++) {
                                                                            zt8 zt8Var2 = (zt8) list2.get(i10);
                                                                            int i11 = 0;
                                                                            while (true) {
                                                                                if (i11 < arrayList72.size()) {
                                                                                    if (((byc) arrayList72.get(i11)).store_product.equals(zt8Var2.c)) {
                                                                                        bycVar = (byc) arrayList72.get(i11);
                                                                                    } else {
                                                                                        i11++;
                                                                                    }
                                                                                } else {
                                                                                    bycVar = null;
                                                                                }
                                                                            }
                                                                            if (bycVar != null && (a2 = zt8Var2.a()) != null) {
                                                                                bycVar.currency = a2.c;
                                                                                bycVar.amount = (long) (Math.pow(10.0d, wj0.h().g(bycVar.currency)) * (a2.b / 1000000.0d));
                                                                                bycVar.loadingStorePrice = false;
                                                                            }
                                                                        }
                                                                    }
                                                                    if (l0bVar42.p != null) {
                                                                        for (int i12 = 0; i12 < l0bVar42.p.size(); i12++) {
                                                                            byc bycVar2 = (byc) l0bVar42.p.get(i12);
                                                                            if (bycVar2 != null && bycVar2.loadingStorePrice) {
                                                                                bycVar2.missingStorePrice = true;
                                                                            }
                                                                        }
                                                                    }
                                                                    ws7.f(l0bVar42.a).k(227, new Object[0]);
                                                                    return;
                                                                default:
                                                                    int i13 = zj0Var2.a;
                                                                    if (i13 != 0) {
                                                                        l0b.c("BILLING_".concat(wj0.i(i13)));
                                                                        return;
                                                                    }
                                                                    if (list2 != null) {
                                                                        int i14 = 0;
                                                                        while (i14 < list2.size()) {
                                                                            zt8 zt8Var3 = (zt8) list2.get(i14);
                                                                            int i15 = 0;
                                                                            while (true) {
                                                                                if (i15 < arrayList72.size()) {
                                                                                    if (((jyc) arrayList72.get(i15)).store_product.equals(zt8Var3.c)) {
                                                                                        jycVar2 = (jyc) arrayList72.get(i15);
                                                                                    } else {
                                                                                        i15++;
                                                                                    }
                                                                                } else {
                                                                                    jycVar2 = null;
                                                                                }
                                                                            }
                                                                            if (jycVar2 != null && (a3 = zt8Var3.a()) != null) {
                                                                                jycVar2.currency = a3.c;
                                                                                d = d2;
                                                                                jycVar2.amount = (long) (Math.pow(10.0d, wj0.h().g(jycVar2.currency)) * (a3.b / d2));
                                                                                jycVar2.loadingStorePrice = false;
                                                                            } else {
                                                                                d = d2;
                                                                            }
                                                                            i14++;
                                                                            d2 = d;
                                                                        }
                                                                    }
                                                                    if (l0bVar42.j != null) {
                                                                        for (int i16 = 0; i16 < l0bVar42.j.size(); i16++) {
                                                                            jyc jycVar3 = (jyc) l0bVar42.j.get(i16);
                                                                            if (jycVar3 != null && jycVar3.loadingStorePrice) {
                                                                                jycVar3.missingStorePrice = true;
                                                                            }
                                                                        }
                                                                    }
                                                                    ws7.f(l0bVar42.a).k(225, new Object[0]);
                                                                    return;
                                                            }
                                                        }
                                                    });
                                                    return;
                                                default:
                                                    final l0b l0bVar5 = l0bVar2;
                                                    final ArrayList arrayList8 = arrayList4;
                                                    pm.h3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            ayc aycVar;
                                                            wt8 a;
                                                            byc bycVar;
                                                            wt8 a2;
                                                            jyc jycVar2;
                                                            double d;
                                                            wt8 a3;
                                                            byte b3 = r5;
                                                            double d2 = 1000000.0d;
                                                            ArrayList arrayList72 = arrayList8;
                                                            List list2 = list;
                                                            zj0 zj0Var2 = zj0Var;
                                                            l0b l0bVar42 = l0bVar5;
                                                            switch (b3) {
                                                                case 0:
                                                                    int i5 = zj0Var2.a;
                                                                    if (i5 != 0) {
                                                                        l0b.c("BILLING_".concat(wj0.i(i5)));
                                                                        return;
                                                                    }
                                                                    if (list2 != null) {
                                                                        for (int i6 = 0; i6 < list2.size(); i6++) {
                                                                            zt8 zt8Var = (zt8) list2.get(i6);
                                                                            int i7 = 0;
                                                                            while (true) {
                                                                                if (i7 < arrayList72.size()) {
                                                                                    if (((ayc) arrayList72.get(i7)).store_product.equals(zt8Var.c)) {
                                                                                        aycVar = (ayc) arrayList72.get(i7);
                                                                                    } else {
                                                                                        i7++;
                                                                                    }
                                                                                } else {
                                                                                    aycVar = null;
                                                                                }
                                                                            }
                                                                            if (aycVar != null && (a = zt8Var.a()) != null) {
                                                                                aycVar.currency = a.c;
                                                                                aycVar.amount = (long) (Math.pow(10.0d, wj0.h().g(aycVar.currency)) * (a.b / 1000000.0d));
                                                                                aycVar.loadingStorePrice = false;
                                                                            }
                                                                        }
                                                                    }
                                                                    if (l0bVar42.m != null) {
                                                                        for (int i8 = 0; i8 < l0bVar42.m.size(); i8++) {
                                                                            ayc aycVar2 = (ayc) l0bVar42.m.get(i8);
                                                                            if (aycVar2 != null && aycVar2.loadingStorePrice) {
                                                                                aycVar2.missingStorePrice = true;
                                                                            }
                                                                        }
                                                                    }
                                                                    ws7.f(l0bVar42.a).k(226, new Object[0]);
                                                                    return;
                                                                case 1:
                                                                    int i9 = zj0Var2.a;
                                                                    if (i9 != 0) {
                                                                        l0b.c("BILLING_".concat(wj0.i(i9)));
                                                                        return;
                                                                    }
                                                                    if (list2 != null) {
                                                                        for (int i10 = 0; i10 < list2.size(); i10++) {
                                                                            zt8 zt8Var2 = (zt8) list2.get(i10);
                                                                            int i11 = 0;
                                                                            while (true) {
                                                                                if (i11 < arrayList72.size()) {
                                                                                    if (((byc) arrayList72.get(i11)).store_product.equals(zt8Var2.c)) {
                                                                                        bycVar = (byc) arrayList72.get(i11);
                                                                                    } else {
                                                                                        i11++;
                                                                                    }
                                                                                } else {
                                                                                    bycVar = null;
                                                                                }
                                                                            }
                                                                            if (bycVar != null && (a2 = zt8Var2.a()) != null) {
                                                                                bycVar.currency = a2.c;
                                                                                bycVar.amount = (long) (Math.pow(10.0d, wj0.h().g(bycVar.currency)) * (a2.b / 1000000.0d));
                                                                                bycVar.loadingStorePrice = false;
                                                                            }
                                                                        }
                                                                    }
                                                                    if (l0bVar42.p != null) {
                                                                        for (int i12 = 0; i12 < l0bVar42.p.size(); i12++) {
                                                                            byc bycVar2 = (byc) l0bVar42.p.get(i12);
                                                                            if (bycVar2 != null && bycVar2.loadingStorePrice) {
                                                                                bycVar2.missingStorePrice = true;
                                                                            }
                                                                        }
                                                                    }
                                                                    ws7.f(l0bVar42.a).k(227, new Object[0]);
                                                                    return;
                                                                default:
                                                                    int i13 = zj0Var2.a;
                                                                    if (i13 != 0) {
                                                                        l0b.c("BILLING_".concat(wj0.i(i13)));
                                                                        return;
                                                                    }
                                                                    if (list2 != null) {
                                                                        int i14 = 0;
                                                                        while (i14 < list2.size()) {
                                                                            zt8 zt8Var3 = (zt8) list2.get(i14);
                                                                            int i15 = 0;
                                                                            while (true) {
                                                                                if (i15 < arrayList72.size()) {
                                                                                    if (((jyc) arrayList72.get(i15)).store_product.equals(zt8Var3.c)) {
                                                                                        jycVar2 = (jyc) arrayList72.get(i15);
                                                                                    } else {
                                                                                        i15++;
                                                                                    }
                                                                                } else {
                                                                                    jycVar2 = null;
                                                                                }
                                                                            }
                                                                            if (jycVar2 != null && (a3 = zt8Var3.a()) != null) {
                                                                                jycVar2.currency = a3.c;
                                                                                d = d2;
                                                                                jycVar2.amount = (long) (Math.pow(10.0d, wj0.h().g(jycVar2.currency)) * (a3.b / d2));
                                                                                jycVar2.loadingStorePrice = false;
                                                                            } else {
                                                                                d = d2;
                                                                            }
                                                                            i14++;
                                                                            d2 = d;
                                                                        }
                                                                    }
                                                                    if (l0bVar42.j != null) {
                                                                        for (int i16 = 0; i16 < l0bVar42.j.size(); i16++) {
                                                                            jyc jycVar3 = (jyc) l0bVar42.j.get(i16);
                                                                            if (jycVar3 != null && jycVar3.loadingStorePrice) {
                                                                                jycVar3.missingStorePrice = true;
                                                                            }
                                                                        }
                                                                    }
                                                                    ws7.f(l0bVar42.a).k(225, new Object[0]);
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
                                    while (i3 < arrayList4.size()) {
                                        ?? obj4 = new Object();
                                        obj4.b = "inapp";
                                        obj4.a = ((ayc) arrayList4.get(i3)).store_product;
                                        arrayList7.add(obj4.a());
                                        i3++;
                                    }
                                    wj0.h().o(arrayList7, new vj0() {
                                        @Override
                                        public final void d(final zj0 zj0Var, final List list) {
                                            switch (r3) {
                                                case 0:
                                                    final l0b l0bVar3 = l0bVar2;
                                                    final ArrayList arrayList62 = arrayList4;
                                                    pm.h3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            ayc aycVar;
                                                            wt8 a;
                                                            byc bycVar;
                                                            wt8 a2;
                                                            jyc jycVar2;
                                                            double d;
                                                            wt8 a3;
                                                            byte b3 = r5;
                                                            double d2 = 1000000.0d;
                                                            ArrayList arrayList72 = arrayList62;
                                                            List list2 = list;
                                                            zj0 zj0Var2 = zj0Var;
                                                            l0b l0bVar42 = l0bVar3;
                                                            switch (b3) {
                                                                case 0:
                                                                    int i5 = zj0Var2.a;
                                                                    if (i5 != 0) {
                                                                        l0b.c("BILLING_".concat(wj0.i(i5)));
                                                                        return;
                                                                    }
                                                                    if (list2 != null) {
                                                                        for (int i6 = 0; i6 < list2.size(); i6++) {
                                                                            zt8 zt8Var = (zt8) list2.get(i6);
                                                                            int i7 = 0;
                                                                            while (true) {
                                                                                if (i7 < arrayList72.size()) {
                                                                                    if (((ayc) arrayList72.get(i7)).store_product.equals(zt8Var.c)) {
                                                                                        aycVar = (ayc) arrayList72.get(i7);
                                                                                    } else {
                                                                                        i7++;
                                                                                    }
                                                                                } else {
                                                                                    aycVar = null;
                                                                                }
                                                                            }
                                                                            if (aycVar != null && (a = zt8Var.a()) != null) {
                                                                                aycVar.currency = a.c;
                                                                                aycVar.amount = (long) (Math.pow(10.0d, wj0.h().g(aycVar.currency)) * (a.b / 1000000.0d));
                                                                                aycVar.loadingStorePrice = false;
                                                                            }
                                                                        }
                                                                    }
                                                                    if (l0bVar42.m != null) {
                                                                        for (int i8 = 0; i8 < l0bVar42.m.size(); i8++) {
                                                                            ayc aycVar2 = (ayc) l0bVar42.m.get(i8);
                                                                            if (aycVar2 != null && aycVar2.loadingStorePrice) {
                                                                                aycVar2.missingStorePrice = true;
                                                                            }
                                                                        }
                                                                    }
                                                                    ws7.f(l0bVar42.a).k(226, new Object[0]);
                                                                    return;
                                                                case 1:
                                                                    int i9 = zj0Var2.a;
                                                                    if (i9 != 0) {
                                                                        l0b.c("BILLING_".concat(wj0.i(i9)));
                                                                        return;
                                                                    }
                                                                    if (list2 != null) {
                                                                        for (int i10 = 0; i10 < list2.size(); i10++) {
                                                                            zt8 zt8Var2 = (zt8) list2.get(i10);
                                                                            int i11 = 0;
                                                                            while (true) {
                                                                                if (i11 < arrayList72.size()) {
                                                                                    if (((byc) arrayList72.get(i11)).store_product.equals(zt8Var2.c)) {
                                                                                        bycVar = (byc) arrayList72.get(i11);
                                                                                    } else {
                                                                                        i11++;
                                                                                    }
                                                                                } else {
                                                                                    bycVar = null;
                                                                                }
                                                                            }
                                                                            if (bycVar != null && (a2 = zt8Var2.a()) != null) {
                                                                                bycVar.currency = a2.c;
                                                                                bycVar.amount = (long) (Math.pow(10.0d, wj0.h().g(bycVar.currency)) * (a2.b / 1000000.0d));
                                                                                bycVar.loadingStorePrice = false;
                                                                            }
                                                                        }
                                                                    }
                                                                    if (l0bVar42.p != null) {
                                                                        for (int i12 = 0; i12 < l0bVar42.p.size(); i12++) {
                                                                            byc bycVar2 = (byc) l0bVar42.p.get(i12);
                                                                            if (bycVar2 != null && bycVar2.loadingStorePrice) {
                                                                                bycVar2.missingStorePrice = true;
                                                                            }
                                                                        }
                                                                    }
                                                                    ws7.f(l0bVar42.a).k(227, new Object[0]);
                                                                    return;
                                                                default:
                                                                    int i13 = zj0Var2.a;
                                                                    if (i13 != 0) {
                                                                        l0b.c("BILLING_".concat(wj0.i(i13)));
                                                                        return;
                                                                    }
                                                                    if (list2 != null) {
                                                                        int i14 = 0;
                                                                        while (i14 < list2.size()) {
                                                                            zt8 zt8Var3 = (zt8) list2.get(i14);
                                                                            int i15 = 0;
                                                                            while (true) {
                                                                                if (i15 < arrayList72.size()) {
                                                                                    if (((jyc) arrayList72.get(i15)).store_product.equals(zt8Var3.c)) {
                                                                                        jycVar2 = (jyc) arrayList72.get(i15);
                                                                                    } else {
                                                                                        i15++;
                                                                                    }
                                                                                } else {
                                                                                    jycVar2 = null;
                                                                                }
                                                                            }
                                                                            if (jycVar2 != null && (a3 = zt8Var3.a()) != null) {
                                                                                jycVar2.currency = a3.c;
                                                                                d = d2;
                                                                                jycVar2.amount = (long) (Math.pow(10.0d, wj0.h().g(jycVar2.currency)) * (a3.b / d2));
                                                                                jycVar2.loadingStorePrice = false;
                                                                            } else {
                                                                                d = d2;
                                                                            }
                                                                            i14++;
                                                                            d2 = d;
                                                                        }
                                                                    }
                                                                    if (l0bVar42.j != null) {
                                                                        for (int i16 = 0; i16 < l0bVar42.j.size(); i16++) {
                                                                            jyc jycVar3 = (jyc) l0bVar42.j.get(i16);
                                                                            if (jycVar3 != null && jycVar3.loadingStorePrice) {
                                                                                jycVar3.missingStorePrice = true;
                                                                            }
                                                                        }
                                                                    }
                                                                    ws7.f(l0bVar42.a).k(225, new Object[0]);
                                                                    return;
                                                            }
                                                        }
                                                    });
                                                    return;
                                                case 1:
                                                    final l0b l0bVar4 = l0bVar2;
                                                    final ArrayList arrayList72 = arrayList4;
                                                    pm.h3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            ayc aycVar;
                                                            wt8 a;
                                                            byc bycVar;
                                                            wt8 a2;
                                                            jyc jycVar2;
                                                            double d;
                                                            wt8 a3;
                                                            byte b3 = r5;
                                                            double d2 = 1000000.0d;
                                                            ArrayList arrayList722 = arrayList72;
                                                            List list2 = list;
                                                            zj0 zj0Var2 = zj0Var;
                                                            l0b l0bVar42 = l0bVar4;
                                                            switch (b3) {
                                                                case 0:
                                                                    int i5 = zj0Var2.a;
                                                                    if (i5 != 0) {
                                                                        l0b.c("BILLING_".concat(wj0.i(i5)));
                                                                        return;
                                                                    }
                                                                    if (list2 != null) {
                                                                        for (int i6 = 0; i6 < list2.size(); i6++) {
                                                                            zt8 zt8Var = (zt8) list2.get(i6);
                                                                            int i7 = 0;
                                                                            while (true) {
                                                                                if (i7 < arrayList722.size()) {
                                                                                    if (((ayc) arrayList722.get(i7)).store_product.equals(zt8Var.c)) {
                                                                                        aycVar = (ayc) arrayList722.get(i7);
                                                                                    } else {
                                                                                        i7++;
                                                                                    }
                                                                                } else {
                                                                                    aycVar = null;
                                                                                }
                                                                            }
                                                                            if (aycVar != null && (a = zt8Var.a()) != null) {
                                                                                aycVar.currency = a.c;
                                                                                aycVar.amount = (long) (Math.pow(10.0d, wj0.h().g(aycVar.currency)) * (a.b / 1000000.0d));
                                                                                aycVar.loadingStorePrice = false;
                                                                            }
                                                                        }
                                                                    }
                                                                    if (l0bVar42.m != null) {
                                                                        for (int i8 = 0; i8 < l0bVar42.m.size(); i8++) {
                                                                            ayc aycVar2 = (ayc) l0bVar42.m.get(i8);
                                                                            if (aycVar2 != null && aycVar2.loadingStorePrice) {
                                                                                aycVar2.missingStorePrice = true;
                                                                            }
                                                                        }
                                                                    }
                                                                    ws7.f(l0bVar42.a).k(226, new Object[0]);
                                                                    return;
                                                                case 1:
                                                                    int i9 = zj0Var2.a;
                                                                    if (i9 != 0) {
                                                                        l0b.c("BILLING_".concat(wj0.i(i9)));
                                                                        return;
                                                                    }
                                                                    if (list2 != null) {
                                                                        for (int i10 = 0; i10 < list2.size(); i10++) {
                                                                            zt8 zt8Var2 = (zt8) list2.get(i10);
                                                                            int i11 = 0;
                                                                            while (true) {
                                                                                if (i11 < arrayList722.size()) {
                                                                                    if (((byc) arrayList722.get(i11)).store_product.equals(zt8Var2.c)) {
                                                                                        bycVar = (byc) arrayList722.get(i11);
                                                                                    } else {
                                                                                        i11++;
                                                                                    }
                                                                                } else {
                                                                                    bycVar = null;
                                                                                }
                                                                            }
                                                                            if (bycVar != null && (a2 = zt8Var2.a()) != null) {
                                                                                bycVar.currency = a2.c;
                                                                                bycVar.amount = (long) (Math.pow(10.0d, wj0.h().g(bycVar.currency)) * (a2.b / 1000000.0d));
                                                                                bycVar.loadingStorePrice = false;
                                                                            }
                                                                        }
                                                                    }
                                                                    if (l0bVar42.p != null) {
                                                                        for (int i12 = 0; i12 < l0bVar42.p.size(); i12++) {
                                                                            byc bycVar2 = (byc) l0bVar42.p.get(i12);
                                                                            if (bycVar2 != null && bycVar2.loadingStorePrice) {
                                                                                bycVar2.missingStorePrice = true;
                                                                            }
                                                                        }
                                                                    }
                                                                    ws7.f(l0bVar42.a).k(227, new Object[0]);
                                                                    return;
                                                                default:
                                                                    int i13 = zj0Var2.a;
                                                                    if (i13 != 0) {
                                                                        l0b.c("BILLING_".concat(wj0.i(i13)));
                                                                        return;
                                                                    }
                                                                    if (list2 != null) {
                                                                        int i14 = 0;
                                                                        while (i14 < list2.size()) {
                                                                            zt8 zt8Var3 = (zt8) list2.get(i14);
                                                                            int i15 = 0;
                                                                            while (true) {
                                                                                if (i15 < arrayList722.size()) {
                                                                                    if (((jyc) arrayList722.get(i15)).store_product.equals(zt8Var3.c)) {
                                                                                        jycVar2 = (jyc) arrayList722.get(i15);
                                                                                    } else {
                                                                                        i15++;
                                                                                    }
                                                                                } else {
                                                                                    jycVar2 = null;
                                                                                }
                                                                            }
                                                                            if (jycVar2 != null && (a3 = zt8Var3.a()) != null) {
                                                                                jycVar2.currency = a3.c;
                                                                                d = d2;
                                                                                jycVar2.amount = (long) (Math.pow(10.0d, wj0.h().g(jycVar2.currency)) * (a3.b / d2));
                                                                                jycVar2.loadingStorePrice = false;
                                                                            } else {
                                                                                d = d2;
                                                                            }
                                                                            i14++;
                                                                            d2 = d;
                                                                        }
                                                                    }
                                                                    if (l0bVar42.j != null) {
                                                                        for (int i16 = 0; i16 < l0bVar42.j.size(); i16++) {
                                                                            jyc jycVar3 = (jyc) l0bVar42.j.get(i16);
                                                                            if (jycVar3 != null && jycVar3.loadingStorePrice) {
                                                                                jycVar3.missingStorePrice = true;
                                                                            }
                                                                        }
                                                                    }
                                                                    ws7.f(l0bVar42.a).k(225, new Object[0]);
                                                                    return;
                                                            }
                                                        }
                                                    });
                                                    return;
                                                default:
                                                    final l0b l0bVar5 = l0bVar2;
                                                    final ArrayList arrayList8 = arrayList4;
                                                    pm.h3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            ayc aycVar;
                                                            wt8 a;
                                                            byc bycVar;
                                                            wt8 a2;
                                                            jyc jycVar2;
                                                            double d;
                                                            wt8 a3;
                                                            byte b3 = r5;
                                                            double d2 = 1000000.0d;
                                                            ArrayList arrayList722 = arrayList8;
                                                            List list2 = list;
                                                            zj0 zj0Var2 = zj0Var;
                                                            l0b l0bVar42 = l0bVar5;
                                                            switch (b3) {
                                                                case 0:
                                                                    int i5 = zj0Var2.a;
                                                                    if (i5 != 0) {
                                                                        l0b.c("BILLING_".concat(wj0.i(i5)));
                                                                        return;
                                                                    }
                                                                    if (list2 != null) {
                                                                        for (int i6 = 0; i6 < list2.size(); i6++) {
                                                                            zt8 zt8Var = (zt8) list2.get(i6);
                                                                            int i7 = 0;
                                                                            while (true) {
                                                                                if (i7 < arrayList722.size()) {
                                                                                    if (((ayc) arrayList722.get(i7)).store_product.equals(zt8Var.c)) {
                                                                                        aycVar = (ayc) arrayList722.get(i7);
                                                                                    } else {
                                                                                        i7++;
                                                                                    }
                                                                                } else {
                                                                                    aycVar = null;
                                                                                }
                                                                            }
                                                                            if (aycVar != null && (a = zt8Var.a()) != null) {
                                                                                aycVar.currency = a.c;
                                                                                aycVar.amount = (long) (Math.pow(10.0d, wj0.h().g(aycVar.currency)) * (a.b / 1000000.0d));
                                                                                aycVar.loadingStorePrice = false;
                                                                            }
                                                                        }
                                                                    }
                                                                    if (l0bVar42.m != null) {
                                                                        for (int i8 = 0; i8 < l0bVar42.m.size(); i8++) {
                                                                            ayc aycVar2 = (ayc) l0bVar42.m.get(i8);
                                                                            if (aycVar2 != null && aycVar2.loadingStorePrice) {
                                                                                aycVar2.missingStorePrice = true;
                                                                            }
                                                                        }
                                                                    }
                                                                    ws7.f(l0bVar42.a).k(226, new Object[0]);
                                                                    return;
                                                                case 1:
                                                                    int i9 = zj0Var2.a;
                                                                    if (i9 != 0) {
                                                                        l0b.c("BILLING_".concat(wj0.i(i9)));
                                                                        return;
                                                                    }
                                                                    if (list2 != null) {
                                                                        for (int i10 = 0; i10 < list2.size(); i10++) {
                                                                            zt8 zt8Var2 = (zt8) list2.get(i10);
                                                                            int i11 = 0;
                                                                            while (true) {
                                                                                if (i11 < arrayList722.size()) {
                                                                                    if (((byc) arrayList722.get(i11)).store_product.equals(zt8Var2.c)) {
                                                                                        bycVar = (byc) arrayList722.get(i11);
                                                                                    } else {
                                                                                        i11++;
                                                                                    }
                                                                                } else {
                                                                                    bycVar = null;
                                                                                }
                                                                            }
                                                                            if (bycVar != null && (a2 = zt8Var2.a()) != null) {
                                                                                bycVar.currency = a2.c;
                                                                                bycVar.amount = (long) (Math.pow(10.0d, wj0.h().g(bycVar.currency)) * (a2.b / 1000000.0d));
                                                                                bycVar.loadingStorePrice = false;
                                                                            }
                                                                        }
                                                                    }
                                                                    if (l0bVar42.p != null) {
                                                                        for (int i12 = 0; i12 < l0bVar42.p.size(); i12++) {
                                                                            byc bycVar2 = (byc) l0bVar42.p.get(i12);
                                                                            if (bycVar2 != null && bycVar2.loadingStorePrice) {
                                                                                bycVar2.missingStorePrice = true;
                                                                            }
                                                                        }
                                                                    }
                                                                    ws7.f(l0bVar42.a).k(227, new Object[0]);
                                                                    return;
                                                                default:
                                                                    int i13 = zj0Var2.a;
                                                                    if (i13 != 0) {
                                                                        l0b.c("BILLING_".concat(wj0.i(i13)));
                                                                        return;
                                                                    }
                                                                    if (list2 != null) {
                                                                        int i14 = 0;
                                                                        while (i14 < list2.size()) {
                                                                            zt8 zt8Var3 = (zt8) list2.get(i14);
                                                                            int i15 = 0;
                                                                            while (true) {
                                                                                if (i15 < arrayList722.size()) {
                                                                                    if (((jyc) arrayList722.get(i15)).store_product.equals(zt8Var3.c)) {
                                                                                        jycVar2 = (jyc) arrayList722.get(i15);
                                                                                    } else {
                                                                                        i15++;
                                                                                    }
                                                                                } else {
                                                                                    jycVar2 = null;
                                                                                }
                                                                            }
                                                                            if (jycVar2 != null && (a3 = zt8Var3.a()) != null) {
                                                                                jycVar2.currency = a3.c;
                                                                                d = d2;
                                                                                jycVar2.amount = (long) (Math.pow(10.0d, wj0.h().g(jycVar2.currency)) * (a3.b / d2));
                                                                                jycVar2.loadingStorePrice = false;
                                                                            } else {
                                                                                d = d2;
                                                                            }
                                                                            i14++;
                                                                            d2 = d;
                                                                        }
                                                                    }
                                                                    if (l0bVar42.j != null) {
                                                                        for (int i16 = 0; i16 < l0bVar42.j.size(); i16++) {
                                                                            jyc jycVar3 = (jyc) l0bVar42.j.get(i16);
                                                                            if (jycVar3 != null && jycVar3.loadingStorePrice) {
                                                                                jycVar3.missingStorePrice = true;
                                                                            }
                                                                        }
                                                                    }
                                                                    ws7.f(l0bVar42.a).k(225, new Object[0]);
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
                    if (!wj0.h().j()) {
                        wj0.h().i.add(runnable);
                        return;
                    } else {
                        runnable.run();
                        return;
                    }
                }
                return;
            case 2:
                int i3 = l0bVar.a;
                l0bVar.A = false;
                if (tLObject instanceof trd) {
                    trd trdVar2 = (trd) tLObject;
                    gg7.w1(i3).o4(trdVar2.users, false);
                    gg7.w1(i3).h4(trdVar2.chats, false);
                    l0bVar.z.addAll(trdVar2.subscriptions);
                    l0bVar.j0(trdVar2.balance);
                    ws7.f(i3).k(230, new Object[0]);
                    return;
                }
                return;
            case 3:
                ArrayList arrayList4 = new ArrayList();
                final ArrayList arrayList5 = new ArrayList();
                if (tLObject instanceof Vector) {
                    ArrayList<T> arrayList6 = ((Vector) tLObject).objects;
                    int size2 = arrayList6.size();
                    int i4 = 0;
                    while (i4 < size2) {
                        Object obj2 = arrayList6.get(i4);
                        i4++;
                        if (obj2 instanceof ayc) {
                            ayc aycVar = (ayc) obj2;
                            arrayList4.add(aycVar);
                            if (aycVar.store_product != null && !n21.b()) {
                                arrayList5.add(aycVar);
                                aycVar.loadingStorePrice = true;
                            }
                        }
                    }
                    l0bVar.l = true;
                }
                l0bVar.m = arrayList4;
                l0bVar.k = false;
                ws7.f(l0bVar.a).k(226, new Object[0]);
                if (!arrayList5.isEmpty()) {
                    Runnable runnable2 = new Runnable() {
                        @Override
                        public final void run() {
                            byte b2 = r3;
                            final ArrayList arrayList42 = arrayList5;
                            final l0b l0bVar2 = l0bVar;
                            int i32 = 0;
                            switch (b2) {
                                case 0:
                                    ArrayList arrayList52 = new ArrayList();
                                    for (int i42 = 0; i42 < arrayList42.size(); i42++) {
                                        ?? obj22 = new Object();
                                        obj22.b = "inapp";
                                        obj22.a = ((byc) arrayList42.get(i42)).store_product;
                                        arrayList52.add(obj22.a());
                                    }
                                    wj0.h().o(arrayList52, new vj0() {
                                        @Override
                                        public final void d(final zj0 zj0Var, final List list) {
                                            switch (r3) {
                                                case 0:
                                                    final l0b l0bVar3 = l0bVar2;
                                                    final ArrayList arrayList62 = arrayList42;
                                                    pm.h3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            ayc aycVar2;
                                                            wt8 a;
                                                            byc bycVar;
                                                            wt8 a2;
                                                            jyc jycVar2;
                                                            double d;
                                                            wt8 a3;
                                                            byte b3 = r5;
                                                            double d2 = 1000000.0d;
                                                            ArrayList arrayList722 = arrayList62;
                                                            List list2 = list;
                                                            zj0 zj0Var2 = zj0Var;
                                                            l0b l0bVar42 = l0bVar3;
                                                            switch (b3) {
                                                                case 0:
                                                                    int i5 = zj0Var2.a;
                                                                    if (i5 != 0) {
                                                                        l0b.c("BILLING_".concat(wj0.i(i5)));
                                                                        return;
                                                                    }
                                                                    if (list2 != null) {
                                                                        for (int i6 = 0; i6 < list2.size(); i6++) {
                                                                            zt8 zt8Var = (zt8) list2.get(i6);
                                                                            int i7 = 0;
                                                                            while (true) {
                                                                                if (i7 < arrayList722.size()) {
                                                                                    if (((ayc) arrayList722.get(i7)).store_product.equals(zt8Var.c)) {
                                                                                        aycVar2 = (ayc) arrayList722.get(i7);
                                                                                    } else {
                                                                                        i7++;
                                                                                    }
                                                                                } else {
                                                                                    aycVar2 = null;
                                                                                }
                                                                            }
                                                                            if (aycVar2 != null && (a = zt8Var.a()) != null) {
                                                                                aycVar2.currency = a.c;
                                                                                aycVar2.amount = (long) (Math.pow(10.0d, wj0.h().g(aycVar2.currency)) * (a.b / 1000000.0d));
                                                                                aycVar2.loadingStorePrice = false;
                                                                            }
                                                                        }
                                                                    }
                                                                    if (l0bVar42.m != null) {
                                                                        for (int i8 = 0; i8 < l0bVar42.m.size(); i8++) {
                                                                            ayc aycVar22 = (ayc) l0bVar42.m.get(i8);
                                                                            if (aycVar22 != null && aycVar22.loadingStorePrice) {
                                                                                aycVar22.missingStorePrice = true;
                                                                            }
                                                                        }
                                                                    }
                                                                    ws7.f(l0bVar42.a).k(226, new Object[0]);
                                                                    return;
                                                                case 1:
                                                                    int i9 = zj0Var2.a;
                                                                    if (i9 != 0) {
                                                                        l0b.c("BILLING_".concat(wj0.i(i9)));
                                                                        return;
                                                                    }
                                                                    if (list2 != null) {
                                                                        for (int i10 = 0; i10 < list2.size(); i10++) {
                                                                            zt8 zt8Var2 = (zt8) list2.get(i10);
                                                                            int i11 = 0;
                                                                            while (true) {
                                                                                if (i11 < arrayList722.size()) {
                                                                                    if (((byc) arrayList722.get(i11)).store_product.equals(zt8Var2.c)) {
                                                                                        bycVar = (byc) arrayList722.get(i11);
                                                                                    } else {
                                                                                        i11++;
                                                                                    }
                                                                                } else {
                                                                                    bycVar = null;
                                                                                }
                                                                            }
                                                                            if (bycVar != null && (a2 = zt8Var2.a()) != null) {
                                                                                bycVar.currency = a2.c;
                                                                                bycVar.amount = (long) (Math.pow(10.0d, wj0.h().g(bycVar.currency)) * (a2.b / 1000000.0d));
                                                                                bycVar.loadingStorePrice = false;
                                                                            }
                                                                        }
                                                                    }
                                                                    if (l0bVar42.p != null) {
                                                                        for (int i12 = 0; i12 < l0bVar42.p.size(); i12++) {
                                                                            byc bycVar2 = (byc) l0bVar42.p.get(i12);
                                                                            if (bycVar2 != null && bycVar2.loadingStorePrice) {
                                                                                bycVar2.missingStorePrice = true;
                                                                            }
                                                                        }
                                                                    }
                                                                    ws7.f(l0bVar42.a).k(227, new Object[0]);
                                                                    return;
                                                                default:
                                                                    int i13 = zj0Var2.a;
                                                                    if (i13 != 0) {
                                                                        l0b.c("BILLING_".concat(wj0.i(i13)));
                                                                        return;
                                                                    }
                                                                    if (list2 != null) {
                                                                        int i14 = 0;
                                                                        while (i14 < list2.size()) {
                                                                            zt8 zt8Var3 = (zt8) list2.get(i14);
                                                                            int i15 = 0;
                                                                            while (true) {
                                                                                if (i15 < arrayList722.size()) {
                                                                                    if (((jyc) arrayList722.get(i15)).store_product.equals(zt8Var3.c)) {
                                                                                        jycVar2 = (jyc) arrayList722.get(i15);
                                                                                    } else {
                                                                                        i15++;
                                                                                    }
                                                                                } else {
                                                                                    jycVar2 = null;
                                                                                }
                                                                            }
                                                                            if (jycVar2 != null && (a3 = zt8Var3.a()) != null) {
                                                                                jycVar2.currency = a3.c;
                                                                                d = d2;
                                                                                jycVar2.amount = (long) (Math.pow(10.0d, wj0.h().g(jycVar2.currency)) * (a3.b / d2));
                                                                                jycVar2.loadingStorePrice = false;
                                                                            } else {
                                                                                d = d2;
                                                                            }
                                                                            i14++;
                                                                            d2 = d;
                                                                        }
                                                                    }
                                                                    if (l0bVar42.j != null) {
                                                                        for (int i16 = 0; i16 < l0bVar42.j.size(); i16++) {
                                                                            jyc jycVar3 = (jyc) l0bVar42.j.get(i16);
                                                                            if (jycVar3 != null && jycVar3.loadingStorePrice) {
                                                                                jycVar3.missingStorePrice = true;
                                                                            }
                                                                        }
                                                                    }
                                                                    ws7.f(l0bVar42.a).k(225, new Object[0]);
                                                                    return;
                                                            }
                                                        }
                                                    });
                                                    return;
                                                case 1:
                                                    final l0b l0bVar4 = l0bVar2;
                                                    final ArrayList arrayList72 = arrayList42;
                                                    pm.h3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            ayc aycVar2;
                                                            wt8 a;
                                                            byc bycVar;
                                                            wt8 a2;
                                                            jyc jycVar2;
                                                            double d;
                                                            wt8 a3;
                                                            byte b3 = r5;
                                                            double d2 = 1000000.0d;
                                                            ArrayList arrayList722 = arrayList72;
                                                            List list2 = list;
                                                            zj0 zj0Var2 = zj0Var;
                                                            l0b l0bVar42 = l0bVar4;
                                                            switch (b3) {
                                                                case 0:
                                                                    int i5 = zj0Var2.a;
                                                                    if (i5 != 0) {
                                                                        l0b.c("BILLING_".concat(wj0.i(i5)));
                                                                        return;
                                                                    }
                                                                    if (list2 != null) {
                                                                        for (int i6 = 0; i6 < list2.size(); i6++) {
                                                                            zt8 zt8Var = (zt8) list2.get(i6);
                                                                            int i7 = 0;
                                                                            while (true) {
                                                                                if (i7 < arrayList722.size()) {
                                                                                    if (((ayc) arrayList722.get(i7)).store_product.equals(zt8Var.c)) {
                                                                                        aycVar2 = (ayc) arrayList722.get(i7);
                                                                                    } else {
                                                                                        i7++;
                                                                                    }
                                                                                } else {
                                                                                    aycVar2 = null;
                                                                                }
                                                                            }
                                                                            if (aycVar2 != null && (a = zt8Var.a()) != null) {
                                                                                aycVar2.currency = a.c;
                                                                                aycVar2.amount = (long) (Math.pow(10.0d, wj0.h().g(aycVar2.currency)) * (a.b / 1000000.0d));
                                                                                aycVar2.loadingStorePrice = false;
                                                                            }
                                                                        }
                                                                    }
                                                                    if (l0bVar42.m != null) {
                                                                        for (int i8 = 0; i8 < l0bVar42.m.size(); i8++) {
                                                                            ayc aycVar22 = (ayc) l0bVar42.m.get(i8);
                                                                            if (aycVar22 != null && aycVar22.loadingStorePrice) {
                                                                                aycVar22.missingStorePrice = true;
                                                                            }
                                                                        }
                                                                    }
                                                                    ws7.f(l0bVar42.a).k(226, new Object[0]);
                                                                    return;
                                                                case 1:
                                                                    int i9 = zj0Var2.a;
                                                                    if (i9 != 0) {
                                                                        l0b.c("BILLING_".concat(wj0.i(i9)));
                                                                        return;
                                                                    }
                                                                    if (list2 != null) {
                                                                        for (int i10 = 0; i10 < list2.size(); i10++) {
                                                                            zt8 zt8Var2 = (zt8) list2.get(i10);
                                                                            int i11 = 0;
                                                                            while (true) {
                                                                                if (i11 < arrayList722.size()) {
                                                                                    if (((byc) arrayList722.get(i11)).store_product.equals(zt8Var2.c)) {
                                                                                        bycVar = (byc) arrayList722.get(i11);
                                                                                    } else {
                                                                                        i11++;
                                                                                    }
                                                                                } else {
                                                                                    bycVar = null;
                                                                                }
                                                                            }
                                                                            if (bycVar != null && (a2 = zt8Var2.a()) != null) {
                                                                                bycVar.currency = a2.c;
                                                                                bycVar.amount = (long) (Math.pow(10.0d, wj0.h().g(bycVar.currency)) * (a2.b / 1000000.0d));
                                                                                bycVar.loadingStorePrice = false;
                                                                            }
                                                                        }
                                                                    }
                                                                    if (l0bVar42.p != null) {
                                                                        for (int i12 = 0; i12 < l0bVar42.p.size(); i12++) {
                                                                            byc bycVar2 = (byc) l0bVar42.p.get(i12);
                                                                            if (bycVar2 != null && bycVar2.loadingStorePrice) {
                                                                                bycVar2.missingStorePrice = true;
                                                                            }
                                                                        }
                                                                    }
                                                                    ws7.f(l0bVar42.a).k(227, new Object[0]);
                                                                    return;
                                                                default:
                                                                    int i13 = zj0Var2.a;
                                                                    if (i13 != 0) {
                                                                        l0b.c("BILLING_".concat(wj0.i(i13)));
                                                                        return;
                                                                    }
                                                                    if (list2 != null) {
                                                                        int i14 = 0;
                                                                        while (i14 < list2.size()) {
                                                                            zt8 zt8Var3 = (zt8) list2.get(i14);
                                                                            int i15 = 0;
                                                                            while (true) {
                                                                                if (i15 < arrayList722.size()) {
                                                                                    if (((jyc) arrayList722.get(i15)).store_product.equals(zt8Var3.c)) {
                                                                                        jycVar2 = (jyc) arrayList722.get(i15);
                                                                                    } else {
                                                                                        i15++;
                                                                                    }
                                                                                } else {
                                                                                    jycVar2 = null;
                                                                                }
                                                                            }
                                                                            if (jycVar2 != null && (a3 = zt8Var3.a()) != null) {
                                                                                jycVar2.currency = a3.c;
                                                                                d = d2;
                                                                                jycVar2.amount = (long) (Math.pow(10.0d, wj0.h().g(jycVar2.currency)) * (a3.b / d2));
                                                                                jycVar2.loadingStorePrice = false;
                                                                            } else {
                                                                                d = d2;
                                                                            }
                                                                            i14++;
                                                                            d2 = d;
                                                                        }
                                                                    }
                                                                    if (l0bVar42.j != null) {
                                                                        for (int i16 = 0; i16 < l0bVar42.j.size(); i16++) {
                                                                            jyc jycVar3 = (jyc) l0bVar42.j.get(i16);
                                                                            if (jycVar3 != null && jycVar3.loadingStorePrice) {
                                                                                jycVar3.missingStorePrice = true;
                                                                            }
                                                                        }
                                                                    }
                                                                    ws7.f(l0bVar42.a).k(225, new Object[0]);
                                                                    return;
                                                            }
                                                        }
                                                    });
                                                    return;
                                                default:
                                                    final l0b l0bVar5 = l0bVar2;
                                                    final ArrayList arrayList8 = arrayList42;
                                                    pm.h3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            ayc aycVar2;
                                                            wt8 a;
                                                            byc bycVar;
                                                            wt8 a2;
                                                            jyc jycVar2;
                                                            double d;
                                                            wt8 a3;
                                                            byte b3 = r5;
                                                            double d2 = 1000000.0d;
                                                            ArrayList arrayList722 = arrayList8;
                                                            List list2 = list;
                                                            zj0 zj0Var2 = zj0Var;
                                                            l0b l0bVar42 = l0bVar5;
                                                            switch (b3) {
                                                                case 0:
                                                                    int i5 = zj0Var2.a;
                                                                    if (i5 != 0) {
                                                                        l0b.c("BILLING_".concat(wj0.i(i5)));
                                                                        return;
                                                                    }
                                                                    if (list2 != null) {
                                                                        for (int i6 = 0; i6 < list2.size(); i6++) {
                                                                            zt8 zt8Var = (zt8) list2.get(i6);
                                                                            int i7 = 0;
                                                                            while (true) {
                                                                                if (i7 < arrayList722.size()) {
                                                                                    if (((ayc) arrayList722.get(i7)).store_product.equals(zt8Var.c)) {
                                                                                        aycVar2 = (ayc) arrayList722.get(i7);
                                                                                    } else {
                                                                                        i7++;
                                                                                    }
                                                                                } else {
                                                                                    aycVar2 = null;
                                                                                }
                                                                            }
                                                                            if (aycVar2 != null && (a = zt8Var.a()) != null) {
                                                                                aycVar2.currency = a.c;
                                                                                aycVar2.amount = (long) (Math.pow(10.0d, wj0.h().g(aycVar2.currency)) * (a.b / 1000000.0d));
                                                                                aycVar2.loadingStorePrice = false;
                                                                            }
                                                                        }
                                                                    }
                                                                    if (l0bVar42.m != null) {
                                                                        for (int i8 = 0; i8 < l0bVar42.m.size(); i8++) {
                                                                            ayc aycVar22 = (ayc) l0bVar42.m.get(i8);
                                                                            if (aycVar22 != null && aycVar22.loadingStorePrice) {
                                                                                aycVar22.missingStorePrice = true;
                                                                            }
                                                                        }
                                                                    }
                                                                    ws7.f(l0bVar42.a).k(226, new Object[0]);
                                                                    return;
                                                                case 1:
                                                                    int i9 = zj0Var2.a;
                                                                    if (i9 != 0) {
                                                                        l0b.c("BILLING_".concat(wj0.i(i9)));
                                                                        return;
                                                                    }
                                                                    if (list2 != null) {
                                                                        for (int i10 = 0; i10 < list2.size(); i10++) {
                                                                            zt8 zt8Var2 = (zt8) list2.get(i10);
                                                                            int i11 = 0;
                                                                            while (true) {
                                                                                if (i11 < arrayList722.size()) {
                                                                                    if (((byc) arrayList722.get(i11)).store_product.equals(zt8Var2.c)) {
                                                                                        bycVar = (byc) arrayList722.get(i11);
                                                                                    } else {
                                                                                        i11++;
                                                                                    }
                                                                                } else {
                                                                                    bycVar = null;
                                                                                }
                                                                            }
                                                                            if (bycVar != null && (a2 = zt8Var2.a()) != null) {
                                                                                bycVar.currency = a2.c;
                                                                                bycVar.amount = (long) (Math.pow(10.0d, wj0.h().g(bycVar.currency)) * (a2.b / 1000000.0d));
                                                                                bycVar.loadingStorePrice = false;
                                                                            }
                                                                        }
                                                                    }
                                                                    if (l0bVar42.p != null) {
                                                                        for (int i12 = 0; i12 < l0bVar42.p.size(); i12++) {
                                                                            byc bycVar2 = (byc) l0bVar42.p.get(i12);
                                                                            if (bycVar2 != null && bycVar2.loadingStorePrice) {
                                                                                bycVar2.missingStorePrice = true;
                                                                            }
                                                                        }
                                                                    }
                                                                    ws7.f(l0bVar42.a).k(227, new Object[0]);
                                                                    return;
                                                                default:
                                                                    int i13 = zj0Var2.a;
                                                                    if (i13 != 0) {
                                                                        l0b.c("BILLING_".concat(wj0.i(i13)));
                                                                        return;
                                                                    }
                                                                    if (list2 != null) {
                                                                        int i14 = 0;
                                                                        while (i14 < list2.size()) {
                                                                            zt8 zt8Var3 = (zt8) list2.get(i14);
                                                                            int i15 = 0;
                                                                            while (true) {
                                                                                if (i15 < arrayList722.size()) {
                                                                                    if (((jyc) arrayList722.get(i15)).store_product.equals(zt8Var3.c)) {
                                                                                        jycVar2 = (jyc) arrayList722.get(i15);
                                                                                    } else {
                                                                                        i15++;
                                                                                    }
                                                                                } else {
                                                                                    jycVar2 = null;
                                                                                }
                                                                            }
                                                                            if (jycVar2 != null && (a3 = zt8Var3.a()) != null) {
                                                                                jycVar2.currency = a3.c;
                                                                                d = d2;
                                                                                jycVar2.amount = (long) (Math.pow(10.0d, wj0.h().g(jycVar2.currency)) * (a3.b / d2));
                                                                                jycVar2.loadingStorePrice = false;
                                                                            } else {
                                                                                d = d2;
                                                                            }
                                                                            i14++;
                                                                            d2 = d;
                                                                        }
                                                                    }
                                                                    if (l0bVar42.j != null) {
                                                                        for (int i16 = 0; i16 < l0bVar42.j.size(); i16++) {
                                                                            jyc jycVar3 = (jyc) l0bVar42.j.get(i16);
                                                                            if (jycVar3 != null && jycVar3.loadingStorePrice) {
                                                                                jycVar3.missingStorePrice = true;
                                                                            }
                                                                        }
                                                                    }
                                                                    ws7.f(l0bVar42.a).k(225, new Object[0]);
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
                                    while (i32 < arrayList42.size()) {
                                        ?? obj3 = new Object();
                                        obj3.b = "inapp";
                                        obj3.a = ((jyc) arrayList42.get(i32)).store_product;
                                        arrayList62.add(obj3.a());
                                        i32++;
                                    }
                                    wj0.h().o(arrayList62, new vj0() {
                                        @Override
                                        public final void d(final zj0 zj0Var, final List list) {
                                            switch (r3) {
                                                case 0:
                                                    final l0b l0bVar3 = l0bVar2;
                                                    final ArrayList arrayList622 = arrayList42;
                                                    pm.h3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            ayc aycVar2;
                                                            wt8 a;
                                                            byc bycVar;
                                                            wt8 a2;
                                                            jyc jycVar2;
                                                            double d;
                                                            wt8 a3;
                                                            byte b3 = r5;
                                                            double d2 = 1000000.0d;
                                                            ArrayList arrayList722 = arrayList622;
                                                            List list2 = list;
                                                            zj0 zj0Var2 = zj0Var;
                                                            l0b l0bVar42 = l0bVar3;
                                                            switch (b3) {
                                                                case 0:
                                                                    int i5 = zj0Var2.a;
                                                                    if (i5 != 0) {
                                                                        l0b.c("BILLING_".concat(wj0.i(i5)));
                                                                        return;
                                                                    }
                                                                    if (list2 != null) {
                                                                        for (int i6 = 0; i6 < list2.size(); i6++) {
                                                                            zt8 zt8Var = (zt8) list2.get(i6);
                                                                            int i7 = 0;
                                                                            while (true) {
                                                                                if (i7 < arrayList722.size()) {
                                                                                    if (((ayc) arrayList722.get(i7)).store_product.equals(zt8Var.c)) {
                                                                                        aycVar2 = (ayc) arrayList722.get(i7);
                                                                                    } else {
                                                                                        i7++;
                                                                                    }
                                                                                } else {
                                                                                    aycVar2 = null;
                                                                                }
                                                                            }
                                                                            if (aycVar2 != null && (a = zt8Var.a()) != null) {
                                                                                aycVar2.currency = a.c;
                                                                                aycVar2.amount = (long) (Math.pow(10.0d, wj0.h().g(aycVar2.currency)) * (a.b / 1000000.0d));
                                                                                aycVar2.loadingStorePrice = false;
                                                                            }
                                                                        }
                                                                    }
                                                                    if (l0bVar42.m != null) {
                                                                        for (int i8 = 0; i8 < l0bVar42.m.size(); i8++) {
                                                                            ayc aycVar22 = (ayc) l0bVar42.m.get(i8);
                                                                            if (aycVar22 != null && aycVar22.loadingStorePrice) {
                                                                                aycVar22.missingStorePrice = true;
                                                                            }
                                                                        }
                                                                    }
                                                                    ws7.f(l0bVar42.a).k(226, new Object[0]);
                                                                    return;
                                                                case 1:
                                                                    int i9 = zj0Var2.a;
                                                                    if (i9 != 0) {
                                                                        l0b.c("BILLING_".concat(wj0.i(i9)));
                                                                        return;
                                                                    }
                                                                    if (list2 != null) {
                                                                        for (int i10 = 0; i10 < list2.size(); i10++) {
                                                                            zt8 zt8Var2 = (zt8) list2.get(i10);
                                                                            int i11 = 0;
                                                                            while (true) {
                                                                                if (i11 < arrayList722.size()) {
                                                                                    if (((byc) arrayList722.get(i11)).store_product.equals(zt8Var2.c)) {
                                                                                        bycVar = (byc) arrayList722.get(i11);
                                                                                    } else {
                                                                                        i11++;
                                                                                    }
                                                                                } else {
                                                                                    bycVar = null;
                                                                                }
                                                                            }
                                                                            if (bycVar != null && (a2 = zt8Var2.a()) != null) {
                                                                                bycVar.currency = a2.c;
                                                                                bycVar.amount = (long) (Math.pow(10.0d, wj0.h().g(bycVar.currency)) * (a2.b / 1000000.0d));
                                                                                bycVar.loadingStorePrice = false;
                                                                            }
                                                                        }
                                                                    }
                                                                    if (l0bVar42.p != null) {
                                                                        for (int i12 = 0; i12 < l0bVar42.p.size(); i12++) {
                                                                            byc bycVar2 = (byc) l0bVar42.p.get(i12);
                                                                            if (bycVar2 != null && bycVar2.loadingStorePrice) {
                                                                                bycVar2.missingStorePrice = true;
                                                                            }
                                                                        }
                                                                    }
                                                                    ws7.f(l0bVar42.a).k(227, new Object[0]);
                                                                    return;
                                                                default:
                                                                    int i13 = zj0Var2.a;
                                                                    if (i13 != 0) {
                                                                        l0b.c("BILLING_".concat(wj0.i(i13)));
                                                                        return;
                                                                    }
                                                                    if (list2 != null) {
                                                                        int i14 = 0;
                                                                        while (i14 < list2.size()) {
                                                                            zt8 zt8Var3 = (zt8) list2.get(i14);
                                                                            int i15 = 0;
                                                                            while (true) {
                                                                                if (i15 < arrayList722.size()) {
                                                                                    if (((jyc) arrayList722.get(i15)).store_product.equals(zt8Var3.c)) {
                                                                                        jycVar2 = (jyc) arrayList722.get(i15);
                                                                                    } else {
                                                                                        i15++;
                                                                                    }
                                                                                } else {
                                                                                    jycVar2 = null;
                                                                                }
                                                                            }
                                                                            if (jycVar2 != null && (a3 = zt8Var3.a()) != null) {
                                                                                jycVar2.currency = a3.c;
                                                                                d = d2;
                                                                                jycVar2.amount = (long) (Math.pow(10.0d, wj0.h().g(jycVar2.currency)) * (a3.b / d2));
                                                                                jycVar2.loadingStorePrice = false;
                                                                            } else {
                                                                                d = d2;
                                                                            }
                                                                            i14++;
                                                                            d2 = d;
                                                                        }
                                                                    }
                                                                    if (l0bVar42.j != null) {
                                                                        for (int i16 = 0; i16 < l0bVar42.j.size(); i16++) {
                                                                            jyc jycVar3 = (jyc) l0bVar42.j.get(i16);
                                                                            if (jycVar3 != null && jycVar3.loadingStorePrice) {
                                                                                jycVar3.missingStorePrice = true;
                                                                            }
                                                                        }
                                                                    }
                                                                    ws7.f(l0bVar42.a).k(225, new Object[0]);
                                                                    return;
                                                            }
                                                        }
                                                    });
                                                    return;
                                                case 1:
                                                    final l0b l0bVar4 = l0bVar2;
                                                    final ArrayList arrayList72 = arrayList42;
                                                    pm.h3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            ayc aycVar2;
                                                            wt8 a;
                                                            byc bycVar;
                                                            wt8 a2;
                                                            jyc jycVar2;
                                                            double d;
                                                            wt8 a3;
                                                            byte b3 = r5;
                                                            double d2 = 1000000.0d;
                                                            ArrayList arrayList722 = arrayList72;
                                                            List list2 = list;
                                                            zj0 zj0Var2 = zj0Var;
                                                            l0b l0bVar42 = l0bVar4;
                                                            switch (b3) {
                                                                case 0:
                                                                    int i5 = zj0Var2.a;
                                                                    if (i5 != 0) {
                                                                        l0b.c("BILLING_".concat(wj0.i(i5)));
                                                                        return;
                                                                    }
                                                                    if (list2 != null) {
                                                                        for (int i6 = 0; i6 < list2.size(); i6++) {
                                                                            zt8 zt8Var = (zt8) list2.get(i6);
                                                                            int i7 = 0;
                                                                            while (true) {
                                                                                if (i7 < arrayList722.size()) {
                                                                                    if (((ayc) arrayList722.get(i7)).store_product.equals(zt8Var.c)) {
                                                                                        aycVar2 = (ayc) arrayList722.get(i7);
                                                                                    } else {
                                                                                        i7++;
                                                                                    }
                                                                                } else {
                                                                                    aycVar2 = null;
                                                                                }
                                                                            }
                                                                            if (aycVar2 != null && (a = zt8Var.a()) != null) {
                                                                                aycVar2.currency = a.c;
                                                                                aycVar2.amount = (long) (Math.pow(10.0d, wj0.h().g(aycVar2.currency)) * (a.b / 1000000.0d));
                                                                                aycVar2.loadingStorePrice = false;
                                                                            }
                                                                        }
                                                                    }
                                                                    if (l0bVar42.m != null) {
                                                                        for (int i8 = 0; i8 < l0bVar42.m.size(); i8++) {
                                                                            ayc aycVar22 = (ayc) l0bVar42.m.get(i8);
                                                                            if (aycVar22 != null && aycVar22.loadingStorePrice) {
                                                                                aycVar22.missingStorePrice = true;
                                                                            }
                                                                        }
                                                                    }
                                                                    ws7.f(l0bVar42.a).k(226, new Object[0]);
                                                                    return;
                                                                case 1:
                                                                    int i9 = zj0Var2.a;
                                                                    if (i9 != 0) {
                                                                        l0b.c("BILLING_".concat(wj0.i(i9)));
                                                                        return;
                                                                    }
                                                                    if (list2 != null) {
                                                                        for (int i10 = 0; i10 < list2.size(); i10++) {
                                                                            zt8 zt8Var2 = (zt8) list2.get(i10);
                                                                            int i11 = 0;
                                                                            while (true) {
                                                                                if (i11 < arrayList722.size()) {
                                                                                    if (((byc) arrayList722.get(i11)).store_product.equals(zt8Var2.c)) {
                                                                                        bycVar = (byc) arrayList722.get(i11);
                                                                                    } else {
                                                                                        i11++;
                                                                                    }
                                                                                } else {
                                                                                    bycVar = null;
                                                                                }
                                                                            }
                                                                            if (bycVar != null && (a2 = zt8Var2.a()) != null) {
                                                                                bycVar.currency = a2.c;
                                                                                bycVar.amount = (long) (Math.pow(10.0d, wj0.h().g(bycVar.currency)) * (a2.b / 1000000.0d));
                                                                                bycVar.loadingStorePrice = false;
                                                                            }
                                                                        }
                                                                    }
                                                                    if (l0bVar42.p != null) {
                                                                        for (int i12 = 0; i12 < l0bVar42.p.size(); i12++) {
                                                                            byc bycVar2 = (byc) l0bVar42.p.get(i12);
                                                                            if (bycVar2 != null && bycVar2.loadingStorePrice) {
                                                                                bycVar2.missingStorePrice = true;
                                                                            }
                                                                        }
                                                                    }
                                                                    ws7.f(l0bVar42.a).k(227, new Object[0]);
                                                                    return;
                                                                default:
                                                                    int i13 = zj0Var2.a;
                                                                    if (i13 != 0) {
                                                                        l0b.c("BILLING_".concat(wj0.i(i13)));
                                                                        return;
                                                                    }
                                                                    if (list2 != null) {
                                                                        int i14 = 0;
                                                                        while (i14 < list2.size()) {
                                                                            zt8 zt8Var3 = (zt8) list2.get(i14);
                                                                            int i15 = 0;
                                                                            while (true) {
                                                                                if (i15 < arrayList722.size()) {
                                                                                    if (((jyc) arrayList722.get(i15)).store_product.equals(zt8Var3.c)) {
                                                                                        jycVar2 = (jyc) arrayList722.get(i15);
                                                                                    } else {
                                                                                        i15++;
                                                                                    }
                                                                                } else {
                                                                                    jycVar2 = null;
                                                                                }
                                                                            }
                                                                            if (jycVar2 != null && (a3 = zt8Var3.a()) != null) {
                                                                                jycVar2.currency = a3.c;
                                                                                d = d2;
                                                                                jycVar2.amount = (long) (Math.pow(10.0d, wj0.h().g(jycVar2.currency)) * (a3.b / d2));
                                                                                jycVar2.loadingStorePrice = false;
                                                                            } else {
                                                                                d = d2;
                                                                            }
                                                                            i14++;
                                                                            d2 = d;
                                                                        }
                                                                    }
                                                                    if (l0bVar42.j != null) {
                                                                        for (int i16 = 0; i16 < l0bVar42.j.size(); i16++) {
                                                                            jyc jycVar3 = (jyc) l0bVar42.j.get(i16);
                                                                            if (jycVar3 != null && jycVar3.loadingStorePrice) {
                                                                                jycVar3.missingStorePrice = true;
                                                                            }
                                                                        }
                                                                    }
                                                                    ws7.f(l0bVar42.a).k(225, new Object[0]);
                                                                    return;
                                                            }
                                                        }
                                                    });
                                                    return;
                                                default:
                                                    final l0b l0bVar5 = l0bVar2;
                                                    final ArrayList arrayList8 = arrayList42;
                                                    pm.h3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            ayc aycVar2;
                                                            wt8 a;
                                                            byc bycVar;
                                                            wt8 a2;
                                                            jyc jycVar2;
                                                            double d;
                                                            wt8 a3;
                                                            byte b3 = r5;
                                                            double d2 = 1000000.0d;
                                                            ArrayList arrayList722 = arrayList8;
                                                            List list2 = list;
                                                            zj0 zj0Var2 = zj0Var;
                                                            l0b l0bVar42 = l0bVar5;
                                                            switch (b3) {
                                                                case 0:
                                                                    int i5 = zj0Var2.a;
                                                                    if (i5 != 0) {
                                                                        l0b.c("BILLING_".concat(wj0.i(i5)));
                                                                        return;
                                                                    }
                                                                    if (list2 != null) {
                                                                        for (int i6 = 0; i6 < list2.size(); i6++) {
                                                                            zt8 zt8Var = (zt8) list2.get(i6);
                                                                            int i7 = 0;
                                                                            while (true) {
                                                                                if (i7 < arrayList722.size()) {
                                                                                    if (((ayc) arrayList722.get(i7)).store_product.equals(zt8Var.c)) {
                                                                                        aycVar2 = (ayc) arrayList722.get(i7);
                                                                                    } else {
                                                                                        i7++;
                                                                                    }
                                                                                } else {
                                                                                    aycVar2 = null;
                                                                                }
                                                                            }
                                                                            if (aycVar2 != null && (a = zt8Var.a()) != null) {
                                                                                aycVar2.currency = a.c;
                                                                                aycVar2.amount = (long) (Math.pow(10.0d, wj0.h().g(aycVar2.currency)) * (a.b / 1000000.0d));
                                                                                aycVar2.loadingStorePrice = false;
                                                                            }
                                                                        }
                                                                    }
                                                                    if (l0bVar42.m != null) {
                                                                        for (int i8 = 0; i8 < l0bVar42.m.size(); i8++) {
                                                                            ayc aycVar22 = (ayc) l0bVar42.m.get(i8);
                                                                            if (aycVar22 != null && aycVar22.loadingStorePrice) {
                                                                                aycVar22.missingStorePrice = true;
                                                                            }
                                                                        }
                                                                    }
                                                                    ws7.f(l0bVar42.a).k(226, new Object[0]);
                                                                    return;
                                                                case 1:
                                                                    int i9 = zj0Var2.a;
                                                                    if (i9 != 0) {
                                                                        l0b.c("BILLING_".concat(wj0.i(i9)));
                                                                        return;
                                                                    }
                                                                    if (list2 != null) {
                                                                        for (int i10 = 0; i10 < list2.size(); i10++) {
                                                                            zt8 zt8Var2 = (zt8) list2.get(i10);
                                                                            int i11 = 0;
                                                                            while (true) {
                                                                                if (i11 < arrayList722.size()) {
                                                                                    if (((byc) arrayList722.get(i11)).store_product.equals(zt8Var2.c)) {
                                                                                        bycVar = (byc) arrayList722.get(i11);
                                                                                    } else {
                                                                                        i11++;
                                                                                    }
                                                                                } else {
                                                                                    bycVar = null;
                                                                                }
                                                                            }
                                                                            if (bycVar != null && (a2 = zt8Var2.a()) != null) {
                                                                                bycVar.currency = a2.c;
                                                                                bycVar.amount = (long) (Math.pow(10.0d, wj0.h().g(bycVar.currency)) * (a2.b / 1000000.0d));
                                                                                bycVar.loadingStorePrice = false;
                                                                            }
                                                                        }
                                                                    }
                                                                    if (l0bVar42.p != null) {
                                                                        for (int i12 = 0; i12 < l0bVar42.p.size(); i12++) {
                                                                            byc bycVar2 = (byc) l0bVar42.p.get(i12);
                                                                            if (bycVar2 != null && bycVar2.loadingStorePrice) {
                                                                                bycVar2.missingStorePrice = true;
                                                                            }
                                                                        }
                                                                    }
                                                                    ws7.f(l0bVar42.a).k(227, new Object[0]);
                                                                    return;
                                                                default:
                                                                    int i13 = zj0Var2.a;
                                                                    if (i13 != 0) {
                                                                        l0b.c("BILLING_".concat(wj0.i(i13)));
                                                                        return;
                                                                    }
                                                                    if (list2 != null) {
                                                                        int i14 = 0;
                                                                        while (i14 < list2.size()) {
                                                                            zt8 zt8Var3 = (zt8) list2.get(i14);
                                                                            int i15 = 0;
                                                                            while (true) {
                                                                                if (i15 < arrayList722.size()) {
                                                                                    if (((jyc) arrayList722.get(i15)).store_product.equals(zt8Var3.c)) {
                                                                                        jycVar2 = (jyc) arrayList722.get(i15);
                                                                                    } else {
                                                                                        i15++;
                                                                                    }
                                                                                } else {
                                                                                    jycVar2 = null;
                                                                                }
                                                                            }
                                                                            if (jycVar2 != null && (a3 = zt8Var3.a()) != null) {
                                                                                jycVar2.currency = a3.c;
                                                                                d = d2;
                                                                                jycVar2.amount = (long) (Math.pow(10.0d, wj0.h().g(jycVar2.currency)) * (a3.b / d2));
                                                                                jycVar2.loadingStorePrice = false;
                                                                            } else {
                                                                                d = d2;
                                                                            }
                                                                            i14++;
                                                                            d2 = d;
                                                                        }
                                                                    }
                                                                    if (l0bVar42.j != null) {
                                                                        for (int i16 = 0; i16 < l0bVar42.j.size(); i16++) {
                                                                            jyc jycVar3 = (jyc) l0bVar42.j.get(i16);
                                                                            if (jycVar3 != null && jycVar3.loadingStorePrice) {
                                                                                jycVar3.missingStorePrice = true;
                                                                            }
                                                                        }
                                                                    }
                                                                    ws7.f(l0bVar42.a).k(225, new Object[0]);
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
                                    while (i32 < arrayList42.size()) {
                                        ?? obj4 = new Object();
                                        obj4.b = "inapp";
                                        obj4.a = ((ayc) arrayList42.get(i32)).store_product;
                                        arrayList7.add(obj4.a());
                                        i32++;
                                    }
                                    wj0.h().o(arrayList7, new vj0() {
                                        @Override
                                        public final void d(final zj0 zj0Var, final List list) {
                                            switch (r3) {
                                                case 0:
                                                    final l0b l0bVar3 = l0bVar2;
                                                    final ArrayList arrayList622 = arrayList42;
                                                    pm.h3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            ayc aycVar2;
                                                            wt8 a;
                                                            byc bycVar;
                                                            wt8 a2;
                                                            jyc jycVar2;
                                                            double d;
                                                            wt8 a3;
                                                            byte b3 = r5;
                                                            double d2 = 1000000.0d;
                                                            ArrayList arrayList722 = arrayList622;
                                                            List list2 = list;
                                                            zj0 zj0Var2 = zj0Var;
                                                            l0b l0bVar42 = l0bVar3;
                                                            switch (b3) {
                                                                case 0:
                                                                    int i5 = zj0Var2.a;
                                                                    if (i5 != 0) {
                                                                        l0b.c("BILLING_".concat(wj0.i(i5)));
                                                                        return;
                                                                    }
                                                                    if (list2 != null) {
                                                                        for (int i6 = 0; i6 < list2.size(); i6++) {
                                                                            zt8 zt8Var = (zt8) list2.get(i6);
                                                                            int i7 = 0;
                                                                            while (true) {
                                                                                if (i7 < arrayList722.size()) {
                                                                                    if (((ayc) arrayList722.get(i7)).store_product.equals(zt8Var.c)) {
                                                                                        aycVar2 = (ayc) arrayList722.get(i7);
                                                                                    } else {
                                                                                        i7++;
                                                                                    }
                                                                                } else {
                                                                                    aycVar2 = null;
                                                                                }
                                                                            }
                                                                            if (aycVar2 != null && (a = zt8Var.a()) != null) {
                                                                                aycVar2.currency = a.c;
                                                                                aycVar2.amount = (long) (Math.pow(10.0d, wj0.h().g(aycVar2.currency)) * (a.b / 1000000.0d));
                                                                                aycVar2.loadingStorePrice = false;
                                                                            }
                                                                        }
                                                                    }
                                                                    if (l0bVar42.m != null) {
                                                                        for (int i8 = 0; i8 < l0bVar42.m.size(); i8++) {
                                                                            ayc aycVar22 = (ayc) l0bVar42.m.get(i8);
                                                                            if (aycVar22 != null && aycVar22.loadingStorePrice) {
                                                                                aycVar22.missingStorePrice = true;
                                                                            }
                                                                        }
                                                                    }
                                                                    ws7.f(l0bVar42.a).k(226, new Object[0]);
                                                                    return;
                                                                case 1:
                                                                    int i9 = zj0Var2.a;
                                                                    if (i9 != 0) {
                                                                        l0b.c("BILLING_".concat(wj0.i(i9)));
                                                                        return;
                                                                    }
                                                                    if (list2 != null) {
                                                                        for (int i10 = 0; i10 < list2.size(); i10++) {
                                                                            zt8 zt8Var2 = (zt8) list2.get(i10);
                                                                            int i11 = 0;
                                                                            while (true) {
                                                                                if (i11 < arrayList722.size()) {
                                                                                    if (((byc) arrayList722.get(i11)).store_product.equals(zt8Var2.c)) {
                                                                                        bycVar = (byc) arrayList722.get(i11);
                                                                                    } else {
                                                                                        i11++;
                                                                                    }
                                                                                } else {
                                                                                    bycVar = null;
                                                                                }
                                                                            }
                                                                            if (bycVar != null && (a2 = zt8Var2.a()) != null) {
                                                                                bycVar.currency = a2.c;
                                                                                bycVar.amount = (long) (Math.pow(10.0d, wj0.h().g(bycVar.currency)) * (a2.b / 1000000.0d));
                                                                                bycVar.loadingStorePrice = false;
                                                                            }
                                                                        }
                                                                    }
                                                                    if (l0bVar42.p != null) {
                                                                        for (int i12 = 0; i12 < l0bVar42.p.size(); i12++) {
                                                                            byc bycVar2 = (byc) l0bVar42.p.get(i12);
                                                                            if (bycVar2 != null && bycVar2.loadingStorePrice) {
                                                                                bycVar2.missingStorePrice = true;
                                                                            }
                                                                        }
                                                                    }
                                                                    ws7.f(l0bVar42.a).k(227, new Object[0]);
                                                                    return;
                                                                default:
                                                                    int i13 = zj0Var2.a;
                                                                    if (i13 != 0) {
                                                                        l0b.c("BILLING_".concat(wj0.i(i13)));
                                                                        return;
                                                                    }
                                                                    if (list2 != null) {
                                                                        int i14 = 0;
                                                                        while (i14 < list2.size()) {
                                                                            zt8 zt8Var3 = (zt8) list2.get(i14);
                                                                            int i15 = 0;
                                                                            while (true) {
                                                                                if (i15 < arrayList722.size()) {
                                                                                    if (((jyc) arrayList722.get(i15)).store_product.equals(zt8Var3.c)) {
                                                                                        jycVar2 = (jyc) arrayList722.get(i15);
                                                                                    } else {
                                                                                        i15++;
                                                                                    }
                                                                                } else {
                                                                                    jycVar2 = null;
                                                                                }
                                                                            }
                                                                            if (jycVar2 != null && (a3 = zt8Var3.a()) != null) {
                                                                                jycVar2.currency = a3.c;
                                                                                d = d2;
                                                                                jycVar2.amount = (long) (Math.pow(10.0d, wj0.h().g(jycVar2.currency)) * (a3.b / d2));
                                                                                jycVar2.loadingStorePrice = false;
                                                                            } else {
                                                                                d = d2;
                                                                            }
                                                                            i14++;
                                                                            d2 = d;
                                                                        }
                                                                    }
                                                                    if (l0bVar42.j != null) {
                                                                        for (int i16 = 0; i16 < l0bVar42.j.size(); i16++) {
                                                                            jyc jycVar3 = (jyc) l0bVar42.j.get(i16);
                                                                            if (jycVar3 != null && jycVar3.loadingStorePrice) {
                                                                                jycVar3.missingStorePrice = true;
                                                                            }
                                                                        }
                                                                    }
                                                                    ws7.f(l0bVar42.a).k(225, new Object[0]);
                                                                    return;
                                                            }
                                                        }
                                                    });
                                                    return;
                                                case 1:
                                                    final l0b l0bVar4 = l0bVar2;
                                                    final ArrayList arrayList72 = arrayList42;
                                                    pm.h3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            ayc aycVar2;
                                                            wt8 a;
                                                            byc bycVar;
                                                            wt8 a2;
                                                            jyc jycVar2;
                                                            double d;
                                                            wt8 a3;
                                                            byte b3 = r5;
                                                            double d2 = 1000000.0d;
                                                            ArrayList arrayList722 = arrayList72;
                                                            List list2 = list;
                                                            zj0 zj0Var2 = zj0Var;
                                                            l0b l0bVar42 = l0bVar4;
                                                            switch (b3) {
                                                                case 0:
                                                                    int i5 = zj0Var2.a;
                                                                    if (i5 != 0) {
                                                                        l0b.c("BILLING_".concat(wj0.i(i5)));
                                                                        return;
                                                                    }
                                                                    if (list2 != null) {
                                                                        for (int i6 = 0; i6 < list2.size(); i6++) {
                                                                            zt8 zt8Var = (zt8) list2.get(i6);
                                                                            int i7 = 0;
                                                                            while (true) {
                                                                                if (i7 < arrayList722.size()) {
                                                                                    if (((ayc) arrayList722.get(i7)).store_product.equals(zt8Var.c)) {
                                                                                        aycVar2 = (ayc) arrayList722.get(i7);
                                                                                    } else {
                                                                                        i7++;
                                                                                    }
                                                                                } else {
                                                                                    aycVar2 = null;
                                                                                }
                                                                            }
                                                                            if (aycVar2 != null && (a = zt8Var.a()) != null) {
                                                                                aycVar2.currency = a.c;
                                                                                aycVar2.amount = (long) (Math.pow(10.0d, wj0.h().g(aycVar2.currency)) * (a.b / 1000000.0d));
                                                                                aycVar2.loadingStorePrice = false;
                                                                            }
                                                                        }
                                                                    }
                                                                    if (l0bVar42.m != null) {
                                                                        for (int i8 = 0; i8 < l0bVar42.m.size(); i8++) {
                                                                            ayc aycVar22 = (ayc) l0bVar42.m.get(i8);
                                                                            if (aycVar22 != null && aycVar22.loadingStorePrice) {
                                                                                aycVar22.missingStorePrice = true;
                                                                            }
                                                                        }
                                                                    }
                                                                    ws7.f(l0bVar42.a).k(226, new Object[0]);
                                                                    return;
                                                                case 1:
                                                                    int i9 = zj0Var2.a;
                                                                    if (i9 != 0) {
                                                                        l0b.c("BILLING_".concat(wj0.i(i9)));
                                                                        return;
                                                                    }
                                                                    if (list2 != null) {
                                                                        for (int i10 = 0; i10 < list2.size(); i10++) {
                                                                            zt8 zt8Var2 = (zt8) list2.get(i10);
                                                                            int i11 = 0;
                                                                            while (true) {
                                                                                if (i11 < arrayList722.size()) {
                                                                                    if (((byc) arrayList722.get(i11)).store_product.equals(zt8Var2.c)) {
                                                                                        bycVar = (byc) arrayList722.get(i11);
                                                                                    } else {
                                                                                        i11++;
                                                                                    }
                                                                                } else {
                                                                                    bycVar = null;
                                                                                }
                                                                            }
                                                                            if (bycVar != null && (a2 = zt8Var2.a()) != null) {
                                                                                bycVar.currency = a2.c;
                                                                                bycVar.amount = (long) (Math.pow(10.0d, wj0.h().g(bycVar.currency)) * (a2.b / 1000000.0d));
                                                                                bycVar.loadingStorePrice = false;
                                                                            }
                                                                        }
                                                                    }
                                                                    if (l0bVar42.p != null) {
                                                                        for (int i12 = 0; i12 < l0bVar42.p.size(); i12++) {
                                                                            byc bycVar2 = (byc) l0bVar42.p.get(i12);
                                                                            if (bycVar2 != null && bycVar2.loadingStorePrice) {
                                                                                bycVar2.missingStorePrice = true;
                                                                            }
                                                                        }
                                                                    }
                                                                    ws7.f(l0bVar42.a).k(227, new Object[0]);
                                                                    return;
                                                                default:
                                                                    int i13 = zj0Var2.a;
                                                                    if (i13 != 0) {
                                                                        l0b.c("BILLING_".concat(wj0.i(i13)));
                                                                        return;
                                                                    }
                                                                    if (list2 != null) {
                                                                        int i14 = 0;
                                                                        while (i14 < list2.size()) {
                                                                            zt8 zt8Var3 = (zt8) list2.get(i14);
                                                                            int i15 = 0;
                                                                            while (true) {
                                                                                if (i15 < arrayList722.size()) {
                                                                                    if (((jyc) arrayList722.get(i15)).store_product.equals(zt8Var3.c)) {
                                                                                        jycVar2 = (jyc) arrayList722.get(i15);
                                                                                    } else {
                                                                                        i15++;
                                                                                    }
                                                                                } else {
                                                                                    jycVar2 = null;
                                                                                }
                                                                            }
                                                                            if (jycVar2 != null && (a3 = zt8Var3.a()) != null) {
                                                                                jycVar2.currency = a3.c;
                                                                                d = d2;
                                                                                jycVar2.amount = (long) (Math.pow(10.0d, wj0.h().g(jycVar2.currency)) * (a3.b / d2));
                                                                                jycVar2.loadingStorePrice = false;
                                                                            } else {
                                                                                d = d2;
                                                                            }
                                                                            i14++;
                                                                            d2 = d;
                                                                        }
                                                                    }
                                                                    if (l0bVar42.j != null) {
                                                                        for (int i16 = 0; i16 < l0bVar42.j.size(); i16++) {
                                                                            jyc jycVar3 = (jyc) l0bVar42.j.get(i16);
                                                                            if (jycVar3 != null && jycVar3.loadingStorePrice) {
                                                                                jycVar3.missingStorePrice = true;
                                                                            }
                                                                        }
                                                                    }
                                                                    ws7.f(l0bVar42.a).k(225, new Object[0]);
                                                                    return;
                                                            }
                                                        }
                                                    });
                                                    return;
                                                default:
                                                    final l0b l0bVar5 = l0bVar2;
                                                    final ArrayList arrayList8 = arrayList42;
                                                    pm.h3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            ayc aycVar2;
                                                            wt8 a;
                                                            byc bycVar;
                                                            wt8 a2;
                                                            jyc jycVar2;
                                                            double d;
                                                            wt8 a3;
                                                            byte b3 = r5;
                                                            double d2 = 1000000.0d;
                                                            ArrayList arrayList722 = arrayList8;
                                                            List list2 = list;
                                                            zj0 zj0Var2 = zj0Var;
                                                            l0b l0bVar42 = l0bVar5;
                                                            switch (b3) {
                                                                case 0:
                                                                    int i5 = zj0Var2.a;
                                                                    if (i5 != 0) {
                                                                        l0b.c("BILLING_".concat(wj0.i(i5)));
                                                                        return;
                                                                    }
                                                                    if (list2 != null) {
                                                                        for (int i6 = 0; i6 < list2.size(); i6++) {
                                                                            zt8 zt8Var = (zt8) list2.get(i6);
                                                                            int i7 = 0;
                                                                            while (true) {
                                                                                if (i7 < arrayList722.size()) {
                                                                                    if (((ayc) arrayList722.get(i7)).store_product.equals(zt8Var.c)) {
                                                                                        aycVar2 = (ayc) arrayList722.get(i7);
                                                                                    } else {
                                                                                        i7++;
                                                                                    }
                                                                                } else {
                                                                                    aycVar2 = null;
                                                                                }
                                                                            }
                                                                            if (aycVar2 != null && (a = zt8Var.a()) != null) {
                                                                                aycVar2.currency = a.c;
                                                                                aycVar2.amount = (long) (Math.pow(10.0d, wj0.h().g(aycVar2.currency)) * (a.b / 1000000.0d));
                                                                                aycVar2.loadingStorePrice = false;
                                                                            }
                                                                        }
                                                                    }
                                                                    if (l0bVar42.m != null) {
                                                                        for (int i8 = 0; i8 < l0bVar42.m.size(); i8++) {
                                                                            ayc aycVar22 = (ayc) l0bVar42.m.get(i8);
                                                                            if (aycVar22 != null && aycVar22.loadingStorePrice) {
                                                                                aycVar22.missingStorePrice = true;
                                                                            }
                                                                        }
                                                                    }
                                                                    ws7.f(l0bVar42.a).k(226, new Object[0]);
                                                                    return;
                                                                case 1:
                                                                    int i9 = zj0Var2.a;
                                                                    if (i9 != 0) {
                                                                        l0b.c("BILLING_".concat(wj0.i(i9)));
                                                                        return;
                                                                    }
                                                                    if (list2 != null) {
                                                                        for (int i10 = 0; i10 < list2.size(); i10++) {
                                                                            zt8 zt8Var2 = (zt8) list2.get(i10);
                                                                            int i11 = 0;
                                                                            while (true) {
                                                                                if (i11 < arrayList722.size()) {
                                                                                    if (((byc) arrayList722.get(i11)).store_product.equals(zt8Var2.c)) {
                                                                                        bycVar = (byc) arrayList722.get(i11);
                                                                                    } else {
                                                                                        i11++;
                                                                                    }
                                                                                } else {
                                                                                    bycVar = null;
                                                                                }
                                                                            }
                                                                            if (bycVar != null && (a2 = zt8Var2.a()) != null) {
                                                                                bycVar.currency = a2.c;
                                                                                bycVar.amount = (long) (Math.pow(10.0d, wj0.h().g(bycVar.currency)) * (a2.b / 1000000.0d));
                                                                                bycVar.loadingStorePrice = false;
                                                                            }
                                                                        }
                                                                    }
                                                                    if (l0bVar42.p != null) {
                                                                        for (int i12 = 0; i12 < l0bVar42.p.size(); i12++) {
                                                                            byc bycVar2 = (byc) l0bVar42.p.get(i12);
                                                                            if (bycVar2 != null && bycVar2.loadingStorePrice) {
                                                                                bycVar2.missingStorePrice = true;
                                                                            }
                                                                        }
                                                                    }
                                                                    ws7.f(l0bVar42.a).k(227, new Object[0]);
                                                                    return;
                                                                default:
                                                                    int i13 = zj0Var2.a;
                                                                    if (i13 != 0) {
                                                                        l0b.c("BILLING_".concat(wj0.i(i13)));
                                                                        return;
                                                                    }
                                                                    if (list2 != null) {
                                                                        int i14 = 0;
                                                                        while (i14 < list2.size()) {
                                                                            zt8 zt8Var3 = (zt8) list2.get(i14);
                                                                            int i15 = 0;
                                                                            while (true) {
                                                                                if (i15 < arrayList722.size()) {
                                                                                    if (((jyc) arrayList722.get(i15)).store_product.equals(zt8Var3.c)) {
                                                                                        jycVar2 = (jyc) arrayList722.get(i15);
                                                                                    } else {
                                                                                        i15++;
                                                                                    }
                                                                                } else {
                                                                                    jycVar2 = null;
                                                                                }
                                                                            }
                                                                            if (jycVar2 != null && (a3 = zt8Var3.a()) != null) {
                                                                                jycVar2.currency = a3.c;
                                                                                d = d2;
                                                                                jycVar2.amount = (long) (Math.pow(10.0d, wj0.h().g(jycVar2.currency)) * (a3.b / d2));
                                                                                jycVar2.loadingStorePrice = false;
                                                                            } else {
                                                                                d = d2;
                                                                            }
                                                                            i14++;
                                                                            d2 = d;
                                                                        }
                                                                    }
                                                                    if (l0bVar42.j != null) {
                                                                        for (int i16 = 0; i16 < l0bVar42.j.size(); i16++) {
                                                                            jyc jycVar3 = (jyc) l0bVar42.j.get(i16);
                                                                            if (jycVar3 != null && jycVar3.loadingStorePrice) {
                                                                                jycVar3.missingStorePrice = true;
                                                                            }
                                                                        }
                                                                    }
                                                                    ws7.f(l0bVar42.a).k(225, new Object[0]);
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
                    if (!wj0.h().j()) {
                        wj0.h().i.add(runnable2);
                        return;
                    } else {
                        runnable2.run();
                        return;
                    }
                }
                return;
            case 4:
                gg7.w1(l0bVar.a).d4((g8d) tLObject, false);
                return;
            default:
                ArrayList arrayList7 = new ArrayList();
                final ArrayList arrayList8 = new ArrayList();
                if (tLObject instanceof Vector) {
                    ArrayList<T> arrayList9 = ((Vector) tLObject).objects;
                    int size3 = arrayList9.size();
                    int i5 = 0;
                    while (i5 < size3) {
                        Object obj3 = arrayList9.get(i5);
                        i5++;
                        if (obj3 instanceof byc) {
                            byc bycVar = (byc) obj3;
                            arrayList7.add(bycVar);
                            if (bycVar.store_product != null && !n21.b()) {
                                arrayList8.add(bycVar);
                                bycVar.loadingStorePrice = true;
                            }
                        }
                    }
                    l0bVar.o = true;
                }
                l0bVar.p = arrayList7;
                l0bVar.n = false;
                ws7.f(l0bVar.a).k(227, new Object[0]);
                if (!arrayList8.isEmpty()) {
                    Runnable runnable3 = new Runnable() {
                        @Override
                        public final void run() {
                            byte b2 = r3;
                            final ArrayList arrayList42 = arrayList8;
                            final l0b l0bVar2 = l0bVar;
                            int i32 = 0;
                            switch (b2) {
                                case 0:
                                    ArrayList arrayList52 = new ArrayList();
                                    for (int i42 = 0; i42 < arrayList42.size(); i42++) {
                                        ?? obj22 = new Object();
                                        obj22.b = "inapp";
                                        obj22.a = ((byc) arrayList42.get(i42)).store_product;
                                        arrayList52.add(obj22.a());
                                    }
                                    wj0.h().o(arrayList52, new vj0() {
                                        @Override
                                        public final void d(final zj0 zj0Var, final List list) {
                                            switch (r3) {
                                                case 0:
                                                    final l0b l0bVar3 = l0bVar2;
                                                    final ArrayList arrayList622 = arrayList42;
                                                    pm.h3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            ayc aycVar2;
                                                            wt8 a;
                                                            byc bycVar2;
                                                            wt8 a2;
                                                            jyc jycVar2;
                                                            double d;
                                                            wt8 a3;
                                                            byte b3 = r5;
                                                            double d2 = 1000000.0d;
                                                            ArrayList arrayList722 = arrayList622;
                                                            List list2 = list;
                                                            zj0 zj0Var2 = zj0Var;
                                                            l0b l0bVar42 = l0bVar3;
                                                            switch (b3) {
                                                                case 0:
                                                                    int i52 = zj0Var2.a;
                                                                    if (i52 != 0) {
                                                                        l0b.c("BILLING_".concat(wj0.i(i52)));
                                                                        return;
                                                                    }
                                                                    if (list2 != null) {
                                                                        for (int i6 = 0; i6 < list2.size(); i6++) {
                                                                            zt8 zt8Var = (zt8) list2.get(i6);
                                                                            int i7 = 0;
                                                                            while (true) {
                                                                                if (i7 < arrayList722.size()) {
                                                                                    if (((ayc) arrayList722.get(i7)).store_product.equals(zt8Var.c)) {
                                                                                        aycVar2 = (ayc) arrayList722.get(i7);
                                                                                    } else {
                                                                                        i7++;
                                                                                    }
                                                                                } else {
                                                                                    aycVar2 = null;
                                                                                }
                                                                            }
                                                                            if (aycVar2 != null && (a = zt8Var.a()) != null) {
                                                                                aycVar2.currency = a.c;
                                                                                aycVar2.amount = (long) (Math.pow(10.0d, wj0.h().g(aycVar2.currency)) * (a.b / 1000000.0d));
                                                                                aycVar2.loadingStorePrice = false;
                                                                            }
                                                                        }
                                                                    }
                                                                    if (l0bVar42.m != null) {
                                                                        for (int i8 = 0; i8 < l0bVar42.m.size(); i8++) {
                                                                            ayc aycVar22 = (ayc) l0bVar42.m.get(i8);
                                                                            if (aycVar22 != null && aycVar22.loadingStorePrice) {
                                                                                aycVar22.missingStorePrice = true;
                                                                            }
                                                                        }
                                                                    }
                                                                    ws7.f(l0bVar42.a).k(226, new Object[0]);
                                                                    return;
                                                                case 1:
                                                                    int i9 = zj0Var2.a;
                                                                    if (i9 != 0) {
                                                                        l0b.c("BILLING_".concat(wj0.i(i9)));
                                                                        return;
                                                                    }
                                                                    if (list2 != null) {
                                                                        for (int i10 = 0; i10 < list2.size(); i10++) {
                                                                            zt8 zt8Var2 = (zt8) list2.get(i10);
                                                                            int i11 = 0;
                                                                            while (true) {
                                                                                if (i11 < arrayList722.size()) {
                                                                                    if (((byc) arrayList722.get(i11)).store_product.equals(zt8Var2.c)) {
                                                                                        bycVar2 = (byc) arrayList722.get(i11);
                                                                                    } else {
                                                                                        i11++;
                                                                                    }
                                                                                } else {
                                                                                    bycVar2 = null;
                                                                                }
                                                                            }
                                                                            if (bycVar2 != null && (a2 = zt8Var2.a()) != null) {
                                                                                bycVar2.currency = a2.c;
                                                                                bycVar2.amount = (long) (Math.pow(10.0d, wj0.h().g(bycVar2.currency)) * (a2.b / 1000000.0d));
                                                                                bycVar2.loadingStorePrice = false;
                                                                            }
                                                                        }
                                                                    }
                                                                    if (l0bVar42.p != null) {
                                                                        for (int i12 = 0; i12 < l0bVar42.p.size(); i12++) {
                                                                            byc bycVar22 = (byc) l0bVar42.p.get(i12);
                                                                            if (bycVar22 != null && bycVar22.loadingStorePrice) {
                                                                                bycVar22.missingStorePrice = true;
                                                                            }
                                                                        }
                                                                    }
                                                                    ws7.f(l0bVar42.a).k(227, new Object[0]);
                                                                    return;
                                                                default:
                                                                    int i13 = zj0Var2.a;
                                                                    if (i13 != 0) {
                                                                        l0b.c("BILLING_".concat(wj0.i(i13)));
                                                                        return;
                                                                    }
                                                                    if (list2 != null) {
                                                                        int i14 = 0;
                                                                        while (i14 < list2.size()) {
                                                                            zt8 zt8Var3 = (zt8) list2.get(i14);
                                                                            int i15 = 0;
                                                                            while (true) {
                                                                                if (i15 < arrayList722.size()) {
                                                                                    if (((jyc) arrayList722.get(i15)).store_product.equals(zt8Var3.c)) {
                                                                                        jycVar2 = (jyc) arrayList722.get(i15);
                                                                                    } else {
                                                                                        i15++;
                                                                                    }
                                                                                } else {
                                                                                    jycVar2 = null;
                                                                                }
                                                                            }
                                                                            if (jycVar2 != null && (a3 = zt8Var3.a()) != null) {
                                                                                jycVar2.currency = a3.c;
                                                                                d = d2;
                                                                                jycVar2.amount = (long) (Math.pow(10.0d, wj0.h().g(jycVar2.currency)) * (a3.b / d2));
                                                                                jycVar2.loadingStorePrice = false;
                                                                            } else {
                                                                                d = d2;
                                                                            }
                                                                            i14++;
                                                                            d2 = d;
                                                                        }
                                                                    }
                                                                    if (l0bVar42.j != null) {
                                                                        for (int i16 = 0; i16 < l0bVar42.j.size(); i16++) {
                                                                            jyc jycVar3 = (jyc) l0bVar42.j.get(i16);
                                                                            if (jycVar3 != null && jycVar3.loadingStorePrice) {
                                                                                jycVar3.missingStorePrice = true;
                                                                            }
                                                                        }
                                                                    }
                                                                    ws7.f(l0bVar42.a).k(225, new Object[0]);
                                                                    return;
                                                            }
                                                        }
                                                    });
                                                    return;
                                                case 1:
                                                    final l0b l0bVar4 = l0bVar2;
                                                    final ArrayList arrayList72 = arrayList42;
                                                    pm.h3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            ayc aycVar2;
                                                            wt8 a;
                                                            byc bycVar2;
                                                            wt8 a2;
                                                            jyc jycVar2;
                                                            double d;
                                                            wt8 a3;
                                                            byte b3 = r5;
                                                            double d2 = 1000000.0d;
                                                            ArrayList arrayList722 = arrayList72;
                                                            List list2 = list;
                                                            zj0 zj0Var2 = zj0Var;
                                                            l0b l0bVar42 = l0bVar4;
                                                            switch (b3) {
                                                                case 0:
                                                                    int i52 = zj0Var2.a;
                                                                    if (i52 != 0) {
                                                                        l0b.c("BILLING_".concat(wj0.i(i52)));
                                                                        return;
                                                                    }
                                                                    if (list2 != null) {
                                                                        for (int i6 = 0; i6 < list2.size(); i6++) {
                                                                            zt8 zt8Var = (zt8) list2.get(i6);
                                                                            int i7 = 0;
                                                                            while (true) {
                                                                                if (i7 < arrayList722.size()) {
                                                                                    if (((ayc) arrayList722.get(i7)).store_product.equals(zt8Var.c)) {
                                                                                        aycVar2 = (ayc) arrayList722.get(i7);
                                                                                    } else {
                                                                                        i7++;
                                                                                    }
                                                                                } else {
                                                                                    aycVar2 = null;
                                                                                }
                                                                            }
                                                                            if (aycVar2 != null && (a = zt8Var.a()) != null) {
                                                                                aycVar2.currency = a.c;
                                                                                aycVar2.amount = (long) (Math.pow(10.0d, wj0.h().g(aycVar2.currency)) * (a.b / 1000000.0d));
                                                                                aycVar2.loadingStorePrice = false;
                                                                            }
                                                                        }
                                                                    }
                                                                    if (l0bVar42.m != null) {
                                                                        for (int i8 = 0; i8 < l0bVar42.m.size(); i8++) {
                                                                            ayc aycVar22 = (ayc) l0bVar42.m.get(i8);
                                                                            if (aycVar22 != null && aycVar22.loadingStorePrice) {
                                                                                aycVar22.missingStorePrice = true;
                                                                            }
                                                                        }
                                                                    }
                                                                    ws7.f(l0bVar42.a).k(226, new Object[0]);
                                                                    return;
                                                                case 1:
                                                                    int i9 = zj0Var2.a;
                                                                    if (i9 != 0) {
                                                                        l0b.c("BILLING_".concat(wj0.i(i9)));
                                                                        return;
                                                                    }
                                                                    if (list2 != null) {
                                                                        for (int i10 = 0; i10 < list2.size(); i10++) {
                                                                            zt8 zt8Var2 = (zt8) list2.get(i10);
                                                                            int i11 = 0;
                                                                            while (true) {
                                                                                if (i11 < arrayList722.size()) {
                                                                                    if (((byc) arrayList722.get(i11)).store_product.equals(zt8Var2.c)) {
                                                                                        bycVar2 = (byc) arrayList722.get(i11);
                                                                                    } else {
                                                                                        i11++;
                                                                                    }
                                                                                } else {
                                                                                    bycVar2 = null;
                                                                                }
                                                                            }
                                                                            if (bycVar2 != null && (a2 = zt8Var2.a()) != null) {
                                                                                bycVar2.currency = a2.c;
                                                                                bycVar2.amount = (long) (Math.pow(10.0d, wj0.h().g(bycVar2.currency)) * (a2.b / 1000000.0d));
                                                                                bycVar2.loadingStorePrice = false;
                                                                            }
                                                                        }
                                                                    }
                                                                    if (l0bVar42.p != null) {
                                                                        for (int i12 = 0; i12 < l0bVar42.p.size(); i12++) {
                                                                            byc bycVar22 = (byc) l0bVar42.p.get(i12);
                                                                            if (bycVar22 != null && bycVar22.loadingStorePrice) {
                                                                                bycVar22.missingStorePrice = true;
                                                                            }
                                                                        }
                                                                    }
                                                                    ws7.f(l0bVar42.a).k(227, new Object[0]);
                                                                    return;
                                                                default:
                                                                    int i13 = zj0Var2.a;
                                                                    if (i13 != 0) {
                                                                        l0b.c("BILLING_".concat(wj0.i(i13)));
                                                                        return;
                                                                    }
                                                                    if (list2 != null) {
                                                                        int i14 = 0;
                                                                        while (i14 < list2.size()) {
                                                                            zt8 zt8Var3 = (zt8) list2.get(i14);
                                                                            int i15 = 0;
                                                                            while (true) {
                                                                                if (i15 < arrayList722.size()) {
                                                                                    if (((jyc) arrayList722.get(i15)).store_product.equals(zt8Var3.c)) {
                                                                                        jycVar2 = (jyc) arrayList722.get(i15);
                                                                                    } else {
                                                                                        i15++;
                                                                                    }
                                                                                } else {
                                                                                    jycVar2 = null;
                                                                                }
                                                                            }
                                                                            if (jycVar2 != null && (a3 = zt8Var3.a()) != null) {
                                                                                jycVar2.currency = a3.c;
                                                                                d = d2;
                                                                                jycVar2.amount = (long) (Math.pow(10.0d, wj0.h().g(jycVar2.currency)) * (a3.b / d2));
                                                                                jycVar2.loadingStorePrice = false;
                                                                            } else {
                                                                                d = d2;
                                                                            }
                                                                            i14++;
                                                                            d2 = d;
                                                                        }
                                                                    }
                                                                    if (l0bVar42.j != null) {
                                                                        for (int i16 = 0; i16 < l0bVar42.j.size(); i16++) {
                                                                            jyc jycVar3 = (jyc) l0bVar42.j.get(i16);
                                                                            if (jycVar3 != null && jycVar3.loadingStorePrice) {
                                                                                jycVar3.missingStorePrice = true;
                                                                            }
                                                                        }
                                                                    }
                                                                    ws7.f(l0bVar42.a).k(225, new Object[0]);
                                                                    return;
                                                            }
                                                        }
                                                    });
                                                    return;
                                                default:
                                                    final l0b l0bVar5 = l0bVar2;
                                                    final ArrayList arrayList82 = arrayList42;
                                                    pm.h3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            ayc aycVar2;
                                                            wt8 a;
                                                            byc bycVar2;
                                                            wt8 a2;
                                                            jyc jycVar2;
                                                            double d;
                                                            wt8 a3;
                                                            byte b3 = r5;
                                                            double d2 = 1000000.0d;
                                                            ArrayList arrayList722 = arrayList82;
                                                            List list2 = list;
                                                            zj0 zj0Var2 = zj0Var;
                                                            l0b l0bVar42 = l0bVar5;
                                                            switch (b3) {
                                                                case 0:
                                                                    int i52 = zj0Var2.a;
                                                                    if (i52 != 0) {
                                                                        l0b.c("BILLING_".concat(wj0.i(i52)));
                                                                        return;
                                                                    }
                                                                    if (list2 != null) {
                                                                        for (int i6 = 0; i6 < list2.size(); i6++) {
                                                                            zt8 zt8Var = (zt8) list2.get(i6);
                                                                            int i7 = 0;
                                                                            while (true) {
                                                                                if (i7 < arrayList722.size()) {
                                                                                    if (((ayc) arrayList722.get(i7)).store_product.equals(zt8Var.c)) {
                                                                                        aycVar2 = (ayc) arrayList722.get(i7);
                                                                                    } else {
                                                                                        i7++;
                                                                                    }
                                                                                } else {
                                                                                    aycVar2 = null;
                                                                                }
                                                                            }
                                                                            if (aycVar2 != null && (a = zt8Var.a()) != null) {
                                                                                aycVar2.currency = a.c;
                                                                                aycVar2.amount = (long) (Math.pow(10.0d, wj0.h().g(aycVar2.currency)) * (a.b / 1000000.0d));
                                                                                aycVar2.loadingStorePrice = false;
                                                                            }
                                                                        }
                                                                    }
                                                                    if (l0bVar42.m != null) {
                                                                        for (int i8 = 0; i8 < l0bVar42.m.size(); i8++) {
                                                                            ayc aycVar22 = (ayc) l0bVar42.m.get(i8);
                                                                            if (aycVar22 != null && aycVar22.loadingStorePrice) {
                                                                                aycVar22.missingStorePrice = true;
                                                                            }
                                                                        }
                                                                    }
                                                                    ws7.f(l0bVar42.a).k(226, new Object[0]);
                                                                    return;
                                                                case 1:
                                                                    int i9 = zj0Var2.a;
                                                                    if (i9 != 0) {
                                                                        l0b.c("BILLING_".concat(wj0.i(i9)));
                                                                        return;
                                                                    }
                                                                    if (list2 != null) {
                                                                        for (int i10 = 0; i10 < list2.size(); i10++) {
                                                                            zt8 zt8Var2 = (zt8) list2.get(i10);
                                                                            int i11 = 0;
                                                                            while (true) {
                                                                                if (i11 < arrayList722.size()) {
                                                                                    if (((byc) arrayList722.get(i11)).store_product.equals(zt8Var2.c)) {
                                                                                        bycVar2 = (byc) arrayList722.get(i11);
                                                                                    } else {
                                                                                        i11++;
                                                                                    }
                                                                                } else {
                                                                                    bycVar2 = null;
                                                                                }
                                                                            }
                                                                            if (bycVar2 != null && (a2 = zt8Var2.a()) != null) {
                                                                                bycVar2.currency = a2.c;
                                                                                bycVar2.amount = (long) (Math.pow(10.0d, wj0.h().g(bycVar2.currency)) * (a2.b / 1000000.0d));
                                                                                bycVar2.loadingStorePrice = false;
                                                                            }
                                                                        }
                                                                    }
                                                                    if (l0bVar42.p != null) {
                                                                        for (int i12 = 0; i12 < l0bVar42.p.size(); i12++) {
                                                                            byc bycVar22 = (byc) l0bVar42.p.get(i12);
                                                                            if (bycVar22 != null && bycVar22.loadingStorePrice) {
                                                                                bycVar22.missingStorePrice = true;
                                                                            }
                                                                        }
                                                                    }
                                                                    ws7.f(l0bVar42.a).k(227, new Object[0]);
                                                                    return;
                                                                default:
                                                                    int i13 = zj0Var2.a;
                                                                    if (i13 != 0) {
                                                                        l0b.c("BILLING_".concat(wj0.i(i13)));
                                                                        return;
                                                                    }
                                                                    if (list2 != null) {
                                                                        int i14 = 0;
                                                                        while (i14 < list2.size()) {
                                                                            zt8 zt8Var3 = (zt8) list2.get(i14);
                                                                            int i15 = 0;
                                                                            while (true) {
                                                                                if (i15 < arrayList722.size()) {
                                                                                    if (((jyc) arrayList722.get(i15)).store_product.equals(zt8Var3.c)) {
                                                                                        jycVar2 = (jyc) arrayList722.get(i15);
                                                                                    } else {
                                                                                        i15++;
                                                                                    }
                                                                                } else {
                                                                                    jycVar2 = null;
                                                                                }
                                                                            }
                                                                            if (jycVar2 != null && (a3 = zt8Var3.a()) != null) {
                                                                                jycVar2.currency = a3.c;
                                                                                d = d2;
                                                                                jycVar2.amount = (long) (Math.pow(10.0d, wj0.h().g(jycVar2.currency)) * (a3.b / d2));
                                                                                jycVar2.loadingStorePrice = false;
                                                                            } else {
                                                                                d = d2;
                                                                            }
                                                                            i14++;
                                                                            d2 = d;
                                                                        }
                                                                    }
                                                                    if (l0bVar42.j != null) {
                                                                        for (int i16 = 0; i16 < l0bVar42.j.size(); i16++) {
                                                                            jyc jycVar3 = (jyc) l0bVar42.j.get(i16);
                                                                            if (jycVar3 != null && jycVar3.loadingStorePrice) {
                                                                                jycVar3.missingStorePrice = true;
                                                                            }
                                                                        }
                                                                    }
                                                                    ws7.f(l0bVar42.a).k(225, new Object[0]);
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
                                    while (i32 < arrayList42.size()) {
                                        ?? obj32 = new Object();
                                        obj32.b = "inapp";
                                        obj32.a = ((jyc) arrayList42.get(i32)).store_product;
                                        arrayList62.add(obj32.a());
                                        i32++;
                                    }
                                    wj0.h().o(arrayList62, new vj0() {
                                        @Override
                                        public final void d(final zj0 zj0Var, final List list) {
                                            switch (r3) {
                                                case 0:
                                                    final l0b l0bVar3 = l0bVar2;
                                                    final ArrayList arrayList622 = arrayList42;
                                                    pm.h3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            ayc aycVar2;
                                                            wt8 a;
                                                            byc bycVar2;
                                                            wt8 a2;
                                                            jyc jycVar2;
                                                            double d;
                                                            wt8 a3;
                                                            byte b3 = r5;
                                                            double d2 = 1000000.0d;
                                                            ArrayList arrayList722 = arrayList622;
                                                            List list2 = list;
                                                            zj0 zj0Var2 = zj0Var;
                                                            l0b l0bVar42 = l0bVar3;
                                                            switch (b3) {
                                                                case 0:
                                                                    int i52 = zj0Var2.a;
                                                                    if (i52 != 0) {
                                                                        l0b.c("BILLING_".concat(wj0.i(i52)));
                                                                        return;
                                                                    }
                                                                    if (list2 != null) {
                                                                        for (int i6 = 0; i6 < list2.size(); i6++) {
                                                                            zt8 zt8Var = (zt8) list2.get(i6);
                                                                            int i7 = 0;
                                                                            while (true) {
                                                                                if (i7 < arrayList722.size()) {
                                                                                    if (((ayc) arrayList722.get(i7)).store_product.equals(zt8Var.c)) {
                                                                                        aycVar2 = (ayc) arrayList722.get(i7);
                                                                                    } else {
                                                                                        i7++;
                                                                                    }
                                                                                } else {
                                                                                    aycVar2 = null;
                                                                                }
                                                                            }
                                                                            if (aycVar2 != null && (a = zt8Var.a()) != null) {
                                                                                aycVar2.currency = a.c;
                                                                                aycVar2.amount = (long) (Math.pow(10.0d, wj0.h().g(aycVar2.currency)) * (a.b / 1000000.0d));
                                                                                aycVar2.loadingStorePrice = false;
                                                                            }
                                                                        }
                                                                    }
                                                                    if (l0bVar42.m != null) {
                                                                        for (int i8 = 0; i8 < l0bVar42.m.size(); i8++) {
                                                                            ayc aycVar22 = (ayc) l0bVar42.m.get(i8);
                                                                            if (aycVar22 != null && aycVar22.loadingStorePrice) {
                                                                                aycVar22.missingStorePrice = true;
                                                                            }
                                                                        }
                                                                    }
                                                                    ws7.f(l0bVar42.a).k(226, new Object[0]);
                                                                    return;
                                                                case 1:
                                                                    int i9 = zj0Var2.a;
                                                                    if (i9 != 0) {
                                                                        l0b.c("BILLING_".concat(wj0.i(i9)));
                                                                        return;
                                                                    }
                                                                    if (list2 != null) {
                                                                        for (int i10 = 0; i10 < list2.size(); i10++) {
                                                                            zt8 zt8Var2 = (zt8) list2.get(i10);
                                                                            int i11 = 0;
                                                                            while (true) {
                                                                                if (i11 < arrayList722.size()) {
                                                                                    if (((byc) arrayList722.get(i11)).store_product.equals(zt8Var2.c)) {
                                                                                        bycVar2 = (byc) arrayList722.get(i11);
                                                                                    } else {
                                                                                        i11++;
                                                                                    }
                                                                                } else {
                                                                                    bycVar2 = null;
                                                                                }
                                                                            }
                                                                            if (bycVar2 != null && (a2 = zt8Var2.a()) != null) {
                                                                                bycVar2.currency = a2.c;
                                                                                bycVar2.amount = (long) (Math.pow(10.0d, wj0.h().g(bycVar2.currency)) * (a2.b / 1000000.0d));
                                                                                bycVar2.loadingStorePrice = false;
                                                                            }
                                                                        }
                                                                    }
                                                                    if (l0bVar42.p != null) {
                                                                        for (int i12 = 0; i12 < l0bVar42.p.size(); i12++) {
                                                                            byc bycVar22 = (byc) l0bVar42.p.get(i12);
                                                                            if (bycVar22 != null && bycVar22.loadingStorePrice) {
                                                                                bycVar22.missingStorePrice = true;
                                                                            }
                                                                        }
                                                                    }
                                                                    ws7.f(l0bVar42.a).k(227, new Object[0]);
                                                                    return;
                                                                default:
                                                                    int i13 = zj0Var2.a;
                                                                    if (i13 != 0) {
                                                                        l0b.c("BILLING_".concat(wj0.i(i13)));
                                                                        return;
                                                                    }
                                                                    if (list2 != null) {
                                                                        int i14 = 0;
                                                                        while (i14 < list2.size()) {
                                                                            zt8 zt8Var3 = (zt8) list2.get(i14);
                                                                            int i15 = 0;
                                                                            while (true) {
                                                                                if (i15 < arrayList722.size()) {
                                                                                    if (((jyc) arrayList722.get(i15)).store_product.equals(zt8Var3.c)) {
                                                                                        jycVar2 = (jyc) arrayList722.get(i15);
                                                                                    } else {
                                                                                        i15++;
                                                                                    }
                                                                                } else {
                                                                                    jycVar2 = null;
                                                                                }
                                                                            }
                                                                            if (jycVar2 != null && (a3 = zt8Var3.a()) != null) {
                                                                                jycVar2.currency = a3.c;
                                                                                d = d2;
                                                                                jycVar2.amount = (long) (Math.pow(10.0d, wj0.h().g(jycVar2.currency)) * (a3.b / d2));
                                                                                jycVar2.loadingStorePrice = false;
                                                                            } else {
                                                                                d = d2;
                                                                            }
                                                                            i14++;
                                                                            d2 = d;
                                                                        }
                                                                    }
                                                                    if (l0bVar42.j != null) {
                                                                        for (int i16 = 0; i16 < l0bVar42.j.size(); i16++) {
                                                                            jyc jycVar3 = (jyc) l0bVar42.j.get(i16);
                                                                            if (jycVar3 != null && jycVar3.loadingStorePrice) {
                                                                                jycVar3.missingStorePrice = true;
                                                                            }
                                                                        }
                                                                    }
                                                                    ws7.f(l0bVar42.a).k(225, new Object[0]);
                                                                    return;
                                                            }
                                                        }
                                                    });
                                                    return;
                                                case 1:
                                                    final l0b l0bVar4 = l0bVar2;
                                                    final ArrayList arrayList72 = arrayList42;
                                                    pm.h3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            ayc aycVar2;
                                                            wt8 a;
                                                            byc bycVar2;
                                                            wt8 a2;
                                                            jyc jycVar2;
                                                            double d;
                                                            wt8 a3;
                                                            byte b3 = r5;
                                                            double d2 = 1000000.0d;
                                                            ArrayList arrayList722 = arrayList72;
                                                            List list2 = list;
                                                            zj0 zj0Var2 = zj0Var;
                                                            l0b l0bVar42 = l0bVar4;
                                                            switch (b3) {
                                                                case 0:
                                                                    int i52 = zj0Var2.a;
                                                                    if (i52 != 0) {
                                                                        l0b.c("BILLING_".concat(wj0.i(i52)));
                                                                        return;
                                                                    }
                                                                    if (list2 != null) {
                                                                        for (int i6 = 0; i6 < list2.size(); i6++) {
                                                                            zt8 zt8Var = (zt8) list2.get(i6);
                                                                            int i7 = 0;
                                                                            while (true) {
                                                                                if (i7 < arrayList722.size()) {
                                                                                    if (((ayc) arrayList722.get(i7)).store_product.equals(zt8Var.c)) {
                                                                                        aycVar2 = (ayc) arrayList722.get(i7);
                                                                                    } else {
                                                                                        i7++;
                                                                                    }
                                                                                } else {
                                                                                    aycVar2 = null;
                                                                                }
                                                                            }
                                                                            if (aycVar2 != null && (a = zt8Var.a()) != null) {
                                                                                aycVar2.currency = a.c;
                                                                                aycVar2.amount = (long) (Math.pow(10.0d, wj0.h().g(aycVar2.currency)) * (a.b / 1000000.0d));
                                                                                aycVar2.loadingStorePrice = false;
                                                                            }
                                                                        }
                                                                    }
                                                                    if (l0bVar42.m != null) {
                                                                        for (int i8 = 0; i8 < l0bVar42.m.size(); i8++) {
                                                                            ayc aycVar22 = (ayc) l0bVar42.m.get(i8);
                                                                            if (aycVar22 != null && aycVar22.loadingStorePrice) {
                                                                                aycVar22.missingStorePrice = true;
                                                                            }
                                                                        }
                                                                    }
                                                                    ws7.f(l0bVar42.a).k(226, new Object[0]);
                                                                    return;
                                                                case 1:
                                                                    int i9 = zj0Var2.a;
                                                                    if (i9 != 0) {
                                                                        l0b.c("BILLING_".concat(wj0.i(i9)));
                                                                        return;
                                                                    }
                                                                    if (list2 != null) {
                                                                        for (int i10 = 0; i10 < list2.size(); i10++) {
                                                                            zt8 zt8Var2 = (zt8) list2.get(i10);
                                                                            int i11 = 0;
                                                                            while (true) {
                                                                                if (i11 < arrayList722.size()) {
                                                                                    if (((byc) arrayList722.get(i11)).store_product.equals(zt8Var2.c)) {
                                                                                        bycVar2 = (byc) arrayList722.get(i11);
                                                                                    } else {
                                                                                        i11++;
                                                                                    }
                                                                                } else {
                                                                                    bycVar2 = null;
                                                                                }
                                                                            }
                                                                            if (bycVar2 != null && (a2 = zt8Var2.a()) != null) {
                                                                                bycVar2.currency = a2.c;
                                                                                bycVar2.amount = (long) (Math.pow(10.0d, wj0.h().g(bycVar2.currency)) * (a2.b / 1000000.0d));
                                                                                bycVar2.loadingStorePrice = false;
                                                                            }
                                                                        }
                                                                    }
                                                                    if (l0bVar42.p != null) {
                                                                        for (int i12 = 0; i12 < l0bVar42.p.size(); i12++) {
                                                                            byc bycVar22 = (byc) l0bVar42.p.get(i12);
                                                                            if (bycVar22 != null && bycVar22.loadingStorePrice) {
                                                                                bycVar22.missingStorePrice = true;
                                                                            }
                                                                        }
                                                                    }
                                                                    ws7.f(l0bVar42.a).k(227, new Object[0]);
                                                                    return;
                                                                default:
                                                                    int i13 = zj0Var2.a;
                                                                    if (i13 != 0) {
                                                                        l0b.c("BILLING_".concat(wj0.i(i13)));
                                                                        return;
                                                                    }
                                                                    if (list2 != null) {
                                                                        int i14 = 0;
                                                                        while (i14 < list2.size()) {
                                                                            zt8 zt8Var3 = (zt8) list2.get(i14);
                                                                            int i15 = 0;
                                                                            while (true) {
                                                                                if (i15 < arrayList722.size()) {
                                                                                    if (((jyc) arrayList722.get(i15)).store_product.equals(zt8Var3.c)) {
                                                                                        jycVar2 = (jyc) arrayList722.get(i15);
                                                                                    } else {
                                                                                        i15++;
                                                                                    }
                                                                                } else {
                                                                                    jycVar2 = null;
                                                                                }
                                                                            }
                                                                            if (jycVar2 != null && (a3 = zt8Var3.a()) != null) {
                                                                                jycVar2.currency = a3.c;
                                                                                d = d2;
                                                                                jycVar2.amount = (long) (Math.pow(10.0d, wj0.h().g(jycVar2.currency)) * (a3.b / d2));
                                                                                jycVar2.loadingStorePrice = false;
                                                                            } else {
                                                                                d = d2;
                                                                            }
                                                                            i14++;
                                                                            d2 = d;
                                                                        }
                                                                    }
                                                                    if (l0bVar42.j != null) {
                                                                        for (int i16 = 0; i16 < l0bVar42.j.size(); i16++) {
                                                                            jyc jycVar3 = (jyc) l0bVar42.j.get(i16);
                                                                            if (jycVar3 != null && jycVar3.loadingStorePrice) {
                                                                                jycVar3.missingStorePrice = true;
                                                                            }
                                                                        }
                                                                    }
                                                                    ws7.f(l0bVar42.a).k(225, new Object[0]);
                                                                    return;
                                                            }
                                                        }
                                                    });
                                                    return;
                                                default:
                                                    final l0b l0bVar5 = l0bVar2;
                                                    final ArrayList arrayList82 = arrayList42;
                                                    pm.h3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            ayc aycVar2;
                                                            wt8 a;
                                                            byc bycVar2;
                                                            wt8 a2;
                                                            jyc jycVar2;
                                                            double d;
                                                            wt8 a3;
                                                            byte b3 = r5;
                                                            double d2 = 1000000.0d;
                                                            ArrayList arrayList722 = arrayList82;
                                                            List list2 = list;
                                                            zj0 zj0Var2 = zj0Var;
                                                            l0b l0bVar42 = l0bVar5;
                                                            switch (b3) {
                                                                case 0:
                                                                    int i52 = zj0Var2.a;
                                                                    if (i52 != 0) {
                                                                        l0b.c("BILLING_".concat(wj0.i(i52)));
                                                                        return;
                                                                    }
                                                                    if (list2 != null) {
                                                                        for (int i6 = 0; i6 < list2.size(); i6++) {
                                                                            zt8 zt8Var = (zt8) list2.get(i6);
                                                                            int i7 = 0;
                                                                            while (true) {
                                                                                if (i7 < arrayList722.size()) {
                                                                                    if (((ayc) arrayList722.get(i7)).store_product.equals(zt8Var.c)) {
                                                                                        aycVar2 = (ayc) arrayList722.get(i7);
                                                                                    } else {
                                                                                        i7++;
                                                                                    }
                                                                                } else {
                                                                                    aycVar2 = null;
                                                                                }
                                                                            }
                                                                            if (aycVar2 != null && (a = zt8Var.a()) != null) {
                                                                                aycVar2.currency = a.c;
                                                                                aycVar2.amount = (long) (Math.pow(10.0d, wj0.h().g(aycVar2.currency)) * (a.b / 1000000.0d));
                                                                                aycVar2.loadingStorePrice = false;
                                                                            }
                                                                        }
                                                                    }
                                                                    if (l0bVar42.m != null) {
                                                                        for (int i8 = 0; i8 < l0bVar42.m.size(); i8++) {
                                                                            ayc aycVar22 = (ayc) l0bVar42.m.get(i8);
                                                                            if (aycVar22 != null && aycVar22.loadingStorePrice) {
                                                                                aycVar22.missingStorePrice = true;
                                                                            }
                                                                        }
                                                                    }
                                                                    ws7.f(l0bVar42.a).k(226, new Object[0]);
                                                                    return;
                                                                case 1:
                                                                    int i9 = zj0Var2.a;
                                                                    if (i9 != 0) {
                                                                        l0b.c("BILLING_".concat(wj0.i(i9)));
                                                                        return;
                                                                    }
                                                                    if (list2 != null) {
                                                                        for (int i10 = 0; i10 < list2.size(); i10++) {
                                                                            zt8 zt8Var2 = (zt8) list2.get(i10);
                                                                            int i11 = 0;
                                                                            while (true) {
                                                                                if (i11 < arrayList722.size()) {
                                                                                    if (((byc) arrayList722.get(i11)).store_product.equals(zt8Var2.c)) {
                                                                                        bycVar2 = (byc) arrayList722.get(i11);
                                                                                    } else {
                                                                                        i11++;
                                                                                    }
                                                                                } else {
                                                                                    bycVar2 = null;
                                                                                }
                                                                            }
                                                                            if (bycVar2 != null && (a2 = zt8Var2.a()) != null) {
                                                                                bycVar2.currency = a2.c;
                                                                                bycVar2.amount = (long) (Math.pow(10.0d, wj0.h().g(bycVar2.currency)) * (a2.b / 1000000.0d));
                                                                                bycVar2.loadingStorePrice = false;
                                                                            }
                                                                        }
                                                                    }
                                                                    if (l0bVar42.p != null) {
                                                                        for (int i12 = 0; i12 < l0bVar42.p.size(); i12++) {
                                                                            byc bycVar22 = (byc) l0bVar42.p.get(i12);
                                                                            if (bycVar22 != null && bycVar22.loadingStorePrice) {
                                                                                bycVar22.missingStorePrice = true;
                                                                            }
                                                                        }
                                                                    }
                                                                    ws7.f(l0bVar42.a).k(227, new Object[0]);
                                                                    return;
                                                                default:
                                                                    int i13 = zj0Var2.a;
                                                                    if (i13 != 0) {
                                                                        l0b.c("BILLING_".concat(wj0.i(i13)));
                                                                        return;
                                                                    }
                                                                    if (list2 != null) {
                                                                        int i14 = 0;
                                                                        while (i14 < list2.size()) {
                                                                            zt8 zt8Var3 = (zt8) list2.get(i14);
                                                                            int i15 = 0;
                                                                            while (true) {
                                                                                if (i15 < arrayList722.size()) {
                                                                                    if (((jyc) arrayList722.get(i15)).store_product.equals(zt8Var3.c)) {
                                                                                        jycVar2 = (jyc) arrayList722.get(i15);
                                                                                    } else {
                                                                                        i15++;
                                                                                    }
                                                                                } else {
                                                                                    jycVar2 = null;
                                                                                }
                                                                            }
                                                                            if (jycVar2 != null && (a3 = zt8Var3.a()) != null) {
                                                                                jycVar2.currency = a3.c;
                                                                                d = d2;
                                                                                jycVar2.amount = (long) (Math.pow(10.0d, wj0.h().g(jycVar2.currency)) * (a3.b / d2));
                                                                                jycVar2.loadingStorePrice = false;
                                                                            } else {
                                                                                d = d2;
                                                                            }
                                                                            i14++;
                                                                            d2 = d;
                                                                        }
                                                                    }
                                                                    if (l0bVar42.j != null) {
                                                                        for (int i16 = 0; i16 < l0bVar42.j.size(); i16++) {
                                                                            jyc jycVar3 = (jyc) l0bVar42.j.get(i16);
                                                                            if (jycVar3 != null && jycVar3.loadingStorePrice) {
                                                                                jycVar3.missingStorePrice = true;
                                                                            }
                                                                        }
                                                                    }
                                                                    ws7.f(l0bVar42.a).k(225, new Object[0]);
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
                                    while (i32 < arrayList42.size()) {
                                        ?? obj4 = new Object();
                                        obj4.b = "inapp";
                                        obj4.a = ((ayc) arrayList42.get(i32)).store_product;
                                        arrayList72.add(obj4.a());
                                        i32++;
                                    }
                                    wj0.h().o(arrayList72, new vj0() {
                                        @Override
                                        public final void d(final zj0 zj0Var, final List list) {
                                            switch (r3) {
                                                case 0:
                                                    final l0b l0bVar3 = l0bVar2;
                                                    final ArrayList arrayList622 = arrayList42;
                                                    pm.h3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            ayc aycVar2;
                                                            wt8 a;
                                                            byc bycVar2;
                                                            wt8 a2;
                                                            jyc jycVar2;
                                                            double d;
                                                            wt8 a3;
                                                            byte b3 = r5;
                                                            double d2 = 1000000.0d;
                                                            ArrayList arrayList722 = arrayList622;
                                                            List list2 = list;
                                                            zj0 zj0Var2 = zj0Var;
                                                            l0b l0bVar42 = l0bVar3;
                                                            switch (b3) {
                                                                case 0:
                                                                    int i52 = zj0Var2.a;
                                                                    if (i52 != 0) {
                                                                        l0b.c("BILLING_".concat(wj0.i(i52)));
                                                                        return;
                                                                    }
                                                                    if (list2 != null) {
                                                                        for (int i6 = 0; i6 < list2.size(); i6++) {
                                                                            zt8 zt8Var = (zt8) list2.get(i6);
                                                                            int i7 = 0;
                                                                            while (true) {
                                                                                if (i7 < arrayList722.size()) {
                                                                                    if (((ayc) arrayList722.get(i7)).store_product.equals(zt8Var.c)) {
                                                                                        aycVar2 = (ayc) arrayList722.get(i7);
                                                                                    } else {
                                                                                        i7++;
                                                                                    }
                                                                                } else {
                                                                                    aycVar2 = null;
                                                                                }
                                                                            }
                                                                            if (aycVar2 != null && (a = zt8Var.a()) != null) {
                                                                                aycVar2.currency = a.c;
                                                                                aycVar2.amount = (long) (Math.pow(10.0d, wj0.h().g(aycVar2.currency)) * (a.b / 1000000.0d));
                                                                                aycVar2.loadingStorePrice = false;
                                                                            }
                                                                        }
                                                                    }
                                                                    if (l0bVar42.m != null) {
                                                                        for (int i8 = 0; i8 < l0bVar42.m.size(); i8++) {
                                                                            ayc aycVar22 = (ayc) l0bVar42.m.get(i8);
                                                                            if (aycVar22 != null && aycVar22.loadingStorePrice) {
                                                                                aycVar22.missingStorePrice = true;
                                                                            }
                                                                        }
                                                                    }
                                                                    ws7.f(l0bVar42.a).k(226, new Object[0]);
                                                                    return;
                                                                case 1:
                                                                    int i9 = zj0Var2.a;
                                                                    if (i9 != 0) {
                                                                        l0b.c("BILLING_".concat(wj0.i(i9)));
                                                                        return;
                                                                    }
                                                                    if (list2 != null) {
                                                                        for (int i10 = 0; i10 < list2.size(); i10++) {
                                                                            zt8 zt8Var2 = (zt8) list2.get(i10);
                                                                            int i11 = 0;
                                                                            while (true) {
                                                                                if (i11 < arrayList722.size()) {
                                                                                    if (((byc) arrayList722.get(i11)).store_product.equals(zt8Var2.c)) {
                                                                                        bycVar2 = (byc) arrayList722.get(i11);
                                                                                    } else {
                                                                                        i11++;
                                                                                    }
                                                                                } else {
                                                                                    bycVar2 = null;
                                                                                }
                                                                            }
                                                                            if (bycVar2 != null && (a2 = zt8Var2.a()) != null) {
                                                                                bycVar2.currency = a2.c;
                                                                                bycVar2.amount = (long) (Math.pow(10.0d, wj0.h().g(bycVar2.currency)) * (a2.b / 1000000.0d));
                                                                                bycVar2.loadingStorePrice = false;
                                                                            }
                                                                        }
                                                                    }
                                                                    if (l0bVar42.p != null) {
                                                                        for (int i12 = 0; i12 < l0bVar42.p.size(); i12++) {
                                                                            byc bycVar22 = (byc) l0bVar42.p.get(i12);
                                                                            if (bycVar22 != null && bycVar22.loadingStorePrice) {
                                                                                bycVar22.missingStorePrice = true;
                                                                            }
                                                                        }
                                                                    }
                                                                    ws7.f(l0bVar42.a).k(227, new Object[0]);
                                                                    return;
                                                                default:
                                                                    int i13 = zj0Var2.a;
                                                                    if (i13 != 0) {
                                                                        l0b.c("BILLING_".concat(wj0.i(i13)));
                                                                        return;
                                                                    }
                                                                    if (list2 != null) {
                                                                        int i14 = 0;
                                                                        while (i14 < list2.size()) {
                                                                            zt8 zt8Var3 = (zt8) list2.get(i14);
                                                                            int i15 = 0;
                                                                            while (true) {
                                                                                if (i15 < arrayList722.size()) {
                                                                                    if (((jyc) arrayList722.get(i15)).store_product.equals(zt8Var3.c)) {
                                                                                        jycVar2 = (jyc) arrayList722.get(i15);
                                                                                    } else {
                                                                                        i15++;
                                                                                    }
                                                                                } else {
                                                                                    jycVar2 = null;
                                                                                }
                                                                            }
                                                                            if (jycVar2 != null && (a3 = zt8Var3.a()) != null) {
                                                                                jycVar2.currency = a3.c;
                                                                                d = d2;
                                                                                jycVar2.amount = (long) (Math.pow(10.0d, wj0.h().g(jycVar2.currency)) * (a3.b / d2));
                                                                                jycVar2.loadingStorePrice = false;
                                                                            } else {
                                                                                d = d2;
                                                                            }
                                                                            i14++;
                                                                            d2 = d;
                                                                        }
                                                                    }
                                                                    if (l0bVar42.j != null) {
                                                                        for (int i16 = 0; i16 < l0bVar42.j.size(); i16++) {
                                                                            jyc jycVar3 = (jyc) l0bVar42.j.get(i16);
                                                                            if (jycVar3 != null && jycVar3.loadingStorePrice) {
                                                                                jycVar3.missingStorePrice = true;
                                                                            }
                                                                        }
                                                                    }
                                                                    ws7.f(l0bVar42.a).k(225, new Object[0]);
                                                                    return;
                                                            }
                                                        }
                                                    });
                                                    return;
                                                case 1:
                                                    final l0b l0bVar4 = l0bVar2;
                                                    final ArrayList arrayList722 = arrayList42;
                                                    pm.h3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            ayc aycVar2;
                                                            wt8 a;
                                                            byc bycVar2;
                                                            wt8 a2;
                                                            jyc jycVar2;
                                                            double d;
                                                            wt8 a3;
                                                            byte b3 = r5;
                                                            double d2 = 1000000.0d;
                                                            ArrayList arrayList7222 = arrayList722;
                                                            List list2 = list;
                                                            zj0 zj0Var2 = zj0Var;
                                                            l0b l0bVar42 = l0bVar4;
                                                            switch (b3) {
                                                                case 0:
                                                                    int i52 = zj0Var2.a;
                                                                    if (i52 != 0) {
                                                                        l0b.c("BILLING_".concat(wj0.i(i52)));
                                                                        return;
                                                                    }
                                                                    if (list2 != null) {
                                                                        for (int i6 = 0; i6 < list2.size(); i6++) {
                                                                            zt8 zt8Var = (zt8) list2.get(i6);
                                                                            int i7 = 0;
                                                                            while (true) {
                                                                                if (i7 < arrayList7222.size()) {
                                                                                    if (((ayc) arrayList7222.get(i7)).store_product.equals(zt8Var.c)) {
                                                                                        aycVar2 = (ayc) arrayList7222.get(i7);
                                                                                    } else {
                                                                                        i7++;
                                                                                    }
                                                                                } else {
                                                                                    aycVar2 = null;
                                                                                }
                                                                            }
                                                                            if (aycVar2 != null && (a = zt8Var.a()) != null) {
                                                                                aycVar2.currency = a.c;
                                                                                aycVar2.amount = (long) (Math.pow(10.0d, wj0.h().g(aycVar2.currency)) * (a.b / 1000000.0d));
                                                                                aycVar2.loadingStorePrice = false;
                                                                            }
                                                                        }
                                                                    }
                                                                    if (l0bVar42.m != null) {
                                                                        for (int i8 = 0; i8 < l0bVar42.m.size(); i8++) {
                                                                            ayc aycVar22 = (ayc) l0bVar42.m.get(i8);
                                                                            if (aycVar22 != null && aycVar22.loadingStorePrice) {
                                                                                aycVar22.missingStorePrice = true;
                                                                            }
                                                                        }
                                                                    }
                                                                    ws7.f(l0bVar42.a).k(226, new Object[0]);
                                                                    return;
                                                                case 1:
                                                                    int i9 = zj0Var2.a;
                                                                    if (i9 != 0) {
                                                                        l0b.c("BILLING_".concat(wj0.i(i9)));
                                                                        return;
                                                                    }
                                                                    if (list2 != null) {
                                                                        for (int i10 = 0; i10 < list2.size(); i10++) {
                                                                            zt8 zt8Var2 = (zt8) list2.get(i10);
                                                                            int i11 = 0;
                                                                            while (true) {
                                                                                if (i11 < arrayList7222.size()) {
                                                                                    if (((byc) arrayList7222.get(i11)).store_product.equals(zt8Var2.c)) {
                                                                                        bycVar2 = (byc) arrayList7222.get(i11);
                                                                                    } else {
                                                                                        i11++;
                                                                                    }
                                                                                } else {
                                                                                    bycVar2 = null;
                                                                                }
                                                                            }
                                                                            if (bycVar2 != null && (a2 = zt8Var2.a()) != null) {
                                                                                bycVar2.currency = a2.c;
                                                                                bycVar2.amount = (long) (Math.pow(10.0d, wj0.h().g(bycVar2.currency)) * (a2.b / 1000000.0d));
                                                                                bycVar2.loadingStorePrice = false;
                                                                            }
                                                                        }
                                                                    }
                                                                    if (l0bVar42.p != null) {
                                                                        for (int i12 = 0; i12 < l0bVar42.p.size(); i12++) {
                                                                            byc bycVar22 = (byc) l0bVar42.p.get(i12);
                                                                            if (bycVar22 != null && bycVar22.loadingStorePrice) {
                                                                                bycVar22.missingStorePrice = true;
                                                                            }
                                                                        }
                                                                    }
                                                                    ws7.f(l0bVar42.a).k(227, new Object[0]);
                                                                    return;
                                                                default:
                                                                    int i13 = zj0Var2.a;
                                                                    if (i13 != 0) {
                                                                        l0b.c("BILLING_".concat(wj0.i(i13)));
                                                                        return;
                                                                    }
                                                                    if (list2 != null) {
                                                                        int i14 = 0;
                                                                        while (i14 < list2.size()) {
                                                                            zt8 zt8Var3 = (zt8) list2.get(i14);
                                                                            int i15 = 0;
                                                                            while (true) {
                                                                                if (i15 < arrayList7222.size()) {
                                                                                    if (((jyc) arrayList7222.get(i15)).store_product.equals(zt8Var3.c)) {
                                                                                        jycVar2 = (jyc) arrayList7222.get(i15);
                                                                                    } else {
                                                                                        i15++;
                                                                                    }
                                                                                } else {
                                                                                    jycVar2 = null;
                                                                                }
                                                                            }
                                                                            if (jycVar2 != null && (a3 = zt8Var3.a()) != null) {
                                                                                jycVar2.currency = a3.c;
                                                                                d = d2;
                                                                                jycVar2.amount = (long) (Math.pow(10.0d, wj0.h().g(jycVar2.currency)) * (a3.b / d2));
                                                                                jycVar2.loadingStorePrice = false;
                                                                            } else {
                                                                                d = d2;
                                                                            }
                                                                            i14++;
                                                                            d2 = d;
                                                                        }
                                                                    }
                                                                    if (l0bVar42.j != null) {
                                                                        for (int i16 = 0; i16 < l0bVar42.j.size(); i16++) {
                                                                            jyc jycVar3 = (jyc) l0bVar42.j.get(i16);
                                                                            if (jycVar3 != null && jycVar3.loadingStorePrice) {
                                                                                jycVar3.missingStorePrice = true;
                                                                            }
                                                                        }
                                                                    }
                                                                    ws7.f(l0bVar42.a).k(225, new Object[0]);
                                                                    return;
                                                            }
                                                        }
                                                    });
                                                    return;
                                                default:
                                                    final l0b l0bVar5 = l0bVar2;
                                                    final ArrayList arrayList82 = arrayList42;
                                                    pm.h3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            ayc aycVar2;
                                                            wt8 a;
                                                            byc bycVar2;
                                                            wt8 a2;
                                                            jyc jycVar2;
                                                            double d;
                                                            wt8 a3;
                                                            byte b3 = r5;
                                                            double d2 = 1000000.0d;
                                                            ArrayList arrayList7222 = arrayList82;
                                                            List list2 = list;
                                                            zj0 zj0Var2 = zj0Var;
                                                            l0b l0bVar42 = l0bVar5;
                                                            switch (b3) {
                                                                case 0:
                                                                    int i52 = zj0Var2.a;
                                                                    if (i52 != 0) {
                                                                        l0b.c("BILLING_".concat(wj0.i(i52)));
                                                                        return;
                                                                    }
                                                                    if (list2 != null) {
                                                                        for (int i6 = 0; i6 < list2.size(); i6++) {
                                                                            zt8 zt8Var = (zt8) list2.get(i6);
                                                                            int i7 = 0;
                                                                            while (true) {
                                                                                if (i7 < arrayList7222.size()) {
                                                                                    if (((ayc) arrayList7222.get(i7)).store_product.equals(zt8Var.c)) {
                                                                                        aycVar2 = (ayc) arrayList7222.get(i7);
                                                                                    } else {
                                                                                        i7++;
                                                                                    }
                                                                                } else {
                                                                                    aycVar2 = null;
                                                                                }
                                                                            }
                                                                            if (aycVar2 != null && (a = zt8Var.a()) != null) {
                                                                                aycVar2.currency = a.c;
                                                                                aycVar2.amount = (long) (Math.pow(10.0d, wj0.h().g(aycVar2.currency)) * (a.b / 1000000.0d));
                                                                                aycVar2.loadingStorePrice = false;
                                                                            }
                                                                        }
                                                                    }
                                                                    if (l0bVar42.m != null) {
                                                                        for (int i8 = 0; i8 < l0bVar42.m.size(); i8++) {
                                                                            ayc aycVar22 = (ayc) l0bVar42.m.get(i8);
                                                                            if (aycVar22 != null && aycVar22.loadingStorePrice) {
                                                                                aycVar22.missingStorePrice = true;
                                                                            }
                                                                        }
                                                                    }
                                                                    ws7.f(l0bVar42.a).k(226, new Object[0]);
                                                                    return;
                                                                case 1:
                                                                    int i9 = zj0Var2.a;
                                                                    if (i9 != 0) {
                                                                        l0b.c("BILLING_".concat(wj0.i(i9)));
                                                                        return;
                                                                    }
                                                                    if (list2 != null) {
                                                                        for (int i10 = 0; i10 < list2.size(); i10++) {
                                                                            zt8 zt8Var2 = (zt8) list2.get(i10);
                                                                            int i11 = 0;
                                                                            while (true) {
                                                                                if (i11 < arrayList7222.size()) {
                                                                                    if (((byc) arrayList7222.get(i11)).store_product.equals(zt8Var2.c)) {
                                                                                        bycVar2 = (byc) arrayList7222.get(i11);
                                                                                    } else {
                                                                                        i11++;
                                                                                    }
                                                                                } else {
                                                                                    bycVar2 = null;
                                                                                }
                                                                            }
                                                                            if (bycVar2 != null && (a2 = zt8Var2.a()) != null) {
                                                                                bycVar2.currency = a2.c;
                                                                                bycVar2.amount = (long) (Math.pow(10.0d, wj0.h().g(bycVar2.currency)) * (a2.b / 1000000.0d));
                                                                                bycVar2.loadingStorePrice = false;
                                                                            }
                                                                        }
                                                                    }
                                                                    if (l0bVar42.p != null) {
                                                                        for (int i12 = 0; i12 < l0bVar42.p.size(); i12++) {
                                                                            byc bycVar22 = (byc) l0bVar42.p.get(i12);
                                                                            if (bycVar22 != null && bycVar22.loadingStorePrice) {
                                                                                bycVar22.missingStorePrice = true;
                                                                            }
                                                                        }
                                                                    }
                                                                    ws7.f(l0bVar42.a).k(227, new Object[0]);
                                                                    return;
                                                                default:
                                                                    int i13 = zj0Var2.a;
                                                                    if (i13 != 0) {
                                                                        l0b.c("BILLING_".concat(wj0.i(i13)));
                                                                        return;
                                                                    }
                                                                    if (list2 != null) {
                                                                        int i14 = 0;
                                                                        while (i14 < list2.size()) {
                                                                            zt8 zt8Var3 = (zt8) list2.get(i14);
                                                                            int i15 = 0;
                                                                            while (true) {
                                                                                if (i15 < arrayList7222.size()) {
                                                                                    if (((jyc) arrayList7222.get(i15)).store_product.equals(zt8Var3.c)) {
                                                                                        jycVar2 = (jyc) arrayList7222.get(i15);
                                                                                    } else {
                                                                                        i15++;
                                                                                    }
                                                                                } else {
                                                                                    jycVar2 = null;
                                                                                }
                                                                            }
                                                                            if (jycVar2 != null && (a3 = zt8Var3.a()) != null) {
                                                                                jycVar2.currency = a3.c;
                                                                                d = d2;
                                                                                jycVar2.amount = (long) (Math.pow(10.0d, wj0.h().g(jycVar2.currency)) * (a3.b / d2));
                                                                                jycVar2.loadingStorePrice = false;
                                                                            } else {
                                                                                d = d2;
                                                                            }
                                                                            i14++;
                                                                            d2 = d;
                                                                        }
                                                                    }
                                                                    if (l0bVar42.j != null) {
                                                                        for (int i16 = 0; i16 < l0bVar42.j.size(); i16++) {
                                                                            jyc jycVar3 = (jyc) l0bVar42.j.get(i16);
                                                                            if (jycVar3 != null && jycVar3.loadingStorePrice) {
                                                                                jycVar3.missingStorePrice = true;
                                                                            }
                                                                        }
                                                                    }
                                                                    ws7.f(l0bVar42.a).k(225, new Object[0]);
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
                    if (!wj0.h().j()) {
                        wj0.h().i.add(runnable3);
                        return;
                    } else {
                        runnable3.run();
                        return;
                    }
                }
                return;
        }
    }
}
