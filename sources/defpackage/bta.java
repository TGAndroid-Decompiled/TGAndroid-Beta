package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
public final class bta extends qj9 implements bv4 {
    public Object b;
    public Iterator c;
    public int d;
    public int e;
    public byte f;
    public Object h;
    public final Iterator n;

    public bta(Iterator it, xy2 xy2Var) {
        super(2, xy2Var);
        this.n = it;
    }

    @Override
    public final xy2 create(Object obj, xy2 xy2Var) {
        bta btaVar = new bta(this.n, xy2Var);
        btaVar.h = obj;
        return btaVar;
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        return ((bta) create((tda) obj, (xy2) obj2)).invokeSuspend(gfc.a);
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
        es9 es9Var;
        Object[] array;
        tda tdaVar = (tda) this.h;
        byte b2 = this.f;
        boolean z = true;
        tz2 tz2Var = tz2.a;
        if (b2 != 0) {
            if (b2 != 1) {
                if (b2 != 2) {
                    if (b2 != 3) {
                        if (b2 != 4) {
                            if (b2 == 5) {
                                es9 es9Var2 = (es9) this.b;
                            } else {
                                knb.g("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                        } else {
                            i4 = this.e;
                            i5 = this.d;
                            es9Var = (es9) this.b;
                            j4f.b(obj);
                            es9Var.i();
                        }
                    } else {
                        i4 = this.e;
                        int i6 = this.d;
                        Iterator it2 = this.c;
                        es9 es9Var3 = (es9) this.b;
                        j4f.b(obj);
                        es9Var3.i();
                        while (true) {
                            int i7 = es9Var3.b;
                            Object[] objArr = es9Var3.a;
                            if (it2.hasNext()) {
                                Object next = it2.next();
                                boolean z2 = z;
                                if (es9Var3.h() != i7) {
                                    int i8 = es9Var3.c;
                                    int i9 = es9Var3.d;
                                    objArr[(i8 + i9) % i7] = next;
                                    es9Var3.d = i9 + 1;
                                    if (es9Var3.h() == i7) {
                                        if (es9Var3.d < 20) {
                                            int i10 = i7 + (i7 >> 1) + 1;
                                            if (i10 > 20) {
                                                i10 = 20;
                                            }
                                            if (es9Var3.c == 0) {
                                                array = Arrays.copyOf(objArr, i10);
                                            } else {
                                                array = es9Var3.toArray(new Object[i10]);
                                            }
                                            es9Var3 = new es9(es9Var3.d, array);
                                        } else {
                                            ArrayList arrayList2 = new ArrayList(es9Var3);
                                            this.h = tdaVar;
                                            this.b = es9Var3;
                                            this.c = it2;
                                            this.d = i6;
                                            this.e = i4;
                                            this.f = (byte) 3;
                                            tdaVar.c(arrayList2, this);
                                            return tz2Var;
                                        }
                                    }
                                    z = z2;
                                } else {
                                    knb.g("ring buffer is full");
                                    return null;
                                }
                            } else {
                                i5 = i6;
                                es9Var = es9Var3;
                                break;
                            }
                        }
                    }
                    if (es9Var.d > 20) {
                        ArrayList arrayList3 = new ArrayList(es9Var);
                        this.h = tdaVar;
                        this.b = es9Var;
                        this.c = null;
                        this.d = i5;
                        this.e = i4;
                        this.f = (byte) 4;
                        tdaVar.c(arrayList3, this);
                        return tz2Var;
                    }
                    if (!es9Var.isEmpty()) {
                        this.h = null;
                        this.b = null;
                        this.c = null;
                        this.d = i5;
                        this.e = i4;
                        this.f = (byte) 5;
                        tdaVar.c(es9Var, this);
                        return tz2Var;
                    }
                    return gfc.a;
                }
                ArrayList arrayList4 = (ArrayList) this.b;
                j4f.b(obj);
                return gfc.a;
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
                    this.h = tdaVar;
                    this.b = arrayList;
                    this.c = it;
                    this.d = i3;
                    this.e = i2;
                    this.f = b;
                    tdaVar.c(arrayList, this);
                    return tz2Var;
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
            tdaVar.c(arrayList, this);
            return tz2Var;
        }
        return gfc.a;
    }
}
