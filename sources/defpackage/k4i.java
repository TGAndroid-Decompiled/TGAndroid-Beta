package defpackage;

import android.location.Location;
import android.os.Parcel;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.ShortBuffer;
import java.util.TreeMap;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
public final class k4i implements ps2, xh9, dye, j55, wy2, k50, m59, oef, ug4, y33 {
    public static k4i J;
    public static k4i b;
    public final byte a;
    public static final k4i c = new k4i((byte) 1);
    public static final k4i d = new k4i((byte) 2);
    public static final k4i e = new k4i((byte) 3);
    public static final k4i f = new k4i((byte) 4);
    public static final k4i h = new k4i((byte) 5);
    public static final k4i n = new k4i((byte) 6);
    public static final k4i r = new k4i((byte) 7);
    public static final k4i s = new k4i((byte) 8);
    public static final k4i w = new k4i((byte) 9);
    public static final k4i x = new k4i((byte) 10);
    public static final k4i y = new k4i((byte) 11);
    public static final k4i H = new k4i((byte) 12);
    public static final k4i I = new k4i((byte) 13);

    public k4i() {
        this.a = (byte) 25;
        new TreeMap(String.CASE_INSENSITIVE_ORDER).clear();
    }

    public static ch6 e(bh6 bh6Var, ne neVar) {
        IOException iOException = (IOException) neVar.c;
        if (iOException instanceof ap5) {
            int i = ((ap5) iOException).c;
            if (i == 403 || i == 404 || i == 410 || i == 416 || i == 500 || i == 503) {
                if (!bh6Var.e) {
                    if (bh6Var.a(1)) {
                        return new ch6(1, 300000L);
                    }
                    if (bh6Var.a(2)) {
                        return new ch6(2, 60000L);
                    }
                    return null;
                } else if (bh6Var.a(2)) {
                    return new ch6(2, 60000L);
                } else {
                    if (bh6Var.a(1)) {
                        return new ch6(1, 300000L);
                    }
                    return null;
                }
            }
            return null;
        }
        return null;
    }

    public static long g(ne neVar) {
        for (Throwable th = (IOException) neVar.c; th != null; th = th.getCause()) {
            if (!(th instanceof c78) && !(th instanceof FileNotFoundException) && !(th instanceof xo5) && !(th instanceof lh6)) {
                if ((th instanceof k93) && ((k93) th).a == 2008) {
                    return -9223372036854775807L;
                }
            } else {
                return -9223372036854775807L;
            }
        }
        return Math.min((neVar.b - 1) * 1000, 5000);
    }

    public static short h(short s2, short s3) {
        int i;
        int i2 = s2 + 32768;
        int i3 = s3 + 32768;
        int i4 = 65535;
        if (i2 >= 32768 && i3 >= 32768) {
            i = (((i2 + i3) << 1) - ((i2 * i3) / 32768)) - 65535;
        } else {
            i = (i2 * i3) / 32768;
        }
        if (i != 65536) {
            i4 = i;
        }
        return (short) (i4 - 32768);
    }

    public static synchronized void k() {
        synchronized (k4i.class) {
            if (b == null) {
                b = new k4i((byte) 0);
            }
        }
    }

    @Override
    public final int F1(int i, int i2, int i3) {
        switch (this.a) {
            case 19:
                return i / 2;
            default:
                return i << 1;
        }
    }

    @Override
    public final void I0(ShortBuffer shortBuffer, int i, ShortBuffer shortBuffer2, int i2) {
        int i3 = 0;
        switch (this.a) {
            case 19:
                int min = Math.min(shortBuffer.remaining() / 2, shortBuffer2.remaining());
                while (i3 < min) {
                    shortBuffer2.put(h(shortBuffer.get(), shortBuffer.get()));
                    i3++;
                }
                return;
            default:
                int min2 = Math.min(shortBuffer.remaining(), shortBuffer2.remaining() / 2);
                while (i3 < min2) {
                    short s2 = shortBuffer.get();
                    shortBuffer2.put(s2);
                    shortBuffer2.put(s2);
                    i3++;
                }
                return;
        }
    }

    @Override
    public final kef L0(Class cls, z33 z33Var) {
        z33Var.getClass();
        return new ev4(true);
    }

    @Override
    public final void accept(Object obj, Object obj2) {
        sc4[] sc4VarArr;
        vpg vpgVar = (vpg) obj;
        TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj2;
        m66 m66Var = new m66(Long.MAX_VALUE, 0, false, null, null);
        yoh yohVar = vpgVar.B;
        sc4 sc4Var = null;
        if (yohVar == null) {
            sc4VarArr = null;
        } else {
            sc4VarArr = yohVar.b;
        }
        if (sc4VarArr != null) {
            int length = sc4VarArr.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    break;
                }
                sc4 sc4Var2 = sc4VarArr[i];
                if ("get_last_location_with_request".equals(sc4Var2.a)) {
                    sc4Var = sc4Var2;
                    break;
                }
                i++;
            }
            if (sc4Var != null && sc4Var.b() >= 1) {
                b5i b5iVar = (b5i) vpgVar.k();
                nmg nmgVar = new nmg(taskCompletionSource, (byte) 0);
                Parcel R = b5iVar.R();
                int i2 = xig.a;
                R.writeInt(1);
                m66Var.writeToParcel(R, 0);
                xig.c(R, nmgVar);
                b5iVar.V(R, 82);
                return;
            }
        }
        b5i b5iVar2 = (b5i) vpgVar.k();
        Parcel R2 = b5iVar2.R();
        Parcel obtain = Parcel.obtain();
        try {
            try {
                b5iVar2.b.transact(7, R2, obtain, 0);
                obtain.readException();
                R2.recycle();
                obtain.recycle();
                taskCompletionSource.setResult((Location) xig.a(obtain, Location.CREATOR));
            } catch (RuntimeException e2) {
                obtain.recycle();
                throw e2;
            }
        } catch (Throwable th) {
            R2.recycle();
            throw th;
        }
    }

    @Override
    public final Object apply(Object obj) {
        return (byte[]) obj;
    }

    @Override
    public final String b() {
        return null;
    }

    public final pxh c(dt4 dt4Var) {
        String str = dt4Var.t;
        if (str != null) {
            char c2 = 65535;
            switch (str.hashCode()) {
                case -1354451219:
                    if (str.equals("application/vnd.dvb.ait")) {
                        c2 = 0;
                        break;
                    }
                    break;
                case -1348231605:
                    if (str.equals("application/x-icy")) {
                        c2 = 1;
                        break;
                    }
                    break;
                case -1248341703:
                    if (str.equals("application/id3")) {
                        c2 = 2;
                        break;
                    }
                    break;
                case 1154383568:
                    if (str.equals("application/x-emsg")) {
                        c2 = 3;
                        break;
                    }
                    break;
                case 1652648887:
                    if (str.equals("application/x-scte35")) {
                        c2 = 4;
                        break;
                    }
                    break;
            }
            switch (c2) {
                case 0:
                    return new ct((byte) 0);
                case 1:
                    return new es5();
                case 2:
                    return new js5(null);
                case 3:
                    return new ct((byte) 1);
                case 4:
                    return new exa();
            }
        }
        ji6.l(h50.i("Attempted to create decoder for unsupported MIME type: ", str));
        return null;
    }

    public final java.lang.Object d(java.io.FileOutputStream r10, defpackage.uy2 r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.k4i.d(java.io.FileOutputStream, uy2):java.lang.Object");
    }

    public final int f(int i) {
        if (i == 7) {
            return 6;
        }
        return 3;
    }

    @Override
    public final Object mo6get() {
        return new bl5(Executors.newSingleThreadExecutor(), (byte) 1);
    }

    public final java.lang.Object i(java.util.List r6, defpackage.r93 r7, defpackage.vy2 r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.k4i.i(java.util.List, r93, vy2):java.lang.Object");
    }

    public final boolean j(dt4 dt4Var) {
        String str = dt4Var.t;
        if (!"application/id3".equals(str) && !"application/x-emsg".equals(str) && !"application/x-scte35".equals(str) && !"application/x-icy".equals(str) && !"application/vnd.dvb.ait".equals(str)) {
            return false;
        }
        return true;
    }

    @Override
    public final kef q1(ek2 ek2Var, z33 z33Var) {
        return emb.a(this, ek2Var, z33Var);
    }

    @Override
    public final Object r0(un2 un2Var) {
        Object i = un2Var.i(new z89(mf0.class, Executor.class));
        i.getClass();
        return new v84((Executor) i);
    }

    public k4i(byte b2) {
        this.a = b2;
    }

    @Override
    public final void C() {
    }

    @Override
    public final void E0() {
    }

    @Override
    public final void a() {
    }

    @Override
    public final void I(m55 m55Var) {
    }
}
