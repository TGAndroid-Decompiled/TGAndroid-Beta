package defpackage;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PorterDuff;
import android.graphics.Shader;
import java.util.ArrayList;
public final class pjc {
    public static final Matrix p = new Matrix();
    private final Path a;
    private final Path b;
    public final Matrix c;
    public Paint d;
    public Paint e;
    public PathMeasure f;
    public final mjc g;
    public float h;
    public float i;
    public float j;
    public float k;
    public int l;
    public String m;
    public Boolean n;
    public final bt o;

    public pjc(pjc pjcVar) {
        this.c = new Matrix();
        this.h = 0.0f;
        this.i = 0.0f;
        this.j = 0.0f;
        this.k = 0.0f;
        this.l = 255;
        this.m = null;
        this.n = null;
        ?? lraVar = new lra(0);
        this.o = lraVar;
        this.g = new mjc(pjcVar.g, lraVar);
        this.a = new Path(pjcVar.a);
        this.b = new Path(pjcVar.b);
        this.h = pjcVar.h;
        this.i = pjcVar.i;
        this.j = pjcVar.j;
        this.k = pjcVar.k;
        this.l = pjcVar.l;
        this.m = pjcVar.m;
        String str = pjcVar.m;
        if (str != null) {
            lraVar.put(str, this);
        }
        this.n = pjcVar.n;
    }

    public final void a(mjc mjcVar, Matrix matrix, Canvas canvas, int i, int i2) {
        int i3;
        float f;
        int i4;
        Path.FillType fillType;
        Path.FillType fillType2;
        Matrix matrix2 = mjcVar.a;
        ArrayList arrayList = mjcVar.b;
        matrix2.set(matrix);
        Matrix matrix3 = mjcVar.a;
        matrix3.preConcat(mjcVar.j);
        canvas.save();
        char c = 0;
        int i5 = 0;
        while (i5 < arrayList.size()) {
            njc njcVar = (njc) arrayList.get(i5);
            if (njcVar instanceof mjc) {
                a((mjc) njcVar, matrix3, canvas, i, i2);
            } else if (njcVar instanceof ojc) {
                ojc ojcVar = (ojc) njcVar;
                float f2 = i / this.j;
                float f3 = i2 / this.k;
                float min = Math.min(f2, f3);
                Matrix matrix4 = this.c;
                matrix4.set(matrix3);
                matrix4.postScale(f2, f3);
                float[] fArr = {0.0f, 1.0f, 1.0f, 0.0f};
                matrix3.mapVectors(fArr);
                boolean z = c;
                i3 = i5;
                float f4 = (fArr[z ? 1 : 0] * fArr[3]) - (fArr[1] * fArr[2]);
                float max = Math.max((float) Math.hypot(fArr[c], fArr[1]), (float) Math.hypot(fArr[2], fArr[3]));
                if (max > 0.0f) {
                    f = Math.abs(f4) / max;
                } else {
                    f = 0.0f;
                }
                if (f != 0.0f) {
                    Path path = this.a;
                    path.reset();
                    q68[] q68VarArr = ojcVar.a;
                    if (q68VarArr != null) {
                        e2f.f(q68VarArr, path);
                    }
                    Path path2 = this.a;
                    this.b.reset();
                    if (ojcVar instanceof kjc) {
                        Path path3 = this.b;
                        if (ojcVar.c == 0) {
                            fillType2 = Path.FillType.WINDING;
                        } else {
                            fillType2 = Path.FillType.EVEN_ODD;
                        }
                        path3.setFillType(fillType2);
                        this.b.addPath(path2, matrix4);
                        canvas.clipPath(this.b);
                    } else {
                        ljc ljcVar = (ljc) ojcVar;
                        float f5 = ljcVar.i;
                        if (f5 != 0.0f || ljcVar.j != 1.0f) {
                            float f6 = ljcVar.k;
                            float f7 = (f5 + f6) % 1.0f;
                            float f8 = (ljcVar.j + f6) % 1.0f;
                            PathMeasure pathMeasure = this.f;
                            PathMeasure pathMeasure2 = pathMeasure;
                            if (pathMeasure == null) {
                                PathMeasure pathMeasure3 = new PathMeasure();
                                this.f = pathMeasure3;
                                pathMeasure2 = pathMeasure3;
                            }
                            pathMeasure2.setPath(this.a, z);
                            float length = this.f.getLength();
                            float f9 = f7 * length;
                            float f10 = f8 * length;
                            path2.reset();
                            int i6 = (f9 > f10 ? 1 : (f9 == f10 ? 0 : -1));
                            PathMeasure pathMeasure4 = this.f;
                            if (i6 > 0) {
                                pathMeasure4.getSegment(f9, length, path2, true);
                                this.f.getSegment(0.0f, f10, path2, true);
                            } else {
                                pathMeasure4.getSegment(f9, f10, path2, true);
                            }
                            path2.rLineTo(0.0f, 0.0f);
                        }
                        this.b.addPath(path2, matrix4);
                        wp wpVar = ljcVar.f;
                        if (((Shader) wpVar.c) != null || wpVar.b != 0) {
                            if (this.e == null) {
                                Paint paint = new Paint(1);
                                this.e = paint;
                                paint.setStyle(Paint.Style.FILL);
                            }
                            Paint paint2 = this.e;
                            Shader shader = (Shader) wpVar.c;
                            if (shader != null) {
                                shader.setLocalMatrix(matrix4);
                                paint2.setShader(shader);
                                paint2.setAlpha(Math.round(ljcVar.h * 255.0f));
                                i4 = 16777215;
                            } else {
                                paint2.setShader(null);
                                paint2.setAlpha(255);
                                int i7 = wpVar.b;
                                float f11 = ljcVar.h;
                                PorterDuff.Mode mode = sjc.w;
                                i4 = 16777215;
                                paint2.setColor((i7 & 16777215) | (((int) (Color.alpha(i7) * f11)) << 24));
                            }
                            paint2.setColorFilter(null);
                            Path path4 = this.b;
                            if (ljcVar.c == 0) {
                                fillType = Path.FillType.WINDING;
                            } else {
                                fillType = Path.FillType.EVEN_ODD;
                            }
                            path4.setFillType(fillType);
                            canvas.drawPath(this.b, paint2);
                        } else {
                            i4 = 16777215;
                        }
                        wp wpVar2 = ljcVar.d;
                        if (((Shader) wpVar2.c) != null || wpVar2.b != 0) {
                            if (this.d == null) {
                                Paint paint3 = new Paint(1);
                                this.d = paint3;
                                paint3.setStyle(Paint.Style.STROKE);
                            }
                            Paint paint4 = this.d;
                            Paint.Join join = ljcVar.m;
                            if (join != null) {
                                paint4.setStrokeJoin(join);
                            }
                            Paint.Cap cap = ljcVar.l;
                            if (cap != null) {
                                paint4.setStrokeCap(cap);
                            }
                            paint4.setStrokeMiter(ljcVar.n);
                            Shader shader2 = (Shader) wpVar2.c;
                            if (shader2 != null) {
                                shader2.setLocalMatrix(matrix4);
                                paint4.setShader(shader2);
                                paint4.setAlpha(Math.round(ljcVar.g * 255.0f));
                            } else {
                                paint4.setShader(null);
                                paint4.setAlpha(255);
                                int i8 = wpVar2.b;
                                float f12 = ljcVar.g;
                                PorterDuff.Mode mode2 = sjc.w;
                                paint4.setColor((i8 & i4) | (((int) (Color.alpha(i8) * f12)) << 24));
                            }
                            paint4.setColorFilter(null);
                            paint4.setStrokeWidth(ljcVar.e * min * f);
                            canvas.drawPath(this.b, paint4);
                        }
                    }
                }
                i5 = i3 + 1;
                c = 0;
            }
            i3 = i5;
            i5 = i3 + 1;
            c = 0;
        }
        canvas.restore();
    }

    public float getAlpha() {
        return getRootAlpha() / 255.0f;
    }

    public int getRootAlpha() {
        return this.l;
    }

    public void setAlpha(float f) {
        setRootAlpha((int) (f * 255.0f));
    }

    public void setRootAlpha(int i) {
        this.l = i;
    }

    public pjc() {
        this.c = new Matrix();
        this.h = 0.0f;
        this.i = 0.0f;
        this.j = 0.0f;
        this.k = 0.0f;
        this.l = 255;
        this.m = null;
        this.n = null;
        this.o = new lra(0);
        this.g = new mjc();
        this.a = new Path();
        this.b = new Path();
    }
}
