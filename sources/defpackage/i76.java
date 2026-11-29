package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
public final class i76 extends FrameLayout {
    public final osa a;
    public final FrameLayout b;
    public String c;
    public String d;
    public final ImageView e;

    public i76(Context context, wqb wqbVar) {
        super(context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.b = frameLayout;
        osa osaVar = new osa(context);
        this.a = osaVar;
        osaVar.setPadding(hm.L(18.0f), hm.L(13.0f), hm.L(50.0f), hm.L(13.0f));
        osaVar.setTextSize(1, 16.0f);
        osaVar.setEllipsize(TextUtils.TruncateAt.MIDDLE);
        osaVar.setSingleLine(true);
        asb.X(osaVar, brb.G6, wqbVar);
        osaVar.r = false;
        frameLayout.addView(osaVar, dve.e(-2, -2, 17));
        int L = hm.L(8.0f);
        int i = brb.e7;
        int v0 = brb.v0(i, wqbVar);
        int i2 = brb.i6;
        int p = co2.p(brb.v0(i2, wqbVar), 76);
        hg0 i0 = brb.i0(L, L, L, L, v0, p, p);
        wrb M = asb.M(i);
        wrb g = asb.g(i2, 76);
        frameLayout.setBackground(i0);
        asb.j(frameLayout, i0, M, g, wqbVar);
        addView(frameLayout, dve.d(-1, -2.0f, 0, 14.0f, 0.0f, 14.0f, 0.0f));
        frameLayout.setOnClickListener(new View.OnClickListener(this) {
            public final i76 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                i76 i76Var = this.b;
                switch (b) {
                    case 0:
                        hm.g(i76Var.d);
                        return;
                    default:
                        hm.g(i76Var.d);
                        return;
                }
            }
        });
        ImageView imageView = new ImageView(getContext());
        this.e = imageView;
        imageView.setImageResource(2131231787);
        asb.s(imageView, brb.j5, wqbVar, PorterDuff.Mode.SRC_ATOP);
        imageView.setPadding(hm.L(8.0f), hm.L(8.0f), hm.L(8.0f), hm.L(8.0f));
        int L2 = hm.L(20.0f);
        int p2 = co2.p(brb.v0(i2, wqbVar), 76);
        imageView.setBackground(brb.i0(L2, L2, L2, L2, 0, p2, p2));
        addView(imageView, dve.d(40, 40.0f, 21, 15.0f, 0.0f, 17.0f, 0.0f));
        imageView.setOnClickListener(new View.OnClickListener(this) {
            public final i76 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                i76 i76Var = this.b;
                switch (b) {
                    case 0:
                        hm.g(i76Var.d);
                        return;
                    default:
                        hm.g(i76Var.d);
                        return;
                }
            }
        });
    }

    public final void a(Runnable runnable) {
        this.e.setVisibility(4);
        int L = hm.L(18.0f);
        int L2 = hm.L(14.0f);
        int L3 = hm.L(14.0f);
        int L4 = hm.L(18.0f);
        osa osaVar = this.a;
        osaVar.setPadding(L, L2, L3, L4);
        ?? obj = new Object();
        obj.a |= 256;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("t.me/giftcode/" + this.c);
        if (this.c == null) {
            spannableStringBuilder.append((CharSequence) "1234567891011123654897566536223");
        }
        spannableStringBuilder.setSpan(new tpb(obj, 0), 0, spannableStringBuilder.length(), 33);
        osaVar.setText(spannableStringBuilder);
        this.b.setOnClickListener(new lm3(runnable, (byte) 4));
    }

    public void setSlug(String str) {
        this.c = str;
        this.d = b10.i("https://t.me/giftcode/", str);
        this.a.setText("t.me/giftcode/" + str);
    }
}
