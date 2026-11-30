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
    public final xpa a;
    public final TextView b;
    public final de0 c;
    public final ImageView d;
    public final rb0 e;
    public int f;

    public l5(Activity activity, boolean z) {
        super(activity);
        setMinimumWidth(hl.M(196.0f));
        rb0 rb0Var = new rb0((trb) null);
        this.e = rb0Var;
        rb0Var.s(hl.M(12.0f));
        de0 de0Var = new de0(activity);
        this.c = de0Var;
        de0Var.setRoundRadius(hl.M(18.0f));
        addView(de0Var, rwe.d(36, 36.0f, 51, 10.0f, 10.0f, 0.0f, 0.0f));
        xpa xpaVar = new xpa(activity);
        this.a = xpaVar;
        xpaVar.setTextSize(15);
        xpaVar.setTypeface(hl.o());
        xpaVar.setEllipsizeByGradient(true);
        xpaVar.setMaxLines(1);
        xpaVar.setGravity(19);
        if (z) {
            addView(xpaVar, rwe.d(-2, -2.0f, 51, 61.0f, 7.0f, 8.0f, 0.0f));
            vsb.W(xpaVar, xrb.eh, null);
            xpaVar.l(xd6.M0(2131743030, null), false);
            TextView textView = new TextView(activity);
            this.b = textView;
            vsb.X(textView, xrb.fh, null);
            tn8.w(textView, 1, 15.0f, 1, 1);
            textView.setSingleLine(true);
            textView.setMaxWidth(hl.M(320.0f));
            textView.setGravity(51);
            textView.setEllipsize(TextUtils.TruncateAt.END);
            addView(textView, rwe.d(-2, -2.0f, 51, 61.0f, 27.0f, 8.0f, 0.0f));
            return;
        }
        addView(xpaVar, rwe.d(-1, -1.0f, 51, 61.0f, 0.0f, 52.0f, 0.0f));
        vsb.W(xpaVar, xrb.E8, null);
        ImageView imageView = new ImageView(activity);
        this.d = imageView;
        imageView.setImageResource(2131230862);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        vsb.s(imageView, xrb.H9, null, PorterDuff.Mode.MULTIPLY);
        addView(imageView, rwe.d(40, -1.0f, 53, 0.0f, 0.0f, 6.0f, 0.0f));
    }

    public int getAccountNumber() {
        return this.f;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.b == null) {
            vsb.W(this.a, xrb.G9, null);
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
                float M = hl.M(196.0f);
                if (imageView != null) {
                    i3 = 50;
                } else {
                    i3 = 0;
                }
                float M2 = hl.M(i3 + 69);
                xpa xpaVar = this.a;
                float measureText = xpaVar.getTextPaint().measureText(xpaVar.getText().toString());
                if (textView != null) {
                    f = textView.getPaint().measureText(textView.getText().toString());
                } else {
                    f = 0.0f;
                }
                super.onMeasure(View.MeasureSpec.makeMeasureSpec((int) Math.max(M, Math.max(measureText, f) + M2), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(hl.M(56.0f), 1073741824));
                return;
            }
            super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(hl.M(56.0f), 1073741824));
            return;
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(hl.M(56.0f), 1073741824));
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
            textView.setText(wv2.m(0, user.first_name, user.last_name));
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
