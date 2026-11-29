package defpackage;

import android.graphics.Matrix;
import android.graphics.Paint;
import java.util.ArrayList;
public final class ngc extends ogc {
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

    public ngc(ngc ngcVar, qt qtVar) {
        pgc pgcVar;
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
        this.c = ngcVar.c;
        this.d = ngcVar.d;
        this.e = ngcVar.e;
        this.f = ngcVar.f;
        this.g = ngcVar.g;
        this.h = ngcVar.h;
        this.i = ngcVar.i;
        String str = ngcVar.k;
        this.k = str;
        if (str != null) {
            qtVar.put(str, this);
        }
        matrix.set(ngcVar.j);
        ArrayList arrayList = ngcVar.b;
        for (int i = 0; i < arrayList.size(); i++) {
            Object obj = arrayList.get(i);
            if (obj instanceof ngc) {
                this.b.add(new ngc((ngc) obj, qtVar));
            } else {
                if (obj instanceof mgc) {
                    mgc mgcVar = (mgc) obj;
                    ?? pgcVar2 = new pgc(mgcVar);
                    pgcVar2.e = 0.0f;
                    pgcVar2.g = 1.0f;
                    pgcVar2.h = 1.0f;
                    pgcVar2.i = 0.0f;
                    pgcVar2.j = 1.0f;
                    pgcVar2.k = 0.0f;
                    pgcVar2.l = Paint.Cap.BUTT;
                    pgcVar2.m = Paint.Join.MITER;
                    pgcVar2.n = 4.0f;
                    pgcVar2.d = mgcVar.d;
                    pgcVar2.e = mgcVar.e;
                    pgcVar2.g = mgcVar.g;
                    pgcVar2.f = mgcVar.f;
                    pgcVar2.c = mgcVar.c;
                    pgcVar2.h = mgcVar.h;
                    pgcVar2.i = mgcVar.i;
                    pgcVar2.j = mgcVar.j;
                    pgcVar2.k = mgcVar.k;
                    pgcVar2.l = mgcVar.l;
                    pgcVar2.m = mgcVar.m;
                    pgcVar2.n = mgcVar.n;
                    pgcVar = pgcVar2;
                } else if (obj instanceof lgc) {
                    pgcVar = new pgc((lgc) obj);
                } else {
                    okb.g("Unknown object in the tree!");
                    throw null;
                }
                this.b.add(pgcVar);
                Object obj2 = pgcVar.b;
                if (obj2 != null) {
                    qtVar.put(obj2, pgcVar);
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
            if (((ogc) arrayList.get(i)).a()) {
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
                z |= ((ogc) arrayList.get(i)).b(iArr);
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

    public ngc() {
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
