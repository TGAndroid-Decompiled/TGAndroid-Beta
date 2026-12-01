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
public final class ev extends View {
    public final xl5 a;
    public final cx b;
    public final fv c;

    public ev(fv fvVar, Activity activity, xl5 xl5Var, cx cxVar) {
        super(activity);
        this.c = fvVar;
        this.a = xl5Var;
        this.b = cxVar;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        fv fvVar = this.c;
        if (fvVar.c != null) {
            canvas.save();
            o.s(this.a, canvas, fvVar, 0);
            fvVar.c.d(canvas, this);
            canvas.restore();
            fvVar.c.s = (int) getX();
            fvVar.c.w = (int) getY();
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        StaticLayout staticLayout;
        StaticLayout staticLayout2;
        fv fvVar = this.c;
        TL_iv.pageBlockPreformatted pageblockpreformatted = fvVar.f;
        int i4 = 1;
        if (pageblockpreformatted != null) {
            CharSequence charSequence = fvVar.h;
            cx cxVar = this.b;
            xl5 xl5Var = this.a;
            if (charSequence == null) {
                TL_iv.RichText richText = pageblockpreformatted.text;
                int M = gl.M(5000.0f);
                HashSet hashSet = o.d1;
                CharSequence z = o.z(xl5Var, cxVar.F, this, richText, richText, pageblockpreformatted, M);
                fvVar.h = z;
                TL_iv.pageBlockPreformatted pageblockpreformatted2 = fvVar.f;
                boolean z2 = pageblockpreformatted2.diff;
                String str = pageblockpreformatted2.language;
                if (z2) {
                    fvVar.h = fvVar.a(z, str);
                } else if (!TextUtils.isEmpty(str)) {
                    fvVar.h = pl2.b(fvVar.h, fvVar.f.language);
                }
            }
            aw m = o.m(xl5Var, this, fvVar.h, null, gl.M(5000.0f), 0, fvVar.f, cxVar);
            fvVar.c = m;
            if (m != null) {
                i3 = m.d.getHeight();
                int lineCount = fvVar.c.d.getLineCount();
                int i5 = 1;
                for (int i6 = 0; i6 < lineCount; i6++) {
                    i5 = Math.max((int) Math.ceil(fvVar.c.d.getLineWidth(i6)), i5);
                }
                if (fvVar.f.diff && (staticLayout2 = fvVar.c.d) != null) {
                    i5 = Math.max((int) Math.ceil(staticLayout2.getPaint().measureText("m") * fvVar.f.diffColumns), i5);
                }
                fvVar.r = 0;
                if (fvVar.f.continuesNext && (staticLayout = fvVar.c.d) != null && staticLayout.getLineCount() > 1) {
                    StaticLayout staticLayout3 = fvVar.c.d;
                    int lineCount2 = staticLayout3.getLineCount() - 1;
                    int max = Math.max(0, (staticLayout3.getLineBottom(0) - staticLayout3.getLineTop(0)) - (staticLayout3.getLineBottom(lineCount2) - staticLayout3.getLineTop(lineCount2)));
                    fvVar.r = max;
                    i3 += max;
                }
                i4 = i5;
            } else {
                i3 = 0;
            }
        } else {
            i3 = 1;
        }
        setMeasuredDimension(gl.M(32.0f) + i4, i3);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        fv fvVar = this.c;
        if (!o.i(this.a, this.b, motionEvent, fvVar, fvVar.c, 0, 0) && !super.onTouchEvent(motionEvent)) {
            return false;
        }
        return true;
    }
}
