package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.os.Build;
import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class el5 implements am9 {
    private final Path a = new Path();
    public final Paint b;
    public final yl5 c;

    public el5(yl5 yl5Var) {
        this.c = yl5Var;
        Paint paint = new Paint(1);
        this.b = paint;
        paint.setColor(-14603467);
    }

    @Override
    public final boolean A() {
        return false;
    }

    @Override
    public final void H(Canvas canvas, RectF rectF, float f, float f2, float f3, int i, boolean z) {
        int i2 = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
        Paint paint = this.b;
        if (i2 > 0) {
            canvas.drawRoundRect(rectF, f, f, paint);
        } else {
            canvas.drawRect(rectF, paint);
        }
        if (Build.VERSION.SDK_INT >= 29 && canvas.isHardwareAccelerated()) {
            yl5 yl5Var = this.c;
            if (yl5Var.F4 != null) {
                canvas.save();
                if (i2 > 0) {
                    this.a.rewind();
                    this.a.addRoundRect(rectF, f, f, Path.Direction.CW);
                    this.a.close();
                    canvas.clipPath(this.a);
                } else {
                    canvas.clipRect(rectF);
                }
                canvas.translate(-yl5Var.C1.getX(), -yl5Var.C1.getY());
                float f4 = yl5Var.G4;
                canvas.scale(f4, f4);
                canvas.drawRenderNode(yl5Var.F4);
                canvas.restore();
            }
        }
    }

    @Override
    public final boolean Q() {
        return true;
    }

    @Override
    public final void y(View view, pm9 pm9Var, boolean z, boolean z2) {
        TLRPC.TL_messageEntityCustomEmoji tL_messageEntityCustomEmoji = new TLRPC.TL_messageEntityCustomEmoji();
        String str = pm9Var.f;
        if (str == null) {
            str = "👍";
        }
        TLRPC.TL_textWithEntities tL_textWithEntities = new TLRPC.TL_textWithEntities();
        tL_textWithEntities.text = str;
        long j = pm9Var.g;
        if (j != 0) {
            tL_messageEntityCustomEmoji.document_id = j;
            tL_messageEntityCustomEmoji.offset = 0;
            tL_messageEntityCustomEmoji.length = str.length();
            tL_textWithEntities.entities.add(tL_messageEntityCustomEmoji);
        }
        yl5 yl5Var = this.c;
        yl5Var.p1(tL_textWithEntities);
        dk5 dk5Var = yl5Var.z1;
        if (dk5Var.o()) {
            dk5Var.k();
        } else {
            dk5Var.l();
        }
        ga3 reactionsWindow = yl5Var.C1.getReactionsWindow();
        if (reactionsWindow != null && !reactionsWindow.r) {
            yl5Var.C1.getReactionsWindow().e();
            yl5Var.C1.k();
        }
    }

    @Override
    public final boolean z() {
        return false;
    }

    @Override
    public final void M() {
    }
}
