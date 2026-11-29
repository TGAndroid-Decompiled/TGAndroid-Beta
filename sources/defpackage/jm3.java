package defpackage;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.Path;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
public abstract class jm3 extends LinearLayout implements kp7 {
    public final int a;
    public final df0 b;
    public final TextView c;
    public final TextView d;
    public final TextView e;

    public jm3(Context context) {
        super(context);
        this.a = aec.t0;
        setOrientation(1);
        asb.h(brb.a7, null, this);
        ?? linearLayout = new LinearLayout(context);
        linearLayout.a = new Path();
        Paint paint = new Paint(1);
        linearLayout.b = paint;
        paint.setColor(brb.w0(null, brb.d6, false));
        paint.setShadowLayer(hm.L(1.33f), 0.0f, hm.L(0.33f), 503316480);
        linearLayout.setWillNotDraw(false);
        linearLayout.setOrientation(1);
        linearLayout.setPadding(hm.L(32.0f), hm.L(16.0f), hm.L(32.0f), hm.L(32.0f));
        df0 df0Var = new df0(context);
        this.b = df0Var;
        final hl3 hl3Var = (hl3) this;
        df0Var.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                byte b = r2;
                hl3 hl3Var2 = hl3Var;
                switch (b) {
                    case 0:
                        hl3Var2.b.getImageReceiver().w0(false);
                        return;
                    default:
                        hl3Var2.f.L();
                        return;
                }
            }
        });
        a();
        linearLayout.addView(df0Var, dve.r(130, 130, 49));
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setGravity(17);
        textView.setTextSize(1, 18.0f);
        asb.X(textView, brb.G6, null);
        textView.setTypeface(hm.o());
        linearLayout.addView(textView, dve.t(-1, -2, 49, 0, 6, 0, 0));
        TextView textView2 = new TextView(context);
        this.d = textView2;
        textView2.setGravity(17);
        textView2.setTextSize(1, 14.0f);
        asb.X(textView2, brb.y6, null);
        linearLayout.addView(textView2, dve.t(-1, -2, 49, 0, 7, 0, 0));
        TextView textView3 = new TextView(context);
        this.e = textView3;
        textView3.setGravity(17);
        textView3.setBackground(sqb.f(brb.Fi, 8.0f));
        textView3.setTextSize(1, 14.0f);
        asb.X(textView3, brb.Ji, null);
        textView3.setTypeface(hm.o());
        textView3.setPadding(hm.L(14.0f), hm.L(14.0f), hm.L(14.0f), hm.L(14.0f));
        textView3.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                byte b = r2;
                hl3 hl3Var2 = hl3Var;
                switch (b) {
                    case 0:
                        hl3Var2.b.getImageReceiver().w0(false);
                        return;
                    default:
                        hl3Var2.f.L();
                        return;
                }
            }
        });
        linearLayout.addView(textView3, dve.t(-1, -2, 49, 0, 18, 0, 0));
        addView((View) linearLayout, dve.o(-1, -2));
        set(null);
    }

    public final void a() {
        TLRPC.Document document;
        int i = this.a;
        TLRPC.TL_messages_stickerSet q0 = iu6.d0(i).q0("tg_placeholders_android");
        if (q0 == null) {
            q0 = iu6.d0(i).o0("tg_placeholders_android");
        }
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = q0;
        boolean z = true;
        if (tL_messages_stickerSet != null && 1 < tL_messages_stickerSet.documents.size()) {
            document = tL_messages_stickerSet.documents.get(1);
        } else {
            document = null;
        }
        df0 df0Var = this.b;
        if (document != null) {
            gjb d = sq3.d(document.thumbs, brb.a7, 0.2f, false);
            if (d != null) {
                d.e = 512;
                d.f = 512;
            }
            this.b.o(ep5.b(document), "130_130", "tgs", d, tL_messages_stickerSet);
            df0Var.getImageReceiver().M(2);
            return;
        }
        iu6 d0 = iu6.d0(i);
        if (tL_messages_stickerSet != null) {
            z = false;
        }
        d0.e1("tg_placeholders_android", false, z);
        df0Var.getImageReceiver().f();
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == op7.y0 && "tg_placeholders_android".equals((String) objArr[0]) && getVisibility() == 0) {
            a();
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        op7.f(this.a).b(this, op7.y0);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        op7.f(this.a).n(this, op7.y0);
    }

    public void set(TLRPC.RequestPeerType requestPeerType) {
        boolean z = requestPeerType instanceof TLRPC.TL_requestPeerTypeBroadcast;
        TextView textView = this.c;
        TextView textView2 = this.d;
        TextView textView3 = this.e;
        if (z) {
            textView.setText(nd6.M0(2131747843, null));
            textView2.setText(nd6.M0(2131747842, null));
            textView3.setVisibility(0);
            textView3.setText(nd6.M0(2131751685, null));
        } else if (requestPeerType instanceof TLRPC.TL_requestPeerTypeChat) {
            textView.setText(nd6.M0(2131747841, null));
            textView2.setText(nd6.M0(2131747840, null));
            textView3.setVisibility(0);
            textView3.setText(nd6.M0(2131751679, null));
        } else {
            textView.setText(nd6.M0(2131747839, null));
            textView2.setText(nd6.M0(2131747838, null));
            textView3.setVisibility(8);
        }
    }
}
