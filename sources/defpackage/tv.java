package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.text.SpannableStringBuilder;
import android.view.MotionEvent;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.o;
public final class tv extends View implements yrb, pw {
    public final sm5 a;
    public final px b;
    public nw c;
    public nw d;
    public int e;
    public int f;
    public int h;
    public TL_iv.pageBlockPullquote n;

    public tv(Activity activity, sm5 sm5Var, px pxVar) {
        super(activity);
        this.a = sm5Var;
        this.b = pxVar;
    }

    @Override
    public int getBoundLeft() {
        int i;
        nw nwVar = this.c;
        if (nwVar != null) {
            i = Math.min(Integer.MAX_VALUE, nwVar.m() + nwVar.s);
        } else {
            i = Integer.MAX_VALUE;
        }
        nw nwVar2 = this.d;
        if (nwVar2 != null) {
            i = Math.min(i, nwVar2.m() + nwVar2.s);
        }
        if (i == Integer.MAX_VALUE) {
            return -1;
        }
        return op8.h(this.a, 18.0f, i);
    }

    @Override
    public int getBoundRight() {
        int i;
        nw nwVar = this.c;
        if (nwVar != null) {
            i = Math.max(Integer.MIN_VALUE, nwVar.n() + nwVar.s);
        } else {
            i = Integer.MIN_VALUE;
        }
        nw nwVar2 = this.d;
        if (nwVar2 != null) {
            i = Math.max(i, nwVar2.n() + nwVar2.s);
        }
        if (i == Integer.MIN_VALUE) {
            return -1;
        }
        return op8.C(this.a, 18.0f, i);
    }

    @Override
    public int getLastLineBoundRight() {
        nw nwVar = this.d;
        sm5 sm5Var = this.a;
        if (nwVar != null) {
            int o = nwVar.o() + nwVar.s;
            sm5Var.getClass();
            return ol.M(18.0f) + o;
        }
        nw nwVar2 = this.c;
        if (nwVar2 != null) {
            int o2 = nwVar2.o() + nwVar2.s;
            sm5Var.getClass();
            return ol.M(18.0f) + o2;
        }
        return -1;
    }

    public int getMinWidth() {
        return op8.a(this);
    }

    @Override
    public final void k(ArrayList arrayList) {
        nw nwVar = this.c;
        if (nwVar != null) {
            arrayList.add(nwVar);
        }
        nw nwVar2 = this.d;
        if (nwVar2 != null) {
            arrayList.add(nwVar2);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        nw nwVar = this.c;
        if (nwVar != null) {
            nwVar.k(this);
        }
        nw nwVar2 = this.d;
        if (nwVar2 != null) {
            nwVar2.k(this);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        nw nwVar = this.c;
        if (nwVar != null) {
            nwVar.h(this);
        }
        nw nwVar2 = this.d;
        if (nwVar2 != null) {
            nwVar2.h(this);
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        if (this.n != null) {
            nw nwVar = this.c;
            sm5 sm5Var = this.a;
            int i = 0;
            if (nwVar != null) {
                canvas.save();
                canvas.translate(this.f, this.h);
                o.s(sm5Var, canvas, this, 0);
                this.c.d(canvas, this);
                canvas.restore();
                i = 1;
            }
            if (this.d != null) {
                canvas.save();
                canvas.translate(this.f, this.e);
                o.s(sm5Var, canvas, this, i);
                this.d.d(canvas, this);
                canvas.restore();
            }
        }
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        CharSequence g;
        CharSequence g2;
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName("android.widget.TextView");
        accessibilityNodeInfo.setEnabled(true);
        accessibilityNodeInfo.setClickable(false);
        accessibilityNodeInfo.setLongClickable(false);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        nw nwVar = this.c;
        px pxVar = this.b;
        sm5 sm5Var = this.a;
        if (nwVar != null && (g2 = o.g(sm5Var, pxVar, nwVar)) != null) {
            spannableStringBuilder.append(g2);
        }
        nw nwVar2 = this.d;
        if (nwVar2 != null && (g = o.g(sm5Var, pxVar, nwVar2)) != null) {
            if (spannableStringBuilder.length() > 0) {
                spannableStringBuilder.append((CharSequence) ", ");
            }
            spannableStringBuilder.append(g);
        }
        if (spannableStringBuilder.length() == 0) {
            return;
        }
        spannableStringBuilder.append((CharSequence) ", ").append((CharSequence) pf6.M0(2131754854, null));
        accessibilityNodeInfo.setText(spannableStringBuilder);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        tv tvVar;
        int i3;
        int i4;
        int size = View.MeasureSpec.getSize(i);
        sm5 sm5Var = this.a;
        sm5Var.getClass();
        this.f = ol.M(18.0f);
        sm5Var.getClass();
        this.h = ol.M(8.0f);
        TL_iv.pageBlockPullquote pageblockpullquote = this.n;
        if (pageblockpullquote != null) {
            TL_iv.RichText richText = pageblockpullquote.text;
            sm5 sm5Var2 = this.a;
            tvVar = this;
            nw m = o.m(sm5Var2, tvVar, null, richText, op8.h(sm5Var2, 36.0f, size), this.h, this.n, this.b);
            tvVar.c = m;
            if (m != null) {
                sm5Var.getClass();
                i4 = tvVar.c.d.getHeight() + ol.M(8.0f);
                nw nwVar = tvVar.c;
                nwVar.s = tvVar.f;
                nwVar.w = tvVar.h;
            } else {
                i4 = 0;
            }
            i3 = i4;
            tvVar.e = ol.M(2.0f) + i3;
            TL_iv.RichText richText2 = tvVar.n.caption;
            sm5 sm5Var3 = tvVar.a;
            nw m2 = o.m(sm5Var3, tvVar, null, richText2, op8.h(sm5Var3, 36.0f, size), tvVar.e, tvVar.n, tvVar.b);
            tvVar.d = m2;
            if (m2 != null) {
                sm5Var.getClass();
                i3 += tvVar.d.d.getHeight() + ol.M(8.0f);
                nw nwVar2 = tvVar.d;
                nwVar2.s = tvVar.f;
                nwVar2.w = tvVar.e;
            }
            if (i3 != 0) {
                i3 = op8.C(sm5Var, 8.0f, i3);
            }
        } else {
            tvVar = this;
            i3 = 1;
        }
        tvVar.setMeasuredDimension(size, i3);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (!o.i(this.a, this.b, motionEvent, this, this.c, this.f, this.h)) {
            if (!o.i(this.a, this.b, motionEvent, this, this.d, this.f, this.e) && !super.onTouchEvent(motionEvent)) {
                return false;
            }
            return true;
        }
        return true;
    }

    public void setBlock(TL_iv.pageBlockPullquote pageblockpullquote) {
        this.n = pageblockpullquote;
        requestLayout();
    }
}
