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
public final class ev extends FrameLayout implements stb {
    public final xu a;
    public final bv b;
    public tw c;
    public tw d;
    public int e;
    public int f;
    public int h;
    public int n;
    public boolean r;
    public TL_iv.pageBlockCollage s;
    public final dv w;
    public final vx x;
    public final o y;

    public ev(o oVar, Activity activity, vx vxVar) {
        super(activity);
        this.y = oVar;
        this.w = new dv(this);
        this.x = vxVar;
        xu xuVar = new xu((byte) 0, activity, this);
        this.a = xuVar;
        xuVar.i(new yu(this));
        zu zuVar = new zu(this);
        zuVar.O = new av(this);
        xuVar.setLayoutManager(zuVar);
        bv bvVar = new bv(this);
        this.b = bvVar;
        xuVar.setAdapter(bvVar);
        addView(xuVar, n0f.c(-2.0f, -1));
        setWillNotDraw(false);
    }

    @Override
    public final void j(ArrayList arrayList) {
        tw twVar = this.c;
        if (twVar != null) {
            arrayList.add(twVar);
        }
        tw twVar2 = this.d;
        if (twVar2 != null) {
            arrayList.add(twVar2);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        tw twVar = this.c;
        if (twVar != null) {
            twVar.k(this);
        }
        tw twVar2 = this.d;
        if (twVar2 != null) {
            twVar2.k(this);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        tw twVar = this.c;
        if (twVar != null) {
            twVar.h(this);
        }
        tw twVar2 = this.d;
        if (twVar2 != null) {
            twVar2.h(this);
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        if (this.s != null) {
            tw twVar = this.c;
            o oVar = this.y;
            int i = 0;
            if (twVar != null) {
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
        StringBuilder sb = new StringBuilder(fg6.M0(2131754891, null));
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
        int M = ul.M(8.0f);
        int i6 = this.e;
        xu xuVar = this.a;
        xuVar.layout(i5, M, xuVar.getMeasuredWidth() + i6, ul.M(8.0f) + xuVar.getMeasuredHeight());
    }

    @Override
    public final void onMeasure(int i, int i2) {
        ev evVar;
        int M;
        int i3;
        int i4 = 1;
        this.r = true;
        int size = View.MeasureSpec.getSize(i);
        TL_iv.pageBlockCollage pageblockcollage = this.s;
        if (pageblockcollage != null) {
            int i5 = pageblockcollage.level;
            if (i5 > 0) {
                int M2 = ul.M(18.0f) + ul.M(i5 * 14);
                this.e = M2;
                this.f = M2;
                i3 = er8.D(18.0f, M2, size);
                M = i3;
            } else {
                this.e = 0;
                this.f = ul.M(18.0f);
                M = size - ul.M(36.0f);
                i3 = size;
            }
            int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i3, 1073741824);
            xu xuVar = this.a;
            xuVar.measure(makeMeasureSpec, 0);
            int measuredHeight = xuVar.getMeasuredHeight();
            int M3 = ul.M(8.0f) + measuredHeight;
            this.h = M3;
            TL_iv.pageBlockCollage pageblockcollage2 = this.s;
            TL_iv.RichText richText = pageblockcollage2.caption.text;
            HashSet hashSet = o.d1;
            Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
            o oVar = this.y;
            evVar = this;
            tw n = o.n(oVar, evVar, null, richText, M, M3, pageblockcollage2, alignment, 0, this.x);
            evVar.c = n;
            if (n != null) {
                int height = evVar.c.d.getHeight() + ul.M(4.0f);
                evVar.n = height;
                measuredHeight = to9.w(4.0f, height, measuredHeight);
                tw twVar = evVar.c;
                twVar.s = evVar.f;
                twVar.w = evVar.h;
            } else {
                evVar.n = 0;
            }
            TL_iv.pageBlockCollage pageblockcollage3 = evVar.s;
            TL_iv.RichText richText2 = pageblockcollage3.caption.credit;
            if (evVar.x.H) {
                alignment = d8b.a();
            }
            tw n2 = o.n(oVar, evVar, null, richText2, M, 0, pageblockcollage3, alignment, 0, evVar.x);
            evVar.d = n2;
            if (n2 != null) {
                measuredHeight += evVar.d.d.getHeight() + ul.M(4.0f);
                tw twVar2 = evVar.d;
                twVar2.s = evVar.f;
                twVar2.w = evVar.h + evVar.n;
            }
            int M4 = ul.M(16.0f) + measuredHeight;
            TL_iv.pageBlockCollage pageblockcollage4 = evVar.s;
            if (pageblockcollage4.level > 0 && !pageblockcollage4.bottom) {
                i4 = ul.M(8.0f) + M4;
            } else {
                i4 = M4;
            }
        } else {
            evVar = this;
        }
        evVar.setMeasuredDimension(size, i4);
        evVar.r = false;
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        tw twVar = this.c;
        int i = this.f;
        int i2 = this.h;
        o oVar = this.y;
        if (!o.i(oVar, this.x, motionEvent, this, twVar, i, i2)) {
            if (!o.i(oVar, this.x, motionEvent, this, this.d, this.f, this.h + this.n) && !super.onTouchEvent(motionEvent)) {
                return false;
            }
            return true;
        }
        return true;
    }
}
