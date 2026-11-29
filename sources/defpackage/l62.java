package defpackage;

import j$.util.Objects;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class l62 extends eme {
    public final byte a;
    public final Object b;
    public final Object c;

    public l62(Object[] objArr, Object[] objArr2) {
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
                if (((kl3) ((ml3) obj2).O.get(i)).a != ((kl3) ((ArrayList) obj).get(i2)).a) {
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
                if ((obj3 instanceof ou4) && (obj4 instanceof ou4)) {
                    ou4 ou4Var = (ou4) obj3;
                    ou4 ou4Var2 = (ou4) obj4;
                    if (ou4Var.a == ou4Var2.a && ou4Var.c == ou4Var2.c) {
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
                kl3 kl3Var = (kl3) ((ml3) obj).O.get(i);
                kl3 kl3Var2 = (kl3) ((ArrayList) obj2).get(i2);
                TLRPC.Dialog dialog = kl3Var.c;
                int i3 = kl3Var.a;
                int i4 = kl3Var2.a;
                TLRPC.Dialog dialog2 = kl3Var2.c;
                if (i3 == i4) {
                    if (i3 == 0) {
                        if (dialog != null && dialog2 != null && dialog.id == dialog2.id && kl3Var.h == kl3Var2.h && kl3Var.f == kl3Var2.f && kl3Var.g == kl3Var2.g) {
                            return true;
                        }
                    } else if (i3 == 14) {
                        if (dialog != null && dialog2 != null && dialog.id == dialog2.id && dialog.isFolder == dialog2.isFolder) {
                            return true;
                        }
                    } else if (i3 == 4) {
                        TLRPC.RecentMeUrl recentMeUrl = kl3Var.d;
                        if (recentMeUrl != null && kl3Var2.d != null && (str = recentMeUrl.url) != null && str.equals(str)) {
                            return true;
                        }
                    } else if (i3 == 6) {
                        TLRPC.TL_contact tL_contact2 = kl3Var.e;
                        if (tL_contact2 != null && (tL_contact = kl3Var2.e) != null && tL_contact2.user_id == tL_contact.user_id) {
                            return true;
                        }
                    } else if (i3 == 5) {
                        if (kl3Var.j == kl3Var2.j) {
                            return true;
                        }
                    } else if (i3 != 10) {
                        return true;
                    }
                }
                return false;
            case 2:
                return ((Integer) ((ArrayList) obj2).get(i)).equals(((d24) obj).n.get(i2));
            case 3:
                md5 md5Var = (md5) obj;
                ArrayList arrayList = (ArrayList) obj2;
                if (i >= arrayList.size() || i2 >= md5Var.e.size()) {
                    return false;
                }
                return ((ce2) arrayList.get(i)).equals(md5Var.e.get(i2));
            case 4:
                return Objects.equals(((ArrayList) obj2).get(i), ((p99) obj).n.get(i2));
            case 5:
                return ((Long) ((ArrayList) obj2).get(i)).equals(((g4a) obj).w0.get(i2));
            default:
                if (((k3c) ((ArrayList) obj2).get(i)).a() == ((k3c) ((j3c) obj).c.get(i2)).a()) {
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
                return ((d24) obj).n.size();
            case 3:
                return ((md5) obj).e.size();
            case 4:
                return ((p99) obj).n.size();
            case 5:
                return ((g4a) obj).w0.size();
            default:
                return ((j3c) obj).c.size();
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
                return ((ml3) this.c).O.size();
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

    public l62(Object obj, ArrayList arrayList, byte b) {
        this.a = b;
        this.c = obj;
        this.b = arrayList;
    }
}
