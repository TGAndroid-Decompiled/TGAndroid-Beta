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
public final class kt extends FrameLayout implements uv7 {
    public final int a;
    public final kd6 b;
    public final Runnable c;

    public kt(Context context, int i, wie wieVar, Runnable runnable, ed3 ed3Var) {
        super(context);
        int i2;
        this.a = i;
        this.c = runnable;
        hx2.r(i).B();
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        addView(linearLayout, nqh.e(-1, -2, 17));
        ImageView imageView = new ImageView(context);
        int M = nm.M(80.0f);
        int i3 = aje.E7;
        ShapeDrawable I = aje.I(M, aje.u0(i3, wieVar));
        yje M2 = cke.M(i3);
        imageView.setBackground(I);
        cke.j(imageView, I, M2, null, wieVar);
        imageView.setImageResource(2131231611);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        if (ed3Var != null) {
            i2 = 14;
        } else {
            i2 = 0;
        }
        linearLayout.addView(imageView, nqh.t(80, 80, 49, 0, i2, 0, 14));
        TextView textView = new TextView(context);
        textView.setTextSize(1, 20.0f);
        cke.X(textView, aje.d5, wieVar);
        textView.setTypeface(nm.o());
        textView.setGravity(1);
        textView.setText(ki6.M0(2131754120, null));
        linearLayout.addView(textView, nqh.t(-1, -2, 1, 32, 0, 32, 9));
        kd6 kd6Var = new kd6(context, null);
        this.b = kd6Var;
        kd6Var.setTextSize(1, 14.0f);
        cke.X(kd6Var, aje.t6, wieVar);
        kd6Var.setGravity(1);
        b();
        linearLayout.addView(kd6Var, nqh.t(-1, -2, 1, 32, 0, 32, 25));
        linearLayout.addView(a(2131232067, ki6.N0("ArchiveHintSection1"), ki6.N0("ArchiveHintSection1Info"), wieVar), nqh.t(-1, -2, 7, 32, 0, 32, 16));
        linearLayout.addView(a(2131232068, ki6.N0("ArchiveHintSection2"), ki6.N0("ArchiveHintSection2Info"), wieVar), nqh.t(-1, -2, 7, 32, 0, 32, 16));
        linearLayout.addView(a(2131232070, ki6.N0("ArchiveHintSection3"), ki6.N0("ArchiveHintSection3Info"), wieVar), nqh.t(-1, -2, 7, 32, 0, 32, 16));
        if (ed3Var != null) {
            v61 h = emb.h(24, wieVar, context, true);
            h.i(ki6.N0("GotIt"), false, true);
            h.setOnClickListener(new j1(ed3Var, (byte) 11));
            linearLayout.addView(h, nqh.k(14.0f, 18.0f, 14.0f, 0.0f, -1, 48));
        }
    }

    public final FrameLayout a(int i, String str, String str2, wie wieVar) {
        FrameLayout frameLayout = new FrameLayout(getContext());
        ImageView imageView = new ImageView(getContext());
        int i2 = aje.d5;
        cke.s(imageView, i2, wieVar, PorterDuff.Mode.SRC_ATOP);
        imageView.setImageResource(i);
        frameLayout.addView(imageView, nqh.d(24, 24.0f, 51, 0.0f, 8.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(1);
        TextView textView = new TextView(getContext());
        cke.X(textView, i2, wieVar);
        textView.setTypeface(nm.o());
        textView.setTextSize(0, nm.M(14.0f));
        textView.setText(str);
        linearLayout.addView(textView, nqh.k(0.0f, 2.6f, 0.0f, 0.0f, -1, -2));
        TextView textView2 = new TextView(getContext());
        cke.X(textView2, aje.t6, wieVar);
        textView2.setTextSize(0, nm.M(14.0f));
        textView2.setText(str2);
        linearLayout.addView(textView2, nqh.k(0.0f, 2.6f, 0.0f, 0.0f, -1, -2));
        frameLayout.addView(linearLayout, nqh.d(-1, -2.0f, 55, 41.0f, 0.0f, 0.0f, 0.0f));
        return frameLayout;
    }

    public final void b() {
        boolean z;
        String str;
        x0c x0cVar = hx2.r(this.a).b0;
        if (x0cVar != null) {
            z = x0cVar.keep_archived_unmuted;
        } else {
            z = true;
        }
        if (z) {
            str = "ArchiveHintSubtitle";
        } else {
            str = "ArchiveHintSubtitleUnmutedMove";
        }
        String N0 = ki6.N0(str);
        int i = aje.Rc;
        SpannableStringBuilder S2 = nm.S2(N0, i, 0, this.c, null);
        SpannableString spannableString = new SpannableString(">");
        Drawable mutate = getContext().getResources().getDrawable(2131232074).mutate();
        mutate.setColorFilter(new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_IN));
        so2 so2Var = new so2(0, mutate);
        so2Var.a(i);
        so2Var.c(nm.M(18.0f));
        so2Var.I = nm.M(11.0f);
        so2Var.r = -nm.M(5.0f);
        spannableString.setSpan(so2Var, 0, spannableString.length(), 33);
        this.b.setText(nm.L2(S2, spannableString, ">"));
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == yv7.m0) {
            b();
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        yv7.f(this.a).b(this, yv7.m0);
        b();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        yv7.f(this.a).n(this, yv7.m0);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(Math.min(nm.M(400.0f), View.MeasureSpec.getSize(i)), 1073741824), i2);
    }
}
