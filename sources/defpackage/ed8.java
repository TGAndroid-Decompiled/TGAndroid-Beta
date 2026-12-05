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
public final class ed8 extends ly0 {
    public final TextView h1;
    public final x89 i1;
    public final u89 j1;
    public final r96 k1;
    public final long l1;
    public boolean m1;
    public TLRPC.TL_chatInviteExported n1;
    public int o1;
    public int p1;
    public int q1;

    public ed8(Context context, ug5 ug5Var, TLRPC.ChatFull chatFull, long j, boolean z) {
        super(context, false);
        int i;
        boolean z2;
        TLRPC.TL_chatInviteExported tL_chatInviteExported;
        this.l1 = j;
        this.p0 = true;
        this.u0 = false;
        this.t0 = false;
        H(lvb.d6);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.addView(linearLayout);
        ImageView imageView = new ImageView(context);
        int i2 = lvb.i6;
        fg0 f0 = lvb.f0(lvb.v0(i2, this.H0), 1, -1);
        fwb M = jwb.M(i2);
        hvb hvbVar = this.H0;
        imageView.setBackground(f0);
        jwb.j(imageView, f0, null, M, hvbVar);
        jwb.s(imageView, lvb.Aj, this.H0, PorterDuff.Mode.SRC_ATOP);
        imageView.setImageResource(2131231315);
        imageView.setOnClickListener(new is7(this, (byte) 10));
        int M2 = pl.M(8.0f);
        imageView.setPadding(M2, M2, M2, M2);
        frameLayout.addView(imageView, j0f.d(36, 36.0f, 8388661, 6.0f, 8.0f, 8.0f, 0.0f));
        r96 r96Var = new r96(context, ug5Var, this, true, z);
        this.k1 = r96Var;
        r96Var.setPermanent(true);
        ?? imageView2 = new ImageView(context);
        this.i1 = imageView2;
        u89 u89Var = new u89(2131624189, pl.M(90.0f), pl.M(90.0f), false, null);
        this.j1 = u89Var;
        u89Var.L(42);
        imageView2.setAnimation(u89Var);
        r96Var.d(0, null, false);
        r96Var.b(true);
        r96Var.setDelegate(new r58(this, (byte) 2));
        TextView textView = new TextView(context);
        textView.setText(ag6.M0(2131748895, null));
        textView.setTypeface(pl.o());
        textView.setTextSize(1, 20.0f);
        textView.setGravity(1);
        jwb.X(textView, lvb.G6, null);
        TextView textView2 = new TextView(context);
        if (z) {
            i = 2131748653;
        } else {
            i = 2131748654;
        }
        textView2.setText(ag6.M0(i, null));
        textView2.setTextSize(1, 14.0f);
        textView2.setGravity(1);
        jwb.X(textView2, lvb.j5, null);
        textView2.setLineSpacing(textView2.getLineSpacingExtra(), textView2.getLineSpacingMultiplier() * 1.1f);
        TextView textView3 = new TextView(context);
        this.h1 = textView3;
        textView3.setText(ag6.M0(2131748438, null));
        textView3.setGravity(17);
        textView3.setEllipsize(TextUtils.TruncateAt.END);
        textView3.setSingleLine(true);
        textView3.setTypeface(pl.o());
        textView3.setTextSize(1, 14.0f);
        int i3 = lvb.Fi;
        jwb.X(textView3, i3, null);
        int M3 = pl.M(8.0f);
        int o = mo2.o(lvb.w0(null, i3, false), 120);
        fg0 i0 = lvb.i0(M3, M3, M3, M3, 0, o, o);
        fwb g = jwb.g(i3, 120);
        textView3.setBackground(i0);
        jwb.j(textView3, i0, null, g, null);
        textView3.setLetterSpacing(0.025f);
        textView3.setOnClickListener(new d05(this, chatFull, ug5Var, (byte) 15));
        linearLayout.addView((View) imageView2, j0f.t(90, 90, 1, 0, 33, 0, 0));
        linearLayout.addView(textView, j0f.t(-1, -2, 1, 60, 10, 60, 0));
        linearLayout.addView(textView2, j0f.t(-1, -2, 1, 28, 7, 28, 2));
        linearLayout.addView(r96Var, j0f.o(-1, -2));
        linearLayout.addView(textView3, j0f.t(-1, 48, 1, 14, -2, 14, 6));
        NestedScrollView nestedScrollView = new NestedScrollView(context);
        nestedScrollView.setVerticalScrollBarEnabled(false);
        nestedScrollView.addView(frameLayout);
        this.N = nestedScrollView;
        TLRPC.Chat M0 = kh7.s1(nic.t0).M0(Long.valueOf(j));
        if (M0 != null && ne2.t0(M0)) {
            r96Var.setLink("https://t.me/" + ne2.K(M0, false));
            textView3.setVisibility(8);
        } else if (chatFull != null && (tL_chatInviteExported = chatFull.exported_invite) != null) {
            r96Var.setLink(tL_chatInviteExported.link);
        } else {
            z2 = false;
            y0(false);
            imageView2.setBackground(lvb.K(pl.M(90.0f), lvb.w0(null, i3, z2)));
            int M4 = pl.M(8.0f);
            int o2 = mo2.o(lvb.w0(null, i3, z2), 120);
            textView3.setBackground(lvb.i0(M4, M4, M4, M4, 0, o2, o2));
            int w0 = lvb.w0(null, lvb.Ji, z2);
            u89Var.M(w0, "Top");
            u89Var.M(w0, "Bottom");
            u89Var.M(w0, "Center");
            r96Var.f();
            int w02 = lvb.w0(null, lvb.h5, z2);
            this.p1 = w02;
            o0(w02);
            this.o1 = w0;
        }
        z2 = false;
        imageView2.setBackground(lvb.K(pl.M(90.0f), lvb.w0(null, i3, z2)));
        int M42 = pl.M(8.0f);
        int o22 = mo2.o(lvb.w0(null, i3, z2), 120);
        textView3.setBackground(lvb.i0(M42, M42, M42, M42, 0, o22, o22));
        int w03 = lvb.w0(null, lvb.Ji, z2);
        u89Var.M(w03, "Top");
        u89Var.M(w03, "Bottom");
        u89Var.M(w03, "Center");
        r96Var.f();
        int w022 = lvb.w0(null, lvb.h5, z2);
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
            x89 x89Var = this.i1;
            if (x89Var != null) {
                lvb.A1(lvb.w0(null, lvb.Fi, false), x89Var.getBackground());
            }
            int o = mo2.o(lvb.w0(null, lvb.Fi, false), 120);
            TextView textView = this.h1;
            if (textView != null && o != this.q1) {
                this.q1 = o;
                lvb.F1(textView.getBackground(), o, true);
            }
            int w0 = lvb.w0(null, lvb.Ji, false);
            u89 u89Var = this.j1;
            if (u89Var != null && w0 != this.o1) {
                this.o1 = w0;
                u89Var.M(w0, "Top");
                u89Var.M(w0, "Bottom");
                u89Var.M(w0, "Center");
            }
            int w02 = lvb.w0(null, lvb.h5, false);
            if (w02 != this.p1) {
                this.p1 = w02;
                o0(w02);
            }
        } catch (Exception e) {
            ef4.g(e, true);
        }
    }

    @Override
    public final void show() {
        super.show();
        pl.f3(new s58(this, (byte) 12), 50L);
    }

    @Override
    public final void x(HashSet hashSet) {
        hashSet.add(Integer.valueOf(lvb.n6));
        hashSet.add(Integer.valueOf(lvb.Ji));
    }

    public final void y0(boolean z) {
        if (this.m1) {
            return;
        }
        this.m1 = true;
        TLRPC.TL_messages_exportChatInvite tL_messages_exportChatInvite = new TLRPC.TL_messages_exportChatInvite();
        tL_messages_exportChatInvite.legacy_revoke_permanent = true;
        tL_messages_exportChatInvite.peer = kh7.s1(this.a).j1(-this.l1);
        ConnectionsManager.getInstance(this.a).sendRequest(tL_messages_exportChatInvite, new r91((byte) 9, this, z));
    }

    public final void z0(TLRPC.ChatFull chatFull, ug5 ug5Var) {
        no6 no6Var = new no6(chatFull.id, 0, 0L);
        no6Var.m0(chatFull, chatFull.exported_invite);
        ug5Var.presentFragment(no6Var);
        super.dismiss();
    }
}
