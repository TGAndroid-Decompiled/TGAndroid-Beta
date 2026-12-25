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
public final class qs2 extends FrameLayout implements w6c {
    public final z6c a;
    public final yg0 b;
    public final TextView c;
    public final TextView d;
    public final ImageView e;

    public qs2(Context context, z6c z6cVar) {
        super(context);
        this.a = z6cVar;
        yg0 yg0Var = new yg0(context);
        this.b = yg0Var;
        yg0Var.setRoundRadius(cn.M(7.3125f));
        addView(yg0Var, eff.d(26, 26.0f, 19, 16.0f, 0.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setGravity(16);
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setTextSize(1, 16.0f);
        textView.setSingleLine(true);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        linearLayout.addView(textView, eff.o(-1, -2));
        TextView textView2 = new TextView(context);
        this.d = textView2;
        textView2.setTextSize(1, 13.0f);
        textView2.setSingleLine(true);
        textView2.setEllipsize(truncateAt);
        linearLayout.addView(textView2, eff.k(0.0f, 2.0f, 0.0f, 0.0f, -1, -2));
        addView(linearLayout, eff.d(-1, -2.0f, 19, 58.0f, 0.0f, 48.0f, 1.0f));
        ImageView imageView = new ImageView(context);
        this.e = imageView;
        imageView.setImageResource(2131232204);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        addView(imageView, eff.d(24, 24.0f, 21, 0.0f, 0.0f, 11.0f, 0.0f));
        updateColors();
    }

    public final void a(int i, TLRPC.Chat chat) {
        int i2;
        if (chat == null) {
            return;
        }
        TLRPC.ChatFull P0 = cq7.w1(i).P0(chat.id);
        setTitle(im3.t(chat));
        if (P0 != null) {
            i2 = P0.linked_peers.size();
        } else {
            i2 = 0;
        }
        setSubtitle(uo6.G(i2, "CommunityWithChats", new Object[0]));
        this.b.g(chat, new le0(chat));
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(d7c.t6));
        hashSet.add(Integer.valueOf(d7c.A6));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        Paint paint;
        Drawable drawable = d7c.P0;
        yg0 yg0Var = this.b;
        wx3.a(canvas, drawable, (yg0Var.getWidth() / 2.0f) + yg0Var.getLeft(), (yg0Var.getHeight() / 2.0f) + yg0Var.getTop(), yg0Var.getHeight());
        super.dispatchDraw(canvas);
        z6c z6cVar = this.a;
        if (z6cVar != null) {
            paint = z6cVar.c("paintDivider");
        } else {
            paint = null;
        }
        if (paint == null) {
            paint = d7c.h0;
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
        int i = d7c.t6;
        z6c z6cVar = this.a;
        this.e.setColorFilter(d7c.u0(i, z6cVar));
        this.c.setTextColor(d7c.u0(d7c.A6, z6cVar));
        this.d.setTextColor(d7c.u0(i, z6cVar));
    }
}
