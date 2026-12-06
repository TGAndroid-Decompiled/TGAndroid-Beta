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
public final class vu extends View implements stb, vw {
    public final gn5 a;
    public final vx b;
    public tw c;
    public tw d;
    public int e;
    public int f;
    public int h;
    public TL_iv.pageBlockBlockquote n;

    public vu(Activity activity, gn5 gn5Var, vx vxVar) {
        super(activity);
        this.a = gn5Var;
        this.b = vxVar;
    }

    @Override
    public int getBoundLeft() {
        int i;
        gn5 gn5Var = this.a;
        gn5Var.getClass();
        int M = ul.M(18.0f);
        tw twVar = this.c;
        if (twVar != null) {
            i = Math.min(Integer.MAX_VALUE, (twVar.m() + twVar.s) - M);
        } else {
            i = Integer.MAX_VALUE;
        }
        tw twVar2 = this.d;
        if (twVar2 != null) {
            i = Math.min(i, (twVar2.m() + twVar2.s) - M);
        }
        if (i == Integer.MAX_VALUE) {
            return -1;
        }
        return er8.h(gn5Var, 18.0f, i);
    }

    @Override
    public int getBoundRight() {
        int i;
        gn5 gn5Var = this.a;
        gn5Var.getClass();
        int M = ul.M(18.0f);
        tw twVar = this.c;
        if (twVar != null) {
            i = Math.max(Integer.MIN_VALUE, twVar.n() + twVar.s + M);
        } else {
            i = Integer.MIN_VALUE;
        }
        tw twVar2 = this.d;
        if (twVar2 != null) {
            i = Math.max(i, twVar2.n() + twVar2.s + M);
        }
        if (i == Integer.MIN_VALUE) {
            return -1;
        }
        return er8.C(gn5Var, 18.0f, i);
    }

    @Override
    public int getLastLineBoundRight() {
        tw twVar = this.d;
        gn5 gn5Var = this.a;
        if (twVar != null) {
            int o = twVar.o() + twVar.s;
            gn5Var.getClass();
            return ul.M(18.0f) + o;
        }
        tw twVar2 = this.c;
        if (twVar2 != null) {
            int o2 = twVar2.o() + twVar2.s;
            gn5Var.getClass();
            return ul.M(18.0f) + o2;
        }
        return -1;
    }

    public int getMinWidth() {
        return er8.a(this);
    }

    @Override
    public final void j(ArrayList arrayList) {
        tw twVar = this.c;
        if (twVar != null) {
            arrayList.add(twVar);
        }
        tw twVar2 = this.d;
        if (twVar2 != null) {
            arrayList.add(twVar2);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        tw twVar = this.c;
        if (twVar != null) {
            twVar.k(this);
        }
        tw twVar2 = this.d;
        if (twVar2 != null) {
            twVar2.k(this);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        tw twVar = this.c;
        if (twVar != null) {
            twVar.h(this);
        }
        tw twVar2 = this.d;
        if (twVar2 != null) {
            twVar2.h(this);
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        if (this.n == null) {
            return;
        }
        tw twVar = this.c;
        gn5 gn5Var = this.a;
        int i = 0;
        if (twVar != null) {
            canvas.save();
            canvas.translate(this.f, this.h);
            o.s(gn5Var, canvas, this, 0);
            this.c.d(canvas, this);
            canvas.restore();
            i = 1;
        }
        if (this.d != null) {
            canvas.save();
            canvas.translate(this.f, this.e);
            o.s(gn5Var, canvas, this, i);
            this.d.d(canvas, this);
            canvas.restore();
        }
        vx vxVar = this.b;
        if (vxVar != null && vxVar.H) {
            int measuredWidth = getMeasuredWidth() - ul.M(20.0f);
            canvas.drawRect(measuredWidth, ul.M(6.0f), ul.M(2.0f) + measuredWidth, getMeasuredHeight() - ul.M(6.0f), o.s1);
        } else {
            gn5Var.getClass();
            gn5Var.getClass();
            canvas.drawRect(ul.M((this.n.level * 14) + 18), ul.M(6.0f), ul.M((this.n.level * 14) + 20), getMeasuredHeight() - ul.M(6.0f), o.s1);
        }
        o.r(canvas, gn5Var, this.n, getMeasuredHeight());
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
        tw twVar = this.c;
        vx vxVar = this.b;
        gn5 gn5Var = this.a;
        if (twVar != null && (g2 = o.g(gn5Var, vxVar, twVar)) != null) {
            spannableStringBuilder.append(g2);
        }
        tw twVar2 = this.d;
        if (twVar2 != null && (g = o.g(gn5Var, vxVar, twVar2)) != null) {
            if (spannableStringBuilder.length() > 0) {
                spannableStringBuilder.append((CharSequence) ", ");
            }
            spannableStringBuilder.append(g);
        }
        if (spannableStringBuilder.length() == 0) {
            return;
        }
        spannableStringBuilder.append((CharSequence) ", ").append((CharSequence) fg6.M0(2131754868, null));
        accessibilityNodeInfo.setText(spannableStringBuilder);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        vu vuVar;
        int i3;
        int size = View.MeasureSpec.getSize(i);
        gn5 gn5Var = this.a;
        gn5Var.getClass();
        this.h = ul.M(8.0f);
        if (this.n != null) {
            int h = er8.h(gn5Var, 50.0f, size);
            int i4 = this.n.level;
            if (i4 > 0) {
                h -= ul.M(i4 * 14);
            }
            int i5 = h;
            TL_iv.pageBlockBlockquote pageblockblockquote = this.n;
            vuVar = this;
            tw m = o.m(this.a, vuVar, null, pageblockblockquote.text, i5, this.h, pageblockblockquote, this.b);
            vuVar.c = m;
            if (m != null) {
                gn5Var.getClass();
                i3 = vuVar.c.d.getHeight() + ul.M(8.0f);
            } else {
                i3 = 0;
            }
            int i6 = vuVar.n.level;
            vx vxVar = vuVar.b;
            if (i6 > 0) {
                if (vxVar != null && vxVar.H) {
                    vuVar.f = ul.M((i6 * 14) + 14);
                } else {
                    vuVar.f = er8.C(gn5Var, 32.0f, ul.M(i6 * 14));
                }
            } else if (vxVar != null && vxVar.H) {
                vuVar.f = ul.M(14.0f);
            } else {
                gn5Var.getClass();
                vuVar.f = ul.M(32.0f);
            }
            int C = er8.C(gn5Var, 8.0f, i3);
            vuVar.e = C;
            TL_iv.pageBlockBlockquote pageblockblockquote2 = vuVar.n;
            tw m2 = o.m(vuVar.a, vuVar, null, pageblockblockquote2.caption, i5, C, pageblockblockquote2, vuVar.b);
            vuVar.d = m2;
            if (m2 != null) {
                gn5Var.getClass();
                i3 += vuVar.d.d.getHeight() + ul.M(8.0f);
            }
            if (i3 != 0) {
                i3 = er8.C(gn5Var, 8.0f, i3);
            }
            tw twVar = vuVar.c;
            if (twVar != null) {
                twVar.s = vuVar.f;
                twVar.w = vuVar.h;
            }
            tw twVar2 = vuVar.d;
            if (twVar2 != null) {
                twVar2.s = vuVar.f;
                twVar2.w = vuVar.e;
            }
        } else {
            vuVar = this;
            i3 = 1;
        }
        vuVar.setMeasuredDimension(size, i3);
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
