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
public abstract class bs6 extends FrameLayout {
    public boolean E;
    public float F;
    public float G;
    public boolean H;
    public float I;
    public final ArrayList J;
    public final Rect K;
    public final int a;
    public final ijc b;
    public final ur3 c;
    public final lu6 d;
    public final pj9 e;
    public final Bitmap f;
    public final int h;
    public final boolean n;
    public final FrameLayout r;
    public final TextView s;
    public final TextView w;
    public final v58 x;
    public iwa y;

    public bs6(Context context, int i, Bitmap bitmap, Bitmap bitmap2, int i2, lu6 lu6Var) {
        super(context);
        yk8 yk8Var = (yk8) this;
        u58 yl4Var = new yl4(yk8Var, (byte) 15);
        this.J = new ArrayList();
        this.K = new Rect();
        this.a = i;
        this.n = context instanceof BubbleActivity;
        ijc ijcVar = new ijc();
        this.b = ijcVar;
        ijcVar.a = new aff((byte) 21);
        ur3 ur3Var = new ur3("MaskPaint", true);
        this.c = ur3Var;
        this.d = lu6Var;
        this.f = bitmap;
        this.h = i2;
        c68 c68Var = new c68(getPaintingSize(), bitmap2, i2, null);
        c68Var.G = true;
        pj9 pj9Var = new pj9(context, c68Var, bitmap, null, null);
        this.e = pj9Var;
        pj9Var.setAlpha(0.0f);
        pj9Var.setDelegate(new w64(yk8Var));
        pj9Var.setUndoStore(ijcVar);
        pj9Var.setQueue(ur3Var);
        pj9Var.setVisibility(4);
        pj9Var.setBrush(new Object());
        pj9Var.setBrushSize(yl4Var.get());
        pj9Var.setColor(-65536);
        addView(pj9Var, j3f.e(-1, -1, 51));
        v58 v58Var = new v58(context);
        this.x = v58Var;
        v58Var.b(0.05f, 1.0f);
        v58Var.setBrushWeight(yl4Var.get());
        v58Var.setRenderView(pj9Var);
        v58Var.setValueOverride(yl4Var);
        v58Var.setTranslationX(-bm.M(18.0f));
        v58Var.setAlpha(0.0f);
        addView(v58Var, j3f.c(-1.0f, -1));
        FrameLayout frameLayout = new FrameLayout(context);
        this.r = frameLayout;
        frameLayout.setAlpha(0.0f);
        frameLayout.setVisibility(8);
        addView(frameLayout, j3f.e(-1, 44, 80));
        TextView textView = new TextView(context);
        this.s = textView;
        textView.setTextSize(1, 15.0f);
        textView.setTypeface(bm.o());
        textView.setBackground(eyb.c0(eyb.p1(0.15f, -1), 3, -1));
        textView.setPadding(bm.M(28.0f), 0, bm.M(28.0f), 0);
        textView.setText(ii6.M0(2131752564, null).toUpperCase());
        textView.setTextColor(-1);
        textView.setGravity(17);
        TextView l = dt8.l(frameLayout, textView, j3f.d(-2, 44.0f, 3, -8.0f, 0.0f, 0.0f, 0.0f), context);
        this.w = l;
        zu2.r(l, 1, 15.0f);
        int i3 = eyb.ig;
        xv9 c0 = eyb.c0(eyb.p1(0.15f, eyb.v0(null, i3, false)), 3, -1);
        czb K = gzb.K(0.15f, i3);
        l.setBackground(c0);
        gzb.j(l, c0, null, K, null);
        l.setPadding(bm.M(28.0f), 0, bm.M(28.0f), 0);
        l.setText(ii6.M0(2131745586, null).toUpperCase());
        gzb.X(l, i3, null);
        l.setGravity(17);
        frameLayout.addView(l, j3f.d(-2, 44.0f, 5, 0.0f, 0.0f, -8.0f, 0.0f));
    }

    private iwa getPaintingSize() {
        float f;
        float f2;
        iwa iwaVar = this.y;
        if (iwaVar != null) {
            return iwaVar;
        }
        Bitmap bitmap = this.f;
        iwa iwaVar2 = new iwa(bitmap.getWidth(), bitmap.getHeight());
        iwaVar2.a = 1280.0f;
        float floor = (float) Math.floor((1280.0f * f2) / f);
        iwaVar2.b = floor;
        if (floor > 1280.0f) {
            iwaVar2.b = 1280.0f;
            iwaVar2.a = (float) Math.floor((1280.0f * f) / f2);
        }
        this.y = iwaVar2;
        return iwaVar2;
    }

    public final void a(MotionEvent motionEvent) {
        float x = motionEvent.getX();
        pj9 pj9Var = this.e;
        float translationX = ((x - pj9Var.getTranslationX()) - (getMeasuredWidth() / 2.0f)) / pj9Var.getScaleX();
        float y = ((motionEvent.getY() - pj9Var.getTranslationY()) - (getMeasuredHeight() / 2.0f)) / pj9Var.getScaleY();
        double d = translationX;
        double radians = (float) Math.toRadians(-pj9Var.getRotation());
        double d2 = y;
        float measuredWidth = (pj9Var.getMeasuredWidth() / 2.0f) + ((float) ((Math.cos(radians) * d) - (Math.sin(radians) * d2)));
        float measuredHeight = (pj9Var.getMeasuredHeight() / 2.0f) + ((float) dt8.d(radians, d2, Math.sin(radians) * d));
        MotionEvent obtain = MotionEvent.obtain(motionEvent);
        obtain.setLocation(measuredWidth, measuredHeight);
        pj9Var.e(obtain);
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
        pj9 pj9Var = this.e;
        lu6 lu6Var = this.d;
        if (lu6Var != null) {
            float f13 = lu6Var.c * 1.0f;
            int measuredWidth = pj9Var.getMeasuredWidth();
            int measuredHeight = pj9Var.getMeasuredHeight();
            if (measuredWidth != 0 && measuredHeight != 0) {
                int i = lu6Var.k;
                if (i == 90 || i == 270) {
                    measuredHeight = measuredWidth;
                    measuredWidth = measuredHeight;
                }
                float max = Math.max(f5 / ((int) (lu6Var.e * f9)), f6 / ((int) (lu6Var.f * f10)));
                f7 = f13 * max;
                float B = l4c.B(lu6Var.a, measuredWidth, f, max);
                float f14 = lu6Var.c;
                f2 += B * f14;
                f11 += lu6Var.b * measuredHeight * f * max * f14;
                f8 = lu6Var.d + i + f4;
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
        pj9Var.setScaleX(f12);
        pj9Var.setScaleY(f12);
        pj9Var.setTranslationX(f2);
        pj9Var.setTranslationY(f11);
        pj9Var.setRotation(f8);
        pj9Var.invalidate();
        invalidate();
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        lu6 lu6Var;
        int i = 0;
        if (view == this.e && (lu6Var = this.d) != null) {
            canvas.save();
            if (!this.n) {
                i = bm.m;
            }
            int currentActionBarHeight = a.getCurrentActionBarHeight() + i;
            int measuredWidth = view.getMeasuredWidth();
            int measuredHeight = view.getMeasuredHeight();
            int i2 = lu6Var.k;
            if (i2 == 90 || i2 == 270) {
                measuredHeight = measuredWidth;
                measuredWidth = measuredHeight;
            }
            int scaleX = (int) ((view.getScaleX() * (measuredWidth * lu6Var.e)) / lu6Var.c);
            int scaleY = (int) ((view.getScaleY() * (measuredHeight * lu6Var.f)) / lu6Var.c);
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

    public pj9 getRenderView() {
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
        pj9 pj9Var = this.e;
        int ceil = (int) Math.ceil((i5 - pj9Var.getMeasuredWidth()) / 2.0f);
        int measuredHeight = (i6 - pj9Var.getMeasuredHeight()) / 2;
        pj9Var.layout(ceil, measuredHeight, pj9Var.getMeasuredWidth() + ceil, pj9Var.getMeasuredHeight() + measuredHeight);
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
