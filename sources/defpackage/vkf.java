package defpackage;
public abstract class vkf extends ukf {
    public l78[] a;
    public String b;
    public int c;

    public vkf(vkf vkfVar) {
        this.a = null;
        this.c = 0;
        this.b = vkfVar.b;
        this.a = f6i.e(vkfVar.a);
    }

    public l78[] getPathData() {
        return this.a;
    }

    public String getPathName() {
        return this.b;
    }

    public void setPathData(l78[] l78VarArr) {
        if (!f6i.a(this.a, l78VarArr)) {
            this.a = f6i.e(l78VarArr);
            return;
        }
        l78[] l78VarArr2 = this.a;
        for (int i = 0; i < l78VarArr.length; i++) {
            l78VarArr2[i].a = l78VarArr[i].a;
            int i2 = 0;
            while (true) {
                float[] fArr = l78VarArr[i].b;
                if (i2 < fArr.length) {
                    l78VarArr2[i].b[i2] = fArr[i2];
                    i2++;
                }
            }
        }
    }

    public vkf() {
        this.a = null;
        this.c = 0;
    }
}
