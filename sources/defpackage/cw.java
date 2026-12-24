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
public final class cw extends View implements l6c, dy {
    public final iv5 a;
    public final dz b;
    public ay c;
    public ay d;
    public int e;
    public int f;
    public int h;
    public TL_iv.pageBlockBlockquote n;

    public cw(Activity activity, iv5 iv5Var, dz dzVar) {
        super(activity);
        this.a = iv5Var;
        this.b = dzVar;
    }

    @Override
    public final void g(ArrayList arrayList) {
        ay ayVar = this.c;
        if (ayVar != null) {
            arrayList.add(ayVar);
        }
        ay ayVar2 = this.d;
        if (ayVar2 != null) {
            arrayList.add(ayVar2);
        }
    }

    @Override
    public int getBoundLeft() {
        int i;
        iv5 iv5Var = this.a;
        iv5Var.getClass();
        int M = cn.M(18.0f);
        ay ayVar = this.c;
        if (ayVar != null) {
            i = Math.min(Integer.MAX_VALUE, (ayVar.m() + ayVar.s) - M);
        } else {
            i = Integer.MAX_VALUE;
        }
        ay ayVar2 = this.d;
        if (ayVar2 != null) {
            i = Math.min(i, (ayVar2.m() + ayVar2.s) - M);
        }
        if (i == Integer.MAX_VALUE) {
            return -1;
        }
        return j19.i(iv5Var, 18.0f, i);
    }

    @Override
    public int getBoundRight() {
        int i;
        iv5 iv5Var = this.a;
        iv5Var.getClass();
        int M = cn.M(18.0f);
        ay ayVar = this.c;
        if (ayVar != null) {
            i = Math.max(Integer.MIN_VALUE, ayVar.n() + ayVar.s + M);
        } else {
            i = Integer.MIN_VALUE;
        }
        ay ayVar2 = this.d;
        if (ayVar2 != null) {
            i = Math.max(i, ayVar2.n() + ayVar2.s + M);
        }
        if (i == Integer.MIN_VALUE) {
            return -1;
        }
        return j19.D(iv5Var, 18.0f, i);
    }

    @Override
    public int getLastLineBoundRight() {
        ay ayVar = this.d;
        iv5 iv5Var = this.a;
        if (ayVar != null) {
            int o = ayVar.o() + ayVar.s;
            iv5Var.getClass();
            return cn.M(18.0f) + o;
        }
        ay ayVar2 = this.c;
        if (ayVar2 != null) {
            int o2 = ayVar2.o() + ayVar2.s;
            iv5Var.getClass();
            return cn.M(18.0f) + o2;
        }
        return -1;
    }

    public int getMinWidth() {
        return j19.a(this);
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ay ayVar = this.c;
        if (ayVar != null) {
            ayVar.k(this);
        }
        ay ayVar2 = this.d;
        if (ayVar2 != null) {
            ayVar2.k(this);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ay ayVar = this.c;
        if (ayVar != null) {
            ayVar.h(this);
        }
        ay ayVar2 = this.d;
        if (ayVar2 != null) {
            ayVar2.h(this);
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        if (this.n == null) {
            return;
        }
        ay ayVar = this.c;
        iv5 iv5Var = this.a;
        int i = 0;
        if (ayVar != null) {
            canvas.save();
            canvas.translate(this.f, this.h);
            o.s(iv5Var, canvas, this, 0);
            this.c.d(canvas, this);
            canvas.restore();
            i = 1;
        }
        if (this.d != null) {
            canvas.save();
            canvas.translate(this.f, this.e);
            o.s(iv5Var, canvas, this, i);
            this.d.d(canvas, this);
            canvas.restore();
        }
        dz dzVar = this.b;
        if (dzVar != null && dzVar.K) {
            int measuredWidth = getMeasuredWidth() - cn.M(20.0f);
            canvas.drawRect(measuredWidth, cn.M(6.0f), cn.M(2.0f) + measuredWidth, getMeasuredHeight() - cn.M(6.0f), o.v1);
        } else {
            iv5Var.getClass();
            iv5Var.getClass();
            canvas.drawRect(cn.M((this.n.level * 14) + 18), cn.M(6.0f), cn.M((this.n.level * 14) + 20), getMeasuredHeight() - cn.M(6.0f), o.v1);
        }
        o.r(canvas, iv5Var, this.n, getMeasuredHeight());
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
        ay ayVar = this.c;
        dz dzVar = this.b;
        iv5 iv5Var = this.a;
        if (ayVar != null && (g2 = o.g(iv5Var, dzVar, ayVar)) != null) {
            spannableStringBuilder.append(g2);
        }
        ay ayVar2 = this.d;
        if (ayVar2 != null && (g = o.g(iv5Var, dzVar, ayVar2)) != null) {
            if (spannableStringBuilder.length() > 0) {
                spannableStringBuilder.append((CharSequence) ", ");
            }
            spannableStringBuilder.append(g);
        }
        if (spannableStringBuilder.length() == 0) {
            return;
        }
        spannableStringBuilder.append((CharSequence) ", ").append((CharSequence) xo6.M0(2131754868, null));
        accessibilityNodeInfo.setText(spannableStringBuilder);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        cw cwVar;
        int i3;
        int size = View.MeasureSpec.getSize(i);
        iv5 iv5Var = this.a;
        iv5Var.getClass();
        this.h = cn.M(8.0f);
        if (this.n != null) {
            int i4 = j19.i(iv5Var, 50.0f, size);
            int i5 = this.n.level;
            if (i5 > 0) {
                i4 -= cn.M(i5 * 14);
            }
            int i6 = i4;
            TL_iv.pageBlockBlockquote pageblockblockquote = this.n;
            cwVar = this;
            ay m = o.m(this.a, cwVar, null, pageblockblockquote.text, i6, this.h, pageblockblockquote, this.b);
            cwVar.c = m;
            if (m != null) {
                iv5Var.getClass();
                i3 = cwVar.c.d.getHeight() + cn.M(8.0f);
            } else {
                i3 = 0;
            }
            int i7 = cwVar.n.level;
            dz dzVar = cwVar.b;
            if (i7 > 0) {
                if (dzVar != null && dzVar.K) {
                    cwVar.f = cn.M((i7 * 14) + 14);
                } else {
                    cwVar.f = j19.D(iv5Var, 32.0f, cn.M(i7 * 14));
                }
            } else if (dzVar != null && dzVar.K) {
                cwVar.f = cn.M(14.0f);
            } else {
                iv5Var.getClass();
                cwVar.f = cn.M(32.0f);
            }
            int D = j19.D(iv5Var, 8.0f, i3);
            cwVar.e = D;
            TL_iv.pageBlockBlockquote pageblockblockquote2 = cwVar.n;
            ay m2 = o.m(cwVar.a, cwVar, null, pageblockblockquote2.caption, i6, D, pageblockblockquote2, cwVar.b);
            cwVar.d = m2;
            if (m2 != null) {
                iv5Var.getClass();
                i3 += cwVar.d.d.getHeight() + cn.M(8.0f);
            }
            if (i3 != 0) {
                i3 = j19.D(iv5Var, 8.0f, i3);
            }
            ay ayVar = cwVar.c;
            if (ayVar != null) {
                ayVar.s = cwVar.f;
                ayVar.w = cwVar.h;
            }
            ay ayVar2 = cwVar.d;
            if (ayVar2 != null) {
                ayVar2.s = cwVar.f;
                ayVar2.w = cwVar.e;
            }
        } else {
            cwVar = this;
            i3 = 1;
        }
        cwVar.setMeasuredDimension(size, i3);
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
