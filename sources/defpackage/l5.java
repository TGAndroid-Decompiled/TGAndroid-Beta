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
    public final p5b a;
    public final TextView b;
    public final yg0 c;
    public final ImageView d;
    public final le0 e;
    public int f;

    public l5(Activity activity, boolean z) {
        super(activity);
        setMinimumWidth(cn.M(196.0f));
        le0 le0Var = new le0((h8c) null);
        this.e = le0Var;
        le0Var.s(cn.M(12.0f));
        yg0 yg0Var = new yg0(activity);
        this.c = yg0Var;
        yg0Var.setRoundRadius(cn.M(18.0f));
        addView(yg0Var, mgf.d(36, 36.0f, 51, 10.0f, 10.0f, 0.0f, 0.0f));
        p5b p5bVar = new p5b(activity);
        this.a = p5bVar;
        p5bVar.setTextSize(15);
        p5bVar.setTypeface(cn.o());
        p5bVar.setEllipsizeByGradient(true);
        p5bVar.setMaxLines(1);
        p5bVar.setGravity(19);
        if (z) {
            addView(p5bVar, mgf.d(-2, -2.0f, 51, 61.0f, 7.0f, 8.0f, 0.0f));
            n9c.W(p5bVar, l8c.Wg, null);
            p5bVar.l(xo6.M0(2131742828, null), false);
            TextView textView = new TextView(activity);
            this.b = textView;
            n9c.X(textView, l8c.Xg, null);
            j19.x(textView, 1, 15.0f, 1, 1);
            textView.setSingleLine(true);
            textView.setMaxWidth(cn.M(320.0f));
            textView.setGravity(51);
            textView.setEllipsize(TextUtils.TruncateAt.END);
            addView(textView, mgf.d(-2, -2.0f, 51, 61.0f, 27.0f, 8.0f, 0.0f));
            return;
        }
        addView(p5bVar, mgf.d(-1, -1.0f, 51, 61.0f, 0.0f, 52.0f, 0.0f));
        n9c.W(p5bVar, l8c.y8, null);
        ImageView imageView = new ImageView(activity);
        this.d = imageView;
        imageView.setImageResource(2131230862);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        n9c.s(imageView, l8c.B9, null, PorterDuff.Mode.MULTIPLY);
        addView(imageView, mgf.d(40, -1.0f, 53, 0.0f, 0.0f, 6.0f, 0.0f));
    }

    public int getAccountNumber() {
        return this.f;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.b == null) {
            n9c.W(this.a, l8c.A9, null);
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
                float M = cn.M(196.0f);
                if (imageView != null) {
                    i3 = 50;
                } else {
                    i3 = 0;
                }
                float M2 = cn.M(i3 + 69);
                p5b p5bVar = this.a;
                float measureText = p5bVar.getTextPaint().measureText(p5bVar.getText().toString());
                if (textView != null) {
                    f = j19.e(textView, textView.getPaint());
                } else {
                    f = 0.0f;
                }
                super.onMeasure(View.MeasureSpec.makeMeasureSpec((int) Math.max(M, Math.max(measureText, f) + M2), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(cn.M(56.0f), 1073741824));
                return;
            }
            super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(cn.M(56.0f), 1073741824));
            return;
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(cn.M(56.0f), 1073741824));
    }

    public void setObject(TLObject tLObject) {
        String str;
        boolean z = tLObject instanceof TLRPC.User;
        yg0 yg0Var = this.c;
        TextView textView = this.b;
        le0 le0Var = this.e;
        if (z) {
            TLRPC.User user = (TLRPC.User) tLObject;
            le0Var.q(user);
            textView.setText(j03.m(0, user.first_name, user.last_name));
            yg0Var.g(user, le0Var);
            return;
        }
        TLRPC.Chat chat = (TLRPC.Chat) tLObject;
        le0Var.p(chat);
        if (chat == null) {
            str = "";
        } else {
            str = chat.title;
        }
        textView.setText(str);
        yg0Var.g(chat, le0Var);
    }
}
