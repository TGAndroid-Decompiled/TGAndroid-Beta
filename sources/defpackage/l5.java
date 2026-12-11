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
    public final kua a;
    public final TextView b;
    public final lf0 c;
    public final ImageView d;
    public final zc0 e;
    public int f;

    public l5(Activity activity, boolean z) {
        super(activity);
        setMinimumWidth(am.M(196.0f));
        zc0 zc0Var = new zc0((ewb) null);
        this.e = zc0Var;
        zc0Var.s(am.M(12.0f));
        lf0 lf0Var = new lf0(activity);
        this.c = lf0Var;
        lf0Var.setRoundRadius(am.M(18.0f));
        addView(lf0Var, b1f.d(36, 36.0f, 51, 10.0f, 10.0f, 0.0f, 0.0f));
        kua kuaVar = new kua(activity);
        this.a = kuaVar;
        kuaVar.setTextSize(15);
        kuaVar.setTypeface(am.o());
        kuaVar.setEllipsizeByGradient(true);
        kuaVar.setMaxLines(1);
        kuaVar.setGravity(19);
        if (z) {
            addView(kuaVar, b1f.d(-2, -2.0f, 51, 61.0f, 7.0f, 8.0f, 0.0f));
            hxb.W(kuaVar, jwb.ch, null);
            kuaVar.l(jh6.M0(2131742957, null), false);
            TextView textView = new TextView(activity);
            this.b = textView;
            hxb.X(textView, jwb.dh, null);
            zr8.w(textView, 1, 15.0f, 1, 1);
            textView.setSingleLine(true);
            textView.setMaxWidth(am.M(320.0f));
            textView.setGravity(51);
            textView.setEllipsize(TextUtils.TruncateAt.END);
            addView(textView, b1f.d(-2, -2.0f, 51, 61.0f, 27.0f, 8.0f, 0.0f));
            return;
        }
        addView(kuaVar, b1f.d(-1, -1.0f, 51, 61.0f, 0.0f, 52.0f, 0.0f));
        hxb.W(kuaVar, jwb.E8, null);
        ImageView imageView = new ImageView(activity);
        this.d = imageView;
        imageView.setImageResource(2131230862);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        hxb.s(imageView, jwb.H9, null, PorterDuff.Mode.MULTIPLY);
        addView(imageView, b1f.d(40, -1.0f, 53, 0.0f, 0.0f, 6.0f, 0.0f));
    }

    public int getAccountNumber() {
        return this.f;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.b == null) {
            hxb.W(this.a, jwb.G9, null);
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
                float M = am.M(196.0f);
                if (imageView != null) {
                    i3 = 50;
                } else {
                    i3 = 0;
                }
                float M2 = am.M(i3 + 69);
                kua kuaVar = this.a;
                float measureText = kuaVar.getTextPaint().measureText(kuaVar.getText().toString());
                if (textView != null) {
                    f = textView.getPaint().measureText(textView.getText().toString());
                } else {
                    f = 0.0f;
                }
                super.onMeasure(View.MeasureSpec.makeMeasureSpec((int) Math.max(M, Math.max(measureText, f) + M2), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(am.M(56.0f), 1073741824));
                return;
            }
            super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(am.M(56.0f), 1073741824));
            return;
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(am.M(56.0f), 1073741824));
    }

    public void setObject(TLObject tLObject) {
        String str;
        boolean z = tLObject instanceof TLRPC.User;
        lf0 lf0Var = this.c;
        TextView textView = this.b;
        zc0 zc0Var = this.e;
        if (z) {
            TLRPC.User user = (TLRPC.User) tLObject;
            zc0Var.q(user);
            textView.setText(px2.m(0, user.first_name, user.last_name));
            lf0Var.g(user, zc0Var);
            return;
        }
        TLRPC.Chat chat = (TLRPC.Chat) tLObject;
        zc0Var.p(chat);
        if (chat == null) {
            str = "";
        } else {
            str = chat.title;
        }
        textView.setText(str);
        lf0Var.g(chat, zc0Var);
    }
}
