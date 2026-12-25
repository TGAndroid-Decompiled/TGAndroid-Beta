package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.SurfaceTexture;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.util.Log;
import android.view.View;
import android.widget.FrameLayout;
import androidx.profileinstaller.ProfileInstallReceiver;
import java.io.IOException;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.ConcurrentModificationException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.telegram.messenger.ImageReceiver;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.SecretMediaViewer;
public final class ap8 implements q7, fp8, iid, zn0, cb9, cg9, y0d, cl, xz5, nd9, pja, md9, zza, qn6, sbc, cga, db5, h9, m4d {
    public final byte a;
    public Object b;

    public ap8(byte b) {
        this.a = b;
        switch (b) {
            case 4:
                this.b = new HashMap();
                return;
            case 28:
                return;
            default:
                this.b = new Paint();
                return;
        }
    }

    @Override
    public final int A1() {
        int i;
        switch (this.a) {
            case 6:
                ProfileActivity profileActivity = (ProfileActivity) this.b;
                mo0 mo0Var = profileActivity.X5;
                return d7c.q1(profileActivity.t2(), mo0Var.a(mo0Var.b));
            default:
                zn0 D = D();
                zn0 E = E();
                if (D != null) {
                    i = D.A1();
                } else {
                    i = 0;
                }
                if (E != null) {
                    return mr2.f(((e4b) this.b).a, E.A1(), i);
                }
                return i;
        }
    }

    @Override
    public final void B(int i, int i2, boolean z) {
        ((kx9) this.b).E0(i, i2, z);
    }

    @Override
    public final void C(dg9 dg9Var) {
        ng9 ng9Var = (ng9) this.b;
        FrameLayout frameLayout = ng9Var.f;
        if (frameLayout != null) {
            frameLayout.removeView(dg9Var);
        }
        if (ng9Var.J == dg9Var) {
            ng9Var.J = null;
        }
        bh9 bh9Var = ng9Var.d;
        if (bh9Var != null) {
            bh9Var.setScanHidden(false);
        }
    }

    @Override
    public final c8 C0(String str) {
        c4b c4bVar = ((a1b) this.b).h;
        return c4bVar.d(0, 0, null, str, true, true, c4bVar.q0);
    }

    public final zn0 D() {
        kf7 kf7Var = ((e4b) this.b).d;
        if (kf7Var != null) {
            return kf7Var.getMenuGlassColorProvider();
        }
        return null;
    }

    public final zn0 E() {
        kf7 kf7Var;
        e4b e4bVar = (e4b) this.b;
        if (e4bVar.a < 1.0f && (kf7Var = e4bVar.d) != null) {
            return kf7Var.getButtonsGlassColorProvider();
        }
        return null;
    }

    @Override
    public final int E0() {
        int i;
        switch (this.a) {
            case 6:
                ProfileActivity profileActivity = (ProfileActivity) this.b;
                mo0 mo0Var = profileActivity.X5;
                return mr2.f(profileActivity.t2(), 352321535, mo0Var.a(mo0Var.d));
            default:
                e4b e4bVar = (e4b) this.b;
                zn0 D = D();
                if (D != null && e4bVar.d.h()) {
                    i = D.E0();
                } else {
                    i = 0;
                }
                zn0 E = E();
                if (E != null) {
                    return mr2.f(e4bVar.a, E.E0(), i);
                }
                return i;
        }
    }

    @Override
    public final void F(tn6 tn6Var, long j, long j2, int i) {
        switch (this.a) {
            case 21:
                return;
            default:
                de8 de8Var = (de8) tn6Var;
                w26 w26Var = (w26) this.b;
                if (w26Var.a) {
                    on6 a = w26.a(de8Var, j, j2);
                    lr lrVar = (lr) w26Var.g;
                    lrVar.getClass();
                    lrVar.v(a, 8, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L, i);
                    return;
                }
                return;
        }
    }

    @Override
    public final void H(boolean z, float f) {
        ((aib) this.b).a(Boolean.FALSE, Float.valueOf(f));
    }

    @Override
    public final float I0() {
        float f;
        float f2 = -1.0f;
        switch (this.a) {
            case 6:
                return -1.0f;
            default:
                e4b e4bVar = (e4b) this.b;
                zn0 D = D();
                zn0 E = E();
                if (D != null) {
                    f2 = D.I0();
                }
                if (E != null) {
                    f = E.I0();
                } else {
                    f = f2;
                }
                if (f >= 0.0f && f2 >= 0.0f) {
                    return cn.V1(f, f2, e4bVar.a);
                }
                if (e4bVar.a < 0.5f) {
                    return f;
                }
                return f2;
        }
    }

    @Override
    public final float J0() {
        float f;
        float f2 = -1.0f;
        switch (this.a) {
            case 6:
                return -1.0f;
            default:
                e4b e4bVar = (e4b) this.b;
                zn0 D = D();
                zn0 E = E();
                if (D != null) {
                    f2 = D.J0();
                }
                if (E != null) {
                    f = E.J0();
                } else {
                    f = f2;
                }
                if (f >= 0.0f && f2 >= 0.0f) {
                    return cn.V1(f, f2, e4bVar.a);
                }
                if (e4bVar.a < 0.5f) {
                    return f;
                }
                return f2;
        }
    }

    public final void K(Runnable runnable) {
        Runnable runnable2 = (Runnable) ((HashMap) this.b).remove(runnable);
        if (runnable2 != null) {
            cn.r(runnable2);
        }
    }

    public final void L() {
        HashMap hashMap = (HashMap) this.b;
        for (Map.Entry entry : hashMap.entrySet()) {
            cn.r((Runnable) entry.getValue());
        }
        hashMap.clear();
    }

    public final void Q(float f) {
        ls8 ls8Var;
        switch (this.a) {
            case 2:
                PhotoViewer photoViewer = (PhotoViewer) this.b;
                if (photoViewer.J2 != null || ((ls8Var = photoViewer.j0) != null && ls8Var.y)) {
                    if (!photoViewer.L8 && photoViewer.b8.getVisibility() == 0) {
                        f = ((photoViewer.c8.getRightProgress() - photoViewer.c8.getLeftProgress()) * f) + photoViewer.c8.getLeftProgress();
                    }
                    long A0 = photoViewer.A0();
                    if (A0 == -9223372036854775807L) {
                        photoViewer.d3 = f;
                    } else {
                        photoViewer.D1((int) (f * ((float) A0)));
                    }
                    photoViewer.m2(false);
                    photoViewer.x3 = false;
                    return;
                }
                return;
            default:
                SecretMediaViewer secretMediaViewer = (SecretMediaViewer) this.b;
                yr8 yr8Var = secretMediaViewer.H;
                if (yr8Var != null) {
                    long U = yr8Var.U();
                    if (U != -9223372036854775807L) {
                        secretMediaViewer.H.p0(f * ((float) U), false);
                    }
                    secretMediaViewer.H.g0();
                    return;
                }
                return;
        }
    }

    @Override
    public final rn6 V(tn6 tn6Var, long j, long j2, IOException iOException, int i) {
        int i2;
        long j3;
        switch (this.a) {
            case 21:
                ((ib3) this.b).a.y(iOException);
                return ma7.y;
            default:
                de8 de8Var = (de8) tn6Var;
                rn6 rn6Var = ma7.y;
                w26 w26Var = (w26) this.b;
                if (w26Var.a) {
                    if (iOException instanceof uu5) {
                        i2 = ((uu5) iOException).c;
                    } else {
                        i2 = Integer.MAX_VALUE;
                    }
                    boolean z = false;
                    if (i2 == 410) {
                        ma7 ma7Var = (ma7) w26Var.j;
                        ma7Var.getClass();
                        ma7Var.l0(null);
                        a0c a0cVar = (a0c) w26Var.i;
                        a0cVar.getClass();
                        a0cVar.h();
                        j3 = -9223372036854775807L;
                    } else {
                        j3 = 300000;
                        if (i2 == 429) {
                            List list = (List) de8Var.d.d.get("Retry-After");
                            if (list != null) {
                                try {
                                    j3 = 1000 * Long.parseLong((String) list.get(0));
                                } catch (NumberFormatException unused) {
                                    b2e.g("SteeringManifestTracker", "Retry-After header string doesn't contain a parsable long");
                                }
                            }
                        } else {
                            zkb zkbVar = (zkb) w26Var.h;
                            if (zkbVar != null) {
                                long j4 = zkbVar.b;
                                if (j4 != -9223372036854775807L) {
                                    j3 = j4;
                                }
                            }
                        }
                    }
                    if (j3 != -9223372036854775807L) {
                        a0c a0cVar2 = (a0c) w26Var.i;
                        a0cVar2.getClass();
                        a0cVar2.g(new alb(w26Var, (byte) 1), j3);
                    } else {
                        z = true;
                    }
                    ((a0c) w26Var.d).f(new mj8(this, iOException, z));
                    on6 a = w26.a(de8Var, j, j2);
                    lr lrVar = (lr) w26Var.g;
                    lrVar.getClass();
                    lrVar.t(a, 8, iOException, z);
                }
                return rn6Var;
        }
    }

    @Override
    public final c8 X1(int i, Runnable runnable, String str, boolean z, boolean z2) {
        a1b a1bVar = (a1b) this.b;
        c8 e = a1bVar.h.e(0, i, str);
        if (z) {
            int i2 = d7c.j7;
            e.d(a1bVar.d0(i2), a1bVar.d0(i2));
        }
        e.setOnClickListener(new d13(this, z2, runnable));
        return e;
    }

    @Override
    public final void a(float f) {
        int i = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
        o4d o4dVar = (o4d) this.b;
        View[] viewArr = o4dVar.e;
        if (i == 0) {
            if (viewArr[1] != null) {
                o4dVar.G();
                o4dVar.h.put(o4dVar.f[1], viewArr[1]);
                o4dVar.removeView(viewArr[1]);
                o4dVar.F(viewArr[0], 0.0f);
                viewArr[1] = null;
            }
            o4dVar.A(o4dVar.b);
            return;
        }
        View view = viewArr[1];
        if (view == null) {
            return;
        }
        if (o4dVar.H) {
            o4dVar.F(view, (1.0f - f) * viewArr[0].getMeasuredWidth());
            View view2 = viewArr[0];
            o4dVar.F(view2, (-view2.getMeasuredWidth()) * f);
        } else {
            o4dVar.F(view, (1.0f - f) * (-viewArr[0].getMeasuredWidth()));
            View view3 = viewArr[0];
            o4dVar.F(view3, view3.getMeasuredWidth() * f);
        }
        o4dVar.x(false);
    }

    @Override
    public final boolean b() {
        o4d o4dVar = (o4d) this.b;
        if (!o4dVar.y && !o4dVar.L) {
            return true;
        }
        return false;
    }

    @Override
    public final void c() {
        op8 op8Var = (op8) this.b;
        op8Var.a.j0();
        op8Var.b.j0();
    }

    @Override
    public final void d(int i, boolean z) {
        o4d o4dVar = (o4d) this.b;
        o4dVar.H = z;
        o4dVar.d = i;
        o4dVar.K(1);
        o4dVar.z(i, z);
        View[] viewArr = o4dVar.e;
        int i2 = 0;
        View view = viewArr[0];
        if (view != null) {
            i2 = view.getMeasuredWidth();
        }
        View view2 = viewArr[1];
        if (view2 != null) {
            if (z) {
                o4dVar.F(view2, i2);
            } else {
                o4dVar.F(view2, -i2);
            }
        }
    }

    @Override
    public final void e() {
        ((o4d) this.b).q();
    }

    @Override
    public final int e0() {
        return ((o7c) this.b).b;
    }

    @Override
    public final void f(String str) {
        ng9 ng9Var = (ng9) this.b;
        if (ng9Var.getParentActivity() != null) {
            k31.u(ng9Var.getParentActivity(), str);
        }
    }

    @Override
    public final void g(int i, Serializable serializable) {
        String str;
        switch (i) {
            case 1:
                str = "RESULT_INSTALL_SUCCESS";
                break;
            case 2:
                str = "RESULT_ALREADY_INSTALLED";
                break;
            case 3:
                str = "RESULT_UNSUPPORTED_ART_VERSION";
                break;
            case 4:
                str = "RESULT_NOT_WRITABLE";
                break;
            case 5:
                str = "RESULT_DESIRED_FORMAT_UNSUPPORTED";
                break;
            case 6:
                str = "RESULT_BASELINE_PROFILE_NOT_FOUND";
                break;
            case 7:
                str = "RESULT_IO_EXCEPTION";
                break;
            case 8:
                str = "RESULT_PARSE_EXCEPTION";
                break;
            case 9:
            default:
                str = "";
                break;
            case 10:
                str = "RESULT_INSTALL_SKIP_FILE_SUCCESS";
                break;
            case 11:
                str = "RESULT_DELETE_SKIP_FILE_SUCCESS";
                break;
        }
        if (i != 6 && i != 7 && i != 8) {
            Log.d("ProfileInstaller", str);
        } else {
            Log.e("ProfileInstaller", str, (Throwable) serializable);
        }
        ((ProfileInstallReceiver) this.b).setResultCode(i);
    }

    @Override
    public final Object mo24get() {
        switch (this.a) {
            case 15:
                return new lba(lba.d, (Context) ((v9) this.b).a, "com.google.android.datatransport.events");
            default:
                return new wsa((s1b) ((md9) this.b).mo24get());
        }
    }

    @Override
    public final CharSequence getContentDescription() {
        o7c o7cVar = (o7c) this.b;
        return String.valueOf(Math.round((o7cVar.a.getProgress() * o7cVar.b) + 0.0f));
    }

    @Override
    public final void h() {
        Log.d("ProfileInstaller", "DIAGNOSTIC_PROFILE_IS_COMPRESSED");
    }

    @Override
    public final int i() {
        int i;
        kf7 kf7Var;
        switch (this.a) {
            case 6:
                ProfileActivity profileActivity = (ProfileActivity) this.b;
                mo0 mo0Var = profileActivity.X5;
                return d7c.q1(profileActivity.t2(), mo0Var.a(mo0Var.e));
            default:
                e4b e4bVar = (e4b) this.b;
                zn0 D = D();
                if (D != null) {
                    i = D.i();
                } else {
                    i = 0;
                }
                if (e4bVar.a < 1.0f && (kf7Var = e4bVar.d) != null) {
                    return mr2.f(e4bVar.a, kf7Var.getButtonsGlassBackgroundColor(), i);
                }
                return i;
        }
    }

    @Override
    public final boolean j(int i) {
        g4d g4dVar = ((o4d) this.b).P;
        if (g4dVar == null) {
            return false;
        }
        return g4dVar.c(i);
    }

    @Override
    public final int j0() {
        int i;
        switch (this.a) {
            case 6:
                ProfileActivity profileActivity = (ProfileActivity) this.b;
                mo0 mo0Var = profileActivity.X5;
                return mr2.f(profileActivity.t2(), 553648127, mo0Var.a(mo0Var.c));
            default:
                e4b e4bVar = (e4b) this.b;
                zn0 D = D();
                if (D != null && e4bVar.d.h()) {
                    i = D.j0();
                } else {
                    i = 0;
                }
                zn0 E = E();
                if (E != null) {
                    return mr2.f(e4bVar.a, E.j0(), i);
                }
                return i;
        }
    }

    @Override
    public final void k(String str) {
        ((op8) this.b).t0(str);
    }

    @Override
    public final float k1() {
        float f = 0.0f;
        switch (this.a) {
            case 6:
                return 0.0f;
            default:
                zn0 D = D();
                zn0 E = E();
                if (D != null) {
                    f = D.k1();
                }
                if (E != null) {
                    return cn.V1(E.k1(), f, ((e4b) this.b).a);
                }
                return f;
        }
    }

    @Override
    public final void l(tn6 tn6Var, long j, long j2, boolean z) {
        switch (this.a) {
            case 21:
                return;
            default:
                de8 de8Var = (de8) tn6Var;
                w26 w26Var = (w26) this.b;
                if (w26Var.a) {
                    on6 a = w26.a(de8Var, j, j2);
                    lr lrVar = (lr) w26Var.g;
                    lrVar.getClass();
                    lrVar.p(a, 8, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L);
                    return;
                }
                return;
        }
    }

    @Override
    public final int l1() {
        int i = 0;
        switch (this.a) {
            case 6:
                return 0;
            default:
                zn0 D = D();
                zn0 E = E();
                if (D != null) {
                    i = D.l1();
                }
                if (E != null) {
                    return mr2.f(((e4b) this.b).a, E.l1(), i);
                }
                return i;
        }
    }

    @Override
    public final void n(boolean z, float f) {
        o7c o7cVar = (o7c) this.b;
        o7cVar.e.L0(Math.round((o7cVar.b * f) + 0.0f), false);
    }

    @Override
    public final long o() {
        return ((pu7) this.b).i0;
    }

    @Override
    public final void onStateChanged(boolean z, int i) {
        pm9 pm9Var = (pm9) this.b;
        if (z && pm9Var.n.S() >= 0) {
            pm9Var.x = true;
        }
        mv8 mv8Var = pm9Var.f;
        s69 s69Var = pm9Var.y;
        mv8Var.a(z, true);
        cn.r(s69Var);
        if (z) {
            cn.h3(s69Var, 16L);
        }
    }

    @Override
    public final boolean onSurfaceDestroyed(SurfaceTexture surfaceTexture) {
        return false;
    }

    @Override
    public final void r(ImageReceiver imageReceiver) {
        ((a1a) this.b).u0(true);
    }

    @Override
    public final void t() {
        int i;
        int i2;
        gp8 gp8Var = (gp8) this.b;
        c8 c8Var = gp8Var.U;
        if (gp8Var.c0) {
            i = 2131744902;
        } else {
            i = 2131744901;
        }
        c8Var.setText(uo6.M0(i, null));
        c8 c8Var2 = gp8Var.U;
        if (gp8Var.c0) {
            i2 = 2131232234;
        } else {
            i2 = 2131232223;
        }
        c8Var2.setIcon(i2);
    }

    @Override
    public final void t0(Canvas canvas, vhd vhdVar) {
        Paint paint = (Paint) this.b;
        paint.setColor(vhdVar.j);
        paint.setAlpha(vhdVar.a);
        canvas.drawRect(vhdVar.b, paint);
    }

    @Override
    public final void u(tn6 tn6Var, long j, long j2) {
        boolean z;
        switch (this.a) {
            case 21:
                ib3 ib3Var = (ib3) this.b;
                synchronized (t4e.b) {
                    z = t4e.c;
                }
                if (!z) {
                    ib3Var.a.y(new IOException(new ConcurrentModificationException()));
                    return;
                }
                ib3Var.a();
                return;
            default:
                de8 de8Var = (de8) tn6Var;
                if (((w26) this.b).a) {
                    zkb zkbVar = (zkb) de8Var.f;
                    zkbVar.getClass();
                    w26 w26Var = (w26) this.b;
                    w26Var.h = zkbVar;
                    ((a0c) w26Var.d).f(new xab(this, zkbVar, (byte) 16));
                    w26 w26Var2 = (w26) this.b;
                    Uri uri = (Uri) w26Var2.e;
                    uri.getClass();
                    Uri uri2 = zkbVar.c;
                    if (uri2 != null) {
                        String uri3 = uri2.toString();
                        if (uri3 != null && tpf.a(uri3)[0] != -1) {
                            uri = uri2;
                        } else {
                            uri = tpf.d(uri.toString(), uri2.toString());
                        }
                    }
                    w26Var2.e = uri;
                    long j3 = zkbVar.b;
                    if (j3 == -9223372036854775807L) {
                        j3 = 300000;
                    }
                    a0c a0cVar = (a0c) ((w26) this.b).i;
                    a0cVar.getClass();
                    a0cVar.g(new alb((w26) this.b, (byte) 0), j3);
                    on6 a = w26.a(de8Var, j, j2);
                    lr lrVar = (lr) ((w26) this.b).g;
                    lrVar.getClass();
                    lrVar.q(a, 8);
                    return;
                }
                return;
        }
    }

    @Override
    public final void x(ArrayList arrayList) {
        g4d g4dVar = ((o4d) this.b).P;
        if (g4dVar == null) {
            return;
        }
        g4dVar.a(arrayList);
    }

    @Override
    public final int x0() {
        int i = 0;
        switch (this.a) {
            case 6:
                return 0;
            default:
                zn0 D = D();
                zn0 E = E();
                if (D != null) {
                    i = D.x0();
                }
                if (E != null) {
                    return mr2.f(((e4b) this.b).a, E.x0(), i);
                }
                return i;
        }
    }

    @Override
    public final void y0() {
        ((a1b) this.b).h.a(-1);
    }

    @Override
    public final void z(int i, int i2, float f, float f2, Matrix matrix) {
        ((pu7) this.b).e(i, i2, 0.0f, f, f2, matrix);
    }

    @Override
    public final void onRenderedFirstFrame() {
    }

    @Override
    public final void G() {
    }

    @Override
    public final void I() {
    }

    @Override
    public final void q() {
    }

    @Override
    public final void r0() {
    }

    @Override
    public final void w() {
    }

    @Override
    public final void D0(long j) {
    }

    @Override
    public final void J(float f) {
    }

    @Override
    public final void O(boolean z) {
    }

    @Override
    public final void S(float f) {
    }

    @Override
    public final void Z(long j) {
    }

    @Override
    public final void a0(boolean z) {
    }

    @Override
    public final void f0(float f) {
    }

    @Override
    public final void i0(float f) {
    }

    @Override
    public final void m(int i) {
    }

    @Override
    public final void onRenderedFirstFrame(pl plVar) {
    }

    @Override
    public final void onSeekFinished(pl plVar) {
    }

    @Override
    public final void onSeekStarted(pl plVar) {
    }

    @Override
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }

    @Override
    public final void p(float f) {
    }

    @Override
    public final void q0(float f) {
    }

    @Override
    public final void v(float f) {
    }

    @Override
    public final void w0(float f) {
    }

    public ap8(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void A(int i, Drawable drawable) {
    }

    @Override
    public final void P(float f, int i) {
    }

    @Override
    public final void c0(float f, int i) {
    }

    @Override
    public final void onError(a1d a1dVar, Exception exc) {
    }

    @Override
    public final void p0(float f, int i) {
    }

    @Override
    public final void y(long j, boolean z) {
    }

    @Override
    public final void z0(int i, long j) {
    }

    private final void M(tn6 tn6Var, long j, long j2, boolean z) {
    }

    private final void N(tn6 tn6Var, long j, long j2, int i) {
    }

    @Override
    public final void onVideoSizeChanged(int i, int i2, int i3, float f) {
    }

    @Override
    public final void s(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
    }
}
