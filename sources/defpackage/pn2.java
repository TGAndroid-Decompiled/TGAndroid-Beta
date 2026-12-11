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
public final class pn2 extends FrameLayout implements bwb {
    public final ewb a;
    public final lf0 b;
    public final TextView c;
    public final TextView d;
    public boolean e;
    public boolean f;
    public Drawable h;
    public ShapeDrawable n;
    public int r;

    public pn2(Context context, ewb ewbVar) {
        super(context);
        this.a = ewbVar;
        setWillNotDraw(false);
        lf0 lf0Var = new lf0(context);
        this.b = lf0Var;
        lf0Var.setRoundRadius(am.M(8.0f));
        addView(lf0Var, b1f.d(46, 46.0f, 19, 15.0f, 0.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setGravity(16);
        addView(linearLayout, b1f.d(-1, -1.0f, 119, 71.0f, 0.0f, 20.0f, 0.0f));
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setSingleLine(true);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        textView.setIncludeFontPadding(false);
        textView.setGravity(16);
        textView.setTextSize(1, 16.0f);
        textView.setTypeface(am.q1("fonts/rmedium.ttf"));
        linearLayout.addView(textView, b1f.o(-1, 20));
        TextView textView2 = new TextView(context);
        this.d = textView2;
        textView2.setSingleLine(true);
        textView2.setEllipsize(truncateAt);
        textView2.setIncludeFontPadding(false);
        textView2.setGravity(16);
        textView2.setTextSize(1, 14.0f);
        linearLayout.addView(textView2, b1f.k(0.0f, 2.0f, 0.0f, 0.0f, -1, 18));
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

    public static vs5 c(TL_wallet.nftItem nftitem, boolean z) {
        TLRPC.WebDocument webDocument;
        if ((!z || (webDocument = nftitem.image_small) == null) && (webDocument = nftitem.image) == null) {
            webDocument = nftitem.image_small;
        }
        if (webDocument == null) {
            return null;
        }
        return vs5.p(g6d.c(webDocument));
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
            d = b1f.d(-1, -1.0f, 119, 3.33f, 4.0f, 3.33f, 4.0f);
        } else {
            d = b1f.d(46, 46.0f, 19, 15.0f, 0.0f, 0.0f, 0.0f);
        }
        lf0 lf0Var = this.b;
        lf0Var.setLayoutParams(d);
        if (z) {
            f = 11.0f;
        } else {
            f = 8.0f;
        }
        lf0Var.setRoundRadius(am.M(f));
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
        hashSet.add(Integer.valueOf(jwb.G6));
        hashSet.add(Integer.valueOf(jwb.z6));
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float M;
        int i;
        int w0;
        super.onDraw(canvas);
        if (this.h != null && this.n != null && (w0 = jwb.w0(jwb.y6, this.a)) != this.r) {
            this.r = w0;
            this.h.setColorFilter(new PorterDuffColorFilter(w0, PorterDuff.Mode.SRC_IN));
            jwb.C1(jwb.r1(0.1f, w0), this.n);
            lf0 lf0Var = this.b;
            if (lf0Var != null) {
                lf0Var.invalidate();
            }
        }
        if (this.e) {
            if (jh6.a0) {
                M = 0.0f;
            } else {
                M = am.M(71.0f);
            }
            float f = M;
            float height = getHeight() - 1;
            int width = getWidth();
            if (jh6.a0) {
                i = am.M(71.0f);
            } else {
                i = 0;
            }
            canvas.drawRect(f, height, width - i, getHeight(), jwb.j0);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        float f;
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824);
        if (this.f) {
            f = 112.0f;
        } else {
            f = 58.0f;
        }
        super.onMeasure(makeMeasureSpec, View.MeasureSpec.makeMeasureSpec(am.M(f), 1073741824));
    }

    @Override
    public final void updateColors() {
        setBackgroundColor(0);
        int i = jwb.G6;
        ewb ewbVar = this.a;
        this.c.setTextColor(jwb.w0(i, ewbVar));
        this.d.setTextColor(jwb.w0(jwb.z6, ewbVar));
    }
}
