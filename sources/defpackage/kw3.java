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
public final class kw3 extends FrameLayout {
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

    public kw3(lia liaVar, Activity activity, trb trbVar) {
        super(activity);
        this.w = liaVar;
        LinearLayout linearLayout = new LinearLayout(activity);
        this.b = linearLayout;
        linearLayout.setOrientation(0);
        linearLayout.setBackground(xrb.a0(xrb.v0(xrb.i6, trbVar), 20, 20, 6, 6));
        c3f.b(linearLayout, 0.02f, 1.2f);
        addView(linearLayout, rwe.d(-1, -1.0f, 119, 4.0f, 4.0f, 4.0f, 4.0f));
        ImageView imageView = new ImageView(activity);
        this.c = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        vsb.s(imageView, xrb.lf, trbVar, PorterDuff.Mode.MULTIPLY);
        linearLayout.addView(imageView, rwe.r(40, 38, 51));
        FrameLayout frameLayout = new FrameLayout(activity);
        this.h = frameLayout;
        linearLayout.addView(frameLayout, rwe.t(-2, -1, 115, 6, 0, 0, 0));
        this.n = new de0[3];
        for (int i = 2; i >= 0; i--) {
            ((de0[]) this.n)[i] = new de0(activity);
            ((de0[]) this.n)[i].setRoundRadius(hl.M(6.0f));
            ((de0[]) this.n)[i].setVisibility(8);
            int i2 = 32 - (i << 2);
            ((FrameLayout) this.h).addView(((de0[]) this.n)[i], rwe.d(i2, i2, 19, i * 12, 0.0f, 0.0f, 0.0f));
        }
        de0 de0Var = new de0(activity);
        this.r = de0Var;
        de0Var.setRoundRadius(hl.M(4.0f));
        de0Var.setVisibility(8);
        ((LinearLayout) this.b).addView(de0Var, rwe.t(34, 34, 19, 6, 0, 0, 0));
        FrameLayout frameLayout2 = new FrameLayout(activity);
        ((LinearLayout) this.b).addView(frameLayout2, rwe.p(0, -1, 1.0f, 119));
        xpa xpaVar = new xpa(activity);
        this.d = xpaVar;
        xpaVar.setTextSize(14);
        xpaVar.setTypeface(hl.o());
        vsb.W(xpaVar, xrb.nf, trbVar);
        frameLayout2.addView(xpaVar, rwe.d(-1, 18.0f, 51, 8.0f, 2.0f, 8.0f, 0.0f));
        xpa xpaVar2 = new xpa(activity);
        this.e = xpaVar2;
        xpaVar2.setTextSize(14);
        int i3 = xrb.Ol;
        vsb.W(xpaVar2, i3, trbVar);
        frameLayout2.addView(xpaVar2, rwe.d(-1, 18.0f, 51, 8.0f, 20.0f, 8.0f, 0.0f));
        xpa xpaVar3 = new xpa(activity);
        this.f = xpaVar3;
        xpaVar3.setTextSize(14);
        vsb.W(xpaVar3, i3, trbVar);
        xpaVar3.setAlpha(0.0f);
        frameLayout2.addView(xpaVar3, rwe.d(-1, 18.0f, 51, 8.0f, 20.0f, 8.0f, 0.0f));
        ImageView imageView2 = new ImageView(activity);
        this.s = imageView2;
        imageView2.setScaleType(ImageView.ScaleType.CENTER);
        imageView2.setImageResource(2131231506);
        vsb.s(imageView2, xrb.Nl, trbVar, PorterDuff.Mode.MULTIPLY);
        imageView2.setBackground(xrb.f0(xrb.v0(xrb.i6, trbVar), 1, hl.M(18.0f)));
        imageView2.setVisibility(8);
        imageView2.setOnClickListener(new cr8(this, (byte) 24));
        ((LinearLayout) this.b).addView(imageView2, rwe.t(36, 36, 21, 0, 0, 4, 0));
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
                int i = xrb.h5;
                lx3 lx3Var = (lx3) this.w;
                kr1 kr1Var = lx3Var.p1;
                paint2.setColor(xrb.v0(i, lx3Var.J0));
                if (((Bitmap) this.e) == null) {
                    f = 1.0f;
                } else {
                    f = 0.85f;
                }
                paint2.setAlpha((int) (f * 255.0f));
                View[] viewPages = kr1Var.getViewPages();
                lx3Var.x1 = 0.0f;
                for (View view : viewPages) {
                    if (view instanceof uw3) {
                        uw3 uw3Var = (uw3) view;
                        lx3Var.x1 = (Utilities.i(1.0f - Math.abs(uw3Var.getTranslationX() / uw3Var.getMeasuredWidth()), 1.0f, 0.0f) * uw3Var.b()) + lx3Var.x1;
                        if (uw3Var.getVisibility() == 0) {
                            uw3Var.c();
                        }
                    }
                }
                mm mmVar = (mm) this.n;
                if (lx3Var.x1 <= 0.0f) {
                    f2 = 1.0f;
                } else {
                    f2 = 0.0f;
                }
                boolean z2 = false;
                float e = mmVar.e(false, f2);
                float paddingTop = (lx3Var.x1 + kr1Var.getPaddingTop()) - hl.V1(e, hl.M(8.0f), kr1Var.getPaddingTop());
                RectF rectF2 = hl.P;
                rectF2.set(lx3Var.u0, paddingTop, getWidth() - lx3Var.u0, hl.M(8.0f) + getHeight());
                if (((Bitmap) this.e) != null) {
                    ((Matrix) this.h).reset();
                    ((Matrix) this.h).postScale(16.0f, 16.0f);
                    ((Matrix) this.h).postTranslate(0.0f, -getY());
                    ((BitmapShader) this.f).setLocalMatrix((Matrix) this.h);
                    canvas.drawRoundRect(rectF2, hl.M(14.0f), hl.M(14.0f), (Paint) this.c);
                }
                if (rectF2.top < hl.m) {
                    z = true;
                } else {
                    z = false;
                }
                Boolean bool = (Boolean) this.s;
                if (bool == null || bool.booleanValue() != z) {
                    this.s = Boolean.valueOf(z);
                    Window window = lx3Var.getWindow();
                    if (z && hl.B(paint2.getColor()) >= 0.721f) {
                        z2 = true;
                    }
                    hl.o3(window, z2);
                }
                float f3 = 1.0f - e;
                canvas.drawRoundRect(rectF2, hl.M(14.0f) * f3, hl.M(14.0f) * f3, paint2);
                rectF.set((getWidth() - hl.M(36.0f)) / 2.0f, hl.M(9.66f) + paddingTop, (hl.M(36.0f) + getWidth()) / 2.0f, paddingTop + hl.M(13.66f));
                paint.setColor(1367573379);
                paint.setAlpha((int) (f3 * 81.0f));
                canvas.drawRoundRect(rectF, hl.M(4.0f), hl.M(4.0f), paint);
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
                    lx3 lx3Var = (lx3) this.w;
                    if (y < lx3Var.x1) {
                        lx3Var.dismiss();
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
                lx3 lx3Var = (lx3) this.w;
                if (((Bitmap) this.e) == null) {
                    trb trbVar = lx3Var.J0;
                    if (trbVar == null) {
                        if (!xrb.I.o()) {
                            return;
                        }
                    } else if (!trbVar.a()) {
                        return;
                    }
                    if (lx3Var.w1 != null && qia.o() > 0 && !oa6.f()) {
                        Point point = hl.q;
                        Bitmap createBitmap = Bitmap.createBitmap(point.x / 16, point.y / 16, Bitmap.Config.ARGB_8888);
                        ((pfb) lx3Var.w1.b).X(16.0f, createBitmap);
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
                float min = Math.min(size2 * 0.45f, (hl.M(350.0f) / 0.55f) * 0.45f);
                lx3 lx3Var = (lx3) this.w;
                lx3Var.r1 = min;
                kr1 kr1Var = lx3Var.p1;
                kr1Var.setPadding(0, hl.m, 0, 0);
                kr1Var.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
                kx3 kx3Var = lx3Var.q1;
                if (kx3Var != null) {
                    kx3Var.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), 0);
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

    public kw3(lx3 lx3Var, Context context) {
        super(context);
        this.w = lx3Var;
        this.b = new Paint(1);
        this.c = new Paint(3);
        this.d = new Paint(1);
        this.n = new mm(this, 0L, 250L, v43.h);
        this.r = new RectF();
    }
}
