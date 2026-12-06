package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
public final class vp2 extends FrameLayout implements kvb {
    public final hy8 a;
    public final gf0 b;
    public final TextView c;
    public final TextView d;
    public final ImageView e;

    public vp2(Context context, hy8 hy8Var) {
        super(context);
        this.a = hy8Var;
        gf0 gf0Var = new gf0(context);
        this.b = gf0Var;
        gf0Var.setRoundRadius(ul.M(9.0f));
        addView(gf0Var, n0f.d(32, 32.0f, 19, 20.0f, 0.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setGravity(16);
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setTypeface(ul.o());
        textView.setTextSize(1, 16.0f);
        textView.setSingleLine(true);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        linearLayout.addView(textView, n0f.o(-1, -2));
        TextView textView2 = new TextView(context);
        this.d = textView2;
        textView2.setTextSize(1, 13.0f);
        textView2.setSingleLine(true);
        textView2.setEllipsize(truncateAt);
        linearLayout.addView(textView2, n0f.k(0.0f, 2.0f, 0.0f, 0.0f, -1, -2));
        addView(linearLayout, n0f.d(-1, -2.0f, 19, 67.0f, 0.0f, 48.0f, 1.0f));
        ImageView imageView = new ImageView(context);
        this.e = imageView;
        imageView.setImageResource(2131232197);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        addView(imageView, n0f.d(24, 24.0f, 21, 0.0f, 0.0f, 11.0f, 0.0f));
        updateColors();
    }

    public final void a(int i, TLRPC.Chat chat) {
        int i2;
        if (chat == null) {
            return;
        }
        TLRPC.ChatFull N0 = qh7.s1(i).N0(chat.id);
        setTitle(ai3.t(chat));
        if (N0 != null) {
            i2 = N0.linked_peers.size();
        } else {
            i2 = 0;
        }
        setSubtitle(fg6.G(i2, "CommunityWithChats", new Object[0]));
        this.b.g(chat, new uc0(chat));
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(svb.z6));
        hashSet.add(Integer.valueOf(svb.G6));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        Drawable drawable = svb.R0;
        gf0 gf0Var = this.b;
        it3.a(canvas, drawable, (gf0Var.getWidth() / 2.0f) + gf0Var.getLeft(), (gf0Var.getHeight() / 2.0f) + gf0Var.getTop(), gf0Var.getHeight());
        super.dispatchDraw(canvas);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(ul.M(60.0f), 1073741824));
    }

    public void setSubtitle(CharSequence charSequence) {
        this.d.setText(charSequence);
    }

    public void setTitle(CharSequence charSequence) {
        this.c.setText(charSequence);
    }

    @Override
    public final void updateColors() {
        int i = svb.z6;
        hy8 hy8Var = this.a;
        this.e.setColorFilter(svb.w0(i, hy8Var));
        this.c.setTextColor(svb.w0(svb.G6, hy8Var));
        this.d.setTextColor(svb.w0(i, hy8Var));
    }
}
