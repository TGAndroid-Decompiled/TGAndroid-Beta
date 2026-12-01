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
public abstract class oo6 extends FrameLayout {
    public boolean E;
    public float F;
    public float G;
    public boolean H;
    public float I;
    public final ArrayList J;
    public final Rect K;
    public final int a;
    public final eec b;
    public final bq3 c;
    public final kr6 d;
    public final if9 e;
    public final Bitmap f;
    public final int h;
    public final boolean n;
    public final FrameLayout r;
    public final TextView s;
    public final TextView w;
    public final o18 x;
    public pra y;

    public oo6(Context context, int i, Bitmap bitmap, Bitmap bitmap2, int i2, kr6 kr6Var) {
        super(context);
        sg8 sg8Var = (sg8) this;
        n18 mi4Var = new mi4(sg8Var, (byte) 14);
        this.J = new ArrayList();
        this.K = new Rect();
        this.a = i;
        this.n = context instanceof BubbleActivity;
        eec eecVar = new eec();
        this.b = eecVar;
        eecVar.a = new q9f((byte) 21);
        bq3 bq3Var = new bq3("MaskPaint", true);
        this.c = bq3Var;
        this.d = kr6Var;
        this.f = bitmap;
        this.h = i2;
        v18 v18Var = new v18(getPaintingSize(), bitmap2, i2, null);
        v18Var.G = true;
        if9 if9Var = new if9(context, v18Var, bitmap, null, null);
        this.e = if9Var;
        if9Var.setAlpha(0.0f);
        if9Var.setDelegate(new fo3(sg8Var, (byte) 18));
        if9Var.setUndoStore(eecVar);
        if9Var.setQueue(bq3Var);
        if9Var.setVisibility(4);
        if9Var.setBrush(new Object());
        if9Var.setBrushSize(mi4Var.get());
        if9Var.setColor(-65536);
        addView(if9Var, uxe.e(-1, -1, 51));
        o18 o18Var = new o18(context);
        this.x = o18Var;
        o18Var.b(0.05f, 1.0f);
        o18Var.setBrushWeight(mi4Var.get());
        o18Var.setRenderView(if9Var);
        o18Var.setValueOverride(mi4Var);
        o18Var.setTranslationX(-gl.M(18.0f));
        o18Var.setAlpha(0.0f);
        addView(o18Var, uxe.c(-1.0f, -1));
        FrameLayout frameLayout = new FrameLayout(context);
        this.r = frameLayout;
        frameLayout.setAlpha(0.0f);
        frameLayout.setVisibility(8);
        addView(frameLayout, uxe.e(-1, 44, 80));
        TextView textView = new TextView(context);
        this.s = textView;
        textView.setTextSize(1, 15.0f);
        textView.setTypeface(gl.o());
        textView.setBackground(ctb.f0(ctb.p1(0.15f, -1), 3, -1));
        textView.setPadding(gl.M(28.0f), 0, gl.M(28.0f), 0);
        textView.setText(ve6.M0(2131752562, null).toUpperCase());
        textView.setTextColor(-1);
        textView.setGravity(17);
        TextView l = yo8.l(frameLayout, textView, uxe.d(-2, 44.0f, 3, -8.0f, 0.0f, 0.0f, 0.0f), context);
        this.w = l;
        et2.s(l, 1, 15.0f);
        int i3 = ctb.qg;
        rf0 f0 = ctb.f0(ctb.p1(0.15f, ctb.w0(null, i3, false)), 3, -1);
        wtb K = aub.K(0.15f, i3);
        l.setBackground(f0);
        aub.j(l, f0, null, K, null);
        l.setPadding(gl.M(28.0f), 0, gl.M(28.0f), 0);
        l.setText(ve6.M0(2131745666, null).toUpperCase());
        aub.X(l, i3, null);
        l.setGravity(17);
        frameLayout.addView(l, uxe.d(-2, 44.0f, 5, 0.0f, 0.0f, -8.0f, 0.0f));
    }

    private pra getPaintingSize() {
        float f;
        float f2;
        pra praVar = this.y;
        if (praVar != null) {
            return praVar;
        }
        Bitmap bitmap = this.f;
        pra praVar2 = new pra(bitmap.getWidth(), bitmap.getHeight());
        praVar2.a = 1280.0f;
        float floor = (float) Math.floor((1280.0f * f2) / f);
        praVar2.b = floor;
        if (floor > 1280.0f) {
            praVar2.b = 1280.0f;
            praVar2.a = (float) Math.floor((1280.0f * f) / f2);
        }
        this.y = praVar2;
        return praVar2;
    }

    public final void a(MotionEvent motionEvent) {
        float x = motionEvent.getX();
        if9 if9Var = this.e;
        float translationX = ((x - if9Var.getTranslationX()) - (getMeasuredWidth() / 2.0f)) / if9Var.getScaleX();
        float y = ((motionEvent.getY() - if9Var.getTranslationY()) - (getMeasuredHeight() / 2.0f)) / if9Var.getScaleY();
        double d = translationX;
        double radians = (float) Math.toRadians(-if9Var.getRotation());
        double d2 = y;
        float measuredWidth = (if9Var.getMeasuredWidth() / 2.0f) + ((float) ((Math.cos(radians) * d) - (Math.sin(radians) * d2)));
        float measuredHeight = (if9Var.getMeasuredHeight() / 2.0f) + ((float) yo8.d(radians, d2, Math.sin(radians) * d));
        MotionEvent obtain = MotionEvent.obtain(motionEvent);
        obtain.setLocation(measuredWidth, measuredHeight);
        if9Var.e(obtain);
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
        if9 if9Var = this.e;
        kr6 kr6Var = this.d;
        if (kr6Var != null) {
            float f13 = kr6Var.c * 1.0f;
            int measuredWidth = if9Var.getMeasuredWidth();
            int measuredHeight = if9Var.getMeasuredHeight();
            if (measuredWidth != 0 && measuredHeight != 0) {
                int i = kr6Var.k;
                if (i == 90 || i == 270) {
                    measuredHeight = measuredWidth;
                    measuredWidth = measuredHeight;
                }
                float max = Math.max(f5 / ((int) (kr6Var.e * f9)), f6 / ((int) (kr6Var.f * f10)));
                f7 = f13 * max;
                float C = nsb.C(kr6Var.a, measuredWidth, f, max);
                float f14 = kr6Var.c;
                f2 += C * f14;
                f11 += kr6Var.b * measuredHeight * f * max * f14;
                f8 = kr6Var.d + i + f4;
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
        if9Var.setScaleX(f12);
        if9Var.setScaleY(f12);
        if9Var.setTranslationX(f2);
        if9Var.setTranslationY(f11);
        if9Var.setRotation(f8);
        if9Var.invalidate();
        invalidate();
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        kr6 kr6Var;
        int i = 0;
        if (view == this.e && (kr6Var = this.d) != null) {
            canvas.save();
            if (!this.n) {
                i = gl.m;
            }
            int currentActionBarHeight = a.getCurrentActionBarHeight() + i;
            int measuredWidth = view.getMeasuredWidth();
            int measuredHeight = view.getMeasuredHeight();
            int i2 = kr6Var.k;
            if (i2 == 90 || i2 == 270) {
                measuredHeight = measuredWidth;
                measuredWidth = measuredHeight;
            }
            int scaleX = (int) ((view.getScaleX() * (measuredWidth * kr6Var.e)) / kr6Var.c);
            int scaleY = (int) ((view.getScaleY() * (measuredHeight * kr6Var.f)) / kr6Var.c);
            float ceil = ((float) Math.ceil((getMeasuredWidth() - scaleX) / 2.0f)) + this.F;
            float additionalBottom = (((getAdditionalBottom() + ((getMeasuredHeight() - currentActionBarHeight) - gl.M(48.0f))) - scaleY) / 2.0f) + gl.M(8.0f) + i + this.G;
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
            RectF rectF = gl.P;
            rectF.set((-c.getWidth()) / 2.0f, (-c.getHeight()) / 2.0f, c.getWidth() / 2.0f, c.getHeight() / 2.0f);
            canvas.drawBitmap(c, (Rect) null, rectF, new Paint(3));
            c.recycle();
            return createBitmap;
        }
        return c;
    }

    public if9 getRenderView() {
        return this.e;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        int i5 = i3 - i;
        int i6 = i4 - i2;
        if (!this.n) {
            Typeface typeface = gl.a;
        }
        if9 if9Var = this.e;
        int ceil = (int) Math.ceil((i5 - if9Var.getMeasuredWidth()) / 2.0f);
        int measuredHeight = (i6 - if9Var.getMeasuredHeight()) / 2;
        if9Var.layout(ceil, measuredHeight, if9Var.getMeasuredWidth() + ceil, if9Var.getMeasuredHeight() + measuredHeight);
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
        int i3 = gl.q.y;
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
            rect.set(0, (getMeasuredHeight() - measuredHeight) / 2, gl.M(20.0f), (getMeasuredHeight() + measuredHeight) / 2);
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
