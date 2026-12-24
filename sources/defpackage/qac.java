package defpackage;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.opengl.Matrix;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
public final class qac {
    public final byte a;
    public Object b;
    public Object c;
    public Object d;
    public Object e;
    public Object f;
    public Object g;
    public Object h;

    public qac(Context context) {
        this.a = (byte) 0;
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        this.e = layoutParams;
        this.f = new Rect();
        this.g = new int[2];
        this.h = new int[2];
        this.b = context;
        View inflate = LayoutInflater.from(context).inflate(2131492891, (ViewGroup) null);
        this.c = inflate;
        this.d = (TextView) inflate.findViewById(2131296515);
        layoutParams.setTitle(qac.class.getSimpleName());
        layoutParams.packageName = context.getPackageName();
        layoutParams.type = 1002;
        layoutParams.width = -2;
        layoutParams.height = -2;
        layoutParams.format = -3;
        layoutParams.windowAnimations = 2131755014;
        layoutParams.flags = 24;
    }

    public final void a(long j) {
        long max = Math.max(0L, j);
        long j2 = max / 60000;
        long j3 = (max / 1000) % 60;
        long j4 = (max / 10) % 100;
        StringBuilder sb = (StringBuilder) this.f;
        sb.append(j2);
        sb.append(':');
        if (j3 < 10) {
            sb.append('0');
        }
        sb.append(j3);
        sb.append('.');
        if (j4 < 10) {
            sb.append('0');
        }
        sb.append(j4);
    }

    public final void b() {
        switch (this.a) {
            case 1:
                g(null);
                g16 g16Var = (g16) this.d;
                if (g16Var != null) {
                    g16Var.v();
                    this.d = null;
                }
                this.e = null;
                this.f = null;
                this.g = null;
                return;
            default:
                in5 in5Var = (in5) this.d;
                if (in5Var != null && in5Var.W) {
                    in5Var.f(true);
                    return;
                }
                return;
        }
    }

    public final void c() {
        in5 in5Var = (in5) this.e;
        if (in5Var != null && in5Var.W) {
            in5Var.f(true);
        }
    }

    public final void d(dx9 dx9Var, ArrayList arrayList) {
        k0c k0cVar = (k0c) this.c;
        LinearLayout linearLayout = (LinearLayout) this.e;
        if (linearLayout != null) {
            linearLayout.removeAllViews();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                dq9 dq9Var = (dq9) obj;
                dc9 dc9Var = new dc9(dx9Var.getContext(), dq9Var, k0cVar);
                dc9Var.setPadding(bm.M(8.0f), 0, bm.M(12.0f), 0);
                dc9Var.setBackground(p0c.W(p0c.u0(p0c.c6, k0cVar), 0, 0));
                dc9Var.setOnClickListener(new p25(this, dx9Var, dq9Var, (byte) 18));
                ((LinearLayout) this.e).addView(dc9Var, n6f.o(-1, 48));
            }
        }
    }

    public final void e(int i, int i2, float f, float f2, boolean z, float[] fArr) {
        float f3;
        float f4;
        float[] fArr2 = (float[]) this.e;
        float[] fArr3 = (float[]) this.d;
        float[] fArr4 = (float[]) this.c;
        float[] fArr5 = (float[]) this.b;
        float f5 = (i - i2) / 0.3902439f;
        if (f5 <= 0.0f || f5 > i) {
            f5 = i;
        }
        Matrix.perspectiveM(fArr5, 0, (float) Math.toDegrees(Math.atan(0.09100712590841677d * (i2 / Math.max(1.0f, f5 / 1.64f))) * 2.0d), i / Math.max(1, i2), 0.1f, 20.0f);
        Matrix.setLookAtM(fArr4, 0, 0.0f, 0.0f, 6.7f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f);
        Matrix.setIdentityM(fArr3, 0);
        Matrix.rotateM(fArr3, 0, -f, 1.0f, 0.0f, 0.0f);
        Matrix.rotateM(fArr3, 0, -f2, 0.0f, 1.0f, 0.0f);
        Matrix.rotateM(fArr3, 0, 90.0f, 0.0f, 1.0f, 0.0f);
        Matrix.translateM(fArr3, 0, -0.02f, 0.0f, 0.0f);
        Matrix.scaleM(fArr3, 0, 0.965f, 0.965f, 0.965f);
        Matrix.multiplyMM(fArr2, 0, fArr4, 0, fArr3, 0);
        Matrix.multiplyMM((float[]) this.f, 0, fArr5, 0, fArr2, 0);
        if (z) {
            f3 = 0.0125f;
            f4 = 1.0f;
        } else {
            f3 = -0.0125f;
            f4 = -1.0f;
        }
        float f6 = -f4;
        f(f3, 0.618561f, f4, i, i2, fArr, 0);
        f(f3, 0.618561f, f6, i, i2, fArr, 2);
        f(f3, -0.593561f, f6, i, i2, fArr, 4);
        f(f3, -0.593561f, f4, i, i2, fArr, 6);
    }

    public final float f(float f, float f2, float f3, int i, int i2, float[] fArr, int i3) {
        float[] fArr2 = (float[]) this.g;
        fArr2[0] = f;
        fArr2[1] = f2;
        fArr2[2] = f3;
        fArr2[3] = 1.0f;
        float[] fArr3 = (float[]) this.h;
        Matrix.multiplyMV(fArr3, 0, (float[]) this.f, 0, fArr2, 0);
        float f4 = 1.0f / fArr3[3];
        fArr[i3] = o40.y(fArr3[0], f4, 0.5f, 0.5f) * i;
        fArr[i3 + 1] = xr1.i(fArr3[1], f4, 0.5f, 0.5f) * i2;
        return fArr3[2] * f4;
    }

    public final void g(dx9 dx9Var) {
        dx9 dx9Var2 = (dx9) this.h;
        if (dx9Var2 != dx9Var) {
            if (dx9Var2 != null) {
                dx9Var2.setShowCommandBackground(false);
            }
            this.h = dx9Var;
            if (dx9Var != null) {
                dx9Var.setShowCommandBackground(true);
            }
        }
    }

    public final void h(ViewGroup viewGroup) {
        ViewGroup viewGroup2 = (ViewGroup) this.b;
        if (viewGroup2 == viewGroup) {
            return;
        }
        if (viewGroup2 != null) {
            in5 in5Var = (in5) this.d;
            if (in5Var != null) {
                viewGroup2.removeView(in5Var);
                this.d = null;
            }
            in5 in5Var2 = (in5) this.e;
            if (in5Var2 != null) {
                ((ViewGroup) this.b).removeView(in5Var2);
                this.e = null;
            }
        }
        this.b = viewGroup;
    }

    public final void i(float f, float f2, long j, long j2) {
        String str;
        int[] iArr = (int[]) this.h;
        int[] iArr2 = (int[]) this.g;
        View view = (View) this.c;
        StringBuilder sb = (StringBuilder) this.f;
        if (((ViewGroup) this.b) == null) {
            return;
        }
        if (((in5) this.d) == null) {
            in5 in5Var = new in5(view.getContext(), 3);
            in5Var.r(8.0f);
            in5Var.w(13.0f);
            Typeface o = bm.o();
            in5Var.I.x(o);
            in5Var.K.setTypeface(o);
            in5Var.d = -1L;
            in5Var.U = false;
            in5Var.e = true;
            in5Var.n(9.0f, 5.0f, 9.0f, 6.0f);
            this.d = in5Var;
            in5Var.setPadding(bm.M(4.0f), 0, bm.M(4.0f), 0);
            ((ViewGroup) this.b).addView((in5) this.d, n6f.e(-1, 48, 55));
        }
        sb.setLength(0);
        a(j);
        if (j2 >= 0) {
            sb.append(" · ");
            if (j2 < 60000) {
                long j3 = (j2 / 10) % 100;
                StringBuilder sb2 = new StringBuilder();
                sb2.append(j2 / 1000);
                sb2.append(".");
                if (j3 < 10) {
                    str = "0";
                } else {
                    str = "";
                }
                sb2.append(str);
                sb2.append(j3);
                sb.append(wi6.a0(null, null, 2131743612, sb2.toString()));
            } else {
                a(j2);
            }
        }
        ((in5) this.d).v(sb.toString(), false);
        view.getLocationInWindow(iArr2);
        ((ViewGroup) this.b).getLocationInWindow(iArr);
        ((in5) this.d).y((iArr2[0] - iArr[0]) + f, (iArr2[1] - iArr[1]) + f2, true);
    }

    public final void j(float f, float f2, String str) {
        int[] iArr = (int[]) this.h;
        int[] iArr2 = (int[]) this.g;
        View view = (View) this.c;
        if (((ViewGroup) this.b) == null) {
            return;
        }
        if (((in5) this.e) == null) {
            in5 in5Var = new in5(view.getContext(), 3);
            in5Var.r(8.0f);
            in5Var.w(13.0f);
            in5Var.d = 3500L;
            in5Var.U = true;
            in5Var.e = true;
            in5Var.n(11.0f, 6.0f, 11.0f, 7.0f);
            this.e = in5Var;
            in5Var.setPadding(bm.M(8.0f), 0, bm.M(8.0f), 0);
            ((ViewGroup) this.b).addView((in5) this.e, n6f.e(-1, 48, 55));
        }
        ((in5) this.e).v(str, false);
        view.getLocationInWindow(iArr2);
        ((ViewGroup) this.b).getLocationInWindow(iArr);
        ((in5) this.e).y((iArr2[0] - iArr[0]) + f, (iArr2[1] - iArr[1]) + f2, true);
    }

    public final void k(dx9 dx9Var, String str) {
        g16 g16Var;
        g16 g16Var2;
        if (str == null) {
            b();
            return;
        }
        ArrayList a = dq9.a(str);
        if (a.isEmpty()) {
            b();
            return;
        }
        g(dx9Var);
        if (((dx9) this.g) == dx9Var && a.equals((ArrayList) this.f) && (g16Var2 = (g16) this.d) != null && g16Var2.G()) {
            return;
        }
        if (((dx9) this.g) == dx9Var && (g16Var = (g16) this.d) != null && g16Var.G() && ((LinearLayout) this.e) != null) {
            this.f = a;
            d(dx9Var, a);
            ((g16) this.d).R();
            return;
        }
        b();
        g(dx9Var);
        this.g = dx9Var;
        this.f = a;
        LinearLayout linearLayout = new LinearLayout(dx9Var.getContext());
        this.e = linearLayout;
        linearLayout.setOrientation(1);
        d(dx9Var, a);
        g16 d = ((eq9) this.b).d(dx9Var.getEditText());
        d.h0 = true;
        d.s = (short) 0;
        d.t = false;
        d.r((LinearLayout) this.e, n6f.o(220, -2));
        d.p0 = bm.M(240.0f);
        d.i = (byte) 3;
        d.d0(-bm.M(12.0f), 0.0f);
        d.p = new j69(this, (byte) 22);
        d.w0 = true;
        if (d.G()) {
            d.F();
        }
        d.c0();
        this.d = d;
    }

    public qac(View view) {
        this.a = (byte) 2;
        this.g = new int[2];
        this.h = new int[2];
        this.f = new StringBuilder();
        this.c = view;
    }

    public qac(eq9 eq9Var, k0c k0cVar) {
        this.a = (byte) 1;
        this.b = eq9Var;
        this.c = k0cVar;
    }

    public qac(byte b) {
        this.a = b;
        switch (b) {
            case 4:
                return;
            default:
                this.b = new float[16];
                this.c = new float[16];
                this.d = new float[16];
                this.e = new float[16];
                this.f = new float[16];
                this.g = new float[4];
                this.h = new float[4];
                return;
        }
    }
}
