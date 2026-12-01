package defpackage;
public abstract class ric extends qic {
    public y58[] a;
    public String b;
    public int c;

    public ric(ric ricVar) {
        this.a = null;
        this.c = 0;
        this.b = ricVar.b;
        this.a = f1f.e(ricVar.a);
    }

    public y58[] getPathData() {
        return this.a;
    }

    public String getPathName() {
        return this.b;
    }

    public void setPathData(y58[] y58VarArr) {
        if (!f1f.a(this.a, y58VarArr)) {
            this.a = f1f.e(y58VarArr);
            return;
        }
        y58[] y58VarArr2 = this.a;
        for (int i = 0; i < y58VarArr.length; i++) {
            y58VarArr2[i].a = y58VarArr[i].a;
            int i2 = 0;
            while (true) {
                float[] fArr = y58VarArr[i].b;
                if (i2 < fArr.length) {
                    y58VarArr2[i].b[i2] = fArr[i2];
                    i2++;
                }
            }
        }
    }

    public ric() {
        this.a = null;
        this.c = 0;
    }
}
