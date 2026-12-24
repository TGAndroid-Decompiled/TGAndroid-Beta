package defpackage;

import android.graphics.RectF;
import java.util.Arrays;
public final class p00 {
    public float B;
    public int C;
    public float D;
    public float E;
    public float F;
    public float G;
    public float H;
    public int K;
    public Object M;
    public Object N;
    public int a;
    public int c;
    public int d;
    public int e;
    public int f;
    public int g;
    public int h;
    public int i;
    public float j;
    public float l;
    public boolean m;
    public float n;
    public float o;
    public float p;
    public float q;
    public boolean r;
    public float s;
    public float t;
    public float u;
    public float v;
    public int w;
    public boolean x;
    public float z;
    public final int[] b = new int[2];
    public final float[] k = new float[2];
    public final RectF y = new RectF();
    public final RectF A = new RectF();
    public float[] I = new float[48];
    public float[] J = new float[48];
    public int L = -1;

    public final void a(float f) {
        int i = this.K;
        float[] fArr = this.I;
        if (i == fArr.length) {
            this.I = Arrays.copyOf(fArr, i << 1);
            this.J = Arrays.copyOf(this.J, this.K << 1);
        }
        float[] fArr2 = this.I;
        int i2 = this.K;
        this.K = i2 + 1;
        fArr2[i2] = f;
    }
}
