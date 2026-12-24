package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.Shader;
import android.view.View;
public final class l9a extends View {
    private final Path a;
    public final Paint b;
    public final Paint c;
    public final RectF d;

    public l9a(Context context) {
        super(context);
        Path path = new Path();
        this.a = path;
        Paint paint = new Paint(1);
        this.b = paint;
        Paint paint2 = new Paint(1);
        this.c = paint2;
        this.d = new RectF();
        path.moveTo(41.0f, 2.15f);
        path.quadTo(50.0f, -1.3f, 59.0f, 2.15f);
        path.lineTo(93.7f, 15.5f);
        path.quadTo(100.0f, 17.9f, 100.0f, 25.0f);
        path.lineTo(100.0f, 60.0f);
        path.cubicTo(100.0f, 82.0f, 66.0f, 112.3f, 50.0f, 112.3f);
        path.cubicTo(34.0f, 112.3f, 0.0f, 82.0f, 0.0f, 60.0f);
        path.lineTo(0.0f, 25.0f);
        path.quadTo(0.0f, 17.9f, 6.3f, 15.5f);
        path.close();
        paint.setShader(new LinearGradient(0.0f, 0.0f, 0.0f, 112.6f, -157382, -103875, Shader.TileMode.CLAMP));
        paint2.setColor(-1);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        canvas.save();
        canvas.scale(getWidth() / 100.0f, getHeight() / 112.6f);
        canvas.drawPath(this.a, this.b);
        RectF rectF = this.d;
        rectF.set(43.9f, 22.8f, 56.1f, 65.3f);
        Paint paint = this.c;
        canvas.drawRoundRect(rectF, 6.1f, 6.1f, paint);
        canvas.drawCircle(50.0f, 79.1f, 5.8f, paint);
        canvas.restore();
    }
}
