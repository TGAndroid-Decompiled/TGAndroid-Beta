package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.os.Build;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.BubbleActivity;
public abstract class qn6 extends FrameLayout {
    public boolean E;
    public float F;
    public float G;
    public boolean H;
    public float I;
    public final ArrayList J;
    public final Rect K;
    public final int a;
    public final zcc b;
    public final hp3 c;
    public final mq6 d;
    public final ee9 e;
    public final Bitmap f;
    public final int h;
    public final boolean n;
    public final FrameLayout r;
    public final TextView s;
    public final TextView w;
    public final k08 x;
    public jqa y;

    public qn6(Context context, int i, Bitmap bitmap, Bitmap bitmap2, int i2, mq6 mq6Var) {
        super(context);
        of8 of8Var = (of8) this;
        j08 yj3Var = new yj3(of8Var, (byte) 17);
        this.J = new ArrayList();
        this.K = new Rect();
        this.a = i;
        this.n = context instanceof BubbleActivity;
        zcc zccVar = new zcc();
        this.b = zccVar;
        zccVar.a = new o8f((byte) 21);
        hp3 hp3Var = new hp3("MaskPaint", true);
        this.c = hp3Var;
        this.d = mq6Var;
        this.f = bitmap;
        this.h = i2;
        r08 r08Var = new r08(getPaintingSize(), bitmap2, i2, null);
        r08Var.G = true;
        ee9 ee9Var = new ee9(context, r08Var, bitmap, null, null);
        this.e = ee9Var;
        ee9Var.setAlpha(0.0f);
        ee9Var.setDelegate(new h44(of8Var, (byte) 17));
        ee9Var.setUndoStore(zccVar);
        ee9Var.setQueue(hp3Var);
        ee9Var.setVisibility(4);
        ee9Var.setBrush(new Object());
        ee9Var.setBrushSize(yj3Var.get());
        ee9Var.setColor(-65536);
        addView(ee9Var, rwe.e(-1, -1, 51));
        k08 k08Var = new k08(context);
        this.x = k08Var;
        k08Var.b(0.05f, 1.0f);
        k08Var.setBrushWeight(yj3Var.get());
        k08Var.setRenderView(ee9Var);
        k08Var.setValueOverride(yj3Var);
        k08Var.setTranslationX(-hl.M(18.0f));
        k08Var.setAlpha(0.0f);
        addView(k08Var, rwe.c(-1.0f, -1));
        FrameLayout frameLayout = new FrameLayout(context);
        this.r = frameLayout;
        frameLayout.setAlpha(0.0f);
        frameLayout.setVisibility(8);
        addView(frameLayout, rwe.e(-1, 44, 80));
        TextView textView = new TextView(context);
        this.s = textView;
        textView.setTextSize(1, 15.0f);
        textView.setTypeface(hl.o());
        textView.setBackground(xrb.f0(xrb.p1(0.15f, -1), 3, -1));
        textView.setPadding(hl.M(28.0f), 0, hl.M(28.0f), 0);
        textView.setText(xd6.M0(2131752562, null).toUpperCase());
        textView.setTextColor(-1);
        textView.setGravity(17);
        TextView l = tn8.l(frameLayout, textView, rwe.d(-2, 44.0f, 3, -8.0f, 0.0f, 0.0f, 0.0f), context);
        this.w = l;
        ls2.s(l, 1, 15.0f);
        int i3 = xrb.qg;
        hf0 f0 = xrb.f0(xrb.p1(0.15f, xrb.w0(null, i3, false)), 3, -1);
        rsb K = vsb.K(0.15f, i3);
        l.setBackground(f0);
        vsb.j(l, f0, null, K, null);
        l.setPadding(hl.M(28.0f), 0, hl.M(28.0f), 0);
        l.setText(xd6.M0(2131745666, null).toUpperCase());
        vsb.X(l, i3, null);
        l.setGravity(17);
        frameLayout.addView(l, rwe.d(-2, 44.0f, 5, 0.0f, 0.0f, -8.0f, 0.0f));
    }

    private jqa getPaintingSize() {
        float f;
        float f2;
        jqa jqaVar = this.y;
        if (jqaVar != null) {
            return jqaVar;
        }
        Bitmap bitmap = this.f;
        jqa jqaVar2 = new jqa(bitmap.getWidth(), bitmap.getHeight());
        jqaVar2.a = 1280.0f;
        float floor = (float) Math.floor((1280.0f * f2) / f);
        jqaVar2.b = floor;
        if (floor > 1280.0f) {
            jqaVar2.b = 1280.0f;
            jqaVar2.a = (float) Math.floor((1280.0f * f) / f2);
        }
        this.y = jqaVar2;
        return jqaVar2;
    }

    public final void a(MotionEvent motionEvent) {
        float x = motionEvent.getX();
        ee9 ee9Var = this.e;
        float translationX = ((x - ee9Var.getTranslationX()) - (getMeasuredWidth() / 2.0f)) / ee9Var.getScaleX();
        float y = ((motionEvent.getY() - ee9Var.getTranslationY()) - (getMeasuredHeight() / 2.0f)) / ee9Var.getScaleY();
        double d = translationX;
        double radians = (float) Math.toRadians(-ee9Var.getRotation());
        double d2 = y;
        float measuredWidth = (ee9Var.getMeasuredWidth() / 2.0f) + ((float) ((Math.cos(radians) * d) - (Math.sin(radians) * d2)));
        float measuredHeight = (ee9Var.getMeasuredHeight() / 2.0f) + ((float) tn8.d(radians, d2, Math.sin(radians) * d));
        MotionEvent obtain = MotionEvent.obtain(motionEvent);
        obtain.setLocation(measuredWidth, measuredHeight);
        ee9Var.e(obtain);
        obtain.recycle();
    }

    public final void b(float f, float f2, float f3, float f4, float f5, float f6) {
        float f7;
        float f8;
        float f9;
        float f10;
        this.F = f2;
        float f11 = 0.0f + f3;
        this.G = f11;
        float f12 = 1.0f;
        ee9 ee9Var = this.e;
        mq6 mq6Var = this.d;
        if (mq6Var != null) {
            float f13 = mq6Var.c * 1.0f;
            int measuredWidth = ee9Var.getMeasuredWidth();
            int measuredHeight = ee9Var.getMeasuredHeight();
            if (measuredWidth != 0 && measuredHeight != 0) {
                int i = mq6Var.k;
                if (i == 90 || i == 270) {
                    measuredHeight = measuredWidth;
                    measuredWidth = measuredHeight;
                }
                float max = Math.max(f5 / ((int) (mq6Var.e * f9)), f6 / ((int) (mq6Var.f * f10)));
                f7 = f13 * max;
                float C = irb.C(mq6Var.a, measuredWidth, f, max);
                float f14 = mq6Var.c;
                f2 += C * f14;
                f11 += mq6Var.b * measuredHeight * f * max * f14;
                f8 = mq6Var.d + i + f4;
            } else {
                return;
            }
        } else {
            f7 = this.I * 1.0f;
            f8 = f4;
        }
        float f15 = f * f7;
        if (!Float.isNaN(f15)) {
            f12 = f15;
        }
        ee9Var.setScaleX(f12);
        ee9Var.setScaleY(f12);
        ee9Var.setTranslationX(f2);
        ee9Var.setTranslationY(f11);
        ee9Var.setRotation(f8);
        ee9Var.invalidate();
        invalidate();
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        mq6 mq6Var;
        int i = 0;
        if (view == this.e && (mq6Var = this.d) != null) {
            canvas.save();
            if (!this.n) {
                i = hl.m;
            }
            int currentActionBarHeight = a.getCurrentActionBarHeight() + i;
            int measuredWidth = view.getMeasuredWidth();
            int measuredHeight = view.getMeasuredHeight();
            int i2 = mq6Var.k;
            if (i2 == 90 || i2 == 270) {
                measuredHeight = measuredWidth;
                measuredWidth = measuredHeight;
            }
            int scaleX = (int) ((view.getScaleX() * (measuredWidth * mq6Var.e)) / mq6Var.c);
            int scaleY = (int) ((view.getScaleY() * (measuredHeight * mq6Var.f)) / mq6Var.c);
            float ceil = ((float) Math.ceil((getMeasuredWidth() - scaleX) / 2.0f)) + this.F;
            float additionalBottom = (((getAdditionalBottom() + ((getMeasuredHeight() - currentActionBarHeight) - hl.M(48.0f))) - scaleY) / 2.0f) + hl.M(8.0f) + i + this.G;
            canvas.clipRect(Math.max(0.0f, ceil), Math.max(0.0f, additionalBottom), Math.min(ceil + scaleX, getMeasuredWidth()), Math.min(getMeasuredHeight(), additionalBottom + scaleY));
            i = 1;
        }
        boolean drawChild = super.drawChild(canvas, view, j);
        if (i != 0) {
            canvas.restore();
        }
        return drawChild;
    }

    public int getAdditionalBottom() {
        return 0;
    }

    public int getAdditionalTop() {
        return 0;
    }

    public Bitmap getBitmap() {
        Bitmap c = this.e.c(false, false);
        int i = this.h;
        if (i != 0) {
            int width = c.getWidth();
            int height = c.getHeight();
            if ((i / 90) % 2 != 0) {
                width = c.getHeight();
                height = c.getWidth();
            }
            Bitmap createBitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(createBitmap);
            canvas.translate(width / 2.0f, height / 2.0f);
            canvas.rotate(-i);
            RectF rectF = hl.P;
            rectF.set((-c.getWidth()) / 2.0f, (-c.getHeight()) / 2.0f, c.getWidth() / 2.0f, c.getHeight() / 2.0f);
            canvas.drawBitmap(c, (Rect) null, rectF, new Paint(3));
            c.recycle();
            return createBitmap;
        }
        return c;
    }

    public ee9 getRenderView() {
        return this.e;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        int i5 = i3 - i;
        int i6 = i4 - i2;
        if (!this.n) {
            Typeface typeface = hl.a;
        }
        ee9 ee9Var = this.e;
        int ceil = (int) Math.ceil((i5 - ee9Var.getMeasuredWidth()) / 2.0f);
        int measuredHeight = (i6 - ee9Var.getMeasuredHeight()) / 2;
        ee9Var.layout(ceil, measuredHeight, ee9Var.getMeasuredWidth() + ceil, ee9Var.getMeasuredHeight() + measuredHeight);
        FrameLayout frameLayout = this.r;
        frameLayout.layout(0, i6 - frameLayout.getMeasuredHeight(), frameLayout.getMeasuredWidth(), i6);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        float f;
        float f2;
        this.H = true;
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        setMeasuredDimension(size, size2);
        int i3 = hl.q.y;
        Bitmap bitmap = this.f;
        if (bitmap != null) {
            f2 = bitmap.getWidth();
            f = bitmap.getHeight();
        } else {
            f = size2;
            f2 = size;
        }
        float f3 = size;
        float floor = (float) Math.floor((f3 * f) / f2);
        float f4 = i3;
        if (floor > f4) {
            f3 = (float) Math.floor((f2 * f4) / f);
            floor = f4;
        }
        this.e.measure(View.MeasureSpec.makeMeasureSpec((int) f3, 1073741824), View.MeasureSpec.makeMeasureSpec((int) floor, 1073741824));
        this.I = 1.0f;
        measureChild(this.x, i, i2);
        measureChild(this.r, i, i2);
        this.H = false;
        if (Build.VERSION.SDK_INT >= 29) {
            ArrayList arrayList = this.J;
            arrayList.clear();
            Rect rect = this.K;
            arrayList.add(rect);
            int measuredHeight = (int) (getMeasuredHeight() * 0.3f);
            rect.set(0, (getMeasuredHeight() - measuredHeight) / 2, hl.M(20.0f), (getMeasuredHeight() + measuredHeight) / 2);
            setSystemGestureExclusionRects(arrayList);
        }
    }

    @Override
    public final void requestLayout() {
        if (this.H) {
            return;
        }
        super.requestLayout();
    }

    public void setEraser(boolean z) {
        ?? r2;
        if (this.E == z) {
            return;
        }
        this.E = z;
        if (z) {
            r2 = new Object();
        } else {
            r2 = new Object();
        }
        this.e.setBrush(r2);
    }
}
