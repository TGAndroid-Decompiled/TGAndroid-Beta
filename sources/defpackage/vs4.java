package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.ShapeDrawable;
import android.text.TextUtils;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
public final class vs4 extends FrameLayout implements nb4, oxb {
    public ShapeDrawable a;
    public final rxb b;
    public final rcb c;
    public final TextView d;
    public final on0 e;

    public vs4(Context context, rxb rxbVar) {
        super(context);
        this.e = new on0(0, this, f73.h, 380L, false);
        this.b = rxbVar;
        rcb rcbVar = new rcb(rxbVar, context, false);
        this.c = rcbVar;
        addView(rcbVar, x2f.d(45, 45.0f, 49, 0.0f, 8.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        this.d = textView;
        textView.setTextSize(1, 10.0f);
        textView.setGravity(17);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setSingleLine();
        addView(textView, x2f.d(-1, -2.0f, 80, 6.0f, 0.0f, 6.0f, 5.0f));
        updateColors();
    }

    public final void a(boolean z, boolean z2) {
        if (z && this.a == null) {
            this.a = vxb.Y(bm.M(10.0f), hp2.o(vxb.u0(vxb.Fl, this.b), 25));
        }
        on0 on0Var = this.e;
        if (on0Var.f == z && !z2) {
            return;
        }
        on0Var.a(z, z2);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(vxb.Fl));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        ShapeDrawable shapeDrawable = this.a;
        if (shapeDrawable != null) {
            on0 on0Var = this.e;
            if (on0Var.e > 0.0f) {
                shapeDrawable.setBounds(0, 0, getWidth(), getHeight());
                yt3.b(canvas, this.a, bm.U1(0.9f, 1.0f, on0Var.e));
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
        rxb rxbVar = this.b;
        if (shapeDrawable != null) {
            vxb.A1(hp2.o(vxb.u0(vxb.Fl, rxbVar), 25), shapeDrawable);
            this.a.setAlpha((int) (this.e.e * 255.0f));
            invalidate();
        }
        this.d.setTextColor(hp2.o(vxb.u0(vxb.Fl, rxbVar), 229));
    }

    @Override
    public final void w(int i, float f, float f2, ob4 ob4Var) {
        ShapeDrawable shapeDrawable = this.a;
        if (shapeDrawable != null) {
            shapeDrawable.setAlpha((int) (f * 255.0f));
        }
        invalidate();
    }

    @Override
    public final void F(float f, int i) {
    }
}
