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
public final class bz3 extends FrameLayout {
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

    public bz3(cqa cqaVar, Activity activity, k0c k0cVar) {
        super(activity);
        this.w = cqaVar;
        LinearLayout linearLayout = new LinearLayout(activity);
        this.b = linearLayout;
        linearLayout.setOrientation(0);
        linearLayout.setBackground(p0c.Y(p0c.u0(p0c.c6, k0cVar), 20, 20, 6, 6));
        cdf.b(linearLayout, 0.02f, 1.2f);
        addView(linearLayout, o6f.d(-1, -1.0f, 119, 4.0f, 4.0f, 4.0f, 4.0f));
        ImageView imageView = new ImageView(activity);
        this.c = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        r1c.s(imageView, p0c.ef, k0cVar, PorterDuff.Mode.MULTIPLY);
        linearLayout.addView(imageView, o6f.r(40, 38, 51));
        FrameLayout frameLayout = new FrameLayout(activity);
        this.h = frameLayout;
        linearLayout.addView(frameLayout, o6f.t(-2, -1, 115, 6, 0, 0, 0));
        this.n = new mf0[3];
        for (int i = 2; i >= 0; i--) {
            ((mf0[]) this.n)[i] = new mf0(activity);
            ((mf0[]) this.n)[i].setRoundRadius(bm.M(6.0f));
            ((mf0[]) this.n)[i].setVisibility(8);
            int i2 = 32 - (i << 2);
            ((FrameLayout) this.h).addView(((mf0[]) this.n)[i], o6f.d(i2, i2, 19, i * 12, 0.0f, 0.0f, 0.0f));
        }
        mf0 mf0Var = new mf0(activity);
        this.r = mf0Var;
        mf0Var.setRoundRadius(bm.M(4.0f));
        mf0Var.setVisibility(8);
        ((LinearLayout) this.b).addView(mf0Var, o6f.t(34, 34, 19, 6, 0, 0, 0));
        FrameLayout frameLayout2 = new FrameLayout(activity);
        ((LinearLayout) this.b).addView(frameLayout2, o6f.p(0, -1, 1.0f, 119));
        xxa xxaVar = new xxa(activity);
        this.d = xxaVar;
        xxaVar.setTextSize(14);
        xxaVar.setTypeface(bm.o());
        r1c.W(xxaVar, p0c.gf, k0cVar);
        frameLayout2.addView(xxaVar, o6f.d(-1, 18.0f, 51, 8.0f, 2.0f, 8.0f, 0.0f));
        xxa xxaVar2 = new xxa(activity);
        this.e = xxaVar2;
        xxaVar2.setTextSize(14);
        int i3 = p0c.Gl;
        r1c.W(xxaVar2, i3, k0cVar);
        frameLayout2.addView(xxaVar2, o6f.d(-1, 18.0f, 51, 8.0f, 20.0f, 8.0f, 0.0f));
        xxa xxaVar3 = new xxa(activity);
        this.f = xxaVar3;
        xxaVar3.setTextSize(14);
        r1c.W(xxaVar3, i3, k0cVar);
        xxaVar3.setAlpha(0.0f);
        frameLayout2.addView(xxaVar3, o6f.d(-1, 18.0f, 51, 8.0f, 20.0f, 8.0f, 0.0f));
        ImageView imageView2 = new ImageView(activity);
        this.s = imageView2;
        imageView2.setScaleType(ImageView.ScaleType.CENTER);
        imageView2.setImageResource(2131231508);
        r1c.s(imageView2, p0c.Fl, k0cVar, PorterDuff.Mode.MULTIPLY);
        imageView2.setBackground(p0c.d0(p0c.u0(p0c.c6, k0cVar), 1, bm.M(18.0f)));
        imageView2.setVisibility(8);
        imageView2.setOnClickListener(new aw8(this, (byte) 29));
        ((LinearLayout) this.b).addView(imageView2, o6f.t(36, 36, 21, 0, 0, 4, 0));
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
                int i = p0c.b5;
                b04 b04Var = (b04) this.w;
                ks1 ks1Var = b04Var.l1;
                paint2.setColor(p0c.u0(i, b04Var.H0));
                if (((Bitmap) this.e) == null) {
                    f = 1.0f;
                } else {
                    f = 0.85f;
                }
                paint2.setAlpha((int) (f * 255.0f));
                View[] viewPages = ks1Var.getViewPages();
                b04Var.t1 = 0.0f;
                for (View view : viewPages) {
                    if (view instanceof kz3) {
                        kz3 kz3Var = (kz3) view;
                        b04Var.t1 = (Utilities.i(1.0f - Math.abs(kz3Var.getTranslationX() / kz3Var.getMeasuredWidth()), 1.0f, 0.0f) * kz3Var.b()) + b04Var.t1;
                        if (kz3Var.getVisibility() == 0) {
                            kz3Var.c();
                        }
                    }
                }
                gn gnVar = (gn) this.n;
                if (b04Var.t1 <= 0.0f) {
                    f2 = 1.0f;
                } else {
                    f2 = 0.0f;
                }
                boolean z2 = false;
                float f3 = gnVar.f(false, f2);
                float paddingTop = (b04Var.t1 + ks1Var.getPaddingTop()) - bm.Y1(f3, bm.M(8.0f), ks1Var.getPaddingTop());
                RectF rectF2 = bm.P;
                rectF2.set(b04Var.s0, paddingTop, getWidth() - b04Var.s0, bm.M(8.0f) + getHeight());
                if (((Bitmap) this.e) != null) {
                    ((Matrix) this.h).reset();
                    ((Matrix) this.h).postScale(16.0f, 16.0f);
                    ((Matrix) this.h).postTranslate(0.0f, -getY());
                    ((BitmapShader) this.f).setLocalMatrix((Matrix) this.h);
                    canvas.drawRoundRect(rectF2, bm.M(14.0f), bm.M(14.0f), (Paint) this.c);
                }
                if (rectF2.top < bm.m) {
                    z = true;
                } else {
                    z = false;
                }
                Boolean bool = (Boolean) this.s;
                if (bool == null || bool.booleanValue() != z) {
                    this.s = Boolean.valueOf(z);
                    Window window = b04Var.getWindow();
                    if (z && bm.B(paint2.getColor()) >= 0.721f) {
                        z2 = true;
                    }
                    bm.r3(window, z2);
                }
                float f4 = 1.0f - f3;
                canvas.drawRoundRect(rectF2, bm.M(14.0f) * f4, bm.M(14.0f) * f4, paint2);
                rectF.set((getWidth() - bm.M(36.0f)) / 2.0f, bm.M(9.66f) + paddingTop, (bm.M(36.0f) + getWidth()) / 2.0f, paddingTop + bm.M(13.66f));
                paint.setColor(1367573379);
                paint.setAlpha((int) (f4 * 81.0f));
                canvas.drawRoundRect(rectF, bm.M(4.0f), bm.M(4.0f), paint);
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
                    b04 b04Var = (b04) this.w;
                    if (y < b04Var.t1) {
                        b04Var.dismiss();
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
                b04 b04Var = (b04) this.w;
                if (((Bitmap) this.e) == null) {
                    k0c k0cVar = b04Var.H0;
                    if (k0cVar == null) {
                        if (!p0c.I.o()) {
                            return;
                        }
                    } else if (!k0cVar.a()) {
                        return;
                    }
                    if (b04Var.s1 != null && hqa.o() > 0 && !nf6.f()) {
                        Point point = bm.q;
                        Bitmap createBitmap = Bitmap.createBitmap(point.x / 16, point.y / 16, Bitmap.Config.ARGB_8888);
                        ((wnb) b04Var.s1.b).R(16.0f, createBitmap);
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
                float min = Math.min(size2 * 0.45f, (bm.M(350.0f) / 0.55f) * 0.45f);
                b04 b04Var = (b04) this.w;
                b04Var.n1 = min;
                ks1 ks1Var = b04Var.l1;
                ks1Var.setPadding(0, bm.m, 0, 0);
                ks1Var.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
                a04 a04Var = b04Var.m1;
                if (a04Var != null) {
                    a04Var.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), 0);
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

    public bz3(b04 b04Var, Context context) {
        super(context);
        this.w = b04Var;
        this.b = new Paint(1);
        this.c = new Paint(3);
        this.d = new Paint(1);
        this.n = new gn(this, 0L, 250L, a73.h);
        this.r = new RectF();
    }
}
