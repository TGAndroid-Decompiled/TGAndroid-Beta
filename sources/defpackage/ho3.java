package defpackage;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.Path;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
public abstract class ho3 extends LinearLayout implements uv7 {
    public final int a;
    public final cg0 b;
    public final TextView c;
    public final TextView d;
    public final TextView e;

    public ho3(Context context) {
        super(context);
        this.a = b6f.w0;
        setOrientation(1);
        cke.h(aje.U6, null, this);
        ?? linearLayout = new LinearLayout(context);
        linearLayout.a = new Path();
        Paint paint = new Paint(1);
        linearLayout.b = paint;
        paint.setColor(aje.v0(null, aje.X5, false));
        paint.setShadowLayer(nm.M(1.33f), 0.0f, nm.M(0.33f), 503316480);
        linearLayout.setWillNotDraw(false);
        linearLayout.setOrientation(1);
        linearLayout.setPadding(nm.M(32.0f), nm.M(16.0f), nm.M(32.0f), nm.M(32.0f));
        cg0 cg0Var = new cg0(context);
        this.b = cg0Var;
        final fn3 fn3Var = (fn3) this;
        cg0Var.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                byte b = r2;
                fn3 fn3Var2 = fn3Var;
                switch (b) {
                    case 0:
                        fn3Var2.b.getImageReceiver().u0(false);
                        return;
                    default:
                        fn3Var2.f.L();
                        return;
                }
            }
        });
        a();
        linearLayout.addView(cg0Var, nqh.r(130, 130, 49));
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setGravity(17);
        textView.setTextSize(1, 18.0f);
        cke.X(textView, aje.A6, null);
        textView.setTypeface(nm.o());
        linearLayout.addView(textView, nqh.t(-1, -2, 49, 0, 6, 0, 0));
        TextView textView2 = new TextView(context);
        this.d = textView2;
        textView2.setGravity(17);
        textView2.setTextSize(1, 14.0f);
        cke.X(textView2, aje.s6, null);
        linearLayout.addView(textView2, nqh.t(-1, -2, 49, 0, 7, 0, 0));
        TextView textView3 = new TextView(context);
        this.e = textView3;
        textView3.setGravity(17);
        textView3.setBackground(sie.f(aje.xi, 8.0f));
        textView3.setTextSize(1, 14.0f);
        cke.X(textView3, aje.Bi, null);
        textView3.setTypeface(nm.o());
        textView3.setPadding(nm.M(14.0f), nm.M(14.0f), nm.M(14.0f), nm.M(14.0f));
        textView3.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                byte b = r2;
                fn3 fn3Var2 = fn3Var;
                switch (b) {
                    case 0:
                        fn3Var2.b.getImageReceiver().u0(false);
                        return;
                    default:
                        fn3Var2.f.L();
                        return;
                }
            }
        });
        linearLayout.addView(textView3, nqh.t(-1, -2, 49, 0, 18, 0, 0));
        addView((View) linearLayout, nqh.o(-1, -2));
        set(null);
    }

    public final void a() {
        TLRPC.Document document;
        int i = this.a;
        TLRPC.TL_messages_stickerSet r0 = sy6.e0(i).r0("tg_placeholders_android");
        if (r0 == null) {
            r0 = sy6.e0(i).p0("tg_placeholders_android");
        }
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = r0;
        boolean z = true;
        if (tL_messages_stickerSet != null && 1 < tL_messages_stickerSet.documents.size()) {
            document = tL_messages_stickerSet.documents.get(1);
        } else {
            document = null;
        }
        cg0 cg0Var = this.b;
        if (document != null) {
            lob d = at3.d(document.thumbs, aje.U6, 0.2f, false);
            if (d != null) {
                d.d = 512;
                d.e = 512;
            }
            this.b.o(yt5.b(document), "130_130", "tgs", d, tL_messages_stickerSet);
            cg0Var.getImageReceiver().L(2);
            return;
        }
        sy6 e0 = sy6.e0(i);
        if (tL_messages_stickerSet != null) {
            z = false;
        }
        e0.f1("tg_placeholders_android", false, z);
        cg0Var.getImageReceiver().f();
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == yv7.A0 && "tg_placeholders_android".equals((String) objArr[0]) && getVisibility() == 0) {
            a();
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        yv7.f(this.a).b(this, yv7.A0);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        yv7.f(this.a).n(this, yv7.A0);
    }

    public void set(TLRPC.RequestPeerType requestPeerType) {
        boolean z = requestPeerType instanceof TLRPC.TL_requestPeerTypeBroadcast;
        TextView textView = this.c;
        TextView textView2 = this.d;
        TextView textView3 = this.e;
        if (z) {
            textView.setText(ki6.M0(2131747713, null));
            textView2.setText(ki6.M0(2131747712, null));
            textView3.setVisibility(0);
            textView3.setText(ki6.M0(2131751675, null));
        } else if (requestPeerType instanceof TLRPC.TL_requestPeerTypeChat) {
            textView.setText(ki6.M0(2131747711, null));
            textView2.setText(ki6.M0(2131747710, null));
            textView3.setVisibility(0);
            textView3.setText(ki6.M0(2131751669, null));
        } else {
            textView.setText(ki6.M0(2131747709, null));
            textView2.setText(ki6.M0(2131747708, null));
            textView3.setVisibility(8);
        }
    }
}
