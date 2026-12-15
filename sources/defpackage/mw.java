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
public final class mw extends FrameLayout implements gwb, xxb {
    public final o E;
    public int a;
    public final k b;
    public final kw c;
    public final lw d;
    public TL_iv.pageBlockSlideshow e;
    public yw f;
    public yw h;
    public final int n;
    public int r;
    public int s;
    public float w;
    public int x;
    public final ay y;

    public mw(o oVar, Activity activity, ay ayVar) {
        super(activity);
        this.E = oVar;
        this.n = bm.M(18.0f);
        this.y = ayVar;
        if (o.D1 == null) {
            Paint paint = new Paint(1);
            o.D1 = paint;
            paint.setColor(-1);
        }
        k kVar = new k(this, activity);
        this.b = kVar;
        kVar.b(new iw(this, (byte) 0));
        kw kwVar = new kw(this);
        this.c = kwVar;
        kVar.setAdapter(kwVar);
        int v0 = eyb.v0(null, eyb.X5, false);
        this.a = v0;
        bm.z3(kVar, v0);
        addView(kVar);
        lw lwVar = new lw(this, activity);
        this.d = lwVar;
        addView(lwVar);
        setWillNotDraw(false);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(eyb.X5));
    }

    @Override
    public final void j(ArrayList arrayList) {
        yw ywVar = this.f;
        if (ywVar != null) {
            arrayList.add(ywVar);
        }
        yw ywVar2 = this.h;
        if (ywVar2 != null) {
            arrayList.add(ywVar2);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        yw ywVar = this.f;
        if (ywVar != null) {
            ywVar.k(this);
        }
        yw ywVar2 = this.h;
        if (ywVar2 != null) {
            ywVar2.k(this);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        yw ywVar = this.f;
        if (ywVar != null) {
            ywVar.h(this);
        }
        yw ywVar2 = this.h;
        if (ywVar2 != null) {
            ywVar2.h(this);
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        if (this.e != null) {
            yw ywVar = this.f;
            o oVar = this.E;
            int i = this.n;
            int i2 = 0;
            if (ywVar != null) {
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
        StringBuilder sb = new StringBuilder(ii6.M0(2131754851, null));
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
        int M = bm.M(8.0f);
        k kVar = this.b;
        kVar.layout(0, M, kVar.getMeasuredWidth(), kVar.getMeasuredHeight() + bm.M(8.0f));
        int bottom = kVar.getBottom() - bm.M(23.0f);
        lw lwVar = this.d;
        lwVar.layout(0, bottom, lwVar.getMeasuredWidth(), lwVar.getMeasuredHeight() + bottom);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        mw mwVar;
        int i3;
        int size = View.MeasureSpec.getSize(i);
        if (this.e != null) {
            int M = bm.M(310.0f);
            this.b.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(M, 1073741824));
            this.e.items.size();
            this.d.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(bm.M(10.0f), 1073741824));
            int M2 = size - bm.M(36.0f);
            int M3 = bm.M(16.0f) + M;
            this.r = M3;
            TL_iv.pageBlockSlideshow pageblockslideshow = this.e;
            TL_iv.RichText richText = pageblockslideshow.caption.text;
            HashSet hashSet = o.d1;
            Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
            o oVar = this.E;
            mwVar = this;
            yw n = o.n(oVar, mwVar, null, richText, M2, M3, pageblockslideshow, alignment, 0, this.y);
            mwVar.f = n;
            int i4 = mwVar.n;
            if (n != null) {
                int height = mwVar.f.d.getHeight() + bm.M(4.0f);
                mwVar.s = height;
                M = qs9.v(4.0f, height, M);
                yw ywVar = mwVar.f;
                ywVar.s = i4;
                ywVar.w = mwVar.r;
            } else {
                mwVar.s = 0;
            }
            TL_iv.pageBlockSlideshow pageblockslideshow2 = mwVar.e;
            TL_iv.RichText richText2 = pageblockslideshow2.caption.credit;
            if (mwVar.y.H) {
                alignment = lab.a();
            }
            yw n2 = o.n(oVar, mwVar, null, richText2, M2, 0, pageblockslideshow2, alignment, 0, mwVar.y);
            mwVar.h = n2;
            if (n2 != null) {
                M += mwVar.h.d.getHeight() + bm.M(4.0f);
                yw ywVar2 = mwVar.h;
                ywVar2.s = i4;
                ywVar2.w = mwVar.r + mwVar.s;
            }
            i3 = bm.M(16.0f) + M;
        } else {
            mwVar = this;
            i3 = 1;
        }
        mwVar.setMeasuredDimension(size, i3);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        yw ywVar = this.f;
        int i = this.n;
        int i2 = this.r;
        o oVar = this.E;
        if (!o.i(oVar, this.y, motionEvent, this, ywVar, i, i2)) {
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
                int v0 = eyb.v0(null, eyb.X5, false);
                if (v0 != this.a) {
                    this.a = v0;
                    bm.z3(kVar, v0);
                }
            } catch (Exception e) {
                cg4.g(e, true);
            }
        }
    }
}
