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
public final class iv extends FrameLayout implements kub {
    public final bv a;
    public final fv b;
    public xw c;
    public xw d;
    public int e;
    public int f;
    public int h;
    public int n;
    public boolean r;
    public TL_iv.pageBlockCollage s;
    public final hv w;
    public final zx x;
    public final o y;

    public iv(o oVar, Activity activity, zx zxVar) {
        super(activity);
        this.y = oVar;
        this.w = new hv(this);
        this.x = zxVar;
        bv bvVar = new bv((byte) 0, activity, this);
        this.a = bvVar;
        bvVar.i(new cv(this));
        dv dvVar = new dv(this);
        dvVar.O = new ev(this);
        bvVar.setLayoutManager(dvVar);
        fv fvVar = new fv(this);
        this.b = fvVar;
        bvVar.setAdapter(fvVar);
        addView(bvVar, b1f.c(-2.0f, -1));
        setWillNotDraw(false);
    }

    @Override
    public final void j(ArrayList arrayList) {
        xw xwVar = this.c;
        if (xwVar != null) {
            arrayList.add(xwVar);
        }
        xw xwVar2 = this.d;
        if (xwVar2 != null) {
            arrayList.add(xwVar2);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        xw xwVar = this.c;
        if (xwVar != null) {
            xwVar.k(this);
        }
        xw xwVar2 = this.d;
        if (xwVar2 != null) {
            xwVar2.k(this);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        xw xwVar = this.c;
        if (xwVar != null) {
            xwVar.h(this);
        }
        xw xwVar2 = this.d;
        if (xwVar2 != null) {
            xwVar2.h(this);
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        if (this.s != null) {
            xw xwVar = this.c;
            o oVar = this.y;
            int i = 0;
            if (xwVar != null) {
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
        StringBuilder sb = new StringBuilder(jh6.M0(2131754891, null));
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
        int M = am.M(8.0f);
        int i6 = this.e;
        bv bvVar = this.a;
        bvVar.layout(i5, M, bvVar.getMeasuredWidth() + i6, am.M(8.0f) + bvVar.getMeasuredHeight());
    }

    @Override
    public final void onMeasure(int i, int i2) {
        iv ivVar;
        int M;
        int i3;
        int i4 = 1;
        this.r = true;
        int size = View.MeasureSpec.getSize(i);
        TL_iv.pageBlockCollage pageblockcollage = this.s;
        if (pageblockcollage != null) {
            int i5 = pageblockcollage.level;
            if (i5 > 0) {
                int M2 = am.M(18.0f) + am.M(i5 * 14);
                this.e = M2;
                this.f = M2;
                i3 = zr8.D(18.0f, M2, size);
                M = i3;
            } else {
                this.e = 0;
                this.f = am.M(18.0f);
                M = size - am.M(36.0f);
                i3 = size;
            }
            int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i3, 1073741824);
            bv bvVar = this.a;
            bvVar.measure(makeMeasureSpec, 0);
            int measuredHeight = bvVar.getMeasuredHeight();
            int M3 = am.M(8.0f) + measuredHeight;
            this.h = M3;
            TL_iv.pageBlockCollage pageblockcollage2 = this.s;
            TL_iv.RichText richText = pageblockcollage2.caption.text;
            HashSet hashSet = o.d1;
            Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
            o oVar = this.y;
            ivVar = this;
            xw n = o.n(oVar, ivVar, null, richText, M, M3, pageblockcollage2, alignment, 0, this.x);
            ivVar.c = n;
            if (n != null) {
                int height = ivVar.c.d.getHeight() + am.M(4.0f);
                ivVar.n = height;
                measuredHeight = gp9.w(4.0f, height, measuredHeight);
                xw xwVar = ivVar.c;
                xwVar.s = ivVar.f;
                xwVar.w = ivVar.h;
            } else {
                ivVar.n = 0;
            }
            TL_iv.pageBlockCollage pageblockcollage3 = ivVar.s;
            TL_iv.RichText richText2 = pageblockcollage3.caption.credit;
            if (ivVar.x.H) {
                alignment = u8b.a();
            }
            xw n2 = o.n(oVar, ivVar, null, richText2, M, 0, pageblockcollage3, alignment, 0, ivVar.x);
            ivVar.d = n2;
            if (n2 != null) {
                measuredHeight += ivVar.d.d.getHeight() + am.M(4.0f);
                xw xwVar2 = ivVar.d;
                xwVar2.s = ivVar.f;
                xwVar2.w = ivVar.h + ivVar.n;
            }
            int M4 = am.M(16.0f) + measuredHeight;
            TL_iv.pageBlockCollage pageblockcollage4 = ivVar.s;
            if (pageblockcollage4.level > 0 && !pageblockcollage4.bottom) {
                i4 = am.M(8.0f) + M4;
            } else {
                i4 = M4;
            }
        } else {
            ivVar = this;
        }
        ivVar.setMeasuredDimension(size, i4);
        ivVar.r = false;
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        xw xwVar = this.c;
        int i = this.f;
        int i2 = this.h;
        o oVar = this.y;
        if (!o.i(oVar, this.x, motionEvent, this, xwVar, i, i2)) {
            if (!o.i(oVar, this.x, motionEvent, this, this.d, this.f, this.h + this.n) && !super.onTouchEvent(motionEvent)) {
                return false;
            }
            return true;
        }
        return true;
    }
}
