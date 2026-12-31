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
import org.telegram.ui.l;
public final class uv extends FrameLayout implements zse {
    public final pv a;
    public final xs b;
    public gx c;
    public gx d;
    public int e;
    public int f;
    public int h;
    public int n;
    public boolean r;
    public jkc s;
    public final tv w;
    public final iy x;
    public final l y;

    public uv(l lVar, Activity activity, iy iyVar) {
        super(activity);
        this.y = lVar;
        this.w = new tv(this);
        this.x = iyVar;
        pv pvVar = new pv((byte) 0, activity, this);
        this.a = pvVar;
        pvVar.i(new ys(this, (byte) 1));
        qv qvVar = new qv(this, (byte) 0);
        qvVar.O = new rv(this, (byte) 0);
        pvVar.setLayoutManager(qvVar);
        xs xsVar = new xs(this, (byte) 1);
        this.b = xsVar;
        pvVar.setAdapter(xsVar);
        addView(pvVar, g2i.c(-2.0f, -1));
        setWillNotDraw(false);
    }

    @Override
    public final void f(ArrayList arrayList) {
        gx gxVar = this.c;
        if (gxVar != null) {
            arrayList.add(gxVar);
        }
        gx gxVar2 = this.d;
        if (gxVar2 != null) {
            arrayList.add(gxVar2);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        gx gxVar = this.c;
        if (gxVar != null) {
            gxVar.k(this);
        }
        gx gxVar2 = this.d;
        if (gxVar2 != null) {
            gxVar2.k(this);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        gx gxVar = this.c;
        if (gxVar != null) {
            gxVar.h(this);
        }
        gx gxVar2 = this.d;
        if (gxVar2 != null) {
            gxVar2.h(this);
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        if (this.s != null) {
            gx gxVar = this.c;
            l lVar = this.y;
            int i = 0;
            if (gxVar != null) {
                canvas.save();
                canvas.translate(this.f, this.h);
                l.s(lVar, canvas, this, 0);
                this.c.d(canvas, this);
                canvas.restore();
                i = 1;
            }
            if (this.d != null) {
                canvas.save();
                canvas.translate(this.f, this.h + this.n);
                l.s(lVar, canvas, this, i);
                this.d.d(canvas, this);
                canvas.restore();
            }
        }
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setEnabled(true);
        StringBuilder sb = new StringBuilder(rf6.M0(2131754891, null));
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
        int M = pm.M(8.0f);
        int i6 = this.e;
        pv pvVar = this.a;
        pvVar.layout(i5, M, pvVar.getMeasuredWidth() + i6, pm.M(8.0f) + pvVar.getMeasuredHeight());
    }

    @Override
    public final void onMeasure(int i, int i2) {
        uv uvVar;
        int M;
        int i3;
        int i4 = 1;
        this.r = true;
        int size = View.MeasureSpec.getSize(i);
        jkc jkcVar = this.s;
        if (jkcVar != null) {
            int i5 = jkcVar.level;
            if (i5 > 0) {
                int M2 = pm.M(18.0f) + pm.M(i5 * 14);
                this.e = M2;
                this.f = M2;
                i3 = qp8.C(18.0f, M2, size);
                M = i3;
            } else {
                this.e = 0;
                this.f = pm.M(18.0f);
                M = size - pm.M(36.0f);
                i3 = size;
            }
            int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i3, 1073741824);
            pv pvVar = this.a;
            pvVar.measure(makeMeasureSpec, 0);
            int measuredHeight = pvVar.getMeasuredHeight();
            int M3 = pm.M(8.0f) + measuredHeight;
            this.h = M3;
            jkc jkcVar2 = this.s;
            urc urcVar = jkcVar2.caption.text;
            HashSet hashSet = l.g1;
            Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
            l lVar = this.y;
            uvVar = this;
            gx n = l.n(lVar, uvVar, null, urcVar, M, M3, jkcVar2, alignment, 0, this.x);
            uvVar.c = n;
            if (n != null) {
                int height = uvVar.c.d.getHeight() + pm.M(4.0f);
                uvVar.n = height;
                measuredHeight = dd8.v(4.0f, height, measuredHeight);
                gx gxVar = uvVar.c;
                gxVar.s = uvVar.f;
                gxVar.w = uvVar.h;
            } else {
                uvVar.n = 0;
            }
            jkc jkcVar3 = uvVar.s;
            urc urcVar2 = jkcVar3.caption.credit;
            if (uvVar.x.K) {
                alignment = o3b.a();
            }
            gx n2 = l.n(lVar, uvVar, null, urcVar2, M, 0, jkcVar3, alignment, 0, uvVar.x);
            uvVar.d = n2;
            if (n2 != null) {
                measuredHeight += uvVar.d.d.getHeight() + pm.M(4.0f);
                gx gxVar2 = uvVar.d;
                gxVar2.s = uvVar.f;
                gxVar2.w = uvVar.h + uvVar.n;
            }
            int M4 = pm.M(16.0f) + measuredHeight;
            jkc jkcVar4 = uvVar.s;
            if (jkcVar4.level > 0 && !jkcVar4.bottom) {
                i4 = pm.M(8.0f) + M4;
            } else {
                i4 = M4;
            }
        } else {
            uvVar = this;
        }
        uvVar.setMeasuredDimension(size, i4);
        uvVar.r = false;
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        gx gxVar = this.c;
        int i = this.f;
        int i2 = this.h;
        l lVar = this.y;
        if (!l.i(lVar, this.x, motionEvent, this, gxVar, i, i2)) {
            if (!l.i(lVar, this.x, motionEvent, this, this.d, this.f, this.h + this.n) && !super.onTouchEvent(motionEvent)) {
                return false;
            }
            return true;
        }
        return true;
    }
}
