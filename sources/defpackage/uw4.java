package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.ShapeDrawable;
import android.text.TextUtils;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
public final class uw4 extends FrameLayout implements df4, c6c {
    public ShapeDrawable a;
    public final f6c b;
    public final pkb c;
    public final TextView d;
    public final fo0 e;

    public uw4(Context context, f6c f6cVar) {
        super(context);
        this.e = new fo0(0, this, i83.h, 380L, false);
        this.b = f6cVar;
        pkb pkbVar = new pkb(f6cVar, context, false);
        this.c = pkbVar;
        addView(pkbVar, zdf.d(45, 45.0f, 49, 0.0f, 8.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        this.d = textView;
        textView.setTextSize(1, 10.0f);
        textView.setGravity(17);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setSingleLine();
        addView(textView, zdf.d(-1, -2.0f, 80, 6.0f, 0.0f, 6.0f, 5.0f));
        updateColors();
    }

    @Override
    public final void L(int i, float f, float f2, ef4 ef4Var) {
        ShapeDrawable shapeDrawable = this.a;
        if (shapeDrawable != null) {
            shapeDrawable.setAlpha((int) (f * 255.0f));
        }
        invalidate();
    }

    public final void a(boolean z, boolean z2) {
        if (z && this.a == null) {
            this.a = j6c.Y(cm.M(10.0f), lq2.o(j6c.u0(j6c.Fl, this.b), 25));
        }
        fo0 fo0Var = this.e;
        if (fo0Var.f == z && !z2) {
            return;
        }
        fo0Var.a(z, z2);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(j6c.Fl));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        ShapeDrawable shapeDrawable = this.a;
        if (shapeDrawable != null) {
            fo0 fo0Var = this.e;
            if (fo0Var.e > 0.0f) {
                shapeDrawable.setBounds(0, 0, getWidth(), getHeight());
                rw3.b(canvas, this.a, cm.U1(0.9f, 1.0f, fo0Var.e));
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
        f6c f6cVar = this.b;
        if (shapeDrawable != null) {
            j6c.A1(lq2.o(j6c.u0(j6c.Fl, f6cVar), 25), shapeDrawable);
            this.a.setAlpha((int) (this.e.e * 255.0f));
            invalidate();
        }
        this.d.setTextColor(lq2.o(j6c.u0(j6c.Fl, f6cVar), 229));
    }

    @Override
    public final void z0(float f, int i) {
    }
}
