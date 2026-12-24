package defpackage;
public abstract class arc extends zqc {
    public yb8[] a;
    public String b;
    public int c;

    public arc(arc arcVar) {
        this.a = null;
        this.c = 0;
        this.b = arcVar.b;
        this.a = caf.e(arcVar.a);
    }

    public yb8[] getPathData() {
        return this.a;
    }

    public String getPathName() {
        return this.b;
    }

    public void setPathData(yb8[] yb8VarArr) {
        if (!caf.a(this.a, yb8VarArr)) {
            this.a = caf.e(yb8VarArr);
            return;
        }
        yb8[] yb8VarArr2 = this.a;
        for (int i = 0; i < yb8VarArr.length; i++) {
            yb8VarArr2[i].a = yb8VarArr[i].a;
            int i2 = 0;
            while (true) {
                float[] fArr = yb8VarArr[i].b;
                if (i2 < fArr.length) {
                    yb8VarArr2[i].b[i2] = fArr[i2];
                    i2++;
                }
            }
        }
    }

    public arc() {
        this.a = null;
        this.c = 0;
    }
}
