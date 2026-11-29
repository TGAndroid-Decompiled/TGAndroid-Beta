package defpackage;

import android.app.Activity;
import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.ShapeDrawable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.TwoStepVerificationActivity;
public final class u4a extends nz0 {
    public TLRPC.Chat S1;
    public final TLRPC.User T1;
    public final ze U1;
    public TLObject V1;
    public final FrameLayout W1;
    public final m4a X1;
    public final o4a Y1;
    public final t4a Z1;
    public final t4a a2;
    public final t4a b2;
    public final c61 c2;
    public ncc d2;
    public Context e2;

    public u4a(Activity activity, TLRPC.Chat chat, TLRPC.User user, ze zeVar, wqb wqbVar) {
        super(2, wqbVar, (Context) activity, true);
        this.E1 = hm.L(12.0f);
        this.Q0 = true;
        this.S1 = chat;
        this.T1 = user;
        this.V1 = user;
        this.U1 = zeVar;
        aec.h(this.a).f();
        FrameLayout frameLayout = new FrameLayout(activity);
        this.W1 = frameLayout;
        FrameLayout frameLayout2 = new FrameLayout(activity);
        int L = hm.L(20.0f);
        int i = brb.O5;
        ShapeDrawable b0 = brb.b0(L, brb.v0(i, this.J0));
        wrb M = asb.M(i);
        frameLayout2.setBackground(b0);
        asb.j(frameLayout2, b0, M, null, wqbVar);
        ImageView imageView = new ImageView(activity);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(2131232754);
        int i2 = brb.P5;
        asb.s(imageView, i2, wqbVar, PorterDuff.Mode.SRC_IN);
        frameLayout2.addView(imageView, dve.d(24, 24.0f, 19, 11.0f, 0.0f, 0.0f, 0.0f));
        ?? editTextBoldCursor = new EditTextBoldCursor(activity);
        this.X1 = editTextBoldCursor;
        asb.X(editTextBoldCursor, brb.R5, wqbVar);
        asb.D(editTextBoldCursor, i2, wqbVar);
        editTextBoldCursor.setTextSize(1, 15.0f);
        editTextBoldCursor.setSingleLine(true);
        editTextBoldCursor.setBackground(null);
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.setGravity(112);
        editTextBoldCursor.setClipToPadding(true);
        editTextBoldCursor.setPadding(hm.L(46.0f), 0, hm.L(16.0f), 0);
        editTextBoldCursor.setTranslationY(-hm.L(0.66f));
        editTextBoldCursor.setInputType(editTextBoldCursor.getInputType() | 524288);
        editTextBoldCursor.setImeOptions(33554435);
        editTextBoldCursor.setTextIsSelectable(false);
        editTextBoldCursor.setOnEditorActionListener(new j(this, (byte) 24));
        editTextBoldCursor.addTextChangedListener(new n4a(this));
        editTextBoldCursor.setHint(nd6.M0(2131745453, null));
        frameLayout2.addView((View) editTextBoldCursor, dve.e(-1, -1, 119));
        frameLayout.addView(frameLayout2, dve.d(-1, 40.0f, 23, 11.0f, 0.0f, 11.0f, 0.0f));
        ViewGroup viewGroup = this.b;
        int max = Math.max(0, viewGroup.indexOfChild(this.o1));
        float f = this.u0 / hm.p;
        viewGroup.addView(frameLayout, max, dve.d(-1, 64.0f, 55, f, 0.0f, f, 0.0f));
        ?? frameLayout3 = new FrameLayout(activity);
        this.Y1 = frameLayout3;
        df0 df0Var = new df0(activity);
        df0Var.setImageDrawable(new q49(2131624315, hm.L(130.0f), hm.L(130.0f)));
        frameLayout3.addView(df0Var, dve.e(130, 130, 17));
        t4a t4aVar = new t4a(this.a, chat.id, new TLRPC.TL_channelParticipantsAdmins());
        t4aVar.e.add(new xy9(this, (byte) 9));
        this.Z1 = t4aVar;
        t4a t4aVar2 = new t4a(this.a, chat.id, new TLRPC.TL_channelParticipantsRecent());
        t4aVar2.e.add(new xy9(this, (byte) 9));
        this.a2 = t4aVar2;
        t4a t4aVar3 = new t4a(this.a, chat.id, new TLRPC.TL_channelParticipantsSearch());
        t4aVar3.e.add(new xy9(this, (byte) 9));
        this.b2 = t4aVar3;
        u99 u99Var = this.n1;
        int i3 = this.u0;
        u99Var.setPadding(i3, 0, i3, hm.L(68.0f));
        this.n1.setClipToPadding(false);
        this.n1.setOnItemClickListener(new u59(this, (byte) 5));
        p4a p4aVar = new p4a(this);
        p4aVar.m = false;
        p4aVar.C = false;
        p4aVar.o(r53.h);
        p4aVar.n(350L);
        this.n1.setItemAnimator(p4aVar);
        this.n1.addOnLayoutChangeListener(new q4a(this));
        this.n1.j(new r4a(this));
        this.b.addView(new s4a(this, getContext()), dve.e(-1, 68, 87));
        c61 c61Var = new c61(wqbVar, getContext(), true);
        c61Var.setRoundRadius(24);
        this.c2 = c61Var;
        c61Var.setColor(brb.v0(brb.r7, this.J0));
        a1(false);
        ViewGroup viewGroup2 = this.b;
        float f2 = (this.u0 / hm.p) + 10.0f;
        viewGroup2.addView(c61Var, dve.d(-1, 48.0f, 87, f2, 10.0f, f2, 10.0f));
        c61Var.setOnClickListener(new uo8(this, (byte) 23));
        ncc nccVar = this.d2;
        if (nccVar != null) {
            nccVar.O(false);
        }
        t4aVar.b();
        t4aVar2.b();
    }

    @Override
    public final t99 H0(u99 u99Var) {
        ncc nccVar = new ncc(u99Var, getContext(), this.a, 0, false, new tl8(this, (byte) 16), this.J0);
        this.d2 = nccVar;
        return nccVar;
    }

    @Override
    public final CharSequence K0() {
        return nd6.M0(2131754171, null);
    }

    public final void Z0(TLRPC.User user, TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP, TwoStepVerificationActivity twoStepVerificationActivity) {
        TLRPC.InputCheckPasswordSRP tL_inputCheckPasswordEmpty;
        if (getContext() != null) {
            this.e2 = getContext();
        }
        if (this.e2 != null) {
            if (tL_inputCheckPasswordSRP != null && !de2.T(this.S1)) {
                e S = LaunchActivity.S();
                if (S == null) {
                    return;
                }
                ye7.t1(this.a).R(this.e2, this.S1.id, S, new ou(this, user, tL_inputCheckPasswordSRP, twoStepVerificationActivity, (byte) 21), null);
                return;
            }
            TLRPC.TL_channels_editCreator tL_channels_editCreator = new TLRPC.TL_channels_editCreator();
            if (de2.T(this.S1)) {
                TLRPC.TL_inputChannel tL_inputChannel = new TLRPC.TL_inputChannel();
                tL_channels_editCreator.channel = tL_inputChannel;
                TLRPC.Chat chat = this.S1;
                tL_inputChannel.channel_id = chat.id;
                tL_inputChannel.access_hash = chat.access_hash;
            } else {
                tL_channels_editCreator.channel = new TLRPC.TL_inputChannelEmpty();
            }
            if (tL_inputCheckPasswordSRP != null) {
                tL_inputCheckPasswordEmpty = tL_inputCheckPasswordSRP;
            } else {
                tL_inputCheckPasswordEmpty = new TLRPC.TL_inputCheckPasswordEmpty();
            }
            tL_channels_editCreator.password = tL_inputCheckPasswordEmpty;
            tL_channels_editCreator.user_id = ye7.t1(this.a).r1(user);
            ConnectionsManager.getInstance(this.a).sendRequest(tL_channels_editCreator, new io0(this, tL_inputCheckPasswordSRP, user, twoStepVerificationActivity, tL_channels_editCreator, (byte) 15));
        }
    }

    public final void a1(boolean z) {
        int i;
        int L;
        String str;
        if (de2.V(this.S1)) {
            i = 2131748725;
        } else {
            i = 2131748716;
        }
        float L2 = hm.L(32.0f);
        c61 c61Var = this.c2;
        if (c61Var.getWidth() > 0) {
            L = c61Var.getWidth();
        } else {
            L = hm.q.x - hm.L(20.0f);
        }
        float max = Math.max(L2, (L - hm.L(16.0f)) - c61Var.getTextPaint().measureText(nd6.M0(i, null)));
        TLObject tLObject = this.V1;
        if (tLObject instanceof TLRPC.User) {
            str = nec.l((TLRPC.User) tLObject);
        } else if (tLObject instanceof TLRPC.Chat) {
            str = ((TLRPC.Chat) tLObject).title;
        } else {
            str = "";
        }
        c61Var.i(nd6.a0(null, null, i, TextUtils.ellipsize(str, c61Var.getTextPaint(), max, TextUtils.TruncateAt.MIDDLE)), z, true);
    }

    public final void b1() {
        float f = -hm.L(64.0f);
        int i = 0;
        while (true) {
            u99 u99Var = this.n1;
            if (i >= u99Var.getChildCount()) {
                break;
            }
            View childAt = u99Var.getChildAt(i);
            if (childAt.getId() == 3) {
                f = childAt.getY();
                break;
            }
            i++;
        }
        this.W1.setTranslationY(f);
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        this.Z1.a();
        this.a2.a();
        this.b2.a();
    }

    @Override
    public final void q0() {
        try {
            super.q0();
            c61 c61Var = this.c2;
            if (c61Var != null) {
                c61Var.setColor(brb.v0(brb.r7, this.J0));
            }
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }
}
