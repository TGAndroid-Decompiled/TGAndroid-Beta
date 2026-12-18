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
public final class ew extends View {
    public final bu5 a;
    public final dy b;
    public final fw c;

    public ew(fw fwVar, Activity activity, bu5 bu5Var, dy dyVar) {
        super(activity);
        this.c = fwVar;
        this.a = bu5Var;
        this.b = dyVar;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        fw fwVar = this.c;
        if (fwVar.c != null) {
            canvas.save();
            o.s(this.a, canvas, fwVar, 0);
            fwVar.c.d(canvas, this);
            canvas.restore();
            fwVar.c.s = (int) getX();
            fwVar.c.w = (int) getY();
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        StaticLayout staticLayout;
        StaticLayout staticLayout2;
        fw fwVar = this.c;
        TL_iv.pageBlockPreformatted pageblockpreformatted = fwVar.f;
        int i4 = 1;
        if (pageblockpreformatted != null) {
            CharSequence charSequence = fwVar.h;
            dy dyVar = this.b;
            bu5 bu5Var = this.a;
            if (charSequence == null) {
                TL_iv.RichText richText = pageblockpreformatted.text;
                int M = cm.M(5000.0f);
                HashSet hashSet = o.g1;
                CharSequence z = o.z(bu5Var, dyVar.I, this, richText, richText, pageblockpreformatted, M);
                fwVar.h = z;
                TL_iv.pageBlockPreformatted pageblockpreformatted2 = fwVar.f;
                boolean z2 = pageblockpreformatted2.diff;
                String str = pageblockpreformatted2.language;
                if (z2) {
                    fwVar.h = fwVar.a(z, str);
                } else if (!TextUtils.isEmpty(str)) {
                    fwVar.h = ao2.b(fwVar.h, fwVar.f.language);
                }
            }
            ax m = o.m(bu5Var, this, fwVar.h, null, cm.M(5000.0f), 0, fwVar.f, dyVar);
            fwVar.c = m;
            if (m != null) {
                i3 = m.d.getHeight();
                int lineCount = fwVar.c.d.getLineCount();
                int i5 = 1;
                for (int i6 = 0; i6 < lineCount; i6++) {
                    i5 = Math.max((int) Math.ceil(fwVar.c.d.getLineWidth(i6)), i5);
                }
                if (fwVar.f.diff && (staticLayout2 = fwVar.c.d) != null) {
                    i5 = Math.max((int) Math.ceil(staticLayout2.getPaint().measureText("m") * fwVar.f.diffColumns), i5);
                }
                fwVar.r = 0;
                if (fwVar.f.continuesNext && (staticLayout = fwVar.c.d) != null && staticLayout.getLineCount() > 1) {
                    StaticLayout staticLayout3 = fwVar.c.d;
                    int lineCount2 = staticLayout3.getLineCount() - 1;
                    int max = Math.max(0, (staticLayout3.getLineBottom(0) - staticLayout3.getLineTop(0)) - (staticLayout3.getLineBottom(lineCount2) - staticLayout3.getLineTop(lineCount2)));
                    fwVar.r = max;
                    i3 += max;
                }
                i4 = i5;
            } else {
                i3 = 0;
            }
        } else {
            i3 = 1;
        }
        setMeasuredDimension(cm.M(32.0f) + i4, i3);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        fw fwVar = this.c;
        if (!o.i(this.a, this.b, motionEvent, fwVar, fwVar.c, 0, 0) && !super.onTouchEvent(motionEvent)) {
            return false;
        }
        return true;
    }
}
