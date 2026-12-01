package defpackage;

import j$.util.Objects;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class h62 extends poe {
    public final byte a;
    public final Object b;
    public final Object c;

    public h62(Object[] objArr, Object[] objArr2) {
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
                if (((hl3) ((jl3) obj2).O.get(i)).a != ((hl3) ((ArrayList) obj).get(i2)).a) {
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
                if ((obj3 instanceof kv4) && (obj4 instanceof kv4)) {
                    kv4 kv4Var = (kv4) obj3;
                    kv4 kv4Var2 = (kv4) obj4;
                    if (kv4Var.a == kv4Var2.a && kv4Var.c == kv4Var2.c) {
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
                hl3 hl3Var = (hl3) ((jl3) obj).O.get(i);
                hl3 hl3Var2 = (hl3) ((ArrayList) obj2).get(i2);
                TLRPC.Dialog dialog = hl3Var.c;
                int i3 = hl3Var.a;
                int i4 = hl3Var2.a;
                TLRPC.Dialog dialog2 = hl3Var2.c;
                if (i3 == i4) {
                    if (i3 == 0) {
                        if (dialog != null && dialog2 != null && dialog.id == dialog2.id && hl3Var.h == hl3Var2.h && hl3Var.f == hl3Var2.f && hl3Var.g == hl3Var2.g) {
                            return true;
                        }
                    } else if (i3 == 14) {
                        if (dialog != null && dialog2 != null && dialog.id == dialog2.id && dialog.isFolder == dialog2.isFolder) {
                            return true;
                        }
                    } else if (i3 == 4) {
                        TLRPC.RecentMeUrl recentMeUrl = hl3Var.d;
                        if (recentMeUrl != null && hl3Var2.d != null && (str = recentMeUrl.url) != null && str.equals(str)) {
                            return true;
                        }
                    } else if (i3 == 6) {
                        TLRPC.TL_contact tL_contact2 = hl3Var.e;
                        if (tL_contact2 != null && (tL_contact = hl3Var2.e) != null && tL_contact2.user_id == tL_contact.user_id) {
                            return true;
                        }
                    } else if (i3 == 5) {
                        if (hl3Var.j == hl3Var2.j) {
                            return true;
                        }
                    } else if (i3 != 10) {
                        return true;
                    }
                }
                return false;
            case 2:
                return ((Integer) ((ArrayList) obj2).get(i)).equals(((g24) obj).n.get(i2));
            case 3:
                se5 se5Var = (se5) obj;
                ArrayList arrayList = (ArrayList) obj2;
                if (i >= arrayList.size() || i2 >= se5Var.e.size()) {
                    return false;
                }
                return ((zd2) arrayList.get(i)).equals(se5Var.e.get(i2));
            case 4:
                return Objects.equals(((ArrayList) obj2).get(i), ((lb9) obj).n.get(i2));
            case 5:
                return ((Long) ((ArrayList) obj2).get(i)).equals(((e6a) obj).w0.get(i2));
            default:
                if (((j5c) ((ArrayList) obj2).get(i)).a() == ((j5c) ((i5c) obj).c.get(i2)).a()) {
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
                return ((g24) obj).n.size();
            case 3:
                return ((se5) obj).e.size();
            case 4:
                return ((lb9) obj).n.size();
            case 5:
                return ((e6a) obj).w0.size();
            default:
                return ((i5c) obj).c.size();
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
                return ((jl3) this.c).O.size();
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

    public h62(Object obj, ArrayList arrayList, byte b) {
        this.a = b;
        this.c = obj;
        this.b = arrayList;
    }
}
