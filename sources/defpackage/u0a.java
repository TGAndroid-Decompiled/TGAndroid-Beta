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
public final class u0a extends mw9 implements e8c, l6c {
    public hz9 H;
    public boolean I;
    public final int[] J;
    public final h8c n;
    public final Paint r;
    public final HorizontalScrollView s;
    public final ImageView w;
    public Bitmap x;
    public int y;

    public u0a(Context context, h8c h8cVar) {
        super(context);
        this.r = new Paint(1);
        this.y = 0;
        this.J = new int[4];
        this.n = h8cVar;
        setWillNotDraw(false);
        f(cn.M(16.0f), cn.M(6.0f), cn.M(16.0f), cn.M(6.0f));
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
        addView(horizontalScrollView, mgf.e(-1, -2, 16));
        updateColors();
    }

    private String getSource() {
        nn0 nn0Var = this.a;
        if (nn0Var != null) {
            TL_iv.PageBlock pageBlock = nn0Var.b;
            if (pageBlock instanceof TL_iv.pageBlockMath) {
                return ((TL_iv.pageBlockMath) pageBlock).source;
            }
            return null;
        }
        return null;
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(l8c.fg));
        hashSet.add(Integer.valueOf(l8c.A6));
    }

    @Override
    public final void g(ArrayList arrayList) {
        int[] iArr = this.J;
        j(iArr);
        arrayList.add(lmf.a(iArr[0], iArr[1], iArr[2], iArr[3]));
    }

    public nn0 getRow() {
        return this.a;
    }

    public final void h(nn0 nn0Var, hz9 hz9Var) {
        uc6 a;
        this.a = nn0Var;
        this.H = hz9Var;
        c(nn0Var);
        this.x = null;
        this.s.scrollTo(0, 0);
        String source = getSource();
        if (!TextUtils.isEmpty(source) && (a = uc6.a(source, cn.M(yxa.S0 + 4), false)) != null) {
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
        iArr[0] = width - cn.M(4.0f);
        iArr[1] = paddingTop;
        iArr[2] = cn.M(4.0f) + width + max;
        iArr[3] = height;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        hz9 hz9Var;
        m6c textSelectionHelper;
        if (this.y != l8c.u0(l8c.A6, this.n)) {
            updateColors();
        }
        if (this.x != null && (hz9Var = this.H) != null && (textSelectionHelper = hz9Var.a.getTextSelectionHelper()) != null && textSelectionHelper.w() && (getParent() instanceof RecyclerView)) {
            ((RecyclerView) getParent()).getClass();
            int U = RecyclerView.U(this);
            if (U >= 0 && U >= textSelectionHelper.p0 && U <= textSelectionHelper.s0) {
                int[] iArr = this.J;
                j(iArr);
                canvas.drawRoundRect(iArr[0], iArr[1], iArr[2], iArr[3], cn.M(4.0f), cn.M(4.0f), this.r);
            }
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), i2);
    }

    @Override
    public final void updateColors() {
        int i = l8c.fg;
        h8c h8cVar = this.n;
        this.r.setColor(l8c.u0(i, h8cVar));
        int u0 = l8c.u0(l8c.A6, h8cVar);
        if (!this.I || u0 != this.y) {
            this.I = true;
            this.y = u0;
            this.w.setColorFilter(new PorterDuffColorFilter(this.y, PorterDuff.Mode.SRC_IN));
        }
        invalidate();
    }
}
