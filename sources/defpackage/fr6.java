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
public abstract class fr6 extends FrameLayout {
    public boolean E;
    public float F;
    public float G;
    public boolean H;
    public float I;
    public final ArrayList J;
    public final Rect K;
    public final int a;
    public final rhc b;
    public final er3 c;
    public final zt6 d;
    public final si9 e;
    public final Bitmap f;
    public final int h;
    public final boolean n;
    public final FrameLayout r;
    public final TextView s;
    public final TextView w;
    public final b58 x;
    public cva y;

    public fr6(Context context, int i, Bitmap bitmap, Bitmap bitmap2, int i2, zt6 zt6Var) {
        super(context);
        dk8 dk8Var = (dk8) this;
        a58 so4Var = new so4(dk8Var, (byte) 14);
        this.J = new ArrayList();
        this.K = new Rect();
        this.a = i;
        this.n = context instanceof BubbleActivity;
        rhc rhcVar = new rhc();
        this.b = rhcVar;
        rhcVar.a = new edf((byte) 21);
        er3 er3Var = new er3("MaskPaint", true);
        this.c = er3Var;
        this.d = zt6Var;
        this.f = bitmap;
        this.h = i2;
        i58 i58Var = new i58(getPaintingSize(), bitmap2, i2, null);
        i58Var.G = true;
        si9 si9Var = new si9(context, i58Var, bitmap, null, null);
        this.e = si9Var;
        si9Var.setAlpha(0.0f);
        si9Var.setDelegate(new cv4(dk8Var));
        si9Var.setUndoStore(rhcVar);
        si9Var.setQueue(er3Var);
        si9Var.setVisibility(4);
        si9Var.setBrush(new Object());
        si9Var.setBrushSize(so4Var.get());
        si9Var.setColor(-65536);
        addView(si9Var, k1f.e(-1, -1, 51));
        b58 b58Var = new b58(context);
        this.x = b58Var;
        b58Var.b(0.05f, 1.0f);
        b58Var.setBrushWeight(so4Var.get());
        b58Var.setRenderView(si9Var);
        b58Var.setValueOverride(so4Var);
        b58Var.setTranslationX(-bm.M(18.0f));
        b58Var.setAlpha(0.0f);
        addView(b58Var, k1f.c(-1.0f, -1));
        FrameLayout frameLayout = new FrameLayout(context);
        this.r = frameLayout;
        frameLayout.setAlpha(0.0f);
        frameLayout.setVisibility(8);
        addView(frameLayout, k1f.e(-1, 44, 80));
        TextView textView = new TextView(context);
        this.s = textView;
        textView.setTextSize(1, 15.0f);
        textView.setTypeface(bm.o());
        textView.setBackground(nwb.f0(nwb.r1(0.15f, -1), 3, -1));
        textView.setPadding(bm.M(28.0f), 0, bm.M(28.0f), 0);
        textView.setText(kh6.M0(2131752563, null).toUpperCase());
        textView.setTextColor(-1);
        textView.setGravity(17);
        TextView l = js8.l(frameLayout, textView, k1f.d(-2, 44.0f, 3, -8.0f, 0.0f, 0.0f, 0.0f), context);
        this.w = l;
        lu2.s(l, 1, 15.0f);
        int i3 = nwb.og;
        pg0 f0 = nwb.f0(nwb.r1(0.15f, nwb.x0(null, i3, false)), 3, -1);
        hxb K = lxb.K(0.15f, i3);
        l.setBackground(f0);
        lxb.j(l, f0, null, K, null);
        l.setPadding(bm.M(28.0f), 0, bm.M(28.0f), 0);
        l.setText(kh6.M0(2131745610, null).toUpperCase());
        lxb.X(l, i3, null);
        l.setGravity(17);
        frameLayout.addView(l, k1f.d(-2, 44.0f, 5, 0.0f, 0.0f, -8.0f, 0.0f));
    }

    private cva getPaintingSize() {
        float f;
        float f2;
        cva cvaVar = this.y;
        if (cvaVar != null) {
            return cvaVar;
        }
        Bitmap bitmap = this.f;
        cva cvaVar2 = new cva(bitmap.getWidth(), bitmap.getHeight());
        cvaVar2.a = 1280.0f;
        float floor = (float) Math.floor((1280.0f * f2) / f);
        cvaVar2.b = floor;
        if (floor > 1280.0f) {
            cvaVar2.b = 1280.0f;
            cvaVar2.a = (float) Math.floor((1280.0f * f) / f2);
        }
        this.y = cvaVar2;
        return cvaVar2;
    }

    public final void a(MotionEvent motionEvent) {
        float x = motionEvent.getX();
        si9 si9Var = this.e;
        float translationX = ((x - si9Var.getTranslationX()) - (getMeasuredWidth() / 2.0f)) / si9Var.getScaleX();
        float y = ((motionEvent.getY() - si9Var.getTranslationY()) - (getMeasuredHeight() / 2.0f)) / si9Var.getScaleY();
        double d = translationX;
        double radians = (float) Math.toRadians(-si9Var.getRotation());
        double d2 = y;
        float measuredWidth = (si9Var.getMeasuredWidth() / 2.0f) + ((float) ((Math.cos(radians) * d) - (Math.sin(radians) * d2)));
        float measuredHeight = (si9Var.getMeasuredHeight() / 2.0f) + ((float) js8.d(radians, d2, Math.sin(radians) * d));
        MotionEvent obtain = MotionEvent.obtain(motionEvent);
        obtain.setLocation(measuredWidth, measuredHeight);
        si9Var.e(obtain);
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
        si9 si9Var = this.e;
        zt6 zt6Var = this.d;
        if (zt6Var != null) {
            float f13 = zt6Var.c * 1.0f;
            int measuredWidth = si9Var.getMeasuredWidth();
            int measuredHeight = si9Var.getMeasuredHeight();
            if (measuredWidth != 0 && measuredHeight != 0) {
                int i = zt6Var.k;
                if (i == 90 || i == 270) {
                    measuredHeight = measuredWidth;
                    measuredWidth = measuredHeight;
                }
                float max = Math.max(f5 / ((int) (zt6Var.e * f9)), f6 / ((int) (zt6Var.f * f10)));
                f7 = f13 * max;
                float C = kwb.C(zt6Var.a, measuredWidth, f, max);
                float f14 = zt6Var.c;
                f2 += C * f14;
                f11 += zt6Var.b * measuredHeight * f * max * f14;
                f8 = zt6Var.d + i + f4;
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
        si9Var.setScaleX(f12);
        si9Var.setScaleY(f12);
        si9Var.setTranslationX(f2);
        si9Var.setTranslationY(f11);
        si9Var.setRotation(f8);
        si9Var.invalidate();
        invalidate();
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        zt6 zt6Var;
        int i = 0;
        if (view == this.e && (zt6Var = this.d) != null) {
            canvas.save();
            if (!this.n) {
                i = bm.m;
            }
            int currentActionBarHeight = a.getCurrentActionBarHeight() + i;
            int measuredWidth = view.getMeasuredWidth();
            int measuredHeight = view.getMeasuredHeight();
            int i2 = zt6Var.k;
            if (i2 == 90 || i2 == 270) {
                measuredHeight = measuredWidth;
                measuredWidth = measuredHeight;
            }
            int scaleX = (int) ((view.getScaleX() * (measuredWidth * zt6Var.e)) / zt6Var.c);
            int scaleY = (int) ((view.getScaleY() * (measuredHeight * zt6Var.f)) / zt6Var.c);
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

    public si9 getRenderView() {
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
        si9 si9Var = this.e;
        int ceil = (int) Math.ceil((i5 - si9Var.getMeasuredWidth()) / 2.0f);
        int measuredHeight = (i6 - si9Var.getMeasuredHeight()) / 2;
        si9Var.layout(ceil, measuredHeight, si9Var.getMeasuredWidth() + ceil, si9Var.getMeasuredHeight() + measuredHeight);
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
