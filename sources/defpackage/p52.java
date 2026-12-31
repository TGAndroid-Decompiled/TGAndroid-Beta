package defpackage;

import j$.util.Objects;
import java.util.ArrayList;
public final class p52 extends zth {
    public final byte a;
    public final Object b;
    public final Object c;

    public p52(Object[] objArr, Object[] objArr2) {
        this.a = (byte) 0;
        this.b = objArr;
        this.c = objArr2;
    }

    @Override
    public final boolean a(int i, int i2) {
        byte b = this.a;
        Object obj = this.b;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                Object obj3 = ((Object[]) obj)[i];
                Object obj4 = ((Object[]) obj2)[i2];
                if (obj3 != obj4 && (!(obj3 instanceof Integer) || !obj3.equals(obj4))) {
                    return false;
                }
                return true;
            case 1:
                if (((sl3) ((ul3) obj2).R.get(i)).a != ((sl3) ((ArrayList) obj).get(i2)).a) {
                    return false;
                }
                return true;
            case 2:
            case 3:
                return true;
            case 4:
                return b(i, i2);
            case 5:
                return true;
            default:
                return false;
        }
    }

    @Override
    public final boolean b(int i, int i2) {
        jub jubVar;
        String str;
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                Object obj3 = ((Object[]) obj2)[i];
                Object obj4 = ((Object[]) obj)[i2];
                if ((obj3 instanceof zv4) && (obj4 instanceof zv4)) {
                    return ((zv4) obj3).d((zv4) obj4);
                }
                if (obj3 == obj4) {
                    return true;
                }
                if ((obj3 instanceof Integer) && obj3.equals(obj4)) {
                    return true;
                }
                return false;
            case 1:
                sl3 sl3Var = (sl3) ((ul3) obj).R.get(i);
                sl3 sl3Var2 = (sl3) ((ArrayList) obj2).get(i2);
                qub qubVar = sl3Var.c;
                int i3 = sl3Var.a;
                int i4 = sl3Var2.a;
                qub qubVar2 = sl3Var2.c;
                if (i3 == i4) {
                    if (i3 == 0) {
                        if (qubVar != null && qubVar2 != null && qubVar.id == qubVar2.id && sl3Var.h == sl3Var2.h && sl3Var.f == sl3Var2.f && sl3Var.g == sl3Var2.g) {
                            return true;
                        }
                    } else if (i3 == 14) {
                        if (qubVar != null && qubVar2 != null && qubVar.id == qubVar2.id && qubVar.isFolder == qubVar2.isFolder) {
                            return true;
                        }
                    } else if (i3 == 4) {
                        arc arcVar = sl3Var.d;
                        if (arcVar != null && sl3Var2.d != null && (str = arcVar.url) != null && str.equals(str)) {
                            return true;
                        }
                    } else if (i3 == 6) {
                        jub jubVar2 = sl3Var.e;
                        if (jubVar2 != null && (jubVar = sl3Var2.e) != null && jubVar2.user_id == jubVar.user_id) {
                            return true;
                        }
                    } else if (i3 == 5) {
                        if (sl3Var.j == sl3Var2.j) {
                            return true;
                        }
                    } else if (i3 != 10) {
                        return true;
                    }
                }
                return false;
            case 2:
                return ((Integer) ((ArrayList) obj2).get(i)).equals(((l24) obj).n.get(i2));
            case 3:
                of5 of5Var = (of5) obj;
                ArrayList arrayList = (ArrayList) obj2;
                if (i >= arrayList.size() || i2 >= of5Var.e.size()) {
                    return false;
                }
                return ((fd2) arrayList.get(i)).equals(of5Var.e.get(i2));
            case 4:
                return Objects.equals(((ArrayList) obj2).get(i), ((mb9) obj).n.get(i2));
            case 5:
                return ((Long) ((ArrayList) obj2).get(i)).equals(((q5a) obj).z0.get(i2));
            default:
                if (((x6f) ((ArrayList) obj2).get(i)).a() == ((x6f) ((ArrayList) ((rq0) obj).d).get(i2)).a()) {
                    return true;
                }
                return false;
        }
    }

    @Override
    public final int c() {
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 0:
                return ((Object[]) obj).length;
            case 1:
                return ((ArrayList) this.b).size();
            case 2:
                return ((l24) obj).n.size();
            case 3:
                return ((of5) obj).e.size();
            case 4:
                return ((mb9) obj).n.size();
            case 5:
                return ((q5a) obj).z0.size();
            default:
                return ((ArrayList) ((rq0) obj).d).size();
        }
    }

    @Override
    public final int d() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                return ((Object[]) obj).length;
            case 1:
                return ((ul3) this.c).R.size();
            case 2:
                return ((ArrayList) obj).size();
            case 3:
                return ((ArrayList) obj).size();
            case 4:
                return ((ArrayList) obj).size();
            case 5:
                return ((ArrayList) obj).size();
            default:
                return ((ArrayList) obj).size();
        }
    }

    public p52(Object obj, ArrayList arrayList, byte b) {
        this.a = b;
        this.c = obj;
        this.b = arrayList;
    }
}
