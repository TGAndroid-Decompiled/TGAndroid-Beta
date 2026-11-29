package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.ShapeDrawable;
import android.text.TextUtils;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
public final class dq4 extends FrameLayout implements v94, tqb {
    public ShapeDrawable a;
    public final wqb b;
    public final t5b c;
    public final TextView d;
    public final fn0 e;

    public dq4(Context context, wqb wqbVar) {
        super(context);
        this.e = new fn0(0, this, r53.h, 380L, false);
        this.b = wqbVar;
        t5b t5bVar = new t5b(wqbVar, context, false);
        this.c = t5bVar;
        addView(t5bVar, dve.d(45, 45.0f, 49, 0.0f, 8.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        this.d = textView;
        textView.setTextSize(1, 10.0f);
        textView.setGravity(17);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setSingleLine();
        addView(textView, dve.d(-1, -2.0f, 80, 6.0f, 0.0f, 6.0f, 5.0f));
        updateColors();
    }

    @Override
    public final void B(int i, float f, float f2, w94 w94Var) {
        ShapeDrawable shapeDrawable = this.a;
        if (shapeDrawable != null) {
            shapeDrawable.setAlpha((int) (f * 255.0f));
        }
        invalidate();
    }

    public final void a(boolean z, boolean z2) {
        if (z && this.a == null) {
            this.a = brb.b0(hm.L(10.0f), co2.p(brb.v0(brb.Nl, this.b), 25));
        }
        fn0 fn0Var = this.e;
        if (fn0Var.f == z && !z2) {
            return;
        }
        fn0Var.a(z, z2);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(brb.Nl));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        ShapeDrawable shapeDrawable = this.a;
        if (shapeDrawable != null) {
            fn0 fn0Var = this.e;
            if (fn0Var.e > 0.0f) {
                shapeDrawable.setBounds(0, 0, getWidth(), getHeight());
                is3.b(canvas, this.a, hm.R1(0.9f, 1.0f, fn0Var.e));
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
        wqb wqbVar = this.b;
        if (shapeDrawable != null) {
            brb.A1(co2.p(brb.v0(brb.Nl, wqbVar), 25), shapeDrawable);
            this.a.setAlpha((int) (this.e.e * 255.0f));
            invalidate();
        }
        this.d.setTextColor(co2.p(brb.v0(brb.Nl, wqbVar), 229));
    }

    @Override
    public final void X(float f, int i) {
    }
}
