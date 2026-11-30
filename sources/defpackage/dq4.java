package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.ShapeDrawable;
import android.text.TextUtils;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
public final class dq4 extends FrameLayout implements d94, qrb {
    public ShapeDrawable a;
    public final trb b;
    public final s6b c;
    public final TextView d;
    public final fm0 e;

    public dq4(Context context, trb trbVar) {
        super(context);
        this.e = new fm0(0, this, v43.h, 380L, false);
        this.b = trbVar;
        s6b s6bVar = new s6b(trbVar, context, false);
        this.c = s6bVar;
        addView(s6bVar, rwe.d(45, 45.0f, 49, 0.0f, 8.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        this.d = textView;
        textView.setTextSize(1, 10.0f);
        textView.setGravity(17);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setSingleLine();
        addView(textView, rwe.d(-1, -2.0f, 80, 6.0f, 0.0f, 6.0f, 5.0f));
        updateColors();
    }

    @Override
    public final void B(int i, float f, float f2, e94 e94Var) {
        ShapeDrawable shapeDrawable = this.a;
        if (shapeDrawable != null) {
            shapeDrawable.setAlpha((int) (f * 255.0f));
        }
        invalidate();
    }

    public final void a(boolean z, boolean z2) {
        if (z && this.a == null) {
            this.a = xrb.b0(hl.M(10.0f), fn2.o(xrb.v0(xrb.Nl, this.b), 25));
        }
        fm0 fm0Var = this.e;
        if (fm0Var.f == z && !z2) {
            return;
        }
        fm0Var.a(z, z2);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(xrb.Nl));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        ShapeDrawable shapeDrawable = this.a;
        if (shapeDrawable != null) {
            fm0 fm0Var = this.e;
            if (fm0Var.e > 0.0f) {
                shapeDrawable.setBounds(0, 0, getWidth(), getHeight());
                or3.b(canvas, this.a, hl.S1(0.9f, 1.0f, fm0Var.e));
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
        trb trbVar = this.b;
        if (shapeDrawable != null) {
            xrb.A1(fn2.o(xrb.v0(xrb.Nl, trbVar), 25), shapeDrawable);
            this.a.setAlpha((int) (this.e.e * 255.0f));
            invalidate();
        }
        this.d.setTextColor(fn2.o(xrb.v0(xrb.Nl, trbVar), 229));
    }

    @Override
    public final void X(float f, int i) {
    }
}
