package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.os.Build;
import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class df5 implements ld9 {
    private final Path a = new Path();
    public final Paint b;
    public final xf5 c;

    public df5(xf5 xf5Var) {
        this.c = xf5Var;
        Paint paint = new Paint(1);
        this.b = paint;
        paint.setColor(-14603467);
    }

    @Override
    public final void m(View view, ae9 ae9Var, boolean z, boolean z2) {
        TLRPC.TL_messageEntityCustomEmoji tL_messageEntityCustomEmoji = new TLRPC.TL_messageEntityCustomEmoji();
        String str = ae9Var.f;
        if (str == null) {
            str = "👍";
        }
        TLRPC.TL_textWithEntities tL_textWithEntities = new TLRPC.TL_textWithEntities();
        tL_textWithEntities.text = str;
        long j = ae9Var.g;
        if (j != 0) {
            tL_messageEntityCustomEmoji.document_id = j;
            tL_messageEntityCustomEmoji.offset = 0;
            tL_messageEntityCustomEmoji.length = str.length();
            tL_textWithEntities.entities.add(tL_messageEntityCustomEmoji);
        }
        xf5 xf5Var = this.c;
        xf5Var.o1(tL_textWithEntities);
        de5 de5Var = xf5Var.w1;
        if (de5Var.o()) {
            de5Var.k();
        } else {
            de5Var.l();
        }
        z73 reactionsWindow = xf5Var.z1.getReactionsWindow();
        if (reactionsWindow != null && !reactionsWindow.r) {
            xf5Var.z1.getReactionsWindow().e();
            xf5Var.z1.k();
        }
    }

    @Override
    public final boolean n() {
        return false;
    }

    @Override
    public final boolean o() {
        return false;
    }

    @Override
    public final void t(Canvas canvas, RectF rectF, float f, float f2, float f3, int i, boolean z) {
        int i2 = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
        Paint paint = this.b;
        if (i2 > 0) {
            canvas.drawRoundRect(rectF, f, f, paint);
        } else {
            canvas.drawRect(rectF, paint);
        }
        if (Build.VERSION.SDK_INT >= 29 && canvas.isHardwareAccelerated()) {
            xf5 xf5Var = this.c;
            if (xf5Var.C4 != null) {
                canvas.save();
                if (i2 > 0) {
                    this.a.rewind();
                    this.a.addRoundRect(rectF, f, f, Path.Direction.CW);
                    this.a.close();
                    canvas.clipPath(this.a);
                } else {
                    canvas.clipRect(rectF);
                }
                canvas.translate(-xf5Var.z1.getX(), -xf5Var.z1.getY());
                float f4 = xf5Var.D4;
                canvas.scale(f4, f4);
                canvas.drawRenderNode(xf5Var.C4);
                canvas.restore();
            }
        }
    }

    @Override
    public final boolean y() {
        return true;
    }

    @Override
    public final void u() {
    }
}
