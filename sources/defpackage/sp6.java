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
public abstract class sp6 extends FrameLayout {
    public boolean E;
    public float F;
    public float G;
    public boolean H;
    public float I;
    public final ArrayList J;
    public final Rect K;
    public final int a;
    public final qgc b;
    public final wq3 c;
    public final os6 d;
    public final eh9 e;
    public final Bitmap f;
    public final int h;
    public final boolean n;
    public final FrameLayout r;
    public final TextView s;
    public final TextView w;
    public final m38 x;
    public sta y;

    public sp6(Context context, int i, Bitmap bitmap, Bitmap bitmap2, int i2, os6 os6Var) {
        super(context);
        qi8 qi8Var = (qi8) this;
        l38 qj4Var = new qj4(qi8Var, (byte) 14);
        this.J = new ArrayList();
        this.K = new Rect();
        this.a = i;
        this.n = context instanceof BubbleActivity;
        qgc qgcVar = new qgc();
        this.b = qgcVar;
        qgcVar.a = new fcf((byte) 21);
        wq3 wq3Var = new wq3("MaskPaint", true);
        this.c = wq3Var;
        this.d = os6Var;
        this.f = bitmap;
        this.h = i2;
        u38 u38Var = new u38(getPaintingSize(), bitmap2, i2, null);
        u38Var.G = true;
        eh9 eh9Var = new eh9(context, u38Var, bitmap, null, null);
        this.e = eh9Var;
        eh9Var.setAlpha(0.0f);
        eh9Var.setDelegate(new ap3(qi8Var));
        eh9Var.setUndoStore(qgcVar);
        eh9Var.setQueue(wq3Var);
        eh9Var.setVisibility(4);
        eh9Var.setBrush(new Object());
        eh9Var.setBrushSize(qj4Var.get());
        eh9Var.setColor(-65536);
        addView(eh9Var, j0f.e(-1, -1, 51));
        m38 m38Var = new m38(context);
        this.x = m38Var;
        m38Var.b(0.05f, 1.0f);
        m38Var.setBrushWeight(qj4Var.get());
        m38Var.setRenderView(eh9Var);
        m38Var.setValueOverride(qj4Var);
        m38Var.setTranslationX(-pl.M(18.0f));
        m38Var.setAlpha(0.0f);
        addView(m38Var, j0f.c(-1.0f, -1));
        FrameLayout frameLayout = new FrameLayout(context);
        this.r = frameLayout;
        frameLayout.setAlpha(0.0f);
        frameLayout.setVisibility(8);
        addView(frameLayout, j0f.e(-1, 44, 80));
        TextView textView = new TextView(context);
        this.s = textView;
        textView.setTextSize(1, 15.0f);
        textView.setTypeface(pl.o());
        textView.setBackground(lvb.f0(lvb.p1(0.15f, -1), 3, -1));
        textView.setPadding(pl.M(28.0f), 0, pl.M(28.0f), 0);
        textView.setText(ag6.M0(2131752562, null).toUpperCase());
        textView.setTextColor(-1);
        textView.setGravity(17);
        TextView l = xq8.l(frameLayout, textView, j0f.d(-2, 44.0f, 3, -8.0f, 0.0f, 0.0f, 0.0f), context);
        this.w = l;
        zt2.s(l, 1, 15.0f);
        int i3 = lvb.qg;
        fg0 f0 = lvb.f0(lvb.p1(0.15f, lvb.w0(null, i3, false)), 3, -1);
        fwb K = jwb.K(0.15f, i3);
        l.setBackground(f0);
        jwb.j(l, f0, null, K, null);
        l.setPadding(pl.M(28.0f), 0, pl.M(28.0f), 0);
        l.setText(ag6.M0(2131745618, null).toUpperCase());
        jwb.X(l, i3, null);
        l.setGravity(17);
        frameLayout.addView(l, j0f.d(-2, 44.0f, 5, 0.0f, 0.0f, -8.0f, 0.0f));
    }

    private sta getPaintingSize() {
        float f;
        float f2;
        sta staVar = this.y;
        if (staVar != null) {
            return staVar;
        }
        Bitmap bitmap = this.f;
        sta staVar2 = new sta(bitmap.getWidth(), bitmap.getHeight());
        staVar2.a = 1280.0f;
        float floor = (float) Math.floor((1280.0f * f2) / f);
        staVar2.b = floor;
        if (floor > 1280.0f) {
            staVar2.b = 1280.0f;
            staVar2.a = (float) Math.floor((1280.0f * f) / f2);
        }
        this.y = staVar2;
        return staVar2;
    }

    public final void a(MotionEvent motionEvent) {
        float x = motionEvent.getX();
        eh9 eh9Var = this.e;
        float translationX = ((x - eh9Var.getTranslationX()) - (getMeasuredWidth() / 2.0f)) / eh9Var.getScaleX();
        float y = ((motionEvent.getY() - eh9Var.getTranslationY()) - (getMeasuredHeight() / 2.0f)) / eh9Var.getScaleY();
        double d = translationX;
        double radians = (float) Math.toRadians(-eh9Var.getRotation());
        double d2 = y;
        float measuredWidth = (eh9Var.getMeasuredWidth() / 2.0f) + ((float) ((Math.cos(radians) * d) - (Math.sin(radians) * d2)));
        float measuredHeight = (eh9Var.getMeasuredHeight() / 2.0f) + ((float) xq8.d(radians, d2, Math.sin(radians) * d));
        MotionEvent obtain = MotionEvent.obtain(motionEvent);
        obtain.setLocation(measuredWidth, measuredHeight);
        eh9Var.e(obtain);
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
        eh9 eh9Var = this.e;
        os6 os6Var = this.d;
        if (os6Var != null) {
            float f13 = os6Var.c * 1.0f;
            int measuredWidth = eh9Var.getMeasuredWidth();
            int measuredHeight = eh9Var.getMeasuredHeight();
            if (measuredWidth != 0 && measuredHeight != 0) {
                int i = os6Var.k;
                if (i == 90 || i == 270) {
                    measuredHeight = measuredWidth;
                    measuredWidth = measuredHeight;
                }
                float max = Math.max(f5 / ((int) (os6Var.e * f9)), f6 / ((int) (os6Var.f * f10)));
                f7 = f13 * max;
                float C = wub.C(os6Var.a, measuredWidth, f, max);
                float f14 = os6Var.c;
                f2 += C * f14;
                f11 += os6Var.b * measuredHeight * f * max * f14;
                f8 = os6Var.d + i + f4;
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
        eh9Var.setScaleX(f12);
        eh9Var.setScaleY(f12);
        eh9Var.setTranslationX(f2);
        eh9Var.setTranslationY(f11);
        eh9Var.setRotation(f8);
        eh9Var.invalidate();
        invalidate();
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        os6 os6Var;
        int i = 0;
        if (view == this.e && (os6Var = this.d) != null) {
            canvas.save();
            if (!this.n) {
                i = pl.m;
            }
            int currentActionBarHeight = a.getCurrentActionBarHeight() + i;
            int measuredWidth = view.getMeasuredWidth();
            int measuredHeight = view.getMeasuredHeight();
            int i2 = os6Var.k;
            if (i2 == 90 || i2 == 270) {
                measuredHeight = measuredWidth;
                measuredWidth = measuredHeight;
            }
            int scaleX = (int) ((view.getScaleX() * (measuredWidth * os6Var.e)) / os6Var.c);
            int scaleY = (int) ((view.getScaleY() * (measuredHeight * os6Var.f)) / os6Var.c);
            float ceil = ((float) Math.ceil((getMeasuredWidth() - scaleX) / 2.0f)) + this.F;
            float additionalBottom = (((getAdditionalBottom() + ((getMeasuredHeight() - currentActionBarHeight) - pl.M(48.0f))) - scaleY) / 2.0f) + pl.M(8.0f) + i + this.G;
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
            RectF rectF = pl.P;
            rectF.set((-c.getWidth()) / 2.0f, (-c.getHeight()) / 2.0f, c.getWidth() / 2.0f, c.getHeight() / 2.0f);
            canvas.drawBitmap(c, (Rect) null, rectF, new Paint(3));
            c.recycle();
            return createBitmap;
        }
        return c;
    }

    public eh9 getRenderView() {
        return this.e;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        int i5 = i3 - i;
        int i6 = i4 - i2;
        if (!this.n) {
            Typeface typeface = pl.a;
        }
        eh9 eh9Var = this.e;
        int ceil = (int) Math.ceil((i5 - eh9Var.getMeasuredWidth()) / 2.0f);
        int measuredHeight = (i6 - eh9Var.getMeasuredHeight()) / 2;
        eh9Var.layout(ceil, measuredHeight, eh9Var.getMeasuredWidth() + ceil, eh9Var.getMeasuredHeight() + measuredHeight);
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
        int i3 = pl.q.y;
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
            rect.set(0, (getMeasuredHeight() - measuredHeight) / 2, pl.M(20.0f), (getMeasuredHeight() + measuredHeight) / 2);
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
