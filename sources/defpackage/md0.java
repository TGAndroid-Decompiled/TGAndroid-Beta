package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
public abstract class md0 extends FrameLayout {
    public final o1 H;
    public en a;
    public en b;
    public wf0 c;
    public wf0 d;
    public g65 e;
    public g65 f;
    public final TextView h;
    public final pwb n;
    public final int r;
    public int s;
    public int w;
    public float x;
    public boolean y;

    public md0(Context context) {
        super(context);
        int i = zhf.w0;
        this.r = i;
        this.s = 0;
        this.w = 0;
        this.x = 1.0f;
        this.H = new o1((b62) this, (byte) 8);
        pwb a = a(i);
        this.n = a;
        this.c = new wf0(context);
        this.d = new wf0(context);
        addView(this.c, g2i.e(50, 50, 1));
        addView(this.d, g2i.e(50, 50, 1));
        if (!a.document_id.isEmpty()) {
            en enVar = new en(4, i, a.document_id.get(0).longValue());
            this.a = enVar;
            this.c.setAnimatedEmojiDrawable(enVar);
            b();
        }
        int[] iArr = ld0.i0[this.s];
        int i2 = iArr[0];
        int i3 = iArr[1];
        int i4 = iArr[2];
        int i5 = iArr[3];
        g65 g65Var = new g65();
        this.e = g65Var;
        g65Var.d(i2, i3, i4, i5);
        TextView textView = new TextView(context);
        this.h = textView;
        textView.setTextSize(1, 12.0f);
        bwe.X(textView, ave.D7, null);
        textView.setTypeface(pm.o());
        textView.setGravity(17);
        textView.setText(rf6.M0(2131743210, null));
        addView(textView, g2i.d(-1, 28.0f, 80, 10.0f, 10.0f, 10.0f, 10.0f));
    }

    public static pwb a(int i) {
        pwb pwbVar = cw6.e0(i).Q1;
        if (pwbVar != null && !pwbVar.document_id.isEmpty()) {
            return pwbVar;
        }
        ArrayList u0 = cw6.e0(i).u0(5);
        pwb pwbVar2 = new pwb();
        if (u0.isEmpty()) {
            ArrayList arrayList = cw6.e0(i).w0[1];
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                szc szcVar = (szc) arrayList.get(i2);
                TLRPC.Document document = szcVar.cover;
                if (document != null) {
                    pwbVar2.document_id.add(Long.valueOf(document.id));
                } else if (szcVar instanceof uzc) {
                    uzc uzcVar = (uzc) szcVar;
                    if (!uzcVar.documents.isEmpty()) {
                        pwbVar2.document_id.add(Long.valueOf(uzcVar.documents.get(0).id));
                    }
                }
            }
        } else {
            for (int i3 = 0; i3 < u0.size(); i3++) {
                dpd dpdVar = (dpd) u0.get(i3);
                if (!dpdVar.documents.isEmpty()) {
                    pwbVar2.document_id.add(Long.valueOf(dpdVar.documents.get(Math.abs(((int) Utilities.c.nextLong()) % dpdVar.documents.size())).id));
                }
            }
        }
        return pwbVar2;
    }

    public final void b() {
        if (this.y) {
            return;
        }
        int i = this.w + 1;
        pwb pwbVar = this.n;
        if (i > pwbVar.document_id.size() - 1) {
            this.y = true;
            return;
        }
        en enVar = new en(4, this.r, pwbVar.document_id.get(i).longValue());
        this.b = enVar;
        enVar.m = true;
        enVar.t();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        wf0 wf0Var;
        g65 g65Var = this.e;
        if (g65Var != null) {
            g65Var.b(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
        }
        g65 g65Var2 = this.f;
        if (g65Var2 != null) {
            g65Var2.b(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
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
            float interpolation = t43.f.getInterpolation(f);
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
            this.d.setPivotY(wf0Var.getMeasuredHeight());
            if (this.x > 1.0f) {
                this.x = 1.0f;
                this.e = this.f;
                wf0 wf0Var2 = this.c;
                this.c = this.d;
                this.d = wf0Var2;
            }
            invalidate();
        }
        super.dispatchDraw(canvas);
    }

    public en getAnimatedEmoji() {
        return this.a;
    }

    public gd0 getBackgroundGradient() {
        ?? obj = new Object();
        int[] iArr = ld0.i0[this.s];
        obj.c = iArr[0];
        obj.d = iArr[1];
        obj.e = iArr[2];
        obj.f = iArr[3];
        return obj;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        pm.i3(this.H, 1000L);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        pm.r(this.H);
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
