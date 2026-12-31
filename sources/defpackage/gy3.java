package defpackage;

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.PorterDuff;
import android.graphics.RectF;
import android.graphics.Shader;
import android.view.MotionEvent;
import android.view.View;
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import org.telegram.messenger.Utilities;
public final class gy3 extends FrameLayout {
    public final byte a = 0;
    public final Object b;
    public final Object c;
    public final Object d;
    public Object e;
    public Object f;
    public Object h;
    public final Object n;
    public final Object r;
    public Object s;
    public final Object w;

    public gy3(jia jiaVar, Activity activity, wue wueVar) {
        super(activity);
        this.w = jiaVar;
        LinearLayout linearLayout = new LinearLayout(activity);
        this.b = linearLayout;
        linearLayout.setOrientation(0);
        linearLayout.setBackground(ave.Y(ave.u0(ave.c6, wueVar), 20, 20, 6, 6));
        u8i.b(linearLayout, 0.02f, 1.2f);
        addView(linearLayout, g2i.d(-1, -1.0f, 119, 4.0f, 4.0f, 4.0f, 4.0f));
        ImageView imageView = new ImageView(activity);
        this.c = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        bwe.s(imageView, ave.ef, wueVar, PorterDuff.Mode.MULTIPLY);
        linearLayout.addView(imageView, g2i.r(40, 38, 51));
        FrameLayout frameLayout = new FrameLayout(activity);
        this.h = frameLayout;
        linearLayout.addView(frameLayout, g2i.t(-2, -1, 115, 6, 0, 0, 0));
        this.n = new wf0[3];
        for (int i = 2; i >= 0; i--) {
            ((wf0[]) this.n)[i] = new wf0(activity);
            ((wf0[]) this.n)[i].setRoundRadius(pm.M(6.0f));
            ((wf0[]) this.n)[i].setVisibility(8);
            int i2 = 32 - (i << 2);
            ((FrameLayout) this.h).addView(((wf0[]) this.n)[i], g2i.d(i2, i2, 19, i * 12, 0.0f, 0.0f, 0.0f));
        }
        wf0 wf0Var = new wf0(activity);
        this.r = wf0Var;
        wf0Var.setRoundRadius(pm.M(4.0f));
        wf0Var.setVisibility(8);
        ((LinearLayout) this.b).addView(wf0Var, g2i.t(34, 34, 19, 6, 0, 0, 0));
        FrameLayout frameLayout2 = new FrameLayout(activity);
        ((LinearLayout) this.b).addView(frameLayout2, g2i.p(0, -1, 1.0f, 119));
        kpa kpaVar = new kpa(activity);
        this.d = kpaVar;
        kpaVar.setTextSize(14);
        kpaVar.setTypeface(pm.o());
        bwe.W(kpaVar, ave.gf, wueVar);
        frameLayout2.addView(kpaVar, g2i.d(-1, 18.0f, 51, 8.0f, 2.0f, 8.0f, 0.0f));
        kpa kpaVar2 = new kpa(activity);
        this.e = kpaVar2;
        kpaVar2.setTextSize(14);
        int i3 = ave.Gl;
        bwe.W(kpaVar2, i3, wueVar);
        frameLayout2.addView(kpaVar2, g2i.d(-1, 18.0f, 51, 8.0f, 20.0f, 8.0f, 0.0f));
        kpa kpaVar3 = new kpa(activity);
        this.f = kpaVar3;
        kpaVar3.setTextSize(14);
        bwe.W(kpaVar3, i3, wueVar);
        kpaVar3.setAlpha(0.0f);
        frameLayout2.addView(kpaVar3, g2i.d(-1, 18.0f, 51, 8.0f, 20.0f, 8.0f, 0.0f));
        ImageView imageView2 = new ImageView(activity);
        this.s = imageView2;
        imageView2.setScaleType(ImageView.ScaleType.CENTER);
        imageView2.setImageResource(2131231509);
        bwe.s(imageView2, ave.Fl, wueVar, PorterDuff.Mode.MULTIPLY);
        imageView2.setBackground(ave.d0(ave.u0(ave.c6, wueVar), 1, pm.M(18.0f)));
        imageView2.setVisibility(8);
        imageView2.setOnClickListener(new nea(this, (byte) 1));
        ((LinearLayout) this.b).addView(imageView2, g2i.t(36, 36, 21, 0, 0, 4, 0));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        float f;
        float f2;
        boolean z;
        switch (this.a) {
            case 0:
                RectF rectF = (RectF) this.r;
                Paint paint = (Paint) this.d;
                Paint paint2 = (Paint) this.b;
                int i = ave.b5;
                fz3 fz3Var = (fz3) this.w;
                tr1 tr1Var = fz3Var.o1;
                paint2.setColor(ave.u0(i, fz3Var.K0));
                if (((Bitmap) this.e) == null) {
                    f = 1.0f;
                } else {
                    f = 0.85f;
                }
                paint2.setAlpha((int) (f * 255.0f));
                View[] viewPages = tr1Var.getViewPages();
                fz3Var.w1 = 0.0f;
                for (View view : viewPages) {
                    if (view instanceof py3) {
                        py3 py3Var = (py3) view;
                        fz3Var.w1 = (Utilities.i(1.0f - Math.abs(py3Var.getTranslationX() / py3Var.getMeasuredWidth()), 1.0f, 0.0f) * py3Var.b()) + fz3Var.w1;
                        if (py3Var.getVisibility() == 0) {
                            py3Var.c();
                        }
                    }
                }
                un unVar = (un) this.n;
                if (fz3Var.w1 <= 0.0f) {
                    f2 = 1.0f;
                } else {
                    f2 = 0.0f;
                }
                boolean z2 = false;
                float f3 = unVar.f(false, f2);
                float paddingTop = (fz3Var.w1 + tr1Var.getPaddingTop()) - pm.Y1(f3, pm.M(8.0f), tr1Var.getPaddingTop());
                RectF rectF2 = pm.P;
                rectF2.set(fz3Var.v0, paddingTop, getWidth() - fz3Var.v0, pm.M(8.0f) + getHeight());
                if (((Bitmap) this.e) != null) {
                    ((Matrix) this.h).reset();
                    ((Matrix) this.h).postScale(16.0f, 16.0f);
                    ((Matrix) this.h).postTranslate(0.0f, -getY());
                    ((BitmapShader) this.f).setLocalMatrix((Matrix) this.h);
                    canvas.drawRoundRect(rectF2, pm.M(14.0f), pm.M(14.0f), (Paint) this.c);
                }
                if (rectF2.top < pm.m) {
                    z = true;
                } else {
                    z = false;
                }
                Boolean bool = (Boolean) this.s;
                if (bool == null || bool.booleanValue() != z) {
                    this.s = Boolean.valueOf(z);
                    Window window = fz3Var.getWindow();
                    if (z && pm.B(paint2.getColor()) >= 0.721f) {
                        z2 = true;
                    }
                    pm.s3(window, z2);
                }
                float f4 = 1.0f - f3;
                canvas.drawRoundRect(rectF2, pm.M(14.0f) * f4, pm.M(14.0f) * f4, paint2);
                rectF.set((getWidth() - pm.M(36.0f)) / 2.0f, pm.M(9.66f) + paddingTop, (pm.M(36.0f) + getWidth()) / 2.0f, paddingTop + pm.M(13.66f));
                paint.setColor(1367573379);
                paint.setAlpha((int) (f4 * 81.0f));
                canvas.drawRoundRect(rectF, pm.M(4.0f), pm.M(4.0f), paint);
                canvas.save();
                canvas.clipRect(rectF2);
                super.dispatchDraw(canvas);
                canvas.restore();
                return;
            default:
                super.dispatchDraw(canvas);
                return;
        }
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        switch (this.a) {
            case 0:
                if (motionEvent.getAction() == 0) {
                    float y = motionEvent.getY();
                    fz3 fz3Var = (fz3) this.w;
                    if (y < fz3Var.w1) {
                        fz3Var.dismiss();
                        return true;
                    }
                }
                return super.dispatchTouchEvent(motionEvent);
            default:
                return super.dispatchTouchEvent(motionEvent);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        switch (this.a) {
            case 0:
                super.onDetachedFromWindow();
                Bitmap bitmap = (Bitmap) this.e;
                if (bitmap != null) {
                    bitmap.recycle();
                }
                ((Paint) this.c).setShader(null);
                return;
            default:
                super.onDetachedFromWindow();
                return;
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        switch (this.a) {
            case 0:
                super.onLayout(z, i, i2, i3, i4);
                fz3 fz3Var = (fz3) this.w;
                if (((Bitmap) this.e) == null) {
                    wue wueVar = fz3Var.K0;
                    if (wueVar == null) {
                        if (!ave.I.o()) {
                            return;
                        }
                    } else if (!wueVar.a()) {
                        return;
                    }
                    if (fz3Var.v1 != null && oia.o() > 0 && !a3i.f()) {
                        Point point = pm.q;
                        Bitmap createBitmap = Bitmap.createBitmap(point.x / 16, point.y / 16, Bitmap.Config.ARGB_8888);
                        ((meb) fz3Var.v1.b).R(16.0f, createBitmap);
                        Utilities.stackBlurBitmap(createBitmap, 8);
                        this.e = createBitmap;
                        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                        BitmapShader bitmapShader = new BitmapShader((Bitmap) this.e, tileMode, tileMode);
                        this.f = bitmapShader;
                        ((Paint) this.c).setShader(bitmapShader);
                        Matrix matrix = (Matrix) this.h;
                        if (matrix == null) {
                            matrix = new Matrix();
                            this.h = matrix;
                        }
                        matrix.postScale(16.0f, 16.0f);
                        ((BitmapShader) this.f).setLocalMatrix((Matrix) this.h);
                        invalidate();
                        return;
                    }
                    return;
                }
                return;
            default:
                super.onLayout(z, i, i2, i3, i4);
                return;
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        switch (this.a) {
            case 0:
                int size = View.MeasureSpec.getSize(i);
                int size2 = View.MeasureSpec.getSize(i2);
                float min = Math.min(size2 * 0.45f, (pm.M(350.0f) / 0.55f) * 0.45f);
                fz3 fz3Var = (fz3) this.w;
                fz3Var.q1 = min;
                tr1 tr1Var = fz3Var.o1;
                tr1Var.setPadding(0, pm.m, 0, 0);
                tr1Var.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
                ez3 ez3Var = fz3Var.p1;
                if (ez3Var != null) {
                    ez3Var.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), 0);
                }
                setMeasuredDimension(size, size2);
                return;
            default:
                super.onMeasure(i, i2);
                return;
        }
    }

    @Override
    public final void setTranslationY(float f) {
        switch (this.a) {
            case 0:
                super.setTranslationY(f);
                invalidate();
                return;
            default:
                super.setTranslationY(f);
                return;
        }
    }

    public gy3(fz3 fz3Var, Context context) {
        super(context);
        this.w = fz3Var;
        this.b = new Paint(1);
        this.c = new Paint(3);
        this.d = new Paint(1);
        this.n = new un(this, 0L, 250L, t43.h);
        this.r = new RectF();
    }
}
