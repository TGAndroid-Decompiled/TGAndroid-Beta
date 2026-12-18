package defpackage;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.Path;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
public abstract class jq3 extends LinearLayout implements r18 {
    public final int a;
    public final xf0 b;
    public final TextView c;
    public final TextView d;
    public final TextView e;

    public jq3(Context context) {
        super(context);
        this.a = ztc.w0;
        setOrientation(1);
        m7c.h(j6c.U6, null, this);
        ?? linearLayout = new LinearLayout(context);
        linearLayout.a = new Path();
        Paint paint = new Paint(1);
        linearLayout.b = paint;
        paint.setColor(j6c.v0(null, j6c.X5, false));
        paint.setShadowLayer(cm.M(1.33f), 0.0f, cm.M(0.33f), 503316480);
        linearLayout.setWillNotDraw(false);
        linearLayout.setOrientation(1);
        linearLayout.setPadding(cm.M(32.0f), cm.M(16.0f), cm.M(32.0f), cm.M(32.0f));
        xf0 xf0Var = new xf0(context);
        this.b = xf0Var;
        final hp3 hp3Var = (hp3) this;
        xf0Var.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                byte b = r2;
                hp3 hp3Var2 = hp3Var;
                switch (b) {
                    case 0:
                        hp3Var2.b.getImageReceiver().v0(false);
                        return;
                    default:
                        hp3Var2.f.L();
                        return;
                }
            }
        });
        a();
        linearLayout.addView(xf0Var, zdf.r(130, 130, 49));
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setGravity(17);
        textView.setTextSize(1, 18.0f);
        m7c.X(textView, j6c.A6, null);
        textView.setTypeface(cm.o());
        linearLayout.addView(textView, zdf.t(-1, -2, 49, 0, 6, 0, 0));
        TextView textView2 = new TextView(context);
        this.d = textView2;
        textView2.setGravity(17);
        textView2.setTextSize(1, 14.0f);
        m7c.X(textView2, j6c.s6, null);
        linearLayout.addView(textView2, zdf.t(-1, -2, 49, 0, 7, 0, 0));
        TextView textView3 = new TextView(context);
        this.e = textView3;
        textView3.setGravity(17);
        textView3.setBackground(b6c.f(j6c.xi, 8.0f));
        textView3.setTextSize(1, 14.0f);
        m7c.X(textView3, j6c.Bi, null);
        textView3.setTypeface(cm.o());
        textView3.setPadding(cm.M(14.0f), cm.M(14.0f), cm.M(14.0f), cm.M(14.0f));
        textView3.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                byte b = r2;
                hp3 hp3Var2 = hp3Var;
                switch (b) {
                    case 0:
                        hp3Var2.b.getImageReceiver().v0(false);
                        return;
                    default:
                        hp3Var2.f.L();
                        return;
                }
            }
        });
        linearLayout.addView(textView3, zdf.t(-1, -2, 49, 0, 18, 0, 0));
        addView((View) linearLayout, zdf.o(-1, -2));
        set(null);
    }

    public final void a() {
        TLRPC.Document document;
        int i = this.a;
        TLRPC.TL_messages_stickerSet q0 = l47.d0(i).q0("tg_placeholders_android");
        if (q0 == null) {
            q0 = l47.d0(i).o0("tg_placeholders_android");
        }
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = q0;
        boolean z = true;
        if (tL_messages_stickerSet != null && 1 < tL_messages_stickerSet.documents.size()) {
            document = tL_messages_stickerSet.documents.get(1);
        } else {
            document = null;
        }
        xf0 xf0Var = this.b;
        if (document != null) {
            oyb d = av3.d(document.thumbs, j6c.U6, 0.2f, false);
            if (d != null) {
                d.d = 512;
                d.e = 512;
            }
            this.b.o(qy5.b(document), "130_130", "tgs", d, tL_messages_stickerSet);
            xf0Var.getImageReceiver().L(2);
            return;
        }
        l47 d0 = l47.d0(i);
        if (tL_messages_stickerSet != null) {
            z = false;
        }
        d0.e1("tg_placeholders_android", false, z);
        xf0Var.getImageReceiver().f();
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == v18.A0 && "tg_placeholders_android".equals((String) objArr[0]) && getVisibility() == 0) {
            a();
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        v18.f(this.a).b(this, v18.A0);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        v18.f(this.a).n(this, v18.A0);
    }

    public void set(TLRPC.RequestPeerType requestPeerType) {
        boolean z = requestPeerType instanceof TLRPC.TL_requestPeerTypeBroadcast;
        TextView textView = this.c;
        TextView textView2 = this.d;
        TextView textView3 = this.e;
        if (z) {
            textView.setText(on6.M0(2131747754, null));
            textView2.setText(on6.M0(2131747753, null));
            textView3.setVisibility(0);
            textView3.setText(on6.M0(2131751711, null));
        } else if (requestPeerType instanceof TLRPC.TL_requestPeerTypeChat) {
            textView.setText(on6.M0(2131747752, null));
            textView2.setText(on6.M0(2131747751, null));
            textView3.setVisibility(0);
            textView3.setText(on6.M0(2131751705, null));
        } else {
            textView.setText(on6.M0(2131747750, null));
            textView2.setText(on6.M0(2131747749, null));
            textView3.setVisibility(8);
        }
    }
}
