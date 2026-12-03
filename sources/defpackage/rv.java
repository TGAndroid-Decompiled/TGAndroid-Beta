package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.text.StaticLayout;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import java.util.HashSet;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.o;
public final class rv extends View {
    public final rm5 a;
    public final px b;
    public final sv c;

    public rv(sv svVar, Activity activity, rm5 rm5Var, px pxVar) {
        super(activity);
        this.c = svVar;
        this.a = rm5Var;
        this.b = pxVar;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        sv svVar = this.c;
        if (svVar.c != null) {
            canvas.save();
            o.s(this.a, canvas, svVar, 0);
            svVar.c.d(canvas, this);
            canvas.restore();
            svVar.c.s = (int) getX();
            svVar.c.w = (int) getY();
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        StaticLayout staticLayout;
        StaticLayout staticLayout2;
        sv svVar = this.c;
        TL_iv.pageBlockPreformatted pageblockpreformatted = svVar.f;
        int i4 = 1;
        if (pageblockpreformatted != null) {
            CharSequence charSequence = svVar.h;
            px pxVar = this.b;
            rm5 rm5Var = this.a;
            if (charSequence == null) {
                TL_iv.RichText richText = pageblockpreformatted.text;
                int M = ol.M(5000.0f);
                HashSet hashSet = o.d1;
                CharSequence z = o.z(rm5Var, pxVar.F, this, richText, richText, pageblockpreformatted, M);
                svVar.h = z;
                TL_iv.pageBlockPreformatted pageblockpreformatted2 = svVar.f;
                boolean z2 = pageblockpreformatted2.diff;
                String str = pageblockpreformatted2.language;
                if (z2) {
                    svVar.h = svVar.a(z, str);
                } else if (!TextUtils.isEmpty(str)) {
                    svVar.h = cm2.b(svVar.h, svVar.f.language);
                }
            }
            nw m = o.m(rm5Var, this, svVar.h, null, ol.M(5000.0f), 0, svVar.f, pxVar);
            svVar.c = m;
            if (m != null) {
                i3 = m.d.getHeight();
                int lineCount = svVar.c.d.getLineCount();
                int i5 = 1;
                for (int i6 = 0; i6 < lineCount; i6++) {
                    i5 = Math.max((int) Math.ceil(svVar.c.d.getLineWidth(i6)), i5);
                }
                if (svVar.f.diff && (staticLayout2 = svVar.c.d) != null) {
                    i5 = Math.max((int) Math.ceil(staticLayout2.getPaint().measureText("m") * svVar.f.diffColumns), i5);
                }
                svVar.r = 0;
                if (svVar.f.continuesNext && (staticLayout = svVar.c.d) != null && staticLayout.getLineCount() > 1) {
                    StaticLayout staticLayout3 = svVar.c.d;
                    int lineCount2 = staticLayout3.getLineCount() - 1;
                    int max = Math.max(0, (staticLayout3.getLineBottom(0) - staticLayout3.getLineTop(0)) - (staticLayout3.getLineBottom(lineCount2) - staticLayout3.getLineTop(lineCount2)));
                    svVar.r = max;
                    i3 += max;
                }
                i4 = i5;
            } else {
                i3 = 0;
            }
        } else {
            i3 = 1;
        }
        setMeasuredDimension(ol.M(32.0f) + i4, i3);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        sv svVar = this.c;
        if (!o.i(this.a, this.b, motionEvent, svVar, svVar.c, 0, 0) && !super.onTouchEvent(motionEvent)) {
            return false;
        }
        return true;
    }
}
