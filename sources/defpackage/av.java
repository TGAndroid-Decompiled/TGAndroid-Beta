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
public final class av extends View implements pyb, ax {
    public final up5 a;
    public final ay b;
    public yw c;
    public yw d;
    public int e;
    public int f;
    public int h;
    public TL_iv.pageBlockBlockquote n;

    public av(Activity activity, up5 up5Var, ay ayVar) {
        super(activity);
        this.a = up5Var;
        this.b = ayVar;
    }

    @Override
    public int getBoundLeft() {
        int i;
        up5 up5Var = this.a;
        up5Var.getClass();
        int M = bm.M(18.0f);
        yw ywVar = this.c;
        if (ywVar != null) {
            i = Math.min(Integer.MAX_VALUE, (ywVar.m() + ywVar.s) - M);
        } else {
            i = Integer.MAX_VALUE;
        }
        yw ywVar2 = this.d;
        if (ywVar2 != null) {
            i = Math.min(i, (ywVar2.m() + ywVar2.s) - M);
        }
        if (i == Integer.MAX_VALUE) {
            return -1;
        }
        return vu8.i(up5Var, 18.0f, i);
    }

    @Override
    public int getBoundRight() {
        int i;
        up5 up5Var = this.a;
        up5Var.getClass();
        int M = bm.M(18.0f);
        yw ywVar = this.c;
        if (ywVar != null) {
            i = Math.max(Integer.MIN_VALUE, ywVar.n() + ywVar.s + M);
        } else {
            i = Integer.MIN_VALUE;
        }
        yw ywVar2 = this.d;
        if (ywVar2 != null) {
            i = Math.max(i, ywVar2.n() + ywVar2.s + M);
        }
        if (i == Integer.MIN_VALUE) {
            return -1;
        }
        return vu8.D(up5Var, 18.0f, i);
    }

    @Override
    public int getLastLineBoundRight() {
        yw ywVar = this.d;
        up5 up5Var = this.a;
        if (ywVar != null) {
            int o = ywVar.o() + ywVar.s;
            up5Var.getClass();
            return bm.M(18.0f) + o;
        }
        yw ywVar2 = this.c;
        if (ywVar2 != null) {
            int o2 = ywVar2.o() + ywVar2.s;
            up5Var.getClass();
            return bm.M(18.0f) + o2;
        }
        return -1;
    }

    public int getMinWidth() {
        return vu8.a(this);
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
        if (this.n == null) {
            return;
        }
        yw ywVar = this.c;
        up5 up5Var = this.a;
        int i = 0;
        if (ywVar != null) {
            canvas.save();
            canvas.translate(this.f, this.h);
            o.s(up5Var, canvas, this, 0);
            this.c.d(canvas, this);
            canvas.restore();
            i = 1;
        }
        if (this.d != null) {
            canvas.save();
            canvas.translate(this.f, this.e);
            o.s(up5Var, canvas, this, i);
            this.d.d(canvas, this);
            canvas.restore();
        }
        ay ayVar = this.b;
        if (ayVar != null && ayVar.H) {
            int measuredWidth = getMeasuredWidth() - bm.M(20.0f);
            canvas.drawRect(measuredWidth, bm.M(6.0f), bm.M(2.0f) + measuredWidth, getMeasuredHeight() - bm.M(6.0f), o.s1);
        } else {
            up5Var.getClass();
            up5Var.getClass();
            canvas.drawRect(bm.M((this.n.level * 14) + 18), bm.M(6.0f), bm.M((this.n.level * 14) + 20), getMeasuredHeight() - bm.M(6.0f), o.s1);
        }
        o.r(canvas, up5Var, this.n, getMeasuredHeight());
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
        up5 up5Var = this.a;
        if (ywVar != null && (g2 = o.g(up5Var, ayVar, ywVar)) != null) {
            spannableStringBuilder.append(g2);
        }
        yw ywVar2 = this.d;
        if (ywVar2 != null && (g = o.g(up5Var, ayVar, ywVar2)) != null) {
            if (spannableStringBuilder.length() > 0) {
                spannableStringBuilder.append((CharSequence) ", ");
            }
            spannableStringBuilder.append(g);
        }
        if (spannableStringBuilder.length() == 0) {
            return;
        }
        spannableStringBuilder.append((CharSequence) ", ").append((CharSequence) wi6.M0(2131754868, null));
        accessibilityNodeInfo.setText(spannableStringBuilder);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        av avVar;
        int i3;
        int size = View.MeasureSpec.getSize(i);
        up5 up5Var = this.a;
        up5Var.getClass();
        this.h = bm.M(8.0f);
        if (this.n != null) {
            int i4 = vu8.i(up5Var, 50.0f, size);
            int i5 = this.n.level;
            if (i5 > 0) {
                i4 -= bm.M(i5 * 14);
            }
            int i6 = i4;
            TL_iv.pageBlockBlockquote pageblockblockquote = this.n;
            avVar = this;
            yw m = o.m(this.a, avVar, null, pageblockblockquote.text, i6, this.h, pageblockblockquote, this.b);
            avVar.c = m;
            if (m != null) {
                up5Var.getClass();
                i3 = avVar.c.d.getHeight() + bm.M(8.0f);
            } else {
                i3 = 0;
            }
            int i7 = avVar.n.level;
            ay ayVar = avVar.b;
            if (i7 > 0) {
                if (ayVar != null && ayVar.H) {
                    avVar.f = bm.M((i7 * 14) + 14);
                } else {
                    avVar.f = vu8.D(up5Var, 32.0f, bm.M(i7 * 14));
                }
            } else if (ayVar != null && ayVar.H) {
                avVar.f = bm.M(14.0f);
            } else {
                up5Var.getClass();
                avVar.f = bm.M(32.0f);
            }
            int D = vu8.D(up5Var, 8.0f, i3);
            avVar.e = D;
            TL_iv.pageBlockBlockquote pageblockblockquote2 = avVar.n;
            yw m2 = o.m(avVar.a, avVar, null, pageblockblockquote2.caption, i6, D, pageblockblockquote2, avVar.b);
            avVar.d = m2;
            if (m2 != null) {
                up5Var.getClass();
                i3 += avVar.d.d.getHeight() + bm.M(8.0f);
            }
            if (i3 != 0) {
                i3 = vu8.D(up5Var, 8.0f, i3);
            }
            yw ywVar = avVar.c;
            if (ywVar != null) {
                ywVar.s = avVar.f;
                ywVar.w = avVar.h;
            }
            yw ywVar2 = avVar.d;
            if (ywVar2 != null) {
                ywVar2.s = avVar.f;
                ywVar2.w = avVar.e;
            }
        } else {
            avVar = this;
            i3 = 1;
        }
        avVar.setMeasuredDimension(size, i3);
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
