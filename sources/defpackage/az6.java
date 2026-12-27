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
public abstract class az6 extends FrameLayout {
    public boolean H;
    public float I;
    public float J;
    public boolean K;
    public float L;
    public final ArrayList M;
    public final Rect N;
    public final int a;
    public final lde b;
    public final kv3 c;
    public final l17 d;
    public final zr9 e;
    public final Bitmap f;
    public final int h;
    public final boolean n;
    public final FrameLayout r;
    public final TextView s;
    public final TextView w;
    public final vd8 x;
    public v5b y;

    public az6(Context context, int i, Bitmap bitmap, Bitmap bitmap2, int i2, l17 l17Var) {
        super(context);
        at8 at8Var = (at8) this;
        ud8 kc5Var = new kc5(at8Var, (byte) 7);
        this.M = new ArrayList();
        this.N = new Rect();
        this.a = i;
        this.n = context instanceof BubbleActivity;
        lde ldeVar = new lde();
        this.b = ldeVar;
        ldeVar.a = new Object();
        kv3 kv3Var = new kv3("MaskPaint", true);
        this.c = kv3Var;
        this.d = l17Var;
        this.f = bitmap;
        this.h = i2;
        ce8 ce8Var = new ce8(getPaintingSize(), bitmap2, i2, null);
        ce8Var.G = true;
        zr9 zr9Var = new zr9(context, ce8Var, bitmap, null, null);
        this.e = zr9Var;
        zr9Var.setAlpha(0.0f);
        zr9Var.setDelegate(new hk3(at8Var, (byte) 22));
        zr9Var.setUndoStore(ldeVar);
        zr9Var.setQueue(kv3Var);
        zr9Var.setVisibility(4);
        zr9Var.setBrush(new Object());
        zr9Var.setBrushSize(kc5Var.get());
        zr9Var.setColor(-65536);
        addView(zr9Var, tzg.e(-1, -1, 51));
        vd8 vd8Var = new vd8(context);
        this.x = vd8Var;
        vd8Var.b(0.05f, 1.0f);
        vd8Var.setBrushWeight(kc5Var.get());
        vd8Var.setRenderView(zr9Var);
        vd8Var.setValueOverride(kc5Var);
        vd8Var.setTranslationX(-an.M(18.0f));
        vd8Var.setAlpha(0.0f);
        addView(vd8Var, tzg.c(-1.0f, -1));
        FrameLayout frameLayout = new FrameLayout(context);
        this.r = frameLayout;
        frameLayout.setAlpha(0.0f);
        frameLayout.setVisibility(8);
        addView(frameLayout, tzg.e(-1, 44, 80));
        TextView textView = new TextView(context);
        this.s = textView;
        textView.setTextSize(1, 15.0f);
        textView.setTypeface(an.o());
        textView.setBackground(ord.d0(ord.q1(0.15f, -1), 3, -1));
        textView.setPadding(an.M(28.0f), 0, an.M(28.0f), 0);
        textView.setText(qo6.M0(2131752532, null).toUpperCase());
        textView.setTextColor(-1);
        textView.setGravity(17);
        TextView m = g19.m(frameLayout, textView, tzg.d(-2, 44.0f, 3, -8.0f, 0.0f, 0.0f, 0.0f), context);
        this.w = m;
        sw2.t(m, 1, 15.0f);
        int i3 = ord.ig;
        e4a d0 = ord.d0(ord.q1(0.15f, ord.v0(null, i3, false)), 3, -1);
        msd K = qsd.K(0.15f, i3);
        m.setBackground(d0);
        qsd.j(m, d0, null, K, null);
        m.setPadding(an.M(28.0f), 0, an.M(28.0f), 0);
        m.setText(qo6.M0(2131745508, null).toUpperCase());
        qsd.X(m, i3, null);
        m.setGravity(17);
        frameLayout.addView(m, tzg.d(-2, 44.0f, 5, 0.0f, 0.0f, -8.0f, 0.0f));
    }

    private v5b getPaintingSize() {
        float f;
        float f2;
        v5b v5bVar = this.y;
        if (v5bVar != null) {
            return v5bVar;
        }
        Bitmap bitmap = this.f;
        v5b v5bVar2 = new v5b(bitmap.getWidth(), bitmap.getHeight());
        v5bVar2.a = 1280.0f;
        float floor = (float) Math.floor((1280.0f * f2) / f);
        v5bVar2.b = floor;
        if (floor > 1280.0f) {
            v5bVar2.b = 1280.0f;
            v5bVar2.a = (float) Math.floor((1280.0f * f) / f2);
        }
        this.y = v5bVar2;
        return v5bVar2;
    }

    public final void a(MotionEvent motionEvent) {
        float x = motionEvent.getX();
        zr9 zr9Var = this.e;
        float translationX = ((x - zr9Var.getTranslationX()) - (getMeasuredWidth() / 2.0f)) / zr9Var.getScaleX();
        float y = ((motionEvent.getY() - zr9Var.getTranslationY()) - (getMeasuredHeight() / 2.0f)) / zr9Var.getScaleY();
        double d = translationX;
        double radians = (float) Math.toRadians(-zr9Var.getRotation());
        double d2 = y;
        float measuredWidth = (zr9Var.getMeasuredWidth() / 2.0f) + ((float) ((Math.cos(radians) * d) - (Math.sin(radians) * d2)));
        float measuredHeight = (zr9Var.getMeasuredHeight() / 2.0f) + ((float) g19.d(radians, d2, Math.sin(radians) * d));
        MotionEvent obtain = MotionEvent.obtain(motionEvent);
        obtain.setLocation(measuredWidth, measuredHeight);
        zr9Var.e(obtain);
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
        zr9 zr9Var = this.e;
        l17 l17Var = this.d;
        if (l17Var != null) {
            float f13 = l17Var.c * 1.0f;
            int measuredWidth = zr9Var.getMeasuredWidth();
            int measuredHeight = zr9Var.getMeasuredHeight();
            if (measuredWidth != 0 && measuredHeight != 0) {
                int i = l17Var.k;
                if (i == 90 || i == 270) {
                    measuredHeight = measuredWidth;
                    measuredWidth = measuredHeight;
                }
                float max = Math.max(f5 / ((int) (l17Var.e * f9)), f6 / ((int) (l17Var.f * f10)));
                f7 = f13 * max;
                float C = ayb.C(l17Var.a, measuredWidth, f, max);
                float f14 = l17Var.c;
                f2 += C * f14;
                f11 += l17Var.b * measuredHeight * f * max * f14;
                f8 = l17Var.d + i + f4;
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
        zr9Var.setScaleX(f12);
        zr9Var.setScaleY(f12);
        zr9Var.setTranslationX(f2);
        zr9Var.setTranslationY(f11);
        zr9Var.setRotation(f8);
        zr9Var.invalidate();
        invalidate();
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        l17 l17Var;
        int i = 0;
        if (view == this.e && (l17Var = this.d) != null) {
            canvas.save();
            if (!this.n) {
                i = an.m;
            }
            int currentActionBarHeight = a.getCurrentActionBarHeight() + i;
            int measuredWidth = view.getMeasuredWidth();
            int measuredHeight = view.getMeasuredHeight();
            int i2 = l17Var.k;
            if (i2 == 90 || i2 == 270) {
                measuredHeight = measuredWidth;
                measuredWidth = measuredHeight;
            }
            int scaleX = (int) ((view.getScaleX() * (measuredWidth * l17Var.e)) / l17Var.c);
            int scaleY = (int) ((view.getScaleY() * (measuredHeight * l17Var.f)) / l17Var.c);
            float ceil = ((float) Math.ceil((getMeasuredWidth() - scaleX) / 2.0f)) + this.I;
            float additionalBottom = (((getAdditionalBottom() + ((getMeasuredHeight() - currentActionBarHeight) - an.M(48.0f))) - scaleY) / 2.0f) + an.M(8.0f) + i + this.J;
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
            RectF rectF = an.P;
            rectF.set((-c.getWidth()) / 2.0f, (-c.getHeight()) / 2.0f, c.getWidth() / 2.0f, c.getHeight() / 2.0f);
            canvas.drawBitmap(c, (Rect) null, rectF, new Paint(3));
            c.recycle();
            return createBitmap;
        }
        return c;
    }

    public zr9 getRenderView() {
        return this.e;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        int i5 = i3 - i;
        int i6 = i4 - i2;
        if (!this.n) {
            Typeface typeface = an.a;
        }
        zr9 zr9Var = this.e;
        int ceil = (int) Math.ceil((i5 - zr9Var.getMeasuredWidth()) / 2.0f);
        int measuredHeight = (i6 - zr9Var.getMeasuredHeight()) / 2;
        zr9Var.layout(ceil, measuredHeight, zr9Var.getMeasuredWidth() + ceil, zr9Var.getMeasuredHeight() + measuredHeight);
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
        int i3 = an.q.y;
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
            rect.set(0, (getMeasuredHeight() - measuredHeight) / 2, an.M(20.0f), (getMeasuredHeight() + measuredHeight) / 2);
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
