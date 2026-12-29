package defpackage;

import android.content.Context;
import android.graphics.Typeface;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
public final class i41 extends k31 {
    public final lc9 a;
    public final vo b;
    public final vo c;
    public final LinearLayout d;
    public final int e;
    public TextView f;

    public i41(Context context, ule uleVar) {
        super(context, uleVar);
        int i = yle.qj;
        this.e = getThemedColor(i);
        setBackground(getThemedColor(yle.oj));
        ?? imageView = new ImageView(context);
        this.a = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        addView((View) imageView, euh.h(56.0f, 48.0f, 8388627));
        getThemedColor(i);
        getThemedColor(yle.pj);
        LinearLayout linearLayout = new LinearLayout(context);
        this.d = linearLayout;
        linearLayout.setOrientation(1);
        addView(linearLayout, euh.i(-1.0f, -2.0f, 8388627, 52.0f, 8.0f, 8.0f, 8.0f));
        vo voVar = new vo(context, true, true, true);
        this.b = voVar;
        voVar.setPadding(nm.M(4.0f), 0, nm.M(4.0f), 0);
        ane.U(voVar, i, uleVar);
        voVar.setTextSize(nm.M(14.0f));
        voVar.setTypeface(nm.o());
        voVar.setEllipsizeByGradient(true);
        linearLayout.addView(voVar, euh.o(-1, 20));
        vo voVar2 = new vo(context, true, true, true);
        this.c = voVar2;
        voVar2.setPadding(nm.M(4.0f), 0, nm.M(4.0f), 0);
        ane.U(voVar2, i, uleVar);
        voVar2.setTypeface(Typeface.SANS_SERIF);
        voVar2.setTextSize(nm.M(13.0f));
        voVar2.setEllipsizeByGradient(true);
        linearLayout.addView(voVar2, euh.o(-1, 18));
    }

    @Override
    public CharSequence getAccessibilityText() {
        return ((Object) this.b.getText()) + ".\n" + ((Object) this.c.getText());
    }

    @Override
    public final void onShow() {
        super.onShow();
        this.a.d();
    }

    public void setMultilineTitle(CharSequence charSequence) {
        TextView textView = this.f;
        vo voVar = this.b;
        if (textView == null) {
            TextView textView2 = new TextView(getContext());
            this.f = textView2;
            textView2.setPadding(nm.M(4.0f), 0, nm.M(4.0f), nm.M(1.0f));
            this.f.setTextColor(this.e);
            this.f.setTextSize(1, 14.0f);
            this.f.setTypeface(nm.o());
            this.d.addView(this.f, 0, euh.o(-1, -2));
            voVar.setVisibility(8);
        }
        voVar.c(charSequence, false, true);
        this.f.setText(charSequence);
    }
}
