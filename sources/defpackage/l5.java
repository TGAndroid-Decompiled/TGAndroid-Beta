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
    public final qoa a;
    public final TextView b;
    public final de0 c;
    public final ImageView d;
    public final rb0 e;
    public int f;

    public l5(Activity activity, boolean z) {
        super(activity);
        setMinimumWidth(gl.M(196.0f));
        rb0 rb0Var = new rb0((kqb) null);
        this.e = rb0Var;
        rb0Var.s(gl.M(12.0f));
        de0 de0Var = new de0(activity);
        this.c = de0Var;
        de0Var.setRoundRadius(gl.M(18.0f));
        addView(de0Var, que.d(36, 36.0f, 51, 10.0f, 10.0f, 0.0f, 0.0f));
        qoa qoaVar = new qoa(activity);
        this.a = qoaVar;
        qoaVar.setTextSize(15);
        qoaVar.setTypeface(gl.o());
        qoaVar.setEllipsizeByGradient(true);
        qoaVar.setMaxLines(1);
        qoaVar.setGravity(19);
        if (z) {
            addView(qoaVar, que.d(-2, -2.0f, 51, 61.0f, 7.0f, 8.0f, 0.0f));
            nrb.W(qoaVar, pqb.eh, null);
            qoaVar.l(sc6.M0(2131743030, null), false);
            TextView textView = new TextView(activity);
            this.b = textView;
            nrb.X(textView, pqb.fh, null);
            km8.w(textView, 1, 15.0f, 1, 1);
            textView.setSingleLine(true);
            textView.setMaxWidth(gl.M(320.0f));
            textView.setGravity(51);
            textView.setEllipsize(TextUtils.TruncateAt.END);
            addView(textView, que.d(-2, -2.0f, 51, 61.0f, 27.0f, 8.0f, 0.0f));
            return;
        }
        addView(qoaVar, que.d(-1, -1.0f, 51, 61.0f, 0.0f, 52.0f, 0.0f));
        nrb.W(qoaVar, pqb.E8, null);
        ImageView imageView = new ImageView(activity);
        this.d = imageView;
        imageView.setImageResource(2131230862);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        nrb.s(imageView, pqb.H9, null, PorterDuff.Mode.MULTIPLY);
        addView(imageView, que.d(40, -1.0f, 53, 0.0f, 0.0f, 6.0f, 0.0f));
    }

    public int getAccountNumber() {
        return this.f;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.b == null) {
            nrb.W(this.a, pqb.G9, null);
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
                float M = gl.M(196.0f);
                if (imageView != null) {
                    i3 = 50;
                } else {
                    i3 = 0;
                }
                float M2 = gl.M(i3 + 69);
                qoa qoaVar = this.a;
                float measureText = qoaVar.getTextPaint().measureText(qoaVar.getText().toString());
                if (textView != null) {
                    f = textView.getPaint().measureText(textView.getText().toString());
                } else {
                    f = 0.0f;
                }
                super.onMeasure(View.MeasureSpec.makeMeasureSpec((int) Math.max(M, Math.max(measureText, f) + M2), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(gl.M(56.0f), 1073741824));
                return;
            }
            super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(gl.M(56.0f), 1073741824));
            return;
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(gl.M(56.0f), 1073741824));
    }

    public void setObject(TLObject tLObject) {
        String str;
        boolean z = tLObject instanceof TLRPC.User;
        de0 de0Var = this.c;
        TextView textView = this.b;
        rb0 rb0Var = this.e;
        if (z) {
            TLRPC.User user = (TLRPC.User) tLObject;
            rb0Var.q(user);
            textView.setText(uv2.m(0, user.first_name, user.last_name));
            de0Var.g(user, rb0Var);
            return;
        }
        TLRPC.Chat chat = (TLRPC.Chat) tLObject;
        rb0Var.p(chat);
        if (chat == null) {
            str = "";
        } else {
            str = chat.title;
        }
        textView.setText(str);
        de0Var.g(chat, rb0Var);
    }
}
