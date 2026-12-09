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
public final class my3 extends FrameLayout {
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

    public my3(vma vmaVar, Activity activity, iwb iwbVar) {
        super(activity);
        this.w = vmaVar;
        LinearLayout linearLayout = new LinearLayout(activity);
        this.b = linearLayout;
        linearLayout.setOrientation(0);
        linearLayout.setBackground(nwb.a0(nwb.w0(nwb.i6, iwbVar), 20, 20, 6, 6));
        w7f.b(linearLayout, 0.02f, 1.2f);
        addView(linearLayout, k1f.d(-1, -1.0f, 119, 4.0f, 4.0f, 4.0f, 4.0f));
        ImageView imageView = new ImageView(activity);
        this.c = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        lxb.s(imageView, nwb.lf, iwbVar, PorterDuff.Mode.MULTIPLY);
        linearLayout.addView(imageView, k1f.r(40, 38, 51));
        FrameLayout frameLayout = new FrameLayout(activity);
        this.h = frameLayout;
        linearLayout.addView(frameLayout, k1f.t(-2, -1, 115, 6, 0, 0, 0));
        this.n = new lf0[3];
        for (int i = 2; i >= 0; i--) {
            ((lf0[]) this.n)[i] = new lf0(activity);
            ((lf0[]) this.n)[i].setRoundRadius(bm.M(6.0f));
            ((lf0[]) this.n)[i].setVisibility(8);
            int i2 = 32 - (i << 2);
            ((FrameLayout) this.h).addView(((lf0[]) this.n)[i], k1f.d(i2, i2, 19, i * 12, 0.0f, 0.0f, 0.0f));
        }
        lf0 lf0Var = new lf0(activity);
        this.r = lf0Var;
        lf0Var.setRoundRadius(bm.M(4.0f));
        lf0Var.setVisibility(8);
        ((LinearLayout) this.b).addView(lf0Var, k1f.t(34, 34, 19, 6, 0, 0, 0));
        FrameLayout frameLayout2 = new FrameLayout(activity);
        ((LinearLayout) this.b).addView(frameLayout2, k1f.p(0, -1, 1.0f, 119));
        qua quaVar = new qua(activity);
        this.d = quaVar;
        quaVar.setTextSize(14);
        quaVar.setTypeface(bm.o());
        lxb.W(quaVar, nwb.nf, iwbVar);
        frameLayout2.addView(quaVar, k1f.d(-1, 18.0f, 51, 8.0f, 2.0f, 8.0f, 0.0f));
        qua quaVar2 = new qua(activity);
        this.e = quaVar2;
        quaVar2.setTextSize(14);
        int i3 = nwb.Ml;
        lxb.W(quaVar2, i3, iwbVar);
        frameLayout2.addView(quaVar2, k1f.d(-1, 18.0f, 51, 8.0f, 20.0f, 8.0f, 0.0f));
        qua quaVar3 = new qua(activity);
        this.f = quaVar3;
        quaVar3.setTextSize(14);
        lxb.W(quaVar3, i3, iwbVar);
        quaVar3.setAlpha(0.0f);
        frameLayout2.addView(quaVar3, k1f.d(-1, 18.0f, 51, 8.0f, 20.0f, 8.0f, 0.0f));
        ImageView imageView2 = new ImageView(activity);
        this.s = imageView2;
        imageView2.setScaleType(ImageView.ScaleType.CENTER);
        imageView2.setImageResource(2131231506);
        lxb.s(imageView2, nwb.Ll, iwbVar, PorterDuff.Mode.MULTIPLY);
        imageView2.setBackground(nwb.f0(nwb.w0(nwb.i6, iwbVar), 1, bm.M(18.0f)));
        imageView2.setVisibility(8);
        imageView2.setOnClickListener(new zt8(this, (byte) 27));
        ((LinearLayout) this.b).addView(imageView2, k1f.t(36, 36, 21, 0, 0, 4, 0));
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
                int i = nwb.h5;
                mz3 mz3Var = (mz3) this.w;
                ts1 ts1Var = mz3Var.l1;
                paint2.setColor(nwb.w0(i, mz3Var.H0));
                if (((Bitmap) this.e) == null) {
                    f = 1.0f;
                } else {
                    f = 0.85f;
                }
                paint2.setAlpha((int) (f * 255.0f));
                View[] viewPages = ts1Var.getViewPages();
                mz3Var.t1 = 0.0f;
                for (View view : viewPages) {
                    if (view instanceof wy3) {
                        wy3 wy3Var = (wy3) view;
                        mz3Var.t1 = (Utilities.i(1.0f - Math.abs(wy3Var.getTranslationX() / wy3Var.getMeasuredWidth()), 1.0f, 0.0f) * wy3Var.b()) + mz3Var.t1;
                        if (wy3Var.getVisibility() == 0) {
                            wy3Var.c();
                        }
                    }
                }
                gn gnVar = (gn) this.n;
                if (mz3Var.t1 <= 0.0f) {
                    f2 = 1.0f;
                } else {
                    f2 = 0.0f;
                }
                boolean z2 = false;
                float e = gnVar.e(false, f2);
                float paddingTop = (mz3Var.t1 + ts1Var.getPaddingTop()) - bm.X1(e, bm.M(8.0f), ts1Var.getPaddingTop());
                RectF rectF2 = bm.P;
                rectF2.set(mz3Var.s0, paddingTop, getWidth() - mz3Var.s0, bm.M(8.0f) + getHeight());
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
                    Window window = mz3Var.getWindow();
                    if (z && bm.B(paint2.getColor()) >= 0.721f) {
                        z2 = true;
                    }
                    bm.q3(window, z2);
                }
                float f3 = 1.0f - e;
                canvas.drawRoundRect(rectF2, bm.M(14.0f) * f3, bm.M(14.0f) * f3, paint2);
                rectF.set((getWidth() - bm.M(36.0f)) / 2.0f, bm.M(9.66f) + paddingTop, (bm.M(36.0f) + getWidth()) / 2.0f, paddingTop + bm.M(13.66f));
                paint.setColor(1367573379);
                paint.setAlpha((int) (f3 * 81.0f));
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
                    mz3 mz3Var = (mz3) this.w;
                    if (y < mz3Var.t1) {
                        mz3Var.dismiss();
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
                mz3 mz3Var = (mz3) this.w;
                if (((Bitmap) this.e) == null) {
                    iwb iwbVar = mz3Var.H0;
                    if (iwbVar == null) {
                        if (!nwb.I.o()) {
                            return;
                        }
                    } else if (!iwbVar.b()) {
                        return;
                    }
                    if (mz3Var.s1 != null && bna.o() > 0 && !be6.f()) {
                        Point point = bm.q;
                        Bitmap createBitmap = Bitmap.createBitmap(point.x / 16, point.y / 16, Bitmap.Config.ARGB_8888);
                        ((fkb) mz3Var.s1.b).R(16.0f, createBitmap);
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
                mz3 mz3Var = (mz3) this.w;
                mz3Var.n1 = min;
                ts1 ts1Var = mz3Var.l1;
                ts1Var.setPadding(0, bm.m, 0, 0);
                ts1Var.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
                lz3 lz3Var = mz3Var.m1;
                if (lz3Var != null) {
                    lz3Var.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), 0);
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

    public my3(mz3 mz3Var, Context context) {
        super(context);
        this.w = mz3Var;
        this.b = new Paint(1);
        this.c = new Paint(3);
        this.d = new Paint(1);
        this.n = new gn(this, 0L, 250L, t63.h);
        this.r = new RectF();
    }
}
