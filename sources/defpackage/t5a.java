package defpackage;

import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.os.Trace;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import org.telegram.SQLite.SQLiteDatabase;
import org.telegram.messenger.video.VideoPlayerHolderBase;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.s;
import org.telegram.ui.LaunchActivity;
import org.telegram.utils.twidget.z;
public final class t5a implements Runnable {
    public final byte a;
    public final long b;
    public final Object c;

    public t5a(long j, long[] jArr) {
        this.a = (byte) 2;
        this.b = j;
        this.c = jArr;
    }

    @Override
    public final void run() {
        n6a c;
        boolean z;
        boolean z2;
        y57 y57Var;
        File file;
        long j;
        long j2;
        ju1 ju1Var;
        f02 f02Var;
        v57 v57Var;
        pub pubVar;
        int i = 0;
        switch (this.a) {
            case 0:
                f6a f6aVar = (f6a) this.c;
                long j3 = this.b;
                if (f6aVar.l0 == 4) {
                    f6aVar.W = j3;
                    long min = Math.min(f6aVar.t, j3);
                    f6aVar.N = min;
                    f6aVar.S = 0L;
                    f6aVar.T = min;
                    f6aVar.b.setSurfaceTextureListener(null);
                    f6aVar.b.setTransform(f6aVar.h);
                    id4 id4Var = new id4(f6aVar.a);
                    int i2 = a1d.s0;
                    id4Var.b();
                    yd4 a = id4Var.a();
                    f6aVar.e0 = a;
                    a.v1(f6aVar.b);
                    if (f6aVar.n == null) {
                        c = null;
                    } else {
                        int j4 = f6aVar.c0.j();
                        int i3 = f6aVar.c0.i();
                        c = n6a.c(f6aVar.n.a(j4, i3), j4, i3, 90000);
                    }
                    if (c != null) {
                        z = true;
                    } else {
                        z = false;
                    }
                    f6aVar.j0 = z;
                    if (z) {
                        f6aVar.e0.r1(Collections.singletonList(new k4a(c, 0L, false)));
                    }
                    yd4 yd4Var = f6aVar.e0;
                    Uri fromFile = Uri.fromFile(f6aVar.d0);
                    r57 r57Var = new r57();
                    u57 u57Var = new u57();
                    List list = Collections.EMPTY_LIST;
                    zv4 zv4Var = x06.b;
                    zp9 zp9Var = zp9.e;
                    w57 w57Var = new w57();
                    z57 z57Var = z57.d;
                    if (u57Var.b != null && u57Var.a == null) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    tjf.q(z2);
                    if (fromFile != null) {
                        if (u57Var.a != null) {
                            v57Var = new v57(u57Var);
                        } else {
                            v57Var = null;
                        }
                        y57Var = new y57(fromFile, null, v57Var, null, list, null, zp9Var, -9223372036854775807L);
                    } else {
                        y57Var = null;
                    }
                    yd4Var.q0(new d67("", new s57(r57Var), y57Var, new x57(w57Var), l67.M, z57Var));
                    f6aVar.e0.n0(0);
                    f6aVar.e0.R(1.0f);
                    f6aVar.e0.y(f6aVar.k0);
                    f6aVar.e0.d();
                    f6aVar.e0.l1(f6aVar.S);
                    f6aVar.o.b("preview player prepared: durationMs=" + f6aVar.N + ", trim=" + f6aVar.S + ".." + f6aVar.T);
                    f6aVar.F(5);
                    mo4 mo4Var = f6aVar.d;
                    long j5 = f6aVar.N;
                    long j6 = f6aVar.S;
                    long j7 = f6aVar.T;
                    s sVar = (s) mo4Var.b;
                    sVar.S0 = false;
                    sVar.R0 = false;
                    sVar.Q0 = false;
                    sVar.y.setProgress(((float) j5) / 60000.0f);
                    s sVar2 = (s) mo4Var.b;
                    sVar2.m0 = false;
                    sVar2.N.setAlpha(0.0f);
                    s sVar3 = (s) mo4Var.b;
                    if (sVar3.e0 == null) {
                        f6a f6aVar2 = sVar3.V;
                        if (f6aVar2 == null) {
                            file = null;
                        } else {
                            f6a.E();
                            file = f6aVar2.d0;
                        }
                        if (file != null) {
                            s sVar4 = (s) mo4Var.b;
                            sVar4.d0 = sVar4.o(file, j5, null);
                            s sVar5 = (s) mo4Var.b;
                            bzc bzcVar = sVar5.d0;
                            if (j6 > 0) {
                                j = j6;
                            } else {
                                j = -1;
                            }
                            bzcVar.a = j;
                            if (j7 < j5) {
                                j2 = j7;
                            } else {
                                j2 = -1;
                            }
                            bzcVar.b = j2;
                            v28.f(sVar5.n).k(164, Integer.valueOf(((s) mo4Var.b).r), ((s) mo4Var.b).d0, file.getAbsolutePath(), ((s) mo4Var.b).V.n(j5));
                            float max = (float) Math.max(1L, j5);
                            float f = ((float) j6) / max;
                            float f2 = ((float) j7) / max;
                            u36 u36Var = ((s) mo4Var.b).b;
                            if (u36Var != null && (ju1Var = ((fo1) u36Var).b.e0) != null && (f02Var = ju1Var.j1) != null) {
                                float max2 = Math.max(0.0f, Math.min(1.0f, f));
                                f02Var.b = max2;
                                f02Var.c = Math.max(max2, Math.min(1.0f, f2));
                                f02Var.invalidate();
                            }
                        }
                    }
                    f6aVar.z();
                    return;
                }
                return;
            case 1:
                cn.g3(new t5a(this.b, khf.d((File) this.c)));
                return;
            case 2:
                long j8 = this.b;
                long[] jArr = (long[]) this.c;
                m6a.b.remove(Long.valueOf(j8));
                if (jArr != null) {
                    m6a.a.put(Long.valueOf(j8), jArr);
                    ArrayList arrayList = (ArrayList) m6a.c.remove(Long.valueOf(j8));
                    if (arrayList != null) {
                        int size = arrayList.size();
                        while (i < size) {
                            Object obj = arrayList.get(i);
                            i++;
                            ((Runnable) obj).run();
                        }
                        return;
                    }
                    return;
                }
                return;
            case 3:
                fka fkaVar = (fka) this.c;
                long j9 = this.b;
                HashSet hashSet = fkaVar.Y1;
                hashSet.remove(Long.valueOf(j9));
                fkaVar.S1.b(true, hashSet, new zja(fkaVar, (byte) 4), null);
                fkaVar.e1(true, false);
                return;
            case 4:
                ((x0) this.c).a(Long.valueOf(this.b));
                return;
            case 5:
                b61.b0((eib) this.c).I(2131624238, uo6.M0(2131750099, null), uo6.H(',', "Gift2Converted", (int) this.b)).k(true);
                return;
            case 6:
                b61.b0((mkb) this.c).I(2131624238, uo6.M0(2131750099, null), uo6.H(',', "Gift2ConvertedChannel", (int) this.b)).k(true);
                return;
            case 7:
                e l0 = mkb.l0(cq7.w1(((uob) this.c).a).O0(Long.valueOf(-this.b)), true);
                e R = LaunchActivity.R();
                if (R != 0) {
                    uub uubVar = uub.K2;
                    if (uubVar != null && uubVar.d) {
                        ?? obj2 = new Object();
                        obj2.a = true;
                        R.showAsSheet(l0, obj2);
                        return;
                    }
                    R.presentFragment(l0);
                    return;
                }
                return;
            case 8:
                long j10 = this.b;
                qs7 qs7Var = ((gpb) this.c).b;
                SQLiteDatabase sQLiteDatabase = qs7Var.b;
                try {
                    Locale locale = Locale.US;
                    sQLiteDatabase.executeFast("DELETE FROM stories WHERE dialog_id = " + j10).stepThis().dispose();
                    return;
                } catch (Throwable th) {
                    qs7Var.p(th, true);
                    return;
                }
            case 9:
                ssb ssbVar = (ssb) this.c;
                long j11 = this.b;
                Context context = ssbVar.getContext();
                ysb ysbVar = ssbVar.d0;
                e eVar = ysbVar.i1;
                int i4 = ysb.W1;
                el.P(context, eVar, ysbVar.K0, new j32(ssbVar, j11, (byte) 13));
                return;
            case 10:
                uub uubVar2 = (uub) this.c;
                long j12 = this.b;
                pub pubVar2 = uubVar2.J;
                if (pubVar2 != null) {
                    pubVar2.f(true);
                    uubVar2.J = null;
                }
                lub lubVar = uubVar2.y;
                if (lubVar != null) {
                    pubVar = lubVar.b(j12);
                } else {
                    pubVar = null;
                }
                uubVar2.J = pubVar;
                if (pubVar != null) {
                    uubVar2.N = pubVar.a;
                    uubVar2.r.c();
                    hub hubVar = uubVar2.l0;
                    boolean z3 = uubVar2.N;
                    if (!z3 && z3) {
                        i = -14737633;
                    }
                    hubVar.setBackgroundColor(i);
                    uubVar2.L.set(uubVar2.J.c);
                    pub pubVar3 = uubVar2.J;
                    uubVar2.K = pubVar3.b;
                    pubVar3.e();
                    if (xwa.o() > 1) {
                        ml6.e(360928);
                    }
                }
                uubVar2.y = null;
                Activity activity = uubVar2.b;
                if (activity instanceof LaunchActivity) {
                    ((LaunchActivity) activity).B0.post(new dtb(uubVar2, (byte) 6));
                    return;
                } else {
                    uubVar2.p(true);
                    return;
                }
            case 11:
                long j13 = this.b;
                sbc sbcVar = ((acc) this.c).a;
                if (sbcVar != null) {
                    sbcVar.y(j13, false);
                    return;
                }
                return;
            case 12:
                ((VideoPlayerHolderBase) this.c).lambda$seekTo$11(this.b);
                return;
            default:
                z zVar = (z) this.c;
                long j14 = this.b;
                Trace.beginSection("WidgetSandbox:Destroy");
                try {
                    zVar.c.d(j14);
                    return;
                } finally {
                    Trace.endSection();
                }
        }
    }

    public t5a(Object obj, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
    }
}
