package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
public final class vpa extends pg9 implements ft4 {
    public Object b;
    public Iterator c;
    public int d;
    public int e;
    public byte f;
    public Object h;
    public final Iterator n;

    public vpa(Iterator it, ix2 ix2Var) {
        super(2, ix2Var);
        this.n = it;
    }

    @Override
    public final ix2 create(Object obj, ix2 ix2Var) {
        vpa vpaVar = new vpa(this.n, ix2Var);
        vpaVar.h = obj;
        return vpaVar;
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        return ((vpa) create((taa) obj, (ix2) obj2)).invokeSuspend(xbc.a);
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
        cp9 cp9Var;
        Object[] array;
        taa taaVar = (taa) this.h;
        byte b2 = this.f;
        boolean z = true;
        ey2 ey2Var = ey2.a;
        if (b2 != 0) {
            if (b2 != 1) {
                if (b2 != 2) {
                    if (b2 != 3) {
                        if (b2 != 4) {
                            if (b2 == 5) {
                                cp9 cp9Var2 = (cp9) this.b;
                            } else {
                                wtb.i("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                        } else {
                            i4 = this.e;
                            i5 = this.d;
                            cp9Var = (cp9) this.b;
                            k0f.b(obj);
                            cp9Var.i();
                        }
                    } else {
                        i4 = this.e;
                        int i6 = this.d;
                        Iterator it2 = this.c;
                        cp9 cp9Var3 = (cp9) this.b;
                        k0f.b(obj);
                        cp9Var3.i();
                        while (true) {
                            int i7 = cp9Var3.b;
                            Object[] objArr = cp9Var3.a;
                            if (it2.hasNext()) {
                                Object next = it2.next();
                                boolean z2 = z;
                                if (cp9Var3.h() != i7) {
                                    int i8 = cp9Var3.c;
                                    int i9 = cp9Var3.d;
                                    objArr[(i8 + i9) % i7] = next;
                                    cp9Var3.d = i9 + 1;
                                    if (cp9Var3.h() == i7) {
                                        if (cp9Var3.d < 20) {
                                            int i10 = i7 + (i7 >> 1) + 1;
                                            if (i10 > 20) {
                                                i10 = 20;
                                            }
                                            if (cp9Var3.c == 0) {
                                                array = Arrays.copyOf(objArr, i10);
                                            } else {
                                                array = cp9Var3.toArray(new Object[i10]);
                                            }
                                            cp9Var3 = new cp9(cp9Var3.d, array);
                                        } else {
                                            ArrayList arrayList2 = new ArrayList(cp9Var3);
                                            this.h = taaVar;
                                            this.b = cp9Var3;
                                            this.c = it2;
                                            this.d = i6;
                                            this.e = i4;
                                            this.f = (byte) 3;
                                            taaVar.c(arrayList2, this);
                                            return ey2Var;
                                        }
                                    }
                                    z = z2;
                                } else {
                                    wtb.i("ring buffer is full");
                                    return null;
                                }
                            } else {
                                i5 = i6;
                                cp9Var = cp9Var3;
                                break;
                            }
                        }
                    }
                    if (cp9Var.d > 20) {
                        ArrayList arrayList3 = new ArrayList(cp9Var);
                        this.h = taaVar;
                        this.b = cp9Var;
                        this.c = null;
                        this.d = i5;
                        this.e = i4;
                        this.f = (byte) 4;
                        taaVar.c(arrayList3, this);
                        return ey2Var;
                    }
                    if (!cp9Var.isEmpty()) {
                        this.h = null;
                        this.b = null;
                        this.c = null;
                        this.d = i5;
                        this.e = i4;
                        this.f = (byte) 5;
                        taaVar.c(cp9Var, this);
                        return ey2Var;
                    }
                    return xbc.a;
                }
                ArrayList arrayList4 = (ArrayList) this.b;
                k0f.b(obj);
                return xbc.a;
            }
            b = 1;
            i = this.e;
            int i11 = this.d;
            Iterator it3 = this.c;
            ArrayList arrayList5 = (ArrayList) this.b;
            k0f.b(obj);
            arrayList = new ArrayList(20);
            it = it3;
            i3 = i11;
            i2 = i;
        } else {
            b = 1;
            k0f.b(obj);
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
                    this.h = taaVar;
                    this.b = arrayList;
                    this.c = it;
                    this.d = i3;
                    this.e = i2;
                    this.f = b;
                    taaVar.c(arrayList, this);
                    return ey2Var;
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
            taaVar.c(arrayList, this);
            return ey2Var;
        }
        return xbc.a;
    }
}
