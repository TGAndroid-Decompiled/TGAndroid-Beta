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
public final class qe8 extends vy0 {
    public final TextView h1;
    public final la9 i1;
    public final ia9 j1;
    public final cb6 k1;
    public final long l1;
    public boolean m1;
    public TLRPC.TL_chatInviteExported n1;
    public int o1;
    public int p1;
    public int q1;

    public qe8(Context context, ei5 ei5Var, TLRPC.ChatFull chatFull, long j, boolean z) {
        super(context, false);
        int i;
        boolean z2;
        TLRPC.TL_chatInviteExported tL_chatInviteExported;
        this.l1 = j;
        this.p0 = true;
        this.u0 = false;
        this.t0 = false;
        I(nwb.d6);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.addView(linearLayout);
        ImageView imageView = new ImageView(context);
        int i2 = nwb.i6;
        pg0 f0 = nwb.f0(nwb.w0(i2, this.H0), 1, -1);
        hxb M = lxb.M(i2);
        iwb iwbVar = this.H0;
        imageView.setBackground(f0);
        lxb.j(imageView, f0, null, M, iwbVar);
        lxb.s(imageView, nwb.yj, this.H0, PorterDuff.Mode.SRC_ATOP);
        imageView.setImageResource(2131231315);
        imageView.setOnClickListener(new sc7(this, (byte) 12));
        int M2 = bm.M(8.0f);
        imageView.setPadding(M2, M2, M2, M2);
        frameLayout.addView(imageView, k1f.d(36, 36.0f, 8388661, 6.0f, 8.0f, 8.0f, 0.0f));
        cb6 cb6Var = new cb6(context, ei5Var, this, true, z);
        this.k1 = cb6Var;
        cb6Var.setPermanent(true);
        ?? imageView2 = new ImageView(context);
        this.i1 = imageView2;
        ia9 ia9Var = new ia9(2131624190, bm.M(90.0f), bm.M(90.0f), false, null);
        this.j1 = ia9Var;
        ia9Var.L(42);
        imageView2.setAnimation(ia9Var);
        cb6Var.d(0, null, false);
        cb6Var.b(true);
        cb6Var.setDelegate(new p68(this, (byte) 3));
        TextView textView = new TextView(context);
        textView.setText(kh6.M0(2131748887, null));
        textView.setTypeface(bm.o());
        textView.setTextSize(1, 20.0f);
        textView.setGravity(1);
        lxb.X(textView, nwb.G6, null);
        TextView textView2 = new TextView(context);
        if (z) {
            i = 2131748645;
        } else {
            i = 2131748646;
        }
        textView2.setText(kh6.M0(i, null));
        textView2.setTextSize(1, 14.0f);
        textView2.setGravity(1);
        lxb.X(textView2, nwb.j5, null);
        textView2.setLineSpacing(textView2.getLineSpacingExtra(), textView2.getLineSpacingMultiplier() * 1.1f);
        TextView textView3 = new TextView(context);
        this.h1 = textView3;
        textView3.setText(kh6.M0(2131748430, null));
        textView3.setGravity(17);
        textView3.setEllipsize(TextUtils.TruncateAt.END);
        textView3.setSingleLine(true);
        textView3.setTypeface(bm.o());
        textView3.setTextSize(1, 14.0f);
        int i3 = nwb.Di;
        lxb.X(textView3, i3, null);
        int M3 = bm.M(8.0f);
        int o = vo2.o(nwb.x0(null, i3, false), 120);
        pg0 i0 = nwb.i0(M3, M3, M3, M3, 0, o, o);
        hxb g = lxb.g(i3, 120);
        textView3.setBackground(i0);
        lxb.j(textView3, i0, null, g, null);
        textView3.setLetterSpacing(0.025f);
        textView3.setOnClickListener(new n15(this, chatFull, ei5Var, (byte) 15));
        linearLayout.addView((View) imageView2, k1f.t(90, 90, 1, 0, 33, 0, 0));
        linearLayout.addView(textView, k1f.t(-1, -2, 1, 60, 10, 60, 0));
        linearLayout.addView(textView2, k1f.t(-1, -2, 1, 28, 7, 28, 2));
        linearLayout.addView(cb6Var, k1f.o(-1, -2));
        linearLayout.addView(textView3, k1f.t(-1, 48, 1, 14, -2, 14, 6));
        NestedScrollView nestedScrollView = new NestedScrollView(context);
        nestedScrollView.setVerticalScrollBarEnabled(false);
        nestedScrollView.addView(frameLayout);
        this.N = nestedScrollView;
        TLRPC.Chat M0 = xi7.s1(njc.t0).M0(Long.valueOf(j));
        if (M0 != null && we2.t0(M0)) {
            cb6Var.setLink("https://t.me/" + we2.K(M0, false));
            textView3.setVisibility(8);
        } else if (chatFull != null && (tL_chatInviteExported = chatFull.exported_invite) != null) {
            cb6Var.setLink(tL_chatInviteExported.link);
        } else {
            z2 = false;
            y0(false);
            imageView2.setBackground(nwb.K(bm.M(90.0f), nwb.x0(null, i3, z2)));
            int M4 = bm.M(8.0f);
            int o2 = vo2.o(nwb.x0(null, i3, z2), 120);
            textView3.setBackground(nwb.i0(M4, M4, M4, M4, 0, o2, o2));
            int x0 = nwb.x0(null, nwb.Hi, z2);
            ia9Var.M(x0, "Top");
            ia9Var.M(x0, "Bottom");
            ia9Var.M(x0, "Center");
            cb6Var.f();
            int x02 = nwb.x0(null, nwb.h5, z2);
            this.p1 = x02;
            o0(x02);
            this.o1 = x0;
        }
        z2 = false;
        imageView2.setBackground(nwb.K(bm.M(90.0f), nwb.x0(null, i3, z2)));
        int M42 = bm.M(8.0f);
        int o22 = vo2.o(nwb.x0(null, i3, z2), 120);
        textView3.setBackground(nwb.i0(M42, M42, M42, M42, 0, o22, o22));
        int x03 = nwb.x0(null, nwb.Hi, z2);
        ia9Var.M(x03, "Top");
        ia9Var.M(x03, "Bottom");
        ia9Var.M(x03, "Center");
        cb6Var.f();
        int x022 = nwb.x0(null, nwb.h5, z2);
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
            la9 la9Var = this.i1;
            if (la9Var != null) {
                nwb.C1(nwb.x0(null, nwb.Di, false), la9Var.getBackground());
            }
            int o = vo2.o(nwb.x0(null, nwb.Di, false), 120);
            TextView textView = this.h1;
            if (textView != null && o != this.q1) {
                this.q1 = o;
                nwb.H1(textView.getBackground(), o, true);
            }
            int x0 = nwb.x0(null, nwb.Hi, false);
            ia9 ia9Var = this.j1;
            if (ia9Var != null && x0 != this.o1) {
                this.o1 = x0;
                ia9Var.M(x0, "Top");
                ia9Var.M(x0, "Bottom");
                ia9Var.M(x0, "Center");
            }
            int x02 = nwb.x0(null, nwb.h5, false);
            if (x02 != this.p1) {
                this.p1 = x02;
                o0(x02);
            }
        } catch (Exception e) {
            mf4.g(e, true);
        }
    }

    @Override
    public final void show() {
        super.show();
        bm.g3(new o28(this, (byte) 17), 50L);
    }

    @Override
    public final void y(HashSet hashSet) {
        hashSet.add(Integer.valueOf(nwb.n6));
        hashSet.add(Integer.valueOf(nwb.Hi));
    }

    public final void y0(boolean z) {
        if (this.m1) {
            return;
        }
        this.m1 = true;
        TLRPC.TL_messages_exportChatInvite tL_messages_exportChatInvite = new TLRPC.TL_messages_exportChatInvite();
        tL_messages_exportChatInvite.legacy_revoke_permanent = true;
        tL_messages_exportChatInvite.peer = xi7.s1(this.a).j1(-this.l1);
        ConnectionsManager.getInstance(this.a).sendRequest(tL_messages_exportChatInvite, new ca1((byte) 9, this, z));
    }

    public final void z0(TLRPC.ChatFull chatFull, ei5 ei5Var) {
        aq6 aq6Var = new aq6(chatFull.id, 0, 0L);
        aq6Var.m0(chatFull, chatFull.exported_invite);
        ei5Var.presentFragment(aq6Var);
        super.dismiss();
    }
}
