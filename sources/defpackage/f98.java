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
public final class f98 extends my0 {
    public final TextView l1;
    public final t49 m1;
    public final q49 n1;
    public final g76 o1;
    public final long p1;
    public boolean q1;
    public TLRPC.TL_chatInviteExported r1;
    public int s1;
    public int t1;
    public int u1;

    public f98(Context context, le5 le5Var, TLRPC.ChatFull chatFull, long j, boolean z) {
        super(context, false);
        int i;
        boolean z2;
        TLRPC.TL_chatInviteExported tL_chatInviteExported;
        this.p1 = j;
        this.r0 = true;
        this.w0 = false;
        this.v0 = false;
        L(brb.d6);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.addView(linearLayout);
        ImageView imageView = new ImageView(context);
        int i2 = brb.i6;
        hg0 f0 = brb.f0(brb.v0(i2, this.J0), 1, -1);
        wrb M = asb.M(i2);
        wqb wqbVar = this.J0;
        imageView.setBackground(f0);
        asb.j(imageView, f0, null, M, wqbVar);
        asb.s(imageView, brb.Aj, this.J0, PorterDuff.Mode.SRC_ATOP);
        imageView.setImageResource(2131231313);
        imageView.setOnClickListener(new b97(this, (byte) 11));
        int L = hm.L(8.0f);
        imageView.setPadding(L, L, L, L);
        frameLayout.addView(imageView, dve.d(36, 36.0f, 8388661, 6.0f, 8.0f, 8.0f, 0.0f));
        g76 g76Var = new g76(context, le5Var, this, true, z);
        this.o1 = g76Var;
        g76Var.setPermanent(true);
        ?? imageView2 = new ImageView(context);
        this.m1 = imageView2;
        q49 q49Var = new q49(2131624187, hm.L(90.0f), hm.L(90.0f), false, null);
        this.n1 = q49Var;
        q49Var.K(42);
        imageView2.setAnimation(q49Var);
        g76Var.d(0, null, false);
        g76Var.b(true);
        g76Var.setDelegate(new ez7(this, (byte) 5));
        TextView textView = new TextView(context);
        textView.setText(nd6.M0(2131748871, null));
        textView.setTypeface(hm.o());
        textView.setTextSize(1, 20.0f);
        textView.setGravity(1);
        asb.X(textView, brb.G6, null);
        TextView textView2 = new TextView(context);
        if (z) {
            i = 2131748632;
        } else {
            i = 2131748633;
        }
        textView2.setText(nd6.M0(i, null));
        textView2.setTextSize(1, 14.0f);
        textView2.setGravity(1);
        asb.X(textView2, brb.j5, null);
        textView2.setLineSpacing(textView2.getLineSpacingExtra(), textView2.getLineSpacingMultiplier() * 1.1f);
        TextView textView3 = new TextView(context);
        this.l1 = textView3;
        textView3.setText(nd6.M0(2131748417, null));
        textView3.setGravity(17);
        textView3.setEllipsize(TextUtils.TruncateAt.END);
        textView3.setSingleLine(true);
        textView3.setTypeface(hm.o());
        textView3.setTextSize(1, 14.0f);
        int i3 = brb.Fi;
        asb.X(textView3, i3, null);
        int L2 = hm.L(8.0f);
        int p = co2.p(brb.w0(null, i3, false), 120);
        hg0 i0 = brb.i0(L2, L2, L2, L2, 0, p, p);
        wrb g = asb.g(i3, 120);
        textView3.setBackground(i0);
        asb.j(textView3, i0, null, g, null);
        textView3.setLetterSpacing(0.025f);
        textView3.setOnClickListener(new ey4(this, chatFull, le5Var, (byte) 15));
        linearLayout.addView((View) imageView2, dve.t(90, 90, 1, 0, 33, 0, 0));
        linearLayout.addView(textView, dve.t(-1, -2, 1, 60, 10, 60, 0));
        linearLayout.addView(textView2, dve.t(-1, -2, 1, 28, 7, 28, 2));
        linearLayout.addView(g76Var, dve.o(-1, -2));
        linearLayout.addView(textView3, dve.t(-1, 48, 1, 14, -2, 14, 6));
        NestedScrollView nestedScrollView = new NestedScrollView(context);
        nestedScrollView.setVerticalScrollBarEnabled(false);
        nestedScrollView.addView(frameLayout);
        this.O = nestedScrollView;
        TLRPC.Chat N0 = ye7.t1(aec.t0).N0(Long.valueOf(j));
        if (N0 != null && de2.t0(N0)) {
            g76Var.setLink("https://t.me/" + de2.K(N0, false));
            textView3.setVisibility(8);
        } else if (chatFull != null && (tL_chatInviteExported = chatFull.exported_invite) != null) {
            g76Var.setLink(tL_chatInviteExported.link);
        } else {
            z2 = false;
            E0(false);
            imageView2.setBackground(brb.K(hm.L(90.0f), brb.w0(null, i3, z2)));
            int L3 = hm.L(8.0f);
            int p2 = co2.p(brb.w0(null, i3, z2), 120);
            textView3.setBackground(brb.i0(L3, L3, L3, L3, 0, p2, p2));
            int w0 = brb.w0(null, brb.Ji, z2);
            q49Var.L(w0, "Top");
            q49Var.L(w0, "Bottom");
            q49Var.L(w0, "Center");
            g76Var.f();
            int w02 = brb.w0(null, brb.h5, z2);
            this.t1 = w02;
            t0(w02);
            this.s1 = w0;
        }
        z2 = false;
        imageView2.setBackground(brb.K(hm.L(90.0f), brb.w0(null, i3, z2)));
        int L32 = hm.L(8.0f);
        int p22 = co2.p(brb.w0(null, i3, z2), 120);
        textView3.setBackground(brb.i0(L32, L32, L32, L32, 0, p22, p22));
        int w03 = brb.w0(null, brb.Ji, z2);
        q49Var.L(w03, "Top");
        q49Var.L(w03, "Bottom");
        q49Var.L(w03, "Center");
        g76Var.f();
        int w022 = brb.w0(null, brb.h5, z2);
        this.t1 = w022;
        t0(w022);
        this.s1 = w03;
    }

    public final void E0(boolean z) {
        if (this.q1) {
            return;
        }
        this.q1 = true;
        TLRPC.TL_messages_exportChatInvite tL_messages_exportChatInvite = new TLRPC.TL_messages_exportChatInvite();
        tL_messages_exportChatInvite.legacy_revoke_permanent = true;
        tL_messages_exportChatInvite.peer = ye7.t1(this.a).k1(-this.p1);
        ConnectionsManager.getInstance(this.a).sendRequest(tL_messages_exportChatInvite, new t91((byte) 9, this, z));
    }

    public final void F0(TLRPC.ChatFull chatFull, le5 le5Var) {
        cm6 cm6Var = new cm6(chatFull.id, 0, 0L);
        cm6Var.m0(chatFull, chatFull.exported_invite);
        le5Var.presentFragment(cm6Var);
        super.dismiss();
    }

    @Override
    public final ArrayList S() {
        return new ArrayList();
    }

    @Override
    public final void q0() {
        super.q0();
        try {
            t49 t49Var = this.m1;
            if (t49Var != null) {
                brb.A1(brb.w0(null, brb.Fi, false), t49Var.getBackground());
            }
            int p = co2.p(brb.w0(null, brb.Fi, false), 120);
            TextView textView = this.l1;
            if (textView != null && p != this.u1) {
                this.u1 = p;
                brb.F1(textView.getBackground(), p, true);
            }
            int w0 = brb.w0(null, brb.Ji, false);
            q49 q49Var = this.n1;
            if (q49Var != null && w0 != this.s1) {
                this.s1 = w0;
                q49Var.L(w0, "Top");
                q49Var.L(w0, "Bottom");
                q49Var.L(w0, "Center");
            }
            int w02 = brb.w0(null, brb.h5, false);
            if (w02 != this.t1) {
                this.t1 = w02;
                t0(w02);
            }
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }

    @Override
    public final void show() {
        super.show();
        hm.d3(new z48(this, (byte) 6), 50L);
    }

    @Override
    public final void z(HashSet hashSet) {
        hashSet.add(Integer.valueOf(brb.n6));
        hashSet.add(Integer.valueOf(brb.Ji));
    }
}
