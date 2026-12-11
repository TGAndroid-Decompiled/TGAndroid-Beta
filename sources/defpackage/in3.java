package defpackage;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.Path;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
public abstract class in3 extends LinearLayout implements nu7 {
    public final int a;
    public final lf0 b;
    public final TextView c;
    public final TextView d;
    public final TextView e;

    public in3(Context context) {
        super(context);
        this.a = djc.t0;
        setOrientation(1);
        hxb.h(jwb.a7, null, this);
        ?? linearLayout = new LinearLayout(context);
        linearLayout.a = new Path();
        Paint paint = new Paint(1);
        linearLayout.b = paint;
        paint.setColor(jwb.x0(null, jwb.d6, false));
        paint.setShadowLayer(am.M(1.33f), 0.0f, am.M(0.33f), 503316480);
        linearLayout.setWillNotDraw(false);
        linearLayout.setOrientation(1);
        linearLayout.setPadding(am.M(32.0f), am.M(16.0f), am.M(32.0f), am.M(32.0f));
        lf0 lf0Var = new lf0(context);
        this.b = lf0Var;
        final gm3 gm3Var = (gm3) this;
        lf0Var.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                byte b = r2;
                gm3 gm3Var2 = gm3Var;
                switch (b) {
                    case 0:
                        gm3Var2.b.getImageReceiver().w0(false);
                        return;
                    default:
                        gm3Var2.f.L();
                        return;
                }
            }
        });
        a();
        linearLayout.addView(lf0Var, b1f.r(130, 130, 49));
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setGravity(17);
        textView.setTextSize(1, 18.0f);
        hxb.X(textView, jwb.G6, null);
        textView.setTypeface(am.o());
        linearLayout.addView(textView, b1f.t(-1, -2, 49, 0, 6, 0, 0));
        TextView textView2 = new TextView(context);
        this.d = textView2;
        textView2.setGravity(17);
        textView2.setTextSize(1, 14.0f);
        hxb.X(textView2, jwb.y6, null);
        linearLayout.addView(textView2, b1f.t(-1, -2, 49, 0, 7, 0, 0));
        TextView textView3 = new TextView(context);
        this.e = textView3;
        textView3.setGravity(17);
        textView3.setBackground(awb.f(jwb.Di, 8.0f));
        textView3.setTextSize(1, 14.0f);
        hxb.X(textView3, jwb.Hi, null);
        textView3.setTypeface(am.o());
        textView3.setPadding(am.M(14.0f), am.M(14.0f), am.M(14.0f), am.M(14.0f));
        textView3.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                byte b = r2;
                gm3 gm3Var2 = gm3Var;
                switch (b) {
                    case 0:
                        gm3Var2.b.getImageReceiver().w0(false);
                        return;
                    default:
                        gm3Var2.f.L();
                        return;
                }
            }
        });
        linearLayout.addView(textView3, b1f.t(-1, -2, 49, 0, 18, 0, 0));
        addView((View) linearLayout, b1f.o(-1, -2));
        set(null);
    }

    public final void a() {
        TLRPC.Document document;
        int i = this.a;
        TLRPC.TL_messages_stickerSet q0 = rx6.d0(i).q0("tg_placeholders_android");
        if (q0 == null) {
            q0 = rx6.d0(i).o0("tg_placeholders_android");
        }
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = q0;
        boolean z = true;
        if (tL_messages_stickerSet != null && 1 < tL_messages_stickerSet.documents.size()) {
            document = tL_messages_stickerSet.documents.get(1);
        } else {
            document = null;
        }
        lf0 lf0Var = this.b;
        if (document != null) {
            pob d = ur3.d(document.thumbs, jwb.a7, 0.2f, false);
            if (d != null) {
                d.e = 512;
                d.f = 512;
            }
            this.b.o(vs5.b(document), "130_130", "tgs", d, tL_messages_stickerSet);
            lf0Var.getImageReceiver().M(2);
            return;
        }
        rx6 d0 = rx6.d0(i);
        if (tL_messages_stickerSet != null) {
            z = false;
        }
        d0.e1("tg_placeholders_android", false, z);
        lf0Var.getImageReceiver().f();
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ru7.A0 && "tg_placeholders_android".equals((String) objArr[0]) && getVisibility() == 0) {
            a();
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ru7.f(this.a).b(this, ru7.A0);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ru7.f(this.a).n(this, ru7.A0);
    }

    public void set(TLRPC.RequestPeerType requestPeerType) {
        boolean z = requestPeerType instanceof TLRPC.TL_requestPeerTypeBroadcast;
        TextView textView = this.c;
        TextView textView2 = this.d;
        TextView textView3 = this.e;
        if (z) {
            textView.setText(jh6.M0(2131747806, null));
            textView2.setText(jh6.M0(2131747805, null));
            textView3.setVisibility(0);
            textView3.setText(jh6.M0(2131751711, null));
        } else if (requestPeerType instanceof TLRPC.TL_requestPeerTypeChat) {
            textView.setText(jh6.M0(2131747804, null));
            textView2.setText(jh6.M0(2131747803, null));
            textView3.setVisibility(0);
            textView3.setText(jh6.M0(2131751705, null));
        } else {
            textView.setText(jh6.M0(2131747802, null));
            textView2.setText(jh6.M0(2131747801, null));
            textView3.setVisibility(8);
        }
    }
}
