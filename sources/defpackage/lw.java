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
public final class lw extends FrameLayout implements l6c {
    public final ew a;
    public final iw b;
    public ay c;
    public ay d;
    public int e;
    public int f;
    public int h;
    public int n;
    public boolean r;
    public TL_iv.pageBlockCollage s;
    public final kw w;
    public final dz x;
    public final o y;

    public lw(o oVar, Activity activity, dz dzVar) {
        super(activity);
        this.y = oVar;
        this.w = new kw(this);
        this.x = dzVar;
        ew ewVar = new ew((byte) 0, activity, this);
        this.a = ewVar;
        ewVar.i(new fw(this));
        gw gwVar = new gw(this);
        gwVar.O = new hw(this);
        ewVar.setLayoutManager(gwVar);
        iw iwVar = new iw(this);
        this.b = iwVar;
        ewVar.setAdapter(iwVar);
        addView(ewVar, mgf.c(-2.0f, -1));
        setWillNotDraw(false);
    }

    @Override
    public final void g(ArrayList arrayList) {
        ay ayVar = this.c;
        if (ayVar != null) {
            arrayList.add(ayVar);
        }
        ay ayVar2 = this.d;
        if (ayVar2 != null) {
            arrayList.add(ayVar2);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ay ayVar = this.c;
        if (ayVar != null) {
            ayVar.k(this);
        }
        ay ayVar2 = this.d;
        if (ayVar2 != null) {
            ayVar2.k(this);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ay ayVar = this.c;
        if (ayVar != null) {
            ayVar.h(this);
        }
        ay ayVar2 = this.d;
        if (ayVar2 != null) {
            ayVar2.h(this);
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        if (this.s != null) {
            ay ayVar = this.c;
            o oVar = this.y;
            int i = 0;
            if (ayVar != null) {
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
        StringBuilder sb = new StringBuilder(xo6.M0(2131754891, null));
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
        int M = cn.M(8.0f);
        int i6 = this.e;
        ew ewVar = this.a;
        ewVar.layout(i5, M, ewVar.getMeasuredWidth() + i6, cn.M(8.0f) + ewVar.getMeasuredHeight());
    }

    @Override
    public final void onMeasure(int i, int i2) {
        lw lwVar;
        int M;
        int i3;
        int i4 = 1;
        this.r = true;
        int size = View.MeasureSpec.getSize(i);
        TL_iv.pageBlockCollage pageblockcollage = this.s;
        if (pageblockcollage != null) {
            int i5 = pageblockcollage.level;
            if (i5 > 0) {
                int M2 = cn.M(18.0f) + cn.M(i5 * 14);
                this.e = M2;
                this.f = M2;
                i3 = j19.C(18.0f, M2, size);
                M = i3;
            } else {
                this.e = 0;
                this.f = cn.M(18.0f);
                M = size - cn.M(36.0f);
                i3 = size;
            }
            int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i3, 1073741824);
            ew ewVar = this.a;
            ewVar.measure(makeMeasureSpec, 0);
            int measuredHeight = ewVar.getMeasuredHeight();
            int M3 = cn.M(8.0f) + measuredHeight;
            this.h = M3;
            TL_iv.pageBlockCollage pageblockcollage2 = this.s;
            TL_iv.RichText richText = pageblockcollage2.caption.text;
            HashSet hashSet = o.g1;
            Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
            o oVar = this.y;
            lwVar = this;
            ay n = o.n(oVar, lwVar, null, richText, M, M3, pageblockcollage2, alignment, 0, this.x);
            lwVar.c = n;
            if (n != null) {
                int height = lwVar.c.d.getHeight() + cn.M(4.0f);
                lwVar.n = height;
                measuredHeight = dg9.w(4.0f, height, measuredHeight);
                ay ayVar = lwVar.c;
                ayVar.s = lwVar.f;
                ayVar.w = lwVar.h;
            } else {
                lwVar.n = 0;
            }
            TL_iv.pageBlockCollage pageblockcollage3 = lwVar.s;
            TL_iv.RichText richText2 = pageblockcollage3.caption.credit;
            if (lwVar.x.K) {
                alignment = ekb.a();
            }
            ay n2 = o.n(oVar, lwVar, null, richText2, M, 0, pageblockcollage3, alignment, 0, lwVar.x);
            lwVar.d = n2;
            if (n2 != null) {
                measuredHeight += lwVar.d.d.getHeight() + cn.M(4.0f);
                ay ayVar2 = lwVar.d;
                ayVar2.s = lwVar.f;
                ayVar2.w = lwVar.h + lwVar.n;
            }
            int M4 = cn.M(16.0f) + measuredHeight;
            TL_iv.pageBlockCollage pageblockcollage4 = lwVar.s;
            if (pageblockcollage4.level > 0 && !pageblockcollage4.bottom) {
                i4 = cn.M(8.0f) + M4;
            } else {
                i4 = M4;
            }
        } else {
            lwVar = this;
        }
        lwVar.setMeasuredDimension(size, i4);
        lwVar.r = false;
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        ay ayVar = this.c;
        int i = this.f;
        int i2 = this.h;
        o oVar = this.y;
        if (!o.i(oVar, this.x, motionEvent, this, ayVar, i, i2)) {
            if (!o.i(oVar, this.x, motionEvent, this, this.d, this.f, this.h + this.n) && !super.onTouchEvent(motionEvent)) {
                return false;
            }
            return true;
        }
        return true;
    }
}
