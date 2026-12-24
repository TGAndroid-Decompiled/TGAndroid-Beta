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
public abstract class gt6 extends FrameLayout {
    public boolean E;
    public float F;
    public float G;
    public boolean H;
    public float I;
    public final ArrayList J;
    public final Rect K;
    public final int a;
    public final ylc b;
    public final xr3 c;
    public final ov6 d;
    public final ml9 e;
    public final Bitmap f;
    public final int h;
    public final boolean n;
    public final FrameLayout r;
    public final TextView s;
    public final TextView w;
    public final o78 x;
    public jya y;

    public gt6(Context context, int i, Bitmap bitmap, Bitmap bitmap2, int i2, ov6 ov6Var) {
        super(context);
        rm8 rm8Var = (rm8) this;
        n78 gm3Var = new gm3(rm8Var, (byte) 18);
        this.J = new ArrayList();
        this.K = new Rect();
        this.a = i;
        this.n = context instanceof BubbleActivity;
        ylc ylcVar = new ylc();
        this.b = ylcVar;
        ylcVar.a = new lif((byte) 21);
        xr3 xr3Var = new xr3("MaskPaint", true);
        this.c = xr3Var;
        this.d = ov6Var;
        this.f = bitmap;
        this.h = i2;
        v78 v78Var = new v78(getPaintingSize(), bitmap2, i2, null);
        v78Var.G = true;
        ml9 ml9Var = new ml9(context, v78Var, bitmap, null, null);
        this.e = ml9Var;
        ml9Var.setAlpha(0.0f);
        ml9Var.setDelegate(new zd3(rm8Var));
        ml9Var.setUndoStore(ylcVar);
        ml9Var.setQueue(xr3Var);
        ml9Var.setVisibility(4);
        ml9Var.setBrush(new Object());
        ml9Var.setBrushSize(gm3Var.get());
        ml9Var.setColor(-65536);
        addView(ml9Var, o6f.e(-1, -1, 51));
        o78 o78Var = new o78(context);
        this.x = o78Var;
        o78Var.b(0.05f, 1.0f);
        o78Var.setBrushWeight(gm3Var.get());
        o78Var.setRenderView(ml9Var);
        o78Var.setValueOverride(gm3Var);
        o78Var.setTranslationX(-bm.M(18.0f));
        o78Var.setAlpha(0.0f);
        addView(o78Var, o6f.c(-1.0f, -1));
        FrameLayout frameLayout = new FrameLayout(context);
        this.r = frameLayout;
        frameLayout.setAlpha(0.0f);
        frameLayout.setVisibility(8);
        addView(frameLayout, o6f.e(-1, 44, 80));
        TextView textView = new TextView(context);
        this.s = textView;
        textView.setTextSize(1, 15.0f);
        textView.setTypeface(bm.o());
        textView.setBackground(p0c.d0(p0c.p1(0.15f, -1), 3, -1));
        textView.setPadding(bm.M(28.0f), 0, bm.M(28.0f), 0);
        textView.setText(wi6.M0(2131752564, null).toUpperCase());
        textView.setTextColor(-1);
        textView.setGravity(17);
        TextView m = vu8.m(frameLayout, textView, o6f.d(-2, 44.0f, 3, -8.0f, 0.0f, 0.0f, 0.0f), context);
        this.w = m;
        xu2.r(m, 1, 15.0f);
        int i3 = p0c.ig;
        tx9 d0 = p0c.d0(p0c.p1(0.15f, p0c.v0(null, i3, false)), 3, -1);
        n1c K = r1c.K(0.15f, i3);
        m.setBackground(d0);
        r1c.j(m, d0, null, K, null);
        m.setPadding(bm.M(28.0f), 0, bm.M(28.0f), 0);
        m.setText(wi6.M0(2131745536, null).toUpperCase());
        r1c.X(m, i3, null);
        m.setGravity(17);
        frameLayout.addView(m, o6f.d(-2, 44.0f, 5, 0.0f, 0.0f, -8.0f, 0.0f));
    }

    private jya getPaintingSize() {
        float f;
        float f2;
        jya jyaVar = this.y;
        if (jyaVar != null) {
            return jyaVar;
        }
        Bitmap bitmap = this.f;
        jya jyaVar2 = new jya(bitmap.getWidth(), bitmap.getHeight());
        jyaVar2.a = 1280.0f;
        float floor = (float) Math.floor((1280.0f * f2) / f);
        jyaVar2.b = floor;
        if (floor > 1280.0f) {
            jyaVar2.b = 1280.0f;
            jyaVar2.a = (float) Math.floor((1280.0f * f) / f2);
        }
        this.y = jyaVar2;
        return jyaVar2;
    }

    public final void a(MotionEvent motionEvent) {
        float x = motionEvent.getX();
        ml9 ml9Var = this.e;
        float translationX = ((x - ml9Var.getTranslationX()) - (getMeasuredWidth() / 2.0f)) / ml9Var.getScaleX();
        float y = ((motionEvent.getY() - ml9Var.getTranslationY()) - (getMeasuredHeight() / 2.0f)) / ml9Var.getScaleY();
        double d = translationX;
        double radians = (float) Math.toRadians(-ml9Var.getRotation());
        double d2 = y;
        float measuredWidth = (ml9Var.getMeasuredWidth() / 2.0f) + ((float) ((Math.cos(radians) * d) - (Math.sin(radians) * d2)));
        float measuredHeight = (ml9Var.getMeasuredHeight() / 2.0f) + ((float) vu8.d(radians, d2, Math.sin(radians) * d));
        MotionEvent obtain = MotionEvent.obtain(motionEvent);
        obtain.setLocation(measuredWidth, measuredHeight);
        ml9Var.e(obtain);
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
        ml9 ml9Var = this.e;
        ov6 ov6Var = this.d;
        if (ov6Var != null) {
            float f13 = ov6Var.c * 1.0f;
            int measuredWidth = ml9Var.getMeasuredWidth();
            int measuredHeight = ml9Var.getMeasuredHeight();
            if (measuredWidth != 0 && measuredHeight != 0) {
                int i = ov6Var.k;
                if (i == 90 || i == 270) {
                    measuredHeight = measuredWidth;
                    measuredWidth = measuredHeight;
                }
                float max = Math.max(f5 / ((int) (ov6Var.e * f9)), f6 / ((int) (ov6Var.f * f10)));
                f7 = f13 * max;
                float C = m0c.C(ov6Var.a, measuredWidth, f, max);
                float f14 = ov6Var.c;
                f2 += C * f14;
                f11 += ov6Var.b * measuredHeight * f * max * f14;
                f8 = ov6Var.d + i + f4;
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
        ml9Var.setScaleX(f12);
        ml9Var.setScaleY(f12);
        ml9Var.setTranslationX(f2);
        ml9Var.setTranslationY(f11);
        ml9Var.setRotation(f8);
        ml9Var.invalidate();
        invalidate();
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        ov6 ov6Var;
        int i = 0;
        if (view == this.e && (ov6Var = this.d) != null) {
            canvas.save();
            if (!this.n) {
                i = bm.m;
            }
            int currentActionBarHeight = a.getCurrentActionBarHeight() + i;
            int measuredWidth = view.getMeasuredWidth();
            int measuredHeight = view.getMeasuredHeight();
            int i2 = ov6Var.k;
            if (i2 == 90 || i2 == 270) {
                measuredHeight = measuredWidth;
                measuredWidth = measuredHeight;
            }
            int scaleX = (int) ((view.getScaleX() * (measuredWidth * ov6Var.e)) / ov6Var.c);
            int scaleY = (int) ((view.getScaleY() * (measuredHeight * ov6Var.f)) / ov6Var.c);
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

    public ml9 getRenderView() {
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
        ml9 ml9Var = this.e;
        int ceil = (int) Math.ceil((i5 - ml9Var.getMeasuredWidth()) / 2.0f);
        int measuredHeight = (i6 - ml9Var.getMeasuredHeight()) / 2;
        ml9Var.layout(ceil, measuredHeight, ml9Var.getMeasuredWidth() + ceil, ml9Var.getMeasuredHeight() + measuredHeight);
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
