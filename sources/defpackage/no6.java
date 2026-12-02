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
    public final gec b;
    public final aq3 c;
    public final jr6 d;
    public final jf9 e;
    public final Bitmap f;
    public final int h;
    public final boolean n;
    public final FrameLayout r;
    public final TextView s;
    public final TextView w;
    public final p18 x;
    public qra y;

    public no6(Context context, int i, Bitmap bitmap, Bitmap bitmap2, int i2, jr6 jr6Var) {
        super(context);
        tg8 tg8Var = (tg8) this;
        o18 li4Var = new li4(tg8Var, (byte) 14);
        this.J = new ArrayList();
        this.K = new Rect();
        this.a = i;
        this.n = context instanceof BubbleActivity;
        gec gecVar = new gec();
        this.b = gecVar;
        gecVar.a = new r9f((byte) 21);
        aq3 aq3Var = new aq3("MaskPaint", true);
        this.c = aq3Var;
        this.d = jr6Var;
        this.f = bitmap;
        this.h = i2;
        w18 w18Var = new w18(getPaintingSize(), bitmap2, i2, null);
        w18Var.G = true;
        jf9 jf9Var = new jf9(context, w18Var, bitmap, null, null);
        this.e = jf9Var;
        jf9Var.setAlpha(0.0f);
        jf9Var.setDelegate(new eo3(tg8Var, (byte) 18));
        jf9Var.setUndoStore(gecVar);
        jf9Var.setQueue(aq3Var);
        jf9Var.setVisibility(4);
        jf9Var.setBrush(new Object());
        jf9Var.setBrushSize(li4Var.get());
        jf9Var.setColor(-65536);
        addView(jf9Var, vxe.e(-1, -1, 51));
        p18 p18Var = new p18(context);
        this.x = p18Var;
        p18Var.b(0.05f, 1.0f);
        p18Var.setBrushWeight(li4Var.get());
        p18Var.setRenderView(jf9Var);
        p18Var.setValueOverride(li4Var);
        p18Var.setTranslationX(-gl.M(18.0f));
        p18Var.setAlpha(0.0f);
        addView(p18Var, vxe.c(-1.0f, -1));
        FrameLayout frameLayout = new FrameLayout(context);
        this.r = frameLayout;
        frameLayout.setAlpha(0.0f);
        frameLayout.setVisibility(8);
        addView(frameLayout, vxe.e(-1, 44, 80));
        TextView textView = new TextView(context);
        this.s = textView;
        textView.setTextSize(1, 15.0f);
        textView.setTypeface(gl.o());
        textView.setBackground(etb.f0(etb.p1(0.15f, -1), 3, -1));
        textView.setPadding(gl.M(28.0f), 0, gl.M(28.0f), 0);
        textView.setText(ue6.M0(2131752562, null).toUpperCase());
        textView.setTextColor(-1);
        textView.setGravity(17);
        TextView l = zo8.l(frameLayout, textView, vxe.d(-2, 44.0f, 3, -8.0f, 0.0f, 0.0f, 0.0f), context);
        this.w = l;
        et2.s(l, 1, 15.0f);
        int i3 = etb.qg;
        rf0 f0 = etb.f0(etb.p1(0.15f, etb.w0(null, i3, false)), 3, -1);
        ytb K = cub.K(0.15f, i3);
        l.setBackground(f0);
        cub.j(l, f0, null, K, null);
        l.setPadding(gl.M(28.0f), 0, gl.M(28.0f), 0);
        l.setText(ue6.M0(2131745661, null).toUpperCase());
        cub.X(l, i3, null);
        l.setGravity(17);
        frameLayout.addView(l, vxe.d(-2, 44.0f, 5, 0.0f, 0.0f, -8.0f, 0.0f));
    }

    private qra getPaintingSize() {
        float f;
        float f2;
        qra qraVar = this.y;
        if (qraVar != null) {
            return qraVar;
        }
        Bitmap bitmap = this.f;
        qra qraVar2 = new qra(bitmap.getWidth(), bitmap.getHeight());
        qraVar2.a = 1280.0f;
        float floor = (float) Math.floor((1280.0f * f2) / f);
        qraVar2.b = floor;
        if (floor > 1280.0f) {
            qraVar2.b = 1280.0f;
            qraVar2.a = (float) Math.floor((1280.0f * f) / f2);
        }
        this.y = qraVar2;
        return qraVar2;
    }

    public final void a(MotionEvent motionEvent) {
        float x = motionEvent.getX();
        jf9 jf9Var = this.e;
        float translationX = ((x - jf9Var.getTranslationX()) - (getMeasuredWidth() / 2.0f)) / jf9Var.getScaleX();
        float y = ((motionEvent.getY() - jf9Var.getTranslationY()) - (getMeasuredHeight() / 2.0f)) / jf9Var.getScaleY();
        double d = translationX;
        double radians = (float) Math.toRadians(-jf9Var.getRotation());
        double d2 = y;
        float measuredWidth = (jf9Var.getMeasuredWidth() / 2.0f) + ((float) ((Math.cos(radians) * d) - (Math.sin(radians) * d2)));
        float measuredHeight = (jf9Var.getMeasuredHeight() / 2.0f) + ((float) zo8.d(radians, d2, Math.sin(radians) * d));
        MotionEvent obtain = MotionEvent.obtain(motionEvent);
        obtain.setLocation(measuredWidth, measuredHeight);
        jf9Var.e(obtain);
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
        jf9 jf9Var = this.e;
        jr6 jr6Var = this.d;
        if (jr6Var != null) {
            float f13 = jr6Var.c * 1.0f;
            int measuredWidth = jf9Var.getMeasuredWidth();
            int measuredHeight = jf9Var.getMeasuredHeight();
            if (measuredWidth != 0 && measuredHeight != 0) {
                int i = jr6Var.k;
                if (i == 90 || i == 270) {
                    measuredHeight = measuredWidth;
                    measuredWidth = measuredHeight;
                }
                float max = Math.max(f5 / ((int) (jr6Var.e * f9)), f6 / ((int) (jr6Var.f * f10)));
                f7 = f13 * max;
                float C = psb.C(jr6Var.a, measuredWidth, f, max);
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
        jf9Var.setScaleX(f12);
        jf9Var.setScaleY(f12);
        jf9Var.setTranslationX(f2);
        jf9Var.setTranslationY(f11);
        jf9Var.setRotation(f8);
        jf9Var.invalidate();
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

    public jf9 getRenderView() {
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
        jf9 jf9Var = this.e;
        int ceil = (int) Math.ceil((i5 - jf9Var.getMeasuredWidth()) / 2.0f);
        int measuredHeight = (i6 - jf9Var.getMeasuredHeight()) / 2;
        jf9Var.layout(ceil, measuredHeight, jf9Var.getMeasuredWidth() + ceil, jf9Var.getMeasuredHeight() + measuredHeight);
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
