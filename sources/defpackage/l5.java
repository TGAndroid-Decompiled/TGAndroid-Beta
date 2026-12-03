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
    public final tra a;
    public final TextView b;
    public final af0 c;
    public final ImageView d;
    public final oc0 e;
    public int f;

    public l5(Activity activity, boolean z) {
        super(activity);
        setMinimumWidth(ol.M(196.0f));
        oc0 oc0Var = new oc0((rtb) null);
        this.e = oc0Var;
        oc0Var.s(ol.M(12.0f));
        af0 af0Var = new af0(activity);
        this.c = af0Var;
        af0Var.setRoundRadius(ol.M(18.0f));
        addView(af0Var, sye.d(36, 36.0f, 51, 10.0f, 10.0f, 0.0f, 0.0f));
        tra traVar = new tra(activity);
        this.a = traVar;
        traVar.setTextSize(15);
        traVar.setTypeface(ol.o());
        traVar.setEllipsizeByGradient(true);
        traVar.setMaxLines(1);
        traVar.setGravity(19);
        if (z) {
            addView(traVar, sye.d(-2, -2.0f, 51, 61.0f, 7.0f, 8.0f, 0.0f));
            uub.W(traVar, wtb.eh, null);
            traVar.l(of6.M0(2131743024, null), false);
            TextView textView = new TextView(activity);
            this.b = textView;
            uub.X(textView, wtb.fh, null);
            np8.w(textView, 1, 15.0f, 1, 1);
            textView.setSingleLine(true);
            textView.setMaxWidth(ol.M(320.0f));
            textView.setGravity(51);
            textView.setEllipsize(TextUtils.TruncateAt.END);
            addView(textView, sye.d(-2, -2.0f, 51, 61.0f, 27.0f, 8.0f, 0.0f));
            return;
        }
        addView(traVar, sye.d(-1, -1.0f, 51, 61.0f, 0.0f, 52.0f, 0.0f));
        uub.W(traVar, wtb.E8, null);
        ImageView imageView = new ImageView(activity);
        this.d = imageView;
        imageView.setImageResource(2131230862);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        uub.s(imageView, wtb.H9, null, PorterDuff.Mode.MULTIPLY);
        addView(imageView, sye.d(40, -1.0f, 53, 0.0f, 0.0f, 6.0f, 0.0f));
    }

    public int getAccountNumber() {
        return this.f;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.b == null) {
            uub.W(this.a, wtb.G9, null);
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
                float M = ol.M(196.0f);
                if (imageView != null) {
                    i3 = 50;
                } else {
                    i3 = 0;
                }
                float M2 = ol.M(i3 + 69);
                tra traVar = this.a;
                float measureText = traVar.getTextPaint().measureText(traVar.getText().toString());
                if (textView != null) {
                    f = textView.getPaint().measureText(textView.getText().toString());
                } else {
                    f = 0.0f;
                }
                super.onMeasure(View.MeasureSpec.makeMeasureSpec((int) Math.max(M, Math.max(measureText, f) + M2), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(ol.M(56.0f), 1073741824));
                return;
            }
            super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(ol.M(56.0f), 1073741824));
            return;
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(ol.M(56.0f), 1073741824));
    }

    public void setObject(TLObject tLObject) {
        String str;
        boolean z = tLObject instanceof TLRPC.User;
        af0 af0Var = this.c;
        TextView textView = this.b;
        oc0 oc0Var = this.e;
        if (z) {
            TLRPC.User user = (TLRPC.User) tLObject;
            oc0Var.q(user);
            textView.setText(ix2.m(0, user.first_name, user.last_name));
            af0Var.g(user, oc0Var);
            return;
        }
        TLRPC.Chat chat = (TLRPC.Chat) tLObject;
        oc0Var.p(chat);
        if (chat == null) {
            str = "";
        } else {
            str = chat.title;
        }
        textView.setText(str);
        af0Var.g(chat, oc0Var);
    }
}
