package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.ShapeDrawable;
import android.text.TextUtils;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
public final class tt4 extends FrameLayout implements kc4, tie {
    public ShapeDrawable a;
    public final wie b;
    public final xab c;
    public final TextView d;
    public final fo0 e;

    public tt4(Context context, wie wieVar) {
        super(context);
        this.e = new fo0(0, this, h63.h, 380L, false);
        this.b = wieVar;
        xab xabVar = new xab(wieVar, context, false);
        this.c = xabVar;
        addView(xabVar, nqh.d(45, 45.0f, 49, 0.0f, 8.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        this.d = textView;
        textView.setTextSize(1, 10.0f);
        textView.setGravity(17);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setSingleLine();
        addView(textView, nqh.d(-1, -2.0f, 80, 6.0f, 0.0f, 6.0f, 5.0f));
        updateColors();
    }

    @Override
    public final void G(int i, float f, float f2, lc4 lc4Var) {
        ShapeDrawable shapeDrawable = this.a;
        if (shapeDrawable != null) {
            shapeDrawable.setAlpha((int) (f * 255.0f));
        }
        invalidate();
    }

    public final void a(boolean z, boolean z2) {
        if (z && this.a == null) {
            this.a = aje.Z(nm.M(10.0f), ro2.p(aje.u0(aje.Fl, this.b), 25));
        }
        fo0 fo0Var = this.e;
        if (fo0Var.f == z && !z2) {
            return;
        }
        fo0Var.a(z, z2);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(aje.Fl));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        ShapeDrawable shapeDrawable = this.a;
        if (shapeDrawable != null) {
            fo0 fo0Var = this.e;
            if (fo0Var.e > 0.0f) {
                shapeDrawable.setBounds(0, 0, getWidth(), getHeight());
                ru3.b(canvas, this.a, nm.V1(0.9f, 1.0f, fo0Var.e));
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
        wie wieVar = this.b;
        if (shapeDrawable != null) {
            aje.B1(ro2.p(aje.u0(aje.Fl, wieVar), 25), shapeDrawable);
            this.a.setAlpha((int) (this.e.e * 255.0f));
            invalidate();
        }
        this.d.setTextColor(ro2.p(aje.u0(aje.Fl, wieVar), 229));
    }

    @Override
    public final void a0(float f, int i) {
    }
}
