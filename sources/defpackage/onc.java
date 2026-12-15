package defpackage;
public abstract class onc extends nnc {
    public da8[] a;
    public String b;
    public int c;

    public onc(onc oncVar) {
        this.a = null;
        this.c = 0;
        this.b = oncVar.b;
        this.a = l6f.e(oncVar.a);
    }

    public da8[] getPathData() {
        return this.a;
    }

    public String getPathName() {
        return this.b;
    }

    public void setPathData(da8[] da8VarArr) {
        if (!l6f.a(this.a, da8VarArr)) {
            this.a = l6f.e(da8VarArr);
            return;
        }
        da8[] da8VarArr2 = this.a;
        for (int i = 0; i < da8VarArr.length; i++) {
            da8VarArr2[i].a = da8VarArr[i].a;
            int i2 = 0;
            while (true) {
                float[] fArr = da8VarArr[i].b;
                if (i2 < fArr.length) {
                    da8VarArr2[i].b[i2] = fArr[i2];
                    i2++;
                }
            }
        }
    }

    public onc() {
        this.a = null;
        this.c = 0;
    }
}
