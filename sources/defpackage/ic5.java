package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.os.Build;
import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class ic5 implements p99 {
    private final Path a = new Path();
    public final Paint b;
    public final dd5 c;

    public ic5(dd5 dd5Var) {
        this.c = dd5Var;
        Paint paint = new Paint(1);
        this.b = paint;
        paint.setColor(-14603467);
    }

    @Override
    public final void k(View view, ea9 ea9Var, boolean z, boolean z2) {
        TLRPC.TL_messageEntityCustomEmoji tL_messageEntityCustomEmoji = new TLRPC.TL_messageEntityCustomEmoji();
        String str = ea9Var.f;
        if (str == null) {
            str = "👍";
        }
        TLRPC.TL_textWithEntities tL_textWithEntities = new TLRPC.TL_textWithEntities();
        tL_textWithEntities.text = str;
        long j = ea9Var.g;
        if (j != 0) {
            tL_messageEntityCustomEmoji.document_id = j;
            tL_messageEntityCustomEmoji.offset = 0;
            tL_messageEntityCustomEmoji.length = str.length();
            tL_textWithEntities.entities.add(tL_messageEntityCustomEmoji);
        }
        dd5 dd5Var = this.c;
        dd5Var.o1(tL_textWithEntities);
        ib5 ib5Var = dd5Var.w1;
        if (ib5Var.o()) {
            ib5Var.k();
        } else {
            ib5Var.l();
        }
        d73 reactionsWindow = dd5Var.z1.getReactionsWindow();
        if (reactionsWindow != null && !reactionsWindow.r) {
            dd5Var.z1.getReactionsWindow().e();
            dd5Var.z1.k();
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
            dd5 dd5Var = this.c;
            if (dd5Var.C4 != null) {
                canvas.save();
                if (i2 > 0) {
                    this.a.rewind();
                    this.a.addRoundRect(rectF, f, f, Path.Direction.CW);
                    this.a.close();
                    canvas.clipPath(this.a);
                } else {
                    canvas.clipRect(rectF);
                }
                canvas.translate(-dd5Var.z1.getX(), -dd5Var.z1.getY());
                float f4 = dd5Var.D4;
                canvas.scale(f4, f4);
                canvas.drawRenderNode(dd5Var.C4);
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
