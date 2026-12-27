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
public final class mx extends FrameLayout implements ppd, hrd {
    public final o H;
    public int a;
    public final k b;
    public final kx c;
    public final lx d;
    public TL_iv.pageBlockSlideshow e;
    public yx f;
    public yx h;
    public final int n;
    public int r;
    public int s;
    public float w;
    public int x;
    public final bz y;

    public mx(o oVar, Activity activity, bz bzVar) {
        super(activity);
        this.H = oVar;
        this.n = an.M(18.0f);
        this.y = bzVar;
        if (o.G1 == null) {
            Paint paint = new Paint(1);
            o.G1 = paint;
            paint.setColor(-1);
        }
        k kVar = new k(this, activity);
        this.b = kVar;
        kVar.b(new ix(this, (byte) 0));
        kx kxVar = new kx(this);
        this.c = kxVar;
        kVar.setAdapter(kxVar);
        int v0 = ord.v0(null, ord.X5, false);
        this.a = v0;
        an.B3(kVar, v0);
        addView(kVar);
        lx lxVar = new lx(this, activity);
        this.d = lxVar;
        addView(lxVar);
        setWillNotDraw(false);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(ord.X5));
    }

    @Override
    public final void g(ArrayList arrayList) {
        yx yxVar = this.f;
        if (yxVar != null) {
            arrayList.add(yxVar);
        }
        yx yxVar2 = this.h;
        if (yxVar2 != null) {
            arrayList.add(yxVar2);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        yx yxVar = this.f;
        if (yxVar != null) {
            yxVar.k(this);
        }
        yx yxVar2 = this.h;
        if (yxVar2 != null) {
            yxVar2.k(this);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        yx yxVar = this.f;
        if (yxVar != null) {
            yxVar.h(this);
        }
        yx yxVar2 = this.h;
        if (yxVar2 != null) {
            yxVar2.h(this);
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        if (this.e != null) {
            yx yxVar = this.f;
            o oVar = this.H;
            int i = this.n;
            int i2 = 0;
            if (yxVar != null) {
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
        StringBuilder sb = new StringBuilder(qo6.M0(2131754851, null));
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
        int M = an.M(8.0f);
        k kVar = this.b;
        kVar.layout(0, M, kVar.getMeasuredWidth(), kVar.getMeasuredHeight() + an.M(8.0f));
        int bottom = kVar.getBottom() - an.M(23.0f);
        lx lxVar = this.d;
        lxVar.layout(0, bottom, lxVar.getMeasuredWidth(), lxVar.getMeasuredHeight() + bottom);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        mx mxVar;
        int i3;
        int size = View.MeasureSpec.getSize(i);
        if (this.e != null) {
            int M = an.M(310.0f);
            this.b.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(M, 1073741824));
            this.e.items.size();
            this.d.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(an.M(10.0f), 1073741824));
            int M2 = size - an.M(36.0f);
            int M3 = an.M(16.0f) + M;
            this.r = M3;
            TL_iv.pageBlockSlideshow pageblockslideshow = this.e;
            TL_iv.RichText richText = pageblockslideshow.caption.text;
            HashSet hashSet = o.g1;
            Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
            o oVar = this.H;
            mxVar = this;
            yx n = o.n(oVar, mxVar, null, richText, M2, M3, pageblockslideshow, alignment, 0, this.y);
            mxVar.f = n;
            int i4 = mxVar.n;
            if (n != null) {
                int height = mxVar.f.d.getHeight() + an.M(4.0f);
                mxVar.s = height;
                M = de9.v(4.0f, height, M);
                yx yxVar = mxVar.f;
                yxVar.s = i4;
                yxVar.w = mxVar.r;
            } else {
                mxVar.s = 0;
            }
            TL_iv.pageBlockSlideshow pageblockslideshow2 = mxVar.e;
            TL_iv.RichText richText2 = pageblockslideshow2.caption.credit;
            if (mxVar.y.K) {
                alignment = xjb.a();
            }
            yx n2 = o.n(oVar, mxVar, null, richText2, M2, 0, pageblockslideshow2, alignment, 0, mxVar.y);
            mxVar.h = n2;
            if (n2 != null) {
                M += mxVar.h.d.getHeight() + an.M(4.0f);
                yx yxVar2 = mxVar.h;
                yxVar2.s = i4;
                yxVar2.w = mxVar.r + mxVar.s;
            }
            i3 = an.M(16.0f) + M;
        } else {
            mxVar = this;
            i3 = 1;
        }
        mxVar.setMeasuredDimension(size, i3);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        yx yxVar = this.f;
        int i = this.n;
        int i2 = this.r;
        o oVar = this.H;
        if (!o.i(oVar, this.y, motionEvent, this, yxVar, i, i2)) {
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
                int v0 = ord.v0(null, ord.X5, false);
                if (v0 != this.a) {
                    this.a = v0;
                    an.B3(kVar, v0);
                }
            } catch (Exception e) {
                mk4.g(e, true);
            }
        }
    }
}
