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
public final class ehc {
    public final byte a;
    public Object b;
    public Object c;
    public Object d;
    public Object e;
    public Object f;
    public Object g;
    public Object h;

    public ehc(Context context) {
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
        layoutParams.setTitle(ehc.class.getSimpleName());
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
                d76 d76Var = (d76) this.d;
                if (d76Var != null) {
                    d76Var.v();
                    this.d = null;
                }
                this.e = null;
                this.f = null;
                this.g = null;
                return;
            default:
                ss5 ss5Var = (ss5) this.d;
                if (ss5Var != null && ss5Var.c0) {
                    ss5Var.f(true);
                    return;
                }
                return;
        }
    }

    public final void c() {
        ss5 ss5Var = (ss5) this.e;
        if (ss5Var != null && ss5Var.c0) {
            ss5Var.f(true);
        }
    }

    public final void d(v2a v2aVar, ArrayList arrayList) {
        z6c z6cVar = (z6c) this.c;
        LinearLayout linearLayout = (LinearLayout) this.e;
        if (linearLayout != null) {
            linearLayout.removeAllViews();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                xv9 xv9Var = (xv9) obj;
                xh9 xh9Var = new xh9(v2aVar.getContext(), xv9Var, z6cVar);
                xh9Var.setPadding(cn.M(8.0f), 0, cn.M(12.0f), 0);
                xh9Var.setBackground(d7c.W(d7c.u0(d7c.c6, z6cVar), 0, 0));
                xh9Var.setOnClickListener(new o75(this, v2aVar, xv9Var, (byte) 18));
                ((LinearLayout) this.e).addView(xh9Var, eff.o(-1, 48));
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
        fArr[i3] = y50.y(fArr3[0], f4, 0.5f, 0.5f) * i;
        fArr[i3 + 1] = bs1.f(fArr3[1], f4, 0.5f, 0.5f) * i2;
        return fArr3[2] * f4;
    }

    public final void g(v2a v2aVar) {
        v2a v2aVar2 = (v2a) this.h;
        if (v2aVar2 != v2aVar) {
            if (v2aVar2 != null) {
                v2aVar2.setShowCommandBackground(false);
            }
            this.h = v2aVar;
            if (v2aVar != null) {
                v2aVar.setShowCommandBackground(true);
            }
        }
    }

    public final void h(ViewGroup viewGroup) {
        ViewGroup viewGroup2 = (ViewGroup) this.b;
        if (viewGroup2 == viewGroup) {
            return;
        }
        if (viewGroup2 != null) {
            ss5 ss5Var = (ss5) this.d;
            if (ss5Var != null) {
                viewGroup2.removeView(ss5Var);
                this.d = null;
            }
            ss5 ss5Var2 = (ss5) this.e;
            if (ss5Var2 != null) {
                ((ViewGroup) this.b).removeView(ss5Var2);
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
        if (((ss5) this.d) == null) {
            ss5 ss5Var = new ss5(view.getContext(), 3);
            ss5Var.s(8.0f);
            ss5Var.x(13.0f);
            Typeface o = cn.o();
            ss5Var.L.x(o);
            ss5Var.N.setTypeface(o);
            ss5Var.d = -1L;
            ss5Var.a0 = false;
            ss5Var.e = true;
            ss5Var.o(9.0f, 5.0f, 9.0f, 6.0f);
            this.d = ss5Var;
            ss5Var.setPadding(cn.M(4.0f), 0, cn.M(4.0f), 0);
            ((ViewGroup) this.b).addView((ss5) this.d, eff.e(-1, 48, 55));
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
                sb.append(uo6.a0(null, null, 2131743584, sb2.toString()));
            } else {
                a(j2);
            }
        }
        ((ss5) this.d).w(sb.toString(), false);
        view.getLocationInWindow(iArr2);
        ((ViewGroup) this.b).getLocationInWindow(iArr);
        ((ss5) this.d).z((iArr2[0] - iArr[0]) + f, (iArr2[1] - iArr[1]) + f2, true);
    }

    public final void j(float f, float f2, String str) {
        int[] iArr = (int[]) this.h;
        int[] iArr2 = (int[]) this.g;
        View view = (View) this.c;
        if (((ViewGroup) this.b) == null) {
            return;
        }
        if (((ss5) this.e) == null) {
            ss5 ss5Var = new ss5(view.getContext(), 3);
            ss5Var.s(8.0f);
            ss5Var.x(13.0f);
            ss5Var.d = 3500L;
            ss5Var.a0 = true;
            ss5Var.e = true;
            ss5Var.o(11.0f, 6.0f, 11.0f, 7.0f);
            this.e = ss5Var;
            ss5Var.setPadding(cn.M(8.0f), 0, cn.M(8.0f), 0);
            ((ViewGroup) this.b).addView((ss5) this.e, eff.e(-1, 48, 55));
        }
        ((ss5) this.e).w(str, false);
        view.getLocationInWindow(iArr2);
        ((ViewGroup) this.b).getLocationInWindow(iArr);
        ((ss5) this.e).z((iArr2[0] - iArr[0]) + f, (iArr2[1] - iArr[1]) + f2, true);
    }

    public final void k(v2a v2aVar, String str) {
        d76 d76Var;
        d76 d76Var2;
        if (str == null) {
            b();
            return;
        }
        ArrayList a = xv9.a(str);
        if (a.isEmpty()) {
            b();
            return;
        }
        g(v2aVar);
        if (((v2a) this.g) == v2aVar && a.equals((ArrayList) this.f) && (d76Var2 = (d76) this.d) != null && d76Var2.G()) {
            return;
        }
        if (((v2a) this.g) == v2aVar && (d76Var = (d76) this.d) != null && d76Var.G() && ((LinearLayout) this.e) != null) {
            this.f = a;
            d(v2aVar, a);
            ((d76) this.d).R();
            return;
        }
        b();
        g(v2aVar);
        this.g = v2aVar;
        this.f = a;
        LinearLayout linearLayout = new LinearLayout(v2aVar.getContext());
        this.e = linearLayout;
        linearLayout.setOrientation(1);
        d(v2aVar, a);
        d76 c = ((yv9) this.b).c(v2aVar.getEditText());
        c.h0 = true;
        c.s = (short) 0;
        c.t = false;
        c.r((LinearLayout) this.e, eff.o(220, -2));
        c.p0 = cn.M(240.0f);
        c.i = (byte) 3;
        c.d0(-cn.M(12.0f), 0.0f);
        c.p = new ov9(this, (byte) 1);
        c.w0 = true;
        if (c.G()) {
            c.F();
        }
        c.c0();
        this.d = c;
    }

    public ehc(View view) {
        this.a = (byte) 2;
        this.g = new int[2];
        this.h = new int[2];
        this.f = new StringBuilder();
        this.c = view;
    }

    public ehc(yv9 yv9Var, z6c z6cVar) {
        this.a = (byte) 1;
        this.b = yv9Var;
        this.c = z6cVar;
    }

    public ehc(byte b) {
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
