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
public final class du extends View implements xpb, dw {
    public final al5 a;
    public final dx b;
    public bw c;
    public bw d;
    public int e;
    public int f;
    public int h;
    public TL_iv.pageBlockBlockquote n;

    public du(Activity activity, al5 al5Var, dx dxVar) {
        super(activity);
        this.a = al5Var;
        this.b = dxVar;
    }

    @Override
    public int getBoundLeft() {
        int i;
        al5 al5Var = this.a;
        al5Var.getClass();
        int M = hl.M(18.0f);
        bw bwVar = this.c;
        if (bwVar != null) {
            i = Math.min(Integer.MAX_VALUE, (bwVar.m() + bwVar.s) - M);
        } else {
            i = Integer.MAX_VALUE;
        }
        bw bwVar2 = this.d;
        if (bwVar2 != null) {
            i = Math.min(i, (bwVar2.m() + bwVar2.s) - M);
        }
        if (i == Integer.MAX_VALUE) {
            return -1;
        }
        return tn8.h(al5Var, 18.0f, i);
    }

    @Override
    public int getBoundRight() {
        int i;
        al5 al5Var = this.a;
        al5Var.getClass();
        int M = hl.M(18.0f);
        bw bwVar = this.c;
        if (bwVar != null) {
            i = Math.max(Integer.MIN_VALUE, bwVar.n() + bwVar.s + M);
        } else {
            i = Integer.MIN_VALUE;
        }
        bw bwVar2 = this.d;
        if (bwVar2 != null) {
            i = Math.max(i, bwVar2.n() + bwVar2.s + M);
        }
        if (i == Integer.MIN_VALUE) {
            return -1;
        }
        return tn8.C(al5Var, 18.0f, i);
    }

    @Override
    public int getLastLineBoundRight() {
        bw bwVar = this.d;
        al5 al5Var = this.a;
        if (bwVar != null) {
            int o = bwVar.o() + bwVar.s;
            al5Var.getClass();
            return hl.M(18.0f) + o;
        }
        bw bwVar2 = this.c;
        if (bwVar2 != null) {
            int o2 = bwVar2.o() + bwVar2.s;
            al5Var.getClass();
            return hl.M(18.0f) + o2;
        }
        return -1;
    }

    public int getMinWidth() {
        return tn8.a(this);
    }

    @Override
    public final void k(ArrayList arrayList) {
        bw bwVar = this.c;
        if (bwVar != null) {
            arrayList.add(bwVar);
        }
        bw bwVar2 = this.d;
        if (bwVar2 != null) {
            arrayList.add(bwVar2);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        bw bwVar = this.c;
        if (bwVar != null) {
            bwVar.k(this);
        }
        bw bwVar2 = this.d;
        if (bwVar2 != null) {
            bwVar2.k(this);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        bw bwVar = this.c;
        if (bwVar != null) {
            bwVar.h(this);
        }
        bw bwVar2 = this.d;
        if (bwVar2 != null) {
            bwVar2.h(this);
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        if (this.n == null) {
            return;
        }
        bw bwVar = this.c;
        al5 al5Var = this.a;
        int i = 0;
        if (bwVar != null) {
            canvas.save();
            canvas.translate(this.f, this.h);
            o.s(al5Var, canvas, this, 0);
            this.c.d(canvas, this);
            canvas.restore();
            i = 1;
        }
        if (this.d != null) {
            canvas.save();
            canvas.translate(this.f, this.e);
            o.s(al5Var, canvas, this, i);
            this.d.d(canvas, this);
            canvas.restore();
        }
        dx dxVar = this.b;
        if (dxVar != null && dxVar.H) {
            int measuredWidth = getMeasuredWidth() - hl.M(20.0f);
            canvas.drawRect(measuredWidth, hl.M(6.0f), hl.M(2.0f) + measuredWidth, getMeasuredHeight() - hl.M(6.0f), o.s1);
        } else {
            al5Var.getClass();
            al5Var.getClass();
            canvas.drawRect(hl.M((this.n.level * 14) + 18), hl.M(6.0f), hl.M((this.n.level * 14) + 20), getMeasuredHeight() - hl.M(6.0f), o.s1);
        }
        o.r(canvas, al5Var, this.n, getMeasuredHeight());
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
        bw bwVar = this.c;
        dx dxVar = this.b;
        al5 al5Var = this.a;
        if (bwVar != null && (g2 = o.g(al5Var, dxVar, bwVar)) != null) {
            spannableStringBuilder.append(g2);
        }
        bw bwVar2 = this.d;
        if (bwVar2 != null && (g = o.g(al5Var, dxVar, bwVar2)) != null) {
            if (spannableStringBuilder.length() > 0) {
                spannableStringBuilder.append((CharSequence) ", ");
            }
            spannableStringBuilder.append(g);
        }
        if (spannableStringBuilder.length() == 0) {
            return;
        }
        spannableStringBuilder.append((CharSequence) ", ").append((CharSequence) xd6.M0(2131754868, null));
        accessibilityNodeInfo.setText(spannableStringBuilder);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        du duVar;
        int i3;
        int size = View.MeasureSpec.getSize(i);
        al5 al5Var = this.a;
        al5Var.getClass();
        this.h = hl.M(8.0f);
        if (this.n != null) {
            int h = tn8.h(al5Var, 50.0f, size);
            int i4 = this.n.level;
            if (i4 > 0) {
                h -= hl.M(i4 * 14);
            }
            int i5 = h;
            TL_iv.pageBlockBlockquote pageblockblockquote = this.n;
            duVar = this;
            bw m = o.m(this.a, duVar, null, pageblockblockquote.text, i5, this.h, pageblockblockquote, this.b);
            duVar.c = m;
            if (m != null) {
                al5Var.getClass();
                i3 = duVar.c.d.getHeight() + hl.M(8.0f);
            } else {
                i3 = 0;
            }
            int i6 = duVar.n.level;
            dx dxVar = duVar.b;
            if (i6 > 0) {
                if (dxVar != null && dxVar.H) {
                    duVar.f = hl.M((i6 * 14) + 14);
                } else {
                    duVar.f = tn8.C(al5Var, 32.0f, hl.M(i6 * 14));
                }
            } else if (dxVar != null && dxVar.H) {
                duVar.f = hl.M(14.0f);
            } else {
                al5Var.getClass();
                duVar.f = hl.M(32.0f);
            }
            int C = tn8.C(al5Var, 8.0f, i3);
            duVar.e = C;
            TL_iv.pageBlockBlockquote pageblockblockquote2 = duVar.n;
            bw m2 = o.m(duVar.a, duVar, null, pageblockblockquote2.caption, i5, C, pageblockblockquote2, duVar.b);
            duVar.d = m2;
            if (m2 != null) {
                al5Var.getClass();
                i3 += duVar.d.d.getHeight() + hl.M(8.0f);
            }
            if (i3 != 0) {
                i3 = tn8.C(al5Var, 8.0f, i3);
            }
            bw bwVar = duVar.c;
            if (bwVar != null) {
                bwVar.s = duVar.f;
                bwVar.w = duVar.h;
            }
            bw bwVar2 = duVar.d;
            if (bwVar2 != null) {
                bwVar2.s = duVar.f;
                bwVar2.w = duVar.e;
            }
        } else {
            duVar = this;
            i3 = 1;
        }
        duVar.setMeasuredDimension(size, i3);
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
