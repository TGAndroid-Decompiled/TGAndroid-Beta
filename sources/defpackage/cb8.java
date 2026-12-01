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
public final class cb8 extends yx0 {
    public final TextView h1;
    public final r69 i1;
    public final o69 j1;
    public final l86 k1;
    public final long l1;
    public boolean m1;
    public TLRPC.TL_chatInviteExported n1;
    public int o1;
    public int p1;
    public int q1;

    public cb8(Context context, rf5 rf5Var, TLRPC.ChatFull chatFull, long j, boolean z) {
        super(context, false);
        int i;
        boolean z2;
        TLRPC.TL_chatInviteExported tL_chatInviteExported;
        this.l1 = j;
        this.p0 = true;
        this.u0 = false;
        this.t0 = false;
        I(zsb.d6);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.addView(linearLayout);
        ImageView imageView = new ImageView(context);
        int i2 = zsb.i6;
        rf0 f0 = zsb.f0(zsb.v0(i2, this.H0), 1, -1);
        ttb M = xtb.M(i2);
        vsb vsbVar = this.H0;
        imageView.setBackground(f0);
        xtb.j(imageView, f0, null, M, vsbVar);
        xtb.s(imageView, zsb.Aj, this.H0, PorterDuff.Mode.SRC_ATOP);
        imageView.setImageResource(2131231315);
        imageView.setOnClickListener(new uu7(this, (byte) 9));
        int M2 = gl.M(8.0f);
        imageView.setPadding(M2, M2, M2, M2);
        frameLayout.addView(imageView, rxe.d(36, 36.0f, 8388661, 6.0f, 8.0f, 8.0f, 0.0f));
        l86 l86Var = new l86(context, rf5Var, this, true, z);
        this.k1 = l86Var;
        l86Var.setPermanent(true);
        ?? imageView2 = new ImageView(context);
        this.i1 = imageView2;
        o69 o69Var = new o69(2131624189, gl.M(90.0f), gl.M(90.0f), false, null);
        this.j1 = o69Var;
        o69Var.K(42);
        imageView2.setAnimation(o69Var);
        l86Var.d(0, null, false);
        l86Var.b(true);
        l86Var.setDelegate(new a38(this, (byte) 3));
        TextView textView = new TextView(context);
        textView.setText(ue6.M0(2131748895, null));
        textView.setTypeface(gl.o());
        textView.setTextSize(1, 20.0f);
        textView.setGravity(1);
        xtb.X(textView, zsb.G6, null);
        TextView textView2 = new TextView(context);
        if (z) {
            i = 2131748656;
        } else {
            i = 2131748657;
        }
        textView2.setText(ue6.M0(i, null));
        textView2.setTextSize(1, 14.0f);
        textView2.setGravity(1);
        xtb.X(textView2, zsb.j5, null);
        textView2.setLineSpacing(textView2.getLineSpacingExtra(), textView2.getLineSpacingMultiplier() * 1.1f);
        TextView textView3 = new TextView(context);
        this.h1 = textView3;
        textView3.setText(ue6.M0(2131748441, null));
        textView3.setGravity(17);
        textView3.setEllipsize(TextUtils.TruncateAt.END);
        textView3.setSingleLine(true);
        textView3.setTypeface(gl.o());
        textView3.setTextSize(1, 14.0f);
        int i3 = zsb.Fi;
        xtb.X(textView3, i3, null);
        int M3 = gl.M(8.0f);
        int o = yn2.o(zsb.w0(null, i3, false), 120);
        rf0 i0 = zsb.i0(M3, M3, M3, M3, 0, o, o);
        ttb g = xtb.g(i3, 120);
        textView3.setBackground(i0);
        xtb.j(textView3, i0, null, g, null);
        textView3.setLetterSpacing(0.025f);
        textView3.setOnClickListener(new zy4(this, chatFull, rf5Var, (byte) 15));
        linearLayout.addView((View) imageView2, rxe.t(90, 90, 1, 0, 33, 0, 0));
        linearLayout.addView(textView, rxe.t(-1, -2, 1, 60, 10, 60, 0));
        linearLayout.addView(textView2, rxe.t(-1, -2, 1, 28, 7, 28, 2));
        linearLayout.addView(l86Var, rxe.o(-1, -2));
        linearLayout.addView(textView3, rxe.t(-1, 48, 1, 14, -2, 14, 6));
        NestedScrollView nestedScrollView = new NestedScrollView(context);
        nestedScrollView.setVerticalScrollBarEnabled(false);
        nestedScrollView.addView(frameLayout);
        this.N = nestedScrollView;
        TLRPC.Chat M0 = fg7.s1(yfc.t0).M0(Long.valueOf(j));
        if (M0 != null && ae2.t0(M0)) {
            l86Var.setLink("https://t.me/" + ae2.K(M0, false));
            textView3.setVisibility(8);
        } else if (chatFull != null && (tL_chatInviteExported = chatFull.exported_invite) != null) {
            l86Var.setLink(tL_chatInviteExported.link);
        } else {
            z2 = false;
            y0(false);
            imageView2.setBackground(zsb.K(gl.M(90.0f), zsb.w0(null, i3, z2)));
            int M4 = gl.M(8.0f);
            int o2 = yn2.o(zsb.w0(null, i3, z2), 120);
            textView3.setBackground(zsb.i0(M4, M4, M4, M4, 0, o2, o2));
            int w0 = zsb.w0(null, zsb.Ji, z2);
            o69Var.L(w0, "Top");
            o69Var.L(w0, "Bottom");
            o69Var.L(w0, "Center");
            l86Var.f();
            int w02 = zsb.w0(null, zsb.h5, z2);
            this.p1 = w02;
            o0(w02);
            this.o1 = w0;
        }
        z2 = false;
        imageView2.setBackground(zsb.K(gl.M(90.0f), zsb.w0(null, i3, z2)));
        int M42 = gl.M(8.0f);
        int o22 = yn2.o(zsb.w0(null, i3, z2), 120);
        textView3.setBackground(zsb.i0(M42, M42, M42, M42, 0, o22, o22));
        int w03 = zsb.w0(null, zsb.Ji, z2);
        o69Var.L(w03, "Top");
        o69Var.L(w03, "Bottom");
        o69Var.L(w03, "Center");
        l86Var.f();
        int w022 = zsb.w0(null, zsb.h5, z2);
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
            r69 r69Var = this.i1;
            if (r69Var != null) {
                zsb.A1(zsb.w0(null, zsb.Fi, false), r69Var.getBackground());
            }
            int o = yn2.o(zsb.w0(null, zsb.Fi, false), 120);
            TextView textView = this.h1;
            if (textView != null && o != this.q1) {
                this.q1 = o;
                zsb.F1(textView.getBackground(), o, true);
            }
            int w0 = zsb.w0(null, zsb.Ji, false);
            o69 o69Var = this.j1;
            if (o69Var != null && w0 != this.o1) {
                this.o1 = w0;
                o69Var.L(w0, "Top");
                o69Var.L(w0, "Bottom");
                o69Var.L(w0, "Center");
            }
            int w02 = zsb.w0(null, zsb.h5, false);
            if (w02 != this.p1) {
                this.p1 = w02;
                o0(w02);
            }
        } catch (Exception e) {
            zd4.g(e, true);
        }
    }

    @Override
    public final void show() {
        super.show();
        gl.e3(new b58(this, (byte) 8), 50L);
    }

    @Override
    public final void y(HashSet hashSet) {
        hashSet.add(Integer.valueOf(zsb.n6));
        hashSet.add(Integer.valueOf(zsb.Ji));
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

    public final void z0(TLRPC.ChatFull chatFull, rf5 rf5Var) {
        in6 in6Var = new in6(chatFull.id, 0, 0L);
        in6Var.l0(chatFull, chatFull.exported_invite);
        rf5Var.presentFragment(in6Var);
        super.dismiss();
    }
}
