package defpackage;
public final class pt9 {
    public int e;
    public final float[] a = new float[4];
    public final ot9[] b = {new ot9(), new ot9()};
    public final int[] c = new int[3];
    public final float[] d = new float[3];
    public final float[] f = new float[4];
    public final float[] g = new float[4];
    public final float[] h = new float[1];
    public final float[] i = new float[2];
    public final float[] j = new float[3];
    public final float[] k = new float[3];
    public final float[] l = new float[3];

    public final void a(float f, int i) {
        int i2;
        if (f > 0.0f) {
            ot9 ot9Var = this.b[i];
            if (ot9Var.g > 0.0f && ot9Var.c > ot9Var.a && ot9Var.d > ot9Var.b && (i2 = this.e) < 3) {
                this.c[i2] = i;
                this.d[i2] = Math.min(1.0f, f);
                this.e++;
            }
        }
    }
}
