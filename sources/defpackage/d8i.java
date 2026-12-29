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
public final class d8i implements qs2, pj9, g1f, k55, yy2, k50, e79, lif, vg4, z33 {
    public static d8i J;
    public static d8i b;
    public final byte a;
    public static final d8i c = new d8i((byte) 1);
    public static final d8i d = new d8i((byte) 2);
    public static final d8i e = new d8i((byte) 3);
    public static final d8i f = new d8i((byte) 4);
    public static final d8i h = new d8i((byte) 5);
    public static final d8i n = new d8i((byte) 6);
    public static final d8i r = new d8i((byte) 7);
    public static final d8i s = new d8i((byte) 8);
    public static final d8i w = new d8i((byte) 9);
    public static final d8i x = new d8i((byte) 10);
    public static final d8i y = new d8i((byte) 11);
    public static final d8i H = new d8i((byte) 12);
    public static final d8i I = new d8i((byte) 13);

    public d8i() {
        this.a = (byte) 25;
        new TreeMap(String.CASE_INSENSITIVE_ORDER).clear();
    }

    public static gh6 e(fh6 fh6Var, ne neVar) {
        IOException iOException = (IOException) neVar.c;
        if (iOException instanceof cp5) {
            int i = ((cp5) iOException).c;
            if (i == 403 || i == 404 || i == 410 || i == 416 || i == 500 || i == 503) {
                if (!fh6Var.e) {
                    if (fh6Var.a(1)) {
                        return new gh6(1, 300000L);
                    }
                    if (fh6Var.a(2)) {
                        return new gh6(2, 60000L);
                    }
                    return null;
                } else if (fh6Var.a(2)) {
                    return new gh6(2, 60000L);
                } else {
                    if (fh6Var.a(1)) {
                        return new gh6(1, 300000L);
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
            if (!(th instanceof u88) && !(th instanceof FileNotFoundException) && !(th instanceof zo5) && !(th instanceof ph6)) {
                if ((th instanceof l93) && ((l93) th).a == 2008) {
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
        synchronized (d8i.class) {
            if (b == null) {
                b = new d8i((byte) 0);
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
    public final hif M0(Class cls, a43 a43Var) {
        a43Var.getClass();
        return new fv4(true);
    }

    @Override
    public final void accept(Object obj, Object obj2) {
        tc4[] tc4VarArr;
        qtg qtgVar = (qtg) obj;
        TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj2;
        p66 p66Var = new p66(Long.MAX_VALUE, 0, false, null, null);
        ssh sshVar = qtgVar.B;
        tc4 tc4Var = null;
        if (sshVar == null) {
            tc4VarArr = null;
        } else {
            tc4VarArr = sshVar.b;
        }
        if (tc4VarArr != null) {
            int length = tc4VarArr.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    break;
                }
                tc4 tc4Var2 = tc4VarArr[i];
                if ("get_last_location_with_request".equals(tc4Var2.a)) {
                    tc4Var = tc4Var2;
                    break;
                }
                i++;
            }
            if (tc4Var != null && tc4Var.b() >= 1) {
                u8i u8iVar = (u8i) qtgVar.k();
                hqg hqgVar = new hqg(taskCompletionSource, (byte) 0);
                Parcel R = u8iVar.R();
                int i2 = rmg.a;
                R.writeInt(1);
                p66Var.writeToParcel(R, 0);
                rmg.c(R, hqgVar);
                u8iVar.V(R, 82);
                return;
            }
        }
        u8i u8iVar2 = (u8i) qtgVar.k();
        Parcel R2 = u8iVar2.R();
        Parcel obtain = Parcel.obtain();
        try {
            try {
                u8iVar2.b.transact(7, R2, obtain, 0);
                obtain.readException();
                R2.recycle();
                obtain.recycle();
                taskCompletionSource.setResult((Location) rmg.a(obtain, Location.CREATOR));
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

    public final h1i c(et4 et4Var) {
        String str = et4Var.t;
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
                    return new gs5();
                case 2:
                    return new ls5(null);
                case 3:
                    return new ct((byte) 1);
                case 4:
                    return new zya();
            }
        }
        ej6.j(h50.i("Attempted to create decoder for unsupported MIME type: ", str));
        return null;
    }

    public final java.lang.Object d(java.io.FileOutputStream r10, defpackage.wy2 r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.d8i.d(java.io.FileOutputStream, wy2):java.lang.Object");
    }

    public final int f(int i) {
        if (i == 7) {
            return 6;
        }
        return 3;
    }

    @Override
    public final Object mo6get() {
        return new dl5(Executors.newSingleThreadExecutor(), (byte) 1);
    }

    public final java.lang.Object i(java.util.List r6, defpackage.s93 r7, defpackage.xy2 r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.d8i.i(java.util.List, s93, xy2):java.lang.Object");
    }

    public final boolean j(et4 et4Var) {
        String str = et4Var.t;
        if (!"application/id3".equals(str) && !"application/x-emsg".equals(str) && !"application/x-scte35".equals(str) && !"application/x-icy".equals(str) && !"application/vnd.dvb.ait".equals(str)) {
            return false;
        }
        return true;
    }

    @Override
    public final Object q0(vn2 vn2Var) {
        Object i = vn2Var.i(new sa9(mf0.class, Executor.class));
        i.getClass();
        return new w84((Executor) i);
    }

    @Override
    public final hif r1(fk2 fk2Var, a43 a43Var) {
        return mob.a(this, fk2Var, a43Var);
    }

    public d8i(byte b2) {
        this.a = b2;
    }

    @Override
    public final void C() {
    }

    @Override
    public final void F0() {
    }

    @Override
    public final void a() {
    }

    @Override
    public final void I(n55 n55Var) {
    }
}
