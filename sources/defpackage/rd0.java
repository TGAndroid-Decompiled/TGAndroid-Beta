package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
public abstract class rd0 extends FrameLayout {
    public final o1 H;
    public cn a;
    public cn b;
    public cg0 c;
    public cg0 d;
    public b95 e;
    public b95 f;
    public final TextView h;
    public final a2c n;
    public final int r;
    public int s;
    public int w;
    public float x;
    public boolean y;

    public rd0(Context context) {
        super(context);
        int i = t9f.w0;
        this.r = i;
        this.s = 0;
        this.w = 0;
        this.x = 1.0f;
        this.H = new o1((g72) this, (byte) 8);
        a2c a = a(i);
        this.n = a;
        this.c = new cg0(context);
        this.d = new cg0(context);
        addView(this.c, euh.e(50, 50, 1));
        addView(this.d, euh.e(50, 50, 1));
        if (!a.document_id.isEmpty()) {
            cn cnVar = new cn(4, i, a.document_id.get(0).longValue());
            this.a = cnVar;
            this.c.setAnimatedEmojiDrawable(cnVar);
            b();
        }
        int[] iArr = qd0.i0[this.s];
        int i2 = iArr[0];
        int i3 = iArr[1];
        int i4 = iArr[2];
        int i5 = iArr[3];
        b95 b95Var = new b95();
        this.e = b95Var;
        b95Var.d(i2, i3, i4, i5);
        TextView textView = new TextView(context);
        this.h = textView;
        textView.setTextSize(1, 12.0f);
        ane.X(textView, yle.D7, null);
        textView.setTypeface(nm.o());
        textView.setGravity(17);
        textView.setText(fj6.M0(2131743212, null));
        addView(textView, euh.d(-1, 28.0f, 80, 10.0f, 10.0f, 10.0f, 10.0f));
    }

    public static a2c a(int i) {
        a2c a2cVar = zz6.e0(i).Q1;
        if (a2cVar != null && !a2cVar.document_id.isEmpty()) {
            return a2cVar;
        }
        ArrayList u0 = zz6.e0(i).u0(5);
        a2c a2cVar2 = new a2c();
        if (u0.isEmpty()) {
            ArrayList arrayList = zz6.e0(i).w0[1];
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                juc jucVar = (juc) arrayList.get(i2);
                TLRPC.Document document = jucVar.cover;
                if (document != null) {
                    a2cVar2.document_id.add(Long.valueOf(document.id));
                } else if (jucVar instanceof luc) {
                    luc lucVar = (luc) jucVar;
                    if (!lucVar.documents.isEmpty()) {
                        a2cVar2.document_id.add(Long.valueOf(lucVar.documents.get(0).id));
                    }
                }
            }
        } else {
            for (int i3 = 0; i3 < u0.size(); i3++) {
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) u0.get(i3);
                if (!tL_messages_stickerSet.documents.isEmpty()) {
                    a2cVar2.document_id.add(Long.valueOf(tL_messages_stickerSet.documents.get(Math.abs(((int) Utilities.c.nextLong()) % tL_messages_stickerSet.documents.size())).id));
                }
            }
        }
        return a2cVar2;
    }

    public final void b() {
        if (this.y) {
            return;
        }
        int i = this.w + 1;
        a2c a2cVar = this.n;
        if (i > a2cVar.document_id.size() - 1) {
            this.y = true;
            return;
        }
        cn cnVar = new cn(4, this.r, a2cVar.document_id.get(i).longValue());
        this.b = cnVar;
        cnVar.m = true;
        cnVar.t();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        cg0 cg0Var;
        b95 b95Var = this.e;
        if (b95Var != null) {
            b95Var.b(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
        }
        b95 b95Var2 = this.f;
        if (b95Var2 != null) {
            b95Var2.b(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
        }
        float f = this.x;
        if (f == 1.0f) {
            this.e.c.setAlpha(255);
            canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), this.e.c);
            this.c.setAlpha(1.0f);
            this.c.setScaleX(1.0f);
            this.c.setScaleY(1.0f);
            this.d.setAlpha(0.0f);
        } else {
            float interpolation = i63.f.getInterpolation(f);
            this.e.c.setAlpha(255);
            canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), this.e.c);
            this.f.c.setAlpha((int) (255.0f * interpolation));
            canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), this.f.c);
            this.x += 0.064f;
            float f2 = 1.0f - interpolation;
            this.c.setAlpha(f2);
            this.c.setScaleX(f2);
            this.c.setScaleY(f2);
            this.c.setPivotY(0.0f);
            this.d.setAlpha(interpolation);
            this.d.setScaleX(interpolation);
            this.d.setScaleY(interpolation);
            this.d.setPivotY(cg0Var.getMeasuredHeight());
            if (this.x > 1.0f) {
                this.x = 1.0f;
                this.e = this.f;
                cg0 cg0Var2 = this.c;
                this.c = this.d;
                this.d = cg0Var2;
            }
            invalidate();
        }
        super.dispatchDraw(canvas);
    }

    public cn getAnimatedEmoji() {
        return this.a;
    }

    public ld0 getBackgroundGradient() {
        ?? obj = new Object();
        int[] iArr = qd0.i0[this.s];
        obj.c = iArr[0];
        obj.d = iArr[1];
        obj.e = iArr[2];
        obj.f = iArr[3];
        return obj;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        nm.i3(this.H, 1000L);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        nm.r(this.H);
    }

    @Override
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        int top = this.h.getTop();
        int i3 = (int) (top * 0.7f);
        int i4 = (int) ((top - i3) * 0.7f);
        ViewGroup.LayoutParams layoutParams = this.c.getLayoutParams();
        this.c.getLayoutParams().height = i3;
        layoutParams.width = i3;
        ViewGroup.LayoutParams layoutParams2 = this.d.getLayoutParams();
        this.d.getLayoutParams().height = i3;
        layoutParams2.width = i3;
        ((FrameLayout.LayoutParams) this.c.getLayoutParams()).topMargin = i4;
        ((FrameLayout.LayoutParams) this.d.getLayoutParams()).topMargin = i4;
    }
}
