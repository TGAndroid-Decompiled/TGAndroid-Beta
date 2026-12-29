package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
public final class fxa extends ao9 implements lx4 {
    public Object b;
    public Iterator c;
    public int d;
    public int e;
    public byte f;
    public Object h;
    public final Iterator n;

    public fxa(Iterator it, wy2 wy2Var) {
        super(2, wy2Var);
        this.n = it;
    }

    @Override
    public final wy2 create(Object obj, wy2 wy2Var) {
        fxa fxaVar = new fxa(this.n, wy2Var);
        fxaVar.h = obj;
        return fxaVar;
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        return ((fxa) create((gia) obj, (wy2) obj2)).invokeSuspend(a8f.a);
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        byte b;
        int i;
        int i2;
        ArrayList arrayList;
        Iterator it;
        int i3;
        int i4;
        int i5;
        lw9 lw9Var;
        Object[] array;
        gia giaVar = (gia) this.h;
        byte b2 = this.f;
        boolean z = true;
        sz2 sz2Var = sz2.a;
        if (b2 != 0) {
            if (b2 != 1) {
                if (b2 != 2) {
                    if (b2 != 3) {
                        if (b2 != 4) {
                            if (b2 == 5) {
                                lw9 lw9Var2 = (lw9) this.b;
                            } else {
                                rfe.b("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                        } else {
                            i4 = this.e;
                            i5 = this.d;
                            lw9Var = (lw9) this.b;
                            wzh.b(obj);
                            lw9Var.g();
                        }
                    } else {
                        i4 = this.e;
                        int i6 = this.d;
                        Iterator it2 = this.c;
                        lw9 lw9Var3 = (lw9) this.b;
                        wzh.b(obj);
                        lw9Var3.g();
                        while (true) {
                            int i7 = lw9Var3.b;
                            Object[] objArr = lw9Var3.a;
                            if (it2.hasNext()) {
                                Object next = it2.next();
                                boolean z2 = z;
                                if (lw9Var3.c() != i7) {
                                    int i8 = lw9Var3.c;
                                    int i9 = lw9Var3.d;
                                    objArr[(i8 + i9) % i7] = next;
                                    lw9Var3.d = i9 + 1;
                                    if (lw9Var3.c() == i7) {
                                        if (lw9Var3.d < 20) {
                                            int i10 = i7 + (i7 >> 1) + 1;
                                            if (i10 > 20) {
                                                i10 = 20;
                                            }
                                            if (lw9Var3.c == 0) {
                                                array = Arrays.copyOf(objArr, i10);
                                            } else {
                                                array = lw9Var3.toArray(new Object[i10]);
                                            }
                                            lw9Var3 = new lw9(lw9Var3.d, array);
                                        } else {
                                            ArrayList arrayList2 = new ArrayList(lw9Var3);
                                            this.h = giaVar;
                                            this.b = lw9Var3;
                                            this.c = it2;
                                            this.d = i6;
                                            this.e = i4;
                                            this.f = (byte) 3;
                                            giaVar.c(arrayList2, this);
                                            return sz2Var;
                                        }
                                    }
                                    z = z2;
                                } else {
                                    rfe.b("ring buffer is full");
                                    return null;
                                }
                            } else {
                                i5 = i6;
                                lw9Var = lw9Var3;
                                break;
                            }
                        }
                    }
                    if (lw9Var.d > 20) {
                        ArrayList arrayList3 = new ArrayList(lw9Var);
                        this.h = giaVar;
                        this.b = lw9Var;
                        this.c = null;
                        this.d = i5;
                        this.e = i4;
                        this.f = (byte) 4;
                        giaVar.c(arrayList3, this);
                        return sz2Var;
                    }
                    if (!lw9Var.isEmpty()) {
                        this.h = null;
                        this.b = null;
                        this.c = null;
                        this.d = i5;
                        this.e = i4;
                        this.f = (byte) 5;
                        giaVar.c(lw9Var, this);
                        return sz2Var;
                    }
                    return a8f.a;
                }
                ArrayList arrayList4 = (ArrayList) this.b;
                wzh.b(obj);
                return a8f.a;
            }
            b = 1;
            i = this.e;
            int i11 = this.d;
            Iterator it3 = this.c;
            ArrayList arrayList5 = (ArrayList) this.b;
            wzh.b(obj);
            arrayList = new ArrayList(20);
            it = it3;
            i3 = i11;
            i2 = i;
        } else {
            b = 1;
            wzh.b(obj);
            i = 0;
            i2 = 0;
            arrayList = new ArrayList(20);
            it = this.n;
            i3 = 20;
        }
        while (it.hasNext()) {
            Object next2 = it.next();
            if (i > 0) {
                i--;
            } else {
                arrayList.add(next2);
                if (arrayList.size() == 20) {
                    this.h = giaVar;
                    this.b = arrayList;
                    this.c = it;
                    this.d = i3;
                    this.e = i2;
                    this.f = b;
                    giaVar.c(arrayList, this);
                    return sz2Var;
                }
            }
        }
        if (!arrayList.isEmpty()) {
            this.h = null;
            this.b = null;
            this.c = null;
            this.d = i3;
            this.e = i2;
            this.f = (byte) 2;
            giaVar.c(arrayList, this);
            return sz2Var;
        }
        return a8f.a;
    }
}
