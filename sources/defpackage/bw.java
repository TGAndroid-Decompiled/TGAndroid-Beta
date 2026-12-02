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
public final class bw extends FrameLayout implements yrb, ptb {
    public final o E;
    public int a;
    public final k b;
    public final zv c;
    public final aw d;
    public TL_iv.pageBlockSlideshow e;
    public nw f;
    public nw h;
    public final int n;
    public int r;
    public int s;
    public float w;
    public int x;
    public final px y;

    public bw(o oVar, Activity activity, px pxVar) {
        super(activity);
        this.E = oVar;
        this.n = ol.M(18.0f);
        this.y = pxVar;
        if (o.D1 == null) {
            Paint paint = new Paint(1);
            o.D1 = paint;
            paint.setColor(-1);
        }
        k kVar = new k(this, activity);
        this.b = kVar;
        kVar.b(new xv(this, (byte) 0));
        zv zvVar = new zv(this);
        this.c = zvVar;
        kVar.setAdapter(zvVar);
        int w0 = xtb.w0(null, xtb.d6, false);
        this.a = w0;
        ol.x3(kVar, w0);
        addView(kVar);
        aw awVar = new aw(this, activity);
        this.d = awVar;
        addView(awVar);
        setWillNotDraw(false);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(xtb.d6));
    }

    @Override
    public final void k(ArrayList arrayList) {
        nw nwVar = this.f;
        if (nwVar != null) {
            arrayList.add(nwVar);
        }
        nw nwVar2 = this.h;
        if (nwVar2 != null) {
            arrayList.add(nwVar2);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        nw nwVar = this.f;
        if (nwVar != null) {
            nwVar.k(this);
        }
        nw nwVar2 = this.h;
        if (nwVar2 != null) {
            nwVar2.k(this);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        nw nwVar = this.f;
        if (nwVar != null) {
            nwVar.h(this);
        }
        nw nwVar2 = this.h;
        if (nwVar2 != null) {
            nwVar2.h(this);
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        if (this.e != null) {
            nw nwVar = this.f;
            o oVar = this.E;
            int i = this.n;
            int i2 = 0;
            if (nwVar != null) {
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
        StringBuilder sb = new StringBuilder(pf6.M0(2131754851, null));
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
        int M = ol.M(8.0f);
        k kVar = this.b;
        kVar.layout(0, M, kVar.getMeasuredWidth(), kVar.getMeasuredHeight() + ol.M(8.0f));
        int bottom = kVar.getBottom() - ol.M(23.0f);
        aw awVar = this.d;
        awVar.layout(0, bottom, awVar.getMeasuredWidth(), awVar.getMeasuredHeight() + bottom);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        bw bwVar;
        int i3;
        int size = View.MeasureSpec.getSize(i);
        if (this.e != null) {
            int M = ol.M(310.0f);
            this.b.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(M, 1073741824));
            this.e.items.size();
            this.d.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(ol.M(10.0f), 1073741824));
            int M2 = size - ol.M(36.0f);
            int M3 = ol.M(16.0f) + M;
            this.r = M3;
            TL_iv.pageBlockSlideshow pageblockslideshow = this.e;
            TL_iv.RichText richText = pageblockslideshow.caption.text;
            HashSet hashSet = o.d1;
            Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
            o oVar = this.E;
            bwVar = this;
            nw n = o.n(oVar, bwVar, null, richText, M2, M3, pageblockslideshow, alignment, 0, this.y);
            bwVar.f = n;
            int i4 = bwVar.n;
            if (n != null) {
                int height = bwVar.f.d.getHeight() + ol.M(4.0f);
                bwVar.s = height;
                M = dn9.w(4.0f, height, M);
                nw nwVar = bwVar.f;
                nwVar.s = i4;
                nwVar.w = bwVar.r;
            } else {
                bwVar.s = 0;
            }
            TL_iv.pageBlockSlideshow pageblockslideshow2 = bwVar.e;
            TL_iv.RichText richText2 = pageblockslideshow2.caption.credit;
            if (bwVar.y.H) {
                alignment = g6b.a();
            }
            nw n2 = o.n(oVar, bwVar, null, richText2, M2, 0, pageblockslideshow2, alignment, 0, bwVar.y);
            bwVar.h = n2;
            if (n2 != null) {
                M += bwVar.h.d.getHeight() + ol.M(4.0f);
                nw nwVar2 = bwVar.h;
                nwVar2.s = i4;
                nwVar2.w = bwVar.r + bwVar.s;
            }
            i3 = ol.M(16.0f) + M;
        } else {
            bwVar = this;
            i3 = 1;
        }
        bwVar.setMeasuredDimension(size, i3);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        nw nwVar = this.f;
        int i = this.n;
        int i2 = this.r;
        o oVar = this.E;
        if (!o.i(oVar, this.y, motionEvent, this, nwVar, i, i2)) {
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
                int w0 = xtb.w0(null, xtb.d6, false);
                if (w0 != this.a) {
                    this.a = w0;
                    ol.x3(kVar, w0);
                }
            } catch (Exception e) {
                ve4.g(e, true);
            }
        }
    }
}
