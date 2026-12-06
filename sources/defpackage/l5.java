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
    public final tta a;
    public final TextView b;
    public final gf0 c;
    public final ImageView d;
    public final uc0 e;
    public int f;

    public l5(Activity activity, boolean z) {
        super(activity);
        setMinimumWidth(ul.M(196.0f));
        uc0 uc0Var = new uc0((nvb) null);
        this.e = uc0Var;
        uc0Var.s(ul.M(12.0f));
        gf0 gf0Var = new gf0(activity);
        this.c = gf0Var;
        gf0Var.setRoundRadius(ul.M(18.0f));
        addView(gf0Var, n0f.d(36, 36.0f, 51, 10.0f, 10.0f, 0.0f, 0.0f));
        tta ttaVar = new tta(activity);
        this.a = ttaVar;
        ttaVar.setTextSize(15);
        ttaVar.setTypeface(ul.o());
        ttaVar.setEllipsizeByGradient(true);
        ttaVar.setMaxLines(1);
        ttaVar.setGravity(19);
        if (z) {
            addView(ttaVar, n0f.d(-2, -2.0f, 51, 61.0f, 7.0f, 8.0f, 0.0f));
            qwb.W(ttaVar, svb.ch, null);
            ttaVar.l(fg6.M0(2131742980, null), false);
            TextView textView = new TextView(activity);
            this.b = textView;
            qwb.X(textView, svb.dh, null);
            er8.w(textView, 1, 15.0f, 1, 1);
            textView.setSingleLine(true);
            textView.setMaxWidth(ul.M(320.0f));
            textView.setGravity(51);
            textView.setEllipsize(TextUtils.TruncateAt.END);
            addView(textView, n0f.d(-2, -2.0f, 51, 61.0f, 27.0f, 8.0f, 0.0f));
            return;
        }
        addView(ttaVar, n0f.d(-1, -1.0f, 51, 61.0f, 0.0f, 52.0f, 0.0f));
        qwb.W(ttaVar, svb.E8, null);
        ImageView imageView = new ImageView(activity);
        this.d = imageView;
        imageView.setImageResource(2131230862);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        qwb.s(imageView, svb.H9, null, PorterDuff.Mode.MULTIPLY);
        addView(imageView, n0f.d(40, -1.0f, 53, 0.0f, 0.0f, 6.0f, 0.0f));
    }

    public int getAccountNumber() {
        return this.f;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.b == null) {
            qwb.W(this.a, svb.G9, null);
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
                float M = ul.M(196.0f);
                if (imageView != null) {
                    i3 = 50;
                } else {
                    i3 = 0;
                }
                float M2 = ul.M(i3 + 69);
                tta ttaVar = this.a;
                float measureText = ttaVar.getTextPaint().measureText(ttaVar.getText().toString());
                if (textView != null) {
                    f = textView.getPaint().measureText(textView.getText().toString());
                } else {
                    f = 0.0f;
                }
                super.onMeasure(View.MeasureSpec.makeMeasureSpec((int) Math.max(M, Math.max(measureText, f) + M2), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(ul.M(56.0f), 1073741824));
                return;
            }
            super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(ul.M(56.0f), 1073741824));
            return;
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(ul.M(56.0f), 1073741824));
    }

    public void setObject(TLObject tLObject) {
        String str;
        boolean z = tLObject instanceof TLRPC.User;
        gf0 gf0Var = this.c;
        TextView textView = this.b;
        uc0 uc0Var = this.e;
        if (z) {
            TLRPC.User user = (TLRPC.User) tLObject;
            uc0Var.q(user);
            textView.setText(nx2.m(0, user.first_name, user.last_name));
            gf0Var.g(user, uc0Var);
            return;
        }
        TLRPC.Chat chat = (TLRPC.Chat) tLObject;
        uc0Var.p(chat);
        if (chat == null) {
            str = "";
        } else {
            str = chat.title;
        }
        textView.setText(str);
        gf0Var.g(chat, uc0Var);
    }
}
