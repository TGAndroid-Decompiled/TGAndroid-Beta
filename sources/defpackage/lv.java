package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.text.Spannable;
import android.text.TextUtils;
import android.text.style.MetricAffectingSpan;
import android.view.MotionEvent;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.l;
public final class lv extends View implements bhe, mx {
    public final kp5 a;
    public final my b;
    public kx c;
    public int d;
    public final int e;
    public TL_iv.pageBlockAuthorDate f;

    public lv(Activity activity, kp5 kp5Var, my myVar) {
        super(activity);
        this.e = nm.M(8.0f);
        this.a = kp5Var;
        this.b = myVar;
    }

    @Override
    public int getBoundLeft() {
        kx kxVar = this.c;
        if (kxVar == null) {
            return -1;
        }
        int i = kxVar.s;
        return vs8.i(this.a, 18.0f, kxVar.m() + i);
    }

    @Override
    public int getBoundRight() {
        kx kxVar = this.c;
        if (kxVar == null) {
            return -1;
        }
        int i = kxVar.s;
        return vs8.D(this.a, 18.0f, kxVar.n() + i);
    }

    @Override
    public int getLastLineBoundRight() {
        kx kxVar = this.c;
        if (kxVar == null) {
            return -1;
        }
        int i = kxVar.s;
        return vs8.D(this.a, 18.0f, kxVar.o() + i);
    }

    public int getMinWidth() {
        return vs8.a(this);
    }

    @Override
    public final void h(ArrayList arrayList) {
        kx kxVar = this.c;
        if (kxVar != null) {
            arrayList.add(kxVar);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        kx kxVar = this.c;
        if (kxVar != null) {
            kxVar.k(this);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        kx kxVar = this.c;
        if (kxVar != null) {
            kxVar.h(this);
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        if (this.f != null && this.c != null) {
            canvas.save();
            canvas.translate(this.d, this.e);
            l.s(this.a, canvas, this, 0);
            this.c.d(canvas, this);
            canvas.restore();
        }
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName("android.widget.TextView");
        accessibilityNodeInfo.setEnabled(true);
        kx kxVar = this.c;
        if (kxVar == null) {
            return;
        }
        accessibilityNodeInfo.setText(l.g(this.a, this.b, kxVar));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        j2d j2dVar;
        Spannable spannable;
        MetricAffectingSpan[] metricAffectingSpanArr;
        ?? r4;
        int indexOf;
        int M;
        int size = View.MeasureSpec.getSize(i);
        TL_iv.pageBlockAuthorDate pageblockauthordate = this.f;
        int i4 = 1;
        if (pageblockauthordate != null) {
            TL_iv.RichText richText = pageblockauthordate.author;
            HashSet hashSet = l.g1;
            my myVar = this.b;
            if (myVar != null) {
                j2dVar = myVar.I;
            } else {
                j2dVar = null;
            }
            CharSequence z = l.z(this.a, j2dVar, this, richText, richText, pageblockauthordate, size);
            i3 = size;
            if (z instanceof Spannable) {
                spannable = (Spannable) z;
                metricAffectingSpanArr = (MetricAffectingSpan[]) spannable.getSpans(0, z.length(), MetricAffectingSpan.class);
            } else {
                spannable = null;
                metricAffectingSpanArr = null;
            }
            if (this.f.published_date != 0 && !TextUtils.isEmpty(z)) {
                r4 = ki6.a0(null, null, 2131753993, ki6.D0().h0().format(this.f.published_date * 1000), z);
            } else if (!TextUtils.isEmpty(z)) {
                r4 = ki6.a0(null, null, 2131754009, z);
            } else {
                r4 = ki6.D0().h0().format(this.f.published_date * 1000);
            }
            if (metricAffectingSpanArr != null) {
                try {
                    if (metricAffectingSpanArr.length > 0 && (indexOf = TextUtils.indexOf((CharSequence) r4, z)) != -1) {
                        r4 = Spannable.Factory.getInstance().newSpannable(r4);
                        for (int i5 = 0; i5 < metricAffectingSpanArr.length; i5++) {
                            MetricAffectingSpan metricAffectingSpan = metricAffectingSpanArr[i5];
                            r4.setSpan(metricAffectingSpan, spannable.getSpanStart(metricAffectingSpan) + indexOf, spannable.getSpanEnd(metricAffectingSpanArr[i5]) + indexOf, 33);
                        }
                    }
                } catch (Exception e) {
                    tg4.g(e, true);
                }
            }
            kx m = l.m(this.a, this, r4, null, i3 - nm.M(36.0f), this.e, this.f, this.b);
            this.c = m;
            if (m != null) {
                int height = this.c.d.getHeight() + nm.M(16.0f);
                if (myVar != null && myVar.K) {
                    M = (int) Math.floor(((i3 - this.c.d.getLineLeft(0)) - this.c.d.getLineWidth(0)) - nm.M(16.0f));
                    this.d = M;
                } else {
                    M = nm.M(18.0f);
                    this.d = M;
                }
                kx kxVar = this.c;
                kxVar.s = M;
                kxVar.w = this.e;
                i4 = height;
            } else {
                i4 = 0;
            }
        } else {
            i3 = size;
        }
        setMeasuredDimension(i3, i4);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (!l.i(this.a, this.b, motionEvent, this, this.c, this.d, this.e) && !super.onTouchEvent(motionEvent)) {
            return false;
        }
        return true;
    }

    public void setBlock(TL_iv.pageBlockAuthorDate pageblockauthordate) {
        this.f = pageblockauthordate;
        requestLayout();
    }
}
