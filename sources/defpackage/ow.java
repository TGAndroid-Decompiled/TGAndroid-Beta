package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.text.StaticLayout;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import java.util.HashSet;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.l;
public final class ow extends View {
    public final kp5 a;
    public final my b;
    public final pw c;

    public ow(pw pwVar, Activity activity, kp5 kp5Var, my myVar) {
        super(activity);
        this.c = pwVar;
        this.a = kp5Var;
        this.b = myVar;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        pw pwVar = this.c;
        if (pwVar.c != null) {
            canvas.save();
            l.s(this.a, canvas, pwVar, 0);
            pwVar.c.d(canvas, this);
            canvas.restore();
            pwVar.c.s = (int) getX();
            pwVar.c.w = (int) getY();
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        StaticLayout staticLayout;
        StaticLayout staticLayout2;
        pw pwVar = this.c;
        TL_iv.pageBlockPreformatted pageblockpreformatted = pwVar.f;
        int i4 = 1;
        if (pageblockpreformatted != null) {
            CharSequence charSequence = pwVar.h;
            my myVar = this.b;
            kp5 kp5Var = this.a;
            if (charSequence == null) {
                TL_iv.RichText richText = pageblockpreformatted.text;
                int M = nm.M(5000.0f);
                HashSet hashSet = l.g1;
                CharSequence z = l.z(kp5Var, myVar.I, this, richText, richText, pageblockpreformatted, M);
                pwVar.h = z;
                TL_iv.pageBlockPreformatted pageblockpreformatted2 = pwVar.f;
                boolean z2 = pageblockpreformatted2.diff;
                String str = pageblockpreformatted2.language;
                if (z2) {
                    pwVar.h = pwVar.a(z, str);
                } else if (!TextUtils.isEmpty(str)) {
                    pwVar.h = fm2.b(pwVar.h, pwVar.f.language);
                }
            }
            kx m = l.m(kp5Var, this, pwVar.h, null, nm.M(5000.0f), 0, pwVar.f, myVar);
            pwVar.c = m;
            if (m != null) {
                i3 = m.d.getHeight();
                int lineCount = pwVar.c.d.getLineCount();
                int i5 = 1;
                for (int i6 = 0; i6 < lineCount; i6++) {
                    i5 = Math.max((int) Math.ceil(pwVar.c.d.getLineWidth(i6)), i5);
                }
                if (pwVar.f.diff && (staticLayout2 = pwVar.c.d) != null) {
                    i5 = Math.max((int) Math.ceil(staticLayout2.getPaint().measureText("m") * pwVar.f.diffColumns), i5);
                }
                pwVar.r = 0;
                if (pwVar.f.continuesNext && (staticLayout = pwVar.c.d) != null && staticLayout.getLineCount() > 1) {
                    StaticLayout staticLayout3 = pwVar.c.d;
                    int lineCount2 = staticLayout3.getLineCount() - 1;
                    int max = Math.max(0, (staticLayout3.getLineBottom(0) - staticLayout3.getLineTop(0)) - (staticLayout3.getLineBottom(lineCount2) - staticLayout3.getLineTop(lineCount2)));
                    pwVar.r = max;
                    i3 += max;
                }
                i4 = i5;
            } else {
                i3 = 0;
            }
        } else {
            i3 = 1;
        }
        setMeasuredDimension(nm.M(32.0f) + i4, i3);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        pw pwVar = this.c;
        if (!l.i(this.a, this.b, motionEvent, pwVar, pwVar.c, 0, 0) && !super.onTouchEvent(motionEvent)) {
            return false;
        }
        return true;
    }
}
