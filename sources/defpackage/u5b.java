package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
public final class u5b extends su9 implements o15 {
    public Object b;
    public Iterator c;
    public int d;
    public int e;
    public byte f;
    public Object h;
    public final Iterator n;

    public u5b(Iterator it, v13 v13Var) {
        super(2, v13Var);
        this.n = it;
    }

    @Override
    public final v13 create(Object obj, v13 v13Var) {
        u5b u5bVar = new u5b(this.n, v13Var);
        u5bVar.h = obj;
        return u5bVar;
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        return ((u5b) create((xpa) obj, (v13) obj2)).invokeSuspend(etc.a);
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
        f3a f3aVar;
        Object[] array;
        xpa xpaVar = (xpa) this.h;
        byte b2 = this.f;
        boolean z = true;
        r23 r23Var = r23.a;
        if (b2 != 0) {
            if (b2 != 1) {
                if (b2 != 2) {
                    if (b2 != 3) {
                        if (b2 != 4) {
                            if (b2 == 5) {
                                f3a f3aVar2 = (f3a) this.b;
                            } else {
                                qac.g("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                        } else {
                            i4 = this.e;
                            i5 = this.d;
                            f3aVar = (f3a) this.b;
                            blf.b(obj);
                            f3aVar.g();
                        }
                    } else {
                        i4 = this.e;
                        int i6 = this.d;
                        Iterator it2 = this.c;
                        f3a f3aVar3 = (f3a) this.b;
                        blf.b(obj);
                        f3aVar3.g();
                        while (true) {
                            int i7 = f3aVar3.b;
                            Object[] objArr = f3aVar3.a;
                            if (it2.hasNext()) {
                                Object next = it2.next();
                                boolean z2 = z;
                                if (f3aVar3.c() != i7) {
                                    int i8 = f3aVar3.c;
                                    int i9 = f3aVar3.d;
                                    objArr[(i8 + i9) % i7] = next;
                                    f3aVar3.d = i9 + 1;
                                    if (f3aVar3.c() == i7) {
                                        if (f3aVar3.d < 20) {
                                            int i10 = i7 + (i7 >> 1) + 1;
                                            if (i10 > 20) {
                                                i10 = 20;
                                            }
                                            if (f3aVar3.c == 0) {
                                                array = Arrays.copyOf(objArr, i10);
                                            } else {
                                                array = f3aVar3.toArray(new Object[i10]);
                                            }
                                            f3aVar3 = new f3a(f3aVar3.d, array);
                                        } else {
                                            ArrayList arrayList2 = new ArrayList(f3aVar3);
                                            this.h = xpaVar;
                                            this.b = f3aVar3;
                                            this.c = it2;
                                            this.d = i6;
                                            this.e = i4;
                                            this.f = (byte) 3;
                                            xpaVar.c(arrayList2, this);
                                            return r23Var;
                                        }
                                    }
                                    z = z2;
                                } else {
                                    qac.g("ring buffer is full");
                                    return null;
                                }
                            } else {
                                i5 = i6;
                                f3aVar = f3aVar3;
                                break;
                            }
                        }
                    }
                    if (f3aVar.d > 20) {
                        ArrayList arrayList3 = new ArrayList(f3aVar);
                        this.h = xpaVar;
                        this.b = f3aVar;
                        this.c = null;
                        this.d = i5;
                        this.e = i4;
                        this.f = (byte) 4;
                        xpaVar.c(arrayList3, this);
                        return r23Var;
                    }
                    if (!f3aVar.isEmpty()) {
                        this.h = null;
                        this.b = null;
                        this.c = null;
                        this.d = i5;
                        this.e = i4;
                        this.f = (byte) 5;
                        xpaVar.c(f3aVar, this);
                        return r23Var;
                    }
                    return etc.a;
                }
                ArrayList arrayList4 = (ArrayList) this.b;
                blf.b(obj);
                return etc.a;
            }
            b = 1;
            i = this.e;
            int i11 = this.d;
            Iterator it3 = this.c;
            ArrayList arrayList5 = (ArrayList) this.b;
            blf.b(obj);
            arrayList = new ArrayList(20);
            it = it3;
            i3 = i11;
            i2 = i;
        } else {
            b = 1;
            blf.b(obj);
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
                    this.h = xpaVar;
                    this.b = arrayList;
                    this.c = it;
                    this.d = i3;
                    this.e = i2;
                    this.f = b;
                    xpaVar.c(arrayList, this);
                    return r23Var;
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
            xpaVar.c(arrayList, this);
            return r23Var;
        }
        return etc.a;
    }
}
