package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.ShapeDrawable;
import android.text.TextUtils;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
public final class ur4 extends FrameLayout implements ta4, ptb {
    public ShapeDrawable a;
    public final stb b;
    public final r8b c;
    public final TextView d;
    public final dn0 e;

    public ur4(Context context, stb stbVar) {
        super(context);
        this.e = new dn0(0, this, k63.h, 380L, false);
        this.b = stbVar;
        r8b r8bVar = new r8b(stbVar, context, false);
        this.c = r8bVar;
        addView(r8bVar, sye.d(45, 45.0f, 49, 0.0f, 8.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        this.d = textView;
        textView.setTextSize(1, 10.0f);
        textView.setGravity(17);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setSingleLine();
        addView(textView, sye.d(-1, -2.0f, 80, 6.0f, 0.0f, 6.0f, 5.0f));
        updateColors();
    }

    @Override
    public final void D(int i, float f, float f2, ua4 ua4Var) {
        ShapeDrawable shapeDrawable = this.a;
        if (shapeDrawable != null) {
            shapeDrawable.setAlpha((int) (f * 255.0f));
        }
        invalidate();
    }

    public final void a(boolean z, boolean z2) {
        if (z && this.a == null) {
            this.a = wtb.b0(pl.M(10.0f), mo2.o(wtb.v0(wtb.Nl, this.b), 25));
        }
        dn0 dn0Var = this.e;
        if (dn0Var.f == z && !z2) {
            return;
        }
        dn0Var.a(z, z2);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(wtb.Nl));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        ShapeDrawable shapeDrawable = this.a;
        if (shapeDrawable != null) {
            dn0 dn0Var = this.e;
            if (dn0Var.e > 0.0f) {
                shapeDrawable.setBounds(0, 0, getWidth(), getHeight());
                dt3.b(canvas, this.a, pl.T1(0.9f, 1.0f, dn0Var.e));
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
        stb stbVar = this.b;
        if (shapeDrawable != null) {
            wtb.A1(mo2.o(wtb.v0(wtb.Nl, stbVar), 25), shapeDrawable);
            this.a.setAlpha((int) (this.e.e * 255.0f));
            invalidate();
        }
        this.d.setTextColor(mo2.o(wtb.v0(wtb.Nl, stbVar), 229));
    }

    @Override
    public final void G(float f, int i) {
    }
}
