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
public final class ix3 extends FrameLayout {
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

    public ix3(qja qjaVar, Activity activity, ysb ysbVar) {
        super(activity);
        this.w = qjaVar;
        LinearLayout linearLayout = new LinearLayout(activity);
        this.b = linearLayout;
        linearLayout.setOrientation(0);
        linearLayout.setBackground(ctb.a0(ctb.v0(ctb.i6, ysbVar), 20, 20, 6, 6));
        f4f.b(linearLayout, 0.02f, 1.2f);
        addView(linearLayout, uxe.d(-1, -1.0f, 119, 4.0f, 4.0f, 4.0f, 4.0f));
        ImageView imageView = new ImageView(activity);
        this.c = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        aub.s(imageView, ctb.lf, ysbVar, PorterDuff.Mode.MULTIPLY);
        linearLayout.addView(imageView, uxe.r(40, 38, 51));
        FrameLayout frameLayout = new FrameLayout(activity);
        this.h = frameLayout;
        linearLayout.addView(frameLayout, uxe.t(-2, -1, 115, 6, 0, 0, 0));
        this.n = new ne0[3];
        for (int i = 2; i >= 0; i--) {
            ((ne0[]) this.n)[i] = new ne0(activity);
            ((ne0[]) this.n)[i].setRoundRadius(gl.M(6.0f));
            ((ne0[]) this.n)[i].setVisibility(8);
            int i2 = 32 - (i << 2);
            ((FrameLayout) this.h).addView(((ne0[]) this.n)[i], uxe.d(i2, i2, 19, i * 12, 0.0f, 0.0f, 0.0f));
        }
        ne0 ne0Var = new ne0(activity);
        this.r = ne0Var;
        ne0Var.setRoundRadius(gl.M(4.0f));
        ne0Var.setVisibility(8);
        ((LinearLayout) this.b).addView(ne0Var, uxe.t(34, 34, 19, 6, 0, 0, 0));
        FrameLayout frameLayout2 = new FrameLayout(activity);
        ((LinearLayout) this.b).addView(frameLayout2, uxe.p(0, -1, 1.0f, 119));
        dra draVar = new dra(activity);
        this.d = draVar;
        draVar.setTextSize(14);
        draVar.setTypeface(gl.o());
        aub.W(draVar, ctb.nf, ysbVar);
        frameLayout2.addView(draVar, uxe.d(-1, 18.0f, 51, 8.0f, 2.0f, 8.0f, 0.0f));
        dra draVar2 = new dra(activity);
        this.e = draVar2;
        draVar2.setTextSize(14);
        int i3 = ctb.Ol;
        aub.W(draVar2, i3, ysbVar);
        frameLayout2.addView(draVar2, uxe.d(-1, 18.0f, 51, 8.0f, 20.0f, 8.0f, 0.0f));
        dra draVar3 = new dra(activity);
        this.f = draVar3;
        draVar3.setTextSize(14);
        aub.W(draVar3, i3, ysbVar);
        draVar3.setAlpha(0.0f);
        frameLayout2.addView(draVar3, uxe.d(-1, 18.0f, 51, 8.0f, 20.0f, 8.0f, 0.0f));
        ImageView imageView2 = new ImageView(activity);
        this.s = imageView2;
        imageView2.setScaleType(ImageView.ScaleType.CENTER);
        imageView2.setImageResource(2131231506);
        aub.s(imageView2, ctb.Nl, ysbVar, PorterDuff.Mode.MULTIPLY);
        imageView2.setBackground(ctb.f0(ctb.v0(ctb.i6, ysbVar), 1, gl.M(18.0f)));
        imageView2.setVisibility(8);
        imageView2.setOnClickListener(new gs8(this, (byte) 24));
        ((LinearLayout) this.b).addView(imageView2, uxe.t(36, 36, 21, 0, 0, 4, 0));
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
                int i = ctb.h5;
                jy3 jy3Var = (jy3) this.w;
                vr1 vr1Var = jy3Var.l1;
                paint2.setColor(ctb.v0(i, jy3Var.H0));
                if (((Bitmap) this.e) == null) {
                    f = 1.0f;
                } else {
                    f = 0.85f;
                }
                paint2.setAlpha((int) (f * 255.0f));
                View[] viewPages = vr1Var.getViewPages();
                jy3Var.t1 = 0.0f;
                for (View view : viewPages) {
                    if (view instanceof tx3) {
                        tx3 tx3Var = (tx3) view;
                        jy3Var.t1 = (Utilities.i(1.0f - Math.abs(tx3Var.getTranslationX() / tx3Var.getMeasuredWidth()), 1.0f, 0.0f) * tx3Var.b()) + jy3Var.t1;
                        if (tx3Var.getVisibility() == 0) {
                            tx3Var.c();
                        }
                    }
                }
                lm lmVar = (lm) this.n;
                if (jy3Var.t1 <= 0.0f) {
                    f2 = 1.0f;
                } else {
                    f2 = 0.0f;
                }
                boolean z2 = false;
                float e = lmVar.e(false, f2);
                float paddingTop = (jy3Var.t1 + vr1Var.getPaddingTop()) - gl.V1(e, gl.M(8.0f), vr1Var.getPaddingTop());
                RectF rectF2 = gl.P;
                rectF2.set(jy3Var.s0, paddingTop, getWidth() - jy3Var.s0, gl.M(8.0f) + getHeight());
                if (((Bitmap) this.e) != null) {
                    ((Matrix) this.h).reset();
                    ((Matrix) this.h).postScale(16.0f, 16.0f);
                    ((Matrix) this.h).postTranslate(0.0f, -getY());
                    ((BitmapShader) this.f).setLocalMatrix((Matrix) this.h);
                    canvas.drawRoundRect(rectF2, gl.M(14.0f), gl.M(14.0f), (Paint) this.c);
                }
                if (rectF2.top < gl.m) {
                    z = true;
                } else {
                    z = false;
                }
                Boolean bool = (Boolean) this.s;
                if (bool == null || bool.booleanValue() != z) {
                    this.s = Boolean.valueOf(z);
                    Window window = jy3Var.getWindow();
                    if (z && gl.B(paint2.getColor()) >= 0.721f) {
                        z2 = true;
                    }
                    gl.o3(window, z2);
                }
                float f3 = 1.0f - e;
                canvas.drawRoundRect(rectF2, gl.M(14.0f) * f3, gl.M(14.0f) * f3, paint2);
                rectF.set((getWidth() - gl.M(36.0f)) / 2.0f, gl.M(9.66f) + paddingTop, (gl.M(36.0f) + getWidth()) / 2.0f, paddingTop + gl.M(13.66f));
                paint.setColor(1367573379);
                paint.setAlpha((int) (f3 * 81.0f));
                canvas.drawRoundRect(rectF, gl.M(4.0f), gl.M(4.0f), paint);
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
                    jy3 jy3Var = (jy3) this.w;
                    if (y < jy3Var.t1) {
                        jy3Var.dismiss();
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
                jy3 jy3Var = (jy3) this.w;
                if (((Bitmap) this.e) == null) {
                    ysb ysbVar = jy3Var.H0;
                    if (ysbVar == null) {
                        if (!ctb.I.o()) {
                            return;
                        }
                    } else if (!ysbVar.b()) {
                        return;
                    }
                    if (jy3Var.s1 != null && vja.o() > 0 && !mb6.f()) {
                        Point point = gl.q;
                        Bitmap createBitmap = Bitmap.createBitmap(point.x / 16, point.y / 16, Bitmap.Config.ARGB_8888);
                        ((tgb) jy3Var.s1.b).X(16.0f, createBitmap);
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
                float min = Math.min(size2 * 0.45f, (gl.M(350.0f) / 0.55f) * 0.45f);
                jy3 jy3Var = (jy3) this.w;
                jy3Var.n1 = min;
                vr1 vr1Var = jy3Var.l1;
                vr1Var.setPadding(0, gl.m, 0, 0);
                vr1Var.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
                iy3 iy3Var = jy3Var.m1;
                if (iy3Var != null) {
                    iy3Var.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), 0);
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

    public ix3(jy3 jy3Var, Context context) {
        super(context);
        this.w = jy3Var;
        this.b = new Paint(1);
        this.c = new Paint(3);
        this.d = new Paint(1);
        this.n = new lm(this, 0L, 250L, q53.h);
        this.r = new RectF();
    }
}
