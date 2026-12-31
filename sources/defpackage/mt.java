package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
public final class mt extends FrameLayout implements ss7 {
    public final int a;
    public final aa6 b;
    public final Runnable c;

    public mt(Context context, int i, wue wueVar, Runnable runnable, qb3 qb3Var) {
        super(context);
        int i2;
        this.a = i;
        this.c = runnable;
        uv2.r(i).B();
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        addView(linearLayout, g2i.e(-1, -2, 17));
        ImageView imageView = new ImageView(context);
        int M = pm.M(80.0f);
        int i3 = ave.E7;
        ShapeDrawable I = ave.I(M, ave.u0(i3, wueVar));
        xve M2 = bwe.M(i3);
        imageView.setBackground(I);
        bwe.j(imageView, I, M2, null, wueVar);
        imageView.setImageResource(2131231611);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        if (qb3Var != null) {
            i2 = 14;
        } else {
            i2 = 0;
        }
        linearLayout.addView(imageView, g2i.t(80, 80, 49, 0, i2, 0, 14));
        TextView textView = new TextView(context);
        textView.setTextSize(1, 20.0f);
        bwe.X(textView, ave.d5, wueVar);
        textView.setTypeface(pm.o());
        textView.setGravity(1);
        textView.setText(rf6.M0(2131754120, null));
        linearLayout.addView(textView, g2i.t(-1, -2, 1, 32, 0, 32, 9));
        aa6 aa6Var = new aa6(context, null);
        this.b = aa6Var;
        aa6Var.setTextSize(1, 14.0f);
        bwe.X(aa6Var, ave.t6, wueVar);
        aa6Var.setGravity(1);
        b();
        linearLayout.addView(aa6Var, g2i.t(-1, -2, 1, 32, 0, 32, 25));
        linearLayout.addView(a(2131232067, rf6.N0("ArchiveHintSection1"), rf6.N0("ArchiveHintSection1Info"), wueVar), g2i.t(-1, -2, 7, 32, 0, 32, 16));
        linearLayout.addView(a(2131232068, rf6.N0("ArchiveHintSection2"), rf6.N0("ArchiveHintSection2Info"), wueVar), g2i.t(-1, -2, 7, 32, 0, 32, 16));
        linearLayout.addView(a(2131232070, rf6.N0("ArchiveHintSection3"), rf6.N0("ArchiveHintSection3Info"), wueVar), g2i.t(-1, -2, 7, 32, 0, 32, 16));
        if (qb3Var != null) {
            k61 i4 = loa.i(24, wueVar, context, true);
            i4.i(rf6.N0("GotIt"), false, true);
            i4.setOnClickListener(new j1(qb3Var, (byte) 11));
            linearLayout.addView(i4, g2i.k(14.0f, 18.0f, 14.0f, 0.0f, -1, 48));
        }
    }

    public final FrameLayout a(int i, String str, String str2, wue wueVar) {
        FrameLayout frameLayout = new FrameLayout(getContext());
        ImageView imageView = new ImageView(getContext());
        int i2 = ave.d5;
        bwe.s(imageView, i2, wueVar, PorterDuff.Mode.SRC_ATOP);
        imageView.setImageResource(i);
        frameLayout.addView(imageView, g2i.d(24, 24.0f, 51, 0.0f, 8.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(1);
        TextView textView = new TextView(getContext());
        bwe.X(textView, i2, wueVar);
        textView.setTypeface(pm.o());
        textView.setTextSize(0, pm.M(14.0f));
        textView.setText(str);
        linearLayout.addView(textView, g2i.k(0.0f, 2.6f, 0.0f, 0.0f, -1, -2));
        TextView textView2 = new TextView(getContext());
        bwe.X(textView2, ave.t6, wueVar);
        textView2.setTextSize(0, pm.M(14.0f));
        textView2.setText(str2);
        linearLayout.addView(textView2, g2i.k(0.0f, 2.6f, 0.0f, 0.0f, -1, -2));
        frameLayout.addView(linearLayout, g2i.d(-1, -2.0f, 55, 41.0f, 0.0f, 0.0f, 0.0f));
        return frameLayout;
    }

    public final void b() {
        boolean z;
        String str;
        qyb qybVar = uv2.r(this.a).b0;
        if (qybVar != null) {
            z = qybVar.keep_archived_unmuted;
        } else {
            z = true;
        }
        if (z) {
            str = "ArchiveHintSubtitle";
        } else {
            str = "ArchiveHintSubtitleUnmutedMove";
        }
        String N0 = rf6.N0(str);
        int i = ave.Rc;
        SpannableStringBuilder S2 = pm.S2(N0, i, 0, this.c, null);
        SpannableString spannableString = new SpannableString(">");
        Drawable mutate = getContext().getResources().getDrawable(2131232074).mutate();
        mutate.setColorFilter(new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_IN));
        fn2 fn2Var = new fn2(0, mutate);
        fn2Var.a(i);
        fn2Var.c(pm.M(18.0f));
        fn2Var.I = pm.M(11.0f);
        fn2Var.r = -pm.M(5.0f);
        spannableString.setSpan(fn2Var, 0, spannableString.length(), 33);
        this.b.setText(pm.L2(S2, spannableString, ">"));
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ws7.m0) {
            b();
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ws7.f(this.a).b(this, ws7.m0);
        b();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ws7.f(this.a).n(this, ws7.m0);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(Math.min(pm.M(400.0f), View.MeasureSpec.getSize(i)), 1073741824), i2);
    }
}
