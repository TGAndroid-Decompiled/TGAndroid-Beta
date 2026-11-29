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
public final class fp2 extends FrameLayout implements tqb {
    public final wqb a;
    public final df0 b;
    public final TextView c;
    public final TextView d;
    public final ImageView e;

    public fp2(Context context, wqb wqbVar) {
        super(context);
        this.a = wqbVar;
        df0 df0Var = new df0(context);
        this.b = df0Var;
        df0Var.setRoundRadius(hm.L(7.3125f));
        addView(df0Var, dve.d(26, 26.0f, 19, 16.0f, 0.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setGravity(16);
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setTextSize(1, 16.0f);
        textView.setSingleLine(true);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        linearLayout.addView(textView, dve.o(-1, -2));
        TextView textView2 = new TextView(context);
        this.d = textView2;
        textView2.setTextSize(1, 13.0f);
        textView2.setSingleLine(true);
        textView2.setEllipsize(truncateAt);
        linearLayout.addView(textView2, dve.k(0.0f, 2.0f, 0.0f, 0.0f, -1, -2));
        addView(linearLayout, dve.d(-1, -2.0f, 19, 58.0f, 0.0f, 48.0f, 1.0f));
        ImageView imageView = new ImageView(context);
        this.e = imageView;
        imageView.setImageResource(2131232195);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        addView(imageView, dve.d(24, 24.0f, 21, 0.0f, 0.0f, 11.0f, 0.0f));
        updateColors();
    }

    public final void a(int i, TLRPC.Chat chat) {
        int i2;
        if (chat == null) {
            return;
        }
        TLRPC.ChatFull O0 = ye7.t1(i).O0(chat.id);
        setTitle(fh3.t(chat));
        if (O0 != null) {
            i2 = O0.linked_peers.size();
        } else {
            i2 = 0;
        }
        setSubtitle(nd6.G(i2, "CommunityWithChats", new Object[0]));
        this.b.g(chat, new rc0(chat));
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(brb.z6));
        hashSet.add(Integer.valueOf(brb.G6));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        Paint paint;
        Drawable drawable = brb.R0;
        df0 df0Var = this.b;
        is3.a(canvas, drawable, (df0Var.getWidth() / 2.0f) + df0Var.getLeft(), (df0Var.getHeight() / 2.0f) + df0Var.getTop(), df0Var.getHeight());
        super.dispatchDraw(canvas);
        wqb wqbVar = this.a;
        if (wqbVar != null) {
            paint = wqbVar.d("paintDivider");
        } else {
            paint = null;
        }
        if (paint == null) {
            paint = brb.j0;
        }
        canvas.drawLine(hm.L(58.0f), getMeasuredHeight() - 1, getMeasuredWidth(), getMeasuredHeight() - 1, paint);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(hm.L(56.0f), 1073741824));
    }

    public void setSubtitle(CharSequence charSequence) {
        this.d.setText(charSequence);
    }

    public void setTitle(CharSequence charSequence) {
        this.c.setText(charSequence);
    }

    @Override
    public final void updateColors() {
        int i = brb.z6;
        wqb wqbVar = this.a;
        this.e.setColorFilter(brb.v0(i, wqbVar));
        this.c.setTextColor(brb.v0(brb.G6, wqbVar));
        this.d.setTextColor(brb.v0(i, wqbVar));
    }
}
