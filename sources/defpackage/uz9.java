package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
public final class uz9 extends o74 {
    public final Bitmap A0;
    public final Rect B0;
    public final Rect C0;
    public float D0;
    private final Path E0;
    public boolean F0;
    public boolean G0;
    public final sn H0;
    public final int v0;
    public boolean w0;
    public final sn x0;
    public final owa y0;
    public final TextureView z0;

    public uz9(Context context, PointF pointF, owa owaVar, String str) {
        super(context, pointF);
        this.v0 = -1;
        this.w0 = false;
        Rect rect = new Rect();
        this.B0 = rect;
        this.C0 = new Rect();
        this.D0 = 1.0f;
        this.E0 = new Path();
        this.F0 = true;
        this.G0 = true;
        i63 i63Var = i63.h;
        this.H0 = new sn(this, 0L, 350L, i63Var);
        new Paint(1).setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        setRotation(0.0f);
        setScale(1.0f);
        this.y0 = owaVar;
        Bitmap decodeFile = BitmapFactory.decodeFile(str);
        this.A0 = decodeFile;
        if (decodeFile != null) {
            this.D0 = decodeFile.getWidth() / decodeFile.getHeight();
            rect.set(0, 0, decodeFile.getWidth(), decodeFile.getHeight());
        }
        TextureView textureView = new TextureView(context);
        this.z0 = textureView;
        addView(textureView, euh.c(-1.0f, -1));
        this.x0 = new sn(this, 0L, 500L, i63Var);
        k();
        setWillNotDraw(false);
    }

    @Override
    public final n74 a() {
        return new yd9(this, getContext());
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        Rect rect;
        Bitmap bitmap;
        boolean drawChild;
        if (!this.F0) {
            return false;
        }
        if (view == this.z0) {
            canvas.save();
            float e = this.x0.e(this.w0);
            canvas.scale(1.0f - (e * 2.0f), 1.0f, getMeasuredWidth() / 2.0f, 0.0f);
            canvas.skew(0.0f, sh4.h(1.0f, e, 4.0f * e, 0.25f));
            float e2 = this.H0.e(this.G0);
            float width = (view.getWidth() / 2.0f) + view.getX();
            float height = (view.getHeight() / 2.0f) + view.getY();
            float min = Math.min(view.getWidth() / 2.0f, view.getHeight() / 2.0f);
            int i = (e2 > 1.0f ? 1 : (e2 == 1.0f ? 0 : -1));
            Rect rect2 = this.B0;
            Rect rect3 = this.C0;
            Bitmap bitmap2 = this.A0;
            if (i < 0) {
                bitmap = bitmap2;
                rect = rect3;
                canvas.saveLayerAlpha(view.getX(), view.getY(), view.getX() + view.getWidth(), view.getY() + view.getHeight(), 128, 31);
                this.E0.rewind();
                this.E0.addCircle(width, height, min, Path.Direction.CW);
                canvas.clipPath(this.E0);
                if (bitmap != null) {
                    rect.set(0, 0, view.getWidth(), view.getHeight());
                    canvas.drawBitmap(bitmap, rect2, rect, (Paint) null);
                }
                super.drawChild(canvas, view, j);
                canvas.restore();
            } else {
                rect = rect3;
                bitmap = bitmap2;
            }
            canvas.save();
            this.E0.rewind();
            this.E0.addCircle(width, height, min * e2, Path.Direction.CW);
            canvas.clipPath(this.E0);
            if (bitmap != null) {
                rect.set(0, 0, view.getWidth(), view.getHeight());
                canvas.drawBitmap(bitmap, rect2, rect, (Paint) null);
            }
            if ((getParent() instanceof h74) && ((h74) getParent()).a) {
                drawChild = true;
            } else {
                drawChild = super.drawChild(canvas, view, j);
            }
            canvas.restore();
            canvas.restore();
            return drawChild;
        }
        return super.drawChild(canvas, view, j);
    }

    public int getAnchor() {
        return this.v0;
    }

    public owa getBaseSize() {
        return this.y0;
    }

    @Override
    public ag9 getSelectionBounds() {
        ViewGroup viewGroup = (ViewGroup) getParent();
        if (viewGroup == null) {
            return new Object();
        }
        float scaleX = viewGroup.getScaleX();
        float scale = getScale();
        float M = (nm.M(64.0f) / scaleX) + (scale * getMeasuredWidth());
        float scale2 = getScale();
        float M2 = (nm.M(64.0f) / scaleX) + (scale2 * getMeasuredHeight());
        float u = y69.u(M, 2.0f, getPositionX(), scaleX);
        return new ag9(u, y69.u(M2, 2.0f, getPositionY(), scaleX), ((M * scaleX) + u) - u, M2 * scaleX);
    }

    @Override
    public final void k() {
        owa owaVar = this.y0;
        setX(getPositionX() - (owaVar.a / 2.0f));
        setY(getPositionY() - (owaVar.b / 2.0f));
        m();
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        TextureView textureView = this.z0;
        if (textureView != null) {
            int measuredHeight = ((i4 - i2) - textureView.getMeasuredHeight()) / 2;
            int measuredWidth = ((i3 - i) - textureView.getMeasuredWidth()) / 2;
            textureView.layout(measuredWidth, measuredHeight, textureView.getMeasuredWidth() + measuredWidth, textureView.getMeasuredHeight() + measuredHeight);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        int i4;
        owa owaVar = this.y0;
        int i5 = (int) owaVar.a;
        int i6 = (int) owaVar.b;
        TextureView textureView = this.z0;
        if (textureView != null) {
            float f = this.D0;
            if (f >= 1.0f) {
                i3 = (int) (f * i6);
            } else {
                i3 = i5;
            }
            int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i3, 1073741824);
            float f2 = this.D0;
            if (f2 >= 1.0f) {
                i4 = i6;
            } else {
                i4 = (int) (i5 / f2);
            }
            textureView.measure(makeMeasureSpec, View.MeasureSpec.makeMeasureSpec(i4, 1073741824));
        }
        setMeasuredDimension(i5, i6);
    }

    public void setDraw(boolean z) {
        if (this.F0 != z) {
            this.F0 = z;
            invalidate();
        }
    }
}
