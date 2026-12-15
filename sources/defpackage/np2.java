package defpackage;

import android.os.Bundle;
import j$.util.Objects;
import java.util.Arrays;
import java.util.List;
public final class np2 {
    public static final String h;
    public static final String i;
    public static final String j;
    public static final String k;
    public static final String l;
    public static final String m;
    public static final String n;
    public final mia a;
    public final int b;
    public final int c;
    public final Bundle d;
    public final uu5 e;
    public final boolean f;
    public final Object g;

    static {
        String str = nmc.a;
        h = "0";
        i = "1";
        j = "2";
        k = "4";
        l = "5";
        m = "8";
        n = "9";
    }

    public np2(mia miaVar, int i2, int i3, Bundle bundle, boolean z, uu5 uu5Var, Object obj) {
        this.a = miaVar;
        this.b = i2;
        this.c = i3;
        this.d = new Bundle(bundle);
        this.f = z;
        this.e = uu5Var;
        this.g = obj;
    }

    public static boolean b(int i2, List list) {
        for (int i3 = 0; i3 < list.size(); i3++) {
            if (((np2) list.get(i3)).e.b(0) == i2) {
                return true;
            }
        }
        return false;
    }

    public static np2 c(mia miaVar) {
        int i2;
        String str = miaVar.b;
        Bundle bundle = miaVar.c;
        boolean z = true;
        int i3 = 0;
        if (str.startsWith("androidx.media3.session.PLAYER_COMMAND_")) {
            int parseInt = Integer.parseInt(str.substring(39));
            Object g = g(h(parseInt), bundle);
            mp2 mp2Var = new mp2();
            if (((mia) mp2Var.d) != null) {
                z = false;
            }
            k7f.e("sessionCommand is already set. Only one of sessionCommand and playerCommand should be set.", z);
            mp2Var.a = parseInt;
            mp2Var.g = k(h(parseInt), g);
            return mp2Var.a();
        }
        int parseInt2 = Integer.parseInt(str.substring(40));
        if (parseInt2 == 40010) {
            i2 = 5;
        } else {
            i2 = 0;
        }
        Object g2 = g(i2, bundle);
        mp2 mp2Var2 = new mp2();
        mia miaVar2 = new mia(parseInt2);
        if (mp2Var2.a != -1) {
            z = false;
        }
        k7f.e("playerCommands is already set. Only one of sessionCommand and playerCommand should be set.", z);
        mp2Var2.d = miaVar2;
        if (miaVar2.a == 40010) {
            i3 = 5;
        }
        mp2Var2.g = k(i3, g2);
        return mp2Var2.a();
    }

    public static ii9 f(List list) {
        int b;
        if (list.isEmpty()) {
            wu5 wu5Var = yu5.b;
            return ii9.e;
        }
        int i2 = -1;
        int i3 = -1;
        for (int i4 = 0; i4 < list.size(); i4++) {
            np2 np2Var = (np2) list.get(i4);
            boolean z = np2Var.f;
            uu5 uu5Var = np2Var.e;
            if (z && np2Var.a()) {
                int i5 = 0;
                while (true) {
                    if (i5 < uu5Var.b && (b = uu5Var.b(i5)) != 6) {
                        if (i2 == -1 && b == 2) {
                            i2 = i4;
                            break;
                        } else if (i3 == -1 && b == 3) {
                            i3 = i4;
                            break;
                        } else {
                            i5++;
                        }
                    }
                }
            }
        }
        vu5 p = yu5.p();
        if (i2 != -1) {
            p.c(((np2) list.get(i2)).d(2));
        }
        if (i3 != -1) {
            p.c(((np2) list.get(i3)).d(3));
        }
        for (int i6 = 0; i6 < list.size(); i6++) {
            np2 np2Var2 = (np2) list.get(i6);
            if (np2Var2.f && np2Var2.a() && i6 != i2 && i6 != i3 && np2Var2.e.a(6)) {
                p.c(np2Var2.d(6));
            }
        }
        return p.f();
    }

    public static Object g(int i2, Bundle bundle) {
        if (!bundle.containsKey("androidx.media3.session.CUSTOM_COMMAND_PARAMETER")) {
            return null;
        }
        switch (i2) {
            case 1:
                return Long.valueOf(bundle.getLong("androidx.media3.session.CUSTOM_COMMAND_PARAMETER"));
            case 2:
                return Integer.valueOf(bundle.getInt("androidx.media3.session.CUSTOM_COMMAND_PARAMETER"));
            case 3:
                return Boolean.valueOf(bundle.getBoolean("androidx.media3.session.CUSTOM_COMMAND_PARAMETER"));
            case 4:
                return Float.valueOf(bundle.getFloat("androidx.media3.session.CUSTOM_COMMAND_PARAMETER"));
            case 5:
                Bundle bundle2 = bundle.getBundle("androidx.media3.session.CUSTOM_COMMAND_PARAMETER");
                bundle2.getClass();
                return ub9.a(bundle2);
            case 6:
                Bundle bundle3 = bundle.getBundle("androidx.media3.session.CUSTOM_COMMAND_PARAMETER");
                bundle3.getClass();
                return kz6.a(10, bundle3);
            case 7:
                Bundle bundle4 = bundle.getBundle("androidx.media3.session.CUSTOM_COMMAND_PARAMETER");
                bundle4.getClass();
                return sz6.b(10, bundle4);
            case 8:
                Bundle bundle5 = bundle.getBundle("androidx.media3.session.CUSTOM_COMMAND_PARAMETER");
                bundle5.getClass();
                return icc.b(bundle5);
            default:
                return null;
        }
    }

    public static int h(int i2) {
        if (i2 != 1) {
            if (i2 == 5) {
                return 1;
            }
            if (i2 != 10) {
                if (i2 != 19) {
                    if (i2 != 24) {
                        if (i2 != 29) {
                            if (i2 == 31) {
                                return 6;
                            }
                            switch (i2) {
                                case 13:
                                    return 4;
                                case 14:
                                    return 3;
                                case 15:
                                    return 2;
                                default:
                                    return 0;
                            }
                        }
                        return 8;
                    }
                    return 4;
                }
                return 7;
            }
            return 2;
        }
        return 3;
    }

    public static boolean i(String str) {
        if (!str.startsWith("androidx.media3.session.PLAYER_COMMAND_") && !str.startsWith("androidx.media3.session.SESSION_COMMAND_")) {
            return false;
        }
        return true;
    }

    public static Object k(int i2, Object obj) {
        if (obj == null) {
            return null;
        }
        switch (i2) {
            case 1:
                if (obj instanceof Integer) {
                    obj = Long.valueOf(((Integer) obj).longValue());
                }
                k7f.e("Parameter has incorrect type.", obj instanceof Long);
                return obj;
            case 2:
                k7f.e("Parameter has incorrect type.", obj instanceof Integer);
                return obj;
            case 3:
                k7f.e("Parameter has incorrect type.", obj instanceof Boolean);
                return obj;
            case 4:
                if (obj instanceof Double) {
                    obj = Float.valueOf(((Double) obj).floatValue());
                }
                k7f.e("Parameter has incorrect type.", obj instanceof Float);
                return obj;
            case 5:
                k7f.e("Parameter has incorrect type.", obj instanceof ub9);
                return obj;
            case 6:
                k7f.e("Parameter has incorrect type.", obj instanceof kz6);
                return obj;
            case 7:
                k7f.e("Parameter has incorrect type.", obj instanceof sz6);
                return obj;
            case 8:
                k7f.e("Parameter has incorrect type.", obj instanceof icc);
                return obj;
            default:
                return null;
        }
    }

    public final boolean a() {
        Object obj = this.g;
        mia miaVar = this.a;
        if (miaVar != null) {
            int i2 = miaVar.a;
            if (i2 == 0) {
                return true;
            }
            if (i2 == 40010 && obj != null) {
                return true;
            }
            return false;
        }
        int i3 = this.b;
        if (i3 != 19) {
            if (i3 != 24) {
                if (i3 != 29 && i3 != 31) {
                    switch (i3) {
                        case 1:
                        case 2:
                        case 3:
                        case 4:
                        case 6:
                        case 7:
                        case 8:
                        case 9:
                        case 11:
                        case 12:
                        case 14:
                            break;
                        case 5:
                        case 10:
                        case 13:
                        case 15:
                            break;
                        default:
                            return false;
                    }
                }
            }
            return true;
        }
        if (obj != null) {
            return true;
        }
        return false;
    }

    public final np2 d(int i2) {
        String str;
        Bundle bundle = this.d;
        mia miaVar = this.a;
        if (miaVar != null && miaVar.a == 0) {
            uu5 uu5Var = new uu5(new int[]{i2}, 1);
            if (this.e.equals(uu5Var)) {
                return this;
            }
            return new np2(this.a, this.b, this.c, new Bundle(bundle), this.f, uu5Var, this.g);
        }
        Bundle bundle2 = Bundle.EMPTY;
        if (this.g != null) {
            bundle2 = new Bundle();
            l("androidx.media3.session.CUSTOM_COMMAND_PARAMETER", 10, bundle2);
        }
        if (miaVar != null) {
            str = "androidx.media3.session.SESSION_COMMAND_" + miaVar.a;
        } else {
            str = "androidx.media3.session.PLAYER_COMMAND_" + this.b;
        }
        return new np2(new mia(str, bundle2), -1, this.c, bundle, this.f, new uu5(new int[]{i2}, 1), null);
    }

    public final void e(xo8 xo8Var) {
        if (this.f) {
            Object obj = this.g;
            int i2 = this.b;
            if (i2 != 19) {
                if (i2 != 24) {
                    if (i2 != 29) {
                        if (i2 != 31) {
                            switch (i2) {
                                case 1:
                                    if (obj != null) {
                                        xo8Var.V(((Boolean) obj).booleanValue());
                                        return;
                                    } else {
                                        xo8Var.V(!xo8Var.s());
                                        return;
                                    }
                                case 2:
                                    xo8Var.a();
                                    return;
                                case 3:
                                    xo8Var.stop();
                                    return;
                                case 4:
                                    xo8Var.E();
                                    return;
                                case 5:
                                    if (obj != null) {
                                        xo8Var.g(((Long) obj).longValue());
                                        return;
                                    }
                                    return;
                                case 6:
                                    xo8Var.C();
                                    return;
                                case 7:
                                    xo8Var.S();
                                    return;
                                case 8:
                                    xo8Var.d0();
                                    return;
                                case 9:
                                    xo8Var.J0();
                                    return;
                                case 10:
                                    if (obj != null) {
                                        xo8Var.W(((Integer) obj).intValue());
                                        return;
                                    }
                                    return;
                                case 11:
                                    xo8Var.L0();
                                    return;
                                case 12:
                                    xo8Var.K0();
                                    return;
                                case 13:
                                    if (obj != null) {
                                        xo8Var.c(((Float) obj).floatValue());
                                        return;
                                    }
                                    return;
                                case 14:
                                    if (obj != null) {
                                        xo8Var.v(((Boolean) obj).booleanValue());
                                        return;
                                    } else {
                                        xo8Var.v(!xo8Var.F0());
                                        return;
                                    }
                                case 15:
                                    if (obj != null) {
                                        xo8Var.n0(((Integer) obj).intValue());
                                        return;
                                    }
                                    return;
                                default:
                                    return;
                            }
                        } else if (obj != null) {
                            xo8Var.q0((kz6) obj);
                        }
                    } else if (obj != null) {
                        xo8Var.M((icc) obj);
                    }
                } else if (obj != null) {
                    xo8Var.R(((Float) obj).floatValue());
                } else if (xo8Var.D() == 0.0f) {
                    xo8Var.a0();
                } else {
                    xo8Var.C0();
                }
            } else if (obj != null) {
                xo8Var.j0((sz6) obj);
            }
        }
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof np2) {
                np2 np2Var = (np2) obj;
                if (Objects.equals(this.a, np2Var.a) && this.b == np2Var.b && this.c == np2Var.c && this.f == np2Var.f && this.e.equals(np2Var.e) && Objects.equals(this.g, np2Var.g)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Objects.hash(this.a, Integer.valueOf(this.b), 0, Integer.valueOf(this.c), "", Boolean.valueOf(this.f), null, this.e, this.g);
    }

    public final Bundle j(int i2) {
        Bundle bundle = new Bundle();
        mia miaVar = this.a;
        if (miaVar != null) {
            bundle.putBundle(h, miaVar.a());
        }
        int i3 = this.b;
        if (i3 != -1) {
            bundle.putInt(i, i3);
        }
        int i4 = this.c;
        if (i4 != 0) {
            bundle.putInt(j, i4);
        }
        Bundle bundle2 = this.d;
        if (!bundle2.isEmpty()) {
            bundle.putBundle(k, bundle2);
        }
        boolean z = this.f;
        if (!z) {
            bundle.putBoolean(l, z);
        }
        uu5 uu5Var = this.e;
        if (uu5Var.b != 1 || uu5Var.b(0) != 6) {
            bundle.putIntArray(m, Arrays.copyOfRange(uu5Var.a, 0, uu5Var.b));
        }
        if (this.g != null) {
            l(n, i2, bundle);
        }
        return bundle;
    }

    public final void l(String str, int i2, Bundle bundle) {
        int h2;
        mia miaVar = this.a;
        if (miaVar != null) {
            if (miaVar.a == 40010) {
                h2 = 5;
            } else {
                h2 = 0;
            }
        } else {
            h2 = h(this.b);
        }
        Object obj = this.g;
        switch (h2) {
            case 1:
                bundle.putLong(str, ((Long) obj).longValue());
                return;
            case 2:
                bundle.putInt(str, ((Integer) obj).intValue());
                return;
            case 3:
                bundle.putBoolean(str, ((Boolean) obj).booleanValue());
                return;
            case 4:
                bundle.putFloat(str, ((Float) obj).floatValue());
                return;
            case 5:
                bundle.putBundle(str, ((ub9) obj).c());
                return;
            case 6:
                bundle.putBundle(str, ((kz6) obj).b(i2, false));
                return;
            case 7:
                bundle.putBundle(str, ((sz6) obj).c(i2));
                return;
            case 8:
                bundle.putBundle(str, ((icc) obj).c());
                return;
            default:
                return;
        }
    }
}
