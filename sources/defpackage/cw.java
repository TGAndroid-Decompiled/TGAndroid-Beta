package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.Layout;
import android.view.MotionEvent;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.k;
import org.telegram.ui.o;
public final class cw extends FrameLayout implements yrb, ptb {
    public final o E;
    public int a;
    public final k b;
    public final aw c;
    public final bw d;
    public TL_iv.pageBlockSlideshow e;
    public ow f;
    public ow h;
    public final int n;
    public int r;
    public int s;
    public float w;
    public int x;
    public final qx y;

    public cw(o oVar, Activity activity, qx qxVar) {
        super(activity);
        this.E = oVar;
        this.n = pl.M(18.0f);
        this.y = qxVar;
        if (o.D1 == null) {
            Paint paint = new Paint(1);
            o.D1 = paint;
            paint.setColor(-1);
        }
        k kVar = new k(this, activity);
        this.b = kVar;
        kVar.b(new yv(this, (byte) 0));
        aw awVar = new aw(this);
        this.c = awVar;
        kVar.setAdapter(awVar);
        int w0 = wtb.w0(null, wtb.d6, false);
        this.a = w0;
        pl.y3(kVar, w0);
        addView(kVar);
        bw bwVar = new bw(this, activity);
        this.d = bwVar;
        addView(bwVar);
        setWillNotDraw(false);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(wtb.d6));
    }

    @Override
    public final void k(ArrayList arrayList) {
        ow owVar = this.f;
        if (owVar != null) {
            arrayList.add(owVar);
        }
        ow owVar2 = this.h;
        if (owVar2 != null) {
            arrayList.add(owVar2);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ow owVar = this.f;
        if (owVar != null) {
            owVar.k(this);
        }
        ow owVar2 = this.h;
        if (owVar2 != null) {
            owVar2.k(this);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ow owVar = this.f;
        if (owVar != null) {
            owVar.h(this);
        }
        ow owVar2 = this.h;
        if (owVar2 != null) {
            owVar2.h(this);
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        if (this.e != null) {
            ow owVar = this.f;
            o oVar = this.E;
            int i = this.n;
            int i2 = 0;
            if (owVar != null) {
                canvas.save();
                canvas.translate(i, this.r);
                o.s(oVar, canvas, this, 0);
                this.f.d(canvas, this);
                canvas.restore();
                i2 = 1;
            }
            if (this.h != null) {
                canvas.save();
                canvas.translate(i, this.r + this.s);
                o.s(oVar, canvas, this, i2);
                this.h.d(canvas, this);
                canvas.restore();
            }
        }
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setEnabled(true);
        StringBuilder sb = new StringBuilder(qf6.M0(2131754851, null));
        if (this.f != null) {
            sb.append(", ");
            sb.append(this.f.d.getText());
        }
        if (this.h != null) {
            sb.append(", ");
            sb.append(this.h.d.getText());
        }
        accessibilityNodeInfo.setText(sb);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int M = pl.M(8.0f);
        k kVar = this.b;
        kVar.layout(0, M, kVar.getMeasuredWidth(), kVar.getMeasuredHeight() + pl.M(8.0f));
        int bottom = kVar.getBottom() - pl.M(23.0f);
        bw bwVar = this.d;
        bwVar.layout(0, bottom, bwVar.getMeasuredWidth(), bwVar.getMeasuredHeight() + bottom);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        cw cwVar;
        int i3;
        int size = View.MeasureSpec.getSize(i);
        if (this.e != null) {
            int M = pl.M(310.0f);
            this.b.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(M, 1073741824));
            this.e.items.size();
            this.d.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(pl.M(10.0f), 1073741824));
            int M2 = size - pl.M(36.0f);
            int M3 = pl.M(16.0f) + M;
            this.r = M3;
            TL_iv.pageBlockSlideshow pageblockslideshow = this.e;
            TL_iv.RichText richText = pageblockslideshow.caption.text;
            HashSet hashSet = o.d1;
            Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
            o oVar = this.E;
            cwVar = this;
            ow n = o.n(oVar, cwVar, null, richText, M2, M3, pageblockslideshow, alignment, 0, this.y);
            cwVar.f = n;
            int i4 = cwVar.n;
            if (n != null) {
                int height = cwVar.f.d.getHeight() + pl.M(4.0f);
                cwVar.s = height;
                M = ep9.v(4.0f, height, M);
                ow owVar = cwVar.f;
                owVar.s = i4;
                owVar.w = cwVar.r;
            } else {
                cwVar.s = 0;
            }
            TL_iv.pageBlockSlideshow pageblockslideshow2 = cwVar.e;
            TL_iv.RichText richText2 = pageblockslideshow2.caption.credit;
            if (cwVar.y.H) {
                alignment = g6b.a();
            }
            ow n2 = o.n(oVar, cwVar, null, richText2, M2, 0, pageblockslideshow2, alignment, 0, cwVar.y);
            cwVar.h = n2;
            if (n2 != null) {
                M += cwVar.h.d.getHeight() + pl.M(4.0f);
                ow owVar2 = cwVar.h;
                owVar2.s = i4;
                owVar2.w = cwVar.r + cwVar.s;
            }
            i3 = pl.M(16.0f) + M;
        } else {
            cwVar = this;
            i3 = 1;
        }
        cwVar.setMeasuredDimension(size, i3);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        ow owVar = this.f;
        int i = this.n;
        int i2 = this.r;
        o oVar = this.E;
        if (!o.i(oVar, this.y, motionEvent, this, owVar, i, i2)) {
            if (!o.i(oVar, this.y, motionEvent, this, this.h, this.n, this.r + this.s) && !super.onTouchEvent(motionEvent)) {
                return false;
            }
            return true;
        }
        return true;
    }

    @Override
    public final void updateColors() {
        k kVar = this.b;
        if (kVar != null) {
            try {
                int w0 = wtb.w0(null, wtb.d6, false);
                if (w0 != this.a) {
                    this.a = w0;
                    pl.y3(kVar, w0);
                }
            } catch (Exception e) {
                ve4.g(e, true);
            }
        }
    }
}
