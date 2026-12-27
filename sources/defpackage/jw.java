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
public final class jw extends FrameLayout implements ppd {
    public final cw a;
    public final gw b;
    public yx c;
    public yx d;
    public int e;
    public int f;
    public int h;
    public int n;
    public boolean r;
    public TL_iv.pageBlockCollage s;
    public final iw w;
    public final bz x;
    public final o y;

    public jw(o oVar, Activity activity, bz bzVar) {
        super(activity);
        this.y = oVar;
        this.w = new iw(this);
        this.x = bzVar;
        cw cwVar = new cw((byte) 0, activity, this);
        this.a = cwVar;
        cwVar.i(new dw(this));
        ew ewVar = new ew(this);
        ewVar.O = new fw(this);
        cwVar.setLayoutManager(ewVar);
        gw gwVar = new gw(this);
        this.b = gwVar;
        cwVar.setAdapter(gwVar);
        addView(cwVar, tzg.c(-2.0f, -1));
        setWillNotDraw(false);
    }

    @Override
    public final void g(ArrayList arrayList) {
        yx yxVar = this.c;
        if (yxVar != null) {
            arrayList.add(yxVar);
        }
        yx yxVar2 = this.d;
        if (yxVar2 != null) {
            arrayList.add(yxVar2);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        yx yxVar = this.c;
        if (yxVar != null) {
            yxVar.k(this);
        }
        yx yxVar2 = this.d;
        if (yxVar2 != null) {
            yxVar2.k(this);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        yx yxVar = this.c;
        if (yxVar != null) {
            yxVar.h(this);
        }
        yx yxVar2 = this.d;
        if (yxVar2 != null) {
            yxVar2.h(this);
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        if (this.s != null) {
            yx yxVar = this.c;
            o oVar = this.y;
            int i = 0;
            if (yxVar != null) {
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
        StringBuilder sb = new StringBuilder(qo6.M0(2131754891, null));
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
        int M = an.M(8.0f);
        int i6 = this.e;
        cw cwVar = this.a;
        cwVar.layout(i5, M, cwVar.getMeasuredWidth() + i6, an.M(8.0f) + cwVar.getMeasuredHeight());
    }

    @Override
    public final void onMeasure(int i, int i2) {
        jw jwVar;
        int M;
        int i3;
        int i4 = 1;
        this.r = true;
        int size = View.MeasureSpec.getSize(i);
        TL_iv.pageBlockCollage pageblockcollage = this.s;
        if (pageblockcollage != null) {
            int i5 = pageblockcollage.level;
            if (i5 > 0) {
                int M2 = an.M(18.0f) + an.M(i5 * 14);
                this.e = M2;
                this.f = M2;
                i3 = g19.C(18.0f, M2, size);
                M = i3;
            } else {
                this.e = 0;
                this.f = an.M(18.0f);
                M = size - an.M(36.0f);
                i3 = size;
            }
            int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i3, 1073741824);
            cw cwVar = this.a;
            cwVar.measure(makeMeasureSpec, 0);
            int measuredHeight = cwVar.getMeasuredHeight();
            int M3 = an.M(8.0f) + measuredHeight;
            this.h = M3;
            TL_iv.pageBlockCollage pageblockcollage2 = this.s;
            TL_iv.RichText richText = pageblockcollage2.caption.text;
            HashSet hashSet = o.g1;
            Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
            o oVar = this.y;
            jwVar = this;
            yx n = o.n(oVar, jwVar, null, richText, M, M3, pageblockcollage2, alignment, 0, this.x);
            jwVar.c = n;
            if (n != null) {
                int height = jwVar.c.d.getHeight() + an.M(4.0f);
                jwVar.n = height;
                measuredHeight = de9.v(4.0f, height, measuredHeight);
                yx yxVar = jwVar.c;
                yxVar.s = jwVar.f;
                yxVar.w = jwVar.h;
            } else {
                jwVar.n = 0;
            }
            TL_iv.pageBlockCollage pageblockcollage3 = jwVar.s;
            TL_iv.RichText richText2 = pageblockcollage3.caption.credit;
            if (jwVar.x.K) {
                alignment = xjb.a();
            }
            yx n2 = o.n(oVar, jwVar, null, richText2, M, 0, pageblockcollage3, alignment, 0, jwVar.x);
            jwVar.d = n2;
            if (n2 != null) {
                measuredHeight += jwVar.d.d.getHeight() + an.M(4.0f);
                yx yxVar2 = jwVar.d;
                yxVar2.s = jwVar.f;
                yxVar2.w = jwVar.h + jwVar.n;
            }
            int M4 = an.M(16.0f) + measuredHeight;
            TL_iv.pageBlockCollage pageblockcollage4 = jwVar.s;
            if (pageblockcollage4.level > 0 && !pageblockcollage4.bottom) {
                i4 = an.M(8.0f) + M4;
            } else {
                i4 = M4;
            }
        } else {
            jwVar = this;
        }
        jwVar.setMeasuredDimension(size, i4);
        jwVar.r = false;
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        yx yxVar = this.c;
        int i = this.f;
        int i2 = this.h;
        o oVar = this.y;
        if (!o.i(oVar, this.x, motionEvent, this, yxVar, i, i2)) {
            if (!o.i(oVar, this.x, motionEvent, this, this.d, this.f, this.h + this.n) && !super.onTouchEvent(motionEvent)) {
                return false;
            }
            return true;
        }
        return true;
    }
}
