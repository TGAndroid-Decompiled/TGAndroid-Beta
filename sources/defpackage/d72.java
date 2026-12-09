package defpackage;

import j$.util.Objects;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class d72 extends fse {
    public final byte a;
    public final Object b;
    public final Object c;

    public d72(Object[] objArr, Object[] objArr2) {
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
                if (((km3) ((mm3) obj2).O.get(i)).a != ((km3) ((ArrayList) obj).get(i2)).a) {
                    return false;
                }
                return true;
            case 2:
            case 3:
            case 4:
                return true;
            case 5:
                return b(i, i2);
            case 6:
                return true;
            default:
                return false;
        }
    }

    @Override
    public final boolean b(int i, int i2) {
        TLRPC.TL_contact tL_contact;
        String str;
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                Object obj3 = ((Object[]) obj2)[i];
                Object obj4 = ((Object[]) obj)[i2];
                if ((obj3 instanceof xw4) && (obj4 instanceof xw4)) {
                    xw4 xw4Var = (xw4) obj3;
                    xw4 xw4Var2 = (xw4) obj4;
                    if (xw4Var.a == xw4Var2.a && xw4Var.c == xw4Var2.c) {
                        return true;
                    }
                } else if (obj3 == obj4) {
                    return true;
                } else {
                    if ((obj3 instanceof Integer) && obj3.equals(obj4)) {
                        return true;
                    }
                }
                return false;
            case 1:
                km3 km3Var = (km3) ((mm3) obj).O.get(i);
                km3 km3Var2 = (km3) ((ArrayList) obj2).get(i2);
                TLRPC.Dialog dialog = km3Var.c;
                int i3 = km3Var.a;
                int i4 = km3Var2.a;
                TLRPC.Dialog dialog2 = km3Var2.c;
                if (i3 == i4) {
                    if (i3 == 0) {
                        if (dialog != null && dialog2 != null && dialog.id == dialog2.id && km3Var.h == km3Var2.h && km3Var.f == km3Var2.f && km3Var.g == km3Var2.g) {
                            return true;
                        }
                    } else if (i3 == 14) {
                        if (dialog != null && dialog2 != null && dialog.id == dialog2.id && dialog.isFolder == dialog2.isFolder) {
                            return true;
                        }
                    } else if (i3 == 4) {
                        TLRPC.RecentMeUrl recentMeUrl = km3Var.d;
                        if (recentMeUrl != null && km3Var2.d != null && (str = recentMeUrl.url) != null && str.equals(str)) {
                            return true;
                        }
                    } else if (i3 == 6) {
                        TLRPC.TL_contact tL_contact2 = km3Var.e;
                        if (tL_contact2 != null && (tL_contact = km3Var2.e) != null && tL_contact2.user_id == tL_contact.user_id) {
                            return true;
                        }
                    } else if (i3 == 5) {
                        if (km3Var.j == km3Var2.j) {
                            return true;
                        }
                    } else if (i3 != 10) {
                        return true;
                    }
                }
                return false;
            case 2:
                return ((Integer) ((ArrayList) obj2).get(i)).equals(((k34) obj).n.get(i2));
            case 3:
                if (((Long) ((ArrayList) obj2).get(i)).longValue() == ((c05) ((g05) obj).j1.get(i2)).a) {
                    return true;
                }
                return false;
            case 4:
                fh5 fh5Var = (fh5) obj;
                ArrayList arrayList = (ArrayList) obj2;
                if (i >= arrayList.size() || i2 >= fh5Var.e.size()) {
                    return false;
                }
                return ((ve2) arrayList.get(i)).equals(fh5Var.e.get(i2));
            case 5:
                return Objects.equals(((ArrayList) obj2).get(i), ((cf9) obj).n.get(i2));
            case 6:
                return ((Long) ((ArrayList) obj2).get(i)).equals(((m9a) obj).w0.get(i2));
            default:
                if (((v8c) ((ArrayList) obj2).get(i)).a() == ((v8c) ((u8c) obj).c.get(i2)).a()) {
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
                return ((k34) obj).n.size();
            case 3:
                return ((g05) obj).j1.size();
            case 4:
                return ((fh5) obj).e.size();
            case 5:
                return ((cf9) obj).n.size();
            case 6:
                return ((m9a) obj).w0.size();
            default:
                return ((u8c) obj).c.size();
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
                return ((mm3) this.c).O.size();
            case 2:
                return ((ArrayList) obj).size();
            case 3:
                return ((ArrayList) obj).size();
            case 4:
                return ((ArrayList) obj).size();
            case 5:
                return ((ArrayList) obj).size();
            case 6:
                return ((ArrayList) obj).size();
            default:
                return ((ArrayList) obj).size();
        }
    }

    public d72(Object obj, ArrayList arrayList, byte b) {
        this.a = b;
        this.c = obj;
        this.b = arrayList;
    }
}
