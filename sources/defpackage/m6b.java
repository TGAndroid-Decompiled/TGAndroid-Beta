package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
public final class m6b extends nv9 implements k15 {
    public Object b;
    public Iterator c;
    public int d;
    public int e;
    public byte f;
    public Object h;
    public final Iterator n;

    public m6b(Iterator it, p13 p13Var) {
        super(2, p13Var);
        this.n = it;
    }

    @Override
    public final p13 create(Object obj, p13 p13Var) {
        m6b m6bVar = new m6b(this.n, p13Var);
        m6bVar.h = obj;
        return m6bVar;
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        return ((m6b) create((pqa) obj, (p13) obj2)).invokeSuspend(rde.a);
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
        z3a z3aVar;
        Object[] array;
        pqa pqaVar = (pqa) this.h;
        byte b2 = this.f;
        boolean z = true;
        l23 l23Var = l23.a;
        if (b2 != 0) {
            if (b2 != 1) {
                if (b2 != 2) {
                    if (b2 != 3) {
                        if (b2 != 4) {
                            if (b2 == 5) {
                                z3a z3aVar2 = (z3a) this.b;
                            } else {
                                dld.b("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                        } else {
                            i4 = this.e;
                            i5 = this.d;
                            z3aVar = (z3a) this.b;
                            q5h.b(obj);
                            z3aVar.g();
                        }
                    } else {
                        i4 = this.e;
                        int i6 = this.d;
                        Iterator it2 = this.c;
                        z3a z3aVar3 = (z3a) this.b;
                        q5h.b(obj);
                        z3aVar3.g();
                        while (true) {
                            int i7 = z3aVar3.b;
                            Object[] objArr = z3aVar3.a;
                            if (it2.hasNext()) {
                                Object next = it2.next();
                                boolean z2 = z;
                                if (z3aVar3.c() != i7) {
                                    int i8 = z3aVar3.c;
                                    int i9 = z3aVar3.d;
                                    objArr[(i8 + i9) % i7] = next;
                                    z3aVar3.d = i9 + 1;
                                    if (z3aVar3.c() == i7) {
                                        if (z3aVar3.d < 20) {
                                            int i10 = i7 + (i7 >> 1) + 1;
                                            if (i10 > 20) {
                                                i10 = 20;
                                            }
                                            if (z3aVar3.c == 0) {
                                                array = Arrays.copyOf(objArr, i10);
                                            } else {
                                                array = z3aVar3.toArray(new Object[i10]);
                                            }
                                            z3aVar3 = new z3a(z3aVar3.d, array);
                                        } else {
                                            ArrayList arrayList2 = new ArrayList(z3aVar3);
                                            this.h = pqaVar;
                                            this.b = z3aVar3;
                                            this.c = it2;
                                            this.d = i6;
                                            this.e = i4;
                                            this.f = (byte) 3;
                                            pqaVar.c(arrayList2, this);
                                            return l23Var;
                                        }
                                    }
                                    z = z2;
                                } else {
                                    dld.b("ring buffer is full");
                                    return null;
                                }
                            } else {
                                i5 = i6;
                                z3aVar = z3aVar3;
                                break;
                            }
                        }
                    }
                    if (z3aVar.d > 20) {
                        ArrayList arrayList3 = new ArrayList(z3aVar);
                        this.h = pqaVar;
                        this.b = z3aVar;
                        this.c = null;
                        this.d = i5;
                        this.e = i4;
                        this.f = (byte) 4;
                        pqaVar.c(arrayList3, this);
                        return l23Var;
                    }
                    if (!z3aVar.isEmpty()) {
                        this.h = null;
                        this.b = null;
                        this.c = null;
                        this.d = i5;
                        this.e = i4;
                        this.f = (byte) 5;
                        pqaVar.c(z3aVar, this);
                        return l23Var;
                    }
                    return rde.a;
                }
                ArrayList arrayList4 = (ArrayList) this.b;
                q5h.b(obj);
                return rde.a;
            }
            b = 1;
            i = this.e;
            int i11 = this.d;
            Iterator it3 = this.c;
            ArrayList arrayList5 = (ArrayList) this.b;
            q5h.b(obj);
            arrayList = new ArrayList(20);
            it = it3;
            i3 = i11;
            i2 = i;
        } else {
            b = 1;
            q5h.b(obj);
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
                    this.h = pqaVar;
                    this.b = arrayList;
                    this.c = it;
                    this.d = i3;
                    this.e = i2;
                    this.f = b;
                    pqaVar.c(arrayList, this);
                    return l23Var;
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
            pqaVar.c(arrayList, this);
            return l23Var;
        }
        return rde.a;
    }
}
