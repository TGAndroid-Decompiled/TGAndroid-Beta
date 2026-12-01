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
public final class ov extends FrameLayout implements frb, xsb {
    public final o E;
    public int a;
    public final k b;
    public final mv c;
    public final nv d;
    public TL_iv.pageBlockSlideshow e;
    public aw f;
    public aw h;
    public final int n;
    public int r;
    public int s;
    public float w;
    public int x;
    public final cx y;

    public ov(o oVar, Activity activity, cx cxVar) {
        super(activity);
        this.E = oVar;
        this.n = gl.M(18.0f);
        this.y = cxVar;
        if (o.D1 == null) {
            Paint paint = new Paint(1);
            o.D1 = paint;
            paint.setColor(-1);
        }
        k kVar = new k(this, activity);
        this.b = kVar;
        kVar.b(new kv(this, (byte) 0));
        mv mvVar = new mv(this);
        this.c = mvVar;
        kVar.setAdapter(mvVar);
        int w0 = etb.w0(null, etb.d6, false);
        this.a = w0;
        gl.x3(kVar, w0);
        addView(kVar);
        nv nvVar = new nv(this, activity);
        this.d = nvVar;
        addView(nvVar);
        setWillNotDraw(false);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(etb.d6));
    }

    @Override
    public final void k(ArrayList arrayList) {
        aw awVar = this.f;
        if (awVar != null) {
            arrayList.add(awVar);
        }
        aw awVar2 = this.h;
        if (awVar2 != null) {
            arrayList.add(awVar2);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        aw awVar = this.f;
        if (awVar != null) {
            awVar.k(this);
        }
        aw awVar2 = this.h;
        if (awVar2 != null) {
            awVar2.k(this);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        aw awVar = this.f;
        if (awVar != null) {
            awVar.h(this);
        }
        aw awVar2 = this.h;
        if (awVar2 != null) {
            awVar2.h(this);
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        if (this.e != null) {
            aw awVar = this.f;
            o oVar = this.E;
            int i = this.n;
            int i2 = 0;
            if (awVar != null) {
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
        StringBuilder sb = new StringBuilder(ue6.M0(2131754851, null));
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
        int M = gl.M(8.0f);
        k kVar = this.b;
        kVar.layout(0, M, kVar.getMeasuredWidth(), kVar.getMeasuredHeight() + gl.M(8.0f));
        int bottom = kVar.getBottom() - gl.M(23.0f);
        nv nvVar = this.d;
        nvVar.layout(0, bottom, nvVar.getMeasuredWidth(), nvVar.getMeasuredHeight() + bottom);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        ov ovVar;
        int i3;
        int size = View.MeasureSpec.getSize(i);
        if (this.e != null) {
            int M = gl.M(310.0f);
            this.b.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(M, 1073741824));
            this.e.items.size();
            this.d.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(gl.M(10.0f), 1073741824));
            int M2 = size - gl.M(36.0f);
            int M3 = gl.M(16.0f) + M;
            this.r = M3;
            TL_iv.pageBlockSlideshow pageblockslideshow = this.e;
            TL_iv.RichText richText = pageblockslideshow.caption.text;
            HashSet hashSet = o.d1;
            Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
            o oVar = this.E;
            ovVar = this;
            aw n = o.n(oVar, ovVar, null, richText, M2, M3, pageblockslideshow, alignment, 0, this.y);
            ovVar.f = n;
            int i4 = ovVar.n;
            if (n != null) {
                int height = ovVar.f.d.getHeight() + gl.M(4.0f);
                ovVar.s = height;
                M = nm9.v(4.0f, height, M);
                aw awVar = ovVar.f;
                awVar.s = i4;
                awVar.w = ovVar.r;
            } else {
                ovVar.s = 0;
            }
            TL_iv.pageBlockSlideshow pageblockslideshow2 = ovVar.e;
            TL_iv.RichText richText2 = pageblockslideshow2.caption.credit;
            if (ovVar.y.H) {
                alignment = n5b.a();
            }
            aw n2 = o.n(oVar, ovVar, null, richText2, M2, 0, pageblockslideshow2, alignment, 0, ovVar.y);
            ovVar.h = n2;
            if (n2 != null) {
                M += ovVar.h.d.getHeight() + gl.M(4.0f);
                aw awVar2 = ovVar.h;
                awVar2.s = i4;
                awVar2.w = ovVar.r + ovVar.s;
            }
            i3 = gl.M(16.0f) + M;
        } else {
            ovVar = this;
            i3 = 1;
        }
        ovVar.setMeasuredDimension(size, i3);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        aw awVar = this.f;
        int i = this.n;
        int i2 = this.r;
        o oVar = this.E;
        if (!o.i(oVar, this.y, motionEvent, this, awVar, i, i2)) {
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
                int w0 = etb.w0(null, etb.d6, false);
                if (w0 != this.a) {
                    this.a = w0;
                    gl.x3(kVar, w0);
                }
            } catch (Exception e) {
                zd4.g(e, true);
            }
        }
    }
}
