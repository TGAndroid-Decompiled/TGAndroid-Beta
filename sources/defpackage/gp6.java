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
public abstract class gp6 extends FrameLayout {
    public boolean E;
    public float F;
    public float G;
    public boolean H;
    public float I;
    public final ArrayList J;
    public final Rect K;
    public final int a;
    public final afc b;
    public final vq3 c;
    public final cs6 d;
    public final yf9 e;
    public final Bitmap f;
    public final int h;
    public final boolean n;
    public final FrameLayout r;
    public final TextView s;
    public final TextView w;
    public final e28 x;
    public fsa y;

    public gp6(Context context, int i, Bitmap bitmap, Bitmap bitmap2, int i2, cs6 cs6Var) {
        super(context);
        ih8 ih8Var = (ih8) this;
        d28 fj4Var = new fj4(ih8Var, (byte) 14);
        this.J = new ArrayList();
        this.K = new Rect();
        this.a = i;
        this.n = context instanceof BubbleActivity;
        afc afcVar = new afc();
        this.b = afcVar;
        afcVar.a = new qaf((byte) 21);
        vq3 vq3Var = new vq3("MaskPaint", true);
        this.c = vq3Var;
        this.d = cs6Var;
        this.f = bitmap;
        this.h = i2;
        l28 l28Var = new l28(getPaintingSize(), bitmap2, i2, null);
        l28Var.G = true;
        yf9 yf9Var = new yf9(context, l28Var, bitmap, null, null);
        this.e = yf9Var;
        yf9Var.setAlpha(0.0f);
        yf9Var.setDelegate(new zo3(ih8Var, (byte) 16));
        yf9Var.setUndoStore(afcVar);
        yf9Var.setQueue(vq3Var);
        yf9Var.setVisibility(4);
        yf9Var.setBrush(new Object());
        yf9Var.setBrushSize(fj4Var.get());
        yf9Var.setColor(-65536);
        addView(yf9Var, sye.e(-1, -1, 51));
        e28 e28Var = new e28(context);
        this.x = e28Var;
        e28Var.b(0.05f, 1.0f);
        e28Var.setBrushWeight(fj4Var.get());
        e28Var.setRenderView(yf9Var);
        e28Var.setValueOverride(fj4Var);
        e28Var.setTranslationX(-ol.M(18.0f));
        e28Var.setAlpha(0.0f);
        addView(e28Var, sye.c(-1.0f, -1));
        FrameLayout frameLayout = new FrameLayout(context);
        this.r = frameLayout;
        frameLayout.setAlpha(0.0f);
        frameLayout.setVisibility(8);
        addView(frameLayout, sye.e(-1, 44, 80));
        TextView textView = new TextView(context);
        this.s = textView;
        textView.setTextSize(1, 15.0f);
        textView.setTypeface(ol.o());
        textView.setBackground(wtb.f0(wtb.p1(0.15f, -1), 3, -1));
        textView.setPadding(ol.M(28.0f), 0, ol.M(28.0f), 0);
        textView.setText(of6.M0(2131752562, null).toUpperCase());
        textView.setTextColor(-1);
        textView.setGravity(17);
        TextView l = np8.l(frameLayout, textView, sye.d(-2, 44.0f, 3, -8.0f, 0.0f, 0.0f, 0.0f), context);
        this.w = l;
        wt2.t(l, 1, 15.0f);
        int i3 = wtb.qg;
        eg0 f0 = wtb.f0(wtb.p1(0.15f, wtb.w0(null, i3, false)), 3, -1);
        qub K = uub.K(0.15f, i3);
        l.setBackground(f0);
        uub.j(l, f0, null, K, null);
        l.setPadding(ol.M(28.0f), 0, ol.M(28.0f), 0);
        l.setText(of6.M0(2131745661, null).toUpperCase());
        uub.X(l, i3, null);
        l.setGravity(17);
        frameLayout.addView(l, sye.d(-2, 44.0f, 5, 0.0f, 0.0f, -8.0f, 0.0f));
    }

    private fsa getPaintingSize() {
        float f;
        float f2;
        fsa fsaVar = this.y;
        if (fsaVar != null) {
            return fsaVar;
        }
        Bitmap bitmap = this.f;
        fsa fsaVar2 = new fsa(bitmap.getWidth(), bitmap.getHeight());
        fsaVar2.a = 1280.0f;
        float floor = (float) Math.floor((1280.0f * f2) / f);
        fsaVar2.b = floor;
        if (floor > 1280.0f) {
            fsaVar2.b = 1280.0f;
            fsaVar2.a = (float) Math.floor((1280.0f * f) / f2);
        }
        this.y = fsaVar2;
        return fsaVar2;
    }

    public final void a(MotionEvent motionEvent) {
        float x = motionEvent.getX();
        yf9 yf9Var = this.e;
        float translationX = ((x - yf9Var.getTranslationX()) - (getMeasuredWidth() / 2.0f)) / yf9Var.getScaleX();
        float y = ((motionEvent.getY() - yf9Var.getTranslationY()) - (getMeasuredHeight() / 2.0f)) / yf9Var.getScaleY();
        double d = translationX;
        double radians = (float) Math.toRadians(-yf9Var.getRotation());
        double d2 = y;
        float measuredWidth = (yf9Var.getMeasuredWidth() / 2.0f) + ((float) ((Math.cos(radians) * d) - (Math.sin(radians) * d2)));
        float measuredHeight = (yf9Var.getMeasuredHeight() / 2.0f) + ((float) np8.d(radians, d2, Math.sin(radians) * d));
        MotionEvent obtain = MotionEvent.obtain(motionEvent);
        obtain.setLocation(measuredWidth, measuredHeight);
        yf9Var.e(obtain);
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
        yf9 yf9Var = this.e;
        cs6 cs6Var = this.d;
        if (cs6Var != null) {
            float f13 = cs6Var.c * 1.0f;
            int measuredWidth = yf9Var.getMeasuredWidth();
            int measuredHeight = yf9Var.getMeasuredHeight();
            if (measuredWidth != 0 && measuredHeight != 0) {
                int i = cs6Var.k;
                if (i == 90 || i == 270) {
                    measuredHeight = measuredWidth;
                    measuredWidth = measuredHeight;
                }
                float max = Math.max(f5 / ((int) (cs6Var.e * f9)), f6 / ((int) (cs6Var.f * f10)));
                f7 = f13 * max;
                float C = ttb.C(cs6Var.a, measuredWidth, f, max);
                float f14 = cs6Var.c;
                f2 += C * f14;
                f11 += cs6Var.b * measuredHeight * f * max * f14;
                f8 = cs6Var.d + i + f4;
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
        yf9Var.setScaleX(f12);
        yf9Var.setScaleY(f12);
        yf9Var.setTranslationX(f2);
        yf9Var.setTranslationY(f11);
        yf9Var.setRotation(f8);
        yf9Var.invalidate();
        invalidate();
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        cs6 cs6Var;
        int i = 0;
        if (view == this.e && (cs6Var = this.d) != null) {
            canvas.save();
            if (!this.n) {
                i = ol.m;
            }
            int currentActionBarHeight = a.getCurrentActionBarHeight() + i;
            int measuredWidth = view.getMeasuredWidth();
            int measuredHeight = view.getMeasuredHeight();
            int i2 = cs6Var.k;
            if (i2 == 90 || i2 == 270) {
                measuredHeight = measuredWidth;
                measuredWidth = measuredHeight;
            }
            int scaleX = (int) ((view.getScaleX() * (measuredWidth * cs6Var.e)) / cs6Var.c);
            int scaleY = (int) ((view.getScaleY() * (measuredHeight * cs6Var.f)) / cs6Var.c);
            float ceil = ((float) Math.ceil((getMeasuredWidth() - scaleX) / 2.0f)) + this.F;
            float additionalBottom = (((getAdditionalBottom() + ((getMeasuredHeight() - currentActionBarHeight) - ol.M(48.0f))) - scaleY) / 2.0f) + ol.M(8.0f) + i + this.G;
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
            RectF rectF = ol.P;
            rectF.set((-c.getWidth()) / 2.0f, (-c.getHeight()) / 2.0f, c.getWidth() / 2.0f, c.getHeight() / 2.0f);
            canvas.drawBitmap(c, (Rect) null, rectF, new Paint(3));
            c.recycle();
            return createBitmap;
        }
        return c;
    }

    public yf9 getRenderView() {
        return this.e;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        int i5 = i3 - i;
        int i6 = i4 - i2;
        if (!this.n) {
            Typeface typeface = ol.a;
        }
        yf9 yf9Var = this.e;
        int ceil = (int) Math.ceil((i5 - yf9Var.getMeasuredWidth()) / 2.0f);
        int measuredHeight = (i6 - yf9Var.getMeasuredHeight()) / 2;
        yf9Var.layout(ceil, measuredHeight, yf9Var.getMeasuredWidth() + ceil, yf9Var.getMeasuredHeight() + measuredHeight);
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
        int i3 = ol.q.y;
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
            rect.set(0, (getMeasuredHeight() - measuredHeight) / 2, ol.M(20.0f), (getMeasuredHeight() + measuredHeight) / 2);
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
