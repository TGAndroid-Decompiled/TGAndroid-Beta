package defpackage;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.Path;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
public abstract class vn3 extends LinearLayout implements ov7 {
    public final int a;
    public final mf0 b;
    public final TextView c;
    public final TextView d;
    public final TextView e;

    public vn3(Context context) {
        super(context);
        this.a = glc.t0;
        setOrientation(1);
        gzb.h(eyb.U6, null, this);
        ?? linearLayout = new LinearLayout(context);
        linearLayout.a = new Path();
        Paint paint = new Paint(1);
        linearLayout.b = paint;
        paint.setColor(eyb.v0(null, eyb.X5, false));
        paint.setShadowLayer(bm.M(1.33f), 0.0f, bm.M(0.33f), 503316480);
        linearLayout.setWillNotDraw(false);
        linearLayout.setOrientation(1);
        linearLayout.setPadding(bm.M(32.0f), bm.M(16.0f), bm.M(32.0f), bm.M(32.0f));
        mf0 mf0Var = new mf0(context);
        this.b = mf0Var;
        final tm3 tm3Var = (tm3) this;
        mf0Var.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                byte b = r2;
                tm3 tm3Var2 = tm3Var;
                switch (b) {
                    case 0:
                        tm3Var2.b.getImageReceiver().w0(false);
                        return;
                    default:
                        tm3Var2.f.L();
                        return;
                }
            }
        });
        a();
        linearLayout.addView(mf0Var, j3f.r(130, 130, 49));
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setGravity(17);
        textView.setTextSize(1, 18.0f);
        gzb.X(textView, eyb.A6, null);
        textView.setTypeface(bm.o());
        linearLayout.addView(textView, j3f.t(-1, -2, 49, 0, 6, 0, 0));
        TextView textView2 = new TextView(context);
        this.d = textView2;
        textView2.setGravity(17);
        textView2.setTextSize(1, 14.0f);
        gzb.X(textView2, eyb.s6, null);
        linearLayout.addView(textView2, j3f.t(-1, -2, 49, 0, 7, 0, 0));
        TextView textView3 = new TextView(context);
        this.e = textView3;
        textView3.setGravity(17);
        textView3.setBackground(wxb.f(eyb.xi, 8.0f));
        textView3.setTextSize(1, 14.0f);
        gzb.X(textView3, eyb.Bi, null);
        textView3.setTypeface(bm.o());
        textView3.setPadding(bm.M(14.0f), bm.M(14.0f), bm.M(14.0f), bm.M(14.0f));
        textView3.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                byte b = r2;
                tm3 tm3Var2 = tm3Var;
                switch (b) {
                    case 0:
                        tm3Var2.b.getImageReceiver().w0(false);
                        return;
                    default:
                        tm3Var2.f.L();
                        return;
                }
            }
        });
        linearLayout.addView(textView3, j3f.t(-1, -2, 49, 0, 18, 0, 0));
        addView((View) linearLayout, j3f.o(-1, -2));
        set(null);
    }

    public final void a() {
        TLRPC.Document document;
        int i = this.a;
        TLRPC.TL_messages_stickerSet q0 = qy6.d0(i).q0("tg_placeholders_android");
        if (q0 == null) {
            q0 = qy6.d0(i).o0("tg_placeholders_android");
        }
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = q0;
        boolean z = true;
        if (tL_messages_stickerSet != null && 1 < tL_messages_stickerSet.documents.size()) {
            document = tL_messages_stickerSet.documents.get(1);
        } else {
            document = null;
        }
        mf0 mf0Var = this.b;
        if (document != null) {
            lqb d = ls3.d(document.thumbs, eyb.U6, 0.2f, false);
            if (d != null) {
                d.e = 512;
                d.f = 512;
            }
            this.b.o(tt5.b(document), "130_130", "tgs", d, tL_messages_stickerSet);
            mf0Var.getImageReceiver().M(2);
            return;
        }
        qy6 d0 = qy6.d0(i);
        if (tL_messages_stickerSet != null) {
            z = false;
        }
        d0.e1("tg_placeholders_android", false, z);
        mf0Var.getImageReceiver().f();
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == sv7.A0 && "tg_placeholders_android".equals((String) objArr[0]) && getVisibility() == 0) {
            a();
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        sv7.f(this.a).b(this, sv7.A0);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        sv7.f(this.a).n(this, sv7.A0);
    }

    public void set(TLRPC.RequestPeerType requestPeerType) {
        boolean z = requestPeerType instanceof TLRPC.TL_requestPeerTypeBroadcast;
        TextView textView = this.c;
        TextView textView2 = this.d;
        TextView textView3 = this.e;
        if (z) {
            textView.setText(ii6.M0(2131747790, null));
            textView2.setText(ii6.M0(2131747789, null));
            textView3.setVisibility(0);
            textView3.setText(ii6.M0(2131751711, null));
        } else if (requestPeerType instanceof TLRPC.TL_requestPeerTypeChat) {
            textView.setText(ii6.M0(2131747788, null));
            textView2.setText(ii6.M0(2131747787, null));
            textView3.setVisibility(0);
            textView3.setText(ii6.M0(2131751705, null));
        } else {
            textView.setText(ii6.M0(2131747786, null));
            textView2.setText(ii6.M0(2131747785, null));
            textView3.setVisibility(8);
        }
    }
}
