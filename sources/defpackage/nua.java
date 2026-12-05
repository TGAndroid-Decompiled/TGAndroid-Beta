package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
public final class nua extends wk9 implements jv4 {
    public Object b;
    public Iterator c;
    public int d;
    public int e;
    public byte f;
    public Object h;
    public final Iterator n;

    public nua(Iterator it, wy2 wy2Var) {
        super(2, wy2Var);
        this.n = it;
    }

    @Override
    public final wy2 create(Object obj, wy2 wy2Var) {
        nua nuaVar = new nua(this.n, wy2Var);
        nuaVar.h = obj;
        return nuaVar;
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        return ((nua) create((afa) obj, (wy2) obj2)).invokeSuspend(vgc.a);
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
        jt9 jt9Var;
        Object[] array;
        afa afaVar = (afa) this.h;
        byte b2 = this.f;
        boolean z = true;
        sz2 sz2Var = sz2.a;
        if (b2 != 0) {
            if (b2 != 1) {
                if (b2 != 2) {
                    if (b2 != 3) {
                        if (b2 != 4) {
                            if (b2 == 5) {
                                jt9 jt9Var2 = (jt9) this.b;
                            } else {
                                xob.c("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                        } else {
                            i4 = this.e;
                            i5 = this.d;
                            jt9Var = (jt9) this.b;
                            e6f.b(obj);
                            jt9Var.i();
                        }
                    } else {
                        i4 = this.e;
                        int i6 = this.d;
                        Iterator it2 = this.c;
                        jt9 jt9Var3 = (jt9) this.b;
                        e6f.b(obj);
                        jt9Var3.i();
                        while (true) {
                            int i7 = jt9Var3.b;
                            Object[] objArr = jt9Var3.a;
                            if (it2.hasNext()) {
                                Object next = it2.next();
                                boolean z2 = z;
                                if (jt9Var3.h() != i7) {
                                    int i8 = jt9Var3.c;
                                    int i9 = jt9Var3.d;
                                    objArr[(i8 + i9) % i7] = next;
                                    jt9Var3.d = i9 + 1;
                                    if (jt9Var3.h() == i7) {
                                        if (jt9Var3.d < 20) {
                                            int i10 = i7 + (i7 >> 1) + 1;
                                            if (i10 > 20) {
                                                i10 = 20;
                                            }
                                            if (jt9Var3.c == 0) {
                                                array = Arrays.copyOf(objArr, i10);
                                            } else {
                                                array = jt9Var3.toArray(new Object[i10]);
                                            }
                                            jt9Var3 = new jt9(jt9Var3.d, array);
                                        } else {
                                            ArrayList arrayList2 = new ArrayList(jt9Var3);
                                            this.h = afaVar;
                                            this.b = jt9Var3;
                                            this.c = it2;
                                            this.d = i6;
                                            this.e = i4;
                                            this.f = (byte) 3;
                                            afaVar.c(arrayList2, this);
                                            return sz2Var;
                                        }
                                    }
                                    z = z2;
                                } else {
                                    xob.c("ring buffer is full");
                                    return null;
                                }
                            } else {
                                i5 = i6;
                                jt9Var = jt9Var3;
                                break;
                            }
                        }
                    }
                    if (jt9Var.d > 20) {
                        ArrayList arrayList3 = new ArrayList(jt9Var);
                        this.h = afaVar;
                        this.b = jt9Var;
                        this.c = null;
                        this.d = i5;
                        this.e = i4;
                        this.f = (byte) 4;
                        afaVar.c(arrayList3, this);
                        return sz2Var;
                    }
                    if (!jt9Var.isEmpty()) {
                        this.h = null;
                        this.b = null;
                        this.c = null;
                        this.d = i5;
                        this.e = i4;
                        this.f = (byte) 5;
                        afaVar.c(jt9Var, this);
                        return sz2Var;
                    }
                    return vgc.a;
                }
                ArrayList arrayList4 = (ArrayList) this.b;
                e6f.b(obj);
                return vgc.a;
            }
            b = 1;
            i = this.e;
            int i11 = this.d;
            Iterator it3 = this.c;
            ArrayList arrayList5 = (ArrayList) this.b;
            e6f.b(obj);
            arrayList = new ArrayList(20);
            it = it3;
            i3 = i11;
            i2 = i;
        } else {
            b = 1;
            e6f.b(obj);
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
                    this.h = afaVar;
                    this.b = arrayList;
                    this.c = it;
                    this.d = i3;
                    this.e = i2;
                    this.f = b;
                    afaVar.c(arrayList, this);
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
            afaVar.c(arrayList, this);
            return sz2Var;
        }
        return vgc.a;
    }
}
