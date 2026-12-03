package defpackage;

import android.graphics.Matrix;
import android.graphics.Paint;
import java.util.ArrayList;
public final class ljc extends mjc {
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

    public ljc(ljc ljcVar, bt btVar) {
        njc njcVar;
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
        this.c = ljcVar.c;
        this.d = ljcVar.d;
        this.e = ljcVar.e;
        this.f = ljcVar.f;
        this.g = ljcVar.g;
        this.h = ljcVar.h;
        this.i = ljcVar.i;
        String str = ljcVar.k;
        this.k = str;
        if (str != null) {
            btVar.put(str, this);
        }
        matrix.set(ljcVar.j);
        ArrayList arrayList = ljcVar.b;
        for (int i = 0; i < arrayList.size(); i++) {
            Object obj = arrayList.get(i);
            if (obj instanceof ljc) {
                this.b.add(new ljc((ljc) obj, btVar));
            } else {
                if (obj instanceof kjc) {
                    kjc kjcVar = (kjc) obj;
                    ?? njcVar2 = new njc(kjcVar);
                    njcVar2.e = 0.0f;
                    njcVar2.g = 1.0f;
                    njcVar2.h = 1.0f;
                    njcVar2.i = 0.0f;
                    njcVar2.j = 1.0f;
                    njcVar2.k = 0.0f;
                    njcVar2.l = Paint.Cap.BUTT;
                    njcVar2.m = Paint.Join.MITER;
                    njcVar2.n = 4.0f;
                    njcVar2.d = kjcVar.d;
                    njcVar2.e = kjcVar.e;
                    njcVar2.g = kjcVar.g;
                    njcVar2.f = kjcVar.f;
                    njcVar2.c = kjcVar.c;
                    njcVar2.h = kjcVar.h;
                    njcVar2.i = kjcVar.i;
                    njcVar2.j = kjcVar.j;
                    njcVar2.k = kjcVar.k;
                    njcVar2.l = kjcVar.l;
                    njcVar2.m = kjcVar.m;
                    njcVar2.n = kjcVar.n;
                    njcVar = njcVar2;
                } else if (obj instanceof jjc) {
                    njcVar = new njc((jjc) obj);
                } else {
                    jnb.g("Unknown object in the tree!");
                    throw null;
                }
                this.b.add(njcVar);
                Object obj2 = njcVar.b;
                if (obj2 != null) {
                    btVar.put(obj2, njcVar);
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
            if (((mjc) arrayList.get(i)).a()) {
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
                z |= ((mjc) arrayList.get(i)).b(iArr);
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

    public ljc() {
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
