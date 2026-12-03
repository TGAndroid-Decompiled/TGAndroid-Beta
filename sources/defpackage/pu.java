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
public final class pu extends View implements yrb, qw {
    public final tm5 a;
    public final qx b;
    public ow c;
    public int d;
    public final int e;
    public TL_iv.pageBlockAuthorDate f;

    public pu(Activity activity, tm5 tm5Var, qx qxVar) {
        super(activity);
        this.e = pl.M(8.0f);
        this.a = tm5Var;
        this.b = qxVar;
    }

    @Override
    public int getBoundLeft() {
        ow owVar = this.c;
        if (owVar == null) {
            return -1;
        }
        int i = owVar.s;
        return op8.h(this.a, 18.0f, owVar.m() + i);
    }

    @Override
    public int getBoundRight() {
        ow owVar = this.c;
        if (owVar == null) {
            return -1;
        }
        int i = owVar.s;
        return op8.C(this.a, 18.0f, owVar.n() + i);
    }

    @Override
    public int getLastLineBoundRight() {
        ow owVar = this.c;
        if (owVar == null) {
            return -1;
        }
        int i = owVar.s;
        return op8.C(this.a, 18.0f, owVar.o() + i);
    }

    public int getMinWidth() {
        return op8.a(this);
    }

    @Override
    public final void k(ArrayList arrayList) {
        ow owVar = this.c;
        if (owVar != null) {
            arrayList.add(owVar);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ow owVar = this.c;
        if (owVar != null) {
            owVar.k(this);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ow owVar = this.c;
        if (owVar != null) {
            owVar.h(this);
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
        ow owVar = this.c;
        if (owVar == null) {
            return;
        }
        accessibilityNodeInfo.setText(o.g(this.a, this.b, owVar));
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
            qx qxVar = this.b;
            if (qxVar != null) {
                webPage = qxVar.F;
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
                r4 = qf6.a0(null, null, 2131754025, qf6.D0().h0().format(this.f.published_date * 1000), z);
            } else if (!TextUtils.isEmpty(z)) {
                r4 = qf6.a0(null, null, 2131754041, z);
            } else {
                r4 = qf6.D0().h0().format(this.f.published_date * 1000);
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
                    ve4.g(e, true);
                }
            }
            ow m = o.m(this.a, this, r4, null, i3 - pl.M(36.0f), this.e, this.f, this.b);
            this.c = m;
            if (m != null) {
                int height = this.c.d.getHeight() + pl.M(16.0f);
                if (qxVar != null && qxVar.H) {
                    M = (int) Math.floor(((i3 - this.c.d.getLineLeft(0)) - this.c.d.getLineWidth(0)) - pl.M(16.0f));
                    this.d = M;
                } else {
                    M = pl.M(18.0f);
                    this.d = M;
                }
                ow owVar = this.c;
                owVar.s = M;
                owVar.w = this.e;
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
