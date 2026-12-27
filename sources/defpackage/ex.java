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
public final class ex extends View implements ppd, ay {
    public final zu5 a;
    public final bz b;
    public yx c;
    public yx d;
    public int e;
    public int f;
    public int h;
    public TL_iv.pageBlockPullquote n;

    public ex(Activity activity, zu5 zu5Var, bz bzVar) {
        super(activity);
        this.a = zu5Var;
        this.b = bzVar;
    }

    @Override
    public final void g(ArrayList arrayList) {
        yx yxVar = this.c;
        if (yxVar != null) {
            arrayList.add(yxVar);
        }
        yx yxVar2 = this.d;
        if (yxVar2 != null) {
            arrayList.add(yxVar2);
        }
    }

    @Override
    public int getBoundLeft() {
        int i;
        yx yxVar = this.c;
        if (yxVar != null) {
            i = Math.min(Integer.MAX_VALUE, yxVar.m() + yxVar.s);
        } else {
            i = Integer.MAX_VALUE;
        }
        yx yxVar2 = this.d;
        if (yxVar2 != null) {
            i = Math.min(i, yxVar2.m() + yxVar2.s);
        }
        if (i == Integer.MAX_VALUE) {
            return -1;
        }
        return g19.i(this.a, 18.0f, i);
    }

    @Override
    public int getBoundRight() {
        int i;
        yx yxVar = this.c;
        if (yxVar != null) {
            i = Math.max(Integer.MIN_VALUE, yxVar.n() + yxVar.s);
        } else {
            i = Integer.MIN_VALUE;
        }
        yx yxVar2 = this.d;
        if (yxVar2 != null) {
            i = Math.max(i, yxVar2.n() + yxVar2.s);
        }
        if (i == Integer.MIN_VALUE) {
            return -1;
        }
        return g19.D(this.a, 18.0f, i);
    }

    @Override
    public int getLastLineBoundRight() {
        yx yxVar = this.d;
        zu5 zu5Var = this.a;
        if (yxVar != null) {
            int o = yxVar.o() + yxVar.s;
            zu5Var.getClass();
            return an.M(18.0f) + o;
        }
        yx yxVar2 = this.c;
        if (yxVar2 != null) {
            int o2 = yxVar2.o() + yxVar2.s;
            zu5Var.getClass();
            return an.M(18.0f) + o2;
        }
        return -1;
    }

    public int getMinWidth() {
        return g19.a(this);
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        yx yxVar = this.c;
        if (yxVar != null) {
            yxVar.k(this);
        }
        yx yxVar2 = this.d;
        if (yxVar2 != null) {
            yxVar2.k(this);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        yx yxVar = this.c;
        if (yxVar != null) {
            yxVar.h(this);
        }
        yx yxVar2 = this.d;
        if (yxVar2 != null) {
            yxVar2.h(this);
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        if (this.n != null) {
            yx yxVar = this.c;
            zu5 zu5Var = this.a;
            int i = 0;
            if (yxVar != null) {
                canvas.save();
                canvas.translate(this.f, this.h);
                o.s(zu5Var, canvas, this, 0);
                this.c.d(canvas, this);
                canvas.restore();
                i = 1;
            }
            if (this.d != null) {
                canvas.save();
                canvas.translate(this.f, this.e);
                o.s(zu5Var, canvas, this, i);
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
        yx yxVar = this.c;
        bz bzVar = this.b;
        zu5 zu5Var = this.a;
        if (yxVar != null && (g2 = o.g(zu5Var, bzVar, yxVar)) != null) {
            spannableStringBuilder.append(g2);
        }
        yx yxVar2 = this.d;
        if (yxVar2 != null && (g = o.g(zu5Var, bzVar, yxVar2)) != null) {
            if (spannableStringBuilder.length() > 0) {
                spannableStringBuilder.append((CharSequence) ", ");
            }
            spannableStringBuilder.append(g);
        }
        if (spannableStringBuilder.length() == 0) {
            return;
        }
        spannableStringBuilder.append((CharSequence) ", ").append((CharSequence) qo6.M0(2131754854, null));
        accessibilityNodeInfo.setText(spannableStringBuilder);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        ex exVar;
        int i3;
        int i4;
        int size = View.MeasureSpec.getSize(i);
        zu5 zu5Var = this.a;
        zu5Var.getClass();
        this.f = an.M(18.0f);
        zu5Var.getClass();
        this.h = an.M(8.0f);
        TL_iv.pageBlockPullquote pageblockpullquote = this.n;
        if (pageblockpullquote != null) {
            TL_iv.RichText richText = pageblockpullquote.text;
            zu5 zu5Var2 = this.a;
            exVar = this;
            yx m = o.m(zu5Var2, exVar, null, richText, g19.i(zu5Var2, 36.0f, size), this.h, this.n, this.b);
            exVar.c = m;
            if (m != null) {
                zu5Var.getClass();
                i4 = exVar.c.d.getHeight() + an.M(8.0f);
                yx yxVar = exVar.c;
                yxVar.s = exVar.f;
                yxVar.w = exVar.h;
            } else {
                i4 = 0;
            }
            i3 = i4;
            exVar.e = an.M(2.0f) + i3;
            TL_iv.RichText richText2 = exVar.n.caption;
            zu5 zu5Var3 = exVar.a;
            yx m2 = o.m(zu5Var3, exVar, null, richText2, g19.i(zu5Var3, 36.0f, size), exVar.e, exVar.n, exVar.b);
            exVar.d = m2;
            if (m2 != null) {
                zu5Var.getClass();
                i3 += exVar.d.d.getHeight() + an.M(8.0f);
                yx yxVar2 = exVar.d;
                yxVar2.s = exVar.f;
                yxVar2.w = exVar.e;
            }
            if (i3 != 0) {
                i3 = g19.D(zu5Var, 8.0f, i3);
            }
        } else {
            exVar = this;
            i3 = 1;
        }
        exVar.setMeasuredDimension(size, i3);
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
