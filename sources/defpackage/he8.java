package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.widget.NestedScrollView;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
public final class he8 extends vy0 {
    public final TextView h1;
    public final ca9 i1;
    public final z99 j1;
    public final bb6 k1;
    public final long l1;
    public boolean m1;
    public TLRPC.TL_chatInviteExported n1;
    public int o1;
    public int p1;
    public int q1;

    public he8(Context context, ei5 ei5Var, TLRPC.ChatFull chatFull, long j, boolean z) {
        super(context, false);
        int i;
        boolean z2;
        TLRPC.TL_chatInviteExported tL_chatInviteExported;
        this.l1 = j;
        this.p0 = true;
        this.u0 = false;
        this.t0 = false;
        H(jwb.d6);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.addView(linearLayout);
        ImageView imageView = new ImageView(context);
        int i2 = jwb.i6;
        pg0 f0 = jwb.f0(jwb.w0(i2, this.H0), 1, -1);
        dxb M = hxb.M(i2);
        ewb ewbVar = this.H0;
        imageView.setBackground(f0);
        hxb.j(imageView, f0, null, M, ewbVar);
        hxb.s(imageView, jwb.yj, this.H0, PorterDuff.Mode.SRC_ATOP);
        imageView.setImageResource(2131231315);
        imageView.setOnClickListener(new fb7(this, (byte) 13));
        int M2 = am.M(8.0f);
        imageView.setPadding(M2, M2, M2, M2);
        frameLayout.addView(imageView, b1f.d(36, 36.0f, 8388661, 6.0f, 8.0f, 8.0f, 0.0f));
        bb6 bb6Var = new bb6(context, ei5Var, this, true, z);
        this.k1 = bb6Var;
        bb6Var.setPermanent(true);
        ?? imageView2 = new ImageView(context);
        this.i1 = imageView2;
        z99 z99Var = new z99(2131624190, am.M(90.0f), am.M(90.0f), false, null);
        this.j1 = z99Var;
        z99Var.L(42);
        imageView2.setAnimation(z99Var);
        bb6Var.e(0, null, false);
        bb6Var.b(true);
        bb6Var.setDelegate(new e68(this, (byte) 3));
        TextView textView = new TextView(context);
        textView.setText(jh6.M0(2131748879, null));
        textView.setTypeface(am.o());
        textView.setTextSize(1, 20.0f);
        textView.setGravity(1);
        hxb.X(textView, jwb.G6, null);
        TextView textView2 = new TextView(context);
        if (z) {
            i = 2131748637;
        } else {
            i = 2131748638;
        }
        textView2.setText(jh6.M0(i, null));
        textView2.setTextSize(1, 14.0f);
        textView2.setGravity(1);
        hxb.X(textView2, jwb.j5, null);
        textView2.setLineSpacing(textView2.getLineSpacingExtra(), textView2.getLineSpacingMultiplier() * 1.1f);
        TextView textView3 = new TextView(context);
        this.h1 = textView3;
        textView3.setText(jh6.M0(2131748422, null));
        textView3.setGravity(17);
        textView3.setEllipsize(TextUtils.TruncateAt.END);
        textView3.setSingleLine(true);
        textView3.setTypeface(am.o());
        textView3.setTextSize(1, 14.0f);
        int i3 = jwb.Di;
        hxb.X(textView3, i3, null);
        int M3 = am.M(8.0f);
        int o = vo2.o(jwb.x0(null, i3, false), 120);
        pg0 i0 = jwb.i0(M3, M3, M3, M3, 0, o, o);
        dxb g = hxb.g(i3, 120);
        textView3.setBackground(i0);
        hxb.j(textView3, i0, null, g, null);
        textView3.setLetterSpacing(0.025f);
        textView3.setOnClickListener(new n15(this, chatFull, ei5Var, (byte) 15));
        linearLayout.addView((View) imageView2, b1f.t(90, 90, 1, 0, 33, 0, 0));
        linearLayout.addView(textView, b1f.t(-1, -2, 1, 60, 10, 60, 0));
        linearLayout.addView(textView2, b1f.t(-1, -2, 1, 28, 7, 28, 2));
        linearLayout.addView(bb6Var, b1f.o(-1, -2));
        linearLayout.addView(textView3, b1f.t(-1, 48, 1, 14, -2, 14, 6));
        NestedScrollView nestedScrollView = new NestedScrollView(context);
        nestedScrollView.setVerticalScrollBarEnabled(false);
        nestedScrollView.addView(frameLayout);
        this.N = nestedScrollView;
        TLRPC.Chat M0 = li7.s1(djc.t0).M0(Long.valueOf(j));
        if (M0 != null && ve2.t0(M0)) {
            bb6Var.setLink("https://t.me/" + ve2.K(M0, false));
            textView3.setVisibility(8);
        } else if (chatFull != null && (tL_chatInviteExported = chatFull.exported_invite) != null) {
            bb6Var.setLink(tL_chatInviteExported.link);
        } else {
            z2 = false;
            y0(false);
            imageView2.setBackground(jwb.K(am.M(90.0f), jwb.x0(null, i3, z2)));
            int M4 = am.M(8.0f);
            int o2 = vo2.o(jwb.x0(null, i3, z2), 120);
            textView3.setBackground(jwb.i0(M4, M4, M4, M4, 0, o2, o2));
            int x0 = jwb.x0(null, jwb.Hi, z2);
            z99Var.M(x0, "Top");
            z99Var.M(x0, "Bottom");
            z99Var.M(x0, "Center");
            bb6Var.h();
            int x02 = jwb.x0(null, jwb.h5, z2);
            this.p1 = x02;
            o0(x02);
            this.o1 = x0;
        }
        z2 = false;
        imageView2.setBackground(jwb.K(am.M(90.0f), jwb.x0(null, i3, z2)));
        int M42 = am.M(8.0f);
        int o22 = vo2.o(jwb.x0(null, i3, z2), 120);
        textView3.setBackground(jwb.i0(M42, M42, M42, M42, 0, o22, o22));
        int x03 = jwb.x0(null, jwb.Hi, z2);
        z99Var.M(x03, "Top");
        z99Var.M(x03, "Bottom");
        z99Var.M(x03, "Center");
        bb6Var.h();
        int x022 = jwb.x0(null, jwb.h5, z2);
        this.p1 = x022;
        o0(x022);
        this.o1 = x03;
    }

    @Override
    public final ArrayList P() {
        return new ArrayList();
    }

    @Override
    public final void l0() {
        super.l0();
        try {
            ca9 ca9Var = this.i1;
            if (ca9Var != null) {
                jwb.C1(jwb.x0(null, jwb.Di, false), ca9Var.getBackground());
            }
            int o = vo2.o(jwb.x0(null, jwb.Di, false), 120);
            TextView textView = this.h1;
            if (textView != null && o != this.q1) {
                this.q1 = o;
                jwb.H1(textView.getBackground(), o, true);
            }
            int x0 = jwb.x0(null, jwb.Hi, false);
            z99 z99Var = this.j1;
            if (z99Var != null && x0 != this.o1) {
                this.o1 = x0;
                z99Var.M(x0, "Top");
                z99Var.M(x0, "Bottom");
                z99Var.M(x0, "Center");
            }
            int x02 = jwb.x0(null, jwb.h5, false);
            if (x02 != this.p1) {
                this.p1 = x02;
                o0(x02);
            }
        } catch (Exception e) {
            lf4.g(e, true);
        }
    }

    @Override
    public final void show() {
        super.show();
        am.g3(new w48(this, (byte) 15), 50L);
    }

    @Override
    public final void y(HashSet hashSet) {
        hashSet.add(Integer.valueOf(jwb.n6));
        hashSet.add(Integer.valueOf(jwb.Hi));
    }

    public final void y0(boolean z) {
        if (this.m1) {
            return;
        }
        this.m1 = true;
        TLRPC.TL_messages_exportChatInvite tL_messages_exportChatInvite = new TLRPC.TL_messages_exportChatInvite();
        tL_messages_exportChatInvite.legacy_revoke_permanent = true;
        tL_messages_exportChatInvite.peer = li7.s1(this.a).j1(-this.l1);
        ConnectionsManager.getInstance(this.a).sendRequest(tL_messages_exportChatInvite, new ca1((byte) 9, this, z));
    }

    public final void z0(TLRPC.ChatFull chatFull, ei5 ei5Var) {
        zp6 zp6Var = new zp6(chatFull.id, 0, 0L);
        zp6Var.n0(chatFull, chatFull.exported_invite);
        ei5Var.presentFragment(zp6Var);
        super.dismiss();
    }
}
