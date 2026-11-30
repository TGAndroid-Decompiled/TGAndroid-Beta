package defpackage;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.Path;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
public abstract class ol3 extends LinearLayout implements hq7 {
    public final int a;
    public final de0 b;
    public final TextView c;
    public final TextView d;
    public final TextView e;

    public ol3(Context context) {
        super(context);
        this.a = wec.t0;
        setOrientation(1);
        vsb.h(xrb.a7, null, this);
        ?? linearLayout = new LinearLayout(context);
        linearLayout.a = new Path();
        Paint paint = new Paint(1);
        linearLayout.b = paint;
        paint.setColor(xrb.w0(null, xrb.d6, false));
        paint.setShadowLayer(hl.M(1.33f), 0.0f, hl.M(0.33f), 503316480);
        linearLayout.setWillNotDraw(false);
        linearLayout.setOrientation(1);
        linearLayout.setPadding(hl.M(32.0f), hl.M(16.0f), hl.M(32.0f), hl.M(32.0f));
        de0 de0Var = new de0(context);
        this.b = de0Var;
        final mk3 mk3Var = (mk3) this;
        de0Var.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                byte b = r2;
                mk3 mk3Var2 = mk3Var;
                switch (b) {
                    case 0:
                        mk3Var2.b.getImageReceiver().w0(false);
                        return;
                    default:
                        mk3Var2.f.L();
                        return;
                }
            }
        });
        a();
        linearLayout.addView(de0Var, rwe.r(130, 130, 49));
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setGravity(17);
        textView.setTextSize(1, 18.0f);
        vsb.X(textView, xrb.G6, null);
        textView.setTypeface(hl.o());
        linearLayout.addView(textView, rwe.t(-1, -2, 49, 0, 6, 0, 0));
        TextView textView2 = new TextView(context);
        this.d = textView2;
        textView2.setGravity(17);
        textView2.setTextSize(1, 14.0f);
        vsb.X(textView2, xrb.y6, null);
        linearLayout.addView(textView2, rwe.t(-1, -2, 49, 0, 7, 0, 0));
        TextView textView3 = new TextView(context);
        this.e = textView3;
        textView3.setGravity(17);
        textView3.setBackground(prb.f(xrb.Fi, 8.0f));
        textView3.setTextSize(1, 14.0f);
        vsb.X(textView3, xrb.Ji, null);
        textView3.setTypeface(hl.o());
        textView3.setPadding(hl.M(14.0f), hl.M(14.0f), hl.M(14.0f), hl.M(14.0f));
        textView3.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                byte b = r2;
                mk3 mk3Var2 = mk3Var;
                switch (b) {
                    case 0:
                        mk3Var2.b.getImageReceiver().w0(false);
                        return;
                    default:
                        mk3Var2.f.L();
                        return;
                }
            }
        });
        linearLayout.addView(textView3, rwe.t(-1, -2, 49, 0, 18, 0, 0));
        addView((View) linearLayout, rwe.o(-1, -2));
        set(null);
    }

    public final void a() {
        TLRPC.Document document;
        int i = this.a;
        TLRPC.TL_messages_stickerSet q0 = qu6.d0(i).q0("tg_placeholders_android");
        if (q0 == null) {
            q0 = qu6.d0(i).o0("tg_placeholders_android");
        }
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = q0;
        boolean z = true;
        if (tL_messages_stickerSet != null && 1 < tL_messages_stickerSet.documents.size()) {
            document = tL_messages_stickerSet.documents.get(1);
        } else {
            document = null;
        }
        de0 de0Var = this.b;
        if (document != null) {
            dkb d = yp3.d(document.thumbs, xrb.a7, 0.2f, false);
            if (d != null) {
                d.e = 512;
                d.f = 512;
            }
            this.b.o(mp5.b(document), "130_130", "tgs", d, tL_messages_stickerSet);
            de0Var.getImageReceiver().M(2);
            return;
        }
        qu6 d0 = qu6.d0(i);
        if (tL_messages_stickerSet != null) {
            z = false;
        }
        d0.e1("tg_placeholders_android", false, z);
        de0Var.getImageReceiver().f();
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == lq7.y0 && "tg_placeholders_android".equals((String) objArr[0]) && getVisibility() == 0) {
            a();
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        lq7.f(this.a).b(this, lq7.y0);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        lq7.f(this.a).n(this, lq7.y0);
    }

    public void set(TLRPC.RequestPeerType requestPeerType) {
        boolean z = requestPeerType instanceof TLRPC.TL_requestPeerTypeBroadcast;
        TextView textView = this.c;
        TextView textView2 = this.d;
        TextView textView3 = this.e;
        if (z) {
            textView.setText(xd6.M0(2131747867, null));
            textView2.setText(xd6.M0(2131747866, null));
            textView3.setVisibility(0);
            textView3.setText(xd6.M0(2131751709, null));
        } else if (requestPeerType instanceof TLRPC.TL_requestPeerTypeChat) {
            textView.setText(xd6.M0(2131747865, null));
            textView2.setText(xd6.M0(2131747864, null));
            textView3.setVisibility(0);
            textView3.setText(xd6.M0(2131751703, null));
        } else {
            textView.setText(xd6.M0(2131747863, null));
            textView2.setText(xd6.M0(2131747862, null));
            textView3.setVisibility(8);
        }
    }
}
