package defpackage;
public abstract class b9f extends a9f {
    public ja8[] a;
    public String b;
    public int c;

    public b9f(b9f b9fVar) {
        this.a = null;
        this.c = 0;
        this.b = b9fVar.b;
        this.a = luh.e(b9fVar.a);
    }

    public ja8[] getPathData() {
        return this.a;
    }

    public String getPathName() {
        return this.b;
    }

    public void setPathData(ja8[] ja8VarArr) {
        if (!luh.a(this.a, ja8VarArr)) {
            this.a = luh.e(ja8VarArr);
            return;
        }
        ja8[] ja8VarArr2 = this.a;
        for (int i = 0; i < ja8VarArr.length; i++) {
            ja8VarArr2[i].a = ja8VarArr[i].a;
            int i2 = 0;
            while (true) {
                float[] fArr = ja8VarArr[i].b;
                if (i2 < fArr.length) {
                    ja8VarArr2[i].b[i2] = fArr[i2];
                    i2++;
                }
            }
        }
    }

    public b9f() {
        this.a = null;
        this.c = 0;
    }
}
