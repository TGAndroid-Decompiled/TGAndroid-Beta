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
public final class az3 extends FrameLayout {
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

    public az3(boa boaVar, Activity activity, yxb yxbVar) {
        super(activity);
        this.w = boaVar;
        LinearLayout linearLayout = new LinearLayout(activity);
        this.b = linearLayout;
        linearLayout.setOrientation(0);
        linearLayout.setBackground(cyb.X(cyb.u0(cyb.c6, yxbVar), 20, 20, 6, 6));
        r9f.b(linearLayout, 0.02f, 1.2f);
        addView(linearLayout, h3f.d(-1, -1.0f, 119, 4.0f, 4.0f, 4.0f, 4.0f));
        ImageView imageView = new ImageView(activity);
        this.c = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        ezb.s(imageView, cyb.ef, yxbVar, PorterDuff.Mode.MULTIPLY);
        linearLayout.addView(imageView, h3f.r(40, 38, 51));
        FrameLayout frameLayout = new FrameLayout(activity);
        this.h = frameLayout;
        linearLayout.addView(frameLayout, h3f.t(-2, -1, 115, 6, 0, 0, 0));
        this.n = new mf0[3];
        for (int i = 2; i >= 0; i--) {
            ((mf0[]) this.n)[i] = new mf0(activity);
            ((mf0[]) this.n)[i].setRoundRadius(bm.M(6.0f));
            ((mf0[]) this.n)[i].setVisibility(8);
            int i2 = 32 - (i << 2);
            ((FrameLayout) this.h).addView(((mf0[]) this.n)[i], h3f.d(i2, i2, 19, i * 12, 0.0f, 0.0f, 0.0f));
        }
        mf0 mf0Var = new mf0(activity);
        this.r = mf0Var;
        mf0Var.setRoundRadius(bm.M(4.0f));
        mf0Var.setVisibility(8);
        ((LinearLayout) this.b).addView(mf0Var, h3f.t(34, 34, 19, 6, 0, 0, 0));
        FrameLayout frameLayout2 = new FrameLayout(activity);
        ((LinearLayout) this.b).addView(frameLayout2, h3f.p(0, -1, 1.0f, 119));
        vva vvaVar = new vva(activity);
        this.d = vvaVar;
        vvaVar.setTextSize(14);
        vvaVar.setTypeface(bm.o());
        ezb.W(vvaVar, cyb.gf, yxbVar);
        frameLayout2.addView(vvaVar, h3f.d(-1, 18.0f, 51, 8.0f, 2.0f, 8.0f, 0.0f));
        vva vvaVar2 = new vva(activity);
        this.e = vvaVar2;
        vvaVar2.setTextSize(14);
        int i3 = cyb.Gl;
        ezb.W(vvaVar2, i3, yxbVar);
        frameLayout2.addView(vvaVar2, h3f.d(-1, 18.0f, 51, 8.0f, 20.0f, 8.0f, 0.0f));
        vva vvaVar3 = new vva(activity);
        this.f = vvaVar3;
        vvaVar3.setTextSize(14);
        ezb.W(vvaVar3, i3, yxbVar);
        vvaVar3.setAlpha(0.0f);
        frameLayout2.addView(vvaVar3, h3f.d(-1, 18.0f, 51, 8.0f, 20.0f, 8.0f, 0.0f));
        ImageView imageView2 = new ImageView(activity);
        this.s = imageView2;
        imageView2.setScaleType(ImageView.ScaleType.CENTER);
        imageView2.setImageResource(2131231506);
        ezb.s(imageView2, cyb.Fl, yxbVar, PorterDuff.Mode.MULTIPLY);
        imageView2.setBackground(cyb.c0(cyb.u0(cyb.c6, yxbVar), 1, bm.M(18.0f)));
        imageView2.setVisibility(8);
        imageView2.setOnClickListener(new pu8(this, (byte) 28));
        ((LinearLayout) this.b).addView(imageView2, h3f.t(36, 36, 21, 0, 0, 4, 0));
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
                int i = cyb.b5;
                a04 a04Var = (a04) this.w;
                rs1 rs1Var = a04Var.l1;
                paint2.setColor(cyb.u0(i, a04Var.H0));
                if (((Bitmap) this.e) == null) {
                    f = 1.0f;
                } else {
                    f = 0.85f;
                }
                paint2.setAlpha((int) (f * 255.0f));
                View[] viewPages = rs1Var.getViewPages();
                a04Var.t1 = 0.0f;
                for (View view : viewPages) {
                    if (view instanceof kz3) {
                        kz3 kz3Var = (kz3) view;
                        a04Var.t1 = (Utilities.i(1.0f - Math.abs(kz3Var.getTranslationX() / kz3Var.getMeasuredWidth()), 1.0f, 0.0f) * kz3Var.b()) + a04Var.t1;
                        if (kz3Var.getVisibility() == 0) {
                            kz3Var.c();
                        }
                    }
                }
                gn gnVar = (gn) this.n;
                if (a04Var.t1 <= 0.0f) {
                    f2 = 1.0f;
                } else {
                    f2 = 0.0f;
                }
                boolean z2 = false;
                float e = gnVar.e(false, f2);
                float paddingTop = (a04Var.t1 + rs1Var.getPaddingTop()) - bm.X1(e, bm.M(8.0f), rs1Var.getPaddingTop());
                RectF rectF2 = bm.P;
                rectF2.set(a04Var.s0, paddingTop, getWidth() - a04Var.s0, bm.M(8.0f) + getHeight());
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
                    Window window = a04Var.getWindow();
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
                    a04 a04Var = (a04) this.w;
                    if (y < a04Var.t1) {
                        a04Var.dismiss();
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
                a04 a04Var = (a04) this.w;
                if (((Bitmap) this.e) == null) {
                    yxb yxbVar = a04Var.H0;
                    if (yxbVar == null) {
                        if (!cyb.I.o()) {
                            return;
                        }
                    } else if (!yxbVar.a()) {
                        return;
                    }
                    if (a04Var.s1 != null && goa.o() > 0 && !ye6.f()) {
                        Point point = bm.q;
                        Bitmap createBitmap = Bitmap.createBitmap(point.x / 16, point.y / 16, Bitmap.Config.ARGB_8888);
                        ((tlb) a04Var.s1.b).R(16.0f, createBitmap);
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
                a04 a04Var = (a04) this.w;
                a04Var.n1 = min;
                rs1 rs1Var = a04Var.l1;
                rs1Var.setPadding(0, bm.m, 0, 0);
                rs1Var.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
                zz3 zz3Var = a04Var.m1;
                if (zz3Var != null) {
                    zz3Var.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), 0);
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

    public az3(a04 a04Var, Context context) {
        super(context);
        this.w = a04Var;
        this.b = new Paint(1);
        this.c = new Paint(3);
        this.d = new Paint(1);
        this.n = new gn(this, 0L, 250L, f73.h);
        this.r = new RectF();
    }
}
