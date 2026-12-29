package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.SurfaceTexture;
import android.os.SystemClock;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.LaunchActivity;
public final class ix0 implements mo8 {
    public static ix0 e;
    public float a;
    public Object b = new SparseIntArray();
    public Object c = new SparseIntArray();
    public Serializable d = {yle.A6, yle.o8, yle.A8, yle.y8, yle.z8, yle.C5, yle.rj};

    public static ArrayList a(long j, oe2 oe2Var) {
        ye5 ye5Var;
        ArrayList arrayList = oe2Var.f;
        ArrayList arrayList2 = new ArrayList();
        og5 og5Var = og5.r5;
        pe2 pe2Var = null;
        if (og5Var != null && (ye5Var = og5Var.S3) != null && ye5Var.b) {
            pe2Var = ye5Var.e;
        }
        if (pe2Var != null && e(oe2Var, pe2Var, j)) {
            arrayList2.add(pe2Var);
        }
        for (int i = 0; i < arrayList.size(); i++) {
            pe2 pe2Var2 = (pe2) arrayList.get(i);
            if (pe2Var2 != pe2Var && e(oe2Var, pe2Var2, j)) {
                arrayList2.add(pe2Var2);
            }
        }
        return arrayList2;
    }

    public static boolean e(oe2 oe2Var, pe2 pe2Var, long j) {
        u3c u3cVar;
        v3c v3cVar;
        String str;
        if (pe2Var != oe2Var.z && (u3cVar = pe2Var.a) != null && !u3cVar.self) {
            long G1 = dc7.G1(u3cVar.peer);
            if (G1 != j && oe2Var.d.f(G1) != null) {
                boolean z = pe2Var.b;
                u3c u3cVar2 = pe2Var.a;
                if (z) {
                    v3cVar = u3cVar2.presentation;
                } else {
                    v3cVar = u3cVar2.video;
                }
                if (v3cVar != null) {
                    if (z) {
                        str = u3cVar2.presentationEndpoint;
                    } else {
                        str = u3cVar2.videoEndpoint;
                    }
                    if (str != null) {
                        return true;
                    }
                    return false;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    public static void f() {
        po8 po8Var;
        ?? r4;
        ix0 ix0Var = e;
        if (ix0Var != null && (po8Var = (po8) ix0Var.b) != null && po8Var.f()) {
            th5 th5Var = th5.i0;
            po8 po8Var2 = (po8) e.b;
            boolean z = false;
            if (th5Var != null) {
                r4 = 1;
            } else {
                r4 = 0;
            }
            if (th5Var != null && th5Var.r) {
                z = true;
            }
            byte b = po8Var2.c;
            if (b != 3) {
                po8Var2.g = r4;
                po8Var2.h = z;
                if (b == 2) {
                    po8Var2.d = r4;
                } else {
                    po8Var2.c = r4;
                }
                po8Var2.b.d();
            }
        }
    }

    public static void h() {
        float f;
        String str;
        h1a.m();
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        oe2 oe2Var = null;
        if (sharedInstance != null && sharedInstance.groupCall != null && !sharedInstance.isHangingUp()) {
            ix0 ix0Var = e;
            ix0 ix0Var2 = ix0Var;
            if (ix0Var == null) {
                ?? obj = new Object();
                obj.a = 1.0f;
                e = obj;
                ix0Var2 = obj;
            }
            po8 po8Var = (po8) ix0Var2.b;
            if (po8Var == null || !po8Var.f()) {
                e.b = xe3.b().h(e);
                f();
            }
            ix0 ix0Var3 = e;
            if (((zh5) ix0Var3.c) == null) {
                VoIPService sharedInstance2 = VoIPService.getSharedInstance();
                VoIPService sharedInstance3 = VoIPService.getSharedInstance();
                if (sharedInstance3 != null) {
                    oe2Var = sharedInstance3.groupCall;
                }
                if (sharedInstance2 != null && oe2Var != null) {
                    ArrayList a = a(sharedInstance2.getSelfId(), oe2Var);
                    int max = Math.max(1, a.size());
                    float[] fArr = new float[max];
                    float[] fArr2 = new float[max];
                    Arrays.fill(fArr2, 1.0f);
                    StringBuilder sb = new StringBuilder();
                    for (int i = 0; i < a.size(); i++) {
                        pe2 pe2Var = (pe2) a.get(i);
                        float f2 = pe2Var.c;
                        if (f2 <= 0.0f) {
                            f2 = 0.0f;
                        }
                        fArr[i] = f2;
                        boolean z = pe2Var.b;
                        if (z) {
                            f = 2.0f;
                        } else {
                            f = 1.0f;
                        }
                        fArr2[i] = f;
                        u3c u3cVar = pe2Var.a;
                        if (z) {
                            str = u3cVar.presentationEndpoint;
                        } else {
                            str = u3cVar.videoEndpoint;
                        }
                        sb.append(str);
                        sb.append(':');
                        sb.append(Math.round(fArr[i] * 100.0f));
                        sb.append(';');
                    }
                    String sb2 = sb.toString();
                    if (!sb2.equals((String) ix0Var3.d)) {
                        ix0Var3.d = sb2;
                        ix0Var3.a = gwh.a(fArr, fArr2, 0.45f, 2.35f, null, 0.0f).a;
                    }
                }
            }
            ((po8) e.b).e();
            return;
        }
        ix0 ix0Var4 = e;
        if (ix0Var4 != null) {
            e = null;
            po8 po8Var2 = (po8) ix0Var4.b;
            if (po8Var2 != null) {
                ix0Var4.b = null;
                po8Var2.h();
            }
        }
    }

    @Override
    public final void B(Rect rect) {
        rect.setEmpty();
    }

    @Override
    public final View C(LaunchActivity launchActivity) {
        return new zh5(this, launchActivity);
    }

    @Override
    public final void D(View view) {
        ((zh5) view).h();
        if (((zh5) this.c) == view) {
            this.c = null;
        }
    }

    @Override
    public final boolean E() {
        return false;
    }

    @Override
    public final View G() {
        return null;
    }

    @Override
    public final boolean H() {
        if (og5.r5 != null && og5.s5) {
            return true;
        }
        return false;
    }

    @Override
    public final int J() {
        return 0;
    }

    @Override
    public final int L() {
        float f;
        zh5 zh5Var = (zh5) this.c;
        if (zh5Var != null) {
            f = zh5Var.n;
        } else {
            f = this.a;
        }
        return Math.round(f * 1000.0f);
    }

    @Override
    public final boolean P() {
        oe2 oe2Var;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        VoIPService sharedInstance2 = VoIPService.getSharedInstance();
        if (sharedInstance2 != null) {
            oe2Var = sharedInstance2.groupCall;
        } else {
            oe2Var = null;
        }
        if (sharedInstance != null && oe2Var != null && !sharedInstance.isHangingUp() && !oe2Var.k()) {
            r3c r3cVar = oe2Var.b;
            if (r3cVar == null || !r3cVar.rtmp_stream) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final boolean Q() {
        return false;
    }

    @Override
    public final hq8 S() {
        return null;
    }

    @Override
    public final boolean T() {
        return true;
    }

    @Override
    public final void U() {
        this.b = null;
        og5 og5Var = og5.r5;
        if (og5Var != null && og5Var.getWindow() != null) {
            og5Var.getWindow().getDecorView().setVisibility(0);
        }
        nm.h3(new xq3((byte) 14));
    }

    @Override
    public final void X(View view) {
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        boolean z = false;
        if (sharedInstance != null && sharedInstance.getVideoState(false) != 0) {
            z = true;
        }
        ixg.a = z;
        this.c = (zh5) view;
        og5 og5Var = og5.r5;
        if (og5Var != null) {
            og5Var.i1();
            if (og5Var.getWindow() != null) {
                og5Var.getWindow().getDecorView().setVisibility(4);
            }
        }
        zh5 zh5Var = (zh5) this.c;
        if (!zh5Var.w) {
            zh5Var.w = true;
            zh5Var.x = SystemClock.elapsedRealtime();
            VoIPService.getSharedInstance();
            zh5Var.K = ixg.c();
            zh5Var.f.a();
            zh5Var.i(true);
            nm.i3(zh5Var.M, 250L);
        }
        th5.k(view.getContext());
    }

    @Override
    public final int a0() {
        return 1000;
    }

    @Override
    public final sy9 b0() {
        return null;
    }

    public final int c(int i) {
        return so2.f(this.a, ((SparseIntArray) this.b).get(i), ((SparseIntArray) this.c).get(i));
    }

    @Override
    public final float d0() {
        return 0.0f;
    }

    @Override
    public final boolean g() {
        return true;
    }

    @Override
    public final void g0(int i, ArrayList arrayList) {
        ixg.a(i, arrayList, true);
    }

    @Override
    public final long getDuration() {
        return 0L;
    }

    public final void j(a aVar, float f) {
        this.a = f;
        int i = yle.A6;
        aVar.setTitleColor(c(i));
        aVar.setSubtitleColor(yle.q1(0.45f, c(i)));
        aVar.M(c(i), false);
        ImageView imageView = aVar.e;
        if (imageView != null) {
            imageView.setColorFilter(new PorterDuffColorFilter(c(i), PorterDuff.Mode.SRC_IN));
        }
        aVar.L(c(yle.o8), false);
    }

    @Override
    public final boolean j0() {
        return false;
    }

    @Override
    public final long k() {
        return 0L;
    }

    @Override
    public final boolean k0() {
        return true;
    }

    @Override
    public final void l(View view) {
        ixg.a = false;
        ((zh5) view).h();
        zh5 zh5Var = (zh5) this.c;
        if (zh5Var == view) {
            this.a = zh5Var.n;
            this.c = null;
        }
        og5 og5Var = og5.r5;
        if (og5Var != null) {
            if (og5Var.getWindow() != null) {
                og5Var.getWindow().getDecorView().setVisibility(0);
            }
            og5Var.j1();
        }
        th5.k(view.getContext());
    }

    @Override
    public final boolean l0() {
        return true;
    }

    public final void m(SparseIntArray sparseIntArray, int i, ule uleVar) {
        int i2;
        int i3;
        int[] iArr = (int[]) this.d;
        int i4 = 0;
        if (i == 0) {
            while (i4 < iArr.length) {
                int i5 = iArr[i4];
                sparseIntArray.put(i5, yle.u0(i5, uleVar));
                i4++;
            }
            return;
        }
        if (so2.h(i) < 0.5d) {
            i2 = -1;
        } else {
            i2 = -16777216;
        }
        int p = so2.p(i2, 60);
        while (i4 < iArr.length) {
            int i6 = iArr[i4];
            if (i6 != yle.A8 && i6 != yle.y8 && i6 != yle.z8 && i6 != (i3 = yle.C5)) {
                if (i6 == yle.rj) {
                    sparseIntArray.put(i6, so2.f(0.5f, i, i2));
                } else if (i6 != yle.o8 && i6 != i3) {
                    sparseIntArray.put(i6, i2);
                } else {
                    sparseIntArray.put(i6, p);
                }
            } else {
                sparseIntArray.put(i6, yle.u0(i6, uleVar));
            }
            i4++;
        }
    }

    @Override
    public final void m0(int i) {
        ixg.b(i, true);
        nm.i3(new xq3((byte) 14), 300L);
    }

    @Override
    public final int q() {
        return 10;
    }

    @Override
    public final void r(SurfaceTexture surfaceTexture, Bitmap bitmap) {
        surfaceTexture.release();
    }

    @Override
    public final boolean s() {
        return false;
    }

    @Override
    public final boolean u() {
        return true;
    }

    @Override
    public final boolean x(boolean z, float f, e9a e9aVar) {
        return false;
    }

    @Override
    public final boolean z() {
        return false;
    }

    @Override
    public final void K() {
    }

    @Override
    public final void Y() {
    }

    @Override
    public final void b() {
    }

    @Override
    public final void i() {
    }

    @Override
    public final void F(View view) {
    }

    @Override
    public final void I(qo8 qo8Var) {
    }

    @Override
    public final void N(float f) {
    }

    @Override
    public final void d(long j) {
    }

    @Override
    public final void i0(Canvas canvas, int i, int i2) {
    }
}
