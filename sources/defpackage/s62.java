package defpackage;

import j$.util.Objects;
import java.util.ArrayList;
public final class s62 extends uhh {
    public final byte a;
    public final Object b;
    public final Object c;

    public s62(Object[] objArr, Object[] objArr2) {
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
                if (((in3) ((kn3) obj2).R.get(i)).a != ((in3) ((ArrayList) obj).get(i2)).a) {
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
        rxb rxbVar;
        String str;
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                Object obj3 = ((Object[]) obj2)[i];
                Object obj4 = ((Object[]) obj)[i2];
                if ((obj3 instanceof oy4) && (obj4 instanceof oy4)) {
                    return ((oy4) obj3).d((oy4) obj4);
                }
                if (obj3 == obj4) {
                    return true;
                }
                if ((obj3 instanceof Integer) && obj3.equals(obj4)) {
                    return true;
                }
                return false;
            case 1:
                in3 in3Var = (in3) ((kn3) obj).R.get(i);
                in3 in3Var2 = (in3) ((ArrayList) obj2).get(i2);
                yxb yxbVar = in3Var.c;
                int i3 = in3Var.a;
                int i4 = in3Var2.a;
                yxb yxbVar2 = in3Var2.c;
                if (i3 == i4) {
                    if (i3 == 0) {
                        if (yxbVar != null && yxbVar2 != null && yxbVar.id == yxbVar2.id && in3Var.h == in3Var2.h && in3Var.f == in3Var2.f && in3Var.g == in3Var2.g) {
                            return true;
                        }
                    } else if (i3 == 14) {
                        if (yxbVar != null && yxbVar2 != null && yxbVar.id == yxbVar2.id && yxbVar.isFolder == yxbVar2.isFolder) {
                            return true;
                        }
                    } else if (i3 == 4) {
                        flc flcVar = in3Var.d;
                        if (flcVar != null && in3Var2.d != null && (str = flcVar.url) != null && str.equals(str)) {
                            return true;
                        }
                    } else if (i3 == 6) {
                        rxb rxbVar2 = in3Var.e;
                        if (rxbVar2 != null && (rxbVar = in3Var2.e) != null && rxbVar2.user_id == rxbVar.user_id) {
                            return true;
                        }
                    } else if (i3 == 5) {
                        if (in3Var.j == in3Var2.j) {
                            return true;
                        }
                    } else if (i3 != 10) {
                        return true;
                    }
                }
                return false;
            case 2:
                return ((Integer) ((ArrayList) obj2).get(i)).equals(((f44) obj).n.get(i2));
            case 3:
                li5 li5Var = (li5) obj;
                ArrayList arrayList = (ArrayList) obj2;
                if (i >= arrayList.size() || i2 >= li5Var.e.size()) {
                    return false;
                }
                return ((oe2) arrayList.get(i)).equals(li5Var.e.get(i2));
            case 4:
                return Objects.equals(((ArrayList) obj2).get(i), ((ff9) obj).n.get(i2));
            case 5:
                return ((Long) ((ArrayList) obj2).get(i)).equals(((v9a) obj).z0.get(i2));
            default:
                if (((jve) ((ArrayList) obj2).get(i)).a() == ((jve) ((ive) obj).c.get(i2)).a()) {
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
                return ((f44) obj).n.size();
            case 3:
                return ((li5) obj).e.size();
            case 4:
                return ((ff9) obj).n.size();
            case 5:
                return ((v9a) obj).z0.size();
            default:
                return ((ive) obj).c.size();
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
                return ((kn3) this.c).R.size();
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

    public s62(Object obj, ArrayList arrayList, byte b) {
        this.a = b;
        this.c = obj;
        this.b = arrayList;
    }
}
