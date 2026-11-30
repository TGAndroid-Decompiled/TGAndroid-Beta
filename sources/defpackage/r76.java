package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
public final class r76 extends FrameLayout {
    public final nta a;
    public final FrameLayout b;
    public String c;
    public String d;
    public final ImageView e;

    public r76(Context context, trb trbVar) {
        super(context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.b = frameLayout;
        nta ntaVar = new nta(context);
        this.a = ntaVar;
        ntaVar.setPadding(hl.M(18.0f), hl.M(13.0f), hl.M(50.0f), hl.M(13.0f));
        ntaVar.setTextSize(1, 16.0f);
        ntaVar.setEllipsize(TextUtils.TruncateAt.MIDDLE);
        ntaVar.setSingleLine(true);
        vsb.X(ntaVar, xrb.G6, trbVar);
        ntaVar.r = false;
        frameLayout.addView(ntaVar, rwe.e(-2, -2, 17));
        int M = hl.M(8.0f);
        int i = xrb.e7;
        int v0 = xrb.v0(i, trbVar);
        int i2 = xrb.i6;
        int o = fn2.o(xrb.v0(i2, trbVar), 76);
        hf0 i0 = xrb.i0(M, M, M, M, v0, o, o);
        rsb M2 = vsb.M(i);
        rsb g = vsb.g(i2, 76);
        frameLayout.setBackground(i0);
        vsb.j(frameLayout, i0, M2, g, trbVar);
        addView(frameLayout, rwe.d(-1, -2.0f, 0, 14.0f, 0.0f, 14.0f, 0.0f));
        frameLayout.setOnClickListener(new View.OnClickListener(this) {
            public final r76 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                r76 r76Var = this.b;
                switch (b) {
                    case 0:
                        hl.g(r76Var.d);
                        return;
                    default:
                        hl.g(r76Var.d);
                        return;
                }
            }
        });
        ImageView imageView = new ImageView(getContext());
        this.e = imageView;
        imageView.setImageResource(2131231789);
        vsb.s(imageView, xrb.j5, trbVar, PorterDuff.Mode.SRC_ATOP);
        imageView.setPadding(hl.M(8.0f), hl.M(8.0f), hl.M(8.0f), hl.M(8.0f));
        int M3 = hl.M(20.0f);
        int o2 = fn2.o(xrb.v0(i2, trbVar), 76);
        imageView.setBackground(xrb.i0(M3, M3, M3, M3, 0, o2, o2));
        addView(imageView, rwe.d(40, 40.0f, 21, 15.0f, 0.0f, 17.0f, 0.0f));
        imageView.setOnClickListener(new View.OnClickListener(this) {
            public final r76 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                r76 r76Var = this.b;
                switch (b) {
                    case 0:
                        hl.g(r76Var.d);
                        return;
                    default:
                        hl.g(r76Var.d);
                        return;
                }
            }
        });
    }

    public final void a(Runnable runnable) {
        this.e.setVisibility(4);
        int M = hl.M(18.0f);
        int M2 = hl.M(14.0f);
        int M3 = hl.M(14.0f);
        int M4 = hl.M(18.0f);
        nta ntaVar = this.a;
        ntaVar.setPadding(M, M2, M3, M4);
        ?? obj = new Object();
        obj.a |= 256;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("t.me/giftcode/" + this.c);
        if (this.c == null) {
            spannableStringBuilder.append((CharSequence) "1234567891011123654897566536223");
        }
        spannableStringBuilder.setSpan(new qqb(obj, 0), 0, spannableStringBuilder.length(), 33);
        ntaVar.setText(spannableStringBuilder);
        this.b.setOnClickListener(new ql3(runnable, (byte) 4));
    }

    public void setSlug(String str) {
        this.c = str;
        this.d = b00.i("https://t.me/giftcode/", str);
        this.a.setText("t.me/giftcode/" + str);
    }
}
