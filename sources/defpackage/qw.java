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
public final class qw extends View implements xje, mx {
    public final mp5 a;
    public final my b;
    public kx c;
    public kx d;
    public int e;
    public int f;
    public int h;
    public TL_iv.pageBlockPullquote n;

    public qw(Activity activity, mp5 mp5Var, my myVar) {
        super(activity);
        this.a = mp5Var;
        this.b = myVar;
    }

    @Override
    public int getBoundLeft() {
        int i;
        kx kxVar = this.c;
        if (kxVar != null) {
            i = Math.min(Integer.MAX_VALUE, kxVar.m() + kxVar.s);
        } else {
            i = Integer.MAX_VALUE;
        }
        kx kxVar2 = this.d;
        if (kxVar2 != null) {
            i = Math.min(i, kxVar2.m() + kxVar2.s);
        }
        if (i == Integer.MAX_VALUE) {
            return -1;
        }
        return nu8.i(this.a, 18.0f, i);
    }

    @Override
    public int getBoundRight() {
        int i;
        kx kxVar = this.c;
        if (kxVar != null) {
            i = Math.max(Integer.MIN_VALUE, kxVar.n() + kxVar.s);
        } else {
            i = Integer.MIN_VALUE;
        }
        kx kxVar2 = this.d;
        if (kxVar2 != null) {
            i = Math.max(i, kxVar2.n() + kxVar2.s);
        }
        if (i == Integer.MIN_VALUE) {
            return -1;
        }
        return nu8.D(this.a, 18.0f, i);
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
        if (this.n != null) {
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
        spannableStringBuilder.append((CharSequence) ", ").append((CharSequence) fj6.M0(2131754854, null));
        accessibilityNodeInfo.setText(spannableStringBuilder);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        qw qwVar;
        int i3;
        int i4;
        int size = View.MeasureSpec.getSize(i);
        mp5 mp5Var = this.a;
        mp5Var.getClass();
        this.f = nm.M(18.0f);
        mp5Var.getClass();
        this.h = nm.M(8.0f);
        TL_iv.pageBlockPullquote pageblockpullquote = this.n;
        if (pageblockpullquote != null) {
            TL_iv.RichText richText = pageblockpullquote.text;
            mp5 mp5Var2 = this.a;
            qwVar = this;
            kx m = l.m(mp5Var2, qwVar, null, richText, nu8.i(mp5Var2, 36.0f, size), this.h, this.n, this.b);
            qwVar.c = m;
            if (m != null) {
                mp5Var.getClass();
                i4 = qwVar.c.d.getHeight() + nm.M(8.0f);
                kx kxVar = qwVar.c;
                kxVar.s = qwVar.f;
                kxVar.w = qwVar.h;
            } else {
                i4 = 0;
            }
            i3 = i4;
            qwVar.e = nm.M(2.0f) + i3;
            TL_iv.RichText richText2 = qwVar.n.caption;
            mp5 mp5Var3 = qwVar.a;
            kx m2 = l.m(mp5Var3, qwVar, null, richText2, nu8.i(mp5Var3, 36.0f, size), qwVar.e, qwVar.n, qwVar.b);
            qwVar.d = m2;
            if (m2 != null) {
                mp5Var.getClass();
                i3 += qwVar.d.d.getHeight() + nm.M(8.0f);
                kx kxVar2 = qwVar.d;
                kxVar2.s = qwVar.f;
                kxVar2.w = qwVar.e;
            }
            if (i3 != 0) {
                i3 = nu8.D(mp5Var, 8.0f, i3);
            }
        } else {
            qwVar = this;
            i3 = 1;
        }
        qwVar.setMeasuredDimension(size, i3);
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

    public void setBlock(TL_iv.pageBlockPullquote pageblockpullquote) {
        this.n = pageblockpullquote;
        requestLayout();
    }
}
