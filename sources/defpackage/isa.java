package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
public final class isa extends aj9 implements gu4 {
    public Object b;
    public Iterator c;
    public int d;
    public int e;
    public byte f;
    public Object h;
    public final Iterator n;

    public isa(Iterator it, dy2 dy2Var) {
        super(2, dy2Var);
        this.n = it;
    }

    @Override
    public final dy2 create(Object obj, dy2 dy2Var) {
        isa isaVar = new isa(this.n, dy2Var);
        isaVar.h = obj;
        return isaVar;
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        return ((isa) create((eda) obj, (dy2) obj2)).invokeSuspend(lec.a);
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
        or9 or9Var;
        Object[] array;
        eda edaVar = (eda) this.h;
        byte b2 = this.f;
        boolean z = true;
        zy2 zy2Var = zy2.a;
        if (b2 != 0) {
            if (b2 != 1) {
                if (b2 != 2) {
                    if (b2 != 3) {
                        if (b2 != 4) {
                            if (b2 == 5) {
                                or9 or9Var2 = (or9) this.b;
                            } else {
                                rmb.g("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                        } else {
                            i4 = this.e;
                            i5 = this.d;
                            or9Var = (or9) this.b;
                            m3f.b(obj);
                            or9Var.i();
                        }
                    } else {
                        i4 = this.e;
                        int i6 = this.d;
                        Iterator it2 = this.c;
                        or9 or9Var3 = (or9) this.b;
                        m3f.b(obj);
                        or9Var3.i();
                        while (true) {
                            int i7 = or9Var3.b;
                            Object[] objArr = or9Var3.a;
                            if (it2.hasNext()) {
                                Object next = it2.next();
                                boolean z2 = z;
                                if (or9Var3.h() != i7) {
                                    int i8 = or9Var3.c;
                                    int i9 = or9Var3.d;
                                    objArr[(i8 + i9) % i7] = next;
                                    or9Var3.d = i9 + 1;
                                    if (or9Var3.h() == i7) {
                                        if (or9Var3.d < 20) {
                                            int i10 = i7 + (i7 >> 1) + 1;
                                            if (i10 > 20) {
                                                i10 = 20;
                                            }
                                            if (or9Var3.c == 0) {
                                                array = Arrays.copyOf(objArr, i10);
                                            } else {
                                                array = or9Var3.toArray(new Object[i10]);
                                            }
                                            or9Var3 = new or9(or9Var3.d, array);
                                        } else {
                                            ArrayList arrayList2 = new ArrayList(or9Var3);
                                            this.h = edaVar;
                                            this.b = or9Var3;
                                            this.c = it2;
                                            this.d = i6;
                                            this.e = i4;
                                            this.f = (byte) 3;
                                            edaVar.c(arrayList2, this);
                                            return zy2Var;
                                        }
                                    }
                                    z = z2;
                                } else {
                                    rmb.g("ring buffer is full");
                                    return null;
                                }
                            } else {
                                i5 = i6;
                                or9Var = or9Var3;
                                break;
                            }
                        }
                    }
                    if (or9Var.d > 20) {
                        ArrayList arrayList3 = new ArrayList(or9Var);
                        this.h = edaVar;
                        this.b = or9Var;
                        this.c = null;
                        this.d = i5;
                        this.e = i4;
                        this.f = (byte) 4;
                        edaVar.c(arrayList3, this);
                        return zy2Var;
                    }
                    if (!or9Var.isEmpty()) {
                        this.h = null;
                        this.b = null;
                        this.c = null;
                        this.d = i5;
                        this.e = i4;
                        this.f = (byte) 5;
                        edaVar.c(or9Var, this);
                        return zy2Var;
                    }
                    return lec.a;
                }
                ArrayList arrayList4 = (ArrayList) this.b;
                m3f.b(obj);
                return lec.a;
            }
            b = 1;
            i = this.e;
            int i11 = this.d;
            Iterator it3 = this.c;
            ArrayList arrayList5 = (ArrayList) this.b;
            m3f.b(obj);
            arrayList = new ArrayList(20);
            it = it3;
            i3 = i11;
            i2 = i;
        } else {
            b = 1;
            m3f.b(obj);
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
                    this.h = edaVar;
                    this.b = arrayList;
                    this.c = it;
                    this.d = i3;
                    this.e = i2;
                    this.f = b;
                    edaVar.c(arrayList, this);
                    return zy2Var;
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
            edaVar.c(arrayList, this);
            return zy2Var;
        }
        return lec.a;
    }
}
