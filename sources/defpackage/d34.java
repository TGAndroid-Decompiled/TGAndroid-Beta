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
public final class d34 extends FrameLayout {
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

    public d34(txa txaVar, Activity activity, h8c h8cVar) {
        super(activity);
        this.w = txaVar;
        LinearLayout linearLayout = new LinearLayout(activity);
        this.b = linearLayout;
        linearLayout.setOrientation(0);
        linearLayout.setBackground(l8c.Y(l8c.u0(l8c.c6, h8cVar), 20, 20, 6, 6));
        anf.b(linearLayout, 0.02f, 1.2f);
        addView(linearLayout, mgf.d(-1, -1.0f, 119, 4.0f, 4.0f, 4.0f, 4.0f));
        ImageView imageView = new ImageView(activity);
        this.c = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        n9c.s(imageView, l8c.ef, h8cVar, PorterDuff.Mode.MULTIPLY);
        linearLayout.addView(imageView, mgf.r(40, 38, 51));
        FrameLayout frameLayout = new FrameLayout(activity);
        this.h = frameLayout;
        linearLayout.addView(frameLayout, mgf.t(-2, -1, 115, 6, 0, 0, 0));
        this.n = new yg0[3];
        for (int i = 2; i >= 0; i--) {
            ((yg0[]) this.n)[i] = new yg0(activity);
            ((yg0[]) this.n)[i].setRoundRadius(cn.M(6.0f));
            ((yg0[]) this.n)[i].setVisibility(8);
            int i2 = 32 - (i << 2);
            ((FrameLayout) this.h).addView(((yg0[]) this.n)[i], mgf.d(i2, i2, 19, i * 12, 0.0f, 0.0f, 0.0f));
        }
        yg0 yg0Var = new yg0(activity);
        this.r = yg0Var;
        yg0Var.setRoundRadius(cn.M(4.0f));
        yg0Var.setVisibility(8);
        ((LinearLayout) this.b).addView(yg0Var, mgf.t(34, 34, 19, 6, 0, 0, 0));
        FrameLayout frameLayout2 = new FrameLayout(activity);
        ((LinearLayout) this.b).addView(frameLayout2, mgf.p(0, -1, 1.0f, 119));
        p5b p5bVar = new p5b(activity);
        this.d = p5bVar;
        p5bVar.setTextSize(14);
        p5bVar.setTypeface(cn.o());
        n9c.W(p5bVar, l8c.gf, h8cVar);
        frameLayout2.addView(p5bVar, mgf.d(-1, 18.0f, 51, 8.0f, 2.0f, 8.0f, 0.0f));
        p5b p5bVar2 = new p5b(activity);
        this.e = p5bVar2;
        p5bVar2.setTextSize(14);
        int i3 = l8c.Gl;
        n9c.W(p5bVar2, i3, h8cVar);
        frameLayout2.addView(p5bVar2, mgf.d(-1, 18.0f, 51, 8.0f, 20.0f, 8.0f, 0.0f));
        p5b p5bVar3 = new p5b(activity);
        this.f = p5bVar3;
        p5bVar3.setTextSize(14);
        n9c.W(p5bVar3, i3, h8cVar);
        p5bVar3.setAlpha(0.0f);
        frameLayout2.addView(p5bVar3, mgf.d(-1, 18.0f, 51, 8.0f, 20.0f, 8.0f, 0.0f));
        ImageView imageView2 = new ImageView(activity);
        this.s = imageView2;
        imageView2.setScaleType(ImageView.ScaleType.CENTER);
        imageView2.setImageResource(2131231509);
        n9c.s(imageView2, l8c.Fl, h8cVar, PorterDuff.Mode.MULTIPLY);
        imageView2.setBackground(l8c.d0(l8c.u0(l8c.c6, h8cVar), 1, cn.M(18.0f)));
        imageView2.setVisibility(8);
        imageView2.setOnClickListener(new rxa(this, (byte) 0));
        ((LinearLayout) this.b).addView(imageView2, mgf.t(36, 36, 21, 0, 0, 4, 0));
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
                int i = l8c.b5;
                d44 d44Var = (d44) this.w;
                gu1 gu1Var = d44Var.o1;
                paint2.setColor(l8c.u0(i, d44Var.K0));
                if (((Bitmap) this.e) == null) {
                    f = 1.0f;
                } else {
                    f = 0.85f;
                }
                paint2.setAlpha((int) (f * 255.0f));
                View[] viewPages = gu1Var.getViewPages();
                d44Var.w1 = 0.0f;
                for (View view : viewPages) {
                    if (view instanceof n34) {
                        n34 n34Var = (n34) view;
                        d44Var.w1 = (Utilities.i(1.0f - Math.abs(n34Var.getTranslationX() / n34Var.getMeasuredWidth()), 1.0f, 0.0f) * n34Var.b()) + d44Var.w1;
                        if (n34Var.getVisibility() == 0) {
                            n34Var.c();
                        }
                    }
                }
                io ioVar = (io) this.n;
                if (d44Var.w1 <= 0.0f) {
                    f2 = 1.0f;
                } else {
                    f2 = 0.0f;
                }
                boolean z2 = false;
                float f3 = ioVar.f(false, f2);
                float paddingTop = (d44Var.w1 + gu1Var.getPaddingTop()) - cn.Y1(f3, cn.M(8.0f), gu1Var.getPaddingTop());
                RectF rectF2 = cn.P;
                rectF2.set(d44Var.v0, paddingTop, getWidth() - d44Var.v0, cn.M(8.0f) + getHeight());
                if (((Bitmap) this.e) != null) {
                    ((Matrix) this.h).reset();
                    ((Matrix) this.h).postScale(16.0f, 16.0f);
                    ((Matrix) this.h).postTranslate(0.0f, -getY());
                    ((BitmapShader) this.f).setLocalMatrix((Matrix) this.h);
                    canvas.drawRoundRect(rectF2, cn.M(14.0f), cn.M(14.0f), (Paint) this.c);
                }
                if (rectF2.top < cn.m) {
                    z = true;
                } else {
                    z = false;
                }
                Boolean bool = (Boolean) this.s;
                if (bool == null || bool.booleanValue() != z) {
                    this.s = Boolean.valueOf(z);
                    Window window = d44Var.getWindow();
                    if (z && cn.B(paint2.getColor()) >= 0.721f) {
                        z2 = true;
                    }
                    cn.r3(window, z2);
                }
                float f4 = 1.0f - f3;
                canvas.drawRoundRect(rectF2, cn.M(14.0f) * f4, cn.M(14.0f) * f4, paint2);
                rectF.set((getWidth() - cn.M(36.0f)) / 2.0f, cn.M(9.66f) + paddingTop, (cn.M(36.0f) + getWidth()) / 2.0f, paddingTop + cn.M(13.66f));
                paint.setColor(1367573379);
                paint.setAlpha((int) (f4 * 81.0f));
                canvas.drawRoundRect(rectF, cn.M(4.0f), cn.M(4.0f), paint);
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
                    d44 d44Var = (d44) this.w;
                    if (y < d44Var.w1) {
                        d44Var.dismiss();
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
                d44 d44Var = (d44) this.w;
                if (((Bitmap) this.e) == null) {
                    h8c h8cVar = d44Var.K0;
                    if (h8cVar == null) {
                        if (!l8c.I.o()) {
                            return;
                        }
                    } else if (!h8cVar.a()) {
                        return;
                    }
                    if (d44Var.v1 != null && yxa.o() > 0 && !ol6.f()) {
                        Point point = cn.q;
                        Bitmap createBitmap = Bitmap.createBitmap(point.x / 16, point.y / 16, Bitmap.Config.ARGB_8888);
                        ((rvb) d44Var.v1.b).R(16.0f, createBitmap);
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
                float min = Math.min(size2 * 0.45f, (cn.M(350.0f) / 0.55f) * 0.45f);
                d44 d44Var = (d44) this.w;
                d44Var.q1 = min;
                gu1 gu1Var = d44Var.o1;
                gu1Var.setPadding(0, cn.m, 0, 0);
                gu1Var.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
                c44 c44Var = d44Var.p1;
                if (c44Var != null) {
                    c44Var.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), 0);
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

    public d34(d44 d44Var, Context context) {
        super(context);
        this.w = d44Var;
        this.b = new Paint(1);
        this.c = new Paint(3);
        this.d = new Paint(1);
        this.n = new io(this, 0L, 250L, m93.h);
        this.r = new RectF();
    }
}
