package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
public final class eb6 extends FrameLayout {
    public final dya a;
    public final FrameLayout b;
    public String c;
    public String d;
    public final ImageView e;

    public eb6(Context context, iwb iwbVar) {
        super(context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.b = frameLayout;
        dya dyaVar = new dya(context);
        this.a = dyaVar;
        dyaVar.setPadding(bm.M(18.0f), bm.M(13.0f), bm.M(50.0f), bm.M(13.0f));
        dyaVar.setTextSize(1, 16.0f);
        dyaVar.setEllipsize(TextUtils.TruncateAt.MIDDLE);
        dyaVar.setSingleLine(true);
        lxb.X(dyaVar, nwb.G6, iwbVar);
        dyaVar.r = false;
        frameLayout.addView(dyaVar, k1f.e(-2, -2, 17));
        int M = bm.M(8.0f);
        int i = nwb.e7;
        int w0 = nwb.w0(i, iwbVar);
        int i2 = nwb.i6;
        int o = vo2.o(nwb.w0(i2, iwbVar), 76);
        pg0 i0 = nwb.i0(M, M, M, M, w0, o, o);
        hxb M2 = lxb.M(i);
        hxb g = lxb.g(i2, 76);
        frameLayout.setBackground(i0);
        lxb.j(frameLayout, i0, M2, g, iwbVar);
        addView(frameLayout, k1f.d(-1, -2.0f, 0, 14.0f, 0.0f, 14.0f, 0.0f));
        frameLayout.setOnClickListener(new View.OnClickListener(this) {
            public final eb6 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                eb6 eb6Var = this.b;
                switch (b) {
                    case 0:
                        bm.g(eb6Var.d);
                        return;
                    default:
                        bm.g(eb6Var.d);
                        return;
                }
            }
        });
        ImageView imageView = new ImageView(getContext());
        this.e = imageView;
        imageView.setImageResource(2131231790);
        lxb.s(imageView, nwb.j5, iwbVar, PorterDuff.Mode.SRC_ATOP);
        imageView.setPadding(bm.M(8.0f), bm.M(8.0f), bm.M(8.0f), bm.M(8.0f));
        int M3 = bm.M(20.0f);
        int o2 = vo2.o(nwb.w0(i2, iwbVar), 76);
        imageView.setBackground(nwb.i0(M3, M3, M3, M3, 0, o2, o2));
        addView(imageView, k1f.d(40, 40.0f, 21, 15.0f, 0.0f, 17.0f, 0.0f));
        imageView.setOnClickListener(new View.OnClickListener(this) {
            public final eb6 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                eb6 eb6Var = this.b;
                switch (b) {
                    case 0:
                        bm.g(eb6Var.d);
                        return;
                    default:
                        bm.g(eb6Var.d);
                        return;
                }
            }
        });
    }

    public final void a(Runnable runnable) {
        this.e.setVisibility(4);
        int M = bm.M(18.0f);
        int M2 = bm.M(14.0f);
        int M3 = bm.M(14.0f);
        int M4 = bm.M(18.0f);
        dya dyaVar = this.a;
        dyaVar.setPadding(M, M2, M3, M4);
        ?? obj = new Object();
        obj.a |= 256;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("t.me/giftcode/" + this.c);
        if (this.c == null) {
            spannableStringBuilder.append((CharSequence) "1234567891011123654897566536223");
        }
        spannableStringBuilder.setSpan(new gvb(obj, 0), 0, spannableStringBuilder.length(), 33);
        dyaVar.setText(spannableStringBuilder);
        this.b.setOnClickListener(new ln3(runnable, (byte) 5));
    }

    public void setSlug(String str) {
        this.c = str;
        this.d = k10.i("https://t.me/giftcode/", str);
        this.a.setText("t.me/giftcode/" + str);
    }
}
