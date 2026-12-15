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
public final class av extends View implements iwb, ax {
    public final jp5 a;
    public final ay b;
    public yw c;
    public yw d;
    public int e;
    public int f;
    public int h;
    public TL_iv.pageBlockBlockquote n;

    public av(Activity activity, jp5 jp5Var, ay ayVar) {
        super(activity);
        this.a = jp5Var;
        this.b = ayVar;
    }

    @Override
    public int getBoundLeft() {
        int i;
        jp5 jp5Var = this.a;
        jp5Var.getClass();
        int M = bm.M(18.0f);
        yw ywVar = this.c;
        if (ywVar != null) {
            i = Math.min(Integer.MAX_VALUE, (ywVar.m() + ywVar.s) - M);
        } else {
            i = Integer.MAX_VALUE;
        }
        yw ywVar2 = this.d;
        if (ywVar2 != null) {
            i = Math.min(i, (ywVar2.m() + ywVar2.s) - M);
        }
        if (i == Integer.MAX_VALUE) {
            return -1;
        }
        return ft8.h(jp5Var, 18.0f, i);
    }

    @Override
    public int getBoundRight() {
        int i;
        jp5 jp5Var = this.a;
        jp5Var.getClass();
        int M = bm.M(18.0f);
        yw ywVar = this.c;
        if (ywVar != null) {
            i = Math.max(Integer.MIN_VALUE, ywVar.n() + ywVar.s + M);
        } else {
            i = Integer.MIN_VALUE;
        }
        yw ywVar2 = this.d;
        if (ywVar2 != null) {
            i = Math.max(i, ywVar2.n() + ywVar2.s + M);
        }
        if (i == Integer.MIN_VALUE) {
            return -1;
        }
        return ft8.D(jp5Var, 18.0f, i);
    }

    @Override
    public int getLastLineBoundRight() {
        yw ywVar = this.d;
        jp5 jp5Var = this.a;
        if (ywVar != null) {
            int o = ywVar.o() + ywVar.s;
            jp5Var.getClass();
            return bm.M(18.0f) + o;
        }
        yw ywVar2 = this.c;
        if (ywVar2 != null) {
            int o2 = ywVar2.o() + ywVar2.s;
            jp5Var.getClass();
            return bm.M(18.0f) + o2;
        }
        return -1;
    }

    public int getMinWidth() {
        return ft8.a(this);
    }

    @Override
    public final void j(ArrayList arrayList) {
        yw ywVar = this.c;
        if (ywVar != null) {
            arrayList.add(ywVar);
        }
        yw ywVar2 = this.d;
        if (ywVar2 != null) {
            arrayList.add(ywVar2);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        yw ywVar = this.c;
        if (ywVar != null) {
            ywVar.k(this);
        }
        yw ywVar2 = this.d;
        if (ywVar2 != null) {
            ywVar2.k(this);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        yw ywVar = this.c;
        if (ywVar != null) {
            ywVar.h(this);
        }
        yw ywVar2 = this.d;
        if (ywVar2 != null) {
            ywVar2.h(this);
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        if (this.n == null) {
            return;
        }
        yw ywVar = this.c;
        jp5 jp5Var = this.a;
        int i = 0;
        if (ywVar != null) {
            canvas.save();
            canvas.translate(this.f, this.h);
            o.s(jp5Var, canvas, this, 0);
            this.c.d(canvas, this);
            canvas.restore();
            i = 1;
        }
        if (this.d != null) {
            canvas.save();
            canvas.translate(this.f, this.e);
            o.s(jp5Var, canvas, this, i);
            this.d.d(canvas, this);
            canvas.restore();
        }
        ay ayVar = this.b;
        if (ayVar != null && ayVar.H) {
            int measuredWidth = getMeasuredWidth() - bm.M(20.0f);
            canvas.drawRect(measuredWidth, bm.M(6.0f), bm.M(2.0f) + measuredWidth, getMeasuredHeight() - bm.M(6.0f), o.s1);
        } else {
            jp5Var.getClass();
            jp5Var.getClass();
            canvas.drawRect(bm.M((this.n.level * 14) + 18), bm.M(6.0f), bm.M((this.n.level * 14) + 20), getMeasuredHeight() - bm.M(6.0f), o.s1);
        }
        o.r(canvas, jp5Var, this.n, getMeasuredHeight());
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
        yw ywVar = this.c;
        ay ayVar = this.b;
        jp5 jp5Var = this.a;
        if (ywVar != null && (g2 = o.g(jp5Var, ayVar, ywVar)) != null) {
            spannableStringBuilder.append(g2);
        }
        yw ywVar2 = this.d;
        if (ywVar2 != null && (g = o.g(jp5Var, ayVar, ywVar2)) != null) {
            if (spannableStringBuilder.length() > 0) {
                spannableStringBuilder.append((CharSequence) ", ");
            }
            spannableStringBuilder.append(g);
        }
        if (spannableStringBuilder.length() == 0) {
            return;
        }
        spannableStringBuilder.append((CharSequence) ", ").append((CharSequence) ki6.M0(2131754868, null));
        accessibilityNodeInfo.setText(spannableStringBuilder);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        av avVar;
        int i3;
        int size = View.MeasureSpec.getSize(i);
        jp5 jp5Var = this.a;
        jp5Var.getClass();
        this.h = bm.M(8.0f);
        if (this.n != null) {
            int h = ft8.h(jp5Var, 50.0f, size);
            int i4 = this.n.level;
            if (i4 > 0) {
                h -= bm.M(i4 * 14);
            }
            int i5 = h;
            TL_iv.pageBlockBlockquote pageblockblockquote = this.n;
            avVar = this;
            yw m = o.m(this.a, avVar, null, pageblockblockquote.text, i5, this.h, pageblockblockquote, this.b);
            avVar.c = m;
            if (m != null) {
                jp5Var.getClass();
                i3 = avVar.c.d.getHeight() + bm.M(8.0f);
            } else {
                i3 = 0;
            }
            int i6 = avVar.n.level;
            ay ayVar = avVar.b;
            if (i6 > 0) {
                if (ayVar != null && ayVar.H) {
                    avVar.f = bm.M((i6 * 14) + 14);
                } else {
                    avVar.f = ft8.D(jp5Var, 32.0f, bm.M(i6 * 14));
                }
            } else if (ayVar != null && ayVar.H) {
                avVar.f = bm.M(14.0f);
            } else {
                jp5Var.getClass();
                avVar.f = bm.M(32.0f);
            }
            int D = ft8.D(jp5Var, 8.0f, i3);
            avVar.e = D;
            TL_iv.pageBlockBlockquote pageblockblockquote2 = avVar.n;
            yw m2 = o.m(avVar.a, avVar, null, pageblockblockquote2.caption, i5, D, pageblockblockquote2, avVar.b);
            avVar.d = m2;
            if (m2 != null) {
                jp5Var.getClass();
                i3 += avVar.d.d.getHeight() + bm.M(8.0f);
            }
            if (i3 != 0) {
                i3 = ft8.D(jp5Var, 8.0f, i3);
            }
            yw ywVar = avVar.c;
            if (ywVar != null) {
                ywVar.s = avVar.f;
                ywVar.w = avVar.h;
            }
            yw ywVar2 = avVar.d;
            if (ywVar2 != null) {
                ywVar2.s = avVar.f;
                ywVar2.w = avVar.e;
            }
        } else {
            avVar = this;
            i3 = 1;
        }
        avVar.setMeasuredDimension(size, i3);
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
