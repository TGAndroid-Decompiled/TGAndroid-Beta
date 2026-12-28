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
public abstract class cs6 extends FrameLayout {
    public boolean H;
    public float I;
    public float J;
    public boolean K;
    public float L;
    public final ArrayList M;
    public final Rect N;
    public final int a;
    public final d4f b;
    public final js3 c;
    public final nu6 d;
    public final ui9 e;
    public final Bitmap f;
    public final int h;
    public final boolean n;
    public final FrameLayout r;
    public final TextView s;
    public final TextView w;
    public final b68 x;
    public uua y;

    public cs6(Context context, int i, Bitmap bitmap, Bitmap bitmap2, int i2, nu6 nu6Var) {
        super(context);
        qk8 qk8Var = (qk8) this;
        a68 yd3Var = new yd3(qk8Var, (byte) 26);
        this.M = new ArrayList();
        this.N = new Rect();
        this.a = i;
        this.n = context instanceof BubbleActivity;
        d4f d4fVar = new d4f();
        this.b = d4fVar;
        d4fVar.a = new q7i((byte) 22);
        js3 js3Var = new js3("MaskPaint", true);
        this.c = js3Var;
        this.d = nu6Var;
        this.f = bitmap;
        this.h = i2;
        i68 i68Var = new i68(getPaintingSize(), bitmap2, i2, null);
        i68Var.G = true;
        ui9 ui9Var = new ui9(context, i68Var, bitmap, null, null);
        this.e = ui9Var;
        ui9Var.setAlpha(0.0f);
        ui9Var.setDelegate(new ae3(qk8Var, (byte) 21));
        ui9Var.setUndoStore(d4fVar);
        ui9Var.setQueue(js3Var);
        ui9Var.setVisibility(4);
        ui9Var.setBrush(new Object());
        ui9Var.setBrushSize(yd3Var.get());
        ui9Var.setColor(-65536);
        addView(ui9Var, nqh.e(-1, -1, 51));
        b68 b68Var = new b68(context);
        this.x = b68Var;
        b68Var.b(0.05f, 1.0f);
        b68Var.setBrushWeight(yd3Var.get());
        b68Var.setRenderView(ui9Var);
        b68Var.setValueOverride(yd3Var);
        b68Var.setTranslationX(-nm.M(18.0f));
        b68Var.setAlpha(0.0f);
        addView(b68Var, nqh.c(-1.0f, -1));
        FrameLayout frameLayout = new FrameLayout(context);
        this.r = frameLayout;
        frameLayout.setAlpha(0.0f);
        frameLayout.setVisibility(8);
        addView(frameLayout, nqh.e(-1, 44, 80));
        TextView textView = new TextView(context);
        this.s = textView;
        textView.setTextSize(1, 15.0f);
        textView.setTypeface(nm.o());
        textView.setBackground(aje.d0(aje.q1(0.15f, -1), 3, -1));
        textView.setPadding(nm.M(28.0f), 0, nm.M(28.0f), 0);
        textView.setText(ki6.M0(2131752532, null).toUpperCase());
        textView.setTextColor(-1);
        textView.setGravity(17);
        TextView m = vs8.m(frameLayout, textView, nqh.d(-2, 44.0f, 3, -8.0f, 0.0f, 0.0f, 0.0f), context);
        this.w = m;
        du2.t(m, 1, 15.0f);
        int i3 = aje.ig;
        wu9 d0 = aje.d0(aje.q1(0.15f, aje.v0(null, i3, false)), 3, -1);
        yje K = cke.K(0.15f, i3);
        m.setBackground(d0);
        cke.j(m, d0, null, K, null);
        m.setPadding(nm.M(28.0f), 0, nm.M(28.0f), 0);
        m.setText(ki6.M0(2131745508, null).toUpperCase());
        cke.X(m, i3, null);
        m.setGravity(17);
        frameLayout.addView(m, nqh.d(-2, 44.0f, 5, 0.0f, 0.0f, -8.0f, 0.0f));
    }

    private uua getPaintingSize() {
        float f;
        float f2;
        uua uuaVar = this.y;
        if (uuaVar != null) {
            return uuaVar;
        }
        Bitmap bitmap = this.f;
        uua uuaVar2 = new uua(bitmap.getWidth(), bitmap.getHeight());
        uuaVar2.a = 1280.0f;
        float floor = (float) Math.floor((1280.0f * f2) / f);
        uuaVar2.b = floor;
        if (floor > 1280.0f) {
            uuaVar2.b = 1280.0f;
            uuaVar2.a = (float) Math.floor((1280.0f * f) / f2);
        }
        this.y = uuaVar2;
        return uuaVar2;
    }

    public final void a(MotionEvent motionEvent) {
        float x = motionEvent.getX();
        ui9 ui9Var = this.e;
        float translationX = ((x - ui9Var.getTranslationX()) - (getMeasuredWidth() / 2.0f)) / ui9Var.getScaleX();
        float y = ((motionEvent.getY() - ui9Var.getTranslationY()) - (getMeasuredHeight() / 2.0f)) / ui9Var.getScaleY();
        double d = translationX;
        double radians = (float) Math.toRadians(-ui9Var.getRotation());
        double d2 = y;
        float measuredWidth = (ui9Var.getMeasuredWidth() / 2.0f) + ((float) ((Math.cos(radians) * d) - (Math.sin(radians) * d2)));
        float measuredHeight = (ui9Var.getMeasuredHeight() / 2.0f) + ((float) vs8.d(radians, d2, Math.sin(radians) * d));
        MotionEvent obtain = MotionEvent.obtain(motionEvent);
        obtain.setLocation(measuredWidth, measuredHeight);
        ui9Var.e(obtain);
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
        ui9 ui9Var = this.e;
        nu6 nu6Var = this.d;
        if (nu6Var != null) {
            float f13 = nu6Var.c * 1.0f;
            int measuredWidth = ui9Var.getMeasuredWidth();
            int measuredHeight = ui9Var.getMeasuredHeight();
            if (measuredWidth != 0 && measuredHeight != 0) {
                int i = nu6Var.k;
                if (i == 90 || i == 270) {
                    measuredHeight = measuredWidth;
                    measuredWidth = measuredHeight;
                }
                float max = Math.max(f5 / ((int) (nu6Var.e * f9)), f6 / ((int) (nu6Var.f * f10)));
                f7 = f13 * max;
                float C = emb.C(nu6Var.a, measuredWidth, f, max);
                float f14 = nu6Var.c;
                f2 += C * f14;
                f11 += nu6Var.b * measuredHeight * f * max * f14;
                f8 = nu6Var.d + i + f4;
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
        ui9Var.setScaleX(f12);
        ui9Var.setScaleY(f12);
        ui9Var.setTranslationX(f2);
        ui9Var.setTranslationY(f11);
        ui9Var.setRotation(f8);
        ui9Var.invalidate();
        invalidate();
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        nu6 nu6Var;
        int i = 0;
        if (view == this.e && (nu6Var = this.d) != null) {
            canvas.save();
            if (!this.n) {
                i = nm.m;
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
            float ceil = ((float) Math.ceil((getMeasuredWidth() - scaleX) / 2.0f)) + this.I;
            float additionalBottom = (((getAdditionalBottom() + ((getMeasuredHeight() - currentActionBarHeight) - nm.M(48.0f))) - scaleY) / 2.0f) + nm.M(8.0f) + i + this.J;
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
            RectF rectF = nm.P;
            rectF.set((-c.getWidth()) / 2.0f, (-c.getHeight()) / 2.0f, c.getWidth() / 2.0f, c.getHeight() / 2.0f);
            canvas.drawBitmap(c, (Rect) null, rectF, new Paint(3));
            c.recycle();
            return createBitmap;
        }
        return c;
    }

    public ui9 getRenderView() {
        return this.e;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        int i5 = i3 - i;
        int i6 = i4 - i2;
        if (!this.n) {
            Typeface typeface = nm.a;
        }
        ui9 ui9Var = this.e;
        int ceil = (int) Math.ceil((i5 - ui9Var.getMeasuredWidth()) / 2.0f);
        int measuredHeight = (i6 - ui9Var.getMeasuredHeight()) / 2;
        ui9Var.layout(ceil, measuredHeight, ui9Var.getMeasuredWidth() + ceil, ui9Var.getMeasuredHeight() + measuredHeight);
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
        int i3 = nm.q.y;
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
            rect.set(0, (getMeasuredHeight() - measuredHeight) / 2, nm.M(20.0f), (getMeasuredHeight() + measuredHeight) / 2);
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
