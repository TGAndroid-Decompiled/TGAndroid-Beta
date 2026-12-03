package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
public final class ata extends pj9 implements zu4 {
    public Object b;
    public Iterator c;
    public int d;
    public int e;
    public byte f;
    public Object h;
    public final Iterator n;

    public ata(Iterator it, wy2 wy2Var) {
        super(2, wy2Var);
        this.n = it;
    }

    @Override
    public final wy2 create(Object obj, wy2 wy2Var) {
        ata ataVar = new ata(this.n, wy2Var);
        ataVar.h = obj;
        return ataVar;
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        return ((ata) create((sda) obj, (wy2) obj2)).invokeSuspend(ffc.a);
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
        ds9 ds9Var;
        Object[] array;
        sda sdaVar = (sda) this.h;
        byte b2 = this.f;
        boolean z = true;
        sz2 sz2Var = sz2.a;
        if (b2 != 0) {
            if (b2 != 1) {
                if (b2 != 2) {
                    if (b2 != 3) {
                        if (b2 != 4) {
                            if (b2 == 5) {
                                ds9 ds9Var2 = (ds9) this.b;
                            } else {
                                jnb.g("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                        } else {
                            i4 = this.e;
                            i5 = this.d;
                            ds9Var = (ds9) this.b;
                            j4f.b(obj);
                            ds9Var.i();
                        }
                    } else {
                        i4 = this.e;
                        int i6 = this.d;
                        Iterator it2 = this.c;
                        ds9 ds9Var3 = (ds9) this.b;
                        j4f.b(obj);
                        ds9Var3.i();
                        while (true) {
                            int i7 = ds9Var3.b;
                            Object[] objArr = ds9Var3.a;
                            if (it2.hasNext()) {
                                Object next = it2.next();
                                boolean z2 = z;
                                if (ds9Var3.h() != i7) {
                                    int i8 = ds9Var3.c;
                                    int i9 = ds9Var3.d;
                                    objArr[(i8 + i9) % i7] = next;
                                    ds9Var3.d = i9 + 1;
                                    if (ds9Var3.h() == i7) {
                                        if (ds9Var3.d < 20) {
                                            int i10 = i7 + (i7 >> 1) + 1;
                                            if (i10 > 20) {
                                                i10 = 20;
                                            }
                                            if (ds9Var3.c == 0) {
                                                array = Arrays.copyOf(objArr, i10);
                                            } else {
                                                array = ds9Var3.toArray(new Object[i10]);
                                            }
                                            ds9Var3 = new ds9(ds9Var3.d, array);
                                        } else {
                                            ArrayList arrayList2 = new ArrayList(ds9Var3);
                                            this.h = sdaVar;
                                            this.b = ds9Var3;
                                            this.c = it2;
                                            this.d = i6;
                                            this.e = i4;
                                            this.f = (byte) 3;
                                            sdaVar.c(arrayList2, this);
                                            return sz2Var;
                                        }
                                    }
                                    z = z2;
                                } else {
                                    jnb.g("ring buffer is full");
                                    return null;
                                }
                            } else {
                                i5 = i6;
                                ds9Var = ds9Var3;
                                break;
                            }
                        }
                    }
                    if (ds9Var.d > 20) {
                        ArrayList arrayList3 = new ArrayList(ds9Var);
                        this.h = sdaVar;
                        this.b = ds9Var;
                        this.c = null;
                        this.d = i5;
                        this.e = i4;
                        this.f = (byte) 4;
                        sdaVar.c(arrayList3, this);
                        return sz2Var;
                    }
                    if (!ds9Var.isEmpty()) {
                        this.h = null;
                        this.b = null;
                        this.c = null;
                        this.d = i5;
                        this.e = i4;
                        this.f = (byte) 5;
                        sdaVar.c(ds9Var, this);
                        return sz2Var;
                    }
                    return ffc.a;
                }
                ArrayList arrayList4 = (ArrayList) this.b;
                j4f.b(obj);
                return ffc.a;
            }
            b = 1;
            i = this.e;
            int i11 = this.d;
            Iterator it3 = this.c;
            ArrayList arrayList5 = (ArrayList) this.b;
            j4f.b(obj);
            arrayList = new ArrayList(20);
            it = it3;
            i3 = i11;
            i2 = i;
        } else {
            b = 1;
            j4f.b(obj);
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
                    this.h = sdaVar;
                    this.b = arrayList;
                    this.c = it;
                    this.d = i3;
                    this.e = i2;
                    this.f = b;
                    sdaVar.c(arrayList, this);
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
            sdaVar.c(arrayList, this);
            return sz2Var;
        }
        return ffc.a;
    }
}
