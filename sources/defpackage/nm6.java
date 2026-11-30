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
public abstract class nm6 extends FrameLayout {
    public boolean E;
    public float F;
    public float G;
    public boolean H;
    public float I;
    public final ArrayList J;
    public final Rect K;
    public final int a;
    public final sbc b;
    public final ep3 c;
    public final jp6 d;
    public final xc9 e;
    public final Bitmap f;
    public final int h;
    public final boolean n;
    public final FrameLayout r;
    public final TextView s;
    public final TextView w;
    public final dz7 x;
    public cpa y;

    public nm6(Context context, int i, Bitmap bitmap, Bitmap bitmap2, int i2, jp6 jp6Var) {
        super(context);
        ge8 ge8Var = (ge8) this;
        cz7 ui4Var = new ui4(ge8Var, (byte) 12);
        this.J = new ArrayList();
        this.K = new Rect();
        this.a = i;
        this.n = context instanceof BubbleActivity;
        sbc sbcVar = new sbc();
        this.b = sbcVar;
        sbcVar.a = new w6f((byte) 21);
        ep3 ep3Var = new ep3("MaskPaint", true);
        this.c = ep3Var;
        this.d = jp6Var;
        this.f = bitmap;
        this.h = i2;
        kz7 kz7Var = new kz7(getPaintingSize(), bitmap2, i2, null);
        kz7Var.G = true;
        xc9 xc9Var = new xc9(context, kz7Var, bitmap, null, null);
        this.e = xc9Var;
        xc9Var.setAlpha(0.0f);
        xc9Var.setDelegate(new jj3(ge8Var, (byte) 19));
        xc9Var.setUndoStore(sbcVar);
        xc9Var.setQueue(ep3Var);
        xc9Var.setVisibility(4);
        xc9Var.setBrush(new Object());
        xc9Var.setBrushSize(ui4Var.get());
        xc9Var.setColor(-65536);
        addView(xc9Var, que.e(-1, -1, 51));
        dz7 dz7Var = new dz7(context);
        this.x = dz7Var;
        dz7Var.b(0.05f, 1.0f);
        dz7Var.setBrushWeight(ui4Var.get());
        dz7Var.setRenderView(xc9Var);
        dz7Var.setValueOverride(ui4Var);
        dz7Var.setTranslationX(-gl.M(18.0f));
        dz7Var.setAlpha(0.0f);
        addView(dz7Var, que.c(-1.0f, -1));
        FrameLayout frameLayout = new FrameLayout(context);
        this.r = frameLayout;
        frameLayout.setAlpha(0.0f);
        frameLayout.setVisibility(8);
        addView(frameLayout, que.e(-1, 44, 80));
        TextView textView = new TextView(context);
        this.s = textView;
        textView.setTextSize(1, 15.0f);
        textView.setTypeface(gl.o());
        textView.setBackground(pqb.f0(pqb.p1(0.15f, -1), 3, -1));
        textView.setPadding(gl.M(28.0f), 0, gl.M(28.0f), 0);
        textView.setText(sc6.M0(2131752562, null).toUpperCase());
        textView.setTextColor(-1);
        textView.setGravity(17);
        TextView l = km8.l(frameLayout, textView, que.d(-2, 44.0f, 3, -8.0f, 0.0f, 0.0f, 0.0f), context);
        this.w = l;
        ks2.t(l, 1, 15.0f);
        int i3 = pqb.qg;
        hf0 f0 = pqb.f0(pqb.p1(0.15f, pqb.w0(null, i3, false)), 3, -1);
        jrb K = nrb.K(0.15f, i3);
        l.setBackground(f0);
        nrb.j(l, f0, null, K, null);
        l.setPadding(gl.M(28.0f), 0, gl.M(28.0f), 0);
        l.setText(sc6.M0(2131745666, null).toUpperCase());
        nrb.X(l, i3, null);
        l.setGravity(17);
        frameLayout.addView(l, que.d(-2, 44.0f, 5, 0.0f, 0.0f, -8.0f, 0.0f));
    }

    private cpa getPaintingSize() {
        float f;
        float f2;
        cpa cpaVar = this.y;
        if (cpaVar != null) {
            return cpaVar;
        }
        Bitmap bitmap = this.f;
        cpa cpaVar2 = new cpa(bitmap.getWidth(), bitmap.getHeight());
        cpaVar2.a = 1280.0f;
        float floor = (float) Math.floor((1280.0f * f2) / f);
        cpaVar2.b = floor;
        if (floor > 1280.0f) {
            cpaVar2.b = 1280.0f;
            cpaVar2.a = (float) Math.floor((1280.0f * f) / f2);
        }
        this.y = cpaVar2;
        return cpaVar2;
    }

    public final void a(MotionEvent motionEvent) {
        float x = motionEvent.getX();
        xc9 xc9Var = this.e;
        float translationX = ((x - xc9Var.getTranslationX()) - (getMeasuredWidth() / 2.0f)) / xc9Var.getScaleX();
        float y = ((motionEvent.getY() - xc9Var.getTranslationY()) - (getMeasuredHeight() / 2.0f)) / xc9Var.getScaleY();
        double d = translationX;
        double radians = (float) Math.toRadians(-xc9Var.getRotation());
        double d2 = y;
        float measuredWidth = (xc9Var.getMeasuredWidth() / 2.0f) + ((float) ((Math.cos(radians) * d) - (Math.sin(radians) * d2)));
        float measuredHeight = (xc9Var.getMeasuredHeight() / 2.0f) + ((float) km8.d(radians, d2, Math.sin(radians) * d));
        MotionEvent obtain = MotionEvent.obtain(motionEvent);
        obtain.setLocation(measuredWidth, measuredHeight);
        xc9Var.e(obtain);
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
        xc9 xc9Var = this.e;
        jp6 jp6Var = this.d;
        if (jp6Var != null) {
            float f13 = jp6Var.c * 1.0f;
            int measuredWidth = xc9Var.getMeasuredWidth();
            int measuredHeight = xc9Var.getMeasuredHeight();
            if (measuredWidth != 0 && measuredHeight != 0) {
                int i = jp6Var.k;
                if (i == 90 || i == 270) {
                    measuredHeight = measuredWidth;
                    measuredWidth = measuredHeight;
                }
                float max = Math.max(f5 / ((int) (jp6Var.e * f9)), f6 / ((int) (jp6Var.f * f10)));
                f7 = f13 * max;
                float C = mqb.C(jp6Var.a, measuredWidth, f, max);
                float f14 = jp6Var.c;
                f2 += C * f14;
                f11 += jp6Var.b * measuredHeight * f * max * f14;
                f8 = jp6Var.d + i + f4;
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
        xc9Var.setScaleX(f12);
        xc9Var.setScaleY(f12);
        xc9Var.setTranslationX(f2);
        xc9Var.setTranslationY(f11);
        xc9Var.setRotation(f8);
        xc9Var.invalidate();
        invalidate();
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        jp6 jp6Var;
        int i = 0;
        if (view == this.e && (jp6Var = this.d) != null) {
            canvas.save();
            if (!this.n) {
                i = gl.m;
            }
            int currentActionBarHeight = a.getCurrentActionBarHeight() + i;
            int measuredWidth = view.getMeasuredWidth();
            int measuredHeight = view.getMeasuredHeight();
            int i2 = jp6Var.k;
            if (i2 == 90 || i2 == 270) {
                measuredHeight = measuredWidth;
                measuredWidth = measuredHeight;
            }
            int scaleX = (int) ((view.getScaleX() * (measuredWidth * jp6Var.e)) / jp6Var.c);
            int scaleY = (int) ((view.getScaleY() * (measuredHeight * jp6Var.f)) / jp6Var.c);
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

    public xc9 getRenderView() {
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
        xc9 xc9Var = this.e;
        int ceil = (int) Math.ceil((i5 - xc9Var.getMeasuredWidth()) / 2.0f);
        int measuredHeight = (i6 - xc9Var.getMeasuredHeight()) / 2;
        xc9Var.layout(ceil, measuredHeight, xc9Var.getMeasuredWidth() + ceil, xc9Var.getMeasuredHeight() + measuredHeight);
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
