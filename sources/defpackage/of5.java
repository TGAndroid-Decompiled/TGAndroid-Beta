package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.os.Build;
import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class of5 implements gf9 {
    private final Path a = new Path();
    public final Paint b;
    public final jg5 c;

    public of5(jg5 jg5Var) {
        this.c = jg5Var;
        Paint paint = new Paint(1);
        this.b = paint;
        paint.setColor(-14603467);
    }

    @Override
    public final boolean B() {
        return true;
    }

    @Override
    public final void b(View view, vf9 vf9Var, boolean z, boolean z2) {
        TLRPC.TL_messageEntityCustomEmoji tL_messageEntityCustomEmoji = new TLRPC.TL_messageEntityCustomEmoji();
        String str = vf9Var.f;
        if (str == null) {
            str = "👍";
        }
        TLRPC.TL_textWithEntities tL_textWithEntities = new TLRPC.TL_textWithEntities();
        tL_textWithEntities.text = str;
        long j = vf9Var.g;
        if (j != 0) {
            tL_messageEntityCustomEmoji.document_id = j;
            tL_messageEntityCustomEmoji.offset = 0;
            tL_messageEntityCustomEmoji.length = str.length();
            tL_textWithEntities.entities.add(tL_messageEntityCustomEmoji);
        }
        jg5 jg5Var = this.c;
        jg5Var.p1(tL_textWithEntities);
        ne5 ne5Var = jg5Var.w1;
        if (ne5Var.o()) {
            ne5Var.k();
        } else {
            ne5Var.l();
        }
        u73 reactionsWindow = jg5Var.z1.getReactionsWindow();
        if (reactionsWindow != null && !reactionsWindow.r) {
            jg5Var.z1.getReactionsWindow().e();
            jg5Var.z1.k();
        }
    }

    @Override
    public final boolean c() {
        return false;
    }

    @Override
    public final boolean p() {
        return false;
    }

    @Override
    public final void w(Canvas canvas, RectF rectF, float f, float f2, float f3, int i, boolean z) {
        int i2 = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
        Paint paint = this.b;
        if (i2 > 0) {
            canvas.drawRoundRect(rectF, f, f, paint);
        } else {
            canvas.drawRect(rectF, paint);
        }
        if (Build.VERSION.SDK_INT >= 29 && canvas.isHardwareAccelerated()) {
            jg5 jg5Var = this.c;
            if (jg5Var.C4 != null) {
                canvas.save();
                if (i2 > 0) {
                    this.a.rewind();
                    this.a.addRoundRect(rectF, f, f, Path.Direction.CW);
                    this.a.close();
                    canvas.clipPath(this.a);
                } else {
                    canvas.clipRect(rectF);
                }
                canvas.translate(-jg5Var.z1.getX(), -jg5Var.z1.getY());
                float f4 = jg5Var.D4;
                canvas.scale(f4, f4);
                canvas.drawRenderNode(jg5Var.C4);
                canvas.restore();
            }
        }
    }

    @Override
    public final void y() {
    }
}
