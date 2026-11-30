package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
public final class dra extends wh9 implements kt4 {
    public Object b;
    public Iterator c;
    public int d;
    public int e;
    public byte f;
    public Object h;
    public final Iterator n;

    public dra(Iterator it, kx2 kx2Var) {
        super(2, kx2Var);
        this.n = it;
    }

    @Override
    public final kx2 create(Object obj, kx2 kx2Var) {
        dra draVar = new dra(this.n, kx2Var);
        draVar.h = obj;
        return draVar;
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        return ((dra) create((zba) obj, (kx2) obj2)).invokeSuspend(edc.a);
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
        kq9 kq9Var;
        Object[] array;
        zba zbaVar = (zba) this.h;
        byte b2 = this.f;
        boolean z = true;
        gy2 gy2Var = gy2.a;
        if (b2 != 0) {
            if (b2 != 1) {
                if (b2 != 2) {
                    if (b2 != 3) {
                        if (b2 != 4) {
                            if (b2 == 5) {
                                kq9 kq9Var2 = (kq9) this.b;
                            } else {
                                llb.g("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                        } else {
                            i4 = this.e;
                            i5 = this.d;
                            kq9Var = (kq9) this.b;
                            e2f.b(obj);
                            kq9Var.i();
                        }
                    } else {
                        i4 = this.e;
                        int i6 = this.d;
                        Iterator it2 = this.c;
                        kq9 kq9Var3 = (kq9) this.b;
                        e2f.b(obj);
                        kq9Var3.i();
                        while (true) {
                            int i7 = kq9Var3.b;
                            Object[] objArr = kq9Var3.a;
                            if (it2.hasNext()) {
                                Object next = it2.next();
                                boolean z2 = z;
                                if (kq9Var3.h() != i7) {
                                    int i8 = kq9Var3.c;
                                    int i9 = kq9Var3.d;
                                    objArr[(i8 + i9) % i7] = next;
                                    kq9Var3.d = i9 + 1;
                                    if (kq9Var3.h() == i7) {
                                        if (kq9Var3.d < 20) {
                                            int i10 = i7 + (i7 >> 1) + 1;
                                            if (i10 > 20) {
                                                i10 = 20;
                                            }
                                            if (kq9Var3.c == 0) {
                                                array = Arrays.copyOf(objArr, i10);
                                            } else {
                                                array = kq9Var3.toArray(new Object[i10]);
                                            }
                                            kq9Var3 = new kq9(kq9Var3.d, array);
                                        } else {
                                            ArrayList arrayList2 = new ArrayList(kq9Var3);
                                            this.h = zbaVar;
                                            this.b = kq9Var3;
                                            this.c = it2;
                                            this.d = i6;
                                            this.e = i4;
                                            this.f = (byte) 3;
                                            zbaVar.c(arrayList2, this);
                                            return gy2Var;
                                        }
                                    }
                                    z = z2;
                                } else {
                                    llb.g("ring buffer is full");
                                    return null;
                                }
                            } else {
                                i5 = i6;
                                kq9Var = kq9Var3;
                                break;
                            }
                        }
                    }
                    if (kq9Var.d > 20) {
                        ArrayList arrayList3 = new ArrayList(kq9Var);
                        this.h = zbaVar;
                        this.b = kq9Var;
                        this.c = null;
                        this.d = i5;
                        this.e = i4;
                        this.f = (byte) 4;
                        zbaVar.c(arrayList3, this);
                        return gy2Var;
                    }
                    if (!kq9Var.isEmpty()) {
                        this.h = null;
                        this.b = null;
                        this.c = null;
                        this.d = i5;
                        this.e = i4;
                        this.f = (byte) 5;
                        zbaVar.c(kq9Var, this);
                        return gy2Var;
                    }
                    return edc.a;
                }
                ArrayList arrayList4 = (ArrayList) this.b;
                e2f.b(obj);
                return edc.a;
            }
            b = 1;
            i = this.e;
            int i11 = this.d;
            Iterator it3 = this.c;
            ArrayList arrayList5 = (ArrayList) this.b;
            e2f.b(obj);
            arrayList = new ArrayList(20);
            it = it3;
            i3 = i11;
            i2 = i;
        } else {
            b = 1;
            e2f.b(obj);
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
                    this.h = zbaVar;
                    this.b = arrayList;
                    this.c = it;
                    this.d = i3;
                    this.e = i2;
                    this.f = b;
                    zbaVar.c(arrayList, this);
                    return gy2Var;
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
            zbaVar.c(arrayList, this);
            return gy2Var;
        }
        return edc.a;
    }
}
