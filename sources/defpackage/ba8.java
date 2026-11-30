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
public final class ba8 extends nx0 {
    public final TextView l1;
    public final s59 m1;
    public final p59 n1;
    public final p76 o1;
    public final long p1;
    public boolean q1;
    public TLRPC.TL_chatInviteExported r1;
    public int s1;
    public int t1;
    public int u1;

    public ba8(Context context, te5 te5Var, TLRPC.ChatFull chatFull, long j, boolean z) {
        super(context, false);
        int i;
        boolean z2;
        TLRPC.TL_chatInviteExported tL_chatInviteExported;
        this.p1 = j;
        this.r0 = true;
        this.w0 = false;
        this.v0 = false;
        L(xrb.d6);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.addView(linearLayout);
        ImageView imageView = new ImageView(context);
        int i2 = xrb.i6;
        hf0 f0 = xrb.f0(xrb.v0(i2, this.J0), 1, -1);
        rsb M = vsb.M(i2);
        trb trbVar = this.J0;
        imageView.setBackground(f0);
        vsb.j(imageView, f0, null, M, trbVar);
        vsb.s(imageView, xrb.Aj, this.J0, PorterDuff.Mode.SRC_ATOP);
        imageView.setImageResource(2131231315);
        imageView.setOnClickListener(new tt7(this, (byte) 9));
        int M2 = hl.M(8.0f);
        imageView.setPadding(M2, M2, M2, M2);
        frameLayout.addView(imageView, rwe.d(36, 36.0f, 8388661, 6.0f, 8.0f, 8.0f, 0.0f));
        p76 p76Var = new p76(context, te5Var, this, true, z);
        this.o1 = p76Var;
        p76Var.setPermanent(true);
        ?? imageView2 = new ImageView(context);
        this.m1 = imageView2;
        p59 p59Var = new p59(2131624189, hl.M(90.0f), hl.M(90.0f), false, null);
        this.n1 = p59Var;
        p59Var.K(42);
        imageView2.setAnimation(p59Var);
        p76Var.d(0, null, false);
        p76Var.b(true);
        p76Var.setDelegate(new o28(this, (byte) 2));
        TextView textView = new TextView(context);
        textView.setText(xd6.M0(2131748895, null));
        textView.setTypeface(hl.o());
        textView.setTextSize(1, 20.0f);
        textView.setGravity(1);
        vsb.X(textView, xrb.G6, null);
        TextView textView2 = new TextView(context);
        if (z) {
            i = 2131748656;
        } else {
            i = 2131748657;
        }
        textView2.setText(xd6.M0(i, null));
        textView2.setTextSize(1, 14.0f);
        textView2.setGravity(1);
        vsb.X(textView2, xrb.j5, null);
        textView2.setLineSpacing(textView2.getLineSpacingExtra(), textView2.getLineSpacingMultiplier() * 1.1f);
        TextView textView3 = new TextView(context);
        this.l1 = textView3;
        textView3.setText(xd6.M0(2131748441, null));
        textView3.setGravity(17);
        textView3.setEllipsize(TextUtils.TruncateAt.END);
        textView3.setSingleLine(true);
        textView3.setTypeface(hl.o());
        textView3.setTextSize(1, 14.0f);
        int i3 = xrb.Fi;
        vsb.X(textView3, i3, null);
        int M3 = hl.M(8.0f);
        int o = fn2.o(xrb.w0(null, i3, false), 120);
        hf0 i0 = xrb.i0(M3, M3, M3, M3, 0, o, o);
        rsb g = vsb.g(i3, 120);
        textView3.setBackground(i0);
        vsb.j(textView3, i0, null, g, null);
        textView3.setLetterSpacing(0.025f);
        textView3.setOnClickListener(new dy4(this, chatFull, te5Var, (byte) 15));
        linearLayout.addView((View) imageView2, rwe.t(90, 90, 1, 0, 33, 0, 0));
        linearLayout.addView(textView, rwe.t(-1, -2, 1, 60, 10, 60, 0));
        linearLayout.addView(textView2, rwe.t(-1, -2, 1, 28, 7, 28, 2));
        linearLayout.addView(p76Var, rwe.o(-1, -2));
        linearLayout.addView(textView3, rwe.t(-1, 48, 1, 14, -2, 14, 6));
        NestedScrollView nestedScrollView = new NestedScrollView(context);
        nestedScrollView.setVerticalScrollBarEnabled(false);
        nestedScrollView.addView(frameLayout);
        this.O = nestedScrollView;
        TLRPC.Chat M0 = ef7.s1(wec.t0).M0(Long.valueOf(j));
        if (M0 != null && gd2.t0(M0)) {
            p76Var.setLink("https://t.me/" + gd2.K(M0, false));
            textView3.setVisibility(8);
        } else if (chatFull != null && (tL_chatInviteExported = chatFull.exported_invite) != null) {
            p76Var.setLink(tL_chatInviteExported.link);
        } else {
            z2 = false;
            E0(false);
            imageView2.setBackground(xrb.K(hl.M(90.0f), xrb.w0(null, i3, z2)));
            int M4 = hl.M(8.0f);
            int o2 = fn2.o(xrb.w0(null, i3, z2), 120);
            textView3.setBackground(xrb.i0(M4, M4, M4, M4, 0, o2, o2));
            int w0 = xrb.w0(null, xrb.Ji, z2);
            p59Var.L(w0, "Top");
            p59Var.L(w0, "Bottom");
            p59Var.L(w0, "Center");
            p76Var.f();
            int w02 = xrb.w0(null, xrb.h5, z2);
            this.t1 = w02;
            t0(w02);
            this.s1 = w0;
        }
        z2 = false;
        imageView2.setBackground(xrb.K(hl.M(90.0f), xrb.w0(null, i3, z2)));
        int M42 = hl.M(8.0f);
        int o22 = fn2.o(xrb.w0(null, i3, z2), 120);
        textView3.setBackground(xrb.i0(M42, M42, M42, M42, 0, o22, o22));
        int w03 = xrb.w0(null, xrb.Ji, z2);
        p59Var.L(w03, "Top");
        p59Var.L(w03, "Bottom");
        p59Var.L(w03, "Center");
        p76Var.f();
        int w022 = xrb.w0(null, xrb.h5, z2);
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
        tL_messages_exportChatInvite.peer = ef7.s1(this.a).j1(-this.p1);
        ConnectionsManager.getInstance(this.a).sendRequest(tL_messages_exportChatInvite, new s81((byte) 9, this, z));
    }

    public final void F0(TLRPC.ChatFull chatFull, te5 te5Var) {
        lm6 lm6Var = new lm6(chatFull.id, 0, 0L);
        lm6Var.l0(chatFull, chatFull.exported_invite);
        te5Var.presentFragment(lm6Var);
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
            s59 s59Var = this.m1;
            if (s59Var != null) {
                xrb.A1(xrb.w0(null, xrb.Fi, false), s59Var.getBackground());
            }
            int o = fn2.o(xrb.w0(null, xrb.Fi, false), 120);
            TextView textView = this.l1;
            if (textView != null && o != this.u1) {
                this.u1 = o;
                xrb.F1(textView.getBackground(), o, true);
            }
            int w0 = xrb.w0(null, xrb.Ji, false);
            p59 p59Var = this.n1;
            if (p59Var != null && w0 != this.s1) {
                this.s1 = w0;
                p59Var.L(w0, "Top");
                p59Var.L(w0, "Bottom");
                p59Var.L(w0, "Center");
            }
            int w02 = xrb.w0(null, xrb.h5, false);
            if (w02 != this.t1) {
                this.t1 = w02;
                t0(w02);
            }
        } catch (Exception e) {
            ed4.g(e, true);
        }
    }

    @Override
    public final void show() {
        super.show();
        hl.e3(new a68(this, (byte) 5), 50L);
    }

    @Override
    public final void z(HashSet hashSet) {
        hashSet.add(Integer.valueOf(xrb.n6));
        hashSet.add(Integer.valueOf(xrb.Ji));
    }
}
