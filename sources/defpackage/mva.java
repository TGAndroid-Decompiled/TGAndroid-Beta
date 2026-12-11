package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
public final class mva extends tl9 implements rv4 {
    public Object b;
    public Iterator c;
    public int d;
    public int e;
    public byte f;
    public Object h;
    public final Iterator n;

    public mva(Iterator it, dz2 dz2Var) {
        super(2, dz2Var);
        this.n = it;
    }

    @Override
    public final dz2 create(Object obj, dz2 dz2Var) {
        mva mvaVar = new mva(this.n, dz2Var);
        mvaVar.h = obj;
        return mvaVar;
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        return ((mva) create((yfa) obj, (dz2) obj2)).invokeSuspend(mhc.a);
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
        hu9 hu9Var;
        Object[] array;
        yfa yfaVar = (yfa) this.h;
        byte b2 = this.f;
        boolean z = true;
        zz2 zz2Var = zz2.a;
        if (b2 != 0) {
            if (b2 != 1) {
                if (b2 != 2) {
                    if (b2 != 3) {
                        if (b2 != 4) {
                            if (b2 == 5) {
                                hu9 hu9Var2 = (hu9) this.b;
                            } else {
                                xpb.d("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                        } else {
                            i4 = this.e;
                            i5 = this.d;
                            hu9Var = (hu9) this.b;
                            w6f.b(obj);
                            hu9Var.i();
                        }
                    } else {
                        i4 = this.e;
                        int i6 = this.d;
                        Iterator it2 = this.c;
                        hu9 hu9Var3 = (hu9) this.b;
                        w6f.b(obj);
                        hu9Var3.i();
                        while (true) {
                            int i7 = hu9Var3.b;
                            Object[] objArr = hu9Var3.a;
                            if (it2.hasNext()) {
                                Object next = it2.next();
                                boolean z2 = z;
                                if (hu9Var3.h() != i7) {
                                    int i8 = hu9Var3.c;
                                    int i9 = hu9Var3.d;
                                    objArr[(i8 + i9) % i7] = next;
                                    hu9Var3.d = i9 + 1;
                                    if (hu9Var3.h() == i7) {
                                        if (hu9Var3.d < 20) {
                                            int i10 = i7 + (i7 >> 1) + 1;
                                            if (i10 > 20) {
                                                i10 = 20;
                                            }
                                            if (hu9Var3.c == 0) {
                                                array = Arrays.copyOf(objArr, i10);
                                            } else {
                                                array = hu9Var3.toArray(new Object[i10]);
                                            }
                                            hu9Var3 = new hu9(hu9Var3.d, array);
                                        } else {
                                            ArrayList arrayList2 = new ArrayList(hu9Var3);
                                            this.h = yfaVar;
                                            this.b = hu9Var3;
                                            this.c = it2;
                                            this.d = i6;
                                            this.e = i4;
                                            this.f = (byte) 3;
                                            yfaVar.c(arrayList2, this);
                                            return zz2Var;
                                        }
                                    }
                                    z = z2;
                                } else {
                                    xpb.d("ring buffer is full");
                                    return null;
                                }
                            } else {
                                i5 = i6;
                                hu9Var = hu9Var3;
                                break;
                            }
                        }
                    }
                    if (hu9Var.d > 20) {
                        ArrayList arrayList3 = new ArrayList(hu9Var);
                        this.h = yfaVar;
                        this.b = hu9Var;
                        this.c = null;
                        this.d = i5;
                        this.e = i4;
                        this.f = (byte) 4;
                        yfaVar.c(arrayList3, this);
                        return zz2Var;
                    }
                    if (!hu9Var.isEmpty()) {
                        this.h = null;
                        this.b = null;
                        this.c = null;
                        this.d = i5;
                        this.e = i4;
                        this.f = (byte) 5;
                        yfaVar.c(hu9Var, this);
                        return zz2Var;
                    }
                    return mhc.a;
                }
                ArrayList arrayList4 = (ArrayList) this.b;
                w6f.b(obj);
                return mhc.a;
            }
            b = 1;
            i = this.e;
            int i11 = this.d;
            Iterator it3 = this.c;
            ArrayList arrayList5 = (ArrayList) this.b;
            w6f.b(obj);
            arrayList = new ArrayList(20);
            it = it3;
            i3 = i11;
            i2 = i;
        } else {
            b = 1;
            w6f.b(obj);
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
                    this.h = yfaVar;
                    this.b = arrayList;
                    this.c = it;
                    this.d = i3;
                    this.e = i2;
                    this.f = b;
                    yfaVar.c(arrayList, this);
                    return zz2Var;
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
            yfaVar.c(arrayList, this);
            return zz2Var;
        }
        return mhc.a;
    }
}
