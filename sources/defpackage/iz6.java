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
public abstract class iz6 extends FrameLayout {
    public boolean H;
    public float I;
    public float J;
    public boolean K;
    public float L;
    public final ArrayList M;
    public final Rect N;
    public final int a;
    public final huc b;
    public final qv3 c;
    public final s17 d;
    public final fs9 e;
    public final Bitmap f;
    public final int h;
    public final boolean n;
    public final FrameLayout r;
    public final TextView s;
    public final TextView w;
    public final ae8 x;
    public c6b y;

    public iz6(Context context, int i, Bitmap bitmap, Bitmap bitmap2, int i2, s17 s17Var) {
        super(context);
        et8 et8Var = (et8) this;
        zd8 lo4Var = new lo4(et8Var, (byte) 16);
        this.M = new ArrayList();
        this.N = new Rect();
        this.a = i;
        this.n = context instanceof BubbleActivity;
        huc hucVar = new huc();
        this.b = hucVar;
        hucVar.a = new Object();
        qv3 qv3Var = new qv3("MaskPaint", true);
        this.c = qv3Var;
        this.d = s17Var;
        this.f = bitmap;
        this.h = i2;
        he8 he8Var = new he8(getPaintingSize(), bitmap2, i2, null);
        he8Var.G = true;
        fs9 fs9Var = new fs9(context, he8Var, bitmap, null, null);
        this.e = fs9Var;
        fs9Var.setAlpha(0.0f);
        fs9Var.setDelegate(new oo4(et8Var, (byte) 16));
        fs9Var.setUndoStore(hucVar);
        fs9Var.setQueue(qv3Var);
        fs9Var.setVisibility(4);
        fs9Var.setBrush(new Object());
        fs9Var.setBrushSize(lo4Var.get());
        fs9Var.setColor(-65536);
        addView(fs9Var, mgf.e(-1, -1, 51));
        ae8 ae8Var = new ae8(context);
        this.x = ae8Var;
        ae8Var.b(0.05f, 1.0f);
        ae8Var.setBrushWeight(lo4Var.get());
        ae8Var.setRenderView(fs9Var);
        ae8Var.setValueOverride(lo4Var);
        ae8Var.setTranslationX(-cn.M(18.0f));
        ae8Var.setAlpha(0.0f);
        addView(ae8Var, mgf.c(-1.0f, -1));
        FrameLayout frameLayout = new FrameLayout(context);
        this.r = frameLayout;
        frameLayout.setAlpha(0.0f);
        frameLayout.setVisibility(8);
        addView(frameLayout, mgf.e(-1, 44, 80));
        TextView textView = new TextView(context);
        this.s = textView;
        textView.setTextSize(1, 15.0f);
        textView.setTypeface(cn.o());
        textView.setBackground(l8c.d0(l8c.q1(0.15f, -1), 3, -1));
        textView.setPadding(cn.M(28.0f), 0, cn.M(28.0f), 0);
        textView.setText(xo6.M0(2131752532, null).toUpperCase());
        textView.setTextColor(-1);
        textView.setGravity(17);
        TextView m = j19.m(frameLayout, textView, mgf.d(-2, 44.0f, 3, -8.0f, 0.0f, 0.0f, 0.0f), context);
        this.w = m;
        ax2.t(m, 1, 15.0f);
        int i3 = l8c.ig;
        l4a d0 = l8c.d0(l8c.q1(0.15f, l8c.v0(null, i3, false)), 3, -1);
        j9c K = n9c.K(0.15f, i3);
        m.setBackground(d0);
        n9c.j(m, d0, null, K, null);
        m.setPadding(cn.M(28.0f), 0, cn.M(28.0f), 0);
        m.setText(xo6.M0(2131745505, null).toUpperCase());
        n9c.X(m, i3, null);
        m.setGravity(17);
        frameLayout.addView(m, mgf.d(-2, 44.0f, 5, 0.0f, 0.0f, -8.0f, 0.0f));
    }

    private c6b getPaintingSize() {
        float f;
        float f2;
        c6b c6bVar = this.y;
        if (c6bVar != null) {
            return c6bVar;
        }
        Bitmap bitmap = this.f;
        c6b c6bVar2 = new c6b(bitmap.getWidth(), bitmap.getHeight());
        c6bVar2.a = 1280.0f;
        float floor = (float) Math.floor((1280.0f * f2) / f);
        c6bVar2.b = floor;
        if (floor > 1280.0f) {
            c6bVar2.b = 1280.0f;
            c6bVar2.a = (float) Math.floor((1280.0f * f) / f2);
        }
        this.y = c6bVar2;
        return c6bVar2;
    }

    public final void a(MotionEvent motionEvent) {
        float x = motionEvent.getX();
        fs9 fs9Var = this.e;
        float translationX = ((x - fs9Var.getTranslationX()) - (getMeasuredWidth() / 2.0f)) / fs9Var.getScaleX();
        float y = ((motionEvent.getY() - fs9Var.getTranslationY()) - (getMeasuredHeight() / 2.0f)) / fs9Var.getScaleY();
        double d = translationX;
        double radians = (float) Math.toRadians(-fs9Var.getRotation());
        double d2 = y;
        float measuredWidth = (fs9Var.getMeasuredWidth() / 2.0f) + ((float) ((Math.cos(radians) * d) - (Math.sin(radians) * d2)));
        float measuredHeight = (fs9Var.getMeasuredHeight() / 2.0f) + ((float) j19.d(radians, d2, Math.sin(radians) * d));
        MotionEvent obtain = MotionEvent.obtain(motionEvent);
        obtain.setLocation(measuredWidth, measuredHeight);
        fs9Var.e(obtain);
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
        fs9 fs9Var = this.e;
        s17 s17Var = this.d;
        if (s17Var != null) {
            float f13 = s17Var.c * 1.0f;
            int measuredWidth = fs9Var.getMeasuredWidth();
            int measuredHeight = fs9Var.getMeasuredHeight();
            if (measuredWidth != 0 && measuredHeight != 0) {
                int i = s17Var.k;
                if (i == 90 || i == 270) {
                    measuredHeight = measuredWidth;
                    measuredWidth = measuredHeight;
                }
                float max = Math.max(f5 / ((int) (s17Var.e * f9)), f6 / ((int) (s17Var.f * f10)));
                f7 = f13 * max;
                float C = xyb.C(s17Var.a, measuredWidth, f, max);
                float f14 = s17Var.c;
                f2 += C * f14;
                f11 += s17Var.b * measuredHeight * f * max * f14;
                f8 = s17Var.d + i + f4;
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
        fs9Var.setScaleX(f12);
        fs9Var.setScaleY(f12);
        fs9Var.setTranslationX(f2);
        fs9Var.setTranslationY(f11);
        fs9Var.setRotation(f8);
        fs9Var.invalidate();
        invalidate();
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        s17 s17Var;
        int i = 0;
        if (view == this.e && (s17Var = this.d) != null) {
            canvas.save();
            if (!this.n) {
                i = cn.m;
            }
            int currentActionBarHeight = a.getCurrentActionBarHeight() + i;
            int measuredWidth = view.getMeasuredWidth();
            int measuredHeight = view.getMeasuredHeight();
            int i2 = s17Var.k;
            if (i2 == 90 || i2 == 270) {
                measuredHeight = measuredWidth;
                measuredWidth = measuredHeight;
            }
            int scaleX = (int) ((view.getScaleX() * (measuredWidth * s17Var.e)) / s17Var.c);
            int scaleY = (int) ((view.getScaleY() * (measuredHeight * s17Var.f)) / s17Var.c);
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

    public fs9 getRenderView() {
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
        fs9 fs9Var = this.e;
        int ceil = (int) Math.ceil((i5 - fs9Var.getMeasuredWidth()) / 2.0f);
        int measuredHeight = (i6 - fs9Var.getMeasuredHeight()) / 2;
        fs9Var.layout(ceil, measuredHeight, fs9Var.getMeasuredWidth() + ceil, fs9Var.getMeasuredHeight() + measuredHeight);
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
