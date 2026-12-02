package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.ShapeDrawable;
import android.text.TextUtils;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
public final class tr4 extends FrameLayout implements ta4, ptb {
    public ShapeDrawable a;
    public final stb b;
    public final r8b c;
    public final TextView d;
    public final cn0 e;

    public tr4(Context context, stb stbVar) {
        super(context);
        this.e = new cn0(0, this, j63.h, 380L, false);
        this.b = stbVar;
        r8b r8bVar = new r8b(stbVar, context, false);
        this.c = r8bVar;
        addView(r8bVar, tye.d(45, 45.0f, 49, 0.0f, 8.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        this.d = textView;
        textView.setTextSize(1, 10.0f);
        textView.setGravity(17);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setSingleLine();
        addView(textView, tye.d(-1, -2.0f, 80, 6.0f, 0.0f, 6.0f, 5.0f));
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
            this.a = xtb.b0(ol.M(10.0f), lo2.o(xtb.v0(xtb.Nl, this.b), 25));
        }
        cn0 cn0Var = this.e;
        if (cn0Var.f == z && !z2) {
            return;
        }
        cn0Var.a(z, z2);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(xtb.Nl));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        ShapeDrawable shapeDrawable = this.a;
        if (shapeDrawable != null) {
            cn0 cn0Var = this.e;
            if (cn0Var.e > 0.0f) {
                shapeDrawable.setBounds(0, 0, getWidth(), getHeight());
                ct3.b(canvas, this.a, ol.S1(0.9f, 1.0f, cn0Var.e));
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
            xtb.A1(lo2.o(xtb.v0(xtb.Nl, stbVar), 25), shapeDrawable);
            this.a.setAlpha((int) (this.e.e * 255.0f));
            invalidate();
        }
        this.d.setTextColor(lo2.o(xtb.v0(xtb.Nl, stbVar), 229));
    }

    @Override
    public final void G(float f, int i) {
    }
}
