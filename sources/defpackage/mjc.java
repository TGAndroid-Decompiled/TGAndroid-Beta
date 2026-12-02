package defpackage;

import android.graphics.Matrix;
import android.graphics.Paint;
import java.util.ArrayList;
public final class mjc extends njc {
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

    public mjc(mjc mjcVar, bt btVar) {
        ojc ojcVar;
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
        this.c = mjcVar.c;
        this.d = mjcVar.d;
        this.e = mjcVar.e;
        this.f = mjcVar.f;
        this.g = mjcVar.g;
        this.h = mjcVar.h;
        this.i = mjcVar.i;
        String str = mjcVar.k;
        this.k = str;
        if (str != null) {
            btVar.put(str, this);
        }
        matrix.set(mjcVar.j);
        ArrayList arrayList = mjcVar.b;
        for (int i = 0; i < arrayList.size(); i++) {
            Object obj = arrayList.get(i);
            if (obj instanceof mjc) {
                this.b.add(new mjc((mjc) obj, btVar));
            } else {
                if (obj instanceof ljc) {
                    ljc ljcVar = (ljc) obj;
                    ?? ojcVar2 = new ojc(ljcVar);
                    ojcVar2.e = 0.0f;
                    ojcVar2.g = 1.0f;
                    ojcVar2.h = 1.0f;
                    ojcVar2.i = 0.0f;
                    ojcVar2.j = 1.0f;
                    ojcVar2.k = 0.0f;
                    ojcVar2.l = Paint.Cap.BUTT;
                    ojcVar2.m = Paint.Join.MITER;
                    ojcVar2.n = 4.0f;
                    ojcVar2.d = ljcVar.d;
                    ojcVar2.e = ljcVar.e;
                    ojcVar2.g = ljcVar.g;
                    ojcVar2.f = ljcVar.f;
                    ojcVar2.c = ljcVar.c;
                    ojcVar2.h = ljcVar.h;
                    ojcVar2.i = ljcVar.i;
                    ojcVar2.j = ljcVar.j;
                    ojcVar2.k = ljcVar.k;
                    ojcVar2.l = ljcVar.l;
                    ojcVar2.m = ljcVar.m;
                    ojcVar2.n = ljcVar.n;
                    ojcVar = ojcVar2;
                } else if (obj instanceof kjc) {
                    ojcVar = new ojc((kjc) obj);
                } else {
                    knb.g("Unknown object in the tree!");
                    throw null;
                }
                this.b.add(ojcVar);
                Object obj2 = ojcVar.b;
                if (obj2 != null) {
                    btVar.put(obj2, ojcVar);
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
            if (((njc) arrayList.get(i)).a()) {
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
                z |= ((njc) arrayList.get(i)).b(iArr);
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

    public mjc() {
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
