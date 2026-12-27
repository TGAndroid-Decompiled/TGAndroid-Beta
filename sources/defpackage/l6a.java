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
public final class l6a implements Runnable {
    public final byte a;
    public final long b;
    public final Object c;

    public l6a(long j, long[] jArr) {
        this.a = (byte) 2;
        this.b = j;
        this.c = jArr;
    }

    @Override
    public final void run() {
        g7a c;
        boolean z;
        boolean z2;
        g67 g67Var;
        File file;
        long j;
        long j2;
        eu1 eu1Var;
        a02 a02Var;
        d67 d67Var;
        hvb hvbVar;
        int i = 0;
        switch (this.a) {
            case 0:
                y6a y6aVar = (y6a) this.c;
                long j3 = this.b;
                if (y6aVar.l0 == 4) {
                    y6aVar.W = j3;
                    long min = Math.min(y6aVar.t, j3);
                    y6aVar.N = min;
                    y6aVar.S = 0L;
                    y6aVar.T = min;
                    y6aVar.b.setSurfaceTextureListener(null);
                    y6aVar.b.setTransform(y6aVar.h);
                    dd4 dd4Var = new dd4(y6aVar.a);
                    int i2 = rle.s0;
                    dd4Var.b();
                    td4 a = dd4Var.a();
                    y6aVar.e0 = a;
                    a.v1(y6aVar.b);
                    if (y6aVar.n == null) {
                        c = null;
                    } else {
                        int j4 = y6aVar.c0.j();
                        int i3 = y6aVar.c0.i();
                        c = g7a.c(y6aVar.n.b(j4, i3), j4, i3, 90000);
                    }
                    if (c != null) {
                        z = true;
                    } else {
                        z = false;
                    }
                    y6aVar.j0 = z;
                    if (z) {
                        y6aVar.e0.r1(Collections.singletonList(new d5a(c, 0L, false)));
                    }
                    td4 td4Var = y6aVar.e0;
                    Uri fromFile = Uri.fromFile(y6aVar.d0);
                    z57 z57Var = new z57();
                    c67 c67Var = new c67();
                    List list = Collections.EMPTY_LIST;
                    vv4 vv4Var = t06.b;
                    tq9 tq9Var = tq9.e;
                    e67 e67Var = new e67();
                    h67 h67Var = h67.d;
                    if (c67Var.b != null && c67Var.a == null) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    i4h.q(z2);
                    if (fromFile != null) {
                        if (c67Var.a != null) {
                            d67Var = new d67(c67Var);
                        } else {
                            d67Var = null;
                        }
                        g67Var = new g67(fromFile, null, d67Var, null, list, null, tq9Var, -9223372036854775807L);
                    } else {
                        g67Var = null;
                    }
                    td4Var.q0(new l67("", new a67(z57Var), g67Var, new f67(e67Var), t67.M, h67Var));
                    y6aVar.e0.n0(0);
                    y6aVar.e0.R(1.0f);
                    y6aVar.e0.y(y6aVar.k0);
                    y6aVar.e0.d();
                    y6aVar.e0.l1(y6aVar.S);
                    y6aVar.o.b("preview player prepared: durationMs=" + y6aVar.N + ", trim=" + y6aVar.S + ".." + y6aVar.T);
                    y6aVar.F(5);
                    hk3 hk3Var = y6aVar.d;
                    long j5 = y6aVar.N;
                    long j6 = y6aVar.S;
                    long j7 = y6aVar.T;
                    s sVar = (s) hk3Var.b;
                    sVar.S0 = false;
                    sVar.R0 = false;
                    sVar.Q0 = false;
                    sVar.y.setProgress(((float) j5) / 60000.0f);
                    s sVar2 = (s) hk3Var.b;
                    sVar2.m0 = false;
                    sVar2.N.setAlpha(0.0f);
                    s sVar3 = (s) hk3Var.b;
                    if (sVar3.e0 == null) {
                        y6a y6aVar2 = sVar3.V;
                        if (y6aVar2 == null) {
                            file = null;
                        } else {
                            y6a.E();
                            file = y6aVar2.d0;
                        }
                        if (file != null) {
                            s sVar4 = (s) hk3Var.b;
                            sVar4.d0 = sVar4.o(file, j5, null);
                            s sVar5 = (s) hk3Var.b;
                            sje sjeVar = sVar5.d0;
                            if (j6 > 0) {
                                j = j6;
                            } else {
                                j = -1;
                            }
                            sjeVar.a = j;
                            if (j7 < j5) {
                                j2 = j7;
                            } else {
                                j2 = -1;
                            }
                            sjeVar.b = j2;
                            e38.f(sVar5.n).k(164, Integer.valueOf(((s) hk3Var.b).r), ((s) hk3Var.b).d0, file.getAbsolutePath(), ((s) hk3Var.b).V.n(j5));
                            float max = (float) Math.max(1L, j5);
                            float f = ((float) j6) / max;
                            float f2 = ((float) j7) / max;
                            p36 p36Var = ((s) hk3Var.b).b;
                            if (p36Var != null && (eu1Var = ((bo1) p36Var).b.e0) != null && (a02Var = eu1Var.j1) != null) {
                                float max2 = Math.max(0.0f, Math.min(1.0f, f));
                                a02Var.b = max2;
                                a02Var.c = Math.max(max2, Math.min(1.0f, f2));
                                a02Var.invalidate();
                            }
                        }
                    }
                    y6aVar.z();
                    return;
                }
                return;
            case 1:
                an.h3(new l6a(this.b, z1h.d((File) this.c)));
                return;
            case 2:
                long j8 = this.b;
                long[] jArr = (long[]) this.c;
                f7a.b.remove(Long.valueOf(j8));
                if (jArr != null) {
                    f7a.a.put(Long.valueOf(j8), jArr);
                    ArrayList arrayList = (ArrayList) f7a.c.remove(Long.valueOf(j8));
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
                yka ykaVar = (yka) this.c;
                long j9 = this.b;
                HashSet hashSet = ykaVar.Y1;
                hashSet.remove(Long.valueOf(j9));
                ykaVar.S1.b(true, hashSet, new tka(ykaVar, (byte) 4), null);
                ykaVar.e1(true, false);
                return;
            case 4:
                ((x0) this.c).a(Long.valueOf(this.b));
                return;
            case 5:
                x51.b0((wib) this.c).I(2131624238, qo6.M0(2131750099, null), qo6.H(',', "Gift2Converted", (int) this.b)).k(true);
                return;
            case 6:
                x51.b0((elb) this.c).I(2131624238, qo6.M0(2131750099, null), qo6.H(',', "Gift2ConvertedChannel", (int) this.b)).k(true);
                return;
            case 7:
                e m0 = elb.m0(kq7.w1(((npb) this.c).a).O0(Long.valueOf(-this.b)), true);
                e R = LaunchActivity.R();
                if (R != 0) {
                    lvb lvbVar = lvb.K2;
                    if (lvbVar != null && lvbVar.d) {
                        ?? obj2 = new Object();
                        obj2.a = true;
                        R.showAsSheet(m0, obj2);
                        return;
                    }
                    R.presentFragment(m0);
                    return;
                }
                return;
            case 8:
                long j10 = this.b;
                at7 at7Var = ((ypb) this.c).b;
                SQLiteDatabase sQLiteDatabase = at7Var.b;
                try {
                    Locale locale = Locale.US;
                    sQLiteDatabase.executeFast("DELETE FROM stories WHERE dialog_id = " + j10).stepThis().dispose();
                    return;
                } catch (Throwable th) {
                    at7Var.p(th, true);
                    return;
                }
            case 9:
                ktb ktbVar = (ktb) this.c;
                long j11 = this.b;
                Context context = ktbVar.getContext();
                ptb ptbVar = ktbVar.d0;
                e eVar = ptbVar.i1;
                int i4 = ptb.W1;
                dl.P(context, eVar, ptbVar.K0, new e32(ktbVar, j11, (byte) 14));
                return;
            case 10:
                lvb lvbVar2 = (lvb) this.c;
                long j12 = this.b;
                hvb hvbVar2 = lvbVar2.J;
                if (hvbVar2 != null) {
                    hvbVar2.f(true);
                    lvbVar2.J = null;
                }
                dvb dvbVar = lvbVar2.y;
                if (dvbVar != null) {
                    hvbVar = dvbVar.b(j12);
                } else {
                    hvbVar = null;
                }
                lvbVar2.J = hvbVar;
                if (hvbVar != null) {
                    lvbVar2.N = hvbVar.a;
                    lvbVar2.r.c();
                    zub zubVar = lvbVar2.l0;
                    boolean z3 = lvbVar2.N;
                    if (!z3 && z3) {
                        i = -14737633;
                    }
                    zubVar.setBackgroundColor(i);
                    lvbVar2.L.set(lvbVar2.J.c);
                    hvb hvbVar3 = lvbVar2.J;
                    lvbVar2.K = hvbVar3.b;
                    hvbVar3.e();
                    if (pxa.o() > 1) {
                        il6.e(360928);
                    }
                }
                lvbVar2.y = null;
                Activity activity = lvbVar2.b;
                if (activity instanceof LaunchActivity) {
                    ((LaunchActivity) activity).B0.post(new utb(lvbVar2, (byte) 6));
                    return;
                } else {
                    lvbVar2.p(true);
                    return;
                }
            case 11:
                long j13 = this.b;
                hwd hwdVar = ((owd) this.c).a;
                if (hwdVar != null) {
                    hwdVar.C(j13, false);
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

    public l6a(Object obj, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
    }
}
