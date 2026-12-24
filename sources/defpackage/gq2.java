package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_wallet;
public final class gq2 extends FrameLayout implements e8c {
    public final h8c a;
    public final yg0 b;
    public final TextView c;
    public final TextView d;
    public boolean e;
    public boolean f;
    public Drawable h;
    public ShapeDrawable n;
    public int r;

    public gq2(Context context, h8c h8cVar) {
        super(context);
        this.a = h8cVar;
        setWillNotDraw(false);
        yg0 yg0Var = new yg0(context);
        this.b = yg0Var;
        yg0Var.setRoundRadius(cn.M(8.0f));
        addView(yg0Var, mgf.d(46, 46.0f, 19, 15.0f, 0.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setGravity(16);
        addView(linearLayout, mgf.d(-1, -1.0f, 119, 71.0f, 0.0f, 20.0f, 0.0f));
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setSingleLine(true);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        textView.setIncludeFontPadding(false);
        textView.setGravity(16);
        textView.setTextSize(1, 16.0f);
        textView.setTypeface(cn.r1("fonts/rmedium.ttf"));
        linearLayout.addView(textView, mgf.o(-1, 20));
        TextView textView2 = new TextView(context);
        this.d = textView2;
        textView2.setSingleLine(true);
        textView2.setEllipsize(truncateAt);
        textView2.setIncludeFontPadding(false);
        textView2.setGravity(16);
        textView2.setTextSize(1, 14.0f);
        linearLayout.addView(textView2, mgf.k(0.0f, 2.0f, 0.0f, 0.0f, -1, 18));
        updateColors();
    }

    public static String b(TL_wallet.nftItem nftitem, String str) {
        ArrayList<TL_wallet.nftAttribute> arrayList = nftitem.attributes;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            TL_wallet.nftAttribute nftattribute = arrayList.get(i);
            i++;
            TL_wallet.nftAttribute nftattribute2 = nftattribute;
            if (TextUtils.equals(nftattribute2.trait_type, str)) {
                return nftattribute2.value;
            }
        }
        return null;
    }

    public static xz5 c(TL_wallet.nftItem nftitem, boolean z) {
        TLRPC.WebDocument webDocument;
        if ((!z || (webDocument = nftitem.image_small) == null) && (webDocument = nftitem.image) == null) {
            webDocument = nftitem.image_small;
        }
        if (webDocument == null) {
            return null;
        }
        return xz5.p(kld.c(webDocument));
    }

    public void setGrid(boolean z) {
        FrameLayout.LayoutParams d;
        float f;
        int i;
        if (this.f == z) {
            return;
        }
        this.f = z;
        if (z) {
            d = mgf.d(-1, -1.0f, 119, 3.33f, 4.0f, 3.33f, 4.0f);
        } else {
            d = mgf.d(46, 46.0f, 19, 15.0f, 0.0f, 0.0f, 0.0f);
        }
        yg0 yg0Var = this.b;
        yg0Var.setLayoutParams(d);
        if (z) {
            f = 11.0f;
        } else {
            f = 8.0f;
        }
        yg0Var.setRoundRadius(cn.M(f));
        View view = (View) this.c.getParent();
        if (z) {
            i = 8;
        } else {
            i = 0;
        }
        view.setVisibility(i);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(l8c.A6));
        hashSet.add(Integer.valueOf(l8c.t6));
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float M;
        int i;
        int u0;
        super.onDraw(canvas);
        if (this.h != null && this.n != null && (u0 = l8c.u0(l8c.s6, this.a)) != this.r) {
            this.r = u0;
            this.h.setColorFilter(new PorterDuffColorFilter(u0, PorterDuff.Mode.SRC_IN));
            l8c.B1(l8c.q1(0.1f, u0), this.n);
            yg0 yg0Var = this.b;
            if (yg0Var != null) {
                yg0Var.invalidate();
            }
        }
        if (this.e) {
            if (xo6.a0) {
                M = 0.0f;
            } else {
                M = cn.M(71.0f);
            }
            float f = M;
            float height = getHeight() - 1;
            int width = getWidth();
            if (xo6.a0) {
                i = cn.M(71.0f);
            } else {
                i = 0;
            }
            canvas.drawRect(f, height, width - i, getHeight(), l8c.h0);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int max;
        if (!this.f) {
            max = cn.M(58.0f);
        } else if (View.MeasureSpec.getMode(i2) == 1073741824) {
            max = View.MeasureSpec.getSize(i2);
        } else {
            max = Math.max(cn.M(112.0f), iq2.g(this));
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(max, 1073741824));
    }

    @Override
    public final void updateColors() {
        setBackgroundColor(0);
        int i = l8c.A6;
        h8c h8cVar = this.a;
        this.c.setTextColor(l8c.u0(i, h8cVar));
        this.d.setTextColor(l8c.u0(l8c.t6, h8cVar));
    }
}
