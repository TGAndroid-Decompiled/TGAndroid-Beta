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
public final class ex extends View {
    public final iv5 a;
    public final dz b;
    public final fx c;

    public ex(fx fxVar, Activity activity, iv5 iv5Var, dz dzVar) {
        super(activity);
        this.c = fxVar;
        this.a = iv5Var;
        this.b = dzVar;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        fx fxVar = this.c;
        if (fxVar.c != null) {
            canvas.save();
            o.s(this.a, canvas, fxVar, 0);
            fxVar.c.d(canvas, this);
            canvas.restore();
            fxVar.c.s = (int) getX();
            fxVar.c.w = (int) getY();
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        StaticLayout staticLayout;
        StaticLayout staticLayout2;
        fx fxVar = this.c;
        TL_iv.pageBlockPreformatted pageblockpreformatted = fxVar.f;
        int i4 = 1;
        if (pageblockpreformatted != null) {
            CharSequence charSequence = fxVar.h;
            dz dzVar = this.b;
            iv5 iv5Var = this.a;
            if (charSequence == null) {
                TL_iv.RichText richText = pageblockpreformatted.text;
                int M = cn.M(5000.0f);
                HashSet hashSet = o.g1;
                CharSequence z = o.z(iv5Var, dzVar.I, this, richText, richText, pageblockpreformatted, M);
                fxVar.h = z;
                TL_iv.pageBlockPreformatted pageblockpreformatted2 = fxVar.f;
                boolean z2 = pageblockpreformatted2.diff;
                String str = pageblockpreformatted2.language;
                if (z2) {
                    fxVar.h = fxVar.a(z, str);
                } else if (!TextUtils.isEmpty(str)) {
                    fxVar.h = cp2.b(fxVar.h, fxVar.f.language);
                }
            }
            ay m = o.m(iv5Var, this, fxVar.h, null, cn.M(5000.0f), 0, fxVar.f, dzVar);
            fxVar.c = m;
            if (m != null) {
                i3 = m.d.getHeight();
                int lineCount = fxVar.c.d.getLineCount();
                int i5 = 1;
                for (int i6 = 0; i6 < lineCount; i6++) {
                    i5 = Math.max((int) Math.ceil(fxVar.c.d.getLineWidth(i6)), i5);
                }
                if (fxVar.f.diff && (staticLayout2 = fxVar.c.d) != null) {
                    i5 = Math.max((int) Math.ceil(staticLayout2.getPaint().measureText("m") * fxVar.f.diffColumns), i5);
                }
                fxVar.r = 0;
                if (fxVar.f.continuesNext && (staticLayout = fxVar.c.d) != null && staticLayout.getLineCount() > 1) {
                    StaticLayout staticLayout3 = fxVar.c.d;
                    int lineCount2 = staticLayout3.getLineCount() - 1;
                    int max = Math.max(0, (staticLayout3.getLineBottom(0) - staticLayout3.getLineTop(0)) - (staticLayout3.getLineBottom(lineCount2) - staticLayout3.getLineTop(lineCount2)));
                    fxVar.r = max;
                    i3 += max;
                }
                i4 = i5;
            } else {
                i3 = 0;
            }
        } else {
            i3 = 1;
        }
        setMeasuredDimension(cn.M(32.0f) + i4, i3);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        fx fxVar = this.c;
        if (!o.i(this.a, this.b, motionEvent, fxVar, fxVar.c, 0, 0) && !super.onTouchEvent(motionEvent)) {
            return false;
        }
        return true;
    }
}
