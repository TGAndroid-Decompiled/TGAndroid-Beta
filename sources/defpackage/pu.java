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
public final class pu extends View implements xrb, pw {
    public final rm5 a;
    public final px b;
    public nw c;
    public nw d;
    public int e;
    public int f;
    public int h;
    public TL_iv.pageBlockBlockquote n;

    public pu(Activity activity, rm5 rm5Var, px pxVar) {
        super(activity);
        this.a = rm5Var;
        this.b = pxVar;
    }

    @Override
    public int getBoundLeft() {
        int i;
        rm5 rm5Var = this.a;
        rm5Var.getClass();
        int M = ol.M(18.0f);
        nw nwVar = this.c;
        if (nwVar != null) {
            i = Math.min(Integer.MAX_VALUE, (nwVar.m() + nwVar.s) - M);
        } else {
            i = Integer.MAX_VALUE;
        }
        nw nwVar2 = this.d;
        if (nwVar2 != null) {
            i = Math.min(i, (nwVar2.m() + nwVar2.s) - M);
        }
        if (i == Integer.MAX_VALUE) {
            return -1;
        }
        return np8.h(rm5Var, 18.0f, i);
    }

    @Override
    public int getBoundRight() {
        int i;
        rm5 rm5Var = this.a;
        rm5Var.getClass();
        int M = ol.M(18.0f);
        nw nwVar = this.c;
        if (nwVar != null) {
            i = Math.max(Integer.MIN_VALUE, nwVar.n() + nwVar.s + M);
        } else {
            i = Integer.MIN_VALUE;
        }
        nw nwVar2 = this.d;
        if (nwVar2 != null) {
            i = Math.max(i, nwVar2.n() + nwVar2.s + M);
        }
        if (i == Integer.MIN_VALUE) {
            return -1;
        }
        return np8.C(rm5Var, 18.0f, i);
    }

    @Override
    public int getLastLineBoundRight() {
        nw nwVar = this.d;
        rm5 rm5Var = this.a;
        if (nwVar != null) {
            int o = nwVar.o() + nwVar.s;
            rm5Var.getClass();
            return ol.M(18.0f) + o;
        }
        nw nwVar2 = this.c;
        if (nwVar2 != null) {
            int o2 = nwVar2.o() + nwVar2.s;
            rm5Var.getClass();
            return ol.M(18.0f) + o2;
        }
        return -1;
    }

    public int getMinWidth() {
        return np8.a(this);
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
        if (this.n == null) {
            return;
        }
        nw nwVar = this.c;
        rm5 rm5Var = this.a;
        int i = 0;
        if (nwVar != null) {
            canvas.save();
            canvas.translate(this.f, this.h);
            o.s(rm5Var, canvas, this, 0);
            this.c.d(canvas, this);
            canvas.restore();
            i = 1;
        }
        if (this.d != null) {
            canvas.save();
            canvas.translate(this.f, this.e);
            o.s(rm5Var, canvas, this, i);
            this.d.d(canvas, this);
            canvas.restore();
        }
        px pxVar = this.b;
        if (pxVar != null && pxVar.H) {
            int measuredWidth = getMeasuredWidth() - ol.M(20.0f);
            canvas.drawRect(measuredWidth, ol.M(6.0f), ol.M(2.0f) + measuredWidth, getMeasuredHeight() - ol.M(6.0f), o.s1);
        } else {
            rm5Var.getClass();
            rm5Var.getClass();
            canvas.drawRect(ol.M((this.n.level * 14) + 18), ol.M(6.0f), ol.M((this.n.level * 14) + 20), getMeasuredHeight() - ol.M(6.0f), o.s1);
        }
        o.r(canvas, rm5Var, this.n, getMeasuredHeight());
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
        rm5 rm5Var = this.a;
        if (nwVar != null && (g2 = o.g(rm5Var, pxVar, nwVar)) != null) {
            spannableStringBuilder.append(g2);
        }
        nw nwVar2 = this.d;
        if (nwVar2 != null && (g = o.g(rm5Var, pxVar, nwVar2)) != null) {
            if (spannableStringBuilder.length() > 0) {
                spannableStringBuilder.append((CharSequence) ", ");
            }
            spannableStringBuilder.append(g);
        }
        if (spannableStringBuilder.length() == 0) {
            return;
        }
        spannableStringBuilder.append((CharSequence) ", ").append((CharSequence) of6.M0(2131754868, null));
        accessibilityNodeInfo.setText(spannableStringBuilder);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        pu puVar;
        int i3;
        int size = View.MeasureSpec.getSize(i);
        rm5 rm5Var = this.a;
        rm5Var.getClass();
        this.h = ol.M(8.0f);
        if (this.n != null) {
            int h = np8.h(rm5Var, 50.0f, size);
            int i4 = this.n.level;
            if (i4 > 0) {
                h -= ol.M(i4 * 14);
            }
            int i5 = h;
            TL_iv.pageBlockBlockquote pageblockblockquote = this.n;
            puVar = this;
            nw m = o.m(this.a, puVar, null, pageblockblockquote.text, i5, this.h, pageblockblockquote, this.b);
            puVar.c = m;
            if (m != null) {
                rm5Var.getClass();
                i3 = puVar.c.d.getHeight() + ol.M(8.0f);
            } else {
                i3 = 0;
            }
            int i6 = puVar.n.level;
            px pxVar = puVar.b;
            if (i6 > 0) {
                if (pxVar != null && pxVar.H) {
                    puVar.f = ol.M((i6 * 14) + 14);
                } else {
                    puVar.f = np8.C(rm5Var, 32.0f, ol.M(i6 * 14));
                }
            } else if (pxVar != null && pxVar.H) {
                puVar.f = ol.M(14.0f);
            } else {
                rm5Var.getClass();
                puVar.f = ol.M(32.0f);
            }
            int C = np8.C(rm5Var, 8.0f, i3);
            puVar.e = C;
            TL_iv.pageBlockBlockquote pageblockblockquote2 = puVar.n;
            nw m2 = o.m(puVar.a, puVar, null, pageblockblockquote2.caption, i5, C, pageblockblockquote2, puVar.b);
            puVar.d = m2;
            if (m2 != null) {
                rm5Var.getClass();
                i3 += puVar.d.d.getHeight() + ol.M(8.0f);
            }
            if (i3 != 0) {
                i3 = np8.C(rm5Var, 8.0f, i3);
            }
            nw nwVar = puVar.c;
            if (nwVar != null) {
                nwVar.s = puVar.f;
                nwVar.w = puVar.h;
            }
            nw nwVar2 = puVar.d;
            if (nwVar2 != null) {
                nwVar2.s = puVar.f;
                nwVar2.w = puVar.e;
            }
        } else {
            puVar = this;
            i3 = 1;
        }
        puVar.setMeasuredDimension(size, i3);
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

    public void setBlock(TL_iv.pageBlockBlockquote pageblockblockquote) {
        this.n = pageblockblockquote;
        requestLayout();
    }
}
