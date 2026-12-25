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
public final class gx extends View implements e5c, dy {
    public final ev5 a;
    public final dz b;
    public ay c;
    public ay d;
    public int e;
    public int f;
    public int h;
    public TL_iv.pageBlockPullquote n;

    public gx(Activity activity, ev5 ev5Var, dz dzVar) {
        super(activity);
        this.a = ev5Var;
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
        ay ayVar = this.c;
        if (ayVar != null) {
            i = Math.min(Integer.MAX_VALUE, ayVar.m() + ayVar.s);
        } else {
            i = Integer.MAX_VALUE;
        }
        ay ayVar2 = this.d;
        if (ayVar2 != null) {
            i = Math.min(i, ayVar2.m() + ayVar2.s);
        }
        if (i == Integer.MAX_VALUE) {
            return -1;
        }
        return k09.i(this.a, 18.0f, i);
    }

    @Override
    public int getBoundRight() {
        int i;
        ay ayVar = this.c;
        if (ayVar != null) {
            i = Math.max(Integer.MIN_VALUE, ayVar.n() + ayVar.s);
        } else {
            i = Integer.MIN_VALUE;
        }
        ay ayVar2 = this.d;
        if (ayVar2 != null) {
            i = Math.max(i, ayVar2.n() + ayVar2.s);
        }
        if (i == Integer.MIN_VALUE) {
            return -1;
        }
        return k09.D(this.a, 18.0f, i);
    }

    @Override
    public int getLastLineBoundRight() {
        ay ayVar = this.d;
        ev5 ev5Var = this.a;
        if (ayVar != null) {
            int o = ayVar.o() + ayVar.s;
            ev5Var.getClass();
            return cn.M(18.0f) + o;
        }
        ay ayVar2 = this.c;
        if (ayVar2 != null) {
            int o2 = ayVar2.o() + ayVar2.s;
            ev5Var.getClass();
            return cn.M(18.0f) + o2;
        }
        return -1;
    }

    public int getMinWidth() {
        return k09.a(this);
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
        if (this.n != null) {
            ay ayVar = this.c;
            ev5 ev5Var = this.a;
            int i = 0;
            if (ayVar != null) {
                canvas.save();
                canvas.translate(this.f, this.h);
                o.s(ev5Var, canvas, this, 0);
                this.c.d(canvas, this);
                canvas.restore();
                i = 1;
            }
            if (this.d != null) {
                canvas.save();
                canvas.translate(this.f, this.e);
                o.s(ev5Var, canvas, this, i);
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
        ay ayVar = this.c;
        dz dzVar = this.b;
        ev5 ev5Var = this.a;
        if (ayVar != null && (g2 = o.g(ev5Var, dzVar, ayVar)) != null) {
            spannableStringBuilder.append(g2);
        }
        ay ayVar2 = this.d;
        if (ayVar2 != null && (g = o.g(ev5Var, dzVar, ayVar2)) != null) {
            if (spannableStringBuilder.length() > 0) {
                spannableStringBuilder.append((CharSequence) ", ");
            }
            spannableStringBuilder.append(g);
        }
        if (spannableStringBuilder.length() == 0) {
            return;
        }
        spannableStringBuilder.append((CharSequence) ", ").append((CharSequence) uo6.M0(2131754854, null));
        accessibilityNodeInfo.setText(spannableStringBuilder);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        gx gxVar;
        int i3;
        int i4;
        int size = View.MeasureSpec.getSize(i);
        ev5 ev5Var = this.a;
        ev5Var.getClass();
        this.f = cn.M(18.0f);
        ev5Var.getClass();
        this.h = cn.M(8.0f);
        TL_iv.pageBlockPullquote pageblockpullquote = this.n;
        if (pageblockpullquote != null) {
            TL_iv.RichText richText = pageblockpullquote.text;
            ev5 ev5Var2 = this.a;
            gxVar = this;
            ay m = o.m(ev5Var2, gxVar, null, richText, k09.i(ev5Var2, 36.0f, size), this.h, this.n, this.b);
            gxVar.c = m;
            if (m != null) {
                ev5Var.getClass();
                i4 = gxVar.c.d.getHeight() + cn.M(8.0f);
                ay ayVar = gxVar.c;
                ayVar.s = gxVar.f;
                ayVar.w = gxVar.h;
            } else {
                i4 = 0;
            }
            i3 = i4;
            gxVar.e = cn.M(2.0f) + i3;
            TL_iv.RichText richText2 = gxVar.n.caption;
            ev5 ev5Var3 = gxVar.a;
            ay m2 = o.m(ev5Var3, gxVar, null, richText2, k09.i(ev5Var3, 36.0f, size), gxVar.e, gxVar.n, gxVar.b);
            gxVar.d = m2;
            if (m2 != null) {
                ev5Var.getClass();
                i3 += gxVar.d.d.getHeight() + cn.M(8.0f);
                ay ayVar2 = gxVar.d;
                ayVar2.s = gxVar.f;
                ayVar2.w = gxVar.e;
            }
            if (i3 != 0) {
                i3 = k09.D(ev5Var, 8.0f, i3);
            }
        } else {
            gxVar = this;
            i3 = 1;
        }
        gxVar.setMeasuredDimension(size, i3);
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
