package defpackage;

import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Shader;
import android.text.Layout;
import android.view.Choreographer;
import android.view.View;
import java.util.ArrayList;
public final class fm7 implements Choreographer.FrameCallback {
    public static final LinearGradient E;
    public static final Matrix F = new Matrix();
    public static final Paint y;
    public final Choreographer a = Choreographer.getInstance();
    public ArrayList b = new ArrayList();
    public final ArrayList c = new ArrayList();
    public int d = 0;
    public int e = 0;
    public float f = 0.0f;
    public boolean h = false;
    public boolean n = true;
    public long r = 0;
    public float s = gl.M(40.0f);
    public View w;
    public mc2 x;

    static {
        Paint paint = new Paint(1);
        y = paint;
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
        LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, 1.0f, 0.0f, -1, 16777215, Shader.TileMode.CLAMP);
        E = linearGradient;
        paint.setShader(linearGradient);
    }

    public static void b(Canvas canvas, Layout layout, int i, float f, em7 em7Var) {
        em7 gp6Var;
        if (layout != null) {
            int lineCount = layout.getLineCount();
            if (i >= 0 && i < lineCount) {
                if (em7Var != null) {
                    gp6Var = em7Var;
                } else {
                    gp6Var = new gp6(layout, (byte) 13);
                }
                int width = layout.getWidth();
                layout.getHeight();
                int lineTop = layout.getLineTop(i);
                int lineBottom = layout.getLineBottom(i);
                if (lineTop > 0) {
                    canvas.save();
                    canvas.clipRect(0.0f, 0.0f, width, lineTop);
                    gp6Var.b(canvas);
                    canvas.restore();
                }
                float lineLeft = layout.getLineLeft(i);
                float lineRight = layout.getLineRight(i);
                float min = Math.min(lineLeft, lineRight);
                float max = Math.max(lineLeft, lineRight);
                if (max > min) {
                    int paragraphDirection = layout.getParagraphDirection(i);
                    float f2 = max - min;
                    float a = xye.a(f, 0.0f, f2);
                    float f3 = a / f2;
                    if (a > 0.0f) {
                        if (a >= f2) {
                            canvas.save();
                            canvas.clipRect(0.0f, lineTop, width, lineBottom);
                            gp6Var.b(canvas);
                            canvas.restore();
                            return;
                        }
                        float S1 = gl.S1(-gl.M(50.0f), f2, f3);
                        float f4 = lineTop;
                        float f5 = lineBottom;
                        int saveLayer = canvas.saveLayer(min, f4, max, f5, null);
                        canvas.save();
                        canvas.clipRect(min, f4, max, f5);
                        gp6Var.b(canvas);
                        canvas.restore();
                        Matrix matrix = F;
                        matrix.reset();
                        if (paragraphDirection >= 0) {
                            matrix.setScale(gl.M(50.0f), 1.0f);
                            matrix.postTranslate(S1, 0.0f);
                        } else {
                            matrix.setScale(-gl.M(50.0f), 1.0f);
                            matrix.postTranslate(f2 - S1, 0.0f);
                        }
                        E.setLocalMatrix(matrix);
                        canvas.drawRect(min, f4, max, f5, y);
                        canvas.restoreToCount(saveLayer);
                    }
                }
            }
        }
    }

    public static float h(Layout layout, int i) {
        float lineRight = layout.getLineRight(i) - layout.getLineLeft(i);
        if (lineRight >= 0.0f) {
            return lineRight;
        }
        return -lineRight;
    }

    public final void a(float f) {
        float f2;
        float f3;
        int size = this.b.size();
        View view = null;
        for (int i = 0; i < size; i++) {
            dm7 dm7Var = (dm7) this.b.get(i);
            if (!this.n && i > this.d) {
                f2 = 0.0f;
            } else {
                f2 = 1.0f;
            }
            ArrayList arrayList = this.c;
            if (i < arrayList.size()) {
                f3 = ((Float) arrayList.get(i)).floatValue();
            } else {
                f3 = f2;
            }
            if (f3 == f2) {
                f2 = f3;
            } else if (f > 0.0f && !dm7Var.e()) {
                float f4 = f / 0.2f;
                if (f2 > f3) {
                    f2 = Math.min(f2, f4 + f3);
                } else {
                    f2 = Math.max(f2, f3 - f4);
                }
            }
            if (i < arrayList.size() && f2 != f3) {
                arrayList.set(i, Float.valueOf(f2));
            }
            View f5 = dm7Var.f();
            if (f5 != null && f5 != view) {
                if (f5.getAlpha() != f2) {
                    f5.setAlpha(f2);
                }
                view = f5;
            }
        }
    }

    public final float c(dm7 dm7Var) {
        int d = d(dm7Var);
        if (d >= 0) {
            ArrayList arrayList = this.c;
            if (d < arrayList.size()) {
                return ((Float) arrayList.get(d)).floatValue();
            }
            return 1.0f;
        }
        return 1.0f;
    }

    public final int d(dm7 dm7Var) {
        int size = this.b.size();
        for (int i = 0; i < size; i++) {
            if (this.b.get(i) == dm7Var) {
                return i;
            }
        }
        return -1;
    }

    @Override
    public final void doFrame(long j) {
        if (this.h) {
            long j2 = this.r;
            float f = 0.0f;
            if (j2 != 0) {
                float f2 = ((float) (j - j2)) * 1.0E-9f;
                if (!this.b.isEmpty() && f2 > 0.0f) {
                    float f3 = this.s * f2;
                    while (true) {
                        if (f3 <= 0.0f) {
                            break;
                        } else if (this.d >= this.b.size()) {
                            this.n = true;
                            break;
                        } else {
                            dm7 dm7Var = (dm7) this.b.get(this.d);
                            Layout a = dm7Var.a();
                            if (a != null && a.getLineCount() != 0 && !dm7Var.e()) {
                                if (this.e >= a.getLineCount()) {
                                    int lineCount = a.getLineCount() - 1;
                                    this.e = lineCount;
                                    this.f = h(a, lineCount);
                                }
                                float h = h(a, this.e);
                                if (h <= 0.001f) {
                                    if (j(a)) {
                                        break;
                                    }
                                } else {
                                    float f4 = this.f;
                                    float f5 = h - f4;
                                    if (f5 <= 0.001f) {
                                        if (j(a)) {
                                            break;
                                        }
                                    } else {
                                        if (f3 < f5) {
                                            f5 = f3;
                                        }
                                        float f6 = f4 + f5;
                                        this.f = f6;
                                        f3 -= f5;
                                        if (h - f6 <= 0.001f && !j(a)) {
                                            f3 = 0.0f;
                                        }
                                    }
                                }
                            } else {
                                this.d++;
                                this.e = 0;
                                this.f = 0.0f;
                            }
                        }
                    }
                    this.n = f();
                } else {
                    this.n = this.b.isEmpty();
                }
                f = f2;
            }
            this.r = j;
            a(f);
            e();
            if (this.n) {
                this.h = false;
                ArrayList arrayList = this.c;
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    arrayList.set(i, Float.valueOf(1.0f));
                }
                int size2 = this.b.size();
                View view = null;
                for (int i2 = 0; i2 < size2; i2++) {
                    View f7 = ((dm7) this.b.get(i2)).f();
                    if (f7 != null && f7 != view) {
                        if (f7.getAlpha() != 1.0f) {
                            f7.setAlpha(1.0f);
                        }
                        view = f7;
                    }
                }
                mc2 mc2Var = this.x;
                if (mc2Var != null) {
                    mc2Var.run();
                    this.x = null;
                    return;
                }
                return;
            }
            this.a.postFrameCallback(this);
        }
    }

    public final void e() {
        View view;
        dm7 dm7Var;
        int i = this.d;
        if (i >= 0 && i < this.b.size() && (dm7Var = (dm7) this.b.get(this.d)) != null) {
            view = dm7Var.f();
        } else {
            view = null;
        }
        if (view != null) {
            view.invalidate();
            View view2 = this.w;
            if (view2 != null && view2 != view) {
                view2.invalidate();
            }
            this.w = view;
        }
    }

    public final boolean f() {
        if (!this.b.isEmpty()) {
            int size = this.b.size() - 1;
            Layout layout = null;
            while (size >= 0 && (((dm7) this.b.get(size)).e() || (layout = ((dm7) this.b.get(size)).a()) == null || layout.getLineCount() <= 0)) {
                size--;
            }
            if (size >= 0 && layout != null) {
                int i = this.d;
                if (i >= size) {
                    if (i <= size) {
                        int lineCount = layout.getLineCount() - 1;
                        float h = h(layout, lineCount);
                        if (this.e < lineCount || this.f < h - 0.001f) {
                            return false;
                        }
                    }
                } else {
                    return false;
                }
            }
        }
        return true;
    }

    public final boolean g(dm7 dm7Var) {
        Layout a;
        if (d(dm7Var) == this.d && !dm7Var.e() && (a = dm7Var.a()) != null && this.e < a.getLineCount()) {
            return true;
        }
        return false;
    }

    public final boolean i(dm7 dm7Var) {
        int d = d(dm7Var);
        if (d >= 0 && !this.b.isEmpty()) {
            int i = this.d;
            if (d < i || d <= i) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final boolean j(Layout layout) {
        int i = this.e + 1;
        this.e = i;
        this.f = 0.0f;
        if (i >= layout.getLineCount()) {
            int i2 = this.d + 1;
            this.d = i2;
            this.e = 0;
            this.f = 0.0f;
            if (i2 >= this.b.size()) {
                return true;
            }
        }
        return false;
    }

    public final void k(java.util.ArrayList r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fm7.k(java.util.ArrayList):void");
    }
}
