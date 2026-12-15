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
    public final jia a;
    public final int b;
    public final int c;
    public final Bundle d;
    public final su5 e;
    public final boolean f;
    public final Object g;

    static {
        String str = gmc.a;
        h = "0";
        i = "1";
        j = "2";
        k = "4";
        l = "5";
        m = "8";
        n = "9";
    }

    public np2(jia jiaVar, int i2, int i3, Bundle bundle, boolean z, su5 su5Var, Object obj) {
        this.a = jiaVar;
        this.b = i2;
        this.c = i3;
        this.d = new Bundle(bundle);
        this.f = z;
        this.e = su5Var;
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

    public static np2 c(jia jiaVar) {
        int i2;
        String str = jiaVar.b;
        Bundle bundle = jiaVar.c;
        boolean z = true;
        int i3 = 0;
        if (str.startsWith("androidx.media3.session.PLAYER_COMMAND_")) {
            int parseInt = Integer.parseInt(str.substring(39));
            Object g = g(h(parseInt), bundle);
            mp2 mp2Var = new mp2();
            if (((jia) mp2Var.d) != null) {
                z = false;
            }
            a7f.e("sessionCommand is already set. Only one of sessionCommand and playerCommand should be set.", z);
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
        jia jiaVar2 = new jia(parseInt2);
        if (mp2Var2.a != -1) {
            z = false;
        }
        a7f.e("playerCommands is already set. Only one of sessionCommand and playerCommand should be set.", z);
        mp2Var2.d = jiaVar2;
        if (jiaVar2.a == 40010) {
            i3 = 5;
        }
        mp2Var2.g = k(i3, g2);
        return mp2Var2.a();
    }

    public static fi9 f(List list) {
        int b;
        if (list.isEmpty()) {
            uu5 uu5Var = wu5.b;
            return fi9.e;
        }
        int i2 = -1;
        int i3 = -1;
        for (int i4 = 0; i4 < list.size(); i4++) {
            np2 np2Var = (np2) list.get(i4);
            boolean z = np2Var.f;
            su5 su5Var = np2Var.e;
            if (z && np2Var.a()) {
                int i5 = 0;
                while (true) {
                    if (i5 < su5Var.b && (b = su5Var.b(i5)) != 6) {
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
        tu5 p = wu5.p();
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
                return rb9.a(bundle2);
            case 6:
                Bundle bundle3 = bundle.getBundle("androidx.media3.session.CUSTOM_COMMAND_PARAMETER");
                bundle3.getClass();
                return hz6.a(10, bundle3);
            case 7:
                Bundle bundle4 = bundle.getBundle("androidx.media3.session.CUSTOM_COMMAND_PARAMETER");
                bundle4.getClass();
                return pz6.b(10, bundle4);
            case 8:
                Bundle bundle5 = bundle.getBundle("androidx.media3.session.CUSTOM_COMMAND_PARAMETER");
                bundle5.getClass();
                return bcc.b(bundle5);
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
                a7f.e("Parameter has incorrect type.", obj instanceof Long);
                return obj;
            case 2:
                a7f.e("Parameter has incorrect type.", obj instanceof Integer);
                return obj;
            case 3:
                a7f.e("Parameter has incorrect type.", obj instanceof Boolean);
                return obj;
            case 4:
                if (obj instanceof Double) {
                    obj = Float.valueOf(((Double) obj).floatValue());
                }
                a7f.e("Parameter has incorrect type.", obj instanceof Float);
                return obj;
            case 5:
                a7f.e("Parameter has incorrect type.", obj instanceof rb9);
                return obj;
            case 6:
                a7f.e("Parameter has incorrect type.", obj instanceof hz6);
                return obj;
            case 7:
                a7f.e("Parameter has incorrect type.", obj instanceof pz6);
                return obj;
            case 8:
                a7f.e("Parameter has incorrect type.", obj instanceof bcc);
                return obj;
            default:
                return null;
        }
    }

    public final boolean a() {
        Object obj = this.g;
        jia jiaVar = this.a;
        if (jiaVar != null) {
            int i2 = jiaVar.a;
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
        jia jiaVar = this.a;
        if (jiaVar != null && jiaVar.a == 0) {
            su5 su5Var = new su5(new int[]{i2}, 1);
            if (this.e.equals(su5Var)) {
                return this;
            }
            return new np2(this.a, this.b, this.c, new Bundle(bundle), this.f, su5Var, this.g);
        }
        Bundle bundle2 = Bundle.EMPTY;
        if (this.g != null) {
            bundle2 = new Bundle();
            l("androidx.media3.session.CUSTOM_COMMAND_PARAMETER", 10, bundle2);
        }
        if (jiaVar != null) {
            str = "androidx.media3.session.SESSION_COMMAND_" + jiaVar.a;
        } else {
            str = "androidx.media3.session.PLAYER_COMMAND_" + this.b;
        }
        return new np2(new jia(str, bundle2), -1, this.c, bundle, this.f, new su5(new int[]{i2}, 1), null);
    }

    public final void e(uo8 uo8Var) {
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
                                        uo8Var.V(((Boolean) obj).booleanValue());
                                        return;
                                    } else {
                                        uo8Var.V(!uo8Var.s());
                                        return;
                                    }
                                case 2:
                                    uo8Var.a();
                                    return;
                                case 3:
                                    uo8Var.stop();
                                    return;
                                case 4:
                                    uo8Var.E();
                                    return;
                                case 5:
                                    if (obj != null) {
                                        uo8Var.g(((Long) obj).longValue());
                                        return;
                                    }
                                    return;
                                case 6:
                                    uo8Var.C();
                                    return;
                                case 7:
                                    uo8Var.S();
                                    return;
                                case 8:
                                    uo8Var.d0();
                                    return;
                                case 9:
                                    uo8Var.J0();
                                    return;
                                case 10:
                                    if (obj != null) {
                                        uo8Var.W(((Integer) obj).intValue());
                                        return;
                                    }
                                    return;
                                case 11:
                                    uo8Var.L0();
                                    return;
                                case 12:
                                    uo8Var.K0();
                                    return;
                                case 13:
                                    if (obj != null) {
                                        uo8Var.c(((Float) obj).floatValue());
                                        return;
                                    }
                                    return;
                                case 14:
                                    if (obj != null) {
                                        uo8Var.v(((Boolean) obj).booleanValue());
                                        return;
                                    } else {
                                        uo8Var.v(!uo8Var.F0());
                                        return;
                                    }
                                case 15:
                                    if (obj != null) {
                                        uo8Var.n0(((Integer) obj).intValue());
                                        return;
                                    }
                                    return;
                                default:
                                    return;
                            }
                        } else if (obj != null) {
                            uo8Var.q0((hz6) obj);
                        }
                    } else if (obj != null) {
                        uo8Var.M((bcc) obj);
                    }
                } else if (obj != null) {
                    uo8Var.R(((Float) obj).floatValue());
                } else if (uo8Var.D() == 0.0f) {
                    uo8Var.a0();
                } else {
                    uo8Var.C0();
                }
            } else if (obj != null) {
                uo8Var.j0((pz6) obj);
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
        jia jiaVar = this.a;
        if (jiaVar != null) {
            bundle.putBundle(h, jiaVar.a());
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
        su5 su5Var = this.e;
        if (su5Var.b != 1 || su5Var.b(0) != 6) {
            bundle.putIntArray(m, Arrays.copyOfRange(su5Var.a, 0, su5Var.b));
        }
        if (this.g != null) {
            l(n, i2, bundle);
        }
        return bundle;
    }

    public final void l(String str, int i2, Bundle bundle) {
        int h2;
        jia jiaVar = this.a;
        if (jiaVar != null) {
            if (jiaVar.a == 40010) {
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
                bundle.putBundle(str, ((rb9) obj).c());
                return;
            case 6:
                bundle.putBundle(str, ((hz6) obj).b(i2, false));
                return;
            case 7:
                bundle.putBundle(str, ((pz6) obj).c(i2));
                return;
            case 8:
                bundle.putBundle(str, ((bcc) obj).c());
                return;
            default:
                return;
        }
    }
}
