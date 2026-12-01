package defpackage;
public abstract class oic extends nic {
    public w58[] a;
    public String b;
    public int c;

    public oic(oic oicVar) {
        this.a = null;
        this.c = 0;
        this.b = oicVar.b;
        this.a = c1f.e(oicVar.a);
    }

    public w58[] getPathData() {
        return this.a;
    }

    public String getPathName() {
        return this.b;
    }

    public void setPathData(w58[] w58VarArr) {
        if (!c1f.a(this.a, w58VarArr)) {
            this.a = c1f.e(w58VarArr);
            return;
        }
        w58[] w58VarArr2 = this.a;
        for (int i = 0; i < w58VarArr.length; i++) {
            w58VarArr2[i].a = w58VarArr[i].a;
            int i2 = 0;
            while (true) {
                float[] fArr = w58VarArr[i].b;
                if (i2 < fArr.length) {
                    w58VarArr2[i].b[i2] = fArr[i2];
                    i2++;
                }
            }
        }
    }

    public oic() {
        this.a = null;
        this.c = 0;
    }
}
