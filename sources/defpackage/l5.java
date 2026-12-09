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
    public final qua a;
    public final TextView b;
    public final lf0 c;
    public final ImageView d;
    public final zc0 e;
    public int f;

    public l5(Activity activity, boolean z) {
        super(activity);
        setMinimumWidth(bm.M(196.0f));
        zc0 zc0Var = new zc0((iwb) null);
        this.e = zc0Var;
        zc0Var.s(bm.M(12.0f));
        lf0 lf0Var = new lf0(activity);
        this.c = lf0Var;
        lf0Var.setRoundRadius(bm.M(18.0f));
        addView(lf0Var, k1f.d(36, 36.0f, 51, 10.0f, 10.0f, 0.0f, 0.0f));
        qua quaVar = new qua(activity);
        this.a = quaVar;
        quaVar.setTextSize(15);
        quaVar.setTypeface(bm.o());
        quaVar.setEllipsizeByGradient(true);
        quaVar.setMaxLines(1);
        quaVar.setGravity(19);
        if (z) {
            addView(quaVar, k1f.d(-2, -2.0f, 51, 61.0f, 7.0f, 8.0f, 0.0f));
            lxb.W(quaVar, nwb.ch, null);
            quaVar.l(kh6.M0(2131742971, null), false);
            TextView textView = new TextView(activity);
            this.b = textView;
            lxb.X(textView, nwb.dh, null);
            js8.w(textView, 1, 15.0f, 1, 1);
            textView.setSingleLine(true);
            textView.setMaxWidth(bm.M(320.0f));
            textView.setGravity(51);
            textView.setEllipsize(TextUtils.TruncateAt.END);
            addView(textView, k1f.d(-2, -2.0f, 51, 61.0f, 27.0f, 8.0f, 0.0f));
            return;
        }
        addView(quaVar, k1f.d(-1, -1.0f, 51, 61.0f, 0.0f, 52.0f, 0.0f));
        lxb.W(quaVar, nwb.E8, null);
        ImageView imageView = new ImageView(activity);
        this.d = imageView;
        imageView.setImageResource(2131230862);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        lxb.s(imageView, nwb.H9, null, PorterDuff.Mode.MULTIPLY);
        addView(imageView, k1f.d(40, -1.0f, 53, 0.0f, 0.0f, 6.0f, 0.0f));
    }

    public int getAccountNumber() {
        return this.f;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.b == null) {
            lxb.W(this.a, nwb.G9, null);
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
                float M = bm.M(196.0f);
                if (imageView != null) {
                    i3 = 50;
                } else {
                    i3 = 0;
                }
                float M2 = bm.M(i3 + 69);
                qua quaVar = this.a;
                float measureText = quaVar.getTextPaint().measureText(quaVar.getText().toString());
                if (textView != null) {
                    f = textView.getPaint().measureText(textView.getText().toString());
                } else {
                    f = 0.0f;
                }
                super.onMeasure(View.MeasureSpec.makeMeasureSpec((int) Math.max(M, Math.max(measureText, f) + M2), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(bm.M(56.0f), 1073741824));
                return;
            }
            super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(bm.M(56.0f), 1073741824));
            return;
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(bm.M(56.0f), 1073741824));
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
            textView.setText(sx2.m(0, user.first_name, user.last_name));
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
