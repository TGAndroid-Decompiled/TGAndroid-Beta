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
public final class ow extends FrameLayout implements j4c, c6c {
    public final o H;
    public int a;
    public final k b;
    public final mw c;
    public final nw d;
    public TL_iv.pageBlockSlideshow e;
    public ax f;
    public ax h;
    public final int n;
    public int r;
    public int s;
    public float w;
    public int x;
    public final dy y;

    public ow(o oVar, Activity activity, dy dyVar) {
        super(activity);
        this.H = oVar;
        this.n = cm.M(18.0f);
        this.y = dyVar;
        if (o.G1 == null) {
            Paint paint = new Paint(1);
            o.G1 = paint;
            paint.setColor(-1);
        }
        k kVar = new k(this, activity);
        this.b = kVar;
        kVar.b(new kw(this, (byte) 0));
        mw mwVar = new mw(this);
        this.c = mwVar;
        kVar.setAdapter(mwVar);
        int v0 = j6c.v0(null, j6c.X5, false);
        this.a = v0;
        cm.z3(kVar, v0);
        addView(kVar);
        nw nwVar = new nw(this, activity);
        this.d = nwVar;
        addView(nwVar);
        setWillNotDraw(false);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(j6c.X5));
    }

    @Override
    public final void j(ArrayList arrayList) {
        ax axVar = this.f;
        if (axVar != null) {
            arrayList.add(axVar);
        }
        ax axVar2 = this.h;
        if (axVar2 != null) {
            arrayList.add(axVar2);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ax axVar = this.f;
        if (axVar != null) {
            axVar.k(this);
        }
        ax axVar2 = this.h;
        if (axVar2 != null) {
            axVar2.k(this);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ax axVar = this.f;
        if (axVar != null) {
            axVar.h(this);
        }
        ax axVar2 = this.h;
        if (axVar2 != null) {
            axVar2.h(this);
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        if (this.e != null) {
            ax axVar = this.f;
            o oVar = this.H;
            int i = this.n;
            int i2 = 0;
            if (axVar != null) {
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
        StringBuilder sb = new StringBuilder(on6.M0(2131754851, null));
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
        int M = cm.M(8.0f);
        k kVar = this.b;
        kVar.layout(0, M, kVar.getMeasuredWidth(), kVar.getMeasuredHeight() + cm.M(8.0f));
        int bottom = kVar.getBottom() - cm.M(23.0f);
        nw nwVar = this.d;
        nwVar.layout(0, bottom, nwVar.getMeasuredWidth(), nwVar.getMeasuredHeight() + bottom);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        ow owVar;
        int i3;
        int size = View.MeasureSpec.getSize(i);
        if (this.e != null) {
            int M = cm.M(310.0f);
            this.b.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(M, 1073741824));
            this.e.items.size();
            this.d.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(cm.M(10.0f), 1073741824));
            int M2 = size - cm.M(36.0f);
            int M3 = cm.M(16.0f) + M;
            this.r = M3;
            TL_iv.pageBlockSlideshow pageblockslideshow = this.e;
            TL_iv.RichText richText = pageblockslideshow.caption.text;
            HashSet hashSet = o.g1;
            Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
            o oVar = this.H;
            owVar = this;
            ax n = o.n(oVar, owVar, null, richText, M2, M3, pageblockslideshow, alignment, 0, this.y);
            owVar.f = n;
            int i4 = owVar.n;
            if (n != null) {
                int height = owVar.f.d.getHeight() + cm.M(4.0f);
                owVar.s = height;
                M = le9.w(4.0f, height, M);
                ax axVar = owVar.f;
                axVar.s = i4;
                axVar.w = owVar.r;
            } else {
                owVar.s = 0;
            }
            TL_iv.pageBlockSlideshow pageblockslideshow2 = owVar.e;
            TL_iv.RichText richText2 = pageblockslideshow2.caption.credit;
            if (owVar.y.K) {
                alignment = gib.a();
            }
            ax n2 = o.n(oVar, owVar, null, richText2, M2, 0, pageblockslideshow2, alignment, 0, owVar.y);
            owVar.h = n2;
            if (n2 != null) {
                M += owVar.h.d.getHeight() + cm.M(4.0f);
                ax axVar2 = owVar.h;
                axVar2.s = i4;
                axVar2.w = owVar.r + owVar.s;
            }
            i3 = cm.M(16.0f) + M;
        } else {
            owVar = this;
            i3 = 1;
        }
        owVar.setMeasuredDimension(size, i3);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        ax axVar = this.f;
        int i = this.n;
        int i2 = this.r;
        o oVar = this.H;
        if (!o.i(oVar, this.y, motionEvent, this, axVar, i, i2)) {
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
                int v0 = j6c.v0(null, j6c.X5, false);
                if (v0 != this.a) {
                    this.a = v0;
                    cm.z3(kVar, v0);
                }
            } catch (Exception e) {
                pj4.g(e, true);
            }
        }
    }
}
