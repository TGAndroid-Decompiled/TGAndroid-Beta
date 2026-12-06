package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class hh7 {
    public final boolean a;
    public final int b;
    public final ArrayList c = new ArrayList();
    public final qm6 d = new qm6();

    public hh7(int i, int i2) {
        this.a = i;
        this.b = i2;
    }

    public static defpackage.hh7 b(int r19, java.lang.String r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hh7.b(int, java.lang.String):hh7");
    }

    public static hh7 c(int i, TLRPC.TL_help_peerColors tL_help_peerColors) {
        boolean z;
        try {
            hh7 hh7Var = new hh7(i, tL_help_peerColors.hash);
            for (int i2 = 0; i2 < tL_help_peerColors.colors.size(); i2++) {
                gh7 b = gh7.b(tL_help_peerColors.colors.get(i2));
                if (b != null) {
                    if (b.c < 7 && i == 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    b.b = z;
                    if (!b.d) {
                        hh7Var.c.add(b);
                    }
                    hh7Var.d.k(b.c, b);
                }
            }
            return hh7Var;
        } catch (Exception e) {
            if4.g(e, true);
            return null;
        }
    }

    public final int a(int i, boolean z) {
        int i2 = 0;
        int i3 = 0;
        while (true) {
            ArrayList arrayList = this.c;
            if (i2 < arrayList.size()) {
                gh7 gh7Var = (gh7) arrayList.get(i2);
                if (!gh7Var.d && i >= gh7Var.l(z)) {
                    i3++;
                }
                i2++;
            } else {
                return i3;
            }
        }
    }

    public final gh7 d(int i) {
        return (gh7) this.d.f(i);
    }

    public final int e(boolean z) {
        int i = 0;
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.c;
            if (i < arrayList.size()) {
                gh7 gh7Var = (gh7) arrayList.get(i);
                if (!gh7Var.d) {
                    i2 = Math.max(i2, gh7Var.l(z));
                }
                i++;
            } else {
                return i2;
            }
        }
    }

    public final int f() {
        int i = 0;
        int e = e(false);
        while (true) {
            ArrayList arrayList = this.c;
            if (i < arrayList.size()) {
                gh7 gh7Var = (gh7) arrayList.get(i);
                if (!gh7Var.d) {
                    e = Math.min(e, gh7Var.e);
                }
                i++;
            } else {
                return e;
            }
        }
    }

    public final boolean g() {
        ArrayList arrayList;
        boolean z = true;
        int i = 0;
        boolean z2 = false;
        while (true) {
            arrayList = this.c;
            if (i >= arrayList.size()) {
                break;
            }
            if (((gh7) arrayList.get(i)).e > 0) {
                z = false;
            }
            if (((gh7) arrayList.get(i)).c < 7) {
                z2 = true;
            }
            i++;
        }
        boolean z3 = this.a;
        if (z3 && !z) {
            int size = arrayList.size();
            int i2 = 0;
            while (true) {
                if (i2 < size) {
                    Object obj = arrayList.get(i2);
                    i2++;
                    if (((gh7) obj).f > 0) {
                        z = false;
                        break;
                    }
                } else {
                    z = true;
                    break;
                }
            }
        }
        if (z || (!z3 && !z2)) {
            return true;
        }
        return false;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        int i = this.b;
        if (i != 0) {
            sb.append("@");
            sb.append(i);
            sb.append("^");
        }
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.c;
            if (i2 < arrayList.size()) {
                gh7 gh7Var = (gh7) arrayList.get(i2);
                if (i2 > 0) {
                    sb.append(";");
                }
                int[] iArr = gh7Var.h;
                int[] iArr2 = gh7Var.g;
                sb.append("#");
                if (gh7Var.d) {
                    sb.append("H");
                }
                if (gh7Var.e != 0 || gh7Var.f != 0) {
                    sb.append("[");
                    sb.append(gh7Var.e);
                    sb.append(",");
                    sb.append(gh7Var.f);
                    sb.append("]");
                }
                sb.append(gh7Var.c);
                sb.append("{");
                sb.append(iArr2[0]);
                if (iArr2[1] != iArr2[0]) {
                    sb.append(",");
                    sb.append(iArr2[1]);
                    int i3 = iArr2[2];
                    int i4 = iArr2[0];
                    if (i3 != i4 || iArr2[3] != i4) {
                        sb.append(",");
                        sb.append(iArr2[2]);
                        sb.append(",");
                        sb.append(iArr2[3]);
                        int i5 = iArr2[4];
                        int i6 = iArr2[0];
                        if (i5 != i6 || iArr2[5] != i6) {
                            sb.append(",");
                            sb.append(iArr2[4]);
                            sb.append(",");
                            sb.append(iArr2[5]);
                        }
                    }
                }
                if (iArr[0] != iArr2[0] || iArr[1] != iArr2[1] || iArr[2] != iArr2[2]) {
                    sb.append("@");
                    sb.append(iArr[0]);
                    if (iArr[1] != iArr[0]) {
                        sb.append(",");
                        sb.append(iArr[1]);
                        int i7 = iArr[2];
                        int i8 = iArr[0];
                        if (i7 != i8 || iArr[3] != i8) {
                            sb.append(",");
                            sb.append(iArr[2]);
                            sb.append(",");
                            sb.append(iArr[3]);
                            int i9 = iArr[4];
                            int i10 = iArr[0];
                            if (i9 != i10 || iArr[5] != i10) {
                                sb.append(",");
                                sb.append(iArr[4]);
                                sb.append(",");
                                sb.append(iArr[5]);
                            }
                        }
                    }
                }
                sb.append("}");
                i2++;
            } else {
                return sb.toString();
            }
        }
    }
}
