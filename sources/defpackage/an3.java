package defpackage;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.Path;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
public abstract class an3 extends LinearLayout implements as7 {
    public final int a;
    public final bf0 b;
    public final TextView c;
    public final TextView d;
    public final TextView e;

    public an3(Context context) {
        super(context);
        this.a = ygc.t0;
        setOrientation(1);
        uub.h(wtb.a7, null, this);
        ?? linearLayout = new LinearLayout(context);
        linearLayout.a = new Path();
        Paint paint = new Paint(1);
        linearLayout.b = paint;
        paint.setColor(wtb.w0(null, wtb.d6, false));
        paint.setShadowLayer(pl.M(1.33f), 0.0f, pl.M(0.33f), 503316480);
        linearLayout.setWillNotDraw(false);
        linearLayout.setOrientation(1);
        linearLayout.setPadding(pl.M(32.0f), pl.M(16.0f), pl.M(32.0f), pl.M(32.0f));
        bf0 bf0Var = new bf0(context);
        this.b = bf0Var;
        final yl3 yl3Var = (yl3) this;
        bf0Var.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                byte b = r2;
                yl3 yl3Var2 = yl3Var;
                switch (b) {
                    case 0:
                        yl3Var2.b.getImageReceiver().w0(false);
                        return;
                    default:
                        yl3Var2.f.L();
                        return;
                }
            }
        });
        a();
        linearLayout.addView(bf0Var, sye.r(130, 130, 49));
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setGravity(17);
        textView.setTextSize(1, 18.0f);
        uub.X(textView, wtb.G6, null);
        textView.setTypeface(pl.o());
        linearLayout.addView(textView, sye.t(-1, -2, 49, 0, 6, 0, 0));
        TextView textView2 = new TextView(context);
        this.d = textView2;
        textView2.setGravity(17);
        textView2.setTextSize(1, 14.0f);
        uub.X(textView2, wtb.y6, null);
        linearLayout.addView(textView2, sye.t(-1, -2, 49, 0, 7, 0, 0));
        TextView textView3 = new TextView(context);
        this.e = textView3;
        textView3.setGravity(17);
        textView3.setBackground(otb.f(wtb.Fi, 8.0f));
        textView3.setTextSize(1, 14.0f);
        uub.X(textView3, wtb.Ji, null);
        textView3.setTypeface(pl.o());
        textView3.setPadding(pl.M(14.0f), pl.M(14.0f), pl.M(14.0f), pl.M(14.0f));
        textView3.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                byte b = r2;
                yl3 yl3Var2 = yl3Var;
                switch (b) {
                    case 0:
                        yl3Var2.b.getImageReceiver().w0(false);
                        return;
                    default:
                        yl3Var2.f.L();
                        return;
                }
            }
        });
        linearLayout.addView(textView3, sye.t(-1, -2, 49, 0, 18, 0, 0));
        addView((View) linearLayout, sye.o(-1, -2));
        set(null);
    }

    public final void a() {
        TLRPC.Document document;
        int i = this.a;
        TLRPC.TL_messages_stickerSet q0 = iw6.d0(i).q0("tg_placeholders_android");
        if (q0 == null) {
            q0 = iw6.d0(i).o0("tg_placeholders_android");
        }
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = q0;
        boolean z = true;
        if (tL_messages_stickerSet != null && 1 < tL_messages_stickerSet.documents.size()) {
            document = tL_messages_stickerSet.documents.get(1);
        } else {
            document = null;
        }
        bf0 bf0Var = this.b;
        if (document != null) {
            cmb d = nr3.d(document.thumbs, wtb.a7, 0.2f, false);
            if (d != null) {
                d.e = 512;
                d.f = 512;
            }
            this.b.o(er5.b(document), "130_130", "tgs", d, tL_messages_stickerSet);
            bf0Var.getImageReceiver().M(2);
            return;
        }
        iw6 d0 = iw6.d0(i);
        if (tL_messages_stickerSet != null) {
            z = false;
        }
        d0.e1("tg_placeholders_android", false, z);
        bf0Var.getImageReceiver().f();
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == es7.y0 && "tg_placeholders_android".equals((String) objArr[0]) && getVisibility() == 0) {
            a();
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        es7.f(this.a).b(this, es7.y0);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        es7.f(this.a).n(this, es7.y0);
    }

    public void set(TLRPC.RequestPeerType requestPeerType) {
        boolean z = requestPeerType instanceof TLRPC.TL_requestPeerTypeBroadcast;
        TextView textView = this.c;
        TextView textView2 = this.d;
        TextView textView3 = this.e;
        if (z) {
            textView.setText(qf6.M0(2131747862, null));
            textView2.setText(qf6.M0(2131747861, null));
            textView3.setVisibility(0);
            textView3.setText(qf6.M0(2131751709, null));
        } else if (requestPeerType instanceof TLRPC.TL_requestPeerTypeChat) {
            textView.setText(qf6.M0(2131747860, null));
            textView2.setText(qf6.M0(2131747859, null));
            textView3.setVisibility(0);
            textView3.setText(qf6.M0(2131751703, null));
        } else {
            textView.setText(qf6.M0(2131747858, null));
            textView2.setText(qf6.M0(2131747857, null));
            textView3.setVisibility(8);
        }
    }
}
