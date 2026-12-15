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
public abstract class ds6 extends FrameLayout {
    public boolean E;
    public float F;
    public float G;
    public boolean H;
    public float I;
    public final ArrayList J;
    public final Rect K;
    public final int a;
    public final kjc b;
    public final ur3 c;
    public final nu6 d;
    public final rj9 e;
    public final Bitmap f;
    public final int h;
    public final boolean n;
    public final FrameLayout r;
    public final TextView s;
    public final TextView w;
    public final x58 x;
    public kwa y;

    public ds6(Context context, int i, Bitmap bitmap, Bitmap bitmap2, int i2, nu6 nu6Var) {
        super(context);
        al8 al8Var = (al8) this;
        w58 yl4Var = new yl4(al8Var, (byte) 15);
        this.J = new ArrayList();
        this.K = new Rect();
        this.a = i;
        this.n = context instanceof BubbleActivity;
        kjc kjcVar = new kjc();
        this.b = kjcVar;
        kjcVar.a = new cff((byte) 21);
        ur3 ur3Var = new ur3("MaskPaint", true);
        this.c = ur3Var;
        this.d = nu6Var;
        this.f = bitmap;
        this.h = i2;
        e68 e68Var = new e68(getPaintingSize(), bitmap2, i2, null);
        e68Var.G = true;
        rj9 rj9Var = new rj9(context, e68Var, bitmap, null, null);
        this.e = rj9Var;
        rj9Var.setAlpha(0.0f);
        rj9Var.setDelegate(new w64(al8Var));
        rj9Var.setUndoStore(kjcVar);
        rj9Var.setQueue(ur3Var);
        rj9Var.setVisibility(4);
        rj9Var.setBrush(new Object());
        rj9Var.setBrushSize(yl4Var.get());
        rj9Var.setColor(-65536);
        addView(rj9Var, l3f.e(-1, -1, 51));
        x58 x58Var = new x58(context);
        this.x = x58Var;
        x58Var.b(0.05f, 1.0f);
        x58Var.setBrushWeight(yl4Var.get());
        x58Var.setRenderView(rj9Var);
        x58Var.setValueOverride(yl4Var);
        x58Var.setTranslationX(-bm.M(18.0f));
        x58Var.setAlpha(0.0f);
        addView(x58Var, l3f.c(-1.0f, -1));
        FrameLayout frameLayout = new FrameLayout(context);
        this.r = frameLayout;
        frameLayout.setAlpha(0.0f);
        frameLayout.setVisibility(8);
        addView(frameLayout, l3f.e(-1, 44, 80));
        TextView textView = new TextView(context);
        this.s = textView;
        textView.setTextSize(1, 15.0f);
        textView.setTypeface(bm.o());
        textView.setBackground(gyb.c0(gyb.p1(0.15f, -1), 3, -1));
        textView.setPadding(bm.M(28.0f), 0, bm.M(28.0f), 0);
        textView.setText(ki6.M0(2131752564, null).toUpperCase());
        textView.setTextColor(-1);
        textView.setGravity(17);
        TextView l = ft8.l(frameLayout, textView, l3f.d(-2, 44.0f, 3, -8.0f, 0.0f, 0.0f, 0.0f), context);
        this.w = l;
        zu2.r(l, 1, 15.0f);
        int i3 = gyb.ig;
        zv9 c0 = gyb.c0(gyb.p1(0.15f, gyb.v0(null, i3, false)), 3, -1);
        ezb K = izb.K(0.15f, i3);
        l.setBackground(c0);
        izb.j(l, c0, null, K, null);
        l.setPadding(bm.M(28.0f), 0, bm.M(28.0f), 0);
        l.setText(ki6.M0(2131745586, null).toUpperCase());
        izb.X(l, i3, null);
        l.setGravity(17);
        frameLayout.addView(l, l3f.d(-2, 44.0f, 5, 0.0f, 0.0f, -8.0f, 0.0f));
    }

    private kwa getPaintingSize() {
        float f;
        float f2;
        kwa kwaVar = this.y;
        if (kwaVar != null) {
            return kwaVar;
        }
        Bitmap bitmap = this.f;
        kwa kwaVar2 = new kwa(bitmap.getWidth(), bitmap.getHeight());
        kwaVar2.a = 1280.0f;
        float floor = (float) Math.floor((1280.0f * f2) / f);
        kwaVar2.b = floor;
        if (floor > 1280.0f) {
            kwaVar2.b = 1280.0f;
            kwaVar2.a = (float) Math.floor((1280.0f * f) / f2);
        }
        this.y = kwaVar2;
        return kwaVar2;
    }

    public final void a(MotionEvent motionEvent) {
        float x = motionEvent.getX();
        rj9 rj9Var = this.e;
        float translationX = ((x - rj9Var.getTranslationX()) - (getMeasuredWidth() / 2.0f)) / rj9Var.getScaleX();
        float y = ((motionEvent.getY() - rj9Var.getTranslationY()) - (getMeasuredHeight() / 2.0f)) / rj9Var.getScaleY();
        double d = translationX;
        double radians = (float) Math.toRadians(-rj9Var.getRotation());
        double d2 = y;
        float measuredWidth = (rj9Var.getMeasuredWidth() / 2.0f) + ((float) ((Math.cos(radians) * d) - (Math.sin(radians) * d2)));
        float measuredHeight = (rj9Var.getMeasuredHeight() / 2.0f) + ((float) ft8.d(radians, d2, Math.sin(radians) * d));
        MotionEvent obtain = MotionEvent.obtain(motionEvent);
        obtain.setLocation(measuredWidth, measuredHeight);
        rj9Var.e(obtain);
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
        rj9 rj9Var = this.e;
        nu6 nu6Var = this.d;
        if (nu6Var != null) {
            float f13 = nu6Var.c * 1.0f;
            int measuredWidth = rj9Var.getMeasuredWidth();
            int measuredHeight = rj9Var.getMeasuredHeight();
            if (measuredWidth != 0 && measuredHeight != 0) {
                int i = nu6Var.k;
                if (i == 90 || i == 270) {
                    measuredHeight = measuredWidth;
                    measuredWidth = measuredHeight;
                }
                float max = Math.max(f5 / ((int) (nu6Var.e * f9)), f6 / ((int) (nu6Var.f * f10)));
                f7 = f13 * max;
                float B = n4c.B(nu6Var.a, measuredWidth, f, max);
                float f14 = nu6Var.c;
                f2 += B * f14;
                f11 += nu6Var.b * measuredHeight * f * max * f14;
                f8 = nu6Var.d + i + f4;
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
        rj9Var.setScaleX(f12);
        rj9Var.setScaleY(f12);
        rj9Var.setTranslationX(f2);
        rj9Var.setTranslationY(f11);
        rj9Var.setRotation(f8);
        rj9Var.invalidate();
        invalidate();
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        nu6 nu6Var;
        int i = 0;
        if (view == this.e && (nu6Var = this.d) != null) {
            canvas.save();
            if (!this.n) {
                i = bm.m;
            }
            int currentActionBarHeight = a.getCurrentActionBarHeight() + i;
            int measuredWidth = view.getMeasuredWidth();
            int measuredHeight = view.getMeasuredHeight();
            int i2 = nu6Var.k;
            if (i2 == 90 || i2 == 270) {
                measuredHeight = measuredWidth;
                measuredWidth = measuredHeight;
            }
            int scaleX = (int) ((view.getScaleX() * (measuredWidth * nu6Var.e)) / nu6Var.c);
            int scaleY = (int) ((view.getScaleY() * (measuredHeight * nu6Var.f)) / nu6Var.c);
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

    public rj9 getRenderView() {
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
        rj9 rj9Var = this.e;
        int ceil = (int) Math.ceil((i5 - rj9Var.getMeasuredWidth()) / 2.0f);
        int measuredHeight = (i6 - rj9Var.getMeasuredHeight()) / 2;
        rj9Var.layout(ceil, measuredHeight, rj9Var.getMeasuredWidth() + ceil, rj9Var.getMeasuredHeight() + measuredHeight);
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
