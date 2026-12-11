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
public final class lw extends FrameLayout implements kub, bwb {
    public final o E;
    public int a;
    public final k b;
    public final jw c;
    public final kw d;
    public TL_iv.pageBlockSlideshow e;
    public xw f;
    public xw h;
    public final int n;
    public int r;
    public int s;
    public float w;
    public int x;
    public final zx y;

    public lw(o oVar, Activity activity, zx zxVar) {
        super(activity);
        this.E = oVar;
        this.n = am.M(18.0f);
        this.y = zxVar;
        if (o.D1 == null) {
            Paint paint = new Paint(1);
            o.D1 = paint;
            paint.setColor(-1);
        }
        k kVar = new k(this, activity);
        this.b = kVar;
        kVar.b(new hw(this, (byte) 0));
        jw jwVar = new jw(this);
        this.c = jwVar;
        kVar.setAdapter(jwVar);
        int x0 = jwb.x0(null, jwb.d6, false);
        this.a = x0;
        am.z3(kVar, x0);
        addView(kVar);
        kw kwVar = new kw(this, activity);
        this.d = kwVar;
        addView(kwVar);
        setWillNotDraw(false);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(jwb.d6));
    }

    @Override
    public final void j(ArrayList arrayList) {
        xw xwVar = this.f;
        if (xwVar != null) {
            arrayList.add(xwVar);
        }
        xw xwVar2 = this.h;
        if (xwVar2 != null) {
            arrayList.add(xwVar2);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        xw xwVar = this.f;
        if (xwVar != null) {
            xwVar.k(this);
        }
        xw xwVar2 = this.h;
        if (xwVar2 != null) {
            xwVar2.k(this);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        xw xwVar = this.f;
        if (xwVar != null) {
            xwVar.h(this);
        }
        xw xwVar2 = this.h;
        if (xwVar2 != null) {
            xwVar2.h(this);
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        if (this.e != null) {
            xw xwVar = this.f;
            o oVar = this.E;
            int i = this.n;
            int i2 = 0;
            if (xwVar != null) {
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
        StringBuilder sb = new StringBuilder(jh6.M0(2131754851, null));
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
        int M = am.M(8.0f);
        k kVar = this.b;
        kVar.layout(0, M, kVar.getMeasuredWidth(), kVar.getMeasuredHeight() + am.M(8.0f));
        int bottom = kVar.getBottom() - am.M(23.0f);
        kw kwVar = this.d;
        kwVar.layout(0, bottom, kwVar.getMeasuredWidth(), kwVar.getMeasuredHeight() + bottom);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        lw lwVar;
        int i3;
        int size = View.MeasureSpec.getSize(i);
        if (this.e != null) {
            int M = am.M(310.0f);
            this.b.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(M, 1073741824));
            this.e.items.size();
            this.d.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(am.M(10.0f), 1073741824));
            int M2 = size - am.M(36.0f);
            int M3 = am.M(16.0f) + M;
            this.r = M3;
            TL_iv.pageBlockSlideshow pageblockslideshow = this.e;
            TL_iv.RichText richText = pageblockslideshow.caption.text;
            HashSet hashSet = o.d1;
            Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
            o oVar = this.E;
            lwVar = this;
            xw n = o.n(oVar, lwVar, null, richText, M2, M3, pageblockslideshow, alignment, 0, this.y);
            lwVar.f = n;
            int i4 = lwVar.n;
            if (n != null) {
                int height = lwVar.f.d.getHeight() + am.M(4.0f);
                lwVar.s = height;
                M = gp9.w(4.0f, height, M);
                xw xwVar = lwVar.f;
                xwVar.s = i4;
                xwVar.w = lwVar.r;
            } else {
                lwVar.s = 0;
            }
            TL_iv.pageBlockSlideshow pageblockslideshow2 = lwVar.e;
            TL_iv.RichText richText2 = pageblockslideshow2.caption.credit;
            if (lwVar.y.H) {
                alignment = u8b.a();
            }
            xw n2 = o.n(oVar, lwVar, null, richText2, M2, 0, pageblockslideshow2, alignment, 0, lwVar.y);
            lwVar.h = n2;
            if (n2 != null) {
                M += lwVar.h.d.getHeight() + am.M(4.0f);
                xw xwVar2 = lwVar.h;
                xwVar2.s = i4;
                xwVar2.w = lwVar.r + lwVar.s;
            }
            i3 = am.M(16.0f) + M;
        } else {
            lwVar = this;
            i3 = 1;
        }
        lwVar.setMeasuredDimension(size, i3);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        xw xwVar = this.f;
        int i = this.n;
        int i2 = this.r;
        o oVar = this.E;
        if (!o.i(oVar, this.y, motionEvent, this, xwVar, i, i2)) {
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
                int x0 = jwb.x0(null, jwb.d6, false);
                if (x0 != this.a) {
                    this.a = x0;
                    am.z3(kVar, x0);
                }
            } catch (Exception e) {
                lf4.g(e, true);
            }
        }
    }
}
