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
public final class v14 extends FrameLayout {
    public final byte a = 1;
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

    public v14(cwa cwaVar, Activity activity, f6c f6cVar) {
        super(activity);
        this.w = cwaVar;
        LinearLayout linearLayout = new LinearLayout(activity);
        this.b = linearLayout;
        linearLayout.setOrientation(0);
        linearLayout.setBackground(j6c.X(j6c.u0(j6c.c6, f6cVar), 20, 20, 6, 6));
        nkf.b(linearLayout, 0.02f, 1.2f);
        addView(linearLayout, zdf.d(-1, -1.0f, 119, 4.0f, 4.0f, 4.0f, 4.0f));
        ImageView imageView = new ImageView(activity);
        this.c = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        m7c.s(imageView, j6c.ef, f6cVar, PorterDuff.Mode.MULTIPLY);
        linearLayout.addView(imageView, zdf.r(40, 38, 51));
        FrameLayout frameLayout = new FrameLayout(activity);
        this.h = frameLayout;
        linearLayout.addView(frameLayout, zdf.t(-2, -1, 115, 6, 0, 0, 0));
        this.n = new xf0[3];
        for (int i = 2; i >= 0; i--) {
            ((xf0[]) this.n)[i] = new xf0(activity);
            ((xf0[]) this.n)[i].setRoundRadius(cm.M(6.0f));
            ((xf0[]) this.n)[i].setVisibility(8);
            int i2 = 32 - (i << 2);
            ((FrameLayout) this.h).addView(((xf0[]) this.n)[i], zdf.d(i2, i2, 19, i * 12, 0.0f, 0.0f, 0.0f));
        }
        xf0 xf0Var = new xf0(activity);
        this.r = xf0Var;
        xf0Var.setRoundRadius(cm.M(4.0f));
        xf0Var.setVisibility(8);
        ((LinearLayout) this.b).addView(xf0Var, zdf.t(34, 34, 19, 6, 0, 0, 0));
        FrameLayout frameLayout2 = new FrameLayout(activity);
        ((LinearLayout) this.b).addView(frameLayout2, zdf.p(0, -1, 1.0f, 119));
        t3b t3bVar = new t3b(activity);
        this.d = t3bVar;
        t3bVar.setTextSize(14);
        t3bVar.setTypeface(cm.o());
        m7c.W(t3bVar, j6c.gf, f6cVar);
        frameLayout2.addView(t3bVar, zdf.d(-1, 18.0f, 51, 8.0f, 2.0f, 8.0f, 0.0f));
        t3b t3bVar2 = new t3b(activity);
        this.e = t3bVar2;
        t3bVar2.setTextSize(14);
        int i3 = j6c.Gl;
        m7c.W(t3bVar2, i3, f6cVar);
        frameLayout2.addView(t3bVar2, zdf.d(-1, 18.0f, 51, 8.0f, 20.0f, 8.0f, 0.0f));
        t3b t3bVar3 = new t3b(activity);
        this.f = t3bVar3;
        t3bVar3.setTextSize(14);
        m7c.W(t3bVar3, i3, f6cVar);
        t3bVar3.setAlpha(0.0f);
        frameLayout2.addView(t3bVar3, zdf.d(-1, 18.0f, 51, 8.0f, 20.0f, 8.0f, 0.0f));
        ImageView imageView2 = new ImageView(activity);
        this.s = imageView2;
        imageView2.setScaleType(ImageView.ScaleType.CENTER);
        imageView2.setImageResource(2131231508);
        m7c.s(imageView2, j6c.Fl, f6cVar, PorterDuff.Mode.MULTIPLY);
        imageView2.setBackground(j6c.c0(j6c.u0(j6c.c6, f6cVar), 1, cm.M(18.0f)));
        imageView2.setVisibility(8);
        imageView2.setOnClickListener(new b19(this, (byte) 29));
        ((LinearLayout) this.b).addView(imageView2, zdf.t(36, 36, 21, 0, 0, 4, 0));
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
                int i = j6c.b5;
                v24 v24Var = (v24) this.w;
                jt1 jt1Var = v24Var.o1;
                paint2.setColor(j6c.u0(i, v24Var.K0));
                if (((Bitmap) this.e) == null) {
                    f = 1.0f;
                } else {
                    f = 0.85f;
                }
                paint2.setAlpha((int) (f * 255.0f));
                View[] viewPages = jt1Var.getViewPages();
                v24Var.w1 = 0.0f;
                for (View view : viewPages) {
                    if (view instanceof f24) {
                        f24 f24Var = (f24) view;
                        v24Var.w1 = (Utilities.i(1.0f - Math.abs(f24Var.getTranslationX() / f24Var.getMeasuredWidth()), 1.0f, 0.0f) * f24Var.b()) + v24Var.w1;
                        if (f24Var.getVisibility() == 0) {
                            f24Var.c();
                        }
                    }
                }
                hn hnVar = (hn) this.n;
                if (v24Var.w1 <= 0.0f) {
                    f2 = 1.0f;
                } else {
                    f2 = 0.0f;
                }
                boolean z2 = false;
                float e = hnVar.e(false, f2);
                float paddingTop = (v24Var.w1 + jt1Var.getPaddingTop()) - cm.X1(e, cm.M(8.0f), jt1Var.getPaddingTop());
                RectF rectF2 = cm.P;
                rectF2.set(v24Var.v0, paddingTop, getWidth() - v24Var.v0, cm.M(8.0f) + getHeight());
                if (((Bitmap) this.e) != null) {
                    ((Matrix) this.h).reset();
                    ((Matrix) this.h).postScale(16.0f, 16.0f);
                    ((Matrix) this.h).postTranslate(0.0f, -getY());
                    ((BitmapShader) this.f).setLocalMatrix((Matrix) this.h);
                    canvas.drawRoundRect(rectF2, cm.M(14.0f), cm.M(14.0f), (Paint) this.c);
                }
                if (rectF2.top < cm.m) {
                    z = true;
                } else {
                    z = false;
                }
                Boolean bool = (Boolean) this.s;
                if (bool == null || bool.booleanValue() != z) {
                    this.s = Boolean.valueOf(z);
                    Window window = v24Var.getWindow();
                    if (z && cm.B(paint2.getColor()) >= 0.721f) {
                        z2 = true;
                    }
                    cm.q3(window, z2);
                }
                float f3 = 1.0f - e;
                canvas.drawRoundRect(rectF2, cm.M(14.0f) * f3, cm.M(14.0f) * f3, paint2);
                rectF.set((getWidth() - cm.M(36.0f)) / 2.0f, cm.M(9.66f) + paddingTop, (cm.M(36.0f) + getWidth()) / 2.0f, paddingTop + cm.M(13.66f));
                paint.setColor(1367573379);
                paint.setAlpha((int) (f3 * 81.0f));
                canvas.drawRoundRect(rectF, cm.M(4.0f), cm.M(4.0f), paint);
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
                    v24 v24Var = (v24) this.w;
                    if (y < v24Var.w1) {
                        v24Var.dismiss();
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
                v24 v24Var = (v24) this.w;
                if (((Bitmap) this.e) == null) {
                    f6c f6cVar = v24Var.K0;
                    if (f6cVar == null) {
                        if (!j6c.I.o()) {
                            return;
                        }
                    } else if (!f6cVar.a()) {
                        return;
                    }
                    if (v24Var.v1 != null && hwa.o() > 0 && !fk6.f()) {
                        Point point = cm.q;
                        Bitmap createBitmap = Bitmap.createBitmap(point.x / 16, point.y / 16, Bitmap.Config.ARGB_8888);
                        ((ptb) v24Var.v1.b).R(16.0f, createBitmap);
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
                float min = Math.min(size2 * 0.45f, (cm.M(350.0f) / 0.55f) * 0.45f);
                v24 v24Var = (v24) this.w;
                v24Var.q1 = min;
                jt1 jt1Var = v24Var.o1;
                jt1Var.setPadding(0, cm.m, 0, 0);
                jt1Var.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
                u24 u24Var = v24Var.p1;
                if (u24Var != null) {
                    u24Var.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), 0);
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

    public v14(v24 v24Var, Context context) {
        super(context);
        this.w = v24Var;
        this.b = new Paint(1);
        this.c = new Paint(3);
        this.d = new Paint(1);
        this.n = new hn(this, 0L, 250L, i83.h);
        this.r = new RectF();
    }
}
