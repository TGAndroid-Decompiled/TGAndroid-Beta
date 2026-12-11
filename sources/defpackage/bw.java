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
public final class bw extends View {
    public final jo5 a;
    public final zx b;
    public final cw c;

    public bw(cw cwVar, Activity activity, jo5 jo5Var, zx zxVar) {
        super(activity);
        this.c = cwVar;
        this.a = jo5Var;
        this.b = zxVar;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        cw cwVar = this.c;
        if (cwVar.c != null) {
            canvas.save();
            o.s(this.a, canvas, cwVar, 0);
            cwVar.c.d(canvas, this);
            canvas.restore();
            cwVar.c.s = (int) getX();
            cwVar.c.w = (int) getY();
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        StaticLayout staticLayout;
        StaticLayout staticLayout2;
        cw cwVar = this.c;
        TL_iv.pageBlockPreformatted pageblockpreformatted = cwVar.f;
        int i4 = 1;
        if (pageblockpreformatted != null) {
            CharSequence charSequence = cwVar.h;
            zx zxVar = this.b;
            jo5 jo5Var = this.a;
            if (charSequence == null) {
                TL_iv.RichText richText = pageblockpreformatted.text;
                int M = am.M(5000.0f);
                HashSet hashSet = o.d1;
                CharSequence z = o.z(jo5Var, zxVar.F, this, richText, richText, pageblockpreformatted, M);
                cwVar.h = z;
                TL_iv.pageBlockPreformatted pageblockpreformatted2 = cwVar.f;
                boolean z2 = pageblockpreformatted2.diff;
                String str = pageblockpreformatted2.language;
                if (z2) {
                    cwVar.h = cwVar.a(z, str);
                } else if (!TextUtils.isEmpty(str)) {
                    cwVar.h = lm2.b(cwVar.h, cwVar.f.language);
                }
            }
            xw m = o.m(jo5Var, this, cwVar.h, null, am.M(5000.0f), 0, cwVar.f, zxVar);
            cwVar.c = m;
            if (m != null) {
                i3 = m.d.getHeight();
                int lineCount = cwVar.c.d.getLineCount();
                int i5 = 1;
                for (int i6 = 0; i6 < lineCount; i6++) {
                    i5 = Math.max((int) Math.ceil(cwVar.c.d.getLineWidth(i6)), i5);
                }
                if (cwVar.f.diff && (staticLayout2 = cwVar.c.d) != null) {
                    i5 = Math.max((int) Math.ceil(staticLayout2.getPaint().measureText("m") * cwVar.f.diffColumns), i5);
                }
                cwVar.r = 0;
                if (cwVar.f.continuesNext && (staticLayout = cwVar.c.d) != null && staticLayout.getLineCount() > 1) {
                    StaticLayout staticLayout3 = cwVar.c.d;
                    int lineCount2 = staticLayout3.getLineCount() - 1;
                    int max = Math.max(0, (staticLayout3.getLineBottom(0) - staticLayout3.getLineTop(0)) - (staticLayout3.getLineBottom(lineCount2) - staticLayout3.getLineTop(lineCount2)));
                    cwVar.r = max;
                    i3 += max;
                }
                i4 = i5;
            } else {
                i3 = 0;
            }
        } else {
            i3 = 1;
        }
        setMeasuredDimension(am.M(32.0f) + i4, i3);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        cw cwVar = this.c;
        if (!o.i(this.a, this.b, motionEvent, cwVar, cwVar.c, 0, 0) && !super.onTouchEvent(motionEvent)) {
            return false;
        }
        return true;
    }
}
