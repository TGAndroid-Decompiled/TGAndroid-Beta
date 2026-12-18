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
public final class hw9 implements Runnable {
    public final byte a;
    public final long b;
    public final Object c;

    public hw9(long j, long[] jArr) {
        this.a = (byte) 3;
        this.b = j;
        this.c = jArr;
    }

    @Override
    public final void run() {
        z5a c;
        boolean z;
        boolean z2;
        b57 b57Var;
        File file;
        long j;
        long j2;
        ot1 ot1Var;
        jz1 jz1Var;
        y47 y47Var;
        mtb mtbVar;
        int i = 0;
        switch (this.a) {
            case 0:
                tw9 tw9Var = (tw9) this.c;
                ek.I(tw9Var.getParentActivity(), this.b, new it8(tw9Var, (byte) 9), tw9Var.getResourceProvider());
                return;
            case 1:
                r5a r5aVar = (r5a) this.c;
                long j3 = this.b;
                if (r5aVar.k0 == 4) {
                    r5aVar.W = j3;
                    long min = Math.min(r5aVar.t, j3);
                    r5aVar.N = min;
                    r5aVar.S = 0L;
                    r5aVar.T = min;
                    r5aVar.b.setSurfaceTextureListener(null);
                    r5aVar.b.setTransform(r5aVar.h);
                    ec4 ec4Var = new ec4(r5aVar.a);
                    int i2 = b0d.r0;
                    ec4Var.b();
                    vc4 a = ec4Var.a();
                    r5aVar.e0 = a;
                    a.v1(r5aVar.b);
                    if (r5aVar.n == null) {
                        c = null;
                    } else {
                        int i3 = r5aVar.c0.i();
                        c = z5a.c(r5aVar.n.a(i3), i3, i3, 90000);
                    }
                    if (c != null) {
                        z = true;
                    } else {
                        z = false;
                    }
                    r5aVar.i0 = z;
                    if (z) {
                        r5aVar.e0.r1(Collections.singletonList(new w3a(c, 0L, false)));
                    }
                    vc4 vc4Var = r5aVar.e0;
                    Uri fromFile = Uri.fromFile(r5aVar.d0);
                    u47 u47Var = new u47();
                    x47 x47Var = new x47();
                    List list = Collections.EMPTY_LIST;
                    xu4 xu4Var = uz5.b;
                    hp9 hp9Var = hp9.e;
                    z47 z47Var = new z47();
                    c57 c57Var = c57.d;
                    if (x47Var.b != null && x47Var.a == null) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    nif.q(z2);
                    if (fromFile != null) {
                        if (x47Var.a != null) {
                            y47Var = new y47(x47Var);
                        } else {
                            y47Var = null;
                        }
                        b57Var = new b57(fromFile, null, y47Var, null, list, null, hp9Var, -9223372036854775807L);
                    } else {
                        b57Var = null;
                    }
                    vc4Var.q0(new g57("", new v47(u47Var), b57Var, new a57(z47Var), o57.M, c57Var));
                    r5aVar.e0.n0(0);
                    r5aVar.e0.R(1.0f);
                    r5aVar.e0.y(r5aVar.j0);
                    r5aVar.e0.d();
                    r5aVar.e0.l1(r5aVar.S);
                    r5aVar.o.b("preview player prepared: durationMs=" + r5aVar.N + ", trim=" + r5aVar.S + ".." + r5aVar.T);
                    r5aVar.D(5);
                    kn4 kn4Var = r5aVar.d;
                    long j4 = r5aVar.N;
                    long j5 = r5aVar.S;
                    long j6 = r5aVar.T;
                    ((s) kn4Var.a).y.setProgress(((float) j4) / 60000.0f);
                    s sVar = (s) kn4Var.a;
                    sVar.m0 = false;
                    sVar.N.setAlpha(0.0f);
                    s sVar2 = (s) kn4Var.a;
                    if (sVar2.e0 == null) {
                        r5a r5aVar2 = sVar2.V;
                        if (r5aVar2 == null) {
                            file = null;
                        } else {
                            r5a.C();
                            file = r5aVar2.d0;
                        }
                        if (file != null) {
                            s sVar3 = (s) kn4Var.a;
                            sVar3.d0 = sVar3.o(file, j4, null);
                            s sVar4 = (s) kn4Var.a;
                            byc bycVar = sVar4.d0;
                            if (j5 > 0) {
                                j = j5;
                            } else {
                                j = -1;
                            }
                            bycVar.a = j;
                            if (j6 < j4) {
                                j2 = j6;
                            } else {
                                j2 = -1;
                            }
                            bycVar.b = j2;
                            v18.f(sVar4.n).k(164, Integer.valueOf(((s) kn4Var.a).r), ((s) kn4Var.a).d0, file.getAbsolutePath(), ((s) kn4Var.a).V.m(j4));
                            float max = (float) Math.max(1L, j4);
                            float f = ((float) j5) / max;
                            float f2 = ((float) j6) / max;
                            q26 q26Var = ((s) kn4Var.a).b;
                            if (q26Var != null && (ot1Var = ((jn1) q26Var).b.d0) != null && (jz1Var = ot1Var.j1) != null) {
                                float max2 = Math.max(0.0f, Math.min(1.0f, f));
                                jz1Var.b = max2;
                                jz1Var.c = Math.max(max2, Math.min(1.0f, f2));
                                jz1Var.invalidate();
                            }
                        }
                    }
                    r5aVar.x();
                    return;
                }
                return;
            case 2:
                cm.f3(new hw9(this.b, fgf.d((File) this.c)));
                return;
            case 3:
                long j7 = this.b;
                long[] jArr = (long[]) this.c;
                y5a.b.remove(Long.valueOf(j7));
                if (jArr != null) {
                    y5a.a.put(Long.valueOf(j7), jArr);
                    ArrayList arrayList = (ArrayList) y5a.c.remove(Long.valueOf(j7));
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
            case 4:
                nja njaVar = (nja) this.c;
                long j8 = this.b;
                HashSet hashSet = njaVar.Y1;
                hashSet.remove(Long.valueOf(j8));
                njaVar.S1.b(true, hashSet, new ija(njaVar, (byte) 4), null);
                njaVar.d1(true, false);
                return;
            case 5:
                ((x0) this.c).a(Long.valueOf(this.b));
                return;
            case 6:
                d51.b0((fhb) this.c).I(2131624237, on6.M0(2131750146, null), on6.H(',', "Gift2Converted", (int) this.b)).k(true);
                return;
            case 7:
                d51.b0((njb) this.c).I(2131624237, on6.M0(2131750146, null), on6.H(',', "Gift2ConvertedChannel", (int) this.b)).k(true);
                return;
            case 8:
                e l0 = njb.l0(ep7.s1(((vnb) this.c).a).M0(Long.valueOf(-this.b)), true);
                e Q = LaunchActivity.Q();
                if (Q != 0) {
                    qtb qtbVar = qtb.K2;
                    if (qtbVar != null && qtbVar.d) {
                        ?? obj2 = new Object();
                        obj2.a = true;
                        Q.showAsSheet(l0, obj2);
                        return;
                    }
                    Q.presentFragment(l0);
                    return;
                }
                return;
            case 9:
                long j9 = this.b;
                sr7 sr7Var = ((gob) this.c).b;
                SQLiteDatabase sQLiteDatabase = sr7Var.b;
                try {
                    Locale locale = Locale.US;
                    sQLiteDatabase.executeFast("DELETE FROM stories WHERE dialog_id = " + j9).stepThis().dispose();
                    return;
                } catch (Throwable th) {
                    sr7Var.p(th, true);
                    return;
                }
            case 10:
                prb prbVar = (prb) this.c;
                long j10 = this.b;
                Context context = prbVar.getContext();
                urb urbVar = prbVar.d0;
                e eVar = urbVar.i1;
                int i4 = urb.W1;
                ek.P(context, eVar, urbVar.K0, new o22(prbVar, j10, (byte) 14));
                return;
            case 11:
                qtb qtbVar2 = (qtb) this.c;
                long j11 = this.b;
                mtb mtbVar2 = qtbVar2.J;
                if (mtbVar2 != null) {
                    mtbVar2.f(true);
                    qtbVar2.J = null;
                }
                itb itbVar = qtbVar2.y;
                if (itbVar != null) {
                    mtbVar = itbVar.b(j11);
                } else {
                    mtbVar = null;
                }
                qtbVar2.J = mtbVar;
                if (mtbVar != null) {
                    qtbVar2.N = mtbVar.a;
                    qtbVar2.r.c();
                    etb etbVar = qtbVar2.l0;
                    boolean z3 = qtbVar2.N;
                    if (!z3 && z3) {
                        i = -14737633;
                    }
                    etbVar.setBackgroundColor(i);
                    qtbVar2.L.set(qtbVar2.J.c);
                    mtb mtbVar3 = qtbVar2.J;
                    qtbVar2.K = mtbVar3.b;
                    mtbVar3.e();
                    if (hwa.o() > 1) {
                        fk6.e(360928);
                    }
                }
                qtbVar2.y = null;
                Activity activity = qtbVar2.b;
                if (activity instanceof LaunchActivity) {
                    ((LaunchActivity) activity).B0.post(new zrb(qtbVar2, (byte) 6));
                    return;
                } else {
                    qtbVar2.p(true);
                    return;
                }
            case 12:
                long j12 = this.b;
                zac zacVar = ((fbc) this.c).a;
                if (zacVar != null) {
                    zacVar.y(j12, false);
                    return;
                }
                return;
            case 13:
                ((VideoPlayerHolderBase) this.c).lambda$seekTo$11(this.b);
                return;
            default:
                z zVar = (z) this.c;
                long j13 = this.b;
                Trace.beginSection("WidgetSandbox:Destroy");
                try {
                    zVar.c.d(j13);
                    return;
                } finally {
                    Trace.endSection();
                }
        }
    }

    public hw9(Object obj, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
    }
}
