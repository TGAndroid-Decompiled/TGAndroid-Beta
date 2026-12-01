package defpackage;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.Path;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
public abstract class gm3 extends LinearLayout implements kr7 {
    public final int a;
    public final ne0 b;
    public final TextView c;
    public final TextView d;
    public final TextView e;

    public gm3(Context context) {
        super(context);
        this.a = dgc.t0;
        setOrientation(1);
        cub.h(etb.a7, null, this);
        ?? linearLayout = new LinearLayout(context);
        linearLayout.a = new Path();
        Paint paint = new Paint(1);
        linearLayout.b = paint;
        paint.setColor(etb.w0(null, etb.d6, false));
        paint.setShadowLayer(gl.M(1.33f), 0.0f, gl.M(0.33f), 503316480);
        linearLayout.setWillNotDraw(false);
        linearLayout.setOrientation(1);
        linearLayout.setPadding(gl.M(32.0f), gl.M(16.0f), gl.M(32.0f), gl.M(32.0f));
        ne0 ne0Var = new ne0(context);
        this.b = ne0Var;
        final el3 el3Var = (el3) this;
        ne0Var.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                byte b = r2;
                el3 el3Var2 = el3Var;
                switch (b) {
                    case 0:
                        el3Var2.b.getImageReceiver().w0(false);
                        return;
                    default:
                        el3Var2.f.L();
                        return;
                }
            }
        });
        a();
        linearLayout.addView(ne0Var, vxe.r(130, 130, 49));
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setGravity(17);
        textView.setTextSize(1, 18.0f);
        cub.X(textView, etb.G6, null);
        textView.setTypeface(gl.o());
        linearLayout.addView(textView, vxe.t(-1, -2, 49, 0, 6, 0, 0));
        TextView textView2 = new TextView(context);
        this.d = textView2;
        textView2.setGravity(17);
        textView2.setTextSize(1, 14.0f);
        cub.X(textView2, etb.y6, null);
        linearLayout.addView(textView2, vxe.t(-1, -2, 49, 0, 7, 0, 0));
        TextView textView3 = new TextView(context);
        this.e = textView3;
        textView3.setGravity(17);
        textView3.setBackground(wsb.f(etb.Fi, 8.0f));
        textView3.setTextSize(1, 14.0f);
        cub.X(textView3, etb.Ji, null);
        textView3.setTypeface(gl.o());
        textView3.setPadding(gl.M(14.0f), gl.M(14.0f), gl.M(14.0f), gl.M(14.0f));
        textView3.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                byte b = r2;
                el3 el3Var2 = el3Var;
                switch (b) {
                    case 0:
                        el3Var2.b.getImageReceiver().w0(false);
                        return;
                    default:
                        el3Var2.f.L();
                        return;
                }
            }
        });
        linearLayout.addView(textView3, vxe.t(-1, -2, 49, 0, 18, 0, 0));
        addView((View) linearLayout, vxe.o(-1, -2));
        set(null);
    }

    public final void a() {
        TLRPC.Document document;
        int i = this.a;
        TLRPC.TL_messages_stickerSet q0 = nv6.d0(i).q0("tg_placeholders_android");
        if (q0 == null) {
            q0 = nv6.d0(i).o0("tg_placeholders_android");
        }
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = q0;
        boolean z = true;
        if (tL_messages_stickerSet != null && 1 < tL_messages_stickerSet.documents.size()) {
            document = tL_messages_stickerSet.documents.get(1);
        } else {
            document = null;
        }
        ne0 ne0Var = this.b;
        if (document != null) {
            jlb d = rq3.d(document.thumbs, etb.a7, 0.2f, false);
            if (d != null) {
                d.e = 512;
                d.f = 512;
            }
            this.b.o(iq5.b(document), "130_130", "tgs", d, tL_messages_stickerSet);
            ne0Var.getImageReceiver().M(2);
            return;
        }
        nv6 d0 = nv6.d0(i);
        if (tL_messages_stickerSet != null) {
            z = false;
        }
        d0.e1("tg_placeholders_android", false, z);
        ne0Var.getImageReceiver().f();
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == or7.y0 && "tg_placeholders_android".equals((String) objArr[0]) && getVisibility() == 0) {
            a();
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        or7.f(this.a).b(this, or7.y0);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        or7.f(this.a).n(this, or7.y0);
    }

    public void set(TLRPC.RequestPeerType requestPeerType) {
        boolean z = requestPeerType instanceof TLRPC.TL_requestPeerTypeBroadcast;
        TextView textView = this.c;
        TextView textView2 = this.d;
        TextView textView3 = this.e;
        if (z) {
            textView.setText(ue6.M0(2131747865, null));
            textView2.setText(ue6.M0(2131747864, null));
            textView3.setVisibility(0);
            textView3.setText(ue6.M0(2131751709, null));
        } else if (requestPeerType instanceof TLRPC.TL_requestPeerTypeChat) {
            textView.setText(ue6.M0(2131747863, null));
            textView2.setText(ue6.M0(2131747862, null));
            textView3.setVisibility(0);
            textView3.setText(ue6.M0(2131751703, null));
        } else {
            textView.setText(ue6.M0(2131747861, null));
            textView2.setText(ue6.M0(2131747860, null));
            textView3.setVisibility(8);
        }
    }
}
