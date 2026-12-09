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
public final class jv extends FrameLayout implements oub {
    public final cv a;
    public final gv b;
    public yw c;
    public yw d;
    public int e;
    public int f;
    public int h;
    public int n;
    public boolean r;
    public TL_iv.pageBlockCollage s;
    public final iv w;
    public final ay x;
    public final o y;

    public jv(o oVar, Activity activity, ay ayVar) {
        super(activity);
        this.y = oVar;
        this.w = new iv(this);
        this.x = ayVar;
        cv cvVar = new cv((byte) 0, activity, this);
        this.a = cvVar;
        cvVar.i(new dv(this));
        ev evVar = new ev(this);
        evVar.O = new fv(this);
        cvVar.setLayoutManager(evVar);
        gv gvVar = new gv(this);
        this.b = gvVar;
        cvVar.setAdapter(gvVar);
        addView(cvVar, k1f.c(-2.0f, -1));
        setWillNotDraw(false);
    }

    @Override
    public final void j(ArrayList arrayList) {
        yw ywVar = this.c;
        if (ywVar != null) {
            arrayList.add(ywVar);
        }
        yw ywVar2 = this.d;
        if (ywVar2 != null) {
            arrayList.add(ywVar2);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        yw ywVar = this.c;
        if (ywVar != null) {
            ywVar.k(this);
        }
        yw ywVar2 = this.d;
        if (ywVar2 != null) {
            ywVar2.k(this);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        yw ywVar = this.c;
        if (ywVar != null) {
            ywVar.h(this);
        }
        yw ywVar2 = this.d;
        if (ywVar2 != null) {
            ywVar2.h(this);
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        if (this.s != null) {
            yw ywVar = this.c;
            o oVar = this.y;
            int i = 0;
            if (ywVar != null) {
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
        StringBuilder sb = new StringBuilder(kh6.M0(2131754891, null));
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
        int M = bm.M(8.0f);
        int i6 = this.e;
        cv cvVar = this.a;
        cvVar.layout(i5, M, cvVar.getMeasuredWidth() + i6, bm.M(8.0f) + cvVar.getMeasuredHeight());
    }

    @Override
    public final void onMeasure(int i, int i2) {
        jv jvVar;
        int M;
        int i3;
        int i4 = 1;
        this.r = true;
        int size = View.MeasureSpec.getSize(i);
        TL_iv.pageBlockCollage pageblockcollage = this.s;
        if (pageblockcollage != null) {
            int i5 = pageblockcollage.level;
            if (i5 > 0) {
                int M2 = bm.M(18.0f) + bm.M(i5 * 14);
                this.e = M2;
                this.f = M2;
                i3 = js8.D(18.0f, M2, size);
                M = i3;
            } else {
                this.e = 0;
                this.f = bm.M(18.0f);
                M = size - bm.M(36.0f);
                i3 = size;
            }
            int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i3, 1073741824);
            cv cvVar = this.a;
            cvVar.measure(makeMeasureSpec, 0);
            int measuredHeight = cvVar.getMeasuredHeight();
            int M3 = bm.M(8.0f) + measuredHeight;
            this.h = M3;
            TL_iv.pageBlockCollage pageblockcollage2 = this.s;
            TL_iv.RichText richText = pageblockcollage2.caption.text;
            HashSet hashSet = o.d1;
            Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
            o oVar = this.y;
            jvVar = this;
            yw n = o.n(oVar, jvVar, null, richText, M, M3, pageblockcollage2, alignment, 0, this.x);
            jvVar.c = n;
            if (n != null) {
                int height = jvVar.c.d.getHeight() + bm.M(4.0f);
                jvVar.n = height;
                measuredHeight = op9.w(4.0f, height, measuredHeight);
                yw ywVar = jvVar.c;
                ywVar.s = jvVar.f;
                ywVar.w = jvVar.h;
            } else {
                jvVar.n = 0;
            }
            TL_iv.pageBlockCollage pageblockcollage3 = jvVar.s;
            TL_iv.RichText richText2 = pageblockcollage3.caption.credit;
            if (jvVar.x.H) {
                alignment = z8b.a();
            }
            yw n2 = o.n(oVar, jvVar, null, richText2, M, 0, pageblockcollage3, alignment, 0, jvVar.x);
            jvVar.d = n2;
            if (n2 != null) {
                measuredHeight += jvVar.d.d.getHeight() + bm.M(4.0f);
                yw ywVar2 = jvVar.d;
                ywVar2.s = jvVar.f;
                ywVar2.w = jvVar.h + jvVar.n;
            }
            int M4 = bm.M(16.0f) + measuredHeight;
            TL_iv.pageBlockCollage pageblockcollage4 = jvVar.s;
            if (pageblockcollage4.level > 0 && !pageblockcollage4.bottom) {
                i4 = bm.M(8.0f) + M4;
            } else {
                i4 = M4;
            }
        } else {
            jvVar = this;
        }
        jvVar.setMeasuredDimension(size, i4);
        jvVar.r = false;
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        yw ywVar = this.c;
        int i = this.f;
        int i2 = this.h;
        o oVar = this.y;
        if (!o.i(oVar, this.x, motionEvent, this, ywVar, i, i2)) {
            if (!o.i(oVar, this.x, motionEvent, this, this.d, this.f, this.h + this.n) && !super.onTouchEvent(motionEvent)) {
                return false;
            }
            return true;
        }
        return true;
    }
}
