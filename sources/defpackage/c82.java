package defpackage;

import j$.util.Objects;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class c82 extends x4f {
    public final byte a;
    public final Object b;
    public final Object c;

    public c82(Object[] objArr, Object[] objArr2) {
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
                if (((kp3) ((mp3) obj2).R.get(i)).a != ((kp3) ((ArrayList) obj).get(i2)).a) {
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
                if ((obj3 instanceof q15) && (obj4 instanceof q15)) {
                    return ((q15) obj3).d((q15) obj4);
                }
                if (obj3 == obj4) {
                    return true;
                }
                if ((obj3 instanceof Integer) && obj3.equals(obj4)) {
                    return true;
                }
                return false;
            case 1:
                kp3 kp3Var = (kp3) ((mp3) obj).R.get(i);
                kp3 kp3Var2 = (kp3) ((ArrayList) obj2).get(i2);
                TLRPC.Dialog dialog = kp3Var.c;
                int i3 = kp3Var.a;
                int i4 = kp3Var2.a;
                TLRPC.Dialog dialog2 = kp3Var2.c;
                if (i3 == i4) {
                    if (i3 == 0) {
                        if (dialog != null && dialog2 != null && dialog.id == dialog2.id && kp3Var.h == kp3Var2.h && kp3Var.f == kp3Var2.f && kp3Var.g == kp3Var2.g) {
                            return true;
                        }
                    } else if (i3 == 14) {
                        if (dialog != null && dialog2 != null && dialog.id == dialog2.id && dialog.isFolder == dialog2.isFolder) {
                            return true;
                        }
                    } else if (i3 == 4) {
                        TLRPC.RecentMeUrl recentMeUrl = kp3Var.d;
                        if (recentMeUrl != null && kp3Var2.d != null && (str = recentMeUrl.url) != null && str.equals(str)) {
                            return true;
                        }
                    } else if (i3 == 6) {
                        TLRPC.TL_contact tL_contact2 = kp3Var.e;
                        if (tL_contact2 != null && (tL_contact = kp3Var2.e) != null && tL_contact2.user_id == tL_contact.user_id) {
                            return true;
                        }
                    } else if (i3 == 5) {
                        if (kp3Var.j == kp3Var2.j) {
                            return true;
                        }
                    } else if (i3 != 10) {
                        return true;
                    }
                }
                return false;
            case 2:
                return ((Integer) ((ArrayList) obj2).get(i)).equals(((t64) obj).n.get(i2));
            case 3:
                if (((Long) ((ArrayList) obj2).get(i)).longValue() == ((y45) ((c55) obj).m1.get(i2)).a) {
                    return true;
                }
                return false;
            case 4:
                ym5 ym5Var = (ym5) obj;
                ArrayList arrayList = (ArrayList) obj2;
                if (i >= arrayList.size() || i2 >= ym5Var.e.size()) {
                    return false;
                }
                return ((cg2) arrayList.get(i)).equals(ym5Var.e.get(i2));
            case 5:
                return Objects.equals(((ArrayList) obj2).get(i), ((wm9) obj).n.get(i2));
            case 6:
                return ((Long) ((ArrayList) obj2).get(i)).equals(((iia) obj).z0.get(i2));
            default:
                if (((bjc) ((ArrayList) obj2).get(i)).a() == ((bjc) ((ajc) obj).c.get(i2)).a()) {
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
                return ((t64) obj).n.size();
            case 3:
                return ((c55) obj).m1.size();
            case 4:
                return ((ym5) obj).e.size();
            case 5:
                return ((wm9) obj).n.size();
            case 6:
                return ((iia) obj).z0.size();
            default:
                return ((ajc) obj).c.size();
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
                return ((mp3) this.c).R.size();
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

    public c82(Object obj, ArrayList arrayList, byte b) {
        this.a = b;
        this.c = obj;
        this.b = arrayList;
    }
}
