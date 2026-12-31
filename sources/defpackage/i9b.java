package defpackage;

import android.database.sqlite.SQLiteDatabase;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.text.style.ClickableSpan;
import android.text.style.URLSpan;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
import java.io.File;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.concurrent.CountDownLatch;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.camera.CameraController;
import org.telegram.ui.ThemeActivity;
public final class i9b implements wsa, CameraController.VideoTakeCallback, lx7, zt2, wjf, mna, te, cze, n8, hb9, mb6, fr7, s26, c05, eqa, gb9, ujb, hf9, g35, rz9, Continuation, lab, xq5 {
    public final byte a;
    public final Object b;

    public i9b(w6b w6bVar, e94 e94Var) {
        this.a = (byte) 14;
        this.b = w6bVar;
    }

    @Override
    public final void T(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        boolean z4;
        wof wofVar;
        int i;
        int i2;
        double d;
        double d2;
        int i3;
        int i4;
        int ceil;
        double ceil2;
        xof xofVar = (xof) this.b;
        ImageReceiver imageReceiver2 = xofVar.U;
        if (z) {
            if (xofVar.R != null || xofVar.h0 != null) {
                int M = pm.M(150.0f);
                uh8 uh8Var = xofVar.R;
                if (uh8Var != null) {
                    ArrayList arrayList = uh8Var.w;
                    int indexOf = arrayList.indexOf(uh8Var.b((int) xofVar.S));
                    if (indexOf != -1) {
                        if (indexOf == arrayList.size() - 1) {
                            int videoDuration = uh8Var.getVideoDuration() / 1000;
                            z4 = true;
                            if (videoDuration <= 100) {
                                ceil2 = Math.ceil(videoDuration);
                            } else if (videoDuration <= 250) {
                                ceil2 = Math.ceil(videoDuration / 2.0f);
                            } else if (videoDuration <= 500) {
                                ceil2 = Math.ceil(videoDuration / 4.0f);
                            } else if (videoDuration <= 1000) {
                                ceil2 = Math.ceil(videoDuration / 5.0f);
                            } else {
                                ceil2 = Math.ceil(videoDuration / 10.0f);
                            }
                            i4 = Math.min(25, (((int) ceil2) - ((arrayList.size() - 1) * 25)) + 1);
                        } else {
                            z4 = true;
                            i4 = 25;
                        }
                    } else {
                        z4 = true;
                        i4 = 0;
                    }
                    float p = imageReceiver2.p() / Math.min(i4, 5);
                    float n = imageReceiver2.n() / ((int) Math.ceil(i4 / 5.0f));
                    uh8 uh8Var2 = xofVar.R;
                    int i5 = (int) xofVar.S;
                    int videoDuration2 = uh8Var2.getVideoDuration() / 1000;
                    if (videoDuration2 <= 100) {
                        ceil = ((int) Math.ceil(i5)) % 25;
                    } else if (videoDuration2 <= 250) {
                        ceil = ((int) Math.ceil(i5 / 2.0f)) % 25;
                    } else if (videoDuration2 <= 500) {
                        ceil = ((int) Math.ceil(i5 / 4.0f)) % 25;
                    } else if (videoDuration2 <= 1000) {
                        ceil = ((int) Math.ceil(i5 / 5.0f)) % 25;
                    } else {
                        ceil = ((int) Math.ceil(i5 / 10.0f)) % 25;
                    }
                    int min = Math.min(ceil, i4 - 1);
                    xofVar.V = (int) ((min % 5) * p);
                    xofVar.W = (int) ((min / 5) * n);
                    i = (int) p;
                    xofVar.a0 = i;
                    i2 = (int) n;
                    xofVar.b0 = i2;
                } else {
                    z4 = true;
                    int i6 = 0;
                    while (true) {
                        if (i6 < xofVar.h0.size()) {
                            wofVar = (wof) xofVar.h0.get(i6);
                            if (i6 == 0) {
                                d = 0.0d;
                            } else {
                                d = wofVar.a;
                            }
                            if (i6 == xofVar.h0.size() - 1) {
                                d2 = 9.9999999E7d;
                            } else {
                                d2 = ((wof) xofVar.h0.get(i6 + 1)).a;
                            }
                            double d3 = xofVar.S;
                            if (d3 >= d && d3 <= d2) {
                                break;
                            }
                            i6++;
                        } else {
                            wofVar = null;
                            break;
                        }
                    }
                    if (wofVar != null) {
                        xofVar.V = wofVar.b;
                        xofVar.W = wofVar.c;
                        i = xofVar.f0;
                        xofVar.a0 = i;
                        i2 = xofVar.g0;
                        xofVar.b0 = i2;
                    } else {
                        return;
                    }
                }
                xofVar.T = z4;
                float f = i / i2;
                if (f > 1.0f) {
                    i3 = (int) (M / f);
                } else {
                    M = (int) (M * f);
                    i3 = M;
                }
                ViewGroup.LayoutParams layoutParams = xofVar.getLayoutParams();
                if (xofVar.getVisibility() != 0 || layoutParams.width != M || layoutParams.height != i3) {
                    layoutParams.width = M;
                    layoutParams.height = i3;
                    xofVar.setVisibility(0);
                    xofVar.requestLayout();
                }
            }
        }
    }

    @Override
    public final bm6 V() {
        return null;
    }

    @Override
    public final qbg V0(View view, qbg qbgVar) {
        int a;
        efb efbVar = (efb) this.b;
        int i = 0;
        ut5 J0 = pm.J0(qbgVar, false);
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) efbVar.w.getLayoutParams();
        if (!efbVar.c) {
            i = qbgVar.d();
        }
        marginLayoutParams.topMargin = i;
        if (efbVar.c) {
            a = qbgVar.a.f(2).d;
        } else {
            a = qbgVar.a();
        }
        marginLayoutParams.bottomMargin = a;
        marginLayoutParams.leftMargin = J0.a;
        marginLayoutParams.rightMargin = J0.c;
        teb tebVar = efbVar.s;
        if (tebVar != null) {
            tebVar.requestLayout();
        }
        ueb uebVar = efbVar.w;
        if (uebVar != null) {
            uebVar.requestLayout();
        }
        return qbg.b;
    }

    @Override
    public final void a(String str) {
        zaf zafVar = (zaf) this.b;
        zafVar.Y1 = str;
        zafVar.d2.O(true);
    }

    @Override
    public final void accept(Object obj) {
        byte b = this.a;
        Object obj2 = this.b;
        switch (b) {
            case 4:
                ((tr5) obj2).c((y43) obj);
                return;
            default:
                ((u9f) obj2).a((b94) obj);
                return;
        }
    }

    @Override
    public final void b(Canvas canvas) {
        hcf hcfVar = (hcf) this.b;
        canvas.save();
        canvas.translate(hcfVar.a.getX(), hcfVar.a.getY());
        hcfVar.a.draw(canvas);
        canvas.restore();
    }

    @Override
    public final void c() {
        ((l0f) this.b).e();
    }

    @Override
    public final void d(float f) {
        oze ozeVar = (oze) this.b;
        float f2 = ozeVar.k1;
        dze dzeVar = ozeVar.z1;
        ozeVar.b(f2, f / dzeVar.a(), true);
        ozeVar.j();
        if (dzeVar.d && ozeVar.q(ozeVar.l1)) {
            dzeVar.d(ozeVar.D1, true);
        }
        ozeVar.y();
    }

    @Override
    public final void e(float f, float f2, int i, View view) {
        ugf ugfVar = (ugf) this.b;
        aff G = ugfVar.V1.G(i - 1);
        if (G != null) {
            Object obj = G.H;
            if (obj instanceof etc) {
                etc etcVar = (etc) obj;
                fwc fwcVar = etcVar.gift;
                if (fwcVar instanceof nxc) {
                    nxc nxcVar = (nxc) fwcVar;
                    zxa zxaVar = new zxa(ugfVar.getContext(), ugfVar.a, ugfVar.R1, ugfVar.K0, null);
                    zxaVar.P2 = ((ArrayList) ugfVar.T1.e).contains(etcVar);
                    zxaVar.p2(nxcVar.slug, nxcVar, null);
                    zxaVar.show();
                }
            }
        }
    }

    @Override
    public final boolean f(int i, View view) {
        ((a4f) this.b).N.f(i, view);
        return true;
    }

    @Override
    public final float g(RecyclerView recyclerView) {
        return ona.j(recyclerView);
    }

    @Override
    public final long mo25get() {
        bof bofVar = ((ag8) this.b).a.J2;
        if (bofVar != null) {
            return bofVar.S();
        }
        return 0L;
    }

    @Override
    public final int h() {
        return ave.u0(ave.U6, ((ajf) this.b).K0);
    }

    @Override
    public final RecyclerView i(View view) {
        ((m2b) this.b).getClass();
        return ((k2b) view).a;
    }

    @Override
    public final void invoke(Object obj) {
        sr9 sr9Var = (sr9) obj;
        ((r9f) ((w6b) this.b).b).p.getClass();
        sr9Var.a[0] = true;
        sr9Var.b.countDown();
    }

    @Override
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        byte b = this.a;
        Object obj3 = this.b;
        switch (b) {
            case 5:
                View view = (View) obj2;
                Integer num = (Integer) number;
                Float f = (Float) serializable;
                Float f2 = (Float) serializable2;
                ((cib) obj3).f0((aff) obj);
                return;
            default:
                Integer num2 = (Integer) number;
                Float f3 = (Float) serializable;
                Float f4 = (Float) serializable2;
                ((xz7) obj3).q0((aff) obj, (View) obj2);
                return;
        }
    }

    @Override
    public final void k(ssa ssaVar, float f, float f2) {
        u9b u9bVar;
        t9b t9bVar = (t9b) this.b;
        if (!t9bVar.v.y) {
            ssaVar.q = new s9b(t9bVar, (byte) 2);
            float sqrt = (float) Math.sqrt(Math.pow(u9bVar.getHeight(), 2.0d) + Math.pow(u9bVar.getWidth(), 2.0d));
            ArrayList arrayList = t9bVar.i;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ((ssa) obj).j(f, f2, sqrt, false);
            }
        }
    }

    @Override
    public final boolean k1(int i) {
        return true;
    }

    @Override
    public final Object l() {
        cw9 cw9Var = (cw9) ((yb0) this.b).i;
        SQLiteDatabase a = cw9Var.a();
        a.beginTransaction();
        try {
            a.compileStatement("DELETE FROM log_event_dropped").execute();
            a.compileStatement("UPDATE global_log_event_state SET last_metrics_upload_ms=" + cw9Var.b.a()).execute();
            a.setTransactionSuccessful();
            a.endTransaction();
            return null;
        } catch (Throwable th) {
            a.endTransaction();
            throw th;
        }
    }

    @Override
    public final void m(int i) {
        yjf yjfVar = ((aff) this.b).D;
        if (yjfVar != null) {
            yjfVar.a(Integer.valueOf(i));
        }
    }

    @Override
    public final boolean n(z77 z77Var, ClickableSpan clickableSpan) {
        String str;
        paf pafVar = (paf) this.b;
        if (clickableSpan instanceof URLSpan) {
            str = ((URLSpan) clickableSpan).getURL();
        } else {
            str = null;
        }
        if (pafVar.M1 != null) {
            if (!(clickableSpan instanceof hff)) {
                if (str != null) {
                    if (!str.startsWith("#") && !str.startsWith("$")) {
                        return false;
                    }
                } else {
                    return false;
                }
            }
            pafVar.K0((URLSpan) clickableSpan, pafVar.y1);
            return true;
        }
        return false;
    }

    @Override
    public final bm6 o0() {
        return null;
    }

    @Override
    public final void onFinishVideoRecording(String str, long j) {
        odb odbVar = (odb) this.b;
        neb nebVar = odbVar.a;
        ka9 ka9Var = nebVar.S0;
        int i = nebVar.c;
        if (ka9Var != null) {
            ka9Var.g(true);
        }
        if (nebVar.q0()) {
            nebVar.s.d();
        }
        if (nebVar.K1 != null && nebVar.F0 != null) {
            nebVar.U1 = false;
            nebVar.V1 = false;
            n39 n39Var = nebVar.G0;
            if (n39Var != null) {
                n39Var.f(false);
            }
            if (j <= 800) {
                nebVar.f(false, true);
                nebVar.d0(false);
                nebVar.N0.b(false, true);
                ka9 ka9Var2 = nebVar.S0;
                if (ka9Var2 != null) {
                    ka9Var2.g(true);
                }
                try {
                    nebVar.K1.delete();
                    nebVar.K1 = null;
                } catch (Exception e) {
                    qe4.g(e, true);
                }
                if (str != null) {
                    try {
                        new File(str).delete();
                        return;
                    } catch (Exception e2) {
                        qe4.g(e2, true);
                        return;
                    }
                }
                return;
            }
            nebVar.i0(false, true);
            bbb o = bbb.o(nebVar.K1, str, j);
            o.J0 = nebVar.z0;
            o.K0 = nebVar.A0;
            o.A();
            nebVar.f(false, true);
            nebVar.d0(false);
            nebVar.N0.b(false, true);
            ka9 ka9Var3 = nebVar.S0;
            if (ka9Var3 != null) {
                ka9Var3.g(true);
            }
            if (nebVar.E0.i()) {
                nebVar.K1 = null;
                o.P = 1.0f;
                if (nebVar.E0.l(o)) {
                    bbb a = bbb.a(nebVar.E0.getLayout(), nebVar.E0.getContent());
                    nebVar.O1 = a;
                    ra1.a(i, a);
                    nebVar.P1 = false;
                    int videoWidth = nebVar.F0.getVideoWidth();
                    int videoHeight = nebVar.F0.getVideoHeight();
                    if (videoWidth > 0 && videoHeight > 0) {
                        bbb bbbVar = nebVar.O1;
                        bbbVar.k0 = videoWidth;
                        bbbVar.l0 = videoHeight;
                        bbbVar.z();
                    }
                }
                nebVar.m0(true);
                return;
            }
            nebVar.O1 = o;
            ra1.a(i, o);
            nebVar.P1 = false;
            int videoWidth2 = nebVar.F0.getVideoWidth();
            int videoHeight2 = nebVar.F0.getVideoHeight();
            if (videoWidth2 > 0 && videoHeight2 > 0) {
                bbb bbbVar2 = nebVar.O1;
                bbbVar2.k0 = videoWidth2;
                bbbVar2.l0 = videoHeight2;
                bbbVar2.z();
            }
            nebVar.K(new mdb(odbVar, (byte) 3), 0L);
        }
    }

    @Override
    public final void q(bf bfVar, int i) {
        int i2;
        byte b = this.a;
        boolean z = false;
        Object obj = this.b;
        switch (b) {
            case 7:
                ThemeActivity themeActivity = (ThemeActivity) ((po8) obj).b;
                if (pm.S1()) {
                    i2 = 18;
                } else {
                    i2 = 16;
                }
                boolean M0 = themeActivity.M0(i2);
                if (themeActivity.L0(17, true)) {
                    M0 = true;
                }
                if (M0) {
                    themeActivity.a.h(ThemeActivity.t0(themeActivity), new Object());
                    themeActivity.a.h(ThemeActivity.j0(themeActivity), new Object());
                }
                if (themeActivity.c != null) {
                    zue Q0 = ave.Q0("Blue");
                    zue B0 = ave.B0();
                    SparseArray sparseArray = Q0.e0;
                    byte b2 = ave.n;
                    yue yueVar = (yue) sparseArray.get(b2);
                    if (yueVar != null) {
                        vue vueVar = new vue();
                        vueVar.c = "d";
                        vueVar.a = "Blue_99_wp.jpg";
                        vueVar.b = "Blue_99_wp.jpg";
                        yueVar.y = vueVar;
                        Q0.v(vueVar);
                    }
                    if (Q0 != B0) {
                        Q0.u(b2);
                        ave.y1(Q0, true, false, true, false, false);
                        themeActivity.c.K1(Q0, null);
                        themeActivity.c.E0(0);
                        return;
                    } else if (Q0.c0 != b2) {
                        if (themeActivity.f == 1) {
                            z = true;
                        }
                        ave.K1(B0, z, b2, null);
                        themeActivity.a.g(themeActivity.y0);
                        return;
                    } else {
                        ave.t1(true);
                        return;
                    }
                }
                return;
            case 8:
                kxe kxeVar = (kxe) ((ina) obj).b;
                zue zueVar = kxeVar.j0;
                ave.i0(zueVar, kxeVar.w, true);
                ave.o();
                ave.s1(false, false);
                ws7.e().k(280, zueVar, Boolean.valueOf(kxeVar.k0), null, -1);
                kxeVar.finishFragment();
                return;
            default:
                ((nef) ((u4f) obj).b).M0(true);
                return;
        }
    }

    @Override
    public final void r(int i) {
        jjf jjfVar = (jjf) this.b;
        if (jjfVar.h == null && !jjfVar.f.e()) {
            jjfVar.w.f.e(false, true);
        }
        jjfVar.f();
    }

    @Override
    public final void s(long j, h48 h48Var) {
        p7h.b(j, h48Var, ((q3a) this.b).c);
    }

    @Override
    public final void t(RecyclerView recyclerView) {
        dd8.a(recyclerView);
    }

    @Override
    public final Object then(Task task) {
        ((CountDownLatch) this.b).countDown();
        return null;
    }

    @Override
    public final boolean u(View view) {
        return false;
    }

    public i9b(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void p() {
    }

    @Override
    public final void I(ImageReceiver imageReceiver) {
    }

    @Override
    public final void p1(ArrayList arrayList) {
    }

    @Override
    public final void t0(int i, Drawable drawable) {
    }

    @Override
    public final void o(View view, float f, float f2) {
    }
}
