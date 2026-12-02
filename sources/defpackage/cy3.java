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
public final class cy3 extends FrameLayout {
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

    public cy3(hka hkaVar, Activity activity, stb stbVar) {
        super(activity);
        this.w = hkaVar;
        LinearLayout linearLayout = new LinearLayout(activity);
        this.b = linearLayout;
        linearLayout.setOrientation(0);
        linearLayout.setBackground(xtb.a0(xtb.v0(xtb.i6, stbVar), 20, 20, 6, 6));
        e5f.b(linearLayout, 0.02f, 1.2f);
        addView(linearLayout, tye.d(-1, -1.0f, 119, 4.0f, 4.0f, 4.0f, 4.0f));
        ImageView imageView = new ImageView(activity);
        this.c = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        vub.s(imageView, xtb.lf, stbVar, PorterDuff.Mode.MULTIPLY);
        linearLayout.addView(imageView, tye.r(40, 38, 51));
        FrameLayout frameLayout = new FrameLayout(activity);
        this.h = frameLayout;
        linearLayout.addView(frameLayout, tye.t(-2, -1, 115, 6, 0, 0, 0));
        this.n = new af0[3];
        for (int i = 2; i >= 0; i--) {
            ((af0[]) this.n)[i] = new af0(activity);
            ((af0[]) this.n)[i].setRoundRadius(ol.M(6.0f));
            ((af0[]) this.n)[i].setVisibility(8);
            int i2 = 32 - (i << 2);
            ((FrameLayout) this.h).addView(((af0[]) this.n)[i], tye.d(i2, i2, 19, i * 12, 0.0f, 0.0f, 0.0f));
        }
        af0 af0Var = new af0(activity);
        this.r = af0Var;
        af0Var.setRoundRadius(ol.M(4.0f));
        af0Var.setVisibility(8);
        ((LinearLayout) this.b).addView(af0Var, tye.t(34, 34, 19, 6, 0, 0, 0));
        FrameLayout frameLayout2 = new FrameLayout(activity);
        ((LinearLayout) this.b).addView(frameLayout2, tye.p(0, -1, 1.0f, 119));
        ura uraVar = new ura(activity);
        this.d = uraVar;
        uraVar.setTextSize(14);
        uraVar.setTypeface(ol.o());
        vub.W(uraVar, xtb.nf, stbVar);
        frameLayout2.addView(uraVar, tye.d(-1, 18.0f, 51, 8.0f, 2.0f, 8.0f, 0.0f));
        ura uraVar2 = new ura(activity);
        this.e = uraVar2;
        uraVar2.setTextSize(14);
        int i3 = xtb.Ol;
        vub.W(uraVar2, i3, stbVar);
        frameLayout2.addView(uraVar2, tye.d(-1, 18.0f, 51, 8.0f, 20.0f, 8.0f, 0.0f));
        ura uraVar3 = new ura(activity);
        this.f = uraVar3;
        uraVar3.setTextSize(14);
        vub.W(uraVar3, i3, stbVar);
        uraVar3.setAlpha(0.0f);
        frameLayout2.addView(uraVar3, tye.d(-1, 18.0f, 51, 8.0f, 20.0f, 8.0f, 0.0f));
        ImageView imageView2 = new ImageView(activity);
        this.s = imageView2;
        imageView2.setScaleType(ImageView.ScaleType.CENTER);
        imageView2.setImageResource(2131231506);
        vub.s(imageView2, xtb.Nl, stbVar, PorterDuff.Mode.MULTIPLY);
        imageView2.setBackground(xtb.f0(xtb.v0(xtb.i6, stbVar), 1, ol.M(18.0f)));
        imageView2.setVisibility(8);
        imageView2.setOnClickListener(new xs8(this, (byte) 24));
        ((LinearLayout) this.b).addView(imageView2, tye.t(36, 36, 21, 0, 0, 4, 0));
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
                int i = xtb.h5;
                cz3 cz3Var = (cz3) this.w;
                is1 is1Var = cz3Var.l1;
                paint2.setColor(xtb.v0(i, cz3Var.H0));
                if (((Bitmap) this.e) == null) {
                    f = 1.0f;
                } else {
                    f = 0.85f;
                }
                paint2.setAlpha((int) (f * 255.0f));
                View[] viewPages = is1Var.getViewPages();
                cz3Var.t1 = 0.0f;
                for (View view : viewPages) {
                    if (view instanceof my3) {
                        my3 my3Var = (my3) view;
                        cz3Var.t1 = (Utilities.i(1.0f - Math.abs(my3Var.getTranslationX() / my3Var.getMeasuredWidth()), 1.0f, 0.0f) * my3Var.b()) + cz3Var.t1;
                        if (my3Var.getVisibility() == 0) {
                            my3Var.c();
                        }
                    }
                }
                tm tmVar = (tm) this.n;
                if (cz3Var.t1 <= 0.0f) {
                    f2 = 1.0f;
                } else {
                    f2 = 0.0f;
                }
                boolean z2 = false;
                float e = tmVar.e(false, f2);
                float paddingTop = (cz3Var.t1 + is1Var.getPaddingTop()) - ol.V1(e, ol.M(8.0f), is1Var.getPaddingTop());
                RectF rectF2 = ol.P;
                rectF2.set(cz3Var.s0, paddingTop, getWidth() - cz3Var.s0, ol.M(8.0f) + getHeight());
                if (((Bitmap) this.e) != null) {
                    ((Matrix) this.h).reset();
                    ((Matrix) this.h).postScale(16.0f, 16.0f);
                    ((Matrix) this.h).postTranslate(0.0f, -getY());
                    ((BitmapShader) this.f).setLocalMatrix((Matrix) this.h);
                    canvas.drawRoundRect(rectF2, ol.M(14.0f), ol.M(14.0f), (Paint) this.c);
                }
                if (rectF2.top < ol.m) {
                    z = true;
                } else {
                    z = false;
                }
                Boolean bool = (Boolean) this.s;
                if (bool == null || bool.booleanValue() != z) {
                    this.s = Boolean.valueOf(z);
                    Window window = cz3Var.getWindow();
                    if (z && ol.B(paint2.getColor()) >= 0.721f) {
                        z2 = true;
                    }
                    ol.o3(window, z2);
                }
                float f3 = 1.0f - e;
                canvas.drawRoundRect(rectF2, ol.M(14.0f) * f3, ol.M(14.0f) * f3, paint2);
                rectF.set((getWidth() - ol.M(36.0f)) / 2.0f, ol.M(9.66f) + paddingTop, (ol.M(36.0f) + getWidth()) / 2.0f, paddingTop + ol.M(13.66f));
                paint.setColor(1367573379);
                paint.setAlpha((int) (f3 * 81.0f));
                canvas.drawRoundRect(rectF, ol.M(4.0f), ol.M(4.0f), paint);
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
                    cz3 cz3Var = (cz3) this.w;
                    if (y < cz3Var.t1) {
                        cz3Var.dismiss();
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
                cz3 cz3Var = (cz3) this.w;
                if (((Bitmap) this.e) == null) {
                    stb stbVar = cz3Var.H0;
                    if (stbVar == null) {
                        if (!xtb.I.o()) {
                            return;
                        }
                    } else if (!stbVar.b()) {
                        return;
                    }
                    if (cz3Var.s1 != null && mka.o() > 0 && !gc6.f()) {
                        Point point = ol.q;
                        Bitmap createBitmap = Bitmap.createBitmap(point.x / 16, point.y / 16, Bitmap.Config.ARGB_8888);
                        ((nhb) cz3Var.s1.b).Z(16.0f, createBitmap);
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
                float min = Math.min(size2 * 0.45f, (ol.M(350.0f) / 0.55f) * 0.45f);
                cz3 cz3Var = (cz3) this.w;
                cz3Var.n1 = min;
                is1 is1Var = cz3Var.l1;
                is1Var.setPadding(0, ol.m, 0, 0);
                is1Var.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
                bz3 bz3Var = cz3Var.m1;
                if (bz3Var != null) {
                    bz3Var.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), 0);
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

    public cy3(cz3 cz3Var, Context context) {
        super(context);
        this.w = cz3Var;
        this.b = new Paint(1);
        this.c = new Paint(3);
        this.d = new Paint(1);
        this.n = new tm(this, 0L, 250L, j63.h);
        this.r = new RectF();
    }
}
