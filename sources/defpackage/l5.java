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
    public final ura a;
    public final TextView b;
    public final bf0 c;
    public final ImageView d;
    public final pc0 e;
    public int f;

    public l5(Activity activity, boolean z) {
        super(activity);
        setMinimumWidth(pl.M(196.0f));
        pc0 pc0Var = new pc0((stb) null);
        this.e = pc0Var;
        pc0Var.s(pl.M(12.0f));
        bf0 bf0Var = new bf0(activity);
        this.c = bf0Var;
        bf0Var.setRoundRadius(pl.M(18.0f));
        addView(bf0Var, sye.d(36, 36.0f, 51, 10.0f, 10.0f, 0.0f, 0.0f));
        ura uraVar = new ura(activity);
        this.a = uraVar;
        uraVar.setTextSize(15);
        uraVar.setTypeface(pl.o());
        uraVar.setEllipsizeByGradient(true);
        uraVar.setMaxLines(1);
        uraVar.setGravity(19);
        if (z) {
            addView(uraVar, sye.d(-2, -2.0f, 51, 61.0f, 7.0f, 8.0f, 0.0f));
            uub.W(uraVar, wtb.eh, null);
            uraVar.l(qf6.M0(2131743022, null), false);
            TextView textView = new TextView(activity);
            this.b = textView;
            uub.X(textView, wtb.fh, null);
            op8.w(textView, 1, 15.0f, 1, 1);
            textView.setSingleLine(true);
            textView.setMaxWidth(pl.M(320.0f));
            textView.setGravity(51);
            textView.setEllipsize(TextUtils.TruncateAt.END);
            addView(textView, sye.d(-2, -2.0f, 51, 61.0f, 27.0f, 8.0f, 0.0f));
            return;
        }
        addView(uraVar, sye.d(-1, -1.0f, 51, 61.0f, 0.0f, 52.0f, 0.0f));
        uub.W(uraVar, wtb.E8, null);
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
                float M = pl.M(196.0f);
                if (imageView != null) {
                    i3 = 50;
                } else {
                    i3 = 0;
                }
                float M2 = pl.M(i3 + 69);
                ura uraVar = this.a;
                float measureText = uraVar.getTextPaint().measureText(uraVar.getText().toString());
                if (textView != null) {
                    f = textView.getPaint().measureText(textView.getText().toString());
                } else {
                    f = 0.0f;
                }
                super.onMeasure(View.MeasureSpec.makeMeasureSpec((int) Math.max(M, Math.max(measureText, f) + M2), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(pl.M(56.0f), 1073741824));
                return;
            }
            super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(pl.M(56.0f), 1073741824));
            return;
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(pl.M(56.0f), 1073741824));
    }

    public void setObject(TLObject tLObject) {
        String str;
        boolean z = tLObject instanceof TLRPC.User;
        bf0 bf0Var = this.c;
        TextView textView = this.b;
        pc0 pc0Var = this.e;
        if (z) {
            TLRPC.User user = (TLRPC.User) tLObject;
            pc0Var.q(user);
            textView.setText(jx2.m(0, user.first_name, user.last_name));
            bf0Var.g(user, pc0Var);
            return;
        }
        TLRPC.Chat chat = (TLRPC.Chat) tLObject;
        pc0Var.p(chat);
        if (chat == null) {
            str = "";
        } else {
            str = chat.title;
        }
        textView.setText(str);
        bf0Var.g(chat, pc0Var);
    }
}
