package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.os.Build;
import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class ra5 implements v79 {
    private final Path a = new Path();
    public final Paint b;
    public final lb5 c;

    public ra5(lb5 lb5Var) {
        this.c = lb5Var;
        Paint paint = new Paint(1);
        this.b = paint;
        paint.setColor(-14603467);
    }

    @Override
    public final void a(View view, k89 k89Var, boolean z, boolean z2) {
        TLRPC.TL_messageEntityCustomEmoji tL_messageEntityCustomEmoji = new TLRPC.TL_messageEntityCustomEmoji();
        String str = k89Var.f;
        if (str == null) {
            str = "👍";
        }
        TLRPC.TL_textWithEntities tL_textWithEntities = new TLRPC.TL_textWithEntities();
        tL_textWithEntities.text = str;
        long j = k89Var.g;
        if (j != 0) {
            tL_messageEntityCustomEmoji.document_id = j;
            tL_messageEntityCustomEmoji.offset = 0;
            tL_messageEntityCustomEmoji.length = str.length();
            tL_textWithEntities.entities.add(tL_messageEntityCustomEmoji);
        }
        lb5 lb5Var = this.c;
        lb5Var.u1(tL_textWithEntities);
        r95 r95Var = lb5Var.A1;
        if (r95Var.m()) {
            r95Var.j();
        } else {
            r95Var.d();
        }
        p53 reactionsWindow = lb5Var.D1.getReactionsWindow();
        if (reactionsWindow != null && !reactionsWindow.r) {
            lb5Var.D1.getReactionsWindow().e();
            lb5Var.D1.k();
        }
    }

    @Override
    public final boolean b() {
        return false;
    }

    @Override
    public final boolean c() {
        return false;
    }

    @Override
    public final void j(Canvas canvas, RectF rectF, float f, float f2, float f3, int i, boolean z) {
        int i2 = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
        Paint paint = this.b;
        if (i2 > 0) {
            canvas.drawRoundRect(rectF, f, f, paint);
        } else {
            canvas.drawRect(rectF, paint);
        }
        if (Build.VERSION.SDK_INT >= 29 && canvas.isHardwareAccelerated()) {
            lb5 lb5Var = this.c;
            if (lb5Var.G4 != null) {
                canvas.save();
                if (i2 > 0) {
                    this.a.rewind();
                    this.a.addRoundRect(rectF, f, f, Path.Direction.CW);
                    this.a.close();
                    canvas.clipPath(this.a);
                } else {
                    canvas.clipRect(rectF);
                }
                canvas.translate(-lb5Var.D1.getX(), -lb5Var.D1.getY());
                float f4 = lb5Var.H4;
                canvas.scale(f4, f4);
                canvas.drawRenderNode(lb5Var.G4);
                canvas.restore();
            }
        }
    }

    @Override
    public final boolean q() {
        return true;
    }

    @Override
    public final void n() {
    }
}
