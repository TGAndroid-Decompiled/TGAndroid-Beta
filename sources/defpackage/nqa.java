package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
public final class nqa extends ni9 implements vu4 {
    public Object b;
    public Iterator c;
    public int d;
    public int e;
    public byte f;
    public Object h;
    public final Iterator n;

    public nqa(Iterator it, hx2 hx2Var) {
        super(2, hx2Var);
        this.n = it;
    }

    @Override
    public final hx2 create(Object obj, hx2 hx2Var) {
        nqa nqaVar = new nqa(this.n, hx2Var);
        nqaVar.h = obj;
        return nqaVar;
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        return ((nqa) create((zba) obj, (hx2) obj2)).invokeSuspend(fgf.a);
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
        mq9 mq9Var;
        Object[] array;
        zba zbaVar = (zba) this.h;
        byte b2 = this.f;
        boolean z = true;
        dy2 dy2Var = dy2.a;
        if (b2 != 0) {
            if (b2 != 1) {
                if (b2 != 2) {
                    if (b2 != 3) {
                        if (b2 != 4) {
                            if (b2 == 5) {
                                mq9 mq9Var2 = (mq9) this.b;
                            } else {
                                une.b("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                        } else {
                            i4 = this.e;
                            i5 = this.d;
                            mq9Var = (mq9) this.b;
                            x7i.b(obj);
                            mq9Var.g();
                        }
                    } else {
                        i4 = this.e;
                        int i6 = this.d;
                        Iterator it2 = this.c;
                        mq9 mq9Var3 = (mq9) this.b;
                        x7i.b(obj);
                        mq9Var3.g();
                        while (true) {
                            int i7 = mq9Var3.b;
                            Object[] objArr = mq9Var3.a;
                            if (it2.hasNext()) {
                                Object next = it2.next();
                                boolean z2 = z;
                                if (mq9Var3.c() != i7) {
                                    int i8 = mq9Var3.c;
                                    int i9 = mq9Var3.d;
                                    objArr[(i8 + i9) % i7] = next;
                                    mq9Var3.d = i9 + 1;
                                    if (mq9Var3.c() == i7) {
                                        if (mq9Var3.d < 20) {
                                            int i10 = i7 + (i7 >> 1) + 1;
                                            if (i10 > 20) {
                                                i10 = 20;
                                            }
                                            if (mq9Var3.c == 0) {
                                                array = Arrays.copyOf(objArr, i10);
                                            } else {
                                                array = mq9Var3.toArray(new Object[i10]);
                                            }
                                            mq9Var3 = new mq9(mq9Var3.d, array);
                                        } else {
                                            ArrayList arrayList2 = new ArrayList(mq9Var3);
                                            this.h = zbaVar;
                                            this.b = mq9Var3;
                                            this.c = it2;
                                            this.d = i6;
                                            this.e = i4;
                                            this.f = (byte) 3;
                                            zbaVar.c(arrayList2, this);
                                            return dy2Var;
                                        }
                                    }
                                    z = z2;
                                } else {
                                    une.b("ring buffer is full");
                                    return null;
                                }
                            } else {
                                i5 = i6;
                                mq9Var = mq9Var3;
                                break;
                            }
                        }
                    }
                    if (mq9Var.d > 20) {
                        ArrayList arrayList3 = new ArrayList(mq9Var);
                        this.h = zbaVar;
                        this.b = mq9Var;
                        this.c = null;
                        this.d = i5;
                        this.e = i4;
                        this.f = (byte) 4;
                        zbaVar.c(arrayList3, this);
                        return dy2Var;
                    }
                    if (!mq9Var.isEmpty()) {
                        this.h = null;
                        this.b = null;
                        this.c = null;
                        this.d = i5;
                        this.e = i4;
                        this.f = (byte) 5;
                        zbaVar.c(mq9Var, this);
                        return dy2Var;
                    }
                    return fgf.a;
                }
                ArrayList arrayList4 = (ArrayList) this.b;
                x7i.b(obj);
                return fgf.a;
            }
            b = 1;
            i = this.e;
            int i11 = this.d;
            Iterator it3 = this.c;
            ArrayList arrayList5 = (ArrayList) this.b;
            x7i.b(obj);
            arrayList = new ArrayList(20);
            it = it3;
            i3 = i11;
            i2 = i;
        } else {
            b = 1;
            x7i.b(obj);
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
                    return dy2Var;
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
            return dy2Var;
        }
        return fgf.a;
    }
}
