package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.text.SpannableStringBuilder;
import android.view.MotionEvent;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.l;
public final class mv extends View implements xje, mx {
    public final mp5 a;
    public final my b;
    public kx c;
    public kx d;
    public int e;
    public int f;
    public int h;
    public TL_iv.pageBlockBlockquote n;

    public mv(Activity activity, mp5 mp5Var, my myVar) {
        super(activity);
        this.a = mp5Var;
        this.b = myVar;
    }

    @Override
    public int getBoundLeft() {
        int i;
        mp5 mp5Var = this.a;
        mp5Var.getClass();
        int M = nm.M(18.0f);
        kx kxVar = this.c;
        if (kxVar != null) {
            i = Math.min(Integer.MAX_VALUE, (kxVar.m() + kxVar.s) - M);
        } else {
            i = Integer.MAX_VALUE;
        }
        kx kxVar2 = this.d;
        if (kxVar2 != null) {
            i = Math.min(i, (kxVar2.m() + kxVar2.s) - M);
        }
        if (i == Integer.MAX_VALUE) {
            return -1;
        }
        return nu8.i(mp5Var, 18.0f, i);
    }

    @Override
    public int getBoundRight() {
        int i;
        mp5 mp5Var = this.a;
        mp5Var.getClass();
        int M = nm.M(18.0f);
        kx kxVar = this.c;
        if (kxVar != null) {
            i = Math.max(Integer.MIN_VALUE, kxVar.n() + kxVar.s + M);
        } else {
            i = Integer.MIN_VALUE;
        }
        kx kxVar2 = this.d;
        if (kxVar2 != null) {
            i = Math.max(i, kxVar2.n() + kxVar2.s + M);
        }
        if (i == Integer.MIN_VALUE) {
            return -1;
        }
        return nu8.D(mp5Var, 18.0f, i);
    }

    @Override
    public int getLastLineBoundRight() {
        kx kxVar = this.d;
        mp5 mp5Var = this.a;
        if (kxVar != null) {
            int o = kxVar.o() + kxVar.s;
            mp5Var.getClass();
            return nm.M(18.0f) + o;
        }
        kx kxVar2 = this.c;
        if (kxVar2 != null) {
            int o2 = kxVar2.o() + kxVar2.s;
            mp5Var.getClass();
            return nm.M(18.0f) + o2;
        }
        return -1;
    }

    public int getMinWidth() {
        return nu8.a(this);
    }

    @Override
    public final void h(ArrayList arrayList) {
        kx kxVar = this.c;
        if (kxVar != null) {
            arrayList.add(kxVar);
        }
        kx kxVar2 = this.d;
        if (kxVar2 != null) {
            arrayList.add(kxVar2);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        kx kxVar = this.c;
        if (kxVar != null) {
            kxVar.k(this);
        }
        kx kxVar2 = this.d;
        if (kxVar2 != null) {
            kxVar2.k(this);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        kx kxVar = this.c;
        if (kxVar != null) {
            kxVar.h(this);
        }
        kx kxVar2 = this.d;
        if (kxVar2 != null) {
            kxVar2.h(this);
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        if (this.n == null) {
            return;
        }
        kx kxVar = this.c;
        mp5 mp5Var = this.a;
        int i = 0;
        if (kxVar != null) {
            canvas.save();
            canvas.translate(this.f, this.h);
            l.s(mp5Var, canvas, this, 0);
            this.c.d(canvas, this);
            canvas.restore();
            i = 1;
        }
        if (this.d != null) {
            canvas.save();
            canvas.translate(this.f, this.e);
            l.s(mp5Var, canvas, this, i);
            this.d.d(canvas, this);
            canvas.restore();
        }
        my myVar = this.b;
        if (myVar != null && myVar.K) {
            int measuredWidth = getMeasuredWidth() - nm.M(20.0f);
            canvas.drawRect(measuredWidth, nm.M(6.0f), nm.M(2.0f) + measuredWidth, getMeasuredHeight() - nm.M(6.0f), l.v1);
        } else {
            mp5Var.getClass();
            mp5Var.getClass();
            canvas.drawRect(nm.M((this.n.level * 14) + 18), nm.M(6.0f), nm.M((this.n.level * 14) + 20), getMeasuredHeight() - nm.M(6.0f), l.v1);
        }
        l.r(canvas, mp5Var, this.n, getMeasuredHeight());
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
        kx kxVar = this.c;
        my myVar = this.b;
        mp5 mp5Var = this.a;
        if (kxVar != null && (g2 = l.g(mp5Var, myVar, kxVar)) != null) {
            spannableStringBuilder.append(g2);
        }
        kx kxVar2 = this.d;
        if (kxVar2 != null && (g = l.g(mp5Var, myVar, kxVar2)) != null) {
            if (spannableStringBuilder.length() > 0) {
                spannableStringBuilder.append((CharSequence) ", ");
            }
            spannableStringBuilder.append(g);
        }
        if (spannableStringBuilder.length() == 0) {
            return;
        }
        spannableStringBuilder.append((CharSequence) ", ").append((CharSequence) fj6.M0(2131754868, null));
        accessibilityNodeInfo.setText(spannableStringBuilder);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        mv mvVar;
        int i3;
        int size = View.MeasureSpec.getSize(i);
        mp5 mp5Var = this.a;
        mp5Var.getClass();
        this.h = nm.M(8.0f);
        if (this.n != null) {
            int i4 = nu8.i(mp5Var, 50.0f, size);
            int i5 = this.n.level;
            if (i5 > 0) {
                i4 -= nm.M(i5 * 14);
            }
            int i6 = i4;
            TL_iv.pageBlockBlockquote pageblockblockquote = this.n;
            mvVar = this;
            kx m = l.m(this.a, mvVar, null, pageblockblockquote.text, i6, this.h, pageblockblockquote, this.b);
            mvVar.c = m;
            if (m != null) {
                mp5Var.getClass();
                i3 = mvVar.c.d.getHeight() + nm.M(8.0f);
            } else {
                i3 = 0;
            }
            int i7 = mvVar.n.level;
            my myVar = mvVar.b;
            if (i7 > 0) {
                if (myVar != null && myVar.K) {
                    mvVar.f = nm.M((i7 * 14) + 14);
                } else {
                    mvVar.f = nu8.D(mp5Var, 32.0f, nm.M(i7 * 14));
                }
            } else if (myVar != null && myVar.K) {
                mvVar.f = nm.M(14.0f);
            } else {
                mp5Var.getClass();
                mvVar.f = nm.M(32.0f);
            }
            int D = nu8.D(mp5Var, 8.0f, i3);
            mvVar.e = D;
            TL_iv.pageBlockBlockquote pageblockblockquote2 = mvVar.n;
            kx m2 = l.m(mvVar.a, mvVar, null, pageblockblockquote2.caption, i6, D, pageblockblockquote2, mvVar.b);
            mvVar.d = m2;
            if (m2 != null) {
                mp5Var.getClass();
                i3 += mvVar.d.d.getHeight() + nm.M(8.0f);
            }
            if (i3 != 0) {
                i3 = nu8.D(mp5Var, 8.0f, i3);
            }
            kx kxVar = mvVar.c;
            if (kxVar != null) {
                kxVar.s = mvVar.f;
                kxVar.w = mvVar.h;
            }
            kx kxVar2 = mvVar.d;
            if (kxVar2 != null) {
                kxVar2.s = mvVar.f;
                kxVar2.w = mvVar.e;
            }
        } else {
            mvVar = this;
            i3 = 1;
        }
        mvVar.setMeasuredDimension(size, i3);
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

    public void setBlock(TL_iv.pageBlockBlockquote pageblockblockquote) {
        this.n = pageblockblockquote;
        requestLayout();
    }
}
