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
import org.telegram.tgnet.TLRPC;
public final class ss2 extends FrameLayout implements e8c {
    public final h8c a;
    public final yg0 b;
    public final TextView c;
    public final TextView d;
    public final ImageView e;

    public ss2(Context context, h8c h8cVar) {
        super(context);
        this.a = h8cVar;
        yg0 yg0Var = new yg0(context);
        this.b = yg0Var;
        yg0Var.setRoundRadius(cn.M(7.3125f));
        addView(yg0Var, mgf.d(26, 26.0f, 19, 16.0f, 0.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setGravity(16);
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setTextSize(1, 16.0f);
        textView.setSingleLine(true);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        linearLayout.addView(textView, mgf.o(-1, -2));
        TextView textView2 = new TextView(context);
        this.d = textView2;
        textView2.setTextSize(1, 13.0f);
        textView2.setSingleLine(true);
        textView2.setEllipsize(truncateAt);
        linearLayout.addView(textView2, mgf.k(0.0f, 2.0f, 0.0f, 0.0f, -1, -2));
        addView(linearLayout, mgf.d(-1, -2.0f, 19, 58.0f, 0.0f, 48.0f, 1.0f));
        ImageView imageView = new ImageView(context);
        this.e = imageView;
        imageView.setImageResource(2131232204);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        addView(imageView, mgf.d(24, 24.0f, 21, 0.0f, 0.0f, 11.0f, 0.0f));
        updateColors();
    }

    public final void a(int i, TLRPC.Chat chat) {
        int i2;
        if (chat == null) {
            return;
        }
        TLRPC.ChatFull O0 = pq7.v1(i).O0(chat.id);
        setTitle(km3.t(chat));
        if (O0 != null) {
            i2 = O0.linked_peers.size();
        } else {
            i2 = 0;
        }
        setSubtitle(xo6.G(i2, "CommunityWithChats", new Object[0]));
        this.b.g(chat, new le0(chat));
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(l8c.t6));
        hashSet.add(Integer.valueOf(l8c.A6));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        Paint paint;
        Drawable drawable = l8c.P0;
        yg0 yg0Var = this.b;
        yx3.a(canvas, drawable, (yg0Var.getWidth() / 2.0f) + yg0Var.getLeft(), (yg0Var.getHeight() / 2.0f) + yg0Var.getTop(), yg0Var.getHeight());
        super.dispatchDraw(canvas);
        h8c h8cVar = this.a;
        if (h8cVar != null) {
            paint = h8cVar.c("paintDivider");
        } else {
            paint = null;
        }
        if (paint == null) {
            paint = l8c.h0;
        }
        canvas.drawLine(cn.M(58.0f), getMeasuredHeight() - 1, getMeasuredWidth(), getMeasuredHeight() - 1, paint);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(cn.M(56.0f), 1073741824));
    }

    public void setSubtitle(CharSequence charSequence) {
        this.d.setText(charSequence);
    }

    public void setTitle(CharSequence charSequence) {
        this.c.setText(charSequence);
    }

    @Override
    public final void updateColors() {
        int i = l8c.t6;
        h8c h8cVar = this.a;
        this.e.setColorFilter(l8c.u0(i, h8cVar));
        this.c.setTextColor(l8c.u0(l8c.A6, h8cVar));
        this.d.setTextColor(l8c.u0(i, h8cVar));
    }
}
