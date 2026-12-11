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
public abstract class er6 extends FrameLayout {
    public boolean E;
    public float F;
    public float G;
    public boolean H;
    public float I;
    public final ArrayList J;
    public final Rect K;
    public final int a;
    public final ghc b;
    public final dr3 c;
    public final nt6 d;
    public final ji9 e;
    public final Bitmap f;
    public final int h;
    public final boolean n;
    public final FrameLayout r;
    public final TextView s;
    public final TextView w;
    public final p48 x;
    public wua y;

    public er6(Context context, int i, Bitmap bitmap, Bitmap bitmap2, int i2, nt6 nt6Var) {
        super(context);
        uj8 uj8Var = (uj8) this;
        o48 fj4Var = new fj4(uj8Var, (byte) 16);
        this.J = new ArrayList();
        this.K = new Rect();
        this.a = i;
        this.n = context instanceof BubbleActivity;
        ghc ghcVar = new ghc();
        this.b = ghcVar;
        ghcVar.a = new wcf((byte) 21);
        dr3 dr3Var = new dr3("MaskPaint", true);
        this.c = dr3Var;
        this.d = nt6Var;
        this.f = bitmap;
        this.h = i2;
        x48 x48Var = new x48(getPaintingSize(), bitmap2, i2, null);
        x48Var.G = true;
        ji9 ji9Var = new ji9(context, x48Var, bitmap, null, null);
        this.e = ji9Var;
        ji9Var.setAlpha(0.0f);
        ji9Var.setDelegate(new av4(uj8Var));
        ji9Var.setUndoStore(ghcVar);
        ji9Var.setQueue(dr3Var);
        ji9Var.setVisibility(4);
        ji9Var.setBrush(new Object());
        ji9Var.setBrushSize(fj4Var.get());
        ji9Var.setColor(-65536);
        addView(ji9Var, b1f.e(-1, -1, 51));
        p48 p48Var = new p48(context);
        this.x = p48Var;
        p48Var.b(0.05f, 1.0f);
        p48Var.setBrushWeight(fj4Var.get());
        p48Var.setRenderView(ji9Var);
        p48Var.setValueOverride(fj4Var);
        p48Var.setTranslationX(-am.M(18.0f));
        p48Var.setAlpha(0.0f);
        addView(p48Var, b1f.c(-1.0f, -1));
        FrameLayout frameLayout = new FrameLayout(context);
        this.r = frameLayout;
        frameLayout.setAlpha(0.0f);
        frameLayout.setVisibility(8);
        addView(frameLayout, b1f.e(-1, 44, 80));
        TextView textView = new TextView(context);
        this.s = textView;
        textView.setTextSize(1, 15.0f);
        textView.setTypeface(am.o());
        textView.setBackground(jwb.f0(jwb.r1(0.15f, -1), 3, -1));
        textView.setPadding(am.M(28.0f), 0, am.M(28.0f), 0);
        textView.setText(jh6.M0(2131752564, null).toUpperCase());
        textView.setTextColor(-1);
        textView.setGravity(17);
        TextView l = zr8.l(frameLayout, textView, b1f.d(-2, 44.0f, 3, -8.0f, 0.0f, 0.0f, 0.0f), context);
        this.w = l;
        ku2.s(l, 1, 15.0f);
        int i3 = jwb.og;
        pg0 f0 = jwb.f0(jwb.r1(0.15f, jwb.x0(null, i3, false)), 3, -1);
        dxb K = hxb.K(0.15f, i3);
        l.setBackground(f0);
        hxb.j(l, f0, null, K, null);
        l.setPadding(am.M(28.0f), 0, am.M(28.0f), 0);
        l.setText(jh6.M0(2131745602, null).toUpperCase());
        hxb.X(l, i3, null);
        l.setGravity(17);
        frameLayout.addView(l, b1f.d(-2, 44.0f, 5, 0.0f, 0.0f, -8.0f, 0.0f));
    }

    private wua getPaintingSize() {
        float f;
        float f2;
        wua wuaVar = this.y;
        if (wuaVar != null) {
            return wuaVar;
        }
        Bitmap bitmap = this.f;
        wua wuaVar2 = new wua(bitmap.getWidth(), bitmap.getHeight());
        wuaVar2.a = 1280.0f;
        float floor = (float) Math.floor((1280.0f * f2) / f);
        wuaVar2.b = floor;
        if (floor > 1280.0f) {
            wuaVar2.b = 1280.0f;
            wuaVar2.a = (float) Math.floor((1280.0f * f) / f2);
        }
        this.y = wuaVar2;
        return wuaVar2;
    }

    public final void a(MotionEvent motionEvent) {
        float x = motionEvent.getX();
        ji9 ji9Var = this.e;
        float translationX = ((x - ji9Var.getTranslationX()) - (getMeasuredWidth() / 2.0f)) / ji9Var.getScaleX();
        float y = ((motionEvent.getY() - ji9Var.getTranslationY()) - (getMeasuredHeight() / 2.0f)) / ji9Var.getScaleY();
        double d = translationX;
        double radians = (float) Math.toRadians(-ji9Var.getRotation());
        double d2 = y;
        float measuredWidth = (ji9Var.getMeasuredWidth() / 2.0f) + ((float) ((Math.cos(radians) * d) - (Math.sin(radians) * d2)));
        float measuredHeight = (ji9Var.getMeasuredHeight() / 2.0f) + ((float) zr8.d(radians, d2, Math.sin(radians) * d));
        MotionEvent obtain = MotionEvent.obtain(motionEvent);
        obtain.setLocation(measuredWidth, measuredHeight);
        ji9Var.e(obtain);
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
        ji9 ji9Var = this.e;
        nt6 nt6Var = this.d;
        if (nt6Var != null) {
            float f13 = nt6Var.c * 1.0f;
            int measuredWidth = ji9Var.getMeasuredWidth();
            int measuredHeight = ji9Var.getMeasuredHeight();
            if (measuredWidth != 0 && measuredHeight != 0) {
                int i = nt6Var.k;
                if (i == 90 || i == 270) {
                    measuredHeight = measuredWidth;
                    measuredWidth = measuredHeight;
                }
                float max = Math.max(f5 / ((int) (nt6Var.e * f9)), f6 / ((int) (nt6Var.f * f10)));
                f7 = f13 * max;
                float C = gwb.C(nt6Var.a, measuredWidth, f, max);
                float f14 = nt6Var.c;
                f2 += C * f14;
                f11 += nt6Var.b * measuredHeight * f * max * f14;
                f8 = nt6Var.d + i + f4;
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
        ji9Var.setScaleX(f12);
        ji9Var.setScaleY(f12);
        ji9Var.setTranslationX(f2);
        ji9Var.setTranslationY(f11);
        ji9Var.setRotation(f8);
        ji9Var.invalidate();
        invalidate();
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        nt6 nt6Var;
        int i = 0;
        if (view == this.e && (nt6Var = this.d) != null) {
            canvas.save();
            if (!this.n) {
                i = am.m;
            }
            int currentActionBarHeight = a.getCurrentActionBarHeight() + i;
            int measuredWidth = view.getMeasuredWidth();
            int measuredHeight = view.getMeasuredHeight();
            int i2 = nt6Var.k;
            if (i2 == 90 || i2 == 270) {
                measuredHeight = measuredWidth;
                measuredWidth = measuredHeight;
            }
            int scaleX = (int) ((view.getScaleX() * (measuredWidth * nt6Var.e)) / nt6Var.c);
            int scaleY = (int) ((view.getScaleY() * (measuredHeight * nt6Var.f)) / nt6Var.c);
            float ceil = ((float) Math.ceil((getMeasuredWidth() - scaleX) / 2.0f)) + this.F;
            float additionalBottom = (((getAdditionalBottom() + ((getMeasuredHeight() - currentActionBarHeight) - am.M(48.0f))) - scaleY) / 2.0f) + am.M(8.0f) + i + this.G;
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
            RectF rectF = am.P;
            rectF.set((-c.getWidth()) / 2.0f, (-c.getHeight()) / 2.0f, c.getWidth() / 2.0f, c.getHeight() / 2.0f);
            canvas.drawBitmap(c, (Rect) null, rectF, new Paint(3));
            c.recycle();
            return createBitmap;
        }
        return c;
    }

    public ji9 getRenderView() {
        return this.e;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        int i5 = i3 - i;
        int i6 = i4 - i2;
        if (!this.n) {
            Typeface typeface = am.a;
        }
        ji9 ji9Var = this.e;
        int ceil = (int) Math.ceil((i5 - ji9Var.getMeasuredWidth()) / 2.0f);
        int measuredHeight = (i6 - ji9Var.getMeasuredHeight()) / 2;
        ji9Var.layout(ceil, measuredHeight, ji9Var.getMeasuredWidth() + ceil, ji9Var.getMeasuredHeight() + measuredHeight);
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
        int i3 = am.q.y;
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
            rect.set(0, (getMeasuredHeight() - measuredHeight) / 2, am.M(20.0f), (getMeasuredHeight() + measuredHeight) / 2);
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
