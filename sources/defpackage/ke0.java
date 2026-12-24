package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
public abstract class ke0 extends FrameLayout {
    public final je0 H;
    public rn a;
    public rn b;
    public yg0 c;
    public yg0 d;
    public jd5 e;
    public jd5 f;
    public final TextView h;
    public final TLRPC.TL_emojiList n;
    public final int r;
    public int s;
    public int w;
    public float x;
    public boolean y;

    public ke0(Context context) {
        super(context);
        int i = hwc.w0;
        this.r = i;
        this.s = 0;
        this.w = 0;
        this.x = 1.0f;
        this.H = new je0((m92) this);
        TLRPC.TL_emojiList a = a(i);
        this.n = a;
        this.c = new yg0(context);
        this.d = new yg0(context);
        addView(this.c, mgf.e(50, 50, 1));
        addView(this.d, mgf.e(50, 50, 1));
        if (!a.document_id.isEmpty()) {
            rn rnVar = new rn(4, i, a.document_id.get(0).longValue());
            this.a = rnVar;
            this.c.setAnimatedEmojiDrawable(rnVar);
            b();
        }
        int[] iArr = ie0.i0[this.s];
        int i2 = iArr[0];
        int i3 = iArr[1];
        int i4 = iArr[2];
        int i5 = iArr[3];
        jd5 jd5Var = new jd5();
        this.e = jd5Var;
        jd5Var.d(i2, i3, i4, i5);
        TextView textView = new TextView(context);
        this.h = textView;
        textView.setTextSize(1, 12.0f);
        n9c.X(textView, l8c.D7, null);
        textView.setTypeface(cn.o());
        textView.setGravity(17);
        textView.setText(xo6.M0(2131743243, null));
        addView(textView, mgf.d(-1, 28.0f, 80, 10.0f, 10.0f, 10.0f, 10.0f));
    }

    public static TLRPC.TL_emojiList a(int i) {
        TLRPC.TL_emojiList tL_emojiList = x57.e0(i).Q1;
        if (tL_emojiList != null && !tL_emojiList.document_id.isEmpty()) {
            return tL_emojiList;
        }
        ArrayList u0 = x57.e0(i).u0(5);
        TLRPC.TL_emojiList tL_emojiList2 = new TLRPC.TL_emojiList();
        if (u0.isEmpty()) {
            ArrayList arrayList = x57.e0(i).w0[1];
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) arrayList.get(i2);
                TLRPC.Document document = stickerSetCovered.cover;
                if (document != null) {
                    tL_emojiList2.document_id.add(Long.valueOf(document.id));
                } else if (stickerSetCovered instanceof TLRPC.TL_stickerSetFullCovered) {
                    TLRPC.TL_stickerSetFullCovered tL_stickerSetFullCovered = (TLRPC.TL_stickerSetFullCovered) stickerSetCovered;
                    if (!tL_stickerSetFullCovered.documents.isEmpty()) {
                        tL_emojiList2.document_id.add(Long.valueOf(tL_stickerSetFullCovered.documents.get(0).id));
                    }
                }
            }
        } else {
            for (int i3 = 0; i3 < u0.size(); i3++) {
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) u0.get(i3);
                if (!tL_messages_stickerSet.documents.isEmpty()) {
                    tL_emojiList2.document_id.add(Long.valueOf(tL_messages_stickerSet.documents.get(Math.abs(((int) Utilities.c.nextLong()) % tL_messages_stickerSet.documents.size())).id));
                }
            }
        }
        return tL_emojiList2;
    }

    public final void b() {
        if (this.y) {
            return;
        }
        int i = this.w + 1;
        TLRPC.TL_emojiList tL_emojiList = this.n;
        if (i > tL_emojiList.document_id.size() - 1) {
            this.y = true;
            return;
        }
        rn rnVar = new rn(4, this.r, tL_emojiList.document_id.get(i).longValue());
        this.b = rnVar;
        rnVar.m = true;
        rnVar.t();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        yg0 yg0Var;
        jd5 jd5Var = this.e;
        if (jd5Var != null) {
            jd5Var.b(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
        }
        jd5 jd5Var2 = this.f;
        if (jd5Var2 != null) {
            jd5Var2.b(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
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
            float interpolation = m93.f.getInterpolation(f);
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
            this.d.setPivotY(yg0Var.getMeasuredHeight());
            if (this.x > 1.0f) {
                this.x = 1.0f;
                this.e = this.f;
                yg0 yg0Var2 = this.c;
                this.c = this.d;
                this.d = yg0Var2;
            }
            invalidate();
        }
        super.dispatchDraw(canvas);
    }

    public rn getAnimatedEmoji() {
        return this.a;
    }

    public de0 getBackgroundGradient() {
        ?? obj = new Object();
        int[] iArr = ie0.i0[this.s];
        obj.c = iArr[0];
        obj.d = iArr[1];
        obj.e = iArr[2];
        obj.f = iArr[3];
        return obj;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        cn.h3(this.H, 1000L);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        cn.r(this.H);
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
