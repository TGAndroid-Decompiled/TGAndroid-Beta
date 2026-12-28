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
public final class ix0 implements um8 {
    public static ix0 e;
    public float a;
    public Object b = new SparseIntArray();
    public Object c = new SparseIntArray();
    public Serializable d = {aje.A6, aje.o8, aje.A8, aje.y8, aje.z8, aje.C5, aje.rj};

    public static ArrayList a(long j, ne2 ne2Var) {
        we5 we5Var;
        ArrayList arrayList = ne2Var.f;
        ArrayList arrayList2 = new ArrayList();
        mg5 mg5Var = mg5.r5;
        oe2 oe2Var = null;
        if (mg5Var != null && (we5Var = mg5Var.S3) != null && we5Var.b) {
            oe2Var = we5Var.e;
        }
        if (oe2Var != null && e(ne2Var, oe2Var, j)) {
            arrayList2.add(oe2Var);
        }
        for (int i = 0; i < arrayList.size(); i++) {
            oe2 oe2Var2 = (oe2) arrayList.get(i);
            if (oe2Var2 != oe2Var && e(ne2Var, oe2Var2, j)) {
                arrayList2.add(oe2Var2);
            }
        }
        return arrayList2;
    }

    public static boolean e(ne2 ne2Var, oe2 oe2Var, long j) {
        d1c d1cVar;
        e1c e1cVar;
        String str;
        if (oe2Var != ne2Var.z && (d1cVar = oe2Var.a) != null && !d1cVar.self) {
            long G1 = xa7.G1(d1cVar.peer);
            if (G1 != j && ne2Var.d.f(G1) != null) {
                boolean z = oe2Var.b;
                d1c d1cVar2 = oe2Var.a;
                if (z) {
                    e1cVar = d1cVar2.presentation;
                } else {
                    e1cVar = d1cVar2.video;
                }
                if (e1cVar != null) {
                    if (z) {
                        str = d1cVar2.presentationEndpoint;
                    } else {
                        str = d1cVar2.videoEndpoint;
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
        xm8 xm8Var;
        ?? r4;
        ix0 ix0Var = e;
        if (ix0Var != null && (xm8Var = (xm8) ix0Var.b) != null && xm8Var.f()) {
            rh5 rh5Var = rh5.i0;
            xm8 xm8Var2 = (xm8) e.b;
            boolean z = false;
            if (rh5Var != null) {
                r4 = 1;
            } else {
                r4 = 0;
            }
            if (rh5Var != null && rh5Var.r) {
                z = true;
            }
            byte b = xm8Var2.c;
            if (b != 3) {
                xm8Var2.g = r4;
                xm8Var2.h = z;
                if (b == 2) {
                    xm8Var2.d = r4;
                } else {
                    xm8Var2.c = r4;
                }
                xm8Var2.b.d();
            }
        }
    }

    public static void h() {
        float f;
        String str;
        oz9.m();
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        ne2 ne2Var = null;
        if (sharedInstance != null && sharedInstance.groupCall != null && !sharedInstance.isHangingUp()) {
            ix0 ix0Var = e;
            ix0 ix0Var2 = ix0Var;
            if (ix0Var == null) {
                ?? obj = new Object();
                obj.a = 1.0f;
                e = obj;
                ix0Var2 = obj;
            }
            xm8 xm8Var = (xm8) ix0Var2.b;
            if (xm8Var == null || !xm8Var.f()) {
                e.b = we3.b().h(e);
                f();
            }
            ix0 ix0Var3 = e;
            if (((xh5) ix0Var3.c) == null) {
                VoIPService sharedInstance2 = VoIPService.getSharedInstance();
                VoIPService sharedInstance3 = VoIPService.getSharedInstance();
                if (sharedInstance3 != null) {
                    ne2Var = sharedInstance3.groupCall;
                }
                if (sharedInstance2 != null && ne2Var != null) {
                    ArrayList a = a(sharedInstance2.getSelfId(), ne2Var);
                    int max = Math.max(1, a.size());
                    float[] fArr = new float[max];
                    float[] fArr2 = new float[max];
                    Arrays.fill(fArr2, 1.0f);
                    StringBuilder sb = new StringBuilder();
                    for (int i = 0; i < a.size(); i++) {
                        oe2 oe2Var = (oe2) a.get(i);
                        float f2 = oe2Var.c;
                        if (f2 <= 0.0f) {
                            f2 = 0.0f;
                        }
                        fArr[i] = f2;
                        boolean z = oe2Var.b;
                        if (z) {
                            f = 2.0f;
                        } else {
                            f = 1.0f;
                        }
                        fArr2[i] = f;
                        d1c d1cVar = oe2Var.a;
                        if (z) {
                            str = d1cVar.presentationEndpoint;
                        } else {
                            str = d1cVar.videoEndpoint;
                        }
                        sb.append(str);
                        sb.append(':');
                        sb.append(Math.round(fArr[i] * 100.0f));
                        sb.append(';');
                    }
                    String sb2 = sb.toString();
                    if (!sb2.equals((String) ix0Var3.d)) {
                        ix0Var3.d = sb2;
                        ix0Var3.a = nsh.a(fArr, fArr2, 0.45f, 2.35f, null, 0.0f).a;
                    }
                }
            }
            ((xm8) e.b).e();
            return;
        }
        ix0 ix0Var4 = e;
        if (ix0Var4 != null) {
            e = null;
            xm8 xm8Var2 = (xm8) ix0Var4.b;
            if (xm8Var2 != null) {
                ix0Var4.b = null;
                xm8Var2.h();
            }
        }
    }

    @Override
    public final void B(Rect rect) {
        rect.setEmpty();
    }

    @Override
    public final View C(LaunchActivity launchActivity) {
        return new xh5(this, launchActivity);
    }

    @Override
    public final void D(View view) {
        ((xh5) view).h();
        if (((xh5) this.c) == view) {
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
        if (mg5.r5 != null && mg5.s5) {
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
        xh5 xh5Var = (xh5) this.c;
        if (xh5Var != null) {
            f = xh5Var.n;
        } else {
            f = this.a;
        }
        return Math.round(f * 1000.0f);
    }

    @Override
    public final boolean P() {
        ne2 ne2Var;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        VoIPService sharedInstance2 = VoIPService.getSharedInstance();
        if (sharedInstance2 != null) {
            ne2Var = sharedInstance2.groupCall;
        } else {
            ne2Var = null;
        }
        if (sharedInstance != null && ne2Var != null && !sharedInstance.isHangingUp() && !ne2Var.k()) {
            a1c a1cVar = ne2Var.b;
            if (a1cVar == null || !a1cVar.rtmp_stream) {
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
    public final po8 S() {
        return null;
    }

    @Override
    public final boolean T() {
        return true;
    }

    @Override
    public final void U() {
        this.b = null;
        mg5 mg5Var = mg5.r5;
        if (mg5Var != null && mg5Var.getWindow() != null) {
            mg5Var.getWindow().getDecorView().setVisibility(0);
        }
        nm.h3(new wq3((byte) 14));
    }

    @Override
    public final void X(View view) {
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        boolean z = false;
        if (sharedInstance != null && sharedInstance.getVideoState(false) != 0) {
            z = true;
        }
        ttg.a = z;
        this.c = (xh5) view;
        mg5 mg5Var = mg5.r5;
        if (mg5Var != null) {
            mg5Var.i1();
            if (mg5Var.getWindow() != null) {
                mg5Var.getWindow().getDecorView().setVisibility(4);
            }
        }
        xh5 xh5Var = (xh5) this.c;
        if (!xh5Var.w) {
            xh5Var.w = true;
            xh5Var.x = SystemClock.elapsedRealtime();
            VoIPService.getSharedInstance();
            xh5Var.K = ttg.c();
            xh5Var.f.a();
            xh5Var.i(true);
            nm.i3(xh5Var.M, 250L);
        }
        rh5.k(view.getContext());
    }

    @Override
    public final int Z() {
        return 1000;
    }

    @Override
    public final yw9 a0() {
        return null;
    }

    @Override
    public final float b0() {
        return 0.0f;
    }

    public final int c(int i) {
        return ro2.f(this.a, ((SparseIntArray) this.b).get(i), ((SparseIntArray) this.c).get(i));
    }

    @Override
    public final void d0(int i, ArrayList arrayList) {
        ttg.a(i, arrayList, true);
    }

    @Override
    public final boolean g() {
        return true;
    }

    @Override
    public final long getDuration() {
        return 0L;
    }

    @Override
    public final boolean i0() {
        return false;
    }

    public final void j(a aVar, float f) {
        this.a = f;
        int i = aje.A6;
        aVar.setTitleColor(c(i));
        aVar.setSubtitleColor(aje.q1(0.45f, c(i)));
        aVar.M(c(i), false);
        ImageView imageView = aVar.e;
        if (imageView != null) {
            imageView.setColorFilter(new PorterDuffColorFilter(c(i), PorterDuff.Mode.SRC_IN));
        }
        aVar.L(c(aje.o8), false);
    }

    @Override
    public final boolean j0() {
        return true;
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
        ttg.a = false;
        ((xh5) view).h();
        xh5 xh5Var = (xh5) this.c;
        if (xh5Var == view) {
            this.a = xh5Var.n;
            this.c = null;
        }
        mg5 mg5Var = mg5.r5;
        if (mg5Var != null) {
            if (mg5Var.getWindow() != null) {
                mg5Var.getWindow().getDecorView().setVisibility(0);
            }
            mg5Var.j1();
        }
        rh5.k(view.getContext());
    }

    @Override
    public final void l0(int i) {
        ttg.b(i, true);
        nm.i3(new wq3((byte) 14), 300L);
    }

    public final void m(SparseIntArray sparseIntArray, int i, wie wieVar) {
        int i2;
        int i3;
        int[] iArr = (int[]) this.d;
        int i4 = 0;
        if (i == 0) {
            while (i4 < iArr.length) {
                int i5 = iArr[i4];
                sparseIntArray.put(i5, aje.u0(i5, wieVar));
                i4++;
            }
            return;
        }
        if (ro2.h(i) < 0.5d) {
            i2 = -1;
        } else {
            i2 = -16777216;
        }
        int p = ro2.p(i2, 60);
        while (i4 < iArr.length) {
            int i6 = iArr[i4];
            if (i6 != aje.A8 && i6 != aje.y8 && i6 != aje.z8 && i6 != (i3 = aje.C5)) {
                if (i6 == aje.rj) {
                    sparseIntArray.put(i6, ro2.f(0.5f, i, i2));
                } else if (i6 != aje.o8 && i6 != i3) {
                    sparseIntArray.put(i6, i2);
                } else {
                    sparseIntArray.put(i6, p);
                }
            } else {
                sparseIntArray.put(i6, aje.u0(i6, wieVar));
            }
            i4++;
        }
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
    public final boolean x(boolean z, float f, j7a j7aVar) {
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
    public final void I(ym8 ym8Var) {
    }

    @Override
    public final void N(float f) {
    }

    @Override
    public final void d(long j) {
    }

    @Override
    public final void h0(Canvas canvas, int i, int i2) {
    }
}
