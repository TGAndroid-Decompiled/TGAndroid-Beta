package defpackage;

import android.location.Location;
import android.os.Parcel;
import android.os.SystemClock;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.ShortBuffer;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
public final class rfi implements ar2, fe9, q9f, q25, jx2, f50, w19, oqf, rta, m50, l23, zd6 {
    public static rfi a;
    public static final rfi b = new Object();
    public static final rfi c = new Object();
    public static final rfi d = new Object();
    public static final rfi e = new Object();
    public static final rfi f = new Object();
    public static final rfi h = new Object();
    public static final rfi n = new Object();
    public static final rfi r = new Object();
    public static final rfi s = new Object();
    public static final rfi w = new Object();
    public static final rfi x = new Object();
    public static final rfi y = new Object();
    public static final rfi H = new Object();

    public static sd6 d(rd6 rd6Var, pe peVar) {
        IOException iOException = (IOException) peVar.c;
        if (iOException instanceof yl5) {
            int i = ((yl5) iOException).c;
            if (i == 403 || i == 404 || i == 410 || i == 416 || i == 500 || i == 503) {
                if (!rd6Var.e) {
                    if (rd6Var.a(1)) {
                        return new sd6(1, 300000L);
                    }
                    if (rd6Var.a(2)) {
                        return new sd6(2, 60000L);
                    }
                    return null;
                } else if (rd6Var.a(2)) {
                    return new sd6(2, 60000L);
                } else {
                    if (rd6Var.a(1)) {
                        return new sd6(1, 300000L);
                    }
                    return null;
                }
            }
            return null;
        }
        return null;
    }

    public static long f(pe peVar) {
        for (Throwable th = (IOException) peVar.c; th != null; th = th.getCause()) {
            if (!(th instanceof k48) && !(th instanceof FileNotFoundException) && !(th instanceof vl5) && !(th instanceof be6)) {
                if ((th instanceof w73) && ((w73) th).a == 2008) {
                    return -9223372036854775807L;
                }
            } else {
                return -9223372036854775807L;
            }
        }
        return Math.min((peVar.b - 1) * 1000, 5000);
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
        synchronized (rfi.class) {
            if (a == null) {
                a = new Object();
            }
        }
    }

    @Override
    public final void G0(ShortBuffer shortBuffer, int i, ShortBuffer shortBuffer2, int i2) {
        int min = Math.min(shortBuffer.remaining() / 2, shortBuffer2.remaining());
        for (int i3 = 0; i3 < min; i3++) {
            shortBuffer2.put(h(shortBuffer.get(), shortBuffer.get()));
        }
    }

    @Override
    public final kqf I(ti2 ti2Var, m23 m23Var) {
        return loa.a(this, ti2Var, m23Var);
    }

    @Override
    public final void a() {
        synchronized (brg.a) {
            Object obj = brg.b;
            synchronized (obj) {
                if (brg.c) {
                    return;
                }
                long b2 = brg.b();
                synchronized (obj) {
                    SystemClock.elapsedRealtime();
                    brg.d = b2;
                    brg.c = true;
                }
            }
        }
    }

    @Override
    public final void accept(Object obj, Object obj2) {
        sa4[] sa4VarArr;
        e1h e1hVar = (e1h) obj;
        TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj2;
        e36 e36Var = new e36(Long.MAX_VALUE, 0, false, null, null);
        g0i g0iVar = e1hVar.B;
        sa4 sa4Var = null;
        if (g0iVar == null) {
            sa4VarArr = null;
        } else {
            sa4VarArr = g0iVar.b;
        }
        if (sa4VarArr != null) {
            int length = sa4VarArr.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    break;
                }
                sa4 sa4Var2 = sa4VarArr[i];
                if ("get_last_location_with_request".equals(sa4Var2.a)) {
                    sa4Var = sa4Var2;
                    break;
                }
                i++;
            }
            if (sa4Var != null && sa4Var.b() >= 1) {
                hgi hgiVar = (hgi) e1hVar.k();
                vxg vxgVar = new vxg(taskCompletionSource, (byte) 0);
                Parcel R = hgiVar.R();
                int i2 = gug.a;
                R.writeInt(1);
                e36Var.writeToParcel(R, 0);
                gug.c(R, vxgVar);
                hgiVar.V(R, 82);
                return;
            }
        }
        hgi hgiVar2 = (hgi) e1hVar.k();
        Parcel R2 = hgiVar2.R();
        Parcel obtain = Parcel.obtain();
        try {
            try {
                hgiVar2.b.transact(7, R2, obtain, 0);
                obtain.readException();
                R2.recycle();
                obtain.recycle();
                taskCompletionSource.setResult((Location) gug.a(obtain, Location.CREATOR));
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

    public final k9i c(qq4 qq4Var) {
        String str = qq4Var.t;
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
                    return new et((byte) 0);
                case 1:
                    return new zo5();
                case 2:
                    return new ep5(null);
                case 3:
                    return new et((byte) 1);
                case 4:
                    return new hsa();
            }
        }
        qf6.j(c50.i("Attempted to create decoder for unsupported MIME type: ", str));
        return null;
    }

    public final int e(int i) {
        if (i == 7) {
            return 6;
        }
        return 3;
    }

    @Override
    public final void g(ShortBuffer shortBuffer, int i, ShortBuffer shortBuffer2, int i2, int i3) {
        if (i == i2) {
            shortBuffer2.put(shortBuffer);
        } else {
            qf6.j("Illegal use of PassThroughAudioResampler");
        }
    }

    @Override
    public final Object mo4get() {
        return new bi5(Executors.newSingleThreadExecutor(), (byte) 1);
    }

    public final java.lang.Object i(java.util.List r6, defpackage.d83 r7, defpackage.ix2 r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rfi.i(java.util.List, d83, ix2):java.lang.Object");
    }

    public final boolean j(qq4 qq4Var) {
        String str = qq4Var.t;
        if (!"application/id3".equals(str) && !"application/x-emsg".equals(str) && !"application/x-scte35".equals(str) && !"application/x-icy".equals(str) && !"application/vnd.dvb.ait".equals(str)) {
            return false;
        }
        return true;
    }

    @Override
    public final Object p0(hm2 hm2Var) {
        Object l = hm2Var.l(new k59(gf0.class, Executor.class));
        l.getClass();
        return new v64((Executor) l);
    }

    @Override
    public final StackTraceElement[] r(StackTraceElement[] stackTraceElementArr) {
        if (stackTraceElementArr.length <= 1024) {
            return stackTraceElementArr;
        }
        StackTraceElement[] stackTraceElementArr2 = new StackTraceElement[1024];
        System.arraycopy(stackTraceElementArr, 0, stackTraceElementArr2, 0, 512);
        System.arraycopy(stackTraceElementArr, stackTraceElementArr.length - 512, stackTraceElementArr2, 512, 512);
        return stackTraceElementArr2;
    }

    @Override
    public final int v1(int i, int i2, int i3) {
        return i / 2;
    }

    @Override
    public final kqf y(Class cls, m23 m23Var) {
        m23Var.getClass();
        return new rs4(true);
    }

    @Override
    public final void C() {
    }

    @Override
    public final void b() {
    }

    @Override
    public final void t0() {
    }

    @Override
    public final void E(t25 t25Var) {
    }
}
