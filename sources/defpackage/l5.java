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
    public final ara a;
    public final TextView b;
    public final ne0 c;
    public final ImageView d;
    public final bc0 e;
    public int f;

    public l5(Activity activity, boolean z) {
        super(activity);
        setMinimumWidth(gl.M(196.0f));
        bc0 bc0Var = new bc0((vsb) null);
        this.e = bc0Var;
        bc0Var.s(gl.M(12.0f));
        ne0 ne0Var = new ne0(activity);
        this.c = ne0Var;
        ne0Var.setRoundRadius(gl.M(18.0f));
        addView(ne0Var, rxe.d(36, 36.0f, 51, 10.0f, 10.0f, 0.0f, 0.0f));
        ara araVar = new ara(activity);
        this.a = araVar;
        araVar.setTextSize(15);
        araVar.setTypeface(gl.o());
        araVar.setEllipsizeByGradient(true);
        araVar.setMaxLines(1);
        araVar.setGravity(19);
        if (z) {
            addView(araVar, rxe.d(-2, -2.0f, 51, 61.0f, 7.0f, 8.0f, 0.0f));
            xtb.W(araVar, zsb.eh, null);
            araVar.l(ue6.M0(2131743030, null), false);
            TextView textView = new TextView(activity);
            this.b = textView;
            xtb.X(textView, zsb.fh, null);
            vo8.w(textView, 1, 15.0f, 1, 1);
            textView.setSingleLine(true);
            textView.setMaxWidth(gl.M(320.0f));
            textView.setGravity(51);
            textView.setEllipsize(TextUtils.TruncateAt.END);
            addView(textView, rxe.d(-2, -2.0f, 51, 61.0f, 27.0f, 8.0f, 0.0f));
            return;
        }
        addView(araVar, rxe.d(-1, -1.0f, 51, 61.0f, 0.0f, 52.0f, 0.0f));
        xtb.W(araVar, zsb.E8, null);
        ImageView imageView = new ImageView(activity);
        this.d = imageView;
        imageView.setImageResource(2131230862);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        xtb.s(imageView, zsb.H9, null, PorterDuff.Mode.MULTIPLY);
        addView(imageView, rxe.d(40, -1.0f, 53, 0.0f, 0.0f, 6.0f, 0.0f));
    }

    public int getAccountNumber() {
        return this.f;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.b == null) {
            xtb.W(this.a, zsb.G9, null);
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
                ara araVar = this.a;
                float measureText = araVar.getTextPaint().measureText(araVar.getText().toString());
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
        ne0 ne0Var = this.c;
        TextView textView = this.b;
        bc0 bc0Var = this.e;
        if (z) {
            TLRPC.User user = (TLRPC.User) tLObject;
            bc0Var.q(user);
            textView.setText(pw2.m(0, user.first_name, user.last_name));
            ne0Var.g(user, bc0Var);
            return;
        }
        TLRPC.Chat chat = (TLRPC.Chat) tLObject;
        bc0Var.p(chat);
        if (chat == null) {
            str = "";
        } else {
            str = chat.title;
        }
        textView.setText(str);
        ne0Var.g(chat, bc0Var);
    }
}
