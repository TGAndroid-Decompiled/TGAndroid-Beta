package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.ShapeDrawable;
import android.text.TextUtils;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
public final class ks4 extends FrameLayout implements ab4, fwb {
    public ShapeDrawable a;
    public final iwb b;
    public final ibb c;
    public final TextView d;
    public final nn0 e;

    public ks4(Context context, iwb iwbVar) {
        super(context);
        this.e = new nn0(0, this, t63.h, 380L, false);
        this.b = iwbVar;
        ibb ibbVar = new ibb(iwbVar, context, false);
        this.c = ibbVar;
        addView(ibbVar, k1f.d(45, 45.0f, 49, 0.0f, 8.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        this.d = textView;
        textView.setTextSize(1, 10.0f);
        textView.setGravity(17);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setSingleLine();
        addView(textView, k1f.d(-1, -2.0f, 80, 6.0f, 0.0f, 6.0f, 5.0f));
        updateColors();
    }

    public final void a(boolean z, boolean z2) {
        if (z && this.a == null) {
            this.a = nwb.b0(bm.M(10.0f), vo2.o(nwb.w0(nwb.Ll, this.b), 25));
        }
        nn0 nn0Var = this.e;
        if (nn0Var.f == z && !z2) {
            return;
        }
        nn0Var.a(z, z2);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(nwb.Ll));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        ShapeDrawable shapeDrawable = this.a;
        if (shapeDrawable != null) {
            nn0 nn0Var = this.e;
            if (nn0Var.e > 0.0f) {
                shapeDrawable.setBounds(0, 0, getWidth(), getHeight());
                mt3.b(canvas, this.a, bm.U1(0.9f, 1.0f, nn0Var.e));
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
    public final void t(int i, float f, float f2, bb4 bb4Var) {
        ShapeDrawable shapeDrawable = this.a;
        if (shapeDrawable != null) {
            shapeDrawable.setAlpha((int) (f * 255.0f));
        }
        invalidate();
    }

    @Override
    public final void updateColors() {
        ShapeDrawable shapeDrawable = this.a;
        iwb iwbVar = this.b;
        if (shapeDrawable != null) {
            nwb.C1(vo2.o(nwb.w0(nwb.Ll, iwbVar), 25), shapeDrawable);
            this.a.setAlpha((int) (this.e.e * 255.0f));
            invalidate();
        }
        this.d.setTextColor(vo2.o(nwb.w0(nwb.Ll, iwbVar), 229));
    }

    @Override
    public final void D(float f, int i) {
    }
}
