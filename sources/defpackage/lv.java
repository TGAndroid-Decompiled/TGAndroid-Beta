package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.text.Layout;
import android.view.MotionEvent;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.o;
public final class lv extends FrameLayout implements j4c {
    public final ev a;
    public final iv b;
    public ax c;
    public ax d;
    public int e;
    public int f;
    public int h;
    public int n;
    public boolean r;
    public TL_iv.pageBlockCollage s;
    public final kv w;
    public final dy x;
    public final o y;

    public lv(o oVar, Activity activity, dy dyVar) {
        super(activity);
        this.y = oVar;
        this.w = new kv(this);
        this.x = dyVar;
        ev evVar = new ev((byte) 0, activity, this);
        this.a = evVar;
        evVar.i(new fv(this));
        gv gvVar = new gv(this);
        gvVar.O = new hv(this);
        evVar.setLayoutManager(gvVar);
        iv ivVar = new iv(this);
        this.b = ivVar;
        evVar.setAdapter(ivVar);
        addView(evVar, zdf.c(-2.0f, -1));
        setWillNotDraw(false);
    }

    @Override
    public final void j(ArrayList arrayList) {
        ax axVar = this.c;
        if (axVar != null) {
            arrayList.add(axVar);
        }
        ax axVar2 = this.d;
        if (axVar2 != null) {
            arrayList.add(axVar2);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ax axVar = this.c;
        if (axVar != null) {
            axVar.k(this);
        }
        ax axVar2 = this.d;
        if (axVar2 != null) {
            axVar2.k(this);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ax axVar = this.c;
        if (axVar != null) {
            axVar.h(this);
        }
        ax axVar2 = this.d;
        if (axVar2 != null) {
            axVar2.h(this);
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        if (this.s != null) {
            ax axVar = this.c;
            o oVar = this.y;
            int i = 0;
            if (axVar != null) {
                canvas.save();
                canvas.translate(this.f, this.h);
                o.s(oVar, canvas, this, 0);
                this.c.d(canvas, this);
                canvas.restore();
                i = 1;
            }
            if (this.d != null) {
                canvas.save();
                canvas.translate(this.f, this.h + this.n);
                o.s(oVar, canvas, this, i);
                this.d.d(canvas, this);
                canvas.restore();
            }
        }
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setEnabled(true);
        StringBuilder sb = new StringBuilder(on6.M0(2131754891, null));
        if (this.c != null) {
            sb.append(", ");
            sb.append(this.c.d.getText());
        }
        if (this.d != null) {
            sb.append(", ");
            sb.append(this.d.d.getText());
        }
        accessibilityNodeInfo.setText(sb);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5 = this.e;
        int M = cm.M(8.0f);
        int i6 = this.e;
        ev evVar = this.a;
        evVar.layout(i5, M, evVar.getMeasuredWidth() + i6, cm.M(8.0f) + evVar.getMeasuredHeight());
    }

    @Override
    public final void onMeasure(int i, int i2) {
        lv lvVar;
        int M;
        int i3;
        int i4 = 1;
        this.r = true;
        int size = View.MeasureSpec.getSize(i);
        TL_iv.pageBlockCollage pageblockcollage = this.s;
        if (pageblockcollage != null) {
            int i5 = pageblockcollage.level;
            if (i5 > 0) {
                int M2 = cm.M(18.0f) + cm.M(i5 * 14);
                this.e = M2;
                this.f = M2;
                i3 = wz8.C(18.0f, M2, size);
                M = i3;
            } else {
                this.e = 0;
                this.f = cm.M(18.0f);
                M = size - cm.M(36.0f);
                i3 = size;
            }
            int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i3, 1073741824);
            ev evVar = this.a;
            evVar.measure(makeMeasureSpec, 0);
            int measuredHeight = evVar.getMeasuredHeight();
            int M3 = cm.M(8.0f) + measuredHeight;
            this.h = M3;
            TL_iv.pageBlockCollage pageblockcollage2 = this.s;
            TL_iv.RichText richText = pageblockcollage2.caption.text;
            HashSet hashSet = o.g1;
            Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
            o oVar = this.y;
            lvVar = this;
            ax n = o.n(oVar, lvVar, null, richText, M, M3, pageblockcollage2, alignment, 0, this.x);
            lvVar.c = n;
            if (n != null) {
                int height = lvVar.c.d.getHeight() + cm.M(4.0f);
                lvVar.n = height;
                measuredHeight = le9.w(4.0f, height, measuredHeight);
                ax axVar = lvVar.c;
                axVar.s = lvVar.f;
                axVar.w = lvVar.h;
            } else {
                lvVar.n = 0;
            }
            TL_iv.pageBlockCollage pageblockcollage3 = lvVar.s;
            TL_iv.RichText richText2 = pageblockcollage3.caption.credit;
            if (lvVar.x.K) {
                alignment = gib.a();
            }
            ax n2 = o.n(oVar, lvVar, null, richText2, M, 0, pageblockcollage3, alignment, 0, lvVar.x);
            lvVar.d = n2;
            if (n2 != null) {
                measuredHeight += lvVar.d.d.getHeight() + cm.M(4.0f);
                ax axVar2 = lvVar.d;
                axVar2.s = lvVar.f;
                axVar2.w = lvVar.h + lvVar.n;
            }
            int M4 = cm.M(16.0f) + measuredHeight;
            TL_iv.pageBlockCollage pageblockcollage4 = lvVar.s;
            if (pageblockcollage4.level > 0 && !pageblockcollage4.bottom) {
                i4 = cm.M(8.0f) + M4;
            } else {
                i4 = M4;
            }
        } else {
            lvVar = this;
        }
        lvVar.setMeasuredDimension(size, i4);
        lvVar.r = false;
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        ax axVar = this.c;
        int i = this.f;
        int i2 = this.h;
        o oVar = this.y;
        if (!o.i(oVar, this.x, motionEvent, this, axVar, i, i2)) {
            if (!o.i(oVar, this.x, motionEvent, this, this.d, this.f, this.h + this.n) && !super.onTouchEvent(motionEvent)) {
                return false;
            }
            return true;
        }
        return true;
    }
}
