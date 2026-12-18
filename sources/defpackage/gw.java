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
public final class gw extends View implements j4c, cx {
    public final bu5 a;
    public final dy b;
    public ax c;
    public ax d;
    public int e;
    public int f;
    public int h;
    public TL_iv.pageBlockPullquote n;

    public gw(Activity activity, bu5 bu5Var, dy dyVar) {
        super(activity);
        this.a = bu5Var;
        this.b = dyVar;
    }

    @Override
    public int getBoundLeft() {
        int i;
        ax axVar = this.c;
        if (axVar != null) {
            i = Math.min(Integer.MAX_VALUE, axVar.m() + axVar.s);
        } else {
            i = Integer.MAX_VALUE;
        }
        ax axVar2 = this.d;
        if (axVar2 != null) {
            i = Math.min(i, axVar2.m() + axVar2.s);
        }
        if (i == Integer.MAX_VALUE) {
            return -1;
        }
        return wz8.h(this.a, 18.0f, i);
    }

    @Override
    public int getBoundRight() {
        int i;
        ax axVar = this.c;
        if (axVar != null) {
            i = Math.max(Integer.MIN_VALUE, axVar.n() + axVar.s);
        } else {
            i = Integer.MIN_VALUE;
        }
        ax axVar2 = this.d;
        if (axVar2 != null) {
            i = Math.max(i, axVar2.n() + axVar2.s);
        }
        if (i == Integer.MIN_VALUE) {
            return -1;
        }
        return wz8.D(this.a, 18.0f, i);
    }

    @Override
    public int getLastLineBoundRight() {
        ax axVar = this.d;
        bu5 bu5Var = this.a;
        if (axVar != null) {
            int o = axVar.o() + axVar.s;
            bu5Var.getClass();
            return cm.M(18.0f) + o;
        }
        ax axVar2 = this.c;
        if (axVar2 != null) {
            int o2 = axVar2.o() + axVar2.s;
            bu5Var.getClass();
            return cm.M(18.0f) + o2;
        }
        return -1;
    }

    public int getMinWidth() {
        return wz8.a(this);
    }

    @Override
    public final void j(ArrayList arrayList) {
        ax axVar = this.c;
        if (axVar != null) {
            arrayList.add(axVar);
        }
        ax axVar2 = this.d;
        if (axVar2 != null) {
            arrayList.add(axVar2);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ax axVar = this.c;
        if (axVar != null) {
            axVar.k(this);
        }
        ax axVar2 = this.d;
        if (axVar2 != null) {
            axVar2.k(this);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ax axVar = this.c;
        if (axVar != null) {
            axVar.h(this);
        }
        ax axVar2 = this.d;
        if (axVar2 != null) {
            axVar2.h(this);
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        if (this.n != null) {
            ax axVar = this.c;
            bu5 bu5Var = this.a;
            int i = 0;
            if (axVar != null) {
                canvas.save();
                canvas.translate(this.f, this.h);
                o.s(bu5Var, canvas, this, 0);
                this.c.d(canvas, this);
                canvas.restore();
                i = 1;
            }
            if (this.d != null) {
                canvas.save();
                canvas.translate(this.f, this.e);
                o.s(bu5Var, canvas, this, i);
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
        ax axVar = this.c;
        dy dyVar = this.b;
        bu5 bu5Var = this.a;
        if (axVar != null && (g2 = o.g(bu5Var, dyVar, axVar)) != null) {
            spannableStringBuilder.append(g2);
        }
        ax axVar2 = this.d;
        if (axVar2 != null && (g = o.g(bu5Var, dyVar, axVar2)) != null) {
            if (spannableStringBuilder.length() > 0) {
                spannableStringBuilder.append((CharSequence) ", ");
            }
            spannableStringBuilder.append(g);
        }
        if (spannableStringBuilder.length() == 0) {
            return;
        }
        spannableStringBuilder.append((CharSequence) ", ").append((CharSequence) on6.M0(2131754854, null));
        accessibilityNodeInfo.setText(spannableStringBuilder);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        gw gwVar;
        int i3;
        int i4;
        int size = View.MeasureSpec.getSize(i);
        bu5 bu5Var = this.a;
        bu5Var.getClass();
        this.f = cm.M(18.0f);
        bu5Var.getClass();
        this.h = cm.M(8.0f);
        TL_iv.pageBlockPullquote pageblockpullquote = this.n;
        if (pageblockpullquote != null) {
            TL_iv.RichText richText = pageblockpullquote.text;
            bu5 bu5Var2 = this.a;
            gwVar = this;
            ax m = o.m(bu5Var2, gwVar, null, richText, wz8.h(bu5Var2, 36.0f, size), this.h, this.n, this.b);
            gwVar.c = m;
            if (m != null) {
                bu5Var.getClass();
                i4 = gwVar.c.d.getHeight() + cm.M(8.0f);
                ax axVar = gwVar.c;
                axVar.s = gwVar.f;
                axVar.w = gwVar.h;
            } else {
                i4 = 0;
            }
            i3 = i4;
            gwVar.e = cm.M(2.0f) + i3;
            TL_iv.RichText richText2 = gwVar.n.caption;
            bu5 bu5Var3 = gwVar.a;
            ax m2 = o.m(bu5Var3, gwVar, null, richText2, wz8.h(bu5Var3, 36.0f, size), gwVar.e, gwVar.n, gwVar.b);
            gwVar.d = m2;
            if (m2 != null) {
                bu5Var.getClass();
                i3 += gwVar.d.d.getHeight() + cm.M(8.0f);
                ax axVar2 = gwVar.d;
                axVar2.s = gwVar.f;
                axVar2.w = gwVar.e;
            }
            if (i3 != 0) {
                i3 = wz8.D(bu5Var, 8.0f, i3);
            }
        } else {
            gwVar = this;
            i3 = 1;
        }
        gwVar.setMeasuredDimension(size, i3);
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
