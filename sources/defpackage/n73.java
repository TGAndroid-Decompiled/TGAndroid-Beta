package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.View;
import org.telegram.ui.BubbleActivity;
public final class n73 extends View {
    public final Paint a;
    private final Path b;
    public final RectF c;
    public final o73 d;

    public n73(o73 o73Var, Context context) {
        super(context);
        this.d = o73Var;
        this.a = new Paint(1);
        this.b = new Path();
        this.c = new RectF();
    }

    private float getContainerHeight() {
        int i;
        boolean z = getContext() instanceof BubbleActivity;
        g73 g73Var = this.d.h;
        float f = g73Var.I;
        if (!z) {
            i = cm.m;
        } else {
            i = 0;
        }
        float f2 = f + i;
        return ((getHeight() - f2) - g73Var.H) - cm.M(32.0f);
    }

    private float getContainerWidth() {
        return getWidth() - cm.M(32.0f);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        int i;
        int currentWidth;
        int currentHeight;
        float U1;
        float U12;
        boolean z;
        h07 h07Var;
        float f;
        float f2;
        ep8 ep8Var;
        float f3;
        float f4;
        o73 o73Var = this.d;
        g73 g73Var = o73Var.h;
        int[] iArr = o73Var.y;
        gtb gtbVar = o73Var.a;
        if (o73Var.b == null) {
            return;
        }
        canvas.save();
        Paint paint = this.a;
        paint.setColor(-16777216);
        paint.setAlpha((int) (o73Var.s * 255.0f));
        canvas.drawRect(0.0f, 0.0f, getWidth(), getHeight(), paint);
        if (o73Var.s < 1.0f) {
            this.b.rewind();
            RectF rectF = this.c;
            rectF.set(0.0f, 0.0f, gtbVar.getWidth(), gtbVar.getHeight());
            int[] iArr2 = o73Var.x;
            rectF.offset(iArr2[0], iArr2[1]);
            RectF rectF2 = cm.P;
            rectF2.set(0.0f, 0.0f, getWidth(), getHeight());
            cm.Y1(o73Var.s, rectF, rectF2, rectF);
            float X1 = cm.X1(o73Var.s, cm.M(12.0f), 0);
            this.b.addRoundRect(rectF, X1, X1, Path.Direction.CW);
            canvas.clipPath(this.b);
        }
        float f5 = o73Var.s;
        float f6 = 1.0f - f5;
        int[] iArr3 = o73Var.w;
        canvas.translate((-iArr3[0]) * f6, (-iArr3[1]) * f6);
        int i2 = (f6 > 0.0f ? 1 : (f6 == 0.0f ? 0 : -1));
        if (i2 > 0) {
            if (o73Var.I) {
                o73Var.b.getLocationOnScreen(iArr);
            }
            canvas.translate(iArr[0] * f6, iArr[1] * f6);
            h07 h07Var2 = o73Var.b.M0;
            if (h07Var2 != null) {
                f4 = h07Var2.e;
                f3 = h07Var2.f;
            } else {
                f3 = 1.0f;
                f4 = 1.0f;
            }
            float U13 = cm.U1(1.0f, (o73Var.b.getScaleX() * (ep8Var.getWidth() / f4)) / gtbVar.getWidth(), f6);
            canvas.scale(U13, U13);
            canvas.rotate(o73Var.b.getRotation() * f6);
            canvas.translate(((o73Var.b.getContentWidth() * f4) / 2.0f) * f6, ((o73Var.b.getContentHeight() * f3) / 2.0f) * f6);
        }
        boolean z2 = getContext() instanceof BubbleActivity;
        float f7 = g73Var.I;
        if (!z2) {
            i = cm.m;
        } else {
            i = 0;
        }
        canvas.translate(((getContainerWidth() / 2.0f) + cm.M(16.0f)) * f5, (((getContainerHeight() + cm.M(32.0f)) / 2.0f) + f7 + i) * f5);
        if (i2 > 0) {
            float contentWidth = o73Var.b.getContentWidth();
            float contentHeight = o73Var.b.getContentHeight();
            h07 h07Var3 = o73Var.b.M0;
            if (h07Var3 != null) {
                f2 = h07Var3.e;
                f = h07Var3.f;
            } else {
                f = 1.0f;
                f2 = 1.0f;
            }
            float U14 = (cm.U1(1.0f, f2, f6) * contentWidth) / 2.0f;
            float U15 = (cm.U1(1.0f, f, f6) * contentHeight) / 2.0f;
            float U16 = cm.U1(1.0f, 4.0f, f5);
            canvas.clipRect((-U14) * U16, (-U15) * U16, U14 * U16, U15 * U16);
        }
        currentWidth = o73Var.getCurrentWidth();
        s73 s73Var = o73Var.H;
        currentHeight = o73Var.getCurrentHeight();
        int i3 = s73Var.i;
        if (i3 == 90 || i3 == 270) {
            currentHeight = currentWidth;
            currentWidth = currentHeight;
        }
        float z3 = nk4.z(s73Var.l, 1.0f, f6, 1.0f);
        float f8 = currentWidth;
        float containerWidth = getContainerWidth() / f8;
        float f9 = currentHeight;
        if (containerWidth * f9 > getContainerHeight()) {
            containerWidth = getContainerHeight() / f9;
        }
        canvas.translate(s73Var.d * 1.0f, s73Var.e * 1.0f);
        float f10 = (s73Var.f / z3) * containerWidth;
        ep8 ep8Var2 = o73Var.b;
        if (ep8Var2 != null && (h07Var = ep8Var2.M0) != null) {
            U1 = cm.U1(h07Var.c, f10, f5);
        } else {
            U1 = cm.U1(1.0f, f10, f5);
        }
        canvas.scale(U1, U1);
        canvas.translate(s73Var.b * f8 * 1.0f, s73Var.c * f9 * 1.0f);
        float e = o73Var.d.e(false, i3) + o73Var.b.getOrientation() + s73Var.g;
        h07 h07Var4 = o73Var.b.M0;
        if (h07Var4 == null) {
            U12 = cm.U1(0.0f, e, o73Var.s);
        } else {
            U12 = cm.U1(h07Var4.d + h07Var4.k, e, o73Var.s);
        }
        canvas.rotate(U12);
        canvas.rotate(o73Var.b.getOrientation());
        hn hnVar = o73Var.c;
        if (o73Var.I) {
            h07 h07Var5 = o73Var.b.M0;
            if (h07Var5 != null && h07Var5.l) {
                z = true;
            }
            z = false;
        } else {
            x73 x73Var = g73Var.P;
            if (x73Var != null) {
                z = x73Var.j;
            }
            z = false;
        }
        canvas.scale(cm.U1(1.0f, -1.0f, hnVar.d(z)), 1.0f);
        canvas.translate((-o73Var.b.getContentWidth()) / 2.0f, (-o73Var.b.getContentHeight()) / 2.0f);
        ep8 ep8Var3 = o73Var.b;
        Paint paint2 = ep8Var3.K0;
        Bitmap bitmap = ep8Var3.F0;
        if (bitmap != null) {
            paint2.setAlpha(255);
            canvas.drawBitmap(bitmap, 0.0f, 0.0f, paint2);
        }
        canvas.restore();
    }
}
