package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.os.Build;
import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class vk5 implements ul9 {
    private final Path a = new Path();
    public final Paint b;
    public final pl5 c;

    public vk5(pl5 pl5Var) {
        this.c = pl5Var;
        Paint paint = new Paint(1);
        this.b = paint;
        paint.setColor(-14603467);
    }

    @Override
    public final boolean F0() {
        return true;
    }

    @Override
    public final boolean S() {
        return false;
    }

    @Override
    public final void o(View view, jm9 jm9Var, boolean z, boolean z2) {
        TLRPC.TL_messageEntityCustomEmoji tL_messageEntityCustomEmoji = new TLRPC.TL_messageEntityCustomEmoji();
        String str = jm9Var.f;
        if (str == null) {
            str = "👍";
        }
        TLRPC.TL_textWithEntities tL_textWithEntities = new TLRPC.TL_textWithEntities();
        tL_textWithEntities.text = str;
        long j = jm9Var.g;
        if (j != 0) {
            tL_messageEntityCustomEmoji.document_id = j;
            tL_messageEntityCustomEmoji.offset = 0;
            tL_messageEntityCustomEmoji.length = str.length();
            tL_textWithEntities.entities.add(tL_messageEntityCustomEmoji);
        }
        pl5 pl5Var = this.c;
        pl5Var.p1(tL_textWithEntities);
        uj5 uj5Var = pl5Var.z1;
        if (uj5Var.o()) {
            uj5Var.k();
        } else {
            uj5Var.l();
        }
        x93 reactionsWindow = pl5Var.C1.getReactionsWindow();
        if (reactionsWindow != null && !reactionsWindow.r) {
            pl5Var.C1.getReactionsWindow().e();
            pl5Var.C1.k();
        }
    }

    @Override
    public final void s0(Canvas canvas, RectF rectF, float f, float f2, float f3, int i, boolean z) {
        int i2 = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
        Paint paint = this.b;
        if (i2 > 0) {
            canvas.drawRoundRect(rectF, f, f, paint);
        } else {
            canvas.drawRect(rectF, paint);
        }
        if (Build.VERSION.SDK_INT >= 29 && canvas.isHardwareAccelerated()) {
            pl5 pl5Var = this.c;
            if (pl5Var.F4 != null) {
                canvas.save();
                if (i2 > 0) {
                    this.a.rewind();
                    this.a.addRoundRect(rectF, f, f, Path.Direction.CW);
                    this.a.close();
                    canvas.clipPath(this.a);
                } else {
                    canvas.clipRect(rectF);
                }
                canvas.translate(-pl5Var.C1.getX(), -pl5Var.C1.getY());
                float f4 = pl5Var.G4;
                canvas.scale(f4, f4);
                canvas.drawRenderNode(pl5Var.F4);
                canvas.restore();
            }
        }
    }

    @Override
    public final boolean v() {
        return false;
    }

    @Override
    public final void x0() {
    }
}
