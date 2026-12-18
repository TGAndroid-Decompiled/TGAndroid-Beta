package defpackage;

import android.app.Activity;
import android.graphics.PorterDuff;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class l5 extends FrameLayout {
    public final t3b a;
    public final TextView b;
    public final xf0 c;
    public final ImageView d;
    public final ld0 e;
    public int f;

    public l5(Activity activity, boolean z) {
        super(activity);
        setMinimumWidth(cm.M(196.0f));
        ld0 ld0Var = new ld0((f6c) null);
        this.e = ld0Var;
        ld0Var.s(cm.M(12.0f));
        xf0 xf0Var = new xf0(activity);
        this.c = xf0Var;
        xf0Var.setRoundRadius(cm.M(18.0f));
        addView(xf0Var, zdf.d(36, 36.0f, 51, 10.0f, 10.0f, 0.0f, 0.0f));
        t3b t3bVar = new t3b(activity);
        this.a = t3bVar;
        t3bVar.setTextSize(15);
        t3bVar.setTypeface(cm.o());
        t3bVar.setEllipsizeByGradient(true);
        t3bVar.setMaxLines(1);
        t3bVar.setGravity(19);
        if (z) {
            addView(t3bVar, zdf.d(-2, -2.0f, 51, 61.0f, 7.0f, 8.0f, 0.0f));
            m7c.W(t3bVar, j6c.Wg, null);
            t3bVar.l(on6.M0(2131742904, null), false);
            TextView textView = new TextView(activity);
            this.b = textView;
            m7c.X(textView, j6c.Xg, null);
            wz8.x(textView, 1, 15.0f, 1, 1);
            textView.setSingleLine(true);
            textView.setMaxWidth(cm.M(320.0f));
            textView.setGravity(51);
            textView.setEllipsize(TextUtils.TruncateAt.END);
            addView(textView, zdf.d(-2, -2.0f, 51, 61.0f, 27.0f, 8.0f, 0.0f));
            return;
        }
        addView(t3bVar, zdf.d(-1, -1.0f, 51, 61.0f, 0.0f, 52.0f, 0.0f));
        m7c.W(t3bVar, j6c.y8, null);
        ImageView imageView = new ImageView(activity);
        this.d = imageView;
        imageView.setImageResource(2131230862);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        m7c.s(imageView, j6c.B9, null, PorterDuff.Mode.MULTIPLY);
        addView(imageView, zdf.d(40, -1.0f, 53, 0.0f, 0.0f, 6.0f, 0.0f));
    }

    public int getAccountNumber() {
        return this.f;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.b == null) {
            m7c.W(this.a, j6c.A9, null);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        TextView textView;
        int i3;
        float f;
        ImageView imageView = this.d;
        if (imageView == null && ((textView = this.b) == null || getLayoutParams().width == -2)) {
            if (View.MeasureSpec.getMode(i) == Integer.MIN_VALUE) {
                float M = cm.M(196.0f);
                if (imageView != null) {
                    i3 = 50;
                } else {
                    i3 = 0;
                }
                float M2 = cm.M(i3 + 69);
                t3b t3bVar = this.a;
                float measureText = t3bVar.getTextPaint().measureText(t3bVar.getText().toString());
                if (textView != null) {
                    f = textView.getPaint().measureText(textView.getText().toString());
                } else {
                    f = 0.0f;
                }
                super.onMeasure(View.MeasureSpec.makeMeasureSpec((int) Math.max(M, Math.max(measureText, f) + M2), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(cm.M(56.0f), 1073741824));
                return;
            }
            super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(cm.M(56.0f), 1073741824));
            return;
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(cm.M(56.0f), 1073741824));
    }

    public void setObject(TLObject tLObject) {
        String str;
        boolean z = tLObject instanceof TLRPC.User;
        xf0 xf0Var = this.c;
        TextView textView = this.b;
        ld0 ld0Var = this.e;
        if (z) {
            TLRPC.User user = (TLRPC.User) tLObject;
            ld0Var.q(user);
            textView.setText(gz2.m(0, user.first_name, user.last_name));
            xf0Var.g(user, ld0Var);
            return;
        }
        TLRPC.Chat chat = (TLRPC.Chat) tLObject;
        ld0Var.p(chat);
        if (chat == null) {
            str = "";
        } else {
            str = chat.title;
        }
        textView.setText(str);
        xf0Var.g(chat, ld0Var);
    }
}
