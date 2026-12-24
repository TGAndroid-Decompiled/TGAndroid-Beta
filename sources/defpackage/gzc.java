package defpackage;

import android.graphics.Matrix;
import android.graphics.Paint;
import java.util.ArrayList;
public final class gzc extends hzc {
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

    public gzc(gzc gzcVar, ru ruVar) {
        izc izcVar;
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
        this.c = gzcVar.c;
        this.d = gzcVar.d;
        this.e = gzcVar.e;
        this.f = gzcVar.f;
        this.g = gzcVar.g;
        this.h = gzcVar.h;
        this.i = gzcVar.i;
        String str = gzcVar.k;
        this.k = str;
        if (str != null) {
            ruVar.put(str, this);
        }
        matrix.set(gzcVar.j);
        ArrayList arrayList = gzcVar.b;
        for (int i = 0; i < arrayList.size(); i++) {
            Object obj = arrayList.get(i);
            if (obj instanceof gzc) {
                this.b.add(new gzc((gzc) obj, ruVar));
            } else {
                if (obj instanceof fzc) {
                    fzc fzcVar = (fzc) obj;
                    ?? izcVar2 = new izc(fzcVar);
                    izcVar2.e = 0.0f;
                    izcVar2.g = 1.0f;
                    izcVar2.h = 1.0f;
                    izcVar2.i = 0.0f;
                    izcVar2.j = 1.0f;
                    izcVar2.k = 0.0f;
                    izcVar2.l = Paint.Cap.BUTT;
                    izcVar2.m = Paint.Join.MITER;
                    izcVar2.n = 4.0f;
                    izcVar2.d = fzcVar.d;
                    izcVar2.e = fzcVar.e;
                    izcVar2.g = fzcVar.g;
                    izcVar2.f = fzcVar.f;
                    izcVar2.c = fzcVar.c;
                    izcVar2.h = fzcVar.h;
                    izcVar2.i = fzcVar.i;
                    izcVar2.j = fzcVar.j;
                    izcVar2.k = fzcVar.k;
                    izcVar2.l = fzcVar.l;
                    izcVar2.m = fzcVar.m;
                    izcVar2.n = fzcVar.n;
                    izcVar = izcVar2;
                } else if (obj instanceof ezc) {
                    izcVar = new izc((ezc) obj);
                } else {
                    w5c.h("Unknown object in the tree!");
                    throw null;
                }
                this.b.add(izcVar);
                Object obj2 = izcVar.b;
                if (obj2 != null) {
                    ruVar.put(obj2, izcVar);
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
            if (((hzc) arrayList.get(i)).a()) {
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
                z |= ((hzc) arrayList.get(i)).b(iArr);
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

    public gzc() {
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
