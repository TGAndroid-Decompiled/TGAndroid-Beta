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
    public final yoa a;
    public final TextView b;
    public final df0 c;
    public final ImageView d;
    public final rc0 e;
    public int f;

    public l5(Activity activity, boolean z) {
        super(activity);
        setMinimumWidth(hm.L(196.0f));
        rc0 rc0Var = new rc0((wqb) null);
        this.e = rc0Var;
        rc0Var.s(hm.L(12.0f));
        df0 df0Var = new df0(activity);
        this.c = df0Var;
        df0Var.setRoundRadius(hm.L(18.0f));
        addView(df0Var, dve.d(36, 36.0f, 51, 10.0f, 10.0f, 0.0f, 0.0f));
        yoa yoaVar = new yoa(activity);
        this.a = yoaVar;
        yoaVar.setTextSize(15);
        yoaVar.setTypeface(hm.o());
        yoaVar.setEllipsizeByGradient(true);
        yoaVar.setMaxLines(1);
        yoaVar.setGravity(19);
        if (z) {
            addView(yoaVar, dve.d(-2, -2.0f, 51, 61.0f, 7.0f, 8.0f, 0.0f));
            asb.W(yoaVar, brb.eh, null);
            yoaVar.l(nd6.M0(2131743006, null), false);
            TextView textView = new TextView(activity);
            this.b = textView;
            asb.X(textView, brb.fh, null);
            um8.w(textView, 1, 15.0f, 1, 1);
            textView.setSingleLine(true);
            textView.setMaxWidth(hm.L(320.0f));
            textView.setGravity(51);
            textView.setEllipsize(TextUtils.TruncateAt.END);
            addView(textView, dve.d(-2, -2.0f, 51, 61.0f, 27.0f, 8.0f, 0.0f));
            return;
        }
        addView(yoaVar, dve.d(-1, -1.0f, 51, 61.0f, 0.0f, 52.0f, 0.0f));
        asb.W(yoaVar, brb.E8, null);
        ImageView imageView = new ImageView(activity);
        this.d = imageView;
        imageView.setImageResource(2131230862);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        asb.s(imageView, brb.H9, null, PorterDuff.Mode.MULTIPLY);
        addView(imageView, dve.d(40, -1.0f, 53, 0.0f, 0.0f, 6.0f, 0.0f));
    }

    public int getAccountNumber() {
        return this.f;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.b == null) {
            asb.W(this.a, brb.G9, null);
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
                float L = hm.L(196.0f);
                if (imageView != null) {
                    i3 = 50;
                } else {
                    i3 = 0;
                }
                float L2 = hm.L(i3 + 69);
                yoa yoaVar = this.a;
                float measureText = yoaVar.getTextPaint().measureText(yoaVar.getText().toString());
                if (textView != null) {
                    f = textView.getPaint().measureText(textView.getText().toString());
                } else {
                    f = 0.0f;
                }
                super.onMeasure(View.MeasureSpec.makeMeasureSpec((int) Math.max(L, Math.max(measureText, f) + L2), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(hm.L(56.0f), 1073741824));
                return;
            }
            super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(hm.L(56.0f), 1073741824));
            return;
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(hm.L(56.0f), 1073741824));
    }

    public void setObject(TLObject tLObject) {
        String str;
        boolean z = tLObject instanceof TLRPC.User;
        df0 df0Var = this.c;
        TextView textView = this.b;
        rc0 rc0Var = this.e;
        if (z) {
            TLRPC.User user = (TLRPC.User) tLObject;
            rc0Var.q(user);
            textView.setText(rw2.m(0, user.first_name, user.last_name));
            df0Var.g(user, rc0Var);
            return;
        }
        TLRPC.Chat chat = (TLRPC.Chat) tLObject;
        rc0Var.p(chat);
        if (chat == null) {
            str = "";
        } else {
            str = chat.title;
        }
        textView.setText(str);
        df0Var.g(chat, rc0Var);
    }
}
