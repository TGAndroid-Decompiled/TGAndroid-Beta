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
public abstract class no6 extends FrameLayout {
    public boolean E;
    public float F;
    public float G;
    public boolean H;
    public float I;
    public final ArrayList J;
    public final Rect K;
    public final int a;
    public final bec b;
    public final aq3 c;
    public final jr6 d;
    public final ff9 e;
    public final Bitmap f;
    public final int h;
    public final boolean n;
    public final FrameLayout r;
    public final TextView s;
    public final TextView w;
    public final l18 x;
    public mra y;

    public no6(Context context, int i, Bitmap bitmap, Bitmap bitmap2, int i2, jr6 jr6Var) {
        super(context);
        pg8 pg8Var = (pg8) this;
        k18 li4Var = new li4(pg8Var, (byte) 14);
        this.J = new ArrayList();
        this.K = new Rect();
        this.a = i;
        this.n = context instanceof BubbleActivity;
        bec becVar = new bec();
        this.b = becVar;
        becVar.a = new n9f((byte) 21);
        aq3 aq3Var = new aq3("MaskPaint", true);
        this.c = aq3Var;
        this.d = jr6Var;
        this.f = bitmap;
        this.h = i2;
        s18 s18Var = new s18(getPaintingSize(), bitmap2, i2, null);
        s18Var.G = true;
        ff9 ff9Var = new ff9(context, s18Var, bitmap, null, null);
        this.e = ff9Var;
        ff9Var.setAlpha(0.0f);
        ff9Var.setDelegate(new eo3(pg8Var, (byte) 18));
        ff9Var.setUndoStore(becVar);
        ff9Var.setQueue(aq3Var);
        ff9Var.setVisibility(4);
        ff9Var.setBrush(new Object());
        ff9Var.setBrushSize(li4Var.get());
        ff9Var.setColor(-65536);
        addView(ff9Var, rxe.e(-1, -1, 51));
        l18 l18Var = new l18(context);
        this.x = l18Var;
        l18Var.b(0.05f, 1.0f);
        l18Var.setBrushWeight(li4Var.get());
        l18Var.setRenderView(ff9Var);
        l18Var.setValueOverride(li4Var);
        l18Var.setTranslationX(-gl.M(18.0f));
        l18Var.setAlpha(0.0f);
        addView(l18Var, rxe.c(-1.0f, -1));
        FrameLayout frameLayout = new FrameLayout(context);
        this.r = frameLayout;
        frameLayout.setAlpha(0.0f);
        frameLayout.setVisibility(8);
        addView(frameLayout, rxe.e(-1, 44, 80));
        TextView textView = new TextView(context);
        this.s = textView;
        textView.setTextSize(1, 15.0f);
        textView.setTypeface(gl.o());
        textView.setBackground(zsb.f0(zsb.p1(0.15f, -1), 3, -1));
        textView.setPadding(gl.M(28.0f), 0, gl.M(28.0f), 0);
        textView.setText(ue6.M0(2131752562, null).toUpperCase());
        textView.setTextColor(-1);
        textView.setGravity(17);
        TextView l = vo8.l(frameLayout, textView, rxe.d(-2, 44.0f, 3, -8.0f, 0.0f, 0.0f, 0.0f), context);
        this.w = l;
        et2.s(l, 1, 15.0f);
        int i3 = zsb.qg;
        rf0 f0 = zsb.f0(zsb.p1(0.15f, zsb.w0(null, i3, false)), 3, -1);
        ttb K = xtb.K(0.15f, i3);
        l.setBackground(f0);
        xtb.j(l, f0, null, K, null);
        l.setPadding(gl.M(28.0f), 0, gl.M(28.0f), 0);
        l.setText(ue6.M0(2131745666, null).toUpperCase());
        xtb.X(l, i3, null);
        l.setGravity(17);
        frameLayout.addView(l, rxe.d(-2, 44.0f, 5, 0.0f, 0.0f, -8.0f, 0.0f));
    }

    private mra getPaintingSize() {
        float f;
        float f2;
        mra mraVar = this.y;
        if (mraVar != null) {
            return mraVar;
        }
        Bitmap bitmap = this.f;
        mra mraVar2 = new mra(bitmap.getWidth(), bitmap.getHeight());
        mraVar2.a = 1280.0f;
        float floor = (float) Math.floor((1280.0f * f2) / f);
        mraVar2.b = floor;
        if (floor > 1280.0f) {
            mraVar2.b = 1280.0f;
            mraVar2.a = (float) Math.floor((1280.0f * f) / f2);
        }
        this.y = mraVar2;
        return mraVar2;
    }

    public final void a(MotionEvent motionEvent) {
        float x = motionEvent.getX();
        ff9 ff9Var = this.e;
        float translationX = ((x - ff9Var.getTranslationX()) - (getMeasuredWidth() / 2.0f)) / ff9Var.getScaleX();
        float y = ((motionEvent.getY() - ff9Var.getTranslationY()) - (getMeasuredHeight() / 2.0f)) / ff9Var.getScaleY();
        double d = translationX;
        double radians = (float) Math.toRadians(-ff9Var.getRotation());
        double d2 = y;
        float measuredWidth = (ff9Var.getMeasuredWidth() / 2.0f) + ((float) ((Math.cos(radians) * d) - (Math.sin(radians) * d2)));
        float measuredHeight = (ff9Var.getMeasuredHeight() / 2.0f) + ((float) vo8.d(radians, d2, Math.sin(radians) * d));
        MotionEvent obtain = MotionEvent.obtain(motionEvent);
        obtain.setLocation(measuredWidth, measuredHeight);
        ff9Var.e(obtain);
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
        ff9 ff9Var = this.e;
        jr6 jr6Var = this.d;
        if (jr6Var != null) {
            float f13 = jr6Var.c * 1.0f;
            int measuredWidth = ff9Var.getMeasuredWidth();
            int measuredHeight = ff9Var.getMeasuredHeight();
            if (measuredWidth != 0 && measuredHeight != 0) {
                int i = jr6Var.k;
                if (i == 90 || i == 270) {
                    measuredHeight = measuredWidth;
                    measuredWidth = measuredHeight;
                }
                float max = Math.max(f5 / ((int) (jr6Var.e * f9)), f6 / ((int) (jr6Var.f * f10)));
                f7 = f13 * max;
                float C = ksb.C(jr6Var.a, measuredWidth, f, max);
                float f14 = jr6Var.c;
                f2 += C * f14;
                f11 += jr6Var.b * measuredHeight * f * max * f14;
                f8 = jr6Var.d + i + f4;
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
        ff9Var.setScaleX(f12);
        ff9Var.setScaleY(f12);
        ff9Var.setTranslationX(f2);
        ff9Var.setTranslationY(f11);
        ff9Var.setRotation(f8);
        ff9Var.invalidate();
        invalidate();
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        jr6 jr6Var;
        int i = 0;
        if (view == this.e && (jr6Var = this.d) != null) {
            canvas.save();
            if (!this.n) {
                i = gl.m;
            }
            int currentActionBarHeight = a.getCurrentActionBarHeight() + i;
            int measuredWidth = view.getMeasuredWidth();
            int measuredHeight = view.getMeasuredHeight();
            int i2 = jr6Var.k;
            if (i2 == 90 || i2 == 270) {
                measuredHeight = measuredWidth;
                measuredWidth = measuredHeight;
            }
            int scaleX = (int) ((view.getScaleX() * (measuredWidth * jr6Var.e)) / jr6Var.c);
            int scaleY = (int) ((view.getScaleY() * (measuredHeight * jr6Var.f)) / jr6Var.c);
            float ceil = ((float) Math.ceil((getMeasuredWidth() - scaleX) / 2.0f)) + this.F;
            float additionalBottom = (((getAdditionalBottom() + ((getMeasuredHeight() - currentActionBarHeight) - gl.M(48.0f))) - scaleY) / 2.0f) + gl.M(8.0f) + i + this.G;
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
            RectF rectF = gl.P;
            rectF.set((-c.getWidth()) / 2.0f, (-c.getHeight()) / 2.0f, c.getWidth() / 2.0f, c.getHeight() / 2.0f);
            canvas.drawBitmap(c, (Rect) null, rectF, new Paint(3));
            c.recycle();
            return createBitmap;
        }
        return c;
    }

    public ff9 getRenderView() {
        return this.e;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        int i5 = i3 - i;
        int i6 = i4 - i2;
        if (!this.n) {
            Typeface typeface = gl.a;
        }
        ff9 ff9Var = this.e;
        int ceil = (int) Math.ceil((i5 - ff9Var.getMeasuredWidth()) / 2.0f);
        int measuredHeight = (i6 - ff9Var.getMeasuredHeight()) / 2;
        ff9Var.layout(ceil, measuredHeight, ff9Var.getMeasuredWidth() + ceil, ff9Var.getMeasuredHeight() + measuredHeight);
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
        int i3 = gl.q.y;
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
            rect.set(0, (getMeasuredHeight() - measuredHeight) / 2, gl.M(20.0f), (getMeasuredHeight() + measuredHeight) / 2);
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
