package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.text.SpannableStringBuilder;
import android.view.MotionEvent;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import java.util.ArrayList;
import org.telegram.ui.l;
public final class ow extends View implements zse, ix {
    public final gm5 a;
    public final iy b;
    public gx c;
    public gx d;
    public int e;
    public int f;
    public int h;
    public mlc n;

    public ow(Activity activity, gm5 gm5Var, iy iyVar) {
        super(activity);
        this.a = gm5Var;
        this.b = iyVar;
    }

    @Override
    public final void f(ArrayList arrayList) {
        gx gxVar = this.c;
        if (gxVar != null) {
            arrayList.add(gxVar);
        }
        gx gxVar2 = this.d;
        if (gxVar2 != null) {
            arrayList.add(gxVar2);
        }
    }

    @Override
    public int getBoundLeft() {
        int i;
        gx gxVar = this.c;
        if (gxVar != null) {
            i = Math.min(Integer.MAX_VALUE, gxVar.m() + gxVar.s);
        } else {
            i = Integer.MAX_VALUE;
        }
        gx gxVar2 = this.d;
        if (gxVar2 != null) {
            i = Math.min(i, gxVar2.m() + gxVar2.s);
        }
        if (i == Integer.MAX_VALUE) {
            return -1;
        }
        return qp8.i(this.a, 18.0f, i);
    }

    @Override
    public int getBoundRight() {
        int i;
        gx gxVar = this.c;
        if (gxVar != null) {
            i = Math.max(Integer.MIN_VALUE, gxVar.n() + gxVar.s);
        } else {
            i = Integer.MIN_VALUE;
        }
        gx gxVar2 = this.d;
        if (gxVar2 != null) {
            i = Math.max(i, gxVar2.n() + gxVar2.s);
        }
        if (i == Integer.MIN_VALUE) {
            return -1;
        }
        return qp8.D(this.a, 18.0f, i);
    }

    @Override
    public int getLastLineBoundRight() {
        gx gxVar = this.d;
        gm5 gm5Var = this.a;
        if (gxVar != null) {
            int o = gxVar.o() + gxVar.s;
            gm5Var.getClass();
            return pm.M(18.0f) + o;
        }
        gx gxVar2 = this.c;
        if (gxVar2 != null) {
            int o2 = gxVar2.o() + gxVar2.s;
            gm5Var.getClass();
            return pm.M(18.0f) + o2;
        }
        return -1;
    }

    public int getMinWidth() {
        return qp8.a(this);
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        gx gxVar = this.c;
        if (gxVar != null) {
            gxVar.k(this);
        }
        gx gxVar2 = this.d;
        if (gxVar2 != null) {
            gxVar2.k(this);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        gx gxVar = this.c;
        if (gxVar != null) {
            gxVar.h(this);
        }
        gx gxVar2 = this.d;
        if (gxVar2 != null) {
            gxVar2.h(this);
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        if (this.n != null) {
            gx gxVar = this.c;
            gm5 gm5Var = this.a;
            int i = 0;
            if (gxVar != null) {
                canvas.save();
                canvas.translate(this.f, this.h);
                l.s(gm5Var, canvas, this, 0);
                this.c.d(canvas, this);
                canvas.restore();
                i = 1;
            }
            if (this.d != null) {
                canvas.save();
                canvas.translate(this.f, this.e);
                l.s(gm5Var, canvas, this, i);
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
        gx gxVar = this.c;
        iy iyVar = this.b;
        gm5 gm5Var = this.a;
        if (gxVar != null && (g2 = l.g(gm5Var, iyVar, gxVar)) != null) {
            spannableStringBuilder.append(g2);
        }
        gx gxVar2 = this.d;
        if (gxVar2 != null && (g = l.g(gm5Var, iyVar, gxVar2)) != null) {
            if (spannableStringBuilder.length() > 0) {
                spannableStringBuilder.append((CharSequence) ", ");
            }
            spannableStringBuilder.append(g);
        }
        if (spannableStringBuilder.length() == 0) {
            return;
        }
        spannableStringBuilder.append((CharSequence) ", ").append((CharSequence) rf6.M0(2131754854, null));
        accessibilityNodeInfo.setText(spannableStringBuilder);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        ow owVar;
        int i3;
        int i4;
        int size = View.MeasureSpec.getSize(i);
        gm5 gm5Var = this.a;
        gm5Var.getClass();
        this.f = pm.M(18.0f);
        gm5Var.getClass();
        this.h = pm.M(8.0f);
        mlc mlcVar = this.n;
        if (mlcVar != null) {
            urc urcVar = mlcVar.text;
            gm5 gm5Var2 = this.a;
            owVar = this;
            gx m = l.m(gm5Var2, owVar, null, urcVar, qp8.i(gm5Var2, 36.0f, size), this.h, this.n, this.b);
            owVar.c = m;
            if (m != null) {
                gm5Var.getClass();
                i4 = owVar.c.d.getHeight() + pm.M(8.0f);
                gx gxVar = owVar.c;
                gxVar.s = owVar.f;
                gxVar.w = owVar.h;
            } else {
                i4 = 0;
            }
            i3 = i4;
            owVar.e = pm.M(2.0f) + i3;
            urc urcVar2 = owVar.n.caption_text;
            gm5 gm5Var3 = owVar.a;
            gx m2 = l.m(gm5Var3, owVar, null, urcVar2, qp8.i(gm5Var3, 36.0f, size), owVar.e, owVar.n, owVar.b);
            owVar.d = m2;
            if (m2 != null) {
                gm5Var.getClass();
                i3 += owVar.d.d.getHeight() + pm.M(8.0f);
                gx gxVar2 = owVar.d;
                gxVar2.s = owVar.f;
                gxVar2.w = owVar.e;
            }
            if (i3 != 0) {
                i3 = qp8.D(gm5Var, 8.0f, i3);
            }
        } else {
            owVar = this;
            i3 = 1;
        }
        owVar.setMeasuredDimension(size, i3);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (!l.i(this.a, this.b, motionEvent, this, this.c, this.f, this.h)) {
            if (!l.i(this.a, this.b, motionEvent, this, this.d, this.f, this.e) && !super.onTouchEvent(motionEvent)) {
                return false;
            }
            return true;
        }
        return true;
    }

    public void setBlock(mlc mlcVar) {
        this.n = mlcVar;
        requestLayout();
    }
}
