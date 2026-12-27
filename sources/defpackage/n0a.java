package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.tl.TL_iv;
public final class n0a extends fw9 implements hrd, ppd {
    public az9 H;
    public boolean I;
    public final int[] J;
    public final krd n;
    public final Paint r;
    public final HorizontalScrollView s;
    public final ImageView w;
    public Bitmap x;
    public int y;

    public n0a(Context context, krd krdVar) {
        super(context);
        this.r = new Paint(1);
        this.y = 0;
        this.J = new int[4];
        this.n = krdVar;
        setWillNotDraw(false);
        f(an.M(16.0f), an.M(6.0f), an.M(16.0f), an.M(6.0f));
        ImageView imageView = new ImageView(context);
        this.w = imageView;
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.addView(imageView, new FrameLayout.LayoutParams(-2, -2, 17));
        HorizontalScrollView horizontalScrollView = new HorizontalScrollView(context);
        this.s = horizontalScrollView;
        horizontalScrollView.setHorizontalScrollBarEnabled(false);
        horizontalScrollView.setClipToPadding(false);
        horizontalScrollView.setPadding(0, 0, 0, 0);
        horizontalScrollView.setFillViewport(true);
        horizontalScrollView.addView(frameLayout, new FrameLayout.LayoutParams(-2, -2));
        addView(horizontalScrollView, tzg.e(-1, -2, 16));
        updateColors();
    }

    private String getSource() {
        jn0 jn0Var = this.a;
        if (jn0Var != null) {
            TL_iv.PageBlock pageBlock = jn0Var.b;
            if (pageBlock instanceof TL_iv.pageBlockMath) {
                return ((TL_iv.pageBlockMath) pageBlock).source;
            }
            return null;
        }
        return null;
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(ord.fg));
        hashSet.add(Integer.valueOf(ord.A6));
    }

    @Override
    public final void g(ArrayList arrayList) {
        int[] iArr = this.J;
        j(iArr);
        arrayList.add(t5h.a(iArr[0], iArr[1], iArr[2], iArr[3]));
    }

    public jn0 getRow() {
        return this.a;
    }

    public final void h(jn0 jn0Var, az9 az9Var) {
        mc6 a;
        this.a = jn0Var;
        this.H = az9Var;
        c(jn0Var);
        this.x = null;
        this.s.scrollTo(0, 0);
        String source = getSource();
        if (!TextUtils.isEmpty(source) && (a = mc6.a(source, an.M(pxa.S0 + 4), false)) != null) {
            this.x = a.a;
        }
        this.w.setImageBitmap(this.x);
        invalidate();
    }

    public final void j(int[] iArr) {
        int max;
        int paddingTop = getPaddingTop();
        int height = getHeight() - getPaddingBottom();
        if (this.x != null && this.w.getWidth() > this.s.getWidth()) {
            iArr[0] = getPaddingLeft();
            iArr[1] = paddingTop;
            iArr[2] = getWidth() - getPaddingRight();
            iArr[3] = height;
            return;
        }
        Bitmap bitmap = this.x;
        if (bitmap != null) {
            max = bitmap.getWidth();
        } else {
            max = Math.max(1, getWidth() / 2);
        }
        int width = (getWidth() - max) / 2;
        iArr[0] = width - an.M(4.0f);
        iArr[1] = paddingTop;
        iArr[2] = an.M(4.0f) + width + max;
        iArr[3] = height;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        az9 az9Var;
        qpd textSelectionHelper;
        if (this.y != ord.u0(ord.A6, this.n)) {
            updateColors();
        }
        if (this.x != null && (az9Var = this.H) != null && (textSelectionHelper = az9Var.a.getTextSelectionHelper()) != null && textSelectionHelper.w() && (getParent() instanceof RecyclerView)) {
            ((RecyclerView) getParent()).getClass();
            int U = RecyclerView.U(this);
            if (U >= 0 && U >= textSelectionHelper.p0 && U <= textSelectionHelper.s0) {
                int[] iArr = this.J;
                j(iArr);
                canvas.drawRoundRect(iArr[0], iArr[1], iArr[2], iArr[3], an.M(4.0f), an.M(4.0f), this.r);
            }
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), i2);
    }

    @Override
    public final void updateColors() {
        int i = ord.fg;
        krd krdVar = this.n;
        this.r.setColor(ord.u0(i, krdVar));
        int u0 = ord.u0(ord.A6, krdVar);
        if (!this.I || u0 != this.y) {
            this.I = true;
            this.y = u0;
            this.w.setColorFilter(new PorterDuffColorFilter(this.y, PorterDuff.Mode.SRC_IN));
        }
        invalidate();
    }
}
