package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.os.Build;
import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class kc5 implements r99 {
    private final Path a = new Path();
    public final Paint b;
    public final fd5 c;

    public kc5(fd5 fd5Var) {
        this.c = fd5Var;
        Paint paint = new Paint(1);
        this.b = paint;
        paint.setColor(-14603467);
    }

    @Override
    public final void k(View view, ga9 ga9Var, boolean z, boolean z2) {
        TLRPC.TL_messageEntityCustomEmoji tL_messageEntityCustomEmoji = new TLRPC.TL_messageEntityCustomEmoji();
        String str = ga9Var.f;
        if (str == null) {
            str = "👍";
        }
        TLRPC.TL_textWithEntities tL_textWithEntities = new TLRPC.TL_textWithEntities();
        tL_textWithEntities.text = str;
        long j = ga9Var.g;
        if (j != 0) {
            tL_messageEntityCustomEmoji.document_id = j;
            tL_messageEntityCustomEmoji.offset = 0;
            tL_messageEntityCustomEmoji.length = str.length();
            tL_textWithEntities.entities.add(tL_messageEntityCustomEmoji);
        }
        fd5 fd5Var = this.c;
        fd5Var.o1(tL_textWithEntities);
        kb5 kb5Var = fd5Var.w1;
        if (kb5Var.o()) {
            kb5Var.k();
        } else {
            kb5Var.l();
        }
        e73 reactionsWindow = fd5Var.z1.getReactionsWindow();
        if (reactionsWindow != null && !reactionsWindow.r) {
            fd5Var.z1.getReactionsWindow().e();
            fd5Var.z1.k();
        }
    }

    @Override
    public final boolean l() {
        return false;
    }

    @Override
    public final boolean m() {
        return false;
    }

    @Override
    public final void p(Canvas canvas, RectF rectF, float f, float f2, float f3, int i, boolean z) {
        int i2 = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
        Paint paint = this.b;
        if (i2 > 0) {
            canvas.drawRoundRect(rectF, f, f, paint);
        } else {
            canvas.drawRect(rectF, paint);
        }
        if (Build.VERSION.SDK_INT >= 29 && canvas.isHardwareAccelerated()) {
            fd5 fd5Var = this.c;
            if (fd5Var.C4 != null) {
                canvas.save();
                if (i2 > 0) {
                    this.a.rewind();
                    this.a.addRoundRect(rectF, f, f, Path.Direction.CW);
                    this.a.close();
                    canvas.clipPath(this.a);
                } else {
                    canvas.clipRect(rectF);
                }
                canvas.translate(-fd5Var.z1.getX(), -fd5Var.z1.getY());
                float f4 = fd5Var.D4;
                canvas.scale(f4, f4);
                canvas.drawRenderNode(fd5Var.C4);
                canvas.restore();
            }
        }
    }

    @Override
    public final boolean u() {
        return true;
    }

    @Override
    public final void r() {
    }
}
