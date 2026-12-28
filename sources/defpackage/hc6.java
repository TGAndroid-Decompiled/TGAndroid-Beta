package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
public final class hc6 extends FrameLayout {
    public final vxa a;
    public final FrameLayout b;
    public String c;
    public String d;
    public final ImageView e;

    public hc6(Context context, wie wieVar) {
        super(context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.b = frameLayout;
        vxa vxaVar = new vxa(context);
        this.a = vxaVar;
        vxaVar.setPadding(nm.M(18.0f), nm.M(13.0f), nm.M(50.0f), nm.M(13.0f));
        vxaVar.setTextSize(1, 16.0f);
        vxaVar.setEllipsize(TextUtils.TruncateAt.MIDDLE);
        vxaVar.setSingleLine(true);
        cke.X(vxaVar, aje.A6, wieVar);
        vxaVar.r = false;
        frameLayout.addView(vxaVar, nqh.e(-2, -2, 17));
        int M = nm.M(8.0f);
        int i = aje.Y6;
        int u0 = aje.u0(i, wieVar);
        int i2 = aje.c6;
        int p = ro2.p(aje.u0(i2, wieVar), 76);
        wu9 h0 = aje.h0(M, M, M, M, u0, p, p);
        yje M2 = cke.M(i);
        yje g = cke.g(i2, 76);
        frameLayout.setBackground(h0);
        cke.j(frameLayout, h0, M2, g, wieVar);
        addView(frameLayout, nqh.d(-1, -2.0f, 0, 14.0f, 0.0f, 14.0f, 0.0f));
        frameLayout.setOnClickListener(new View.OnClickListener(this) {
            public final hc6 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                hc6 hc6Var = this.b;
                switch (b) {
                    case 0:
                        nm.g(hc6Var.d);
                        return;
                    default:
                        nm.g(hc6Var.d);
                        return;
                }
            }
        });
        ImageView imageView = new ImageView(getContext());
        this.e = imageView;
        imageView.setImageResource(2131231795);
        cke.s(imageView, aje.d5, wieVar, PorterDuff.Mode.SRC_ATOP);
        imageView.setPadding(nm.M(8.0f), nm.M(8.0f), nm.M(8.0f), nm.M(8.0f));
        int M3 = nm.M(20.0f);
        int p2 = ro2.p(aje.u0(i2, wieVar), 76);
        imageView.setBackground(aje.h0(M3, M3, M3, M3, 0, p2, p2));
        addView(imageView, nqh.d(40, 40.0f, 21, 15.0f, 0.0f, 17.0f, 0.0f));
        imageView.setOnClickListener(new View.OnClickListener(this) {
            public final hc6 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                hc6 hc6Var = this.b;
                switch (b) {
                    case 0:
                        nm.g(hc6Var.d);
                        return;
                    default:
                        nm.g(hc6Var.d);
                        return;
                }
            }
        });
    }

    public final void a(Runnable runnable) {
        this.e.setVisibility(4);
        int M = nm.M(18.0f);
        int M2 = nm.M(14.0f);
        int M3 = nm.M(14.0f);
        int M4 = nm.M(18.0f);
        vxa vxaVar = this.a;
        vxaVar.setPadding(M, M2, M3, M4);
        ?? obj = new Object();
        obj.a |= 256;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("t.me/giftcode/" + this.c);
        if (this.c == null) {
            spannableStringBuilder.append((CharSequence) "1234567891011123654897566536223");
        }
        spannableStringBuilder.setSpan(new the(obj, 0), 0, spannableStringBuilder.length(), 33);
        vxaVar.setText(spannableStringBuilder);
        this.b.setOnClickListener(new jo3(runnable, (byte) 6));
    }

    public void setSlug(String str) {
        this.c = str;
        this.d = h50.i("https://t.me/giftcode/", str);
        this.a.setText("t.me/giftcode/" + str);
    }
}
