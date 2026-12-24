package defpackage;

import android.content.Context;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;
public abstract class rs6 {
    public static boolean a = false;
    public static int b = 1;
    public static final char[] c = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F', 'G', 'H', 'I', 'J', 'K', 'L', 'M', 'N', 'O', 'P', 'Q', 'R', 'S', 'T', 'U', 'V', 'W', 'X', 'Y', 'Z', ' ', '$', '%', '*', '+', '-', '.', '/', ':'};

    public static void a(bl0 bl0Var, StringBuilder sb, int i, boolean z) {
        while (i > 1) {
            if (bl0Var.a() >= 11) {
                int d = bl0Var.d(11);
                sb.append(g(d / 45));
                sb.append(g(d % 45));
                i -= 2;
            } else {
                throw js4.a();
            }
        }
        if (i == 1) {
            if (bl0Var.a() >= 6) {
                sb.append(g(bl0Var.d(6)));
            } else {
                throw js4.a();
            }
        }
        if (z) {
            for (int length = sb.length(); length < sb.length(); length++) {
                if (sb.charAt(length) == '%') {
                    if (length < sb.length() - 1) {
                        int i2 = length + 1;
                        if (sb.charAt(i2) == '%') {
                            sb.deleteCharAt(i2);
                        }
                    }
                    sb.setCharAt(length, (char) 29);
                }
            }
        }
    }

    public static void b(defpackage.bl0 r24, java.lang.StringBuilder r25, int r26, defpackage.sl1 r27, java.util.ArrayList r28) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rs6.b(bl0, java.lang.StringBuilder, int, sl1, java.util.ArrayList):void");
    }

    public static void c(bl0 bl0Var, StringBuilder sb, int i) {
        int i2;
        if (hpb.c != null) {
            if (i * 13 <= bl0Var.a()) {
                byte[] bArr = new byte[i << 1];
                int i3 = 0;
                while (i > 0) {
                    int d = bl0Var.d(13);
                    int i4 = ((d / 96) << 8) | (d % 96);
                    if (i4 < 2560) {
                        i2 = 41377;
                    } else {
                        i2 = 42657;
                    }
                    int i5 = i4 + i2;
                    bArr[i3] = (byte) ((i5 >> 8) & 255);
                    bArr[i3 + 1] = (byte) (i5 & 255);
                    i3 += 2;
                    i--;
                }
                sb.append(new String(bArr, hpb.c));
                return;
            }
            throw js4.a();
        }
        throw js4.a();
    }

    public static void d(bl0 bl0Var, StringBuilder sb, int i) {
        int i2;
        if (hpb.b != null) {
            if (i * 13 <= bl0Var.a()) {
                byte[] bArr = new byte[i << 1];
                int i3 = 0;
                while (i > 0) {
                    int d = bl0Var.d(13);
                    int i4 = ((d / 192) << 8) | (d % 192);
                    if (i4 < 7936) {
                        i2 = 33088;
                    } else {
                        i2 = 49472;
                    }
                    int i5 = i4 + i2;
                    bArr[i3] = (byte) (i5 >> 8);
                    bArr[i3 + 1] = (byte) i5;
                    i3 += 2;
                    i--;
                }
                sb.append(new String(bArr, hpb.b));
                return;
            }
            throw js4.a();
        }
        throw js4.a();
    }

    public static void e(bl0 bl0Var, StringBuilder sb, int i) {
        while (i >= 3) {
            if (bl0Var.a() >= 10) {
                int d = bl0Var.d(10);
                if (d < 1000) {
                    sb.append(g(d / 100));
                    sb.append(g((d / 10) % 10));
                    sb.append(g(d % 10));
                    i -= 3;
                } else {
                    throw js4.a();
                }
            } else {
                throw js4.a();
            }
        }
        if (i == 2) {
            if (bl0Var.a() >= 7) {
                int d2 = bl0Var.d(7);
                if (d2 < 100) {
                    sb.append(g(d2 / 10));
                    sb.append(g(d2 % 10));
                    return;
                }
                throw js4.a();
            }
            throw js4.a();
        } else if (i == 1) {
            if (bl0Var.a() >= 4) {
                int d3 = bl0Var.d(4);
                if (d3 < 10) {
                    sb.append(g(d3));
                    return;
                }
                throw js4.a();
            }
            throw js4.a();
        }
    }

    public static synchronized int f(Context context) {
        String str;
        synchronized (rs6.class) {
            saf.i(context, "Context is null");
            Log.d("rs6", "preferredRenderer: null");
            if (a) {
                return 0;
            }
            try {
                lce a2 = hkf.a(context);
                try {
                    nud Z = a2.Z();
                    saf.h(Z);
                    l9e.a = Z;
                    r0f b0 = a2.b0();
                    if (j7e.a == null) {
                        saf.i(b0, "delegate must not be null");
                        j7e.a = b0;
                    }
                    a = true;
                    try {
                        Parcel Q = a2.Q(a2.R(), 9);
                        int readInt = Q.readInt();
                        Q.recycle();
                        if (readInt == 2) {
                            b = 2;
                        }
                        o08 o08Var = new o08(context);
                        Parcel R = a2.R();
                        xzd.c(R, o08Var);
                        R.writeInt(0);
                        a2.V(R, 10);
                    } catch (RemoteException e) {
                        Log.e("rs6", "Failed to retrieve renderer type or log initialization.", e);
                    }
                    int i = b;
                    if (i != 1) {
                        if (i != 2) {
                            str = "null";
                        } else {
                            str = "LATEST";
                        }
                    } else {
                        str = "LEGACY";
                    }
                    Log.d("rs6", "loadedRenderer: ".concat(str));
                    return 0;
                } catch (RemoteException e2) {
                    throw new RuntimeException(e2);
                }
            } catch (h75 e3) {
                return e3.a;
            }
        }
    }

    public static char g(int i) {
        if (i < 45) {
            return c[i];
        }
        throw js4.a();
    }
}
