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
public final class dw extends View implements kub, zw {
    public final jo5 a;
    public final zx b;
    public xw c;
    public xw d;
    public int e;
    public int f;
    public int h;
    public TL_iv.pageBlockPullquote n;

    public dw(Activity activity, jo5 jo5Var, zx zxVar) {
        super(activity);
        this.a = jo5Var;
        this.b = zxVar;
    }

    @Override
    public int getBoundLeft() {
        int i;
        xw xwVar = this.c;
        if (xwVar != null) {
            i = Math.min(Integer.MAX_VALUE, xwVar.m() + xwVar.s);
        } else {
            i = Integer.MAX_VALUE;
        }
        xw xwVar2 = this.d;
        if (xwVar2 != null) {
            i = Math.min(i, xwVar2.m() + xwVar2.s);
        }
        if (i == Integer.MAX_VALUE) {
            return -1;
        }
        return zr8.h(this.a, 18.0f, i);
    }

    @Override
    public int getBoundRight() {
        int i;
        xw xwVar = this.c;
        if (xwVar != null) {
            i = Math.max(Integer.MIN_VALUE, xwVar.n() + xwVar.s);
        } else {
            i = Integer.MIN_VALUE;
        }
        xw xwVar2 = this.d;
        if (xwVar2 != null) {
            i = Math.max(i, xwVar2.n() + xwVar2.s);
        }
        if (i == Integer.MIN_VALUE) {
            return -1;
        }
        return zr8.C(this.a, 18.0f, i);
    }

    @Override
    public int getLastLineBoundRight() {
        xw xwVar = this.d;
        jo5 jo5Var = this.a;
        if (xwVar != null) {
            int o = xwVar.o() + xwVar.s;
            jo5Var.getClass();
            return am.M(18.0f) + o;
        }
        xw xwVar2 = this.c;
        if (xwVar2 != null) {
            int o2 = xwVar2.o() + xwVar2.s;
            jo5Var.getClass();
            return am.M(18.0f) + o2;
        }
        return -1;
    }

    public int getMinWidth() {
        return zr8.a(this);
    }

    @Override
    public final void j(ArrayList arrayList) {
        xw xwVar = this.c;
        if (xwVar != null) {
            arrayList.add(xwVar);
        }
        xw xwVar2 = this.d;
        if (xwVar2 != null) {
            arrayList.add(xwVar2);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        xw xwVar = this.c;
        if (xwVar != null) {
            xwVar.k(this);
        }
        xw xwVar2 = this.d;
        if (xwVar2 != null) {
            xwVar2.k(this);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        xw xwVar = this.c;
        if (xwVar != null) {
            xwVar.h(this);
        }
        xw xwVar2 = this.d;
        if (xwVar2 != null) {
            xwVar2.h(this);
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        if (this.n != null) {
            xw xwVar = this.c;
            jo5 jo5Var = this.a;
            int i = 0;
            if (xwVar != null) {
                canvas.save();
                canvas.translate(this.f, this.h);
                o.s(jo5Var, canvas, this, 0);
                this.c.d(canvas, this);
                canvas.restore();
                i = 1;
            }
            if (this.d != null) {
                canvas.save();
                canvas.translate(this.f, this.e);
                o.s(jo5Var, canvas, this, i);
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
        xw xwVar = this.c;
        zx zxVar = this.b;
        jo5 jo5Var = this.a;
        if (xwVar != null && (g2 = o.g(jo5Var, zxVar, xwVar)) != null) {
            spannableStringBuilder.append(g2);
        }
        xw xwVar2 = this.d;
        if (xwVar2 != null && (g = o.g(jo5Var, zxVar, xwVar2)) != null) {
            if (spannableStringBuilder.length() > 0) {
                spannableStringBuilder.append((CharSequence) ", ");
            }
            spannableStringBuilder.append(g);
        }
        if (spannableStringBuilder.length() == 0) {
            return;
        }
        spannableStringBuilder.append((CharSequence) ", ").append((CharSequence) jh6.M0(2131754854, null));
        accessibilityNodeInfo.setText(spannableStringBuilder);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        dw dwVar;
        int i3;
        int i4;
        int size = View.MeasureSpec.getSize(i);
        jo5 jo5Var = this.a;
        jo5Var.getClass();
        this.f = am.M(18.0f);
        jo5Var.getClass();
        this.h = am.M(8.0f);
        TL_iv.pageBlockPullquote pageblockpullquote = this.n;
        if (pageblockpullquote != null) {
            TL_iv.RichText richText = pageblockpullquote.text;
            jo5 jo5Var2 = this.a;
            dwVar = this;
            xw m = o.m(jo5Var2, dwVar, null, richText, zr8.h(jo5Var2, 36.0f, size), this.h, this.n, this.b);
            dwVar.c = m;
            if (m != null) {
                jo5Var.getClass();
                i4 = dwVar.c.d.getHeight() + am.M(8.0f);
                xw xwVar = dwVar.c;
                xwVar.s = dwVar.f;
                xwVar.w = dwVar.h;
            } else {
                i4 = 0;
            }
            i3 = i4;
            dwVar.e = am.M(2.0f) + i3;
            TL_iv.RichText richText2 = dwVar.n.caption;
            jo5 jo5Var3 = dwVar.a;
            xw m2 = o.m(jo5Var3, dwVar, null, richText2, zr8.h(jo5Var3, 36.0f, size), dwVar.e, dwVar.n, dwVar.b);
            dwVar.d = m2;
            if (m2 != null) {
                jo5Var.getClass();
                i3 += dwVar.d.d.getHeight() + am.M(8.0f);
                xw xwVar2 = dwVar.d;
                xwVar2.s = dwVar.f;
                xwVar2.w = dwVar.e;
            }
            if (i3 != 0) {
                i3 = zr8.C(jo5Var, 8.0f, i3);
            }
        } else {
            dwVar = this;
            i3 = 1;
        }
        dwVar.setMeasuredDimension(size, i3);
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
