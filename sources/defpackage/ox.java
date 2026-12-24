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
public final class ox extends FrameLayout implements l6c, e8c {
    public final o H;
    public int a;
    public final k b;
    public final mx c;
    public final nx d;
    public TL_iv.pageBlockSlideshow e;
    public ay f;
    public ay h;
    public final int n;
    public int r;
    public int s;
    public float w;
    public int x;
    public final dz y;

    public ox(o oVar, Activity activity, dz dzVar) {
        super(activity);
        this.H = oVar;
        this.n = cn.M(18.0f);
        this.y = dzVar;
        if (o.G1 == null) {
            Paint paint = new Paint(1);
            o.G1 = paint;
            paint.setColor(-1);
        }
        k kVar = new k(this, activity);
        this.b = kVar;
        kVar.b(new kx(this, (byte) 0));
        mx mxVar = new mx(this);
        this.c = mxVar;
        kVar.setAdapter(mxVar);
        int v0 = l8c.v0(null, l8c.X5, false);
        this.a = v0;
        cn.A3(kVar, v0);
        addView(kVar);
        nx nxVar = new nx(this, activity);
        this.d = nxVar;
        addView(nxVar);
        setWillNotDraw(false);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(l8c.X5));
    }

    @Override
    public final void g(ArrayList arrayList) {
        ay ayVar = this.f;
        if (ayVar != null) {
            arrayList.add(ayVar);
        }
        ay ayVar2 = this.h;
        if (ayVar2 != null) {
            arrayList.add(ayVar2);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ay ayVar = this.f;
        if (ayVar != null) {
            ayVar.k(this);
        }
        ay ayVar2 = this.h;
        if (ayVar2 != null) {
            ayVar2.k(this);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ay ayVar = this.f;
        if (ayVar != null) {
            ayVar.h(this);
        }
        ay ayVar2 = this.h;
        if (ayVar2 != null) {
            ayVar2.h(this);
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        if (this.e != null) {
            ay ayVar = this.f;
            o oVar = this.H;
            int i = this.n;
            int i2 = 0;
            if (ayVar != null) {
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
        StringBuilder sb = new StringBuilder(xo6.M0(2131754851, null));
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
        int M = cn.M(8.0f);
        k kVar = this.b;
        kVar.layout(0, M, kVar.getMeasuredWidth(), kVar.getMeasuredHeight() + cn.M(8.0f));
        int bottom = kVar.getBottom() - cn.M(23.0f);
        nx nxVar = this.d;
        nxVar.layout(0, bottom, nxVar.getMeasuredWidth(), nxVar.getMeasuredHeight() + bottom);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        ox oxVar;
        int i3;
        int size = View.MeasureSpec.getSize(i);
        if (this.e != null) {
            int M = cn.M(310.0f);
            this.b.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(M, 1073741824));
            this.e.items.size();
            this.d.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(cn.M(10.0f), 1073741824));
            int M2 = size - cn.M(36.0f);
            int M3 = cn.M(16.0f) + M;
            this.r = M3;
            TL_iv.pageBlockSlideshow pageblockslideshow = this.e;
            TL_iv.RichText richText = pageblockslideshow.caption.text;
            HashSet hashSet = o.g1;
            Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
            o oVar = this.H;
            oxVar = this;
            ay n = o.n(oVar, oxVar, null, richText, M2, M3, pageblockslideshow, alignment, 0, this.y);
            oxVar.f = n;
            int i4 = oxVar.n;
            if (n != null) {
                int height = oxVar.f.d.getHeight() + cn.M(4.0f);
                oxVar.s = height;
                M = dg9.w(4.0f, height, M);
                ay ayVar = oxVar.f;
                ayVar.s = i4;
                ayVar.w = oxVar.r;
            } else {
                oxVar.s = 0;
            }
            TL_iv.pageBlockSlideshow pageblockslideshow2 = oxVar.e;
            TL_iv.RichText richText2 = pageblockslideshow2.caption.credit;
            if (oxVar.y.K) {
                alignment = ekb.a();
            }
            ay n2 = o.n(oVar, oxVar, null, richText2, M2, 0, pageblockslideshow2, alignment, 0, oxVar.y);
            oxVar.h = n2;
            if (n2 != null) {
                M += oxVar.h.d.getHeight() + cn.M(4.0f);
                ay ayVar2 = oxVar.h;
                ayVar2.s = i4;
                ayVar2.w = oxVar.r + oxVar.s;
            }
            i3 = cn.M(16.0f) + M;
        } else {
            oxVar = this;
            i3 = 1;
        }
        oxVar.setMeasuredDimension(size, i3);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        ay ayVar = this.f;
        int i = this.n;
        int i2 = this.r;
        o oVar = this.H;
        if (!o.i(oVar, this.y, motionEvent, this, ayVar, i, i2)) {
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
                int v0 = l8c.v0(null, l8c.X5, false);
                if (v0 != this.a) {
                    this.a = v0;
                    cn.A3(kVar, v0);
                }
            } catch (Exception e) {
                tk4.g(e, true);
            }
        }
    }
}
