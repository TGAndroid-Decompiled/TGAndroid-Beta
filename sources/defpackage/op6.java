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
public abstract class op6 extends FrameLayout {
    public boolean H;
    public float I;
    public float J;
    public boolean K;
    public float L;
    public final ArrayList M;
    public final Rect N;
    public final int a;
    public final zff b;
    public final uq3 c;
    public final wr6 d;
    public final cf9 e;
    public final Bitmap f;
    public final int h;
    public final boolean n;
    public final FrameLayout r;
    public final TextView s;
    public final TextView w;
    public final j38 x;
    public xpa y;

    public op6(Context context, int i, Bitmap bitmap, Bitmap bitmap2, int i2, wr6 wr6Var) {
        super(context);
        nh8 nh8Var = (nh8) this;
        i38 bn3Var = new bn3(nh8Var, (byte) 19);
        this.M = new ArrayList();
        this.N = new Rect();
        this.a = i;
        this.n = context instanceof BubbleActivity;
        zff zffVar = new zff();
        this.b = zffVar;
        zffVar.a = new jri((byte) 22);
        uq3 uq3Var = new uq3("MaskPaint", true);
        this.c = uq3Var;
        this.d = wr6Var;
        this.f = bitmap;
        this.h = i2;
        q38 q38Var = new q38(getPaintingSize(), bitmap2, i2, null);
        q38Var.G = true;
        cf9 cf9Var = new cf9(context, q38Var, bitmap, null, null);
        this.e = cf9Var;
        cf9Var.setAlpha(0.0f);
        cf9Var.setDelegate(new lh3(nh8Var, (byte) 21));
        cf9Var.setUndoStore(zffVar);
        cf9Var.setQueue(uq3Var);
        cf9Var.setVisibility(4);
        cf9Var.setBrush(new Object());
        cf9Var.setBrushSize(bn3Var.get());
        cf9Var.setColor(-65536);
        addView(cf9Var, g2i.e(-1, -1, 51));
        j38 j38Var = new j38(context);
        this.x = j38Var;
        j38Var.b(0.05f, 1.0f);
        j38Var.setBrushWeight(bn3Var.get());
        j38Var.setRenderView(cf9Var);
        j38Var.setValueOverride(bn3Var);
        j38Var.setTranslationX(-pm.M(18.0f));
        j38Var.setAlpha(0.0f);
        addView(j38Var, g2i.c(-1.0f, -1));
        FrameLayout frameLayout = new FrameLayout(context);
        this.r = frameLayout;
        frameLayout.setAlpha(0.0f);
        frameLayout.setVisibility(8);
        addView(frameLayout, g2i.e(-1, 44, 80));
        TextView textView = new TextView(context);
        this.s = textView;
        textView.setTextSize(1, 15.0f);
        textView.setTypeface(pm.o());
        textView.setBackground(ave.d0(ave.q1(0.15f, -1), 3, -1));
        textView.setPadding(pm.M(28.0f), 0, pm.M(28.0f), 0);
        textView.setText(rf6.M0(2131752532, null).toUpperCase());
        textView.setTextColor(-1);
        textView.setGravity(17);
        TextView m = qp8.m(frameLayout, textView, g2i.d(-2, 44.0f, 3, -8.0f, 0.0f, 0.0f, 0.0f), context);
        this.w = m;
        os2.t(m, 1, 15.0f);
        int i3 = ave.ig;
        rq9 d0 = ave.d0(ave.q1(0.15f, ave.v0(null, i3, false)), 3, -1);
        xve K = bwe.K(0.15f, i3);
        m.setBackground(d0);
        bwe.j(m, d0, null, K, null);
        m.setPadding(pm.M(28.0f), 0, pm.M(28.0f), 0);
        m.setText(rf6.M0(2131745475, null).toUpperCase());
        bwe.X(m, i3, null);
        m.setGravity(17);
        frameLayout.addView(m, g2i.d(-2, 44.0f, 5, 0.0f, 0.0f, -8.0f, 0.0f));
    }

    private xpa getPaintingSize() {
        float f;
        float f2;
        xpa xpaVar = this.y;
        if (xpaVar != null) {
            return xpaVar;
        }
        Bitmap bitmap = this.f;
        xpa xpaVar2 = new xpa(bitmap.getWidth(), bitmap.getHeight());
        xpaVar2.a = 1280.0f;
        float floor = (float) Math.floor((1280.0f * f2) / f);
        xpaVar2.b = floor;
        if (floor > 1280.0f) {
            xpaVar2.b = 1280.0f;
            xpaVar2.a = (float) Math.floor((1280.0f * f) / f2);
        }
        this.y = xpaVar2;
        return xpaVar2;
    }

    public final void a(MotionEvent motionEvent) {
        float x = motionEvent.getX();
        cf9 cf9Var = this.e;
        float translationX = ((x - cf9Var.getTranslationX()) - (getMeasuredWidth() / 2.0f)) / cf9Var.getScaleX();
        float y = ((motionEvent.getY() - cf9Var.getTranslationY()) - (getMeasuredHeight() / 2.0f)) / cf9Var.getScaleY();
        double d = translationX;
        double radians = (float) Math.toRadians(-cf9Var.getRotation());
        double d2 = y;
        float measuredWidth = (cf9Var.getMeasuredWidth() / 2.0f) + ((float) ((Math.cos(radians) * d) - (Math.sin(radians) * d2)));
        float measuredHeight = (cf9Var.getMeasuredHeight() / 2.0f) + ((float) qp8.d(radians, d2, Math.sin(radians) * d));
        MotionEvent obtain = MotionEvent.obtain(motionEvent);
        obtain.setLocation(measuredWidth, measuredHeight);
        cf9Var.e(obtain);
        obtain.recycle();
    }

    public final void b(float f, float f2, float f3, float f4, float f5, float f6) {
        float f7;
        float f8;
        float f9;
        float f10;
        this.I = f2;
        float f11 = 0.0f + f3;
        this.J = f11;
        float f12 = 1.0f;
        cf9 cf9Var = this.e;
        wr6 wr6Var = this.d;
        if (wr6Var != null) {
            float f13 = wr6Var.c * 1.0f;
            int measuredWidth = cf9Var.getMeasuredWidth();
            int measuredHeight = cf9Var.getMeasuredHeight();
            if (measuredWidth != 0 && measuredHeight != 0) {
                int i = wr6Var.k;
                if (i == 90 || i == 270) {
                    measuredHeight = measuredWidth;
                    measuredWidth = measuredHeight;
                }
                float max = Math.max(f5 / ((int) (wr6Var.e * f9)), f6 / ((int) (wr6Var.f * f10)));
                f7 = f13 * max;
                float C = loa.C(wr6Var.a, measuredWidth, f, max);
                float f14 = wr6Var.c;
                f2 += C * f14;
                f11 += wr6Var.b * measuredHeight * f * max * f14;
                f8 = wr6Var.d + i + f4;
            } else {
                return;
            }
        } else {
            f7 = this.L * 1.0f;
            f8 = f4;
        }
        float f15 = f * f7;
        if (!Float.isNaN(f15)) {
            f12 = f15;
        }
        cf9Var.setScaleX(f12);
        cf9Var.setScaleY(f12);
        cf9Var.setTranslationX(f2);
        cf9Var.setTranslationY(f11);
        cf9Var.setRotation(f8);
        cf9Var.invalidate();
        invalidate();
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        wr6 wr6Var;
        int i = 0;
        if (view == this.e && (wr6Var = this.d) != null) {
            canvas.save();
            if (!this.n) {
                i = pm.m;
            }
            int currentActionBarHeight = a.getCurrentActionBarHeight() + i;
            int measuredWidth = view.getMeasuredWidth();
            int measuredHeight = view.getMeasuredHeight();
            int i2 = wr6Var.k;
            if (i2 == 90 || i2 == 270) {
                measuredHeight = measuredWidth;
                measuredWidth = measuredHeight;
            }
            int scaleX = (int) ((view.getScaleX() * (measuredWidth * wr6Var.e)) / wr6Var.c);
            int scaleY = (int) ((view.getScaleY() * (measuredHeight * wr6Var.f)) / wr6Var.c);
            float ceil = ((float) Math.ceil((getMeasuredWidth() - scaleX) / 2.0f)) + this.I;
            float additionalBottom = (((getAdditionalBottom() + ((getMeasuredHeight() - currentActionBarHeight) - pm.M(48.0f))) - scaleY) / 2.0f) + pm.M(8.0f) + i + this.J;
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
            RectF rectF = pm.P;
            rectF.set((-c.getWidth()) / 2.0f, (-c.getHeight()) / 2.0f, c.getWidth() / 2.0f, c.getHeight() / 2.0f);
            canvas.drawBitmap(c, (Rect) null, rectF, new Paint(3));
            c.recycle();
            return createBitmap;
        }
        return c;
    }

    public cf9 getRenderView() {
        return this.e;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        int i5 = i3 - i;
        int i6 = i4 - i2;
        if (!this.n) {
            Typeface typeface = pm.a;
        }
        cf9 cf9Var = this.e;
        int ceil = (int) Math.ceil((i5 - cf9Var.getMeasuredWidth()) / 2.0f);
        int measuredHeight = (i6 - cf9Var.getMeasuredHeight()) / 2;
        cf9Var.layout(ceil, measuredHeight, cf9Var.getMeasuredWidth() + ceil, cf9Var.getMeasuredHeight() + measuredHeight);
        FrameLayout frameLayout = this.r;
        frameLayout.layout(0, i6 - frameLayout.getMeasuredHeight(), frameLayout.getMeasuredWidth(), i6);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        float f;
        float f2;
        this.K = true;
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        setMeasuredDimension(size, size2);
        int i3 = pm.q.y;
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
        this.L = 1.0f;
        measureChild(this.x, i, i2);
        measureChild(this.r, i, i2);
        this.K = false;
        if (Build.VERSION.SDK_INT >= 29) {
            ArrayList arrayList = this.M;
            arrayList.clear();
            Rect rect = this.N;
            arrayList.add(rect);
            int measuredHeight = (int) (getMeasuredHeight() * 0.3f);
            rect.set(0, (getMeasuredHeight() - measuredHeight) / 2, pm.M(20.0f), (getMeasuredHeight() + measuredHeight) / 2);
            setSystemGestureExclusionRects(arrayList);
        }
    }

    @Override
    public final void requestLayout() {
        if (this.K) {
            return;
        }
        super.requestLayout();
    }

    public void setEraser(boolean z) {
        ?? r2;
        if (this.H == z) {
            return;
        }
        this.H = z;
        if (z) {
            r2 = new Object();
        } else {
            r2 = new Object();
        }
        this.e.setBrush(r2);
    }
}
