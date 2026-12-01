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
public final class lu extends FrameLayout implements frb {
    public final eu a;
    public final iu b;
    public aw c;
    public aw d;
    public int e;
    public int f;
    public int h;
    public int n;
    public boolean r;
    public TL_iv.pageBlockCollage s;
    public final ku w;
    public final cx x;
    public final o y;

    public lu(o oVar, Activity activity, cx cxVar) {
        super(activity);
        this.y = oVar;
        this.w = new ku(this);
        this.x = cxVar;
        eu euVar = new eu((byte) 0, activity, this);
        this.a = euVar;
        euVar.i(new fu(this));
        gu guVar = new gu(this);
        guVar.O = new hu(this);
        euVar.setLayoutManager(guVar);
        iu iuVar = new iu(this);
        this.b = iuVar;
        euVar.setAdapter(iuVar);
        addView(euVar, vxe.c(-2.0f, -1));
        setWillNotDraw(false);
    }

    @Override
    public final void k(ArrayList arrayList) {
        aw awVar = this.c;
        if (awVar != null) {
            arrayList.add(awVar);
        }
        aw awVar2 = this.d;
        if (awVar2 != null) {
            arrayList.add(awVar2);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        aw awVar = this.c;
        if (awVar != null) {
            awVar.k(this);
        }
        aw awVar2 = this.d;
        if (awVar2 != null) {
            awVar2.k(this);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        aw awVar = this.c;
        if (awVar != null) {
            awVar.h(this);
        }
        aw awVar2 = this.d;
        if (awVar2 != null) {
            awVar2.h(this);
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        if (this.s != null) {
            aw awVar = this.c;
            o oVar = this.y;
            int i = 0;
            if (awVar != null) {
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
        StringBuilder sb = new StringBuilder(ue6.M0(2131754891, null));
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
        int M = gl.M(8.0f);
        int i6 = this.e;
        eu euVar = this.a;
        euVar.layout(i5, M, euVar.getMeasuredWidth() + i6, gl.M(8.0f) + euVar.getMeasuredHeight());
    }

    @Override
    public final void onMeasure(int i, int i2) {
        lu luVar;
        int M;
        int i3;
        int i4 = 1;
        this.r = true;
        int size = View.MeasureSpec.getSize(i);
        TL_iv.pageBlockCollage pageblockcollage = this.s;
        if (pageblockcollage != null) {
            int i5 = pageblockcollage.level;
            if (i5 > 0) {
                int M2 = gl.M(18.0f) + gl.M(i5 * 14);
                this.e = M2;
                this.f = M2;
                i3 = zo8.B(18.0f, M2, size);
                M = i3;
            } else {
                this.e = 0;
                this.f = gl.M(18.0f);
                M = size - gl.M(36.0f);
                i3 = size;
            }
            int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i3, 1073741824);
            eu euVar = this.a;
            euVar.measure(makeMeasureSpec, 0);
            int measuredHeight = euVar.getMeasuredHeight();
            int M3 = gl.M(8.0f) + measuredHeight;
            this.h = M3;
            TL_iv.pageBlockCollage pageblockcollage2 = this.s;
            TL_iv.RichText richText = pageblockcollage2.caption.text;
            HashSet hashSet = o.d1;
            Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
            o oVar = this.y;
            luVar = this;
            aw n = o.n(oVar, luVar, null, richText, M, M3, pageblockcollage2, alignment, 0, this.x);
            luVar.c = n;
            if (n != null) {
                int height = luVar.c.d.getHeight() + gl.M(4.0f);
                luVar.n = height;
                measuredHeight = nm9.v(4.0f, height, measuredHeight);
                aw awVar = luVar.c;
                awVar.s = luVar.f;
                awVar.w = luVar.h;
            } else {
                luVar.n = 0;
            }
            TL_iv.pageBlockCollage pageblockcollage3 = luVar.s;
            TL_iv.RichText richText2 = pageblockcollage3.caption.credit;
            if (luVar.x.H) {
                alignment = n5b.a();
            }
            aw n2 = o.n(oVar, luVar, null, richText2, M, 0, pageblockcollage3, alignment, 0, luVar.x);
            luVar.d = n2;
            if (n2 != null) {
                measuredHeight += luVar.d.d.getHeight() + gl.M(4.0f);
                aw awVar2 = luVar.d;
                awVar2.s = luVar.f;
                awVar2.w = luVar.h + luVar.n;
            }
            int M4 = gl.M(16.0f) + measuredHeight;
            TL_iv.pageBlockCollage pageblockcollage4 = luVar.s;
            if (pageblockcollage4.level > 0 && !pageblockcollage4.bottom) {
                i4 = gl.M(8.0f) + M4;
            } else {
                i4 = M4;
            }
        } else {
            luVar = this;
        }
        luVar.setMeasuredDimension(size, i4);
        luVar.r = false;
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        aw awVar = this.c;
        int i = this.f;
        int i2 = this.h;
        o oVar = this.y;
        if (!o.i(oVar, this.x, motionEvent, this, awVar, i, i2)) {
            if (!o.i(oVar, this.x, motionEvent, this, this.d, this.f, this.h + this.n) && !super.onTouchEvent(motionEvent)) {
                return false;
            }
            return true;
        }
        return true;
    }
}
