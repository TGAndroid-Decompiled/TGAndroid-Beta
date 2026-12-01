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
public final class cu extends View implements drb, cw {
    public final yl5 a;
    public final cx b;
    public aw c;
    public aw d;
    public int e;
    public int f;
    public int h;
    public TL_iv.pageBlockBlockquote n;

    public cu(Activity activity, yl5 yl5Var, cx cxVar) {
        super(activity);
        this.a = yl5Var;
        this.b = cxVar;
    }

    @Override
    public int getBoundLeft() {
        int i;
        yl5 yl5Var = this.a;
        yl5Var.getClass();
        int M = gl.M(18.0f);
        aw awVar = this.c;
        if (awVar != null) {
            i = Math.min(Integer.MAX_VALUE, (awVar.m() + awVar.s) - M);
        } else {
            i = Integer.MAX_VALUE;
        }
        aw awVar2 = this.d;
        if (awVar2 != null) {
            i = Math.min(i, (awVar2.m() + awVar2.s) - M);
        }
        if (i == Integer.MAX_VALUE) {
            return -1;
        }
        return yo8.h(yl5Var, 18.0f, i);
    }

    @Override
    public int getBoundRight() {
        int i;
        yl5 yl5Var = this.a;
        yl5Var.getClass();
        int M = gl.M(18.0f);
        aw awVar = this.c;
        if (awVar != null) {
            i = Math.max(Integer.MIN_VALUE, awVar.n() + awVar.s + M);
        } else {
            i = Integer.MIN_VALUE;
        }
        aw awVar2 = this.d;
        if (awVar2 != null) {
            i = Math.max(i, awVar2.n() + awVar2.s + M);
        }
        if (i == Integer.MIN_VALUE) {
            return -1;
        }
        return yo8.C(yl5Var, 18.0f, i);
    }

    @Override
    public int getLastLineBoundRight() {
        aw awVar = this.d;
        yl5 yl5Var = this.a;
        if (awVar != null) {
            int o = awVar.o() + awVar.s;
            yl5Var.getClass();
            return gl.M(18.0f) + o;
        }
        aw awVar2 = this.c;
        if (awVar2 != null) {
            int o2 = awVar2.o() + awVar2.s;
            yl5Var.getClass();
            return gl.M(18.0f) + o2;
        }
        return -1;
    }

    public int getMinWidth() {
        return yo8.a(this);
    }

    @Override
    public final void k(ArrayList arrayList) {
        aw awVar = this.c;
        if (awVar != null) {
            arrayList.add(awVar);
        }
        aw awVar2 = this.d;
        if (awVar2 != null) {
            arrayList.add(awVar2);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        aw awVar = this.c;
        if (awVar != null) {
            awVar.k(this);
        }
        aw awVar2 = this.d;
        if (awVar2 != null) {
            awVar2.k(this);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        aw awVar = this.c;
        if (awVar != null) {
            awVar.h(this);
        }
        aw awVar2 = this.d;
        if (awVar2 != null) {
            awVar2.h(this);
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        if (this.n == null) {
            return;
        }
        aw awVar = this.c;
        yl5 yl5Var = this.a;
        int i = 0;
        if (awVar != null) {
            canvas.save();
            canvas.translate(this.f, this.h);
            o.s(yl5Var, canvas, this, 0);
            this.c.d(canvas, this);
            canvas.restore();
            i = 1;
        }
        if (this.d != null) {
            canvas.save();
            canvas.translate(this.f, this.e);
            o.s(yl5Var, canvas, this, i);
            this.d.d(canvas, this);
            canvas.restore();
        }
        cx cxVar = this.b;
        if (cxVar != null && cxVar.H) {
            int measuredWidth = getMeasuredWidth() - gl.M(20.0f);
            canvas.drawRect(measuredWidth, gl.M(6.0f), gl.M(2.0f) + measuredWidth, getMeasuredHeight() - gl.M(6.0f), o.s1);
        } else {
            yl5Var.getClass();
            yl5Var.getClass();
            canvas.drawRect(gl.M((this.n.level * 14) + 18), gl.M(6.0f), gl.M((this.n.level * 14) + 20), getMeasuredHeight() - gl.M(6.0f), o.s1);
        }
        o.r(canvas, yl5Var, this.n, getMeasuredHeight());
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
        aw awVar = this.c;
        cx cxVar = this.b;
        yl5 yl5Var = this.a;
        if (awVar != null && (g2 = o.g(yl5Var, cxVar, awVar)) != null) {
            spannableStringBuilder.append(g2);
        }
        aw awVar2 = this.d;
        if (awVar2 != null && (g = o.g(yl5Var, cxVar, awVar2)) != null) {
            if (spannableStringBuilder.length() > 0) {
                spannableStringBuilder.append((CharSequence) ", ");
            }
            spannableStringBuilder.append(g);
        }
        if (spannableStringBuilder.length() == 0) {
            return;
        }
        spannableStringBuilder.append((CharSequence) ", ").append((CharSequence) ve6.M0(2131754868, null));
        accessibilityNodeInfo.setText(spannableStringBuilder);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        cu cuVar;
        int i3;
        int size = View.MeasureSpec.getSize(i);
        yl5 yl5Var = this.a;
        yl5Var.getClass();
        this.h = gl.M(8.0f);
        if (this.n != null) {
            int h = yo8.h(yl5Var, 50.0f, size);
            int i4 = this.n.level;
            if (i4 > 0) {
                h -= gl.M(i4 * 14);
            }
            int i5 = h;
            TL_iv.pageBlockBlockquote pageblockblockquote = this.n;
            cuVar = this;
            aw m = o.m(this.a, cuVar, null, pageblockblockquote.text, i5, this.h, pageblockblockquote, this.b);
            cuVar.c = m;
            if (m != null) {
                yl5Var.getClass();
                i3 = cuVar.c.d.getHeight() + gl.M(8.0f);
            } else {
                i3 = 0;
            }
            int i6 = cuVar.n.level;
            cx cxVar = cuVar.b;
            if (i6 > 0) {
                if (cxVar != null && cxVar.H) {
                    cuVar.f = gl.M((i6 * 14) + 14);
                } else {
                    cuVar.f = yo8.C(yl5Var, 32.0f, gl.M(i6 * 14));
                }
            } else if (cxVar != null && cxVar.H) {
                cuVar.f = gl.M(14.0f);
            } else {
                yl5Var.getClass();
                cuVar.f = gl.M(32.0f);
            }
            int C = yo8.C(yl5Var, 8.0f, i3);
            cuVar.e = C;
            TL_iv.pageBlockBlockquote pageblockblockquote2 = cuVar.n;
            aw m2 = o.m(cuVar.a, cuVar, null, pageblockblockquote2.caption, i5, C, pageblockblockquote2, cuVar.b);
            cuVar.d = m2;
            if (m2 != null) {
                yl5Var.getClass();
                i3 += cuVar.d.d.getHeight() + gl.M(8.0f);
            }
            if (i3 != 0) {
                i3 = yo8.C(yl5Var, 8.0f, i3);
            }
            aw awVar = cuVar.c;
            if (awVar != null) {
                awVar.s = cuVar.f;
                awVar.w = cuVar.h;
            }
            aw awVar2 = cuVar.d;
            if (awVar2 != null) {
                awVar2.s = cuVar.f;
                awVar2.w = cuVar.e;
            }
        } else {
            cuVar = this;
            i3 = 1;
        }
        cuVar.setMeasuredDimension(size, i3);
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
