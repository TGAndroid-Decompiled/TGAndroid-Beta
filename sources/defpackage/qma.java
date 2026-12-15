package defpackage;

import android.content.Context;
import android.graphics.Canvas;
public final class qma extends ag9 {
    public final byte g3;
    public final qna h3;

    public qma(qna qnaVar, Context context, rxb rxbVar, byte b) {
        super(context, rxbVar);
        this.g3 = b;
        this.h3 = qnaVar;
    }

    @Override
    public final boolean K0(float f) {
        byte b = this.g3;
        float f2 = 58.0f;
        qna qnaVar = this.h3;
        switch (b) {
            case 0:
                if (qnaVar.Y1 && qnaVar.f2[1] != null) {
                    f2 = 111.0f;
                }
                if (f < bm.M(f2) + qnaVar.x2.b) {
                    return false;
                }
                return true;
            default:
                if (qnaVar.Y1 && qnaVar.f2[1] != null) {
                    f2 = 111.0f;
                }
                if (f < bm.M(f2) + qnaVar.x2.b) {
                    return false;
                }
                return true;
        }
    }

    @Override
    public final void draw(Canvas canvas) {
        byte b = this.g3;
        float f = 58.0f;
        qna qnaVar = this.h3;
        switch (b) {
            case 0:
                ag9 ag9Var = qnaVar.v1;
                if (ag9Var.getVisibility() != 8) {
                    canvas.save();
                    int i = qnaVar.g2;
                    if (qnaVar.Y1 && qnaVar.f2[1] != null) {
                        f = 111.0f;
                    }
                    canvas.clipRect(0, bm.M(f) + i, getWidth(), getHeight());
                }
                super.draw(canvas);
                if (ag9Var.getVisibility() != 8) {
                    canvas.restore();
                    return;
                }
                return;
            default:
                ag9 ag9Var2 = qnaVar.v1;
                if (ag9Var2.getVisibility() != 8) {
                    canvas.save();
                    int i2 = qnaVar.g2;
                    if (qnaVar.Y1 && qnaVar.f2[1] != null) {
                        f = 111.0f;
                    }
                    canvas.clipRect(0, bm.M(f) + i2, getWidth(), getHeight());
                }
                super.draw(canvas);
                if (ag9Var2.getVisibility() != 8) {
                    canvas.restore();
                    return;
                }
                return;
        }
    }
}
