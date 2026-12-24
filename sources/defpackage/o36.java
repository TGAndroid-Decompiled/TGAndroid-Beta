package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.view.View;
import org.telegram.ui.Components.s;
public final class o36 extends View {
    public final Paint a;
    public final Paint b;
    public final RectF c;
    private final Path d;
    private final Path e;
    public final s f;

    public o36(s sVar, Context context) {
        super(context);
        this.f = sVar;
        this.a = new Paint(1);
        this.b = new Paint(1);
        this.c = new RectF();
        this.d = new Path();
        this.e = new Path();
    }

    @Override
    public final void onDraw(Canvas canvas) {
        s sVar = this.f;
        int[] iArr = sVar.t2;
        lt4 lt4Var = sVar.M;
        if (sVar.C2 > 0.001f) {
            lt4Var.getLocationInWindow(iArr);
            int i = iArr[0];
            int i2 = iArr[1];
            getLocationInWindow(iArr);
            float width = (lt4Var.getWidth() / 2.0f) + (i - iArr[0]);
            float height = (lt4Var.getHeight() + (i2 - iArr[1])) - cn.M(3.0f);
            float M = cn.M(44.0f);
            float M2 = ((cn.M(160.0f) - M) * sVar.C2) + M;
            float f = M / 2.0f;
            RectF rectF = this.c;
            rectF.set(width - f, height - M2, width + f, height);
            Paint paint = this.b;
            paint.setColor(-218959120);
            paint.setShadowLayer(cn.M(8.0f), 0.0f, cn.M(2.0f), 687865856);
            canvas.drawRoundRect(rectF, f, f, paint);
            this.d.rewind();
            Path path = this.d;
            Path.Direction direction = Path.Direction.CW;
            path.addRoundRect(rectF, f, f, direction);
            this.e.rewind();
            this.e.addRect(rectF.left - 1.0f, rectF.bottom - (rectF.height() * sVar.B2), rectF.right + 1.0f, rectF.bottom + 1.0f, direction);
            this.d.op(this.e, Path.Op.INTERSECT);
            LinearGradient linearGradient = new LinearGradient(0.0f, rectF.top, 0.0f, rectF.bottom, -167772169, -167775545, Shader.TileMode.CLAMP);
            Paint paint2 = this.a;
            paint2.setShader(linearGradient);
            canvas.drawPath(this.d, paint2);
            Drawable drawable = lt4Var.getDrawable();
            if (drawable != null) {
                int intrinsicWidth = drawable.getIntrinsicWidth();
                int intrinsicHeight = drawable.getIntrinsicHeight();
                canvas.save();
                dg9.n(intrinsicHeight, 2.0f, height - f, width - (intrinsicWidth / 2.0f), canvas);
                drawable.draw(canvas);
                canvas.restore();
            }
        }
    }
}
