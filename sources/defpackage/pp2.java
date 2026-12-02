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
public final class pp2 extends FrameLayout implements ptb {
    public final stb a;
    public final af0 b;
    public final TextView c;
    public final TextView d;
    public final ImageView e;

    public pp2(Context context, stb stbVar) {
        super(context);
        this.a = stbVar;
        af0 af0Var = new af0(context);
        this.b = af0Var;
        af0Var.setRoundRadius(ol.M(7.3125f));
        addView(af0Var, tye.d(26, 26.0f, 19, 16.0f, 0.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setGravity(16);
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setTextSize(1, 16.0f);
        textView.setSingleLine(true);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        linearLayout.addView(textView, tye.o(-1, -2));
        TextView textView2 = new TextView(context);
        this.d = textView2;
        textView2.setTextSize(1, 13.0f);
        textView2.setSingleLine(true);
        textView2.setEllipsize(truncateAt);
        linearLayout.addView(textView2, tye.k(0.0f, 2.0f, 0.0f, 0.0f, -1, -2));
        addView(linearLayout, tye.d(-1, -2.0f, 19, 58.0f, 0.0f, 48.0f, 1.0f));
        ImageView imageView = new ImageView(context);
        this.e = imageView;
        imageView.setImageResource(2131232197);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        addView(imageView, tye.d(24, 24.0f, 21, 0.0f, 0.0f, 11.0f, 0.0f));
        updateColors();
    }

    public final void a(int i, TLRPC.Chat chat) {
        int i2;
        if (chat == null) {
            return;
        }
        TLRPC.ChatFull N0 = zg7.s1(i).N0(chat.id);
        setTitle(uh3.t(chat));
        if (N0 != null) {
            i2 = N0.linked_peers.size();
        } else {
            i2 = 0;
        }
        setSubtitle(pf6.G(i2, "CommunityWithChats", new Object[0]));
        this.b.g(chat, new oc0(chat));
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(xtb.z6));
        hashSet.add(Integer.valueOf(xtb.G6));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        Paint paint;
        Drawable drawable = xtb.R0;
        af0 af0Var = this.b;
        ct3.a(canvas, drawable, (af0Var.getWidth() / 2.0f) + af0Var.getLeft(), (af0Var.getHeight() / 2.0f) + af0Var.getTop(), af0Var.getHeight());
        super.dispatchDraw(canvas);
        stb stbVar = this.a;
        if (stbVar != null) {
            paint = stbVar.e("paintDivider");
        } else {
            paint = null;
        }
        if (paint == null) {
            paint = xtb.j0;
        }
        canvas.drawLine(ol.M(58.0f), getMeasuredHeight() - 1, getMeasuredWidth(), getMeasuredHeight() - 1, paint);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(ol.M(56.0f), 1073741824));
    }

    public void setSubtitle(CharSequence charSequence) {
        this.d.setText(charSequence);
    }

    public void setTitle(CharSequence charSequence) {
        this.c.setText(charSequence);
    }

    @Override
    public final void updateColors() {
        int i = xtb.z6;
        stb stbVar = this.a;
        this.e.setColorFilter(xtb.v0(i, stbVar));
        this.c.setTextColor(xtb.v0(xtb.G6, stbVar));
        this.d.setTextColor(xtb.v0(i, stbVar));
    }
}
