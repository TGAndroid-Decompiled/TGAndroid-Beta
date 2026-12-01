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
public final class gv extends View implements drb, cw {
    public final yl5 a;
    public final cx b;
    public aw c;
    public aw d;
    public int e;
    public int f;
    public int h;
    public TL_iv.pageBlockPullquote n;

    public gv(Activity activity, yl5 yl5Var, cx cxVar) {
        super(activity);
        this.a = yl5Var;
        this.b = cxVar;
    }

    @Override
    public int getBoundLeft() {
        int i;
        aw awVar = this.c;
        if (awVar != null) {
            i = Math.min(Integer.MAX_VALUE, awVar.m() + awVar.s);
        } else {
            i = Integer.MAX_VALUE;
        }
        aw awVar2 = this.d;
        if (awVar2 != null) {
            i = Math.min(i, awVar2.m() + awVar2.s);
        }
        if (i == Integer.MAX_VALUE) {
            return -1;
        }
        return yo8.h(this.a, 18.0f, i);
    }

    @Override
    public int getBoundRight() {
        int i;
        aw awVar = this.c;
        if (awVar != null) {
            i = Math.max(Integer.MIN_VALUE, awVar.n() + awVar.s);
        } else {
            i = Integer.MIN_VALUE;
        }
        aw awVar2 = this.d;
        if (awVar2 != null) {
            i = Math.max(i, awVar2.n() + awVar2.s);
        }
        if (i == Integer.MIN_VALUE) {
            return -1;
        }
        return yo8.C(this.a, 18.0f, i);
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
        if (this.n != null) {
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
        spannableStringBuilder.append((CharSequence) ", ").append((CharSequence) ve6.M0(2131754854, null));
        accessibilityNodeInfo.setText(spannableStringBuilder);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        gv gvVar;
        int i3;
        int i4;
        int size = View.MeasureSpec.getSize(i);
        yl5 yl5Var = this.a;
        yl5Var.getClass();
        this.f = gl.M(18.0f);
        yl5Var.getClass();
        this.h = gl.M(8.0f);
        TL_iv.pageBlockPullquote pageblockpullquote = this.n;
        if (pageblockpullquote != null) {
            TL_iv.RichText richText = pageblockpullquote.text;
            yl5 yl5Var2 = this.a;
            gvVar = this;
            aw m = o.m(yl5Var2, gvVar, null, richText, yo8.h(yl5Var2, 36.0f, size), this.h, this.n, this.b);
            gvVar.c = m;
            if (m != null) {
                yl5Var.getClass();
                i4 = gvVar.c.d.getHeight() + gl.M(8.0f);
                aw awVar = gvVar.c;
                awVar.s = gvVar.f;
                awVar.w = gvVar.h;
            } else {
                i4 = 0;
            }
            i3 = i4;
            gvVar.e = gl.M(2.0f) + i3;
            TL_iv.RichText richText2 = gvVar.n.caption;
            yl5 yl5Var3 = gvVar.a;
            aw m2 = o.m(yl5Var3, gvVar, null, richText2, yo8.h(yl5Var3, 36.0f, size), gvVar.e, gvVar.n, gvVar.b);
            gvVar.d = m2;
            if (m2 != null) {
                yl5Var.getClass();
                i3 += gvVar.d.d.getHeight() + gl.M(8.0f);
                aw awVar2 = gvVar.d;
                awVar2.s = gvVar.f;
                awVar2.w = gvVar.e;
            }
            if (i3 != 0) {
                i3 = yo8.C(yl5Var, 8.0f, i3);
            }
        } else {
            gvVar = this;
            i3 = 1;
        }
        gvVar.setMeasuredDimension(size, i3);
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
