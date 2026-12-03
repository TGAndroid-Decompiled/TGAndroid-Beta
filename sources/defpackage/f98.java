package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
public final class f98 extends FrameLayout {
    public int E;
    public int F;
    public o88 G;
    public gm0 H;
    public gm0 I;
    public boolean J;
    private Path K;
    public int L;
    public final ru a;
    public final u86 b;
    public final vr c;
    public int d;
    public final tm e;
    public final ArrayList f;
    public r88 h;
    public final RectF n;
    public final RectF r;
    public final RectF s;
    public final Paint w;
    public final Paint x;
    public int y;

    public f98(Context context, rtb rtbVar) {
        super(context);
        this.f = new ArrayList();
        this.n = new RectF();
        this.r = new RectF();
        this.s = new RectF();
        this.w = new Paint(1);
        this.x = new Paint(1);
        this.K = new Path();
        this.L = Integer.MIN_VALUE;
        ru ruVar = new ru(this, context, rtbVar, (byte) 27);
        this.a = ruVar;
        ruVar.setClipToPadding(false);
        ruVar.setClipChildren(false);
        ruVar.setPadding(ol.M(4.0f), ol.M(4.0f), ol.M(4.0f), ol.M(4.0f));
        ruVar.setOverScrollMode(2);
        ruVar.setHorizontalScrollBarEnabled(false);
        ruVar.setItemAnimator(null);
        u86 u86Var = new u86(0, false);
        this.b = u86Var;
        ruVar.setLayoutManager(u86Var);
        vr vrVar = new vr(this, (byte) 6);
        this.c = vrVar;
        ruVar.setAdapter(vrVar);
        ruVar.setOnItemClickListener(new uj4(this, (byte) 17));
        addView(ruVar, sye.e(-1, -1, 119));
        setHorizontalScrollBarEnabled(false);
        setClipToPadding(false);
        setClipChildren(false);
        this.e = new tm(ruVar, 0L, 320L, j63.h);
    }

    public final void a(int i, boolean z) {
        int i2 = this.d;
        this.d = i;
        if (!z) {
            this.e.e(true, i);
        }
        b(i2);
        if (i != i2) {
            b(i);
        }
        ArrayList arrayList = this.f;
        boolean isEmpty = arrayList.isEmpty();
        ru ruVar = this.a;
        if (!isEmpty) {
            int j = Utilities.j(i, arrayList.size() - 1, 0);
            if (z) {
                ruVar.C0(j);
            } else {
                ruVar.z0(j);
            }
        }
        ruVar.invalidate();
    }

    public final void b(int i) {
        int i2;
        View m = this.b.m(i);
        if (m instanceof TextView) {
            TextView textView = (TextView) m;
            if (i == this.d) {
                i2 = this.F;
            } else {
                i2 = this.E;
            }
            textView.setTextColor(i2);
            m.invalidate();
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        gm0 gm0Var;
        ct3.g(this.H, 0, 0, getWidth(), getHeight());
        ct3.g(this.I, 0, 0, getWidth(), getHeight());
        if (this.J) {
            gm0Var = this.I;
        } else {
            gm0Var = this.H;
        }
        gm0Var.draw(canvas);
        canvas.save();
        canvas.clipPath(this.K);
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), i2);
    }

    @Override
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        int M = ol.M(3.0f);
        this.K.rewind();
        float f = M;
        this.K.addRoundRect(f, f, i - M, i2 - M, ol.M(18.0f) - M, ol.M(18.0f) - M, Path.Direction.CW);
    }
}
