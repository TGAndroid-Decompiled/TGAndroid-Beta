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
public final class qp2 extends FrameLayout implements evb {
    public final hvb a;
    public final bf0 b;
    public final TextView c;
    public final TextView d;
    public final ImageView e;

    public qp2(Context context, hvb hvbVar) {
        super(context);
        this.a = hvbVar;
        bf0 bf0Var = new bf0(context);
        this.b = bf0Var;
        bf0Var.setRoundRadius(pl.M(7.3125f));
        addView(bf0Var, j0f.d(26, 26.0f, 19, 16.0f, 0.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setGravity(16);
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setTextSize(1, 16.0f);
        textView.setSingleLine(true);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        linearLayout.addView(textView, j0f.o(-1, -2));
        TextView textView2 = new TextView(context);
        this.d = textView2;
        textView2.setTextSize(1, 13.0f);
        textView2.setSingleLine(true);
        textView2.setEllipsize(truncateAt);
        linearLayout.addView(textView2, j0f.k(0.0f, 2.0f, 0.0f, 0.0f, -1, -2));
        addView(linearLayout, j0f.d(-1, -2.0f, 19, 58.0f, 0.0f, 48.0f, 1.0f));
        ImageView imageView = new ImageView(context);
        this.e = imageView;
        imageView.setImageResource(2131232197);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        addView(imageView, j0f.d(24, 24.0f, 21, 0.0f, 0.0f, 11.0f, 0.0f));
        updateColors();
    }

    public final void a(int i, TLRPC.Chat chat) {
        int i2;
        if (chat == null) {
            return;
        }
        TLRPC.ChatFull N0 = kh7.s1(i).N0(chat.id);
        setTitle(uh3.t(chat));
        if (N0 != null) {
            i2 = N0.linked_peers.size();
        } else {
            i2 = 0;
        }
        setSubtitle(ag6.G(i2, "CommunityWithChats", new Object[0]));
        this.b.g(chat, new pc0(chat));
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(lvb.z6));
        hashSet.add(Integer.valueOf(lvb.G6));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        Paint paint;
        Drawable drawable = lvb.R0;
        bf0 bf0Var = this.b;
        et3.a(canvas, drawable, (bf0Var.getWidth() / 2.0f) + bf0Var.getLeft(), (bf0Var.getHeight() / 2.0f) + bf0Var.getTop(), bf0Var.getHeight());
        super.dispatchDraw(canvas);
        hvb hvbVar = this.a;
        if (hvbVar != null) {
            paint = hvbVar.e("paintDivider");
        } else {
            paint = null;
        }
        if (paint == null) {
            paint = lvb.j0;
        }
        canvas.drawLine(pl.M(58.0f), getMeasuredHeight() - 1, getMeasuredWidth(), getMeasuredHeight() - 1, paint);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(pl.M(56.0f), 1073741824));
    }

    public void setSubtitle(CharSequence charSequence) {
        this.d.setText(charSequence);
    }

    public void setTitle(CharSequence charSequence) {
        this.c.setText(charSequence);
    }

    @Override
    public final void updateColors() {
        int i = lvb.z6;
        hvb hvbVar = this.a;
        this.e.setColorFilter(lvb.v0(i, hvbVar));
        this.c.setTextColor(lvb.v0(lvb.G6, hvbVar));
        this.d.setTextColor(lvb.v0(i, hvbVar));
    }
}
