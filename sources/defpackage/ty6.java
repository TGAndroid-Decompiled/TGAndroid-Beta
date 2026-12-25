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
public abstract class ty6 extends FrameLayout {
    public boolean H;
    public float I;
    public float J;
    public boolean K;
    public float L;
    public final ArrayList M;
    public final Rect N;
    public final int a;
    public final ysc b;
    public final ov3 c;
    public final d17 d;
    public final fr9 e;
    public final Bitmap f;
    public final int h;
    public final boolean n;
    public final FrameLayout r;
    public final TextView s;
    public final TextView w;
    public final ad8 x;
    public d5b y;

    public ty6(Context context, int i, Bitmap bitmap, Bitmap bitmap2, int i2, d17 d17Var) {
        super(context);
        es8 es8Var = (es8) this;
        zc8 jo4Var = new jo4(es8Var, (byte) 16);
        this.M = new ArrayList();
        this.N = new Rect();
        this.a = i;
        this.n = context instanceof BubbleActivity;
        ysc yscVar = new ysc();
        this.b = yscVar;
        yscVar.a = new Object();
        ov3 ov3Var = new ov3("MaskPaint", true);
        this.c = ov3Var;
        this.d = d17Var;
        this.f = bitmap;
        this.h = i2;
        hd8 hd8Var = new hd8(getPaintingSize(), bitmap2, i2, null);
        hd8Var.G = true;
        fr9 fr9Var = new fr9(context, hd8Var, bitmap, null, null);
        this.e = fr9Var;
        fr9Var.setAlpha(0.0f);
        fr9Var.setDelegate(new mo4(es8Var, (byte) 16));
        fr9Var.setUndoStore(yscVar);
        fr9Var.setQueue(ov3Var);
        fr9Var.setVisibility(4);
        fr9Var.setBrush(new Object());
        fr9Var.setBrushSize(jo4Var.get());
        fr9Var.setColor(-65536);
        addView(fr9Var, eff.e(-1, -1, 51));
        ad8 ad8Var = new ad8(context);
        this.x = ad8Var;
        ad8Var.b(0.05f, 1.0f);
        ad8Var.setBrushWeight(jo4Var.get());
        ad8Var.setRenderView(fr9Var);
        ad8Var.setValueOverride(jo4Var);
        ad8Var.setTranslationX(-cn.M(18.0f));
        ad8Var.setAlpha(0.0f);
        addView(ad8Var, eff.c(-1.0f, -1));
        FrameLayout frameLayout = new FrameLayout(context);
        this.r = frameLayout;
        frameLayout.setAlpha(0.0f);
        frameLayout.setVisibility(8);
        addView(frameLayout, eff.e(-1, 44, 80));
        TextView textView = new TextView(context);
        this.s = textView;
        textView.setTextSize(1, 15.0f);
        textView.setTypeface(cn.o());
        textView.setBackground(d7c.d0(d7c.q1(0.15f, -1), 3, -1));
        textView.setPadding(cn.M(28.0f), 0, cn.M(28.0f), 0);
        textView.setText(uo6.M0(2131752532, null).toUpperCase());
        textView.setTextColor(-1);
        textView.setGravity(17);
        TextView m = k09.m(frameLayout, textView, eff.d(-2, 44.0f, 3, -8.0f, 0.0f, 0.0f, 0.0f), context);
        this.w = m;
        yw2.t(m, 1, 15.0f);
        int i3 = d7c.ig;
        k3a d0 = d7c.d0(d7c.q1(0.15f, d7c.v0(null, i3, false)), 3, -1);
        b8c K = f8c.K(0.15f, i3);
        m.setBackground(d0);
        f8c.j(m, d0, null, K, null);
        m.setPadding(cn.M(28.0f), 0, cn.M(28.0f), 0);
        m.setText(uo6.M0(2131745508, null).toUpperCase());
        f8c.X(m, i3, null);
        m.setGravity(17);
        frameLayout.addView(m, eff.d(-2, 44.0f, 5, 0.0f, 0.0f, -8.0f, 0.0f));
    }

    private d5b getPaintingSize() {
        float f;
        float f2;
        d5b d5bVar = this.y;
        if (d5bVar != null) {
            return d5bVar;
        }
        Bitmap bitmap = this.f;
        d5b d5bVar2 = new d5b(bitmap.getWidth(), bitmap.getHeight());
        d5bVar2.a = 1280.0f;
        float floor = (float) Math.floor((1280.0f * f2) / f);
        d5bVar2.b = floor;
        if (floor > 1280.0f) {
            d5bVar2.b = 1280.0f;
            d5bVar2.a = (float) Math.floor((1280.0f * f) / f2);
        }
        this.y = d5bVar2;
        return d5bVar2;
    }

    public final void a(MotionEvent motionEvent) {
        float x = motionEvent.getX();
        fr9 fr9Var = this.e;
        float translationX = ((x - fr9Var.getTranslationX()) - (getMeasuredWidth() / 2.0f)) / fr9Var.getScaleX();
        float y = ((motionEvent.getY() - fr9Var.getTranslationY()) - (getMeasuredHeight() / 2.0f)) / fr9Var.getScaleY();
        double d = translationX;
        double radians = (float) Math.toRadians(-fr9Var.getRotation());
        double d2 = y;
        float measuredWidth = (fr9Var.getMeasuredWidth() / 2.0f) + ((float) ((Math.cos(radians) * d) - (Math.sin(radians) * d2)));
        float measuredHeight = (fr9Var.getMeasuredHeight() / 2.0f) + ((float) k09.d(radians, d2, Math.sin(radians) * d));
        MotionEvent obtain = MotionEvent.obtain(motionEvent);
        obtain.setLocation(measuredWidth, measuredHeight);
        fr9Var.e(obtain);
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
        fr9 fr9Var = this.e;
        d17 d17Var = this.d;
        if (d17Var != null) {
            float f13 = d17Var.c * 1.0f;
            int measuredWidth = fr9Var.getMeasuredWidth();
            int measuredHeight = fr9Var.getMeasuredHeight();
            if (measuredWidth != 0 && measuredHeight != 0) {
                int i = d17Var.k;
                if (i == 90 || i == 270) {
                    measuredHeight = measuredWidth;
                    measuredWidth = measuredHeight;
                }
                float max = Math.max(f5 / ((int) (d17Var.e * f9)), f6 / ((int) (d17Var.f * f10)));
                f7 = f13 * max;
                float C = bxb.C(d17Var.a, measuredWidth, f, max);
                float f14 = d17Var.c;
                f2 += C * f14;
                f11 += d17Var.b * measuredHeight * f * max * f14;
                f8 = d17Var.d + i + f4;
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
        fr9Var.setScaleX(f12);
        fr9Var.setScaleY(f12);
        fr9Var.setTranslationX(f2);
        fr9Var.setTranslationY(f11);
        fr9Var.setRotation(f8);
        fr9Var.invalidate();
        invalidate();
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        d17 d17Var;
        int i = 0;
        if (view == this.e && (d17Var = this.d) != null) {
            canvas.save();
            if (!this.n) {
                i = cn.m;
            }
            int currentActionBarHeight = a.getCurrentActionBarHeight() + i;
            int measuredWidth = view.getMeasuredWidth();
            int measuredHeight = view.getMeasuredHeight();
            int i2 = d17Var.k;
            if (i2 == 90 || i2 == 270) {
                measuredHeight = measuredWidth;
                measuredWidth = measuredHeight;
            }
            int scaleX = (int) ((view.getScaleX() * (measuredWidth * d17Var.e)) / d17Var.c);
            int scaleY = (int) ((view.getScaleY() * (measuredHeight * d17Var.f)) / d17Var.c);
            float ceil = ((float) Math.ceil((getMeasuredWidth() - scaleX) / 2.0f)) + this.I;
            float additionalBottom = (((getAdditionalBottom() + ((getMeasuredHeight() - currentActionBarHeight) - cn.M(48.0f))) - scaleY) / 2.0f) + cn.M(8.0f) + i + this.J;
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
            RectF rectF = cn.P;
            rectF.set((-c.getWidth()) / 2.0f, (-c.getHeight()) / 2.0f, c.getWidth() / 2.0f, c.getHeight() / 2.0f);
            canvas.drawBitmap(c, (Rect) null, rectF, new Paint(3));
            c.recycle();
            return createBitmap;
        }
        return c;
    }

    public fr9 getRenderView() {
        return this.e;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        int i5 = i3 - i;
        int i6 = i4 - i2;
        if (!this.n) {
            Typeface typeface = cn.a;
        }
        fr9 fr9Var = this.e;
        int ceil = (int) Math.ceil((i5 - fr9Var.getMeasuredWidth()) / 2.0f);
        int measuredHeight = (i6 - fr9Var.getMeasuredHeight()) / 2;
        fr9Var.layout(ceil, measuredHeight, fr9Var.getMeasuredWidth() + ceil, fr9Var.getMeasuredHeight() + measuredHeight);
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
        int i3 = cn.q.y;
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
            rect.set(0, (getMeasuredHeight() - measuredHeight) / 2, cn.M(20.0f), (getMeasuredHeight() + measuredHeight) / 2);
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
