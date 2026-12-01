package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
public final class o86 extends FrameLayout {
    public final rua a;
    public final FrameLayout b;
    public String c;
    public String d;
    public final ImageView e;

    public o86(Context context, ysb ysbVar) {
        super(context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.b = frameLayout;
        rua ruaVar = new rua(context);
        this.a = ruaVar;
        ruaVar.setPadding(gl.M(18.0f), gl.M(13.0f), gl.M(50.0f), gl.M(13.0f));
        ruaVar.setTextSize(1, 16.0f);
        ruaVar.setEllipsize(TextUtils.TruncateAt.MIDDLE);
        ruaVar.setSingleLine(true);
        aub.X(ruaVar, ctb.G6, ysbVar);
        ruaVar.r = false;
        frameLayout.addView(ruaVar, uxe.e(-2, -2, 17));
        int M = gl.M(8.0f);
        int i = ctb.e7;
        int v0 = ctb.v0(i, ysbVar);
        int i2 = ctb.i6;
        int o = yn2.o(ctb.v0(i2, ysbVar), 76);
        rf0 i0 = ctb.i0(M, M, M, M, v0, o, o);
        wtb M2 = aub.M(i);
        wtb g = aub.g(i2, 76);
        frameLayout.setBackground(i0);
        aub.j(frameLayout, i0, M2, g, ysbVar);
        addView(frameLayout, uxe.d(-1, -2.0f, 0, 14.0f, 0.0f, 14.0f, 0.0f));
        frameLayout.setOnClickListener(new View.OnClickListener(this) {
            public final o86 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                o86 o86Var = this.b;
                switch (b) {
                    case 0:
                        gl.g(o86Var.d);
                        return;
                    default:
                        gl.g(o86Var.d);
                        return;
                }
            }
        });
        ImageView imageView = new ImageView(getContext());
        this.e = imageView;
        imageView.setImageResource(2131231789);
        aub.s(imageView, ctb.j5, ysbVar, PorterDuff.Mode.SRC_ATOP);
        imageView.setPadding(gl.M(8.0f), gl.M(8.0f), gl.M(8.0f), gl.M(8.0f));
        int M3 = gl.M(20.0f);
        int o2 = yn2.o(ctb.v0(i2, ysbVar), 76);
        imageView.setBackground(ctb.i0(M3, M3, M3, M3, 0, o2, o2));
        addView(imageView, uxe.d(40, 40.0f, 21, 15.0f, 0.0f, 17.0f, 0.0f));
        imageView.setOnClickListener(new View.OnClickListener(this) {
            public final o86 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                o86 o86Var = this.b;
                switch (b) {
                    case 0:
                        gl.g(o86Var.d);
                        return;
                    default:
                        gl.g(o86Var.d);
                        return;
                }
            }
        });
    }

    public final void a(Runnable runnable) {
        this.e.setVisibility(4);
        int M = gl.M(18.0f);
        int M2 = gl.M(14.0f);
        int M3 = gl.M(14.0f);
        int M4 = gl.M(18.0f);
        rua ruaVar = this.a;
        ruaVar.setPadding(M, M2, M3, M4);
        ?? obj = new Object();
        obj.a |= 256;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("t.me/giftcode/" + this.c);
        if (this.c == null) {
            spannableStringBuilder.append((CharSequence) "1234567891011123654897566536223");
        }
        spannableStringBuilder.setSpan(new vrb(obj, 0), 0, spannableStringBuilder.length(), 33);
        ruaVar.setText(spannableStringBuilder);
        this.b.setOnClickListener(new im3(runnable, (byte) 4));
    }

    public void setSlug(String str) {
        this.c = str;
        this.d = m00.i("https://t.me/giftcode/", str);
        this.a.setText("t.me/giftcode/" + str);
    }
}
