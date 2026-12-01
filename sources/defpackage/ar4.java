package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.ShapeDrawable;
import android.text.TextUtils;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
public final class ar4 extends FrameLayout implements z94, vsb {
    public ShapeDrawable a;
    public final ysb b;
    public final x7b c;
    public final TextView d;
    public final qm0 e;

    public ar4(Context context, ysb ysbVar) {
        super(context);
        this.e = new qm0(0, this, q53.h, 380L, false);
        this.b = ysbVar;
        x7b x7bVar = new x7b(ysbVar, context, false);
        this.c = x7bVar;
        addView(x7bVar, uxe.d(45, 45.0f, 49, 0.0f, 8.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        this.d = textView;
        textView.setTextSize(1, 10.0f);
        textView.setGravity(17);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setSingleLine();
        addView(textView, uxe.d(-1, -2.0f, 80, 6.0f, 0.0f, 6.0f, 5.0f));
        updateColors();
    }

    public final void a(boolean z, boolean z2) {
        if (z && this.a == null) {
            this.a = ctb.b0(gl.M(10.0f), yn2.o(ctb.v0(ctb.Nl, this.b), 25));
        }
        qm0 qm0Var = this.e;
        if (qm0Var.f == z && !z2) {
            return;
        }
        qm0Var.a(z, z2);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(ctb.Nl));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        ShapeDrawable shapeDrawable = this.a;
        if (shapeDrawable != null) {
            qm0 qm0Var = this.e;
            if (qm0Var.e > 0.0f) {
                shapeDrawable.setBounds(0, 0, getWidth(), getHeight());
                js3.b(canvas, this.a, gl.S1(0.9f, 1.0f, qm0Var.e));
            }
        }
        super.dispatchDraw(canvas);
    }

    @Override
    public final boolean isSelected() {
        return this.e.f;
    }

    public void setPack(TLRPC.TL_messages_stickerSet tL_messages_stickerSet) {
        TLRPC.Document document;
        this.d.setText(tL_messages_stickerSet.set.short_name);
        if (!tL_messages_stickerSet.documents.isEmpty()) {
            document = tL_messages_stickerSet.documents.get(0);
        } else {
            document = null;
        }
        this.c.d(document, null, null, null, false, false);
    }

    @Override
    public final void updateColors() {
        ShapeDrawable shapeDrawable = this.a;
        ysb ysbVar = this.b;
        if (shapeDrawable != null) {
            ctb.A1(yn2.o(ctb.v0(ctb.Nl, ysbVar), 25), shapeDrawable);
            this.a.setAlpha((int) (this.e.e * 255.0f));
            invalidate();
        }
        this.d.setTextColor(yn2.o(ctb.v0(ctb.Nl, ysbVar), 229));
    }

    @Override
    public final void v(int i, float f, float f2, aa4 aa4Var) {
        ShapeDrawable shapeDrawable = this.a;
        if (shapeDrawable != null) {
            shapeDrawable.setAlpha((int) (f * 255.0f));
        }
        invalidate();
    }

    @Override
    public final void D(float f, int i) {
    }
}
