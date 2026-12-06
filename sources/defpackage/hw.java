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
public final class hw extends FrameLayout implements stb, kvb {
    public final o E;
    public int a;
    public final k b;
    public final fw c;
    public final gw d;
    public TL_iv.pageBlockSlideshow e;
    public tw f;
    public tw h;
    public final int n;
    public int r;
    public int s;
    public float w;
    public int x;
    public final vx y;

    public hw(o oVar, Activity activity, vx vxVar) {
        super(activity);
        this.E = oVar;
        this.n = ul.M(18.0f);
        this.y = vxVar;
        if (o.D1 == null) {
            Paint paint = new Paint(1);
            o.D1 = paint;
            paint.setColor(-1);
        }
        k kVar = new k(this, activity);
        this.b = kVar;
        kVar.b(new dw(this, (byte) 0));
        fw fwVar = new fw(this);
        this.c = fwVar;
        kVar.setAdapter(fwVar);
        int x0 = svb.x0(null, svb.d6, false);
        this.a = x0;
        ul.y3(kVar, x0);
        addView(kVar);
        gw gwVar = new gw(this, activity);
        this.d = gwVar;
        addView(gwVar);
        setWillNotDraw(false);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(svb.d6));
    }

    @Override
    public final void j(ArrayList arrayList) {
        tw twVar = this.f;
        if (twVar != null) {
            arrayList.add(twVar);
        }
        tw twVar2 = this.h;
        if (twVar2 != null) {
            arrayList.add(twVar2);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        tw twVar = this.f;
        if (twVar != null) {
            twVar.k(this);
        }
        tw twVar2 = this.h;
        if (twVar2 != null) {
            twVar2.k(this);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        tw twVar = this.f;
        if (twVar != null) {
            twVar.h(this);
        }
        tw twVar2 = this.h;
        if (twVar2 != null) {
            twVar2.h(this);
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        if (this.e != null) {
            tw twVar = this.f;
            o oVar = this.E;
            int i = this.n;
            int i2 = 0;
            if (twVar != null) {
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
        StringBuilder sb = new StringBuilder(fg6.M0(2131754851, null));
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
        int M = ul.M(8.0f);
        k kVar = this.b;
        kVar.layout(0, M, kVar.getMeasuredWidth(), kVar.getMeasuredHeight() + ul.M(8.0f));
        int bottom = kVar.getBottom() - ul.M(23.0f);
        gw gwVar = this.d;
        gwVar.layout(0, bottom, gwVar.getMeasuredWidth(), gwVar.getMeasuredHeight() + bottom);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        hw hwVar;
        int i3;
        int size = View.MeasureSpec.getSize(i);
        if (this.e != null) {
            int M = ul.M(310.0f);
            this.b.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(M, 1073741824));
            this.e.items.size();
            this.d.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(ul.M(10.0f), 1073741824));
            int M2 = size - ul.M(36.0f);
            int M3 = ul.M(16.0f) + M;
            this.r = M3;
            TL_iv.pageBlockSlideshow pageblockslideshow = this.e;
            TL_iv.RichText richText = pageblockslideshow.caption.text;
            HashSet hashSet = o.d1;
            Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
            o oVar = this.E;
            hwVar = this;
            tw n = o.n(oVar, hwVar, null, richText, M2, M3, pageblockslideshow, alignment, 0, this.y);
            hwVar.f = n;
            int i4 = hwVar.n;
            if (n != null) {
                int height = hwVar.f.d.getHeight() + ul.M(4.0f);
                hwVar.s = height;
                M = to9.w(4.0f, height, M);
                tw twVar = hwVar.f;
                twVar.s = i4;
                twVar.w = hwVar.r;
            } else {
                hwVar.s = 0;
            }
            TL_iv.pageBlockSlideshow pageblockslideshow2 = hwVar.e;
            TL_iv.RichText richText2 = pageblockslideshow2.caption.credit;
            if (hwVar.y.H) {
                alignment = d8b.a();
            }
            tw n2 = o.n(oVar, hwVar, null, richText2, M2, 0, pageblockslideshow2, alignment, 0, hwVar.y);
            hwVar.h = n2;
            if (n2 != null) {
                M += hwVar.h.d.getHeight() + ul.M(4.0f);
                tw twVar2 = hwVar.h;
                twVar2.s = i4;
                twVar2.w = hwVar.r + hwVar.s;
            }
            i3 = ul.M(16.0f) + M;
        } else {
            hwVar = this;
            i3 = 1;
        }
        hwVar.setMeasuredDimension(size, i3);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        tw twVar = this.f;
        int i = this.n;
        int i2 = this.r;
        o oVar = this.E;
        if (!o.i(oVar, this.y, motionEvent, this, twVar, i, i2)) {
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
                int x0 = svb.x0(null, svb.d6, false);
                if (x0 != this.a) {
                    this.a = x0;
                    ul.y3(kVar, x0);
                }
            } catch (Exception e) {
                if4.g(e, true);
            }
        }
    }
}
