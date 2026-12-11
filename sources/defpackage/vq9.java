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
public final class vq9 extends mm9 implements bwb, kub {
    public hp9 E;
    public boolean F;
    public final int[] G;
    public final ewb n;
    public final Paint r;
    public final HorizontalScrollView s;
    public final ImageView w;
    public Bitmap x;
    public int y;

    public vq9(Context context, ewb ewbVar) {
        super(context);
        this.r = new Paint(1);
        this.y = 0;
        this.G = new int[4];
        this.n = ewbVar;
        setWillNotDraw(false);
        f(am.M(16.0f), am.M(6.0f), am.M(16.0f), am.M(6.0f));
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
        addView(horizontalScrollView, b1f.e(-1, -2, 16));
        updateColors();
    }

    private String getSource() {
        wl0 wl0Var = this.a;
        if (wl0Var != null) {
            TL_iv.PageBlock pageBlock = wl0Var.b;
            if (pageBlock instanceof TL_iv.pageBlockMath) {
                return ((TL_iv.pageBlockMath) pageBlock).source;
            }
            return null;
        }
        return null;
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(jwb.lg));
        hashSet.add(Integer.valueOf(jwb.G6));
    }

    public final void g(wl0 wl0Var, hp9 hp9Var) {
        f56 a;
        this.a = wl0Var;
        this.E = hp9Var;
        c(wl0Var);
        this.x = null;
        this.s.scrollTo(0, 0);
        String source = getSource();
        if (!TextUtils.isEmpty(source) && (a = f56.a(source, am.M(uma.R0 + 4), false)) != null) {
            this.x = a.a;
        }
        this.w.setImageBitmap(this.x);
        invalidate();
    }

    public wl0 getRow() {
        return this.a;
    }

    public final void i(int[] iArr) {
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
        iArr[0] = width - am.M(4.0f);
        iArr[1] = paddingTop;
        iArr[2] = am.M(4.0f) + width + max;
        iArr[3] = height;
    }

    @Override
    public final void j(ArrayList arrayList) {
        int[] iArr = this.G;
        i(iArr);
        arrayList.add(z6f.a(iArr[0], iArr[1], iArr[2], iArr[3]));
    }

    @Override
    public final void onDraw(Canvas canvas) {
        hp9 hp9Var;
        lub textSelectionHelper;
        if (this.y != jwb.w0(jwb.G6, this.n)) {
            updateColors();
        }
        if (this.x != null && (hp9Var = this.E) != null && (textSelectionHelper = hp9Var.a.getTextSelectionHelper()) != null && textSelectionHelper.w() && (getParent() instanceof RecyclerView)) {
            ((RecyclerView) getParent()).getClass();
            int S = RecyclerView.S(this);
            if (S >= 0 && S >= textSelectionHelper.p0 && S <= textSelectionHelper.s0) {
                int[] iArr = this.G;
                i(iArr);
                canvas.drawRoundRect(iArr[0], iArr[1], iArr[2], iArr[3], am.M(4.0f), am.M(4.0f), this.r);
            }
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), i2);
    }

    @Override
    public final void updateColors() {
        int i = jwb.lg;
        ewb ewbVar = this.n;
        this.r.setColor(jwb.w0(i, ewbVar));
        int w0 = jwb.w0(jwb.G6, ewbVar);
        if (!this.F || w0 != this.y) {
            this.F = true;
            this.y = w0;
            this.w.setColorFilter(new PorterDuffColorFilter(this.y, PorterDuff.Mode.SRC_IN));
        }
        invalidate();
    }
}
