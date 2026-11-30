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
public final class u88 extends nx0 {
    public final TextView l1;
    public final m49 m1;
    public final j49 n1;
    public final l66 o1;
    public final long p1;
    public boolean q1;
    public TLRPC.TL_chatInviteExported r1;
    public int s1;
    public int t1;
    public int u1;

    public u88(Context context, pd5 pd5Var, TLRPC.ChatFull chatFull, long j, boolean z) {
        super(context, false);
        int i;
        boolean z2;
        TLRPC.TL_chatInviteExported tL_chatInviteExported;
        this.p1 = j;
        this.r0 = true;
        this.w0 = false;
        this.v0 = false;
        L(pqb.d6);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.addView(linearLayout);
        ImageView imageView = new ImageView(context);
        int i2 = pqb.i6;
        hf0 f0 = pqb.f0(pqb.v0(i2, this.J0), 1, -1);
        jrb M = nrb.M(i2);
        kqb kqbVar = this.J0;
        imageView.setBackground(f0);
        nrb.j(imageView, f0, null, M, kqbVar);
        nrb.s(imageView, pqb.Aj, this.J0, PorterDuff.Mode.SRC_ATOP);
        imageView.setImageResource(2131231315);
        imageView.setOnClickListener(new ls7(this, (byte) 9));
        int M2 = gl.M(8.0f);
        imageView.setPadding(M2, M2, M2, M2);
        frameLayout.addView(imageView, que.d(36, 36.0f, 8388661, 6.0f, 8.0f, 8.0f, 0.0f));
        l66 l66Var = new l66(context, pd5Var, this, true, z);
        this.o1 = l66Var;
        l66Var.setPermanent(true);
        ?? imageView2 = new ImageView(context);
        this.m1 = imageView2;
        j49 j49Var = new j49(2131624189, gl.M(90.0f), gl.M(90.0f), false, null);
        this.n1 = j49Var;
        j49Var.K(42);
        imageView2.setAnimation(j49Var);
        l66Var.d(0, null, false);
        l66Var.b(true);
        l66Var.setDelegate(new t08(this, (byte) 3));
        TextView textView = new TextView(context);
        textView.setText(sc6.M0(2131748895, null));
        textView.setTypeface(gl.o());
        textView.setTextSize(1, 20.0f);
        textView.setGravity(1);
        nrb.X(textView, pqb.G6, null);
        TextView textView2 = new TextView(context);
        if (z) {
            i = 2131748656;
        } else {
            i = 2131748657;
        }
        textView2.setText(sc6.M0(i, null));
        textView2.setTextSize(1, 14.0f);
        textView2.setGravity(1);
        nrb.X(textView2, pqb.j5, null);
        textView2.setLineSpacing(textView2.getLineSpacingExtra(), textView2.getLineSpacingMultiplier() * 1.1f);
        TextView textView3 = new TextView(context);
        this.l1 = textView3;
        textView3.setText(sc6.M0(2131748441, null));
        textView3.setGravity(17);
        textView3.setEllipsize(TextUtils.TruncateAt.END);
        textView3.setSingleLine(true);
        textView3.setTypeface(gl.o());
        textView3.setTextSize(1, 14.0f);
        int i3 = pqb.Fi;
        nrb.X(textView3, i3, null);
        int M3 = gl.M(8.0f);
        int o = en2.o(pqb.w0(null, i3, false), 120);
        hf0 i0 = pqb.i0(M3, M3, M3, M3, 0, o, o);
        jrb g = nrb.g(i3, 120);
        textView3.setBackground(i0);
        nrb.j(textView3, i0, null, g, null);
        textView3.setLetterSpacing(0.025f);
        textView3.setOnClickListener(new ix4(this, chatFull, pd5Var, (byte) 15));
        linearLayout.addView((View) imageView2, que.t(90, 90, 1, 0, 33, 0, 0));
        linearLayout.addView(textView, que.t(-1, -2, 1, 60, 10, 60, 0));
        linearLayout.addView(textView2, que.t(-1, -2, 1, 28, 7, 28, 2));
        linearLayout.addView(l66Var, que.o(-1, -2));
        linearLayout.addView(textView3, que.t(-1, 48, 1, 14, -2, 14, 6));
        NestedScrollView nestedScrollView = new NestedScrollView(context);
        nestedScrollView.setVerticalScrollBarEnabled(false);
        nestedScrollView.addView(frameLayout);
        this.O = nestedScrollView;
        TLRPC.Chat M0 = ce7.s1(pdc.t0).M0(Long.valueOf(j));
        if (M0 != null && fd2.t0(M0)) {
            l66Var.setLink("https://t.me/" + fd2.K(M0, false));
            textView3.setVisibility(8);
        } else if (chatFull != null && (tL_chatInviteExported = chatFull.exported_invite) != null) {
            l66Var.setLink(tL_chatInviteExported.link);
        } else {
            z2 = false;
            E0(false);
            imageView2.setBackground(pqb.K(gl.M(90.0f), pqb.w0(null, i3, z2)));
            int M4 = gl.M(8.0f);
            int o2 = en2.o(pqb.w0(null, i3, z2), 120);
            textView3.setBackground(pqb.i0(M4, M4, M4, M4, 0, o2, o2));
            int w0 = pqb.w0(null, pqb.Ji, z2);
            j49Var.L(w0, "Top");
            j49Var.L(w0, "Bottom");
            j49Var.L(w0, "Center");
            l66Var.f();
            int w02 = pqb.w0(null, pqb.h5, z2);
            this.t1 = w02;
            s0(w02);
            this.s1 = w0;
        }
        z2 = false;
        imageView2.setBackground(pqb.K(gl.M(90.0f), pqb.w0(null, i3, z2)));
        int M42 = gl.M(8.0f);
        int o22 = en2.o(pqb.w0(null, i3, z2), 120);
        textView3.setBackground(pqb.i0(M42, M42, M42, M42, 0, o22, o22));
        int w03 = pqb.w0(null, pqb.Ji, z2);
        j49Var.L(w03, "Top");
        j49Var.L(w03, "Bottom");
        j49Var.L(w03, "Center");
        l66Var.f();
        int w022 = pqb.w0(null, pqb.h5, z2);
        this.t1 = w022;
        s0(w022);
        this.s1 = w03;
    }

    @Override
    public final void A(HashSet hashSet) {
        hashSet.add(Integer.valueOf(pqb.n6));
        hashSet.add(Integer.valueOf(pqb.Ji));
    }

    public final void E0(boolean z) {
        if (this.q1) {
            return;
        }
        this.q1 = true;
        TLRPC.TL_messages_exportChatInvite tL_messages_exportChatInvite = new TLRPC.TL_messages_exportChatInvite();
        tL_messages_exportChatInvite.legacy_revoke_permanent = true;
        tL_messages_exportChatInvite.peer = ce7.s1(this.a).j1(-this.p1);
        ConnectionsManager.getInstance(this.a).sendRequest(tL_messages_exportChatInvite, new s81((byte) 9, this, z));
    }

    public final void F0(TLRPC.ChatFull chatFull, pd5 pd5Var) {
        hl6 hl6Var = new hl6(chatFull.id, 0, 0L);
        hl6Var.k0(chatFull, chatFull.exported_invite);
        pd5Var.presentFragment(hl6Var);
        super.dismiss();
    }

    @Override
    public final ArrayList S() {
        return new ArrayList();
    }

    @Override
    public final void p0() {
        super.p0();
        try {
            m49 m49Var = this.m1;
            if (m49Var != null) {
                pqb.A1(pqb.w0(null, pqb.Fi, false), m49Var.getBackground());
            }
            int o = en2.o(pqb.w0(null, pqb.Fi, false), 120);
            TextView textView = this.l1;
            if (textView != null && o != this.u1) {
                this.u1 = o;
                pqb.F1(textView.getBackground(), o, true);
            }
            int w0 = pqb.w0(null, pqb.Ji, false);
            j49 j49Var = this.n1;
            if (j49Var != null && w0 != this.s1) {
                this.s1 = w0;
                j49Var.L(w0, "Top");
                j49Var.L(w0, "Bottom");
                j49Var.L(w0, "Center");
            }
            int w02 = pqb.w0(null, pqb.h5, false);
            if (w02 != this.t1) {
                this.t1 = w02;
                s0(w02);
            }
        } catch (Exception e) {
            yc4.g(e, true);
        }
    }

    @Override
    public final void show() {
        super.show();
        gl.e3(new h58(this, (byte) 4), 50L);
    }
}
