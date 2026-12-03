package defpackage;

import j$.util.Objects;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class v62 extends rpe {
    public final byte a;
    public final Object b;
    public final Object c;

    public v62(Object[] objArr, Object[] objArr2) {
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
                if (((bm3) ((dm3) obj2).O.get(i)).a != ((bm3) ((ArrayList) obj).get(i2)).a) {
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
        TLRPC.TL_contact tL_contact;
        String str;
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                Object obj3 = ((Object[]) obj2)[i];
                Object obj4 = ((Object[]) obj)[i2];
                if ((obj3 instanceof fw4) && (obj4 instanceof fw4)) {
                    fw4 fw4Var = (fw4) obj3;
                    fw4 fw4Var2 = (fw4) obj4;
                    if (fw4Var.a == fw4Var2.a && fw4Var.c == fw4Var2.c) {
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
                bm3 bm3Var = (bm3) ((dm3) obj).O.get(i);
                bm3 bm3Var2 = (bm3) ((ArrayList) obj2).get(i2);
                TLRPC.Dialog dialog = bm3Var.c;
                int i3 = bm3Var.a;
                int i4 = bm3Var2.a;
                TLRPC.Dialog dialog2 = bm3Var2.c;
                if (i3 == i4) {
                    if (i3 == 0) {
                        if (dialog != null && dialog2 != null && dialog.id == dialog2.id && bm3Var.h == bm3Var2.h && bm3Var.f == bm3Var2.f && bm3Var.g == bm3Var2.g) {
                            return true;
                        }
                    } else if (i3 == 14) {
                        if (dialog != null && dialog2 != null && dialog.id == dialog2.id && dialog.isFolder == dialog2.isFolder) {
                            return true;
                        }
                    } else if (i3 == 4) {
                        TLRPC.RecentMeUrl recentMeUrl = bm3Var.d;
                        if (recentMeUrl != null && bm3Var2.d != null && (str = recentMeUrl.url) != null && str.equals(str)) {
                            return true;
                        }
                    } else if (i3 == 6) {
                        TLRPC.TL_contact tL_contact2 = bm3Var.e;
                        if (tL_contact2 != null && (tL_contact = bm3Var2.e) != null && tL_contact2.user_id == tL_contact.user_id) {
                            return true;
                        }
                    } else if (i3 == 5) {
                        if (bm3Var.j == bm3Var2.j) {
                            return true;
                        }
                    } else if (i3 != 10) {
                        return true;
                    }
                }
                return false;
            case 2:
                return ((Integer) ((ArrayList) obj2).get(i)).equals(((c34) obj).n.get(i2));
            case 3:
                of5 of5Var = (of5) obj;
                ArrayList arrayList = (ArrayList) obj2;
                if (i >= arrayList.size() || i2 >= of5Var.e.size()) {
                    return false;
                }
                return ((ne2) arrayList.get(i)).equals(of5Var.e.get(i2));
            case 4:
                return Objects.equals(((ArrayList) obj2).get(i), ((hc9) obj).n.get(i2));
            case 5:
                return ((Long) ((ArrayList) obj2).get(i)).equals(((y6a) obj).w0.get(i2));
            default:
                if (((h6c) ((ArrayList) obj2).get(i)).a() == ((h6c) ((g6c) obj).c.get(i2)).a()) {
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
                return ((c34) obj).n.size();
            case 3:
                return ((of5) obj).e.size();
            case 4:
                return ((hc9) obj).n.size();
            case 5:
                return ((y6a) obj).w0.size();
            default:
                return ((g6c) obj).c.size();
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
                return ((dm3) this.c).O.size();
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

    public v62(Object obj, ArrayList arrayList, byte b) {
        this.a = b;
        this.c = obj;
        this.b = arrayList;
    }
}
