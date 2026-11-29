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
public abstract class hn6 extends FrameLayout {
    public boolean E;
    public float F;
    public float G;
    public boolean H;
    public float I;
    public final ArrayList J;
    public final Rect K;
    public final int a;
    public final dcc b;
    public final bq3 c;
    public final dq6 d;
    public final hd9 e;
    public final Bitmap f;
    public final int h;
    public final boolean n;
    public final FrameLayout r;
    public final TextView s;
    public final TextView w;
    public final pz7 x;
    public kpa y;

    public hn6(Context context, int i, Bitmap bitmap, Bitmap bitmap2, int i2, dq6 dq6Var) {
        super(context);
        qe8 qe8Var = (qe8) this;
        oz7 tk3Var = new tk3(qe8Var, (byte) 17);
        this.J = new ArrayList();
        this.K = new Rect();
        this.a = i;
        this.n = context instanceof BubbleActivity;
        dcc dccVar = new dcc();
        this.b = dccVar;
        dccVar.a = new i7f((byte) 21);
        bq3 bq3Var = new bq3("MaskPaint", true);
        this.c = bq3Var;
        this.d = dq6Var;
        this.f = bitmap;
        this.h = i2;
        wz7 wz7Var = new wz7(getPaintingSize(), bitmap2, i2, null);
        wz7Var.G = true;
        hd9 hd9Var = new hd9(context, wz7Var, bitmap, null, null);
        this.e = hd9Var;
        hd9Var.setAlpha(0.0f);
        hd9Var.setDelegate(new a54(qe8Var, (byte) 17));
        hd9Var.setUndoStore(dccVar);
        hd9Var.setQueue(bq3Var);
        hd9Var.setVisibility(4);
        hd9Var.setBrush(new Object());
        hd9Var.setBrushSize(tk3Var.get());
        hd9Var.setColor(-65536);
        addView(hd9Var, dve.e(-1, -1, 51));
        pz7 pz7Var = new pz7(context);
        this.x = pz7Var;
        pz7Var.b(0.05f, 1.0f);
        pz7Var.setBrushWeight(tk3Var.get());
        pz7Var.setRenderView(hd9Var);
        pz7Var.setValueOverride(tk3Var);
        pz7Var.setTranslationX(-hm.L(18.0f));
        pz7Var.setAlpha(0.0f);
        addView(pz7Var, dve.c(-1.0f, -1));
        FrameLayout frameLayout = new FrameLayout(context);
        this.r = frameLayout;
        frameLayout.setAlpha(0.0f);
        frameLayout.setVisibility(8);
        addView(frameLayout, dve.e(-1, 44, 80));
        TextView textView = new TextView(context);
        this.s = textView;
        textView.setTextSize(1, 15.0f);
        textView.setTypeface(hm.o());
        textView.setBackground(brb.f0(brb.p1(0.15f, -1), 3, -1));
        textView.setPadding(hm.L(28.0f), 0, hm.L(28.0f), 0);
        textView.setText(nd6.M0(2131752538, null).toUpperCase());
        textView.setTextColor(-1);
        textView.setGravity(17);
        TextView l = um8.l(frameLayout, textView, dve.d(-2, 44.0f, 3, -8.0f, 0.0f, 0.0f, 0.0f), context);
        this.w = l;
        ht2.t(l, 1, 15.0f);
        int i3 = brb.qg;
        hg0 f0 = brb.f0(brb.p1(0.15f, brb.w0(null, i3, false)), 3, -1);
        wrb K = asb.K(0.15f, i3);
        l.setBackground(f0);
        asb.j(l, f0, null, K, null);
        l.setPadding(hm.L(28.0f), 0, hm.L(28.0f), 0);
        l.setText(nd6.M0(2131745642, null).toUpperCase());
        asb.X(l, i3, null);
        l.setGravity(17);
        frameLayout.addView(l, dve.d(-2, 44.0f, 5, 0.0f, 0.0f, -8.0f, 0.0f));
    }

    private kpa getPaintingSize() {
        float f;
        float f2;
        kpa kpaVar = this.y;
        if (kpaVar != null) {
            return kpaVar;
        }
        Bitmap bitmap = this.f;
        kpa kpaVar2 = new kpa(bitmap.getWidth(), bitmap.getHeight());
        kpaVar2.a = 1280.0f;
        float floor = (float) Math.floor((1280.0f * f2) / f);
        kpaVar2.b = floor;
        if (floor > 1280.0f) {
            kpaVar2.b = 1280.0f;
            kpaVar2.a = (float) Math.floor((1280.0f * f) / f2);
        }
        this.y = kpaVar2;
        return kpaVar2;
    }

    public final void a(MotionEvent motionEvent) {
        float x = motionEvent.getX();
        hd9 hd9Var = this.e;
        float translationX = ((x - hd9Var.getTranslationX()) - (getMeasuredWidth() / 2.0f)) / hd9Var.getScaleX();
        float y = ((motionEvent.getY() - hd9Var.getTranslationY()) - (getMeasuredHeight() / 2.0f)) / hd9Var.getScaleY();
        double d = translationX;
        double radians = (float) Math.toRadians(-hd9Var.getRotation());
        double d2 = y;
        float measuredWidth = (hd9Var.getMeasuredWidth() / 2.0f) + ((float) ((Math.cos(radians) * d) - (Math.sin(radians) * d2)));
        float measuredHeight = (hd9Var.getMeasuredHeight() / 2.0f) + ((float) um8.d(radians, d2, Math.sin(radians) * d));
        MotionEvent obtain = MotionEvent.obtain(motionEvent);
        obtain.setLocation(measuredWidth, measuredHeight);
        hd9Var.e(obtain);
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
        hd9 hd9Var = this.e;
        dq6 dq6Var = this.d;
        if (dq6Var != null) {
            float f13 = dq6Var.c * 1.0f;
            int measuredWidth = hd9Var.getMeasuredWidth();
            int measuredHeight = hd9Var.getMeasuredHeight();
            if (measuredWidth != 0 && measuredHeight != 0) {
                int i = dq6Var.k;
                if (i == 90 || i == 270) {
                    measuredHeight = measuredWidth;
                    measuredWidth = measuredHeight;
                }
                float max = Math.max(f5 / ((int) (dq6Var.e * f9)), f6 / ((int) (dq6Var.f * f10)));
                f7 = f13 * max;
                float C = yqb.C(dq6Var.a, measuredWidth, f, max);
                float f14 = dq6Var.c;
                f2 += C * f14;
                f11 += dq6Var.b * measuredHeight * f * max * f14;
                f8 = dq6Var.d + i + f4;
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
        hd9Var.setScaleX(f12);
        hd9Var.setScaleY(f12);
        hd9Var.setTranslationX(f2);
        hd9Var.setTranslationY(f11);
        hd9Var.setRotation(f8);
        hd9Var.invalidate();
        invalidate();
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        dq6 dq6Var;
        int i = 0;
        if (view == this.e && (dq6Var = this.d) != null) {
            canvas.save();
            if (!this.n) {
                i = hm.m;
            }
            int currentActionBarHeight = a.getCurrentActionBarHeight() + i;
            int measuredWidth = view.getMeasuredWidth();
            int measuredHeight = view.getMeasuredHeight();
            int i2 = dq6Var.k;
            if (i2 == 90 || i2 == 270) {
                measuredHeight = measuredWidth;
                measuredWidth = measuredHeight;
            }
            int scaleX = (int) ((view.getScaleX() * (measuredWidth * dq6Var.e)) / dq6Var.c);
            int scaleY = (int) ((view.getScaleY() * (measuredHeight * dq6Var.f)) / dq6Var.c);
            float ceil = ((float) Math.ceil((getMeasuredWidth() - scaleX) / 2.0f)) + this.F;
            float additionalBottom = (((getAdditionalBottom() + ((getMeasuredHeight() - currentActionBarHeight) - hm.L(48.0f))) - scaleY) / 2.0f) + hm.L(8.0f) + i + this.G;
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
            RectF rectF = hm.P;
            rectF.set((-c.getWidth()) / 2.0f, (-c.getHeight()) / 2.0f, c.getWidth() / 2.0f, c.getHeight() / 2.0f);
            canvas.drawBitmap(c, (Rect) null, rectF, new Paint(3));
            c.recycle();
            return createBitmap;
        }
        return c;
    }

    public hd9 getRenderView() {
        return this.e;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        int i5 = i3 - i;
        int i6 = i4 - i2;
        if (!this.n) {
            Typeface typeface = hm.a;
        }
        hd9 hd9Var = this.e;
        int ceil = (int) Math.ceil((i5 - hd9Var.getMeasuredWidth()) / 2.0f);
        int measuredHeight = (i6 - hd9Var.getMeasuredHeight()) / 2;
        hd9Var.layout(ceil, measuredHeight, hd9Var.getMeasuredWidth() + ceil, hd9Var.getMeasuredHeight() + measuredHeight);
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
        int i3 = hm.q.y;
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
            rect.set(0, (getMeasuredHeight() - measuredHeight) / 2, hm.L(20.0f), (getMeasuredHeight() + measuredHeight) / 2);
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
