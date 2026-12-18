package defpackage;

import android.graphics.Matrix;
import android.graphics.Paint;
import java.util.ArrayList;
public final class uwc extends vwc {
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

    public uwc(uwc uwcVar, rt rtVar) {
        wwc wwcVar;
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
        this.c = uwcVar.c;
        this.d = uwcVar.d;
        this.e = uwcVar.e;
        this.f = uwcVar.f;
        this.g = uwcVar.g;
        this.h = uwcVar.h;
        this.i = uwcVar.i;
        String str = uwcVar.k;
        this.k = str;
        if (str != null) {
            rtVar.put(str, this);
        }
        matrix.set(uwcVar.j);
        ArrayList arrayList = uwcVar.b;
        for (int i = 0; i < arrayList.size(); i++) {
            Object obj = arrayList.get(i);
            if (obj instanceof uwc) {
                this.b.add(new uwc((uwc) obj, rtVar));
            } else {
                if (obj instanceof twc) {
                    twc twcVar = (twc) obj;
                    ?? wwcVar2 = new wwc(twcVar);
                    wwcVar2.e = 0.0f;
                    wwcVar2.g = 1.0f;
                    wwcVar2.h = 1.0f;
                    wwcVar2.i = 0.0f;
                    wwcVar2.j = 1.0f;
                    wwcVar2.k = 0.0f;
                    wwcVar2.l = Paint.Cap.BUTT;
                    wwcVar2.m = Paint.Join.MITER;
                    wwcVar2.n = 4.0f;
                    wwcVar2.d = twcVar.d;
                    wwcVar2.e = twcVar.e;
                    wwcVar2.g = twcVar.g;
                    wwcVar2.f = twcVar.f;
                    wwcVar2.c = twcVar.c;
                    wwcVar2.h = twcVar.h;
                    wwcVar2.i = twcVar.i;
                    wwcVar2.j = twcVar.j;
                    wwcVar2.k = twcVar.k;
                    wwcVar2.l = twcVar.l;
                    wwcVar2.m = twcVar.m;
                    wwcVar2.n = twcVar.n;
                    wwcVar = wwcVar2;
                } else if (obj instanceof swc) {
                    wwcVar = new wwc((swc) obj);
                } else {
                    wzb.b("Unknown object in the tree!");
                    throw null;
                }
                this.b.add(wwcVar);
                Object obj2 = wwcVar.b;
                if (obj2 != null) {
                    rtVar.put(obj2, wwcVar);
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
            if (((vwc) arrayList.get(i)).a()) {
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
                z |= ((vwc) arrayList.get(i)).b(iArr);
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

    public uwc() {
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
