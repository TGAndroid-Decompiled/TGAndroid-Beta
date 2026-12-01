package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.ui.ProfileActivity;
public final class ex5 extends View {
    public final int[] E;
    public final int[] F;
    public final ix5 G;
    public final Bitmap a;
    public final Paint b;
    public Bitmap c;
    public final Paint d;
    public final float e;
    public final float f;
    public final int h;
    private final Path n;
    public final RectF r;
    public float s;
    public float w;
    public float x;
    private final Path y;

    public ex5(ix5 ix5Var, Context context) {
        super(context);
        float f;
        this.G = ix5Var;
        this.n = new Path();
        this.r = new RectF();
        this.y = new Path();
        this.E = new int[2];
        this.F = new int[2];
        View view = ix5Var.f;
        Rect rect = ix5Var.E;
        if (view != null && (view.getParent() instanceof View)) {
            this.e = view.getY() + ((View) view.getParent()).getY();
            if (ix5Var.Q) {
                f = Math.min(gl.M(68.0f), Math.max(0.0f, view.getY() + ((View) view.getParent()).getY() + view.getHeight()));
            } else {
                f = 0.0f;
            }
            this.f = f;
        } else {
            this.e = 0.0f;
            this.f = 0.0f;
        }
        this.h = yn2.o(0, ix5Var.s);
        if (ix5Var.t && (view instanceof yfc) && (ix5Var.c instanceof ProfileActivity)) {
            this.b = new Paint(3);
            Bitmap createBitmap = Bitmap.createBitmap(rect.width() + view.getWidth(), rect.height() + view.getHeight(), Bitmap.Config.ARGB_8888);
            this.a = createBitmap;
            Canvas canvas = new Canvas(createBitmap);
            canvas.translate(rect.left, rect.top);
            view.draw(canvas);
        } else {
            this.b = null;
            this.a = null;
        }
        if (!ix5Var.u && !ix5Var.v) {
            return;
        }
        this.d = new Paint(3);
        view.setAlpha(0.0f);
        ViewGroup viewGroup = ix5Var.b;
        fw4 fw4Var = new fw4(this, (byte) 13);
        if (viewGroup == null) {
            fz9.d(fw4Var);
            return;
        }
        int i = fz9.P;
        gl.k2(new yv9(viewGroup, fw4Var, (byte) 1), 15.0f);
    }

    public final void a(float f, float f2, Path path) {
        this.y.addPath(path, f, f2);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float f;
        char c;
        float f2;
        float f3;
        float f4;
        float f5;
        float f6;
        float f7;
        float width;
        int height;
        int[] iArr;
        int[] iArr2;
        float f8;
        int[] iArr3;
        ex5 ex5Var;
        int[] iArr4;
        char c2;
        float f9;
        Canvas canvas2 = canvas;
        ix5 ix5Var = this.G;
        float[] fArr = ix5Var.o;
        View view = ix5Var.f;
        Rect rect = ix5Var.E;
        super.onDraw(canvas);
        float f10 = 255.0f;
        float f11 = 0.0f;
        if (this.c != null) {
            canvas2.save();
            float max = Math.max(getWidth() / this.c.getWidth(), getHeight() / this.c.getHeight());
            canvas2.scale(max, max);
            Paint paint = this.d;
            paint.setAlpha((int) (this.x * 255.0f));
            canvas2.drawBitmap(this.c, 0.0f, 0.0f, paint);
            canvas2.restore();
        } else {
            canvas2.drawColor(ctb.p1(this.x, this.h));
        }
        if (ix5Var.t) {
            float f12 = this.e;
            Bitmap bitmap = this.a;
            char c3 = 1;
            if (bitmap != null && (view.getParent() instanceof View)) {
                canvas2.save();
                if (f12 < 1.0f) {
                    float f13 = -rect.left;
                    float f14 = (-rect.top) + fArr[1];
                    if (ix5Var.u) {
                        f9 = 1.0f - this.x;
                    } else {
                        f9 = 1.0f;
                    }
                    canvas2.clipRect(f13, (f14 - (f12 * f9)) + 1.0f, getMeasuredWidth() + rect.right, getMeasuredHeight() + rect.bottom);
                }
                if (ix5Var.Q) {
                    ix5.D(view, ix5Var.b, fArr);
                    canvas2.translate(gl.S1(fArr[0], this.s, this.x), gl.S1(fArr[1], this.w, this.x));
                } else {
                    canvas2.translate(fArr[0], fArr[1]);
                }
                Drawable drawable = ix5Var.g;
                if (drawable != null) {
                    if (drawable.getIntrinsicWidth() > 0 && ix5Var.g.getIntrinsicHeight() > 0) {
                        ix5Var.g.setBounds((((view.getWidth() + rect.right) - ix5Var.g.getIntrinsicWidth()) / 2) + (-rect.left), (((view.getHeight() + rect.bottom) - ix5Var.g.getIntrinsicHeight()) / 2) + (-rect.top), ((ix5Var.g.getIntrinsicWidth() + (view.getWidth() + rect.right)) / 2) + (-rect.left), ((ix5Var.g.getIntrinsicHeight() + (view.getHeight() + rect.bottom)) / 2) + (-rect.top));
                    } else {
                        ix5Var.g.setBounds(-rect.left, -rect.top, view.getWidth() + rect.right, view.getHeight() + rect.bottom);
                    }
                    ix5Var.g.draw(canvas2);
                }
                if (ix5Var.k > 0 || ix5Var.l > 0) {
                    this.n.rewind();
                    RectF rectF = gl.P;
                    float f15 = ix5Var.k;
                    rectF.set((this.x * f15) + (-rect.left), (getAlpha() * f15) + (-rect.top), (bitmap.getWidth() + (-rect.left)) - (getAlpha() * ix5Var.k), (bitmap.getHeight() + (-rect.top)) - (getAlpha() * ix5Var.k));
                    Path path = this.n;
                    float f16 = ix5Var.l * this.x;
                    path.addRoundRect(rectF, f16, f16, Path.Direction.CW);
                    canvas2.clipPath(this.n);
                }
                Paint paint2 = this.b;
                paint2.setAlpha(255);
                canvas2.drawBitmap(bitmap, -rect.left, -rect.top, paint2);
                canvas2.restore();
            } else if (view != null && (view.getParent() instanceof View)) {
                canvas2.save();
                ArrayList arrayList = ix5Var.W;
                int[] iArr5 = this.F;
                int[] iArr6 = this.E;
                if (arrayList != null) {
                    this.y.rewind();
                    getLocationInWindow(iArr5);
                    ArrayList arrayList2 = ix5Var.W;
                    int size = arrayList2.size();
                    int i = 0;
                    while (i < size) {
                        Object obj = arrayList2.get(i);
                        i++;
                        float f17 = f10;
                        View view2 = (View) obj;
                        if (view2.isShown() && view2.getAlpha() > f11) {
                            view2.getLocationInWindow(iArr6);
                            ((fx5) view2).f(new dx5(this, iArr6[0] - iArr5[0], iArr6[c2] - iArr5[c2], (byte) 0));
                            f11 = f11;
                            f10 = f17;
                            c3 = c3;
                        } else {
                            f10 = f17;
                        }
                    }
                    f = f10;
                    c = c3;
                    if (!this.y.isEmpty()) {
                        int i2 = Build.VERSION.SDK_INT;
                        Path path2 = this.y;
                        if (i2 >= 26) {
                            canvas2.clipOutPath(path2);
                        } else {
                            canvas2.clipPath(path2, Region.Op.DIFFERENCE);
                        }
                    }
                } else {
                    f = 255.0f;
                    c = 1;
                    int i3 = (f12 > 1.0f ? 1 : (f12 == 1.0f ? 0 : -1));
                    float f18 = this.f;
                    if (i3 < 0 || f18 != 0.0f) {
                        if (ix5Var.Q) {
                            float f19 = -rect.left;
                            float f20 = (-rect.top) + fArr[1];
                            if (ix5Var.u) {
                                f4 = 1.0f - this.x;
                            } else {
                                f4 = 1.0f;
                            }
                            canvas2.clipRect(f19, gl.S1((f20 - (f12 * f4)) + 1.0f, 0.0f, this.x), getMeasuredWidth() + rect.right, sw6.B(1.0f, this.x, f18, getMeasuredHeight() + rect.bottom));
                        } else {
                            float f21 = -rect.left;
                            float f22 = (-rect.top) + fArr[1];
                            if (ix5Var.u) {
                                f2 = 1.0f;
                                f3 = 1.0f - this.x;
                            } else {
                                f2 = 1.0f;
                                f3 = 1.0f;
                            }
                            canvas2.clipRect(f21, (f22 - (f12 * f3)) + f2, getMeasuredWidth() + rect.right, getMeasuredHeight() + rect.bottom);
                        }
                    }
                }
                float f23 = this.x;
                if (ix5Var.Q) {
                    ix5.D(view, ix5Var.b, fArr);
                    f5 = gl.S1(fArr[0], this.s, f23);
                    f6 = gl.S1(fArr[c], this.w, f23);
                    float S1 = gl.S1(1.0f, ix5Var.Z, f23);
                    canvas2.translate(f5, f6);
                    if (S1 != 1.0f) {
                        canvas2.scale(S1, S1, view.getWidth() / 2.0f, 0.0f);
                    }
                    f7 = S1;
                } else {
                    f5 = fArr[0];
                    f6 = fArr[c];
                    canvas2.translate(f5, f6);
                    f7 = 1.0f;
                }
                float f24 = f6;
                float f25 = f5;
                if (ix5Var.S != 0 && ix5Var.T != 0) {
                    width = gl.V1(f23, view.getWidth(), ix5Var.S);
                    height = gl.V1(f23, view.getHeight(), ix5Var.T);
                } else {
                    width = view.getWidth();
                    height = view.getHeight();
                }
                float f26 = height;
                float f27 = width;
                Drawable drawable2 = ix5Var.g;
                if (drawable2 != null) {
                    if (drawable2.getIntrinsicWidth() > 0 && ix5Var.g.getIntrinsicHeight() > 0) {
                        f8 = 2.0f;
                        iArr = iArr5;
                        iArr2 = iArr6;
                        ix5Var.g.setBounds((((view.getWidth() + rect.right) - ix5Var.g.getIntrinsicWidth()) / 2) + (-rect.left), (((view.getHeight() + rect.bottom) - ix5Var.g.getIntrinsicHeight()) / 2) + (-rect.top), ((ix5Var.g.getIntrinsicWidth() + (view.getWidth() + rect.right)) / 2) + (-rect.left), ((ix5Var.g.getIntrinsicHeight() + (view.getHeight() + rect.bottom)) / 2) + (-rect.top));
                    } else {
                        iArr = iArr5;
                        iArr2 = iArr6;
                        f8 = 2.0f;
                        ix5Var.g.setBounds(-rect.left, -rect.top, view.getWidth() + rect.right, view.getHeight() + rect.bottom);
                    }
                    ix5Var.g.setAlpha((int) (this.x * f));
                    if (Build.VERSION.SDK_INT >= 29) {
                        Drawable drawable3 = ix5Var.g;
                        if (drawable3 instanceof ShapeDrawable) {
                            Paint paint3 = ((ShapeDrawable) drawable3).getPaint();
                            paint3.setShadowLayer(paint3.getShadowLayerRadius(), paint3.getShadowLayerDx(), paint3.getShadowLayerDy(), ctb.p1(this.x, ix5Var.h));
                        }
                    }
                    ix5Var.g.draw(canvas2);
                } else {
                    iArr = iArr5;
                    iArr2 = iArr6;
                    f8 = 2.0f;
                }
                if (ix5Var.k > 0 || ix5Var.l > 0) {
                    this.n.rewind();
                    boolean z = view instanceof hx5;
                    RectF rectF2 = this.r;
                    if (z) {
                        ((hx5) view).e(rectF2);
                    } else {
                        rectF2.set(0.0f, 0.0f, getWidth(), getHeight());
                    }
                    RectF rectF3 = gl.P;
                    float f28 = -rect.left;
                    float f29 = ix5Var.k * this.x;
                    float f30 = -rect.top;
                    rectF3.set(rectF2.left + f28 + f29, rectF2.top + f30 + f29, (f28 + rectF2.right) - f29, (f30 + rectF2.bottom) - f29);
                    Path path3 = this.n;
                    float f31 = ix5Var.l * this.x;
                    path3.addRoundRect(rectF3, f31, f31, Path.Direction.CW);
                    canvas2.clipPath(this.n);
                }
                if (view instanceof ioa) {
                    if (view.getAlpha() >= 1.0f) {
                        ((ioa) view).a(canvas2, f27, f26, this.x);
                        ex5Var = this;
                        iArr3 = iArr;
                    } else {
                        iArr3 = iArr;
                        canvas2.saveLayerAlpha(0.0f, 0.0f, f27, f26, (int) (this.x * f), 31);
                        float S12 = gl.S1(1.0f, 0.9f, this.x);
                        canvas2.scale(S12, S12, f27 / f8, f26 / f8);
                        ((ioa) view).a(canvas2, f27, f26, this.x);
                        canvas2.restore();
                        ex5Var = this;
                    }
                    iArr4 = iArr2;
                } else {
                    iArr3 = iArr;
                    if ((view instanceof h05) && ix5Var.S != 0 && ix5Var.T != 0) {
                        if (view.getAlpha() >= 1.0f) {
                            iArr4 = iArr2;
                            ((h05) view).b(this, canvas, f27, f26, this.x);
                            canvas2 = canvas;
                            ex5Var = this;
                        } else {
                            ex5Var = this;
                            iArr4 = iArr2;
                            canvas.saveLayerAlpha(0.0f, 0.0f, f27, f26, (int) (ex5Var.x * f), 31);
                            float S13 = gl.S1(1.0f, 0.9f, ex5Var.x);
                            canvas.scale(S13, S13, f27 / f8, f26 / f8);
                            ((h05) view).b(ex5Var, canvas, f27, f26, ex5Var.x);
                            canvas.restore();
                            canvas2 = canvas;
                        }
                    } else {
                        ex5Var = this;
                        iArr4 = iArr2;
                        if (ix5Var.Q && !ix5Var.Y) {
                            canvas2 = canvas;
                            canvas2.saveLayerAlpha(0.0f, 0.0f, view.getWidth(), view.getHeight(), (int) (ex5Var.x * f), 31);
                        } else {
                            canvas2 = canvas;
                            canvas2.save();
                        }
                        if (view instanceof hx5) {
                            ((hx5) view).f(canvas2, ex5Var.x);
                        } else {
                            canvas2.translate(-view.getScrollX(), -view.getScrollY());
                            view.draw(canvas2);
                        }
                        canvas2.restore();
                    }
                }
                float f32 = 1.0f - ex5Var.x;
                ArrayList arrayList3 = ix5Var.X;
                if (arrayList3 != null && !arrayList3.isEmpty() && f32 > 0.0f) {
                    ex5Var.getLocationInWindow(iArr3);
                    canvas2.save();
                    canvas2.clipRect(0, 0, view.getWidth(), view.getHeight());
                    float f33 = 1.0f / f7;
                    canvas2.scale(f33, f33, view.getWidth() / f8, 0.0f);
                    canvas2.translate(-f25, -f24);
                    ArrayList arrayList4 = ix5Var.X;
                    int size2 = arrayList4.size();
                    int i4 = 0;
                    while (i4 < size2) {
                        int i5 = i4 + 1;
                        View view3 = (View) arrayList4.get(i4);
                        if (view3.isShown() && view3.getAlpha() > 0.0f) {
                            view3.getLocationInWindow(iArr4);
                            canvas2.save();
                            canvas2.translate(iArr4[0] - iArr3[0], iArr4[c] - iArr3[c]);
                            canvas2.saveLayerAlpha(0.0f, 0.0f, view3.getWidth(), view3.getHeight(), (int) (view3.getAlpha() * f32 * f));
                            view3.draw(canvas2);
                            canvas2.restore();
                            canvas2.restore();
                        }
                        i4 = i5;
                    }
                    canvas2.restore();
                }
                canvas2.restore();
            }
        }
    }

    @Override
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        ix5 ix5Var = this.G;
        fl0.d(ix5Var.n, this);
        ViewGroup viewGroup = ix5Var.F;
        if (viewGroup != null) {
            viewGroup.invalidate();
        }
    }

    public void setProgress(float f) {
        if (this.x == f) {
            return;
        }
        this.x = f;
        invalidate();
    }
}
