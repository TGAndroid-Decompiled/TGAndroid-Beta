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
public final class ew extends View implements gwb, ax {
    public final hp5 a;
    public final ay b;
    public yw c;
    public yw d;
    public int e;
    public int f;
    public int h;
    public TL_iv.pageBlockPullquote n;

    public ew(Activity activity, hp5 hp5Var, ay ayVar) {
        super(activity);
        this.a = hp5Var;
        this.b = ayVar;
    }

    @Override
    public int getBoundLeft() {
        int i;
        yw ywVar = this.c;
        if (ywVar != null) {
            i = Math.min(Integer.MAX_VALUE, ywVar.m() + ywVar.s);
        } else {
            i = Integer.MAX_VALUE;
        }
        yw ywVar2 = this.d;
        if (ywVar2 != null) {
            i = Math.min(i, ywVar2.m() + ywVar2.s);
        }
        if (i == Integer.MAX_VALUE) {
            return -1;
        }
        return dt8.h(this.a, 18.0f, i);
    }

    @Override
    public int getBoundRight() {
        int i;
        yw ywVar = this.c;
        if (ywVar != null) {
            i = Math.max(Integer.MIN_VALUE, ywVar.n() + ywVar.s);
        } else {
            i = Integer.MIN_VALUE;
        }
        yw ywVar2 = this.d;
        if (ywVar2 != null) {
            i = Math.max(i, ywVar2.n() + ywVar2.s);
        }
        if (i == Integer.MIN_VALUE) {
            return -1;
        }
        return dt8.D(this.a, 18.0f, i);
    }

    @Override
    public int getLastLineBoundRight() {
        yw ywVar = this.d;
        hp5 hp5Var = this.a;
        if (ywVar != null) {
            int o = ywVar.o() + ywVar.s;
            hp5Var.getClass();
            return bm.M(18.0f) + o;
        }
        yw ywVar2 = this.c;
        if (ywVar2 != null) {
            int o2 = ywVar2.o() + ywVar2.s;
            hp5Var.getClass();
            return bm.M(18.0f) + o2;
        }
        return -1;
    }

    public int getMinWidth() {
        return dt8.a(this);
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
        if (this.n != null) {
            yw ywVar = this.c;
            hp5 hp5Var = this.a;
            int i = 0;
            if (ywVar != null) {
                canvas.save();
                canvas.translate(this.f, this.h);
                o.s(hp5Var, canvas, this, 0);
                this.c.d(canvas, this);
                canvas.restore();
                i = 1;
            }
            if (this.d != null) {
                canvas.save();
                canvas.translate(this.f, this.e);
                o.s(hp5Var, canvas, this, i);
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
        yw ywVar = this.c;
        ay ayVar = this.b;
        hp5 hp5Var = this.a;
        if (ywVar != null && (g2 = o.g(hp5Var, ayVar, ywVar)) != null) {
            spannableStringBuilder.append(g2);
        }
        yw ywVar2 = this.d;
        if (ywVar2 != null && (g = o.g(hp5Var, ayVar, ywVar2)) != null) {
            if (spannableStringBuilder.length() > 0) {
                spannableStringBuilder.append((CharSequence) ", ");
            }
            spannableStringBuilder.append(g);
        }
        if (spannableStringBuilder.length() == 0) {
            return;
        }
        spannableStringBuilder.append((CharSequence) ", ").append((CharSequence) ii6.M0(2131754854, null));
        accessibilityNodeInfo.setText(spannableStringBuilder);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        ew ewVar;
        int i3;
        int i4;
        int size = View.MeasureSpec.getSize(i);
        hp5 hp5Var = this.a;
        hp5Var.getClass();
        this.f = bm.M(18.0f);
        hp5Var.getClass();
        this.h = bm.M(8.0f);
        TL_iv.pageBlockPullquote pageblockpullquote = this.n;
        if (pageblockpullquote != null) {
            TL_iv.RichText richText = pageblockpullquote.text;
            hp5 hp5Var2 = this.a;
            ewVar = this;
            yw m = o.m(hp5Var2, ewVar, null, richText, dt8.h(hp5Var2, 36.0f, size), this.h, this.n, this.b);
            ewVar.c = m;
            if (m != null) {
                hp5Var.getClass();
                i4 = ewVar.c.d.getHeight() + bm.M(8.0f);
                yw ywVar = ewVar.c;
                ywVar.s = ewVar.f;
                ywVar.w = ewVar.h;
            } else {
                i4 = 0;
            }
            i3 = i4;
            ewVar.e = bm.M(2.0f) + i3;
            TL_iv.RichText richText2 = ewVar.n.caption;
            hp5 hp5Var3 = ewVar.a;
            yw m2 = o.m(hp5Var3, ewVar, null, richText2, dt8.h(hp5Var3, 36.0f, size), ewVar.e, ewVar.n, ewVar.b);
            ewVar.d = m2;
            if (m2 != null) {
                hp5Var.getClass();
                i3 += ewVar.d.d.getHeight() + bm.M(8.0f);
                yw ywVar2 = ewVar.d;
                ywVar2.s = ewVar.f;
                ywVar2.w = ewVar.e;
            }
            if (i3 != 0) {
                i3 = dt8.D(hp5Var, 8.0f, i3);
            }
        } else {
            ewVar = this;
            i3 = 1;
        }
        ewVar.setMeasuredDimension(size, i3);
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
