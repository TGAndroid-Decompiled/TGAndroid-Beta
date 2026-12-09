package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
public final class sva extends bm9 implements tv4 {
    public Object b;
    public Iterator c;
    public int d;
    public int e;
    public byte f;
    public Object h;
    public final Iterator n;

    public sva(Iterator it, gz2 gz2Var) {
        super(2, gz2Var);
        this.n = it;
    }

    @Override
    public final gz2 create(Object obj, gz2 gz2Var) {
        sva svaVar = new sva(this.n, gz2Var);
        svaVar.h = obj;
        return svaVar;
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        return ((sva) create((gga) obj, (gz2) obj2)).invokeSuspend(whc.a);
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
        qu9 qu9Var;
        Object[] array;
        gga ggaVar = (gga) this.h;
        byte b2 = this.f;
        boolean z = true;
        c03 c03Var = c03.a;
        if (b2 != 0) {
            if (b2 != 1) {
                if (b2 != 2) {
                    if (b2 != 3) {
                        if (b2 != 4) {
                            if (b2 == 5) {
                                qu9 qu9Var2 = (qu9) this.b;
                            } else {
                                bqb.d("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                        } else {
                            i4 = this.e;
                            i5 = this.d;
                            qu9Var = (qu9) this.b;
                            f7f.b(obj);
                            qu9Var.i();
                        }
                    } else {
                        i4 = this.e;
                        int i6 = this.d;
                        Iterator it2 = this.c;
                        qu9 qu9Var3 = (qu9) this.b;
                        f7f.b(obj);
                        qu9Var3.i();
                        while (true) {
                            int i7 = qu9Var3.b;
                            Object[] objArr = qu9Var3.a;
                            if (it2.hasNext()) {
                                Object next = it2.next();
                                boolean z2 = z;
                                if (qu9Var3.h() != i7) {
                                    int i8 = qu9Var3.c;
                                    int i9 = qu9Var3.d;
                                    objArr[(i8 + i9) % i7] = next;
                                    qu9Var3.d = i9 + 1;
                                    if (qu9Var3.h() == i7) {
                                        if (qu9Var3.d < 20) {
                                            int i10 = i7 + (i7 >> 1) + 1;
                                            if (i10 > 20) {
                                                i10 = 20;
                                            }
                                            if (qu9Var3.c == 0) {
                                                array = Arrays.copyOf(objArr, i10);
                                            } else {
                                                array = qu9Var3.toArray(new Object[i10]);
                                            }
                                            qu9Var3 = new qu9(qu9Var3.d, array);
                                        } else {
                                            ArrayList arrayList2 = new ArrayList(qu9Var3);
                                            this.h = ggaVar;
                                            this.b = qu9Var3;
                                            this.c = it2;
                                            this.d = i6;
                                            this.e = i4;
                                            this.f = (byte) 3;
                                            ggaVar.c(arrayList2, this);
                                            return c03Var;
                                        }
                                    }
                                    z = z2;
                                } else {
                                    bqb.d("ring buffer is full");
                                    return null;
                                }
                            } else {
                                i5 = i6;
                                qu9Var = qu9Var3;
                                break;
                            }
                        }
                    }
                    if (qu9Var.d > 20) {
                        ArrayList arrayList3 = new ArrayList(qu9Var);
                        this.h = ggaVar;
                        this.b = qu9Var;
                        this.c = null;
                        this.d = i5;
                        this.e = i4;
                        this.f = (byte) 4;
                        ggaVar.c(arrayList3, this);
                        return c03Var;
                    }
                    if (!qu9Var.isEmpty()) {
                        this.h = null;
                        this.b = null;
                        this.c = null;
                        this.d = i5;
                        this.e = i4;
                        this.f = (byte) 5;
                        ggaVar.c(qu9Var, this);
                        return c03Var;
                    }
                    return whc.a;
                }
                ArrayList arrayList4 = (ArrayList) this.b;
                f7f.b(obj);
                return whc.a;
            }
            b = 1;
            i = this.e;
            int i11 = this.d;
            Iterator it3 = this.c;
            ArrayList arrayList5 = (ArrayList) this.b;
            f7f.b(obj);
            arrayList = new ArrayList(20);
            it = it3;
            i3 = i11;
            i2 = i;
        } else {
            b = 1;
            f7f.b(obj);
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
                    this.h = ggaVar;
                    this.b = arrayList;
                    this.c = it;
                    this.d = i3;
                    this.e = i2;
                    this.f = b;
                    ggaVar.c(arrayList, this);
                    return c03Var;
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
            ggaVar.c(arrayList, this);
            return c03Var;
        }
        return whc.a;
    }
}
