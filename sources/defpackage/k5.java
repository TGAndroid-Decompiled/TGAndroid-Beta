package defpackage;

import android.app.Activity;
import android.graphics.PorterDuff;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import org.telegram.tgnet.TLObject;
public final class k5 extends FrameLayout {
    public final bwa a;
    public final TextView b;
    public final cg0 c;
    public final ImageView d;
    public final sd0 e;
    public int f;

    public k5(Activity activity, boolean z) {
        super(activity);
        setMinimumWidth(nm.M(196.0f));
        sd0 sd0Var = new sd0((ule) null);
        this.e = sd0Var;
        sd0Var.s(nm.M(12.0f));
        cg0 cg0Var = new cg0(activity);
        this.c = cg0Var;
        cg0Var.setRoundRadius(nm.M(18.0f));
        addView(cg0Var, euh.d(36, 36.0f, 51, 10.0f, 10.0f, 0.0f, 0.0f));
        bwa bwaVar = new bwa(activity);
        this.a = bwaVar;
        bwaVar.setTextSize(15);
        bwaVar.setTypeface(nm.o());
        bwaVar.setEllipsizeByGradient(true);
        bwaVar.setMaxLines(1);
        bwaVar.setGravity(19);
        if (z) {
            addView(bwaVar, euh.d(-2, -2.0f, 51, 61.0f, 7.0f, 8.0f, 0.0f));
            ane.W(bwaVar, yle.Wg, null);
            bwaVar.l(fj6.M0(2131742796, null), false);
            TextView textView = new TextView(activity);
            this.b = textView;
            ane.X(textView, yle.Xg, null);
            nu8.x(textView, 1, 15.0f, 1, 1);
            textView.setSingleLine(true);
            textView.setMaxWidth(nm.M(320.0f));
            textView.setGravity(51);
            textView.setEllipsize(TextUtils.TruncateAt.END);
            addView(textView, euh.d(-2, -2.0f, 51, 61.0f, 27.0f, 8.0f, 0.0f));
            return;
        }
        addView(bwaVar, euh.d(-1, -1.0f, 51, 61.0f, 0.0f, 52.0f, 0.0f));
        ane.W(bwaVar, yle.y8, null);
        ImageView imageView = new ImageView(activity);
        this.d = imageView;
        imageView.setImageResource(2131230862);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        ane.s(imageView, yle.B9, null, PorterDuff.Mode.MULTIPLY);
        addView(imageView, euh.d(40, -1.0f, 53, 0.0f, 0.0f, 6.0f, 0.0f));
    }

    public int getAccountNumber() {
        return this.f;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.b == null) {
            ane.W(this.a, yle.A9, null);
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
                float M = nm.M(196.0f);
                if (imageView != null) {
                    i3 = 50;
                } else {
                    i3 = 0;
                }
                float M2 = nm.M(i3 + 69);
                bwa bwaVar = this.a;
                float measureText = bwaVar.getTextPaint().measureText(bwaVar.getText().toString());
                if (textView != null) {
                    f = nu8.e(textView, textView.getPaint());
                } else {
                    f = 0.0f;
                }
                super.onMeasure(View.MeasureSpec.makeMeasureSpec((int) Math.max(M, Math.max(measureText, f) + M2), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(nm.M(56.0f), 1073741824));
                return;
            }
            super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(nm.M(56.0f), 1073741824));
            return;
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(nm.M(56.0f), 1073741824));
    }

    public void setObject(TLObject tLObject) {
        String str;
        boolean z = tLObject instanceof k2d;
        cg0 cg0Var = this.c;
        TextView textView = this.b;
        sd0 sd0Var = this.e;
        if (z) {
            k2d k2dVar = (k2d) tLObject;
            sd0Var.p(k2dVar);
            textView.setText(jx2.m(0, k2dVar.first_name, k2dVar.last_name));
            cg0Var.g(k2dVar, sd0Var);
            return;
        }
        bxb bxbVar = (bxb) tLObject;
        sd0Var.o(bxbVar);
        if (bxbVar == null) {
            str = "";
        } else {
            str = bxbVar.title;
        }
        textView.setText(str);
        cg0Var.g(bxbVar, sd0Var);
    }
}
