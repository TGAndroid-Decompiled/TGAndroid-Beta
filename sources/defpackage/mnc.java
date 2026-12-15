package defpackage;

import android.graphics.Matrix;
import android.graphics.Paint;
import java.util.ArrayList;
public final class mnc extends nnc {
    public final Matrix a;
    public final ArrayList b;
    public float c;
    public float d;
    public float e;
    public float f;
    public float g;
    public float h;
    public float i;
    public final Matrix j;
    public String k;

    public mnc(mnc mncVar, pt ptVar) {
        onc oncVar;
        this.a = new Matrix();
        this.b = new ArrayList();
        this.c = 0.0f;
        this.d = 0.0f;
        this.e = 0.0f;
        this.f = 1.0f;
        this.g = 1.0f;
        this.h = 0.0f;
        this.i = 0.0f;
        Matrix matrix = new Matrix();
        this.j = matrix;
        this.k = null;
        this.c = mncVar.c;
        this.d = mncVar.d;
        this.e = mncVar.e;
        this.f = mncVar.f;
        this.g = mncVar.g;
        this.h = mncVar.h;
        this.i = mncVar.i;
        String str = mncVar.k;
        this.k = str;
        if (str != null) {
            ptVar.put(str, this);
        }
        matrix.set(mncVar.j);
        ArrayList arrayList = mncVar.b;
        for (int i = 0; i < arrayList.size(); i++) {
            Object obj = arrayList.get(i);
            if (obj instanceof mnc) {
                this.b.add(new mnc((mnc) obj, ptVar));
            } else {
                if (obj instanceof lnc) {
                    lnc lncVar = (lnc) obj;
                    ?? oncVar2 = new onc(lncVar);
                    oncVar2.e = 0.0f;
                    oncVar2.g = 1.0f;
                    oncVar2.h = 1.0f;
                    oncVar2.i = 0.0f;
                    oncVar2.j = 1.0f;
                    oncVar2.k = 0.0f;
                    oncVar2.l = Paint.Cap.BUTT;
                    oncVar2.m = Paint.Join.MITER;
                    oncVar2.n = 4.0f;
                    oncVar2.d = lncVar.d;
                    oncVar2.e = lncVar.e;
                    oncVar2.g = lncVar.g;
                    oncVar2.f = lncVar.f;
                    oncVar2.c = lncVar.c;
                    oncVar2.h = lncVar.h;
                    oncVar2.i = lncVar.i;
                    oncVar2.j = lncVar.j;
                    oncVar2.k = lncVar.k;
                    oncVar2.l = lncVar.l;
                    oncVar2.m = lncVar.m;
                    oncVar2.n = lncVar.n;
                    oncVar = oncVar2;
                } else if (obj instanceof knc) {
                    oncVar = new onc((knc) obj);
                } else {
                    irb.b("Unknown object in the tree!");
                    throw null;
                }
                this.b.add(oncVar);
                Object obj2 = oncVar.b;
                if (obj2 != null) {
                    ptVar.put(obj2, oncVar);
                }
            }
        }
    }

    @Override
    public final boolean a() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.b;
            if (i >= arrayList.size()) {
                return false;
            }
            if (((nnc) arrayList.get(i)).a()) {
                return true;
            }
            i++;
        }
    }

    @Override
    public final boolean b(int[] iArr) {
        int i = 0;
        boolean z = false;
        while (true) {
            ArrayList arrayList = this.b;
            if (i < arrayList.size()) {
                z |= ((nnc) arrayList.get(i)).b(iArr);
                i++;
            } else {
                return z;
            }
        }
    }

    public final void c() {
        Matrix matrix = this.j;
        matrix.reset();
        matrix.postTranslate(-this.d, -this.e);
        matrix.postScale(this.f, this.g);
        matrix.postRotate(this.c, 0.0f, 0.0f);
        matrix.postTranslate(this.h + this.d, this.i + this.e);
    }

    public String getGroupName() {
        return this.k;
    }

    public Matrix getLocalMatrix() {
        return this.j;
    }

    public float getPivotX() {
        return this.d;
    }

    public float getPivotY() {
        return this.e;
    }

    public float getRotation() {
        return this.c;
    }

    public float getScaleX() {
        return this.f;
    }

    public float getScaleY() {
        return this.g;
    }

    public float getTranslateX() {
        return this.h;
    }

    public float getTranslateY() {
        return this.i;
    }

    public void setPivotX(float f) {
        if (f != this.d) {
            this.d = f;
            c();
        }
    }

    public void setPivotY(float f) {
        if (f != this.e) {
            this.e = f;
            c();
        }
    }

    public void setRotation(float f) {
        if (f != this.c) {
            this.c = f;
            c();
        }
    }

    public void setScaleX(float f) {
        if (f != this.f) {
            this.f = f;
            c();
        }
    }

    public void setScaleY(float f) {
        if (f != this.g) {
            this.g = f;
            c();
        }
    }

    public void setTranslateX(float f) {
        if (f != this.h) {
            this.h = f;
            c();
        }
    }

    public void setTranslateY(float f) {
        if (f != this.i) {
            this.i = f;
            c();
        }
    }

    public mnc() {
        this.a = new Matrix();
        this.b = new ArrayList();
        this.c = 0.0f;
        this.d = 0.0f;
        this.e = 0.0f;
        this.f = 1.0f;
        this.g = 1.0f;
        this.h = 0.0f;
        this.i = 0.0f;
        this.j = new Matrix();
        this.k = null;
    }
}
