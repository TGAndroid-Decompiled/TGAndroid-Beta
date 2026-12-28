package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
public final class kva extends hm9 implements kx4 {
    public Object b;
    public Iterator c;
    public int d;
    public int e;
    public byte f;
    public Object h;
    public final Iterator n;

    public kva(Iterator it, uy2 uy2Var) {
        super(2, uy2Var);
        this.n = it;
    }

    @Override
    public final uy2 create(Object obj, uy2 uy2Var) {
        kva kvaVar = new kva(this.n, uy2Var);
        kvaVar.h = obj;
        return kvaVar;
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        return ((kva) create((mga) obj, (uy2) obj2)).invokeSuspend(j4f.a);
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
        ru9 ru9Var;
        Object[] array;
        mga mgaVar = (mga) this.h;
        byte b2 = this.f;
        boolean z = true;
        qz2 qz2Var = qz2.a;
        if (b2 != 0) {
            if (b2 != 1) {
                if (b2 != 2) {
                    if (b2 != 3) {
                        if (b2 != 4) {
                            if (b2 == 5) {
                                ru9 ru9Var2 = (ru9) this.b;
                            } else {
                                vce.b("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                        } else {
                            i4 = this.e;
                            i5 = this.d;
                            ru9Var = (ru9) this.b;
                            gwh.b(obj);
                            ru9Var.g();
                        }
                    } else {
                        i4 = this.e;
                        int i6 = this.d;
                        Iterator it2 = this.c;
                        ru9 ru9Var3 = (ru9) this.b;
                        gwh.b(obj);
                        ru9Var3.g();
                        while (true) {
                            int i7 = ru9Var3.b;
                            Object[] objArr = ru9Var3.a;
                            if (it2.hasNext()) {
                                Object next = it2.next();
                                boolean z2 = z;
                                if (ru9Var3.c() != i7) {
                                    int i8 = ru9Var3.c;
                                    int i9 = ru9Var3.d;
                                    objArr[(i8 + i9) % i7] = next;
                                    ru9Var3.d = i9 + 1;
                                    if (ru9Var3.c() == i7) {
                                        if (ru9Var3.d < 20) {
                                            int i10 = i7 + (i7 >> 1) + 1;
                                            if (i10 > 20) {
                                                i10 = 20;
                                            }
                                            if (ru9Var3.c == 0) {
                                                array = Arrays.copyOf(objArr, i10);
                                            } else {
                                                array = ru9Var3.toArray(new Object[i10]);
                                            }
                                            ru9Var3 = new ru9(ru9Var3.d, array);
                                        } else {
                                            ArrayList arrayList2 = new ArrayList(ru9Var3);
                                            this.h = mgaVar;
                                            this.b = ru9Var3;
                                            this.c = it2;
                                            this.d = i6;
                                            this.e = i4;
                                            this.f = (byte) 3;
                                            mgaVar.c(arrayList2, this);
                                            return qz2Var;
                                        }
                                    }
                                    z = z2;
                                } else {
                                    vce.b("ring buffer is full");
                                    return null;
                                }
                            } else {
                                i5 = i6;
                                ru9Var = ru9Var3;
                                break;
                            }
                        }
                    }
                    if (ru9Var.d > 20) {
                        ArrayList arrayList3 = new ArrayList(ru9Var);
                        this.h = mgaVar;
                        this.b = ru9Var;
                        this.c = null;
                        this.d = i5;
                        this.e = i4;
                        this.f = (byte) 4;
                        mgaVar.c(arrayList3, this);
                        return qz2Var;
                    }
                    if (!ru9Var.isEmpty()) {
                        this.h = null;
                        this.b = null;
                        this.c = null;
                        this.d = i5;
                        this.e = i4;
                        this.f = (byte) 5;
                        mgaVar.c(ru9Var, this);
                        return qz2Var;
                    }
                    return j4f.a;
                }
                ArrayList arrayList4 = (ArrayList) this.b;
                gwh.b(obj);
                return j4f.a;
            }
            b = 1;
            i = this.e;
            int i11 = this.d;
            Iterator it3 = this.c;
            ArrayList arrayList5 = (ArrayList) this.b;
            gwh.b(obj);
            arrayList = new ArrayList(20);
            it = it3;
            i3 = i11;
            i2 = i;
        } else {
            b = 1;
            gwh.b(obj);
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
                    this.h = mgaVar;
                    this.b = arrayList;
                    this.c = it;
                    this.d = i3;
                    this.e = i2;
                    this.f = b;
                    mgaVar.c(arrayList, this);
                    return qz2Var;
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
            mgaVar.c(arrayList, this);
            return qz2Var;
        }
        return j4f.a;
    }
}
