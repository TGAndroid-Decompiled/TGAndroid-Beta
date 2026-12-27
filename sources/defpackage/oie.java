package defpackage;
public abstract class oie extends nie {
    public hi8[] a;
    public String b;
    public int c;

    public oie(oie oieVar) {
        this.a = null;
        this.c = 0;
        this.b = oieVar.b;
        this.a = m3h.e(oieVar.a);
    }

    public hi8[] getPathData() {
        return this.a;
    }

    public String getPathName() {
        return this.b;
    }

    public void setPathData(hi8[] hi8VarArr) {
        if (!m3h.a(this.a, hi8VarArr)) {
            this.a = m3h.e(hi8VarArr);
            return;
        }
        hi8[] hi8VarArr2 = this.a;
        for (int i = 0; i < hi8VarArr.length; i++) {
            hi8VarArr2[i].a = hi8VarArr[i].a;
            int i2 = 0;
            while (true) {
                float[] fArr = hi8VarArr[i].b;
                if (i2 < fArr.length) {
                    hi8VarArr2[i].b[i2] = fArr[i2];
                    i2++;
                }
            }
        }
    }

    public oie() {
        this.a = null;
        this.c = 0;
    }
}
