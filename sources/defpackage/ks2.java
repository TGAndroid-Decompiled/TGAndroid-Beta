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
public final class ks2 extends FrameLayout implements hrd {
    public final krd a;
    public final vg0 b;
    public final TextView c;
    public final TextView d;
    public final ImageView e;

    public ks2(Context context, krd krdVar) {
        super(context);
        this.a = krdVar;
        vg0 vg0Var = new vg0(context);
        this.b = vg0Var;
        vg0Var.setRoundRadius(an.M(7.3125f));
        addView(vg0Var, tzg.d(26, 26.0f, 19, 16.0f, 0.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setGravity(16);
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setTextSize(1, 16.0f);
        textView.setSingleLine(true);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        linearLayout.addView(textView, tzg.o(-1, -2));
        TextView textView2 = new TextView(context);
        this.d = textView2;
        textView2.setTextSize(1, 13.0f);
        textView2.setSingleLine(true);
        textView2.setEllipsize(truncateAt);
        linearLayout.addView(textView2, tzg.k(0.0f, 2.0f, 0.0f, 0.0f, -1, -2));
        addView(linearLayout, tzg.d(-1, -2.0f, 19, 58.0f, 0.0f, 48.0f, 1.0f));
        ImageView imageView = new ImageView(context);
        this.e = imageView;
        imageView.setImageResource(2131232204);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        addView(imageView, tzg.d(24, 24.0f, 21, 0.0f, 0.0f, 11.0f, 0.0f));
        updateColors();
    }

    public final void a(int i, TLRPC.Chat chat) {
        int i2;
        if (chat == null) {
            return;
        }
        TLRPC.ChatFull P0 = kq7.w1(i).P0(chat.id);
        setTitle(dm3.t(chat));
        if (P0 != null) {
            i2 = P0.linked_peers.size();
        } else {
            i2 = 0;
        }
        setSubtitle(qo6.G(i2, "CommunityWithChats", new Object[0]));
        this.b.g(chat, new je0(chat));
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(ord.t6));
        hashSet.add(Integer.valueOf(ord.A6));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        Paint paint;
        Drawable drawable = ord.P0;
        vg0 vg0Var = this.b;
        sx3.a(canvas, drawable, (vg0Var.getWidth() / 2.0f) + vg0Var.getLeft(), (vg0Var.getHeight() / 2.0f) + vg0Var.getTop(), vg0Var.getHeight());
        super.dispatchDraw(canvas);
        krd krdVar = this.a;
        if (krdVar != null) {
            paint = krdVar.c("paintDivider");
        } else {
            paint = null;
        }
        if (paint == null) {
            paint = ord.h0;
        }
        canvas.drawLine(an.M(58.0f), getMeasuredHeight() - 1, getMeasuredWidth(), getMeasuredHeight() - 1, paint);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(an.M(56.0f), 1073741824));
    }

    public void setSubtitle(CharSequence charSequence) {
        this.d.setText(charSequence);
    }

    public void setTitle(CharSequence charSequence) {
        this.c.setText(charSequence);
    }

    @Override
    public final void updateColors() {
        int i = ord.t6;
        krd krdVar = this.a;
        this.e.setColorFilter(ord.u0(i, krdVar));
        this.c.setTextColor(ord.u0(ord.A6, krdVar));
        this.d.setTextColor(ord.u0(i, krdVar));
    }
}
