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
public final class sve {
    public final byte a;
    public Object b;
    public Object c;
    public Object d;
    public Object e;
    public Object f;
    public Object g;
    public Object h;

    public sve(Context context) {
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
        layoutParams.setTitle(sve.class.getSimpleName());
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
                h16 h16Var = (h16) this.d;
                if (h16Var != null) {
                    h16Var.v();
                    this.d = null;
                }
                this.e = null;
                this.f = null;
                this.g = null;
                return;
            default:
                an5 an5Var = (an5) this.d;
                if (an5Var != null && an5Var.c0) {
                    an5Var.f(true);
                    return;
                }
                return;
        }
    }

    public final void c() {
        an5 an5Var = (an5) this.e;
        if (an5Var != null && an5Var.c0) {
            an5Var.f(true);
        }
    }

    public final void d(bw9 bw9Var, ArrayList arrayList) {
        ule uleVar = (ule) this.c;
        LinearLayout linearLayout = (LinearLayout) this.e;
        if (linearLayout != null) {
            linearLayout.removeAllViews();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ep9 ep9Var = (ep9) obj;
                kb9 kb9Var = new kb9(bw9Var.getContext(), ep9Var, uleVar);
                kb9Var.setPadding(nm.M(8.0f), 0, nm.M(12.0f), 0);
                kb9Var.setBackground(yle.W(yle.u0(yle.c6, uleVar), 0, 0));
                kb9Var.setOnClickListener(new l35(this, bw9Var, ep9Var, (byte) 18));
                ((LinearLayout) this.e).addView(kb9Var, euh.o(-1, 48));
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
        fArr[i3] = h50.y(fArr3[0], f4, 0.5f, 0.5f) * i;
        fArr[i3 + 1] = oq1.f(fArr3[1], f4, 0.5f, 0.5f) * i2;
        return fArr3[2] * f4;
    }

    public final void g(bw9 bw9Var) {
        bw9 bw9Var2 = (bw9) this.h;
        if (bw9Var2 != bw9Var) {
            if (bw9Var2 != null) {
                bw9Var2.setShowCommandBackground(false);
            }
            this.h = bw9Var;
            if (bw9Var != null) {
                bw9Var.setShowCommandBackground(true);
            }
        }
    }

    public final void h(ViewGroup viewGroup) {
        ViewGroup viewGroup2 = (ViewGroup) this.b;
        if (viewGroup2 == viewGroup) {
            return;
        }
        if (viewGroup2 != null) {
            an5 an5Var = (an5) this.d;
            if (an5Var != null) {
                viewGroup2.removeView(an5Var);
                this.d = null;
            }
            an5 an5Var2 = (an5) this.e;
            if (an5Var2 != null) {
                ((ViewGroup) this.b).removeView(an5Var2);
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
        if (((an5) this.d) == null) {
            an5 an5Var = new an5(view.getContext(), 3);
            an5Var.s(8.0f);
            an5Var.x(13.0f);
            Typeface o = nm.o();
            an5Var.L.x(o);
            an5Var.N.setTypeface(o);
            an5Var.d = -1L;
            an5Var.a0 = false;
            an5Var.e = true;
            an5Var.o(9.0f, 5.0f, 9.0f, 6.0f);
            this.d = an5Var;
            an5Var.setPadding(nm.M(4.0f), 0, nm.M(4.0f), 0);
            ((ViewGroup) this.b).addView((an5) this.d, euh.e(-1, 48, 55));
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
                sb.append(fj6.a0(null, null, 2131743550, sb2.toString()));
            } else {
                a(j2);
            }
        }
        ((an5) this.d).w(sb.toString(), false);
        view.getLocationInWindow(iArr2);
        ((ViewGroup) this.b).getLocationInWindow(iArr);
        ((an5) this.d).z((iArr2[0] - iArr[0]) + f, (iArr2[1] - iArr[1]) + f2, true);
    }

    public final void j(float f, float f2, String str) {
        int[] iArr = (int[]) this.h;
        int[] iArr2 = (int[]) this.g;
        View view = (View) this.c;
        if (((ViewGroup) this.b) == null) {
            return;
        }
        if (((an5) this.e) == null) {
            an5 an5Var = new an5(view.getContext(), 3);
            an5Var.s(8.0f);
            an5Var.x(13.0f);
            an5Var.d = 3500L;
            an5Var.a0 = true;
            an5Var.e = true;
            an5Var.o(11.0f, 6.0f, 11.0f, 7.0f);
            this.e = an5Var;
            an5Var.setPadding(nm.M(8.0f), 0, nm.M(8.0f), 0);
            ((ViewGroup) this.b).addView((an5) this.e, euh.e(-1, 48, 55));
        }
        ((an5) this.e).w(str, false);
        view.getLocationInWindow(iArr2);
        ((ViewGroup) this.b).getLocationInWindow(iArr);
        ((an5) this.e).z((iArr2[0] - iArr[0]) + f, (iArr2[1] - iArr[1]) + f2, true);
    }

    public final void k(bw9 bw9Var, String str) {
        h16 h16Var;
        h16 h16Var2;
        if (str == null) {
            b();
            return;
        }
        ArrayList a = ep9.a(str);
        if (a.isEmpty()) {
            b();
            return;
        }
        g(bw9Var);
        if (((bw9) this.g) == bw9Var && a.equals((ArrayList) this.f) && (h16Var2 = (h16) this.d) != null && h16Var2.G()) {
            return;
        }
        if (((bw9) this.g) == bw9Var && (h16Var = (h16) this.d) != null && h16Var.G() && ((LinearLayout) this.e) != null) {
            this.f = a;
            d(bw9Var, a);
            ((h16) this.d).R();
            return;
        }
        b();
        g(bw9Var);
        this.g = bw9Var;
        this.f = a;
        LinearLayout linearLayout = new LinearLayout(bw9Var.getContext());
        this.e = linearLayout;
        linearLayout.setOrientation(1);
        d(bw9Var, a);
        h16 b = ((fp9) this.b).b(bw9Var.getEditText());
        b.h0 = true;
        b.s = (short) 0;
        b.t = false;
        b.r((LinearLayout) this.e, euh.o(220, -2));
        b.p0 = nm.M(240.0f);
        b.i = (byte) 3;
        b.d0(-nm.M(12.0f), 0.0f);
        b.p = new um9(this, (byte) 4);
        b.w0 = true;
        if (b.G()) {
            b.F();
        }
        b.c0();
        this.d = b;
    }

    public sve(View view) {
        this.a = (byte) 2;
        this.g = new int[2];
        this.h = new int[2];
        this.f = new StringBuilder();
        this.c = view;
    }

    public sve(fp9 fp9Var, ule uleVar) {
        this.a = (byte) 1;
        this.b = fp9Var;
        this.c = uleVar;
    }

    public sve(byte b) {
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
