package defpackage;

import android.app.Activity;
import android.graphics.PorterDuff;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import org.telegram.tgnet.TLObject;
public final class m5 extends FrameLayout {
    public final kpa a;
    public final TextView b;
    public final wf0 c;
    public final ImageView d;
    public final nd0 e;
    public int f;

    public m5(Activity activity, boolean z) {
        super(activity);
        setMinimumWidth(pm.M(196.0f));
        nd0 nd0Var = new nd0((wue) null);
        this.e = nd0Var;
        nd0Var.s(pm.M(12.0f));
        wf0 wf0Var = new wf0(activity);
        this.c = wf0Var;
        wf0Var.setRoundRadius(pm.M(18.0f));
        addView(wf0Var, g2i.d(36, 36.0f, 51, 10.0f, 10.0f, 0.0f, 0.0f));
        kpa kpaVar = new kpa(activity);
        this.a = kpaVar;
        kpaVar.setTextSize(15);
        kpaVar.setTypeface(pm.o());
        kpaVar.setEllipsizeByGradient(true);
        kpaVar.setMaxLines(1);
        kpaVar.setGravity(19);
        if (z) {
            addView(kpaVar, g2i.d(-2, -2.0f, 51, 61.0f, 7.0f, 8.0f, 0.0f));
            bwe.W(kpaVar, ave.Wg, null);
            kpaVar.l(rf6.M0(2131742794, null), false);
            TextView textView = new TextView(activity);
            this.b = textView;
            bwe.X(textView, ave.Xg, null);
            qp8.x(textView, 1, 15.0f, 1, 1);
            textView.setSingleLine(true);
            textView.setMaxWidth(pm.M(320.0f));
            textView.setGravity(51);
            textView.setEllipsize(TextUtils.TruncateAt.END);
            addView(textView, g2i.d(-2, -2.0f, 51, 61.0f, 27.0f, 8.0f, 0.0f));
            return;
        }
        addView(kpaVar, g2i.d(-1, -1.0f, 51, 61.0f, 0.0f, 52.0f, 0.0f));
        bwe.W(kpaVar, ave.y8, null);
        ImageView imageView = new ImageView(activity);
        this.d = imageView;
        imageView.setImageResource(2131230862);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        bwe.s(imageView, ave.B9, null, PorterDuff.Mode.MULTIPLY);
        addView(imageView, g2i.d(40, -1.0f, 53, 0.0f, 0.0f, 6.0f, 0.0f));
    }

    public int getAccountNumber() {
        return this.f;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.b == null) {
            bwe.W(this.a, ave.A9, null);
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
                float M = pm.M(196.0f);
                if (imageView != null) {
                    i3 = 50;
                } else {
                    i3 = 0;
                }
                float M2 = pm.M(i3 + 69);
                kpa kpaVar = this.a;
                float measureText = kpaVar.getTextPaint().measureText(kpaVar.getText().toString());
                if (textView != null) {
                    f = qp8.e(textView, textView.getPaint());
                } else {
                    f = 0.0f;
                }
                super.onMeasure(View.MeasureSpec.makeMeasureSpec((int) Math.max(M, Math.max(measureText, f) + M2), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(pm.M(56.0f), 1073741824));
                return;
            }
            super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(pm.M(56.0f), 1073741824));
            return;
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(pm.M(56.0f), 1073741824));
    }

    public void setObject(TLObject tLObject) {
        String str;
        boolean z = tLObject instanceof s8d;
        wf0 wf0Var = this.c;
        TextView textView = this.b;
        nd0 nd0Var = this.e;
        if (z) {
            s8d s8dVar = (s8d) tLObject;
            nd0Var.p(s8dVar);
            textView.setText(uv2.m(0, s8dVar.first_name, s8dVar.last_name));
            wf0Var.g(s8dVar, nd0Var);
            return;
        }
        iqb iqbVar = (iqb) tLObject;
        nd0Var.o(iqbVar);
        if (iqbVar == null) {
            str = "";
        } else {
            str = iqbVar.title;
        }
        textView.setText(str);
        wf0Var.g(iqbVar, nd0Var);
    }
}
