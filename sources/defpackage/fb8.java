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
public final class fb8 extends yx0 {
    public final TextView h1;
    public final u69 i1;
    public final r69 j1;
    public final m86 k1;
    public final long l1;
    public boolean m1;
    public TLRPC.TL_chatInviteExported n1;
    public int o1;
    public int p1;
    public int q1;

    public fb8(Context context, sf5 sf5Var, TLRPC.ChatFull chatFull, long j, boolean z) {
        super(context, false);
        int i;
        boolean z2;
        TLRPC.TL_chatInviteExported tL_chatInviteExported;
        this.l1 = j;
        this.p0 = true;
        this.u0 = false;
        this.t0 = false;
        I(ctb.d6);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.addView(linearLayout);
        ImageView imageView = new ImageView(context);
        int i2 = ctb.i6;
        rf0 f0 = ctb.f0(ctb.v0(i2, this.H0), 1, -1);
        wtb M = aub.M(i2);
        ysb ysbVar = this.H0;
        imageView.setBackground(f0);
        aub.j(imageView, f0, null, M, ysbVar);
        aub.s(imageView, ctb.Aj, this.H0, PorterDuff.Mode.SRC_ATOP);
        imageView.setImageResource(2131231315);
        imageView.setOnClickListener(new xu7(this, (byte) 9));
        int M2 = gl.M(8.0f);
        imageView.setPadding(M2, M2, M2, M2);
        frameLayout.addView(imageView, uxe.d(36, 36.0f, 8388661, 6.0f, 8.0f, 8.0f, 0.0f));
        m86 m86Var = new m86(context, sf5Var, this, true, z);
        this.k1 = m86Var;
        m86Var.setPermanent(true);
        ?? imageView2 = new ImageView(context);
        this.i1 = imageView2;
        r69 r69Var = new r69(2131624189, gl.M(90.0f), gl.M(90.0f), false, null);
        this.j1 = r69Var;
        r69Var.K(42);
        imageView2.setAnimation(r69Var);
        m86Var.d(0, null, false);
        m86Var.b(true);
        m86Var.setDelegate(new d38(this, (byte) 3));
        TextView textView = new TextView(context);
        textView.setText(ve6.M0(2131748895, null));
        textView.setTypeface(gl.o());
        textView.setTextSize(1, 20.0f);
        textView.setGravity(1);
        aub.X(textView, ctb.G6, null);
        TextView textView2 = new TextView(context);
        if (z) {
            i = 2131748656;
        } else {
            i = 2131748657;
        }
        textView2.setText(ve6.M0(i, null));
        textView2.setTextSize(1, 14.0f);
        textView2.setGravity(1);
        aub.X(textView2, ctb.j5, null);
        textView2.setLineSpacing(textView2.getLineSpacingExtra(), textView2.getLineSpacingMultiplier() * 1.1f);
        TextView textView3 = new TextView(context);
        this.h1 = textView3;
        textView3.setText(ve6.M0(2131748441, null));
        textView3.setGravity(17);
        textView3.setEllipsize(TextUtils.TruncateAt.END);
        textView3.setSingleLine(true);
        textView3.setTypeface(gl.o());
        textView3.setTextSize(1, 14.0f);
        int i3 = ctb.Fi;
        aub.X(textView3, i3, null);
        int M3 = gl.M(8.0f);
        int o = yn2.o(ctb.w0(null, i3, false), 120);
        rf0 i0 = ctb.i0(M3, M3, M3, M3, 0, o, o);
        wtb g = aub.g(i3, 120);
        textView3.setBackground(i0);
        aub.j(textView3, i0, null, g, null);
        textView3.setLetterSpacing(0.025f);
        textView3.setOnClickListener(new az4(this, chatFull, sf5Var, (byte) 15));
        linearLayout.addView((View) imageView2, uxe.t(90, 90, 1, 0, 33, 0, 0));
        linearLayout.addView(textView, uxe.t(-1, -2, 1, 60, 10, 60, 0));
        linearLayout.addView(textView2, uxe.t(-1, -2, 1, 28, 7, 28, 2));
        linearLayout.addView(m86Var, uxe.o(-1, -2));
        linearLayout.addView(textView3, uxe.t(-1, 48, 1, 14, -2, 14, 6));
        NestedScrollView nestedScrollView = new NestedScrollView(context);
        nestedScrollView.setVerticalScrollBarEnabled(false);
        nestedScrollView.addView(frameLayout);
        this.N = nestedScrollView;
        TLRPC.Chat M0 = fg7.s1(bgc.t0).M0(Long.valueOf(j));
        if (M0 != null && ae2.t0(M0)) {
            m86Var.setLink("https://t.me/" + ae2.K(M0, false));
            textView3.setVisibility(8);
        } else if (chatFull != null && (tL_chatInviteExported = chatFull.exported_invite) != null) {
            m86Var.setLink(tL_chatInviteExported.link);
        } else {
            z2 = false;
            y0(false);
            imageView2.setBackground(ctb.K(gl.M(90.0f), ctb.w0(null, i3, z2)));
            int M4 = gl.M(8.0f);
            int o2 = yn2.o(ctb.w0(null, i3, z2), 120);
            textView3.setBackground(ctb.i0(M4, M4, M4, M4, 0, o2, o2));
            int w0 = ctb.w0(null, ctb.Ji, z2);
            r69Var.L(w0, "Top");
            r69Var.L(w0, "Bottom");
            r69Var.L(w0, "Center");
            m86Var.f();
            int w02 = ctb.w0(null, ctb.h5, z2);
            this.p1 = w02;
            o0(w02);
            this.o1 = w0;
        }
        z2 = false;
        imageView2.setBackground(ctb.K(gl.M(90.0f), ctb.w0(null, i3, z2)));
        int M42 = gl.M(8.0f);
        int o22 = yn2.o(ctb.w0(null, i3, z2), 120);
        textView3.setBackground(ctb.i0(M42, M42, M42, M42, 0, o22, o22));
        int w03 = ctb.w0(null, ctb.Ji, z2);
        r69Var.L(w03, "Top");
        r69Var.L(w03, "Bottom");
        r69Var.L(w03, "Center");
        m86Var.f();
        int w022 = ctb.w0(null, ctb.h5, z2);
        this.p1 = w022;
        o0(w022);
        this.o1 = w03;
    }

    @Override
    public final ArrayList P() {
        return new ArrayList();
    }

    @Override
    public final void l0() {
        super.l0();
        try {
            u69 u69Var = this.i1;
            if (u69Var != null) {
                ctb.A1(ctb.w0(null, ctb.Fi, false), u69Var.getBackground());
            }
            int o = yn2.o(ctb.w0(null, ctb.Fi, false), 120);
            TextView textView = this.h1;
            if (textView != null && o != this.q1) {
                this.q1 = o;
                ctb.F1(textView.getBackground(), o, true);
            }
            int w0 = ctb.w0(null, ctb.Ji, false);
            r69 r69Var = this.j1;
            if (r69Var != null && w0 != this.o1) {
                this.o1 = w0;
                r69Var.L(w0, "Top");
                r69Var.L(w0, "Bottom");
                r69Var.L(w0, "Center");
            }
            int w02 = ctb.w0(null, ctb.h5, false);
            if (w02 != this.p1) {
                this.p1 = w02;
                o0(w02);
            }
        } catch (Exception e) {
            ae4.g(e, true);
        }
    }

    @Override
    public final void show() {
        super.show();
        gl.e3(new a78(this, (byte) 6), 50L);
    }

    @Override
    public final void y(HashSet hashSet) {
        hashSet.add(Integer.valueOf(ctb.n6));
        hashSet.add(Integer.valueOf(ctb.Ji));
    }

    public final void y0(boolean z) {
        if (this.m1) {
            return;
        }
        this.m1 = true;
        TLRPC.TL_messages_exportChatInvite tL_messages_exportChatInvite = new TLRPC.TL_messages_exportChatInvite();
        tL_messages_exportChatInvite.legacy_revoke_permanent = true;
        tL_messages_exportChatInvite.peer = fg7.s1(this.a).j1(-this.l1);
        ConnectionsManager.getInstance(this.a).sendRequest(tL_messages_exportChatInvite, new e91((byte) 9, this, z));
    }

    public final void z0(TLRPC.ChatFull chatFull, sf5 sf5Var) {
        jn6 jn6Var = new jn6(chatFull.id, 0, 0L);
        jn6Var.l0(chatFull, chatFull.exported_invite);
        sf5Var.presentFragment(jn6Var);
        super.dismiss();
    }
}
