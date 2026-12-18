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
public final class qr2 extends FrameLayout implements c6c {
    public final e79 a;
    public final xf0 b;
    public final TextView c;
    public final TextView d;
    public final ImageView e;

    public qr2(Context context, e79 e79Var) {
        super(context);
        this.a = e79Var;
        xf0 xf0Var = new xf0(context);
        this.b = xf0Var;
        xf0Var.setRoundRadius(cm.M(9.0f));
        addView(xf0Var, zdf.d(32, 32.0f, 19, 20.0f, 0.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setGravity(16);
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setTypeface(cm.o());
        textView.setTextSize(1, 16.0f);
        textView.setSingleLine(true);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        linearLayout.addView(textView, zdf.o(-1, -2));
        TextView textView2 = new TextView(context);
        this.d = textView2;
        textView2.setTextSize(1, 13.0f);
        textView2.setSingleLine(true);
        textView2.setEllipsize(truncateAt);
        linearLayout.addView(textView2, zdf.k(0.0f, 2.0f, 0.0f, 0.0f, -1, -2));
        addView(linearLayout, zdf.d(-1, -2.0f, 19, 67.0f, 0.0f, 48.0f, 1.0f));
        ImageView imageView = new ImageView(context);
        this.e = imageView;
        imageView.setImageResource(2131232203);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        addView(imageView, zdf.d(24, 24.0f, 21, 0.0f, 0.0f, 11.0f, 0.0f));
        updateColors();
    }

    public final void a(int i, TLRPC.Chat chat) {
        int i2;
        if (chat == null) {
            return;
        }
        TLRPC.ChatFull N0 = ep7.s1(i).N0(chat.id);
        setTitle(gl3.t(chat));
        if (N0 != null) {
            i2 = N0.linked_peers.size();
        } else {
            i2 = 0;
        }
        setSubtitle(on6.G(i2, "CommunityWithChats", new Object[0]));
        this.b.g(chat, new ld0(chat));
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(j6c.t6));
        hashSet.add(Integer.valueOf(j6c.A6));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        Drawable drawable = j6c.P0;
        xf0 xf0Var = this.b;
        rw3.a(canvas, drawable, (xf0Var.getWidth() / 2.0f) + xf0Var.getLeft(), (xf0Var.getHeight() / 2.0f) + xf0Var.getTop(), xf0Var.getHeight());
        super.dispatchDraw(canvas);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(cm.M(60.0f), 1073741824));
    }

    public void setSubtitle(CharSequence charSequence) {
        this.d.setText(charSequence);
    }

    public void setTitle(CharSequence charSequence) {
        this.c.setText(charSequence);
    }

    @Override
    public final void updateColors() {
        int i = j6c.t6;
        e79 e79Var = this.a;
        this.e.setColorFilter(j6c.u0(i, e79Var));
        this.c.setTextColor(j6c.u0(j6c.A6, e79Var));
        this.d.setTextColor(j6c.u0(i, e79Var));
    }
}
