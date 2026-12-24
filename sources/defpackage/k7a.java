package defpackage;
public final class k7a {
    public int e;
    public final float[] a = new float[4];
    public final j7a[] b = {new j7a(), new j7a()};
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
            j7a j7aVar = this.b[i];
            if (j7aVar.g > 0.0f && j7aVar.c > j7aVar.a && j7aVar.d > j7aVar.b && (i2 = this.e) < 3) {
                this.c[i2] = i;
                this.d[i2] = Math.min(1.0f, f);
                this.e++;
            }
        }
    }
}
