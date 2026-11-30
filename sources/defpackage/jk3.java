package defpackage;

import j$.util.Objects;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class jk3 extends nle {
    public final byte a;
    public final ArrayList b;
    public final Object c;

    public jk3(Object obj, ArrayList arrayList, byte b) {
        this.a = b;
        this.c = obj;
        this.b = arrayList;
    }

    @Override
    public final boolean a(int i, int i2) {
        switch (this.a) {
            case 0:
                if (((nk3) ((pk3) this.c).O.get(i)).a != ((nk3) this.b.get(i2)).a) {
                    return false;
                }
                return true;
            case 1:
            case 2:
                return true;
            case 3:
                return b(i, i2);
            case 4:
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
        ArrayList arrayList = this.b;
        switch (b) {
            case 0:
                nk3 nk3Var = (nk3) ((pk3) obj).O.get(i);
                nk3 nk3Var2 = (nk3) arrayList.get(i2);
                TLRPC.Dialog dialog = nk3Var.c;
                int i3 = nk3Var.a;
                int i4 = nk3Var2.a;
                TLRPC.Dialog dialog2 = nk3Var2.c;
                if (i3 == i4) {
                    if (i3 == 0) {
                        if (dialog != null && dialog2 != null && dialog.id == dialog2.id && nk3Var.h == nk3Var2.h && nk3Var.f == nk3Var2.f && nk3Var.g == nk3Var2.g) {
                            return true;
                        }
                    } else if (i3 == 14) {
                        if (dialog != null && dialog2 != null && dialog.id == dialog2.id && dialog.isFolder == dialog2.isFolder) {
                            return true;
                        }
                    } else if (i3 == 4) {
                        TLRPC.RecentMeUrl recentMeUrl = nk3Var.d;
                        if (recentMeUrl != null && nk3Var2.d != null && (str = recentMeUrl.url) != null && str.equals(str)) {
                            return true;
                        }
                    } else if (i3 == 6) {
                        TLRPC.TL_contact tL_contact2 = nk3Var.e;
                        if (tL_contact2 != null && (tL_contact = nk3Var2.e) != null && tL_contact2.user_id == tL_contact.user_id) {
                            return true;
                        }
                    } else if (i3 == 5) {
                        if (nk3Var.j == nk3Var2.j) {
                            return true;
                        }
                    } else if (i3 != 10) {
                        return true;
                    }
                }
                return false;
            case 1:
                return ((Integer) arrayList.get(i)).equals(((h14) obj).n.get(i2));
            case 2:
                qc5 qc5Var = (qc5) obj;
                if (i >= arrayList.size() || i2 >= qc5Var.e.size()) {
                    return false;
                }
                return ((ed2) arrayList.get(i)).equals(qc5Var.e.get(i2));
            case 3:
                return Objects.equals(arrayList.get(i), ((g99) obj).n.get(i2));
            case 4:
                return ((Long) arrayList.get(i)).equals(((y3a) obj).w0.get(i2));
            default:
                if (((a3c) arrayList.get(i)).a() == ((a3c) ((z2c) obj).c.get(i2)).a()) {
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
                return this.b.size();
            case 1:
                return ((h14) obj).n.size();
            case 2:
                return ((qc5) obj).e.size();
            case 3:
                return ((g99) obj).n.size();
            case 4:
                return ((y3a) obj).w0.size();
            default:
                return ((z2c) obj).c.size();
        }
    }

    @Override
    public final int d() {
        byte b = this.a;
        ArrayList arrayList = this.b;
        switch (b) {
            case 0:
                return ((pk3) this.c).O.size();
            case 1:
                return arrayList.size();
            case 2:
                return arrayList.size();
            case 3:
                return arrayList.size();
            case 4:
                return arrayList.size();
            default:
                return arrayList.size();
        }
    }
}
