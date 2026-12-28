package defpackage;
public final class tx9 {
    public int e;
    public final float[] a = new float[4];
    public final sx9[] b = {new sx9(), new sx9()};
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
            sx9 sx9Var = this.b[i];
            if (sx9Var.g > 0.0f && sx9Var.c > sx9Var.a && sx9Var.d > sx9Var.b && (i2 = this.e) < 3) {
                this.c[i2] = i;
                this.d[i2] = Math.min(1.0f, f);
                this.e++;
            }
        }
    }
}
