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
public abstract class ip6 extends FrameLayout {
    public boolean E;
    public float F;
    public float G;
    public boolean H;
    public float I;
    public final ArrayList J;
    public final Rect K;
    public final int a;
    public final bfc b;
    public final wq3 c;
    public final es6 d;
    public final zf9 e;
    public final Bitmap f;
    public final int h;
    public final boolean n;
    public final FrameLayout r;
    public final TextView s;
    public final TextView w;
    public final f28 x;
    public gsa y;

    public ip6(Context context, int i, Bitmap bitmap, Bitmap bitmap2, int i2, es6 es6Var) {
        super(context);
        jh8 jh8Var = (jh8) this;
        e28 gj4Var = new gj4(jh8Var, (byte) 14);
        this.J = new ArrayList();
        this.K = new Rect();
        this.a = i;
        this.n = context instanceof BubbleActivity;
        bfc bfcVar = new bfc();
        this.b = bfcVar;
        bfcVar.a = new qaf((byte) 21);
        wq3 wq3Var = new wq3("MaskPaint", true);
        this.c = wq3Var;
        this.d = es6Var;
        this.f = bitmap;
        this.h = i2;
        m28 m28Var = new m28(getPaintingSize(), bitmap2, i2, null);
        m28Var.G = true;
        zf9 zf9Var = new zf9(context, m28Var, bitmap, null, null);
        this.e = zf9Var;
        zf9Var.setAlpha(0.0f);
        zf9Var.setDelegate(new ap3(jh8Var, (byte) 16));
        zf9Var.setUndoStore(bfcVar);
        zf9Var.setQueue(wq3Var);
        zf9Var.setVisibility(4);
        zf9Var.setBrush(new Object());
        zf9Var.setBrushSize(gj4Var.get());
        zf9Var.setColor(-65536);
        addView(zf9Var, sye.e(-1, -1, 51));
        f28 f28Var = new f28(context);
        this.x = f28Var;
        f28Var.b(0.05f, 1.0f);
        f28Var.setBrushWeight(gj4Var.get());
        f28Var.setRenderView(zf9Var);
        f28Var.setValueOverride(gj4Var);
        f28Var.setTranslationX(-pl.M(18.0f));
        f28Var.setAlpha(0.0f);
        addView(f28Var, sye.c(-1.0f, -1));
        FrameLayout frameLayout = new FrameLayout(context);
        this.r = frameLayout;
        frameLayout.setAlpha(0.0f);
        frameLayout.setVisibility(8);
        addView(frameLayout, sye.e(-1, 44, 80));
        TextView textView = new TextView(context);
        this.s = textView;
        textView.setTextSize(1, 15.0f);
        textView.setTypeface(pl.o());
        textView.setBackground(wtb.f0(wtb.p1(0.15f, -1), 3, -1));
        textView.setPadding(pl.M(28.0f), 0, pl.M(28.0f), 0);
        textView.setText(qf6.M0(2131752562, null).toUpperCase());
        textView.setTextColor(-1);
        textView.setGravity(17);
        TextView l = op8.l(frameLayout, textView, sye.d(-2, 44.0f, 3, -8.0f, 0.0f, 0.0f, 0.0f), context);
        this.w = l;
        zt2.s(l, 1, 15.0f);
        int i3 = wtb.qg;
        fg0 f0 = wtb.f0(wtb.p1(0.15f, wtb.w0(null, i3, false)), 3, -1);
        qub K = uub.K(0.15f, i3);
        l.setBackground(f0);
        uub.j(l, f0, null, K, null);
        l.setPadding(pl.M(28.0f), 0, pl.M(28.0f), 0);
        l.setText(qf6.M0(2131745659, null).toUpperCase());
        uub.X(l, i3, null);
        l.setGravity(17);
        frameLayout.addView(l, sye.d(-2, 44.0f, 5, 0.0f, 0.0f, -8.0f, 0.0f));
    }

    private gsa getPaintingSize() {
        float f;
        float f2;
        gsa gsaVar = this.y;
        if (gsaVar != null) {
            return gsaVar;
        }
        Bitmap bitmap = this.f;
        gsa gsaVar2 = new gsa(bitmap.getWidth(), bitmap.getHeight());
        gsaVar2.a = 1280.0f;
        float floor = (float) Math.floor((1280.0f * f2) / f);
        gsaVar2.b = floor;
        if (floor > 1280.0f) {
            gsaVar2.b = 1280.0f;
            gsaVar2.a = (float) Math.floor((1280.0f * f) / f2);
        }
        this.y = gsaVar2;
        return gsaVar2;
    }

    public final void a(MotionEvent motionEvent) {
        float x = motionEvent.getX();
        zf9 zf9Var = this.e;
        float translationX = ((x - zf9Var.getTranslationX()) - (getMeasuredWidth() / 2.0f)) / zf9Var.getScaleX();
        float y = ((motionEvent.getY() - zf9Var.getTranslationY()) - (getMeasuredHeight() / 2.0f)) / zf9Var.getScaleY();
        double d = translationX;
        double radians = (float) Math.toRadians(-zf9Var.getRotation());
        double d2 = y;
        float measuredWidth = (zf9Var.getMeasuredWidth() / 2.0f) + ((float) ((Math.cos(radians) * d) - (Math.sin(radians) * d2)));
        float measuredHeight = (zf9Var.getMeasuredHeight() / 2.0f) + ((float) op8.d(radians, d2, Math.sin(radians) * d));
        MotionEvent obtain = MotionEvent.obtain(motionEvent);
        obtain.setLocation(measuredWidth, measuredHeight);
        zf9Var.e(obtain);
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
        zf9 zf9Var = this.e;
        es6 es6Var = this.d;
        if (es6Var != null) {
            float f13 = es6Var.c * 1.0f;
            int measuredWidth = zf9Var.getMeasuredWidth();
            int measuredHeight = zf9Var.getMeasuredHeight();
            if (measuredWidth != 0 && measuredHeight != 0) {
                int i = es6Var.k;
                if (i == 90 || i == 270) {
                    measuredHeight = measuredWidth;
                    measuredWidth = measuredHeight;
                }
                float max = Math.max(f5 / ((int) (es6Var.e * f9)), f6 / ((int) (es6Var.f * f10)));
                f7 = f13 * max;
                float B = zzb.B(es6Var.a, measuredWidth, f, max);
                float f14 = es6Var.c;
                f2 += B * f14;
                f11 += es6Var.b * measuredHeight * f * max * f14;
                f8 = es6Var.d + i + f4;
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
        zf9Var.setScaleX(f12);
        zf9Var.setScaleY(f12);
        zf9Var.setTranslationX(f2);
        zf9Var.setTranslationY(f11);
        zf9Var.setRotation(f8);
        zf9Var.invalidate();
        invalidate();
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        es6 es6Var;
        int i = 0;
        if (view == this.e && (es6Var = this.d) != null) {
            canvas.save();
            if (!this.n) {
                i = pl.m;
            }
            int currentActionBarHeight = a.getCurrentActionBarHeight() + i;
            int measuredWidth = view.getMeasuredWidth();
            int measuredHeight = view.getMeasuredHeight();
            int i2 = es6Var.k;
            if (i2 == 90 || i2 == 270) {
                measuredHeight = measuredWidth;
                measuredWidth = measuredHeight;
            }
            int scaleX = (int) ((view.getScaleX() * (measuredWidth * es6Var.e)) / es6Var.c);
            int scaleY = (int) ((view.getScaleY() * (measuredHeight * es6Var.f)) / es6Var.c);
            float ceil = ((float) Math.ceil((getMeasuredWidth() - scaleX) / 2.0f)) + this.F;
            float additionalBottom = (((getAdditionalBottom() + ((getMeasuredHeight() - currentActionBarHeight) - pl.M(48.0f))) - scaleY) / 2.0f) + pl.M(8.0f) + i + this.G;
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
            RectF rectF = pl.P;
            rectF.set((-c.getWidth()) / 2.0f, (-c.getHeight()) / 2.0f, c.getWidth() / 2.0f, c.getHeight() / 2.0f);
            canvas.drawBitmap(c, (Rect) null, rectF, new Paint(3));
            c.recycle();
            return createBitmap;
        }
        return c;
    }

    public zf9 getRenderView() {
        return this.e;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        int i5 = i3 - i;
        int i6 = i4 - i2;
        if (!this.n) {
            Typeface typeface = pl.a;
        }
        zf9 zf9Var = this.e;
        int ceil = (int) Math.ceil((i5 - zf9Var.getMeasuredWidth()) / 2.0f);
        int measuredHeight = (i6 - zf9Var.getMeasuredHeight()) / 2;
        zf9Var.layout(ceil, measuredHeight, zf9Var.getMeasuredWidth() + ceil, zf9Var.getMeasuredHeight() + measuredHeight);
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
        int i3 = pl.q.y;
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
            rect.set(0, (getMeasuredHeight() - measuredHeight) / 2, pl.M(20.0f), (getMeasuredHeight() + measuredHeight) / 2);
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
