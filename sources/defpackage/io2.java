package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.HashSet;
public final class io2 extends FrameLayout implements tue {
    public final wue a;
    public final wf0 b;
    public final TextView c;
    public final TextView d;
    public final ImageView e;

    public io2(Context context, wue wueVar) {
        super(context);
        this.a = wueVar;
        wf0 wf0Var = new wf0(context);
        this.b = wf0Var;
        wf0Var.setRoundRadius(pm.M(7.3125f));
        addView(wf0Var, g2i.d(26, 26.0f, 19, 16.0f, 0.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setGravity(16);
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setTextSize(1, 16.0f);
        textView.setSingleLine(true);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        linearLayout.addView(textView, g2i.o(-1, -2));
        TextView textView2 = new TextView(context);
        this.d = textView2;
        textView2.setTextSize(1, 13.0f);
        textView2.setSingleLine(true);
        textView2.setEllipsize(truncateAt);
        linearLayout.addView(textView2, g2i.k(0.0f, 2.0f, 0.0f, 0.0f, -1, -2));
        addView(linearLayout, g2i.d(-1, -2.0f, 19, 58.0f, 0.0f, 48.0f, 1.0f));
        ImageView imageView = new ImageView(context);
        this.e = imageView;
        imageView.setImageResource(2131232204);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        addView(imageView, g2i.d(24, 24.0f, 21, 0.0f, 0.0f, 11.0f, 0.0f));
        updateColors();
    }

    public final void a(int i, iqb iqbVar) {
        int i2;
        if (iqbVar == null) {
            return;
        }
        lqb P0 = gg7.w1(i).P0(iqbVar.id);
        setTitle(nth.t(iqbVar));
        if (P0 != null) {
            i2 = P0.linked_peers.size();
        } else {
            i2 = 0;
        }
        setSubtitle(rf6.G(i2, "CommunityWithChats", new Object[0]));
        this.b.g(iqbVar, new nd0(iqbVar));
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(ave.t6));
        hashSet.add(Integer.valueOf(ave.A6));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        Paint paint;
        Drawable drawable = ave.P0;
        wf0 wf0Var = this.b;
        ct3.a(canvas, drawable, (wf0Var.getWidth() / 2.0f) + wf0Var.getLeft(), (wf0Var.getHeight() / 2.0f) + wf0Var.getTop(), wf0Var.getHeight());
        super.dispatchDraw(canvas);
        wue wueVar = this.a;
        if (wueVar != null) {
            paint = wueVar.c("paintDivider");
        } else {
            paint = null;
        }
        if (paint == null) {
            paint = ave.h0;
        }
        canvas.drawLine(pm.M(58.0f), getMeasuredHeight() - 1, getMeasuredWidth(), getMeasuredHeight() - 1, paint);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(pm.M(56.0f), 1073741824));
    }

    public void setSubtitle(CharSequence charSequence) {
        this.d.setText(charSequence);
    }

    public void setTitle(CharSequence charSequence) {
        this.c.setText(charSequence);
    }

    @Override
    public final void updateColors() {
        int i = ave.t6;
        wue wueVar = this.a;
        this.e.setColorFilter(ave.u0(i, wueVar));
        this.c.setTextColor(ave.u0(ave.A6, wueVar));
        this.d.setTextColor(ave.u0(i, wueVar));
    }
}
