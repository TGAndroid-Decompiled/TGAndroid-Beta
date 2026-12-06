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
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.o;
public final class uu extends View implements stb, vw {
    public final gn5 a;
    public final vx b;
    public tw c;
    public int d;
    public final int e;
    public TL_iv.pageBlockAuthorDate f;

    public uu(Activity activity, gn5 gn5Var, vx vxVar) {
        super(activity);
        this.e = ul.M(8.0f);
        this.a = gn5Var;
        this.b = vxVar;
    }

    @Override
    public int getBoundLeft() {
        tw twVar = this.c;
        if (twVar == null) {
            return -1;
        }
        int i = twVar.s;
        return er8.h(this.a, 18.0f, twVar.m() + i);
    }

    @Override
    public int getBoundRight() {
        tw twVar = this.c;
        if (twVar == null) {
            return -1;
        }
        int i = twVar.s;
        return er8.C(this.a, 18.0f, twVar.n() + i);
    }

    @Override
    public int getLastLineBoundRight() {
        tw twVar = this.c;
        if (twVar == null) {
            return -1;
        }
        int i = twVar.s;
        return er8.C(this.a, 18.0f, twVar.o() + i);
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
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        tw twVar = this.c;
        if (twVar != null) {
            twVar.k(this);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        tw twVar = this.c;
        if (twVar != null) {
            twVar.h(this);
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        if (this.f != null && this.c != null) {
            canvas.save();
            canvas.translate(this.d, this.e);
            o.s(this.a, canvas, this, 0);
            this.c.d(canvas, this);
            canvas.restore();
        }
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName("android.widget.TextView");
        accessibilityNodeInfo.setEnabled(true);
        tw twVar = this.c;
        if (twVar == null) {
            return;
        }
        accessibilityNodeInfo.setText(o.g(this.a, this.b, twVar));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        TLRPC.WebPage webPage;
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
            HashSet hashSet = o.d1;
            vx vxVar = this.b;
            if (vxVar != null) {
                webPage = vxVar.F;
            } else {
                webPage = null;
            }
            CharSequence z = o.z(this.a, webPage, this, richText, richText, pageblockauthordate, size);
            i3 = size;
            if (z instanceof Spannable) {
                spannable = (Spannable) z;
                metricAffectingSpanArr = (MetricAffectingSpan[]) spannable.getSpans(0, z.length(), MetricAffectingSpan.class);
            } else {
                spannable = null;
                metricAffectingSpanArr = null;
            }
            if (this.f.published_date != 0 && !TextUtils.isEmpty(z)) {
                r4 = fg6.a0(null, null, 2131754025, fg6.D0().h0().format(this.f.published_date * 1000), z);
            } else if (!TextUtils.isEmpty(z)) {
                r4 = fg6.a0(null, null, 2131754041, z);
            } else {
                r4 = fg6.D0().h0().format(this.f.published_date * 1000);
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
                    if4.g(e, true);
                }
            }
            tw m = o.m(this.a, this, r4, null, i3 - ul.M(36.0f), this.e, this.f, this.b);
            this.c = m;
            if (m != null) {
                int height = this.c.d.getHeight() + ul.M(16.0f);
                if (vxVar != null && vxVar.H) {
                    M = (int) Math.floor(((i3 - this.c.d.getLineLeft(0)) - this.c.d.getLineWidth(0)) - ul.M(16.0f));
                    this.d = M;
                } else {
                    M = ul.M(18.0f);
                    this.d = M;
                }
                tw twVar = this.c;
                twVar.s = M;
                twVar.w = this.e;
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
        if (!o.i(this.a, this.b, motionEvent, this, this.c, this.d, this.e) && !super.onTouchEvent(motionEvent)) {
            return false;
        }
        return true;
    }

    public void setBlock(TL_iv.pageBlockAuthorDate pageblockauthordate) {
        this.f = pageblockauthordate;
        requestLayout();
    }
}
