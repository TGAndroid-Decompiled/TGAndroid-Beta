package defpackage;

import android.graphics.Matrix;
import android.graphics.Paint;
import java.util.ArrayList;
public final class pic extends qic {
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

    public pic(pic picVar, os osVar) {
        ric ricVar;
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
        this.c = picVar.c;
        this.d = picVar.d;
        this.e = picVar.e;
        this.f = picVar.f;
        this.g = picVar.g;
        this.h = picVar.h;
        this.i = picVar.i;
        String str = picVar.k;
        this.k = str;
        if (str != null) {
            osVar.put(str, this);
        }
        matrix.set(picVar.j);
        ArrayList arrayList = picVar.b;
        for (int i = 0; i < arrayList.size(); i++) {
            Object obj = arrayList.get(i);
            if (obj instanceof pic) {
                this.b.add(new pic((pic) obj, osVar));
            } else {
                if (obj instanceof oic) {
                    oic oicVar = (oic) obj;
                    ?? ricVar2 = new ric(oicVar);
                    ricVar2.e = 0.0f;
                    ricVar2.g = 1.0f;
                    ricVar2.h = 1.0f;
                    ricVar2.i = 0.0f;
                    ricVar2.j = 1.0f;
                    ricVar2.k = 0.0f;
                    ricVar2.l = Paint.Cap.BUTT;
                    ricVar2.m = Paint.Join.MITER;
                    ricVar2.n = 4.0f;
                    ricVar2.d = oicVar.d;
                    ricVar2.e = oicVar.e;
                    ricVar2.g = oicVar.g;
                    ricVar2.f = oicVar.f;
                    ricVar2.c = oicVar.c;
                    ricVar2.h = oicVar.h;
                    ricVar2.i = oicVar.i;
                    ricVar2.j = oicVar.j;
                    ricVar2.k = oicVar.k;
                    ricVar2.l = oicVar.l;
                    ricVar2.m = oicVar.m;
                    ricVar2.n = oicVar.n;
                    ricVar = ricVar2;
                } else if (obj instanceof nic) {
                    ricVar = new ric((nic) obj);
                } else {
                    qmb.g("Unknown object in the tree!");
                    throw null;
                }
                this.b.add(ricVar);
                Object obj2 = ricVar.b;
                if (obj2 != null) {
                    osVar.put(obj2, ricVar);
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
            if (((qic) arrayList.get(i)).a()) {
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
                z |= ((qic) arrayList.get(i)).b(iArr);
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

    public pic() {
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
