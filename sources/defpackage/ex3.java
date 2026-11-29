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
public final class ex3 extends FrameLayout {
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

    public ex3(mha mhaVar, Activity activity, wqb wqbVar) {
        super(activity);
        this.w = mhaVar;
        LinearLayout linearLayout = new LinearLayout(activity);
        this.b = linearLayout;
        linearLayout.setOrientation(0);
        linearLayout.setBackground(brb.a0(brb.v0(brb.i6, wqbVar), 20, 20, 6, 6));
        s1f.b(linearLayout, 0.02f, 1.2f);
        addView(linearLayout, dve.d(-1, -1.0f, 119, 4.0f, 4.0f, 4.0f, 4.0f));
        ImageView imageView = new ImageView(activity);
        this.c = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        asb.s(imageView, brb.lf, wqbVar, PorterDuff.Mode.MULTIPLY);
        linearLayout.addView(imageView, dve.r(40, 38, 51));
        FrameLayout frameLayout = new FrameLayout(activity);
        this.h = frameLayout;
        linearLayout.addView(frameLayout, dve.t(-2, -1, 115, 6, 0, 0, 0));
        this.n = new df0[3];
        for (int i = 2; i >= 0; i--) {
            ((df0[]) this.n)[i] = new df0(activity);
            ((df0[]) this.n)[i].setRoundRadius(hm.L(6.0f));
            ((df0[]) this.n)[i].setVisibility(8);
            int i2 = 32 - (i << 2);
            ((FrameLayout) this.h).addView(((df0[]) this.n)[i], dve.d(i2, i2, 19, i * 12, 0.0f, 0.0f, 0.0f));
        }
        df0 df0Var = new df0(activity);
        this.r = df0Var;
        df0Var.setRoundRadius(hm.L(4.0f));
        df0Var.setVisibility(8);
        ((LinearLayout) this.b).addView(df0Var, dve.t(34, 34, 19, 6, 0, 0, 0));
        FrameLayout frameLayout2 = new FrameLayout(activity);
        ((LinearLayout) this.b).addView(frameLayout2, dve.p(0, -1, 1.0f, 119));
        yoa yoaVar = new yoa(activity);
        this.d = yoaVar;
        yoaVar.setTextSize(14);
        yoaVar.setTypeface(hm.o());
        asb.W(yoaVar, brb.nf, wqbVar);
        frameLayout2.addView(yoaVar, dve.d(-1, 18.0f, 51, 8.0f, 2.0f, 8.0f, 0.0f));
        yoa yoaVar2 = new yoa(activity);
        this.e = yoaVar2;
        yoaVar2.setTextSize(14);
        int i3 = brb.Ol;
        asb.W(yoaVar2, i3, wqbVar);
        frameLayout2.addView(yoaVar2, dve.d(-1, 18.0f, 51, 8.0f, 20.0f, 8.0f, 0.0f));
        yoa yoaVar3 = new yoa(activity);
        this.f = yoaVar3;
        yoaVar3.setTextSize(14);
        asb.W(yoaVar3, i3, wqbVar);
        yoaVar3.setAlpha(0.0f);
        frameLayout2.addView(yoaVar3, dve.d(-1, 18.0f, 51, 8.0f, 20.0f, 8.0f, 0.0f));
        ImageView imageView2 = new ImageView(activity);
        this.s = imageView2;
        imageView2.setScaleType(ImageView.ScaleType.CENTER);
        imageView2.setImageResource(2131231504);
        asb.s(imageView2, brb.Nl, wqbVar, PorterDuff.Mode.MULTIPLY);
        imageView2.setBackground(brb.f0(brb.v0(brb.i6, wqbVar), 1, hm.L(18.0f)));
        imageView2.setVisibility(8);
        imageView2.setOnClickListener(new uo8(this, (byte) 27));
        ((LinearLayout) this.b).addView(imageView2, dve.t(36, 36, 21, 0, 0, 4, 0));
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
                int i = brb.h5;
                fy3 fy3Var = (fy3) this.w;
                is1 is1Var = fy3Var.p1;
                paint2.setColor(brb.v0(i, fy3Var.J0));
                if (((Bitmap) this.e) == null) {
                    f = 1.0f;
                } else {
                    f = 0.85f;
                }
                paint2.setAlpha((int) (f * 255.0f));
                View[] viewPages = is1Var.getViewPages();
                fy3Var.x1 = 0.0f;
                for (View view : viewPages) {
                    if (view instanceof px3) {
                        px3 px3Var = (px3) view;
                        fy3Var.x1 = (Utilities.i(1.0f - Math.abs(px3Var.getTranslationX() / px3Var.getMeasuredWidth()), 1.0f, 0.0f) * px3Var.b()) + fy3Var.x1;
                        if (px3Var.getVisibility() == 0) {
                            px3Var.c();
                        }
                    }
                }
                mn mnVar = (mn) this.n;
                if (fy3Var.x1 <= 0.0f) {
                    f2 = 1.0f;
                } else {
                    f2 = 0.0f;
                }
                boolean z2 = false;
                float e = mnVar.e(false, f2);
                float paddingTop = (fy3Var.x1 + is1Var.getPaddingTop()) - hm.U1(e, hm.L(8.0f), is1Var.getPaddingTop());
                RectF rectF2 = hm.P;
                rectF2.set(fy3Var.u0, paddingTop, getWidth() - fy3Var.u0, hm.L(8.0f) + getHeight());
                if (((Bitmap) this.e) != null) {
                    ((Matrix) this.h).reset();
                    ((Matrix) this.h).postScale(16.0f, 16.0f);
                    ((Matrix) this.h).postTranslate(0.0f, -getY());
                    ((BitmapShader) this.f).setLocalMatrix((Matrix) this.h);
                    canvas.drawRoundRect(rectF2, hm.L(14.0f), hm.L(14.0f), (Paint) this.c);
                }
                if (rectF2.top < hm.m) {
                    z = true;
                } else {
                    z = false;
                }
                Boolean bool = (Boolean) this.s;
                if (bool == null || bool.booleanValue() != z) {
                    this.s = Boolean.valueOf(z);
                    Window window = fy3Var.getWindow();
                    if (z && hm.B(paint2.getColor()) >= 0.721f) {
                        z2 = true;
                    }
                    hm.n3(window, z2);
                }
                float f3 = 1.0f - e;
                canvas.drawRoundRect(rectF2, hm.L(14.0f) * f3, hm.L(14.0f) * f3, paint2);
                rectF.set((getWidth() - hm.L(36.0f)) / 2.0f, hm.L(9.66f) + paddingTop, (hm.L(36.0f) + getWidth()) / 2.0f, paddingTop + hm.L(13.66f));
                paint.setColor(1367573379);
                paint.setAlpha((int) (f3 * 81.0f));
                canvas.drawRoundRect(rectF, hm.L(4.0f), hm.L(4.0f), paint);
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
                    fy3 fy3Var = (fy3) this.w;
                    if (y < fy3Var.x1) {
                        fy3Var.dismiss();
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
                fy3 fy3Var = (fy3) this.w;
                if (((Bitmap) this.e) == null) {
                    wqb wqbVar = fy3Var.J0;
                    if (wqbVar == null) {
                        if (!brb.I.o()) {
                            return;
                        }
                    } else if (!wqbVar.a()) {
                        return;
                    }
                    if (fy3Var.w1 != null && rha.o() > 0 && !ga6.f()) {
                        Point point = hm.q;
                        Bitmap createBitmap = Bitmap.createBitmap(point.x / 16, point.y / 16, Bitmap.Config.ARGB_8888);
                        ((reb) fy3Var.w1.b).X(16.0f, createBitmap);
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
                float min = Math.min(size2 * 0.45f, (hm.L(350.0f) / 0.55f) * 0.45f);
                fy3 fy3Var = (fy3) this.w;
                fy3Var.r1 = min;
                is1 is1Var = fy3Var.p1;
                is1Var.setPadding(0, hm.m, 0, 0);
                is1Var.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
                ey3 ey3Var = fy3Var.q1;
                if (ey3Var != null) {
                    ey3Var.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), 0);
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

    public ex3(fy3 fy3Var, Context context) {
        super(context);
        this.w = fy3Var;
        this.b = new Paint(1);
        this.c = new Paint(3);
        this.d = new Paint(1);
        this.n = new mn(this, 0L, 250L, r53.h);
        this.r = new RectF();
    }
}
