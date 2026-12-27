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
public final class aw extends View implements ppd, ay {
    public final zu5 a;
    public final bz b;
    public yx c;
    public yx d;
    public int e;
    public int f;
    public int h;
    public TL_iv.pageBlockBlockquote n;

    public aw(Activity activity, zu5 zu5Var, bz bzVar) {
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
        zu5 zu5Var = this.a;
        zu5Var.getClass();
        int M = an.M(18.0f);
        yx yxVar = this.c;
        if (yxVar != null) {
            i = Math.min(Integer.MAX_VALUE, (yxVar.m() + yxVar.s) - M);
        } else {
            i = Integer.MAX_VALUE;
        }
        yx yxVar2 = this.d;
        if (yxVar2 != null) {
            i = Math.min(i, (yxVar2.m() + yxVar2.s) - M);
        }
        if (i == Integer.MAX_VALUE) {
            return -1;
        }
        return g19.i(zu5Var, 18.0f, i);
    }

    @Override
    public int getBoundRight() {
        int i;
        zu5 zu5Var = this.a;
        zu5Var.getClass();
        int M = an.M(18.0f);
        yx yxVar = this.c;
        if (yxVar != null) {
            i = Math.max(Integer.MIN_VALUE, yxVar.n() + yxVar.s + M);
        } else {
            i = Integer.MIN_VALUE;
        }
        yx yxVar2 = this.d;
        if (yxVar2 != null) {
            i = Math.max(i, yxVar2.n() + yxVar2.s + M);
        }
        if (i == Integer.MIN_VALUE) {
            return -1;
        }
        return g19.D(zu5Var, 18.0f, i);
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
        if (this.n == null) {
            return;
        }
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
        bz bzVar = this.b;
        if (bzVar != null && bzVar.K) {
            int measuredWidth = getMeasuredWidth() - an.M(20.0f);
            canvas.drawRect(measuredWidth, an.M(6.0f), an.M(2.0f) + measuredWidth, getMeasuredHeight() - an.M(6.0f), o.v1);
        } else {
            zu5Var.getClass();
            zu5Var.getClass();
            canvas.drawRect(an.M((this.n.level * 14) + 18), an.M(6.0f), an.M((this.n.level * 14) + 20), getMeasuredHeight() - an.M(6.0f), o.v1);
        }
        o.r(canvas, zu5Var, this.n, getMeasuredHeight());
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
        spannableStringBuilder.append((CharSequence) ", ").append((CharSequence) qo6.M0(2131754868, null));
        accessibilityNodeInfo.setText(spannableStringBuilder);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        aw awVar;
        int i3;
        int size = View.MeasureSpec.getSize(i);
        zu5 zu5Var = this.a;
        zu5Var.getClass();
        this.h = an.M(8.0f);
        if (this.n != null) {
            int i4 = g19.i(zu5Var, 50.0f, size);
            int i5 = this.n.level;
            if (i5 > 0) {
                i4 -= an.M(i5 * 14);
            }
            int i6 = i4;
            TL_iv.pageBlockBlockquote pageblockblockquote = this.n;
            awVar = this;
            yx m = o.m(this.a, awVar, null, pageblockblockquote.text, i6, this.h, pageblockblockquote, this.b);
            awVar.c = m;
            if (m != null) {
                zu5Var.getClass();
                i3 = awVar.c.d.getHeight() + an.M(8.0f);
            } else {
                i3 = 0;
            }
            int i7 = awVar.n.level;
            bz bzVar = awVar.b;
            if (i7 > 0) {
                if (bzVar != null && bzVar.K) {
                    awVar.f = an.M((i7 * 14) + 14);
                } else {
                    awVar.f = g19.D(zu5Var, 32.0f, an.M(i7 * 14));
                }
            } else if (bzVar != null && bzVar.K) {
                awVar.f = an.M(14.0f);
            } else {
                zu5Var.getClass();
                awVar.f = an.M(32.0f);
            }
            int D = g19.D(zu5Var, 8.0f, i3);
            awVar.e = D;
            TL_iv.pageBlockBlockquote pageblockblockquote2 = awVar.n;
            yx m2 = o.m(awVar.a, awVar, null, pageblockblockquote2.caption, i6, D, pageblockblockquote2, awVar.b);
            awVar.d = m2;
            if (m2 != null) {
                zu5Var.getClass();
                i3 += awVar.d.d.getHeight() + an.M(8.0f);
            }
            if (i3 != 0) {
                i3 = g19.D(zu5Var, 8.0f, i3);
            }
            yx yxVar = awVar.c;
            if (yxVar != null) {
                yxVar.s = awVar.f;
                yxVar.w = awVar.h;
            }
            yx yxVar2 = awVar.d;
            if (yxVar2 != null) {
                yxVar2.s = awVar.f;
                yxVar2.w = awVar.e;
            }
        } else {
            awVar = this;
            i3 = 1;
        }
        awVar.setMeasuredDimension(size, i3);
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
