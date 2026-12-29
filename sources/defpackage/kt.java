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
public final class kt extends FrameLayout implements ax7 {
    public final int a;
    public final od6 b;
    public final Runnable c;

    public kt(Context context, int i, ule uleVar, Runnable runnable, fd3 fd3Var) {
        super(context);
        int i2;
        this.a = i;
        this.c = runnable;
        jx2.r(i).B();
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        addView(linearLayout, euh.e(-1, -2, 17));
        ImageView imageView = new ImageView(context);
        int M = nm.M(80.0f);
        int i3 = yle.E7;
        ShapeDrawable I = yle.I(M, yle.u0(i3, uleVar));
        wme M2 = ane.M(i3);
        imageView.setBackground(I);
        ane.j(imageView, I, M2, null, uleVar);
        imageView.setImageResource(2131231611);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        if (fd3Var != null) {
            i2 = 14;
        } else {
            i2 = 0;
        }
        linearLayout.addView(imageView, euh.t(80, 80, 49, 0, i2, 0, 14));
        TextView textView = new TextView(context);
        textView.setTextSize(1, 20.0f);
        ane.X(textView, yle.d5, uleVar);
        textView.setTypeface(nm.o());
        textView.setGravity(1);
        textView.setText(fj6.M0(2131754120, null));
        linearLayout.addView(textView, euh.t(-1, -2, 1, 32, 0, 32, 9));
        od6 od6Var = new od6(context, null);
        this.b = od6Var;
        od6Var.setTextSize(1, 14.0f);
        ane.X(od6Var, yle.t6, uleVar);
        od6Var.setGravity(1);
        b();
        linearLayout.addView(od6Var, euh.t(-1, -2, 1, 32, 0, 32, 25));
        linearLayout.addView(a(2131232067, fj6.N0("ArchiveHintSection1"), fj6.N0("ArchiveHintSection1Info"), uleVar), euh.t(-1, -2, 7, 32, 0, 32, 16));
        linearLayout.addView(a(2131232068, fj6.N0("ArchiveHintSection2"), fj6.N0("ArchiveHintSection2Info"), uleVar), euh.t(-1, -2, 7, 32, 0, 32, 16));
        linearLayout.addView(a(2131232070, fj6.N0("ArchiveHintSection3"), fj6.N0("ArchiveHintSection3Info"), uleVar), euh.t(-1, -2, 7, 32, 0, 32, 16));
        if (fd3Var != null) {
            w61 h = mob.h(24, uleVar, context, true);
            h.i(fj6.N0("GotIt"), false, true);
            h.setOnClickListener(new j1(fd3Var, (byte) 11));
            linearLayout.addView(h, euh.k(14.0f, 18.0f, 14.0f, 0.0f, -1, 48));
        }
    }

    public final FrameLayout a(int i, String str, String str2, ule uleVar) {
        FrameLayout frameLayout = new FrameLayout(getContext());
        ImageView imageView = new ImageView(getContext());
        int i2 = yle.d5;
        ane.s(imageView, i2, uleVar, PorterDuff.Mode.SRC_ATOP);
        imageView.setImageResource(i);
        frameLayout.addView(imageView, euh.d(24, 24.0f, 51, 0.0f, 8.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(1);
        TextView textView = new TextView(getContext());
        ane.X(textView, i2, uleVar);
        textView.setTypeface(nm.o());
        textView.setTextSize(0, nm.M(14.0f));
        textView.setText(str);
        linearLayout.addView(textView, euh.k(0.0f, 2.6f, 0.0f, 0.0f, -1, -2));
        TextView textView2 = new TextView(getContext());
        ane.X(textView2, yle.t6, uleVar);
        textView2.setTextSize(0, nm.M(14.0f));
        textView2.setText(str2);
        linearLayout.addView(textView2, euh.k(0.0f, 2.6f, 0.0f, 0.0f, -1, -2));
        frameLayout.addView(linearLayout, euh.d(-1, -2.0f, 55, 41.0f, 0.0f, 0.0f, 0.0f));
        return frameLayout;
    }

    public final void b() {
        boolean z;
        String str;
        o3c o3cVar = jx2.r(this.a).b0;
        if (o3cVar != null) {
            z = o3cVar.keep_archived_unmuted;
        } else {
            z = true;
        }
        if (z) {
            str = "ArchiveHintSubtitle";
        } else {
            str = "ArchiveHintSubtitleUnmutedMove";
        }
        String N0 = fj6.N0(str);
        int i = yle.Rc;
        SpannableStringBuilder S2 = nm.S2(N0, i, 0, this.c, null);
        SpannableString spannableString = new SpannableString(">");
        Drawable mutate = getContext().getResources().getDrawable(2131232074).mutate();
        mutate.setColorFilter(new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_IN));
        to2 to2Var = new to2(0, mutate);
        to2Var.a(i);
        to2Var.c(nm.M(18.0f));
        to2Var.I = nm.M(11.0f);
        to2Var.r = -nm.M(5.0f);
        spannableString.setSpan(to2Var, 0, spannableString.length(), 33);
        this.b.setText(nm.L2(S2, spannableString, ">"));
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ex7.m0) {
            b();
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ex7.f(this.a).b(this, ex7.m0);
        b();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ex7.f(this.a).n(this, ex7.m0);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(Math.min(nm.M(400.0f), View.MeasureSpec.getSize(i)), 1073741824), i2);
    }
}
