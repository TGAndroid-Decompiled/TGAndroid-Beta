package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.net.Uri;
import android.os.Handler;
import android.util.SparseArray;
import android.widget.FrameLayout;
import java.util.Collections;
import java.util.Map;
import java.util.TreeMap;
import java.util.concurrent.Executor;
import org.telegram.ui.ActionBar.e;
public final class id1 {
    public final Object a;
    public boolean b;
    public final Object c;
    public final Object d;
    public Object e;
    public Object f;
    public Object g;
    public Object h;
    public Object i;
    public Object j;

    public id1(Context context, jm2 jm2Var, m25 m25Var, pmf pmfVar, Executor executor, ye3 ye3Var, boolean z, boolean z2, boolean z3) {
        this.a = context;
        this.c = jm2Var;
        this.d = m25Var;
        this.e = pmfVar;
        this.g = executor;
        this.f = ye3Var;
        SparseArray sparseArray = new SparseArray();
        this.h = sparseArray;
        this.b = z2;
        tt5 tt5Var = new tt5(new v94(m25Var, pmfVar, z, z2));
        sparseArray.put(1, tt5Var);
        sparseArray.put(4, tt5Var);
        sparseArray.put(2, new tt5(new tl0(m25Var, pmfVar, z3)));
        sparseArray.put(3, new tt5(new nre(m25Var, pmfVar)));
    }

    public static ud6 a(m48 m48Var, long j, long j2) {
        td6 td6Var = new td6(m48Var.a, m48Var.b, j);
        w4b w4bVar = m48Var.d;
        td6Var.d = w4bVar.c;
        td6Var.e = w4bVar.d;
        td6Var.f = j2;
        td6Var.g = w4bVar.b;
        return new ud6(td6Var);
    }

    public final void b() {
        this.i = null;
        c41 c41Var = (c41) this.j;
        if (c41Var != null) {
            c41Var.b();
            this.j = null;
        }
    }

    public final void c() {
        a7i.q(this.b);
        Uri uri = (Uri) this.e;
        uri.getClass();
        Uri.Builder buildUpon = uri.buildUpon();
        b93 b93Var = (b93) this.f;
        b93Var.getClass();
        fk5 fk5Var = (fk5) b93Var.a;
        a7i.q(fk5Var.k);
        String str = fk5Var.l;
        String valueOf = String.valueOf(fk5Var.c.b());
        knh.a("_HLS_pathway", str);
        knh.a("_HLS_throughput", valueOf);
        for (Map.Entry entry : new TreeMap(be9.j(2, new Object[]{"_HLS_pathway", str, "_HLS_throughput", valueOf}, null)).entrySet()) {
            buildUpon.appendQueryParameter((String) entry.getKey(), (String) entry.getValue());
        }
        Map map = Collections.EMPTY_MAP;
        Uri build = buildUpon.build();
        build.getClass();
        m48 m48Var = new m48(((dz4) this.a).createDataSource(), new z73(build, 1, null, map, 0L, -1L, null, 0), 8, new yj2((byte) 28));
        f17 f17Var = (f17) this.j;
        f17Var.getClass();
        f17Var.w0(m48Var, (m59) this.c, 0);
    }

    public final void d() {
        SparseArray sparseArray = (SparseArray) this.h;
        for (int i = 0; i < sparseArray.size(); i++) {
            tt5 tt5Var = (tt5) sparseArray.get(sparseArray.keyAt(i));
            if (!tt5Var.d) {
                tt5Var.d = true;
                tt5Var.a.l();
                wd3 wd3Var = tt5Var.b;
                if (wd3Var != null) {
                    wd3Var.release();
                }
            }
        }
    }

    public final void e(int r19, defpackage.ut4 r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.id1.e(int, ut4):void");
    }

    public final void f(long j, long j2, boolean z) {
        boolean z2;
        c41 f;
        wue wueVar = (wue) this.e;
        Context context = (Context) this.a;
        if (!z) {
            b();
            return;
        }
        if (((w31) this.i) == null) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2) {
            w31 w31Var = new w31(context, wueVar);
            this.i = w31Var;
            w31Var.a.setAutoRepeat(true);
            ((w31) this.i).a.f(2131624005, 32, 32, null);
            ((w31) this.i).a.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
            w31 w31Var2 = (w31) this.i;
            String str = (String) this.g;
            if (str == null) {
                str = rf6.a0(null, null, 2131744126, (String) this.f);
            }
            w31Var2.setMultilineTitle(str);
            a41 a41Var = new a41(wueVar, context, true);
            a41Var.b = new ct0(this, (byte) 25);
            ((w31) this.i).setButton(a41Var);
            e eVar = (e) this.d;
            if (eVar != null) {
                f = c41.g(eVar, (w31) this.i, -1);
            } else {
                f = c41.f((FrameLayout) this.c, (w31) this.i, -1);
            }
            this.j = f;
        }
        if (j2 > 0) {
            ((w31) this.i).c.c(rf6.a0(null, null, 2131744124, pm.j0(Math.min(j, j2), false, false), pm.j0(j2, false, false)), !z2, true);
        }
        if (z2) {
            ((c41) this.j).k(this.b);
        }
    }

    public id1(e eVar, String str, Runnable runnable) {
        this.b = true;
        this.a = eVar.getContext();
        this.c = null;
        this.d = eVar;
        this.e = eVar.getResourceProvider();
        this.f = str;
        this.h = runnable;
    }

    public id1(Context context, FrameLayout frameLayout, wue wueVar, String str, Runnable runnable) {
        this.b = true;
        this.a = context;
        this.c = frameLayout;
        this.d = null;
        this.e = wueVar;
        this.f = str;
        this.h = runnable;
    }

    public id1(dz4 dz4Var) {
        this.a = dz4Var;
        this.c = new m59(this, (byte) 17);
        this.d = new zjb(new Handler(pjf.B(), null));
    }
}
