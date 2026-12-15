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
public abstract class as6 extends FrameLayout {
    public boolean E;
    public float F;
    public float G;
    public boolean H;
    public float I;
    public final ArrayList J;
    public final Rect K;
    public final int a;
    public final gjc b;
    public final tr3 c;
    public final ku6 d;
    public final oj9 e;
    public final Bitmap f;
    public final int h;
    public final boolean n;
    public final FrameLayout r;
    public final TextView s;
    public final TextView w;
    public final u58 x;
    public hwa y;

    public as6(Context context, int i, Bitmap bitmap, Bitmap bitmap2, int i2, ku6 ku6Var) {
        super(context);
        xk8 xk8Var = (xk8) this;
        t58 xl4Var = new xl4(xk8Var, (byte) 15);
        this.J = new ArrayList();
        this.K = new Rect();
        this.a = i;
        this.n = context instanceof BubbleActivity;
        gjc gjcVar = new gjc();
        this.b = gjcVar;
        gjcVar.a = new yef((byte) 21);
        tr3 tr3Var = new tr3("MaskPaint", true);
        this.c = tr3Var;
        this.d = ku6Var;
        this.f = bitmap;
        this.h = i2;
        b68 b68Var = new b68(getPaintingSize(), bitmap2, i2, null);
        b68Var.G = true;
        oj9 oj9Var = new oj9(context, b68Var, bitmap, null, null);
        this.e = oj9Var;
        oj9Var.setAlpha(0.0f);
        oj9Var.setDelegate(new v64(xk8Var));
        oj9Var.setUndoStore(gjcVar);
        oj9Var.setQueue(tr3Var);
        oj9Var.setVisibility(4);
        oj9Var.setBrush(new Object());
        oj9Var.setBrushSize(xl4Var.get());
        oj9Var.setColor(-65536);
        addView(oj9Var, h3f.e(-1, -1, 51));
        u58 u58Var = new u58(context);
        this.x = u58Var;
        u58Var.b(0.05f, 1.0f);
        u58Var.setBrushWeight(xl4Var.get());
        u58Var.setRenderView(oj9Var);
        u58Var.setValueOverride(xl4Var);
        u58Var.setTranslationX(-bm.M(18.0f));
        u58Var.setAlpha(0.0f);
        addView(u58Var, h3f.c(-1.0f, -1));
        FrameLayout frameLayout = new FrameLayout(context);
        this.r = frameLayout;
        frameLayout.setAlpha(0.0f);
        frameLayout.setVisibility(8);
        addView(frameLayout, h3f.e(-1, 44, 80));
        TextView textView = new TextView(context);
        this.s = textView;
        textView.setTextSize(1, 15.0f);
        textView.setTypeface(bm.o());
        textView.setBackground(cyb.c0(cyb.p1(0.15f, -1), 3, -1));
        textView.setPadding(bm.M(28.0f), 0, bm.M(28.0f), 0);
        textView.setText(hi6.M0(2131752564, null).toUpperCase());
        textView.setTextColor(-1);
        textView.setGravity(17);
        TextView l = ct8.l(frameLayout, textView, h3f.d(-2, 44.0f, 3, -8.0f, 0.0f, 0.0f, 0.0f), context);
        this.w = l;
        zu2.r(l, 1, 15.0f);
        int i3 = cyb.ig;
        wv9 c0 = cyb.c0(cyb.p1(0.15f, cyb.v0(null, i3, false)), 3, -1);
        azb K = ezb.K(0.15f, i3);
        l.setBackground(c0);
        ezb.j(l, c0, null, K, null);
        l.setPadding(bm.M(28.0f), 0, bm.M(28.0f), 0);
        l.setText(hi6.M0(2131745586, null).toUpperCase());
        ezb.X(l, i3, null);
        l.setGravity(17);
        frameLayout.addView(l, h3f.d(-2, 44.0f, 5, 0.0f, 0.0f, -8.0f, 0.0f));
    }

    private hwa getPaintingSize() {
        float f;
        float f2;
        hwa hwaVar = this.y;
        if (hwaVar != null) {
            return hwaVar;
        }
        Bitmap bitmap = this.f;
        hwa hwaVar2 = new hwa(bitmap.getWidth(), bitmap.getHeight());
        hwaVar2.a = 1280.0f;
        float floor = (float) Math.floor((1280.0f * f2) / f);
        hwaVar2.b = floor;
        if (floor > 1280.0f) {
            hwaVar2.b = 1280.0f;
            hwaVar2.a = (float) Math.floor((1280.0f * f) / f2);
        }
        this.y = hwaVar2;
        return hwaVar2;
    }

    public final void a(MotionEvent motionEvent) {
        float x = motionEvent.getX();
        oj9 oj9Var = this.e;
        float translationX = ((x - oj9Var.getTranslationX()) - (getMeasuredWidth() / 2.0f)) / oj9Var.getScaleX();
        float y = ((motionEvent.getY() - oj9Var.getTranslationY()) - (getMeasuredHeight() / 2.0f)) / oj9Var.getScaleY();
        double d = translationX;
        double radians = (float) Math.toRadians(-oj9Var.getRotation());
        double d2 = y;
        float measuredWidth = (oj9Var.getMeasuredWidth() / 2.0f) + ((float) ((Math.cos(radians) * d) - (Math.sin(radians) * d2)));
        float measuredHeight = (oj9Var.getMeasuredHeight() / 2.0f) + ((float) ct8.d(radians, d2, Math.sin(radians) * d));
        MotionEvent obtain = MotionEvent.obtain(motionEvent);
        obtain.setLocation(measuredWidth, measuredHeight);
        oj9Var.e(obtain);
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
        oj9 oj9Var = this.e;
        ku6 ku6Var = this.d;
        if (ku6Var != null) {
            float f13 = ku6Var.c * 1.0f;
            int measuredWidth = oj9Var.getMeasuredWidth();
            int measuredHeight = oj9Var.getMeasuredHeight();
            if (measuredWidth != 0 && measuredHeight != 0) {
                int i = ku6Var.k;
                if (i == 90 || i == 270) {
                    measuredHeight = measuredWidth;
                    measuredWidth = measuredHeight;
                }
                float max = Math.max(f5 / ((int) (ku6Var.e * f9)), f6 / ((int) (ku6Var.f * f10)));
                f7 = f13 * max;
                float B = j4c.B(ku6Var.a, measuredWidth, f, max);
                float f14 = ku6Var.c;
                f2 += B * f14;
                f11 += ku6Var.b * measuredHeight * f * max * f14;
                f8 = ku6Var.d + i + f4;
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
        oj9Var.setScaleX(f12);
        oj9Var.setScaleY(f12);
        oj9Var.setTranslationX(f2);
        oj9Var.setTranslationY(f11);
        oj9Var.setRotation(f8);
        oj9Var.invalidate();
        invalidate();
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        ku6 ku6Var;
        int i = 0;
        if (view == this.e && (ku6Var = this.d) != null) {
            canvas.save();
            if (!this.n) {
                i = bm.m;
            }
            int currentActionBarHeight = a.getCurrentActionBarHeight() + i;
            int measuredWidth = view.getMeasuredWidth();
            int measuredHeight = view.getMeasuredHeight();
            int i2 = ku6Var.k;
            if (i2 == 90 || i2 == 270) {
                measuredHeight = measuredWidth;
                measuredWidth = measuredHeight;
            }
            int scaleX = (int) ((view.getScaleX() * (measuredWidth * ku6Var.e)) / ku6Var.c);
            int scaleY = (int) ((view.getScaleY() * (measuredHeight * ku6Var.f)) / ku6Var.c);
            float ceil = ((float) Math.ceil((getMeasuredWidth() - scaleX) / 2.0f)) + this.F;
            float additionalBottom = (((getAdditionalBottom() + ((getMeasuredHeight() - currentActionBarHeight) - bm.M(48.0f))) - scaleY) / 2.0f) + bm.M(8.0f) + i + this.G;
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
            RectF rectF = bm.P;
            rectF.set((-c.getWidth()) / 2.0f, (-c.getHeight()) / 2.0f, c.getWidth() / 2.0f, c.getHeight() / 2.0f);
            canvas.drawBitmap(c, (Rect) null, rectF, new Paint(3));
            c.recycle();
            return createBitmap;
        }
        return c;
    }

    public oj9 getRenderView() {
        return this.e;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        int i5 = i3 - i;
        int i6 = i4 - i2;
        if (!this.n) {
            Typeface typeface = bm.a;
        }
        oj9 oj9Var = this.e;
        int ceil = (int) Math.ceil((i5 - oj9Var.getMeasuredWidth()) / 2.0f);
        int measuredHeight = (i6 - oj9Var.getMeasuredHeight()) / 2;
        oj9Var.layout(ceil, measuredHeight, oj9Var.getMeasuredWidth() + ceil, oj9Var.getMeasuredHeight() + measuredHeight);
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
        int i3 = bm.q.y;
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
            rect.set(0, (getMeasuredHeight() - measuredHeight) / 2, bm.M(20.0f), (getMeasuredHeight() + measuredHeight) / 2);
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
